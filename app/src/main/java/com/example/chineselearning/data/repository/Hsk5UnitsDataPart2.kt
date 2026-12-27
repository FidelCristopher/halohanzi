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
        ),
        // BAB 147: Literasi, Membaca, Menulis & Komposisi Teks (阅读理解、写作表达与文章结构)
        UnitCourse(
            id = "unit_147",
            unitNumber = 147,
            title = "Literasi, Membaca, Menulis & Komposisi Teks",
            subtitle = "Paragraf, judul, ringkasan, catatan, gaya tulis, dan struktur esai tingkat HSK 5",
            bannerTitle = "Literasi & Komposisi",
            emoji = "✍️",
            level = "Level 147 (HSK 5)",
            story = stories.getOrElse(146) { stories.first() },
            nodes = listOf(
                PathNode("u147_n1", "Judul & Ekspresi Teks", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u147_l1"),
                PathNode("u147_n2", "Perwakilan & Tenggat", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u147_l2"),
                PathNode("u147_n3", "Komposisi & Struktur Esai", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u147_l3"),
                PathNode("u147_n4", "Membaca Lantang & Menulis", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u147_l4"),
                PathNode("u147_n5", "Cetak, Kutipan & Tema", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u147_l5"),
                PathNode("u147_n6", "Kuis Cerita Bab 147", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u147_l1"),
                PathNode("u147_n7", "Review & Checkpoint Bab 147", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u147_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u147_l1",
                    title = "Judul, Ekspresi & Penegasan Gagasan",
                    subtitle = "Kosakata 必要, 标题, 表达, dan 表明",
                    grammarNote = "Fondasi komposisi tulisan: 必要 (bìyào - diperlukan), 标题 (biāotí - judul), 表达 (biǎodá - mengekspresikan), 表明 (biǎomíng - menunjukkan).",
                    newWords = listOf(
                        Word("w147_1", "必要", "bìyào", "Diperlukan / perlu", "Sifat", "写文章前，先列提纲非常必要。", "Xiě wénzhāng qián, xiān liè tígāng fēicháng bìyào.", "Sebelum menulis esai, sangat perlu menyusun kerangka dulu."),
                        Word("w147_2", "标题", "biāotí", "Judul", "Benda", "简洁的标题能立刻吸引读者注意。", "Jiǎnjié de biāotí néng lìkè xīyǐn dúzhě zhùyì.", "Judul yang ringkas dapat segera menarik perhatian pembaca."),
                        Word("w147_3", "表达", "biǎodá", "Mengekspresikan", "Kerja", "她善于用简洁语言表达自己的观点。", "Tā shànyú yòng jiǎnjié yǔyán biǎodá zìjǐ de guāndiǎn.", "Dia pandai mengekspresikan pendapatnya dengan bahasa ringkas."),
                        Word("w147_4", "表明", "biǎomíng", "Menunjukkan", "Kerja", "研究结果表明每天阅读能提升写作能力。", "Yánjiū jiéguǒ biǎomíng měitiān yuèdú néng tíshēng xiězuò nénglì.", "Hasil penelitian menunjukkan membaca tiap hari meningkatkan kemampuan menulis.")
                    ),
                    exercises = bab147Stage1Part1Exercises,
                    exercisesPart1 = bab147Stage1Part1Exercises,
                    exercisesPart2 = bab147Stage1Part2Exercises
                ),
                Lesson(
                    id = "u147_l2",
                    title = "Perwakilan, Kedatangan & Tenggat Waktu",
                    subtitle = "Kosakata 不要紧, 代表, 到达, dan 到期",
                    grammarNote = "Ekspresi situasi literasi & perpustakaan: 不要紧 (búyàojǐn - tidak masalah), 代表 (dàibiǎo - mewakili/perwakilan), 到达 (dàodá - tiba), 到期 (dàoqī - jatuh tempo/kedaluwarsa).",
                    newWords = listOf(
                        Word("w147_5", "不要紧", "búyàojǐn", "Tidak masalah", "Sifat", "写错一两个字不要紧，认真修改就好。", "Xiě cuò yì liǎng ge zì búyàojǐn, rènzhēn xiūgǎi jiù hǎo.", "Salah tulis satu dua huruf tidak masalah, perbaiki saja dengan teliti."),
                        Word("w147_6", "代表", "dàibiǎo", "Mewakili / perwakilan", "Benda / Kerja", "作为学生代表，她在开学典礼上发了言。", "Zuòwéi xuésheng dàibiǎo, tā zài kāixué diǎnlǐ shàng fā le yán.", "Sebagai perwakilan mahasiswa, dia berpidato di upacara pembukaan."),
                        Word("w147_7", "到达", "dàodá", "Tiba / mencapai", "Kerja", "我们上午九点准时到达市图书馆。", "Wǒmen shàngwǔ jiǔ diǎn zhǔnshí dàodá shì túshūguǎn.", "Kami tiba tepat pukul sembilan pagi di perpustakaan kota."),
                        Word("w147_8", "到期", "dàoqī", "Jatuh tempo / kedaluwarsa", "Kerja", "我在图书馆借的书明天就到期了。", "Wǒ zài túshūguǎn jiè de shū míngtiān jiù dàoqī le.", "Buku yang kupinjam di perpustakaan besok jatuh tempo.")
                    ),
                    exercises = bab147Stage2Part1Exercises,
                    exercisesPart1 = bab147Stage2Part1Exercises,
                    exercisesPart2 = bab147Stage2Part2Exercises
                ),
                Lesson(
                    id = "u147_l3",
                    title = "Komposisi, Topik, Catatan & Struktur Teks",
                    subtitle = "Kosakata 构成, 话题, 记录, dan 结构",
                    grammarNote = "Anatomi wacana tertulis: 构成 (gòuchéng - membentuk/komposisi), 话题 (huàtí - topik bahasan), 记录 (jìlù - mencatat/catatan), 结构 (jiégòu - struktur).",
                    newWords = listOf(
                        Word("w147_9", "构成", "gòuchéng", "Membentuk / komposisi", "Kerja / Benda", "完整文章由开头、正文和结尾构成。", "Wánzhěng wénzhāng yóu kāitóu, zhèngwén hé jiéwěi gòuchéng.", "Artikel utuh dibentuk oleh pembuka, isi, dan penutup."),
                        Word("w147_10", "话题", "huàtí", "Topik bahasan", "Benda", "我们回到主要话题，不要跑题。", "Wǒmen huídào zhǔyào huàtí, búyào pǎotí.", "Mari kembali ke topik utama, jangan melebar."),
                        Word("w147_11", "记录", "jìlù", "Mencatat / catatan", "Kerja / Benda", "我习惯在本子上记录好句子。", "Wǒ xíguàn zài běnzi shàng jìlù hǎo jùzi.", "Saya terbiasa mencatat kalimat bagus di buku catatan."),
                        Word("w147_12", "结构", "jiégòu", "Struktur", "Benda", "这篇作文结构清晰，读者一目了然。", "Zhè piān zuòwén jiégòu qīngxī, dúzhě yímùliǎorán.", "Struktur esai ini jelas sehingga pembaca langsung paham.")
                    ),
                    exercises = bab147Stage3Part1Exercises,
                    exercisesPart1 = bab147Stage3Part1Exercises,
                    exercisesPart2 = bab147Stage3Part2Exercises
                ),
                Lesson(
                    id = "u147_l4",
                    title = "Menjaga, Membaca Lantang & Seni Menulis",
                    subtitle = "Kosakata 看, 念, 特殊, dan 写作",
                    grammarNote = "Pelafalan khusus & gaya tulis: 看 (kān - menjaga/mengawasi, berbeda nada dengan kàn), 念 (niàn - membaca lantang), 特殊 (tèshū - khusus/istimewa), 写作 (xiězuò - menulis/mengarang).",
                    newWords = listOf(
                        Word("w147_13", "看", "kān", "Menjaga / mengawasi", "Kerja", "请帮我看一下书包和笔记本。", "Qǐng bāng wǒ kān yíxià shūbāo hé bǐjìběn.", "Tolong bantu jaga tas dan buku catatanku sebentar."),
                        Word("w147_14", "念", "niàn", "Membaca lantang", "Kerja", "老师请同学们大声念课文第一段。", "Lǎoshī qǐng tóngxuémen dàshēng niàn kèwén dìyī duàn.", "Guru meminta siswa membaca lantang paragraf pertama teks."),
                        Word("w147_15", "特殊", "tèshū", "Khusus / istimewa", "Sifat", "这个词在语境中有特殊含义。", "Zhège cí zài yǔjìng zhōng yǒu tèshū hányì.", "Kata ini memiliki makna khusus dalam konteks tersebut."),
                        Word("w147_16", "写作", "xiězuò", "Menulis / mengarang", "Kerja", "多读好书对提升写作水平很有帮助。", "Duō dú hǎo shū duì tíshēng xiězuò shuǐpíng hěn yǒu bāngzhù.", "Banyak membaca buku bagus sangat membantu kemampuan menulis.")
                    ),
                    exercises = bab147Stage4Part1Exercises,
                    exercisesPart1 = bab147Stage4Part1Exercises,
                    exercisesPart2 = bab147Stage4Part2Exercises
                ),
                Lesson(
                    id = "u147_l5",
                    title = "Percetakan, Manfaat Literasi, Kutipan & Tema",
                    subtitle = "Kosakata 印刷, 有益, 摘, dan 主题",
                    grammarNote = "Sintesis literasi tingkat HSK 5: 印刷 (yìnshuā - mencetak), 有益 (yǒuyì - bermanfaat), 摘 (zhāi - memetik/mengutip dalam 摘录), 主题 (zhǔtí - tema utama).",
                    newWords = listOf(
                        Word("w147_17", "印刷", "yìnshuā", "Mencetak", "Kerja", "古代印刷术推动了书籍的传播。", "Gǔdài yìnshuā shù tuīdòng le shūjí de chuánbō.", "Teknik cetak kuno mendorong penyebaran buku."),
                        Word("w147_18", "有益", "yǒuyì", "Bermanfaat", "Sifat", "阅读历史书籍对增长见识十分有益。", "Yuèdú lìshǐ shūjí duì zēngzhǎng jiànshi shífēn yǒuyì.", "Membaca buku sejarah sangat bermanfaat menambah wawasan."),
                        Word("w147_19", "摘", "zhāi", "Memetik / mengutip", "Kerja", "她从名著里摘录了优美段落。", "Tā cóng míngzhù lǐ zhāilù le yōuměi duànluò.", "Dia mengutip paragraf-paragraf indah dari karya klasik itu."),
                        Word("w147_20", "主题", "zhǔtí", "Tema utama", "Benda", "整篇作文紧紧围绕友谊这个主题。", "Zhěng piān zuòwén jǐnjǐn wéirào yǒuyì zhège zhǔtí.", "Seluruh esai ini berpusat erat pada tema persahabatan.")
                    ),
                    exercises = bab147Stage5Part1Exercises,
                    exercisesPart1 = bab147Stage5Part1Exercises,
                    exercisesPart2 = bab147Stage5Part2Exercises
                )
            )
        ),
        // BAB 148: Linguistik, Kosakata, Terjemahan & Retorika (语言文字、翻译沟通与修辞)
        UnitCourse(
            id = "unit_148",
            unitNumber = 148,
            title = "Linguistik, Kosakata, Terjemahan & Retorika",
            subtitle = "Tata bahasa, aksara, pelafalan, kosakata, terjemahan, kaligrafi, dan kata bantu bilangan HSK 5",
            bannerTitle = "Linguistik & Retorika",
            emoji = "🗣️",
            level = "Level 148 (HSK 5)",
            story = stories.getOrElse(147) { stories.first() },
            nodes = listOf(
                PathNode("u148_n1", "Kosakata & Pelafalan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u148_l1"),
                PathNode("u148_n2", "Terjemahan, Lirik & Audio", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u148_l2"),
                PathNode("u148_n3", "Kaligrafi & Kekhasan Bahasa", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u148_l3"),
                PathNode("u148_n4", "Makna & Cara Pemakaian", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u148_l4"),
                PathNode("u148_n5", "Sastra, Fonetik & Nuansa", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u148_l5"),
                PathNode("u148_n6", "Kuis Cerita Bab 148", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u148_l1"),
                PathNode("u148_n7", "Review & Checkpoint Bab 148", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u148_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u148_l1",
                    title = "Kosakata, Pelafalan & Satuan Berat",
                    subtitle = "Kosakata 词汇, 读音, 吨, dan 发音",
                    grammarNote = "Fondasi fonologi & leksikon: 词汇 (cíhuì - kosakata), 读音 (dúyīn - pelafalan bacaan), 吨 (dūn - ton), 发音 (fāyīn - pengucapan).",
                    newWords = listOf(
                        Word("w148_1", "词汇", "cíhuì", "Kosakata", "Benda", "掌握丰富词汇让汉语表达更流畅。", "Zhǎngwò fēngfù cíhuì ràng Hànyǔ biǎodá gèng liúchàng.", "Menguasai kosakata kaya membuat ekspresi Mandarin lebih lancar."),
                        Word("w148_2", "读音", "dúyīn", "Pelafalan bacaan", "Benda", "有些汉字在不同语境中读音不同。", "Yǒuxiē Hànzì zài bùtóng yǔjìng zhōng dúyīn bùtóng.", "Beberapa aksara Mandarin memiliki pelafalan berbeda di konteks berbeda."),
                        Word("w148_3", "吨", "dūn", "Ton", "Satuan", "这艘货轮一次可以运载五千吨货物。", "Zhè sōu huòlún yí cì kěyǐ yùnzài wǔ qiān dūn huòwù.", "Kapal kargo ini sekali jalan dapat mengangkut 5.000 ton barang."),
                        Word("w148_4", "发音", "fāyīn", "Pengucapan / melafalkan", "Kerja / Benda", "她的汉语发音非常标准动听。", "Tā de Hànyǔ fāyīn fēicháng biāozhǔn dòngtīng.", "Pengucapan bahasa Mandarinnya sangat standar dan merdu.")
                    ),
                    exercises = bab148Stage1Part1Exercises,
                    exercisesPart1 = bab148Stage1Part1Exercises,
                    exercisesPart2 = bab148Stage1Part2Exercises
                ),
                Lesson(
                    id = "u148_l2",
                    title = "Terjemahan, Lirik, Edisi & Rekaman Audio",
                    subtitle = "Kosakata 翻, 歌词, 届, dan 录音",
                    grammarNote = "Media bahasa & audio: 翻 (fān - membalik/menerjemahkan), 歌词 (gēcí - lirik lagu), 届 (jiè - satuan angkatan/edisi), 录音 (lùyīn - merekam/rekaman).",
                    newWords = listOf(
                        Word("w148_5", "翻", "fān", "Membalik / menerjemahkan", "Kerja", "她把这首诗歌翻成了流畅的印尼语。", "Tā bǎ zhè shǒu shīgē fān chéng le liúchàng de Yìnníyǔ.", "Dia menerjemahkan puisi ini ke bahasa Indonesia yang mengalir."),
                        Word("w148_6", "歌词", "gēcí", "Lirik lagu", "Benda", "这首中文歌的歌词非常优美。", "Zhè shǒu Zhōngwén gē de gēcí fēicháng yōuměi.", "Lirik lagu Mandarin ini sangat indah."),
                        Word("w148_7", "届", "jiè", "Satuan angkatan / edisi", "Satuan", "第十届汉语演讲比赛吸引了许多选手。", "Dìshí jiè Hànyǔ yǎnjiǎng bǐsài xīyǐn le xǔduō xuǎnshǒu.", "Lomba pidato Mandarin edisi ke-10 menarik banyak peserta."),
                        Word("w148_8", "录音", "lùyīn", "Merekam / rekaman audio", "Kerja / Benda", "我用手机录音来检查自己的声调。", "Wǒ yòng shǒujī lùyīn lái jiǎnchá zìjǐ de shēngdiào.", "Saya merekam dengan ponsel untuk memeriksa nada saya.")
                    ),
                    exercises = bab148Stage2Part1Exercises,
                    exercisesPart1 = bab148Stage2Part1Exercises,
                    exercisesPart2 = bab148Stage2Part2Exercises
                ),
                Lesson(
                    id = "u148_l3",
                    title = "Kata Bantu Bilangan, Kaligrafi & Kekhasan",
                    subtitle = "Kosakata 匹, 书法, 束, dan 特有",
                    grammarNote = "Seni aksara & kata bantu bilangan presisi: 匹 (pǐ - kuda/kain), 书法 (shūfǎ - kaligrafi), 束 (shù - ikat bunga/berkas cahaya), 特有 (tèyǒu - khas/unik milik).",
                    newWords = listOf(
                        Word("w148_9", "匹", "pǐ", "Satuan kuda / kain", "Satuan", "草原上有一匹白马在奔跑。", "Cǎoyuán shàng yǒu yì pǐ báimǎ zài bēnpǎo.", "Di padang rumput ada seekor kuda putih berlari."),
                        Word("w148_10", "书法", "shūfǎ", "Kaligrafi", "Benda", "爷爷每天早上在书房练习中国书法。", "Yéye měitiān zǎoshang zài shūfáng liànxí Zhōngguó shūfǎ.", "Kakek tiap pagi berlatih kaligrafi Tiongkok di ruang belajar."),
                        Word("w148_11", "束", "shù", "Satuan ikat / berkas", "Satuan", "教师节那天，学生送给老师一束鲜花。", "Jiàoshījié nà tiān, xuésheng sòng gěi lǎoshī yí shù xiānhuā.", "Di Hari Guru, siswa memberi guru seikat bunga segar."),
                        Word("w148_12", "特有", "tèyǒu", "Khas / unik milik", "Sifat", "成语是汉语特有的语言魅力。", "Chéngyǔ shì Hànyǔ tèyǒu de yǔyán mèilì.", "Peribahasa adalah daya tarik khas bahasa Mandarin.")
                    ),
                    exercises = bab148Stage3Part1Exercises,
                    exercisesPart1 = bab148Stage3Part1Exercises,
                    exercisesPart2 = bab148Stage3Part2Exercises
                ),
                Lesson(
                    id = "u148_l4",
                    title = "Skala, Konstruksi, Makna & Pemakaian Kata",
                    subtitle = "Kosakata 小型, 修建, 意义, dan 用法",
                    grammarNote = "Presisi semantik & gramatika: 小型 (xiǎoxíng - skala kecil), 修建 (xiūjiàn - membangun), 意义 (yìyì - makna/arti penting), 用法 (yòngfǎ - cara pemakaian).",
                    newWords = listOf(
                        Word("w148_13", "小型", "xiǎoxíng", "Skala kecil / kompak", "Sifat", "我们每周五举办小型翻译研讨会。", "Wǒmen měi zhōuwǔ jǔbàn xiǎoxíng fānyì yántǎo huì.", "Kami tiap Jumat mengadakan lokakarya terjemahan skala kecil."),
                        Word("w148_14", "修建", "xiūjiàn", "Membangun", "Kerja", "学校新修建了一座外语图书馆。", "Xuéxiào xīn xiūjiàn le yí zuò wàiyǔ túshūguǎn.", "Universitas baru membangun sebuah perpustakaan bahasa asing."),
                        Word("w148_15", "意义", "yìyì", "Makna / arti penting", "Benda", "理解成语的深层意义需要了解历史。", "Lǐjiě chéngyǔ de shēncéng yìyì xūyào liǎojiě lìshǐ.", "Memahami makna mendalam peribahasa perlu mengenal sejarah."),
                        Word("w148_16", "用法", "yòngfǎ", "Cara pemakaian", "Benda", "这两个近义词的具体用法有区别。", "Zhè liǎng ge jìnyìcí de jùtǐ yòngfǎ yǒu qūbié.", "Cara pemakaian spesifik kedua sinonim ini berbeda.")
                    ),
                    exercises = bab148Stage4Part1Exercises,
                    exercisesPart1 = bab148Stage4Part1Exercises,
                    exercisesPart2 = bab148Stage4Part2Exercises
                ),
                Lesson(
                    id = "u148_l5",
                    title = "Bahasa-Sastra, Fonetik & Ekspresi Spontan",
                    subtitle = "Kosakata 语文, 语音, 糟, dan 阵",
                    grammarNote = "Sintesis linguistik HSK 5: 语文 (yǔwén - bahasa & sastra), 语音 (yǔyīn - fonetik/suara), 糟 (zāo - buruk/gawat), 阵 (zhèn - satuan embusan/tepuk tangan/hujan singkat).",
                    newWords = listOf(
                        Word("w148_17", "语文", "yǔwén", "Bahasa dan sastra", "Benda", "语文课帮助学生培养良好语感。", "Yǔwén kè bāngzhù xuésheng péiyǎng liánghǎo yǔgǎn.", "Pelajaran bahasa dan sastra membantu menumbuhkan rasa bahasa."),
                        Word("w148_18", "语音", "yǔyīn", "Fonetik / suara ujaran", "Benda", "打好语音基础对以后的口语交流至关重要。", "Dǎhǎo yǔyīn jīchǔ duì yǐhòu de kǒuyǔ jiāoliú zhìguānzhòngyào.", "Dasar fonetik yang kuat krusial bagi komunikasi lisan."),
                        Word("w148_19", "糟", "zāo", "Buruk / kacau", "Sifat", "糟了，我忘了保存翻译稿！", "Zāo le, wǒ wàng le bǎocún fānyì gǎo!", "Gawat, saya lupa menyimpan draf terjemahan!"),
                        Word("w148_20", "阵", "zhèn", "Satuan embusan / periode", "Satuan", "演讲结束后，全场响起一阵掌声。", "Yǎnjiǎng jiéshù hòu, quánchǎng xiǎngqǐ yí zhèn zhǎngshēng.", "Usai pidato, seluruh aula bergemuruh tepuk tangan.")
                    ),
                    exercises = bab148Stage5Part1Exercises,
                    exercisesPart1 = bab148Stage5Part1Exercises,
                    exercisesPart2 = bab148Stage5Part2Exercises
                )
            )
        ),
        // BAB 149: Logika, Analisis, Penalaran & Pembuktian (逻辑推理、分析判断与论证)
        UnitCourse(
            id = "unit_149",
            unitNumber = 149,
            title = "Logika, Analisis, Penalaran & Pembuktian",
            subtitle = "Analisis, bukti, kesimpulan, teori, hipotesis, konsep, dan pemikiran logis tingkat HSK 5",
            bannerTitle = "Logika & Analisis",
            emoji = "🧠",
            level = "Level 149 (HSK 5)",
            story = stories.getOrElse(148) { stories.first() },
            nodes = listOf(
                PathNode("u149_n1", "Komponen, Prinsip & Sebaran", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u149_l1"),
                PathNode("u149_n2", "Analisis, Rangkuman & Konsep", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u149_l2"),
                PathNode("u149_n3", "Pandangan & Kesimpulan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u149_l3"),
                PathNode("u149_n4", "Teori, Logika & Kejelasan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u149_l4"),
                PathNode("u149_n5", "Asas & Pembuktian Ilmiah", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u149_l5"),
                PathNode("u149_n6", "Kuis Cerita Bab 149", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u149_l1"),
                PathNode("u149_n7", "Review & Checkpoint Bab 149", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u149_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u149_l1",
                    title = "Keberlanjutan, Komponen, Prinsip & Distribusi",
                    subtitle = "Kosakata 长久, 成分, 道理, dan 分布",
                    grammarNote = "Fondasi berpikir struktural: 长久 (chángjiǔ - tahan lama), 成分 (chéngfèn - komponen/kandungan), 道理 (dàolǐ - prinsip/akal sehat), 分布 (fēnbù - tersebar/distribusi).",
                    newWords = listOf(
                        Word("w149_1", "长久", "chángjiǔ", "Tahan lama / langgeng", "Sifat", "建立在信任上的合作才能长久。", "Jiànlì zài xìnrèn shàng de hézuò cáinéng chángjiǔ.", "Kerja sama berbasis kepercayaan barulah tahan lama."),
                        Word("w149_2", "成分", "chéngfèn", "Komponen / kandungan", "Benda", "句子的基本成分包括主语、谓语和宾语。", "Jùzi de jīběn chéngfèn bāokuò zhǔyǔ, wèiyǔ hé bīnyǔ.", "Komponen dasar kalimat meliputi subjek, predikat, dan objek."),
                        Word("w149_3", "道理", "dàolǐ", "Prinsip / akal sehat", "Benda", "你刚才分析得很有道理，大家都表示赞同。", "Nǐ gāngcái fēnxī de hěn yǒu dàolǐ, dàjiā dōu biǎoshì zàntóng.", "Analisismu barusan sangat masuk akal, semua setuju."),
                        Word("w149_4", "分布", "fēnbù", "Tersebar / distribusi", "Kerja", "这张地图显示了热带雨林的分布。", "Zhè zhāng dìtú xiǎnshì le rèdài yǔlín de fēnbù.", "Peta ini menunjukkan sebaran hutan hujan tropis.")
                    ),
                    exercises = bab149Stage1Part1Exercises,
                    exercisesPart1 = bab149Stage1Part1Exercises,
                    exercisesPart2 = bab149Stage1Part2Exercises
                ),
                Lesson(
                    id = "u149_l2",
                    title = "Pemisahan, Analisis, Rangkuman & Konsep",
                    subtitle = "Kosakata 分离, 分析, 概括, dan 概念",
                    grammarNote = "Metode penalaran analitis: 分离 (fēnlí - memisahkan), 分析 (fēnxī - menganalisis), 概括 (gàikuò - meringkas/merangkum), 概念 (gàiniàn - konsep).",
                    newWords = listOf(
                        Word("w149_5", "分离", "fēnlí", "Memisahkan / terpisah", "Kerja", "理论与实践彼此关联，不能轻易分离。", "Lǐlùn yǔ shíjiàn bǐcǐ guānlián, bù néng qīngyì fēnlí.", "Teori dan praktik saling terkait, tidak bisa dipisahkan."),
                        Word("w149_6", "分析", "fēnxī", "Menganalisis", "Kerja", "我们应当客观分析问题产生的原因。", "Wǒmen yīngdāng kèguān fēnxī wèntí chǎnshēng de yuányīn.", "Kita hendaknya menganalisis penyebab masalah secara objektif."),
                        Word("w149_7", "概括", "gàikuò", "Meringkas / merangkum", "Kerja / Sifat", "请用一句话概括全文主旨。", "Qǐng yòng yí jù huà gàikuò quánwén zhǔzhǐ.", "Tolong rangkum gagasan pokok bacaan dalam satu kalimat."),
                        Word("w149_8", "概念", "gàiniàn", "Konsep / pengertian", "Benda", "掌握基本概念有助于理解复杂问题。", "Zhǎngwò jīběn gàiniàn yǒuzhùyú lǐjiě fùzá wèntí.", "Menguasai konsep dasar membantu memahami masalah kompleks.")
                    ),
                    exercises = bab149Stage2Part1Exercises,
                    exercisesPart1 = bab149Stage2Part1Exercises,
                    exercisesPart2 = bab149Stage2Part2Exercises
                ),
                Lesson(
                    id = "u149_l3",
                    title = "Pandangan, Proporsi, Kenangan & Kesimpulan",
                    subtitle = "Kosakata 观念, 过分, 纪念, dan 结论",
                    grammarNote = "Evaluasi kritis & sintesis: 观念 (guānniàn - pandangan/gagasan), 过分 (guòfèn - berlebihan), 纪念 (jìniàn - memperingati/kenangan), 结论 (jiélùn - kesimpulan).",
                    newWords = listOf(
                        Word("w149_9", "观念", "guānniàn", "Pandangan / gagasan", "Benda", "随着时代发展，人们的消费观念不断更新。", "Suízhe shídài fāzhǎn, rénmen de xiāofèi guānniàn búduàn gēngxīn.", "Seiring perkembangan zaman, pandangan konsumsi terus diperbarui."),
                        Word("w149_10", "过分", "guòfèn", "Berlebihan", "Sifat", "不要过分担心考试结果，保持冷静。", "Búyào guòfèn dānxīn kǎoshì jiéguǒ, bǎochí lěngjìng.", "Jangan terlalu cemas soal hasil ujian, tetaplah tenang."),
                        Word("w149_11", "纪念", "jìniàn", "Memperingati / kenangan", "Kerja / Benda", "我们在校门前合影留作纪念。", "Wǒmen zài xiàomén qián héyǐng liúzuò jìniàn.", "Kami berfoto di depan gerbang kampus sebagai kenangan."),
                        Word("w149_12", "结论", "jiélùn", "Kesimpulan", "Benda", "证据齐全前，不要急着下结论。", "Zhèngjù qíquán qián, búyào jízhe xià jiélùn.", "Sebelum bukti lengkap, jangan tergesa menarik kesimpulan.")
                    ),
                    exercises = bab149Stage3Part1Exercises,
                    exercisesPart1 = bab149Stage3Part1Exercises,
                    exercisesPart2 = bab149Stage3Part2Exercises
                ),
                Lesson(
                    id = "u149_l4",
                    title = "Teori, Logika, Kejelasan & Keaslian",
                    subtitle = "Kosakata 理论, 逻辑, 明显, dan 原",
                    grammarNote = "Kerangka penalaran ilmiah: 理论 (lǐlùn - teori), 逻辑 (luójí - logika), 明显 (míngxiǎn - jelas/mencolok), 原 (yuán - asli/semula).",
                    newWords = listOf(
                        Word("w149_13", "理论", "lǐlùn", "Teori", "Benda / Kerja", "学习要把理论与实践结合起来。", "Xuéxí yào bǎ lǐlùn yǔ shíjiàn jiéhé qǐlái.", "Belajar harus memadukan teori dengan praktik."),
                        Word("w149_14", "逻辑", "luójí", "Logika", "Benda", "他的论证逻辑严密，令人信服。", "Tā de lùnzhèng luójí yánmì, lìngrén xìnfú.", "Logika argumennya ketat dan meyakinkan."),
                        Word("w149_15", "明显", "míngxiǎn", "Jelas / mencolok", "Sifat", "坚持练习三个月后，进步非常明显。", "Jiānchí liànxí sān ge yuè hòu, jìnbù fēicháng míngxiǎn.", "Setelah tekun berlatih tiga bulan, kemajuannya sangat jelas."),
                        Word("w149_16", "原", "yuán", "Asli / semula", "Sifat", "我们按原计划在上午九点出发。", "Wǒmen àn yuán jìhuà zài shàngwǔ jiǔ diǎn chūfā.", "Kami berangkat pukul sembilan pagi sesuai rencana semula.")
                    ),
                    exercises = bab149Stage4Part1Exercises,
                    exercisesPart1 = bab149Stage4Part1Exercises,
                    exercisesPart2 = bab149Stage4Part2Exercises
                ),
                Lesson(
                    id = "u149_l5",
                    title = "Keadaan Semula, Prinsip & Pembuktian",
                    subtitle = "Kosakata 原有, 原则, 糟糕, dan 证据",
                    grammarNote = "Pembuktian berbasis fakta: 原有 (yuányǒu - sudah ada semula), 原则 (yuánzé - prinsip/asas), 糟糕 (zāogāo - buruk/kacau), 证据 (zhèngjù - bukti).",
                    newWords = listOf(
                        Word("w149_17", "原有", "yuányǒu", "Sudah ada semula", "Sifat", "我们在原有系统基础上新增功能。", "Wǒmen zài yuányǒu xìtǒng jīchǔ shàng xīnzēng gōngnéng.", "Kami menambah fitur baru di atas sistem yang sudah ada."),
                        Word("w149_18", "原则", "yuánzé", "Prinsip / asas", "Benda", "诚实守信是我们做人的基本原则。", "Chéngshí shǒuxìn shì wǒmen zuòrén de jīběn yuánzé.", "Kejujuran adalah prinsip dasar kita dalam hidup."),
                        Word("w149_19", "糟糕", "zāogāo", "Buruk / kacau", "Sifat", "哪怕遇到最糟糕的情况，也要保持冷静思考。", "Nǎpà yùdào zuì zāogāo de qíngkuàng, yě yào bǎochí lěngjìng sīkǎo.", "Sekalipun menghadapi situasi terburuk, tetaplah berpikir tenang."),
                        Word("w149_20", "证据", "zhèngjù", "Bukti", "Benda", "科学论点必须有充分的事实证据。", "Kēxué lùndiǎn bìxū yǒu chōngfèn de shìshí zhèngjù.", "Argumen ilmiah wajib didukung bukti fakta yang cukup.")
                    ),
                    exercises = bab149Stage5Part1Exercises,
                    exercisesPart1 = bab149Stage5Part1Exercises,
                    exercisesPart2 = bab149Stage5Part2Exercises
                )
            )
        ),
        // BAB 150: Kreativitas, Imajinasi, Ide & Pemecahan Masalah (创意思维、灵感构想与解决问题)
        UnitCourse(
            id = "unit_150",
            unitNumber = 150,
            title = "Kreativitas, Imajinasi, Ide & Pemecahan Masalah",
            subtitle = "Gagasan segar, inspirasi, inovasi, rancangan, imajinasi, dan solusi kreatif tingkat HSK 5",
            bannerTitle = "Kreativitas & Solusi",
            emoji = "💡",
            level = "Level 150 (HSK 5)",
            story = stories.getOrElse(149) { stories.first() },
            nodes = listOf(
                PathNode("u150_n1", "Kreasi & Publikasi", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u150_l1"),
                PathNode("u150_n2", "Penemuan, Skema & Tekad", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u150_l2"),
                PathNode("u150_n3", "Desain & Pola Pikir", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u150_l3"),
                PathNode("u150_n4", "Gagasan, Bertanya & Survei", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u150_l4"),
                PathNode("u150_n5", "Imajinasi & Wawasan Luas", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u150_l5"),
                PathNode("u150_n6", "Kuis Cerita Bab 150", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u150_l1"),
                PathNode("u150_n7", "Review & Checkpoint Bab 150", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u150_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u150_l1",
                    title = "Penciptaan, Karya & Publikasi Inovasi",
                    subtitle = "Kosakata 创造, 创作, 发表, dan 发布",
                    grammarNote = "Ekspresi kreasi & rilis karya: 创造 (chuàngzào - menciptakan), 创作 (chuàngzuò - berkarya), 发表 (fābiǎo - menerbitkan/mengemukakan), 发布 (fābù - merilis/mengumumkan).",
                    newWords = listOf(
                        Word("w150_1", "创造", "chuàngzào", "Menciptakan", "Kerja", "年轻团队创造了全新的学习方式。", "Niánqīng tuánduì chuàngzào le quánxīn de xuéxí fāngshì.", "Tim muda menciptakan cara belajar yang benar-benar baru."),
                        Word("w150_2", "创作", "chuàngzuò", "Berkarya / mencipta karya", "Kerja / Benda", "那位作家正在创作一部科幻小说。", "Nà wèi zuòjiā zhèngzài chuàngzuò yí bù kēhuàn xiǎoshuō.", "Penulis itu sedang berkarya menulis novel fiksi ilmiah."),
                        Word("w150_3", "发表", "fābiǎo", "Menerbitkan / mengemukakan", "Kerja", "讨论会上每位成员都可以发表看法。", "Tǎolùn huì shàng měi wèi chéngyuán dōu kěyǐ fābiǎo kànfǎ.", "Di rapat diskusi, tiap anggota boleh mengemukakan pendapat."),
                        Word("w150_4", "发布", "fābù", "Merilis / mengumumkan", "Kerja", "科技公司今天正式发布了最新版本。", "Kējì gōngsī jīntiān zhèngshì fābù le zuìxīn bǎnběn.", "Perusahaan teknologi hari ini resmi merilis versi terbaru.")
                    ),
                    exercises = bab150Stage1Part1Exercises,
                    exercisesPart1 = bab150Stage1Part1Exercises,
                    exercisesPart2 = bab150Stage1Part2Exercises
                ),
                Lesson(
                    id = "u150_l2",
                    title = "Penemuan, Skema Solusi, Kunjungan & Tekad",
                    subtitle = "Kosakata 发明, 方案, 访问, dan 决心",
                    grammarNote = "Inovasi & keteguhan eksekusi: 发明 (fāmíng - penemuan), 方案 (fāng'àn - rencana/skema), 访问 (fǎngwèn - mengunjungi/wawancara), 决心 (juéxīn - tekad).",
                    newWords = listOf(
                        Word("w150_5", "发明", "fāmíng", "Menemukan / penemuan", "Kerja / Benda", "造纸术的发明改变了人类历史。", "Zàozhǐ shù de fāmíng gǎibiàn le rénlèi lìshǐ.", "Penemuan teknik pembuatan kertas mengubah sejarah manusia."),
                        Word("w150_6", "方案", "fāng'àn", "Rencana / skema", "Benda", "团队制定了一套实用的解决方案。", "Tuánduì zhìdìng le yí tào shíyòng de jiějué fāng'àn.", "Tim menyusun satu set rencana solusi yang praktis."),
                        Word("w150_7", "访问", "fǎngwèn", "Mengunjungi / wawancara", "Kerja", "请访问官方平台获取最新的学习资料。", "Qǐng fǎngwèn guānfāng píngtái huòqǔ zuìxīn de xuéxí zīliào.", "Silakan kunjungi platform resmi untuk materi belajar terbaru."),
                        Word("w150_8", "决心", "juéxīn", "Tekad / bertekad", "Benda / Kerja", "只要有坚定决心，困难总能克服。", "Zhǐyào yǒu jiāndìng juéxīn, kùnnan zǒng néng kèfú.", "Asal punya tekad kuat, kesulitan pasti bisa diatasi.")
                    ),
                    exercises = bab150Stage2Part1Exercises,
                    exercisesPart1 = bab150Stage2Part1Exercises,
                    exercisesPart2 = bab150Stage2Part2Exercises
                ),
                Lesson(
                    id = "u150_l3",
                    title = "Ketekunan, Desain & Pola Pikir Kreatif",
                    subtitle = "Kosakata 轻易, 设计, 思考, dan 思维",
                    grammarNote = "Proses desain & pemikiran mendalam: 轻易 (qīngyì - dengan mudah), 设计 (shèjì - merancang/desain), 思考 (sīkǎo - berpikir mendalam), 思维 (sīwéi - pola pikir).",
                    newWords = listOf(
                        Word("w150_9", "轻易", "qīngyì", "Dengan mudah", "Sifat / Keterangan", "面对实验失败，我们绝不轻易放弃。", "Miànduì shíyàn shībài, wǒmen juébù qīngyì fàngqì.", "Menghadapi kegagalan eksperimen, kita tak mudah menyerah."),
                        Word("w150_10", "设计", "shèjì", "Merancang / desain", "Kerja / Benda", "这款软件的界面设计非常清新。", "Zhè kuǎn ruǎnjiàn de jièmiàn shèjì fēicháng qīngxīn.", "Desain antarmuka aplikasi ini sangat segar."),
                        Word("w150_11", "思考", "sīkǎo", "Berpikir mendalam", "Kerja", "遇到难题时，换个角度仔细思考。", "Yùdào nántí shí, huàn ge jiǎodù zǐxì sīkǎo.", "Saat menemui soal sulit, ubah sudut pandang dan pikirkan saksama."),
                        Word("w150_12", "思维", "sīwéi", "Pola pikir / pemikiran", "Benda / Kerja", "创新思维帮助我们找到全新解决办法。", "Chuàngxīn sīwéi bāngzhù wǒmen zhǎodào quánxīn jiějué bànfǎ.", "Pola pikir inovatif membantu kita menemukan solusi baru.")
                    ),
                    exercises = bab150Stage3Part1Exercises,
                    exercisesPart1 = bab150Stage3Part1Exercises,
                    exercisesPart2 = bab150Stage3Part2Exercises
                ),
                Lesson(
                    id = "u150_l4",
                    title = "Gagasan, Kebebasan, Bertanya & Kuesioner",
                    subtitle = "Kosakata 思想, 随意, 提问, dan 问卷",
                    grammarNote = "Eksplorasi ide & riset pengguna: 思想 (sīxiǎng - pikiran/gagasan), 随意 (suíyì - sesuka hati/santai), 提问 (tíwèn - mengajukan pertanyaan), 问卷 (wènjuàn - kuesioner).",
                    newWords = listOf(
                        Word("w150_13", "思想", "sīxiǎng", "Pikiran / gagasan", "Benda", "团队成员交流思想产生了许多灵感。", "Tuánduì chéngyuán jiāoliú sīxiǎng chǎnshēng le xǔduō línggǎn.", "Pertukaran gagasan antar anggota tim melahirkan banyak inspirasi."),
                        Word("w150_14", "随意", "suíyì", "Sesuka hati / santai", "Sifat", "讨论氛围轻松，请大家随意发言。", "Tǎolùn fēnwéi qīngsōng, qǐng dàjiā suíyì fāyán.", "Suasana diskusi santai, silakan berbicara dengan leluasa."),
                        Word("w150_15", "提问", "tíwèn", "Mengajukan pertanyaan", "Kerja", "老师鼓励学生在课堂上积极提问。", "Lǎoshī gǔlì xuésheng zài kètáng shàng jījí tíwèn.", "Guru mendorong siswa aktif bertanya di dalam kelas."),
                        Word("w150_16", "问卷", "wènjuàn", "Kuesioner / angket", "Benda", "请花三分钟填写这份调查问卷。", "Qǐng huā sān fēnzhōng tiánxiě zhè fèn diàochá wènjuàn.", "Mohon luangkan tiga menit mengisi kuesioner survei ini.")
                    ),
                    exercises = bab150Stage4Part1Exercises,
                    exercisesPart1 = bab150Stage4Part1Exercises,
                    exercisesPart2 = bab150Stage4Part2Exercises
                ),
                Lesson(
                    id = "u150_l5",
                    title = "Kerinduan, Imajinasi, Bertanya & Perspektif",
                    subtitle = "Kosakata 想念, 想象, 询问, dan 窄",
                    grammarNote = "Daya imajinasi & keterbukaan wawasan: 想念 (xiǎngniàn - merindukan), 想象 (xiǎngxiàng - membayangkan), 询问 (xúnwèn - menanyakan), 窄 (zhǎi - sempit).",
                    newWords = listOf(
                        Word("w150_17", "想念", "xiǎngniàn", "Merindukan", "Kerja", "在国外留学时，他非常想念家人。", "Zài guówài liúxué shí, tā fēicháng xiǎngniàn jiārén.", "Saat kuliah di luar negeri, dia sangat merindukan keluarga."),
                        Word("w150_18", "想象", "xiǎngxiàng", "Membayangkan", "Kerja", "孩子们的想象力非常丰富有趣。", "Háizimen de xiǎngxiànglì fēicháng fēngfù yǒuqù.", "Daya imajinasi anak-anak sangat kaya dan menarik."),
                        Word("w150_19", "询问", "xúnwèn", "Menanyakan", "Kerja", "有疑问请直接向工作人员询问。", "Yǒu yíwèn qǐng zhíjiē xiàng gōngzuòrényuán xúnwèn.", "Jika ada pertanyaan, silakan langsung tanya petugas."),
                        Word("w150_20", "窄", "zhǎi", "Sempit", "Sifat", "别让眼界变窄限制了创造力。", "Bié ràng yǎnjiè biàn zhǎi xiànzhì le chuàngzàolì.", "Jangan biarkan wawasan sempit membatasi kreativitas.")
                    ),
                    exercises = bab150Stage5Part1Exercises,
                    exercisesPart1 = bab150Stage5Part1Exercises,
                    exercisesPart2 = bab150Stage5Part2Exercises
                )
            )
        ),
        // BAB 151: Ingatan, Fokus, Pengamatan & Kesadaran (记忆专注、观察力与认知觉醒)
        UnitCourse(
            id = "unit_151",
            unitNumber = 151,
            title = "Ingatan, Fokus, Pengamatan & Kesadaran",
            subtitle = "Daya ingat, konsentrasi, pengamatan teliti, pemahaman mendalam, dan kesadaran diri tingkat HSK 5",
            bannerTitle = "Fokus & Kesadaran",
            emoji = "🔍",
            level = "Level 151 (HSK 5)",
            story = stories.getOrElse(150) { stories.first() },
            nodes = listOf(
                PathNode("u151_n1", "Pengamatan & Konsentrasi", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u151_l1"),
                PathNode("u151_n2", "Ingatan, Catatan & Pengambilan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u151_l2"),
                PathNode("u151_n3", "Keunggulan & Konfirmasi", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u151_l3"),
                PathNode("u151_n4", "Penghayatan & Kesadaran", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u151_l4"),
                PathNode("u151_n5", "Ketekunan & Disiplin Diri", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u151_l5"),
                PathNode("u151_n6", "Kuis Cerita Bab 151", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u151_l1"),
                PathNode("u151_n7", "Review & Checkpoint Bab 151", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u151_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u151_l1",
                    title = "Pendaftaran, Pengamatan, Usaha & Fokus",
                    subtitle = "Kosakata 登记, 观察, 汗水, dan 集中",
                    grammarNote = "Fondasi fokus & ketelitian: 登记 (dēngjì - mendaftar/mencatat), 观察 (guānchá - mengamati), 汗水 (hànshuǐ - keringat), 集中 (jízhōng - berkonsentrasi).",
                    newWords = listOf(
                        Word("w151_1", "登记", "dēngjì", "Mendaftar / mencatat", "Kerja", "进入实验室前请先在前台登记。", "Jìnrù shíyànshì qián qǐng xiān zài qiántái dēngjì.", "Sebelum masuk laboratorium, harap daftar di meja depan."),
                        Word("w151_2", "观察", "guānchá", "Mengamati", "Kerja", "学生们仔细观察植物的生长变化。", "Xuéshengmen zǐxì guānchá zhíwù de shēngzhǎng biànhuà.", "Para siswa mengamati pertumbuhan tanaman dengan teliti."),
                        Word("w151_3", "汗水", "hànshuǐ", "Keringat", "Benda", "每一份成绩背后都凝结着汗水。", "Měi yí fèn chéngjì bèihòu dōu níngjié zhe hànshuǐ.", "Di balik tiap prestasi tersimpan keringat kerja keras."),
                        Word("w151_4", "集中", "jízhōng", "Berkonsentrasi / terpusat", "Kerja / Sifat", "读书时关掉手机通知才能集中注意力。", "Dúshū shí guāndiào shǒujī tōngzhī cái néng jízhōng zhùyìlì.", "Matikan notifikasi ponsel saat membaca agar bisa fokus.")
                    ),
                    exercises = bab151Stage1Part1Exercises,
                    exercisesPart1 = bab151Stage1Part1Exercises,
                    exercisesPart2 = bab151Stage1Part2Exercises
                ),
                Lesson(
                    id = "u151_l2",
                    title = "Daya Ingat, Catatan Sejarah & Kepemimpinan",
                    subtitle = "Kosakata 记忆, 记载, 领, dan 领取",
                    grammarNote = "Memori & dokumentasi: 记忆 (jìyì - ingatan/mengingat), 记载 (jìzǎi - mencatat sejarah), 领 (lǐng - memimpin/kerah), 领取 (lǐngqǔ - mengambil/menerima).",
                    newWords = listOf(
                        Word("w151_5", "记忆", "jìyì", "Ingatan / mengingat", "Kerja / Benda", "定期复习能够有效增强记忆力。", "Dìngqī fùxí nénggòu yǒuxiào zēngqiáng jìyìlì.", "Mengulang berkala dapat memperkuat daya ingat."),
                        Word("w151_6", "记载", "jìzǎi", "Mencatat sejarah", "Kerja", "历史典籍详细记载了丝绸之路的故事。", "Lìshǐ diǎnjí xiángxì jìzǎi le Sīchóuzhīlù de gùshi.", "Kitab sejarah mencatat rinci kisah Jalur Sutra."),
                        Word("w151_7", "领", "lǐng", "Memimpin / kerah", "Kerja / Benda", "导游领着学生们参观科技馆。", "Dǎoyóu lǐng zhe xuéshengmen cānguān kējìguǎn.", "Pemandu memimpin siswa berkeliling museum sains."),
                        Word("w151_8", "领取", "lǐngqǔ", "Mengambil / menerima", "Kerja", "新生明天可以去一楼领取教材。", "Xīnshēng míngtiān kěyǐ qù yīlóu lǐngqǔ jiàocái.", "Mahasiswa baru besok bisa mengambil buku ajar di lantai satu.")
                    ),
                    exercises = bab151Stage2Part1Exercises,
                    exercisesPart1 = bab151Stage2Part1Exercises,
                    exercisesPart2 = bab151Stage2Part2Exercises
                ),
                Lesson(
                    id = "u151_l3",
                    title = "Keunggulan, Bidang Ilmu, Konfirmasi & Pengenalan",
                    subtitle = "Kosakata 领先, 领域, 确认, dan 认",
                    grammarNote = "Kompetensi & verifikasi: 领先 (lǐngxiān - unggul/memimpin), 领域 (lǐngyù - bidang/ranah), 确认 (quèrèn - mengonfirmasi), 认 (rèn - mengenali).",
                    newWords = listOf(
                        Word("w151_9", "领先", "lǐngxiān", "Unggul / memimpin", "Kerja", "这项环保技术处于世界领先水平。", "Zhè xiàng huánbǎo jìshù chǔyú shìjiè lǐngxiān shuǐpíng.", "Teknologi ramah lingkungan ini unggul di tingkat dunia."),
                        Word("w151_10", "领域", "lǐngyù", "Bidang / ranah", "Benda", "她在认知心理领域研究了十余年。", "Tā zài rènzhī xīnlǐ lǐngyù yánjiū le shí yú nián.", "Dia meneliti bidang psikologi kognitif lebih dari sepuluh tahun."),
                        Word("w151_11", "确认", "quèrèn", "Mengonfirmasi", "Kerja", "交卷前请再三确认所有答案。", "Jiāojuàn qián qǐng zàisān quèrèn suǒyǒu dá'àn.", "Sebelum kumpulkan ujian, konfirmasi ulang semua jawaban."),
                        Word("w151_12", "认", "rèn", "Mengenali", "Kerja", "多年没见，我一听就认出她了。", "Duōnián méi jiàn, wǒ yì tīng jiù rèn chū tā le.", "Lama tak bertemu, sekali dengar aku langsung mengenalinya.")
                    ),
                    exercises = bab151Stage3Part1Exercises,
                    exercisesPart1 = bab151Stage3Part1Exercises,
                    exercisesPart2 = bab151Stage3Part2Exercises
                ),
                Lesson(
                    id = "u151_l4",
                    title = "Penghayatan, Kesadaran, Reputasi & Peringatan",
                    subtitle = "Kosakata 体会, 意识, 知名, dan 周年",
                    grammarNote = "Kesadaran kognitif: 体会 (tǐhuì - menghayati/memahami mendalam), 意识 (yìshí - kesadaran/menyadari), 知名 (zhīmíng - terkenal), 周年 (zhōunián - peringatan tahunan).",
                    newWords = listOf(
                        Word("w151_13", "体会", "tǐhuì", "Menghayati / memahami", "Kerja / Benda", "亲身经历后才能深切体会父母辛劳。", "Qīnshēn jīnglì hòu cái néng shēnqiè tǐhuì fùmǔ xīnláo.", "Setelah mengalami sendiri baru sungguh menghayati kerja keras orang tua."),
                        Word("w151_14", "意识", "yìshí", "Kesadaran / menyadari", "Kerja / Benda", "提高环保意识从日常小事做起。", "Tígāo huánbǎo yìshí cóng rìcháng xiǎoshì zuòqǐ.", "Meningkatkan kesadaran lingkungan dimulai dari hal kecil harian."),
                        Word("w151_15", "知名", "zhīmíng", "Terkenal / ternama", "Sifat", "那位教授是国际知名的科学家。", "Nà wèi jiàoshòu shì guójì zhīmíng de kēxuéjiā.", "Profesor itu adalah ilmuwan ternama internasional."),
                        Word("w151_16", "周年", "zhōunián", "Peringatan tahunan", "Benda", "下个月学校举行建校五十周年庆典。", "Xià ge yuè xuéxiào jǔxíng jiànxiào wǔshí zhōunián qìngdiǎn.", "Bulan depan kampus merayakan peringatan 50 tahun berdirinya.")
                    ),
                    exercises = bab151Stage4Part1Exercises,
                    exercisesPart1 = bab151Stage4Part1Exercises,
                    exercisesPart2 = bab151Stage4Part2Exercises
                ),
                Lesson(
                    id = "u151_l5",
                    title = "Registrasi, Ketekunan, Disiplin Diri & Artikulasi",
                    subtitle = "Kosakata 注册, 专心, 自觉, dan 嘴巴",
                    grammarNote = "Kemandirian belajar: 注册 (zhùcè - registrasi), 专心 (zhuānxīn - tekun/fokus), 自觉 (zìjué - sadar diri/berinisiatif), 嘴巴 (zuǐba - mulut).",
                    newWords = listOf(
                        Word("w151_17", "注册", "zhùcè", "Mendaftar akun / registrasi", "Kerja", "新生开学前必须完成网上注册。", "Xīnshēng kāixué qián bìxū wánchéng wǎngshàng zhùcè.", "Mahasiswa baru wajib menuntaskan registrasi daring sebelum kuliah."),
                        Word("w151_18", "专心", "zhuānxīn", "Tekun / penuh perhatian", "Sifat", "专心听讲时，理解效率会大幅提高。", "Zhuānxīn tīngjiǎng shí, lǐjiě xiàolǜ huì dàfú tígāo.", "Saat menyimak dengan tekun, efisiensi pemahaman meningkat drastis."),
                        Word("w151_19", "自觉", "zìjué", "Sadar diri / berinisiatif", "Kerja / Sifat", "他每天晚上都自觉复习功课。", "Tā měitiān wǎnshang dōu zìjué fùxí gōngkè.", "Dia setiap malam berinisiatif mengulang pelajaran."),
                        Word("w151_20", "嘴巴", "zuǐba", "Mulut", "Benda", "练习发音时嘴巴要张开才标准。", "Liànxí fāyīn shí zuǐba yào zhāng kāi cái biāozhǔn.", "Saat melatih lafal, mulut harus terbuka jelas agar standar.")
                    ),
                    exercises = bab151Stage5Part1Exercises,
                    exercisesPart1 = bab151Stage5Part1Exercises,
                    exercisesPart2 = bab151Stage5Part2Exercises
                )
            )
        ),
        // BAB 152: Sains, Eksperimen, Pengukuran & Penemuan (科学实验、数据测量与探索发现)
        UnitCourse(
            id = "unit_152",
            unitNumber = 152,
            title = "Sains, Eksperimen, Pengukuran & Penemuan",
            subtitle = "Ilmu pengetahuan, percobaan, instrumen, observasi, fakta, dan penemuan ilmiah tingkat HSK 5",
            bannerTitle = "Sains & Eksperimen",
            emoji = "🧪",
            level = "Level 152 (HSK 5)",
            story = stories.getOrElse(151) { stories.first() },
            nodes = listOf(
                PathNode("u152_n1", "Pengukuran, Kadar & Kimia", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u152_l1"),
                PathNode("u152_n2", "Data, Rekaman & Eksperimen", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u152_l2"),
                PathNode("u152_n3", "Laboratorium, Fakta & Uji Coba", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u152_l3"),
                PathNode("u152_n4", "Fisika, Lokasi & Pengumuman", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u152_l4"),
                PathNode("u152_n5", "Disiplin Ilmu & Pencapaian", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u152_l5"),
                PathNode("u152_n6", "Kuis Cerita Bab 152", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u152_l1"),
                PathNode("u152_n7", "Review & Checkpoint Bab 152", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u152_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u152_l1",
                    title = "Pengukuran, Kadar Kandungan & Kimia",
                    subtitle = "Kosakata 饼, 测, 含量, dan 化学",
                    grammarNote = "Fondasi sains & pengukuran: 饼 (bǐng - kue pipih/biskuit), 测 (cè - mengukur), 含量 (hánliàng - kadar/kandungan), 化学 (huàxué - kimia).",
                    newWords = listOf(
                        Word("w152_1", "饼", "bǐng", "Kue pipih / biskuit", "Benda", "食堂每天早上都有刚烤好的饼。", "Shítáng měitiān zǎoshang dōu yǒu gāng kǎo hǎo de bǐng.", "Di kantin tiap pagi ada kue pipih hangat yang baru dipanggang."),
                        Word("w152_2", "测", "cè", "Mengukur", "Kerja", "请用仪器测一下水温并记录数据。", "Qǐng yòng yíqì cè yíxià shuǐwēn bìng jìlù shùjù.", "Tolong ukur suhu air dengan instrumen lalu catat datanya."),
                        Word("w152_3", "含量", "hánliàng", "Kadar / kandungan", "Benda", "新鲜橙子的维生素含量非常高。", "Xīnxiān chéngzi de wéishēngsù hánliàng fēicháng gāo.", "Kandungan vitamin jeruk segar sangat tinggi."),
                        Word("w152_4", "化学", "huàxué", "Kimia", "Benda", "今天的化学实验课研究溶液反应。", "Jīntiān de huàxué shíyàn kè yánjiū róngyè fǎnyìng.", "Kelas praktikum kimia hari ini meneliti reaksi larutan.")
                    ),
                    exercises = bab152Stage1Part1Exercises,
                    exercisesPart1 = bab152Stage1Part1Exercises,
                    exercisesPart2 = bab152Stage1Part2Exercises
                ),
                Lesson(
                    id = "u152_l2",
                    title = "Ketelitian, Rujukan, Rekaman & Eksperimen",
                    subtitle = "Kosakata 尽量, 据, 录, dan 实验",
                    grammarNote = "Metodologi percobaan: 尽量 (jǐnliàng - semaksimal mungkin), 据 (jù - menurut/berdasarkan), 录 (lù - merekam/mencatat), 实验 (shíyàn - eksperimen).",
                    newWords = listOf(
                        Word("w152_5", "尽量", "jǐnliàng", "Semaksimal mungkin", "Keterangan", "实验过程中要尽量减少测量误差。", "Shíyàn guòchéng zhōng yào jǐnliàng jiǎnshǎo cèliáng wùchā.", "Selama eksperimen usahakan semaksimal mungkin mengurangi galat pengukuran."),
                        Word("w152_6", "据", "jù", "Menurut / berdasarkan", "Depan", "据最新监测报告，今年空气质量明显改善。", "Jù zuìxīn jiāncè bàogào, jīnnián kōngqì zhìliàng míngxiǎn gǎishàn.", "Menurut laporan pemantauan terbaru, kualitas udara tahun ini membaik."),
                        Word("w152_7", "录", "lù", "Merekam / mencatat", "Kerja", "我们用相机录下了实验过程。", "Wǒmen yòng xiàngjī lù xià le shíyàn guòchéng.", "Kami merekam seluruh proses percobaan dengan kamera."),
                        Word("w152_8", "实验", "shíyàn", "Eksperimen / percobaan", "Kerja / Benda", "经过几十次实验，团队终于验证了假设。", "Jīngguò jǐshí cì shíyàn, tuánduì zhōngyú yànzhèng le jiǎshè.", "Setelah puluhan eksperimen, tim akhirnya membuktikan hipotesis.")
                    ),
                    exercises = bab152Stage2Part1Exercises,
                    exercisesPart1 = bab152Stage2Part1Exercises,
                    exercisesPart2 = bab152Stage2Part2Exercises
                ),
                Lesson(
                    id = "u152_l3",
                    title = "Laboratorium, Fakta, Uji Coba & Pencarian",
                    subtitle = "Kosakata 实验室, 事实, 试验, dan 搜索",
                    grammarNote = "Perbedaan 实验 (eksperimen ilmiah verifikasi teori) vs 试验 (uji coba performa produk/metode), 实验室 (laboratorium), 事实 (fakta), 搜索 (mencari/menelusuri).",
                    newWords = listOf(
                        Word("w152_9", "实验室", "shíyànshì", "Laboratorium", "Benda", "新实验室配备了许多精密仪器。", "Xīn shíyànshì pèibèi le xǔduō jīngmì yíqì.", "Laboratorium baru dilengkapi banyak instrumen presisi."),
                        Word("w152_10", "事实", "shìshí", "Fakta", "Benda", "科学报告必须尊重客观事实。", "Kēxué bàogào bìxū zūnzhòng kèguān shìshí.", "Laporan ilmiah wajib menghormati fakta objektif."),
                        Word("w152_11", "试验", "shìyàn", "Uji coba / menguji", "Kerja", "这种新稻种通过了田间试验。", "Zhè zhǒng xīn dàozhǒng tōngguò le tiánjiān shìyàn.", "Varietas padi baru ini telah lulus uji coba lapangan."),
                        Word("w152_12", "搜索", "sōusuǒ", "Mencari / menelusuri", "Kerja", "输入关键词就能搜索相关学术文献。", "Shūrù guānjiàncí jiù néng sōusuǒ xiāngguān xuéshù wénxiàn.", "Masukkan kata kunci untuk mencari literatur akademik terkait.")
                    ),
                    exercises = bab152Stage3Part1Exercises,
                    exercisesPart1 = bab152Stage3Part1Exercises,
                    exercisesPart2 = bab152Stage3Part2Exercises
                ),
                Lesson(
                    id = "u152_l4",
                    title = "Fisika, Lokasi Langsung, Kondisi & Pengumuman",
                    subtitle = "Kosakata 物理, 现场, 现状, dan 宣布",
                    grammarNote = "Observasi & publikasi hasil: 物理 (wùlǐ - fisika), 现场 (xiànchǎng - lokasi langsung), 现状 (xiànzhuàng - kondisi saat ini), 宣布 (xuānbù - mengumumkan).",
                    newWords = listOf(
                        Word("w152_13", "物理", "wùlǐ", "Fisika", "Benda", "物理规律解释了许多自然现象。", "Wùlǐ guīlǜ jiěshì le xǔduō zìrán xiànxiàng.", "Hukum fisika menjelaskan banyak fenomena alam."),
                        Word("w152_14", "现场", "xiànchǎng", "Lokasi kejadian / langsung", "Benda", "实验成功时，现场观众热烈鼓掌。", "Shíyàn chénggōng shí, xiànchǎng guānzhòng rèliè gǔzhǎng.", "Saat percobaan berhasil, penonton di lokasi bertepuk tangan meriah."),
                        Word("w152_15", "现状", "xiànzhuàng", "Kondisi saat ini", "Benda", "我们不能满足于现状，要不断创新。", "Wǒmen bù néng mǎnzú yú xiànzhuàng, yào búduàn chuàngxīn.", "Kita tidak boleh puas dengan kondisi saat ini, harus terus berinovasi."),
                        Word("w152_16", "宣布", "xuānbù", "Mengumumkan", "Kerja", "主持人高兴地宣布了获奖名单。", "Zhǔchírén gāoxìng de xuānbù le huòjiǎng míngdān.", "Pembawa acara dengan gembira mengumumkan daftar pemenang.")
                    ),
                    exercises = bab152Stage4Part1Exercises,
                    exercisesPart1 = bab152Stage4Part1Exercises,
                    exercisesPart2 = bab152Stage4Part2Exercises
                ),
                Lesson(
                    id = "u152_l5",
                    title = "Disiplin Ilmu, Pendidikan, Penampilan & Awal Mula",
                    subtitle = "Kosakata 学科, 学历, 展现, dan 最初",
                    grammarNote = "Sintesis perjalanan ilmiah: 学科 (xuékē - disiplin ilmu), 学历 (xuélì - latar pendidikan), 展现 (zhǎnxiàn - menampilkan), 最初 (zuìchū - pada awalnya).",
                    newWords = listOf(
                        Word("w152_17", "学科", "xuékē", "Disiplin ilmu", "Benda", "现代科学越来越重视跨学科融合。", "Xiàndài kēxué yuèláiyuè zhòngshì kuà xuékē rónghé.", "Sains modern kian menekankan perpaduan lintas disiplin ilmu."),
                        Word("w152_18", "学历", "xuélì", "Latar pendidikan", "Benda", "公司除了看学历，更看重实际能力。", "Gōngsī chúle kàn xuélì, gèng kànzhòng shíjì nénglì.", "Selain melihat latar pendidikan, perusahaan lebih menghargai kemampuan nyata."),
                        Word("w152_19", "展现", "zhǎnxiàn", "Menampilkan / menampakkan", "Kerja", "科技展生动展现了未来创新魅力。", "Kējìzhǎn shēngdòng zhǎnxiàn le wèilái chuàngxīn mèilì.", "Pameran teknologi menampilkan pesona inovasi masa depan."),
                        Word("w152_20", "最初", "zuìchū", "Pada awalnya", "Benda", "永远不要忘记你最初的梦想。", "Yǒngyuǎn búyào wàngjì nǐ zuìchū de mèngxiǎng.", "Jangan pernah melupakan impianmu pada awalnya.")
                    ),
                    exercises = bab152Stage5Part1Exercises,
                    exercisesPart1 = bab152Stage5Part1Exercises,
                    exercisesPart2 = bab152Stage5Part2Exercises
                )
            )
        ),
        // BAB 153: Matematika, Angka, Proporsi & Statistik Dasar (数量比例、统计计算与尺度)
        UnitCourse(
            id = "unit_153",
            unitNumber = 153,
            title = "Matematika, Angka, Proporsi & Statistik Dasar",
            subtitle = "Perhitungan, proporsi, rasio, rata-rata, keseimbangan, sistem, dan satuan ukur tingkat HSK 5",
            bannerTitle = "Matematika & Statistik",
            emoji = "📊",
            level = "Level 153 (HSK 5)",
            story = stories.getOrElse(152) { stories.first() },
            nodes = listOf(
                PathNode("u153_n1", "Proporsi, Penggaris & Hitung", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u153_l1"),
                PathNode("u153_n2", "Komputer & Percepatan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u153_l2"),
                PathNode("u153_n3", "Keseimbangan & Rata-rata", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u153_l3"),
                PathNode("u153_n4", "Kedalaman & Membilang", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u153_l4"),
                PathNode("u153_n5", "Statistik, Sistem & Ratus Juta", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u153_l5"),
                PathNode("u153_n6", "Kuis Cerita Bab 153", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u153_l1"),
                PathNode("u153_n7", "Review & Checkpoint Bab 153", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u153_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u153_l1",
                    title = "Proporsi, Penggaris, Malam Imlek & Perhitungan",
                    subtitle = "Kosakata 比例, 尺子, 除夕, dan 计算",
                    grammarNote = "Dasar numerasi & pengukuran: 比例 (bǐlì - proporsi/rasio), 尺子 (chǐzi - penggaris), 除夕 (chúxī - malam Tahun Baru Imlek), 计算 (jìsuàn - menghitung).",
                    newWords = listOf(
                        Word("w153_1", "比例", "bǐlì", "Proporsi / rasio", "Benda", "请按照准确比例调配这份溶液。", "Qǐng ànzhào zhǔnquè bǐlì tiáopèi zhè fèn róngyè.", "Tolong campur larutan ini sesuai proporsi yang tepat."),
                        Word("w153_2", "尺子", "chǐzi", "Penggaris", "Benda", "请用这把尺子量一下纸的长度。", "Qǐng yòng zhè bǎ chǐzi liáng yíxià zhǐ de chángdù.", "Tolong gunakan penggaris ini mengukur panjang kertas."),
                        Word("w153_3", "除夕", "chúxī", "Malam Tahun Baru Imlek", "Benda", "除夕晚上全家人围坐吃年夜饭。", "Chúxī wǎnshang quán jiā rén wéizuò chī niányèfàn.", "Pada malam Tahun Baru Imlek sekeluarga makan malam bersama."),
                        Word("w153_4", "计算", "jìsuàn", "Menghitung", "Kerja", "请仔细重新计算一遍项目总费用。", "Qǐng zǐxì chóngxīn jìsuàn yí biàn xiàngmù zǒng fèiyòng.", "Tolong hitung ulang total biaya proyek dengan teliti.")
                    ),
                    exercises = bab153Stage1Part1Exercises,
                    exercisesPart1 = bab153Stage1Part1Exercises,
                    exercisesPart2 = bab153Stage1Part2Exercises
                ),
                Lesson(
                    id = "u153_l2",
                    title = "Komputer, Pendalaman, Percepatan & Kebugaran",
                    subtitle = "Kosakata 计算机, 加深, 加速, dan 减肥",
                    grammarNote = "Komputasi & perubahan skala: 计算机 (jìsuànjī - komputer), 加深 (jiāshēn - memperdalam), 加速 (jiāsù - mempercepat), 减肥 (jiǎnféi - menurunkan berat badan).",
                    newWords = listOf(
                        Word("w153_5", "计算机", "jìsuànjī", "Komputer", "Benda", "现代计算机一秒能处理大量数据。", "Xiàndài jìsuànjī yì miǎo néng chǔlǐ dàliàng shùjù.", "Komputer modern dalam sedetik dapat memproses banyak data."),
                        Word("w153_6", "加深", "jiāshēn", "Memperdalam", "Kerja", "动手练习能加深对公式的理解。", "Dòngshǒu liànxí néng jiāshēn duì gōngshì de lǐjiě.", "Latihan praktik dapat memperdalam pemahaman rumus."),
                        Word("w153_7", "加速", "jiāsù", "Mempercepat", "Kerja", "高铁离开站台后开始明显加速。", "Gāotiě líkāi zhàntái hòu kāishǐ míngxiǎn jiāsù.", "Kereta cepat mulai mempercepat laju usai keluar peron."),
                        Word("w153_8", "减肥", "jiǎnféi", "Menurunkan berat badan", "Kerja", "科学减肥需要运动与均衡饮食结合。", "Kēxué jiǎnféi xūyào yùndòng yǔ jūnhéng yǐnshí jiéhé.", "Menurunkan berat badan sehat butuh olahraga dan gizi seimbang.")
                    ),
                    exercises = bab153Stage2Part1Exercises,
                    exercisesPart1 = bab153Stage2Part1Exercises,
                    exercisesPart2 = bab153Stage2Part2Exercises
                ),
                Lesson(
                    id = "u153_l3",
                    title = "Kelangkaan, Kedataran, Keseimbangan & Rata-rata",
                    subtitle = "Kosakata 难得, 平, 平衡, dan 平均",
                    grammarNote = "Konsep keseimbangan & rata-rata: 难得 (nándé - langka), 平 (píng - datar/rata), 平衡 (pínghéng - seimbang), 平均 (píngjūn - rata-rata).",
                    newWords = listOf(
                        Word("w153_9", "难得", "nándé", "Langka / sulit didapat", "Sifat", "这次向专家学习的机会非常难得。", "Zhè cì xiàng zhuānjiā xuéxí de jīhuì fēicháng nándé.", "Kesempatan belajar kepada ahli kali ini sangat langka."),
                        Word("w153_10", "平", "píng", "Datar / rata", "Sifat / Kerja", "实验桌表面很平，仪器放得很稳。", "Shíyànzhuō biǎomiàn hěn píng, yíqì fàng de hěn wěn.", "Permukaan meja percobaan sangat datar, alat berdiri stabil."),
                        Word("w153_11", "平衡", "pínghéng", "Seimbang / menyeimbangkan", "Sifat / Kerja", "保持学习与休息的平衡非常重要。", "Bǎochí xuéxí yǔ xiūxi de pínghéng fēicháng zhòngyào.", "Menjaga keseimbangan belajar dan istirahat sangat penting."),
                        Word("w153_12", "平均", "píngjūn", "Rata-rata", "Kerja / Sifat", "这次数学考试全班平均分达到九十。", "Zhècì shùxué kǎoshì quánbān píngjūn fēn dádào jiǔshí.", "Nilai rata-rata kelas pada ujian matematika ini mencapai 90.")
                    ),
                    exercises = bab153Stage3Part1Exercises,
                    exercisesPart1 = bab153Stage3Part1Exercises,
                    exercisesPart2 = bab153Stage3Part2Exercises
                ),
                Lesson(
                    id = "u153_l4",
                    title = "Menghapus, Meregangkan, Kedalaman & Membilang",
                    subtitle = "Kosakata 删除, 伸, 深度, dan 数",
                    grammarNote = "Operasi data & dimensi: 删除 (shānchú - menghapus), 伸 (shēn - mengulurkan/meregangkan), 深度 (shēndù - kedalaman), 数 (shǔ - membilang/menghitung).",
                    newWords = listOf(
                        Word("w153_13", "删除", "shānchú", "Menghapus", "Kerja", "统计前请删除表格中的重复数据。", "Tǒngjì qián qǐng shānchú biǎogé zhōng de chóngfù shùjù.", "Sebelum statistik, hapus data duplikat di tabel."),
                        Word("w153_14", "伸", "shēn", "Mengulurkan / meregangkan", "Kerja", "朋友遇困时他总是伸出援手。", "Péngyou yùkùn shí tā zǒngshì shēn chū yuánshǒu.", "Saat teman kesulitan, dia selalu mengulurkan tangan membantu."),
                        Word("w153_15", "深度", "shēndù", "Kedalaman", "Benda / Sifat", "科考船测出了湖泊的最大深度。", "Kēkǎochuán cè chū le húpō de zuìdà shēndù.", "Kapal riset mengukur kedalaman maksimum danau tersebut."),
                        Word("w153_16", "数", "shǔ", "Membilang / menghitung", "Kerja", "请数一下今天新到了多少本书。", "Qǐng shǔ yíxià jīntiān xīn dào le duōshao běn shū.", "Tolong hitung berapa buku baru yang datang hari ini.")
                    ),
                    exercises = bab153Stage4Part1Exercises,
                    exercisesPart1 = bab153Stage4Part1Exercises,
                    exercisesPart2 = bab153Stage4Part2Exercises
                ),
                Lesson(
                    id = "u153_l5",
                    title = "Statistik, Tak Terhitung, Sistem & Bilangan Besar",
                    subtitle = "Kosakata 统计, 无数, 系统, dan 亿",
                    grammarNote = "Sintesis kuantitatif HSK 5: 统计 (tǒngjì - statistik/menghitung total), 无数 (wúshù - tak terhitung), 系统 (xìtǒng - sistem/sistematis), 亿 (yì - ratus juta / 10^8).",
                    newWords = listOf(
                        Word("w153_17", "统计", "tǒngjì", "Statistik / menghitung total", "Kerja", "请统计一下本周报名参赛的人数。", "Qǐng tǒngjì yíxià běnzhōu bàomíng cānsài de rénshù.", "Tolong hitung total peserta yang mendaftar lomba pekan ini."),
                        Word("w153_18", "无数", "wúshù", "Tak terhitung", "Sifat", "经过无数次试验，科学家终于成功了。", "Jīngguò wúshù cì shìyàn, kēxuéjiā zhōngyú chénggōng le.", "Setelah tak terhitung uji coba, ilmuwan akhirnya berhasil."),
                        Word("w153_19", "系统", "xìtǒng", "Sistem / sistematis", "Benda / Sifat", "我们要系统地学习汉语语法知识。", "Wǒmen yào xìtǒng de xuéxí Hànyǔ yǔfǎ zhīshi.", "Kita perlu belajar tata bahasa Mandarin secara sistematis."),
                        Word("w153_20", "亿", "yì", "Ratus juta", "Angka", "一亿等于一百个一百万。", "Yí yì děngyú yìbǎi ge yìbǎiwàn.", "Satu yì sama dengan seratus juta.")
                    ),
                    exercises = bab153Stage5Part1Exercises,
                    exercisesPart1 = bab153Stage5Part1Exercises,
                    exercisesPart2 = bab153Stage5Part2Exercises
                )
            )
        ),
        // BAB 154: Ujian, Evaluasi, Prestasi & Standar Mutu (考核测评、成绩标准与追求卓越)
        UnitCourse(
            id = "unit_154",
            unitNumber = 154,
            title = "Ujian, Evaluasi, Prestasi & Standar Mutu",
            subtitle = "Penilaian, tes, jenjang kompetensi, kelulusan, sertifikat, rekor prestasi, dan standar keunggulan HSK 5",
            bannerTitle = "Evaluasi & Prestasi",
            emoji = "🏆",
            level = "Level 154 (HSK 5)",
            story = stories.getOrElse(153) { stories.first() },
            nodes = listOf(
                PathNode("u154_n1", "Referensi, Tes & Tingkat Dasar", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u154_l1"),
                PathNode("u154_n2", "Unggul, Tim & Tingkat Lanjut", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u154_l2"),
                PathNode("u154_n3", "Kelulusan, Rekor & Upgrade", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u154_l3"),
                PathNode("u154_n4", "Lembar Ujian, Kebutuhan & Mutu", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u154_l4"),
                PathNode("u154_n5", "Sertifikat, Menengah & Cita-cita", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u154_l5"),
                PathNode("u154_n6", "Kuis Cerita Bab 154", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u154_l1"),
                PathNode("u154_n7", "Review & Checkpoint Bab 154", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u154_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u154_l1",
                    title = "Referensi, Pengujian, Super & Tingkat Dasar",
                    subtitle = "Kosakata 参考, 测试, 超级, dan 初级",
                    grammarNote = "Fondasi evaluasi akademik: 参考 (cānkǎo - merujuk/referensi), 测试 (cèshì - menguji/tes), 超级 (chāojí - super/sangat), 初级 (chūjí - tingkat dasar).",
                    newWords = listOf(
                        Word("w154_1", "参考", "cānkǎo", "Merujuk / referensi", "Kerja", "写论文之前，我参考了很多学术资料。", "Xiě lùnwén zhīqián, wǒ cānkǎo le hěn duō xuéshù zīliào.", "Sebelum menulis makalah, saya merujuk banyak referensi akademik."),
                        Word("w154_2", "测试", "cèshì", "Menguji / tes", "Kerja", "新软件上线之前必须经过严格测试。", "Xīn ruǎnjiàn shàngxiàn zhīqián bìxū jīngguò yángé cèshì.", "Sebelum diluncurkan, perangkat lunak baru wajib melewati pengujian ketat."),
                        Word("w154_3", "超级", "chāojí", "Super / sangat", "Sifat", "这台超级计算机的运算速度令人惊叹。", "Zhè tái chāojí jìsuànjī de yùnsuàn sùdù lìngrén jīngtàn.", "Kecepatan komputasi superkomputer ini sungguh menakjubkan."),
                        Word("w154_4", "初级", "chūjí", "Tingkat dasar", "Sifat", "零基础的学员建议从初级课程开始学起。", "Líng jīchǔ de xuéyuán jiànyì cóng chūjí kèchéng kāishǐ xuéqǐ.", "Peserta tanpa dasar disarankan mulai belajar dari kursus tingkat dasar.")
                    ),
                    exercises = bab154Stage1Part1Exercises,
                    exercisesPart1 = bab154Stage1Part1Exercises,
                    exercisesPart2 = bab154Stage1Part2Exercises
                ),
                Lesson(
                    id = "u154_l2",
                    title = "Keunggulan, Kesetaraan, Tim & Tingkat Lanjut",
                    subtitle = "Kosakata 出色, 等于, 队伍, dan 高级",
                    grammarNote = "Kinerja & jenjang kompetensi: 出色 (chūsè - luar biasa/unggul), 等于 (děngyú - sama dengan), 队伍 (duìwu - tim/barisan), 高级 (gāojí - tingkat lanjut).",
                    newWords = listOf(
                        Word("w154_5", "出色", "chūsè", "Luar biasa / unggul", "Sifat", "她在国际演讲比赛中表现得非常出色。", "Tā zài guójì yǎnjiǎng bǐsài zhōng biǎoxiàn de fēicháng chūsè.", "Ia tampil sangat luar biasa dalam lomba pidato internasional."),
                        Word("w154_6", "等于", "děngyú", "Sama dengan", "Kerja", "一公里正好等于一千米。", "Yì gōnglǐ zhènghǎo děngyú yìqiān mǐ.", "Satu kilometer tepat sama dengan seribu meter."),
                        Word("w154_7", "队伍", "duìwu", "Tim / barisan", "Benda", "这支年轻的科研队伍充满活力和创造力。", "Zhè zhī niánqīng de kēyán duìwu chōngmǎn huólì hé chuàngzàolì.", "Tim riset muda ini penuh dengan semangat dan kreativitas."),
                        Word("w154_8", "高级", "gāojí", "Tingkat lanjut", "Sifat", "经过两年系统学习，她顺利进入了高级班。", "Jīngguò liǎng nián xìtǒng xuéxí, tā shùnlì jìnrù le gāojí bān.", "Setelah dua tahun belajar sistematis, ia lancar masuk ke kelas tingkat lanjut.")
                    ),
                    exercises = bab154Stage2Part1Exercises,
                    exercisesPart1 = bab154Stage2Part1Exercises,
                    exercisesPart2 = bab154Stage2Part2Exercises
                ),
                Lesson(
                    id = "u154_l3",
                    title = "Tingkatan, Kelulusan, Rekor & Pemutakhiran",
                    subtitle = "Kosakata 级, 及格, 纪录, dan 升级",
                    grammarNote = "Pencapaian & kenaikan level: 级 (jí - tingkat/level), 及格 (jígé - lulus ujian), 纪录 (jìlù - rekor prestasi), 升级 (shēngjí - naik tingkat/upgrade).",
                    newWords = listOf(
                        Word("w154_9", "级", "jí", "Tingkat / level", "Benda", "她已经通过了汉语水平五级考试。", "Tā yǐjīng tōngguò le Hànyǔ shuǐpíng wǔ jí kǎoshì.", "Ia sudah lulus ujian kemahiran bahasa Mandarin tingkat lima."),
                        Word("w154_10", "及格", "jígé", "Lulus ujian", "Kerja", "只要认真复习，这次期末考试一定能及格。", "Zhǐyào rènzhēn fùxí, zhè cì qīmò kǎoshì yídìng néng jígé.", "Asalkan giat mengulang pelajaran, ujian akhir kali ini pasti bisa lulus."),
                        Word("w154_11", "纪录", "jìlù", "Rekor prestasi", "Benda", "这位运动员在决赛中打破了校纪录。", "Zhèwèi yùndòngyuán zài juésài zhōng dǎpò le xiào jìlù.", "Atlet ini memecahkan rekor sekolah pada babak final."),
                        Word("w154_12", "升级", "shēngjí", "Naik tingkat / upgrade", "Kerja", "为了提高效率，公司决定全面升级办公系统。", "Wèile tígāo xiàolǜ, gōngsī juédìng quánmiàn shēngjí bàngōng xìtǒng.", "Demi meningkatkan efisiensi, perusahaan memutuskan memutakhirkan sistem kantor secara menyeluruh.")
                    ),
                    exercises = bab154Stage3Part1Exercises,
                    exercisesPart1 = bab154Stage3Part1Exercises,
                    exercisesPart2 = bab154Stage3Part2Exercises
                ),
                Lesson(
                    id = "u154_l4",
                    title = "Lembar Ujian, Perangkat, Kebutuhan & Mutu Unggul",
                    subtitle = "Kosakata 试卷, 鼠标, 需求, dan 优良",
                    grammarNote = "Sarana asesmen & kualitas: 试卷 (shìjuàn - lembar ujian), 鼠标 (shǔbiāo - tetikus/mouse), 需求 (xūqiú - kebutuhan/permintaan), 优良 (yōuliáng - sangat baik/unggul).",
                    newWords = listOf(
                        Word("w154_13", "试卷", "shìjuàn", "Lembar ujian", "Benda", "交试卷之前请仔细检查每一道题目。", "Jiāo shìjuàn zhīqián qǐng zǐxì jiǎnchá měiyī dào tímù.", "Sebelum menyerahkan lembar ujian, harap periksa setiap soal dengan teliti."),
                        Word("w154_14", "鼠标", "shǔbiāo", "Tetikus / mouse", "Benda", "在电脑上答题时，请用鼠标点击正确选项。", "Zài diànnǎo shàng dátí shí, qǐng yòng shǔbiāo diǎnjī zhèngquè xuǎnxiàng.", "Saat menjawab di komputer, silakan gunakan tetikus untuk mengeklik pilihan yang benar."),
                        Word("w154_15", "需求", "xūqiú", "Kebutuhan / permintaan", "Benda", "这套课程设计完全符合学习者的实际需求。", "Zhè tào kèchéng shèjì wánquán fúhé xuéxízhě de shíjì xūqiú.", "Rancangan kursus ini sepenuhnya memenuhi kebutuhan nyata para pelajar."),
                        Word("w154_16", "优良", "yōuliáng", "Sangat baik / unggul", "Sifat", "这批产品质量优良，赢得了客户的信赖。", "Zhè pī chǎnpǐn zhìliàng yōuliáng, yíngdé le kèhù de xìnlài.", "Kumpulan produk ini bermutu sangat baik dan meraih kepercayaan pelanggan.")
                    ),
                    exercises = bab154Stage4Part1Exercises,
                    exercisesPart1 = bab154Stage4Part1Exercises,
                    exercisesPart2 = bab154Stage4Part2Exercises
                ),
                Lesson(
                    id = "u154_l5",
                    title = "Sertifikat, Tingkat Menengah & Mengejar Keunggulan",
                    subtitle = "Kosakata 证书, 中级, 追, dan 追求",
                    grammarNote = "Sintesis prestasi HSK 5: 证书 (zhèngshū - sertifikat), 中级 (zhōngjí - tingkat menengah), 追 (zhuī - mengejar), 追求 (zhuīqiú - mengupayakan/mengejar cita-cita).",
                    newWords = listOf(
                        Word("w154_17", "证书", "zhèngshū", "Sertifikat", "Benda", "通过考核的学员都会获得官方结业证书。", "Tōngguò kǎohé de xuéyuán dōu huì huòdé guānfāng jiéyè zhèngshū.", "Peserta yang lulus evaluasi semuanya akan memperoleh sertifikat kelulusan resmi."),
                        Word("w154_18", "中级", "zhōngjí", "Tingkat menengah", "Sifat", "这本中级阅读教材收录了很多实用短文。", "Zhè běn zhōngjí yuèdú jiàocái shōulù le hěn duō shíyòng duǎnwén.", "Buku bacaan tingkat menengah ini memuat banyak bacaan pendek yang praktis."),
                        Word("w154_19", "追", "zhuī", "Mengejar", "Kerja", "即使暂时落后，他也从不放弃追赶进度。", "Jíshǐ zànshí luòhòu, tā yě cóngbù fàngqì zhuī gǎn jìndù.", "Meskipun sementara tertinggal, ia tidak pernah menyerah mengejar ketertinggalan."),
                        Word("w154_20", "追求", "zhuīqiú", "Mengupayakan / mengejar", "Kerja", "精益求精的工匠始终追求最高品质标准。", "Jīngyìqiújīng de gōngjiàng shǐzhōng zhuīqiú zuìgāo pǐnzhì biāozhǔn.", "Perajin yang perfeksionis selalu mengejar standar mutu tertinggi.")
                    ),
                    exercises = bab154Stage5Part1Exercises,
                    exercisesPart1 = bab154Stage5Part1Exercises,
                    exercisesPart2 = bab154Stage5Part2Exercises
                )
            )
        ),
        // BAB 155: Kebijaksanaan, Pengalaman & Refleksi Belajar (经验总结、智慧领悟与终身学习)
        UnitCourse(
            id = "unit_155",
            unitNumber = 155,
            title = "Kebijaksanaan, Pengalaman & Refleksi Belajar",
            subtitle = "Pelajaran hidup, pengalaman berharga, wawasan, penguasaan keahlian, dan refleksi diri HSK 5",
            bannerTitle = "Kebijaksanaan & Refleksi",
            emoji = "🌟",
            level = "Level 155 (HSK 5)",
            story = stories.getOrElse(154) { stories.first() },
            nodes = listOf(
                PathNode("u155_n1", "Pusaka, Kemampuan & Pengalaman", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u155_l1"),
                PathNode("u155_n2", "Wawasan, Refleksi & Klasik", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u155_l2"),
                PathNode("u155_n3", "Pelatihan, Konsistensi & Pengalaman", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u155_l3"),
                PathNode("u155_n4", "Penguasaan, Kebijaksanaan & Diri", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u155_l4"),
                PathNode("u155_n5", "Kantor Pusat, Total & Optimal", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u155_l5"),
                PathNode("u155_n6", "Kuis Cerita Bab 155", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u155_l1"),
                PathNode("u155_n7", "Review & Checkpoint Bab 155", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u155_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u155_l1",
                    title = "Harta Berharga, Keterampilan, Kaca & Pengalaman Lampau",
                    subtitle = "Kosakata 宝, 本领, 玻璃, dan 曾经",
                    grammarNote = "Fondasi refleksi pengalaman: 宝 (bǎo - harta berharga/pusaka), 本领 (běnlǐng - keterampilan/kemampuan), 玻璃 (bōli - kaca), 曾经 (céngjīng - pernah).",
                    newWords = listOf(
                        Word("w155_1", "宝", "bǎo", "Harta berharga / pusaka", "Benda", "丰富的实践经验是人生最宝贵的财宝。", "Fēngfù de shíjiàn jīngyàn shì rénshēng zuì bǎoguì de cái bǎo.", "Pengalaman praktik yang kaya adalah harta paling berharga dalam hidup."),
                        Word("w155_2", "本领", "běnlǐng", "Keterampilan / kemampuan", "Benda", "只有勤奋刻苦，才能练就过硬的本领。", "Zhǐyǒu qínfèn kèkǔ, cái néng liàn jiù guòyìng de běnlǐng.", "Hanya dengan rajin dan tekun, seseorang bisa melatih keterampilan yang tangguh."),
                        Word("w155_3", "玻璃", "bōli", "Kaca", "Benda", "阳光透过明亮的玻璃窗照进了教室。", "Yángguāng tòuguò míngliàng de bōli chuāng zhào jìn le jiàoshì.", "Cahaya matahari menembus jendela kaca yang bening masuk ke ruang kelas."),
                        Word("w155_4", "曾经", "céngjīng", "Pernah", "Keterangan", "她曾经在这所大学担任过汉语教授。", "Tā céngjīng zài zhè suǒ dàxué dānrèn guo Hànyǔ jiàoshòu.", "Ia pernah menjabat sebagai profesor bahasa Mandarin di universitas ini.")
                    ),
                    exercises = bab155Stage1Part1Exercises,
                    exercisesPart1 = bab155Stage1Part1Exercises,
                    exercisesPart2 = bab155Stage1Part2Exercises
                ),
                Lesson(
                    id = "u155_l2",
                    title = "Pengetahuan Umum, Refleksi, Apresiasi & Karya Klasik",
                    subtitle = "Kosakata 常识, 反映, 鼓掌, dan 经典",
                    grammarNote = "Wawasan & apresiasi: 常识 (chángshí - pengetahuan umum), 反映 (fǎnyìng - mencerminkan/melaporkan), 鼓掌 (gǔzhǎng - bertepuk tangan), 经典 (jīngdiǎn - klasik/mahakarya).",
                    newWords = listOf(
                        Word("w155_5", "常识", "chángshí", "Pengetahuan umum", "Benda", "掌握基本的安全常识对每个人都很重要。", "Zhǎngwò jīběn de ānquán chángshí duì měigè rén dōu hěn zhòngyào.", "Menguasai pengetahuan umum keselamatan dasar sangat penting bagi setiap orang."),
                        Word("w155_6", "反映", "fǎnyìng", "Mencerminkan / melaporkan", "Kerja", "这份调查报告真实反映了大家的意见。", "Zhè fèn diàochá bàogào zhēnshí fǎnyìng le dàjiā de yìjiàn.", "Laporan survei ini secara jujur mencerminkan pendapat semua orang."),
                        Word("w155_7", "鼓掌", "gǔzhǎng", "Bertepuk tangan", "Kerja", "演讲结束后，全场观众热烈鼓掌致敬。", "Yǎnjiǎng jiéshù hòu, quánchǎng guānzhòng rèliè gǔzhǎng zhìjìng.", "Setelah pidato berakhir, seluruh hadirin bertepuk tangan meriah memberi penghormatan."),
                        Word("w155_8", "经典", "jīngdiǎn", "Klasik / mahakarya", "Benda / Sifat", "这部经典著作历经百年依然广受欢迎。", "Zhè bù jīngdiǎn zhùzuò lìjīng bǎi nián yīrán guǎngshòu huānyíng.", "Karya klasik ini telah melampaui seratus tahun namun tetap sangat digemari.")
                    ),
                    exercises = bab155Stage2Part1Exercises,
                    exercisesPart1 = bab155Stage2Part1Exercises,
                    exercisesPart2 = bab155Stage2Part2Exercises
                ),
                Lesson(
                    id = "u155_l3",
                    title = "Pelatihan, Konsistensi, Pengalaman Langsung & Genggaman",
                    subtitle = "Kosakata 培训, 始终, 体验, dan 握",
                    grammarNote = "Proses pengembangan diri: 培训 (péixùn - pelatihan/melatih), 始终 (shǐzhōng - dari awal hingga akhir/selalu), 体验 (tǐyàn - mengalami), 握 (wò - menggenggam).",
                    newWords = listOf(
                        Word("w155_9", "培训", "péixùn", "Pelatihan / melatih", "Kerja", "公司每季度都为新员工安排专业技能培训。", "Gōngsī měi jìdù dōu wèi xīn yuángōng ānpái zhuānyè jìnéng péixùn.", "Perusahaan setiap triwulan menjadwalkan pelatihan keahlian profesional bagi karyawan baru."),
                        Word("w155_10", "始终", "shǐzhōng", "Dari awal hingga akhir / selalu", "Keterangan", "无论遇到多大困难，她始终保持乐观心态。", "Wúlùn yùdào duō dà kùnnan, tā shǐzhōng bǎochí lèguān xīntài.", "Betapapun besar kesulitan yang dihadapi, ia selalu menjaga sikap optimis."),
                        Word("w155_11", "体验", "tǐyàn", "Mengalami / pengalaman", "Kerja", "亲自体验当地文化让这次旅行格外难忘。", "Qīnzì tǐyàn dāngdì wénhuà ràng zhè cì lǚxíng géwài nánwàng.", "Mengalami langsung budaya setempat membuat perjalanan ini sangat tak terlupakan."),
                        Word("w155_12", "握", "wò", "Menggenggam / memegang", "Kerja", "老朋友重逢时，两人紧紧握住了对方的手。", "Lǎo péngyou chóngféng shí, liǎngrén jǐnjǐn wò zhù le duìfāng de shǒu.", "Saat sahabat lama bertemu kembali, keduanya menggenggam erat tangan satu sama lain.")
                    ),
                    exercises = bab155Stage3Part1Exercises,
                    exercisesPart1 = bab155Stage3Part1Exercises,
                    exercisesPart2 = bab155Stage3Part2Exercises
                ),
                Lesson(
                    id = "u155_l4",
                    title = "Tepuk Tangan, Penguasaan, Kebijaksanaan & Diri Sendiri",
                    subtitle = "Kosakata 掌声, 掌握, 智慧, dan 自身",
                    grammarNote = "Kematangan intelektual: 掌声 (zhǎngshēng - tepuk tangan), 掌握 (zhǎngwò - menguasai), 智慧 (zhìhuì - kebijaksanaan), 自身 (zìshēn - diri sendiri).",
                    newWords = listOf(
                        Word("w155_13", "掌声", "zhǎngshēng", "Tepuk tangan", "Benda", "教授走上讲台时，礼堂里响起了热烈的掌声。", "Jiàoshòu zǒu shàng jiǎngtái shí, lǐtáng lǐ xiǎngqǐ le rèliè de zhǎngshēng.", "Saat profesor naik ke podium, tepuk tangan meriah bergema di aula."),
                        Word("w155_14", "掌握", "zhǎngwò", "Menguasai", "Kerja", "通过反复练习，她已经熟练掌握了三门外语。", "Tōngguò fǎnfù liànxí, tā yǐjīng shúliàn zhǎngwò le sān mén wàiyǔ.", "Melalui latihan berulang, ia sudah fasih menguasai tiga bahasa asing."),
                        Word("w155_15", "智慧", "zhìhuì", "Kebijaksanaan", "Benda", "古老的建筑凝聚了劳动人民的无穷智慧。", "Gǔlǎo de jiànzhù níngjù le láodòng rénmín de wúqióng zhìhuì.", "Bangunan kuno ini memadukan kebijaksanaan tak terbatas dari para pekerja."),
                        Word("w155_16", "自身", "zìshēn", "Diri sendiri", "Benda", "学会反思自身的不足，才能不断成长进步。", "Xuéhuì fǎnsī zìshēn de bùzú, cái néng búduàn chéngzhǎng jìnbù.", "Belajar merefleksikan kekurangan diri sendiri barulah bisa terus tumbuh dan maju.")
                    ),
                    exercises = bab155Stage4Part1Exercises,
                    exercisesPart1 = bab155Stage4Part1Exercises,
                    exercisesPart2 = bab155Stage4Part2Exercises
                ),
                Lesson(
                    id = "u155_l5",
                    title = "Kantor Pusat, Total, Pemimpin & Pilihan Optimal",
                    subtitle = "Kosakata 总部, 总共, 总统, dan 最佳",
                    grammarNote = "Sintesis Modul Makro 5: 总部 (zǒngbù - kantor pusat), 总共 (zǒnggòng - seluruhnya/total), 总统 (zǒngtǒng - presiden), 最佳 (zuìjiā - terbaik/optimal).",
                    newWords = listOf(
                        Word("w155_17", "总部", "zǒngbù", "Kantor pusat / markas besar", "Benda", "这家跨国科技公司的总部设在上海。", "Zhè jiā kuàguó kējì gōngsī de zǒngbù shè zài Shànghǎi.", "Kantor pusat perusahaan teknologi multinasional ini berlokasi di Shanghai."),
                        Word("w155_18", "总共", "zǒnggòng", "Seluruhnya / total", "Keterangan", "这套汉语教材总共包含五个学习模块。", "Zhè tào Hànyǔ jiàocái zǒnggòng bāohán wǔ ge xuéxí mókuài.", "Seri buku ajar Mandarin ini seluruhnya mencakup lima modul pembelajaran."),
                        Word("w155_19", "总统", "zǒngtǒng", "Presiden", "Benda", "总统在国际教育峰会上发表了重要演讲。", "Zǒngtǒng zài guójì jiàoyù fēnghuì shàng fābiǎo le zhòngyào yǎnjiǎng.", "Presiden menyampaikan pidato penting pada konferensi tingkat tinggi pendidikan internasional."),
                        Word("w155_20", "最佳", "zuìjiā", "Terbaik / optimal", "Sifat", "清晨头脑清醒，是朗读和记忆词汇的最佳时机。", "Qīngchén tóunǎo qīngxǐng, shì lǎngdú hé jìyì cíhuì de zuìjiā shíjī.", "Pagi hari saat pikiran jernih adalah waktu terbaik untuk membaca nyaring dan menghafal kosakata.")
                    ),
                    exercises = bab155Stage5Part1Exercises,
                    exercisesPart1 = bab155Stage5Part1Exercises,
                    exercisesPart2 = bab155Stage5Part2Exercises
                )
            )
        ),
        // BAB 156: Profesi, Rekrutmen & Perjalanan Karier (各行各业、求职招聘与职业规划)
        UnitCourse(
            id = "unit_156",
            unitNumber = 156,
            title = "Profesi, Rekrutmen & Perjalanan Karier",
            subtitle = "Beragam profesi, lamaran kerja, CV, wawancara, promosi karier, dan pensiun tingkat HSK 5",
            bannerTitle = "Profesi & Karier",
            emoji = "💼",
            level = "Level 156 (HSK 5)",
            story = stories.getOrElse(155) { stories.first() },
            nodes = listOf(
                PathNode("u156_n1", "Wawancara, Coba & Industri", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u156_l1"),
                PathNode("u156_n2", "CV, Rekrutmen & Serah Terima", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u156_l2"),
                PathNode("u156_n3", "Tantangan, Orientasi & Rekrut", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u156_l3"),
                PathNode("u156_n4", "Pertumbuhan & Promosi Karier", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u156_l4"),
                PathNode("u156_n5", "Pensiun, Publikasi & Aplikasi", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u156_l5"),
                PathNode("u156_n6", "Kuis Cerita Bab 156", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u156_l1"),
                PathNode("u156_n7", "Review & Checkpoint Bab 156", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u156_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u156_l1",
                    title = "Wawancara, Mencoba, Mengundurkan Diri & Industri",
                    subtitle = "Kosakata 采访, 尝试, 辞职, dan 行业",
                    grammarNote = "Awal eksplorasi karier: 采访 (cǎifǎng - mewawancarai), 尝试 (chángshì - mencoba), 辞职 (cízhí - mengundurkan diri), 行业 (hángyè - industri/sektor).",
                    newWords = listOf(
                        Word("w156_1", "采访", "cǎifǎng", "Mewawancarai", "Kerja", "这位记者正在采访一位著名的企业家。", "Zhè wèi jìzhě zhèngzài cǎifǎng yí wèi zhùmíng de qǐyèjiā.", "Wartawan ini sedang mewawancarai seorang pengusaha terkenal."),
                        Word("w156_2", "尝试", "chángshì", "Mencoba", "Kerja", "毕业后，她决定勇敢尝试全新的职业方向。", "Bìyè hòu, tā juédìng yǒnggǎn chángshì quánxīn de zhíyè fāngxiàng.", "Setelah lulus, ia memutuskan berani mencoba arah karier yang sama sekali baru."),
                        Word("w156_3", "辞职", "cízhí", "Mengundurkan diri", "Kerja", "为了回家创业，他上个月递交了辞职申请。", "Wèile huíjiā chuàngyè, tā shàng ge yuè dìjiāo le cízhí shēnqǐng.", "Demi pulang kampung merintis usaha, ia bulan lalu mengajukan permohonan pengunduran diri."),
                        Word("w156_4", "行业", "hángyè", "Industri / sektor", "Benda", "近几年新能源行业发展非常迅速。", "Jìn jǐ nián xīnnéngyuán hángyè fāzhǎn fēicháng xùnsù.", "Beberapa tahun terakhir industri energi baru berkembang sangat pesat.")
                    ),
                    exercises = bab156Stage1Part1Exercises,
                    exercisesPart1 = bab156Stage1Part1Exercises,
                    exercisesPart2 = bab156Stage1Part2Exercises
                ),
                Lesson(
                    id = "u156_l2",
                    title = "Mendayung, Daftar Riwayat Hidup, Kerja & Keluar Kerja",
                    subtitle = "Kosakata 划, 简历, 就业, dan 离职",
                    grammarNote = "Lamaran & mobilitas kerja: 划 (huá - mendayung), 简历 (jiǎnlì - daftar riwayat hidup/CV), 就业 (jiùyè - mendapat pekerjaan), 离职 (lízhí - meninggalkan pekerjaan).",
                    newWords = listOf(
                        Word("w156_5", "划", "huá", "Mendayung", "Kerja", "周末大家在公园的湖面上一起划船放松。", "Zhōumò dàjiā zài gōngyuán de húmiàn shàng yìqǐ huá chuán fàngsōng.", "Akhir pekan semua orang bersama-sama mendayung perahu di danau taman untuk bersantai."),
                        Word("w156_6", "简历", "jiǎnlì", "Daftar riwayat hidup / CV", "Benda", "求职之前请认真修改个人简历并突出优势。", "Qiúzhí zhīqián qǐng rènzhēn xiūgǎi gèrén jiǎnlì bìng tūchū yōushì.", "Sebelum melamar kerja, harap perbaiki CV pribadi dengan saksama dan tonjolkan keunggulan."),
                        Word("w156_7", "就业", "jiùyè", "Mendapat pekerjaan", "Kerja", "大学就业指导中心每年都举办春季招聘会。", "Dàxué jiùyè zhǐdǎo zhōngxīn měinián dōu jǔbàn chūnjì zhāopìnhuì.", "Pusat bimbingan karier universitas setiap tahun menyelenggarakan bursa kerja musim semi."),
                        Word("w156_8", "离职", "lízhí", "Meninggalkan pekerjaan", "Kerja", "办理离职手续之前，请先完成工作交接。", "Bànlǐ lízhí shǒuxù zhīqián, qǐng xiān wánchéng gōngzuò jiāojiē.", "Sebelum mengurus prosedur pengunduran diri, harap selesaikan serah terima pekerjaan terlebih dahulu.")
                    ),
                    exercises = bab156Stage2Part1Exercises,
                    exercisesPart1 = bab156Stage2Part1Exercises,
                    exercisesPart2 = bab156Stage2Part2Exercises
                ),
                Lesson(
                    id = "u156_l3",
                    title = "Menghadapi, Orientasi, Perekrutan & Permohonan",
                    subtitle = "Kosakata 面临, 面向, 聘请, dan 请求",
                    grammarNote = "Strategi rekrutmen & tantangan: 面临 (miànlín - menghadapi), 面向 (miànxiàng - berorientasi pada), 聘请 (pìnqǐng - merekrut/mempekerjakan), 请求 (qǐngqiú - meminta/permohonan).",
                    newWords = listOf(
                        Word("w156_9", "面临", "miànlín", "Menghadapi", "Kerja", "初创企业在成长阶段往往面临激烈竞争。", "Chūchuàng qǐyè zài chéngzhǎng jiēduàn wǎngwǎng miànlín jīliè jìngzhēng.", "Perusahaan rintisan pada tahap pertumbuhan kerap menghadapi persaingan sengit."),
                        Word("w156_10", "面向", "miànxiàng", "Berorientasi pada", "Kerja", "这项奖学金计划面向全球优秀青年开放。", "Zhè xiàng jiǎngxuéjīn jìhuà miànxiàng quánqiú yōuxiù qīngnián kāifàng.", "Program beasiswa ini terbuka dan berorientasi bagi pemuda berprestasi di seluruh dunia."),
                        Word("w156_11", "聘请", "pìnqǐng", "Merekrut / mempekerjakan", "Kerja", "公司高薪聘请了一位经验丰富的法律顾问。", "Gōngsī gāoxīn pìnqǐng le yí wèi jīngyàn fēngfù de fǎlǜ gùwèn.", "Perusahaan merekrut seorang penasihat hukum berpengalaman dengan gaji tinggi."),
                        Word("w156_12", "请求", "qǐngqiú", "Meminta / permohonan", "Kerja / Benda", "经理认真考虑后同意了她的调岗请求。", "Jīnglǐ rènzhēn kǎolǜ hòu tóngyì le tā de diàogǎng qǐngqiú.", "Setelah mempertimbangkan dengan saksama, manajer menyetujui permohonan mutasi divisinya.")
                    ),
                    exercises = bab156Stage3Part1Exercises,
                    exercisesPart1 = bab156Stage3Part1Exercises,
                    exercisesPart2 = bab156Stage3Part2Exercises
                ),
                Lesson(
                    id = "u156_l4",
                    title = "Perumpamaan, Kenaikan, Pengangguran & Promosi",
                    subtitle = "Kosakata 如, 上升, 失业, dan 提升",
                    grammarNote = "Dinamika pasar kerja: 如 (rú - seperti/jika), 上升 (shàngshēng - naik/meningkat), 失业 (shīyè - menganggur/hilang kerja), 提升 (tíshēng - meningkatkan/promosi).",
                    newWords = listOf(
                        Word("w156_13", "如", "rú", "Seperti / jika", "Sambung", "如有任何疑问，欢迎随时联系人事部门。", "Rú yǒu rènhé yíwèn, huānyíng suíshí liánxì rénshì bùmén.", "Jika ada pertanyaan apa pun, silakan hubungi departemen personalia kapan saja."),
                        Word("w156_14", "上升", "shàngshēng", "Naik / meningkat", "Kerja", "今年以来，这家公司的业绩持续上升。", "Jīnnián yǐlái, zhè jiā gōngsī de yèjì chíxù shàngshēng.", "Sejak awal tahun ini, kinerja perusahaan ini terus meningkat."),
                        Word("w156_15", "失业", "shīyè", "Menganggur / hilang kerja", "Kerja", "政府推出了多项职业培训措施帮助失业人员。", "Zhèngfǔ tuīchū le duō xiàng zhíyè péixùn cuòshī bāngzhù shīyè rényuán.", "Pemerintah meluncurkan berbagai program pelatihan kerja untuk membantu para pengangguran."),
                        Word("w156_16", "提升", "tíshēng", "Meningkatkan / promosi", "Kerja", "持续学习新技能能够显著提升职场竞争力。", "Chíxù xuéxí xīn jìnéng nénggòu xiǎnzhù tíshēng zhíchǎng jìngzhēnglì.", "Terus mempelajari keahlian baru mampu meningkatkan daya saing karier secara signifikan.")
                    ),
                    exercises = bab156Stage4Part1Exercises,
                    exercisesPart1 = bab156Stage4Part1Exercises,
                    exercisesPart2 = bab156Stage4Part2Exercises
                ),
                Lesson(
                    id = "u156_l5",
                    title = "Pensiun, Publikasi, Penerapan & Kecukupan",
                    subtitle = "Kosakata 退休, 宣传, 应用, dan 足够",
                    grammarNote = "Sintesis perjalanan karier: 退休 (tuìxiū - pensiun), 宣传 (xuānchuán - mempromosikan/publikasi), 应用 (yìngyòng - menerapkan/aplikasi), 足够 (zúgòu - cukup/memadai).",
                    newWords = listOf(
                        Word("w156_17", "退休", "tuìxiū", "Pensiun", "Kerja", "老教授退休后依然热爱写作与园艺生活。", "Lǎo jiàoshòu tuìxiū hòu yīrán rè'ài xiězuò yǔ yuányì shēnghuó.", "Setelah pensiun, profesor senior itu tetap menggemari kegiatan menulis dan berkebun."),
                        Word("w156_18", "宣传", "xuānchuán", "Mempromosikan / publikasi", "Kerja", "市场团队策划了一场创意十足的品牌宣传活动。", "Shìchǎng tuánduì cèhuà le yì chǎng chuàngyì shízú de pǐnpái xuānchuán huódòng.", "Tim pemasaran merancang sebuah kampanye promosi merek yang penuh kreativitas."),
                        Word("w156_19", "应用", "yìngyòng", "Menerapkan / aplikasi", "Kerja / Sifat", "人工智能技术已经广泛应用于医疗与教育领域。", "Réngōng zhìnéng jìshù yǐjīng guǎngfàn yìngyòng yú yīliáo yǔ jiàoyù lǐngyù.", "Teknologi kecerdasan buatan sudah diterapkan secara luas di bidang medis dan pendidikan."),
                        Word("w156_20", "足够", "zúgòu", "Cukup / memadai", "Sifat / Kerja", "请确保项目启动前准备了足够的资金和人员。", "Qǐng quèbǎo xiàngmù qǐdòng qián zhǔnbèi le zúgòu de zījīn hé rényuán.", "Harap pastikan dana dan personel yang memadai telah disiapkan sebelum proyek dimulai.")
                    ),
                    exercises = bab156Stage5Part1Exercises,
                    exercisesPart1 = bab156Stage5Part1Exercises,
                    exercisesPart2 = bab156Stage5Part2Exercises
                )
            )
        ),
        // BAB 157: Lingkungan Kantor, Rapat & Kolaborasi Tim (办公实务、会议沟通与团队协作)
        UnitCourse(
            id = "unit_157",
            unitNumber = 157,
            title = "Lingkungan Kantor, Rapat & Kolaborasi Tim",
            subtitle = "Kantor, check-in tugas, laporan, konferensi, magang, koordinasi, dan kolaborasi tim HSK 5",
            bannerTitle = "Kantor & Kolaborasi",
            emoji = "🤝",
            level = "Level 157 (HSK 5)",
            story = stories.getOrElse(156) { stories.first() },
            nodes = listOf(
                PathNode("u157_n1", "Melapor, Berita & Operasi", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u157_l1"),
                PathNode("u157_n2", "Konferensi & Foto Bersama", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u157_l2"),
                PathNode("u157_n3", "Kerja Sama, Kumpul & Paduan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u157_l3"),
                PathNode("u157_n4", "Koordinasi, Praktik & Magang", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u157_l4"),
                PathNode("u157_n5", "Tim, Sintesis & Keputusan", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u157_l5"),
                PathNode("u157_n6", "Kuis Cerita Bab 157", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u157_l1"),
                PathNode("u157_n7", "Review & Checkpoint Bab 157", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u157_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u157_l1",
                    title = "Melapor Tugas, Berita, Laporan & Pengoperasian",
                    subtitle = "Kosakata 报到, 报道, 报告, dan 操作",
                    grammarNote = "Aktivitas harian kantor: 报到 (bàodào - melapor tugas/check-in), 报道 (bàodào - melaporkan berita), 报告 (bàogào - laporan), 操作 (cāozuò - mengoperasikan).",
                    newWords = listOf(
                        Word("w157_1", "报到", "bàodào", "Melapor tugas / check-in", "Kerja", "新员工请于周一上午九点到人事部报到。", "Xīn yuángōng qǐng yú zhōuyī shàngwǔ jiǔ diǎn dào rénshìbù bàodào.", "Karyawan baru harap melapor tugas ke departemen personalia pada Senin pukul sembilan pagi."),
                        Word("w157_2", "报道", "bàodào", "Melaporkan berita", "Kerja / Benda", "多家权威媒体报道了这项科技突破。", "Duō jiā quánwēi méitǐ bàodào le zhè xiàng kējì tūpò.", "Banyak media terkemuka memberitakan terobosan teknologi ini."),
                        Word("w157_3", "报告", "bàogào", "Laporan / melaporkan", "Kerja / Benda", "请在周五下班前提交本季度的工作报告。", "Qǐng zài zhōuwǔ xiàbān qián tíjiāo běn jìdù de gōngzuò bàogào.", "Harap serahkan laporan kerja triwulan ini sebelum jam pulang kerja hari Jumat."),
                        Word("w157_4", "操作", "cāozuò", "Mengoperasikan", "Kerja", "这套办公软件界面简洁，操作非常方便。", "Zhè tào bàngōng ruǎnjiàn jièmiàn jiǎnjié, cāozuò fēicháng fāngbiàn.", "Perangkat lunak perkantoran ini antarmukanya ringkas dan sangat mudah dioperasikan.")
                    ),
                    exercises = bab157Stage1Part1Exercises,
                    exercisesPart1 = bab157Stage1Part1Exercises,
                    exercisesPart2 = bab157Stage1Part2Exercises
                ),
                Lesson(
                    id = "u157_l2",
                    title = "Konferensi, Menganggap, Menyatukan & Foto Bersama",
                    subtitle = "Kosakata 大会, 当作, 合, dan 合影",
                    grammarNote = "Pertemuan & kebersamaan tim: 大会 (dàhuì - konferensi/rapat umum), 当作 (dàngzuò - menganggap sebagai), 合 (hé - menyatu/menutup), 合影 (héyǐng - foto bersama).",
                    newWords = listOf(
                        Word("w157_5", "大会", "dàhuì", "Konferensi / rapat umum", "Benda", "年度员工大会将于下周三在总部举行。", "Niándù yuángōng dàhuì jiāng yú xià zhōu sān zài zǒngbù jǔxíng.", "Rapat umum karyawan tahunan akan diselenggarakan Rabu pekan depan di kantor pusat."),
                        Word("w157_6", "当作", "dàngzuò", "Menganggap sebagai", "Kerja", "她一直把每一次挑战当作成长的机会。", "Tā yìzhí bǎ měi yí cì tiǎozhàn dàngzuò chéngzhǎng de jīhuì.", "Ia selalu menganggap setiap tantangan sebagai kesempatan untuk bertumbuh."),
                        Word("w157_7", "合", "hé", "Menyatu / menutup", "Kerja", "会议结束后，她轻轻合上了笔记本。", "Huìyì jiéshù hòu, tā qīngqīng hé shàng le bǐjìběn.", "Setelah rapat selesai, ia menutup buku catatannya dengan perlahan."),
                        Word("w157_8", "合影", "héyǐng", "Foto bersama", "Kerja / Benda", "颁奖典礼结束后，全体成员在舞台上合影留念。", "Bānjiǎng diǎnlǐ jiéshù hòu, quántǐ chéngyuán zài wǔtái shàng héyǐng liúniàn.", "Usai upacara penghargaan, seluruh anggota berfoto bersama di atas panggung sebagai kenang-kenangan.")
                    ),
                    exercises = bab157Stage2Part1Exercises,
                    exercisesPart1 = bab157Stage2Part1Exercises,
                    exercisesPart2 = bab157Stage2Part2Exercises
                ),
                Lesson(
                    id = "u157_l3",
                    title = "Kerja Sama, Berkumpul, Menggabungkan & Memandang",
                    subtitle = "Kosakata 合作, 集合, 结合, dan 看作",
                    grammarNote = "Sinergi profesional: 合作 (hézuò - bekerja sama), 集合 (jíhé - berkumpul), 结合 (jiéhé - menggabungkan), 看作 (kànzuò - memandang sebagai).",
                    newWords = listOf(
                        Word("w157_9", "合作", "hézuò", "Bekerja sama", "Kerja", "两家企业决定长期合作，共同开发新市场。", "Liǎng jiā qǐyè juédìng chángqī hézuò, gòngtóng kāifā xīn shìchǎng.", "Kedua perusahaan memutuskan bekerja sama jangka panjang untuk bersama membuka pasar baru."),
                        Word("w157_10", "集合", "jíhé", "Berkumpul", "Kerja", "明天早上八点请全体队员在公司大门集合。", "Míngtiān zǎoshang bā diǎn qǐng quántǐ duìyuán zài gōngsī dàmén jíhé.", "Besok pagi pukul delapan harap seluruh anggota tim berkumpul di gerbang perusahaan."),
                        Word("w157_11", "结合", "jiéhé", "Menggabungkan", "Kerja", "这份方案巧妙结合了传统工艺与现代设计。", "Zhè fèn fāng'àn qiǎomiào jiéhé le chuántǒng gōngyì yǔ xiàndài shèjì.", "Rancangan ini secara cerdik menggabungkan kerajinan tradisional dan desain modern."),
                        Word("w157_12", "看作", "kànzuò", "Memandang sebagai", "Kerja", "我们把客户的宝贵反馈看作改进产品的动力。", "Wǒmen bǎ kèhù de bǎoguì fǎnkuì kànzuò gǎijìn chǎnpǐn de dònglì.", "Kami memandang masukan berharga pelanggan sebagai dorongan untuk menyempurnakan produk.")
                    ),
                    exercises = bab157Stage3Part1Exercises,
                    exercisesPart1 = bab157Stage3Part1Exercises,
                    exercisesPart2 = bab157Stage3Part2Exercises
                ),
                Lesson(
                    id = "u157_l4",
                    title = "Koordinasi, Praktik Lapangan, Magang & Lembaga",
                    subtitle = "Kosakata 配合, 实践, 实习, dan 所",
                    grammarNote = "Pelaksanaan di tempat kerja: 配合 (pèihé - berkoordinasi), 实践 (shíjiàn - praktik), 实习 (shíxí - magang), 所 (suǒ - satuan lembaga/kantor).",
                    newWords = listOf(
                        Word("w157_13", "配合", "pèihé", "Berkoordinasi", "Kerja", "在大家的密切配合下，活动取得了圆满成功。", "Zài dàjiā de mìqiè pèihé xià, huódòng qǔdé le yuánmǎn chénggōng.", "Berkat koordinasi erat semua pihak, acara ini meraih kesuksesan penuh."),
                        Word("w157_14", "实践", "shíjiàn", "Mempraktikkan / praktik", "Kerja", "纸上谈兵不如亲身实践来得深刻。", "Zhǐshàngtánbīng bùrú qīnshēn shíjiàn lái de shēnkè.", "Hanya berteori di atas kertas tidak sebanding dengan praktik langsung yang mendalam."),
                        Word("w157_15", "实习", "shíxí", "Magang", "Kerja", "暑假期间她在一家知名互联网公司实习。", "Shǔjià qījiān tā zài yì jiā zhīmíng hùliánwǎng gōngsī shíxí.", "Selama liburan musim panas ia magang di sebuah perusahaan internet ternama."),
                        Word("w157_16", "所", "suǒ", "Satuan lembaga / kantor", "Benda", "这所研究机构每年培养大量优秀科研人才。", "Zhè suǒ yánjiū jīgòu měinián péiyǎng dàliàng yōuxiù kēyán réncái.", "Lembaga penelitian ini setiap tahun membina banyak talenta riset unggul.")
                    ),
                    exercises = bab157Stage4Part1Exercises,
                    exercisesPart1 = bab157Stage4Part1Exercises,
                    exercisesPart2 = bab157Stage4Part2Exercises
                ),
                Lesson(
                    id = "u157_l5",
                    title = "Tim, Sintesis, Kombinasi & Pengambilan Keputusan",
                    subtitle = "Kosakata 团队, 综合, 组合, dan 作出",
                    grammarNote = "Sintesis kolaborasi HSK 5: 团队 (tuánduì - tim), 综合 (zōnghé - menyintesis/komprehensif), 组合 (zǔhé - kombinasi), 作出 (zuòchū - membuat keputusan).",
                    newWords = listOf(
                        Word("w157_17", "团队", "tuánduì", "Tim", "Benda", "一个优秀的团队离不开彼此的信任与沟通。", "Yígè yōuxiù de tuánduì líbukāi bǐcǐ de xìnrèn yǔ gōutōng.", "Sebuah tim yang unggul tidak terlepas dari rasa saling percaya dan komunikasi."),
                        Word("w157_18", "综合", "zōnghé", "Menyintesis / komprehensif", "Kerja", "评委综合考虑了各项指标才公布最终结果。", "Píngwěi zōnghé kǎolǜ le gè xiàng zhǐbiāo cái gōngbù zuìzhōng jiéguǒ.", "Dewan juri mempertimbangkan seluruh indikator secara komprehensif sebelum mengumumkan hasil akhir."),
                        Word("w157_19", "组合", "zǔhé", "Kombinasi / menggabungkan", "Kerja / Benda", "这种色彩与材质的组合显得既典雅又时尚。", "Zhè zhǒng sècǎi yǔ cáizhì de zǔhé xiǎnde jì diǎnyǎ yòu shíshàng.", "Kombinasi warna dan bahan semacam ini tampak anggun sekaligus modern."),
                        Word("w157_20", "作出", "zuòchū", "Membuat keputusan", "Kerja", "经过充分讨论后，委员会作出了重要决定。", "Jīngguò chōngfèn tǎolùn hòu, wěiyuánhuì zuòchū le zhòngyào juédìng.", "Setelah diskusi yang memadai, komite mengambil keputusan penting.")
                    ),
                    exercises = bab157Stage5Part1Exercises,
                    exercisesPart1 = bab157Stage5Part1Exercises,
                    exercisesPart2 = bab157Stage5Part2Exercises
                )
            )
        ),
        // BAB 158: Manajemen, Kepemimpinan & Pengambilan Keputusan (组织管理、领导决策与任务分工)
        UnitCourse(
            id = "unit_158",
            unitNumber = 158,
            title = "Manajemen, Kepemimpinan & Pengambilan Keputusan",
            subtitle = "Pemimpin, koordinasi, instruksi, pengawasan, pembagian tugas, dan organisasi HSK 5",
            bannerTitle = "Manajemen & Kepemimpinan",
            emoji = "🧭",
            level = "Level 158 (HSK 5)",
            story = stories.getOrElse(157) { stories.first() },
            nodes = listOf(
                PathNode("u158_n1", "Instalasi, Bakat & Kesiapan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u158_l1"),
                PathNode("u158_n2", "Klasifikasi & Berbagi Ilmu", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u158_l2"),
                PathNode("u158_n3", "Kepemimpinan & Arahan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u158_l3"),
                PathNode("u158_n4", "Kerahasiaan, Susunan & Properti", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u158_l4"),
                PathNode("u158_n5", "Karyawan, Bimbingan & Organisasi", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u158_l5"),
                PathNode("u158_n6", "Kuis Cerita Bab 158", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u158_l1"),
                PathNode("u158_n7", "Review & Checkpoint Bab 158", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u158_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u158_l1",
                    title = "Instalasi, Perpisahan, Bakat & Kesiapan Penuh",
                    subtitle = "Kosakata 安装, 别, 才, dan 充分",
                    grammarNote = "Persiapan manajemen: 安装 (ānzhuāng - memasang/instalasi), 别 (bié - berpisah), 才 (cái - bakat/talenta), 充分 (chōngfèn - memadai/penuh).",
                    newWords = listOf(
                        Word("w158_1", "安装", "ānzhuāng", "Memasang / instalasi", "Kerja", "技术人员已经为会议室安装了新的投影仪。", "Jìshù rényuán yǐjīng wèi huìyìshì ānzhuāng le xīn de tóuyǐngyí.", "Tim teknis sudah memasang proyektor baru untuk ruang rapat."),
                        Word("w158_2", "别", "bié", "Berpisah", "Kerja", "临别之际，大家互道珍重并约定再聚。", "Lín bié zhī jì, dàjiā hù dào zhēnzhòng bìng yuēdìng zàijù.", "Menjelang saat berpisah, semua saling mendoakan kesehatan dan berjanji bertemu lagi."),
                        Word("w158_3", "才", "cái", "Bakat / talenta", "Benda", "企业发展最关键的资源是优秀的人才。", "Qǐyè fāzhǎn zuì guānjiàn de zīyuán shì yōuxiù de rén cái.", "Sumber daya paling kunci bagi perkembangan perusahaan adalah talenta unggul."),
                        Word("w158_4", "充分", "chōngfèn", "Memadai / penuh", "Sifat", "在作出决策之前，请充分听取团队意见。", "Zài zuòchū juécè zhīqián, qǐng chōngfèn tīngqǔ tuánduì yìjiàn.", "Sebelum mengambil keputusan, harap dengarkan pendapat tim secara penuh.")
                    ),
                    exercises = bab158Stage1Part1Exercises,
                    exercisesPart1 = bab158Stage1Part1Exercises,
                    exercisesPart2 = bab158Stage1Part2Exercises
                ),
                Lesson(
                    id = "u158_l2",
                    title = "Sutradara, Klasifikasi, Perpisahan & Berbagi",
                    subtitle = "Kosakata 导演, 分类, 分手, dan 分享",
                    grammarNote = "Pengarahan & berbagi: 导演 (dǎoyǎn - sutradara/mengarahkan), 分类 (fēnlèi - mengelompokkan), 分手 (fēnshǒu - berpisah), 分享 (fēnxiǎng - berbagi).",
                    newWords = listOf(
                        Word("w158_5", "导演", "dǎoyǎn", "Sutradara / mengarahkan", "Kerja / Benda", "这位年轻导演的纪录片荣获了国际大奖。", "Zhè wèi niánqīng dǎoyǎn de jìlùpiàn rónghuò le guójì dàjiǎng.", "Film dokumenter sutradara muda ini meraih penghargaan besar internasional."),
                        Word("w158_6", "分类", "fēnlèi", "Mengelompokkan", "Kerja", "请把办公室的文件按日期分类整理好。", "Qǐng bǎ bàngōngshì de wénjiàn àn rìqī fēnlèi zhěnglǐ hǎo.", "Harap kelompokkan dan rapikan berkas kantor berdasarkan tanggal."),
                        Word("w158_7", "分手", "fēnshǒu", "Berpisah / putus", "Kerja", "会议结束后大家在车站门口挥手分手告别。", "Huìyì jiéshù hòu dàjiā zài chēzhàn ménkǒu huīshǒu fēnshǒu gàobié.", "Setelah rapat usai, semua melambaikan tangan berpisah di depan pintu stasiun."),
                        Word("w158_8", "分享", "fēnxiǎng", "Berbagi", "Kerja", "她乐于与团队成员分享自己的项目经验。", "Tā lèyú yǔ tuánduì chéngyuán fēnxiǎng zìjǐ de xiàngmù jīngyàn.", "Ia senang berbagi pengalaman proyeknya dengan anggota tim.")
                    ),
                    exercises = bab158Stage2Part1Exercises,
                    exercisesPart1 = bab158Stage2Part1Exercises,
                    exercisesPart2 = bab158Stage2Part2Exercises
                ),
                Lesson(
                    id = "u158_l3",
                    title = "Pemilik Usaha, Dasi, Kepemimpinan & Perintah",
                    subtitle = "Kosakata 老板, 领带, 领导, dan 令",
                    grammarNote = "Kepemimpinan & etika kerja: 老板 (lǎobǎn - bos), 领带 (lǐngdài - dasi), 领导 (lǐngdǎo - memimpin/pemimpin), 令 (lìng - memerintah/membuat).",
                    newWords = listOf(
                        Word("w158_9", "老板", "lǎobǎn", "Bos / pemilik usaha", "Benda", "这家书店的老板热情好客，深受读者喜爱。", "Zhè jiā shūdiàn de lǎobǎn rèqíng hàokè, shēnshòu dúzhě xǐ'ài.", "Pemilik toko buku ini sangat ramah dan disukai para pembaca."),
                        Word("w158_10", "领带", "lǐngdài", "Dasi", "Benda", "参加正式商务谈判时，他挑选了一条深蓝领带。", "Cānjiā zhèngshì shāngwù tánpàn shí, tā tiāoxuǎn le yì tiáo shēnlán lǐngdài.", "Saat menghadiri negosiasi bisnis resmi, ia memilih sehelai dasi biru tua."),
                        Word("w158_11", "领导", "lǐngdǎo", "Memimpin / pemimpin", "Kerja / Benda", "在她的卓越领导下，这支团队屡创佳绩。", "Zài tā de zhuóyuè lǐngdǎo xià, zhè zhī tuánduì lǚchuàng jiājì.", "Di bawah kepemimpinannya yang cemerlang, tim ini berulang kali mencetak prestasi gemilang."),
                        Word("w158_12", "令", "lìng", "Memerintah / perintah", "Kerja / Benda", "这项创新成果令所有与会专家感到振奋。", "Zhè xiàng chuàngxīn chéngguǒ lìng suǒyǒu yǔhuì zhuānjiā gǎndào zhènfèn.", "Hasil inovasi ini membuat semua ahli peserta rapat merasa bersemangat.")
                    ),
                    exercises = bab158Stage3Part1Exercises,
                    exercisesPart1 = bab158Stage3Part1Exercises,
                    exercisesPart2 = bab158Stage3Part2Exercises
                ),
                Lesson(
                    id = "u158_l4",
                    title = "Rahasia, Penyusunan, Kadar Air & Properti",
                    subtitle = "Kosakata 秘密, 排列, 水分, dan 物业",
                    grammarNote = "Tata kelola & ketelitian: 秘密 (mìmì - rahasia), 排列 (páiliè - menyusun), 水分 (shuǐfèn - kadar air/unsur berlebihan), 物业 (wùyè - manajemen properti).",
                    newWords = listOf(
                        Word("w158_13", "秘密", "mìmì", "Rahasia", "Benda / Sifat", "保护商业秘密是每位员工应尽的职业责任。", "Bǎohù shāngyè mìmì shì měi wèi yuángōng yīngjìn de zhíyè zérèn.", "Menjaga rahasia bisnis adalah tanggung jawab profesional setiap karyawan."),
                        Word("w158_14", "排列", "páiliè", "Menyusun / mengatur", "Kerja", "请把参会人员名单按照字母顺序排列整齐。", "Qǐng bǎ cānhuì rényuán míngdān ànzhào zìmǔ shùnxù páiliè zhěngqí.", "Harap susun daftar peserta rapat dengan rapi sesuai urutan abjad."),
                        Word("w158_15", "水分", "shuǐfèn", "Kadar air / kelembapan", "Benda", "这份数据报告真实可靠，没有任何虚假水分。", "Zhè fèn shùjù bàogào zhēnshí kěkào, méiyǒu rènhé xūjiǎ shuǐfèn.", "Laporan data ini jujur dan andal, tanpa sedikit pun unsur yang dibesar-besarkan."),
                        Word("w158_16", "物业", "wùyè", "Manajemen properti", "Benda", "写字楼的物业管理团队服务非常周到及时。", "Xiězìlóu de wùyè guǎnlǐ tuánduì fúwù fēicháng zhōudào jíshí.", "Tim manajemen properti gedung perkantoran ini layanannya sangat teliti dan sigap.")
                    ),
                    exercises = bab158Stage4Part1Exercises,
                    exercisesPart1 = bab158Stage4Part1Exercises,
                    exercisesPart2 = bab158Stage4Part2Exercises
                ),
                Lesson(
                    id = "u158_l5",
                    title = "Karyawan, Bimbingan, Kepala Bagian & Organisasi",
                    subtitle = "Kosakata 员工, 指导, 主任, dan 组织",
                    grammarNote = "Sintesis manajemen HSK 5: 员工 (yuángōng - karyawan), 指导 (zhǐdǎo - membimbing), 主任 (zhǔrèn - kepala bagian/direktur), 组织 (zǔzhī - organisasi/mengorganisasi).",
                    newWords = listOf(
                        Word("w158_17", "员工", "yuángōng", "Karyawan / staf", "Benda", "公司非常重视员工的身心健康与职业成长。", "Gōngsī fēicháng zhòngshì yuángōng de shēnxīn jiànkāng yǔ zhíyè chéngzhǎng.", "Perusahaan sangat memperhatikan kesehatan jasmani rohani serta pertumbuhan karier karyawan."),
                        Word("w158_18", "指导", "zhǐdǎo", "Membimbing / mengarahkan", "Kerja", "在导师的耐心指导下，他顺利完成了论文。", "Zài dǎoshī de nàixīn zhǐdǎo xià, tā shùnlì wánchéng le lùnwén.", "Di bawah bimbingan sabar dosen pembimbingnya, ia menyelesaikan skripsinya dengan lancar."),
                        Word("w158_19", "主任", "zhǔrèn", "Kepala bagian / direktur", "Benda", "王主任正在办公室审阅下季度的工作方案。", "Wáng zhǔrèn zhèngzài bàngōngshì shěnyuè xià jìdù de gōngzuò fāng'àn.", "Kepala Bagian Wang sedang meninjau rancangan kerja triwulan depan di ruang kerjanya."),
                        Word("w158_20", "组织", "zǔzhī", "Mengorganisasi / organisasi", "Kerja / Benda", "学生会精心组织了一场跨文化交流论坛。", "Xuéshenghuì jīngxīn zǔzhī le yì chǎng kuà wénhuà jiāoliú lùntán.", "Dewan mahasiswa mengorganisasi dengan cermat sebuah forum pertukaran lintas budaya.")
                    ),
                    exercises = bab158Stage5Part1Exercises,
                    exercisesPart1 = bab158Stage5Part1Exercises,
                    exercisesPart2 = bab158Stage5Part2Exercises
                )
            )
        ),
        // BAB 159: Perusahaan, Industri, Produksi & Kualitas (企业运营、工业制造与品质把控)
        UnitCourse(
            id = "unit_159",
            unitNumber = 159,
            title = "Perusahaan, Industri, Produksi & Kualitas",
            subtitle = "Korporasi, jalur produksi, peralatan, pengendalian mutu, standar sistem, dan manufaktur HSK 5",
            bannerTitle = "Industri & Kualitas",
            emoji = "🏭",
            level = "Level 159 (HSK 5)",
            story = stories.getOrElse(158) { stories.first() },
            nodes = listOf(
                PathNode("u159_n1", "Output, Produk & Sektor Usaha", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u159_l1"),
                PathNode("u159_n2", "Industri & Pengendalian", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u159_l2"),
                PathNode("u159_n3", "Mutu, Perusahaan & Produksi", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u159_l3"),
                PathNode("u159_n4", "Masa Depan, Batasan & Mutu", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u159_l4"),
                PathNode("u159_n5", "Sistem, Aturan & Manufaktur", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u159_l5"),
                PathNode("u159_n6", "Kuis Cerita Bab 159", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u159_l1"),
                PathNode("u159_n7", "Review & Checkpoint Bab 159", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u159_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u159_l1",
                    title = "Menghasilkan, Hasil Produksi, Produk & Industri",
                    subtitle = "Kosakata 产, 产量, 产品, dan 产业",
                    grammarNote = "Fondasi produksi industri: 产 (chǎn - menghasilkan), 产量 (chǎnliàng - hasil produksi/output), 产品 (chǎnpǐn - produk), 产业 (chǎnyè - industri/sektor usaha).",
                    newWords = listOf(
                        Word("w159_1", "产", "chǎn", "Menghasilkan", "Kerja", "这个山区气候湿润，盛产优质绿茶。", "Zhè ge shānqū qìhòu shīrùn, shèng chǎn yōuzhì lǜchá.", "Wilayah pegunungan ini beriklim lembap dan melimpah menghasilkan teh hijau bermutu tinggi."),
                        Word("w159_2", "产量", "chǎnliàng", "Hasil produksi / output", "Benda", "引进新设备后，工厂的日产量翻了一倍。", "Yǐnjìn xīn shèbèi hòu, gōngchǎng de rì chǎnliàng fān le yí bèi.", "Setelah mendatangkan mesin baru, output harian pabrik meningkat dua kali lipat."),
                        Word("w159_3", "产品", "chǎnpǐn", "Produk", "Benda", "这款智能家居产品一上市就深受好评。", "Zhè kuǎn zhìnéng jiājū chǎnpǐn yì shàngshì jiù shēnshòu hǎopíng.", "Produk rumah pintar ini begitu diluncurkan langsung mendapat banyak pujian."),
                        Word("w159_4", "产业", "chǎnyè", "Industri / sektor usaha", "Benda", "文化创意产业正成为推动城市发展的新引擎。", "Wénhuà chuàngyì chǎnyè zhèng chéngwéi tuīdòng chéngshì fāzhǎn de xīn yǐnqíng.", "Industri kreatif budaya kini menjadi motor baru pendorong kemajuan kota.")
                    ),
                    exercises = bab159Stage1Part1Exercises,
                    exercisesPart1 = bab159Stage1Part1Exercises,
                    exercisesPart2 = bab159Stage1Part2Exercises
                ),
                Lesson(
                    id = "u159_l2",
                    title = "Sebutan, Kolam, Industri Manufaktur & Kendali",
                    subtitle = "Kosakata 称为, 池, 工业, dan 控制",
                    grammarNote = "Operasional pabrik & kendali: 称为 (chēngwéi - disebut sebagai), 池 (chí - kolam), 工业 (gōngyè - industri manufaktur), 控制 (kòngzhì - mengendalikan).",
                    newWords = listOf(
                        Word("w159_5", "称为", "chēngwéi", "Disebut sebagai", "Kerja", "这座历史悠久的城市被人们称为丝绸之乡。", "Zhè zuò lìshǐ yōujiǔ de chéngshì bèi rénmen chēngwéi sīchóu zhī xiāng.", "Kota bersejarah panjang ini dikenal orang sebagai negeri sutra."),
                        Word("w159_6", "池", "chí", "Kolam", "Benda", "工厂旁边建了一座环保水净化池。", "Gōngchǎng pángbiān jiàn le yí zuò huánbǎo shuǐ jìnghuà chí.", "Di samping pabrik dibangun sebuah kolam penjernihan air ramah lingkungan."),
                        Word("w159_7", "工业", "gōngyè", "Industri manufaktur", "Benda", "现代智能工业极大提高了生产效率与安全性。", "Xiàndài zhìnéng gōngyè jídà tígāo le shēngchǎn xiàolǜ yǔ ānquán xìng.", "Industri cerdas modern sangat meningkatkan efisiensi produksi serta keamanan."),
                        Word("w159_8", "控制", "kòngzhì", "Mengendalikan / kontrol", "Kerja", "企业必须严格控制生产成本才能保持竞争优势。", "Qǐyè bìxū yángé kòngzhì shēngchǎn chéngběn cáinéng bǎochí jìngzhēng yōushì.", "Perusahaan wajib mengendalikan biaya produksi secara ketat agar menjaga keunggulan bersaing.")
                    ),
                    exercises = bab159Stage2Part1Exercises,
                    exercisesPart1 = bab159Stage2Part1Exercises,
                    exercisesPart2 = bab159Stage2Part2Exercises
                ),
                Lesson(
                    id = "u159_l3",
                    title = "Kualitas, Korporasi, Peralatan & Produksi",
                    subtitle = "Kosakata 品质, 企业, 设备, dan 生产",
                    grammarNote = "Jantung perusahaan & mutu: 品质 (pǐnzhì - kualitas), 企业 (qǐyè - perusahaan), 设备 (shèbèi - peralatan), 生产 (shēngchǎn - memproduksi).",
                    newWords = listOf(
                        Word("w159_9", "品质", "pǐnzhì", "Kualitas / mutu", "Benda", "卓越的产品品质是赢得顾客信任的根本。", "Zhuóyuè de chǎnpǐn pǐnzhì shì yíngdé gùkè xìnrèn de gēnběn.", "Kualitas produk yang unggul adalah fondasi untuk meraih kepercayaan pelanggan."),
                        Word("w159_10", "企业", "qǐyè", "Perusahaan / korporasi", "Benda", "这家绿色制造企业积极履行社会环保责任。", "Zhè jiā lǜsè zhìzào qǐyè jījí lǚxíng shèhuì huánbǎo zérèn.", "Perusahaan manufaktur hijau ini aktif menjalankan tanggung jawab lingkungan sosial."),
                        Word("w159_11", "设备", "shèbèi", "Peralatan / perangkat", "Benda", "车间里的自动化设备每周都进行定期维护。", "Chējiān lǐ de zìdònghuà shèbèi měi zhōu dōu jìnxíng dìngqī wéihù.", "Peralatan otomatis di bengkel produksi dirawat secara berkala setiap pekan."),
                        Word("w159_12", "生产", "shēngchǎn", "Memproduksi", "Kerja", "这条绿色生产线极大减少了能源消耗。", "Zhè tiáo lǜsè shēngchǎn xiàn jídà jiǎnshǎo le néngyuán xiāohào.", "Jalur produksi hijau ini sangat mengurangi konsumsi energi.")
                    ),
                    exercises = bab159Stage3Part1Exercises,
                    exercisesPart1 = bab159Stage3Part1Exercises,
                    exercisesPart2 = bab159Stage3Part2Exercises
                ),
                Lesson(
                    id = "u159_l4",
                    title = "Masa Depan, Batasan, Bermutu Tinggi & Membangun",
                    subtitle = "Kosakata 未来, 限制, 优质, dan 造",
                    grammarNote = "Visi & standar kualitas: 未来 (wèilái - masa depan), 限制 (xiànzhì - membatasi/batasan), 优质 (yōuzhì - bermutu tinggi), 造 (zào - membuat/membangun).",
                    newWords = listOf(
                        Word("w159_13", "未来", "wèilái", "Masa depan", "Benda / Sifat", "大家对这项新技术的未来前景充满信心。", "Dàjiā duì zhè xiàng xīn jìshù de wèilái qiánjǐng chōngmǎn xìnxīn.", "Semua orang penuh keyakinan terhadap prospek masa depan teknologi baru ini."),
                        Word("w159_14", "限制", "xiànzhì", "Membatasi / batasan", "Kerja / Benda", "在线学习打破了时间和空间的限制。", "Zàixiàn xuéxí dǎpò le shíjiān hé kōngjiān de xiànzhì.", "Belajar daring mendobrak batasan waktu dan ruang."),
                        Word("w159_15", "优质", "yōuzhì", "Bermutu tinggi", "Sifat", "这家品牌坚持选用优质原料生产每一件商品。", "Zhè jiā pǐnpái jiānchí xuǎnyòng yōuzhì yuánliào shēngchǎn měi yí jiàn shāngpǐn.", "Merek ini teguh memilih bahan baku bermutu tinggi untuk memproduksi setiap barang."),
                        Word("w159_16", "造", "zào", "Membuat / membangun", "Kerja", "工程师们在河上造了一座现代化大桥。", "Gōngchéngshī men zài hé shàng zào le yí zuò xiàndàihuà dàqiáo.", "Para insinyur membangun sebuah jembatan besar modern di atas sungai.")
                    ),
                    exercises = bab159Stage4Part1Exercises,
                    exercisesPart1 = bab159Stage4Part1Exercises,
                    exercisesPart2 = bab159Stage4Part2Exercises
                ),
                Lesson(
                    id = "u159_l5",
                    title = "Merumuskan, Sistem, Manufaktur & Pembuatan",
                    subtitle = "Kosakata 制订, 制度, 制造, dan 制作",
                    grammarNote = "Sintesis tata kelola industri: 制订 (zhìdìng - merumuskan), 制度 (zhìdù - sistem/aturan), 制造 (zhìzào - manufaktur), 制作 (zhìzuò - membuat/memproduksi).",
                    newWords = listOf(
                        Word("w159_17", "制订", "zhìdìng", "Merumuskan / menyusun", "Kerja", "团队针对新项目制订了详细的质量检验计划。", "Tuánduì zhēnduì xīn xiàngmù zhìdìng le xiángxì de zhìliàng jiǎnyàn jìhuà.", "Tim merumuskan rencana pemeriksaan mutu terperinci untuk proyek baru."),
                        Word("w159_18", "制度", "zhìdù", "Sistem / aturan", "Benda", "完善的管理制度能保障企业高效稳健运行。", "Wánshàn de guǎnlǐ zhìdù néng bǎozhàng qǐyè gāoxiào wěnjiàn yùnxíng.", "Sistem manajemen yang matang mampu menjamin operasional perusahaan efisien dan stabil."),
                        Word("w159_19", "制造", "zhìzào", "Memproduksi / manufaktur", "Kerja", "这家高端制造企业自主研发了精密芯片。", "Zhè jiā gāoduān zhìzào qǐyè zìzhǔ yánfā le jīngmì xīnpiàn.", "Perusahaan manufaktur berteknologi tinggi ini mengembangkan cip presisi secara mandiri."),
                        Word("w159_20", "制作", "zhìzuò", "Membuat / memproduksi", "Kerja", "这件精巧的手工陶器需要耗时三天制作。", "Zhè jiàn jīngqiǎo de shǒugōng táoqì xūyào hàoshí sān tiān zhìzuò.", "Keramik buatan tangan yang halus ini membutuhkan waktu tiga hari untuk dibuat.")
                    ),
                    exercises = bab159Stage5Part1Exercises,
                    exercisesPart1 = bab159Stage5Part1Exercises,
                    exercisesPart2 = bab159Stage5Part2Exercises
                )
            )
        ),
        // BAB 160: Perdagangan, Pemasaran, Merek & Promosi (商业贸易、市场营销与品牌推广)
        UnitCourse(
            id = "unit_160",
            unitNumber = 160,
            title = "Perdagangan, Pemasaran, Merek & Promosi",
            subtitle = "Pasar, niaga elektronik, merek dagang, layanan pelanggan, promosi, dan perdagangan HSK 5",
            bannerTitle = "Pemasaran & Merek",
            emoji = "🛍️",
            level = "Level 160 (HSK 5)",
            story = stories.getOrElse(159) { stories.first() },
            nodes = listOf(
                PathNode("u160_n1", "Penjualan, Promosi & E-Dagang", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u160_l1"),
                PathNode("u160_n2", "Impor, Klien & Merek Terkenal", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u160_l2"),
                PathNode("u160_n3", "Merek, Pedagang & Bisnis", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u160_l3"),
                PathNode("u160_n4", "Rekomendasi & Volume Jual", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u160_l4"),
                PathNode("u160_n5", "Pasar Malam & Operasional", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u160_l5"),
                PathNode("u160_n6", "Kuis Cerita Bab 160", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u160_l1"),
                PathNode("u160_n7", "Review & Checkpoint Bab 160", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u160_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u160_l1",
                    title = "Menjual, Mendorong, Promosi & Niaga Elektronik",
                    subtitle = "Kosakata 出售, 促进, 促销, dan 电商",
                    grammarNote = "Strategi pemasaran modern: 出售 (chūshòu - menjual), 促进 (cùjìn - mendorong/memajukan), 促销 (cùxiāo - promosi penjualan), 电商 (diànshāng - e-dagang).",
                    newWords = listOf(
                        Word("w160_1", "出售", "chūshòu", "Menjual", "Kerja", "这家专卖店主要出售手工制作的环保皮革包。", "Zhè jiā zhuānmàidiàn zhǔyào chūshòu shǒugōng zhìzuò de huánbǎo pígé bāo.", "Toko khusus ini terutama menjual tas kulit ramah lingkungan buatan tangan."),
                        Word("w160_2", "促进", "cùjìn", "Mendorong / memajukan", "Kerja", "国际贸易博览会有效促进了两国经济交流。", "Guójì màoyì bólǎnhuì yǒuxiào cùjìn le liǎng guó jīngjì jiāoliú.", "Pameran dagang internasional secara efektif mendorong pertukaran ekonomi kedua negara."),
                        Word("w160_3", "促销", "cùxiāo", "Promosi penjualan", "Kerja", "商场在节假日推出了力度很大的促销活动。", "Shāngchǎng zài jiéjiàrì tuīchū le lìdù hěn dà de cùxiāo huódòng.", "Pusat perbelanjaan meluncurkan kampanye promosi penjualan besar-besaran saat hari libur."),
                        Word("w160_4", "电商", "diànshāng", "E-dagang / niaga daring", "Benda", "跨境电商平台让地方特产顺利走向世界。", "Kuàjìng diànshāng píngtái ràng dìfāng tèchǎn shùnlì zǒuxiàng shìjiè.", "Platform e-dagang lintas negara memudahkan produk khas daerah menembus pasar dunia.")
                    ),
                    exercises = bab160Stage1Part1Exercises,
                    exercisesPart1 = bab160Stage1Part1Exercises,
                    exercisesPart2 = bab160Stage1Part2Exercises
                ),
                Lesson(
                    id = "u160_l2",
                    title = "Impor, Layanan Pelanggan, Klien & Merek Terkenal",
                    subtitle = "Kosakata 进口, 客服, 客户, dan 名牌",
                    grammarNote = "Hubungan pelanggan & merek: 进口 (jìnkǒu - impor), 客服 (kèfú - layanan pelanggan), 客户 (kèhù - klien), 名牌 (míngpái - merek terkenal).",
                    newWords = listOf(
                        Word("w160_5", "进口", "jìnkǒu", "Mengimpor / impor", "Kerja", "超市的进口食品专区摆满了各国特色零食。", "Chāoshì de jìnkǒu shípǐn zhuānqū bǎimǎn le gè guó tèsè língshí.", "Area khusus makanan impor di supermarket penuh dengan camilan khas berbagai negara."),
                        Word("w160_6", "客服", "kèfú", "Layanan pelanggan", "Benda", "如果订单遇到问题，可以随时联系在线客服。", "Rúguǒ dìngdān yùdào wèntí, kěyǐ suíshí liánxì zàixiàn kèfú.", "Jika pesanan mengalami kendala, Anda dapat menghubungi layanan pelanggan daring kapan saja."),
                        Word("w160_7", "客户", "kèhù", "Klien / pelanggan", "Benda", "倾听客户需求是提升服务质量的第一步。", "Qīngtīng kèhù xūqiú shì tíshēng fúwù zhìliàng de dìyī bù.", "Mendengarkan kebutuhan klien adalah langkah pertama meningkatkan kualitas layanan."),
                        Word("w160_8", "名牌", "míngpái", "Merek terkenal", "Benda", "购物时应当注重实用性，不必盲目追求名牌。", "Gòuwù shí yīngdāng zhùzhòng shíyòng xìng, búbì mángmù zhuīqiú míngpái.", "Saat berbelanja hendaknya mengutamakan kegunaan, tidak perlu mengejar merek terkenal secara membabi buta.")
                    ),
                    exercises = bab160Stage2Part1Exercises,
                    exercisesPart1 = bab160Stage2Part1Exercises,
                    exercisesPart2 = bab160Stage2Part2Exercises
                ),
                Lesson(
                    id = "u160_l3",
                    title = "Merek, Melaju Maju, Pelaku Usaha & Perdagangan",
                    subtitle = "Kosakata 品牌, 前进, 商家, dan 商业",
                    grammarNote = "Ekosistem bisnis: 品牌 (pǐnpái - merek), 前进 (qiánjìn - maju ke depan), 商家 (shāngjiā - pedagang/pelaku usaha), 商业 (shāngyè - perdagangan/bisnis).",
                    newWords = listOf(
                        Word("w160_9", "品牌", "pǐnpái", "Merek", "Benda", "打造良好的品牌形象需要长期的诚信积累。", "Dǎzào liánghǎo de pǐnpái xíngxiàng xūyào chángqī de chéngxìn jīlěi.", "Membangun citra merek yang baik memerlukan akumulasi kejujuran jangka panjang."),
                        Word("w160_10", "前进", "qiánjìn", "Maju ke depan", "Kerja", "面对挑战，我们应当坚定信心继续向前前进。", "Miànduì tiǎozhàn, wǒmen yīngdāng jiāndìng xìnxīn jìxù xiàngqián qiánjìn.", "Menghadapi tantangan, kita hendaknya meneguhkan keyakinan dan terus maju ke depan."),
                        Word("w160_11", "商家", "shāngjiā", "Pedagang / pelaku usaha", "Benda", "诚信经营的商家才能赢得顾客的长期信赖。", "Chéngxìn jīngyíng de shāngjiā cáinéng yíngdé gùkè de chángqī xìnlài.", "Pelaku usaha yang berbisnis jujur barulah mampu meraih kepercayaan pelanggan jangka panjang."),
                        Word("w160_12", "商业", "shāngyè", "Perdagangan / bisnis", "Benda", "这座城市的商业中心交通便利，十分繁华。", "Zhè zuò chéngshì de shāngyè zhōngxīn jiāotōng biànlì, shífēn fánhuá.", "Pusat bisnis kota ini transportasinya mudah dan sangat ramai.")
                    ),
                    exercises = bab160Stage3Part1Exercises,
                    exercisesPart1 = bab160Stage3Part1Exercises,
                    exercisesPart2 = bab160Stage3Part2Exercises
                ),
                Lesson(
                    id = "u160_l4",
                    title = "Promosi, Rekomendasi, Volume Penjualan & Pemasaran",
                    subtitle = "Kosakata 推广, 推荐, 销量, dan 销售",
                    grammarNote = "Pertumbuhan penjualan: 推广 (tuīguǎng - memopulerkan/promosi), 推荐 (tuījiàn - merekomendasikan), 销量 (xiāoliàng - volume penjualan), 销售 (xiāoshòu - menjual/pemasaran).",
                    newWords = listOf(
                        Word("w160_13", "推广", "tuīguǎng", "Memopulerkan / promosi", "Kerja", "这项节能环保技术值得在全国推广。", "Zhè xiàng jiénéng huánbǎo jìshù zhídé zài quán guó tuīguǎng.", "Teknologi hemat energi ramah lingkungan ini layak disebarluaskan ke seluruh negeri."),
                        Word("w160_14", "推荐", "tuījiàn", "Merekomendasikan", "Kerja", "朋友向我推荐了一本非常实用的商务书籍。", "Péngyou xiàng wǒ tuījiàn le yì běn fēicháng shíyòng de shāngwù shūjí.", "Teman merekomendasikan sebuah buku bisnis yang sangat praktis kepada saya."),
                        Word("w160_15", "销量", "xiāoliàng", "Volume penjualan", "Benda", "凭借出色的口碑，这款手机销量稳居第一。", "Píngjiè chūsè de kǒubēi, zhè kuǎn shǒujī xiāoliàng wěnjū dìyī.", "Berkat reputasi yang luar biasa, volume penjualan ponsel ini kokoh di peringkat pertama."),
                        Word("w160_16", "销售", "xiāoshòu", "Pemasaran / menjual", "Kerja", "销售团队本季度提前完成了全年目标。", "Xiāoshòu tuánduì běn jìdù tíqián wánchéng le quánnián mùbiāo.", "Tim penjualan pada triwulan ini menuntaskan target setahun lebih awal.")
                    ),
                    exercises = bab160Stage4Part1Exercises,
                    exercisesPart1 = bab160Stage4Part1Exercises,
                    exercisesPart2 = bab160Stage4Part2Exercises
                ),
                Lesson(
                    id = "u160_l5",
                    title = "Pasar Malam, Mendatangkan, Operasional & Mempererat",
                    subtitle = "Kosakata 夜市, 引进, 营业, dan 增进",
                    grammarNote = "Sintesis perdagangan HSK 5: 夜市 (yèshì - pasar malam), 引进 (yǐnjìn - mendatangkan), 营业 (yíngyè - beroperasi/buka usaha), 增进 (zēngjìn - mempererat/meningkatkan).",
                    newWords = listOf(
                        Word("w160_17", "夜市", "yèshì", "Pasar malam", "Benda", "傍晚时分，这条特色夜市热闹非凡，美食飘香。", "Bàngwǎn shífēn, zhè tiáo tèsè yèshì rènao fēifán, měishí piāoxiāng.", "Menjelang petang, pasar malam khas ini luar biasa ramai dan harum oleh aneka kuliner."),
                        Word("w160_18", "引进", "yǐnjìn", "Mendatangkan / memperkenalkan", "Kerja", "企业积极引进先进技术以提升核心竞争力。", "Qǐyè jījí yǐnjìn xiānjìn jìshù yǐ tíshēng héxīn jìngzhēnglì.", "Perusahaan aktif mendatangkan teknologi mutakhir untuk meningkatkan daya saing inti."),
                        Word("w160_19", "营业", "yíngyè", "Beroperasi / buka usaha", "Kerja", "这家便利店每天二十四小时正常营业。", "Zhè jiā biànlìdiàn měitiān èrshísì xiǎoshí zhèngcháng yíngyè.", "Toko serba ada ini beroperasi normal dua puluh empat jam setiap hari."),
                        Word("w160_20", "增进", "zēngjìn", "Meningkatkan / mempererat", "Kerja", "经常交流互访能够增进合作伙伴之间的友谊。", "Jīngcháng jiāoliú hùfǎng nénggòu zēngjìn hézuòhuǒbàn zhījiān de yǒuyì.", "Sering berdialog dan saling berkunjung mampu mempererat persahabatan antarmitra kerja.")
                    ),
                    exercises = bab160Stage5Part1Exercises,
                    exercisesPart1 = bab160Stage5Part1Exercises,
                    exercisesPart2 = bab160Stage5Part2Exercises
                )
            )
        ),
        // BAB 161: Keuangan, Perbankan, Investasi & Anggaran (金融理财、收支预算与资金流转)
        UnitCourse(
            id = "unit_161",
            unitNumber = 161,
            title = "Keuangan, Perbankan, Investasi & Anggaran",
            subtitle = "Bank, rekening, deposito, pajak, laba, rugi, anggaran, kualifikasi, dan investasi HSK 5",
            bannerTitle = "Keuangan & Investasi",
            emoji = "💰",
            level = "Level 161 (HSK 5)",
            story = stories.getOrElse(160) { stories.first() },
            nodes = listOf(
                PathNode("u161_n1", "Kemudahan & Tabungan Bank", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u161_l1"),
                PathNode("u161_n2", "Denda, Penerimaan & Laba", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u161_l2"),
                PathNode("u161_n3", "Pajak, Kepentingan & Investasi", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u161_l3"),
                PathNode("u161_n4", "Perilaku, Reservasi & Proporsi", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u161_l4"),
                PathNode("u161_n5", "Rekening, Kualifikasi & Dana", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u161_l5"),
                PathNode("u161_n6", "Kuis Cerita Bab 161", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u161_l1"),
                PathNode("u161_n7", "Review & Checkpoint Bab 161", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u161_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u161_l1",
                    title = "Bagaimanapun, Kemudahan, Sayap & Deposito",
                    subtitle = "Kosakata 毕竟, 便利, 翅膀, dan 存款",
                    grammarNote = "Literasi finansial awal: 毕竟 (bìjìng - bagaimanapun juga), 便利 (biànlì - nyaman/memudahkan), 翅膀 (chìbǎng - sayap), 存款 (cúnkuǎn - deposito/tabungan).",
                    newWords = listOf(
                        Word("w161_1", "毕竟", "bìjìng", "Bagaimanapun juga", "Keterangan", "他毕竟是刚入职的新人，需要时间适应流程。", "Tā bìjìng shì gāng rùzhí de xīnrén, xūyào shíjiān shìyìng liúchéng.", "Bagaimanapun juga ia karyawan baru yang baru masuk, butuh waktu beradaptasi dengan alur kerja."),
                        Word("w161_2", "便利", "biànlì", "Nyaman / memudahkan", "Sifat / Kerja", "移动支付为日常消费带来了极大的便利。", "Yídòng zhīfù wèi rìcháng xiāofèi dàilái le jídà de biànlì.", "Pembayaran seluler membawa kemudahan sangat besar bagi transaksi harian."),
                        Word("w161_3", "翅膀", "chìbǎng", "Sayap", "Benda", "科技创新为现代经济发展插上了腾飞的翅膀。", "Kējì chuàngxīn wèi xiàndài jīngjì fāzhǎn chā shàng le téngfēi de chìbǎng.", "Inovasi teknologi memberi sayap bagi pertumbuhan ekonomi modern untuk melesat tinggi."),
                        Word("w161_4", "存款", "cúnkuǎn", "Deposito / tabungan", "Kerja / Benda", "养成每月定期存款的习惯能让财务更稳健。", "Yǎngchéng měi yuè dìngqī cúnkuǎn de xíguàn néng ràng cáiwù gèng wěnjiàn.", "Membiasakan menabung rutin tiap bulan membuat keuangan lebih stabil.")
                    ),
                    exercises = bab161Stage1Part1Exercises,
                    exercisesPart1 = bab161Stage1Part1Exercises,
                    exercisesPart2 = bab161Stage1Part2Exercises
                ),
                Lesson(
                    id = "u161_l2",
                    title = "Denda, Menerima, Kerugian & Laba",
                    subtitle = "Kosakata 罚款, 接收, 亏, dan 利润",
                    grammarNote = "Arus kas & profitabilitas: 罚款 (fákuǎn - denda), 接收 (jiēshōu - menerima), 亏 (kuī - rugi), 利润 (lìrùn - laba/keuntungan).",
                    newWords = listOf(
                        Word("w161_5", "罚款", "fákuǎn", "Denda / mendenda", "Kerja / Benda", "违反交通规则不仅危险，还会面临罚款。", "Wéifǎn jiāotōng guīzé bùjǐn wēixiǎn, hái huì miànlín fákuǎn.", "Melanggar aturan lalu lintas bukan hanya berbahaya, tetapi juga akan dikenai denda."),
                        Word("w161_6", "接收", "jiēshōu", "Menerima", "Kerja", "财务部已经顺利接收了客户汇来的货款。", "Cáiwù bù yǐjīng shùnlì jiēshōu le kèhù huì lái de huòkuǎn.", "Bagian keuangan sudah menerima pembayaran barang yang ditransfer klien dengan lancar."),
                        Word("w161_7", "亏", "kuī", "Rugi / merugi", "Kerja", "由于提前做好了风险评估，这次投资没有亏钱。", "Yóuyú tíqián zuòhǎo le fēngxiǎn pínggū, zhè cì tóuzī méiyǒu kuī qián.", "Karena telah melakukan penilaian risiko sejak awal, investasi kali ini tidak merugi."),
                        Word("w161_8", "利润", "lìrùn", "Laba / keuntungan", "Benda", "通过优化成本结构，公司今年利润增长了两成。", "Tōngguò yōuhuà chéngběn jiégòu, gōngsī jīnnián lìrùn zēngzhǎng le liǎng chéng.", "Melalui optimalisasi struktur biaya, laba perusahaan tahun ini tumbuh dua puluh persen.")
                    ),
                    exercises = bab161Stage2Part1Exercises,
                    exercisesPart1 = bab161Stage2Part1Exercises,
                    exercisesPart2 = bab161Stage2Part2Exercises
                ),
                Lesson(
                    id = "u161_l3",
                    title = "Kepentingan, Pajak, Menyetor & Investasi",
                    subtitle = "Kosakata 利益, 税, 投, dan 投入",
                    grammarNote = "Kewajiban fiskal & investasi: 利益 (lìyì - kepentingan/manfaat), 税 (shuì - pajak), 投 (tóu - melempar/menyetor), 投入 (tóurù - berinvestasi/mencurahkan).",
                    newWords = listOf(
                        Word("w161_9", "利益", "lìyì", "Kepentingan / manfaat", "Benda", "这项合作协议充分保障了双方的共同利益。", "Zhè xiàng hézuò xiéyì chōngfèn bǎozhàng le shuāngfāng de gòngtóng lìyì.", "Perjanjian kerja sama ini menjamin penuh kepentingan bersama kedua belah pihak."),
                        Word("w161_10", "税", "shuì", "Pajak", "Benda", "按时依法纳税是每家企业的基本义务。", "Ànshí yīfǎ nà shuì shì měi jiā qǐyè de jīběn yìwù.", "Membayar pajak tepat waktu sesuai hukum adalah kewajiban dasar setiap perusahaan."),
                        Word("w161_11", "投", "tóu", "Melempar / menyetor", "Kerja", "请把填好的意见表投进门口的建议箱。", "Qǐng bǎ tián hǎo de yìjiàn biǎo tóu jìn ménkǒu de jiànyìxiāng.", "Harap masukkan formulir saran yang sudah diisi ke kotak saran di pintu masuk."),
                        Word("w161_12", "投入", "tóurù", "Berinvestasi / mencurahkan", "Kerja / Benda", "政府每年投入大量资金支持基础科学研究。", "Zhèngfǔ měinián tóurù dàliàng zījīn zhīchí jīchǔ kēxué yánjiū.", "Pemerintah setiap tahun menginvestasikan banyak dana untuk mendukung riset sains dasar.")
                    ),
                    exercises = bab161Stage3Part1Exercises,
                    exercisesPart1 = bab161Stage3Part1Exercises,
                    exercisesPart2 = bab161Stage3Part2Exercises
                ),
                Lesson(
                    id = "u161_l4",
                    title = "Perilaku, Menguntungkan, Reservasi & Porsi",
                    subtitle = "Kosakata 行为, 有利, 预订, dan 占",
                    grammarNote = "Keputusan finansial & anggaran: 行为 (xíngwéi - perilaku), 有利 (yǒulì - menguntungkan), 预订 (yùdìng - memesan/reservasi), 占 (zhàn - menempati/mencakup).",
                    newWords = listOf(
                        Word("w161_13", "行为", "xíngwéi", "Perilaku / tindakan", "Benda", "理性的消费行为有助于家庭财务健康稳定。", "Lǐxìng de xiāofèi xíngwéi yǒuzhùyú jiātíng cáiwù jiànkāng wěndìng.", "Perilaku konsumsi yang rasional membantu menjaga keuangan keluarga sehat dan stabil."),
                        Word("w161_14", "有利", "yǒulì", "Menguntungkan", "Sifat", "降低贷款利率对中小企业发展非常有利。", "Jiàngdī dàikuǎn lìlǜ duì zhōngxiǎo qǐyè fāzhǎn fēicháng yǒulì.", "Penurunan suku bunga pinjaman sangat menguntungkan bagi perkembangan usaha kecil menengah."),
                        Word("w161_15", "预订", "yùdìng", "Memesan / reservasi", "Kerja", "出差之前助理已经提前预订了机票和酒店。", "Chūchāi zhīqián zhùlǐ yǐjīng tíqián yùdìng le jīpiào hé jiǔdiàn.", "Sebelum dinas luar kota, asisten sudah memesan tiket pesawat dan hotel lebih awal."),
                        Word("w161_16", "占", "zhàn", "Menempati / mencakup", "Kerja", "在公司总预算中，研发费用占了三分之一。", "Zài gōngsī zǒng yùsuàn zhōng, yánfā fèiyòng zhàn le sānfēnzhīyī.", "Dalam total anggaran perusahaan, biaya riset mencakup sepertiga bagian.")
                    ),
                    exercises = bab161Stage4Part1Exercises,
                    exercisesPart1 = bab161Stage4Part1Exercises,
                    exercisesPart2 = bab161Stage4Part2Exercises
                ),
                Lesson(
                    id = "u161_l5",
                    title = "Nomor Rekening, Akun, Kualifikasi & Dana",
                    subtitle = "Kosakata 账号, 账户, 资格, dan 资金",
                    grammarNote = "Sintesis perbankan HSK 5: 账号 (zhànghào - nomor rekening), 账户 (zhànghù - rekening/akun), 资格 (zīgé - kualifikasi), 资金 (zījīn - dana/modal).",
                    newWords = listOf(
                        Word("w161_17", "账号", "zhànghào", "Nomor rekening / akun", "Benda", "转账之前请仔细核对收款银行账号。", "Zhuǎnzhàng zhīqián qǐng zǐxì héduì shōukuǎn yínháng zhànghào.", "Sebelum mentransfer uang, harap periksa nomor rekening bank penerima dengan teliti."),
                        Word("w161_18", "账户", "zhànghù", "Rekening / akun", "Benda", "为了保障资金安全，请定期更换账户密码。", "Wèile bǎozhàng zījīn ānquán, qǐng dìngqī gēnghuàn zhànghù mìmǎ.", "Demi menjaga keamanan dana, harap ganti kata sandi rekening secara berkala."),
                        Word("w161_19", "资格", "zīgé", "Kualifikasi / syarat", "Benda", "通过严格考核后，她获得了金融分析师资格。", "Tōngguò yángé kǎohé hòu, tā huòdé le jīnróng fēnxīshī zīgé.", "Setelah lolos evaluasi ketat, ia memperoleh kualifikasi analis keuangan."),
                        Word("w161_20", "资金", "zījīn", "Dana / modal", "Benda", "这个环保创业项目成功筹集到了启动资金。", "Zhè ge huánbǎo chuàngyè xiàngmù chénggōng chóují dào le qǐdòng zījīn.", "Proyek rintisan ramah lingkungan ini berhasil menghimpun dana awal.")
                    ),
                    exercises = bab161Stage5Part1Exercises,
                    exercisesPart1 = bab161Stage5Part1Exercises,
                    exercisesPart2 = bab161Stage5Part2Exercises
                )
            )
        ),
        // BAB 162: Kontrak, Negosiasi, Kemitraan & Kesepakatan (商务谈判、合作协议与互利共赢)
        UnitCourse(
            id = "unit_162",
            unitNumber = 162,
            title = "Kontrak, Negosiasi, Kemitraan & Kesepakatan",
            subtitle = "Perjanjian bisnis, kontrak, biaya, kemitraan, tanda tangan, reservasi, dan negosiasi HSK 5",
            bannerTitle = "Kontrak & Kemitraan",
            emoji = "✍️",
            level = "Level 162 (HSK 5)",
            story = stories.getOrElse(161) { stories.first() },
            nodes = listOf(
                PathNode("u162_n1", "Simbol, Jangka Panjang & Biaya", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u162_l1"),
                PathNode("u162_n2", "Profesi, Jangka Pendek & Kontrak", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u162_l2"),
                PathNode("u162_n3", "Mitra Bisnis & Transaksi", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u162_l3"),
                PathNode("u162_n4", "Penandatanganan & Pengesahan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u162_l4"),
                PathNode("u162_n5", "Bisnis, Perjanjian & Janji Temu", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u162_l5"),
                PathNode("u162_n6", "Kuis Cerita Bab 162", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u162_l1"),
                PathNode("u162_n7", "Review & Checkpoint Bab 162", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u162_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u162_l1",
                    title = "Maka, Simbol, Jangka Panjang & Biaya",
                    subtitle = "Kosakata 便, 标志, 长远, dan 成本",
                    grammarNote = "Strategi kesepakatan: 便 (biàn - maka/lalu), 标志 (biāozhì - simbol/tanda), 长远 (chángyuǎn - jangka panjang), 成本 (chéngběn - biaya).",
                    newWords = listOf(
                        Word("w162_1", "便", "biàn", "Maka / lalu", "Keterangan", "双方达成一致后，便立即签署了合作协议。", "Shuāngfāng dáchéng yízhì hòu, biàn lìjí qiānshǔ le hézuò xiéyì.", "Setelah kedua pihak mencapai kesepakatan, maka segera menandatangani perjanjian kerja sama."),
                        Word("w162_2", "标志", "biāozhì", "Simbol / tanda", "Benda / Kerja", "这座绿色大厦已经成为城市创新的重要标志。", "Zhè zuò lǜsè dàshà yǐjīng chéngwéi chéngshì chuàngxīn de zhòngyào biāozhì.", "Gedung hijau ini sudah menjadi simbol penting inovasi kota."),
                        Word("w162_3", "长远", "chángyuǎn", "Jangka panjang", "Sifat", "从长远来看，绿色转型对企业发展十分有利。", "Cóng chángyuǎn láikàn, lǜsè zhuǎnxíng duì qǐyè fāzhǎn shífēn yǒulì.", "Dilihat dari jangka panjang, transformasi hijau sangat menguntungkan kemajuan perusahaan."),
                        Word("w162_4", "成本", "chéngběn", "Biaya", "Benda", "采用环保新材料后，包装成本降低了百分之十五。", "Cǎiyòng huánbǎo xīn cáiliào hòu, bāozhuāng chéngběn jiàngdī le bǎifēnzhīshíwǔ.", "Setelah memakai bahan ramah lingkungan baru, biaya kemasan turun lima belas persen.")
                    ),
                    exercises = bab162Stage1Part1Exercises,
                    exercisesPart1 = bab162Stage1Part1Exercises,
                    exercisesPart2 = bab162Stage1Part2Exercises
                ),
                Lesson(
                    id = "u162_l2",
                    title = "Penilaian, Menekuni Bidang, Jangka Pendek & Kontrak",
                    subtitle = "Kosakata 丑, 从事, 短期, dan 合同",
                    grammarNote = "Komitmen kontrak: 丑 (chǒu - jelek), 从事 (cóngshì - menekuni/bergerak di), 短期 (duǎnqī - jangka pendek), 合同 (hétóng - kontrak).",
                    newWords = listOf(
                        Word("w162_5", "丑", "chǒu", "Jelek / buruk rupa", "Sifat", "评价一件艺术品不能只看外表美丑。", "Píngjià yí jiàn yìshùpǐn bùnéng zhǐ kàn wàibiǎo měi chǒu.", "Menilai sebuah karya seni tidak bisa hanya melihat cantik atau jelek tampilannya."),
                        Word("w162_6", "从事", "cóngshì", "Menekuni / bergerak di", "Kerja", "她毕业后一直从事国际贸易与法律咨询工作。", "Tā bìyè hòu yìzhí cóngshì guójì màoyì yǔ fǎlǜ zīxún gōngzuò.", "Sejak lulus ia terus menekuni pekerjaan perdagangan internasional dan konsultasi hukum."),
                        Word("w162_7", "短期", "duǎnqī", "Jangka pendek", "Benda / Sifat", "我们既要关注短期目标，也要规划长远发展。", "Wǒmen jì yào guānzhù duǎnqī mùbiāo, yě yào guīhuà chángyuǎn fāzhǎn.", "Kita selain memperhatikan target jangka pendek, juga harus merencanakan perkembangan jangka panjang."),
                        Word("w162_8", "合同", "hétóng", "Kontrak", "Benda", "签署合同之前请逐条仔细阅读所有条款。", "Qiānshǔ hétóng zhīqián qǐng zhútiáo zǐxì yuèdú suǒyǒu tiáokuǎn.", "Sebelum menandatangani kontrak, harap baca seluruh pasal satu per satu dengan teliti.")
                    ),
                    exercises = bab162Stage2Part1Exercises,
                    exercisesPart1 = bab162Stage2Part1Exercises,
                    exercisesPart2 = bab162Stage2Part2Exercises
                ),
                Lesson(
                    id = "u162_l3",
                    title = "Hutong, Mitra Bisnis, Transaksi & Deskripsi",
                    subtitle = "Kosakata 胡同, 伙伴, 交易, dan 描述",
                    grammarNote = "Kemitraan & transaksi: 胡同 (hútòng - gang tradisional), 伙伴 (huǒbàn - mitra), 交易 (jiāoyì - transaksi), 描述 (miáoshù - menggambarkan).",
                    newWords = listOf(
                        Word("w162_9", "胡同", "hútòng", "Gang tradisional / hutong", "Benda", "北京的老胡同里保留着浓厚的传统文化气息。", "Běijīng de lǎo hútòng lǐ bǎoliú zhe nónghòu de chuántǒng wénhuà qìxī.", "Di dalam hutong tua Beijing masih terjaga kental nuansa budaya tradisional."),
                        Word("w162_10", "伙伴", "huǒbàn", "Mitra / rekan", "Benda", "诚信与尊重是维系商业伙伴关系的基石。", "Chéngxìn yǔ zūnzhòng shì wéixì shāngyè huǒbàn guānxi de jīshí.", "Kejujuran dan rasa saling menghormati adalah fondasi menjaga hubungan mitra bisnis."),
                        Word("w162_11", "交易", "jiāoyì", "Transaksi / berdagang", "Kerja / Benda", "公平透明是保障每一笔商业交易的前提。", "Gōngpíng tòumíng shì bǎozhàng měi yì bǐ shāngyè jiāoyì de qiántí.", "Keadilan dan transparansi adalah prasyarat menjaga setiap transaksi bisnis."),
                        Word("w162_12", "描述", "miáoshù", "Menggambarkan", "Kerja", "请用简洁准确的语言描述一下方案的重点。", "Qǐng yòng jiǎnjié zhǔnquè de yǔyán miáoshù yíxià fāng'àn de zhòngdiǎn.", "Harap gambarkan poin utama rancangan ini dengan bahasa yang ringkas dan akurat.")
                    ),
                    exercises = bab162Stage3Part1Exercises,
                    exercisesPart1 = bab162Stage3Part1Exercises,
                    exercisesPart2 = bab162Stage3Part2Exercises
                ),
                Lesson(
                    id = "u162_l4",
                    title = "Ragam Istilah Penandatanganan Kontrak",
                    subtitle = "Kosakata 签, 签订, 签名, dan 签字",
                    grammarNote = "Keluarga kata 签: 签 (qiān - menandatangani), 签订 (qiāndìng - meneken kontrak), 签名 (qiānmíng - tanda tangan nama), 签字 (qiānzì - membubuhkan tanda tangan).",
                    newWords = listOf(
                        Word("w162_13", "签", "qiān", "Menandatangani", "Kerja", "收到快递包裹时请确认无误后再签收。", "Shōudào kuàidì bāoguǒ shí qǐng quèrèn wúwù hòu zài qiān shōu.", "Saat menerima paket kiriman, harap pastikan tidak ada kesalahan sebelum menandatangani penerimaan."),
                        Word("w162_14", "签订", "qiāndìng", "Meneken kontrak", "Kerja", "经过三天友好谈判，双方顺利签订了战略协议。", "Jīngguò sān tiān yǒuhǎo tánpàn, shuāngfāng shùnlì qiāndìng le zhànlüè xiéyì.", "Setelah tiga hari negosiasi bersahabat, kedua pihak lancar meneken perjanjian strategis."),
                        Word("w162_15", "签名", "qiānmíng", "Tanda tangan nama", "Kerja / Benda", "新书发布会上，作者热情地为读者签名留念。", "Xīnshū fābù huì shàng, zuòzhě rèqíng de wèi dúzhě qiānmíng liúniàn.", "Pada peluncuran buku baru, penulis dengan ramah menandatangani buku bagi para pembaca."),
                        Word("w162_16", "签字", "qiānzì", "Membubuhkan tanda tangan", "Kerja / Benda", "这份报销单需要部门负责人签字批准才能生效。", "Zhè fèn bàoxiāo dān xūyào bùmén fùzérén qiānzì pīzhǔn cáinéng shēngxiào.", "Formulir penggantian biaya ini memerlukan tanda tangan persetujuan kepala bagian agar berlaku.")
                    ),
                    exercises = bab162Stage4Part1Exercises,
                    exercisesPart1 = bab162Stage4Part1Exercises,
                    exercisesPart2 = bab162Stage4Part2Exercises
                ),
                Lesson(
                    id = "u162_l5",
                    title = "Urusan Bisnis, Perjanjian, Reservasi & Kesepakatan",
                    subtitle = "Kosakata 商务, 协议, 预约, dan 约定",
                    grammarNote = "Sintesis negosiasi HSK 5: 商务 (shāngwù - urusan bisnis), 协议 (xiéyì - perjanjian), 预约 (yùyuē - membuat janji/reservasi), 约定 (yuēdìng - menyepakati).",
                    newWords = listOf(
                        Word("w162_17", "商务", "shāngwù", "Urusan bisnis", "Benda", "这所学院开设了实用的国际商务汉语课程。", "Zhè suǒ xuéyuàn kāishè le shíyòng de guójì shāngwù Hànyǔ kèchéng.", "Perguruan tinggi ini membuka kursus bahasa Mandarin bisnis internasional yang praktis."),
                        Word("w162_18", "协议", "xiéyì", "Perjanjian / kesepakatan", "Kerja / Benda", "经过深入磋商，双方就环保合作达成了协议。", "Jīngguò shēnrù cuōshāng, shuāngfāng jiù huánbǎo hézuò dáchéng le xiéyì.", "Setelah perundingan mendalam, kedua pihak mencapai kesepakatan mengenai kerja sama lingkungan."),
                        Word("w162_19", "预约", "yùyuē", "Membuat janji / reservasi", "Kerja", "参观博物馆之前请在官网提前预约门票。", "Cānguān bówùguǎn zhīqián qǐng zài guānwǎng tíqián yùyuē ménpiào.", "Sebelum berkunjung ke museum, harap reservasi tiket lebih awal di situs resmi."),
                        Word("w162_20", "约定", "yuēdìng", "Menyepakati / janji", "Kerja", "按照双方的约定，第一批货物将于周五送达。", "Ànzhào shuāngfāng de yuēdìng, dìyī pī huòwù jiāng yú zhōuwǔ sòngdá.", "Sesuai kesepakatan kedua pihak, kloter pertama barang akan tiba hari Jumat.")
                    ),
                    exercises = bab162Stage5Part1Exercises,
                    exercisesPart1 = bab162Stage5Part1Exercises,
                    exercisesPart2 = bab162Stage5Part2Exercises
                )
            )
        ),
        // BAB 163: Kewirausahaan, Inovasi Bisnis & Daya Saing (创业创新、商业竞争与市场机遇)
        UnitCourse(
            id = "unit_163",
            unitNumber = 163,
            title = "Kewirausahaan, Inovasi Bisnis & Daya Saing",
            subtitle = "Merintis usaha, inovasi, risiko, perluasan pasar, tantangan, keunggulan, dan daya saing HSK 5",
            bannerTitle = "Kewirausahaan & Inovasi",
            emoji = "🚀",
            level = "Level 163 (HSK 5)",
            story = stories.getOrElse(162) { stories.first() },
            nodes = listOf(
                PathNode("u163_n1", "Inovasi, Rintisan & Pesaing", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u163_l1"),
                PathNode("u163_n2", "Risiko, Pembaruan & Pembukaan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u163_l2"),
                PathNode("u163_n3", "Ekspansi, Pengusaha & Karier", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u163_l3"),
                PathNode("u163_n4", "Pilihan, Tantangan & Perayaan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u163_l4"),
                PathNode("u163_n5", "Keunggulan, Kehadiran & Juang", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u163_l5"),
                PathNode("u163_n6", "Kuis Cerita Bab 163", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u163_l1"),
                PathNode("u163_n7", "Review & Checkpoint Bab 163", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u163_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u163_l1",
                    title = "Pengalaman, Inovasi, Merintis Usaha & Pesaing",
                    subtitle = "Kosakata 曾, 创新, 创业, dan 对手",
                    grammarNote = "Semangat wirausaha: 曾 (céng - pernah), 创新 (chuàngxīn - inovasi), 创业 (chuàngyè - merintis usaha), 对手 (duìshǒu - pesaing/lawan).",
                    newWords = listOf(
                        Word("w163_1", "曾", "céng", "Pernah", "Keterangan", "这位企业家曾在校园分享过自己的奋斗故事。", "Zhè wèi qǐyèjiā céng zài xiàoyuán fēnxiǎng guo zìjǐ de fèndòu gùshi.", "Pengusaha ini pernah berbagi kisah perjuangannya di kampus."),
                        Word("w163_2", "创新", "chuàngxīn", "Inovasi / berinovasi", "Kerja / Benda", "只有持续创新，企业才能在市场中脱颖而出。", "Zhǐyǒu chíxù chuàngxīn, qǐyè cáinéng zài shìchǎng zhōng tuōyǐngérchū.", "Hanya dengan terus berinovasi, perusahaan bisa tampil menonjol di pasar."),
                        Word("w163_3", "创业", "chuàngyè", "Merintis usaha", "Kerja", "大学毕业后，三位好友携手创业开办了设计公司。", "Dàxué bìyè hòu, sān wèi hǎoyǒu xiéshǒu chuàngyè kāibàn le shèjì gōngsī.", "Setelah lulus kuliah, tiga sahabat bergandengan merintis usaha mendirikan perusahaan desain."),
                        Word("w163_4", "对手", "duìshǒu", "Pesaing / lawan", "Benda", "强大的竞争对手往往能促使我们不断进步。", "Qiángdà de jìngzhēng duìshǒu wǎngwǎng néng cùshǐ wǒmen búduàn jìnbù.", "Pesaing yang tangguh kerap mendorong kita untuk terus berkembang maju.")
                    ),
                    exercises = bab163Stage1Part1Exercises,
                    exercisesPart1 = bab163Stage1Part1Exercises,
                    exercisesPart2 = bab163Stage1Part2Exercises
                ),
                Lesson(
                    id = "u163_l2",
                    title = "Risiko, Pembaruan, Mesin & Pembukaan Usaha",
                    subtitle = "Kosakata 风险, 更新, 机器, dan 开业",
                    grammarNote = "Operasional rintisan: 风险 (fēngxiǎn - risiko), 更新 (gēngxīn - memperbarui), 机器 (jīqì - mesin), 开业 (kāiyè - membuka usaha).",
                    newWords = listOf(
                        Word("w163_5", "风险", "fēngxiǎn", "Risiko", "Benda", "任何投资都伴随风险，切忌盲目跟风决策。", "Rènhé tóuzī dōu bànsuí fēngxiǎn, qièjì mángmù gēnfēng juécè.", "Setiap investasi selalu disertai risiko, hindari mengambil keputusan ikut-ikutan tanpa analisis."),
                        Word("w163_6", "更新", "gēngxīn", "Memperbarui", "Kerja", "为提升用户体验，应用程序每月都会更新版本。", "Wèi tíshēng yònghù tǐyàn, yìngyòng chéngxù měi yuè dōu huì gēngxīn bǎnběn.", "Untuk meningkatkan pengalaman pengguna, aplikasi selalu memperbarui versi setiap bulan."),
                        Word("w163_7", "机器", "jīqì", "Mesin", "Benda", "这台智能机器能够精准完成复杂的组装任务。", "Zhè tái zhìnéng jīqì nénggòu jīngzhǔn wánchéng fùzá de zǔzhuāng rènwu.", "Mesin cerdas ini mampu menyelesaikan tugas perakitan yang rumit secara presisi."),
                        Word("w163_8", "开业", "kāiyè", "Membuka usaha", "Kerja", "祝贺你的新书店正式开业，祝生意兴隆！", "Zhùhè nǐ de xīn shūdiàn zhèngshì kāiyè, zhù shēngyi xīnglóng!", "Selamat atas pembukaan resmi toko buku barumu, semoga usahanya maju pesat!")
                    ),
                    exercises = bab163Stage2Part1Exercises,
                    exercisesPart1 = bab163Stage2Part1Exercises,
                    exercisesPart2 = bab163Stage2Part2Exercises
                ),
                Lesson(
                    id = "u163_l3",
                    title = "Ekspansi, Pengusaha, Karier & Kebiasaan Praktis",
                    subtitle = "Kosakata 扩大, 商人, 事业, dan 随手",
                    grammarNote = "Pertumbuhan usaha: 扩大 (kuòdà - memperluas), 商人 (shāngrén - pengusaha/pedagang), 事业 (shìyè - karier/usaha), 随手 (suíshǒu - sambil lalu/mudah).",
                    newWords = listOf(
                        Word("w163_9", "扩大", "kuòdà", "Memperluas", "Kerja", "随着订单增加，工厂决定明年扩大生产规模。", "Suízhe dìngdān zēngjiā, gōngchǎng juédìng míngnián kuòdà shēngchǎn guīmó.", "Seiring bertambahnya pesanan, pabrik memutuskan memperluas skala produksi tahun depan."),
                        Word("w163_10", "商人", "shāngrén", "Pengusaha / pedagang", "Benda", "古代丝绸之路上往来着许多来自各国的商人。", "Gǔdài Sīchóuzhīlù shàng wǎnglái zhe xǔduō láizì gè guó de shāngrén.", "Di Jalur Sutra kuno lalu-lalang banyak pedagang dari berbagai negara."),
                        Word("w163_11", "事业", "shìyè", "Karier / usaha", "Benda", "她把一生都奉献给了乡村教育事业。", "Tā bǎ yìshēng dōu fèngxiàn gěi le xiāngcūn jiàoyù shìyè.", "Ia mendedikasikan seluruh hidupnya bagi pengabdian pendidikan pedesaan."),
                        Word("w163_12", "随手", "suíshǒu", "Sambil lalu / mudah", "Keterangan", "离开办公室时请随手关闭照明灯光节约用电。", "Líkāi bàngōngshì shí qǐng suíshǒu guānbì zhàomíng dēngguāng jiéyuē yòngdiàn.", "Saat meninggalkan kantor harap sekalian matikan lampu untuk menghemat listrik.")
                    ),
                    exercises = bab163Stage3Part1Exercises,
                    exercisesPart1 = bab163Stage3Part1Exercises,
                    exercisesPart2 = bab163Stage3Part2Exercises
                ),
                Lesson(
                    id = "u163_l4",
                    title = "Memilih, Tantangan & Momen Bahagia",
                    subtitle = "Kosakata 挑, 挑战, 新郎, dan 新娘",
                    grammarNote = "Pilihan & tantangan: 挑 (tiāo - memilih), 挑战 (tiǎozhàn - tantangan), 新郎 (xīnláng - pengantin pria), 新娘 (xīnniáng - pengantin wanita).",
                    newWords = listOf(
                        Word("w163_13", "挑", "tiāo", "Memilih", "Kerja", "请从这些样品中挑出最符合要求的款式。", "Qǐng cóng zhèxiē yàngpǐn zhōng tiāo chū zuì fúhé yāoqiú de kuǎnshì.", "Silakan pilih model yang paling sesuai persyaratan dari sampel-sampel ini."),
                        Word("w163_14", "挑战", "tiǎozhàn", "Tantangan / menantang", "Kerja / Benda", "每一次挑战都隐藏着突破自我的难得机遇。", "Měi yí cì tiǎozhàn dōu yǐncáng zhe tūpò zìwǒ de nándé jīyù.", "Di balik setiap tantangan tersembunyi peluang langka untuk melampaui diri sendiri."),
                        Word("w163_15", "新郎", "xīnláng", "Pengantin pria", "Benda", "婚礼现场充满欢笑，新郎在致辞中感谢所有宾客。", "Hūnlǐ xiànchǎng chōngmǎn huānxiào, xīnláng zài zhìcí zhōng gǎnxiè suǒyǒu bīnkè.", "Suasana pernikahan penuh tawa ceria, pengantin pria berterima kasih kepada seluruh tamu dalam sambutannya."),
                        Word("w163_16", "新娘", "xīnniáng", "Pengantin wanita", "Benda", "新娘身穿洁白礼服，脸上洋溢着幸福的笑容。", "Xīnniáng shēnchuān jiébái lǐfú, liǎnshàng yángyì zhe xìngfú de xiàoróng.", "Pengantin wanita mengenakan gaun putih bersih dengan senyum bahagia terpancar di wajahnya.")
                    ),
                    exercises = bab163Stage4Part1Exercises,
                    exercisesPart1 = bab163Stage4Part1Exercises,
                    exercisesPart2 = bab163Stage4Part2Exercises
                ),
                Lesson(
                    id = "u163_l5",
                    title = "Potongan Harga, Keunggulan, Kehadiran & Berjuang",
                    subtitle = "Kosakata 优惠, 优势, 在场, dan 争",
                    grammarNote = "Sintesis daya saing HSK 5: 优惠 (yōuhuì - potongan/preferensial), 优势 (yōushì - keunggulan), 在场 (zàichǎng - hadir di tempat), 争 (zhēng - bersaing/berjuang).",
                    newWords = listOf(
                        Word("w163_17", "优惠", "yōuhuì", "Potongan / preferensial", "Sifat", "学生凭学生证在书店购书可享受八折优惠。", "Xuésheng píng xuéshengzhèng zài shūdiàn gòushū kě xiǎngshòu bāzhé yōuhuì.", "Siswa dengan kartu pelajar dapat menikmati potongan harga dua puluh persen di toko buku."),
                        Word("w163_18", "优势", "yōushì", "Keunggulan", "Benda", "高效的物流体系是这家电商平台的核心优势。", "Gāoxiào de wùliú tǐxì shì zhè jiā diànshāng píngtái de héxīn yōushì.", "Sistem logistik yang efisien adalah keunggulan inti platform e-dagang ini."),
                        Word("w163_19", "在场", "zàichǎng", "Hadir di tempat", "Kerja", "颁奖时，在场的每一位观众都起立鼓掌祝贺。", "Bānjiǎng shí, zàichǎng de měi yí wèi guānzhòng dōu qǐlì gǔzhǎng zhùhè.", "Saat penyerahan penghargaan, setiap penonton yang hadir berdiri bertepuk tangan memberi selamat."),
                        Word("w163_20", "争", "zhēng", "Bersaing / berjuang", "Kerja", "大家团结一心，争取早日完成这项研发突破。", "Dàjiā tuánjié yìxīn, zhēng qǔ zǎorì wánchéng zhè xiàng yánfā tūpò.", "Semua bersatu padu berjuang agar segera menuntaskan terobosan riset ini.")
                    ),
                    exercises = bab163Stage5Part1Exercises,
                    exercisesPart1 = bab163Stage5Part1Exercises,
                    exercisesPart2 = bab163Stage5Part2Exercises
                )
            )
        ),
        // BAB 164: Efisiensi Kerja, Target, Proyek & Hasil Nyata (工作效率、目标执行与成果交付)
        UnitCourse(
            id = "unit_164",
            unitNumber = 164,
            title = "Efisiensi Kerja, Target, Proyek & Hasil Nyata",
            subtitle = "Produktivitas, target proyek, pelaksanaan, efisiensi kerja, realisasi, dan capaian HSK 5",
            bannerTitle = "Efisiensi & Proyek",
            emoji = "🎯",
            level = "Level 164 (HSK 5)",
            story = stories.getOrElse(163) { stories.first() },
            nodes = listOf(
                PathNode("u164_n1", "Capaian, Pendirian & Sepakat", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u164_l1"),
                PathNode("u164_n2", "Efisiensi, Proyek & Kemajuan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u164_l2"),
                PathNode("u164_n3", "Pelaksanaan & Realisasi", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u164_l3"),
                PathNode("u164_n4", "Program, Efisiensi & Dukungan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u164_l4"),
                PathNode("u164_n5", "Target, Eksekusi & Susunan", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u164_l5"),
                PathNode("u164_n6", "Kuis Cerita Bab 164", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u164_l1"),
                PathNode("u164_n7", "Review & Checkpoint Bab 164", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u164_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u164_l1",
                    title = "Capaian, Prestasi, Pendirian & Kesepakatan",
                    subtitle = "Kosakata 成果, 成就, 成立, dan 达成",
                    grammarNote = "Orientasi hasil kerja: 成果 (chéngguǒ - hasil/capaian), 成就 (chéngjiù - prestasi), 成立 (chénglì - mendirikan), 达成 (dáchéng - mencapai kesepakatan).",
                    newWords = listOf(
                        Word("w164_1", "成果", "chéngguǒ", "Hasil / capaian", "Benda", "科研团队历时三年终于取得了突破性成果。", "Kēyán tuánduì lìshí sān nián zhōngyú qǔdé le tūpòxìng chéngguǒ.", "Tim riset selama tiga tahun akhirnya meraih hasil capaian yang penuh terobosan."),
                        Word("w164_2", "成就", "chéngjiù", "Prestasi / pencapaian", "Benda / Kerja", "每一项伟大成就的背后都是日复一日的坚持。", "Měi yí xiàng wěidà chéngjiù de bèihòu dōu shì rìfùyírì de jiānchí.", "Di balik setiap prestasi besar selalu ada ketekunan hari demi hari."),
                        Word("w164_3", "成立", "chénglì", "Mendirikan", "Kerja", "这家专注清洁能源的公司成立于十年前。", "Zhè jiā zhuānzhù qīngjié néngyuán de gōngsī chénglì yú shí nián qián.", "Perusahaan yang berfokus pada energi bersih ini didirikan sepuluh tahun lalu."),
                        Word("w164_4", "达成", "dáchéng", "Mencapai kesepakatan", "Kerja", "经过充分沟通，双方终于就价格达成了一致。", "Jīngguò chōngfèn gōutōng, shuāngfāng zhōngyú jiù jiàgé dáchéng le yízhì.", "Setelah berkomunikasi secara penuh, kedua pihak akhirnya mencapai kesepakatan soal harga.")
                    ),
                    exercises = bab164Stage1Part1Exercises,
                    exercisesPart1 = bab164Stage1Part1Exercises,
                    exercisesPart2 = bab164Stage1Part2Exercises
                ),
                Lesson(
                    id = "u164_l2",
                    title = "Efisiensi Tinggi, Rekayasa, Hasil & Kemajuan",
                    subtitle = "Kosakata 高效, 工程, 结, dan 进步",
                    grammarNote = "Produktivitas & kemajuan: 高效 (gāoxiào - efisien), 工程 (gōngchéng - proyek/teknik), 结 (jié - mengikat/berbuah hasil), 进步 (jìnbù - kemajuan).",
                    newWords = listOf(
                        Word("w164_5", "高效", "gāoxiào", "Efisien / efisiensi tinggi", "Sifat", "合理安排时间能让每一天的工作更高效。", "Hélǐ ānpái shíjiān néng ràng měi yì tiān de gōngzuò gèng gāoxiào.", "Mengatur waktu secara tepat membuat pekerjaan setiap hari menjadi lebih efisien."),
                        Word("w164_6", "工程", "gōngchéng", "Proyek / teknik", "Benda", "这项跨海大桥工程历时五年终于顺利完工。", "Zhè xiàng kuàhǎi dàqiáo gōngchéng lìshí wǔ nián zhōngyú shùnlì wángōng.", "Proyek jembatan lintas laut ini memakan waktu lima tahun dan akhirnya selesai dengan lancar."),
                        Word("w164_7", "结", "jié", "Mengikat / berbuah hasil", "Kerja / Benda", "经过全年辛勤耕耘，这项合作终于结出硕果。", "Jīngguò quánnián xīnqín gēngyún, zhè xiàng hézuò zhōngyú jié chū shuòguǒ.", "Setelah setahun bekerja keras, kerja sama ini akhirnya membuahkan hasil melimpah."),
                        Word("w164_8", "进步", "jìnbù", "Kemajuan / maju", "Kerja / Sifat", "每天坚持练习听力，你的汉语一定会快速进步。", "Měitiān jiānchí liànxí tīnglì, nǐ de Hànyǔ yídìng huì kuàisù jìnbù.", "Berlatih menyimak secara tekun setiap hari, bahasa Mandarinmu pasti cepat maju.")
                    ),
                    exercises = bab164Stage2Part1Exercises,
                    exercisesPart1 = bab164Stage2Part1Exercises,
                    exercisesPart2 = bab164Stage2Part2Exercises
                ),
                Lesson(
                    id = "u164_l3",
                    title = "Pelaksanaan, Perwujudan, Pemberlakuan & Kenyataan",
                    subtitle = "Kosakata 实施, 实现, 实行, dan 现实",
                    grammarNote = "Keluarga kata 实: 实施 (shíshī - melaksanakan), 实现 (shíxiàn - mewujudkan), 实行 (shíxíng - memberlakukan), 现实 (xiànshí - kenyataan/realistis).",
                    newWords = listOf(
                        Word("w164_9", "实施", "shíshī", "Melaksanakan / menerapkan", "Kerja", "这项绿色节能方案将从下个月起正式实施。", "Zhè xiàng lǜsè jiénéng fāng'àn jiāng cóng xià ge yuè qǐ zhèngshì shíshī.", "Program hemat energi hijau ini akan resmi dilaksanakan mulai bulan depan."),
                        Word("w164_10", "实现", "shíxiàn", "Mewujudkan", "Kerja", "只要脚踏实地努力奋斗，梦想终将得以实现。", "Zhǐyào jiǎotàshídì nǔlì fèndòu, mèngxiǎng zhōngjiāng déyǐ shíxiàn.", "Asalkan berjuang gigih dan membumi, impian pada akhirnya akan terwujud."),
                        Word("w164_11", "实行", "shíxíng", "Memberlakukan", "Kerja", "公司从今年起实行弹性上下班工作制度。", "Gōngsī cóng jīnnián qǐ shíxíng tánxìng shàngxiàbān gōngzuò zhìdù.", "Mulai tahun ini perusahaan memberlakukan sistem jam kerja fleksibel."),
                        Word("w164_12", "现实", "xiànshí", "Kenyataan / realistis", "Benda / Sifat", "制定目标时既要有理想，也要立足现实。", "Zhìdìng mùbiāo shí jì yào yǒu lǐxiǎng, yě yào lìzú xiànshí.", "Saat menetapkan target selain harus punya cita-cita, juga harus berpijak pada kenyataan.")
                    ),
                    exercises = bab164Stage3Part1Exercises,
                    exercisesPart1 = bab164Stage3Part1Exercises,
                    exercisesPart2 = bab164Stage3Part2Exercises
                ),
                Lesson(
                    id = "u164_l4",
                    title = "Proyek, Efisiensi, Pembentukan & Persetujuan",
                    subtitle = "Kosakata 项目, 效率, 形成, dan 赞成",
                    grammarNote = "Pengelolaan proyek: 项目 (xiàngmù - proyek), 效率 (xiàolǜ - efisiensi), 形成 (xíngchéng - membentuk), 赞成 (zànchéng - menyetujui/mendukung).",
                    newWords = listOf(
                        Word("w164_13", "项目", "xiàngmù", "Proyek / program", "Benda", "这个国际科研项目由五所大学共同负责。", "Zhè ge guójì kēyán xiàngmù yóu wǔ suǒ dàxué gòngtóng fùzé.", "Proyek riset internasional ini ditangani bersama oleh lima universitas."),
                        Word("w164_14", "效率", "xiàolǜ", "Efisiensi", "Benda", "明确每天的重点任务可以大大提高工作效率。", "Míngquè měitiān de zhòngdiǎn rènwu kěyǐ dàdà tígāo gōngzuò xiàolǜ.", "Memperjelas tugas utama harian dapat sangat meningkatkan efisiensi kerja."),
                        Word("w164_15", "形成", "xíngchéng", "Membentuk", "Kerja", "经过多年积累，这座城市形成了独特的创新氛围。", "Jīngguò duōnián jīlěi, zhè zuò chéngshì xíngchéng le dútè de chuàngxīn fēnwéi.", "Setelah akumulasi bertahun-tahun, kota ini membentuk suasana inovasi yang unik."),
                        Word("w164_16", "赞成", "zànchéng", "Menyetujui / mendukung", "Kerja", "大多数成员都赞成这份切实可行的改进建议。", "Dàduōshù chéngyuán dōu zànchéng zhè fèn qièshí kěxíng de gǎijìn jiànyì.", "Sebagian besar anggota menyetujui usulan perbaikan yang realistis dan dapat dijalankan ini.")
                    ),
                    exercises = bab164Stage4Part1Exercises,
                    exercisesPart1 = bab164Stage4Part1Exercises,
                    exercisesPart2 = bab164Stage4Part2Exercises
                ),
                Lesson(
                    id = "u164_l5",
                    title = "Dampak, Sasaran, Eksekusi & Susunan Tim",
                    subtitle = "Kosakata 造成, 针对, 执行, dan 组成",
                    grammarNote = "Sintesis eksekusi HSK 5: 造成 (zàochéng - menyebabkan), 针对 (zhēnduì - terhadap/menargetkan), 执行 (zhíxíng - mengeksekusi), 组成 (zǔchéng - menyusun/terdiri dari).",
                    newWords = listOf(
                        Word("w164_17", "造成", "zàochéng", "Menyebabkan", "Kerja", "粗心大意往往会给项目进度造成严重延误。", "Cūxīn dàyì wǎngwǎng huì gěi xiàngmù jìndù zàochéng yánzhòng yánwù.", "Kecerobohan kerap menyebabkan keterlambatan serius pada jadwal proyek."),
                        Word("w164_18", "针对", "zhēnduì", "Menargetkan / terhadap", "Kerja", "团队针对客户反馈迅速推出了系统优化方案。", "Tuánduì zhēnduì kèhù fǎnkuì xùnsù tuīchū le xìtǒng yōuhuà fāng'àn.", "Tim dengan sigap meluncurkan rancangan optimalisasi sistem terhadap masukan klien."),
                        Word("w164_19", "执行", "zhíxíng", "Mengeksekusi / menjalankan", "Kerja / Sifat", "方案确定之后，强有力的执行才是成功关键。", "Fāng'àn quèdìng zhīhòu, qiáng yǒulì de zhíxíng cái shì chénggōng guānjiàn.", "Setelah rencana ditetapkan, eksekusi yang kuat barulah menjadi kunci keberhasilan."),
                        Word("w164_20", "组成", "zǔchéng", "Menyusun / terdiri dari", "Kerja", "这支跨学科研究团队由八位资深学者组成。", "Zhè zhī kuàxuékē yánjiū tuánduì yóu bā wèi zīshēn xuézhě zǔchéng.", "Tim riset lintas disiplin ini terdiri dari delapan akademisi senior.")
                    ),
                    exercises = bab164Stage5Part1Exercises,
                    exercisesPart1 = bab164Stage5Part1Exercises,
                    exercisesPart2 = bab164Stage5Part2Exercises
                )
            )
        ),
        // BAB 165: Etos Kerja, Tanggung Jawab & Dedikasi Profesional (职业操守、责任担当与敬业精神)
        UnitCourse(
            id = "unit_165",
            unitNumber = 165,
            title = "Etos Kerja, Tanggung Jawab & Dedikasi Profesional",
            subtitle = "Disiplin kerja, amanah, ketekunan, kesungguhan, kewajiban, dan profesionalisme HSK 5",
            bannerTitle = "Etos & Dedikasi",
            emoji = "🏅",
            level = "Level 165 (HSK 5)",
            story = stories.getOrElse(164) { stories.first() },
            nodes = listOf(
                PathNode("u165_n1", "Partisipasi, Amanah & Jujur", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u165_l1"),
                PathNode("u165_n2", "Dukungan, Jabatan & Kini", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u165_l2"),
                PathNode("u165_n3", "Perjuangan, Fakta & Beban", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u165_l3"),
                PathNode("u165_n4", "Ketekunan & Kesungguhan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u165_l4"),
                PathNode("u165_n5", "Tugas, Kewajiban & Etika", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u165_l5"),
                PathNode("u165_n6", "Kuis Cerita Bab 165", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u165_l1"),
                PathNode("u165_n7", "Review & Checkpoint Bab 165", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u165_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u165_l1",
                    title = "Partisipasi, Tanggung Jawab, Pengakuan & Posisi",
                    subtitle = "Kosakata 参与, 承担, 承认, dan 处于",
                    grammarNote = "Integritas profesional: 参与 (cānyù - berpartisipasi), 承担 (chéngdān - memikul/menanggung), 承认 (chéngrèn - mengakui), 处于 (chǔyú - berada dalam).",
                    newWords = listOf(
                        Word("w165_1", "参与", "cānyù", "Berpartisipasi", "Kerja", "每一位成员都积极参与了社区环保志愿活动。", "Měi yí wèi chéngyuán dōu jījí cānyù le shèqū huánbǎo zhìyuàn huódòng.", "Setiap anggota aktif berpartisipasi dalam kegiatan sukarela lingkungan komunitas."),
                        Word("w165_2", "承担", "chéngdān", "Memikul / menanggung", "Kerja", "作为项目负责人，她勇于承担各项关键责任。", "Zuòwéi xiàngmù fùzérén, tā yǒngyú chéngdān gè xiàng guānjiàn zérèn.", "Sebagai penanggung jawab proyek, ia berani memikul berbagai tanggung jawab kunci."),
                        Word("w165_3", "承认", "chéngrèn", "Mengakui", "Kerja", "勇于承认错误并及时改正是成熟专业的表现。", "Yǒngyú chéngrèn cuòwù bìng jíshí gǎizhèng shì chéngshú zhuānyè de biǎoxiàn.", "Berani mengakui kesalahan dan segera memperbaikinya adalah wujud kematangan profesional."),
                        Word("w165_4", "处于", "chǔyú", "Berada dalam", "Kerja", "目前这项技术在国际行业中处于领先地位。", "Mùqián zhè xiàng jìshù zài guójì hángyè zhōng chǔyú lǐngxiān dìwèi.", "Saat ini teknologi tersebut berada dalam posisi terdepan di industri internasional.")
                    ),
                    exercises = bab165Stage1Part1Exercises,
                    exercisesPart1 = bab165Stage1Part1Exercises,
                    exercisesPart2 = bab165Stage1Part2Exercises
                ),
                Lesson(
                    id = "u165_l2",
                    title = "Dukungan Giat, Jabatan, Situasi Kini & Sikap",
                    subtitle = "Kosakata 大力, 担任, 当前, dan 当",
                    grammarNote = "Peran aktif di tempat kerja: 大力 (dàlì - dengan giat), 担任 (dānrèn - menjabat), 当前 (dāngqián - saat ini), 当 (dàng - menganggap sebagai).",
                    newWords = listOf(
                        Word("w165_5", "大力", "dàlì", "Dengan giat / kuat", "Keterangan", "政府正在大力支持绿色交通与清洁能源发展。", "Zhèngfǔ zhèngzài dàlì zhīchí lǜsè jiāotōng yǔ qīngjié néngyuán fāzhǎn.", "Pemerintah sedang mendukung dengan giat pengembangan transportasi hijau dan energi bersih."),
                        Word("w165_6", "担任", "dānrèn", "Menjabat / bertugas", "Kerja", "她凭借专业能力担任了本次国际论坛的主持人。", "Tā píngjiè zhuānyè nénglì dānrèn le běn cì guójì lùntán de zhǔchírén.", "Berkat kemampuan profesionalnya, ia bertugas sebagai pembawa acara forum internasional kali ini."),
                        Word("w165_7", "当前", "dāngqián", "Saat ini / terkini", "Benda", "当前最紧迫的任务是按时完成质量检测。", "Dāngqián zuì jǐnpò de rènwu shì ànshí wánchéng zhìliàng jiǎncè.", "Tugas paling mendesak saat ini adalah menuntaskan pemeriksaan mutu tepat waktu."),
                        Word("w165_8", "当", "dàng", "Menganggap sebagai", "Kerja", "请大家不要拘束，把这里当自己家一样。", "Qǐng dàjiā búyào jūshù, bǎ zhèlǐ dàng zìjǐ jiā yíyàng.", "Jangan sungkan, anggap saja tempat ini seperti rumah sendiri.")
                    ),
                    exercises = bab165Stage2Part1Exercises,
                    exercisesPart1 = bab165Stage2Part1Exercises,
                    exercisesPart2 = bab165Stage2Part2Exercises
                ),
                Lesson(
                    id = "u165_l3",
                    title = "Amanah, Perjuangan Gigih, Fakta & Beban",
                    subtitle = "Kosakata 当成, 奋斗, 否认, dan 负担",
                    grammarNote = "Mentalitas tangguh: 当成 (dàngchéng - memperlakukan sebagai), 奋斗 (fèndòu - berjuang gigih), 否认 (fǒurèn - menyangkal), 负担 (fùdān - beban/menanggung).",
                    newWords = listOf(
                        Word("w165_9", "当成", "dàngchéng", "Memperlakukan sebagai", "Kerja", "她把每一位客户的托付都当成自己的事。", "Tā bǎ měi yí wèi kèhù de tuōfù dōu dàngchéng zìjǐ de shì.", "Ia memperlakukan amanah setiap klien seperti urusannya sendiri."),
                        Word("w165_10", "奋斗", "fèndòu", "Berjuang gigih", "Kerja", "幸福的生活是靠自己双手踏实奋斗出来的。", "Xìngfú de shēnghuó shì kào zìjǐ shuāngshǒu tāshi fèndòu chūlái de.", "Kehidupan yang bahagia diraih melalui perjuangan gigih dengan kedua tangan sendiri."),
                        Word("w165_11", "否认", "fǒurèn", "Menyangkal", "Kerja", "不可否认，团队协作极大提升了项目的整体质量。", "Bùkě fǒurèn, tuánduì xiézuò jídà tíshēng le xiàngmù de zhěngtǐ zhìliàng.", "Tidak dapat disangkal, kolaborasi tim sangat meningkatkan mutu keseluruhan proyek."),
                        Word("w165_12", "负担", "fùdān", "Beban / menanggung", "Kerja / Benda", "这项助学金有效减轻了贫困家庭的经济负担。", "Zhè xiàng zhùxuéjīn yǒuxiào jiǎnqīng le pínkùn jiātíng de jīngjì fùdān.", "Bantuan pendidikan ini secara efektif meringankan beban ekonomi keluarga kurang mampu.")
                    ),
                    exercises = bab165Stage3Part1Exercises,
                    exercisesPart1 = bab165Stage3Part1Exercises,
                    exercisesPart2 = bab165Stage3Part2Exercises
                ),
                Lesson(
                    id = "u165_l4",
                    title = "Usaha Terbaik, Ketekunan, Validitas & Kesungguhan",
                    subtitle = "Kosakata 尽力, 勤奋, 无效, dan 严肃",
                    grammarNote = "Disiplin & etos kerja: 尽力 (jìnlì - berusaha sebaik mungkin), 勤奋 (qínfèn - rajin/tekun), 无效 (wúxiào - tidak berlaku), 严肃 (yánsù - serius/tegas).",
                    newWords = listOf(
                        Word("w165_13", "尽力", "jìnlì", "Berusaha sebaik mungkin", "Kerja", "只要每个人都尽力而为，我们就无怨无悔。", "Zhǐyào měi ge rén dōu jìnlì ér wéi, wǒmen jiù wúyuànwúhuǐ.", "Asalkan setiap orang berusaha sebaik mungkin, kita tidak akan pernah menyesal."),
                        Word("w165_14", "勤奋", "qínfèn", "Rajin / tekun", "Sifat", "他学习非常勤奋，每天清晨都在图书馆背诵课文。", "Tā xuéxí fēicháng qínfèn, měitiān qīngchén dōu zài túshūguǎn bèisòng kèwén.", "Ia belajar sangat tekun, setiap pagi selalu menghafal teks pelajaran di perpustakaan."),
                        Word("w165_15", "无效", "wúxiào", "Tidak berlaku / nihil", "Sifat", "这张优惠券已经过期，目前无法使用且视为无效。", "Zhè zhāng yōuhuìquàn yǐjīng guòqī, mùqián wúfǎ shǐyòng qiě shìwéi wúxiào.", "Kupon diskon ini sudah kedaluwarsa, saat ini tidak bisa dipakai dan dianggap tidak berlaku."),
                        Word("w165_16", "严肃", "yánsù", "Serius / tegas", "Sifat", "科学研究是一项严肃的工作，容不得半点马虎。", "Kēxué yánjiū shì yí xiàng yánsù de gōngzuò, róngbude bàndiǎn mǎhu.", "Penelitian ilmiah adalah pekerjaan yang serius dan tidak menoleransi sedikit pun kecerobohan.")
                    ),
                    exercises = bab165Stage4Part1Exercises,
                    exercisesPart1 = bab165Stage4Part1Exercises,
                    exercisesPart2 = bab165Stage4Part2Exercises
                ),
                Lesson(
                    id = "u165_l5",
                    title = "Tugas Bisnis, Kewajiban, Etika & Pengerahan Tenaga",
                    subtitle = "Kosakata 业务, 义务, 应当, dan 用力",
                    grammarNote = "Penutup Modul Makro 6: 业务 (yèwù - urusan bisnis/tugas), 义务 (yìwù - kewajiban/sukarela), 应当 (yīngdāng - seharusnya), 用力 (yònglì - mengerahkan tenaga).",
                    newWords = listOf(
                        Word("w165_17", "业务", "yèwù", "Urusan bisnis / tugas", "Benda", "随着国际业务迅速拓展，部门招聘了更多翻译。", "Suízhe guójì yèwù xùnsù tuòzhǎn, bùmén zhāopìn le gèng duō fānyì.", "Seiring pesatnya perluasan bisnis internasional, departemen merekrut lebih banyak penerjemah."),
                        Word("w165_18", "义务", "yìwù", "Kewajiban / sukarela", "Benda / Sifat", "保护自然环境是每一位公民共同的义务。", "Bǎohù zìrán huánjìng shì měi yí wèi gōngmín gòngtóng de yìwù.", "Melindungi lingkungan alam adalah kewajiban bersama setiap warga negara."),
                        Word("w165_19", "应当", "yīngdāng", "Seharusnya", "Kerja", "职场人应当遵守职业道德，诚实守信地完成工作。", "Zhíchǎng rén yīngdāng zūnshǒu zhíyè dàodé, chéngshí shǒuxìn de wánchéng gōngzuò.", "Para profesional seharusnya mematuhi etika kerja dan menyelesaikan tugas dengan jujur dan amanah."),
                        Word("w165_20", "用力", "yònglì", "Mengerahkan tenaga", "Kerja", "这扇木门有点儿紧，需要稍微用力推一下。", "Zhè shàn mùmén yǒudiǎnr jǐn, xūyào shāowēi yònglì tuī yíxià.", "Pintu kayu ini agak seret, perlu sedikit mengerahkan tenaga untuk mendorongnya.")
                    ),
                    exercises = bab165Stage5Part1Exercises,
                    exercisesPart1 = bab165Stage5Part1Exercises,
                    exercisesPart2 = bab165Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_166",
            unitNumber = 166,
            title = "Kota, Desa, Infrastruktur & Tata Ruang Publik",
            subtitle = "Pembuka Modul Makro 7: tata kota, gedung bertingkat, fasilitas umum, komunitas, dan pedesaan HSK 5",
            bannerTitle = "Kota & Komunitas",
            emoji = "🏙️",
            level = "Level 166 (HSK 5)",
            story = stories.getOrElse(165) { stories.first() },
            nodes = listOf(
                PathNode("u166_n1", "Kota, Langkah & Gedung", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u166_l1"),
                PathNode("u166_n2", "Cakupan, Kampung & Alun-alun", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u166_l2"),
                PathNode("u166_n3", "Luas, Mendirikan & Pembangunan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u166_l3"),
                PathNode("u166_n4", "Arsitektur, Pejalan & Wilayah", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u166_l4"),
                PathNode("u166_n5", "Komunitas, Fasilitas & Desa", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u166_l5"),
                PathNode("u166_n6", "Kuis Cerita Bab 166", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u166_l1"),
                PathNode("u166_n7", "Review & Checkpoint Bab 166", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u166_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u166_l1",
                    title = "Wilayah Kota, Bau, Tindakan & Gedung Bertingkat",
                    subtitle = "Kosakata 城区, 臭, 措施, dan 大厦",
                    grammarNote = "Tata ruang perkotaan: 城区 (chéngqū - wilayah perkotaan), 臭 (chòu - berbau tidak sedap), 措施 (cuòshī - langkah/tindakan), 大厦 (dàshà - gedung bertingkat).",
                    newWords = listOf(
                        Word("w166_1", "城区", "chéngqū", "Wilayah perkotaan", "Benda", "老城区的历史建筑得到了很好的保护。", "Lǎo chéngqū de lìshǐ jiànzhù dédào le hěn hǎo de bǎohù.", "Bangunan bersejarah di wilayah kota tua mendapatkan perlindungan yang sangat baik."),
                        Word("w166_2", "臭", "chòu", "Bau / berbau tidak sedap", "Sifat", "垃圾箱必须及时清理，否则夏天会发臭。", "Lājīxiāng bìxū jíshí qīnglǐ, fǒuzé xiàtiān huì fāchòu.", "Tempat sampah harus segera dibersihkan, kalau tidak akan berbau saat musim panas."),
                        Word("w166_3", "措施", "cuòshī", "Langkah / tindakan", "Benda", "市政府采取了有效措施来缓解交通拥堵。", "Shì zhèngfǔ cǎiqǔ le yǒuxiào cuòshī lái huǎnjiě jiāotōng yōngdǔ.", "Pemerintah kota mengambil langkah efektif untuk mengurai kemacetan lalu lintas."),
                        Word("w166_4", "大厦", "dàshà", "Gedung bertingkat", "Benda", "市中心新建的商业大厦高达六十层。", "Shìzhōngxīn xīnjiàn de shāngyè dàshà gāodá liùshí céng.", "Gedung komersial bertingkat yang baru dibangun di pusat kota mencapai enam puluh lantai.")
                    ),
                    exercises = bab166Stage1Part1Exercises,
                    exercisesPart1 = bab166Stage1Part1Exercises,
                    exercisesPart2 = bab166Stage1Part2Exercises
                ),
                Lesson(
                    id = "u166_l2",
                    title = "Sendirian, Cakupan, Kampung Halaman & Alun-alun",
                    subtitle = "Kosakata 单独, 范围, 故乡, dan 广场",
                    grammarNote = "Ruang & lingkungan: 单独 (dāndú - sendirian/terpisah), 范围 (fànwéi - cakupan/jangkauan), 故乡 (gùxiāng - kampung halaman), 广场 (guǎngchǎng - alun-alun).",
                    newWords = listOf(
                        Word("w166_5", "单独", "dāndú", "Sendirian / terpisah", "Keterangan", "这座住宅小区为居民设置了单独的健身区。", "Zhè zuò zhùzhái xiǎoqū wèi jūmín shèzhì le dāndú de jiànshēnqū.", "Kompleks perumahan ini menyediakan area kebugaran terpisah bagi warga."),
                        Word("w166_6", "范围", "fànwéi", "Cakupan / jangkauan", "Benda", "这趟免费接驳车的服务范围覆盖整个城区。", "Zhè tàng miǎnfèi jiēbóchē de fúwù fànwéi fùgài zhěnggè chéngqū.", "Jangkauan layanan bus antar-jemput gratis ini mencakup seluruh wilayah perkotaan."),
                        Word("w166_7", "故乡", "gùxiāng", "Kampung halaman", "Benda", "无论走到哪里，我都深深思念着我的故乡。", "Wúlùn zǒu dào nǎlǐ, wǒ dōu shēnshēn sīniàn zhe wǒ de gùxiāng.", "Ke mana pun saya pergi, saya selalu sangat merindukan kampung halaman saya."),
                        Word("w166_8", "广场", "guǎngchǎng", "Alun-alun / lapangan", "Benda", "每到傍晚，许多市民在文化广场散步锻炼。", "Měi dào bàngwǎn, xǔduō shìmín zài wénhuà guǎngchǎng sànbù duànliàn.", "Setiap menjelang senja, banyak warga berjalan santai dan berolahraga di alun-alun budaya.")
                    ),
                    exercises = bab166Stage2Part1Exercises,
                    exercisesPart1 = bab166Stage2Part1Exercises,
                    exercisesPart2 = bab166Stage2Part2Exercises
                ),
                Lesson(
                    id = "u166_l3",
                    title = "Luas, Membangun, Mendirikan & Pembangunan",
                    subtitle = "Kosakata 广泛, 建, 建立, dan 建设",
                    grammarNote = "Pembangunan infrastruktur: 广泛 (guǎngfàn - luas/meluas), 建 (jiàn - membangun), 建立 (jiànlì - mendirikan/membangun), 建设 (jiànshè - pembangunan).",
                    newWords = listOf(
                        Word("w166_9", "广泛", "guǎngfàn", "Luas / meluas", "Sifat", "绿色能源在现代城市中得到了广泛的应用。", "Lǜsè néngyuán zài xiàndài chéngshì zhōng dédào le guǎngfàn de yìngyòng.", "Energi hijau telah diterapkan secara luas di kota-kota modern."),
                        Word("w166_10", "建", "jiàn", "Membangun", "Kerja", "河岸边计划今年新建一座步行桥。", "Hé'àn biān jìhuà jīnnián xīnjiàn yí zuò bùxíngqiáo.", "Di tepi sungai direncanakan membangun sebuah jembatan pejalan kaki baru tahun ini."),
                        Word("w166_11", "建立", "jiànlì", "Mendirikan / membangun", "Kerja", "社区建立了一套完善的垃圾分类制度。", "Shèqū jiànlì le yí tào wánshàn de lājī fēnlèi zhìdù.", "Komunitas telah membangun sistem pemilahan sampah yang lengkap."),
                        Word("w166_12", "建设", "jiànshè", "Pembangunan", "Kerja / Benda", "加强基础设施建设能够提升居民的幸福感。", "Jiāqiáng jīchǔ shèshī jiànshè nénggòu tíshēng jūmín de xìngfúgǎn.", "Memperkuat pembangunan infrastruktur dapat meningkatkan rasa bahagia warga.")
                    ),
                    exercises = bab166Stage3Part1Exercises,
                    exercisesPart1 = bab166Stage3Part1Exercises,
                    exercisesPart2 = bab166Stage3Part2Exercises
                ),
                Lesson(
                    id = "u166_l4",
                    title = "Arsitektur, Pejalan Kaki, Tersesat & Wilayah",
                    subtitle = "Kosakata 建筑, 路人, 迷路, dan 区域",
                    grammarNote = "Navigasi kota: 建筑 (jiànzhù - arsitektur/bangunan), 路人 (lùrén - pejalan kaki), 迷路 (mílù - tersesat), 区域 (qūyù - wilayah/zona).",
                    newWords = listOf(
                        Word("w166_13", "建筑", "jiànzhù", "Arsitektur / bangunan", "Benda", "这座博物馆的建筑风格融合了传统与现代元素。", "Zhè zuò bówùguǎn de jiànzhù fēnggé rónghé le chuántǒng yǔ xiàndài yuánsù.", "Gaya arsitektur museum ini memadukan unsur tradisional dan modern."),
                        Word("w166_14", "路人", "lùrén", "Pejalan kaki", "Benda", "热心的路人帮我指出了前往地铁站的方向。", "Rèxīn de lùrén bāng wǒ zhǐchū le qiánwǎng dìtiězhàn de fāngxiàng.", "Pejalan kaki yang ramah membantu menunjukkan arah menuju stasiun kereta bawah tanah."),
                        Word("w166_15", "迷路", "mílù", "Tersesat", "Kerja", "老街的小巷很多，第一次来的游客容易迷路。", "Lǎojiē de xiǎoxiàng hěn duō, dì yī cì lái de yóukè róngyì mílù.", "Gang-gang kecil di jalan tua sangat banyak, wisatawan yang baru datang mudah tersesat."),
                        Word("w166_16", "区域", "qūyù", "Wilayah / zona", "Benda", "医院周边区域全天禁止车辆鸣笛。", "Yīyuàn zhōubiān qūyù quántiān jìnzhǐ chēliàng míngdí.", "Zona sekitar rumah sakit melarang kendaraan membunyikan klakson sepanjang hari.")
                    ),
                    exercises = bab166Stage4Part1Exercises,
                    exercisesPart1 = bab166Stage4Part1Exercises,
                    exercisesPart2 = bab166Stage4Part2Exercises
                ),
                Lesson(
                    id = "u166_l5",
                    title = "Komunitas, Fasilitas Umum, Desa & Pedesaan",
                    subtitle = "Kosakata 社区, 设施, 乡, dan 乡村",
                    grammarNote = "Kehidupan komunitas & desa: 社区 (shèqū - komunitas), 设施 (shèshī - fasilitas), 乡 (xiāng - desa/kampung), 乡村 (xiāngcūn - pedesaan).",
                    newWords = listOf(
                        Word("w166_17", "社区", "shèqū", "Komunitas / lingkungan", "Benda", "社区中心经常组织邻里互助和文化讲座。", "Shèqū zhōngxīn jīngcháng zǔzhī línlǐ hùzhù hé wénhuà jiǎngzuò.", "Pusat komunitas sering menyelenggarakan kegiatan saling membantu antar-tetangga dan kuliah budaya."),
                        Word("w166_18", "设施", "shèshī", "Fasilitas", "Benda", "公园里的公共体育设施免费向市民开放。", "Gōngyuán lǐ de gōnggòng tǐyù shèshī miǎnfèi xiàng shìmín kāifàng.", "Fasilitas olahraga umum di taman dibuka gratis untuk warga."),
                        Word("w166_19", "乡", "xiāng", "Desa / kampung", "Benda", "春节期间，在外打拼的年轻人纷纷返乡团聚。", "Chūnjié qījiān, zàiwài dǎpīn de niánqīngrén fēnfēn fǎnxiāng tuánjù.", "Selama Tahun Baru Imlek, anak muda yang merantau berbondong-bondong pulang kampung berkumpul."),
                        Word("w166_20", "乡村", "xiāngcūn", "Pedesaan", "Benda", "随着道路修通，这片美丽乡村的旅游业蓬勃发展。", "Suízhe dàolù xiūtōng, zhè piàn měilì xiāngcūn de lǚyóuyè péngbó fāzhǎn.", "Seiring terhubungnya jalan, pariwisata di kawasan pedesaan indah ini berkembang pesat.")
                    ),
                    exercises = bab166Stage5Part1Exercises,
                    exercisesPart1 = bab166Stage5Part1Exercises,
                    exercisesPart2 = bab166Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_167",
            unitNumber = 167,
            title = "Transportasi, Lalu Lintas & Perjalanan Jauh",
            subtitle = "Berjalan kaki, kendaraan, pilot, kereta api, rute, jadwal perjalanan, dan transportasi HSK 5",
            bannerTitle = "Transportasi & Rute",
            emoji = "🚄",
            level = "Level 167 (HSK 5)",
            story = stories.getOrElse(166) { stories.first() },
            nodes = listOf(
                PathNode("u167_n1", "Jalan Kaki, Kendaraan & Terbang", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u167_l1"),
                PathNode("u167_n2", "Pilot, Mengemudi & Kereta Api", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u167_l2"),
                PathNode("u167_n3", "Rute, Biro Wisata & Rel Kereta", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u167_l3"),
                PathNode("u167_n4", "Berjaga-jaga, Jalur & Jadwal", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u167_l4"),
                PathNode("u167_n5", "Berjalan, Logistik & Daring", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u167_l5"),
                PathNode("u167_n6", "Kuis Cerita Bab 167", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u167_l1"),
                PathNode("u167_n7", "Review & Checkpoint Bab 167", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u167_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u167_l1",
                    title = "Jalan Kaki, Kendaraan, Pemilik Mobil & Penerbangan",
                    subtitle = "Kosakata 步行, 车辆, 车主, dan 飞行",
                    grammarNote = "Mobilitas modern: 步行 (bùxíng - berjalan kaki), 车辆 (chēliàng - kendaraan), 车主 (chēzhǔ - pemilik kendaraan), 飞行 (fēixíng - terbang/penerbangan).",
                    newWords = listOf(
                        Word("w167_1", "步行", "bùxíng", "Berjalan kaki", "Kerja", "从这里到地铁站步行只要十分钟。", "Cóng zhèlǐ dào dìtiězhàn bùxíng zhǐyào shí fēnzhōng.", "Dari sini ke stasiun kereta bawah tanah hanya butuh sepuluh menit berjalan kaki."),
                        Word("w167_2", "车辆", "chēliàng", "Kendaraan", "Benda", "早高峰期间这条路上的车辆非常多。", "Zǎo gāofēng qījiān zhè tiáo lùshang de chēliàng fēicháng duō.", "Selama jam sibuk pagi, kendaraan di jalan ini sangat banyak."),
                        Word("w167_3", "车主", "chēzhǔ", "Pemilik kendaraan", "Benda", "请那位白色汽车的车主马上移一下车。", "Qǐng nà wèi báisè qìchē de chēzhǔ mǎshàng yí yíxià chē.", "Mohon pemilik mobil putih itu segera memindahkan kendaraannya."),
                        Word("w167_4", "飞行", "fēixíng", "Terbang / penerbangan", "Kerja", "这架飞机已经平稳飞行了三个小时。", "Zhè jià fēijī yǐjīng píngwěn fēixíng le sān gè xiǎoshí.", "Pesawat ini sudah terbang dengan stabil selama tiga jam.")
                    ),
                    exercises = bab167Stage1Part1Exercises,
                    exercisesPart1 = bab167Stage1Part1Exercises,
                    exercisesPart2 = bab167Stage1Part2Exercises
                ),
                Lesson(
                    id = "u167_l2",
                    title = "Pilot, Mengemudi, Lebih Lanjut & Kereta Api",
                    subtitle = "Kosakata 飞行员, 驾驶, 进一步, dan 列车",
                    grammarNote = "Keselamatan transportasi: 飞行员 (fēixíngyuán - pilot), 驾驶 (jiàshǐ - mengemudi), 进一步 (jìnyíbù - lebih lanjut), 列车 (lièchē - kereta api).",
                    newWords = listOf(
                        Word("w167_5", "飞行员", "fēixíngyuán", "Pilot", "Benda", "他从小的梦想就是成为一名优秀的飞行员。", "Tā cóngxiǎo de mèngxiǎng jiùshì chéngwéi yì míng yōuxiù de fēixíngyuán.", "Impiannya sejak kecil adalah menjadi seorang pilot yang hebat."),
                        Word("w167_6", "驾驶", "jiàshǐ", "Mengemudi", "Kerja", "疲劳驾驶是非常危险的行为，必须严禁。", "Píláo jiàshǐ shì fēicháng wēixiǎn de xíngwéi, bìxū yánjìn.", "Mengemudi dalam keadaan lelah adalah perilaku yang sangat berbahaya dan harus dilarang keras."),
                        Word("w167_7", "进一步", "jìnyíbù", "Lebih lanjut", "Keterangan", "我们需要进一步完善城市的交通网络。", "Wǒmen xūyào jìnyíbù wánshàn chéngshì de jiāotōng wǎngluò.", "Kita perlu menyempurnakan jaringan transportasi kota lebih lanjut."),
                        Word("w167_8", "列车", "lièchē", "Kereta api", "Benda", "开往上海的高速列车马上就要发车了。", "Kāiwǎng Shànghǎi de gāosù lièchē mǎshàng jiù yào fāchē le.", "Kereta api cepat tujuan Shanghai akan segera berangkat.")
                    ),
                    exercises = bab167Stage2Part1Exercises,
                    exercisesPart1 = bab167Stage2Part1Exercises,
                    exercisesPart2 = bab167Stage2Part2Exercises
                ),
                Lesson(
                    id = "u167_l3",
                    title = "Rute, Biro Perjalanan, Input Data & Rel Kereta",
                    subtitle = "Kosakata 路线, 旅行社, 输入, dan 铁路",
                    grammarNote = "Perencanaan perjalanan: 路线 (lùxiàn - rute/jalur), 旅行社 (lǚxíngshè - biro perjalanan), 输入 (shūrù - memasukkan/input), 铁路 (tiělù - rel kereta api).",
                    newWords = listOf(
                        Word("w167_9", "路线", "lùxiàn", "Rute / jalur", "Benda", "出发前我们在地图上规划了最佳路线。", "Chūfā qián wǒmen zài dìtú shàng guīhuà le zuìjiā lùxiàn.", "Sebelum berangkat, kami merencanakan rute terbaik di peta."),
                        Word("w167_10", "旅行社", "lǚxíngshè", "Biro perjalanan", "Benda", "这家旅行社的服务热情周到，口碑很好。", "Zhè jiā lǚxíngshè de fúwù rèqíng zhōudào, kǒubēi hěn hǎo.", "Pelayanan biro perjalanan ini ramah dan teliti, reputasinya sangat baik."),
                        Word("w167_11", "输入", "shūrù", "Memasukkan / input", "Kerja", "请在导航软件中输入目的地的地址。", "Qǐng zài dǎoháng ruǎnjiàn zhōng shūrù mùdìdì de dìzhǐ.", "Silakan masukkan alamat tujuan di aplikasi navigasi."),
                        Word("w167_12", "铁路", "tiělù", "Rel kereta api", "Benda", "这条新建的高速铁路缩短了两地的距离。", "Zhè tiáo xīn jiàn de gāosù tiělù suōduǎn le liǎng dì de jùlí.", "Jalur rel kereta cepat yang baru dibangun ini memperpendek jarak kedua daerah.")
                    ),
                    exercises = bab167Stage3Part1Exercises,
                    exercisesPart1 = bab167Stage3Part1Exercises,
                    exercisesPart2 = bab167Stage3Part2Exercises
                ),
                Lesson(
                    id = "u167_l4",
                    title = "Berjaga-jaga, Jalur, Jadwal Perjalanan & Melaju",
                    subtitle = "Kosakata 万一, 线路, 行程, dan 行驶",
                    grammarNote = "Antisipasi & jadwal: 万一 (wànyī - kalau-kalau), 线路 (xiànlù - jalur/lintasan), 行程 (xíngchéng - jadwal perjalanan), 行驶 (xíngshǐ - melaju/berkendara).",
                    newWords = listOf(
                        Word("w167_13", "万一", "wànyī", "Kalau-kalau / berjaga-jaga", "Hubung", "带上雨伞吧，万一下午突然下雨呢。", "Dài shàng yǔsǎn ba, wànyī xiàwǔ tūrán xiàyǔ ne.", "Bawalah payung, kalau-kalau sore nanti tiba-tiba hujan."),
                        Word("w167_14", "线路", "xiànlù", "Jalur / lintasan", "Benda", "这条公交线路经过火车站和市中心。", "Zhè tiáo gōngjiāo xiànlù jīngguò huǒchēzhàn hé shìzhōngxīn.", "Jalur bus kota ini melewati stasiun kereta api dan pusat kota."),
                        Word("w167_15", "行程", "xíngchéng", "Jadwal perjalanan", "Benda", "因为航班延误，我们不得不调整后续行程。", "Yīnwèi hángbān yánwù, wǒmen bùdébù tiáozhěng hòuxù xíngchéng.", "Karena penerbangan tertunda, kami terpaksa menyesuaikan jadwal perjalanan berikutnya."),
                        Word("w167_16", "行驶", "xíngshǐ", "Melaju / berkendara", "Kerja", "汽车在宽阔的高速公路上平稳行驶。", "Qìchē zài kuānkuò de gāosù gōnglù shàng píngwěn xíngshǐ.", "Mobil melaju dengan stabil di atas jalan tol yang lebar.")
                    ),
                    exercises = bab167Stage4Part1Exercises,
                    exercisesPart1 = bab167Stage4Part1Exercises,
                    exercisesPart2 = bab167Stage4Part2Exercises
                ),
                Lesson(
                    id = "u167_l5",
                    title = "Berjalan, Mengangkut, Transportasi & Daring",
                    subtitle = "Kosakata 行走, 运, 运输, dan 在线",
                    grammarNote = "Logistik & layanan daring: 行走 (xíngzǒu - berjalan), 运 (yùn - mengangkut), 运输 (yùnshū - transportasi/pengangkutan), 在线 (zàixiàn - daring/online).",
                    newWords = listOf(
                        Word("w167_17", "行走", "xíngzǒu", "Berjalan", "Kerja", "大雪过后路面很滑，行走时要格外小心。", "Dàxuě guòhòu lùmiàn hěn huá, xíngzǒu shí yào géwài xiǎoxīn.", "Setelah salju lebat, permukaan jalan sangat licin; berhati-hatilah saat berjalan."),
                        Word("w167_18", "运", "yùn", "Mengangkut", "Kerja", "这批救援物资已经连夜运往灾区。", "Zhè pī jiùyuán wùzī yǐjīng liányè yùn wǎng zāiqū.", "Pasokan bantuan ini telah diangkut sepanjang malam menuju daerah bencana."),
                        Word("w167_19", "运输", "yùnshū", "Transportasi / pengangkutan", "Kerja / Benda", "冷链运输保证了新鲜食材的品质安全。", "Lěngliàn yùnshū bǎozhèng le xīnxiān shícái de pǐnzhì ānquán.", "Pengangkutan rantai dingin menjamin keamanan kualitas bahan makanan segar."),
                        Word("w167_20", "在线", "zàixiàn", "Daring / online", "Sifat", "现在买火车票非常方便，直接在线选座就行。", "Xiànzài mǎi huǒchēpiào fēicháng fāngbiàn, zhíjiē zàixiàn xuǎnzuò jiùxíng.", "Sekarang membeli tiket kereta sangat praktis, cukup pilih kursi secara daring.")
                    ),
                    exercises = bab167Stage5Part1Exercises,
                    exercisesPart1 = bab167Stage5Part1Exercises,
                    exercisesPart2 = bab167Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_168",
            unitNumber = 168,
            title = "Hukum, Peraturan, Hak & Keadilan Sosial",
            subtitle = "Lapor polisi, pengadilan, keadilan, aturan, legalitas, wewenang, dan hak warga HSK 5",
            bannerTitle = "Hukum & Keadilan",
            emoji = "⚖️",
            level = "Level 168 (HSK 5)",
            story = stories.getOrElse(167) { stories.first() },
            nodes = listOf(
                PathNode("u168_n1", "Lapor Polisi, Kru & Mendesak", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u168_l1"),
                PathNode("u168_n2", "Denda, Pengadilan & Prinsip", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u168_l2"),
                PathNode("u168_n3", "Keadilan, Pola, Skala & Aturan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u168_l3"),
                PathNode("u168_n4", "Legalitas & Kantor Polisi", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u168_l4"),
                PathNode("u168_n5", "Wewenang, Hak & Anti-Pelanggaran", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u168_l5"),
                PathNode("u168_n6", "Kuis Cerita Bab 168", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u168_l1"),
                PathNode("u168_n7", "Review & Checkpoint Bab 168", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u168_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u168_l1",
                    title = "Lapor Polisi, Petugas Kru, Dahulu & Mendesak",
                    subtitle = "Kosakata 报警, 乘务员, 从前, dan 催",
                    grammarNote = "Ketertiban & pelaporan: 报警 (bàojǐng - melapor ke polisi), 乘务员 (chéngwùyuán - pramugara/kru), 从前 (cóngqián - dahulu), 催 (cuī - mendesak/menagih).",
                    newWords = listOf(
                        Word("w168_1", "报警", "bàojǐng", "Melapor ke polisi", "Kerja", "发现钱包被偷后，他立刻拨打电话报警。", "Fāxiàn qiánbāo bèi tōu hòu, tā lìkè bōdǎ diànhuà bàojǐng.", "Setelah menyadari dompetnya dicuri, ia segera menelepon untuk melapor ke polisi."),
                        Word("w168_2", "乘务员", "chéngwùyuán", "Pramugara / kru", "Benda", "列车上的乘务员耐心地解答了乘客的问题。", "Lièchē shàng de chéngwùyuán nàixīn de jiědá le chéngkè de wèntí.", "Petugas di dalam kereta dengan sabar menjawab pertanyaan penumpang."),
                        Word("w168_3", "从前", "cóngqián", "Dahulu / sebelumnya", "Waktu", "从前这里是一片荒地，如今变成了公园。", "Cóngqián zhèlǐ shì yí piàn huāngdì, rújīn biànchéng le gōngyuán.", "Dahulu tempat ini adalah tanah kosong, kini telah berubah menjadi taman."),
                        Word("w168_4", "催", "cuī", "Mendesak / menagih", "Kerja", "别催了，我正在认真核对合同条款。", "Bié cuī le, wǒ zhèngzài rènzhēn héduì hétong tiáokuǎn.", "Jangan mendesak lagi, saya sedang memeriksa pasal kontrak dengan teliti.")
                    ),
                    exercises = bab168Stage1Part1Exercises,
                    exercisesPart1 = bab168Stage1Part1Exercises,
                    exercisesPart2 = bab168Stage1Part2Exercises
                ),
                Lesson(
                    id = "u168_l2",
                    title = "Denda, Pengadilan, Bagaimanapun & Seolah-olah",
                    subtitle = "Kosakata 罚, 法院, 反正, dan 仿佛",
                    grammarNote = "Proses hukum & ungkapan: 罚 (fá - menghukum/mendenda), 法院 (fǎyuàn - pengadilan), 反正 (fǎnzhèng - bagaimanapun juga), 仿佛 (fǎngfú - seolah-olah).",
                    newWords = listOf(
                        Word("w168_5", "罚", "fá", "Menghukum / mendenda", "Kerja", "因为违规停车，他被交警罚了两百元。", "Yīnwèi wéiguī tíngchē, tā bèi jiāojǐng fá le liǎngbǎi yuán.", "Karena parkir sembarangan, ia didenda dua ratus yuan oleh polisi lalu lintas."),
                        Word("w168_6", "法院", "fǎyuàn", "Pengadilan", "Benda", "法院根据充分的证据做出了公正判决。", "Fǎyuàn gēnjù chōngfèn de zhèngjù zuòchū le gōngzhèng pànjué.", "Pengadilan menjatuhkan putusan yang adil berdasarkan bukti yang cukup."),
                        Word("w168_7", "反正", "fǎnzhèng", "Bagaimanapun juga", "Keterangan", "反正明天是周末，我们今天可以多聊一会儿。", "Fǎnzhèng míngtiān shì zhōumò, wǒmen jīntiān kěyǐ duō liáo yíhuìr.", "Bagaimanapun juga besok adalah akhir pekan, hari ini kita bisa mengobrol lebih lama."),
                        Word("w168_8", "仿佛", "fǎngfú", "Seolah-olah", "Keterangan", "走进这座古城，仿佛回到了几百年前。", "Zǒu jìn zhè zuò gǔchéng, fǎngfú huídào le jǐbǎi nián qián.", "Melangkah masuk ke kota kuno ini terasa seolah-olah kembali ke ratusan tahun silam.")
                    ),
                    exercises = bab168Stage2Part1Exercises,
                    exercisesPart1 = bab168Stage2Part1Exercises,
                    exercisesPart2 = bab168Stage2Part2Exercises
                ),
                Lesson(
                    id = "u168_l3",
                    title = "Adil, Pola Teratur, Skala & Peraturan",
                    subtitle = "Kosakata 公平, 规律, 规模, dan 规则",
                    grammarNote = "Keadilan & tata tertib: 公平 (gōngpíng - adil), 规律 (guīlǜ - pola teratur/hukum alam), 规模 (guīmó - skala/ukuran), 规则 (guīzé - aturan/peraturan).",
                    newWords = listOf(
                        Word("w168_9", "公平", "gōngpíng", "Adil", "Sifat", "这场比赛的评分标准对每位选手都很公平。", "Zhè chǎng bǐsài de píngfēn biāozhǔn duì měi wèi xuǎnshǒu dōu hěn gōngpíng.", "Standar penilaian kompetisi ini sangat adil bagi setiap peserta."),
                        Word("w168_10", "规律", "guīlǜ", "Pola teratur / hukum alam", "Benda / Sifat", "保持规律的作息习惯有助于提高工作效率。", "Bǎochí guīlǜ de zuòxī xíguàn yǒuzhùyú tígāo gōngzuò xiàolǜ.", "Menjaga kebiasaan jadwal istirahat yang teratur membantu meningkatkan efisiensi kerja."),
                        Word("w168_11", "规模", "guīmó", "Skala / ukuran", "Benda", "经过五年发展，这家企业的规模扩大了一倍。", "Jīngguò wǔ nián fāzhǎn, zhè jiā qǐyè de guīmó kuòdà le yí bèi.", "Setelah lima tahun berkembang, skala perusahaan ini bertambah dua kali lipat."),
                        Word("w168_12", "规则", "guīzé", "Aturan / peraturan", "Benda", "无论是谁，在公共场所都必须遵守规则。", "Wúlùnshì shéi, zài gōnggòng chǎngsuǒ dōu bìxū zūnshǒu guīzé.", "Siapa pun orangnya, di tempat umum wajib mematuhi peraturan.")
                    ),
                    exercises = bab168Stage3Part1Exercises,
                    exercisesPart1 = bab168Stage3Part1Exercises,
                    exercisesPart2 = bab168Stage3Part2Exercises
                ),
                Lesson(
                    id = "u168_l4",
                    title = "Sah, Tidak Ada Cara, Kantor Polisi & Bertemu Kebetulan",
                    subtitle = "Kosakata 合法, 没法儿, 派出所, dan 碰见",
                    grammarNote = "Perlindungan hukum: 合法 (héfǎ - sah/legal), 没法儿 (méifǎr - tidak ada cara), 派出所 (pàichūsuǒ - kantor polisi setempat), 碰见 (pèngjiàn - bertemu kebetulan).",
                    newWords = listOf(
                        Word("w168_13", "合法", "héfǎ", "Sah / legal", "Sifat", "每个公民的合法权益都受法律保护。", "Měigè gōngmín de héfǎ quányì dōu shòu fǎlǜ bǎohù.", "Hak dan kepentingan sah setiap warga negara dilindungi oleh hukum."),
                        Word("w168_14", "没法儿", "méifǎr", "Tidak ada cara", "Kerja", "雨下得太大了，我们实在没法儿出门。", "Yǔ xià de tài dà le, wǒmen shízài méifǎr chūmén.", "Hujan turun terlalu deras, kami sungguh tidak ada cara untuk keluar rumah."),
                        Word("w168_15", "派出所", "pàichūsuǒ", "Kantor polisi setempat", "Benda", "丢失身份证后，必须尽快去派出所补办。", "Diūshī shēnfènzhèng hòu, bìxū jǐnkuài qù pàichūsuǒ bǔbàn.", "Setelah kehilangan kartu identitas, harus segera pergi ke kantor polisi setempat untuk mengurus penggantinya."),
                        Word("w168_16", "碰见", "pèngjiàn", "Bertemu kebetulan", "Kerja", "真巧，我在书店门口碰见了大学同学。", "Zhēn qiǎo, wǒ zài shūdiàn ménkǒu pèngjiàn le dàxué tóngxué.", "Sungguh kebetulan, saya bertemu teman kuliah di depan pintu toko buku.")
                    ),
                    exercises = bab168Stage4Part1Exercises,
                    exercisesPart1 = bab168Stage4Part1Exercises,
                    exercisesPart2 = bab168Stage4Part2Exercises
                ),
                Lesson(
                    id = "u168_l5",
                    title = "Wewenang, Hak, Melanggar Hukum & Sebagaimana",
                    subtitle = "Kosakata 权, 权利, 违法, dan 正如",
                    grammarNote = "Hak & kepatuhan hukum: 权 (quán - wewenang/kekuasaan), 权利 (quánlì - hak), 违法 (wéifǎ - melanggar hukum), 正如 (zhèngrú - sebagaimana/persis seperti).",
                    newWords = listOf(
                        Word("w168_17", "权", "quán", "Wewenang / kekuasaan", "Benda", "任何人都无权随意侵犯他人的隐私。", "Rènhé rén dōu wú quán suíyì qīnfàn tārén de yǐnsī.", "Tidak seorang pun berwenang melanggar privasi orang lain sembarangan."),
                        Word("w168_18", "权利", "quánlì", "Hak", "Benda", "我们在享受权利的同时，也要履行义务。", "Wǒmen zài xiǎngshòu quánlì de tóngshí, yě yào lǚxíng yìwù.", "Di saat menikmati hak, kita juga harus menjalankan kewajiban."),
                        Word("w168_19", "违法", "wéifǎ", "Melanggar hukum", "Kerja", "任何违法行为都必将受到法律的严惩。", "Rènhé wéifǎ xíngwéi dōu bìjiāng shòudào fǎlǜ de yánchéng.", "Setiap tindakan melanggar hukum pasti akan menerima hukuman tegas dari undang-undang."),
                        Word("w168_20", "正如", "zhèngrú", "Sebagaimana / persis", "Hubung", "正如大家所料，这项新政策很快见效了。", "Zhèngrú dàjiā suǒ liào, zhè xiàng xīn zhèngcè hěn kuài jiànxiào le.", "Sebagaimana diperkirakan semua orang, kebijakan baru ini segera membuahkan hasil.")
                    ),
                    exercises = bab168Stage5Part1Exercises,
                    exercisesPart1 = bab168Stage5Part1Exercises,
                    exercisesPart2 = bab168Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_169",
            unitNumber = 169,
            title = "Pemerintahan, Kebijakan & Layanan Publik",
            subtitle = "Masyarakat umum, reformasi, perbaikan layanan, PNS, berbagi, warga kota, dan pemerintah HSK 5",
            bannerTitle = "Kebijakan & Publik",
            emoji = "🏛️",
            level = "Level 169 (HSK 5)",
            story = stories.getOrElse(168) { stories.first() },
            nodes = listOf(
                PathNode("u169_n1", "Publik, Berkah & Reformasi", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u169_l1"),
                PathNode("u169_n2", "Perbaikan, Koreksi & Bangun", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u169_l2"),
                PathNode("u169_n3", "Pengumuman, PNS & Berbagi", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u169_l3"),
                PathNode("u169_n4", "Segera, Keluarga & Rakyat", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u169_l4"),
                PathNode("u169_n5", "Warga, Revisi & Pemerintahan", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u169_l5"),
                PathNode("u169_n6", "Kuis Cerita Bab 169", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u169_l1"),
                PathNode("u169_n7", "Review & Checkpoint Bab 169", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u169_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u169_l1",
                    title = "Masyarakat Umum, Tomat, Berkah & Reformasi",
                    subtitle = "Kosakata 大众, 番茄, 福, dan 改革",
                    grammarNote = "Layanan publik & pembaruan: 大众 (dàzhòng - masyarakat umum/publik), 番茄 (fānqié - tomat), 福 (fú - berkah), 改革 (gǎigé - reformasi).",
                    newWords = listOf(
                        Word("w169_1", "大众", "dàzhòng", "Masyarakat umum / publik", "Benda", "这项便民服务受到了社会大众的普遍欢迎。", "Zhè xiàng biànmín fúwù shòudào le shèhuì dàzhòng de pǔbiàn huānyíng.", "Layanan publik yang praktis ini mendapat sambutan luas dari masyarakat umum."),
                        Word("w169_2", "番茄", "fānqié", "Tomat", "Benda", "市场上的新鲜番茄富含维生素，非常营养。", "Shìchǎng shàng de xīnxiān fānqié fùhán wéishēngsù, fēicháng yíngyǎng.", "Tomat segar di pasar kaya akan vitamin dan sangat bergizi."),
                        Word("w169_3", "福", "fú", "Berkah / keberuntungan", "Benda", "春节时家家户户都会在门上贴福字。", "Chūnjié shí jiājiāhùhù dōu huì zài mén shàng tiē fú zì.", "Saat Tahun Baru Imlek, setiap rumah akan menempelkan aksara berkah di pintu."),
                        Word("w169_4", "改革", "gǎigé", "Reformasi / pembaruan", "Kerja / Benda", "持续推进制度改革激发了社会的创新活力。", "Chíxù tuījìn zhìdù gǎigé jīfā le shèhuì de chuàngxīn huólì.", "Terus mendorong reformasi sistem telah membangkitkan semangat inovasi masyarakat.")
                    ),
                    exercises = bab169Stage1Part1Exercises,
                    exercisesPart1 = bab169Stage1Part1Exercises,
                    exercisesPart2 = bab169Stage1Part2Exercises
                ),
                Lesson(
                    id = "u169_l2",
                    title = "Menyempurnakan, Memperbaiki Kondisi, Mengoreksi & Membangun",
                    subtitle = "Kosakata 改进, 改善, 改正, dan 盖",
                    grammarNote = "Tiga variasi perbaikan (改): 改进 (gǎijìn - menyempurnakan metode), 改善 (gǎishàn - memperbaiki kondisi), 改正 (gǎizhèng - mengoreksi kesalahan), dan 盖 (gài - tutup/cap/membangun).",
                    newWords = listOf(
                        Word("w169_5", "改进", "gǎijìn", "Menyempurnakan", "Kerja", "我们根据市民的建议不断改进工作方法。", "Wǒmen gēnjù shìmín de jiànyì búduàn gǎijìn gōngzuò fāngfǎ.", "Kami terus menyempurnakan metode kerja berdasarkan saran para warga."),
                        Word("w169_6", "改善", "gǎishàn", "Memperbaiki kondisi", "Kerja", "这项工程显著改善了当地的饮水条件。", "Zhè xiàng gōngchéng xiǎnzhù gǎishàn le dāngdì de yǐnshuǐ tiáojiàn.", "Proyek ini secara signifikan memperbaiki kondisi air minum setempat."),
                        Word("w169_7", "改正", "gǎizhèng", "Mengoreksi / membetulkan", "Kerja", "发现错误并及时改正，才能不断进步。", "Fāxiàn cuòwù bìng jíshí gǎizhèng, cáinéng búduàn jìnbù.", "Menyadari kesalahan dan segera mengoreksinya baru bisa terus berkembang."),
                        Word("w169_8", "盖", "gài", "Tutup / membangun", "Kerja / Benda", "这份申请表需要盖部门公章才有效。", "Zhè fèn shēnqǐngbiǎo xūyào gài bùmén gōngzhāng cái yǒuxiào.", "Formulir permohonan ini harus dibubuhi cap resmi departemen baru berlaku.")
                    ),
                    exercises = bab169Stage2Part1Exercises,
                    exercisesPart1 = bab169Stage2Part1Exercises,
                    exercisesPart2 = bab169Stage2Part2Exercises
                ),
                Lesson(
                    id = "u169_l3",
                    title = "Mengumumkan Resmi, PNS, Apartemen & Berbagi Bersama",
                    subtitle = "Kosakata 公布, 公务员, 公寓, dan 共享",
                    grammarNote = "Keterbukaan publik: 公布 (gōngbù - mengumumkan resmi), 公务员 (gōngwùyuán - pegawai negeri sipil), 公寓 (gōngyù - apartemen), 共享 (gòngxiǎng - berbagi bersama).",
                    newWords = listOf(
                        Word("w169_9", "公布", "gōngbù", "Mengumumkan resmi", "Kerja", "官方网站已经公布了今年的考试成绩。", "Guānfāng wǎngzhàn yǐjīng gōngbù le jīnnián de kǎoshì chéngjì.", "Situs web resmi telah mengumumkan hasil ujian tahun ini."),
                        Word("w169_10", "公务员", "gōngwùyuán", "Pegawai negeri sipil", "Benda", "作为一名公务员，应当诚心诚意为群众服务。", "Zuòwéi yì míng gōngwùyuán, yīngdāng chéngxīnchéngyì wèi qúnzhòng fúwù.", "Sebagai seorang pegawai negeri sipil, seharusnya melayani masyarakat dengan sepenuh hati."),
                        Word("w169_11", "公寓", "gōngyù", "Apartemen", "Benda", "这栋青年公寓配备了完善的生活设施。", "Zhè dòng qīngnián gōngyù pèibèi le wánshàn de shēnghuó shèshī.", "Gedung apartemen pemuda ini dilengkapi fasilitas hidup yang memadai."),
                        Word("w169_12", "共享", "gòngxiǎng", "Berbagi bersama", "Kerja", "共享单车方便了市民最后一公里的出行。", "Gòngxiǎng dānchē fāngbiàn le shìmín zuìhòu yì gōnglǐ de chūxíng.", "Sepeda berbagi memudahkan perjalanan satu kilometer terakhir warga kota.")
                    ),
                    exercises = bab169Stage3Part1Exercises,
                    exercisesPart1 = bab169Stage3Part1Exercises,
                    exercisesPart2 = bab169Stage3Part2Exercises
                ),
                Lesson(
                    id = "u169_l4",
                    title = "Akan Segera, Suami, Memotong & Rakyat",
                    subtitle = "Kosakata 即将, 老公, 切, dan 人民",
                    grammarNote = "Kehidupan warga & rakyat: 即将 (jíjiāng - akan segera), 老公 (lǎogōng - suami), 切 (qiē - memotong), 人民 (rénmín - rakyat).",
                    newWords = listOf(
                        Word("w169_13", "即将", "jíjiāng", "Akan segera", "Keterangan", "新的地铁延长线即将在下个月正式开通。", "Xīn de dìtiě yánchángxiàn jíjiāng zài xiàgèyuè zhèngshì kāitōng.", "Jalur perpanjangan kereta bawah tanah yang baru akan segera resmi dibuka bulan depan."),
                        Word("w169_14", "老公", "lǎogōng", "Suami", "Benda", "周末我和老公一起去社区参加了志愿活动。", "Zhōumò wǒ hé lǎogōng yìqǐ qù shèqū cānjiā le zhìyuàn huódòng.", "Akhir pekan ini saya bersama suami pergi ke komunitas mengikuti kegiatan sukarela."),
                        Word("w169_15", "切", "qiē", "Memotong", "Kerja", "请把这些番茄洗干净后切成小块。", "Qǐng bǎ zhèxiē fānqié xǐ gānjìng hòu qiē chéng xiǎokuài.", "Tolong cuci bersih tomat-tomat ini lalu potong menjadi potongan kecil."),
                        Word("w169_16", "人民", "rénmín", "Rakyat", "Benda", "人民的幸福生活是一切政策的出发点。", "Rénmín de xìngfú shēnghuó shì yíqiè zhèngcè de chūfādiǎn.", "Kehidupan rakyat yang sejahtera adalah titik tolak dari segala kebijakan.")
                    ),
                    exercises = bab169Stage4Part1Exercises,
                    exercisesPart1 = bab169Stage4Part1Exercises,
                    exercisesPart2 = bab169Stage4Part2Exercises
                ),
                Lesson(
                    id = "u169_l5",
                    title = "Warga Kota, Merevisi, Pemerintah & Politik",
                    subtitle = "Kosakata 市民, 修改, 政府, dan 政治",
                    grammarNote = "Tata kelola pemerintahan: 市民 (shìmín - warga kota), 修改 (xiūgǎi - mengubah/merevisi), 政府 (zhèngfǔ - pemerintah), 政治 (zhèngzhì - politik).",
                    newWords = listOf(
                        Word("w169_17", "市民", "shìmín", "Warga kota", "Benda", "每逢假日，许多市民都会来湖边休闲散步。", "Měiféng jiàrì, xǔduō shìmín dōu huì lái húbiān xiūxián sànbù.", "Setiap hari libur, banyak warga kota datang ke tepi danau untuk bersantai dan berjalan-jalan."),
                        Word("w169_18", "修改", "xiūgǎi", "Mengubah / merevisi", "Kerja", "经过反复讨论，我们对这份方案做了修改。", "Jīngguò fǎnfù tǎolùn, wǒmen duì zhè fèn fāng'àn zuò le xiūgǎi.", "Setelah diskusi berulang kali, kami melakukan revisi terhadap rencana ini."),
                        Word("w169_19", "政府", "zhèngfǔ", "Pemerintah", "Benda", "当地政府加大了对公共教育和医疗的投入。", "Dāngdì zhèngfǔ jiādà le duì gōnggòng jiàoyù hé yīliáo de tóurù.", "Pemerintah daerah meningkatkan anggaran untuk pendidikan dan kesehatan publik."),
                        Word("w169_20", "政治", "zhèngzhì", "Politik", "Benda", "这座城市是该国重要的政治和文化中心。", "Zhè zuò chéngshì shì gāi guó zhòngyào de zhèngzhì hé wénhuà zhōngxīn.", "Kota ini adalah pusat politik dan budaya yang penting di negara tersebut.")
                    ),
                    exercises = bab169Stage5Part1Exercises,
                    exercisesPart1 = bab169Stage5Part1Exercises,
                    exercisesPart2 = bab169Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_170",
            unitNumber = 170,
            title = "Berita, Jurnalisme, Opini Publik & Penerbitan",
            subtitle = "Media massa, penerbitan buku, penyebaran informasi, siaran langsung, dan sukarelawan HSK 5",
            bannerTitle = "Media & Penerbitan",
            emoji = "📰",
            level = "Level 170 (HSK 5)",
            story = stories.getOrElse(169) { stories.first() },
            nodes = listOf(
                PathNode("u170_n1", "Buku, Penerbitan & Kehadiran", Color(0xFF1D4ED8), NodeIconType.CAP, isCompleted = false, lessonId = "u170_l1"),
                PathNode("u170_n2", "Penyebaran, Usaha & Wawasan", Color(0xFF1D4ED8), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u170_l2"),
                PathNode("u170_n3", "Khalayak, Media & Unggah", Color(0xFF1D4ED8), NodeIconType.CAP, isCompleted = false, lessonId = "u170_l3"),
                PathNode("u170_n4", "Rak Buku, Pustaka & Mundur", Color(0xFF1D4ED8), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u170_l4"),
                PathNode("u170_n5", "Prakiraan, Pameran & Siaran", Color(0xFF1D4ED8), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u170_l5"),
                PathNode("u170_n6", "Kuis Cerita Bab 170", Color(0xFF1D4ED8), NodeIconType.BOOK, isCompleted = false, lessonId = "u170_l1"),
                PathNode("u170_n7", "Review & Checkpoint Bab 170", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u170_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u170_l1",
                    title = "Buku, Melampaui, Penerbitan & Kehadiran",
                    subtitle = "Kosakata 本, 超出, 出版, dan 出席",
                    grammarNote = "Dunia penerbitan & acara pers: 本 (běn - satuan buku), 超出 (chāochū - melampaui/melebihi), 出版 (chūbǎn - menerbitkan), 出席 (chūxí - menghadiri).",
                    newWords = listOf(
                        Word("w170_1", "本", "běn", "Buku / asal", "Satuan", "这本新杂志在书店里卖得特别好。", "Zhè běn xīn zázhì zài shūdiàn lǐ mài de tèbié hǎo.", "Majalah baru ini laris manis di toko buku."),
                        Word("w170_2", "超出", "chāochū", "Melampaui / melebihi", "Kerja", "今天的报名人数远远超出了我们的预期。", "Jīntiān de bàomíng rénshù yuǎnyuǎn chāochū le wǒmen de yùqī.", "Jumlah pendaftar hari ini jauh melampaui perkiraan kami."),
                        Word("w170_3", "出版", "chūbǎn", "Menerbitkan", "Kerja", "这位作家的新作品明年春天正式出版。", "Zhè wèi zuòjiā de xīn zuòpǐn míngnián chūntiān zhèngshì chūbǎn.", "Karya baru penulis ini akan resmi diterbitkan musim semi tahun depan."),
                        Word("w170_4", "出席", "chūxí", "Menghadiri", "Kerja", "各家媒体的记者都出席了这次发布会。", "Gè jiā méitǐ de jìzhě dōu chūxí le zhè cì fābùhuì.", "Wartawan dari berbagai media menghadiri konferensi pers ini.")
                    ),
                    exercises = bab170Stage1Part1Exercises,
                    exercisesPart1 = bab170Stage1Part1Exercises,
                    exercisesPart2 = bab170Stage1Part2Exercises
                ),
                Lesson(
                    id = "u170_l2",
                    title = "Meneruskan, Menyebarkan, Berkorban & Luas",
                    subtitle = "Kosakata 传, 传播, 付出, dan 广",
                    grammarNote = "Arus informasi & dedikasi: 传 (chuán - menyampaikan/meneruskan), 传播 (chuánbō - menyebarkan), 付出 (fùchū - mencurahkan/berkorban), 广 (guǎng - luas).",
                    newWords = listOf(
                        Word("w170_5", "传", "chuán", "Menyampaikan / meneruskan", "Kerja", "请帮我把这份资料传给编辑。", "Qǐng bāng wǒ bǎ zhè fèn zīliào chuán gěi biānjí.", "Tolong bantu saya kirimkan berkas ini ke editor."),
                        Word("w170_6", "传播", "chuánbō", "Menyebarkan", "Kerja", "好消息很快就在社区里传播开了。", "Hǎo xiāoxi hěnkuài jiù zài shèqū lǐ chuánbō kāi le.", "Kabar baik itu dengan cepat menyebar di lingkungan warga."),
                        Word("w170_7", "付出", "fùchū", "Mencurahkan / berkorban", "Kerja", "为了写好这篇报道，她付出了很多心血。", "Wèile xiě hǎo zhè piān bàodào, tā fùchū le hěnduō xīnxuè.", "Demi menulis liputan ini dengan baik, ia mencurahkan banyak tenaga dan pikiran."),
                        Word("w170_8", "广", "guǎng", "Luas", "Sifat", "他平时爱看书，知识面非常广。", "Tā píngshí ài kàn shū, zhīshimiàn fēicháng guǎng.", "Ia biasanya suka membaca buku, wawasannya sangat luas.")
                    ),
                    exercises = bab170Stage2Part1Exercises,
                    exercisesPart1 = bab170Stage2Part1Exercises,
                    exercisesPart2 = bab170Stage2Part2Exercises
                ),
                Lesson(
                    id = "u170_l3",
                    title = "Khalayak Luas, Segera, Media & Mengunggah",
                    subtitle = "Kosakata 广大, 立即, 媒体, dan 上传",
                    grammarNote = "Jurnalisme digital: 广大 (guǎngdà - luas/khalayak ramai), 立即 (lìjí - segera/langsung), 媒体 (méitǐ - media massa), 上传 (shàngchuán - mengunggah).",
                    newWords = listOf(
                        Word("w170_9", "广大", "guǎngdà", "Luas / khalayak ramai", "Sifat", "这档节目深受广大观众的喜爱。", "Zhè dàng jiémù shēnshòu guǎngdà guānzhòng de xǐ'ài.", "Acara ini sangat disukai oleh khalayak penonton luas."),
                        Word("w170_10", "立即", "lìjí", "Segera / langsung", "Keterangan", "收到通知后，请立即回复邮件。", "Shōudào tōngzhī hòu, qǐng lìjí huífù yóujiàn.", "Setelah menerima pemberitahuan, harap segera membalas email."),
                        Word("w170_11", "媒体", "méitǐ", "Media massa", "Benda", "多家媒体对这次公益活动进行了报道。", "Duōjiā méitǐ duì zhè cì gōngyì huódòng jìnxíng le bàodào.", "Banyak media meliput kegiatan sosial ini."),
                        Word("w170_12", "上传", "shàngchuán", "Mengunggah", "Kerja", "我已经把演讲视频上传到网上了。", "Wǒ yǐjīng bǎ yǎnjiǎng shìpín shàngchuán dào wǎngshàng le.", "Saya sudah mengunggah video pidato ke internet.")
                    ),
                    exercises = bab170Stage3Part1Exercises,
                    exercisesPart1 = bab170Stage3Part1Exercises,
                    exercisesPart2 = bab170Stage3Part2Exercises
                ),
                Lesson(
                    id = "u170_l4",
                    title = "Rak Buku, Menonjol, Pustaka & Mundur",
                    subtitle = "Kosakata 书架, 突出, 图书, dan 退出",
                    grammarNote = "Perpustakaan & literasi: 书架 (shūjià - rak buku), 突出 (tūchū - menonjol), 图书 (túshū - buku/pustaka), 退出 (tuìchū - keluar/mundur).",
                    newWords = listOf(
                        Word("w170_13", "书架", "shūjià", "Rak buku", "Benda", "客厅的书架上摆满了各种杂志和小说。", "Kètīng de shūjià shàng bǎi mǎn le gèzhǒng zázhì hé xiǎoshuō.", "Rak buku di ruang tamu penuh dengan berbagai majalah dan novel."),
                        Word("w170_14", "突出", "tūchū", "Menonjol", "Sifat", "她在这次新闻评选中表现非常突出。", "Tā zài zhè cì xīnwén píngxuǎn zhōng biǎoxiàn fēicháng tūchū.", "Penampilannya dalam ajang penghargaan berita ini sangat menonjol."),
                        Word("w170_15", "图书", "túshū", "Buku / pustaka", "Benda", "学校每年都会购买大量新图书。", "Xuéxiào měinián dōu huì gòumǎi dàliàng xīn túshū.", "Sekolah setiap tahun membeli banyak buku baru."),
                        Word("w170_16", "退出", "tuìchū", "Keluar / mundur", "Kerja", "因为身体原因，他不得不退出了这次比赛。", "Yīnwèi shēntǐ yuányīn, tā bùdébù tuìchū le zhè cì bǐsài.", "Karena alasan kesehatan, ia terpaksa mundur dari kompetisi ini.")
                    ),
                    exercises = bab170Stage4Part1Exercises,
                    exercisesPart1 = bab170Stage4Part1Exercises,
                    exercisesPart2 = bab170Stage4Part2Exercises
                ),
                Lesson(
                    id = "u170_l5",
                    title = "Prakiraan, Pameran, Siaran Langsung & Sukarelawan",
                    subtitle = "Kosakata 预报, 展出, 直播, dan 志愿者",
                    grammarNote = "Penyiaran & aksi sosial: 预报 (yùbào - prakiraan/ramalan), 展出 (zhǎnchū - memamerkan), 直播 (zhíbō - siaran langsung), 志愿者 (zhìyuànzhě - sukarelawan).",
                    newWords = listOf(
                        Word("w170_17", "预报", "yùbào", "Prakiraan / ramalan", "Benda / Kerja", "天气预报说明天下午可能会下大雨。", "Tiānqì yùbào shuō míngtiān xiàwǔ kěnéng huì xià dàyǔ.", "Prakiraan cuaca bilang besok sore mungkin akan turun hujan deras."),
                        Word("w170_18", "展出", "zhǎnchū", "Memamerkan", "Kerja", "博物馆下周将展出一批珍贵的历史照片。", "Bówùguǎn xiàzhōu jiāng zhǎnchū yì pī zhēnguì de lìshǐ zhàopiàn.", "Museum minggu depan akan memamerkan sejumlah foto sejarah yang berharga."),
                        Word("w170_19", "直播", "zhíbō", "Siaran langsung", "Kerja / Benda", "今晚八点电视台会直播这场篮球比赛。", "Jīnwǎn bādiǎn diànshìtái huì zhíbō zhè chǎng lánqiú bǐsài.", "Malam ini pukul delapan stasiun TV akan menyiarkan langsung pertandingan basket ini."),
                        Word("w170_20", "志愿者", "zhìyuànzhě", "Sukarelawan", "Benda", "许多大学生利用假期当社区志愿者。", "Xǔduō dàxuéshēng lìyòng jiàqī dāng shèqū zhìyuànzhě.", "Banyak mahasiswa memanfaatkan liburan untuk menjadi sukarelawan komunitas.")
                    ),
                    exercises = bab170Stage5Part1Exercises,
                    exercisesPart1 = bab170Stage5Part1Exercises,
                    exercisesPart2 = bab170Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_171",
            unitNumber = 171,
            title = "Internet, Komputer, Perangkat Lunak & Era Digital",
            subtitle = "Program, teknologi tinggi, papan ketik, layar, perangkat lunak, data, jaringan, dan perangkat pintar HSK 5",
            bannerTitle = "Era Digital & IT",
            emoji = "💻",
            level = "Level 171 (HSK 5)",
            story = stories.getOrElse(170) { stories.first() },
            nodes = listOf(
                PathNode("u171_n1", "Program, Teknologi & Proses", Color(0xFF0369A1), NodeIconType.CAP, isCompleted = false, lessonId = "u171_l1"),
                PathNode("u171_n2", "Keterampilan, Tombol & Ketik", Color(0xFF0369A1), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u171_l2"),
                PathNode("u171_n3", "Kabarnya, Layar & Software", Color(0xFF0369A1), NodeIconType.CAP, isCompleted = false, lessonId = "u171_l3"),
                PathNode("u171_n4", "Buatan Tangan, Data & Unduh", Color(0xFF0369A1), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u171_l4"),
                PathNode("u171_n5", "Amplop, Hardware & Pintar", Color(0xFF0369A1), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u171_l5"),
                PathNode("u171_n6", "Kuis Cerita Bab 171", Color(0xFF0369A1), NodeIconType.BOOK, isCompleted = false, lessonId = "u171_l1"),
                PathNode("u171_n7", "Review & Checkpoint Bab 171", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u171_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u171_l1",
                    title = "Program, Gila-gilaan, Teknologi Tinggi & Proses",
                    subtitle = "Kosakata 程序, 疯狂, 高科技, dan 工艺",
                    grammarNote = "Inovasi & rekayasa: 程序 (chéngxù - program/prosedur), 疯狂 (fēngkuáng - gila-gilaan/fanatik), 高科技 (gāokējì - teknologi tinggi), 工艺 (gōngyì - kerajinan/teknik proses).",
                    newWords = listOf(
                        Word("w171_1", "程序", "chéngxù", "Program / prosedur", "Benda", "工程师正在认真检查这个新程序。", "Gōngchéngshī zhèngzài rènzhēn jiǎnchá zhège xīn chéngxù.", "Insinyur itu sedang memeriksa program baru ini dengan teliti."),
                        Word("w171_2", "疯狂", "fēngkuáng", "Gila-gilaan / fanatik", "Sifat", "促销活动一开始，大家就疯狂抢购。", "Cùxiāo huódòng yì kāishǐ, dàjiā jiù fēngkuáng qiǎnggòu.", "Begitu promo dimulai, semua orang langsung berebut belanja gila-gilaan."),
                        Word("w171_3", "高科技", "gāokējì", "Teknologi tinggi", "Benda", "这家公司专门研发高科技电子产品。", "Zhè jiā gōngsī zhuānmén yánfā gāokējì diànzǐ chǎnpǐn.", "Perusahaan ini khusus mengembangkan produk elektronik berteknologi tinggi."),
                        Word("w171_4", "工艺", "gōngyì", "Kerajinan / teknik proses", "Benda", "这件瓷器的制作工艺十分精湛。", "Zhè jiàn cíqì de zhìzuò gōngyì shífēn jīngzhàn.", "Teknik pengerjaan porselen ini sangat halus dan tinggi mutunya.")
                    ),
                    exercises = bab171Stage1Part1Exercises,
                    exercisesPart1 = bab171Stage1Part1Exercises,
                    exercisesPart2 = bab171Stage1Part2Exercises
                ),
                Lesson(
                    id = "u171_l2",
                    title = "Keterampilan, Tombol, Lambat Laun & Papan Ketik",
                    subtitle = "Kosakata 技能, 键, 渐渐, dan 键盘",
                    grammarNote = "Penguasaan alat digital: 技能 (jìnéng - keterampilan), 键 (jiàn - tombol/tuts), 渐渐 (jiànjiàn - lambat laun), 键盘 (jiànpán - papan ketik).",
                    newWords = listOf(
                        Word("w171_5", "技能", "jìnéng", "Keterampilan", "Benda", "掌握一门实用的电脑技能非常重要。", "Zhǎngwò yì mén shíyòng de diànnǎo jìnéng fēicháng zhòngyào.", "Menguasai satu keterampilan komputer yang praktis sangatlah penting."),
                        Word("w171_6", "键", "jiàn", "Tombol / tuts", "Benda", "请按一下键盘上的回车键。", "Qǐng àn yíxià jiànpán shàng de huíchē jiàn.", "Tolong tekan tombol Enter di papan ketik."),
                        Word("w171_7", "渐渐", "jiànjiàn", "Lambat laun", "Keterangan", "经过一段时间练习，他渐渐熟练了。", "Jīngguò yí duàn shíjiān liànxí, tā jiànjiàn shúliàn le.", "Setelah berlatih beberapa waktu, ia lambat laun menjadi mahir."),
                        Word("w171_8", "键盘", "jiànpán", "Papan ketik", "Benda", "这款机械键盘打字声音很清脆。", "Zhè kuǎn jīxiè jiànpán dǎzì shēngyīn hěn qīngcuì.", "Suara ketikan papan ketik mekanis ini sangat renyah.")
                    ),
                    exercises = bab171Stage2Part1Exercises,
                    exercisesPart1 = bab171Stage2Part1Exercises,
                    exercisesPart2 = bab171Stage2Part2Exercises
                ),
                Lesson(
                    id = "u171_l3",
                    title = "Kabarnya, Layar, Empuk & Perangkat Lunak",
                    subtitle = "Kosakata 据说, 屏幕, 软, dan 软件",
                    grammarNote = "Perangkat & rumor teknologi: 据说 (jùshuō - kabarnya/konon), 屏幕 (píngmù - layar), 软 (ruǎn - empuk/lunak), 软件 (ruǎnjiàn - perangkat lunak).",
                    newWords = listOf(
                        Word("w171_9", "据说", "jùshuō", "Kabarnya / konon", "Kerja", "据说下个月会推出更轻薄的笔记本电脑。", "Jùshuō xiàgèyuè huì tuīchū gèng qīngbó de bǐjìběn diànnǎo.", "Kabarnya bulan depan akan dirilis laptop yang lebih tipis dan ringan."),
                        Word("w171_10", "屏幕", "píngmù", "Layar", "Benda", "长时间盯着电脑屏幕对眼睛不好。", "Cháng shíjiān dīng zhe diànnǎo píngmù duì yǎnjing bù hǎo.", "Menatap layar komputer dalam waktu lama tidak baik untuk mata."),
                        Word("w171_11", "软", "ruǎn", "Empuk / lunak", "Sifat", "这张沙发坐起来又软又舒服。", "Zhè zhāng shāfā zuò qǐlái yòu ruǎn yòu shūfu.", "Sofa ini empuk sekaligus nyaman saat diduduki."),
                        Word("w171_12", "软件", "ruǎnjiàn", "Perangkat lunak", "Benda", "你平时用什么软件处理图片？", "Nǐ píngshí yòng shénme ruǎnjiàn chǔlǐ túpiàn?", "Kamu biasanya pakai perangkat lunak apa untuk mengolah gambar?")
                    ),
                    exercises = bab171Stage3Part1Exercises,
                    exercisesPart1 = bab171Stage3Part1Exercises,
                    exercisesPart2 = bab171Stage3Part2Exercises
                ),
                Lesson(
                    id = "u171_l4",
                    title = "Buatan Tangan, Data, Jaringan & Mengunduh",
                    subtitle = "Kosakata 手工, 数据, 网络, dan 下载",
                    grammarNote = "Konektivitas & data: 手工 (shǒugōng - buatan tangan), 数据 (shùjù - data), 网络 (wǎngluò - jaringan/internet), 下载 (xiàzài - mengunduh).",
                    newWords = listOf(
                        Word("w171_13", "手工", "shǒugōng", "Buatan tangan", "Benda / Sifat", "这个精巧的皮包是纯手工制作的。", "Zhè ge jīngqiǎo de píbāo shì chún shǒugōng zhìzuò de.", "Tas kulit yang rapi ini murni buatan tangan."),
                        Word("w171_14", "数据", "shùjù", "Data", "Benda", "我们需要根据销售数据调整计划。", "Wǒmen xūyào gēnjù xiāoshòu shùjù tiáozhěng jìhuà.", "Kita perlu menyesuaikan rencana berdasarkan data penjualan."),
                        Word("w171_15", "网络", "wǎngluò", "Jaringan / internet", "Benda", "没有网络的时候，很多工作都无法进行。", "Méiyǒu wǎngluò de shíhou, hěnduō gōngzuò dōu wúfǎ jìnxíng.", "Saat tidak ada internet, banyak pekerjaan tidak bisa dijalankan."),
                        Word("w171_16", "下载", "xiàzài", "Mengunduh", "Kerja", "你可以在官网免费下载这份资料。", "Nǐ kěyǐ zài guānwǎng miǎnfèi xiàzài zhè fèn zīliào.", "Kamu bisa mengunduh berkas ini secara gratis di situs resmi.")
                    ),
                    exercises = bab171Stage4Part1Exercises,
                    exercisesPart1 = bab171Stage4Part1Exercises,
                    exercisesPart2 = bab171Stage4Part2Exercises
                ),
                Lesson(
                    id = "u171_l5",
                    title = "Amplop, Perangkat Keras, Karyawan & Pintar",
                    subtitle = "Kosakata 信封, 硬件, 职工, dan 智能",
                    grammarNote = "Kantor modern & kecerdasan: 信封 (xìnfēng - amplop), 硬件 (yìngjiàn - perangkat keras), 职工 (zhígōng - karyawan/pegawai), 智能 (zhìnéng - pintar/cerdas).",
                    newWords = listOf(
                        Word("w171_17", "信封", "xìnfēng", "Amplop", "Benda", "请在信封上写清楚收件人的地址。", "Qǐng zài xìnfēng shàng xiě qīngchu shōujiànrén de dìzhǐ.", "Tolong tulis alamat penerima dengan jelas di atas amplop."),
                        Word("w171_18", "硬件", "yìngjiàn", "Perangkat keras", "Benda", "这台电脑的硬件配置非常高。", "Zhè tái diànnǎo de yìngjiàn pèizhì fēicháng gāo.", "Spesifikasi perangkat keras komputer ini sangat tinggi."),
                        Word("w171_19", "职工", "zhígōng", "Karyawan / pegawai", "Benda", "公司非常关心每一位职工的健康。", "Gōngsī fēicháng guānxīn měi yí wèi zhígōng de jiànkāng.", "Perusahaan sangat peduli terhadap kesehatan setiap karyawan."),
                        Word("w171_20", "智能", "zhìnéng", "Pintar / cerdas", "Sifat / Benda", "现在很多家庭都开始使用智能家电。", "Xiànzài hěn duō jiātíng dōu kāishǐ shǐyòng zhìnéng jiādiàn.", "Sekarang banyak keluarga mulai menggunakan peralatan rumah tangga pintar.")
                    ),
                    exercises = bab171Stage5Part1Exercises,
                    exercisesPart1 = bab171Stage5Part1Exercises,
                    exercisesPart2 = bab171Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_172",
            unitNumber = 172,
            title = "Telekomunikasi, Pesan, Jaringan & Konektivitas",
            subtitle = "Komunikasi modern, pesan, pendaftaran, kerja sama, mode layanan, saluran sibuk, dan penyampaian pesan HSK 5",
            bannerTitle = "Komunikasi & Pesan",
            emoji = "📡",
            level = "Level 172 (HSK 5)",
            story = stories.getOrElse(171) { stories.first() },
            nodes = listOf(
                PathNode("u172_n1", "Penutupan, Sebutan & Ganti", Color(0xFF0E7490), NodeIconType.CAP, isCompleted = false, lessonId = "u172_l1"),
                PathNode("u172_n2", "Oper, Komunikasi & Daftar", Color(0xFF0E7490), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u172_l2"),
                PathNode("u172_n3", "Pidato, Kenal & Gabung", Color(0xFF0E7490), NodeIconType.CAP, isCompleted = false, lessonId = "u172_l3"),
                PathNode("u172_n4", "Pesan, Pola & Kedua Pihak", Color(0xFF0E7490), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u172_l4"),
                PathNode("u172_n5", "Modern, Sibuk & Sampaikan", Color(0xFF0E7490), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u172_l5"),
                PathNode("u172_n6", "Kuis Cerita Bab 172", Color(0xFF0E7490), NodeIconType.BOOK, isCompleted = false, lessonId = "u172_l1"),
                PathNode("u172_n7", "Review & Checkpoint Bab 172", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u172_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u172_l1",
                    title = "Upacara Penutupan, Menyebut, Meneruskan & Menggantikan",
                    subtitle = "Kosakata 闭幕式, 称, 传递, dan 代替",
                    grammarNote = "Acara & pertukaran pesan: 闭幕式 (bìmùshì - upacara penutupan), 称 (chēng - menyebut/menimbang), 传递 (chuándì - meneruskan/menyampaikan), 代替 (dàitì - menggantikan).",
                    newWords = listOf(
                        Word("w172_1", "闭幕式", "bìmùshì", "Upacara penutupan", "Benda", "明晚八点将举行电影节的闭幕式。", "Míngwǎn bādiǎn jiāng jǔxíng diànyǐngjié de bìmùshì.", "Besok malam pukul delapan akan digelar upacara penutupan festival film."),
                        Word("w172_2", "称", "chēng", "Menyebut / menimbang", "Kerja", "大家都亲切地称他为王老师。", "Dàjiā dōu qīnqiè de chēng tā wéi Wáng lǎoshī.", "Semua orang dengan akrab menyebutnya Guru Wang."),
                        Word("w172_3", "传递", "chuándì", "Meneruskan / menyampaikan", "Kerja", "微笑能向陌生人传递善意和温暖。", "Wēixiào néng xiàng mòshēngrén chuándì shànyì hé wēnnuǎn.", "Senyuman bisa menyampaikan kebaikan dan kehangatan kepada orang asing."),
                        Word("w172_4", "代替", "dàitì", "Menggantikan", "Kerja", "现在很多人用手机支付代替现金。", "Xiànzài hěn duō rén yòng shǒujī zhīfù dàitì xiànjīn.", "Sekarang banyak orang memakai pembayaran ponsel menggantikan uang tunai.")
                    ),
                    exercises = bab172Stage1Part1Exercises,
                    exercisesPart1 = bab172Stage1Part1Exercises,
                    exercisesPart2 = bab172Stage1Part2Exercises
                ),
                Lesson(
                    id = "u172_l2",
                    title = "Mengoper, Berkomunikasi, Daftar Antrean & Hampir",
                    subtitle = "Kosakata 递, 沟通, 挂号, dan 将近",
                    grammarNote = "Interaksi harian & layanan: 递 (dì - mengoper/menyerahkan), 沟通 (gōutōng - berkomunikasi), 挂号 (guàhào - mendaftar antrean/tercatat), 将近 (jiāngjìn - hampir/mendekati).",
                    newWords = listOf(
                        Word("w172_5", "递", "dì", "Mengoper / menyerahkan", "Kerja", "麻烦把桌上的纸巾递给我一下。", "Máfan bǎ zhuōshàng de zhǐjīn dì gěi wǒ yíxià.", "Tolong oper tisu di atas meja itu ke saya sebentar."),
                        Word("w172_6", "沟通", "gōutōng", "Berkomunikasi", "Kerja", "遇到问题时，团队成员应该多沟通。", "Yùdào wèntí shí, tuánduì chéngyuán yīnggāi duō gōutōng.", "Saat menghadapi masalah, anggota tim sebaiknya lebih banyak berkomunikasi."),
                        Word("w172_7", "挂号", "guàhào", "Mendaftar antrean / tercatat", "Kerja", "现在去医院看病可以提前在网上挂号。", "Xiànzài qù yīyuàn kànbìng kěyǐ tíqián zài wǎngshàng guàhào.", "Sekarang pergi berobat ke rumah sakit bisa daftar antrean online lebih dulu."),
                        Word("w172_8", "将近", "jiāngjìn", "Hampir / mendekati", "Keterangan", "我在这座城市已经生活了将近五年。", "Wǒ zài zhè zuò chéngshì yǐjīng shēnghuó le jiāngjìn wǔ nián.", "Saya sudah tinggal di kota ini hampir lima tahun.")
                    ),
                    exercises = bab172Stage2Part1Exercises,
                    exercisesPart1 = bab172Stage2Part1Exercises,
                    exercisesPart2 = bab172Stage2Part2Exercises
                ),
                Lesson(
                    id = "u172_l3",
                    title = "Berbicara, Mengenal, Zaman Modern Awal & Bergabung",
                    subtitle = "Kosakata 讲话, 接触, 近代, dan 联合",
                    grammarNote = "Relasi & kolaborasi: 讲话 (jiǎnghuà - berbicara/berpidato), 接触 (jiēchù - bersentuhan/mengenal), 近代 (jìndài - zaman modern awal), 联合 (liánhé - bergabung/bekerja sama).",
                    newWords = listOf(
                        Word("w172_9", "讲话", "jiǎnghuà", "Berbicara / berpidato", "Kerja / Benda", "校长在开学典礼上发表了热情的讲话。", "Xiàozhǎng zài kāixué diǎnlǐ shàng fābiǎo le rèqíng de jiǎnghuà.", "Kepala sekolah menyampaikan pidato yang penuh semangat pada upacara pembukaan."),
                        Word("w172_10", "接触", "jiēchù", "Bersentuhan / mengenal", "Kerja", "通过这份工作，我接触到了各行各业的人。", "Tōngguò zhè fèn gōngzuò, wǒ jiēchù dào le gèhánggèyè de rén.", "Melalui pekerjaan ini, saya mengenal orang-orang dari berbagai profesi."),
                        Word("w172_11", "近代", "jìndài", "Zaman modern awal", "Benda", "他对中国近代历史非常感兴趣。", "Tā duì Zhōngguó jìndài lìshǐ fēicháng gǎn xìngqù.", "Ia sangat tertarik pada sejarah zaman modern awal Tiongkok."),
                        Word("w172_12", "联合", "liánhé", "Bergabung / bekerja sama", "Kerja", "两家机构联合举办了这次科技展。", "Liǎng jiā jīgòu liánhé jǔbàn le zhè cì kējì zhǎn.", "Dua lembaga bekerja sama menyelenggarakan pameran teknologi ini.")
                    ),
                    exercises = bab172Stage3Part1Exercises,
                    exercisesPart1 = bab172Stage3Part1Exercises,
                    exercisesPart2 = bab172Stage3Part2Exercises
                ),
                Lesson(
                    id = "u172_l4",
                    title = "Meninggalkan Pesan, Pola, Kedua Pihak & Mempersingkat",
                    subtitle = "Kosakata 留言, 模式, 双方, dan 缩短",
                    grammarNote = "Efisiensi komunikasi: 留言 (liúyán - meninggalkan pesan), 模式 (móshì - pola/mode), 双方 (shuāngfāng - kedua belah pihak), 缩短 (suōduǎn - mempersingkat).",
                    newWords = listOf(
                        Word("w172_13", "留言", "liúyán", "Meninggalkan pesan", "Kerja / Benda", "如果我没接电话，请给我留言。", "Rúguǒ wǒ méi jiē diànhuà, qǐng gěi wǒ liúyán.", "Kalau saya tidak mengangkat telepon, tolong tinggalkan pesan."),
                        Word("w172_14", "模式", "móshì", "Pola / mode", "Benda", "在线教育改变了传统的学习模式。", "Zàixiàn jiàoyù gǎibiàn le chuántǒng de xuéxí móshì.", "Pendidikan daring mengubah pola belajar tradisional."),
                        Word("w172_15", "双方", "shuāngfāng", "Kedua belah pihak", "Benda", "经过友好协商，双方终于达成了协议。", "Jīngguò yǒuhǎo xiéshāng, shuāngfāng zhōngyú dáchéng le xiéyì.", "Setelah perundingan yang bersahabat, kedua belah pihak akhirnya mencapai kesepakatan."),
                        Word("w172_16", "缩短", "suōduǎn", "Mempersingkat", "Kerja", "新路线开通后，通勤时间大大缩短了。", "Xīn lùxiàn kāitōng hòu, tōngqín shíjiān dàdà suōduǎn le.", "Setelah rute baru dibuka, waktu perjalanan pulang-pergi kerja jauh lebih singkat.")
                    ),
                    exercises = bab172Stage4Part1Exercises,
                    exercisesPart1 = bab172Stage4Part1Exercises,
                    exercisesPart2 = bab172Stage4Part2Exercises
                ),
                Lesson(
                    id = "u172_l5",
                    title = "Modern, Modernisasi, Saluran Sibuk & Menyampaikan Pesan",
                    subtitle = "Kosakata 现代, 现代化, 占线, dan 转告",
                    grammarNote = "Telekomunikasi modern: 现代 (xiàndài - modern), 现代化 (xiàndàihuà - modernisasi), 占线 (zhànxiàn - saluran sibuk), 转告 (zhuǎngào - menyampaikan pesan).",
                    newWords = listOf(
                        Word("w172_17", "现代", "xiàndài", "Modern / masa kini", "Benda / Sifat", "现代社会的节奏比以前快得多。", "Xiàndài shèhuì de jiézòu bǐ yǐqián kuài deduō.", "Ritme masyarakat modern jauh lebih cepat daripada dulu."),
                        Word("w172_18", "现代化", "xiàndàihuà", "Modernisasi", "Benda / Kerja", "这座城市建起了很多现代化的医院和学校。", "Zhèzuò chéngshì jiànqǐ le hěnduō xiàndàihuà de yīyuàn hé xuéxiào.", "Kota ini telah membangun banyak rumah sakit dan sekolah yang termodernisasi."),
                        Word("w172_19", "占线", "zhànxiàn", "Saluran sibuk", "Kerja", "我刚才给客服打电话，一直占线。", "Wǒ gāngcái gěi kèfú dǎ diànhuà, yìzhí zhànxiàn.", "Saya barusan menelepon layanan pelanggan, tetapi terus sibuk."),
                        Word("w172_20", "转告", "zhuǎngào", "Menyampaikan pesan", "Kerja", "请帮我转告李经理，明天会议改到下午。", "Qǐng bāng wǒ zhuǎngào Lǐ jīnglǐ, míngtiān huìyì gǎi dào xiàwǔ.", "Tolong bantu saya sampaikan ke Manajer Li, rapat besok dipindah ke sore.")
                    ),
                    exercises = bab172Stage5Part1Exercises,
                    exercisesPart1 = bab172Stage5Part1Exercises,
                    exercisesPart2 = bab172Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_173",
            unitNumber = 173,
            title = "Seni, Sastra, Musik, Film & Pertunjukan",
            subtitle = "Lukisan tradisional, teater, seni rupa, puisi, sastra, tarian, bela diri, panggung, dan perfilman HSK 5",
            bannerTitle = "Seni & Pertunjukan",
            emoji = "🎭",
            level = "Level 173 (HSK 5)",
            story = stories.getOrElse(172) { stories.first() },
            nodes = listOf(
                PathNode("u173_n1", "Televisi, Lukisan & Teater", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u173_l1"),
                PathNode("u173_n2", "Seni Rupa, Pesona & Puisi", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u173_l2"),
                PathNode("u173_n3", "Sastra, Tari & Bela Diri", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u173_l3"),
                PathNode("u173_n4", "Panggung, Drama & Nona", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u173_l4"),
                PathNode("u173_n5", "Pidato, Film & Perfilman", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u173_l5"),
                PathNode("u173_n6", "Kuis Cerita Bab 173", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u173_l1"),
                PathNode("u173_n7", "Review & Checkpoint Bab 173", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u173_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u173_l1",
                    title = "Penakut, Stasiun TV, Lukisan Tiongkok & Teater",
                    subtitle = "Kosakata 胆小, 电视台, 国画, dan 剧场",
                    grammarNote = "Ruang seni & siaran: 胆小 (dǎnxiǎo - penakut), 电视台 (diànshìtái - stasiun televisi), 国画 (guóhuà - lukisan tradisional Tiongkok), 剧场 (jùchǎng - gedung teater).",
                    newWords = listOf(
                        Word("w173_1", "胆小", "dǎnxiǎo", "Penakut", "Sifat", "别看这只小猫胆小，熟了以后很粘人。", "Bié kàn zhè zhī xiǎomāo dǎnxiǎo, shú le yǐhòu hěn niánrén.", "Jangan lihat kucing kecil ini penakut, setelah akrab ia sangat manja."),
                        Word("w173_2", "电视台", "diànshìtái", "Stasiun televisi", "Benda", "她毕业后进了当地的电视台工作。", "Tā bìyè hòu jìn le dāngdì de diànshìtái gōngzuò.", "Setelah lulus ia masuk bekerja di stasiun televisi setempat."),
                        Word("w173_3", "国画", "guóhuà", "Lukisan tradisional Tiongkok", "Benda", "客厅墙上挂着一幅精美的国画。", "Kètīng qiáng shàng guà zhe yì fú jīngměi de guóhuà.", "Di dinding ruang tamu tergantung sebuah lukisan tradisional Tiongkok yang indah."),
                        Word("w173_4", "剧场", "jùchǎng", "Gedung teater", "Benda", "今晚剧场里有一场精彩的音乐会。", "Jīnwǎn jùchǎng lǐ yǒu yì chǎng jīngcǎi de yīnyuèhuì.", "Malam ini di gedung teater ada konser musik yang memukau.")
                    ),
                    exercises = bab173Stage1Part1Exercises,
                    exercisesPart1 = bab173Stage1Part1Exercises,
                    exercisesPart2 = bab173Stage1Part2Exercises
                ),
                Lesson(
                    id = "u173_l2",
                    title = "Seni Rupa, Pesona, Puisi & Memperkecil",
                    subtitle = "Kosakata 美术, 魅力, 诗, dan 缩小",
                    grammarNote = "Apresiasi estetika: 美术 (měishù - seni rupa), 魅力 (mèilì - pesona/daya tarik), 诗 (shī - puisi), 缩小 (suōxiǎo - memperkecil).",
                    newWords = listOf(
                        Word("w173_5", "美术", "měishù", "Seni rupa", "Benda", "女儿从小就对美术表现出浓厚的兴趣。", "Nǚ'ér cóngxiǎo jiù duì měishù biǎoxiàn chū nónghòu de xìngqù.", "Putri saya sejak kecil menunjukkan minat yang besar pada seni rupa."),
                        Word("w173_6", "魅力", "mèilì", "Pesona / daya tarik", "Benda", "音乐的魅力在于它能跨越语言的障碍。", "Yīnyuè de mèilì zàiyú tā néng kuàyuè yǔyán de zhàng'ài.", "Pesona musik terletak pada kemampuannya melampaui batas bahasa."),
                        Word("w173_7", "诗", "shī", "Puisi", "Benda", "这首诗语言简单，却充满了深情。", "Zhè shǒu shī yǔyán jiǎndān, què chōngmǎn le shēnqíng.", "Puisi ini bahasanya sederhana, tetapi penuh perasaan mendalam."),
                        Word("w173_8", "缩小", "suōxiǎo", "Memperkecil", "Kerja", "请把这张照片缩小一点再打印。", "Qǐng bǎ zhè zhāng zhàopiàn suōxiǎo yìdiǎn zài dǎyìn.", "Tolong perkecil sedikit foto ini baru dicetak.")
                    ),
                    exercises = bab173Stage2Part1Exercises,
                    exercisesPart1 = bab173Stage2Part1Exercises,
                    exercisesPart2 = bab173Stage2Part2Exercises
                ),
                Lesson(
                    id = "u173_l3",
                    title = "Gambar, Sastra, Tarian & Seni Bela Diri",
                    subtitle = "Kosakata 图画, 文学, 舞蹈, dan 武术",
                    grammarNote = "Ragam cabang seni: 图画 (túhuà - gambar/lukisan), 文学 (wénxué - sastra), 舞蹈 (wǔdǎo - tarian), 武术 (wǔshù - seni bela diri).",
                    newWords = listOf(
                        Word("w173_9", "图画", "túhuà", "Gambar / lukisan", "Benda", "这本儿童书里有很多色彩丰富的图画。", "Zhè běn értóng shū lǐ yǒu hěnduō sècǎi fēngfù de túhuà.", "Di dalam buku anak ini ada banyak gambar yang penuh warna."),
                        Word("w173_10", "文学", "wénxué", "Sastra", "Benda", "她大学时学的专业是中国现代文学。", "Tā dàxué shí xué de zhuānyè shì Zhōngguó xiàndài wénxué.", "Jurusan yang ia ambil saat kuliah adalah sastra modern Tiongkok."),
                        Word("w173_11", "舞蹈", "wǔdǎo", "Tarian", "Benda", "这支民族舞蹈的动作既优雅又有力量。", "Zhè zhī mínzú wǔdǎo de dòngzuò jì yōuyǎ yòu yǒu lìliàng.", "Gerakan tarian tradisional ini anggun sekaligus bertenaga."),
                        Word("w173_12", "武术", "wǔshù", "Seni bela diri", "Benda", "中国武术不仅能强身健体，还蕴含着哲学思想。", "Zhōngguó wǔshù bùjǐn néng qiángshēnjiàntǐ, hái yùnhán zhe zhéxué sīxiǎng.", "Seni bela diri Tiongkok tidak hanya menyehatkan tubuh, tetapi juga mengandung filosofi.")
                    ),
                    exercises = bab173Stage3Part1Exercises,
                    exercisesPart1 = bab173Stage3Part1Exercises,
                    exercisesPart2 = bab173Stage3Part2Exercises
                ),
                Lesson(
                    id = "u173_l4",
                    title = "Panggung, Pertunjukan, Seni Drama & Nona",
                    subtitle = "Kosakata 舞台, 戏, 戏剧, dan 小姐",
                    grammarNote = "Dunia panggung & teater: 舞台 (wǔtái - panggung), 戏 (xì - pertunjukan/drama), 戏剧 (xìjù - seni drama/teater), 小姐 (xiǎojiě - nona/mbak).",
                    newWords = listOf(
                        Word("w173_13", "舞台", "wǔtái", "Panggung", "Benda", "灯光亮起时，歌手走上了舞台。", "Dēngguāng liàng qǐ shí, gēshǒu zǒu shàng le wǔtái.", "Saat lampu menyala, penyanyi itu melangkah naik ke atas panggung."),
                        Word("w173_14", "戏", "xì", "Pertunjukan / drama", "Benda", "这部戏演得太感人了，很多观众都哭了。", "Zhè bù xì yǎn de tài gǎnrén le, hěn duō guānzhòng dōu kū le.", "Drama ini dimainkan sangat menyentuh, banyak penonton sampai menangis."),
                        Word("w173_15", "戏剧", "xìjù", "Seni drama / teater", "Benda", "戏剧艺术让观众在短短两小时内体验不同人生。", "Xìjù yìshù ràng guānzhòng zài duǎnduǎn liǎng xiǎoshí nèi tǐyàn bùtóng rénshēng.", "Seni drama membuat penonton merasakan berbagai kehidupan dalam dua jam singkat."),
                        Word("w173_16", "小姐", "xiǎojiě", "Nona / mbak", "Benda", "请问这位小姐，去音乐厅怎么走？", "Qǐngwèn zhè wèi xiǎojiě, qù yīnyuètīng zěnme zǒu?", "Permisi Nona, bagaimana jalan menuju gedung konser?")
                    ),
                    exercises = bab173Stage4Part1Exercises,
                    exercisesPart1 = bab173Stage4Part1Exercises,
                    exercisesPart2 = bab173Stage4Part2Exercises
                ),
                Lesson(
                    id = "u173_l5",
                    title = "Kurang Dari, Pidato, Film & Perfilman",
                    subtitle = "Kosakata 小于, 演讲, 影片, dan 影视",
                    grammarNote = "Layar lebar & orasi: 小于 (xiǎoyú - kurang dari), 演讲 (yǎnjiǎng - pidato/ceramah), 影片 (yǐngpiàn - film/rekaman video), 影视 (yǐngshì - perfilman & pertelevisian).",
                    newWords = listOf(
                        Word("w173_17", "小于", "xiǎoyú", "Kurang dari", "Kerja", "报名参加少儿组的选手年龄必须小于十二岁。", "Bàomíng cānjiā shào'ér zǔ de xuǎnshǒu niánlíng bìxū xiǎoyú shí'èr suì.", "Peserta yang mendaftar kategori anak usianya harus kurang dari dua belas tahun."),
                        Word("w173_18", "演讲", "yǎnjiǎng", "Pidato / ceramah", "Kerja / Benda", "他的演讲充满激情，赢得了全场掌声。", "Tā de yǎnjiǎng chōngmǎn jīqíng, yíngdé le quánchǎng zhǎngshēng.", "Pidatonya penuh semangat dan mendapat tepuk tangan seluruh hadirin."),
                        Word("w173_19", "影片", "yǐngpiàn", "Film / rekaman video", "Benda", "这部纪录影片真实地展示了大自然的美丽。", "Zhè bù jìlù yǐngpiàn zhēnshí de zhǎnshì le dàzìrán de měilì.", "Film dokumenter ini menampilkan keindahan alam secara nyata."),
                        Word("w173_20", "影视", "yǐngshì", "Perfilman & pertelevisian", "Benda", "这座城市建了一个很大的影视拍摄基地。", "Zhè zuò chéngshì jiàn le yí ge hěn dà de yǐngshì pāishè jīdì.", "Kota ini membangun sebuah lokasi syuting film dan televisi yang sangat besar.")
                    ),
                    exercises = bab173Stage5Part1Exercises,
                    exercisesPart1 = bab173Stage5Part1Exercises,
                    exercisesPart2 = bab173Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_174",
            unitNumber = 174,
            title = "Sejarah, Tradisi, Warisan & Peradaban Tiongkok",
            subtitle = "Legenda, tradisi, adat istiadat, sejarah kuno, produk khas, bangsa Tionghoa, dan pengobatan tradisional HSK 5",
            bannerTitle = "Sejarah & Tradisi",
            emoji = "🏮",
            level = "Level 174 (HSK 5)",
            story = stories.getOrElse(173) { stories.first() },
            nodes = listOf(
                PathNode("u174_n1", "Legenda, Tradisi & Adat", Color(0xFFB45309), NodeIconType.CAP, isCompleted = false, lessonId = "u174_l1"),
                PathNode("u174_n2", "Tinggi, Terpisah & Kuno", Color(0xFFB45309), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u174_l2"),
                PathNode("u174_n3", "Kuno, RMB & Produk Khas", Color(0xFFB45309), NodeIconType.CAP, isCompleted = false, lessonId = "u174_l3"),
                PathNode("u174_n4", "Bersatu, Tionghoa & Agen", Color(0xFFB45309), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u174_l4"),
                PathNode("u174_n5", "Obat Herbal, TCM & Suku", Color(0xFFB45309), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u174_l5"),
                PathNode("u174_n6", "Kuis Cerita Bab 174", Color(0xFFB45309), NodeIconType.BOOK, isCompleted = false, lessonId = "u174_l1"),
                PathNode("u174_n7", "Review & Checkpoint Bab 174", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u174_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u174_l1",
                    title = "Menanggung, Legenda, Tradisi & Adat Istiadat",
                    subtitle = "Kosakata 承受, 传说, 传统, dan 风俗",
                    grammarNote = "Warisan budaya: 承受 (chéngshòu - menanggung/menahan), 传说 (chuánshuō - legenda), 传统 (chuántǒng - tradisi), 风俗 (fēngsú - adat istiadat).",
                    newWords = listOf(
                        Word("w174_1", "承受", "chéngshòu", "Menanggung / menahan", "Kerja", "这座古桥已经承受了几百年的风雨。", "Zhèzuò gǔqiáo yǐjīng chéngshòu le jǐbǎi nián de fēngyǔ.", "Jembatan tua ini telah menahan terpaan angin dan hujan selama ratusan tahun."),
                        Word("w174_2", "传说", "chuánshuō", "Legenda", "Benda / Kerja", "关于这个传统节日，民间流传着美丽的传说。", "Guānyú zhège chuántǒng jiérì, mínjiān liúchuán zhe měilì de chuánshuō.", "Tentang hari raya tradisional ini, di masyarakat beredar legenda yang indah."),
                        Word("w174_3", "传统", "chuántǒng", "Tradisi / tradisional", "Benda / Sifat", "我们应该保护和传承优秀的传统文化。", "Wǒmen yīnggāi bǎohù hé chuánchéng yōuxiù de chuántǒng wénhuà.", "Kita seharusnya melindungi dan mewariskan budaya tradisional yang luhur."),
                        Word("w174_4", "风俗", "fēngsú", "Adat istiadat", "Benda", "不同民族在过年时有各自独特的风俗。", "Bùtóng mínzú zài guònián shí yǒu gèzì dútè de fēngsú.", "Berbagai suku bangsa saat tahun baru memiliki adat istiadat unik masing-masing.")
                    ),
                    exercises = bab174Stage1Part1Exercises,
                    exercisesPart1 = bab174Stage1Part1Exercises,
                    exercisesPart2 = bab174Stage1Part2Exercises
                ),
                Lesson(
                    id = "u174_l2",
                    title = "Tinggi Besar, Terpisah, Kuno & Zaman Kuno",
                    subtitle = "Kosakata 高大, 隔, 古, dan 古代",
                    grammarNote = "Sejarah & ruang: 高大 (gāodà - tinggi besar), 隔 (gé - terpisah/berselang), 古 (gǔ - kuno/purba), 古代 (gǔdài - zaman kuno).",
                    newWords = listOf(
                        Word("w174_5", "高大", "gāodà", "Tinggi besar", "Sifat", "宫殿门口站着两棵非常高大的松树。", "Gōngdiàn ménkǒu zhàn zhe liǎng kē fēicháng gāodà de sōngshù.", "Di depan pintu istana berdiri dua pohon pinus yang sangat tinggi besar."),
                        Word("w174_6", "隔", "gé", "Terpisah / berselang", "Kerja", "我们两家只隔了一条小巷子。", "Wǒmen liǎng jiā zhǐ gé le yì tiáo xiǎo xiàngzi.", "Rumah kami berdua hanya terpisah oleh satu gang kecil."),
                        Word("w174_7", "古", "gǔ", "Kuno / purba", "Sifat", "周末我们去游览了郊区的一座古镇。", "Zhōumò wǒmen qù yóulǎn le jiāoqū de yí zuò gǔ zhèn.", "Akhir pekan kami pergi berwisata ke sebuah kota kuno di pinggiran kota."),
                        Word("w174_8", "古代", "gǔdài", "Zaman kuno", "Benda", "中国古代的四大发明影响了全世界。", "Zhōngguó gǔdài de sì dà fāmíng yǐngxiǎng le quán shìjiè.", "Empat penemuan besar zaman kuno Tiongkok memengaruhi seluruh dunia.")
                    ),
                    exercises = bab174Stage2Part1Exercises,
                    exercisesPart1 = bab174Stage2Part1Exercises,
                    exercisesPart2 = bab174Stage2Part2Exercises
                ),
                Lesson(
                    id = "u174_l3",
                    title = "Kuno Sekali, Diam-diam, RMB & Produk Khas",
                    subtitle = "Kosakata 古老, 悄悄, 人民币, dan 特产",
                    grammarNote = "Peninggalan & oleh-oleh: 古老 (gǔlǎo - tua/kuno sekali), 悄悄 (qiāoqiāo - diam-diam/pelan-pelan), 人民币 (rénmínbì - mata uang RMB), 特产 (tèchǎn - produk khas daerah).",
                    newWords = listOf(
                        Word("w174_9", "古老", "gǔlǎo", "Tua / kuno sekali", "Sifat", "这座古老的寺庙已经有一千多年历史了。", "Zhè zuò gǔlǎo de sìmiào yǐjīng yǒu yìqiān duō nián lìshǐ le.", "Kuil kuno ini sudah memiliki sejarah lebih dari seribu tahun."),
                        Word("w174_10", "悄悄", "qiāoqiāo", "Diam-diam / pelan-pelan", "Keterangan", "孩子睡着了，妈妈悄悄地关上了门。", "Háizi shuìzháo le, māma qiāoqiāo de guān shàng le mén.", "Anaknya sudah tertidur, ibu pelan-pelan menutup pintu."),
                        Word("w174_11", "人民币", "rénmínbì", "Mata uang RMB / Yuan", "Benda", "这件纪念品卖八十元人民币。", "Zhè jiàn jìniànpǐn mài bāshí yuán rénmínbì.", "Suvenir ini dijual seharga delapan puluh yuan RMB."),
                        Word("w174_12", "特产", "tèchǎn", "Produk khas daerah", "Benda", "去旅游时，我喜欢品尝当地的特产。", "Qù lǚyóu shí, wǒ xǐhuan pǐncháng dāngdì de tèchǎn.", "Saat berwisata, saya suka mencicipi produk khas setempat.")
                    ),
                    exercises = bab174Stage3Part1Exercises,
                    exercisesPart1 = bab174Stage3Part1Exercises,
                    exercisesPart2 = bab174Stage3Part2Exercises
                ),
                Lesson(
                    id = "u174_l4",
                    title = "Bersatu, Tionghoa, Bangsa Tionghoa & Agen Perantara",
                    subtitle = "Kosakata 统一, 中华, 中华民族, dan 中介",
                    grammarNote = "Identitas & layanan: 统一 (tǒngyī - bersatu/seragam), 中华 (Zhōnghuá - Tionghoa/Tiongkok), 中华民族 (Zhōnghuá mínzú - bangsa Tionghoa), 中介 (zhōngjiè - agen perantara).",
                    newWords = listOf(
                        Word("w174_13", "统一", "tǒngyī", "Bersatu / seragam", "Kerja / Sifat", "活动当天，所有志愿者都穿统一的服装。", "Huódòng dàngtiān, suǒyǒu zhìyuànzhě dōu chuān tǒngyī de fúzhuāng.", "Pada hari acara, seluruh sukarelawan memakai pakaian yang seragam."),
                        Word("w174_14", "中华", "Zhōnghuá", "Tionghoa / Tiongkok", "Benda", "中华美食在世界各地都很受欢迎。", "Zhōnghuá měishí zài shìjiè gèdì dōu hěn shòu huānyíng.", "Kuliner Tionghoa sangat digemari di berbagai penjuru dunia."),
                        Word("w174_15", "中华民族", "Zhōnghuá mínzú", "Bangsa Tionghoa", "Benda", "勤劳勇敢是中华民族的优良传统。", "Qínláo yǒnggǎn shì Zhōnghuá mínzú de yōuliáng chuántǒng.", "Rajin dan berani adalah tradisi luhur bangsa Tionghoa."),
                        Word("w174_16", "中介", "zhōngjiè", "Agen perantara", "Benda", "通过正规中介租房会更省心。", "Tōngguò zhèngguī zhōngjiè zūfáng huì gèng shěngxīn.", "Menyewa rumah melalui agen perantara resmi akan lebih tenang.")
                    ),
                    exercises = bab174Stage4Part1Exercises,
                    exercisesPart1 = bab174Stage4Part1Exercises,
                    exercisesPart2 = bab174Stage4Part2Exercises
                ),
                Lesson(
                    id = "u174_l5",
                    title = "Pertengahan, Obat Herbal, TCM & Suku Bangsa",
                    subtitle = "Kosakata 中期, 中药, 中医, dan 族",
                    grammarNote = "Kearifan pengobatan & keberagaman: 中期 (zhōngqī - pertengahan periode), 中药 (zhōngyào - obat tradisional Tiongkok), 中医 (zhōngyī - pengobatan tradisional Tiongkok), 族 (zú - suku/golongan).",
                    newWords = listOf(
                        Word("w174_17", "中期", "zhōngqī", "Pertengahan periode", "Benda", "这座古塔建于明朝中期。", "Zhè zuò gǔtǎ jiàn yú Míngcháo zhōngqī.", "Pagoda kuno ini dibangun pada pertengahan Dinasti Ming."),
                        Word("w174_18", "中药", "zhōngyào", "Obat tradisional Tiongkok", "Benda", "医生给他开了几副调理身体的中药。", "Yīshēng gěi tā kāi le jǐ fù tiáolǐ shēntǐ de zhōngyào.", "Dokter meresepkan beberapa paket obat tradisional Tiongkok untuk memulihkan tubuhnya."),
                        Word("w174_19", "中医", "zhōngyī", "Pengobatan tradisional Tiongkok", "Benda", "中医讲究预防为主和整体调理。", "Zhōngyī jiǎngjiu yùfáng wéizhǔ hé zhěngtǐ tiáolǐ.", "Pengobatan tradisional Tiongkok menekankan pencegahan dan perawatan menyeluruh."),
                        Word("w174_20", "族", "zú", "Suku / golongan", "Benda", "云南居住着很多少数民族。", "Yúnnán jūzhù zhe hěnduō shǎoshù mínzú.", "Di Yunnan tinggal banyak suku minoritas.")
                    ),
                    exercises = bab174Stage5Part1Exercises,
                    exercisesPart1 = bab174Stage5Part1Exercises,
                    exercisesPart2 = bab174Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_175",
            unitNumber = 175,
            title = "Pariwisata, Lintas Budaya & Wawasan Global",
            subtitle = "Latar belakang budaya, luar negeri, wisata alam, kurs mata uang, kartu nama, dan pertukaran global HSK 5",
            bannerTitle = "Wisata & Global",
            emoji = "🌍",
            level = "Level 175 (HSK 5)",
            story = stories.getOrElse(174) { stories.first() },
            nodes = listOf(
                PathNode("u175_n1", "Latar Belakang, Mewah & Luar Negeri", Color(0xFF047857), NodeIconType.CAP, isCompleted = false, lessonId = "u175_l1"),
                PathNode("u175_n2", "Alam Terbuka, Kurs & Bertukar", Color(0xFF047857), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u175_l2"),
                PathNode("u175_n3", "Bergaul, Diterima & Kartu Nama", Color(0xFF047857), NodeIconType.CAP, isCompleted = false, lessonId = "u175_l3"),
                PathNode("u175_n4", "Anggapan, Eksternal & Kakek", Color(0xFF047857), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u175_l4"),
                PathNode("u175_n5", "Tampilan, Nenek & Berwisata", Color(0xFF047857), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u175_l5"),
                PathNode("u175_n6", "Kuis Cerita Bab 175", Color(0xFF047857), NodeIconType.BOOK, isCompleted = false, lessonId = "u175_l1"),
                PathNode("u175_n7", "Review & Checkpoint Bab 175", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u175_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u175_l1",
                    title = "Latar Belakang, Mewah, Luar Biasa & Luar Negeri",
                    subtitle = "Kosakata 背景, 高档, 格外, dan 海外",
                    grammarNote = "Wawasan lintas negara: 背景 (bèijǐng - latar belakang), 高档 (gāodàng - mewah/kelas atas), 格外 (géwài - sangat/luar biasa), 海外 (hǎiwài - luar negeri).",
                    newWords = listOf(
                        Word("w175_1", "背景", "bèijǐng", "Latar belakang", "Benda", "了解历史背景能帮你更好地理解这座城。", "Liǎojiě lìshǐ bèijǐng néng bāng nǐ gèng hǎo de lǐjiě zhè zuò chéng.", "Memahami latar belakang sejarah bisa membantumu lebih mengenal kota ini."),
                        Word("w175_2", "高档", "gāodàng", "Mewah / kelas atas", "Sifat", "这条商业街上有不少高档酒店和餐厅。", "Zhè tiáo shāngyèjiē shàng yǒu bùshǎo gāodàng jiǔdiàn hé cāntīng.", "Di jalan komersial ini terdapat cukup banyak hotel dan restoran kelas atas."),
                        Word("w175_3", "格外", "géwài", "Sangat / luar biasa", "Keterangan", "雨后的空气显得格外清新。", "Yǔhòu de kōngqì xiǎnde géwài qīngxīn.", "Udara setelah hujan terasa luar biasa segar."),
                        Word("w175_4", "海外", "hǎiwài", "Luar negeri / seberang laut", "Benda", "她毕业后决定去海外工作两年。", "Tā bìyè hòu juédìng qù hǎiwài gōngzuò liǎng nián.", "Setelah lulus ia memutuskan pergi bekerja di luar negeri selama dua tahun.")
                    ),
                    exercises = bab175Stage1Part1Exercises,
                    exercisesPart1 = bab175Stage1Part1Exercises,
                    exercisesPart2 = bab175Stage1Part2Exercises
                ),
                Lesson(
                    id = "u175_l2",
                    title = "Mengabaikan, Luar Ruangan, Kurs & Bertukar",
                    subtitle = "Kosakata 忽视, 户外, 汇率, dan 交换",
                    grammarNote = "Perjalanan & transaksi global: 忽视 (hūshì - mengabaikan), 户外 (hùwài - luar ruangan), 汇率 (huìlǜ - nilai tukar/kurs), 交换 (jiāohuàn - bertukar).",
                    newWords = listOf(
                        Word("w175_5", "忽视", "hūshì", "Mengabaikan", "Kerja", "出门旅游时，千万不要忽视安全问题。", "Chūmén lǚyóu shí, qiānwàn búyào hūshì ānquán wèntí.", "Saat bepergian berwisata, jangan sekali-kali mengabaikan masalah keamanan."),
                        Word("w175_6", "户外", "hùwài", "Luar ruangan / alam terbuka", "Benda", "周末天气很好，非常适合进行户外活动。", "Zhōumò tiānqì hěnhǎo, fēicháng shìhé jìnxíng hùwài huódòng.", "Cuaca akhir pekan sangat bagus, sangat cocok untuk kegiatan luar ruangan."),
                        Word("w175_7", "汇率", "huìlǜ", "Nilai tukar / kurs", "Benda", "最近汇率波动比较大，换钱前先查一下。", "Zuìjìn huìlǜ bōdòng bǐjiào dà, huànqián qián xiān chá yíxià.", "Akhir-akhir ini kurs berfluktuasi cukup besar, cek dulu sebelum menukar uang."),
                        Word("w175_8", "交换", "jiāohuàn", "Bertukar", "Kerja", "会议结束后，大家互相交换了联系方式。", "Huìyì jiéshù hòu, dàjiā hùxiāng jiāohuàn le liánxì fāngshì.", "Setelah rapat selesai, semua orang saling bertukar informasi kontak.")
                    ),
                    exercises = bab175Stage2Part1Exercises,
                    exercisesPart1 = bab175Stage2Part1Exercises,
                    exercisesPart2 = bab175Stage2Part2Exercises
                ),
                Lesson(
                    id = "u175_l3",
                    title = "Bergaul, Diterima, Nama & Kartu Nama",
                    subtitle = "Kosakata 交往, 录取, 名称, dan 名片",
                    grammarNote = "Jejaring internasional: 交往 (jiāowǎng - bergaul), 录取 (lùqǔ - diterima), 名称 (míngchēng - nama/sebutan), 名片 (míngpiàn - kartu nama).",
                    newWords = listOf(
                        Word("w175_9", "交往", "jiāowǎng", "Bergaul / menjalin hubungan", "Kerja", "在国外留学时，我和很多外国同学交往。", "Zài guówài liúxué shí, wǒ hé hěnduō wàiguó tóngxué jiāowǎng.", "Saat kuliah di luar negeri, saya bergaul dengan banyak teman dari luar negeri."),
                        Word("w175_10", "录取", "lùqǔ", "Diterima (kuliah/kerja)", "Kerja", "恭喜你被这所著名大学录取了！", "Gōngxǐ nǐ bèi zhè suǒ zhùmíng dàxué lùqǔ le!", "Selamat kamu diterima di universitas ternama ini!"),
                        Word("w175_11", "名称", "míngchēng", "Nama / sebutan", "Benda", "请问这道特色菜的中文名称是什么？", "Qǐngwèn zhè dào tèsè cài de Zhōngwén míngchēng shì shénme?", "Permisi, apa nama bahasa Mandarin hidangan khas ini?"),
                        Word("w175_12", "名片", "míngpiàn", "Kartu nama", "Benda", "初次见面时，双方通常会互换名片。", "Chūcì jiànmiàn shí, shuāngfāng tōngcháng huì hùhuàn míngpiàn.", "Saat pertama kali bertemu, kedua pihak biasanya saling bertukar kartu nama.")
                    ),
                    exercises = bab175Stage3Part1Exercises,
                    exercisesPart1 = bab175Stage3Part1Exercises,
                    exercisesPart2 = bab175Stage3Part2Exercises
                ),
                Lesson(
                    id = "u175_l4",
                    title = "Menganggap Sebagai, Sepertinya, Eksternal & Kakek",
                    subtitle = "Kosakata 视为, 似乎, 外部, dan 外公",
                    grammarNote = "Perspektif & keluarga: 视为 (shìwéi - menganggap sebagai), 似乎 (sìhū - sepertinya), 外部 (wàibù - bagian luar/eksternal), 外公 (wàigōng - kakek dari ibu).",
                    newWords = listOf(
                        Word("w175_13", "视为", "shìwéi", "Menganggap sebagai", "Kerja", "当地人把这座雪山视为神圣的象征。", "Dāngdì rén bǎ zhè zuò xuěshān shìwéi shénshèng de xiàngzhēng.", "Penduduk setempat menganggap gunung bersalju ini sebagai simbol suci."),
                        Word("w175_14", "似乎", "sìhū", "Sepertinya / tampaknya", "Keterangan", "他今天似乎有点累，说话声音很小。", "Tā jīntiān sìhū yǒudiǎn lèi, shuōhuà shēngyīn hěn xiǎo.", "Hari ini ia sepertinya agak lelah, suara bicaranya pelan sekali."),
                        Word("w175_15", "外部", "wàibù", "Bagian luar / eksternal", "Benda", "这座博物馆的外部结构非常有现代感。", "Zhè zuò bówùguǎn de wàibù jiégòu fēicháng yǒu xiàndàigǎn.", "Struktur bagian luar museum ini sangat terasa modern."),
                        Word("w175_16", "外公", "wàigōng", "Kakek (dari ibu)", "Benda", "暑假时我和妈妈回去看望了外公。", "Shǔjià shí wǒ hé māma huí qù kànwàng le wàigōng.", "Saat liburan musim panas saya dan ibu pulang menjenguk kakek.")
                    ),
                    exercises = bab175Stage4Part1Exercises,
                    exercisesPart1 = bab175Stage4Part1Exercises,
                    exercisesPart2 = bab175Stage4Part2Exercises
                ),
                Lesson(
                    id = "u175_l5",
                    title = "Tampilan Luar, Nenek, Berwisata & Tiongkok-Luar Negeri",
                    subtitle = "Kosakata 外观, 外婆, 游览, dan 中外",
                    grammarNote = "Eksplorasi & dialog global: 外观 (wàiguān - tampilan luar), 外婆 (wàipó - nenek dari ibu), 游览 (yóulǎn - berwisata), 中外 (zhōngwài - Tiongkok dan luar negeri).",
                    newWords = listOf(
                        Word("w175_17", "外观", "wàiguān", "Tampilan luar", "Benda", "这款新相机的外观设计既复古又时尚。", "Zhè kuǎn xīn xiàngjī de wàiguān shèjì jì fùgǔ yòu shíshàng.", "Desain tampilan luar kamera baru ini klasik sekaligus modis."),
                        Word("w175_18", "外婆", "wàipó", "Nenek (dari ibu)", "Benda", "外婆做的家常菜是我最喜欢的味道。", "Wàipó zuò de jiāchángcài shì wǒ zuì xǐhuan de wèidào.", "Masakan rumahan buatan nenek adalah rasa yang paling saya sukai."),
                        Word("w175_19", "游览", "yóulǎn", "Berwisata / berkeliling melihat", "Kerja", "我们花了一整天时间游览这座古城。", "Wǒmen huā le yì zhěngtiān shíjiān yóulǎn zhè zuò gǔchéng.", "Kami menghabiskan waktu seharian penuh berkeliling melihat kota tua ini."),
                        Word("w175_20", "中外", "zhōngwài", "Tiongkok dan luar negeri", "Benda", "这次文化节促进了中外青年的交流。", "Zhè cì wénhuàjié cùjìn le zhōngwài qīngnián de jiāoliú.", "Festival budaya ini mendorong pertukaran pemuda Tiongkok dan luar negeri.")
                    ),
                    exercises = bab175Stage5Part1Exercises,
                    exercisesPart1 = bab175Stage5Part1Exercises,
                    exercisesPart2 = bab175Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_176",
            unitNumber = 176,
            title = "Waktu, Kronologi, Urutan & Momentum Kejadian",
            subtitle = "Jangka panjang, tahap awal, perbedaan waktu, era, kapan saja, urutan, dan momentum HSK 5",
            bannerTitle = "Waktu & Kronologi",
            emoji = "⏳",
            level = "Level 176 (HSK 5)",
            story = stories.getOrElse(175) { stories.first() },
            nodes = listOf(
                PathNode("u176_n1", "Peluang, Jangka Panjang & Awal", Color(0xFF4338CA), NodeIconType.CAP, isCompleted = false, lessonId = "u176_l1"),
                PathNode("u176_n2", "Saat Ini, Dekat & Mendadak", Color(0xFF4338CA), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u176_l2"),
                PathNode("u176_n3", "Periode, Jet Lag & Era", Color(0xFF4338CA), NodeIconType.CAP, isCompleted = false, lessonId = "u176_l3"),
                PathNode("u176_n4", "Sebelumnya, Lancar & Urutan", Color(0xFF4338CA), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u176_l4"),
                PathNode("u176_n5", "Canggih, Pihak B & Cepat Lambat", Color(0xFF4338CA), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u176_l5"),
                PathNode("u176_n6", "Kuis Cerita Bab 176", Color(0xFF4338CA), NodeIconType.BOOK, isCompleted = false, lessonId = "u176_l1"),
                PathNode("u176_n7", "Review & Checkpoint Bab 176", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u176_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u176_l1",
                    title = "Memanfaatkan, Jangka Panjang, Awal & Tahap Awal",
                    subtitle = "Kosakata 把握, 长期, 初, dan 初期",
                    grammarNote = "Momentum & perencanaan: 把握 (bǎwò - memanfaatkan/yakin), 长期 (chángqī - jangka panjang), 初 (chū - awal), 初期 (chūqī - tahap awal).",
                    newWords = listOf(
                        Word("w176_1", "把握", "bǎwò", "Memanfaatkan / yakin", "Kerja / Benda", "机会难得，我们一定要好好把握。", "Jīhuì nándé, wǒmen yídìng yào hǎohāo bǎwò.", "Kesempatan ini langka, kita pasti harus memanfaatkannya dengan baik."),
                        Word("w176_2", "长期", "chángqī", "Jangka panjang", "Benda", "长期熬夜对身体健康非常不利。", "Chángqī áoyè duì shēntǐ jiànkāng fēicháng búlì.", "Begadang dalam jangka panjang sangat buruk bagi kesehatan tubuh."),
                        Word("w176_3", "初", "chū", "Awal", "Benda", "今年年初，我开始每天早起跑步。", "Jīnnián nián chū, wǒ kāishǐ měitiān zǎoqǐ pǎobù.", "Awal tahun ini, saya mulai bangun pagi dan lari setiap hari."),
                        Word("w176_4", "初期", "chūqī", "Tahap awal", "Benda", "在项目初期，大家遇到了不少困难。", "Zài xiàngmù chūqī, dàjiā yùdào le bùshǎo kùnnan.", "Pada tahap awal proyek, semua orang menghadapi cukup banyak kesulitan.")
                    ),
                    exercises = bab176Stage1Part1Exercises,
                    exercisesPart1 = bab176Stage1Part1Exercises,
                    exercisesPart2 = bab176Stage1Part2Exercises
                ),
                Lesson(
                    id = "u176_l2",
                    title = "Setelah Itu, Saat Ini, Waktu Dekat & Mendadak",
                    subtitle = "Kosakata 此后, 此时, 近期, dan 临时",
                    grammarNote = "Penanda waktu wacana: 此后 (cǐhòu - setelah itu), 此时 (cǐshí - saat ini), 近期 (jìnqī - baru-baru ini/waktu dekat), 临时 (línshí - sementara/mendadak).",
                    newWords = listOf(
                        Word("w176_5", "此后", "cǐhòu", "Setelah itu", "Benda", "大学毕业后他去了上海，此后一直在那里工作。", "Dàxué bìyè hòu tā qù le Shànghǎi, cǐhòu yìzhí zài nàlǐ gōngzuò.", "Setelah lulus kuliah ia pergi ke Shanghai, setelah itu terus bekerja di sana."),
                        Word("w176_6", "此时", "cǐshí", "Saat ini / ketika itu", "Benda", "此时正值春节，街上到处都是喜庆的气氛。", "Cǐshí zhèngzhí Chūnjié, jiēshàng dàochù dōu shì xǐqìng de qìfēn.", "Saat ini bertepatan dengan Imlek, di jalanan penuh suasana meriah."),
                        Word("w176_7", "近期", "jìnqī", "Baru-baru ini / waktu dekat", "Benda", "近期天气变化很大，出门记得多带件衣服。", "Jìnqī tiānqì biànhuà hěn dà, chūmén jìde duō dài jiàn yīfu.", "Akhir-akhir ini cuaca banyak berubah, ingat bawa baju tambahan saat keluar."),
                        Word("w176_8", "临时", "línshí", "Sementara / mendadak", "Sifat / Keterangan", "不好意思，我临时有点急事需要处理。", "Bùhǎoyìsi, wǒ línshí yǒudiǎn jíshì xūyào chǔlǐ.", "Maaf, saya mendadak ada urusan penting yang harus diselesaikan.")
                    ),
                    exercises = bab176Stage2Part1Exercises,
                    exercisesPart1 = bab176Stage2Part1Exercises,
                    exercisesPart2 = bab176Stage2Part2Exercises
                ),
                Lesson(
                    id = "u176_l3",
                    title = "Selama, Perbedaan Waktu, Era & Masa",
                    subtitle = "Kosakata 期间, 时差, 时代, dan 时期",
                    grammarNote = "Rentang waktu & zaman: 期间 (qījiān - selama/periode), 时差 (shíchā - perbedaan waktu/jet lag), 时代 (shídài - era/zaman), 时期 (shíqī - masa/periode).",
                    newWords = listOf(
                        Word("w176_9", "期间", "qījiān", "Selama / periode", "Benda", "春节期间，火车站和机场都特别热闹。", "Chūnjié qījiān, huǒchēzhàn hé jīchǎng dōu tèbié rènao.", "Selama liburan Imlek, stasiun kereta dan bandara sangat ramai."),
                        Word("w176_10", "时差", "shíchā", "Perbedaan waktu / jet lag", "Benda", "刚飞到伦敦时，我花了两天倒时差。", "Gāng fēi dào Lúndūn shí, wǒ huā le liǎng tiān dǎo shíchā.", "Saat baru terbang ke London, saya butuh dua hari menyesuaikan jet lag."),
                        Word("w176_11", "时代", "shídài", "Era / zaman", "Benda", "互联网时代让获取知识变得前所未有地容易。", "Hùliánwǎng shídài ràng huòqǔ zhīshi biànde qiánsuǒwèiyǒu de róngyì.", "Era internet membuat akses pengetahuan menjadi jauh lebih mudah dari sebelumnya."),
                        Word("w176_12", "时期", "shíqī", "Masa / periode", "Benda", "这件瓷器是宋代时期的珍贵文物。", "Zhè jiàn cíqì shì Sòngdài shíqī de zhēnguì wénwù.", "Porselen ini adalah benda bersejarah berharga dari masa Dinasti Song.")
                    ),
                    exercises = bab176Stage3Part1Exercises,
                    exercisesPart1 = bab176Stage3Part1Exercises,
                    exercisesPart2 = bab176Stage3Part2Exercises
                ),
                Lesson(
                    id = "u176_l4",
                    title = "Sebelumnya, Searah, Kapan Saja & Berurutan",
                    subtitle = "Kosakata 事先, 顺, 随时, dan 先后",
                    grammarNote = "Urutan & kesiapan: 事先 (shìxiān - sebelumnya), 顺 (shùn - searah/lancar), 随时 (suíshí - kapan saja), 先后 (xiānhòu - berurutan/bergantian).",
                    newWords = listOf(
                        Word("w176_13", "事先", "shìxiān", "Sebelumnya / terlebih dahulu", "Benda", "如果不能来参加，请事先通知我一声。", "Rúguǒ bùnéng lái cānjiā, qǐng shìxiān tōngzhī wǒ yìshēng.", "Kalau tidak bisa datang ikut serta, tolong beri tahu saya sebelumnya."),
                        Word("w176_14", "顺", "shùn", "Searah / lancar", "Depan / Sifat", "顺着这条河往前走，就能看到公园大门。", "Shùn zhe zhè tiáo hé wǎngqián zǒu, jiù néng kàndào gōngyuán dàmén.", "Berjalan lurus mengikuti sungai ini, nanti akan terlihat gerbang taman."),
                        Word("w176_15", "随时", "suíshí", "Kapan saja", "Keterangan", "有任何需要帮忙的地方，请随时联系我。", "Yǒu rènhé xūyào bāngmáng de dìfang, qǐng suíshí liánxì wǒ.", "Jika ada hal apa pun yang butuh bantuan, silakan hubungi saya kapan saja."),
                        Word("w176_16", "先后", "xiānhòu", "Berurutan / bergantian", "Benda / Keterangan", "大家按照报名的先后顺序依次入场。", "Dàjiā ànzhào bàomíng de xiānhòu shùnxù yīcì rùchǎng.", "Semua orang masuk ruangan secara bergantian sesuai urutan pendaftaran.")
                    ),
                    exercises = bab176Stage4Part1Exercises,
                    exercisesPart1 = bab176Stage4Part1Exercises,
                    exercisesPart2 = bab176Stage4Part2Exercises
                ),
                Lesson(
                    id = "u176_l5",
                    title = "Canggih, Pihak Kedua, Periode Awal & Cepat atau Lambat",
                    subtitle = "Kosakata 先进, 乙, 早期, dan 早晚",
                    grammarNote = "Kemajuan & kronologi: 先进 (xiānjìn - maju/canggih), 乙 (yǐ - pihak kedua/B), 早期 (zǎoqī - periode awal), 早晚 (zǎowǎn - cepat atau lambat/pagi-malam).",
                    newWords = listOf(
                        Word("w176_17", "先进", "xiānjìn", "Maju / canggih", "Sifat", "这家医院引进了世界最先进的检查设备。", "Zhè jiā yīyuàn yǐnjìn le shìjiè zuì xiānjìn de jiǎnchá shèbèi.", "Rumah sakit ini mendatangkan alat pemeriksaan paling canggih di dunia."),
                        Word("w176_18", "乙", "yǐ", "Pihak kedua / B", "Benda", "合同中明确写明了甲方和乙方的责任。", "Hétong zhōng míngquè xiěmíng le jiǎ fāng hé yǐ fāng de zérèn.", "Di dalam kontrak tertulis jelas tanggung jawab Pihak A dan Pihak B."),
                        Word("w176_19", "早期", "zǎoqī", "Periode awal", "Benda", "博物馆展出了电影早期发展阶段的放映机。", "Bówùguǎn zhǎnchū le diànyǐng zǎoqī fāzhǎn jiēduàn de fàngyìngjī.", "Museum memamerkan proyektor dari periode awal perkembangan film."),
                        Word("w176_20", "早晚", "zǎowǎn", "Cepat atau lambat / pagi-malam", "Benda / Keterangan", "只要坚持练习，你早晚会说一口流利的中文。", "Zhǐyào jiānchí liànxí, nǐ zǎowǎn huì shuō yì kǒu liúlì de Zhōngwén.", "Asal konsisten berlatih, cepat atau lambat kamu pasti lancar berbahasa Mandarin.")
                    ),
                    exercises = bab176Stage5Part1Exercises,
                    exercisesPart1 = bab176Stage5Part1Exercises,
                    exercisesPart2 = bab176Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_177",
            unitNumber = 177,
            title = "Perubahan, Tren, Proses & Transformasi",
            subtitle = "Perubahan, kelebihan, kemajuan, alergi, kedaluwarsa, tren, kenaikan harga, riset, dan transformasi HSK 5",
            bannerTitle = "Tren & Transformasi",
            emoji = "📈",
            level = "Level 177 (HSK 5)",
            story = stories.getOrElse(176) { stories.first() },
            nodes = listOf(
                PathNode("u177_n1", "Perubahan, Kelebihan & Maju", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u177_l1"),
                PathNode("u177_n2", "Alergi, Kedaluwarsa & Membaik", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u177_l2"),
                PathNode("u177_n3", "Mencair, Pengolahan & Curah Hujan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u177_l3"),
                PathNode("u177_n4", "Tren, Kenaikan & Situasi", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u177_l4"),
                PathNode("u177_n5", "Riset, Pameran & Transformasi", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u177_l5"),
                PathNode("u177_n6", "Kuis Cerita Bab 177", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u177_l1"),
                PathNode("u177_n7", "Review & Checkpoint Bab 177", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u177_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u177_l1",
                    title = "Perubahan, Kelebihan, Maju & Mengganti",
                    subtitle = "Kosakata 变动, 长处, 发达, dan 更换",
                    grammarNote = "Dinamika & pembaruan: 变动 (biàndòng - perubahan), 长处 (chángchù - kelebihan), 发达 (fādá - maju/berkembang pesat), 更换 (gēnghuàn - mengganti).",
                    newWords = listOf(
                        Word("w177_1", "变动", "biàndòng", "Perubahan / pergeseran", "Kerja / Benda", "如果会议时间有变动，我会马上通知大家。", "Rúguǒ huìyì shíjiān yǒu biàndòng, wǒ huì mǎshàng tōngzhī dàjiā.", "Kalau jadwal rapat ada perubahan, saya akan segera memberi tahu semuanya."),
                        Word("w177_2", "长处", "chángchù", "Kelebihan / keunggulan", "Benda", "每个人都有自己的长处，要学会欣赏别人。", "Měigèrén dōu yǒu zìjǐ de chángchù, yào xuéhuì xīnshǎng biérén.", "Setiap orang punya kelebihannya sendiri, kita harus belajar menghargai orang lain."),
                        Word("w177_3", "发达", "fādá", "Maju / berkembang pesat", "Sifat", "这里的地铁网络非常发达，去哪儿都方便。", "Zhèlǐ de dìtiě wǎngluò fēicháng fādá, qù nǎr dōu fāngbiàn.", "Jaringan kereta bawah tanah di sini sangat maju, pergi ke mana pun praktis."),
                        Word("w177_4", "更换", "gēnghuàn", "Mengganti (baru)", "Kerja", "这台手机电池老化了，该更换一块新的了。", "Zhè tái shǒujī diànchí lǎohuà le, gāi gēnghuàn yí kuài xīn de le.", "Baterai ponsel ini sudah menua, saatnya diganti dengan yang baru.")
                    ),
                    exercises = bab177Stage1Part1Exercises,
                    exercisesPart1 = bab177Stage1Part1Exercises,
                    exercisesPart2 = bab177Stage1Part2Exercises
                ),
                Lesson(
                    id = "u177_l2",
                    title = "Alergi, Kedaluwarsa, Terlalu & Membaik",
                    subtitle = "Kosakata 过敏, 过期, 过于, dan 好转",
                    grammarNote = "Kondisi & pemulihan: 过敏 (guòmǐn - alergi), 过期 (guòqī - kedaluwarsa), 过于 (guòyú - terlalu), 好转 (hǎozhuǎn - membaik).",
                    newWords = listOf(
                        Word("w177_5", "过敏", "guòmǐn", "Alergi", "Kerja", "他对海鲜过敏，点菜时记得避开。", "Tā duì hǎixiān guòmǐn, diǎncài shí jìde bìkāi.", "Ia alergi makanan laut, ingat hindari saat memesan makanan."),
                        Word("w177_6", "过期", "guòqī", "Kedaluwarsa", "Kerja", "买食品时一定要看清楚有没有过期。", "Mǎi shípǐn shí yídìng yào kàn qīngchu yǒuméiyǒu guòqī.", "Saat membeli makanan pasti harus lihat dengan jelas apakah sudah kedaluwarsa."),
                        Word("w177_7", "过于", "guòyú", "Terlalu", "Keterangan", "别对自己要求过于严格，适当放松一下吧。", "Bié duì zìjǐ yāoqiú guòyú yángé, shìdàng fàngsōng yíxià ba.", "Jangan menuntut dirimu terlalu ketat, santai sejenak sewajarnya ya."),
                        Word("w177_8", "好转", "hǎozhuǎn", "Membaik", "Kerja", "经过一周的休息，他的感冒明显好转了。", "Jīngguò yì zhōu de xiūxi, tā de gǎnmào míngxiǎn hǎozhuǎn le.", "Setelah istirahat seminggu, flunya jelas membaik.")
                    ),
                    exercises = bab177Stage2Part1Exercises,
                    exercisesPart1 = bab177Stage2Part1Exercises,
                    exercisesPart2 = bab177Stage2Part2Exercises
                ),
                Lesson(
                    id = "u177_l3",
                    title = "Mencair, Mengolah, Curah Hujan & Melaksanakan",
                    subtitle = "Kosakata 化, 加工, 降水, dan 开展",
                    grammarNote = "Proses alam & kerja: 化 (huà - mencair/mengubah), 加工 (jiāgōng - mengolah), 降水 (jiàngshuǐ - curah hujan), 开展 (kāizhǎn - melaksanakan/menggelar).",
                    newWords = listOf(
                        Word("w177_9", "化", "huà", "Mencair / mengubah", "Kerja", "太阳出来了，路边的积雪很快就化了。", "Tàiyáng chūlái le, lùbiān de jīxuě hěnkuài jiù huà le.", "Matahari sudah keluar, tumpukan salju di pinggir jalan cepat mencair."),
                        Word("w177_10", "加工", "jiāgōng", "Mengolah / memproses", "Kerja", "这家工厂主要负责农产品的深加工。", "Zhè jiā gōngchǎng zhǔyào fùzé nóngchǎnpǐn de shēn jiāgōng.", "Pabrik ini terutama bertugas mengolah produk pertanian secara mendalam."),
                        Word("w177_11", "降水", "jiàngshuǐ", "Curah hujan", "Benda / Kerja", "气象台预测明后两天将有明显降水。", "Qìxiàngtái yùcè mínghòu liǎng tiān jiāng yǒu míngxiǎn jiàngshuǐ.", "Badan meteorologi memprediksi dua hari ke depan akan ada curah hujan yang nyata."),
                        Word("w177_12", "开展", "kāizhǎn", "Melaksanakan / menggelar", "Kerja", "学校积极开展环保主题的宣传活动。", "Xuéxiào jījí kāizhǎn huánbǎo zhǔtí de xuānchuán huódòng.", "Sekolah aktif menggelar kegiatan kampanye bertema lingkungan hidup.")
                    ),
                    exercises = bab177Stage3Part1Exercises,
                    exercisesPart1 = bab177Stage3Part1Exercises,
                    exercisesPart2 = bab177Stage3Part2Exercises
                ),
                Lesson(
                    id = "u177_l4",
                    title = "Tren, Naik Harga, Terbit & Situasi",
                    subtitle = "Kosakata 趋势, 上涨, 升, dan 形势",
                    grammarNote = "Arah perkembangan: 趋势 (qūshì - tren), 上涨 (shàngzhǎng - naik/melonjak), 升 (shēng - naik/terbit/liter), 形势 (xíngshì - situasi/kondisi).",
                    newWords = listOf(
                        Word("w177_13", "趋势", "qūshì", "Tren / kecenderungan", "Benda", "绿色出行已经成为现代城市的新趋势。", "Lǜsè chūxíng yǐjīng chéngwéi xiàndài chéngshì de xīn qūshì.", "Perjalanan ramah lingkungan telah menjadi tren baru kota modern."),
                        Word("w177_14", "上涨", "shàngzhǎng", "Naik / melonjak (harga)", "Kerja", "最近原材料价格上涨，成本也跟着提高了。", "Zuìjìn yuáncáiliào jiàgé shàngzhǎng, chéngběn yě gēnzhe tígāo le.", "Akhir-akhir ini harga bahan baku naik, biaya produksi pun ikut meningkat."),
                        Word("w177_15", "升", "shēng", "Naik / terbit / liter", "Kerja / Satuan", "清晨，太阳慢慢地从海面升了起来。", "Qīngchén, tàiyáng mànmàn de cóng hǎimiàn shēng le qǐlái.", "Pagi-pagi sekali, matahari perlahan terbit dari permukaan laut."),
                        Word("w177_16", "形势", "xíngshì", "Situasi / kondisi", "Benda", "面对复杂的经济形势，企业要灵活应对。", "Miànduì fùzá de jīngjì xíngshì, qǐyè yào línghuó yìngduì.", "Menghadapi situasi ekonomi yang rumit, perusahaan harus menyikapinya secara fleksibel.")
                    ),
                    exercises = bab177Stage4Part1Exercises,
                    exercisesPart1 = bab177Stage4Part1Exercises,
                    exercisesPart2 = bab177Stage4Part2Exercises
                ),
                Lesson(
                    id = "u177_l5",
                    title = "Riset & Pengembangan, Bertambah, Pameran & Transformasi",
                    subtitle = "Kosakata 研发, 增, 展览, dan 转变",
                    grammarNote = "Inovasi & perubahan sikap: 研发 (yánfā - riset & pengembangan), 增 (zēng - bertambah), 展览 (zhǎnlǎn - pameran), 转变 (zhuǎnbiàn - berubah/bertransformasi).",
                    newWords = listOf(
                        Word("w177_17", "研发", "yánfā", "Riset & pengembangan", "Kerja", "公司每年都投入大量资金用于新产品研发。", "Gōngsī měinián dōu tóurù dàliàng zījīn yòngyú xīn chǎnpǐn yánfā.", "Perusahaan setiap tahun menginvestasikan dana besar untuk riset dan pengembangan produk baru."),
                        Word("w177_18", "增", "zēng", "Bertambah / meningkat", "Kerja", "今年报名学习中文的学生人数只增不减。", "Jīnnián bàomíng xuéxí Zhōngwén de xuésheng rénshù zhǐ zēng bù jiǎn.", "Tahun ini jumlah siswa yang mendaftar belajar Mandarin terus bertambah tanpa berkurang."),
                        Word("w177_19", "展览", "zhǎnlǎn", "Pameran", "Benda / Kerja", "明天下午我们一起去艺术馆看摄影展览吧。", "Míngtiān xiàwǔ wǒmen yìqǐ qù yìshùguǎn kàn shèyǐng zhǎnlǎn ba.", "Besok sore ayo kita pergi ke galeri seni melihat pameran fotografi."),
                        Word("w177_20", "转变", "zhuǎnbiàn", "Berubah / bertransformasi", "Kerja", "随着年龄增长，他对生活的态度发生了转变。", "Suízhe niánlíng zēngzhǎng, tā duì shēnghuó de tàidù fāshēng le zhuǎnbiàn.", "Seiring bertambahnya usia, sikapnya terhadap hidup mengalami perubahan.")
                    ),
                    exercises = bab177Stage5Part1Exercises,
                    exercisesPart1 = bab177Stage5Part1Exercises,
                    exercisesPart2 = bab177Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_178",
            unitNumber = 178,
            title = "Sebab-Akibat, Syarat, Tujuan & Konsekuensi",
            subtitle = "Penyebab, konsekuensi, alasan, pengandaian, pengaruh, faktor, kegunaan, dan kesepakatan HSK 5",
            bannerTitle = "Logika & Akibat",
            emoji = "🔗",
            level = "Level 178 (HSK 5)",
            story = stories.getOrElse(177) { stories.first() },
            nodes = listOf(
                PathNode("u178_n1", "Penyebab, Lagu & Akibat", Color(0xFFBE185D), NodeIconType.CAP, isCompleted = false, lessonId = "u178_l1"),
                PathNode("u178_n2", "Alasan, Kabur & Nasihat", Color(0xFFBE185D), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u178_l2"),
                PathNode("u178_n3", "Mendirikan, Foto & Atur", Color(0xFFBE185D), NodeIconType.CAP, isCompleted = false, lessonId = "u178_l3"),
                PathNode("u178_n4", "Peristiwa, Soal & Sepakat", Color(0xFFBE185D), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u178_l4"),
                PathNode("u178_n5", "Faktor, Fungsi & Hingga Kini", Color(0xFFBE185D), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u178_l5"),
                PathNode("u178_n6", "Kuis Cerita Bab 178", Color(0xFFBE185D), NodeIconType.BOOK, isCompleted = false, lessonId = "u178_l1"),
                PathNode("u178_n7", "Review & Checkpoint Bab 178", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u178_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u178_l1",
                    title = "Menyebabkan, Lagu, Konsekuensi & Seandainya",
                    subtitle = "Kosakata 导致, 歌曲, 后果, dan 假如",
                    grammarNote = "Hubungan kausalitas & hipotesis: 导致 (dǎozhì - menyebabkan), 歌曲 (gēqǔ - lagu), 后果 (hòuguǒ - konsekuensi/akibat), 假如 (jiǎrú - seandainya/jika).",
                    newWords = listOf(
                        Word("w178_1", "导致", "dǎozhì", "Menyebabkan", "Kerja", "大雾天气导致许多航班延误了。", "Dàwù tiānqì dǎozhì xǔduō hángbān yánwù le.", "Cuaca berkabut tebal menyebabkan banyak penerbangan tertunda."),
                        Word("w178_2", "歌曲", "gēqǔ", "Lagu", "Benda", "这首中文歌曲的旋律非常优美。", "Zhè shǒu Zhōngwén gēqǔ de xuánlǜ fēicháng yōuměi.", "Melodi lagu berbahasa Mandarin ini sangat merdu."),
                        Word("w178_3", "后果", "hòuguǒ", "Konsekuensi / akibat", "Benda", "做任何决定前都要考虑清楚后果。", "Zuò rènhé juédìng qián dōu yào kǎolǜ qīngchu hòuguǒ.", "Sebelum mengambil keputusan apa pun harus memikirkan konsekuensinya dengan jelas."),
                        Word("w178_4", "假如", "jiǎrú", "Seandainya / jika", "Hubung", "假如明天不下雨，我们就去郊外骑车。", "Jiǎrú míngtiān bú xiàyǔ, wǒmen jiù qù jiāowài qíchē.", "Seandainya besok tidak hujan, kita pergi bersepeda ke pinggiran kota.")
                    ),
                    exercises = bab178Stage1Part1Exercises,
                    exercisesPart1 = bab178Stage1Part1Exercises,
                    exercisesPart2 = bab178Stage1Part2Exercises
                ),
                Lesson(
                    id = "u178_l2",
                    title = "Alasan, Kabur, Tatapan & Menasihati",
                    subtitle = "Kosakata 理由, 模糊, 目光, dan 劝",
                    grammarNote = "Argumen & persuasi: 理由 (lǐyóu - alasan), 模糊 (móhu - kabur/tidak jelas), 目光 (mùguāng - tatapan/pandangan), 劝 (quàn - menasihati/membujuk).",
                    newWords = listOf(
                        Word("w178_5", "理由", "lǐyóu", "Alasan", "Benda", "她给出的理由非常充分，大家都同意了。", "Tā gěi chū de lǐyóu fēicháng chōngfèn, dàjiā dōu tóngyì le.", "Alasan yang ia berikan sangat kuat, semua orang pun setuju."),
                        Word("w178_6", "模糊", "móhu", "Kabur / tidak jelas", "Sifat", "时间过得太久了，我对那件事印象很模糊。", "Shíjiān guò de tài jiǔ le, wǒ duì nà jiàn shì yìnxiàng hěn móhu.", "Waktu sudah berlalu terlalu lama, ingatan saya tentang hal itu sangat kabur."),
                        Word("w178_7", "目光", "mùguāng", "Tatapan / pandangan", "Benda", "演讲者坚定的目光让台下观众印象深刻。", "Yǎnjiǎngzhě jiāndìng de mùguāng ràng táixià guānzhòng yìnxiàng shēnkè.", "Tatapan tegas pembicara itu meninggalkan kesan mendalam bagi penonton."),
                        Word("w178_8", "劝", "quàn", "Menasihati / membujuk", "Kerja", "医生劝他戒烟并每天坚持散步。", "Yīshēng quàn tā jièyān bìng měitiān jiānchí sànbù.", "Dokter menasihatinya untuk berhenti merokok dan rutin berjalan kaki setiap hari.")
                    ),
                    exercises = bab178Stage2Part1Exercises,
                    exercisesPart1 = bab178Stage2Part1Exercises,
                    exercisesPart2 = bab178Stage2Part2Exercises
                ),
                Lesson(
                    id = "u178_l3",
                    title = "Mendirikan, Fotografi, Mengatur & Membuat",
                    subtitle = "Kosakata 设立, 摄影, 设置, dan 使得",
                    grammarNote = "Tindakan & dampak: 设立 (shèlì - mendirikan/menetapkan), 摄影 (shèyǐng - fotografi), 设置 (shèzhì - mengatur/memasang), 使得 (shǐde - membuat/mengakibatkan).",
                    newWords = listOf(
                        Word("w178_9", "设立", "shèlì", "Mendirikan / menetapkan", "Kerja", "学校为成绩优秀的学生设立了奖学金。", "Xuéxiào wèi chéngjì yōuxiù de xuésheng shèlì le jiǎngxuéjīn.", "Sekolah menyediakan beasiswa bagi siswa yang berprestasi."),
                        Word("w178_10", "摄影", "shèyǐng", "Fotografi", "Kerja / Benda", "周末他常背着相机去公园练习摄影。", "Zhōumò tā cháng bēi zhe xiàngjī qù gōngyuán liànxí shèyǐng.", "Akhir pekan ia sering membawa kamera ke taman berlatih fotografi."),
                        Word("w178_11", "设置", "shèzhì", "Mengatur / memasang", "Kerja", "为了方便乘客，车站设置了清晰的指示牌。", "Wèile fāngbiàn chéngkè, chēzhàn shèzhì le qīngxī de zhǐshìpái.", "Demi memudahkan penumpang, stasiun memasang papan petunjuk yang jelas."),
                        Word("w178_12", "使得", "shǐde", "Membuat / mengakibatkan", "Kerja", "这场大雪使得原本忙碌的城市安静了下来。", "Zhè chǎng dàxuě shǐde yuánběn mánglù de chéngshì ānjìng le xiàlái.", "Salju lebat ini membuat kota yang tadinya sibuk menjadi tenang.")
                    ),
                    exercises = bab178Stage3Part1Exercises,
                    exercisesPart1 = bab178Stage3Part1Exercises,
                    exercisesPart2 = bab178Stage3Part2Exercises
                ),
                Lesson(
                    id = "u178_l4",
                    title = "Seperti, Peristiwa, Soal & Sependapat",
                    subtitle = "Kosakata 似的, 事件, 题目, dan 一致",
                    grammarNote = "Perbandingan & kesepakatan: 似的 (shìde - seperti/bagaikan), 事件 (shìjiàn - peristiwa), 题目 (tímù - judul/soal), 一致 (yízhì - serempak/sependapat).",
                    newWords = listOf(
                        Word("w178_13", "似的", "shìde", "Seperti / bagaikan", "Partikel", "他跑得像风似的，一转眼就不见了。", "Tā pǎo de xiàng fēng shìde, yìzhuǎnyǎn jiù bújiàn le.", "Ia berlari bagaikan angin, sekejap mata sudah tidak terlihat."),
                        Word("w178_14", "事件", "shìjiàn", "Peristiwa / kejadian", "Benda", "这起突发事件引起了大家的广泛关注。", "Zhè qǐ tūfā shìjiàn yǐnqǐ le dàjiā de guǎngfàn guānzhù.", "Peristiwa mendadak ini menarik perhatian luas dari masyarakat."),
                        Word("w178_15", "题目", "tímù", "Judul / soal", "Benda", "这道思考题目很有趣，我琢磨了半天。", "Zhè dào sīkǎo tímù hěnyǒuqù, wǒ zuómo le bàntiān.", "Soal berpikir ini sangat menarik, saya memikirkannya lama sekali."),
                        Word("w178_16", "一致", "yízhì", "Serempak / sependapat", "Sifat", "经过讨论，大家的意见终于达成一致了。", "Jīngguò tǎolùn, dàjiā de yìjiàn zhōngyú dáchéng yízhì le.", "Setelah berdiskusi, pendapat semua orang akhirnya mencapai kesepakatan.")
                    ),
                    exercises = bab178Stage4Part1Exercises,
                    exercisesPart1 = bab178Stage4Part1Exercises,
                    exercisesPart2 = bab178Stage4Part2Exercises
                ),
                Lesson(
                    id = "u178_l5",
                    title = "Faktor, Kegunaan, Oleh Karena Itu & Hingga Kini",
                    subtitle = "Kosakata 因素, 用途, 由此, dan 至今",
                    grammarNote = "Kesimpulan wacana: 因素 (yīnsù - faktor), 用途 (yòngtú - kegunaan/fungsi), 由此 (yóucǐ - dari sini/oleh karena itu), 至今 (zhìjīn - hingga kini).",
                    newWords = listOf(
                        Word("w178_17", "因素", "yīnsù", "Faktor", "Benda", "决定成败的因素有很多，心态非常关键。", "Juédìng chéngbài de yīnsù yǒu hěnduō, xīntài fēicháng guānjiàn.", "Faktor yang menentukan keberhasilan ada banyak, mentalitas sangatlah kunci."),
                        Word("w178_18", "用途", "yòngtú", "Kegunaan / fungsi", "Benda", "这种天然材料的用途非常广泛。", "Zhè zhǒng tiānrán cáiliào de yòngtú fēicháng guǎngfàn.", "Kegunaan bahan alami jenis ini sangat luas."),
                        Word("w178_19", "由此", "yóucǐ", "Dari sini / oleh karena itu", "Hubung", "由此可见，提前做好准备多么重要。", "Yóucǐ kějiàn, tíqián zuòhǎo zhǔnbèi duōme zhòngyào.", "Dari sini terlihat betapa pentingnya mempersiapkan diri lebih awal."),
                        Word("w178_20", "至今", "zhìjīn", "Hingga kini", "Keterangan", "那次温暖的帮助，我至今记忆犹新。", "Nà cì wēnnuǎn de bāngzhù, wǒ zhìjīn jìyì yóuxīn.", "Bantuan yang hangat waktu itu hingga kini masih segar dalam ingatan saya.")
                    ),
                    exercises = bab178Stage5Part1Exercises,
                    exercisesPart1 = bab178Stage5Part1Exercises,
                    exercisesPart2 = bab178Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_179",
            unitNumber = 179,
            title = "Perbandingan, Kontras, Derajat & Skala Intensitas",
            subtitle = "Perumpamaan, perbedaan, tingkat, kontras, berlebihan, kemiripan, intensitas, dan penguatan HSK 5",
            bannerTitle = "Kontras & Derajat",
            emoji = "⚖️",
            level = "Level 179 (HSK 5)",
            story = stories.getOrElse(178) { stories.first() },
            nodes = listOf(
                PathNode("u179_n1", "Perumpamaan, Beda & Tingkat", Color(0xFF1D4ED8), NodeIconType.CAP, isCompleted = false, lessonId = "u179_l1"),
                PathNode("u179_n2", "Banding, Berlebihan & Amat", Color(0xFF1D4ED8), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u179_l2"),
                PathNode("u179_n3", "SIM, Serupa & Kesulitan", Color(0xFF1D4ED8), NodeIconType.CAP, isCompleted = false, lessonId = "u179_l3"),
                PathNode("u179_n4", "Sisanya, Intensitas & Kuat", Color(0xFF1D4ED8), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u179_l4"),
                PathNode("u179_n5", "Cukup, Relatif & Memperkuat", Color(0xFF1D4ED8), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u179_l5"),
                PathNode("u179_n6", "Kuis Cerita Bab 179", Color(0xFF1D4ED8), NodeIconType.BOOK, isCompleted = false, lessonId = "u179_l1"),
                PathNode("u179_n7", "Review & Checkpoint Bab 179", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u179_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u179_l1",
                    title = "Perumpamaan, Perbedaan, Tingkat & Derajat",
                    subtitle = "Kosakata 比喻, 差别, 程度, dan 度",
                    grammarNote = "Skala & nuansa: 比喻 (bǐyù - perumpamaan), 差别 (chābié - perbedaan), 程度 (chéngdù - tingkat/taraf), 度 (dù - derajat/melewati).",
                    newWords = listOf(
                        Word("w179_1", "比喻", "bǐyù", "Perumpamaan / metafora", "Benda / Kerja", "老师用一个生动的比喻解释了这个道理。", "Lǎoshī yòng yí ge shēngdòng de bǐyù jiěshì le zhè ge dàolǐ.", "Guru memakai sebuah perumpamaan yang hidup untuk menjelaskan prinsip ini."),
                        Word("w179_2", "差别", "chābié", "Perbedaan", "Benda", "这两款咖啡的口味差别非常明显。", "Zhèliǎng kuǎn kāfēi de kǒuwèi chābié fēicháng míngxiǎn.", "Perbedaan rasa kedua jenis kopi ini sangat jelas."),
                        Word("w179_3", "程度", "chéngdù", "Tingkat / taraf", "Benda", "她的汉语已经达到可以自由交流的程度。", "Tā de Hànyǔ yǐjīng dádào kěyǐ zìyóu jiāoliú de chéngdù.", "Bahasa Mandarinnya sudah mencapai tingkat bisa berkomunikasi dengan bebas."),
                        Word("w179_4", "度", "dù", "Derajat / melewati", "Satuan / Kerja", "今天室外温度只有零下五度，非常冷。", "Jīntiān shìwài wēndù zhǐyǒu língxià wǔ dù, fēicháng lěng.", "Hari ini suhu di luar ruangan hanya minus lima derajat, sangat dingin.")
                    ),
                    exercises = bab179Stage1Part1Exercises,
                    exercisesPart1 = bab179Stage1Part1Exercises,
                    exercisesPart2 = bab179Stage1Part2Exercises
                ),
                Lesson(
                    id = "u179_l2",
                    title = "Membandingkan, Masing-masing, Berlebihan & Amat",
                    subtitle = "Kosakata 对比, 分别, 过度, dan 极其",
                    grammarNote = "Kontras & intensitas tinggi: 对比 (duìbǐ - membandingkan), 分别 (fēnbié - masing-masing/berpisah), 过度 (guòdù - berlebihan), 极其 (jíqí - sangat/amat).",
                    newWords = listOf(
                        Word("w179_5", "对比", "duìbǐ", "Membandingkan / kontras", "Kerja / Benda", "通过仔细对比，我最终选了性价比更高的那款。", "Tōngguò zǐxì duìbǐ, wǒ zuìzhōng xuǎn le xìngjiàbǐ gèng gāo de nà kuǎn.", "Setelah membandingkan dengan teliti, saya akhirnya memilih yang lebih sepadan harganya."),
                        Word("w179_6", "分别", "fēnbié", "Masing-masing / berpisah", "Keterangan / Kerja", "他们两人分别负责市场推广和客户服务。", "Tāmen liǎng rén fēnbié fùzé shìchǎng tuīguǎng hé kèhù fúwù.", "Mereka berdua masing-masing bertanggung jawab atas pemasaran dan layanan pelanggan."),
                        Word("w179_7", "过度", "guòdù", "Berlebihan", "Sifat / Keterangan", "过度劳累会降低人体的免疫力。", "Guòdù láolèi huì jiàngdī réntǐ de miǎnyìlì.", "Kelelahan berlebihan dapat menurunkan daya tahan tubuh."),
                        Word("w179_8", "极其", "jíqí", "Sangat / amat", "Keterangan", "这位教授对学生的论文要求极其严格。", "Zhè wèi jiàoshòu duì xuésheng de lùnwén yāoqiú jíqí yángé.", "Profesor ini amat ketat terhadap skripsi mahasiswanya.")
                    ),
                    exercises = bab179Stage2Part1Exercises,
                    exercisesPart1 = bab179Stage2Part1Exercises,
                    exercisesPart2 = bab179Stage2Part2Exercises
                ),
                Lesson(
                    id = "u179_l3",
                    title = "SIM, Relatif, Serupa & Tingkat Kesulitan",
                    subtitle = "Kosakata 驾照, 较, 类似, dan 难度",
                    grammarNote = "Kemiripan & ukuran: 驾照 (jiàzhào - SIM), 较 (jiào - agak/relatif), 类似 (lèisì - serupa/mirip), 难度 (nándù - tingkat kesulitan).",
                    newWords = listOf(
                        Word("w179_9", "驾照", "jiàzhào", "SIM (surat izin mengemudi)", "Benda", "今年暑假我打算报驾校考驾照。", "Jīnnián shǔjià wǒ dǎsuàn bào jiàxiào kǎo jiàzhào.", "Liburan musim panas tahun ini saya berencana daftar sekolah mengemudi untuk ujian SIM."),
                        Word("w179_10", "较", "jiào", "Agak / relatif", "Keterangan", "今天的气温较昨天下降了三度。", "Jīntiān de qìwēn jiào zuótiān xiàjiàng le sān dù.", "Suhu udara hari ini turun tiga derajat dibanding kemarin."),
                        Word("w179_11", "类似", "lèisì", "Serupa / mirip", "Sifat", "我以前也遇到过类似的问题。", "Wǒ yǐqián yě yùdào guo lèisì de wèntí.", "Saya sebelumnya juga pernah menghadapi masalah serupa."),
                        Word("w179_12", "难度", "nándù", "Tingkat kesulitan", "Benda", "随着级别提高，听力题的难度也增加了。", "Suízhe jíbié tígāo, tīnglì tí de nándù yě zēngjiā le.", "Seiring naiknya level, tingkat kesulitan soal mendengar juga bertambah.")
                    ),
                    exercises = bab179Stage3Part1Exercises,
                    exercisesPart1 = bab179Stage3Part1Exercises,
                    exercisesPart2 = bab179Stage3Part2Exercises
                ),
                Lesson(
                    id = "u179_l4",
                    title = "Itu, Sisanya, Intensitas & Kuat",
                    subtitle = "Kosakata 其, 其余, 强度, dan 强烈",
                    grammarNote = "Rujukan & daya: 其 (qí - itu/-nya formal), 其余 (qíyú - sisanya/yang lain), 强度 (qiángdù - intensitas/kekuatan), 强烈 (qiángliè - kuat/hebat/tajam).",
                    newWords = listOf(
                        Word("w179_13", "其", "qí", "Itu / -nya (formal)", "Ganti", "这座园林景色优美，其设计十分巧妙。", "Zhè zuò yuánlín jǐngsè yōuměi, qí shèjì shífēn qiǎomiào.", "Taman ini pemandangannya indah, desainnya amat cerdik."),
                        Word("w179_14", "其余", "qíyú", "Sisanya / yang lain", "Ganti", "除了我和小李，其余的同学都去看电影了。", "Chúle wǒ hé Xiǎolǐ, qíyú de tóngxué dōu qù kàn diànyǐng le.", "Selain saya dan Xiao Li, teman-teman lainnya semua pergi menonton film."),
                        Word("w179_15", "强度", "qiángdù", "Intensitas / kekuatan", "Benda", "刚开始健身时，不要把运动强度调得太高。", "Gāngkāishǐ jiànshēn shí, búyào bǎ yùndòng qiángdù tiáo de tài gāo.", "Saat baru mulai fitnes, jangan atur intensitas olahraga terlalu tinggi."),
                        Word("w179_16", "强烈", "qiángliè", "Kuat / hebat / tajam", "Sifat", "中午阳光很强烈，出门最好戴太阳镜。", "Zhōngwǔ yángguāng hěn qiángliè, chūmén zuìhǎo dài tàiyángjìng.", "Siang hari sinar matahari sangat terik, sebaiknya pakai kacamata hitam saat keluar.")
                    ),
                    exercises = bab179Stage4Part1Exercises,
                    exercisesPart1 = bab179Stage4Part1Exercises,
                    exercisesPart2 = bab179Stage4Part2Exercises
                ),
                Lesson(
                    id = "u179_l5",
                    title = "Cukup, Relatif, Mirip & Memperkuat",
                    subtitle = "Kosakata 相当, 相对, 相似, dan 增强",
                    grammarNote = "Nuansa perbandingan: 相当 (xiāngdāng - cukup/lumayan), 相对 (xiāngduì - relatif), 相似 (xiāngsì - mirip/serupa), 增强 (zēngqiáng - memperkuat/meningkatkan).",
                    newWords = listOf(
                        Word("w179_17", "相当", "xiāngdāng", "Cukup / lumayan / setara", "Keterangan / Kerja", "这家新开的面馆味道相当不错。", "Zhè jiā xīn kāi de miànguǎn wèidào xiāngdāng búcuò.", "Rasa kedai mi yang baru buka ini cukup enak."),
                        Word("w179_18", "相对", "xiāngduì", "Relatif / berhadapan", "Keterangan / Kerja", "与市中心相比，郊区的生活节奏相对慢一些。", "Yǔ shìzhōngxīn xiāngbǐ, jiāoqū de shēnghuó jiézòu xiāngduì màn yìxiē.", "Dibanding pusat kota, ritme hidup di pinggiran kota relatif lebih santai."),
                        Word("w179_19", "相似", "xiāngsì", "Mirip / serupa", "Sifat", "这两座城市的气候和风景非常相似。", "Zhè liǎng zuò chéngshì de qìhòu hé fēngjǐng fēicháng xiāngsì.", "Iklim dan pemandangan kedua kota ini sangat mirip."),
                        Word("w179_20", "增强", "zēngqiáng", "Memperkuat / meningkatkan", "Kerja", "坚持每天锻炼可以有效增强体质。", "Jiānchí měitiān duànliàn kěyǐ yǒuxiào zēngqiáng tǐzhì.", "Rutin berolahraga setiap hari dapat meningkatkan kebugaran tubuh secara efektif.")
                    ),
                    exercises = bab179Stage5Part1Exercises,
                    exercisesPart1 = bab179Stage5Part1Exercises,
                    exercisesPart2 = bab179Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_180",
            unitNumber = 180,
            title = "Kuantitas, Satuan, Pengelompokan & Kelengkapan",
            subtitle = "Kata bantu bilangan, tumpukan, kelompok, kloter, seluruh, satu set, dan jumlah total HSK 5",
            bannerTitle = "Satuan & Kelompok",
            emoji = "📦",
            level = "Level 180 (HSK 5)",
            story = stories.getOrElse(179) { stories.first() },
            nodes = listOf(
                PathNode("u180_n1", "Jilid, Daftar & Tumpukan", Color(0xFF0369A1), NodeIconType.CAP, isCompleted = false, lessonId = "u180_l1"),
                PathNode("u180_n2", "Kuntum, Pasang & Baris", Color(0xFF0369A1), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u180_l2"),
                PathNode("u180_n3", "Episode, Unit & Volume", Color(0xFF0369A1), NodeIconType.CAP, isCompleted = false, lessonId = "u180_l3"),
                PathNode("u180_n4", "Batch, Seluruh & Satu Set", Color(0xFF0369A1), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u180_l4"),
                PathNode("u180_n5", "Keseluruhan & Jumlah Total", Color(0xFF0369A1), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u180_l5"),
                PathNode("u180_n6", "Kuis Cerita Bab 180", Color(0xFF0369A1), NodeIconType.BOOK, isCompleted = false, lessonId = "u180_l1"),
                PathNode("u180_n7", "Review & Checkpoint Bab 180", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u180_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u180_l1",
                    title = "Jilid, Daftar, Macet & Tumpukan",
                    subtitle = "Kosakata 册, 单, 堵, dan 堆",
                    grammarNote = "Satuan buku & tumpukan: 册 (cè - jilid), 单 (dān - tunggal/daftar), 堵 (dǔ - macet/tersumbat), 堆 (duī - tumpukan).",
                    newWords = listOf(
                        Word("w180_1", "册", "cè", "Jilid / buku", "Satuan", "这套历史丛书一共有五册。", "Zhè tào lìshǐ cóngshū yígòng yǒu wǔ cè.", "Seri buku sejarah ini seluruhnya terdiri dari lima jilid."),
                        Word("w180_2", "单", "dān", "Tunggal / daftar", "Benda / Sifat", "去超市前我先列了一张购物单。", "Qù chāoshì qián wǒ xiān liè le yì zhāng gòuwù dān.", "Sebelum ke supermarket saya membuat satu daftar belanja dulu."),
                        Word("w180_3", "堵", "dǔ", "Macet / tersumbat", "Kerja / Satuan", "早高峰路上太堵了，坐地铁更快。", "Zǎo gāofēng lùshàng tài dǔ le, zuò dìtiě gèng kuài.", "Jam sibuk pagi jalanan terlalu macet, naik kereta bawah tanah lebih cepat."),
                        Word("w180_4", "堆", "duī", "Tumpukan", "Satuan / Kerja", "书桌上摆着一大堆等待整理的文件。", "Shūzhuō shàng bǎi zhe yí dà duī děngdài zhěnglǐ de wénjiàn.", "Di atas meja kerja terdapat setumpuk besar dokumen yang menunggu dirapikan.")
                    ),
                    exercises = bab180Stage1Part1Exercises,
                    exercisesPart1 = bab180Stage1Part1Exercises,
                    exercisesPart2 = bab180Stage1Part2Exercises
                ),
                Lesson(
                    id = "u180_l2",
                    title = "Kuntum, Pasang, Batang & Baris",
                    subtitle = "Kosakata 朵, 副, 根, dan 行",
                    grammarNote = "Satuan visual presisi: 朵 (duǒ - kuntum/gumpal), 副 (fù - pasang/wakil), 根 (gēn - batang/helai/akar), 行 (háng - baris/bidang profesi).",
                    newWords = listOf(
                        Word("w180_5", "朵", "duǒ", "Kuntum / gumpal", "Satuan", "蓝天上飘着几朵雪白的云彩。", "Lántiān shàng piāo zhe jǐ duǒ xuěbái de yúncai.", "Di langit biru melayang beberapa gumpal awan putih bersih."),
                        Word("w180_6", "副", "fù", "Pasang / wakil", "Satuan / Sifat", "我刚配了一副新眼镜，看东西清楚多了。", "Wǒ gāng pèi le yí fù xīn yǎnjìng, kàn dōngxi qīngchu duō le.", "Saya baru saja membuat sepasang kacamata baru, melihat benda jauh lebih jelas."),
                        Word("w180_7", "根", "gēn", "Batang / helai / akar", "Satuan / Benda", "这棵老树的树根扎得非常深。", "Zhè kē lǎoshù de shù gēn zhā de fēicháng shēn.", "Akar pohon tua ini tertanam sangat dalam."),
                        Word("w180_8", "行", "háng", "Baris / bidang profesi", "Satuan / Benda", "请大家看屏幕上第三行的例子。", "Qǐng dàjiā kàn píngmù shàng dìsān háng de lìzi.", "Silakan semuanya lihat contoh pada baris ketiga di layar.")
                    ),
                    exercises = bab180Stage2Part1Exercises,
                    exercisesPart1 = bab180Stage2Part1Exercises,
                    exercisesPart2 = bab180Stage2Part2Exercises
                ),
                Lesson(
                    id = "u180_l3",
                    title = "Kelompok, Episode, Unit & Jumlah",
                    subtitle = "Kosakata 伙, 集, 架, dan 量",
                    grammarNote = "Pengelompokan & volume: 伙 (huǒ - kelompok), 集 (jí - episode/kumpulan), 架 (jià - unit pesawat/piano/rak), 量 (liàng - jumlah/volume).",
                    newWords = listOf(
                        Word("w180_9", "伙", "huǒ", "Kelompok / gerombolan", "Satuan", "操场上有一伙孩子正在踢足球。", "Cāochǎng shàng yǒu yì huǒ háizi zhèng zài tī zúqiú.", "Di lapangan ada sekelompok anak sedang bermain sepak bola."),
                        Word("w180_10", "集", "jí", "Episode / kumpulan", "Satuan / Benda", "这部电视剧昨晚更新了最新两集。", "Zhè bù diànshìjù zuówǎn gēngxīn le zuìxīn liǎng jí.", "Serial TV ini semalam merilis dua episode terbaru."),
                        Word("w180_11", "架", "jià", "Unit (pesawat/piano) / rak", "Satuan / Benda", "一架客机刚刚从跑道顺利起飞。", "Yí jià kèjī gānggāng cóng pǎodào shùnlì qǐfēi.", "Sebuah pesawat penumpang baru saja lepas landas dengan mulus dari landasan."),
                        Word("w180_12", "量", "liàng", "Jumlah / volume", "Benda", "近期的订单量比上个月多了一倍。", "Jìnqī de dìngdān liàng bǐ shànggèyuè duō le yí bèi.", "Jumlah pesanan baru-baru ini dua kali lipat lebih banyak dari bulan lalu.")
                    ),
                    exercises = bab180Stage3Part1Exercises,
                    exercisesPart1 = bab180Stage3Part1Exercises,
                    exercisesPart2 = bab180Stage3Part2Exercises
                ),
                Lesson(
                    id = "u180_l4",
                    title = "Kloter, Seluruh, Kawanan & Satu Set",
                    subtitle = "Kosakata 批, 全体, 群, dan 套",
                    grammarNote = "Kolektivitas: 批 (pī - gelombang/kloter/batch), 全体 (quántǐ - seluruh/segenap), 群 (qún - kawanan/grup), 套 (tào - set/stel/unit rumah).",
                    newWords = listOf(
                        Word("w180_13", "批", "pī", "Gelombang / kloter / batch", "Satuan", "新到的这批水果非常新鲜甜美。", "Xīn dào de zhè pī shuǐguǒ fēicháng xīnxiān tiánměi.", "Kloter buah yang baru datang ini sangat segar dan manis."),
                        Word("w180_14", "全体", "quántǐ", "Seluruh / segenap", "Benda", "请全体成员明天上午九点准时集合。", "Qǐng quántǐ chéngyuán míngtiān shàngwǔ jiǔdiǎn zhǔnshí jíhé.", "Mohon seluruh anggota berkumpul tepat waktu besok pukul sembilan pagi."),
                        Word("w180_15", "群", "qún", "Kawanan / grup / gerombolan", "Satuan / Benda", "公园湖面游来了一群可爱的小鸭子。", "Gōngyuán húmiàn yóu lái le yì qún kě'ài de xiǎoyāzi.", "Di permukaan danau taman berenang sekawanan bebek kecil yang lucu."),
                        Word("w180_16", "套", "tào", "Set / stel / unit rumah", "Satuan", "我打算给家里买一套新的餐具。", "Wǒ dǎsuàn gěi jiālǐ mǎi yí tào xīn de cānjù.", "Saya berencana membeli satu set peralatan makan baru untuk rumah.")
                    ),
                    exercises = bab180Stage4Part1Exercises,
                    exercisesPart1 = bab180Stage4Part1Exercises,
                    exercisesPart2 = bab180Stage4Part2Exercises
                ),
                Lesson(
                    id = "u180_l5",
                    title = "Keseluruhan, Batang, Jumlah Total & Secara Umum",
                    subtitle = "Kosakata 整体, 支, 总数, dan 总体",
                    grammarNote = "Perspektif menyeluruh: 整体 (zhěngtǐ - keseluruhan), 支 (zhī - batang/regu), 总数 (zǒngshù - jumlah total), 总体 (zǒngtǐ - secara umum).",
                    newWords = listOf(
                        Word("w180_17", "整体", "zhěngtǐ", "Keseluruhan", "Benda", "从整体上看，这份设计方案非常协调。", "Cóng zhěngtǐ shàng kàn, zhè fèn shèjì fāng'àn fēicháng xiétiáo.", "Dilihat secara keseluruhan, rancangan desain ini sangat serasi."),
                        Word("w180_18", "支", "zhī", "Batang (pena) / regu", "Satuan", "请问可以借我一支签字笔用一下吗？", "Qǐngwèn kěyǐ jiè wǒ yì zhī qiānzìbǐ yòng yíxià ma?", "Permisi, boleh saya pinjam sebatang pulpen sebentar?"),
                        Word("w180_19", "总数", "zǒngshù", "Jumlah total", "Benda", "请统计一下今天签到人员的总数。", "Qǐng tǒngjì yíxià jīntiān qiāndào rényuán de zǒngshù.", "Tolong hitung jumlah total peserta yang sudah absen hari ini."),
                        Word("w180_20", "总体", "zǒngtǐ", "Secara umum / keseluruhan", "Benda", "总体来说，这次合作给双方都带来了收获。", "Zǒngtǐ láishuō, zhè cì hézuò gěi shuāngfāng dōu dàilái le shōuhuò.", "Secara umum, kerja sama kali ini membawa hasil bagi kedua belah pihak.")
                    ),
                    exercises = bab180Stage5Part1Exercises,
                    exercisesPart1 = bab180Stage5Part1Exercises,
                    exercisesPart2 = bab180Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_181",
            unitNumber = 181,
            title = "Kemungkinan, Kepastian, Keraguan & Prediksi",
            subtitle = "Kepastian mutlak, rutin, tetap, barangkali, dapat diandalkan, stabil, prediksi, dan perumusan HSK 5",
            bannerTitle = "Kepastian & Prediksi",
            emoji = "🎯",
            level = "Level 181 (HSK 5)",
            story = stories.getOrElse(180) { stories.first() },
            nodes = listOf(
                PathNode("u181_n1", "Pasti, Esensial & Memang", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u181_l1"),
                PathNode("u181_n2", "Rutin, Tolak & Barangkali", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u181_l2"),
                PathNode("u181_n3", "Mutlak, Jelas & Andal", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u181_l3"),
                PathNode("u181_n4", "Tegas, Siapa Tahu & Stabil", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u181_l4"),
                PathNode("u181_n5", "Keraguan, Prediksi & Susun", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u181_l5"),
                PathNode("u181_n6", "Kuis Cerita Bab 181", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u181_l1"),
                PathNode("u181_n7", "Review & Checkpoint Bab 181", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u181_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u181_l1",
                    title = "Pasti, Tak Terelakkan, Esensial & Memang",
                    subtitle = "Kosakata 必, 必然, 必需, dan 的确",
                    grammarNote = "Modalitas kepastian: 必 (bì - pasti/harus), 必然 (bìrán - tak terelakkan), 必需 (bìxū - sangat dibutuhkan/esensial), 的确 (díquè - memang/sungguh).",
                    newWords = listOf(
                        Word("w181_1", "必", "bì", "Pasti / harus", "Keterangan", "只要付出努力，将来必有收获。", "Zhǐyào fùchū nǔlì, jiānglái bì yǒu shōuhuò.", "Asal mencurahkan usaha, kelak pasti akan ada hasilnya."),
                        Word("w181_2", "必然", "bìrán", "Pasti / tak terelakkan", "Sifat / Keterangan", "长期坚持锻炼，身体必然会越来越好。", "Chángqī jiānchí duànliàn, shēntǐ bìrán huì yuèláiyuè hǎo.", "Rutin berolahraga jangka panjang, tubuh pasti akan semakin sehat."),
                        Word("w181_3", "必需", "bìxū", "Sangat dibutuhkan / esensial", "Kerja", "阳光、空气和水是生命必需的条件。", "Yángguāng, kōngqì hé shuǐ shì shēngmìng bìxū de tiáojiàn.", "Sinar matahari, udara, dan air adalah syarat yang sangat dibutuhkan kehidupan."),
                        Word("w181_4", "的确", "díquè", "Memang / sungguh", "Keterangan", "你说得对，这个办法的确更省时间。", "Nǐ shuō de duì, zhège bànfǎ díquè gèng shěng shíjiān.", "Kamu benar, cara ini memang lebih hemat waktu.")
                    ),
                    exercises = bab181Stage1Part1Exercises,
                    exercisesPart1 = bab181Stage1Part1Exercises,
                    exercisesPart2 = bab181Stage1Part2Exercises
                ),
                Lesson(
                    id = "u181_l2",
                    title = "Berkala, Menolak, Tetap & Barangkali",
                    subtitle = "Kosakata 定期, 否定, 固定, dan 或许",
                    grammarNote = "Keteraturan & kemungkinan: 定期 (dìngqī - berkala/rutin), 否定 (fǒudìng - menolak/menyangkal), 固定 (gùdìng - tetap), 或许 (huòxǔ - mungkin/barangkali).",
                    newWords = listOf(
                        Word("w181_5", "定期", "dìngqī", "Berkala / rutin", "Kerja / Sifat", "为了健康，成年人最好每年定期体检。", "Wèile jiànkāng, chéngniánrén zuìhǎo měinián dìngqī tǐjiǎn.", "Demi kesehatan, orang dewasa sebaiknya cek kesehatan rutin setiap tahun."),
                        Word("w181_6", "否定", "fǒudìng", "Menolak / menyangkal", "Kerja", "不要因为一次失败就否定自己的能力。", "Búyào yīnwèi yí cì shībài jiù fǒudìng zìjǐ de nénglì.", "Jangan karena sekali gagal lalu menyangkal kemampuan dirimu sendiri."),
                        Word("w181_7", "固定", "gùdìng", "Tetap / terpaku", "Sifat / Kerja", "这家咖啡馆每天都有固定的营业时间。", "Zhèjiā kāfēiguǎn měitiān dōu yǒu gùdìng de yíngyè shíjiān.", "Kafe ini setiap hari memiliki jam buka yang tetap."),
                        Word("w181_8", "或许", "huòxǔ", "Mungkin / barangkali", "Keterangan", "换一个角度思考，或许会有新的发现。", "Huàn yí ge jiǎodù sīkǎo, huòxǔ huì yǒu xīn de fāxiàn.", "Berpikir dari sudut pandang lain, barangkali akan ada temuan baru.")
                    ),
                    exercises = bab181Stage2Part1Exercises,
                    exercisesPart1 = bab181Stage2Part1Exercises,
                    exercisesPart2 = bab181Stage2Part2Exercises
                ),
                Lesson(
                    id = "u181_l3",
                    title = "Sungguh, Mutlak, Terlihat Jelas & Dapat Diandalkan",
                    subtitle = "Kosakata 简直, 绝对, 可见, dan 可靠",
                    grammarNote = "Penekanan & keandalan: 简直 (jiǎnzhí - sungguh/benar-benar), 绝对 (juéduì - mutlak/sama sekali), 可见 (kějiàn - terlihat jelas bahwa), 可靠 (kěkào - dapat diandalkan).",
                    newWords = listOf(
                        Word("w181_9", "简直", "jiǎnzhí", "Sungguh / benar-benar", "Keterangan", "这里的风景美得简直像画一样。", "Zhèlǐ de fēngjǐng měi de jiǎnzhí xiàng huà yíyàng.", "Pemandangan di sini indahnya sungguh seperti lukisan."),
                        Word("w181_10", "绝对", "juéduì", "Mutlak / sama sekali", "Keterangan / Sifat", "请放心，这个秘密我绝对不会告诉别人。", "Qǐng fàngxīn, zhège mìmì wǒ juéduì búhuì gàosu biérén.", "Tenang saja, rahasia ini sama sekali tidak akan saya beri tahu orang lain."),
                        Word("w181_11", "可见", "kějiàn", "Terlihat jelas bahwa", "Hubung", "店门口排了长队，可见这里的菜很好吃。", "Diàn ménkǒu pái le chángduì, kějiàn zhèlǐ de cài hěn hǎochī.", "Di depan kedai antre panjang, terlihat jelas masakan di sini sangat enak."),
                        Word("w181_12", "可靠", "kěkào", "Dapat diandalkan", "Sifat", "他做事认真负责，是个非常可靠的伙伴。", "Tā zuòshì rènzhēn fùzé, shì ge fēicháng kěkào de huǒbàn.", "Ia bekerja serius dan bertanggung jawab, adalah rekan yang sangat dapat diandalkan.")
                    ),
                    exercises = bab181Stage3Part1Exercises,
                    exercisesPart1 = bab181Stage3Part1Exercises,
                    exercisesPart2 = bab181Stage3Part2Exercises
                ),
                Lesson(
                    id = "u181_l4",
                    title = "Jelas, Memastikan, Siapa Tahu & Stabil",
                    subtitle = "Kosakata 明确, 确定, 说不定, dan 稳定",
                    grammarNote = "Kepastian vs ketidakpastian: 明确 (míngquè - jelas/tegas), 确定 (quèdìng - memastikan/pasti), 说不定 (shuōbudìng - siapa tahu), 稳定 (wěndìng - stabil).",
                    newWords = listOf(
                        Word("w181_13", "明确", "míngquè", "Jelas / tegas", "Sifat / Kerja", "我们首先要明确这次活动的主要目标。", "Wǒmen shǒuxiān yào míngquè zhè cì huódòng de zhǔyào mùbiāo.", "Pertama-tama kita harus memperjelas tujuan utama acara ini."),
                        Word("w181_14", "确定", "quèdìng", "Memastikan / pasti", "Kerja", "你确定明天下午有空一起喝咖啡吗？", "Nǐ quèdìng míngtiān xiàwǔ yǒukòng yìqǐ hē kāfēi ma?", "Kamu yakin besok sore ada waktu kosong untuk ngopi bareng?"),
                        Word("w181_15", "说不定", "shuōbudìng", "Siapa tahu / barangkali", "Keterangan", "带上雨伞吧，下午说不定会突然下雨。", "Dàishàng yǔsǎn ba, xiàwǔ shuōbudìng huì tūrán xiàyǔ.", "Bawa payung saja ya, sore nanti siapa tahu tiba-tiba turun hujan."),
                        Word("w181_16", "稳定", "wěndìng", "Stabil / mantap", "Sifat / Kerja", "这台新路由器的无线信号非常稳定。", "Zhè tái xīn lùyóuqì de wúxiàn xìnhào fēicháng wěndìng.", "Sinyal Wi-Fi dari router baru ini sangat stabil.")
                    ),
                    exercises = bab181Stage4Part1Exercises,
                    exercisesPart1 = bab181Stage4Part1Exercises,
                    exercisesPart2 = bab181Stage4Part2Exercises
                ),
                Lesson(
                    id = "u181_l5",
                    title = "Keraguan, Memprediksi, Memperkirakan & Merumuskan",
                    subtitle = "Kosakata 疑问, 预测, 预计, dan 制定",
                    grammarNote = "Perencanaan berbasis prediksi: 疑问 (yíwèn - keraguan/pertanyaan), 预测 (yùcè - memprediksi), 预计 (yùjì - memperkirakan), 制定 (zhìdìng - merumuskan/menyusun).",
                    newWords = listOf(
                        Word("w181_17", "疑问", "yíwèn", "Keraguan / pertanyaan", "Benda", "如果对合同条款有任何疑问，请随时提问。", "Rúguǒ duì hétong tiáokuǎn yǒu rènhé yíwèn, qǐng suíshí tíwèn.", "Jika ada keraguan apa pun tentang isi kontrak, silakan bertanya kapan saja."),
                        Word("w181_18", "预测", "yùcè", "Memprediksi / meramalkan", "Kerja / Benda", "专家预测今年旅游市场将迎来新一轮增长。", "Zhuānjiā yùcè jīnnián lǚyóu shìchǎng jiāng yínglái xīn yì lún zēngzhǎng.", "Para ahli memprediksi pasar pariwisata tahun ini akan mengalami gelombang pertumbuhan baru."),
                        Word("w181_19", "预计", "yùjì", "Memperkirakan", "Kerja", "这次航班预计在晚上九点抵达机场。", "Zhè cì hángbān yùjì zài wǎnshang jiǔdiǎn dǐdá jīchǎng.", "Penerbangan ini diperkirakan tiba di bandara pukul sembilan malam."),
                        Word("w181_20", "制定", "zhìdìng", "Merumuskan / menyusun", "Kerja", "新学期开始了，我为自己制定了学习计划。", "Xīn xuéqī kāishǐ le, wǒ wèi zìjǐ zhìdìng le xuéxí jìhuà.", "Semester baru sudah mulai, saya menyusun rencana belajar untuk diri sendiri.")
                    ),
                    exercises = bab181Stage5Part1Exercises,
                    exercisesPart1 = bab181Stage5Part1Exercises,
                    exercisesPart2 = bab181Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_182",
            unitNumber = 182,
            title = "Kata Penghubung, Transisi & Kohesi Paragraf",
            subtitle = "Konjungsi lanjutan, kalau tidak, sehingga, berulang kali, menghubungkan, bagaimana kalau, serta, dan oleh karena itu HSK 5",
            bannerTitle = "Kohesi & Transisi",
            emoji = "🔀",
            level = "Level 182 (HSK 5)",
            story = stories.getOrElse(181) { stories.first() },
            nodes = listOf(
                PathNode("u182_n1", "Simpan, Kalau Tidak & Sehingga", Color(0xFF0E7490), NodeIconType.CAP, isCompleted = false, lessonId = "u182_l1"),
                PathNode("u182_n2", "Berulang, Salin & Ataupun", Color(0xFF0E7490), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u182_l2"),
                PathNode("u182_n3", "Serta, Kategori & Hubungkan", Color(0xFF0E7490), NodeIconType.CAP, isCompleted = false, lessonId = "u182_l3"),
                PathNode("u182_n4", "Utus, Sama & Sekilas", Color(0xFF0E7490), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u182_l4"),
                PathNode("u182_n5", "Bagaimana Kalau & Oleh Karena Itu", Color(0xFF0E7490), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u182_l5"),
                PathNode("u182_n6", "Kuis Cerita Bab 182", Color(0xFF0E7490), NodeIconType.BOOK, isCompleted = false, lessonId = "u182_l1"),
                PathNode("u182_n7", "Review & Checkpoint Bab 182", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u182_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u182_l1",
                    title = "Mempertahankan, Kalau Tidak, Sehingga & Mendorong",
                    subtitle = "Kosakata 保留, 不然, 从而, dan 带动",
                    grammarNote = "Kohesi sebab-akibat: 保留 (bǎoliú - mempertahankan/menyimpan), 不然 (bùrán - kalau tidak), 从而 (cóng'ér - sehingga), 带动 (dàidòng - mendorong/menggerakkan).",
                    newWords = listOf(
                        Word("w182_1", "保留", "bǎoliú", "Mempertahankan / menyimpan", "Kerja", "请保留好购物小票，方便以后退换。", "Qǐng bǎoliú hǎo gòuwù xiǎopiào, fāngbiàn yǐhòu tuìhuàn.", "Tolong simpan baik-baik struk belanja agar mudah jika nanti ingin menukar."),
                        Word("w182_2", "不然", "bùrán", "Kalau tidak", "Hubung", "我们得抓紧出发了，不然路上会很堵。", "Wǒmen děi zhuājǐn chūfā le, bùrán lùshàng huì hěn dǔ.", "Kita harus segera berangkat, kalau tidak di jalan akan sangat macet."),
                        Word("w182_3", "从而", "cóng'ér", "Sehingga / dengan demikian", "Hubung", "他改进了工作流程，从而大大节省了时间。", "Tā gǎijìn le gōngzuò liúchéng, cóng'ér dàdà jiéshěng le shíjiān.", "Ia menyempurnakan alur kerja sehingga menghemat banyak waktu."),
                        Word("w182_4", "带动", "dàidòng", "Mendorong / menggerakkan", "Kerja", "旅游业的发展带动了当地餐饮和住宿。", "Lǚyóuyè de fāzhǎn dàidòng le dāngdì cānyǐn hé zhùsù.", "Perkembangan pariwisata mendorong sektor kuliner dan penginapan setempat.")
                    ),
                    exercises = bab182Stage1Part1Exercises,
                    exercisesPart1 = bab182Stage1Part1Exercises,
                    exercisesPart2 = bab182Stage1Part2Exercises
                ),
                Lesson(
                    id = "u182_l2",
                    title = "Memindahkan, Berulang Kali, Menyalin & Ataupun",
                    subtitle = "Kosakata 调(diào), 反复, 复制, dan 或是",
                    grammarNote = "Variasi & pengulangan: 调 (diào - memindahkan/nada), 反复 (fǎnfù - berulang kali), 复制 (fùzhì - menyalin), 或是 (huòshì - ataupun).",
                    newWords = listOf(
                        Word("w182_5", "调", "diào", "Memindahkan / nada", "Kerja / Benda", "下个月他将被调到上海分公司工作。", "Xiàgèyuè tā jiāng bèi diào dào Shànghǎi fēngōngsī gōngzuò.", "Bulan depan ia akan dipindahkan bekerja ke cabang Shanghai."),
                        Word("w182_6", "反复", "fǎnfù", "Berulang kali", "Keterangan", "这篇演讲稿我已经反复修改了好几遍。", "Zhè piān yǎnjiǎnggǎo wǒ yǐjīng fǎnfù xiūgǎi le hǎo jǐ biàn.", "Naskah pidato ini sudah saya revisi berulang kali beberapa kali."),
                        Word("w182_7", "复制", "fùzhì", "Menyalin", "Kerja", "你可以直接复制这段链接发给朋友。", "Nǐ kěyǐ zhíjiē fùzhì zhè duàn liànjiē fā gěi péngyou.", "Kamu bisa langsung menyalin tautan ini dan mengirimkannya ke teman."),
                        Word("w182_8", "或是", "huòshì", "Ataupun / atau", "Hubung", "周末我通常在家看书，或是去公园散步。", "Zhōumò wǒ tōngcháng zàijiā kànshū, huòshì qù gōngyuán sànbù.", "Akhir pekan saya biasanya membaca di rumah, ataupun jalan-jalan ke taman.")
                    ),
                    exercises = bab182Stage2Part1Exercises,
                    exercisesPart1 = bab182Stage2Part1Exercises,
                    exercisesPart2 = bab182Stage2Part2Exercises
                ),
                Lesson(
                    id = "u182_l3",
                    title = "Serta, Mendekati, Kategori & Menghubungkan",
                    subtitle = "Kosakata 及, 接近, 类, dan 连接",
                    grammarNote = "Koneksi & klasifikasi: 及 (jí - serta/dan), 接近 (jiējìn - mendekati/hampir), 类 (lèi - jenis/kategori), 连接 (liánjiē - menghubungkan).",
                    newWords = listOf(
                        Word("w182_9", "及", "jí", "Serta / dan / mencapai", "Hubung", "请携带身份证及相关证明材料来办理。", "Qǐng xiédài shēnfènzhèng jí xiāngguān zhèngmíng cáiliào lái bànlǐ.", "Harap bawa KTP serta dokumen pendukung terkait untuk mengurusnya."),
                        Word("w182_10", "接近", "jiējìn", "Mendekati / hampir", "Kerja", "现在已经接近中午了，我们先去吃午饭吧。", "Xiànzài yǐjīng jiējìn zhōngwǔ le, wǒmen xiān qù chī wǔfàn ba.", "Sekarang sudah mendekati tengah hari, ayo kita makan siang dulu."),
                        Word("w182_11", "类", "lèi", "Jenis / kategori", "Benda / Satuan", "书店把图书分成了文学、科技等几大类。", "Shūdiàn bǎ túshū fēnchéng le wénxué, kējì děng jǐ dà lèi.", "Toko buku membagi buku menjadi beberapa kategori besar seperti sastra dan teknologi."),
                        Word("w182_12", "连接", "liánjiē", "Menghubungkan", "Kerja", "这座大桥把河的两岸紧密地连接起来。", "Zhè zuò dàqiáo bǎ hé de liǎng'àn jǐnmì de liánjiē qǐlái.", "Jembatan besar ini menghubungkan kedua tepi sungai dengan erat.")
                    ),
                    exercises = bab182Stage3Part1Exercises,
                    exercisesPart1 = bab182Stage3Part1Exercises,
                    exercisesPart2 = bab182Stage3Part2Exercises
                ),
                Lesson(
                    id = "u182_l4",
                    title = "Mengutus, Sama, Pasrah & Sekilas",
                    subtitle = "Kosakata 派, 同, 无奈, dan 眼",
                    grammarNote = "Relasi & ekspresi wacana: 派 (pài - mengutus/aliran), 同 (tóng - sama/bersama), 无奈 (wúnài - tak berdaya/pasrah), 眼 (yǎn - mata/sekilas).",
                    newWords = listOf(
                        Word("w182_13", "派", "pài", "Mengutus / aliran", "Kerja / Benda", "公司决定派小张去参加这次行业交流会。", "Gōngsī juédìng pài Xiǎozhāng qù cānjiā zhè cì hángyè jiāoliúhuì.", "Perusahaan memutuskan mengutus Xiao Zhang menghadiri forum industri ini."),
                        Word("w182_14", "同", "tóng", "Sama / bersama", "Sifat / Depan", "虽然观点不同，但我们仍是好朋友。", "Suīrán guāndiǎn bùtóng, dàn wǒmen réng shì hǎo péngyou.", "Meskipun sudut pandang tidak sama, kami tetap teman baik."),
                        Word("w182_15", "无奈", "wúnài", "Tak berdaya / pasrah", "Sifat", "车票卖完了，他只好无奈地改坐明天的车。", "Chēpiào mài wán le, tā zhǐhǎo wúnài de gǎi zuò míngtiān de chē.", "Tiket kereta habis terjual, ia terpaksa pasrah mengganti naik kereta besok."),
                        Word("w182_16", "眼", "yǎn", "Mata / sekilas", "Benda / Satuan", "麻烦你帮我看一眼这份表格对不对。", "Máfan nǐ bāng wǒ kàn yì yǎn zhè fèn biǎogé duìbuduì.", "Boleh minta tolong lihat sekilas apakah formulir ini sudah benar?")
                    ),
                    exercises = bab182Stage4Part1Exercises,
                    exercisesPart1 = bab182Stage4Part1Exercises,
                    exercisesPart2 = bab182Stage4Part2Exercises
                ),
                Lesson(
                    id = "u182_l5",
                    title = "Bagaimana Kalau, Kalau Bukan Karena, Serta & Oleh Karena Itu",
                    subtitle = "Kosakata 要不, 要不是, 以及, dan 因而",
                    grammarNote = "Konjungsi percakapan & formal: 要不 (yàobù - bagaimana kalau), 要不是 (yàobúshì - kalau bukan karena), 以及 (yǐjí - serta), 因而 (yīn'ér - oleh karena itu).",
                    newWords = listOf(
                        Word("w182_17", "要不", "yàobù", "Bagaimana kalau / atau", "Hubung", "外面下雨了，要不我们改天再去爬山吧。", "Wàimiàn xiàyǔ le, yàobù wǒmen gǎitiān zài qù páshān ba.", "Di luar turun hujan, bagaimana kalau kita lain hari saja mendaki gunungnya."),
                        Word("w182_18", "要不是", "yàobúshì", "Kalau bukan karena", "Hubung", "要不是你及时提醒，我差点忘带护照了。", "Yàobúshì nǐ jíshí tíxǐng, wǒ chàdiǎn wàng dài hùzhào le.", "Kalau bukan karena kamu mengingatkan tepat waktu, saya hampir lupa bawa paspor."),
                        Word("w182_19", "以及", "yǐjí", "Serta / dan juga", "Hubung", "这里适合散步、跑步以及周末家庭野餐。", "Zhèlǐ shìhé sànbù, pǎobù yǐjí zhōumò jiātíng yěcān.", "Di sini cocok untuk jalan santai, lari, serta piknik keluarga akhir pekan."),
                        Word("w182_20", "因而", "yīn'ér", "Oleh karena itu / sehingga", "Hubung", "这家店菜品新鲜又实惠，因而回头客特别多。", "Zhè jiā diàn càipǐn xīnxiān yòu shíhuì, yīn'ér huítóukè tèbié duō.", "Kedai ini makanannya segar dan terjangkau, oleh karena itu pelanggannya sangat banyak.")
                    ),
                    exercises = bab182Stage5Part1Exercises,
                    exercisesPart1 = bab182Stage5Part1Exercises,
                    exercisesPart2 = bab182Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_183",
            unitNumber = 183,
            title = "Tindakan Kompleks, Interaksi & Penyelesaian",
            subtitle = "Menjaga, menangani, turun tangan, membagikan, interaksi, menyesuaikan, memajukan, dan menyikapi HSK 5",
            bannerTitle = "Aksi & Penyelesaian",
            emoji = "🛠️",
            level = "Level 183 (HSK 5)",
            story = stories.getOrElse(182) { stories.first() },
            nodes = listOf(
                PathNode("u183_n1", "Menjaga, Berlanjut & Tangani", Color(0xFFB45309), NodeIconType.CAP, isCompleted = false, lessonId = "u183_l1"),
                PathNode("u183_n2", "Kerjakan, Sikapi & Wajar", Color(0xFFB45309), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u183_l2"),
                PathNode("u183_n3", "Interaksi, Ikat & Setel", Color(0xFFB45309), NodeIconType.CAP, isCompleted = false, lessonId = "u183_l3"),
                PathNode("u183_n4", "Sesuaikan, Dorong & Utuh", Color(0xFFB45309), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u183_l4"),
                PathNode("u183_n5", "Bergaul, Bertindak & Hadapi", Color(0xFFB45309), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u183_l5"),
                PathNode("u183_n6", "Kuis Cerita Bab 183", Color(0xFFB45309), NodeIconType.BOOK, isCompleted = false, lessonId = "u183_l1"),
                PathNode("u183_n7", "Review & Checkpoint Bab 183", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u183_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u183_l1",
                    title = "Menjaga, Berlangsung Terus, Berada & Menangani",
                    subtitle = "Kosakata 保持, 持续, 处(chǔ), dan 处理",
                    grammarNote = "Konsistensi & solusi: 保持 (bǎochí - menjaga), 持续 (chíxù - berlangsung terus), 处 (chǔ - berada/bergaul), 处理 (chǔlǐ - menangani/menyelesaikan).",
                    newWords = listOf(
                        Word("w183_1", "保持", "bǎochí", "Menjaga / mempertahankan", "Kerja", "在图书馆看书时，请大家保持安静。", "Zài túshūguǎn kànshū shí, qǐng dàjiā bǎochí ānjìng.", "Saat membaca di perpustakaan, mohon semuanya menjaga ketenangan."),
                        Word("w183_2", "持续", "chíxù", "Berlangsung terus", "Kerja", "这场精彩的音乐会持续了将近三个小时。", "Zhè chǎng jīngcǎi de yīnyuèhuì chíxù le jiāngjìn sān ge xiǎoshí.", "Konser musik yang memukau ini berlangsung hampir tiga jam."),
                        Word("w183_3", "处", "chǔ", "Berada / bergaul", "Kerja", "即使处在困难时期，我们也不能轻言放弃。", "Jíshǐ chǔ zài kùnnan shíqī, wǒmen yě bùnéng qīngyán fàngqì.", "Meskipun berada di masa sulit, kita tidak boleh mudah menyerah."),
                        Word("w183_4", "处理", "chǔlǐ", "Menangani / menyelesaikan", "Kerja", "他非常擅长处理各种突发情况。", "Tā fēicháng shàncháng chǔlǐ gèzhǒng tūfā qíngkuàng.", "Ia sangat mahir menangani berbagai situasi mendadak.")
                    ),
                    exercises = bab183Stage1Part1Exercises,
                    exercisesPart1 = bab183Stage1Part1Exercises,
                    exercisesPart2 = bab183Stage1Part2Exercises
                ),
                Lesson(
                    id = "u183_l2",
                    title = "Mulai Mengerjakan, Memperlakukan, Membagikan & Wajar",
                    subtitle = "Kosakata 动手, 对待, 分配, dan 合理",
                    grammarNote = "Inisiatif & keadilan: 动手 (dòngshǒu - mulai mengerjakan sendiri), 对待 (duìdài - memperlakukan), 分配 (fēnpèi - membagikan), 合理 (hélǐ - wajar/masuk akal).",
                    newWords = listOf(
                        Word("w183_5", "动手", "dòngshǒu", "Mulai mengerjakan sendiri", "Kerja", "周末我喜欢自己动手做几道家常菜。", "Zhōumò wǒ xǐhuan zìjǐ dòngshǒu zuò jǐ dào jiāchángcài.", "Akhir pekan saya suka turun tangan sendiri memasak beberapa masakan rumahan."),
                        Word("w183_6", "对待", "duìdài", "Memperlakukan / menyikapi", "Kerja", "她对待工作一直非常认真和细致。", "Tā duìdài gōngzuò yìzhí fēicháng rènzhēn hé xìzhì.", "Ia selalu menyikapi pekerjaan dengan sangat serius dan teliti."),
                        Word("w183_7", "分配", "fēnpèi", "Membagikan / mengalokasikan", "Kerja", "组长合理地分配了每位成员的任务。", "Zǔzhǎng hélǐ de fēnpèi le měi wèi chéngyuán de rènwu.", "Ketua kelompok membagikan tugas setiap anggota secara wajar."),
                        Word("w183_8", "合理", "hélǐ", "Wajar / masuk akal", "Sifat", "你提的这个建议非常合理，我完全赞成。", "Nǐ tí de zhège jiànyì fēicháng hélǐ, wǒ wánquán zànchéng.", "Saran yang kamu ajukan ini sangat masuk akal, saya sepenuhnya setuju.")
                    ),
                    exercises = bab183Stage2Part1Exercises,
                    exercisesPart1 = bab183Stage2Part1Exercises,
                    exercisesPart2 = bab183Stage2Part2Exercises
                ),
                Lesson(
                    id = "u183_l3",
                    title = "Interaksi, Mengikat, Berturut-turut & Menyetel",
                    subtitle = "Kosakata 互动, 系(jì), 连续, dan 调(tiáo)",
                    grammarNote = "Aksi harian & keteraturan: 互动 (hùdòng - interaksi), 系 (jì - mengikat/memasang sabuk), 连续 (liánxù - berturut-turut), 调 (tiáo - menyetel/mengatur).",
                    newWords = listOf(
                        Word("w183_9", "互动", "hùdòng", "Interaksi / berinteraksi", "Kerja / Benda", "课堂上老师经常设计有趣的互动游戏。", "Kètáng shàng lǎoshī jīngcháng shèjì yǒuqù de hùdòng yóuxì.", "Di kelas guru sering merancang permainan interaktif yang menarik."),
                        Word("w183_10", "系", "jì", "Mengikat / memasang (sabuk)", "Kerja", "上车后请大家系好安全带。", "Shàngchē hòu qǐng dàjiā jì hǎo ānquándài.", "Setelah naik mobil mohon semuanya memasang sabuk pengaman dengan baik."),
                        Word("w183_11", "连续", "liánxù", "Berturut-turut", "Kerja / Keterangan", "他已经连续三年获得优秀员工称号了。", "Tā yǐjīng liánxù sān nián huòdé yōuxiù yuángōng chēnghào le.", "Ia sudah tiga tahun berturut-turut meraih gelar karyawan teladan."),
                        Word("w183_12", "调", "tiáo", "Menyetel / mengatur", "Kerja", "请把手机屏幕的亮度调暗一点。", "Qǐng bǎ shǒujī píngmù de liàngdù tiáo àn yìdiǎn.", "Tolong atur kecerahan layar ponsel sedikit lebih redup.")
                    ),
                    exercises = bab183Stage3Part1Exercises,
                    exercisesPart1 = bab183Stage3Part1Exercises,
                    exercisesPart2 = bab183Stage3Part2Exercises
                ),
                Lesson(
                    id = "u183_l4",
                    title = "Menyesuaikan, Mendorong, Memajukan & Utuh",
                    subtitle = "Kosakata 调整, 推动, 推进, dan 完整",
                    grammarNote = "Eksekusi proyek: 调整 (tiáozhěng - menyesuaikan), 推动 (tuīdòng - mendorong), 推进 (tuījìn - memajukan/menjalankan), 完整 (wánzhěng - utuh/lengkap).",
                    newWords = listOf(
                        Word("w183_13", "调整", "tiáozhěng", "Menyesuaikan", "Kerja", "根据最新反馈，我们及时调整了活动方案。", "Gēnjù zuìxīn fǎnkuì, wǒmen jíshí tiáozhěng le huódòng fāng'àn.", "Berdasarkan masukan terbaru, kami segera menyesuaikan rencana acara."),
                        Word("w183_14", "推动", "tuīdòng", "Mendorong / memajukan", "Kerja", "科技创新正在不断推动社会向前发展。", "Kējì chuàngxīn zhèngzài búduàn tuīdòng shèhuì xiàngqián fāzhǎn.", "Inovasi teknologi terus mendorong masyarakat berkembang maju."),
                        Word("w183_15", "推进", "tuījìn", "Memajukan / menjalankan", "Kerja", "各项准备工作正按照计划稳步推进。", "Gèxiàng zhǔnbèi gōngzuò zhèng ànzhào jìhuà wěnbù tuījìn.", "Berbagai pekerjaan persiapan sedang berjalan maju dengan mantap sesuai rencana."),
                        Word("w183_16", "完整", "wánzhěng", "Utuh / lengkap", "Sifat", "请填写完整的个人信息后再点击提交。", "Qǐng tiánxiě wánzhěng de gèrén xìnxī hòu zài diǎnjī tíjiāo.", "Silakan isi data pribadi secara lengkap lalu klik kirim.")
                    ),
                    exercises = bab183Stage4Part1Exercises,
                    exercisesPart1 = bab183Stage4Part1Exercises,
                    exercisesPart2 = bab183Stage4Part2Exercises
                ),
                Lesson(
                    id = "u183_l5",
                    title = "Mempertahankan, Bergaul, Bertindak & Menghadapi",
                    subtitle = "Kosakata 维持, 相处, 行动, dan 应对",
                    grammarNote = "Ketangguhan & relasi: 维持 (wéichí - mempertahankan), 相处 (xiāngchǔ - bergaul), 行动 (xíngdòng - bertindak), 应对 (yìngduì - menghadapi/menyikapi).",
                    newWords = listOf(
                        Word("w183_17", "维持", "wéichí", "Mempertahankan / menjaga", "Kerja", "志愿者们在现场耐心地维持着排队秩序。", "Zhìyuànzhě men zài xiànchǎng nàixīn de wéichí zhe páiduì zhìxù.", "Para sukarelawan dengan sabar menjaga ketertiban antrean di lokasi."),
                        Word("w183_18", "相处", "xiāngchǔ", "Bergaul / hidup berdampingan", "Kerja", "同事之间互相尊重，才能融洽相处。", "Tóngshì zhījiān hùxiāng zūnzhòng, cái néng róngqià xiāngchǔ.", "Antar rekan kerja saling menghormati baru bisa bergaul dengan harmonis."),
                        Word("w183_19", "行动", "xíngdòng", "Bertindak / tindakan", "Kerja / Benda", "想到好主意就立刻付诸行动吧！", "Xiǎngdào hǎo zhǔyi jiù lìkè fùzhū xíngdòng ba!", "Begitu terpikir ide bagus, langsung wujudkan dalam tindakan!"),
                        Word("w183_20", "应对", "yìngduì", "Menghadapi / menyikapi", "Kerja", "面对突发的变化，团队沉着冷静地应对。", "Miànduì tūfā de biànhuà, tuánduì chénzhuó lěngjìng de yìngduì.", "Menghadapi perubahan mendadak, tim menyikapinya dengan tenang dan mantap.")
                    ),
                    exercises = bab183Stage5Part1Exercises,
                    exercisesPart1 = bab183Stage5Part1Exercises,
                    exercisesPart2 = bab183Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_184",
            unitNumber = 184,
            title = "Penilaian, Kritik, Apresiasi & Sudut Pandang",
            subtitle = "Opini, ulasan positif, nilai, sudut pandang, persetujuan, evaluasi, kesempurnaan, dan keindahan HSK 5",
            bannerTitle = "Opini & Evaluasi",
            emoji = "⭐",
            level = "Level 184 (HSK 5)",
            story = stories.getOrElse(183) { stories.first() },
            nodes = listOf(
                PathNode("u184_n1", "Sebagian Besar, Unit & Suka", Color(0xFF047857), NodeIconType.CAP, isCompleted = false, lessonId = "u184_l1"),
                PathNode("u184_n2", "Kelemahan, Opini & Pujian", Color(0xFF047857), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u184_l2"),
                PathNode("u184_n3", "Nilai, Sudut Pandang & Setuju", Color(0xFF047857), NodeIconType.CAP, isCompleted = false, lessonId = "u184_l3"),
                PathNode("u184_n4", "Evaluasi, Utang & Minim", Color(0xFF047857), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u184_l4"),
                PathNode("u184_n5", "Sempurna, Indah & Perlahan", Color(0xFF047857), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u184_l5"),
                PathNode("u184_n6", "Kuis Cerita Bab 184", Color(0xFF047857), NodeIconType.BOOK, isCompleted = false, lessonId = "u184_l1"),
                PathNode("u184_n7", "Review & Checkpoint Bab 184", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u184_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u184_l1",
                    title = "Sebagian Besar, Sejumlah Besar, Unit & Memberi Suka",
                    subtitle = "Kosakata 大多, 大批, 单元, dan 点赞",
                    grammarNote = "Skala & apresiasi digital: 大多 (dàduō - sebagian besar), 大批 (dàpī - sejumlah besar), 单元 (dānyuán - unit/bab), 点赞 (diǎnzàn - memberi jempol/suka).",
                    newWords = listOf(
                        Word("w184_1", "大多", "dàduō", "Sebagian besar", "Keterangan", "周末来公园锻炼的人大多是附近居民。", "Zhōumò lái gōngyuán duànliàn de rén dàduō shì fùjìn jūmín.", "Orang yang berolahraga di taman saat akhir pekan sebagian besar warga sekitar."),
                        Word("w184_2", "大批", "dàpī", "Sejumlah besar", "Sifat", "这座科技园吸引了大批优秀的创业人才。", "Zhè zuò kējìyuán xīyǐn le dàpī yōuxiù de chuàngyè réncái.", "Taman teknologi ini menarik sejumlah besar talenta wirausaha unggul."),
                        Word("w184_3", "单元", "dānyuán", "Unit / bab pelajaran", "Benda", "这本教材一共分为十个学习单元。", "Zhè běn jiàocái yígòng fēnwéi shí ge xuéxí dānyuán.", "Buku pelajaran ini seluruhnya dibagi menjadi sepuluh unit belajar."),
                        Word("w184_4", "点赞", "diǎnzàn", "Memberi jempol / suka", "Kerja", "大家纷纷为这位热心助人的小伙子点赞。", "Dàjiā fēnfēn wèi zhè wèi rèxīn zhùrén de xiǎohuǒzi diǎnzàn.", "Semua orang ramai-ramai memberi jempol untuk pemuda yang suka menolong ini.")
                    ),
                    exercises = bab184Stage1Part1Exercises,
                    exercisesPart1 = bab184Stage1Part1Exercises,
                    exercisesPart2 = bab184Stage1Part2Exercises
                ),
                Lesson(
                    id = "u184_l2",
                    title = "Kekurangan, Ketinggian, Pandangan & Ulasan Positif",
                    subtitle = "Kosakata 短处, 高度, 观点, dan 好评",
                    grammarNote = "Opini & pujian: 短处 (duǎnchù - kekurangan), 高度 (gāodù - ketinggian/tingkat tinggi), 观点 (guāndiǎn - pandangan), 好评 (hǎopíng - ulasan positif).",
                    newWords = listOf(
                        Word("w184_5", "短处", "duǎnchù", "Kekurangan / kelemahan", "Benda", "认清自己的短处才能有针对性地改进。", "Rènqīng zìjǐ de duǎnchù cái néng yǒuzhēnduìxìngde gǎijìn.", "Mengenali kekurangan diri sendiri baru bisa memperbaiki secara tepat sasaran."),
                        Word("w184_6", "高度", "gāodù", "Ketinggian / tingkat tinggi", "Benda / Sifat", "公司对这次安全演练给予了高度重视。", "Gōngsī duì zhè cì ānquán yǎnliàn jǐyǔ le gāodù zhòngshì.", "Perusahaan memberikan perhatian tingkat tinggi pada latihan keselamatan ini."),
                        Word("w184_7", "观点", "guāndiǎn", "Pandangan / opini", "Benda", "我非常赞同你在会上提出的观点。", "Wǒ fēicháng zàntóng nǐ zài huìshàng tíchū de guāndiǎn.", "Saya sangat setuju dengan pandangan yang kamu sampaikan di rapat."),
                        Word("w184_8", "好评", "hǎopíng", "Ulasan positif / pujian", "Benda", "这款新耳机上市后收获了许多买家好评。", "Zhè kuǎn xīn ěrjī shàngshì hòu shōuhuò le xǔduō mǎijiā hǎopíng.", "Earphone baru ini setelah dirilis menuai banyak ulasan positif pembeli.")
                    ),
                    exercises = bab184Stage2Part1Exercises,
                    exercisesPart1 = bab184Stage2Part1Exercises,
                    exercisesPart2 = bab184Stage2Part2Exercises
                ),
                Lesson(
                    id = "u184_l3",
                    title = "Nilai, Sudut Pandang, Memeriksa & Menyetujui",
                    subtitle = "Kosakata 价值, 角度, 批, dan 批准",
                    grammarNote = "Perspektif & otorisasi: 价值 (jiàzhí - nilai/manfaat), 角度 (jiǎodù - sudut pandang), 批 (pī - memeriksa/mengkritik), 批准 (pīzhǔn - menyetujui/mengizinkan).",
                    newWords = listOf(
                        Word("w184_9", "价值", "jiàzhí", "Nilai / manfaat", "Benda", "这本珍贵的古籍具有很高的历史价值。", "Zhè běn zhēnguì de gǔjí jùyǒu hěn gāo de lìshǐ jiàzhí.", "Buku kuno berharga ini memiliki nilai sejarah yang sangat tinggi."),
                        Word("w184_10", "角度", "jiǎodù", "Sudut pandang / sudut", "Benda", "从这个角度拍照，夕阳看起来格外迷人。", "Cóng zhège jiǎodù pāizhào, xīyáng kàn qǐlái géwài mírén.", "Memotret dari sudut ini, matahari terbenam terlihat luar biasa menawan."),
                        Word("w184_11", "批", "pī", "Memeriksa / mengkritik", "Kerja", "老师昨晚批改完了全班的期末试卷。", "Lǎoshī zuówǎn pīgǎi wán le quánbān de qīmò shìjuàn.", "Guru semalam selesai memeriksa lembar ujian akhir seluruh kelas."),
                        Word("w184_12", "批准", "pīzhǔn", "Menyetujui / mengizinkan", "Kerja", "我的请假申请已经得到部门经理批准了。", "Wǒ de qǐngjià shēnqǐng yǐjīng dédào bùmén jīnglǐ pīzhǔn le.", "Permohonan cuti saya sudah disetujui oleh manajer departemen.")
                    ),
                    exercises = bab184Stage3Part1Exercises,
                    exercisesPart1 = bab184Stage3Part1Exercises,
                    exercisesPart2 = bab184Stage3Part2Exercises
                ),
                Lesson(
                    id = "u184_l4",
                    title = "Menilai, Evaluasi, Berutang & Kekurangan",
                    subtitle = "Kosakata 评, 评价, 欠, dan 缺乏",
                    grammarNote = "Penilaian objektif: 评 (píng - menilai), 评价 (píngjià - penilaian/mengevaluasi), 欠 (qiàn - berutang/kurang), 缺乏 (quēfá - kekurangan/minim).",
                    newWords = listOf(
                        Word("w184_13", "评", "píng", "Menilai / mengomentari", "Kerja", "这座城市连续两年被评为最宜居城市。", "Zhè zuò chéngshì liánxù liǎng nián bèi píng wéi zuì yíjū chéngshì.", "Kota ini dua tahun berturut-turut dinilai sebagai kota paling layak huni."),
                        Word("w184_14", "评价", "píngjià", "Penilaian / mengevaluasi", "Kerja / Benda", "大家对这位新老师的教学评价很高。", "Dàjiā duì zhè wèi xīn lǎoshī de jiàoxué píngjià hěn gāo.", "Penilaian semua orang terhadap cara mengajar guru baru ini sangat tinggi."),
                        Word("w184_15", "欠", "qiàn", "Berutang / kurang", "Kerja", "上次忘带钱包，我还欠你五十块钱呢。", "Shàngcì wàng dài qiánbāo, wǒ hái qiàn nǐ wǔshí kuài qián ne.", "Waktu lalu lupa bawa dompet, saya masih utang lima puluh yuan padamu lho."),
                        Word("w184_16", "缺乏", "quēfá", "Kekurangan / minim", "Kerja", "长时间缺乏运动容易导致身体疲劳。", "Cháng shíjiān quēfá yùndòng róngyì dǎozhì shēntǐ píláo.", "Kekurangan olahraga dalam waktu lama mudah menyebabkan tubuh lelah.")
                    ),
                    exercises = bab184Stage4Part1Exercises,
                    exercisesPart1 = bab184Stage4Part1Exercises,
                    exercisesPart2 = bab184Stage4Part2Exercises
                ),
                Lesson(
                    id = "u184_l5",
                    title = "Sempurna, Indah, Sangat Banyak & Berangsur-angsur",
                    subtitle = "Kosakata 完美, 优美, 众多, dan 逐渐",
                    grammarNote = "Apresiasi estetika & proses: 完美 (wánměi - sempurna), 优美 (yōuměi - indah/merdu), 众多 (zhòngduō - sangat banyak), 逐渐 (zhújiàn - berangsur-angsur).",
                    newWords = listOf(
                        Word("w184_17", "完美", "wánměi", "Sempurna", "Sifat", "这场演出配合默契，几乎找不到任何瑕疵，非常完美。", "Zhè chǎng yǎnchū pèihé mòqì, jīhū zhǎobudào rènhé xiácī, fēicháng wánměi.", "Pertunjukan ini sangat kompak, hampir tanpa cela, sungguh sempurna."),
                        Word("w184_18", "优美", "yōuměi", "Indah / anggun / merdu", "Sifat", "这首钢琴曲的旋律优美动听，让人放松。", "Zhè shǒu gāngqínqǔ de xuánlǜ yōuměi dòngtīng, ràng rén fàngsōng.", "Melodi lagu piano ini indah dan merdu, membuat orang merasa rileks."),
                        Word("w184_19", "众多", "zhòngduō", "Sangat banyak / berjumlah banyak", "Sifat", "这座历史名城拥有众多著名的名胜古迹。", "Zhè zuò lìshǐ míngchéng yōngyǒu zhòngduō zhùmíng de míngshènggǔjì.", "Kota bersejarah ini memiliki sangat banyak situs wisata terkenal."),
                        Word("w184_20", "逐渐", "zhújiàn", "Berangsur-angsur / perlahan", "Keterangan", "经过几个月的适应，我逐渐习惯了这里的生活。", "Jīngguò jǐ ge yuè de shìyìng, wǒ zhújiàn xíguàn le zhèlǐ de shēnghuó.", "Setelah beberapa bulan beradaptasi, saya berangsur-angsur terbiasa dengan hidup di sini.")
                    ),
                    exercises = bab184Stage5Part1Exercises,
                    exercisesPart1 = bab184Stage5Part1Exercises,
                    exercisesPart2 = bab184Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_185",
            unitNumber = 185,
            title = "Idiom Empat Karakter & Grand Sintesis HSK 5",
            subtitle = "Ungkapan 4 karakter (丰富多彩, 各行各业, 酸甜苦辣, 五颜六色, 一路顺风) dan sintesis akhir New HSK 5",
            bannerTitle = "Grand Sintesis HSK 5",
            emoji = "🏆",
            level = "Level 185 (HSK 5)",
            story = stories.getOrElse(184) { stories.first() },
            nodes = listOf(
                PathNode("u185_n1", "Penuh Warna & Kaya Karya", Color(0xFFD97706), NodeIconType.CAP, isCompleted = false, lessonId = "u185_l1"),
                PathNode("u185_n2", "Profesi, Peran & Kerja Keras", Color(0xFFD97706), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u185_l2"),
                PathNode("u185_n3", "Menyeluruh & Asam Manis Hidup", Color(0xFFD97706), NodeIconType.CAP, isCompleted = false, lessonId = "u185_l3"),
                PathNode("u185_n4", "Satu-satunya & Beraneka Warna", Color(0xFFD97706), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u185_l4"),
                PathNode("u185_n5", "Model Baru & Selamat Jalan", Color(0xFFD97706), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u185_l5"),
                PathNode("u185_n6", "Kuis Cerita Bab 185", Color(0xFFD97706), NodeIconType.BOOK, isCompleted = false, lessonId = "u185_l1"),
                PathNode("u185_n7", "Review & Checkpoint Akhir HSK 5", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u185_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u185_l1",
                    title = "Monoton, Penuh Warna, Makmur & Kaya Akan",
                    subtitle = "Kosakata 单一, 丰富多彩, 富, dan 富有",
                    grammarNote = "Idiom keberagaman: 单一 (dānyī - tunggal/monoton), 丰富多彩 (fēngfùduōcǎi - kaya dan penuh warna), 富 (fù - kaya/makmur), 富有 (fùyǒu - kaya akan).",
                    newWords = listOf(
                        Word("w185_1", "单一", "dānyī", "Tunggal / monoton", "Sifat", "饮食不要太单一，营养均衡才健康。", "Yǐnshí búyào tài dānyī, yíngyǎng jūnhéng cái jiànkāng.", "Pola makan jangan terlalu monoton, gizi seimbang baru sehat."),
                        Word("w185_2", "丰富多彩", "fēngfùduōcǎi", "Kaya dan penuh warna", "Idiom", "大学里的社团活动非常丰富多彩。", "Dàxué lǐ de shètuán huódòng fēicháng fēngfùduōcǎi.", "Kegiatan klub di universitas sangat kaya dan penuh warna."),
                        Word("w185_3", "富", "fù", "Kaya / makmur", "Sifat", "勤劳致富是这里人们一直相信的道理。", "Qínláo zhì fù shì zhèlǐ rénmen yìzhí xiāngxìn de dàolǐ.", "Kerja keras membawa kemakmuran adalah prinsip yang selalu diyakini warga di sini."),
                        Word("w185_4", "富有", "fùyǒu", "Kaya akan / penuh dengan", "Sifat / Kerja", "这位老师讲课非常富有感染力。", "Zhè wèi lǎoshī jiǎngkè fēicháng fùyǒu gǎnrǎnlì.", "Guru ini mengajar dengan penuh daya tarik yang menginspirasi.")
                    ),
                    exercises = bab185Stage1Part1Exercises,
                    exercisesPart1 = bab185Stage1Part1Exercises,
                    exercisesPart2 = bab185Stage1Part2Exercises
                ),
                Lesson(
                    id = "u185_l2",
                    title = "Segala Profesi, Peran, Bekerja & Nenek",
                    subtitle = "Kosakata 各行各业, 角色, 劳动, dan 姥姥",
                    grammarNote = "Masyarakat & peran: 各行各业 (gèhánggèyè - segala bidang profesi), 角色 (juésè - peran/tokoh), 劳动 (láodòng - bekerja), 姥姥 (lǎolao - nenek dari ibu).",
                    newWords = listOf(
                        Word("w185_5", "各行各业", "gèhánggèyè", "Segala bidang profesi", "Idiom", "人工智能正在深刻改变各行各业的工作方式。", "Réngōngzhìnéng zhèngzài shēnkè gǎibiàn gèhánggèyè de gōngzuò fāngshì.", "Kecerdasan buatan sedang mengubah cara kerja di segala bidang profesi secara mendalam."),
                        Word("w185_6", "角色", "juésè", "Peran / tokoh", "Benda", "她在这部新电影中扮演一个重要角色。", "Tā zài zhè bù xīn diànyǐng zhōng bànyǎn yí ge zhòngyào juésè.", "Ia memerankan sebuah peran penting dalam film baru ini."),
                        Word("w185_7", "劳动", "láodòng", "Bekerja / kerja fisik", "Kerja / Benda", "尊重每一位辛勤劳动的普通人。", "Zūnzhòng měiyī wèi xīnqín láodòng de pǔtōngrén.", "Hormatilah setiap orang biasa yang bekerja keras."),
                        Word("w185_8", "姥姥", "lǎolao", "Nenek (dari ibu)", "Benda", "小时候我最喜欢听姥姥讲过去的故事。", "Xiǎoshíhou wǒ zuì xǐhuan tīng lǎolao jiǎng guòqù de gùshi.", "Waktu kecil saya paling suka mendengarkan nenek bercerita tentang masa lalu.")
                    ),
                    exercises = bab185Stage2Part1Exercises,
                    exercisesPart1 = bab185Stage2Part1Exercises,
                    exercisesPart2 = bab185Stage2Part2Exercises
                ),
                Lesson(
                    id = "u185_l3",
                    title = "Menyeluruh, Sama Sekali Baru, Asam Manis & Ciri Khas",
                    subtitle = "Kosakata 全面, 全新, 酸甜苦辣, dan 特色",
                    grammarNote = "Pengalaman & pembaruan: 全面 (quánmiàn - menyeluruh), 全新 (quánxīn - sama sekali baru), 酸甜苦辣 (suāntiánkǔlà - asam manis pahit getir), 特色 (tèsè - ciri khas).",
                    newWords = listOf(
                        Word("w185_9", "全面", "quánmiàn", "Menyeluruh / komprehensif", "Sifat", "做决定前，我们需要全面了解真实情况。", "Zuò juédìng qián, wǒmen xūyào quánmiàn liǎojiě zhēnshí qíngkuàng.", "Sebelum mengambil keputusan, kita perlu memahami situasi sebenarnya secara menyeluruh."),
                        Word("w185_10", "全新", "quánxīn", "Sama sekali baru", "Sifat", "新的一年是一个全新的开始。", "Xīn de yì nián shì yí ge quánxīn de kāishǐ.", "Tahun yang baru adalah sebuah awal yang sama sekali baru."),
                        Word("w185_11", "酸甜苦辣", "suāntiánkǔlà", "Asam manis pahit getir", "Idiom", "人生就像一场旅行，充满了酸甜苦辣。", "Rénshēng jiùxiàng yì chǎng lǚxíng, chōngmǎn le suāntiánkǔlà.", "Hidup bagaikan sebuah perjalanan, penuh dengan asam manis pahit getir."),
                        Word("w185_12", "特色", "tèsè", "Ciri khas", "Benda", "这条老街最大的特色就是保留了传统手艺。", "Zhètiáo lǎojiē zuì dà de tèsè jiùshì bǎoliú le chuántǒng shǒuyì.", "Ciri khas terbesar jalan tua ini adalah mempertahankan kerajinan tradisional.")
                    ),
                    exercises = bab185Stage3Part1Exercises,
                    exercisesPart1 = bab185Stage3Part1Exercises,
                    exercisesPart2 = bab185Stage3Part2Exercises
                ),
                Lesson(
                    id = "u185_l4",
                    title = "Melintas, Satu-satunya, Beraneka Warna & Pendatang Baru",
                    subtitle = "Kosakata 通行, 唯一, 五颜六色, dan 新人",
                    grammarNote = "Warna & keunikan: 通行 (tōngxíng - melintas/berlaku umum), 唯一 (wéiyī - satu-satunya), 五颜六色 (wǔyánliùsè - beraneka warna), 新人 (xīnrén - pendatang baru).",
                    newWords = listOf(
                        Word("w185_13", "通行", "tōngxíng", "Melintas / berlaku umum", "Kerja", "前方道路正在施工，车辆请绕道通行。", "Qiánfāng dàolù zhèngzài shīgōng, chēliàng qǐng ràodào tōngxíng.", "Jalan di depan sedang diperbaiki, kendaraan harap memutar untuk melintas."),
                        Word("w185_14", "唯一", "wéiyī", "Satu-satunya", "Sifat", "成功没有捷径，坚持是唯一的秘诀。", "Chénggōng méiyǒu jiéjìng, jiānchí shì wéiyī de mìjué.", "Kesuksesan tidak punya jalan pintas, ketekunan adalah satu-satunya rahasia."),
                        Word("w185_15", "五颜六色", "wǔyánliùsè", "Beraneka warna", "Idiom", "春天的植物园里开满了五颜六色的鲜花。", "Chūntiān de zhíwùyuán lǐ kāi mǎn le wǔyánliùsè de xiānhuā.", "Di kebun raya musim semi bermekaran bunga segar yang beraneka warna."),
                        Word("w185_16", "新人", "xīnrén", "Pendatang baru / pengantin baru", "Benda", "作为职场新人，虚心请教能让你成长得更快。", "Zuòwéi zhíchǎng xīnrén, xūxīn qǐngjiào néng ràng nǐ chéngzhǎng de gèng kuài.", "Sebagai pendatang baru di dunia kerja, rendah hati bertanya membuatmu tumbuh lebih cepat.")
                    ),
                    exercises = bab185Stage4Part1Exercises,
                    exercisesPart1 = bab185Stage4Part1Exercises,
                    exercisesPart2 = bab185Stage4Part2Exercises
                ),
                Lesson(
                    id = "u185_l5",
                    title = "Tipe Baru, Begitu, Sepanjang Jalan & Selamat Jalan",
                    subtitle = "Kosakata 新型, 一旦, 一路, dan 一路顺风",
                    grammarNote = "Penutup New HSK 5: 新型 (xīnxíng - tipe baru), 一旦 (yídàn - begitu/sekali), 一路 (yílù - sepanjang jalan), 一路顺风 (yílùshùnfēng - selamat jalan/semoga lancar).",
                    newWords = listOf(
                        Word("w185_17", "新型", "xīnxíng", "Tipe baru / model baru", "Sifat", "科学家研发出了一种新型环保电池。", "Kēxuéjiā yánfā chū le yì zhǒng xīnxíng huánbǎo diànchí.", "Para ilmuwan berhasil mengembangkan sejenis baterai ramah lingkungan tipe baru."),
                        Word("w185_18", "一旦", "yídàn", "Begitu / sekali", "Keterangan", "机会一旦错过，就很难再遇到同样的了。", "Jīhuì yídàn cuòguò, jiù hěnnán zài yùdào tóngyàng de le.", "Kesempatan sekali terlewat, sulit sekali bertemu yang sama lagi."),
                        Word("w185_19", "一路", "yílù", "Sepanjang jalan / searah", "Benda / Keterangan", "从机场到市区，我们一路欣赏了美丽的夜景。", "Cóng jīchǎng dào shìqū, wǒmen yílù xīnshǎng le měilì de yèjǐng.", "Dari bandara ke pusat kota, kami sepanjang jalan menikmati pemandangan malam yang indah."),
                        Word("w185_20", "一路顺风", "yílùshùnfēng", "Selamat jalan / semoga lancar", "Idiom", "祝贺你完成全部HSK五级课程，未来一路顺风！", "Zhùhè nǐ wánchéng quánbù HSK wǔjí kèchéng, wèilái yílùshùnfēng!", "Selamat kamu menyelesaikan seluruh kursus HSK 5, semoga lancar ke depannya!")
                    ),
                    exercises = bab185Stage5Part1Exercises,
                    exercisesPart1 = bab185Stage5Part1Exercises,
                    exercisesPart2 = bab185Stage5Part2Exercises
                )
            )
        )
    )
}
