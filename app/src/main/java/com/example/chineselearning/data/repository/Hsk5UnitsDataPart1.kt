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
        )
    )
}
