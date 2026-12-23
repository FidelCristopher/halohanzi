package com.example.chineselearning.data.repository

import androidx.compose.ui.graphics.Color
import com.example.chineselearning.data.model.Lesson
import com.example.chineselearning.data.model.NodeIconType
import com.example.chineselearning.data.model.PathNode
import com.example.chineselearning.data.model.UnitCourse
import com.example.chineselearning.data.model.Word

/**
 * HaloHanzi New HSK 5 Units — Part 2 (Bab 146 - Bab 185, owned by dev2).
 */
val hsk5UnitsPart2: List<UnitCourse> by lazy {
    val stories = LearningRepository.stories
    listOf(
        // BAB 146: Kampus, Kurikulum, Riset & Kehidupan Akademik (校园生活、课程体系与学术研究)
        UnitCourse(
            id = "unit_146",
            unitNumber = 146,
            title = "Kampus, Kurikulum, Riset & Kehidupan Akademik",
            subtitle = "Universitas, fakultas, profesor, kuliah, tesis, beasiswa, dan riset ilmiah tingkat HSK 5",
            bannerTitle = "Kampus & Riset",
            emoji = "🎓",
            level = "Level 146 (HSK 5)",
            story = stories.getOrElse(145) { stories.first() },
            nodes = listOf(
                PathNode("u146_n1", "Museum & Riset Lapangan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u146_l1"),
                PathNode("u146_n2", "Seminar & Riset Ilmiah", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u146_l2"),
                PathNode("u146_n3", "Tesis, Jurusan & SKS", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u146_l3"),
                PathNode("u146_n4", "Akademik & Inovasi Riset", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u146_l4"),
                PathNode("u146_n5", "Filsafat & Pendidikan", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u146_l5"),
                PathNode("u146_n6", "Kuis Cerita Bab 146", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u146_l1"),
                PathNode("u146_n7", "Review & Checkpoint Bab 146", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u146_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u146_l1",
                    title = "Museum, Riset Lapangan & Profesi Insinyur",
                    subtitle = "Kosakata 博物馆, 挡, 调研, dan 工程师",
                    grammarNote = "Kosakata fondasi riset & rekayasa: 博物馆 (bówùguǎn - museum), 挡 (dǎng - menghalangi/memblokir), 调研 (diàoyán - menyelidiki/riset lapangan), 工程师 (gōngchéngshī - insinyur).",
                    newWords = listOf(
                        Word("w146_1", "博物馆", "bówùguǎn", "Museum", "Benda", "这座博物馆珍藏着许多珍贵的古代文献。", "Zhè zuò bówùguǎn zhēncáng zhe xǔduō zhēnguì de gǔdài wénxiàn.", "Museum ini menyimpan banyak naskah kuno yang berharga."),
                        Word("w146_2", "挡", "dǎng", "Menghalangi / memblokir", "Kerja", "任何困难都挡不住我们追求知识的脚步。", "Rènhé kùnnan dōu dǎng bú zhù wǒmen zhuīqiú zhīshi de jiǎobù.", "Kesulitan apa pun tidak dapat menghalangi langkah kita mengejar ilmu."),
                        Word("w146_3", "调研", "diàoyán", "Menyelidiki / riset lapangan", "Kerja", "经过深入调研，团队找到了解决问题的关键。", "Jīngguò shēnrù diàoyán, tuánduì zhǎodào le jiějué wèntí de guānjiàn.", "Setelah riset lapangan mendalam, tim menemukan kunci penyelesaian masalah."),
                        Word("w146_4", "工程师", "gōngchéngshī", "Insinyur", "Benda", "毕业后，他想成为一名软件工程师。", "Bìyè hòu, tā xiǎng chéngwéi yì míng ruǎnjiàn gōngchéngshī.", "Setelah lulus, dia ingin menjadi seorang insinyur perangkat lunak.")
                    ),
                    exercises = bab146Stage1Part1Exercises,
                    exercisesPart1 = bab146Stage1Part1Exercises,
                    exercisesPart2 = bab146Stage1Part2Exercises
                ),
                Lesson(
                    id = "u146_l2",
                    title = "Ketelitian Metode, Seminar & Riset Ilmiah",
                    subtitle = "Kosakata 讲究, 讲座, 科研, dan 浏览",
                    grammarNote = "Aktivitas akademik kampus: 讲究 (jiǎngjiu - mengutamakan detail/metode), 讲座 (jiǎngzuò - kuliah umum/seminar), 科研 (kēyán - riset ilmiah), 浏览 (liúlǎn - menelusuri/membaca cepat).",
                    newWords = listOf(
                        Word("w146_5", "讲究", "jiǎngjiu", "Mengutamakan detail / halus", "Kerja / Sifat", "大学学习很讲究方法和独立思考。", "Dàxué xuéxí hěn jiǎngjiu fāngfǎ hé dúlì sīkǎo.", "Belajar di universitas sangat mengutamakan metode dan berpikir mandiri."),
                        Word("w146_6", "讲座", "jiǎngzuò", "Kuliah umum / seminar", "Benda", "今天下午礼堂有一场精彩的学术讲座。", "Jīntiān xiàwǔ lǐtáng yǒu yì chǎng jīngcǎi de xuéshù jiǎngzuò.", "Sore ini di aula ada kuliah umum akademik yang menarik."),
                        Word("w146_7", "科研", "kēyán", "Riset ilmiah", "Kerja", "学校每年投入大量经费支持科研项目。", "Xuéxiào měinián tóurù dàliàng jīngfèi zhīchí kēyán xiàngmù.", "Universitas tiap tahun menginvestasikan dana besar untuk proyek riset ilmiah."),
                        Word("w146_8", "浏览", "liúlǎn", "Menelusuri / membaca cepat", "Kerja", "先快速浏览全文，再仔细研读重点段落。", "Xiān kuàisù liúlǎn quánwén, zài zǐxì yándú zhòngdiǎn duànluò.", "Telusuri cepat seluruh teks dulu, lalu pelajari paragraf inti dengan saksama.")
                    ),
                    exercises = bab146Stage2Part1Exercises,
                    exercisesPart1 = bab146Stage2Part1Exercises,
                    exercisesPart2 = bab146Stage2Part2Exercises
                ),
                Lesson(
                    id = "u146_l3",
                    title = "Tesis, Prospek Karier, Jurusan & Kredit SKS",
                    subtitle = "Kosakata 论文, 前途, 系, dan 学分",
                    grammarNote = "Struktur kurikulum perguruan tinggi: 论文 (lùnwén - tesis/makalah), 前途 (qiántú - prospek masa depan), 系 (xì - jurusan/departemen), 学分 (xuéfēn - SKS/kredit akademik).",
                    newWords = listOf(
                        Word("w146_9", "论文", "lùnwén", "Tesis / makalah ilmiah", "Benda", "他的论文被国际知名期刊正式录用了。", "Tā de lùnwén bèi guójì zhīmíng qīkān zhèngshì lùyòng le.", "Makalah ilmiahnya resmi diterima oleh jurnal internasional ternama."),
                        Word("w146_10", "前途", "qiántú", "Masa depan / prospek", "Benda", "人工智能领域的发展前途非常广阔。", "Réngōngzhìnéng lǐngyù de fāzhǎn qiántú fēicháng guǎngkuò.", "Prospek perkembangan bidang kecerdasan buatan sangat luas."),
                        Word("w146_11", "系", "xì", "Jurusan / departemen", "Benda", "我姐姐是中文系的优秀学生。", "Wǒ jiějie shì Zhōngwén xì de yōuxiù xuésheng.", "Kakak perempuanku mahasiswa berprestasi di jurusan sastra Mandarin."),
                        Word("w146_12", "学分", "xuéfēn", "Kredit akademik (SKS)", "Benda", "学生必须修满规定学分才能顺利毕业。", "Xuésheng bìxū xiū mǎn guīdìng xuéfēn cáinéng shùnlì bìyè.", "Mahasiswa harus menuntaskan kredit akademik wajib agar lulus lancar.")
                    ),
                    exercises = bab146Stage3Part1Exercises,
                    exercisesPart1 = bab146Stage3Part1Exercises,
                    exercisesPart2 = bab146Stage3Part2Exercises
                ),
                Lesson(
                    id = "u146_l4",
                    title = "Tahun Akademik, Keilmuan, Sarjana & Inovasi",
                    subtitle = "Kosakata 学年, 学术, 学者, dan 研制",
                    grammarNote = "Komunitas ilmiah & pengembangan inovasi: 学年 (xuénián - tahun akademik), 学术 (xuéshù - akademik/keilmuan), 学者 (xuézhě - sarjana/cendekiawan), 研制 (yánzhì - meneliti & mengembangkan).",
                    newWords = listOf(
                        Word("w146_13", "学年", "xuénián", "Tahun akademik", "Benda", "上学年他凭借优异成绩获得了国家奖学金。", "Shàng xuénián tā píngjiè yōuyì chéngjì huòdé le guójiā jiǎngxuéjīn.", "Tahun akademik lalu dia meraih beasiswa nasional berkat nilai unggulnya."),
                        Word("w146_14", "学术", "xuéshù", "Akademik / keilmuan", "Benda", "这所大学的学术氛围很浓厚。", "Zhè suǒ dàxué de xuéshù fēnwéi hěn nónghòu.", "Suasana akademik di universitas ini sangat kental."),
                        Word("w146_15", "学者", "xuézhě", "Cendekiawan / sarjana", "Benda", "各国学者共同探讨全球气候变化。", "Gè guó xuézhě gòngtóng tàntǎo quánqiú qìhòu biànhuà.", "Para sarjana berbagai negara bersama membahas perubahan iklim global."),
                        Word("w146_16", "研制", "yánzhì", "Meneliti & mengembangkan", "Kerja", "实验室成功研制出新型环保电池。", "Shíyànshì chénggōng yánzhì chū xīnxíng huánbǎo diànchí.", "Laboratorium berhasil mengembangkan baterai ramah lingkungan jenis baru.")
                    ),
                    exercises = bab146Stage4Part1Exercises,
                    exercisesPart1 = bab146Stage4Part1Exercises,
                    exercisesPart2 = bab146Stage4Part2Exercises
                ),
                Lesson(
                    id = "u146_l5",
                    title = "Keterbatasan, Pendidikan Dini & Filsafat",
                    subtitle = "Kosakata 有限, 幼儿园, 哲学, dan 醉",
                    grammarNote = "Refleksi pendidikan sepanjang hayat: 有限 (yǒuxiàn - terbatas), 幼儿园 (yòu'éryuán - taman kanak-kanak), 哲学 (zhéxué - filsafat), 醉 (zuì - mabuk/terpesona dalam 陶醉).",
                    newWords = listOf(
                        Word("w146_17", "有限", "yǒuxiàn", "Terbatas", "Sifat", "时间有限，我们要珍惜每一天。", "Shíjiān yǒuxiàn, wǒmen yào zhēnxī měi yì tiān.", "Waktu terbatas, kita harus menghargai setiap hari."),
                        Word("w146_18", "幼儿园", "yòu'éryuán", "Taman kanak-kanak", "Benda", "幼儿园老师耐心教孩子唱歌和画画。", "Yòu'éryuán lǎoshī nàixīn jiāo háizi chànggē hé huàhuà.", "Guru taman kanak-kanak sabar mengajar anak-anak bernyanyi dan melukis."),
                        Word("w146_19", "哲学", "zhéxué", "Filsafat", "Benda", "读哲学书帮助我们深入思考人生。", "Dú zhéxué shū bāngzhù wǒmen shēnrù sīkǎo rénshēng.", "Membaca buku filsafat membantu kita berpikir mendalam tentang hidup."),
                        Word("w146_20", "醉", "zuì", "Mabuk / terpesona", "Kerja", "校园的秋景让游人陶醉不已。", "Xiàoyuán de qiūjǐng ràng yóurén táozuì bùyǐ.", "Pemandangan musim gugur kampus membuat para pengunjung terpesona.")
                    ),
                    exercises = bab146Stage5Part1Exercises,
                    exercisesPart1 = bab146Stage5Part1Exercises,
                    exercisesPart2 = bab146Stage5Part2Exercises
                )
            )
        )
    )
}
