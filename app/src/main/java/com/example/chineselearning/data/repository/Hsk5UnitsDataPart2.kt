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
