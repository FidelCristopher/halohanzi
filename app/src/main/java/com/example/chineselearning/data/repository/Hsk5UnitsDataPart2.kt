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
                PathNode("u146_n1", "Jurusan & Tahun Akademik", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u146_l1"),
                PathNode("u146_n2", "Kuliah Umum & Tesis", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u146_l2"),
                PathNode("u146_n3", "Riset & Pengembangan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u146_l3"),
                PathNode("u146_n4", "Akademik & Cendekiawan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u146_l4"),
                PathNode("u146_n5", "Insinyur & Masa Depan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u146_l5"),
                PathNode("u146_n6", "Museum & Taman Kanak-Kanak", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u146_l6"),
                PathNode("u146_n7", "Menghalangi & Terpesona", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u146_l7"),
                PathNode("u146_n8", "Kuis Cerita Bab 146", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u146_l1"),
                PathNode("u146_n9", "Review & Checkpoint Bab 146", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u146_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u146_l1",
                    title = "Jurusan & Tahun Akademik",
                    subtitle = "Kosakata 系, 学分, 学年",
                    grammarNote = "Latihan percakapan sehari-hari untuk 系, 学分, 学年.",
                    newWords = listOf(
                        Word("w146_1", "系", "xì", "Jurusan / departemen", "Kosakata", "他在中文系。", "Tā zài Zhōngwén xì.", "Dia di jurusan Bahasa Mandarin."),
                        Word("w146_2", "学分", "xuéfēn", "Kredit akademik (SKS)", "Kosakata", "我这学期修满了学分。", "Wǒ zhè xuéqī xiūmǎn le xuéfēn.", "Saya sudah memenuhi SKS semester ini."),
                        Word("w146_3", "学年", "xuénián", "Tahun akademik", "Kosakata", "我这学期修满了学分。", "Wǒ zhè xuéqī xiūmǎn le xuéfēn.", "Saya sudah memenuhi SKS semester ini.")
                    ),
                    exercises = bab146Stage1Part1Exercises,
                    exercisesPart1 = bab146Stage1Part1Exercises,
                    exercisesPart2 = bab146Stage1Part2Exercises
                ),
                Lesson(
                    id = "u146_l2",
                    title = "Kuliah Umum & Tesis",
                    subtitle = "Kosakata 讲座, 论文, 浏览",
                    grammarNote = "Latihan percakapan sehari-hari untuk 讲座, 论文, 浏览.",
                    newWords = listOf(
                        Word("w146_4", "讲座", "jiǎngzuò", "Kuliah umum / seminar", "Kosakata", "明天有讲座。", "Míngtiān yǒu jiǎngzuò.", "Besok ada kuliah umum."),
                        Word("w146_5", "论文", "lùnwén", "Tesis / makalah ilmiah", "Kosakata", "她喜欢浏览新闻网站。", "Tā xǐhuan liúlǎn xīnwén wǎngzhàn.", "Dia suka menelusuri situs berita."),
                        Word("w146_6", "浏览", "liúlǎn", "Menelusuri / membaca cepat", "Kosakata", "她喜欢浏览新闻网站。", "Tā xǐhuan liúlǎn xīnwén wǎngzhàn.", "Dia suka menelusuri situs berita.")
                    ),
                    exercises = bab146Stage2Part1Exercises,
                    exercisesPart1 = bab146Stage2Part1Exercises,
                    exercisesPart2 = bab146Stage2Part2Exercises
                ),
                Lesson(
                    id = "u146_l3",
                    title = "Riset & Pengembangan",
                    subtitle = "Kosakata 科研, 调研, 研制",
                    grammarNote = "Latihan percakapan sehari-hari untuk 科研, 调研, 研制.",
                    newWords = listOf(
                        Word("w146_7", "科研", "kēyán", "Riset ilmiah", "Kosakata", "他们做科研。", "Tāmen zuò kēyán.", "Mereka melakukan riset ilmiah."),
                        Word("w146_8", "调研", "diàoyán", "Menyelidiki / riset lapangan", "Kosakata", "公司研制出了新产品。", "Gōngsī yánzhì chū le xīn chǎnpǐn.", "Perusahaan berhasil mengembangkan produk baru."),
                        Word("w146_9", "研制", "yánzhì", "Meneliti & mengembangkan", "Kosakata", "公司研制出了新产品。", "Gōngsī yánzhì chū le xīn chǎnpǐn.", "Perusahaan berhasil mengembangkan produk baru.")
                    ),
                    exercises = bab146Stage3Part1Exercises,
                    exercisesPart1 = bab146Stage3Part1Exercises,
                    exercisesPart2 = bab146Stage3Part2Exercises
                ),
                Lesson(
                    id = "u146_l4",
                    title = "Akademik & Cendekiawan",
                    subtitle = "Kosakata 学术, 学者, 哲学",
                    grammarNote = "Latihan percakapan sehari-hari untuk 学术, 学者, 哲学.",
                    newWords = listOf(
                        Word("w146_10", "学术", "xuéshù", "Akademik / keilmuan", "Kosakata", "他是著名学者。", "Tā shì zhùmíng xuézhě.", "Dia adalah cendekiawan terkenal."),
                        Word("w146_11", "学者", "xuézhě", "Cendekiawan / sarjana", "Kosakata", "这次学术会议很成功。", "Zhècì xuéshù huìyì hěn chénggōng.", "Konferensi akademik kali ini sangat sukses."),
                        Word("w146_12", "哲学", "zhéxué", "Filsafat", "Kosakata", "这次学术会议很成功。", "Zhècì xuéshù huìyì hěn chénggōng.", "Konferensi akademik kali ini sangat sukses.")
                    ),
                    exercises = bab146Stage4Part1Exercises,
                    exercisesPart1 = bab146Stage4Part1Exercises,
                    exercisesPart2 = bab146Stage4Part2Exercises
                ),
                Lesson(
                    id = "u146_l5",
                    title = "Insinyur & Masa Depan",
                    subtitle = "Kosakata 工程师, 前途, 有限",
                    grammarNote = "Latihan percakapan sehari-hari untuk 工程师, 前途, 有限.",
                    newWords = listOf(
                        Word("w146_13", "工程师", "gōngchéngshī", "Insinyur", "Kosakata", "哥哥是工程师。", "Gēge shì gōngchéngshī.", "Kakak laki-laki seorang insinyur."),
                        Word("w146_14", "前途", "qiántú", "Masa depan / prospek", "Kosakata", "这个行业很有前途。", "Zhège hángyè hěn yǒu qiántú.", "Industri ini punya prospek yang cerah."),
                        Word("w146_15", "有限", "yǒuxiàn", "Terbatas", "Kosakata", "这个行业很有前途。", "Zhège hángyè hěn yǒu qiántú.", "Industri ini punya prospek yang cerah.")
                    ),
                    exercises = bab146Stage5Part1Exercises,
                    exercisesPart1 = bab146Stage5Part1Exercises,
                    exercisesPart2 = bab146Stage5Part2Exercises
                ),
                Lesson(
                    id = "u146_l6",
                    title = "Museum & Taman Kanak-Kanak",
                    subtitle = "Kosakata 博物馆, 幼儿园, 讲究",
                    grammarNote = "Latihan percakapan sehari-hari untuk 博物馆, 幼儿园, 讲究.",
                    newWords = listOf(
                        Word("w146_16", "博物馆", "bówùguǎn", "Museum", "Kosakata", "我们去博物馆。", "Wǒmen qù bówùguǎn.", "Kami pergi ke museum."),
                        Word("w146_17", "幼儿园", "yòu’éryuán", "Taman kanak-kanak", "Kosakata", "她穿衣服很讲究。", "Tā chuān yīfu hěn jiǎngjiu.", "Dia sangat memperhatikan detail saat berpakaian."),
                        Word("w146_18", "讲究", "jiǎngjiu", "Mengutamakan detail / halus", "Kosakata", "她穿衣服很讲究。", "Tā chuān yīfu hěn jiǎngjiu.", "Dia sangat memperhatikan detail saat berpakaian.")
                    ),
                    exercises = bab146Stage6Part1Exercises,
                    exercisesPart1 = bab146Stage6Part1Exercises,
                    exercisesPart2 = bab146Stage6Part2Exercises
                ),
                Lesson(
                    id = "u146_l7",
                    title = "Menghalangi & Terpesona",
                    subtitle = "Kosakata 挡, 醉",
                    grammarNote = "Latihan percakapan sehari-hari untuk 挡, 醉.",
                    newWords = listOf(
                        Word("w146_19", "挡", "dǎng", "Menghalangi / memblokir", "Kosakata", "别挡我的路。", "Bié dǎng wǒ de lù.", "Jangan halangi jalan saya."),
                        Word("w146_20", "醉", "zuì", "Mabuk / terpesona", "Kosakata", "前面的车挡住了路。", "Qiánmiàn de chē dǎngzhù le lù.", "Mobil di depan menghalangi jalan.")
                    ),
                    exercises = bab146Stage7Part1Exercises,
                    exercisesPart1 = bab146Stage7Part1Exercises,
                    exercisesPart2 = bab146Stage7Part2Exercises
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
                PathNode("u147_n1", "Judul, Tema & Topik", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u147_l1"),
                PathNode("u147_n2", "Menulis, Mencetak & Membaca", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u147_l2"),
                PathNode("u147_n3", "Mengekspresikan & Menunjukkan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u147_l3"),
                PathNode("u147_n4", "Struktur, Komposisi & Catatan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u147_l4"),
                PathNode("u147_n5", "Perlu, Bermanfaat & Khusus", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u147_l5"),
                PathNode("u147_n6", "Tiba, Jatuh Tempo & Tidak Masalah", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u147_l6"),
                PathNode("u147_n7", "Menjaga & Memetik", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u147_l7"),
                PathNode("u147_n8", "Kuis Cerita Bab 147", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u147_l1"),
                PathNode("u147_n9", "Review & Checkpoint Bab 147", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u147_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u147_l1",
                    title = "Judul, Tema & Topik",
                    subtitle = "Kosakata 标题, 主题, 话题",
                    grammarNote = "Latihan percakapan sehari-hari untuk 标题, 主题, 话题.",
                    newWords = listOf(
                        Word("w147_1", "标题", "biāotí", "Judul", "Kosakata", "这个标题很好。", "Zhège biāotí hěn hǎo.", "Judul ini sangat bagus."),
                        Word("w147_2", "主题", "zhǔtí", "Tema utama", "Kosakata", "文章的主题非常明确。", "Wénzhāng de zhǔtí fēicháng míngquè.", "Tema artikel ini sangat jelas."),
                        Word("w147_3", "话题", "huàtí", "Topik bahasan", "Kosakata", "文章的主题非常明确。", "Wénzhāng de zhǔtí fēicháng míngquè.", "Tema artikel ini sangat jelas.")
                    ),
                    exercises = bab147Stage1Part1Exercises,
                    exercisesPart1 = bab147Stage1Part1Exercises,
                    exercisesPart2 = bab147Stage1Part2Exercises
                ),
                Lesson(
                    id = "u147_l2",
                    title = "Menulis, Mencetak & Membaca",
                    subtitle = "Kosakata 写作, 印刷, 念",
                    grammarNote = "Latihan percakapan sehari-hari untuk 写作, 印刷, 念.",
                    newWords = listOf(
                        Word("w147_4", "写作", "xiězuò", "Menulis / mengarang", "Kosakata", "她喜欢写作。", "Tā xǐhuan xiězuò.", "Dia suka menulis."),
                        Word("w147_5", "印刷", "yìnshuā", "Mencetak", "Kosakata", "这本书印刷得很清楚。", "Zhèběnshū yìnshuā de hěn qīngchu.", "Buku ini dicetak dengan sangat jelas."),
                        Word("w147_6", "念", "niàn", "Membaca lantang", "Kosakata", "这本书印刷得很清楚。", "Zhèběnshū yìnshuā de hěn qīngchu.", "Buku ini dicetak dengan sangat jelas.")
                    ),
                    exercises = bab147Stage2Part1Exercises,
                    exercisesPart1 = bab147Stage2Part1Exercises,
                    exercisesPart2 = bab147Stage2Part2Exercises
                ),
                Lesson(
                    id = "u147_l3",
                    title = "Mengekspresikan & Menunjukkan",
                    subtitle = "Kosakata 表达, 表明, 代表",
                    grammarNote = "Latihan percakapan sehari-hari untuk 表达, 表明, 代表.",
                    newWords = listOf(
                        Word("w147_7", "表达", "biǎodá", "Mengekspresikan", "Kosakata", "他很会表达。", "Tā hěn huì biǎodá.", "Dia pandai mengekspresikan diri."),
                        Word("w147_8", "表明", "biǎomíng", "Menunjukkan", "Kosakata", "数据表明情况在好转。", "Shùjù biǎomíng qíngkuàng zài hǎozhuǎn.", "Data menunjukkan situasinya sedang membaik."),
                        Word("w147_9", "代表", "dàibiǎo", "Mewakili / perwakilan", "Kosakata", "数据表明情况在好转。", "Shùjù biǎomíng qíngkuàng zài hǎozhuǎn.", "Data menunjukkan situasinya sedang membaik.")
                    ),
                    exercises = bab147Stage3Part1Exercises,
                    exercisesPart1 = bab147Stage3Part1Exercises,
                    exercisesPart2 = bab147Stage3Part2Exercises
                ),
                Lesson(
                    id = "u147_l4",
                    title = "Struktur, Komposisi & Catatan",
                    subtitle = "Kosakata 结构, 构成, 记录",
                    grammarNote = "Latihan percakapan sehari-hari untuk 结构, 构成, 记录.",
                    newWords = listOf(
                        Word("w147_10", "结构", "jiégòu", "Struktur", "Kosakata", "文章结构很清楚。", "Wénzhāng jiégòu hěn qīngchu.", "Struktur artikelnya sangat jelas."),
                        Word("w147_11", "构成", "gòuchéng", "Membentuk / komposisi", "Kosakata", "这几部分构成了整体。", "Zhè jǐ bùfen gòuchéng le zhěngtǐ.", "Beberapa bagian ini membentuk kesatuan."),
                        Word("w147_12", "记录", "jìlù", "Mencatat / catatan", "Kosakata", "这几部分构成了整体。", "Zhè jǐ bùfen gòuchéng le zhěngtǐ.", "Beberapa bagian ini membentuk kesatuan.")
                    ),
                    exercises = bab147Stage4Part1Exercises,
                    exercisesPart1 = bab147Stage4Part1Exercises,
                    exercisesPart2 = bab147Stage4Part2Exercises
                ),
                Lesson(
                    id = "u147_l5",
                    title = "Perlu, Bermanfaat & Khusus",
                    subtitle = "Kosakata 必要, 有益, 特殊",
                    grammarNote = "Latihan percakapan sehari-hari untuk 必要, 有益, 特殊.",
                    newWords = listOf(
                        Word("w147_13", "必要", "bìyào", "Diperlukan / perlu", "Kosakata", "这很有必要。", "Zhè hěn yǒu bìyào.", "Ini sangat diperlukan."),
                        Word("w147_14", "有益", "yǒuyì", "Bermanfaat", "Kosakata", "多读书对我们很有益。", "Duō dúshū duì wǒmen hěn yǒuyì.", "Banyak membaca sangat bermanfaat bagi kita."),
                        Word("w147_15", "特殊", "tèshū", "Khusus / istimewa", "Kosakata", "多读书对我们很有益。", "Duō dúshū duì wǒmen hěn yǒuyì.", "Banyak membaca sangat bermanfaat bagi kita.")
                    ),
                    exercises = bab147Stage5Part1Exercises,
                    exercisesPart1 = bab147Stage5Part1Exercises,
                    exercisesPart2 = bab147Stage5Part2Exercises
                ),
                Lesson(
                    id = "u147_l6",
                    title = "Tiba, Jatuh Tempo & Tidak Masalah",
                    subtitle = "Kosakata 到达, 到期, 不要紧",
                    grammarNote = "Latihan percakapan sehari-hari untuk 到达, 到期, 不要紧.",
                    newWords = listOf(
                        Word("w147_16", "到达", "dàodá", "Tiba / mencapai", "Kosakata", "我们刚到达北京。", "Wǒmen gāng dàodá Běijīng.", "Kami baru saja tiba di Beijing."),
                        Word("w147_17", "到期", "dàoqī", "Jatuh tempo / kedaluwarsa", "Kosakata", "我的护照快到期了。", "Wǒ de hùzhào kuài dàoqī le.", "Paspor saya sebentar lagi kedaluwarsa."),
                        Word("w147_18", "不要紧", "búyàojǐn", "Tidak masalah", "Kosakata", "我的护照快到期了。", "Wǒ de hùzhào kuài dàoqī le.", "Paspor saya sebentar lagi kedaluwarsa.")
                    ),
                    exercises = bab147Stage6Part1Exercises,
                    exercisesPart1 = bab147Stage6Part1Exercises,
                    exercisesPart2 = bab147Stage6Part2Exercises
                ),
                Lesson(
                    id = "u147_l7",
                    title = "Menjaga & Memetik",
                    subtitle = "Kosakata 看, 摘",
                    grammarNote = "Latihan percakapan sehari-hari untuk 看, 摘.",
                    newWords = listOf(
                        Word("w147_19", "看", "kān", "Menjaga / mengawasi", "Kosakata", "帮我看下包。", "Bāng wǒ kān xià bāo.", "Tolong jaga tas saya sebentar."),
                        Word("w147_20", "摘", "zhāi", "Memetik / mengutip", "Kosakata", "奶奶在家看孩子呢。", "Nǎinai zài jiā kān háizi ne.", "Nenek sedang menjaga anak di rumah.")
                    ),
                    exercises = bab147Stage7Part1Exercises,
                    exercisesPart1 = bab147Stage7Part1Exercises,
                    exercisesPart2 = bab147Stage7Part2Exercises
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
                PathNode("u148_n1", "Kosakata, Pelafalan & Fonetik", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u148_l1"),
                PathNode("u148_n2", "Pengucapan, Rekaman & Lirik", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u148_l2"),
                PathNode("u148_n3", "Makna, Pemakaian & Bahasa Sastra", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u148_l3"),
                PathNode("u148_n4", "Kaligrafi, Membalik & Khas", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u148_l4"),
                PathNode("u148_n5", "Satuan: Edisi, Ikat & Kuda", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u148_l5"),
                PathNode("u148_n6", "Satuan: Ton, Embusan & Skala Kecil", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u148_l6"),
                PathNode("u148_n7", "Membangun & Kacau", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u148_l7"),
                PathNode("u148_n8", "Kuis Cerita Bab 148", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u148_l1"),
                PathNode("u148_n9", "Review & Checkpoint Bab 148", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u148_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u148_l1",
                    title = "Kosakata, Pelafalan & Fonetik",
                    subtitle = "Kosakata 词汇, 读音, 语音",
                    grammarNote = "Latihan percakapan sehari-hari untuk 词汇, 读音, 语音.",
                    newWords = listOf(
                        Word("w148_1", "词汇", "cíhuì", "Kosakata", "Kosakata", "这个词汇很常用。", "Zhège cíhuì hěn chángyòng.", "Kosakata ini sangat sering dipakai."),
                        Word("w148_2", "读音", "dúyīn", "Pelafalan bacaan", "Kosakata", "我给你发了语音。", "Wǒ gěi nǐ fā le yǔyīn.", "Saya sudah mengirim pesan suara kepadamu."),
                        Word("w148_3", "语音", "yǔyīn", "Fonetik / suara ujaran", "Kosakata", "我给你发了语音。", "Wǒ gěi nǐ fā le yǔyīn.", "Saya sudah mengirim pesan suara kepadamu.")
                    ),
                    exercises = bab148Stage1Part1Exercises,
                    exercisesPart1 = bab148Stage1Part1Exercises,
                    exercisesPart2 = bab148Stage1Part2Exercises
                ),
                Lesson(
                    id = "u148_l2",
                    title = "Pengucapan, Rekaman & Lirik",
                    subtitle = "Kosakata 发音, 录音, 歌词",
                    grammarNote = "Latihan percakapan sehari-hari untuk 发音, 录音, 歌词.",
                    newWords = listOf(
                        Word("w148_4", "发音", "fāyīn", "Pengucapan / melafalkan", "Kosakata", "你的发音很标准。", "Nǐ de fāyīn hěn biāozhǔn.", "Pengucapanmu sangat standar."),
                        Word("w148_5", "录音", "lùyīn", "Merekam / rekaman audio", "Kosakata", "老师让我们听课文录音。", "Lǎoshī ràng wǒmen tīng kèwén lùyīn.", "Guru menyuruh kami mendengarkan rekaman teks."),
                        Word("w148_6", "歌词", "gēcí", "Lirik lagu", "Kosakata", "老师让我们听课文录音。", "Lǎoshī ràng wǒmen tīng kèwén lùyīn.", "Guru menyuruh kami mendengarkan rekaman teks.")
                    ),
                    exercises = bab148Stage2Part1Exercises,
                    exercisesPart1 = bab148Stage2Part1Exercises,
                    exercisesPart2 = bab148Stage2Part2Exercises
                ),
                Lesson(
                    id = "u148_l3",
                    title = "Makna, Pemakaian & Bahasa Sastra",
                    subtitle = "Kosakata 意义, 用法, 语文",
                    grammarNote = "Latihan percakapan sehari-hari untuk 意义, 用法, 语文.",
                    newWords = listOf(
                        Word("w148_7", "意义", "yìyì", "Makna / arti penting", "Kosakata", "这件事很有意义。", "Zhèjiànshì hěn yǒu yìyì.", "Hal ini sangat bermakna."),
                        Word("w148_8", "用法", "yòngfǎ", "Cara pemakaian", "Kosakata", "请讲解这个词的用法。", "Qǐng jiǎngjiě zhège cí de yòngfǎ.", "Tolong jelaskan cara pemakaian kata ini."),
                        Word("w148_9", "语文", "yǔwén", "Bahasa dan sastra", "Kosakata", "请讲解这个词的用法。", "Qǐng jiǎngjiě zhège cí de yòngfǎ.", "Tolong jelaskan cara pemakaian kata ini.")
                    ),
                    exercises = bab148Stage3Part1Exercises,
                    exercisesPart1 = bab148Stage3Part1Exercises,
                    exercisesPart2 = bab148Stage3Part2Exercises
                ),
                Lesson(
                    id = "u148_l4",
                    title = "Kaligrafi, Membalik & Khas",
                    subtitle = "Kosakata 书法, 翻, 特有",
                    grammarNote = "Latihan percakapan sehari-hari untuk 书法, 翻, 特有.",
                    newWords = listOf(
                        Word("w148_10", "书法", "shūfǎ", "Kaligrafi", "Kosakata", "爷爷喜欢练书法。", "Yéye xǐhuan liàn shūfǎ.", "Kakek suka berlatih kaligrafi."),
                        Word("w148_11", "翻", "fān", "Membalik / menerjemahkan", "Kosakata", "这是当地特有的文化。", "Zhè shì dāngdì tèyǒu de wénhuà.", "Ini adalah budaya khas daerah setempat."),
                        Word("w148_12", "特有", "tèyǒu", "Khas / unik milik", "Kosakata", "这是当地特有的文化。", "Zhè shì dāngdì tèyǒu de wénhuà.", "Ini adalah budaya khas daerah setempat.")
                    ),
                    exercises = bab148Stage4Part1Exercises,
                    exercisesPart1 = bab148Stage4Part1Exercises,
                    exercisesPart2 = bab148Stage4Part2Exercises
                ),
                Lesson(
                    id = "u148_l5",
                    title = "Satuan: Edisi, Ikat & Kuda",
                    subtitle = "Kosakata 届, 束, 匹",
                    grammarNote = "Latihan percakapan sehari-hari untuk 届, 束, 匹.",
                    newWords = listOf(
                        Word("w148_13", "届", "jiè", "Satuan angkatan / edisi", "Kosakata", "我买了一束花。", "Wǒ mǎile yí shù huā.", "Saya membeli seikat bunga."),
                        Word("w148_14", "束", "shù", "Satuan ikat / berkas", "Kosakata", "这是第十届运动会。", "Zhè shì dìshí jiè yùndònghuì.", "Ini adalah pekan olahraga edisi kesepuluh."),
                        Word("w148_15", "匹", "pǐ", "Satuan kuda / kain", "Kosakata", "这是第十届运动会。", "Zhè shì dìshí jiè yùndònghuì.", "Ini adalah pekan olahraga edisi kesepuluh.")
                    ),
                    exercises = bab148Stage5Part1Exercises,
                    exercisesPart1 = bab148Stage5Part1Exercises,
                    exercisesPart2 = bab148Stage5Part2Exercises
                ),
                Lesson(
                    id = "u148_l6",
                    title = "Satuan: Ton, Embusan & Skala Kecil",
                    subtitle = "Kosakata 吨, 阵, 小型",
                    grammarNote = "Latihan percakapan sehari-hari untuk 吨, 阵, 小型.",
                    newWords = listOf(
                        Word("w148_16", "吨", "dūn", "Ton", "Kosakata", "这车装了两吨。", "Zhèchē zhuāng le liǎng dūn.", "Truk ini memuat dua ton."),
                        Word("w148_17", "阵", "zhèn", "Satuan embusan / periode", "Kosakata", "我们公司举办了小型会议。", "Wǒmen gōngsī jǔbàn le xiǎoxíng huìyì.", "Perusahaan kami mengadakan rapat skala kecil."),
                        Word("w148_18", "小型", "xiǎoxíng", "Skala kecil / kompak", "Kosakata", "我们公司举办了小型会议。", "Wǒmen gōngsī jǔbàn le xiǎoxíng huìyì.", "Perusahaan kami mengadakan rapat skala kecil.")
                    ),
                    exercises = bab148Stage6Part1Exercises,
                    exercisesPart1 = bab148Stage6Part1Exercises,
                    exercisesPart2 = bab148Stage6Part2Exercises
                ),
                Lesson(
                    id = "u148_l7",
                    title = "Membangun & Kacau",
                    subtitle = "Kosakata 修建, 糟",
                    grammarNote = "Latihan percakapan sehari-hari untuk 修建, 糟.",
                    newWords = listOf(
                        Word("w148_19", "修建", "xiūjiàn", "Membangun", "Kosakata", "这里要修建新桥。", "Zhèlǐ yào xiūjiàn xīn qiáo.", "Di sini akan dibangun jembatan baru."),
                        Word("w148_20", "糟", "zāo", "Buruk / kacau", "Kosakata", "村里去年修建了新公路。", "Cūnlǐ qùnián xiūjiàn le xīn gōnglù.", "Desa membangun jalan raya baru tahun lalu.")
                    ),
                    exercises = bab148Stage7Part1Exercises,
                    exercisesPart1 = bab148Stage7Part1Exercises,
                    exercisesPart2 = bab148Stage7Part2Exercises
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
                PathNode("u149_n1", "Analisis, Logika & Bukti", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u149_l1"),
                PathNode("u149_n2", "Teori, Kesimpulan & Prinsip", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u149_l2"),
                PathNode("u149_n3", "Konsep, Pandangan & Akal Sehat", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u149_l3"),
                PathNode("u149_n4", "Meringkas, Komponen & Jelas", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u149_l4"),
                PathNode("u149_n5", "Tersebar, Terpisah & Asli", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u149_l5"),
                PathNode("u149_n6", "Semula, Tahan Lama & Memperingati", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u149_l6"),
                PathNode("u149_n7", "Berlebihan & Kacau", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u149_l7"),
                PathNode("u149_n8", "Kuis Cerita Bab 149", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u149_l1"),
                PathNode("u149_n9", "Review & Checkpoint Bab 149", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u149_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u149_l1",
                    title = "Analisis, Logika & Bukti",
                    subtitle = "Kosakata 分析, 逻辑, 证据",
                    grammarNote = "Latihan percakapan sehari-hari untuk 分析, 逻辑, 证据.",
                    newWords = listOf(
                        Word("w149_1", "分析", "fēnxī", "Menganalisis", "Kosakata", "我们来分析问题。", "Wǒmen lái fēnxī wèntí.", "Mari kita analisis masalahnya."),
                        Word("w149_2", "逻辑", "luójí", "Logika", "Kosakata", "警察已经找到了证据。", "Jǐngchá yǐjīng zhǎodào le zhèngjù.", "Polisi sudah menemukan buktinya."),
                        Word("w149_3", "证据", "zhèngjù", "Bukti", "Kosakata", "警察已经找到了证据。", "Jǐngchá yǐjīng zhǎodào le zhèngjù.", "Polisi sudah menemukan buktinya.")
                    ),
                    exercises = bab149Stage1Part1Exercises,
                    exercisesPart1 = bab149Stage1Part1Exercises,
                    exercisesPart2 = bab149Stage1Part2Exercises
                ),
                Lesson(
                    id = "u149_l2",
                    title = "Teori, Kesimpulan & Prinsip",
                    subtitle = "Kosakata 理论, 结论, 原则",
                    grammarNote = "Latihan percakapan sehari-hari untuk 理论, 结论, 原则.",
                    newWords = listOf(
                        Word("w149_4", "理论", "lǐlùn", "Teori", "Kosakata", "我同意这个结论。", "Wǒ tóngyì zhège jiélùn.", "Saya setuju dengan kesimpulan ini."),
                        Word("w149_5", "结论", "jiélùn", "Kesimpulan", "Kosakata", "理论要和实践结合。", "Lǐlùn yào hé shíjiàn jiéhé.", "Teori harus digabungkan dengan praktik."),
                        Word("w149_6", "原则", "yuánzé", "Prinsip / asas", "Kosakata", "理论要和实践结合。", "Lǐlùn yào hé shíjiàn jiéhé.", "Teori harus digabungkan dengan praktik.")
                    ),
                    exercises = bab149Stage2Part1Exercises,
                    exercisesPart1 = bab149Stage2Part1Exercises,
                    exercisesPart2 = bab149Stage2Part2Exercises
                ),
                Lesson(
                    id = "u149_l3",
                    title = "Konsep, Pandangan & Akal Sehat",
                    subtitle = "Kosakata 概念, 观念, 道理",
                    grammarNote = "Latihan percakapan sehari-hari untuk 概念, 观念, 道理.",
                    newWords = listOf(
                        Word("w149_7", "概念", "gàiniàn", "Konsep / pengertian", "Kosakata", "你说得有道理。", "Nǐ shuō de yǒu dàolǐ.", "Ucapanmu masuk akal."),
                        Word("w149_8", "观念", "guānniàn", "Pandangan / gagasan", "Kosakata", "年轻人的消费观念变了。", "Niánqīngrén de xiāofèi guānniàn biàn le.", "Pandangan konsumsi anak muda sudah berubah."),
                        Word("w149_9", "道理", "dàolǐ", "Prinsip / akal sehat", "Kosakata", "年轻人的消费观念变了。", "Niánqīngrén de xiāofèi guānniàn biàn le.", "Pandangan konsumsi anak muda sudah berubah.")
                    ),
                    exercises = bab149Stage3Part1Exercises,
                    exercisesPart1 = bab149Stage3Part1Exercises,
                    exercisesPart2 = bab149Stage3Part2Exercises
                ),
                Lesson(
                    id = "u149_l4",
                    title = "Meringkas, Komponen & Jelas",
                    subtitle = "Kosakata 概括, 成分, 明显",
                    grammarNote = "Latihan percakapan sehari-hari untuk 概括, 成分, 明显.",
                    newWords = listOf(
                        Word("w149_10", "概括", "gàikuò", "Meringkas / merangkum", "Kosakata", "请概括文章大意。", "Qǐng gàikuò wénzhāng dàyì.", "Tolong ringkas garis besar artikelnya."),
                        Word("w149_11", "成分", "chéngfèn", "Komponen / kandungan", "Kosakata", "买食品前要看成分。", "Mǎi shípǐn qián yào kàn chéngfèn.", "Sebelum beli makanan harus cek kandungannya."),
                        Word("w149_12", "明显", "míngxiǎn", "Jelas / mencolok", "Kosakata", "买食品前要看成分。", "Mǎi shípǐn qián yào kàn chéngfèn.", "Sebelum beli makanan harus cek kandungannya.")
                    ),
                    exercises = bab149Stage4Part1Exercises,
                    exercisesPart1 = bab149Stage4Part1Exercises,
                    exercisesPart2 = bab149Stage4Part2Exercises
                ),
                Lesson(
                    id = "u149_l5",
                    title = "Tersebar, Terpisah & Asli",
                    subtitle = "Kosakata 分布, 分离, 原",
                    grammarNote = "Latihan percakapan sehari-hari untuk 分布, 分离, 原.",
                    newWords = listOf(
                        Word("w149_13", "分布", "fēnbù", "Tersebar / distribusi", "Kosakata", "人口分布不均匀。", "Rénkǒu fēnbù bù jūnyún.", "Distribusi penduduk tidak merata."),
                        Word("w149_14", "分离", "fēnlí", "Memisahkan / terpisah", "Kosakata", "他们已经分离很多年了。", "Tāmen yǐjīng fēnlí hěnduō nián le.", "Mereka sudah terpisah bertahun-tahun."),
                        Word("w149_15", "原", "yuán", "Asli / semula", "Kosakata", "他们已经分离很多年了。", "Tāmen yǐjīng fēnlí hěnduō nián le.", "Mereka sudah terpisah bertahun-tahun.")
                    ),
                    exercises = bab149Stage5Part1Exercises,
                    exercisesPart1 = bab149Stage5Part1Exercises,
                    exercisesPart2 = bab149Stage5Part2Exercises
                ),
                Lesson(
                    id = "u149_l6",
                    title = "Semula, Tahan Lama & Memperingati",
                    subtitle = "Kosakata 原有, 长久, 纪念",
                    grammarNote = "Latihan percakapan sehari-hari untuk 原有, 长久, 纪念.",
                    newWords = listOf(
                        Word("w149_16", "原有", "yuán yǒu", "Sudah ada semula", "Kosakata", "保持原有的风格。", "Bǎochí yuányǒu de fēnggé.", "Pertahankan gaya yang sudah ada semula."),
                        Word("w149_17", "长久", "chángjiǔ", "Tahan lama / langgeng", "Kosakata", "祝你们的友谊长久。", "Zhù nǐmen de yǒuyì chángjiǔ.", "Semoga persahabatan kalian tahan lama."),
                        Word("w149_18", "纪念", "jìniàn", "Memperingati / kenangan", "Kosakata", "祝你们的友谊长久。", "Zhù nǐmen de yǒuyì chángjiǔ.", "Semoga persahabatan kalian tahan lama.")
                    ),
                    exercises = bab149Stage6Part1Exercises,
                    exercisesPart1 = bab149Stage6Part1Exercises,
                    exercisesPart2 = bab149Stage6Part2Exercises
                ),
                Lesson(
                    id = "u149_l7",
                    title = "Berlebihan & Kacau",
                    subtitle = "Kosakata 过分, 糟糕",
                    grammarNote = "Latihan percakapan sehari-hari untuk 过分, 糟糕.",
                    newWords = listOf(
                        Word("w149_19", "过分", "guòfèn", "Berlebihan", "Kosakata", "你这样说太过分。", "Nǐ zhèyàng shuō tài guòfèn.", "Kamu bicara begitu terlalu berlebihan."),
                        Word("w149_20", "糟糕", "zāogāo", "Buruk / kacau", "Kosakata", "糟糕，我忘记带钥匙了！", "Zāogāo, wǒ wàngjì dài yàoshi le!", "Gawat, saya lupa membawa kunci!")
                    ),
                    exercises = bab149Stage7Part1Exercises,
                    exercisesPart1 = bab149Stage7Part1Exercises,
                    exercisesPart2 = bab149Stage7Part2Exercises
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
                PathNode("u150_n1", "Menciptakan, Berkarya & Penemuan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u150_l1"),
                PathNode("u150_n2", "Merancang, Skema & Tekad", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u150_l2"),
                PathNode("u150_n3", "Berpikir, Pola Pikir & Gagasan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u150_l3"),
                PathNode("u150_n4", "Membayangkan & Merindukan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u150_l4"),
                PathNode("u150_n5", "Menerbitkan, Merilis & Mengunjungi", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u150_l5"),
                PathNode("u150_n6", "Bertanya, Menanyakan & Kuesioner", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u150_l6"),
                PathNode("u150_n7", "Dengan Mudah & Sempit", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u150_l7"),
                PathNode("u150_n8", "Kuis Cerita Bab 150", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u150_l1"),
                PathNode("u150_n9", "Review & Checkpoint Bab 150", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u150_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u150_l1",
                    title = "Menciptakan, Berkarya & Penemuan",
                    subtitle = "Kosakata 创造, 创作, 发明",
                    grammarNote = "Latihan percakapan sehari-hari untuk 创造, 创作, 发明.",
                    newWords = listOf(
                        Word("w150_1", "创造", "chuàngzào", "Menciptakan", "Kosakata", "劳动创造幸福。", "Láodòng chuàngzào xìngfú.", "Kerja keras menciptakan kebahagiaan."),
                        Word("w150_2", "创作", "chuàngzuò", "Berkarya / mencipta karya", "Kosakata", "作家正在创作新小说。", "Zuòjiā zhèngzài chuàngzuò xīn xiǎoshuō.", "Penulis sedang mengarang novel baru."),
                        Word("w150_3", "发明", "fāmíng", "Menemukan / penemuan", "Kosakata", "作家正在创作新小说。", "Zuòjiā zhèngzài chuàngzuò xīn xiǎoshuō.", "Penulis sedang mengarang novel baru.")
                    ),
                    exercises = bab150Stage1Part1Exercises,
                    exercisesPart1 = bab150Stage1Part1Exercises,
                    exercisesPart2 = bab150Stage1Part2Exercises
                ),
                Lesson(
                    id = "u150_l2",
                    title = "Merancang, Skema & Tekad",
                    subtitle = "Kosakata 设计, 方案, 决心",
                    grammarNote = "Latihan percakapan sehari-hari untuk 设计, 方案, 决心.",
                    newWords = listOf(
                        Word("w150_4", "设计", "shèjì", "Merancang / desain", "Kosakata", "这个设计很实用。", "Zhège shèjì hěn shíyòng.", "Desain ini sangat praktis."),
                        Word("w150_5", "方案", "fāng’àn", "Rencana / skema", "Kosakata", "大家讨论了新的方案。", "Dàjiā tǎolùn le xīn de fāng’àn.", "Semua orang membahas skema baru."),
                        Word("w150_6", "决心", "juéxīn", "Tekad / bertekad", "Kosakata", "大家讨论了新的方案。", "Dàjiā tǎolùn le xīn de fāng’àn.", "Semua orang membahas skema baru.")
                    ),
                    exercises = bab150Stage2Part1Exercises,
                    exercisesPart1 = bab150Stage2Part1Exercises,
                    exercisesPart2 = bab150Stage2Part2Exercises
                ),
                Lesson(
                    id = "u150_l3",
                    title = "Berpikir, Pola Pikir & Gagasan",
                    subtitle = "Kosakata 思考, 思维, 思想",
                    grammarNote = "Latihan percakapan sehari-hari untuk 思考, 思维, 思想.",
                    newWords = listOf(
                        Word("w150_7", "思考", "sīkǎo", "Berpikir mendalam", "Kosakata", "请认真思考一下。", "Qǐng rènzhēn sīkǎo yíxià.", "Tolong pikirkan dengan serius sebentar."),
                        Word("w150_8", "思维", "sīwéi", "Pola pikir / pemikiran", "Kosakata", "我们要解放思想，勇于创新。", "Wǒmen yào jiěfàng sīxiǎng, yǒngyú chuàngxīn.", "Kita harus membuka pikiran dan berani berinovasi."),
                        Word("w150_9", "思想", "sīxiǎng", "Pikiran / gagasan", "Kosakata", "我们要解放思想，勇于创新。", "Wǒmen yào jiěfàng sīxiǎng, yǒngyú chuàngxīn.", "Kita harus membuka pikiran dan berani berinovasi.")
                    ),
                    exercises = bab150Stage3Part1Exercises,
                    exercisesPart1 = bab150Stage3Part1Exercises,
                    exercisesPart2 = bab150Stage3Part2Exercises
                ),
                Lesson(
                    id = "u150_l4",
                    title = "Membayangkan & Merindukan",
                    subtitle = "Kosakata 想象, 想念, 随意",
                    grammarNote = "Latihan percakapan sehari-hari untuk 想象, 想念, 随意.",
                    newWords = listOf(
                        Word("w150_10", "想象", "xiǎngxiàng", "Membayangkan", "Kosakata", "我很想念家人。", "Wǒ hěn xiǎngniàn jiārén.", "Saya sangat merindukan keluarga."),
                        Word("w150_11", "想念", "xiǎngniàn", "Merindukan", "Kosakata", "结果比我想象的好。", "Jiéguǒ bǐ wǒ xiǎngxiàng de hǎo.", "Hasilnya lebih baik dari yang saya bayangkan."),
                        Word("w150_12", "随意", "suíyì", "Sesuka hati / santai", "Kosakata", "结果比我想象的好。", "Jiéguǒ bǐ wǒ xiǎngxiàng de hǎo.", "Hasilnya lebih baik dari yang saya bayangkan.")
                    ),
                    exercises = bab150Stage4Part1Exercises,
                    exercisesPart1 = bab150Stage4Part1Exercises,
                    exercisesPart2 = bab150Stage4Part2Exercises
                ),
                Lesson(
                    id = "u150_l5",
                    title = "Menerbitkan, Merilis & Mengunjungi",
                    subtitle = "Kosakata 发表, 发布, 访问",
                    grammarNote = "Latihan percakapan sehari-hari untuk 发表, 发布, 访问.",
                    newWords = listOf(
                        Word("w150_13", "发表", "fābiǎo", "Menerbitkan / mengemukakan", "Kosakata", "他发表了演讲。", "Tā fābiǎo le yǎnjiǎng.", "Dia menyampaikan pidato."),
                        Word("w150_14", "发布", "fābù", "Merilis / mengumumkan", "Kosakata", "欢迎大家访问我们的网站。", "Huānyíng dàjiā fǎngwèn wǒmen de wǎngzhàn.", "Selamat datang mengunjungi situs web kami."),
                        Word("w150_15", "访问", "fǎngwèn", "Mengunjungi / wawancara", "Kosakata", "欢迎大家访问我们的网站。", "Huānyíng dàjiā fǎngwèn wǒmen de wǎngzhàn.", "Selamat datang mengunjungi situs web kami.")
                    ),
                    exercises = bab150Stage5Part1Exercises,
                    exercisesPart1 = bab150Stage5Part1Exercises,
                    exercisesPart2 = bab150Stage5Part2Exercises
                ),
                Lesson(
                    id = "u150_l6",
                    title = "Bertanya, Menanyakan & Kuesioner",
                    subtitle = "Kosakata 提问, 询问, 问卷",
                    grammarNote = "Latihan percakapan sehari-hari untuk 提问, 询问, 问卷.",
                    newWords = listOf(
                        Word("w150_16", "提问", "tíwèn", "Mengajukan pertanyaan", "Kosakata", "有问题可以提问。", "Yǒu wèntí kěyǐ tíwèn.", "Kalau ada pertanyaan boleh diajukan."),
                        Word("w150_17", "询问", "xúnwèn", "Menanyakan", "Kosakata", "我去前台询问了一下。", "Wǒ qù qiántái xúnwèn le yíxià.", "Saya pergi ke resepsionis untuk menanyakan sebentar."),
                        Word("w150_18", "问卷", "wènjuàn", "Kuesioner / angket", "Kosakata", "我去前台询问了一下。", "Wǒ qù qiántái xúnwèn le yíxià.", "Saya pergi ke resepsionis untuk menanyakan sebentar.")
                    ),
                    exercises = bab150Stage6Part1Exercises,
                    exercisesPart1 = bab150Stage6Part1Exercises,
                    exercisesPart2 = bab150Stage6Part2Exercises
                ),
                Lesson(
                    id = "u150_l7",
                    title = "Dengan Mudah & Sempit",
                    subtitle = "Kosakata 轻易, 窄",
                    grammarNote = "Latihan percakapan sehari-hari untuk 轻易, 窄.",
                    newWords = listOf(
                        Word("w150_19", "轻易", "qīngyì", "Dengan mudah", "Kosakata", "别轻易放弃。", "Bié qīngyì fàngqì.", "Jangan menyerah dengan mudah."),
                        Word("w150_20", "窄", "zhǎi", "Sempit", "Kosakata", "成功不是轻易就能得到的。", "Chénggōng búshì qīngyì jiùnéng dédào de.", "Kesuksesan tidak bisa didapat dengan mudah.")
                    ),
                    exercises = bab150Stage7Part1Exercises,
                    exercisesPart1 = bab150Stage7Part1Exercises,
                    exercisesPart2 = bab150Stage7Part2Exercises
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
                PathNode("u151_n1", "Berkonsentrasi, Tekun & Mengamati", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u151_l1"),
                PathNode("u151_n2", "Ingatan, Kesadaran & Menghayati", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u151_l2"),
                PathNode("u151_n3", "Sadar Diri, Mengenali & Mengonfirmasi", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u151_l3"),
                PathNode("u151_n4", "Mendaftar, Registrasi & Mencatat", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u151_l4"),
                PathNode("u151_n5", "Memimpin, Mengambil & Unggul", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u151_l5"),
                PathNode("u151_n6", "Bidang, Ternama & Peringatan Tahunan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u151_l6"),
                PathNode("u151_n7", "Keringat & Mulut", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u151_l7"),
                PathNode("u151_n8", "Kuis Cerita Bab 151", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u151_l1"),
                PathNode("u151_n9", "Review & Checkpoint Bab 151", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u151_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u151_l1",
                    title = "Berkonsentrasi, Tekun & Mengamati",
                    subtitle = "Kosakata 集中, 专心, 观察",
                    grammarNote = "Latihan percakapan sehari-hari untuk 集中, 专心, 观察.",
                    newWords = listOf(
                        Word("w151_1", "集中", "jízhōng", "Berkonsentrasi / terpusat", "Kosakata", "请集中注意力。", "Qǐng jízhōng zhùyìlì.", "Tolong pusatkan perhatian."),
                        Word("w151_2", "专心", "zhuānxīn", "Tekun / penuh perhatian", "Kosakata", "我们要仔细观察周围环境。", "Wǒmen yào zǐxì guānchá zhōuwéi huánjìng.", "Kita harus mengamati lingkungan sekitar dengan teliti."),
                        Word("w151_3", "观察", "guānchá", "Mengamati", "Kosakata", "我们要仔细观察周围环境。", "Wǒmen yào zǐxì guānchá zhōuwéi huánjìng.", "Kita harus mengamati lingkungan sekitar dengan teliti.")
                    ),
                    exercises = bab151Stage1Part1Exercises,
                    exercisesPart1 = bab151Stage1Part1Exercises,
                    exercisesPart2 = bab151Stage1Part2Exercises
                ),
                Lesson(
                    id = "u151_l2",
                    title = "Ingatan, Kesadaran & Menghayati",
                    subtitle = "Kosakata 记忆, 意识, 体会",
                    grammarNote = "Latihan percakapan sehari-hari untuk 记忆, 意识, 体会.",
                    newWords = listOf(
                        Word("w151_4", "记忆", "jìyì", "Ingatan / mengingat", "Kosakata", "我记忆很深刻。", "Wǒ jìyì hěn shēnkè.", "Ingatan saya sangat mendalam."),
                        Word("w151_5", "意识", "yìshí", "Kesadaran / menyadari", "Kosakata", "他终于意识到自己错了。", "Tā zhōngyú yìshí dào zìjǐ cuòle.", "Dia akhirnya menyadari dirinya salah."),
                        Word("w151_6", "体会", "tǐhuì", "Menghayati / memahami", "Kosakata", "他终于意识到自己错了。", "Tā zhōngyú yìshí dào zìjǐ cuòle.", "Dia akhirnya menyadari dirinya salah.")
                    ),
                    exercises = bab151Stage2Part1Exercises,
                    exercisesPart1 = bab151Stage2Part1Exercises,
                    exercisesPart2 = bab151Stage2Part2Exercises
                ),
                Lesson(
                    id = "u151_l3",
                    title = "Sadar Diri, Mengenali & Mengonfirmasi",
                    subtitle = "Kosakata 自觉, 认, 确认",
                    grammarNote = "Latihan percakapan sehari-hari untuk 自觉, 认, 确认.",
                    newWords = listOf(
                        Word("w151_7", "自觉", "zìjué", "Sadar diri / berinisiatif", "Kosakata", "大家都很自觉。", "Dàjiā dōu hěn zìjué.", "Semua orang sangat sadar diri."),
                        Word("w151_8", "认", "rèn", "Mengenali", "Kosakata", "我差点没认出他来。", "Wǒ chàdiǎn méi rèn chū tālái.", "Saya hampir tidak mengenalinya."),
                        Word("w151_9", "确认", "quèrèn", "Mengonfirmasi", "Kosakata", "我差点没认出他来。", "Wǒ chàdiǎn méi rèn chū tālái.", "Saya hampir tidak mengenalinya.")
                    ),
                    exercises = bab151Stage3Part1Exercises,
                    exercisesPart1 = bab151Stage3Part1Exercises,
                    exercisesPart2 = bab151Stage3Part2Exercises
                ),
                Lesson(
                    id = "u151_l4",
                    title = "Mendaftar, Registrasi & Mencatat",
                    subtitle = "Kosakata 登记, 注册, 记载",
                    grammarNote = "Latihan percakapan sehari-hari untuk 登记, 注册, 记载.",
                    newWords = listOf(
                        Word("w151_10", "登记", "dēngjì", "Mendaftar / mencatat", "Kosakata", "请先登记信息。", "Qǐng xiān dēngjì xìnxī.", "Tolong daftarkan informasi dulu."),
                        Word("w151_11", "注册", "zhùcè", "Mendaftar akun / registrasi", "Kosakata", "历史书上记载了这件事。", "Lìshǐ shū shàng jìzǎi le zhèjiànshì.", "Buku sejarah mencatat peristiwa ini."),
                        Word("w151_12", "记载", "jìzǎi", "Mencatat sejarah", "Kosakata", "历史书上记载了这件事。", "Lìshǐ shū shàng jìzǎi le zhèjiànshì.", "Buku sejarah mencatat peristiwa ini.")
                    ),
                    exercises = bab151Stage4Part1Exercises,
                    exercisesPart1 = bab151Stage4Part1Exercises,
                    exercisesPart2 = bab151Stage4Part2Exercises
                ),
                Lesson(
                    id = "u151_l5",
                    title = "Memimpin, Mengambil & Unggul",
                    subtitle = "Kosakata 领, 领取, 领先",
                    grammarNote = "Latihan percakapan sehari-hari untuk 领, 领取, 领先.",
                    newWords = listOf(
                        Word("w151_13", "领", "lǐng", "Memimpin / kerah", "Kosakata", "他领我们参观。", "Tā lǐng wǒmen cānguān.", "Dia memimpin kami berkeliling."),
                        Word("w151_14", "领取", "lǐngqǔ", "Mengambil / menerima", "Kosakata", "请到一楼领取您包裹。", "Qǐng dào yīlóu lǐngqǔ nín bāoguǒ.", "Silakan ambil paket Anda di lantai satu."),
                        Word("w151_15", "领先", "lǐngxiān", "Unggul / memimpin", "Kosakata", "请到一楼领取您包裹。", "Qǐng dào yīlóu lǐngqǔ nín bāoguǒ.", "Silakan ambil paket Anda di lantai satu.")
                    ),
                    exercises = bab151Stage5Part1Exercises,
                    exercisesPart1 = bab151Stage5Part1Exercises,
                    exercisesPart2 = bab151Stage5Part2Exercises
                ),
                Lesson(
                    id = "u151_l6",
                    title = "Bidang, Ternama & Peringatan Tahunan",
                    subtitle = "Kosakata 领域, 知名, 周年",
                    grammarNote = "Latihan percakapan sehari-hari untuk 领域, 知名, 周年.",
                    newWords = listOf(
                        Word("w151_16", "领域", "lǐngyù", "Bidang / ranah", "Kosakata", "他是知名专家。", "Tā shì zhīmíng zhuānjiā.", "Dia adalah pakar ternama."),
                        Word("w151_17", "知名", "zhīmíng", "Terkenal / ternama", "Kosakata", "她在医学领域很有成就。", "Tā zài yīxué lǐngyù hěnyǒu chéngjiù.", "Dia sangat berprestasi di bidang kedokteran."),
                        Word("w151_18", "周年", "zhōunián", "Peringatan tahunan", "Kosakata", "她在医学领域很有成就。", "Tā zài yīxué lǐngyù hěnyǒu chéngjiù.", "Dia sangat berprestasi di bidang kedokteran.")
                    ),
                    exercises = bab151Stage6Part1Exercises,
                    exercisesPart1 = bab151Stage6Part1Exercises,
                    exercisesPart2 = bab151Stage6Part2Exercises
                ),
                Lesson(
                    id = "u151_l7",
                    title = "Keringat & Mulut",
                    subtitle = "Kosakata 汗水, 嘴巴",
                    grammarNote = "Latihan percakapan sehari-hari untuk 汗水, 嘴巴.",
                    newWords = listOf(
                        Word("w151_19", "汗水", "hànshuǐ", "Keringat", "Kosakata", "他擦了擦汗水。", "Tā cā le cā hànshuǐ.", "Dia menyeka keringatnya."),
                        Word("w151_20", "嘴巴", "zuǐba", "Mulut", "Kosakata", "成功背后都是辛勤的汗水。", "Chénggōng bèihòu dōushì xīnqín de hànshuǐ.", "Di balik kesuksesan ada keringat kerja keras.")
                    ),
                    exercises = bab151Stage7Part1Exercises,
                    exercisesPart1 = bab151Stage7Part1Exercises,
                    exercisesPart2 = bab151Stage7Part2Exercises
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
                PathNode("u152_n1", "Eksperimen, Laboratorium & Uji Coba", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u152_l1"),
                PathNode("u152_n2", "Fisika, Kimia & Disiplin Ilmu", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u152_l2"),
                PathNode("u152_n3", "Mengukur, Kadar & Merekam", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u152_l3"),
                PathNode("u152_n4", "Fakta, Kondisi Kini & Lokasi", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u152_l4"),
                PathNode("u152_n5", "Mencari, Mengumumkan & Menampilkan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u152_l5"),
                PathNode("u152_n6", "Menurut, Semaksimal Mungkin & Awalnya", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u152_l6"),
                PathNode("u152_n7", "Latar Pendidikan & Kue Pipih", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u152_l7"),
                PathNode("u152_n8", "Kuis Cerita Bab 152", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u152_l1"),
                PathNode("u152_n9", "Review & Checkpoint Bab 152", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u152_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u152_l1",
                    title = "Eksperimen, Laboratorium & Uji Coba",
                    subtitle = "Kosakata 实验, 实验室, 试验",
                    grammarNote = "Latihan percakapan sehari-hari untuk 实验, 实验室, 试验.",
                    newWords = listOf(
                        Word("w152_1", "实验", "shíyàn", "Eksperimen / percobaan", "Kosakata", "我们在做实验。", "Wǒmen zài zuò shíyàn.", "Kami sedang melakukan eksperimen."),
                        Word("w152_2", "实验室", "shíyànshì", "Laboratorium", "Kosakata", "新药物需要经过多次试验。", "Xīn yàowù xūyào jīngguò duōcì shìyàn.", "Obat baru perlu melewati banyak uji coba."),
                        Word("w152_3", "试验", "shìyàn", "Uji coba / menguji", "Kosakata", "新药物需要经过多次试验。", "Xīn yàowù xūyào jīngguò duōcì shìyàn.", "Obat baru perlu melewati banyak uji coba.")
                    ),
                    exercises = bab152Stage1Part1Exercises,
                    exercisesPart1 = bab152Stage1Part1Exercises,
                    exercisesPart2 = bab152Stage1Part2Exercises
                ),
                Lesson(
                    id = "u152_l2",
                    title = "Fisika, Kimia & Disiplin Ilmu",
                    subtitle = "Kosakata 物理, 化学, 学科",
                    grammarNote = "Latihan percakapan sehari-hari untuk 物理, 化学, 学科.",
                    newWords = listOf(
                        Word("w152_4", "物理", "wùlǐ", "Fisika", "Kosakata", "我喜欢学物理。", "Wǒ xǐhuan xué wùlǐ.", "Saya suka belajar fisika."),
                        Word("w152_5", "化学", "huàxué", "Kimia", "Kosakata", "大学里有很多不同学科。", "Dàxué lǐ yǒu hěnduō bùtóng xuékē.", "Di universitas ada banyak disiplin ilmu berbeda."),
                        Word("w152_6", "学科", "xuékē", "Disiplin ilmu", "Kosakata", "大学里有很多不同学科。", "Dàxué lǐ yǒu hěnduō bùtóng xuékē.", "Di universitas ada banyak disiplin ilmu berbeda.")
                    ),
                    exercises = bab152Stage2Part1Exercises,
                    exercisesPart1 = bab152Stage2Part1Exercises,
                    exercisesPart2 = bab152Stage2Part2Exercises
                ),
                Lesson(
                    id = "u152_l3",
                    title = "Mengukur, Kadar & Merekam",
                    subtitle = "Kosakata 测, 含量, 录",
                    grammarNote = "Latihan percakapan sehari-hari untuk 测, 含量, 录.",
                    newWords = listOf(
                        Word("w152_7", "测", "cè", "Mengukur", "Kosakata", "医生给我测体温。", "Yīshēng gěi wǒ cè tǐwēn.", "Dokter mengukur suhu tubuh saya."),
                        Word("w152_8", "含量", "hánliàng", "Kadar / kandungan", "Kosakata", "这种水果维生素含量很高。", "Zhèzhǒng shuǐguǒ wéishēngsù hánliàng hěn gāo.", "Kadar vitamin buah ini sangat tinggi."),
                        Word("w152_9", "录", "lù", "Merekam / mencatat", "Kosakata", "这种水果维生素含量很高。", "Zhèzhǒng shuǐguǒ wéishēngsù hánliàng hěn gāo.", "Kadar vitamin buah ini sangat tinggi.")
                    ),
                    exercises = bab152Stage3Part1Exercises,
                    exercisesPart1 = bab152Stage3Part1Exercises,
                    exercisesPart2 = bab152Stage3Part2Exercises
                ),
                Lesson(
                    id = "u152_l4",
                    title = "Fakta, Kondisi Kini & Lokasi",
                    subtitle = "Kosakata 事实, 现状, 现场",
                    grammarNote = "Latihan percakapan sehari-hari untuk 事实, 现状, 现场.",
                    newWords = listOf(
                        Word("w152_10", "事实", "shìshí", "Fakta", "Kosakata", "这是事实。", "Zhè shì shìshí.", "Ini adalah fakta."),
                        Word("w152_11", "现状", "xiànzhuàng", "Kondisi saat ini", "Kosakata", "我们必须改变目前的现状。", "Wǒmen bìxū gǎibiàn mùqián de xiànzhuàng.", "Kita harus mengubah kondisi saat ini."),
                        Word("w152_12", "现场", "xiànchǎng", "Lokasi kejadian / langsung", "Kosakata", "我们必须改变目前的现状。", "Wǒmen bìxū gǎibiàn mùqián de xiànzhuàng.", "Kita harus mengubah kondisi saat ini.")
                    ),
                    exercises = bab152Stage4Part1Exercises,
                    exercisesPart1 = bab152Stage4Part1Exercises,
                    exercisesPart2 = bab152Stage4Part2Exercises
                ),
                Lesson(
                    id = "u152_l5",
                    title = "Mencari, Mengumumkan & Menampilkan",
                    subtitle = "Kosakata 搜索, 宣布, 展现",
                    grammarNote = "Latihan percakapan sehari-hari untuk 搜索, 宣布, 展现.",
                    newWords = listOf(
                        Word("w152_13", "搜索", "sōusuǒ", "Mencari / menelusuri", "Kosakata", "我在网上搜索资料。", "Wǒ zài wǎngshàng sōusuǒ zīliào.", "Saya mencari bahan di internet."),
                        Word("w152_14", "宣布", "xuānbù", "Mengumumkan", "Kosakata", "这场表演展现了传统艺术。", "Zhèchǎng biǎoyǎn zhǎnxiàn le chuántǒng yìshù.", "Pertunjukan ini menampilkan seni tradisional."),
                        Word("w152_15", "展现", "zhǎnxiàn", "Menampilkan / menampakkan", "Kosakata", "这场表演展现了传统艺术。", "Zhèchǎng biǎoyǎn zhǎnxiàn le chuántǒng yìshù.", "Pertunjukan ini menampilkan seni tradisional.")
                    ),
                    exercises = bab152Stage5Part1Exercises,
                    exercisesPart1 = bab152Stage5Part1Exercises,
                    exercisesPart2 = bab152Stage5Part2Exercises
                ),
                Lesson(
                    id = "u152_l6",
                    title = "Menurut, Semaksimal Mungkin & Awalnya",
                    subtitle = "Kosakata 据, 尽量, 最初",
                    grammarNote = "Latihan percakapan sehari-hari untuk 据, 尽量, 最初.",
                    newWords = listOf(
                        Word("w152_16", "据", "jù", "Menurut / berdasarkan", "Kosakata", "我尽量早点到。", "Wǒ jǐnliàng zǎodiǎn dào.", "Saya usahakan datang lebih awal."),
                        Word("w152_17", "尽量", "jǐnliàng", "Semaksimal mungkin", "Kosakata", "据说明天会下大雪。", "Jù shuōmíngtiān huì xià dàxuě.", "Katanya besok akan turun salju lebat."),
                        Word("w152_18", "最初", "zuìchū", "Pada awalnya", "Kosakata", "据说明天会下大雪。", "Jù shuōmíngtiān huì xià dàxuě.", "Katanya besok akan turun salju lebat.")
                    ),
                    exercises = bab152Stage6Part1Exercises,
                    exercisesPart1 = bab152Stage6Part1Exercises,
                    exercisesPart2 = bab152Stage6Part2Exercises
                ),
                Lesson(
                    id = "u152_l7",
                    title = "Latar Pendidikan & Kue Pipih",
                    subtitle = "Kosakata 学历, 饼",
                    grammarNote = "Latihan percakapan sehari-hari untuk 学历, 饼.",
                    newWords = listOf(
                        Word("w152_19", "学历", "xuélì", "Latar pendidikan", "Kosakata", "这份工作看重学历。", "Zhèfèn gōngzuò kànzhòng xuélì.", "Pekerjaan ini mementingkan latar pendidikan."),
                        Word("w152_20", "饼", "bǐng", "Kue pipih / biskuit", "Kosakata", "能力有时候比学历更重要。", "Nénglì yǒushíhou bǐ xuélì gèng zhòngyào.", "Kemampuan terkadang lebih penting daripada ijazah.")
                    ),
                    exercises = bab152Stage7Part1Exercises,
                    exercisesPart1 = bab152Stage7Part1Exercises,
                    exercisesPart2 = bab152Stage7Part2Exercises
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
                PathNode("u153_n1", "Menghitung, Komputer & Statistik", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u153_l1"),
                PathNode("u153_n2", "Proporsi, Rata-Rata & Seimbang", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u153_l2"),
                PathNode("u153_n3", "Membilang, Tak Terhitung & Ratus Juta", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u153_l3"),
                PathNode("u153_n4", "Penggaris, Datar & Kedalaman", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u153_l4"),
                PathNode("u153_n5", "Memperdalam, Mempercepat & Sistem", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u153_l5"),
                PathNode("u153_n6", "Menghapus, Mengulurkan & Langka", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u153_l6"),
                PathNode("u153_n7", "Diet & Malam Imlek", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u153_l7"),
                PathNode("u153_n8", "Kuis Cerita Bab 153", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u153_l1"),
                PathNode("u153_n9", "Review & Checkpoint Bab 153", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u153_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u153_l1",
                    title = "Menghitung, Komputer & Statistik",
                    subtitle = "Kosakata 计算, 计算机, 统计",
                    grammarNote = "Latihan percakapan sehari-hari untuk 计算, 计算机, 统计.",
                    newWords = listOf(
                        Word("w153_1", "计算", "jìsuàn", "Menghitung", "Kosakata", "我在计算费用。", "Wǒ zài jìsuàn fèiyòng.", "Saya sedang menghitung biaya."),
                        Word("w153_2", "计算机", "jìsuànjī", "Komputer", "Kosakata", "请统计一下参加的人数。", "Qǐng tǒngjì yíxià cānjiā de rénshù.", "Tolong hitung total jumlah peserta."),
                        Word("w153_3", "统计", "tǒngjì", "Statistik / menghitung total", "Kosakata", "请统计一下参加的人数。", "Qǐng tǒngjì yíxià cānjiā de rénshù.", "Tolong hitung total jumlah peserta.")
                    ),
                    exercises = bab153Stage1Part1Exercises,
                    exercisesPart1 = bab153Stage1Part1Exercises,
                    exercisesPart2 = bab153Stage1Part2Exercises
                ),
                Lesson(
                    id = "u153_l2",
                    title = "Proporsi, Rata-Rata & Seimbang",
                    subtitle = "Kosakata 比例, 平均, 平衡",
                    grammarNote = "Latihan percakapan sehari-hari untuk 比例, 平均, 平衡.",
                    newWords = listOf(
                        Word("w153_4", "比例", "bǐlì", "Proporsi / rasio", "Kosakata", "男女比例很均衡。", "Nánnǚ bǐlì hěn jūnhéng.", "Proporsi pria dan wanita sangat seimbang."),
                        Word("w153_5", "平均", "píngjūn", "Rata-rata", "Kosakata", "工作和生活要保持平衡。", "Gōngzuò hé shēnghuó yào bǎochí pínghéng.", "Pekerjaan dan kehidupan harus tetap seimbang."),
                        Word("w153_6", "平衡", "pínghéng", "Seimbang / menyeimbangkan", "Kosakata", "工作和生活要保持平衡。", "Gōngzuò hé shēnghuó yào bǎochí pínghéng.", "Pekerjaan dan kehidupan harus tetap seimbang.")
                    ),
                    exercises = bab153Stage2Part1Exercises,
                    exercisesPart1 = bab153Stage2Part1Exercises,
                    exercisesPart2 = bab153Stage2Part2Exercises
                ),
                Lesson(
                    id = "u153_l3",
                    title = "Membilang, Tak Terhitung & Ratus Juta",
                    subtitle = "Kosakata 数, 无数, 亿",
                    grammarNote = "Latihan percakapan sehari-hari untuk 数, 无数, 亿.",
                    newWords = listOf(
                        Word("w153_7", "数", "shǔ", "Membilang / menghitung", "Kosakata", "宝宝会数数字了。", "Bǎobao huì shǔ shùzì le.", "Bayi itu sudah bisa membilang angka."),
                        Word("w153_8", "无数", "wúshù", "Tak terhitung", "Kosakata", "中国有十多亿人口。", "Zhōngguó yǒu shíduō yì rénkǒu.", "Tiongkok memiliki lebih dari satu miliar penduduk."),
                        Word("w153_9", "亿", "yì", "Ratus juta", "Kosakata", "中国有十多亿人口。", "Zhōngguó yǒu shíduō yì rénkǒu.", "Tiongkok memiliki lebih dari satu miliar penduduk.")
                    ),
                    exercises = bab153Stage3Part1Exercises,
                    exercisesPart1 = bab153Stage3Part1Exercises,
                    exercisesPart2 = bab153Stage3Part2Exercises
                ),
                Lesson(
                    id = "u153_l4",
                    title = "Penggaris, Datar & Kedalaman",
                    subtitle = "Kosakata 尺子, 平, 深度",
                    grammarNote = "Latihan percakapan sehari-hari untuk 尺子, 平, 深度.",
                    newWords = listOf(
                        Word("w153_10", "尺子", "chǐzi", "Penggaris", "Kosakata", "借我用下尺子。", "Jiè wǒ yòng xià chǐzi.", "Pinjamkan saya penggaris sebentar."),
                        Word("w153_11", "平", "píng", "Datar / rata", "Kosakata", "这个泳池的深度是两米。", "Zhège yǒngchí de shēndù shì liǎngmǐ.", "Kedalaman kolam renang ini dua meter."),
                        Word("w153_12", "深度", "shēndù", "Kedalaman", "Kosakata", "这个泳池的深度是两米。", "Zhège yǒngchí de shēndù shì liǎngmǐ.", "Kedalaman kolam renang ini dua meter.")
                    ),
                    exercises = bab153Stage4Part1Exercises,
                    exercisesPart1 = bab153Stage4Part1Exercises,
                    exercisesPart2 = bab153Stage4Part2Exercises
                ),
                Lesson(
                    id = "u153_l5",
                    title = "Memperdalam, Mempercepat & Sistem",
                    subtitle = "Kosakata 加深, 加速, 系统",
                    grammarNote = "Latihan percakapan sehari-hari untuk 加深, 加速, 系统.",
                    newWords = listOf(
                        Word("w153_13", "加深", "jiāshēn", "Memperdalam", "Kosakata", "汽车突然加速了。", "Qìchē tūrán jiāsù le.", "Mobil tiba-tiba mempercepat laju."),
                        Word("w153_14", "加速", "jiāsù", "Mempercepat", "Kosakata", "交流可以加深彼此的了解。", "Jiāoliú kěyǐ jiāshēn bǐcǐ de liǎojiě.", "Komunikasi bisa memperdalam pemahaman satu sama lain."),
                        Word("w153_15", "系统", "xìtǒng", "Sistem / sistematis", "Kosakata", "交流可以加深彼此的了解。", "Jiāoliú kěyǐ jiāshēn bǐcǐ de liǎojiě.", "Komunikasi bisa memperdalam pemahaman satu sama lain.")
                    ),
                    exercises = bab153Stage5Part1Exercises,
                    exercisesPart1 = bab153Stage5Part1Exercises,
                    exercisesPart2 = bab153Stage5Part2Exercises
                ),
                Lesson(
                    id = "u153_l6",
                    title = "Menghapus, Mengulurkan & Langka",
                    subtitle = "Kosakata 删除, 伸, 难得",
                    grammarNote = "Latihan percakapan sehari-hari untuk 删除, 伸, 难得.",
                    newWords = listOf(
                        Word("w153_16", "删除", "shānchú", "Menghapus", "Kosakata", "我删除了旧照片。", "Wǒ shānchú le jiù zhàopiàn.", "Saya sudah menghapus foto lama."),
                        Word("w153_17", "伸", "shēn", "Mengulurkan / meregangkan", "Kosakata", "他伸出手和我握手。", "Tā shēnchū shǒu hé wǒ wòshǒu.", "Dia mengulurkan tangan berjabat tangan dengan saya."),
                        Word("w153_18", "难得", "nándé", "Langka / sulit didapat", "Kosakata", "他伸出手和我握手。", "Tā shēnchū shǒu hé wǒ wòshǒu.", "Dia mengulurkan tangan berjabat tangan dengan saya.")
                    ),
                    exercises = bab153Stage6Part1Exercises,
                    exercisesPart1 = bab153Stage6Part1Exercises,
                    exercisesPart2 = bab153Stage6Part2Exercises
                ),
                Lesson(
                    id = "u153_l7",
                    title = "Diet & Malam Imlek",
                    subtitle = "Kosakata 减肥, 除夕",
                    grammarNote = "Latihan percakapan sehari-hari untuk 减肥, 除夕.",
                    newWords = listOf(
                        Word("w153_19", "减肥", "jiǎnféi", "Menurunkan berat badan", "Kosakata", "她最近在减肥。", "Tā zuìjìn zài jiǎnféi.", "Dia belakangan ini sedang diet."),
                        Word("w153_20", "除夕", "chúxī", "Malam Tahun Baru Imlek", "Kosakata", "除夕夜全家一起吃年夜饭。", "Chúxī yè quánjiā yìqǐ chī niányèfàn.", "Malam Imlek sekeluarga makan malam bersama.")
                    ),
                    exercises = bab153Stage7Part1Exercises,
                    exercisesPart1 = bab153Stage7Part1Exercises,
                    exercisesPart2 = bab153Stage7Part2Exercises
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
                PathNode("u154_n1", "Tes, Lembar Ujian & Lulus", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u154_l1"),
                PathNode("u154_n2", "Dasar, Menengah & Lanjut", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u154_l2"),
                PathNode("u154_n3", "Level, Naik Tingkat & Super", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u154_l3"),
                PathNode("u154_n4", "Unggul, Sangat Baik & Rekor", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u154_l4"),
                PathNode("u154_n5", "Sertifikat, Referensi & Sama Dengan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u154_l5"),
                PathNode("u154_n6", "Mengejar, Mengupayakan & Tim", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u154_l6"),
                PathNode("u154_n7", "Kebutuhan & Tetikus", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u154_l7"),
                PathNode("u154_n8", "Kuis Cerita Bab 154", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u154_l1"),
                PathNode("u154_n9", "Review & Checkpoint Bab 154", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u154_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u154_l1",
                    title = "Tes, Lembar Ujian & Lulus",
                    subtitle = "Kosakata 测试, 试卷, 及格",
                    grammarNote = "Latihan percakapan sehari-hari untuk 测试, 试卷, 及格.",
                    newWords = listOf(
                        Word("w154_1", "测试", "cèshì", "Menguji / tes", "Kosakata", "明天有听力测试。", "Míngtiān yǒu tīnglì cèshì.", "Besok ada tes menyimak."),
                        Word("w154_2", "试卷", "shìjuàn", "Lembar ujian", "Kosakata", "老师正在批改期末试卷。", "Lǎoshī zhèngzài pīgǎi qīmò shìjuàn.", "Guru sedang memeriksa lembar ujian akhir."),
                        Word("w154_3", "及格", "jígé", "Lulus ujian", "Kosakata", "老师正在批改期末试卷。", "Lǎoshī zhèngzài pīgǎi qīmò shìjuàn.", "Guru sedang memeriksa lembar ujian akhir.")
                    ),
                    exercises = bab154Stage1Part1Exercises,
                    exercisesPart1 = bab154Stage1Part1Exercises,
                    exercisesPart2 = bab154Stage1Part2Exercises
                ),
                Lesson(
                    id = "u154_l2",
                    title = "Dasar, Menengah & Lanjut",
                    subtitle = "Kosakata 初级, 中级, 高级",
                    grammarNote = "Latihan percakapan sehari-hari untuk 初级, 中级, 高级.",
                    newWords = listOf(
                        Word("w154_4", "初级", "chūjí", "Tingkat dasar", "Kosakata", "我在上初级班。", "Wǒ zài shàng chūjí bān.", "Saya sedang ikut kelas tingkat dasar."),
                        Word("w154_5", "中级", "zhōngjí", "Tingkat menengah", "Kosakata", "这本书适合中级学习者。", "Zhè běn shū shìhé zhōngjí xuéxízhě.", "Buku ini cocok untuk pelajar tingkat menengah."),
                        Word("w154_6", "高级", "gāojí", "Tingkat lanjut", "Kosakata", "这本书适合中级学习者。", "Zhè běn shū shìhé zhōngjí xuéxízhě.", "Buku ini cocok untuk pelajar tingkat menengah.")
                    ),
                    exercises = bab154Stage2Part1Exercises,
                    exercisesPart1 = bab154Stage2Part1Exercises,
                    exercisesPart2 = bab154Stage2Part2Exercises
                ),
                Lesson(
                    id = "u154_l3",
                    title = "Level, Naik Tingkat & Super",
                    subtitle = "Kosakata 级, 升级, 超级",
                    grammarNote = "Latihan percakapan sehari-hari untuk 级, 升级, 超级.",
                    newWords = listOf(
                        Word("w154_7", "级", "jí", "Tingkat / level", "Kosakata", "他考过了五级。", "Tā kǎoguò le wǔ jí.", "Dia sudah lulus tingkat lima."),
                        Word("w154_8", "升级", "shēngjí", "Naik tingkat / upgrade", "Kosakata", "手机软件昨晚自动升级了。", "Shǒujī ruǎnjiàn zuówǎn zìdòng shēngjí le.", "Aplikasi ponsel semalam otomatis naik tingkat."),
                        Word("w154_9", "超级", "chāojí", "Super / sangat", "Kosakata", "手机软件昨晚自动升级了。", "Shǒujī ruǎnjiàn zuówǎn zìdòng shēngjí le.", "Aplikasi ponsel semalam otomatis naik tingkat.")
                    ),
                    exercises = bab154Stage3Part1Exercises,
                    exercisesPart1 = bab154Stage3Part1Exercises,
                    exercisesPart2 = bab154Stage3Part2Exercises
                ),
                Lesson(
                    id = "u154_l4",
                    title = "Unggul, Sangat Baik & Rekor",
                    subtitle = "Kosakata 出色, 优良, 纪录",
                    grammarNote = "Latihan percakapan sehari-hari untuk 出色, 优良, 纪录.",
                    newWords = listOf(
                        Word("w154_10", "出色", "chūsè", "Luar biasa / unggul", "Kosakata", "她表现非常出色。", "Tā biǎoxiàn fēicháng chūsè.", "Penampilannya sangat luar biasa."),
                        Word("w154_11", "优良", "yōuliáng", "Sangat baik / unggul", "Kosakata", "这家工厂的产品质量优良。", "Zhèjiā gōngchǎng de chǎnpǐn zhìliàng yōuliáng.", "Kualitas produk pabrik ini sangat baik."),
                        Word("w154_12", "纪录", "jìlù", "Rekor prestasi", "Kosakata", "这家工厂的产品质量优良。", "Zhèjiā gōngchǎng de chǎnpǐn zhìliàng yōuliáng.", "Kualitas produk pabrik ini sangat baik.")
                    ),
                    exercises = bab154Stage4Part1Exercises,
                    exercisesPart1 = bab154Stage4Part1Exercises,
                    exercisesPart2 = bab154Stage4Part2Exercises
                ),
                Lesson(
                    id = "u154_l5",
                    title = "Sertifikat, Referensi & Sama Dengan",
                    subtitle = "Kosakata 证书, 参考, 等于",
                    grammarNote = "Latihan percakapan sehari-hari untuk 证书, 参考, 等于.",
                    newWords = listOf(
                        Word("w154_13", "证书", "zhèngshū", "Sertifikat", "Kosakata", "我拿到了毕业证书。", "Wǒ nádào le bìyè zhèngshū.", "Saya sudah mendapat sertifikat kelulusan."),
                        Word("w154_14", "参考", "cānkǎo", "Merujuk / referensi", "Kosakata", "你的建议很有参考价值。", "Nǐ de jiànyì hěnyǒu cānkǎo jiàzhí.", "Saranmu sangat bernilai untuk dijadikan rujukan."),
                        Word("w154_15", "等于", "děngyú", "Sama dengan", "Kosakata", "你的建议很有参考价值。", "Nǐ de jiànyì hěnyǒu cānkǎo jiàzhí.", "Saranmu sangat bernilai untuk dijadikan rujukan.")
                    ),
                    exercises = bab154Stage5Part1Exercises,
                    exercisesPart1 = bab154Stage5Part1Exercises,
                    exercisesPart2 = bab154Stage5Part2Exercises
                ),
                Lesson(
                    id = "u154_l6",
                    title = "Mengejar, Mengupayakan & Tim",
                    subtitle = "Kosakata 追, 追求, 队伍",
                    grammarNote = "Latihan percakapan sehari-hari untuk 追, 追求, 队伍.",
                    newWords = listOf(
                        Word("w154_16", "追", "zhuī", "Mengejar", "Kosakata", "别跑，我追不上！", "Bié pǎo, wǒ zhuī búshàng!", "Jangan lari, saya tidak terkejar!"),
                        Word("w154_17", "追求", "zhuīqiú", "Mengupayakan / mengejar", "Kosakata", "每个人都有追求幸福的权利。", "Měigèrén dōuyǒu zhuīqiú xìngfú de quánlì.", "Setiap orang berhak mengejar kebahagiaan."),
                        Word("w154_18", "队伍", "duìwu", "Tim / barisan", "Kosakata", "每个人都有追求幸福的权利。", "Měigèrén dōuyǒu zhuīqiú xìngfú de quánlì.", "Setiap orang berhak mengejar kebahagiaan.")
                    ),
                    exercises = bab154Stage6Part1Exercises,
                    exercisesPart1 = bab154Stage6Part1Exercises,
                    exercisesPart2 = bab154Stage6Part2Exercises
                ),
                Lesson(
                    id = "u154_l7",
                    title = "Kebutuhan & Tetikus",
                    subtitle = "Kosakata 需求, 鼠标",
                    grammarNote = "Latihan percakapan sehari-hari untuk 需求, 鼠标.",
                    newWords = listOf(
                        Word("w154_19", "需求", "xūqiú", "Kebutuhan / permintaan", "Kosakata", "市场需求很大。", "Shìchǎng xūqiú hěn dà.", "Permintaan pasar sangat besar."),
                        Word("w154_20", "鼠标", "shǔbiāo", "Tetikus / mouse", "Kosakata", "我们要了解客户真实需求。", "Wǒmen yào liǎojiě kèhù zhēnshí xūqiú.", "Kita harus memahami kebutuhan nyata pelanggan.")
                    ),
                    exercises = bab154Stage7Part1Exercises,
                    exercisesPart1 = bab154Stage7Part1Exercises,
                    exercisesPart2 = bab154Stage7Part2Exercises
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
                PathNode("u155_n1", "Kebijaksanaan, Pengetahuan Umum & Klasik", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u155_l1"),
                PathNode("u155_n2", "Menguasai, Keterampilan & Pelatihan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u155_l2"),
                PathNode("u155_n3", "Mengalami, Pernah & Selalu", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u155_l3"),
                PathNode("u155_n4", "Bertepuk Tangan, Tepuk Tangan & Terbaik", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u155_l4"),
                PathNode("u155_n5", "Diri Sendiri, Mencerminkan & Menggenggam", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u155_l5"),
                PathNode("u155_n6", "Kantor Pusat, Presiden & Total", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u155_l6"),
                PathNode("u155_n7", "Harta Berharga & Kaca", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u155_l7"),
                PathNode("u155_n8", "Kuis Cerita Bab 155", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u155_l1"),
                PathNode("u155_n9", "Review & Checkpoint Bab 155", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u155_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u155_l1",
                    title = "Kebijaksanaan, Pengetahuan Umum & Klasik",
                    subtitle = "Kosakata 智慧, 常识, 经典",
                    grammarNote = "Latihan percakapan sehari-hari untuk 智慧, 常识, 经典.",
                    newWords = listOf(
                        Word("w155_1", "智慧", "zhìhuì", "Kebijaksanaan", "Kosakata", "老人充满了智慧。", "Lǎorén chōngmǎn le zhìhuì.", "Orang tua itu penuh kebijaksanaan."),
                        Word("w155_2", "常识", "chángshí", "Pengetahuan umum", "Kosakata", "这部电影是永远的经典。", "Zhèbù diànyǐng shì yǒngyuǎn de jīngdiǎn.", "Film ini adalah mahakarya klasik sepanjang masa."),
                        Word("w155_3", "经典", "jīngdiǎn", "Klasik / mahakarya", "Kosakata", "这部电影是永远的经典。", "Zhèbù diànyǐng shì yǒngyuǎn de jīngdiǎn.", "Film ini adalah mahakarya klasik sepanjang masa.")
                    ),
                    exercises = bab155Stage1Part1Exercises,
                    exercisesPart1 = bab155Stage1Part1Exercises,
                    exercisesPart2 = bab155Stage1Part2Exercises
                ),
                Lesson(
                    id = "u155_l2",
                    title = "Menguasai, Keterampilan & Pelatihan",
                    subtitle = "Kosakata 掌握, 本领, 培训",
                    grammarNote = "Latihan percakapan sehari-hari untuk 掌握, 本领, 培训.",
                    newWords = listOf(
                        Word("w155_4", "掌握", "zhǎngwò", "Menguasai", "Kosakata", "我掌握了这个方法。", "Wǒ zhǎngwò le zhège fāngfǎ.", "Saya sudah menguasai metode ini."),
                        Word("w155_5", "本领", "běnlǐng", "Keterampilan / kemampuan", "Kosakata", "年轻人要多学一点本领。", "Niánqīngrén yào duō xué yìdiǎn běnlǐng.", "Anak muda harus banyak belajar keterampilan."),
                        Word("w155_6", "培训", "péixùn", "Pelatihan / melatih", "Kosakata", "年轻人要多学一点本领。", "Niánqīngrén yào duō xué yìdiǎn běnlǐng.", "Anak muda harus banyak belajar keterampilan.")
                    ),
                    exercises = bab155Stage2Part1Exercises,
                    exercisesPart1 = bab155Stage2Part1Exercises,
                    exercisesPart2 = bab155Stage2Part2Exercises
                ),
                Lesson(
                    id = "u155_l3",
                    title = "Mengalami, Pernah & Selalu",
                    subtitle = "Kosakata 体验, 曾经, 始终",
                    grammarNote = "Latihan percakapan sehari-hari untuk 体验, 曾经, 始终.",
                    newWords = listOf(
                        Word("w155_7", "体验", "tǐyàn", "Mengalami / pengalaman", "Kosakata", "我曾经去过上海。", "Wǒ céngjīng qùguò Shànghǎi.", "Saya pernah pergi ke Shanghai."),
                        Word("w155_8", "曾经", "céngjīng", "Pernah", "Kosakata", "我想体验一下当地生活。", "Wǒ xiǎng tǐyàn yíxià dāngdì shēnghuó.", "Saya ingin merasakan kehidupan lokal sebentar."),
                        Word("w155_9", "始终", "shǐzhōng", "Dari awal hingga akhir / selalu", "Kosakata", "我想体验一下当地生活。", "Wǒ xiǎng tǐyàn yíxià dāngdì shēnghuó.", "Saya ingin merasakan kehidupan lokal sebentar.")
                    ),
                    exercises = bab155Stage3Part1Exercises,
                    exercisesPart1 = bab155Stage3Part1Exercises,
                    exercisesPart2 = bab155Stage3Part2Exercises
                ),
                Lesson(
                    id = "u155_l4",
                    title = "Bertepuk Tangan, Tepuk Tangan & Terbaik",
                    subtitle = "Kosakata 鼓掌, 掌声, 最佳",
                    grammarNote = "Latihan percakapan sehari-hari untuk 鼓掌, 掌声, 最佳.",
                    newWords = listOf(
                        Word("w155_10", "鼓掌", "gǔzhǎng", "Bertepuk tangan", "Kosakata", "大家热烈鼓掌。", "Dàjiā rèliè gǔzhǎng.", "Semua orang bertepuk tangan meriah."),
                        Word("w155_11", "掌声", "zhǎngshēng", "Tepuk tangan", "Kosakata", "演出结束时响起了掌声。", "Yǎnchū jiéshù shí xiǎngqǐ le zhǎngshēng.", "Saat pertunjukan selesai terdengar tepuk tangan."),
                        Word("w155_12", "最佳", "zuìjiā", "Terbaik / optimal", "Kosakata", "演出结束时响起了掌声。", "Yǎnchū jiéshù shí xiǎngqǐ le zhǎngshēng.", "Saat pertunjukan selesai terdengar tepuk tangan.")
                    ),
                    exercises = bab155Stage4Part1Exercises,
                    exercisesPart1 = bab155Stage4Part1Exercises,
                    exercisesPart2 = bab155Stage4Part2Exercises
                ),
                Lesson(
                    id = "u155_l5",
                    title = "Diri Sendiri, Mencerminkan & Menggenggam",
                    subtitle = "Kosakata 自身, 反映, 握",
                    grammarNote = "Latihan percakapan sehari-hari untuk 自身, 反映, 握.",
                    newWords = listOf(
                        Word("w155_13", "自身", "zìshēn", "Diri sendiri", "Kosakata", "要提高自身能力。", "Yào tígāo zìshēn nénglì.", "Harus meningkatkan kemampuan diri sendiri."),
                        Word("w155_14", "反映", "fǎnyìng", "Mencerminkan / melaporkan", "Kosakata", "这部作品反映了社会现实。", "Zhèbù zuòpǐn fǎnyìng le shèhuì xiànshí.", "Karya ini mencerminkan realitas sosial."),
                        Word("w155_15", "握", "wò", "Menggenggam / memegang", "Kosakata", "这部作品反映了社会现实。", "Zhèbù zuòpǐn fǎnyìng le shèhuì xiànshí.", "Karya ini mencerminkan realitas sosial.")
                    ),
                    exercises = bab155Stage5Part1Exercises,
                    exercisesPart1 = bab155Stage5Part1Exercises,
                    exercisesPart2 = bab155Stage5Part2Exercises
                ),
                Lesson(
                    id = "u155_l6",
                    title = "Kantor Pusat, Presiden & Total",
                    subtitle = "Kosakata 总部, 总统, 总共",
                    grammarNote = "Latihan percakapan sehari-hari untuk 总部, 总统, 总共.",
                    newWords = listOf(
                        Word("w155_16", "总部", "zǒngbù", "Kantor pusat / markas besar", "Kosakata", "公司总部在北京。", "Gōngsī zǒngbù zài Běijīng.", "Kantor pusat perusahaan ada di Beijing."),
                        Word("w155_17", "总统", "zǒngtǒng", "Presiden", "Kosakata", "总统发表了新年电视讲话。", "Zǒngtǒng fābiǎo le xīnnián diànshì jiǎnghuà.", "Presiden menyampaikan pidato televisi Tahun Baru."),
                        Word("w155_18", "总共", "zǒnggòng", "Seluruhnya / total", "Kosakata", "总统发表了新年电视讲话。", "Zǒngtǒng fābiǎo le xīnnián diànshì jiǎnghuà.", "Presiden menyampaikan pidato televisi Tahun Baru.")
                    ),
                    exercises = bab155Stage6Part1Exercises,
                    exercisesPart1 = bab155Stage6Part1Exercises,
                    exercisesPart2 = bab155Stage6Part2Exercises
                ),
                Lesson(
                    id = "u155_l7",
                    title = "Harta Berharga & Kaca",
                    subtitle = "Kosakata 宝, 玻璃",
                    grammarNote = "Latihan percakapan sehari-hari untuk 宝, 玻璃.",
                    newWords = listOf(
                        Word("w155_19", "宝", "bǎo", "Harta berharga / pusaka", "Kosakata", "健康是无价之宝。", "Jiànkāng shì wújià zhī bǎo.", "Kesehatan adalah harta yang tak ternilai."),
                        Word("w155_20", "玻璃", "bōli", "Kaca", "Kosakata", "小心，地上有碎玻璃！", "Xiǎoxīn, dìshàng yǒu suì bōli!", "Hati-hati, di lantai ada pecahan kaca!")
                    ),
                    exercises = bab155Stage7Part1Exercises,
                    exercisesPart1 = bab155Stage7Part1Exercises,
                    exercisesPart2 = bab155Stage7Part2Exercises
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
                PathNode("u156_n1", "Melamar & Rekrutmen", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u156_l1"),
                PathNode("u156_n2", "Berhenti & Pensiun", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u156_l2"),
                PathNode("u156_n3", "Pengangguran & Tantangan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u156_l3"),
                PathNode("u156_n4", "Promosi & Sektor Kerja", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u156_l4"),
                PathNode("u156_n5", "Wawancara & Publikasi", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u156_l5"),
                PathNode("u156_n6", "Mencoba & Penerapan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u156_l6"),
                PathNode("u156_n7", "Perumpamaan & Mendayung", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u156_l7"),
                PathNode("u156_n8", "Kuis Cerita Bab 156", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u156_l1"),
                PathNode("u156_n9", "Review & Checkpoint Bab 156", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u156_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u156_l1",
                    title = "Melamar & Rekrutmen",
                    subtitle = "Kosakata 简历, 聘请, 就业",
                    grammarNote = "Latihan percakapan sehari-hari untuk 简历, 聘请, 就业.",
                    newWords = listOf(
                        Word("w156_1", "简历", "jiǎnlì", "Daftar riwayat hidup / CV", "Kosakata", "我写了简历。", "Wǒ xiěle jiǎnlì.", "Saya sudah menulis CV."),
                        Word("w156_2", "聘请", "pìnqǐng", "Merekrut / mempekerjakan", "Kosakata", "他很快就就业了。", "Tā hěn kuài jiù jiùyè le.", "Dia sangat cepat mendapat pekerjaan."),
                        Word("w156_3", "就业", "jiùyè", "Mendapat pekerjaan", "Kosakata", "他很快就就业了。", "Tā hěn kuài jiù jiùyè le.", "Dia sangat cepat mendapat pekerjaan.")
                    ),
                    exercises = bab156Stage1Part1Exercises,
                    exercisesPart1 = bab156Stage1Part1Exercises,
                    exercisesPart2 = bab156Stage1Part2Exercises
                ),
                Lesson(
                    id = "u156_l2",
                    title = "Berhenti & Pensiun",
                    subtitle = "Kosakata 辞职, 离职, 退休",
                    grammarNote = "Latihan percakapan sehari-hari untuk 辞职, 离职, 退休.",
                    newWords = listOf(
                        Word("w156_4", "辞职", "cízhí", "Mengundurkan diri", "Kosakata", "他决定辞职了。", "Tā juédìng cízhí le.", "Dia memutuskan mengundurkan diri."),
                        Word("w156_5", "离职", "lízhí", "Meninggalkan pekerjaan", "Kosakata", "她上个月已经离职了。", "Tā shànggèyuè yǐjīng lízhí le.", "Dia sudah keluar dari pekerjaannya bulan lalu."),
                        Word("w156_6", "退休", "tuìxiū", "Pensiun", "Kosakata", "她上个月已经离职了。", "Tā shànggèyuè yǐjīng lízhí le.", "Dia sudah keluar dari pekerjaannya bulan lalu.")
                    ),
                    exercises = bab156Stage2Part1Exercises,
                    exercisesPart1 = bab156Stage2Part1Exercises,
                    exercisesPart2 = bab156Stage2Part2Exercises
                ),
                Lesson(
                    id = "u156_l3",
                    title = "Pengangguran & Tantangan",
                    subtitle = "Kosakata 失业, 面临, 足够",
                    grammarNote = "Latihan percakapan sehari-hari untuk 失业, 面临, 足够.",
                    newWords = listOf(
                        Word("w156_7", "失业", "shīyè", "Menganggur / hilang kerja", "Kosakata", "他最近失业了。", "Tā zuìjìn shīyè le.", "Dia baru-baru ini kehilangan pekerjaan."),
                        Word("w156_8", "面临", "miànlín", "Menghadapi", "Kosakata", "我们面临很多新问题。", "Wǒmen miànlín hěn duō xīn wèntí.", "Kita menghadapi banyak masalah baru."),
                        Word("w156_9", "足够", "zúgòu", "Cukup / memadai", "Kosakata", "我们面临很多新问题。", "Wǒmen miànlín hěn duō xīn wèntí.", "Kita menghadapi banyak masalah baru.")
                    ),
                    exercises = bab156Stage3Part1Exercises,
                    exercisesPart1 = bab156Stage3Part1Exercises,
                    exercisesPart2 = bab156Stage3Part2Exercises
                ),
                Lesson(
                    id = "u156_l4",
                    title = "Promosi & Sektor Kerja",
                    subtitle = "Kosakata 上升, 提升, 行业",
                    grammarNote = "Latihan percakapan sehari-hari untuk 上升, 提升, 行业.",
                    newWords = listOf(
                        Word("w156_10", "上升", "shàngshēng", "Naik / meningkat", "Kosakata", "气温正在上升。", "Qìwēn zhèngzài shàngshēng.", "Suhu udara sedang naik."),
                        Word("w156_11", "提升", "tíshēng", "Meningkatkan / promosi", "Kosakata", "我想提升自己的水平。", "Wǒ xiǎng tíshēng zìjǐ de shuǐpíng.", "Saya ingin meningkatkan kemampuan diri sendiri."),
                        Word("w156_12", "行业", "hángyè", "Industri / sektor", "Kosakata", "我想提升自己的水平。", "Wǒ xiǎng tíshēng zìjǐ de shuǐpíng.", "Saya ingin meningkatkan kemampuan diri sendiri.")
                    ),
                    exercises = bab156Stage4Part1Exercises,
                    exercisesPart1 = bab156Stage4Part1Exercises,
                    exercisesPart2 = bab156Stage4Part2Exercises
                ),
                Lesson(
                    id = "u156_l5",
                    title = "Wawancara & Publikasi",
                    subtitle = "Kosakata 采访, 宣传, 请求",
                    grammarNote = "Latihan percakapan sehari-hari untuk 采访, 宣传, 请求.",
                    newWords = listOf(
                        Word("w156_13", "采访", "cǎifǎng", "Mewawancarai", "Kosakata", "记者采访了他。", "Jìzhě cǎifǎng le tā.", "Wartawan mewawancarainya."),
                        Word("w156_14", "宣传", "xuānchuán", "Mempromosikan / publikasi", "Kosakata", "公司正在宣传新活动。", "Gōngsī zhèngzài xuānchuán xīn huódòng.", "Perusahaan sedang mempromosikan acara baru."),
                        Word("w156_15", "请求", "qǐngqiú", "Meminta / permohonan", "Kosakata", "公司正在宣传新活动。", "Gōngsī zhèngzài xuānchuán xīn huódòng.", "Perusahaan sedang mempromosikan acara baru.")
                    ),
                    exercises = bab156Stage5Part1Exercises,
                    exercisesPart1 = bab156Stage5Part1Exercises,
                    exercisesPart2 = bab156Stage5Part2Exercises
                ),
                Lesson(
                    id = "u156_l6",
                    title = "Mencoba & Penerapan",
                    subtitle = "Kosakata 尝试, 应用, 面向",
                    grammarNote = "Latihan percakapan sehari-hari untuk 尝试, 应用, 面向.",
                    newWords = listOf(
                        Word("w156_16", "尝试", "chángshì", "Mencoba", "Kosakata", "我想尝试一下。", "Wǒ xiǎng chángshì yíxià.", "Saya ingin mencoba sebentar."),
                        Word("w156_17", "应用", "yìngyòng", "Menerapkan / aplikasi", "Kosakata", "这个课程面向所有学生。", "Zhège kèchéng miànxiàng suǒyǒu xuéshēng.", "Kursus ini ditujukan untuk semua siswa."),
                        Word("w156_18", "面向", "miànxiàng", "Berorientasi pada / menghadap", "Kosakata", "这个课程面向所有学生。", "Zhège kèchéng miànxiàng suǒyǒu xuéshēng.", "Kursus ini ditujukan untuk semua siswa.")
                    ),
                    exercises = bab156Stage6Part1Exercises,
                    exercisesPart1 = bab156Stage6Part1Exercises,
                    exercisesPart2 = bab156Stage6Part2Exercises
                ),
                Lesson(
                    id = "u156_l7",
                    title = "Perumpamaan & Mendayung",
                    subtitle = "Kosakata 如, 划",
                    grammarNote = "Latihan percakapan sehari-hari untuk 如, 划.",
                    newWords = listOf(
                        Word("w156_19", "如", "rú", "Seperti / jika", "Kosakata", "我们一起划船。", "Wǒmen yìqǐ huá chuán.", "Kami mendayung perahu bersama."),
                        Word("w156_20", "划", "huá", "Mendayung", "Kosakata", "如有问题请问我。", "Rú yǒu wèntí qǐng wèn wǒ.", "Jika ada pertanyaan silakan tanya saya.")
                    ),
                    exercises = bab156Stage7Part1Exercises,
                    exercisesPart1 = bab156Stage7Part1Exercises,
                    exercisesPart2 = bab156Stage7Part2Exercises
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
                PathNode("u157_n1", "Laporan & Berita", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u157_l1"),
                PathNode("u157_n2", "Rapat & Foto Bersama", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u157_l2"),
                PathNode("u157_n3", "Kerja Sama Tim", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u157_l3"),
                PathNode("u157_n4", "Menggabungkan & Menyatu", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u157_l4"),
                PathNode("u157_n5", "Magang & Praktik Kerja", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u157_l5"),
                PathNode("u157_n6", "Cara Pandang & Analisis", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u157_l6"),
                PathNode("u157_n7", "Keputusan & Instansi", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u157_l7"),
                PathNode("u157_n8", "Kuis Cerita Bab 157", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u157_l1"),
                PathNode("u157_n9", "Review & Checkpoint Bab 157", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u157_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u157_l1",
                    title = "Laporan & Berita",
                    subtitle = "Kosakata 报到, 报道, 报告",
                    grammarNote = "Latihan percakapan sehari-hari untuk 报到, 报道, 报告.",
                    newWords = listOf(
                        Word("w157_1", "报到", "bàodào", "Melapor tugas / check-in", "Kosakata", "明天去公司报到。", "Míngtiān qù gōngsī bàodào.", "Besok pergi melapor ke perusahaan."),
                        Word("w157_2", "报道", "bàodào", "Melaporkan berita / berita", "Kosakata", "电视报道了这件事。", "Diànshì bàodào le zhè jiàn shì.", "Televisi melaporkan kejadian ini."),
                        Word("w157_3", "报告", "bàogào", "Laporan / melaporkan", "Kosakata", "电视报道了这件事。", "Diànshì bàodào le zhè jiàn shì.", "Televisi melaporkan kejadian ini.")
                    ),
                    exercises = bab157Stage1Part1Exercises,
                    exercisesPart1 = bab157Stage1Part1Exercises,
                    exercisesPart2 = bab157Stage1Part2Exercises
                ),
                Lesson(
                    id = "u157_l2",
                    title = "Rapat & Foto Bersama",
                    subtitle = "Kosakata 大会, 集合, 合影",
                    grammarNote = "Latihan percakapan sehari-hari untuk 大会, 集合, 合影.",
                    newWords = listOf(
                        Word("w157_4", "大会", "dàhuì", "Konferensi / rapat umum", "Kosakata", "大家早上八点集合。", "Dàjiā zǎoshang bādiǎn jíhé.", "Semuanya berkumpul pukul delapan pagi."),
                        Word("w157_5", "集合", "jíhé", "Berkumpul", "Kosakata", "明天上午有一个重要大会。", "Míngtiān shàngwǔ yǒu yígè zhòngyào dàhuì.", "Besok pagi ada rapat umum yang penting."),
                        Word("w157_6", "合影", "héyǐng", "Foto bersama", "Kosakata", "明天上午有一个重要大会。", "Míngtiān shàngwǔ yǒu yígè zhòngyào dàhuì.", "Besok pagi ada rapat umum yang penting.")
                    ),
                    exercises = bab157Stage2Part1Exercises,
                    exercisesPart1 = bab157Stage2Part1Exercises,
                    exercisesPart2 = bab157Stage2Part2Exercises
                ),
                Lesson(
                    id = "u157_l3",
                    title = "Kerja Sama Tim",
                    subtitle = "Kosakata 团队, 合作, 配合",
                    grammarNote = "Latihan percakapan sehari-hari untuk 团队, 合作, 配合.",
                    newWords = listOf(
                        Word("w157_7", "团队", "tuánduì", "Tim", "Kosakata", "我们团队很优秀。", "Wǒmen tuánduì hěn yōuxiù.", "Tim kami sangat unggul."),
                        Word("w157_8", "合作", "hézuò", "Bekerja sama", "Kosakata", "谢谢大家的支持和配合。", "Xièxie dàjiā de zhīchí hé pèihé.", "Terima kasih atas dukungan dan koordinasi semuanya."),
                        Word("w157_9", "配合", "pèihé", "Berkoordinasi", "Kosakata", "谢谢大家的支持和配合。", "Xièxie dàjiā de zhīchí hé pèihé.", "Terima kasih atas dukungan dan koordinasi semuanya.")
                    ),
                    exercises = bab157Stage3Part1Exercises,
                    exercisesPart1 = bab157Stage3Part1Exercises,
                    exercisesPart2 = bab157Stage3Part2Exercises
                ),
                Lesson(
                    id = "u157_l4",
                    title = "Menggabungkan & Menyatu",
                    subtitle = "Kosakata 合, 结合, 组合",
                    grammarNote = "Latihan percakapan sehari-hari untuk 合, 结合, 组合.",
                    newWords = listOf(
                        Word("w157_10", "合", "hé", "Menutup / menyatu", "Kosakata", "请把书合上。", "Qǐng bǎ shū hé shàng.", "Tolong tutup bukunya."),
                        Word("w157_11", "结合", "jiéhé", "Menggabungkan", "Kosakata", "我们要把学习和工作结合。", "Wǒmen yàobǎ xuéxí hé gōngzuò jiéhé.", "Kita harus menggabungkan belajar dan bekerja."),
                        Word("w157_12", "组合", "zǔhé", "Kombinasi / menggabungkan", "Kosakata", "我们要把学习和工作结合。", "Wǒmen yàobǎ xuéxí hé gōngzuò jiéhé.", "Kita harus menggabungkan belajar dan bekerja.")
                    ),
                    exercises = bab157Stage4Part1Exercises,
                    exercisesPart1 = bab157Stage4Part1Exercises,
                    exercisesPart2 = bab157Stage4Part2Exercises
                ),
                Lesson(
                    id = "u157_l5",
                    title = "Magang & Praktik Kerja",
                    subtitle = "Kosakata 实习, 实践, 操作",
                    grammarNote = "Latihan percakapan sehari-hari untuk 实习, 实践, 操作.",
                    newWords = listOf(
                        Word("w157_13", "实习", "shíxí", "Magang", "Kosakata", "我在医院实习。", "Wǒ zài yīyuàn shíxí.", "Saya magang di rumah sakit."),
                        Word("w157_14", "实践", "shíjiàn", "Mempraktikkan / praktik", "Kosakata", "学习需要多参加社会实践。", "Xuéxí xūyào duō cānjiā shèhuì shíjiàn.", "Belajar perlu banyak mengikuti praktik sosial."),
                        Word("w157_15", "操作", "cāozuò", "Mengoperasikan", "Kosakata", "学习需要多参加社会实践。", "Xuéxí xūyào duō cānjiā shèhuì shíjiàn.", "Belajar perlu banyak mengikuti praktik sosial.")
                    ),
                    exercises = bab157Stage5Part1Exercises,
                    exercisesPart1 = bab157Stage5Part1Exercises,
                    exercisesPart2 = bab157Stage5Part2Exercises
                ),
                Lesson(
                    id = "u157_l6",
                    title = "Cara Pandang & Analisis",
                    subtitle = "Kosakata 当作, 看作, 综合",
                    grammarNote = "Latihan percakapan sehari-hari untuk 当作, 看作, 综合.",
                    newWords = listOf(
                        Word("w157_16", "当作", "dàngzuò", "Menganggap sebagai", "Kosakata", "请把这里当作家。", "Qǐng bǎ zhèlǐ dàngzuò jiā.", "Anggaplah tempat ini seperti rumah."),
                        Word("w157_17", "看作", "kànzuò", "Memandang sebagai", "Kosakata", "我把他看作好朋友。", "Wǒ bǎ tā kànzuò hǎo péngyou.", "Saya memandang dia sebagai teman baik."),
                        Word("w157_18", "综合", "zōnghé", "Menyintesis / menyeluruh", "Kosakata", "我把他看作好朋友。", "Wǒ bǎ tā kànzuò hǎo péngyou.", "Saya memandang dia sebagai teman baik.")
                    ),
                    exercises = bab157Stage6Part1Exercises,
                    exercisesPart1 = bab157Stage6Part1Exercises,
                    exercisesPart2 = bab157Stage6Part2Exercises
                ),
                Lesson(
                    id = "u157_l7",
                    title = "Keputusan & Instansi",
                    subtitle = "Kosakata 作出, 所",
                    grammarNote = "Latihan percakapan sehari-hari untuk 作出, 所.",
                    newWords = listOf(
                        Word("w157_19", "作出", "zuòchū", "Membuat keputusan", "Kosakata", "他作出了决定。", "Tā zuòchū le juédìng.", "Dia sudah membuat keputusan."),
                        Word("w157_20", "所", "suǒ", "Satuan lembaga / kantor", "Kosakata", "我们必须很快作出决定。", "Wǒmen bìxū hěn kuài zuòchū juédìng.", "Kita harus segera membuat keputusan.")
                    ),
                    exercises = bab157Stage7Part1Exercises,
                    exercisesPart1 = bab157Stage7Part1Exercises,
                    exercisesPart2 = bab157Stage7Part2Exercises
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
                PathNode("u158_n1", "Pimpinan & Karyawan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u158_l1"),
                PathNode("u158_n2", "Memimpin & Membimbing", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u158_l2"),
                PathNode("u158_n3", "Mengorganisasi & Menyusun", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u158_l3"),
                PathNode("u158_n4", "Perintah, Bakat & Kecukupan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u158_l4"),
                PathNode("u158_n5", "Berbagi, Rahasia & Dasi", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u158_l5"),
                PathNode("u158_n6", "Properti & Pemasangan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u158_l6"),
                PathNode("u158_n7", "Perpisahan", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u158_l7"),
                PathNode("u158_n8", "Kuis Cerita Bab 158", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u158_l1"),
                PathNode("u158_n9", "Review & Checkpoint Bab 158", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u158_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u158_l1",
                    title = "Pimpinan & Karyawan",
                    subtitle = "Kosakata 老板, 主任, 员工",
                    grammarNote = "Latihan percakapan sehari-hari untuk 老板, 主任, 员工.",
                    newWords = listOf(
                        Word("w158_1", "老板", "lǎobǎn", "Bos / pemilik usaha", "Kosakata", "老板今天很忙。", "Lǎobǎn jīntiān hěn máng.", "Bos hari ini sangat sibuk."),
                        Word("w158_2", "主任", "zhǔrèn", "Kepala bagian / direktur", "Kosakata", "王主任正在办公室里工作。", "Wáng zhǔrèn zhèngzài bàngōngshì lǐ gōngzuò.", "Kepala Bagian Wang sedang bekerja di kantor."),
                        Word("w158_3", "员工", "yuángōng", "Karyawan / staf", "Kosakata", "王主任正在办公室里工作。", "Wáng zhǔrèn zhèngzài bàngōngshì lǐ gōngzuò.", "Kepala Bagian Wang sedang bekerja di kantor.")
                    ),
                    exercises = bab158Stage1Part1Exercises,
                    exercisesPart1 = bab158Stage1Part1Exercises,
                    exercisesPart2 = bab158Stage1Part2Exercises
                ),
                Lesson(
                    id = "u158_l2",
                    title = "Memimpin & Membimbing",
                    subtitle = "Kosakata 领导, 指导, 导演",
                    grammarNote = "Latihan percakapan sehari-hari untuk 领导, 指导, 导演.",
                    newWords = listOf(
                        Word("w158_4", "领导", "lǐngdǎo", "Memimpin / pemimpin", "Kosakata", "老师指导我们学习。", "Lǎoshī zhǐdǎo wǒmen xuéxí.", "Guru membimbing kami belajar."),
                        Word("w158_5", "指导", "zhǐdǎo", "Membimbing / mengarahkan", "Kosakata", "我们的领导对大家很好。", "Wǒmende lǐngdǎo duì dàjiā hěn hǎo.", "Pemimpin kami sangat baik kepada semua orang."),
                        Word("w158_6", "导演", "dǎoyǎn", "Sutradara / mengarahkan", "Kosakata", "我们的领导对大家很好。", "Wǒmende lǐngdǎo duì dàjiā hěn hǎo.", "Pemimpin kami sangat baik kepada semua orang.")
                    ),
                    exercises = bab158Stage2Part1Exercises,
                    exercisesPart1 = bab158Stage2Part1Exercises,
                    exercisesPart2 = bab158Stage2Part2Exercises
                ),
                Lesson(
                    id = "u158_l3",
                    title = "Mengorganisasi & Menyusun",
                    subtitle = "Kosakata 组织, 分类, 排列",
                    grammarNote = "Latihan percakapan sehari-hari untuk 组织, 分类, 排列.",
                    newWords = listOf(
                        Word("w158_7", "组织", "zǔzhī", "Mengorganisasi / organisasi", "Kosakata", "学校组织了活动。", "Xuéxiào zǔzhī le huódòng.", "Sekolah mengorganisasi sebuah acara."),
                        Word("w158_8", "分类", "fēnlèi", "Mengelompokkan", "Kosakata", "桌子上的书排列很整齐。", "Zhuōzi shàngde shū páiliè hěn zhěngqí.", "Buku-buku di atas meja tersusun sangat rapi."),
                        Word("w158_9", "排列", "páiliè", "Menyusun / mengatur", "Kosakata", "桌子上的书排列很整齐。", "Zhuōzi shàngde shū páiliè hěn zhěngqí.", "Buku-buku di atas meja tersusun sangat rapi.")
                    ),
                    exercises = bab158Stage3Part1Exercises,
                    exercisesPart1 = bab158Stage3Part1Exercises,
                    exercisesPart2 = bab158Stage3Part2Exercises
                ),
                Lesson(
                    id = "u158_l4",
                    title = "Perintah, Bakat & Kecukupan",
                    subtitle = "Kosakata 令, 才, 充分",
                    grammarNote = "Latihan percakapan sehari-hari untuk 令, 才, 充分.",
                    newWords = listOf(
                        Word("w158_10", "令", "lìng", "Memerintah / membuat", "Kosakata", "这件事令我高兴。", "Zhè jiànshì lìng wǒ gāoxìng.", "Hal ini membuat saya senang."),
                        Word("w158_11", "才", "cái", "Bakat / talenta", "Kosakata", "他是一个很有才的人。", "Tāshì yígè hěn yǒu cáide rén.", "Dia adalah orang yang sangat berbakat."),
                        Word("w158_12", "充分", "chōngfèn", "Memadai / penuh", "Kosakata", "他是一个很有才的人。", "Tāshì yígè hěn yǒu cáide rén.", "Dia adalah orang yang sangat berbakat.")
                    ),
                    exercises = bab158Stage4Part1Exercises,
                    exercisesPart1 = bab158Stage4Part1Exercises,
                    exercisesPart2 = bab158Stage4Part2Exercises
                ),
                Lesson(
                    id = "u158_l5",
                    title = "Berbagi, Rahasia & Dasi",
                    subtitle = "Kosakata 分享, 秘密, 领带",
                    grammarNote = "Latihan percakapan sehari-hari untuk 分享, 秘密, 领带.",
                    newWords = listOf(
                        Word("w158_13", "分享", "fēnxiǎng", "Berbagi", "Kosakata", "我喜欢分享快乐。", "Wǒ xǐhuan fēnxiǎng kuàilè.", "Saya suka berbagi kebahagiaan."),
                        Word("w158_14", "秘密", "mìmì", "Rahasia", "Kosakata", "爸爸今天戴了新领带。", "Bàba jīntiān dài le xīn lǐngdài.", "Ayah hari ini memakai dasi baru."),
                        Word("w158_15", "领带", "lǐngdài", "Dasi", "Kosakata", "爸爸今天戴了新领带。", "Bàba jīntiān dài le xīn lǐngdài.", "Ayah hari ini memakai dasi baru.")
                    ),
                    exercises = bab158Stage5Part1Exercises,
                    exercisesPart1 = bab158Stage5Part1Exercises,
                    exercisesPart2 = bab158Stage5Part2Exercises
                ),
                Lesson(
                    id = "u158_l6",
                    title = "Properti & Pemasangan",
                    subtitle = "Kosakata 物业, 安装, 水分",
                    grammarNote = "Latihan percakapan sehari-hari untuk 物业, 安装, 水分.",
                    newWords = listOf(
                        Word("w158_16", "物业", "wùyè", "Manajemen properti", "Kosakata", "我们正在安装空调。", "Wǒmen zhèngzài ānzhuāng kōngtiáo.", "Kami sedang memasang AC."),
                        Word("w158_17", "安装", "ānzhuāng", "Memasang / instalasi", "Kosakata", "有问题可以找小区物业。", "Yǒu wèntí kěyǐ zhǎo xiǎoqū wùyè.", "Kalau ada masalah bisa menghubungi manajemen properti kompleks."),
                        Word("w158_18", "水分", "shuǐfèn", "Kadar air / kelembapan", "Kosakata", "有问题可以找小区物业。", "Yǒu wèntí kěyǐ zhǎo xiǎoqū wùyè.", "Kalau ada masalah bisa menghubungi manajemen properti kompleks.")
                    ),
                    exercises = bab158Stage6Part1Exercises,
                    exercisesPart1 = bab158Stage6Part1Exercises,
                    exercisesPart2 = bab158Stage6Part2Exercises
                ),
                Lesson(
                    id = "u158_l7",
                    title = "Perpisahan",
                    subtitle = "Kosakata 别, 分手",
                    grammarNote = "Latihan percakapan sehari-hari untuk 别, 分手.",
                    newWords = listOf(
                        Word("w158_19", "别", "bié", "Berpisah", "Kosakata", "他们昨天分手了。", "Tāmen zuótiān fēnshǒu le.", "Mereka putus kemarin."),
                        Word("w158_20", "分手", "fēnshǒu", "Berpisah / putus", "Kosakata", "他们分手后还是好朋友。", "Tāmen fēnshǒu hòu háishì hǎo péngyou.", "Setelah putus mereka masih berteman baik.")
                    ),
                    exercises = bab158Stage7Part1Exercises,
                    exercisesPart1 = bab158Stage7Part1Exercises,
                    exercisesPart2 = bab158Stage7Part2Exercises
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
                PathNode("u159_n1", "Perusahaan & Industri", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u159_l1"),
                PathNode("u159_n2", "Produksi & Hasil", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u159_l2"),
                PathNode("u159_n3", "Pembuatan & Manufaktur", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u159_l3"),
                PathNode("u159_n4", "Produk & Kualitas", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u159_l4"),
                PathNode("u159_n5", "Aturan & Pengendalian", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u159_l5"),
                PathNode("u159_n6", "Batasan, Peralatan & Masa Depan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u159_l6"),
                PathNode("u159_n7", "Sebutan & Kolam", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u159_l7"),
                PathNode("u159_n8", "Kuis Cerita Bab 159", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u159_l1"),
                PathNode("u159_n9", "Review & Checkpoint Bab 159", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u159_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u159_l1",
                    title = "Perusahaan & Industri",
                    subtitle = "Kosakata 企业, 产业, 工业",
                    grammarNote = "Latihan percakapan sehari-hari untuk 企业, 产业, 工业.",
                    newWords = listOf(
                        Word("w159_1", "企业", "qǐyè", "Perusahaan / korporasi", "Kosakata", "这是大企业。", "Zhè shì dà qǐyè.", "Ini adalah perusahaan besar."),
                        Word("w159_2", "产业", "chǎnyè", "Industri / sektor usaha", "Kosakata", "这个城市的工业很发达。", "Zhège chéngshì de gōngyè hěn fādá.", "Industri manufaktur kota ini sangat maju."),
                        Word("w159_3", "工业", "gōngyè", "Industri manufaktur", "Kosakata", "这个城市的工业很发达。", "Zhège chéngshì de gōngyè hěn fādá.", "Industri manufaktur kota ini sangat maju.")
                    ),
                    exercises = bab159Stage1Part1Exercises,
                    exercisesPart1 = bab159Stage1Part1Exercises,
                    exercisesPart2 = bab159Stage1Part2Exercises
                ),
                Lesson(
                    id = "u159_l2",
                    title = "Produksi & Hasil",
                    subtitle = "Kosakata 产, 生产, 产量",
                    grammarNote = "Latihan percakapan sehari-hari untuk 产, 生产, 产量.",
                    newWords = listOf(
                        Word("w159_4", "产", "chǎn", "Menghasilkan", "Kosakata", "这里产好茶。", "Zhèlǐ chǎn hǎo chá.", "Di sini menghasilkan teh yang enak."),
                        Word("w159_5", "生产", "shēngchǎn", "Memproduksi", "Kosakata", "今年苹果的产量很高。", "Jīnnián píngguǒ de chǎnliàng hěn gāo.", "Hasil produksi apel tahun ini sangat tinggi."),
                        Word("w159_6", "产量", "chǎnliàng", "Hasil produksi / output", "Kosakata", "今年苹果的产量很高。", "Jīnnián píngguǒ de chǎnliàng hěn gāo.", "Hasil produksi apel tahun ini sangat tinggi.")
                    ),
                    exercises = bab159Stage2Part1Exercises,
                    exercisesPart1 = bab159Stage2Part1Exercises,
                    exercisesPart2 = bab159Stage2Part2Exercises
                ),
                Lesson(
                    id = "u159_l3",
                    title = "Pembuatan & Manufaktur",
                    subtitle = "Kosakata 造, 制造, 制作",
                    grammarNote = "Latihan percakapan sehari-hari untuk 造, 制造, 制作.",
                    newWords = listOf(
                        Word("w159_7", "造", "zào", "Membuat / membangun", "Kosakata", "他们在造桥。", "Tāmen zài zào qiáo.", "Mereka sedang membangun jembatan."),
                        Word("w159_8", "制造", "zhìzào", "Memproduksi / manufaktur", "Kosakata", "这台电脑是中国制造。", "Zhè tái diànnǎo shì Zhōngguó zhìzào.", "Komputer ini buatan Tiongkok."),
                        Word("w159_9", "制作", "zhìzuò", "Membuat / memproduksi", "Kosakata", "这台电脑是中国制造。", "Zhè tái diànnǎo shì Zhōngguó zhìzào.", "Komputer ini buatan Tiongkok.")
                    ),
                    exercises = bab159Stage3Part1Exercises,
                    exercisesPart1 = bab159Stage3Part1Exercises,
                    exercisesPart2 = bab159Stage3Part2Exercises
                ),
                Lesson(
                    id = "u159_l4",
                    title = "Produk & Kualitas",
                    subtitle = "Kosakata 产品, 品质, 优质",
                    grammarNote = "Latihan percakapan sehari-hari untuk 产品, 品质, 优质.",
                    newWords = listOf(
                        Word("w159_10", "产品", "chǎnpǐn", "Produk", "Kosakata", "这个产品很好。", "Zhège chǎnpǐn hěn hǎo.", "Produk ini sangat bagus."),
                        Word("w159_11", "品质", "pǐnzhì", "Kualitas / mutu", "Kosakata", "这家店的产品品质很好。", "Zhèjiā diànde chǎnpǐn pǐnzhì hěn hǎo.", "Kualitas produk toko ini sangat bagus."),
                        Word("w159_12", "优质", "yōuzhì", "Bermutu tinggi", "Kosakata", "这家店的产品品质很好。", "Zhèjiā diànde chǎnpǐn pǐnzhì hěn hǎo.", "Kualitas produk toko ini sangat bagus.")
                    ),
                    exercises = bab159Stage4Part1Exercises,
                    exercisesPart1 = bab159Stage4Part1Exercises,
                    exercisesPart2 = bab159Stage4Part2Exercises
                ),
                Lesson(
                    id = "u159_l5",
                    title = "Aturan & Pengendalian",
                    subtitle = "Kosakata 制度, 制订, 控制",
                    grammarNote = "Latihan percakapan sehari-hari untuk 制度, 制订, 控制.",
                    newWords = listOf(
                        Word("w159_13", "制度", "zhìdù", "Sistem / aturan", "Kosakata", "我们制订了计划。", "Wǒmen zhìdìng le jìhuà.", "Kami sudah menyusun rencana."),
                        Word("w159_14", "制订", "zhìdìng", "Merumuskan / menyusun", "Kosakata", "每个公司都有自己的制度。", "Měigè gōngsī dōu yǒu zìjǐde zhìdù.", "Setiap perusahaan punya aturannya sendiri."),
                        Word("w159_15", "控制", "kòngzhì", "Mengendalikan / kontrol", "Kosakata", "每个公司都有自己的制度。", "Měigè gōngsī dōu yǒu zìjǐde zhìdù.", "Setiap perusahaan punya aturannya sendiri.")
                    ),
                    exercises = bab159Stage5Part1Exercises,
                    exercisesPart1 = bab159Stage5Part1Exercises,
                    exercisesPart2 = bab159Stage5Part2Exercises
                ),
                Lesson(
                    id = "u159_l6",
                    title = "Batasan, Peralatan & Masa Depan",
                    subtitle = "Kosakata 限制, 设备, 未来",
                    grammarNote = "Latihan percakapan sehari-hari untuk 限制, 设备, 未来.",
                    newWords = listOf(
                        Word("w159_16", "限制", "xiànzhì", "Membatasi / batasan", "Kosakata", "这里没有年龄限制。", "Zhèlǐ méiyǒu niánlíng xiànzhì.", "Di sini tidak ada batasan usia."),
                        Word("w159_17", "设备", "shèbèi", "Peralatan / perangkat", "Kosakata", "学校买了很多新设备。", "Xuéxiào mǎile hěn duō xīn shèbèi.", "Sekolah membeli banyak peralatan baru."),
                        Word("w159_18", "未来", "wèilái", "Masa depan", "Kosakata", "学校买了很多新设备。", "Xuéxiào mǎile hěn duō xīn shèbèi.", "Sekolah membeli banyak peralatan baru.")
                    ),
                    exercises = bab159Stage6Part1Exercises,
                    exercisesPart1 = bab159Stage6Part1Exercises,
                    exercisesPart2 = bab159Stage6Part2Exercises
                ),
                Lesson(
                    id = "u159_l7",
                    title = "Sebutan & Kolam",
                    subtitle = "Kosakata 称为, 池",
                    grammarNote = "Latihan percakapan sehari-hari untuk 称为, 池.",
                    newWords = listOf(
                        Word("w159_19", "称为", "chēngwéi", "Disebut sebagai", "Kosakata", "那里有一个水池。", "Nàlǐ yǒu yígè shuǐchí.", "Di sana ada sebuah kolam air."),
                        Word("w159_20", "池", "chí", "Kolam", "Kosakata", "公园的池里有很多鱼。", "Gōngyuánde chílǐ yǒu hěn duō yú.", "Di dalam kolam taman ada banyak ikan.")
                    ),
                    exercises = bab159Stage7Part1Exercises,
                    exercisesPart1 = bab159Stage7Part1Exercises,
                    exercisesPart2 = bab159Stage7Part2Exercises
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
                PathNode("u160_n1", "Bisnis & Pelaku Usaha", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u160_l1"),
                PathNode("u160_n2", "Penjualan & Volume", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u160_l2"),
                PathNode("u160_n3", "Promosi & Rekomendasi", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u160_l3"),
                PathNode("u160_n4", "Merek & E-Dagang", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u160_l4"),
                PathNode("u160_n5", "Pelanggan & Pasar Malam", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u160_l5"),
                PathNode("u160_n6", "Impor & Kemajuan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u160_l6"),
                PathNode("u160_n7", "Mendorong & Mempererat", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u160_l7"),
                PathNode("u160_n8", "Kuis Cerita Bab 160", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u160_l1"),
                PathNode("u160_n9", "Review & Checkpoint Bab 160", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u160_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u160_l1",
                    title = "Bisnis & Pelaku Usaha",
                    subtitle = "Kosakata 商业, 商家, 营业",
                    grammarNote = "Latihan percakapan sehari-hari untuk 商业, 商家, 营业.",
                    newWords = listOf(
                        Word("w160_1", "商业", "shāngyè", "Perdagangan / bisnis", "Kosakata", "商店九点开始营业。", "Shāngdiàn jiǔdiǎn kāishǐ yíngyè.", "Toko mulai buka pukul sembilan."),
                        Word("w160_2", "商家", "shāngjiā", "Pedagang / pelaku usaha", "Kosakata", "很多商家都在做活动。", "Hěnduō shāngjiā dōu zài zuò huódòng.", "Banyak pedagang sedang mengadakan promo."),
                        Word("w160_3", "营业", "yíngyè", "Beroperasi / buka usaha", "Kosakata", "很多商家都在做活动。", "Hěnduō shāngjiā dōu zài zuò huódòng.", "Banyak pedagang sedang mengadakan promo.")
                    ),
                    exercises = bab160Stage1Part1Exercises,
                    exercisesPart1 = bab160Stage1Part1Exercises,
                    exercisesPart2 = bab160Stage1Part2Exercises
                ),
                Lesson(
                    id = "u160_l2",
                    title = "Penjualan & Volume",
                    subtitle = "Kosakata 出售, 销售, 销量",
                    grammarNote = "Latihan percakapan sehari-hari untuk 出售, 销售, 销量.",
                    newWords = listOf(
                        Word("w160_4", "出售", "chūshòu", "Menjual", "Kosakata", "这里出售火车票。", "Zhèlǐ chūshòu huǒchēpiào.", "Di sini menjual tiket kereta api."),
                        Word("w160_5", "销售", "xiāoshòu", "Pemasaran / menjual", "Kosakata", "哥哥在公司做销售工作。", "Gēge zài gōngsī zuò xiāoshòu gōngzuò.", "Kakak laki-laki bekerja di bagian penjualan di perusahaan."),
                        Word("w160_6", "销量", "xiāoliàng", "Volume penjualan", "Kosakata", "哥哥在公司做销售工作。", "Gēge zài gōngsī zuò xiāoshòu gōngzuò.", "Kakak laki-laki bekerja di bagian penjualan di perusahaan.")
                    ),
                    exercises = bab160Stage2Part1Exercises,
                    exercisesPart1 = bab160Stage2Part1Exercises,
                    exercisesPart2 = bab160Stage2Part2Exercises
                ),
                Lesson(
                    id = "u160_l3",
                    title = "Promosi & Rekomendasi",
                    subtitle = "Kosakata 促销, 推广, 推荐",
                    grammarNote = "Latihan percakapan sehari-hari untuk 促销, 推广, 推荐.",
                    newWords = listOf(
                        Word("w160_7", "促销", "cùxiāo", "Promosi penjualan", "Kosakata", "超市今天在促销。", "Chāoshì jīntiān zài cùxiāo.", "Supermarket hari ini sedang promo."),
                        Word("w160_8", "推广", "tuīguǎng", "Memopulerkan / promosi", "Kosakata", "请帮我推荐一个好地方。", "Qǐng bāng wǒtuījiàn yígè hǎo dìfang.", "Tolong rekomendasikan tempat yang bagus untuk saya."),
                        Word("w160_9", "推荐", "tuījiàn", "Merekomendasikan", "Kosakata", "请帮我推荐一个好地方。", "Qǐng bāng wǒtuījiàn yígè hǎo dìfang.", "Tolong rekomendasikan tempat yang bagus untuk saya.")
                    ),
                    exercises = bab160Stage3Part1Exercises,
                    exercisesPart1 = bab160Stage3Part1Exercises,
                    exercisesPart2 = bab160Stage3Part2Exercises
                ),
                Lesson(
                    id = "u160_l4",
                    title = "Merek & E-Dagang",
                    subtitle = "Kosakata 品牌, 名牌, 电商",
                    grammarNote = "Latihan percakapan sehari-hari untuk 品牌, 名牌, 电商.",
                    newWords = listOf(
                        Word("w160_10", "品牌", "pǐnpái", "Merek", "Kosakata", "我喜欢这个品牌。", "Wǒ xǐhuan zhège pǐnpái.", "Saya suka merek ini."),
                        Word("w160_11", "名牌", "míngpái", "Merek terkenal", "Kosakata", "他买了一件名牌衣服。", "Tā mǎi le yíjiàn míngpái yīfu.", "Dia membeli sehelai baju merek terkenal."),
                        Word("w160_12", "电商", "diànshāng", "E-dagang / niaga daring", "Kosakata", "他买了一件名牌衣服。", "Tā mǎi le yíjiàn míngpái yīfu.", "Dia membeli sehelai baju merek terkenal.")
                    ),
                    exercises = bab160Stage4Part1Exercises,
                    exercisesPart1 = bab160Stage4Part1Exercises,
                    exercisesPart2 = bab160Stage4Part2Exercises
                ),
                Lesson(
                    id = "u160_l5",
                    title = "Pelanggan & Pasar Malam",
                    subtitle = "Kosakata 客户, 客服, 夜市",
                    grammarNote = "Latihan percakapan sehari-hari untuk 客户, 客服, 夜市.",
                    newWords = listOf(
                        Word("w160_13", "客户", "kèhù", "Klien / pelanggan", "Kosakata", "他是重要客户。", "Tā shì zhòngyào kèhù.", "Dia adalah klien penting."),
                        Word("w160_14", "客服", "kèfú", "Layanan pelanggan", "Kosakata", "有问题可以联系在线客服。", "Yǒu wèntí kěyǐ liánxì zàixiàn kèfú.", "Jika ada masalah bisa menghubungi layanan pelanggan daring."),
                        Word("w160_15", "夜市", "yèshì", "Pasar malam", "Kosakata", "有问题可以联系在线客服。", "Yǒu wèntí kěyǐ liánxì zàixiàn kèfú.", "Jika ada masalah bisa menghubungi layanan pelanggan daring.")
                    ),
                    exercises = bab160Stage5Part1Exercises,
                    exercisesPart1 = bab160Stage5Part1Exercises,
                    exercisesPart2 = bab160Stage5Part2Exercises
                ),
                Lesson(
                    id = "u160_l6",
                    title = "Impor & Kemajuan",
                    subtitle = "Kosakata 进口, 引进, 前进",
                    grammarNote = "Latihan percakapan sehari-hari untuk 进口, 引进, 前进.",
                    newWords = listOf(
                        Word("w160_16", "进口", "jìnkǒu", "Mengimpor / impor", "Kosakata", "这是进口水果。", "Zhè shì jìnkǒu shuǐguǒ.", "Ini adalah buah impor."),
                        Word("w160_17", "引进", "yǐnjìn", "Mendatangkan / memperkenalkan", "Kosakata", "公司引进了很多新技术。", "Gōngsī yǐnjìnle hěn duō xīn jìshù.", "Perusahaan mendatangkan banyak teknologi baru."),
                        Word("w160_18", "前进", "qiánjìn", "Maju ke depan", "Kosakata", "公司引进了很多新技术。", "Gōngsī yǐnjìnle hěn duō xīn jìshù.", "Perusahaan mendatangkan banyak teknologi baru.")
                    ),
                    exercises = bab160Stage6Part1Exercises,
                    exercisesPart1 = bab160Stage6Part1Exercises,
                    exercisesPart2 = bab160Stage6Part2Exercises
                ),
                Lesson(
                    id = "u160_l7",
                    title = "Mendorong & Mempererat",
                    subtitle = "Kosakata 促进, 增进",
                    grammarNote = "Latihan percakapan sehari-hari untuk 促进, 增进.",
                    newWords = listOf(
                        Word("w160_19", "促进", "cùjìn", "Mendorong / memajukan", "Kosakata", "运动促进身体健康。", "Yùndòng cùjìn shēntǐ jiànkāng.", "Olahraga mendorong kesehatan tubuh."),
                        Word("w160_20", "增进", "zēngjìn", "Meningkatkan / mempererat", "Kosakata", "多聊天可以增进大家的了解。", "Duō liáotiān kěyǐ zēngjìn dàjiāde liǎojiě.", "Banyak mengobrol bisa meningkatkan saling pengertian semua orang.")
                    ),
                    exercises = bab160Stage7Part1Exercises,
                    exercisesPart1 = bab160Stage7Part1Exercises,
                    exercisesPart2 = bab160Stage7Part2Exercises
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
                PathNode("u161_n1", "Rekening & Tabungan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u161_l1"),
                PathNode("u161_n2", "Dana & Investasi", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u161_l2"),
                PathNode("u161_n3", "Laba, Rugi & Manfaat", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u161_l3"),
                PathNode("u161_n4", "Pajak, Denda & Keuntungan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u161_l4"),
                PathNode("u161_n5", "Kemudahan & Pemesanan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u161_l5"),
                PathNode("u161_n6", "Porsi, Syarat & Perilaku", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u161_l6"),
                PathNode("u161_n7", "Penegasan & Sayap", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u161_l7"),
                PathNode("u161_n8", "Kuis Cerita Bab 161", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u161_l1"),
                PathNode("u161_n9", "Review & Checkpoint Bab 161", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u161_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u161_l1",
                    title = "Rekening & Tabungan",
                    subtitle = "Kosakata 账户, 账号, 存款",
                    grammarNote = "Latihan percakapan sehari-hari untuk 账户, 账号, 存款.",
                    newWords = listOf(
                        Word("w161_1", "账户", "zhànghù", "Rekening / akun", "Kosakata", "我去银行存款。", "Wǒ qù yínháng cúnkuǎn.", "Saya pergi ke bank menabung."),
                        Word("w161_2", "账号", "zhànghào", "Nomor rekening / akun", "Kosakata", "我在银行开了新账户。", "Wǒ zài yínháng kāile xīn zhànghù.", "Saya membuka rekening baru di bank."),
                        Word("w161_3", "存款", "cúnkuǎn", "Deposito / tabungan", "Kosakata", "我在银行开了新账户。", "Wǒ zài yínháng kāile xīn zhànghù.", "Saya membuka rekening baru di bank.")
                    ),
                    exercises = bab161Stage1Part1Exercises,
                    exercisesPart1 = bab161Stage1Part1Exercises,
                    exercisesPart2 = bab161Stage1Part2Exercises
                ),
                Lesson(
                    id = "u161_l2",
                    title = "Dana & Investasi",
                    subtitle = "Kosakata 资金, 投入, 投",
                    grammarNote = "Latihan percakapan sehari-hari untuk 资金, 投入, 投.",
                    newWords = listOf(
                        Word("w161_4", "资金", "zījīn", "Dana / modal", "Kosakata", "公司需要很多资金。", "Gōngsī xūyào hěn duō zījīn.", "Perusahaan membutuhkan banyak dana."),
                        Word("w161_5", "投入", "tóurù", "Berinvestasi / mencurahkan", "Kosakata", "我给那个公司投了简历。", "Wǒ gěi nàgè gōngsī tóule jiǎnlì.", "Saya mengirim CV ke perusahaan itu."),
                        Word("w161_6", "投", "tóu", "Melempar / menyetor", "Kosakata", "我给那个公司投了简历。", "Wǒ gěi nàgè gōngsī tóule jiǎnlì.", "Saya mengirim CV ke perusahaan itu.")
                    ),
                    exercises = bab161Stage2Part1Exercises,
                    exercisesPart1 = bab161Stage2Part1Exercises,
                    exercisesPart2 = bab161Stage2Part2Exercises
                ),
                Lesson(
                    id = "u161_l3",
                    title = "Laba, Rugi & Manfaat",
                    subtitle = "Kosakata 利润, 利益, 亏",
                    grammarNote = "Latihan percakapan sehari-hari untuk 利润, 利益, 亏.",
                    newWords = listOf(
                        Word("w161_7", "利润", "lìrùn", "Laba / keuntungan", "Kosakata", "今年利润很高。", "Jīnnián lìrùn hěn gāo.", "Laba tahun ini sangat tinggi."),
                        Word("w161_8", "利益", "lìyì", "Kepentingan / manfaat", "Kosakata", "我们要保护大家的利益。", "Wǒmen yào bǎohù dàjiā de lìyì.", "Kita harus melindungi kepentingan semua orang."),
                        Word("w161_9", "亏", "kuī", "Rugi / merugi", "Kosakata", "我们要保护大家的利益。", "Wǒmen yào bǎohù dàjiā de lìyì.", "Kita harus melindungi kepentingan semua orang.")
                    ),
                    exercises = bab161Stage3Part1Exercises,
                    exercisesPart1 = bab161Stage3Part1Exercises,
                    exercisesPart2 = bab161Stage3Part2Exercises
                ),
                Lesson(
                    id = "u161_l4",
                    title = "Pajak, Denda & Keuntungan",
                    subtitle = "Kosakata 税, 罚款, 有利",
                    grammarNote = "Latihan percakapan sehari-hari untuk 税, 罚款, 有利.",
                    newWords = listOf(
                        Word("w161_10", "税", "shuì", "Pajak", "Kosakata", "每个人都要交税。", "Měigè réndōu yào jiāo shuì.", "Setiap orang harus membayar pajak."),
                        Word("w161_11", "罚款", "fákuǎn", "Denda / mendenda", "Kosakata", "这里停车会被罚款的。", "Zhèlǐ tíngchē huì bèi fákuǎn de.", "Parkir di sini akan dikenakan denda."),
                        Word("w161_12", "有利", "yǒulì", "Menguntungkan", "Kosakata", "这里停车会被罚款的。", "Zhèlǐ tíngchē huì bèi fákuǎn de.", "Parkir di sini akan dikenakan denda.")
                    ),
                    exercises = bab161Stage4Part1Exercises,
                    exercisesPart1 = bab161Stage4Part1Exercises,
                    exercisesPart2 = bab161Stage4Part2Exercises
                ),
                Lesson(
                    id = "u161_l5",
                    title = "Kemudahan & Pemesanan",
                    subtitle = "Kosakata 便利, 预订, 接收",
                    grammarNote = "Latihan percakapan sehari-hari untuk 便利, 预订, 接收.",
                    newWords = listOf(
                        Word("w161_13", "便利", "biànlì", "Nyaman / memudahkan", "Kosakata", "这里交通很便利。", "Zhèlǐ jiāotōng hěn biànlì.", "Transportasi di sini sangat praktis."),
                        Word("w161_14", "预订", "yùdìng", "Memesan / reservasi", "Kosakata", "手机可以很快接收信息。", "Shǒujī kěyǐ hěn kuài jiēshōu xìnxī.", "Ponsel bisa menerima pesan dengan sangat cepat."),
                        Word("w161_15", "接收", "jiēshōu", "Menerima", "Kosakata", "手机可以很快接收信息。", "Shǒujī kěyǐ hěn kuài jiēshōu xìnxī.", "Ponsel bisa menerima pesan dengan sangat cepat.")
                    ),
                    exercises = bab161Stage5Part1Exercises,
                    exercisesPart1 = bab161Stage5Part1Exercises,
                    exercisesPart2 = bab161Stage5Part2Exercises
                ),
                Lesson(
                    id = "u161_l6",
                    title = "Porsi, Syarat & Perilaku",
                    subtitle = "Kosakata 占, 资格, 行为",
                    grammarNote = "Latihan percakapan sehari-hari untuk 占, 资格, 行为.",
                    newWords = listOf(
                        Word("w161_16", "占", "zhàn", "Menempati / mencakup", "Kosakata", "这个桌子很占地方。", "Zhège zhuōzi hěn zhàn dìfang.", "Meja ini sangat makan tempat."),
                        Word("w161_17", "资格", "zīgé", "Kualifikasi / syarat", "Kosakata", "这种行为是不对的。", "Zhèzhǒng xíngwéi shì bú duì de.", "Perilaku seperti ini tidak benar."),
                        Word("w161_18", "行为", "xíngwéi", "Perilaku / tindakan", "Kosakata", "这种行为是不对的。", "Zhèzhǒng xíngwéi shì bú duì de.", "Perilaku seperti ini tidak benar.")
                    ),
                    exercises = bab161Stage6Part1Exercises,
                    exercisesPart1 = bab161Stage6Part1Exercises,
                    exercisesPart2 = bab161Stage6Part2Exercises
                ),
                Lesson(
                    id = "u161_l7",
                    title = "Penegasan & Sayap",
                    subtitle = "Kosakata 毕竟, 翅膀",
                    grammarNote = "Latihan percakapan sehari-hari untuk 毕竟, 翅膀.",
                    newWords = listOf(
                        Word("w161_19", "毕竟", "bìjìng", "Bagaimanapun juga", "Kosakata", "小鸟有两只翅膀。", "Xiǎoniǎo yǒu liǎng zhī chìbǎng.", "Burung kecil punya dua sayap."),
                        Word("w161_20", "翅膀", "chìbǎng", "Sayap", "Kosakata", "别生气了他毕竟还小。", "Bié shēngqìle tā bìjìng hái xiǎo.", "Jangan marah, bagaimanapun juga dia masih kecil.")
                    ),
                    exercises = bab161Stage7Part1Exercises,
                    exercisesPart1 = bab161Stage7Part1Exercises,
                    exercisesPart2 = bab161Stage7Part2Exercises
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
                PathNode("u162_n1", "Kontrak & Perjanjian", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u162_l1"),
                PathNode("u162_n2", "Tanda Tangan & Pengesahan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u162_l2"),
                PathNode("u162_n3", "Tanda Tangan, Janji & Mitra", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u162_l3"),
                PathNode("u162_n4", "Urusan Bisnis & Transaksi", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u162_l4"),
                PathNode("u162_n5", "Jangka Waktu & Profesi", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u162_l5"),
                PathNode("u162_n6", "Tanda, Deskripsi & Alur", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u162_l6"),
                PathNode("u162_n7", "Gang Tradisional & Penilaian", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u162_l7"),
                PathNode("u162_n8", "Kuis Cerita Bab 162", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u162_l1"),
                PathNode("u162_n9", "Review & Checkpoint Bab 162", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u162_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u162_l1",
                    title = "Kontrak & Perjanjian",
                    subtitle = "Kosakata 合同, 协议, 约定",
                    grammarNote = "Latihan percakapan sehari-hari untuk 合同, 协议, 约定.",
                    newWords = listOf(
                        Word("w162_1", "合同", "hétóng", "Kontrak", "Kosakata", "请仔细看合同。", "Qǐng zǐxì kàn hétóng.", "Tolong baca kontraknya dengan teliti."),
                        Word("w162_2", "协议", "xiéyì", "Perjanjian / kesepakatan", "Kosakata", "两家公司达成了协议。", "Liǎng jiā gōngsī dáchéng le xiéyì.", "Kedua perusahaan telah mencapai kesepakatan."),
                        Word("w162_3", "约定", "yuēdìng", "Menyepakati / janji", "Kosakata", "两家公司达成了协议。", "Liǎng jiā gōngsī dáchéng le xiéyì.", "Kedua perusahaan telah mencapai kesepakatan.")
                    ),
                    exercises = bab162Stage1Part1Exercises,
                    exercisesPart1 = bab162Stage1Part1Exercises,
                    exercisesPart2 = bab162Stage1Part2Exercises
                ),
                Lesson(
                    id = "u162_l2",
                    title = "Tanda Tangan & Pengesahan",
                    subtitle = "Kosakata 签, 签订, 签字",
                    grammarNote = "Latihan percakapan sehari-hari untuk 签, 签订, 签字.",
                    newWords = listOf(
                        Word("w162_4", "签", "qiān", "Menandatangani", "Kosakata", "请在这里签字。", "Qǐng zài zhèlǐ qiānzì.", "Silakan tanda tangan di sini."),
                        Word("w162_5", "签订", "qiāndìng", "Meneken kontrak", "Kosakata", "双方明天正式签订合同。", "Shuāngfāng míngtiān zhèngshì qiāndìng hétóng.", "Kedua pihak resmi meneken kontrak besok."),
                        Word("w162_6", "签字", "qiānzì", "Membubuhkan tanda tangan", "Kosakata", "双方明天正式签订合同。", "Shuāngfāng míngtiān zhèngshì qiāndìng hétóng.", "Kedua pihak resmi meneken kontrak besok.")
                    ),
                    exercises = bab162Stage2Part1Exercises,
                    exercisesPart1 = bab162Stage2Part1Exercises,
                    exercisesPart2 = bab162Stage2Part2Exercises
                ),
                Lesson(
                    id = "u162_l3",
                    title = "Tanda Tangan, Janji & Mitra",
                    subtitle = "Kosakata 签名, 预约, 伙伴",
                    grammarNote = "Latihan percakapan sehari-hari untuk 签名, 预约, 伙伴.",
                    newWords = listOf(
                        Word("w162_7", "签名", "qiānmíng", "Tanda tangan nama", "Kosakata", "我提前预约了医生。", "Wǒ tíqián yùyuē le yīshēng.", "Saya sudah membuat janji dokter sebelumnya."),
                        Word("w162_8", "预约", "yùyuē", "Membuat janji / reservasi", "Kosakata", "请给我签一个名吧！", "Qǐng gěi wǒ qiān yígè míngba!", "Tolong beri saya tanda tangan!"),
                        Word("w162_9", "伙伴", "huǒbàn", "Mitra / rekan", "Kosakata", "请给我签一个名吧！", "Qǐng gěi wǒ qiān yígè míngba!", "Tolong beri saya tanda tangan!")
                    ),
                    exercises = bab162Stage3Part1Exercises,
                    exercisesPart1 = bab162Stage3Part1Exercises,
                    exercisesPart2 = bab162Stage3Part2Exercises
                ),
                Lesson(
                    id = "u162_l4",
                    title = "Urusan Bisnis & Transaksi",
                    subtitle = "Kosakata 商务, 交易, 成本",
                    grammarNote = "Latihan percakapan sehari-hari untuk 商务, 交易, 成本.",
                    newWords = listOf(
                        Word("w162_10", "商务", "shāngwù", "Urusan bisnis", "Kosakata", "爸爸去参加商务会议。", "Bàba qù cānjiā shāngwù huìyì.", "Ayah pergi menghadiri rapat bisnis."),
                        Word("w162_11", "交易", "jiāoyì", "Transaksi / berdagang", "Kosakata", "这笔交易非常成功。", "Zhè bǐ jiāoyì fēicháng chénggōng.", "Transaksi ini sangat berhasil."),
                        Word("w162_12", "成本", "chéngběn", "Biaya", "Kosakata", "这笔交易非常成功。", "Zhè bǐ jiāoyì fēicháng chénggōng.", "Transaksi ini sangat berhasil.")
                    ),
                    exercises = bab162Stage4Part1Exercises,
                    exercisesPart1 = bab162Stage4Part1Exercises,
                    exercisesPart2 = bab162Stage4Part2Exercises
                ),
                Lesson(
                    id = "u162_l5",
                    title = "Jangka Waktu & Profesi",
                    subtitle = "Kosakata 短期, 长远, 从事",
                    grammarNote = "Latihan percakapan sehari-hari untuk 短期, 长远, 从事.",
                    newWords = listOf(
                        Word("w162_13", "短期", "duǎnqī", "Jangka pendek", "Kosakata", "这是短期计划。", "Zhè shì duǎnqī jìhuà.", "Ini adalah rencana jangka pendek."),
                        Word("w162_14", "长远", "chángyuǎn", "Jangka panjang", "Kosakata", "做事情要有长远的打算。", "Zuò shìqing yào yǒu chángyuǎnde dǎsuàn.", "Melakukan sesuatu harus punya rencana jangka panjang."),
                        Word("w162_15", "从事", "cóngshì", "Menekuni / bergerak di", "Kosakata", "做事情要有长远的打算。", "Zuò shìqing yào yǒu chángyuǎnde dǎsuàn.", "Melakukan sesuatu harus punya rencana jangka panjang.")
                    ),
                    exercises = bab162Stage5Part1Exercises,
                    exercisesPart1 = bab162Stage5Part1Exercises,
                    exercisesPart2 = bab162Stage5Part2Exercises
                ),
                Lesson(
                    id = "u162_l6",
                    title = "Tanda, Deskripsi & Alur",
                    subtitle = "Kosakata 标志, 描述, 便",
                    grammarNote = "Latihan percakapan sehari-hari untuk 标志, 描述, 便.",
                    newWords = listOf(
                        Word("w162_16", "标志", "biāozhì", "Simbol / tanda", "Kosakata", "请描述你的家乡。", "Qǐng miáoshù nǐ de jiāxiāng.", "Tolong gambarkan kampung halamanmu."),
                        Word("w162_17", "描述", "miáoshù", "Menggambarkan", "Kosakata", "他吃完饭便去上班了。", "Tāchī wán fàn biàn qù shàngbānle.", "Setelah selesai makan dia lalu pergi bekerja."),
                        Word("w162_18", "便", "biàn", "Maka / lalu", "Kosakata", "他吃完饭便去上班了。", "Tāchī wán fàn biàn qù shàngbānle.", "Setelah selesai makan dia lalu pergi bekerja.")
                    ),
                    exercises = bab162Stage6Part1Exercises,
                    exercisesPart1 = bab162Stage6Part1Exercises,
                    exercisesPart2 = bab162Stage6Part2Exercises
                ),
                Lesson(
                    id = "u162_l7",
                    title = "Gang Tradisional & Penilaian",
                    subtitle = "Kosakata 胡同, 丑",
                    grammarNote = "Latihan percakapan sehari-hari untuk 胡同, 丑.",
                    newWords = listOf(
                        Word("w162_19", "胡同", "hútòng", "Gang tradisional / hutong", "Kosakata", "北京有很多胡同。", "Běijīng yǒu hěn duō hútòng.", "Beijing memiliki banyak gang tradisional."),
                        Word("w162_20", "丑", "chǒu", "Jelek / buruk rupa", "Kosakata", "我们喜欢去老胡同散步。", "Wǒmen xǐhuan qù lǎo hútòng sànbù.", "Kami suka berjalan-jalan ke hutong tua.")
                    ),
                    exercises = bab162Stage7Part1Exercises,
                    exercisesPart1 = bab162Stage7Part1Exercises,
                    exercisesPart2 = bab162Stage7Part2Exercises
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
                PathNode("u163_n1", "Merintis & Membuka Usaha", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u163_l1"),
                PathNode("u163_n2", "Inovasi & Perluasan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u163_l2"),
                PathNode("u163_n3", "Persaingan & Keunggulan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u163_l3"),
                PathNode("u163_n4", "Tantangan & Risiko", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u163_l4"),
                PathNode("u163_n5", "Pengusaha, Mesin & Promo", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u163_l5"),
                PathNode("u163_n6", "Memilih & Kehadiran", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u163_l6"),
                PathNode("u163_n7", "Pasangan Pengantin", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u163_l7"),
                PathNode("u163_n8", "Kuis Cerita Bab 163", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u163_l1"),
                PathNode("u163_n9", "Review & Checkpoint Bab 163", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u163_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u163_l1",
                    title = "Merintis & Membuka Usaha",
                    subtitle = "Kosakata 创业, 开业, 事业",
                    grammarNote = "Latihan percakapan sehari-hari untuk 创业, 开业, 事业.",
                    newWords = listOf(
                        Word("w163_1", "创业", "chuàngyè", "Merintis usaha", "Kosakata", "新店今天开业。", "Xīn diàn jīntiān kāiyè.", "Toko baru buka hari ini."),
                        Word("w163_2", "开业", "kāiyè", "Membuka usaha", "Kosakata", "祝你的事业越来越成功！", "Zhù nǐ de shìyè yuèláiyuè chénggōng!", "Semoga kariermu semakin sukses!"),
                        Word("w163_3", "事业", "shìyè", "Karier / usaha", "Kosakata", "祝你的事业越来越成功！", "Zhù nǐ de shìyè yuèláiyuè chénggōng!", "Semoga kariermu semakin sukses!")
                    ),
                    exercises = bab163Stage1Part1Exercises,
                    exercisesPart1 = bab163Stage1Part1Exercises,
                    exercisesPart2 = bab163Stage1Part2Exercises
                ),
                Lesson(
                    id = "u163_l2",
                    title = "Inovasi & Perluasan",
                    subtitle = "Kosakata 创新, 更新, 扩大",
                    grammarNote = "Latihan percakapan sehari-hari untuk 创新, 更新, 扩大.",
                    newWords = listOf(
                        Word("w163_4", "创新", "chuàngxīn", "Inovasi / berinovasi", "Kosakata", "手机软件需要更新。", "Shǒujī ruǎnjiàn xūyào gēngxīn.", "Aplikasi ponsel perlu diperbarui."),
                        Word("w163_5", "更新", "gēngxīn", "Memperbarui", "Kosakata", "这家公司决定扩大规模。", "Zhè jiā gōngsī juédìng kuòdà guīmó.", "Perusahaan ini memutuskan memperluas skala usaha."),
                        Word("w163_6", "扩大", "kuòdà", "Memperluas", "Kosakata", "这家公司决定扩大规模。", "Zhè jiā gōngsī juédìng kuòdà guīmó.", "Perusahaan ini memutuskan memperluas skala usaha.")
                    ),
                    exercises = bab163Stage2Part1Exercises,
                    exercisesPart1 = bab163Stage2Part1Exercises,
                    exercisesPart2 = bab163Stage2Part2Exercises
                ),
                Lesson(
                    id = "u163_l3",
                    title = "Persaingan & Keunggulan",
                    subtitle = "Kosakata 对手, 优势, 争",
                    grammarNote = "Latihan percakapan sehari-hari untuk 对手, 优势, 争.",
                    newWords = listOf(
                        Word("w163_7", "对手", "duìshǒu", "Pesaing / lawan", "Kosakata", "他是很强的对手。", "Tā shì hěn qiángde duìshǒu.", "Dia adalah lawan yang sangat kuat."),
                        Word("w163_8", "优势", "yōushì", "Keunggulan", "Kosakata", "两个孩子不要争玩具。", "Liǎng gè háizi búyào zhēng wánjù.", "Dua anak itu jangan berebut mainan."),
                        Word("w163_9", "争", "zhēng", "Bersaing / berjuang", "Kosakata", "两个孩子不要争玩具。", "Liǎng gè háizi búyào zhēng wánjù.", "Dua anak itu jangan berebut mainan.")
                    ),
                    exercises = bab163Stage3Part1Exercises,
                    exercisesPart1 = bab163Stage3Part1Exercises,
                    exercisesPart2 = bab163Stage3Part2Exercises
                ),
                Lesson(
                    id = "u163_l4",
                    title = "Tantangan & Risiko",
                    subtitle = "Kosakata 挑战, 风险, 曾",
                    grammarNote = "Latihan percakapan sehari-hari untuk 挑战, 风险, 曾.",
                    newWords = listOf(
                        Word("w163_10", "挑战", "tiǎozhàn", "Tantangan / menantang", "Kosakata", "我喜欢新的挑战。", "Wǒ xǐhuan xīnde tiǎozhàn.", "Saya suka tantangan baru."),
                        Word("w163_11", "风险", "fēngxiǎn", "Risiko", "Kosakata", "我曾去过那座城市。", "Wǒ céng qù guo nàzuò chéngshì.", "Saya pernah pergi ke kota itu."),
                        Word("w163_12", "曾", "céng", "Pernah", "Kosakata", "我曾去过那座城市。", "Wǒ céng qù guo nàzuò chéngshì.", "Saya pernah pergi ke kota itu.")
                    ),
                    exercises = bab163Stage4Part1Exercises,
                    exercisesPart1 = bab163Stage4Part1Exercises,
                    exercisesPart2 = bab163Stage4Part2Exercises
                ),
                Lesson(
                    id = "u163_l5",
                    title = "Pengusaha, Mesin & Promo",
                    subtitle = "Kosakata 商人, 机器, 优惠",
                    grammarNote = "Latihan percakapan sehari-hari untuk 商人, 机器, 优惠.",
                    newWords = listOf(
                        Word("w163_13", "商人", "shāngrén", "Pengusaha / pedagang", "Kosakata", "他爸爸是商人。", "Tā bàba shì shāngrén.", "Ayahnya adalah seorang pengusaha."),
                        Word("w163_14", "机器", "jīqì", "Mesin", "Kosakata", "这台机器用起来很方便。", "Zhè tái jīqì yòng qǐlái hěnfāngbiàn.", "Mesin ini sangat praktis saat digunakan."),
                        Word("w163_15", "优惠", "yōuhuì", "Potongan / promo", "Kosakata", "这台机器用起来很方便。", "Zhè tái jīqì yòng qǐlái hěnfāngbiàn.", "Mesin ini sangat praktis saat digunakan.")
                    ),
                    exercises = bab163Stage5Part1Exercises,
                    exercisesPart1 = bab163Stage5Part1Exercises,
                    exercisesPart2 = bab163Stage5Part2Exercises
                ),
                Lesson(
                    id = "u163_l6",
                    title = "Memilih & Kehadiran",
                    subtitle = "Kosakata 挑, 随手, 在场",
                    grammarNote = "Latihan percakapan sehari-hari untuk 挑, 随手, 在场.",
                    newWords = listOf(
                        Word("w163_16", "挑", "tiāo", "Memilih", "Kosakata", "你自己挑一件。", "Nǐ zìjǐ tiāo yí jiàn.", "Kamu pilih sendiri satu potong."),
                        Word("w163_17", "随手", "suíshǒu", "Sambil lalu / langsung", "Kosakata", "今天所有老师都在场。", "Jīntiān suǒyǒu lǎoshī dōu zàichǎng.", "Hari ini semua guru hadir di tempat."),
                        Word("w163_18", "在场", "zàichǎng", "Hadir di tempat", "Kosakata", "今天所有老师都在场。", "Jīntiān suǒyǒu lǎoshī dōu zàichǎng.", "Hari ini semua guru hadir di tempat.")
                    ),
                    exercises = bab163Stage6Part1Exercises,
                    exercisesPart1 = bab163Stage6Part1Exercises,
                    exercisesPart2 = bab163Stage6Part2Exercises
                ),
                Lesson(
                    id = "u163_l7",
                    title = "Pasangan Pengantin",
                    subtitle = "Kosakata 新郎, 新娘",
                    grammarNote = "Latihan percakapan sehari-hari untuk 新郎, 新娘.",
                    newWords = listOf(
                        Word("w163_19", "新郎", "xīnláng", "Pengantin pria", "Kosakata", "新郎今天很帅。", "Xīnláng jīntiān hěn shuài.", "Pengantin pria hari ini sangat tampan."),
                        Word("w163_20", "新娘", "xīnniáng", "Pengantin wanita", "Kosakata", "大家都祝福新郎和新娘。", "Dàjiā dōu zhùfú xīnláng hé xīnniáng.", "Semua orang mendoakan pengantin pria dan wanita.")
                    ),
                    exercises = bab163Stage7Part1Exercises,
                    exercisesPart1 = bab163Stage7Part1Exercises,
                    exercisesPart2 = bab163Stage7Part2Exercises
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
                PathNode("u164_n1", "Proyek & Pendirian", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u164_l1"),
                PathNode("u164_n2", "Pelaksanaan & Eksekusi", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u164_l2"),
                PathNode("u164_n3", "Mewujudkan & Kenyataan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u164_l3"),
                PathNode("u164_n4", "Efisiensi & Kemajuan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u164_l4"),
                PathNode("u164_n5", "Capaian & Prestasi", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u164_l5"),
                PathNode("u164_n6", "Membentuk & Menyebabkan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u164_l6"),
                PathNode("u164_n7", "Dukungan & Sasaran", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u164_l7"),
                PathNode("u164_n8", "Kuis Cerita Bab 164", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u164_l1"),
                PathNode("u164_n9", "Review & Checkpoint Bab 164", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u164_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u164_l1",
                    title = "Proyek & Pendirian",
                    subtitle = "Kosakata 项目, 工程, 成立",
                    grammarNote = "Latihan percakapan sehari-hari untuk 项目, 工程, 成立.",
                    newWords = listOf(
                        Word("w164_1", "项目", "xiàngmù", "Proyek / program", "Kosakata", "这个项目很重要。", "Zhège xiàngmù hěn zhòngyào.", "Proyek ini sangat penting."),
                        Word("w164_2", "工程", "gōngchéng", "Proyek / teknik", "Kosakata", "这项工程明年就能完成。", "Zhèxiàng gōngchéng míngtiān jiù néng wánchéng.", "Proyek ini bisa selesai tahun depan."),
                        Word("w164_3", "成立", "chénglì", "Mendirikan", "Kosakata", "这项工程明年就能完成。", "Zhèxiàng gōngchéng míngtiān jiù néng wánchéng.", "Proyek ini bisa selesai tahun depan.")
                    ),
                    exercises = bab164Stage1Part1Exercises,
                    exercisesPart1 = bab164Stage1Part1Exercises,
                    exercisesPart2 = bab164Stage1Part2Exercises
                ),
                Lesson(
                    id = "u164_l2",
                    title = "Pelaksanaan & Eksekusi",
                    subtitle = "Kosakata 实施, 实行, 执行",
                    grammarNote = "Latihan percakapan sehari-hari untuk 实施, 实行, 执行.",
                    newWords = listOf(
                        Word("w164_4", "实施", "shíshī", "Melaksanakan / menerapkan", "Kosakata", "新计划开始实施。", "Xīn jìhuà kāishǐ shíshī.", "Rencana baru mulai dilaksanakan."),
                        Word("w164_5", "实行", "shíxíng", "Memberlakukan", "Kosakata", "学校下个月开始实行新规定。", "Xuéxiào xiàgèyuè kāishǐ shíxíng xīn guīdìng.", "Sekolah mulai memberlakukan aturan baru bulan depan."),
                        Word("w164_6", "执行", "zhíxíng", "Mengeksekusi / menjalankan", "Kosakata", "学校下个月开始实行新规定。", "Xuéxiào xiàgèyuè kāishǐ shíxíng xīn guīdìng.", "Sekolah mulai memberlakukan aturan baru bulan depan.")
                    ),
                    exercises = bab164Stage2Part1Exercises,
                    exercisesPart1 = bab164Stage2Part1Exercises,
                    exercisesPart2 = bab164Stage2Part2Exercises
                ),
                Lesson(
                    id = "u164_l3",
                    title = "Mewujudkan & Kenyataan",
                    subtitle = "Kosakata 实现, 现实, 达成",
                    grammarNote = "Latihan percakapan sehari-hari untuk 实现, 现实, 达成.",
                    newWords = listOf(
                        Word("w164_7", "实现", "shíxiàn", "Mewujudkan", "Kosakata", "我实现了梦想。", "Wǒ shíxiàn le mèngxiǎng.", "Saya sudah mewujudkan impian."),
                        Word("w164_8", "现实", "xiànshí", "Kenyataan / realistis", "Kosakata", "这个想法非常现实。", "Zhège xiǎngfǎ fēicháng xiànshí.", "Pemikiran ini sangat realistis."),
                        Word("w164_9", "达成", "dáchéng", "Mencapai kesepakatan", "Kosakata", "这个想法非常现实。", "Zhège xiǎngfǎ fēicháng xiànshí.", "Pemikiran ini sangat realistis.")
                    ),
                    exercises = bab164Stage3Part1Exercises,
                    exercisesPart1 = bab164Stage3Part1Exercises,
                    exercisesPart2 = bab164Stage3Part2Exercises
                ),
                Lesson(
                    id = "u164_l4",
                    title = "Efisiensi & Kemajuan",
                    subtitle = "Kosakata 效率, 高效, 进步",
                    grammarNote = "Latihan percakapan sehari-hari untuk 效率, 高效, 进步.",
                    newWords = listOf(
                        Word("w164_10", "效率", "xiàolǜ", "Efisiensi", "Kosakata", "你的进步很大。", "Nǐ de jìnbù hěn dà.", "Kemajuanmu sangat besar."),
                        Word("w164_11", "高效", "gāoxiào", "Efisien / efisiensi tinggi", "Kosakata", "这个方法既简单又高效。", "Zhège fāngfǎ jì jiǎndān yòu gāoxiào.", "Metode ini selain sederhana juga sangat efisien."),
                        Word("w164_12", "进步", "jìnbù", "Kemajuan / maju", "Kosakata", "这个方法既简单又高效。", "Zhège fāngfǎ jì jiǎndān yòu gāoxiào.", "Metode ini selain sederhana juga sangat efisien.")
                    ),
                    exercises = bab164Stage4Part1Exercises,
                    exercisesPart1 = bab164Stage4Part1Exercises,
                    exercisesPart2 = bab164Stage4Part2Exercises
                ),
                Lesson(
                    id = "u164_l5",
                    title = "Capaian & Prestasi",
                    subtitle = "Kosakata 成果, 成就, 结",
                    grammarNote = "Latihan percakapan sehari-hari untuk 成果, 成就, 结.",
                    newWords = listOf(
                        Word("w164_13", "成果", "chéngguǒ", "Hasil / capaian", "Kosakata", "这是大家的成果。", "Zhè shì dàjiā de chéngguǒ.", "Ini adalah hasil kerja semua orang."),
                        Word("w164_14", "成就", "chéngjiù", "Prestasi / pencapaian", "Kosakata", "他在科学上有很大成就。", "Tāzài kēxuéshàng yǒu hěn dà chéngjiù.", "Dia memiliki prestasi besar di bidang sains."),
                        Word("w164_15", "结", "jié", "Mengikat / berbuah hasil", "Kosakata", "他在科学上有很大成就。", "Tāzài kēxuéshàng yǒu hěn dà chéngjiù.", "Dia memiliki prestasi besar di bidang sains.")
                    ),
                    exercises = bab164Stage5Part1Exercises,
                    exercisesPart1 = bab164Stage5Part1Exercises,
                    exercisesPart2 = bab164Stage5Part2Exercises
                ),
                Lesson(
                    id = "u164_l6",
                    title = "Membentuk & Menyebabkan",
                    subtitle = "Kosakata 形成, 组成, 造成",
                    grammarNote = "Latihan percakapan sehari-hari untuk 形成, 组成, 造成.",
                    newWords = listOf(
                        Word("w164_16", "形成", "xíngchéng", "Membentuk", "Kosakata", "他形成了好习惯。", "Tā xíngchéng le hǎo xíguàn.", "Dia membentuk kebiasaan baik."),
                        Word("w164_17", "组成", "zǔchéng", "Menyusun / terdiri dari", "Kosakata", "这个班由二十名学生组成。", "Zhège bānyóu èrshí míng xuéshēng zǔchéng.", "Kelas ini terdiri dari dua puluh siswa."),
                        Word("w164_18", "造成", "zàochéng", "Menyebabkan", "Kosakata", "这个班由二十名学生组成。", "Zhège bānyóu èrshí míng xuéshēng zǔchéng.", "Kelas ini terdiri dari dua puluh siswa.")
                    ),
                    exercises = bab164Stage6Part1Exercises,
                    exercisesPart1 = bab164Stage6Part1Exercises,
                    exercisesPart2 = bab164Stage6Part2Exercises
                ),
                Lesson(
                    id = "u164_l7",
                    title = "Dukungan & Sasaran",
                    subtitle = "Kosakata 赞成, 针对",
                    grammarNote = "Latihan percakapan sehari-hari untuk 赞成, 针对.",
                    newWords = listOf(
                        Word("w164_19", "赞成", "zànchéng", "Menyetujui / mendukung", "Kosakata", "我赞成你的意见。", "Wǒ zànchéng nǐ de yìjiàn.", "Saya setuju dengan pendapatmu."),
                        Word("w164_20", "针对", "zhēnduì", "Menargetkan / terhadap", "Kosakata", "大家都赞成这个好主意。", "Dàjiā dōu zànchéng zhège hǎo zhǔyi.", "Semua orang menyetujui ide bagus ini.")
                    ),
                    exercises = bab164Stage7Part1Exercises,
                    exercisesPart1 = bab164Stage7Part1Exercises,
                    exercisesPart2 = bab164Stage7Part2Exercises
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
                PathNode("u165_n1", "Jabatan & Partisipasi", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u165_l1"),
                PathNode("u165_n2", "Tanggung Jawab & Kewajiban", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u165_l2"),
                PathNode("u165_n3", "Dedikasi & Kerja Keras", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u165_l3"),
                PathNode("u165_n4", "Tenaga, Upaya & Keseriusan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u165_l4"),
                PathNode("u165_n5", "Mengakui, Menyangkal & Validitas", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u165_l5"),
                PathNode("u165_n6", "Situasi & Keharusan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u165_l6"),
                PathNode("u165_n7", "Cara Memandang", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u165_l7"),
                PathNode("u165_n8", "Kuis Cerita Bab 165", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u165_l1"),
                PathNode("u165_n9", "Review & Checkpoint Bab 165", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u165_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u165_l1",
                    title = "Jabatan & Partisipasi",
                    subtitle = "Kosakata 担任, 参与, 业务",
                    grammarNote = "Latihan percakapan sehari-hari untuk 担任, 参与, 业务.",
                    newWords = listOf(
                        Word("w165_1", "担任", "dānrèn", "Menjabat / bertugas", "Kosakata", "她担任我们班长。", "Tā dānrèn wǒmen bānzhǎng.", "Dia menjabat sebagai ketua kelas kami."),
                        Word("w165_2", "参与", "cānyù", "Berpartisipasi", "Kosakata", "他对公司的业务很熟悉。", "Tā duì gōngsīde yèwù hěn shúxī.", "Dia sangat paham dengan urusan bisnis perusahaan."),
                        Word("w165_3", "业务", "yèwù", "Urusan bisnis / tugas", "Kosakata", "他对公司的业务很熟悉。", "Tā duì gōngsīde yèwù hěn shúxī.", "Dia sangat paham dengan urusan bisnis perusahaan.")
                    ),
                    exercises = bab165Stage1Part1Exercises,
                    exercisesPart1 = bab165Stage1Part1Exercises,
                    exercisesPart2 = bab165Stage1Part2Exercises
                ),
                Lesson(
                    id = "u165_l2",
                    title = "Tanggung Jawab & Kewajiban",
                    subtitle = "Kosakata 承担, 负担, 义务",
                    grammarNote = "Latihan percakapan sehari-hari untuk 承担, 负担, 义务.",
                    newWords = listOf(
                        Word("w165_4", "承担", "chéngdān", "Memikul / menanggung", "Kosakata", "我会承担责任。", "Wǒ huì chéngdān zérèn.", "Saya akan memikul tanggung jawab."),
                        Word("w165_5", "负担", "fùdān", "Beban / menanggung", "Kosakata", "现在学生的学习负担很重。", "Xiànzài xuéshēngde xuéxí fùdān hěn zhòng.", "Sekarang beban belajar siswa sangat berat."),
                        Word("w165_6", "义务", "yìwù", "Kewajiban / sukarela", "Kosakata", "现在学生的学习负担很重。", "Xiànzài xuéshēngde xuéxí fùdān hěn zhòng.", "Sekarang beban belajar siswa sangat berat.")
                    ),
                    exercises = bab165Stage2Part1Exercises,
                    exercisesPart1 = bab165Stage2Part1Exercises,
                    exercisesPart2 = bab165Stage2Part2Exercises
                ),
                Lesson(
                    id = "u165_l3",
                    title = "Dedikasi & Kerja Keras",
                    subtitle = "Kosakata 奋斗, 勤奋, 尽力",
                    grammarNote = "Latihan percakapan sehari-hari untuk 奋斗, 勤奋, 尽力.",
                    newWords = listOf(
                        Word("w165_7", "奋斗", "fèndòu", "Berjuang gigih", "Kosakata", "他学习非常勤奋。", "Tā xuéxí fēicháng qínfèn.", "Dia belajar dengan sangat tekun."),
                        Word("w165_8", "勤奋", "qínfèn", "Rajin / tekun", "Kosakata", "年轻人要为梦想努力奋斗。", "Niánqīngrén yào wèi mèngxiǎng nǔlì fèndòu.", "Anak muda harus berjuang gigih demi impian."),
                        Word("w165_9", "尽力", "jìnlì", "Berusaha sebaik mungkin", "Kosakata", "年轻人要为梦想努力奋斗。", "Niánqīngrén yào wèi mèngxiǎng nǔlì fèndòu.", "Anak muda harus berjuang gigih demi impian.")
                    ),
                    exercises = bab165Stage3Part1Exercises,
                    exercisesPart1 = bab165Stage3Part1Exercises,
                    exercisesPart2 = bab165Stage3Part2Exercises
                ),
                Lesson(
                    id = "u165_l4",
                    title = "Tenaga, Upaya & Keseriusan",
                    subtitle = "Kosakata 用力, 大力, 严肃",
                    grammarNote = "Latihan percakapan sehari-hari untuk 用力, 大力, 严肃.",
                    newWords = listOf(
                        Word("w165_10", "用力", "yònglì", "Mengerahkan tenaga", "Kosakata", "请用力推这扇门。", "Qǐng yònglì tuīzhè shàn mén.", "Tolong dorong pintu ini dengan kuat."),
                        Word("w165_11", "大力", "dàlì", "Dengan giat / kuat", "Kosakata", "谢谢大家对我们的大力支持。", "Xièxie dàjiā duì wǒmende dàlì zhīchí.", "Terima kasih atas dukungan besar semuanya kepada kami."),
                        Word("w165_12", "严肃", "yánsù", "Serius / tegas", "Kosakata", "谢谢大家对我们的大力支持。", "Xièxie dàjiā duì wǒmende dàlì zhīchí.", "Terima kasih atas dukungan besar semuanya kepada kami.")
                    ),
                    exercises = bab165Stage4Part1Exercises,
                    exercisesPart1 = bab165Stage4Part1Exercises,
                    exercisesPart2 = bab165Stage4Part2Exercises
                ),
                Lesson(
                    id = "u165_l5",
                    title = "Mengakui, Menyangkal & Validitas",
                    subtitle = "Kosakata 承认, 否认, 无效",
                    grammarNote = "Latihan percakapan sehari-hari untuk 承认, 否认, 无效.",
                    newWords = listOf(
                        Word("w165_13", "承认", "chéngrèn", "Mengakui", "Kosakata", "他承认自己错了。", "Tā chéngrèn zìjǐ cuò le.", "Dia mengakui dirinya salah."),
                        Word("w165_14", "否认", "fǒurèn", "Menyangkal", "Kosakata", "他否认了这件事情。", "Tā fǒurèn le zhè jiàn shìqing.", "Dia menyangkal kejadian ini."),
                        Word("w165_15", "无效", "wúxiào", "Tidak berlaku / nihil", "Kosakata", "他否认了这件事情。", "Tā fǒurèn le zhè jiàn shìqing.", "Dia menyangkal kejadian ini.")
                    ),
                    exercises = bab165Stage5Part1Exercises,
                    exercisesPart1 = bab165Stage5Part1Exercises,
                    exercisesPart2 = bab165Stage5Part2Exercises
                ),
                Lesson(
                    id = "u165_l6",
                    title = "Situasi & Keharusan",
                    subtitle = "Kosakata 当前, 处于, 应当",
                    grammarNote = "Latihan percakapan sehari-hari untuk 当前, 处于, 应当.",
                    newWords = listOf(
                        Word("w165_16", "当前", "dāngqián", "Saat ini / terkini", "Kosakata", "我们应当互相帮助。", "Wǒmen yīngdāng hùxiāng bāngzhù.", "Kita seharusnya saling membantu."),
                        Word("w165_17", "处于", "chǔyú", "Berada dalam", "Kosakata", "他现在处于休息状态。", "Tā xiànzài chǔyú xiūxi zhuàngtài.", "Dia sekarang sedang berada dalam kondisi istirahat."),
                        Word("w165_18", "应当", "yīngdāng", "Seharusnya", "Kosakata", "他现在处于休息状态。", "Tā xiànzài chǔyú xiūxi zhuàngtài.", "Dia sekarang sedang berada dalam kondisi istirahat.")
                    ),
                    exercises = bab165Stage6Part1Exercises,
                    exercisesPart1 = bab165Stage6Part1Exercises,
                    exercisesPart2 = bab165Stage6Part2Exercises
                ),
                Lesson(
                    id = "u165_l7",
                    title = "Cara Memandang",
                    subtitle = "Kosakata 当, 当成",
                    grammarNote = "Latihan percakapan sehari-hari untuk 当, 当成.",
                    newWords = listOf(
                        Word("w165_19", "当", "dàng", "Menganggap sebagai", "Kosakata", "我把他当哥哥。", "Wǒ bǎ tā dàng gēge.", "Saya menganggap dia sebagai kakak laki-laki."),
                        Word("w165_20", "当成", "dàngchéng", "Memperlakukan sebagai", "Kosakata", "老师把学生都当成自己孩子。", "Lǎoshībǎ xuéshēng dōu dàngchéng zìjǐ háizi.", "Guru memperlakukan semua siswa seperti anaknya sendiri.")
                    ),
                    exercises = bab165Stage7Part1Exercises,
                    exercisesPart1 = bab165Stage7Part1Exercises,
                    exercisesPart2 = bab165Stage7Part2Exercises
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
                PathNode("u166_n1", "Kota dan Pedesaan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u166_l1"),
                PathNode("u166_n2", "Kampung Halaman dan Lingkungan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u166_l2"),
                PathNode("u166_n3", "Membangun dan Mendirikan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u166_l3"),
                PathNode("u166_n4", "Gedung dan Ruang Publik", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u166_l4"),
                PathNode("u166_n5", "Fasilitas dan Langkah Penataan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u166_l5"),
                PathNode("u166_n6", "Cakupan dan Jangkauan Luas", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u166_l6"),
                PathNode("u166_n7", "Pejalan Kaki dan Tersesat", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u166_l7"),
                PathNode("u166_n8", "Kuis Cerita Bab 166", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u166_l1"),
                PathNode("u166_n9", "Review & Checkpoint Bab 166", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u166_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u166_l1",
                    title = "Kota dan Pedesaan",
                    subtitle = "Kosakata 城区, 乡村, 乡",
                    grammarNote = "Latihan percakapan sehari-hari untuk 城区, 乡村, 乡.",
                    newWords = listOf(
                        Word("w166_1", "城区", "chéngqū", "Wilayah perkotaan", "Kosakata", "这个城区很大。", "Zhège chéngqū hěn dà.", "Wilayah perkotaan ini sangat besar."),
                        Word("w166_2", "乡村", "xiāngcūn", "Pedesaan", "Kosakata", "他住在城里还是乡下？", "Tā zhùzài chénglǐ háishi xiāng xià?", "Apakah dia tinggal di kota atau di desa?"),
                        Word("w166_3", "乡", "xiāng", "Desa / kampung", "Kosakata", "他住在城里还是乡下？", "Tā zhùzài chénglǐ háishi xiāng xià?", "Apakah dia tinggal di kota atau di desa?")
                    ),
                    exercises = bab166Stage1Part1Exercises,
                    exercisesPart1 = bab166Stage1Part1Exercises,
                    exercisesPart2 = bab166Stage1Part2Exercises
                ),
                Lesson(
                    id = "u166_l2",
                    title = "Kampung Halaman dan Lingkungan",
                    subtitle = "Kosakata 故乡, 社区, 区域",
                    grammarNote = "Latihan percakapan sehari-hari untuk 故乡, 社区, 区域.",
                    newWords = listOf(
                        Word("w166_4", "故乡", "gùxiāng", "Kampung halaman", "Kosakata", "我很想故乡。", "Wǒ hěn xiǎng gùxiāng.", "Saya sangat merindukan kampung halaman."),
                        Word("w166_5", "社区", "shèqū", "Komunitas / lingkungan", "Kosakata", "这是我们的工作区域。", "Zhè shì wǒmen de gōngzuò qūyù.", "Ini adalah zona kerja kami."),
                        Word("w166_6", "区域", "qūyù", "Wilayah / zona", "Kosakata", "这是我们的工作区域。", "Zhè shì wǒmen de gōngzuò qūyù.", "Ini adalah zona kerja kami.")
                    ),
                    exercises = bab166Stage2Part1Exercises,
                    exercisesPart1 = bab166Stage2Part1Exercises,
                    exercisesPart2 = bab166Stage2Part2Exercises
                ),
                Lesson(
                    id = "u166_l3",
                    title = "Membangun dan Mendirikan",
                    subtitle = "Kosakata 建, 建立, 建设",
                    grammarNote = "Latihan percakapan sehari-hari untuk 建, 建立, 建设.",
                    newWords = listOf(
                        Word("w166_7", "建", "jiàn", "Membangun", "Kosakata", "这里建了学校。", "Zhèlǐ jiàn le xuéxiào.", "Di sini telah dibangun sekolah."),
                        Word("w166_8", "建立", "jiànlì", "Mendirikan / membangun", "Kosakata", "大家一起建设美好的家。", "Dàjiā yìqǐ jiànshè měihǎo de jiā.", "Semua orang bersama-sama membangun rumah yang indah."),
                        Word("w166_9", "建设", "jiànshè", "Membangun / pembangunan", "Kosakata", "大家一起建设美好的家。", "Dàjiā yìqǐ jiànshè měihǎo de jiā.", "Semua orang bersama-sama membangun rumah yang indah.")
                    ),
                    exercises = bab166Stage3Part1Exercises,
                    exercisesPart1 = bab166Stage3Part1Exercises,
                    exercisesPart2 = bab166Stage3Part2Exercises
                ),
                Lesson(
                    id = "u166_l4",
                    title = "Gedung dan Ruang Publik",
                    subtitle = "Kosakata 建筑, 大厦, 广场",
                    grammarNote = "Latihan percakapan sehari-hari untuk 建筑, 大厦, 广场.",
                    newWords = listOf(
                        Word("w166_10", "建筑", "jiànzhù", "Bangunan / arsitektur", "Kosakata", "这座大厦很高。", "Zhèzuò dàshà hěn gāo.", "Gedung bertingkat ini sangat tinggi."),
                        Word("w166_11", "大厦", "dàshà", "Gedung bertingkat", "Kosakata", "我很喜欢这里的建筑。", "Wǒ hěn xǐhuan zhèlǐ de jiànzhù.", "Saya sangat menyukai bangunan di sini."),
                        Word("w166_12", "广场", "guǎngchǎng", "Alun-alun / lapangan", "Kosakata", "我很喜欢这里的建筑。", "Wǒ hěn xǐhuan zhèlǐ de jiànzhù.", "Saya sangat menyukai bangunan di sini.")
                    ),
                    exercises = bab166Stage4Part1Exercises,
                    exercisesPart1 = bab166Stage4Part1Exercises,
                    exercisesPart2 = bab166Stage4Part2Exercises
                ),
                Lesson(
                    id = "u166_l5",
                    title = "Fasilitas dan Langkah Penataan",
                    subtitle = "Kosakata 设施, 措施, 臭",
                    grammarNote = "Latihan percakapan sehari-hari untuk 设施, 措施, 臭.",
                    newWords = listOf(
                        Word("w166_13", "设施", "shèshī", "Fasilitas", "Kosakata", "这里的设施很好。", "Zhèlǐ de shèshī hěnhǎo.", "Fasilitas di sini sangat bagus."),
                        Word("w166_14", "措施", "cuòshī", "Langkah / tindakan", "Kosakata", "我们要想一个好措施。", "Wǒmen yào xiǎng yígè hǎo cuòshī.", "Kita harus memikirkan sebuah langkah yang baik."),
                        Word("w166_15", "臭", "chòu", "Bau / berbau tidak sedap", "Kosakata", "我们要想一个好措施。", "Wǒmen yào xiǎng yígè hǎo cuòshī.", "Kita harus memikirkan sebuah langkah yang baik.")
                    ),
                    exercises = bab166Stage5Part1Exercises,
                    exercisesPart1 = bab166Stage5Part1Exercises,
                    exercisesPart2 = bab166Stage5Part2Exercises
                ),
                Lesson(
                    id = "u166_l6",
                    title = "Cakupan dan Jangkauan Luas",
                    subtitle = "Kosakata 范围, 广泛",
                    grammarNote = "Latihan percakapan sehari-hari untuk 范围, 广泛.",
                    newWords = listOf(
                        Word("w166_16", "范围", "fànwéi", "Cakupan / jangkauan", "Kosakata", "这个范围很大。", "Zhège fànwéi hěn dà.", "Cakupan ini sangat besar."),
                        Word("w166_17", "广泛", "guǎngfàn", "Luas / meluas", "Kosakata", "这不在我的范围里。", "Zhè búzài wǒ de fànwéi lǐ.", "Ini tidak berada dalam cakupan saya.")
                    ),
                    exercises = bab166Stage6Part1Exercises,
                    exercisesPart1 = bab166Stage6Part1Exercises,
                    exercisesPart2 = bab166Stage6Part2Exercises
                ),
                Lesson(
                    id = "u166_l7",
                    title = "Pejalan Kaki dan Tersesat",
                    subtitle = "Kosakata 路人, 迷路, 单独",
                    grammarNote = "Latihan percakapan sehari-hari untuk 路人, 迷路, 单独.",
                    newWords = listOf(
                        Word("w166_18", "路人", "lùrén", "Pejalan kaki", "Kosakata", "我在这里迷路了。", "Wǒ zài zhèlǐ mílùle.", "Saya tersesat di sini."),
                        Word("w166_19", "迷路", "mílù", "Tersesat", "Kosakata", "我问了路边的路人。", "Wǒ wèn le lùbiān de lùrén.", "Saya bertanya kepada pejalan kaki di pinggir jalan."),
                        Word("w166_20", "单独", "dāndú", "Sendirian / terpisah", "Kosakata", "我问了路边的路人。", "Wǒ wèn le lùbiān de lùrén.", "Saya bertanya kepada pejalan kaki di pinggir jalan.")
                    ),
                    exercises = bab166Stage7Part1Exercises,
                    exercisesPart1 = bab166Stage7Part1Exercises,
                    exercisesPart2 = bab166Stage7Part2Exercises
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
                PathNode("u167_n1", "Berjalan Kaki dan Langkah Lanjut", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u167_l1"),
                PathNode("u167_n2", "Kendaraan dan Mengemudi", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u167_l2"),
                PathNode("u167_n3", "Kereta Api dan Rel", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u167_l3"),
                PathNode("u167_n4", "Penerbangan dan Pilot", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u167_l4"),
                PathNode("u167_n5", "Rute dan Jalur Perjalanan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u167_l5"),
                PathNode("u167_n6", "Biro Perjalanan dan Berjaga-jaga", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u167_l6"),
                PathNode("u167_n7", "Pengangkutan dan Input Data", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u167_l7"),
                PathNode("u167_n8", "Kuis Cerita Bab 167", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u167_l1"),
                PathNode("u167_n9", "Review & Checkpoint Bab 167", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u167_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u167_l1",
                    title = "Berjalan Kaki dan Langkah Lanjut",
                    subtitle = "Kosakata 步行, 行走, 进一步",
                    grammarNote = "Latihan percakapan sehari-hari untuk 步行, 行走, 进一步.",
                    newWords = listOf(
                        Word("w167_1", "步行", "bùxíng", "Berjalan kaki", "Kosakata", "我步行去学校。", "Wǒ bùxíng qù xuéxiào.", "Saya berjalan kaki ke sekolah."),
                        Word("w167_2", "行走", "xíngzǒu", "Berjalan", "Kosakata", "我们可以进一步谈一下。", "Wǒmen kěyǐ jìnyíbù tán yíxià.", "Kita bisa membicarakannya lebih lanjut."),
                        Word("w167_3", "进一步", "jìnyíbù", "Lebih lanjut", "Kosakata", "我们可以进一步谈一下。", "Wǒmen kěyǐ jìnyíbù tán yíxià.", "Kita bisa membicarakannya lebih lanjut.")
                    ),
                    exercises = bab167Stage1Part1Exercises,
                    exercisesPart1 = bab167Stage1Part1Exercises,
                    exercisesPart2 = bab167Stage1Part2Exercises
                ),
                Lesson(
                    id = "u167_l2",
                    title = "Kendaraan dan Mengemudi",
                    subtitle = "Kosakata 车辆, 车主, 驾驶",
                    grammarNote = "Latihan percakapan sehari-hari untuk 车辆, 车主, 驾驶.",
                    newWords = listOf(
                        Word("w167_4", "车辆", "chēliàng", "Kendaraan", "Kosakata", "路上车辆很多。", "Lùshang chēliàng hěn duō.", "Di jalan kendaraannya sangat banyak."),
                        Word("w167_5", "车主", "chēzhǔ", "Pemilik kendaraan", "Kosakata", "请这辆车的车主过来。", "Qǐng zhèliàng chē de chēzhǔ guòlái.", "Dimohon pemilik kendaraan ini datang kemari."),
                        Word("w167_6", "驾驶", "jiàshǐ", "Mengemudi", "Kosakata", "请这辆车的车主过来。", "Qǐng zhèliàng chē de chēzhǔ guòlái.", "Dimohon pemilik kendaraan ini datang kemari.")
                    ),
                    exercises = bab167Stage2Part1Exercises,
                    exercisesPart1 = bab167Stage2Part1Exercises,
                    exercisesPart2 = bab167Stage2Part2Exercises
                ),
                Lesson(
                    id = "u167_l3",
                    title = "Kereta Api dan Rel",
                    subtitle = "Kosakata 列车, 铁路, 行驶",
                    grammarNote = "Latihan percakapan sehari-hari untuk 列车, 铁路, 行驶.",
                    newWords = listOf(
                        Word("w167_7", "列车", "lièchē", "Kereta api", "Kosakata", "列车马上就开。", "Lièchē mǎshàng jiù kāi.", "Kereta api akan segera berangkat."),
                        Word("w167_8", "铁路", "tiělù", "Rel kereta api", "Kosakata", "汽车在大路上慢慢行驶。", "Qìchē zài dàlù shàng mànmàn xíngshǐ.", "Mobil melaju perlahan di jalan raya."),
                        Word("w167_9", "行驶", "xíngshǐ", "Melaju / berkendara", "Kosakata", "汽车在大路上慢慢行驶。", "Qìchē zài dàlù shàng mànmàn xíngshǐ.", "Mobil melaju perlahan di jalan raya.")
                    ),
                    exercises = bab167Stage3Part1Exercises,
                    exercisesPart1 = bab167Stage3Part1Exercises,
                    exercisesPart2 = bab167Stage3Part2Exercises
                ),
                Lesson(
                    id = "u167_l4",
                    title = "Penerbangan dan Pilot",
                    subtitle = "Kosakata 飞行, 飞行员",
                    grammarNote = "Latihan percakapan sehari-hari untuk 飞行, 飞行员.",
                    newWords = listOf(
                        Word("w167_10", "飞行", "fēixíng", "Terbang / penerbangan", "Kosakata", "哥哥是一名飞行员。", "Gēge shì yìmíng fēixíngyuán.", "Kakak laki-laki adalah seorang pilot."),
                        Word("w167_11", "飞行员", "fēixíngyuán", "Pilot", "Kosakata", "这次飞行需要三个小时。", "Zhècì fēixíng xūyào sāngè xiǎoshí.", "Penerbangan kali ini membutuhkan tiga jam.")
                    ),
                    exercises = bab167Stage4Part1Exercises,
                    exercisesPart1 = bab167Stage4Part1Exercises,
                    exercisesPart2 = bab167Stage4Part2Exercises
                ),
                Lesson(
                    id = "u167_l5",
                    title = "Rute dan Jalur Perjalanan",
                    subtitle = "Kosakata 路线, 线路, 行程",
                    grammarNote = "Latihan percakapan sehari-hari untuk 路线, 线路, 行程.",
                    newWords = listOf(
                        Word("w167_12", "路线", "lùxiàn", "Rute / jalur", "Kosakata", "这条路线很近。", "Zhètiáo lùxiàn hěn jìn.", "Rute ini sangat dekat."),
                        Word("w167_13", "线路", "xiànlù", "Jalur / lintasan", "Kosakata", "我们换一条地铁线路吧。", "Wǒmen huàn yìtiáo dìtiě xiànlù ba.", "Mari kita ganti ke jalur kereta bawah tanah lain."),
                        Word("w167_14", "行程", "xíngchéng", "Jadwal perjalanan", "Kosakata", "我们换一条地铁线路吧。", "Wǒmen huàn yìtiáo dìtiě xiànlù ba.", "Mari kita ganti ke jalur kereta bawah tanah lain.")
                    ),
                    exercises = bab167Stage5Part1Exercises,
                    exercisesPart1 = bab167Stage5Part1Exercises,
                    exercisesPart2 = bab167Stage5Part2Exercises
                ),
                Lesson(
                    id = "u167_l6",
                    title = "Biro Perjalanan dan Berjaga-jaga",
                    subtitle = "Kosakata 旅行社, 在线, 万一",
                    grammarNote = "Latihan percakapan sehari-hari untuk 旅行社, 在线, 万一.",
                    newWords = listOf(
                        Word("w167_15", "旅行社", "lǚxíngshè", "Biro perjalanan", "Kosakata", "他在旅行社工作。", "Tā zài lǚxíngshè gōngzuò.", "Dia bekerja di biro perjalanan."),
                        Word("w167_16", "在线", "zàixiàn", "Daring / online", "Kosakata", "带伞吧，万一下雨呢。", "Dài sǎn ba, wànyī xiàyǔ ne.", "Bawalah payung, kalau-kalau nanti hujan."),
                        Word("w167_17", "万一", "wànyī", "Kalau-kalau / berjaga-jaga", "Kosakata", "带伞吧，万一下雨呢。", "Dài sǎn ba, wànyī xiàyǔ ne.", "Bawalah payung, kalau-kalau nanti hujan.")
                    ),
                    exercises = bab167Stage6Part1Exercises,
                    exercisesPart1 = bab167Stage6Part1Exercises,
                    exercisesPart2 = bab167Stage6Part2Exercises
                ),
                Lesson(
                    id = "u167_l7",
                    title = "Pengangkutan dan Input Data",
                    subtitle = "Kosakata 运, 运输, 输入",
                    grammarNote = "Latihan percakapan sehari-hari untuk 运, 运输, 输入.",
                    newWords = listOf(
                        Word("w167_18", "运", "yùn", "Mengangkut", "Kosakata", "请输入你的名字。", "Qǐng shūrù nǐ de míngzi.", "Silakan masukkan nama kamu."),
                        Word("w167_19", "运输", "yùnshū", "Mengangkut / transportasi", "Kosakata", "这些水果要运到北京。", "Zhèxiē shuǐguǒ yào yùn dào Běijīng.", "Buah-buahan ini akan diangkut ke Beijing."),
                        Word("w167_20", "输入", "shūrù", "Memasukkan / input", "Kosakata", "这些水果要运到北京。", "Zhèxiē shuǐguǒ yào yùn dào Běijīng.", "Buah-buahan ini akan diangkut ke Beijing.")
                    ),
                    exercises = bab167Stage7Part1Exercises,
                    exercisesPart1 = bab167Stage7Part1Exercises,
                    exercisesPart2 = bab167Stage7Part2Exercises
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
                PathNode("u168_n1", "Hukum dan Pelanggaran", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u168_l1"),
                PathNode("u168_n2", "Pengadilan dan Kepolisian", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u168_l2"),
                PathNode("u168_n3", "Hak, Wewenang dan Keadilan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u168_l3"),
                PathNode("u168_n4", "Aturan, Pola dan Skala", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u168_l4"),
                PathNode("u168_n5", "Bertemu dan Kru Layanan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u168_l5"),
                PathNode("u168_n6", "Mendesak dan Tanpa Cara", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u168_l6"),
                PathNode("u168_n7", "Dahulu dan Perumpamaan", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u168_l7"),
                PathNode("u168_n8", "Kuis Cerita Bab 168", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u168_l1"),
                PathNode("u168_n9", "Review & Checkpoint Bab 168", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u168_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u168_l1",
                    title = "Hukum dan Pelanggaran",
                    subtitle = "Kosakata 合法, 违法, 罚",
                    grammarNote = "Latihan percakapan sehari-hari untuk 合法, 违法, 罚.",
                    newWords = listOf(
                        Word("w168_1", "合法", "héfǎ", "Sah / legal", "Kosakata", "这样做是合法的。", "Zhèyàng zuò shì héfǎde.", "Melakukan hal ini adalah sah."),
                        Word("w168_2", "违法", "wéifǎ", "Melanggar hukum", "Kosakata", "他乱停车被罚了钱。", "Tā luàn tíngchē bèi fá leqián.", "Dia didenda uang karena parkir sembarangan."),
                        Word("w168_3", "罚", "fá", "Menghukum / mendenda", "Kosakata", "他乱停车被罚了钱。", "Tā luàn tíngchē bèi fá leqián.", "Dia didenda uang karena parkir sembarangan.")
                    ),
                    exercises = bab168Stage1Part1Exercises,
                    exercisesPart1 = bab168Stage1Part1Exercises,
                    exercisesPart2 = bab168Stage1Part2Exercises
                ),
                Lesson(
                    id = "u168_l2",
                    title = "Pengadilan dan Kepolisian",
                    subtitle = "Kosakata 法院, 派出所, 报警",
                    grammarNote = "Latihan percakapan sehari-hari untuk 法院, 派出所, 报警.",
                    newWords = listOf(
                        Word("w168_4", "法院", "fǎyuàn", "Pengadilan", "Kosakata", "快打电话报警！", "Kuài dǎ diànhuà bàojǐng!", "Cepat telepon untuk melapor ke polisi!"),
                        Word("w168_5", "派出所", "pàichūsuǒ", "Kantor polisi setempat", "Kosakata", "爸爸在这家法院工作。", "Bàba zài zhèjiā fǎyuàn gōngzuò.", "Ayah bekerja di pengadilan ini."),
                        Word("w168_6", "报警", "bàojǐng", "Melapor ke polisi", "Kosakata", "爸爸在这家法院工作。", "Bàba zài zhèjiā fǎyuàn gōngzuò.", "Ayah bekerja di pengadilan ini.")
                    ),
                    exercises = bab168Stage2Part1Exercises,
                    exercisesPart1 = bab168Stage2Part1Exercises,
                    exercisesPart2 = bab168Stage2Part2Exercises
                ),
                Lesson(
                    id = "u168_l3",
                    title = "Hak, Wewenang dan Keadilan",
                    subtitle = "Kosakata 权利, 权, 公平",
                    grammarNote = "Latihan percakapan sehari-hari untuk 权利, 权, 公平.",
                    newWords = listOf(
                        Word("w168_7", "权利", "quánlì", "Hak", "Kosakata", "这非常公平。", "Zhè fēicháng gōngpíng.", "Ini sangat adil."),
                        Word("w168_8", "权", "quán", "Wewenang / hak", "Kosakata", "我没有权决定这件事。", "Wǒ méiyǒu quán juédìng zhèjiàn shì.", "Saya tidak memiliki wewenang memutuskan hal ini."),
                        Word("w168_9", "公平", "gōngpíng", "Adil", "Kosakata", "我没有权决定这件事。", "Wǒ méiyǒu quán juédìng zhèjiàn shì.", "Saya tidak memiliki wewenang memutuskan hal ini.")
                    ),
                    exercises = bab168Stage3Part1Exercises,
                    exercisesPart1 = bab168Stage3Part1Exercises,
                    exercisesPart2 = bab168Stage3Part2Exercises
                ),
                Lesson(
                    id = "u168_l4",
                    title = "Aturan, Pola dan Skala",
                    subtitle = "Kosakata 规则, 规律, 规模",
                    grammarNote = "Latihan percakapan sehari-hari untuk 规则, 规律, 规模.",
                    newWords = listOf(
                        Word("w168_10", "规则", "guīzé", "Aturan / peraturan", "Kosakata", "他生活很规律。", "Tā shēnghuó hěn guīlǜ.", "Hidupnya sangat teratur."),
                        Word("w168_11", "规律", "guīlǜ", "Pola teratur / hukum alam", "Kosakata", "玩游戏要听游戏规则。", "Wán yóuxì yào tīng yóuxì guīzé.", "Bermain gim harus mengikuti aturan permainan."),
                        Word("w168_12", "规模", "guīmó", "Skala / ukuran", "Kosakata", "玩游戏要听游戏规则。", "Wán yóuxì yào tīng yóuxì guīzé.", "Bermain gim harus mengikuti aturan permainan.")
                    ),
                    exercises = bab168Stage4Part1Exercises,
                    exercisesPart1 = bab168Stage4Part1Exercises,
                    exercisesPart2 = bab168Stage4Part2Exercises
                ),
                Lesson(
                    id = "u168_l5",
                    title = "Bertemu dan Kru Layanan",
                    subtitle = "Kosakata 乘务员, 碰见",
                    grammarNote = "Latihan percakapan sehari-hari untuk 乘务员, 碰见.",
                    newWords = listOf(
                        Word("w168_13", "乘务员", "chéngwùyuán", "Pramugara / kru", "Kosakata", "我碰见了老朋友。", "Wǒ pèngjiàn le lǎopéngyou.", "Saya kebetulan bertemu teman lama."),
                        Word("w168_14", "碰见", "pèngjiàn", "Bertemu kebetulan", "Kosakata", "今天在路上碰见了老师。", "Jīntiān zài lùshang pèngjiàn le lǎoshī.", "Hari ini di jalan saya kebetulan bertemu guru.")
                    ),
                    exercises = bab168Stage5Part1Exercises,
                    exercisesPart1 = bab168Stage5Part1Exercises,
                    exercisesPart2 = bab168Stage5Part2Exercises
                ),
                Lesson(
                    id = "u168_l6",
                    title = "Mendesak dan Tanpa Cara",
                    subtitle = "Kosakata 催, 没法儿, 反正",
                    grammarNote = "Latihan percakapan sehari-hari untuk 催, 没法儿, 反正.",
                    newWords = listOf(
                        Word("w168_15", "催", "cuī", "Mendesak / menagih", "Kosakata", "你别催我！", "Nǐ bié cuī wǒ!", "Kamu jangan mendesak saya!"),
                        Word("w168_16", "没法儿", "méifǎr", "Tidak ada cara", "Kosakata", "反正明天休息，我们晚点睡。", "Fǎnzhèng míngtiān xiūxi, wǒmen wǎndiǎn shuì.", "Bagaimanapun juga besok libur, kita tidur agak malam."),
                        Word("w168_17", "反正", "fǎnzhèng", "Bagaimanapun juga", "Kosakata", "反正明天休息，我们晚点睡。", "Fǎnzhèng míngtiān xiūxi, wǒmen wǎndiǎn shuì.", "Bagaimanapun juga besok libur, kita tidur agak malam.")
                    ),
                    exercises = bab168Stage6Part1Exercises,
                    exercisesPart1 = bab168Stage6Part1Exercises,
                    exercisesPart2 = bab168Stage6Part2Exercises
                ),
                Lesson(
                    id = "u168_l7",
                    title = "Dahulu dan Perumpamaan",
                    subtitle = "Kosakata 从前, 仿佛, 正如",
                    grammarNote = "Latihan percakapan sehari-hari untuk 从前, 仿佛, 正如.",
                    newWords = listOf(
                        Word("w168_18", "从前", "cóngqián", "Dahulu / sebelumnya", "Kosakata", "从前这里有条河。", "Cóngqián zhèlǐ yǒu tiáohé.", "Dahulu di sini ada sebuah sungai."),
                        Word("w168_19", "仿佛", "fǎngfú", "Seolah-olah", "Kosakata", "正如你说，今天真冷。", "Zhèngrú nǐ shuō, jīntiān zhēn lěng.", "Persis seperti yang kamu katakan, hari ini sungguh dingin."),
                        Word("w168_20", "正如", "zhèngrú", "Sebagaimana / persis seperti", "Kosakata", "正如你说，今天真冷。", "Zhèngrú nǐ shuō, jīntiān zhēn lěng.", "Persis seperti yang kamu katakan, hari ini sungguh dingin.")
                    ),
                    exercises = bab168Stage7Part1Exercises,
                    exercisesPart1 = bab168Stage7Part1Exercises,
                    exercisesPart2 = bab168Stage7Part2Exercises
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
                PathNode("u169_n1", "Pemerintah dan Politik", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u169_l1"),
                PathNode("u169_n2", "Rakyat dan Warga Kota", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u169_l2"),
                PathNode("u169_n3", "Reformasi dan Perbaikan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u169_l3"),
                PathNode("u169_n4", "Mengoreksi dan Merevisi", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u169_l4"),
                PathNode("u169_n5", "Pengumuman dan Berbagi", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u169_l5"),
                PathNode("u169_n6", "Hunian dan Berkah Keluarga", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u169_l6"),
                PathNode("u169_n7", "Kegiatan Dapur dan Menutup", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u169_l7"),
                PathNode("u169_n8", "Kuis Cerita Bab 169", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u169_l1"),
                PathNode("u169_n9", "Review & Checkpoint Bab 169", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u169_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u169_l1",
                    title = "Pemerintah dan Politik",
                    subtitle = "Kosakata 政府, 政治, 公务员",
                    grammarNote = "Latihan percakapan sehari-hari untuk 政府, 政治, 公务员.",
                    newWords = listOf(
                        Word("w169_1", "政府", "zhèngfǔ", "Pemerintah", "Kosakata", "哥哥是一名公务员。", "Gēge shì yìmíng gōngwùyuán.", "Kakak adalah seorang pegawai negeri sipil."),
                        Word("w169_2", "政治", "zhèngzhì", "Politik", "Kosakata", "政府为大家建了新路。", "Zhèngfǔ wèi dàjiā jiàn le xīnlù.", "Pemerintah membangun jalan baru untuk semua orang."),
                        Word("w169_3", "公务员", "gōngwùyuán", "Pegawai negeri sipil", "Kosakata", "政府为大家建了新路。", "Zhèngfǔ wèi dàjiā jiàn le xīnlù.", "Pemerintah membangun jalan baru untuk semua orang.")
                    ),
                    exercises = bab169Stage1Part1Exercises,
                    exercisesPart1 = bab169Stage1Part1Exercises,
                    exercisesPart2 = bab169Stage1Part2Exercises
                ),
                Lesson(
                    id = "u169_l2",
                    title = "Rakyat dan Warga Kota",
                    subtitle = "Kosakata 人民, 市民, 大众",
                    grammarNote = "Latihan percakapan sehari-hari untuk 人民, 市民, 大众.",
                    newWords = listOf(
                        Word("w169_4", "人民", "rénmín", "Rakyat", "Kosakata", "这里的人民很热情。", "Zhèlǐ de rénmín hěnrèqíng.", "Rakyat di sini sangat ramah."),
                        Word("w169_5", "市民", "shìmín", "Warga kota", "Kosakata", "这首歌很受大众欢迎。", "Zhèshǒu gē hěn shòu dàzhòng huānyíng.", "Lagu ini sangat disukai masyarakat umum."),
                        Word("w169_6", "大众", "dàzhòng", "Masyarakat umum / publik", "Kosakata", "这首歌很受大众欢迎。", "Zhèshǒu gē hěn shòu dàzhòng huānyíng.", "Lagu ini sangat disukai masyarakat umum.")
                    ),
                    exercises = bab169Stage2Part1Exercises,
                    exercisesPart1 = bab169Stage2Part1Exercises,
                    exercisesPart2 = bab169Stage2Part2Exercises
                ),
                Lesson(
                    id = "u169_l3",
                    title = "Reformasi dan Perbaikan",
                    subtitle = "Kosakata 改革, 改进, 改善",
                    grammarNote = "Latihan percakapan sehari-hari untuk 改革, 改进, 改善.",
                    newWords = listOf(
                        Word("w169_7", "改革", "gǎigé", "Reformasi / pembaruan", "Kosakata", "我们要改进方法。", "Wǒmen yào gǎijìn fāngfǎ.", "Kita harus menyempurnakan metode."),
                        Word("w169_8", "改进", "gǎijìn", "Menyempurnakan", "Kosakata", "学校开始了新的教育改革。", "Xuéxiào kāishǐ le xīnde jiàoyù gǎigé.", "Sekolah memulai reformasi pendidikan yang baru."),
                        Word("w169_9", "改善", "gǎishàn", "Memperbaiki kondisi", "Kosakata", "学校开始了新的教育改革。", "Xuéxiào kāishǐ le xīnde jiàoyù gǎigé.", "Sekolah memulai reformasi pendidikan yang baru.")
                    ),
                    exercises = bab169Stage3Part1Exercises,
                    exercisesPart1 = bab169Stage3Part1Exercises,
                    exercisesPart2 = bab169Stage3Part2Exercises
                ),
                Lesson(
                    id = "u169_l4",
                    title = "Mengoreksi dan Merevisi",
                    subtitle = "Kosakata 改正, 修改",
                    grammarNote = "Latihan percakapan sehari-hari untuk 改正, 修改.",
                    newWords = listOf(
                        Word("w169_10", "改正", "gǎizhèng", "Mengoreksi / membetulkan", "Kosakata", "请改正这个错误。", "Qǐng gǎizhèng zhège cuòwù.", "Silakan betulkan kesalahan ini."),
                        Word("w169_11", "修改", "xiūgǎi", "Mengubah / merevisi", "Kosakata", "知道错了就要马上改正。", "Zhīdào cuòle jiù yào mǎshàng gǎizhèng.", "Jika tahu salah harus segera dibetulkan.")
                    ),
                    exercises = bab169Stage4Part1Exercises,
                    exercisesPart1 = bab169Stage4Part1Exercises,
                    exercisesPart2 = bab169Stage4Part2Exercises
                ),
                Lesson(
                    id = "u169_l5",
                    title = "Pengumuman dan Berbagi",
                    subtitle = "Kosakata 公布, 共享, 即将",
                    grammarNote = "Latihan percakapan sehari-hari untuk 公布, 共享, 即将.",
                    newWords = listOf(
                        Word("w169_12", "公布", "gōngbù", "Mengumumkan resmi", "Kosakata", "成绩明天公布。", "Chéngjì míngtiān gōngbù.", "Nilai akan diumumkan besok."),
                        Word("w169_13", "共享", "gòngxiǎng", "Berbagi bersama", "Kosakata", "我们可以共享这些学习资料。", "Wǒmen kěyǐ gòngxiǎng zhèxiē xuéxí zīliào.", "Kita bisa berbagi bersama materi belajar ini."),
                        Word("w169_14", "即将", "jíjiāng", "Akan segera", "Kosakata", "我们可以共享这些学习资料。", "Wǒmen kěyǐ gòngxiǎng zhèxiē xuéxí zīliào.", "Kita bisa berbagi bersama materi belajar ini.")
                    ),
                    exercises = bab169Stage5Part1Exercises,
                    exercisesPart1 = bab169Stage5Part1Exercises,
                    exercisesPart2 = bab169Stage5Part2Exercises
                ),
                Lesson(
                    id = "u169_l6",
                    title = "Hunian dan Berkah Keluarga",
                    subtitle = "Kosakata 公寓, 老公, 福",
                    grammarNote = "Latihan percakapan sehari-hari untuk 公寓, 老公, 福.",
                    newWords = listOf(
                        Word("w169_15", "公寓", "gōngyù", "Apartemen", "Kosakata", "我住在公寓里。", "Wǒ zhù zài gōngyùlǐ.", "Saya tinggal di dalam apartemen."),
                        Word("w169_16", "老公", "lǎogōng", "Suami", "Kosakata", "祝你们一家人都有福。", "Zhù nǐmen yìjiā rén dōuyǒu fú.", "Semoga seluruh keluarga kalian mendapat berkah."),
                        Word("w169_17", "福", "fú", "Berkah / keberuntungan", "Kosakata", "祝你们一家人都有福。", "Zhù nǐmen yìjiā rén dōuyǒu fú.", "Semoga seluruh keluarga kalian mendapat berkah.")
                    ),
                    exercises = bab169Stage6Part1Exercises,
                    exercisesPart1 = bab169Stage6Part1Exercises,
                    exercisesPart2 = bab169Stage6Part2Exercises
                ),
                Lesson(
                    id = "u169_l7",
                    title = "Kegiatan Dapur dan Menutup",
                    subtitle = "Kosakata 番茄, 切, 盖",
                    grammarNote = "Latihan percakapan sehari-hari untuk 番茄, 切, 盖.",
                    newWords = listOf(
                        Word("w169_18", "番茄", "fānqié", "Tomat", "Kosakata", "我爱吃番茄。", "Wǒ ài chī fānqié.", "Saya suka makan tomat."),
                        Word("w169_19", "切", "qiē", "Memotong", "Kosakata", "妈妈正在厨房里切番茄。", "Māma zhèngzài chúfáng lǐ qiē fānqié.", "Ibu sedang memotong tomat di dapur."),
                        Word("w169_20", "盖", "gài", "Tutup / menutup / membangun", "Kosakata", "妈妈正在厨房里切番茄。", "Māma zhèngzài chúfáng lǐ qiē fānqié.", "Ibu sedang memotong tomat di dapur.")
                    ),
                    exercises = bab169Stage7Part1Exercises,
                    exercisesPart1 = bab169Stage7Part1Exercises,
                    exercisesPart2 = bab169Stage7Part2Exercises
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
                PathNode("u170_n1", "Buku dan Penerbitan", Color(0xFF1D4ED8), NodeIconType.CAP, isCompleted = false, lessonId = "u170_l1"),
                PathNode("u170_n2", "Media dan Siaran Langsung", Color(0xFF1D4ED8), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u170_l2"),
                PathNode("u170_n3", "Menyebarkan dan Mengunggah", Color(0xFF1D4ED8), NodeIconType.CAP, isCompleted = false, lessonId = "u170_l3"),
                PathNode("u170_n4", "Luas dan Menonjol", Color(0xFF1D4ED8), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u170_l4"),
                PathNode("u170_n5", "Menghadiri dan Pameran", Color(0xFF1D4ED8), NodeIconType.CAP, isCompleted = false, lessonId = "u170_l5"),
                PathNode("u170_n6", "Melampaui dan Mengundurkan Diri", Color(0xFF1D4ED8), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u170_l6"),
                PathNode("u170_n7", "Segera dan Saat Ini", Color(0xFF1D4ED8), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u170_l7"),
                PathNode("u170_n8", "Kuis Cerita Bab 170", Color(0xFF1D4ED8), NodeIconType.BOOK, isCompleted = false, lessonId = "u170_l1"),
                PathNode("u170_n9", "Review & Checkpoint Bab 170", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u170_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u170_l1",
                    title = "Buku dan Penerbitan",
                    subtitle = "Kosakata 图书, 书架, 出版",
                    grammarNote = "Latihan percakapan sehari-hari untuk 图书, 书架, 出版.",
                    newWords = listOf(
                        Word("w170_1", "图书", "túshū", "Buku", "Kosakata", "书架上有很多书。", "Shūjià shàng yǒu hěnduōshū.", "Di atas rak buku ada banyak buku."),
                        Word("w170_2", "书架", "shūjià", "Rak buku", "Kosakata", "图书馆里有很多中文图书。", "Túshūguǎn lǐ yǒu hěnduō Zhōngwén túshū.", "Di perpustakaan ada banyak buku berbahasa Mandarin."),
                        Word("w170_3", "出版", "chūbǎn", "Menerbitkan", "Kosakata", "图书馆里有很多中文图书。", "Túshūguǎn lǐ yǒu hěnduō Zhōngwén túshū.", "Di perpustakaan ada banyak buku berbahasa Mandarin.")
                    ),
                    exercises = bab170Stage1Part1Exercises,
                    exercisesPart1 = bab170Stage1Part1Exercises,
                    exercisesPart2 = bab170Stage1Part2Exercises
                ),
                Lesson(
                    id = "u170_l2",
                    title = "Media dan Siaran Langsung",
                    subtitle = "Kosakata 媒体, 直播, 预报",
                    grammarNote = "Latihan percakapan sehari-hari untuk 媒体, 直播, 预报.",
                    newWords = listOf(
                        Word("w170_4", "媒体", "méitǐ", "Media", "Kosakata", "我在看直播。", "Wǒ zài kàn zhíbō.", "Saya sedang menonton siaran langsung."),
                        Word("w170_5", "直播", "zhíbō", "Siaran langsung", "Kosakata", "很多媒体都来报道这件事。", "Hěnduō méitǐ dōu lái bàodào zhèjiànshì.", "Banyak media datang meliput peristiwa ini."),
                        Word("w170_6", "预报", "yùbào", "Meramalkan / prakiraan", "Kosakata", "很多媒体都来报道这件事。", "Hěnduō méitǐ dōu lái bàodào zhèjiànshì.", "Banyak media datang meliput peristiwa ini.")
                    ),
                    exercises = bab170Stage2Part1Exercises,
                    exercisesPart1 = bab170Stage2Part1Exercises,
                    exercisesPart2 = bab170Stage2Part2Exercises
                ),
                Lesson(
                    id = "u170_l3",
                    title = "Menyebarkan dan Mengunggah",
                    subtitle = "Kosakata 传, 传播, 上传",
                    grammarNote = "Latihan percakapan sehari-hari untuk 传, 传播, 上传.",
                    newWords = listOf(
                        Word("w170_7", "传", "chuán", "Meneruskan / menyebarkan", "Kosakata", "我上传了照片。", "Wǒ shàngchuán le zhàopiàn.", "Saya sudah mengunggah foto."),
                        Word("w170_8", "传播", "chuánbō", "Menyebarkan / menyiarkan", "Kosakata", "我们想传播美好的文化。", "Wǒmen xiǎng chuánbō měihǎo de wénhuà.", "Kami ingin menyebarkan budaya yang indah."),
                        Word("w170_9", "上传", "shàngchuán", "Mengunggah", "Kosakata", "我们想传播美好的文化。", "Wǒmen xiǎng chuánbō měihǎo de wénhuà.", "Kami ingin menyebarkan budaya yang indah.")
                    ),
                    exercises = bab170Stage3Part1Exercises,
                    exercisesPart1 = bab170Stage3Part1Exercises,
                    exercisesPart2 = bab170Stage3Part2Exercises
                ),
                Lesson(
                    id = "u170_l4",
                    title = "Luas dan Menonjol",
                    subtitle = "Kosakata 广, 广大, 突出",
                    grammarNote = "Latihan percakapan sehari-hari untuk 广, 广大, 突出.",
                    newWords = listOf(
                        Word("w170_10", "广", "guǎng", "Luas", "Kosakata", "他的成绩很突出。", "Tā de chéngjì hěntūchū.", "Prestasinya sangat menonjol."),
                        Word("w170_11", "广大", "guǎngdà", "Luas / sangat banyak", "Kosakata", "这个节目受到广大观众喜欢。", "Zhège jiémù shòudào guǎngdà guānzhòng xǐhuan.", "Acara ini disukai oleh penonton yang luas."),
                        Word("w170_12", "突出", "tūchū", "Menonjol / luar biasa", "Kosakata", "这个节目受到广大观众喜欢。", "Zhège jiémù shòudào guǎngdà guānzhòng xǐhuan.", "Acara ini disukai oleh penonton yang luas.")
                    ),
                    exercises = bab170Stage4Part1Exercises,
                    exercisesPart1 = bab170Stage4Part1Exercises,
                    exercisesPart2 = bab170Stage4Part2Exercises
                ),
                Lesson(
                    id = "u170_l5",
                    title = "Menghadiri dan Pameran",
                    subtitle = "Kosakata 出席, 展出, 志愿者",
                    grammarNote = "Latihan percakapan sehari-hari untuk 出席, 展出, 志愿者.",
                    newWords = listOf(
                        Word("w170_13", "出席", "chūxí", "Menghadiri", "Kosakata", "他是一名志愿者。", "Tā shì yìmíng zhìyuànzhě.", "Dia adalah seorang sukarelawan."),
                        Word("w170_14", "展出", "zhǎnchū", "Memamerkan", "Kosakata", "这里展出了很多漂亮的画。", "Zhèlǐ zhǎnchū le hěnduō piàoliang dehuà.", "Di sini dipamerkan banyak lukisan yang indah."),
                        Word("w170_15", "志愿者", "zhìyuànzhě", "Sukarelawan", "Kosakata", "这里展出了很多漂亮的画。", "Zhèlǐ zhǎnchū le hěnduō piàoliang dehuà.", "Di sini dipamerkan banyak lukisan yang indah.")
                    ),
                    exercises = bab170Stage5Part1Exercises,
                    exercisesPart1 = bab170Stage5Part1Exercises,
                    exercisesPart2 = bab170Stage5Part2Exercises
                ),
                Lesson(
                    id = "u170_l6",
                    title = "Melampaui dan Mengundurkan Diri",
                    subtitle = "Kosakata 超出, 退出, 付出",
                    grammarNote = "Latihan percakapan sehari-hari untuk 超出, 退出, 付出.",
                    newWords = listOf(
                        Word("w170_16", "超出", "chāochū", "Melampaui / melebihi", "Kosakata", "他决定退出比赛。", "Tā juédìng tuìchū bǐsài.", "Dia memutuskan mundur dari lomba."),
                        Word("w170_17", "退出", "tuìchū", "Keluar / mengundurkan diri", "Kosakata", "今天来的人超出了计划。", "Jīntiān lái derén chāochū le jìhuà.", "Orang yang datang hari ini melebihi rencana."),
                        Word("w170_18", "付出", "fùchū", "Mencurahkan / mengorbankan", "Kosakata", "今天来的人超出了计划。", "Jīntiān lái derén chāochū le jìhuà.", "Orang yang datang hari ini melebihi rencana.")
                    ),
                    exercises = bab170Stage6Part1Exercises,
                    exercisesPart1 = bab170Stage6Part1Exercises,
                    exercisesPart2 = bab170Stage6Part2Exercises
                ),
                Lesson(
                    id = "u170_l7",
                    title = "Segera dan Saat Ini",
                    subtitle = "Kosakata 立即, 本",
                    grammarNote = "Latihan percakapan sehari-hari untuk 立即, 本.",
                    newWords = listOf(
                        Word("w170_19", "立即", "lìjí", "Segera / langsung", "Kosakata", "请你立即过来。", "Qǐng nǐ lìjí guòlái.", "Tolong kamu segera kemari."),
                        Word("w170_20", "本", "běn", "Ini / saat ini / aslinya", "Kosakata", "听到消息后我立即回去。", "Tīngdào xiāoxi hòu wǒ lìjí huíqù.", "Setelah mendengar kabar saya segera pulang.")
                    ),
                    exercises = bab170Stage7Part1Exercises,
                    exercisesPart1 = bab170Stage7Part1Exercises,
                    exercisesPart2 = bab170Stage7Part2Exercises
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
                PathNode("u171_n1", "Perangkat Keras dan Lunak", Color(0xFF0369A1), NodeIconType.CAP, isCompleted = false, lessonId = "u171_l1"),
                PathNode("u171_n2", "Layar dan Papan Ketik", Color(0xFF0369A1), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u171_l2"),
                PathNode("u171_n3", "Jaringan, Data dan Unduh", Color(0xFF0369A1), NodeIconType.CAP, isCompleted = false, lessonId = "u171_l3"),
                PathNode("u171_n4", "Teknologi Tinggi dan Cerdas", Color(0xFF0369A1), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u171_l4"),
                PathNode("u171_n5", "Keahlian dan Kerajinan Tangan", Color(0xFF0369A1), NodeIconType.CAP, isCompleted = false, lessonId = "u171_l5"),
                PathNode("u171_n6", "Pekerja dan Surat", Color(0xFF0369A1), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u171_l6"),
                PathNode("u171_n7", "Kabar dan Perubahan", Color(0xFF0369A1), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u171_l7"),
                PathNode("u171_n8", "Kuis Cerita Bab 171", Color(0xFF0369A1), NodeIconType.BOOK, isCompleted = false, lessonId = "u171_l1"),
                PathNode("u171_n9", "Review & Checkpoint Bab 171", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u171_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u171_l1",
                    title = "Perangkat Keras dan Lunak",
                    subtitle = "Kosakata 硬件, 软件, 程序",
                    grammarNote = "Latihan percakapan sehari-hari untuk 硬件, 软件, 程序.",
                    newWords = listOf(
                        Word("w171_1", "硬件", "yìngjiàn", "Perangkat keras", "Kosakata", "这个软件很好用。", "Zhège ruǎnjiàn hěn hǎoyòng.", "Perangkat lunak ini sangat enak dipakai."),
                        Word("w171_2", "软件", "ruǎnjiàn", "Perangkat lunak", "Kosakata", "这台电脑的硬件非常好。", "Zhètái diànnǎo de yìngjiàn fēicháng hǎo.", "Perangkat keras komputer ini sangat bagus."),
                        Word("w171_3", "程序", "chéngxù", "Program / prosedur", "Kosakata", "这台电脑的硬件非常好。", "Zhètái diànnǎo de yìngjiàn fēicháng hǎo.", "Perangkat keras komputer ini sangat bagus.")
                    ),
                    exercises = bab171Stage1Part1Exercises,
                    exercisesPart1 = bab171Stage1Part1Exercises,
                    exercisesPart2 = bab171Stage1Part2Exercises
                ),
                Lesson(
                    id = "u171_l2",
                    title = "Layar dan Papan Ketik",
                    subtitle = "Kosakata 屏幕, 键盘, 键",
                    grammarNote = "Latihan percakapan sehari-hari untuk 屏幕, 键盘, 键.",
                    newWords = listOf(
                        Word("w171_4", "屏幕", "píngmù", "Layar", "Kosakata", "这个屏幕很大。", "Zhège píngmù hěn dà.", "Layar ini sangat besar."),
                        Word("w171_5", "键盘", "jiànpán", "Papan ketik / keyboard", "Kosakata", "请按键盘上这个键。", "Qǐng àn jiànpán shàng zhège jiàn.", "Silakan tekan tombol ini di papan ketik."),
                        Word("w171_6", "键", "jiàn", "Tombol", "Kosakata", "请按键盘上这个键。", "Qǐng àn jiànpán shàng zhège jiàn.", "Silakan tekan tombol ini di papan ketik.")
                    ),
                    exercises = bab171Stage2Part1Exercises,
                    exercisesPart1 = bab171Stage2Part1Exercises,
                    exercisesPart2 = bab171Stage2Part2Exercises
                ),
                Lesson(
                    id = "u171_l3",
                    title = "Jaringan, Data dan Unduh",
                    subtitle = "Kosakata 网络, 数据, 下载",
                    grammarNote = "Latihan percakapan sehari-hari untuk 网络, 数据, 下载.",
                    newWords = listOf(
                        Word("w171_7", "网络", "wǎngluò", "Jaringan / internet", "Kosakata", "这里网络很快。", "Zhèlǐ wǎngluò hěn kuài.", "Jaringan internet di sini sangat cepat."),
                        Word("w171_8", "数据", "shùjù", "Data", "Kosakata", "这些数据对我们很重要。", "Zhèxiē shùjù duì wǒmen hěn zhòngyào.", "Data-data ini sangat penting bagi kita."),
                        Word("w171_9", "下载", "xiàzài", "Mengunduh", "Kosakata", "这些数据对我们很重要。", "Zhèxiē shùjù duì wǒmen hěn zhòngyào.", "Data-data ini sangat penting bagi kita.")
                    ),
                    exercises = bab171Stage3Part1Exercises,
                    exercisesPart1 = bab171Stage3Part1Exercises,
                    exercisesPart2 = bab171Stage3Part2Exercises
                ),
                Lesson(
                    id = "u171_l4",
                    title = "Teknologi Tinggi dan Cerdas",
                    subtitle = "Kosakata 高科技, 智能",
                    grammarNote = "Latihan percakapan sehari-hari untuk 高科技, 智能.",
                    newWords = listOf(
                        Word("w171_10", "高科技", "gāokējì", "Teknologi tinggi", "Kosakata", "我用智能手机。", "Wǒ yòng zhìnéng shǒujī.", "Saya memakai ponsel pintar."),
                        Word("w171_11", "智能", "zhìnéng", "Cerdas / pintar", "Kosakata", "现在很多东西都非常智能。", "Xiànzài hěnduō dōngxi dōu fēicháng zhìnéng.", "Sekarang banyak benda yang sangat cerdas.")
                    ),
                    exercises = bab171Stage4Part1Exercises,
                    exercisesPart1 = bab171Stage4Part1Exercises,
                    exercisesPart2 = bab171Stage4Part2Exercises
                ),
                Lesson(
                    id = "u171_l5",
                    title = "Keahlian dan Kerajinan Tangan",
                    subtitle = "Kosakata 技能, 工艺, 手工",
                    grammarNote = "Latihan percakapan sehari-hari untuk 技能, 工艺, 手工.",
                    newWords = listOf(
                        Word("w171_12", "技能", "jìnéng", "Keahlian / keterampilan", "Kosakata", "这是手工做的。", "Zhè shì shǒugōng zuòde.", "Ini adalah buatan tangan."),
                        Word("w171_13", "工艺", "gōngyì", "Kerajinan / teknologi pengerjaan", "Kosakata", "这个杯子的工艺非常好。", "Zhège bēizi de gōngyì fēicháng hǎo.", "Pengerjaan gelas ini sangat bagus."),
                        Word("w171_14", "手工", "shǒugōng", "Buatan tangan / manual", "Kosakata", "这个杯子的工艺非常好。", "Zhège bēizi de gōngyì fēicháng hǎo.", "Pengerjaan gelas ini sangat bagus.")
                    ),
                    exercises = bab171Stage5Part1Exercises,
                    exercisesPart1 = bab171Stage5Part1Exercises,
                    exercisesPart2 = bab171Stage5Part2Exercises
                ),
                Lesson(
                    id = "u171_l6",
                    title = "Pekerja dan Surat",
                    subtitle = "Kosakata 职工, 信封, 软",
                    grammarNote = "Latihan percakapan sehari-hari untuk 职工, 信封, 软.",
                    newWords = listOf(
                        Word("w171_15", "职工", "zhígōng", "Karyawan / pekerja", "Kosakata", "这个面包很软。", "Zhège miànbāo hěn ruǎn.", "Roti ini sangat lembut."),
                        Word("w171_16", "信封", "xìnfēng", "Amplop", "Kosakata", "这家工厂有很多职工。", "Zhèjiā gōngchǎng yǒu hěnduō zhígōng.", "Pabrik ini memiliki banyak pekerja."),
                        Word("w171_17", "软", "ruǎn", "Lembut / empuk", "Kosakata", "这家工厂有很多职工。", "Zhèjiā gōngchǎng yǒu hěnduō zhígōng.", "Pabrik ini memiliki banyak pekerja.")
                    ),
                    exercises = bab171Stage6Part1Exercises,
                    exercisesPart1 = bab171Stage6Part1Exercises,
                    exercisesPart2 = bab171Stage6Part2Exercises
                ),
                Lesson(
                    id = "u171_l7",
                    title = "Kabar dan Perubahan",
                    subtitle = "Kosakata 据说, 渐渐, 疯狂",
                    grammarNote = "Latihan percakapan sehari-hari untuk 据说, 渐渐, 疯狂.",
                    newWords = listOf(
                        Word("w171_18", "据说", "jùshuō", "Kabarnya / konon", "Kosakata", "天气渐渐暖和了。", "Tiānqì jiànjiàn nuǎnhuo le.", "Cuaca perlahan-lahan menjadi hangat."),
                        Word("w171_19", "渐渐", "jiànjiàn", "Perlahan-lahan / berangsur", "Kosakata", "大家喜欢这首歌都疯狂了。", "Dàjiā xǐhuan zhèshǒugē dōu fēngkuáng le.", "Semua orang sampai heboh menyukai lagu ini."),
                        Word("w171_20", "疯狂", "fēngkuáng", "Gila / heboh", "Kosakata", "大家喜欢这首歌都疯狂了。", "Dàjiā xǐhuan zhèshǒugē dōu fēngkuáng le.", "Semua orang sampai heboh menyukai lagu ini.")
                    ),
                    exercises = bab171Stage7Part1Exercises,
                    exercisesPart1 = bab171Stage7Part1Exercises,
                    exercisesPart2 = bab171Stage7Part2Exercises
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
                PathNode("u172_n1", "Berkomunikasi dan Menghubungi", Color(0xFF0E7490), NodeIconType.CAP, isCompleted = false, lessonId = "u172_l1"),
                PathNode("u172_n2", "Pesan dan Menyampaikan", Color(0xFF0E7490), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u172_l2"),
                PathNode("u172_n3", "Meneruskan dan Menyerahkan", Color(0xFF0E7490), NodeIconType.CAP, isCompleted = false, lessonId = "u172_l3"),
                PathNode("u172_n4", "Pidato dan Acara Penutupan", Color(0xFF0E7490), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u172_l4"),
                PathNode("u172_n5", "Modernisasi dan Zaman Modern", Color(0xFF0E7490), NodeIconType.CAP, isCompleted = false, lessonId = "u172_l5"),
                PathNode("u172_n6", "Bersatu dan Pola Kerja", Color(0xFF0E7490), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u172_l6"),
                PathNode("u172_n7", "Pendaftaran Medis dan Hampir", Color(0xFF0E7490), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u172_l7"),
                PathNode("u172_n8", "Kuis Cerita Bab 172", Color(0xFF0E7490), NodeIconType.BOOK, isCompleted = false, lessonId = "u172_l1"),
                PathNode("u172_n9", "Review & Checkpoint Bab 172", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u172_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u172_l1",
                    title = "Berkomunikasi dan Menghubungi",
                    subtitle = "Kosakata 沟通, 接触, 双方",
                    grammarNote = "Latihan percakapan sehari-hari untuk 沟通, 接触, 双方.",
                    newWords = listOf(
                        Word("w172_1", "沟通", "gōutōng", "Berkomunikasi", "Kosakata", "我们要多沟通。", "Wǒmen yào duō gōutōng.", "Kita harus banyak berkomunikasi."),
                        Word("w172_2", "接触", "jiēchù", "Menghubungi / berinteraksi", "Kosakata", "我以前没接触过这个。", "Wǒ yǐqián méi jiēchù guo zhège.", "Saya sebelumnya belum pernah bersentuhan dengan ini."),
                        Word("w172_3", "双方", "shuāngfāng", "Kedua belah pihak", "Kosakata", "我以前没接触过这个。", "Wǒ yǐqián méi jiēchù guo zhège.", "Saya sebelumnya belum pernah bersentuhan dengan ini.")
                    ),
                    exercises = bab172Stage1Part1Exercises,
                    exercisesPart1 = bab172Stage1Part1Exercises,
                    exercisesPart2 = bab172Stage1Part2Exercises
                ),
                Lesson(
                    id = "u172_l2",
                    title = "Pesan dan Menyampaikan",
                    subtitle = "Kosakata 留言, 转告, 占线",
                    grammarNote = "Latihan percakapan sehari-hari untuk 留言, 转告, 占线.",
                    newWords = listOf(
                        Word("w172_4", "留言", "liúyán", "Meninggalkan pesan / pesan", "Kosakata", "电话一直占线。", "Diànhuà yìzhí zhànxiàn.", "Teleponnya terus-menerus sibuk."),
                        Word("w172_5", "转告", "zhuǎngào", "Menyampaikan pesan", "Kosakata", "请帮我转告他这件事。", "Qǐng bāng wǒ zhuǎngào tā zhèjiànshì.", "Tolong bantu saya sampaikan hal ini kepadanya."),
                        Word("w172_6", "占线", "zhànxiàn", "Saluran telepon sibuk", "Kosakata", "请帮我转告他这件事。", "Qǐng bāng wǒ zhuǎngào tā zhèjiànshì.", "Tolong bantu saya sampaikan hal ini kepadanya.")
                    ),
                    exercises = bab172Stage2Part1Exercises,
                    exercisesPart1 = bab172Stage2Part1Exercises,
                    exercisesPart2 = bab172Stage2Part2Exercises
                ),
                Lesson(
                    id = "u172_l3",
                    title = "Meneruskan dan Menyerahkan",
                    subtitle = "Kosakata 传递, 递, 代替",
                    grammarNote = "Latihan percakapan sehari-hari untuk 传递, 递, 代替.",
                    newWords = listOf(
                        Word("w172_7", "传递", "chuándì", "Menyampaikan / meneruskan", "Kosakata", "请递给我。", "Qǐng dì gěi wǒ.", "Tolong serahkan kepada saya."),
                        Word("w172_8", "递", "dì", "Menyerahkan / mengoper", "Kosakata", "微笑可以传递快乐和友好。", "Wēixiào kěyǐ chuándì kuàilè hé yǒuhǎo.", "Senyuman dapat menyampaikan kebahagiaan dan keramahan."),
                        Word("w172_9", "代替", "dàitì", "Menggantikan", "Kosakata", "微笑可以传递快乐和友好。", "Wēixiào kěyǐ chuándì kuàilè hé yǒuhǎo.", "Senyuman dapat menyampaikan kebahagiaan dan keramahan.")
                    ),
                    exercises = bab172Stage3Part1Exercises,
                    exercisesPart1 = bab172Stage3Part1Exercises,
                    exercisesPart2 = bab172Stage3Part2Exercises
                ),
                Lesson(
                    id = "u172_l4",
                    title = "Pidato dan Acara Penutupan",
                    subtitle = "Kosakata 讲话, 闭幕式, 称",
                    grammarNote = "Latihan percakapan sehari-hari untuk 讲话, 闭幕式, 称.",
                    newWords = listOf(
                        Word("w172_10", "讲话", "jiǎnghuà", "Pidato / berbicara", "Kosakata", "闭幕式非常精彩。", "Bìmùshì fēicháng jīngcǎi.", "Upacara penutupannya sangat meriah."),
                        Word("w172_11", "闭幕式", "bìmùshì", "Upacara penutupan", "Kosakata", "校长在闭幕式上发表讲话。", "Xiàozhǎng zài bìmùshì shàng fābiǎo jiǎnghuà.", "Kepala sekolah menyampaikan pidato pada upacara penutupan."),
                        Word("w172_12", "称", "chēng", "Menyebut / memanggil", "Kosakata", "校长在闭幕式上发表讲话。", "Xiàozhǎng zài bìmùshì shàng fābiǎo jiǎnghuà.", "Kepala sekolah menyampaikan pidato pada upacara penutupan.")
                    ),
                    exercises = bab172Stage4Part1Exercises,
                    exercisesPart1 = bab172Stage4Part1Exercises,
                    exercisesPart2 = bab172Stage4Part2Exercises
                ),
                Lesson(
                    id = "u172_l5",
                    title = "Modernisasi dan Zaman Modern",
                    subtitle = "Kosakata 近代, 现代, 现代化",
                    grammarNote = "Latihan percakapan sehari-hari untuk 近代, 现代, 现代化.",
                    newWords = listOf(
                        Word("w172_13", "近代", "jìndài", "Zaman modern awal", "Kosakata", "我喜欢现代音乐。", "Wǒ xǐhuan xiàndài yīnyuè.", "Saya suka musik modern."),
                        Word("w172_14", "现代", "xiàndài", "Zaman modern / modern", "Kosakata", "我在学习中国近代历史。", "Wǒ zài xuéxí Zhōngguó jìndài lìshǐ.", "Saya sedang belajar sejarah modern awal Tiongkok."),
                        Word("w172_15", "现代化", "xiàndàihuà", "Modernisasi", "Kosakata", "我在学习中国近代历史。", "Wǒ zài xuéxí Zhōngguó jìndài lìshǐ.", "Saya sedang belajar sejarah modern awal Tiongkok.")
                    ),
                    exercises = bab172Stage5Part1Exercises,
                    exercisesPart1 = bab172Stage5Part1Exercises,
                    exercisesPart2 = bab172Stage5Part2Exercises
                ),
                Lesson(
                    id = "u172_l6",
                    title = "Bersatu dan Pola Kerja",
                    subtitle = "Kosakata 联合, 模式, 缩短",
                    grammarNote = "Latihan percakapan sehari-hari untuk 联合, 模式, 缩短.",
                    newWords = listOf(
                        Word("w172_16", "联合", "liánhé", "Bersatu / gabungan", "Kosakata", "时间缩短了很多。", "Shíjiān suōduǎn le hěnduō.", "Waktunya sudah dipersingkat banyak."),
                        Word("w172_17", "模式", "móshì", "Pola / mode", "Kosakata", "两家公司联合办了活动。", "Liǎngjiā gōngsī liánhé bàn le huódòng.", "Dua perusahaan bergabung mengadakan acara."),
                        Word("w172_18", "缩短", "suōduǎn", "Mempersingkat", "Kosakata", "两家公司联合办了活动。", "Liǎngjiā gōngsī liánhé bàn le huódòng.", "Dua perusahaan bergabung mengadakan acara.")
                    ),
                    exercises = bab172Stage6Part1Exercises,
                    exercisesPart1 = bab172Stage6Part1Exercises,
                    exercisesPart2 = bab172Stage6Part2Exercises
                ),
                Lesson(
                    id = "u172_l7",
                    title = "Pendaftaran Medis dan Hampir",
                    subtitle = "Kosakata 挂号, 将近",
                    grammarNote = "Latihan percakapan sehari-hari untuk 挂号, 将近.",
                    newWords = listOf(
                        Word("w172_19", "挂号", "guàhào", "Mendaftar antrean dokter", "Kosakata", "我去医院挂号。", "Wǒ qù yīyuàn guàhào.", "Saya pergi ke rumah sakit untuk mendaftar."),
                        Word("w172_20", "将近", "jiāngjìn", "Hampir / mendekati", "Kosakata", "现在可以用手机在线挂号。", "Xiànzài kěyǐ yòng shǒujī zàixiàn guàhào.", "Sekarang bisa mendaftar antrean dokter lewat ponsel.")
                    ),
                    exercises = bab172Stage7Part1Exercises,
                    exercisesPart1 = bab172Stage7Part1Exercises,
                    exercisesPart2 = bab172Stage7Part2Exercises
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
                PathNode("u173_n1", "Seni Rupa dan Lukisan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u173_l1"),
                PathNode("u173_n2", "Sastra dan Puisi", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u173_l2"),
                PathNode("u173_n3", "Drama dan Gedung Teater", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u173_l3"),
                PathNode("u173_n4", "Panggung, Tari dan Bela Diri", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u173_l4"),
                PathNode("u173_n5", "Film dan Televisi", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u173_l5"),
                PathNode("u173_n6", "Pidato dan Pesona", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u173_l6"),
                PathNode("u173_n7", "Sifat dan Perbandingan", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u173_l7"),
                PathNode("u173_n8", "Kuis Cerita Bab 173", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u173_l1"),
                PathNode("u173_n9", "Review & Checkpoint Bab 173", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u173_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u173_l1",
                    title = "Seni Rupa dan Lukisan",
                    subtitle = "Kosakata 美术, 国画, 图画",
                    grammarNote = "Latihan percakapan sehari-hari untuk 美术, 国画, 图画.",
                    newWords = listOf(
                        Word("w173_1", "美术", "měishù", "Seni rupa", "Kosakata", "妹妹喜欢美术课。", "Mèimei xǐhuan měishù kè.", "Adik perempuan suka pelajaran seni rupa."),
                        Word("w173_2", "国画", "guóhuà", "Lukisan tradisional Tiongkok", "Kosakata", "这本书里有很多图画。", "Zhèběn shū lǐ yǒu hěnduō túhuà.", "Di dalam buku ini ada banyak gambar."),
                        Word("w173_3", "图画", "túhuà", "Gambar / lukisan", "Kosakata", "这本书里有很多图画。", "Zhèběn shū lǐ yǒu hěnduō túhuà.", "Di dalam buku ini ada banyak gambar.")
                    ),
                    exercises = bab173Stage1Part1Exercises,
                    exercisesPart1 = bab173Stage1Part1Exercises,
                    exercisesPart2 = bab173Stage1Part2Exercises
                ),
                Lesson(
                    id = "u173_l2",
                    title = "Sastra dan Puisi",
                    subtitle = "Kosakata 文学, 诗",
                    grammarNote = "Latihan percakapan sehari-hari untuk 文学, 诗.",
                    newWords = listOf(
                        Word("w173_4", "文学", "wénxué", "Sastra", "Kosakata", "我喜欢读诗。", "Wǒ xǐhuan dú shī.", "Saya suka membaca puisi."),
                        Word("w173_5", "诗", "shī", "Puisi", "Kosakata", "这首古诗我会背了。", "Zhèshǒu gǔshī wǒ huì bèi le.", "Saya sudah hafal puisi kuno ini.")
                    ),
                    exercises = bab173Stage2Part1Exercises,
                    exercisesPart1 = bab173Stage2Part1Exercises,
                    exercisesPart2 = bab173Stage2Part2Exercises
                ),
                Lesson(
                    id = "u173_l3",
                    title = "Drama dan Gedung Teater",
                    subtitle = "Kosakata 戏剧, 戏, 剧场",
                    grammarNote = "Latihan percakapan sehari-hari untuk 戏剧, 戏, 剧场.",
                    newWords = listOf(
                        Word("w173_6", "戏剧", "xìjù", "Drama / teater", "Kosakata", "我们去剧场看戏。", "Wǒmen qù jùchǎng kànxì.", "Kita pergi ke teater menonton drama."),
                        Word("w173_7", "戏", "xì", "Pertunjukan / drama", "Kosakata", "她非常喜欢看中国戏剧。", "Tā fēicháng xǐhuan kàn Zhōngguó xìjù.", "Dia sangat suka menonton drama Tiongkok."),
                        Word("w173_8", "剧场", "jùchǎng", "Gedung teater", "Kosakata", "她非常喜欢看中国戏剧。", "Tā fēicháng xǐhuan kàn Zhōngguó xìjù.", "Dia sangat suka menonton drama Tiongkok.")
                    ),
                    exercises = bab173Stage3Part1Exercises,
                    exercisesPart1 = bab173Stage3Part1Exercises,
                    exercisesPart2 = bab173Stage3Part2Exercises
                ),
                Lesson(
                    id = "u173_l4",
                    title = "Panggung, Tari dan Bela Diri",
                    subtitle = "Kosakata 舞台, 舞蹈, 武术",
                    grammarNote = "Latihan percakapan sehari-hari untuk 舞台, 舞蹈, 武术.",
                    newWords = listOf(
                        Word("w173_9", "舞台", "wǔtái", "Panggung", "Kosakata", "姐姐在学舞蹈。", "Jiějie zài xué wǔdǎo.", "Kakak perempuan sedang belajar tarian."),
                        Word("w173_10", "舞蹈", "wǔdǎo", "Tarian", "Kosakata", "她在舞台上跳得真好。", "Tā zài wǔtáishàng tiào de zhēnhǎo.", "Dia menari dengan sangat bagus di atas panggung."),
                        Word("w173_11", "武术", "wǔshù", "Seni bela diri", "Kosakata", "她在舞台上跳得真好。", "Tā zài wǔtáishàng tiào de zhēnhǎo.", "Dia menari dengan sangat bagus di atas panggung.")
                    ),
                    exercises = bab173Stage4Part1Exercises,
                    exercisesPart1 = bab173Stage4Part1Exercises,
                    exercisesPart2 = bab173Stage4Part2Exercises
                ),
                Lesson(
                    id = "u173_l5",
                    title = "Film dan Televisi",
                    subtitle = "Kosakata 影片, 影视, 电视台",
                    grammarNote = "Latihan percakapan sehari-hari untuk 影片, 影视, 电视台.",
                    newWords = listOf(
                        Word("w173_12", "影片", "yǐngpiàn", "Film", "Kosakata", "这部影片很感人。", "Zhèbù yǐngpiàn hěn gǎnrén.", "Film ini sangat menyentuh."),
                        Word("w173_13", "影视", "yǐngshì", "Film dan televisi", "Kosakata", "我很喜欢看历史影视作品。", "Wǒ hěnxǐhuan kàn lìshǐ yǐngshì zuòpǐn.", "Saya sangat suka menonton karya film dan televisi sejarah."),
                        Word("w173_14", "电视台", "diànshìtái", "Stasiun televisi", "Kosakata", "我很喜欢看历史影视作品。", "Wǒ hěnxǐhuan kàn lìshǐ yǐngshì zuòpǐn.", "Saya sangat suka menonton karya film dan televisi sejarah.")
                    ),
                    exercises = bab173Stage5Part1Exercises,
                    exercisesPart1 = bab173Stage5Part1Exercises,
                    exercisesPart2 = bab173Stage5Part2Exercises
                ),
                Lesson(
                    id = "u173_l6",
                    title = "Pidato dan Pesona",
                    subtitle = "Kosakata 演讲, 魅力, 小姐",
                    grammarNote = "Latihan percakapan sehari-hari untuk 演讲, 魅力, 小姐.",
                    newWords = listOf(
                        Word("w173_15", "演讲", "yǎnjiǎng", "Berpidato / pidato", "Kosakata", "她非常有魅力。", "Tā fēicháng yǒu mèilì.", "Dia sangat memiliki pesona."),
                        Word("w173_16", "魅力", "mèilì", "Pesona / daya tarik", "Kosakata", "他明天要参加汉语演讲。", "Tā míngtiān yào cānjiā Hànyǔ yǎnjiǎng.", "Besok dia akan mengikuti pidato bahasa Mandarin."),
                        Word("w173_17", "小姐", "xiǎojiě", "Nona", "Kosakata", "他明天要参加汉语演讲。", "Tā míngtiān yào cānjiā Hànyǔ yǎnjiǎng.", "Besok dia akan mengikuti pidato bahasa Mandarin.")
                    ),
                    exercises = bab173Stage6Part1Exercises,
                    exercisesPart1 = bab173Stage6Part1Exercises,
                    exercisesPart2 = bab173Stage6Part2Exercises
                ),
                Lesson(
                    id = "u173_l7",
                    title = "Sifat dan Perbandingan",
                    subtitle = "Kosakata 胆小, 缩小, 小于",
                    grammarNote = "Latihan percakapan sehari-hari untuk 胆小, 缩小, 小于.",
                    newWords = listOf(
                        Word("w173_18", "胆小", "dǎnxiǎo", "Penakut", "Kosakata", "这只小猫很胆小。", "Zhèzhī xiǎomāo hěn dǎnxiǎo.", "Kucing kecil ini sangat penakut."),
                        Word("w173_19", "缩小", "suōxiǎo", "Menyusut / memperkecil", "Kosakata", "请把这张照片缩小一点。", "Qǐng bǎ zhèzhāng zhàopiàn suōxiǎo yìdiǎn.", "Tolong perkecil foto ini sedikit."),
                        Word("w173_20", "小于", "xiǎoyú", "Kurang dari", "Kosakata", "请把这张照片缩小一点。", "Qǐng bǎ zhèzhāng zhàopiàn suōxiǎo yìdiǎn.", "Tolong perkecil foto ini sedikit.")
                    ),
                    exercises = bab173Stage7Part1Exercises,
                    exercisesPart1 = bab173Stage7Part1Exercises,
                    exercisesPart2 = bab173Stage7Part2Exercises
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
                PathNode("u174_n1", "Zaman Kuno dan Sejarah", Color(0xFFB45309), NodeIconType.CAP, isCompleted = false, lessonId = "u174_l1"),
                PathNode("u174_n2", "Tradisi, Adat dan Legenda", Color(0xFFB45309), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u174_l2"),
                PathNode("u174_n3", "Bangsa Tionghoa dan Etnis", Color(0xFFB45309), NodeIconType.CAP, isCompleted = false, lessonId = "u174_l3"),
                PathNode("u174_n4", "Pengobatan Tradisional Tiongkok", Color(0xFFB45309), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u174_l4"),
                PathNode("u174_n5", "Mata Uang dan Produk Khas", Color(0xFFB45309), NodeIconType.CAP, isCompleted = false, lessonId = "u174_l5"),
                PathNode("u174_n6", "Perantara dan Jangka Menengah", Color(0xFFB45309), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u174_l6"),
                PathNode("u174_n7", "Jarak, Tinggi dan Diam-diam", Color(0xFFB45309), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u174_l7"),
                PathNode("u174_n8", "Kuis Cerita Bab 174", Color(0xFFB45309), NodeIconType.BOOK, isCompleted = false, lessonId = "u174_l1"),
                PathNode("u174_n9", "Review & Checkpoint Bab 174", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u174_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u174_l1",
                    title = "Zaman Kuno dan Sejarah",
                    subtitle = "Kosakata 古, 古代, 古老",
                    grammarNote = "Latihan percakapan sehari-hari untuk 古, 古代, 古老.",
                    newWords = listOf(
                        Word("w174_1", "古", "gǔ", "Kuno", "Kosakata", "这是一座古城。", "Zhèshì yízuò gǔchéng.", "Ini adalah sebuah kota kuno."),
                        Word("w174_2", "古代", "gǔdài", "Zaman kuno", "Kosakata", "我很喜欢中国古代历史。", "Wǒ hěn xǐhuan Zhōngguó gǔdài lìshǐ.", "Saya sangat menyukai sejarah zaman kuno Tiongkok."),
                        Word("w174_3", "古老", "gǔlǎo", "Kuno / tua", "Kosakata", "我很喜欢中国古代历史。", "Wǒ hěn xǐhuan Zhōngguó gǔdài lìshǐ.", "Saya sangat menyukai sejarah zaman kuno Tiongkok.")
                    ),
                    exercises = bab174Stage1Part1Exercises,
                    exercisesPart1 = bab174Stage1Part1Exercises,
                    exercisesPart2 = bab174Stage1Part2Exercises
                ),
                Lesson(
                    id = "u174_l2",
                    title = "Tradisi, Adat dan Legenda",
                    subtitle = "Kosakata 传统, 风俗, 传说",
                    grammarNote = "Latihan percakapan sehari-hari untuk 传统, 风俗, 传说.",
                    newWords = listOf(
                        Word("w174_4", "传统", "chuántǒng", "Tradisi / tradisional", "Kosakata", "春节是传统节日。", "Chūnjié shì chuántǒng jiérì.", "Imlek adalah hari raya tradisional."),
                        Word("w174_5", "风俗", "fēngsú", "Adat istiadat", "Kosakata", "每个地方都有自己的风俗。", "Měigè dìfang dōu yǒu zìjǐde fēngsú.", "Setiap daerah memiliki adat istiadatnya sendiri."),
                        Word("w174_6", "传说", "chuánshuō", "Legenda / konon", "Kosakata", "每个地方都有自己的风俗。", "Měigè dìfang dōu yǒu zìjǐde fēngsú.", "Setiap daerah memiliki adat istiadatnya sendiri.")
                    ),
                    exercises = bab174Stage2Part1Exercises,
                    exercisesPart1 = bab174Stage2Part1Exercises,
                    exercisesPart2 = bab174Stage2Part2Exercises
                ),
                Lesson(
                    id = "u174_l3",
                    title = "Bangsa Tionghoa dan Etnis",
                    subtitle = "Kosakata 中华, 中华民族, 族",
                    grammarNote = "Latihan percakapan sehari-hari untuk 中华, 中华民族, 族.",
                    newWords = listOf(
                        Word("w174_7", "中华", "Zhōnghuá", "Tionghoa / Tiongkok", "Kosakata", "中华文化很丰富。", "Zhōnghuá wénhuà hěn fēngfù.", "Budaya Tionghoa sangat kaya."),
                        Word("w174_8", "中华民族", "Zhōnghuá mínzú", "Bangsa Tionghoa", "Kosakata", "中华民族有很长的历史。", "Zhōnghuámínzú yǒu hěncháng de lìshǐ.", "Bangsa Tionghoa memiliki sejarah yang sangat panjang."),
                        Word("w174_9", "族", "zú", "Suku / etnis / golongan", "Kosakata", "中华民族有很长的历史。", "Zhōnghuámínzú yǒu hěncháng de lìshǐ.", "Bangsa Tionghoa memiliki sejarah yang sangat panjang.")
                    ),
                    exercises = bab174Stage3Part1Exercises,
                    exercisesPart1 = bab174Stage3Part1Exercises,
                    exercisesPart2 = bab174Stage3Part2Exercises
                ),
                Lesson(
                    id = "u174_l4",
                    title = "Pengobatan Tradisional Tiongkok",
                    subtitle = "Kosakata 中医, 中药",
                    grammarNote = "Latihan percakapan sehari-hari untuk 中医, 中药.",
                    newWords = listOf(
                        Word("w174_10", "中医", "zhōngyī", "Pengobatan / dokter tradisional Tiongkok", "Kosakata", "奶奶正在喝中药。", "Nǎinai zhèngzài hē zhōngyào.", "Nenek sedang minum obat tradisional Tiongkok."),
                        Word("w174_11", "中药", "zhōngyào", "Obat tradisional Tiongkok", "Kosakata", "这种中药虽然苦但是有效。", "Zhèzhǒng zhōngyào suīrán kǔ dànshì yǒuxiào.", "Obat tradisional ini walaupun pahit tetapi manjur.")
                    ),
                    exercises = bab174Stage4Part1Exercises,
                    exercisesPart1 = bab174Stage4Part1Exercises,
                    exercisesPart2 = bab174Stage4Part2Exercises
                ),
                Lesson(
                    id = "u174_l5",
                    title = "Mata Uang dan Produk Khas",
                    subtitle = "Kosakata 人民币, 特产, 统一",
                    grammarNote = "Latihan percakapan sehari-hari untuk 人民币, 特产, 统一.",
                    newWords = listOf(
                        Word("w174_12", "人民币", "rénmínbì", "Renminbi / mata uang Tiongkok", "Kosakata", "这里有很多特产。", "Zhèlǐ yǒu hěnduō tèchǎn.", "Di sini ada banyak produk khas daerah."),
                        Word("w174_13", "特产", "tèchǎn", "Produk khas daerah", "Kosakata", "我们学校穿统一的校服。", "Wǒmen xuéxiào chuān tǒngyī de xiàofú.", "Sekolah kami memakai seragam sekolah yang seragam."),
                        Word("w174_14", "统一", "tǒngyī", "Menyatukan / seragam", "Kosakata", "我们学校穿统一的校服。", "Wǒmen xuéxiào chuān tǒngyī de xiàofú.", "Sekolah kami memakai seragam sekolah yang seragam.")
                    ),
                    exercises = bab174Stage5Part1Exercises,
                    exercisesPart1 = bab174Stage5Part1Exercises,
                    exercisesPart2 = bab174Stage5Part2Exercises
                ),
                Lesson(
                    id = "u174_l6",
                    title = "Perantara dan Jangka Menengah",
                    subtitle = "Kosakata 中介, 中期, 承受",
                    grammarNote = "Latihan percakapan sehari-hari untuk 中介, 中期, 承受.",
                    newWords = listOf(
                        Word("w174_15", "中介", "zhōngjiè", "Agen / perantara", "Kosakata", "我找中介租房。", "Wǒ zhǎo zhōngjiè zūfáng.", "Saya mencari agen untuk menyewa rumah."),
                        Word("w174_16", "中期", "zhōngqī", "Pertengahan / jangka menengah", "Kosakata", "这个计划现在到了中期。", "Zhège jìhuà xiànzài dàole zhōngqī.", "Rencana ini sekarang sudah mencapai tahap pertengahan."),
                        Word("w174_17", "承受", "chéngshòu", "Menanggung / menahan", "Kosakata", "这个计划现在到了中期。", "Zhège jìhuà xiànzài dàole zhōngqī.", "Rencana ini sekarang sudah mencapai tahap pertengahan.")
                    ),
                    exercises = bab174Stage6Part1Exercises,
                    exercisesPart1 = bab174Stage6Part1Exercises,
                    exercisesPart2 = bab174Stage6Part2Exercises
                ),
                Lesson(
                    id = "u174_l7",
                    title = "Jarak, Tinggi dan Diam-diam",
                    subtitle = "Kosakata 隔, 高大, 悄悄",
                    grammarNote = "Latihan percakapan sehari-hari untuk 隔, 高大, 悄悄.",
                    newWords = listOf(
                        Word("w174_18", "隔", "gé", "Memisahkan / berjarak", "Kosakata", "哥哥非常高大。", "Gēge fēicháng gāodà.", "Kakak laki-laki sangat tinggi besar."),
                        Word("w174_19", "高大", "gāodà", "Tinggi besar", "Kosakata", "我家隔学校只有十分钟。", "Wǒjiā gé xuéxiào zhǐyǒu shí fēnzhōng.", "Rumah saya berjarak hanya sepuluh menit dari sekolah."),
                        Word("w174_20", "悄悄", "qiāoqiāo", "Diam-diam / pelan-pelan", "Kosakata", "我家隔学校只有十分钟。", "Wǒjiā gé xuéxiào zhǐyǒu shí fēnzhōng.", "Rumah saya berjarak hanya sepuluh menit dari sekolah.")
                    ),
                    exercises = bab174Stage7Part1Exercises,
                    exercisesPart1 = bab174Stage7Part1Exercises,
                    exercisesPart2 = bab174Stage7Part2Exercises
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
                PathNode("u175_n1", "Luar Negeri dan Lintas Budaya", Color(0xFF047857), NodeIconType.CAP, isCompleted = false, lessonId = "u175_l1"),
                PathNode("u175_n2", "Berwisata dan Aktivitas Luar", Color(0xFF047857), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u175_l2"),
                PathNode("u175_n3", "Pergaulan dan Kartu Nama", Color(0xFF047857), NodeIconType.CAP, isCompleted = false, lessonId = "u175_l3"),
                PathNode("u175_n4", "Nama, Tampilan dan Bagian Luar", Color(0xFF047857), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u175_l4"),
                PathNode("u175_n5", "Kurs dan Seleksi Masuk", Color(0xFF047857), NodeIconType.CAP, isCompleted = false, lessonId = "u175_l5"),
                PathNode("u175_n6", "Pandangan dan Sikap", Color(0xFF047857), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u175_l6"),
                PathNode("u175_n7", "Keluarga dan Sangat Istimewa", Color(0xFF047857), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u175_l7"),
                PathNode("u175_n8", "Kuis Cerita Bab 175", Color(0xFF047857), NodeIconType.BOOK, isCompleted = false, lessonId = "u175_l1"),
                PathNode("u175_n9", "Review & Checkpoint Bab 175", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u175_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u175_l1",
                    title = "Luar Negeri dan Lintas Budaya",
                    subtitle = "Kosakata 海外, 中外, 背景",
                    grammarNote = "Latihan percakapan sehari-hari untuk 海外, 中外, 背景.",
                    newWords = listOf(
                        Word("w175_1", "海外", "hǎiwài", "Luar negeri", "Kosakata", "姐姐在海外学习。", "Jiějie zài hǎiwài xuéxí.", "Kakak perempuan belajar di luar negeri."),
                        Word("w175_2", "中外", "zhōngwài", "Tiongkok dan luar negeri", "Kosakata", "这里有很多中外合作项目。", "Zhèlǐ yǒu hěnduō zhōngwài hézuò xiàngmù.", "Di sini ada banyak proyek kerja sama Tiongkok dan luar negeri."),
                        Word("w175_3", "背景", "bèijǐng", "Latar belakang", "Kosakata", "这里有很多中外合作项目。", "Zhèlǐ yǒu hěnduō zhōngwài hézuò xiàngmù.", "Di sini ada banyak proyek kerja sama Tiongkok dan luar negeri.")
                    ),
                    exercises = bab175Stage1Part1Exercises,
                    exercisesPart1 = bab175Stage1Part1Exercises,
                    exercisesPart2 = bab175Stage1Part2Exercises
                ),
                Lesson(
                    id = "u175_l2",
                    title = "Berwisata dan Aktivitas Luar",
                    subtitle = "Kosakata 游览, 户外, 高档",
                    grammarNote = "Latihan percakapan sehari-hari untuk 游览, 户外, 高档.",
                    newWords = listOf(
                        Word("w175_4", "游览", "yóulǎn", "Berwisata / berkunjung", "Kosakata", "我喜欢户外运动。", "Wǒ xǐhuan hùwài yùndòng.", "Saya suka olahraga luar ruangan."),
                        Word("w175_5", "户外", "hùwài", "Luar ruangan", "Kosakata", "我们昨天游览了北京长城。", "Wǒmen zuótiān yóulǎn le Běijīng Chángchéng.", "Kemarin kami berwisata ke Tembok Besar Beijing."),
                        Word("w175_6", "高档", "gāodàng", "Kelas atas / mewah", "Kosakata", "我们昨天游览了北京长城。", "Wǒmen zuótiān yóulǎn le Běijīng Chángchéng.", "Kemarin kami berwisata ke Tembok Besar Beijing.")
                    ),
                    exercises = bab175Stage2Part1Exercises,
                    exercisesPart1 = bab175Stage2Part1Exercises,
                    exercisesPart2 = bab175Stage2Part2Exercises
                ),
                Lesson(
                    id = "u175_l3",
                    title = "Pergaulan dan Kartu Nama",
                    subtitle = "Kosakata 交往, 交换, 名片",
                    grammarNote = "Latihan percakapan sehari-hari untuk 交往, 交换, 名片.",
                    newWords = listOf(
                        Word("w175_7", "交往", "jiāowǎng", "Bergaul / berinteraksi", "Kosakata", "这是我的名片。", "Zhèshì wǒ de míngpiàn.", "Ini adalah kartu nama saya."),
                        Word("w175_8", "交换", "jiāohuàn", "Bertukar", "Kosakata", "我很喜欢和热情的人交往。", "Wǒ hěn xǐhuan hé rèqíngderén jiāowǎng.", "Saya sangat suka bergaul dengan orang yang ramah."),
                        Word("w175_9", "名片", "míngpiàn", "Kartu nama", "Kosakata", "我很喜欢和热情的人交往。", "Wǒ hěn xǐhuan hé rèqíngderén jiāowǎng.", "Saya sangat suka bergaul dengan orang yang ramah.")
                    ),
                    exercises = bab175Stage3Part1Exercises,
                    exercisesPart1 = bab175Stage3Part1Exercises,
                    exercisesPart2 = bab175Stage3Part2Exercises
                ),
                Lesson(
                    id = "u175_l4",
                    title = "Nama, Tampilan dan Bagian Luar",
                    subtitle = "Kosakata 名称, 外观, 外部",
                    grammarNote = "Latihan percakapan sehari-hari untuk 名称, 外观, 外部.",
                    newWords = listOf(
                        Word("w175_10", "名称", "míngchēng", "Nama / sebutan", "Kosakata", "这款手机外观很美。", "Zhèkuǎn shǒujī wàiguān hěnměi.", "Tampilan luar ponsel ini sangat cantik."),
                        Word("w175_11", "外观", "wàiguān", "Tampilan luar / eksterior", "Kosakata", "房子外部刚刚刷了新漆。", "Fángzi wàibù gānggāng shuā le xīnqī.", "Bagian luar rumah baru saja dicat baru."),
                        Word("w175_12", "外部", "wàibù", "Bagian luar / eksterior", "Kosakata", "房子外部刚刚刷了新漆。", "Fángzi wàibù gānggāng shuā le xīnqī.", "Bagian luar rumah baru saja dicat baru.")
                    ),
                    exercises = bab175Stage4Part1Exercises,
                    exercisesPart1 = bab175Stage4Part1Exercises,
                    exercisesPart2 = bab175Stage4Part2Exercises
                ),
                Lesson(
                    id = "u175_l5",
                    title = "Kurs dan Seleksi Masuk",
                    subtitle = "Kosakata 汇率, 录取",
                    grammarNote = "Latihan percakapan sehari-hari untuk 汇率, 录取.",
                    newWords = listOf(
                        Word("w175_13", "汇率", "huìlǜ", "Kurs mata uang", "Kosakata", "今天汇率是多少？", "Jīntiān huìlǜ shì duōshao?", "Berapa kurs mata uang hari ini?"),
                        Word("w175_14", "录取", "lùqǔ", "Diterima / meluluskan seleksi", "Kosakata", "出国以前我查了汇率。", "Chūguó yǐqián wǒ chá le huìlǜ.", "Sebelum ke luar negeri saya mengecek kurs mata uang.")
                    ),
                    exercises = bab175Stage5Part1Exercises,
                    exercisesPart1 = bab175Stage5Part1Exercises,
                    exercisesPart2 = bab175Stage5Part2Exercises
                ),
                Lesson(
                    id = "u175_l6",
                    title = "Pandangan dan Sikap",
                    subtitle = "Kosakata 视为, 忽视, 似乎",
                    grammarNote = "Latihan percakapan sehari-hari untuk 视为, 忽视, 似乎.",
                    newWords = listOf(
                        Word("w175_15", "视为", "shìwéi", "Menganggap sebagai", "Kosakata", "外面似乎下雨了。", "Wàimiàn sìhū xiàyǔ le.", "Di luar sepertinya sudah hujan."),
                        Word("w175_16", "忽视", "hūshì", "Mengabaikan", "Kosakata", "我把他视为最好的朋友。", "Wǒ bǎ tā shìwéi zuìhǎode péngyou.", "Saya menganggap dia sebagai teman terbaik."),
                        Word("w175_17", "似乎", "sìhū", "Sepertinya / seolah-olah", "Kosakata", "我把他视为最好的朋友。", "Wǒ bǎ tā shìwéi zuìhǎode péngyou.", "Saya menganggap dia sebagai teman terbaik.")
                    ),
                    exercises = bab175Stage6Part1Exercises,
                    exercisesPart1 = bab175Stage6Part1Exercises,
                    exercisesPart2 = bab175Stage6Part2Exercises
                ),
                Lesson(
                    id = "u175_l7",
                    title = "Keluarga dan Sangat Istimewa",
                    subtitle = "Kosakata 外公, 外婆, 格外",
                    grammarNote = "Latihan percakapan sehari-hari untuk 外公, 外婆, 格外.",
                    newWords = listOf(
                        Word("w175_18", "外公", "wàigōng", "Kakek (dari ibu)", "Kosakata", "今天天气格外好。", "Jīntiān tiānqì géwài hǎo.", "Cuaca hari ini luar biasa bagus."),
                        Word("w175_19", "外婆", "wàipó", "Nenek (dari ibu)", "Kosakata", "周末我去看外公和外婆。", "Zhōumò wǒ qùkàn wàigōng hé wàipó.", "Akhir pekan saya pergi mengunjungi kakek dan nenek."),
                        Word("w175_20", "格外", "géwài", "Sangat / luar biasa", "Kosakata", "周末我去看外公和外婆。", "Zhōumò wǒ qùkàn wàigōng hé wàipó.", "Akhir pekan saya pergi mengunjungi kakek dan nenek.")
                    ),
                    exercises = bab175Stage7Part1Exercises,
                    exercisesPart1 = bab175Stage7Part1Exercises,
                    exercisesPart2 = bab175Stage7Part2Exercises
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
                PathNode("u176_n1", "Masa Awal & Permulaan", Color(0xFF4338CA), NodeIconType.CAP, isCompleted = false, lessonId = "u176_l1"),
                PathNode("u176_n2", "Saat Ini & Setelahnya", Color(0xFF4338CA), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u176_l2"),
                PathNode("u176_n3", "Periode, Zaman & Jangka Panjang", Color(0xFF4338CA), NodeIconType.CAP, isCompleted = false, lessonId = "u176_l3"),
                PathNode("u176_n4", "Selama Waktu & Perbedaan Waktu", Color(0xFF4338CA), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u176_l4"),
                PathNode("u176_n5", "Sementara & Kapan Saja", Color(0xFF4338CA), NodeIconType.CAP, isCompleted = false, lessonId = "u176_l5"),
                PathNode("u176_n6", "Urutan & Kelancaran", Color(0xFF4338CA), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u176_l6"),
                PathNode("u176_n7", "Kemajuan & Kepastian", Color(0xFF4338CA), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u176_l7"),
                PathNode("u176_n8", "Kuis Cerita Bab 176", Color(0xFF4338CA), NodeIconType.BOOK, isCompleted = false, lessonId = "u176_l1"),
                PathNode("u176_n9", "Review & Checkpoint Bab 176", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u176_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u176_l1",
                    title = "Masa Awal & Permulaan",
                    subtitle = "Kosakata 初, 初期, 早期",
                    grammarNote = "Latihan percakapan sehari-hari untuk 初, 初期, 早期.",
                    newWords = listOf(
                        Word("w176_1", "初", "chū", "awal, permulaan", "Kosakata", "今年初我来中国。", "Jīnnián chū wǒ lái Zhōngguó.", "Awal tahun ini saya datang ke Tiongkok."),
                        Word("w176_2", "初期", "chūqī", "periode awal", "Kosakata", "早期的电影很有意思。", "Zǎoqī de diànyǐng hěn yǒuyìsi.", "Film-film masa awal sangat menarik."),
                        Word("w176_3", "早期", "zǎoqī", "tahap awal, masa awal", "Kosakata", "早期的电影很有意思。", "Zǎoqī de diànyǐng hěn yǒuyìsi.", "Film-film masa awal sangat menarik.")
                    ),
                    exercises = bab176Stage1Part1Exercises,
                    exercisesPart1 = bab176Stage1Part1Exercises,
                    exercisesPart2 = bab176Stage1Part2Exercises
                ),
                Lesson(
                    id = "u176_l2",
                    title = "Saat Ini & Setelahnya",
                    subtitle = "Kosakata 此时, 此后, 近期",
                    grammarNote = "Latihan percakapan sehari-hari untuk 此时, 此后, 近期.",
                    newWords = listOf(
                        Word("w176_4", "此时", "cǐshí", "saat ini, pada saat ini", "Kosakata", "此时外面正在下雨。", "Cǐshí wàimiàn zhèngzài xiàyǔ.", "Saat ini di luar sedang turun hujan."),
                        Word("w176_5", "此后", "cǐhòu", "setelah ini, sejak saat itu", "Kosakata", "此后他每天都去跑步。", "Cǐhòu tā měitiān dōu qù pǎobù.", "Setelah itu, ia pergi berlari setiap hari."),
                        Word("w176_6", "近期", "jìnqī", "belakangan ini, periode terkini", "Kosakata", "此后他每天都去跑步。", "Cǐhòu tā měitiān dōu qù pǎobù.", "Setelah itu, ia pergi berlari setiap hari.")
                    ),
                    exercises = bab176Stage2Part1Exercises,
                    exercisesPart1 = bab176Stage2Part1Exercises,
                    exercisesPart2 = bab176Stage2Part2Exercises
                ),
                Lesson(
                    id = "u176_l3",
                    title = "Periode, Zaman & Jangka Panjang",
                    subtitle = "Kosakata 时期, 时代, 长期",
                    grammarNote = "Latihan percakapan sehari-hari untuk 时期, 时代, 长期.",
                    newWords = listOf(
                        Word("w176_7", "时期", "shíqī", "periode, masa", "Kosakata", "现在是新时代。", "Xiànzài shì xīn shídài.", "Sekarang adalah zaman baru."),
                        Word("w176_8", "时代", "shídài", "zaman, era", "Kosakata", "那个时期大家都很努力。", "Nàgè shíqī dàjiā dōu hěn nǔlì.", "Pada masa itu semua orang sangat giat berusaha."),
                        Word("w176_9", "长期", "chángqī", "jangka panjang", "Kosakata", "那个时期大家都很努力。", "Nàgè shíqī dàjiā dōu hěn nǔlì.", "Pada masa itu semua orang sangat giat berusaha.")
                    ),
                    exercises = bab176Stage3Part1Exercises,
                    exercisesPart1 = bab176Stage3Part1Exercises,
                    exercisesPart2 = bab176Stage3Part2Exercises
                ),
                Lesson(
                    id = "u176_l4",
                    title = "Selama Waktu & Perbedaan Waktu",
                    subtitle = "Kosakata 期间, 时差, 早晚",
                    grammarNote = "Latihan percakapan sehari-hari untuk 期间, 时差, 早晚.",
                    newWords = listOf(
                        Word("w176_10", "期间", "qījiān", "selama, periode", "Kosakata", "旅行期间我很开心。", "Lǚxíng qījiān wǒ hěn kāixīn.", "Selama perjalanan saya sangat senang."),
                        Word("w176_11", "时差", "shíchā", "perbedaan waktu, jet lag", "Kosakata", "这两个国家有时差。", "Zhè liǎng gè guójiā yǒu shíchā.", "Kedua negara ini memiliki perbedaan waktu."),
                        Word("w176_12", "早晚", "zǎowǎn", "pagi dan malam; cepat atau lambat", "Kosakata", "这两个国家有时差。", "Zhè liǎng gè guójiā yǒu shíchā.", "Kedua negara ini memiliki perbedaan waktu.")
                    ),
                    exercises = bab176Stage4Part1Exercises,
                    exercisesPart1 = bab176Stage4Part1Exercises,
                    exercisesPart2 = bab176Stage4Part2Exercises
                ),
                Lesson(
                    id = "u176_l5",
                    title = "Sementara & Kapan Saja",
                    subtitle = "Kosakata 临时, 随时, 事先",
                    grammarNote = "Latihan percakapan sehari-hari untuk 临时, 随时, 事先.",
                    newWords = listOf(
                        Word("w176_13", "临时", "línshí", "sementara, mendadak", "Kosakata", "我临时有事。", "Wǒ línshí yǒu shì.", "Saya mendadak ada urusan."),
                        Word("w176_14", "随时", "suíshí", "kapan saja, sewaktu-waktu", "Kosakata", "来以前请事先告诉我。", "Lái yǐqián qǐng shìxiān gàosu wǒ.", "Sebelum datang, tolong beri tahu saya sebelumnya."),
                        Word("w176_15", "事先", "shìxiān", "sebelumnya, di muka", "Kosakata", "来以前请事先告诉我。", "Lái yǐqián qǐng shìxiān gàosu wǒ.", "Sebelum datang, tolong beri tahu saya sebelumnya.")
                    ),
                    exercises = bab176Stage5Part1Exercises,
                    exercisesPart1 = bab176Stage5Part1Exercises,
                    exercisesPart2 = bab176Stage5Part2Exercises
                ),
                Lesson(
                    id = "u176_l6",
                    title = "Urutan & Kelancaran",
                    subtitle = "Kosakata 先后, 乙, 顺",
                    grammarNote = "Latihan percakapan sehari-hari untuk 先后, 乙, 顺.",
                    newWords = listOf(
                        Word("w176_16", "先后", "xiānhòu", "berturut-turut, silih berganti", "Kosakata", "大家先后到了。", "Dàjiā xiānhòu dào le.", "Semua orang tiba berturut-turut."),
                        Word("w176_17", "乙", "yǐ", "kedua (urutan B)", "Kosakata", "请按甲乙顺序坐好。", "Qǐng àn jiǎ yǐ shùnxù zuòhǎo.", "Silakan duduk rapi sesuai urutan A dan B."),
                        Word("w176_18", "顺", "shùn", "lancar, searah, berurutan", "Kosakata", "请按甲乙顺序坐好。", "Qǐng àn jiǎ yǐ shùnxù zuòhǎo.", "Silakan duduk rapi sesuai urutan A dan B.")
                    ),
                    exercises = bab176Stage6Part1Exercises,
                    exercisesPart1 = bab176Stage6Part1Exercises,
                    exercisesPart2 = bab176Stage6Part2Exercises
                ),
                Lesson(
                    id = "u176_l7",
                    title = "Kemajuan & Kepastian",
                    subtitle = "Kosakata 先进, 把握",
                    grammarNote = "Latihan percakapan sehari-hari untuk 先进, 把握.",
                    newWords = listOf(
                        Word("w176_19", "先进", "xiānjìn", "maju, canggih", "Kosakata", "这种手机很先进。", "Zhè zhǒng shǒujī hěn xiānjìn.", "Ponsel jenis ini sangat canggih."),
                        Word("w176_20", "把握", "bǎwò", "memegang; kepastian, keyakinan", "Kosakata", "我们要把握好这次机会。", "Wǒmen yào bǎwò hǎo zhècì jīhuì.", "Kita harus memegang kesempatan ini dengan baik.")
                    ),
                    exercises = bab176Stage7Part1Exercises,
                    exercisesPart1 = bab176Stage7Part1Exercises,
                    exercisesPart2 = bab176Stage7Part2Exercises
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
                PathNode("u177_n1", "Perubahan & Transformasi", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u177_l1"),
                PathNode("u177_n2", "Kenaikan & Peningkatan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u177_l2"),
                PathNode("u177_n3", "Tren, Situasi & Pemulihan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u177_l3"),
                PathNode("u177_n4", "Pengembangan & Pengolahan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u177_l4"),
                PathNode("u177_n5", "Kemajuan, Kelebihan & Pameran", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u177_l5"),
                PathNode("u177_n6", "Alergi, Kedaluwarsa & Berlebihan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u177_l6"),
                PathNode("u177_n7", "Penggantian & Curah Hujan", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u177_l7"),
                PathNode("u177_n8", "Kuis Cerita Bab 177", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u177_l1"),
                PathNode("u177_n9", "Review & Checkpoint Bab 177", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u177_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u177_l1",
                    title = "Perubahan & Transformasi",
                    subtitle = "Kosakata 变动, 转变, 化",
                    grammarNote = "Latihan percakapan sehari-hari untuk 变动, 转变, 化.",
                    newWords = listOf(
                        Word("w177_1", "变动", "biàndòng", "berubah, perubahan", "Kosakata", "时间没有变动。", "Shíjiān méiyǒu biàndòng.", "Waktunya tidak berubah."),
                        Word("w177_2", "转变", "zhuǎnbiàn", "berubah, bertransformasi", "Kosakata", "他的想法已经转变了。", "Tā de xiǎngfǎ yǐjīng zhuǎnbiàn le.", "Pemikirannya sudah berubah."),
                        Word("w177_3", "化", "huà", "mencair, berubah menjadi (akhiran transformasi)", "Kosakata", "他的想法已经转变了。", "Tā de xiǎngfǎ yǐjīng zhuǎnbiàn le.", "Pemikirannya sudah berubah.")
                    ),
                    exercises = bab177Stage1Part1Exercises,
                    exercisesPart1 = bab177Stage1Part1Exercises,
                    exercisesPart2 = bab177Stage1Part2Exercises
                ),
                Lesson(
                    id = "u177_l2",
                    title = "Kenaikan & Peningkatan",
                    subtitle = "Kosakata 上涨, 升, 增",
                    grammarNote = "Latihan percakapan sehari-hari untuk 上涨, 升, 增.",
                    newWords = listOf(
                        Word("w177_4", "上涨", "shàngzhǎng", "naik, meningkat", "Kosakata", "最近菜价上涨了。", "Zuìjìn càijià shàngzhǎng le.", "Belakangan ini harga sayur naik."),
                        Word("w177_5", "升", "shēng", "naik, meningkat", "Kosakata", "今年学生人数增了不少。", "Jīnnián xuésheng rénshù zēng le bùshǎo.", "Tahun ini jumlah siswa bertambah cukup banyak."),
                        Word("w177_6", "增", "zēng", "bertambah, meningkat", "Kosakata", "今年学生人数增了不少。", "Jīnnián xuésheng rénshù zēng le bùshǎo.", "Tahun ini jumlah siswa bertambah cukup banyak.")
                    ),
                    exercises = bab177Stage2Part1Exercises,
                    exercisesPart1 = bab177Stage2Part1Exercises,
                    exercisesPart2 = bab177Stage2Part2Exercises
                ),
                Lesson(
                    id = "u177_l3",
                    title = "Tren, Situasi & Pemulihan",
                    subtitle = "Kosakata 趋势, 形势, 好转",
                    grammarNote = "Latihan percakapan sehari-hari untuk 趋势, 形势, 好转.",
                    newWords = listOf(
                        Word("w177_7", "趋势", "qūshì", "tren, kecenderungan", "Kosakata", "天气开始好转了。", "Tiānqì kāishǐ hǎozhuǎn le.", "Cuaca mulai membaik."),
                        Word("w177_8", "形势", "xíngshì", "situasi, keadaan", "Kosakata", "这是未来的新趋势。", "Zhè shì wèilái de xīn qūshì.", "Ini adalah tren baru di masa depan."),
                        Word("w177_9", "好转", "hǎozhuǎn", "membaik, berangsur baik", "Kosakata", "这是未来的新趋势。", "Zhè shì wèilái de xīn qūshì.", "Ini adalah tren baru di masa depan.")
                    ),
                    exercises = bab177Stage3Part1Exercises,
                    exercisesPart1 = bab177Stage3Part1Exercises,
                    exercisesPart2 = bab177Stage3Part2Exercises
                ),
                Lesson(
                    id = "u177_l4",
                    title = "Pengembangan & Pengolahan",
                    subtitle = "Kosakata 研发, 加工, 开展",
                    grammarNote = "Latihan percakapan sehari-hari untuk 研发, 加工, 开展.",
                    newWords = listOf(
                        Word("w177_10", "研发", "yánfā", "meneliti dan mengembangkan", "Kosakata", "公司研发新产品。", "Gōngsī yánfā xīn chǎnpǐn.", "Perusahaan meneliti dan mengembangkan produk baru."),
                        Word("w177_11", "加工", "jiāgōng", "mengolah, memproses", "Kosakata", "这家工厂专门加工水果。", "Zhè jiā gōngchǎng zhuānmén jiāgōng shuǐguǒ.", "Pabrik ini khusus mengolah buah-buahan."),
                        Word("w177_12", "开展", "kāizhǎn", "melaksanakan, mengembangkan", "Kosakata", "这家工厂专门加工水果。", "Zhè jiā gōngchǎng zhuānmén jiāgōng shuǐguǒ.", "Pabrik ini khusus mengolah buah-buahan.")
                    ),
                    exercises = bab177Stage4Part1Exercises,
                    exercisesPart1 = bab177Stage4Part1Exercises,
                    exercisesPart2 = bab177Stage4Part2Exercises
                ),
                Lesson(
                    id = "u177_l5",
                    title = "Kemajuan, Kelebihan & Pameran",
                    subtitle = "Kosakata 发达, 长处, 展览",
                    grammarNote = "Latihan percakapan sehari-hari untuk 发达, 长处, 展览.",
                    newWords = listOf(
                        Word("w177_13", "发达", "fādá", "maju, berkembang pesat", "Kosakata", "这里交通很发达。", "Zhè lǐ jiāotōng hěn fādá.", "Transportasi di sini sangat maju."),
                        Word("w177_14", "长处", "chángchù", "kelebihan, keunggulan", "Kosakata", "每个人都有自己的长处。", "Měigè rén dōu yǒu zìjǐde chángchù.", "Setiap orang memiliki kelebihannya sendiri."),
                        Word("w177_15", "展览", "zhǎnlǎn", "pameran; memamerkan", "Kosakata", "每个人都有自己的长处。", "Měigè rén dōu yǒu zìjǐde chángchù.", "Setiap orang memiliki kelebihannya sendiri.")
                    ),
                    exercises = bab177Stage5Part1Exercises,
                    exercisesPart1 = bab177Stage5Part1Exercises,
                    exercisesPart2 = bab177Stage5Part2Exercises
                ),
                Lesson(
                    id = "u177_l6",
                    title = "Alergi, Kedaluwarsa & Berlebihan",
                    subtitle = "Kosakata 过敏, 过期, 过于",
                    grammarNote = "Latihan percakapan sehari-hari untuk 过敏, 过期, 过于.",
                    newWords = listOf(
                        Word("w177_16", "过敏", "guòmǐn", "alergi", "Kosakata", "我对花粉过敏。", "Wǒ duì huāfěn guòmǐn.", "Saya alergi terhadap serbuk sari."),
                        Word("w177_17", "过期", "guòqī", "kedaluwarsa", "Kosakata", "你不要过于担心这事。", "Nǐbù yào guòyú dānxīn zhè shì.", "Kamu jangan terlalu khawatir tentang hal ini."),
                        Word("w177_18", "过于", "guòyú", "terlalu, berlebihan", "Kosakata", "你不要过于担心这事。", "Nǐbù yào guòyú dānxīn zhè shì.", "Kamu jangan terlalu khawatir tentang hal ini.")
                    ),
                    exercises = bab177Stage6Part1Exercises,
                    exercisesPart1 = bab177Stage6Part1Exercises,
                    exercisesPart2 = bab177Stage6Part2Exercises
                ),
                Lesson(
                    id = "u177_l7",
                    title = "Penggantian & Curah Hujan",
                    subtitle = "Kosakata 更换, 降水",
                    grammarNote = "Latihan percakapan sehari-hari untuk 更换, 降水.",
                    newWords = listOf(
                        Word("w177_19", "更换", "gēnghuàn", "mengganti, menukar", "Kosakata", "我想更换新手机。", "Wǒ xiǎng gēnghuàn xīn shǒujī.", "Saya ingin mengganti dengan ponsel baru."),
                        Word("w177_20", "降水", "jiàngshuǐ", "curah hujan, presipitasi", "Kosakata", "这个密码需要经常更换。", "Zhè gè mìmǎ xūyào jīngcháng gēnghuàn.", "Kata sandi ini perlu sering diganti.")
                    ),
                    exercises = bab177Stage7Part1Exercises,
                    exercisesPart1 = bab177Stage7Part1Exercises,
                    exercisesPart2 = bab177Stage7Part2Exercises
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
                PathNode("u178_n1", "Sebab & Akibat", Color(0xFFBE185D), NodeIconType.CAP, isCompleted = false, lessonId = "u178_l1"),
                PathNode("u178_n2", "Faktor, Alasan & Kesimpulan", Color(0xFFBE185D), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u178_l2"),
                PathNode("u178_n3", "Pengandaian, Waktu & Kesepakatan", Color(0xFFBE185D), NodeIconType.CAP, isCompleted = false, lessonId = "u178_l3"),
                PathNode("u178_n4", "Pendirian, Pengaturan & Kegunaan", Color(0xFFBE185D), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u178_l4"),
                PathNode("u178_n5", "Peristiwa, Topik & Nasihat", Color(0xFFBE185D), NodeIconType.CAP, isCompleted = false, lessonId = "u178_l5"),
                PathNode("u178_n6", "Tatapan, Kejelasan & Perumpamaan", Color(0xFFBE185D), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u178_l6"),
                PathNode("u178_n7", "Lagu & Fotografi", Color(0xFFBE185D), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u178_l7"),
                PathNode("u178_n8", "Kuis Cerita Bab 178", Color(0xFFBE185D), NodeIconType.BOOK, isCompleted = false, lessonId = "u178_l1"),
                PathNode("u178_n9", "Review & Checkpoint Bab 178", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u178_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u178_l1",
                    title = "Sebab & Akibat",
                    subtitle = "Kosakata 导致, 使得, 后果",
                    grammarNote = "Latihan percakapan sehari-hari untuk 导致, 使得, 后果.",
                    newWords = listOf(
                        Word("w178_1", "导致", "dǎozhì", "menyebabkan, mengakibatkan", "Kosakata", "大雨导致堵车了。", "Dàyǔ dǎozhì dǔchē le.", "Hujan deras menyebabkan kemacetan."),
                        Word("w178_2", "使得", "shǐde", "membuat, menyebabkan", "Kosakata", "好天气使得大家都很高兴。", "Hǎo tiānqì shǐde dàjiā dōu hěngāoxìng.", "Cuaca bagus membuat semua orang sangat senang."),
                        Word("w178_3", "后果", "hòuguǒ", "konsekuensi, akibat", "Kosakata", "好天气使得大家都很高兴。", "Hǎo tiānqì shǐde dàjiā dōu hěngāoxìng.", "Cuaca bagus membuat semua orang sangat senang.")
                    ),
                    exercises = bab178Stage1Part1Exercises,
                    exercisesPart1 = bab178Stage1Part1Exercises,
                    exercisesPart2 = bab178Stage1Part2Exercises
                ),
                Lesson(
                    id = "u178_l2",
                    title = "Faktor, Alasan & Kesimpulan",
                    subtitle = "Kosakata 因素, 理由, 由此",
                    grammarNote = "Latihan percakapan sehari-hari untuk 因素, 理由, 由此.",
                    newWords = listOf(
                        Word("w178_4", "因素", "yīnsù", "faktor, unsur", "Kosakata", "你有什么理由？", "Nǐ yǒu shénme lǐyóu?", "Kamu punya alasan apa?"),
                        Word("w178_5", "理由", "lǐyóu", "alasan", "Kosakata", "他每天练习由此进步很快。", "Tāměitiān liànxí yóucǐ jìnbù hěn kuài.", "Ia berlatih setiap hari sehingga kemajuannya sangat cepat."),
                        Word("w178_6", "由此", "yóu cǐ", "dari sini, oleh karena itu", "Kosakata", "他每天练习由此进步很快。", "Tāměitiān liànxí yóucǐ jìnbù hěn kuài.", "Ia berlatih setiap hari sehingga kemajuannya sangat cepat.")
                    ),
                    exercises = bab178Stage2Part1Exercises,
                    exercisesPart1 = bab178Stage2Part1Exercises,
                    exercisesPart2 = bab178Stage2Part2Exercises
                ),
                Lesson(
                    id = "u178_l3",
                    title = "Pengandaian, Waktu & Kesepakatan",
                    subtitle = "Kosakata 假如, 至今, 一致",
                    grammarNote = "Latihan percakapan sehari-hari untuk 假如, 至今, 一致.",
                    newWords = listOf(
                        Word("w178_7", "假如", "jiǎrú", "seandainya, jika", "Kosakata", "大家意见很一致。", "Dàjiā yìjiàn hěn yízhì.", "Pendapat semua orang sangat sejalan."),
                        Word("w178_8", "至今", "zhìjīn", "hingga kini, sampai sekarang", "Kosakata", "假如明天下雨我们就在家。", "Jiǎrú míngtiān xiàyǔ wǒmen jiù zàijiā.", "Seandainya besok hujan, kita di rumah saja."),
                        Word("w178_9", "一致", "yízhì", "seragam, sependapat, konsisten", "Kosakata", "假如明天下雨我们就在家。", "Jiǎrú míngtiān xiàyǔ wǒmen jiù zàijiā.", "Seandainya besok hujan, kita di rumah saja.")
                    ),
                    exercises = bab178Stage3Part1Exercises,
                    exercisesPart1 = bab178Stage3Part1Exercises,
                    exercisesPart2 = bab178Stage3Part2Exercises
                ),
                Lesson(
                    id = "u178_l4",
                    title = "Pendirian, Pengaturan & Kegunaan",
                    subtitle = "Kosakata 设立, 设置, 用途",
                    grammarNote = "Latihan percakapan sehari-hari untuk 设立, 设置, 用途.",
                    newWords = listOf(
                        Word("w178_10", "设立", "shèlì", "mendirikan, membentuk", "Kosakata", "学校设立了奖学金。", "Xuéxiào shèlì le jiǎngxuéjīn.", "Sekolah mendirikan program beasiswa."),
                        Word("w178_11", "设置", "shèzhì", "mengatur, memasang", "Kosakata", "请先设置你的新密码。", "Qǐng xiān shèzhì nǐde xīn mìmǎ.", "Silakan atur kata sandi barumu terlebih dahulu."),
                        Word("w178_12", "用途", "yòngtú", "kegunaan, fungsi", "Kosakata", "请先设置你的新密码。", "Qǐng xiān shèzhì nǐde xīn mìmǎ.", "Silakan atur kata sandi barumu terlebih dahulu.")
                    ),
                    exercises = bab178Stage4Part1Exercises,
                    exercisesPart1 = bab178Stage4Part1Exercises,
                    exercisesPart2 = bab178Stage4Part2Exercises
                ),
                Lesson(
                    id = "u178_l5",
                    title = "Peristiwa, Topik & Nasihat",
                    subtitle = "Kosakata 事件, 题目, 劝",
                    grammarNote = "Latihan percakapan sehari-hari untuk 事件, 题目, 劝.",
                    newWords = listOf(
                        Word("w178_13", "事件", "shìjiàn", "peristiwa, kejadian", "Kosakata", "这道题目很难。", "Zhè dào tímù hěn nán.", "Soal ini sangat sulit."),
                        Word("w178_14", "题目", "tímù", "judul, topik, soal", "Kosakata", "那次事件引起大家注意。", "Nà cì shìjiàn yǐnqǐ dàjiā zhùyì.", "Peristiwa itu menarik perhatian semua orang."),
                        Word("w178_15", "劝", "quàn", "menasihati, membujuk", "Kosakata", "那次事件引起大家注意。", "Nà cì shìjiàn yǐnqǐ dàjiā zhùyì.", "Peristiwa itu menarik perhatian semua orang.")
                    ),
                    exercises = bab178Stage5Part1Exercises,
                    exercisesPart1 = bab178Stage5Part1Exercises,
                    exercisesPart2 = bab178Stage5Part2Exercises
                ),
                Lesson(
                    id = "u178_l6",
                    title = "Tatapan, Kejelasan & Perumpamaan",
                    subtitle = "Kosakata 目光, 模糊, 似的",
                    grammarNote = "Latihan percakapan sehari-hari untuk 目光, 模糊, 似的.",
                    newWords = listOf(
                        Word("w178_16", "目光", "mùguāng", "tatapan, pandangan mata", "Kosakata", "这张照片很模糊。", "Zhè zhāng zhàopiàn hěn móhu.", "Foto ini sangat buram."),
                        Word("w178_17", "模糊", "móhu", "kabur, buram, tidak jelas", "Kosakata", "大家的目光都看向她。", "Dàjiāde mùguāng dōu kàn xiàng tā.", "Tatapan semua orang mengarah padanya."),
                        Word("w178_18", "似的", "shìde", "seperti, bagaikan", "Kosakata", "大家的目光都看向她。", "Dàjiāde mùguāng dōu kàn xiàng tā.", "Tatapan semua orang mengarah padanya.")
                    ),
                    exercises = bab178Stage6Part1Exercises,
                    exercisesPart1 = bab178Stage6Part1Exercises,
                    exercisesPart2 = bab178Stage6Part2Exercises
                ),
                Lesson(
                    id = "u178_l7",
                    title = "Lagu & Fotografi",
                    subtitle = "Kosakata 歌曲, 摄影",
                    grammarNote = "Latihan percakapan sehari-hari untuk 歌曲, 摄影.",
                    newWords = listOf(
                        Word("w178_19", "歌曲", "gēqǔ", "lagu", "Kosakata", "这首歌曲很好听。", "Zhè shǒu gēqǔ hěn hǎotīng.", "Lagu ini sangat enak didengar."),
                        Word("w178_20", "摄影", "shèyǐng", "fotografi, memotret", "Kosakata", "我每天听中文歌曲练习。", "Wǒ měitiān tīng Zhōngwén gēqǔ liànxí.", "Saya mendengarkan lagu Mandarin setiap hari untuk berlatih.")
                    ),
                    exercises = bab178Stage7Part1Exercises,
                    exercisesPart1 = bab178Stage7Part1Exercises,
                    exercisesPart2 = bab178Stage7Part2Exercises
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
                PathNode("u179_n1", "Perbandingan & Perbedaan", Color(0xFF1D4ED8), NodeIconType.CAP, isCompleted = false, lessonId = "u179_l1"),
                PathNode("u179_n2", "Kemiripan & Perumpamaan", Color(0xFF1D4ED8), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u179_l2"),
                PathNode("u179_n3", "Tingkat, Derajat & Kesulitan", Color(0xFF1D4ED8), NodeIconType.CAP, isCompleted = false, lessonId = "u179_l3"),
                PathNode("u179_n4", "Intensitas & Penguatan", Color(0xFF1D4ED8), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u179_l4"),
                PathNode("u179_n5", "Skala Sangat & Berlebihan", Color(0xFF1D4ED8), NodeIconType.CAP, isCompleted = false, lessonId = "u179_l5"),
                PathNode("u179_n6", "Perbandingan Relatif & Bagian Lain", Color(0xFF1D4ED8), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u179_l6"),
                PathNode("u179_n7", "Masing-Masing & SIM", Color(0xFF1D4ED8), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u179_l7"),
                PathNode("u179_n8", "Kuis Cerita Bab 179", Color(0xFF1D4ED8), NodeIconType.BOOK, isCompleted = false, lessonId = "u179_l1"),
                PathNode("u179_n9", "Review & Checkpoint Bab 179", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u179_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u179_l1",
                    title = "Perbandingan & Perbedaan",
                    subtitle = "Kosakata 对比, 差别, 相对",
                    grammarNote = "Latihan percakapan sehari-hari untuk 对比, 差别, 相对.",
                    newWords = listOf(
                        Word("w179_1", "对比", "duìbǐ", "membandingkan; perbandingan, kontras", "Kosakata", "两个颜色差别大。", "Liǎng gè yánsè chābié dà.", "Perbedaan kedua warna itu besar."),
                        Word("w179_2", "差别", "chābié", "perbedaan", "Kosakata", "我们可以对比这两本书。", "Wǒmen kěyǐ duìbǐ zhè liǎngběn shū.", "Kita bisa membandingkan kedua buku ini."),
                        Word("w179_3", "相对", "xiāngduì", "relatif; saling berhadapan", "Kosakata", "我们可以对比这两本书。", "Wǒmen kěyǐ duìbǐ zhè liǎngběn shū.", "Kita bisa membandingkan kedua buku ini.")
                    ),
                    exercises = bab179Stage1Part1Exercises,
                    exercisesPart1 = bab179Stage1Part1Exercises,
                    exercisesPart2 = bab179Stage1Part2Exercises
                ),
                Lesson(
                    id = "u179_l2",
                    title = "Kemiripan & Perumpamaan",
                    subtitle = "Kosakata 相似, 类似, 比喻",
                    grammarNote = "Latihan percakapan sehari-hari untuk 相似, 类似, 比喻.",
                    newWords = listOf(
                        Word("w179_4", "相似", "xiāngsì", "mirip, serupa", "Kosakata", "他们性格很相似。", "Tāmen xìnggé hěn xiāngsì.", "Sifat mereka sangat mirip."),
                        Word("w179_5", "类似", "lèisì", "mirip, serupa", "Kosakata", "我以前也遇到类似问题。", "Wǒ yǐqián yě yùdào lèisì wèntí.", "Sebelumnya saya juga pernah menemui masalah serupa."),
                        Word("w179_6", "比喻", "bǐyù", "perumpamaan, metafora; mengumpamakan", "Kosakata", "我以前也遇到类似问题。", "Wǒ yǐqián yě yùdào lèisì wèntí.", "Sebelumnya saya juga pernah menemui masalah serupa.")
                    ),
                    exercises = bab179Stage2Part1Exercises,
                    exercisesPart1 = bab179Stage2Part1Exercises,
                    exercisesPart2 = bab179Stage2Part2Exercises
                ),
                Lesson(
                    id = "u179_l3",
                    title = "Tingkat, Derajat & Kesulitan",
                    subtitle = "Kosakata 程度, 度, 难度",
                    grammarNote = "Latihan percakapan sehari-hari untuk 程度, 度, 难度.",
                    newWords = listOf(
                        Word("w179_7", "程度", "chéngdù", "tingkat, taraf, derajat", "Kosakata", "今天气温二十度。", "Jīntiān qìwēn èrshí dù.", "Suhu udara hari ini dua puluh derajat."),
                        Word("w179_8", "度", "dù", "derajat, kadar; melewati (waktu)", "Kosakata", "他的汉语程度很高。", "Tā de Hànyǔ chéngdù hěn gāo.", "Tingkat bahasa Mandarinnya sangat tinggi."),
                        Word("w179_9", "难度", "nándù", "tingkat kesulitan", "Kosakata", "他的汉语程度很高。", "Tā de Hànyǔ chéngdù hěn gāo.", "Tingkat bahasa Mandarinnya sangat tinggi.")
                    ),
                    exercises = bab179Stage3Part1Exercises,
                    exercisesPart1 = bab179Stage3Part1Exercises,
                    exercisesPart2 = bab179Stage3Part2Exercises
                ),
                Lesson(
                    id = "u179_l4",
                    title = "Intensitas & Penguatan",
                    subtitle = "Kosakata 强度, 强烈, 增强",
                    grammarNote = "Latihan percakapan sehari-hari untuk 强度, 强烈, 增强.",
                    newWords = listOf(
                        Word("w179_10", "强度", "qiángdù", "intensitas, kekuatan", "Kosakata", "外面阳光很强烈。", "Wàimiàn yángguāng hěn qiángliè.", "Sinar matahari di luar sangat terik."),
                        Word("w179_11", "强烈", "qiángliè", "kuat, tajam, intens", "Kosakata", "今天的运动强度很大。", "Jīntiān de yùndòng qiángdù hěn dà.", "Intensitas olahraga hari ini sangat besar."),
                        Word("w179_12", "增强", "zēngqiáng", "memperkuat, meningkatkan", "Kosakata", "今天的运动强度很大。", "Jīntiān de yùndòng qiángdù hěn dà.", "Intensitas olahraga hari ini sangat besar.")
                    ),
                    exercises = bab179Stage4Part1Exercises,
                    exercisesPart1 = bab179Stage4Part1Exercises,
                    exercisesPart2 = bab179Stage4Part2Exercises
                ),
                Lesson(
                    id = "u179_l5",
                    title = "Skala Sangat & Berlebihan",
                    subtitle = "Kosakata 极其, 过度, 相当",
                    grammarNote = "Latihan percakapan sehari-hari untuk 极其, 过度, 相当.",
                    newWords = listOf(
                        Word("w179_13", "极其", "jíqí", "sangat, amat sangat", "Kosakata", "那里风景极其美。", "Nà lǐ fēngjǐng jíqí měi.", "Pemandangan di sana amat sangat indah."),
                        Word("w179_14", "过度", "guòdù", "berlebihan, melampaui batas", "Kosakata", "过度工作对身体不好。", "Guòdù gōngzuò duì shēntǐ bù hǎo.", "Bekerja berlebihan tidak baik untuk tubuh."),
                        Word("w179_15", "相当", "xiāngdāng", "cukup, lumayan; sepadan", "Kosakata", "过度工作对身体不好。", "Guòdù gōngzuò duì shēntǐ bù hǎo.", "Bekerja berlebihan tidak baik untuk tubuh.")
                    ),
                    exercises = bab179Stage5Part1Exercises,
                    exercisesPart1 = bab179Stage5Part1Exercises,
                    exercisesPart2 = bab179Stage5Part2Exercises
                ),
                Lesson(
                    id = "u179_l6",
                    title = "Perbandingan Relatif & Bagian Lain",
                    subtitle = "Kosakata 较, 其, 其余",
                    grammarNote = "Latihan percakapan sehari-hari untuk 较, 其, 其余.",
                    newWords = listOf(
                        Word("w179_16", "较", "jiào", "cukup, relatif, agak", "Kosakata", "今天天气较热。", "Jīntiān tiānqì jiào rè.", "Cuaca hari ini cukup panas."),
                        Word("w179_17", "其", "qí", "-nya, itu, tersebut", "Kosakata", "这家店离地铁站较近。", "Zhèjiā diàn lí dìtiězhàn jiào jìn.", "Toko ini cukup dekat dari stasiun kereta bawah tanah."),
                        Word("w179_18", "其余", "qíyú", "sisanya, yang lainnya", "Kosakata", "这家店离地铁站较近。", "Zhèjiā diàn lí dìtiězhàn jiào jìn.", "Toko ini cukup dekat dari stasiun kereta bawah tanah.")
                    ),
                    exercises = bab179Stage6Part1Exercises,
                    exercisesPart1 = bab179Stage6Part1Exercises,
                    exercisesPart2 = bab179Stage6Part2Exercises
                ),
                Lesson(
                    id = "u179_l7",
                    title = "Masing-Masing & SIM",
                    subtitle = "Kosakata 分别, 驾照",
                    grammarNote = "Latihan percakapan sehari-hari untuk 分别, 驾照.",
                    newWords = listOf(
                        Word("w179_19", "分别", "fēnbié", "masing-masing; berpisah; perbedaan", "Kosakata", "哥哥有驾照了。", "Gēge yǒu jiàzhào le.", "Kakak laki-laki sudah punya SIM."),
                        Word("w179_20", "驾照", "jiàzhào", "SIM (Surat Izin Mengemudi)", "Kosakata", "我今年打算去考驾照。", "Wǒ jīnnián dǎsuàn qù kǎo jiàzhào.", "Tahun ini saya berencana mengikuti ujian SIM.")
                    ),
                    exercises = bab179Stage7Part1Exercises,
                    exercisesPart1 = bab179Stage7Part1Exercises,
                    exercisesPart2 = bab179Stage7Part2Exercises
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
                PathNode("u180_n1", "Keseluruhan & Total", Color(0xFF0369A1), NodeIconType.CAP, isCompleted = false, lessonId = "u180_l1"),
                PathNode("u180_n2", "Jumlah, Satuan Tunggal & Baris", Color(0xFF0369A1), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u180_l2"),
                PathNode("u180_n3", "Kelompok, Kawanan & Gelombang", Color(0xFF0369A1), NodeIconType.CAP, isCompleted = false, lessonId = "u180_l3"),
                PathNode("u180_n4", "Buku, Episode & Set", Color(0xFF0369A1), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u180_l4"),
                PathNode("u180_n5", "Pasangan, Benda Panjang & Ramping", Color(0xFF0369A1), NodeIconType.CAP, isCompleted = false, lessonId = "u180_l5"),
                PathNode("u180_n6", "Bunga, Pesawat & Barisan", Color(0xFF0369A1), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u180_l6"),
                PathNode("u180_n7", "Tumpukan & Hambatan", Color(0xFF0369A1), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u180_l7"),
                PathNode("u180_n8", "Kuis Cerita Bab 180", Color(0xFF0369A1), NodeIconType.BOOK, isCompleted = false, lessonId = "u180_l1"),
                PathNode("u180_n9", "Review & Checkpoint Bab 180", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u180_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u180_l1",
                    title = "Keseluruhan & Total",
                    subtitle = "Kosakata 全体, 整体, 总体",
                    grammarNote = "Latihan percakapan sehari-hari untuk 全体, 整体, 总体.",
                    newWords = listOf(
                        Word("w180_1", "全体", "quántǐ", "seluruh, segenap", "Kosakata", "全体同学都来了。", "Quántǐ tóngxué dōu lái le.", "Seluruh teman sekelas sudah datang."),
                        Word("w180_2", "整体", "zhěngtǐ", "keseluruhan, utuh", "Kosakata", "总体来说这里很方便。", "Zǒngtǐ lái shuō zhèlǐ hěn fāngbiàn.", "Secara keseluruhan, di sini sangat praktis."),
                        Word("w180_3", "总体", "zǒngtǐ", "secara keseluruhan, umum", "Kosakata", "总体来说这里很方便。", "Zǒngtǐ lái shuō zhèlǐ hěn fāngbiàn.", "Secara keseluruhan, di sini sangat praktis.")
                    ),
                    exercises = bab180Stage1Part1Exercises,
                    exercisesPart1 = bab180Stage1Part1Exercises,
                    exercisesPart2 = bab180Stage1Part2Exercises
                ),
                Lesson(
                    id = "u180_l2",
                    title = "Jumlah, Satuan Tunggal & Baris",
                    subtitle = "Kosakata 量, 总数, 单",
                    grammarNote = "Latihan percakapan sehari-hari untuk 量, 总数, 单.",
                    newWords = listOf(
                        Word("w180_4", "量", "liàng", "jumlah, kuantitas", "Kosakata", "这份菜量很大。", "Zhèfèn cài liàng hěn dà.", "Porsi masakan ini sangat banyak."),
                        Word("w180_5", "总数", "zǒngshù", "jumlah total", "Kosakata", "我们班的学生总数是三十。", "Wǒmen bānde xuésheng zǒngshù shì sānshí.", "Jumlah total siswa di kelas kami adalah tiga puluh."),
                        Word("w180_6", "单", "dān", "tunggal, sendiri; daftar, formulir", "Kosakata", "我们班的学生总数是三十。", "Wǒmen bānde xuésheng zǒngshù shì sānshí.", "Jumlah total siswa di kelas kami adalah tiga puluh.")
                    ),
                    exercises = bab180Stage2Part1Exercises,
                    exercisesPart1 = bab180Stage2Part1Exercises,
                    exercisesPart2 = bab180Stage2Part2Exercises
                ),
                Lesson(
                    id = "u180_l3",
                    title = "Kelompok, Kawanan & Gelombang",
                    subtitle = "Kosakata 群, 伙, 批",
                    grammarNote = "Latihan percakapan sehari-hari untuk 群, 伙, 批.",
                    newWords = listOf(
                        Word("w180_7", "群", "qún", "kawanan, gerombolan, kelompok", "Kosakata", "一群孩子在玩。", "Yī qún háizi zài wán.", "Sekelompok anak sedang bermain."),
                        Word("w180_8", "伙", "huǒ", "kelompok, rombongan", "Kosakata", "那伙年轻人正在打篮球。", "Nà huǒ niánqīngrén zhèngzài dǎ lánqiú.", "Rombongan anak muda itu sedang bermain basket."),
                        Word("w180_9", "批", "pī", "kata bantu bilangan untuk gelombang/kelompok barang", "Kosakata", "那伙年轻人正在打篮球。", "Nà huǒ niánqīngrén zhèngzài dǎ lánqiú.", "Rombongan anak muda itu sedang bermain basket.")
                    ),
                    exercises = bab180Stage3Part1Exercises,
                    exercisesPart1 = bab180Stage3Part1Exercises,
                    exercisesPart2 = bab180Stage3Part2Exercises
                ),
                Lesson(
                    id = "u180_l4",
                    title = "Buku, Episode & Set",
                    subtitle = "Kosakata 册, 集, 套",
                    grammarNote = "Latihan percakapan sehari-hari untuk 册, 集, 套.",
                    newWords = listOf(
                        Word("w180_10", "册", "cè", "kata bantu bilangan untuk buku atau jilid", "Kosakata", "我买了一套衣服。", "Wǒ mǎi le yītào yīfu.", "Saya membeli satu stel pakaian."),
                        Word("w180_11", "集", "jí", "episode, jilid; kumpulan", "Kosakata", "这套汉语书一共有三册。", "Zhètào Hànyǔ shū yígòng yǒusān cè.", "Satu set buku Mandarin ini seluruhnya ada tiga jilid."),
                        Word("w180_12", "套", "tào", "set, stel, perangkat", "Kosakata", "这套汉语书一共有三册。", "Zhètào Hànyǔ shū yígòng yǒusān cè.", "Satu set buku Mandarin ini seluruhnya ada tiga jilid.")
                    ),
                    exercises = bab180Stage4Part1Exercises,
                    exercisesPart1 = bab180Stage4Part1Exercises,
                    exercisesPart2 = bab180Stage4Part2Exercises
                ),
                Lesson(
                    id = "u180_l5",
                    title = "Pasangan, Benda Panjang & Ramping",
                    subtitle = "Kosakata 副, 根, 支",
                    grammarNote = "Latihan percakapan sehari-hari untuk 副, 根, 支.",
                    newWords = listOf(
                        Word("w180_13", "副", "fù", "kata bantu bilangan untuk pasangan atau perangkat", "Kosakata", "我有一副眼镜。", "Wǒ yǒu yī fù yǎnjìng.", "Saya punya sepasang kacamata."),
                        Word("w180_14", "根", "gēn", "akar; kata bantu bilangan untuk benda panjang tipis", "Kosakata", "妈妈给我买了一根香蕉。", "Māma gěi wǒmǎile yī gēn xiāngjiāo.", "Ibu membelikan saya sebuah pisang."),
                        Word("w180_15", "支", "zhī", "kata bantu bilangan untuk benda panjang ramping", "Kosakata", "妈妈给我买了一根香蕉。", "Māma gěi wǒmǎile yī gēn xiāngjiāo.", "Ibu membelikan saya sebuah pisang.")
                    ),
                    exercises = bab180Stage5Part1Exercises,
                    exercisesPart1 = bab180Stage5Part1Exercises,
                    exercisesPart2 = bab180Stage5Part2Exercises
                ),
                Lesson(
                    id = "u180_l6",
                    title = "Bunga, Pesawat & Barisan",
                    subtitle = "Kosakata 朵, 架, 行",
                    grammarNote = "Latihan percakapan sehari-hari untuk 朵, 架, 行.",
                    newWords = listOf(
                        Word("w180_16", "朵", "duǒ", "kata bantu bilangan untuk bunga atau awan", "Kosakata", "那朵花真漂亮。", "Nà duǒ huā zhēn piàoliang.", "Sekuntum bunga itu sungguh cantik."),
                        Word("w180_17", "架", "jià", "rak, rangka; kata bantu bilangan untuk pesawat", "Kosakata", "请大家一起读第三行。", "Qǐng dàjiā yìqǐ dúdì sān háng.", "Silakan semuanya membaca baris ketiga bersama-sama."),
                        Word("w180_18", "行", "háng", "baris, deret; bidang usaha", "Kosakata", "请大家一起读第三行。", "Qǐng dàjiā yìqǐ dúdì sān háng.", "Silakan semuanya membaca baris ketiga bersama-sama.")
                    ),
                    exercises = bab180Stage6Part1Exercises,
                    exercisesPart1 = bab180Stage6Part1Exercises,
                    exercisesPart2 = bab180Stage6Part2Exercises
                ),
                Lesson(
                    id = "u180_l7",
                    title = "Tumpukan & Hambatan",
                    subtitle = "Kosakata 堆, 堵",
                    grammarNote = "Latihan percakapan sehari-hari untuk 堆, 堵.",
                    newWords = listOf(
                        Word("w180_19", "堆", "duī", "tumpukan; menumpuk", "Kosakata", "前面路堵了。", "Qiánmiàn lù dǔ le.", "Jalan di depan macet."),
                        Word("w180_20", "堵", "dǔ", "macet, tersumbat; kata bantu bilangan untuk dinding", "Kosakata", "早上上班路上很堵。", "Zǎoshang shàngbān lù shàng hěn dǔ.", "Pagi hari jalan menuju kantor sangat macet.")
                    ),
                    exercises = bab180Stage7Part1Exercises,
                    exercisesPart1 = bab180Stage7Part1Exercises,
                    exercisesPart2 = bab180Stage7Part2Exercises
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
                PathNode("u181_n1", "Kepastian & Keniscayaan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u181_l1"),
                PathNode("u181_n2", "Kebenaran & Kemutlakan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u181_l2"),
                PathNode("u181_n3", "Kemungkinan & Keraguan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u181_l3"),
                PathNode("u181_n4", "Prediksi & Perkiraan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u181_l4"),
                PathNode("u181_n5", "Kejelasan, Keandalan & Penolakan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u181_l5"),
                PathNode("u181_n6", "Stabilitas, Rutinitas & Ketetapan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u181_l6"),
                PathNode("u181_n7", "Kebutuhan Pokok & Penyusunan", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u181_l7"),
                PathNode("u181_n8", "Kuis Cerita Bab 181", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u181_l1"),
                PathNode("u181_n9", "Review & Checkpoint Bab 181", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u181_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u181_l1",
                    title = "Kepastian & Keniscayaan",
                    subtitle = "Kosakata 必, 必然, 确定",
                    grammarNote = "Latihan percakapan sehari-hari untuk 必, 必然, 确定.",
                    newWords = listOf(
                        Word("w181_1", "必", "bì", "pasti, niscaya", "Kosakata", "时间已经确定了。", "Shíjiān yǐjīng quèdìng le.", "Waktunya sudah dipastikan."),
                        Word("w181_2", "必然", "bìrán", "pasti, tak terelakkan", "Kosakata", "这是必然的结果。", "Zhè shì bìrán de jiéguǒ.", "Ini adalah hasil yang tak terelakkan."),
                        Word("w181_3", "确定", "quèdìng", "pasti, memastikan", "Kosakata", "这是必然的结果。", "Zhè shì bìrán de jiéguǒ.", "Ini adalah hasil yang tak terelakkan.")
                    ),
                    exercises = bab181Stage1Part1Exercises,
                    exercisesPart1 = bab181Stage1Part1Exercises,
                    exercisesPart2 = bab181Stage1Part2Exercises
                ),
                Lesson(
                    id = "u181_l2",
                    title = "Kebenaran & Kemutlakan",
                    subtitle = "Kosakata 的确, 绝对, 简直",
                    grammarNote = "Latihan percakapan sehari-hari untuk 的确, 绝对, 简直.",
                    newWords = listOf(
                        Word("w181_4", "的确", "díquè", "memang, sungguh", "Kosakata", "他的确很聪明。", "Tā díquè hěn cōngming.", "Ia memang sangat pintar."),
                        Word("w181_5", "绝对", "juéduì", "mutlak, sama sekali", "Kosakata", "这件事绝对没问题。", "Zhè jiàn shì juéduì méi wèntí.", "Hal ini sama sekali tidak ada masalah."),
                        Word("w181_6", "简直", "jiǎnzhí", "benar-benar, sungguh", "Kosakata", "这件事绝对没问题。", "Zhè jiàn shì juéduì méi wèntí.", "Hal ini sama sekali tidak ada masalah.")
                    ),
                    exercises = bab181Stage2Part1Exercises,
                    exercisesPart1 = bab181Stage2Part1Exercises,
                    exercisesPart2 = bab181Stage2Part2Exercises
                ),
                Lesson(
                    id = "u181_l3",
                    title = "Kemungkinan & Keraguan",
                    subtitle = "Kosakata 或许, 说不定, 疑问",
                    grammarNote = "Latihan percakapan sehari-hari untuk 或许, 说不定, 疑问.",
                    newWords = listOf(
                        Word("w181_7", "或许", "huòxǔ", "mungkin, barangkali", "Kosakata", "明天或许会下雨。", "Míngtiān huòxǔ huì xiàyǔ.", "Besok mungkin akan turun hujan."),
                        Word("w181_8", "说不定", "shuōbudìng", "mungkin saja, siapa tahu", "Kosakata", "他说不定已经回家了。", "Tā shuōbudìng yǐjīng huí jiā le.", "Siapa tahu ia sudah pulang ke rumah."),
                        Word("w181_9", "疑问", "yíwèn", "keraguan, pertanyaan", "Kosakata", "他说不定已经回家了。", "Tā shuōbudìng yǐjīng huí jiā le.", "Siapa tahu ia sudah pulang ke rumah.")
                    ),
                    exercises = bab181Stage3Part1Exercises,
                    exercisesPart1 = bab181Stage3Part1Exercises,
                    exercisesPart2 = bab181Stage3Part2Exercises
                ),
                Lesson(
                    id = "u181_l4",
                    title = "Prediksi & Perkiraan",
                    subtitle = "Kosakata 预测, 预计, 可见",
                    grammarNote = "Latihan percakapan sehari-hari untuk 预测, 预计, 可见.",
                    newWords = listOf(
                        Word("w181_10", "预测", "yùcè", "memprediksi, meramalkan", "Kosakata", "天气很难预测。", "Tiānqì hěn nán yùcè.", "Cuaca sangat sulit diprediksi."),
                        Word("w181_11", "预计", "yùjì", "memperkirakan, mengestimasi", "Kosakata", "由此可见他非常努力。", "Yóucǐ kějiàn tā fēicháng nǔlì.", "Dari sini terlihat jelas bahwa ia sangat giat."),
                        Word("w181_12", "可见", "kějiàn", "terlihat jelas, tampak bahwa", "Kosakata", "由此可见他非常努力。", "Yóucǐ kějiàn tā fēicháng nǔlì.", "Dari sini terlihat jelas bahwa ia sangat giat.")
                    ),
                    exercises = bab181Stage4Part1Exercises,
                    exercisesPart1 = bab181Stage4Part1Exercises,
                    exercisesPart2 = bab181Stage4Part2Exercises
                ),
                Lesson(
                    id = "u181_l5",
                    title = "Kejelasan, Keandalan & Penolakan",
                    subtitle = "Kosakata 明确, 可靠, 否定",
                    grammarNote = "Latihan percakapan sehari-hari untuk 明确, 可靠, 否定.",
                    newWords = listOf(
                        Word("w181_13", "明确", "míngquè", "jelas, tegas; memperjelas", "Kosakata", "他是可靠的人。", "Tā shì kěkào de rén.", "Ia adalah orang yang dapat diandalkan."),
                        Word("w181_14", "可靠", "kěkào", "dapat diandalkan, terpercaya", "Kosakata", "大家否定了这个想法。", "Dàjiā fǒudìng le zhè gè xiǎngfǎ.", "Semua orang menolak gagasan ini."),
                        Word("w181_15", "否定", "fǒudìng", "menyangkal, menolak; negatif", "Kosakata", "大家否定了这个想法。", "Dàjiā fǒudìng le zhè gè xiǎngfǎ.", "Semua orang menolak gagasan ini.")
                    ),
                    exercises = bab181Stage5Part1Exercises,
                    exercisesPart1 = bab181Stage5Part1Exercises,
                    exercisesPart2 = bab181Stage5Part2Exercises
                ),
                Lesson(
                    id = "u181_l6",
                    title = "Stabilitas, Rutinitas & Ketetapan",
                    subtitle = "Kosakata 稳定, 定期, 固定",
                    grammarNote = "Latihan percakapan sehari-hari untuk 稳定, 定期, 固定.",
                    newWords = listOf(
                        Word("w181_16", "稳定", "wěndìng", "stabil; menstabilkan", "Kosakata", "他的工作很稳定。", "Tā de gōngzuò hěn wěndìng.", "Pekerjaannya sangat stabil."),
                        Word("w181_17", "定期", "dìngqī", "berkala, rutin", "Kosakata", "我们每周有固定会议。", "Wǒmen měizhōu yǒu gùdìng huìyì.", "Kami punya rapat tetap setiap minggu."),
                        Word("w181_18", "固定", "gùdìng", "tetap, tidak berubah; mengencangkan", "Kosakata", "我们每周有固定会议。", "Wǒmen měizhōu yǒu gùdìng huìyì.", "Kami punya rapat tetap setiap minggu.")
                    ),
                    exercises = bab181Stage6Part1Exercises,
                    exercisesPart1 = bab181Stage6Part1Exercises,
                    exercisesPart2 = bab181Stage6Part2Exercises
                ),
                Lesson(
                    id = "u181_l7",
                    title = "Kebutuhan Pokok & Penyusunan",
                    subtitle = "Kosakata 必需, 制定",
                    grammarNote = "Latihan percakapan sehari-hari untuk 必需, 制定.",
                    newWords = listOf(
                        Word("w181_19", "必需", "bìxū", "sangat diperlukan, wajib ada", "Kosakata", "水是生活必需的。", "Shuǐ shì shēnghuó bìxū de.", "Air sangat diperlukan dalam kehidupan."),
                        Word("w181_20", "制定", "zhìdìng", "merumuskan, menyusun", "Kosakata", "学校制定了新的规定。", "Xuéxiào zhìdìng le xīn de guīdìng.", "Sekolah menyusun peraturan baru.")
                    ),
                    exercises = bab181Stage7Part1Exercises,
                    exercisesPart1 = bab181Stage7Part1Exercises,
                    exercisesPart2 = bab181Stage7Part2Exercises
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
                PathNode("u182_n1", "Penghubung & Tambahan", Color(0xFF0E7490), NodeIconType.CAP, isCompleted = false, lessonId = "u182_l1"),
                PathNode("u182_n2", "Sebab-Akibat & Transisi", Color(0xFF0E7490), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u182_l2"),
                PathNode("u182_n3", "Pengandaian & Alternatif", Color(0xFF0E7490), NodeIconType.CAP, isCompleted = false, lessonId = "u182_l3"),
                PathNode("u182_n4", "Koneksi, Kedekatan & Penggerak", Color(0xFF0E7490), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u182_l4"),
                PathNode("u182_n5", "Pengulangan, Salinan & Penyimpanan", Color(0xFF0E7490), NodeIconType.CAP, isCompleted = false, lessonId = "u182_l5"),
                PathNode("u182_n6", "Penugasan, Pemindahan & Jenis", Color(0xFF0E7490), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u182_l6"),
                PathNode("u182_n7", "Tatapan & Ketidakberdayaan", Color(0xFF0E7490), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u182_l7"),
                PathNode("u182_n8", "Kuis Cerita Bab 182", Color(0xFF0E7490), NodeIconType.BOOK, isCompleted = false, lessonId = "u182_l1"),
                PathNode("u182_n9", "Review & Checkpoint Bab 182", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u182_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u182_l1",
                    title = "Penghubung & Tambahan",
                    subtitle = "Kosakata 及, 以及, 或是",
                    grammarNote = "Latihan percakapan sehari-hari untuk 及, 以及, 或是.",
                    newWords = listOf(
                        Word("w182_1", "及", "jí", "dan, serta", "Kosakata", "喝茶或是咖啡？", "Hē chá huòshì kāfēi?", "Minum teh atau kopi?"),
                        Word("w182_2", "以及", "yǐjí", "serta, dan", "Kosakata", "我喜欢唱歌以及跳舞。", "Wǒ xǐhuan chànggē yǐjí tiàowǔ.", "Saya suka menyanyi serta menari."),
                        Word("w182_3", "或是", "huòshì", "atau", "Kosakata", "我喜欢唱歌以及跳舞。", "Wǒ xǐhuan chànggē yǐjí tiàowǔ.", "Saya suka menyanyi serta menari.")
                    ),
                    exercises = bab182Stage1Part1Exercises,
                    exercisesPart1 = bab182Stage1Part1Exercises,
                    exercisesPart2 = bab182Stage1Part2Exercises
                ),
                Lesson(
                    id = "u182_l2",
                    title = "Sebab-Akibat & Transisi",
                    subtitle = "Kosakata 从而, 因而, 同",
                    grammarNote = "Latihan percakapan sehari-hari untuk 从而, 因而, 同.",
                    newWords = listOf(
                        Word("w182_4", "从而", "cóng’ér", "sehingga, dengan demikian", "Kosakata", "我们是同班同学。", "Wǒmen shì tóng bān tóngxué.", "Kami adalah teman sekelas."),
                        Word("w182_5", "因而", "yīn’ér", "oleh karena itu, sehingga", "Kosakata", "多练习从而提高汉语水平。", "Duō liànxí cóng’ér tígāo Hànyǔ shuǐpíng.", "Banyak berlatih sehingga meningkatkan kemampuan bahasa Mandarin."),
                        Word("w182_6", "同", "tóng", "sama; bersama, dengan", "Kosakata", "多练习从而提高汉语水平。", "Duō liànxí cóng’ér tígāo Hànyǔ shuǐpíng.", "Banyak berlatih sehingga meningkatkan kemampuan bahasa Mandarin.")
                    ),
                    exercises = bab182Stage2Part1Exercises,
                    exercisesPart1 = bab182Stage2Part1Exercises,
                    exercisesPart2 = bab182Stage2Part2Exercises
                ),
                Lesson(
                    id = "u182_l3",
                    title = "Pengandaian & Alternatif",
                    subtitle = "Kosakata 不然, 要不, 要不是",
                    grammarNote = "Latihan percakapan sehari-hari untuk 不然, 要不, 要不是.",
                    newWords = listOf(
                        Word("w182_7", "不然", "bùrán", "kalau tidak, jika tidak", "Kosakata", "快走不然迟到了。", "Kuài zǒu bùrán chídào le.", "Cepat jalan, kalau tidak nanti terlambat."),
                        Word("w182_8", "要不", "yàobù", "kalau tidak, bagaimana kalau", "Kosakata", "要不是你我就忘记了。", "Yàobúshì nǐ wǒ jiù wàngjì le.", "Kalau bukan karena kamu, saya pasti sudah lupa."),
                        Word("w182_9", "要不是", "yàobúshì", "kalau bukan karena", "Kosakata", "要不是你我就忘记了。", "Yàobúshì nǐ wǒ jiù wàngjì le.", "Kalau bukan karena kamu, saya pasti sudah lupa.")
                    ),
                    exercises = bab182Stage3Part1Exercises,
                    exercisesPart1 = bab182Stage3Part1Exercises,
                    exercisesPart2 = bab182Stage3Part2Exercises
                ),
                Lesson(
                    id = "u182_l4",
                    title = "Koneksi, Kedekatan & Penggerak",
                    subtitle = "Kosakata 连接, 接近, 带动",
                    grammarNote = "Latihan percakapan sehari-hari untuk 连接, 接近, 带动.",
                    newWords = listOf(
                        Word("w182_10", "连接", "liánjiē", "menghubungkan, menyambung", "Kosakata", "手机连接了网络。", "Shǒujī liánjiē le wǎngluò.", "Ponsel sudah terhubung ke jaringan."),
                        Word("w182_11", "接近", "jiējìn", "mendekati, hampir", "Kosakata", "这座桥连接两个城市。", "Zhèzuò qiáo liánjiē liǎng gè chéngshí.", "Jembatan ini menghubungkan dua kota."),
                        Word("w182_12", "带动", "dàidòng", "mendorong, menggerakkan", "Kosakata", "这座桥连接两个城市。", "Zhèzuò qiáo liánjiē liǎng gè chéngshí.", "Jembatan ini menghubungkan dua kota.")
                    ),
                    exercises = bab182Stage4Part1Exercises,
                    exercisesPart1 = bab182Stage4Part1Exercises,
                    exercisesPart2 = bab182Stage4Part2Exercises
                ),
                Lesson(
                    id = "u182_l5",
                    title = "Pengulangan, Salinan & Penyimpanan",
                    subtitle = "Kosakata 反复, 复制, 保留",
                    grammarNote = "Latihan percakapan sehari-hari untuk 反复, 复制, 保留.",
                    newWords = listOf(
                        Word("w182_13", "反复", "fǎnfù", "berulang kali; mengulang", "Kosakata", "请保留这张票。", "Qǐng bǎoliú zhè zhāng piào.", "Tolong simpan tiket ini."),
                        Word("w182_14", "复制", "fùzhì", "menyalin, menggandakan", "Kosakata", "请帮我复制这份文件。", "Qǐng bāng wǒ fùzhì zhèfèn wénjiàn.", "Tolong bantu saya menyalin dokumen ini."),
                        Word("w182_15", "保留", "bǎoliú", "mempertahankan, menyimpan", "Kosakata", "请帮我复制这份文件。", "Qǐng bāng wǒ fùzhì zhèfèn wénjiàn.", "Tolong bantu saya menyalin dokumen ini.")
                    ),
                    exercises = bab182Stage5Part1Exercises,
                    exercisesPart1 = bab182Stage5Part1Exercises,
                    exercisesPart2 = bab182Stage5Part2Exercises
                ),
                Lesson(
                    id = "u182_l6",
                    title = "Penugasan, Pemindahan & Jenis",
                    subtitle = "Kosakata 派, 调, 类",
                    grammarNote = "Latihan percakapan sehari-hari untuk 派, 调, 类.",
                    newWords = listOf(
                        Word("w182_16", "派", "pài", "mengutus, mengirim; golongan", "Kosakata", "公司派他去北京。", "Gōngsī pài tā qù Běijīng.", "Perusahaan mengutusnya pergi ke Beijing."),
                        Word("w182_17", "调", "diào", "memindahkan, menugaskan; nada", "Kosakata", "他最近调到上海工作。", "Tā zuìjìn diào dào Shànghǎi gōngzuò.", "Ia belakangan ini dipindahkan bekerja ke Shanghai."),
                        Word("w182_18", "类", "lèi", "jenis, kategori", "Kosakata", "他最近调到上海工作。", "Tā zuìjìn diào dào Shànghǎi gōngzuò.", "Ia belakangan ini dipindahkan bekerja ke Shanghai.")
                    ),
                    exercises = bab182Stage6Part1Exercises,
                    exercisesPart1 = bab182Stage6Part1Exercises,
                    exercisesPart2 = bab182Stage6Part2Exercises
                ),
                Lesson(
                    id = "u182_l7",
                    title = "Tatapan & Ketidakberdayaan",
                    subtitle = "Kosakata 眼, 无奈",
                    grammarNote = "Latihan percakapan sehari-hari untuk 眼, 无奈.",
                    newWords = listOf(
                        Word("w182_19", "眼", "yǎn", "mata; kata bantu bilangan untuk sumur", "Kosakata", "请看一眼。", "Qǐng kàn yī yǎn.", "Tolong lihat sekilas."),
                        Word("w182_20", "无奈", "wúnài", "tak berdaya, terpaksa", "Kosakata", "我只看了他一眼。", "Wǒ zhǐ kànle tā yī yǎn.", "Saya hanya melihatnya sekilas.")
                    ),
                    exercises = bab182Stage7Part1Exercises,
                    exercisesPart1 = bab182Stage7Part1Exercises,
                    exercisesPart2 = bab182Stage7Part2Exercises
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
                PathNode("u183_n1", "Menjaga & Mempertahankan", Color(0xFFB45309), NodeIconType.CAP, isCompleted = false, lessonId = "u183_l1"),
                PathNode("u183_n2", "Menangani & Menghadapi", Color(0xFFB45309), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u183_l2"),
                PathNode("u183_n3", "Bertindak & Memulai", Color(0xFFB45309), NodeIconType.CAP, isCompleted = false, lessonId = "u183_l3"),
                PathNode("u183_n4", "Mendorong & Memajukan", Color(0xFFB45309), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u183_l4"),
                PathNode("u183_n5", "Menyesuaikan & Mengikat", Color(0xFFB45309), NodeIconType.CAP, isCompleted = false, lessonId = "u183_l5"),
                PathNode("u183_n6", "Bergaul & Berinteraksi", Color(0xFFB45309), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u183_l6"),
                PathNode("u183_n7", "Kelengkapan & Kewajaran", Color(0xFFB45309), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u183_l7"),
                PathNode("u183_n8", "Kuis Cerita Bab 183", Color(0xFFB45309), NodeIconType.BOOK, isCompleted = false, lessonId = "u183_l1"),
                PathNode("u183_n9", "Review & Checkpoint Bab 183", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u183_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u183_l1",
                    title = "Menjaga & Mempertahankan",
                    subtitle = "Kosakata 保持, 维持, 持续",
                    grammarNote = "Latihan percakapan sehari-hari untuk 保持, 维持, 持续.",
                    newWords = listOf(
                        Word("w183_1", "保持", "bǎochí", "menjaga, mempertahankan", "Kosakata", "请大家保持安静。", "Qǐng dàjiā bǎochí ānjìng.", "Mohon semuanya menjaga ketenangan."),
                        Word("w183_2", "维持", "wéichí", "mempertahankan, memelihara", "Kosakata", "我们要保持房间干净。", "Wǒmen yào bǎochí fángjiān gānjìng.", "Kita harus menjaga kamar tetap bersih."),
                        Word("w183_3", "持续", "chíxù", "berlanjut, berlangsung terus", "Kosakata", "我们要保持房间干净。", "Wǒmen yào bǎochí fángjiān gānjìng.", "Kita harus menjaga kamar tetap bersih.")
                    ),
                    exercises = bab183Stage1Part1Exercises,
                    exercisesPart1 = bab183Stage1Part1Exercises,
                    exercisesPart2 = bab183Stage1Part2Exercises
                ),
                Lesson(
                    id = "u183_l2",
                    title = "Menangani & Menghadapi",
                    subtitle = "Kosakata 处, 处理, 应对",
                    grammarNote = "Latihan percakapan sehari-hari untuk 处, 处理, 应对.",
                    newWords = listOf(
                        Word("w183_4", "处", "chǔ", "bergaul, menangani, berada di", "Kosakata", "我正在处理工作。", "Wǒ zhèngzài chǔlǐ gōngzuò.", "Saya sedang menangani pekerjaan."),
                        Word("w183_5", "处理", "chǔlǐ", "menangani, menyelesaikan", "Kosakata", "我们要冷静应对困难。", "Wǒmen yào lěngjìng yìngduì kùnnan.", "Kita harus menghadapi kesulitan dengan tenang."),
                        Word("w183_6", "应对", "yìngduì", "menghadapi, menyikapi", "Kosakata", "我们要冷静应对困难。", "Wǒmen yào lěngjìng yìngduì kùnnan.", "Kita harus menghadapi kesulitan dengan tenang.")
                    ),
                    exercises = bab183Stage2Part1Exercises,
                    exercisesPart1 = bab183Stage2Part1Exercises,
                    exercisesPart2 = bab183Stage2Part2Exercises
                ),
                Lesson(
                    id = "u183_l3",
                    title = "Bertindak & Memulai",
                    subtitle = "Kosakata 行动, 动手, 连续",
                    grammarNote = "Latihan percakapan sehari-hari untuk 行动, 动手, 连续.",
                    newWords = listOf(
                        Word("w183_7", "行动", "xíngdòng", "bertindak; tindakan", "Kosakata", "我们现在就行动。", "Wǒmen xiànzài jiù xíngdòng.", "Kita bertindak sekarang juga."),
                        Word("w183_8", "动手", "dòngshǒu", "mulai mengerjakan, bertindak", "Kosakata", "他连续工作了五小时。", "Tā liánxù gōngzuò le wǔ xiǎoshí.", "Ia bekerja terus-menerus selama lima jam."),
                        Word("w183_9", "连续", "liánxù", "berturut-turut, terus-menerus", "Kosakata", "他连续工作了五小时。", "Tā liánxù gōngzuò le wǔ xiǎoshí.", "Ia bekerja terus-menerus selama lima jam.")
                    ),
                    exercises = bab183Stage3Part1Exercises,
                    exercisesPart1 = bab183Stage3Part1Exercises,
                    exercisesPart2 = bab183Stage3Part2Exercises
                ),
                Lesson(
                    id = "u183_l4",
                    title = "Mendorong & Memajukan",
                    subtitle = "Kosakata 推动, 推进, 分配",
                    grammarNote = "Latihan percakapan sehari-hari untuk 推动, 推进, 分配.",
                    newWords = listOf(
                        Word("w183_10", "推动", "tuīdòng", "mendorong, memajukan", "Kosakata", "老师分配了任务。", "Lǎoshī fēnpèi le rènwu.", "Guru membagi tugas."),
                        Word("w183_11", "推进", "tuījìn", "memajukan, mendorong maju", "Kosakata", "大家共同推动这个项目。", "Dàjiā gòngtóng tuīdòng zhè gè xiàngmù.", "Semua orang bersama-sama mendorong proyek ini."),
                        Word("w183_12", "分配", "fēnpèi", "membagi, mendistribusikan", "Kosakata", "大家共同推动这个项目。", "Dàjiā gòngtóng tuīdòng zhè gè xiàngmù.", "Semua orang bersama-sama mendorong proyek ini.")
                    ),
                    exercises = bab183Stage4Part1Exercises,
                    exercisesPart1 = bab183Stage4Part1Exercises,
                    exercisesPart2 = bab183Stage4Part2Exercises
                ),
                Lesson(
                    id = "u183_l5",
                    title = "Menyesuaikan & Mengikat",
                    subtitle = "Kosakata 调, 调整, 系",
                    grammarNote = "Latihan percakapan sehari-hari untuk 调, 调整, 系.",
                    newWords = listOf(
                        Word("w183_13", "调", "tiáo", "menyesuaikan, menyetel", "Kosakata", "请系好安全带。", "Qǐng jì hǎo ānquándài.", "Silakan pasang sabuk pengaman dengan baik."),
                        Word("w183_14", "调整", "tiáozhěng", "menyesuaikan, mengatur ulang", "Kosakata", "请把声音调小一点儿。", "Qǐng bǎ shēngyīn tiáo xiǎo yìdiǎnr.", "Tolong kecilkan suaranya sedikit."),
                        Word("w183_15", "系", "jì", "mengikat, memasang", "Kosakata", "请把声音调小一点儿。", "Qǐng bǎ shēngyīn tiáo xiǎo yìdiǎnr.", "Tolong kecilkan suaranya sedikit.")
                    ),
                    exercises = bab183Stage5Part1Exercises,
                    exercisesPart1 = bab183Stage5Part1Exercises,
                    exercisesPart2 = bab183Stage5Part2Exercises
                ),
                Lesson(
                    id = "u183_l6",
                    title = "Bergaul & Berinteraksi",
                    subtitle = "Kosakata 相处, 互动, 对待",
                    grammarNote = "Latihan percakapan sehari-hari untuk 相处, 互动, 对待.",
                    newWords = listOf(
                        Word("w183_16", "相处", "xiāngchǔ", "bergaul, hidup bersama", "Kosakata", "我们相处得很好。", "Wǒmen xiāngchǔ de hěn hǎo.", "Kami bergaul dengan sangat baik."),
                        Word("w183_17", "互动", "hùdòng", "berinteraksi, interaksi", "Kosakata", "他对待朋友非常热情。", "Tā duìdài péngyou fēicháng rèqíng.", "Ia memperlakukan teman dengan sangat ramah."),
                        Word("w183_18", "对待", "duìdài", "memperlakukan, menyikapi", "Kosakata", "他对待朋友非常热情。", "Tā duìdài péngyou fēicháng rèqíng.", "Ia memperlakukan teman dengan sangat ramah.")
                    ),
                    exercises = bab183Stage6Part1Exercises,
                    exercisesPart1 = bab183Stage6Part1Exercises,
                    exercisesPart2 = bab183Stage6Part2Exercises
                ),
                Lesson(
                    id = "u183_l7",
                    title = "Kelengkapan & Kewajaran",
                    subtitle = "Kosakata 完整, 合理",
                    grammarNote = "Latihan percakapan sehari-hari untuk 完整, 合理.",
                    newWords = listOf(
                        Word("w183_19", "完整", "wánzhěng", "lengkap, utuh", "Kosakata", "这个故事很完整。", "Zhè gè gùshi hěn wánzhěng.", "Cerita ini sangat lengkap."),
                        Word("w183_20", "合理", "hélǐ", "masuk akal, wajar", "Kosakata", "请用完整的句子回答。", "Qǐng yòng wánzhěng de jùzi huídá.", "Silakan menjawab dengan kalimat yang lengkap.")
                    ),
                    exercises = bab183Stage7Part1Exercises,
                    exercisesPart1 = bab183Stage7Part1Exercises,
                    exercisesPart2 = bab183Stage7Part2Exercises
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
                PathNode("u184_n1", "Penilaian & Apresiasi", Color(0xFF047857), NodeIconType.CAP, isCompleted = false, lessonId = "u184_l1"),
                PathNode("u184_n2", "Sudut Pandang & Nilai", Color(0xFF047857), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u184_l2"),
                PathNode("u184_n3", "Persetujuan & Dukungan", Color(0xFF047857), NodeIconType.CAP, isCompleted = false, lessonId = "u184_l3"),
                PathNode("u184_n4", "Keindahan & Kesempurnaan", Color(0xFF047857), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u184_l4"),
                PathNode("u184_n5", "Kekurangan & Utang", Color(0xFF047857), NodeIconType.CAP, isCompleted = false, lessonId = "u184_l5"),
                PathNode("u184_n6", "Jumlah Besar & Mayoritas", Color(0xFF047857), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u184_l6"),
                PathNode("u184_n7", "Unit & Proses Bertahap", Color(0xFF047857), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u184_l7"),
                PathNode("u184_n8", "Kuis Cerita Bab 184", Color(0xFF047857), NodeIconType.BOOK, isCompleted = false, lessonId = "u184_l1"),
                PathNode("u184_n9", "Review & Checkpoint Bab 184", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u184_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u184_l1",
                    title = "Penilaian & Apresiasi",
                    subtitle = "Kosakata 评, 评价, 好评",
                    grammarNote = "Latihan percakapan sehari-hari untuk 评, 评价, 好评.",
                    newWords = listOf(
                        Word("w184_1", "评", "píng", "menilai, mengevaluasi", "Kosakata", "这部电影好评很多。", "Zhè bù diànyǐng hǎopíng hěnduō.", "Film ini mendapat banyak ulasan positif."),
                        Word("w184_2", "评价", "píngjià", "menilai; penilaian, ulasan", "Kosakata", "请大家评一下这幅画。", "Qǐng dàjiā píng yíxià zhèfú huà.", "Silakan semuanya menilai lukisan ini."),
                        Word("w184_3", "好评", "hǎopíng", "ulasan positif, pujian", "Kosakata", "请大家评一下这幅画。", "Qǐng dàjiā píng yíxià zhèfú huà.", "Silakan semuanya menilai lukisan ini.")
                    ),
                    exercises = bab184Stage1Part1Exercises,
                    exercisesPart1 = bab184Stage1Part1Exercises,
                    exercisesPart2 = bab184Stage1Part2Exercises
                ),
                Lesson(
                    id = "u184_l2",
                    title = "Sudut Pandang & Nilai",
                    subtitle = "Kosakata 观点, 角度, 价值",
                    grammarNote = "Latihan percakapan sehari-hari untuk 观点, 角度, 价值.",
                    newWords = listOf(
                        Word("w184_4", "观点", "guāndiǎn", "sudut pandang, pendapat", "Kosakata", "我同意你的观点。", "Wǒ tóngyì nǐ de guāndiǎn.", "Saya setuju dengan pendapatmu."),
                        Word("w184_5", "角度", "jiǎodù", "sudut, sudut pandang", "Kosakata", "我们换个角度看问题。", "Wǒmen huàn gè jiǎodù kàn wèntí.", "Kita ganti sudut pandang dalam melihat masalah."),
                        Word("w184_6", "价值", "jiàzhí", "nilai, harga", "Kosakata", "我们换个角度看问题。", "Wǒmen huàn gè jiǎodù kàn wèntí.", "Kita ganti sudut pandang dalam melihat masalah.")
                    ),
                    exercises = bab184Stage2Part1Exercises,
                    exercisesPart1 = bab184Stage2Part1Exercises,
                    exercisesPart2 = bab184Stage2Part2Exercises
                ),
                Lesson(
                    id = "u184_l3",
                    title = "Persetujuan & Dukungan",
                    subtitle = "Kosakata 批, 批准, 点赞",
                    grammarNote = "Latihan percakapan sehari-hari untuk 批, 批准, 点赞.",
                    newWords = listOf(
                        Word("w184_7", "批", "pī", "menyetujui (dokumen); mengkritik", "Kosakata", "我给你点赞。", "Wǒ gěi nǐ diǎnzàn.", "Saya memberi jempol untukmu."),
                        Word("w184_8", "批准", "pīzhǔn", "menyetujui, mengesahkan", "Kosakata", "老师已经批了我的假。", "Lǎoshī yǐjīng pī le wǒde jià.", "Guru sudah menyetujui izin libur saya."),
                        Word("w184_9", "点赞", "diǎnzàn", "menyukai, memberi jempol", "Kosakata", "老师已经批了我的假。", "Lǎoshī yǐjīng pī le wǒde jià.", "Guru sudah menyetujui izin libur saya.")
                    ),
                    exercises = bab184Stage3Part1Exercises,
                    exercisesPart1 = bab184Stage3Part1Exercises,
                    exercisesPart2 = bab184Stage3Part2Exercises
                ),
                Lesson(
                    id = "u184_l4",
                    title = "Keindahan & Kesempurnaan",
                    subtitle = "Kosakata 完美, 优美, 高度",
                    grammarNote = "Latihan percakapan sehari-hari untuk 完美, 优美, 高度.",
                    newWords = listOf(
                        Word("w184_10", "完美", "wánměi", "sempurna", "Kosakata", "今天的表演很完美。", "Jīntiān de biǎoyǎn hěn wánměi.", "Pertunjukan hari ini sangat sempurna."),
                        Word("w184_11", "优美", "yōuměi", "indah, anggun", "Kosakata", "这座山的高度是一千米。", "Zhèzuò shān de gāodù shì yìqiānmǐ.", "Ketinggian gunung ini adalah seribu meter."),
                        Word("w184_12", "高度", "gāodù", "ketinggian; sangat tinggi", "Kosakata", "这座山的高度是一千米。", "Zhèzuò shān de gāodù shì yìqiānmǐ.", "Ketinggian gunung ini adalah seribu meter.")
                    ),
                    exercises = bab184Stage4Part1Exercises,
                    exercisesPart1 = bab184Stage4Part1Exercises,
                    exercisesPart2 = bab184Stage4Part2Exercises
                ),
                Lesson(
                    id = "u184_l5",
                    title = "Kekurangan & Utang",
                    subtitle = "Kosakata 短处, 缺乏, 欠",
                    grammarNote = "Latihan percakapan sehari-hari untuk 短处, 缺乏, 欠.",
                    newWords = listOf(
                        Word("w184_13", "短处", "duǎnchù", "kekurangan, kelemahan", "Kosakata", "他缺乏工作经验。", "Tā quēfá gōngzuò jīngyàn.", "Ia kekurangan pengalaman kerja."),
                        Word("w184_14", "缺乏", "quēfá", "kekurangan, tidak memiliki", "Kosakata", "每个人都有自己短处。", "Měigè rén dōu yǒu zìjǐ duǎnchù.", "Setiap orang memiliki kekurangannya sendiri."),
                        Word("w184_15", "欠", "qiàn", "berutang; kurang", "Kosakata", "每个人都有自己短处。", "Měigè rén dōu yǒu zìjǐ duǎnchù.", "Setiap orang memiliki kekurangannya sendiri.")
                    ),
                    exercises = bab184Stage5Part1Exercises,
                    exercisesPart1 = bab184Stage5Part1Exercises,
                    exercisesPart2 = bab184Stage5Part2Exercises
                ),
                Lesson(
                    id = "u184_l6",
                    title = "Jumlah Besar & Mayoritas",
                    subtitle = "Kosakata 大多, 大批, 众多",
                    grammarNote = "Latihan percakapan sehari-hari untuk 大多, 大批, 众多.",
                    newWords = listOf(
                        Word("w184_16", "大多", "dàduō", "sebagian besar, kebanyakan", "Kosakata", "我们班大多是女生。", "Wǒmen bān dàduō shì nǚshēng.", "Kelas kami sebagian besar perempuan."),
                        Word("w184_17", "大批", "dàpī", "dalam jumlah besar, rombongan besar", "Kosakata", "假期大批游客来这里。", "Jiàqī dàpī yóukè lái zhè lǐ.", "Saat liburan, rombongan besar wisatawan datang ke sini."),
                        Word("w184_18", "众多", "zhòngduō", "sangat banyak, berlimpah", "Kosakata", "假期大批游客来这里。", "Jiàqī dàpī yóukè lái zhè lǐ.", "Saat liburan, rombongan besar wisatawan datang ke sini.")
                    ),
                    exercises = bab184Stage6Part1Exercises,
                    exercisesPart1 = bab184Stage6Part1Exercises,
                    exercisesPart2 = bab184Stage6Part2Exercises
                ),
                Lesson(
                    id = "u184_l7",
                    title = "Unit & Proses Bertahap",
                    subtitle = "Kosakata 单元, 逐渐",
                    grammarNote = "Latihan percakapan sehari-hari untuk 单元, 逐渐.",
                    newWords = listOf(
                        Word("w184_19", "单元", "dānyuán", "unit, bab, blok", "Kosakata", "天气逐渐变冷。", "Tiānqì zhújiàn biàn lěng.", "Cuaca perlahan-lahan menjadi dingin."),
                        Word("w184_20", "逐渐", "zhújiàn", "perlahan-lahan, berangsur-angsur", "Kosakata", "他逐渐习惯了这里。", "Tā zhújiàn xíguàn le zhè lǐ.", "Ia perlahan-lahan terbiasa dengan tempat ini.")
                    ),
                    exercises = bab184Stage7Part1Exercises,
                    exercisesPart1 = bab184Stage7Part1Exercises,
                    exercisesPart2 = bab184Stage7Part2Exercises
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
                PathNode("u185_n1", "Keberagaman & Warna Kehidupan", Color(0xFFD97706), NodeIconType.CAP, isCompleted = false, lessonId = "u185_l1"),
                PathNode("u185_n2", "Perjalanan & Kelancaran", Color(0xFFD97706), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u185_l2"),
                PathNode("u185_n3", "Pembaruan & Pendatang Baru", Color(0xFFD97706), NodeIconType.CAP, isCompleted = false, lessonId = "u185_l3"),
                PathNode("u185_n4", "Kekayaan & Keunikan", Color(0xFFD97706), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u185_l4"),
                PathNode("u185_n5", "Profesi, Peran & Kerja", Color(0xFFD97706), NodeIconType.CAP, isCompleted = false, lessonId = "u185_l5"),
                PathNode("u185_n6", "Ketunggalan & Keluasan", Color(0xFFD97706), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u185_l6"),
                PathNode("u185_n7", "Keluarga & Momentum", Color(0xFFD97706), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u185_l7"),
                PathNode("u185_n8", "Kuis Cerita Bab 185", Color(0xFFD97706), NodeIconType.BOOK, isCompleted = false, lessonId = "u185_l1"),
                PathNode("u185_n9", "Review & Checkpoint Bab 185", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u185_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u185_l1",
                    title = "Keberagaman & Warna Kehidupan",
                    subtitle = "Kosakata 丰富多彩, 五颜六色, 酸甜苦辣",
                    grammarNote = "Latihan percakapan sehari-hari untuk 丰富多彩, 五颜六色, 酸甜苦辣.",
                    newWords = listOf(
                        Word("w185_1", "丰富多彩", "fēngfù duōcǎi", "kaya ragam dan berwarna-warni", "Kosakata", "大学生活丰富多彩。", "Dàxué shēnghuó fēngfùduōcǎi.", "Kehidupan kuliah kaya ragam dan berwarna."),
                        Word("w185_2", "五颜六色", "wǔyán liùsè", "berwarna-warni, aneka warna", "Kosakata", "生活中有各种酸甜苦辣。", "Shēnghuó zhōng yǒu gèzhǒng suāntiánkǔlà.", "Dalam hidup ada berbagai suka dan duka."),
                        Word("w185_3", "酸甜苦辣", "suāntián kǔlà", "asam manis pahit pedas, suka duka hidup", "Kosakata", "生活中有各种酸甜苦辣。", "Shēnghuó zhōng yǒu gèzhǒng suāntiánkǔlà.", "Dalam hidup ada berbagai suka dan duka.")
                    ),
                    exercises = bab185Stage1Part1Exercises,
                    exercisesPart1 = bab185Stage1Part1Exercises,
                    exercisesPart2 = bab185Stage1Part2Exercises
                ),
                Lesson(
                    id = "u185_l2",
                    title = "Perjalanan & Kelancaran",
                    subtitle = "Kosakata 一路, 一路顺风, 通行",
                    grammarNote = "Latihan percakapan sehari-hari untuk 一路, 一路顺风, 通行.",
                    newWords = listOf(
                        Word("w185_4", "一路", "yílù", "sepanjang perjalanan", "Kosakata", "祝你一路顺风！", "Zhù nǐ yīlùshùnfēng!", "Semoga kamu selamat di perjalanan!"),
                        Word("w185_5", "一路顺风", "yīlù shùnfēng", "semoga selamat di perjalanan", "Kosakata", "我们一路聊天很开心。", "Wǒmen yílù liáotiān hěn kāixīn.", "Kami mengobrol sepanjang jalan dengan sangat gembira."),
                        Word("w185_6", "通行", "tōngxíng", "melintas, melewati, berlaku umum", "Kosakata", "我们一路聊天很开心。", "Wǒmen yílù liáotiān hěn kāixīn.", "Kami mengobrol sepanjang jalan dengan sangat gembira.")
                    ),
                    exercises = bab185Stage2Part1Exercises,
                    exercisesPart1 = bab185Stage2Part1Exercises,
                    exercisesPart2 = bab185Stage2Part2Exercises
                ),
                Lesson(
                    id = "u185_l3",
                    title = "Pembaruan & Pendatang Baru",
                    subtitle = "Kosakata 全新, 新型, 新人",
                    grammarNote = "Latihan percakapan sehari-hari untuk 全新, 新型, 新人.",
                    newWords = listOf(
                        Word("w185_7", "全新", "quánxīn", "serba baru, benar-benar baru", "Kosakata", "这是全新的开始。", "Zhè shì quánxīn de kāishǐ.", "Ini adalah permulaan yang benar-benar baru."),
                        Word("w185_8", "新型", "xīnxíng", "tipe baru, model baru", "Kosakata", "这是一种新型手机。", "Zhè shì yī zhǒng xīnxíng shǒujī.", "Ini adalah ponsel tipe baru."),
                        Word("w185_9", "新人", "xīnrén", "pendatang baru, orang baru", "Kosakata", "这是一种新型手机。", "Zhè shì yī zhǒng xīnxíng shǒujī.", "Ini adalah ponsel tipe baru.")
                    ),
                    exercises = bab185Stage3Part1Exercises,
                    exercisesPart1 = bab185Stage3Part1Exercises,
                    exercisesPart2 = bab185Stage3Part2Exercises
                ),
                Lesson(
                    id = "u185_l4",
                    title = "Kekayaan & Keunikan",
                    subtitle = "Kosakata 富, 富有, 特色",
                    grammarNote = "Latihan percakapan sehari-hari untuk 富, 富有, 特色.",
                    newWords = listOf(
                        Word("w185_10", "富", "fù", "kaya", "Kosakata", "这道菜很有特色。", "Zhè dào cài hěnyǒu tèsè.", "Masakan ini sangat berciri khas."),
                        Word("w185_11", "富有", "fùyǒu", "kaya akan, memiliki", "Kosakata", "他是位富有经验的老师。", "Tā shì wèi fùyǒu jīngyànde lǎoshī.", "Ia adalah guru yang kaya pengalaman."),
                        Word("w185_12", "特色", "tèsè", "ciri khas, keunikan", "Kosakata", "他是位富有经验的老师。", "Tā shì wèi fùyǒu jīngyànde lǎoshī.", "Ia adalah guru yang kaya pengalaman.")
                    ),
                    exercises = bab185Stage4Part1Exercises,
                    exercisesPart1 = bab185Stage4Part1Exercises,
                    exercisesPart2 = bab185Stage4Part2Exercises
                ),
                Lesson(
                    id = "u185_l5",
                    title = "Profesi, Peran & Kerja",
                    subtitle = "Kosakata 各行各业, 角色, 劳verb",
                    grammarNote = "Latihan percakapan sehari-hari untuk 各行各业, 角色, 劳verb.",
                    newWords = listOf(
                        Word("w185_13", "各行各业", "gèháng gèyè", "berbagai bidang profesi", "Kosakata", "我喜欢这个角色。", "Wǒ xǐhuan zhè gè juésè.", "Saya suka tokoh ini."),
                        Word("w185_14", "角色", "juésè", "peran, tokoh", "Kosakata", "各行各业都需要努力的人。", "Gèhánggèyè dōu xūyào nǔlì de rén.", "Berbagai bidang profesi membutuhkan orang yang giat."),
                        Word("w185_15", "劳verb", "láodòng", "bekerja, tenaga kerja", "Kosakata", "各行各业都需要努力的人。", "Gèhánggèyè dōu xūyào nǔlì de rén.", "Berbagai bidang profesi membutuhkan orang yang giat.")
                    ),
                    exercises = bab185Stage5Part1Exercises,
                    exercisesPart1 = bab185Stage5Part1Exercises,
                    exercisesPart2 = bab185Stage5Part2Exercises
                ),
                Lesson(
                    id = "u185_l6",
                    title = "Ketunggalan & Keluasan",
                    subtitle = "Kosakata 唯一, 单一, 全面",
                    grammarNote = "Latihan percakapan sehari-hari untuk 唯一, 单一, 全面.",
                    newWords = listOf(
                        Word("w185_16", "唯一", "wéiyī", "satu-satunya, tunggal", "Kosakata", "这是唯一的办法。", "Zhè shì wéiyī de bànfǎ.", "Ini adalah satu-satunya cara."),
                        Word("w185_17", "单一", "dānyī", "tunggal, monoton", "Kosakata", "他考虑问题非常全面。", "Tā kǎolǜ wèntí fēicháng quánmiàn.", "Ia mempertimbangkan masalah secara sangat menyeluruh."),
                        Word("w185_18", "全面", "quánmiàn", "menyeluruh, komprehensif", "Kosakata", "他考虑问题非常全面。", "Tā kǎolǜ wèntí fēicháng quánmiàn.", "Ia mempertimbangkan masalah secara sangat menyeluruh.")
                    ),
                    exercises = bab185Stage6Part1Exercises,
                    exercisesPart1 = bab185Stage6Part1Exercises,
                    exercisesPart2 = bab185Stage6Part2Exercises
                ),
                Lesson(
                    id = "u185_l7",
                    title = "Keluarga & Momentum",
                    subtitle = "Kosakata 姥姥, 一旦",
                    grammarNote = "Latihan percakapan sehari-hari untuk 姥姥, 一旦.",
                    newWords = listOf(
                        Word("w185_19", "姥姥", "lǎolao", "nenek (dari pihak ibu)", "Kosakata", "我很想姥姥。", "Wǒ hěn xiǎng lǎolao.", "Saya sangat rindu nenek."),
                        Word("w185_20", "一旦", "yídàn", "begitu, sekali (terjadi)", "Kosakata", "一旦下雨路就会很滑。", "Yídàn xiàyǔ lù jiù huì hěnhuá.", "Begitu hujan turun, jalan akan menjadi sangat licin.")
                    ),
                    exercises = bab185Stage7Part1Exercises,
                    exercisesPart1 = bab185Stage7Part1Exercises,
                    exercisesPart2 = bab185Stage7Part2Exercises
                )
            )
        )
    )
}
