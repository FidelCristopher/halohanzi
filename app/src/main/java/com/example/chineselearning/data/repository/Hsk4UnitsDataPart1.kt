package com.example.chineselearning.data.repository

import androidx.compose.ui.graphics.Color
import com.example.chineselearning.data.model.Lesson
import com.example.chineselearning.data.model.NodeIconType
import com.example.chineselearning.data.model.PathNode
import com.example.chineselearning.data.model.UnitCourse
import com.example.chineselearning.data.model.Word

/**
 * HaloHanzi New HSK 4 Units - Part 1 (Bab 56 - Bab 80)
 */
val hsk4UnitsPart1: List<UnitCourse> by lazy {
    val stories = LearningRepository.stories
    listOf(
        // BAB 56: Cinta, Kasih Sayang & Relasi Dekat (情感挚爱与亲密关系)
        UnitCourse(
            id = "unit_56",
            unitNumber = 56,
            title = "Cinta & Relasi Dekat",
            subtitle = "Cinta, kasih sayang, keluarga, persahabatan erat, dan empati antarsesama",
            bannerTitle = "Cinta & Relasi Dekat",
            emoji = "💝",
            level = "Level 56 (HSK 4)",
            story = stories.getOrElse(55) { stories.first() },
            nodes = listOf(
                PathNode("u56_n1", "Cinta, Kasih & Kebahagiaan", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u56_l1"),
                PathNode("u56_n2", "Ayah dan Anak-Anak", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u56_l2"),
                PathNode("u56_n3", "Ibu dan Anak-Anak", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u56_l3"),
                PathNode("u56_n4", "Keluarga, Kerabat & Gadis", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u56_l4"),
                PathNode("u56_n5", "Cucu Laki-Laki & Perempuan", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u56_l5"),
                PathNode("u56_n6", "Persahabatan & Kebersamaan", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u56_l6"),
                PathNode("u56_n7", "Pelukan, Terima Kasih & Maaf", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u56_l7"),
                PathNode("u56_n8", "Kuis Cerita Bab 56", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u56_l1"),
                PathNode("u56_n9", "Review & Checkpoint Bab 56", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u56_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u56_l1",
                    title = "Cinta, Kasih & Kebahagiaan",
                    subtitle = "Kosakata 爱情, 爱心, 幸福",
                    grammarNote = "Latihan percakapan sehari-hari untuk 爱情, 爱心, 幸福.",
                    newWords = listOf(
                        Word("w56_1", "爱情", "àiqíng", "Cinta", "Kosakata", "我们很幸福。", "Wǒmen hěn xìngfú.", "Kami sangat bahagia."),
                        Word("w56_2", "爱心", "àixīn", "Kasih sayang", "Kosakata", "他们的爱情很好。", "Tāmen de àiqíng hěn hǎo.", "Cinta mereka sangat indah."),
                        Word("w56_3", "幸福", "xìngfú", "Bahagia", "Kosakata", "他们的爱情很好。", "Tāmen de àiqíng hěn hǎo.", "Cinta mereka sangat indah.")
                    ),
                    exercises = bab56Stage1Part1Exercises,
                    exercisesPart1 = bab56Stage1Part1Exercises,
                    exercisesPart2 = bab56Stage1Part2Exercises
                ),
                Lesson(
                    id = "u56_l2",
                    title = "Ayah dan Anak-Anak",
                    subtitle = "Kosakata 父亲, 父子, 父女",
                    grammarNote = "Latihan percakapan sehari-hari untuk 父亲, 父子, 父女.",
                    newWords = listOf(
                        Word("w56_4", "父亲", "fùqīn", "Ayah", "Kosakata", "我爱父亲。", "Wǒ ài fùqīn.", "Saya menyayangi ayah."),
                        Word("w56_5", "父子", "fùzǐ", "Ayah dan putra", "Kosakata", "这对父女很高兴。", "Zhè duì fùnǚ hěn gāoxìng.", "Ayah dan putri ini sangat senang."),
                        Word("w56_6", "父女", "fùnǚ", "Ayah dan putri", "Kosakata", "这对父女很高兴。", "Zhè duì fùnǚ hěn gāoxìng.", "Ayah dan putri ini sangat senang.")
                    ),
                    exercises = bab56Stage2Part1Exercises,
                    exercisesPart1 = bab56Stage2Part1Exercises,
                    exercisesPart2 = bab56Stage2Part2Exercises
                ),
                Lesson(
                    id = "u56_l3",
                    title = "Ibu dan Anak-Anak",
                    subtitle = "Kosakata 母亲, 母子, 母女",
                    grammarNote = "Latihan percakapan sehari-hari untuk 母亲, 母子, 母女.",
                    newWords = listOf(
                        Word("w56_7", "母亲", "mǔqīn", "Ibu", "Kosakata", "母亲很忙。", "Mǔqīn hěn máng.", "Ibu sangat sibuk."),
                        Word("w56_8", "母子", "mǔzǐ", "Ibu dan putra", "Kosakata", "他们母子一起回家。", "Tāmen mǔzǐ yìqǐ huíjiā.", "Ibu dan putra itu pulang bersama."),
                        Word("w56_9", "母女", "mǔnǚ", "Ibu dan putri", "Kosakata", "他们母子一起回家。", "Tāmen mǔzǐ yìqǐ huíjiā.", "Ibu dan putra itu pulang bersama.")
                    ),
                    exercises = bab56Stage3Part1Exercises,
                    exercisesPart1 = bab56Stage3Part1Exercises,
                    exercisesPart2 = bab56Stage3Part2Exercises
                ),
                Lesson(
                    id = "u56_l4",
                    title = "Keluarga, Kerabat & Gadis",
                    subtitle = "Kosakata 家长, 亲戚, 姑娘",
                    grammarNote = "Latihan percakapan sehari-hari untuk 家长, 亲戚, 姑娘.",
                    newWords = listOf(
                        Word("w56_10", "家长", "jiāzhǎng", "Orang tua / wali", "Kosakata", "那位姑娘很好。", "Nà wèi gūniang hěn hǎo.", "Gadis itu sangat baik."),
                        Word("w56_11", "亲戚", "qīnqi", "Kerabat", "Kosakata", "老师想见学生的家长。", "Lǎoshī xiǎng jiàn xuésheng de jiāzhǎng.", "Guru ingin bertemu orang tua murid."),
                        Word("w56_12", "姑娘", "gūniang", "Gadis", "Kosakata", "老师想见学生的家长。", "Lǎoshī xiǎng jiàn xuésheng de jiāzhǎng.", "Guru ingin bertemu orang tua murid.")
                    ),
                    exercises = bab56Stage4Part1Exercises,
                    exercisesPart1 = bab56Stage4Part1Exercises,
                    exercisesPart2 = bab56Stage4Part2Exercises
                ),
                Lesson(
                    id = "u56_l5",
                    title = "Cucu Laki-Laki & Perempuan",
                    subtitle = "Kosakata 孙子, 孙女",
                    grammarNote = "Latihan percakapan sehari-hari untuk 孙子, 孙女.",
                    newWords = listOf(
                        Word("w56_13", "孙子", "sūnzi", "Cucu laki-laki", "Kosakata", "他是我孙子。", "Tā shì wǒ sūnzi.", "Dia adalah cucu laki-laki saya."),
                        Word("w56_14", "孙女", "sūnnǚ", "Cucu perempuan", "Kosakata", "奶奶很爱她的孙子。", "Nǎinai hěn ài tā de sūnzi.", "Nenek sangat menyayangi cucu laki-lakinya.")
                    ),
                    exercises = bab56Stage5Part1Exercises,
                    exercisesPart1 = bab56Stage5Part1Exercises,
                    exercisesPart2 = bab56Stage5Part2Exercises
                ),
                Lesson(
                    id = "u56_l6",
                    title = "Persahabatan & Kebersamaan",
                    subtitle = "Kosakata 友情, 友谊, 陪",
                    grammarNote = "Latihan percakapan sehari-hari untuk 友情, 友谊, 陪.",
                    newWords = listOf(
                        Word("w56_15", "友情", "yǒuqíng", "Persahabatan", "Kosakata", "我陪你去。", "Wǒ péi nǐ qù.", "Saya menemanimu pergi."),
                        Word("w56_16", "友谊", "yǒuyì", "Persahabatan erat", "Kosakata", "他们的友谊非常深。", "Tāmen de yǒuyì fēicháng shēn.", "Persahabatan mereka sangat erat."),
                        Word("w56_17", "陪", "péi", "Menemani", "Kosakata", "他们的友谊非常深。", "Tāmen de yǒuyì fēicháng shēn.", "Persahabatan mereka sangat erat.")
                    ),
                    exercises = bab56Stage6Part1Exercises,
                    exercisesPart1 = bab56Stage6Part1Exercises,
                    exercisesPart2 = bab56Stage6Part2Exercises
                ),
                Lesson(
                    id = "u56_l7",
                    title = "Pelukan, Terima Kasih & Maaf",
                    subtitle = "Kosakata 抱, 感谢, 原谅",
                    grammarNote = "Latihan percakapan sehari-hari untuk 抱, 感谢, 原谅.",
                    newWords = listOf(
                        Word("w56_18", "抱", "bào", "Memeluk", "Kosakata", "非常感谢你！", "Fēicháng gǎnxiè nǐ!", "Terima kasih banyak kepadamu!"),
                        Word("w56_19", "感谢", "gǎnxiè", "Berterima kasih", "Kosakata", "妈妈轻轻抱了一下孩子。", "Māma qīngqīng bào le yíxià háizi.", "Ibu memeluk anaknya dengan lembut."),
                        Word("w56_20", "原谅", "yuánliàng", "Memaafkan", "Kosakata", "妈妈轻轻抱了一下孩子。", "Māma qīngqīng bào le yíxià háizi.", "Ibu memeluk anaknya dengan lembut.")
                    ),
                    exercises = bab56Stage7Part1Exercises,
                    exercisesPart1 = bab56Stage7Part1Exercises,
                    exercisesPart2 = bab56Stage7Part2Exercises
                )
            )
        ),

        // BAB 57: Etika Sosial, Pergaulan & Reputasi (社交礼仪、人际交往与印象)
        UnitCourse(
            id = "unit_57",
            unitNumber = 57,
            title = "Etika Sosial & Pergaulan",
            subtitle = "Tata krama pergaulan, jejaring sosial, undangan, kesan pertama, dan penghormatan",
            bannerTitle = "Etika Sosial & Pergaulan",
            emoji = "🤝",
            level = "Level 57 (HSK 4)",
            story = stories.getOrElse(56) { stories.first() },
            nodes = listOf(
                PathNode("u57_n1", "Menyapa & Hadirin Sekalian", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u57_l1"),
                PathNode("u57_n2", "Sopan Santun & Rasa Hormat", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u57_l2"),
                PathNode("u57_n3", "Berkumpul & Makan Bersama", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u57_l3"),
                PathNode("u57_n4", "Undangan, Bersulang & Kontak", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u57_l4"),
                PathNode("u57_n5", "Mengenal Rekan & Kesan", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u57_l5"),
                PathNode("u57_n6", "Sikap Malu & Kondisi Saat Ini", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u57_l6"),
                PathNode("u57_n7", "Mengetuk & Membuang", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u57_l7"),
                PathNode("u57_n8", "Kuis Cerita Bab 57", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u57_l1"),
                PathNode("u57_n9", "Review & Checkpoint Bab 57", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u57_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u57_l1",
                    title = "Menyapa & Hadirin Sekalian",
                    subtitle = "Kosakata 打招呼, 各位, 各",
                    grammarNote = "Latihan percakapan sehari-hari untuk 打招呼, 各位, 各.",
                    newWords = listOf(
                        Word("w57_1", "打招呼", "dǎ zhāohu", "Menyapa", "Kosakata", "各位早上好！", "Gèwèi zǎoshang hǎo!", "Selamat pagi hadirin sekalian!"),
                        Word("w57_2", "各位", "gèwèi", "Hadirin sekalian", "Kosakata", "他笑着跟我打招呼。", "Tā xiàozhe gēn wǒ dǎ zhāohu.", "Dia menyapa saya sambil tersenyum."),
                        Word("w57_3", "各", "gè", "Masing-masing", "Kosakata", "他笑着跟我打招呼。", "Tā xiàozhe gēn wǒ dǎ zhāohu.", "Dia menyapa saya sambil tersenyum.")
                    ),
                    exercises = bab57Stage1Part1Exercises,
                    exercisesPart1 = bab57Stage1Part1Exercises,
                    exercisesPart2 = bab57Stage1Part2Exercises
                ),
                Lesson(
                    id = "u57_l2",
                    title = "Sopan Santun & Rasa Hormat",
                    subtitle = "Kosakata 礼貌, 客气, 尊重",
                    grammarNote = "Latihan percakapan sehari-hari untuk 礼貌, 客气, 尊重.",
                    newWords = listOf(
                        Word("w57_4", "礼貌", "lǐmào", "Kesopanan / sopan", "Kosakata", "你太客气了！", "Nǐ tài kèqi le!", "Kamu terlalu sungkan!"),
                        Word("w57_5", "客气", "kèqi", "Sungkan / sopan", "Kosakata", "我们应该尊重每一位老师。", "Wǒmen yīnggāi zūnzhòng měi yíwèi lǎoshī.", "Kita harus menghormati setiap guru."),
                        Word("w57_6", "尊重", "zūnzhòng", "Menghormati", "Kosakata", "我们应该尊重每一位老师。", "Wǒmen yīnggāi zūnzhòng měi yíwèi lǎoshī.", "Kita harus menghormati setiap guru.")
                    ),
                    exercises = bab57Stage2Part1Exercises,
                    exercisesPart1 = bab57Stage2Part1Exercises,
                    exercisesPart2 = bab57Stage2Part2Exercises
                ),
                Lesson(
                    id = "u57_l3",
                    title = "Berkumpul & Makan Bersama",
                    subtitle = "Kosakata 聚, 聚会, 聚餐",
                    grammarNote = "Latihan percakapan sehari-hari untuk 聚, 聚会, 聚餐.",
                    newWords = listOf(
                        Word("w57_7", "聚", "jù", "Berkumpul", "Kosakata", "明天我们去聚餐。", "Míngtiān wǒmen qù jùcān.", "Besok kita pergi makan bersama."),
                        Word("w57_8", "聚会", "jùhuì", "Acara kumpul / reuni", "Kosakata", "这个周末我们有同学聚会。", "Zhège zhōumò wǒmen yǒu tóngxué jùhuì.", "Akhir pekan ini kami ada acara reuni teman sekolah."),
                        Word("w57_9", "聚餐", "jùcān", "Makan bersama", "Kosakata", "这个周末我们有同学聚会。", "Zhège zhōumò wǒmen yǒu tóngxué jùhuì.", "Akhir pekan ini kami ada acara reuni teman sekolah.")
                    ),
                    exercises = bab57Stage3Part1Exercises,
                    exercisesPart1 = bab57Stage3Part1Exercises,
                    exercisesPart2 = bab57Stage3Part2Exercises
                ),
                Lesson(
                    id = "u57_l4",
                    title = "Undangan, Bersulang & Kontak",
                    subtitle = "Kosakata 邀请, 干杯, 联系",
                    grammarNote = "Latihan percakapan sehari-hari untuk 邀请, 干杯, 联系.",
                    newWords = listOf(
                        Word("w57_10", "邀请", "yāoqǐng", "Mengundang", "Kosakata", "我们一起干杯！", "Wǒmen yìqǐ gānbēi!", "Mari kita bersulang bersama!"),
                        Word("w57_11", "干杯", "gānbēi", "Bersulang", "Kosakata", "他邀请我去他家。", "Tā yāoqǐng wǒ qù tā jiā.", "Dia mengundang saya pergi ke rumahnya."),
                        Word("w57_12", "联系", "liánxì", "Menghubungi", "Kosakata", "他邀请我去他家。", "Tā yāoqǐng wǒ qù tā jiā.", "Dia mengundang saya pergi ke rumahnya.")
                    ),
                    exercises = bab57Stage4Part1Exercises,
                    exercisesPart1 = bab57Stage4Part1Exercises,
                    exercisesPart2 = bab57Stage4Part2Exercises
                ),
                Lesson(
                    id = "u57_l5",
                    title = "Mengenal Rekan & Kesan",
                    subtitle = "Kosakata 熟悉, 对方, 印象",
                    grammarNote = "Latihan percakapan sehari-hari untuk 熟悉, 对方, 印象.",
                    newWords = listOf(
                        Word("w57_13", "熟悉", "shúxi", "Mengenal baik", "Kosakata", "我很熟悉这里。", "Wǒ hěn shúxi zhèlǐ.", "Saya sangat mengenal tempat ini."),
                        Word("w57_14", "对方", "duìfāng", "Pihak lain / rekan", "Kosakata", "我们要听对方的话。", "Wǒmen yào tīng duìfāng de huà.", "Kita harus mendengarkan perkataan pihak lain."),
                        Word("w57_15", "印象", "yìnxiàng", "Kesan", "Kosakata", "我们要听对方的话。", "Wǒmen yào tīng duìfāng de huà.", "Kita harus mendengarkan perkataan pihak lain.")
                    ),
                    exercises = bab57Stage5Part1Exercises,
                    exercisesPart1 = bab57Stage5Part1Exercises,
                    exercisesPart2 = bab57Stage5Part2Exercises
                ),
                Lesson(
                    id = "u57_l6",
                    title = "Sikap Malu & Kondisi Saat Ini",
                    subtitle = "Kosakata 害羞, 往往, 目前",
                    grammarNote = "Latihan percakapan sehari-hari untuk 害羞, 往往, 目前.",
                    newWords = listOf(
                        Word("w57_16", "害羞", "hàixiū", "Pemalu / malu", "Kosakata", "小姑娘很害羞。", "Xiǎo gūniang hěn hàixiū.", "Gadis kecil itu sangat pemalu."),
                        Word("w57_17", "往往", "wǎngwǎng", "Sering kali", "Kosakata", "周末这里往往有很多人。", "Zhōumò zhèlǐ wǎngwǎng yǒu hěnduō rén.", "Saat akhir pekan di sini sering kali ramai orang."),
                        Word("w57_18", "目前", "mùqián", "Saat ini", "Kosakata", "周末这里往往有很多人。", "Zhōumò zhèlǐ wǎngwǎng yǒu hěnduō rén.", "Saat akhir pekan di sini sering kali ramai orang.")
                    ),
                    exercises = bab57Stage6Part1Exercises,
                    exercisesPart1 = bab57Stage6Part1Exercises,
                    exercisesPart2 = bab57Stage6Part2Exercises
                ),
                Lesson(
                    id = "u57_l7",
                    title = "Mengetuk & Membuang",
                    subtitle = "Kosakata 敲, 扔",
                    grammarNote = "Latihan percakapan sehari-hari untuk 敲, 扔.",
                    newWords = listOf(
                        Word("w57_19", "敲", "qiāo", "Mengetuk", "Kosakata", "谁在敲门？", "Shéi zài qiāo mén?", "Siapa yang sedang mengetuk pintu?"),
                        Word("w57_20", "扔", "rēng", "Melempar / membuang", "Kosakata", "进房间请先敲门。", "Jìn fángjiān qǐng xiān qiāo mén.", "Masuk kamar tolong ketuk pintu dulu.")
                    ),
                    exercises = bab57Stage7Part1Exercises,
                    exercisesPart1 = bab57Stage7Part1Exercises,
                    exercisesPart2 = bab57Stage7Part2Exercises
                )
            )
        ),

        // BAB 58: Dinamika Emosi, Ketenangan & Ketegangan (情绪波动、心理状态与心态)
        UnitCourse(
            id = "unit_58",
            unitNumber = 58,
            title = "Emosi & Psikologi Batin",
            subtitle = "Spektrum emosi, ketenangan pikiran, ketegangan, penyesalan, dan pengelolaan stres",
            bannerTitle = "Emosi & Psikologi Batin",
            emoji = "🧘",
            level = "Level 58 (HSK 4)",
            story = stories.getOrElse(57) { stories.first() },
            nodes = listOf(
                PathNode("u58_n1", "Perasaan & Suasana Hati", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u58_l1"),
                PathNode("u58_n2", "Semangat & Rasa Puas", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u58_l2"),
                PathNode("u58_n3", "Bangga, Kagum & Masa Depan", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u58_l3"),
                PathNode("u58_n4", "Tegang, Tenang & Rileks", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u58_l4"),
                PathNode("u58_n5", "Tekanan, Stres & Sakit Kepala", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u58_l5"),
                PathNode("u58_n6", "Kesal, Risau & Penyesalan", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u58_l6"),
                PathNode("u58_n7", "Sedih & Kehilangan", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u58_l7"),
                PathNode("u58_n8", "Kuis Cerita Bab 58", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u58_l1"),
                PathNode("u58_n9", "Review & Checkpoint Bab 58", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u58_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u58_l1",
                    title = "Perasaan & Suasana Hati",
                    subtitle = "Kosakata 感觉, 感情, 心情",
                    grammarNote = "Latihan percakapan sehari-hari untuk 感觉, 感情, 心情.",
                    newWords = listOf(
                        Word("w58_1", "感觉", "gǎnjué", "Perasaan / merasa", "Kosakata", "我今天心情很好。", "Wǒ jīntiān xīnqíng hěn hǎo.", "Suasana hati saya hari ini sangat baik."),
                        Word("w58_2", "感情", "gǎnqíng", "Ikatan perasaan", "Kosakata", "他们两人感情很好。", "Tāmen liǎng rén gǎnqíng hěn hǎo.", "Ikatan perasaan mereka berdua sangat baik."),
                        Word("w58_3", "心情", "xīnqíng", "Suasana hati", "Kosakata", "他们两人感情很好。", "Tāmen liǎng rén gǎnqíng hěn hǎo.", "Ikatan perasaan mereka berdua sangat baik.")
                    ),
                    exercises = bab58Stage1Part1Exercises,
                    exercisesPart1 = bab58Stage1Part1Exercises,
                    exercisesPart2 = bab58Stage1Part2Exercises
                ),
                Lesson(
                    id = "u58_l2",
                    title = "Semangat & Rasa Puas",
                    subtitle = "Kosakata 激动, 兴奋, 得意",
                    grammarNote = "Latihan percakapan sehari-hari untuk 激动, 兴奋, 得意.",
                    newWords = listOf(
                        Word("w58_4", "激动", "jīdòng", "Terharu / bersemangat", "Kosakata", "他今天很兴奋。", "Tā jīntiān hěn xīngfèn.", "Dia sangat bersemangat hari ini."),
                        Word("w58_5", "兴奋", "xīngfèn", "Bersemangat gembira", "Kosakata", "他考得好，非常得意。", "Tā kǎo de hǎo, fēicháng déyì.", "Dia mendapat nilai bagus, sangat puas diri."),
                        Word("w58_6", "得意", "déyì", "Puas diri / bangga", "Kosakata", "他考得好，非常得意。", "Tā kǎo de hǎo, fēicháng déyì.", "Dia mendapat nilai bagus, sangat puas diri.")
                    ),
                    exercises = bab58Stage2Part1Exercises,
                    exercisesPart1 = bab58Stage2Part1Exercises,
                    exercisesPart2 = bab58Stage2Part2Exercises
                ),
                Lesson(
                    id = "u58_l3",
                    title = "Bangga, Kagum & Masa Depan",
                    subtitle = "Kosakata 骄傲, 羡慕, 今后",
                    grammarNote = "Latihan percakapan sehari-hari untuk 骄傲, 羡慕, 今后.",
                    newWords = listOf(
                        Word("w58_7", "骄傲", "jiāo'ào", "Bangga / sombong", "Kosakata", "我很羡慕你。", "Wǒ hěn xiànmù nǐ.", "Saya sangat mengagumimu."),
                        Word("w58_8", "羡慕", "xiànmù", "Mengagumi / iri", "Kosakata", "今后我会更加努力学习。", "Jīnhòu wǒ huì gèngjiā nǔlì xuéxí.", "Mulai sekarang saya akan belajar lebih giat."),
                        Word("w58_9", "今后", "jīnhòu", "Mulai sekarang", "Kosakata", "今后我会更加努力学习。", "Jīnhòu wǒ huì gèngjiā nǔlì xuéxí.", "Mulai sekarang saya akan belajar lebih giat.")
                    ),
                    exercises = bab58Stage3Part1Exercises,
                    exercisesPart1 = bab58Stage3Part1Exercises,
                    exercisesPart2 = bab58Stage3Part2Exercises
                ),
                Lesson(
                    id = "u58_l4",
                    title = "Tegang, Tenang & Rileks",
                    subtitle = "Kosakata 紧张, 冷静, 放松",
                    grammarNote = "Latihan percakapan sehari-hari untuk 紧张, 冷静, 放松.",
                    newWords = listOf(
                        Word("w58_10", "紧张", "jǐnzhāng", "Gugup / tegang", "Kosakata", "请你冷静一下。", "Qǐng nǐ lěngjìng yíxià.", "Tolong tenanglah sebentar."),
                        Word("w58_11", "冷静", "lěngjìng", "Tenang / kepala dingin", "Kosakata", "明天有考试，我有点儿紧张。", "Míngtiān yǒu kǎoshì, wǒ yǒudiǎnr jǐnzhāng.", "Besok ada ujian, saya sedikit gugup."),
                        Word("w58_12", "放松", "fàngsōng", "Bersantai / rileks", "Kosakata", "明天有考试，我有点儿紧张。", "Míngtiān yǒu kǎoshì, wǒ yǒudiǎnr jǐnzhāng.", "Besok ada ujian, saya sedikit gugup.")
                    ),
                    exercises = bab58Stage4Part1Exercises,
                    exercisesPart1 = bab58Stage4Part1Exercises,
                    exercisesPart2 = bab58Stage4Part2Exercises
                ),
                Lesson(
                    id = "u58_l5",
                    title = "Tekanan, Stres & Sakit Kepala",
                    subtitle = "Kosakata 压, 压力, 头痛",
                    grammarNote = "Latihan percakapan sehari-hari untuk 压, 压力, 头痛.",
                    newWords = listOf(
                        Word("w58_13", "压", "yā", "Menekan / menindih", "Kosakata", "我今天有点儿头痛。", "Wǒ jīntiān yǒudiǎnr tóutòng.", "Hari ini saya sedikit sakit kepala."),
                        Word("w58_14", "压力", "yālì", "Tekanan / stres", "Kosakata", "别把书压在手机上。", "Bié bǎ shū yā zài shǒujīshàng.", "Jangan menindih ponsel dengan buku."),
                        Word("w58_15", "头痛", "tóutòng", "Sakit kepala", "Kosakata", "别把书压在手机上。", "Bié bǎ shū yā zài shǒujīshàng.", "Jangan menindih ponsel dengan buku.")
                    ),
                    exercises = bab58Stage5Part1Exercises,
                    exercisesPart1 = bab58Stage5Part1Exercises,
                    exercisesPart2 = bab58Stage5Part2Exercises
                ),
                Lesson(
                    id = "u58_l6",
                    title = "Kesal, Risau & Penyesalan",
                    subtitle = "Kosakata 烦, 烦恼, 后悔",
                    grammarNote = "Latihan percakapan sehari-hari untuk 烦, 烦恼, 后悔.",
                    newWords = listOf(
                        Word("w58_16", "烦", "fán", "Kesal / jengkel", "Kosakata", "我现在很烦。", "Wǒ xiànzài hěn fán.", "Saya sedang sangat kesal sekarang."),
                        Word("w58_17", "烦恼", "fánnǎo", "Risau / khawatir", "Kosakata", "不要为这事烦恼了。", "Búyào wèi zhèshì fánnǎo le.", "Jangan risau lagi karena hal ini."),
                        Word("w58_18", "后悔", "hòuhuǐ", "Menyesal", "Kosakata", "不要为这事烦恼了。", "Búyào wèi zhèshì fánnǎo le.", "Jangan risau lagi karena hal ini.")
                    ),
                    exercises = bab58Stage6Part1Exercises,
                    exercisesPart1 = bab58Stage6Part1Exercises,
                    exercisesPart2 = bab58Stage6Part2Exercises
                ),
                Lesson(
                    id = "u58_l7",
                    title = "Sedih & Kehilangan",
                    subtitle = "Kosakata 伤心, 失去",
                    grammarNote = "Latihan percakapan sehari-hari untuk 伤心, 失去.",
                    newWords = listOf(
                        Word("w58_19", "伤心", "shāngxīn", "Sedih / patah hati", "Kosakata", "请你不要伤心。", "Qǐng nǐ búyào shāngxīn.", "Tolong jangan bersedih."),
                        Word("w58_20", "失去", "shīqù", "Kehilangan", "Kosakata", "失去朋友让她很伤心。", "Shīqù péngyou ràng tā hěn shāngxīn.", "Kehilangan teman membuatnya sangat sedih.")
                    ),
                    exercises = bab58Stage7Part1Exercises,
                    exercisesPart1 = bab58Stage7Part1Exercises,
                    exercisesPart2 = bab58Stage7Part2Exercises
                )
            )
        ),

        // BAB 59: Karakter Pribadi, Sikap & Watak (性格特质、品德修养与态度)
        UnitCourse(
            id = "unit_59",
            unitNumber = 59,
            title = "Karakter & Sikap Pribadi",
            subtitle = "Kepribadian, kejujuran, kesabaran, ketelitian, disiplin ketat, keberanian, dan percaya diri",
            bannerTitle = "Karakter & Sikap Pribadi",
            emoji = "🌟",
            level = "Level 59 (HSK 4)",
            story = stories.getOrElse(58) { stories.first() },
            nodes = listOf(
                PathNode("u59_n1", "Kepribadian, Watak & Sikap", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u59_l1"),
                PathNode("u59_n2", "Jujur, Tulus & Positif", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u59_l2"),
                PathNode("u59_n3", "Berani & Percaya Diri", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u59_l3"),
                PathNode("u59_n4", "Sabar, Teliti & Saksama", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u59_l4"),
                PathNode("u59_n5", "Kasar, Ceroboh & Malas", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u59_l5"),
                PathNode("u59_n6", "Lamban, Disiplin & Matang", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u59_l6"),
                PathNode("u59_n7", "Sifat Dasar & Akan Segera", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u59_l7"),
                PathNode("u59_n8", "Kuis Cerita Bab 59", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u59_l1"),
                PathNode("u59_n9", "Review & Checkpoint Bab 59", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u59_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u59_l1",
                    title = "Kepribadian, Watak & Sikap",
                    subtitle = "Kosakata 性格, 脾气, 态度",
                    grammarNote = "Latihan percakapan sehari-hari untuk 性格, 脾气, 态度.",
                    newWords = listOf(
                        Word("w59_1", "性格", "xìnggé", "Kepribadian", "Kosakata", "她的性格很好。", "Tā de xìnggé hěn hǎo.", "Kepribadiannya sangat baik."),
                        Word("w59_2", "脾气", "píqi", "Temperamen / watak", "Kosakata", "他的学习态度很认真。", "Tā de xuéxí tàidù hěn rènzhēn.", "Sikap belajarnya sangat serius."),
                        Word("w59_3", "态度", "tàidù", "Sikap", "Kosakata", "他的学习态度很认真。", "Tā de xuéxí tàidù hěn rènzhēn.", "Sikap belajarnya sangat serius.")
                    ),
                    exercises = bab59Stage1Part1Exercises,
                    exercisesPart1 = bab59Stage1Part1Exercises,
                    exercisesPart2 = bab59Stage1Part2Exercises
                ),
                Lesson(
                    id = "u59_l2",
                    title = "Jujur, Tulus & Positif",
                    subtitle = "Kosakata 诚实, 实在, 积极",
                    grammarNote = "Latihan percakapan sehari-hari untuk 诚实, 实在, 积极.",
                    newWords = listOf(
                        Word("w59_4", "诚实", "chéngshí", "Jujur", "Kosakata", "他是诚实的人。", "Tā shì chéngshí de rén.", "Dia adalah orang yang jujur."),
                        Word("w59_5", "实在", "shízài", "Sungguh / jujur", "Kosakata", "学生们上课都非常积极。", "Xuésheng men shàngkè dōu fēicháng jījí.", "Para siswa semuanya sangat aktif di kelas."),
                        Word("w59_6", "积极", "jījí", "Positif / aktif", "Kosakata", "学生们上课都非常积极。", "Xuésheng men shàngkè dōu fēicháng jījí.", "Para siswa semuanya sangat aktif di kelas.")
                    ),
                    exercises = bab59Stage2Part1Exercises,
                    exercisesPart1 = bab59Stage2Part1Exercises,
                    exercisesPart2 = bab59Stage2Part2Exercises
                ),
                Lesson(
                    id = "u59_l3",
                    title = "Berani & Percaya Diri",
                    subtitle = "Kosakata 敢, 勇敢, 自信",
                    grammarNote = "Latihan percakapan sehari-hari untuk 敢, 勇敢, 自信.",
                    newWords = listOf(
                        Word("w59_7", "敢", "gǎn", "Berani", "Kosakata", "你很勇敢！", "Nǐ hěn yǒnggǎn!", "Kamu sangat berani!"),
                        Word("w59_8", "勇敢", "yǒnggǎn", "Berani / gagah", "Kosakata", "她说话的时候非常自信。", "Tā shuōhuà de shíhou fēicháng zìxìn.", "Dia sangat percaya diri saat berbicara."),
                        Word("w59_9", "自信", "zìxìn", "Percaya diri", "Kosakata", "她说话的时候非常自信。", "Tā shuōhuà de shíhou fēicháng zìxìn.", "Dia sangat percaya diri saat berbicara.")
                    ),
                    exercises = bab59Stage3Part1Exercises,
                    exercisesPart1 = bab59Stage3Part1Exercises,
                    exercisesPart2 = bab59Stage3Part2Exercises
                ),
                Lesson(
                    id = "u59_l4",
                    title = "Sabar, Teliti & Saksama",
                    subtitle = "Kosakata 耐心, 细心, 仔细",
                    grammarNote = "Latihan percakapan sehari-hari untuk 耐心, 细心, 仔细.",
                    newWords = listOf(
                        Word("w59_10", "耐心", "nàixīn", "Sabar", "Kosakata", "请你仔细看。", "Qǐng nǐ zǐxì kàn.", "Tolong lihat dengan saksama."),
                        Word("w59_11", "细心", "xìxīn", "Teliti / cermat", "Kosakata", "她做事一直非常细心。", "Tā zuòshì yìzhí fēicháng xìxīn.", "Dia selalu sangat teliti dalam bekerja."),
                        Word("w59_12", "仔细", "zǐxì", "Saksama / teliti", "Kosakata", "她做事一直非常细心。", "Tā zuòshì yìzhí fēicháng xìxīn.", "Dia selalu sangat teliti dalam bekerja.")
                    ),
                    exercises = bab59Stage4Part1Exercises,
                    exercisesPart1 = bab59Stage4Part1Exercises,
                    exercisesPart2 = bab59Stage4Part2Exercises
                ),
                Lesson(
                    id = "u59_l5",
                    title = "Kasar, Ceroboh & Malas",
                    subtitle = "Kosakata 粗, 粗心, 懒",
                    grammarNote = "Latihan percakapan sehari-hari untuk 粗, 粗心, 懒.",
                    newWords = listOf(
                        Word("w59_13", "粗", "cū", "Tebal / kasar", "Kosakata", "我太粗心了。", "Wǒ tài cūxīn le.", "Saya terlalu ceroboh."),
                        Word("w59_14", "粗心", "cūxīn", "Ceroboh", "Kosakata", "小猫很懒，喜欢睡觉。", "Xiǎo māo hěn lǎn, xǐhuan shuìjiào.", "Kucing kecil itu sangat malas, suka tidur."),
                        Word("w59_15", "懒", "lǎn", "Malas", "Kosakata", "小猫很懒，喜欢睡觉。", "Xiǎo māo hěn lǎn, xǐhuan shuìjiào.", "Kucing kecil itu sangat malas, suka tidur.")
                    ),
                    exercises = bab59Stage5Part1Exercises,
                    exercisesPart1 = bab59Stage5Part1Exercises,
                    exercisesPart2 = bab59Stage5Part2Exercises
                ),
                Lesson(
                    id = "u59_l6",
                    title = "Lamban, Disiplin & Matang",
                    subtitle = "Kosakata 笨, 严格, 熟",
                    grammarNote = "Latihan percakapan sehari-hari untuk 笨, 严格, 熟.",
                    newWords = listOf(
                        Word("w59_16", "笨", "bèn", "Kurang cerdas / lamban", "Kosakata", "菜已经熟了。", "Cài yǐjīng shú le.", "Masakannya sudah matang."),
                        Word("w59_17", "严格", "yángé", "Ketat / disiplin", "Kosakata", "老师对学生非常严格。", "Lǎoshī duì xuésheng fēicháng yángé.", "Guru sangat disiplin terhadap muridnya."),
                        Word("w59_18", "熟", "shú/shóu", "Matang / akrab", "Kosakata", "老师对学生非常严格。", "Lǎoshī duì xuésheng fēicháng yángé.", "Guru sangat disiplin terhadap muridnya.")
                    ),
                    exercises = bab59Stage6Part1Exercises,
                    exercisesPart1 = bab59Stage6Part1Exercises,
                    exercisesPart2 = bab59Stage6Part2Exercises
                ),
                Lesson(
                    id = "u59_l7",
                    title = "Sifat Dasar & Akan Segera",
                    subtitle = "Kosakata 性, 将要",
                    grammarNote = "Latihan percakapan sehari-hari untuk 性, 将要.",
                    newWords = listOf(
                        Word("w59_19", "性", "xìng", "Sifat / kualitas (-itas)", "Kosakata", "火车将要开了。", "Huǒchē jiāngyào kāi le.", "Kereta akan segera berangkat."),
                        Word("w59_20", "将要", "jiāngyào", "Akan segera", "Kosakata", "新一年将要开始了。", "Xīn yìnián jiāngyào kāishǐ le.", "Tahun baru akan segera dimulai.")
                    ),
                    exercises = bab59Stage7Part1Exercises,
                    exercisesPart1 = bab59Stage7Part1Exercises,
                    exercisesPart2 = bab59Stage7Part2Exercises
                )
            )
        ),

        // BAB 60: Komunikasi, Diskusi & Ekspresi Pendapat (沟通对话、观点表达与交流)
        UnitCourse(
            id = "unit_60",
            unitNumber = 60,
            title = "Komunikasi & Diskusi",
            subtitle = "Menyampaikan argumen, memuji, menyarankan, menerima, menolak, dan merespons pendapat",
            bannerTitle = "Komunikasi & Diskusi",
            emoji = "💬",
            level = "Level 60 (HSK 4)",
            story = stories.getOrElse(59) { stories.first() },
            nodes = listOf(
                PathNode("u60_n1", "Berbincang & Berdiskusi", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u60_l1"),
                PathNode("u60_n2", "Mengajukan & Poin Utama", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u60_l2"),
                PathNode("u60_n3", "Menyatakan & Menjelaskan", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u60_l3"),
                PathNode("u60_n4", "Menjawab & Membalas", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u60_l4"),
                PathNode("u60_n5", "Saran, Menerima & Menolak", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u60_l5"),
                PathNode("u60_n6", "Berjanji, Memuji & Mengkritik", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u60_l6"),
                PathNode("u60_n7", "Sebaliknya & Lelucon", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u60_l7"),
                PathNode("u60_n8", "Kuis Cerita Bab 60", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u60_l1"),
                PathNode("u60_n9", "Review & Checkpoint Bab 60", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u60_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u60_l1",
                    title = "Berbincang & Berdiskusi",
                    subtitle = "Kosakata 谈, 讨论, 意见",
                    grammarNote = "Latihan percakapan sehari-hari untuk 谈, 讨论, 意见.",
                    newWords = listOf(
                        Word("w60_1", "谈", "tán", "Berbincang", "Kosakata", "我们谈一谈。", "Wǒmen tán yì tán.", "Mari kita berbincang sebentar."),
                        Word("w60_2", "讨论", "tǎolùn", "Berdiskusi", "Kosakata", "你对这事有意见吗？", "Nǐ duì zhèshì yǒu yìjiàn ma?", "Apakah kamu punya pendapat tentang hal ini?"),
                        Word("w60_3", "意见", "yìjiàn", "Pendapat / masukan", "Kosakata", "你对这事有意见吗？", "Nǐ duì zhèshì yǒu yìjiàn ma?", "Apakah kamu punya pendapat tentang hal ini?")
                    ),
                    exercises = bab60Stage1Part1Exercises,
                    exercisesPart1 = bab60Stage1Part1Exercises,
                    exercisesPart2 = bab60Stage1Part2Exercises
                ),
                Lesson(
                    id = "u60_l2",
                    title = "Mengajukan & Poin Utama",
                    subtitle = "Kosakata 提, 提到, 重点",
                    grammarNote = "Latihan percakapan sehari-hari untuk 提, 提到, 重点.",
                    newWords = listOf(
                        Word("w60_4", "提", "tí", "Mengajukan / menjinjing", "Kosakata", "这是重点。", "Zhè shì zhòngdiǎn.", "Ini adalah poin utamanya."),
                        Word("w60_5", "提到", "tídào", "Menyebutkan", "Kosakata", "老师刚才提到你的名字。", "Lǎoshī gāngcái tídào nǐ de míngzi.", "Guru barusan menyebutkan namamu."),
                        Word("w60_6", "重点", "zhòngdiǎn", "Poin kunci / fokus", "Kosakata", "老师刚才提到你的名字。", "Lǎoshī gāngcái tídào nǐ de míngzi.", "Guru barusan menyebutkan namamu.")
                    ),
                    exercises = bab60Stage2Part1Exercises,
                    exercisesPart1 = bab60Stage2Part1Exercises,
                    exercisesPart2 = bab60Stage2Part2Exercises
                ),
                Lesson(
                    id = "u60_l3",
                    title = "Menyatakan & Menjelaskan",
                    subtitle = "Kosakata 表示, 解释, 说明",
                    grammarNote = "Latihan percakapan sehari-hari untuk 表示, 解释, 说明.",
                    newWords = listOf(
                        Word("w60_7", "表示", "biǎoshì", "Menyatakan", "Kosakata", "请你解释一下。", "Qǐng nǐ jiěshì yíxià.", "Tolong jelaskan sebentar."),
                        Word("w60_8", "解释", "jiěshì", "Menjelaskan", "Kosakata", "老师给我们解释这个词。", "Lǎoshī gěi wǒmen jiěshì zhège cí.", "Guru menjelaskan kata ini kepada kami."),
                        Word("w60_9", "说明", "shuōmíng", "Menjelaskan / petunjuk", "Kosakata", "老师给我们解释这个词。", "Lǎoshī gěi wǒmen jiěshì zhège cí.", "Guru menjelaskan kata ini kepada kami.")
                    ),
                    exercises = bab60Stage3Part1Exercises,
                    exercisesPart1 = bab60Stage3Part1Exercises,
                    exercisesPart2 = bab60Stage3Part2Exercises
                ),
                Lesson(
                    id = "u60_l4",
                    title = "Menjawab & Membalas",
                    subtitle = "Kosakata 答, 答案, 回复",
                    grammarNote = "Latihan percakapan sehari-hari untuk 答, 答案, 回复.",
                    newWords = listOf(
                        Word("w60_10", "答", "dá", "Menjawab", "Kosakata", "你答对了！", "Nǐ dá duì le!", "Jawabanmu benar!"),
                        Word("w60_11", "答案", "dá'àn", "Jawaban / solusi", "Kosakata", "这个问题的答案是什么？", "Zhège wèntí de dá'àn shì shénme?", "Apa jawaban dari pertanyaan ini?"),
                        Word("w60_12", "回复", "huífù", "Membalas", "Kosakata", "这个问题的答案是什么？", "Zhège wèntí de dá'àn shì shénme?", "Apa jawaban dari pertanyaan ini?")
                    ),
                    exercises = bab60Stage4Part1Exercises,
                    exercisesPart1 = bab60Stage4Part1Exercises,
                    exercisesPart2 = bab60Stage4Part2Exercises
                ),
                Lesson(
                    id = "u60_l5",
                    title = "Saran, Menerima & Menolak",
                    subtitle = "Kosakata 建议, 接受, 拒绝",
                    grammarNote = "Latihan percakapan sehari-hari untuk 建议, 接受, 拒绝.",
                    newWords = listOf(
                        Word("w60_13", "建议", "jiànyì", "Saran / menyarankan", "Kosakata", "我接受你的建议。", "Wǒ jiēshòu nǐ de jiànyì.", "Saya menerima saranmu."),
                        Word("w60_14", "接受", "jiēshòu", "Menerima", "Kosakata", "我建议我们明天早点儿出发。", "Wǒ jiànyì wǒmen míngtiān zǎodiǎnr chūfā.", "Saya menyarankan kita berangkat lebih awal besok."),
                        Word("w60_15", "拒绝", "jùjué", "Menolak", "Kosakata", "我建议我们明天早点儿出发。", "Wǒ jiànyì wǒmen míngtiān zǎodiǎnr chūfā.", "Saya menyarankan kita berangkat lebih awal besok.")
                    ),
                    exercises = bab60Stage5Part1Exercises,
                    exercisesPart1 = bab60Stage5Part1Exercises,
                    exercisesPart2 = bab60Stage5Part2Exercises
                ),
                Lesson(
                    id = "u60_l6",
                    title = "Berjanji, Memuji & Mengkritik",
                    subtitle = "Kosakata 答应, 表扬, 批评",
                    grammarNote = "Latihan percakapan sehari-hari untuk 答应, 表扬, 批评.",
                    newWords = listOf(
                        Word("w60_16", "答应", "dāying", "Menyetujui / berjanji", "Kosakata", "老师表扬了我。", "Lǎoshī biǎoyáng le wǒ.", "Guru memuji saya."),
                        Word("w60_17", "表扬", "biǎoyáng", "Memuji", "Kosakata", "他迟到，老师批评了他。", "Tā chídào, lǎoshī pīpíng le tā.", "Dia terlambat, guru mengkritiknya."),
                        Word("w60_18", "批评", "pīpíng", "Mengkritik", "Kosakata", "他迟到，老师批评了他。", "Tā chídào, lǎoshī pīpíng le tā.", "Dia terlambat, guru mengkritiknya.")
                    ),
                    exercises = bab60Stage6Part1Exercises,
                    exercisesPart1 = bab60Stage6Part1Exercises,
                    exercisesPart2 = bab60Stage6Part2Exercises
                ),
                Lesson(
                    id = "u60_l7",
                    title = "Sebaliknya & Lelucon",
                    subtitle = "Kosakata 相反, 笑话",
                    grammarNote = "Latihan percakapan sehari-hari untuk 相反, 笑话.",
                    newWords = listOf(
                        Word("w60_19", "相反", "xiāngfǎn", "Sebaliknya / berlawanan", "Kosakata", "这个笑话很好玩。", "Zhège xiàohua hěn hǎowán.", "Lelucon ini sangat lucu."),
                        Word("w60_20", "笑话", "xiàohua", "Lelucon / candaan", "Kosakata", "他喜欢给朋友讲笑话。", "Tā xǐhuan gěi péngyou jiǎng xiàohua.", "Dia suka menceritakan lelucon kepada teman-teman.")
                    ),
                    exercises = bab60Stage7Part1Exercises,
                    exercisesPart1 = bab60Stage7Part1Exercises,
                    exercisesPart2 = bab60Stage7Part2Exercises
                )
            )
        ),

        // BAB 61: Kehidupan Kampus, Jurusan & Gelar (校园生活、专业选择与学位)
        UnitCourse(
            id = "unit_61",
            unitNumber = 61,
            title = "Kampus, Jurusan & Gelar",
            subtitle = "Perkuliahan, pemilihan jurusan, fakultas, beasiswa, wisuda, dan jenjang pascasarjana",
            bannerTitle = "Kampus, Jurusan & Gelar",
            emoji = "🎓",
            level = "Level 61 (HSK 4)",
            story = stories.getOrElse(60) { stories.first() },
            nodes = listOf(
                PathNode("u61_n1", "Pendaftaran & Masuk Kuliah", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u61_l1"),
                PathNode("u61_n2", "Fakultas, Jurusan & Dekan", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u61_l2"),
                PathNode("u61_n3", "Profesor, Guru-Murid & Kelas", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u61_l3"),
                PathNode("u61_n4", "Pendidikan & Pengajaran", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u61_l4"),
                PathNode("u61_n5", "Beasiswa & Pascasarjana", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u61_l5"),
                PathNode("u61_n6", "Doktor & Kelulusan", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u61_l6"),
                PathNode("u61_n7", "Periode & Akhir Semester", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u61_l7"),
                PathNode("u61_n8", "Kuis Cerita Bab 61", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u61_l1"),
                PathNode("u61_n9", "Review & Checkpoint Bab 61", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u61_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u61_l1",
                    title = "Pendaftaran & Masuk Kuliah",
                    subtitle = "Kosakata 报名, 入学, 身份证",
                    grammarNote = "Latihan percakapan sehari-hari untuk 报名, 入学, 身份证.",
                    newWords = listOf(
                        Word("w61_1", "报名", "bàomíng", "Mendaftar", "Kosakata", "我今天去报名。", "Wǒ jīntiān qù bàomíng.", "Hari ini saya pergi mendaftar."),
                        Word("w61_2", "入学", "rùxué", "Masuk sekolah / kuliah", "Kosakata", "弟弟九月就要入学了。", "Dìdi jiǔyuè jiù yào rùxué le.", "Adik laki-laki akan masuk sekolah bulan September."),
                        Word("w61_3", "身份证", "shēnfènzhèng", "Kartu identitas", "Kosakata", "弟弟九月就要入学了。", "Dìdi jiǔyuè jiù yào rùxué le.", "Adik laki-laki akan masuk sekolah bulan September.")
                    ),
                    exercises = bab61Stage1Part1Exercises,
                    exercisesPart1 = bab61Stage1Part1Exercises,
                    exercisesPart2 = bab61Stage1Part2Exercises
                ),
                Lesson(
                    id = "u61_l2",
                    title = "Fakultas, Jurusan & Dekan",
                    subtitle = "Kosakata 学院, 专业, 院长",
                    grammarNote = "Latihan percakapan sehari-hari untuk 学院, 专业, 院长.",
                    newWords = listOf(
                        Word("w61_4", "学院", "xuéyuàn", "Fakultas / akademi", "Kosakata", "你学什么专业？", "Nǐ xué shénme zhuānyè?", "Kamu belajar jurusan apa?"),
                        Word("w61_5", "专业", "zhuānyè", "Jurusan / profesional", "Kosakata", "我在语言学院学习汉语。", "Wǒ zài yǔyán xuéyuàn xuéxí Hànyǔ.", "Saya belajar bahasa Mandarin di fakultas bahasa."),
                        Word("w61_6", "院长", "yuànzhǎng", "Dekan", "Kosakata", "我在语言学院学习汉语。", "Wǒ zài yǔyán xuéyuàn xuéxí Hànyǔ.", "Saya belajar bahasa Mandarin di fakultas bahasa.")
                    ),
                    exercises = bab61Stage2Part1Exercises,
                    exercisesPart1 = bab61Stage2Part1Exercises,
                    exercisesPart2 = bab61Stage2Part2Exercises
                ),
                Lesson(
                    id = "u61_l3",
                    title = "Profesor, Guru-Murid & Kelas",
                    subtitle = "Kosakata 教授, 师生, 课堂",
                    grammarNote = "Latihan percakapan sehari-hari untuk 教授, 师生, 课堂.",
                    newWords = listOf(
                        Word("w61_7", "教授", "jiàoshòu", "Profesor", "Kosakata", "李教授很有名。", "Lǐ jiàoshòu hěn yǒumíng.", "Profesor Li sangat terkenal."),
                        Word("w61_8", "师生", "shīshēng", "Guru dan murid", "Kosakata", "学校的师生关系很好。", "Xuéxiào de shīshēng guānxi hěn hǎo.", "Hubungan guru dan murid di sekolah sangat baik."),
                        Word("w61_9", "课堂", "kètáng", "Ruang kelas", "Kosakata", "学校的师生关系很好。", "Xuéxiào de shīshēng guānxi hěn hǎo.", "Hubungan guru dan murid di sekolah sangat baik.")
                    ),
                    exercises = bab61Stage3Part1Exercises,
                    exercisesPart1 = bab61Stage3Part1Exercises,
                    exercisesPart2 = bab61Stage3Part2Exercises
                ),
                Lesson(
                    id = "u61_l4",
                    title = "Pendidikan & Pengajaran",
                    subtitle = "Kosakata 教育, 教学, 多数",
                    grammarNote = "Latihan percakapan sehari-hari untuk 教育, 教学, 多数.",
                    newWords = listOf(
                        Word("w61_10", "教育", "jiàoyù", "Pendidikan", "Kosakata", "教育非常重要。", "Jiàoyù fēicháng zhòngyào.", "Pendidikan sangat penting."),
                        Word("w61_11", "教学", "jiàoxué", "Pengajaran", "Kosakata", "这个学校的教学很好。", "Zhège xuéxiào de jiàoxué hěn hǎo.", "Pengajaran di sekolah ini sangat baik."),
                        Word("w61_12", "多数", "duōshù", "Mayoritas", "Kosakata", "这个学校的教学很好。", "Zhège xuéxiào de jiàoxué hěn hǎo.", "Pengajaran di sekolah ini sangat baik.")
                    ),
                    exercises = bab61Stage4Part1Exercises,
                    exercisesPart1 = bab61Stage4Part1Exercises,
                    exercisesPart2 = bab61Stage4Part2Exercises
                ),
                Lesson(
                    id = "u61_l5",
                    title = "Beasiswa & Pascasarjana",
                    subtitle = "Kosakata 申请, 奖学金, 研究生",
                    grammarNote = "Latihan percakapan sehari-hari untuk 申请, 奖学金, 研究生.",
                    newWords = listOf(
                        Word("w61_13", "申请", "shēnqǐng", "Mengajukan / melamar", "Kosakata", "我想申请奖学金。", "Wǒ xiǎng shēnqǐng jiǎngxuéjīn.", "Saya ingin mengajukan beasiswa."),
                        Word("w61_14", "奖学金", "jiǎngxuéjīn", "Beasiswa", "Kosakata", "她努力学习，得到了奖学金。", "Tā nǔlì xuéxí, dédào le jiǎngxuéjīn.", "Dia belajar giat dan mendapatkan beasiswa."),
                        Word("w61_15", "研究生", "yánjiūshēng", "Mahasiswa pascasarjana", "Kosakata", "她努力学习，得到了奖学金。", "Tā nǔlì xuéxí, dédào le jiǎngxuéjīn.", "Dia belajar giat dan mendapatkan beasiswa.")
                    ),
                    exercises = bab61Stage5Part1Exercises,
                    exercisesPart1 = bab61Stage5Part1Exercises,
                    exercisesPart2 = bab61Stage5Part2Exercises
                ),
                Lesson(
                    id = "u61_l6",
                    title = "Doktor & Kelulusan",
                    subtitle = "Kosakata 博士, 毕业, 毕业生",
                    grammarNote = "Latihan percakapan sehari-hari untuk 博士, 毕业, 毕业生.",
                    newWords = listOf(
                        Word("w61_16", "博士", "bóshì", "Doktor (S3)", "Kosakata", "我明年大学毕业。", "Wǒ míngnián dàxué bìyè.", "Tahun depan saya lulus kuliah."),
                        Word("w61_17", "毕业", "bìyè", "Lulus kuliah", "Kosakata", "今年有很多大学毕业生。", "Jīnnián yǒu hěnduō dàxué bìyèshēng.", "Tahun ini ada banyak lulusan universitas."),
                        Word("w61_18", "毕业生", "bìyèshēng", "Lulusan / wisudawan", "Kosakata", "今年有很多大学毕业生。", "Jīnnián yǒu hěnduō dàxué bìyèshēng.", "Tahun ini ada banyak lulusan universitas.")
                    ),
                    exercises = bab61Stage6Part1Exercises,
                    exercisesPart1 = bab61Stage6Part1Exercises,
                    exercisesPart2 = bab61Stage6Part2Exercises
                ),
                Lesson(
                    id = "u61_l7",
                    title = "Periode & Akhir Semester",
                    subtitle = "Kosakata 期, 期末",
                    grammarNote = "Latihan percakapan sehari-hari untuk 期, 期末.",
                    newWords = listOf(
                        Word("w61_19", "期", "qī", "Periode / edisi", "Kosakata", "期末快到了。", "Qīmò kuài dào le.", "Akhir semester segera tiba."),
                        Word("w61_20", "期末", "qīmò", "Akhir semester", "Kosakata", "期末考试前，大家很忙。", "Qīmò kǎoshì qián, dàjiā hěn máng.", "Sebelum ujian akhir semester, semua orang sangat sibuk.")
                    ),
                    exercises = bab61Stage7Part1Exercises,
                    exercisesPart1 = bab61Stage7Part1Exercises,
                    exercisesPart2 = bab61Stage7Part2Exercises
                )
            )
        ),

        // BAB 62: Penelitian, Ujian & Prestasi Belajar (学术研究、考试评估与学业)
        UnitCourse(
            id = "unit_62",
            unitNumber = 62,
            title = "Penelitian, Ujian & Prestasi",
            subtitle = "Pendaftaran ujian, hafalan, riset ilmiah, nilai akademik, belajar mandiri, dan bukti kompetensi",
            bannerTitle = "Penelitian, Ujian & Prestasi",
            emoji = "📝",
            level = "Level 62 (HSK 4)",
            story = stories.getOrElse(61) { stories.first() },
            nodes = listOf(
                PathNode("u62_n1", "Belajar Mandiri & Metode", Color(0xFF00BFA5), NodeIconType.CAP, isCompleted = false, lessonId = "u62_l1"),
                PathNode("u62_n2", "Mendaftar & Ujian Tertulis", Color(0xFF00BFA5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u62_l2"),
                PathNode("u62_n3", "Soal, Nilai & Kelulusan", Color(0xFF00BFA5), NodeIconType.CAP, isCompleted = false, lessonId = "u62_l3"),
                PathNode("u62_n4", "Mencapai Target & Bukti", Color(0xFF00BFA5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u62_l4"),
                PathNode("u62_n5", "Penelitian, Survei & Pendekatan", Color(0xFF00BFA5), NodeIconType.CAP, isCompleted = false, lessonId = "u62_l5"),
                PathNode("u62_n6", "Apapun Kondisinya & Memikul", Color(0xFF00BFA5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u62_l6"),
                PathNode("u62_n7", "Melintas & Sekalian", Color(0xFF00BFA5), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u62_l7"),
                PathNode("u62_n8", "Kuis Cerita Bab 62", Color(0xFF00BFA5), NodeIconType.BOOK, isCompleted = false, lessonId = "u62_l1"),
                PathNode("u62_n9", "Review & Checkpoint Bab 62", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u62_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u62_l1",
                    title = "Belajar Mandiri & Metode",
                    subtitle = "Kosakata 预习, 自习, 方式",
                    grammarNote = "Latihan percakapan sehari-hari untuk 预习, 自习, 方式.",
                    newWords = listOf(
                        Word("w62_1", "预习", "yùxí", "Mempelajari lebih dulu", "Kosakata", "我去教室自习。", "Wǒ qù jiàoshì zìxí.", "Saya pergi ke kelas untuk belajar mandiri."),
                        Word("w62_2", "自习", "zìxí", "Belajar mandiri", "Kosakata", "大家的学习方式不一样。", "Dàjiā de xuéxí fāngshì bù yíyàng.", "Cara belajar setiap orang berbeda-beda."),
                        Word("w62_3", "方式", "fāngshì", "Cara / metode", "Kosakata", "大家的学习方式不一样。", "Dàjiā de xuéxí fāngshì bù yíyàng.", "Cara belajar setiap orang berbeda-beda.")
                    ),
                    exercises = bab62Stage1Part1Exercises,
                    exercisesPart1 = bab62Stage1Part1Exercises,
                    exercisesPart2 = bab62Stage1Part2Exercises
                ),
                Lesson(
                    id = "u62_l2",
                    title = "Mendaftar & Ujian Tertulis",
                    subtitle = "Kosakata 报考, 高考, 笔试",
                    grammarNote = "Latihan percakapan sehari-hari untuk 报考, 高考, 笔试.",
                    newWords = listOf(
                        Word("w62_4", "报考", "bàokǎo", "Mendaftar ujian", "Kosakata", "明天有笔试。", "Míngtiān yǒu bǐshì.", "Besok ada ujian tertulis."),
                        Word("w62_5", "高考", "gāokǎo", "Ujian masuk universitas", "Kosakata", "他想报考北京的大学。", "Tā xiǎng bàokǎo Běijīng de dàxué.", "Dia ingin mendaftar ujian universitas di Beijing."),
                        Word("w62_6", "笔试", "bǐshì", "Ujian tertulis", "Kosakata", "他想报考北京的大学。", "Tā xiǎng bàokǎo Běijīng de dàxué.", "Dia ingin mendaftar ujian universitas di Beijing.")
                    ),
                    exercises = bab62Stage2Part1Exercises,
                    exercisesPart1 = bab62Stage2Part1Exercises,
                    exercisesPart2 = bab62Stage2Part2Exercises
                ),
                Lesson(
                    id = "u62_l3",
                    title = "Soal, Nilai & Kelulusan",
                    subtitle = "Kosakata 试题, 分数, 通过",
                    grammarNote = "Latihan percakapan sehari-hari untuk 试题, 分数, 通过.",
                    newWords = listOf(
                        Word("w62_7", "试题", "shìtí", "Soal ujian", "Kosakata", "我通过考试了！", "Wǒ tōngguò kǎoshì le!", "Saya lulus ujian!"),
                        Word("w62_8", "分数", "fēnshù", "Nilai / skor", "Kosakata", "这次考试试题不太难。", "Zhècì kǎoshì shìtí bú tài nán.", "Soal ujian kali ini tidak terlalu sulit."),
                        Word("w62_9", "通过", "tōngguò", "Lulus / melalui", "Kosakata", "这次考试试题不太难。", "Zhècì kǎoshì shìtí bú tài nán.", "Soal ujian kali ini tidak terlalu sulit.")
                    ),
                    exercises = bab62Stage3Part1Exercises,
                    exercisesPart1 = bab62Stage3Part1Exercises,
                    exercisesPart2 = bab62Stage3Part2Exercises
                ),
                Lesson(
                    id = "u62_l4",
                    title = "Mencapai Target & Bukti",
                    subtitle = "Kosakata 达到, 证明, 证",
                    grammarNote = "Latihan percakapan sehari-hari untuk 达到, 证明, 证.",
                    newWords = listOf(
                        Word("w62_10", "达到", "dádào", "Mencapai", "Kosakata", "请出示学生证。", "Qǐng chūshì xuésheng zhèng.", "Tolong tunjukkan kartu pelajar."),
                        Word("w62_11", "证明", "zhèngmíng", "Membuktikan / bukti", "Kosakata", "他终于达到自己的目标。", "Tā zhōngyú dádào zìjǐ de mùbiāo.", "Dia akhirnya mencapai targetnya sendiri."),
                        Word("w62_12", "证", "zhèng", "Kartu / sertifikat", "Kosakata", "他终于达到自己的目标。", "Tā zhōngyú dádào zìjǐ de mùbiāo.", "Dia akhirnya mencapai targetnya sendiri.")
                    ),
                    exercises = bab62Stage4Part1Exercises,
                    exercisesPart1 = bab62Stage4Part1Exercises,
                    exercisesPart2 = bab62Stage4Part2Exercises
                ),
                Lesson(
                    id = "u62_l5",
                    title = "Penelitian, Survei & Pendekatan",
                    subtitle = "Kosakata 研究, 调查, 做法",
                    grammarNote = "Latihan percakapan sehari-hari untuk 研究, 调查, 做法.",
                    newWords = listOf(
                        Word("w62_13", "研究", "yánjiū", "Meneliti / penelitian", "Kosakata", "我们一起研究一下。", "Wǒmen yìqǐ yánjiū yíxià.", "Mari kita teliti bersama sebentar."),
                        Word("w62_14", "调查", "diàochá", "Survei / penyelidikan", "Kosakata", "老师让我们做小调查。", "Lǎoshī ràng wǒmen zuò xiǎo diàochá.", "Guru meminta kami melakukan survei kecil."),
                        Word("w62_15", "做法", "zuòfǎ", "Cara / pendekatan", "Kosakata", "老师让我们做小调查。", "Lǎoshī ràng wǒmen zuò xiǎo diàochá.", "Guru meminta kami melakukan survei kecil.")
                    ),
                    exercises = bab62Stage5Part1Exercises,
                    exercisesPart1 = bab62Stage5Part1Exercises,
                    exercisesPart2 = bab62Stage5Part2Exercises
                ),
                Lesson(
                    id = "u62_l6",
                    title = "Apapun Kondisinya & Memikul",
                    subtitle = "Kosakata 无论, 不论, 背",
                    grammarNote = "Latihan percakapan sehari-hari untuk 无论, 不论, 背.",
                    newWords = listOf(
                        Word("w62_16", "无论", "wúlùn", "Apapun / bagaimanapun", "Kosakata", "他背着书包。", "Tā bēi zhe shūbāo.", "Dia menggendong tas sekolah."),
                        Word("w62_17", "不论", "búlùn", "Tidak peduli / apapun", "Kosakata", "不论天气怎么样，我都去。", "Búlùn tiānqì zěnmeyàng, wǒ dōu qù.", "Bagaimanapun cuacanya, saya tetap pergi."),
                        Word("w62_18", "背", "bēi", "Menggendong / memikul", "Kosakata", "不论天气怎么样，我都去。", "Búlùn tiānqì zěnmeyàng, wǒ dōu qù.", "Bagaimanapun cuacanya, saya tetap pergi.")
                    ),
                    exercises = bab62Stage6Part1Exercises,
                    exercisesPart1 = bab62Stage6Part1Exercises,
                    exercisesPart2 = bab62Stage6Part2Exercises
                ),
                Lesson(
                    id = "u62_l7",
                    title = "Melintas & Sekalian",
                    subtitle = "Kosakata 路过, 顺便",
                    grammarNote = "Latihan percakapan sehari-hari untuk 路过, 顺便.",
                    newWords = listOf(
                        Word("w62_19", "路过", "lùguò", "Melintas / lewat", "Kosakata", "我每天路过这里。", "Wǒ měitiān lùguò zhèlǐ.", "Saya melewati tempat ini setiap hari."),
                        Word("w62_20", "顺便", "shùnbiàn", "Sekalian / mumpung", "Kosakata", "我路过书店，顺便买书。", "Wǒ lùguò shūdiàn, shùnbiàn mǎi shū.", "Saya lewat toko buku, sekalian membeli buku.")
                    ),
                    exercises = bab62Stage7Part1Exercises,
                    exercisesPart1 = bab62Stage7Part1Exercises,
                    exercisesPart2 = bab62Stage7Part2Exercises
                )
            )
        ),

        // BAB 63: Membaca, Menulis & Literasi Bahasa (阅读写作、文字表达与语言)
        UnitCourse(
            id = "unit_63",
            unitNumber = 63,
            title = "Membaca, Menulis & Literasi",
            subtitle = "Kosakata literasi, penerjemahan, buku harian, struktur artikel, tata bahasa, dan kepenulisan",
            bannerTitle = "Membaca, Menulis & Literasi",
            emoji = "✍️",
            level = "Level 63 (HSK 4)",
            story = stories.getOrElse(62) { stories.first() },
            nodes = listOf(
                PathNode("u63_n1", "Aksara, Kata & Tata Bahasa", Color(0xFFAB47BC), NodeIconType.CAP, isCompleted = false, lessonId = "u63_l1"),
                PathNode("u63_n2", "Bahasa Lisan, Terjemahan & Baca", Color(0xFFAB47BC), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u63_l2"),
                PathNode("u63_n3", "Artikel, Isi & Karangan", Color(0xFFAB47BC), NodeIconType.CAP, isCompleted = false, lessonId = "u63_l3"),
                PathNode("u63_n4", "Penulis & Pelaku Karya", Color(0xFFAB47BC), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u63_l4"),
                PathNode("u63_n5", "Buku Harian, Tanggal & Hari", Color(0xFFAB47BC), NodeIconType.CAP, isCompleted = false, lessonId = "u63_l5"),
                PathNode("u63_n6", "Balas Surat, Formulir & Web", Color(0xFFAB47BC), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u63_l6"),
                PathNode("u63_n7", "Orang Tua & Satuan Berat", Color(0xFFAB47BC), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u63_l7"),
                PathNode("u63_n8", "Kuis Cerita Bab 63", Color(0xFFAB47BC), NodeIconType.BOOK, isCompleted = false, lessonId = "u63_l1"),
                PathNode("u63_n9", "Review & Checkpoint Bab 63", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u63_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u63_l1",
                    title = "Aksara, Kata & Tata Bahasa",
                    subtitle = "Kosakata 文字, 词语, 语法",
                    grammarNote = "Latihan percakapan sehari-hari untuk 文字, 词语, 语法.",
                    newWords = listOf(
                        Word("w63_1", "文字", "wénzì", "Aksara / tulisan", "Kosakata", "汉语语法不太难。", "Hànyǔ yǔfǎ bú tài nán.", "Tata bahasa Mandarin tidak terlalu sulit."),
                        Word("w63_2", "词语", "cíyǔ", "Kata / frasa", "Kosakata", "汉字是非常有意思的文字。", "Hànzì shì fēicháng yǒuyìsi de wénzì.", "Hanzi adalah aksara yang sangat menarik."),
                        Word("w63_3", "语法", "yǔfǎ", "Tata bahasa", "Kosakata", "汉字是非常有意思的文字。", "Hànzì shì fēicháng yǒuyìsi de wénzì.", "Hanzi adalah aksara yang sangat menarik.")
                    ),
                    exercises = bab63Stage1Part1Exercises,
                    exercisesPart1 = bab63Stage1Part1Exercises,
                    exercisesPart2 = bab63Stage1Part2Exercises
                ),
                Lesson(
                    id = "u63_l2",
                    title = "Bahasa Lisan, Terjemahan & Baca",
                    subtitle = "Kosakata 口语, 翻译, 阅读",
                    grammarNote = "Latihan percakapan sehari-hari untuk 口语, 翻译, 阅读.",
                    newWords = listOf(
                        Word("w63_4", "口语", "kǒuyǔ", "Bahasa lisan", "Kosakata", "她的口语很好。", "Tā de kǒuyǔ hěn hǎo.", "Bahasa lisannya sangat bagus."),
                        Word("w63_5", "翻译", "fānyì", "Menerjemahkan / terjemahan", "Kosakata", "请把这句话翻译成汉语。", "Qǐng bǎ zhèjùhuà fānyì chéng Hànyǔ.", "Tolong terjemahkan kalimat ini ke bahasa Mandarin."),
                        Word("w63_6", "阅读", "yuèdú", "Membaca", "Kosakata", "请把这句话翻译成汉语。", "Qǐng bǎ zhèjùhuà fānyì chéng Hànyǔ.", "Tolong terjemahkan kalimat ini ke bahasa Mandarin.")
                    ),
                    exercises = bab63Stage2Part1Exercises,
                    exercisesPart1 = bab63Stage2Part1Exercises,
                    exercisesPart2 = bab63Stage2Part2Exercises
                ),
                Lesson(
                    id = "u63_l3",
                    title = "Artikel, Isi & Karangan",
                    subtitle = "Kosakata 文章, 内容, 作文",
                    grammarNote = "Latihan percakapan sehari-hari untuk 文章, 内容, 作文.",
                    newWords = listOf(
                        Word("w63_7", "文章", "wénzhāng", "Artikel / esai", "Kosakata", "这篇文章很短。", "Zhè piān wénzhāng hěn duǎn.", "Artikel ini sangat pendek."),
                        Word("w63_8", "内容", "nèiróng", "Isi / substansi", "Kosakata", "这本书的内容非常有趣。", "Zhèběn shū de nèiróng fēicháng yǒuqù.", "Isi buku ini sangat menarik."),
                        Word("w63_9", "作文", "zuòwén", "Karangan / esai", "Kosakata", "这本书的内容非常有趣。", "Zhèběn shū de nèiróng fēicháng yǒuqù.", "Isi buku ini sangat menarik.")
                    ),
                    exercises = bab63Stage3Part1Exercises,
                    exercisesPart1 = bab63Stage3Part1Exercises,
                    exercisesPart2 = bab63Stage3Part2Exercises
                ),
                Lesson(
                    id = "u63_l4",
                    title = "Penulis & Pelaku Karya",
                    subtitle = "Kosakata 作家, 作者, 者",
                    grammarNote = "Latihan percakapan sehari-hari untuk 作家, 作者, 者.",
                    newWords = listOf(
                        Word("w63_10", "作家", "zuòjiā", "Sastrawan / penulis", "Kosakata", "她是有名的作家。", "Tā shì yǒumíng de zuòjiā.", "Dia adalah penulis terkenal."),
                        Word("w63_11", "作者", "zuòzhě", "Pengarang / penulis", "Kosakata", "这篇文章的作者是谁？", "Zhèpiān wénzhāng de zuòzhě shì shéi?", "Siapa pengarang artikel ini?"),
                        Word("w63_12", "者", "zhě", "Pelaku / orang yang", "Kosakata", "这篇文章的作者是谁？", "Zhèpiān wénzhāng de zuòzhě shì shéi?", "Siapa pengarang artikel ini?")
                    ),
                    exercises = bab63Stage4Part1Exercises,
                    exercisesPart1 = bab63Stage4Part1Exercises,
                    exercisesPart2 = bab63Stage4Part2Exercises
                ),
                Lesson(
                    id = "u63_l5",
                    title = "Buku Harian, Tanggal & Hari",
                    subtitle = "Kosakata 日记, 日期, 日子",
                    grammarNote = "Latihan percakapan sehari-hari untuk 日记, 日期, 日子.",
                    newWords = listOf(
                        Word("w63_13", "日记", "rìjì", "Buku harian", "Kosakata", "我每天写日记。", "Wǒ měitiān xiě rìjì.", "Saya menulis buku harian setiap hari."),
                        Word("w63_14", "日期", "rìqī", "Tanggal", "Kosakata", "我们的日子越来越好。", "Wǒmen de rìzi yuèláiyuè hǎo.", "Kehidupan kita semakin baik."),
                        Word("w63_15", "日子", "rìzi", "Hari / kehidupan", "Kosakata", "我们的日子越来越好。", "Wǒmen de rìzi yuèláiyuè hǎo.", "Kehidupan kita semakin baik.")
                    ),
                    exercises = bab63Stage5Part1Exercises,
                    exercisesPart1 = bab63Stage5Part1Exercises,
                    exercisesPart2 = bab63Stage5Part2Exercises
                ),
                Lesson(
                    id = "u63_l6",
                    title = "Balas Surat, Formulir & Web",
                    subtitle = "Kosakata 回信, 填写, 网页",
                    grammarNote = "Latihan percakapan sehari-hari untuk 回信, 填写, 网页.",
                    newWords = listOf(
                        Word("w63_16", "回信", "huíxìn", "Membalas surat / balasan", "Kosakata", "请打开这个网页。", "Qǐng dǎkāi zhège wǎngyè.", "Tolong buka halaman web ini."),
                        Word("w63_17", "填写", "tiánxiě", "Mengisi formulir", "Kosakata", "请仔细填写名字和电话。", "Qǐng zǐxì tiánxiě míngzi hé diànhuà.", "Tolong isi nama dan nomor telepon dengan teliti."),
                        Word("w63_18", "网页", "wǎngyè", "Halaman web", "Kosakata", "请仔细填写名字和电话。", "Qǐng zǐxì tiánxiě míngzi hé diànhuà.", "Tolong isi nama dan nomor telepon dengan teliti.")
                    ),
                    exercises = bab63Stage6Part1Exercises,
                    exercisesPart1 = bab63Stage6Part1Exercises,
                    exercisesPart2 = bab63Stage6Part2Exercises
                ),
                Lesson(
                    id = "u63_l7",
                    title = "Orang Tua & Satuan Berat",
                    subtitle = "Kosakata 父母, 两",
                    grammarNote = "Latihan percakapan sehari-hari untuk 父母, 两.",
                    newWords = listOf(
                        Word("w63_19", "父母", "fùmǔ", "Orang tua", "Kosakata", "我很爱我父母。", "Wǒ hěn ài wǒ fùmǔ.", "Saya sangat menyayangi orang tua saya."),
                        Word("w63_20", "两", "liǎng", "Satuan 50 gram (tael)", "Kosakata", "周末我常常回家看父母。", "Zhōumò wǒ chángcháng huíjiā kàn fùmǔ.", "Akhir pekan saya sering pulang menjenguk orang tua.")
                    ),
                    exercises = bab63Stage7Part1Exercises,
                    exercisesPart1 = bab63Stage7Part1Exercises,
                    exercisesPart2 = bab63Stage7Part2Exercises
                )
            )
        ),

        // BAB 64: Keterampilan, Bakat & Pertumbuhan Diri (技能提升、才华培养与成长)
        UnitCourse(
            id = "unit_64",
            unitNumber = 64,
            title = "Keterampilan & Pertumbuhan",
            subtitle = "Pelatihan keahlian, bakat, cita-cita, target belajar, kebiasaan baik, dan pengembangan potensi diri",
            bannerTitle = "Keterampilan & Pertumbuhan",
            emoji = "🌟",
            level = "Level 64 (HSK 4)",
            story = stories.getOrElse(63) { stories.first() },
            nodes = listOf(
                PathNode("u64_n1", "Mimpi & Impian Besar", Color(0xFF26A69A), NodeIconType.CAP, isCompleted = false, lessonId = "u64_l1"),
                PathNode("u64_n2", "Cita-Cita, Target & Menjadi", Color(0xFF26A69A), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u64_l2"),
                PathNode("u64_n3", "Kemampuan & Keterbatasan", Color(0xFF26A69A), NodeIconType.CAP, isCompleted = false, lessonId = "u64_l3"),
                PathNode("u64_n4", "Sukses, Gagal & Kebiasaan", Color(0xFF26A69A), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u64_l4"),
                PathNode("u64_n5", "Keahlian, Guru & Terampil", Color(0xFF26A69A), NodeIconType.CAP, isCompleted = false, lessonId = "u64_l5"),
                PathNode("u64_n6", "Magister, Menyimak & Mengirim", Color(0xFF26A69A), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u64_l6"),
                PathNode("u64_n7", "Kampung Halaman & Cokelat", Color(0xFF26A69A), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u64_l7"),
                PathNode("u64_n8", "Kuis Cerita Bab 64", Color(0xFF26A69A), NodeIconType.BOOK, isCompleted = false, lessonId = "u64_l1"),
                PathNode("u64_n9", "Review & Checkpoint Bab 64", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u64_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u64_l1",
                    title = "Mimpi & Impian Besar",
                    subtitle = "Kosakata 梦, 做梦, 梦想",
                    grammarNote = "Latihan percakapan sehari-hari untuk 梦, 做梦, 梦想.",
                    newWords = listOf(
                        Word("w64_1", "梦", "mèng", "Mimpi", "Kosakata", "我昨天晚上做梦了。", "Wǒ zuótiān wǎnshang zuòmèng le.", "Tadi malam saya bermimpi."),
                        Word("w64_2", "做梦", "zuòmèng", "Bermimpi", "Kosakata", "昨晚我做了好梦。", "Zuówǎn wǒ zuò le hǎo mèng.", "Semalam saya bermimpi indah."),
                        Word("w64_3", "梦想", "mèngxiǎng", "Impian / bermimpi", "Kosakata", "昨晚我做了好梦。", "Zuówǎn wǒ zuò le hǎo mèng.", "Semalam saya bermimpi indah.")
                    ),
                    exercises = bab64Stage1Part1Exercises,
                    exercisesPart1 = bab64Stage1Part1Exercises,
                    exercisesPart2 = bab64Stage1Part2Exercises
                ),
                Lesson(
                    id = "u64_l2",
                    title = "Cita-Cita, Target & Menjadi",
                    subtitle = "Kosakata 理想, 目标, 成为",
                    grammarNote = "Latihan percakapan sehari-hari untuk 理想, 目标, 成为.",
                    newWords = listOf(
                        Word("w64_4", "理想", "lǐxiǎng", "Cita-cita / ideal", "Kosakata", "他想成为老师。", "Tā xiǎng chéngwéi lǎoshī.", "Dia ingin menjadi guru."),
                        Word("w64_5", "目标", "mùbiāo", "Target / sasaran", "Kosakata", "这个房子的位置非常理想。", "Zhège fángzi de wèizhi fēicháng lǐxiǎng.", "Lokasi rumah ini sangat ideal."),
                        Word("w64_6", "成为", "chéngwéi", "Menjadi", "Kosakata", "这个房子的位置非常理想。", "Zhège fángzi de wèizhi fēicháng lǐxiǎng.", "Lokasi rumah ini sangat ideal.")
                    ),
                    exercises = bab64Stage2Part1Exercises,
                    exercisesPart1 = bab64Stage2Part1Exercises,
                    exercisesPart2 = bab64Stage2Part2Exercises
                ),
                Lesson(
                    id = "u64_l3",
                    title = "Kemampuan & Keterbatasan",
                    subtitle = "Kosakata 能力, 能够, 无法",
                    grammarNote = "Latihan percakapan sehari-hari untuk 能力, 能够, 无法.",
                    newWords = listOf(
                        Word("w64_7", "能力", "nénglì", "Kemampuan / kapabilitas", "Kosakata", "她的能力很强。", "Tā de nénglì hěn qiáng.", "Kemampuannya sangat kuat."),
                        Word("w64_8", "能够", "nénggòu", "Mampu / dapat", "Kosakata", "我相信你能够做好。", "Wǒ xiāngxìn nǐ nénggòu zuò hǎo.", "Saya yakin kamu mampu melakukannya dengan baik."),
                        Word("w64_9", "无法", "wúfǎ", "Tidak mampu / tak dapat", "Kosakata", "我相信你能够做好。", "Wǒ xiāngxìn nǐ nénggòu zuò hǎo.", "Saya yakin kamu mampu melakukannya dengan baik.")
                    ),
                    exercises = bab64Stage3Part1Exercises,
                    exercisesPart1 = bab64Stage3Part1Exercises,
                    exercisesPart2 = bab64Stage3Part2Exercises
                ),
                Lesson(
                    id = "u64_l4",
                    title = "Sukses, Gagal & Kebiasaan",
                    subtitle = "Kosakata 成功, 失败, 养成",
                    grammarNote = "Latihan percakapan sehari-hari untuk 成功, 失败, 养成.",
                    newWords = listOf(
                        Word("w64_10", "成功", "chénggōng", "Berhasil / sukses", "Kosakata", "我们终于成功了！", "Wǒmen zhōngyú chénggōng le!", "Kami akhirnya berhasil!"),
                        Word("w64_11", "失败", "shībài", "Gagal / kegagalan", "Kosakata", "我们要养成早起的习惯。", "Wǒmen yào yǎngchéng zǎoqǐ de xíguàn.", "Kita harus membentuk kebiasaan bangun pagi."),
                        Word("w64_12", "养成", "yǎngchéng", "Membentuk kebiasaan", "Kosakata", "我们要养成早起的习惯。", "Wǒmen yào yǎngchéng zǎoqǐ de xíguàn.", "Kita harus membentuk kebiasaan bangun pagi.")
                    ),
                    exercises = bab64Stage4Part1Exercises,
                    exercisesPart1 = bab64Stage4Part1Exercises,
                    exercisesPart2 = bab64Stage4Part2Exercises
                ),
                Lesson(
                    id = "u64_l5",
                    title = "Keahlian, Guru & Terampil",
                    subtitle = "Kosakata 功夫, 师傅, 巧",
                    grammarNote = "Latihan percakapan sehari-hari untuk 功夫, 师傅, 巧.",
                    newWords = listOf(
                        Word("w64_13", "功夫", "gōngfu", "Kungfu / keterampilan", "Kosakata", "他会中国功夫。", "Tā huì Zhōngguó gōngfu.", "Dia bisa kungfu Tiongkok."),
                        Word("w64_14", "师傅", "shīfu", "Master / guru ahli", "Kosakata", "师傅，请问去机场怎么走？", "Shīfu, qǐngwèn qù jīchǎng zěnme zǒu?", "Pak, permisi bagaimana jalan ke bandara?"),
                        Word("w64_15", "巧", "qiǎo", "Terampil / kebetulan", "Kosakata", "师傅，请问去机场怎么走？", "Shīfu, qǐngwèn qù jīchǎng zěnme zǒu?", "Pak, permisi bagaimana jalan ke bandara?")
                    ),
                    exercises = bab64Stage5Part1Exercises,
                    exercisesPart1 = bab64Stage5Part1Exercises,
                    exercisesPart2 = bab64Stage5Part2Exercises
                ),
                Lesson(
                    id = "u64_l6",
                    title = "Magister, Menyimak & Mengirim",
                    subtitle = "Kosakata 硕士, 听力, 发送",
                    grammarNote = "Latihan percakapan sehari-hari untuk 硕士, 听力, 发送.",
                    newWords = listOf(
                        Word("w64_16", "硕士", "shuòshì", "Gelar magister (S2)", "Kosakata", "他正在读硕士。", "Tā zhèngzài dú shuòshì.", "Dia sedang kuliah magister."),
                        Word("w64_17", "听力", "tīnglì", "Kemampuan menyimak", "Kosakata", "我已经发送了那封邮件。", "Wǒ yǐjīng fāsòng le nàfēng yóujiàn.", "Saya sudah mengirim surel itu."),
                        Word("w64_18", "发送", "fāsòng", "Mengirim", "Kosakata", "我已经发送了那封邮件。", "Wǒ yǐjīng fāsòng le nàfēng yóujiàn.", "Saya sudah mengirim surel itu.")
                    ),
                    exercises = bab64Stage6Part1Exercises,
                    exercisesPart1 = bab64Stage6Part1Exercises,
                    exercisesPart2 = bab64Stage6Part2Exercises
                ),
                Lesson(
                    id = "u64_l7",
                    title = "Kampung Halaman & Cokelat",
                    subtitle = "Kosakata 家乡, 巧克力",
                    grammarNote = "Latihan percakapan sehari-hari untuk 家乡, 巧克力.",
                    newWords = listOf(
                        Word("w64_19", "家乡", "jiāxiāng", "Kampung halaman", "Kosakata", "我很想念家乡。", "Wǒ hěn xiǎngniàn jiāxiāng.", "Saya sangat merindukan kampung halaman."),
                        Word("w64_20", "巧克力", "qiǎokèlì", "Cokelat", "Kosakata", "我的家乡风景非常漂亮。", "Wǒ de jiāxiāng fēngjǐng fēicháng piàoliang.", "Pemandangan kampung halaman saya sangat indah.")
                    ),
                    exercises = bab64Stage7Part1Exercises,
                    exercisesPart1 = bab64Stage7Part1Exercises,
                    exercisesPart2 = bab64Stage7Part2Exercises
                )
            )
        ),

        // BAB 65: Pengetahuan, Pengalaman & Kebijaksanaan (知识积累、实践经验与智慧)
        UnitCourse(
            id = "unit_65",
            unitNumber = 65,
            title = "Pengetahuan & Kebijaksanaan",
            subtitle = "Wawasan hidup, logika berpikir, ingatan, pemahaman mendalam, pengalaman, dan inspirasi",
            bannerTitle = "Pengetahuan & Kebijaksanaan",
            emoji = "💡",
            level = "Level 65 (HSK 4)",
            story = stories.getOrElse(64) { stories.first() },
            nodes = listOf(
                PathNode("u65_n1", "Pengetahuan, Pengalaman & Paham", Color(0xFF5C6BC0), NodeIconType.CAP, isCompleted = false, lessonId = "u65_l1"),
                PathNode("u65_n2", "Gagasan, Ide & Pertimbangan", Color(0xFF5C6BC0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u65_l2"),
                PathNode("u65_n3", "Menebak, Memperkirakan & Menilai", Color(0xFF5C6BC0), NodeIconType.CAP, isCompleted = false, lessonId = "u65_l3"),
                PathNode("u65_n4", "Meragukan, Alasan & Mendalam", Color(0xFF5C6BC0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u65_l4"),
                PathNode("u65_n5", "Kenangan, Tak Terlupakan & Rasa", Color(0xFF5C6BC0), NodeIconType.CAP, isCompleted = false, lessonId = "u65_l5"),
                PathNode("u65_n6", "Sadar, Mengingatkan & Terpaksa", Color(0xFF5C6BC0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u65_l6"),
                PathNode("u65_n7", "Ramah & Menggelikan", Color(0xFF5C6BC0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u65_l7"),
                PathNode("u65_n8", "Kuis Cerita Bab 65", Color(0xFF5C6BC0), NodeIconType.BOOK, isCompleted = false, lessonId = "u65_l1"),
                PathNode("u65_n9", "Review & Checkpoint Bab 65", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u65_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u65_l1",
                    title = "Pengetahuan, Pengalaman & Paham",
                    subtitle = "Kosakata 知识, 经验, 理解",
                    grammarNote = "Latihan percakapan sehari-hari untuk 知识, 经验, 理解.",
                    newWords = listOf(
                        Word("w65_1", "知识", "zhīshi", "Pengetahuan", "Kosakata", "我很理解你。", "Wǒ hěn lǐjiě nǐ.", "Saya sangat memahamimu."),
                        Word("w65_2", "经验", "jīngyàn", "Pengalaman", "Kosakata", "多读书可以学很多知识。", "Duō dúshū kěyǐ xué hěnduō zhīshi.", "Banyak membaca buku bisa mempelajari banyak pengetahuan."),
                        Word("w65_3", "理解", "lǐjiě", "Memahami", "Kosakata", "多读书可以学很多知识。", "Duō dúshū kěyǐ xué hěnduō zhīshi.", "Banyak membaca buku bisa mempelajari banyak pengetahuan.")
                    ),
                    exercises = bab65Stage1Part1Exercises,
                    exercisesPart1 = bab65Stage1Part1Exercises,
                    exercisesPart2 = bab65Stage1Part2Exercises
                ),
                Lesson(
                    id = "u65_l2",
                    title = "Gagasan, Ide & Pertimbangan",
                    subtitle = "Kosakata 想法, 主意, 考虑",
                    grammarNote = "Latihan percakapan sehari-hari untuk 想法, 主意, 考虑.",
                    newWords = listOf(
                        Word("w65_4", "想法", "xiǎngfǎ", "Gagasan / pemikiran", "Kosakata", "这是好主意！", "Zhè shì hǎo zhǔyi!", "Ini ide yang bagus!"),
                        Word("w65_5", "主意", "zhǔyi", "Ide / rencana", "Kosakata", "你的这个想法非常不错。", "Nǐ de zhège xiǎngfǎ fēicháng búcuò.", "Gagasanmu ini sangat bagus."),
                        Word("w65_6", "考虑", "kǎolǜ", "Mempertimbangkan", "Kosakata", "你的这个想法非常不错。", "Nǐ de zhège xiǎngfǎ fēicháng búcuò.", "Gagasanmu ini sangat bagus.")
                    ),
                    exercises = bab65Stage2Part1Exercises,
                    exercisesPart1 = bab65Stage2Part1Exercises,
                    exercisesPart2 = bab65Stage2Part2Exercises
                ),
                Lesson(
                    id = "u65_l3",
                    title = "Menebak, Memperkirakan & Menilai",
                    subtitle = "Kosakata 猜, 估计, 判断",
                    grammarNote = "Latihan percakapan sehari-hari untuk 猜, 估计, 判断.",
                    newWords = listOf(
                        Word("w65_7", "猜", "cāi", "Menebak", "Kosakata", "你猜这是什么？", "Nǐ cāi zhè shì shénme?", "Coba tebak ini apa?"),
                        Word("w65_8", "估计", "gūjì", "Memperkirakan", "Kosakata", "你的判断非常准确。", "Nǐ de pànduàn fēicháng zhǔnquè.", "Penilaianmu sangat akurat."),
                        Word("w65_9", "判断", "pànduàn", "Menilai / menentukan", "Kosakata", "你的判断非常准确。", "Nǐ de pànduàn fēicháng zhǔnquè.", "Penilaianmu sangat akurat.")
                    ),
                    exercises = bab65Stage3Part1Exercises,
                    exercisesPart1 = bab65Stage3Part1Exercises,
                    exercisesPart2 = bab65Stage3Part2Exercises
                ),
                Lesson(
                    id = "u65_l4",
                    title = "Meragukan, Alasan & Mendalam",
                    subtitle = "Kosakata 怀疑, 原因, 深",
                    grammarNote = "Latihan percakapan sehari-hari untuk 怀疑, 原因, 深.",
                    newWords = listOf(
                        Word("w65_10", "怀疑", "huáiyí", "Meragukan / curiga", "Kosakata", "这条河很深。", "Zhè tiáo hé hěn shēn.", "Sungai ini sangat dalam."),
                        Word("w65_11", "原因", "yuányīn", "Sebab / alasan", "Kosakata", "你知道他迟到的原因？", "Nǐ zhīdào tā chídào de yuányīn?", "Kamu tahu alasan dia terlambat?"),
                        Word("w65_12", "深", "shēn", "Dalam / mendalam", "Kosakata", "你知道他迟到的原因？", "Nǐ zhīdào tā chídào de yuányīn?", "Kamu tahu alasan dia terlambat?")
                    ),
                    exercises = bab65Stage4Part1Exercises,
                    exercisesPart1 = bab65Stage4Part1Exercises,
                    exercisesPart2 = bab65Stage4Part2Exercises
                ),
                Lesson(
                    id = "u65_l5",
                    title = "Kenangan, Tak Terlupakan & Rasa",
                    subtitle = "Kosakata 回忆, 难忘, 感受",
                    grammarNote = "Latihan percakapan sehari-hari untuk 回忆, 难忘, 感受.",
                    newWords = listOf(
                        Word("w65_13", "回忆", "huíyì", "Kenangan / mengenang", "Kosakata", "今天真难忘！", "Jīntiān zhēn nánwàng!", "Hari ini sungguh tak terlupakan!"),
                        Word("w65_14", "难忘", "nánwàng", "Tak terlupakan", "Kosakata", "说说你来中国的感受。", "Shuōshuo nǐ lái Zhōngguó de gǎnshòu.", "Ceritakan perasaanmu datang ke Tiongkok."),
                        Word("w65_15", "感受", "gǎnshòu", "Merasakan / perasaan", "Kosakata", "说说你来中国的感受。", "Shuōshuo nǐ lái Zhōngguó de gǎnshòu.", "Ceritakan perasaanmu datang ke Tiongkok.")
                    ),
                    exercises = bab65Stage5Part1Exercises,
                    exercisesPart1 = bab65Stage5Part1Exercises,
                    exercisesPart2 = bab65Stage5Part2Exercises
                ),
                Lesson(
                    id = "u65_l6",
                    title = "Sadar, Mengingatkan & Terpaksa",
                    subtitle = "Kosakata 醒, 提醒, 只好",
                    grammarNote = "Latihan percakapan sehari-hari untuk 醒, 提醒, 只好.",
                    newWords = listOf(
                        Word("w65_16", "醒", "xǐng", "Bangun / sadar", "Kosakata", "我早上六点醒了。", "Wǒ zǎoshang liùdiǎn xǐng le.", "Saya bangun jam enam pagi."),
                        Word("w65_17", "提醒", "tíxǐng", "Mengingatkan", "Kosakata", "外面下雨，我只好在家。", "Wàimiàn xiàyǔ, wǒ zhǐhǎo zài jiā.", "Di luar hujan, saya terpaksa di rumah."),
                        Word("w65_18", "只好", "zhǐhǎo", "Terpaksa", "Kosakata", "外面下雨，我只好在家。", "Wàimiàn xiàyǔ, wǒ zhǐhǎo zài jiā.", "Di luar hujan, saya terpaksa di rumah.")
                    ),
                    exercises = bab65Stage6Part1Exercises,
                    exercisesPart1 = bab65Stage6Part1Exercises,
                    exercisesPart2 = bab65Stage6Part2Exercises
                ),
                Lesson(
                    id = "u65_l7",
                    title = "Ramah & Menggelikan",
                    subtitle = "Kosakata 友好, 好笑",
                    grammarNote = "Latihan percakapan sehari-hari untuk 友好, 好笑.",
                    newWords = listOf(
                        Word("w65_19", "友好", "yǒuhǎo", "Ramah / bersahabat", "Kosakata", "这里的人很友好。", "Zhèlǐ de rén hěn yǒuhǎo.", "Orang-orang di sini sangat ramah."),
                        Word("w65_20", "好笑", "hǎoxiào", "Lucu / menggelikan", "Kosakata", "新同学对大家非常友好。", "Xīn tóngxué duì dàjiā fēicháng yǒuhǎo.", "Teman baru itu sangat ramah kepada semua orang.")
                    ),
                    exercises = bab65Stage7Part1Exercises,
                    exercisesPart1 = bab65Stage7Part1Exercises,
                    exercisesPart2 = bab65Stage7Part2Exercises
                )
            )
        ),

        // BAB 66: Rekrutmen, Wawancara & Awal Karier (求职招聘、面试入职与职业)
        UnitCourse(
            id = "unit_66",
            unitNumber = 66,
            title = "Rekrutmen & Awal Karier",
            subtitle = "Lamaran kerja, CV, wawancara, rekrutmen, syarat pekerjaan, gaji, dan orientasi karier",
            bannerTitle = "Rekrutmen & Awal Karier",
            emoji = "💼",
            level = "Level 66 (HSK 4)",
            story = stories.getOrElse(65) { stories.first() },
            nodes = listOf(
                PathNode("u66_n1", "Lowongan & Melamar Kerja", Color(0xFFFF7043), NodeIconType.CAP, isCompleted = false, lessonId = "u66_l1"),
                PathNode("u66_n2", "Wawancara & Syarat Kerja", Color(0xFFFF7043), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u66_l2"),
                PathNode("u66_n3", "Gaji, Pembayaran & Manfaat", Color(0xFFFF7043), NodeIconType.CAP, isCompleted = false, lessonId = "u66_l3"),
                PathNode("u66_n4", "Penggunaan & Praktik Nyata", Color(0xFFFF7043), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u66_l4"),
                PathNode("u66_n5", "Mengirim, Menunggu & Bergegas", Color(0xFFFF7043), NodeIconType.CAP, isCompleted = false, lessonId = "u66_l5"),
                PathNode("u66_n6", "Perubahan & Ucapan Selamat", Color(0xFFFF7043), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u66_l6"),
                PathNode("u66_n7", "Keadaan Darurat", Color(0xFFFF7043), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u66_l7"),
                PathNode("u66_n8", "Kuis Cerita Bab 66", Color(0xFFFF7043), NodeIconType.BOOK, isCompleted = false, lessonId = "u66_l1"),
                PathNode("u66_n9", "Review & Checkpoint Bab 66", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u66_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u66_l1",
                    title = "Lowongan & Melamar Kerja",
                    subtitle = "Kosakata 招聘, 应聘, 职业",
                    grammarNote = "Latihan percakapan sehari-hari untuk 招聘, 应聘, 职业.",
                    newWords = listOf(
                        Word("w66_1", "招聘", "zhāopìn", "Merekrut / lowongan", "Kosakata", "公司在招聘。", "Gōngsī zài zhāopìn.", "Perusahaan sedang membuka lowongan."),
                        Word("w66_2", "应聘", "yìngpìn", "Melamar pekerjaan", "Kosakata", "这家公司正在招聘员工。", "Zhèjiā gōngsī zhèngzài zhāopìn yuángōng.", "Perusahaan ini sedang merekrut karyawan."),
                        Word("w66_3", "职业", "zhíyè", "Profesi / pekerjaan", "Kosakata", "这家公司正在招聘员工。", "Zhèjiā gōngsī zhèngzài zhāopìn yuángōng.", "Perusahaan ini sedang merekrut karyawan.")
                    ),
                    exercises = bab66Stage1Part1Exercises,
                    exercisesPart1 = bab66Stage1Part1Exercises,
                    exercisesPart2 = bab66Stage1Part2Exercises
                ),
                Lesson(
                    id = "u66_l2",
                    title = "Wawancara & Syarat Kerja",
                    subtitle = "Kosakata 面试, 条件, 合格",
                    grammarNote = "Latihan percakapan sehari-hari untuk 面试, 条件, 合格.",
                    newWords = listOf(
                        Word("w66_4", "面试", "miànshì", "Wawancara", "Kosakata", "明天我去面试。", "Míngtiān wǒ qù miànshì.", "Besok saya pergi wawancara."),
                        Word("w66_5", "条件", "tiáojiàn", "Syarat / kondisi", "Kosakata", "你的面试准备好了吗？", "Nǐde miànshì zhǔnbèihǎo le ma?", "Apakah wawancaramu sudah siap?"),
                        Word("w66_6", "合格", "hégé", "Memenuhi syarat", "Kosakata", "你的面试准备好了吗？", "Nǐde miànshì zhǔnbèihǎo le ma?", "Apakah wawancaramu sudah siap?")
                    ),
                    exercises = bab66Stage2Part1Exercises,
                    exercisesPart1 = bab66Stage2Part1Exercises,
                    exercisesPart2 = bab66Stage2Part2Exercises
                ),
                Lesson(
                    id = "u66_l3",
                    title = "Gaji, Pembayaran & Manfaat",
                    subtitle = "Kosakata 工资, 支付, 好处",
                    grammarNote = "Latihan percakapan sehari-hari untuk 工资, 支付, 好处.",
                    newWords = listOf(
                        Word("w66_7", "工资", "gōngzī", "Gaji / upah", "Kosakata", "他的工资很高。", "Tāde gōngzī hěn gāo.", "Gajinya sangat tinggi."),
                        Word("w66_8", "支付", "zhīfù", "Membayar", "Kosakata", "运动对身体有很多好处。", "Yùndòng duì shēntǐ yǒu hěnduō hǎochù.", "Olahraga punya banyak manfaat bagi tubuh."),
                        Word("w66_9", "好处", "hǎochù", "Manfaat / keuntungan", "Kosakata", "运动对身体有很多好处。", "Yùndòng duì shēntǐ yǒu hěnduō hǎochù.", "Olahraga punya banyak manfaat bagi tubuh.")
                    ),
                    exercises = bab66Stage3Part1Exercises,
                    exercisesPart1 = bab66Stage3Part1Exercises,
                    exercisesPart2 = bab66Stage3Part2Exercises
                ),
                Lesson(
                    id = "u66_l4",
                    title = "Penggunaan & Praktik Nyata",
                    subtitle = "Kosakata 使用, 用于, 实际",
                    grammarNote = "Latihan percakapan sehari-hari untuk 使用, 用于, 实际.",
                    newWords = listOf(
                        Word("w66_10", "使用", "shǐyòng", "Menggunakan", "Kosakata", "我会使用电脑。", "Wǒ huì shǐyòng diànnǎo.", "Saya bisa menggunakan komputer."),
                        Word("w66_11", "用于", "yòngyú", "Digunakan untuk", "Kosakata", "这笔钱用于买新设备。", "Zhèbǐ qián yòngyú mǎi xīn shèbèi.", "Uang ini digunakan untuk membeli peralatan baru."),
                        Word("w66_12", "实际", "shíjì", "Nyata / praktis", "Kosakata", "这笔钱用于买新设备。", "Zhèbǐ qián yòngyú mǎi xīn shèbèi.", "Uang ini digunakan untuk membeli peralatan baru.")
                    ),
                    exercises = bab66Stage4Part1Exercises,
                    exercisesPart1 = bab66Stage4Part1Exercises,
                    exercisesPart2 = bab66Stage4Part2Exercises
                ),
                Lesson(
                    id = "u66_l5",
                    title = "Mengirim, Menunggu & Bergegas",
                    subtitle = "Kosakata 寄, 待, 赶",
                    grammarNote = "Latihan percakapan sehari-hari untuk 寄, 待, 赶.",
                    newWords = listOf(
                        Word("w66_13", "寄", "jì", "Mengirim (pos/paket)", "Kosakata", "我去寄信。", "Wǒ qù jì xìn.", "Saya pergi mengirim surat."),
                        Word("w66_14", "待", "dāi", "Tinggal / berada", "Kosakata", "我周末想待在家里。", "Wǒ zhōumò xiǎng dāi zài jiālǐ.", "Akhir pekan saya ingin tinggal di rumah."),
                        Word("w66_15", "赶", "gǎn", "Bergegas / mengejar", "Kosakata", "我周末想待在家里。", "Wǒ zhōumò xiǎng dāi zài jiālǐ.", "Akhir pekan saya ingin tinggal di rumah.")
                    ),
                    exercises = bab66Stage5Part1Exercises,
                    exercisesPart1 = bab66Stage5Part1Exercises,
                    exercisesPart2 = bab66Stage5Part2Exercises
                ),
                Lesson(
                    id = "u66_l6",
                    title = "Perubahan & Ucapan Selamat",
                    subtitle = "Kosakata 大大, 低, 祝贺",
                    grammarNote = "Latihan percakapan sehari-hari untuk 大大, 低, 祝贺.",
                    newWords = listOf(
                        Word("w66_16", "大大", "dàdà", "Secara signifikan", "Kosakata", "祝贺你成功！", "Zhùhè nǐ chénggōng!", "Selamat atas keberhasilanmu!"),
                        Word("w66_17", "低", "dī", "Rendah", "Kosakata", "我们的效率大大提高了。", "Wǒmende xiàolǜ dàdà tígāo le.", "Efisiensi kita meningkat secara signifikan."),
                        Word("w66_18", "祝贺", "zhùhè", "Mengucapkan selamat", "Kosakata", "我们的效率大大提高了。", "Wǒmende xiàolǜ dàdà tígāo le.", "Efisiensi kita meningkat secara signifikan.")
                    ),
                    exercises = bab66Stage6Part1Exercises,
                    exercisesPart1 = bab66Stage6Part1Exercises,
                    exercisesPart2 = bab66Stage6Part2Exercises
                ),
                Lesson(
                    id = "u66_l7",
                    title = "Keadaan Darurat",
                    subtitle = "Kosakata 喊, 着火",
                    grammarNote = "Latihan percakapan sehari-hari untuk 喊, 着火.",
                    newWords = listOf(
                        Word("w66_19", "喊", "hǎn", "Berteriak / memanggil", "Kosakata", "别大声喊。", "Bié dàshēng hǎn.", "Jangan berteriak keras."),
                        Word("w66_20", "着火", "zháohuǒ", "Terbakar / kebakaran", "Kosakata", "有人在门外喊你的名字。", "Yǒurén zài ménwài hǎn nǐde míngzi.", "Ada orang memanggil namamu di luar pintu.")
                    ),
                    exercises = bab66Stage7Part1Exercises,
                    exercisesPart1 = bab66Stage7Part1Exercises,
                    exercisesPart2 = bab66Stage7Part2Exercises
                )
            )
        ),

        // BAB 67: Tugas Kantor, Rapat & Kolaborasi Tim (办公事务、会议汇报与协作)
        UnitCourse(
            id = "unit_67",
            unitNumber = 67,
            title = "Tugas Kantor & Kolaborasi",
            subtitle = "Agenda kerja, rapat, formulir, cetak-fotokopi, jadwal, lembur, dan sinergi tim kerja",
            bannerTitle = "Tugas Kantor & Kolaborasi",
            emoji = "📋",
            level = "Level 67 (HSK 4)",
            story = stories.getOrElse(66) { stories.first() },
            nodes = listOf(
                PathNode("u67_n1", "Rencana, Jadwal & Pengaturan", Color(0xFF42A5F5), NodeIconType.CAP, isCompleted = false, lessonId = "u67_l1"),
                PathNode("u67_n2", "Dokumen, Formulir & Tabel", Color(0xFF42A5F5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u67_l2"),
                PathNode("u67_n3", "Mencetak & Memfotokopi", Color(0xFF42A5F5), NodeIconType.CAP, isCompleted = false, lessonId = "u67_l3"),
                PathNode("u67_n4", "Tugas, Lembur & Menyerahkan", Color(0xFF42A5F5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u67_l4"),
                PathNode("u67_n5", "Kolaborasi & Dukungan Tim", Color(0xFF42A5F5), NodeIconType.CAP, isCompleted = false, lessonId = "u67_l5"),
                PathNode("u67_n6", "Pengumuman, Proyek & Keluar Kantor", Color(0xFF42A5F5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u67_l6"),
                PathNode("u67_n7", "Antrean & Janji Temu", Color(0xFF42A5F5), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u67_l7"),
                PathNode("u67_n8", "Kuis Cerita Bab 67", Color(0xFF42A5F5), NodeIconType.BOOK, isCompleted = false, lessonId = "u67_l1"),
                PathNode("u67_n9", "Review & Checkpoint Bab 67", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u67_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u67_l1",
                    title = "Rencana, Jadwal & Pengaturan",
                    subtitle = "Kosakata 安排, 计划, 时间表",
                    grammarNote = "Latihan percakapan sehari-hari untuk 安排, 计划, 时间表.",
                    newWords = listOf(
                        Word("w67_1", "安排", "ānpái", "Mengatur / menyusun", "Kosakata", "我有新计划。", "Wǒ yǒu xīn jìhuà.", "Saya punya rencana baru."),
                        Word("w67_2", "计划", "jìhuà", "Rencana / merencanakan", "Kosakata", "经理安排了明天的会议。", "Jīnglǐ ānpái le míngtiān de huìyì.", "Manajer sudah mengatur rapat besok."),
                        Word("w67_3", "时间表", "shíjiānbiǎo", "Jadwal", "Kosakata", "经理安排了明天的会议。", "Jīnglǐ ānpái le míngtiān de huìyì.", "Manajer sudah mengatur rapat besok.")
                    ),
                    exercises = bab67Stage1Part1Exercises,
                    exercisesPart1 = bab67Stage1Part1Exercises,
                    exercisesPart2 = bab67Stage1Part2Exercises
                ),
                Lesson(
                    id = "u67_l2",
                    title = "Dokumen, Formulir & Tabel",
                    subtitle = "Kosakata 文件, 表, 表格",
                    grammarNote = "Latihan percakapan sehari-hari untuk 文件, 表, 表格.",
                    newWords = listOf(
                        Word("w67_4", "文件", "wénjiàn", "Dokumen / berkas", "Kosakata", "请填这张表格。", "Qǐng tián zhèzhāng biǎogé.", "Silakan isi formulir ini."),
                        Word("w67_5", "表", "biǎo", "Arloji / formulir", "Kosakata", "我买了一块新表。", "Wǒ mǎile yīkuài xīn biǎo.", "Saya membeli sebuah arloji baru."),
                        Word("w67_6", "表格", "biǎogé", "Formulir / tabel", "Kosakata", "我买了一块新表。", "Wǒ mǎile yīkuài xīn biǎo.", "Saya membeli sebuah arloji baru.")
                    ),
                    exercises = bab67Stage2Part1Exercises,
                    exercisesPart1 = bab67Stage2Part1Exercises,
                    exercisesPart2 = bab67Stage2Part2Exercises
                ),
                Lesson(
                    id = "u67_l3",
                    title = "Mencetak & Memfotokopi",
                    subtitle = "Kosakata 打印, 打印机, 复印",
                    grammarNote = "Latihan percakapan sehari-hari untuk 打印, 打印机, 复印.",
                    newWords = listOf(
                        Word("w67_7", "打印", "dǎyìn", "Mencetak", "Kosakata", "请帮我打印。", "Qǐng bāng wǒ dǎyìn.", "Tolong bantu saya mencetak."),
                        Word("w67_8", "打印机", "dǎyìnjī", "Mesin pencetak / printer", "Kosakata", "请把这份文件复印两份。", "Qǐng bǎ zhèfèn wénjiàn fùyìn liǎngfèn.", "Tolong fotokopi dokumen ini dua rangkap."),
                        Word("w67_9", "复印", "fùyìn", "Memfotokopi", "Kosakata", "请把这份文件复印两份。", "Qǐng bǎ zhèfèn wénjiàn fùyìn liǎngfèn.", "Tolong fotokopi dokumen ini dua rangkap.")
                    ),
                    exercises = bab67Stage3Part1Exercises,
                    exercisesPart1 = bab67Stage3Part1Exercises,
                    exercisesPart2 = bab67Stage3Part2Exercises
                ),
                Lesson(
                    id = "u67_l4",
                    title = "Tugas, Lembur & Menyerahkan",
                    subtitle = "Kosakata 任务, 加班, 交",
                    grammarNote = "Latihan percakapan sehari-hari untuk 任务, 加班, 交.",
                    newWords = listOf(
                        Word("w67_10", "任务", "rènwu", "Tugas / misi", "Kosakata", "今晚我要加班。", "Jīnwǎn wǒ yào jiābān.", "Malam ini saya harus lembur."),
                        Word("w67_11", "加班", "jiābān", "Bekerja lembur", "Kosakata", "这个任务很重要，请认真做。", "Zhège rènwu hěn zhòngyào, qǐng rènzhēnzuò.", "Tugas ini sangat penting, tolong kerjakan serius."),
                        Word("w67_12", "交", "jiāo", "Menyerahkan / berteman", "Kosakata", "这个任务很重要，请认真做。", "Zhège rènwu hěn zhòngyào, qǐng rènzhēnzuò.", "Tugas ini sangat penting, tolong kerjakan serius.")
                    ),
                    exercises = bab67Stage4Part1Exercises,
                    exercisesPart1 = bab67Stage4Part1Exercises,
                    exercisesPart2 = bab67Stage4Part2Exercises
                ),
                Lesson(
                    id = "u67_l5",
                    title = "Kolaborasi & Dukungan Tim",
                    subtitle = "Kosakata 共同, 加强, 支持",
                    grammarNote = "Latihan percakapan sehari-hari untuk 共同, 加强, 支持.",
                    newWords = listOf(
                        Word("w67_13", "共同", "gòngtóng", "Bersama / umum", "Kosakata", "我非常支持你。", "Wǒ fēicháng zhīchí nǐ.", "Saya sangat mendukungmu."),
                        Word("w67_14", "加强", "jiāqiáng", "Memperkuat", "Kosakata", "我们需要加强团队合作。", "Wǒmen xūyào jiāqiáng tuánduì hézuò.", "Kita perlu memperkuat kerja sama tim."),
                        Word("w67_15", "支持", "zhīchí", "Mendukung", "Kosakata", "我们需要加强团队合作。", "Wǒmen xūyào jiāqiáng tuánduì hézuò.", "Kita perlu memperkuat kerja sama tim.")
                    ),
                    exercises = bab67Stage5Part1Exercises,
                    exercisesPart1 = bab67Stage5Part1Exercises,
                    exercisesPart2 = bab67Stage5Part2Exercises
                ),
                Lesson(
                    id = "u67_l6",
                    title = "Pengumuman, Proyek & Keluar Kantor",
                    subtitle = "Kosakata 通知, 项, 外出",
                    grammarNote = "Latihan percakapan sehari-hari untuk 通知, 项, 外出.",
                    newWords = listOf(
                        Word("w67_16", "通知", "tōngzhī", "Memberitahu / pengumuman", "Kosakata", "请通知大家。", "Qǐng tōngzhī dàjiā.", "Tolong beritahu semua orang."),
                        Word("w67_17", "项", "xiàng", "Satuan proyek / item", "Kosakata", "这项工作下周开始进行。", "Zhè xiàng gōngzuò xiàzhōu kāishǐ jìnxíng.", "Pekerjaan ini mulai dilaksanakan minggu depan."),
                        Word("w67_18", "外出", "wàichū", "Pergi keluar", "Kosakata", "这项工作下周开始进行。", "Zhè xiàng gōngzuò xiàzhōu kāishǐ jìnxíng.", "Pekerjaan ini mulai dilaksanakan minggu depan.")
                    ),
                    exercises = bab67Stage6Part1Exercises,
                    exercisesPart1 = bab67Stage6Part1Exercises,
                    exercisesPart2 = bab67Stage6Part2Exercises
                ),
                Lesson(
                    id = "u67_l7",
                    title = "Antrean & Janji Temu",
                    subtitle = "Kosakata 排队, 约会",
                    grammarNote = "Latihan percakapan sehari-hari untuk 排队, 约会.",
                    newWords = listOf(
                        Word("w67_19", "排队", "páiduì", "Mengantre / berbaris", "Kosakata", "请大家排队。", "Qǐng dàjiā páiduì.", "Mohon semuanya mengantre."),
                        Word("w67_20", "约会", "yuēhuì", "Janji temu / kencan", "Kosakata", "买咖啡的人正在排队。", "Mǎi kāfēi de rén zhèngzài páiduì.", "Orang-orang yang membeli kopi sedang mengantre.")
                    ),
                    exercises = bab67Stage7Part1Exercises,
                    exercisesPart1 = bab67Stage7Part1Exercises,
                    exercisesPart2 = bab67Stage7Part2Exercises
                )
            )
        ),

        // BAB 68: Manajemen, Tanggung Jawab & Kepemimpinan (管理统筹、职责担当与领导)
        UnitCourse(
            id = "unit_68",
            unitNumber = 68,
            title = "Manajemen & Kepemimpinan",
            subtitle = "Struktur organisasi, pembagian departemen, delegasi, peraturan, panduan, dan akuntabilitas",
            bannerTitle = "Manajemen & Kepemimpinan",
            emoji = "🧭",
            level = "Level 68 (HSK 4)",
            story = stories.getOrElse(67) { stories.first() },
            nodes = listOf(
                PathNode("u68_n1", "Departemen, Instansi & Kelompok", Color(0xFF7E57C2), NodeIconType.CAP, isCompleted = false, lessonId = "u68_l1"),
                PathNode("u68_n2", "Tanggung Jawab & Penanggung Jawab", Color(0xFF7E57C2), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u68_l2"),
                PathNode("u68_n3", "Manajemen, Peraturan & Ketua Tim", Color(0xFF7E57C2), NodeIconType.CAP, isCompleted = false, lessonId = "u68_l3"),
                PathNode("u68_n4", "Memeriksa & Mencari Data", Color(0xFF7E57C2), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u68_l4"),
                PathNode("u68_n5", "Pembagian & Penetapan", Color(0xFF7E57C2), NodeIconType.CAP, isCompleted = false, lessonId = "u68_l5"),
                PathNode("u68_n6", "Langsung, Menunjuk & Apapun", Color(0xFF7E57C2), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u68_l6"),
                PathNode("u68_n7", "Sejak Saat Itu & Siaran", Color(0xFF7E57C2), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u68_l7"),
                PathNode("u68_n8", "Kuis Cerita Bab 68", Color(0xFF7E57C2), NodeIconType.BOOK, isCompleted = false, lessonId = "u68_l1"),
                PathNode("u68_n9", "Review & Checkpoint Bab 68", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u68_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u68_l1",
                    title = "Departemen, Instansi & Kelompok",
                    subtitle = "Kosakata 部门, 单位, 组",
                    grammarNote = "Latihan percakapan sehari-hari untuk 部门, 单位, 组.",
                    newWords = listOf(
                        Word("w68_1", "部门", "bùmén", "Departemen / divisi", "Kosakata", "你在哪个部门？", "Nǐ zài nǎge bùmén?", "Kamu di departemen mana?"),
                        Word("w68_2", "单位", "dānwèi", "Instansi / satuan", "Kosakata", "我的工作单位离家很近。", "Wǒde gōngzuò dānwèi líjiā hěn jìn.", "Tempat kerja saya sangat dekat dari rumah."),
                        Word("w68_3", "组", "zǔ", "Kelompok / tim", "Kosakata", "我的工作单位离家很近。", "Wǒde gōngzuò dānwèi líjiā hěn jìn.", "Tempat kerja saya sangat dekat dari rumah.")
                    ),
                    exercises = bab68Stage1Part1Exercises,
                    exercisesPart1 = bab68Stage1Part1Exercises,
                    exercisesPart2 = bab68Stage1Part2Exercises
                ),
                Lesson(
                    id = "u68_l2",
                    title = "Tanggung Jawab & Penanggung Jawab",
                    subtitle = "Kosakata 负责, 负责人, 责任",
                    grammarNote = "Latihan percakapan sehari-hari untuk 负责, 负责人, 责任.",
                    newWords = listOf(
                        Word("w68_4", "负责", "fùzé", "Bertanggung jawab", "Kosakata", "谁负责这件事？", "Shéi fùzé zhè jiànshì?", "Siapa yang bertanggung jawab atas hal ini?"),
                        Word("w68_5", "负责人", "fùzérén", "Penanggung jawab", "Kosakata", "他是这个项目的负责人。", "Tā shì zhège xiàngmù de fùzérén.", "Dia adalah penanggung jawab proyek ini."),
                        Word("w68_6", "责任", "zérèn", "Tanggung jawab", "Kosakata", "他是这个项目的负责人。", "Tā shì zhège xiàngmù de fùzérén.", "Dia adalah penanggung jawab proyek ini.")
                    ),
                    exercises = bab68Stage2Part1Exercises,
                    exercisesPart1 = bab68Stage2Part1Exercises,
                    exercisesPart2 = bab68Stage2Part2Exercises
                ),
                Lesson(
                    id = "u68_l3",
                    title = "Manajemen, Peraturan & Ketua Tim",
                    subtitle = "Kosakata 管理, 规定, 队长",
                    grammarNote = "Latihan percakapan sehari-hari untuk 管理, 规定, 队长.",
                    newWords = listOf(
                        Word("w68_7", "管理", "guǎnlǐ", "Mengelola / manajemen", "Kosakata", "他是我们队长。", "Tā shì wǒmen duìzhǎng.", "Dia adalah ketua tim kami."),
                        Word("w68_8", "规定", "guīdìng", "Peraturan / menetapkan", "Kosakata", "他很擅长管理大团队。", "Tā hěn shàncháng guǎnlǐ dà tuánduì.", "Dia sangat pandai mengelola tim besar."),
                        Word("w68_9", "队长", "duìzhǎng", "Ketua tim / kapten", "Kosakata", "他很擅长管理大团队。", "Tā hěn shàncháng guǎnlǐ dà tuánduì.", "Dia sangat pandai mengelola tim besar.")
                    ),
                    exercises = bab68Stage3Part1Exercises,
                    exercisesPart1 = bab68Stage3Part1Exercises,
                    exercisesPart2 = bab68Stage3Part2Exercises
                ),
                Lesson(
                    id = "u68_l4",
                    title = "Memeriksa & Mencari Data",
                    subtitle = "Kosakata 查看, 查找, 说明书",
                    grammarNote = "Latihan percakapan sehari-hari untuk 查看, 查找, 说明书.",
                    newWords = listOf(
                        Word("w68_10", "查看", "chákàn", "Memeriksa / melihat", "Kosakata", "请查看邮件。", "Qǐng chákàn yóujiàn.", "Silakan periksa email."),
                        Word("w68_11", "查找", "cházhǎo", "Mencari data", "Kosakata", "我正在电脑上查找资料。", "Wǒ zhèngzài diànnǎo shàng cházhǎo zīliào.", "Saya sedang mencari data di komputer."),
                        Word("w68_12", "说明书", "shuōmíngshū", "Buku petunjuk / manual", "Kosakata", "我正在电脑上查找资料。", "Wǒ zhèngzài diànnǎo shàng cházhǎo zīliào.", "Saya sedang mencari data di komputer.")
                    ),
                    exercises = bab68Stage4Part1Exercises,
                    exercisesPart1 = bab68Stage4Part1Exercises,
                    exercisesPart2 = bab68Stage4Part2Exercises
                ),
                Lesson(
                    id = "u68_l5",
                    title = "Pembagian & Penetapan",
                    subtitle = "Kosakata 部分, 分为, 定",
                    grammarNote = "Latihan percakapan sehari-hari untuk 部分, 分为, 定.",
                    newWords = listOf(
                        Word("w68_13", "部分", "bùfen", "Bagian / porsi", "Kosakata", "书分为三部分。", "Shū fēnwéi sān bùfen.", "Buku ini dibagi menjadi tiga bagian."),
                        Word("w68_14", "分为", "fēnwéi", "Dibagi menjadi", "Kosakata", "我们已经定了明天机票。", "Wǒmen yǐjīng dìng le míngtiān jīpiào.", "Kami sudah memesan tiket pesawat untuk besok."),
                        Word("w68_15", "定", "dìng", "Menetapkan / memesan", "Kosakata", "我们已经定了明天机票。", "Wǒmen yǐjīng dìng le míngtiān jīpiào.", "Kami sudah memesan tiket pesawat untuk besok.")
                    ),
                    exercises = bab68Stage5Part1Exercises,
                    exercisesPart1 = bab68Stage5Part1Exercises,
                    exercisesPart2 = bab68Stage5Part2Exercises
                ),
                Lesson(
                    id = "u68_l6",
                    title = "Langsung, Menunjuk & Apapun",
                    subtitle = "Kosakata 直接, 指, 任何",
                    grammarNote = "Latihan percakapan sehari-hari untuk 直接, 指, 任何.",
                    newWords = listOf(
                        Word("w68_16", "直接", "zhíjiē", "Langsung / lugas", "Kosakata", "你直接说吧。", "Nǐ zhíjiē shuō ba.", "Katakan saja langsung."),
                        Word("w68_17", "指", "zhǐ", "Menunjuk / merujuk", "Kosakata", "他指着地图给我看。", "Tā zhǐzhe dìtú gěi wǒ kàn.", "Dia menunjuk peta untuk memperlihatkannya padaku."),
                        Word("w68_18", "任何", "rènhé", "Apapun / sebarang", "Kosakata", "他指着地图给我看。", "Tā zhǐzhe dìtú gěi wǒ kàn.", "Dia menunjuk peta untuk memperlihatkannya padaku.")
                    ),
                    exercises = bab68Stage6Part1Exercises,
                    exercisesPart1 = bab68Stage6Part1Exercises,
                    exercisesPart2 = bab68Stage6Part2Exercises
                ),
                Lesson(
                    id = "u68_l7",
                    title = "Sejak Saat Itu & Siaran",
                    subtitle = "Kosakata 从此, 收听",
                    grammarNote = "Latihan percakapan sehari-hari untuk 从此, 收听.",
                    newWords = listOf(
                        Word("w68_19", "从此", "cóngcǐ", "Sejak saat itu", "Kosakata", "从此他很努力。", "Cóngcǐ tā hěn nǔlì.", "Sejak saat itu dia sangat giat."),
                        Word("w68_20", "收听", "shōutīng", "Mendengarkan siaran", "Kosakata", "欢迎大家收听今天的节目。", "Huānyíng dàjiā shōutīng jīntiān de jiémù.", "Selamat mendengarkan acara hari ini.")
                    ),
                    exercises = bab68Stage7Part1Exercises,
                    exercisesPart1 = bab68Stage7Part1Exercises,
                    exercisesPart2 = bab68Stage7Part2Exercises
                )
            )
        ),

        // BAB 69: Kinerja, Promosi & Profesionalisme (工作绩效、晋升发展与专业)
        UnitCourse(
            id = "unit_69",
            unitNumber = 69,
            title = "Kinerja & Profesionalisme",
            subtitle = "Efisiensi kerja, standar mutu, penghargaan, bonus kinerja, kefasihan, dan efektivitas tim",
            bannerTitle = "Kinerja & Profesionalisme",
            emoji = "🏆",
            level = "Level 69 (HSK 4)",
            story = stories.getOrElse(68) { stories.first() },
            nodes = listOf(
                PathNode("u69_n1", "Mengurus Pekerjaan & Proses", Color(0xFFFFB300), NodeIconType.CAP, isCompleted = false, lessonId = "u69_l1"),
                PathNode("u69_n2", "Penghargaan & Bonus", Color(0xFFFFB300), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u69_l2"),
                PathNode("u69_n3", "Hasil, Efek & Efektivitas", Color(0xFFFFB300), NodeIconType.CAP, isCompleted = false, lessonId = "u69_l3"),
                PathNode("u69_n4", "Fasih Berbahasa & Kelancaran", Color(0xFFFFB300), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u69_l4"),
                PathNode("u69_n5", "Standar, Langkah & Usulan", Color(0xFFFFB300), NodeIconType.CAP, isCompleted = false, lessonId = "u69_l5"),
                PathNode("u69_n6", "Segera & Jangan Melewatkan", Color(0xFFFFB300), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u69_l6"),
                PathNode("u69_n7", "Mengangkat Tangan & Kepala", Color(0xFFFFB300), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u69_l7"),
                PathNode("u69_n8", "Kuis Cerita Bab 69", Color(0xFFFFB300), NodeIconType.BOOK, isCompleted = false, lessonId = "u69_l1"),
                PathNode("u69_n9", "Review & Checkpoint Bab 69", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u69_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u69_l1",
                    title = "Mengurus Pekerjaan & Proses",
                    subtitle = "Kosakata 办理, 办事, 过程",
                    grammarNote = "Latihan percakapan sehari-hari untuk 办理, 办事, 过程.",
                    newWords = listOf(
                        Word("w69_1", "办理", "bànlǐ", "Mengurus / memproses", "Kosakata", "我去办理签证。", "Wǒ qù bànlǐ qiānzhèng.", "Saya pergi mengurus visa."),
                        Word("w69_2", "办事", "bànshì", "Mengurus pekerjaan", "Kosakata", "学习语言是长期的过程。", "Xuéxí yǔyán shì chángqī de guòchéng.", "Belajar bahasa adalah proses jangka panjang."),
                        Word("w69_3", "过程", "guòchéng", "Proses", "Kosakata", "学习语言是长期的过程。", "Xuéxí yǔyán shì chángqī de guòchéng.", "Belajar bahasa adalah proses jangka panjang.")
                    ),
                    exercises = bab69Stage1Part1Exercises,
                    exercisesPart1 = bab69Stage1Part1Exercises,
                    exercisesPart2 = bab69Stage1Part2Exercises
                ),
                Lesson(
                    id = "u69_l2",
                    title = "Penghargaan & Bonus",
                    subtitle = "Kosakata 奖, 获奖, 奖金",
                    grammarNote = "Latihan percakapan sehari-hari untuk 奖, 获奖, 奖金.",
                    newWords = listOf(
                        Word("w69_4", "奖", "jiǎng", "Penghargaan / hadiah", "Kosakata", "祝贺你获奖！", "Zhùhè nǐ huòjiǎng!", "Selamat meraih penghargaan!"),
                        Word("w69_5", "获奖", "huòjiǎng", "Meraih penghargaan", "Kosakata", "他的作品得了一等奖。", "Tāde zuòpǐn déle yī děng jiǎng.", "Karyanya meraih penghargaan juara pertama."),
                        Word("w69_6", "奖金", "jiǎngjīn", "Bonus / hadiah uang", "Kosakata", "他的作品得了一等奖。", "Tāde zuòpǐn déle yī děng jiǎng.", "Karyanya meraih penghargaan juara pertama.")
                    ),
                    exercises = bab69Stage2Part1Exercises,
                    exercisesPart1 = bab69Stage2Part1Exercises,
                    exercisesPart2 = bab69Stage2Part2Exercises
                ),
                Lesson(
                    id = "u69_l3",
                    title = "Hasil, Efek & Efektivitas",
                    subtitle = "Kosakata 结果, 效果, 有效",
                    grammarNote = "Latihan percakapan sehari-hari untuk 结果, 效果, 有效.",
                    newWords = listOf(
                        Word("w69_7", "结果", "jiéguǒ", "Hasil / akibatnya", "Kosakata", "结果很满意。", "Jiéguǒ hěn mǎnyì.", "Hasilnya sangat memuaskan."),
                        Word("w69_8", "效果", "xiàoguǒ", "Efek / hasil", "Kosakata", "这种药的效果非常好。", "Zhèzhǒng yào de xiàoguǒ fēicháng hǎo.", "Efek obat ini sangat bagus."),
                        Word("w69_9", "有效", "yǒuxiào", "Efektif / berlaku", "Kosakata", "这种药的效果非常好。", "Zhèzhǒng yào de xiàoguǒ fēicháng hǎo.", "Efek obat ini sangat bagus.")
                    ),
                    exercises = bab69Stage3Part1Exercises,
                    exercisesPart1 = bab69Stage3Part1Exercises,
                    exercisesPart2 = bab69Stage3Part2Exercises
                ),
                Lesson(
                    id = "u69_l4",
                    title = "Fasih Berbahasa & Kelancaran",
                    subtitle = "Kosakata 普通话, 流利, 顺利",
                    grammarNote = "Latihan percakapan sehari-hari untuk 普通话, 流利, 顺利.",
                    newWords = listOf(
                        Word("w69_10", "普通话", "pǔtōnghuà", "Bahasa Mandarin standar", "Kosakata", "他普通话很标准。", "Tā pǔtōnghuà hěn biāozhǔn.", "Bahasa Mandarin-nya sangat standar."),
                        Word("w69_11", "流利", "liúlì", "Fasih / lancar", "Kosakata", "她的中文说得非常流利。", "Tāde Zhōngwén shuōde fēicháng liúlì.", "Bahasa Mandarin-nya diucapkan dengan sangat fasih."),
                        Word("w69_12", "顺利", "shùnlì", "Lancar / sukses", "Kosakata", "她的中文说得非常流利。", "Tāde Zhōngwén shuōde fēicháng liúlì.", "Bahasa Mandarin-nya diucapkan dengan sangat fasih.")
                    ),
                    exercises = bab69Stage4Part1Exercises,
                    exercisesPart1 = bab69Stage4Part1Exercises,
                    exercisesPart2 = bab69Stage4Part2Exercises
                ),
                Lesson(
                    id = "u69_l5",
                    title = "Standar, Langkah & Usulan",
                    subtitle = "Kosakata 标准, 步, 提出",
                    grammarNote = "Latihan percakapan sehari-hari untuk 标准, 步, 提出.",
                    newWords = listOf(
                        Word("w69_13", "标准", "biāozhǔn", "Standar / baku", "Kosakata", "这是第一步。", "Zhèshì dì-yī bù.", "Ini adalah langkah pertama."),
                        Word("w69_14", "步", "bù", "Langkah / tahap", "Kosakata", "我们必须按照标准来工作。", "Wǒmen bìxū ànzhào biāozhǔn lái gōngzuò.", "Kita harus bekerja sesuai standar."),
                        Word("w69_15", "提出", "tíchū", "Mengajukan / mengusulkan", "Kosakata", "我们必须按照标准来工作。", "Wǒmen bìxū ànzhào biāozhǔn lái gōngzuò.", "Kita harus bekerja sesuai standar.")
                    ),
                    exercises = bab69Stage5Part1Exercises,
                    exercisesPart1 = bab69Stage5Part1Exercises,
                    exercisesPart2 = bab69Stage5Part2Exercises
                ),
                Lesson(
                    id = "u69_l6",
                    title = "Segera & Jangan Melewatkan",
                    subtitle = "Kosakata 赶紧, 错过, 果汁",
                    grammarNote = "Latihan percakapan sehari-hari untuk 赶紧, 错过, 果汁.",
                    newWords = listOf(
                        Word("w69_16", "赶紧", "gǎnjǐn", "Segera / cepat-cepat", "Kosakata", "赶紧出发吧！", "Gǎnjǐn chūfā ba!", "Ayo segera berangkat!"),
                        Word("w69_17", "错过", "cuòguò", "Melewatkan / ketinggalan", "Kosakata", "我喜欢喝新鲜的果汁。", "Wǒ xǐhuan hē xīnxiān de guǒzhī.", "Saya suka minum jus buah segar."),
                        Word("w69_18", "果汁", "guǒzhī", "Jus buah", "Kosakata", "我喜欢喝新鲜的果汁。", "Wǒ xǐhuan hē xīnxiān de guǒzhī.", "Saya suka minum jus buah segar.")
                    ),
                    exercises = bab69Stage6Part1Exercises,
                    exercisesPart1 = bab69Stage6Part1Exercises,
                    exercisesPart2 = bab69Stage6Part2Exercises
                ),
                Lesson(
                    id = "u69_l7",
                    title = "Mengangkat Tangan & Kepala",
                    subtitle = "Kosakata 举, 抬头",
                    grammarNote = "Latihan percakapan sehari-hari untuk 举, 抬头.",
                    newWords = listOf(
                        Word("w69_19", "举", "jǔ", "Mengangkat / beri contoh", "Kosakata", "有问题请举手。", "Yǒu wèntí qǐng jǔshǒu.", "Jika ada pertanyaan silakan angkat tangan."),
                        Word("w69_20", "抬头", "táitóu", "Mengangkat kepala", "Kosakata", "老师举了一个好例子。", "Lǎoshī jǔ le yīgè hǎo lìzi.", "Guru memberikan sebuah contoh yang bagus.")
                    ),
                    exercises = bab69Stage7Part1Exercises,
                    exercisesPart1 = bab69Stage7Part1Exercises,
                    exercisesPart2 = bab69Stage7Part2Exercises
                )
            )
        ),

        // BAB 70: Profesi, Industri & Layanan Publik (行业分工、职业群体与服务)
        UnitCourse(
            id = "unit_70",
            unitNumber = 70,
            title = "Profesi & Layanan Publik",
            subtitle = "Ragam profesi modern, koki, penyanyi, wartawan, pelatih, pengacara, staf, dan pelayanan publik",
            bannerTitle = "Profesi & Layanan Publik",
            emoji = "🧑‍🔧",
            level = "Level 70 (HSK 4)",
            story = stories.getOrElse(69) { stories.first() },
            nodes = listOf(
                PathNode("u70_n1", "Guru, Pelatih & Kurikulum", Color(0xFFEC407A), NodeIconType.CAP, isCompleted = false, lessonId = "u70_l1"),
                PathNode("u70_n2", "Polisi, Pengacara & Kedutaan", Color(0xFFEC407A), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u70_l2"),
                PathNode("u70_n3", "Penyanyi, Aktor & Wartawan", Color(0xFFEC407A), NodeIconType.CAP, isCompleted = false, lessonId = "u70_l3"),
                PathNode("u70_n4", "Koki, Pekerja & Kantin", Color(0xFFEC407A), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u70_l4"),
                PathNode("u70_n5", "Pelanggan, Anggota & Staf", Color(0xFFEC407A), NodeIconType.CAP, isCompleted = false, lessonId = "u70_l5"),
                PathNode("u70_n6", "Kisah Menyentuh & Makna Hidup", Color(0xFFEC407A), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u70_l6"),
                PathNode("u70_n7", "Bus Besar & Kegunaan", Color(0xFFEC407A), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u70_l7"),
                PathNode("u70_n8", "Kuis Cerita Bab 70", Color(0xFFEC407A), NodeIconType.BOOK, isCompleted = false, lessonId = "u70_l1"),
                PathNode("u70_n9", "Review & Checkpoint Bab 70", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u70_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u70_l1",
                    title = "Guru, Pelatih & Kurikulum",
                    subtitle = "Kosakata 教师, 教练, 课程",
                    grammarNote = "Latihan percakapan sehari-hari untuk 教师, 教练, 课程.",
                    newWords = listOf(
                        Word("w70_1", "教师", "jiàoshī", "Guru / pendidik", "Kosakata", "她是一名教师。", "Tā shì yīmíng jiàoshī.", "Dia adalah seorang guru."),
                        Word("w70_2", "教练", "jiàoliàn", "Pelatih", "Kosakata", "这学期的课程安排很满。", "Zhèxuéqī de kèchéng ānpái hěn mǎn.", "Jadwal mata kuliah semester ini sangat padat."),
                        Word("w70_3", "课程", "kèchéng", "Kurikulum / mata kuliah", "Kosakata", "这学期的课程安排很满。", "Zhèxuéqī de kèchéng ānpái hěn mǎn.", "Jadwal mata kuliah semester ini sangat padat.")
                    ),
                    exercises = bab70Stage1Part1Exercises,
                    exercisesPart1 = bab70Stage1Part1Exercises,
                    exercisesPart2 = bab70Stage1Part2Exercises
                ),
                Lesson(
                    id = "u70_l2",
                    title = "Polisi, Pengacara & Kedutaan",
                    subtitle = "Kosakata 警察, 律师, 使馆",
                    grammarNote = "Latihan percakapan sehari-hari untuk 警察, 律师, 使馆.",
                    newWords = listOf(
                        Word("w70_4", "警察", "jǐngchá", "Polisi", "Kosakata", "有困难找警察。", "Yǒu kùnnan zhǎo jǐngchá.", "Kalau ada kesulitan cari polisi."),
                        Word("w70_5", "律师", "lǜshī", "Pengacara", "Kosakata", "明天我去使馆办签证。", "Míngtiān wǒ qù shǐguǎn bàn qiānzhèng.", "Besok saya pergi ke kedutaan mengurus visa."),
                        Word("w70_6", "使馆", "shǐguǎn", "Kedutaan besar", "Kosakata", "明天我去使馆办签证。", "Míngtiān wǒ qù shǐguǎn bàn qiānzhèng.", "Besok saya pergi ke kedutaan mengurus visa.")
                    ),
                    exercises = bab70Stage2Part1Exercises,
                    exercisesPart1 = bab70Stage2Part1Exercises,
                    exercisesPart2 = bab70Stage2Part2Exercises
                ),
                Lesson(
                    id = "u70_l3",
                    title = "Penyanyi, Aktor & Wartawan",
                    subtitle = "Kosakata 歌手, 演员, 记者",
                    grammarNote = "Latihan percakapan sehari-hari untuk 歌手, 演员, 记者.",
                    newWords = listOf(
                        Word("w70_7", "歌手", "gēshǒu", "Penyanyi", "Kosakata", "她是有名歌手。", "Tā shì yǒumíng gēshǒu.", "Dia adalah penyanyi terkenal."),
                        Word("w70_8", "演员", "yǎnyuán", "Aktor / pemeran", "Kosakata", "这位演员的表演非常精彩。", "Zhèwèi yǎnyuán de biǎoyǎn fēicháng jīngcǎi.", "Akting aktor ini sangat memukau."),
                        Word("w70_9", "记者", "jìzhě", "Wartawan / reporter", "Kosakata", "这位演员的表演非常精彩。", "Zhèwèi yǎnyuán de biǎoyǎn fēicháng jīngcǎi.", "Akting aktor ini sangat memukau.")
                    ),
                    exercises = bab70Stage3Part1Exercises,
                    exercisesPart1 = bab70Stage3Part1Exercises,
                    exercisesPart2 = bab70Stage3Part2Exercises
                ),
                Lesson(
                    id = "u70_l4",
                    title = "Koki, Pekerja & Kantin",
                    subtitle = "Kosakata 厨师, 工人, 食堂",
                    grammarNote = "Latihan percakapan sehari-hari untuk 厨师, 工人, 食堂.",
                    newWords = listOf(
                        Word("w70_10", "厨师", "chúshī", "Koki / juru masak", "Kosakata", "我爸爸是厨师。", "Wǒ bàba shì chúshī.", "Ayah saya seorang koki."),
                        Word("w70_11", "工人", "gōngrén", "Pekerja / buruh", "Kosakata", "工厂的工人工作很辛苦。", "Gōngchǎng de gōngrén gōngzuò hěn xīnkǔ.", "Para pekerja pabrik bekerja sangat keras."),
                        Word("w70_12", "食堂", "shítáng", "Kantin / ruang makan", "Kosakata", "工厂的工人工作很辛苦。", "Gōngchǎng de gōngrén gōngzuò hěn xīnkǔ.", "Para pekerja pabrik bekerja sangat keras.")
                    ),
                    exercises = bab70Stage4Part1Exercises,
                    exercisesPart1 = bab70Stage4Part1Exercises,
                    exercisesPart2 = bab70Stage4Part2Exercises
                ),
                Lesson(
                    id = "u70_l5",
                    title = "Pelanggan, Anggota & Staf",
                    subtitle = "Kosakata 顾客, 会员, 人员",
                    grammarNote = "Latihan percakapan sehari-hari untuk 顾客, 会员, 人员.",
                    newWords = listOf(
                        Word("w70_13", "顾客", "gùkè", "Pelanggan", "Kosakata", "店里顾客很多。", "Diànlǐ gùkè hěn duō.", "Di toko ada banyak pelanggan."),
                        Word("w70_14", "会员", "huìyuán", "Anggota / member", "Kosakata", "工作人员的服务很好。", "Gōngzuò rényuán de fúwù hěn hǎo.", "Pelayanan para staf sangat baik."),
                        Word("w70_15", "人员", "rényuán", "Personel / staf", "Kosakata", "工作人员的服务很好。", "Gōngzuò rényuán de fúwù hěn hǎo.", "Pelayanan para staf sangat baik.")
                    ),
                    exercises = bab70Stage5Part1Exercises,
                    exercisesPart1 = bab70Stage5Part1Exercises,
                    exercisesPart2 = bab70Stage5Part2Exercises
                ),
                Lesson(
                    id = "u70_l6",
                    title = "Kisah Menyentuh & Makna Hidup",
                    subtitle = "Kosakata 感人, 人生, 值得",
                    grammarNote = "Latihan percakapan sehari-hari untuk 感人, 人生, 值得.",
                    newWords = listOf(
                        Word("w70_16", "感人", "gǎnrén", "Menyentuh hati", "Kosakata", "这个故事很感人。", "Zhège gùshi hěn gǎnrén.", "Cerita ini sangat menyentuh hati."),
                        Word("w70_17", "人生", "rénshēng", "Kehidupan manusia", "Kosakata", "每个人的人生都不一样。", "Měigè rénde rénshēng dōu bù yīyàng.", "Kehidupan setiap orang berbeda-beda."),
                        Word("w70_18", "值得", "zhídé", "Layak / pantas", "Kosakata", "每个人的人生都不一样。", "Měigè rénde rénshēng dōu bù yīyàng.", "Kehidupan setiap orang berbeda-beda.")
                    ),
                    exercises = bab70Stage6Part1Exercises,
                    exercisesPart1 = bab70Stage6Part1Exercises,
                    exercisesPart2 = bab70Stage6Part2Exercises
                ),
                Lesson(
                    id = "u70_l7",
                    title = "Bus Besar & Kegunaan",
                    subtitle = "Kosakata 大巴, 用来",
                    grammarNote = "Latihan percakapan sehari-hari untuk 大巴, 用来.",
                    newWords = listOf(
                        Word("w70_19", "大巴", "dàbā", "Bus besar", "Kosakata", "我们坐大巴去。", "Wǒmen zuò dàbā qù.", "Kita pergi naik bus besar."),
                        Word("w70_20", "用来", "yònglái", "Digunakan untuk", "Kosakata", "旅游大巴在门口等我们。", "Lǚyóu dàbā zài ménkǒu děng wǒmen.", "Bus wisata menunggu kita di depan pintu.")
                    ),
                    exercises = bab70Stage7Part1Exercises,
                    exercisesPart1 = bab70Stage7Part1Exercises,
                    exercisesPart2 = bab70Stage7Part2Exercises
                )
            )
        ),

        // BAB 71: Belanja, Harga & Transaksi Konsumen (消费购物、价格折扣与交易)
        UnitCourse(
            id = "unit_71",
            unitNumber = 71,
            title = "Belanja & Transaksi Konsumen",
            subtitle = "Diskon, negosiasi harga, biaya, pembayaran tunai/daring, pengiriman ekspres, dan kualitas produk",
            bannerTitle = "Belanja & Transaksi Konsumen",
            emoji = "🛍️",
            level = "Level 71 (HSK 4)",
            story = stories.getOrElse(70) { stories.first() },
            nodes = listOf(
                PathNode("u71_n1", "Berbelanja & Produk", Color(0xFF26C6DA), NodeIconType.CAP, isCompleted = false, lessonId = "u71_l1"),
                PathNode("u71_n2", "Harga, Diskon & Perbandingan", Color(0xFF26C6DA), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u71_l2"),
                PathNode("u71_n3", "Biaya & Gratis", Color(0xFF26C6DA), NodeIconType.CAP, isCompleted = false, lessonId = "u71_l3"),
                PathNode("u71_n4", "Membayar & Kasir", Color(0xFF26C6DA), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u71_l4"),
                PathNode("u71_n5", "Uang Receh, Barang & Pengiriman", Color(0xFF26C6DA), NodeIconType.CAP, isCompleted = false, lessonId = "u71_l5"),
                PathNode("u71_n6", "Harga Tinggi, Biaya & Sedikit", Color(0xFF26C6DA), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u71_l6"),
                PathNode("u71_n7", "Segera & Menghargai", Color(0xFF26C6DA), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u71_l7"),
                PathNode("u71_n8", "Kuis Cerita Bab 71", Color(0xFF26C6DA), NodeIconType.BOOK, isCompleted = false, lessonId = "u71_l1"),
                PathNode("u71_n9", "Review & Checkpoint Bab 71", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u71_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u71_l1",
                    title = "Berbelanja & Produk",
                    subtitle = "Kosakata 购物, 购买, 商品",
                    grammarNote = "Latihan percakapan sehari-hari untuk 购物, 购买, 商品.",
                    newWords = listOf(
                        Word("w71_1", "购物", "gòuwù", "Berbelanja", "Kosakata", "我喜欢网上购物。", "Wǒ xǐhuan wǎngshàng gòuwù.", "Saya suka berbelanja online."),
                        Word("w71_2", "购买", "gòumǎi", "Membeli", "Kosakata", "我想购买一台新电脑。", "Wǒ xiǎng gòumǎi yītái xīn diànnǎo.", "Saya ingin membeli sebuah komputer baru."),
                        Word("w71_3", "商品", "shāngpǐn", "Produk / komoditas", "Kosakata", "我想购买一台新电脑。", "Wǒ xiǎng gòumǎi yītái xīn diànnǎo.", "Saya ingin membeli sebuah komputer baru.")
                    ),
                    exercises = bab71Stage1Part1Exercises,
                    exercisesPart1 = bab71Stage1Part1Exercises,
                    exercisesPart2 = bab71Stage1Part2Exercises
                ),
                Lesson(
                    id = "u71_l2",
                    title = "Harga, Diskon & Perbandingan",
                    subtitle = "Kosakata 价格, 打折, 低价",
                    grammarNote = "Latihan percakapan sehari-hari untuk 价格, 打折, 低价.",
                    newWords = listOf(
                        Word("w71_4", "价格", "jiàgé", "Harga", "Kosakata", "今天商场打折。", "Jīntiān shāngchǎng dǎzhé.", "Hari ini mal sedang diskon."),
                        Word("w71_5", "打折", "dǎzhé", "Memberi diskon", "Kosakata", "他用低价买了一辆二手车。", "Tā yòng dījià mǎile yīliàng èrshǒuchē.", "Dia membeli mobil bekas dengan harga murah."),
                        Word("w71_6", "低价", "dījià", "Harga murah / rendah", "Kosakata", "他用低价买了一辆二手车。", "Tā yòng dījià mǎile yīliàng èrshǒuchē.", "Dia membeli mobil bekas dengan harga murah.")
                    ),
                    exercises = bab71Stage2Part1Exercises,
                    exercisesPart1 = bab71Stage2Part1Exercises,
                    exercisesPart2 = bab71Stage2Part2Exercises
                ),
                Lesson(
                    id = "u71_l3",
                    title = "Biaya & Gratis",
                    subtitle = "Kosakata 费用, 收费, 免费",
                    grammarNote = "Latihan percakapan sehari-hari untuk 费用, 收费, 免费.",
                    newWords = listOf(
                        Word("w71_7", "费用", "fèiyong", "Biaya / pengeluaran", "Kosakata", "这里停车免费。", "Zhèlǐ tíngchē miǎnfèi.", "Parkir di sini gratis."),
                        Word("w71_8", "收费", "shōufèi", "Memungut biaya", "Kosakata", "这次旅行的费用不高。", "Zhècì lǚxíng de fèiyong bù gāo.", "Biaya perjalanan kali ini tidak tinggi."),
                        Word("w71_9", "免费", "miǎnfèi", "Gratis", "Kosakata", "这次旅行的费用不高。", "Zhècì lǚxíng de fèiyong bù gāo.", "Biaya perjalanan kali ini tidak tinggi.")
                    ),
                    exercises = bab71Stage3Part1Exercises,
                    exercisesPart1 = bab71Stage3Part1Exercises,
                    exercisesPart2 = bab71Stage3Part2Exercises
                ),
                Lesson(
                    id = "u71_l4",
                    title = "Membayar & Kasir",
                    subtitle = "Kosakata 付, 结账, 现金",
                    grammarNote = "Latihan percakapan sehari-hari untuk 付, 结账, 现金.",
                    newWords = listOf(
                        Word("w71_10", "付", "fù", "Membayar", "Kosakata", "服务员，请结账。", "Fúwùyuán, qǐng jiézhàng.", "Pelayan, tolong bayar tagihannya."),
                        Word("w71_11", "结账", "jiézhàng", "Membayar tagihan / kasir", "Kosakata", "现在很少人出门带现金。", "Xiànzài hěnshǎo rén chūmén dài xiànjīn.", "Sekarang sedikit orang membawa uang tunai saat keluar."),
                        Word("w71_12", "现金", "xiànjīn", "Uang tunai", "Kosakata", "现在很少人出门带现金。", "Xiànzài hěnshǎo rén chūmén dài xiànjīn.", "Sekarang sedikit orang membawa uang tunai saat keluar.")
                    ),
                    exercises = bab71Stage4Part1Exercises,
                    exercisesPart1 = bab71Stage4Part1Exercises,
                    exercisesPart2 = bab71Stage4Part2Exercises
                ),
                Lesson(
                    id = "u71_l5",
                    title = "Uang Receh, Barang & Pengiriman",
                    subtitle = "Kosakata 零钱, 货, 快递",
                    grammarNote = "Latihan percakapan sehari-hari untuk 零钱, 货, 快递.",
                    newWords = listOf(
                        Word("w71_13", "零钱", "língqián", "Uang receh / kembalian", "Kosakata", "你有零钱吗？", "Nǐ yǒu língqián ma?", "Apakah kamu punya uang receh?"),
                        Word("w71_14", "货", "huò", "Barang / komoditas", "Kosakata", "这家店的货质量很好。", "Zhèjiā diàn de huò zhìliàng hěnhǎo.", "Kualitas barang di toko ini sangat bagus."),
                        Word("w71_15", "快递", "kuàidì", "Pengiriman ekspres", "Kosakata", "这家店的货质量很好。", "Zhèjiā diàn de huò zhìliàng hěnhǎo.", "Kualitas barang di toko ini sangat bagus.")
                    ),
                    exercises = bab71Stage5Part1Exercises,
                    exercisesPart1 = bab71Stage5Part1Exercises,
                    exercisesPart2 = bab71Stage5Part2Exercises
                ),
                Lesson(
                    id = "u71_l6",
                    title = "Harga Tinggi, Biaya & Sedikit",
                    subtitle = "Kosakata 高价, 费, 少量",
                    grammarNote = "Latihan percakapan sehari-hari untuk 高价, 费, 少量.",
                    newWords = listOf(
                        Word("w71_16", "高价", "gāojià", "Harga tinggi", "Kosakata", "这太费时间。", "Zhè tài fèi shíjiān.", "Ini terlalu menghabiskan waktu."),
                        Word("w71_17", "费", "fèi", "Biaya / menghabiskan", "Kosakata", "他花高价买了一幅名画。", "Tā huā gāojià mǎile yīfú mínghuà.", "Dia membeli sebuah lukisan terkenal dengan harga tinggi."),
                        Word("w71_18", "少量", "shǎoliàng", "Jumlah sedikit", "Kosakata", "他花高价买了一幅名画。", "Tā huā gāojià mǎile yīfú mínghuà.", "Dia membeli sebuah lukisan terkenal dengan harga tinggi.")
                    ),
                    exercises = bab71Stage6Part1Exercises,
                    exercisesPart1 = bab71Stage6Part1Exercises,
                    exercisesPart2 = bab71Stage6Part2Exercises
                ),
                Lesson(
                    id = "u71_l7",
                    title = "Segera & Menghargai",
                    subtitle = "Kosakata 赶快, 重视",
                    grammarNote = "Latihan percakapan sehari-hari untuk 赶快, 重视.",
                    newWords = listOf(
                        Word("w71_19", "赶快", "gǎnkuài", "Cepat-cepat / segera", "Kosakata", "赶快走吧！", "Gǎnkuài zǒu ba!", "Ayo cepat berangkat!"),
                        Word("w71_20", "重视", "zhòngshì", "Mementingkan / menghargai", "Kosakata", "快下雨了，我们赶快回家。", "Kuài xiàyǔ le, wǒmen gǎnkuài huíjiā.", "Sebentar lagi hujan, ayo cepat-cepat pulang.")
                    ),
                    exercises = bab71Stage7Part1Exercises,
                    exercisesPart1 = bab71Stage7Part1Exercises,
                    exercisesPart2 = bab71Stage7Part2Exercises
                )
            )
        ),

        // BAB 72: Keuangan Pribadi, Bank & Anggaran (理财储蓄、银行金融与预算)
        UnitCourse(
            id = "unit_72",
            unitNumber = 72,
            title = "Keuangan, Bank & Anggaran",
            subtitle = "Perbankan, tabungan, uang saku, pembayaran QR, efisiensi anggaran, dan ketepatan finansial",
            bannerTitle = "Keuangan, Bank & Anggaran",
            emoji = "🏦",
            level = "Level 72 (HSK 4)",
            story = stories.getOrElse(71) { stories.first() },
            nodes = listOf(
                PathNode("u72_n1", "Harga, Uang Saku & Biaya Sekolah", Color(0xFF66BB6A), NodeIconType.CAP, isCompleted = false, lessonId = "u72_l1"),
                PathNode("u72_n2", "Memindai QR, Pemborosan & Akurasi", Color(0xFF66BB6A), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u72_l2"),
                PathNode("u72_n3", "Memperoleh & Meraih", Color(0xFF66BB6A), NodeIconType.CAP, isCompleted = false, lessonId = "u72_l3"),
                PathNode("u72_n4", "Memasuki, Melaksanakan & Berbagai Tempat", Color(0xFF66BB6A), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u72_l4"),
                PathNode("u72_n5", "Menarik, Memukau & Romantis", Color(0xFF66BB6A), NodeIconType.CAP, isCompleted = false, lessonId = "u72_l5"),
                PathNode("u72_n6", "Jalan Santai, Transit & Kehidupan", Color(0xFF66BB6A), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u72_l6"),
                PathNode("u72_n7", "Memberi Contoh & Sengaja", Color(0xFF66BB6A), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u72_l7"),
                PathNode("u72_n8", "Kuis Cerita Bab 72", Color(0xFF66BB6A), NodeIconType.BOOK, isCompleted = false, lessonId = "u72_l1"),
                PathNode("u72_n9", "Review & Checkpoint Bab 72", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u72_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u72_l1",
                    title = "Harga, Uang Saku & Biaya Sekolah",
                    subtitle = "Kosakata 价钱, 零花钱, 学费",
                    grammarNote = "Latihan percakapan sehari-hari untuk 价钱, 零花钱, 学费.",
                    newWords = listOf(
                        Word("w72_1", "价钱", "jiàqián", "Harga", "Kosakata", "这个价钱很便宜。", "Zhège jiàqián hěn piányi.", "Harga ini sangat murah."),
                        Word("w72_2", "零花钱", "línghuāqián", "Uang saku", "Kosakata", "今年大学的学费涨了。", "Jīnnián dàxué de xuéfèi zhǎng le.", "Biaya kuliah tahun ini naik."),
                        Word("w72_3", "学费", "xuéfèi", "Biaya pendidikan / SPP", "Kosakata", "今年大学的学费涨了。", "Jīnnián dàxué de xuéfèi zhǎng le.", "Biaya kuliah tahun ini naik.")
                    ),
                    exercises = bab72Stage1Part1Exercises,
                    exercisesPart1 = bab72Stage1Part1Exercises,
                    exercisesPart2 = bab72Stage1Part2Exercises
                ),
                Lesson(
                    id = "u72_l2",
                    title = "Memindai QR, Pemborosan & Akurasi",
                    subtitle = "Kosakata 扫码, 浪费, 准确",
                    grammarNote = "Latihan percakapan sehari-hari untuk 扫码, 浪费, 准确.",
                    newWords = listOf(
                        Word("w72_4", "扫码", "sǎomǎ", "Memindai kode QR", "Kosakata", "请扫码付款。", "Qǐng sǎomǎ fùkuǎn.", "Silakan pindai kode QR untuk membayar."),
                        Word("w72_5", "浪费", "làngfèi", "Memboroskan", "Kosakata", "你的回答非常准确。", "Nǐde huídá fēicháng zhǔnquè.", "Jawabanmu sangat akurat."),
                        Word("w72_6", "准确", "zhǔnquè", "Akurat / tepat", "Kosakata", "你的回答非常准确。", "Nǐde huídá fēicháng zhǔnquè.", "Jawabanmu sangat akurat.")
                    ),
                    exercises = bab72Stage2Part1Exercises,
                    exercisesPart1 = bab72Stage2Part1Exercises,
                    exercisesPart2 = bab72Stage2Part2Exercises
                ),
                Lesson(
                    id = "u72_l3",
                    title = "Memperoleh & Meraih",
                    subtitle = "Kosakata 获取, 取得, 加快",
                    grammarNote = "Latihan percakapan sehari-hari untuk 获取, 取得, 加快.",
                    newWords = listOf(
                        Word("w72_7", "获取", "huòqǔ", "Memperoleh / mendapatkan", "Kosakata", "她取得了好成绩。", "Tā qǔdé le hǎo chéngjì.", "Dia meraih nilai yang bagus."),
                        Word("w72_8", "取得", "qǔdé", "Meraih / memperoleh", "Kosakata", "我们在网上获取很多信息。", "Wǒmen zài wǎngshàng huòqǔ hěnduō xìnxī.", "Kita memperoleh banyak informasi di internet."),
                        Word("w72_9", "加快", "jiākuài", "Mempercepat", "Kosakata", "我们在网上获取很多信息。", "Wǒmen zài wǎngshàng huòqǔ hěnduō xìnxī.", "Kita memperoleh banyak informasi di internet.")
                    ),
                    exercises = bab72Stage3Part1Exercises,
                    exercisesPart1 = bab72Stage3Part1Exercises,
                    exercisesPart2 = bab72Stage3Part2Exercises
                ),
                Lesson(
                    id = "u72_l4",
                    title = "Memasuki, Melaksanakan & Berbagai Tempat",
                    subtitle = "Kosakata 进入, 进行, 各地",
                    grammarNote = "Latihan percakapan sehari-hari untuk 进入, 进行, 各地.",
                    newWords = listOf(
                        Word("w72_10", "进入", "jìnrù", "Memasuki / masuk", "Kosakata", "请进入会议室。", "Qǐng jìnrù huìyìshì.", "Silakan masuk ke ruang rapat."),
                        Word("w72_11", "进行", "jìnxíng", "Melaksanakan / berlangsung", "Kosakata", "全国各地游客都来这里。", "Quánguó gèdì yóukè dōu lái zhèlǐ.", "Wisatawan dari berbagai tempat datang ke sini."),
                        Word("w72_12", "各地", "gèdì", "Berbagai tempat", "Kosakata", "全国各地游客都来这里。", "Quánguó gèdì yóukè dōu lái zhèlǐ.", "Wisatawan dari berbagai tempat datang ke sini.")
                    ),
                    exercises = bab72Stage4Part1Exercises,
                    exercisesPart1 = bab72Stage4Part1Exercises,
                    exercisesPart2 = bab72Stage4Part2Exercises
                ),
                Lesson(
                    id = "u72_l5",
                    title = "Menarik, Memukau & Romantis",
                    subtitle = "Kosakata 有趣, 精彩, 浪漫",
                    grammarNote = "Latihan percakapan sehari-hari untuk 有趣, 精彩, 浪漫.",
                    newWords = listOf(
                        Word("w72_13", "有趣", "yǒuqù", "Menarik / menyenangkan", "Kosakata", "这个故事很有趣。", "Zhège gùshi hěn yǒuqù.", "Cerita ini sangat menarik."),
                        Word("w72_14", "精彩", "jīngcǎi", "Memukau / cemerlang", "Kosakata", "昨晚的足球比赛非常精彩。", "Zuówǎn de zúqiú bǐsài fēicháng jīngcǎi.", "Pertandingan sepak bola semalam sangat memukau."),
                        Word("w72_15", "浪漫", "làngmàn", "Romantis", "Kosakata", "昨晚的足球比赛非常精彩。", "Zuówǎn de zúqiú bǐsài fēicháng jīngcǎi.", "Pertandingan sepak bola semalam sangat memukau.")
                    ),
                    exercises = bab72Stage5Part1Exercises,
                    exercisesPart1 = bab72Stage5Part1Exercises,
                    exercisesPart2 = bab72Stage5Part2Exercises
                ),
                Lesson(
                    id = "u72_l6",
                    title = "Jalan Santai, Transit & Kehidupan",
                    subtitle = "Kosakata 散步, 换乘, 生命",
                    grammarNote = "Latihan percakapan sehari-hari untuk 散步, 换乘, 生命.",
                    newWords = listOf(
                        Word("w72_16", "散步", "sànbù", "Berjalan-jalan santai", "Kosakata", "晚饭后去散步。", "Wǎnfàn hòu qù sànbù.", "Setelah makan malam pergi jalan santai."),
                        Word("w72_17", "换乘", "huànchéng", "Transit / pindah kendaraan", "Kosakata", "我们要珍惜自己的生命。", "Wǒmen yào zhēnxī zìjǐde shēngmìng.", "Kita harus menghargai kehidupan kita sendiri."),
                        Word("w72_18", "生命", "shēngmìng", "Kehidupan / nyawa", "Kosakata", "我们要珍惜自己的生命。", "Wǒmen yào zhēnxī zìjǐde shēngmìng.", "Kita harus menghargai kehidupan kita sendiri.")
                    ),
                    exercises = bab72Stage6Part1Exercises,
                    exercisesPart1 = bab72Stage6Part1Exercises,
                    exercisesPart2 = bab72Stage6Part2Exercises
                ),
                Lesson(
                    id = "u72_l7",
                    title = "Memberi Contoh & Sengaja",
                    subtitle = "Kosakata 举例, 故意",
                    grammarNote = "Latihan percakapan sehari-hari untuk 举例, 故意.",
                    newWords = listOf(
                        Word("w72_19", "举例", "jǔlì", "Memberi contoh", "Kosakata", "请举例说明。", "Qǐng jǔlì shuōmíng.", "Tolong jelaskan dengan memberi contoh."),
                        Word("w72_20", "故意", "gùyì", "Sengaja", "Kosakata", "老师喜欢用举例来讲课。", "Lǎoshī xǐhuan yòng jǔlì lái jiǎngkè.", "Guru suka mengajar dengan memberi contoh.")
                    ),
                    exercises = bab72Stage7Part1Exercises,
                    exercisesPart1 = bab72Stage7Part1Exercises,
                    exercisesPart2 = bab72Stage7Part2Exercises
                )
            )
        ),

        // BAB 73: Perusahaan, Pasar & Pemasaran (企业运营、市场竞争与营销)
        UnitCourse(
            id = "unit_73",
            unitNumber = 73,
            title = "Perusahaan & Pemasaran",
            subtitle = "Strategi pasar, iklan kreatif, persaingan sehat, perdagangan Asia, profit, dan nilai bisnis",
            bannerTitle = "Perusahaan & Pemasaran",
            emoji = "📈",
            level = "Level 73 (HSK 4)",
            story = stories.getOrElse(72) { stories.first() },
            nodes = listOf(
                PathNode("u73_n1", "Bisnis, Pasar & Keuntungan", Color(0xFFFFA726), NodeIconType.CAP, isCompleted = false, lessonId = "u73_l1"),
                PathNode("u73_n2", "Iklan, Menarik Minat & Persaingan", Color(0xFFFFA726), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u73_l2"),
                PathNode("u73_n3", "Menyediakan, Memperoleh & Beragam", Color(0xFFFFA726), NodeIconType.CAP, isCompleted = false, lessonId = "u73_l3"),
                PathNode("u73_n4", "Jangan Menyerah & Hasil Akhir", Color(0xFFFFA726), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u73_l4"),
                PathNode("u73_n5", "Asia, Memiliki & Pemuda", Color(0xFFFFA726), NodeIconType.CAP, isCompleted = false, lessonId = "u73_l5"),
                PathNode("u73_n6", "Biskuit, Yogurt & Lapangan", Color(0xFFFFA726), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u73_l6"),
                PathNode("u73_n7", "Mengangguk & Mendorong", Color(0xFFFFA726), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u73_l7"),
                PathNode("u73_n8", "Kuis Cerita Bab 73", Color(0xFFFFA726), NodeIconType.BOOK, isCompleted = false, lessonId = "u73_l1"),
                PathNode("u73_n9", "Review & Checkpoint Bab 73", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u73_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u73_l1",
                    title = "Bisnis, Pasar & Keuntungan",
                    subtitle = "Kosakata 生意, 市场, 赚",
                    grammarNote = "Latihan percakapan sehari-hari untuk 生意, 市场, 赚.",
                    newWords = listOf(
                        Word("w73_1", "生意", "shēngyi", "Bisnis / dagang", "Kosakata", "他的生意很好。", "Tāde shēngyi hěn hǎo.", "Bisnisnya sangat lancar."),
                        Word("w73_2", "市场", "shìchǎng", "Pasar", "Kosakata", "这种产品在市场很受欢迎。", "Zhèzhǒng chǎnpǐn zài shìchǎng hěn shòuhuānyíng.", "Produk ini sangat diminati di pasar."),
                        Word("w73_3", "赚", "zhuàn", "Menghasilkan untung", "Kosakata", "这种产品在市场很受欢迎。", "Zhèzhǒng chǎnpǐn zài shìchǎng hěn shòuhuānyíng.", "Produk ini sangat diminati di pasar.")
                    ),
                    exercises = bab73Stage1Part1Exercises,
                    exercisesPart1 = bab73Stage1Part1Exercises,
                    exercisesPart2 = bab73Stage1Part2Exercises
                ),
                Lesson(
                    id = "u73_l2",
                    title = "Iklan, Menarik Minat & Persaingan",
                    subtitle = "Kosakata 广告, 吸引, 竞争",
                    grammarNote = "Latihan percakapan sehari-hari untuk 广告, 吸引, 竞争.",
                    newWords = listOf(
                        Word("w73_4", "广告", "guǎnggào", "Iklan", "Kosakata", "这个广告很有趣。", "Zhège guǎnggào hěn yǒuqù.", "Iklan ini sangat menarik."),
                        Word("w73_5", "吸引", "xīyǐn", "Menarik minat", "Kosakata", "新产品吸引了很多顾客。", "Xīn chǎnpǐn xīyǐn le hěnduō gùkè.", "Produk baru menarik banyak pelanggan."),
                        Word("w73_6", "竞争", "jìngzhēng", "Bersaing / kompetisi", "Kosakata", "新产品吸引了很多顾客。", "Xīn chǎnpǐn xīyǐn le hěnduō gùkè.", "Produk baru menarik banyak pelanggan.")
                    ),
                    exercises = bab73Stage2Part1Exercises,
                    exercisesPart1 = bab73Stage2Part1Exercises,
                    exercisesPart2 = bab73Stage2Part2Exercises
                ),
                Lesson(
                    id = "u73_l3",
                    title = "Menyediakan, Memperoleh & Beragam",
                    subtitle = "Kosakata 提供, 获得, 多样",
                    grammarNote = "Latihan percakapan sehari-hari untuk 提供, 获得, 多样.",
                    newWords = listOf(
                        Word("w73_7", "提供", "tígōng", "Menyediakan / menawarkan", "Kosakata", "酒店提供免费早餐。", "Jiǔdiàn tígōng miǎnfèi zǎocān.", "Hotel menyediakan sarapan gratis."),
                        Word("w73_8", "获得", "huòdé", "Memperoleh / meraih", "Kosakata", "他努力获得了大家的认可。", "Tā nǔlì huòdé le dàjiāde rènkě.", "Dia berusaha keras memperoleh pengakuan semua orang."),
                        Word("w73_9", "多样", "duōyàng", "Beragam / bervariasi", "Kosakata", "他努力获得了大家的认可。", "Tā nǔlì huòdé le dàjiāde rènkě.", "Dia berusaha keras memperoleh pengakuan semua orang.")
                    ),
                    exercises = bab73Stage3Part1Exercises,
                    exercisesPart1 = bab73Stage3Part1Exercises,
                    exercisesPart2 = bab73Stage3Part2Exercises
                ),
                Lesson(
                    id = "u73_l4",
                    title = "Jangan Menyerah & Hasil Akhir",
                    subtitle = "Kosakata 放弃, 最终, 低于",
                    grammarNote = "Latihan percakapan sehari-hari untuk 放弃, 最终, 低于.",
                    newWords = listOf(
                        Word("w73_10", "放弃", "fàngqì", "Menyerah", "Kosakata", "永远不要放弃！", "Yǒngyuǎn bùyào fàngqì!", "Jangan pernah menyerah!"),
                        Word("w73_11", "最终", "zuìzhōng", "Akhirnya / final", "Kosakata", "今天的气温低于零度。", "Jīntiān de qìwēn dīyú língdù.", "Suhu udara hari ini lebih rendah dari nol derajat."),
                        Word("w73_12", "低于", "dīyú", "Lebih rendah dari", "Kosakata", "今天的气温低于零度。", "Jīntiān de qìwēn dīyú língdù.", "Suhu udara hari ini lebih rendah dari nol derajat.")
                    ),
                    exercises = bab73Stage4Part1Exercises,
                    exercisesPart1 = bab73Stage4Part1Exercises,
                    exercisesPart2 = bab73Stage4Part2Exercises
                ),
                Lesson(
                    id = "u73_l5",
                    title = "Asia, Memiliki & Pemuda",
                    subtitle = "Kosakata 亚洲, 有着, 小伙子",
                    grammarNote = "Latihan percakapan sehari-hari untuk 亚洲, 有着, 小伙子.",
                    newWords = listOf(
                        Word("w73_13", "亚洲", "Yàzhōu", "Asia", "Kosakata", "中国在亚洲。", "Zhōngguó zài Yàzhōu.", "Tiongkok berada di Asia."),
                        Word("w73_14", "有着", "yǒuzhe", "Memiliki / mempunyai", "Kosakata", "这座城市有着悠久的历史。", "Zhèzuò chéngshì yǒuzhe yōujiǔ de lìshǐ.", "Kota ini memiliki sejarah yang panjang."),
                        Word("w73_15", "小伙子", "xiǎohuǒzi", "Pemuda / anak muda", "Kosakata", "这座城市有着悠久的历史。", "Zhèzuò chéngshì yǒuzhe yōujiǔ de lìshǐ.", "Kota ini memiliki sejarah yang panjang.")
                    ),
                    exercises = bab73Stage5Part1Exercises,
                    exercisesPart1 = bab73Stage5Part1Exercises,
                    exercisesPart2 = bab73Stage5Part2Exercises
                ),
                Lesson(
                    id = "u73_l6",
                    title = "Biskuit, Yogurt & Lapangan",
                    subtitle = "Kosakata 饼干, 酸奶, 操场",
                    grammarNote = "Latihan percakapan sehari-hari untuk 饼干, 酸奶, 操场.",
                    newWords = listOf(
                        Word("w73_16", "饼干", "bǐnggān", "Biskuit", "Kosakata", "我喜欢喝酸奶。", "Wǒ xǐhuan hē suānnǎi.", "Saya suka minum yogurt."),
                        Word("w73_17", "酸奶", "suānnǎi", "Yogurt", "Kosakata", "饿了可以先吃点饼干。", "Èle kěyǐ xiān chī diǎn bǐnggān.", "Kalau lapar bisa makan sedikit biskuit dulu."),
                        Word("w73_18", "操场", "cāochǎng", "Lapangan olahraga", "Kosakata", "饿了可以先吃点饼干。", "Èle kěyǐ xiān chī diǎn bǐnggān.", "Kalau lapar bisa makan sedikit biskuit dulu.")
                    ),
                    exercises = bab73Stage6Part1Exercises,
                    exercisesPart1 = bab73Stage6Part1Exercises,
                    exercisesPart2 = bab73Stage6Part2Exercises
                ),
                Lesson(
                    id = "u73_l7",
                    title = "Mengangguk & Mendorong",
                    subtitle = "Kosakata 点头, 推",
                    grammarNote = "Latihan percakapan sehari-hari untuk 点头, 推.",
                    newWords = listOf(
                        Word("w73_19", "点头", "diǎntóu", "Mengangguk", "Kosakata", "他微笑着点头。", "Tā wēixiàozhe diǎntóu.", "Dia mengangguk sambil tersenyum."),
                        Word("w73_20", "推", "tuī", "Mendorong", "Kosakata", "听了我的话，她点头同意了。", "Tīngle wǒdehuà, tā diǎntóu tóngyì le.", "Mendengar ucapanku, dia mengangguk setuju.")
                    ),
                    exercises = bab73Stage7Part1Exercises,
                    exercisesPart1 = bab73Stage7Part1Exercises,
                    exercisesPart2 = bab73Stage7Part2Exercises
                )
            )
        ),

        // BAB 74: Kualitas Produk, Merek & Produksi (产品质量、品牌口碑与生产)
        UnitCourse(
            id = "unit_74",
            unitNumber = 74,
            title = "Kualitas Produk & Merek",
            subtitle = "Bahan baku, kontrol mutu, spesifikasi fisik, merek dagang, evaluasi cacat, dan jaminan kualitas",
            bannerTitle = "Kualitas Produk & Merek",
            emoji = "🏭",
            level = "Level 74 (HSK 4)",
            story = stories.getOrElse(73) { stories.first() },
            nodes = listOf(
                PathNode("u74_n1", "Kualitas, Jaminan & Kekurangan", Color(0xFF8D6E63), NodeIconType.CAP, isCompleted = false, lessonId = "u74_l1"),
                PathNode("u74_n2", "Merek, Papan Tanda & Palsu", Color(0xFF8D6E63), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u74_l2"),
                PathNode("u74_n3", "Bahan, Plastik & Menghasilkan", Color(0xFF8D6E63), NodeIconType.CAP, isCompleted = false, lessonId = "u74_l3"),
                PathNode("u74_n4", "Bermacam-macam, Mengukur & Tebal", Color(0xFF8D6E63), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u74_l4"),
                PathNode("u74_n5", "Ringan, Santai & Tidak Nyaman", Color(0xFF8D6E63), NodeIconType.CAP, isCompleted = false, lessonId = "u74_l5"),
                PathNode("u74_n6", "Tas Ransel, Sepatu Kulit & Angpao", Color(0xFF8D6E63), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u74_l6"),
                PathNode("u74_n7", "Berdiskusi & Minuman Soda", Color(0xFF8D6E63), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u74_l7"),
                PathNode("u74_n8", "Kuis Cerita Bab 74", Color(0xFF8D6E63), NodeIconType.BOOK, isCompleted = false, lessonId = "u74_l1"),
                PathNode("u74_n9", "Review & Checkpoint Bab 74", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u74_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u74_l1",
                    title = "Kualitas, Jaminan & Kekurangan",
                    subtitle = "Kosakata 质量, 保证, 缺点",
                    grammarNote = "Latihan percakapan sehari-hari untuk 质量, 保证, 缺点.",
                    newWords = listOf(
                        Word("w74_1", "质量", "zhìliàng", "Kualitas / mutu", "Kosakata", "这个质量很好。", "Zhège zhìliàng hěn hǎo.", "Kualitas ini sangat bagus."),
                        Word("w74_2", "保证", "bǎozhèng", "Menjamin / jaminan", "Kosakata", "每个人都有优点和缺点。", "Měigèrén dōu yǒu yōudiǎn hé quēdiǎn.", "Setiap orang memiliki kelebihan dan kekurangan."),
                        Word("w74_3", "缺点", "quēdiǎn", "Kekurangan / cacat", "Kosakata", "每个人都有优点和缺点。", "Měigèrén dōu yǒu yōudiǎn hé quēdiǎn.", "Setiap orang memiliki kelebihan dan kekurangan.")
                    ),
                    exercises = bab74Stage1Part1Exercises,
                    exercisesPart1 = bab74Stage1Part1Exercises,
                    exercisesPart2 = bab74Stage1Part2Exercises
                ),
                Lesson(
                    id = "u74_l2",
                    title = "Merek, Papan Tanda & Palsu",
                    subtitle = "Kosakata 牌, 牌子, 假",
                    grammarNote = "Latihan percakapan sehari-hari untuk 牌, 牌子, 假.",
                    newWords = listOf(
                        Word("w74_4", "牌", "pái", "Papan tanda / medali", "Kosakata", "这是什么牌子？", "Zhèshì shénme páizi?", "Ini merek apa?"),
                        Word("w74_5", "牌子", "páizi", "Merek / label", "Kosakata", "他在比赛中得了一块金牌。", "Tā zài bǐsàizhōng déle yīkuài jīnpái.", "Dia meraih sebuah medali emas dalam pertandingan."),
                        Word("w74_6", "假", "jiǎ", "Palsu / tiruan", "Kosakata", "他在比赛中得了一块金牌。", "Tā zài bǐsàizhōng déle yīkuài jīnpái.", "Dia meraih sebuah medali emas dalam pertandingan.")
                    ),
                    exercises = bab74Stage2Part1Exercises,
                    exercisesPart1 = bab74Stage2Part1Exercises,
                    exercisesPart2 = bab74Stage2Part2Exercises
                ),
                Lesson(
                    id = "u74_l3",
                    title = "Bahan, Plastik & Menghasilkan",
                    subtitle = "Kosakata 材料, 塑料, 产生",
                    grammarNote = "Latihan percakapan sehari-hari untuk 材料, 塑料, 产生.",
                    newWords = listOf(
                        Word("w74_7", "材料", "cáiliào", "Bahan / materi", "Kosakata", "减少使用塑料袋。", "Jiǎnshǎo shǐyòng sùliào dài.", "Kurangi penggunaan kantong plastik."),
                        Word("w74_8", "塑料", "sùliào", "Plastik", "Kosakata", "这件事产生了很大影响。", "Zhèjiànshì chǎnshēng le hěndà yǐngxiǎng.", "Hal ini menimbulkan pengaruh yang sangat besar."),
                        Word("w74_9", "产生", "chǎnshēng", "Menghasilkan / muncul", "Kosakata", "这件事产生了很大影响。", "Zhèjiànshì chǎnshēng le hěndà yǐngxiǎng.", "Hal ini menimbulkan pengaruh yang sangat besar.")
                    ),
                    exercises = bab74Stage3Part1Exercises,
                    exercisesPart1 = bab74Stage3Part1Exercises,
                    exercisesPart2 = bab74Stage3Part2Exercises
                ),
                Lesson(
                    id = "u74_l4",
                    title = "Bermacam-macam, Mengukur & Tebal",
                    subtitle = "Kosakata 各种, 量, 厚",
                    grammarNote = "Latihan percakapan sehari-hari untuk 各种, 量, 厚.",
                    newWords = listOf(
                        Word("w74_10", "各种", "gèzhǒng", "Bermacam-macam", "Kosakata", "这本书很厚。", "Zhèběn shū hěn hòu.", "Buku ini sangat tebal."),
                        Word("w74_11", "量", "liáng", "Mengukur", "Kosakata", "超市里有各种新鲜水果。", "Chāoshì lǐ yǒu gèzhǒng xīnxiān shuǐguǒ.", "Di supermarket ada bermacam-macam buah segar."),
                        Word("w74_12", "厚", "hòu", "Tebal", "Kosakata", "超市里有各种新鲜水果。", "Chāoshì lǐ yǒu gèzhǒng xīnxiān shuǐguǒ.", "Di supermarket ada bermacam-macam buah segar.")
                    ),
                    exercises = bab74Stage4Part1Exercises,
                    exercisesPart1 = bab74Stage4Part1Exercises,
                    exercisesPart2 = bab74Stage4Part2Exercises
                ),
                Lesson(
                    id = "u74_l5",
                    title = "Ringan, Santai & Tidak Nyaman",
                    subtitle = "Kosakata 轻, 轻松, 难受",
                    grammarNote = "Latihan percakapan sehari-hari untuk 轻, 轻松, 难受.",
                    newWords = listOf(
                        Word("w74_13", "轻", "qīng", "Ringan / lembut", "Kosakata", "这个箱子很轻。", "Zhège xiāngzi hěn qīng.", "Koper ini sangat ringan."),
                        Word("w74_14", "轻松", "qīngsōng", "Santai / ringan", "Kosakata", "考完试后我觉得非常轻松。", "Kǎowánshì hòu wǒ juéde fēicháng qīngsōng.", "Setelah selesai ujian saya merasa sangat lega."),
                        Word("w74_15", "难受", "nánshòu", "Tidak nyaman / sakit", "Kosakata", "考完试后我觉得非常轻松。", "Kǎowánshì hòu wǒ juéde fēicháng qīngsōng.", "Setelah selesai ujian saya merasa sangat lega.")
                    ),
                    exercises = bab74Stage5Part1Exercises,
                    exercisesPart1 = bab74Stage5Part1Exercises,
                    exercisesPart2 = bab74Stage5Part2Exercises
                ),
                Lesson(
                    id = "u74_l6",
                    title = "Tas Ransel, Sepatu Kulit & Angpao",
                    subtitle = "Kosakata 背包, 皮鞋, 红包",
                    grammarNote = "Latihan percakapan sehari-hari untuk 背包, 皮鞋, 红包.",
                    newWords = listOf(
                        Word("w74_16", "背包", "bēibāo", "Tas ransel", "Kosakata", "我的背包很重。", "Wǒde bēibāo hěn zhòng.", "Tas ransel saya sangat berat."),
                        Word("w74_17", "皮鞋", "píxié", "Sepatu kulit", "Kosakata", "他穿着一双黑色皮鞋。", "Tā chuānzhe yīshuāng hēisè píxié.", "Dia memakai sepasang sepatu kulit hitam."),
                        Word("w74_18", "红包", "hóngbāo", "Amplop merah / angpao", "Kosakata", "他穿着一双黑色皮鞋。", "Tā chuānzhe yīshuāng hēisè píxié.", "Dia memakai sepasang sepatu kulit hitam.")
                    ),
                    exercises = bab74Stage6Part1Exercises,
                    exercisesPart1 = bab74Stage6Part1Exercises,
                    exercisesPart2 = bab74Stage6Part2Exercises
                ),
                Lesson(
                    id = "u74_l7",
                    title = "Berdiskusi & Minuman Soda",
                    subtitle = "Kosakata 商量, 汽水",
                    grammarNote = "Latihan percakapan sehari-hari untuk 商量, 汽水.",
                    newWords = listOf(
                        Word("w74_19", "商量", "shāngliang", "Berdiskusi / berunding", "Kosakata", "我们商量一下。", "Wǒmen shāngliang yīxià.", "Mari kita diskusikan sebentar."),
                        Word("w74_20", "汽水", "qìshuǐ", "Minuman soda", "Kosakata", "这件事我要和家人商量。", "Zhèjiànshì wǒ yào hé jiārén shāngliang.", "Hal ini harus saya diskusikan dengan keluarga.")
                    ),
                    exercises = bab74Stage7Part1Exercises,
                    exercisesPart1 = bab74Stage7Part1Exercises,
                    exercisesPart2 = bab74Stage7Part2Exercises
                )
            )
        ),

        // BAB 75: Investasi, Pendapatan & Pembangunan Ekonomi (经济贸易、收入增长与发展)
        UnitCourse(
            id = "unit_75",
            unitNumber = 75,
            title = "Ekonomi & Pertumbuhan",
            subtitle = "Ekonomi makro, perdagangan global, efisiensi biaya, pendapatan, dan tren pertumbuhan ekonomi",
            bannerTitle = "Ekonomi & Pertumbuhan",
            emoji = "🌐",
            level = "Level 75 (HSK 4)",
            story = stories.getOrElse(74) { stories.first() },
            nodes = listOf(
                PathNode("u75_n1", "Ekonomi, Pendapatan & Pertumbuhan", Color(0xFF00897B), NodeIconType.CAP, isCompleted = false, lessonId = "u75_l1"),
                PathNode("u75_n2", "Global, Internasional & Bergabung", Color(0xFF00897B), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u75_l2"),
                PathNode("u75_n3", "Menambah, Mengurangi & Meringankan", Color(0xFF00897B), NodeIconType.CAP, isCompleted = false, lessonId = "u75_l3"),
                PathNode("u75_n4", "Turun, Menurunkan & Menurun", Color(0xFF00897B), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u75_l4"),
                PathNode("u75_n5", "Mengurangi, Jatuh & Di Bawah Nol", Color(0xFF00897B), NodeIconType.CAP, isCompleted = false, lessonId = "u75_l5"),
                PathNode("u75_n6", "Kaya, Langka & Mengejar", Color(0xFF00897B), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u75_l6"),
                PathNode("u75_n7", "Dalam Kurun & Setidaknya", Color(0xFF00897B), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u75_l7"),
                PathNode("u75_n8", "Kuis Cerita Bab 75", Color(0xFF00897B), NodeIconType.BOOK, isCompleted = false, lessonId = "u75_l1"),
                PathNode("u75_n9", "Review & Checkpoint Bab 75", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u75_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u75_l1",
                    title = "Ekonomi, Pendapatan & Pertumbuhan",
                    subtitle = "Kosakata 经济, 收入, 增长",
                    grammarNote = "Latihan percakapan sehari-hari untuk 经济, 收入, 增长.",
                    newWords = listOf(
                        Word("w75_1", "经济", "jīngjì", "Ekonomi / ekonomis", "Kosakata", "经济发展很快。", "Jīngjì fāzhǎn hěn kuài.", "Ekonomi berkembang sangat cepat."),
                        Word("w75_2", "收入", "shōurù", "Pendapatan / pemasukan", "Kosakata", "今年公司收入比去年增长。", "Jīnnián gōngsī shōurù bǐ qùnián zēngzhǎng.", "Pendapatan perusahaan tahun ini tumbuh dibanding tahun lalu."),
                        Word("w75_3", "增长", "zēngzhǎng", "Bertumbuh / meningkat", "Kosakata", "今年公司收入比去年增长。", "Jīnnián gōngsī shōurù bǐ qùnián zēngzhǎng.", "Pendapatan perusahaan tahun ini tumbuh dibanding tahun lalu.")
                    ),
                    exercises = bab75Stage1Part1Exercises,
                    exercisesPart1 = bab75Stage1Part1Exercises,
                    exercisesPart2 = bab75Stage1Part2Exercises
                ),
                Lesson(
                    id = "u75_l2",
                    title = "Global, Internasional & Bergabung",
                    subtitle = "Kosakata 全球, 国际, 加入",
                    grammarNote = "Latihan percakapan sehari-hari untuk 全球, 国际, 加入.",
                    newWords = listOf(
                        Word("w75_4", "全球", "quánqiú", "Seluruh dunia / global", "Kosakata", "欢迎加入我们！", "Huānyíng jiārù wǒmen!", "Selamat bergabung dengan kami!"),
                        Word("w75_5", "国际", "guójì", "Internasional", "Kosakata", "这家企业的产品卖到全球。", "Zhèjiā qǐyè de chǎnpǐn màidào quánqiú.", "Produk perusahaan ini dijual ke seluruh dunia."),
                        Word("w75_6", "加入", "jiārù", "Bergabung / menambahkan", "Kosakata", "这家企业的产品卖到全球。", "Zhèjiā qǐyè de chǎnpǐn màidào quánqiú.", "Produk perusahaan ini dijual ke seluruh dunia.")
                    ),
                    exercises = bab75Stage2Part1Exercises,
                    exercisesPart1 = bab75Stage2Part1Exercises,
                    exercisesPart2 = bab75Stage2Part2Exercises
                ),
                Lesson(
                    id = "u75_l3",
                    title = "Menambah, Mengurangi & Meringankan",
                    subtitle = "Kosakata 增加, 减少, 减轻",
                    grammarNote = "Latihan percakapan sehari-hari untuk 增加, 减少, 减轻.",
                    newWords = listOf(
                        Word("w75_7", "增加", "zēngjiā", "Menambah / meningkat", "Kosakata", "人数增加了。", "Rénshù zēngjiā le.", "Jumlah orangnya bertambah."),
                        Word("w75_8", "减少", "jiǎnshǎo", "Mengurangi / berkurang", "Kosakata", "我们要减少塑料的使用。", "Wǒmen yào jiǎnshǎo sùliào de shǐyòng.", "Kita harus mengurangi penggunaan plastik."),
                        Word("w75_9", "减轻", "jiǎnqīng", "Meringankan beban", "Kosakata", "我们要减少塑料的使用。", "Wǒmen yào jiǎnshǎo sùliào de shǐyòng.", "Kita harus mengurangi penggunaan plastik.")
                    ),
                    exercises = bab75Stage3Part1Exercises,
                    exercisesPart1 = bab75Stage3Part1Exercises,
                    exercisesPart2 = bab75Stage3Part2Exercises
                ),
                Lesson(
                    id = "u75_l4",
                    title = "Turun, Menurunkan & Menurun",
                    subtitle = "Kosakata 降, 降低, 下降",
                    grammarNote = "Latihan percakapan sehari-hari untuk 降, 降低, 下降.",
                    newWords = listOf(
                        Word("w75_10", "降", "jiàng", "Turun / menurunkan", "Kosakata", "气温下降了。", "Qìwēn xiàjiàng le.", "Suhu udaranya turun."),
                        Word("w75_11", "降低", "jiàngdī", "Menurunkan biaya", "Kosakata", "公司正在想办法降低成本。", "Gōngsī zhèngzài xiǎng bànfǎ jiàngdī chéngběn.", "Perusahaan sedang mencari cara untuk menurunkan biaya."),
                        Word("w75_12", "下降", "xiàjiàng", "Menurun / turun", "Kosakata", "公司正在想办法降低成本。", "Gōngsī zhèngzài xiǎng bànfǎ jiàngdī chéngběn.", "Perusahaan sedang mencari cara untuk menurunkan biaya.")
                    ),
                    exercises = bab75Stage4Part1Exercises,
                    exercisesPart1 = bab75Stage4Part1Exercises,
                    exercisesPart2 = bab75Stage4Part2Exercises
                ),
                Lesson(
                    id = "u75_l5",
                    title = "Mengurangi, Jatuh & Di Bawah Nol",
                    subtitle = "Kosakata 减, 掉, 零下",
                    grammarNote = "Latihan percakapan sehari-hari untuk 减, 掉, 零下.",
                    newWords = listOf(
                        Word("w75_13", "减", "jiǎn", "Mengurangi / kurang", "Kosakata", "十减三等于七。", "Shí jiǎn sān děngyú qī.", "Sepuluh dikurangi tiga sama dengan tujuh."),
                        Word("w75_14", "掉", "diào", "Jatuh / turun", "Kosakata", "你的钱包掉在地上了。", "Nǐde qiánbāo diào zài dìshàng le.", "Dompetmu jatuh di lantai."),
                        Word("w75_15", "零下", "língxià", "Di bawah nol", "Kosakata", "你的钱包掉在地上了。", "Nǐde qiánbāo diào zài dìshàng le.", "Dompetmu jatuh di lantai.")
                    ),
                    exercises = bab75Stage5Part1Exercises,
                    exercisesPart1 = bab75Stage5Part1Exercises,
                    exercisesPart2 = bab75Stage5Part2Exercises
                ),
                Lesson(
                    id = "u75_l6",
                    title = "Kaya, Langka & Mengejar",
                    subtitle = "Kosakata 丰富, 少见, 赶上",
                    grammarNote = "Latihan percakapan sehari-hari untuk 丰富, 少见, 赶上.",
                    newWords = listOf(
                        Word("w75_16", "丰富", "fēngfù", "Kaya / berlimpah", "Kosakata", "他的经验很丰富。", "Tāde jīngyàn hěn fēngfù.", "Pengalamannya sangat kaya."),
                        Word("w75_17", "少见", "shǎojiàn", "Langka / jarang ditemui", "Kosakata", "这种植物在这里非常少见。", "Zhèzhǒng zhíwù zài zhèlǐ fēicháng shǎojiàn.", "Tumbuhan jenis ini sangat langka di sini."),
                        Word("w75_18", "赶上", "gǎnshàng", "Mengejar / bertepatan", "Kosakata", "这种植物在这里非常少见。", "Zhèzhǒng zhíwù zài zhèlǐ fēicháng shǎojiàn.", "Tumbuhan jenis ini sangat langka di sini.")
                    ),
                    exercises = bab75Stage6Part1Exercises,
                    exercisesPart1 = bab75Stage6Part1Exercises,
                    exercisesPart2 = bab75Stage6Part2Exercises
                ),
                Lesson(
                    id = "u75_l7",
                    title = "Dalam Kurun & Setidaknya",
                    subtitle = "Kosakata 内, 至少",
                    grammarNote = "Latihan percakapan sehari-hari untuk 内, 至少.",
                    newWords = listOf(
                        Word("w75_19", "内", "nèi", "Di dalam / dalam kurun", "Kosakata", "三天内完成。", "Sān tiān nèi wánchéng.", "Selesai dalam tiga hari."),
                        Word("w75_20", "至少", "zhìshǎo", "Setidaknya", "Kosakata", "这项工作必须一周内完成。", "Zhèxiàng gōngzuò bìxū yīzhōu nèi wánchéng.", "Pekerjaan ini harus selesai dalam satu minggu.")
                    ),
                    exercises = bab75Stage7Part1Exercises,
                    exercisesPart1 = bab75Stage7Part1Exercises,
                    exercisesPart2 = bab75Stage7Part2Exercises
                )
            )
        ),

        // BAB 76: Internet, Aplikasi & Komunikasi Digital (网络应用、数字通信与信息)
        UnitCourse(
            id = "unit_76",
            unitNumber = 76,
            title = "Internet & Komunikasi Digital",
            subtitle = "Dunia daring, pesan singkat, keamanan sandi, video, belanja online, sinyal, dan literasi data",
            bannerTitle = "Internet & Komunikasi Digital",
            emoji = "💻",
            level = "Level 76 (HSK 4)",
            story = stories.getOrElse(75) { stories.first() },
            nodes = listOf(
                PathNode("u76_n1", "Dunia Internet & Warganet", Color(0xFF29B6F6), NodeIconType.CAP, isCompleted = false, lessonId = "u76_l1"),
                PathNode("u76_n2", "Belanja & Aktivitas Daring", Color(0xFF29B6F6), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u76_l2"),
                PathNode("u76_n3", "Pesan, Berita & Informasi", Color(0xFF29B6F6), NodeIconType.CAP, isCompleted = false, lessonId = "u76_l3"),
                PathNode("u76_n4", "Video, Data & Sinyal", Color(0xFF29B6F6), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u76_l4"),
                PathNode("u76_n5", "Angka & Kata Sandi", Color(0xFF29B6F6), NodeIconType.CAP, isCompleted = false, lessonId = "u76_l5"),
                PathNode("u76_n6", "Koneksi & Kelanjutan", Color(0xFF29B6F6), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u76_l6"),
                PathNode("u76_n7", "Absen & Tujuan Khusus", Color(0xFF29B6F6), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u76_l7"),
                PathNode("u76_n8", "Kuis Cerita Bab 76", Color(0xFF29B6F6), NodeIconType.BOOK, isCompleted = false, lessonId = "u76_l1"),
                PathNode("u76_n9", "Review & Checkpoint Bab 76", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u76_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u76_l1",
                    title = "Dunia Internet & Warganet",
                    subtitle = "Kosakata 互联网, 网址, 网友",
                    grammarNote = "Latihan percakapan sehari-hari untuk 互联网, 网址, 网友.",
                    newWords = listOf(
                        Word("w76_1", "互联网", "hùliánwǎng", "Internet", "Kosakata", "互联网很方便。", "Hùliánwǎng hěn fāngbiàn.", "Internet sangat praktis."),
                        Word("w76_2", "网址", "wǎngzhǐ", "Alamat situs web / URL", "Kosakata", "我有很多中国网友。", "Wǒ yǒu hěnduō Zhōngguó wǎngyǒu.", "Saya punya banyak teman daring dari Tiongkok."),
                        Word("w76_3", "网友", "wǎngyǒu", "Warganet / teman daring", "Kosakata", "我有很多中国网友。", "Wǒ yǒu hěnduō Zhōngguó wǎngyǒu.", "Saya punya banyak teman daring dari Tiongkok.")
                    ),
                    exercises = bab76Stage1Part1Exercises,
                    exercisesPart1 = bab76Stage1Part1Exercises,
                    exercisesPart2 = bab76Stage1Part2Exercises
                ),
                Lesson(
                    id = "u76_l2",
                    title = "Belanja & Aktivitas Daring",
                    subtitle = "Kosakata 线上, 线下, 网购",
                    grammarNote = "Latihan percakapan sehari-hari untuk 线上, 线下, 网购.",
                    newWords = listOf(
                        Word("w76_4", "线上", "xiànshàng", "Daring / online", "Kosakata", "妈妈喜欢网购。", "Māma xǐhuan wǎnggòu.", "Ibu suka belanja daring."),
                        Word("w76_5", "线下", "xiànxià", "Luring / offline", "Kosakata", "这个店有线下活动。", "Zhège diàn yǒu xiànxià huódòng.", "Toko ini memiliki kegiatan luring."),
                        Word("w76_6", "网购", "wǎnggòu", "Belanja daring", "Kosakata", "这个店有线下活动。", "Zhège diàn yǒu xiànxià huódòng.", "Toko ini memiliki kegiatan luring.")
                    ),
                    exercises = bab76Stage2Part1Exercises,
                    exercisesPart1 = bab76Stage2Part1Exercises,
                    exercisesPart2 = bab76Stage2Part2Exercises
                ),
                Lesson(
                    id = "u76_l3",
                    title = "Pesan, Berita & Informasi",
                    subtitle = "Kosakata 短信, 消息, 信息",
                    grammarNote = "Latihan percakapan sehari-hari untuk 短信, 消息, 信息.",
                    newWords = listOf(
                        Word("w76_7", "短信", "duǎnxìn", "Pesan singkat / SMS", "Kosakata", "我收到一条短信。", "Wǒ shōudào yìtiáo duǎnxìn.", "Saya menerima sebuah pesan singkat."),
                        Word("w76_8", "消息", "xiāoxi", "Berita / pesan", "Kosakata", "请写你的个人信息。", "Qǐng xiě nǐde gèrén xìnxī.", "Silakan tulis informasi pribadimu."),
                        Word("w76_9", "信息", "xìnxī", "Informasi / pesan", "Kosakata", "请写你的个人信息。", "Qǐng xiě nǐde gèrén xìnxī.", "Silakan tulis informasi pribadimu.")
                    ),
                    exercises = bab76Stage3Part1Exercises,
                    exercisesPart1 = bab76Stage3Part1Exercises,
                    exercisesPart2 = bab76Stage3Part2Exercises
                ),
                Lesson(
                    id = "u76_l4",
                    title = "Video, Data & Sinyal",
                    subtitle = "Kosakata 视频, 资料, 信号",
                    grammarNote = "Latihan percakapan sehari-hari untuk 视频, 资料, 信号.",
                    newWords = listOf(
                        Word("w76_10", "视频", "shìpín", "Video / klip video", "Kosakata", "这里没有信号。", "Zhèlǐ méiyǒu xìnhào.", "Di sini tidak ada sinyal."),
                        Word("w76_11", "资料", "zīliào", "Data / bahan materi", "Kosakata", "老师给我们很多学习资料。", "Lǎoshī gěi wǒmen hěnduō xuéxí zīliào.", "Guru memberi kami banyak bahan belajar."),
                        Word("w76_12", "信号", "xìnhào", "Sinyal", "Kosakata", "老师给我们很多学习资料。", "Lǎoshī gěi wǒmen hěnduō xuéxí zīliào.", "Guru memberi kami banyak bahan belajar.")
                    ),
                    exercises = bab76Stage4Part1Exercises,
                    exercisesPart1 = bab76Stage4Part1Exercises,
                    exercisesPart2 = bab76Stage4Part2Exercises
                ),
                Lesson(
                    id = "u76_l5",
                    title = "Angka & Kata Sandi",
                    subtitle = "Kosakata 数字, 密码, 无",
                    grammarNote = "Latihan percakapan sehari-hari untuk 数字, 密码, 无.",
                    newWords = listOf(
                        Word("w76_13", "数字", "shùzì", "Angka / digit", "Kosakata", "我忘了密码。", "Wǒ wàngle mìmǎ.", "Saya lupa kata sandi."),
                        Word("w76_14", "密码", "mìmǎ", "Kata sandi / password", "Kosakata", "密码需要六个数字。", "Mìmǎ xūyào liù gè shùzì.", "Kata sandi memerlukan enam angka."),
                        Word("w76_15", "无", "wú", "Tanpa / tidak ada", "Kosakata", "密码需要六个数字。", "Mìmǎ xūyào liù gè shùzì.", "Kata sandi memerlukan enam angka.")
                    ),
                    exercises = bab76Stage5Part1Exercises,
                    exercisesPart1 = bab76Stage5Part1Exercises,
                    exercisesPart2 = bab76Stage5Part2Exercises
                ),
                Lesson(
                    id = "u76_l6",
                    title = "Koneksi & Kelanjutan",
                    subtitle = "Kosakata 连, 接着, 随着",
                    grammarNote = "Latihan percakapan sehari-hari untuk 连, 接着, 随着.",
                    newWords = listOf(
                        Word("w76_16", "连", "lián", "Bahkan / menghubungkan", "Kosakata", "请你接着说。", "Qǐng nǐ jiēzhe shuō.", "Silakan kamu lanjutkan berbicara."),
                        Word("w76_17", "接着", "jiēzhe", "Lalu / melanjutkan", "Kosakata", "随着时间过去，天气变冷了。", "Suízhe shíjiān guòqù, tiānqì biàn lěngle.", "Seiring waktu berlalu, cuaca menjadi dingin."),
                        Word("w76_18", "随着", "suízhe", "Seiring dengan", "Kosakata", "随着时间过去，天气变冷了。", "Suízhe shíjiān guòqù, tiānqì biàn lěngle.", "Seiring waktu berlalu, cuaca menjadi dingin.")
                    ),
                    exercises = bab76Stage6Part1Exercises,
                    exercisesPart1 = bab76Stage6Part1Exercises,
                    exercisesPart2 = bab76Stage6Part2Exercises
                ),
                Lesson(
                    id = "u76_l7",
                    title = "Absen & Tujuan Khusus",
                    subtitle = "Kosakata 点名, 专门",
                    grammarNote = "Latihan percakapan sehari-hari untuk 点名, 专门.",
                    newWords = listOf(
                        Word("w76_19", "点名", "diǎnmíng", "Memanggil absen", "Kosakata", "老师开始点名了。", "Lǎoshī kāishǐ diǎnmíng le.", "Guru mulai memanggil absen."),
                        Word("w76_20", "专门", "zhuānmén", "Secara khusus", "Kosakata", "每天上课前老师都点名。", "Měitiān shàngkè qián lǎoshī dōu diǎnmíng.", "Setiap hari sebelum kelas, guru selalu memanggil absen.")
                    ),
                    exercises = bab76Stage7Part1Exercises,
                    exercisesPart1 = bab76Stage7Part1Exercises,
                    exercisesPart2 = bab76Stage7Part2Exercises
                )
            )
        ),

        // BAB 77: Perangkat Pintar, Komputer & Data (智能设备、电脑软件与数据)
        UnitCourse(
            id = "unit_77",
            unitNumber = 77,
            title = "Perangkat Pintar & Data",
            subtitle = "Operasi komputer, instalasi aplikasi, pemecahan gangguan teknis, jeda media, dan kredensial",
            bannerTitle = "Perangkat Pintar & Data",
            emoji = "🖥️",
            level = "Level 77 (HSK 4)",
            story = stories.getOrElse(76) { stories.first() },
            nodes = listOf(
                PathNode("u77_n1", "Identitas & Alamat", Color(0xFF5E35B1), NodeIconType.CAP, isCompleted = false, lessonId = "u77_l1"),
                PathNode("u77_n2", "Naik Kendaraan & Muatan", Color(0xFF5E35B1), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u77_l2"),
                PathNode("u77_n3", "Jeda & Mulai Ulang", Color(0xFF5E35B1), NodeIconType.CAP, isCompleted = false, lessonId = "u77_l3"),
                PathNode("u77_n4", "Contoh & Penjelasan", Color(0xFF5E35B1), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u77_l4"),
                PathNode("u77_n5", "Masa Kecil & Semangat", Color(0xFF5E35B1), NodeIconType.CAP, isCompleted = false, lessonId = "u77_l5"),
                PathNode("u77_n6", "Bercanda & Interaksi", Color(0xFF5E35B1), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u77_l6"),
                PathNode("u77_n7", "Kudapan Tradisional", Color(0xFF5E35B1), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u77_l7"),
                PathNode("u77_n8", "Kuis Cerita Bab 77", Color(0xFF5E35B1), NodeIconType.BOOK, isCompleted = false, lessonId = "u77_l1"),
                PathNode("u77_n9", "Review & Checkpoint Bab 77", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u77_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u77_l1",
                    title = "Identitas & Alamat",
                    subtitle = "Kosakata 地址, 证件, 厕所",
                    grammarNote = "Latihan percakapan sehari-hari untuk 地址, 证件, 厕所.",
                    newWords = listOf(
                        Word("w77_1", "地址", "dìzhǐ", "Alamat", "Kosakata", "请问厕所在哪儿？", "Qǐngwèn cèsuǒ zài nǎr?", "Permisi, di mana toilet?"),
                        Word("w77_2", "证件", "zhèngjiàn", "Kartu identitas / dokumen", "Kosakata", "出门别忘了带证件。", "Chūmén bié wàngle dài zhèngjiàn.", "Jangan lupa membawa kartu identitas saat keluar rumah."),
                        Word("w77_3", "厕所", "cèsuǒ", "Toilet / kamar kecil", "Kosakata", "出门别忘了带证件。", "Chūmén bié wàngle dài zhèngjiàn.", "Jangan lupa membawa kartu identitas saat keluar rumah.")
                    ),
                    exercises = bab77Stage1Part1Exercises,
                    exercisesPart1 = bab77Stage1Part1Exercises,
                    exercisesPart2 = bab77Stage1Part2Exercises
                ),
                Lesson(
                    id = "u77_l2",
                    title = "Naik Kendaraan & Muatan",
                    subtitle = "Kosakata 乘坐, 超过, 装",
                    grammarNote = "Latihan percakapan sehari-hari untuk 乘坐, 超过, 装.",
                    newWords = listOf(
                        Word("w77_4", "乘坐", "chéngzuò", "Naik kendaraan", "Kosakata", "我乘坐地铁上班。", "Wǒ chéngzuò dìtiě shàngbān.", "Saya naik kereta bawah tanah ke kantor."),
                        Word("w77_5", "超过", "chāoguò", "Melampaui / melebihi", "Kosakata", "今天的温度超过三十度。", "Jīntiān de wēndù chāoguò sānshí dù.", "Suhu hari ini melebihi tiga puluh derajat."),
                        Word("w77_6", "装", "zhuāng", "Memuat / memasang", "Kosakata", "今天的温度超过三十度。", "Jīntiān de wēndù chāoguò sānshí dù.", "Suhu hari ini melebihi tiga puluh derajat.")
                    ),
                    exercises = bab77Stage2Part1Exercises,
                    exercisesPart1 = bab77Stage2Part1Exercises,
                    exercisesPart2 = bab77Stage2Part2Exercises
                ),
                Lesson(
                    id = "u77_l3",
                    title = "Jeda & Mulai Ulang",
                    subtitle = "Kosakata 暂停, 重新, 动作",
                    grammarNote = "Latihan percakapan sehari-hari untuk 暂停, 重新, 动作.",
                    newWords = listOf(
                        Word("w77_7", "暂停", "zàntíng", "Menjeda / berhenti sementara", "Kosakata", "比赛暂停了。", "Bǐsài zàntíng le.", "Pertandingan dijeda sementara."),
                        Word("w77_8", "重新", "chóngxīn", "Mengulang dari awal", "Kosakata", "我们需要重新做这个计划。", "Wǒmen xūyào chóngxīn zuò zhège jìhuà.", "Kita perlu membuat ulang rencana ini dari awal."),
                        Word("w77_9", "动作", "dòngzuò", "Gerakan / aksi", "Kosakata", "我们需要重新做这个计划。", "Wǒmen xūyào chóngxīn zuò zhège jìhuà.", "Kita perlu membuat ulang rencana ini dari awal.")
                    ),
                    exercises = bab77Stage3Part1Exercises,
                    exercisesPart1 = bab77Stage3Part1Exercises,
                    exercisesPart2 = bab77Stage3Part2Exercises
                ),
                Lesson(
                    id = "u77_l4",
                    title = "Contoh & Penjelasan",
                    subtitle = "Kosakata 例如, 例子, 一切",
                    grammarNote = "Latihan percakapan sehari-hari untuk 例如, 例子, 一切.",
                    newWords = listOf(
                        Word("w77_10", "例如", "lìrú", "Misalnya / contohnya", "Kosakata", "这里一切都好。", "Zhèlǐ yíqiè dōu hǎo.", "Di sini semuanya baik-baik saja."),
                        Word("w77_11", "例子", "lìzi", "Contoh", "Kosakata", "我喜欢水果，例如苹果。", "Wǒ xǐhuan shuǐguǒ, lìrú píngguǒ.", "Saya suka buah, misalnya apel."),
                        Word("w77_12", "一切", "yíqiè", "Semuanya / segala sesuatu", "Kosakata", "我喜欢水果，例如苹果。", "Wǒ xǐhuan shuǐguǒ, lìrú píngguǒ.", "Saya suka buah, misalnya apel.")
                    ),
                    exercises = bab77Stage4Part1Exercises,
                    exercisesPart1 = bab77Stage4Part1Exercises,
                    exercisesPart2 = bab77Stage4Part2Exercises
                ),
                Lesson(
                    id = "u77_l5",
                    title = "Masa Kecil & Semangat",
                    subtitle = "Kosakata 童年, 活泼, 鼓励",
                    grammarNote = "Latihan percakapan sehari-hari untuk 童年, 活泼, 鼓励.",
                    newWords = listOf(
                        Word("w77_13", "童年", "tóngnián", "Masa kecil", "Kosakata", "妹妹很活泼。", "Mèimei hěn huópō.", "Adik perempuan sangat ceria."),
                        Word("w77_14", "活泼", "huópō", "Lincah / ceria", "Kosakata", "我很怀念我的童年。", "Wǒ hěn huáiniàn wǒde tóngnián.", "Saya sangat merindukan masa kecil saya."),
                        Word("w77_15", "鼓励", "gǔlì", "Menyemangati / mendorong", "Kosakata", "我很怀念我的童年。", "Wǒ hěn huáiniàn wǒde tóngnián.", "Saya sangat merindukan masa kecil saya.")
                    ),
                    exercises = bab77Stage5Part1Exercises,
                    exercisesPart1 = bab77Stage5Part1Exercises,
                    exercisesPart2 = bab77Stage5Part2Exercises
                ),
                Lesson(
                    id = "u77_l6",
                    title = "Bercanda & Interaksi",
                    subtitle = "Kosakata 开玩笑, 打扰, 讨厌",
                    grammarNote = "Latihan percakapan sehari-hari untuk 开玩笑, 打扰, 讨厌.",
                    newWords = listOf(
                        Word("w77_16", "开玩笑", "kāi wánxiào", "Bercanda / bergurau", "Kosakata", "对不起，打扰你了。", "Duìbuqǐ, dǎrǎo nǐ le.", "Maaf, saya sudah mengganggumu."),
                        Word("w77_17", "打扰", "dǎrǎo", "Mengganggu", "Kosakata", "我最讨厌下雨的天气。", "Wǒ zuì tǎoyàn xiàyǔ de tiānqì.", "Saya paling tidak suka cuaca hujan."),
                        Word("w77_18", "讨厌", "tǎoyàn", "Tidak suka / menyebalkan", "Kosakata", "我最讨厌下雨的天气。", "Wǒ zuì tǎoyàn xiàyǔ de tiānqì.", "Saya paling tidak suka cuaca hujan.")
                    ),
                    exercises = bab77Stage6Part1Exercises,
                    exercisesPart1 = bab77Stage6Part1Exercises,
                    exercisesPart2 = bab77Stage6Part2Exercises
                ),
                Lesson(
                    id = "u77_l7",
                    title = "Kudapan Tradisional",
                    subtitle = "Kosakata 馒头, 月饼",
                    grammarNote = "Latihan percakapan sehari-hari untuk 馒头, 月饼.",
                    newWords = listOf(
                        Word("w77_19", "馒头", "mántou", "Roti kukus / mantou", "Kosakata", "我爱吃馒头。", "Wǒ ài chī mántou.", "Saya suka makan roti kukus."),
                        Word("w77_20", "月饼", "yuèbing", "Kue bulan", "Kosakata", "妈妈早上买了几个热馒头。", "Māma zǎoshang mǎile jǐgè rè mántou.", "Ibu membeli beberapa mantou hangat pagi ini.")
                    ),
                    exercises = bab77Stage7Part1Exercises,
                    exercisesPart1 = bab77Stage7Part1Exercises,
                    exercisesPart2 = bab77Stage7Part2Exercises
                )
            )
        ),

        // BAB 78: Media Massa, Berita & Iklan (新闻传媒、广播出版与广告)
        UnitCourse(
            id = "unit_78",
            unitNumber = 78,
            title = "Media Massa & Berita",
            subtitle = "Jurnalisme, penyiaran televisi dan radio, majalah, penonton, pendengar, dan opini publik",
            bannerTitle = "Media Massa & Berita",
            emoji = "📺",
            level = "Level 78 (HSK 4)",
            story = stories.getOrElse(77) { stories.first() },
            nodes = listOf(
                PathNode("u78_n1", "Siaran Radio & Pemutaran", Color(0xFFE53935), NodeIconType.CAP, isCompleted = false, lessonId = "u78_l1"),
                PathNode("u78_n2", "Majalah, Pembaca & Penonton", Color(0xFFE53935), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u78_l2"),
                PathNode("u78_n3", "Tren & Suasana Ramai", Color(0xFFE53935), NodeIconType.CAP, isCompleted = false, lessonId = "u78_l3"),
                PathNode("u78_n4", "Pendapat & Ketidakpuasan", Color(0xFFE53935), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u78_l4"),
                PathNode("u78_n5", "Perjalanan & Tujuan", Color(0xFFE53935), NodeIconType.CAP, isCompleted = false, lessonId = "u78_l5"),
                PathNode("u78_n6", "Pendidikan & Pertanyaan Retoris", Color(0xFFE53935), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u78_l6"),
                PathNode("u78_n7", "Aroma & Keperluan Harian", Color(0xFFE53935), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u78_l7"),
                PathNode("u78_n8", "Kuis Cerita Bab 78", Color(0xFFE53935), NodeIconType.BOOK, isCompleted = false, lessonId = "u78_l1"),
                PathNode("u78_n9", "Review & Checkpoint Bab 78", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u78_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u78_l1",
                    title = "Siaran Radio & Pemutaran",
                    subtitle = "Kosakata 广播, 播放, 听众",
                    grammarNote = "Latihan percakapan sehari-hari untuk 广播, 播放, 听众.",
                    newWords = listOf(
                        Word("w78_1", "广播", "guǎngbō", "Siaran radio", "Kosakata", "爷爷喜欢听广播。", "Yéye xǐhuan tīng guǎngbō.", "Kakek suka mendengarkan siaran radio."),
                        Word("w78_2", "播放", "bōfàng", "Menyiarkan / memutar", "Kosakata", "这个广播节目有很多听众。", "Zhège guǎngbō jiémù yǒu hěnduō tīngzhòng.", "Acara radio ini memiliki banyak pendengar."),
                        Word("w78_3", "听众", "tīngzhòng", "Pendengar", "Kosakata", "这个广播节目有很多听众。", "Zhège guǎngbō jiémù yǒu hěnduō tīngzhòng.", "Acara radio ini memiliki banyak pendengar.")
                    ),
                    exercises = bab78Stage1Part1Exercises,
                    exercisesPart1 = bab78Stage1Part1Exercises,
                    exercisesPart2 = bab78Stage1Part2Exercises
                ),
                Lesson(
                    id = "u78_l2",
                    title = "Majalah, Pembaca & Penonton",
                    subtitle = "Kosakata 杂志, 读者, 观众",
                    grammarNote = "Latihan percakapan sehari-hari untuk 杂志, 读者, 观众.",
                    newWords = listOf(
                        Word("w78_4", "杂志", "zázhì", "Majalah", "Kosakata", "我买了一本杂志。", "Wǒ mǎi le yìběn zázhì.", "Saya membeli sebuah majalah."),
                        Word("w78_5", "读者", "dúzhě", "Pembaca", "Kosakata", "这本杂志有很多年轻读者。", "Zhèběn zázhì yǒu hěnduō niánqīng dúzhě.", "Majalah ini memiliki banyak pembaca muda."),
                        Word("w78_6", "观众", "guānzhòng", "Penonton / hadirin", "Kosakata", "这本杂志有很多年轻读者。", "Zhèběn zázhì yǒu hěnduō niánqīng dúzhě.", "Majalah ini memiliki banyak pembaca muda.")
                    ),
                    exercises = bab78Stage2Part1Exercises,
                    exercisesPart1 = bab78Stage2Part1Exercises,
                    exercisesPart2 = bab78Stage2Part2Exercises
                ),
                Lesson(
                    id = "u78_l3",
                    title = "Tren & Suasana Ramai",
                    subtitle = "Kosakata 流行, 热闹, 发出",
                    grammarNote = "Latihan percakapan sehari-hari untuk 流行, 热闹, 发出.",
                    newWords = listOf(
                        Word("w78_7", "流行", "liúxíng", "Populer / tren", "Kosakata", "这首歌很流行。", "Zhèshǒugē hěn liúxíng.", "Lagu ini sangat populer."),
                        Word("w78_8", "热闹", "rènao", "Ramai / meriah", "Kosakata", "外面发出了很大的声音。", "Wàimiàn fāchū le hěndà de shēngyīn.", "Dari luar terdengar suara yang sangat keras."),
                        Word("w78_9", "发出", "fāchū", "Mengirim / mengeluarkan", "Kosakata", "外面发出了很大的声音。", "Wàimiàn fāchū le hěndà de shēngyīn.", "Dari luar terdengar suara yang sangat keras.")
                    ),
                    exercises = bab78Stage3Part1Exercises,
                    exercisesPart1 = bab78Stage3Part1Exercises,
                    exercisesPart2 = bab78Stage3Part2Exercises
                ),
                Lesson(
                    id = "u78_l4",
                    title = "Pendapat & Ketidakpuasan",
                    subtitle = "Kosakata 指出, 不满, 道歉",
                    grammarNote = "Latihan percakapan sehari-hari untuk 指出, 不满, 道歉.",
                    newWords = listOf(
                        Word("w78_10", "指出", "zhǐchū", "Menunjukkan / menyoroti", "Kosakata", "他向我道歉了。", "Tā xiàng wǒ dàoqiàn le.", "Dia sudah meminta maaf kepada saya."),
                        Word("w78_11", "不满", "bùmǎn", "Tidak puas", "Kosakata", "客人对这个结果很不满。", "Kèrén duì zhège jiéguǒ hěn bùmǎn.", "Tamu sangat tidak puas dengan hasil ini."),
                        Word("w78_12", "道歉", "dàoqiàn", "Meminta maaf", "Kosakata", "客人对这个结果很不满。", "Kèrén duì zhège jiéguǒ hěn bùmǎn.", "Tamu sangat tidak puas dengan hasil ini.")
                    ),
                    exercises = bab78Stage4Part1Exercises,
                    exercisesPart1 = bab78Stage4Part1Exercises,
                    exercisesPart2 = bab78Stage4Part2Exercises
                ),
                Lesson(
                    id = "u78_l5",
                    title = "Perjalanan & Tujuan",
                    subtitle = "Kosakata 出行, 目的地, 道",
                    grammarNote = "Latihan percakapan sehari-hari untuk 出行, 目的地, 道.",
                    newWords = listOf(
                        Word("w78_13", "出行", "chūxíng", "Bepergian", "Kosakata", "我们到了目的地。", "Wǒmen dàole mùdìdì.", "Kami sudah tiba di tujuan."),
                        Word("w78_14", "目的地", "mùdìdì", "Destinasi / tujuan", "Kosakata", "现在坐地铁出行很方便。", "Xiànzài zuò dìtiě chūxíng hěn fāngbiàn.", "Sekarang bepergian naik kereta bawah tanah sangat praktis."),
                        Word("w78_15", "道", "dào", "Jalan / cara / satuan soal", "Kosakata", "现在坐地铁出行很方便。", "Xiànzài zuò dìtiě chūxíng hěn fāngbiàn.", "Sekarang bepergian naik kereta bawah tanah sangat praktis.")
                    ),
                    exercises = bab78Stage5Part1Exercises,
                    exercisesPart1 = bab78Stage5Part1Exercises,
                    exercisesPart2 = bab78Stage5Part2Exercises
                ),
                Lesson(
                    id = "u78_l6",
                    title = "Pendidikan & Pertanyaan Retoris",
                    subtitle = "Kosakata 本科, 男士, 难道",
                    grammarNote = "Latihan percakapan sehari-hari untuk 本科, 男士, 难道.",
                    newWords = listOf(
                        Word("w78_16", "本科", "běnkē", "Program sarjana S1", "Kosakata", "哥哥正在读本科。", "Gēge zhèngzài dú běnkē.", "Kakak laki-laki sedang kuliah S1."),
                        Word("w78_17", "男士", "nánshì", "Pria / tuan", "Kosakata", "你难道不认识他吗？", "Nǐ nándào bù rènshi tā ma?", "Masakan kamu tidak kenal dia?"),
                        Word("w78_18", "难道", "nándào", "Mungkinkah / masakan", "Kosakata", "你难道不认识他吗？", "Nǐ nándào bù rènshi tā ma?", "Masakan kamu tidak kenal dia?")
                    ),
                    exercises = bab78Stage6Part1Exercises,
                    exercisesPart1 = bab78Stage6Part1Exercises,
                    exercisesPart2 = bab78Stage6Part2Exercises
                ),
                Lesson(
                    id = "u78_l7",
                    title = "Aroma & Keperluan Harian",
                    subtitle = "Kosakata 闻, 纸巾",
                    grammarNote = "Latihan percakapan sehari-hari untuk 闻, 纸巾.",
                    newWords = listOf(
                        Word("w78_19", "闻", "wén", "Mencium aroma", "Kosakata", "请给我一张纸巾。", "Qǐng gěi wǒ yìzhāng zhǐjīn.", "Tolong beri saya selembar tisu."),
                        Word("w78_20", "纸巾", "zhǐjīn", "Tisu / serbet kertas", "Kosakata", "我闻到了厨房里的香味。", "Wǒ wéndàole chúfáng lǐ de xiāngwèi.", "Saya mencium aroma harum dari dalam dapur.")
                    ),
                    exercises = bab78Stage7Part1Exercises,
                    exercisesPart1 = bab78Stage7Part1Exercises,
                    exercisesPart2 = bab78Stage7Part2Exercises
                )
            )
        ),

        // BAB 79: Sains, Eksperimen & Inovasi Teknologi (科学探索、实验发现与创新)
        UnitCourse(
            id = "unit_79",
            unitNumber = 79,
            title = "Sains & Inovasi Teknologi",
            subtitle = "Ilmu pengetahuan alam, eksperimen, bumi, teknologi mutakhir, energi surya, dan inovasi",
            bannerTitle = "Sains & Inovasi Teknologi",
            emoji = "🔬",
            level = "Level 79 (HSK 4)",
            story = stories.getOrElse(78) { stories.first() },
            nodes = listOf(
                PathNode("u79_n1", "Sains & Teknologi Modern", Color(0xFF1E88E5), NodeIconType.CAP, isCompleted = false, lessonId = "u79_l1"),
                PathNode("u79_n2", "Dasar & Peluncuran Produk", Color(0xFF1E88E5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u79_l2"),
                PathNode("u79_n3", "Jumlah, Batas & Kondisi", Color(0xFF1E88E5), NodeIconType.CAP, isCompleted = false, lessonId = "u79_l3"),
                PathNode("u79_n4", "Penjelasan & Perdebatan", Color(0xFF1E88E5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u79_l4"),
                PathNode("u79_n5", "Pujian & Reaksi", Color(0xFF1E88E5), NodeIconType.CAP, isCompleted = false, lessonId = "u79_l5"),
                PathNode("u79_n6", "Alam, Bumi & Sinar", Color(0xFF1E88E5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u79_l6"),
                PathNode("u79_n7", "Ujian & Rasa Bosan", Color(0xFF1E88E5), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u79_l7"),
                PathNode("u79_n8", "Kuis Cerita Bab 79", Color(0xFF1E88E5), NodeIconType.BOOK, isCompleted = false, lessonId = "u79_l1"),
                PathNode("u79_n9", "Review & Checkpoint Bab 79", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u79_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u79_l1",
                    title = "Sains & Teknologi Modern",
                    subtitle = "Kosakata 科学, 技术, 科技",
                    grammarNote = "Latihan percakapan sehari-hari untuk 科学, 技术, 科技.",
                    newWords = listOf(
                        Word("w79_1", "科学", "kēxué", "Sains / ilmiah", "Kosakata", "我喜欢学科学。", "Wǒ xǐhuan xué kēxué.", "Saya suka belajar sains."),
                        Word("w79_2", "技术", "jìshù", "Teknologi / teknik", "Kosakata", "他的电脑技术非常好。", "Tā de diànnǎo jìshù fēicháng hǎo.", "Keahlian komputernya sangat bagus."),
                        Word("w79_3", "科技", "kējì", "Sains & teknologi", "Kosakata", "他的电脑技术非常好。", "Tā de diànnǎo jìshù fēicháng hǎo.", "Keahlian komputernya sangat bagus.")
                    ),
                    exercises = bab79Stage1Part1Exercises,
                    exercisesPart1 = bab79Stage1Part1Exercises,
                    exercisesPart2 = bab79Stage1Part2Exercises
                ),
                Lesson(
                    id = "u79_l2",
                    title = "Dasar & Peluncuran Produk",
                    subtitle = "Kosakata 基础, 基本上, 推出",
                    grammarNote = "Latihan percakapan sehari-hari untuk 基础, 基本上, 推出.",
                    newWords = listOf(
                        Word("w79_4", "基础", "jīchǔ", "Dasar / fondasi", "Kosakata", "汉语基础很重要。", "Hànyǔ jīchǔ hěn zhòngyào.", "Dasar bahasa Mandarin sangat penting."),
                        Word("w79_5", "基本上", "jīběnshàng", "Pada dasarnya", "Kosakata", "公司明年会推出新手机。", "Gōngsī míngnián huì tuīchū xīn shǒujī.", "Perusahaan tahun depan akan meluncurkan ponsel baru."),
                        Word("w79_6", "推出", "tuīchū", "Meluncurkan", "Kosakata", "公司明年会推出新手机。", "Gōngsī míngnián huì tuīchū xīn shǒujī.", "Perusahaan tahun depan akan meluncurkan ponsel baru.")
                    ),
                    exercises = bab79Stage2Part1Exercises,
                    exercisesPart1 = bab79Stage2Part1Exercises,
                    exercisesPart2 = bab79Stage2Part2Exercises
                ),
                Lesson(
                    id = "u79_l3",
                    title = "Jumlah, Batas & Kondisi",
                    subtitle = "Kosakata 数量, 以内, 现有",
                    grammarNote = "Latihan percakapan sehari-hari untuk 数量, 以内, 现有.",
                    newWords = listOf(
                        Word("w79_7", "数量", "shùliàng", "Jumlah / kuantitas", "Kosakata", "请三天以内回来。", "Qǐng sāntiān yǐnèi huílái.", "Tolong kembali dalam tiga hari."),
                        Word("w79_8", "以内", "yǐnèi", "Dalam batas / di dalam", "Kosakata", "我们先用现有的电脑吧。", "Wǒmen xiānyòng xiànyǒu de diànnǎo ba.", "Kita pakai dulu komputer yang ada saat ini ya."),
                        Word("w79_9", "现有", "xiànyǒu", "Yang ada saat ini", "Kosakata", "我们先用现有的电脑吧。", "Wǒmen xiānyòng xiànyǒu de diànnǎo ba.", "Kita pakai dulu komputer yang ada saat ini ya.")
                    ),
                    exercises = bab79Stage3Part1Exercises,
                    exercisesPart1 = bab79Stage3Part1Exercises,
                    exercisesPart2 = bab79Stage3Part2Exercises
                ),
                Lesson(
                    id = "u79_l4",
                    title = "Penjelasan & Perdebatan",
                    subtitle = "Kosakata 详细, 说法, 反对",
                    grammarNote = "Latihan percakapan sehari-hari untuk 详细, 说法, 反对.",
                    newWords = listOf(
                        Word("w79_10", "详细", "xiángxì", "Rinci / detail", "Kosakata", "他写得很详细。", "Tā xiě de hěn xiángxì.", "Dia menulis dengan sangat rinci."),
                        Word("w79_11", "说法", "shuōfǎ", "Pernyataan / pendapat", "Kosakata", "大家对此有不同说法。", "Dàjiā duì cǐ yǒu bùtóng shuōfǎ.", "Semua orang punya pendapat berbeda tentang hal ini."),
                        Word("w79_12", "反对", "fǎnduì", "Menentang", "Kosakata", "大家对此有不同说法。", "Dàjiā duì cǐ yǒu bùtóng shuōfǎ.", "Semua orang punya pendapat berbeda tentang hal ini.")
                    ),
                    exercises = bab79Stage4Part1Exercises,
                    exercisesPart1 = bab79Stage4Part1Exercises,
                    exercisesPart2 = bab79Stage4Part2Exercises
                ),
                Lesson(
                    id = "u79_l5",
                    title = "Pujian & Reaksi",
                    subtitle = "Kosakata 棒, 厉害, 吃惊",
                    grammarNote = "Latihan percakapan sehari-hari untuk 棒, 厉害, 吃惊.",
                    newWords = listOf(
                        Word("w79_13", "棒", "bàng", "Hebat / luar biasa", "Kosakata", "你做得真棒！", "Nǐ zuò de zhēn bàng!", "Kamu melakukannya dengan sangat hebat!"),
                        Word("w79_14", "厉害", "lìhai", "Hebat / dahsyat", "Kosakata", "听到这个消息，我很吃惊。", "Tīngdào zhège xiāoxi, wǒ hěn chījīng.", "Mendengar berita ini, saya sangat terkejut."),
                        Word("w79_15", "吃惊", "chījīng", "Terkejut", "Kosakata", "听到这个消息，我很吃惊。", "Tīngdào zhège xiāoxi, wǒ hěn chījīng.", "Mendengar berita ini, saya sangat terkejut.")
                    ),
                    exercises = bab79Stage5Part1Exercises,
                    exercisesPart1 = bab79Stage5Part1Exercises,
                    exercisesPart2 = bab79Stage5Part2Exercises
                ),
                Lesson(
                    id = "u79_l6",
                    title = "Alam, Bumi & Sinar",
                    subtitle = "Kosakata 地球, 阳光, 挂",
                    grammarNote = "Latihan percakapan sehari-hari untuk 地球, 阳光, 挂.",
                    newWords = listOf(
                        Word("w79_16", "地球", "dìqiú", "Bumi", "Kosakata", "今天阳光很好。", "Jīntiān yángguāng hěn hǎo.", "Hari ini sinar mataharinya sangat bagus."),
                        Word("w79_17", "阳光", "yángguāng", "Sinar matahari", "Kosakata", "我们都生活在地球上。", "Wǒmen dōu shēnghuó zài dìqiú shàng.", "Kita semua hidup di atas bumi."),
                        Word("w79_18", "挂", "guà", "Menggantung", "Kosakata", "我们都生活在地球上。", "Wǒmen dōu shēnghuó zài dìqiú shàng.", "Kita semua hidup di atas bumi.")
                    ),
                    exercises = bab79Stage6Part1Exercises,
                    exercisesPart1 = bab79Stage6Part1Exercises,
                    exercisesPart2 = bab79Stage6Part2Exercises
                ),
                Lesson(
                    id = "u79_l7",
                    title = "Ujian & Rasa Bosan",
                    subtitle = "Kosakata 考生, 无聊",
                    grammarNote = "Latihan percakapan sehari-hari untuk 考生, 无聊.",
                    newWords = listOf(
                        Word("w79_19", "考生", "kǎoshēng", "Peserta ujian", "Kosakata", "这个电影很无聊。", "Zhège diànyǐng hěn wúliáo.", "Film ini sangat membosankan."),
                        Word("w79_20", "无聊", "wúliáo", "Membosankan", "Kosakata", "所有考生都已经准备好了。", "Suǒyǒu kǎoshēng dōu yǐjīng zhǔnbèi hǎole.", "Semua peserta ujian sudah siap.")
                    ),
                    exercises = bab79Stage7Part1Exercises,
                    exercisesPart1 = bab79Stage7Part1Exercises,
                    exercisesPart2 = bab79Stage7Part2Exercises
                )
            )
        ),

        // BAB 80: Energi, Mesin & Infrastruktur Modern (能源动力、机械工程与设施)
        UnitCourse(
            id = "unit_80",
            unitNumber = 80,
            title = "Energi & Infrastruktur Modern",
            subtitle = "Pabrik pintar, energi bersih, pom bensin, jembatan, pencegahan polusi, dan perawatan mesin",
            bannerTitle = "Energi & Infrastruktur Modern",
            emoji = "⚡",
            level = "Level 80 (HSK 4)",
            story = stories.getOrElse(79) { stories.first() },
            nodes = listOf(
                PathNode("u80_n1", "Pabrik & Infrastruktur", Color(0xFFFB8C00), NodeIconType.CAP, isCompleted = false, lessonId = "u80_l1"),
                PathNode("u80_n2", "Bahan Bakar & Semangat", Color(0xFFFB8C00), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u80_l2"),
                PathNode("u80_n3", "Perbaikan & Servis", Color(0xFFFB8C00), NodeIconType.CAP, isCompleted = false, lessonId = "u80_l3"),
                PathNode("u80_n4", "Udara & Polusi", Color(0xFFFB8C00), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u80_l4"),
                PathNode("u80_n5", "Posisi & Perbandingan", Color(0xFFFB8C00), NodeIconType.CAP, isCompleted = false, lessonId = "u80_l5"),
                PathNode("u80_n6", "Belajar & Akumulasi", Color(0xFFFB8C00), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u80_l6"),
                PathNode("u80_n7", "Perasaan & Daya Tahan", Color(0xFFFB8C00), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u80_l7"),
                PathNode("u80_n8", "Kuis Cerita Bab 80", Color(0xFFFB8C00), NodeIconType.BOOK, isCompleted = false, lessonId = "u80_l1"),
                PathNode("u80_n9", "Review & Checkpoint Bab 80", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u80_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u80_l1",
                    title = "Pabrik & Infrastruktur",
                    subtitle = "Kosakata 厂, 工厂, 桥",
                    grammarNote = "Latihan percakapan sehari-hari untuk 厂, 工厂, 桥.",
                    newWords = listOf(
                        Word("w80_1", "厂", "chǎng", "Pabrik / instalasi", "Kosakata", "爸爸在工厂上班。", "Bàba zài gōngchǎng shàngbān.", "Ayah bekerja di pabrik."),
                        Word("w80_2", "工厂", "gōngchǎng", "Pabrik", "Kosakata", "河边新修了一座大桥。", "Hébiān xīnxiūle yízuò dà qiáo.", "Di tepi sungai baru dibangun sebuah jembatan besar."),
                        Word("w80_3", "桥", "qiáo", "Jembatan", "Kosakata", "河边新修了一座大桥。", "Hébiān xīnxiūle yízuò dà qiáo.", "Di tepi sungai baru dibangun sebuah jembatan besar.")
                    ),
                    exercises = bab80Stage1Part1Exercises,
                    exercisesPart1 = bab80Stage1Part1Exercises,
                    exercisesPart2 = bab80Stage1Part2Exercises
                ),
                Lesson(
                    id = "u80_l2",
                    title = "Bahan Bakar & Semangat",
                    subtitle = "Kosakata 加油, 加油站, 力气",
                    grammarNote = "Latihan percakapan sehari-hari untuk 加油, 加油站, 力气.",
                    newWords = listOf(
                        Word("w80_4", "加油", "jiāyóu", "Isi BBM / semangat", "Kosakata", "你一定可以，加油！", "Nǐ yídìng kěyǐ, jiāyóu!", "Kamu pasti bisa, semangat!"),
                        Word("w80_5", "加油站", "jiāyóuzhàn", "Pom bensin / SPBU", "Kosakata", "我累得没有力气走路了。", "Wǒ lèide méiyǒu lìqi zǒulù le.", "Saya lelah sampai tidak punya tenaga untuk berjalan."),
                        Word("w80_6", "力气", "lìqi", "Tenaga fisik", "Kosakata", "我累得没有力气走路了。", "Wǒ lèide méiyǒu lìqi zǒulù le.", "Saya lelah sampai tidak punya tenaga untuk berjalan.")
                    ),
                    exercises = bab80Stage2Part1Exercises,
                    exercisesPart1 = bab80Stage2Part1Exercises,
                    exercisesPart2 = bab80Stage2Part2Exercises
                ),
                Lesson(
                    id = "u80_l3",
                    title = "Perbaikan & Servis",
                    subtitle = "Kosakata 修, 修理, 能否",
                    grammarNote = "Latihan percakapan sehari-hari untuk 修, 修理, 能否.",
                    newWords = listOf(
                        Word("w80_7", "修", "xiū", "Memperbaiki / membangun", "Kosakata", "爸爸在修自行车。", "Bàba zài xiū zìxíngchē.", "Ayah sedang memperbaiki sepeda."),
                        Word("w80_8", "修理", "xiūlǐ", "Memperbaiki / servis", "Kosakata", "请问明天能否修好这辆车？", "Qǐngwèn míngtiān néngfǒu xiūhǎo zhèliàng chē?", "Permisi, apakah besok mobil ini bisa selesai diperbaiki?"),
                        Word("w80_9", "能否", "néng fǒu", "Apakah bisa / dapatkah", "Kosakata", "请问明天能否修好这辆车？", "Qǐngwèn míngtiān néngfǒu xiūhǎo zhèliàng chē?", "Permisi, apakah besok mobil ini bisa selesai diperbaiki?")
                    ),
                    exercises = bab80Stage3Part1Exercises,
                    exercisesPart1 = bab80Stage3Part1Exercises,
                    exercisesPart2 = bab80Stage3Part2Exercises
                ),
                Lesson(
                    id = "u80_l4",
                    title = "Udara & Polusi",
                    subtitle = "Kosakata 空气, 气, 污染",
                    grammarNote = "Latihan percakapan sehari-hari untuk 空气, 气, 污染.",
                    newWords = listOf(
                        Word("w80_10", "空气", "kōngqì", "Udara / atmosfer", "Kosakata", "山上的空气很好。", "Shānshàng de kōngqì hěn hǎo.", "Udara di atas gunung sangat segar."),
                        Word("w80_11", "气", "qì", "Udara / gas / marah", "Kosakata", "请别生他的气。", "Qǐng bié shēng tā de qì.", "Tolong jangan marah padanya."),
                        Word("w80_12", "污染", "wūrǎn", "Polusi / mencemari", "Kosakata", "请别生他的气。", "Qǐng bié shēng tā de qì.", "Tolong jangan marah padanya.")
                    ),
                    exercises = bab80Stage4Part1Exercises,
                    exercisesPart1 = bab80Stage4Part1Exercises,
                    exercisesPart2 = bab80Stage4Part2Exercises
                ),
                Lesson(
                    id = "u80_l5",
                    title = "Posisi & Perbandingan",
                    subtitle = "Kosakata 底下, 之间, 高于",
                    grammarNote = "Latihan percakapan sehari-hari untuk 底下, 之间, 高于.",
                    newWords = listOf(
                        Word("w80_13", "底下", "dǐxia", "Di bawah", "Kosakata", "猫在桌子底下。", "Māo zài zhuōzi dǐxia.", "Kucing ada di bawah meja."),
                        Word("w80_14", "之间", "zhījiān", "Di antara", "Kosakata", "今年的气温高于去年。", "Jīnnián de qìwēn gāoyú qùnián.", "Suhu tahun ini lebih tinggi daripada tahun lalu."),
                        Word("w80_15", "高于", "gāoyú", "Lebih tinggi dari", "Kosakata", "今年的气温高于去年。", "Jīnnián de qìwēn gāoyú qùnián.", "Suhu tahun ini lebih tinggi daripada tahun lalu.")
                    ),
                    exercises = bab80Stage5Part1Exercises,
                    exercisesPart1 = bab80Stage5Part1Exercises,
                    exercisesPart2 = bab80Stage5Part2Exercises
                ),
                Lesson(
                    id = "u80_l6",
                    title = "Belajar & Akumulasi",
                    subtitle = "Kosakata 功课, 积累, 叫作",
                    grammarNote = "Latihan percakapan sehari-hari untuk 功课, 积累, 叫作.",
                    newWords = listOf(
                        Word("w80_16", "功课", "gōngkè", "Tugas pelajaran", "Kosakata", "我每天都复习功课。", "Wǒ měitiān dōu fùxí gōngkè.", "Saya mengulang pelajaran setiap hari."),
                        Word("w80_17", "积累", "jīlěi", "Mengumpulkan / mengakumulasi", "Kosakata", "这个地方叫作西湖。", "Zhège dìfang jiàozuò Xīhú.", "Tempat ini dinamakan Danau Barat."),
                        Word("w80_18", "叫作", "jiàozuò", "Disebut / dinamakan", "Kosakata", "这个地方叫作西湖。", "Zhège dìfang jiàozuò Xīhú.", "Tempat ini dinamakan Danau Barat.")
                    ),
                    exercises = bab80Stage6Part1Exercises,
                    exercisesPart1 = bab80Stage6Part1Exercises,
                    exercisesPart2 = bab80Stage6Part2Exercises
                ),
                Lesson(
                    id = "u80_l7",
                    title = "Perasaan & Daya Tahan",
                    subtitle = "Kosakata 愉快, 受不了",
                    grammarNote = "Latihan percakapan sehari-hari untuk 愉快, 受不了.",
                    newWords = listOf(
                        Word("w80_19", "愉快", "yúkuài", "Gembira / menyenangkan", "Kosakata", "祝你周末愉快！", "Zhù nǐ zhōumò yúkuài!", "Semoga akhir pekanmu menyenangkan!"),
                        Word("w80_20", "受不了", "shòubuliǎo", "Tak tahan", "Kosakata", "我们度过了愉快的一天。", "Wǒmen dùguòle yúkuài de yìtiān.", "Kami menghabiskan satu hari yang menyenangkan.")
                    ),
                    exercises = bab80Stage7Part1Exercises,
                    exercisesPart1 = bab80Stage7Part1Exercises,
                    exercisesPart2 = bab80Stage7Part2Exercises
                )
            )
        )
    )
}
