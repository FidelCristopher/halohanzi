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
        ),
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
        )
    )
}
