package com.example.chineselearning.data.repository

import androidx.compose.ui.graphics.Color
import com.example.chineselearning.data.model.Lesson
import com.example.chineselearning.data.model.NodeIconType
import com.example.chineselearning.data.model.PathNode
import com.example.chineselearning.data.model.Story
import com.example.chineselearning.data.model.UnitCourse
import com.example.chineselearning.data.model.Word

/**
 * HaloHanzi New HSK 6 Units — Part 2 (Bab 231 - Bab 275, owned by dev1).
 * Split into 3 helper chunks to stay well under the 64KB JVM method bytecode limit.
 */
val hsk6UnitsPart2: List<UnitCourse> by lazy {
    val stories = LearningRepository.stories
    buildHsk6Part2Chunk1(stories) + buildHsk6Part2Chunk2(stories) + buildHsk6Part2Chunk3(stories)
}

private fun buildHsk6Part2Chunk1(stories: List<Story>): List<UnitCourse> = listOf(
        UnitCourse(
            id = "unit_231",
            unitNumber = 231,
            title = "Transportasi Canggih, Penerbangan & Logistik Global",
            subtitle = "Pelabuhan, Penerbangan & Truk, Praktis, Lancar & Cepat, Kondisi & Permukaan Jalan, Pengangkutan & Operasional",
            bannerTitle = "Transportasi Canggih, Penerbangan & Logistik Global",
            emoji = "",
            level = "Level 231 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u231_n1", "Pelabuhan, Penerbangan & Truk", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u231_l1"),
                PathNode("u231_n2", "Praktis, Lancar & Cepat", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u231_l2"),
                PathNode("u231_n3", "Kondisi & Permukaan Jalan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u231_l3"),
                PathNode("u231_n4", "Pengangkutan & Operasional", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u231_l4"),
                PathNode("u231_n5", "Komunikasi & Percakapan", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u231_l5"),
                PathNode("u231_n6", "Toserba, Mata Uang & Stok", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u231_l6"),
                PathNode("u231_n7", "Boneka & Kemunculan Baru", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u231_l7"),
                PathNode("u231_n8", "Kuis Cerita Bab 231", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u231_l1"),
                PathNode("u231_n9", "Review & Checkpoint Bab 231", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u231_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u231_l1",
                    title = "Pelabuhan, Penerbangan & Truk",
                    subtitle = "Kosakata 港口, 航空, 货车",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 港口, 航空, 货车.",
                    newWords = listOf(
                        Word("w231_1", "港口", "gǎngkǒu", "pelabuhan", "Kosakata HSK 6", "这座港口每天都有很多货船。", "Zhèzuò gǎngkǒu měitiān dōu yǒu hěnduō huòchuán", "Pelabuhan ini setiap hari kedatangan banyak kapal barang.", hskLevel = 6),
                        Word("w231_2", "航空", "hángkōng", "penerbangan", "Kosakata HSK 6", "这座港口每天都有很多货船。", "Zhèzuò gǎngkǒu měitiān dōu yǒu hěnduō huòchuán", "Pelabuhan ini setiap hari kedatangan banyak kapal barang.", hskLevel = 6),
                        Word("w231_3", "货车", "huòchē", "truk barang", "Kosakata HSK 6", "这座港口每天都有很多货船。", "Zhèzuò gǎngkǒu měitiān dōu yǒu hěnduō huòchuán", "Pelabuhan ini setiap hari kedatangan banyak kapal barang.", hskLevel = 6)
                    ),
                    exercises = bab231Stage1Part1Exercises,
                    exercisesPart1 = bab231Stage1Part1Exercises,
                    exercisesPart2 = bab231Stage1Part2Exercises
                ),
                Lesson(
                    id = "u231_l2",
                    title = "Praktis, Lancar & Cepat",
                    subtitle = "Kosakata 便捷, 畅通, 快捷",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 便捷, 畅通, 快捷.",
                    newWords = listOf(
                        Word("w231_4", "便捷", "biànjié", "praktis dan cepat", "Kosakata HSK 6", "坐高铁去机场非常便捷。", "Zuò gāotiě qù jīchǎng fēicháng biànjié", "Naik kereta cepat ke bandara sangat praktis dan cepat.", hskLevel = 6),
                        Word("w231_5", "畅通", "chàngtōng", "lancar tanpa hambatan", "Kosakata HSK 6", "坐高铁去机场非常便捷。", "Zuò gāotiě qù jīchǎng fēicháng biànjié", "Naik kereta cepat ke bandara sangat praktis dan cepat.", hskLevel = 6),
                        Word("w231_6", "快捷", "kuàijié", "cepat dan efisien", "Kosakata HSK 6", "坐高铁去机场非常便捷。", "Zuò gāotiě qù jīchǎng fēicháng biànjié", "Naik kereta cepat ke bandara sangat praktis dan cepat.", hskLevel = 6)
                    ),
                    exercises = bab231Stage2Part1Exercises,
                    exercisesPart1 = bab231Stage2Part1Exercises,
                    exercisesPart2 = bab231Stage2Part2Exercises
                ),
                Lesson(
                    id = "u231_l3",
                    title = "Kondisi & Permukaan Jalan",
                    subtitle = "Kosakata 路况, 路面, 赶忙",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 路况, 路面, 赶忙.",
                    newWords = listOf(
                        Word("w231_7", "路况", "lùkuàng", "kondisi jalan", "Kosakata HSK 6", "出门前记得先看看路况。", "Chūmén qián jìde xiān kànkan lùkuàng", "Sebelum keluar rumah, ingat cek kondisi jalan dulu.", hskLevel = 6),
                        Word("w231_8", "路面", "lùmiàn", "permukaan jalan", "Kosakata HSK 6", "出门前记得先看看路况。", "Chūmén qián jìde xiān kànkan lùkuàng", "Sebelum keluar rumah, ingat cek kondisi jalan dulu.", hskLevel = 6),
                        Word("w231_9", "赶忙", "gǎnmáng", "buru-buru", "Kosakata HSK 6", "出门前记得先看看路况。", "Chūmén qián jìde xiān kànkan lùkuàng", "Sebelum keluar rumah, ingat cek kondisi jalan dulu.", hskLevel = 6)
                    ),
                    exercises = bab231Stage3Part1Exercises,
                    exercisesPart1 = bab231Stage3Part1Exercises,
                    exercisesPart2 = bab231Stage3Part2Exercises
                ),
                Lesson(
                    id = "u231_l4",
                    title = "Pengangkutan & Operasional",
                    subtitle = "Kosakata 运送, 运行, 流通",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 运送, 运行, 流通.",
                    newWords = listOf(
                        Word("w231_10", "运送", "yùnsòng", "mengangkut", "Kosakata HSK 6", "这批水果连夜运送到市场。", "Zhè pī shuǐguǒ liányè yùnsòng dào shìchǎng", "Buah-buahan ini diangkut semalaman ke pasar.", hskLevel = 6),
                        Word("w231_11", "运行", "yùnxíng", "beroperasi", "Kosakata HSK 6", "这批水果连夜运送到市场。", "Zhè pī shuǐguǒ liányè yùnsòng dào shìchǎng", "Buah-buahan ini diangkut semalaman ke pasar.", hskLevel = 6),
                        Word("w231_12", "流通", "liútōng", "beredar", "Kosakata HSK 6", "这批水果连夜运送到市场。", "Zhè pī shuǐguǒ liányè yùnsòng dào shìchǎng", "Buah-buahan ini diangkut semalaman ke pasar.", hskLevel = 6)
                    ),
                    exercises = bab231Stage4Part1Exercises,
                    exercisesPart1 = bab231Stage4Part1Exercises,
                    exercisesPart2 = bab231Stage4Part2Exercises
                ),
                Lesson(
                    id = "u231_l5",
                    title = "Komunikasi & Percakapan",
                    subtitle = "Kosakata 通话, 通讯, 交谈",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 通话, 通讯, 交谈.",
                    newWords = listOf(
                        Word("w231_13", "通话", "tōnghuà", "berbicara di telepon", "Kosakata HSK 6", "我刚才和司机通话了五分钟。", "Wǒ gāngcái hé sījī tōnghuà le wǔfēnzhōng", "Saya barusan berbicara di telepon dengan sopir selama lima menit.", hskLevel = 6),
                        Word("w231_14", "通讯", "tōngxùn", "komunikasi", "Kosakata HSK 6", "我刚才和司机通话了五分钟。", "Wǒ gāngcái hé sījī tōnghuà le wǔfēnzhōng", "Saya barusan berbicara di telepon dengan sopir selama lima menit.", hskLevel = 6),
                        Word("w231_15", "交谈", "jiāotán", "berbincang", "Kosakata HSK 6", "我刚才和司机通话了五分钟。", "Wǒ gāngcái hé sījī tōnghuà le wǔfēnzhōng", "Saya barusan berbicara di telepon dengan sopir selama lima menit.", hskLevel = 6)
                    ),
                    exercises = bab231Stage5Part1Exercises,
                    exercisesPart1 = bab231Stage5Part1Exercises,
                    exercisesPart2 = bab231Stage5Part2Exercises
                ),
                Lesson(
                    id = "u231_l6",
                    title = "Toserba, Mata Uang & Stok",
                    subtitle = "Kosakata 百货, 货币, 现货",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 百货, 货币, 现货.",
                    newWords = listOf(
                        Word("w231_16", "百货", "bǎihuò", "toko serba ada", "Kosakata HSK 6", "周末我想去百货商场逛逛。", "Zhōumò wǒ xiǎng qù bǎihuò shāngchǎng guàngguang", "Akhir pekan saya ingin jalan-jalan ke toko serba ada.", hskLevel = 6),
                        Word("w231_17", "货币", "huòbì", "mata uang", "Kosakata HSK 6", "周末我想去百货商场逛逛。", "Zhōumò wǒ xiǎng qù bǎihuò shāngchǎng guàngguang", "Akhir pekan saya ingin jalan-jalan ke toko serba ada.", hskLevel = 6),
                        Word("w231_18", "现货", "xiànhuò", "stok siap kirim", "Kosakata HSK 6", "周末我想去百货商场逛逛。", "Zhōumò wǒ xiǎng qù bǎihuò shāngchǎng guàngguang", "Akhir pekan saya ingin jalan-jalan ke toko serba ada.", hskLevel = 6)
                    ),
                    exercises = bab231Stage6Part1Exercises,
                    exercisesPart1 = bab231Stage6Part1Exercises,
                    exercisesPart2 = bab231Stage6Part2Exercises
                ),
                Lesson(
                    id = "u231_l7",
                    title = "Boneka & Kemunculan Baru",
                    subtitle = "Kosakata 娃娃, 涌现",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 娃娃, 涌现.",
                    newWords = listOf(
                        Word("w231_19", "娃娃", "wáwa", "boneka", "Kosakata HSK 6", "妹妹抱着她最喜欢的布娃娃。", "Mèimei bàozhe tā zuì xǐhuan de bù wáwa", "Adik perempuan memeluk boneka kain kesukaannya.", hskLevel = 6),
                        Word("w231_20", "涌现", "yǒngxiàn", "bermunculan", "Kosakata HSK 6", "妹妹抱着她最喜欢的布娃娃。", "Mèimei bàozhe tā zuì xǐhuan de bù wáwa", "Adik perempuan memeluk boneka kain kesukaannya.", hskLevel = 6)
                    ),
                    exercises = bab231Stage7Part1Exercises,
                    exercisesPart1 = bab231Stage7Part1Exercises,
                    exercisesPart2 = bab231Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_232",
            unitNumber = 232,
            title = "Manufaktur, Otomasi, Bahan Baku & Standar Industri",
            subtitle = "Tekstur, Bahan Mentah & Bahan Baku, Prosedur, Alur & Sistem, Sintesis, Produksi & Menambahkan, Kapasitas, Seri & Manufaktur",
            bannerTitle = "Manufaktur, Otomasi, Bahan Baku & Standar Industri",
            emoji = "",
            level = "Level 232 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u232_n1", "Tekstur, Bahan Mentah & Bahan Baku", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u232_l1"),
                PathNode("u232_n2", "Prosedur, Alur & Sistem", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u232_l2"),
                PathNode("u232_n3", "Sintesis, Produksi & Menambahkan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u232_l3"),
                PathNode("u232_n4", "Kapasitas, Seri & Manufaktur", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u232_l4"),
                PathNode("u232_n5", "Menutupi, Berlipat Ganda & Asli", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u232_l5"),
                PathNode("u232_n6", "Buruk, Berkedip & Miring", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u232_l6"),
                PathNode("u232_n7", "Bahan & Perkiraan", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u232_l7"),
                PathNode("u232_n8", "Kuis Cerita Bab 232", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u232_l1"),
                PathNode("u232_n9", "Review & Checkpoint Bab 232", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u232_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u232_l1",
                    title = "Tekstur, Bahan Mentah & Bahan Baku",
                    subtitle = "Kosakata 材质, 原材料, 原料",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 材质, 原材料, 原料.",
                    newWords = listOf(
                        Word("w232_1", "材质", "cáizhì", "bahan dan tekstur", "Kosakata HSK 6", "这件外套的材质摸起来很舒服。", "Zhèjiàn wàitào de cáizhì mōqǐlái hěn shūfu", "Bahan jaket ini terasa sangat nyaman saat disentuh.", hskLevel = 6),
                        Word("w232_2", "原材料", "yuáncáiliào", "bahan mentah", "Kosakata HSK 6", "这件外套的材质摸起来很舒服。", "Zhèjiàn wàitào de cáizhì mōqǐlái hěn shūfu", "Bahan jaket ini terasa sangat nyaman saat disentuh.", hskLevel = 6),
                        Word("w232_3", "原料", "yuánliào", "bahan baku", "Kosakata HSK 6", "这件外套的材质摸起来很舒服。", "Zhèjiàn wàitào de cáizhì mōqǐlái hěn shūfu", "Bahan jaket ini terasa sangat nyaman saat disentuh.", hskLevel = 6)
                    ),
                    exercises = bab232Stage1Part1Exercises,
                    exercisesPart1 = bab232Stage1Part1Exercises,
                    exercisesPart2 = bab232Stage1Part2Exercises
                ),
                Lesson(
                    id = "u232_l2",
                    title = "Prosedur, Alur & Sistem",
                    subtitle = "Kosakata 工序, 流程, 体系",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 工序, 流程, 体系.",
                    newWords = listOf(
                        Word("w232_4", "工序", "gōngxù", "tahap pengerjaan", "Kosakata HSK 6", "每一道工序都要严格检查。", "Měi yí dào gōngxù dōu yào yángé jiǎnchá", "Setiap tahap pengerjaan harus diperiksa dengan ketat.", hskLevel = 6),
                        Word("w232_5", "流程", "liúchéng", "alur kerja", "Kosakata HSK 6", "每一道工序都要严格检查。", "Měi yí dào gōngxù dōu yào yángé jiǎnchá", "Setiap tahap pengerjaan harus diperiksa dengan ketat.", hskLevel = 6),
                        Word("w232_6", "体系", "tǐxì", "sistem", "Kosakata HSK 6", "每一道工序都要严格检查。", "Měi yí dào gōngxù dōu yào yángé jiǎnchá", "Setiap tahap pengerjaan harus diperiksa dengan ketat.", hskLevel = 6)
                    ),
                    exercises = bab232Stage2Part1Exercises,
                    exercisesPart1 = bab232Stage2Part1Exercises,
                    exercisesPart2 = bab232Stage2Part2Exercises
                ),
                Lesson(
                    id = "u232_l3",
                    title = "Sintesis, Produksi & Menambahkan",
                    subtitle = "Kosakata 合成, 生成, 添加",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 合成, 生成, 添加.",
                    newWords = listOf(
                        Word("w232_7", "合成", "héchéng", "menyusun / sintesis", "Kosakata HSK 6", "这种新材料是人工合成的。", "Zhè zhǒng xīn cáiliào shì réngōng héchéng de", "Bahan baru ini dibuat secara sintesis buatan.", hskLevel = 6),
                        Word("w232_8", "生成", "shēngchéng", "menghasilkan", "Kosakata HSK 6", "这种新材料是人工合成的。", "Zhè zhǒng xīn cáiliào shì réngōng héchéng de", "Bahan baru ini dibuat secara sintesis buatan.", hskLevel = 6),
                        Word("w232_9", "添加", "tiānjiā", "menambahkan", "Kosakata HSK 6", "这种新材料是人工合成的。", "Zhè zhǒng xīn cáiliào shì réngōng héchéng de", "Bahan baru ini dibuat secara sintesis buatan.", hskLevel = 6)
                    ),
                    exercises = bab232Stage3Part1Exercises,
                    exercisesPart1 = bab232Stage3Part1Exercises,
                    exercisesPart2 = bab232Stage3Part2Exercises
                ),
                Lesson(
                    id = "u232_l4",
                    title = "Kapasitas, Seri & Manufaktur",
                    subtitle = "Kosakata 容量, 系列, 制",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 容量, 系列, 制.",
                    newWords = listOf(
                        Word("w232_10", "容量", "róngliàng", "kapasitas", "Kosakata HSK 6", "这部新手机的电池容量很大。", "Zhèbù xīn shǒujī de diànchí róngliàng hěn dà", "Kapasitas baterai ponsel baru ini sangat besar.", hskLevel = 6),
                        Word("w232_11", "系列", "xìliè", "seri", "Kosakata HSK 6", "这部新手机的电池容量很大。", "Zhèbù xīn shǒujī de diànchí róngliàng hěn dà", "Kapasitas baterai ponsel baru ini sangat besar.", hskLevel = 6),
                        Word("w232_12", "制", "zhì", "memproduksi", "Kosakata HSK 6", "这部新手机的电池容量很大。", "Zhèbù xīn shǒujī de diànchí róngliàng hěn dà", "Kapasitas baterai ponsel baru ini sangat besar.", hskLevel = 6)
                    ),
                    exercises = bab232Stage4Part1Exercises,
                    exercisesPart1 = bab232Stage4Part1Exercises,
                    exercisesPart2 = bab232Stage4Part2Exercises
                ),
                Lesson(
                    id = "u232_l5",
                    title = "Menutupi, Berlipat Ganda & Asli",
                    subtitle = "Kosakata 覆盖, 加倍, 原始",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 覆盖, 加倍, 原始.",
                    newWords = listOf(
                        Word("w232_13", "覆盖", "fùgài", "menutupi", "Kosakata HSK 6", "白雪覆盖了整个小村庄。", "Báixuě fùgài le zhěnggè xiǎo cūnzhuāng", "Salju putih menutupi seluruh desa kecil itu.", hskLevel = 6),
                        Word("w232_14", "加倍", "jiābèi", "berlipat ganda", "Kosakata HSK 6", "白雪覆盖了整个小村庄。", "Báixuě fùgài le zhěnggè xiǎo cūnzhuāng", "Salju putih menutupi seluruh desa kecil itu.", hskLevel = 6),
                        Word("w232_15", "原始", "yuánshǐ", "asli / awal", "Kosakata HSK 6", "白雪覆盖了整个小村庄。", "Báixuě fùgài le zhěnggè xiǎo cūnzhuāng", "Salju putih menutupi seluruh desa kecil itu.", hskLevel = 6)
                    ),
                    exercises = bab232Stage5Part1Exercises,
                    exercisesPart1 = bab232Stage5Part1Exercises,
                    exercisesPart2 = bab232Stage5Part2Exercises
                ),
                Lesson(
                    id = "u232_l6",
                    title = "Buruk, Berkedip & Miring",
                    subtitle = "Kosakata 恶劣, 闪, 歪",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 恶劣, 闪, 歪.",
                    newWords = listOf(
                        Word("w232_16", "恶劣", "èliè", "buruk / ekstrem", "Kosakata HSK 6", "今天天气恶劣航班临时取消。", "Jīntiān tiānqì èliè hángbān línshí qǔxiāo", "Cuaca hari ini buruk, penerbangan dibatalkan sementara.", hskLevel = 6),
                        Word("w232_17", "闪", "shǎn", "berkedip", "Kosakata HSK 6", "今天天气恶劣航班临时取消。", "Jīntiān tiānqì èliè hángbān línshí qǔxiāo", "Cuaca hari ini buruk, penerbangan dibatalkan sementara.", hskLevel = 6),
                        Word("w232_18", "歪", "wāi", "miring / bengkok", "Kosakata HSK 6", "今天天气恶劣航班临时取消。", "Jīntiān tiānqì èliè hángbān línshí qǔxiāo", "Cuaca hari ini buruk, penerbangan dibatalkan sementara.", hskLevel = 6)
                    ),
                    exercises = bab232Stage6Part1Exercises,
                    exercisesPart1 = bab232Stage6Part1Exercises,
                    exercisesPart2 = bab232Stage6Part2Exercises
                ),
                Lesson(
                    id = "u232_l7",
                    title = "Bahan & Perkiraan",
                    subtitle = "Kosakata 料, 料到",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 料, 料到.",
                    newWords = listOf(
                        Word("w232_19", "料", "liào", "bahan", "Kosakata HSK 6", "这碗面的料给得非常足。", "Zhèwǎn miàn de liào gěide fēicháng zú", "Isian bahan semangkuk mi ini diberikan sangat melimpah.", hskLevel = 6),
                        Word("w232_20", "料到", "liàodào", "memperkirakan", "Kosakata HSK 6", "这碗面的料给得非常足。", "Zhèwǎn miàn de liào gěide fēicháng zú", "Isian bahan semangkuk mi ini diberikan sangat melimpah.", hskLevel = 6)
                    ),
                    exercises = bab232Stage7Part1Exercises,
                    exercisesPart1 = bab232Stage7Part1Exercises,
                    exercisesPart2 = bab232Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_233",
            unitNumber = 233,
            title = "Pengukuran, Eksperimen, Instrumen & Presisi Ilmiah",
            subtitle = "Mengukur, Menguji & Akurat, Pemeriksaan, Verifikasi & Konfirmasi, Ujian, Jujur & Tenang Mantap, Realistis, Hemat & Kuota Data",
            bannerTitle = "Pengukuran, Eksperimen, Instrumen & Presisi Ilmiah",
            emoji = "",
            level = "Level 233 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u233_n1", "Mengukur, Menguji & Akurat", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u233_l1"),
                PathNode("u233_n2", "Pemeriksaan, Verifikasi & Konfirmasi", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u233_l2"),
                PathNode("u233_n3", "Ujian, Jujur & Tenang Mantap", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u233_l3"),
                PathNode("u233_n4", "Realistis, Hemat & Kuota Data", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u233_l4"),
                PathNode("u233_n5", "Kata Bantu: Untai, Tetes & Topi", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u233_l5"),
                PathNode("u233_n6", "Kata Bantu: Gedung, Kali & Putaran", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u233_l6"),
                PathNode("u233_n7", "Jenis & Alat Musik", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u233_l7"),
                PathNode("u233_n8", "Kuis Cerita Bab 233", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u233_l1"),
                PathNode("u233_n9", "Review & Checkpoint Bab 233", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u233_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u233_l1",
                    title = "Mengukur, Menguji & Akurat",
                    subtitle = "Kosakata 测量, 检测, 精确",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 测量, 检测, 精确.",
                    newWords = listOf(
                        Word("w233_1", "测量", "cèliáng", "mengukur", "Kosakata HSK 6", "工人正在用尺子测量房间宽度。", "Gōngrén zhèngzài yòng chǐzi cèliáng fángjiān kuāndù", "Pekerja sedang mengukur lebar ruangan dengan penggaris.", hskLevel = 6),
                        Word("w233_2", "检测", "jiǎncè", "menguji / mendeteksi", "Kosakata HSK 6", "工人正在用尺子测量房间宽度。", "Gōngrén zhèngzài yòng chǐzi cèliáng fángjiān kuāndù", "Pekerja sedang mengukur lebar ruangan dengan penggaris.", hskLevel = 6),
                        Word("w233_3", "精确", "jīngquè", "akurat dan tepat", "Kosakata HSK 6", "工人正在用尺子测量房间宽度。", "Gōngrén zhèngzài yòng chǐzi cèliáng fángjiān kuāndù", "Pekerja sedang mengukur lebar ruangan dengan penggaris.", hskLevel = 6)
                    ),
                    exercises = bab233Stage1Part1Exercises,
                    exercisesPart1 = bab233Stage1Part1Exercises,
                    exercisesPart2 = bab233Stage1Part2Exercises
                ),
                Lesson(
                    id = "u233_l2",
                    title = "Pemeriksaan, Verifikasi & Konfirmasi",
                    subtitle = "Kosakata 检验, 验证, 证实",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 检验, 验证, 证实.",
                    newWords = listOf(
                        Word("w233_4", "检验", "jiǎnyàn", "memeriksa / menguji", "Kosakata HSK 6", "产品出厂前都经过严格检验。", "Chǎnpǐn chūchǎng qián dōu jīngguò yángé jiǎnyàn", "Sebelum keluar pabrik, produk melewati pemeriksaan ketat.", hskLevel = 6),
                        Word("w233_5", "验证", "yànzhèng", "memverifikasi", "Kosakata HSK 6", "产品出厂前都经过严格检验。", "Chǎnpǐn chūchǎng qián dōu jīngguò yángé jiǎnyàn", "Sebelum keluar pabrik, produk melewati pemeriksaan ketat.", hskLevel = 6),
                        Word("w233_6", "证实", "zhèngshí", "mengonfirmasi", "Kosakata HSK 6", "产品出厂前都经过严格检验。", "Chǎnpǐn chūchǎng qián dōu jīngguò yángé jiǎnyàn", "Sebelum keluar pabrik, produk melewati pemeriksaan ketat.", hskLevel = 6)
                    ),
                    exercises = bab233Stage2Part1Exercises,
                    exercisesPart1 = bab233Stage2Part1Exercises,
                    exercisesPart2 = bab233Stage2Part2Exercises
                ),
                Lesson(
                    id = "u233_l3",
                    title = "Ujian, Jujur & Tenang Mantap",
                    subtitle = "Kosakata 考验, 老实, 踏实",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 考验, 老实, 踏实.",
                    newWords = listOf(
                        Word("w233_7", "考验", "kǎoyàn", "menguji / ujian", "Kosakata HSK 6", "这次任务是对团队的重大考验。", "Zhècì rènwu shì duì tuánduì de zhòngdà kǎoyàn", "Tugas kali ini adalah ujian besar bagi tim.", hskLevel = 6),
                        Word("w233_8", "老实", "lǎoshi", "jujur / lugu", "Kosakata HSK 6", "这次任务是对团队的重大考验。", "Zhècì rènwu shì duì tuánduì de zhòngdà kǎoyàn", "Tugas kali ini adalah ujian besar bagi tim.", hskLevel = 6),
                        Word("w233_9", "踏实", "tāshi", "mantap / tenang", "Kosakata HSK 6", "这次任务是对团队的重大考验。", "Zhècì rènwu shì duì tuánduì de zhòngdà kǎoyàn", "Tugas kali ini adalah ujian besar bagi tim.", hskLevel = 6)
                    ),
                    exercises = bab233Stage3Part1Exercises,
                    exercisesPart1 = bab233Stage3Part1Exercises,
                    exercisesPart2 = bab233Stage3Part2Exercises
                ),
                Lesson(
                    id = "u233_l4",
                    title = "Realistis, Hemat & Kuota Data",
                    subtitle = "Kosakata 切实, 实惠, 流量",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 切实, 实惠, 流量.",
                    newWords = listOf(
                        Word("w233_10", "切实", "qièshí", "realistis dan nyata", "Kosakata HSK 6", "我们要制定一个切实可行的计划。", "Wǒmen yào zhìdìng yígè qièshí kěxíng de jìhuà", "Kita harus menyusun rencana yang realistis dan dapat dijalankan.", hskLevel = 6),
                        Word("w233_11", "实惠", "shíhuì", "hemat / terjangkau", "Kosakata HSK 6", "我们要制定一个切实可行的计划。", "Wǒmen yào zhìdìng yígè qièshí kěxíng de jìhuà", "Kita harus menyusun rencana yang realistis dan dapat dijalankan.", hskLevel = 6),
                        Word("w233_12", "流量", "liúliàng", "kuota data / arus", "Kosakata HSK 6", "我们要制定一个切实可行的计划。", "Wǒmen yào zhìdìng yígè qièshí kěxíng de jìhuà", "Kita harus menyusun rencana yang realistis dan dapat dijalankan.", hskLevel = 6)
                    ),
                    exercises = bab233Stage4Part1Exercises,
                    exercisesPart1 = bab233Stage4Part1Exercises,
                    exercisesPart2 = bab233Stage4Part2Exercises
                ),
                Lesson(
                    id = "u233_l5",
                    title = "Kata Bantu: Untai, Tetes & Topi",
                    subtitle = "Kosakata 串, 滴, 顶",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 串, 滴, 顶.",
                    newWords = listOf(
                        Word("w233_13", "串", "chuàn", "untai / tusuk", "Kosakata HSK 6", "我在夜市买了一串糖葫芦。", "Wǒ zài yèshì mǎi le yí chuàn tánghúlu", "Saya membeli setusuk manisan buah di pasar malam.", hskLevel = 6),
                        Word("w233_14", "滴", "dī", "tetes", "Kosakata HSK 6", "我在夜市买了一串糖葫芦。", "Wǒ zài yèshì mǎi le yí chuàn tánghúlu", "Saya membeli setusuk manisan buah di pasar malam.", hskLevel = 6),
                        Word("w233_15", "顶", "dǐng", "puncak / buah (topi)", "Kosakata HSK 6", "我在夜市买了一串糖葫芦。", "Wǒ zài yèshì mǎi le yí chuàn tánghúlu", "Saya membeli setusuk manisan buah di pasar malam.", hskLevel = 6)
                    ),
                    exercises = bab233Stage5Part1Exercises,
                    exercisesPart1 = bab233Stage5Part1Exercises,
                    exercisesPart2 = bab233Stage5Part2Exercises
                ),
                Lesson(
                    id = "u233_l6",
                    title = "Kata Bantu: Gedung, Kali & Putaran",
                    subtitle = "Kosakata 栋, 番, 轮",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 栋, 番, 轮.",
                    newWords = listOf(
                        Word("w233_16", "栋", "dòng", "gedung (satuan)", "Kosakata HSK 6", "校园里新盖了一栋教学楼。", "Xiàoyuán lǐ xīn gài le yí dòng jiàoxuélóu", "Di dalam kampus baru dibangun satu gedung perkuliahan.", hskLevel = 6),
                        Word("w233_17", "番", "fān", "kali / babak", "Kosakata HSK 6", "校园里新盖了一栋教学楼。", "Xiàoyuán lǐ xīn gài le yí dòng jiàoxuélóu", "Di dalam kampus baru dibangun satu gedung perkuliahan.", hskLevel = 6),
                        Word("w233_18", "轮", "lún", "putaran / giliran", "Kosakata HSK 6", "校园里新盖了一栋教学楼。", "Xiàoyuán lǐ xīn gài le yí dòng jiàoxuélóu", "Di dalam kampus baru dibangun satu gedung perkuliahan.", hskLevel = 6)
                    ),
                    exercises = bab233Stage6Part1Exercises,
                    exercisesPart1 = bab233Stage6Part1Exercises,
                    exercisesPart2 = bab233Stage6Part2Exercises
                ),
                Lesson(
                    id = "u233_l7",
                    title = "Jenis & Alat Musik",
                    subtitle = "Kosakata 样, 乐器",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 样, 乐器.",
                    newWords = listOf(
                        Word("w233_19", "样", "yàng", "macam / jenis", "Kosakata HSK 6", "桌子上摆了五样家常菜。", "Zhuōzishàng bǎi le wǔ yàng jiāchángcài", "Di atas meja tersaji lima macam masakan rumahan.", hskLevel = 6),
                        Word("w233_20", "乐器", "yuèqì", "alat musik", "Kosakata HSK 6", "桌子上摆了五样家常菜。", "Zhuōzishàng bǎi le wǔ yàng jiāchángcài", "Di atas meja tersaji lima macam masakan rumahan.", hskLevel = 6)
                    ),
                    exercises = bab233Stage7Part1Exercises,
                    exercisesPart1 = bab233Stage7Part1Exercises,
                    exercisesPart2 = bab233Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_234",
            unitNumber = 234,
            title = "Telekomunikasi, Satelit, Sinyal & Media Interaktif",
            subtitle = "Menyampaikan, Transmisi & Komunikasi, Saluran, Frekuensi & Hotline, Lorong, Jalur & Umum Dipakai, Probabilitas, Laju & Output",
            bannerTitle = "Telekomunikasi, Satelit, Sinyal & Media Interaktif",
            emoji = "",
            level = "Level 234 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u234_n1", "Menyampaikan, Transmisi & Komunikasi", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u234_l1"),
                PathNode("u234_n2", "Saluran, Frekuensi & Hotline", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u234_l2"),
                PathNode("u234_n3", "Lorong, Jalur & Umum Dipakai", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u234_l3"),
                PathNode("u234_n4", "Probabilitas, Laju & Output", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u234_l4"),
                PathNode("u234_n5", "Menyerukan, Memelopori & Setiap", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u234_l5"),
                PathNode("u234_n6", "Offline, Garis & Melengkung", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u234_l6"),
                PathNode("u234_n7", "Memotong & Satuan Pintu", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u234_l7"),
                PathNode("u234_n8", "Kuis Cerita Bab 234", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u234_l1"),
                PathNode("u234_n9", "Review & Checkpoint Bab 234", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u234_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u234_l1",
                    title = "Menyampaikan, Transmisi & Komunikasi",
                    subtitle = "Kosakata 传达, 传输, 通信",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 传达, 传输, 通信.",
                    newWords = listOf(
                        Word("w234_1", "传达", "chuándá", "menyampaikan", "Kosakata HSK 6", "请帮我把这个通知传达给大家。", "Qǐng bāngwǒ bǎ zhège tōngzhī chuándá gěi dàjiā", "Tolong bantu saya menyampaikan pengumuman ini kepada semua orang.", hskLevel = 6),
                        Word("w234_2", "传输", "chuánshū", "mengirimkan / transmisi", "Kosakata HSK 6", "请帮我把这个通知传达给大家。", "Qǐng bāngwǒ bǎ zhège tōngzhī chuándá gěi dàjiā", "Tolong bantu saya menyampaikan pengumuman ini kepada semua orang.", hskLevel = 6),
                        Word("w234_3", "通信", "tōngxìn", "komunikasi", "Kosakata HSK 6", "请帮我把这个通知传达给大家。", "Qǐng bāngwǒ bǎ zhège tōngzhī chuándá gěi dàjiā", "Tolong bantu saya menyampaikan pengumuman ini kepada semua orang.", hskLevel = 6)
                    ),
                    exercises = bab234Stage1Part1Exercises,
                    exercisesPart1 = bab234Stage1Part1Exercises,
                    exercisesPart2 = bab234Stage1Part2Exercises
                ),
                Lesson(
                    id = "u234_l2",
                    title = "Saluran, Frekuensi & Hotline",
                    subtitle = "Kosakata 频道, 频率, 热线",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 频道, 频率, 热线.",
                    newWords = listOf(
                        Word("w234_4", "频道", "píndào", "saluran / kanal", "Kosakata HSK 6", "爷爷每天晚上都看新闻频道。", "Yéye měitiān wǎnshang dōu kàn xīnwén píndào", "Kakek setiap malam menonton saluran berita.", hskLevel = 6),
                        Word("w234_5", "频率", "pínlǜ", "frekuensi", "Kosakata HSK 6", "爷爷每天晚上都看新闻频道。", "Yéye měitiān wǎnshang dōu kàn xīnwén píndào", "Kakek setiap malam menonton saluran berita.", hskLevel = 6),
                        Word("w234_6", "热线", "rèxiàn", "saluran layanan (hotline)", "Kosakata HSK 6", "爷爷每天晚上都看新闻频道。", "Yéye měitiān wǎnshang dōu kàn xīnwén píndào", "Kakek setiap malam menonton saluran berita.", hskLevel = 6)
                    ),
                    exercises = bab234Stage2Part1Exercises,
                    exercisesPart1 = bab234Stage2Part1Exercises,
                    exercisesPart2 = bab234Stage2Part2Exercises
                ),
                Lesson(
                    id = "u234_l3",
                    title = "Lorong, Jalur & Umum Dipakai",
                    subtitle = "Kosakata 通道, 途径, 通用",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 通道, 途径, 通用.",
                    newWords = listOf(
                        Word("w234_7", "通道", "tōngdào", "lorong / jalur", "Kosakata HSK 6", "请不要在安全通道里堆放物品。", "Qǐng búyào zài ānquán tōngdào lǐ duīfàng wùpǐn", "Mohon jangan menumpuk barang di jalur evakuasi.", hskLevel = 6),
                        Word("w234_8", "途径", "tújìng", "cara / jalur", "Kosakata HSK 6", "请不要在安全通道里堆放物品。", "Qǐng búyào zài ānquán tōngdào lǐ duīfàng wùpǐn", "Mohon jangan menumpuk barang di jalur evakuasi.", hskLevel = 6),
                        Word("w234_9", "通用", "tōngyòng", "berlaku umum", "Kosakata HSK 6", "请不要在安全通道里堆放物品。", "Qǐng búyào zài ānquán tōngdào lǐ duīfàng wùpǐn", "Mohon jangan menumpuk barang di jalur evakuasi.", hskLevel = 6)
                    ),
                    exercises = bab234Stage3Part1Exercises,
                    exercisesPart1 = bab234Stage3Part1Exercises,
                    exercisesPart2 = bab234Stage3Part2Exercises
                ),
                Lesson(
                    id = "u234_l4",
                    title = "Probabilitas, Laju & Output",
                    subtitle = "Kosakata 概率, 率, 输出",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 概率, 率, 输出.",
                    newWords = listOf(
                        Word("w234_10", "概率", "gàilǜ", "kemungkinan / probabilitas", "Kosakata HSK 6", "天气预报说明天下雨的概率很高。", "Tiānqìyùbào shuō míngtiān xiàyǔ de gàilǜ hěn gāo", "Prakiraan cuaca mengatakan kemungkinan hujan besok sangat tinggi.", hskLevel = 6),
                        Word("w234_11", "率", "lǜ", "laju / rasio", "Kosakata HSK 6", "天气预报说明天下雨的概率很高。", "Tiānqìyùbào shuō míngtiān xiàyǔ de gàilǜ hěn gāo", "Prakiraan cuaca mengatakan kemungkinan hujan besok sangat tinggi.", hskLevel = 6),
                        Word("w234_12", "输出", "shūchū", "mengeluarkan / output", "Kosakata HSK 6", "天气预报说明天下雨的概率很高。", "Tiānqìyùbào shuō míngtiān xiàyǔ de gàilǜ hěn gāo", "Prakiraan cuaca mengatakan kemungkinan hujan besok sangat tinggi.", hskLevel = 6)
                    ),
                    exercises = bab234Stage4Part1Exercises,
                    exercisesPart1 = bab234Stage4Part1Exercises,
                    exercisesPart2 = bab234Stage4Part2Exercises
                ),
                Lesson(
                    id = "u234_l5",
                    title = "Menyerukan, Memelopori & Setiap",
                    subtitle = "Kosakata 号召, 率先, 凡是",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 号召, 率先, 凡是.",
                    newWords = listOf(
                        Word("w234_13", "号召", "hàozhào", "menyerukan / mengajak", "Kosakata HSK 6", "社区号召居民一起做好垃圾分类。", "Shèqū hàozhào jūmín yìqǐ zuòhǎo lājī fēnlèi", "Komunitas menyerukan warga agar bersama-sama memilah sampah dengan baik.", hskLevel = 6),
                        Word("w234_14", "率先", "shuàixiān", "memelopori / lebih dulu", "Kosakata HSK 6", "社区号召居民一起做好垃圾分类。", "Shèqū hàozhào jūmín yìqǐ zuòhǎo lājī fēnlèi", "Komunitas menyerukan warga agar bersama-sama memilah sampah dengan baik.", hskLevel = 6),
                        Word("w234_15", "凡是", "fánshì", "setiap / semua yang", "Kosakata HSK 6", "社区号召居民一起做好垃圾分类。", "Shèqū hàozhào jūmín yìqǐ zuòhǎo lājī fēnlèi", "Komunitas menyerukan warga agar bersama-sama memilah sampah dengan baik.", hskLevel = 6)
                    ),
                    exercises = bab234Stage5Part1Exercises,
                    exercisesPart1 = bab234Stage5Part1Exercises,
                    exercisesPart2 = bab234Stage5Part2Exercises
                ),
                Lesson(
                    id = "u234_l6",
                    title = "Offline, Garis & Melengkung",
                    subtitle = "Kosakata 下线, 线, 弯曲",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 下线, 线, 弯曲.",
                    newWords = listOf(
                        Word("w234_16", "下线", "xiàxiàn", "luring / offline", "Kosakata HSK 6", "时间不早了我先下线休息了。", "Shíjiān bùzǎo le wǒ xiān xiàxiàn xiūxi le", "Sudah larut, saya offline dulu untuk beristirahat.", hskLevel = 6),
                        Word("w234_17", "线", "xiàn", "kabel / garis", "Kosakata HSK 6", "时间不早了我先下线休息了。", "Shíjiān bùzǎo le wǒ xiān xiàxiàn xiūxi le", "Sudah larut, saya offline dulu untuk beristirahat.", hskLevel = 6),
                        Word("w234_18", "弯曲", "wānqū", "berkelok / melengkung", "Kosakata HSK 6", "时间不早了我先下线休息了。", "Shíjiān bùzǎo le wǒ xiān xiàxiàn xiūxi le", "Sudah larut, saya offline dulu untuk beristirahat.", hskLevel = 6)
                    ),
                    exercises = bab234Stage6Part1Exercises,
                    exercisesPart1 = bab234Stage6Part1Exercises,
                    exercisesPart2 = bab234Stage6Part2Exercises
                ),
                Lesson(
                    id = "u234_l7",
                    title = "Memotong & Satuan Pintu",
                    subtitle = "Kosakata 割, 扇",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 割, 扇.",
                    newWords = listOf(
                        Word("w234_19", "割", "gē", "memotong / menyabit", "Kosakata HSK 6", "切菜时小心别割伤手指。", "Qiēcài shí xiǎoxīn bié gē shāng shǒuzhǐ", "Saat memotong sayur, hati-hati jangan sampai jari teriris.", hskLevel = 6),
                        Word("w234_20", "扇", "shàn", "daun (pintu/jendela)", "Kosakata HSK 6", "切菜时小心别割伤手指。", "Qiēcài shí xiǎoxīn bié gē shāng shǒuzhǐ", "Saat memotong sayur, hati-hati jangan sampai jari teriris.", hskLevel = 6)
                    ),
                    exercises = bab234Stage7Part1Exercises,
                    exercisesPart1 = bab234Stage7Part1Exercises,
                    exercisesPart2 = bab234Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_235",
            unitNumber = 235,
            title = "Etika Teknologi, Inovasi Masa Depan & Revolusi Industri",
            subtitle = "Langkah, Awal & Kemajuan, Perkembangan, Prospek & Revolusi, Dampak, Sains Populer & Peringkat, Daerah Asal, Memanfaatkan & Kembali",
            bannerTitle = "Etika Teknologi, Inovasi Masa Depan & Revolusi Industri",
            emoji = "",
            level = "Level 235 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u235_n1", "Langkah, Awal & Kemajuan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u235_l1"),
                PathNode("u235_n2", "Perkembangan, Prospek & Revolusi", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u235_l2"),
                PathNode("u235_n3", "Dampak, Sains Populer & Peringkat", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u235_l3"),
                PathNode("u235_n4", "Daerah Asal, Memanfaatkan & Kembali", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u235_l4"),
                PathNode("u235_n5", "Poli Anak, Penyakit Dalam & Takaran", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u235_l5"),
                PathNode("u235_n6", "Liter, Di Hadapan & Yang Pertama", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u235_l6"),
                PathNode("u235_n7", "Di Masa Depan & Pada", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u235_l7"),
                PathNode("u235_n8", "Kuis Cerita Bab 235", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u235_l1"),
                PathNode("u235_n9", "Review & Checkpoint Bab 235", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u235_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u235_l1",
                    title = "Langkah, Awal & Kemajuan",
                    subtitle = "Kosakata 步骤, 初步, 进度",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 步骤, 初步, 进度.",
                    newWords = listOf(
                        Word("w235_1", "步骤", "bùzhòu", "langkah / tahapan", "Kosakata HSK 6", "按照说明书的步骤安装很简单。", "Ànzhào shuōmíngshū de bùzhòu ānzhuāng hěn jiǎndān", "Memasang sesuai langkah di buku petunjuk sangat mudah.", hskLevel = 6),
                        Word("w235_2", "初步", "chūbù", "awal / pendahuluan", "Kosakata HSK 6", "按照说明书的步骤安装很简单。", "Ànzhào shuōmíngshū de bùzhòu ānzhuāng hěn jiǎndān", "Memasang sesuai langkah di buku petunjuk sangat mudah.", hskLevel = 6),
                        Word("w235_3", "进度", "jìndù", "progres / kemajuan", "Kosakata HSK 6", "按照说明书的步骤安装很简单。", "Ànzhào shuōmíngshū de bùzhòu ānzhuāng hěn jiǎndān", "Memasang sesuai langkah di buku petunjuk sangat mudah.", hskLevel = 6)
                    ),
                    exercises = bab235Stage1Part1Exercises,
                    exercisesPart1 = bab235Stage1Part1Exercises,
                    exercisesPart2 = bab235Stage1Part2Exercises
                ),
                Lesson(
                    id = "u235_l2",
                    title = "Perkembangan, Prospek & Revolusi",
                    subtitle = "Kosakata 进展, 前景, 革命",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 进展, 前景, 革命.",
                    newWords = listOf(
                        Word("w235_4", "进展", "jìnzhǎn", "perkembangan", "Kosakata HSK 6", "最近你的研究有什么新进展吗。", "Zuìjìn nǐde yánjiū yǒu shénme xīn jìnzhǎn ma", "Belakangan ini apakah penelitianmu ada perkembangan baru?", hskLevel = 6),
                        Word("w235_5", "前景", "qiánjǐng", "prospek masa depan", "Kosakata HSK 6", "最近你的研究有什么新进展吗。", "Zuìjìn nǐde yánjiū yǒu shénme xīn jìnzhǎn ma", "Belakangan ini apakah penelitianmu ada perkembangan baru?", hskLevel = 6),
                        Word("w235_6", "革命", "gémìng", "revolusi", "Kosakata HSK 6", "最近你的研究有什么新进展吗。", "Zuìjìn nǐde yánjiū yǒu shénme xīn jìnzhǎn ma", "Belakangan ini apakah penelitianmu ada perkembangan baru?", hskLevel = 6)
                    ),
                    exercises = bab235Stage2Part1Exercises,
                    exercisesPart1 = bab235Stage2Part1Exercises,
                    exercisesPart2 = bab235Stage2Part2Exercises
                ),
                Lesson(
                    id = "u235_l3",
                    title = "Dampak, Sains Populer & Peringkat",
                    subtitle = "Kosakata 冲击, 科普, 等级",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 冲击, 科普, 等级.",
                    newWords = listOf(
                        Word("w235_7", "冲击", "chōngjī", "dampak / guncangan", "Kosakata HSK 6", "网购给传统商店带来了很大冲击。", "Wǎnggòu gěi chuántǒng shāngdiàn dàilái le hěndà chōngjī", "Belanja daring membawa dampak besar bagi toko tradisional.", hskLevel = 6),
                        Word("w235_8", "科普", "kēpǔ", "edukasi sains populer", "Kosakata HSK 6", "网购给传统商店带来了很大冲击。", "Wǎnggòu gěi chuántǒng shāngdiàn dàilái le hěndà chōngjī", "Belanja daring membawa dampak besar bagi toko tradisional.", hskLevel = 6),
                        Word("w235_9", "等级", "děngjí", "tingkatan / peringkat", "Kosakata HSK 6", "网购给传统商店带来了很大冲击。", "Wǎnggòu gěi chuántǒng shāngdiàn dàilái le hěndà chōngjī", "Belanja daring membawa dampak besar bagi toko tradisional.", hskLevel = 6)
                    ),
                    exercises = bab235Stage3Part1Exercises,
                    exercisesPart1 = bab235Stage3Part1Exercises,
                    exercisesPart2 = bab235Stage3Part2Exercises
                ),
                Lesson(
                    id = "u235_l4",
                    title = "Daerah Asal, Memanfaatkan & Kembali",
                    subtitle = "Kosakata 产地, 趁, 归",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 产地, 趁, 归.",
                    newWords = listOf(
                        Word("w235_10", "产地", "chǎndì", "daerah asal produksi", "Kosakata HSK 6", "买水果时我喜欢看看产地。", "Mǎi shuǐguǒ shí wǒ xǐhuan kànkan chǎndì", "Saat membeli buah, saya suka melihat daerah asal produksinya.", hskLevel = 6),
                        Word("w235_11", "趁", "chèn", "mumpung / memanfaatkan", "Kosakata HSK 6", "买水果时我喜欢看看产地。", "Mǎi shuǐguǒ shí wǒ xǐhuan kànkan chǎndì", "Saat membeli buah, saya suka melihat daerah asal produksinya.", hskLevel = 6),
                        Word("w235_12", "归", "guī", "kembali / menjadi milik", "Kosakata HSK 6", "买水果时我喜欢看看产地。", "Mǎi shuǐguǒ shí wǒ xǐhuan kànkan chǎndì", "Saat membeli buah, saya suka melihat daerah asal produksinya.", hskLevel = 6)
                    ),
                    exercises = bab235Stage4Part1Exercises,
                    exercisesPart1 = bab235Stage4Part1Exercises,
                    exercisesPart2 = bab235Stage4Part2Exercises
                ),
                Lesson(
                    id = "u235_l5",
                    title = "Poli Anak, Penyakit Dalam & Takaran",
                    subtitle = "Kosakata 儿科, 内科, 毫升",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 儿科, 内科, 毫升.",
                    newWords = listOf(
                        Word("w235_13", "儿科", "érkē", "poli anak / pediatri", "Kosakata HSK 6", "妈妈带发烧的宝宝去医院挂儿科。", "Māma dài fāshāode bǎobao qù yīyuàn guà érkē", "Ibu membawa bayi yang demam ke rumah sakit mendaftar di poli anak.", hskLevel = 6),
                        Word("w235_14", "内科", "nèikē", "penyakit dalam", "Kosakata HSK 6", "妈妈带发烧的宝宝去医院挂儿科。", "Māma dài fāshāode bǎobao qù yīyuàn guà érkē", "Ibu membawa bayi yang demam ke rumah sakit mendaftar di poli anak.", hskLevel = 6),
                        Word("w235_15", "毫升", "háoshēng", "mililiter", "Kosakata HSK 6", "妈妈带发烧的宝宝去医院挂儿科。", "Māma dài fāshāode bǎobao qù yīyuàn guà érkē", "Ibu membawa bayi yang demam ke rumah sakit mendaftar di poli anak.", hskLevel = 6)
                    ),
                    exercises = bab235Stage5Part1Exercises,
                    exercisesPart1 = bab235Stage5Part1Exercises,
                    exercisesPart2 = bab235Stage5Part2Exercises
                ),
                Lesson(
                    id = "u235_l6",
                    title = "Liter, Di Hadapan & Yang Pertama",
                    subtitle = "Kosakata 升, 跟前, 前者",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 升, 跟前, 前者.",
                    newWords = listOf(
                        Word("w235_16", "升", "shēng", "liter", "Kosakata HSK 6", "请帮我给汽车加三十升油。", "Qǐng bāngwǒ gěi qìchē jiā sānshíshēng yóu", "Tolong bantu saya mengisi tiga puluh liter bahan bakar untuk mobil.", hskLevel = 6),
                        Word("w235_17", "跟前", "gēnqián", "di hadapan / di dekat", "Kosakata HSK 6", "请帮我给汽车加三十升油。", "Qǐng bāngwǒ gěi qìchē jiā sānshíshēng yóu", "Tolong bantu saya mengisi tiga puluh liter bahan bakar untuk mobil.", hskLevel = 6),
                        Word("w235_18", "前者", "qiánzhě", "yang pertama", "Kosakata HSK 6", "请帮我给汽车加三十升油。", "Qǐng bāngwǒ gěi qìchē jiā sānshíshēng yóu", "Tolong bantu saya mengisi tiga puluh liter bahan bakar untuk mobil.", hskLevel = 6)
                    ),
                    exercises = bab235Stage6Part1Exercises,
                    exercisesPart1 = bab235Stage6Part1Exercises,
                    exercisesPart2 = bab235Stage6Part2Exercises
                ),
                Lesson(
                    id = "u235_l7",
                    title = "Di Masa Depan & Pada",
                    subtitle = "Kosakata 日后, 于",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 日后, 于.",
                    newWords = listOf(
                        Word("w235_19", "日后", "rìhòu", "di masa depan / kelak", "Kosakata HSK 6", "今天的积累日后一定会派上用场。", "Jīntiān de jīlěi rìhòu yídìng huì pàishàngyòngchǎng", "Bekal yang dikumpulkan hari ini kelak pasti akan berguna.", hskLevel = 6),
                        Word("w235_20", "于", "yú", "pada / di", "Kosakata HSK 6", "今天的积累日后一定会派上用场。", "Jīntiān de jīlěi rìhòu yídìng huì pàishàngyòngchǎng", "Bekal yang dikumpulkan hari ini kelak pasti akan berguna.", hskLevel = 6)
                    ),
                    exercises = bab235Stage7Part1Exercises,
                    exercisesPart1 = bab235Stage7Part1Exercises,
                    exercisesPart2 = bab235Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_236",
            unitNumber = 236,
            title = "Ekonomi Makro, Pertumbuhan, Pendapatan & Pasar",
            subtitle = "Sesi, Adegan & Mengagumi, Megah, Merata & Siklus, Per Kapita, SDM & Sudut Pandang, Memohon, Meminta Bantuan & Masukan",
            bannerTitle = "Ekonomi Makro, Pertumbuhan, Pendapatan & Pasar",
            emoji = "",
            level = "Level 236 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u236_n1", "Sesi, Adegan & Mengagumi", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u236_l1"),
                PathNode("u236_n2", "Megah, Merata & Siklus", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u236_l2"),
                PathNode("u236_n3", "Per Kapita, SDM & Sudut Pandang", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u236_l3"),
                PathNode("u236_n4", "Memohon, Meminta Bantuan & Masukan", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u236_l4"),
                PathNode("u236_n5", "Menunjuk, Memimpin & Arahan", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u236_l5"),
                PathNode("u236_n6", "Mengkritik, Mengalami & Terjebak", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u236_l6"),
                PathNode("u236_n7", "Catur Go & Satu Per Satu", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u236_l7"),
                PathNode("u236_n8", "Kuis Cerita Bab 236", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u236_l1"),
                PathNode("u236_n9", "Review & Checkpoint Bab 236", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u236_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u236_l1",
                    title = "Sesi, Adegan & Mengagumi",
                    subtitle = "Kosakata 场次, 场面, 观赏",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 场次, 场面, 观赏.",
                    newWords = listOf(
                        Word("w236_1", "场次", "chǎngcì", "jumlah sesi / jadwal", "Kosakata HSK 6", "周末电影院增加了不少热门场次。", "Zhōumò diànyǐngyuàn zēngjiāle bùshǎo rèmén chǎngcì", "Akhir pekan bioskop menambah banyak jadwal tayang populer.", hskLevel = 6),
                        Word("w236_2", "场面", "chǎngmiàn", "suasana / adegan", "Kosakata HSK 6", "周末电影院增加了不少热门场次。", "Zhōumò diànyǐngyuàn zēngjiāle bùshǎo rèmén chǎngcì", "Akhir pekan bioskop menambah banyak jadwal tayang populer.", hskLevel = 6),
                        Word("w236_3", "观赏", "guānshǎng", "menikmati pemandangan", "Kosakata HSK 6", "周末电影院增加了不少热门场次。", "Zhōumò diànyǐngyuàn zēngjiāle bùshǎo rèmén chǎngcì", "Akhir pekan bioskop menambah banyak jadwal tayang populer.", hskLevel = 6)
                    ),
                    exercises = bab236Stage1Part1Exercises,
                    exercisesPart1 = bab236Stage1Part1Exercises,
                    exercisesPart2 = bab236Stage1Part2Exercises
                ),
                Lesson(
                    id = "u236_l2",
                    title = "Megah, Merata & Siklus",
                    subtitle = "Kosakata 宏大, 均匀, 周期",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 宏大, 均匀, 周期.",
                    newWords = listOf(
                        Word("w236_4", "宏大", "hóngdà", "megah / berskala besar", "Kosakata HSK 6", "这座新体育场的规模十分宏大。", "Zhèzuò xīn tǐyùchǎng de guīmó shífēn hóngdà", "Skala stadion baru ini sangat megah.", hskLevel = 6),
                        Word("w236_5", "均匀", "jūnyún", "merata / seimbang", "Kosakata HSK 6", "这座新体育场的规模十分宏大。", "Zhèzuò xīn tǐyùchǎng de guīmó shífēn hóngdà", "Skala stadion baru ini sangat megah.", hskLevel = 6),
                        Word("w236_6", "周期", "zhōuqī", "siklus / periode", "Kosakata HSK 6", "这座新体育场的规模十分宏大。", "Zhèzuò xīn tǐyùchǎng de guīmó shífēn hóngdà", "Skala stadion baru ini sangat megah.", hskLevel = 6)
                    ),
                    exercises = bab236Stage2Part1Exercises,
                    exercisesPart1 = bab236Stage2Part1Exercises,
                    exercisesPart2 = bab236Stage2Part2Exercises
                ),
                Lesson(
                    id = "u236_l3",
                    title = "Per Kapita, SDM & Sudut Pandang",
                    subtitle = "Kosakata 人均, 人事, 立场",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 人均, 人事, 立场.",
                    newWords = listOf(
                        Word("w236_7", "人均", "rénjūn", "per kapita / rata-rata", "Kosakata HSK 6", "这家餐厅人均消费大概八十元。", "Zhèjiā cāntīng rénjūn xiāofèi dàgài bāshí yuán", "Rata-rata pengeluaran per orang di restoran ini sekitar delapan puluh yuan.", hskLevel = 6),
                        Word("w236_8", "人事", "rénshì", "sumber daya manusia (HR)", "Kosakata HSK 6", "这家餐厅人均消费大概八十元。", "Zhèjiā cāntīng rénjūn xiāofèi dàgài bāshí yuán", "Rata-rata pengeluaran per orang di restoran ini sekitar delapan puluh yuan.", hskLevel = 6),
                        Word("w236_9", "立场", "lìchǎng", "pendirian / sudut pandang", "Kosakata HSK 6", "这家餐厅人均消费大概八十元。", "Zhèjiā cāntīng rénjūn xiāofèi dàgài bāshí yuán", "Rata-rata pengeluaran per orang di restoran ini sekitar delapan puluh yuan.", hskLevel = 6)
                    ),
                    exercises = bab236Stage3Part1Exercises,
                    exercisesPart1 = bab236Stage3Part1Exercises,
                    exercisesPart2 = bab236Stage3Part2Exercises
                ),
                Lesson(
                    id = "u236_l4",
                    title = "Memohon, Meminta Bantuan & Masukan",
                    subtitle = "Kosakata 求, 求助, 征求",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 求, 求助, 征求.",
                    newWords = listOf(
                        Word("w236_10", "求", "qiú", "meminta / mencari", "Kosakata HSK 6", "遇到困难时别害怕向朋友求助。", "Yùdào kùnnan shí bié hàipà xiàng péngyou qiúzhù", "Saat menghadapi kesulitan, jangan takut meminta bantuan teman.", hskLevel = 6),
                        Word("w236_11", "求助", "qiúzhù", "meminta bantuan", "Kosakata HSK 6", "遇到困难时别害怕向朋友求助。", "Yùdào kùnnan shí bié hàipà xiàng péngyou qiúzhù", "Saat menghadapi kesulitan, jangan takut meminta bantuan teman.", hskLevel = 6),
                        Word("w236_12", "征求", "zhēngqiú", "meminta pendapat", "Kosakata HSK 6", "遇到困难时别害怕向朋友求助。", "Yùdào kùnnan shí bié hàipà xiàng péngyou qiúzhù", "Saat menghadapi kesulitan, jangan takut meminta bantuan teman.", hskLevel = 6)
                    ),
                    exercises = bab236Stage4Part1Exercises,
                    exercisesPart1 = bab236Stage4Part1Exercises,
                    exercisesPart2 = bab236Stage4Part2Exercises
                ),
                Lesson(
                    id = "u236_l5",
                    title = "Menunjuk, Memimpin & Arahan",
                    subtitle = "Kosakata 指定, 指挥, 指示",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 指定, 指挥, 指示.",
                    newWords = listOf(
                        Word("w236_13", "指定", "zhǐdìng", "menentukan / menunjuk", "Kosakata HSK 6", "请把快递送到指定的地点。", "Qǐng bǎ kuàidì sòngdào zhǐdìng de dìdiǎn", "Mohon antar paket ke lokasi yang telah ditentukan.", hskLevel = 6),
                        Word("w236_14", "指挥", "zhǐhuī", "mengarahkan / memimpin", "Kosakata HSK 6", "请把快递送到指定的地点。", "Qǐng bǎ kuàidì sòngdào zhǐdìng de dìdiǎn", "Mohon antar paket ke lokasi yang telah ditentukan.", hskLevel = 6),
                        Word("w236_15", "指示", "zhǐshì", "petunjuk / instruksi", "Kosakata HSK 6", "请把快递送到指定的地点。", "Qǐng bǎ kuàidì sòngdào zhǐdìng de dìdiǎn", "Mohon antar paket ke lokasi yang telah ditentukan.", hskLevel = 6)
                    ),
                    exercises = bab236Stage5Part1Exercises,
                    exercisesPart1 = bab236Stage5Part1Exercises,
                    exercisesPart2 = bab236Stage5Part2Exercises
                ),
                Lesson(
                    id = "u236_l6",
                    title = "Mengkritik, Mengalami & Terjebak",
                    subtitle = "Kosakata 指责, 历经, 陷入",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 指责, 历经, 陷入.",
                    newWords = listOf(
                        Word("w236_16", "指责", "zhǐzé", "menyalahkan / mengkritik", "Kosakata HSK 6", "出了问题应该解决而不是互相指责。", "Chūle wèntí yīnggāi jiějué érbúshì hùxiāng zhǐzé", "Jika muncul masalah harus diselesaikan, bukan saling menyalahkan.", hskLevel = 6),
                        Word("w236_17", "历经", "lìjīng", "melewati / mengalami", "Kosakata HSK 6", "出了问题应该解决而不是互相指责。", "Chūle wèntí yīnggāi jiějué érbúshì hùxiāng zhǐzé", "Jika muncul masalah harus diselesaikan, bukan saling menyalahkan.", hskLevel = 6),
                        Word("w236_18", "陷入", "xiànrù", "terjebak / tenggelam dalam", "Kosakata HSK 6", "出了问题应该解决而不是互相指责。", "Chūle wèntí yīnggāi jiějué érbúshì hùxiāng zhǐzé", "Jika muncul masalah harus diselesaikan, bukan saling menyalahkan.", hskLevel = 6)
                    ),
                    exercises = bab236Stage6Part1Exercises,
                    exercisesPart1 = bab236Stage6Part1Exercises,
                    exercisesPart2 = bab236Stage6Part2Exercises
                ),
                Lesson(
                    id = "u236_l7",
                    title = "Catur Go & Satu Per Satu",
                    subtitle = "Kosakata 围棋, 一一",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 围棋, 一一.",
                    newWords = listOf(
                        Word("w236_19", "围棋", "wéiqí", "permainan catur Go", "Kosakata HSK 6", "周末爸爸经常和邻居下围棋。", "Zhōumò bàba jīngcháng hé línjū xià wéiqí", "Akhir pekan Ayah sering bermain catur Go bersama tetangga.", hskLevel = 6),
                        Word("w236_20", "一一", "yīyī", "satu per satu", "Kosakata HSK 6", "周末爸爸经常和邻居下围棋。", "Zhōumò bàba jīngcháng hé línjū xià wéiqí", "Akhir pekan Ayah sering bermain catur Go bersama tetangga.", hskLevel = 6)
                    ),
                    exercises = bab236Stage7Part1Exercises,
                    exercisesPart1 = bab236Stage7Part1Exercises,
                    exercisesPart2 = bab236Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_237",
            unitNumber = 237,
            title = "Korporasi, Merger, Akuisisi & Struktur Organisasi",
            subtitle = "Korporasi, Merger & Tata Kelola, Kelompok, Berkumpul & Magang, Berkarier, Peluang & Momen Tepat, Pengumuman, Hal Penting & Setelahnya",
            bannerTitle = "Korporasi, Merger, Akuisisi & Struktur Organisasi",
            emoji = "",
            level = "Level 237 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u237_n1", "Korporasi, Merger & Tata Kelola", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u237_l1"),
                PathNode("u237_n2", "Kelompok, Berkumpul & Magang", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u237_l2"),
                PathNode("u237_n3", "Berkarier, Peluang & Momen Tepat", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u237_l3"),
                PathNode("u237_n4", "Pengumuman, Hal Penting & Setelahnya", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u237_l4"),
                PathNode("u237_n5", "Bertengkar, Berkelahi & Kokoh", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u237_l5"),
                PathNode("u237_n6", "Masa Muda, Masehi & Anak Panah", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u237_l6"),
                PathNode("u237_n7", "Kura-Kura & Tenggelam", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u237_l7"),
                PathNode("u237_n8", "Kuis Cerita Bab 237", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u237_l1"),
                PathNode("u237_n9", "Review & Checkpoint Bab 237", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u237_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u237_l1",
                    title = "Korporasi, Merger & Tata Kelola",
                    subtitle = "Kosakata 集团, 合并, 治理",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 集团, 合并, 治理.",
                    newWords = listOf(
                        Word("w237_1", "集团", "jítuán", "grup perusahaan / korporasi", "Kosakata HSK 6", "这两家公司决定明年正式合并。", "Zhè liǎngjiā gōngsī juédìng míngnián zhèngshì hébìng", "Kedua perusahaan ini memutuskan resmi bergabung tahun depan.", hskLevel = 6),
                        Word("w237_2", "合并", "hébìng", "menggabungkan / merger", "Kosakata HSK 6", "这两家公司决定明年正式合并。", "Zhè liǎngjiā gōngsī juédìng míngnián zhèngshì hébìng", "Kedua perusahaan ini memutuskan resmi bergabung tahun depan.", hskLevel = 6),
                        Word("w237_3", "治理", "zhìlǐ", "mengelola / menata", "Kosakata HSK 6", "这两家公司决定明年正式合并。", "Zhè liǎngjiā gōngsī juédìng míngnián zhèngshì hébìng", "Kedua perusahaan ini memutuskan resmi bergabung tahun depan.", hskLevel = 6)
                    ),
                    exercises = bab237Stage1Part1Exercises,
                    exercisesPart1 = bab237Stage1Part1Exercises,
                    exercisesPart2 = bab237Stage1Part2Exercises
                ),
                Lesson(
                    id = "u237_l2",
                    title = "Kelompok, Berkumpul & Magang",
                    subtitle = "Kosakata 团体, 团圆, 徒弟",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 团体, 团圆, 徒弟.",
                    newWords = listOf(
                        Word("w237_4", "团体", "tuántǐ", "kelompok / rombongan", "Kosakata HSK 6", "买团体门票可以享受八折优惠。", "Mǎi tuántǐ ménpiào kěyǐ xiǎngshòu bāzhé yōuhuì", "Membeli tiket rombongan bisa mendapat diskon dua puluh persen.", hskLevel = 6),
                        Word("w237_5", "团圆", "tuányuán", "berkumpul kembali", "Kosakata HSK 6", "买团体门票可以享受八折优惠。", "Mǎi tuántǐ ménpiào kěyǐ xiǎngshòu bāzhé yōuhuì", "Membeli tiket rombongan bisa mendapat diskon dua puluh persen.", hskLevel = 6),
                        Word("w237_6", "徒弟", "túdì", "murid magang / anak didik", "Kosakata HSK 6", "买团体门票可以享受八折优惠。", "Mǎi tuántǐ ménpiào kěyǐ xiǎngshòu bāzhé yōuhuì", "Membeli tiket rombongan bisa mendapat diskon dua puluh persen.", hskLevel = 6)
                    ),
                    exercises = bab237Stage2Part1Exercises,
                    exercisesPart1 = bab237Stage2Part1Exercises,
                    exercisesPart2 = bab237Stage2Part2Exercises
                ),
                Lesson(
                    id = "u237_l3",
                    title = "Berkarier, Peluang & Momen Tepat",
                    subtitle = "Kosakata 从业, 机遇, 时机",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 从业, 机遇, 时机.",
                    newWords = listOf(
                        Word("w237_7", "从业", "cóngyè", "bekerja di bidang profesi", "Kosakata HSK 6", "她在教育行业从业已经十年了。", "Tā zài jiàoyù hángyè cóngyè yǐjīng shínián le", "Dia sudah berkarier di bidang pendidikan selama sepuluh tahun.", hskLevel = 6),
                        Word("w237_8", "机遇", "jīyù", "peluang emas", "Kosakata HSK 6", "她在教育行业从业已经十年了。", "Tā zài jiàoyù hángyè cóngyè yǐjīng shínián le", "Dia sudah berkarier di bidang pendidikan selama sepuluh tahun.", hskLevel = 6),
                        Word("w237_9", "时机", "shíjī", "momen yang tepat", "Kosakata HSK 6", "她在教育行业从业已经十年了。", "Tā zài jiàoyù hángyè cóngyè yǐjīng shínián le", "Dia sudah berkarier di bidang pendidikan selama sepuluh tahun.", hskLevel = 6)
                    ),
                    exercises = bab237Stage3Part1Exercises,
                    exercisesPart1 = bab237Stage3Part1Exercises,
                    exercisesPart2 = bab237Stage3Part2Exercises
                ),
                Lesson(
                    id = "u237_l4",
                    title = "Pengumuman, Hal Penting & Setelahnya",
                    subtitle = "Kosakata 启事, 事项, 事后",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 启事, 事项, 事后.",
                    newWords = listOf(
                        Word("w237_10", "启事", "qǐshì", "pengumuman / iklan singkat", "Kosakata HSK 6", "小区门口贴了一张寻物启事。", "Xiǎoqū ménkǒu tiēle yìzhāng xúnwù qǐshì", "Di gerbang kompleks ditempel selembar pengumuman barang hilang.", hskLevel = 6),
                        Word("w237_11", "事项", "shìxiàng", "hal / poin penting", "Kosakata HSK 6", "小区门口贴了一张寻物启事。", "Xiǎoqū ménkǒu tiēle yìzhāng xúnwù qǐshì", "Di gerbang kompleks ditempel selembar pengumuman barang hilang.", hskLevel = 6),
                        Word("w237_12", "事后", "shìhòu", "setelah kejadian", "Kosakata HSK 6", "小区门口贴了一张寻物启事。", "Xiǎoqū ménkǒu tiēle yìzhāng xúnwù qǐshì", "Di gerbang kompleks ditempel selembar pengumuman barang hilang.", hskLevel = 6)
                    ),
                    exercises = bab237Stage4Part1Exercises,
                    exercisesPart1 = bab237Stage4Part1Exercises,
                    exercisesPart2 = bab237Stage4Part2Exercises
                ),
                Lesson(
                    id = "u237_l5",
                    title = "Bertengkar, Berkelahi & Kokoh",
                    subtitle = "Kosakata 吵架, 打架, 牢",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 吵架, 打架, 牢.",
                    newWords = listOf(
                        Word("w237_13", "吵架", "chǎojià", "bertengkar mulut", "Kosakata HSK 6", "夫妻之间偶尔吵架很正常。", "Fūqī zhījiān ǒu'ěr chǎojià hěn zhèngcháng", "Pasangan suami istri sesekali bertengkar itu hal biasa.", hskLevel = 6),
                        Word("w237_14", "打架", "dǎjià", "berkelahi", "Kosakata HSK 6", "夫妻之间偶尔吵架很正常。", "Fūqī zhījiān ǒu'ěr chǎojià hěn zhèngcháng", "Pasangan suami istri sesekali bertengkar itu hal biasa.", hskLevel = 6),
                        Word("w237_15", "牢", "láo", "kuat / kokoh", "Kosakata HSK 6", "夫妻之间偶尔吵架很正常。", "Fūqī zhījiān ǒu'ěr chǎojià hěn zhèngcháng", "Pasangan suami istri sesekali bertengkar itu hal biasa.", hskLevel = 6)
                    ),
                    exercises = bab237Stage5Part1Exercises,
                    exercisesPart1 = bab237Stage5Part1Exercises,
                    exercisesPart2 = bab237Stage5Part2Exercises
                ),
                Lesson(
                    id = "u237_l6",
                    title = "Masa Muda, Masehi & Anak Panah",
                    subtitle = "Kosakata 青春, 公元, 箭",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 青春, 公元, 箭.",
                    newWords = listOf(
                        Word("w237_16", "青春", "qīngchūn", "masa muda", "Kosakata HSK 6", "大学四年是我最美好的青春。", "Dàxué sìnián shì wǒ zuì měihǎo de qīngchūn", "Empat tahun kuliah adalah masa muda terindah saya.", hskLevel = 6),
                        Word("w237_17", "公元", "gōngyuán", "tarikh Masehi", "Kosakata HSK 6", "大学四年是我最美好的青春。", "Dàxué sìnián shì wǒ zuì měihǎo de qīngchūn", "Empat tahun kuliah adalah masa muda terindah saya.", hskLevel = 6),
                        Word("w237_18", "箭", "jiàn", "anak panah", "Kosakata HSK 6", "大学四年是我最美好的青春。", "Dàxué sìnián shì wǒ zuì měihǎo de qīngchūn", "Empat tahun kuliah adalah masa muda terindah saya.", hskLevel = 6)
                    ),
                    exercises = bab237Stage6Part1Exercises,
                    exercisesPart1 = bab237Stage6Part1Exercises,
                    exercisesPart2 = bab237Stage6Part2Exercises
                ),
                Lesson(
                    id = "u237_l7",
                    title = "Kura-Kura & Tenggelam",
                    subtitle = "Kosakata 乌龟, 淹没",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 乌龟, 淹没.",
                    newWords = listOf(
                        Word("w237_19", "乌龟", "wūguī", "kura-kura", "Kosakata HSK 6", "池塘边有两只小乌龟在晒太阳。", "Chítáng biān yǒu liǎngzhī xiǎo wūguī zài shàitàiyáng", "Di tepi kolam ada dua ekor kura-kura kecil sedang berjemur.", hskLevel = 6),
                        Word("w237_20", "淹没", "yānmò", "menenggelamkan / merendam", "Kosakata HSK 6", "池塘边有两只小乌龟在晒太阳。", "Chítáng biān yǒu liǎngzhī xiǎo wūguī zài shàitàiyáng", "Di tepi kolam ada dua ekor kura-kura kecil sedang berjemur.", hskLevel = 6)
                    ),
                    exercises = bab237Stage7Part1Exercises,
                    exercisesPart1 = bab237Stage7Part1Exercises,
                    exercisesPart2 = bab237Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_238",
            unitNumber = 238,
            title = "Keuangan, Investasi, Saham, Pajak & Aset",
            subtitle = "Keuangan, Aset & Kekayaan, Urusan Keuangan, Mengelola Uang & Modal, Investasi, Saham & Main Saham, Dana, Go Public & Aset",
            bannerTitle = "Keuangan, Investasi, Saham, Pajak & Aset",
            emoji = "",
            level = "Level 238 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u238_n1", "Keuangan, Aset & Kekayaan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u238_l1"),
                PathNode("u238_n2", "Urusan Keuangan, Mengelola Uang & Modal", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u238_l2"),
                PathNode("u238_n3", "Investasi, Saham & Main Saham", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u238_l3"),
                PathNode("u238_n4", "Dana, Go Public & Aset", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u238_l4"),
                PathNode("u238_n5", "Nominal, Uang & Kupon", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u238_l5"),
                PathNode("u238_n6", "Bebas Pajak, Restitusi & Memilih", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u238_l6"),
                PathNode("u238_n7", "Lotere & Sosis", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u238_l7"),
                PathNode("u238_n8", "Kuis Cerita Bab 238", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u238_l1"),
                PathNode("u238_n9", "Review & Checkpoint Bab 238", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u238_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u238_l1",
                    title = "Keuangan, Aset & Kekayaan",
                    subtitle = "Kosakata 金融, 财产, 财富",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 金融, 财产, 财富.",
                    newWords = listOf(
                        Word("w238_1", "金融", "jīnróng", "keuangan / finansial", "Kosakata HSK 6", "姐姐在金融中心的银行工作。", "Jiějie zài jīnróng zhōngxīn de yínháng gōngzuò", "Kakak perempuan bekerja di bank di pusat keuangan.", hskLevel = 6),
                        Word("w238_2", "财产", "cáichǎn", "harta / properti", "Kosakata HSK 6", "姐姐在金融中心的银行工作。", "Jiějie zài jīnróng zhōngxīn de yínháng gōngzuò", "Kakak perempuan bekerja di bank di pusat keuangan.", hskLevel = 6),
                        Word("w238_3", "财富", "cáifù", "kekayaan", "Kosakata HSK 6", "姐姐在金融中心的银行工作。", "Jiějie zài jīnróng zhōngxīn de yínháng gōngzuò", "Kakak perempuan bekerja di bank di pusat keuangan.", hskLevel = 6)
                    ),
                    exercises = bab238Stage1Part1Exercises,
                    exercisesPart1 = bab238Stage1Part1Exercises,
                    exercisesPart2 = bab238Stage1Part2Exercises
                ),
                Lesson(
                    id = "u238_l2",
                    title = "Urusan Keuangan, Mengelola Uang & Modal",
                    subtitle = "Kosakata 财务, 理财, 资本",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 财务, 理财, 资本.",
                    newWords = listOf(
                        Word("w238_4", "财务", "cáiwù", "urusan keuangan", "Kosakata HSK 6", "月底财务部门通常非常忙碌。", "Yuèdǐ cáiwù bùmén tōngcháng fēicháng mánglù", "Di akhir bulan, departemen keuangan biasanya sangat sibuk.", hskLevel = 6),
                        Word("w238_5", "理财", "lǐcái", "mengelola keuangan", "Kosakata HSK 6", "月底财务部门通常非常忙碌。", "Yuèdǐ cáiwù bùmén tōngcháng fēicháng mánglù", "Di akhir bulan, departemen keuangan biasanya sangat sibuk.", hskLevel = 6),
                        Word("w238_6", "资本", "zīběn", "modal", "Kosakata HSK 6", "月底财务部门通常非常忙碌。", "Yuèdǐ cáiwù bùmén tōngcháng fēicháng mánglù", "Di akhir bulan, departemen keuangan biasanya sangat sibuk.", hskLevel = 6)
                    ),
                    exercises = bab238Stage2Part1Exercises,
                    exercisesPart1 = bab238Stage2Part1Exercises,
                    exercisesPart2 = bab238Stage2Part2Exercises
                ),
                Lesson(
                    id = "u238_l3",
                    title = "Investasi, Saham & Main Saham",
                    subtitle = "Kosakata 投资, 股票, 炒股",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 投资, 股票, 炒股.",
                    newWords = listOf(
                        Word("w238_7", "投资", "tóuzī", "investasi / berinvestasi", "Kosakata HSK 6", "投资有风险做决定前要谨慎。", "Tóuzī yǒu fēngxiǎn zuò juédìng qián yào jǐnshèn", "Investasi ada risikonya, harus berhati-hati sebelum mengambil keputusan.", hskLevel = 6),
                        Word("w238_8", "股票", "gǔpiào", "saham", "Kosakata HSK 6", "投资有风险做决定前要谨慎。", "Tóuzī yǒu fēngxiǎn zuò juédìng qián yào jǐnshèn", "Investasi ada risikonya, harus berhati-hati sebelum mengambil keputusan.", hskLevel = 6),
                        Word("w238_9", "炒股", "chǎogǔ", "bermain saham", "Kosakata HSK 6", "投资有风险做决定前要谨慎。", "Tóuzī yǒu fēngxiǎn zuò juédìng qián yào jǐnshèn", "Investasi ada risikonya, harus berhati-hati sebelum mengambil keputusan.", hskLevel = 6)
                    ),
                    exercises = bab238Stage3Part1Exercises,
                    exercisesPart1 = bab238Stage3Part1Exercises,
                    exercisesPart2 = bab238Stage3Part2Exercises
                ),
                Lesson(
                    id = "u238_l4",
                    title = "Dana, Go Public & Aset",
                    subtitle = "Kosakata 基金, 上市, 资产",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 基金, 上市, 资产.",
                    newWords = listOf(
                        Word("w238_10", "基金", "jījīn", "reksa dana / dana", "Kosakata HSK 6", "我每月定投一点指数基金。", "Wǒ měiyuè dìngtóu yìdiǎn zhǐshù jījīn", "Saya rutin menabung sedikit di reksa dana indeks setiap bulan.", hskLevel = 6),
                        Word("w238_11", "上市", "shàngshì", "melantai di bursa / rilis", "Kosakata HSK 6", "我每月定投一点指数基金。", "Wǒ měiyuè dìngtóu yìdiǎn zhǐshù jījīn", "Saya rutin menabung sedikit di reksa dana indeks setiap bulan.", hskLevel = 6),
                        Word("w238_12", "资产", "zīchǎn", "aset", "Kosakata HSK 6", "我每月定投一点指数基金。", "Wǒ měiyuè dìngtóu yìdiǎn zhǐshù jījīn", "Saya rutin menabung sedikit di reksa dana indeks setiap bulan.", hskLevel = 6)
                    ),
                    exercises = bab238Stage4Part1Exercises,
                    exercisesPart1 = bab238Stage4Part1Exercises,
                    exercisesPart2 = bab238Stage4Part2Exercises
                ),
                Lesson(
                    id = "u238_l5",
                    title = "Nominal, Uang & Kupon",
                    subtitle = "Kosakata 金额, 金钱, 券",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 金额, 金钱, 券.",
                    newWords = listOf(
                        Word("w238_13", "金额", "jīn'é", "jumlah nominal uang", "Kosakata HSK 6", "付款前请核对一下账单金额。", "Fùkuǎn qián qǐng héduì yíxià zhàngdān jīn'é", "Sebelum membayar, harap periksa nominal tagihan terlebih dahulu.", hskLevel = 6),
                        Word("w238_14", "金钱", "jīnqián", "uang", "Kosakata HSK 6", "付款前请核对一下账单金额。", "Fùkuǎn qián qǐng héduì yíxià zhàngdān jīn'é", "Sebelum membayar, harap periksa nominal tagihan terlebih dahulu.", hskLevel = 6),
                        Word("w238_15", "券", "quàn", "kupon / voucher", "Kosakata HSK 6", "付款前请核对一下账单金额。", "Fùkuǎn qián qǐng héduì yíxià zhàngdān jīn'é", "Sebelum membayar, harap periksa nominal tagihan terlebih dahulu.", hskLevel = 6)
                    ),
                    exercises = bab238Stage5Part1Exercises,
                    exercisesPart1 = bab238Stage5Part1Exercises,
                    exercisesPart2 = bab238Stage5Part2Exercises
                ),
                Lesson(
                    id = "u238_l6",
                    title = "Bebas Pajak, Restitusi & Memilih",
                    subtitle = "Kosakata 免税, 退税, 投票",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 免税, 退税, 投票.",
                    newWords = listOf(
                        Word("w238_16", "免税", "miǎnshuì", "bebas bea / bebas pajak", "Kosakata HSK 6", "朋友托我在机场免税店买香水。", "Péngyou tuōwǒ zài jīchǎng miǎnshuìdiàn mǎi xiāngshuǐ", "Teman menitip saya membeli parfum di toko bebas bea bandara.", hskLevel = 6),
                        Word("w238_17", "退税", "tuìshuì", "pengembalian pajak", "Kosakata HSK 6", "朋友托我在机场免税店买香水。", "Péngyou tuōwǒ zài jīchǎng miǎnshuìdiàn mǎi xiāngshuǐ", "Teman menitip saya membeli parfum di toko bebas bea bandara.", hskLevel = 6),
                        Word("w238_18", "投票", "tóupiào", "memberikan suara / voting", "Kosakata HSK 6", "朋友托我在机场免税店买香水。", "Péngyou tuōwǒ zài jīchǎng miǎnshuìdiàn mǎi xiāngshuǐ", "Teman menitip saya membeli parfum di toko bebas bea bandara.", hskLevel = 6)
                    ),
                    exercises = bab238Stage6Part1Exercises,
                    exercisesPart1 = bab238Stage6Part1Exercises,
                    exercisesPart2 = bab238Stage6Part2Exercises
                ),
                Lesson(
                    id = "u238_l7",
                    title = "Lotere & Sosis",
                    subtitle = "Kosakata 彩票, 香肠",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 彩票, 香肠.",
                    newWords = listOf(
                        Word("w238_19", "彩票", "cǎipiào", "tiket lotere", "Kosakata HSK 6", "他偶尔买一张彩票碰碰运气。", "Tā ǒu'ěr mǎi yìzhāng cǎipiào pèngpeng yùnqì", "Dia sesekali membeli selembar tiket lotere untuk mengadu peruntungan.", hskLevel = 6),
                        Word("w238_20", "香肠", "xiāngcháng", "sosis", "Kosakata HSK 6", "他偶尔买一张彩票碰碰运气。", "Tā ǒu'ěr mǎi yìzhāng cǎipiào pèngpeng yùnqì", "Dia sesekali membeli selembar tiket lotere untuk mengadu peruntungan.", hskLevel = 6)
                    ),
                    exercises = bab238Stage7Part1Exercises,
                    exercisesPart1 = bab238Stage7Part1Exercises,
                    exercisesPart2 = bab238Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_239",
            unitNumber = 239,
            title = "Perdagangan Internasional, Ekspor-Impor & Bea Cukai",
            subtitle = "Perdagangan, Merek Dagang & Pengeluaran, Hasil Produksi, Menunjukkan & Laporan, Terkenal, Unggul & Industri, Karena, Mudah & Mengirim Uang",
            bannerTitle = "Perdagangan Internasional, Ekspor-Impor & Bea Cukai",
            emoji = "",
            level = "Level 239 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u239_n1", "Perdagangan, Merek Dagang & Pengeluaran", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u239_l1"),
                PathNode("u239_n2", "Hasil Produksi, Menunjukkan & Laporan", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u239_l2"),
                PathNode("u239_n3", "Terkenal, Unggul & Industri", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u239_l3"),
                PathNode("u239_n4", "Karena, Mudah & Mengirim Uang", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u239_l4"),
                PathNode("u239_n5", "Dari Luar, Pinggiran Kota & Keponakan", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u239_l5"),
                PathNode("u239_n6", "Paru-Paru, Bedah & Gandum", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u239_l6"),
                PathNode("u239_n7", "Raja & Bulan", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u239_l7"),
                PathNode("u239_n8", "Kuis Cerita Bab 239", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u239_l1"),
                PathNode("u239_n9", "Review & Checkpoint Bab 239", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u239_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u239_l1",
                    title = "Perdagangan, Merek Dagang & Pengeluaran",
                    subtitle = "Kosakata 贸易, 商标, 支出",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 贸易, 商标, 支出.",
                    newWords = listOf(
                        Word("w239_1", "贸易", "màoyì", "perdagangan", "Kosakata HSK 6", "两国之间的贸易往来越来越频繁。", "Liǎngguó zhījiān de màoyì wǎnglái yuèláiyuè pínfán", "Hubungan perdagangan antara kedua negara semakin sering.", hskLevel = 6),
                        Word("w239_2", "商标", "shāngbiāo", "merek dagang", "Kosakata HSK 6", "两国之间的贸易往来越来越频繁。", "Liǎngguó zhījiān de màoyì wǎnglái yuèláiyuè pínfán", "Hubungan perdagangan antara kedua negara semakin sering.", hskLevel = 6),
                        Word("w239_3", "支出", "zhīchū", "pengeluaran", "Kosakata HSK 6", "两国之间的贸易往来越来越频繁。", "Liǎngguó zhījiān de màoyì wǎnglái yuèláiyuè pínfán", "Hubungan perdagangan antara kedua negara semakin sering.", hskLevel = 6)
                    ),
                    exercises = bab239Stage1Part1Exercises,
                    exercisesPart1 = bab239Stage1Part1Exercises,
                    exercisesPart2 = bab239Stage1Part2Exercises
                ),
                Lesson(
                    id = "u239_l2",
                    title = "Hasil Produksi, Menunjukkan & Laporan",
                    subtitle = "Kosakata 产出, 出示, 汇报",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 产出, 出示, 汇报.",
                    newWords = listOf(
                        Word("w239_4", "产出", "chǎnchū", "hasil produksi / output", "Kosakata HSK 6", "进站时请主动出示您的身份证。", "Jìnzhàn shí qǐng zhǔdòng chūshì nínde shēnfènzhèng", "Saat masuk stasiun, mohon tunjukkan kartu identitas Anda secara aktif.", hskLevel = 6),
                        Word("w239_5", "出示", "chūshì", "menunjukkan", "Kosakata HSK 6", "进站时请主动出示您的身份证。", "Jìnzhàn shí qǐng zhǔdòng chūshì nínde shēnfènzhèng", "Saat masuk stasiun, mohon tunjukkan kartu identitas Anda secara aktif.", hskLevel = 6),
                        Word("w239_6", "汇报", "huìbào", "melaporkan", "Kosakata HSK 6", "进站时请主动出示您的身份证。", "Jìnzhàn shí qǐng zhǔdòng chūshì nínde shēnfènzhèng", "Saat masuk stasiun, mohon tunjukkan kartu identitas Anda secara aktif.", hskLevel = 6)
                    ),
                    exercises = bab239Stage2Part1Exercises,
                    exercisesPart1 = bab239Stage2Part1Exercises,
                    exercisesPart2 = bab239Stage2Part2Exercises
                ),
                Lesson(
                    id = "u239_l3",
                    title = "Terkenal, Unggul & Industri",
                    subtitle = "Kosakata 出名, 杰出, 业",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 出名, 杰出, 业.",
                    newWords = listOf(
                        Word("w239_7", "出名", "chūmíng", "terkenal", "Kosakata HSK 6", "这家老字号面馆在当地很出名。", "Zhèjiā lǎozìhào miànguǎn zài dāngdì hěn chūmíng", "Kedai mi legendaris ini sangat terkenal di daerah setempat.", hskLevel = 6),
                        Word("w239_8", "杰出", "jiéchū", "luar biasa / unggul", "Kosakata HSK 6", "这家老字号面馆在当地很出名。", "Zhèjiā lǎozìhào miànguǎn zài dāngdì hěn chūmíng", "Kedai mi legendaris ini sangat terkenal di daerah setempat.", hskLevel = 6),
                        Word("w239_9", "业", "yè", "industri / bidang usaha", "Kosakata HSK 6", "这家老字号面馆在当地很出名。", "Zhèjiā lǎozìhào miànguǎn zài dāngdì hěn chūmíng", "Kedai mi legendaris ini sangat terkenal di daerah setempat.", hskLevel = 6)
                    ),
                    exercises = bab239Stage3Part1Exercises,
                    exercisesPart1 = bab239Stage3Part1Exercises,
                    exercisesPart2 = bab239Stage3Part2Exercises
                ),
                Lesson(
                    id = "u239_l4",
                    title = "Karena, Mudah & Mengirim Uang",
                    subtitle = "Kosakata 出于, 易于, 汇",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 出于, 易于, 汇.",
                    newWords = listOf(
                        Word("w239_10", "出于", "chūyú", "karena / didasari oleh", "Kosakata HSK 6", "出于安全考虑请大家系好安全带。", "Chūyú ānquán kǎolǜ qǐng dàjiā jìhǎo ānquándài", "Demi pertimbangan keamanan, mohon semua mengenakan sabuk pengaman.", hskLevel = 6),
                        Word("w239_11", "易于", "yìyú", "mudah untuk", "Kosakata HSK 6", "出于安全考虑请大家系好安全带。", "Chūyú ānquán kǎolǜ qǐng dàjiā jìhǎo ānquándài", "Demi pertimbangan keamanan, mohon semua mengenakan sabuk pengaman.", hskLevel = 6),
                        Word("w239_12", "汇", "huì", "mengirim uang / berkumpul", "Kosakata HSK 6", "出于安全考虑请大家系好安全带。", "Chūyú ānquán kǎolǜ qǐng dàjiā jìhǎo ānquándài", "Demi pertimbangan keamanan, mohon semua mengenakan sabuk pengaman.", hskLevel = 6)
                    ),
                    exercises = bab239Stage4Part1Exercises,
                    exercisesPart1 = bab239Stage4Part1Exercises,
                    exercisesPart2 = bab239Stage4Part2Exercises
                ),
                Lesson(
                    id = "u239_l5",
                    title = "Dari Luar, Pinggiran Kota & Keponakan",
                    subtitle = "Kosakata 外来, 郊外, 外甥",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 外来, 郊外, 外甥.",
                    newWords = listOf(
                        Word("w239_13", "外来", "wàilái", "dari luar / asing", "Kosakata HSK 6", "周末我们开车去郊外露营野餐。", "Zhōumò wǒmen kāichē qù jiāowài lùyíng yěcān", "Akhir pekan kami menyetir ke pinggiran kota untuk berkemah dan piknik.", hskLevel = 6),
                        Word("w239_14", "郊外", "jiāowài", "pinggiran kota", "Kosakata HSK 6", "周末我们开车去郊外露营野餐。", "Zhōumò wǒmen kāichē qù jiāowài lùyíng yěcān", "Akhir pekan kami menyetir ke pinggiran kota untuk berkemah dan piknik.", hskLevel = 6),
                        Word("w239_15", "外甥", "wàisheng", "keponakan laki-laki", "Kosakata HSK 6", "周末我们开车去郊外露营野餐。", "Zhōumò wǒmen kāichē qù jiāowài lùyíng yěcān", "Akhir pekan kami menyetir ke pinggiran kota untuk berkemah dan piknik.", hskLevel = 6)
                    ),
                    exercises = bab239Stage5Part1Exercises,
                    exercisesPart1 = bab239Stage5Part1Exercises,
                    exercisesPart2 = bab239Stage5Part2Exercises
                ),
                Lesson(
                    id = "u239_l6",
                    title = "Paru-Paru, Bedah & Gandum",
                    subtitle = "Kosakata 肺, 外科, 小麦",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 肺, 外科, 小麦.",
                    newWords = listOf(
                        Word("w239_16", "肺", "fèi", "paru-paru", "Kosakata HSK 6", "多呼吸新鲜空气对肺很有好处。", "Duō hūxī xīnxiān kōngqì duì fèi hěn yǒuhǎochù", "Banyak menghirup udara segar sangat baik bagi paru-paru.", hskLevel = 6),
                        Word("w239_17", "外科", "wàikē", "bedah / poli bedah", "Kosakata HSK 6", "多呼吸新鲜空气对肺很有好处。", "Duō hūxī xīnxiān kōngqì duì fèi hěn yǒuhǎochù", "Banyak menghirup udara segar sangat baik bagi paru-paru.", hskLevel = 6),
                        Word("w239_18", "小麦", "xiǎomài", "gandum", "Kosakata HSK 6", "多呼吸新鲜空气对肺很有好处。", "Duō hūxī xīnxiān kōngqì duì fèi hěn yǒuhǎochù", "Banyak menghirup udara segar sangat baik bagi paru-paru.", hskLevel = 6)
                    ),
                    exercises = bab239Stage6Part1Exercises,
                    exercisesPart1 = bab239Stage6Part1Exercises,
                    exercisesPart2 = bab239Stage6Part2Exercises
                ),
                Lesson(
                    id = "u239_l7",
                    title = "Raja & Bulan",
                    subtitle = "Kosakata 国王, 月球",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 国王, 月球.",
                    newWords = listOf(
                        Word("w239_19", "国王", "guówáng", "raja", "Kosakata HSK 6", "童话故事里有一位善良的国王。", "Tónghuà gùshi lǐ yǒuyíwèi shànliángde guówáng", "Di dalam cerita dongeng ada seorang raja yang baik hati.", hskLevel = 6),
                        Word("w239_20", "月球", "yuèqiú", "bulan (satelit bumi)", "Kosakata HSK 6", "童话故事里有一位善良的国王。", "Tónghuà gùshi lǐ yǒuyíwèi shànliángde guówáng", "Di dalam cerita dongeng ada seorang raja yang baik hati.", hskLevel = 6)
                    ),
                    exercises = bab239Stage7Part1Exercises,
                    exercisesPart1 = bab239Stage7Part1Exercises,
                    exercisesPart2 = bab239Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_240",
            unitNumber = 240,
            title = "Strategi Bisnis, Persaingan, Merek & Konsumen",
            subtitle = "Laris, Promosi & Produk Olahan, Pasar Saham, Membatalkan & Rekrutmen, Koordinasi, Celah & Terputus, Berjuang, Menghadapi & Berlawanan",
            bannerTitle = "Strategi Bisnis, Persaingan, Merek & Konsumen",
            emoji = "",
            level = "Level 240 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u240_n1", "Laris, Promosi & Produk Olahan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u240_l1"),
                PathNode("u240_n2", "Pasar Saham, Membatalkan & Rekrutmen", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u240_l2"),
                PathNode("u240_n3", "Koordinasi, Celah & Terputus", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u240_l3"),
                PathNode("u240_n4", "Berjuang, Menghadapi & Berlawanan", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u240_l4"),
                PathNode("u240_n5", "Berdebat, Memperebutkan & Di Tempat", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u240_l5"),
                PathNode("u240_n6", "Simetris, Merah Muda & Menempel", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u240_l6"),
                PathNode("u240_n7", "Menembak & Pencuri", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u240_l7"),
                PathNode("u240_n8", "Kuis Cerita Bab 240", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u240_l1"),
                PathNode("u240_n9", "Review & Checkpoint Bab 240", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u240_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u240_l1",
                    title = "Laris, Promosi & Produk Olahan",
                    subtitle = "Kosakata 畅销, 推销, 制品",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 畅销, 推销, 制品.",
                    newWords = listOf(
                        Word("w240_1", "畅销", "chàngxiāo", "laris manis", "Kosakata HSK 6", "这本新出版的小说非常畅销。", "Zhèběn xīn chūbǎn de xiǎoshuō fēicháng chàngxiāo", "Novel yang baru terbit ini sangat laris manis.", hskLevel = 6),
                        Word("w240_2", "推销", "tuīxiāo", "mempromosikan / menjual", "Kosakata HSK 6", "这本新出版的小说非常畅销。", "Zhèběn xīn chūbǎn de xiǎoshuō fēicháng chàngxiāo", "Novel yang baru terbit ini sangat laris manis.", hskLevel = 6),
                        Word("w240_3", "制品", "zhìpǐn", "produk olahan", "Kosakata HSK 6", "这本新出版的小说非常畅销。", "Zhèběn xīn chūbǎn de xiǎoshuō fēicháng chàngxiāo", "Novel yang baru terbit ini sangat laris manis.", hskLevel = 6)
                    ),
                    exercises = bab240Stage1Part1Exercises,
                    exercisesPart1 = bab240Stage1Part1Exercises,
                    exercisesPart2 = bab240Stage1Part2Exercises
                ),
                Lesson(
                    id = "u240_l2",
                    title = "Pasar Saham, Membatalkan & Rekrutmen",
                    subtitle = "Kosakata 股市, 撤销, 招",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 股市, 撤销, 招.",
                    newWords = listOf(
                        Word("w240_4", "股市", "gǔshì", "pasar saham", "Kosakata HSK 6", "今天股市行情不错很多板块上涨。", "Jīntiān gǔshì hángqíng búcuò hěnduō bǎnkuài shàngzhǎng", "Kondisi pasar saham hari ini bagus, banyak sektor naik.", hskLevel = 6),
                        Word("w240_5", "撤销", "chèxiāo", "membatalkan", "Kosakata HSK 6", "今天股市行情不错很多板块上涨。", "Jīntiān gǔshì hángqíng búcuò hěnduō bǎnkuài shàngzhǎng", "Kondisi pasar saham hari ini bagus, banyak sektor naik.", hskLevel = 6),
                        Word("w240_6", "招", "zhāo", "merekrut / mencari", "Kosakata HSK 6", "今天股市行情不错很多板块上涨。", "Jīntiān gǔshì hángqíng búcuò hěnduō bǎnkuài shàngzhǎng", "Kondisi pasar saham hari ini bagus, banyak sektor naik.", hskLevel = 6)
                    ),
                    exercises = bab240Stage2Part1Exercises,
                    exercisesPart1 = bab240Stage2Part1Exercises,
                    exercisesPart2 = bab240Stage2Part2Exercises
                ),
                Lesson(
                    id = "u240_l3",
                    title = "Koordinasi, Celah & Terputus",
                    subtitle = "Kosakata 对接, 漏洞, 中断",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 对接, 漏洞, 中断.",
                    newWords = listOf(
                        Word("w240_7", "对接", "duìjiē", "menghubungkan / koordinasi", "Kosakata HSK 6", "明天我去和合作方对接活动细节。", "Míngtiān wǒ qù hé hézuòfāng duìjiē huódòng xìjié", "Besok saya pergi berkoordinasi dengan mitra mengenai detail acara.", hskLevel = 6),
                        Word("w240_8", "漏洞", "lòudòng", "celah / kekurangan", "Kosakata HSK 6", "明天我去和合作方对接活动细节。", "Míngtiān wǒ qù hé hézuòfāng duìjiē huódòng xìjié", "Besok saya pergi berkoordinasi dengan mitra mengenai detail acara.", hskLevel = 6),
                        Word("w240_9", "中断", "zhōngduàn", "terputus / terhenti", "Kosakata HSK 6", "明天我去和合作方对接活动细节。", "Míngtiān wǒ qù hé hézuòfāng duìjiē huódòng xìjié", "Besok saya pergi berkoordinasi dengan mitra mengenai detail acara.", hskLevel = 6)
                    ),
                    exercises = bab240Stage3Part1Exercises,
                    exercisesPart1 = bab240Stage3Part1Exercises,
                    exercisesPart2 = bab240Stage3Part2Exercises
                ),
                Lesson(
                    id = "u240_l4",
                    title = "Berjuang, Menghadapi & Berlawanan",
                    subtitle = "Kosakata 斗争, 对抗, 对立",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 斗争, 对抗, 对立.",
                    newWords = listOf(
                        Word("w240_10", "斗争", "dòuzhēng", "berjuang / perjuangan", "Kosakata HSK 6", "他勇敢地与病魔斗争终于康复了。", "Tā yǒnggǎnde yǔ bìngmó dòuzhēng zhōngyú kāngfù le", "Dia berjuang dengan berani melawan penyakit hingga akhirnya sembuh.", hskLevel = 6),
                        Word("w240_11", "对抗", "duìkàng", "menghadapi / melawan", "Kosakata HSK 6", "他勇敢地与病魔斗争终于康复了。", "Tā yǒnggǎnde yǔ bìngmó dòuzhēng zhōngyú kāngfù le", "Dia berjuang dengan berani melawan penyakit hingga akhirnya sembuh.", hskLevel = 6),
                        Word("w240_12", "对立", "duìlì", "berlawanan / bertentangan", "Kosakata HSK 6", "他勇敢地与病魔斗争终于康复了。", "Tā yǒnggǎnde yǔ bìngmó dòuzhēng zhōngyú kāngfù le", "Dia berjuang dengan berani melawan penyakit hingga akhirnya sembuh.", hskLevel = 6)
                    ),
                    exercises = bab240Stage4Part1Exercises,
                    exercisesPart1 = bab240Stage4Part1Exercises,
                    exercisesPart2 = bab240Stage4Part2Exercises
                ),
                Lesson(
                    id = "u240_l5",
                    title = "Berdebat, Memperebutkan & Di Tempat",
                    subtitle = "Kosakata 争吵, 争夺, 当场",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 争吵, 争夺, 当场.",
                    newWords = listOf(
                        Word("w240_13", "争吵", "zhēngchǎo", "berdebat / bertengkar", "Kosakata HSK 6", "遇到分歧要冷静沟通不要争吵。", "Yùdào fēnqí yào lěngjìng gōutōng búyào zhēngchǎo", "Saat ada perbedaan pendapat, komunikasikan dengan tenang jangan bertengkar.", hskLevel = 6),
                        Word("w240_14", "争夺", "zhēngduó", "memperebutkan", "Kosakata HSK 6", "遇到分歧要冷静沟通不要争吵。", "Yùdào fēnqí yào lěngjìng gōutōng búyào zhēngchǎo", "Saat ada perbedaan pendapat, komunikasikan dengan tenang jangan bertengkar.", hskLevel = 6),
                        Word("w240_15", "当场", "dāngchǎng", "di tempat / seketika", "Kosakata HSK 6", "遇到分歧要冷静沟通不要争吵。", "Yùdào fēnqí yào lěngjìng gōutōng búyào zhēngchǎo", "Saat ada perbedaan pendapat, komunikasikan dengan tenang jangan bertengkar.", hskLevel = 6)
                    ),
                    exercises = bab240Stage5Part1Exercises,
                    exercisesPart1 = bab240Stage5Part1Exercises,
                    exercisesPart2 = bab240Stage5Part2Exercises
                ),
                Lesson(
                    id = "u240_l6",
                    title = "Simetris, Merah Muda & Menempel",
                    subtitle = "Kosakata 对称, 粉, 粘",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 对称, 粉, 粘.",
                    newWords = listOf(
                        Word("w240_16", "对称", "duìchèn", "simetris", "Kosakata HSK 6", "中国传统建筑非常讲究左右对称。", "Zhōngguó chuántǒng jiànzhù fēicháng jiǎngjiu zuǒyòu duìchèn", "Arsitektur tradisional Tiongkok sangat mengutamakan simetri kiri-kanan.", hskLevel = 6),
                        Word("w240_17", "粉", "fěn", "bubuk / merah muda", "Kosakata HSK 6", "中国传统建筑非常讲究左右对称。", "Zhōngguó chuántǒng jiànzhù fēicháng jiǎngjiu zuǒyòu duìchèn", "Arsitektur tradisional Tiongkok sangat mengutamakan simetri kiri-kanan.", hskLevel = 6),
                        Word("w240_18", "粘", "zhān", "menempel / merekat", "Kosakata HSK 6", "中国传统建筑非常讲究左右对称。", "Zhōngguó chuántǒng jiànzhù fēicháng jiǎngjiu zuǒyòu duìchèn", "Arsitektur tradisional Tiongkok sangat mengutamakan simetri kiri-kanan.", hskLevel = 6)
                    ),
                    exercises = bab240Stage6Part1Exercises,
                    exercisesPart1 = bab240Stage6Part1Exercises,
                    exercisesPart2 = bab240Stage6Part2Exercises
                ),
                Lesson(
                    id = "u240_l7",
                    title = "Menembak & Pencuri",
                    subtitle = "Kosakata 射, 小偷儿",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 射, 小偷儿.",
                    newWords = listOf(
                        Word("w240_19", "射", "shè", "menembak / memancar", "Kosakata HSK 6", "清晨温暖的阳光射进了卧室。", "Qīngchén wēnnuǎnde yángguāng shè jìn le wòshì", "Sinar matahari pagi yang hangat memancar masuk ke kamar tidur.", hskLevel = 6),
                        Word("w240_20", "小偷儿", "xiǎotōur", "pencuri", "Kosakata HSK 6", "清晨温暖的阳光射进了卧室。", "Qīngchén wēnnuǎnde yángguāng shè jìn le wòshì", "Sinar matahari pagi yang hangat memancar masuk ke kamar tidur.", hskLevel = 6)
                    ),
                    exercises = bab240Stage7Part1Exercises,
                    exercisesPart1 = bab240Stage7Part1Exercises,
                    exercisesPart2 = bab240Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_241",
            unitNumber = 241,
            title = "Manajemen Proyek, Koordinasi, Target & Evaluasi",
            subtitle = "Pembagian Kerja, Koordinasi & Pengawas, Survei, Penilaian & Evaluasi, Hasil Nyata, Khasiat & Komentar, Memadukan, Melengkapi & Satu Paket",
            bannerTitle = "Manajemen Proyek, Koordinasi, Target & Evaluasi",
            emoji = "",
            level = "Level 241 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u241_n1", "Pembagian Kerja, Koordinasi & Pengawas", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u241_l1"),
                PathNode("u241_n2", "Survei, Penilaian & Evaluasi", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u241_l2"),
                PathNode("u241_n3", "Hasil Nyata, Khasiat & Komentar", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u241_l3"),
                PathNode("u241_n4", "Memadukan, Melengkapi & Satu Paket", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u241_l4"),
                PathNode("u241_n5", "Rasio Nilai, Daftar Isi & Mata Pelajaran", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u241_l5"),
                PathNode("u241_n6", "Marah, Menembak & Kalung", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u241_l6"),
                PathNode("u241_n7", "Dada & Pembuluh Darah", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u241_l7"),
                PathNode("u241_n8", "Kuis Cerita Bab 241", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u241_l1"),
                PathNode("u241_n9", "Review & Checkpoint Bab 241", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u241_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u241_l1",
                    title = "Pembagian Kerja, Koordinasi & Pengawas",
                    subtitle = "Kosakata 分工, 协调, 主管",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 分工, 协调, 主管.",
                    newWords = listOf(
                        Word("w241_1", "分工", "fēngōng", "pembagian kerja", "Kosakata HSK 6", "大家分工明确工作效率提高很多。", "Dàjiā fēngōng míngquè gōngzuò xiàolǜ tígāo hěnduō", "Pembagian kerja semua orang jelas sehingga efisiensi meningkat pesat.", hskLevel = 6),
                        Word("w241_2", "协调", "xiétiáo", "berkoordinasi", "Kosakata HSK 6", "大家分工明确工作效率提高很多。", "Dàjiā fēngōng míngquè gōngzuò xiàolǜ tígāo hěnduō", "Pembagian kerja semua orang jelas sehingga efisiensi meningkat pesat.", hskLevel = 6),
                        Word("w241_3", "主管", "zhǔguǎn", "pengawas / kepala bagian", "Kosakata HSK 6", "大家分工明确工作效率提高很多。", "Dàjiā fēngōng míngquè gōngzuò xiàolǜ tígāo hěnduō", "Pembagian kerja semua orang jelas sehingga efisiensi meningkat pesat.", hskLevel = 6)
                    ),
                    exercises = bab241Stage1Part1Exercises,
                    exercisesPart1 = bab241Stage1Part1Exercises,
                    exercisesPart2 = bab241Stage1Part2Exercises
                ),
                Lesson(
                    id = "u241_l2",
                    title = "Survei, Penilaian & Evaluasi",
                    subtitle = "Kosakata 考察, 考核, 评估",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 考察, 考核, 评估.",
                    newWords = listOf(
                        Word("w241_4", "考察", "kǎochá", "meninjau / survei", "Kosakata HSK 6", "团队下周去外地考察新工厂。", "Tuánduì xiàzhōu qù wàidì kǎochá xīn gōngchǎng", "Tim minggu depan pergi ke luar kota meninjau pabrik baru.", hskLevel = 6),
                        Word("w241_5", "考核", "kǎohé", "penilaian kinerja", "Kosakata HSK 6", "团队下周去外地考察新工厂。", "Tuánduì xiàzhōu qù wàidì kǎochá xīn gōngchǎng", "Tim minggu depan pergi ke luar kota meninjau pabrik baru.", hskLevel = 6),
                        Word("w241_6", "评估", "pínggū", "mengevaluasi", "Kosakata HSK 6", "团队下周去外地考察新工厂。", "Tuánduì xiàzhōu qù wàidì kǎochá xīn gōngchǎng", "Tim minggu depan pergi ke luar kota meninjau pabrik baru.", hskLevel = 6)
                    ),
                    exercises = bab241Stage2Part1Exercises,
                    exercisesPart1 = bab241Stage2Part1Exercises,
                    exercisesPart2 = bab241Stage2Part2Exercises
                ),
                Lesson(
                    id = "u241_l3",
                    title = "Hasil Nyata, Khasiat & Komentar",
                    subtitle = "Kosakata 成效, 功效, 评论",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 成效, 功效, 评论.",
                    newWords = listOf(
                        Word("w241_7", "成效", "chéngxiào", "hasil nyata / efektivitas", "Kosakata HSK 6", "坚持运动一个月已经看到明显成效。", "Jiānchí yùndòng yígèyuè yǐjīng kàndào míngxiǎn chéngxiào", "Rutin berolahraga sebulan sudah terlihat hasil nyatanya.", hskLevel = 6),
                        Word("w241_8", "功效", "gōngxiào", "khasiat / manfaat", "Kosakata HSK 6", "坚持运动一个月已经看到明显成效。", "Jiānchí yùndòng yígèyuè yǐjīng kàndào míngxiǎn chéngxiào", "Rutin berolahraga sebulan sudah terlihat hasil nyatanya.", hskLevel = 6),
                        Word("w241_9", "评论", "pínglùn", "berkomentar / ulasan", "Kosakata HSK 6", "坚持运动一个月已经看到明显成效。", "Jiānchí yùndòng yígèyuè yǐjīng kàndào míngxiǎn chéngxiào", "Rutin berolahraga sebulan sudah terlihat hasil nyatanya.", hskLevel = 6)
                    ),
                    exercises = bab241Stage3Part1Exercises,
                    exercisesPart1 = bab241Stage3Part1Exercises,
                    exercisesPart2 = bab241Stage3Part2Exercises
                ),
                Lesson(
                    id = "u241_l4",
                    title = "Memadukan, Melengkapi & Satu Paket",
                    subtitle = "Kosakata 搭配, 配备, 配套",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 搭配, 配备, 配套.",
                    newWords = listOf(
                        Word("w241_10", "搭配", "dāpèi", "memadukan / kombinasi", "Kosakata HSK 6", "这件衬衫搭配牛仔裤非常好看。", "Zhèjiàn chènshān dāpèi niúzǎikù fēicháng hǎokàn", "Kemeja ini dipadukan dengan celana jins sangat bagus.", hskLevel = 6),
                        Word("w241_11", "配备", "pèibèi", "melengkapi fasilitas", "Kosakata HSK 6", "这件衬衫搭配牛仔裤非常好看。", "Zhèjiàn chènshān dāpèi niúzǎikù fēicháng hǎokàn", "Kemeja ini dipadukan dengan celana jins sangat bagus.", hskLevel = 6),
                        Word("w241_12", "配套", "pèitào", "fasilitas pendukung", "Kosakata HSK 6", "这件衬衫搭配牛仔裤非常好看。", "Zhèjiàn chènshān dāpèi niúzǎikù fēicháng hǎokàn", "Kemeja ini dipadukan dengan celana jins sangat bagus.", hskLevel = 6)
                    ),
                    exercises = bab241Stage4Part1Exercises,
                    exercisesPart1 = bab241Stage4Part1Exercises,
                    exercisesPart2 = bab241Stage4Part2Exercises
                ),
                Lesson(
                    id = "u241_l5",
                    title = "Rasio Nilai, Daftar Isi & Mata Pelajaran",
                    subtitle = "Kosakata 性价比, 目录, 科目",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 性价比, 目录, 科目.",
                    newWords = listOf(
                        Word("w241_13", "性价比", "xìngjiàbǐ", "rasio harga-kualitas", "Kosakata HSK 6", "这款耳机音质好而且性价比很高。", "Zhèkuǎn ěrjī yīnzhì hǎo érqiě xìngjiàbǐ hěn gāo", "Headset ini suaranya bagus dan rasio harga-kualitasnya sangat tinggi.", hskLevel = 6),
                        Word("w241_14", "目录", "mùlù", "daftar isi / katalog", "Kosakata HSK 6", "这款耳机音质好而且性价比很高。", "Zhèkuǎn ěrjī yīnzhì hǎo érqiě xìngjiàbǐ hěn gāo", "Headset ini suaranya bagus dan rasio harga-kualitasnya sangat tinggi.", hskLevel = 6),
                        Word("w241_15", "科目", "kēmù", "mata pelajaran / materi", "Kosakata HSK 6", "这款耳机音质好而且性价比很高。", "Zhèkuǎn ěrjī yīnzhì hǎo érqiě xìngjiàbǐ hěn gāo", "Headset ini suaranya bagus dan rasio harga-kualitasnya sangat tinggi.", hskLevel = 6)
                    ),
                    exercises = bab241Stage5Part1Exercises,
                    exercisesPart1 = bab241Stage5Part1Exercises,
                    exercisesPart2 = bab241Stage5Part2Exercises
                ),
                Lesson(
                    id = "u241_l6",
                    title = "Marah, Menembak & Kalung",
                    subtitle = "Kosakata 愤怒, 射击, 项链",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 愤怒, 射击, 项链.",
                    newWords = listOf(
                        Word("w241_16", "愤怒", "fènnù", "marah / geram", "Kosakata HSK 6", "愤怒时先深呼吸让自己冷静下来。", "Fènnù shí xiān shēnhūxī ràngzìjǐ lěngjìng xiàlái", "Saat marah, tarik napas dalam dulu agar diri sendiri tenang.", hskLevel = 6),
                        Word("w241_17", "射击", "shèjī", "menembak (olahraga)", "Kosakata HSK 6", "愤怒时先深呼吸让自己冷静下来。", "Fènnù shí xiān shēnhūxī ràngzìjǐ lěngjìng xiàlái", "Saat marah, tarik napas dalam dulu agar diri sendiri tenang.", hskLevel = 6),
                        Word("w241_18", "项链", "xiàngliàn", "kalung", "Kosakata HSK 6", "愤怒时先深呼吸让自己冷静下来。", "Fènnù shí xiān shēnhūxī ràngzìjǐ lěngjìng xiàlái", "Saat marah, tarik napas dalam dulu agar diri sendiri tenang.", hskLevel = 6)
                    ),
                    exercises = bab241Stage6Part1Exercises,
                    exercisesPart1 = bab241Stage6Part1Exercises,
                    exercisesPart2 = bab241Stage6Part2Exercises
                ),
                Lesson(
                    id = "u241_l7",
                    title = "Dada & Pembuluh Darah",
                    subtitle = "Kosakata 胸, 血管",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 胸, 血管.",
                    newWords = listOf(
                        Word("w241_19", "胸", "xiōng", "dada", "Kosakata HSK 6", "走路时要挺起胸保持良好姿势。", "Zǒulù shí yào tǐngqǐ xiōng bǎochí liánghǎo zīshì", "Saat berjalan, busungkan dada untuk menjaga postur tubuh yang baik.", hskLevel = 6),
                        Word("w241_20", "血管", "xuèguǎn", "pembuluh darah", "Kosakata HSK 6", "走路时要挺起胸保持良好姿势。", "Zǒulù shí yào tǐngqǐ xiōng bǎochí liánghǎo zīshì", "Saat berjalan, busungkan dada untuk menjaga postur tubuh yang baik.", hskLevel = 6)
                    ),
                    exercises = bab241Stage7Part1Exercises,
                    exercisesPart1 = bab241Stage7Part1Exercises,
                    exercisesPart2 = bab241Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_242",
            unitNumber = 242,
            title = "Kontrak, Negosiasi, Hak Kekayaan & Kepatuhan",
            subtitle = "Negosiasi, Berdiskusi & Wawancara, Jaminan, Memberikan & Melanggar Aturan, Edisi, Versi & Model, Pinjaman, Transfer & Sisa",
            bannerTitle = "Kontrak, Negosiasi, Hak Kekayaan & Kepatuhan",
            emoji = "",
            level = "Level 242 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u242_n1", "Negosiasi, Berdiskusi & Wawancara", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u242_l1"),
                PathNode("u242_n2", "Jaminan, Memberikan & Melanggar Aturan", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u242_l2"),
                PathNode("u242_n3", "Edisi, Versi & Model", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u242_l3"),
                PathNode("u242_n4", "Pinjaman, Transfer & Sisa", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u242_l4"),
                PathNode("u242_n5", "Menyertai, Manfaat & Hambatan", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u242_l5"),
                PathNode("u242_n6", "Wakil, Mencampur & Perkemahan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u242_l6"),
                PathNode("u242_n7", "Menderita Penyakit & Golongan Darah", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u242_l7"),
                PathNode("u242_n8", "Kuis Cerita Bab 242", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u242_l1"),
                PathNode("u242_n9", "Review & Checkpoint Bab 242", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u242_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u242_l1",
                    title = "Negosiasi, Berdiskusi & Wawancara",
                    subtitle = "Kosakata 谈判, 谈论, 访谈",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 谈判, 谈论, 访谈.",
                    newWords = listOf(
                        Word("w242_1", "谈判", "tánpàn", "bernegosiasi", "Kosakata HSK 6", "经过三天谈判双方终于达成协议。", "Jīngguò sāntiān tánpàn shuāngfāng zhōngyú dáchéng xiéyì", "Setelah tiga hari bernegosiasi, kedua pihak akhirnya mencapai kesepakatan.", hskLevel = 6),
                        Word("w242_2", "谈论", "tánlùn", "membicarakan / berdiskusi", "Kosakata HSK 6", "经过三天谈判双方终于达成协议。", "Jīngguò sāntiān tánpàn shuāngfāng zhōngyú dáchéng xiéyì", "Setelah tiga hari bernegosiasi, kedua pihak akhirnya mencapai kesepakatan.", hskLevel = 6),
                        Word("w242_3", "访谈", "fǎngtán", "wawancara / bincang", "Kosakata HSK 6", "经过三天谈判双方终于达成协议。", "Jīngguò sāntiān tánpàn shuāngfāng zhōngyú dáchéng xiéyì", "Setelah tiga hari bernegosiasi, kedua pihak akhirnya mencapai kesepakatan.", hskLevel = 6)
                    ),
                    exercises = bab242Stage1Part1Exercises,
                    exercisesPart1 = bab242Stage1Part1Exercises,
                    exercisesPart2 = bab242Stage1Part2Exercises
                ),
                Lesson(
                    id = "u242_l2",
                    title = "Jaminan, Memberikan & Melanggar Aturan",
                    subtitle = "Kosakata 保障, 给予, 违规",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 保障, 给予, 违规.",
                    newWords = listOf(
                        Word("w242_4", "保障", "bǎozhàng", "menjamin / perlindungan", "Kosakata HSK 6", "完善的制度能保障消费者权益。", "Wánshàn de zhìdù néng bǎozhàng xiāofèizhě quányì", "Sistem yang baik dapat menjamin hak-hak konsumen.", hskLevel = 6),
                        Word("w242_5", "给予", "jǐyǔ", "memberikan", "Kosakata HSK 6", "完善的制度能保障消费者权益。", "Wánshàn de zhìdù néng bǎozhàng xiāofèizhě quányì", "Sistem yang baik dapat menjamin hak-hak konsumen.", hskLevel = 6),
                        Word("w242_6", "违规", "wéiguī", "melanggar aturan", "Kosakata HSK 6", "完善的制度能保障消费者权益。", "Wánshàn de zhìdù néng bǎozhàng xiāofèizhě quányì", "Sistem yang baik dapat menjamin hak-hak konsumen.", hskLevel = 6)
                    ),
                    exercises = bab242Stage2Part1Exercises,
                    exercisesPart1 = bab242Stage2Part1Exercises,
                    exercisesPart2 = bab242Stage2Part2Exercises
                ),
                Lesson(
                    id = "u242_l3",
                    title = "Edisi, Versi & Model",
                    subtitle = "Kosakata 版, 版本, 款",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 版, 版本, 款.",
                    newWords = listOf(
                        Word("w242_7", "版", "bǎn", "edisi / cetakan", "Kosakata HSK 6", "我买了这本词典的最新修订版。", "Wǒ mǎile zhèběn cídiǎn de zuìxīn xiūdìng bǎn", "Saya membeli edisi revisi terbaru dari kamus ini.", hskLevel = 6),
                        Word("w242_8", "版本", "bǎnběn", "versi", "Kosakata HSK 6", "我买了这本词典的最新修订版。", "Wǒ mǎile zhèběn cídiǎn de zuìxīn xiūdìng bǎn", "Saya membeli edisi revisi terbaru dari kamus ini.", hskLevel = 6),
                        Word("w242_9", "款", "kuǎn", "model / jenis / dana", "Kosakata HSK 6", "我买了这本词典的最新修订版。", "Wǒ mǎile zhèběn cídiǎn de zuìxīn xiūdìng bǎn", "Saya membeli edisi revisi terbaru dari kamus ini.", hskLevel = 6)
                    ),
                    exercises = bab242Stage3Part1Exercises,
                    exercisesPart1 = bab242Stage3Part1Exercises,
                    exercisesPart2 = bab242Stage3Part2Exercises
                ),
                Lesson(
                    id = "u242_l4",
                    title = "Pinjaman, Transfer & Sisa",
                    subtitle = "Kosakata 贷款, 汇款, 剩余",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 贷款, 汇款, 剩余.",
                    newWords = listOf(
                        Word("w242_10", "贷款", "dàikuǎn", "pinjaman / kredit", "Kosakata HSK 6", "他们夫妻申请了银行贷款买新房。", "Tāmen fūqī shēnqǐng le yínháng dàikuǎn mǎi xīnfáng", "Pasangan suami istri itu mengajukan kredit bank untuk membeli rumah baru.", hskLevel = 6),
                        Word("w242_11", "汇款", "huìkuǎn", "mengirim uang / transfer", "Kosakata HSK 6", "他们夫妻申请了银行贷款买新房。", "Tāmen fūqī shēnqǐng le yínháng dàikuǎn mǎi xīnfáng", "Pasangan suami istri itu mengajukan kredit bank untuk membeli rumah baru.", hskLevel = 6),
                        Word("w242_12", "剩余", "shèngyú", "tersisa / sisa", "Kosakata HSK 6", "他们夫妻申请了银行贷款买新房。", "Tāmen fūqī shēnqǐng le yínháng dàikuǎn mǎi xīnfáng", "Pasangan suami istri itu mengajukan kredit bank untuk membeli rumah baru.", hskLevel = 6)
                    ),
                    exercises = bab242Stage4Part1Exercises,
                    exercisesPart1 = bab242Stage4Part1Exercises,
                    exercisesPart2 = bab242Stage4Part2Exercises
                ),
                Lesson(
                    id = "u242_l5",
                    title = "Menyertai, Manfaat & Hambatan",
                    subtitle = "Kosakata 伴随, 益处, 障碍",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 伴随, 益处, 障碍.",
                    newWords = listOf(
                        Word("w242_13", "伴随", "bànsuí", "menyertai / mengiringi", "Kosakata HSK 6", "优美的音乐伴随我们度过愉快夜晚。", "Yōuměide yīnyuè bànsuí wǒmen dùguò yúkuài yèwǎn", "Musik yang merdu mengiringi kami melewati malam yang menyenangkan.", hskLevel = 6),
                        Word("w242_14", "益处", "yìchù", "manfaat / kegunaan", "Kosakata HSK 6", "优美的音乐伴随我们度过愉快夜晚。", "Yōuměide yīnyuè bànsuí wǒmen dùguò yúkuài yèwǎn", "Musik yang merdu mengiringi kami melewati malam yang menyenangkan.", hskLevel = 6),
                        Word("w242_15", "障碍", "zhàng'ài", "hambatan / rintangan", "Kosakata HSK 6", "优美的音乐伴随我们度过愉快夜晚。", "Yōuměide yīnyuè bànsuí wǒmen dùguò yúkuài yèwǎn", "Musik yang merdu mengiringi kami melewati malam yang menyenangkan.", hskLevel = 6)
                    ),
                    exercises = bab242Stage5Part1Exercises,
                    exercisesPart1 = bab242Stage5Part1Exercises,
                    exercisesPart2 = bab242Stage5Part2Exercises
                ),
                Lesson(
                    id = "u242_l6",
                    title = "Wakil, Mencampur & Perkemahan",
                    subtitle = "Kosakata 副, 混合, 夏令营",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 副, 混合, 夏令营.",
                    newWords = listOf(
                        Word("w242_16", "副", "fù", "wakil", "Kosakata HSK 6", "明天的会议由副经理主持。", "Míngtiān de huìyì yóu fù jīnglǐ zhǔchí", "Rapat besok akan dipimpin oleh wakil manajer.", hskLevel = 6),
                        Word("w242_17", "混合", "hùnhé", "mencampur / gabungan", "Kosakata HSK 6", "明天的会议由副经理主持。", "Míngtiān de huìyì yóu fù jīnglǐ zhǔchí", "Rapat besok akan dipimpin oleh wakil manajer.", hskLevel = 6),
                        Word("w242_18", "夏令营", "xiàlìngyíng", "perkemahan musim panas", "Kosakata HSK 6", "明天的会议由副经理主持。", "Míngtiān de huìyì yóu fù jīnglǐ zhǔchí", "Rapat besok akan dipimpin oleh wakil manajer.", hskLevel = 6)
                    ),
                    exercises = bab242Stage6Part1Exercises,
                    exercisesPart1 = bab242Stage6Part1Exercises,
                    exercisesPart2 = bab242Stage6Part2Exercises
                ),
                Lesson(
                    id = "u242_l7",
                    title = "Menderita Penyakit & Golongan Darah",
                    subtitle = "Kosakata 患, 血型",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 患, 血型.",
                    newWords = listOf(
                        Word("w242_19", "患", "huàn", "menderita (penyakit)", "Kosakata HSK 6", "换季时注意保暖防止患感冒。", "Huànjì shí zhùyì bǎonuǎn fángzhǐ huàn gǎnmào", "Saat pergantian musim, jaga kehangatan agar tidak terkena flu.", hskLevel = 6),
                        Word("w242_20", "血型", "xuèxíng", "golongan darah", "Kosakata HSK 6", "换季时注意保暖防止患感冒。", "Huànjì shí zhùyì bǎonuǎn fángzhǐ huàn gǎnmào", "Saat pergantian musim, jaga kehangatan agar tidak terkena flu.", hskLevel = 6)
                    ),
                    exercises = bab242Stage7Part1Exercises,
                    exercisesPart1 = bab242Stage7Part1Exercises,
                    exercisesPart2 = bab242Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_243",
            unitNumber = 243,
            title = "Dunia Kerja, Kepemimpinan, Promosi & Profesionalisme",
            subtitle = "Staf, Memimpin & Berkemajuan, Berkunjung, Melengkapi & Menopang, Membawa, Melewati & Menghampar, Sisi, Garpu & Lingkaran",
            bannerTitle = "Dunia Kerja, Kepemimpinan, Promosi & Profesionalisme",
            emoji = "",
            level = "Level 243 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u243_n1", "Staf, Memimpin & Berkemajuan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u243_l1"),
                PathNode("u243_n2", "Berkunjung, Melengkapi & Menopang", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u243_l2"),
                PathNode("u243_n3", "Membawa, Melewati & Menghampar", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u243_l3"),
                PathNode("u243_n4", "Sisi, Garpu & Lingkaran", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u243_l4"),
                PathNode("u243_n5", "Mengejek, Menghindari & Melacak", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u243_l5"),
                PathNode("u243_n6", "Basah Kuyup, Memadamkan & Menebang", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u243_l6"),
                PathNode("u243_n7", "Bercampur & Berperang", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u243_l7"),
                PathNode("u243_n8", "Kuis Cerita Bab 243", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u243_l1"),
                PathNode("u243_n9", "Review & Checkpoint Bab 243", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u243_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u243_l1",
                    title = "Staf, Memimpin & Berkemajuan",
                    subtitle = "Kosakata 职员, 主导, 上进",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 职员, 主导, 上进.",
                    newWords = listOf(
                        Word("w243_1", "职员", "zhíyuán", "pegawai / staf kantor", "Kosakata HSK 6", "这栋写字楼里有上千名公司职员。", "Zhèdòng xiězìlóu lǐ yǒu shàngqiān míng gōngsī zhíyuán", "Di gedung perkantoran ini ada lebih dari seribu pegawai perusahaan.", hskLevel = 6),
                        Word("w243_2", "主导", "zhǔdǎo", "memimpin / mendominasi", "Kosakata HSK 6", "这栋写字楼里有上千名公司职员。", "Zhèdòng xiězìlóu lǐ yǒu shàngqiān míng gōngsī zhíyuán", "Di gedung perkantoran ini ada lebih dari seribu pegawai perusahaan.", hskLevel = 6),
                        Word("w243_3", "上进", "shàngjìn", "bersemangat maju", "Kosakata HSK 6", "这栋写字楼里有上千名公司职员。", "Zhèdòng xiězìlóu lǐ yǒu shàngqiān míng gōngsī zhíyuán", "Di gedung perkantoran ini ada lebih dari seribu pegawai perusahaan.", hskLevel = 6)
                    ),
                    exercises = bab243Stage1Part1Exercises,
                    exercisesPart1 = bab243Stage1Part1Exercises,
                    exercisesPart2 = bab243Stage1Part2Exercises
                ),
                Lesson(
                    id = "u243_l2",
                    title = "Berkunjung, Melengkapi & Menopang",
                    subtitle = "Kosakata 拜访, 补, 撑",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 拜访, 补, 撑.",
                    newWords = listOf(
                        Word("w243_4", "拜访", "bàifǎng", "mengunjungi (formal)", "Kosakata HSK 6", "周末我打算去拜访大学时的导师。", "Zhōumò wǒ dǎsuàn qù bàifǎng dàxué shíde dǎoshī", "Akhir pekan saya berencana mengunjungi dosen pembimbing saat kuliah.", hskLevel = 6),
                        Word("w243_5", "补", "bǔ", "menambal / melengkapi", "Kosakata HSK 6", "周末我打算去拜访大学时的导师。", "Zhōumò wǒ dǎsuàn qù bàifǎng dàxué shíde dǎoshī", "Akhir pekan saya berencana mengunjungi dosen pembimbing saat kuliah.", hskLevel = 6),
                        Word("w243_6", "撑", "chēng", "menopang / membuka payung", "Kosakata HSK 6", "周末我打算去拜访大学时的导师。", "Zhōumò wǒ dǎsuàn qù bàifǎng dàxué shíde dǎoshī", "Akhir pekan saya berencana mengunjungi dosen pembimbing saat kuliah.", hskLevel = 6)
                    ),
                    exercises = bab243Stage2Part1Exercises,
                    exercisesPart1 = bab243Stage2Part1Exercises,
                    exercisesPart2 = bab243Stage2Part2Exercises
                ),
                Lesson(
                    id = "u243_l3",
                    title = "Membawa, Melewati & Menghampar",
                    subtitle = "Kosakata 端, 穿过, 铺",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 端, 穿过, 铺.",
                    newWords = listOf(
                        Word("w243_7", "端", "duān", "membawa (dengan tangan)", "Kosakata HSK 6", "服务员端来两碗热腾腾的牛肉面。", "Fúwùyuán duān lái liǎngwǎn rèténgténg de niúròumiàn", "Pelayan membawakan dua mangkuk mi daging sapi yang masih panas.", hskLevel = 6),
                        Word("w243_8", "穿过", "chuānguò", "melewati / melintasi", "Kosakata HSK 6", "服务员端来两碗热腾腾的牛肉面。", "Fúwùyuán duān lái liǎngwǎn rèténgténg de niúròumiàn", "Pelayan membawakan dua mangkuk mi daging sapi yang masih panas.", hskLevel = 6),
                        Word("w243_9", "铺", "pū", "membentangkan / melapisi", "Kosakata HSK 6", "服务员端来两碗热腾腾的牛肉面。", "Fúwùyuán duān lái liǎngwǎn rèténgténg de niúròumiàn", "Pelayan membawakan dua mangkuk mi daging sapi yang masih panas.", hskLevel = 6)
                    ),
                    exercises = bab243Stage3Part1Exercises,
                    exercisesPart1 = bab243Stage3Part1Exercises,
                    exercisesPart2 = bab243Stage3Part2Exercises
                ),
                Lesson(
                    id = "u243_l4",
                    title = "Sisi, Garpu & Lingkaran",
                    subtitle = "Kosakata 侧, 叉, 圈",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 侧, 叉, 圈.",
                    newWords = listOf(
                        Word("w243_10", "侧", "cè", "sisi / sebelah", "Kosakata HSK 6", "道路两侧种满了高大的梧桐树。", "Dàolù liǎng cè zhòngmǎnle gāodàde wútóngshù", "Kedua sisi jalan ditanami penuh pohon besar yang rindang.", hskLevel = 6),
                        Word("w243_11", "叉", "chā", "garpu / menyilang", "Kosakata HSK 6", "道路两侧种满了高大的梧桐树。", "Dàolù liǎng cè zhòngmǎnle gāodàde wútóngshù", "Kedua sisi jalan ditanami penuh pohon besar yang rindang.", hskLevel = 6),
                        Word("w243_12", "圈", "quān", "lingkaran / putaran", "Kosakata HSK 6", "道路两侧种满了高大的梧桐树。", "Dàolù liǎng cè zhòngmǎnle gāodàde wútóngshù", "Kedua sisi jalan ditanami penuh pohon besar yang rindang.", hskLevel = 6)
                    ),
                    exercises = bab243Stage4Part1Exercises,
                    exercisesPart1 = bab243Stage4Part1Exercises,
                    exercisesPart2 = bab243Stage4Part2Exercises
                ),
                Lesson(
                    id = "u243_l5",
                    title = "Mengejek, Menghindari & Melacak",
                    subtitle = "Kosakata 嘲笑, 躲避, 跟踪",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 嘲笑, 躲避, 跟踪.",
                    newWords = listOf(
                        Word("w243_13", "嘲笑", "cháoxiào", "mengejek / menertawakan", "Kosakata HSK 6", "不要嘲笑别人的失误要多鼓励。", "Búyào cháoxiào biérén de shīwù yào duō gǔlì", "Jangan mengejek kesalahan orang lain, berilah lebih banyak semangat.", hskLevel = 6),
                        Word("w243_14", "躲避", "duǒbì", "menghindari / berlindung", "Kosakata HSK 6", "不要嘲笑别人的失误要多鼓励。", "Búyào cháoxiào biérén de shīwù yào duō gǔlì", "Jangan mengejek kesalahan orang lain, berilah lebih banyak semangat.", hskLevel = 6),
                        Word("w243_15", "跟踪", "gēnzōng", "melacak / memantau", "Kosakata HSK 6", "不要嘲笑别人的失误要多鼓励。", "Búyào cháoxiào biérén de shīwù yào duō gǔlì", "Jangan mengejek kesalahan orang lain, berilah lebih banyak semangat.", hskLevel = 6)
                    ),
                    exercises = bab243Stage5Part1Exercises,
                    exercisesPart1 = bab243Stage5Part1Exercises,
                    exercisesPart2 = bab243Stage5Part2Exercises
                ),
                Lesson(
                    id = "u243_l6",
                    title = "Basah Kuyup, Memadamkan & Menebang",
                    subtitle = "Kosakata 淋, 灭, 砍",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 淋, 灭, 砍.",
                    newWords = listOf(
                        Word("w243_16", "淋", "lín", "kehujanan / menyiram", "Kosakata HSK 6", "没带伞他在路上淋得浑身湿透。", "Méidàisǎn tā zài lùshàng línde húnshēn shītòu", "Tidak membawa payung, dia kehujanan sampai basah kuyup di jalan.", hskLevel = 6),
                        Word("w243_17", "灭", "miè", "padam / memadamkan", "Kosakata HSK 6", "没带伞他在路上淋得浑身湿透。", "Méidàisǎn tā zài lùshàng línde húnshēn shītòu", "Tidak membawa payung, dia kehujanan sampai basah kuyup di jalan.", hskLevel = 6),
                        Word("w243_18", "砍", "kǎn", "memotong / menebang", "Kosakata HSK 6", "没带伞他在路上淋得浑身湿透。", "Méidàisǎn tā zài lùshàng línde húnshēn shītòu", "Tidak membawa payung, dia kehujanan sampai basah kuyup di jalan.", hskLevel = 6)
                    ),
                    exercises = bab243Stage6Part1Exercises,
                    exercisesPart1 = bab243Stage6Part1Exercises,
                    exercisesPart2 = bab243Stage6Part2Exercises
                ),
                Lesson(
                    id = "u243_l7",
                    title = "Bercampur & Berperang",
                    subtitle = "Kosakata 混, 打仗",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 混, 打仗.",
                    newWords = listOf(
                        Word("w243_19", "混", "hùn", "bercampur / membaur", "Kosakata HSK 6", "请不要把生食和熟食混在一起。", "Qǐng búyào bǎ shēngshí hé shúshí hùn zàiyìqǐ", "Tolong jangan mencampur makanan mentah dan matang jadi satu.", hskLevel = 6),
                        Word("w243_20", "打仗", "dǎzhàng", "berperang", "Kosakata HSK 6", "请不要把生食和熟食混在一起。", "Qǐng búyào bǎ shēngshí hé shúshí hùn zàiyìqǐ", "Tolong jangan mencampur makanan mentah dan matang jadi satu.", hskLevel = 6)
                    ),
                    exercises = bab243Stage7Part1Exercises,
                    exercisesPart1 = bab243Stage7Part1Exercises,
                    exercisesPart2 = bab243Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_244",
            unitNumber = 244,
            title = "Kewirausahaan, Risiko Usaha, Modal & Ekspansi",
            subtitle = "Pabrikan, Mendirikan & Memperluas, Rugi, Tutup Usaha & Bangkrut, Mengambil Risiko, Menerjang & Untungnya, Meniru, Model Peraga & Miniatur",
            bannerTitle = "Kewirausahaan, Risiko Usaha, Modal & Ekspansi",
            emoji = "",
            level = "Level 244 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u244_n1", "Pabrikan, Mendirikan & Memperluas", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u244_l1"),
                PathNode("u244_n2", "Rugi, Tutup Usaha & Bangkrut", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u244_l2"),
                PathNode("u244_n3", "Mengambil Risiko, Menerjang & Untungnya", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u244_l3"),
                PathNode("u244_n4", "Meniru, Model Peraga & Miniatur", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u244_l4"),
                PathNode("u244_n5", "Merusak, Cedera & Berlebihan", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u244_l5"),
                PathNode("u244_n6", "Berpendapat, Tersebut & Memungut", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u244_l6"),
                PathNode("u244_n7", "Darah & Tangkai", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u244_l7"),
                PathNode("u244_n8", "Kuis Cerita Bab 244", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u244_l1"),
                PathNode("u244_n9", "Review & Checkpoint Bab 244", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u244_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u244_l1",
                    title = "Pabrikan, Mendirikan & Memperluas",
                    subtitle = "Kosakata 厂商, 创办, 扩展",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 厂商, 创办, 扩展.",
                    newWords = listOf(
                        Word("w244_1", "厂商", "chǎngshāng", "pabrikan / produsen", "Kosakata HSK 6", "很多手机厂商今年推出了折叠屏手机。", "Hěnduō shǒujī chǎngshāng jīnnián tuīchūle zhédiépíng shǒujī", "Banyak produsen ponsel tahun ini merilis ponsel layar lipat.", hskLevel = 6),
                        Word("w244_2", "创办", "chuàngbàn", "mendirikan usaha", "Kosakata HSK 6", "很多手机厂商今年推出了折叠屏手机。", "Hěnduō shǒujī chǎngshāng jīnnián tuīchūle zhédiépíng shǒujī", "Banyak produsen ponsel tahun ini merilis ponsel layar lipat.", hskLevel = 6),
                        Word("w244_3", "扩展", "kuòzhǎn", "memperluas / ekspansi", "Kosakata HSK 6", "很多手机厂商今年推出了折叠屏手机。", "Hěnduō shǒujī chǎngshāng jīnnián tuīchūle zhédiépíng shǒujī", "Banyak produsen ponsel tahun ini merilis ponsel layar lipat.", hskLevel = 6)
                    ),
                    exercises = bab244Stage1Part1Exercises,
                    exercisesPart1 = bab244Stage1Part1Exercises,
                    exercisesPart2 = bab244Stage1Part2Exercises
                ),
                Lesson(
                    id = "u244_l2",
                    title = "Rugi, Tutup Usaha & Bangkrut",
                    subtitle = "Kosakata 亏损, 倒闭, 破产",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 亏损, 倒闭, 破产.",
                    newWords = listOf(
                        Word("w244_4", "亏损", "kuīsǔn", "mengalami kerugian", "Kosakata HSK 6", "经过调整这家店终于扭转了亏损。", "Jīngguò tiáozhěng zhèjiā diàn zhōngyú niǔzhuǎn le kuīsǔn", "Setelah penyesuaian, toko ini akhirnya berhasil membalikkan kerugian.", hskLevel = 6),
                        Word("w244_5", "倒闭", "dǎobì", "tutup usaha / gulung tikar", "Kosakata HSK 6", "经过调整这家店终于扭转了亏损。", "Jīngguò tiáozhěng zhèjiā diàn zhōngyú niǔzhuǎn le kuīsǔn", "Setelah penyesuaian, toko ini akhirnya berhasil membalikkan kerugian.", hskLevel = 6),
                        Word("w244_6", "破产", "pòchǎn", "bangkrut / pailit", "Kosakata HSK 6", "经过调整这家店终于扭转了亏损。", "Jīngguò tiáozhěng zhèjiā diàn zhōngyú niǔzhuǎn le kuīsǔn", "Setelah penyesuaian, toko ini akhirnya berhasil membalikkan kerugian.", hskLevel = 6)
                    ),
                    exercises = bab244Stage2Part1Exercises,
                    exercisesPart1 = bab244Stage2Part1Exercises,
                    exercisesPart2 = bab244Stage2Part2Exercises
                ),
                Lesson(
                    id = "u244_l3",
                    title = "Mengambil Risiko, Menerjang & Untungnya",
                    subtitle = "Kosakata 冒险, 冒, 多亏",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 冒险, 冒, 多亏.",
                    newWords = listOf(
                        Word("w244_7", "冒险", "màoxiǎn", "mengambil risiko / petualangan", "Kosakata HSK 6", "天色已经晚了别冒险走山路了。", "Tiānsè yǐjīng wǎnle bié màoxiǎn zǒu shānlù le", "Hari sudah gelap, jangan mengambil risiko melewati jalan gunung.", hskLevel = 6),
                        Word("w244_8", "冒", "mào", "menerjang / mengepul", "Kosakata HSK 6", "天色已经晚了别冒险走山路了。", "Tiānsè yǐjīng wǎnle bié màoxiǎn zǒu shānlù le", "Hari sudah gelap, jangan mengambil risiko melewati jalan gunung.", hskLevel = 6),
                        Word("w244_9", "多亏", "duōkuī", "untungnya / berkat", "Kosakata HSK 6", "天色已经晚了别冒险走山路了。", "Tiānsè yǐjīng wǎnle bié màoxiǎn zǒu shānlù le", "Hari sudah gelap, jangan mengambil risiko melewati jalan gunung.", hskLevel = 6)
                    ),
                    exercises = bab244Stage3Part1Exercises,
                    exercisesPart1 = bab244Stage3Part1Exercises,
                    exercisesPart2 = bab244Stage3Part2Exercises
                ),
                Lesson(
                    id = "u244_l4",
                    title = "Meniru, Model Peraga & Miniatur",
                    subtitle = "Kosakata 模仿, 模特儿, 模型",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 模仿, 模特儿, 模型.",
                    newWords = listOf(
                        Word("w244_10", "模仿", "mófǎng", "meniru", "Kosakata HSK 6", "学外语时多模仿母语者的发音。", "Xué wàiyǔ shí duō mófǎng mǔyǔzhě de fāyīn", "Saat belajar bahasa asing, perbanyak meniru pelafalan penutur asli.", hskLevel = 6),
                        Word("w244_11", "模特儿", "mótèr", "model peraga", "Kosakata HSK 6", "学外语时多模仿母语者的发音。", "Xué wàiyǔ shí duō mófǎng mǔyǔzhě de fāyīn", "Saat belajar bahasa asing, perbanyak meniru pelafalan penutur asli.", hskLevel = 6),
                        Word("w244_12", "模型", "móxíng", "model / miniatur", "Kosakata HSK 6", "学外语时多模仿母语者的发音。", "Xué wàiyǔ shí duō mófǎng mǔyǔzhě de fāyīn", "Saat belajar bahasa asing, perbanyak meniru pelafalan penutur asli.", hskLevel = 6)
                    ),
                    exercises = bab244Stage4Part1Exercises,
                    exercisesPart1 = bab244Stage4Part1Exercises,
                    exercisesPart2 = bab244Stage4Part2Exercises
                ),
                Lesson(
                    id = "u244_l5",
                    title = "Merusak, Cedera & Berlebihan",
                    subtitle = "Kosakata 损坏, 损伤, 夸张",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 损坏, 损伤, 夸张.",
                    newWords = listOf(
                        Word("w244_13", "损坏", "sǔnhuài", "merusak / rusak", "Kosakata HSK 6", "借阅图书馆的书籍要爱护别损坏。", "Jièyuè túshūguǎn de shūjí yào àihù bié sǔnhuài", "Buku yang dipinjam dari perpustakaan harus dijaga agar tidak rusak.", hskLevel = 6),
                        Word("w244_14", "损伤", "sǔnshāng", "cedera / merusak fungsi", "Kosakata HSK 6", "借阅图书馆的书籍要爱护别损坏。", "Jièyuè túshūguǎn de shūjí yào àihù bié sǔnhuài", "Buku yang dipinjam dari perpustakaan harus dijaga agar tidak rusak.", hskLevel = 6),
                        Word("w244_15", "夸张", "kuāzhāng", "berlebihan / lebay", "Kosakata HSK 6", "借阅图书馆的书籍要爱护别损坏。", "Jièyuè túshūguǎn de shūjí yào àihù bié sǔnhuài", "Buku yang dipinjam dari perpustakaan harus dijaga agar tidak rusak.", hskLevel = 6)
                    ),
                    exercises = bab244Stage5Part1Exercises,
                    exercisesPart1 = bab244Stage5Part1Exercises,
                    exercisesPart2 = bab244Stage5Part2Exercises
                ),
                Lesson(
                    id = "u244_l6",
                    title = "Berpendapat, Tersebut & Memungut",
                    subtitle = "Kosakata 主张, 该, 拾",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 主张, 该, 拾.",
                    newWords = listOf(
                        Word("w244_16", "主张", "zhǔzhāng", "berpendapat / menganjurkan", "Kosakata HSK 6", "我主张周末出门运动别总宅在家。", "Wǒ zhǔzhāng zhōumò chūmén yùndòng bié zǒng zháizàijiā", "Saya menganjurkan akhir pekan keluar berolahraga, jangan terus di rumah.", hskLevel = 6),
                        Word("w244_17", "该", "gāi", "tersebut / seharusnya", "Kosakata HSK 6", "我主张周末出门运动别总宅在家。", "Wǒ zhǔzhāng zhōumò chūmén yùndòng bié zǒng zháizàijiā", "Saya menganjurkan akhir pekan keluar berolahraga, jangan terus di rumah.", hskLevel = 6),
                        Word("w244_18", "拾", "shí", "memungut", "Kosakata HSK 6", "我主张周末出门运动别总宅在家。", "Wǒ zhǔzhāng zhōumò chūmén yùndòng bié zǒng zháizàijiā", "Saya menganjurkan akhir pekan keluar berolahraga, jangan terus di rumah.", hskLevel = 6)
                    ),
                    exercises = bab244Stage6Part1Exercises,
                    exercisesPart1 = bab244Stage6Part1Exercises,
                    exercisesPart2 = bab244Stage6Part2Exercises
                ),
                Lesson(
                    id = "u244_l7",
                    title = "Darah & Tangkai",
                    subtitle = "Kosakata 血液, 枝",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 血液, 枝.",
                    newWords = listOf(
                        Word("w244_19", "血液", "xuèyè", "darah", "Kosakata HSK 6", "坚持锻炼可以促进全身血液循环。", "Jiānchí duànliàn kěyǐ cùjìn quánshēn xuèyè xúnhuán", "Rutin berolahraga dapat melancarkan peredaran darah seluruh tubuh.", hskLevel = 6),
                        Word("w244_20", "枝", "zhī", "tangkai / batang", "Kosakata HSK 6", "坚持锻炼可以促进全身血液循环。", "Jiānchí duànliàn kěyǐ cùjìn quánshēn xuèyè xúnhuán", "Rutin berolahraga dapat melancarkan peredaran darah seluruh tubuh.", hskLevel = 6)
                    ),
                    exercises = bab244Stage7Part1Exercises,
                    exercisesPart1 = bab244Stage7Part1Exercises,
                    exercisesPart2 = bab244Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_245",
            unitNumber = 245,
            title = "Layanan Pelanggan, Distribusi, Gudang & Rantai Pasok",
            subtitle = "Gudang, Menyimpan & Penyimpanan Data, Pasokan, Menyediakan & Mengalirkan, Saluran Distribusi, Membagikan & Faktur, Urusan, Jabatan & Membangun Citra",
            bannerTitle = "Layanan Pelanggan, Distribusi, Gudang & Rantai Pasok",
            emoji = "",
            level = "Level 245 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u245_n1", "Gudang, Menyimpan & Penyimpanan Data", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u245_l1"),
                PathNode("u245_n2", "Pasokan, Menyediakan & Mengalirkan", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u245_l2"),
                PathNode("u245_n3", "Saluran Distribusi, Membagikan & Faktur", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u245_l3"),
                PathNode("u245_n4", "Urusan, Jabatan & Membangun Citra", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u245_l4"),
                PathNode("u245_n5", "Mendadak, Meledak & Efek", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u245_l5"),
                PathNode("u245_n6", "Mengikuti, Canggung & Waduk", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u245_l6"),
                PathNode("u245_n7", "Protein & Gatal", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u245_l7"),
                PathNode("u245_n8", "Kuis Cerita Bab 245", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u245_l1"),
                PathNode("u245_n9", "Review & Checkpoint Bab 245", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u245_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u245_l1",
                    title = "Gudang, Menyimpan & Penyimpanan Data",
                    subtitle = "Kosakata 仓库, 储存, 存储",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 仓库, 储存, 存储.",
                    newWords = listOf(
                        Word("w245_1", "仓库", "cāngkù", "gudang", "Kosakata HSK 6", "这批货物昨晚已经全部运进仓库。", "Zhèpī huòwù zuówǎn yǐjīng quánbù yùnjìn cāngkù", "Barang-barang ini semalam sudah semuanya masuk ke gudang.", hskLevel = 6),
                        Word("w245_2", "储存", "chǔcún", "menyimpan persediaan", "Kosakata HSK 6", "这批货物昨晚已经全部运进仓库。", "Zhèpī huòwù zuówǎn yǐjīng quánbù yùnjìn cāngkù", "Barang-barang ini semalam sudah semuanya masuk ke gudang.", hskLevel = 6),
                        Word("w245_3", "存储", "cúnchǔ", "menyimpan data", "Kosakata HSK 6", "这批货物昨晚已经全部运进仓库。", "Zhèpī huòwù zuówǎn yǐjīng quánbù yùnjìn cāngkù", "Barang-barang ini semalam sudah semuanya masuk ke gudang.", hskLevel = 6)
                    ),
                    exercises = bab245Stage1Part1Exercises,
                    exercisesPart1 = bab245Stage1Part1Exercises,
                    exercisesPart2 = bab245Stage1Part2Exercises
                ),
                Lesson(
                    id = "u245_l2",
                    title = "Pasokan, Menyediakan & Mengalirkan",
                    subtitle = "Kosakata 供应, 供给, 输送",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 供应, 供给, 输送.",
                    newWords = listOf(
                        Word("w245_4", "供应", "gōngyìng", "memasok / persediaan", "Kosakata HSK 6", "春节期间超市蔬菜水果供应充足。", "Chūnjié qījiān chāoshì shūcài shuǐguǒ gōngyìng chōngzú", "Selama Imlek, pasokan sayur dan buah di supermarket sangat mencukupi.", hskLevel = 6),
                        Word("w245_5", "供给", "gōngjǐ", "menyediakan pasokan", "Kosakata HSK 6", "春节期间超市蔬菜水果供应充足。", "Chūnjié qījiān chāoshì shūcài shuǐguǒ gōngyìng chōngzú", "Selama Imlek, pasokan sayur dan buah di supermarket sangat mencukupi.", hskLevel = 6),
                        Word("w245_6", "输送", "shūsòng", "menyalurkan / mengangkut", "Kosakata HSK 6", "春节期间超市蔬菜水果供应充足。", "Chūnjié qījiān chāoshì shūcài shuǐguǒ gōngyìng chōngzú", "Selama Imlek, pasokan sayur dan buah di supermarket sangat mencukupi.", hskLevel = 6)
                    ),
                    exercises = bab245Stage2Part1Exercises,
                    exercisesPart1 = bab245Stage2Part1Exercises,
                    exercisesPart2 = bab245Stage2Part2Exercises
                ),
                Lesson(
                    id = "u245_l3",
                    title = "Saluran Distribusi, Membagikan & Faktur",
                    subtitle = "Kosakata 渠道, 发放, 发票",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 渠道, 发放, 发票.",
                    newWords = listOf(
                        Word("w245_7", "渠道", "qúdào", "saluran / kanal", "Kosakata HSK 6", "请通过正规渠道购买演唱会门票。", "Qǐng tōngguò zhèngguī qúdào gòumǎi yǎnchànghuì ménpiào", "Mohon beli tiket konser melalui saluran resmi.", hskLevel = 6),
                        Word("w245_8", "发放", "fāfàng", "membagikan / menyalurkan", "Kosakata HSK 6", "请通过正规渠道购买演唱会门票。", "Qǐng tōngguò zhèngguī qúdào gòumǎi yǎnchànghuì ménpiào", "Mohon beli tiket konser melalui saluran resmi.", hskLevel = 6),
                        Word("w245_9", "发票", "fāpiào", "faktur / nota resmi", "Kosakata HSK 6", "请通过正规渠道购买演唱会门票。", "Qǐng tōngguò zhèngguī qúdào gòumǎi yǎnchànghuì ménpiào", "Mohon beli tiket konser melalui saluran resmi.", hskLevel = 6)
                    ),
                    exercises = bab245Stage3Part1Exercises,
                    exercisesPart1 = bab245Stage3Part1Exercises,
                    exercisesPart2 = bab245Stage3Part2Exercises
                ),
                Lesson(
                    id = "u245_l4",
                    title = "Urusan, Jabatan & Membangun Citra",
                    subtitle = "Kosakata 事务, 职务, 树立",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 事务, 职务, 树立.",
                    newWords = listOf(
                        Word("w245_10", "事务", "shìwù", "urusan / administrasi", "Kosakata HSK 6", "他每天要处理很多日常行政事务。", "Tā měitiān yào chǔlǐ hěnduō rìcháng xíngzhèng shìwù", "Dia setiap hari harus menangani banyak urusan administrasi harian.", hskLevel = 6),
                        Word("w245_11", "职务", "zhíwù", "jabatan / tugas", "Kosakata HSK 6", "他每天要处理很多日常行政事务。", "Tā měitiān yào chǔlǐ hěnduō rìcháng xíngzhèng shìwù", "Dia setiap hari harus menangani banyak urusan administrasi harian.", hskLevel = 6),
                        Word("w245_12", "树立", "shùlì", "membangun / menegakkan", "Kosakata HSK 6", "他每天要处理很多日常行政事务。", "Tā měitiān yào chǔlǐ hěnduō rìcháng xíngzhèng shìwù", "Dia setiap hari harus menangani banyak urusan administrasi harian.", hskLevel = 6)
                    ),
                    exercises = bab245Stage4Part1Exercises,
                    exercisesPart1 = bab245Stage4Part1Exercises,
                    exercisesPart2 = bab245Stage4Part2Exercises
                ),
                Lesson(
                    id = "u245_l5",
                    title = "Mendadak, Meledak & Efek",
                    subtitle = "Kosakata 突发, 爆发, 效应",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 突发, 爆发, 效应.",
                    newWords = listOf(
                        Word("w245_13", "突发", "tūfā", "mendadak / darurat", "Kosakata HSK 6", "面对突发情况大家要保持冷静。", "Miànduì tūfā qíngkuàng dàjiā yào bǎochí lěngjìng", "Menghadapi situasi mendadak, semua orang harus tetap tenang.", hskLevel = 6),
                        Word("w245_14", "爆发", "bàofā", "meledak / pecah", "Kosakata HSK 6", "面对突发情况大家要保持冷静。", "Miànduì tūfā qíngkuàng dàjiā yào bǎochí lěngjìng", "Menghadapi situasi mendadak, semua orang harus tetap tenang.", hskLevel = 6),
                        Word("w245_15", "效应", "xiàoyìng", "efek / dampak berantai", "Kosakata HSK 6", "面对突发情况大家要保持冷静。", "Miànduì tūfā qíngkuàng dàjiā yào bǎochí lěngjìng", "Menghadapi situasi mendadak, semua orang harus tetap tenang.", hskLevel = 6)
                    ),
                    exercises = bab245Stage5Part1Exercises,
                    exercisesPart1 = bab245Stage5Part1Exercises,
                    exercisesPart2 = bab245Stage5Part2Exercises
                ),
                Lesson(
                    id = "u245_l6",
                    title = "Mengikuti, Canggung & Waduk",
                    subtitle = "Kosakata 跟随, 尴尬, 水库",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 跟随, 尴尬, 水库.",
                    newWords = listOf(
                        Word("w245_16", "跟随", "gēnsuí", "mengikuti", "Kosakata HSK 6", "请各位游客紧紧跟随导游不要掉队。", "Qǐng gèwèi yóukè jǐnjǐn gēnsuí dǎoyóu búyào diàoduì", "Mohon para wisatawan mengikuti pemandu dengan dekat agar tidak tertinggal.", hskLevel = 6),
                        Word("w245_17", "尴尬", "gāngà", "canggung / kikuk", "Kosakata HSK 6", "请各位游客紧紧跟随导游不要掉队。", "Qǐng gèwèi yóukè jǐnjǐn gēnsuí dǎoyóu búyào diàoduì", "Mohon para wisatawan mengikuti pemandu dengan dekat agar tidak tertinggal.", hskLevel = 6),
                        Word("w245_18", "水库", "shuǐkù", "waduk / bendungan", "Kosakata HSK 6", "请各位游客紧紧跟随导游不要掉队。", "Qǐng gèwèi yóukè jǐnjǐn gēnsuí dǎoyóu búyào diàoduì", "Mohon para wisatawan mengikuti pemandu dengan dekat agar tidak tertinggal.", hskLevel = 6)
                    ),
                    exercises = bab245Stage6Part1Exercises,
                    exercisesPart1 = bab245Stage6Part1Exercises,
                    exercisesPart2 = bab245Stage6Part2Exercises
                ),
                Lesson(
                    id = "u245_l7",
                    title = "Protein & Gatal",
                    subtitle = "Kosakata 蛋白质, 痒",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 蛋白质, 痒.",
                    newWords = listOf(
                        Word("w245_19", "蛋白质", "dànbáizhì", "protein", "Kosakata HSK 6", "鸡蛋和牛奶含有丰富的蛋白质。", "Jīdàn hé niúnǎi hányǒu fēngfùde dànbáizhì", "Telur dan susu mengandung banyak protein.", hskLevel = 6),
                        Word("w245_20", "痒", "yǎng", "gatal", "Kosakata HSK 6", "鸡蛋和牛奶含有丰富的蛋白质。", "Jīdàn hé niúnǎi hányǒu fēngfùde dànbáizhì", "Telur dan susu mengandung banyak protein.", hskLevel = 6)
                    ),
                    exercises = bab245Stage7Part1Exercises,
                    exercisesPart1 = bab245Stage7Part1Exercises,
                    exercisesPart2 = bab245Stage7Part2Exercises
                )
            )
        )
)

private fun buildHsk6Part2Chunk2(stories: List<Story>): List<UnitCourse> = listOf(
        UnitCourse(
            id = "unit_246",
            unitNumber = 246,
            title = "Hukum, Perundang-undangan, Larangan & Sanksi",
            subtitle = "Hukum, Aturan & Standar, Hukuman, Sanksi & Pelanggaran, Ketat, Dilarang Keras & Tegas, Batas Akhir, Hingga & Tak Terhenti",
            bannerTitle = "Hukum, Perundang-undangan, Larangan & Sanksi",
            emoji = "",
            level = "Level 246 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u246_n1", "Hukum, Aturan & Standar", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u246_l1"),
                PathNode("u246_n2", "Hukuman, Sanksi & Pelanggaran", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u246_l2"),
                PathNode("u246_n3", "Ketat, Dilarang Keras & Tegas", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u246_l3"),
                PathNode("u246_n4", "Batas Akhir, Hingga & Tak Terhenti", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u246_l4"),
                PathNode("u246_n5", "Tak Kuasa, Dingin Ekstrem & Kejahatan", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u246_l5"),
                PathNode("u246_n6", "Pulpen, Cincin & Ilmu Sosial", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u246_l6"),
                PathNode("u246_n7", "Menantu Perempuan & Bibi", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u246_l7"),
                PathNode("u246_n8", "Kuis Cerita Bab 246", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u246_l1"),
                PathNode("u246_n9", "Review & Checkpoint Bab 246", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u246_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u246_l1",
                    title = "Hukum, Aturan & Standar",
                    subtitle = "Kosakata 法定, 法规, 规范",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 法定, 法规, 规范.",
                    newWords = listOf(
                        Word("w246_1", "法定", "fǎdìng", "resmi menurut hukum", "Kosakata HSK 6", "国庆节是全国放假的法定节假日。", "Guóqìngjié shì quánguó fàngjià de fǎdìng jiéjiàrì", "Hari Nasional adalah hari libur resmi nasional.", hskLevel = 6),
                        Word("w246_2", "法规", "fǎguī", "peraturan perundang-undangan", "Kosakata HSK 6", "国庆节是全国放假的法定节假日。", "Guóqìngjié shì quánguó fàngjià de fǎdìng jiéjiàrì", "Hari Nasional adalah hari libur resmi nasional.", hskLevel = 6),
                        Word("w246_3", "规范", "guīfàn", "standar / menertibkan", "Kosakata HSK 6", "国庆节是全国放假的法定节假日。", "Guóqìngjié shì quánguó fàngjià de fǎdìng jiéjiàrì", "Hari Nasional adalah hari libur resmi nasional.", hskLevel = 6)
                    ),
                    exercises = bab246Stage1Part1Exercises,
                    exercisesPart1 = bab246Stage1Part1Exercises,
                    exercisesPart2 = bab246Stage1Part2Exercises
                ),
                Lesson(
                    id = "u246_l2",
                    title = "Hukuman, Sanksi & Pelanggaran",
                    subtitle = "Kosakata 惩罚, 处罚, 犯",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 惩罚, 处罚, 犯.",
                    newWords = listOf(
                        Word("w246_4", "惩罚", "chéngfá", "menghukum", "Kosakata HSK 6", "开车闯红灯会受到严厉的交通处罚。", "Kāichē chuǎnghóngdēng huì shòudào yánlìde jiāotōng chǔfá", "Menerobos lampu merah saat menyetir akan mendapat sanksi lalu lintas.", hskLevel = 6),
                        Word("w246_5", "处罚", "chǔfá", "memberi sanksi", "Kosakata HSK 6", "开车闯红灯会受到严厉的交通处罚。", "Kāichē chuǎnghóngdēng huì shòudào yánlìde jiāotōng chǔfá", "Menerobos lampu merah saat menyetir akan mendapat sanksi lalu lintas.", hskLevel = 6),
                        Word("w246_6", "犯", "fàn", "melakukan kesalahan", "Kosakata HSK 6", "开车闯红灯会受到严厉的交通处罚。", "Kāichē chuǎnghóngdēng huì shòudào yánlìde jiāotōng chǔfá", "Menerobos lampu merah saat menyetir akan mendapat sanksi lalu lintas.", hskLevel = 6)
                    ),
                    exercises = bab246Stage2Part1Exercises,
                    exercisesPart1 = bab246Stage2Part1Exercises,
                    exercisesPart2 = bab246Stage2Part2Exercises
                ),
                Lesson(
                    id = "u246_l3",
                    title = "Ketat, Dilarang Keras & Tegas",
                    subtitle = "Kosakata 严, 严禁, 严厉",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 严, 严禁, 严厉.",
                    newWords = listOf(
                        Word("w246_7", "严", "yán", "ketat", "Kosakata HSK 6", "加油站附近严禁吸烟和使用明火。", "Jiāyóuzhàn fùjìn yánjìn xīyān hé shǐyòng mínghuǒ", "Di sekitar SPBU dilarang keras merokok dan menyalakan api.", hskLevel = 6),
                        Word("w246_8", "严禁", "yánjìn", "melarang keras", "Kosakata HSK 6", "加油站附近严禁吸烟和使用明火。", "Jiāyóuzhàn fùjìn yánjìn xīyān hé shǐyòng mínghuǒ", "Di sekitar SPBU dilarang keras merokok dan menyalakan api.", hskLevel = 6),
                        Word("w246_9", "严厉", "yánlì", "tegas / keras", "Kosakata HSK 6", "加油站附近严禁吸烟和使用明火。", "Jiāyóuzhàn fùjìn yánjìn xīyān hé shǐyòng mínghuǒ", "Di sekitar SPBU dilarang keras merokok dan menyalakan api.", hskLevel = 6)
                    ),
                    exercises = bab246Stage3Part1Exercises,
                    exercisesPart1 = bab246Stage3Part1Exercises,
                    exercisesPart2 = bab246Stage3Part2Exercises
                ),
                Lesson(
                    id = "u246_l4",
                    title = "Batas Akhir, Hingga & Tak Terhenti",
                    subtitle = "Kosakata 截止, 为止, 不止",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 截止, 为止, 不止.",
                    newWords = listOf(
                        Word("w246_10", "截止", "jiézhǐ", "batas akhir / ditutup", "Kosakata HSK 6", "这次比赛的报名时间周五截止。", "Zhècì bǐsài de bàomíng shíjiān zhōuwǔ jiézhǐ", "Waktu pendaftaran lomba kali ini ditutup hari Jumat.", hskLevel = 6),
                        Word("w246_11", "为止", "wéizhǐ", "sampai / hingga", "Kosakata HSK 6", "这次比赛的报名时间周五截止。", "Zhècì bǐsài de bàomíng shíjiān zhōuwǔ jiézhǐ", "Waktu pendaftaran lomba kali ini ditutup hari Jumat.", hskLevel = 6),
                        Word("w246_12", "不止", "bùzhǐ", "lebih dari / tak berhenti", "Kosakata HSK 6", "这次比赛的报名时间周五截止。", "Zhècì bǐsài de bàomíng shíjiān zhōuwǔ jiézhǐ", "Waktu pendaftaran lomba kali ini ditutup hari Jumat.", hskLevel = 6)
                    ),
                    exercises = bab246Stage4Part1Exercises,
                    exercisesPart1 = bab246Stage4Part1Exercises,
                    exercisesPart2 = bab246Stage4Part2Exercises
                ),
                Lesson(
                    id = "u246_l5",
                    title = "Tak Kuasa, Dingin Ekstrem & Kejahatan",
                    subtitle = "Kosakata 不禁, 严寒, 罪",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 不禁, 严寒, 罪.",
                    newWords = listOf(
                        Word("w246_13", "不禁", "bùjīn", "tak kuasa menahan", "Kosakata HSK 6", "看到感人的电影结局她不禁流下眼泪。", "Kàndào gǎnrénde diànyǐng jiéjú tā bùjīn liúxià yǎnlèi", "Melihat akhir film yang menyentuh, dia tak kuasa meneteskan air mata.", hskLevel = 6),
                        Word("w246_14", "严寒", "yánhán", "dingin menusuk", "Kosakata HSK 6", "看到感人的电影结局她不禁流下眼泪。", "Kàndào gǎnrénde diànyǐng jiéjú tā bùjīn liúxià yǎnlèi", "Melihat akhir film yang menyentuh, dia tak kuasa meneteskan air mata.", hskLevel = 6),
                        Word("w246_15", "罪", "zuì", "kejahatan / dosa", "Kosakata HSK 6", "看到感人的电影结局她不禁流下眼泪。", "Kàndào gǎnrénde diànyǐng jiéjú tā bùjīn liúxià yǎnlèi", "Melihat akhir film yang menyentuh, dia tak kuasa meneteskan air mata.", hskLevel = 6)
                    ),
                    exercises = bab246Stage5Part1Exercises,
                    exercisesPart1 = bab246Stage5Part1Exercises,
                    exercisesPart2 = bab246Stage5Part2Exercises
                ),
                Lesson(
                    id = "u246_l6",
                    title = "Pulpen, Cincin & Ilmu Sosial",
                    subtitle = "Kosakata 钢笔, 戒指, 文科",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 钢笔, 戒指, 文科.",
                    newWords = listOf(
                        Word("w246_16", "钢笔", "gāngbǐ", "pulpen tinta", "Kosakata HSK 6", "爷爷送给我一支非常精致的钢笔。", "Yéye sònggěi wǒ yìzhī fēicháng jīngzhìde gāngbǐ", "Kakek menghadiahkan saya sebatang pulpen yang sangat indah.", hskLevel = 6),
                        Word("w246_17", "戒指", "jièzhi", "cincin", "Kosakata HSK 6", "爷爷送给我一支非常精致的钢笔。", "Yéye sònggěi wǒ yìzhī fēicháng jīngzhìde gāngbǐ", "Kakek menghadiahkan saya sebatang pulpen yang sangat indah.", hskLevel = 6),
                        Word("w246_18", "文科", "wénkē", "jurusan ilmu sosial/sastra", "Kosakata HSK 6", "爷爷送给我一支非常精致的钢笔。", "Yéye sònggěi wǒ yìzhī fēicháng jīngzhìde gāngbǐ", "Kakek menghadiahkan saya sebatang pulpen yang sangat indah.", hskLevel = 6)
                    ),
                    exercises = bab246Stage6Part1Exercises,
                    exercisesPart1 = bab246Stage6Part1Exercises,
                    exercisesPart2 = bab246Stage6Part2Exercises
                ),
                Lesson(
                    id = "u246_l7",
                    title = "Menantu Perempuan & Bibi",
                    subtitle = "Kosakata 媳妇, 姨",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 媳妇, 姨.",
                    newWords = listOf(
                        Word("w246_19", "媳妇", "xífu", "menantu perempuan / istri", "Kosakata HSK 6", "婆婆逢人就夸自己的媳妇勤快。", "Pópo féngrén jiù kuā zìjǐ de xífu qínkuài", "Ibu mertua selalu memuji menantu perempuannya yang rajin.", hskLevel = 6),
                        Word("w246_20", "姨", "yí", "bibi / tante", "Kosakata HSK 6", "婆婆逢人就夸自己的媳妇勤快。", "Pópo féngrén jiù kuā zìjǐ de xífu qínkuài", "Ibu mertua selalu memuji menantu perempuannya yang rajin.", hskLevel = 6)
                    ),
                    exercises = bab246Stage7Part1Exercises,
                    exercisesPart1 = bab246Stage7Part1Exercises,
                    exercisesPart2 = bab246Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_247",
            unitNumber = 247,
            title = "Peradilan, Kasus Hukum, Bukti & Pembelaan",
            subtitle = "Kasus, Arsip & Pencarian Data, Adil, Keadilan & Sisi Positif, Meluruskan, Pengaduan & Keputusan, Awalnya, Titik Awal & Asal Usul",
            bannerTitle = "Peradilan, Kasus Hukum, Bukti & Pembelaan",
            emoji = "",
            level = "Level 247 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u247_n1", "Kasus, Arsip & Pencarian Data", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u247_l1"),
                PathNode("u247_n2", "Adil, Keadilan & Sisi Positif", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u247_l2"),
                PathNode("u247_n3", "Meluruskan, Pengaduan & Keputusan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u247_l3"),
                PathNode("u247_n4", "Awalnya, Titik Awal & Asal Usul", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u247_l4"),
                PathNode("u247_n5", "Menghargai, Meremehkan & Bangkit", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u247_l5"),
                PathNode("u247_n6", "CEO, Motif & Perak", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u247_l6"),
                PathNode("u247_n7", "Parit & Kematian", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u247_l7"),
                PathNode("u247_n8", "Kuis Cerita Bab 247", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u247_l1"),
                PathNode("u247_n9", "Review & Checkpoint Bab 247", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u247_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u247_l1",
                    title = "Kasus, Arsip & Pencarian Data",
                    subtitle = "Kosakata 案例, 档案, 查询",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 案例, 档案, 查询.",
                    newWords = listOf(
                        Word("w247_1", "案例", "ànlì", "kasus / studi kasus", "Kosakata HSK 6", "老师在课上分析了一个经典案例。", "Lǎoshī zài kèshàng fēnxī le yígè jīngdiǎn ànlì", "Guru menganalisis sebuah studi kasus klasik di kelas.", hskLevel = 6),
                        Word("w247_2", "档案", "dàng'àn", "arsip / berkas", "Kosakata HSK 6", "老师在课上分析了一个经典案例。", "Lǎoshī zài kèshàng fēnxī le yígè jīngdiǎn ànlì", "Guru menganalisis sebuah studi kasus klasik di kelas.", hskLevel = 6),
                        Word("w247_3", "查询", "cháxún", "mengecek / menelusuri", "Kosakata HSK 6", "老师在课上分析了一个经典案例。", "Lǎoshī zài kèshàng fēnxī le yígè jīngdiǎn ànlì", "Guru menganalisis sebuah studi kasus klasik di kelas.", hskLevel = 6)
                    ),
                    exercises = bab247Stage1Part1Exercises,
                    exercisesPart1 = bab247Stage1Part1Exercises,
                    exercisesPart2 = bab247Stage1Part2Exercises
                ),
                Lesson(
                    id = "u247_l2",
                    title = "Adil, Keadilan & Sisi Positif",
                    subtitle = "Kosakata 公正, 正义, 正面",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 公正, 正义, 正面.",
                    newWords = listOf(
                        Word("w247_4", "公正", "gōngzhèng", "adil / objektif", "Kosakata HSK 6", "裁判的判罚非常公正赢得大家认可。", "Cáipàn de pànfá fēicháng gōngzhèng yíngdé dàjiā rènkě", "Keputusan wasit sangat adil dan diakui semua orang.", hskLevel = 6),
                        Word("w247_5", "正义", "zhèngyì", "keadilan", "Kosakata HSK 6", "裁判的判罚非常公正赢得大家认可。", "Cáipàn de pànfá fēicháng gōngzhèng yíngdé dàjiā rènkě", "Keputusan wasit sangat adil dan diakui semua orang.", hskLevel = 6),
                        Word("w247_6", "正面", "zhèngmiàn", "bagian depan / positif", "Kosakata HSK 6", "裁判的判罚非常公正赢得大家认可。", "Cáipàn de pànfá fēicháng gōngzhèng yíngdé dàjiā rènkě", "Keputusan wasit sangat adil dan diakui semua orang.", hskLevel = 6)
                    ),
                    exercises = bab247Stage2Part1Exercises,
                    exercisesPart1 = bab247Stage2Part1Exercises,
                    exercisesPart2 = bab247Stage2Part2Exercises
                ),
                Lesson(
                    id = "u247_l3",
                    title = "Meluruskan, Pengaduan & Keputusan",
                    subtitle = "Kosakata 纠正, 投诉, 决策",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 纠正, 投诉, 决策.",
                    newWords = listOf(
                        Word("w247_7", "纠正", "jiūzhèng", "memperbaiki / meluruskan", "Kosakata HSK 6", "老师耐心地帮我纠正了发音错误。", "Lǎoshī nàixīnde bāng wǒ jiūzhèng le fāyīn cuòwù", "Guru dengan sabar membantu saya memperbaiki kesalahan pelafalan.", hskLevel = 6),
                        Word("w247_8", "投诉", "tóusù", "mengajukan keluhan", "Kosakata HSK 6", "老师耐心地帮我纠正了发音错误。", "Lǎoshī nàixīnde bāng wǒ jiūzhèng le fāyīn cuòwù", "Guru dengan sabar membantu saya memperbaiki kesalahan pelafalan.", hskLevel = 6),
                        Word("w247_9", "决策", "juécè", "pengambilan keputusan", "Kosakata HSK 6", "老师耐心地帮我纠正了发音错误。", "Lǎoshī nàixīnde bāng wǒ jiūzhèng le fāyīn cuòwù", "Guru dengan sabar membantu saya memperbaiki kesalahan pelafalan.", hskLevel = 6)
                    ),
                    exercises = bab247Stage3Part1Exercises,
                    exercisesPart1 = bab247Stage3Part1Exercises,
                    exercisesPart2 = bab247Stage3Part2Exercises
                ),
                Lesson(
                    id = "u247_l4",
                    title = "Awalnya, Titik Awal & Asal Usul",
                    subtitle = "Kosakata 起初, 起点, 起源",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 起初, 起点, 起源.",
                    newWords = listOf(
                        Word("w247_10", "起初", "qǐchū", "pada awalnya", "Kosakata HSK 6", "起初我觉得中文很难现在越来越喜欢。", "Qǐchū wǒ juéde Zhōngwén hěnnán xiànzài yuèláiyuè xǐhuan", "Awalnya saya merasa Mandarin sulit, sekarang makin suka.", hskLevel = 6),
                        Word("w247_11", "起点", "qǐdiǎn", "titik awal / garis start", "Kosakata HSK 6", "起初我觉得中文很难现在越来越喜欢。", "Qǐchū wǒ juéde Zhōngwén hěnnán xiànzài yuèláiyuè xǐhuan", "Awalnya saya merasa Mandarin sulit, sekarang makin suka.", hskLevel = 6),
                        Word("w247_12", "起源", "qǐyuán", "berasal dari / asal usul", "Kosakata HSK 6", "起初我觉得中文很难现在越来越喜欢。", "Qǐchū wǒ juéde Zhōngwén hěnnán xiànzài yuèláiyuè xǐhuan", "Awalnya saya merasa Mandarin sulit, sekarang makin suka.", hskLevel = 6)
                    ),
                    exercises = bab247Stage4Part1Exercises,
                    exercisesPart1 = bab247Stage4Part1Exercises,
                    exercisesPart2 = bab247Stage4Part2Exercises
                ),
                Lesson(
                    id = "u247_l5",
                    title = "Menghargai, Meremehkan & Bangkit",
                    subtitle = "Kosakata 看得起, 看不起, 兴起",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 看得起, 看不起, 兴起.",
                    newWords = listOf(
                        Word("w247_13", "看得起", "kàndeqǐ", "menghargai / menghormati", "Kosakata HSK 6", "任何职业都值得尊重别看不起别人。", "Rènhé zhíyè dōu zhídé zūnzhòng bié kànbuqǐ biérén", "Profesi apa pun layak dihormati, jangan meremehkan orang lain.", hskLevel = 6),
                        Word("w247_14", "看不起", "kànbuqǐ", "meremehkan", "Kosakata HSK 6", "任何职业都值得尊重别看不起别人。", "Rènhé zhíyè dōu zhídé zūnzhòng bié kànbuqǐ biérén", "Profesi apa pun layak dihormati, jangan meremehkan orang lain.", hskLevel = 6),
                        Word("w247_15", "兴起", "xīngqǐ", "mulai populer / bangkit", "Kosakata HSK 6", "任何职业都值得尊重别看不起别人。", "Rènhé zhíyè dōu zhídé zūnzhòng bié kànbuqǐ biérén", "Profesi apa pun layak dihormati, jangan meremehkan orang lain.", hskLevel = 6)
                    ),
                    exercises = bab247Stage5Part1Exercises,
                    exercisesPart1 = bab247Stage5Part1Exercises,
                    exercisesPart2 = bab247Stage5Part2Exercises
                ),
                Lesson(
                    id = "u247_l6",
                    title = "CEO, Motif & Perak",
                    subtitle = "Kosakata 总裁, 图案, 银",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 总裁, 图案, 银.",
                    newWords = listOf(
                        Word("w247_16", "总裁", "zǒngcái", "presiden direktur / CEO", "Kosakata HSK 6", "公司总裁在年会上发表了热情演讲。", "Gōngsī zǒngcáizài niánhuì shàng fābiǎo le rèqíng yǎnjiǎng", "Presiden direktur perusahaan menyampaikan pidato hangat di acara tahunan.", hskLevel = 6),
                        Word("w247_17", "图案", "tú'àn", "motif / pola gambar", "Kosakata HSK 6", "公司总裁在年会上发表了热情演讲。", "Gōngsī zǒngcáizài niánhuì shàng fābiǎo le rèqíng yǎnjiǎng", "Presiden direktur perusahaan menyampaikan pidato hangat di acara tahunan.", hskLevel = 6),
                        Word("w247_18", "银", "yín", "perak", "Kosakata HSK 6", "公司总裁在年会上发表了热情演讲。", "Gōngsī zǒngcáizài niánhuì shàng fābiǎo le rèqíng yǎnjiǎng", "Presiden direktur perusahaan menyampaikan pidato hangat di acara tahunan.", hskLevel = 6)
                    ),
                    exercises = bab247Stage6Part1Exercises,
                    exercisesPart1 = bab247Stage6Part1Exercises,
                    exercisesPart2 = bab247Stage6Part2Exercises
                ),
                Lesson(
                    id = "u247_l7",
                    title = "Parit & Kematian",
                    subtitle = "Kosakata 沟, 死亡",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 沟, 死亡.",
                    newWords = listOf(
                        Word("w247_19", "沟", "gōu", "parit / selokan", "Kosakata HSK 6", "路边有一条排水沟走路小心别踩空。", "Lùbiānyǒu yìtiáo páishuǐ gōu zǒulù xiǎoxīn bié cǎikōng", "Di pinggir jalan ada selokan air, hati-hati berjalan jangan terperosok.", hskLevel = 6),
                        Word("w247_20", "死亡", "sǐwáng", "kematian", "Kosakata HSK 6", "路边有一条排水沟走路小心别踩空。", "Lùbiānyǒu yìtiáo páishuǐ gōu zǒulù xiǎoxīn bié cǎikōng", "Di pinggir jalan ada selokan air, hati-hati berjalan jangan terperosok.", hskLevel = 6)
                    ),
                    exercises = bab247Stage7Part1Exercises,
                    exercisesPart1 = bab247Stage7Part1Exercises,
                    exercisesPart2 = bab247Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_248",
            unitNumber = 248,
            title = "Pemerintahan, Birokrasi, Kebijakan & Reformasi",
            subtitle = "Kebijakan, Resmi & Mekanisme, Pejabat, Pemerintahan & PBB, Merancang, Merenovasi & Memperkirakan, Tanah Air, Lagu Kebangsaan & Negara Bagian",
            bannerTitle = "Pemerintahan, Birokrasi, Kebijakan & Reformasi",
            emoji = "",
            level = "Level 248 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u248_n1", "Kebijakan, Resmi & Mekanisme", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u248_l1"),
                PathNode("u248_n2", "Pejabat, Pemerintahan & PBB", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u248_l2"),
                PathNode("u248_n3", "Merancang, Merenovasi & Memperkirakan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u248_l3"),
                PathNode("u248_n4", "Tanah Air, Lagu Kebangsaan & Negara Bagian", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u248_l4"),
                PathNode("u248_n5", "Arah, Meter Persegi & Tempat Jauh", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u248_l5"),
                PathNode("u248_n6", "Zat Padat, Zat Cair & Kaleng", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u248_l6"),
                PathNode("u248_n7", "Bayi & Satuan Kapal", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u248_l7"),
                PathNode("u248_n8", "Kuis Cerita Bab 248", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u248_l1"),
                PathNode("u248_n9", "Review & Checkpoint Bab 248", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u248_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u248_l1",
                    title = "Kebijakan, Resmi & Mekanisme",
                    subtitle = "Kosakata 政策, 官方, 机制",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 政策, 官方, 机制.",
                    newWords = listOf(
                        Word("w248_1", "政策", "zhèngcè", "kebijakan", "Kosakata HSK 6", "新出台的环保政策受到市民欢迎。", "Xīn chūtái de huánbǎo zhèngcè shòudào shìmín huānyíng", "Kebijakan lingkungan yang baru terbit disambut baik warga.", hskLevel = 6),
                        Word("w248_2", "官方", "guānfāng", "resmi (pemerintah/lembaga)", "Kosakata HSK 6", "新出台的环保政策受到市民欢迎。", "Xīn chūtái de huánbǎo zhèngcè shòudào shìmín huānyíng", "Kebijakan lingkungan yang baru terbit disambut baik warga.", hskLevel = 6),
                        Word("w248_3", "机制", "jīzhì", "mekanisme / sistem", "Kosakata HSK 6", "新出台的环保政策受到市民欢迎。", "Xīn chūtái de huánbǎo zhèngcè shòudào shìmín huānyíng", "Kebijakan lingkungan yang baru terbit disambut baik warga.", hskLevel = 6)
                    ),
                    exercises = bab248Stage1Part1Exercises,
                    exercisesPart1 = bab248Stage1Part1Exercises,
                    exercisesPart2 = bab248Stage1Part2Exercises
                ),
                Lesson(
                    id = "u248_l2",
                    title = "Pejabat, Pemerintahan & PBB",
                    subtitle = "Kosakata 官, 官员, 联合国",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 官, 官员, 联合国.",
                    newWords = listOf(
                        Word("w248_4", "官", "guān", "pejabat", "Kosakata HSK 6", "各地官员来到这里交流城市建设经验。", "Gèdì guānyuán láidào zhèlǐ jiāoliú chéngshì jiànshè jīngyàn", "Pejabat dari berbagai daerah datang berbagi pengalaman pembangunan kota.", hskLevel = 6),
                        Word("w248_5", "官员", "guānyuán", "pejabat pemerintah", "Kosakata HSK 6", "各地官员来到这里交流城市建设经验。", "Gèdì guānyuán láidào zhèlǐ jiāoliú chéngshì jiànshè jīngyàn", "Pejabat dari berbagai daerah datang berbagi pengalaman pembangunan kota.", hskLevel = 6),
                        Word("w248_6", "联合国", "Liánhéguó", "Perserikatan Bangsa-Bangsa", "Kosakata HSK 6", "各地官员来到这里交流城市建设经验。", "Gèdì guānyuán láidào zhèlǐ jiāoliú chéngshì jiànshè jīngyàn", "Pejabat dari berbagai daerah datang berbagi pengalaman pembangunan kota.", hskLevel = 6)
                    ),
                    exercises = bab248Stage2Part1Exercises,
                    exercisesPart1 = bab248Stage2Part1Exercises,
                    exercisesPart2 = bab248Stage2Part2Exercises
                ),
                Lesson(
                    id = "u248_l3",
                    title = "Merancang, Merenovasi & Memperkirakan",
                    subtitle = "Kosakata 策划, 改造, 推测",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 策划, 改造, 推测.",
                    newWords = listOf(
                        Word("w248_7", "策划", "cèhuà", "merencanakan acara", "Kosakata HSK 6", "我们正在为公司周年庆策划精彩节目。", "Wǒmen zhèngzài wèi gōngsī zhōuniánqìng cèhuà jīngcǎi jiémù", "Kami sedang merencanakan acara seru untuk ulang tahun perusahaan.", hskLevel = 6),
                        Word("w248_8", "改造", "gǎizào", "merenovasi / mengubah", "Kosakata HSK 6", "我们正在为公司周年庆策划精彩节目。", "Wǒmen zhèngzài wèi gōngsī zhōuniánqìng cèhuà jīngcǎi jiémù", "Kami sedang merencanakan acara seru untuk ulang tahun perusahaan.", hskLevel = 6),
                        Word("w248_9", "推测", "tuīcè", "memperkirakan / menduga", "Kosakata HSK 6", "我们正在为公司周年庆策划精彩节目。", "Wǒmen zhèngzài wèi gōngsī zhōuniánqìng cèhuà jīngcǎi jiémù", "Kami sedang merencanakan acara seru untuk ulang tahun perusahaan.", hskLevel = 6)
                    ),
                    exercises = bab248Stage3Part1Exercises,
                    exercisesPart1 = bab248Stage3Part1Exercises,
                    exercisesPart2 = bab248Stage3Part2Exercises
                ),
                Lesson(
                    id = "u248_l4",
                    title = "Tanah Air, Lagu Kebangsaan & Negara Bagian",
                    subtitle = "Kosakata 祖国, 国歌, 州",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 祖国, 国歌, 州.",
                    newWords = listOf(
                        Word("w248_10", "祖国", "zǔguó", "tanah air", "Kosakata HSK 6", "升旗仪式上大家齐声高唱国歌。", "Shēngqí yíshì shàng dàjiā qíshēng gāochàng guógē", "Pada upacara bendera, semua orang serentak menyanyikan lagu kebangsaan.", hskLevel = 6),
                        Word("w248_11", "国歌", "guógē", "lagu kebangsaan", "Kosakata HSK 6", "升旗仪式上大家齐声高唱国歌。", "Shēngqí yíshì shàng dàjiā qíshēng gāochàng guógē", "Pada upacara bendera, semua orang serentak menyanyikan lagu kebangsaan.", hskLevel = 6),
                        Word("w248_12", "州", "zhōu", "negara bagian / prefektur", "Kosakata HSK 6", "升旗仪式上大家齐声高唱国歌。", "Shēngqí yíshì shàng dàjiā qíshēng gāochàng guógē", "Pada upacara bendera, semua orang serentak menyanyikan lagu kebangsaan.", hskLevel = 6)
                    ),
                    exercises = bab248Stage4Part1Exercises,
                    exercisesPart1 = bab248Stage4Part1Exercises,
                    exercisesPart2 = bab248Stage4Part2Exercises
                ),
                Lesson(
                    id = "u248_l5",
                    title = "Arah, Meter Persegi & Tempat Jauh",
                    subtitle = "Kosakata 方位, 平方米, 远方",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 方位, 平方米, 远方.",
                    newWords = listOf(
                        Word("w248_13", "方位", "fāngwèi", "arah / posisi", "Kosakata HSK 6", "这套新公寓的面积大约九十平方米。", "Zhètào xīn gōngyù de miànjī dàyuē jiǔshí píngfāngmǐ", "Luas apartemen baru ini sekitar sembilan puluh meter persegi.", hskLevel = 6),
                        Word("w248_14", "平方米", "píngfāngmǐ", "meter persegi", "Kosakata HSK 6", "这套新公寓的面积大约九十平方米。", "Zhètào xīn gōngyù de miànjī dàyuē jiǔshí píngfāngmǐ", "Luas apartemen baru ini sekitar sembilan puluh meter persegi.", hskLevel = 6),
                        Word("w248_15", "远方", "yuǎnfāng", "tempat yang jauh", "Kosakata HSK 6", "这套新公寓的面积大约九十平方米。", "Zhètào xīn gōngyù de miànjī dàyuē jiǔshí píngfāngmǐ", "Luas apartemen baru ini sekitar sembilan puluh meter persegi.", hskLevel = 6)
                    ),
                    exercises = bab248Stage5Part1Exercises,
                    exercisesPart1 = bab248Stage5Part1Exercises,
                    exercisesPart2 = bab248Stage5Part2Exercises
                ),
                Lesson(
                    id = "u248_l6",
                    title = "Zat Padat, Zat Cair & Kaleng",
                    subtitle = "Kosakata 固体, 液体, 罐",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 固体, 液体, 罐.",
                    newWords = listOf(
                        Word("w248_16", "固体", "gùtǐ", "zat padat", "Kosakata HSK 6", "水在零度以下会结冰变成固体。", "Shuǐ zài língdù yǐxià huì jiébīng biànchéng gùtǐ", "Air di bawah nol derajat akan membeku menjadi zat padat.", hskLevel = 6),
                        Word("w248_17", "液体", "yètǐ", "zat cair", "Kosakata HSK 6", "水在零度以下会结冰变成固体。", "Shuǐ zài língdù yǐxià huì jiébīng biànchéng gùtǐ", "Air di bawah nol derajat akan membeku menjadi zat padat.", hskLevel = 6),
                        Word("w248_18", "罐", "guàn", "kaleng / stoples", "Kosakata HSK 6", "水在零度以下会结冰变成固体。", "Shuǐ zài língdù yǐxià huì jiébīng biànchéng gùtǐ", "Air di bawah nol derajat akan membeku menjadi zat padat.", hskLevel = 6)
                    ),
                    exercises = bab248Stage6Part1Exercises,
                    exercisesPart1 = bab248Stage6Part1Exercises,
                    exercisesPart2 = bab248Stage6Part2Exercises
                ),
                Lesson(
                    id = "u248_l7",
                    title = "Bayi & Satuan Kapal",
                    subtitle = "Kosakata 婴儿, 艘",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 婴儿, 艘.",
                    newWords = listOf(
                        Word("w248_19", "婴儿", "yīng'ér", "bayi", "Kosakata HSK 6", "摇篮里的小婴儿睡得真香甜。", "Yáolán lǐ de xiǎo yīng'ér shuìde zhēn xiāngtián", "Bayi kecil di dalam buaian tidur dengan sangat nyenyak.", hskLevel = 6),
                        Word("w248_20", "艘", "sōu", "buah (satuan kapal)", "Kosakata HSK 6", "摇篮里的小婴儿睡得真香甜。", "Yáolán lǐ de xiǎo yīng'ér shuìde zhēn xiāngtián", "Bayi kecil di dalam buaian tidur dengan sangat nyenyak.", hskLevel = 6)
                    ),
                    exercises = bab248Stage7Part1Exercises,
                    exercisesPart1 = bab248Stage7Part1Exercises,
                    exercisesPart2 = bab248Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_249",
            unitNumber = 249,
            title = "Diplomasi, Hubungan Internasional & Kerja Sama Global",
            subtitle = "Diplomasi, Dalam & Luar Negeri, Pergaulan, Produk Lokal, Seprofesi & Luar Dalam, Menarik Kembali, Melemah & Tertutup, Menyalin, Naik Kendaraan & Melangkah",
            bannerTitle = "Diplomasi, Hubungan Internasional & Kerja Sama Global",
            emoji = "",
            level = "Level 249 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u249_n1", "Diplomasi, Dalam & Luar Negeri, Pergaulan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u249_l1"),
                PathNode("u249_n2", "Produk Lokal, Seprofesi & Luar Dalam", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u249_l2"),
                PathNode("u249_n3", "Menarik Kembali, Melemah & Tertutup", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u249_l3"),
                PathNode("u249_n4", "Menyalin, Naik Kendaraan & Melangkah", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u249_l4"),
                PathNode("u249_n5", "Menerobos, Merebut & Memperhatikan", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u249_l5"),
                PathNode("u249_n6", "Mengancingkan, Memutar & Menuntun", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u249_l6"),
                PathNode("u249_n7", "Menggantung & Memasukkan", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u249_l7"),
                PathNode("u249_n8", "Kuis Cerita Bab 249", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u249_l1"),
                PathNode("u249_n9", "Review & Checkpoint Bab 249", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u249_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u249_l1",
                    title = "Diplomasi, Dalam & Luar Negeri, Pergaulan",
                    subtitle = "Kosakata 外交, 海内外, 交际",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 外交, 海内外, 交际.",
                    newWords = listOf(
                        Word("w249_1", "外交", "wàijiāo", "diplomasi", "Kosakata HSK 6", "学好外语有助于开展文化外交交流。", "Xuéhǎo wàiyǔ yǒuzhùyú kāizhǎn wénhuà wàijiāo jiāoliú", "Menguasai bahasa asing membantu pertukaran diplomasi budaya.", hskLevel = 6),
                        Word("w249_2", "海内外", "hǎinèiwài", "dalam dan luar negeri", "Kosakata HSK 6", "学好外语有助于开展文化外交交流。", "Xuéhǎo wàiyǔ yǒuzhùyú kāizhǎn wénhuà wàijiāo jiāoliú", "Menguasai bahasa asing membantu pertukaran diplomasi budaya.", hskLevel = 6),
                        Word("w249_3", "交际", "jiāojì", "interaksi sosial", "Kosakata HSK 6", "学好外语有助于开展文化外交交流。", "Xuéhǎo wàiyǔ yǒuzhùyú kāizhǎn wénhuà wàijiāo jiāoliú", "Menguasai bahasa asing membantu pertukaran diplomasi budaya.", hskLevel = 6)
                    ),
                    exercises = bab249Stage1Part1Exercises,
                    exercisesPart1 = bab249Stage1Part1Exercises,
                    exercisesPart2 = bab249Stage1Part2Exercises
                ),
                Lesson(
                    id = "u249_l2",
                    title = "Produk Lokal, Seprofesi & Luar Dalam",
                    subtitle = "Kosakata 国产, 同行, 内外",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 国产, 同行, 内外.",
                    newWords = listOf(
                        Word("w249_4", "国产", "guóchǎn", "buatan dalam negeri", "Kosakata HSK 6", "现在很多国产电子产品质量非常好。", "Xiànzài hěnduō guóchǎn diànzǐ chǎnpǐn zhìliàng fēicháng hǎo", "Sekarang banyak produk elektronik dalam negeri kualitasnya sangat bagus.", hskLevel = 6),
                        Word("w249_5", "同行", "tóngháng", "rekan seprofesi", "Kosakata HSK 6", "现在很多国产电子产品质量非常好。", "Xiànzài hěnduō guóchǎn diànzǐ chǎnpǐn zhìliàng fēicháng hǎo", "Sekarang banyak produk elektronik dalam negeri kualitasnya sangat bagus.", hskLevel = 6),
                        Word("w249_6", "内外", "nèiwài", "bagian dalam dan luar", "Kosakata HSK 6", "现在很多国产电子产品质量非常好。", "Xiànzài hěnduō guóchǎn diànzǐ chǎnpǐn zhìliàng fēicháng hǎo", "Sekarang banyak produk elektronik dalam negeri kualitasnya sangat bagus.", hskLevel = 6)
                    ),
                    exercises = bab249Stage2Part1Exercises,
                    exercisesPart1 = bab249Stage2Part1Exercises,
                    exercisesPart2 = bab249Stage2Part2Exercises
                ),
                Lesson(
                    id = "u249_l3",
                    title = "Menarik Kembali, Melemah & Tertutup",
                    subtitle = "Kosakata 撤回, 减弱, 封闭",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 撤回, 减弱, 封闭.",
                    newWords = listOf(
                        Word("w249_7", "撤回", "chèhuí", "menarik kembali pesan", "Kosakata HSK 6", "发错消息后两分钟内可以撤回。", "Fācuò xiāoxi hòu liǎngfēnzhōng nèi kěyǐ chèhuí", "Setelah salah kirim pesan, dalam dua menit masih bisa ditarik kembali.", hskLevel = 6),
                        Word("w249_8", "减弱", "jiǎnruò", "melemah / berkurang", "Kosakata HSK 6", "发错消息后两分钟内可以撤回。", "Fācuò xiāoxi hòu liǎngfēnzhōng nèi kěyǐ chèhuí", "Setelah salah kirim pesan, dalam dua menit masih bisa ditarik kembali.", hskLevel = 6),
                        Word("w249_9", "封闭", "fēngbì", "ditutup / tertutup", "Kosakata HSK 6", "发错消息后两分钟内可以撤回。", "Fācuò xiāoxi hòu liǎngfēnzhōng nèi kěyǐ chèhuí", "Setelah salah kirim pesan, dalam dua menit masih bisa ditarik kembali.", hskLevel = 6)
                    ),
                    exercises = bab249Stage3Part1Exercises,
                    exercisesPart1 = bab249Stage3Part1Exercises,
                    exercisesPart2 = bab249Stage3Part2Exercises
                ),
                Lesson(
                    id = "u249_l4",
                    title = "Menyalin, Naik Kendaraan & Melangkah",
                    subtitle = "Kosakata 抄, 乘, 迈",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 抄, 乘, 迈.",
                    newWords = listOf(
                        Word("w249_10", "抄", "chāo", "menyalin catatan", "Kosakata HSK 6", "我把老师写的重点句子抄在笔记本上。", "Wǒbǎ lǎoshī xiěde zhòngdiǎn jùzi chāozài bǐjìběn shàng", "Saya menyalin kalimat penting dari guru ke buku catatan.", hskLevel = 6),
                        Word("w249_11", "乘", "chéng", "naik kendaraan", "Kosakata HSK 6", "我把老师写的重点句子抄在笔记本上。", "Wǒbǎ lǎoshī xiěde zhòngdiǎn jùzi chāozài bǐjìběn shàng", "Saya menyalin kalimat penting dari guru ke buku catatan.", hskLevel = 6),
                        Word("w249_12", "迈", "mài", "melangkah", "Kosakata HSK 6", "我把老师写的重点句子抄在笔记本上。", "Wǒbǎ lǎoshī xiěde zhòngdiǎn jùzi chāozài bǐjìběn shàng", "Saya menyalin kalimat penting dari guru ke buku catatan.", hskLevel = 6)
                    ),
                    exercises = bab249Stage4Part1Exercises,
                    exercisesPart1 = bab249Stage4Part1Exercises,
                    exercisesPart2 = bab249Stage4Part2Exercises
                ),
                Lesson(
                    id = "u249_l5",
                    title = "Menerobos, Merebut & Memperhatikan",
                    subtitle = "Kosakata 闯, 夺, 顾",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 闯, 夺, 顾.",
                    newWords = listOf(
                        Word("w249_13", "闯", "chuǎng", "menerobos / merantau", "Kosakata HSK 6", "无论多着急过马路都不能闯红灯。", "Wúlùn duō zháojí guòmǎlù dōu bùnéng chuǎng hóngdēng", "Seberapa pun terburu-buru, menyeberang jalan tidak boleh menerobos lampu merah.", hskLevel = 6),
                        Word("w249_14", "夺", "duó", "merebut / meraih", "Kosakata HSK 6", "无论多着急过马路都不能闯红灯。", "Wúlùn duō zháojí guòmǎlù dōu bùnéng chuǎng hóngdēng", "Seberapa pun terburu-buru, menyeberang jalan tidak boleh menerobos lampu merah.", hskLevel = 6),
                        Word("w249_15", "顾", "gù", "mengurus / memperhatikan", "Kosakata HSK 6", "无论多着急过马路都不能闯红灯。", "Wúlùn duō zháojí guòmǎlù dōu bùnéng chuǎng hóngdēng", "Seberapa pun terburu-buru, menyeberang jalan tidak boleh menerobos lampu merah.", hskLevel = 6)
                    ),
                    exercises = bab249Stage5Part1Exercises,
                    exercisesPart1 = bab249Stage5Part1Exercises,
                    exercisesPart2 = bab249Stage5Part2Exercises
                ),
                Lesson(
                    id = "u249_l6",
                    title = "Mengancingkan, Memutar & Menuntun",
                    subtitle = "Kosakata 扣, 扭, 牵",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 扣, 扭, 牵.",
                    newWords = listOf(
                        Word("w249_16", "扣", "kòu", "mengancingkan / memotong", "Kosakata HSK 6", "外面起风了快把外套扣子扣好。", "Wàimiàn qǐfēng lekuài bǎ wàitào kòuzi kòu hǎo", "Di luar berangin, cepat kancingkan jaketmu dengan baik.", hskLevel = 6),
                        Word("w249_17", "扭", "niǔ", "memutar / terkilir", "Kosakata HSK 6", "外面起风了快把外套扣子扣好。", "Wàimiàn qǐfēng lekuài bǎ wàitào kòuzi kòu hǎo", "Di luar berangin, cepat kancingkan jaketmu dengan baik.", hskLevel = 6),
                        Word("w249_18", "牵", "qiān", "menggandeng / menuntun", "Kosakata HSK 6", "外面起风了快把外套扣子扣好。", "Wàimiàn qǐfēng lekuài bǎ wàitào kòuzi kòu hǎo", "Di luar berangin, cepat kancingkan jaketmu dengan baik.", hskLevel = 6)
                    ),
                    exercises = bab249Stage6Part1Exercises,
                    exercisesPart1 = bab249Stage6Part1Exercises,
                    exercisesPart2 = bab249Stage6Part2Exercises
                ),
                Lesson(
                    id = "u249_l7",
                    title = "Menggantung & Memasukkan",
                    subtitle = "Kosakata 吊, 塞",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 吊, 塞.",
                    newWords = listOf(
                        Word("w249_19", "吊", "diào", "menggantung", "Kosakata HSK 6", "客厅天花板上吊着一盏漂亮的水晶灯。", "Kètīng tiānhuābǎn shàng diào zhe yìzhǎn piàoliangde shuǐjīngdēng", "Di langit-langit ruang tamu tergantung sebuah lampu kristal yang indah.", hskLevel = 6),
                        Word("w249_20", "塞", "sāi", "memasukkan / menyumpal", "Kosakata HSK 6", "客厅天花板上吊着一盏漂亮的水晶灯。", "Kètīng tiānhuābǎn shàng diào zhe yìzhǎn piàoliangde shuǐjīngdēng", "Di langit-langit ruang tamu tergantung sebuah lampu kristal yang indah.", hskLevel = 6)
                    ),
                    exercises = bab249Stage7Part1Exercises,
                    exercisesPart1 = bab249Stage7Part1Exercises,
                    exercisesPart2 = bab249Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_250",
            unitNumber = 250,
            title = "Pertahanan, Keamanan Nasional, Konflik & Perdamaian",
            subtitle = "Perdamaian, Harmonis & Ramah Lembut, Bendera, Harta Nasional & Kondisi Negara, Pahlawan, Juara Dua & Sederhana, Pasukan, Tentara & Jenderal",
            bannerTitle = "Pertahanan, Keamanan Nasional, Konflik & Perdamaian",
            emoji = "",
            level = "Level 250 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u250_n1", "Perdamaian, Harmonis & Ramah Lembut", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u250_l1"),
                PathNode("u250_n2", "Bendera, Harta Nasional & Kondisi Negara", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u250_l2"),
                PathNode("u250_n3", "Pahlawan, Juara Dua & Sederhana", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u250_l3"),
                PathNode("u250_n4", "Pasukan, Tentara & Jenderal", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u250_l4"),
                PathNode("u250_n5", "Mengalahkan, Berjuang & Perang", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u250_l5"),
                PathNode("u250_n6", "Berdebat, Kontroversi & Mengabaikan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u250_l6"),
                PathNode("u250_n7", "Luas Membentang & Senjata", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u250_l7"),
                PathNode("u250_n8", "Kuis Cerita Bab 250", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u250_l1"),
                PathNode("u250_n9", "Review & Checkpoint Bab 250", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u250_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u250_l1",
                    title = "Perdamaian, Harmonis & Ramah Lembut",
                    subtitle = "Kosakata 和平, 和谐, 温和",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 和平, 和谐, 温和.",
                    newWords = listOf(
                        Word("w250_1", "和平", "hépíng", "perdamaian", "Kosakata HSK 6", "我们珍惜来之不易的和平幸福生活。", "Wǒmen zhēnxī láizhībúyì de hépíng xìngfú shēnghuó", "Kita menghargai kehidupan damai dan bahagia yang tidak mudah didapat.", hskLevel = 6),
                        Word("w250_2", "和谐", "héxié", "harmonis", "Kosakata HSK 6", "我们珍惜来之不易的和平幸福生活。", "Wǒmen zhēnxī láizhībúyì de hépíng xìngfú shēnghuó", "Kita menghargai kehidupan damai dan bahagia yang tidak mudah didapat.", hskLevel = 6),
                        Word("w250_3", "温和", "wēnhé", "lembut / sejuk", "Kosakata HSK 6", "我们珍惜来之不易的和平幸福生活。", "Wǒmen zhēnxī láizhībúyì de hépíng xìngfú shēnghuó", "Kita menghargai kehidupan damai dan bahagia yang tidak mudah didapat.", hskLevel = 6)
                    ),
                    exercises = bab250Stage1Part1Exercises,
                    exercisesPart1 = bab250Stage1Part1Exercises,
                    exercisesPart2 = bab250Stage1Part2Exercises
                ),
                Lesson(
                    id = "u250_l2",
                    title = "Bendera, Harta Nasional & Kondisi Negara",
                    subtitle = "Kosakata 国旗, 国宝, 国情",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 国旗, 国宝, 国情.",
                    newWords = listOf(
                        Word("w250_4", "国旗", "guóqí", "bendera nasional", "Kosakata HSK 6", "每周一早上学校操场都会升起国旗。", "Měizhōuyī zǎoshang xuéxiào cāochǎng dōuhuì shēngqǐ guóqí", "Setiap Senin pagi di lapangan sekolah selalu mengibarkan bendera nasional.", hskLevel = 6),
                        Word("w250_5", "国宝", "guóbǎo", "harta nasional", "Kosakata HSK 6", "每周一早上学校操场都会升起国旗。", "Měizhōuyī zǎoshang xuéxiào cāochǎng dōuhuì shēngqǐ guóqí", "Setiap Senin pagi di lapangan sekolah selalu mengibarkan bendera nasional.", hskLevel = 6),
                        Word("w250_6", "国情", "guóqíng", "kondisi nasional", "Kosakata HSK 6", "每周一早上学校操场都会升起国旗。", "Měizhōuyī zǎoshang xuéxiào cāochǎng dōuhuì shēngqǐ guóqí", "Setiap Senin pagi di lapangan sekolah selalu mengibarkan bendera nasional.", hskLevel = 6)
                    ),
                    exercises = bab250Stage2Part1Exercises,
                    exercisesPart1 = bab250Stage2Part1Exercises,
                    exercisesPart2 = bab250Stage2Part2Exercises
                ),
                Lesson(
                    id = "u250_l3",
                    title = "Pahlawan, Juara Dua & Sederhana",
                    subtitle = "Kosakata 英雄, 亚军, 平凡",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 英雄, 亚军, 平凡.",
                    newWords = listOf(
                        Word("w250_7", "英雄", "yīngxióng", "pahlawan", "Kosakata HSK 6", "在危急时刻挺身而出的消防员是英雄。", "Zài wēijí shíkè tǐngshēn'érchū de xiāofángyuán shì yīngxióng", "Petugas pemadam yang maju di saat genting adalah pahlawan.", hskLevel = 6),
                        Word("w250_8", "亚军", "yàjūn", "juara kedua / runner-up", "Kosakata HSK 6", "在危急时刻挺身而出的消防员是英雄。", "Zài wēijí shíkè tǐngshēn'érchū de xiāofángyuán shì yīngxióng", "Petugas pemadam yang maju di saat genting adalah pahlawan.", hskLevel = 6),
                        Word("w250_9", "平凡", "píngfán", "biasa / sederhana", "Kosakata HSK 6", "在危急时刻挺身而出的消防员是英雄。", "Zài wēijí shíkè tǐngshēn'érchū de xiāofángyuán shì yīngxióng", "Petugas pemadam yang maju di saat genting adalah pahlawan.", hskLevel = 6)
                    ),
                    exercises = bab250Stage3Part1Exercises,
                    exercisesPart1 = bab250Stage3Part1Exercises,
                    exercisesPart2 = bab250Stage3Part2Exercises
                ),
                Lesson(
                    id = "u250_l4",
                    title = "Pasukan, Tentara & Jenderal",
                    subtitle = "Kosakata 部队, 军队, 将军",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 部队, 军队, 将军.",
                    newWords = listOf(
                        Word("w250_10", "部队", "bùduì", "pasukan / kesatuan", "Kosakata HSK 6", "洪水来临时救援部队第一时间赶到。", "Hóngshuǐ láilín shí jiùyuán bùduì dìyīshíjiān gǎndào", "Saat banjir datang, pasukan penyelamat segera tiba pertama kali.", hskLevel = 6),
                        Word("w250_11", "军队", "jūnduì", "tentara / militer", "Kosakata HSK 6", "洪水来临时救援部队第一时间赶到。", "Hóngshuǐ láilín shí jiùyuán bùduì dìyīshíjiān gǎndào", "Saat banjir datang, pasukan penyelamat segera tiba pertama kali.", hskLevel = 6),
                        Word("w250_12", "将军", "jiāngjūn", "jenderal", "Kosakata HSK 6", "洪水来临时救援部队第一时间赶到。", "Hóngshuǐ láilín shí jiùyuán bùduì dìyīshíjiān gǎndào", "Saat banjir datang, pasukan penyelamat segera tiba pertama kali.", hskLevel = 6)
                    ),
                    exercises = bab250Stage4Part1Exercises,
                    exercisesPart1 = bab250Stage4Part1Exercises,
                    exercisesPart2 = bab250Stage4Part2Exercises
                ),
                Lesson(
                    id = "u250_l5",
                    title = "Mengalahkan, Berjuang & Perang",
                    subtitle = "Kosakata 战胜, 战斗, 战争",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 战胜, 战斗, 战争.",
                    newWords = listOf(
                        Word("w250_13", "战胜", "zhànshèng", "mengalahkan / mengatasi", "Kosakata HSK 6", "只要保持信心我们一定能战胜困难。", "Zhǐyào bǎochí xìnxīn wǒmen yídìng néng zhànshèng kùnnan", "Asal menjaga keyakinan, kita pasti bisa mengatasi kesulitan.", hskLevel = 6),
                        Word("w250_14", "战斗", "zhàndòu", "bertempur / berjuang", "Kosakata HSK 6", "只要保持信心我们一定能战胜困难。", "Zhǐyào bǎochí xìnxīn wǒmen yídìng néng zhànshèng kùnnan", "Asal menjaga keyakinan, kita pasti bisa mengatasi kesulitan.", hskLevel = 6),
                        Word("w250_15", "战争", "zhànzhēng", "peperangan", "Kosakata HSK 6", "只要保持信心我们一定能战胜困难。", "Zhǐyào bǎochí xìnxīn wǒmen yídìng néng zhànshèng kùnnan", "Asal menjaga keyakinan, kita pasti bisa mengatasi kesulitan.", hskLevel = 6)
                    ),
                    exercises = bab250Stage5Part1Exercises,
                    exercisesPart1 = bab250Stage5Part1Exercises,
                    exercisesPart2 = bab250Stage5Part2Exercises
                ),
                Lesson(
                    id = "u250_l6",
                    title = "Berdebat, Kontroversi & Mengabaikan",
                    subtitle = "Kosakata 争论, 争议, 忽略",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 争论, 争议, 忽略.",
                    newWords = listOf(
                        Word("w250_16", "争论", "zhēnglùn", "berdebat", "Kosakata HSK 6", "大家就这个方案展开了激烈的争论。", "Dàjiā jiù zhège fāng'àn zhǎnkāi le jīliède zhēnglùn", "Semua orang berdebat hangat mengenai rencana ini.", hskLevel = 6),
                        Word("w250_17", "争议", "zhēngyì", "kontroversi / perselisihan", "Kosakata HSK 6", "大家就这个方案展开了激烈的争论。", "Dàjiā jiù zhège fāng'àn zhǎnkāi le jīliède zhēnglùn", "Semua orang berdebat hangat mengenai rencana ini.", hskLevel = 6),
                        Word("w250_18", "忽略", "hūlüè", "mengabaikan / melewatkan", "Kosakata HSK 6", "大家就这个方案展开了激烈的争论。", "Dàjiā jiù zhège fāng'àn zhǎnkāi le jīliède zhēnglùn", "Semua orang berdebat hangat mengenai rencana ini.", hskLevel = 6)
                    ),
                    exercises = bab250Stage6Part1Exercises,
                    exercisesPart1 = bab250Stage6Part1Exercises,
                    exercisesPart2 = bab250Stage6Part2Exercises
                ),
                Lesson(
                    id = "u250_l7",
                    title = "Luas Membentang & Senjata",
                    subtitle = "Kosakata 广阔, 武器",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 广阔, 武器.",
                    newWords = listOf(
                        Word("w250_19", "广阔", "guǎngkuò", "luas membentang", "Kosakata HSK 6", "站在山顶放眼望去眼前是广阔的草原。", "Zhànzài shāndǐng fàngyǎn wàngqù yǎnqián shì guǎngkuòde cǎoyuán", "Berdiri di puncak gunung memandang jauh, terbentang padang rumput luas.", hskLevel = 6),
                        Word("w250_20", "武器", "wǔqì", "senjata", "Kosakata HSK 6", "站在山顶放眼望去眼前是广阔的草原。", "Zhànzài shāndǐng fàngyǎn wàngqù yǎnqián shì guǎngkuòde cǎoyuán", "Berdiri di puncak gunung memandang jauh, terbentang padang rumput luas.", hskLevel = 6)
                    ),
                    exercises = bab250Stage7Part1Exercises,
                    exercisesPart1 = bab250Stage7Part1Exercises,
                    exercisesPart2 = bab250Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_251",
            unitNumber = 251,
            title = "Hak Asasi, Kewarganegaraan, Demokrasi & Partisipasi",
            subtitle = "Warga Negara, Demokrasi & Setara, Terpilih, Seleksi & Menilai, Menyaring, Menyeleksi & Mata Kuliah Pilihan, Mewakili, Menyelenggarakan & Saat Ini",
            bannerTitle = "Hak Asasi, Kewarganegaraan, Demokrasi & Partisipasi",
            emoji = "",
            level = "Level 251 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u251_n1", "Warga Negara, Demokrasi & Setara", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u251_l1"),
                PathNode("u251_n2", "Terpilih, Seleksi & Menilai", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u251_l2"),
                PathNode("u251_n3", "Menyaring, Menyeleksi & Mata Kuliah Pilihan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u251_l3"),
                PathNode("u251_n4", "Mewakili, Menyelenggarakan & Saat Ini", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u251_l4"),
                PathNode("u251_n5", "Khas, Kebetulan & Sama Besar", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u251_l5"),
                PathNode("u251_n6", "Sangat Baik, Menengah & Kelembapan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u251_l6"),
                PathNode("u251_n7", "Putri Raja & Mengagetkan", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u251_l7"),
                PathNode("u251_n8", "Kuis Cerita Bab 251", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u251_l1"),
                PathNode("u251_n9", "Review & Checkpoint Bab 251", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u251_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u251_l1",
                    title = "Warga Negara, Demokrasi & Setara",
                    subtitle = "Kosakata 公民, 民主, 平等",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 公民, 民主, 平等.",
                    newWords = listOf(
                        Word("w251_1", "公民", "gōngmín", "warga negara", "Kosakata HSK 6", "爱护公共环境是每个公民的责任。", "Àihù gōnggòng huánjìng shì měigè gōngmín de zérèn", "Menjaga lingkungan umum adalah tanggung jawab setiap warga negara.", hskLevel = 6),
                        Word("w251_2", "民主", "mínzhǔ", "demokrasi", "Kosakata HSK 6", "爱护公共环境是每个公民的责任。", "Àihù gōnggòng huánjìng shì měigè gōngmín de zérèn", "Menjaga lingkungan umum adalah tanggung jawab setiap warga negara.", hskLevel = 6),
                        Word("w251_3", "平等", "píngděng", "setara", "Kosakata HSK 6", "爱护公共环境是每个公民的责任。", "Àihù gōnggòng huánjìng shì měigè gōngmín de zérèn", "Menjaga lingkungan umum adalah tanggung jawab setiap warga negara.", hskLevel = 6)
                    ),
                    exercises = bab251Stage1Part1Exercises,
                    exercisesPart1 = bab251Stage1Part1Exercises,
                    exercisesPart2 = bab251Stage1Part2Exercises
                ),
                Lesson(
                    id = "u251_l2",
                    title = "Terpilih, Seleksi & Menilai",
                    subtitle = "Kosakata 当选, 入选, 评选",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 当选, 入选, 评选.",
                    newWords = listOf(
                        Word("w251_4", "当选", "dāngxuǎn", "terpilih", "Kosakata HSK 6", "大家一致投票他顺利当选为班长。", "Dàjiā yízhì tóupiào tā shùnlì dāngxuǎn wéi bānzhǎng", "Semua sepakat memilihnya sehingga dia terpilih menjadi ketua kelas.", hskLevel = 6),
                        Word("w251_5", "入选", "rùxuǎn", "lolos seleksi / terpilih", "Kosakata HSK 6", "大家一致投票他顺利当选为班长。", "Dàjiā yízhì tóupiào tā shùnlì dāngxuǎn wéi bānzhǎng", "Semua sepakat memilihnya sehingga dia terpilih menjadi ketua kelas.", hskLevel = 6),
                        Word("w251_6", "评选", "píngxuǎn", "memilih / menilai", "Kosakata HSK 6", "大家一致投票他顺利当选为班长。", "Dàjiā yízhì tóupiào tā shùnlì dāngxuǎn wéi bānzhǎng", "Semua sepakat memilihnya sehingga dia terpilih menjadi ketua kelas.", hskLevel = 6)
                    ),
                    exercises = bab251Stage2Part1Exercises,
                    exercisesPart1 = bab251Stage2Part1Exercises,
                    exercisesPart2 = bab251Stage2Part2Exercises
                ),
                Lesson(
                    id = "u251_l3",
                    title = "Menyaring, Menyeleksi & Mata Kuliah Pilihan",
                    subtitle = "Kosakata 筛选, 选拔, 选修",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 筛选, 选拔, 选修.",
                    newWords = listOf(
                        Word("w251_7", "筛选", "shāixuǎn", "menyaring / memfilter", "Kosakata HSK 6", "经过认真筛选我们找到合适的供应商。", "Jīngguò rènzhēn shāixuǎn wǒmen zhǎodào héshìde gōngyìngshāng", "Setelah penyaringan cermat, kami menemukan pemasok yang tepat.", hskLevel = 6),
                        Word("w251_8", "选拔", "xuǎnbá", "menyeleksi bakat", "Kosakata HSK 6", "经过认真筛选我们找到合适的供应商。", "Jīngguò rènzhēn shāixuǎn wǒmen zhǎodào héshìde gōngyìngshāng", "Setelah penyaringan cermat, kami menemukan pemasok yang tepat.", hskLevel = 6),
                        Word("w251_9", "选修", "xuǎnxiū", "mengambil mata kuliah pilihan", "Kosakata HSK 6", "经过认真筛选我们找到合适的供应商。", "Jīngguò rènzhēn shāixuǎn wǒmen zhǎodào héshìde gōngyìngshāng", "Setelah penyaringan cermat, kami menemukan pemasok yang tepat.", hskLevel = 6)
                    ),
                    exercises = bab251Stage3Part1Exercises,
                    exercisesPart1 = bab251Stage3Part1Exercises,
                    exercisesPart2 = bab251Stage3Part2Exercises
                ),
                Lesson(
                    id = "u251_l4",
                    title = "Mewakili, Menyelenggarakan & Saat Ini",
                    subtitle = "Kosakata 代理, 主办, 当下",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 代理, 主办, 当下.",
                    newWords = listOf(
                        Word("w251_10", "代理", "dàilǐ", "mewakili / agen", "Kosakata HSK 6", "这家公司负责代理多个知名品牌。", "Zhèjiā gōngsī fùzé dàilǐ duōgè zhīmíng pǐnpái", "Perusahaan ini menjadi agen perwakilan beberapa merek ternama.", hskLevel = 6),
                        Word("w251_11", "主办", "zhǔbàn", "menyelenggarakan", "Kosakata HSK 6", "这家公司负责代理多个知名品牌。", "Zhèjiā gōngsī fùzé dàilǐ duōgè zhīmíng pǐnpái", "Perusahaan ini menjadi agen perwakilan beberapa merek ternama.", hskLevel = 6),
                        Word("w251_12", "当下", "dāngxià", "saat ini / masa kini", "Kosakata HSK 6", "这家公司负责代理多个知名品牌。", "Zhèjiā gōngsī fùzé dàilǐ duōgè zhīmíng pǐnpái", "Perusahaan ini menjadi agen perwakilan beberapa merek ternama.", hskLevel = 6)
                    ),
                    exercises = bab251Stage4Part1Exercises,
                    exercisesPart1 = bab251Stage4Part1Exercises,
                    exercisesPart2 = bab251Stage4Part2Exercises
                ),
                Lesson(
                    id = "u251_l5",
                    title = "Khas, Kebetulan & Sama Besar",
                    subtitle = "Kosakata 典型, 恰好, 相等",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 典型, 恰好, 相等.",
                    newWords = listOf(
                        Word("w251_13", "典型", "diǎnxíng", "khas / tipikal", "Kosakata HSK 6", "这是一道非常典型的四川家常菜。", "Zhèshì yídào fēicháng diǎnxíng de Sìchuān jiāchángcài", "Ini adalah hidangan rumahan yang sangat khas Sichuan.", hskLevel = 6),
                        Word("w251_14", "恰好", "qiàhǎo", "kebetulan / pas", "Kosakata HSK 6", "这是一道非常典型的四川家常菜。", "Zhèshì yídào fēicháng diǎnxíng de Sìchuān jiāchángcài", "Ini adalah hidangan rumahan yang sangat khas Sichuan.", hskLevel = 6),
                        Word("w251_15", "相等", "xiāngděng", "sama besar / setara", "Kosakata HSK 6", "这是一道非常典型的四川家常菜。", "Zhèshì yídào fēicháng diǎnxíng de Sìchuān jiāchángcài", "Ini adalah hidangan rumahan yang sangat khas Sichuan.", hskLevel = 6)
                    ),
                    exercises = bab251Stage5Part1Exercises,
                    exercisesPart1 = bab251Stage5Part1Exercises,
                    exercisesPart2 = bab251Stage5Part2Exercises
                ),
                Lesson(
                    id = "u251_l6",
                    title = "Sangat Baik, Menengah & Kelembapan",
                    subtitle = "Kosakata 优异, 中等, 湿度",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 优异, 中等, 湿度.",
                    newWords = listOf(
                        Word("w251_16", "优异", "yōuyì", "sangat unggul / cemerlang", "Kosakata HSK 6", "他凭借优异的成绩获得了奖学金。", "Tā píngjiè yōuyì de chéngjì huòdéle jiǎngxuéjīn", "Dia meraih beasiswa berkat prestasi yang sangat cemerlang.", hskLevel = 6),
                        Word("w251_17", "中等", "zhōngděng", "menengah / sedang", "Kosakata HSK 6", "他凭借优异的成绩获得了奖学金。", "Tā píngjiè yōuyì de chéngjì huòdéle jiǎngxuéjīn", "Dia meraih beasiswa berkat prestasi yang sangat cemerlang.", hskLevel = 6),
                        Word("w251_18", "湿度", "shīdù", "kelembapan udara", "Kosakata HSK 6", "他凭借优异的成绩获得了奖学金。", "Tā píngjiè yōuyì de chéngjì huòdéle jiǎngxuéjīn", "Dia meraih beasiswa berkat prestasi yang sangat cemerlang.", hskLevel = 6)
                    ),
                    exercises = bab251Stage6Part1Exercises,
                    exercisesPart1 = bab251Stage6Part1Exercises,
                    exercisesPart2 = bab251Stage6Part2Exercises
                ),
                Lesson(
                    id = "u251_l7",
                    title = "Putri Raja & Mengagetkan",
                    subtitle = "Kosakata 公主, 吓",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 公主, 吓.",
                    newWords = listOf(
                        Word("w251_19", "公主", "gōngzhǔ", "putri raja", "Kosakata HSK 6", "小女孩穿着粉色裙子像童话公主。", "Xiǎonǚhái chuānzhe fěnsè qúnzi xiàng tónghuà gōngzhǔ", "Gadis kecil itu memakai gaun merah muda seperti putri dongeng.", hskLevel = 6),
                        Word("w251_20", "吓", "xià", "mengagetkan / menakuti", "Kosakata HSK 6", "小女孩穿着粉色裙子像童话公主。", "Xiǎonǚhái chuānzhe fěnsè qúnzi xiàng tónghuà gōngzhǔ", "Gadis kecil itu memakai gaun merah muda seperti putri dongeng.", hskLevel = 6)
                    ),
                    exercises = bab251Stage7Part1Exercises,
                    exercisesPart1 = bab251Stage7Part1Exercises,
                    exercisesPart2 = bab251Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_252",
            unitNumber = 252,
            title = "Regulasi, Pengawasan, Transparansi & Akuntabilitas",
            subtitle = "Memantau, Mengawasi & Transparan, Total, Berjumlah & Saldo, Akuntan, Tahunan & Rentang, Melalui, Membocorkan & Menembus",
            bannerTitle = "Regulasi, Pengawasan, Transparansi & Akuntabilitas",
            emoji = "",
            level = "Level 252 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u252_n1", "Memantau, Mengawasi & Transparan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u252_l1"),
                PathNode("u252_n2", "Total, Berjumlah & Saldo", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u252_l2"),
                PathNode("u252_n3", "Akuntan, Tahunan & Rentang", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u252_l3"),
                PathNode("u252_n4", "Melalui, Membocorkan & Menembus", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u252_l4"),
                PathNode("u252_n5", "Bersih, Terang & Secukupnya", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u252_l5"),
                PathNode("u252_n6", "Kalah, Mengalahkan & Bersih Murni", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u252_l6"),
                PathNode("u252_n7", "Panas Menyengat & Tongkat", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u252_l7"),
                PathNode("u252_n8", "Kuis Cerita Bab 252", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u252_l1"),
                PathNode("u252_n9", "Review & Checkpoint Bab 252", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u252_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u252_l1",
                    title = "Memantau, Mengawasi & Transparan",
                    subtitle = "Kosakata 监测, 监督, 透明",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 监测, 监督, 透明.",
                    newWords = listOf(
                        Word("w252_1", "监测", "jiāncè", "memantau / monitoring", "Kosakata HSK 6", "环保部门每天监测城市空气质量。", "Huánbǎo bùmén měitiān jiāncè chéngshì kōngqì zhìliàng", "Dinas lingkungan setiap hari memantau kualitas udara kota.", hskLevel = 6),
                        Word("w252_2", "监督", "jiāndū", "mengawasi", "Kosakata HSK 6", "环保部门每天监测城市空气质量。", "Huánbǎo bùmén měitiān jiāncè chéngshì kōngqì zhìliàng", "Dinas lingkungan setiap hari memantau kualitas udara kota.", hskLevel = 6),
                        Word("w252_3", "透明", "tòumíng", "transparan / bening", "Kosakata HSK 6", "环保部门每天监测城市空气质量。", "Huánbǎo bùmén měitiān jiāncè chéngshì kōngqì zhìliàng", "Dinas lingkungan setiap hari memantau kualitas udara kota.", hskLevel = 6)
                    ),
                    exercises = bab252Stage1Part1Exercises,
                    exercisesPart1 = bab252Stage1Part1Exercises,
                    exercisesPart2 = bab252Stage1Part2Exercises
                ),
                Lesson(
                    id = "u252_l2",
                    title = "Total, Berjumlah & Saldo",
                    subtitle = "Kosakata 共计, 总计, 余额",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 共计, 总计, 余额.",
                    newWords = listOf(
                        Word("w252_4", "共计", "gòngjì", "berjumlah total", "Kosakata HSK 6", "这次购物共计花费了两百元。", "Zhècì gòuwù gòngjì huāfèi le liǎngbǎi yuán", "Belanja kali ini berjumlah total dua ratus yuan.", hskLevel = 6),
                        Word("w252_5", "总计", "zǒngjì", "total keseluruhan", "Kosakata HSK 6", "这次购物共计花费了两百元。", "Zhècì gòuwù gòngjì huāfèi le liǎngbǎi yuán", "Belanja kali ini berjumlah total dua ratus yuan.", hskLevel = 6),
                        Word("w252_6", "余额", "yú'é", "saldo tersisa", "Kosakata HSK 6", "这次购物共计花费了两百元。", "Zhècì gòuwù gòngjì huāfèi le liǎngbǎi yuán", "Belanja kali ini berjumlah total dua ratus yuan.", hskLevel = 6)
                    ),
                    exercises = bab252Stage2Part1Exercises,
                    exercisesPart1 = bab252Stage2Part1Exercises,
                    exercisesPart2 = bab252Stage2Part2Exercises
                ),
                Lesson(
                    id = "u252_l3",
                    title = "Akuntan, Tahunan & Rentang",
                    subtitle = "Kosakata 会计, 年度, 幅度",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 会计, 年度, 幅度.",
                    newWords = listOf(
                        Word("w252_7", "会计", "kuàijì", "akuntan", "Kosakata HSK 6", "表姐大学毕业后考取了会计证书。", "Biǎojiě dàxué bìyè hòu kǎoqǔ le kuàijì zhèngshū", "Sepupu perempuan setelah lulus kuliah mendapat sertifikat akuntan.", hskLevel = 6),
                        Word("w252_8", "年度", "niándù", "tahunan / periode tahun", "Kosakata HSK 6", "表姐大学毕业后考取了会计证书。", "Biǎojiě dàxué bìyè hòu kǎoqǔ le kuàijì zhèngshū", "Sepupu perempuan setelah lulus kuliah mendapat sertifikat akuntan.", hskLevel = 6),
                        Word("w252_9", "幅度", "fúdù", "jangkauan / besaran", "Kosakata HSK 6", "表姐大学毕业后考取了会计证书。", "Biǎojiě dàxué bìyè hòu kǎoqǔ le kuàijì zhèngshū", "Sepupu perempuan setelah lulus kuliah mendapat sertifikat akuntan.", hskLevel = 6)
                    ),
                    exercises = bab252Stage3Part1Exercises,
                    exercisesPart1 = bab252Stage3Part1Exercises,
                    exercisesPart2 = bab252Stage3Part2Exercises
                ),
                Lesson(
                    id = "u252_l4",
                    title = "Melalui, Membocorkan & Menembus",
                    subtitle = "Kosakata 透过, 透露, 透",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 透过, 透露, 透.",
                    newWords = listOf(
                        Word("w252_10", "透过", "tòuguò", "melalui / menembus", "Kosakata HSK 6", "温暖的阳光透过窗户照在书桌上。", "Wēnnuǎnde yángguāng tòuguò chuānghu zhào zài shūzhuō shàng", "Sinar matahari hangat menembus jendela menyinari meja belajar.", hskLevel = 6),
                        Word("w252_11", "透露", "tòulù", "mengungkapkan / membocorkan", "Kosakata HSK 6", "温暖的阳光透过窗户照在书桌上。", "Wēnnuǎnde yángguāng tòuguò chuānghu zhào zài shūzhuō shàng", "Sinar matahari hangat menembus jendela menyinari meja belajar.", hskLevel = 6),
                        Word("w252_12", "透", "tòu", "menembus / sangat", "Kosakata HSK 6", "温暖的阳光透过窗户照在书桌上。", "Wēnnuǎnde yángguāng tòuguò chuānghu zhào zài shūzhuō shàng", "Sinar matahari hangat menembus jendela menyinari meja belajar.", hskLevel = 6)
                    ),
                    exercises = bab252Stage4Part1Exercises,
                    exercisesPart1 = bab252Stage4Part1Exercises,
                    exercisesPart2 = bab252Stage4Part2Exercises
                ),
                Lesson(
                    id = "u252_l5",
                    title = "Bersih, Terang & Secukupnya",
                    subtitle = "Kosakata 清洁, 明亮, 适度",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 清洁, 明亮, 适度.",
                    newWords = listOf(
                        Word("w252_13", "清洁", "qīngjié", "bersih / membersihkan", "Kosakata HSK 6", "阿姨每天把办公室打扫得非常清洁。", "Āyí měitiān bǎ bàngōngshì dǎsǎo de fēicháng qīngjié", "Bibi setiap hari membersihkan kantor dengan sangat bersih.", hskLevel = 6),
                        Word("w252_14", "明亮", "míngliàng", "terang benderang", "Kosakata HSK 6", "阿姨每天把办公室打扫得非常清洁。", "Āyí měitiān bǎ bàngōngshì dǎsǎo de fēicháng qīngjié", "Bibi setiap hari membersihkan kantor dengan sangat bersih.", hskLevel = 6),
                        Word("w252_15", "适度", "shìdù", "secukupnya / moderat", "Kosakata HSK 6", "阿姨每天把办公室打扫得非常清洁。", "Āyí měitiān bǎ bàngōngshì dǎsǎo de fēicháng qīngjié", "Bibi setiap hari membersihkan kantor dengan sangat bersih.", hskLevel = 6)
                    ),
                    exercises = bab252Stage5Part1Exercises,
                    exercisesPart1 = bab252Stage5Part1Exercises,
                    exercisesPart2 = bab252Stage5Part2Exercises
                ),
                Lesson(
                    id = "u252_l6",
                    title = "Kalah, Mengalahkan & Bersih Murni",
                    subtitle = "Kosakata 败, 击败, 净",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 败, 击败, 净.",
                    newWords = listOf(
                        Word("w252_16", "败", "bài", "kalah / gagal", "Kosakata HSK 6", "我们队在决赛中击败了卫冕冠军。", "Wǒmen duìzài juésài zhōng jībài le wèimiǎn guànjūn", "Tim kami mengalahkan juara bertahan di babak final.", hskLevel = 6),
                        Word("w252_17", "击败", "jībài", "mengalahkan", "Kosakata HSK 6", "我们队在决赛中击败了卫冕冠军。", "Wǒmen duìzài juésài zhōng jībài le wèimiǎn guànjūn", "Tim kami mengalahkan juara bertahan di babak final.", hskLevel = 6),
                        Word("w252_18", "净", "jìng", "bersih / neto / hanya", "Kosakata HSK 6", "我们队在决赛中击败了卫冕冠军。", "Wǒmen duìzài juésài zhōng jībài le wèimiǎn guànjūn", "Tim kami mengalahkan juara bertahan di babak final.", hskLevel = 6)
                    ),
                    exercises = bab252Stage6Part1Exercises,
                    exercisesPart1 = bab252Stage6Part1Exercises,
                    exercisesPart2 = bab252Stage6Part2Exercises
                ),
                Lesson(
                    id = "u252_l7",
                    title = "Panas Menyengat & Tongkat",
                    subtitle = "Kosakata 烫, 棍",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 烫, 棍.",
                    newWords = listOf(
                        Word("w252_19", "烫", "tàng", "sangat panas / melepuh", "Kosakata HSK 6", "刚煮好的汤非常烫喝的时候小心点。", "Gāng zhǔhǎode tāng fēicháng tàng hēdeshíhou xiǎoxīndiǎn", "Sup yang baru matang sangat panas, hati-hati saat meminumnya.", hskLevel = 6),
                        Word("w252_20", "棍", "gùn", "tongkat / batang", "Kosakata HSK 6", "刚煮好的汤非常烫喝的时候小心点。", "Gāng zhǔhǎode tāng fēicháng tàng hēdeshíhou xiǎoxīndiǎn", "Sup yang baru matang sangat panas, hati-hati saat meminumnya.", hskLevel = 6)
                    ),
                    exercises = bab252Stage7Part1Exercises,
                    exercisesPart1 = bab252Stage7Part1Exercises,
                    exercisesPart2 = bab252Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_253",
            unitNumber = 253,
            title = "Geopolitik, Wilayah, Perbatasan & Kedaulatan",
            subtitle = "Lokal, Wilayah & Perairan, Keluar Negeri, Masuk Negeri & Kawasan, Memimpin, Mengomando & Asosiasi, Situasi, Babak Permainan & Tokoh Utama",
            bannerTitle = "Geopolitik, Wilayah, Perbatasan & Kedaulatan",
            emoji = "",
            level = "Level 253 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u253_n1", "Lokal, Wilayah & Perairan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u253_l1"),
                PathNode("u253_n2", "Keluar Negeri, Masuk Negeri & Kawasan", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u253_l2"),
                PathNode("u253_n3", "Memimpin, Mengomando & Asosiasi", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u253_l3"),
                PathNode("u253_n4", "Situasi, Babak Permainan & Tokoh Utama", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u253_l4"),
                PathNode("u253_n5", "Pekerja Kantoran, Kamar Mandi & Musim Dingin", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u253_l5"),
                PathNode("u253_n6", "Horizontal, Vertikal & Penggaris", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u253_l6"),
                PathNode("u253_n7", "Menambah & Kantor Biro", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u253_l7"),
                PathNode("u253_n8", "Kuis Cerita Bab 253", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u253_l1"),
                PathNode("u253_n9", "Review & Checkpoint Bab 253", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u253_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u253_l1",
                    title = "Lokal, Wilayah & Perairan",
                    subtitle = "Kosakata 本土, 地域, 海域",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 本土, 地域, 海域.",
                    newWords = listOf(
                        Word("w253_1", "本土", "běntǔ", "lokal / dalam negeri", "Kosakata HSK 6", "这几年本土咖啡品牌发展得很快。", "Zhèjǐnián běntǔ kāfēi pǐnpái fāzhǎn de hěn kuài", "Beberapa tahun ini merek kopi lokal berkembang sangat cepat.", hskLevel = 6),
                        Word("w253_2", "地域", "dìyù", "wilayah / kawasan", "Kosakata HSK 6", "这几年本土咖啡品牌发展得很快。", "Zhèjǐnián běntǔ kāfēi pǐnpái fāzhǎn de hěn kuài", "Beberapa tahun ini merek kopi lokal berkembang sangat cepat.", hskLevel = 6),
                        Word("w253_3", "海域", "hǎiyù", "wilayah perairan laut", "Kosakata HSK 6", "这几年本土咖啡品牌发展得很快。", "Zhèjǐnián běntǔ kāfēi pǐnpái fāzhǎn de hěn kuài", "Beberapa tahun ini merek kopi lokal berkembang sangat cepat.", hskLevel = 6)
                    ),
                    exercises = bab253Stage1Part1Exercises,
                    exercisesPart1 = bab253Stage1Part1Exercises,
                    exercisesPart2 = bab253Stage1Part2Exercises
                ),
                Lesson(
                    id = "u253_l2",
                    title = "Keluar Negeri, Masuk Negeri & Kawasan",
                    subtitle = "Kosakata 出境, 入境, 一带",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 出境, 入境, 一带.",
                    newWords = listOf(
                        Word("w253_4", "出境", "chūjìng", "keluar negeri / imigrasi keluar", "Kosakata HSK 6", "办理出境手续时请提前准备好护照。", "Bànlǐ chūjìng shǒuxù shí qǐng tíqián zhǔnbèihǎo hùzhào", "Saat mengurus prosedur imigrasi keluar, siapkan paspor lebih awal.", hskLevel = 6),
                        Word("w253_5", "入境", "rùjìng", "masuk negeri / imigrasi masuk", "Kosakata HSK 6", "办理出境手续时请提前准备好护照。", "Bànlǐ chūjìng shǒuxù shí qǐng tíqián zhǔnbèihǎo hùzhào", "Saat mengurus prosedur imigrasi keluar, siapkan paspor lebih awal.", hskLevel = 6),
                        Word("w253_6", "一带", "yídài", "sekitar kawasan", "Kosakata HSK 6", "办理出境手续时请提前准备好护照。", "Bànlǐ chūjìng shǒuxù shí qǐng tíqián zhǔnbèihǎo hùzhào", "Saat mengurus prosedur imigrasi keluar, siapkan paspor lebih awal.", hskLevel = 6)
                    ),
                    exercises = bab253Stage2Part1Exercises,
                    exercisesPart1 = bab253Stage2Part1Exercises,
                    exercisesPart2 = bab253Stage2Part2Exercises
                ),
                Lesson(
                    id = "u253_l3",
                    title = "Memimpin, Mengomando & Asosiasi",
                    subtitle = "Kosakata 带领, 率领, 协会",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 带领, 率领, 协会.",
                    newWords = listOf(
                        Word("w253_7", "带领", "dàilǐng", "memimpin / membimbing", "Kosakata HSK 6", "导游带领我们参观了古老的博物馆。", "Dǎoyóu dàilǐng wǒmen cānguān le gǔlǎode bówùguǎn", "Pemandu wisata membawa kami mengunjungi museum kuno.", hskLevel = 6),
                        Word("w253_8", "率领", "shuàilǐng", "memimpin rombongan/tim", "Kosakata HSK 6", "导游带领我们参观了古老的博物馆。", "Dǎoyóu dàilǐng wǒmen cānguān le gǔlǎode bówùguǎn", "Pemandu wisata membawa kami mengunjungi museum kuno.", hskLevel = 6),
                        Word("w253_9", "协会", "xiéhuì", "asosiasi / perkumpulan", "Kosakata HSK 6", "导游带领我们参观了古老的博物馆。", "Dǎoyóu dàilǐng wǒmen cānguān le gǔlǎode bówùguǎn", "Pemandu wisata membawa kami mengunjungi museum kuno.", hskLevel = 6)
                    ),
                    exercises = bab253Stage3Part1Exercises,
                    exercisesPart1 = bab253Stage3Part1Exercises,
                    exercisesPart2 = bab253Stage3Part2Exercises
                ),
                Lesson(
                    id = "u253_l4",
                    title = "Situasi, Babak Permainan & Tokoh Utama",
                    subtitle = "Kosakata 局面, 局, 主角",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 局面, 局, 主角.",
                    newWords = listOf(
                        Word("w253_10", "局面", "júmiàn", "situasi / keadaan", "Kosakata HSK 6", "经过大家努力终于打开了新局面。", "Jīngguò dàjiā nǔlì zhōngyú dǎkāi le xīn júmiàn", "Berkat usaha semua orang, akhirnya terbuka situasi baru yang cerah.", hskLevel = 6),
                        Word("w253_11", "局", "jú", "babak / biro", "Kosakata HSK 6", "经过大家努力终于打开了新局面。", "Jīngguò dàjiā nǔlì zhōngyú dǎkāi le xīn júmiàn", "Berkat usaha semua orang, akhirnya terbuka situasi baru yang cerah.", hskLevel = 6),
                        Word("w253_12", "主角", "zhǔjué", "tokoh utama", "Kosakata HSK 6", "经过大家努力终于打开了新局面。", "Jīngguò dàjiā nǔlì zhōngyú dǎkāi le xīn júmiàn", "Berkat usaha semua orang, akhirnya terbuka situasi baru yang cerah.", hskLevel = 6)
                    ),
                    exercises = bab253Stage4Part1Exercises,
                    exercisesPart1 = bab253Stage4Part1Exercises,
                    exercisesPart2 = bab253Stage4Part2Exercises
                ),
                Lesson(
                    id = "u253_l5",
                    title = "Pekerja Kantoran, Kamar Mandi & Musim Dingin",
                    subtitle = "Kosakata 白领, 浴室, 寒冬",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 白领, 浴室, 寒冬.",
                    newWords = listOf(
                        Word("w253_13", "白领", "báilǐng", "pekerja kantoran", "Kosakata HSK 6", "中午写字楼附近有很多白领买咖啡。", "Zhōngwǔ xiězìlóu fùjìn yǒu hěnduō báilǐng mǎi kāfēi", "Siang hari di dekat gedung kantor banyak pekerja membeli kopi.", hskLevel = 6),
                        Word("w253_14", "浴室", "yùshì", "kamar mandi", "Kosakata HSK 6", "中午写字楼附近有很多白领买咖啡。", "Zhōngwǔ xiězìlóu fùjìn yǒu hěnduō báilǐng mǎi kāfēi", "Siang hari di dekat gedung kantor banyak pekerja membeli kopi.", hskLevel = 6),
                        Word("w253_15", "寒冬", "hándōng", "musim dingin yang beku", "Kosakata HSK 6", "中午写字楼附近有很多白领买咖啡。", "Zhōngwǔ xiězìlóu fùjìn yǒu hěnduō báilǐng mǎi kāfēi", "Siang hari di dekat gedung kantor banyak pekerja membeli kopi.", hskLevel = 6)
                    ),
                    exercises = bab253Stage5Part1Exercises,
                    exercisesPart1 = bab253Stage5Part1Exercises,
                    exercisesPart2 = bab253Stage5Part2Exercises
                ),
                Lesson(
                    id = "u253_l6",
                    title = "Horizontal, Vertikal & Penggaris",
                    subtitle = "Kosakata 横, 竖, 尺",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 横, 竖, 尺.",
                    newWords = listOf(
                        Word("w253_16", "横", "héng", "horizontal / mendatar", "Kosakata HSK 6", "写汉字时通常先写横再写竖。", "Xiě Hànzì shí tōngcháng xiānxiě héngzài xiě shù", "Saat menulis Hanzi, biasanya tulis garis mendatar dulu baru tegak.", hskLevel = 6),
                        Word("w253_17", "竖", "shù", "vertikal / tegak", "Kosakata HSK 6", "写汉字时通常先写横再写竖。", "Xiě Hànzì shí tōngcháng xiānxiě héngzài xiě shù", "Saat menulis Hanzi, biasanya tulis garis mendatar dulu baru tegak.", hskLevel = 6),
                        Word("w253_18", "尺", "chǐ", "penggaris / satuan kaki", "Kosakata HSK 6", "写汉字时通常先写横再写竖。", "Xiě Hànzì shí tōngcháng xiānxiě héngzài xiě shù", "Saat menulis Hanzi, biasanya tulis garis mendatar dulu baru tegak.", hskLevel = 6)
                    ),
                    exercises = bab253Stage6Part1Exercises,
                    exercisesPart1 = bab253Stage6Part1Exercises,
                    exercisesPart2 = bab253Stage6Part2Exercises
                ),
                Lesson(
                    id = "u253_l7",
                    title = "Menambah & Kantor Biro",
                    subtitle = "Kosakata 添, 气象局",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 添, 气象局.",
                    newWords = listOf(
                        Word("w253_19", "添", "tiān", "menambahkan", "Kosakata HSK 6", "天气转凉了记得及时添衣服。", "Tiānqì zhuǎnliáng le jìde jíshí tiān yīfu", "Cuaca mulai dingin, ingat segera menambah pakaian hangat.", hskLevel = 6),
                        Word("w253_20", "气象局", "qìxiàngjú", "badan meteorologi", "Kosakata HSK 6", "天气转凉了记得及时添衣服。", "Tiānqì zhuǎnliáng le jìde jíshí tiān yīfu", "Cuaca mulai dingin, ingat segera menambah pakaian hangat.", hskLevel = 6)
                    ),
                    exercises = bab253Stage7Part1Exercises,
                    exercisesPart1 = bab253Stage7Part1Exercises,
                    exercisesPart2 = bab253Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_254",
            unitNumber = 254,
            title = "Krisis, Negosiasi Damai, Resolusi & Stabilitas",
            subtitle = "Krisis, Salah Paham & Sukses Sempurna, Menetapkan Harga, Timer & Lokasi, Definisi, Memastikan & Khusus, Menjelaskan, Menafsirkan & Menilai",
            bannerTitle = "Krisis, Negosiasi Damai, Resolusi & Stabilitas",
            emoji = "",
            level = "Level 254 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u254_n1", "Krisis, Salah Paham & Sukses Sempurna", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u254_l1"),
                PathNode("u254_n2", "Menetapkan Harga, Timer & Lokasi", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u254_l2"),
                PathNode("u254_n3", "Definisi, Memastikan & Khusus", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u254_l3"),
                PathNode("u254_n4", "Menjelaskan, Menafsirkan & Menilai", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u254_l4"),
                PathNode("u254_n5", "Mengenali, Membedakan & Memesan", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u254_l5"),
                PathNode("u254_n6", "Berlebihan, Berbelok & Sekitar", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u254_l6"),
                PathNode("u254_n7", "Gelap & Menelan", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u254_l7"),
                PathNode("u254_n8", "Kuis Cerita Bab 254", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u254_l1"),
                PathNode("u254_n9", "Review & Checkpoint Bab 254", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u254_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u254_l1",
                    title = "Krisis, Salah Paham & Sukses Sempurna",
                    subtitle = "Kosakata 危机, 误解, 圆满",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 危机, 误解, 圆满.",
                    newWords = listOf(
                        Word("w254_1", "危机", "wēijī", "krisis", "Kosakata HSK 6", "团队冷静应对顺利化解了这次危机。", "Tuánduì lěngjìng yìngduì shùnlì huàjiě le zhècì wēijī", "Tim merespons dengan tenang dan berhasil mengatasi krisis ini.", hskLevel = 6),
                        Word("w254_2", "误解", "wùjiě", "salah paham", "Kosakata HSK 6", "团队冷静应对顺利化解了这次危机。", "Tuánduì lěngjìng yìngduì shùnlì huàjiě le zhècì wēijī", "Tim merespons dengan tenang dan berhasil mengatasi krisis ini.", hskLevel = 6),
                        Word("w254_3", "圆满", "yuánmǎn", "sukses sempurna", "Kosakata HSK 6", "团队冷静应对顺利化解了这次危机。", "Tuánduì lěngjìng yìngduì shùnlì huàjiě le zhècì wēijī", "Tim merespons dengan tenang dan berhasil mengatasi krisis ini.", hskLevel = 6)
                    ),
                    exercises = bab254Stage1Part1Exercises,
                    exercisesPart1 = bab254Stage1Part1Exercises,
                    exercisesPart2 = bab254Stage1Part2Exercises
                ),
                Lesson(
                    id = "u254_l2",
                    title = "Menetapkan Harga, Timer & Lokasi",
                    subtitle = "Kosakata 定价, 定时, 定位",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 定价, 定时, 定位.",
                    newWords = listOf(
                        Word("w254_4", "定价", "dìngjià", "penetapan harga", "Kosakata HSK 6", "这款新咖啡定价亲民很受学生欢迎。", "Zhèkuǎn xīn kāfēi dìngjià qīnmín hěnshòu xuésheng huānyíng", "Harga kopi baru ini terjangkau sehingga sangat disukai mahasiswa.", hskLevel = 6),
                        Word("w254_5", "定时", "dìngshí", "mengatur pewaktu / rutin", "Kosakata HSK 6", "这款新咖啡定价亲民很受学生欢迎。", "Zhèkuǎn xīn kāfēi dìngjià qīnmín hěnshòu xuésheng huānyíng", "Harga kopi baru ini terjangkau sehingga sangat disukai mahasiswa.", hskLevel = 6),
                        Word("w254_6", "定位", "dìngwèi", "menentukan lokasi / posisi", "Kosakata HSK 6", "这款新咖啡定价亲民很受学生欢迎。", "Zhèkuǎn xīn kāfēi dìngjià qīnmín hěnshòu xuésheng huānyíng", "Harga kopi baru ini terjangkau sehingga sangat disukai mahasiswa.", hskLevel = 6)
                    ),
                    exercises = bab254Stage2Part1Exercises,
                    exercisesPart1 = bab254Stage2Part1Exercises,
                    exercisesPart2 = bab254Stage2Part2Exercises
                ),
                Lesson(
                    id = "u254_l3",
                    title = "Definisi, Memastikan & Khusus",
                    subtitle = "Kosakata 定义, 认定, 特定",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 定义, 认定, 特定.",
                    newWords = listOf(
                        Word("w254_7", "定义", "dìngyì", "definisi", "Kosakata HSK 6", "每个人对幸福的定义都不太一样。", "Měigè rénduì xìngfú de dìngyì dōu bútài yíyàng", "Definisi kebahagiaan bagi setiap orang berbeda-beda.", hskLevel = 6),
                        Word("w254_8", "认定", "rèndìng", "meyakini / menetapkan", "Kosakata HSK 6", "每个人对幸福的定义都不太一样。", "Měigè rénduì xìngfú de dìngyì dōu bútài yíyàng", "Definisi kebahagiaan bagi setiap orang berbeda-beda.", hskLevel = 6),
                        Word("w254_9", "特定", "tèdìng", "tertentu / khusus", "Kosakata HSK 6", "每个人对幸福的定义都不太一样。", "Měigè rénduì xìngfú de dìngyì dōu bútài yíyàng", "Definisi kebahagiaan bagi setiap orang berbeda-beda.", hskLevel = 6)
                    ),
                    exercises = bab254Stage3Part1Exercises,
                    exercisesPart1 = bab254Stage3Part1Exercises,
                    exercisesPart2 = bab254Stage3Part2Exercises
                ),
                Lesson(
                    id = "u254_l4",
                    title = "Menjelaskan, Menafsirkan & Menilai",
                    subtitle = "Kosakata 讲解, 解读, 鉴定",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 讲解, 解读, 鉴定.",
                    newWords = listOf(
                        Word("w254_10", "讲解", "jiǎngjiě", "menjelaskan / memandu", "Kosakata HSK 6", "博物馆的讲解员生动地讲解文物历史。", "Bówùguǎn de jiǎngjiěyuán shēngdòngde jiǎngjiě wénwù lìshǐ", "Pemandu museum menjelaskan sejarah artefak dengan hidup.", hskLevel = 6),
                        Word("w254_11", "解读", "jiědú", "menafsirkan / membedah", "Kosakata HSK 6", "博物馆的讲解员生动地讲解文物历史。", "Bówùguǎn de jiǎngjiěyuán shēngdòngde jiǎngjiě wénwù lìshǐ", "Pemandu museum menjelaskan sejarah artefak dengan hidup.", hskLevel = 6),
                        Word("w254_12", "鉴定", "jiàndìng", "menilai keaslian / identifikasi", "Kosakata HSK 6", "博物馆的讲解员生动地讲解文物历史。", "Bówùguǎn de jiǎngjiěyuán shēngdòngde jiǎngjiě wénwù lìshǐ", "Pemandu museum menjelaskan sejarah artefak dengan hidup.", hskLevel = 6)
                    ),
                    exercises = bab254Stage4Part1Exercises,
                    exercisesPart1 = bab254Stage4Part1Exercises,
                    exercisesPart2 = bab254Stage4Part2Exercises
                ),
                Lesson(
                    id = "u254_l5",
                    title = "Mengenali, Membedakan & Memesan",
                    subtitle = "Kosakata 识, 识别, 下单",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 识, 识别, 下单.",
                    newWords = listOf(
                        Word("w254_13", "识", "shí", "mengenal / mengetahui", "Kosakata HSK 6", "现在手机刷脸识别支付非常快捷。", "Xiànzài shǒujī shuāliǎn shíbié zhīfù fēicháng kuàijié", "Sekarang pembayaran pengenalan wajah di ponsel sangat cepat.", hskLevel = 6),
                        Word("w254_14", "识别", "shíbié", "mengenali / memindai", "Kosakata HSK 6", "现在手机刷脸识别支付非常快捷。", "Xiànzài shǒujī shuāliǎn shíbié zhīfù fēicháng kuàijié", "Sekarang pembayaran pengenalan wajah di ponsel sangat cepat.", hskLevel = 6),
                        Word("w254_15", "下单", "xiàdān", "melakukan pemesanan", "Kosakata HSK 6", "现在手机刷脸识别支付非常快捷。", "Xiànzài shǒujī shuāliǎn shíbié zhīfù fēicháng kuàijié", "Sekarang pembayaran pengenalan wajah di ponsel sangat cepat.", hskLevel = 6)
                    ),
                    exercises = bab254Stage5Part1Exercises,
                    exercisesPart1 = bab254Stage5Part1Exercises,
                    exercisesPart2 = bab254Stage5Part2Exercises
                ),
                Lesson(
                    id = "u254_l6",
                    title = "Berlebihan, Berbelok & Sekitar",
                    subtitle = "Kosakata 多余, 拐弯, 周边",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 多余, 拐弯, 周边.",
                    newWords = listOf(
                        Word("w254_16", "多余", "duōyú", "berlebihan / tidak perlu", "Kosakata HSK 6", "我这里有一张多余的电影票你去吗。", "Wǒ zhèlǐ yǒu yìzhāng duōyú de diànyǐngpiào nǐqùma", "Saya punya satu tiket bioskop lebih, kamu mau ikut?", hskLevel = 6),
                        Word("w254_17", "拐弯", "guǎiwān", "berbelok", "Kosakata HSK 6", "我这里有一张多余的电影票你去吗。", "Wǒ zhèlǐ yǒu yìzhāng duōyú de diànyǐngpiào nǐqùma", "Saya punya satu tiket bioskop lebih, kamu mau ikut?", hskLevel = 6),
                        Word("w254_18", "周边", "zhōubiān", "daerah sekitar / suvenir", "Kosakata HSK 6", "我这里有一张多余的电影票你去吗。", "Wǒ zhèlǐ yǒu yìzhāng duōyú de diànyǐngpiào nǐqùma", "Saya punya satu tiket bioskop lebih, kamu mau ikut?", hskLevel = 6)
                    ),
                    exercises = bab254Stage6Part1Exercises,
                    exercisesPart1 = bab254Stage6Part1Exercises,
                    exercisesPart2 = bab254Stage6Part2Exercises
                ),
                Lesson(
                    id = "u254_l7",
                    title = "Gelap & Menelan",
                    subtitle = "Kosakata 黑暗, 吞",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 黑暗, 吞.",
                    newWords = listOf(
                        Word("w254_19", "黑暗", "hēi'àn", "gelap gulita", "Kosakata HSK 6", "停电时房间一片黑暗我们点了蜡烛。", "Tíngdiàn shí fángjiān yípiàn hēi'àn wǒmen diǎnle làzhú", "Saat mati lampu kamar gelap gulita, kami menyalakan lilin.", hskLevel = 6),
                        Word("w254_20", "吞", "tūn", "menelan", "Kosakata HSK 6", "停电时房间一片黑暗我们点了蜡烛。", "Tíngdiàn shí fángjiān yípiàn hēi'àn wǒmen diǎnle làzhú", "Saat mati lampu kamar gelap gulita, kami menyalakan lilin.", hskLevel = 6)
                    ),
                    exercises = bab254Stage7Part1Exercises,
                    exercisesPart1 = bab254Stage7Part1Exercises,
                    exercisesPart2 = bab254Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_255",
            unitNumber = 255,
            title = "Media Berita, Opini Publik, Sensor & Komunikasi Massa",
            subtitle = "Media Baru, Multimedia & Penyiar Live, Koran & Majalah, Menyiarkan & Menerbitkan, Pengumuman, Publik & Forum, Masyarakat, Massa & Umum",
            bannerTitle = "Media Berita, Opini Publik, Sensor & Komunikasi Massa",
            emoji = "",
            level = "Level 255 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u255_n1", "Media Baru, Multimedia & Penyiar Live", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u255_l1"),
                PathNode("u255_n2", "Koran & Majalah, Menyiarkan & Menerbitkan", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u255_l2"),
                PathNode("u255_n3", "Pengumuman, Publik & Forum", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u255_l3"),
                PathNode("u255_n4", "Masyarakat, Massa & Umum", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u255_l4"),
                PathNode("u255_n5", "Berkembang Pesat, Mendesak & Menunda", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u255_l5"),
                PathNode("u255_n6", "Imbalan, Patuh & Campur Aduk", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u255_l6"),
                PathNode("u255_n7", "Teko & Menjepit", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u255_l7"),
                PathNode("u255_n8", "Kuis Cerita Bab 255", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u255_l1"),
                PathNode("u255_n9", "Review & Checkpoint Bab 255", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u255_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u255_l1",
                    title = "Media Baru, Multimedia & Penyiar Live",
                    subtitle = "Kosakata 新媒体, 多媒体, 主播",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 新媒体, 多媒体, 主播.",
                    newWords = listOf(
                        Word("w255_1", "新媒体", "xīnméitǐ", "media baru / digital", "Kosakata HSK 6", "大学毕业后她从事新媒体内容运营。", "Dàxué bìyè hòu tā cóngshì xīnméitǐ nèiróng yùnyíng", "Setelah lulus kuliah, dia bekerja di bidang konten media baru.", hskLevel = 6),
                        Word("w255_2", "多媒体", "duōméitǐ", "multimedia", "Kosakata HSK 6", "大学毕业后她从事新媒体内容运营。", "Dàxué bìyè hòu tā cóngshì xīnméitǐ nèiróng yùnyíng", "Setelah lulus kuliah, dia bekerja di bidang konten media baru.", hskLevel = 6),
                        Word("w255_3", "主播", "zhǔbō", "penyiar / host live", "Kosakata HSK 6", "大学毕业后她从事新媒体内容运营。", "Dàxué bìyè hòu tā cóngshì xīnméitǐ nèiróng yùnyíng", "Setelah lulus kuliah, dia bekerja di bidang konten media baru.", hskLevel = 6)
                    ),
                    exercises = bab255Stage1Part1Exercises,
                    exercisesPart1 = bab255Stage1Part1Exercises,
                    exercisesPart2 = bab255Stage1Part2Exercises
                ),
                Lesson(
                    id = "u255_l2",
                    title = "Koran & Majalah, Menyiarkan & Menerbitkan",
                    subtitle = "Kosakata 报刊, 播, 发行",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 报刊, 播, 发行.",
                    newWords = listOf(
                        Word("w255_4", "报刊", "bàokān", "koran dan majalah", "Kosakata HSK 6", "爷爷每天早上都去图书馆翻阅报刊。", "Yéye měitiān zǎoshang dōu qù túshūguǎn fānyuè bàokān", "Kakek setiap pagi pergi ke perpustakaan membaca koran dan majalah.", hskLevel = 6),
                        Word("w255_5", "播", "bō", "menyiarkan / memutar", "Kosakata HSK 6", "爷爷每天早上都去图书馆翻阅报刊。", "Yéye měitiān zǎoshang dōu qù túshūguǎn fānyuè bàokān", "Kakek setiap pagi pergi ke perpustakaan membaca koran dan majalah.", hskLevel = 6),
                        Word("w255_6", "发行", "fāxíng", "menerbitkan / merilis", "Kosakata HSK 6", "爷爷每天早上都去图书馆翻阅报刊。", "Yéye měitiān zǎoshang dōu qù túshūguǎn fānyuè bàokān", "Kakek setiap pagi pergi ke perpustakaan membaca koran dan majalah.", hskLevel = 6)
                    ),
                    exercises = bab255Stage2Part1Exercises,
                    exercisesPart1 = bab255Stage2Part1Exercises,
                    exercisesPart2 = bab255Stage2Part2Exercises
                ),
                Lesson(
                    id = "u255_l3",
                    title = "Pengumuman, Publik & Forum",
                    subtitle = "Kosakata 公告, 公众, 论坛",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 公告, 公众, 论坛.",
                    newWords = listOf(
                        Word("w255_7", "公告", "gōnggào", "pengumuman resmi", "Kosakata HSK 6", "小区电梯里贴了一张停水维修公告。", "Xiǎoqū diàntī lǐ tiēle yìzhāng tíngshuǐ wéixiū gōnggào", "Di lift apartemen ditempel pengumuman perbaikan air mati.", hskLevel = 6),
                        Word("w255_8", "公众", "gōngzhòng", "masyarakat umum / publik", "Kosakata HSK 6", "小区电梯里贴了一张停水维修公告。", "Xiǎoqū diàntī lǐ tiēle yìzhāng tíngshuǐ wéixiū gōnggào", "Di lift apartemen ditempel pengumuman perbaikan air mati.", hskLevel = 6),
                        Word("w255_9", "论坛", "lùntán", "forum diskusi", "Kosakata HSK 6", "小区电梯里贴了一张停水维修公告。", "Xiǎoqū diàntī lǐ tiēle yìzhāng tíngshuǐ wéixiū gōnggào", "Di lift apartemen ditempel pengumuman perbaikan air mati.", hskLevel = 6)
                    ),
                    exercises = bab255Stage3Part1Exercises,
                    exercisesPart1 = bab255Stage3Part1Exercises,
                    exercisesPart2 = bab255Stage3Part2Exercises
                ),
                Lesson(
                    id = "u255_l4",
                    title = "Masyarakat, Massa & Umum",
                    subtitle = "Kosakata 民众, 群众, 公",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 民众, 群众, 公.",
                    newWords = listOf(
                        Word("w255_10", "民众", "mínzhòng", "rakyat / warga", "Kosakata HSK 6", "周末广场上聚集了很多散步的民众。", "Zhōumò guǎngchǎngshàng jùjí le hěnduō sànbù de mínzhòng", "Akhir pekan di alun-alun berkumpul banyak warga yang berjalan santai.", hskLevel = 6),
                        Word("w255_11", "群众", "qúnzhòng", "massa / masyarakat", "Kosakata HSK 6", "周末广场上聚集了很多散步的民众。", "Zhōumò guǎngchǎngshàng jùjí le hěnduō sànbù de mínzhòng", "Akhir pekan di alun-alun berkumpul banyak warga yang berjalan santai.", hskLevel = 6),
                        Word("w255_12", "公", "gōng", "publik / adil", "Kosakata HSK 6", "周末广场上聚集了很多散步的民众。", "Zhōumò guǎngchǎngshàng jùjí le hěnduō sànbù de mínzhòng", "Akhir pekan di alun-alun berkumpul banyak warga yang berjalan santai.", hskLevel = 6)
                    ),
                    exercises = bab255Stage4Part1Exercises,
                    exercisesPart1 = bab255Stage4Part1Exercises,
                    exercisesPart2 = bab255Stage4Part2Exercises
                ),
                Lesson(
                    id = "u255_l5",
                    title = "Berkembang Pesat, Mendesak & Menunda",
                    subtitle = "Kosakata 新兴, 迫切, 拖延",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 新兴, 迫切, 拖延.",
                    newWords = listOf(
                        Word("w255_13", "新兴", "xīnxīng", "baru berkembang / naik daun", "Kosakata HSK 6", "人工智能是当下发展最快的新兴行业。", "Réngōngzhìnéng shì dāngxià fāzhǎn zuìkuài de xīnxīng hángyè", "Kecerdasan buatan adalah industri baru berkembang tercepat saat ini.", hskLevel = 6),
                        Word("w255_14", "迫切", "pòqiè", "mendesak / sangat ingin", "Kosakata HSK 6", "人工智能是当下发展最快的新兴行业。", "Réngōngzhìnéng shì dāngxià fāzhǎn zuìkuài de xīnxīng hángyè", "Kecerdasan buatan adalah industri baru berkembang tercepat saat ini.", hskLevel = 6),
                        Word("w255_15", "拖延", "tuōyán", "menunda-nunda", "Kosakata HSK 6", "人工智能是当下发展最快的新兴行业。", "Réngōngzhìnéng shì dāngxià fāzhǎn zuìkuài de xīnxīng hángyè", "Kecerdasan buatan adalah industri baru berkembang tercepat saat ini.", hskLevel = 6)
                    ),
                    exercises = bab255Stage5Part1Exercises,
                    exercisesPart1 = bab255Stage5Part1Exercises,
                    exercisesPart2 = bab255Stage5Part2Exercises
                ),
                Lesson(
                    id = "u255_l6",
                    title = "Imbalan, Patuh & Campur Aduk",
                    subtitle = "Kosakata 回报, 听话, 杂",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 回报, 听话, 杂.",
                    newWords = listOf(
                        Word("w255_16", "回报", "huíbào", "balasan / imbalan", "Kosakata HSK 6", "只要踏实付出努力总会有回报的。", "Zhǐyào tāshi fùchū nǔlì zǒnghuì yǒu huíbào de", "Asal berusaha dengan tekun, pasti akan ada hasilnya.", hskLevel = 6),
                        Word("w255_17", "听话", "tīnghuà", "patuh / penurut", "Kosakata HSK 6", "只要踏实付出努力总会有回报的。", "Zhǐyào tāshi fùchū nǔlì zǒnghuì yǒu huíbào de", "Asal berusaha dengan tekun, pasti akan ada hasilnya.", hskLevel = 6),
                        Word("w255_18", "杂", "zá", "bercampur / beragam", "Kosakata HSK 6", "只要踏实付出努力总会有回报的。", "Zhǐyào tāshi fùchū nǔlì zǒnghuì yǒu huíbào de", "Asal berusaha dengan tekun, pasti akan ada hasilnya.", hskLevel = 6)
                    ),
                    exercises = bab255Stage6Part1Exercises,
                    exercisesPart1 = bab255Stage6Part1Exercises,
                    exercisesPart2 = bab255Stage6Part2Exercises
                ),
                Lesson(
                    id = "u255_l7",
                    title = "Teko & Menjepit",
                    subtitle = "Kosakata 壶, 夹",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 壶, 夹.",
                    newWords = listOf(
                        Word("w255_19", "壶", "hú", "teko / ketel", "Kosakata HSK 6", "请帮我沏一壶热的乌龙茶吧。", "Qǐngbāng wǒ qī yì hú rède wūlóngchá ba", "Tolong bantu seduhkan seteko teh oolong panas.", hskLevel = 6),
                        Word("w255_20", "夹", "jiā", "menjepit / mengambil dengan sumpit", "Kosakata HSK 6", "请帮我沏一壶热的乌龙茶吧。", "Qǐngbāng wǒ qī yì hú rède wūlóngchá ba", "Tolong bantu seduhkan seteko teh oolong panas.", hskLevel = 6)
                    ),
                    exercises = bab255Stage7Part1Exercises,
                    exercisesPart1 = bab255Stage7Part1Exercises,
                    exercisesPart2 = bab255Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_256",
            unitNumber = 256,
            title = "Pendidikan Tinggi, Akademisi, Gelar & Keilmuan",
            subtitle = "Gelar, Pembimbing & Lanjut Studi, Dasar, Lanjutan & Pengantar, Bimbingan, Diskusi Ilmiah & Maestro, Membangun, Populer & Posisi Kerja",
            bannerTitle = "Pendidikan Tinggi, Akademisi, Gelar & Keilmuan",
            emoji = "",
            level = "Level 256 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u256_n1", "Gelar, Pembimbing & Lanjut Studi", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u256_l1"),
                PathNode("u256_n2", "Dasar, Lanjutan & Pengantar", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u256_l2"),
                PathNode("u256_n3", "Bimbingan, Diskusi Ilmiah & Maestro", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u256_l3"),
                PathNode("u256_n4", "Membangun, Populer & Posisi Kerja", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u256_l4"),
                PathNode("u256_n5", "Mengembalikan, Selisih & Tagihan", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u256_l5"),
                PathNode("u256_n6", "Guru/Suhu, Desain Gaya & Larut Malam", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u256_l6"),
                PathNode("u256_n7", "Kuntum Bunga & Menggali", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u256_l7"),
                PathNode("u256_n8", "Kuis Cerita Bab 256", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u256_l1"),
                PathNode("u256_n9", "Review & Checkpoint Bab 256", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u256_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u256_l1",
                    title = "Gelar, Pembimbing & Lanjut Studi",
                    subtitle = "Kosakata 学位, 导师, 升学",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 学位, 导师, 升学.",
                    newWords = listOf(
                        Word("w256_1", "学位", "xuéwèi", "gelar akademik", "Kosakata HSK 6", "姐姐明年夏天就拿到硕士学位了。", "Jiějie míngnián xiàtiān jiù nádào shuòshì xuéwèi le", "Musim panas tahun depan kakak sudah meraih gelar magister.", hskLevel = 6),
                        Word("w256_2", "导师", "dǎoshī", "dosen pembimbing", "Kosakata HSK 6", "姐姐明年夏天就拿到硕士学位了。", "Jiějie míngnián xiàtiān jiù nádào shuòshì xuéwèi le", "Musim panas tahun depan kakak sudah meraih gelar magister.", hskLevel = 6),
                        Word("w256_3", "升学", "shēngxué", "melanjutkan studi", "Kosakata HSK 6", "姐姐明年夏天就拿到硕士学位了。", "Jiějie míngnián xiàtiān jiù nádào shuòshì xuéwèi le", "Musim panas tahun depan kakak sudah meraih gelar magister.", hskLevel = 6)
                    ),
                    exercises = bab256Stage1Part1Exercises,
                    exercisesPart1 = bab256Stage1Part1Exercises,
                    exercisesPart2 = bab256Stage1Part2Exercises
                ),
                Lesson(
                    id = "u256_l2",
                    title = "Dasar, Lanjutan & Pengantar",
                    subtitle = "Kosakata 初等, 高等, 入门",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 初等, 高等, 入门.",
                    newWords = listOf(
                        Word("w256_4", "初等", "chūděng", "tingkat dasar", "Kosakata HSK 6", "这本教材非常适合初等水平的学习者。", "Zhèběn jiàocái fēicháng shìhé chūděng shuǐpíng de xuéxízhě", "Buku ajar ini sangat cocok bagi pembelajar tingkat dasar.", hskLevel = 6),
                        Word("w256_5", "高等", "gāoděng", "tingkat tinggi / lanjut", "Kosakata HSK 6", "这本教材非常适合初等水平的学习者。", "Zhèběn jiàocái fēicháng shìhé chūděng shuǐpíng de xuéxízhě", "Buku ajar ini sangat cocok bagi pembelajar tingkat dasar.", hskLevel = 6),
                        Word("w256_6", "入门", "rùmén", "pengantar / dasar pemula", "Kosakata HSK 6", "这本教材非常适合初等水平的学习者。", "Zhèběn jiàocái fēicháng shìhé chūděng shuǐpíng de xuéxízhě", "Buku ajar ini sangat cocok bagi pembelajar tingkat dasar.", hskLevel = 6)
                    ),
                    exercises = bab256Stage2Part1Exercises,
                    exercisesPart1 = bab256Stage2Part1Exercises,
                    exercisesPart2 = bab256Stage2Part2Exercises
                ),
                Lesson(
                    id = "u256_l3",
                    title = "Bimbingan, Diskusi Ilmiah & Maestro",
                    subtitle = "Kosakata 辅导, 研讨, 大师",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 辅导, 研讨, 大师.",
                    newWords = listOf(
                        Word("w256_7", "辅导", "fǔdǎo", "membimbing / les", "Kosakata HSK 6", "晚上爸爸经常耐心地辅导弟弟做作业。", "Wǎnshang bàba jīngcháng nàixīnde fǔdǎo dìdi zuò zuòyè", "Malam hari Ayah sering sabar membimbing adik mengerjakan PR.", hskLevel = 6),
                        Word("w256_8", "研讨", "yántǎo", "berdiskusi ilmiah / seminar", "Kosakata HSK 6", "晚上爸爸经常耐心地辅导弟弟做作业。", "Wǎnshang bàba jīngcháng nàixīnde fǔdǎo dìdi zuò zuòyè", "Malam hari Ayah sering sabar membimbing adik mengerjakan PR.", hskLevel = 6),
                        Word("w256_9", "大师", "dàshī", "maestro / pakar besar", "Kosakata HSK 6", "晚上爸爸经常耐心地辅导弟弟做作业。", "Wǎnshang bàba jīngcháng nàixīnde fǔdǎo dìdi zuò zuòyè", "Malam hari Ayah sering sabar membimbing adik mengerjakan PR.", hskLevel = 6)
                    ),
                    exercises = bab256Stage3Part1Exercises,
                    exercisesPart1 = bab256Stage3Part1Exercises,
                    exercisesPart2 = bab256Stage3Part2Exercises
                ),
                Lesson(
                    id = "u256_l4",
                    title = "Membangun, Populer & Posisi Kerja",
                    subtitle = "Kosakata 打造, 热门, 职位",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 打造, 热门, 职位.",
                    newWords = listOf(
                        Word("w256_10", "打造", "dǎzào", "membangun / menciptakan", "Kosakata HSK 6", "团队齐心协力打造出了一款爆款应用。", "Tuánduì qíxīnxiélì dǎzào chūle yìkuǎn bàokuǎn yìngyòng", "Tim bekerja kompak membangun sebuah aplikasi yang sangat populer.", hskLevel = 6),
                        Word("w256_11", "热门", "rèmén", "populer / ramai diminati", "Kosakata HSK 6", "团队齐心协力打造出了一款爆款应用。", "Tuánduì qíxīnxiélì dǎzào chūle yìkuǎn bàokuǎn yìngyòng", "Tim bekerja kompak membangun sebuah aplikasi yang sangat populer.", hskLevel = 6),
                        Word("w256_12", "职位", "zhíwèi", "jabatan / lowongan posisi", "Kosakata HSK 6", "团队齐心协力打造出了一款爆款应用。", "Tuánduì qíxīnxiélì dǎzào chūle yìkuǎn bàokuǎn yìngyòng", "Tim bekerja kompak membangun sebuah aplikasi yang sangat populer.", hskLevel = 6)
                    ),
                    exercises = bab256Stage4Part1Exercises,
                    exercisesPart1 = bab256Stage4Part1Exercises,
                    exercisesPart2 = bab256Stage4Part2Exercises
                ),
                Lesson(
                    id = "u256_l5",
                    title = "Mengembalikan, Selisih & Tagihan",
                    subtitle = "Kosakata 归还, 出入, 账单",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 归还, 出入, 账单.",
                    newWords = listOf(
                        Word("w256_13", "归还", "guīhuán", "mengembalikan", "Kosakata HSK 6", "图书馆借的书请在一个月内按时归还。", "Túshūguǎn jiède shūqǐng zài yígèyuè nèi ànshí guīhuán", "Buku pinjaman perpustakaan mohon dikembalikan tepat waktu dalam sebulan.", hskLevel = 6),
                        Word("w256_14", "出入", "chūrù", "selisih / keluar masuk", "Kosakata HSK 6", "图书馆借的书请在一个月内按时归还。", "Túshūguǎn jiède shūqǐng zài yígèyuè nèi ànshí guīhuán", "Buku pinjaman perpustakaan mohon dikembalikan tepat waktu dalam sebulan.", hskLevel = 6),
                        Word("w256_15", "账单", "zhàngdān", "tagihan / bon", "Kosakata HSK 6", "图书馆借的书请在一个月内按时归还。", "Túshūguǎn jiède shūqǐng zài yígèyuè nèi ànshí guīhuán", "Buku pinjaman perpustakaan mohon dikembalikan tepat waktu dalam sebulan.", hskLevel = 6)
                    ),
                    exercises = bab256Stage5Part1Exercises,
                    exercisesPart1 = bab256Stage5Part1Exercises,
                    exercisesPart2 = bab256Stage5Part2Exercises
                ),
                Lesson(
                    id = "u256_l6",
                    title = "Guru/Suhu, Desain Gaya & Larut Malam",
                    subtitle = "Kosakata 师父, 造型, 深夜",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 师父, 造型, 深夜.",
                    newWords = listOf(
                        Word("w256_16", "师父", "shīfu", "guru seni/bela diri / suhu", "Kosakata HSK 6", "他跟着师父学了五年传统木雕手艺。", "Tā gēnzhe shīfu xuéle wǔnián chuántǒng mùdiāo shǒuyì", "Dia belajar kerajinan ukir kayu tradisional lima tahun dari gurunya.", hskLevel = 6),
                        Word("w256_17", "造型", "zàoxíng", "desain bentuk / gaya", "Kosakata HSK 6", "他跟着师父学了五年传统木雕手艺。", "Tā gēnzhe shīfu xuéle wǔnián chuántǒng mùdiāo shǒuyì", "Dia belajar kerajinan ukir kayu tradisional lima tahun dari gurunya.", hskLevel = 6),
                        Word("w256_18", "深夜", "shēnyè", "larut malam", "Kosakata HSK 6", "他跟着师父学了五年传统木雕手艺。", "Tā gēnzhe shīfu xuéle wǔnián chuántǒng mùdiāo shǒuyì", "Dia belajar kerajinan ukir kayu tradisional lima tahun dari gurunya.", hskLevel = 6)
                    ),
                    exercises = bab256Stage6Part1Exercises,
                    exercisesPart1 = bab256Stage6Part1Exercises,
                    exercisesPart2 = bab256Stage6Part2Exercises
                ),
                Lesson(
                    id = "u256_l7",
                    title = "Kuntum Bunga & Menggali",
                    subtitle = "Kosakata 花朵, 挖",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 花朵, 挖.",
                    newWords = listOf(
                        Word("w256_19", "花朵", "huāduǒ", "kuntum bunga", "Kosakata HSK 6", "春天来了公园里盛开着五颜六色的花朵。", "Chūntiān láile gōngyuán lǐ shèngkāi zhe wǔyánliùsède huāduǒ", "Musim semi tiba, di taman bermekaran bunga warna-warni.", hskLevel = 6),
                        Word("w256_20", "挖", "wā", "menggali", "Kosakata HSK 6", "春天来了公园里盛开着五颜六色的花朵。", "Chūntiān láile gōngyuán lǐ shèngkāi zhe wǔyánliùsède huāduǒ", "Musim semi tiba, di taman bermekaran bunga warna-warni.", hskLevel = 6)
                    ),
                    exercises = bab256Stage7Part1Exercises,
                    exercisesPart1 = bab256Stage7Part1Exercises,
                    exercisesPart2 = bab256Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_257",
            unitNumber = 257,
            title = "Sastra, Puisi, Novel, Naskah & Kritik Karya",
            subtitle = "Puisi Klasik, Sajak & Prosa, Naskah, Draf & Skenario, Karya Tulis, Literatur & Ilmu Pengetahuan, Sastra & Seni, Bernyanyi & Jilid",
            bannerTitle = "Sastra, Puisi, Novel, Naskah & Kritik Karya",
            emoji = "",
            level = "Level 257 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u257_n1", "Puisi Klasik, Sajak & Prosa", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u257_l1"),
                PathNode("u257_n2", "Naskah, Draf & Skenario", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u257_l2"),
                PathNode("u257_n3", "Karya Tulis, Literatur & Ilmu Pengetahuan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u257_l3"),
                PathNode("u257_n4", "Sastra & Seni, Bernyanyi & Jilid", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u257_l4"),
                PathNode("u257_n5", "Memberi Makna, Transisi & Signifikan", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u257_l5"),
                PathNode("u257_n6", "Kuota, Keliru & Meledak Viral", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u257_l6"),
                PathNode("u257_n7", "Kuning & Jarum", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u257_l7"),
                PathNode("u257_n8", "Kuis Cerita Bab 257", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u257_l1"),
                PathNode("u257_n9", "Review & Checkpoint Bab 257", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u257_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u257_l1",
                    title = "Puisi Klasik, Sajak & Prosa",
                    subtitle = "Kosakata 诗词, 诗歌, 散文",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 诗词, 诗歌, 散文.",
                    newWords = listOf(
                        Word("w257_1", "诗词", "shīcí", "puisi klasik", "Kosakata HSK 6", "妈妈从小就教我背诵古代诗词。", "Māma cóngxiǎo jiù jiāo wǒ bèisòng gǔdài shīcí", "Ibu sejak kecil mengajari saya menghafal puisi klasik.", hskLevel = 6),
                        Word("w257_2", "诗歌", "shīgē", "puisi / sajak", "Kosakata HSK 6", "妈妈从小就教我背诵古代诗词。", "Māma cóngxiǎo jiù jiāo wǒ bèisòng gǔdài shīcí", "Ibu sejak kecil mengajari saya menghafal puisi klasik.", hskLevel = 6),
                        Word("w257_3", "散文", "sǎnwén", "prosa / esai sastra", "Kosakata HSK 6", "妈妈从小就教我背诵古代诗词。", "Māma cóngxiǎo jiù jiāo wǒ bèisòng gǔdài shīcí", "Ibu sejak kecil mengajari saya menghafal puisi klasik.", hskLevel = 6)
                    ),
                    exercises = bab257Stage1Part1Exercises,
                    exercisesPart1 = bab257Stage1Part1Exercises,
                    exercisesPart2 = bab257Stage1Part2Exercises
                ),
                Lesson(
                    id = "u257_l2",
                    title = "Naskah, Draf & Skenario",
                    subtitle = "Kosakata 稿件, 稿子, 剧本",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 稿件, 稿子, 剧本.",
                    newWords = listOf(
                        Word("w257_4", "稿件", "gǎojiàn", "naskah artikel", "Kosakata HSK 6", "编辑正在仔细审阅作者寄来的稿件。", "Biānjí zhèngzài zǐxì shěnyuè zuòzhě jìláide gǎojiàn", "Editor sedang memeriksa naskah kiriman penulis dengan teliti.", hskLevel = 6),
                        Word("w257_5", "稿子", "gǎozi", "draf tulisan", "Kosakata HSK 6", "编辑正在仔细审阅作者寄来的稿件。", "Biānjí zhèngzài zǐxì shěnyuè zuòzhě jìláide gǎojiàn", "Editor sedang memeriksa naskah kiriman penulis dengan teliti.", hskLevel = 6),
                        Word("w257_6", "剧本", "jùběn", "naskah drama / skenario", "Kosakata HSK 6", "编辑正在仔细审阅作者寄来的稿件。", "Biānjí zhèngzài zǐxì shěnyuè zuòzhě jìláide gǎojiàn", "Editor sedang memeriksa naskah kiriman penulis dengan teliti.", hskLevel = 6)
                    ),
                    exercises = bab257Stage2Part1Exercises,
                    exercisesPart1 = bab257Stage2Part1Exercises,
                    exercisesPart2 = bab257Stage2Part2Exercises
                ),
                Lesson(
                    id = "u257_l3",
                    title = "Karya Tulis, Literatur & Ilmu Pengetahuan",
                    subtitle = "Kosakata 著作, 文献, 学问",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 著作, 文献, 学问.",
                    newWords = listOf(
                        Word("w257_7", "著作", "zhùzuò", "karya tulis / buku ilmiah", "Kosakata HSK 6", "这位老教授一生出版了多部学术著作。", "Zhèwèilǎo jiàoshòu yìshēng chūbǎn le duōbù xuéshù zhùzuò", "Profesor senior ini menerbitkan banyak karya tulis ilmiah sepanjang hidupnya.", hskLevel = 6),
                        Word("w257_8", "文献", "wénxiàn", "literatur / referensi", "Kosakata HSK 6", "这位老教授一生出版了多部学术著作。", "Zhèwèilǎo jiàoshòu yìshēng chūbǎn le duōbù xuéshù zhùzuò", "Profesor senior ini menerbitkan banyak karya tulis ilmiah sepanjang hidupnya.", hskLevel = 6),
                        Word("w257_9", "学问", "xuéwen", "ilmu pengetahuan", "Kosakata HSK 6", "这位老教授一生出版了多部学术著作。", "Zhèwèilǎo jiàoshòu yìshēng chūbǎn le duōbù xuéshù zhùzuò", "Profesor senior ini menerbitkan banyak karya tulis ilmiah sepanjang hidupnya.", hskLevel = 6)
                    ),
                    exercises = bab257Stage3Part1Exercises,
                    exercisesPart1 = bab257Stage3Part1Exercises,
                    exercisesPart2 = bab257Stage3Part2Exercises
                ),
                Lesson(
                    id = "u257_l4",
                    title = "Sastra & Seni, Bernyanyi & Jilid",
                    subtitle = "Kosakata 文艺, 歌唱, 卷",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 文艺, 歌唱, 卷.",
                    newWords = listOf(
                        Word("w257_10", "文艺", "wényì", "sastra dan seni", "Kosakata HSK 6", "周末街区里开了很多文艺风格的书店。", "Zhōumò jiēqū lǐ kāile hěnduō wényì fēnggéde shūdiàn", "Di kawasan itu buka banyak toko buku bergaya seni dan sastra.", hskLevel = 6),
                        Word("w257_11", "歌唱", "gēchàng", "bernyanyi", "Kosakata HSK 6", "周末街区里开了很多文艺风格的书店。", "Zhōumò jiēqū lǐ kāile hěnduō wényì fēnggéde shūdiàn", "Di kawasan itu buka banyak toko buku bergaya seni dan sastra.", hskLevel = 6),
                        Word("w257_12", "卷", "juàn", "jilid / volume buku", "Kosakata HSK 6", "周末街区里开了很多文艺风格的书店。", "Zhōumò jiēqū lǐ kāile hěnduō wényì fēnggéde shūdiàn", "Di kawasan itu buka banyak toko buku bergaya seni dan sastra.", hskLevel = 6)
                    ),
                    exercises = bab257Stage4Part1Exercises,
                    exercisesPart1 = bab257Stage4Part1Exercises,
                    exercisesPart2 = bab257Stage4Part2Exercises
                ),
                Lesson(
                    id = "u257_l5",
                    title = "Memberi Makna, Transisi & Signifikan",
                    subtitle = "Kosakata 赋予, 过渡, 显著",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 赋予, 过渡, 显著.",
                    newWords = listOf(
                        Word("w257_13", "赋予", "fùyǔ", "memberikan makna/peran", "Kosakata HSK 6", "设计师为这座老建筑赋予了新的生命。", "Shèjìshī wèi zhèzuò lǎojiànzhù fùyǔ le xīnde shēngmìng", "Desainer memberikan kehidupan baru bagi bangunan tua ini.", hskLevel = 6),
                        Word("w257_14", "过渡", "guòdù", "transisi / peralihan", "Kosakata HSK 6", "设计师为这座老建筑赋予了新的生命。", "Shèjìshī wèi zhèzuò lǎojiànzhù fùyǔ le xīnde shēngmìng", "Desainer memberikan kehidupan baru bagi bangunan tua ini.", hskLevel = 6),
                        Word("w257_15", "显著", "xiǎnzhù", "signifikan / mencolok", "Kosakata HSK 6", "设计师为这座老建筑赋予了新的生命。", "Shèjìshī wèi zhèzuò lǎojiànzhù fùyǔ le xīnde shēngmìng", "Desainer memberikan kehidupan baru bagi bangunan tua ini.", hskLevel = 6)
                    ),
                    exercises = bab257Stage5Part1Exercises,
                    exercisesPart1 = bab257Stage5Part1Exercises,
                    exercisesPart2 = bab257Stage5Part2Exercises
                ),
                Lesson(
                    id = "u257_l6",
                    title = "Kuota, Keliru & Meledak Viral",
                    subtitle = "Kosakata 名额, 误, 爆",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 名额, 误, 爆.",
                    newWords = listOf(
                        Word("w257_16", "名额", "míng'é", "kuota / jumlah tempat", "Kosakata HSK 6", "这次免费讲座名额有限请尽快报名。", "Zhècì miǎnfèi jiǎngzuò míng'é yǒuxiàn qǐng jǐnkuài bàomíng", "Kuota seminar gratis ini terbatas, silakan segera mendaftar.", hskLevel = 6),
                        Word("w257_17", "误", "wù", "keliru / ketinggalan", "Kosakata HSK 6", "这次免费讲座名额有限请尽快报名。", "Zhècì miǎnfèi jiǎngzuò míng'é yǒuxiàn qǐng jǐnkuài bàomíng", "Kuota seminar gratis ini terbatas, silakan segera mendaftar.", hskLevel = 6),
                        Word("w257_18", "爆", "bào", "meledak / viral penuh", "Kosakata HSK 6", "这次免费讲座名额有限请尽快报名。", "Zhècì miǎnfèi jiǎngzuò míng'é yǒuxiàn qǐng jǐnkuài bàomíng", "Kuota seminar gratis ini terbatas, silakan segera mendaftar.", hskLevel = 6)
                    ),
                    exercises = bab257Stage6Part1Exercises,
                    exercisesPart1 = bab257Stage6Part1Exercises,
                    exercisesPart2 = bab257Stage6Part2Exercises
                ),
                Lesson(
                    id = "u257_l7",
                    title = "Kuning & Jarum",
                    subtitle = "Kosakata 黄, 针",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 黄, 针.",
                    newWords = listOf(
                        Word("w257_19", "黄", "huáng", "kuning", "Kosakata HSK 6", "秋天到了银杏树叶全部变黄了。", "Qiūtiān dàole yínxìng shùyè quánbù biàn huáng le", "Musim gugur tiba, daun ginkgo semuanya berubah kuning.", hskLevel = 6),
                        Word("w257_20", "针", "zhēn", "jarum / suntikan", "Kosakata HSK 6", "秋天到了银杏树叶全部变黄了。", "Qiūtiān dàole yínxìng shùyè quánbù biàn huáng le", "Musim gugur tiba, daun ginkgo semuanya berubah kuning.", hskLevel = 6)
                    ),
                    exercises = bab257Stage7Part1Exercises,
                    exercisesPart1 = bab257Stage7Part1Exercises,
                    exercisesPart2 = bab257Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_258",
            unitNumber = 258,
            title = "Seni Rupa, Kaligrafi, Patung & Estetika Visual",
            subtitle = "Melukis, Komik & Kaligrafi, Kreativitas, Ikut Pameran & Estetis, Menggambarkan, Membentuk & Mendirikan, Visual, Pendengaran & Menulis",
            bannerTitle = "Seni Rupa, Kaligrafi, Patung & Estetika Visual",
            emoji = "",
            level = "Level 258 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u258_n1", "Melukis, Komik & Kaligrafi", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u258_l1"),
                PathNode("u258_n2", "Kreativitas, Ikut Pameran & Estetis", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u258_l2"),
                PathNode("u258_n3", "Menggambarkan, Membentuk & Mendirikan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u258_l3"),
                PathNode("u258_n4", "Visual, Pendengaran & Menulis", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u258_l4"),
                PathNode("u258_n5", "Buku-Buku, Suka Belajar & Saat Ini", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u258_l5"),
                PathNode("u258_n6", "Sejenak, Kaisar & Membenci", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u258_l6"),
                PathNode("u258_n7", "Cuci Muka/Gosok Gigi & Lemak", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u258_l7"),
                PathNode("u258_n8", "Kuis Cerita Bab 258", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u258_l1"),
                PathNode("u258_n9", "Review & Checkpoint Bab 258", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u258_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u258_l1",
                    title = "Melukis, Komik & Kaligrafi",
                    subtitle = "Kosakata 绘画, 漫画, 书画",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 绘画, 漫画, 书画.",
                    newWords = listOf(
                        Word("w258_1", "绘画", "huìhuà", "seni lukis / melukis", "Kosakata HSK 6", "妹妹从小就展现出极高的绘画天赋。", "Mèimei cóngxiǎo jiù zhǎnxiàn chū jígāode huìhuà tiānfù", "Adik perempuan sejak kecil menunjukkan bakat melukis yang tinggi.", hskLevel = 6),
                        Word("w258_2", "漫画", "mànhuà", "komik / kartun", "Kosakata HSK 6", "妹妹从小就展现出极高的绘画天赋。", "Mèimei cóngxiǎo jiù zhǎnxiàn chū jígāode huìhuà tiānfù", "Adik perempuan sejak kecil menunjukkan bakat melukis yang tinggi.", hskLevel = 6),
                        Word("w258_3", "书画", "shūhuà", "kaligrafi dan lukisan", "Kosakata HSK 6", "妹妹从小就展现出极高的绘画天赋。", "Mèimei cóngxiǎo jiù zhǎnxiàn chū jígāode huìhuà tiānfù", "Adik perempuan sejak kecil menunjukkan bakat melukis yang tinggi.", hskLevel = 6)
                    ),
                    exercises = bab258Stage1Part1Exercises,
                    exercisesPart1 = bab258Stage1Part1Exercises,
                    exercisesPart2 = bab258Stage1Part2Exercises
                ),
                Lesson(
                    id = "u258_l2",
                    title = "Kreativitas, Ikut Pameran & Estetis",
                    subtitle = "Kosakata 创意, 参展, 美观",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 创意, 参展, 美观.",
                    newWords = listOf(
                        Word("w258_4", "创意", "chuàngyì", "kreativitas / ide kreatif", "Kosakata HSK 6", "这个环保包装的设计创意真巧妙。", "Zhège huánbǎo bāozhuāng de shèjì chuàngyì zhēn qiǎomiào", "Ide kreatif desain kemasan ramah lingkungan ini sungguh cerdas.", hskLevel = 6),
                        Word("w258_5", "参展", "cānzhǎn", "ikut serta pameran", "Kosakata HSK 6", "这个环保包装的设计创意真巧妙。", "Zhège huánbǎo bāozhuāng de shèjì chuàngyì zhēn qiǎomiào", "Ide kreatif desain kemasan ramah lingkungan ini sungguh cerdas.", hskLevel = 6),
                        Word("w258_6", "美观", "měiguān", "indah dipandang / estetis", "Kosakata HSK 6", "这个环保包装的设计创意真巧妙。", "Zhège huánbǎo bāozhuāng de shèjì chuàngyì zhēn qiǎomiào", "Ide kreatif desain kemasan ramah lingkungan ini sungguh cerdas.", hskLevel = 6)
                    ),
                    exercises = bab258Stage2Part1Exercises,
                    exercisesPart1 = bab258Stage2Part1Exercises,
                    exercisesPart2 = bab258Stage2Part2Exercises
                ),
                Lesson(
                    id = "u258_l3",
                    title = "Menggambarkan, Membentuk & Mendirikan",
                    subtitle = "Kosakata 描绘, 塑造, 创立",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 描绘, 塑造, 创立.",
                    newWords = listOf(
                        Word("w258_7", "描绘", "miáohuì", "menggambarkan / melukiskan", "Kosakata HSK 6", "这幅画细腻地描绘了江南水乡的秋景。", "Zhèfúhuà xìnìde miáohuì le Jiāngnán shuǐxiāng de qiūjǐng", "Lukisan ini menggambarkan pemandangan musim gugur desa air Jiangnan dengan halus.", hskLevel = 6),
                        Word("w258_8", "塑造", "sùzào", "membentuk karakter", "Kosakata HSK 6", "这幅画细腻地描绘了江南水乡的秋景。", "Zhèfúhuà xìnìde miáohuì le Jiāngnán shuǐxiāng de qiūjǐng", "Lukisan ini menggambarkan pemandangan musim gugur desa air Jiangnan dengan halus.", hskLevel = 6),
                        Word("w258_9", "创立", "chuànglì", "mendirikan merek/lembaga", "Kosakata HSK 6", "这幅画细腻地描绘了江南水乡的秋景。", "Zhèfúhuà xìnìde miáohuì le Jiāngnán shuǐxiāng de qiūjǐng", "Lukisan ini menggambarkan pemandangan musim gugur desa air Jiangnan dengan halus.", hskLevel = 6)
                    ),
                    exercises = bab258Stage3Part1Exercises,
                    exercisesPart1 = bab258Stage3Part1Exercises,
                    exercisesPart2 = bab258Stage3Part2Exercises
                ),
                Lesson(
                    id = "u258_l4",
                    title = "Visual, Pendengaran & Menulis",
                    subtitle = "Kosakata 视觉, 听觉, 书写",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 视觉, 听觉, 书写.",
                    newWords = listOf(
                        Word("w258_10", "视觉", "shìjué", "indra penglihatan / visual", "Kosakata HSK 6", "这部科幻大片的视觉效果非常震撼。", "Zhèbù kēhuàn dàpiàn de shìjué xiàoguǒ fēicháng zhènhàn", "Efek visual film fiksi ilmiah ini sangat memukau.", hskLevel = 6),
                        Word("w258_11", "听觉", "tīngjué", "indra pendengaran", "Kosakata HSK 6", "这部科幻大片的视觉效果非常震撼。", "Zhèbù kēhuàn dàpiàn de shìjué xiàoguǒ fēicháng zhènhàn", "Efek visual film fiksi ilmiah ini sangat memukau.", hskLevel = 6),
                        Word("w258_12", "书写", "shūxiě", "menulis (aksara)", "Kosakata HSK 6", "这部科幻大片的视觉效果非常震撼。", "Zhèbù kēhuàn dàpiàn de shìjué xiàoguǒ fēicháng zhènhàn", "Efek visual film fiksi ilmiah ini sangat memukau.", hskLevel = 6)
                    ),
                    exercises = bab258Stage4Part1Exercises,
                    exercisesPart1 = bab258Stage4Part1Exercises,
                    exercisesPart2 = bab258Stage4Part2Exercises
                ),
                Lesson(
                    id = "u258_l5",
                    title = "Buku-Buku, Suka Belajar & Saat Ini",
                    subtitle = "Kosakata 书籍, 好学, 此刻",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 书籍, 好学, 此刻.",
                    newWords = listOf(
                        Word("w258_13", "书籍", "shūjí", "buku-buku", "Kosakata HSK 6", "阅读优秀书籍可以让内心更加充实。", "Yuèdú yōuxiù shūjí kěyǐ ràng nèixīn gèngjiā chōngshí", "Membaca buku-buku bermutu dapat membuat batin lebih kaya.", hskLevel = 6),
                        Word("w258_14", "好学", "hàoxué", "gemar belajar", "Kosakata HSK 6", "阅读优秀书籍可以让内心更加充实。", "Yuèdú yōuxiù shūjí kěyǐ ràng nèixīn gèngjiā chōngshí", "Membaca buku-buku bermutu dapat membuat batin lebih kaya.", hskLevel = 6),
                        Word("w258_15", "此刻", "cǐkè", "saat ini juga", "Kosakata HSK 6", "阅读优秀书籍可以让内心更加充实。", "Yuèdú yōuxiù shūjí kěyǐ ràng nèixīn gèngjiā chōngshí", "Membaca buku-buku bermutu dapat membuat batin lebih kaya.", hskLevel = 6)
                    ),
                    exercises = bab258Stage5Part1Exercises,
                    exercisesPart1 = bab258Stage5Part1Exercises,
                    exercisesPart2 = bab258Stage5Part2Exercises
                ),
                Lesson(
                    id = "u258_l6",
                    title = "Sejenak, Kaisar & Membenci",
                    subtitle = "Kosakata 片刻, 皇帝, 恨",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 片刻, 皇帝, 恨.",
                    newWords = listOf(
                        Word("w258_16", "片刻", "piànkè", "sejenak / sesaat", "Kosakata HSK 6", "请稍等片刻经理马上就过来见您。", "Qǐng shāoděng piànkè jīnglǐ mǎshàng jiù guòlái jiànnín", "Mohon tunggu sejenak, manajer segera datang menemui Anda.", hskLevel = 6),
                        Word("w258_17", "皇帝", "huángdì", "kaisar", "Kosakata HSK 6", "请稍等片刻经理马上就过来见您。", "Qǐng shāoděng piànkè jīnglǐ mǎshàng jiù guòlái jiànnín", "Mohon tunggu sejenak, manajer segera datang menemui Anda.", hskLevel = 6),
                        Word("w258_18", "恨", "hèn", "membenci / menyesali", "Kosakata HSK 6", "请稍等片刻经理马上就过来见您。", "Qǐng shāoděng piànkè jīnglǐ mǎshàng jiù guòlái jiànnín", "Mohon tunggu sejenak, manajer segera datang menemui Anda.", hskLevel = 6)
                    ),
                    exercises = bab258Stage6Part1Exercises,
                    exercisesPart1 = bab258Stage6Part1Exercises,
                    exercisesPart2 = bab258Stage6Part2Exercises
                ),
                Lesson(
                    id = "u258_l7",
                    title = "Cuci Muka/Gosok Gigi & Lemak",
                    subtitle = "Kosakata 洗漱, 脂肪",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 洗漱, 脂肪.",
                    newWords = listOf(
                        Word("w258_19", "洗漱", "xǐshù", "cuci muka dan gosok gigi", "Kosakata HSK 6", "我每天早上七点起床洗漱吃早饭。", "Wǒ měitiān zǎoshang qīdiǎn qǐchuáng xǐshù chī zǎofàn", "Saya setiap pagi pukul tujuh bangun, cuci muka gosok gigi, lalu sarapan.", hskLevel = 6),
                        Word("w258_20", "脂肪", "zhīfáng", "lemak", "Kosakata HSK 6", "我每天早上七点起床洗漱吃早饭。", "Wǒ měitiān zǎoshang qīdiǎn qǐchuáng xǐshù chī zǎofàn", "Saya setiap pagi pukul tujuh bangun, cuci muka gosok gigi, lalu sarapan.", hskLevel = 6)
                    ),
                    exercises = bab258Stage7Part1Exercises,
                    exercisesPart1 = bab258Stage7Part1Exercises,
                    exercisesPart2 = bab258Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_259",
            unitNumber = 259,
            title = "Musik, Teater, Tari, Film & Seni Pertunjukan",
            subtitle = "Berperan, Pemeran Utama & Naik Panggung, Opera Tradisional, Komposisi Musik & Tragedi, Gembira, Menginspirasi & Suka Menolong, Klub, Seluncur Es & Biliar",
            bannerTitle = "Musik, Teater, Tari, Film & Seni Pertunjukan",
            emoji = "",
            level = "Level 259 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u259_n1", "Berperan, Pemeran Utama & Naik Panggung", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u259_l1"),
                PathNode("u259_n2", "Opera Tradisional, Komposisi Musik & Tragedi", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u259_l2"),
                PathNode("u259_n3", "Gembira, Menginspirasi & Suka Menolong", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u259_l3"),
                PathNode("u259_n4", "Klub, Seluncur Es & Biliar", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u259_l4"),
                PathNode("u259_n5", "Tiba, Topan & Memburuk", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u259_l5"),
                PathNode("u259_n6", "Tanpa Terkecuali, Terpaksa & Merasa Kurang", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u259_l6"),
                PathNode("u259_n7", "Debu & Bayangan", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u259_l7"),
                PathNode("u259_n8", "Kuis Cerita Bab 259", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u259_l1"),
                PathNode("u259_n9", "Review & Checkpoint Bab 259", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u259_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u259_l1",
                    title = "Berperan, Pemeran Utama & Naik Panggung",
                    subtitle = "Kosakata 扮演, 主演, 上台",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 扮演, 主演, 上台.",
                    newWords = listOf(
                        Word("w259_1", "扮演", "bànyǎn", "memerankan tokoh", "Kosakata HSK 6", "她在这部话剧中扮演一位善良的老师。", "Tāzài zhèbù huàjù zhōng bànyǎn yíwèi shànliángde lǎoshī", "Dia memerankan seorang guru yang baik hati dalam drama ini.", hskLevel = 6),
                        Word("w259_2", "主演", "zhǔyǎn", "pemeran utama / membintangi", "Kosakata HSK 6", "她在这部话剧中扮演一位善良的老师。", "Tāzài zhèbù huàjù zhōng bànyǎn yíwèi shànliángde lǎoshī", "Dia memerankan seorang guru yang baik hati dalam drama ini.", hskLevel = 6),
                        Word("w259_3", "上台", "shàngtái", "naik ke atas panggung", "Kosakata HSK 6", "她在这部话剧中扮演一位善良的老师。", "Tāzài zhèbù huàjù zhōng bànyǎn yíwèi shànliángde lǎoshī", "Dia memerankan seorang guru yang baik hati dalam drama ini.", hskLevel = 6)
                    ),
                    exercises = bab259Stage1Part1Exercises,
                    exercisesPart1 = bab259Stage1Part1Exercises,
                    exercisesPart2 = bab259Stage1Part2Exercises
                ),
                Lesson(
                    id = "u259_l2",
                    title = "Opera Tradisional, Komposisi Musik & Tragedi",
                    subtitle = "Kosakata 戏曲, 乐曲, 悲剧",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 戏曲, 乐曲, 悲剧.",
                    newWords = listOf(
                        Word("w259_4", "戏曲", "xìqǔ", "opera tradisional Tiongkok", "Kosakata HSK 6", "奶奶非常喜欢在电视上看传统戏曲。", "Nǎinai fēicháng xǐhuan zài diànshì shàngkàn chuántǒng xìqǔ", "Nenek sangat suka menonton opera tradisional di televisi.", hskLevel = 6),
                        Word("w259_5", "乐曲", "yuèqǔ", "komposisi / alunan musik", "Kosakata HSK 6", "奶奶非常喜欢在电视上看传统戏曲。", "Nǎinai fēicháng xǐhuan zài diànshì shàngkàn chuántǒng xìqǔ", "Nenek sangat suka menonton opera tradisional di televisi.", hskLevel = 6),
                        Word("w259_6", "悲剧", "bēijù", "tragedi", "Kosakata HSK 6", "奶奶非常喜欢在电视上看传统戏曲。", "Nǎinai fēicháng xǐhuan zài diànshì shàngkàn chuántǒng xìqǔ", "Nenek sangat suka menonton opera tradisional di televisi.", hskLevel = 6)
                    ),
                    exercises = bab259Stage2Part1Exercises,
                    exercisesPart1 = bab259Stage2Part1Exercises,
                    exercisesPart2 = bab259Stage2Part2Exercises
                ),
                Lesson(
                    id = "u259_l3",
                    title = "Gembira, Menginspirasi & Suka Menolong",
                    subtitle = "Kosakata 欢乐, 鼓舞, 乐于",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 欢乐, 鼓舞, 乐于.",
                    newWords = listOf(
                        Word("w259_7", "欢乐", "huānlè", "riang gembira", "Kosakata HSK 6", "游乐园里到处充满了孩子们的欢乐笑声。", "Yóulèyuán lǐ dàochù chōngmǎn le háizimende huānlè xiàoshēng", "Di taman hiburan terdengar tawa riang anak-anak di mana-mana.", hskLevel = 6),
                        Word("w259_8", "鼓舞", "gǔwǔ", "menyemangati / menginspirasi", "Kosakata HSK 6", "游乐园里到处充满了孩子们的欢乐笑声。", "Yóulèyuán lǐ dàochù chōngmǎn le háizimende huānlè xiàoshēng", "Di taman hiburan terdengar tawa riang anak-anak di mana-mana.", hskLevel = 6),
                        Word("w259_9", "乐于", "lèyú", "senang hati / bersedia", "Kosakata HSK 6", "游乐园里到处充满了孩子们的欢乐笑声。", "Yóulèyuán lǐ dàochù chōngmǎn le háizimende huānlè xiàoshēng", "Di taman hiburan terdengar tawa riang anak-anak di mana-mana.", hskLevel = 6)
                    ),
                    exercises = bab259Stage3Part1Exercises,
                    exercisesPart1 = bab259Stage3Part1Exercises,
                    exercisesPart2 = bab259Stage3Part2Exercises
                ),
                Lesson(
                    id = "u259_l4",
                    title = "Klub, Seluncur Es & Biliar",
                    subtitle = "Kosakata 俱乐部, 滑冰, 台球",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 俱乐部, 滑冰, 台球.",
                    newWords = listOf(
                        Word("w259_10", "俱乐部", "jùlèbù", "klub / komunitas", "Kosakata HSK 6", "我加入了公司的羽毛球俱乐部每周打球。", "Wǒ jiārùle gōngsī de yǔmáoqiú jùlèbù měizhōu dǎqiú", "Saya bergabung dengan klub bulu tangkis kantor dan main tiap minggu.", hskLevel = 6),
                        Word("w259_11", "滑冰", "huábīng", "bermain seluncur es", "Kosakata HSK 6", "我加入了公司的羽毛球俱乐部每周打球。", "Wǒ jiārùle gōngsī de yǔmáoqiú jùlèbù měizhōu dǎqiú", "Saya bergabung dengan klub bulu tangkis kantor dan main tiap minggu.", hskLevel = 6),
                        Word("w259_12", "台球", "táiqiú", "biliar", "Kosakata HSK 6", "我加入了公司的羽毛球俱乐部每周打球。", "Wǒ jiārùle gōngsī de yǔmáoqiú jùlèbù měizhōu dǎqiú", "Saya bergabung dengan klub bulu tangkis kantor dan main tiap minggu.", hskLevel = 6)
                    ),
                    exercises = bab259Stage4Part1Exercises,
                    exercisesPart1 = bab259Stage4Part1Exercises,
                    exercisesPart2 = bab259Stage4Part2Exercises
                ),
                Lesson(
                    id = "u259_l5",
                    title = "Tiba, Topan & Memburuk",
                    subtitle = "Kosakata 抵达, 台风, 加剧",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 抵达, 台风, 加剧.",
                    newWords = listOf(
                        Word("w259_13", "抵达", "dǐdá", "tiba / sampai tujuan", "Kosakata HSK 6", "航班准点起飞预计下午三点抵达北京。", "Hángbān zhǔndiǎn qǐfēi yùjì xiàwǔ sāndiǎn dǐdá Běijīng", "Pesawat lepas landas tepat waktu, diperkirakan tiba di Beijing pukul tiga sore.", hskLevel = 6),
                        Word("w259_14", "台风", "táifēng", "angin topan", "Kosakata HSK 6", "航班准点起飞预计下午三点抵达北京。", "Hángbān zhǔndiǎn qǐfēi yùjì xiàwǔ sāndiǎn dǐdá Běijīng", "Pesawat lepas landas tepat waktu, diperkirakan tiba di Beijing pukul tiga sore.", hskLevel = 6),
                        Word("w259_15", "加剧", "jiājù", "semakin parah / meningkat", "Kosakata HSK 6", "航班准点起飞预计下午三点抵达北京。", "Hángbān zhǔndiǎn qǐfēi yùjì xiàwǔ sāndiǎn dǐdá Běijīng", "Pesawat lepas landas tepat waktu, diperkirakan tiba di Beijing pukul tiga sore.", hskLevel = 6)
                    ),
                    exercises = bab259Stage5Part1Exercises,
                    exercisesPart1 = bab259Stage5Part1Exercises,
                    exercisesPart2 = bab259Stage5Part2Exercises
                ),
                Lesson(
                    id = "u259_l6",
                    title = "Tanpa Terkecuali, Terpaksa & Merasa Kurang",
                    subtitle = "Kosakata 一律, 只得, 嫌",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 一律, 只得, 嫌.",
                    newWords = listOf(
                        Word("w259_16", "一律", "yílǜ", "semua sama / tanpa kecuali", "Kosakata HSK 6", "店庆期间全场图书一律八折优惠。", "Diànqìng qījiān quánchǎng túshū yílǜ bāzhé yōuhuì", "Selama ulang tahun toko, semua buku tanpa kecuali diskon dua puluh persen.", hskLevel = 6),
                        Word("w259_17", "只得", "zhǐdé", "terpaksa / hanya bisa", "Kosakata HSK 6", "店庆期间全场图书一律八折优惠。", "Diànqìng qījiān quánchǎng túshū yílǜ bāzhé yōuhuì", "Selama ulang tahun toko, semua buku tanpa kecuali diskon dua puluh persen.", hskLevel = 6),
                        Word("w259_18", "嫌", "xián", "merasa kurang / keberatan", "Kosakata HSK 6", "店庆期间全场图书一律八折优惠。", "Diànqìng qījiān quánchǎng túshū yílǜ bāzhé yōuhuì", "Selama ulang tahun toko, semua buku tanpa kecuali diskon dua puluh persen.", hskLevel = 6)
                    ),
                    exercises = bab259Stage6Part1Exercises,
                    exercisesPart1 = bab259Stage6Part1Exercises,
                    exercisesPart2 = bab259Stage6Part2Exercises
                ),
                Lesson(
                    id = "u259_l7",
                    title = "Debu & Bayangan",
                    subtitle = "Kosakata 灰尘, 影子",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 灰尘, 影子.",
                    newWords = listOf(
                        Word("w259_19", "灰尘", "huīchén", "debu", "Kosakata HSK 6", "书架很久没擦上面落了一层灰尘。", "Shūjià hěnjiǔ méi cā shàngmiàn luòle yìcéng huīchén", "Rak buku sudah lama tidak dilap, di atasnya tertutup selapis debu.", hskLevel = 6),
                        Word("w259_20", "影子", "yǐngzi", "bayangan", "Kosakata HSK 6", "书架很久没擦上面落了一层灰尘。", "Shūjià hěnjiǔ méi cā shàngmiàn luòle yìcéng huīchén", "Rak buku sudah lama tidak dilap, di atasnya tertutup selapis debu.", hskLevel = 6)
                    ),
                    exercises = bab259Stage7Part1Exercises,
                    exercisesPart1 = bab259Stage7Part1Exercises,
                    exercisesPart2 = bab259Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_260",
            unitNumber = 260,
            title = "Sejarah Peradaban, Arkeologi, Dinasti & Warisan",
            subtitle = "Peradaban, Artefak & Situs Bersejarah, Dinasti, Orang Zaman Dulu & Arkeologi, Reruntuhan, Jejak & Asal Muasal, Panjang Pendek, Panjang Umur & Sangat Lama",
            bannerTitle = "Sejarah Peradaban, Arkeologi, Dinasti & Warisan",
            emoji = "",
            level = "Level 260 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u260_n1", "Peradaban, Artefak & Situs Bersejarah", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u260_l1"),
                PathNode("u260_n2", "Dinasti, Orang Zaman Dulu & Arkeologi", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u260_l2"),
                PathNode("u260_n3", "Reruntuhan, Jejak & Asal Muasal", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u260_l3"),
                PathNode("u260_n4", "Panjang Pendek, Panjang Umur & Sangat Lama", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u260_l4"),
                PathNode("u260_n5", "Selama Bertahun-tahun, Menggantikan & Keahlian", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u260_l5"),
                PathNode("u260_n6", "Mewarisi Genetik, Penerangan & Pusat", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u260_l6"),
                PathNode("u260_n7", "Rasa Lapar & Beristirahat", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u260_l7"),
                PathNode("u260_n8", "Kuis Cerita Bab 260", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u260_l1"),
                PathNode("u260_n9", "Review & Checkpoint Bab 260", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u260_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u260_l1",
                    title = "Peradaban, Artefak & Situs Bersejarah",
                    subtitle = "Kosakata 文明, 文物, 古迹",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 文明, 文物, 古迹.",
                    newWords = listOf(
                        Word("w260_1", "文明", "wénmíng", "peradaban / beradab", "Kosakata HSK 6", "外出旅游时我们要做到文明游览。", "Wàichū lǚyóu shí wǒmen yào zuòdào wénmíng yóulǎn", "Saat berwisata, kita harus menjaga sikap berwisata yang beradab.", hskLevel = 6),
                        Word("w260_2", "文物", "wénwù", "benda cagar budaya / artefak", "Kosakata HSK 6", "外出旅游时我们要做到文明游览。", "Wàichū lǚyóu shí wǒmen yào zuòdào wénmíng yóulǎn", "Saat berwisata, kita harus menjaga sikap berwisata yang beradab.", hskLevel = 6),
                        Word("w260_3", "古迹", "gǔjì", "situs bersejarah", "Kosakata HSK 6", "外出旅游时我们要做到文明游览。", "Wàichū lǚyóu shí wǒmen yào zuòdào wénmíng yóulǎn", "Saat berwisata, kita harus menjaga sikap berwisata yang beradab.", hskLevel = 6)
                    ),
                    exercises = bab260Stage1Part1Exercises,
                    exercisesPart1 = bab260Stage1Part1Exercises,
                    exercisesPart2 = bab260Stage1Part2Exercises
                ),
                Lesson(
                    id = "u260_l2",
                    title = "Dinasti, Orang Zaman Dulu & Arkeologi",
                    subtitle = "Kosakata 朝代, 古人, 考古",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 朝代, 古人, 考古.",
                    newWords = listOf(
                        Word("w260_4", "朝代", "cháodài", "dinasti", "Kosakata HSK 6", "唐朝是中国历史上文化繁荣的朝代。", "Tángcháoshì Zhōngguó lìshǐ shàng wénhuà fánróng de cháodài", "Dinasti Tang adalah dinasti dengan budaya yang sangat makmur dalam sejarah Tiongkok.", hskLevel = 6),
                        Word("w260_5", "古人", "gǔrén", "orang zaman kuno", "Kosakata HSK 6", "唐朝是中国历史上文化繁荣的朝代。", "Tángcháoshì Zhōngguó lìshǐ shàng wénhuà fánróng de cháodài", "Dinasti Tang adalah dinasti dengan budaya yang sangat makmur dalam sejarah Tiongkok.", hskLevel = 6),
                        Word("w260_6", "考古", "kǎogǔ", "arkeologi", "Kosakata HSK 6", "唐朝是中国历史上文化繁荣的朝代。", "Tángcháoshì Zhōngguó lìshǐ shàng wénhuà fánróng de cháodài", "Dinasti Tang adalah dinasti dengan budaya yang sangat makmur dalam sejarah Tiongkok.", hskLevel = 6)
                    ),
                    exercises = bab260Stage2Part1Exercises,
                    exercisesPart1 = bab260Stage2Part1Exercises,
                    exercisesPart2 = bab260Stage2Part2Exercises
                ),
                Lesson(
                    id = "u260_l3",
                    title = "Reruntuhan, Jejak & Asal Muasal",
                    subtitle = "Kosakata 遗址, 痕迹, 由来",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 遗址, 痕迹, 由来.",
                    newWords = listOf(
                        Word("w260_7", "遗址", "yízhǐ", "situs reruntuhan kuno", "Kosakata HSK 6", "这处古城遗址见证了千年前的繁华。", "Zhèchù gǔchéng yízhǐ jiànzhèng le qiānniánqián de fánhuá", "Situs kota kuno ini menjadi saksi kejayaan seribu tahun lalu.", hskLevel = 6),
                        Word("w260_8", "痕迹", "hénjì", "jejak / bekas", "Kosakata HSK 6", "这处古城遗址见证了千年前的繁华。", "Zhèchù gǔchéng yízhǐ jiànzhèng le qiānniánqián de fánhuá", "Situs kota kuno ini menjadi saksi kejayaan seribu tahun lalu.", hskLevel = 6),
                        Word("w260_9", "由来", "yóulái", "asal mula / sejarah", "Kosakata HSK 6", "这处古城遗址见证了千年前的繁华。", "Zhèchù gǔchéng yízhǐ jiànzhèng le qiānniánqián de fánhuá", "Situs kota kuno ini menjadi saksi kejayaan seribu tahun lalu.", hskLevel = 6)
                    ),
                    exercises = bab260Stage3Part1Exercises,
                    exercisesPart1 = bab260Stage3Part1Exercises,
                    exercisesPart2 = bab260Stage3Part2Exercises
                ),
                Lesson(
                    id = "u260_l4",
                    title = "Panjang Pendek, Panjang Umur & Sangat Lama",
                    subtitle = "Kosakata 长短, 长寿, 漫长",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 长短, 长寿, 漫长.",
                    newWords = listOf(
                        Word("w260_10", "长短", "chángduǎn", "panjang pendeknya", "Kosakata HSK 6", "这条裤子的长短刚好不需要修改。", "Zhètiáo kùzi de chángduǎn gānghǎo bùxūyào xiūgǎi", "Panjang celana ini pas sekali, tidak perlu dipotong.", hskLevel = 6),
                        Word("w260_11", "长寿", "chángshòu", "panjang umur", "Kosakata HSK 6", "这条裤子的长短刚好不需要修改。", "Zhètiáo kùzi de chángduǎn gānghǎo bùxūyào xiūgǎi", "Panjang celana ini pas sekali, tidak perlu dipotong.", hskLevel = 6),
                        Word("w260_12", "漫长", "màncháng", "sangat panjang / lama", "Kosakata HSK 6", "这条裤子的长短刚好不需要修改。", "Zhètiáo kùzi de chángduǎn gānghǎo bùxūyào xiūgǎi", "Panjang celana ini pas sekali, tidak perlu dipotong.", hskLevel = 6)
                    ),
                    exercises = bab260Stage4Part1Exercises,
                    exercisesPart1 = bab260Stage4Part1Exercises,
                    exercisesPart2 = bab260Stage4Part2Exercises
                ),
                Lesson(
                    id = "u260_l5",
                    title = "Selama Bertahun-tahun, Menggantikan & Keahlian",
                    subtitle = "Kosakata 历年, 取代, 特长",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 历年, 取代, 特长.",
                    newWords = listOf(
                        Word("w260_13", "历年", "lìnián", "tahun-tahun sebelumnya", "Kosakata HSK 6", "考前多做历年真题能熟悉考试题型。", "Kǎoqián duōzuò lìnián zhēntí néng shúxī kǎoshì tíxíng", "Sebelum ujian, banyak berlatih soal tahun-tahun lalu membantu mengenali pola soal.", hskLevel = 6),
                        Word("w260_14", "取代", "qǔdài", "menggantikan", "Kosakata HSK 6", "考前多做历年真题能熟悉考试题型。", "Kǎoqián duōzuò lìnián zhēntí néng shúxī kǎoshì tíxíng", "Sebelum ujian, banyak berlatih soal tahun-tahun lalu membantu mengenali pola soal.", hskLevel = 6),
                        Word("w260_15", "特长", "tècháng", "bakat / keahlian khusus", "Kosakata HSK 6", "考前多做历年真题能熟悉考试题型。", "Kǎoqián duōzuò lìnián zhēntí néng shúxī kǎoshì tíxíng", "Sebelum ujian, banyak berlatih soal tahun-tahun lalu membantu mengenali pola soal.", hskLevel = 6)
                    ),
                    exercises = bab260Stage5Part1Exercises,
                    exercisesPart1 = bab260Stage5Part1Exercises,
                    exercisesPart2 = bab260Stage5Part2Exercises
                ),
                Lesson(
                    id = "u260_l6",
                    title = "Mewarisi Genetik, Penerangan & Pusat",
                    subtitle = "Kosakata 遗传, 照明, 中央",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 遗传, 照明, 中央.",
                    newWords = listOf(
                        Word("w260_16", "遗传", "yíchuán", "warisan genetik / menurun", "Kosakata HSK 6", "女儿卷卷的头发是遗传了妈妈。", "Nǚ'ér juǎnjuǎnde tóufa shì yíchuán le māma", "Rambut keriting putrinya adalah warisan genetik dari ibunya.", hskLevel = 6),
                        Word("w260_17", "照明", "zhàomíng", "penerangan / lampu", "Kosakata HSK 6", "女儿卷卷的头发是遗传了妈妈。", "Nǚ'ér juǎnjuǎnde tóufa shì yíchuán le māma", "Rambut keriting putrinya adalah warisan genetik dari ibunya.", hskLevel = 6),
                        Word("w260_18", "中央", "zhōngyāng", "tengah / pusat", "Kosakata HSK 6", "女儿卷卷的头发是遗传了妈妈。", "Nǚ'ér juǎnjuǎnde tóufa shì yíchuán le māma", "Rambut keriting putrinya adalah warisan genetik dari ibunya.", hskLevel = 6)
                    ),
                    exercises = bab260Stage6Part1Exercises,
                    exercisesPart1 = bab260Stage6Part1Exercises,
                    exercisesPart2 = bab260Stage6Part2Exercises
                ),
                Lesson(
                    id = "u260_l7",
                    title = "Rasa Lapar & Beristirahat",
                    subtitle = "Kosakata 饥饿, 歇",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 饥饿, 歇.",
                    newWords = listOf(
                        Word("w260_19", "饥饿", "jī'è", "rasa lapar", "Kosakata HSK 6", "爬了半天山大家又累又感到饥饿。", "Pále bàntiān shān dàjiā yòulèi yòu gǎndào jī'è", "Mendaki gunung setengah hari, semua orang lelah dan merasa lapar.", hskLevel = 6),
                        Word("w260_20", "歇", "xiē", "beristirahat sejenak", "Kosakata HSK 6", "爬了半天山大家又累又感到饥饿。", "Pále bàntiān shān dàjiā yòulèi yòu gǎndào jī'è", "Mendaki gunung setengah hari, semua orang lelah dan merasa lapar.", hskLevel = 6)
                    ),
                    exercises = bab260Stage7Part1Exercises,
                    exercisesPart1 = bab260Stage7Part1Exercises,
                    exercisesPart2 = bab260Stage7Part2Exercises
                )
            )
        )
)

private fun buildHsk6Part2Chunk3(stories: List<Story>): List<UnitCourse> = listOf(
        UnitCourse(
            id = "unit_261",
            unitNumber = 261,
            title = "Filsafat, Pemikiran, Nilai & Pandangan Dunia",
            subtitle = "Konsep, Alur Pikir & Bayangan, Mengenang, Merindukan & Berkhayal, Jujur, Kebenaran & Dunia Luar, Perhimpunan, Peserta & Kegunaan",
            bannerTitle = "Filsafat, Pemikiran, Nilai & Pandangan Dunia",
            emoji = "",
            level = "Level 261 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u261_n1", "Konsep, Alur Pikir & Bayangan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u261_l1"),
                PathNode("u261_n2", "Mengenang, Merindukan & Berkhayal", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u261_l2"),
                PathNode("u261_n3", "Jujur, Kebenaran & Dunia Luar", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u261_l3"),
                PathNode("u261_n4", "Perhimpunan, Peserta & Kegunaan", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u261_l4"),
                PathNode("u261_n5", "Menunda Jadwal, Piket & Teliti Melayani", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u261_l5"),
                PathNode("u261_n6", "Harga Rumah, Main Ski & Meledak", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u261_l6"),
                PathNode("u261_n7", "Bahu & Bubur", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u261_l7"),
                PathNode("u261_n8", "Kuis Cerita Bab 261", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u261_l1"),
                PathNode("u261_n9", "Review & Checkpoint Bab 261", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u261_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u261_l1",
                    title = "Konsep, Alur Pikir & Bayangan",
                    subtitle = "Kosakata 理念, 思路, 设想",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 理念, 思路, 设想.",
                    newWords = listOf(
                        Word("w261_1", "理念", "lǐniàn", "konsep / prinsip", "Kosakata HSK 6", "这家餐厅坚持健康环保的经营理念。", "Zhèjiā cāntīng jiānchí jiànkāng huánbǎo de jīngyíng lǐniàn", "Restoran ini memegang prinsip usaha yang sehat dan ramah lingkungan.", hskLevel = 6),
                        Word("w261_2", "思路", "sīlù", "alur pemikiran", "Kosakata HSK 6", "这家餐厅坚持健康环保的经营理念。", "Zhèjiā cāntīng jiānchí jiànkāng huánbǎo de jīngyíng lǐniàn", "Restoran ini memegang prinsip usaha yang sehat dan ramah lingkungan.", hskLevel = 6),
                        Word("w261_3", "设想", "shèxiǎng", "membayangkan / gagasan", "Kosakata HSK 6", "这家餐厅坚持健康环保的经营理念。", "Zhèjiā cāntīng jiānchí jiànkāng huánbǎo de jīngyíng lǐniàn", "Restoran ini memegang prinsip usaha yang sehat dan ramah lingkungan.", hskLevel = 6)
                    ),
                    exercises = bab261Stage1Part1Exercises,
                    exercisesPart1 = bab261Stage1Part1Exercises,
                    exercisesPart2 = bab261Stage1Part2Exercises
                ),
                Lesson(
                    id = "u261_l2",
                    title = "Mengenang, Merindukan & Berkhayal",
                    subtitle = "Kosakata 怀念, 思念, 幻想",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 怀念, 思念, 幻想.",
                    newWords = listOf(
                        Word("w261_4", "怀念", "huáiniàn", "mengenang dengan rindu", "Kosakata HSK 6", "毕业多年我依然十分怀念大学时光。", "Bìyè duōnián wǒ yīrán shífēn huáiniàn dàxué shíguāng", "Bertahun-tahun setelah lulus, saya masih sangat mengenang masa kuliah.", hskLevel = 6),
                        Word("w261_5", "思念", "sīniàn", "merindukan", "Kosakata HSK 6", "毕业多年我依然十分怀念大学时光。", "Bìyè duōnián wǒ yīrán shífēn huáiniàn dàxué shíguāng", "Bertahun-tahun setelah lulus, saya masih sangat mengenang masa kuliah.", hskLevel = 6),
                        Word("w261_6", "幻想", "huànxiǎng", "berkhayal / fantasi", "Kosakata HSK 6", "毕业多年我依然十分怀念大学时光。", "Bìyè duōnián wǒ yīrán shífēn huáiniàn dàxué shíguāng", "Bertahun-tahun setelah lulus, saya masih sangat mengenang masa kuliah.", hskLevel = 6)
                    ),
                    exercises = bab261Stage2Part1Exercises,
                    exercisesPart1 = bab261Stage2Part1Exercises,
                    exercisesPart2 = bab261Stage2Part2Exercises
                ),
                Lesson(
                    id = "u261_l3",
                    title = "Jujur, Kebenaran & Dunia Luar",
                    subtitle = "Kosakata 实话, 真相, 外界",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 实话, 真相, 外界.",
                    newWords = listOf(
                        Word("w261_7", "实话", "shíhuà", "perkataan jujur", "Kosakata HSK 6", "说实话这道菜的味道真的非常不错。", "Shuō shíhuà zhèdào càide wèidào zhēnde fēicháng búcuò", "Jujur saja, rasa masakan ini benar-benar sangat enak.", hskLevel = 6),
                        Word("w261_8", "真相", "zhēnxiàng", "fakta sebenarnya", "Kosakata HSK 6", "说实话这道菜的味道真的非常不错。", "Shuō shíhuà zhèdào càide wèidào zhēnde fēicháng búcuò", "Jujur saja, rasa masakan ini benar-benar sangat enak.", hskLevel = 6),
                        Word("w261_9", "外界", "wàijiè", "dunia luar / pihak luar", "Kosakata HSK 6", "说实话这道菜的味道真的非常不错。", "Shuō shíhuà zhèdào càide wèidào zhēnde fēicháng búcuò", "Jujur saja, rasa masakan ini benar-benar sangat enak.", hskLevel = 6)
                    ),
                    exercises = bab261Stage3Part1Exercises,
                    exercisesPart1 = bab261Stage3Part1Exercises,
                    exercisesPart2 = bab261Stage3Part2Exercises
                ),
                Lesson(
                    id = "u261_l4",
                    title = "Perhimpunan, Peserta & Kegunaan",
                    subtitle = "Kosakata 学会, 学员, 用处",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 学会, 学员, 用处.",
                    newWords = listOf(
                        Word("w261_10", "学会", "xuéhuì", "himpunan ilmiah / menguasai", "Kosakata HSK 6", "培训班的学员们都在认真练习口语。", "Péixùnbān de xuéyuánmen dōu zài rènzhēn liànxí kǒuyǔ", "Para peserta kursus semuanya serius berlatih berbicara.", hskLevel = 6),
                        Word("w261_11", "学员", "xuéyuán", "peserta pelatihan", "Kosakata HSK 6", "培训班的学员们都在认真练习口语。", "Péixùnbān de xuéyuánmen dōu zài rènzhēn liànxí kǒuyǔ", "Para peserta kursus semuanya serius berlatih berbicara.", hskLevel = 6),
                        Word("w261_12", "用处", "yòngchù", "kegunaan / manfaat", "Kosakata HSK 6", "培训班的学员们都在认真练习口语。", "Péixùnbān de xuéyuánmen dōu zài rènzhēn liànxí kǒuyǔ", "Para peserta kursus semuanya serius berlatih berbicara.", hskLevel = 6)
                    ),
                    exercises = bab261Stage4Part1Exercises,
                    exercisesPart1 = bab261Stage4Part1Exercises,
                    exercisesPart2 = bab261Stage4Part2Exercises
                ),
                Lesson(
                    id = "u261_l5",
                    title = "Menunda Jadwal, Piket & Teliti Melayani",
                    subtitle = "Kosakata 延期, 值班, 周到",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 延期, 值班, 周到.",
                    newWords = listOf(
                        Word("w261_13", "延期", "yánqī", "ditunda / diperpanjang", "Kosakata HSK 6", "因为下大雨户外音乐节决定延期举行。", "Yīnwèi xiàdàyǔ hùwài yīnyuèjié juédìng yánqī jǔxíng", "Karena hujan deras, festival musik luar ruangan diputuskan ditunda.", hskLevel = 6),
                        Word("w261_14", "值班", "zhíbān", "bertugas piket / jaga", "Kosakata HSK 6", "因为下大雨户外音乐节决定延期举行。", "Yīnwèi xiàdàyǔ hùwài yīnyuèjié juédìng yánqī jǔxíng", "Karena hujan deras, festival musik luar ruangan diputuskan ditunda.", hskLevel = 6),
                        Word("w261_15", "周到", "zhōudào", "penuh perhatian / teliti", "Kosakata HSK 6", "因为下大雨户外音乐节决定延期举行。", "Yīnwèi xiàdàyǔ hùwài yīnyuèjié juédìng yánqī jǔxíng", "Karena hujan deras, festival musik luar ruangan diputuskan ditunda.", hskLevel = 6)
                    ),
                    exercises = bab261Stage5Part1Exercises,
                    exercisesPart1 = bab261Stage5Part1Exercises,
                    exercisesPart2 = bab261Stage5Part2Exercises
                ),
                Lesson(
                    id = "u261_l6",
                    title = "Harga Rumah, Main Ski & Meledak",
                    subtitle = "Kosakata 房价, 滑雪, 爆炸",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 房价, 滑雪, 爆炸.",
                    newWords = listOf(
                        Word("w261_16", "房价", "fángjià", "harga properti / rumah", "Kosakata HSK 6", "最近市区的房价趋于平稳没怎么涨。", "Zuìjìn shìqū de fángjià qūyú píngwěn méizěnme zhǎng", "Belakangan harga rumah di pusat kota cenderung stabil.", hskLevel = 6),
                        Word("w261_17", "滑雪", "huáxuě", "bermain ski", "Kosakata HSK 6", "最近市区的房价趋于平稳没怎么涨。", "Zuìjìn shìqū de fángjià qūyú píngwěn méizěnme zhǎng", "Belakangan harga rumah di pusat kota cenderung stabil.", hskLevel = 6),
                        Word("w261_18", "爆炸", "bàozhà", "meledak / ledakan", "Kosakata HSK 6", "最近市区的房价趋于平稳没怎么涨。", "Zuìjìn shìqū de fángjià qūyú píngwěn méizěnme zhǎng", "Belakangan harga rumah di pusat kota cenderung stabil.", hskLevel = 6)
                    ),
                    exercises = bab261Stage6Part1Exercises,
                    exercisesPart1 = bab261Stage6Part1Exercises,
                    exercisesPart2 = bab261Stage6Part2Exercises
                ),
                Lesson(
                    id = "u261_l7",
                    title = "Bahu & Bubur",
                    subtitle = "Kosakata 肩膀, 粥",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 肩膀, 粥.",
                    newWords = listOf(
                        Word("w261_19", "肩膀", "jiānbǎng", "bahu / pundak", "Kosakata HSK 6", "在电脑前坐久了站起来活动一下肩膀。", "Zài diànnǎo qián zuòjiǔle zhànqǐlái huódòng yíxià jiānbǎng", "Duduk lama di depan komputer, berdirilah gerakkan bahu sebentar.", hskLevel = 6),
                        Word("w261_20", "粥", "zhōu", "bubur", "Kosakata HSK 6", "在电脑前坐久了站起来活动一下肩膀。", "Zài diànnǎo qián zuòjiǔle zhànqǐlái huódòng yíxià jiānbǎng", "Duduk lama di depan komputer, berdirilah gerakkan bahu sebentar.", hskLevel = 6)
                    ),
                    exercises = bab261Stage7Part1Exercises,
                    exercisesPart1 = bab261Stage7Part1Exercises,
                    exercisesPart2 = bab261Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_262",
            unitNumber = 262,
            title = "Bahasa, Retorika, Wacana Formal & Gaya Penulisan",
            subtitle = "Bahasa Ibu, Tertulis & Pengantar Singkat, Tatap Muka, Dimensi & Berat Sebelah, Jernih, Jelas Tajam & Cerah, Menyapu, Mencuci & Alat Tulis",
            bannerTitle = "Bahasa, Retorika, Wacana Formal & Gaya Penulisan",
            emoji = "",
            level = "Level 262 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u262_n1", "Bahasa Ibu, Tertulis & Pengantar Singkat", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u262_l1"),
                PathNode("u262_n2", "Tatap Muka, Dimensi & Berat Sebelah", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u262_l2"),
                PathNode("u262_n3", "Jernih, Jelas Tajam & Cerah", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u262_l3"),
                PathNode("u262_n4", "Menyapu, Mencuci & Alat Tulis", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u262_l4"),
                PathNode("u262_n5", "Perumpamaan, Memanjang & Proporsi", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u262_l5"),
                PathNode("u262_n6", "Bersekolah, Sulit Berat & Wajah", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u262_l6"),
                PathNode("u262_n7", "Tepung Terigu & Batu Bata", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u262_l7"),
                PathNode("u262_n8", "Kuis Cerita Bab 262", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u262_l1"),
                PathNode("u262_n9", "Review & Checkpoint Bab 262", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u262_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u262_l1",
                    title = "Bahasa Ibu, Tertulis & Pengantar Singkat",
                    subtitle = "Kosakata 母语, 书面, 简介",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 母语, 书面, 简介.",
                    newWords = listOf(
                        Word("w262_1", "母语", "mǔyǔ", "bahasa ibu", "Kosakata HSK 6", "除了母语之外她还能流利讲两种外语。", "Chúle mǔyǔ zhīwài tāháinéng liúlì jiǎng liǎngzhǒng wàiyǔ", "Selain bahasa ibu, dia juga fasih berbicara dua bahasa asing.", hskLevel = 6),
                        Word("w262_2", "书面", "shūmiàn", "tertulis / ragam tulisan", "Kosakata HSK 6", "除了母语之外她还能流利讲两种外语。", "Chúle mǔyǔ zhīwài tāháinéng liúlì jiǎng liǎngzhǒng wàiyǔ", "Selain bahasa ibu, dia juga fasih berbicara dua bahasa asing.", hskLevel = 6),
                        Word("w262_3", "简介", "jiǎnjiè", "profil singkat / sinopsis", "Kosakata HSK 6", "除了母语之外她还能流利讲两种外语。", "Chúle mǔyǔ zhīwài tāháinéng liúlì jiǎng liǎngzhǒng wàiyǔ", "Selain bahasa ibu, dia juga fasih berbicara dua bahasa asing.", hskLevel = 6)
                    ),
                    exercises = bab262Stage1Part1Exercises,
                    exercisesPart1 = bab262Stage1Part1Exercises,
                    exercisesPart2 = bab262Stage1Part2Exercises
                ),
                Lesson(
                    id = "u262_l2",
                    title = "Tatap Muka, Dimensi & Berat Sebelah",
                    subtitle = "Kosakata 当面, 层面, 片面",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 当面, 层面, 片面.",
                    newWords = listOf(
                        Word("w262_4", "当面", "dāngmiàn", "secara langsung / tatap muka", "Kosakata HSK 6", "有重要的事情我们最好当面沟通清楚。", "Yǒu zhòngyàode shìqing wǒmen zuìhǎo dāngmiàn gōutōng qīngchu", "Untuk urusan penting, sebaiknya kita berkomunikasi langsung tatap muka.", hskLevel = 6),
                        Word("w262_5", "层面", "céngmiàn", "tingkatan / aspek", "Kosakata HSK 6", "有重要的事情我们最好当面沟通清楚。", "Yǒu zhòngyàode shìqing wǒmen zuìhǎo dāngmiàn gōutōng qīngchu", "Untuk urusan penting, sebaiknya kita berkomunikasi langsung tatap muka.", hskLevel = 6),
                        Word("w262_6", "片面", "piànmiàn", "berat sebelah / sepihak", "Kosakata HSK 6", "有重要的事情我们最好当面沟通清楚。", "Yǒu zhòngyàode shìqing wǒmen zuìhǎo dāngmiàn gōutōng qīngchu", "Untuk urusan penting, sebaiknya kita berkomunikasi langsung tatap muka.", hskLevel = 6)
                    ),
                    exercises = bab262Stage2Part1Exercises,
                    exercisesPart1 = bab262Stage2Part1Exercises,
                    exercisesPart2 = bab262Stage2Part2Exercises
                ),
                Lesson(
                    id = "u262_l3",
                    title = "Jernih, Jelas Tajam & Cerah",
                    subtitle = "Kosakata 清, 清晰, 晴朗",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 清, 清晰, 晴朗.",
                    newWords = listOf(
                        Word("w262_7", "清", "qīng", "jernih / jelas", "Kosakata HSK 6", "山间小溪的泉水非常清能看见小鱼。", "Shānjiān xiǎoxī de quánshuǐ fēicháng qīngnéng kànjiàn xiǎoyú", "Air mata air sungai gunung sangat jernih sampai ikan kecil terlihat.", hskLevel = 6),
                        Word("w262_8", "清晰", "qīngxī", "jelas dan tajam", "Kosakata HSK 6", "山间小溪的泉水非常清能看见小鱼。", "Shānjiān xiǎoxī de quánshuǐ fēicháng qīngnéng kànjiàn xiǎoyú", "Air mata air sungai gunung sangat jernih sampai ikan kecil terlihat.", hskLevel = 6),
                        Word("w262_9", "晴朗", "qínglǎng", "cerah berawan bersih", "Kosakata HSK 6", "山间小溪的泉水非常清能看见小鱼。", "Shānjiān xiǎoxī de quánshuǐ fēicháng qīngnéng kànjiàn xiǎoyú", "Air mata air sungai gunung sangat jernih sampai ikan kecil terlihat.", hskLevel = 6)
                    ),
                    exercises = bab262Stage3Part1Exercises,
                    exercisesPart1 = bab262Stage3Part1Exercises,
                    exercisesPart2 = bab262Stage3Part2Exercises
                ),
                Lesson(
                    id = "u262_l4",
                    title = "Menyapu, Mencuci & Alat Tulis",
                    subtitle = "Kosakata 清扫, 清洗, 文具",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 清扫, 清洗, 文具.",
                    newWords = listOf(
                        Word("w262_10", "清扫", "qīngsǎo", "menyapu / membersihkan", "Kosakata HSK 6", "每天清晨环卫工人都认真清扫街道。", "Měitiān qīngchén huánwèi gōngrén dōu rènzhēn qīngsǎo jiēdào", "Setiap subuh petugas kebersihan menyapu jalanan dengan teliti.", hskLevel = 6),
                        Word("w262_11", "清洗", "qīngxǐ", "mencuci bersih", "Kosakata HSK 6", "每天清晨环卫工人都认真清扫街道。", "Měitiān qīngchén huánwèi gōngrén dōu rènzhēn qīngsǎo jiēdào", "Setiap subuh petugas kebersihan menyapu jalanan dengan teliti.", hskLevel = 6),
                        Word("w262_12", "文具", "wénjù", "alat tulis", "Kosakata HSK 6", "每天清晨环卫工人都认真清扫街道。", "Měitiān qīngchén huánwèi gōngrén dōu rènzhēn qīngsǎo jiēdào", "Setiap subuh petugas kebersihan menyapu jalanan dengan teliti.", hskLevel = 6)
                    ),
                    exercises = bab262Stage4Part1Exercises,
                    exercisesPart1 = bab262Stage4Part1Exercises,
                    exercisesPart2 = bab262Stage4Part2Exercises
                ),
                Lesson(
                    id = "u262_l5",
                    title = "Perumpamaan, Memanjang & Proporsi",
                    subtitle = "Kosakata 比方, 延伸, 占比",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 比方, 延伸, 占比.",
                    newWords = listOf(
                        Word("w262_13", "比方", "bǐfang", "perumpamaan / contoh", "Kosakata HSK 6", "老师打了一个生动的比方解释这个原理。", "Lǎoshī dǎle yígè shēngdòngde bǐfang jiěshì zhège yuánlǐ", "Guru memberi perumpamaan yang hidup untuk menjelaskan prinsip ini.", hskLevel = 6),
                        Word("w262_14", "延伸", "yánshēn", "memanjang / meluas", "Kosakata HSK 6", "老师打了一个生动的比方解释这个原理。", "Lǎoshī dǎle yígè shēngdòngde bǐfang jiěshì zhège yuánlǐ", "Guru memberi perumpamaan yang hidup untuk menjelaskan prinsip ini.", hskLevel = 6),
                        Word("w262_15", "占比", "zhànbǐ", "persentase / proporsi", "Kosakata HSK 6", "老师打了一个生动的比方解释这个原理。", "Lǎoshī dǎle yígè shēngdòngde bǐfang jiěshì zhège yuánlǐ", "Guru memberi perumpamaan yang hidup untuk menjelaskan prinsip ini.", hskLevel = 6)
                    ),
                    exercises = bab262Stage5Part1Exercises,
                    exercisesPart1 = bab262Stage5Part1Exercises,
                    exercisesPart2 = bab262Stage5Part2Exercises
                ),
                Lesson(
                    id = "u262_l6",
                    title = "Bersekolah, Sulit Berat & Wajah",
                    subtitle = "Kosakata 念书, 艰难, 面部",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 念书, 艰难, 面部.",
                    newWords = listOf(
                        Word("w262_16", "念书", "niànshū", "bersekolah / belajar", "Kosakata HSK 6", "弟弟现在在外地上大学念书。", "Dìdi xiànzài zài wàidì shàng dàxué niànshū", "Adik laki-laki sekarang sedang kuliah di luar kota.", hskLevel = 6),
                        Word("w262_17", "艰难", "jiānnán", "berat dan sulit", "Kosakata HSK 6", "弟弟现在在外地上大学念书。", "Dìdi xiànzài zài wàidì shàng dàxué niànshū", "Adik laki-laki sekarang sedang kuliah di luar kota.", hskLevel = 6),
                        Word("w262_18", "面部", "miànbù", "bagian wajah", "Kosakata HSK 6", "弟弟现在在外地上大学念书。", "Dìdi xiànzài zài wàidì shàng dàxué niànshū", "Adik laki-laki sekarang sedang kuliah di luar kota.", hskLevel = 6)
                    ),
                    exercises = bab262Stage6Part1Exercises,
                    exercisesPart1 = bab262Stage6Part1Exercises,
                    exercisesPart2 = bab262Stage6Part2Exercises
                ),
                Lesson(
                    id = "u262_l7",
                    title = "Tepung Terigu & Batu Bata",
                    subtitle = "Kosakata 面粉, 砖",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 面粉, 砖.",
                    newWords = listOf(
                        Word("w262_19", "面粉", "miànfěn", "tepung terigu", "Kosakata HSK 6", "周末妈妈用面粉和鸡蛋做了香甜松饼。", "Zhōumò māmayòng miànfěn hé jīdàn zuòle xiāngtián sōngbǐng", "Akhir pekan Ibu membuat panekuk manis dari tepung terigu dan telur.", hskLevel = 6),
                        Word("w262_20", "砖", "zhuān", "batu bata", "Kosakata HSK 6", "周末妈妈用面粉和鸡蛋做了香甜松饼。", "Zhōumò māmayòng miànfěn hé jīdàn zuòle xiāngtián sōngbǐng", "Akhir pekan Ibu membuat panekuk manis dari tepung terigu dan telur.", hskLevel = 6)
                    ),
                    exercises = bab262Stage7Part1Exercises,
                    exercisesPart1 = bab262Stage7Part1Exercises,
                    exercisesPart2 = bab262Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_263",
            unitNumber = 263,
            title = "Arsitektur Klasik, Museum, Perpustakaan & Pariwisata Budaya",
            subtitle = "Klasik, Istana & Warisan Budaya, Berwisata, Perjalanan & Di Jalan, Pameran Besar, Membangun & Mendiskusikan, Menyederhanakan, Memperkuat & Mencari",
            bannerTitle = "Arsitektur Klasik, Museum, Perpustakaan & Pariwisata Budaya",
            emoji = "",
            level = "Level 263 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u263_n1", "Klasik, Istana & Warisan Budaya", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u263_l1"),
                PathNode("u263_n2", "Berwisata, Perjalanan & Di Jalan", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u263_l2"),
                PathNode("u263_n3", "Pameran Besar, Membangun & Mendiskusikan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u263_l3"),
                PathNode("u263_n4", "Menyederhanakan, Memperkuat & Mencari", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u263_l4"),
                PathNode("u263_n5", "Terpaksa, Bagaikan & Menempel", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u263_l5"),
                PathNode("u263_n6", "Lorong Gedung, Harta Benda & Mendayung", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u263_l6"),
                PathNode("u263_n7", "Pedang & Tanaman Ladang", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u263_l7"),
                PathNode("u263_n8", "Kuis Cerita Bab 263", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u263_l1"),
                PathNode("u263_n9", "Review & Checkpoint Bab 263", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u263_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u263_l1",
                    title = "Klasik, Istana & Warisan Budaya",
                    subtitle = "Kosakata 古典, 宫, 遗产",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 古典, 宫, 遗产.",
                    newWords = listOf(
                        Word("w263_1", "古典", "gǔdiǎn", "klasik", "Kosakata HSK 6", "周末我喜欢在家泡杯茶听古典音乐。", "Zhōumò wǒ xǐhuan zàijiā pàobēichá tīng gǔdiǎn yīnyuè", "Akhir pekan saya suka menyeduh teh dan mendengarkan musik klasik di rumah.", hskLevel = 6),
                        Word("w263_2", "宫", "gōng", "istana", "Kosakata HSK 6", "周末我喜欢在家泡杯茶听古典音乐。", "Zhōumò wǒ xǐhuan zàijiā pàobēichá tīng gǔdiǎn yīnyuè", "Akhir pekan saya suka menyeduh teh dan mendengarkan musik klasik di rumah.", hskLevel = 6),
                        Word("w263_3", "遗产", "yíchǎn", "warisan budaya", "Kosakata HSK 6", "周末我喜欢在家泡杯茶听古典音乐。", "Zhōumò wǒ xǐhuan zàijiā pàobēichá tīng gǔdiǎn yīnyuè", "Akhir pekan saya suka menyeduh teh dan mendengarkan musik klasik di rumah.", hskLevel = 6)
                    ),
                    exercises = bab263Stage1Part1Exercises,
                    exercisesPart1 = bab263Stage1Part1Exercises,
                    exercisesPart2 = bab263Stage1Part2Exercises
                ),
                Lesson(
                    id = "u263_l2",
                    title = "Berwisata, Perjalanan & Di Jalan",
                    subtitle = "Kosakata 出游, 旅程, 旅途",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 出游, 旅程, 旅途.",
                    newWords = listOf(
                        Word("w263_4", "出游", "chūyóu", "bepergian wisata", "Kosakata HSK 6", "春天暖和了全家人打算周末开车出游。", "Chūntiān nuǎnhuole quánjiārén dǎsuàn zhōumò kāichē chūyóu", "Musim semi sudah hangat, sekeluarga berencana jalan-jalan akhir pekan.", hskLevel = 6),
                        Word("w263_5", "旅程", "lǚchéng", "perjalanan wisata", "Kosakata HSK 6", "春天暖和了全家人打算周末开车出游。", "Chūntiān nuǎnhuole quánjiārén dǎsuàn zhōumò kāichē chūyóu", "Musim semi sudah hangat, sekeluarga berencana jalan-jalan akhir pekan.", hskLevel = 6),
                        Word("w263_6", "旅途", "lǚtú", "dalam perjalanan", "Kosakata HSK 6", "春天暖和了全家人打算周末开车出游。", "Chūntiān nuǎnhuole quánjiārén dǎsuàn zhōumò kāichē chūyóu", "Musim semi sudah hangat, sekeluarga berencana jalan-jalan akhir pekan.", hskLevel = 6)
                    ),
                    exercises = bab263Stage2Part1Exercises,
                    exercisesPart1 = bab263Stage2Part1Exercises,
                    exercisesPart2 = bab263Stage2Part2Exercises
                ),
                Lesson(
                    id = "u263_l3",
                    title = "Pameran Besar, Membangun & Mendiskusikan",
                    subtitle = "Kosakata 博览会, 创建, 探讨",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 博览会, 创建, 探讨.",
                    newWords = listOf(
                        Word("w263_7", "博览会", "bólǎnhuì", "ekspo / pameran besar", "Kosakata HSK 6", "今年的国际图书博览会吸引了许多读者。", "Jīnnián de guójì túshū bólǎnhuì xīyǐnle xǔduō dúzhě", "Pameran buku internasional tahun ini menarik sangat banyak pembaca.", hskLevel = 6),
                        Word("w263_8", "创建", "chuàngjiàn", "membangun / membuat", "Kosakata HSK 6", "今年的国际图书博览会吸引了许多读者。", "Jīnnián de guójì túshū bólǎnhuì xīyǐnle xǔduō dúzhě", "Pameran buku internasional tahun ini menarik sangat banyak pembaca.", hskLevel = 6),
                        Word("w263_9", "探讨", "tàntǎo", "membahas mendalam", "Kosakata HSK 6", "今年的国际图书博览会吸引了许多读者。", "Jīnnián de guójì túshū bólǎnhuì xīyǐnle xǔduō dúzhě", "Pameran buku internasional tahun ini menarik sangat banyak pembaca.", hskLevel = 6)
                    ),
                    exercises = bab263Stage3Part1Exercises,
                    exercisesPart1 = bab263Stage3Part1Exercises,
                    exercisesPart2 = bab263Stage3Part2Exercises
                ),
                Lesson(
                    id = "u263_l4",
                    title = "Menyederhanakan, Memperkuat & Mencari",
                    subtitle = "Kosakata 简化, 强化, 寻求",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 简化, 强化, 寻求.",
                    newWords = listOf(
                        Word("w263_10", "简化", "jiǎnhuà", "menyederhanakan", "Kosakata HSK 6", "办事流程简化以后群众省了很多时间。", "Bànshì liúchéng jiǎnhuà yǐhòu qúnzhòng shěngle hěnduō shíjiān", "Setelah prosedur disederhanakan, warga menghemat banyak waktu.", hskLevel = 6),
                        Word("w263_11", "强化", "qiánghuà", "memperkuat / mengintensifkan", "Kosakata HSK 6", "办事流程简化以后群众省了很多时间。", "Bànshì liúchéng jiǎnhuà yǐhòu qúnzhòng shěngle hěnduō shíjiān", "Setelah prosedur disederhanakan, warga menghemat banyak waktu.", hskLevel = 6),
                        Word("w263_12", "寻求", "xúnqiú", "mencari (solusi/bantuan)", "Kosakata HSK 6", "办事流程简化以后群众省了很多时间。", "Bànshì liúchéng jiǎnhuà yǐhòu qúnzhòng shěngle hěnduō shíjiān", "Setelah prosedur disederhanakan, warga menghemat banyak waktu.", hskLevel = 6)
                    ),
                    exercises = bab263Stage4Part1Exercises,
                    exercisesPart1 = bab263Stage4Part1Exercises,
                    exercisesPart2 = bab263Stage4Part2Exercises
                ),
                Lesson(
                    id = "u263_l5",
                    title = "Terpaksa, Bagaikan & Menempel",
                    subtitle = "Kosakata 被迫, 犹如, 粘贴",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 被迫, 犹如, 粘贴.",
                    newWords = listOf(
                        Word("w263_13", "被迫", "bèipò", "terpaksa", "Kosakata HSK 6", "由于大雾封路户外活动被迫临时取消。", "Yóuyú dàwù fēnglù hùwài huódòng bèipò línshí qǔxiāo", "Akibat kabut tebal menutup jalan, acara luar ruangan terpaksa dibatalkan.", hskLevel = 6),
                        Word("w263_14", "犹如", "yóurú", "bagaikan / seperti", "Kosakata HSK 6", "由于大雾封路户外活动被迫临时取消。", "Yóuyú dàwù fēnglù hùwài huódòng bèipò línshí qǔxiāo", "Akibat kabut tebal menutup jalan, acara luar ruangan terpaksa dibatalkan.", hskLevel = 6),
                        Word("w263_15", "粘贴", "zhāntiē", "menempel / paste", "Kosakata HSK 6", "由于大雾封路户外活动被迫临时取消。", "Yóuyú dàwù fēnglù hùwài huódòng bèipò línshí qǔxiāo", "Akibat kabut tebal menutup jalan, acara luar ruangan terpaksa dibatalkan.", hskLevel = 6)
                    ),
                    exercises = bab263Stage5Part1Exercises,
                    exercisesPart1 = bab263Stage5Part1Exercises,
                    exercisesPart2 = bab263Stage5Part2Exercises
                ),
                Lesson(
                    id = "u263_l6",
                    title = "Lorong Gedung, Harta Benda & Mendayung",
                    subtitle = "Kosakata 楼道, 财物, 划",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 楼道, 财物, 划.",
                    newWords = listOf(
                        Word("w263_16", "楼道", "lóudào", "lorong tangga gedung", "Kosakata HSK 6", "请保持公共楼道畅通不要堆放杂物。", "Qǐng bǎochí gōnggòng lóudào chàngtōng búyào duīfàng záwù", "Mohon jaga lorong gedung tetap lancar, jangan menumpuk barang.", hskLevel = 6),
                        Word("w263_17", "财物", "cáiwù", "barang berharga / harta", "Kosakata HSK 6", "请保持公共楼道畅通不要堆放杂物。", "Qǐng bǎochí gōnggòng lóudào chàngtōng búyào duīfàng záwù", "Mohon jaga lorong gedung tetap lancar, jangan menumpuk barang.", hskLevel = 6),
                        Word("w263_18", "划", "huá", "mendayung / menggesek", "Kosakata HSK 6", "请保持公共楼道畅通不要堆放杂物。", "Qǐng bǎochí gōnggòng lóudào chàngtōng búyào duīfàng záwù", "Mohon jaga lorong gedung tetap lancar, jangan menumpuk barang.", hskLevel = 6)
                    ),
                    exercises = bab263Stage6Part1Exercises,
                    exercisesPart1 = bab263Stage6Part1Exercises,
                    exercisesPart2 = bab263Stage6Part2Exercises
                ),
                Lesson(
                    id = "u263_l7",
                    title = "Pedang & Tanaman Ladang",
                    subtitle = "Kosakata 剑, 庄稼",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 剑, 庄稼.",
                    newWords = listOf(
                        Word("w263_19", "剑", "jiàn", "pedang", "Kosakata HSK 6", "每天清晨公园里有老人练习太极剑。", "Měitiān qīngchén gōngyuán lǐyǒu lǎorén liànxí tàijí jiàn", "Setiap pagi di taman ada lansia yang berlatih pedang tai chi.", hskLevel = 6),
                        Word("w263_20", "庄稼", "zhuāngjia", "tanaman pangan / ladang", "Kosakata HSK 6", "每天清晨公园里有老人练习太极剑。", "Měitiān qīngchén gōngyuán lǐyǒu lǎorén liànxí tàijí jiàn", "Setiap pagi di taman ada lansia yang berlatih pedang tai chi.", hskLevel = 6)
                    ),
                    exercises = bab263Stage7Part1Exercises,
                    exercisesPart1 = bab263Stage7Part1Exercises,
                    exercisesPart2 = bab263Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_264",
            unitNumber = 264,
            title = "Agama, Mitologi, Spiritualitas & Kearifan Timur",
            subtitle = "Jiwa, Keyakinan & Ajaib, Dongeng, Turun-Temurun & Dewa/Luar Biasa, Mengajarkan, Menjelaskan & Pelajaran Hidup, Dialek, Daerah & Mikrofon",
            bannerTitle = "Agama, Mitologi, Spiritualitas & Kearifan Timur",
            emoji = "",
            level = "Level 264 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u264_n1", "Jiwa, Keyakinan & Ajaib", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u264_l1"),
                PathNode("u264_n2", "Dongeng, Turun-Temurun & Dewa/Luar Biasa", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u264_l2"),
                PathNode("u264_n3", "Mengajarkan, Menjelaskan & Pelajaran Hidup", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u264_l3"),
                PathNode("u264_n4", "Dialek, Daerah & Mikrofon", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u264_l4"),
                PathNode("u264_n5", "Menengadah, Jejak Kaki & Menikah", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u264_l5"),
                PathNode("u264_n6", "Berlipat Ganda, Persegi & Pusing", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u264_l6"),
                PathNode("u264_n7", "Alkohol Medis & Warna Cokelat", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u264_l7"),
                PathNode("u264_n8", "Kuis Cerita Bab 264", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u264_l1"),
                PathNode("u264_n9", "Review & Checkpoint Bab 264", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u264_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u264_l1",
                    title = "Jiwa, Keyakinan & Ajaib",
                    subtitle = "Kosakata 心灵, 信念, 神奇",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 心灵, 信念, 神奇.",
                    newWords = listOf(
                        Word("w264_1", "心灵", "xīnlíng", "jiwa / batin", "Kosakata HSK 6", "阅读好书能够滋养心灵带来内心平静。", "Yuèdú hǎoshū nénggòu zīyǎng xīnlíng dàilái nèixīn píngjìng", "Membaca buku bermutu dapat menyegarkan jiwa dan memberi ketenangan.", hskLevel = 6),
                        Word("w264_2", "信念", "xìnniàn", "keyakinan teguh", "Kosakata HSK 6", "阅读好书能够滋养心灵带来内心平静。", "Yuèdú hǎoshū nénggòu zīyǎng xīnlíng dàilái nèixīn píngjìng", "Membaca buku bermutu dapat menyegarkan jiwa dan memberi ketenangan.", hskLevel = 6),
                        Word("w264_3", "神奇", "shénqí", "ajaib / menakjubkan", "Kosakata HSK 6", "阅读好书能够滋养心灵带来内心平静。", "Yuèdú hǎoshū nénggòu zīyǎng xīnlíng dàilái nèixīn píngjìng", "Membaca buku bermutu dapat menyegarkan jiwa dan memberi ketenangan.", hskLevel = 6)
                    ),
                    exercises = bab264Stage1Part1Exercises,
                    exercisesPart1 = bab264Stage1Part1Exercises,
                    exercisesPart2 = bab264Stage1Part2Exercises
                ),
                Lesson(
                    id = "u264_l2",
                    title = "Dongeng, Turun-Temurun & Dewa/Luar Biasa",
                    subtitle = "Kosakata 童话, 相传, 神",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 童话, 相传, 神.",
                    newWords = listOf(
                        Word("w264_4", "童话", "tónghuà", "cerita dongeng", "Kosakata HSK 6", "下雪后的小镇美得像童话世界一样。", "Xiàxuě hòude xiǎozhèn měide xiàng tónghuà shìjiè yíyàng", "Setelah turun salju, kota kecil itu indah seperti dunia dongeng.", hskLevel = 6),
                        Word("w264_5", "相传", "xiāngchuán", "menurut legenda turun-temurun", "Kosakata HSK 6", "下雪后的小镇美得像童话世界一样。", "Xiàxuě hòude xiǎozhèn měide xiàng tónghuà shìjiè yíyàng", "Setelah turun salju, kota kecil itu indah seperti dunia dongeng.", hskLevel = 6),
                        Word("w264_6", "神", "shén", "dewa / semangat / luar biasa", "Kosakata HSK 6", "下雪后的小镇美得像童话世界一样。", "Xiàxuě hòude xiǎozhèn měide xiàng tónghuà shìjiè yíyàng", "Setelah turun salju, kota kecil itu indah seperti dunia dongeng.", hskLevel = 6)
                    ),
                    exercises = bab264Stage2Part1Exercises,
                    exercisesPart1 = bab264Stage2Part1Exercises,
                    exercisesPart2 = bab264Stage2Part2Exercises
                ),
                Lesson(
                    id = "u264_l3",
                    title = "Mengajarkan, Menjelaskan & Pelajaran Hidup",
                    subtitle = "Kosakata 传授, 解说, 教训",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 传授, 解说, 教训.",
                    newWords = listOf(
                        Word("w264_7", "传授", "chuánshòu", "mewariskan ilmu / mengajarkan", "Kosakata HSK 6", "老师傅毫无保留地把手艺传授给徒弟。", "Lǎo shīfu háowúbǎoliú debǎ shǒuyì chuánshòu gěi túdì", "Pengrajin senior mengajarkan keahliannya kepada murid tanpa menyembunyikan apa pun.", hskLevel = 6),
                        Word("w264_8", "解说", "jiěshuō", "komentator / menjelaskan", "Kosakata HSK 6", "老师傅毫无保留地把手艺传授给徒弟。", "Lǎo shīfu háowúbǎoliú debǎ shǒuyì chuánshòu gěi túdì", "Pengrajin senior mengajarkan keahliannya kepada murid tanpa menyembunyikan apa pun.", hskLevel = 6),
                        Word("w264_9", "教训", "jiàoxùn", "pelajaran berharga", "Kosakata HSK 6", "老师傅毫无保留地把手艺传授给徒弟。", "Lǎo shīfu háowúbǎoliú debǎ shǒuyì chuánshòu gěi túdì", "Pengrajin senior mengajarkan keahliannya kepada murid tanpa menyembunyikan apa pun.", hskLevel = 6)
                    ),
                    exercises = bab264Stage3Part1Exercises,
                    exercisesPart1 = bab264Stage3Part1Exercises,
                    exercisesPart2 = bab264Stage3Part2Exercises
                ),
                Lesson(
                    id = "u264_l4",
                    title = "Dialek, Daerah & Mikrofon",
                    subtitle = "Kosakata 方言, 地方, 话筒",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 方言, 地方, 话筒.",
                    newWords = listOf(
                        Word("w264_10", "方言", "fāngyán", "bahasa daerah / dialek", "Kosakata HSK 6", "虽然各省方言不同但大家都说普通话。", "Suīrán gèshěng fāngyán bùtóng dàn dàjiādōu shuō Pǔtōnghuà", "Meski dialek tiap provinsi berbeda, semua berbicara bahasa Mandarin baku.", hskLevel = 6),
                        Word("w264_11", "地方", "dìfāng", "daerah / tempat", "Kosakata HSK 6", "虽然各省方言不同但大家都说普通话。", "Suīrán gèshěng fāngyán bùtóng dàn dàjiādōu shuō Pǔtōnghuà", "Meski dialek tiap provinsi berbeda, semua berbicara bahasa Mandarin baku.", hskLevel = 6),
                        Word("w264_12", "话筒", "huàtǒng", "mikrofon", "Kosakata HSK 6", "虽然各省方言不同但大家都说普通话。", "Suīrán gèshěng fāngyán bùtóng dàn dàjiādōu shuō Pǔtōnghuà", "Meski dialek tiap provinsi berbeda, semua berbicara bahasa Mandarin baku.", hskLevel = 6)
                    ),
                    exercises = bab264Stage4Part1Exercises,
                    exercisesPart1 = bab264Stage4Part1Exercises,
                    exercisesPart2 = bab264Stage4Part2Exercises
                ),
                Lesson(
                    id = "u264_l5",
                    title = "Menengadah, Jejak Kaki & Menikah",
                    subtitle = "Kosakata 仰, 脚印, 嫁",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 仰, 脚印, 嫁.",
                    newWords = listOf(
                        Word("w264_13", "仰", "yǎng", "menengadah / melihat ke atas", "Kosakata HSK 6", "夜晚我们躺在草地上仰望满天繁星。", "Yèwǎn wǒmen tǎngzài cǎodì shàngyǎng wàng mǎntiān fánxīng", "Malam hari kami berbaring di rumput menengadah memandang bintang.", hskLevel = 6),
                        Word("w264_14", "脚印", "jiǎoyìn", "jejak kaki", "Kosakata HSK 6", "夜晚我们躺在草地上仰望满天繁星。", "Yèwǎn wǒmen tǎngzài cǎodì shàngyǎng wàng mǎntiān fánxīng", "Malam hari kami berbaring di rumput menengadah memandang bintang.", hskLevel = 6),
                        Word("w264_15", "嫁", "jià", "menikah (bagi wanita)", "Kosakata HSK 6", "夜晚我们躺在草地上仰望满天繁星。", "Yèwǎn wǒmen tǎngzài cǎodì shàngyǎng wàng mǎntiān fánxīng", "Malam hari kami berbaring di rumput menengadah memandang bintang.", hskLevel = 6)
                    ),
                    exercises = bab264Stage5Part1Exercises,
                    exercisesPart1 = bab264Stage5Part1Exercises,
                    exercisesPart2 = bab264Stage5Part2Exercises
                ),
                Lesson(
                    id = "u264_l6",
                    title = "Berlipat Ganda, Persegi & Pusing",
                    subtitle = "Kosakata 倍增, 平方, 晕",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 倍增, 平方, 晕.",
                    newWords = listOf(
                        Word("w264_16", "倍增", "bèizēng", "meningkat berlipat ganda", "Kosakata HSK 6", "看到大家的支持我顿时信心倍增。", "Kàndào dàjiā de zhīchí wǒ dùnshí xìnxīn bèizēng", "Melihat dukungan semua orang, rasa percaya diri saya langsung berlipat ganda.", hskLevel = 6),
                        Word("w264_17", "平方", "píngfāng", "persegi / kuadrat", "Kosakata HSK 6", "看到大家的支持我顿时信心倍增。", "Kàndào dàjiā de zhīchí wǒ dùnshí xìnxīn bèizēng", "Melihat dukungan semua orang, rasa percaya diri saya langsung berlipat ganda.", hskLevel = 6),
                        Word("w264_18", "晕", "yūn", "pusing / pening", "Kosakata HSK 6", "看到大家的支持我顿时信心倍增。", "Kàndào dàjiā de zhīchí wǒ dùnshí xìnxīn bèizēng", "Melihat dukungan semua orang, rasa percaya diri saya langsung berlipat ganda.", hskLevel = 6)
                    ),
                    exercises = bab264Stage6Part1Exercises,
                    exercisesPart1 = bab264Stage6Part1Exercises,
                    exercisesPart2 = bab264Stage6Part2Exercises
                ),
                Lesson(
                    id = "u264_l7",
                    title = "Alkohol Medis & Warna Cokelat",
                    subtitle = "Kosakata 酒精, 棕色",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 酒精, 棕色.",
                    newWords = listOf(
                        Word("w264_19", "酒精", "jiǔjīng", "alkohol / antiseptik", "Kosakata HSK 6", "外出吃饭前用酒精湿巾擦擦手更卫生。", "Wàichū chīfàn qiányòng jiǔjīng shījīn cāca shǒugèng wèishēng", "Sebelum makan di luar, lap tangan dengan tisu alkohol agar lebih higienis.", hskLevel = 6),
                        Word("w264_20", "棕色", "zōngsè", "warna cokelat", "Kosakata HSK 6", "外出吃饭前用酒精湿巾擦擦手更卫生。", "Wàichū chīfàn qiányòng jiǔjīng shījīn cāca shǒugèng wèishēng", "Sebelum makan di luar, lap tangan dengan tisu alkohol agar lebih higienis.", hskLevel = 6)
                    ),
                    exercises = bab264Stage7Part1Exercises,
                    exercisesPart1 = bab264Stage7Part1Exercises,
                    exercisesPart2 = bab264Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_265",
            unitNumber = 265,
            title = "Pertukaran Budaya, Globalisasi & Identitas Bangsa",
            subtitle = "Mewariskan, Meneruskan & Mengambil Pelajaran, Beragam, Berpadu & Membaur, Berjanji, Sepakat Transaksi & Kelas Satu, Homestay, Koridor & Meneruskan Barang",
            bannerTitle = "Pertukaran Budaya, Globalisasi & Identitas Bangsa",
            emoji = "",
            level = "Level 265 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u265_n1", "Mewariskan, Meneruskan & Mengambil Pelajaran", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u265_l1"),
                PathNode("u265_n2", "Beragam, Berpadu & Membaur", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u265_l2"),
                PathNode("u265_n3", "Berjanji, Sepakat Transaksi & Kelas Satu", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u265_l3"),
                PathNode("u265_n4", "Homestay, Koridor & Meneruskan Barang", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u265_l4"),
                PathNode("u265_n5", "Alam Terbuka, Liar & Aliran Air", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u265_l5"),
                PathNode("u265_n6", "Jelas-Jelas, Bisbol & Yuanxiao", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u265_l6"),
                PathNode("u265_n7", "Tulang Leher & Mabuk Kendaraan", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u265_l7"),
                PathNode("u265_n8", "Kuis Cerita Bab 265", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u265_l1"),
                PathNode("u265_n9", "Review & Checkpoint Bab 265", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u265_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u265_l1",
                    title = "Mewariskan, Meneruskan & Mengambil Pelajaran",
                    subtitle = "Kosakata 传承, 继承, 借鉴",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 传承, 继承, 借鉴.",
                    newWords = listOf(
                        Word("w265_1", "传承", "chuánchéng", "melestarikan & meneruskan", "Kosakata HSK 6", "年轻一代正在用新方式传承传统文化。", "Niánqīng yídài zhèngzài yòngxīn fāngshì chuánchéng chuántǒng wénhuà", "Generasi muda sedang melestarikan budaya tradisional dengan cara baru.", hskLevel = 6),
                        Word("w265_2", "继承", "jìchéng", "mewarisi", "Kosakata HSK 6", "年轻一代正在用新方式传承传统文化。", "Niánqīng yídài zhèngzài yòngxīn fāngshì chuánchéng chuántǒng wénhuà", "Generasi muda sedang melestarikan budaya tradisional dengan cara baru.", hskLevel = 6),
                        Word("w265_3", "借鉴", "jièjiàn", "belajar dari pengalaman lain", "Kosakata HSK 6", "年轻一代正在用新方式传承传统文化。", "Niánqīng yídài zhèngzài yòngxīn fāngshì chuánchéng chuántǒng wénhuà", "Generasi muda sedang melestarikan budaya tradisional dengan cara baru.", hskLevel = 6)
                    ),
                    exercises = bab265Stage1Part1Exercises,
                    exercisesPart1 = bab265Stage1Part1Exercises,
                    exercisesPart2 = bab265Stage1Part2Exercises
                ),
                Lesson(
                    id = "u265_l2",
                    title = "Beragam, Berpadu & Membaur",
                    subtitle = "Kosakata 多元, 融合, 融入",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 多元, 融合, 融入.",
                    newWords = listOf(
                        Word("w265_4", "多元", "duōyuán", "beragam / multikultural", "Kosakata HSK 6", "这座国际化都市拥有非常多元的饮食文化。", "Zhèzuò guójìhuà dūshì yōngyǒu fēicháng duōyuánde yǐnshí wénhuà", "Kota internasional ini memiliki budaya kuliner yang sangat beragam.", hskLevel = 6),
                        Word("w265_5", "融合", "rónghé", "berpadu / melebur", "Kosakata HSK 6", "这座国际化都市拥有非常多元的饮食文化。", "Zhèzuò guójìhuà dūshì yōngyǒu fēicháng duōyuánde yǐnshí wénhuà", "Kota internasional ini memiliki budaya kuliner yang sangat beragam.", hskLevel = 6),
                        Word("w265_6", "融入", "róngrù", "berbaur / menyatu dengan", "Kosakata HSK 6", "这座国际化都市拥有非常多元的饮食文化。", "Zhèzuò guójìhuà dūshì yōngyǒu fēicháng duōyuánde yǐnshí wénhuà", "Kota internasional ini memiliki budaya kuliner yang sangat beragam.", hskLevel = 6)
                    ),
                    exercises = bab265Stage2Part1Exercises,
                    exercisesPart1 = bab265Stage2Part1Exercises,
                    exercisesPart2 = bab265Stage2Part2Exercises
                ),
                Lesson(
                    id = "u265_l3",
                    title = "Berjanji, Sepakat Transaksi & Kelas Satu",
                    subtitle = "Kosakata 承诺, 成交, 一流",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 承诺, 成交, 一流.",
                    newWords = listOf(
                        Word("w265_7", "承诺", "chéngnuò", "berjanji / komitmen", "Kosakata HSK 6", "既然对朋友做出了承诺就一定要做到。", "Jìrán duì péngyou zuòchūle chéngnuò jiù yídìngyào zuòdào", "Jika sudah berjanji kepada teman, harus benar-benar ditepati.", hskLevel = 6),
                        Word("w265_8", "成交", "chéngjiāo", "sepakat transaksi / deal", "Kosakata HSK 6", "既然对朋友做出了承诺就一定要做到。", "Jìrán duì péngyou zuòchūle chéngnuò jiù yídìngyào zuòdào", "Jika sudah berjanji kepada teman, harus benar-benar ditepati.", hskLevel = 6),
                        Word("w265_9", "一流", "yīliú", "kelas satu / terbaik", "Kosakata HSK 6", "既然对朋友做出了承诺就一定要做到。", "Jìrán duì péngyou zuòchūle chéngnuò jiù yídìngyào zuòdào", "Jika sudah berjanji kepada teman, harus benar-benar ditepati.", hskLevel = 6)
                    ),
                    exercises = bab265Stage3Part1Exercises,
                    exercisesPart1 = bab265Stage3Part1Exercises,
                    exercisesPart2 = bab265Stage3Part2Exercises
                ),
                Lesson(
                    id = "u265_l4",
                    title = "Homestay, Koridor & Meneruskan Barang",
                    subtitle = "Kosakata 民宿, 走廊, 转交",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 民宿, 走廊, 转交.",
                    newWords = listOf(
                        Word("w265_10", "民宿", "mínsù", "penginapan homestay", "Kosakata HSK 6", "去古镇旅游我更喜欢住温馨的民宿。", "Qù gǔzhèn lǚyóu wǒgèng xǐhuan zhù wēnxīnde mínsù", "Berwisata ke kota tua, saya lebih suka menginap di homestay yang hangat.", hskLevel = 6),
                        Word("w265_11", "走廊", "zǒuláng", "koridor / selasar", "Kosakata HSK 6", "去古镇旅游我更喜欢住温馨的民宿。", "Qù gǔzhèn lǚyóu wǒgèng xǐhuan zhù wēnxīnde mínsù", "Berwisata ke kota tua, saya lebih suka menginap di homestay yang hangat.", hskLevel = 6),
                        Word("w265_12", "转交", "zhuǎnjiāo", "meneruskan / menitipkan", "Kosakata HSK 6", "去古镇旅游我更喜欢住温馨的民宿。", "Qù gǔzhèn lǚyóu wǒgèng xǐhuan zhù wēnxīnde mínsù", "Berwisata ke kota tua, saya lebih suka menginap di homestay yang hangat.", hskLevel = 6)
                    ),
                    exercises = bab265Stage4Part1Exercises,
                    exercisesPart1 = bab265Stage4Part1Exercises,
                    exercisesPart2 = bab265Stage4Part2Exercises
                ),
                Lesson(
                    id = "u265_l5",
                    title = "Alam Terbuka, Liar & Aliran Air",
                    subtitle = "Kosakata 野外, 野, 水流",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 野外, 野, 水流.",
                    newWords = listOf(
                        Word("w265_13", "野外", "yěwài", "alam terbuka / luar ruang", "Kosakata HSK 6", "春天去野外露营呼吸新鲜空气真惬意。", "Chūntiānqù yěwài lùyíng hūxī xīnxiān kōngqì zhēn qièyì", "Musim semi berkemah di alam terbuka menghirup udara segar sungguh nikmat.", hskLevel = 6),
                        Word("w265_14", "野", "yě", "liar / alam bebas", "Kosakata HSK 6", "春天去野外露营呼吸新鲜空气真惬意。", "Chūntiānqù yěwài lùyíng hūxī xīnxiān kōngqì zhēn qièyì", "Musim semi berkemah di alam terbuka menghirup udara segar sungguh nikmat.", hskLevel = 6),
                        Word("w265_15", "水流", "shuǐliú", "aliran air", "Kosakata HSK 6", "春天去野外露营呼吸新鲜空气真惬意。", "Chūntiānqù yěwài lùyíng hūxī xīnxiān kōngqì zhēn qièyì", "Musim semi berkemah di alam terbuka menghirup udara segar sungguh nikmat.", hskLevel = 6)
                    ),
                    exercises = bab265Stage5Part1Exercises,
                    exercisesPart1 = bab265Stage5Part1Exercises,
                    exercisesPart2 = bab265Stage5Part2Exercises
                ),
                Lesson(
                    id = "u265_l6",
                    title = "Jelas-Jelas, Bisbol & Yuanxiao",
                    subtitle = "Kosakata 明明, 棒球, 元宵",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 明明, 棒球, 元宵.",
                    newWords = listOf(
                        Word("w265_16", "明明", "míngmíng", "jelas-jelas / padahal", "Kosakata HSK 6", "钥匙明明放在桌上怎么突然找不到了。", "Yàoshi míngmíng fàngzài zhuōshàng zěnme tūrán zhǎobúdàole", "Kunci jelas-jelas ditaruh di meja, kok tiba-tiba tidak ketemu?", hskLevel = 6),
                        Word("w265_17", "棒球", "bàngqiú", "bisbol", "Kosakata HSK 6", "钥匙明明放在桌上怎么突然找不到了。", "Yàoshi míngmíng fàngzài zhuōshàng zěnme tūrán zhǎobúdàole", "Kunci jelas-jelas ditaruh di meja, kok tiba-tiba tidak ketemu?", hskLevel = 6),
                        Word("w265_18", "元宵", "yuánxiāo", "onde manis / Cap Go Meh", "Kosakata HSK 6", "钥匙明明放在桌上怎么突然找不到了。", "Yàoshi míngmíng fàngzài zhuōshàng zěnme tūrán zhǎobúdàole", "Kunci jelas-jelas ditaruh di meja, kok tiba-tiba tidak ketemu?", hskLevel = 6)
                    ),
                    exercises = bab265Stage6Part1Exercises,
                    exercisesPart1 = bab265Stage6Part1Exercises,
                    exercisesPart2 = bab265Stage6Part2Exercises
                ),
                Lesson(
                    id = "u265_l7",
                    title = "Tulang Leher & Mabuk Kendaraan",
                    subtitle = "Kosakata 颈椎, 晕车",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 颈椎, 晕车.",
                    newWords = listOf(
                        Word("w265_19", "颈椎", "jǐngzhuī", "tulang leher (serviks)", "Kosakata HSK 6", "长时间低头看手机很容易伤害颈椎。", "Chángshíjiān dītóu kàn shǒujī hěn róngyì shānghài jǐngzhuī", "Menunduk menatap ponsel terlalu lama mudah mencederai tulang leher.", hskLevel = 6),
                        Word("w265_20", "晕车", "yùnchē", "mabuk darat / kendaraan", "Kosakata HSK 6", "长时间低头看手机很容易伤害颈椎。", "Chángshíjiān dītóu kàn shǒujī hěn róngyì shānghài jǐngzhuī", "Menunduk menatap ponsel terlalu lama mudah mencederai tulang leher.", hskLevel = 6)
                    ),
                    exercises = bab265Stage7Part1Exercises,
                    exercisesPart1 = bab265Stage7Part1Exercises,
                    exercisesPart2 = bab265Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_266",
            unitNumber = 266,
            title = "Kausalitas Kompleks, Premis, Hipotesis & Deduksi",
            subtitle = "Premis, Hipotesis & Makna Tersirat, Isyarat, Petunjuk & Kira-Kira, Tahap Awal, Sebelumnya & Berbuah, Membuka Kelas, Tautan & Mengekstrak",
            bannerTitle = "Kausalitas Kompleks, Premis, Hipotesis & Deduksi",
            emoji = "",
            level = "Level 266 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u266_n1", "Premis, Hipotesis & Makna Tersirat", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u266_l1"),
                PathNode("u266_n2", "Isyarat, Petunjuk & Kira-Kira", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u266_l2"),
                PathNode("u266_n3", "Tahap Awal, Sebelumnya & Berbuah", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u266_l3"),
                PathNode("u266_n4", "Membuka Kelas, Tautan & Mengekstrak", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u266_l4"),
                PathNode("u266_n5", "Tegas Lugas, Tidak Biasa & Memperbincangkan", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u266_l5"),
                PathNode("u266_n6", "Sengketa, Duta Besar & Mengerahkan Tenaga", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u266_l6"),
                PathNode("u266_n7", "Permen & Menggoreng/Meledak", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u266_l7"),
                PathNode("u266_n8", "Kuis Cerita Bab 266", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u266_l1"),
                PathNode("u266_n9", "Review & Checkpoint Bab 266", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u266_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u266_l1",
                    title = "Premis, Hipotesis & Makna Tersirat",
                    subtitle = "Kosakata 前提, 假设, 含义",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 前提, 假设, 含义.",
                    newWords = listOf(
                        Word("w266_1", "前提", "qiántí", "syarat utama / premis", "Kosakata HSK 6", "安全是我们出行旅游的第一前提。", "Ānquán shì wǒmen chūxíng lǚyóu de dìyī qiántí", "Keamanan adalah syarat utama kita saat bepergian wisata.", hskLevel = 6),
                        Word("w266_2", "假设", "jiǎshè", "andaikan / hipotesis", "Kosakata HSK 6", "安全是我们出行旅游的第一前提。", "Ānquán shì wǒmen chūxíng lǚyóu de dìyī qiántí", "Keamanan adalah syarat utama kita saat bepergian wisata.", hskLevel = 6),
                        Word("w266_3", "含义", "hányì", "makna / arti mendalam", "Kosakata HSK 6", "安全是我们出行旅游的第一前提。", "Ānquán shì wǒmen chūxíng lǚyóu de dìyī qiántí", "Keamanan adalah syarat utama kita saat bepergian wisata.", hskLevel = 6)
                    ),
                    exercises = bab266Stage1Part1Exercises,
                    exercisesPart1 = bab266Stage1Part1Exercises,
                    exercisesPart2 = bab266Stage1Part2Exercises
                ),
                Lesson(
                    id = "u266_l2",
                    title = "Isyarat, Petunjuk & Kira-Kira",
                    subtitle = "Kosakata 暗示, 提示, 大致",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 暗示, 提示, 大致.",
                    newWords = listOf(
                        Word("w266_4", "暗示", "ànshì", "mengisyaratkan / kode", "Kosakata HSK 6", "按照屏幕上的提示操作非常简单。", "Ànzhào píngmù shàng de tíshì cāozuò fēicháng jiǎndān", "Mengikuti petunjuk di layar sangat mudah dilakukan.", hskLevel = 6),
                        Word("w266_5", "提示", "tíshì", "petunjuk / notifikasi", "Kosakata HSK 6", "按照屏幕上的提示操作非常简单。", "Ànzhào píngmù shàng de tíshì cāozuò fēicháng jiǎndān", "Mengikuti petunjuk di layar sangat mudah dilakukan.", hskLevel = 6),
                        Word("w266_6", "大致", "dàzhì", "kira-kira / garis besar", "Kosakata HSK 6", "按照屏幕上的提示操作非常简单。", "Ànzhào píngmù shàng de tíshì cāozuò fēicháng jiǎndān", "Mengikuti petunjuk di layar sangat mudah dilakukan.", hskLevel = 6)
                    ),
                    exercises = bab266Stage2Part1Exercises,
                    exercisesPart1 = bab266Stage2Part1Exercises,
                    exercisesPart2 = bab266Stage2Part2Exercises
                ),
                Lesson(
                    id = "u266_l3",
                    title = "Tahap Awal, Sebelumnya & Berbuah",
                    subtitle = "Kosakata 前期, 先前, 结果",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 前期, 先前, 结果.",
                    newWords = listOf(
                        Word("w266_7", "前期", "qiánqī", "tahap awal", "Kosakata HSK 6", "前期准备做得越充分后面越顺利。", "Qiánqī zhǔnbèi zuòde yuè chōngfèn hòumiàn yuè shùnlì", "Semakin matang persiapan tahap awal, selanjutnya makin lancar.", hskLevel = 6),
                        Word("w266_8", "先前", "xiānqián", "sebelumnya", "Kosakata HSK 6", "前期准备做得越充分后面越顺利。", "Qiánqī zhǔnbèi zuòde yuè chōngfèn hòumiàn yuè shùnlì", "Semakin matang persiapan tahap awal, selanjutnya makin lancar.", hskLevel = 6),
                        Word("w266_9", "结果", "jiēguǒ", "berbuah / hasil", "Kosakata HSK 6", "前期准备做得越充分后面越顺利。", "Qiánqī zhǔnbèi zuòde yuè chōngfèn hòumiàn yuè shùnlì", "Semakin matang persiapan tahap awal, selanjutnya makin lancar.", hskLevel = 6)
                    ),
                    exercises = bab266Stage3Part1Exercises,
                    exercisesPart1 = bab266Stage3Part1Exercises,
                    exercisesPart2 = bab266Stage3Part2Exercises
                ),
                Lesson(
                    id = "u266_l4",
                    title = "Membuka Kelas, Tautan & Mengekstrak",
                    subtitle = "Kosakata 开设, 链接, 提取",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 开设, 链接, 提取.",
                    newWords = listOf(
                        Word("w266_10", "开设", "kāishè", "membuka kelas/cabang", "Kosakata HSK 6", "学校这学期新开设了人工智能兴趣课。", "Xuéxiào zhèxuéqī xīn kāishè le réngōngzhìnéng xìngqùkè", "Sekolah semester ini membuka kelas minat kecerdasan buatan.", hskLevel = 6),
                        Word("w266_11", "链接", "liànjiē", "tautan / link", "Kosakata HSK 6", "学校这学期新开设了人工智能兴趣课。", "Xuéxiào zhèxuéqī xīn kāishè le réngōngzhìnéng xìngqùkè", "Sekolah semester ini membuka kelas minat kecerdasan buatan.", hskLevel = 6),
                        Word("w266_12", "提取", "tíqǔ", "mengambil / mengekstrak", "Kosakata HSK 6", "学校这学期新开设了人工智能兴趣课。", "Xuéxiào zhèxuéqī xīn kāishè le réngōngzhìnéng xìngqùkè", "Sekolah semester ini membuka kelas minat kecerdasan buatan.", hskLevel = 6)
                    ),
                    exercises = bab266Stage4Part1Exercises,
                    exercisesPart1 = bab266Stage4Part1Exercises,
                    exercisesPart2 = bab266Stage4Part2Exercises
                ),
                Lesson(
                    id = "u266_l5",
                    title = "Tegas Lugas, Tidak Biasa & Memperbincangkan",
                    subtitle = "Kosakata 干脆, 异常, 议论",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 干脆, 异常, 议论.",
                    newWords = listOf(
                        Word("w266_13", "干脆", "gāncuì", "langsung saja / tegas", "Kosakata HSK 6", "外面雨越下越大我们干脆在家做饭吧。", "Wàimiàn yǔ yuèxiàyuèdà wǒmen gāncuì zàijiā zuòfàn ba", "Di luar hujan makin deras, langsung saja kita masak di rumah.", hskLevel = 6),
                        Word("w266_14", "异常", "yìcháng", "tidak biasa / sangat", "Kosakata HSK 6", "外面雨越下越大我们干脆在家做饭吧。", "Wàimiàn yǔ yuèxiàyuèdà wǒmen gāncuì zàijiā zuòfàn ba", "Di luar hujan makin deras, langsung saja kita masak di rumah.", hskLevel = 6),
                        Word("w266_15", "议论", "yìlùn", "memperbincangkan", "Kosakata HSK 6", "外面雨越下越大我们干脆在家做饭吧。", "Wàimiàn yǔ yuèxiàyuèdà wǒmen gāncuì zàijiā zuòfàn ba", "Di luar hujan makin deras, langsung saja kita masak di rumah.", hskLevel = 6)
                    ),
                    exercises = bab266Stage5Part1Exercises,
                    exercisesPart1 = bab266Stage5Part1Exercises,
                    exercisesPart2 = bab266Stage5Part2Exercises
                ),
                Lesson(
                    id = "u266_l6",
                    title = "Sengketa, Duta Besar & Mengerahkan Tenaga",
                    subtitle = "Kosakata 纠纷, 大使, 使劲",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 纠纷, 大使, 使劲.",
                    newWords = listOf(
                        Word("w266_16", "纠纷", "jiūfēn", "perselisihan / sengketa", "Kosakata HSK 6", "邻里之间发生小纠纷最好友好协商。", "Línlǐ zhījiān fāshēng xiǎo jiūfēn zuìhǎo yǒuhǎo xiéshāng", "Jika terjadi perselisihan kecil antartetangga, sebaiknya musyawarah baik-baik.", hskLevel = 6),
                        Word("w266_17", "大使", "dàshǐ", "duta besar", "Kosakata HSK 6", "邻里之间发生小纠纷最好友好协商。", "Línlǐ zhījiān fāshēng xiǎo jiūfēn zuìhǎo yǒuhǎo xiéshāng", "Jika terjadi perselisihan kecil antartetangga, sebaiknya musyawarah baik-baik.", hskLevel = 6),
                        Word("w266_18", "使劲", "shǐjìn", "mengerahkan tenaga", "Kosakata HSK 6", "邻里之间发生小纠纷最好友好协商。", "Línlǐ zhījiān fāshēng xiǎo jiūfēn zuìhǎo yǒuhǎo xiéshāng", "Jika terjadi perselisihan kecil antartetangga, sebaiknya musyawarah baik-baik.", hskLevel = 6)
                    ),
                    exercises = bab266Stage6Part1Exercises,
                    exercisesPart1 = bab266Stage6Part1Exercises,
                    exercisesPart2 = bab266Stage6Part2Exercises
                ),
                Lesson(
                    id = "u266_l7",
                    title = "Permen & Menggoreng/Meledak",
                    subtitle = "Kosakata 糖果, 炸",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 糖果, 炸.",
                    newWords = listOf(
                        Word("w266_19", "糖果", "tángguǒ", "permen", "Kosakata HSK 6", "过年时家里桌上摆满了坚果和糖果。", "Guònián shí jiālǐ zhuōshàng bǎimǎnle jiānguǒ hé tángguǒ", "Saat tahun baru, meja rumah penuh kacang-kacangan dan permen.", hskLevel = 6),
                        Word("w266_20", "炸", "zhà", "menggoreng / meledak", "Kosakata HSK 6", "过年时家里桌上摆满了坚果和糖果。", "Guònián shí jiālǐ zhuōshàng bǎimǎnle jiānguǒ hé tángguǒ", "Saat tahun baru, meja rumah penuh kacang-kacangan dan permen.", hskLevel = 6)
                    ),
                    exercises = bab266Stage7Part1Exercises,
                    exercisesPart1 = bab266Stage7Part1Exercises,
                    exercisesPart2 = bab266Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_267",
            unitNumber = 267,
            title = "Konsesi, Kontras Tajam, Pengecualian & Retorika Balik",
            subtitle = "Meskipun, Kalaupun & Walau, Kecuali, Selain Itu & Pengecualian, Daripada, Entah...Atau & Agar Tidak, Alasan Mengapa, Oleh Karena Itu & Lebih Lanjut",
            bannerTitle = "Konsesi, Kontras Tajam, Pengecualian & Retorika Balik",
            emoji = "",
            level = "Level 267 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u267_n1", "Meskipun, Kalaupun & Walau", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u267_l1"),
                PathNode("u267_n2", "Kecuali, Selain Itu & Pengecualian", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u267_l2"),
                PathNode("u267_n3", "Daripada, Entah...Atau & Agar Tidak", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u267_l3"),
                PathNode("u267_n4", "Alasan Mengapa, Oleh Karena Itu & Lebih Lanjut", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u267_l4"),
                PathNode("u267_n5", "Tak Disangka, Nanti & Sepenuh Hati", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u267_l5"),
                PathNode("u267_n6", "Umpan Balik, Memperkokoh & Menerapkan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u267_l6"),
                PathNode("u267_n7", "Membongkar & Mengalihkan Hak", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u267_l7"),
                PathNode("u267_n8", "Kuis Cerita Bab 267", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u267_l1"),
                PathNode("u267_n9", "Review & Checkpoint Bab 267", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u267_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u267_l1",
                    title = "Meskipun, Kalaupun & Walau",
                    subtitle = "Kosakata 即便, 就算, 虽",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 即便, 就算, 虽.",
                    newWords = listOf(
                        Word("w267_1", "即便", "jíbiàn", "meskipun / sekalipun", "Kosakata HSK 6", "即便工作再忙他也每天坚持读书。", "Jíbiàn gōngzuò zàimáng tā yě měitiān jiānchí dúshū", "Meskipun pekerjaan sangat sibuk, dia tetap rutin membaca setiap hari.", hskLevel = 6),
                        Word("w267_2", "就算", "jiùsuàn", "kalaupun / meskipun", "Kosakata HSK 6", "即便工作再忙他也每天坚持读书。", "Jíbiàn gōngzuò zàimáng tā yě měitiān jiānchí dúshū", "Meskipun pekerjaan sangat sibuk, dia tetap rutin membaca setiap hari.", hskLevel = 6),
                        Word("w267_3", "虽", "suī", "walaupun / meski", "Kosakata HSK 6", "即便工作再忙他也每天坚持读书。", "Jíbiàn gōngzuò zàimáng tā yě měitiān jiānchí dúshū", "Meskipun pekerjaan sangat sibuk, dia tetap rutin membaca setiap hari.", hskLevel = 6)
                    ),
                    exercises = bab267Stage1Part1Exercises,
                    exercisesPart1 = bab267Stage1Part1Exercises,
                    exercisesPart2 = bab267Stage1Part2Exercises
                ),
                Lesson(
                    id = "u267_l2",
                    title = "Kecuali, Selain Itu & Pengecualian",
                    subtitle = "Kosakata 除非, 除, 例外",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 除非, 除, 例外.",
                    newWords = listOf(
                        Word("w267_4", "除非", "chúfēi", "kecuali jika", "Kosakata HSK 6", "除非提前预约否则周末很难排到位子。", "Chúfēi tíqián yùyuē fǒuzé zhōumò hěnnán páidào wèizi", "Kecuali pesan tempat lebih awal, akhir pekan sulit dapat meja.", hskLevel = 6),
                        Word("w267_5", "除", "chú", "kecuali / selain", "Kosakata HSK 6", "除非提前预约否则周末很难排到位子。", "Chúfēi tíqián yùyuē fǒuzé zhōumò hěnnán páidào wèizi", "Kecuali pesan tempat lebih awal, akhir pekan sulit dapat meja.", hskLevel = 6),
                        Word("w267_6", "例外", "lìwài", "pengecualian", "Kosakata HSK 6", "除非提前预约否则周末很难排到位子。", "Chúfēi tíqián yùyuē fǒuzé zhōumò hěnnán páidào wèizi", "Kecuali pesan tempat lebih awal, akhir pekan sulit dapat meja.", hskLevel = 6)
                    ),
                    exercises = bab267Stage2Part1Exercises,
                    exercisesPart1 = bab267Stage2Part1Exercises,
                    exercisesPart2 = bab267Stage2Part2Exercises
                ),
                Lesson(
                    id = "u267_l3",
                    title = "Daripada, Entah...Atau & Agar Tidak",
                    subtitle = "Kosakata 与其, 要么, 以免",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 与其, 要么, 以免.",
                    newWords = listOf(
                        Word("w267_7", "与其", "yǔqí", "daripada", "Kosakata HSK 6", "与其在家焦虑不如立刻行动起来。", "Yǔqí zàijiā jiāolǜ bùrú lìkè xíngdòng qǐlái", "Daripada cemas di rumah, lebih baik segera mulai bertindak.", hskLevel = 6),
                        Word("w267_8", "要么", "yàome", "entah... atau...", "Kosakata HSK 6", "与其在家焦虑不如立刻行动起来。", "Yǔqí zàijiā jiāolǜ bùrú lìkè xíngdòng qǐlái", "Daripada cemas di rumah, lebih baik segera mulai bertindak.", hskLevel = 6),
                        Word("w267_9", "以免", "yǐmiǎn", "agar tidak / supaya jangan", "Kosakata HSK 6", "与其在家焦虑不如立刻行动起来。", "Yǔqí zàijiā jiāolǜ bùrú lìkè xíngdòng qǐlái", "Daripada cemas di rumah, lebih baik segera mulai bertindak.", hskLevel = 6)
                    ),
                    exercises = bab267Stage3Part1Exercises,
                    exercisesPart1 = bab267Stage3Part1Exercises,
                    exercisesPart2 = bab267Stage3Part2Exercises
                ),
                Lesson(
                    id = "u267_l4",
                    title = "Alasan Mengapa, Oleh Karena Itu & Lebih Lanjut",
                    subtitle = "Kosakata 之所以, 为此, 进而",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 之所以, 为此, 进而.",
                    newWords = listOf(
                        Word("w267_10", "之所以", "zhīsuǒyǐ", "alasan mengapa", "Kosakata HSK 6", "他之所以进步快是因为每天坚持练习。", "Tā zhīsuǒyǐ jìnbù kuàishì yīnwèi měitiān jiānchí liànxí", "Alasan mengapa dia maju cepat adalah karena tekun berlatih tiap hari.", hskLevel = 6),
                        Word("w267_11", "为此", "wèicǐ", "untuk itu / karenanya", "Kosakata HSK 6", "他之所以进步快是因为每天坚持练习。", "Tā zhīsuǒyǐ jìnbù kuàishì yīnwèi měitiān jiānchí liànxí", "Alasan mengapa dia maju cepat adalah karena tekun berlatih tiap hari.", hskLevel = 6),
                        Word("w267_12", "进而", "jìn'ér", "lalu / lebih lanjut", "Kosakata HSK 6", "他之所以进步快是因为每天坚持练习。", "Tā zhīsuǒyǐ jìnbù kuàishì yīnwèi měitiān jiānchí liànxí", "Alasan mengapa dia maju cepat adalah karena tekun berlatih tiap hari.", hskLevel = 6)
                    ),
                    exercises = bab267Stage4Part1Exercises,
                    exercisesPart1 = bab267Stage4Part1Exercises,
                    exercisesPart2 = bab267Stage4Part2Exercises
                ),
                Lesson(
                    id = "u267_l5",
                    title = "Tak Disangka, Nanti & Sepenuh Hati",
                    subtitle = "Kosakata 不料, 回头, 尽",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 不料, 回头, 尽.",
                    newWords = listOf(
                        Word("w267_13", "不料", "búliào", "tak disangka", "Kosakata HSK 6", "早上还是大晴天不料下午突然下雨了。", "Zǎoshang háishì dàqíngtiān búliào xiàwǔ tūrán xiàyǔ le", "Pagi masih cerah, tak disangka sore tiba-tiba turun hujan.", hskLevel = 6),
                        Word("w267_14", "回头", "huítóu", "nanti / menoleh", "Kosakata HSK 6", "早上还是大晴天不料下午突然下雨了。", "Zǎoshang háishì dàqíngtiān búliào xiàwǔ tūrán xiàyǔ le", "Pagi masih cerah, tak disangka sore tiba-tiba turun hujan.", hskLevel = 6),
                        Word("w267_15", "尽", "jìn", "sepenuhnya / berusaha maksimal", "Kosakata HSK 6", "早上还是大晴天不料下午突然下雨了。", "Zǎoshang háishì dàqíngtiān búliào xiàwǔ tūrán xiàyǔ le", "Pagi masih cerah, tak disangka sore tiba-tiba turun hujan.", hskLevel = 6)
                    ),
                    exercises = bab267Stage5Part1Exercises,
                    exercisesPart1 = bab267Stage5Part1Exercises,
                    exercisesPart2 = bab267Stage5Part2Exercises
                ),
                Lesson(
                    id = "u267_l6",
                    title = "Umpan Balik, Memperkokoh & Menerapkan",
                    subtitle = "Kosakata 反馈, 巩固, 加以",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 反馈, 巩固, 加以.",
                    newWords = listOf(
                        Word("w267_16", "反馈", "fǎnkuì", "umpan balik / masukan", "Kosakata HSK 6", "欢迎大家积极提出使用体验和反馈。", "Huānyíng dàjiā jījí tíchū shǐyòng tǐyàn hé fǎnkuì", "Kami menyambut masukan dan umpan balik pengalaman penggunaan dari semua.", hskLevel = 6),
                        Word("w267_17", "巩固", "gǒnggù", "memperkuat / memantapkan", "Kosakata HSK 6", "欢迎大家积极提出使用体验和反馈。", "Huānyíng dàjiā jījí tíchū shǐyòng tǐyàn hé fǎnkuì", "Kami menyambut masukan dan umpan balik pengalaman penggunaan dari semua.", hskLevel = 6),
                        Word("w267_18", "加以", "jiāyǐ", "melakukan / menerapkan", "Kosakata HSK 6", "欢迎大家积极提出使用体验和反馈。", "Huānyíng dàjiā jījí tíchū shǐyòng tǐyàn hé fǎnkuì", "Kami menyambut masukan dan umpan balik pengalaman penggunaan dari semua.", hskLevel = 6)
                    ),
                    exercises = bab267Stage6Part1Exercises,
                    exercisesPart1 = bab267Stage6Part1Exercises,
                    exercisesPart2 = bab267Stage6Part2Exercises
                ),
                Lesson(
                    id = "u267_l7",
                    title = "Membongkar & Mengalihkan Hak",
                    subtitle = "Kosakata 拆除, 转让",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 拆除, 转让.",
                    newWords = listOf(
                        Word("w267_19", "拆除", "chāichú", "membongkar", "Kosakata HSK 6", "那座破旧的老仓库上个月已经拆除了。", "Nàzuò pòjiùde lǎocāngkù shànggèyuè yǐjīng chāichú le", "Gudang tua yang rusak itu bulan lalu sudah dibongkar.", hskLevel = 6),
                        Word("w267_20", "转让", "zhuǎnràng", "mengalihkan / oper kontrak", "Kosakata HSK 6", "那座破旧的老仓库上个月已经拆除了。", "Nàzuò pòjiùde lǎocāngkù shànggèyuè yǐjīng chāichú le", "Gudang tua yang rusak itu bulan lalu sudah dibongkar.", hskLevel = 6)
                    ),
                    exercises = bab267Stage7Part1Exercises,
                    exercisesPart1 = bab267Stage7Part1Exercises,
                    exercisesPart2 = bab267Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_268",
            unitNumber = 268,
            title = "Derajat Ekstrem, Intensitas, Proporsi & Batas",
            subtitle = "Sangat Amat, Ekstrem & Hebat, Penuh, Cukup & Memadai, Membatasi, Batas Maksimal & Terbatas Pada, Keterbatasan, Tenggat Waktu & Lengkap",
            bannerTitle = "Derajat Ekstrem, Intensitas, Proporsi & Batas",
            emoji = "",
            level = "Level 268 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u268_n1", "Sangat Amat, Ekstrem & Hebat", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u268_l1"),
                PathNode("u268_n2", "Penuh, Cukup & Memadai", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u268_l2"),
                PathNode("u268_n3", "Membatasi, Batas Maksimal & Terbatas Pada", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u268_l3"),
                PathNode("u268_n4", "Keterbatasan, Tenggat Waktu & Lengkap", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u268_l4"),
                PathNode("u268_n5", "Akurat, Lensa & Kamera", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u268_l5"),
                PathNode("u268_n6", "Permulaan, Pikiran & Satu Jam", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u268_l6"),
                PathNode("u268_n7", "Bantal & Lidah", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u268_l7"),
                PathNode("u268_n8", "Kuis Cerita Bab 268", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u268_l1"),
                PathNode("u268_n9", "Review & Checkpoint Bab 268", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u268_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u268_l1",
                    title = "Sangat Amat, Ekstrem & Hebat",
                    subtitle = "Kosakata 极为, 极端, 剧烈",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 极为, 极端, 剧烈.",
                    newWords = listOf(
                        Word("w268_1", "极为", "jíwéi", "sangat amat", "Kosakata HSK 6", "保持良好睡眠对身体健康极为重要。", "Bǎochí liánghǎo shuìmián duì shēntǐjiànkāng jíwéi zhòngyào", "Menjaga tidur yang baik sangat amat penting bagi kesehatan tubuh.", hskLevel = 6),
                        Word("w268_2", "极端", "jíduān", "ekstrem", "Kosakata HSK 6", "保持良好睡眠对身体健康极为重要。", "Bǎochí liánghǎo shuìmián duì shēntǐjiànkāng jíwéi zhòngyào", "Menjaga tidur yang baik sangat amat penting bagi kesehatan tubuh.", hskLevel = 6),
                        Word("w268_3", "剧烈", "jùliè", "hebat / intens / keras", "Kosakata HSK 6", "保持良好睡眠对身体健康极为重要。", "Bǎochí liánghǎo shuìmián duì shēntǐjiànkāng jíwéi zhòngyào", "Menjaga tidur yang baik sangat amat penting bagi kesehatan tubuh.", hskLevel = 6)
                    ),
                    exercises = bab268Stage1Part1Exercises,
                    exercisesPart1 = bab268Stage1Part1Exercises,
                    exercisesPart2 = bab268Stage1Part2Exercises
                ),
                Lesson(
                    id = "u268_l2",
                    title = "Penuh, Cukup & Memadai",
                    subtitle = "Kosakata 十足, 足, 足以",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 十足, 足, 足以.",
                    newWords = listOf(
                        Word("w268_4", "十足", "shízú", "penuh / seratus persen", "Kosakata HSK 6", "充分准备之后他上台时信心十足。", "Chōngfèn zhǔnbèi zhīhòu tā shàngtái shí xìnxīn shízú", "Setelah persiapan matang, dia naik panggung dengan percaya diri penuh.", hskLevel = 6),
                        Word("w268_5", "足", "zú", "cukup / penuh", "Kosakata HSK 6", "充分准备之后他上台时信心十足。", "Chōngfèn zhǔnbèi zhīhòu tā shàngtái shí xìnxīn shízú", "Setelah persiapan matang, dia naik panggung dengan percaya diri penuh.", hskLevel = 6),
                        Word("w268_6", "足以", "zúyǐ", "cukup untuk", "Kosakata HSK 6", "充分准备之后他上台时信心十足。", "Chōngfèn zhǔnbèi zhīhòu tā shàngtái shí xìnxīn shízú", "Setelah persiapan matang, dia naik panggung dengan percaya diri penuh.", hskLevel = 6)
                    ),
                    exercises = bab268Stage2Part1Exercises,
                    exercisesPart1 = bab268Stage2Part1Exercises,
                    exercisesPart2 = bab268Stage2Part2Exercises
                ),
                Lesson(
                    id = "u268_l3",
                    title = "Membatasi, Batas Maksimal & Terbatas Pada",
                    subtitle = "Kosakata 限, 限度, 限于",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 限, 限度, 限于.",
                    newWords = listOf(
                        Word("w268_7", "限", "xiàn", "membatasi / kuota", "Kosakata HSK 6", "这款特价咖啡每人限购两杯。", "Zhèkuǎn tèjià kāfēi měirén xiàn gòu liǎngbēi", "Kopi promo ini dibatasi pembelian maksimal dua gelas per orang.", hskLevel = 6),
                        Word("w268_8", "限度", "xiàndù", "batas maksimal", "Kosakata HSK 6", "这款特价咖啡每人限购两杯。", "Zhèkuǎn tèjià kāfēi měirén xiàn gòu liǎngbēi", "Kopi promo ini dibatasi pembelian maksimal dua gelas per orang.", hskLevel = 6),
                        Word("w268_9", "限于", "xiànyú", "terbatas pada", "Kosakata HSK 6", "这款特价咖啡每人限购两杯。", "Zhèkuǎn tèjià kāfēi měirén xiàn gòu liǎngbēi", "Kopi promo ini dibatasi pembelian maksimal dua gelas per orang.", hskLevel = 6)
                    ),
                    exercises = bab268Stage3Part1Exercises,
                    exercisesPart1 = bab268Stage3Part1Exercises,
                    exercisesPart2 = bab268Stage3Part2Exercises
                ),
                Lesson(
                    id = "u268_l4",
                    title = "Keterbatasan, Tenggat Waktu & Lengkap",
                    subtitle = "Kosakata 局限, 期限, 齐全",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 局限, 期限, 齐全.",
                    newWords = listOf(
                        Word("w268_10", "局限", "júxiàn", "keterbatasan / terbatas", "Kosakata HSK 6", "不要把自己局限在舒适圈里多去尝试。", "Búyàobǎ zìjǐ júxiàn zài shūshìquān lǐ duōqù chángshì", "Jangan membatasi diri di zona nyaman, cobalah hal-hal baru.", hskLevel = 6),
                        Word("w268_11", "期限", "qīxiàn", "batas waktu / tenggat", "Kosakata HSK 6", "不要把自己局限在舒适圈里多去尝试。", "Búyàobǎ zìjǐ júxiàn zài shūshìquān lǐ duōqù chángshì", "Jangan membatasi diri di zona nyaman, cobalah hal-hal baru.", hskLevel = 6),
                        Word("w268_12", "齐全", "qíquán", "lengkap serba ada", "Kosakata HSK 6", "不要把自己局限在舒适圈里多去尝试。", "Búyàobǎ zìjǐ júxiàn zài shūshìquān lǐ duōqù chángshì", "Jangan membatasi diri di zona nyaman, cobalah hal-hal baru.", hskLevel = 6)
                    ),
                    exercises = bab268Stage4Part1Exercises,
                    exercisesPart1 = bab268Stage4Part1Exercises,
                    exercisesPart2 = bab268Stage4Part2Exercises
                ),
                Lesson(
                    id = "u268_l5",
                    title = "Akurat, Lensa & Kamera",
                    subtitle = "Kosakata 精准, 镜头, 摄像头",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 精准, 镜头, 摄像头.",
                    newWords = listOf(
                        Word("w268_13", "精准", "jīngzhǔn", "akurat / presisi", "Kosakata HSK 6", "地图软件的路线导航非常精准好用。", "Dìtú ruǎnjiàn de lùxiàn dǎoháng fēicháng jīngzhǔn hǎoyòng", "Navigasi rute di aplikasi peta sangat akurat dan mudah dipakai.", hskLevel = 6),
                        Word("w268_14", "镜头", "jìngtóu", "lensa kamera / adegan", "Kosakata HSK 6", "地图软件的路线导航非常精准好用。", "Dìtú ruǎnjiàn de lùxiàn dǎoháng fēicháng jīngzhǔn hǎoyòng", "Navigasi rute di aplikasi peta sangat akurat dan mudah dipakai.", hskLevel = 6),
                        Word("w268_15", "摄像头", "shèxiàngtóu", "kamera pengawas / webcam", "Kosakata HSK 6", "地图软件的路线导航非常精准好用。", "Dìtú ruǎnjiàn de lùxiàn dǎoháng fēicháng jīngzhǔn hǎoyòng", "Navigasi rute di aplikasi peta sangat akurat dan mudah dipakai.", hskLevel = 6)
                    ),
                    exercises = bab268Stage5Part1Exercises,
                    exercisesPart1 = bab268Stage5Part1Exercises,
                    exercisesPart2 = bab268Stage5Part2Exercises
                ),
                Lesson(
                    id = "u268_l6",
                    title = "Permulaan, Pikiran & Satu Jam",
                    subtitle = "Kosakata 开头, 头脑, 钟头",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 开头, 头脑, 钟头.",
                    newWords = listOf(
                        Word("w268_16", "开头", "kāitóu", "permulaan / awal", "Kosakata HSK 6", "万事开头难迈出第一步就成功一半。", "Wànshì kāitóu nán màichū dìyībù jiù chénggōng yíbàn", "Segala sesuatu sulit di permulaan, melangkah pertama sudah setengah berhasil.", hskLevel = 6),
                        Word("w268_17", "头脑", "tóunǎo", "pikiran / otak", "Kosakata HSK 6", "万事开头难迈出第一步就成功一半。", "Wànshì kāitóu nán màichū dìyībù jiù chénggōng yíbàn", "Segala sesuatu sulit di permulaan, melangkah pertama sudah setengah berhasil.", hskLevel = 6),
                        Word("w268_18", "钟头", "zhōngtóu", "jam (durasi)", "Kosakata HSK 6", "万事开头难迈出第一步就成功一半。", "Wànshì kāitóu nán màichū dìyībù jiù chénggōng yíbàn", "Segala sesuatu sulit di permulaan, melangkah pertama sudah setengah berhasil.", hskLevel = 6)
                    ),
                    exercises = bab268Stage6Part1Exercises,
                    exercisesPart1 = bab268Stage6Part1Exercises,
                    exercisesPart2 = bab268Stage6Part2Exercises
                ),
                Lesson(
                    id = "u268_l7",
                    title = "Bantal & Lidah",
                    subtitle = "Kosakata 枕头, 舌头",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 枕头, 舌头.",
                    newWords = listOf(
                        Word("w268_19", "枕头", "zhěntou", "bantal", "Kosakata HSK 6", "换了一个记忆棉枕头昨晚睡得特别香。", "Huànle yígè jìyìmián zhěntou zuówǎn shuìde tèbié xiāng", "Mengganti bantal busa memori membuat tidur semalam sangat nyenyak.", hskLevel = 6),
                        Word("w268_20", "舌头", "shétou", "lidah", "Kosakata HSK 6", "换了一个记忆棉枕头昨晚睡得特别香。", "Huànle yígè jìyìmián zhěntou zuówǎn shuìde tèbié xiāng", "Mengganti bantal busa memori membuat tidur semalam sangat nyenyak.", hskLevel = 6)
                    ),
                    exercises = bab268Stage7Part1Exercises,
                    exercisesPart1 = bab268Stage7Part1Exercises,
                    exercisesPart2 = bab268Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_269",
            unitNumber = 269,
            title = "Temporalitas Lanjut, Kronologi, Durasi & Momentum",
            subtitle = "Saat Ini, Sepanjang Tahun & Berlanjut, Seketika, Sekejap & Berturut-turut, Jeda, Bergiliran & Selama Itu, Topik Hangat, Titik Sulit & Kelemahan",
            bannerTitle = "Temporalitas Lanjut, Kronologi, Durasi & Momentum",
            emoji = "",
            level = "Level 269 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u269_n1", "Saat Ini, Sepanjang Tahun & Berlanjut", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u269_l1"),
                PathNode("u269_n2", "Seketika, Sekejap & Berturut-turut", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u269_l2"),
                PathNode("u269_n3", "Jeda, Bergiliran & Selama Itu", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u269_l3"),
                PathNode("u269_n4", "Topik Hangat, Titik Sulit & Kelemahan", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u269_l4"),
                PathNode("u269_n5", "Mengklik, Menyalakan & Masa Remaja", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u269_l5"),
                PathNode("u269_n6", "Terhubung, Selisih & Tidak Langsung", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u269_l6"),
                PathNode("u269_n7", "Mengalir Masuk & Mengalihkan", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u269_l7"),
                PathNode("u269_n8", "Kuis Cerita Bab 269", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u269_l1"),
                PathNode("u269_n9", "Review & Checkpoint Bab 269", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u269_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u269_l1",
                    title = "Saat Ini, Sepanjang Tahun & Berlanjut",
                    subtitle = "Kosakata 当今, 常年, 延续",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 当今, 常年, 延续.",
                    newWords = listOf(
                        Word("w269_1", "当今", "dāngjīn", "masa kini / zaman sekarang", "Kosakata HSK 6", "当今社会终身学习变得越来越重要。", "Dāngjīn shèhuì zhōngshēn xuéxí biànde yuèláiyuè zhòngyào", "Di masyarakat masa kini, belajar sepanjang hayat makin penting.", hskLevel = 6),
                        Word("w269_2", "常年", "chángnián", "sepanjang tahun", "Kosakata HSK 6", "当今社会终身学习变得越来越重要。", "Dāngjīn shèhuì zhōngshēn xuéxí biànde yuèláiyuè zhòngyào", "Di masyarakat masa kini, belajar sepanjang hayat makin penting.", hskLevel = 6),
                        Word("w269_3", "延续", "yánxù", "berlanjut / meneruskan", "Kosakata HSK 6", "当今社会终身学习变得越来越重要。", "Dāngjīn shèhuì zhōngshēn xuéxí biànde yuèláiyuè zhòngyào", "Di masyarakat masa kini, belajar sepanjang hayat makin penting.", hskLevel = 6)
                    ),
                    exercises = bab269Stage1Part1Exercises,
                    exercisesPart1 = bab269Stage1Part1Exercises,
                    exercisesPart2 = bab269Stage1Part2Exercises
                ),
                Lesson(
                    id = "u269_l2",
                    title = "Seketika, Sekejap & Berturut-turut",
                    subtitle = "Kosakata 顿时, 瞬间, 接连",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 顿时, 瞬间, 接连.",
                    newWords = listOf(
                        Word("w269_4", "顿时", "dùnshí", "seketika / langsung", "Kosakata HSK 6", "听到录取消息全家人顿时欢呼起来。", "Tīngdào lùqǔ xiāoxi quánjiārén dùnshí huānhū qǐlái", "Mendengar kabar diterima, sekeluarga seketika bersorak gembira.", hskLevel = 6),
                        Word("w269_5", "瞬间", "shùnjiān", "sekejap / momen singkat", "Kosakata HSK 6", "听到录取消息全家人顿时欢呼起来。", "Tīngdào lùqǔ xiāoxi quánjiārén dùnshí huānhū qǐlái", "Mendengar kabar diterima, sekeluarga seketika bersorak gembira.", hskLevel = 6),
                        Word("w269_6", "接连", "jiēlián", "berturut-turut", "Kosakata HSK 6", "听到录取消息全家人顿时欢呼起来。", "Tīngdào lùqǔ xiāoxi quánjiārén dùnshí huānhū qǐlái", "Mendengar kabar diterima, sekeluarga seketika bersorak gembira.", hskLevel = 6)
                    ),
                    exercises = bab269Stage2Part1Exercises,
                    exercisesPart1 = bab269Stage2Part1Exercises,
                    exercisesPart2 = bab269Stage2Part2Exercises
                ),
                Lesson(
                    id = "u269_l3",
                    title = "Jeda, Bergiliran & Selama Itu",
                    subtitle = "Kosakata 间隔, 轮流, 其间",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 间隔, 轮流, 其间.",
                    newWords = listOf(
                        Word("w269_7", "间隔", "jiàngé", "jarak waktu / jeda", "Kosakata HSK 6", "早高峰地铁发车间隔只有两分钟。", "Zǎogāofēng dìtiě fāchē jiàngé zhǐyǒu liǎng fēnzhōng", "Saat jam sibuk pagi, jeda keberangkatan MRT hanya dua menit.", hskLevel = 6),
                        Word("w269_8", "轮流", "lúnliú", "bergiliran", "Kosakata HSK 6", "早高峰地铁发车间隔只有两分钟。", "Zǎogāofēng dìtiě fāchē jiàngé zhǐyǒu liǎng fēnzhōng", "Saat jam sibuk pagi, jeda keberangkatan MRT hanya dua menit.", hskLevel = 6),
                        Word("w269_9", "其间", "qíjiān", "selama waktu itu", "Kosakata HSK 6", "早高峰地铁发车间隔只有两分钟。", "Zǎogāofēng dìtiě fāchē jiàngé zhǐyǒu liǎng fēnzhōng", "Saat jam sibuk pagi, jeda keberangkatan MRT hanya dua menit.", hskLevel = 6)
                    ),
                    exercises = bab269Stage3Part1Exercises,
                    exercisesPart1 = bab269Stage3Part1Exercises,
                    exercisesPart2 = bab269Stage3Part2Exercises
                ),
                Lesson(
                    id = "u269_l4",
                    title = "Topik Hangat, Titik Sulit & Kelemahan",
                    subtitle = "Kosakata 热点, 难点, 弱点",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 热点, 难点, 弱点.",
                    newWords = listOf(
                        Word("w269_10", "热点", "rèdiǎn", "topik hangat / hotspot", "Kosakata HSK 6", "新能源汽车是今年车展的关注热点。", "Xīnnéngyuánqìchē shì jīnnián chēzhǎn de guānzhù rèdiǎn", "Mobil energi baru menjadi topik hangat di pameran otomotif tahun ini.", hskLevel = 6),
                        Word("w269_11", "难点", "nándiǎn", "bagian tersulit", "Kosakata HSK 6", "新能源汽车是今年车展的关注热点。", "Xīnnéngyuánqìchē shì jīnnián chēzhǎn de guānzhù rèdiǎn", "Mobil energi baru menjadi topik hangat di pameran otomotif tahun ini.", hskLevel = 6),
                        Word("w269_12", "弱点", "ruòdiǎn", "kelemahan", "Kosakata HSK 6", "新能源汽车是今年车展的关注热点。", "Xīnnéngyuánqìchē shì jīnnián chēzhǎn de guānzhù rèdiǎn", "Mobil energi baru menjadi topik hangat di pameran otomotif tahun ini.", hskLevel = 6)
                    ),
                    exercises = bab269Stage4Part1Exercises,
                    exercisesPart1 = bab269Stage4Part1Exercises,
                    exercisesPart2 = bab269Stage4Part2Exercises
                ),
                Lesson(
                    id = "u269_l5",
                    title = "Mengklik, Menyalakan & Masa Remaja",
                    subtitle = "Kosakata 点击, 点燃, 青春期",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 点击, 点燃, 青春期.",
                    newWords = listOf(
                        Word("w269_13", "点击", "diǎnjī", "mengklik", "Kosakata HSK 6", "请点击屏幕右下角的按钮确认提交。", "Qǐng diǎnjī píngmù yòuxiàjiǎo de ànniǔ quèrèn tíjiāo", "Silakan klik tombol di pojok kanan bawah layar untuk mengirim.", hskLevel = 6),
                        Word("w269_14", "点燃", "diǎnrán", "menyalakan api / membakar semangat", "Kosakata HSK 6", "请点击屏幕右下角的按钮确认提交。", "Qǐng diǎnjī píngmù yòuxiàjiǎo de ànniǔ quèrèn tíjiāo", "Silakan klik tombol di pojok kanan bawah layar untuk mengirim.", hskLevel = 6),
                        Word("w269_15", "青春期", "qīngchūnqī", "masa remaja / pubertas", "Kosakata HSK 6", "请点击屏幕右下角的按钮确认提交。", "Qǐng diǎnjī píngmù yòuxiàjiǎo de ànniǔ quèrèn tíjiāo", "Silakan klik tombol di pojok kanan bawah layar untuk mengirim.", hskLevel = 6)
                    ),
                    exercises = bab269Stage5Part1Exercises,
                    exercisesPart1 = bab269Stage5Part1Exercises,
                    exercisesPart2 = bab269Stage5Part2Exercises
                ),
                Lesson(
                    id = "u269_l6",
                    title = "Terhubung, Selisih & Tidak Langsung",
                    subtitle = "Kosakata 相连, 相差, 间接",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 相连, 相差, 间接.",
                    newWords = listOf(
                        Word("w269_16", "相连", "xiānglián", "saling terhubung", "Kosakata HSK 6", "这两栋教学楼通过空中走廊彼此相连。", "Zhè liǎngdòng jiàoxuélóu tōngguò kōngzhōng zǒuláng bǐcǐ xiānglián", "Kedua gedung kelas ini saling terhubung lewat jembatan koridor.", hskLevel = 6),
                        Word("w269_17", "相差", "xiāngchà", "berselisih / berbeda", "Kosakata HSK 6", "这两栋教学楼通过空中走廊彼此相连。", "Zhè liǎngdòng jiàoxuélóu tōngguò kōngzhōng zǒuláng bǐcǐ xiānglián", "Kedua gedung kelas ini saling terhubung lewat jembatan koridor.", hskLevel = 6),
                        Word("w269_18", "间接", "jiànjiē", "tidak langsung", "Kosakata HSK 6", "这两栋教学楼通过空中走廊彼此相连。", "Zhè liǎngdòng jiàoxuélóu tōngguò kōngzhōng zǒuláng bǐcǐ xiānglián", "Kedua gedung kelas ini saling terhubung lewat jembatan koridor.", hskLevel = 6)
                    ),
                    exercises = bab269Stage6Part1Exercises,
                    exercisesPart1 = bab269Stage6Part1Exercises,
                    exercisesPart2 = bab269Stage6Part2Exercises
                ),
                Lesson(
                    id = "u269_l7",
                    title = "Mengalir Masuk & Mengalihkan",
                    subtitle = "Kosakata 流入, 转移",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 流入, 转移.",
                    newWords = listOf(
                        Word("w269_19", "流入", "liúrù", "mengalir masuk", "Kosakata HSK 6", "清澈的溪水顺着山谷缓缓流入大河。", "Qīngchèdé xīshuǐ shùnzhe shāngǔ huǎnhuǎn liúrù dàhé", "Air sungai kecil yang jernih mengalir pelan ke sungai besar.", hskLevel = 6),
                        Word("w269_20", "转移", "zhuǎnyí", "mengalihkan / memindahkan", "Kosakata HSK 6", "清澈的溪水顺着山谷缓缓流入大河。", "Qīngchèdé xīshuǐ shùnzhe shāngǔ huǎnhuǎn liúrù dàhé", "Air sungai kecil yang jernih mengalir pelan ke sungai besar.", hskLevel = 6)
                    ),
                    exercises = bab269Stage7Part1Exercises,
                    exercisesPart1 = bab269Stage7Part1Exercises,
                    exercisesPart2 = bab269Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_270",
            unitNumber = 270,
            title = "Perubahan Drastis, Krisis, Titik Balik & Evolusi",
            subtitle = "Mengoptimalkan, Evolusi & Sangat Besar, Hambatan, Masa Lalu & Sebagian Besar, Berputar, Memutar & Berbalik Badan, Berlari, Berbelok & Berputar",
            bannerTitle = "Perubahan Drastis, Krisis, Titik Balik & Evolusi",
            emoji = "",
            level = "Level 270 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u270_n1", "Mengoptimalkan, Evolusi & Sangat Besar", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u270_l1"),
                PathNode("u270_n2", "Hambatan, Masa Lalu & Sebagian Besar", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u270_l2"),
                PathNode("u270_n3", "Berputar, Memutar & Berbalik Badan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u270_l3"),
                PathNode("u270_n4", "Berlari, Berbelok & Berputar", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u270_l4"),
                PathNode("u270_n5", "Melipat, Membuka Mata & Menampung", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u270_l5"),
                PathNode("u270_n6", "Memainkan Musik, Menempuh Studi & Paman", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u270_l6"),
                PathNode("u270_n7", "Sudut Ruangan & Penuaan", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u270_l7"),
                PathNode("u270_n8", "Kuis Cerita Bab 270", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u270_l1"),
                PathNode("u270_n9", "Review & Checkpoint Bab 270", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u270_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u270_l1",
                    title = "Mengoptimalkan, Evolusi & Sangat Besar",
                    subtitle = "Kosakata 优化, 进化, 庞大",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 优化, 进化, 庞大.",
                    newWords = listOf(
                        Word("w270_1", "优化", "yōuhuà", "mengoptimalkan", "Kosakata HSK 6", "技术团队不断优化软件的运行速度。", "Jìshù tuánduì búduàn yōuhuà ruǎnjiàn de yùnxíng sùdù", "Tim teknis terus mengoptimalkan kecepatan jalan aplikasi.", hskLevel = 6),
                        Word("w270_2", "进化", "jìnhuà", "evolusi / berkembang maju", "Kosakata HSK 6", "技术团队不断优化软件的运行速度。", "Jìshù tuánduì búduàn yōuhuà ruǎnjiàn de yùnxíng sùdù", "Tim teknis terus mengoptimalkan kecepatan jalan aplikasi.", hskLevel = 6),
                        Word("w270_3", "庞大", "pángdà", "sangat besar / masif", "Kosakata HSK 6", "技术团队不断优化软件的运行速度。", "Jìshù tuánduì búduàn yōuhuà ruǎnjiàn de yùnxíng sùdù", "Tim teknis terus mengoptimalkan kecepatan jalan aplikasi.", hskLevel = 6)
                    ),
                    exercises = bab270Stage1Part1Exercises,
                    exercisesPart1 = bab270Stage1Part1Exercises,
                    exercisesPart2 = bab270Stage1Part2Exercises
                ),
                Lesson(
                    id = "u270_l2",
                    title = "Hambatan, Masa Lalu & Sebagian Besar",
                    subtitle = "Kosakata 挫折, 以往, 大都",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 挫折, 以往, 大都.",
                    newWords = listOf(
                        Word("w270_4", "挫折", "cuòzhé", "kegagalan / rintangan", "Kosakata HSK 6", "经历过挫折后他变得更加成熟坚强。", "Jīnglì guò cuòzhé hòutā biànde gèngjiā chéngshú jiānqiáng", "Setelah melewati rintangan, dia menjadi lebih dewasa dan tangguh.", hskLevel = 6),
                        Word("w270_5", "以往", "yǐwǎng", "masa lalu / sebelumnya", "Kosakata HSK 6", "经历过挫折后他变得更加成熟坚强。", "Jīnglì guò cuòzhé hòutā biànde gèngjiā chéngshú jiānqiáng", "Setelah melewati rintangan, dia menjadi lebih dewasa dan tangguh.", hskLevel = 6),
                        Word("w270_6", "大都", "dàdū", "sebagian besar", "Kosakata HSK 6", "经历过挫折后他变得更加成熟坚强。", "Jīnglì guò cuòzhé hòutā biànde gèngjiā chéngshú jiānqiáng", "Setelah melewati rintangan, dia menjadi lebih dewasa dan tangguh.", hskLevel = 6)
                    ),
                    exercises = bab270Stage2Part1Exercises,
                    exercisesPart1 = bab270Stage2Part1Exercises,
                    exercisesPart2 = bab270Stage2Part2Exercises
                ),
                Lesson(
                    id = "u270_l3",
                    title = "Berputar, Memutar & Berbalik Badan",
                    subtitle = "Kosakata 旋转, 转动, 转身",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 旋转, 转动, 转身.",
                    newWords = listOf(
                        Word("w270_7", "旋转", "xuánzhuǎn", "berputar melingkar", "Kosakata HSK 6", "游乐园的旋转木马亮起了温暖的灯光。", "Yóulèyuán de xuánzhuǎn mùmǎ liàngqǐle wēnnuǎnde dēngguāng", "Komidi putar di taman hiburan menyalakan lampu-lampu hangat.", hskLevel = 6),
                        Word("w270_8", "转动", "zhuàndòng", "memutar / berputar", "Kosakata HSK 6", "游乐园的旋转木马亮起了温暖的灯光。", "Yóulèyuán de xuánzhuǎn mùmǎ liàngqǐle wēnnuǎnde dēngguāng", "Komidi putar di taman hiburan menyalakan lampu-lampu hangat.", hskLevel = 6),
                        Word("w270_9", "转身", "zhuǎnshēn", "berbalik badan", "Kosakata HSK 6", "游乐园的旋转木马亮起了温暖的灯光。", "Yóulèyuán de xuánzhuǎn mùmǎ liàngqǐle wēnnuǎnde dēngguāng", "Komidi putar di taman hiburan menyalakan lampu-lampu hangat.", hskLevel = 6)
                    ),
                    exercises = bab270Stage3Part1Exercises,
                    exercisesPart1 = bab270Stage3Part1Exercises,
                    exercisesPart2 = bab270Stage3Part2Exercises
                ),
                Lesson(
                    id = "u270_l4",
                    title = "Berlari, Berbelok & Berputar",
                    subtitle = "Kosakata 奔跑, 拐, 转",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 奔跑, 拐, 转.",
                    newWords = listOf(
                        Word("w270_10", "奔跑", "bēnpǎo", "berlari kencang", "Kosakata HSK 6", "小狗在绿油油的草坪上欢快地奔跑。", "Xiǎogǒu zài lǜyóuyóu de cǎopíng shàng huānkuàide bēnpǎo", "Anak anjing berlari riang di atas rumput yang hijau segar.", hskLevel = 6),
                        Word("w270_11", "拐", "guǎi", "berbelok", "Kosakata HSK 6", "小狗在绿油油的草坪上欢快地奔跑。", "Xiǎogǒu zài lǜyóuyóu de cǎopíng shàng huānkuàide bēnpǎo", "Anak anjing berlari riang di atas rumput yang hijau segar.", hskLevel = 6),
                        Word("w270_12", "转", "zhuàn", "berputar / jalan-jalan", "Kosakata HSK 6", "小狗在绿油油的草坪上欢快地奔跑。", "Xiǎogǒu zài lǜyóuyóu de cǎopíng shàng huānkuàide bēnpǎo", "Anak anjing berlari riang di atas rumput yang hijau segar.", hskLevel = 6)
                    ),
                    exercises = bab270Stage4Part1Exercises,
                    exercisesPart1 = bab270Stage4Part1Exercises,
                    exercisesPart2 = bab270Stage4Part2Exercises
                ),
                Lesson(
                    id = "u270_l5",
                    title = "Melipat, Membuka Mata & Menampung",
                    subtitle = "Kosakata 折, 睁, 盛",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 折, 睁, 盛.",
                    newWords = listOf(
                        Word("w270_13", "折", "zhé", "melipat / diskon", "Kosakata HSK 6", "妹妹灵巧地用彩纸折了一只千纸鹤。", "Mèimei língqiǎode yòng cǎizhǐ zhé le yìzhī qiānzhǐhè", "Adik dengan terampil melipat kertas warna menjadi bangau kertas.", hskLevel = 6),
                        Word("w270_14", "睁", "zhēng", "membuka mata", "Kosakata HSK 6", "妹妹灵巧地用彩纸折了一只千纸鹤。", "Mèimei língqiǎode yòng cǎizhǐ zhé le yìzhī qiānzhǐhè", "Adik dengan terampil melipat kertas warna menjadi bangau kertas.", hskLevel = 6),
                        Word("w270_15", "盛", "chéng", "menyendok / menampung", "Kosakata HSK 6", "妹妹灵巧地用彩纸折了一只千纸鹤。", "Mèimei língqiǎode yòng cǎizhǐ zhé le yìzhī qiānzhǐhè", "Adik dengan terampil melipat kertas warna menjadi bangau kertas.", hskLevel = 6)
                    ),
                    exercises = bab270Stage5Part1Exercises,
                    exercisesPart1 = bab270Stage5Part1Exercises,
                    exercisesPart2 = bab270Stage5Part2Exercises
                ),
                Lesson(
                    id = "u270_l6",
                    title = "Memainkan Musik, Menempuh Studi & Paman",
                    subtitle = "Kosakata 演奏, 就读, 舅舅",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 演奏, 就读, 舅舅.",
                    newWords = listOf(
                        Word("w270_16", "演奏", "yǎnzòu", "memainkan alat musik", "Kosakata HSK 6", "小提琴家在音乐厅精彩演奏了经典名曲。", "Xiǎotíqínjiā zài yīnyuètīng jīngcǎi yǎnzòu le jīngdiǎn míngqǔ", "Pemain biola memainkan karya klasik dengan memukau di gedung konser.", hskLevel = 6),
                        Word("w270_17", "就读", "jiùdú", "menempuh pendidikan di", "Kosakata HSK 6", "小提琴家在音乐厅精彩演奏了经典名曲。", "Xiǎotíqínjiā zài yīnyuètīng jīngcǎi yǎnzòu le jīngdiǎn míngqǔ", "Pemain biola memainkan karya klasik dengan memukau di gedung konser.", hskLevel = 6),
                        Word("w270_18", "舅舅", "jiùjiu", "paman (kakak/adik ibu)", "Kosakata HSK 6", "小提琴家在音乐厅精彩演奏了经典名曲。", "Xiǎotíqínjiā zài yīnyuètīng jīngcǎi yǎnzòu le jīngdiǎn míngqǔ", "Pemain biola memainkan karya klasik dengan memukau di gedung konser.", hskLevel = 6)
                    ),
                    exercises = bab270Stage6Part1Exercises,
                    exercisesPart1 = bab270Stage6Part1Exercises,
                    exercisesPart2 = bab270Stage6Part2Exercises
                ),
                Lesson(
                    id = "u270_l7",
                    title = "Sudut Ruangan & Penuaan",
                    subtitle = "Kosakata 角落, 衰老",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 角落, 衰老.",
                    newWords = listOf(
                        Word("w270_19", "角落", "jiǎoluò", "sudut / pojok", "Kosakata HSK 6", "咖啡馆安静的角落很适合看书和写字。", "Kāfēiguǎn ānjìngde jiǎoluò hěn shìhé kànshū hé xiězì", "Sudut kafe yang tenang sangat cocok untuk membaca dan menulis.", hskLevel = 6),
                        Word("w270_20", "衰老", "shuāilǎo", "menua / penuaan", "Kosakata HSK 6", "咖啡馆安静的角落很适合看书和写字。", "Kāfēiguǎn ānjìngde jiǎoluò hěn shìhé kànshū hé xiězì", "Sudut kafe yang tenang sangat cocok untuk membaca dan menulis.", hskLevel = 6)
                    ),
                    exercises = bab270Stage7Part1Exercises,
                    exercisesPart1 = bab270Stage7Part1Exercises,
                    exercisesPart2 = bab270Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_271",
            unitNumber = 271,
            title = "Penilaian Kritis, Analisis Mendalam & Objektivitas",
            subtitle = "Poin Kunci, Faktor Utama & Menimbang, Mendengarkan, Menyerap & Memungut Biaya, Peduli, Perhatian Hangat & Ramah Tamu, Prioritas, Keterkaitan & Hingga Tanggal",
            bannerTitle = "Penilaian Kritis, Analisis Mendalam & Objektivitas",
            emoji = "",
            level = "Level 271 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u271_n1", "Poin Kunci, Faktor Utama & Menimbang", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u271_l1"),
                PathNode("u271_n2", "Mendengarkan, Menyerap & Memungut Biaya", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u271_l2"),
                PathNode("u271_n3", "Peduli, Perhatian Hangat & Ramah Tamu", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u271_l3"),
                PathNode("u271_n4", "Prioritas, Keterkaitan & Hingga Tanggal", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u271_l4"),
                PathNode("u271_n5", "Pesimis, Memperberat & Meraih", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u271_l5"),
                PathNode("u271_n6", "Kepopuleran, Runcing & Mendukung", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u271_l6"),
                PathNode("u271_n7", "Bunga Krisan & Seruan Wah", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u271_l7"),
                PathNode("u271_n8", "Kuis Cerita Bab 271", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u271_l1"),
                PathNode("u271_n9", "Review & Checkpoint Bab 271", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u271_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u271_l1",
                    title = "Poin Kunci, Faktor Utama & Menimbang",
                    subtitle = "Kosakata 要点, 要素, 衡量",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 要点, 要素, 衡量.",
                    newWords = listOf(
                        Word("w271_1", "要点", "yàodiǎn", "poin utama", "Kosakata HSK 6", "会议结束前经理总结了三条核心要点。", "Huìyì jiéshùqián jīnglǐ zǒngjié le sāntiáo héxīn yàodiǎn", "Sebelum rapat usai, manajer merangkum tiga poin utama.", hskLevel = 6),
                        Word("w271_2", "要素", "yàosù", "unsur penting / faktor", "Kosakata HSK 6", "会议结束前经理总结了三条核心要点。", "Huìyì jiéshùqián jīnglǐ zǒngjié le sāntiáo héxīn yàodiǎn", "Sebelum rapat usai, manajer merangkum tiga poin utama.", hskLevel = 6),
                        Word("w271_3", "衡量", "héngliáng", "menimbang / mengukur", "Kosakata HSK 6", "会议结束前经理总结了三条核心要点。", "Huìyì jiéshùqián jīnglǐ zǒngjié le sāntiáo héxīn yàodiǎn", "Sebelum rapat usai, manajer merangkum tiga poin utama.", hskLevel = 6)
                    ),
                    exercises = bab271Stage1Part1Exercises,
                    exercisesPart1 = bab271Stage1Part1Exercises,
                    exercisesPart2 = bab271Stage1Part2Exercises
                ),
                Lesson(
                    id = "u271_l2",
                    title = "Mendengarkan, Menyerap & Memungut Biaya",
                    subtitle = "Kosakata 听取, 吸取, 收取",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 听取, 吸取, 收取.",
                    newWords = listOf(
                        Word("w271_4", "听取", "tīngqǔ", "mendengarkan masukan", "Kosakata HSK 6", "做决定前我们要虚心听取大家建议。", "Zuòjuédìng qián wǒmen yào xūxīn tīngqǔ dàjiā jiànyì", "Sebelum memutuskan, kita harus rendah hati mendengar saran semua orang.", hskLevel = 6),
                        Word("w271_5", "吸取", "xīqǔ", "menyerap pelajaran", "Kosakata HSK 6", "做决定前我们要虚心听取大家建议。", "Zuòjuédìng qián wǒmen yào xūxīn tīngqǔ dàjiā jiànyì", "Sebelum memutuskan, kita harus rendah hati mendengar saran semua orang.", hskLevel = 6),
                        Word("w271_6", "收取", "shōuqǔ", "memungut / mengenakan biaya", "Kosakata HSK 6", "做决定前我们要虚心听取大家建议。", "Zuòjuédìng qián wǒmen yào xūxīn tīngqǔ dàjiā jiànyì", "Sebelum memutuskan, kita harus rendah hati mendengar saran semua orang.", hskLevel = 6)
                    ),
                    exercises = bab271Stage2Part1Exercises,
                    exercisesPart1 = bab271Stage2Part1Exercises,
                    exercisesPart2 = bab271Stage2Part2Exercises
                ),
                Lesson(
                    id = "u271_l3",
                    title = "Peduli, Perhatian Hangat & Ramah Tamu",
                    subtitle = "Kosakata 关爱, 关怀, 好客",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 关爱, 关怀, 好客.",
                    newWords = listOf(
                        Word("w271_7", "关爱", "guān'ài", "menyayangi / peduli", "Kosakata HSK 6", "社区志愿者经常去关爱独居的老人。", "Shèqū zhìyuànzhě jīngcháng qù guān'ài dújū de lǎorén", "Relawan komunitas sering mengunjungi dan peduli pada lansia.", hskLevel = 6),
                        Word("w271_8", "关怀", "guānhuái", "perhatian hangat", "Kosakata HSK 6", "社区志愿者经常去关爱独居的老人。", "Shèqū zhìyuànzhě jīngcháng qù guān'ài dújū de lǎorén", "Relawan komunitas sering mengunjungi dan peduli pada lansia.", hskLevel = 6),
                        Word("w271_9", "好客", "hàokè", "ramah menyambut tamu", "Kosakata HSK 6", "社区志愿者经常去关爱独居的老人。", "Shèqū zhìyuànzhě jīngcháng qù guān'ài dújū de lǎorén", "Relawan komunitas sering mengunjungi dan peduli pada lansia.", hskLevel = 6)
                    ),
                    exercises = bab271Stage3Part1Exercises,
                    exercisesPart1 = bab271Stage3Part1Exercises,
                    exercisesPart2 = bab271Stage3Part2Exercises
                ),
                Lesson(
                    id = "u271_l4",
                    title = "Prioritas, Keterkaitan & Hingga Tanggal",
                    subtitle = "Kosakata 优先, 关联, 截至",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 优先, 关联, 截至.",
                    newWords = listOf(
                        Word("w271_10", "优先", "yōuxiān", "prioritas / diutamakan", "Kosakata HSK 6", "公交车上请优先给老人和孕妇让座。", "Gōngjiāochē shàngqǐng yōuxiān gěi lǎorén hé yùnfù ràngzuò", "Di dalam bus mohon utamakan memberi kursi kepada lansia dan ibu hamil.", hskLevel = 6),
                        Word("w271_11", "关联", "guānlián", "berkaitan / terhubung", "Kosakata HSK 6", "公交车上请优先给老人和孕妇让座。", "Gōngjiāochē shàngqǐng yōuxiān gěi lǎorén hé yùnfù ràngzuò", "Di dalam bus mohon utamakan memberi kursi kepada lansia dan ibu hamil.", hskLevel = 6),
                        Word("w271_12", "截至", "jiézhì", "hingga (waktu tertentu)", "Kosakata HSK 6", "公交车上请优先给老人和孕妇让座。", "Gōngjiāochē shàngqǐng yōuxiān gěi lǎorén hé yùnfù ràngzuò", "Di dalam bus mohon utamakan memberi kursi kepada lansia dan ibu hamil.", hskLevel = 6)
                    ),
                    exercises = bab271Stage4Part1Exercises,
                    exercisesPart1 = bab271Stage4Part1Exercises,
                    exercisesPart2 = bab271Stage4Part2Exercises
                ),
                Lesson(
                    id = "u271_l5",
                    title = "Pesimis, Memperberat & Meraih",
                    subtitle = "Kosakata 悲观, 加重, 夺取",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 悲观, 加重, 夺取.",
                    newWords = listOf(
                        Word("w271_13", "悲观", "bēiguān", "pesimis", "Kosakata HSK 6", "遇到困难别太悲观办法总比困难多。", "Yùdào kùnnan biétài bēiguān bànfǎ zǒngbǐ kùnnan duō", "Saat menemui kesulitan jangan terlalu pesimis, selalu ada jalan keluar.", hskLevel = 6),
                        Word("w271_14", "加重", "jiāzhòng", "memperberat / makin parah", "Kosakata HSK 6", "遇到困难别太悲观办法总比困难多。", "Yùdào kùnnan biétài bēiguān bànfǎ zǒngbǐ kùnnan duō", "Saat menemui kesulitan jangan terlalu pesimis, selalu ada jalan keluar.", hskLevel = 6),
                        Word("w271_15", "夺取", "duóqǔ", "meraih / merebut", "Kosakata HSK 6", "遇到困难别太悲观办法总比困难多。", "Yùdào kùnnan biétài bēiguān bànfǎ zǒngbǐ kùnnan duō", "Saat menemui kesulitan jangan terlalu pesimis, selalu ada jalan keluar.", hskLevel = 6)
                    ),
                    exercises = bab271Stage5Part1Exercises,
                    exercisesPart1 = bab271Stage5Part1Exercises,
                    exercisesPart2 = bab271Stage5Part2Exercises
                ),
                Lesson(
                    id = "u271_l6",
                    title = "Kepopuleran, Runcing & Mendukung",
                    subtitle = "Kosakata 热度, 尖, 支",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 热度, 尖, 支.",
                    newWords = listOf(
                        Word("w271_16", "热度", "rèdù", "tingkat kepopuleran / panas", "Kosakata HSK 6", "这部优质纪录片上映后热度一直很高。", "Zhèbù yōuzhì jìlùpiàn shàngyìng hòu rèdù yìzhí hěngāo", "Dokumenter bermutu ini popularitasnya terus tinggi sejak tayang.", hskLevel = 6),
                        Word("w271_17", "尖", "jiān", "runcing / tajam", "Kosakata HSK 6", "这部优质纪录片上映后热度一直很高。", "Zhèbù yōuzhì jìlùpiàn shàngyìng hòu rèdù yìzhí hěngāo", "Dokumenter bermutu ini popularitasnya terus tinggi sejak tayang.", hskLevel = 6),
                        Word("w271_18", "支", "zhī", "menopang / mendukung", "Kosakata HSK 6", "这部优质纪录片上映后热度一直很高。", "Zhèbù yōuzhì jìlùpiàn shàngyìng hòu rèdù yìzhí hěngāo", "Dokumenter bermutu ini popularitasnya terus tinggi sejak tayang.", hskLevel = 6)
                    ),
                    exercises = bab271Stage6Part1Exercises,
                    exercisesPart1 = bab271Stage6Part1Exercises,
                    exercisesPart2 = bab271Stage6Part2Exercises
                ),
                Lesson(
                    id = "u271_l7",
                    title = "Bunga Krisan & Seruan Wah",
                    subtitle = "Kosakata 菊花, 哇",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 菊花, 哇.",
                    newWords = listOf(
                        Word("w271_19", "菊花", "júhuā", "bunga krisan", "Kosakata HSK 6", "秋天公园里举办了盛大的菊花展览。", "Qiūtiān gōngyuán lǐ jǔbàn le shèngdàde júhuā zhǎnlǎn", "Di musim gugur taman mengadakan pameran bunga krisan yang meriah.", hskLevel = 6),
                        Word("w271_20", "哇", "wā", "wah / wow", "Kosakata HSK 6", "秋天公园里举办了盛大的菊花展览。", "Qiūtiān gōngyuán lǐ jǔbàn le shèngdàde júhuā zhǎnlǎn", "Di musim gugur taman mengadakan pameran bunga krisan yang meriah.", hskLevel = 6)
                    ),
                    exercises = bab271Stage7Part1Exercises,
                    exercisesPart1 = bab271Stage7Part1Exercises,
                    exercisesPart2 = bab271Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_272",
            unitNumber = 272,
            title = "Tindakan Strategis, Implementasi & Pengendalian",
            subtitle = "Memulai, Membuka & Merintis, Mempersiapkan, Menerapkan & Memenuhi, Memesan Khusus, Mendarat & Tertinggal, Menyentuh Hati, Merdu & Pencerahan",
            bannerTitle = "Tindakan Strategis, Implementasi & Pengendalian",
            emoji = "",
            level = "Level 272 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u272_n1", "Memulai, Membuka & Merintis", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u272_l1"),
                PathNode("u272_n2", "Mempersiapkan, Menerapkan & Memenuhi", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u272_l2"),
                PathNode("u272_n3", "Memesan Khusus, Mendarat & Tertinggal", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u272_l3"),
                PathNode("u272_n4", "Menyentuh Hati, Merdu & Pencerahan", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u272_l4"),
                PathNode("u272_n5", "Menggerakkan, Meluncurkan & Berkontribusi", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u272_l5"),
                PathNode("u272_n6", "Padat Bermakna, Menahan & Mengendalikan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u272_l6"),
                PathNode("u272_n7", "Meluncur & Tertinggal Benda", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u272_l7"),
                PathNode("u272_n8", "Kuis Cerita Bab 272", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u272_l1"),
                PathNode("u272_n9", "Review & Checkpoint Bab 272", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u272_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u272_l1",
                    title = "Memulai, Membuka & Merintis",
                    subtitle = "Kosakata 启动, 开启, 开创",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 启动, 开启, 开创.",
                    newWords = listOf(
                        Word("w272_1", "启动", "qǐdòng", "memulai / meluncurkan", "Kosakata HSK 6", "新地铁线路建设项目下月正式启动。", "Xīn dìtiě xiànlù jiànshè xiàngmù xiàyuè zhèngshì qǐdòng", "Proyek pembangunan jalur MRT baru resmi dimulai bulan depan.", hskLevel = 6),
                        Word("w272_2", "开启", "kāiqǐ", "membuka babak baru", "Kosakata HSK 6", "新地铁线路建设项目下月正式启动。", "Xīn dìtiě xiànlù jiànshè xiàngmù xiàyuè zhèngshì qǐdòng", "Proyek pembangunan jalur MRT baru resmi dimulai bulan depan.", hskLevel = 6),
                        Word("w272_3", "开创", "kāichuàng", "merintis / mempelopori", "Kosakata HSK 6", "新地铁线路建设项目下月正式启动。", "Xīn dìtiě xiànlù jiànshè xiàngmù xiàyuè zhèngshì qǐdòng", "Proyek pembangunan jalur MRT baru resmi dimulai bulan depan.", hskLevel = 6)
                    ),
                    exercises = bab272Stage1Part1Exercises,
                    exercisesPart1 = bab272Stage1Part1Exercises,
                    exercisesPart2 = bab272Stage1Part2Exercises
                ),
                Lesson(
                    id = "u272_l2",
                    title = "Mempersiapkan, Menerapkan & Memenuhi",
                    subtitle = "Kosakata 筹备, 推行, 履行",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 筹备, 推行, 履行.",
                    newWords = listOf(
                        Word("w272_4", "筹备", "chóubèi", "mempersiapkan acara", "Kosakata HSK 6", "为了这次婚礼他们提前半年开始筹备。", "Wèile zhècì hūnlǐ tāmen tíqián bànnián kāishǐ chóubèi", "Demi pernikahan ini, mereka mulai mempersiapkan sejak setengah tahun lalu.", hskLevel = 6),
                        Word("w272_5", "推行", "tuīxíng", "menerapkan kebijakan", "Kosakata HSK 6", "为了这次婚礼他们提前半年开始筹备。", "Wèile zhècì hūnlǐ tāmen tíqián bànnián kāishǐ chóubèi", "Demi pernikahan ini, mereka mulai mempersiapkan sejak setengah tahun lalu.", hskLevel = 6),
                        Word("w272_6", "履行", "lǚxíng", "menunaikan / memenuhi", "Kosakata HSK 6", "为了这次婚礼他们提前半年开始筹备。", "Wèile zhècì hūnlǐ tāmen tíqián bànnián kāishǐ chóubèi", "Demi pernikahan ini, mereka mulai mempersiapkan sejak setengah tahun lalu.", hskLevel = 6)
                    ),
                    exercises = bab272Stage2Part1Exercises,
                    exercisesPart1 = bab272Stage2Part1Exercises,
                    exercisesPart2 = bab272Stage2Part2Exercises
                ),
                Lesson(
                    id = "u272_l3",
                    title = "Memesan Khusus, Mendarat & Tertinggal",
                    subtitle = "Kosakata 定制, 落地, 落后",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 定制, 落地, 落后.",
                    newWords = listOf(
                        Word("w272_7", "定制", "dìngzhì", "pesan khusus (custom)", "Kosakata HSK 6", "我给妈妈定制了一个专属生日蛋糕。", "Wǒgěi māma dìngzhì le yígè zhuānshǔ shēngrì dàngāo", "Saya memesan khusus sebuah kue ulang tahun spesial untuk Ibu.", hskLevel = 6),
                        Word("w272_8", "落地", "luòdì", "mendarat / terealisasi", "Kosakata HSK 6", "我给妈妈定制了一个专属生日蛋糕。", "Wǒgěi māma dìngzhì le yígè zhuānshǔ shēngrì dàngāo", "Saya memesan khusus sebuah kue ulang tahun spesial untuk Ibu.", hskLevel = 6),
                        Word("w272_9", "落后", "luòhòu", "tertinggal / kalah langkah", "Kosakata HSK 6", "我给妈妈定制了一个专属生日蛋糕。", "Wǒgěi māma dìngzhì le yígè zhuānshǔ shēngrì dàngāo", "Saya memesan khusus sebuah kue ulang tahun spesial untuk Ibu.", hskLevel = 6)
                    ),
                    exercises = bab272Stage3Part1Exercises,
                    exercisesPart1 = bab272Stage3Part1Exercises,
                    exercisesPart2 = bab272Stage3Part2Exercises
                ),
                Lesson(
                    id = "u272_l4",
                    title = "Menyentuh Hati, Merdu & Pencerahan",
                    subtitle = "Kosakata 打动, 动听, 启示",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 打动, 动听, 启示.",
                    newWords = listOf(
                        Word("w272_10", "打动", "dǎdòng", "menyentuh hati", "Kosakata HSK 6", "他真诚的演讲深深打动了在场观众。", "Tāzhēnchéng de yǎnjiǎng shēnshēn dǎdòng le zàichǎng guānzhòng", "Pidatonya yang tulus menyentuh hati semua penonton yang hadir.", hskLevel = 6),
                        Word("w272_11", "动听", "dòngtīng", "merdu didengar", "Kosakata HSK 6", "他真诚的演讲深深打动了在场观众。", "Tāzhēnchéng de yǎnjiǎng shēnshēn dǎdòng le zàichǎng guānzhòng", "Pidatonya yang tulus menyentuh hati semua penonton yang hadir.", hskLevel = 6),
                        Word("w272_12", "启示", "qǐshì", "inspirasi / pencerahan", "Kosakata HSK 6", "他真诚的演讲深深打动了在场观众。", "Tāzhēnchéng de yǎnjiǎng shēnshēn dǎdòng le zàichǎng guānzhòng", "Pidatonya yang tulus menyentuh hati semua penonton yang hadir.", hskLevel = 6)
                    ),
                    exercises = bab272Stage4Part1Exercises,
                    exercisesPart1 = bab272Stage4Part1Exercises,
                    exercisesPart2 = bab272Stage4Part2Exercises
                ),
                Lesson(
                    id = "u272_l5",
                    title = "Menggerakkan, Meluncurkan & Berkontribusi",
                    subtitle = "Kosakata 调动, 发动, 出力",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 调动, 发动, 出力.",
                    newWords = listOf(
                        Word("w272_13", "调动", "diàodòng", "membangkitkan / memindah tugas", "Kosakata HSK 6", "有趣的课堂游戏充分调动了学生积极性。", "Yǒuqùde kètáng yóuxì chōngfèn diàodòng le xuésheng jījíxìng", "Permainan kelas yang seru membangkitkan semangat belajar siswa.", hskLevel = 6),
                        Word("w272_14", "发动", "fādòng", "menyalakan mesin / menggerakkan", "Kosakata HSK 6", "有趣的课堂游戏充分调动了学生积极性。", "Yǒuqùde kètáng yóuxì chōngfèn diàodòng le xuésheng jījíxìng", "Permainan kelas yang seru membangkitkan semangat belajar siswa.", hskLevel = 6),
                        Word("w272_15", "出力", "chūlì", "turut membantu tenaga", "Kosakata HSK 6", "有趣的课堂游戏充分调动了学生积极性。", "Yǒuqùde kètáng yóuxì chōngfèn diàodòng le xuésheng jījíxìng", "Permainan kelas yang seru membangkitkan semangat belajar siswa.", hskLevel = 6)
                    ),
                    exercises = bab272Stage5Part1Exercises,
                    exercisesPart1 = bab272Stage5Part1Exercises,
                    exercisesPart2 = bab272Stage5Part2Exercises
                ),
                Lesson(
                    id = "u272_l6",
                    title = "Padat Bermakna, Menahan & Mengendalikan",
                    subtitle = "Kosakata 充实, 抑制, 约束",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 充实, 抑制, 约束.",
                    newWords = listOf(
                        Word("w272_16", "充实", "chōngshí", "padat bermakna / kaya", "Kosakata HSK 6", "看书运动做饭这个周末过得非常充实。", "Kànshū yùndòng zuòfàn zhège zhōumò guòde fēicháng chōngshí", "Membaca, olahraga, dan memasak, akhir pekan ini sangat bermakna.", hskLevel = 6),
                        Word("w272_17", "抑制", "yìzhì", "menahan / menekan", "Kosakata HSK 6", "看书运动做饭这个周末过得非常充实。", "Kànshū yùndòng zuòfàn zhège zhōumò guòde fēicháng chōngshí", "Membaca, olahraga, dan memasak, akhir pekan ini sangat bermakna.", hskLevel = 6),
                        Word("w272_18", "约束", "yuēshù", "mengendalikan diri / aturan", "Kosakata HSK 6", "看书运动做饭这个周末过得非常充实。", "Kànshū yùndòng zuòfàn zhège zhōumò guòde fēicháng chōngshí", "Membaca, olahraga, dan memasak, akhir pekan ini sangat bermakna.", hskLevel = 6)
                    ),
                    exercises = bab272Stage6Part1Exercises,
                    exercisesPart1 = bab272Stage6Part1Exercises,
                    exercisesPart2 = bab272Stage6Part2Exercises
                ),
                Lesson(
                    id = "u272_l7",
                    title = "Meluncur & Tertinggal Benda",
                    subtitle = "Kosakata 滑行, 落",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 滑行, 落.",
                    newWords = listOf(
                        Word("w272_19", "滑行", "huáxíng", "meluncur di landasan/es", "Kosakata HSK 6", "飞机正在跑道上缓缓滑行准备起飞。", "Fēijī zhèngzài pǎodào shàng huǎnhuǎn huáxíng zhǔnbèi qǐfēi", "Pesawat sedang meluncur pelan di landasan bersiap lepas landas.", hskLevel = 6),
                        Word("w272_20", "落", "là", "tertinggal / lupa bawa", "Kosakata HSK 6", "飞机正在跑道上缓缓滑行准备起飞。", "Fēijī zhèngzài pǎodào shàng huǎnhuǎn huáxíng zhǔnbèi qǐfēi", "Pesawat sedang meluncur pelan di landasan bersiap lepas landas.", hskLevel = 6)
                    ),
                    exercises = bab272Stage7Part1Exercises,
                    exercisesPart1 = bab272Stage7Part1Exercises,
                    exercisesPart2 = bab272Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_273",
            unitNumber = 273,
            title = "Idiom Chengyu Kehidupan, Keberhasilan & Perjuangan",
            subtitle = "Peribahasa, Lancar Jaya & Multitalenta, Beribu-ribu, Setiap Rumah & Sama Persis, Serangkaian, Sejenis & Sesaat Angin, Optimis, Tidak Sampai & Tertipu",
            bannerTitle = "Idiom Chengyu Kehidupan, Keberhasilan & Perjuangan",
            emoji = "",
            level = "Level 273 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u273_n1", "Peribahasa, Lancar Jaya & Multitalenta", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u273_l1"),
                PathNode("u273_n2", "Beribu-ribu, Setiap Rumah & Sama Persis", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u273_l2"),
                PathNode("u273_n3", "Serangkaian, Sejenis & Sesaat Angin", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u273_l3"),
                PathNode("u273_n4", "Optimis, Tidak Sampai & Tertipu", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u273_l4"),
                PathNode("u273_n5", "Panggilan, Rupa & Awal Bulan", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u273_l5"),
                PathNode("u273_n6", "Menata, Menyeduh/Menuju & Kekurangan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u273_l6"),
                PathNode("u273_n7", "Anak di Bawah Umur & Karbon Dioksida", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u273_l7"),
                PathNode("u273_n8", "Kuis Cerita Bab 273", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u273_l1"),
                PathNode("u273_n9", "Review & Checkpoint Bab 273", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u273_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u273_l1",
                    title = "Peribahasa, Lancar Jaya & Multitalenta",
                    subtitle = "Kosakata 成语, 一帆风顺, 多才多艺",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 成语, 一帆风顺, 多才多艺.",
                    newWords = listOf(
                        Word("w273_1", "成语", "chéngyǔ", "idiom / peribahasa empat aksara", "Kosakata HSK 6", "积累常用成语能让中文表达更地道。", "Jīlěi chángyòng chéngyǔ néngràng Zhōngwén biǎodá gèng dìdào", "Mengumpulkan idiom umum membuat ungkapan Mandarin lebih alami.", hskLevel = 6),
                        Word("w273_2", "一帆风顺", "yīfānfēngshùn", "lancar jaya tanpa hambatan", "Kosakata HSK 6", "积累常用成语能让中文表达更地道。", "Jīlěi chángyòng chéngyǔ néngràng Zhōngwén biǎodá gèng dìdào", "Mengumpulkan idiom umum membuat ungkapan Mandarin lebih alami.", hskLevel = 6),
                        Word("w273_3", "多才多艺", "duōcáiduōyì", "serba bisa / multitalenta", "Kosakata HSK 6", "积累常用成语能让中文表达更地道。", "Jīlěi chángyòng chéngyǔ néngràng Zhōngwén biǎodá gèng dìdào", "Mengumpulkan idiom umum membuat ungkapan Mandarin lebih alami.", hskLevel = 6)
                    ),
                    exercises = bab273Stage1Part1Exercises,
                    exercisesPart1 = bab273Stage1Part1Exercises,
                    exercisesPart2 = bab273Stage1Part2Exercises
                ),
                Lesson(
                    id = "u273_l2",
                    title = "Beribu-ribu, Setiap Rumah & Sama Persis",
                    subtitle = "Kosakata 成千上万, 家家户户, 一模一样",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 成千上万, 家家户户, 一模一样.",
                    newWords = listOf(
                        Word("w273_4", "成千上万", "chéngqiānshàngwàn", "beribu-ribu / sangat banyak", "Kosakata HSK 6", "每年春天成千上万的游客来杭州赏花。", "Měinián chūntiān chéngqiānshàngwàn de yóukè lái Hángzhōu shǎnghuā", "Setiap musim semi beribu-ribu wisatawan datang ke Hangzhou menikmati bunga.", hskLevel = 6),
                        Word("w273_5", "家家户户", "jiājiāhùhù", "setiap rumah tangga", "Kosakata HSK 6", "每年春天成千上万的游客来杭州赏花。", "Měinián chūntiān chéngqiānshàngwàn de yóukè lái Hángzhōu shǎnghuā", "Setiap musim semi beribu-ribu wisatawan datang ke Hangzhou menikmati bunga.", hskLevel = 6),
                        Word("w273_6", "一模一样", "yīmúyīyàng", "sama persis / identik", "Kosakata HSK 6", "每年春天成千上万的游客来杭州赏花。", "Měinián chūntiān chéngqiānshàngwàn de yóukè lái Hángzhōu shǎnghuā", "Setiap musim semi beribu-ribu wisatawan datang ke Hangzhou menikmati bunga.", hskLevel = 6)
                    ),
                    exercises = bab273Stage2Part1Exercises,
                    exercisesPart1 = bab273Stage2Part1Exercises,
                    exercisesPart2 = bab273Stage2Part2Exercises
                ),
                Lesson(
                    id = "u273_l3",
                    title = "Serangkaian, Sejenis & Sesaat Angin",
                    subtitle = "Kosakata 一系列, 同类, 一阵",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 一系列, 同类, 一阵.",
                    newWords = listOf(
                        Word("w273_7", "一系列", "yíxìliè", "serangkaian", "Kosakata HSK 6", "学校为新生安排了一系列迎新活动。", "Xuéxiào wèi xīnshēng ānpái le yíxìliè yíngxīn huódòng", "Sekolah menyiapkan serangkaian acara penyambutan mahasiswa baru.", hskLevel = 6),
                        Word("w273_8", "同类", "tónglèi", "sejenis / kategori sama", "Kosakata HSK 6", "学校为新生安排了一系列迎新活动。", "Xuéxiào wèi xīnshēng ānpái le yíxìliè yíngxīn huódòng", "Sekolah menyiapkan serangkaian acara penyambutan mahasiswa baru.", hskLevel = 6),
                        Word("w273_9", "一阵", "yízhèn", "sebentar / seberkas", "Kosakata HSK 6", "学校为新生安排了一系列迎新活动。", "Xuéxiào wèi xīnshēng ānpái le yíxìliè yíngxīn huódòng", "Sekolah menyiapkan serangkaian acara penyambutan mahasiswa baru.", hskLevel = 6)
                    ),
                    exercises = bab273Stage3Part1Exercises,
                    exercisesPart1 = bab273Stage3Part1Exercises,
                    exercisesPart2 = bab273Stage3Part2Exercises
                ),
                Lesson(
                    id = "u273_l4",
                    title = "Optimis, Tidak Sampai & Tertipu",
                    subtitle = "Kosakata 看好, 不至于, 上当",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 看好, 不至于, 上当.",
                    newWords = listOf(
                        Word("w273_10", "看好", "kànhǎo", "optimis / menjagokan", "Kosakata HSK 6", "许多专家非常看好新能源产业的未来。", "Xǔduō zhuānjiā fēicháng kànhǎo xīnnéngyuán chǎnyè de wèilái", "Banyak pakar sangat optimis terhadap masa depan industri energi baru.", hskLevel = 6),
                        Word("w273_11", "不至于", "búzhìyú", "tidak sampai / masa sih", "Kosakata HSK 6", "许多专家非常看好新能源产业的未来。", "Xǔduō zhuānjiā fēicháng kànhǎo xīnnéngyuán chǎnyè de wèilái", "Banyak pakar sangat optimis terhadap masa depan industri energi baru.", hskLevel = 6),
                        Word("w273_12", "上当", "shàngdàng", "tertipu / kena tipu", "Kosakata HSK 6", "许多专家非常看好新能源产业的未来。", "Xǔduō zhuānjiā fēicháng kànhǎo xīnnéngyuán chǎnyè de wèilái", "Banyak pakar sangat optimis terhadap masa depan industri energi baru.", hskLevel = 6)
                    ),
                    exercises = bab273Stage4Part1Exercises,
                    exercisesPart1 = bab273Stage4Part1Exercises,
                    exercisesPart2 = bab273Stage4Part2Exercises
                ),
                Lesson(
                    id = "u273_l5",
                    title = "Panggilan, Rupa & Awal Bulan",
                    subtitle = "Kosakata 称呼, 模样, 上旬",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 称呼, 模样, 上旬.",
                    newWords = listOf(
                        Word("w273_13", "称呼", "chēnghu", "sapaan / memanggil", "Kosakata HSK 6", "您好请问我应该怎么称呼您呢。", "Nínhǎo qǐngwèn wǒ yīnggāi zěnme chēnghu nín ne", "Halo permisi, bagaimana saya sebaiknya menyapa Anda?", hskLevel = 6),
                        Word("w273_14", "模样", "múyàng", "penampilan / rupa", "Kosakata HSK 6", "您好请问我应该怎么称呼您呢。", "Nínhǎo qǐngwèn wǒ yīnggāi zěnme chēnghu nín ne", "Halo permisi, bagaimana saya sebaiknya menyapa Anda?", hskLevel = 6),
                        Word("w273_15", "上旬", "shàngxún", "awal bulan (tgl 1-10)", "Kosakata HSK 6", "您好请问我应该怎么称呼您呢。", "Nínhǎo qǐngwèn wǒ yīnggāi zěnme chēnghu nín ne", "Halo permisi, bagaimana saya sebaiknya menyapa Anda?", hskLevel = 6)
                    ),
                    exercises = bab273Stage5Part1Exercises,
                    exercisesPart1 = bab273Stage5Part1Exercises,
                    exercisesPart2 = bab273Stage5Part2Exercises
                ),
                Lesson(
                    id = "u273_l6",
                    title = "Menata, Menyeduh/Menuju & Kekurangan",
                    subtitle = "Kosakata 摆, 冲, 短缺",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 摆, 冲, 短缺.",
                    newWords = listOf(
                        Word("w273_16", "摆", "bǎi", "menata / meletakkan", "Kosakata HSK 6", "客厅茶几上摆着一盆新鲜的向日葵。", "Kètīng chájī shàng bǎi zhe yìpén xīnxiānde xiàngrìkuí", "Di atas meja tamu diletakkan sepot bunga matahari segar.", hskLevel = 6),
                        Word("w273_17", "冲", "chōng", "menyeduh / menuju", "Kosakata HSK 6", "客厅茶几上摆着一盆新鲜的向日葵。", "Kètīng chájī shàng bǎi zhe yìpén xīnxiānde xiàngrìkuí", "Di atas meja tamu diletakkan sepot bunga matahari segar.", hskLevel = 6),
                        Word("w273_18", "短缺", "duǎnquē", "kekurangan pasokan", "Kosakata HSK 6", "客厅茶几上摆着一盆新鲜的向日葵。", "Kètīng chájī shàng bǎi zhe yìpén xīnxiānde xiàngrìkuí", "Di atas meja tamu diletakkan sepot bunga matahari segar.", hskLevel = 6)
                    ),
                    exercises = bab273Stage6Part1Exercises,
                    exercisesPart1 = bab273Stage6Part1Exercises,
                    exercisesPart2 = bab273Stage6Part2Exercises
                ),
                Lesson(
                    id = "u273_l7",
                    title = "Anak di Bawah Umur & Karbon Dioksida",
                    subtitle = "Kosakata 未成年人, 二氧化碳",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 未成年人, 二氧化碳.",
                    newWords = listOf(
                        Word("w273_19", "未成年人", "wèichéngniánrén", "anak di bawah umur", "Kosakata HSK 6", "社会各界都应该共同保护未成年人成长。", "Shèhuì gèjiè dōu yīnggāi gòngtóng bǎohù wèichéngniánrén chéngzhǎng", "Seluruh lapisan masyarakat harus bersama melindungi tumbuh kembang anak.", hskLevel = 6),
                        Word("w273_20", "二氧化碳", "èryǎnghuàtàn", "karbon dioksida", "Kosakata HSK 6", "社会各界都应该共同保护未成年人成长。", "Shèhuì gèjiè dōu yīnggāi gòngtóng bǎohù wèichéngniánrén chéngzhǎng", "Seluruh lapisan masyarakat harus bersama melindungi tumbuh kembang anak.", hskLevel = 6)
                    ),
                    exercises = bab273Stage7Part1Exercises,
                    exercisesPart1 = bab273Stage7Part1Exercises,
                    exercisesPart2 = bab273Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_274",
            unitNumber = 274,
            title = "Idiom Chengyu Fenomena, Kejutan & Wawasan Umum",
            subtitle = "Sangat Krusial, Diketahui Umum & Segala Aspek, Kaget Bukan Main, Lautan Manusia & Gumam Sendiri, Mengetahui, Meninjau Kembali & Pemahaman, Menghargai, Menebus & Adapun",
            bannerTitle = "Idiom Chengyu Fenomena, Kejutan & Wawasan Umum",
            emoji = "",
            level = "Level 274 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u274_n1", "Sangat Krusial, Diketahui Umum & Segala Aspek", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u274_l1"),
                PathNode("u274_n2", "Kaget Bukan Main, Lautan Manusia & Gumam Sendiri", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u274_l2"),
                PathNode("u274_n3", "Mengetahui, Meninjau Kembali & Pemahaman", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u274_l3"),
                PathNode("u274_n4", "Menghargai, Menebus & Adapun", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u274_l4"),
                PathNode("u274_n5", "Makmur, Generasi Penerus & Orang Banyak", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u274_l5"),
                PathNode("u274_n6", "Melihat, Berdiri & Merekam Video", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u274_l6"),
                PathNode("u274_n7", "Hangat & Saus", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u274_l7"),
                PathNode("u274_n8", "Kuis Cerita Bab 274", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u274_l1"),
                PathNode("u274_n9", "Review & Checkpoint Bab 274", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u274_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u274_l1",
                    title = "Sangat Krusial, Diketahui Umum & Segala Aspek",
                    subtitle = "Kosakata 至关重要, 众所周知, 方方面面",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 至关重要, 众所周知, 方方面面.",
                    newWords = listOf(
                        Word("w274_1", "至关重要", "zhìguānzhòngyào", "sangat krusial / amat penting", "Kosakata HSK 6", "团队配合对比赛获胜至关重要。", "Tuánduì pèihé duì bǐsài huòshèng zhìguānzhòngyào", "Kekompakan tim sangat krusial bagi kemenangan pertandingan.", hskLevel = 6),
                        Word("w274_2", "众所周知", "zhòngsuǒzhōuzhī", "sebagaimana diketahui umum", "Kosakata HSK 6", "团队配合对比赛获胜至关重要。", "Tuánduì pèihé duì bǐsài huòshèng zhìguānzhòngyào", "Kekompakan tim sangat krusial bagi kemenangan pertandingan.", hskLevel = 6),
                        Word("w274_3", "方方面面", "fāngfāngmiànmiàn", "segala aspek / berbagai sisi", "Kosakata HSK 6", "团队配合对比赛获胜至关重要。", "Tuánduì pèihé duì bǐsài huòshèng zhìguānzhòngyào", "Kekompakan tim sangat krusial bagi kemenangan pertandingan.", hskLevel = 6)
                    ),
                    exercises = bab274Stage1Part1Exercises,
                    exercisesPart1 = bab274Stage1Part1Exercises,
                    exercisesPart2 = bab274Stage1Part2Exercises
                ),
                Lesson(
                    id = "u274_l2",
                    title = "Kaget Bukan Main, Lautan Manusia & Gumam Sendiri",
                    subtitle = "Kosakata 大吃一惊, 人山人海, 自言自语",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 大吃一惊, 人山人海, 自言自语.",
                    newWords = listOf(
                        Word("w274_4", "大吃一惊", "dàchīyījīng", "sangat terkejut", "Kosakata HSK 6", "看到老朋友突然出现我真是大吃一惊。", "Kàndào lǎopéngyou tūrán chūxiàn wǒ zhēnshì dàchīyījīng", "Melihat teman lama tiba-tiba muncul, saya sungguh sangat terkejut.", hskLevel = 6),
                        Word("w274_5", "人山人海", "rénshānrénhǎi", "lautan manusia / ramai sekali", "Kosakata HSK 6", "看到老朋友突然出现我真是大吃一惊。", "Kàndào lǎopéngyou tūrán chūxiàn wǒ zhēnshì dàchīyījīng", "Melihat teman lama tiba-tiba muncul, saya sungguh sangat terkejut.", hskLevel = 6),
                        Word("w274_6", "自言自语", "zìyánzìyǔ", "berbicara sendiri", "Kosakata HSK 6", "看到老朋友突然出现我真是大吃一惊。", "Kàndào lǎopéngyou tūrán chūxiàn wǒ zhēnshì dàchīyījīng", "Melihat teman lama tiba-tiba muncul, saya sungguh sangat terkejut.", hskLevel = 6)
                    ),
                    exercises = bab274Stage2Part1Exercises,
                    exercisesPart1 = bab274Stage2Part1Exercises,
                    exercisesPart2 = bab274Stage2Part2Exercises
                ),
                Lesson(
                    id = "u274_l3",
                    title = "Mengetahui, Meninjau Kembali & Pemahaman",
                    subtitle = "Kosakata 得知, 回顾, 认知",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 得知, 回顾, 认知.",
                    newWords = listOf(
                        Word("w274_7", "得知", "dézhī", "mendengar kabar / mengetahui", "Kosakata HSK 6", "得知好友结婚的好消息我立刻送上祝福。", "Dézhī hǎoyǒu jiéhūnde hǎoxiāoxi wǒ lìkè sòngshàng zhùfú", "Mengetahui kabar baik sahabat menikah, saya langsung mengirim ucapan selamat.", hskLevel = 6),
                        Word("w274_8", "回顾", "huígù", "mengenang / meninjau kembali", "Kosakata HSK 6", "得知好友结婚的好消息我立刻送上祝福。", "Dézhī hǎoyǒu jiéhūnde hǎoxiāoxi wǒ lìkè sòngshàng zhùfú", "Mengetahui kabar baik sahabat menikah, saya langsung mengirim ucapan selamat.", hskLevel = 6),
                        Word("w274_9", "认知", "rènzhī", "pemahaman / kognisi", "Kosakata HSK 6", "得知好友结婚的好消息我立刻送上祝福。", "Dézhī hǎoyǒu jiéhūnde hǎoxiāoxi wǒ lìkè sòngshàng zhùfú", "Mengetahui kabar baik sahabat menikah, saya langsung mengirim ucapan selamat.", hskLevel = 6)
                    ),
                    exercises = bab274Stage3Part1Exercises,
                    exercisesPart1 = bab274Stage3Part1Exercises,
                    exercisesPart2 = bab274Stage3Part2Exercises
                ),
                Lesson(
                    id = "u274_l4",
                    title = "Menghargai, Menebus & Adapun",
                    subtitle = "Kosakata 看重, 弥补, 至于",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 看重, 弥补, 至于.",
                    newWords = listOf(
                        Word("w274_10", "看重", "kànzhòng", "sangat menghargai / mementingkan", "Kosakata HSK 6", "公司招聘时非常看重候选人的团队精神。", "Gōngsī zhāopìnshí fēicháng kànzhòng hòuxuǎnrén de tuánduì jīngshén", "Saat merekrut, perusahaan sangat menghargai semangat kerja sama kandidat.", hskLevel = 6),
                        Word("w274_11", "弥补", "míbǔ", "menebus / menutupi kekurangan", "Kosakata HSK 6", "公司招聘时非常看重候选人的团队精神。", "Gōngsī zhāopìnshí fēicháng kànzhòng hòuxuǎnrén de tuánduì jīngshén", "Saat merekrut, perusahaan sangat menghargai semangat kerja sama kandidat.", hskLevel = 6),
                        Word("w274_12", "至于", "zhìyú", "adapun / mengenai", "Kosakata HSK 6", "公司招聘时非常看重候选人的团队精神。", "Gōngsī zhāopìnshí fēicháng kànzhòng hòuxuǎnrén de tuánduì jīngshén", "Saat merekrut, perusahaan sangat menghargai semangat kerja sama kandidat.", hskLevel = 6)
                    ),
                    exercises = bab274Stage4Part1Exercises,
                    exercisesPart1 = bab274Stage4Part1Exercises,
                    exercisesPart2 = bab274Stage4Part2Exercises
                ),
                Lesson(
                    id = "u274_l5",
                    title = "Makmur, Generasi Penerus & Orang Banyak",
                    subtitle = "Kosakata 富裕, 后人, 众人",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 富裕, 后人, 众人.",
                    newWords = listOf(
                        Word("w274_13", "富裕", "fùyù", "makmur / sejahtera", "Kosakata HSK 6", "经过多年发展这个小村庄变得越来越富裕。", "Jīngguò duōnián fāzhǎn zhège xiǎocūnzhuāng biànde yuèláiyuè fùyù", "Setelah berkembang bertahun-tahun, desa kecil ini menjadi makin makmur.", hskLevel = 6),
                        Word("w274_14", "后人", "hòurén", "generasi penerus", "Kosakata HSK 6", "经过多年发展这个小村庄变得越来越富裕。", "Jīngguò duōnián fāzhǎn zhège xiǎocūnzhuāng biànde yuèláiyuè fùyù", "Setelah berkembang bertahun-tahun, desa kecil ini menjadi makin makmur.", hskLevel = 6),
                        Word("w274_15", "众人", "zhòngrén", "orang banyak / semua orang", "Kosakata HSK 6", "经过多年发展这个小村庄变得越来越富裕。", "Jīngguò duōnián fāzhǎn zhège xiǎocūnzhuāng biànde yuèláiyuè fùyù", "Setelah berkembang bertahun-tahun, desa kecil ini menjadi makin makmur.", hskLevel = 6)
                    ),
                    exercises = bab274Stage5Part1Exercises,
                    exercisesPart1 = bab274Stage5Part1Exercises,
                    exercisesPart2 = bab274Stage5Part2Exercises
                ),
                Lesson(
                    id = "u274_l6",
                    title = "Melihat, Berdiri & Merekam Video",
                    subtitle = "Kosakata 瞧, 立, 摄像",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 瞧, 立, 摄像.",
                    newWords = listOf(
                        Word("w274_16", "瞧", "qiáo", "lihatlah / menengok", "Kosakata HSK 6", "快瞧窗外天空中出现了一道漂亮的彩虹。", "Kuài qiáo chuāngwài tiānkōngzhōng chūxiànle yídào piàoliangde cǎihóng", "Cepat lihat ke luar jendela, di langit muncul pelangi yang indah!", hskLevel = 6),
                        Word("w274_17", "立", "lì", "berdiri / memasang", "Kosakata HSK 6", "快瞧窗外天空中出现了一道漂亮的彩虹。", "Kuài qiáo chuāngwài tiānkōngzhōng chūxiànle yídào piàoliangde cǎihóng", "Cepat lihat ke luar jendela, di langit muncul pelangi yang indah!", hskLevel = 6),
                        Word("w274_18", "摄像", "shèxiàng", "merekam video", "Kosakata HSK 6", "快瞧窗外天空中出现了一道漂亮的彩虹。", "Kuài qiáo chuāngwài tiānkōngzhōng chūxiànle yídào piàoliangde cǎihóng", "Cepat lihat ke luar jendela, di langit muncul pelangi yang indah!", hskLevel = 6)
                    ),
                    exercises = bab274Stage6Part1Exercises,
                    exercisesPart1 = bab274Stage6Part1Exercises,
                    exercisesPart2 = bab274Stage6Part2Exercises
                ),
                Lesson(
                    id = "u274_l7",
                    title = "Hangat & Saus",
                    subtitle = "Kosakata 暖, 酱",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 暖, 酱.",
                    newWords = listOf(
                        Word("w274_19", "暖", "nuǎn", "hangat", "Kosakata HSK 6", "冬天晒着太阳喝热茶心里暖烘烘的。", "Dōngtiān shàizhe tàiyánghē rèchá xīnlǐ nuǎn hōnghōng de", "Musim dingin berjemur sambil minum teh panas, hati terasa hangat sekali.", hskLevel = 6),
                        Word("w274_20", "酱", "jiàng", "saus / selai", "Kosakata HSK 6", "冬天晒着太阳喝热茶心里暖烘烘的。", "Dōngtiān shàizhe tàiyánghē rèchá xīnlǐ nuǎn hōnghōng de", "Musim dingin berjemur sambil minum teh panas, hati terasa hangat sekali.", hskLevel = 6)
                    ),
                    exercises = bab274Stage7Part1Exercises,
                    exercisesPart1 = bab274Stage7Part1Exercises,
                    exercisesPart2 = bab274Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_275",
            unitNumber = 275,
            title = "Grand Sintesis New HSK 6: Penguasaan Bahasa Tingkat Mahir",
            subtitle = "Menguasai Mahir, Konsisten & Tingkatan, Puncak, Puncak Gunung & Garis Finis, Kutub Utara, Antartika & Dua Kutub, Akhir Tahun, Tahun-Tahun Lalu & Akhir Bulan",
            bannerTitle = "Grand Sintesis New HSK 6: Penguasaan Bahasa Tingkat Mahir",
            emoji = "",
            level = "Level 275 (HSK 6)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u275_n1", "Menguasai Mahir, Konsisten & Tingkatan", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u275_l1"),
                PathNode("u275_n2", "Puncak, Puncak Gunung & Garis Finis", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u275_l2"),
                PathNode("u275_n3", "Kutub Utara, Antartika & Dua Kutub", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u275_l3"),
                PathNode("u275_n4", "Akhir Tahun, Tahun-Tahun Lalu & Akhir Bulan", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u275_l4"),
                PathNode("u275_n5", "Atasan, Yang & Maka/Sedangkan", Color(0xFF1565C0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u275_l5"),
                PathNode("u275_n6", "Baik...Maupun, Sanggup & Bulir", Color(0xFF1565C0), NodeIconType.CAP, isCompleted = false, lessonId = "u275_l6"),
                PathNode("u275_n7", "Partikel Seru 'La' & Penegas 'Ma'", Color(0xFF1565C0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u275_l7"),
                PathNode("u275_n8", "Kuis Cerita Bab 275", Color(0xFF1565C0), NodeIconType.BOOK, isCompleted = false, lessonId = "u275_l1"),
                PathNode("u275_n9", "Review & Checkpoint Bab 275", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u275_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u275_l1",
                    title = "Menguasai Mahir, Konsisten & Tingkatan",
                    subtitle = "Kosakata 精通, 一贯, 层次",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 精通, 一贯, 层次.",
                    newWords = listOf(
                        Word("w275_1", "精通", "jīngtōng", "menguasai dengan mahir", "Kosakata HSK 6", "她不仅精通中文还熟练掌握了日语。", "Tābùjǐn jīngtōng Zhōngwén hái shúliàn zhǎngwò le Rìyǔ", "Dia tidak hanya mahir bahasa Mandarin, juga fasih berbahasa Jepang.", hskLevel = 6),
                        Word("w275_2", "一贯", "yíguàn", "konsisten / selalu", "Kosakata HSK 6", "她不仅精通中文还熟练掌握了日语。", "Tābùjǐn jīngtōng Zhōngwén hái shúliàn zhǎngwò le Rìyǔ", "Dia tidak hanya mahir bahasa Mandarin, juga fasih berbahasa Jepang.", hskLevel = 6),
                        Word("w275_3", "层次", "céngcì", "tingkatan / lapisan", "Kosakata HSK 6", "她不仅精通中文还熟练掌握了日语。", "Tābùjǐn jīngtōng Zhōngwén hái shúliàn zhǎngwò le Rìyǔ", "Dia tidak hanya mahir bahasa Mandarin, juga fasih berbahasa Jepang.", hskLevel = 6)
                    ),
                    exercises = bab275Stage1Part1Exercises,
                    exercisesPart1 = bab275Stage1Part1Exercises,
                    exercisesPart2 = bab275Stage1Part2Exercises
                ),
                Lesson(
                    id = "u275_l2",
                    title = "Puncak, Puncak Gunung & Garis Finis",
                    subtitle = "Kosakata 高峰, 山峰, 终点",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 高峰, 山峰, 终点.",
                    newWords = listOf(
                        Word("w275_4", "高峰", "gāofēng", "puncak / jam sibuk", "Kosakata HSK 6", "早上八点是上班交通高峰容易堵车。", "Zǎoshang bādiǎn shì shàngbān jiāotōng gāofēng róngyì dǔchē", "Pukul delapan pagi adalah jam sibuk berangkat kerja, mudah macet.", hskLevel = 6),
                        Word("w275_5", "山峰", "shānfēng", "puncak gunung", "Kosakata HSK 6", "早上八点是上班交通高峰容易堵车。", "Zǎoshang bādiǎn shì shàngbān jiāotōng gāofēng róngyì dǔchē", "Pukul delapan pagi adalah jam sibuk berangkat kerja, mudah macet.", hskLevel = 6),
                        Word("w275_6", "终点", "zhōngdiǎn", "titik akhir / garis finis", "Kosakata HSK 6", "早上八点是上班交通高峰容易堵车。", "Zǎoshang bādiǎn shì shàngbān jiāotōng gāofēng róngyì dǔchē", "Pukul delapan pagi adalah jam sibuk berangkat kerja, mudah macet.", hskLevel = 6)
                    ),
                    exercises = bab275Stage2Part1Exercises,
                    exercisesPart1 = bab275Stage2Part1Exercises,
                    exercisesPart2 = bab275Stage2Part2Exercises
                ),
                Lesson(
                    id = "u275_l3",
                    title = "Kutub Utara, Antartika & Dua Kutub",
                    subtitle = "Kosakata 北极, 南极洲, 两极",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 北极, 南极洲, 两极.",
                    newWords = listOf(
                        Word("w275_7", "北极", "běijí", "Kutub Utara", "Kosakata HSK 6", "去北极亲眼看一次极光是我的梦想。", "Qùběijí qīnyǎn kàn yícì jíguāng shìwǒ de mèngxiǎng", "Pergi ke Kutub Utara melihat aurora langsung adalah impian saya.", hskLevel = 6),
                        Word("w275_8", "南极洲", "Nánjízhōu", "Benua Antartika", "Kosakata HSK 6", "去北极亲眼看一次极光是我的梦想。", "Qùběijí qīnyǎn kàn yícì jíguāng shìwǒ de mèngxiǎng", "Pergi ke Kutub Utara melihat aurora langsung adalah impian saya.", hskLevel = 6),
                        Word("w275_9", "两极", "liǎngjí", "kedua kutub bumi", "Kosakata HSK 6", "去北极亲眼看一次极光是我的梦想。", "Qùběijí qīnyǎn kàn yícì jíguāng shìwǒ de mèngxiǎng", "Pergi ke Kutub Utara melihat aurora langsung adalah impian saya.", hskLevel = 6)
                    ),
                    exercises = bab275Stage3Part1Exercises,
                    exercisesPart1 = bab275Stage3Part1Exercises,
                    exercisesPart2 = bab275Stage3Part2Exercises
                ),
                Lesson(
                    id = "u275_l4",
                    title = "Akhir Tahun, Tahun-Tahun Lalu & Akhir Bulan",
                    subtitle = "Kosakata 年终, 往年, 下旬",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 年终, 往年, 下旬.",
                    newWords = listOf(
                        Word("w275_10", "年终", "niánzhōng", "akhir tahun", "Kosakata HSK 6", "发了年终奖金后我给父母买了新衣服。", "Fāle niánzhōng jiǎngjīn hòuwǒ gěi fùmǔ mǎile xīnyīfu", "Setelah bonus akhir tahun cair, saya membelikan baju baru untuk orang tua.", hskLevel = 6),
                        Word("w275_11", "往年", "wǎngnián", "tahun-tahun sebelumnya", "Kosakata HSK 6", "发了年终奖金后我给父母买了新衣服。", "Fāle niánzhōng jiǎngjīn hòuwǒ gěi fùmǔ mǎile xīnyīfu", "Setelah bonus akhir tahun cair, saya membelikan baju baru untuk orang tua.", hskLevel = 6),
                        Word("w275_12", "下旬", "xiàxún", "akhir bulan (tgl 21-31)", "Kosakata HSK 6", "发了年终奖金后我给父母买了新衣服。", "Fāle niánzhōng jiǎngjīn hòuwǒ gěi fùmǔ mǎile xīnyīfu", "Setelah bonus akhir tahun cair, saya membelikan baju baru untuk orang tua.", hskLevel = 6)
                    ),
                    exercises = bab275Stage4Part1Exercises,
                    exercisesPart1 = bab275Stage4Part1Exercises,
                    exercisesPart2 = bab275Stage4Part2Exercises
                ),
                Lesson(
                    id = "u275_l5",
                    title = "Atasan, Yang & Maka/Sedangkan",
                    subtitle = "Kosakata 上级, 所, 则",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 上级, 所, 则.",
                    newWords = listOf(
                        Word("w275_13", "上级", "shàngjí", "atasan / tingkat atas", "Kosakata HSK 6", "这个创新提案很快获得了上级的批准。", "Zhège chuàngxīn tí'àn hěnkuài huòdéle shàngjí de pīzhǔn", "Proposal inovasi ini segera mendapat persetujuan dari atasan.", hskLevel = 6),
                        Word("w275_14", "所", "suǒ", "yang (partikel kata kerja)", "Kosakata HSK 6", "这个创新提案很快获得了上级的批准。", "Zhège chuàngxīn tí'àn hěnkuài huòdéle shàngjí de pīzhǔn", "Proposal inovasi ini segera mendapat persetujuan dari atasan.", hskLevel = 6),
                        Word("w275_15", "则", "zé", "sedangkan / maka", "Kosakata HSK 6", "这个创新提案很快获得了上级的批准。", "Zhège chuàngxīn tí'àn hěnkuài huòdéle shàngjí de pīzhǔn", "Proposal inovasi ini segera mendapat persetujuan dari atasan.", hskLevel = 6)
                    ),
                    exercises = bab275Stage5Part1Exercises,
                    exercisesPart1 = bab275Stage5Part1Exercises,
                    exercisesPart2 = bab275Stage5Part2Exercises
                ),
                Lesson(
                    id = "u275_l6",
                    title = "Baik...Maupun, Sanggup & Bulir",
                    subtitle = "Kosakata 也好, 得了, 粒",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 也好, 得了, 粒.",
                    newWords = listOf(
                        Word("w275_16", "也好", "yěhǎo", "baik... maupun... / boleh juga", "Kosakata HSK 6", "喝茶也好喝咖啡也好只要开心就行。", "Hēchá yěhǎo hē kāfēi yěhǎo zhǐyào kāixīn jiùxíng", "Minum teh boleh, minum kopi juga boleh, asal senang saja.", hskLevel = 6),
                        Word("w275_17", "得了", "déle", "sanggup / bisa dilakukan", "Kosakata HSK 6", "喝茶也好喝咖啡也好只要开心就行。", "Hēchá yěhǎo hē kāfēi yěhǎo zhǐyào kāixīn jiùxíng", "Minum teh boleh, minum kopi juga boleh, asal senang saja.", hskLevel = 6),
                        Word("w275_18", "粒", "lì", "butir / bulir", "Kosakata HSK 6", "喝茶也好喝咖啡也好只要开心就行。", "Hēchá yěhǎo hē kāfēi yěhǎo zhǐyào kāixīn jiùxíng", "Minum teh boleh, minum kopi juga boleh, asal senang saja.", hskLevel = 6)
                    ),
                    exercises = bab275Stage6Part1Exercises,
                    exercisesPart1 = bab275Stage6Part1Exercises,
                    exercisesPart2 = bab275Stage6Part2Exercises
                ),
                Lesson(
                    id = "u275_l7",
                    title = "Partikel Seru 'La' & Penegas 'Ma'",
                    subtitle = "Kosakata 啦, 嘛",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 啦, 嘛.",
                    newWords = listOf(
                        Word("w275_19", "啦", "la", "lah / deh (partikel ceria)", "Kosakata HSK 6", "太棒啦我们终于学完全部六级课程啦。", "Tàibàngla wǒmen zhōngyú xuéwán quánbù liùjí kèchéng la", "Hebat sekali, kita akhirnya menyelesaikan seluruh kursus HSK 6!", hskLevel = 6),
                        Word("w275_20", "嘛", "ma", "dong / kan (partikel penegas)", "Kosakata HSK 6", "太棒啦我们终于学完全部六级课程啦。", "Tàibàngla wǒmen zhōngyú xuéwán quánbù liùjí kèchéng la", "Hebat sekali, kita akhirnya menyelesaikan seluruh kursus HSK 6!", hskLevel = 6)
                    ),
                    exercises = bab275Stage7Part1Exercises,
                    exercisesPart1 = bab275Stage7Part1Exercises,
                    exercisesPart2 = bab275Stage7Part2Exercises
                )
            )
        )
)
