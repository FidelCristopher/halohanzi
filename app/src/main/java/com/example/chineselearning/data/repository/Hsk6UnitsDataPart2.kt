package com.example.chineselearning.data.repository

import androidx.compose.ui.graphics.Color
import com.example.chineselearning.data.model.Lesson
import com.example.chineselearning.data.model.NodeIconType
import com.example.chineselearning.data.model.PathNode
import com.example.chineselearning.data.model.UnitCourse
import com.example.chineselearning.data.model.Word

/**
 * HaloHanzi New HSK 6 Units — Part 2 (Bab 231 - Bab 275, owned by dev1).
 */
val hsk6UnitsPart2: List<UnitCourse> by lazy {
    val stories = LearningRepository.stories
    listOf(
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
        )
    )
}
