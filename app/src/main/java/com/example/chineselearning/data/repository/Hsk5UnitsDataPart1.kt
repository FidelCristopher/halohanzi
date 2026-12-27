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
                PathNode("u106_n1", "Seruan Spontan & Langkah", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u106_l1"),
                PathNode("u106_n2", "Mendaki, Tawa & Peringatan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u106_l2"),
                PathNode("u106_n3", "Hari Ini, Kedai & Sulit", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u106_l3"),
                PathNode("u106_n4", "Memutar, Kalender & Rutin", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u106_l4"),
                PathNode("u106_n5", "Obrolan, Telepon & Nada", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u106_l5"),
                PathNode("u106_n6", "Kuis Cerita Bab 106", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u106_l1"),
                PathNode("u106_n7", "Review & Checkpoint Bab 106", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u106_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u106_l1",
                    title = "Seruan Spontan & Mengambil Langkah",
                    subtitle = "Kosakata 哎, 哎呀, 唉, dan 采取",
                    grammarNote = "Interjeksi percakapan & tindakan nyata: 哎 (āi - hei/oh memanggil), 哎呀 (āiyā - ya ampun/kaget), 唉 (ài - aduh/keluhan), 采取 (cǎiqǔ - mengambil langkah/metode).",
                    newWords = listOf(
                        Word("w106_1", "哎", "āi", "Hei / oh", "Kata Seru", "哎，你带汉语书了吗？", "Āi, nǐ dài Hànyǔ shū le ma?", "Hei, apakah kamu membawa buku Mandarin?", hskLevel = 5),
                        Word("w106_2", "哎呀", "āiyā", "Ya ampun / ah", "Kata Seru", "哎呀，我今天忘带雨伞了！", "Āiyā, wǒ jīntiān wàng dài yǔsǎn le!", "Ya ampun, saya lupa membawa payung hari ini!", hskLevel = 5),
                        Word("w106_3", "唉", "ài", "Aduh / sayangnya", "Kata Seru", "唉，今天的比赛因为下雨推迟了。", "Ài, jīntiān de bǐsài yīnwèi xiàyǔ tuīchí le.", "Sayangnya, pertandingan hari ini ditunda karena hujan.", hskLevel = 5),
                        Word("w106_4", "采取", "cǎiqǔ", "Mengambil langkah / menerapkan", "Kata Kerja", "公司必须尽快采取有效的措施。", "Gōngsī bìxū jǐnkuài cǎiqǔ yǒuxiào de cuòshī.", "Perusahaan harus segera mengambil langkah yang efektif.", hskLevel = 5)
                    ),
                    exercises = bab106Stage1Part1Exercises,
                    exercisesPart1 = bab106Stage1Part1Exercises,
                    exercisesPart2 = bab106Stage1Part2Exercises
                ),
                Lesson(
                    id = "u106_l2",
                    title = "Mendaki, Tawa Riang & Hari Peringatan",
                    subtitle = "Kosakata 登, 哈, 缓慢, dan 纪念日",
                    grammarNote = "Aksi, ritme & momen berkesan: 登 (dēng - mendaki/naik pesawat), 哈 (hā - ha tawa), 缓慢 (huǎnmàn - lambat/perlahan), 纪念日 (jìniànrì - hari peringatan).",
                    newWords = listOf(
                        Word("w106_5", "登", "dēng", "Mendaki / menaiki", "Kata Kerja", "周末我们打算登上那座山顶。", "Zhōumò wǒmen dǎsuàn dēng shàng nà zuò shāndǐng.", "Akhir pekan kami berencana mendaki puncak gunung itu.", hskLevel = 5),
                        Word("w106_6", "哈", "hā", "Ha (suara tawa)", "Kata Seru", "哈，这个笑话让大家都笑了！", "Hā, zhège xiàohua ràng dàjiā dōu xiào le!", "Ha, cerita lucu ini membuat semua orang tertawa!", hskLevel = 5),
                        Word("w106_7", "缓慢", "huǎnmàn", "Lambat / perlahan", "Kata Sifat", "下大雨时，路上的汽车行驶缓慢。", "Xià dàyǔ shí, lùshang de qìchē xíngshǐ huǎnmàn.", "Saat hujan lebat, mobil di jalan bergerak lambat.", hskLevel = 5),
                        Word("w106_8", "纪念日", "jìniànrì", "Hari peringatan", "Kata Benda", "明天是爸爸妈妈的结婚纪念日。", "Míngtiān shì bàba māma de jiéhūn jìniànrì.", "Besok adalah hari peringatan pernikahan ayah dan ibu.", hskLevel = 5)
                    ),
                    exercises = bab106Stage2Part1Exercises,
                    exercisesPart1 = bab106Stage2Part1Exercises,
                    exercisesPart2 = bab106Stage2Part2Exercises
                ),
                Lesson(
                    id = "u106_l3",
                    title = "Waktu Formal, Kedai Musik & Tantangan",
                    subtitle = "Kosakata 今日, 近日, 酒吧, dan 难以",
                    grammarNote = "Gaya formal & ekspresi tingkat kesulitan: 今日 (jīnrì - hari ini), 近日 (jìnrì - baru-baru ini), 酒吧 (jiǔbā - bar/kedai minuman), 难以 (nányǐ - sulit untuk + kata kerja).",
                    newWords = listOf(
                        Word("w106_9", "今日", "jīnrì", "Hari ini (formal)", "Kata Benda", "今日新闻报道全市天气晴朗。", "Jīnrì xīnwén bàodào quán shì tiānqì qínglǎng.", "Berita hari ini melaporkan cuaca cerah di seluruh kota.", hskLevel = 5),
                        Word("w106_10", "近日", "jìnrì", "Baru-baru ini", "Kata Benda", "近日早晚的气温变化非常大。", "Jìnrì zǎowǎn de qìwēn biànhuà fēicháng dà.", "Baru-baru ini suhu udara pagi dan malam berubah besar.", hskLevel = 5),
                        Word("w106_11", "酒吧", "jiǔbā", "Bar / kedai minuman", "Kata Benda", "晚上这家音乐酒吧总是很热闹。", "Wǎnshang zhè jiā yīnyuè jiǔbā zǒngshì hěn rènao.", "Malam hari kedai musik itu selalu ramai dikunjungi.", hskLevel = 5),
                        Word("w106_12", "难以", "nányǐ", "Sulit untuk", "Kata Kerja", "这里美丽的风景实在难以忘记。", "Zhèlǐ měilì de fēngjǐng shízài nányǐ wàngjì.", "Pemandangan indah ini sungguh sulit untuk dilupakan.", hskLevel = 5)
                    ),
                    exercises = bab106Stage3Part1Exercises,
                    exercisesPart1 = bab106Stage3Part1Exercises,
                    exercisesPart2 = bab106Stage3Part2Exercises
                ),
                Lesson(
                    id = "u106_l4",
                    title = "Respons Paham, Rute Memutar & Rutinitas",
                    subtitle = "Kosakata 哦, 绕, 日历, dan 时常",
                    grammarNote = "Respons pemahaman & kebiasaan harian: 哦 (ò - oh mengerti), 绕 (rào - memutar/mengelilingi), 日历 (rìlì - kalender), 时常 (shícháng - sering kali).",
                    newWords = listOf(
                        Word("w106_13", "哦", "ò", "Oh (paham)", "Kata Seru", "哦，我明白老师刚才讲的意思了。", "Ò, wǒ míngbai lǎoshī gāngcái jiǎng de yìsi le.", "Oh, saya mengerti maksud penjelasan guru barusan.", hskLevel = 5),
                        Word("w106_14", "绕", "rào", "Memutar / mengelilingi", "Kata Kerja", "爷爷每天早上绕着湖边散步。", "Yéye měitiān zǎoshang rào zhe húbiān sànbù.", "Setiap pagi kakek berjalan santai mengelilingi danau.", hskLevel = 5),
                        Word("w106_15", "日历", "rìlì", "Kalender", "Kata Benda", "我在日历上标出了重要考试日期。", "Wǒ zài rìlì shang biāochū le zhòngyào kǎoshì rìqī.", "Saya menandai tanggal ujian penting di atas kalender.", hskLevel = 5),
                        Word("w106_16", "时常", "shícháng", "Sering kali", "Kata Keterangan", "妈妈时常提醒我要注意身体健康。", "Māma shícháng tíxǐng wǒ yào zhùyì shēntǐ jiànkāng.", "Ibu sering mengingatkan saya agar menjaga kesehatan tubuh.", hskLevel = 5)
                    ),
                    exercises = bab106Stage4Part1Exercises,
                    exercisesPart1 = bab106Stage4Part1Exercises,
                    exercisesPart2 = bab106Stage4Part2Exercises
                ),
                Lesson(
                    id = "u106_l5",
                    title = "Percakapan, Sapaan Telepon & Nada Bicara",
                    subtitle = "Kosakata 谈话, 喂, 呀, dan 语气",
                    grammarNote = "Komunikasi lisan & intonasi: 谈话 (tánhuà - berbincang), 喂 (wèi - halo di telepon), 呀 (yā - wah/ah seruan kagum), 语气 (yǔqì - nada bicara).",
                    newWords = listOf(
                        Word("w106_17", "谈话", "tánhuà", "Berbincang / percakapan", "Kata Kerja", "今天下午的谈话让我们更了解彼此。", "Jīntiān xiàwǔ de tánhuà ràng wǒmen gèng liǎojiě bǐcǐ.", "Percakapan sore ini membuat kami saling memahami lebih dalam.", hskLevel = 5),
                        Word("w106_18", "喂", "wèi", "Halo (telepon)", "Kata Seru", "喂，请问这里是王老师办公室吗？", "Wèi, qǐngwèn zhèlǐ shì Wáng lǎoshī bàngōngshì ma?", "Halo, apakah ini kantor guru Wang?", hskLevel = 5),
                        Word("w106_19", "呀", "yā", "Wah / ah", "Kata Seru", "呀，今天早上的日出风景真美！", "Yā, jīntiān zǎoshang de rìchū fēngjǐng zhēn měi!", "Wah, pemandangan matahari terbit pagi ini indah sekali!", hskLevel = 5),
                        Word("w106_20", "语气", "yǔqì", "Nada bicara", "Kata Benda", "她说话的语气非常温和礼貌。", "Tā shuōhuà de yǔqì fēicháng wēnhé lǐmào.", "Nada bicaranya sangat lembut dan sopan.", hskLevel = 5)
                    ),
                    exercises = bab106Stage5Part1Exercises,
                    exercisesPart1 = bab106Stage5Part1Exercises,
                    exercisesPart2 = bab106Stage5Part2Exercises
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
                PathNode("u107_n1", "Ekspresi, Login & Makmur", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u107_l1"),
                PathNode("u107_n2", "Dokumenter, Kejutan & Objektif", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u107_l2"),
                PathNode("u107_n3", "Optimis, Flu & Kepekaan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u107_l3"),
                PathNode("u107_n4", "Adegan, Kalori & Antusias", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u107_l4"),
                PathNode("u107_n5", "Senyum, Hangat & Subjektif", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u107_l5"),
                PathNode("u107_n6", "Kuis Cerita Bab 107", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u107_l1"),
                PathNode("u107_n7", "Review & Checkpoint Bab 107", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u107_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u107_l1",
                    title = "Ekspresi Wajah, Akses Digital & Kemakmuran",
                    subtitle = "Kosakata 表情, 插, 登录, dan 繁荣",
                    grammarNote = "Ekspresi & perkembangan modern: 表情 (biǎoqíng - ekspresi wajah), 插 (chā - menyelipkan/mencolokkan), 登录 (dēnglù - masuk akun/login), 繁荣 (fánróng - makmur).",
                    newWords = listOf(
                        Word("w107_1", "表情", "biǎoqíng", "Ekspresi wajah", "Kata Benda", "从她的表情看，她今天很开心。", "Cóng tā de biǎoqíng kàn, tā jīntiān hěn kāixīn.", "Dari ekspresinya kita tahu dia sangat gembira hari ini.", hskLevel = 5),
                        Word("w107_2", "插", "chā", "Menyelipkan / mencolokkan", "Kata Kerja", "妈妈把鲜花插进了玻璃花瓶。", "Māma bǎ xiānhuā chā jìn le bōli huāpíng.", "Ibu menancapkan bunga segar ke dalam vas kaca.", hskLevel = 5),
                        Word("w107_3", "登录", "dēnglù", "Masuk akun / login", "Kata Kerja", "请输入密码登录学校网站。", "Qǐng shūrù mìmǎ dēnglù xuéxiào wǎngzhàn.", "Silakan masukkan kata sandi untuk masuk ke situs kampus.", hskLevel = 5),
                        Word("w107_4", "繁荣", "fánróng", "Makmur / berkembang pesat", "Kata Sifat", "最近几年，这座城市越来越繁荣。", "Zuìjìn jǐ nián, zhè zuò chéngshì yuèláiyuè fánróng.", "Dalam beberapa tahun terakhir ekonomi kota ini semakin makmur.", hskLevel = 5)
                    ),
                    exercises = bab107Stage1Part1Exercises,
                    exercisesPart1 = bab107Stage1Part1Exercises,
                    exercisesPart2 = bab107Stage1Part2Exercises
                ),
                Lesson(
                    id = "u107_l2",
                    title = "Dokumenter, Kejutan Bahagia & Sikap Objektif",
                    subtitle = "Kosakata 纪录片, 加热, 惊喜, dan 客观",
                    grammarNote = "Media, kehangatan & sudut pandang: 纪录片 (jìlùpiàn - film dokumenter), 加热 (jiārè - memanaskan), 惊喜 (jīngxǐ - kejutan menyenangkan), 客观 (kèguān - objektif).",
                    newWords = listOf(
                        Word("w107_5", "纪录片", "jìlùpiàn", "Film dokumenter", "Kata Benda", "这部关于自然的纪录片非常精彩。", "Zhè bù guānyú zìrán de jìlùpiàn fēicháng jīngcǎi.", "Film dokumenter tentang alam ini sangat menarik ditonton.", hskLevel = 5),
                        Word("w107_6", "加热", "jiārè", "Memanaskan", "Kata Kerja", "这份饭菜凉了，先加热一下吧。", "Zhè fèn fàncài liáng le, xiān jiārè yíxià ba.", "Makanan ini sudah dingin, mari panaskan sebentar dulu.", hskLevel = 5),
                        Word("w107_7", "惊喜", "jīngxǐ", "Kejutan menyenangkan", "Kata Sifat", "朋友们为她准备了一个生日惊喜。", "Péngyoumen wèi tā zhǔnbèi le yíge shēngrì jīngxǐ.", "Teman-teman menyiapkan kejutan ulang tahun yang hangat untuknya.", hskLevel = 5),
                        Word("w107_8", "客观", "kèguān", "Objektif", "Kata Sifat", "我们应该客观地分析每一个问题。", "Wǒmen yīnggāi kèguān de fēnxī měi yíge wèntí.", "Kita harus menganalisis setiap persoalan secara objektif.", hskLevel = 5)
                    ),
                    exercises = bab107Stage2Part1Exercises,
                    exercisesPart1 = bab107Stage2Part1Exercises,
                    exercisesPart2 = bab107Stage2Part2Exercises
                ),
                Lesson(
                    id = "u107_l3",
                    title = "Optimisme, Kesehatan & Kejujuran",
                    subtitle = "Kosakata 乐观, 流感, 敏感, dan 骗",
                    grammarNote = "Sikap batin & kewaspadaan: 乐观 (lèguān - optimis), 流感 (liúgǎn - flu/influenza), 敏感 (mǐngǎn - peka/sensitif), 骗 (piàn - menipu).",
                    newWords = listOf(
                        Word("w107_9", "乐观", "lèguān", "Optimis", "Kata Sifat", "遇到困难时，他总是保持乐观的心态。", "Yùdào kùnnan shí, tā zǒngshì bǎochí lèguān de xīntài.", "Saat menghadapi kesulitan, ia selalu menjaga sikap optimis.", hskLevel = 5),
                        Word("w107_10", "流感", "liúgǎn", "Flu / influenza", "Kata Benda", "冬天要勤洗手，注意预防流感。", "Dōngtiān yào qín xǐshǒu, zhùyì yùfáng liúgǎn.", "Musim dingin harus rajin cuci tangan untuk mencegah flu.", hskLevel = 5),
                        Word("w107_11", "敏感", "mǐngǎn", "Peka / sensitif", "Kata Sifat", "她的皮肤对寒冷变化比较敏感。", "Tā de pīfū duì hánlěng biànhuà bǐjiào mǐngǎn.", "Kulitnya cukup sensitif terhadap perubahan suhu dingin.", hskLevel = 5),
                        Word("w107_12", "骗", "piàn", "Menipu", "Kata Kerja", "诚实的人永远不会骗自己的朋友。", "Chéngshí de rén yǒngyuǎn búhuì piàn zìjǐ de péngyou.", "Orang jujur tidak akan pernah menipu sahabatnya sendiri.", hskLevel = 5)
                    ),
                    exercises = bab107Stage3Part1Exercises,
                    exercisesPart1 = bab107Stage3Part1Exercises,
                    exercisesPart2 = bab107Stage3Part2Exercises
                ),
                Lesson(
                    id = "u107_l4",
                    title = "Adegan Berkesan, Energi & Antusiasme",
                    subtitle = "Kosakata 情景, 热量, 热烈, dan 热心",
                    grammarNote = "Rumpun kata kehangatan (热): 情景 (qíngjǐng - adegan/situasi), 热量 (rèliàng - panas/kalori), 热烈 (rèliè - meriah/antusias), 热心 (rèxīn - ramah/suka menolong).",
                    newWords = listOf(
                        Word("w107_13", "情景", "qíngjǐng", "Adegan / situasi", "Kata Benda", "我至今记得我们初次见面的情景。", "Wǒ zhìjīn jìde wǒmen chūcì jiànmiàn de qíngjǐng.", "Saya masih ingat jelas adegan pertemuan pertama kami.", hskLevel = 5),
                        Word("w107_14", "热量", "rèliàng", "Panas / kalori", "Kata Benda", "每天跑步能帮助身体消耗多余的热量。", "Měitiān pǎobù néng bāngzhù shēntǐ xiāohào duōyú de rèliàng.", "Berlari setiap hari membantu tubuh membakar kalori berlebih.", hskLevel = 5),
                        Word("w107_15", "热烈", "rèliè", "Meriah / antusias", "Kata Sifat", "演出结束后，观众报以热烈的掌声。", "Yǎnchū jiéshù hòu, guānzhòng bàoyǐ rèliè de zhǎngshēng.", "Penonton memberikan tepuk tangan meriah setelah pertunjukan selesai.", hskLevel = 5),
                        Word("w107_16", "热心", "rèxīn", "Ramah / suka menolong", "Kata Sifat", "我们的新邻居非常热心助人。", "Wǒmen de xīn línjū fēicháng rèxīn zhùrén.", "Tetangga baru kami sangat ramah dan senang membantu.", hskLevel = 5)
                    ),
                    exercises = bab107Stage4Part1Exercises,
                    exercisesPart1 = bab107Stage4Part1Exercises,
                    exercisesPart2 = bab107Stage4Part2Exercises
                ),
                Lesson(
                    id = "u107_l5",
                    title = "Senyuman, Kehangatan & Sudut Pandang",
                    subtitle = "Kosakata 如下, 微笑, 温暖, dan 主观",
                    grammarNote = "Ekspresi hangat & evaluasi: 如下 (rúxià - sebagai berikut), 微笑 (wēixiào - tersenyum), 温暖 (wēnnuǎn - hangat/menghangatkan), 主观 (zhǔguān - subjektif).",
                    newWords = listOf(
                        Word("w107_17", "如下", "rúxià", "Sebagai berikut", "Kata Kerja", "本周的活动安排具体如下。", "Běn zhōu de huódòng ānpái jùtǐ rúxià.", "Jadwal kegiatan pekan ini diatur sebagai berikut.", hskLevel = 5),
                        Word("w107_18", "微笑", "wēixiào", "Tersenyum / senyuman", "Kata Kerja", "她总是面带微笑迎接每位客人。", "Tā zǒngshì miàndài wēixiào yíngjiē měi wèi kèrén.", "Ia selalu menyambut setiap tamu dengan senyuman ramah.", hskLevel = 5),
                        Word("w107_19", "温暖", "wēnnuǎn", "Hangat / menghangatkan", "Kata Sifat", "春天的阳光照在身上非常温暖。", "Chūntiān de yángguāng zhào zài shēnshang fēicháng wēnnuǎn.", "Sinar matahari musim semi terasa sangat hangat dan nyaman.", hskLevel = 5),
                        Word("w107_20", "主观", "zhǔguān", "Subjektif", "Kata Sifat", "不要只凭主观印象去判断别人。", "Búyào zhǐ píng zhǔguān yìnxiàng qù pànduàn biérén.", "Jangan menilai orang lain hanya berdasarkan kesan subjektif.", hskLevel = 5)
                    ),
                    exercises = bab107Stage5Part1Exercises,
                    exercisesPart1 = bab107Stage5Part1Exercises,
                    exercisesPart2 = bab107Stage5Part2Exercises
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
                PathNode("u108_n1", "Bongkar, Hilang & Beku", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u108_l1"),
                PathNode("u108_n2", "Menjenguk, Gentar & Tangis", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u108_l2"),
                PathNode("u108_n3", "Air Mata, Sekalipun & Luas", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u108_l3"),
                PathNode("u108_n4", "Mendalam, Keliru & Rugi", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u108_l4"),
                PathNode("u108_n5", "Lenyap, Sesal & Harapan", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u108_l5"),
                PathNode("u108_n6", "Kuis Cerita Bab 108", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u108_l1"),
                PathNode("u108_n7", "Review & Checkpoint Bab 108", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u108_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u108_l1",
                    title = "Bongkar, Melampaui, Kehilangan & Beku",
                    subtitle = "Kosakata 拆, 超, 丢失, dan 冻",
                    grammarNote = "Dinamika fisik & kehilangan: 拆 (chāi - membongkar/membuka), 超 (chāo - melampaui), 丢失 (diūshī - hilang), 冻 (dòng - membeku/kedinginan).",
                    newWords = listOf(
                        Word("w108_1", "拆", "chāi", "Membongkar / membuka", "Kata Kerja", "妹妹迫不及待地拆开了礼物盒。", "Mèimei pòbùjídài de chāi kāi le lǐwù hé.", "Adik tidak sabar membuka kotak hadiah ulang tahunnya.", hskLevel = 5),
                        Word("w108_2", "超", "chāo", "Melampaui / melebihi", "Kata Kerja", "今年报名参加比赛的人数超了一千。", "Jīnnián bàomíng cānjiā bǐsài de rénshù chāo le yìqiān.", "Jumlah pendaftar lomba tahun ini melampaui seribu orang.", hskLevel = 5),
                        Word("w108_3", "丢失", "diūshī", "Hilang / kehilangan", "Kata Kerja", "出门旅游要保管好护照，防止丢失。", "Chūmén lǚyóu yào bǎoguǎn hǎo hùzhào, fángzhǐ diūshī.", "Saat bepergian, jaga baik-baik paspor agar tidak hilang.", hskLevel = 5),
                        Word("w108_4", "冻", "dòng", "Membeku / kedinginan", "Kata Kerja", "外面风太大，我的手都快冻僵了。", "Wàimiàn fēng tài dà, wǒ de shǒu dōu kuài dòng jiāng le.", "Di luar angin sangat kencang, tanganku hampir membeku.", hskLevel = 5)
                    ),
                    exercises = bab108Stage1Part1Exercises,
                    exercisesPart1 = bab108Stage1Part1Exercises,
                    exercisesPart2 = bab108Stage1Part2Exercises
                ),
                Lesson(
                    id = "u108_l2",
                    title = "Menjenguk, Rasa Gentar & Tetes Air Mata",
                    subtitle = "Kosakata 剪刀, 看望, 可怕, dan 泪",
                    grammarNote = "Kepedulian & rasa haru/takut: 剪刀 (jiǎndāo - gunting), 看望 (kànwàng - menjenguk), 可怕 (kěpà - mengerikan), 泪 (lèi - air mata).",
                    newWords = listOf(
                        Word("w108_5", "剪刀", "jiǎndāo", "Gunting", "Kata Benda", "请把那把剪刀递给我剪纸。", "Qǐng bǎ nà bǎ jiǎndāo dì gěi wǒ jiǎnzhǐ.", "Tolong berikan gunting itu, saya ingin memotong kertas merah.", hskLevel = 5),
                        Word("w108_6", "看望", "kànwàng", "Menjenguk / mengunjungi", "Kata Kerja", "周末我们一起去医院看望老师。", "Zhōumò wǒmen yìqǐ qù yīyuàn kànwàng lǎoshī.", "Akhir pekan kami pergi ke rumah sakit menjenguk guru.", hskLevel = 5),
                        Word("w108_7", "可怕", "kěpà", "Mengerikan / menakutkan", "Kata Sifat", "失败并不可怕，可怕的是失去勇气。", "Shībài bìng bù kěpà, kěpà de shì shīqù yǒngqì.", "Kegagalan tidak mengerikan, yang mengerikan adalah kehilangan keberanian.", hskLevel = 5),
                        Word("w108_8", "泪", "lèi", "Air mata", "Kata Benda", "听到这个感人的故事，她流下了泪。", "Tīngdào zhège gǎnrén de gùshi, tā liú xià le lèi.", "Mendengar berita mengharukan itu, ia meneteskan air mata.", hskLevel = 5)
                    ),
                    exercises = bab108Stage2Part1Exercises,
                    exercisesPart1 = bab108Stage2Part1Exercises,
                    exercisesPart2 = bab108Stage2Part2Exercises
                ),
                Lesson(
                    id = "u108_l3",
                    title = "Keteguhan Hati, Sebaran Luas & Percikan",
                    subtitle = "Kosakata 泪水, 哪怕, 普及, dan 洒",
                    grammarNote = "Konjungsi konsesif & ekspresi: 泪水 (lèishuǐ - linangan air mata), 哪怕...也... (nǎpà...yě... - sekalipun...tetap...), 普及 (pǔjí - menyebarluaskan), 洒 (sǎ - memercikkan/tumpah).",
                    newWords = listOf(
                        Word("w108_9", "泪水", "lèishuǐ", "Linangan air mata", "Kata Benda", "夺冠那一刻，激动的泪水湿润了眼眶。", "Duóguàn nà yíkè, jīdòng de lèishuǐ shīrùn le yǎnkuàng.", "Air mata kebahagiaan membasahi pipinya saat juara diumumkan.", hskLevel = 5),
                        Word("w108_10", "哪怕", "nǎpà", "Meskipun / sekalipun", "Kata Sambung", "哪怕前路很难，我们也要坚持前行。", "Nǎpà qiánlù hěn nán, wǒmen yě yào jiānchí qiánxíng.", "Sekalipun jalannya sulit, kami tetap melangkah maju.", hskLevel = 5),
                        Word("w108_11", "普及", "pǔjí", "Menyebarluaskan", "Kata Kerja", "智能手机如今已经在各地广泛普及。", "Zhìnéng shǒujī rújīn yǐjīng zài gèdì guǎngfàn pǔjí.", "Ponsel pintar kini sudah tersebar luas ke seluruh pelosok.", hskLevel = 5),
                        Word("w108_12", "洒", "sǎ", "Memercikkan / tumpah", "Kata Kerja", "端茶杯要小心，别把茶水洒出来。", "Duān chábēi yào xiǎoxīn, bié bǎ cháshuǐ sǎ chūlái.", "Hati-hati memegang cangkir, jangan sampai tehnya tumpah.", hskLevel = 5)
                    ),
                    exercises = bab108Stage3Part1Exercises,
                    exercisesPart1 = bab108Stage3Part1Exercises,
                    exercisesPart2 = bab108Stage3Part2Exercises
                ),
                Lesson(
                    id = "u108_l4",
                    title = "Analisis Mendalam, Kesalahan, Kerugian & Duka",
                    subtitle = "Kosakata 深入, 失误, 损失, dan 痛苦",
                    grammarNote = "Evaluasi krisis & empati: 深入 (shēnrù - mendalam), 失误 (shīwù - kesalahan), 损失 (sǔnshī - kerugian), 痛苦 (tòngkǔ - menderita/sakit).",
                    newWords = listOf(
                        Word("w108_13", "深入", "shēnrù", "Mendalam / menyeluruh", "Kata Sifat", "团队对这个问题进行了深入研究。", "Tuánduì duì zhège wèntí jìnxíng le shēnrù yánjiū.", "Tim peneliti melakukan riset mendalam terhadap masalah ini.", hskLevel = 5),
                        Word("w108_14", "失误", "shīwù", "Kesalahan / kelalaian", "Kata Benda", "认真核对数据，避免工作出现失误。", "Rènzhēn héduì shùjù, bìmiǎn gōngzuò chūxiàn shīwù.", "Periksa data dengan teliti agar terhindar dari kesalahan kerja.", hskLevel = 5),
                        Word("w108_15", "损失", "sǔnshī", "Kerugian", "Kata Benda", "这场洪水给当地造成了严重损失。", "Zhèchǎng hóngshuǐ gěi dāngdì zàochéng le yánzhòng sǔnshī.", "Banjir bandang kemarin menimbulkan kerugian ekonomi yang besar.", hskLevel = 5),
                        Word("w108_16", "痛苦", "tòngkǔ", "Menderita / menyakitkan", "Kata Sifat", "医生尽力减轻病人身体的痛苦。", "Yīshēng jìnlì jiǎnqīng bìngrén shēntǐ de tòngkǔ.", "Dokter berusaha meringankan rasa sakit pasien dengan telaten.", hskLevel = 5)
                    ),
                    exercises = bab108Stage4Part1Exercises,
                    exercisesPart1 = bab108Stage4Part1Exercises,
                    exercisesPart2 = bab108Stage4Part2Exercises
                ),
                Lesson(
                    id = "u108_l5",
                    title = "Menghilang, Penyesalan & Harapan Masa Depan",
                    subtitle = "Kosakata 消失, 眼泪, 遗憾, dan 愿望",
                    grammarNote = "Refleksi emosi & asa: 消失 (xiāoshī - menghilang), 眼泪 (yǎnlèi - air mata), 遗憾 (yíhàn - penyesalan/disayangkan), 愿望 (yuànwàng - harapan/impian).",
                    newWords = listOf(
                        Word("w108_17", "消失", "xiāoshī", "Menghilang / lenyap", "Kata Kerja", "太阳升起后，大雾慢慢消失了。", "Tàiyáng shēngqǐ hòu, dàwù mànmàn xiāoshī le.", "Setelah matahari terbit, kabut tebal perlahan menghilang.", hskLevel = 5),
                        Word("w108_18", "眼泪", "yǎnlèi", "Air mata", "Kata Benda", "别难过了，快把眼泪擦干吧。", "Bié nánguò le, kuài bǎ yǎnlèi cā gān ba.", "Jangan menangis lagi, cepat usap air matamu.", hskLevel = 5),
                        Word("w108_19", "遗憾", "yíhàn", "Penyesalan / disayangkan", "Kata Sifat", "真遗憾，你没能参加今晚的音乐会。", "Zhēn yíhàn, nǐ méi néng cānjiā jīnwǎn de yīnyuèhuì.", "Sungguh disayangkan kamu tidak sempat menghadiri konser malam ini.", hskLevel = 5),
                        Word("w108_20", "愿望", "yuànwàng", "Harapan / impian", "Kata Benda", "祝你今年所有美好的愿望都能实现。", "Zhù nǐ jīnnián suǒyǒu měihǎo de yuànwàng dōu néng shíxiàn.", "Semoga semua harapan indahmu tahun ini dapat terwujud.", hskLevel = 5)
                    ),
                    exercises = bab108Stage5Part1Exercises,
                    exercisesPart1 = bab108Stage5Part1Exercises,
                    exercisesPart2 = bab108Stage5Part2Exercises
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
                PathNode("u109_n1", "Tipis, Berat & Berani", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u109_l1"),
                PathNode("u109_n2", "Kepribadian, Bijak & Mutu", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u109_l2"),
                PathNode("u109_n3", "Ramah, Tokoh & Baik Hati", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u109_l3"),
                PathNode("u109_n4", "Mendalam, Praktis & Rendah Hati", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u109_l4"),
                PathNode("u109_n5", "Keberanian, Tulus & Nyata", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u109_l5"),
                PathNode("u109_n6", "Kuis Cerita Bab 109", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u109_l1"),
                PathNode("u109_n7", "Review & Checkpoint Bab 109", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u109_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u109_l1",
                    title = "Tekstur, Kecukupan & Keberanian Bertindak",
                    subtitle = "Kosakata 薄, 沉, 充足, dan 大胆",
                    grammarNote = "Sifat fisik & keberanian: 薄 (báo - tipis), 沉 (chén - berat/tenggelam), 充足 (chōngzú - cukup/memadai), 大胆 (dàdǎn - berani/tegas).",
                    newWords = listOf(
                        Word("w109_1", "薄", "báo", "Tipis", "Kata Sifat", "今天天气凉，穿太薄会着凉。", "Jīntiān tiānqì liáng, chuān tài báo huì zháoliáng.", "Hari ini cuacanya sejuk, pakai baju tipis akan kedinginan.", hskLevel = 5),
                        Word("w109_2", "沉", "chén", "Berat / tenggelam", "Kata Sifat", "这个装满书的箱子特别沉。", "Zhège zhuāngmǎn shū de xiāngzi tèbié chén.", "Koper berisi buku ini terasa sangat berat diangkat.", hskLevel = 5),
                        Word("w109_3", "充足", "chōngzú", "Cukup / memadai", "Kata Sifat", "充足的睡眠对学生健康非常重要。", "Chōngzú de shuìmián duì xuésheng jiànkāng fēicháng zhòngyào.", "Tidur yang cukup sangat penting bagi kesehatan pelajar.", hskLevel = 5),
                        Word("w109_4", "大胆", "dàdǎn", "Berani / tegas", "Kata Sifat", "学外语要大胆开口，别怕说错。", "Xué wàiyǔ yào dàdǎn kāikǒu, bié pà shuō cuò.", "Belajar bahasa asing harus berani berbicara tanpa takut salah.", hskLevel = 5)
                    ),
                    exercises = bab109Stage1Part1Exercises,
                    exercisesPart1 = bab109Stage1Part1Exercises,
                    exercisesPart2 = bab109Stage1Part2Exercises
                ),
                Lesson(
                    id = "u109_l2",
                    title = "Kepribadian Unik, Kebijaksanaan & Kualitas",
                    subtitle = "Kosakata 敢于, 个性, 谨慎, dan 品",
                    grammarNote = "Karakter & pertimbangan: 敢于 (gǎnyú - berani untuk), 个性 (gèxìng - kepribadian), 谨慎 (jǐnshèn - hati-hati/bijak), 品 (pǐn - kualitas/menikmati).",
                    newWords = listOf(
                        Word("w109_5", "敢于", "gǎnyú", "Berani untuk", "Kata Kerja", "年轻人应该敢于面对各种新挑战。", "Niánqīngrén yīnggāi gǎnyú miànduì gèzhǒng xīn tiǎozhàn.", "Anak muda seharusnya berani menghadapi berbagai tantangan baru.", hskLevel = 5),
                        Word("w109_6", "个性", "gèxìng", "Kepribadian", "Kata Benda", "每个人都有自己独特的个性。", "Měi gèrén dōu yǒu zìjǐ dútè de gèxìng.", "Setiap orang memiliki kepribadian dan keunggulannya masing-masing.", hskLevel = 5),
                        Word("w109_7", "谨慎", "jǐnshèn", "Hati-hati / bijaksana", "Kata Sifat", "做重要决定时，我们必须谨慎思考。", "Zuò zhòngyào juédìng shí, wǒmen bìxū jǐnshèn sīkǎo.", "Saat membuat keputusan penting, kita harus berpikir dengan hati-hati.", hskLevel = 5),
                        Word("w109_8", "品", "pǐn", "Kualitas / menikmati", "Kata Kerja", "周末爷爷喜欢在院子里慢慢品茶。", "Zhōumò yéye xǐhuan zài yuànzi lǐ mànmàn pǐn chá.", "Akhir pekan kakek senang duduk di halaman sambil menikmati teh.", hskLevel = 5)
                    ),
                    exercises = bab109Stage2Part1Exercises,
                    exercisesPart1 = bab109Stage2Part1Exercises,
                    exercisesPart2 = bab109Stage2Part2Exercises
                ),
                Lesson(
                    id = "u109_l3",
                    title = "Keramahan, Sosok Teladan & Kebaikan Hati",
                    subtitle = "Kosakata 亲切, 人物, 善良, dan 善于",
                    grammarNote = "Relasi & keahlian: 亲切 (qīnqiè - ramah hangat), 人物 (rénwù - tokoh/sosok), 善良 (shànliáng - baik hati), 善于 (shànyú - pandai/mahir dalam).",
                    newWords = listOf(
                        Word("w109_9", "亲切", "qīnqiè", "Ramah / hangat", "Kata Sifat", "新老师亲切的笑容让大家很放松。", "Xīn lǎoshī qīnqiè de xiàoróng ràng dàjiā hěn fàngsōng.", "Senyuman guru baru itu membuat seluruh siswa merasa ramah.", hskLevel = 5),
                        Word("w109_10", "人物", "rénwù", "Tokoh / sosok", "Kata Benda", "他是现代文学史上的重要人物。", "Tā shì xiàndài wénxué shǐshàng de zhòngyào rénwù.", "Ia adalah tokoh penting dalam sejarah sastra modern.", hskLevel = 5),
                        Word("w109_11", "善良", "shànliáng", "Baik hati / berbudi", "Kata Sifat", "她是一位善良爱帮助别人的女孩。", "Tā shì yí wèi shànliáng ài bāngzhù biérén de nǚhái.", "Ia adalah gadis yang baik hati dan selalu menolong sesama.", hskLevel = 5),
                        Word("w109_12", "善于", "shànyú", "Pandai / mahir dalam", "Kata Kerja", "他非常善于与团队成员沟通合作。", "Tā fēicháng shànyú yǔ tuánduì chéngyuán gōutōng hézuò.", "Ia sangat pandai berkomunikasi dan bekerja sama dalam tim.", hskLevel = 5)
                    ),
                    exercises = bab109Stage3Part1Exercises,
                    exercisesPart1 = bab109Stage3Part1Exercises,
                    exercisesPart2 = bab109Stage3Part2Exercises
                ),
                Lesson(
                    id = "u109_l4",
                    title = "Kedalaman, Kepraktisan & Kerendahan Hati",
                    subtitle = "Kosakata 深厚, 实用, 完善, dan 虚心",
                    grammarNote = "Pengembangan diri: 深厚 (shēnhòu - mendalam/erat), 实用 (shíyòng - praktis), 完善 (wánshàn - menyempurnakan), 虚心 (xūxīn - rendah hati).",
                    newWords = listOf(
                        Word("w109_13", "深厚", "shēnhòu", "Mendalam / erat", "Kata Sifat", "两位老朋友之间有着深厚的友谊。", "Liǎngwèi lǎopéngyou zhījiān yǒu zhe shēnhòu de yǒuyì.", "Kedua sahabat itu menjalin persahabatan yang sangat mendalam.", hskLevel = 5),
                        Word("w109_14", "实用", "shíyòng", "Praktis / berguna", "Kata Sifat", "这本电子词典小巧又非常实用。", "Zhè běn diànzǐ cídiǎn xiǎoqiǎo yòu fēicháng shíyòng.", "Kamus elektronik ini berukuran kecil namun sangat praktis.", hskLevel = 5),
                        Word("w109_15", "完善", "wánshàn", "Menyempurnakan / lengkap", "Kata Kerja", "实施之前，我们要不断完善方案。", "Shíshī zhīqián, wǒmen yào búduàn wánshàn fāng'àn.", "Kita perlu terus menyempurnakan rancangan proyek sebelum dijalankan.", hskLevel = 5),
                        Word("w109_16", "虚心", "xūxīn", "Rendah hati", "Kata Sifat", "只有虚心学习，才能取得更大的进步。", "Zhǐyǒu xūxīn xuéxí, cáinéng qǔdé gèngdà de jìnbù.", "Hanya dengan belajar rendah hati kita bisa terus maju pesat.", hskLevel = 5)
                    ),
                    exercises = bab109Stage4Part1Exercises,
                    exercisesPart1 = bab109Stage4Part1Exercises,
                    exercisesPart2 = bab109Stage4Part2Exercises
                ),
                Lesson(
                    id = "u109_l5",
                    title = "Keberanian, Ketulusan & Kejujuran Sejati",
                    subtitle = "Kosakata 一次性, 勇气, 真诚, dan 真实",
                    grammarNote = "Integritas & ketulusan: 一次性 (yícìxìng - sekali pakai/sekaligus), 勇气 (yǒngqì - keberanian), 真诚 (zhēnchéng - tulus), 真实 (zhēnshí - nyata/sejati).",
                    newWords = listOf(
                        Word("w109_17", "一次性", "yícìxìng", "Sekali pakai / sekaligus", "Kata Sifat", "为了环保，请少用一次性塑料杯。", "Wèile huánbǎo, qǐng shǎo yòng yícìxìng sùliàobēi.", "Demi lingkungan, kurangi penggunaan gelas plastik sekali pakai.", hskLevel = 5),
                        Word("w109_18", "勇气", "yǒngqì", "Keberanian", "Kata Benda", "他鼓起勇气走上舞台演讲。", "Tā gǔqǐ yǒngqì zǒu shàng wǔtái yǎnjiǎng.", "Ia mengumpulkan keberanian untuk tampil berpidato di depan panggung.", hskLevel = 5),
                        Word("w109_19", "真诚", "zhēnchéng", "Tulus / ikhlas", "Kata Sifat", "真诚待人能够赢得大家的信任。", "Zhēnchéng dàirén nénggòu yíngdé dàjiā de xìnrèn.", "Sikap tulus dalam bergaul akan memenangkan kepercayaan banyak orang.", hskLevel = 5),
                        Word("w109_20", "真实", "zhēnshí", "Nyata / sejati", "Kata Sifat", "这部励志电影改编自一个真实故事。", "Zhèbù lìzhì diànyǐng gǎibiān zì yíge zhēnshí gùshi.", "Film inspiratif ini diadaptasi dari sebuah kisah nyata.", hskLevel = 5)
                    ),
                    exercises = bab109Stage5Part1Exercises,
                    exercisesPart1 = bab109Stage5Part1Exercises,
                    exercisesPart2 = bab109Stage5Part2Exercises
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
                PathNode("u110_n1", "Pasangan, Papah & Keberuntungan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u110_l1"),
                PathNode("u110_n2", "Gemar, Segera & Mendekat", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u110_l2"),
                PathNode("u110_n3", "Erat, Menemani & Berkunjung", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u110_l3"),
                PathNode("u110_n4", "Kerabat, Sahabat & Bagaikan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u110_l4"),
                PathNode("u110_n5", "Satu Tujuan, Melingkar & Manfaat", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u110_l5"),
                PathNode("u110_n6", "Kuis Cerita Bab 110", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u110_l1"),
                PathNode("u110_n7", "Review & Checkpoint Bab 110", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u110_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u110_l1",
                    title = "Solidaritas, Menolong & Keberuntungan",
                    subtitle = "Kosakata 对象, 扶, 刚好, dan 好运",
                    grammarNote = "Interaksi & kebetulan baik: 对象 (duìxiàng - pasangan/sasaran), 扶 (fú - memapah), 刚好 (gānghǎo - kebetulan/pas), 好运 (hǎoyùn - keberuntungan).",
                    newWords = listOf(
                        Word("w110_1", "对象", "duìxiàng", "Pasangan / sasaran", "Kata Benda", "这个项目的服务对象主要是老人。", "Zhège xiàngmù de fúwù duìxiàng zhǔyào shì lǎorén.", "Sasaran layanan proyek ini terutama adalah para lansia.", hskLevel = 5),
                        Word("w110_2", "扶", "fú", "Memapah / menopang", "Kata Kerja", "善良的小伙子扶着奶奶过马路。", "Shànliáng de xiǎohuǒzi fú zhe nǎinai guò mǎlù.", "Anak yang baik hati itu memapah nenek menyeberang jalan.", hskLevel = 5),
                        Word("w110_3", "刚好", "gānghǎo", "Kebetulan / pas sekali", "Kata Keterangan", "这双新鞋的尺码我穿刚好。", "Zhè shuāng xīn xié de chǐmǎ wǒ chuān gānghǎo.", "Ukuran sepatu baru ini pas sekali untuk saya pakai.", hskLevel = 5),
                        Word("w110_4", "好运", "hǎoyùn", "Keberuntungan", "Kata Benda", "祝你明天考试顺利，带来好运！", "Zhù nǐ míngtiān kǎoshì shùnlì, dàilái hǎoyùn!", "Semoga ujian besok lancar dan membawa keberuntungan untukmu!", hskLevel = 5)
                    ),
                    exercises = bab110Stage1Part1Exercises,
                    exercisesPart1 = bab110Stage1Part1Exercises,
                    exercisesPart2 = bab110Stage1Part2Exercises
                ),
                Lesson(
                    id = "u110_l2",
                    title = "Kegemaran, Kecepatan & Kedekatan",
                    subtitle = "Kosakata 好 (hào), 尽快, 靠, dan 靠近",
                    grammarNote = "Aksi & kedekatan: 好 (hào - gemar/suka), 尽快 (jǐnkuài - secepat mungkin), 靠 (kào - mengandalkan/bersandar), 靠近 (kàojìn - mendekati).",
                    newWords = listOf(
                        Word("w110_5", "好", "hào", "Gemar / suka", "Kata Kerja", "弟弟从小非常好学，喜欢问问题。", "Dìdi cóngxiǎo fēicháng hào xué, xǐhuan wèn wèntí.", "Adik sangat gemar belajar dan rajin bertanya kepada guru.", hskLevel = 5),
                        Word("w110_6", "尽快", "jǐnkuài", "Secepat mungkin", "Kata Keterangan", "收到这条消息后，请尽快回复我。", "Shōudào zhè tiáo xiāoxi hòu, qǐng jǐnkuài huífù wǒ.", "Setelah menerima pesan ini, tolong balas secepat mungkin.", hskLevel = 5),
                        Word("w110_7", "靠", "kào", "Bersandar / mengandalkan", "Kata Kerja", "团队的成功靠的是大家的合作。", "Tuánduì de chénggōng kào de shì dàjiā de hézuò.", "Keberhasilan tim ini mengandalkan kerja sama semua anggota.", hskLevel = 5),
                        Word("w110_8", "靠近", "kàojìn", "Mendekati / dekat dengan", "Kata Kerja", "我们的新家非常靠近城市公园。", "Wǒmen de xīnjiā fēicháng kàojìn chéngshì gōngyuán.", "Rumah baru kami terletak sangat dekat dengan taman kota.", hskLevel = 5)
                    ),
                    exercises = bab110Stage2Part1Exercises,
                    exercisesPart1 = bab110Stage2Part1Exercises,
                    exercisesPart2 = bab110Stage2Part2Exercises
                ),
                Lesson(
                    id = "u110_l3",
                    title = "Hubungan Erat, Kebersamaan & Kunjungan",
                    subtitle = "Kosakata 良好, 密切, 陪伴, dan 前来",
                    grammarNote = "Keharmonisan sosial: 良好 (liánghǎo - baik/positif), 密切 (mìqiè - erat/akrab), 陪伴 (péibàn - menemani), 前来 (qiánlái - datang berkunjung).",
                    newWords = listOf(
                        Word("w110_9", "良好", "liánghǎo", "Baik / positif", "Kata Sifat", "从小养成良好的生活习惯很重要。", "Cóngxiǎo yǎngchéng liánghǎo de shēnghuó xíguàn hěn zhòngyào.", "Membiasakan pola hidup sehat sejak kecil sangatlah baik.", hskLevel = 5),
                        Word("w110_10", "密切", "mìqiè", "Erat / akrab", "Kata Sifat", "两所学校保持着密切的合作关系。", "Liǎng suǒ xuéxiào bǎochí zhe mìqiè de hézuò guānxi.", "Kedua sekolah menjaga hubungan kerja sama yang sangat erat.", hskLevel = 5),
                        Word("w110_11", "陪伴", "péibàn", "Menemani", "Kata Kerja", "周末他总是抽出时间陪伴父母。", "Zhōumò tā zǒngshì chōuchū shíjiān péibàn fùmǔ.", "Di akhir pekan ia selalu menyempatkan waktu menemani orang tua.", hskLevel = 5),
                        Word("w110_12", "前来", "qiánlái", "Datang berkunjung", "Kata Kerja", "热烈欢迎各位嘉宾今日前来参观。", "Rèliè huānyíng gèwèi jiābīn jīnrì qiánlái cānguān.", "Selamat datang kepada seluruh tamu yang hadir berkunjung hari ini.", hskLevel = 5)
                    ),
                    exercises = bab110Stage3Part1Exercises,
                    exercisesPart1 = bab110Stage3Part1Exercises,
                    exercisesPart2 = bab110Stage3Part2Exercises
                ),
                Lesson(
                    id = "u110_l4",
                    title = "Ikatan Kekerabatan, Sahabat & Perumpamaan",
                    subtitle = "Kosakata 亲, 亲朋好友, 亲人, dan 如同",
                    grammarNote = "Rumpun kata kekerabatan (亲): 亲 (qīn - akrab/kerabat), 亲朋好友 (qīnpéng hǎoyǒu - kerabat dan sahabat), 亲人 (qīnrén - sanak keluarga), 如同 (rútóng - bagaikan).",
                    newWords = listOf(
                        Word("w110_13", "亲", "qīn", "Akrab / mencium / kerabat", "Kata Sifat", "兄弟俩感情很亲，从来不吵架。", "Xiōngdì liǎ gǎnqíng hěn qīn, cónglái bù chǎojià.", "Dua bersaudara itu sangat akrab dan jarang sekali bertengkar.", hskLevel = 5),
                        Word("w110_14", "亲朋好友", "qīnpéng hǎoyǒu", "Sanak saudara dan sahabat", "Kosakata", "过节时，亲朋好友欢聚一堂，非常热闹。", "Guòjié shí, qīnpéng hǎoyǒu huānjù yìtáng, fēicháng rènao.", "Saat hari raya, sanak saudara dan sahabat berkumpul merayakan bersama.", hskLevel = 5),
                        Word("w110_15", "亲人", "qīnrén", "Sanak keluarga", "Kata Benda", "每逢佳节，大家都盼望与亲人团聚。", "Měiféng jiājié, dàjiā dōu pànwàng yǔ qīnrén tuánjù.", "Saat Tahun Baru, semua orang pulang berkumpul bersama keluarga.", hskLevel = 5),
                        Word("w110_16", "如同", "rútóng", "Bagaikan / seperti", "Kata Kerja", "她的善良如同春天温暖的阳光。", "Tā de shànliáng rútóng chūntiān wēnnuǎn de yángguāng.", "Kebaikan hatinya terasa hangat bagaikan sinar matahari musim semi.", hskLevel = 5)
                    ),
                    exercises = bab110Stage4Part1Exercises,
                    exercisesPart1 = bab110Stage4Part1Exercises,
                    exercisesPart2 = bab110Stage4Part2Exercises
                ),
                Lesson(
                    id = "u110_l5",
                    title = "Kebersamaan, Satu Tujuan & Manfaat Nyata",
                    subtitle = "Kosakata 删, 同一, 围, dan 有助于",
                    grammarNote = "Kolaborasi & kontribusi: 删 (shān - menghapus), 同一 (tóngyī - sama/satu), 围 (wéi - mengelilingi/melingkar), 有助于 (yǒuzhùyú - bermanfaat bagi).",
                    newWords = listOf(
                        Word("w110_17", "删", "shān", "Menghapus", "Kata Kerja", "我不小心把那张旧照片删了。", "Wǒ bù xiǎoxīn bǎ nà zhāng jiù zhàopiàn shān le.", "Saya tanpa sengaja menghapus foto lama itu dari ponsel.", hskLevel = 5),
                        Word("w110_18", "同一", "tóngyī", "Sama / tunggal", "Kata Sifat", "我们俩原来毕业于同一所大学。", "Wǒmen liǎ yuánlái bìyè yú tóngyī suǒ dàxué.", "Kami berdua ternyata berasal dari universitas yang sama.", hskLevel = 5),
                        Word("w110_19", "围", "wéi", "Mengelilingi / melingkar", "Kata Kerja", "全家人围坐在桌旁吃团圆饭。", "Quánjiārén wéi zuò zài zhuō páng chī tuányuánfàn.", "Seluruh keluarga duduk melingkar di meja menikmati makan malam.", hskLevel = 5),
                        Word("w110_20", "有助于", "yǒuzhùyú", "Bermanfaat bagi / membantu", "Kata Kerja", "多读书有助于开阔我们的视野。", "Duō dúshū yǒuzhùyú kāikuò wǒmen de shìyě.", "Sering membaca buku bermanfaat untuk memperluas wawasan kita.", hskLevel = 5)
                    ),
                    exercises = bab110Stage5Part1Exercises,
                    exercisesPart1 = bab110Stage5Part1Exercises,
                    exercisesPart2 = bab110Stage5Part2Exercises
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
                PathNode("u111_n1", "Bibi, Paman & Suami Istri", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u111_l1"),
                PathNode("u111_n2", "Wanita, Pernikahan & Kakek", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u111_l2"),
                PathNode("u111_n3", "Romansa, Serasi & Putri", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u111_l3"),
                PathNode("u111_n4", "Kasih Keluarga & Cinta Mendalam", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u111_l4"),
                PathNode("u111_n5", "Perangko, Keturunan & Alfabet", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u111_l5"),
                PathNode("u111_n6", "Kuis Cerita Bab 111", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u111_l1"),
                PathNode("u111_n7", "Review & Checkpoint Bab 111", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u111_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u111_l1",
                    title = "Kerabat Lingkungan, Putra-Putri & Pasangan",
                    subtitle = "Kosakata 大妈, 大爷, 儿女, dan 夫妇",
                    grammarNote = "Sapaan kekerabatan & keluarga inti: 大妈 (dàmā - bibi/ibu paruh baya), 大爷 (dàye - paman/kakek), 儿女 (érnǚ - putra-putri), 夫妇 (fūfù - suami istri).",
                    newWords = listOf(
                        Word("w111_1", "大妈", "dàmā", "Bibi / ibu paruh baya", "Kata Benda", "每天晚上，小区的大妈们在广场跳舞。", "Měitiān wǎnshang, xiǎoqū de dàmā men zài guǎngchǎng tiàowǔ.", "Setiap malam ibu-ibu di perumahan menari senam bersama di lapangan.", hskLevel = 5),
                        Word("w111_2", "大爷", "dàye", "Paman / kakek", "Kata Benda", "公园大树下，几位大爷正在下棋。", "Gōngyuán dàshù xià, jǐ wèi dàye zhèngzài xiàqí.", "Di bawah pohon taman, beberapa paman tua sedang bermain catur.", hskLevel = 5),
                        Word("w111_3", "儿女", "érnǚ", "Putra dan putri", "Kata Benda", "父母总是希望儿女健康平安幸福。", "Fùmǔ zǒngshì xīwàng érnǚ jiànkāng píng'ān xìngfú.", "Orang tua selalu mendoakan kesehatan dan kebahagiaan putra-putri mereka.", hskLevel = 5),
                        Word("w111_4", "夫妇", "fūfù", "Pasangan suami istri", "Kata Benda", "这对年轻夫妇刚刚搬进了新家。", "Zhèduì niánqīng fūfù gānggāng bān jìn le xīnjiā.", "Pasangan suami istri muda itu baru saja pindah ke rumah baru.", hskLevel = 5)
                    ),
                    exercises = bab111Stage1Part1Exercises,
                    exercisesPart1 = bab111Stage1Part1Exercises,
                    exercisesPart2 = bab111Stage1Part2Exercises
                ),
                Lesson(
                    id = "u111_l2",
                    title = "Kaum Wanita, Resepsi Pernikahan & Keluarga",
                    subtitle = "Kosakata 妇女, 婚礼, 老婆, dan 姥爷",
                    grammarNote = "Peran keluarga & perayaan: 妇女 (fùnǚ - kaum wanita), 婚礼 (hūnlǐ - upacara pernikahan), 老婆 (lǎopo - istri), 姥爷 (lǎoye - kakek pihak ibu).",
                    newWords = listOf(
                        Word("w111_5", "妇女", "fùnǚ", "Kaum wanita", "Kata Benda", "三月八号是国际妇女节。", "Sānyuè bāhào shì Guójì Fùnǚ Jié.", "Tanggal delapan Maret adalah Hari Perempuan Internasional.", hskLevel = 5),
                        Word("w111_6", "婚礼", "hūnlǐ", "Upacara pernikahan", "Kata Benda", "他们的婚礼将于下周在花园举行。", "Tāmen de hūnlǐ jiāng yú xiàzhōu zài huāyuán jǔxíng.", "Upacara pernikahan mereka akan diadakan di taman minggu depan.", hskLevel = 5),
                        Word("w111_7", "老婆", "lǎopo", "Istri", "Kata Benda", "他老婆做的家常菜非常美味。", "Tā lǎopo zuò de jiāchángcài fēicháng měiwèi.", "Masakan rumah buatan istrinya sangat lezat dan disukai keluarga.", hskLevel = 5),
                        Word("w111_8", "姥爷", "lǎoye", "Kakek (pihak ibu)", "Kata Benda", "我姥爷写的毛笔书法特别漂亮。", "Wǒ lǎoye xiě de máobǐ shūfǎ tèbié piàoliang.", "Kakek dari pihak ibu sangat pandai menulis kaligrafi Tiongkok.", hskLevel = 5)
                    ),
                    exercises = bab111Stage2Part1Exercises,
                    exercisesPart1 = bab111Stage2Part1Exercises,
                    exercisesPart2 = bab111Stage2Part2Exercises
                ),
                Lesson(
                    id = "u111_l3",
                    title = "Dinamika Asmara, Keserasian & Prestasi Putri",
                    subtitle = "Kosakata 离婚, 恋爱, 女子, dan 配",
                    grammarNote = "Hubungan & kecocokan: 离婚 (líhūn - bercerai), 恋爱 (liàn'ài - berpacaran), 女子 (nǚzǐ - wanita/putri), 配 (pèi - serasi/mencocokkan).",
                    newWords = listOf(
                        Word("w111_9", "离婚", "líhūn", "Bercerai", "Kata Kerja", "离婚后，他们依然共同照顾好孩子。", "Líhūn hòu, tāmen yīrán gòngtóng zhàogù hǎo háizi.", "Setelah bercerai mereka tetap sepakat menjaga anak dengan baik.", hskLevel = 5),
                        Word("w111_10", "恋爱", "liàn'ài", "Jatuh cinta / pacaran", "Kata Kerja", "他们俩从大学时期就开始恋爱了。", "Tāmen liǎ cóng dàxué shíqī jiù kāishǐ liàn'ài le.", "Mereka berdua mulai berpacaran sejak masih kuliah di kampus.", hskLevel = 5),
                        Word("w111_11", "女子", "nǚzǐ", "Wanita / putri", "Kata Benda", "女子游泳队今天打破了全国纪录。", "Nǚzǐ yóuyǒngduì jīntiān dǎpò le quánguó jìlù.", "Tim renang putri berhasil memecahkan rekor nasional hari ini.", hskLevel = 5),
                        Word("w111_12", "配", "pèi", "Serasi / mencocokkan", "Kata Kerja", "这件白衬衫配蓝裤子非常好看。", "Zhè jiàn bái chènshān pèi lán kùzi fēicháng hǎokàn.", "Kemeja putih ini sangat serasi dipadukan dengan celana biru.", hskLevel = 5)
                    ),
                    exercises = bab111Stage3Part1Exercises,
                    exercisesPart1 = bab111Stage3Part1Exercises,
                    exercisesPart2 = bab111Stage3Part2Exercises
                ),
                Lesson(
                    id = "u111_l4",
                    title = "Pengiriman, Kasih Keluarga & Cinta Mendalam",
                    subtitle = "Kosakata 配送, 亲爱, 亲情, dan 热爱",
                    grammarNote = "Kasih sayang & dedikasi: 配送 (pèisòng - pengiriman), 亲爱 (qīn'ài - tersayang), 亲情 (qīnqíng - kasih keluarga), 热爱 (rè'ài - mencintai sepenuh hati).",
                    newWords = listOf(
                        Word("w111_13", "配送", "pèisòng", "Pengiriman / antar", "Kata Kerja", "这家超市提供快速上门配送服务。", "Zhèjiā chāoshì tígōng kuàisù shàngmén pèisòng fúwù.", "Supermarket ini menyediakan layanan pengiriman cepat sampai ke rumah.", hskLevel = 5),
                        Word("w111_14", "亲爱", "qīn'ài", "Tersayang / terkasih", "Kata Sifat", "亲爱的爸爸妈妈，谢谢你们支持我。", "Qīn'ài de bàba māma, xièxie nǐmen zhīchí wǒ.", "Ayah dan ibu tersayang, terima kasih selalu mendukung impianku.", hskLevel = 5),
                        Word("w111_15", "亲情", "qīnqíng", "Kasih sayang keluarga", "Kata Benda", "亲情是我们人生中最温暖的港湾。", "Qīnqíng shì wǒmen rénshēng zhōng zuì wēnnuǎn de gǎngwān.", "Kasih sayang keluarga adalah pelabuhan terhangat sepanjang hidup kita.", hskLevel = 5),
                        Word("w111_16", "热爱", "rè'ài", "Mencintai mendalam", "Kata Kerja", "她非常热爱音乐，每天坚持练钢琴。", "Tā fēicháng rè'ài yīnyuè, měitiān jiānchí liàn gāngqín.", "Ia sangat mencintai musik dan berlatih piano setiap hari.", hskLevel = 5)
                    ),
                    exercises = bab111Stage4Part1Exercises,
                    exercisesPart1 = bab111Stage4Part1Exercises,
                    exercisesPart2 = bab111Stage4Part2Exercises
                ),
                Lesson(
                    id = "u111_l5",
                    title = "Ketabahan Hati, Koleksi Pos & Pendidikan Anak",
                    subtitle = "Kosakata 失恋, 邮票, 子女, dan 字母",
                    grammarNote = "Refleksi & literasi: 失恋 (shīliàn - patah hati), 邮票 (yóupiào - perangko), 子女 (zǐnǚ - putra-putri), 字母 (zìmǔ - huruf alfabet).",
                    newWords = listOf(
                        Word("w111_17", "失恋", "shīliàn", "Patah hati / putus cinta", "Kata Kerja", "朋友失恋的时候，我们要耐心安慰。", "Péngyou shīliàn de shíhou, wǒmen yào nàixīn ānwèi.", "Saat sahabat sedang patah hati, kita harus sabar menghiburnya.", hskLevel = 5),
                        Word("w111_18", "邮票", "yóupiào", "Perangko", "Kata Benda", "爷爷喜欢收藏世界各国的纪念邮票。", "Yéye xǐhuan shōucáng shìjiè gèguó de jìniàn yóupiào.", "Kakek suka mengoleksi perangko peringatan dari berbagai negara.", hskLevel = 5),
                        Word("w111_19", "子女", "zǐnǚ", "Putra-putri / anak", "Kata Benda", "家庭教育对子女的成长非常重要。", "Jiātíng jiàoyù duì zǐnǚ de chéngzhǎng fēicháng zhòngyào.", "Pendidikan yang baik sangat penting bagi pertumbuhan putra-putri kita.", hskLevel = 5),
                        Word("w111_20", "字母", "zìmǔ", "Huruf alfabet", "Kata Benda", "汉语拼音是用拉丁字母拼写的。", "Hànyǔ pīnyīn shì yòng Lādīng zìmǔ pīnxiě de.", "Pinyin bahasa Mandarin ditulis menggunakan huruf alfabet Latin.", hskLevel = 5)
                    ),
                    exercises = bab111Stage5Part1Exercises,
                    exercisesPart1 = bab111Stage5Part1Exercises,
                    exercisesPart2 = bab111Stage5Part2Exercises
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
                PathNode("u112_n1", "Pujian, Perlakuan & Menunggu", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u112_l1"),
                PathNode("u112_n2", "Salam Hormat & Tamu Utama", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u112_l2"),
                PathNode("u112_n3", "Harapan, Relasi & Privasi", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u112_l3"),
                PathNode("u112_n4", "Nyonya, Mundur & Menyambut", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u112_l4"),
                PathNode("u112_n5", "Tuan Rumah, Mutu & Hormat", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u112_l5"),
                PathNode("u112_n6", "Kuis Cerita Bab 112", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u112_l1"),
                PathNode("u112_n7", "Review & Checkpoint Bab 112", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u112_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u112_l1",
                    title = "Pujian, Pengulangan, Perlakuan & Kesabaran",
                    subtitle = "Kosakata 称赞, 重复, 待遇, dan 等待",
                    grammarNote = "Apresiasi & interaksi profesional: 称赞 (chēngzàn - memuji), 重复 (chóngfù - mengulang), 待遇 (dàiyù - perlakuan/gaji), 等待 (děngdài - menunggu).",
                    newWords = listOf(
                        Word("w112_1", "称赞", "chēngzàn", "Memuji", "Kata Kerja", "客人们都称赞她热情周到的服务。", "Kèrénmen dōu chēngzàn tā rèqíng zhōudào de fúwù.", "Semua tamu memuji keramahannya dalam menjamu pengunjung.", hskLevel = 5),
                        Word("w112_2", "重复", "chóngfù", "Mengulang", "Kata Kerja", "不好意思没听清，请您重复一遍。", "Bùhǎoyìsi méi tīngqīng, qǐng nín chóngfù yí biàn.", "Maaf saya kurang jelas mendengar, tolong ulangi sekali lagi.", hskLevel = 5),
                        Word("w112_3", "待遇", "dàiyù", "Perlakuan / gaji", "Kata Benda", "这家公司提供的工资待遇非常优厚。", "Zhèjiā gōngsī tígōng de gōngzī dàiyù fēicháng yōuhòu.", "Perusahaan ini menawarkan gaji dan fasilitas yang sangat baik.", hskLevel = 5),
                        Word("w112_4", "等待", "děngdài", "Menunggu", "Kata Kerja", "乘客们在站台上耐心等待列车。", "Chéngkèmen zài zhàntái shang nàixīn děngdài lièchē.", "Para penumpang sedang menunggu kereta dengan tertib di peron.", hskLevel = 5)
                    ),
                    exercises = bab112Stage1Part1Exercises,
                    exercisesPart1 = bab112Stage1Part1Exercises,
                    exercisesPart2 = bab112Stage1Part2Exercises
                ),
                Lesson(
                    id = "u112_l2",
                    title = "Ungkapan Kehormatan & Menjamu Tamu",
                    subtitle = "Kosakata 光临, 贵姓, 嘉宾, dan 接待",
                    grammarNote = "Etiket penyambutan resmi: 光临 (guānglín - berkenan hadir), 贵姓 (guìxìng - marga Anda [hormat]), 嘉宾 (jiābīn - tamu kehormatan), 接待 (jiēdài - menjamu tamu).",
                    newWords = listOf(
                        Word("w112_5", "光临", "guānglín", "Berkenan hadir / selamat datang", "Kata Kerja", "欢迎光临本餐厅，请往这边请。", "Huānyíng guānglín běn cāntīng, qǐng wǎng zhèbiān qǐng.", "Selamat datang di restoran kami, silakan duduk di sebelah sini.", hskLevel = 5),
                        Word("w112_6", "贵姓", "guìxìng", "Marga Anda (hormat)", "Kata Benda", "请问这位先生，您贵姓呀？", "Qǐngwèn zhèwèi xiānsheng, nín guìxìng ya?", "Permisi Bapak, bolehkah saya tahu marga Anda?", hskLevel = 5),
                        Word("w112_7", "嘉宾", "jiābīn", "Tamu kehormatan", "Kata Benda", "今晚节目邀请了许多著名嘉宾出席。", "Jīnwǎn jiémù yāoqǐng le xǔduō zhùmíng jiābīn chūxí.", "Acara malam ini mengundang banyak tamu kehormatan terkenal.", hskLevel = 5),
                        Word("w112_8", "接待", "jiēdài", "Menjamu / menerima tamu", "Kata Kerja", "主人一家非常热情地接待了我们。", "Zhǔrén yìjiā fēicháng rèqíng de jiēdài le wǒmen.", "Keluarga tuan rumah menyambut dan menjamu kami dengan sangat hangat.", hskLevel = 5)
                    ),
                    exercises = bab112Stage2Part1Exercises,
                    exercisesPart1 = bab112Stage2Part1Exercises,
                    exercisesPart2 = bab112Stage2Part2Exercises
                ),
                Lesson(
                    id = "u112_l3",
                    title = "Penantian, Relasi Antarpribadi & Privasi",
                    subtitle = "Kosakata 期待, 人际, 诗人, dan 私人",
                    grammarNote = "Hubungan sosial & batas privasi: 期待 (qīdài - menantikan), 人际 (rénjì - antarpribadi), 诗人 (shīrén - penyair), 私人 (sīrén - pribadi/privat).",
                    newWords = listOf(
                        Word("w112_9", "期待", "qīdài", "Menantikan / berharap", "Kata Kerja", "我们都非常期待明年春天再次相聚。", "Wǒmen dōu fēicháng qīdài míngnián chūntiān zàicì xiāngjù.", "Kami semua sangat menantikan pertemuan kembali pada musim semi.", hskLevel = 5),
                        Word("w112_10", "人际", "rénjì", "Antarpribadi", "Kata Sifat", "和谐的人际关系让工作更加顺利。", "Héxié de rénjì guānxi ràng gōngzuò gèngjiā shùnlì.", "Hubungan antarpribadi yang harmonis membuat pekerjaan lebih lancar.", hskLevel = 5),
                        Word("w112_11", "诗人", "shīrén", "Penyair", "Kata Benda", "李白是中国唐代著名的伟大诗人。", "Lǐ Bái shì Zhōngguó Tángdài zhùmíng de wěidà shīrén.", "Li Bai adalah penyair termasyhur dari Dinasti Tang di Tiongkok.", hskLevel = 5),
                        Word("w112_12", "私人", "sīrén", "Pribadi / privat", "Kata Benda", "交往中我们必须尊重别人的私人空间。", "Jiāowǎng zhōng wǒmen bìxū zūnzhòng biérén de sīrén kōngjiān.", "Dalam pergaulan kita wajib menghormati ruang pribadi orang lain.", hskLevel = 5)
                    ),
                    exercises = bab112Stage3Part1Exercises,
                    exercisesPart1 = bab112Stage3Part1Exercises,
                    exercisesPart2 = bab112Stage3Part2Exercises
                ),
                Lesson(
                    id = "u112_l4",
                    title = "Sapaan Hormat & Penyambutan Hangat",
                    subtitle = "Kosakata 太太, 退, 迎, dan 迎接",
                    grammarNote = "Tata krama & penyambutan: 太太 (tàitai - nyonya/istri [hormat]), 退 (tuì - mundur/mengembalikan), 迎 (yíng - menyambut), 迎接 (yíngjiē - menyongsong).",
                    newWords = listOf(
                        Word("w112_13", "太太", "tàitai", "Nyonya / istri (hormat)", "Kata Benda", "王先生和王太太邀请我们去做客。", "Wáng xiānsheng hé Wáng tàitai yāoqǐng wǒmen qù zuòkè.", "Bapak dan Nyonya Wang mengundang kami makan malam di rumah mereka.", hskLevel = 5),
                        Word("w112_14", "退", "tuì", "Mundur / mengembalikan", "Kata Kerja", "因为行程改变，我只好把车票退了。", "Yīnwèi xíngchéng gǎibiàn, wǒ zhǐhǎo bǎ chēpiào tuì le.", "Karena jadwal berubah, saya harus mengembalikan tiket kereta itu.", hskLevel = 5),
                        Word("w112_15", "迎", "yíng", "Menyambut / menghadap", "Kata Kerja", "迎着清晨的阳光，我们快乐地奔跑。", "Yíng zhe qīngchén de yángguāng, wǒmen kuàilè de bēnpǎo.", "Sambil menghadap sinar matahari pagi, kami mulai berlari dengan semangat.", hskLevel = 5),
                        Word("w112_16", "迎接", "yíngjiē", "Menyambut / menyongsong", "Kata Kerja", "大家挂起红灯笼，迎接新年到来。", "Dàjiā guà qǐ hóng dēnglong, yíngjiē xīnnián dàolái.", "Semua warga menyalakan lampion untuk menyambut datangnya Tahun Baru.", hskLevel = 5)
                    ),
                    exercises = bab112Stage4Part1Exercises,
                    exercisesPart1 = bab112Stage4Part1Exercises,
                    exercisesPart2 = bab112Stage4Part2Exercises
                ),
                Lesson(
                    id = "u112_l5",
                    title = "Makna Besar, Tuan Rumah & Penghormatan",
                    subtitle = "Kosakata 重大, 主人, 注重, dan 尊敬",
                    grammarNote = "Nilai penghormatan & kualitas: 重大 (zhòngdà - besar/penting), 主人 (zhǔrén - tuan rumah), 注重 (zhùzhòng - mementingkan), 尊敬 (zūnjìng - menghormati).",
                    newWords = listOf(
                        Word("w112_17", "重大", "zhòngdà", "Besar / sangat penting", "Kata Sifat", "这项科学发现具有重大的意义。", "Zhèxiàng kēxué fāxiàn jùyǒu zhòngdà de yìyì.", "Penemuan ilmiah ini memiliki makna yang sangat besar bagi masyarakat.", hskLevel = 5),
                        Word("w112_18", "主人", "zhǔrén", "Tuan rumah / pemilik", "Kata Benda", "热情的主人为客人们泡了热茶。", "Rèqíng de zhǔrén wèi kèrénmen pào le rèchá.", "Tuan rumah menyeduh teh hijau hangat untuk seluruh tamu.", hskLevel = 5),
                        Word("w112_19", "注重", "zhùzhòng", "Mementingkan / memperhatikan", "Kata Kerja", "现代人越来越注重饮食营养与健康。", "Xiàndàirén yuèláiyuè zhùzhòng yǐnshí yíngyǎng yǔ jiànkāng.", "Masyarakat modern semakin memperhatikan kesehatan dan keseimbangan gizi.", hskLevel = 5),
                        Word("w112_20", "尊敬", "zūnjìng", "Menghormati", "Kata Kerja", "尊敬师长、孝敬父母是优良传统。", "Zūnjìng shīzhǎng, xiàojìng fùmǔ shì yōuliáng chuántǒng.", "Menghormati guru dan orang tua adalah tradisi luhur yang indah.", hskLevel = 5)
                    ),
                    exercises = bab112Stage5Part1Exercises,
                    exercisesPart1 = bab112Stage5Part1Exercises,
                    exercisesPart2 = bab112Stage5Part2Exercises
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
                PathNode("u113_n1", "Keluhan, Saling & Bising", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u113_l1"),
                PathNode("u113_n2", "Sebelumnya, Penting & Keliru", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u113_l2"),
                PathNode("u113_n3", "Redakan, Tipe & Konflik", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u113_l3"),
                PathNode("u113_n4", "Milik, Pecah & Kebiasaan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u113_l4"),
                PathNode("u113_n5", "Refund, Berjuang & Patuh", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u113_l5"),
                PathNode("u113_n6", "Kuis Cerita Bab 113", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u113_l1"),
                PathNode("u113_n7", "Review & Checkpoint Bab 113", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u113_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u113_l1",
                    title = "Keluhan, Saling Memahami & Arah",
                    subtitle = "Kosakata 抱怨, 彼此, 朝, dan 吵",
                    grammarNote = "Dinamika percakapan & perselisihan: 抱怨 (bàoyuàn - mengeluh), 彼此 (bǐcǐ - satu sama lain), 朝 (cháo - menghadap/menuju), 吵 (chǎo - bising/bertengkar).",
                    newWords = listOf(
                        Word("w113_1", "抱怨", "bàoyuàn", "Mengeluh", "Kata Kerja", "遇到问题应该想办法，而不是抱怨。", "Yùdào wèntí yīnggāi xiǎng bànfǎ, ér búshì bàoyuàn.", "Menghadapi masalah lebih baik mencari solusi daripada terus mengeluh.", hskLevel = 5),
                        Word("w113_2", "彼此", "bǐcǐ", "Satu sama lain", "Kata Ganti", "好朋友之间应该彼此理解、互相支持。", "Hǎopéngyou zhījiān yīnggāi bǐcǐ lǐjiě, hùxiāng zhīchí.", "Sahabat sejati hendaknya saling memahami dan mendukung satu sama lain.", hskLevel = 5),
                        Word("w113_3", "朝", "cháo", "Menghadap / menuju", "Kata Depan", "这间房间的窗户朝南，非常明亮。", "Zhè jiān fángjiān de chuānghu cháo nán, fēicháng míngliàng.", "Jendela kamar ini menghadap ke selatan sehingga sangat terang.", hskLevel = 5),
                        Word("w113_4", "吵", "chǎo", "Bising / bertengkar", "Kata Sifat", "外面太吵了，我们先关上窗户吧。", "Wàimiàn tài chǎo le, wǒmen xiān guān shang chuānghu ba.", "Di luar terlalu bising, mari kita tutup jendela sebentar.", hskLevel = 5)
                    ),
                    exercises = bab113Stage1Part1Exercises,
                    exercisesPart1 = bab113Stage1Part1Exercises,
                    exercisesPart2 = bab113Stage1Part2Exercises
                ),
                Lesson(
                    id = "u113_l2",
                    title = "Latar Masalah, Hal Penting & Klarifikasi",
                    subtitle = "Kosakata 此前, 大事, 搞, dan 怪",
                    grammarNote = "Klarifikasi masalah: 此前 (cǐqián - sebelum ini), 大事 (dàshì - urusan penting), 搞 (gǎo - mengurus/memahami), 怪 (guài - menyalahkan/aneh).",
                    newWords = listOf(
                        Word("w113_5", "此前", "cǐqián", "Sebelum ini", "Kata Benda", "此前我从未去过这座海滨城市。", "Cǐqián wǒ cóngwèi qùguo zhè zuò hǎibīn chéngshì.", "Sebelum ini saya belum pernah mengunjungi kota pesisir ini.", hskLevel = 5),
                        Word("w113_6", "大事", "dàshì", "Hal penting / urusan besar", "Kata Benda", "选择大学专业是人生中的一件大事。", "Xuǎnzé dàxué zhuānyè shì rénshēng zhōng de yí jiàn dàshì.", "Memilih jurusan kuliah adalah hal penting dalam hidup kita.", hskLevel = 5),
                        Word("w113_7", "搞", "gǎo", "Mengurus / melakukan", "Kata Kerja", "行动之前要先搞清楚问题的原因。", "Xíngdòng zhīqián yào xiān gǎo qīngchu wèntí de yuányīn.", "Kita harus memahami akar masalahnya terlebih dahulu sebelum bertindak.", hskLevel = 5),
                        Word("w113_8", "怪", "guài", "Menyalahkan / aneh", "Kata Kerja", "这件事都怪我，别怪他了。", "Zhè jiàn shì dōu guài wǒ, bié guài tā le.", "Kejadian ini sepenuhnya salahku, jangan menyalahkan dia.", hskLevel = 5)
                    ),
                    exercises = bab113Stage2Part1Exercises,
                    exercisesPart1 = bab113Stage2Part1Exercises,
                    exercisesPart2 = bab113Stage2Part2Exercises
                ),
                Lesson(
                    id = "u113_l3",
                    title = "Meredakan Ketegangan & Resolusi Konflik",
                    subtitle = "Kosakata 缓解, 类型, 骂, dan 矛盾",
                    grammarNote = "Resolusi & komunikasi damai: 缓解 (huǎnjiě - meredakan), 类型 (lèixíng - jenis/tipe), 骂 (mà - memarahi), 矛盾 (máodùn - konflik/kontradiksi).",
                    newWords = listOf(
                        Word("w113_9", "缓解", "huǎnjiě", "Meredakan / meringankan", "Kata Kerja", "听轻音乐能够有效缓解工作压力。", "Tīng qīngyīnyuè nénggòu yǒuxiào huǎnjiě gōngzuò yālì.", "Mendengarkan musik lembut dapat meredakan tekanan setelah bekerja.", hskLevel = 5),
                        Word("w113_10", "类型", "lèixíng", "Jenis / tipe", "Kata Benda", "周末你最喜欢看什么类型的电影？", "Zhōumò nǐ zuì xǐhuan kàn shénme lèixíng de diànyǐng?", "Film jenis apa yang paling sering kamu tonton saat akhir pekan?", hskLevel = 5),
                        Word("w113_11", "骂", "mà", "Memarahi", "Kata Kerja", "孩子犯错时不要急着骂，要耐心引导。", "Háizi fàncuò shí búyào jízhe mà, yào nàixīn yǐndǎo.", "Ketika anak berbuat salah, jangan langsung memarahi, bimbinglah dengan sabar.", hskLevel = 5),
                        Word("w113_12", "矛盾", "máodùn", "Konflik / kontradiksi", "Kata Benda", "坦诚沟通是化解矛盾最好的办法。", "Tǎnchéng gōutōng shì huàjiě máodùn zuì hǎo de bànfǎ.", "Komunikasi yang jujur adalah cara terbaik menyelesaikan konflik.", hskLevel = 5)
                    ),
                    exercises = bab113Stage3Part1Exercises,
                    exercisesPart1 = bab113Stage3Part1Exercises,
                    exercisesPart2 = bab113Stage3Part2Exercises
                ),
                Lesson(
                    id = "u113_l4",
                    title = "Kepemilikan, Kehati-hatian & Rutinitas",
                    subtitle = "Kosakata 扇, 属于, 碎, dan 通常",
                    grammarNote = "Aksi & kebiasaan: 扇 (shān - mengipasi), 属于 (shǔyú - milik/termasuk), 碎 (suì - pecah berkeping), 通常 (tōngcháng - biasanya).",
                    newWords = listOf(
                        Word("w113_13", "扇", "shān", "Mengipasi", "Kata Kerja", "夏夜奶奶坐在院子里轻轻扇风。", "Xiàyè nǎinai zuò zài yuànzi lǐ qīngqīng shān fēng.", "Malam musim panas nenek duduk di halaman sambil mengipasi angin.", hskLevel = 5),
                        Word("w113_14", "属于", "shǔyú", "Milik / termasuk", "Kata Kerja", "今天的胜利属于团队的每一位成员。", "Jīntiān de shènglì shǔyú tuánduì de měi yí wèi chéngyuán.", "Kemenangan hari ini adalah milik seluruh anggota tim.", hskLevel = 5),
                        Word("w113_15", "碎", "suì", "Pecah berkeping", "Kata Sifat", "玻璃杯掉在地上摔碎了。", "Bōlibēi diào zài dìshang shuāi suì le.", "Gelas kaca itu jatuh ke lantai dan langsung pecah berkeping.", hskLevel = 5),
                        Word("w113_16", "通常", "tōngcháng", "Biasanya / umumnya", "Kata Keterangan", "工作日我通常早上六点准时起床。", "Gōngzuòrì wǒ tōngcháng zǎoshang liùdiǎn zhǔnshí qǐchuáng.", "Pada hari kerja saya biasanya bangun pukul enam pagi.", hskLevel = 5)
                    ),
                    exercises = bab113Stage4Part1Exercises,
                    exercisesPart1 = bab113Stage4Part1Exercises,
                    exercisesPart2 = bab113Stage4Part2Exercises
                ),
                Lesson(
                    id = "u113_l5",
                    title = "Pengembalian, Perjuangan & Kepatuhan Aturan",
                    subtitle = "Kosakata 退还, 运气, 争取, dan 遵守",
                    grammarNote = "Ketertiban & tekad: 退还 (tuìhuán - mengembalikan uang), 运气 (yùnqi - keberuntungan), 争取 (zhēngqǔ - memperjuangkan), 遵守 (zūnshǒu - mematuhi).",
                    newWords = listOf(
                        Word("w113_17", "退还", "tuìhuán", "Mengembalikan uang / refund", "Kata Kerja", "商店已经全额退还了取消的订单费用。", "Shāngdiàn yǐjīng quán'é tuìhuán le qǔxiāo de dìngdān fèiyòng.", "Toko telah mengembalikan seluruh uang pesanan yang dibatalkan.", hskLevel = 5),
                        Word("w113_18", "运气", "yùnqi", "Keberuntungan", "Kata Benda", "成功不仅靠运气，更要靠努力。", "Chénggōng bùjǐn kào yùnqi, gèng yào kào nǔlì.", "Keberhasilan tidak hanya bergantung pada keberuntungan, melainkan kerja keras.", hskLevel = 5),
                        Word("w113_19", "争取", "zhēngqǔ", "Berusaha meraih", "Kata Kerja", "我们争取在月底之前完成这项任务。", "Wǒmen zhēngqǔ zài yuèdǐ zhīqián wánchéng zhè xiàng rènwu.", "Kami akan berusaha maksimal menyelesaikan proyek sebelum akhir bulan.", hskLevel = 5),
                        Word("w113_20", "遵守", "zūnshǒu", "Mematuhi", "Kata Kerja", "每个人都应该自觉遵守交通规则。", "Měige rén dōu yīnggāi zìjué zūnshǒu jiāotōng guīzé.", "Setiap warga wajib mematuhi peraturan lalu lintas demi keselamatan.", hskLevel = 5)
                    ),
                    exercises = bab113Stage5Part1Exercises,
                    exercisesPart1 = bab113Stage5Part1Exercises,
                    exercisesPart2 = bab113Stage5Part2Exercises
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
                PathNode("u114_n1", "Merawat, Tenang & Menghibur", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u114_l1"),
                PathNode("u114_n2", "Semangat, Tutup & Apresiasi", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u114_l2"),
                PathNode("u114_n3", "Ganti Rugi, Andalkan & Tempel", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u114_l3"),
                PathNode("u114_n4", "Simpati, Relevan & Percaya", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u114_l4"),
                PathNode("u114_n5", "Landasan, Hargai & Memandu", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u114_l5"),
                PathNode("u114_n6", "Kuis Cerita Bab 114", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u114_l1"),
                PathNode("u114_n7", "Review & Checkpoint Bab 114", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u114_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u114_l1",
                    title = "Kepedulian, Ketenangan & Menghibur Hati",
                    subtitle = "Kosakata 爱护, 安, 安慰, dan 宝贝",
                    grammarNote = "Perhatian & kenyamanan batin: 爱护 (àihù - merawat baik), 安 (ān - damai/tenang/pasang), 安慰 (ānwèi - menghibur), 宝贝 (bǎobèi - buah hati/pusaka).",
                    newWords = listOf(
                        Word("w114_1", "爱护", "àihù", "Merawat dengan baik", "Kata Kerja", "每个人都应该爱护自然环境。", "Měige rén dōu yīnggāi àihù zìrán huánjìng.", "Setiap orang hendaknya menjaga dan merawat lingkungan alam kita.", hskLevel = 5),
                        Word("w114_2", "安", "ān", "Damai / tenang / pasang", "Kata Sifat", "听说你平安到达，我心里终于安了。", "Tīngshuō nǐ píng'ān dàodá, wǒ xīnlǐ zhōngyú ān le.", "Mendengar kamu tiba dengan selamat, hatiku akhirnya terasa tenang.", hskLevel = 5),
                        Word("w114_3", "安慰", "ānwèi", "Menghibur", "Kata Kerja", "我难过时，朋友温暖的话总是安慰我。", "Wǒ nánguò shí, péngyou wēnnuǎn de huà zǒngshì ānwèi wǒ.", "Saat aku sedih, kata-kata lembut sahabat selalu menghiburku.", hskLevel = 5),
                        Word("w114_4", "宝贝", "bǎobèi", "Buah hati / pusaka", "Kata Benda", "这个可爱的小孩子是全家的宝贝。", "Zhège kě'ài de xiǎo háizi shì quánjiā de bǎobèi.", "Anak kecil yang lucu ini adalah buah hati seluruh keluarga.", hskLevel = 5)
                    ),
                    exercises = bab114Stage1Part1Exercises,
                    exercisesPart1 = bab114Stage1Part1Exercises,
                    exercisesPart2 = bab114Stage1Part2Exercises
                ),
                Lesson(
                    id = "u114_l2",
                    title = "Semangat, Penutupan & Penghargaan",
                    subtitle = "Kosakata 鼓, 关闭, 奖励, dan 梨",
                    grammarNote = "Dorongan & apresiasi: 鼓 (gǔ - genderang/dorong semangat), 关闭 (guānbì - menutup), 奖励 (jiǎnglì - penghargaan), 梨 (lí - buah pir).",
                    newWords = listOf(
                        Word("w114_5", "鼓", "gǔ", "Genderang / dorong", "Kata Benda", "广场上响起了热闹欢快的鼓声。", "Guǎngchǎng shang xiǎngqǐ le rènao huānkuài de gǔshēng.", "Suara genderang perayaan bergema meriah di tengah alun-alun kota.", hskLevel = 5),
                        Word("w114_6", "关闭", "guānbì", "Menutup", "Kata Kerja", "离开办公室前，记得关闭所有电脑。", "Líkāi bàngōngshì qián, jìde guānbì suǒyǒu diànnǎo.", "Sebelum meninggalkan kantor, ingat untuk mematikan dan menutup komputer.", hskLevel = 5),
                        Word("w114_7", "奖励", "jiǎnglì", "Memberi penghargaan", "Kata Kerja", "学校给成绩优秀的学生颁发奖励。", "Xuéxiào gěi chéngjì yōuxiù de xuésheng bānfā jiǎnglì.", "Sekolah memberikan penghargaan kepada siswa yang rajin dan berprestasi.", hskLevel = 5),
                        Word("w114_8", "梨", "lí", "Buah pir", "Kata Benda", "秋天刚摘下来的梨又脆又甜。", "Qiūtiān gāng zhāi xiàlái de lí yòu cuì yòu tián.", "Buah pir musim gugur ini sangat segar, renyah, dan manis.", hskLevel = 5)
                    ),
                    exercises = bab114Stage2Part1Exercises,
                    exercisesPart1 = bab114Stage2Part1Exercises,
                    exercisesPart2 = bab114Stage2Part2Exercises
                ),
                Lesson(
                    id = "u114_l3",
                    title = "Tanggung Jawab, Landasan & Kemampuan",
                    subtitle = "Kosakata 赔, 凭, 凭借, dan 贴",
                    grammarNote = "Tanggung jawab & bukti: 赔 (péi - mengganti rugi), 凭 (píng - berdasarkan/tunjukkan), 凭借 (píngjiè - mengandalkan), 贴 (tiē - menempelkan).",
                    newWords = listOf(
                        Word("w114_9", "赔", "péi", "Mengganti rugi", "Kata Kerja", "不小心弄坏别人东西，应该主动赔。", "Bù xiǎoxīn nònghuài biérén dōngxi, yīnggāi zhǔdòng péi.", "Jika tidak sengaja memecahkan barang orang, kita harus bertanggung jawab menggantinya.", hskLevel = 5),
                        Word("w114_10", "凭", "píng", "Berdasarkan / tunjukkan", "Kata Depan", "学生凭学生证可以购买半价门票。", "Xuésheng píng xuéshengzhèng kěyǐ gòumǎi bànjià ménpiào.", "Siswa dapat membeli tiket setengah harga dengan menunjukkan kartu pelajar.", hskLevel = 5),
                        Word("w114_11", "凭借", "píngjiè", "Mengandalkan", "Kata Kerja", "他凭借多年的坚持，终于赢得金牌。", "Tā píngjiè duōnián de jiānchí, zhōngyú yíngdé jīnpái.", "Dengan mengandalkan ketekunan, ia akhirnya meraih medali emas.", hskLevel = 5),
                        Word("w114_12", "贴", "tiē", "Menempelkan", "Kata Kerja", "春节前，家家户户都在门上贴红春联。", "Chūnjié qián, jiājiāhùhù dōu zài ménshang tiē hóng chūnlián.", "Menjelang Tahun Baru Imlek, semua keluarga menempelkan kuplet merah di pintu.", hskLevel = 5)
                    ),
                    exercises = bab114Stage3Part1Exercises,
                    exercisesPart1 = bab114Stage3Part1Exercises,
                    exercisesPart2 = bab114Stage3Part2Exercises
                ),
                Lesson(
                    id = "u114_l4",
                    title = "Simpati, Keterkaitan & Kepercayaan",
                    subtitle = "Kosakata 同情, 相关, 信任, dan 信用",
                    grammarNote = "Empati & integritas: 同情 (tóngqíng - bersimpati), 相关 (xiāngguān - berkaitan), 信任 (xìnrèn - mempercayai), 信用 (xìnyòng - kredibilitas).",
                    newWords = listOf(
                        Word("w114_13", "同情", "tóngqíng", "Bersimpati", "Kata Kerja", "听闻他的遭遇，大家都非常同情。", "Tīngwén tā de zāoyù, dàjiā dōu fēicháng tóngqíng.", "Mendengar musibah yang dialaminya, semua orang merasa sangat bersimpati.", hskLevel = 5),
                        Word("w114_14", "相关", "xiāngguān", "Berkaitan / relevan", "Kata Kerja", "明天面试前，请准备好所有相关资料。", "Míngtiān miànshì qián, qǐng zhǔnbèi hǎo suǒyǒu xiāngguān zīliào.", "Silakan siapkan seluruh dokumen terkait sebelum wawancara besok.", hskLevel = 5),
                        Word("w114_15", "信任", "xìnrèn", "Mempercayai", "Kata Kerja", "感谢你的信任，我一定认真完成任务。", "Gǎnxiè nǐ de xìnrèn, wǒ yídìng rènzhēn wánchéng rènwu.", "Terima kasih atas kepercayaanmu, saya pasti menuntaskan tugas ini.", hskLevel = 5),
                        Word("w114_16", "信用", "xìnyòng", "Kredibilitas / kredit", "Kata Benda", "做生意讲信用是最宝贵的财富。", "Zuòshēngyi jiǎng xìnyòng shì zuì bǎoguì de cáifù.", "Dalam berbisnis, menjaga kredibilitas adalah aset paling berharga.", hskLevel = 5)
                    ),
                    exercises = bab114Stage4Part1Exercises,
                    exercisesPart1 = bab114Stage4Part1Exercises,
                    exercisesPart2 = bab114Stage4Part2Exercises
                ),
                Lesson(
                    id = "u114_l5",
                    title = "Landasan, Sandaran, Menghargai & Memandu",
                    subtitle = "Kosakata 依据, 依靠, 珍惜, dan 主持",
                    grammarNote = "Kemandirian & kepemimpinan: 依据 (yījù - dasar/berdasarkan), 依靠 (yīkào - sandaran/andalkan), 珍惜 (zhēnxī - menghargai), 主持 (zhǔchí - memandu acara).",
                    newWords = listOf(
                        Word("w114_17", "依据", "yījù", "Dasar / berdasarkan", "Kata Benda", "这项决定是依据准确调查结果做出的。", "Zhèxiàng juédìng shì yījù zhǔnquè diàochá jiéguǒ zuòchū de.", "Keputusan ini dibuat berdasarkan hasil survei yang akurat.", hskLevel = 5),
                        Word("w114_18", "依靠", "yīkào", "Bergantung / sandaran", "Kata Kerja", "年轻人要学会独立，依靠自己努力。", "Niánqīngrén yào xuéhuì dúlì, yīkào zìjǐ nǔlì.", "Pemuda harus belajar mandiri dan mengandalkan usaha sendiri.", hskLevel = 5),
                        Word("w114_19", "珍惜", "zhēnxī", "Menghargai / menjaga", "Kata Kerja", "我们应该珍惜宝贵的时间与友谊。", "Wǒmen yīnggāi zhēnxī bǎoguì de shíjiān yǔ yǒuyì.", "Kita harus menghargai setiap menit waktu belajar dan persahabatan.", hskLevel = 5),
                        Word("w114_20", "主持", "zhǔchí", "Memandu acara / memimpin", "Kata Kerja", "今晚由她负责主持学校的周年晚会。", "Jīnwǎn yóu tā fùzé zhǔchí xuéxiào de zhōunián wǎnhuì.", "Malam ini ia dipercaya memandu acara perayaan tahunan kampus.", hskLevel = 5)
                    ),
                    exercises = bab114Stage5Part1Exercises,
                    exercisesPart1 = bab114Stage5Part1Exercises,
                    exercisesPart2 = bab114Stage5Part2Exercises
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
                PathNode("u115_n1", "Garpu, Panjang, Jeruk & Gaya", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u115_l1"),
                PathNode("u115_n2", "Jeruk, Lebar, Bel & Pria", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u115_l2"),
                PathNode("u115_n3", "Kipas, Tipe, Ajukan & Wakili", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u115_l3"),
                PathNode("u115_n4", "Kelinci, Pola Pikir & Citra", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u115_l4"),
                PathNode("u115_n5", "Model, Batas, Bambu & Cegah", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u115_l5"),
                PathNode("u115_n6", "Kuis Cerita Bab 115", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u115_l1"),
                PathNode("u115_n7", "Review & Checkpoint Bab 115", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u115_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u115_l1",
                    title = "Tata Meja, Ukuran & Gaya Khas",
                    subtitle = "Kosakata 叉子, 长度, 橙子, dan 风格",
                    grammarNote = "Gaya hidup & ukuran: 叉子 (chāzi - garpu), 长度 (chángdù - ukuran panjang), 橙子 (chéngzi - jeruk manis), 风格 (fēnggé - gaya khas).",
                    newWords = listOf(
                        Word("w115_1", "叉子", "chāzi", "Garpu", "Kata Benda", "吃西餐时我们习惯用刀和叉子。", "Chī xīcān shí wǒmen xíguàn yòng dāo hé chāzi.", "Saat makan hidangan Barat kita terbiasa memakai pisau dan garpu.", hskLevel = 5),
                        Word("w115_2", "长度", "chángdù", "Ukuran panjang", "Kata Benda", "请先量一下这张桌子的长度。", "Qǐng xiān liáng yíxià zhè zhāng zhuōzi de chángdù.", "Tolong ukur dulu panjang meja ini.", hskLevel = 5),
                        Word("w115_3", "橙子", "chéngzi", "Jeruk manis", "Kata Benda", "这个季节的橙子又甜又多汁。", "Zhège jìjié de chéngzi yòu tián yòu duōzhī.", "Jeruk manis musim ini sangat manis dan berair.", hskLevel = 5),
                        Word("w115_4", "风格", "fēnggé", "Gaya khas", "Kata Benda", "这家咖啡馆的装修风格非常独特。", "Zhè jiā kāfēiguǎn de zhuāngxiū fēnggé fēicháng dútè.", "Gaya dekorasi kafe ini sangat unik.", hskLevel = 5)
                    ),
                    exercises = bab115Stage1Part1Exercises,
                    exercisesPart1 = bab115Stage1Part1Exercises,
                    exercisesPart2 = bab115Stage1Part2Exercises
                ),
                Lesson(
                    id = "u115_l2",
                    title = "Keseharian, Dimensi & Sosok Sosial",
                    subtitle = "Kosakata 橘子, 宽度, 铃, dan 男子",
                    grammarNote = "Observasi keseharian: 橘子 (júzi - jeruk mandarin), 宽度 (kuāndù - ukuran lebar), 铃 (líng - bel/lonceng), 男子 (nánzǐ - pria/laki-laki).",
                    newWords = listOf(
                        Word("w115_5", "橘子", "júzi", "Jeruk mandarin", "Kata Benda", "秋天到了，市场上摆满了橘子。", "Qiūtiān dào le, shìchǎng shang bǎimǎn le júzi.", "Musim gugur tiba, pasar dipenuhi jeruk mandarin.", hskLevel = 5),
                        Word("w115_6", "宽度", "kuāndù", "Ukuran lebar", "Kata Benda", "这条新公路的宽度超过二十米。", "Zhè tiáo xīn gōnglù de kuāndù chāoguò èrshí mǐ.", "Lebar jalan raya baru ini melebihi dua puluh meter.", hskLevel = 5),
                        Word("w115_7", "铃", "líng", "Bel / lonceng", "Kata Benda", "下课铃刚响，教室里就热闹起来。", "Xiàkè líng gāng xiǎng, jiàoshì lǐ jiù rènao qǐlái.", "Begitu bel pulang berbunyi, ruang kelas langsung menjadi ramai.", hskLevel = 5),
                        Word("w115_8", "男子", "nánzǐ", "Pria / laki-laki", "Kata Benda", "那位热心的男子主动帮老人提行李。", "Nàwèi rèxīn de nánzǐ zhǔdòng bāng lǎorén tí xíngli.", "Pria berhati hangat itu berinisiatif membantu lansia mengangkat koper.", hskLevel = 5)
                    ),
                    exercises = bab115Stage2Part1Exercises,
                    exercisesPart1 = bab115Stage2Part1Exercises,
                    exercisesPart2 = bab115Stage2Part2Exercises
                ),
                Lesson(
                    id = "u115_l3",
                    title = "Corak Tradisi, Pengajuan & Perwakilan",
                    subtitle = "Kosakata 扇子, 式, 提交, dan 替",
                    grammarNote = "Etika & administrasi: 扇子 (shànzi - kipas tangan), 式 (shì - akhiran gaya/tipe seperti 中式), 提交 (tíjiāo - menyerahkan), 替 (tì - menggantikan/mewakili).",
                    newWords = listOf(
                        Word("w115_9", "扇子", "shànzi", "Kipas tangan", "Kata Benda", "夏天乘凉时爷爷喜欢拿着一把扇子。", "Xiàtiān chéngliáng shí yéye xǐhuan názhe yì bǎ shànzi.", "Saat mencari sejuk di musim panas, kakek suka memegang kipas tangan.", hskLevel = 5),
                        Word("w115_10", "式", "shì", "Gaya / tipe", "Akhiran", "这座酒店融合了中式与现代建筑特色。", "Zhè zuò jiǔdiàn rónghé le Zhōngshì yǔ xiàndài jiànzhù tèsè.", "Hotel ini memadukan ciri arsitektur bergaya Tionghoa dan modern.", hskLevel = 5),
                        Word("w115_11", "提交", "tíjiāo", "Menyerahkan / mengajukan", "Kata Kerja", "请在周五下午之前提交项目报告。", "Qǐng zài zhōuwǔ xiàwǔ zhīqián tíjiāo xiàngmù bàogào.", "Harap menyerahkan laporan proyek sebelum Jumat sore.", hskLevel = 5),
                        Word("w115_12", "替", "tì", "Menggantikan / mewakili", "Kata Depan", "你今天生病了，我替你去开会吧。", "Nǐ jīntiān shēngbìng le, wǒ tì nǐ qù kāihuì ba.", "Kamu sakit hari ini, biar saya menggantikanmu pergi rapat.", hskLevel = 5)
                    ),
                    exercises = bab115Stage3Part1Exercises,
                    exercisesPart1 = bab115Stage3Part1Exercises,
                    exercisesPart2 = bab115Stage3Part2Exercises
                ),
                Lesson(
                    id = "u115_l4",
                    title = "Pola Pikir, Citra Diri & Fauna Dekat",
                    subtitle = "Kosakata 兔子, 心态, 形象, dan 鸭子",
                    grammarNote = "Sikap & reputasi: 兔子 (tùzi - kelinci), 心态 (xīntài - pola pikir), 形象 (xíngxiàng - citra/sosok), 鸭子 (yāzi - bebek).",
                    newWords = listOf(
                        Word("w115_13", "兔子", "tùzi", "Kelinci", "Kata Benda", "那只白色的小兔子正在草地上吃萝卜。", "Nà zhī báisè de xiǎo tùzi zhèngzài cǎodì shang chī luóbo.", "Kelinci kecil berwarna putih itu sedang makan wortel di padang rumput.", hskLevel = 5),
                        Word("w115_14", "心态", "xīntài", "Pola pikir / sikap mental", "Kata Benda", "面对挑战时保持乐观心态非常重要。", "Miànduì tiǎozhàn shí bǎochí lèguān xīntài fēicháng zhòngyào.", "Saat menghadapi tantangan, menjaga pola pikir optimis sangat penting.", hskLevel = 5),
                        Word("w115_15", "形象", "xíngxiàng", "Citra / sosok", "Kata Benda", "良好的职业形象能赢得客户的信赖。", "Liánghǎo de zhíyè xíngxiàng néng yíngdé kèhù de xìnlài.", "Citra profesional yang baik dapat memenangkan kepercayaan klien.", hskLevel = 5),
                        Word("w115_16", "鸭子", "yāzi", "Bebek", "Kata Benda", "几只鸭子正在清澈的湖面上自由游泳。", "Jǐ zhī yāzi zhèngzài qīngchè de húmiàn shang zìyóu yóuyǒng.", "Beberapa ekor bebek sedang berenang bebas di permukaan danau yang jernih.", hskLevel = 5)
                    ),
                    exercises = bab115Stage4Part1Exercises,
                    exercisesPart1 = bab115Stage4Part1Exercises,
                    exercisesPart2 = bab115Stage4Part2Exercises
                ),
                Lesson(
                    id = "u115_l5",
                    title = "Model Tren, Batas, Bambu & Pencegahan",
                    subtitle = "Kosakata 样式, 止, 竹子, dan 阻止",
                    grammarNote = "Estetika & pengendalian: 样式 (yàngshì - model/corak), 止 (zhǐ - berhenti/batas seperti 为止), 竹子 (zhúzi - bambu), 阻止 (zǔzhǐ - mencegah/menghentikan).",
                    newWords = listOf(
                        Word("w115_17", "样式", "yàngshì", "Model / corak", "Kata Benda", "这批新款服装的样式非常新颖时尚。", "Zhè pī xīnkuǎn fúzhuāng de yàngshì fēicháng xīnyǐng shíshàng.", "Model koleksi pakaian terbaru ini sangat segar dan modis.", hskLevel = 5),
                        Word("w115_18", "止", "zhǐ", "Berhenti / batas", "Kata Kerja", "目前为止所有筹备工作都进展顺利。", "Mùqián wéizhǐ suǒyǒu chóubèi gōngzuò dōu jìnzhǎn shùnlì.", "Hingga saat ini seluruh pekerjaan persiapan berjalan lancar.", hskLevel = 5),
                        Word("w115_19", "竹子", "zhúzi", "Bambu", "Kata Benda", "山坡上种满了翠绿挺拔的竹子。", "Shānpō shang zhòngmǎn le cuìlǜ tǐngbá de zhúzi.", "Di lereng bukit ditanami penuh bambu yang hijau zamrud dan tegak.", hskLevel = 5),
                        Word("w115_20", "阻止", "zǔzhǐ", "Mencegah / menghentikan", "Kata Kerja", "保安及时阻止了这起危险事故的发生。", "Bǎoān jíshí zǔzhǐ le zhè qǐ wēixiǎn shìgù de fāshēng.", "Petugas keamanan tepat waktu mencegah terjadinya kecelakaan berbahaya ini.", hskLevel = 5)
                    ),
                    exercises = bab115Stage5Part1Exercises,
                    exercisesPart1 = bab115Stage5Part1Exercises,
                    exercisesPart2 = bab115Stage5Part2Exercises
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
                PathNode("u116_n1", "Bangsal, Jendela & Hunian", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u116_l1"),
                PathNode("u116_n2", "Gudang, Interior & Ruang Baca", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u116_l2"),
                PathNode("u116_n3", "Kamar Tidur, Jas & Balkon", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u116_l3"),
                PathNode("u116_n4", "Kantor Pos, Hunian & Inap", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u116_l4"),
                PathNode("u116_n5", "Alamat, Dekorasi & Sewa", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u116_l5"),
                PathNode("u116_n6", "Kuis Cerita Bab 116", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u116_l1"),
                PathNode("u116_n7", "Review & Checkpoint Bab 116", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u116_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u116_l1",
                    title = "Ruang Rawat, Jendela & Tempat Tinggal",
                    subtitle = "Kosakata 病房, 窗台, 房屋, dan 居住",
                    grammarNote = "Ruang & bermukim: 病房 (bìngfáng - ruang rawat), 窗台 (chuāngtái - ambang jendela), 房屋 (fángwū - rumah/bangunan), 居住 (jūzhù - tinggal/bermukim).",
                    newWords = listOf(
                        Word("w116_1", "病房", "bìngfáng", "Ruang rawat / bangsal", "Kata Benda", "医院的病房里非常安静整洁。", "Yīyuàn de bìngfáng lǐ fēicháng ānjìng zhěngjié.", "Di dalam ruang rawat rumah sakit sangat tenang dan rapi.", hskLevel = 5),
                        Word("w116_2", "窗台", "chuāngtái", "Ambang jendela", "Kata Benda", "妈妈在窗台上摆了几盆鲜花。", "Māma zài chuāngtái shang bǎi le jǐ pén xiānhuā.", "Ibu meletakkan beberapa pot bunga segar di atas ambang jendela.", hskLevel = 5),
                        Word("w116_3", "房屋", "fángwū", "Rumah / bangunan", "Kata Benda", "这片社区的房屋设计既实用又美观。", "Zhè piàn shèqū de fángwū shèjì jì shíyòng yòu měiguān.", "Desain bangunan rumah di kawasan ini fungsional sekaligus indah.", hskLevel = 5),
                        Word("w116_4", "居住", "jūzhù", "Tinggal / bermukim", "Kata Kerja", "他们一家在这座海滨城市居住了十年。", "Tāmen yìjiā zài zhè zuò hǎibīn chéngshì jūzhù le shí nián.", "Keluarga mereka telah bermukim di kota pesisir ini selama sepuluh tahun.", hskLevel = 5)
                    ),
                    exercises = bab116Stage1Part1Exercises,
                    exercisesPart1 = bab116Stage1Part1Exercises,
                    exercisesPart2 = bab116Stage1Part2Exercises
                ),
                Lesson(
                    id = "u116_l2",
                    title = "Gudang, Bagian Dalam, Dinding & Ruang Baca",
                    subtitle = "Kosakata 库, 内部, 墙, dan 书房",
                    grammarNote = "Struktur ruang dalam: 库 (kù - gudang/penyimpanan), 内部 (nèibù - bagian dalam), 墙 (qiáng - dinding), 书房 (shūfáng - ruang baca/kerja).",
                    newWords = listOf(
                        Word("w116_5", "库", "kù", "Gudang / penyimpanan", "Kata Benda", "这批新货物已经整齐存入仓库库房。", "Zhè pī xīn huòwù yǐjīng zhěngqí cúnrù cāngkù kùfáng.", "Kiriman barang baru ini sudah disimpan rapi ke dalam gudang.", hskLevel = 5),
                        Word("w116_6", "内部", "nèibù", "Bagian dalam / internal", "Kata Benda", "这座建筑的内部结构非常宽敞明亮。", "Zhè zuò jiànzhù de nèibù jiégòu fēicháng kuānchǎng míngliàng.", "Struktur bagian dalam bangunan ini sangat luas dan terang.", hskLevel = 5),
                        Word("w116_7", "墙", "qiáng", "Dinding / tembok", "Kata Benda", "客厅的白墙上挂着一幅风景画。", "Kètīng de bái qiáng shang guàzhe yì fú fēngjǐnghuà.", "Di dinding putih ruang tamu tergantung sebuah lukisan pemandangan.", hskLevel = 5),
                        Word("w116_8", "书房", "shūfáng", "Ruang baca / kerja", "Kata Benda", "爸爸每天晚上都在书房里阅读和写作。", "Bàba měitiān wǎnshang dōu zài shūfáng lǐ yuèdú hé xiězuò.", "Ayah setiap malam membaca dan menulis di dalam ruang kerja.", hskLevel = 5)
                    ),
                    exercises = bab116Stage2Part1Exercises,
                    exercisesPart1 = bab116Stage2Part1Exercises,
                    exercisesPart2 = bab116Stage2Part2Exercises
                ),
                Lesson(
                    id = "u116_l3",
                    title = "Kamar Tidur, Busana Formal, Balkon & Malam",
                    subtitle = "Kosakata 卧室, 西装, 阳台, dan 夜间",
                    grammarNote = "Ruang istirahat & suasana: 卧室 (wòshì - kamar tidur), 西装 (xīzhuāng - setelan jas), 阳台 (yángtái - balkon), 夜间 (yèjiān - malam hari).",
                    newWords = listOf(
                        Word("w116_9", "卧室", "wòshì", "Kamar tidur", "Kata Benda", "这间卧室朝南，每天早上都充满阳光。", "Zhè jiān wòshì cháonán, měitiān zǎoshang dōu chōngmǎn yángguāng.", "Kamar tidur ini menghadap selatan, setiap pagi dipenuhi sinar matahari.", hskLevel = 5),
                        Word("w116_10", "西装", "xīzhuāng", "Setelan jas", "Kata Benda", "出席正式会议时他总是穿着笔挺的西装。", "Chūxí zhèngshì huìyì shí tā zǒngshì chuānzhe bǐtǐng de xīzhuāng.", "Saat menghadiri rapat formal, ia selalu mengenakan setelan jas yang rapi.", hskLevel = 5),
                        Word("w116_11", "阳台", "yángtái", "Balkon", "Kata Benda", "周末早晨我喜欢在阳台上喝茶看风景。", "Zhōumò zǎochén wǒ xǐhuan zài yángtái shang hēchá kàn fēngjǐng.", "Pagi akhir pekan saya suka minum teh dan melihat pemandangan di balkon.", hskLevel = 5),
                        Word("w116_12", "夜间", "yèjiān", "Malam hari", "Kata Benda", "夜间行车请注意安全并打开车灯。", "Yèjiān xíngchē qǐng zhùyì ānquán bìng dǎkāi chēdēng.", "Saat berkendara pada malam hari, harap perhatikan keselamatan dan nyalakan lampu mobil.", hskLevel = 5)
                    ),
                    exercises = bab116Stage3Part1Exercises,
                    exercisesPart1 = bab116Stage3Part1Exercises,
                    exercisesPart2 = bab116Stage3Part2Exercises
                ),
                Lesson(
                    id = "u116_l4",
                    title = "Layanan Pos, Cakupan, Hunian & Penginapan",
                    subtitle = "Kosakata 邮局, 在内, 住房, dan 住宿",
                    grammarNote = "Fasilitas & akomodasi: 邮局 (yóujú - kantor pos), 在内 (zàinèi - termasuk di dalamnya), 住房 (zhùfáng - hunian), 住宿 (zhùsù - penginapan).",
                    newWords = listOf(
                        Word("w116_13", "邮局", "yóujú", "Kantor pos", "Kata Benda", "我下午要去邮局给家乡的父母寄包裹。", "Wǒ xiàwǔ yào qù yóujú gěi jiāxiāng de fùmǔ jì bāoguǒ.", "Sore ini saya mau pergi ke kantor pos untuk mengirim paket ke orang tua di kampung.", hskLevel = 5),
                        Word("w116_14", "在内", "zàinèi", "Termasuk / di dalam", "Kata Benda", "包括早餐在内，这次旅行的费用很合理。", "Bāokuò zǎocān zàinèi, zhè cì lǚxíng de fèiyòng hěn hélǐ.", "Termasuk sarapan di dalamnya, biaya perjalanan kali ini sangat wajar.", hskLevel = 5),
                        Word("w116_15", "住房", "zhùfáng", "Hunian / perumahan", "Kata Benda", "近年来城市居民的住房条件得到了明显改善。", "Jìnniánlái chéngshì jūmín de zhùfáng tiáojiàn dédào le míngxiǎn gǎishàn.", "Belakangan ini kondisi hunian warga kota mengalami perbaikan yang nyata.", hskLevel = 5),
                        Word("w116_16", "住宿", "zhùsù", "Penginapan / menginap", "Kata Kerja", "主办方为远道而来的嘉宾安排了舒适的住宿。", "Zhǔbànfāng wèi yuǎndào'érlái de jiābīn ānpái le shūshì de zhùsù.", "Penyelenggara menyiapkan penginapan yang nyaman bagi tamu dari jauh.", hskLevel = 5)
                    ),
                    exercises = bab116Stage4Part1Exercises,
                    exercisesPart1 = bab116Stage4Part1Exercises,
                    exercisesPart2 = bab116Stage4Part2Exercises
                ),
                Lesson(
                    id = "u116_l5",
                    title = "Alamat, Dekorasi, Renovasi & Uang Sewa",
                    subtitle = "Kosakata 住址, 装饰, 装修, dan 租金",
                    grammarNote = "Menata & menyewa rumah: 住址 (zhùzhǐ - alamat tinggal), 装饰 (zhuāngshì - dekorasi), 装修 (zhuāngxiū - renovasi interior), 租金 (zūjīn - uang sewa).",
                    newWords = listOf(
                        Word("w116_17", "住址", "zhùzhǐ", "Alamat tinggal", "Kata Benda", "请在表格上清楚填写您的家庭住址。", "Qǐng zài biǎogé shang qīngchu tiánxiě nín de jiātíng zhùzhǐ.", "Silakan tulis dengan jelas alamat tinggal rumah Anda pada formulir.", hskLevel = 5),
                        Word("w116_18", "装饰", "zhuāngshì", "Dekorasi / menghias", "Kata Kerja", "节日来临前大家用彩灯装饰了整个客厅。", "Jiérì láilín qián dàjiā yòng cǎidēng zhuāngshì le zhěnggè kètīng.", "Menjelang hari raya, semua orang menghias seluruh ruang tamu dengan lampu warna-warni.", hskLevel = 5),
                        Word("w116_19", "装修", "zhuāngxiū", "Renovasi interior", "Kata Kerja", "新房子装修时我们专门选用了环保材料。", "Xīn fángzi zhuāngxiū shí wǒmen zhuānmén xuǎnyòng le huánbǎo cáiliào.", "Saat merenovasi rumah baru, kami khusus memilih bahan ramah lingkungan.", hskLevel = 5),
                        Word("w116_20", "租金", "zūjīn", "Uang sewa", "Kata Benda", "这套地铁附近公寓的每月租金很实惠。", "Zhè tào dìtiě fùjìn gōngyù de měiyuè zūjīn hěn shíhuì.", "Uang sewa bulanan apartemen di dekat stasiun kereta bawah tanah ini sangat terjangkau.", hskLevel = 5)
                    ),
                    exercises = bab116Stage5Part1Exercises,
                    exercisesPart1 = bab116Stage5Part1Exercises,
                    exercisesPart2 = bab116Stage5Part2Exercises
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
