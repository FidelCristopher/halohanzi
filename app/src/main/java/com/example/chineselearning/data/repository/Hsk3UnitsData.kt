package com.example.chineselearning.data.repository

import androidx.compose.ui.graphics.Color
import com.example.chineselearning.data.model.Lesson
import com.example.chineselearning.data.model.NodeIconType
import com.example.chineselearning.data.model.PathNode
import com.example.chineselearning.data.model.UnitCourse
import com.example.chineselearning.data.model.Word

val hsk3Units: List<UnitCourse> by lazy {
    val stories = LearningRepository.stories
    listOf(
        // BAB 31: Keluarga, Pasangan Hidup, Kerabat & Hubungan Sosial (家庭亲属、婚姻配偶与社会人际)
        UnitCourse(
            id = "unit_31",
            unitNumber = 31,
            title = "Keluarga & Relasi Sosial",
            subtitle = "Pasangan & Pernikahan, Saudara, Bibi & Paman, Orang Dewasa, Lansia & Pria, Wanita, Pemuda & Pemudi",
            bannerTitle = "Keluarga & Relasi Sosial",
            emoji = "",
            level = "Level 31 (HSK 3)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u31_n1", "Pasangan & Pernikahan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u31_l1"),
                PathNode("u31_n2", "Saudara, Bibi & Paman", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u31_l2"),
                PathNode("u31_n3", "Orang Dewasa, Lansia & Pria", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u31_l3"),
                PathNode("u31_n4", "Wanita, Pemuda & Pemudi", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u31_l4"),
                PathNode("u31_n5", "Tetangga, Orang Lain & Kita", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u31_l5"),
                PathNode("u31_n6", "Di Sisi, Bertemu & Merawat", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u31_l6"),
                PathNode("u31_n7", "Peduli & Hubungan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u31_l7"),
                PathNode("u31_n8", "Kuis Cerita Bab 31", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u31_l1"),
                PathNode("u31_n9", "Review & Checkpoint Bab 31", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u31_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u31_l1",
                    title = "Pasangan & Pernikahan",
                    subtitle = "Kosakata 爱人, 夫妻, 结婚",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 爱人, 夫妻, 结婚.",
                    newWords = listOf(
                        Word("w31_1", "爱人", "àiren", "pasangan hidup", "Kosakata HSK 3", "他是我爱人。", "Tā shì wǒ àiren", "Dia adalah pasangan hidup saya.", hskLevel = 3),
                        Word("w31_2", "夫妻", "fūqī", "suami istri", "Kosakata HSK 3", "他是我爱人。", "Tā shì wǒ àiren", "Dia adalah pasangan hidup saya.", hskLevel = 3),
                        Word("w31_3", "结婚", "jiéhūn", "menikah", "Kosakata HSK 3", "他是我爱人。", "Tā shì wǒ àiren", "Dia adalah pasangan hidup saya.", hskLevel = 3)
                    ),
                    exercises = bab31Stage1Part1Exercises,
                    exercisesPart1 = bab31Stage1Part1Exercises,
                    exercisesPart2 = bab31Stage1Part2Exercises
                ),
                Lesson(
                    id = "u31_l2",
                    title = "Saudara, Bibi & Paman",
                    subtitle = "Kosakata 姐妹, 阿姨, 叔叔",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 姐妹, 阿姨, 叔叔.",
                    newWords = listOf(
                        Word("w31_4", "姐妹", "jiěmèi", "saudara perempuan", "Kosakata HSK 3", "她们是亲姐妹。", "Tāmen shì qīn jiěmèi", "Mereka adalah kakak beradik kandung.", hskLevel = 3),
                        Word("w31_5", "阿姨", "āyí", "bibi / tante", "Kosakata HSK 3", "她们是亲姐妹。", "Tāmen shì qīn jiěmèi", "Mereka adalah kakak beradik kandung.", hskLevel = 3),
                        Word("w31_6", "叔叔", "shūshu", "paman / om", "Kosakata HSK 3", "她们是亲姐妹。", "Tāmen shì qīn jiěmèi", "Mereka adalah kakak beradik kandung.", hskLevel = 3)
                    ),
                    exercises = bab31Stage2Part1Exercises,
                    exercisesPart1 = bab31Stage2Part1Exercises,
                    exercisesPart2 = bab31Stage2Part2Exercises
                ),
                Lesson(
                    id = "u31_l3",
                    title = "Orang Dewasa, Lansia & Pria",
                    subtitle = "Kosakata 大人, 老人, 男人",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 大人, 老人, 男人.",
                    newWords = listOf(
                        Word("w31_7", "大人", "dàren", "orang dewasa", "Kosakata HSK 3", "坐车要照顾老人。", "Zuòchē yào zhàogù lǎorén", "Saat naik kendaraan harus mendahulukan lansia.", hskLevel = 3),
                        Word("w31_8", "老人", "lǎorén", "orang lanjut usia", "Kosakata HSK 3", "坐车要照顾老人。", "Zuòchē yào zhàogù lǎorén", "Saat naik kendaraan harus mendahulukan lansia.", hskLevel = 3),
                        Word("w31_9", "男人", "nánrén", "pria", "Kosakata HSK 3", "坐车要照顾老人。", "Zuòchē yào zhàogù lǎorén", "Saat naik kendaraan harus mendahulukan lansia.", hskLevel = 3)
                    ),
                    exercises = bab31Stage3Part1Exercises,
                    exercisesPart1 = bab31Stage3Part1Exercises,
                    exercisesPart2 = bab31Stage3Part2Exercises
                ),
                Lesson(
                    id = "u31_l4",
                    title = "Wanita, Pemuda & Pemudi",
                    subtitle = "Kosakata 女人, 男生, 女生",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 女人, 男生, 女生.",
                    newWords = listOf(
                        Word("w31_10", "女人", "nǚrén", "wanita", "Kosakata HSK 3", "我们班女生很多。", "Wǒmen bān nǚshēng hěn duō", "Di kelas kami siswi perempuannya banyak.", hskLevel = 3),
                        Word("w31_11", "男生", "nánshēng", "siswa/pemuda laki-laki", "Kosakata HSK 3", "我们班女生很多。", "Wǒmen bān nǚshēng hěn duō", "Di kelas kami siswi perempuannya banyak.", hskLevel = 3),
                        Word("w31_12", "女生", "nǚshēng", "siswi/pemudi perempuan", "Kosakata HSK 3", "我们班女生很多。", "Wǒmen bān nǚshēng hěn duō", "Di kelas kami siswi perempuannya banyak.", hskLevel = 3)
                    ),
                    exercises = bab31Stage4Part1Exercises,
                    exercisesPart1 = bab31Stage4Part1Exercises,
                    exercisesPart2 = bab31Stage4Part2Exercises
                ),
                Lesson(
                    id = "u31_l5",
                    title = "Tetangga, Orang Lain & Kita",
                    subtitle = "Kosakata 邻居, 别人, 咱们",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 邻居, 别人, 咱们.",
                    newWords = listOf(
                        Word("w31_13", "邻居", "línjū", "tetangga", "Kosakata HSK 3", "我们邻居非常友好。", "Wǒmen línjū fēicháng yǒuhǎo", "Tetangga kami sangat ramah.", hskLevel = 3),
                        Word("w31_14", "别人", "biérén", "orang lain", "Kosakata HSK 3", "我们邻居非常友好。", "Wǒmen línjū fēicháng yǒuhǎo", "Tetangga kami sangat ramah.", hskLevel = 3),
                        Word("w31_15", "咱们", "zánmen", "kita (akrab)", "Kosakata HSK 3", "我们邻居非常友好。", "Wǒmen línjū fēicháng yǒuhǎo", "Tetangga kami sangat ramah.", hskLevel = 3)
                    ),
                    exercises = bab31Stage5Part1Exercises,
                    exercisesPart1 = bab31Stage5Part1Exercises,
                    exercisesPart2 = bab31Stage5Part2Exercises
                ),
                Lesson(
                    id = "u31_l6",
                    title = "Di Sisi, Bertemu & Merawat",
                    subtitle = "Kosakata 身边, 见面, 照顾",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 身边, 见面, 照顾.",
                    newWords = listOf(
                        Word("w31_16", "身边", "shēnbiān", "di sisi / di sekitar", "Kosakata HSK 3", "好久没见面了。", "Hǎojiǔ méi jiànmiàn le", "Sudah lama sekali tidak bertemu.", hskLevel = 3),
                        Word("w31_17", "见面", "jiànmiàn", "bertemu", "Kosakata HSK 3", "好久没见面了。", "Hǎojiǔ méi jiànmiàn le", "Sudah lama sekali tidak bertemu.", hskLevel = 3),
                        Word("w31_18", "照顾", "zhàogù", "merawat / menjaga", "Kosakata HSK 3", "好久没见面了。", "Hǎojiǔ méi jiànmiàn le", "Sudah lama sekali tidak bertemu.", hskLevel = 3)
                    ),
                    exercises = bab31Stage6Part1Exercises,
                    exercisesPart1 = bab31Stage6Part1Exercises,
                    exercisesPart2 = bab31Stage6Part2Exercises
                ),
                Lesson(
                    id = "u31_l7",
                    title = "Peduli & Hubungan",
                    subtitle = "Kosakata 关心, 关系",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 关心, 关系.",
                    newWords = listOf(
                        Word("w31_19", "关心", "guānxīn", "peduli / memperhatikan", "Kosakata HSK 3", "谢谢你一直关心我。", "Xièxie nǐ yìzhí guānxīn wǒ", "Terima kasih selalu peduli pada saya.", hskLevel = 3),
                        Word("w31_20", "关系", "guānxì", "hubungan", "Kosakata HSK 3", "谢谢你一直关心我。", "Xièxie nǐ yìzhí guānxīn wǒ", "Terima kasih selalu peduli pada saya.", hskLevel = 3)
                    ),
                    exercises = bab31Stage7Part1Exercises,
                    exercisesPart1 = bab31Stage7Part1Exercises,
                    exercisesPart2 = bab31Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_32",
            unitNumber = 32,
            title = "Ciri Fisik & Anggota Tubuh",
            subtitle = "Pendek, Gemuk & Kurus, Tinggi Badan, Rambut & Wajah, Telinga, Mulut & Gigi, Kaki, Tungkai & Ukuran",
            bannerTitle = "Ciri Fisik & Anggota Tubuh",
            emoji = "",
            level = "Level 32 (HSK 3)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u32_n1", "Pendek, Gemuk & Kurus", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u32_l1"),
                PathNode("u32_n2", "Tinggi Badan, Rambut & Wajah", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u32_l2"),
                PathNode("u32_n3", "Telinga, Mulut & Gigi", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u32_l3"),
                PathNode("u32_n4", "Kaki, Tungkai & Ukuran", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u32_l4"),
                PathNode("u32_n5", "Suara, Bunyi & Kurang Bagus", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u32_l5"),
                PathNode("u32_n6", "Tidak Merdu, Bersih & Kotor", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u32_l6"),
                PathNode("u32_n7", "Tumbuh & Mirip", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u32_l7"),
                PathNode("u32_n8", "Kuis Cerita Bab 32", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u32_l1"),
                PathNode("u32_n9", "Review & Checkpoint Bab 32", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u32_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u32_l1",
                    title = "Pendek, Gemuk & Kurus",
                    subtitle = "Kosakata 矮, 胖, 瘦",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 矮, 胖, 瘦.",
                    newWords = listOf(
                        Word("w32_1", "矮", "ǎi", "pendek (tinggi)", "Kosakata HSK 3", "弟弟比哥哥矮一点。", "Dìdi bǐ gēge ǎi yìdiǎn", "Adik sedikit lebih pendek dari kakak.", hskLevel = 3),
                        Word("w32_2", "胖", "pàng", "gemuk", "Kosakata HSK 3", "弟弟比哥哥矮一点。", "Dìdi bǐ gēge ǎi yìdiǎn", "Adik sedikit lebih pendek dari kakak.", hskLevel = 3),
                        Word("w32_3", "瘦", "shòu", "kurus / ramping", "Kosakata HSK 3", "弟弟比哥哥矮一点。", "Dìdi bǐ gēge ǎi yìdiǎn", "Adik sedikit lebih pendek dari kakak.", hskLevel = 3)
                    ),
                    exercises = bab32Stage1Part1Exercises,
                    exercisesPart1 = bab32Stage1Part1Exercises,
                    exercisesPart2 = bab32Stage1Part2Exercises
                ),
                Lesson(
                    id = "u32_l2",
                    title = "Tinggi Badan, Rambut & Wajah",
                    subtitle = "Kosakata 身高, 头发, 脸",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 身高, 头发, 脸.",
                    newWords = listOf(
                        Word("w32_4", "身高", "shēngāo", "tinggi badan", "Kosakata HSK 3", "他身高一米八。", "Tā shēngāo yìmǐ bā", "Tinggi badannya satu meter delapan puluh.", hskLevel = 3),
                        Word("w32_5", "头发", "tóufa", "rambut", "Kosakata HSK 3", "他身高一米八。", "Tā shēngāo yìmǐ bā", "Tinggi badannya satu meter delapan puluh.", hskLevel = 3),
                        Word("w32_6", "脸", "liǎn", "wajah", "Kosakata HSK 3", "他身高一米八。", "Tā shēngāo yìmǐ bā", "Tinggi badannya satu meter delapan puluh.", hskLevel = 3)
                    ),
                    exercises = bab32Stage2Part1Exercises,
                    exercisesPart1 = bab32Stage2Part1Exercises,
                    exercisesPart2 = bab32Stage2Part2Exercises
                ),
                Lesson(
                    id = "u32_l3",
                    title = "Telinga, Mulut & Gigi",
                    subtitle = "Kosakata 耳朵, 嘴, 牙",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 耳朵, 嘴, 牙.",
                    newWords = listOf(
                        Word("w32_7", "耳朵", "ěrduo", "telinga", "Kosakata HSK 3", "小兔的耳朵长长的。", "Xiǎotù de ěrduo chángchángde", "Telinga kelinci kecil panjang-panjang.", hskLevel = 3),
                        Word("w32_8", "嘴", "zuǐ", "mulut", "Kosakata HSK 3", "小兔的耳朵长长的。", "Xiǎotù de ěrduo chángchángde", "Telinga kelinci kecil panjang-panjang.", hskLevel = 3),
                        Word("w32_9", "牙", "yá", "gigi", "Kosakata HSK 3", "小兔的耳朵长长的。", "Xiǎotù de ěrduo chángchángde", "Telinga kelinci kecil panjang-panjang.", hskLevel = 3)
                    ),
                    exercises = bab32Stage3Part1Exercises,
                    exercisesPart1 = bab32Stage3Part1Exercises,
                    exercisesPart2 = bab32Stage3Part2Exercises
                ),
                Lesson(
                    id = "u32_l4",
                    title = "Kaki, Tungkai & Ukuran",
                    subtitle = "Kosakata 脚, 腿, 大小",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 脚, 腿, 大小.",
                    newWords = listOf(
                        Word("w32_10", "脚", "jiǎo", "telapak kaki", "Kosakata HSK 3", "走累了歇歇脚。", "Zǒu lèi le xiēxie jiǎo", "Capek berjalan, istirahatkan kaki sebentar.", hskLevel = 3),
                        Word("w32_11", "腿", "tuǐ", "kaki / tungkai", "Kosakata HSK 3", "走累了歇歇脚。", "Zǒu lèi le xiēxie jiǎo", "Capek berjalan, istirahatkan kaki sebentar.", hskLevel = 3),
                        Word("w32_12", "大小", "dàxiǎo", "ukuran", "Kosakata HSK 3", "走累了歇歇脚。", "Zǒu lèi le xiēxie jiǎo", "Capek berjalan, istirahatkan kaki sebentar.", hskLevel = 3)
                    ),
                    exercises = bab32Stage4Part1Exercises,
                    exercisesPart1 = bab32Stage4Part1Exercises,
                    exercisesPart2 = bab32Stage4Part2Exercises
                ),
                Lesson(
                    id = "u32_l5",
                    title = "Suara, Bunyi & Kurang Bagus",
                    subtitle = "Kosakata 声音, 声, 难看",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 声音, 声, 难看.",
                    newWords = listOf(
                        Word("w32_13", "声音", "shēngyīn", "suara", "Kosakata HSK 3", "她的声音非常温柔。", "Tāde shēngyīn fēicháng wēnróu", "Suaranya sangat lembut.", hskLevel = 3),
                        Word("w32_14", "声", "shēng", "bunyi / nada", "Kosakata HSK 3", "她的声音非常温柔。", "Tāde shēngyīn fēicháng wēnróu", "Suaranya sangat lembut.", hskLevel = 3),
                        Word("w32_15", "难看", "nánkàn", "jelek / tidak enak dipandang", "Kosakata HSK 3", "她的声音非常温柔。", "Tāde shēngyīn fēicháng wēnróu", "Suaranya sangat lembut.", hskLevel = 3)
                    ),
                    exercises = bab32Stage5Part1Exercises,
                    exercisesPart1 = bab32Stage5Part1Exercises,
                    exercisesPart2 = bab32Stage5Part2Exercises
                ),
                Lesson(
                    id = "u32_l6",
                    title = "Tidak Merdu, Bersih & Kotor",
                    subtitle = "Kosakata 难听, 干净, 脏",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 难听, 干净, 脏.",
                    newWords = listOf(
                        Word("w32_16", "难听", "nántīng", "tidak enak didengar", "Kosakata HSK 3", "房间打扫得真干净。", "Fángjiān dǎsǎo de zhēn gānjìng", "Kamarnya dibersihkan hingga sangat bersih.", hskLevel = 3),
                        Word("w32_17", "干净", "gānjìng", "bersih", "Kosakata HSK 3", "房间打扫得真干净。", "Fángjiān dǎsǎo de zhēn gānjìng", "Kamarnya dibersihkan hingga sangat bersih.", hskLevel = 3),
                        Word("w32_18", "脏", "zāng", "kotor", "Kosakata HSK 3", "房间打扫得真干净。", "Fángjiān dǎsǎo de zhēn gānjìng", "Kamarnya dibersihkan hingga sangat bersih.", hskLevel = 3)
                    ),
                    exercises = bab32Stage6Part1Exercises,
                    exercisesPart1 = bab32Stage6Part1Exercises,
                    exercisesPart2 = bab32Stage6Part2Exercises
                ),
                Lesson(
                    id = "u32_l7",
                    title = "Tumbuh & Mirip",
                    subtitle = "Kosakata 长, 像",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 长, 像.",
                    newWords = listOf(
                        Word("w32_19", "长", "zhǎng", "tumbuh", "Kosakata HSK 3", "孩子长得真快。", "Háizi zhǎng de zhēn kuài", "Anak-anak tumbuhnya cepat sekali.", hskLevel = 3),
                        Word("w32_20", "像", "xiàng", "mirip / seperti", "Kosakata HSK 3", "孩子长得真快。", "Háizi zhǎng de zhēn kuài", "Anak-anak tumbuhnya cepat sekali.", hskLevel = 3)
                    ),
                    exercises = bab32Stage7Part1Exercises,
                    exercisesPart1 = bab32Stage7Part1Exercises,
                    exercisesPart2 = bab32Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_33",
            unitNumber = 33,
            title = "Busana, Aksesori & Kebersihan Diri",
            subtitle = "Kemeja, Mantel & Atasan, Pendek, Rok & Celana Pendek, Cocok, Mencoba & Sepatu, Sepasang, Menyikat & Menukar",
            bannerTitle = "Busana, Aksesori & Kebersihan Diri",
            emoji = "",
            level = "Level 33 (HSK 3)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u33_n1", "Kemeja, Mantel & Atasan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u33_l1"),
                PathNode("u33_n2", "Pendek, Rok & Celana Pendek", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u33_l2"),
                PathNode("u33_n3", "Cocok, Mencoba & Sepatu", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u33_l3"),
                PathNode("u33_n4", "Sepasang, Menyikat & Menukar", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u33_l4"),
                PathNode("u33_n5", "Jas Hujan, Payung & Kuning", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u33_l5"),
                PathNode("u33_n6", "Biru, Koper & Bagasi", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u33_l6"),
                PathNode("u33_n7", "Sikat Gigi & Mandi", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u33_l7"),
                PathNode("u33_n8", "Kuis Cerita Bab 33", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u33_l1"),
                PathNode("u33_n9", "Review & Checkpoint Bab 33", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u33_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u33_l1",
                    title = "Kemeja, Mantel & Atasan",
                    subtitle = "Kosakata 衬衫, 大衣, 上衣",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 衬衫, 大衣, 上衣.",
                    newWords = listOf(
                        Word("w33_1", "衬衫", "chènshān", "kemeja", "Kosakata HSK 3", "这件白衬衫很精神。", "Zhèjiàn bái chènshān hěn jīngshen", "Kemeja putih ini kelihatan sangat rapi.", hskLevel = 3),
                        Word("w33_2", "大衣", "dàyī", "mantel panjang", "Kosakata HSK 3", "这件白衬衫很精神。", "Zhèjiàn bái chènshān hěn jīngshen", "Kemeja putih ini kelihatan sangat rapi.", hskLevel = 3),
                        Word("w33_3", "上衣", "shàngyī", "baju atasan", "Kosakata HSK 3", "这件白衬衫很精神。", "Zhèjiàn bái chènshān hěn jīngshen", "Kemeja putih ini kelihatan sangat rapi.", hskLevel = 3)
                    ),
                    exercises = bab33Stage1Part1Exercises,
                    exercisesPart1 = bab33Stage1Part1Exercises,
                    exercisesPart2 = bab33Stage1Part2Exercises
                ),
                Lesson(
                    id = "u33_l2",
                    title = "Pendek, Rok & Celana Pendek",
                    subtitle = "Kosakata 短, 裙子, 短裤",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 短, 裙子, 短裤.",
                    newWords = listOf(
                        Word("w33_4", "短", "duǎn", "pendek (ukuran/waktu)", "Kosakata HSK 3", "这条裤子有点儿短。", "Zhètiáo kùzi yǒudiǎnr duǎn", "Celana ini agak kependekan.", hskLevel = 3),
                        Word("w33_5", "裙子", "qúnzi", "rok / gaun", "Kosakata HSK 3", "这条裤子有点儿短。", "Zhètiáo kùzi yǒudiǎnr duǎn", "Celana ini agak kependekan.", hskLevel = 3),
                        Word("w33_6", "短裤", "duǎnkù", "celana pendek", "Kosakata HSK 3", "这条裤子有点儿短。", "Zhètiáo kùzi yǒudiǎnr duǎn", "Celana ini agak kependekan.", hskLevel = 3)
                    ),
                    exercises = bab33Stage2Part1Exercises,
                    exercisesPart1 = bab33Stage2Part1Exercises,
                    exercisesPart2 = bab33Stage2Part2Exercises
                ),
                Lesson(
                    id = "u33_l3",
                    title = "Cocok, Mencoba & Sepatu",
                    subtitle = "Kosakata 合适, 试, 鞋",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 合适, 试, 鞋.",
                    newWords = listOf(
                        Word("w33_7", "合适", "héshì", "cocok / pas", "Kosakata HSK 3", "请问可以试一下吗。", "Qǐngwèn kěyǐ shì yíxià ma", "Permisi, boleh saya coba sebentar?", hskLevel = 3),
                        Word("w33_8", "试", "shì", "mencoba", "Kosakata HSK 3", "请问可以试一下吗。", "Qǐngwèn kěyǐ shì yíxià ma", "Permisi, boleh saya coba sebentar?", hskLevel = 3),
                        Word("w33_9", "鞋", "xié", "sepatu", "Kosakata HSK 3", "请问可以试一下吗。", "Qǐngwèn kěyǐ shì yíxià ma", "Permisi, boleh saya coba sebentar?", hskLevel = 3)
                    ),
                    exercises = bab33Stage3Part1Exercises,
                    exercisesPart1 = bab33Stage3Part1Exercises,
                    exercisesPart2 = bab33Stage3Part2Exercises
                ),
                Lesson(
                    id = "u33_l4",
                    title = "Sepasang, Menyikat & Menukar",
                    subtitle = "Kosakata 双, 刷, 换",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 双, 刷, 换.",
                    newWords = listOf(
                        Word("w33_10", "双", "shuāng", "pasang (sepatu/kaus kaki)", "Kosakata HSK 3", "我买了一双新鞋。", "Wǒ mǎile yì shuāng xīnxié", "Saya membeli sepasang sepatu baru.", hskLevel = 3),
                        Word("w33_11", "刷", "shuā", "menyikat / menggesek kartu", "Kosakata HSK 3", "我买了一双新鞋。", "Wǒ mǎile yì shuāng xīnxié", "Saya membeli sepasang sepatu baru.", hskLevel = 3),
                        Word("w33_12", "换", "huàn", "mengganti / menukar", "Kosakata HSK 3", "我买了一双新鞋。", "Wǒ mǎile yì shuāng xīnxié", "Saya membeli sepasang sepatu baru.", hskLevel = 3)
                    ),
                    exercises = bab33Stage4Part1Exercises,
                    exercisesPart1 = bab33Stage4Part1Exercises,
                    exercisesPart2 = bab33Stage4Part2Exercises
                ),
                Lesson(
                    id = "u33_l5",
                    title = "Jas Hujan, Payung & Kuning",
                    subtitle = "Kosakata 雨衣, 伞, 黄色",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 雨衣, 伞, 黄色.",
                    newWords = listOf(
                        Word("w33_13", "雨衣", "yǔyī", "jas hujan", "Kosakata HSK 3", "骑车下雨穿雨衣更安全。", "Qíchē xiàyǔchuān yǔyī gèng ānquán", "Naik sepeda saat hujan memakai jas hujan lebih aman.", hskLevel = 3),
                        Word("w33_14", "伞", "sǎn", "payung", "Kosakata HSK 3", "骑车下雨穿雨衣更安全。", "Qíchē xiàyǔchuān yǔyī gèng ānquán", "Naik sepeda saat hujan memakai jas hujan lebih aman.", hskLevel = 3),
                        Word("w33_15", "黄色", "huángsè", "warna kuning", "Kosakata HSK 3", "骑车下雨穿雨衣更安全。", "Qíchē xiàyǔchuān yǔyī gèng ānquán", "Naik sepeda saat hujan memakai jas hujan lebih aman.", hskLevel = 3)
                    ),
                    exercises = bab33Stage5Part1Exercises,
                    exercisesPart1 = bab33Stage5Part1Exercises,
                    exercisesPart2 = bab33Stage5Part2Exercises
                ),
                Lesson(
                    id = "u33_l6",
                    title = "Biru, Koper & Bagasi",
                    subtitle = "Kosakata 蓝, 箱子, 行李",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 蓝, 箱子, 行李.",
                    newWords = listOf(
                        Word("w33_16", "蓝", "lán", "biru", "Kosakata HSK 3", "今天天空非常蓝。", "Jīntiān tiānkōng fēicháng lán", "Langit hari ini sangat biru.", hskLevel = 3),
                        Word("w33_17", "箱子", "xiāngzi", "koper / kotak", "Kosakata HSK 3", "今天天空非常蓝。", "Jīntiān tiānkōng fēicháng lán", "Langit hari ini sangat biru.", hskLevel = 3),
                        Word("w33_18", "行李", "xíngli", "barang bawaan / bagasi", "Kosakata HSK 3", "今天天空非常蓝。", "Jīntiān tiānkōng fēicháng lán", "Langit hari ini sangat biru.", hskLevel = 3)
                    ),
                    exercises = bab33Stage6Part1Exercises,
                    exercisesPart1 = bab33Stage6Part1Exercises,
                    exercisesPart2 = bab33Stage6Part2Exercises
                ),
                Lesson(
                    id = "u33_l7",
                    title = "Sikat Gigi & Mandi",
                    subtitle = "Kosakata 牙刷, 洗澡",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 牙刷, 洗澡.",
                    newWords = listOf(
                        Word("w33_19", "牙刷", "yáshuā", "sikat gigi", "Kosakata HSK 3", "旅游要自带牙刷。", "Lǚyóu yào zìdài yáshuā", "Saat berwisata sebaiknya bawa sikat gigi sendiri.", hskLevel = 3),
                        Word("w33_20", "洗澡", "xǐzǎo", "mandi", "Kosakata HSK 3", "旅游要自带牙刷。", "Lǚyóu yào zìdài yáshuā", "Saat berwisata sebaiknya bawa sikat gigi sendiri.", hskLevel = 3)
                    ),
                    exercises = bab33Stage7Part1Exercises,
                    exercisesPart1 = bab33Stage7Part1Exercises,
                    exercisesPart2 = bab33Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_34",
            unitNumber = 34,
            title = "Kuliner, Cita Rasa & Alat Makan",
            subtitle = "Kue, Kenyang & Haus, Lapar, Manis & Gula, Mencicipi, Menu & Sumpit, Mangkuk, Sendok & Piring",
            bannerTitle = "Kuliner, Cita Rasa & Alat Makan",
            emoji = "",
            level = "Level 34 (HSK 3)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u34_n1", "Kue, Kenyang & Haus", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u34_l1"),
                PathNode("u34_n2", "Lapar, Manis & Gula", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u34_l2"),
                PathNode("u34_n3", "Mencicipi, Menu & Sumpit", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u34_l3"),
                PathNode("u34_n4", "Mangkuk, Sendok & Piring", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u34_l4"),
                PathNode("u34_n5", "Botol, Minuman & Bir", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u34_l5"),
                PathNode("u34_n6", "Minuman Keras, Air Mineral & Mi Instan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u34_l6"),
                PathNode("u34_n7", "Es & Es Krim", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u34_l7"),
                PathNode("u34_n8", "Kuis Cerita Bab 34", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u34_l1"),
                PathNode("u34_n9", "Review & Checkpoint Bab 34", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u34_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u34_l1",
                    title = "Kue, Kenyang & Haus",
                    subtitle = "Kosakata 蛋糕, 饱, 渴",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 蛋糕, 饱, 渴.",
                    newWords = listOf(
                        Word("w34_1", "蛋糕", "dàngāo", "kue tart / cake", "Kosakata HSK 3", "这块蛋糕真香。", "Zhè kuài dàngāo zhēn xiāng", "Potongan kue ini harum sekali.", hskLevel = 3),
                        Word("w34_2", "饱", "bǎo", "kenyang", "Kosakata HSK 3", "这块蛋糕真香。", "Zhè kuài dàngāo zhēn xiāng", "Potongan kue ini harum sekali.", hskLevel = 3),
                        Word("w34_3", "渴", "kě", "haus", "Kosakata HSK 3", "这块蛋糕真香。", "Zhè kuài dàngāo zhēn xiāng", "Potongan kue ini harum sekali.", hskLevel = 3)
                    ),
                    exercises = bab34Stage1Part1Exercises,
                    exercisesPart1 = bab34Stage1Part1Exercises,
                    exercisesPart2 = bab34Stage1Part2Exercises
                ),
                Lesson(
                    id = "u34_l2",
                    title = "Lapar, Manis & Gula",
                    subtitle = "Kosakata 饿, 甜, 糖",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 饿, 甜, 糖.",
                    newWords = listOf(
                        Word("w34_4", "饿", "è", "lapar", "Kosakata HSK 3", "我饿了先吃饭吧。", "Wǒè le xiān chīfàn ba", "Saya lapar, makan dulu yuk.", hskLevel = 3),
                        Word("w34_5", "甜", "tián", "manis", "Kosakata HSK 3", "我饿了先吃饭吧。", "Wǒè le xiān chīfàn ba", "Saya lapar, makan dulu yuk.", hskLevel = 3),
                        Word("w34_6", "糖", "táng", "gula / permen", "Kosakata HSK 3", "我饿了先吃饭吧。", "Wǒè le xiān chīfàn ba", "Saya lapar, makan dulu yuk.", hskLevel = 3)
                    ),
                    exercises = bab34Stage2Part1Exercises,
                    exercisesPart1 = bab34Stage2Part1Exercises,
                    exercisesPart2 = bab34Stage2Part2Exercises
                ),
                Lesson(
                    id = "u34_l3",
                    title = "Mencicipi, Menu & Sumpit",
                    subtitle = "Kosakata 尝, 菜单, 筷子",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 尝, 菜单, 筷子.",
                    newWords = listOf(
                        Word("w34_7", "尝", "cháng", "mencicipi", "Kosakata HSK 3", "请尝一口这道菜。", "Qǐngcháng yìkǒu zhè dào cài", "Silakan cicipi sesendok hidangan ini.", hskLevel = 3),
                        Word("w34_8", "菜单", "càidān", "buku menu", "Kosakata HSK 3", "请尝一口这道菜。", "Qǐngcháng yìkǒu zhè dào cài", "Silakan cicipi sesendok hidangan ini.", hskLevel = 3),
                        Word("w34_9", "筷子", "kuàizi", "sumpit", "Kosakata HSK 3", "请尝一口这道菜。", "Qǐngcháng yìkǒu zhè dào cài", "Silakan cicipi sesendok hidangan ini.", hskLevel = 3)
                    ),
                    exercises = bab34Stage3Part1Exercises,
                    exercisesPart1 = bab34Stage3Part1Exercises,
                    exercisesPart2 = bab34Stage3Part2Exercises
                ),
                Lesson(
                    id = "u34_l4",
                    title = "Mangkuk, Sendok & Piring",
                    subtitle = "Kosakata 碗, 勺子, 盘子",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 碗, 勺子, 盘子.",
                    newWords = listOf(
                        Word("w34_10", "碗", "wǎn", "mangkuk", "Kosakata HSK 3", "请再来一碗汤。", "Qǐngzài lái yì wǎn tāng", "Tolong tambah semangkuk sup lagi.", hskLevel = 3),
                        Word("w34_11", "勺子", "sháozi", "sendok", "Kosakata HSK 3", "请再来一碗汤。", "Qǐngzài lái yì wǎn tāng", "Tolong tambah semangkuk sup lagi.", hskLevel = 3),
                        Word("w34_12", "盘子", "pánzi", "piring", "Kosakata HSK 3", "请再来一碗汤。", "Qǐngzài lái yì wǎn tāng", "Tolong tambah semangkuk sup lagi.", hskLevel = 3)
                    ),
                    exercises = bab34Stage4Part1Exercises,
                    exercisesPart1 = bab34Stage4Part1Exercises,
                    exercisesPart2 = bab34Stage4Part2Exercises
                ),
                Lesson(
                    id = "u34_l5",
                    title = "Botol, Minuman & Bir",
                    subtitle = "Kosakata 瓶子, 饮料, 啤酒",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 瓶子, 饮料, 啤酒.",
                    newWords = listOf(
                        Word("w34_13", "瓶子", "píngzi", "botol", "Kosakata HSK 3", "空瓶子请放回收箱。", "Kōng píngzi qǐng fàng huíshōuxiāng", "Botol kosong harap masukkan ke kotak daur ulang.", hskLevel = 3),
                        Word("w34_14", "饮料", "yǐnliào", "minuman ringan", "Kosakata HSK 3", "空瓶子请放回收箱。", "Kōng píngzi qǐng fàng huíshōuxiāng", "Botol kosong harap masukkan ke kotak daur ulang.", hskLevel = 3),
                        Word("w34_15", "啤酒", "píjiǔ", "bir", "Kosakata HSK 3", "空瓶子请放回收箱。", "Kōng píngzi qǐng fàng huíshōuxiāng", "Botol kosong harap masukkan ke kotak daur ulang.", hskLevel = 3)
                    ),
                    exercises = bab34Stage5Part1Exercises,
                    exercisesPart1 = bab34Stage5Part1Exercises,
                    exercisesPart2 = bab34Stage5Part2Exercises
                ),
                Lesson(
                    id = "u34_l6",
                    title = "Minuman Keras, Air Mineral & Mi Instan",
                    subtitle = "Kosakata 酒, 矿泉水, 方便面",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 酒, 矿泉水, 方便面.",
                    newWords = listOf(
                        Word("w34_16", "酒", "jiǔ", "minuman beralkohol / arak", "Kosakata HSK 3", "开车千万不能喝酒。", "Kāichē qiānwàn bùnéng hē jiǔ", "Saat menyetir sama sekali tidak boleh minum alkohol.", hskLevel = 3),
                        Word("w34_17", "矿泉水", "kuàngquánshuǐ", "air mineral", "Kosakata HSK 3", "开车千万不能喝酒。", "Kāichē qiānwàn bùnéng hē jiǔ", "Saat menyetir sama sekali tidak boleh minum alkohol.", hskLevel = 3),
                        Word("w34_18", "方便面", "fāngbiànmiàn", "mi instan", "Kosakata HSK 3", "开车千万不能喝酒。", "Kāichē qiānwàn bùnéng hē jiǔ", "Saat menyetir sama sekali tidak boleh minum alkohol.", hskLevel = 3)
                    ),
                    exercises = bab34Stage6Part1Exercises,
                    exercisesPart1 = bab34Stage6Part1Exercises,
                    exercisesPart2 = bab34Stage6Part2Exercises
                ),
                Lesson(
                    id = "u34_l7",
                    title = "Es & Es Krim",
                    subtitle = "Kosakata 冰, 冰激凌",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 冰, 冰激凌.",
                    newWords = listOf(
                        Word("w34_19", "冰", "bīng", "es / dingin", "Kosakata HSK 3", "这杯饮料加点冰。", "Zhèbēi yǐnliào jiā diǎn bīng", "Minuman ini tambah sedikit es ya.", hskLevel = 3),
                        Word("w34_20", "冰激凌", "bīngjīlíng", "es krim", "Kosakata HSK 3", "这杯饮料加点冰。", "Zhèbēi yǐnliào jiā diǎn bīng", "Minuman ini tambah sedikit es ya.", hskLevel = 3)
                    ),
                    exercises = bab34Stage7Part1Exercises,
                    exercisesPart1 = bab34Stage7Part1Exercises,
                    exercisesPart2 = bab34Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_35",
            unitNumber = 35,
            title = "Rumah Tangga & Perabotan",
            subtitle = "Rumah, Ruangan & Kamar Mandi, Ruang, Sofa & Lampu, Listrik, AC & Kulkas, Mesin Cuci, Membersihkan & Menyapu",
            bannerTitle = "Rumah Tangga & Perabotan",
            emoji = "",
            level = "Level 35 (HSK 3)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u35_n1", "Rumah, Ruangan & Kamar Mandi", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u35_l1"),
                PathNode("u35_n2", "Ruang, Sofa & Lampu", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u35_l2"),
                PathNode("u35_n3", "Listrik, AC & Kulkas", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u35_l3"),
                PathNode("u35_n4", "Mesin Cuci, Membersihkan & Menyapu", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u35_l4"),
                PathNode("u35_n5", "Memindahkan, Pindah Rumah & Meletakkan", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u35_l5"),
                PathNode("u35_n6", "Menutup, Meminjam & Mengembalikan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u35_l6"),
                PathNode("u35_n7", "Kehidupan & Kebiasaan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u35_l7"),
                PathNode("u35_n8", "Kuis Cerita Bab 35", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u35_l1"),
                PathNode("u35_n9", "Review & Checkpoint Bab 35", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u35_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u35_l1",
                    title = "Rumah, Ruangan & Kamar Mandi",
                    subtitle = "Kosakata 房子, 屋子, 卫生间",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 房子, 屋子, 卫生间.",
                    newWords = listOf(
                        Word("w35_1", "房子", "fángzi", "rumah / bangunan", "Kosakata HSK 3", "这套房子采光很好。", "Zhè tào fángzi cǎiguāng hěnhǎo", "Rumah ini pencahayaannya sangat baik.", hskLevel = 3),
                        Word("w35_2", "屋子", "wūzi", "ruangan / kamar", "Kosakata HSK 3", "这套房子采光很好。", "Zhè tào fángzi cǎiguāng hěnhǎo", "Rumah ini pencahayaannya sangat baik.", hskLevel = 3),
                        Word("w35_3", "卫生间", "wèishēngjiān", "kamar mandi / toilet", "Kosakata HSK 3", "这套房子采光很好。", "Zhè tào fángzi cǎiguāng hěnhǎo", "Rumah ini pencahayaannya sangat baik.", hskLevel = 3)
                    ),
                    exercises = bab35Stage1Part1Exercises,
                    exercisesPart1 = bab35Stage1Part1Exercises,
                    exercisesPart2 = bab35Stage1Part2Exercises
                ),
                Lesson(
                    id = "u35_l2",
                    title = "Ruang, Sofa & Lampu",
                    subtitle = "Kosakata 室, 沙发, 灯",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 室, 沙发, 灯.",
                    newWords = listOf(
                        Word("w35_4", "室", "shì", "ruang (kantor/kelas/tidur)", "Kosakata HSK 3", "这张沙发非常软。", "Zhè zhāng shāfā fēicháng ruǎn", "Sofa ini sangat empuk.", hskLevel = 3),
                        Word("w35_5", "沙发", "shāfā", "sofa", "Kosakata HSK 3", "这张沙发非常软。", "Zhè zhāng shāfā fēicháng ruǎn", "Sofa ini sangat empuk.", hskLevel = 3),
                        Word("w35_6", "灯", "dēng", "lampu", "Kosakata HSK 3", "这张沙发非常软。", "Zhè zhāng shāfā fēicháng ruǎn", "Sofa ini sangat empuk.", hskLevel = 3)
                    ),
                    exercises = bab35Stage2Part1Exercises,
                    exercisesPart1 = bab35Stage2Part1Exercises,
                    exercisesPart2 = bab35Stage2Part2Exercises
                ),
                Lesson(
                    id = "u35_l3",
                    title = "Listrik, AC & Kulkas",
                    subtitle = "Kosakata 电, 空调, 冰箱",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 电, 空调, 冰箱.",
                    newWords = listOf(
                        Word("w35_7", "电", "diàn", "listrik", "Kosakata HSK 3", "夏天开空调很凉快。", "Xiàtiān kāi kōngtiáo hěn liángkuai", "Musim panas menyalakan AC sangat sejuk.", hskLevel = 3),
                        Word("w35_8", "空调", "kōngtiáo", "AC / pendingin ruangan", "Kosakata HSK 3", "夏天开空调很凉快。", "Xiàtiān kāi kōngtiáo hěn liángkuai", "Musim panas menyalakan AC sangat sejuk.", hskLevel = 3),
                        Word("w35_9", "冰箱", "bīngxiāng", "kulkas", "Kosakata HSK 3", "夏天开空调很凉快。", "Xiàtiān kāi kōngtiáo hěn liángkuai", "Musim panas menyalakan AC sangat sejuk.", hskLevel = 3)
                    ),
                    exercises = bab35Stage3Part1Exercises,
                    exercisesPart1 = bab35Stage3Part1Exercises,
                    exercisesPart2 = bab35Stage3Part2Exercises
                ),
                Lesson(
                    id = "u35_l4",
                    title = "Mesin Cuci, Membersihkan & Menyapu",
                    subtitle = "Kosakata 洗衣机, 打扫, 扫",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 洗衣机, 打扫, 扫.",
                    newWords = listOf(
                        Word("w35_10", "洗衣机", "xǐyījī", "mesin cuci", "Kosakata HSK 3", "用洗衣机洗衣服很省力。", "Yòng xǐyījī xǐyīfu hěn shěnglì", "Mencuci baju pakai mesin cuci sangat hemat tenaga.", hskLevel = 3),
                        Word("w35_11", "打扫", "dǎsǎo", "membersihkan", "Kosakata HSK 3", "用洗衣机洗衣服很省力。", "Yòng xǐyījī xǐyīfu hěn shěnglì", "Mencuci baju pakai mesin cuci sangat hemat tenaga.", hskLevel = 3),
                        Word("w35_12", "扫", "sǎo", "menyapu / memindai", "Kosakata HSK 3", "用洗衣机洗衣服很省力。", "Yòng xǐyījī xǐyīfu hěn shěnglì", "Mencuci baju pakai mesin cuci sangat hemat tenaga.", hskLevel = 3)
                    ),
                    exercises = bab35Stage4Part1Exercises,
                    exercisesPart1 = bab35Stage4Part1Exercises,
                    exercisesPart2 = bab35Stage4Part2Exercises
                ),
                Lesson(
                    id = "u35_l5",
                    title = "Memindahkan, Pindah Rumah & Meletakkan",
                    subtitle = "Kosakata 搬, 搬家, 放",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 搬, 搬家, 放.",
                    newWords = listOf(
                        Word("w35_13", "搬", "bān", "memindahkan / mengangkat", "Kosakata HSK 3", "我帮你搬箱子。", "Wǒ bāng nǐ bān xiāngzi", "Saya bantu kamu mengangkat kotak.", hskLevel = 3),
                        Word("w35_14", "搬家", "bānjiā", "pindah rumah", "Kosakata HSK 3", "我帮你搬箱子。", "Wǒ bāng nǐ bān xiāngzi", "Saya bantu kamu mengangkat kotak.", hskLevel = 3),
                        Word("w35_15", "放", "fàng", "meletakkan / menaruh", "Kosakata HSK 3", "我帮你搬箱子。", "Wǒ bāng nǐ bān xiāngzi", "Saya bantu kamu mengangkat kotak.", hskLevel = 3)
                    ),
                    exercises = bab35Stage5Part1Exercises,
                    exercisesPart1 = bab35Stage5Part1Exercises,
                    exercisesPart2 = bab35Stage5Part2Exercises
                ),
                Lesson(
                    id = "u35_l6",
                    title = "Menutup, Meminjam & Mengembalikan",
                    subtitle = "Kosakata 关, 借, 还",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 关, 借, 还.",
                    newWords = listOf(
                        Word("w35_16", "关", "guān", "menutup / mematikan", "Kosakata HSK 3", "出门记得关窗户。", "Chūmén jìde guān chuānghu", "Keluar rumah ingat tutup jendela.", hskLevel = 3),
                        Word("w35_17", "借", "jiè", "meminjam", "Kosakata HSK 3", "出门记得关窗户。", "Chūmén jìde guān chuānghu", "Keluar rumah ingat tutup jendela.", hskLevel = 3),
                        Word("w35_18", "还", "huán", "mengembalikan", "Kosakata HSK 3", "出门记得关窗户。", "Chūmén jìde guān chuānghu", "Keluar rumah ingat tutup jendela.", hskLevel = 3)
                    ),
                    exercises = bab35Stage6Part1Exercises,
                    exercisesPart1 = bab35Stage6Part1Exercises,
                    exercisesPart2 = bab35Stage6Part2Exercises
                ),
                Lesson(
                    id = "u35_l7",
                    title = "Kehidupan & Kebiasaan",
                    subtitle = "Kosakata 生活, 习惯",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 生活, 习惯.",
                    newWords = listOf(
                        Word("w35_19", "生活", "shēnghuó", "kehidupan / hidup", "Kosakata HSK 3", "现在生活越来越方便。", "Xiànzài shēnghuó yuèláiyuè fāngbiàn", "Sekarang kehidupan semakin lama semakin praktis.", hskLevel = 3),
                        Word("w35_20", "习惯", "xíguàn", "kebiasaan / terbiasa", "Kosakata HSK 3", "现在生活越来越方便。", "Xiànzài shēnghuó yuèláiyuè fāngbiàn", "Sekarang kehidupan semakin lama semakin praktis.", hskLevel = 3)
                    ),
                    exercises = bab35Stage7Part1Exercises,
                    exercisesPart1 = bab35Stage7Part1Exercises,
                    exercisesPart2 = bab35Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_36",
            unitNumber = 36,
            title = "Gedung, Kompleks & Fasilitas Publik",
            subtitle = "Sekitar, Kompleks & Tangga, Lift, Lantai & Aman, Tenang, Lingkungan & Tempat, Lokasi, Taman & Kebun Bunga",
            bannerTitle = "Gedung, Kompleks & Fasilitas Publik",
            emoji = "",
            level = "Level 36 (HSK 3)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u36_n1", "Sekitar, Kompleks & Tangga", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u36_l1"),
                PathNode("u36_n2", "Lift, Lantai & Aman", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u36_l2"),
                PathNode("u36_n3", "Tenang, Lingkungan & Tempat", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u36_l3"),
                PathNode("u36_n4", "Lokasi, Taman & Kebun Bunga", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u36_l4"),
                PathNode("u36_n5", "Taman Kota, Rumput & Padang Rumput", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u36_l5"),
                PathNode("u36_n6", "Pohon, Mengurus & Cara", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u36_l6"),
                PathNode("u36_n7", "Hilang & Hati-hati", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u36_l7"),
                PathNode("u36_n8", "Kuis Cerita Bab 36", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u36_l1"),
                PathNode("u36_n9", "Review & Checkpoint Bab 36", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u36_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u36_l1",
                    title = "Sekitar, Kompleks & Tangga",
                    subtitle = "Kosakata 附近, 小区, 楼梯",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 附近, 小区, 楼梯.",
                    newWords = listOf(
                        Word("w36_1", "附近", "fùjìn", "di sekitar / dekat", "Kosakata HSK 3", "附近有家好吃的面馆。", "Fùjìn yǒujiā hǎochī de miànguǎn", "Di sekitar sini ada kedai mi yang enak.", hskLevel = 3),
                        Word("w36_2", "小区", "xiǎoqū", "kompleks perumahan", "Kosakata HSK 3", "附近有家好吃的面馆。", "Fùjìn yǒujiā hǎochī de miànguǎn", "Di sekitar sini ada kedai mi yang enak.", hskLevel = 3),
                        Word("w36_3", "楼梯", "lóutī", "tangga", "Kosakata HSK 3", "附近有家好吃的面馆。", "Fùjìn yǒujiā hǎochī de miànguǎn", "Di sekitar sini ada kedai mi yang enak.", hskLevel = 3)
                    ),
                    exercises = bab36Stage1Part1Exercises,
                    exercisesPart1 = bab36Stage1Part1Exercises,
                    exercisesPart2 = bab36Stage1Part2Exercises
                ),
                Lesson(
                    id = "u36_l2",
                    title = "Lift, Lantai & Aman",
                    subtitle = "Kosakata 电梯, 层, 安全",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 电梯, 层, 安全.",
                    newWords = listOf(
                        Word("w36_4", "电梯", "diàntī", "lift / elevator", "Kosakata HSK 3", "我们坐电梯上十层。", "Wǒmen zuò diàntī shàngshí céng", "Kita naik lift ke lantai sepuluh.", hskLevel = 3),
                        Word("w36_5", "层", "céng", "lantai / lapis", "Kosakata HSK 3", "我们坐电梯上十层。", "Wǒmen zuò diàntī shàngshí céng", "Kita naik lift ke lantai sepuluh.", hskLevel = 3),
                        Word("w36_6", "安全", "ānquán", "aman / keselamatan", "Kosakata HSK 3", "我们坐电梯上十层。", "Wǒmen zuò diàntī shàngshí céng", "Kita naik lift ke lantai sepuluh.", hskLevel = 3)
                    ),
                    exercises = bab36Stage2Part1Exercises,
                    exercisesPart1 = bab36Stage2Part1Exercises,
                    exercisesPart2 = bab36Stage2Part2Exercises
                ),
                Lesson(
                    id = "u36_l3",
                    title = "Tenang, Lingkungan & Tempat",
                    subtitle = "Kosakata 安静, 环境, 地方",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 安静, 环境, 地方.",
                    newWords = listOf(
                        Word("w36_7", "安静", "ānjìng", "tenang / hening", "Kosakata HSK 3", "图书馆里非常安静。", "Túshūguǎn lǐ fēicháng ānjìng", "Di dalam perpustakaan sangat tenang.", hskLevel = 3),
                        Word("w36_8", "环境", "huánjìng", "lingkungan", "Kosakata HSK 3", "图书馆里非常安静。", "Túshūguǎn lǐ fēicháng ānjìng", "Di dalam perpustakaan sangat tenang.", hskLevel = 3),
                        Word("w36_9", "地方", "dìfang", "tempat", "Kosakata HSK 3", "图书馆里非常安静。", "Túshūguǎn lǐ fēicháng ānjìng", "Di dalam perpustakaan sangat tenang.", hskLevel = 3)
                    ),
                    exercises = bab36Stage3Part1Exercises,
                    exercisesPart1 = bab36Stage3Part1Exercises,
                    exercisesPart2 = bab36Stage3Part2Exercises
                ),
                Lesson(
                    id = "u36_l4",
                    title = "Lokasi, Taman & Kebun Bunga",
                    subtitle = "Kosakata 地点, 园, 花园",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 地点, 园, 花园.",
                    newWords = listOf(
                        Word("w36_10", "地点", "dìdiǎn", "lokasi / titik tempat", "Kosakata HSK 3", "集合地点在校门口。", "Jíhé dìdiǎn zài xiàoménkǒu", "Titik kumpul ada di depan gerbang sekolah.", hskLevel = 3),
                        Word("w36_11", "园", "yuán", "taman / kebun", "Kosakata HSK 3", "集合地点在校门口。", "Jíhé dìdiǎn zài xiàoménkǒu", "Titik kumpul ada di depan gerbang sekolah.", hskLevel = 3),
                        Word("w36_12", "花园", "huāyuán", "taman bunga", "Kosakata HSK 3", "集合地点在校门口。", "Jíhé dìdiǎn zài xiàoménkǒu", "Titik kumpul ada di depan gerbang sekolah.", hskLevel = 3)
                    ),
                    exercises = bab36Stage4Part1Exercises,
                    exercisesPart1 = bab36Stage4Part1Exercises,
                    exercisesPart2 = bab36Stage4Part2Exercises
                ),
                Lesson(
                    id = "u36_l5",
                    title = "Taman Kota, Rumput & Padang Rumput",
                    subtitle = "Kosakata 公园, 草, 草地",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 公园, 草, 草地.",
                    newWords = listOf(
                        Word("w36_13", "公园", "gōngyuán", "taman kota", "Kosakata HSK 3", "周末去公园散散步。", "Zhōumò qù gōngyuán sànsanbù", "Akhir pekan jalan santai di taman kota.", hskLevel = 3),
                        Word("w36_14", "草", "cǎo", "rumput", "Kosakata HSK 3", "周末去公园散散步。", "Zhōumò qù gōngyuán sànsanbù", "Akhir pekan jalan santai di taman kota.", hskLevel = 3),
                        Word("w36_15", "草地", "cǎodì", "padang rumput", "Kosakata HSK 3", "周末去公园散散步。", "Zhōumò qù gōngyuán sànsanbù", "Akhir pekan jalan santai di taman kota.", hskLevel = 3)
                    ),
                    exercises = bab36Stage5Part1Exercises,
                    exercisesPart1 = bab36Stage5Part1Exercises,
                    exercisesPart2 = bab36Stage5Part2Exercises
                ),
                Lesson(
                    id = "u36_l6",
                    title = "Pohon, Mengurus & Cara",
                    subtitle = "Kosakata 树, 办, 办法",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 树, 办, 办法.",
                    newWords = listOf(
                        Word("w36_16", "树", "shù", "pohon", "Kosakata HSK 3", "路边种满了大树。", "Lùbiān zhòngmǎn le dà shù", "Di pinggir jalan ditanami banyak pohon besar.", hskLevel = 3),
                        Word("w36_17", "办", "bàn", "mengurus / mengadakan", "Kosakata HSK 3", "路边种满了大树。", "Lùbiān zhòngmǎn le dà shù", "Di pinggir jalan ditanami banyak pohon besar.", hskLevel = 3),
                        Word("w36_18", "办法", "bànfǎ", "cara / solusi", "Kosakata HSK 3", "路边种满了大树。", "Lùbiān zhòngmǎn le dà shù", "Di pinggir jalan ditanami banyak pohon besar.", hskLevel = 3)
                    ),
                    exercises = bab36Stage6Part1Exercises,
                    exercisesPart1 = bab36Stage6Part1Exercises,
                    exercisesPart2 = bab36Stage6Part2Exercises
                ),
                Lesson(
                    id = "u36_l7",
                    title = "Hilang & Hati-hati",
                    subtitle = "Kosakata 丢, 小心",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 丢, 小心.",
                    newWords = listOf(
                        Word("w36_19", "丢", "diū", "hilang / membuang", "Kosakata HSK 3", "出门保管好东西别丢了。", "Chūmén bǎoguǎnhǎo dōngxi biédiū le", "Saat keluar jaga barang baik-baik jangan sampai hilang.", hskLevel = 3),
                        Word("w36_20", "小心", "xiǎoxīn", "hati-hati", "Kosakata HSK 3", "出门保管好东西别丢了。", "Chūmén bǎoguǎnhǎo dōngxi biédiū le", "Saat keluar jaga barang baik-baik jangan sampai hilang.", hskLevel = 3)
                    ),
                    exercises = bab36Stage7Part1Exercises,
                    exercisesPart1 = bab36Stage7Part1Exercises,
                    exercisesPart2 = bab36Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_37",
            unitNumber = 37,
            title = "Arah Mata Angin & Kota",
            subtitle = "Timur & Barat, Barat, Selatan & Daerah Selatan, Utara, Daerah Utara & Timur Laut, Tenggara, Barat Laut & Barat Daya",
            bannerTitle = "Arah Mata Angin & Kota",
            emoji = "",
            level = "Level 37 (HSK 3)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u37_n1", "Timur & Barat", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u37_l1"),
                PathNode("u37_n2", "Barat, Selatan & Daerah Selatan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u37_l2"),
                PathNode("u37_n3", "Utara, Daerah Utara & Timur Laut", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u37_l3"),
                PathNode("u37_n4", "Tenggara, Barat Laut & Barat Daya", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u37_l4"),
                PathNode("u37_n5", "Tengah, Di Tengah & Kota", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u37_l5"),
                PathNode("u37_n6", "Kota Administratif, Jalan Kota & Jalan Raya", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u37_l6"),
                PathNode("u37_n7", "Tepi Jalan & Persimpangan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u37_l7"),
                PathNode("u37_n8", "Kuis Cerita Bab 37", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u37_l1"),
                PathNode("u37_n9", "Review & Checkpoint Bab 37", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u37_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u37_l1",
                    title = "Timur & Barat",
                    subtitle = "Kosakata 东, 东方, 西",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 东, 东方, 西.",
                    newWords = listOf(
                        Word("w37_1", "东", "dōng", "timur", "Kosakata HSK 3", "太阳从东边升起。", "Tàiyáng cóng dōng biān shēngqǐ", "Matahari terbit dari arah timur.", hskLevel = 3),
                        Word("w37_2", "东方", "dōngfāng", "arah timur", "Kosakata HSK 3", "太阳从东边升起。", "Tàiyáng cóng dōng biān shēngqǐ", "Matahari terbit dari arah timur.", hskLevel = 3),
                        Word("w37_3", "西", "xī", "barat", "Kosakata HSK 3", "太阳从东边升起。", "Tàiyáng cóng dōng biān shēngqǐ", "Matahari terbit dari arah timur.", hskLevel = 3)
                    ),
                    exercises = bab37Stage1Part1Exercises,
                    exercisesPart1 = bab37Stage1Part1Exercises,
                    exercisesPart2 = bab37Stage1Part2Exercises
                ),
                Lesson(
                    id = "u37_l2",
                    title = "Barat, Selatan & Daerah Selatan",
                    subtitle = "Kosakata 西方, 南, 南方",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 西方, 南, 南方.",
                    newWords = listOf(
                        Word("w37_4", "西方", "xīfāng", "arah barat / dunia barat", "Kosakata HSK 3", "太阳从西方落下。", "Tàiyáng cóng xīfāng luòxià", "Matahari terbenam di arah barat.", hskLevel = 3),
                        Word("w37_5", "南", "nán", "selatan", "Kosakata HSK 3", "太阳从西方落下。", "Tàiyáng cóng xīfāng luòxià", "Matahari terbenam di arah barat.", hskLevel = 3),
                        Word("w37_6", "南方", "nánfāng", "daerah selatan", "Kosakata HSK 3", "太阳从西方落下。", "Tàiyáng cóng xīfāng luòxià", "Matahari terbenam di arah barat.", hskLevel = 3)
                    ),
                    exercises = bab37Stage2Part1Exercises,
                    exercisesPart1 = bab37Stage2Part1Exercises,
                    exercisesPart2 = bab37Stage2Part2Exercises
                ),
                Lesson(
                    id = "u37_l3",
                    title = "Utara, Daerah Utara & Timur Laut",
                    subtitle = "Kosakata 北, 北方, 东北",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 北, 北方, 东北.",
                    newWords = listOf(
                        Word("w37_7", "北", "běi", "utara", "Kosakata HSK 3", "大门朝北开着。", "Dàmén cháo běi kāizhe", "Pintu gerbang utama menghadap ke utara.", hskLevel = 3),
                        Word("w37_8", "北方", "běifāng", "daerah utara", "Kosakata HSK 3", "大门朝北开着。", "Dàmén cháo běi kāizhe", "Pintu gerbang utama menghadap ke utara.", hskLevel = 3),
                        Word("w37_9", "东北", "dōngběi", "timur laut", "Kosakata HSK 3", "大门朝北开着。", "Dàmén cháo běi kāizhe", "Pintu gerbang utama menghadap ke utara.", hskLevel = 3)
                    ),
                    exercises = bab37Stage3Part1Exercises,
                    exercisesPart1 = bab37Stage3Part1Exercises,
                    exercisesPart2 = bab37Stage3Part2Exercises
                ),
                Lesson(
                    id = "u37_l4",
                    title = "Tenggara, Barat Laut & Barat Daya",
                    subtitle = "Kosakata 东南, 西北, 西南",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 东南, 西北, 西南.",
                    newWords = listOf(
                        Word("w37_10", "东南", "dōngnán", "tenggara", "Kosakata HSK 3", "印尼在亚洲东南部。", "Yìnní zài Yàzhōu dōngnán bù", "Indonesia berada di bagian tenggara Asia.", hskLevel = 3),
                        Word("w37_11", "西北", "xīběi", "barat laut", "Kosakata HSK 3", "印尼在亚洲东南部。", "Yìnní zài Yàzhōu dōngnán bù", "Indonesia berada di bagian tenggara Asia.", hskLevel = 3),
                        Word("w37_12", "西南", "xīnán", "barat daya", "Kosakata HSK 3", "印尼在亚洲东南部。", "Yìnní zài Yàzhōu dōngnán bù", "Indonesia berada di bagian tenggara Asia.", hskLevel = 3)
                    ),
                    exercises = bab37Stage4Part1Exercises,
                    exercisesPart1 = bab37Stage4Part1Exercises,
                    exercisesPart2 = bab37Stage4Part2Exercises
                ),
                Lesson(
                    id = "u37_l5",
                    title = "Tengah, Di Tengah & Kota",
                    subtitle = "Kosakata 中, 中间, 城市",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 中, 中间, 城市.",
                    newWords = listOf(
                        Word("w37_13", "中", "zhōng", "tengah / dalam", "Kosakata HSK 3", "桌子中间放着花瓶。", "Zhuōzi zhōngjiān fàngzhe huāpíng", "Di tengah meja diletakkan vas bunga.", hskLevel = 3),
                        Word("w37_14", "中间", "zhōngjiān", "di tengah", "Kosakata HSK 3", "桌子中间放着花瓶。", "Zhuōzi zhōngjiān fàngzhe huāpíng", "Di tengah meja diletakkan vas bunga.", hskLevel = 3),
                        Word("w37_15", "城市", "chéngshì", "kota", "Kosakata HSK 3", "桌子中间放着花瓶。", "Zhuōzi zhōngjiān fàngzhe huāpíng", "Di tengah meja diletakkan vas bunga.", hskLevel = 3)
                    ),
                    exercises = bab37Stage5Part1Exercises,
                    exercisesPart1 = bab37Stage5Part1Exercises,
                    exercisesPart2 = bab37Stage5Part2Exercises
                ),
                Lesson(
                    id = "u37_l6",
                    title = "Kota Administratif, Jalan Kota & Jalan Raya",
                    subtitle = "Kosakata 市, 街, 马路",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 市, 街, 马路.",
                    newWords = listOf(
                        Word("w37_16", "市", "shì", "kota administratif", "Kosakata HSK 3", "周末去商业街逛逛。", "Zhōumò qù shāngyè jiē guàngguang", "Akhir pekan jalan-jalan ke jalan pertokoan.", hskLevel = 3),
                        Word("w37_17", "街", "jiē", "jalan kota", "Kosakata HSK 3", "周末去商业街逛逛。", "Zhōumò qù shāngyè jiē guàngguang", "Akhir pekan jalan-jalan ke jalan pertokoan.", hskLevel = 3),
                        Word("w37_18", "马路", "mǎlù", "jalan raya", "Kosakata HSK 3", "周末去商业街逛逛。", "Zhōumò qù shāngyè jiē guàngguang", "Akhir pekan jalan-jalan ke jalan pertokoan.", hskLevel = 3)
                    ),
                    exercises = bab37Stage6Part1Exercises,
                    exercisesPart1 = bab37Stage6Part1Exercises,
                    exercisesPart2 = bab37Stage6Part2Exercises
                ),
                Lesson(
                    id = "u37_l7",
                    title = "Tepi Jalan & Persimpangan",
                    subtitle = "Kosakata 路边, 路口",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 路边, 路口.",
                    newWords = listOf(
                        Word("w37_19", "路边", "lùbiān", "tepi jalan", "Kosakata HSK 3", "路边停着几辆车。", "Lùbiān tíngzhe jǐ liàng chē", "Di tepi jalan terparkir beberapa mobil.", hskLevel = 3),
                        Word("w37_20", "路口", "lùkǒu", "persimpangan", "Kosakata HSK 3", "路边停着几辆车。", "Lùbiān tíngzhe jǐ liàng chē", "Di tepi jalan terparkir beberapa mobil.", hskLevel = 3)
                    ),
                    exercises = bab37Stage7Part1Exercises,
                    exercisesPart1 = bab37Stage7Part1Exercises,
                    exercisesPart2 = bab37Stage7Part2Exercises
                )
            )
        )
        UnitCourse(
            id = "unit_38",
            unitNumber = 38,
            title = "Transportasi & Mobilitas Kota",
            subtitle = "Mobil, Sepeda & Kereta Cepat, Kapal, Stasiun & Melewati, Mengendarai, Menjemput & Lepas Landas, Meninggalkan, Berangkat & Terlambat",
            bannerTitle = "Transportasi & Mobilitas Kota",
            emoji = "",
            level = "Level 38 (HSK 3)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u38_n1", "Mobil, Sepeda & Kereta Cepat", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u38_l1"),
                PathNode("u38_n2", "Kapal, Stasiun & Melewati", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u38_l2"),
                PathNode("u38_n3", "Mengendarai, Menjemput & Lepas Landas", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u38_l3"),
                PathNode("u38_n4", "Meninggalkan, Berangkat & Terlambat", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u38_l4"),
                PathNode("u38_n5", "Praktis, Unit Kendaraan & Supir", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u38_l5"),
                PathNode("u38_n6", "Lampu Lalu Lintas, Periksa Tiket & Delay", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u38_l6"),
                PathNode("u38_n7", "Arah & Menuju", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u38_l7"),
                PathNode("u38_n8", "Kuis Cerita Bab 38", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u38_l1"),
                PathNode("u38_n9", "Review & Checkpoint Bab 38", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u38_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u38_l1",
                    title = "Mobil, Sepeda & Kereta Cepat",
                    subtitle = "Kosakata 汽车, 自行车, 高铁",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 汽车, 自行车, 高铁.",
                    newWords = listOf(
                        Word("w38_1", "汽车", "qìchē", "mobil", "Kosakata HSK 3", "坐高铁既快又稳。", "Zuò gāotiě jìkuài yòu wěn", "Naik kereta cepat selain cepat juga stabil.", hskLevel = 3),
                        Word("w38_2", "自行车", "zìxíngchē", "sepeda", "Kosakata HSK 3", "坐高铁既快又稳。", "Zuò gāotiě jìkuài yòu wěn", "Naik kereta cepat selain cepat juga stabil.", hskLevel = 3),
                        Word("w38_3", "高铁", "gāotiě", "kereta cepat", "Kosakata HSK 3", "坐高铁既快又稳。", "Zuò gāotiě jìkuài yòu wěn", "Naik kereta cepat selain cepat juga stabil.", hskLevel = 3)
                    ),
                    exercises = bab38Stage1Part1Exercises,
                    exercisesPart1 = bab38Stage1Part1Exercises,
                    exercisesPart2 = bab38Stage1Part2Exercises
                ),
                Lesson(
                    id = "u38_l2",
                    title = "Kapal, Stasiun & Melewati",
                    subtitle = "Kosakata 船, 站, 经过",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 船, 站, 经过.",
                    newWords = listOf(
                        Word("w38_4", "船", "chuán", "kapal / perahu", "Kosakata HSK 3", "我们坐船去对岸。", "Wǒmen zuò chuán qù duìàn", "Kami naik perahu ke seberang.", hskLevel = 3),
                        Word("w38_5", "站", "zhàn", "stasiun / halte", "Kosakata HSK 3", "我们坐船去对岸。", "Wǒmen zuò chuán qù duìàn", "Kami naik perahu ke seberang.", hskLevel = 3),
                        Word("w38_6", "经过", "jīngguò", "melewati", "Kosakata HSK 3", "我们坐船去对岸。", "Wǒmen zuò chuán qù duìàn", "Kami naik perahu ke seberang.", hskLevel = 3)
                    ),
                    exercises = bab38Stage2Part1Exercises,
                    exercisesPart1 = bab38Stage2Part1Exercises,
                    exercisesPart2 = bab38Stage2Part2Exercises
                ),
                Lesson(
                    id = "u38_l3",
                    title = "Mengendarai, Menjemput & Lepas Landas",
                    subtitle = "Kosakata 骑, 接, 起飞",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 骑, 接, 起飞.",
                    newWords = listOf(
                        Word("w38_7", "骑", "qí", "mengendarai (sepeda/motor)", "Kosakata HSK 3", "我去机场接朋友。", "Wǒ qù jīchǎng jiē péngyou", "Saya pergi ke bandara menjemput teman.", hskLevel = 3),
                        Word("w38_8", "接", "jiē", "menjemput / menerima", "Kosakata HSK 3", "我去机场接朋友。", "Wǒ qù jīchǎng jiē péngyou", "Saya pergi ke bandara menjemput teman.", hskLevel = 3),
                        Word("w38_9", "起飞", "qǐfēi", "lepas landas", "Kosakata HSK 3", "我去机场接朋友。", "Wǒ qù jīchǎng jiē péngyou", "Saya pergi ke bandara menjemput teman.", hskLevel = 3)
                    ),
                    exercises = bab38Stage3Part1Exercises,
                    exercisesPart1 = bab38Stage3Part1Exercises,
                    exercisesPart2 = bab38Stage3Part2Exercises
                ),
                Lesson(
                    id = "u38_l4",
                    title = "Meninggalkan, Berangkat & Terlambat",
                    subtitle = "Kosakata 离开, 出发, 迟到",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 离开, 出发, 迟到.",
                    newWords = listOf(
                        Word("w38_10", "离开", "líkāi", "meninggalkan", "Kosakata HSK 3", "我们明早八点出发。", "Wǒmen míngzǎo bādiǎn chūfā", "Kita berangkat besok pagi jam delapan.", hskLevel = 3),
                        Word("w38_11", "出发", "chūfā", "berangkat", "Kosakata HSK 3", "我们明早八点出发。", "Wǒmen míngzǎo bādiǎn chūfā", "Kita berangkat besok pagi jam delapan.", hskLevel = 3),
                        Word("w38_12", "迟到", "chídào", "terlambat", "Kosakata HSK 3", "我们明早八点出发。", "Wǒmen míngzǎo bādiǎn chūfā", "Kita berangkat besok pagi jam delapan.", hskLevel = 3)
                    ),
                    exercises = bab38Stage4Part1Exercises,
                    exercisesPart1 = bab38Stage4Part1Exercises,
                    exercisesPart2 = bab38Stage4Part2Exercises
                ),
                Lesson(
                    id = "u38_l5",
                    title = "Praktis, Unit Kendaraan & Supir",
                    subtitle = "Kosakata 方便, 辆, 司机",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 方便, 辆, 司机.",
                    newWords = listOf(
                        Word("w38_13", "方便", "fāngbiàn", "praktis / mudah", "Kosakata HSK 3", "这里交通非常方便。", "Zhèlǐ jiāotōng fēicháng fāngbiàn", "Transportasi di sini sangat praktis.", hskLevel = 3),
                        Word("w38_14", "辆", "liàng", "unit (kendaraan)", "Kosakata HSK 3", "这里交通非常方便。", "Zhèlǐ jiāotōng fēicháng fāngbiàn", "Transportasi di sini sangat praktis.", hskLevel = 3),
                        Word("w38_15", "司机", "sījī", "supir / pengemudi", "Kosakata HSK 3", "这里交通非常方便。", "Zhèlǐ jiāotōng fēicháng fāngbiàn", "Transportasi di sini sangat praktis.", hskLevel = 3)
                    ),
                    exercises = bab38Stage5Part1Exercises,
                    exercisesPart1 = bab38Stage5Part1Exercises,
                    exercisesPart2 = bab38Stage5Part2Exercises
                ),
                Lesson(
                    id = "u38_l6",
                    title = "Lampu Lalu Lintas, Periksa Tiket & Delay",
                    subtitle = "Kosakata 红绿灯, 检票, 晚点",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 红绿灯, 检票, 晚点.",
                    newWords = listOf(
                        Word("w38_16", "红绿灯", "hónglǜdēng", "lampu lalu lintas", "Kosakata HSK 3", "火车已经开始检票了。", "Huǒchē yǐjīng kāishǐ jiǎnpiào le", "Kereta sudah mulai pemeriksaan tiket.", hskLevel = 3),
                        Word("w38_17", "检票", "jiǎnpiào", "periksa tiket", "Kosakata HSK 3", "火车已经开始检票了。", "Huǒchē yǐjīng kāishǐ jiǎnpiào le", "Kereta sudah mulai pemeriksaan tiket.", hskLevel = 3),
                        Word("w38_18", "晚点", "wǎndiǎn", "delay / telat jadwal", "Kosakata HSK 3", "火车已经开始检票了。", "Huǒchē yǐjīng kāishǐ jiǎnpiào le", "Kereta sudah mulai pemeriksaan tiket.", hskLevel = 3)
                    ),
                    exercises = bab38Stage6Part1Exercises,
                    exercisesPart1 = bab38Stage6Part1Exercises,
                    exercisesPart2 = bab38Stage6Part2Exercises
                ),
                Lesson(
                    id = "u38_l7",
                    title = "Arah & Menuju",
                    subtitle = "Kosakata 方向, 向",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 方向, 向.",
                    newWords = listOf(
                        Word("w38_19", "方向", "fāngxiàng", "arah / haluan", "Kosakata HSK 3", "请问地铁站在哪个方向。", "Qǐngwèn dìtiě zhànzài nǎge fāngxiàng", "Permisi, stasiun MRT di arah mana?", hskLevel = 3),
                        Word("w38_20", "向", "xiàng", "menuju / ke arah", "Kosakata HSK 3", "请问地铁站在哪个方向。", "Qǐngwèn dìtiě zhànzài nǎge fāngxiàng", "Permisi, stasiun MRT di arah mana?", hskLevel = 3)
                    ),
                    exercises = bab38Stage7Part1Exercises,
                    exercisesPart1 = bab38Stage7Part1Exercises,
                    exercisesPart2 = bab38Stage7Part2Exercises
                )
            )
        )
        UnitCourse(
            id = "unit_39",
            unitNumber = 39,
            title = "Pariwisata & Dokumentasi",
            subtitle = "Hotel, Paspor & Wisatawan, Tamu, Bertamu & Mentraktir, Menyambut, Hadiah & Memotret, Berfoto, Foto & Kamera",
            bannerTitle = "Pariwisata & Dokumentasi",
            emoji = "",
            level = "Level 39 (HSK 3)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u39_n1", "Hotel, Paspor & Wisatawan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u39_l1"),
                PathNode("u39_n2", "Tamu, Bertamu & Mentraktir", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u39_l2"),
                PathNode("u39_n3", "Menyambut, Hadiah & Memotret", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u39_l3"),
                PathNode("u39_n4", "Berfoto, Foto & Kamera", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u39_l4"),
                PathNode("u39_n5", "Mengambil Foto, Negara & Dunia", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u39_l5"),
                PathNode("u39_n6", "Luar Kota, Masa Liburan & Mulai Libur", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u39_l6"),
                PathNode("u39_n7", "Merayakan Festival & Hari Raya", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u39_l7"),
                PathNode("u39_n8", "Kuis Cerita Bab 39", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u39_l1"),
                PathNode("u39_n9", "Review & Checkpoint Bab 39", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u39_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u39_l1",
                    title = "Hotel, Paspor & Wisatawan",
                    subtitle = "Kosakata 宾馆, 护照, 游客",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 宾馆, 护照, 游客.",
                    newWords = listOf(
                        Word("w39_1", "宾馆", "bīnguǎn", "hotel / wisma", "Kosakata HSK 3", "我们住在海边宾馆。", "Wǒmen zhù zài hǎibiān bīnguǎn", "Kami menginap di hotel tepi pantai.", hskLevel = 3),
                        Word("w39_2", "护照", "hùzhào", "paspor", "Kosakata HSK 3", "我们住在海边宾馆。", "Wǒmen zhù zài hǎibiān bīnguǎn", "Kami menginap di hotel tepi pantai.", hskLevel = 3),
                        Word("w39_3", "游客", "yóukè", "wisatawan", "Kosakata HSK 3", "我们住在海边宾馆。", "Wǒmen zhù zài hǎibiān bīnguǎn", "Kami menginap di hotel tepi pantai.", hskLevel = 3)
                    ),
                    exercises = bab39Stage1Part1Exercises,
                    exercisesPart1 = bab39Stage1Part1Exercises,
                    exercisesPart2 = bab39Stage1Part2Exercises
                ),
                Lesson(
                    id = "u39_l2",
                    title = "Tamu, Bertamu & Mentraktir",
                    subtitle = "Kosakata 客人, 做客, 请客",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 客人, 做客, 请客.",
                    newWords = listOf(
                        Word("w39_4", "客人", "kèrén", "tamu", "Kosakata HSK 3", "家里今天来客人了。", "Jiālǐ jīntiān lái kèrén le", "Hari ini ada tamu datang ke rumah.", hskLevel = 3),
                        Word("w39_5", "做客", "zuòkè", "bertamu", "Kosakata HSK 3", "家里今天来客人了。", "Jiālǐ jīntiān lái kèrén le", "Hari ini ada tamu datang ke rumah.", hskLevel = 3),
                        Word("w39_6", "请客", "qǐngkè", "mentraktir", "Kosakata HSK 3", "家里今天来客人了。", "Jiālǐ jīntiān lái kèrén le", "Hari ini ada tamu datang ke rumah.", hskLevel = 3)
                    ),
                    exercises = bab39Stage2Part1Exercises,
                    exercisesPart1 = bab39Stage2Part1Exercises,
                    exercisesPart2 = bab39Stage2Part2Exercises
                ),
                Lesson(
                    id = "u39_l3",
                    title = "Menyambut, Hadiah & Memotret",
                    subtitle = "Kosakata 欢迎, 礼物, 照",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 欢迎, 礼物, 照.",
                    newWords = listOf(
                        Word("w39_7", "欢迎", "huānyíng", "menyambut / selamat datang", "Kosakata HSK 3", "热烈欢迎大家到来。", "Rèliè huānyíng dàjiā dàolái", "Selamat datang hangat atas kehadiran semua.", hskLevel = 3),
                        Word("w39_8", "礼物", "lǐwù", "hadiah / kado", "Kosakata HSK 3", "热烈欢迎大家到来。", "Rèliè huānyíng dàjiā dàolái", "Selamat datang hangat atas kehadiran semua.", hskLevel = 3),
                        Word("w39_9", "照", "zhào", "memotret / menyinari", "Kosakata HSK 3", "热烈欢迎大家到来。", "Rèliè huānyíng dàjiā dàolái", "Selamat datang hangat atas kehadiran semua.", hskLevel = 3)
                    ),
                    exercises = bab39Stage3Part1Exercises,
                    exercisesPart1 = bab39Stage3Part1Exercises,
                    exercisesPart2 = bab39Stage3Part2Exercises
                ),
                Lesson(
                    id = "u39_l4",
                    title = "Berfoto, Foto & Kamera",
                    subtitle = "Kosakata 照相, 照片, 相机",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 照相, 照片, 相机.",
                    newWords = listOf(
                        Word("w39_10", "照相", "zhàoxiàng", "berfoto", "Kosakata HSK 3", "我们在门口照相吧。", "Wǒmen zài ménkǒu zhàoxiàng ba", "Yuk kita berfoto di depan pintu.", hskLevel = 3),
                        Word("w39_11", "照片", "zhàopiàn", "foto", "Kosakata HSK 3", "我们在门口照相吧。", "Wǒmen zài ménkǒu zhàoxiàng ba", "Yuk kita berfoto di depan pintu.", hskLevel = 3),
                        Word("w39_12", "相机", "xiàngjī", "kamera", "Kosakata HSK 3", "我们在门口照相吧。", "Wǒmen zài ménkǒu zhàoxiàng ba", "Yuk kita berfoto di depan pintu.", hskLevel = 3)
                    ),
                    exercises = bab39Stage4Part1Exercises,
                    exercisesPart1 = bab39Stage4Part1Exercises,
                    exercisesPart2 = bab39Stage4Part2Exercises
                ),
                Lesson(
                    id = "u39_l5",
                    title = "Mengambil Foto, Negara & Dunia",
                    subtitle = "Kosakata 拍照, 国家, 世界",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 拍照, 国家, 世界.",
                    newWords = listOf(
                        Word("w39_13", "拍照", "pāizhào", "mengambil foto", "Kosakata HSK 3", "请帮我们拍张照吧。", "Qǐngbāng wǒmen pāizhāng zhào ba", "Tolong bantu ambilkan foto kami ya.", hskLevel = 3),
                        Word("w39_14", "国家", "guójiā", "negara", "Kosakata HSK 3", "请帮我们拍张照吧。", "Qǐngbāng wǒmen pāizhāng zhào ba", "Tolong bantu ambilkan foto kami ya.", hskLevel = 3),
                        Word("w39_15", "世界", "shìjiè", "dunia", "Kosakata HSK 3", "请帮我们拍张照吧。", "Qǐngbāng wǒmen pāizhāng zhào ba", "Tolong bantu ambilkan foto kami ya.", hskLevel = 3)
                    ),
                    exercises = bab39Stage5Part1Exercises,
                    exercisesPart1 = bab39Stage5Part1Exercises,
                    exercisesPart2 = bab39Stage5Part2Exercises
                ),
                Lesson(
                    id = "u39_l6",
                    title = "Luar Kota, Masa Liburan & Mulai Libur",
                    subtitle = "Kosakata 外地, 假期, 放假",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 外地, 假期, 放假.",
                    newWords = listOf(
                        Word("w39_16", "外地", "wàidì", "luar kota", "Kosakata HSK 3", "他刚从外地出差回来。", "Tāgāng cóng wàidì chūchāi huílái", "Ia baru pulang dinas dari luar kota.", hskLevel = 3),
                        Word("w39_17", "假期", "jiàqī", "masa liburan", "Kosakata HSK 3", "他刚从外地出差回来。", "Tāgāng cóng wàidì chūchāi huílái", "Ia baru pulang dinas dari luar kota.", hskLevel = 3),
                        Word("w39_18", "放假", "fàngjià", "mulai libur", "Kosakata HSK 3", "他刚从外地出差回来。", "Tāgāng cóng wàidì chūchāi huílái", "Ia baru pulang dinas dari luar kota.", hskLevel = 3)
                    ),
                    exercises = bab39Stage6Part1Exercises,
                    exercisesPart1 = bab39Stage6Part1Exercises,
                    exercisesPart2 = bab39Stage6Part2Exercises
                ),
                Lesson(
                    id = "u39_l7",
                    title = "Merayakan Festival & Hari Raya",
                    subtitle = "Kosakata 过节, 节日",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 过节, 节日.",
                    newWords = listOf(
                        Word("w39_19", "过节", "guòjié", "merayakan festival", "Kosakata HSK 3", "祝大家节日快乐。", "Zhù dàjiā jiérì kuàilè", "Selamat hari raya untuk semuanya.", hskLevel = 3),
                        Word("w39_20", "节日", "jiérì", "hari raya / festival", "Kosakata HSK 3", "祝大家节日快乐。", "Zhù dàjiā jiérì kuàilè", "Selamat hari raya untuk semuanya.", hskLevel = 3)
                    ),
                    exercises = bab39Stage7Part1Exercises,
                    exercisesPart1 = bab39Stage7Part1Exercises,
                    exercisesPart2 = bab39Stage7Part2Exercises
                )
            )
        )
        UnitCourse(
            id = "unit_40",
            unitNumber = 40,
            title = "Kehidupan Sekolah & Akademik",
            subtitle = "Kelas, Tingkat Kelas & SMP, Lingkungan Sekolah, Kepala Sekolah & Buku Pelajaran, Teks Bacaan, Semester & Kertas, Catatan, Buku Catatan & Pensil",
            bannerTitle = "Kehidupan Sekolah & Akademik",
            emoji = "",
            level = "Level 40 (HSK 3)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u40_n1", "Kelas, Tingkat Kelas & SMP", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u40_l1"),
                PathNode("u40_n2", "Lingkungan Sekolah, Kepala Sekolah & Buku Pelajaran", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u40_l2"),
                PathNode("u40_n3", "Teks Bacaan, Semester & Kertas", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u40_l3"),
                PathNode("u40_n4", "Catatan, Buku Catatan & Pensil", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u40_l4"),
                PathNode("u40_n5", "Kamus Karakter, Papan Tulis & PR", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u40_l5"),
                PathNode("u40_n6", "Mengulang Pelajaran, Soal Sulit & Matematika", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u40_l6"),
                PathNode("u40_n7", "Nilai Prestasi & Pulang Sekolah", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u40_l7"),
                PathNode("u40_n8", "Kuis Cerita Bab 40", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u40_l1"),
                PathNode("u40_n9", "Review & Checkpoint Bab 40", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u40_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u40_l1",
                    title = "Kelas, Tingkat Kelas & SMP",
                    subtitle = "Kosakata 班级, 年级, 初中",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 班级, 年级, 初中.",
                    newWords = listOf(
                        Word("w40_1", "班级", "bānjí", "rombongan belajar / kelas", "Kosakata HSK 3", "我们班级气氛很好。", "Wǒmen bānjí qìfēn hěn hǎo", "Suasana kelas kami sangat baik.", hskLevel = 3),
                        Word("w40_2", "年级", "niánjí", "tingkat kelas", "Kosakata HSK 3", "我们班级气氛很好。", "Wǒmen bānjí qìfēn hěn hǎo", "Suasana kelas kami sangat baik.", hskLevel = 3),
                        Word("w40_3", "初中", "chūzhōng", "SMP", "Kosakata HSK 3", "我们班级气氛很好。", "Wǒmen bānjí qìfēn hěn hǎo", "Suasana kelas kami sangat baik.", hskLevel = 3)
                    ),
                    exercises = bab40Stage1Part1Exercises,
                    exercisesPart1 = bab40Stage1Part1Exercises,
                    exercisesPart2 = bab40Stage1Part2Exercises
                ),
                Lesson(
                    id = "u40_l2",
                    title = "Lingkungan Sekolah, Kepala Sekolah & Buku Pelajaran",
                    subtitle = "Kosakata 校园, 校长, 课本",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 校园, 校长, 课本.",
                    newWords = listOf(
                        Word("w40_4", "校园", "xiàoyuán", "lingkungan sekolah", "Kosakata HSK 3", "清晨的校园很安静。", "Qīngchén de xiàoyuán hěn ānjìng", "Lingkungan sekolah di pagi hari sangat tenang.", hskLevel = 3),
                        Word("w40_5", "校长", "xiàozhǎng", "kepala sekolah", "Kosakata HSK 3", "清晨的校园很安静。", "Qīngchén de xiàoyuán hěn ānjìng", "Lingkungan sekolah di pagi hari sangat tenang.", hskLevel = 3),
                        Word("w40_6", "课本", "kèběn", "buku pelajaran", "Kosakata HSK 3", "清晨的校园很安静。", "Qīngchén de xiàoyuán hěn ānjìng", "Lingkungan sekolah di pagi hari sangat tenang.", hskLevel = 3)
                    ),
                    exercises = bab40Stage2Part1Exercises,
                    exercisesPart1 = bab40Stage2Part1Exercises,
                    exercisesPart2 = bab40Stage2Part2Exercises
                ),
                Lesson(
                    id = "u40_l3",
                    title = "Teks Bacaan, Semester & Kertas",
                    subtitle = "Kosakata 课文, 学期, 纸",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 课文, 学期, 纸.",
                    newWords = listOf(
                        Word("w40_7", "课文", "kèwén", "teks bacaan", "Kosakata HSK 3", "这篇课文很有趣。", "Zhè piān kèwén hěn yǒuqù", "Teks bacaan ini sangat menarik.", hskLevel = 3),
                        Word("w40_8", "学期", "xuéqī", "semester", "Kosakata HSK 3", "这篇课文很有趣。", "Zhè piān kèwén hěn yǒuqù", "Teks bacaan ini sangat menarik.", hskLevel = 3),
                        Word("w40_9", "纸", "zhǐ", "kertas", "Kosakata HSK 3", "这篇课文很有趣。", "Zhè piān kèwén hěn yǒuqù", "Teks bacaan ini sangat menarik.", hskLevel = 3)
                    ),
                    exercises = bab40Stage3Part1Exercises,
                    exercisesPart1 = bab40Stage3Part1Exercises,
                    exercisesPart2 = bab40Stage3Part2Exercises
                ),
                Lesson(
                    id = "u40_l4",
                    title = "Catatan, Buku Catatan & Pensil",
                    subtitle = "Kosakata 笔记, 笔记本, 铅笔",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 笔记, 笔记本, 铅笔.",
                    newWords = listOf(
                        Word("w40_10", "笔记", "bǐjì", "catatan ringkas", "Kosakata HSK 3", "上课要认真记笔记。", "Shàngkè yào rènzhēn jì bǐjì", "Saat pelajaran harus tekun mencatat.", hskLevel = 3),
                        Word("w40_11", "笔记本", "bǐjìběn", "buku catatan", "Kosakata HSK 3", "上课要认真记笔记。", "Shàngkè yào rènzhēn jì bǐjì", "Saat pelajaran harus tekun mencatat.", hskLevel = 3),
                        Word("w40_12", "铅笔", "qiānbǐ", "pensil", "Kosakata HSK 3", "上课要认真记笔记。", "Shàngkè yào rènzhēn jì bǐjì", "Saat pelajaran harus tekun mencatat.", hskLevel = 3)
                    ),
                    exercises = bab40Stage4Part1Exercises,
                    exercisesPart1 = bab40Stage4Part1Exercises,
                    exercisesPart2 = bab40Stage4Part2Exercises
                ),
                Lesson(
                    id = "u40_l5",
                    title = "Kamus Karakter, Papan Tulis & PR",
                    subtitle = "Kosakata 字典, 黑板, 作业",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 字典, 黑板, 作业.",
                    newWords = listOf(
                        Word("w40_13", "字典", "zìdiǎn", "kamus karakter", "Kosakata HSK 3", "不认识的字查字典。", "Búrènshi de zì chá zìdiǎn", "Karakter yang belum dikenal cari di kamus.", hskLevel = 3),
                        Word("w40_14", "黑板", "hēibǎn", "papan tulis", "Kosakata HSK 3", "不认识的字查字典。", "Búrènshi de zì chá zìdiǎn", "Karakter yang belum dikenal cari di kamus.", hskLevel = 3),
                        Word("w40_15", "作业", "zuòyè", "tugas PR", "Kosakata HSK 3", "不认识的字查字典。", "Búrènshi de zì chá zìdiǎn", "Karakter yang belum dikenal cari di kamus.", hskLevel = 3)
                    ),
                    exercises = bab40Stage5Part1Exercises,
                    exercisesPart1 = bab40Stage5Part1Exercises,
                    exercisesPart2 = bab40Stage5Part2Exercises
                ),
                Lesson(
                    id = "u40_l6",
                    title = "Mengulang Pelajaran, Soal Sulit & Matematika",
                    subtitle = "Kosakata 复习, 难题, 数学",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 复习, 难题, 数学.",
                    newWords = listOf(
                        Word("w40_16", "复习", "fùxí", "mengulang pelajaran", "Kosakata HSK 3", "考前要认真复习。", "Kǎoqián yào rènzhēn fùxí", "Sebelum ujian harus tekun mengulang pelajaran.", hskLevel = 3),
                        Word("w40_17", "难题", "nántí", "soal sulit", "Kosakata HSK 3", "考前要认真复习。", "Kǎoqián yào rènzhēn fùxí", "Sebelum ujian harus tekun mengulang pelajaran.", hskLevel = 3),
                        Word("w40_18", "数学", "shùxué", "matematika", "Kosakata HSK 3", "考前要认真复习。", "Kǎoqián yào rènzhēn fùxí", "Sebelum ujian harus tekun mengulang pelajaran.", hskLevel = 3)
                    ),
                    exercises = bab40Stage6Part1Exercises,
                    exercisesPart1 = bab40Stage6Part1Exercises,
                    exercisesPart2 = bab40Stage6Part2Exercises
                ),
                Lesson(
                    id = "u40_l7",
                    title = "Nilai Prestasi & Pulang Sekolah",
                    subtitle = "Kosakata 成绩, 放学",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 成绩, 放学.",
                    newWords = listOf(
                        Word("w40_19", "成绩", "chéngjì", "nilai prestasi", "Kosakata HSK 3", "这次考试成绩进步了。", "Zhècì kǎoshì chéngjì jìnbù le", "Nilai ujian kali ini mengalami kemajuan.", hskLevel = 3),
                        Word("w40_20", "放学", "fàngxué", "pulang sekolah", "Kosakata HSK 3", "这次考试成绩进步了。", "Zhècì kǎoshì chéngjì jìnbù le", "Nilai ujian kali ini mengalami kemajuan.", hskLevel = 3)
                    ),
                    exercises = bab40Stage7Part1Exercises,
                    exercisesPart1 = bab40Stage7Part1Exercises,
                    exercisesPart2 = bab40Stage7Part2Exercises
                )
            )
        )
        UnitCourse(
            id = "unit_41",
            unitNumber = 41,
            title = "Kemahiran Bahasa Mandarin",
            subtitle = "Bahasa, Kamus Bahasa & Satuan Kalimat, Kalimat, Paragraf & Halaman, Dialog, Berbicara & Menjawab, Kabarnya, Jelas & Memahami",
            bannerTitle = "Kemahiran Bahasa Mandarin",
            emoji = "",
            level = "Level 41 (HSK 3)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u41_n1", "Bahasa, Kamus Bahasa & Satuan Kalimat", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u41_l1"),
                PathNode("u41_n2", "Kalimat, Paragraf & Halaman", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u41_l2"),
                PathNode("u41_n3", "Dialog, Berbicara & Menjawab", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u41_l3"),
                PathNode("u41_n4", "Kabarnya, Jelas & Memahami", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u41_l4"),
                PathNode("u41_n5", "Paham, Mengenal Baik & Meningkatkan", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u41_l5"),
                PathNode("u41_n6", "Tingkat Kemahiran, Melatih & Berlatih", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u41_l6"),
                PathNode("u41_n7", "Memeriksa & Bahasa Asing", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u41_l7"),
                PathNode("u41_n8", "Kuis Cerita Bab 41", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u41_l1"),
                PathNode("u41_n9", "Review & Checkpoint Bab 41", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u41_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u41_l1",
                    title = "Bahasa, Kamus Bahasa & Satuan Kalimat",
                    subtitle = "Kosakata 语言, 词典, 句",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 语言, 词典, 句.",
                    newWords = listOf(
                        Word("w41_1", "语言", "yǔyán", "bahasa", "Kosakata HSK 3", "语言是沟通的桥梁。", "Yǔyán shì gōutōng de qiáoliáng", "Bahasa adalah jembatan komunikasi.", hskLevel = 3),
                        Word("w41_2", "词典", "cídiǎn", "kamus bahasa", "Kosakata HSK 3", "语言是沟通的桥梁。", "Yǔyán shì gōutōng de qiáoliáng", "Bahasa adalah jembatan komunikasi.", hskLevel = 3),
                        Word("w41_3", "句", "jù", "kalimat (satuan)", "Kosakata HSK 3", "语言是沟通的桥梁。", "Yǔyán shì gōutōng de qiáoliáng", "Bahasa adalah jembatan komunikasi.", hskLevel = 3)
                    ),
                    exercises = bab41Stage1Part1Exercises,
                    exercisesPart1 = bab41Stage1Part1Exercises,
                    exercisesPart2 = bab41Stage1Part2Exercises
                ),
                Lesson(
                    id = "u41_l2",
                    title = "Kalimat, Paragraf & Halaman",
                    subtitle = "Kosakata 句子, 段, 页",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 句子, 段, 页.",
                    newWords = listOf(
                        Word("w41_4", "句子", "jùzi", "kalimat", "Kosakata HSK 3", "请用新词造个句子。", "Qǐngyòng xīncí zào gè jùzi", "Silakan buat satu kalimat dengan kata baru.", hskLevel = 3),
                        Word("w41_5", "段", "duàn", "paragraf / petikan", "Kosakata HSK 3", "请用新词造个句子。", "Qǐngyòng xīncí zào gè jùzi", "Silakan buat satu kalimat dengan kata baru.", hskLevel = 3),
                        Word("w41_6", "页", "yè", "halaman", "Kosakata HSK 3", "请用新词造个句子。", "Qǐngyòng xīncí zào gè jùzi", "Silakan buat satu kalimat dengan kata baru.", hskLevel = 3)
                    ),
                    exercises = bab41Stage2Part1Exercises,
                    exercisesPart1 = bab41Stage2Part1Exercises,
                    exercisesPart2 = bab41Stage2Part2Exercises
                ),
                Lesson(
                    id = "u41_l3",
                    title = "Dialog, Berbicara & Menjawab",
                    subtitle = "Kosakata 对话, 讲, 回答",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 对话, 讲, 回答.",
                    newWords = listOf(
                        Word("w41_7", "对话", "duìhuà", "dialog percakapan", "Kosakata HSK 3", "请听下面这段对话。", "Qǐngtīng xiàmiàn zhè duàn duìhuà", "Silakan dengarkan dialog berikut ini.", hskLevel = 3),
                        Word("w41_8", "讲", "jiǎng", "berbicara / menjelaskan", "Kosakata HSK 3", "请听下面这段对话。", "Qǐngtīng xiàmiàn zhè duàn duìhuà", "Silakan dengarkan dialog berikut ini.", hskLevel = 3),
                        Word("w41_9", "回答", "huídá", "menjawab", "Kosakata HSK 3", "请听下面这段对话。", "Qǐngtīng xiàmiàn zhè duàn duìhuà", "Silakan dengarkan dialog berikut ini.", hskLevel = 3)
                    ),
                    exercises = bab41Stage3Part1Exercises,
                    exercisesPart1 = bab41Stage3Part1Exercises,
                    exercisesPart2 = bab41Stage3Part2Exercises
                ),
                Lesson(
                    id = "u41_l4",
                    title = "Kabarnya, Jelas & Memahami",
                    subtitle = "Kosakata 听说, 清楚, 懂得",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 听说, 清楚, 懂得.",
                    newWords = listOf(
                        Word("w41_10", "听说", "tīngshuō", "kabarnya / mendengar", "Kosakata HSK 3", "听说你会说中文。", "Tīngshuō nǐ huì shuō Zhōngwén", "Kabarnya kamu bisa berbicara bahasa Mandarin.", hskLevel = 3),
                        Word("w41_11", "清楚", "qīngchu", "jelas / terang", "Kosakata HSK 3", "听说你会说中文。", "Tīngshuō nǐ huì shuō Zhōngwén", "Kabarnya kamu bisa berbicara bahasa Mandarin.", hskLevel = 3),
                        Word("w41_12", "懂得", "dǒngde", "memahami makna", "Kosakata HSK 3", "听说你会说中文。", "Tīngshuō nǐ huì shuō Zhōngwén", "Kabarnya kamu bisa berbicara bahasa Mandarin.", hskLevel = 3)
                    ),
                    exercises = bab41Stage4Part1Exercises,
                    exercisesPart1 = bab41Stage4Part1Exercises,
                    exercisesPart2 = bab41Stage4Part2Exercises
                ),
                Lesson(
                    id = "u41_l5",
                    title = "Paham, Mengenal Baik & Meningkatkan",
                    subtitle = "Kosakata 明白, 了解, 提高",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 明白, 了解, 提高.",
                    newWords = listOf(
                        Word("w41_13", "明白", "míngbai", "paham / mengerti", "Kosakata HSK 3", "我完全明白你的意思。", "Wǒ wánquán míngbai nǐde yìsi", "Saya sepenuhnya paham maksud kamu.", hskLevel = 3),
                        Word("w41_14", "了解", "liǎojiě", "mengenal baik / mengetahui", "Kosakata HSK 3", "我完全明白你的意思。", "Wǒ wánquán míngbai nǐde yìsi", "Saya sepenuhnya paham maksud kamu.", hskLevel = 3),
                        Word("w41_15", "提高", "tígāo", "meningkatkan", "Kosakata HSK 3", "我完全明白你的意思。", "Wǒ wánquán míngbai nǐde yìsi", "Saya sepenuhnya paham maksud kamu.", hskLevel = 3)
                    ),
                    exercises = bab41Stage5Part1Exercises,
                    exercisesPart1 = bab41Stage5Part1Exercises,
                    exercisesPart2 = bab41Stage5Part2Exercises
                ),
                Lesson(
                    id = "u41_l6",
                    title = "Tingkat Kemahiran, Melatih & Berlatih",
                    subtitle = "Kosakata 水平, 练, 练习",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 水平, 练, 练习.",
                    newWords = listOf(
                        Word("w41_16", "水平", "shuǐpíng", "tingkat kemahiran", "Kosakata HSK 3", "她的汉语水平很高。", "Tā de Hànyǔ shuǐpíng hěngāo", "Tingkat kemahiran Mandarinnya sangat tinggi.", hskLevel = 3),
                        Word("w41_17", "练", "liàn", "melatih", "Kosakata HSK 3", "她的汉语水平很高。", "Tā de Hànyǔ shuǐpíng hěngāo", "Tingkat kemahiran Mandarinnya sangat tinggi.", hskLevel = 3),
                        Word("w41_18", "练习", "liànxí", "berlatih / latihan", "Kosakata HSK 3", "她的汉语水平很高。", "Tā de Hànyǔ shuǐpíng hěngāo", "Tingkat kemahiran Mandarinnya sangat tinggi.", hskLevel = 3)
                    ),
                    exercises = bab41Stage6Part1Exercises,
                    exercisesPart1 = bab41Stage6Part1Exercises,
                    exercisesPart2 = bab41Stage6Part2Exercises
                ),
                Lesson(
                    id = "u41_l7",
                    title = "Memeriksa & Bahasa Asing",
                    subtitle = "Kosakata 查, 外语",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 查, 外语.",
                    newWords = listOf(
                        Word("w41_19", "查", "chá", "memeriksa / mencari info", "Kosakata HSK 3", "我上网查一下资料。", "Wǒ shàngwǎng chá yíxià zīliào", "Saya cari informasi sebentar di internet.", hskLevel = 3),
                        Word("w41_20", "外语", "wàiyǔ", "bahasa asing", "Kosakata HSK 3", "我上网查一下资料。", "Wǒ shàngwǎng chá yíxià zīliào", "Saya cari informasi sebentar di internet.", hskLevel = 3)
                    ),
                    exercises = bab41Stage7Part1Exercises,
                    exercisesPart1 = bab41Stage7Part1Exercises,
                    exercisesPart2 = bab41Stage7Part2Exercises
                )
            )
        )
        UnitCourse(
            id = "unit_42",
            unitNumber = 42,
            title = "Dunia Kerja & Kantor",
            subtitle = "Kantor, Rekan Kerja & Manajer, Hari Kerja, Rapat & Mengadakan Rapat, Bisa/Akan, Setuju & Memutuskan, Menyelesaikan, Syarat & Berusaha Keras",
            bannerTitle = "Dunia Kerja & Kantor",
            emoji = "",
            level = "Level 42 (HSK 3)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u42_n1", "Kantor, Rekan Kerja & Manajer", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u42_l1"),
                PathNode("u42_n2", "Hari Kerja, Rapat & Mengadakan Rapat", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u42_l2"),
                PathNode("u42_n3", "Bisa/Akan, Setuju & Memutuskan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u42_l3"),
                PathNode("u42_n4", "Menyelesaikan, Syarat & Berusaha Keras", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u42_l4"),
                PathNode("u42_n5", "Izin Cuti, Berlibur Cuti & Pelayanan", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u42_l5"),
                PathNode("u42_n6", "Mengirim, Menerima & Daftar Nama", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u42_l6"),
                PathNode("u42_n7", "Pegawai & Menyelesaikan Masalah", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u42_l7"),
                PathNode("u42_n8", "Kuis Cerita Bab 42", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u42_l1"),
                PathNode("u42_n9", "Review & Checkpoint Bab 42", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u42_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u42_l1",
                    title = "Kantor, Rekan Kerja & Manajer",
                    subtitle = "Kosakata 办公室, 同事, 经理",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 办公室, 同事, 经理.",
                    newWords = listOf(
                        Word("w42_1", "办公室", "bàngōngshì", "ruang kantor", "Kosakata HSK 3", "同事们相处很融洽。", "Tóngshì men xiāngchǔ hěn róngqià", "Para rekan kerja bergaul sangat akrab.", hskLevel = 3),
                        Word("w42_2", "同事", "tóngshì", "rekan kerja", "Kosakata HSK 3", "同事们相处很融洽。", "Tóngshì men xiāngchǔ hěn róngqià", "Para rekan kerja bergaul sangat akrab.", hskLevel = 3),
                        Word("w42_3", "经理", "jīnglǐ", "manajer", "Kosakata HSK 3", "同事们相处很融洽。", "Tóngshì men xiāngchǔ hěn róngqià", "Para rekan kerja bergaul sangat akrab.", hskLevel = 3)
                    ),
                    exercises = bab42Stage1Part1Exercises,
                    exercisesPart1 = bab42Stage1Part1Exercises,
                    exercisesPart2 = bab42Stage1Part2Exercises
                ),
                Lesson(
                    id = "u42_l2",
                    title = "Hari Kerja, Rapat & Mengadakan Rapat",
                    subtitle = "Kosakata 工作日, 会议, 开会",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 工作日, 会议, 开会.",
                    newWords = listOf(
                        Word("w42_4", "工作日", "gōngzuòrì", "hari kerja", "Kosakata HSK 3", "上午十点准时开会。", "Shàngwǔ shídiǎn zhǔnshí kāihuì", "Pagi pukul sepuluh tepat rapat dimulai.", hskLevel = 3),
                        Word("w42_5", "会议", "huìyì", "rapat dinas", "Kosakata HSK 3", "上午十点准时开会。", "Shàngwǔ shídiǎn zhǔnshí kāihuì", "Pagi pukul sepuluh tepat rapat dimulai.", hskLevel = 3),
                        Word("w42_6", "开会", "kāihuì", "mengadakan rapat", "Kosakata HSK 3", "上午十点准时开会。", "Shàngwǔ shídiǎn zhǔnshí kāihuì", "Pagi pukul sepuluh tepat rapat dimulai.", hskLevel = 3)
                    ),
                    exercises = bab42Stage2Part1Exercises,
                    exercisesPart1 = bab42Stage2Part1Exercises,
                    exercisesPart2 = bab42Stage2Part2Exercises
                ),
                Lesson(
                    id = "u42_l3",
                    title = "Bisa/Akan, Setuju & Memutuskan",
                    subtitle = "Kosakata 会, 同意, 决定",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 会, 同意, 决定.",
                    newWords = listOf(
                        Word("w42_7", "会", "huì", "bisa / akan", "Kosakata HSK 3", "大家都同意这个方案。", "Dàjiā dōu tóngyì zhègè fāngàn", "Semua orang setuju dengan rencana ini.", hskLevel = 3),
                        Word("w42_8", "同意", "tóngyì", "setuju", "Kosakata HSK 3", "大家都同意这个方案。", "Dàjiā dōu tóngyì zhègè fāngàn", "Semua orang setuju dengan rencana ini.", hskLevel = 3),
                        Word("w42_9", "决定", "juédìng", "memutuskan", "Kosakata HSK 3", "大家都同意这个方案。", "Dàjiā dōu tóngyì zhègè fāngàn", "Semua orang setuju dengan rencana ini.", hskLevel = 3)
                    ),
                    exercises = bab42Stage3Part1Exercises,
                    exercisesPart1 = bab42Stage3Part1Exercises,
                    exercisesPart2 = bab42Stage3Part2Exercises
                ),
                Lesson(
                    id = "u42_l4",
                    title = "Menyelesaikan, Syarat & Berusaha Keras",
                    subtitle = "Kosakata 完成, 要求, 努力",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 完成, 要求, 努力.",
                    newWords = listOf(
                        Word("w42_10", "完成", "wánchéng", "menyelesaikan", "Kosakata HSK 3", "任务已经提前完成了。", "Rènwu yǐjīng tíqián wánchéng le", "Tugas sudah diselesaikan lebih awal.", hskLevel = 3),
                        Word("w42_11", "要求", "yāoqiú", "syarat / tuntutan", "Kosakata HSK 3", "任务已经提前完成了。", "Rènwu yǐjīng tíqián wánchéng le", "Tugas sudah diselesaikan lebih awal.", hskLevel = 3),
                        Word("w42_12", "努力", "nǔlì", "berusaha keras", "Kosakata HSK 3", "任务已经提前完成了。", "Rènwu yǐjīng tíqián wánchéng le", "Tugas sudah diselesaikan lebih awal.", hskLevel = 3)
                    ),
                    exercises = bab42Stage4Part1Exercises,
                    exercisesPart1 = bab42Stage4Part1Exercises,
                    exercisesPart2 = bab42Stage4Part2Exercises
                ),
                Lesson(
                    id = "u42_l5",
                    title = "Izin Cuti, Berlibur Cuti & Pelayanan",
                    subtitle = "Kosakata 请假, 休假, 服务",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 请假, 休假, 服务.",
                    newWords = listOf(
                        Word("w42_13", "请假", "qǐngjià", "izin cuti", "Kosakata HSK 3", "身体不舒服可以请假。", "Shēntǐ bùshūfu kěyǐ qǐngjià", "Kalau kurang enak badan boleh izin cuti.", hskLevel = 3),
                        Word("w42_14", "休假", "xiūjià", "berlibur cuti", "Kosakata HSK 3", "身体不舒服可以请假。", "Shēntǐ bùshūfu kěyǐ qǐngjià", "Kalau kurang enak badan boleh izin cuti.", hskLevel = 3),
                        Word("w42_15", "服务", "fúwù", "pelayanan", "Kosakata HSK 3", "身体不舒服可以请假。", "Shēntǐ bùshūfu kěyǐ qǐngjià", "Kalau kurang enak badan boleh izin cuti.", hskLevel = 3)
                    ),
                    exercises = bab42Stage5Part1Exercises,
                    exercisesPart1 = bab42Stage5Part1Exercises,
                    exercisesPart2 = bab42Stage5Part2Exercises
                ),
                Lesson(
                    id = "u42_l6",
                    title = "Mengirim, Menerima & Daftar Nama",
                    subtitle = "Kosakata 发, 收, 名单",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 发, 收, 名单.",
                    newWords = listOf(
                        Word("w42_16", "发", "fā", "mengirim / membagi", "Kosakata HSK 3", "文件已经发给你了。", "Wénjiàn yǐjīng fāgěi nǐ le", "Dokumen sudah dikirimkan kepada kamu.", hskLevel = 3),
                        Word("w42_17", "收", "shōu", "menerima / mengumpulkan", "Kosakata HSK 3", "文件已经发给你了。", "Wénjiàn yǐjīng fāgěi nǐ le", "Dokumen sudah dikirimkan kepada kamu.", hskLevel = 3),
                        Word("w42_18", "名单", "míngdān", "daftar nama", "Kosakata HSK 3", "文件已经发给你了。", "Wénjiàn yǐjīng fāgěi nǐ le", "Dokumen sudah dikirimkan kepada kamu.", hskLevel = 3)
                    ),
                    exercises = bab42Stage6Part1Exercises,
                    exercisesPart1 = bab42Stage6Part1Exercises,
                    exercisesPart2 = bab42Stage6Part2Exercises
                ),
                Lesson(
                    id = "u42_l7",
                    title = "Pegawai & Menyelesaikan Masalah",
                    subtitle = "Kosakata 员, 解决",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 员, 解决.",
                    newWords = listOf(
                        Word("w42_19", "员", "yuán", "pegawai / anggota", "Kosakata HSK 3", "这个难题终于解决了。", "Zhègè nántí zhōngyú jiějué le", "Masalah sulit ini akhirnya terselesaikan.", hskLevel = 3),
                        Word("w42_20", "解决", "jiějué", "menyelesaikan (masalah)", "Kosakata HSK 3", "这个难题终于解决了。", "Zhègè nántí zhōngyú jiějué le", "Masalah sulit ini akhirnya terselesaikan.", hskLevel = 3)
                    ),
                    exercises = bab42Stage7Part1Exercises,
                    exercisesPart1 = bab42Stage7Part1Exercises,
                    exercisesPart2 = bab42Stage7Part2Exercises
                )
            )
        )
        UnitCourse(
            id = "unit_43",
            unitNumber = 43,
            title = "Internet & Digital",
            subtitle = "Situs Web, E-Book & Earphone, Koran, Berita & Surat, Pucuk Surat, Email & Kotak Masuk, Menyalakan, Mematikan & Nomor",
            bannerTitle = "Internet & Digital",
            emoji = "",
            level = "Level 43 (HSK 3)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u43_n1", "Situs Web, E-Book & Earphone", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u43_l1"),
                PathNode("u43_n2", "Koran, Berita & Surat", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u43_l2"),
                PathNode("u43_n3", "Pucuk Surat, Email & Kotak Masuk", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u43_l3"),
                PathNode("u43_n4", "Menyalakan, Mematikan & Nomor", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u43_l4"),
                PathNode("u43_n5", "Menerima Kiriman, Mendapat Sambutan & Menanggung", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u43_l5"),
                PathNode("u43_n6", "Memperhatikan, Tentang & Berkaitan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u43_l6"),
                PathNode("u43_n7", "Permainan & Kebudayaan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u43_l7"),
                PathNode("u43_n8", "Kuis Cerita Bab 43", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u43_l1"),
                PathNode("u43_n9", "Review & Checkpoint Bab 43", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u43_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u43_l1",
                    title = "Situs Web, E-Book & Earphone",
                    subtitle = "Kosakata 网站, 电子书, 耳机",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 网站, 电子书, 耳机.",
                    newWords = listOf(
                        Word("w43_1", "网站", "wǎngzhàn", "situs web", "Kosakata HSK 3", "这个网站资料很全。", "Zhège wǎngzhàn zīliào hěn quán", "Materi di situs web ini sangat lengkap.", hskLevel = 3),
                        Word("w43_2", "电子书", "diànzǐshū", "buku elektronik", "Kosakata HSK 3", "这个网站资料很全。", "Zhège wǎngzhàn zīliào hěn quán", "Materi di situs web ini sangat lengkap.", hskLevel = 3),
                        Word("w43_3", "耳机", "ěrjī", "headphone / earphone", "Kosakata HSK 3", "这个网站资料很全。", "Zhège wǎngzhàn zīliào hěn quán", "Materi di situs web ini sangat lengkap.", hskLevel = 3)
                    ),
                    exercises = bab43Stage1Part1Exercises,
                    exercisesPart1 = bab43Stage1Part1Exercises,
                    exercisesPart2 = bab43Stage1Part2Exercises
                ),
                Lesson(
                    id = "u43_l2",
                    title = "Koran, Berita & Surat",
                    subtitle = "Kosakata 报纸, 新闻, 信",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 报纸, 新闻, 信.",
                    newWords = listOf(
                        Word("w43_4", "报纸", "bàozhǐ", "koran cetak", "Kosakata HSK 3", "爷爷早上爱看报纸。", "Yéye zǎoshang ài kàn bàozhǐ", "Kakek pagi hari suka membaca koran.", hskLevel = 3),
                        Word("w43_5", "新闻", "xīnwén", "berita", "Kosakata HSK 3", "爷爷早上爱看报纸。", "Yéye zǎoshang ài kàn bàozhǐ", "Kakek pagi hari suka membaca koran.", hskLevel = 3),
                        Word("w43_6", "信", "xìn", "surat pos", "Kosakata HSK 3", "爷爷早上爱看报纸。", "Yéye zǎoshang ài kàn bàozhǐ", "Kakek pagi hari suka membaca koran.", hskLevel = 3)
                    ),
                    exercises = bab43Stage2Part1Exercises,
                    exercisesPart1 = bab43Stage2Part1Exercises,
                    exercisesPart2 = bab43Stage2Part2Exercises
                ),
                Lesson(
                    id = "u43_l3",
                    title = "Pucuk Surat, Email & Kotak Masuk",
                    subtitle = "Kosakata 封, 邮件, 邮箱",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 封, 邮件, 邮箱.",
                    newWords = listOf(
                        Word("w43_7", "封", "fēng", "pucuk (surat/email)", "Kosakata HSK 3", "我给你发了封邮件。", "Wǒgěi nǐfā le fēng yóujiàn", "Saya sudah mengirimkan sepucuk email kepadamu.", hskLevel = 3),
                        Word("w43_8", "邮件", "yóujiàn", "email / surel", "Kosakata HSK 3", "我给你发了封邮件。", "Wǒgěi nǐfā le fēng yóujiàn", "Saya sudah mengirimkan sepucuk email kepadamu.", hskLevel = 3),
                        Word("w43_9", "邮箱", "yóuxiāng", "kotak surat / inbox", "Kosakata HSK 3", "我给你发了封邮件。", "Wǒgěi nǐfā le fēng yóujiàn", "Saya sudah mengirimkan sepucuk email kepadamu.", hskLevel = 3)
                    ),
                    exercises = bab43Stage3Part1Exercises,
                    exercisesPart1 = bab43Stage3Part1Exercises,
                    exercisesPart2 = bab43Stage3Part2Exercises
                ),
                Lesson(
                    id = "u43_l4",
                    title = "Menyalakan, Mematikan & Nomor",
                    subtitle = "Kosakata 开机, 关机, 号码",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 开机, 关机, 号码.",
                    newWords = listOf(
                        Word("w43_10", "开机", "kāijī", "menyalakan gawai", "Kosakata HSK 3", "飞机起飞前请关机。", "Fēijī qǐfēi qián qǐng guānjī", "Sebelum pesawat lepas landas harap matikan ponsel.", hskLevel = 3),
                        Word("w43_11", "关机", "guānjī", "mematikan gawai", "Kosakata HSK 3", "飞机起飞前请关机。", "Fēijī qǐfēi qián qǐng guānjī", "Sebelum pesawat lepas landas harap matikan ponsel.", hskLevel = 3),
                        Word("w43_12", "号码", "hàomǎ", "nomor telepon", "Kosakata HSK 3", "飞机起飞前请关机。", "Fēijī qǐfēi qián qǐng guānjī", "Sebelum pesawat lepas landas harap matikan ponsel.", hskLevel = 3)
                    ),
                    exercises = bab43Stage4Part1Exercises,
                    exercisesPart1 = bab43Stage4Part1Exercises,
                    exercisesPart2 = bab43Stage4Part2Exercises
                ),
                Lesson(
                    id = "u43_l5",
                    title = "Menerima Kiriman, Mendapat Sambutan & Menanggung",
                    subtitle = "Kosakata 收到, 受到, 受",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 收到, 受到, 受.",
                    newWords = listOf(
                        Word("w43_13", "收到", "shōudào", "menerima kiriman", "Kosakata HSK 3", "快递今天上午收到了。", "Kuàidì jīntiān shàngwǔ shōudào le", "Paket kurir sudah diterima pagi ini.", hskLevel = 3),
                        Word("w43_14", "受到", "shòudào", "mendapat sambutan/pujian", "Kosakata HSK 3", "快递今天上午收到了。", "Kuàidì jīntiān shàngwǔ shōudào le", "Paket kurir sudah diterima pagi ini.", hskLevel = 3),
                        Word("w43_15", "受", "shòu", "menerima / menanggung", "Kosakata HSK 3", "快递今天上午收到了。", "Kuàidì jīntiān shàngwǔ shōudào le", "Paket kurir sudah diterima pagi ini.", hskLevel = 3)
                    ),
                    exercises = bab43Stage5Part1Exercises,
                    exercisesPart1 = bab43Stage5Part1Exercises,
                    exercisesPart2 = bab43Stage5Part2Exercises
                ),
                Lesson(
                    id = "u43_l6",
                    title = "Memperhatikan, Tentang & Berkaitan",
                    subtitle = "Kosakata 关注, 关于, 有关",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 关注, 关于, 有关.",
                    newWords = listOf(
                        Word("w43_16", "关注", "guānzhù", "menaruh perhatian / follow", "Kosakata HSK 3", "大家很关注环保问题。", "Dàjiā hěn guānzhù huánbǎo wèntí", "Semua orang sangat memperhatikan isu lingkungan.", hskLevel = 3),
                        Word("w43_17", "关于", "guānyú", "tentang / mengenai", "Kosakata HSK 3", "大家很关注环保问题。", "Dàjiā hěn guānzhù huánbǎo wèntí", "Semua orang sangat memperhatikan isu lingkungan.", hskLevel = 3),
                        Word("w43_18", "有关", "yǒuguān", "berkaitan / relevan", "Kosakata HSK 3", "大家很关注环保问题。", "Dàjiā hěn guānzhù huánbǎo wèntí", "Semua orang sangat memperhatikan isu lingkungan.", hskLevel = 3)
                    ),
                    exercises = bab43Stage6Part1Exercises,
                    exercisesPart1 = bab43Stage6Part1Exercises,
                    exercisesPart2 = bab43Stage6Part2Exercises
                ),
                Lesson(
                    id = "u43_l7",
                    title = "Permainan & Kebudayaan",
                    subtitle = "Kosakata 游戏, 文化",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 游戏, 文化.",
                    newWords = listOf(
                        Word("w43_19", "游戏", "yóuxì", "permainan / game", "Kosakata HSK 3", "周末偶尔玩一会儿游戏。", "Zhōumò ǒuěr wán yíhuìr yóuxì", "Akhir pekan sesekali main game sebentar.", hskLevel = 3),
                        Word("w43_20", "文化", "wénhuà", "kebudayaan", "Kosakata HSK 3", "周末偶尔玩一会儿游戏。", "Zhōumò ǒuěr wán yíhuìr yóuxì", "Akhir pekan sesekali main game sebentar.", hskLevel = 3)
                    ),
                    exercises = bab43Stage7Part1Exercises,
                    exercisesPart1 = bab43Stage7Part1Exercises,
                    exercisesPart2 = bab43Stage7Part2Exercises
                )
            )
        )
        UnitCourse(
            id = "unit_44",
            unitNumber = 44,
            title = "Pasar, Belanja & Pembayaran",
            subtitle = "Bank, Kartu Bank & Kartu Kredit, Kartu, Jin & Kilogram, Jiao, Mao & Jenis, Segar, Lama/Bekas & Makanan Antar",
            bannerTitle = "Pasar, Belanja & Pembayaran",
            emoji = "",
            level = "Level 44 (HSK 3)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u44_n1", "Bank, Kartu Bank & Kartu Kredit", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u44_l1"),
                PathNode("u44_n2", "Kartu, Jin & Kilogram", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u44_l2"),
                PathNode("u44_n3", "Jiao, Mao & Jenis", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u44_l3"),
                PathNode("u44_n4", "Segar, Lama/Bekas & Makanan Antar", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u44_l4"),
                PathNode("u44_n5", "Berencana, Beras & Semangka", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u44_l5"),
                PathNode("u44_n6", "Pisang, Kambing & Ayam", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u44_l6"),
                PathNode("u44_n7", "Sapi & Memilih", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u44_l7"),
                PathNode("u44_n8", "Kuis Cerita Bab 44", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u44_l1"),
                PathNode("u44_n9", "Review & Checkpoint Bab 44", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u44_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u44_l1",
                    title = "Bank, Kartu Bank & Kartu Kredit",
                    subtitle = "Kosakata 银行, 银行卡, 信用卡",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 银行, 银行卡, 信用卡.",
                    newWords = listOf(
                        Word("w44_1", "银行", "yínháng", "bank", "Kosakata HSK 3", "前面路口有家银行。", "Qiánmiàn lùkǒu yǒu jiā yínháng", "Di persimpangan depan ada sebuah bank.", hskLevel = 3),
                        Word("w44_2", "银行卡", "yínhángkǎ", "kartu bank / debit", "Kosakata HSK 3", "前面路口有家银行。", "Qiánmiàn lùkǒu yǒu jiā yínháng", "Di persimpangan depan ada sebuah bank.", hskLevel = 3),
                        Word("w44_3", "信用卡", "xìnyòngkǎ", "kartu kredit", "Kosakata HSK 3", "前面路口有家银行。", "Qiánmiàn lùkǒu yǒu jiā yínháng", "Di persimpangan depan ada sebuah bank.", hskLevel = 3)
                    ),
                    exercises = bab44Stage1Part1Exercises,
                    exercisesPart1 = bab44Stage1Part1Exercises,
                    exercisesPart2 = bab44Stage1Part2Exercises
                ),
                Lesson(
                    id = "u44_l2",
                    title = "Kartu, Jin & Kilogram",
                    subtitle = "Kosakata 卡, 斤, 公斤",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 卡, 斤, 公斤.",
                    newWords = listOf(
                        Word("w44_4", "卡", "kǎ", "kartu", "Kosakata HSK 3", "进地铁站要刷交通卡。", "Jìndìtiě zhànyào shuā jiāotōng kǎ", "Masuk stasiun MRT harus tempel kartu transportasi.", hskLevel = 3),
                        Word("w44_5", "斤", "jīn", "jin (500 gram)", "Kosakata HSK 3", "进地铁站要刷交通卡。", "Jìndìtiě zhànyào shuā jiāotōng kǎ", "Masuk stasiun MRT harus tempel kartu transportasi.", hskLevel = 3),
                        Word("w44_6", "公斤", "gōngjīn", "kilogram (kg)", "Kosakata HSK 3", "进地铁站要刷交通卡。", "Jìndìtiě zhànyào shuā jiāotōng kǎ", "Masuk stasiun MRT harus tempel kartu transportasi.", hskLevel = 3)
                    ),
                    exercises = bab44Stage2Part1Exercises,
                    exercisesPart1 = bab44Stage2Part1Exercises,
                    exercisesPart2 = bab44Stage2Part2Exercises
                ),
                Lesson(
                    id = "u44_l3",
                    title = "Jiao, Mao & Jenis",
                    subtitle = "Kosakata 角, 毛, 种",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 角, 毛, 种.",
                    newWords = listOf(
                        Word("w44_7", "角", "jiǎo", "jiao (satuan uang formal)", "Kosakata HSK 3", "这支笔三块五毛。", "Zhèzhī bǐsān kuài wǔ máo", "Pena ini harganya tiga yuan lima mao.", hskLevel = 3),
                        Word("w44_8", "毛", "máo", "mao (satuan uang lisan)", "Kosakata HSK 3", "这支笔三块五毛。", "Zhèzhī bǐsān kuài wǔ máo", "Pena ini harganya tiga yuan lima mao.", hskLevel = 3),
                        Word("w44_9", "种", "zhǒng", "macam / jenis", "Kosakata HSK 3", "这支笔三块五毛。", "Zhèzhī bǐsān kuài wǔ máo", "Pena ini harganya tiga yuan lima mao.", hskLevel = 3)
                    ),
                    exercises = bab44Stage3Part1Exercises,
                    exercisesPart1 = bab44Stage3Part1Exercises,
                    exercisesPart2 = bab44Stage3Part2Exercises
                ),
                Lesson(
                    id = "u44_l4",
                    title = "Segar, Lama/Bekas & Makanan Antar",
                    subtitle = "Kosakata 新鲜, 旧, 外卖",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 新鲜, 旧, 外卖.",
                    newWords = listOf(
                        Word("w44_10", "新鲜", "xīnxiān", "segar", "Kosakata HSK 3", "早市的蔬菜特别新鲜。", "Zǎoshì de shūcài tèbié xīnxiān", "Sayuran di pasar pagi sangat segar.", hskLevel = 3),
                        Word("w44_11", "旧", "jiù", "lama / bekas", "Kosakata HSK 3", "早市的蔬菜特别新鲜。", "Zǎoshì de shūcài tèbié xīnxiān", "Sayuran di pasar pagi sangat segar.", hskLevel = 3),
                        Word("w44_12", "外卖", "wàimài", "makanan antar / delivery", "Kosakata HSK 3", "早市的蔬菜特别新鲜。", "Zǎoshì de shūcài tèbié xīnxiān", "Sayuran di pasar pagi sangat segar.", hskLevel = 3)
                    ),
                    exercises = bab44Stage4Part1Exercises,
                    exercisesPart1 = bab44Stage4Part1Exercises,
                    exercisesPart2 = bab44Stage4Part2Exercises
                ),
                Lesson(
                    id = "u44_l5",
                    title = "Berencana, Beras & Semangka",
                    subtitle = "Kosakata 打算, 米, 西瓜",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 打算, 米, 西瓜.",
                    newWords = listOf(
                        Word("w44_13", "打算", "dǎsuàn", "berencana / niat", "Kosakata HSK 3", "周末你打算去哪儿玩。", "Zhōumònǐ dǎsuàn qù nǎr wán", "Akhir pekan kamu berencana jalan-jalan ke mana?", hskLevel = 3),
                        Word("w44_14", "米", "mǐ", "beras / nasi", "Kosakata HSK 3", "周末你打算去哪儿玩。", "Zhōumònǐ dǎsuàn qù nǎr wán", "Akhir pekan kamu berencana jalan-jalan ke mana?", hskLevel = 3),
                        Word("w44_15", "西瓜", "xīguā", "semangka", "Kosakata HSK 3", "周末你打算去哪儿玩。", "Zhōumònǐ dǎsuàn qù nǎr wán", "Akhir pekan kamu berencana jalan-jalan ke mana?", hskLevel = 3)
                    ),
                    exercises = bab44Stage5Part1Exercises,
                    exercisesPart1 = bab44Stage5Part1Exercises,
                    exercisesPart2 = bab44Stage5Part2Exercises
                ),
                Lesson(
                    id = "u44_l6",
                    title = "Pisang, Kambing & Ayam",
                    subtitle = "Kosakata 香蕉, 羊, 鸡",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 香蕉, 羊, 鸡.",
                    newWords = listOf(
                        Word("w44_16", "香蕉", "xiāngjiāo", "pisang", "Kosakata HSK 3", "每天吃根香蕉补充能量。", "Měitiān chīgēn xiāngjiāo bǔchōng néngliàng", "Setiap hari makan sepotong pisang menambah energi.", hskLevel = 3),
                        Word("w44_17", "羊", "yáng", "kambing / domba", "Kosakata HSK 3", "每天吃根香蕉补充能量。", "Měitiān chīgēn xiāngjiāo bǔchōng néngliàng", "Setiap hari makan sepotong pisang menambah energi.", hskLevel = 3),
                        Word("w44_18", "鸡", "jī", "ayam", "Kosakata HSK 3", "每天吃根香蕉补充能量。", "Měitiān chīgēn xiāngjiāo bǔchōng néngliàng", "Setiap hari makan sepotong pisang menambah energi.", hskLevel = 3)
                    ),
                    exercises = bab44Stage6Part1Exercises,
                    exercisesPart1 = bab44Stage6Part1Exercises,
                    exercisesPart2 = bab44Stage6Part2Exercises
                ),
                Lesson(
                    id = "u44_l7",
                    title = "Sapi & Memilih",
                    subtitle = "Kosakata 牛, 选",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 牛, 选.",
                    newWords = listOf(
                        Word("w44_19", "牛", "niú", "sapi / lembu", "Kosakata HSK 3", "这家店的牛肉面很香。", "Zhèjiā diànde niú ròumiàn hěnxiāng", "Mi daging sapi di kedai ini sangat harum.", hskLevel = 3),
                        Word("w44_20", "选", "xuǎn", "memilih", "Kosakata HSK 3", "这家店的牛肉面很香。", "Zhèjiā diànde niú ròumiàn hěnxiāng", "Mi daging sapi di kedai ini sangat harum.", hskLevel = 3)
                    ),
                    exercises = bab44Stage7Part1Exercises,
                    exercisesPart1 = bab44Stage7Part1Exercises,
                    exercisesPart2 = bab44Stage7Part2Exercises
                )
            )
        )
        UnitCourse(
            id = "unit_45",
            unitNumber = 45,
            title = "Kesehatan Tubuh & Rumah Sakit",
            subtitle = "Pasien, Rawat Inap & Keluar RS, Sehat, Demam & Flu, Memeriksa, Merasa & Lahir, Tua, Muda & Sangat/Khusus",
            bannerTitle = "Kesehatan Tubuh & Rumah Sakit",
            emoji = "",
            level = "Level 45 (HSK 3)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u45_n1", "Pasien, Rawat Inap & Keluar RS", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u45_l1"),
                PathNode("u45_n2", "Sehat, Demam & Flu", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u45_l2"),
                PathNode("u45_n3", "Memeriksa, Merasa & Lahir", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u45_l3"),
                PathNode("u45_n4", "Tua, Muda & Sangat/Khusus", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u45_l4"),
                PathNode("u45_n5", "Terjadi, Menyadari & Khawatir", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u45_l5"),
                PathNode("u45_n6", "Tenang/Lega, Memperhatikan & Dalam Hati", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u45_l6"),
                PathNode("u45_n7", "Penting & Dampak", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u45_l7"),
                PathNode("u45_n8", "Kuis Cerita Bab 45", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u45_l1"),
                PathNode("u45_n9", "Review & Checkpoint Bab 45", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u45_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u45_l1",
                    title = "Pasien, Rawat Inap & Keluar RS",
                    subtitle = "Kosakata 病人, 住院, 出院",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 病人, 住院, 出院.",
                    newWords = listOf(
                        Word("w45_1", "病人", "bìngrén", "pasien / orang sakit", "Kosakata HSK 3", "护士细心照顾每位病人。", "Hùshi xìxīn zhàogù měiwèi bìngrén", "Perawat merawat setiap pasien dengan teliti.", hskLevel = 3),
                        Word("w45_2", "住院", "zhùyuàn", "rawat inap", "Kosakata HSK 3", "护士细心照顾每位病人。", "Hùshi xìxīn zhàogù měiwèi bìngrén", "Perawat merawat setiap pasien dengan teliti.", hskLevel = 3),
                        Word("w45_3", "出院", "chūyuàn", "keluar RS (sembuh)", "Kosakata HSK 3", "护士细心照顾每位病人。", "Hùshi xìxīn zhàogù měiwèi bìngrén", "Perawat merawat setiap pasien dengan teliti.", hskLevel = 3)
                    ),
                    exercises = bab45Stage1Part1Exercises,
                    exercisesPart1 = bab45Stage1Part1Exercises,
                    exercisesPart2 = bab45Stage1Part2Exercises
                ),
                Lesson(
                    id = "u45_l2",
                    title = "Sehat, Demam & Flu",
                    subtitle = "Kosakata 健康, 发烧, 感冒",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 健康, 发烧, 感冒.",
                    newWords = listOf(
                        Word("w45_4", "健康", "jiànkāng", "sehat / kesehatan", "Kosakata HSK 3", "多喝温水预防感冒。", "Duō hē wēnshuǐ yùfáng gǎnmào", "Banyak minum air hangat untuk mencegah flu.", hskLevel = 3),
                        Word("w45_5", "发烧", "fāshāo", "demam tinggi", "Kosakata HSK 3", "多喝温水预防感冒。", "Duō hē wēnshuǐ yùfáng gǎnmào", "Banyak minum air hangat untuk mencegah flu.", hskLevel = 3),
                        Word("w45_6", "感冒", "gǎnmào", "flu / masuk angin", "Kosakata HSK 3", "多喝温水预防感冒。", "Duō hē wēnshuǐ yùfáng gǎnmào", "Banyak minum air hangat untuk mencegah flu.", hskLevel = 3)
                    ),
                    exercises = bab45Stage2Part1Exercises,
                    exercisesPart1 = bab45Stage2Part1Exercises,
                    exercisesPart2 = bab45Stage2Part2Exercises
                ),
                Lesson(
                    id = "u45_l3",
                    title = "Memeriksa, Merasa & Lahir",
                    subtitle = "Kosakata 检查, 感到, 出生",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 检查, 感到, 出生.",
                    newWords = listOf(
                        Word("w45_7", "检查", "jiǎnchá", "memeriksa / check-up", "Kosakata HSK 3", "每年最好做一次体检检查。", "Měinián zuìhǎozuò yícì tǐjiǎn jiǎnchá", "Sebaiknya lakukan pemeriksaan kesehatan setahun sekali.", hskLevel = 3),
                        Word("w45_8", "感到", "gǎndào", "merasa / merasakan", "Kosakata HSK 3", "每年最好做一次体检检查。", "Měinián zuìhǎozuò yícì tǐjiǎn jiǎnchá", "Sebaiknya lakukan pemeriksaan kesehatan setahun sekali.", hskLevel = 3),
                        Word("w45_9", "出生", "chūshēng", "lahir", "Kosakata HSK 3", "每年最好做一次体检检查。", "Měinián zuìhǎozuò yícì tǐjiǎn jiǎnchá", "Sebaiknya lakukan pemeriksaan kesehatan setahun sekali.", hskLevel = 3)
                    ),
                    exercises = bab45Stage3Part1Exercises,
                    exercisesPart1 = bab45Stage3Part1Exercises,
                    exercisesPart2 = bab45Stage3Part2Exercises
                ),
                Lesson(
                    id = "u45_l4",
                    title = "Tua, Muda & Sangat/Khusus",
                    subtitle = "Kosakata 老, 年轻, 特别",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 老, 年轻, 特别.",
                    newWords = listOf(
                        Word("w45_10", "老", "lǎo", "tua / lanjut usia", "Kosakata HSK 3", "奶奶心态依然很年轻。", "Nǎinai xīntài yīrán hěn niánqīng", "Semangat nenek tetap sangat muda.", hskLevel = 3),
                        Word("w45_11", "年轻", "niánqīng", "muda / belia", "Kosakata HSK 3", "奶奶心态依然很年轻。", "Nǎinai xīntài yīrán hěn niánqīng", "Semangat nenek tetap sangat muda.", hskLevel = 3),
                        Word("w45_12", "特别", "tèbié", "khusus / sangat", "Kosakata HSK 3", "奶奶心态依然很年轻。", "Nǎinai xīntài yīrán hěn niánqīng", "Semangat nenek tetap sangat muda.", hskLevel = 3)
                    ),
                    exercises = bab45Stage4Part1Exercises,
                    exercisesPart1 = bab45Stage4Part1Exercises,
                    exercisesPart2 = bab45Stage4Part2Exercises
                ),
                Lesson(
                    id = "u45_l5",
                    title = "Terjadi, Menyadari & Khawatir",
                    subtitle = "Kosakata 发生, 发现, 担心",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 发生, 发现, 担心.",
                    newWords = listOf(
                        Word("w45_13", "发生", "fāshēng", "terjadi / berlangsung", "Kosakata HSK 3", "刚才外面发生什么事了。", "Gāngcái wàimiàn fāshēng shénme shìle", "Barusan di luar terjadi hal apa?", hskLevel = 3),
                        Word("w45_14", "发现", "fāxiàn", "menyadari / menemukan", "Kosakata HSK 3", "刚才外面发生什么事了。", "Gāngcái wàimiàn fāshēng shénme shìle", "Barusan di luar terjadi hal apa?", hskLevel = 3),
                        Word("w45_15", "担心", "dānxīn", "khawatir / cemas", "Kosakata HSK 3", "刚才外面发生什么事了。", "Gāngcái wàimiàn fāshēng shénme shìle", "Barusan di luar terjadi hal apa?", hskLevel = 3)
                    ),
                    exercises = bab45Stage5Part1Exercises,
                    exercisesPart1 = bab45Stage5Part1Exercises,
                    exercisesPart2 = bab45Stage5Part2Exercises
                ),
                Lesson(
                    id = "u45_l6",
                    title = "Tenang/Lega, Memperhatikan & Dalam Hati",
                    subtitle = "Kosakata 放心, 注意, 心里",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 放心, 注意, 心里.",
                    newWords = listOf(
                        Word("w45_16", "放心", "fàngxīn", "tenang / lega hati", "Kosakata HSK 3", "请放心这件事交给我。", "Qǐngfàngxīn zhè jiànshì jiāogěi wǒ", "Tenang saja, urusan ini serahkan pada saya.", hskLevel = 3),
                        Word("w45_17", "注意", "zhùyì", "memperhatikan", "Kosakata HSK 3", "请放心这件事交给我。", "Qǐngfàngxīn zhè jiànshì jiāogěi wǒ", "Tenang saja, urusan ini serahkan pada saya.", hskLevel = 3),
                        Word("w45_18", "心里", "xīnlǐ", "dalam hati", "Kosakata HSK 3", "请放心这件事交给我。", "Qǐngfàngxīn zhè jiànshì jiāogěi wǒ", "Tenang saja, urusan ini serahkan pada saya.", hskLevel = 3)
                    ),
                    exercises = bab45Stage6Part1Exercises,
                    exercisesPart1 = bab45Stage6Part1Exercises,
                    exercisesPart2 = bab45Stage6Part2Exercises
                ),
                Lesson(
                    id = "u45_l7",
                    title = "Penting & Dampak",
                    subtitle = "Kosakata 重要, 影响",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 重要, 影响.",
                    newWords = listOf(
                        Word("w45_19", "重要", "zhòngyào", "penting / krusial", "Kosakata HSK 3", "充足睡眠对健康很重要。", "Chōngzú shuìmiánduì jiànkāng hěn zhòngyào", "Tidur cukup sangat penting bagi kesehatan.", hskLevel = 3),
                        Word("w45_20", "影响", "yǐngxiǎng", "dampak / memengaruhi", "Kosakata HSK 3", "充足睡眠对健康很重要。", "Chōngzú shuìmiánduì jiànkāng hěn zhòngyào", "Tidur cukup sangat penting bagi kesehatan.", hskLevel = 3)
                    ),
                    exercises = bab45Stage7Part1Exercises,
                    exercisesPart1 = bab45Stage7Part1Exercises,
                    exercisesPart2 = bab45Stage7Part2Exercises
                )
            )
        )
        UnitCourse(
            id = "unit_46",
            unitNumber = 46,
            title = "Olahraga & Kompetisi Atletik",
            subtitle = "Pertandingan, Pekan Olahraga & Atlet, Lapangan Bola, Tenis & Bulu Tangkis, Berolahraga, Olahraga Jasmani & Gedung Olahraga, Melompat, Mendaki & Meraih Skor",
            bannerTitle = "Olahraga & Kompetisi Atletik",
            emoji = "",
            level = "Level 46 (HSK 3)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u46_n1", "Pertandingan, Pekan Olahraga & Atlet", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u46_l1"),
                PathNode("u46_n2", "Lapangan Bola, Tenis & Bulu Tangkis", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u46_l2"),
                PathNode("u46_n3", "Berolahraga, Olahraga Jasmani & Gedung Olahraga", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u46_l3"),
                PathNode("u46_n4", "Melompat, Mendaki & Meraih Skor", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u46_l4"),
                PathNode("u46_n5", "Mengikuti, Bertahan Gigih & Menambah", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u46_l5"),
                PathNode("u46_n6", "Kesempatan, Mendapatkan & Memperoleh", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u46_l6"),
                PathNode("u46_n7", "Terkenal & Kuda", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u46_l7"),
                PathNode("u46_n8", "Kuis Cerita Bab 46", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u46_l1"),
                PathNode("u46_n9", "Review & Checkpoint Bab 46", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u46_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u46_l1",
                    title = "Pertandingan, Pekan Olahraga & Atlet",
                    subtitle = "Kosakata 比赛, 运动会, 运动员",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 比赛, 运动会, 运动员.",
                    newWords = listOf(
                        Word("w46_1", "比赛", "bǐsài", "pertandingan / lomba", "Kosakata HSK 3", "明天学校举办秋季运动会。", "Míngtiān xuéxiào jǔbàn qiūjì yùndònghuì", "Besok sekolah mengadakan pekan olahraga musim gugur.", hskLevel = 3),
                        Word("w46_2", "运动会", "yùndònghuì", "pekan olahraga", "Kosakata HSK 3", "明天学校举办秋季运动会。", "Míngtiān xuéxiào jǔbàn qiūjì yùndònghuì", "Besok sekolah mengadakan pekan olahraga musim gugur.", hskLevel = 3),
                        Word("w46_3", "运动员", "yùndòngyuán", "atlet / olahragawan", "Kosakata HSK 3", "明天学校举办秋季运动会。", "Míngtiān xuéxiào jǔbàn qiūjì yùndònghuì", "Besok sekolah mengadakan pekan olahraga musim gugur.", hskLevel = 3)
                    ),
                    exercises = bab46Stage1Part1Exercises,
                    exercisesPart1 = bab46Stage1Part1Exercises,
                    exercisesPart2 = bab46Stage1Part2Exercises
                ),
                Lesson(
                    id = "u46_l2",
                    title = "Lapangan Bola, Tenis & Bulu Tangkis",
                    subtitle = "Kosakata 球场, 网球, 羽毛球",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 球场, 网球, 羽毛球.",
                    newWords = listOf(
                        Word("w46_4", "球场", "qiúchǎng", "lapangan bola", "Kosakata HSK 3", "周末一起去打羽毛球吧。", "Zhōumò yìqǐ qùdǎ yǔmáoqiú ba", "Akhir pekan yuk main bulu tangkis bareng.", hskLevel = 3),
                        Word("w46_5", "网球", "wǎngqiú", "tenis lapangan", "Kosakata HSK 3", "周末一起去打羽毛球吧。", "Zhōumò yìqǐ qùdǎ yǔmáoqiú ba", "Akhir pekan yuk main bulu tangkis bareng.", hskLevel = 3),
                        Word("w46_6", "羽毛球", "yǔmáoqiú", "bulu tangkis", "Kosakata HSK 3", "周末一起去打羽毛球吧。", "Zhōumò yìqǐ qùdǎ yǔmáoqiú ba", "Akhir pekan yuk main bulu tangkis bareng.", hskLevel = 3)
                    ),
                    exercises = bab46Stage2Part1Exercises,
                    exercisesPart1 = bab46Stage2Part1Exercises,
                    exercisesPart2 = bab46Stage2Part2Exercises
                ),
                Lesson(
                    id = "u46_l3",
                    title = "Berolahraga, Olahraga Jasmani & Gedung Olahraga",
                    subtitle = "Kosakata 锻炼, 体育, 体育馆",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 锻炼, 体育, 体育馆.",
                    newWords = listOf(
                        Word("w46_7", "锻炼", "duànliàn", "berolahraga / melatih fisik", "Kosakata HSK 3", "每天坚持锻炼半小时。", "Měitiān jiānchí duànliàn bàn xiǎoshí", "Setiap hari rutin berolahraga setengah jam.", hskLevel = 3),
                        Word("w46_8", "体育", "tǐyù", "olahraga jasmani", "Kosakata HSK 3", "每天坚持锻炼半小时。", "Měitiān jiānchí duànliàn bàn xiǎoshí", "Setiap hari rutin berolahraga setengah jam.", hskLevel = 3),
                        Word("w46_9", "体育馆", "tǐyùguǎn", "gedung olahraga", "Kosakata HSK 3", "每天坚持锻炼半小时。", "Měitiān jiānchí duànliàn bàn xiǎoshí", "Setiap hari rutin berolahraga setengah jam.", hskLevel = 3)
                    ),
                    exercises = bab46Stage3Part1Exercises,
                    exercisesPart1 = bab46Stage3Part1Exercises,
                    exercisesPart2 = bab46Stage3Part2Exercises
                ),
                Lesson(
                    id = "u46_l4",
                    title = "Melompat, Mendaki & Meraih Skor",
                    subtitle = "Kosakata 跳, 爬, 得分",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 跳, 爬, 得分.",
                    newWords = listOf(
                        Word("w46_10", "跳", "tiào", "melompat / menari", "Kosakata HSK 3", "周末我们约好去爬山。", "Zhōumò wǒmen yuēhǎo qùpá shān", "Akhir pekan kami janjian pergi mendaki gunung.", hskLevel = 3),
                        Word("w46_11", "爬", "pá", "mendaki / memanjat", "Kosakata HSK 3", "周末我们约好去爬山。", "Zhōumò wǒmen yuēhǎo qùpá shān", "Akhir pekan kami janjian pergi mendaki gunung.", hskLevel = 3),
                        Word("w46_12", "得分", "défēn", "meraih skor / poin", "Kosakata HSK 3", "周末我们约好去爬山。", "Zhōumò wǒmen yuēhǎo qùpá shān", "Akhir pekan kami janjian pergi mendaki gunung.", hskLevel = 3)
                    ),
                    exercises = bab46Stage4Part1Exercises,
                    exercisesPart1 = bab46Stage4Part1Exercises,
                    exercisesPart2 = bab46Stage4Part2Exercises
                ),
                Lesson(
                    id = "u46_l5",
                    title = "Mengikuti, Bertahan Gigih & Menambah",
                    subtitle = "Kosakata 参加, 坚持, 加",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 参加, 坚持, 加.",
                    newWords = listOf(
                        Word("w46_13", "参加", "cānjiā", "mengikuti / berpartisipasi", "Kosakata HSK 3", "我报名参加了公益长跑。", "Wǒbàomíng cānjiā le gōngyì chángpǎo", "Saya mendaftar mengikuti lari jarak jauh amal.", hskLevel = 3),
                        Word("w46_14", "坚持", "jiānchí", "bertahan gigih / konsisten", "Kosakata HSK 3", "我报名参加了公益长跑。", "Wǒbàomíng cānjiā le gōngyì chángpǎo", "Saya mendaftar mengikuti lari jarak jauh amal.", hskLevel = 3),
                        Word("w46_15", "加", "jiā", "menambah / meningkatkan", "Kosakata HSK 3", "我报名参加了公益长跑。", "Wǒbàomíng cānjiā le gōngyì chángpǎo", "Saya mendaftar mengikuti lari jarak jauh amal.", hskLevel = 3)
                    ),
                    exercises = bab46Stage5Part1Exercises,
                    exercisesPart1 = bab46Stage5Part1Exercises,
                    exercisesPart2 = bab46Stage5Part2Exercises
                ),
                Lesson(
                    id = "u46_l6",
                    title = "Kesempatan, Mendapatkan & Memperoleh",
                    subtitle = "Kosakata 机会, 得到, 得",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 机会, 得到, 得.",
                    newWords = listOf(
                        Word("w46_16", "机会", "jīhuì", "peluang / kesempatan", "Kosakata HSK 3", "这次比赛是难得的机会。", "Zhècì bǐsàishì nándé de jīhuì", "Pertandingan ini adalah kesempatan yang langka.", hskLevel = 3),
                        Word("w46_17", "得到", "dédào", "mendapatkan / meraih", "Kosakata HSK 3", "这次比赛是难得的机会。", "Zhècì bǐsàishì nándé de jīhuì", "Pertandingan ini adalah kesempatan yang langka.", hskLevel = 3),
                        Word("w46_18", "得", "dé", "memperoleh", "Kosakata HSK 3", "这次比赛是难得的机会。", "Zhècì bǐsàishì nándé de jīhuì", "Pertandingan ini adalah kesempatan yang langka.", hskLevel = 3)
                    ),
                    exercises = bab46Stage6Part1Exercises,
                    exercisesPart1 = bab46Stage6Part1Exercises,
                    exercisesPart2 = bab46Stage6Part2Exercises
                ),
                Lesson(
                    id = "u46_l7",
                    title = "Terkenal & Kuda",
                    subtitle = "Kosakata 有名, 马",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 有名, 马.",
                    newWords = listOf(
                        Word("w46_19", "有名", "yǒumíng", "terkenal / masyhur", "Kosakata HSK 3", "他是位很有名的教练。", "Tāshì wèihěn yǒumíng de jiàoliàn", "Ia adalah seorang pelatih yang sangat terkenal.", hskLevel = 3),
                        Word("w46_20", "马", "mǎ", "kuda", "Kosakata HSK 3", "他是位很有名的教练。", "Tāshì wèihěn yǒumíng de jiàoliàn", "Ia adalah seorang pelatih yang sangat terkenal.", hskLevel = 3)
                    ),
                    exercises = bab46Stage7Part1Exercises,
                    exercisesPart1 = bab46Stage7Part1Exercises,
                    exercisesPart2 = bab46Stage7Part2Exercises
                )
            )
        )
        UnitCourse(
            id = "unit_47",
            unitNumber = 47,
            title = "Seni Musik & Hiburan Budaya",
            subtitle = "Musik, Pesta Gala & Acara Pertunjukan, Menampilkan, Pelukis & Cerita, Perpustakaan, Minat & Tertarik, Menggemari, Mengobrol & Ngobrol Santai",
            bannerTitle = "Seni Musik & Hiburan Budaya",
            emoji = "",
            level = "Level 47 (HSK 3)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u47_n1", "Musik, Pesta Gala & Acara Pertunjukan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u47_l1"),
                PathNode("u47_n2", "Menampilkan, Pelukis & Cerita", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u47_l2"),
                PathNode("u47_n3", "Perpustakaan, Minat & Tertarik", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u47_l3"),
                PathNode("u47_n4", "Menggemari, Mengobrol & Ngobrol Santai", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u47_l4"),
                PathNode("u47_n5", "Sesi/Pelajaran, Tokoh Ternama & Lembar", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u47_l5"),
                PathNode("u47_n6", "Cerdas, Tekun & Ramah Hangat", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u47_l6"),
                PathNode("u47_n7", "Sudah Lama & Sering Dijumpai", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u47_l7"),
                PathNode("u47_n8", "Kuis Cerita Bab 47", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u47_l1"),
                PathNode("u47_n9", "Review & Checkpoint Bab 47", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u47_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u47_l1",
                    title = "Musik, Pesta Gala & Acara Pertunjukan",
                    subtitle = "Kosakata 音乐, 晚会, 节目",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 音乐, 晚会, 节目.",
                    newWords = listOf(
                        Word("w47_1", "音乐", "yīnyuè", "musik / melodi", "Kosakata HSK 3", "听轻音乐能放松心情。", "Tīngqīng yīnyuè néng fàngsōng xīnqíng", "Mendengarkan musik lembut bisa merilekskan pikiran.", hskLevel = 3),
                        Word("w47_2", "晚会", "wǎnhuì", "pesta gala malam", "Kosakata HSK 3", "听轻音乐能放松心情。", "Tīngqīng yīnyuè néng fàngsōng xīnqíng", "Mendengarkan musik lembut bisa merilekskan pikiran.", hskLevel = 3),
                        Word("w47_3", "节目", "jiémù", "acara pertunjukan", "Kosakata HSK 3", "听轻音乐能放松心情。", "Tīngqīng yīnyuè néng fàngsōng xīnqíng", "Mendengarkan musik lembut bisa merilekskan pikiran.", hskLevel = 3)
                    ),
                    exercises = bab47Stage1Part1Exercises,
                    exercisesPart1 = bab47Stage1Part1Exercises,
                    exercisesPart2 = bab47Stage1Part2Exercises
                ),
                Lesson(
                    id = "u47_l2",
                    title = "Menampilkan, Pelukis & Cerita",
                    subtitle = "Kosakata 表演, 画家, 故事",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 表演, 画家, 故事.",
                    newWords = listOf(
                        Word("w47_4", "表演", "biǎoyǎn", "menampilkan / pentas", "Kosakata HSK 3", "他们的舞台表演很精彩。", "Tāmende wǔtái biǎoyǎn hěn jīngcǎi", "Penampilan panggung mereka sangat memukau.", hskLevel = 3),
                        Word("w47_5", "画家", "huàjiā", "pelukis / perupa", "Kosakata HSK 3", "他们的舞台表演很精彩。", "Tāmende wǔtái biǎoyǎn hěn jīngcǎi", "Penampilan panggung mereka sangat memukau.", hskLevel = 3),
                        Word("w47_6", "故事", "gùshi", "cerita / kisah", "Kosakata HSK 3", "他们的舞台表演很精彩。", "Tāmende wǔtái biǎoyǎn hěn jīngcǎi", "Penampilan panggung mereka sangat memukau.", hskLevel = 3)
                    ),
                    exercises = bab47Stage2Part1Exercises,
                    exercisesPart1 = bab47Stage2Part1Exercises,
                    exercisesPart2 = bab47Stage2Part2Exercises
                ),
                Lesson(
                    id = "u47_l3",
                    title = "Perpustakaan, Minat & Tertarik",
                    subtitle = "Kosakata 图书馆, 兴趣, 感兴趣",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 图书馆, 兴趣, 感兴趣.",
                    newWords = listOf(
                        Word("w47_7", "图书馆", "túshūguǎn", "perpustakaan", "Kosakata HSK 3", "周末我爱去图书馆看书。", "Zhōumò wǒài qù túshūguǎn kànshū", "Akhir pekan saya suka ke perpustakaan membaca buku.", hskLevel = 3),
                        Word("w47_8", "兴趣", "xìngqù", "minat / hobi", "Kosakata HSK 3", "周末我爱去图书馆看书。", "Zhōumò wǒài qù túshūguǎn kànshū", "Akhir pekan saya suka ke perpustakaan membaca buku.", hskLevel = 3),
                        Word("w47_9", "感兴趣", "gǎnxìngqù", "tertarik / berminat", "Kosakata HSK 3", "周末我爱去图书馆看书。", "Zhōumò wǒài qù túshūguǎn kànshū", "Akhir pekan saya suka ke perpustakaan membaca buku.", hskLevel = 3)
                    ),
                    exercises = bab47Stage3Part1Exercises,
                    exercisesPart1 = bab47Stage3Part1Exercises,
                    exercisesPart2 = bab47Stage3Part2Exercises
                ),
                Lesson(
                    id = "u47_l4",
                    title = "Menggemari, Mengobrol & Ngobrol Santai",
                    subtitle = "Kosakata 喜爱, 聊, 聊天儿",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 喜爱, 聊, 聊天儿.",
                    newWords = listOf(
                        Word("w47_10", "喜爱", "xǐài", "menggemari", "Kosakata HSK 3", "这首歌深受年轻人喜爱。", "Zhè shǒugē shēnshòu niánqīngrén xǐài", "Lagu ini sangat digemari anak muda.", hskLevel = 3),
                        Word("w47_11", "聊", "liáo", "mengobrol / berbincang", "Kosakata HSK 3", "这首歌深受年轻人喜爱。", "Zhè shǒugē shēnshòu niánqīngrén xǐài", "Lagu ini sangat digemari anak muda.", hskLevel = 3),
                        Word("w47_12", "聊天儿", "liáotiānr", "ngobrol santai", "Kosakata HSK 3", "这首歌深受年轻人喜爱。", "Zhè shǒugē shēnshòu niánqīngrén xǐài", "Lagu ini sangat digemari anak muda.", hskLevel = 3)
                    ),
                    exercises = bab47Stage4Part1Exercises,
                    exercisesPart1 = bab47Stage4Part1Exercises,
                    exercisesPart2 = bab47Stage4Part2Exercises
                ),
                Lesson(
                    id = "u47_l5",
                    title = "Sesi/Pelajaran, Tokoh Ternama & Lembar",
                    subtitle = "Kosakata 节, 名人, 张",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 节, 名人, 张.",
                    newWords = listOf(
                        Word("w47_13", "节", "jié", "jam pelajaran / sesi", "Kosakata HSK 3", "下午还有两节音乐课。", "Xiàwǔ háiyǒu liǎngjié yīnyuè kè", "Sore hari masih ada dua sesi pelajaran musik.", hskLevel = 3),
                        Word("w47_14", "名人", "míngrén", "tokoh ternama", "Kosakata HSK 3", "下午还有两节音乐课。", "Xiàwǔ háiyǒu liǎngjié yīnyuè kè", "Sore hari masih ada dua sesi pelajaran musik.", hskLevel = 3),
                        Word("w47_15", "张", "zhāng", "lembar / keping", "Kosakata HSK 3", "下午还有两节音乐课。", "Xiàwǔ háiyǒu liǎngjié yīnyuè kè", "Sore hari masih ada dua sesi pelajaran musik.", hskLevel = 3)
                    ),
                    exercises = bab47Stage5Part1Exercises,
                    exercisesPart1 = bab47Stage5Part1Exercises,
                    exercisesPart2 = bab47Stage5Part2Exercises
                ),
                Lesson(
                    id = "u47_l6",
                    title = "Cerdas, Tekun & Ramah Hangat",
                    subtitle = "Kosakata 聪明, 认真, 热情",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 聪明, 认真, 热情.",
                    newWords = listOf(
                        Word("w47_16", "聪明", "cōngming", "cerdas / pintar", "Kosakata HSK 3", "这个小朋友又聪明又礼貌。", "Zhègè xiǎopéngyou yòucōngming yòu lǐmào", "Anak kecil ini selain cerdas juga sopan.", hskLevel = 3),
                        Word("w47_17", "认真", "rènzhēn", "sungguh-sungguh / tekun", "Kosakata HSK 3", "这个小朋友又聪明又礼貌。", "Zhègè xiǎopéngyou yòucōngming yòu lǐmào", "Anak kecil ini selain cerdas juga sopan.", hskLevel = 3),
                        Word("w47_18", "热情", "rèqíng", "ramah hangat", "Kosakata HSK 3", "这个小朋友又聪明又礼貌。", "Zhègè xiǎopéngyou yòucōngming yòu lǐmào", "Anak kecil ini selain cerdas juga sopan.", hskLevel = 3)
                    ),
                    exercises = bab47Stage6Part1Exercises,
                    exercisesPart1 = bab47Stage6Part1Exercises,
                    exercisesPart2 = bab47Stage6Part2Exercises
                ),
                Lesson(
                    id = "u47_l7",
                    title = "Sudah Lama & Sering Dijumpai",
                    subtitle = "Kosakata 好久, 常见",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 好久, 常见.",
                    newWords = listOf(
                        Word("w47_19", "好久", "hǎojiǔ", "sudah lama", "Kosakata HSK 3", "好久不见你最近怎么样。", "Hǎojiǔ bújiàn nǐ zuìjìn zěnmeyàng", "Sudah lama tidak berjumpa, bagaimana kabarmu belakangan?", hskLevel = 3),
                        Word("w47_20", "常见", "chángjiàn", "sering dijumpai / umum", "Kosakata HSK 3", "好久不见你最近怎么样。", "Hǎojiǔ bújiàn nǐ zuìjìn zěnmeyàng", "Sudah lama tidak berjumpa, bagaimana kabarmu belakangan?", hskLevel = 3)
                    ),
                    exercises = bab47Stage7Part1Exercises,
                    exercisesPart1 = bab47Stage7Part1Exercises,
                    exercisesPart2 = bab47Stage7Part2Exercises
                )
            )
        )
        UnitCourse(
            id = "unit_48",
            unitNumber = 48,
            title = "Satwa Liar & Ekologi Alam",
            subtitle = "Hewan, Kebun Binatang & Panda Raksasa, Memelihara, Lucu & Berbunga, Matahari, Bulan & Gunung, Sungai, Laut & Tanah",
            bannerTitle = "Satwa Liar & Ekologi Alam",
            emoji = "",
            level = "Level 48 (HSK 3)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u48_n1", "Hewan, Kebun Binatang & Panda Raksasa", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u48_l1"),
                PathNode("u48_n2", "Memelihara, Lucu & Berbunga", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u48_l2"),
                PathNode("u48_n3", "Matahari, Bulan & Gunung", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u48_l3"),
                PathNode("u48_n4", "Sungai, Laut & Tanah", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u48_l4"),
                PathNode("u48_n5", "Peta, Di Mana-mana & Akhiran Benda", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u48_l5"),
                PathNode("u48_n6", "Membawa, Di Hadapan & Berasal Dari", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u48_l6"),
                PathNode("u48_n7", "Lazim Digunakan & Di Bawah", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u48_l7"),
                PathNode("u48_n8", "Kuis Cerita Bab 48", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u48_l1"),
                PathNode("u48_n9", "Review & Checkpoint Bab 48", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u48_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u48_l1",
                    title = "Hewan, Kebun Binatang & Panda Raksasa",
                    subtitle = "Kosakata 动物, 动物园, 大熊猫",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 动物, 动物园, 大熊猫.",
                    newWords = listOf(
                        Word("w48_1", "动物", "dòngwù", "hewan / satwa", "Kosakata HSK 3", "周末带孩子去动物园。", "Zhōumò dài háizi qù dòngwùyuán", "Akhir pekan ajak anak pergi ke kebun binatang.", hskLevel = 3),
                        Word("w48_2", "动物园", "dòngwùyuán", "kebun binatang", "Kosakata HSK 3", "周末带孩子去动物园。", "Zhōumò dài háizi qù dòngwùyuán", "Akhir pekan ajak anak pergi ke kebun binatang.", hskLevel = 3),
                        Word("w48_3", "大熊猫", "dàxióngmāo", "panda raksasa", "Kosakata HSK 3", "周末带孩子去动物园。", "Zhōumò dài háizi qù dòngwùyuán", "Akhir pekan ajak anak pergi ke kebun binatang.", hskLevel = 3)
                    ),
                    exercises = bab48Stage1Part1Exercises,
                    exercisesPart1 = bab48Stage1Part1Exercises,
                    exercisesPart2 = bab48Stage1Part2Exercises
                ),
                Lesson(
                    id = "u48_l2",
                    title = "Memelihara, Lucu & Berbunga",
                    subtitle = "Kosakata 养, 可爱, 开花",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 养, 可爱, 开花.",
                    newWords = listOf(
                        Word("w48_4", "养", "yǎng", "memelihara", "Kosakata HSK 3", "邻居家养了只可爱小猫。", "Línjūjiā yǎngle zhī kěài xiǎomāo", "Tetangga memelihara seekor kucing kecil yang lucu.", hskLevel = 3),
                        Word("w48_5", "可爱", "kěài", "lucu / menggemaskan", "Kosakata HSK 3", "邻居家养了只可爱小猫。", "Línjūjiā yǎngle zhī kěài xiǎomāo", "Tetangga memelihara seekor kucing kecil yang lucu.", hskLevel = 3),
                        Word("w48_6", "开花", "kāihuā", "berbunga / mekar", "Kosakata HSK 3", "邻居家养了只可爱小猫。", "Línjūjiā yǎngle zhī kěài xiǎomāo", "Tetangga memelihara seekor kucing kecil yang lucu.", hskLevel = 3)
                    ),
                    exercises = bab48Stage2Part1Exercises,
                    exercisesPart1 = bab48Stage2Part1Exercises,
                    exercisesPart2 = bab48Stage2Part2Exercises
                ),
                Lesson(
                    id = "u48_l3",
                    title = "Matahari, Bulan & Gunung",
                    subtitle = "Kosakata 太阳, 月亮, 山",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 太阳, 月亮, 山.",
                    newWords = listOf(
                        Word("w48_7", "太阳", "tàiyáng", "matahari", "Kosakata HSK 3", "今晚的月亮又圆又亮。", "Jīnwǎn de yuèliang yòuyuán yòuliàng", "Bulan malam ini bulat dan sangat terang.", hskLevel = 3),
                        Word("w48_8", "月亮", "yuèliang", "bulan", "Kosakata HSK 3", "今晚的月亮又圆又亮。", "Jīnwǎn de yuèliang yòuyuán yòuliàng", "Bulan malam ini bulat dan sangat terang.", hskLevel = 3),
                        Word("w48_9", "山", "shān", "gunung / bukit", "Kosakata HSK 3", "今晚的月亮又圆又亮。", "Jīnwǎn de yuèliang yòuyuán yòuliàng", "Bulan malam ini bulat dan sangat terang.", hskLevel = 3)
                    ),
                    exercises = bab48Stage3Part1Exercises,
                    exercisesPart1 = bab48Stage3Part1Exercises,
                    exercisesPart2 = bab48Stage3Part2Exercises
                ),
                Lesson(
                    id = "u48_l4",
                    title = "Sungai, Laut & Tanah",
                    subtitle = "Kosakata 河, 海, 地",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 河, 海, 地.",
                    newWords = listOf(
                        Word("w48_10", "河", "hé", "sungai", "Kosakata HSK 3", "清澈的小河流过村庄。", "Qīngchè dexiǎo hé liúguò cūnzhuāng", "Sungai kecil yang jernih mengalir melewati desa.", hskLevel = 3),
                        Word("w48_11", "海", "hǎi", "laut / samudra", "Kosakata HSK 3", "清澈的小河流过村庄。", "Qīngchè dexiǎo hé liúguò cūnzhuāng", "Sungai kecil yang jernih mengalir melewati desa.", hskLevel = 3),
                        Word("w48_12", "地", "dì", "tanah / daratan", "Kosakata HSK 3", "清澈的小河流过村庄。", "Qīngchè dexiǎo hé liúguò cūnzhuāng", "Sungai kecil yang jernih mengalir melewati desa.", hskLevel = 3)
                    ),
                    exercises = bab48Stage4Part1Exercises,
                    exercisesPart1 = bab48Stage4Part1Exercises,
                    exercisesPart2 = bab48Stage4Part2Exercises
                ),
                Lesson(
                    id = "u48_l5",
                    title = "Peta, Di Mana-mana & Akhiran Benda",
                    subtitle = "Kosakata 地图, 到处, 子",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 地图, 到处, 子.",
                    newWords = listOf(
                        Word("w48_13", "地图", "dìtú", "peta", "Kosakata HSK 3", "出发前先看看景区地图。", "Chūfā qiánxiān kànkan jǐngqū dìtú", "Sebelum berangkat lihat dulu peta kawasan wisata.", hskLevel = 3),
                        Word("w48_14", "到处", "dàochù", "di mana-mana", "Kosakata HSK 3", "出发前先看看景区地图。", "Chūfā qiánxiān kànkan jǐngqū dìtú", "Sebelum berangkat lihat dulu peta kawasan wisata.", hskLevel = 3),
                        Word("w48_15", "子", "zi", "akhiran benda", "Kosakata HSK 3", "出发前先看看景区地图。", "Chūfā qiánxiān kànkan jǐngqū dìtú", "Sebelum berangkat lihat dulu peta kawasan wisata.", hskLevel = 3)
                    ),
                    exercises = bab48Stage5Part1Exercises,
                    exercisesPart1 = bab48Stage5Part1Exercises,
                    exercisesPart2 = bab48Stage5Part2Exercises
                ),
                Lesson(
                    id = "u48_l6",
                    title = "Membawa, Di Hadapan & Berasal Dari",
                    subtitle = "Kosakata 带, 面前, 来自",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 带, 面前, 来自.",
                    newWords = listOf(
                        Word("w48_16", "带", "dài", "membawa / menuntun", "Kosakata HSK 3", "出门郊游记得带水壶。", "Chūmén jiāoyóu jìde dài shuǐhú", "Saat piknik ke luar kota ingat bawa botol air.", hskLevel = 3),
                        Word("w48_17", "面前", "miànqián", "di hadapan / depan", "Kosakata HSK 3", "出门郊游记得带水壶。", "Chūmén jiāoyóu jìde dài shuǐhú", "Saat piknik ke luar kota ingat bawa botol air.", hskLevel = 3),
                        Word("w48_18", "来自", "láizì", "berasal dari", "Kosakata HSK 3", "出门郊游记得带水壶。", "Chūmén jiāoyóu jìde dài shuǐhú", "Saat piknik ke luar kota ingat bawa botol air.", hskLevel = 3)
                    ),
                    exercises = bab48Stage6Part1Exercises,
                    exercisesPart1 = bab48Stage6Part1Exercises,
                    exercisesPart2 = bab48Stage6Part2Exercises
                ),
                Lesson(
                    id = "u48_l7",
                    title = "Lazim Digunakan & Di Bawah",
                    subtitle = "Kosakata 常用, 以下",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 常用, 以下.",
                    newWords = listOf(
                        Word("w48_19", "常用", "chángyòng", "lazim digunakan", "Kosakata HSK 3", "这些都是日常常用词。", "Zhèxiē dōushì rìcháng chángyòng cí", "Semua ini adalah kosakata yang lazim digunakan sehari-hari.", hskLevel = 3),
                        Word("w48_20", "以下", "yǐxià", "di bawah / kurang dari", "Kosakata HSK 3", "这些都是日常常用词。", "Zhèxiē dōushì rìcháng chángyòng cí", "Semua ini adalah kosakata yang lazim digunakan sehari-hari.", hskLevel = 3)
                    ),
                    exercises = bab48Stage7Part1Exercises,
                    exercisesPart1 = bab48Stage7Part1Exercises,
                    exercisesPart2 = bab48Stage7Part2Exercises
                )
            )
        )
        UnitCourse(
            id = "unit_49",
            unitNumber = 49,
            title = "Fenomena Cuaca & Empat Musim",
            subtitle = "Angin, bertiup, sejuk, musim semi, panas, gugur, dingin, empat musim, dan variasi iklim",
            bannerTitle = "Cuaca & Empat Musim",
            emoji = "🌤️",
            level = "Level 49 (HSK 3)",
            story = stories.getOrElse(48) { stories.first() },
            nodes = listOf(
                PathNode("u49_n1", "Angin & Musim Semi", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u49_l1"),
                PathNode("u49_n2", "Panas, Gugur & Dingin", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u49_l2"),
                PathNode("u49_n3", "Siklus Musim & Selisih", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u49_l3"),
                PathNode("u49_n4", "Perubahan & Derajat", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u49_l4"),
                PathNode("u49_n5", "Penegasan & Prediksi", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u49_l5"),
                PathNode("u49_n6", "Kuis Cerita Bab 49", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u49_l1"),
                PathNode("u49_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u49_l1"),
                PathNode("u49_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u49_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u49_l1",
                    title = "Tiupan Angin, Sejuk Udara & Musim Semi",
                    subtitle = "Kosakata 风, 刮, 凉快, dan 春天",
                    grammarNote = "Hembusan angin & kesejukan semi: 风 (fēng - angin), 刮 (guā - bertiup kencang), 凉快 (liángkuai - sejuk menyegarkan), 春天 (chūntiān - musim semi mekar).",
                    newWords = listOf(
                        Word("w49_1", "风", "fēng", "Angin", "Cuaca", "微风吹拂海面。", "Wēifēng chuīfú hǎimiàn.", "Angin sepoi meniup permukaan laut."),
                        Word("w49_2", "刮", "guā", "Bertiup kencang", "Cuaca", "外面刮起大风。", "Wàimiàn guāqǐ dàfēng.", "Di luar bertiup angin kencang."),
                        Word("w49_3", "凉快", "liángkuai", "Sejuk / adem", "Sifat", "雨后天气凉快。", "Yǔ hòu tiānqì liángkuai.", "Sehabis hujan cuaca sejuk."),
                        Word("w49_4", "春天", "chūntiān", "Musim semi", "Musim", "春天万物复苏。", "Chūntiān wànwù fùsū.", "Musim semi semesta bangkit.")
                    ),
                    exercises = bab49Stage1Part1Exercises,
                    exercisesPart1 = bab49Stage1Part1Exercises,
                    exercisesPart2 = bab49Stage1Part2Exercises
                ),
                Lesson(
                    id = "u49_l2",
                    title = "Musim Panas, Musim Gugur & Musim Dingin",
                    subtitle = "Kosakata 夏天, 秋天, 冬天, dan 四季",
                    grammarNote = "Siklus empat musim tahunan: 夏天 (xiàtiān - musim panas), 秋天 (qiūtiān - musim gugur), 冬天 (dōngtiān - musim dingin), 四季 (sìjì - empat musim setahun).",
                    newWords = listOf(
                        Word("w49_5", "夏天", "xiàtiān", "Musim panas", "Musim", "夏天去海边游泳。", "Xiàtiān qù hǎibiān yóuyǒng.", "Musim panas berenang di laut."),
                        Word("w49_6", "秋天", "qiūtiān", "Musim gugur", "Musim", "秋天果实丰收。", "Qiūtiān guǒshí fēngshōu.", "Musim gugur panen buah."),
                        Word("w49_7", "冬天", "dōngtiān", "Musim dingin", "Musim", "北方冬天常下雪。", "Běifāng dōngtiān cháng xiàxuě.", "Musim dingin utara sering salju."),
                        Word("w49_8", "四季", "sìjì", "Empat musim", "Waktu", "一年四季景色迷人。", "Yìnián sìjì jǐngsè mírén.", "Empat musim panoramanya memikat.")
                    ),
                    exercises = bab49Stage2Part1Exercises,
                    exercisesPart1 = bab49Stage2Part1Exercises,
                    exercisesPart2 = bab49Stage2Part2Exercises
                ),
                Lesson(
                    id = "u49_l3",
                    title = "Siklus Musiman, Komparasi Relatif & Selisih",
                    subtitle = "Kosakata 季节, 季, 比较, dan 差",
                    grammarNote = "Kategori musim & komparasi: 季节 (jìjié - musim cuaca), 季 (jì - periode musim/triwulan), 比较 (bǐjiào - diperbandingkan/lumayan agak), 差 (chà - selisih/kurang memuaskan).",
                    newWords = listOf(
                        Word("w49_9", "季节", "jìjié", "Musim", "Waktu", "最喜欢的季节。", "Zuì xǐhuan de jìjié.", "Musim yang paling disukai."),
                        Word("w49_10", "季", "jì", "Periode musim", "Waktu", "雨季检查排水。", "Yǔjì jiǎnchá páishuǐ.", "Musim hujan periksa saluran air."),
                        Word("w49_11", "比较", "bǐjiào", "Dibandingkan / lumayan", "Keterangan", "今天天气比较暖和。", "Jīntiān tiānqì bǐjiào nuǎnhuo.", "Hari ini cuaca lumayan hangat."),
                        Word("w49_12", "差", "chà", "Kurang / buruk", "Sifat", "空气质量比较差。", "Kōngqì zhìliàng bǐjiào chà.", "Kualitas udara agak buruk.")
                    ),
                    exercises = bab49Stage3Part1Exercises,
                    exercisesPart1 = bab49Stage3Part1Exercises,
                    exercisesPart2 = bab49Stage3Part2Exercises
                ),
                Lesson(
                    id = "u49_l4",
                    title = "Kemiripan Derajat, Perubahan Suhu & Titik Ekstrem",
                    subtitle = "Kosakata 差不多, 变化, 变, dan 极",
                    grammarNote = "Derajat kemiripan & fluktuasi iklim: 差不多 (chàbuduō - kira-kira sama/mirip), 变化 (biànhuà - perubahan variasi iklim), 变 (biàn - berubah menjadi), 极 (jí - amat sangat dingin/panas: 暖和极了).",
                    newWords = listOf(
                        Word("w49_13", "差不多", "chàbuduō", "Hampir sama / mirip", "Keterangan", "最高气温差不多三十度。", "Zuìgāo qìwēn chàbuduō sānshí dù.", "Suhu tertinggi hampir sama 30 derajat."),
                        Word("w49_14", "变化", "biànhuà", "Perubahan", "Keadaan", "山区天气变化迅速。", "Shānqū tiānqì biànhuà xùnsù.", "Cuaca pegunungan berubah cepat."),
                        Word("w49_15", "变", "biàn", "Berubah menjadi", "Aksi", "天色突然变暗。", "Tiānsè tūrán biàn àn.", "Warna langit mendadak berubah gelap."),
                        Word("w49_16", "极", "jí", "Amat sangat", "Keterangan", "喝热汤感觉暖和极了。", "Hē rètāng gǎnjué nuǎnhuo jíle.", "Minum sup panas terasa hangat sekali.")
                    ),
                    exercises = bab49Stage4Part1Exercises,
                    exercisesPart1 = bab49Stage4Part1Exercises,
                    exercisesPart2 = bab49Stage4Part2Exercises
                ),
                Lesson(
                    id = "u49_l5",
                    title = "Penegasan Derajat, Persepsi Visual & Evaluasi Bab 49",
                    subtitle = "Kosakata 挺, 更, 好像, dan 看来",
                    grammarNote = "Evaluasi menyeluruh dinamika cuaca: 挺 (tǐng - cukup/lumayan), 更 (gèng - lebih lagi/makin), 好像 (hǎoxiàng - seolah-olah/tampaknya), 看来 (kànlái - rupanya/terlihat dari tanda alam).",
                    newWords = listOf(
                        Word("w49_17", "挺", "tǐng", "Cukup / lumayan", "Keterangan", "今天天气挺好。", "Jīntiān tiānqì tǐng hǎo.", "Hari ini cuaca cukup bagus."),
                        Word("w49_18", "更", "gèng", "Makin / lebih", "Keterangan", "山顶气温更加寒冷。", "Shāndǐng qìwēn gèngjiā hánlěng.", "Suhu puncak makin dingin."),
                        Word("w49_19", "好像", "hǎoxiàng", "Tampaknya / seolah", "Pikiran", "好像要下大雨。", "Hǎoxiàng yào xià dàyǔ.", "Tampaknya akan turun hujan lebat."),
                        Word("w49_20", "看来", "kànlái", "Rupanya terlihat", "Keterangan", "看来明天可以登山。", "Kànlái míngtiān kěyǐ dēngshān.", "Rupanya besok bisa mendaki.")
                    ),
                    exercises = bab49Stage5Part1Exercises,
                    exercisesPart1 = bab49Stage5Part1Exercises,
                    exercisesPart2 = bab49Stage5Part2Exercises
                )
            )
        ),

        // BAB 50: Waktu, Urutan Kronologis, Kalender & Sejarah (时序流转、岁月刻度与历史印记)
        UnitCourse(
            id = "unit_50",
            unitNumber = 50,
            title = "Waktu Kronologis & Sejarah",
            subtitle = "Sebelum, sesudah, kemudian, masa lalu, baru-baru ini, sejarah, tahun baru, akhir pekan, kuartal jam, dan akhirnya",
            bannerTitle = "Waktu & Sejarah",
            emoji = "⏳",
            level = "Level 50 (HSK 3)",
            story = stories.getOrElse(49) { stories.first() },
            nodes = listOf(
                PathNode("u50_n1", "Sebelum & Sesudah", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u50_l1"),
                PathNode("u50_n2", "Sejarah & Tahun Baru", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u50_l2"),
                PathNode("u50_n3", "Kuartal Jam & Kemarin", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u50_l3"),
                PathNode("u50_n4", "Lusa & Baru Saja", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u50_l4"),
                PathNode("u50_n5", "Segera & Akhirnya", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u50_l5"),
                PathNode("u50_n6", "Kuis Cerita Bab 50", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u50_l1"),
                PathNode("u50_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u50_l1"),
                PathNode("u50_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u50_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u50_l1",
                    title = "Rentang Masa Lampau, Masa Depan & Alur Kilas",
                    subtitle = "Kosakata 以前, 以后, 后来, dan 过去",
                    grammarNote = "Alur kronologis masa lalu & depan: 以前 (yǐqián - sebelum/dahulu), 以后 (yǐhòu - setelah/kelak), 后来 (hòulái - kemudian/belakangan), 过去 (guòqù - masa lalu/masa lampau).",
                    newWords = listOf(
                        Word("w50_1", "以前", "yǐqián", "Dahulu / sebelum", "Waktu", "留学以前没学过。", "Liúxué yǐqián méi xuéguo.", "Sebelum kuliah belum pernah belajar."),
                        Word("w50_2", "以后", "yǐhòu", "Setelah / kelak", "Waktu", "毕业以后留城市。", "Bìyè yǐhòu liú chéngshì.", "Setelah tamat menetap di kota."),
                        Word("w50_3", "后来", "hòulái", "Kemudian / belakangan", "Waktu", "后来慢慢习惯了。", "Hòulái mànmàn xíguàn le.", "Kemudian perlahan menjadi terbiasa."),
                        Word("w50_4", "过去", "guòqù", "Masa lalu / lampau", "Waktu", "过去的宝贵经历。", "Guòqù de bǎoguì jīnglì.", "Pengalaman berharga masa lalu.")
                    ),
                    exercises = bab50Stage1Part1Exercises,
                    exercisesPart1 = bab50Stage1Part1Exercises,
                    exercisesPart2 = bab50Stage1Part2Exercises
                ),
                Lesson(
                    id = "u50_l2",
                    title = "Kekinian, Catatan Sejarah & Liburan Kalender",
                    subtitle = "Kosakata 最近, 历史, 新年, dan 周末",
                    grammarNote = "Waktu sekarang, catatan peradaban & perayaan: 最近 (zuìjìn - baru-baru ini), 历史 (lìshǐ - sejarah peradaban), 新年 (xīnnián - tahun baru), 周末 (zhōumò - akhir pekan Sabtu-Minggu).",
                    newWords = listOf(
                        Word("w50_5", "最近", "zuìjìn", "Akhir-akhir ini", "Waktu", "最近忙于考试。", "Zuìjìn máng yú kǎoshì.", "Akhir-akhir ini sibuk ujian."),
                        Word("w50_6", "历史", "lìshǐ", "Sejarah", "Bidang", "见证悠久历史。", "Jiànzhèng yōujiǔ lìshǐ.", "Menyaksikan sejarah panjang."),
                        Word("w50_7", "新年", "xīnnián", "Tahun baru", "Acara", "祝大家新年快乐。", "Zhù dàjiā xīnnián kuàilè.", "Mengucapkan selamat tahun baru."),
                        Word("w50_8", "周末", "zhōumò", "Akhir pekan", "Waktu", "周末去郊外散心。", "Zhōumò qù jiāowài sànxīn.", "Akhir pekan berlibur ke luar kota.")
                    ),
                    exercises = bab50Stage2Part1Exercises,
                    exercisesPart1 = bab50Stage2Part1Exercises,
                    exercisesPart2 = bab50Stage2Part2Exercises
                ),
                Lesson(
                    id = "u50_l3",
                    title = "Kuartal Jam, Durasi Panjang & Urutan Dua Hari",
                    subtitle = "Kosakata 刻, 半天, 前天, dan 前年",
                    grammarNote = "Ketepatan menit & selisih multi-waktu: 刻 (kè - seperempat jam 15 menit), 半天 (bàntiān - setengah hari/lama sekali), 前天 (qiántiān - kemarin lusa), 前年 (qiánnián - dua tahun lalu).",
                    newWords = listOf(
                        Word("w50_9", "刻", "kè", "Seperempat jam", "Satuan", "现在七点一刻整。", "Xiànzài qī diǎn yí kè zhěng.", "Sekarang jam 7 lewat seperempat."),
                        Word("w50_10", "半天", "bàntiān", "Setengah hari / lama", "Satuan", "车站等了大半天。", "Chēzhàn děng le dàbàntiān.", "Di stasiun menunggu setengah hari."),
                        Word("w50_11", "前天", "qiántiān", "Kemarin lusa", "Waktu", "前天去书店买书。", "Qiántiān qù shūdiàn mǎi shū.", "Kemarin lusa beli buku."),
                        Word("w50_12", "前年", "qiánnián", "Dua tahun lalu", "Waktu", "前年秋天去登山。", "Qiánnián qiūtiān qù dēngshān.", "Dua tahun lalu pergi mendaki.")
                    ),
                    exercises = bab50Stage3Part1Exercises,
                    exercisesPart1 = bab50Stage3Part1Exercises,
                    exercisesPart2 = bab50Stage3Part2Exercises
                ),
                Lesson(
                    id = "u50_l4",
                    title = "Penanggalan Lusa, Masa Mendatang & Baru Saja",
                    subtitle = "Kosakata 后天, 后年, 刚才, dan 刚",
                    grammarNote = "Proyeksi masa depan & kebaruan seketika: 后天 (hòutiān - lusa), 后年 (hòunián - dua tahun mendatang), 刚才 (gāngcái - baru saja/tadi), 刚 (gāng - baru saja seketika: 刚到家).",
                    newWords = listOf(
                        Word("w50_13", "后天", "hòutiān", "Lusa mendatang", "Waktu", "后天举行培训。", "Hòutiān jǔxíng péixùn.", "Lusa mengadakan pelatihan."),
                        Word("w50_14", "后年", "hòunián", "Dua tahun lagi", "Waktu", "后年夏天毕业。", "Hòunián xiàtiān bìyè.", "Dua tahun lagi lulus."),
                        Word("w50_15", "刚才", "gāngcái", "Baru saja / tadi", "Waktu", "刚才桌上的信件。", "Gāngcái zhuōshang de xìnjiàn.", "Surat di atas meja tadi."),
                        Word("w50_16", "刚", "gāng", "Baru saja", "Keterangan", "列车刚进站停稳。", "Lièchē gāng jìnzhàn tíngwěn.", "Kereta baru saja masuk stasiun.")
                    ),
                    exercises = bab50Stage4Part1Exercises,
                    exercisesPart1 = bab50Stage4Part1Exercises,
                    exercisesPart2 = bab50Stage4Part2Exercises
                ),
                Lesson(
                    id = "u50_l5",
                    title = "Ketepatan Menit, Urgensi Segera & Evaluasi Bab 50",
                    subtitle = "Kosakata 刚刚, 马上, 终于, dan 久",
                    grammarNote = "Evaluasi menyeluruh rentang kronologi waktu: 刚刚 (gānggāng - baru saja terjadi), 马上 (mǎshàng - segera seketika), 终于 (zhōngyú - akhirnya tercapai), 久 (jiǔ - berdurasi lama bertahun-tahun).",
                    newWords = listOf(
                        Word("w50_17", "刚刚", "gānggāng", "Baru saja", "Keterangan", "刚刚播送完新闻。", "Gānggāng bōsòng wán xīnwén.", "Baru saja menyiarkan berita."),
                        Word("w50_18", "马上", "mǎshàng", "Segera / sekejap", "Keterangan", "大巴马上就出发。", "Dàbā mǎshàng jiù chūfā.", "Bus segera akan berangkat."),
                        Word("w50_19", "终于", "zhōngyú", "Akhirnya", "Keterangan", "终于攻克了难关。", "Zhōngyú gōngkè le nánguān.", "Akhirnya menaklukkan kesulitan."),
                        Word("w50_20", "久", "jiǔ", "Lama durasi", "Sifat", "珍藏了相当久。", "Zhēncáng le xiāngdāng jiǔ.", "Disimpan dalam waktu lama.")
                    ),
                    exercises = bab50Stage5Part1Exercises,
                    exercisesPart1 = bab50Stage5Part1Exercises,
                    exercisesPart2 = bab50Stage5Part2Exercises
                )
            )
        ),

        // BAB 51: Emosi Batin, Suasana Hati & Reaksi Afektif (喜怒哀乐、心境情绪与情感共鸣)
        UnitCourse(
            id = "unit_51",
            unitNumber = 51,
            title = "Emosi Batin & Suasana Hati",
            subtitle = "Gembira, sedih, marah, cemas, takut, menangis, puas, percaya, aneh, dan ingatan",
            bannerTitle = "Emosi & Suasana Hati",
            emoji = "😊",
            level = "Level 51 (HSK 3)",
            story = stories.getOrElse(50) { stories.first() },
            nodes = listOf(
                PathNode("u51_n1", "Gembira, Sedih & Marah", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u51_l1"),
                PathNode("u51_n2", "Takut, Mendesak & Tangis", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u51_l2"),
                PathNode("u51_n3", "Puas, Yakin & Aneh", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u51_l3"),
                PathNode("u51_n4", "Kenal, Ingat & Tiba-tiba", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u51_l4"),
                PathNode("u51_n5", "Rela, Sulit & Melimpah", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u51_l5"),
                PathNode("u51_n6", "Kuis Cerita Bab 51", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u51_l1"),
                PathNode("u51_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u51_l1"),
                PathNode("u51_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u51_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u51_l1",
                    title = "Spektrum Sukacita, Kesedihan & Kemarahan",
                    subtitle = "Kosakata 开心, 难过, 生气, dan 着急",
                    grammarNote = "Ekspresi afektif primer manusia: 开心 (kāixīn - bahagia riang gembira), 难过 (nánguò - sedih berduka lara), 生气 (shēngqì - marah gusar), 着急 (zháojí - cemas tergesa-gesa).",
                    newWords = listOf(
                        Word("w51_1", "开心", "kāixīn", "Gembira / bahagia", "Emosi", "全家感到无比开心。", "Quánjiā gǎndào wúbǐ kāixīn.", "Sekeluarga merasa amat bahagia."),
                        Word("w51_2", "难过", "nánguò", "Sedih / duka", "Emosi", "心里感到非常难过。", "Xīnlǐ gǎndào fēicháng nánguò.", "Dalam hati merasa sangat sedih."),
                        Word("w51_3", "生气", "shēngqì", "Marah / gusar", "Emosi", "不要轻易发火生气。", "Búyào qīngyì fāhuǒ shēngqì.", "Jangan mudah meledak marah."),
                        Word("w51_4", "着急", "zháojí", "Cemas tergesa", "Emosi", "车快开了十分着急。", "Chē kuài kāi le shífēn zháojí.", "Kereta mau jalan amat cemas.")
                    ),
                    exercises = bab51Stage1Part1Exercises,
                    exercisesPart1 = bab51Stage1Part1Exercises,
                    exercisesPart2 = bab51Stage1Part2Exercises
                ),
                Lesson(
                    id = "u51_l2",
                    title = "Rasa Gentar, Ketakutan, Urgensi & Tangisan",
                    subtitle = "Kosakata 害怕, 怕, 急, dan 哭",
                    grammarNote = "Rasa gentar, desakan waktu & air mata: 害怕 (hàipà - takut gentar waswas), 怕 (pà - takut pada/khawatir), 急 (jí - mendesak/tergesa-gesa), 哭 (kū - menangis tersedu).",
                    newWords = listOf(
                        Word("w51_5", "害怕", "hàipà", "Takut waswas", "Emosi", "登台演讲难免害怕。", "Dēngtái yǎnjiǎng nánmiǎn hàipà.", "Pidato di panggung tak pelak takut."),
                        Word("w51_6", "怕", "pà", "Takut pada", "Emosi", "从小非常怕黑夜。", "Cóngxiǎo fēicháng pà hēiyè.", "Sejak kecil sangat takut gelap."),
                        Word("w51_7", "急", "jí", "Mendesak", "Kondisi", "这件事情非常急。", "Zhè jiàn shìqing fēicháng jí.", "Urusan ini sangat mendesak."),
                        Word("w51_8", "哭", "kū", "Menangis", "Aksi", "委屈地放声大哭。", "Wěiqu de fàngshēng dàkū.", "Menangis tersedu dengan pilu.")
                    ),
                    exercises = bab51Stage2Part1Exercises,
                    exercisesPart1 = bab51Stage2Part1Exercises,
                    exercisesPart2 = bab51Stage2Part2Exercises
                ),
                Lesson(
                    id = "u51_l3",
                    title = "Kepuasan Hati, Kepercayaan & Keheranan",
                    subtitle = "Kosakata 满意, 相信, 奇怪, dan 认为",
                    grammarNote = "Kognisi mental & penilaian diri: 满意 (mǎnyì - puas menyenangkan hati), 相信 (xiāngxìn - percaya meyakini), 奇怪 (qíguài - aneh janggal), 认为 (rènwéi - berpendapat menganggap).",
                    newWords = listOf(
                        Word("w51_9", "满意", "mǎnyì", "Puas hati", "Emosi", "对优质服务很满意。", "Duì yōuzhì fúwù hěn mǎnyì.", "Puas pada layanan berkualitas."),
                        Word("w51_10", "相信", "xiāngxìn", "Percaya / meyakini", "Pikiran", "相信你一定能成功。", "Xiāngxìn nǐ yídìng néng chénggōng.", "Percaya kamu pasti berhasil."),
                        Word("w51_11", "奇怪", "qíguài", "Aneh / janggal", "Sifat", "响起奇怪的敲门声。", "Xiǎngqǐ qíguài de qiāoménshēng.", "Terdengar ketukan pintu aneh."),
                        Word("w51_12", "认为", "rènwéi", "Berpendapat", "Pikiran", "认为健康最宝贵。", "Rènwéi jiànkāng zuì bǎoguì.", "Berpendapat kesehatan paling berharga.")
                    ),
                    exercises = bab51Stage3Part1Exercises,
                    exercisesPart1 = bab51Stage3Part1Exercises,
                    exercisesPart2 = bab51Stage3Part2Exercises
                ),
                Lesson(
                    id = "u51_l4",
                    title = "Daya Ingat, Kelupaan & Perubahan Tiba-tiba",
                    subtitle = "Kosakata 认得, 记, 忘记, dan 突然",
                    grammarNote = "Memori otak & kejadian tak terduga: 认得 (rènde - mengenali wajah/tulisan), 记 (jì - mengingat mencatat), 忘记 (wàngjì - lupa melupakan), 突然 (tūrán - tiba-tiba mendadak).",
                    newWords = listOf(
                        Word("w51_13", "认得", "rènde", "Mengenali rupa", "Pikiran", "一眼就认得老友。", "Yìyǎn jiù rènde lǎoyǒu.", "Langsung mengenali kawan lama."),
                        Word("w51_14", "记", "jì", "Mengingat / mencatat", "Aksi", "牢牢记在脑海中。", "Láoláo jì zài nǎohǎi zhōng.", "Mengingat kuat di dalam benak."),
                        Word("w51_15", "忘记", "wàngjì", "Lupa / melupakan", "Pikiran", "千万别忘记带钥匙。", "Qiānwàn bié wàngjì dài yàoshi.", "Sama sekali jangan lupa bawa kunci."),
                        Word("w51_16", "突然", "tūrán", "Tiba-tiba", "Keadaan", "天空突然下起大雨。", "Tiānkōng tūrán xiàqǐ dàyǔ.", "Langit tiba-tiba turun hujan lebat.")
                    ),
                    exercises = bab51Stage4Part1Exercises,
                    exercisesPart1 = bab51Stage4Part1Exercises,
                    exercisesPart2 = bab51Stage4Part2Exercises
                ),
                Lesson(
                    id = "u51_l5",
                    title = "Kerelaan Sikap, Kesulitan & Evaluasi Bab 51",
                    subtitle = "Kosakata 愿意, 难, 好多, dan 以外",
                    grammarNote = "Sikap kerelaan & batasan luar: 愿意 (yuànyì - bersedia rela mau), 难 (nán - sulit sukar pelik), 好多 (hǎoduō - sangat banyak berlimpah), 以外 (yǐwài - selain/di luar batasan).",
                    newWords = listOf(
                        Word("w51_17", "愿意", "yuànyì", "Bersedia / rela", "Sikap", "大家愿意伸出援手。", "Dàjiā yuànyì shēnchū yuánshǒu.", "Semua bersedia mengulur bantuan."),
                        Word("w51_18", "难", "nán", "Sulit / sukar", "Sifat", "克服所有难关题目。", "Kèfú suǒyǒu nánguān tímù.", "Menaklukkan semua soal rintangan."),
                        Word("w51_19", "好多", "hǎoduō", "Sangat banyak", "Kuantitas", "书店里好多读者。", "Shūdiàn lǐ hǎoduō dúzhě.", "Di toko buku banyak pembaca."),
                        Word("w51_20", "以外", "yǐwài", "Selain / di luar", "Arah", "除周日以外每天开。", "Chú zhōurì yǐwài měitiān kāi.", "Selain hari Minggu buka tiap hari.")
                    ),
                    exercises = bab51Stage5Part1Exercises,
                    exercisesPart1 = bab51Stage5Part1Exercises,
                    exercisesPart2 = bab51Stage5Part2Exercises
                )
            )
        ),

        // BAB 52: Konstruksi Kalimat 把 (bǎ) dan 被 (bèi), Aksi Dinamis & Perubahan (把字句式、被动形态与动作变换)
        UnitCourse(
            id = "unit_52",
            unitNumber = 52,
            title = "Pola Kalimat 把 & 被",
            subtitle = "Struktur 把, pasif 被, berubah jadi, memisahkan, selesai, menjumpai, bekerja, dan cara metode",
            bannerTitle = "Pola Kalimat 把 & 被",
            emoji = "🔄",
            level = "Level 52 (HSK 3)",
            story = stories.getOrElse(51) { stories.first() },
            nodes = listOf(
                PathNode("u52_n1", "Pola 把 & Bentuk 被", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u52_l1"),
                PathNode("u52_n2", "Selesai & Berjumpa", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u52_l2"),
                PathNode("u52_n3", "Bekerja, Pakai & Bantu", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u52_l3"),
                PathNode("u52_n4", "Kemajuan & Metode", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u52_l4"),
                PathNode("u52_n5", "Pilihan & Kepastian", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u52_l5"),
                PathNode("u52_n6", "Kuis Cerita Bab 52", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u52_l1"),
                PathNode("u52_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u52_l1"),
                PathNode("u52_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u52_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u52_l1",
                    title = "Konstruksi Predikat 把 & Bentuk Pasif 被",
                    subtitle = "Kosakata 把, 被, 变成, dan 分开",
                    grammarNote = "Konstruksi kalimat penanganan objek & pasif: 把 (bǎ - memindahkan/menangani objek), 被 (bèi - penanda pasif oleh...), 变成 (biànchéng - berubah menjadi), 分开 (fēnkāi - memisahkan).",
                    newWords = listOf(
                        Word("w52_1", "把", "bǎ", "Partikel disposisi bǎ", "Tata Bahasa", "把桌子擦拭干净。", "Bǎ zhuōzi cāshì gānjìng.", "Membersihkan meja sampai bersih."),
                        Word("w52_2", "被", "bèi", "Oleh (penanda pasif)", "Tata Bahasa", "自行车被树枝砸伤。", "Zìxíngchē bèi shùzhī záshāng.", "Sepeda tertimpa dahan pohon."),
                        Word("w52_3", "变成", "biànchéng", "Berubah menjadi", "Aksi", "沙漠变成了绿洲。", "Shāmò biànchéng le lǜzhōu.", "Gurun berubah jadi oase."),
                        Word("w52_4", "分开", "fēnkāi", "Memisahkan", "Aksi", "把各类垃圾分开。", "Bǎ gèlèi lājī fēnkāi.", "Memisahkan aneka jenis sampah.")
                    ),
                    exercises = bab52Stage1Part1Exercises,
                    exercisesPart1 = bab52Stage1Part1Exercises,
                    exercisesPart2 = bab52Stage1Part2Exercises
                ),
                Lesson(
                    id = "u52_l2",
                    title = "Penuntasan Aksi, Perjumpaan & Permulaan",
                    subtitle = "Kosakata 结束, 遇到, 遇见, dan 起",
                    grammarNote = "Penyelesaian aksi & perjumpaan tak sengaja: 结束 (jiéshù - berakhir selesai), 遇到 (yùdào - menjumpai kendala masalah), 遇见 (yùjiàn - bertemu secara kebetulan), 起 (qǐ - bangkit/bangun).",
                    newWords = listOf(
                        Word("w52_5", "结束", "jiéshù", "Selesai / berakhir", "Aksi", "期末考试圆满结束。", "Qīmò kǎoshì yuánmǎn jiéshù.", "Ujian akhir selesai tuntas."),
                        Word("w52_6", "遇到", "yùdào", "Menjumpai kendala", "Aksi", "人生路上遇到挫折。", "Rénshēng lùshang yùdào cuòzhé.", "Menjumpai rintangan dalam hidup."),
                        Word("w52_7", "遇见", "yùjiàn", "Bertemu kebetulan", "Aksi", "意外遇见了老邻居。", "Yìwài yùjiàn le lǎolínjū.", "Kebetulan bertemu tetangga lama."),
                        Word("w52_8", "起", "qǐ", "Bangkit / bangun", "Aksi", "每天早起出门晨跑。", "Měitiān zǎoqǐ chūmén chénpǎo.", "Setiap hari bangun pagi lari.")
                    ),
                    exercises = bab52Stage2Part1Exercises,
                    exercisesPart1 = bab52Stage2Part1Exercises,
                    exercisesPart2 = bab52Stage2Part2Exercises
                ),
                Lesson(
                    id = "u52_l3",
                    title = "Tindakan Nyata, Pemanfaatan & Bantuan",
                    subtitle = "Kosakata 干, 用, 有用, dan 帮助",
                    grammarNote = "Kerja giat & pemanfaatan sarana: 干 (gàn - mengerjakan/bekerja giat), 用 (yòng - menggunakan alat/sarana), 有用 (yǒuyòng - bermanfaat/berguna), 帮助 (bāngzhù - menolong membantu).",
                    newWords = listOf(
                        Word("w52_9", "干", "gàn", "Bekerja / mengerjakan", "Aksi", "齐心协力加油干。", "Qíxīnxiélì jiāyóu gàn.", "Bahu membahu bekerja giat."),
                        Word("w52_10", "用", "yòng", "Menggunakan / memakai", "Aksi", "习惯用手机管理日程。", "Xíguàn yòng shǒujī guǎnlǐ rìchéng.", "Terbiasa pakai ponsel kelola jadwal."),
                        Word("w52_11", "有用", "yǒuyòng", "Berguna / berfaedah", "Sifat", "学习方法很有用。", "Xuéxí fāngfǎ hěn yǒuyòng.", "Metode belajar amat bermanfaat."),
                        Word("w52_12", "帮助", "bāngzhù", "Membantu / menolong", "Aksi", "主动提供热情帮助。", "Zhǔdòng tígōng rèqíng bāngzhù.", "Inisiatif memberi bantuan tulus.")
                    ),
                    exercises = bab52Stage3Part1Exercises,
                    exercisesPart1 = bab52Stage3Part1Exercises,
                    exercisesPart2 = bab52Stage3Part2Exercises
                ),
                Lesson(
                    id = "u52_l4",
                    title = "Pertumbuhan, Solusi Metodis & Kemudahan",
                    subtitle = "Kosakata 发展, 方法, 简单, dan 容易",
                    grammarNote = "Kemajuan & tingkat kepraktisan: 发展 (fāzhǎn - berkembang pesat), 方法 (fāngfǎ - cara kerja/metode sistematis), 简单 (jiǎndān - ringkas sederhana), 容易 (róngyì - gampang/mudah dilaksanakan).",
                    newWords = listOf(
                        Word("w52_13", "发展", "fāzhǎn", "Kemajuan / berkembang", "Keadaan", "产业迎来快速发展。", "Chǎnyè yínglái kuàisù fāzhǎn.", "Sektor industri raih kemajuan cepat."),
                        Word("w52_14", "方法", "fāngfǎ", "Metode / cara kerja", "Konsep", "掌握科学高效的方法。", "Zhǎngwò kēxué gāoxiào de fāngfǎ.", "Menguasai cara ilmiah efisien."),
                        Word("w52_15", "简单", "jiǎndān", "Sederhana / ringkas", "Sifat", "操作面板非常简单。", "Cāozuò miànbǎn fēicháng jiǎndān.", "Panel operasi amat sederhana."),
                        Word("w52_16", "容易", "róngyì", "Mudah / gampang", "Sifat", "试卷相对容易做完。", "Shìjuàn xiāngduì róngyì zuòwán.", "Soal ujian relatif mudah selesai.")
                    ),
                    exercises = bab52Stage4Part1Exercises,
                    exercisesPart1 = bab52Stage4Part1Exercises,
                    exercisesPart2 = bab52Stage4Part2Exercises
                ),
                Lesson(
                    id = "u52_l5",
                    title = "Alternatif Pilihan, Ketidakhadiran & Evaluasi Bab 52",
                    subtitle = "Kosakata 选择, 不见, 不行, dan 行",
                    grammarNote = "Evaluasi keputusan & kepastian: 选择 (xuǎnzé - memilih alternatif), 不见 (bújiàn - hilang raib tak tampak), 不行 (bùxíng - tidak boleh/tak bisa), 行 (xíng - bisa/boleh oke).",
                    newWords = listOf(
                        Word("w52_17", "选择", "xuǎnzé", "Memilih / opsi", "Aksi", "做出慎重的重要选择。", "Zuòchū shènzhòng de zhòngyào xuǎnzé.", "Membuat pilihan penting matang."),
                        Word("w52_18", "不见", "bújiàn", "Hilang / raib", "Keadaan", "口袋里手套不见了。", "Kǒudài lǐ shǒutào bújiàn le.", "Sarung tangan di saku lenyap."),
                        Word("w52_19", "不行", "bùxíng", "Tidak boleh / tak bisa", "Penilaian", "横穿公路绝对不行。", "Héngchuān gōnglù juéduì bùxíng.", "Menyeberang jalan tol tidak boleh."),
                        Word("w52_20", "行", "xíng", "Boleh / bisa", "Penilaian", "明天去晨跑行不行。", "Míngtiān qù chénpǎo xíngbùxíng.", "Besok lari pagi boleh tidak.")
                    ),
                    exercises = bab52Stage5Part1Exercises,
                    exercisesPart1 = bab52Stage5Part1Exercises,
                    exercisesPart2 = bab52Stage5Part2Exercises
                )
            )
        ),

        // BAB 53: Pola Komparasi Lanjutan & Kalimat Majemuk Bertingkat (递进比较、关联复句与逻辑关联)
        UnitCourse(
            id = "unit_53",
            unitNumber = 53,
            title = "Komparasi & Kalimat Majemuk",
            subtitle = "Korelasi progresif, bertingkat, syarat cukup, syarat mutlak, pengandaian, dan disjungsi alternatif",
            bannerTitle = "Komparasi & Kalimat Majemuk",
            emoji = "🔗",
            level = "Level 53 (HSK 3)",
            story = stories.getOrElse(52) { stories.first() },
            nodes = listOf(
                PathNode("u53_n1", "Kian & Syarat Mutlak", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u53_l1"),
                PathNode("u53_n2", "Asalkan & Hanya Bisa", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u53_l2"),
                PathNode("u53_n3", "Jika & Tetapi Namun", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u53_l3"),
                PathNode("u53_n4", "Atau, Lalu & Hingga", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u53_l4"),
                PathNode("u53_n5", "Selain, Sangka & Nyata", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u53_l5"),
                PathNode("u53_n6", "Kuis Cerita Bab 53", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u53_l1"),
                PathNode("u53_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u53_l1"),
                PathNode("u53_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u53_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u53_l1",
                    title = "Korelasi Progresif, Bertingkat & Syarat Mutlak",
                    subtitle = "Kosakata 越, 而且, 不但, dan 只有",
                    grammarNote = "Pola progresif bertingkat & syarat mutlak: 越 (yuè - makin bertambah), 而且 (érqiě - bahkan lagipula serta), 不但 (búdàn - tidak hanya), 只有 (zhǐyǒu - hanya jika).",
                    newWords = listOf(
                        Word("w53_1", "越", "yuè", "Makin bertambah", "Keterangan", "树叶变得越来越红。", "Shùyè biànde yuèláiyuè hóng.", "Dedaunan berubah makin merah."),
                        Word("w53_2", "而且", "érqiě", "Bahkan / serta", "Hubung", "价格实惠而且营养。", "Jiàgé shíhuì érqiě yíngyǎng.", "Harga hemat serta bergizi."),
                        Word("w53_3", "不但", "búdàn", "Tidak hanya", "Hubung", "不但助人而且优秀。", "Búdàn zhùrén érqiě yōuxiù.", "Tidak hanya membantu tapi juga unggul."),
                        Word("w53_4", "只有", "zhǐyǒu", "Hanya jika", "Hubung", "只有坚持才能掌握。", "Zhǐyǒu jiānchí cáinéng zhǎngwò.", "Hanya jika gigih baru bisa menguasai.")
                    ),
                    exercises = bab53Stage1Part1Exercises,
                    exercisesPart1 = bab53Stage1Part1Exercises,
                    exercisesPart2 = bab53Stage1Part2Exercises
                ),
                Lesson(
                    id = "u53_l2",
                    title = "Syarat Cukup, Pembatasan Tunggal & Kondisional",
                    subtitle = "Kosakata 只要, 只能, 只是, dan 只",
                    grammarNote = "Syarat memadai & pembatasan: 只要 (zhǐyào - asalkan), 只能 (zhǐnéng - hanya bisa/terpaksa), 只是 (zhǐshì - hanya saja/cuma), 只 (zhǐ - cuma/hanya).",
                    newWords = listOf(
                        Word("w53_5", "只要", "zhǐyào", "Asalkan", "Hubung", "只要努力就能成功。", "Zhǐyào nǔlì jiù néng chénggōng.", "Asalkan rajin pasti berhasil."),
                        Word("w53_6", "只能", "zhǐnéng", "Hanya bisa", "Keterangan", "大巴只能原路返回。", "Dàbā zhǐnéng yuánlù fǎnhuí.", "Bus hanya bisa putar balik."),
                        Word("w53_7", "只是", "zhǐshì", "Hanya saja", "Hubung", "味道好只是偏咸。", "Wèidào hǎo zhǐshì piānxián.", "Rasa sedap cuma agak asin."),
                        Word("w53_8", "只", "zhǐ", "Hanya / cuma", "Keterangan", "钱包里只剩十元。", "Qiánbāo lǐ zhǐ shèng shí yuán.", "Di dompet cuma sisa 10 yuan.")
                    ),
                    exercises = bab53Stage2Part1Exercises,
                    exercisesPart1 = bab53Stage2Part1Exercises,
                    exercisesPart2 = bab53Stage2Part2Exercises
                ),
                Lesson(
                    id = "u53_l3",
                    title = "Asumsi Pengandaian, Penekanan Tutur & Pilihan Logis",
                    subtitle = "Kosakata 如果, 的话, 可是, dan 可",
                    grammarNote = "Pengandaian & pertentangan tuturan: 如果 (rúguǒ - jika seandainya), 的话 (dehuà - jika/bila), 可是 (kěshì - tetapi/namun), 可 (kě - namun/sungguh penegas).",
                    newWords = listOf(
                        Word("w53_9", "如果", "rúguǒ", "Jika / seandainya", "Hubung", "如果下雨比赛顺延。", "Rúguǒ xiàyǔ bǐsài shùnyán.", "Jika hujan lomba ditunda."),
                        Word("w53_10", "的话", "dehuà", "Jika / bila", "Partikel", "时间允许的话去参观。", "Shíjiān yǔnxǔ dehuà qù cānguān.", "Bila waktu izinkan pergi berkunjung."),
                        Word("w53_11", "可是", "kěshì", "Tetapi / namun", "Hubung", "疲劳可是依然坚持。", "Píláo kěshì yīrán jiānchí.", "Lelah tapi tetap bertahan."),
                        Word("w53_12", "可", "kě", "Namun / sungguh", "Keterangan", "古代名题可不简单。", "Gǔdài mingtí kě bù jiǎndān.", "Soal terkenal sungguh tak mudah.")
                    ),
                    exercises = bab53Stage3Part1Exercises,
                    exercisesPart1 = bab53Stage3Part1Exercises,
                    exercisesPart2 = bab53Stage3Part2Exercises
                ),
                Lesson(
                    id = "u53_l4",
                    title = "Disjungsi Opsi, Urutan Langkah & Batas Akhir",
                    subtitle = "Kosakata 或, 或者, 然后, dan 直到",
                    grammarNote = "Alternatif pilihan, urutan sekuensial & limit waktu: 或 (huò - atau), 或者 (huòzhě - atau/ataupun), 然后 (ránhòu - kemudian setelah itu), 直到 (zhídào - hingga/sampai dengan).",
                    newWords = listOf(
                        Word("w53_13", "或", "huò", "Atau", "Hubung", "一寸或两寸照片。", "Yícùn huò liǎngcùn zhàopiàn.", "Foto satu atau dua inci."),
                        Word("w53_14", "或者", "huòzhě", "Atau alternatif", "Hubung", "看书或者去徒步。", "Kànshū huòzhě qù túbù.", "Membaca atau pergi trekking."),
                        Word("w53_15", "然后", "ránhòu", "Kemudian", "Hubung", "登记然后进考场。", "Dēngjì ránhòu jìn kǎochǎng.", "Daftar lalu masuk ujian."),
                        Word("w53_16", "直到", "zhídào", "Hingga / sampai", "Depan", "持续讨论直到深夜。", "Chíxù tǎolùn zhídào shēnyè.", "Diskusi lanjut hingga larut malam.")
                    ),
                    exercises = bab53Stage4Part1Exercises,
                    exercisesPart1 = bab53Stage4Part1Exercises,
                    exercisesPart2 = bab53Stage4Part2Exercises
                ),
                Lesson(
                    id = "u53_l5",
                    title = "Eksklusi, Koreksi Asumsi, Fakta Sejati & Evaluasi Bab 53",
                    subtitle = "Kosakata 除了, 以为, 其实, dan 其他",
                    grammarNote = "Eksklusi, prasangka keliru vs realitas sejati: 除了 (chúle - selain di samping itu), 以为 (yǐwéi - mengira secara keliru), 其实 (qíshí - sebenarnya/faktanya), 其他 (qítā - yang lain/lainnya).",
                    newWords = listOf(
                        Word("w53_17", "除了", "chúle", "Selain", "Depan", "除请假外全部到齐。", "Chú qǐngjià wài quánbù dàoqí.", "Selain izin semua hadir lengkap."),
                        Word("w53_18", "以为", "yǐwéi", "Mengira keliru", "Pikiran", "以为很难实际轻松。", "Yǐwéi hěn nán shíjì qīngsōng.", "Mengira sulit faktanya santai."),
                        Word("w53_19", "其实", "qíshí", "Sebenarnya", "Keterangan", "其实掌握非常容易。", "Qíshí zhǎngwò fēicháng róngyì.", "Sebenarnya dikuasai sangat mudah."),
                        Word("w53_20", "其他", "qítā", "Yang lain", "Ganti", "其他办公室已锁门。", "Qítā bàngōngshì yǐ suǒmén.", "Kantor lain sudah dikunci.")
                    ),
                    exercises = bab53Stage5Part1Exercises,
                    exercisesPart1 = bab53Stage5Part1Exercises,
                    exercisesPart2 = bab53Stage5Part2Exercises
                )
            )
        ),

        // BAB 54: Modalitas, Derajat Kepastian & Ekspresi Sikap (能愿助词、情态副词与确证语气)
        UnitCourse(
            id = "unit_54",
            unitNumber = 54,
            title = "Modalitas & Derajat Kepastian",
            subtitle = "Keharusan mutlak, kewajiban moral, estimasi probabilitas, opsi terbaik, tujuan, dan rujukan",
            bannerTitle = "Modalitas & Derajat Kepastian",
            emoji = "⚖️",
            level = "Level 54 (HSK 3)",
            story = stories.getOrElse(53) { stories.first() },
            nodes = listOf(
                PathNode("u54_n1", "Harus, Seharusnya & Mesti", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u54_l1"),
                PathNode("u54_n2", "Kepastian & Estimasi", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u54_l2"),
                PathNode("u54_n3", "Opsi Terbaik & Kebutuhan", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u54_l3"),
                PathNode("u54_n4", "Solusi & Tujuan", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u54_l4"),
                PathNode("u54_n5", "Rujukan, Analogi & Batas", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u54_l5"),
                PathNode("u54_n6", "Kuis Cerita Bab 54", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u54_l1"),
                PathNode("u54_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u54_l1"),
                PathNode("u54_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u54_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u54_l1",
                    title = "Keharusan Mutlak, Kewajiban Moral & Mesti",
                    subtitle = "Kosakata 必须, 应该, 该, dan 得",
                    grammarNote = "Modalitas keharusan mutlak & kewajiban: 必须 (bìxū - harus/wajib mutlak), 应该 (yīnggāi - seharusnya/sepatutnya), 该 (gāi - sepatutnya/giliran tiba), 得 (děi - harus/mesti ragam lisan).",
                    newWords = listOf(
                        Word("w54_1", "必须", "bìxū", "Harus / wajib mutlak", "Kerja Bantu", "进入实验室必须佩戴眼镜。", "Jìnrù shíyànshì bìxū pèidài yǎnjìng.", "Masuk laboratorium harus memakai kacamata."),
                        Word("w54_2", "应该", "yīnggāi", "Seharusnya", "Kerja Bantu", "我们都应该维护公共卫生。", "Wǒmen dōu yīnggāi wéihù gōnggòng wèishēng.", "Kita semua seharusnya menjaga kebersihan umum."),
                        Word("w54_3", "该", "gāi", "Sepatutnya / giliran", "Kerja Bantu", "大家该回家吃午饭了。", "Dàjiā gāi huíjiā chī wǔfàn le.", "Semua sudah waktunya pulang makan siang."),
                        Word("w54_4", "得", "děi", "Harus / mesti", "Kerja Bantu", "我今晚得早点休息。", "Wǒ jīnwǎn děi zǎodiǎn xiūxi.", "Saya malam ini mesti istirahat lebih awal.")
                    ),
                    exercises = bab54Stage1Part1Exercises,
                    exercisesPart1 = bab54Stage1Part1Exercises,
                    exercisesPart2 = bab54Stage1Part2Exercises
                ),
                Lesson(
                    id = "u54_l2",
                    title = "Kepastian Tegas, Estimasi Derajat & Kepastian Mutlak",
                    subtitle = "Kosakata 当然, 大概, 几乎, dan 一定",
                    grammarNote = "Derajat kepastian & estimasi: 当然 (dāngrán - tentu saja), 大概 (dàgài - kira-kira/kemungkinan besar), 几乎 (jīhū - hampir/nyaris saja), 一定 (yídìng - pasti/tentu).",
                    newWords = listOf(
                        Word("w54_5", "当然", "dāngrán", "Tentu saja", "Keterangan", "孝敬父母当然是应该的。", "Xiàojìng fùmǔ dāngrán shì yīnggāi de.", "Berbakti pada orang tua tentu saja wajar."),
                        Word("w54_6", "大概", "dàgài", "Kira-kira", "Keterangan", "坐高铁大概需要一小时。", "Zuò gāotiě dàgài xūyào yì xiǎoshí.", "Naik kereta cepat kira-kira perlu satu jam."),
                        Word("w54_7", "几乎", "jīhū", "Hampir / nyaris", "Keterangan", "大家累得几乎走不动了。", "Dàjiā lèi de jīhū zǒubudòng le.", "Semua lelah hingga hampir tak sanggup berjalan."),
                        Word("w54_8", "一定", "yídìng", "Pasti / tentu", "Keterangan", "我们的愿望一定能实现。", "Wǒmen de yuànwàng yídìng néng shíxiàn.", "Harapan kita pasti dapat terwujud.")
                    ),
                    exercises = bab54Stage2Part1Exercises,
                    exercisesPart1 = bab54Stage2Part1Exercises,
                    exercisesPart2 = bab54Stage2Part2Exercises
                ),
                Lesson(
                    id = "u54_l3",
                    title = "Opsi Terbaik, Urutan Terakhir & Kebutuhan Esensial",
                    subtitle = "Kosakata 最好, 最后, 需要, dan 不用",
                    grammarNote = "Saran terbaik, urutan akhir & kebutuhan: 最好 (zuìhǎo - sebaiknya), 最后 (zuìhòu - terakhir), 需要 (xūyào - membutuhkan), 不用 (búyòng - tidak perlu/tidak usah).",
                    newWords = listOf(
                        Word("w54_9", "最好", "zuìhǎo", "Sebaiknya", "Keterangan", "出门前最好带把伞。", "Chūmén qián zuìhǎo dài bǎ sǎn.", "Sebelum keluar sebaiknya membawa payung."),
                        Word("w54_10", "最后", "zuìhòu", "Terakhir", "Keterangan", "评委在最后宣读获奖名单。", "Píngwěi zài zuìhòu xuāndú huòjiǎng míngdān.", "Juri di akhir membacakan daftar pemenang."),
                        Word("w54_11", "需要", "xūyào", "Membutuhkan", "Kerja", "乡村小学需要英语老师。", "Xiāngcūn xiǎoxué xūyào Yīngyǔ lǎoshī.", "Sekolah desa membutuhkan guru bahasa Inggris."),
                        Word("w54_12", "不用", "búyòng", "Tidak perlu", "Keterangan", "天气温暖不用穿厚大衣。", "Tiānqì wēnnuǎn búyòng chuān hòu dàyī.", "Cuaca hangat tidak usah memakai mantel tebal.")
                    ),
                    exercises = bab54Stage3Part1Exercises,
                    exercisesPart1 = bab54Stage3Part1Exercises,
                    exercisesPart2 = bab54Stage3Part2Exercises
                ),
                Lesson(
                    id = "u54_l4",
                    title = "Resolusi Solutif, Eksplorasi Cara & Kaidah Tujuan",
                    subtitle = "Kosakata 怎么办, 怎样, 为, dan 为了",
                    grammarNote = "Pemecahan masalah & tujuan tindakan: 怎么办 (zěnme bàn - bagaimana caranya/harus berbuat apa), 怎样 (zěnyàng - bagaimana/seperti apa), 为 (wèi - demi/untuk), 为了 (wèile - demi/guna mencapai tujuan).",
                    newWords = listOf(
                        Word("w54_13", "怎么办", "zěnme bàn", "Bagaimana caranya", "Ungkapan", "准考证不见了该怎么办？", "Zhǔnkǎozhèng bújiàn le gāi zěnmebàn?", "Kartu ujian hilang harus berbuat apa?"),
                        Word("w54_14", "怎样", "zěnyàng", "Bagaimana", "Ganti", "怎样才能高效推进项目？", "Zěnyàng cáinéng gāoxiào tuījìn xiàngmù?", "Bagaimana agar proyek maju efisien?"),
                        Word("w54_15", "为", "wèi", "Demi / untuk", "Depan", "年轻人应为世界和平贡献智慧。", "Niánqīngrén yīng wèi shìjiè hépíng gòngxiàn zhìhuì.", "Generasi muda patut berkontribusi demi perdamaian."),
                        Word("w54_16", "为了", "wèile", "Guna tujuan", "Depan", "为了完成科研任务大家奋战。", "Wèile wánchéng kēyán rènwu dàjiā fènzhàn.", "Demi menuntaskan riset semua berjuang.")
                    ),
                    exercises = bab54Stage4Part1Exercises,
                    exercisesPart1 = bab54Stage4Part1Exercises,
                    exercisesPart2 = bab54Stage4Part2Exercises
                ),
                Lesson(
                    id = "u54_l5",
                    title = "Kaidah Rujukan, Analogi Teladan, Batas Atas & Evaluasi Bab 54",
                    subtitle = "Kosakata 根据, 比如, 遍, dan 以上",
                    grammarNote = "Landasan rujukan, contoh, frekuensi tuntas & ambang batas: 根据 (gēnjù - berdasarkan pada), 比如 (bǐrú - misalnya/contohnya), 遍 (biàn - kali awal hingga akhir), 以上 (yǐshàng - ke atas/lebih dari).",
                    newWords = listOf(
                        Word("w54_17", "根据", "gēnjù", "Berdasarkan pada", "Depan", "请根据课文内容回答问题。", "Qǐng gēnjù kèwén nèiróng huídá wèntí.", "Jawablah pertanyaan berdasarkan isi teks."),
                        Word("w54_18", "比如", "bǐrú", "Misalnya", "Hubung", "传统美食很多，比如烤鸭。", "Chuántǒng měishí hěnduō, bǐrú kǎoyā.", "Kuliner tradisional banyak, misalnya bebek panggang."),
                        Word("w54_19", "遍", "biàn", "Kali (tuntas)", "Penggolong", "这篇散文我朗读了十遍。", "Zhèpiān sǎnwén wǒ lǎngdú le shíbiàn.", "Esai ini sudah saya baca nyaring sepuluh kali."),
                        Word("w54_20", "以上", "yǐshàng", "Ke atas / lebih dari", "Arah", "九十五分以上可获得嘉奖。", "Jiǔshíwǔfēn yǐshàng kě huòdé jiājiǎng.", "Nilai 95 ke atas dapat memperoleh penghargaan.")
                    ),
                    exercises = bab54Stage5Part1Exercises,
                    exercisesPart1 = bab54Stage5Part1Exercises,
                    exercisesPart2 = bab54Stage5Part2Exercises
                )
            )
        ),

        // BAB 55: Grand Sintesis HSK 3: Wacana Wawasan, Evaluasi Akhir & Refleksi Belajar (考评大成、篇章融通与终极实战)
        UnitCourse(
            id = "unit_55",
            unitNumber = 55,
            title = "Grand Sintesis HSK 3",
            subtitle = "Prioritas wacana, frekuensi rutin, studi lintas budaya, keragaman, dan evaluasi akhir 500 kosakata HSK 3",
            bannerTitle = "Grand Sintesis HSK 3",
            emoji = "🎓",
            level = "Level 55 (HSK 3)",
            story = stories.getOrElse(54) { stories.first() },
            nodes = listOf(
                PathNode("u55_n1", "Prioritas & Kontinuitas", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u55_l1"),
                PathNode("u55_n2", "Kesetaraan & Totalitas", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u55_l2"),
                PathNode("u55_n3", "Konsistensi & Frekuensi", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u55_l3"),
                PathNode("u55_n4", "Temporal & Studi Global", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u55_l4"),
                PathNode("u55_n5", "Evaluasi Akbar HSK 3", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u55_l5"),
                PathNode("u55_n6", "Kuis Cerita Bab 55", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u55_l1"),
                PathNode("u55_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u55_l1"),
                PathNode("u55_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u55_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u55_l1",
                    title = "Prioritas Utama, Karakter Umum & Kontinuitas",
                    subtitle = "Kosakata 主要, 一般, 一直, dan 一边",
                    grammarNote = "Integrasi wacana & kontinuitas aksi: 主要 (zhǔyào - pokok/utama), 一般 (yìbān - umumnya/biasanya), 一直 (yìzhí - lurus terus/terus-menerus), 一边...一边... (yìbiān...yìbiān... - sambil melakukan dua hal serentak).",
                    newWords = listOf(
                        Word("w55_1", "主要", "zhǔyào", "Utama / pokok", "Sifat", "这篇文章主要探讨青年价值观。", "Zhèpiān wénzhāng zhǔyào tàntǎo qīngnián jiàzhíguān.", "Artikel ini terutama membahas nilai kaum muda."),
                        Word("w55_2", "一般", "yìbān", "Umumnya / biasanya", "Keterangan", "学校一般在七点半升旗。", "Xuéxiào yìbān zài qīdiǎnbàn shēngqí.", "Sekolah biasanya menaikkan bendera pukul 7.30."),
                        Word("w55_3", "一直", "yìzhí", "Lurus terus / selalu", "Keterangan", "顺着路一直往前走。", "Shùnzhe lù yìzhí wǎngqián zǒu.", "Ikuti jalan lurus terus ke depan."),
                        Word("w55_4", "一边", "yìbiān", "Sambil", "Hubung", "爷爷一边喝茶一边听广播。", "Yéye yìbiān hēchá yìbiān tīng guǎngbō.", "Kakek sambil minum teh sambil dengar radio.")
                    ),
                    exercises = bab55Stage1Part1Exercises,
                    exercisesPart1 = bab55Stage1Part1Exercises,
                    exercisesPart2 = bab55Stage1Part2Exercises
                ),
                Lesson(
                    id = "u55_l2",
                    title = "Kesetaraan Wujud, Agregasi Totalitas & Kolaborasi",
                    subtitle = "Kosakata 一样, 一共, 一块儿, dan 总",
                    grammarNote = "Kesetaraan, totalitas & kebersamaan: 一样 (yíyàng - sama persis), 一共 (yígòng - total keseluruhan), 一块儿 (yíkuàir - bersama-sama), 总 (zǒng - selalu/bagaimanapun jua).",
                    newWords = listOf(
                        Word("w55_5", "一样", "yíyàng", "Sama persis", "Sifat", "两件风衣的款式几乎一样。", "Liǎngjiàn fēngyī de kuǎnshì jīhū yíyàng.", "Model kedua mantel ini hampir sama persis."),
                        Word("w55_6", "一共", "yígòng", "Total keseluruhan", "Keterangan", "三年级一共有三百五十人。", "Sānniánjí yígòng yǒu sānbǎiwǔshí rén.", "Tingkat tiga total ada 350 siswa."),
                        Word("w55_7", "一块儿", "yíkuàir", "Bersama-sama", "Keterangan", "大家一块儿去打羽毛球。", "Dàjiā yíkuàir qù dǎ yǔmáoqiú.", "Semua bersama-sama pergi main bulu tangkis."),
                        Word("w55_8", "总", "zǒng", "Selalu / pasti jua", "Keterangan", "努力付出总会有收获。", "Nǔlì fùchū zǒng huì yǒu shōuhuò.", "Usaha keras selalu akan membuahkan hasil.")
                    ),
                    exercises = bab55Stage2Part1Exercises,
                    exercisesPart1 = bab55Stage2Part1Exercises,
                    exercisesPart2 = bab55Stage2Part2Exercises
                ),
                Lesson(
                    id = "u55_l3",
                    title = "Konsistensi Selalu, Ritme Keseharian & Frekuensi Rutin",
                    subtitle = "Kosakata 总是, 平时, 常常, dan 常",
                    grammarNote = "Adverbia frekuensi & kebiasaan harian: 总是 (zǒngshì - selalu tiada henti), 平时 (píngshí - hari-hari biasa), 常常 (chángcháng - sering kali), 常 (cháng - sering/lazim).",
                    newWords = listOf(
                        Word("w55_9", "总是", "zǒngshì", "Selalu", "Keterangan", "他对同学总是彬彬有礼。", "Tā duì tóngxué zǒngshì bīnbīnyǒulǐ.", "Dia selalu sopan santun terhadap teman."),
                        Word("w55_10", "平时", "píngshí", "Hari-hari biasa", "Waktu", "平时上课必须专注听讲。", "Píngshí shàngkè bìxū zhuānzhù tīngjiǎng.", "Hari biasa di kelas harus fokus menyimak."),
                        Word("w55_11", "常常", "chángcháng", "Sering kali", "Keterangan", "汉语角常常充满欢声笑语。", "Hànyǔjiǎo chángcháng chōngmǎn huānshēngxiàoyǔ.", "Sudut Mandarin sering penuh tawa ceria."),
                        Word("w55_12", "常", "cháng", "Sering / lazim", "Keterangan", "积极锻炼精力常保充沛。", "Jījí duànliàn jīnglì cháng bǎo chōngpèi.", "Rajin berolahraga energi selalu tetap bugar.")
                    ),
                    exercises = bab55Stage3Part1Exercises,
                    exercisesPart1 = bab55Stage3Part1Exercises,
                    exercisesPart2 = bab55Stage3Part2Exercises
                ),
                Lesson(
                    id = "u55_l4",
                    title = "Ketepatan Temporal Baru, Pengulangan Lagi & Urutan Pertama",
                    subtitle = "Kosakata 才, 又, 先, dan 留学",
                    grammarNote = "Temporalitas, pengulangan & studi luar negeri: 才 (cái - baru/barulah), 又 (yòu - lagi untuk peristiwa lampau), 先 (xiān - terlebih dahulu), 留学 (liúxué - belajar di luar negeri).",
                    newWords = listOf(
                        Word("w55_13", "才", "cái", "Baru / barulah", "Keterangan", "刻苦训练后口语才有飞跃。", "Kèkǔ xùnliàn hòu kǒuyǔ cái yǒu fēiyuè.", "Usai latihan tekun baru bahasa lisan melesat."),
                        Word("w55_14", "又", "yòu", "Lagi (lampau)", "Keterangan", "院子里的桃树又开花了。", "Yuànzi lǐ de táoshù yòu kāihuā le.", "Pohon persik di halaman mekar berbunga lagi."),
                        Word("w55_15", "先", "xiān", "Terlebih dahulu", "Keterangan", "做题前最好先浏览关键词。", "Zuòtí qián zuìhǎo xiān liúlǎn guānjiàncí.", "Sebelum mengerjakan sebaiknya baca kata kunci dulu."),
                        Word("w55_16", "留学", "liúxué", "Studi luar negeri", "Kerja", "他获得奖学金前往中国留学。", "Tā huòdé jiǎngxuéjīn qiánwǎng Zhōngguó liúxué.", "Dia meraih beasiswa berangkat studi ke Tiongkok.")
                    ),
                    exercises = bab55Stage4Part1Exercises,
                    exercisesPart1 = bab55Stage4Part1Exercises,
                    exercisesPart2 = bab55Stage4Part2Exercises
                ),
                Lesson(
                    id = "u55_l5",
                    title = "Duta Global Pelajar, Rentang Waktu, Keragaman & Evaluasi Akbar HSK 3",
                    subtitle = "Kosakata 留学生, 不久, 不同, dan 别的",
                    grammarNote = "Sintesis 500 kosakata HSK 3: 留学生 (liúxuéshēng - mahasiswa asing/pelajar internasional), 不久 (bùjiǔ - tidak lama kemudian), 不同 (bù tóng - berbeda ragam), 别的 (biéde - yang lain).",
                    newWords = listOf(
                        Word("w55_17", "留学生", "liúxuéshēng", "Mahasiswa asing", "Profesi", "各国留学生欢度中秋佳节。", "Gèguó liúxuéshēng huāndù Zhōngqiū jiājié.", "Pelajar asing dari berbagai negara rayakan Mid-Autumn."),
                        Word("w55_18", "不久", "bùjiǔ", "Tidak lama kemudian", "Waktu", "离开故土不久便融入校园。", "Líkāi gùtǔ bùjiǔ biàn róngrù xiàoyuán.", "Tak lama tinggalkan kampung halaman ia menyatu dengan kampus."),
                        Word("w55_19", "不同", "bù tóng", "Berbeda", "Sifat", "尊重不同文明的文化差异。", "Zūnzhòng bùtóng wénmíng de wénhuà chāyì.", "Menghormati perbedaan budaya antar peradaban."),
                        Word("w55_20", "别的", "biéde", "Yang lain", "Ganti", "完成作业后可读别的参考书。", "Wánchéng zuòyè hòu kě dú biéde cānkǎoshū.", "Selesai tugas boleh membaca buku referensi lain.")
                    ),
                    exercises = bab55Stage5Part1Exercises,
                    exercisesPart1 = bab55Stage5Part1Exercises,
                    exercisesPart2 = bab55Stage5Part2Exercises
                )
            )
        )
    )
}
