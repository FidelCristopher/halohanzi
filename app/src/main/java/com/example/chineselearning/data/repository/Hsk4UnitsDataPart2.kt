package com.example.chineselearning.data.repository

import androidx.compose.ui.graphics.Color
import com.example.chineselearning.data.model.Lesson
import com.example.chineselearning.data.model.NodeIconType
import com.example.chineselearning.data.model.PathNode
import com.example.chineselearning.data.model.UnitCourse
import com.example.chineselearning.data.model.Word

val hsk4UnitsPart2: List<UnitCourse> by lazy {
    val stories = LearningRepository.stories
    listOf(
        // BAB 81: Bandara, Keamanan & Penerbangan (航空出行、安检登机与旅途)
        UnitCourse(
            id = "unit_81",
            unitNumber = 81,
            title = "Bandara, Keamanan & Penerbangan",
            subtitle = "Pemeriksaan keamanan, paspor, visa, bagasi, jadwal penerbangan, transit, dan perjalanan jarak jauh",
            bannerTitle = "Bandara & Penerbangan",
            emoji = "✈️",
            level = "Level 81 (HSK 4)",
            story = stories.getOrElse(80) { stories.first() },
            nodes = listOf(
                PathNode("u81_n1", "Pemesanan & Visa", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u81_l1"),
                PathNode("u81_n2", "Penumpang & Naik Kendaraan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u81_l2"),
                PathNode("u81_n3", "Keamanan & Naik Pesawat", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u81_l3"),
                PathNode("u81_n4", "Penerbangan & Transit", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u81_l4"),
                PathNode("u81_n5", "Jadwal, Tunda & Batal", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u81_l5"),
                PathNode("u81_n6", "Perjalanan Bisnis & Hotel", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u81_l6"),
                PathNode("u81_n7", "Mengambil & Tertinggal", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u81_l7"),
                PathNode("u81_n8", "Kuis Cerita Bab 81", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u81_l1"),
                PathNode("u81_n9", "Review & Checkpoint Bab 81", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u81_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u81_l1",
                    title = "Pemesanan & Visa",
                    subtitle = "Kosakata 订, 签证, 降价",
                    grammarNote = "Latihan percakapan sehari-hari untuk 订, 签证, 降价.",
                    newWords = listOf(
                        Word("w81_1", "订", "dìng", "Memesan", "Kosakata", "我订了机票。", "Wǒ dìng le jīpiào.", "Saya sudah memesan tiket pesawat."),
                        Word("w81_2", "签证", "qiānzhèng", "Visa", "Kosakata", "去国外旅行需要办签证。", "Qù guówài lǚxíng xūyào bàn qiānzhèng.", "Pergi berwisata ke luar negeri perlu mengurus visa."),
                        Word("w81_3", "降价", "jiàngjià", "Turun harga / diskon", "Kosakata", "去国外旅行需要办签证。", "Qù guówài lǚxíng xūyào bàn qiānzhèng.", "Pergi berwisata ke luar negeri perlu mengurus visa.")
                    ),
                    exercises = bab81Stage1Part1Exercises,
                    exercisesPart1 = bab81Stage1Part1Exercises,
                    exercisesPart2 = bab81Stage1Part2Exercises
                ),
                Lesson(
                    id = "u81_l2",
                    title = "Penumpang & Naik Kendaraan",
                    subtitle = "Kosakata 乘, 乘客, 旅客",
                    grammarNote = "Latihan percakapan sehari-hari untuk 乘, 乘客, 旅客.",
                    newWords = listOf(
                        Word("w81_4", "乘", "chéng", "Naik / mengendarai", "Kosakata", "我乘飞机去上海。", "Wǒ chéng fēijī qù Shànghǎi.", "Saya naik pesawat pergi ke Shanghai."),
                        Word("w81_5", "乘客", "chéngkè", "Penumpang", "Kosakata", "请各位乘客系好安全带。", "Qǐng gèwèi chéngkè jìhǎo ānquándài.", "Dimohon para penumpang memasang sabuk pengaman."),
                        Word("w81_6", "旅客", "lǚkè", "Pelancong / penumpang", "Kosakata", "请各位乘客系好安全带。", "Qǐng gèwèi chéngkè jìhǎo ānquándài.", "Dimohon para penumpang memasang sabuk pengaman.")
                    ),
                    exercises = bab81Stage2Part1Exercises,
                    exercisesPart1 = bab81Stage2Part1Exercises,
                    exercisesPart2 = bab81Stage2Part2Exercises
                ),
                Lesson(
                    id = "u81_l3",
                    title = "Keamanan & Naik Pesawat",
                    subtitle = "Kosakata 安检, 登机, 座位",
                    grammarNote = "Latihan percakapan sehari-hari untuk 安检, 登机, 座位.",
                    newWords = listOf(
                        Word("w81_7", "安检", "ānjiǎn", "Pemeriksaan keamanan", "Kosakata", "我们正在过安检。", "Wǒmen zhèngzài guò ānjiǎn.", "Kami sedang melewati pemeriksaan keamanan."),
                        Word("w81_8", "登机", "dēngjī", "Naik pesawat", "Kosakata", "请问我的座位在哪儿？", "Qǐngwèn wǒde zuòwèi zài nǎr?", "Permisi, di mana kursi saya?"),
                        Word("w81_9", "座位", "zuòwèi", "Kursi / tempat duduk", "Kosakata", "请问我的座位在哪儿？", "Qǐngwèn wǒde zuòwèi zài nǎr?", "Permisi, di mana kursi saya?")
                    ),
                    exercises = bab81Stage3Part1Exercises,
                    exercisesPart1 = bab81Stage3Part1Exercises,
                    exercisesPart2 = bab81Stage3Part2Exercises
                ),
                Lesson(
                    id = "u81_l4",
                    title = "Penerbangan & Transit",
                    subtitle = "Kosakata 航班, 转机, 降落",
                    grammarNote = "Latihan percakapan sehari-hari untuk 航班, 转机, 降落.",
                    newWords = listOf(
                        Word("w81_10", "航班", "hángbān", "Penerbangan", "Kosakata", "飞机已经降落了。", "Fēijī yǐjīng jiàngluò le.", "Pesawat sudah mendarat."),
                        Word("w81_11", "转机", "zhuǎnjī", "Transit pesawat", "Kosakata", "请问这趟航班几点起飞？", "Qǐngwèn zhètàng hángbān jǐdiǎn qǐfēi?", "Permisi, penerbangan ini lepas landas jam berapa?"),
                        Word("w81_12", "降落", "jiàngluò", "Mendarat", "Kosakata", "请问这趟航班几点起飞？", "Qǐngwèn zhètàng hángbān jǐdiǎn qǐfēi?", "Permisi, penerbangan ini lepas landas jam berapa?")
                    ),
                    exercises = bab81Stage4Part1Exercises,
                    exercisesPart1 = bab81Stage4Part1Exercises,
                    exercisesPart2 = bab81Stage4Part2Exercises
                ),
                Lesson(
                    id = "u81_l5",
                    title = "Jadwal, Tunda & Batal",
                    subtitle = "Kosakata 推迟, 取消, 及时",
                    grammarNote = "Latihan percakapan sehari-hari untuk 推迟, 取消, 及时.",
                    newWords = listOf(
                        Word("w81_13", "推迟", "tuīchí", "Menunda", "Kosakata", "会议推迟了一小时。", "Huìyì tuīchí le yìxiǎoshí.", "Rapat ditunda satu jam."),
                        Word("w81_14", "取消", "qǔxiāo", "Membatalkan", "Kosakata", "谢谢你及时通知我。", "Xièxie nǐ jíshí tōngzhī wǒ.", "Terima kasih kamu segera memberi tahu saya."),
                        Word("w81_15", "及时", "jíshí", "Tepat waktu / segera", "Kosakata", "谢谢你及时通知我。", "Xièxie nǐ jíshí tōngzhī wǒ.", "Terima kasih kamu segera memberi tahu saya.")
                    ),
                    exercises = bab81Stage5Part1Exercises,
                    exercisesPart1 = bab81Stage5Part1Exercises,
                    exercisesPart2 = bab81Stage5Part2Exercises
                ),
                Lesson(
                    id = "u81_l6",
                    title = "Perjalanan Bisnis & Hotel",
                    subtitle = "Kosakata 出差, 入住, 到来",
                    grammarNote = "Latihan percakapan sehari-hari untuk 出差, 入住, 到来.",
                    newWords = listOf(
                        Word("w81_16", "出差", "chūchāi", "Perjalanan bisnis", "Kosakata", "爸爸下周去出差。", "Bàba xiàzhōu qù chūchāi.", "Ayah minggu depan pergi dinas."),
                        Word("w81_17", "入住", "rùzhù", "Check-in hotel", "Kosakata", "我们下午两点可以入住酒店。", "Wǒmen xiàwǔ liǎngdiǎn kěyǐ rùzhù jiǔdiàn.", "Kita bisa check-in hotel jam dua siang."),
                        Word("w81_18", "到来", "dàolái", "Tiba / kedatangan", "Kosakata", "我们下午两点可以入住酒店。", "Wǒmen xiàwǔ liǎngdiǎn kěyǐ rùzhù jiǔdiàn.", "Kita bisa check-in hotel jam dua siang.")
                    ),
                    exercises = bab81Stage6Part1Exercises,
                    exercisesPart1 = bab81Stage6Part1Exercises,
                    exercisesPart2 = bab81Stage6Part2Exercises
                ),
                Lesson(
                    id = "u81_l7",
                    title = "Mengambil & Tertinggal",
                    subtitle = "Kosakata 取, 落",
                    grammarNote = "Latihan percakapan sehari-hari untuk 取, 落.",
                    newWords = listOf(
                        Word("w81_19", "取", "qǔ", "Mengambil", "Kosakata", "我去取行李。", "Wǒ qù qǔ xíngli.", "Saya pergi mengambil bagasi."),
                        Word("w81_20", "落", "luò", "Jatuh / tertinggal", "Kosakata", "我把手机落在车上了。", "Wǒ bǎ shǒujī luòzài chēshàng le.", "Ponsel saya tertinggal di dalam mobil.")
                    ),
                    exercises = bab81Stage7Part1Exercises,
                    exercisesPart1 = bab81Stage7Part1Exercises,
                    exercisesPart2 = bab81Stage7Part2Exercises
                )
            )
        ),

        // BAB 82: Lalu Lintas, Kendaraan & Keselamatan Jalan (道路交通、车辆驾驶与安全)
        UnitCourse(
            id = "unit_82",
            unitNumber = 82,
            title = "Lalu Lintas, Kendaraan & Keselamatan Jalan",
            subtitle = "Berkendara, kemacetan, rambu lalu lintas, transportasi umum, parkir, dan keselamatan di jalan",
            bannerTitle = "Lalu Lintas & Jalan Raya",
            emoji = "🚗",
            level = "Level 82 (HSK 4)",
            story = stories.getOrElse(81) { stories.first() },
            nodes = listOf(
                PathNode("u82_n1", "Jalan Raya & Persimpangan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u82_l1"),
                PathNode("u82_n2", "Lalu Lintas & Jalan Kota", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u82_l2"),
                PathNode("u82_n3", "Kendaraan Modern", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u82_l3"),
                PathNode("u82_n4", "Kecepatan Kendaraan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u82_l4"),
                PathNode("u82_n5", "Parkir & Area Parkir", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u82_l5"),
                PathNode("u82_n6", "Berhenti & Cepat", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u82_l6"),
                PathNode("u82_n7", "Makan Cepat & Malam", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u82_l7"),
                PathNode("u82_n8", "Kuis Cerita Bab 82", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u82_l1"),
                PathNode("u82_n9", "Review & Checkpoint Bab 82", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u82_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u82_l1",
                    title = "Jalan Raya & Persimpangan",
                    subtitle = "Kosakata 道路, 公路, 十字路口",
                    grammarNote = "Latihan percakapan sehari-hari untuk 道路, 公路, 十字路口.",
                    newWords = listOf(
                        Word("w82_1", "道路", "dàolù", "Jalan / jalur", "Kosakata", "这条道路很宽。", "Zhètiáo dàolù hěn kuān.", "Jalan ini sangat lebar."),
                        Word("w82_2", "公路", "gōnglù", "Jalan raya", "Kosakata", "这条公路通往机场。", "Zhètiáo gōnglù tōng wǎng jīchǎng.", "Jalan raya ini menuju ke bandara."),
                        Word("w82_3", "十字路口", "shízì lùkǒu", "Persimpangan jalan", "Kosakata", "这条公路通往机场。", "Zhètiáo gōnglù tōng wǎng jīchǎng.", "Jalan raya ini menuju ke bandara.")
                    ),
                    exercises = bab82Stage1Part1Exercises,
                    exercisesPart1 = bab82Stage1Part1Exercises,
                    exercisesPart2 = bab82Stage1Part2Exercises
                ),
                Lesson(
                    id = "u82_l2",
                    title = "Lalu Lintas & Jalan Kota",
                    subtitle = "Kosakata 交通, 街道, 堵车",
                    grammarNote = "Latihan percakapan sehari-hari untuk 交通, 街道, 堵车.",
                    newWords = listOf(
                        Word("w82_4", "交通", "jiāotōng", "Lalu lintas", "Kosakata", "这里交通很方便。", "Zhèlǐ jiāotōng hěn fāngbiàn.", "Lalu lintas di sini sangat praktis."),
                        Word("w82_5", "街道", "jiēdào", "Jalan kota", "Kosakata", "这条街道非常干净漂亮。", "Zhètiáo jiēdào fēicháng gānjìng piàoliang.", "Jalan kota ini sangat bersih dan indah."),
                        Word("w82_6", "堵车", "dǔchē", "Macet lalu lintas", "Kosakata", "这条街道非常干净漂亮。", "Zhètiáo jiēdào fēicháng gānjìng piàoliang.", "Jalan kota ini sangat bersih dan indah.")
                    ),
                    exercises = bab82Stage2Part1Exercises,
                    exercisesPart1 = bab82Stage2Part1Exercises,
                    exercisesPart2 = bab82Stage2Part2Exercises
                ),
                Lesson(
                    id = "u82_l3",
                    title = "Kendaraan Modern",
                    subtitle = "Kosakata 电动车, 动车, 通",
                    grammarNote = "Latihan percakapan sehari-hari untuk 电动车, 动车, 通.",
                    newWords = listOf(
                        Word("w82_7", "电动车", "diàndòngchē", "Kendaraan listrik", "Kosakata", "哥哥骑电动车上班。", "Gēge qí diàndòngchē shàngbān.", "Kakak naik motor listrik ke kantor."),
                        Word("w82_8", "动车", "dòngchē", "Kereta cepat", "Kosakata", "这条路直接通到火车站。", "Zhètiáo lù zhíjiē tōng dào huǒchēzhàn.", "Jalan ini langsung tembus ke stasiun kereta."),
                        Word("w82_9", "通", "tōng", "Tembus / terhubung / lancar", "Kosakata", "这条路直接通到火车站。", "Zhètiáo lù zhíjiē tōng dào huǒchēzhàn.", "Jalan ini langsung tembus ke stasiun kereta.")
                    ),
                    exercises = bab82Stage3Part1Exercises,
                    exercisesPart1 = bab82Stage3Part1Exercises,
                    exercisesPart2 = bab82Stage3Part2Exercises
                ),
                Lesson(
                    id = "u82_l4",
                    title = "Kecepatan Kendaraan",
                    subtitle = "Kosakata 速度, 车速, 高速",
                    grammarNote = "Latihan percakapan sehari-hari untuk 速度, 车速, 高速.",
                    newWords = listOf(
                        Word("w82_10", "速度", "sùdù", "Kecepatan", "Kosakata", "火车的速度很快。", "Huǒchēde sùdù hěn kuài.", "Kecepatan kereta sangat tinggi."),
                        Word("w82_11", "车速", "chēsù", "Kecepatan kendaraan", "Kosakata", "高速公路上不能停车。", "Gāosù gōnglù shàng bùnéng tíngchē.", "Di jalan tol tidak boleh berhenti parkir."),
                        Word("w82_12", "高速", "gāosù", "Kecepatan tinggi / jalan tol", "Kosakata", "高速公路上不能停车。", "Gāosù gōnglù shàng bùnéng tíngchē.", "Di jalan tol tidak boleh berhenti parkir.")
                    ),
                    exercises = bab82Stage4Part1Exercises,
                    exercisesPart1 = bab82Stage4Part1Exercises,
                    exercisesPart2 = bab82Stage4Part2Exercises
                ),
                Lesson(
                    id = "u82_l5",
                    title = "Parkir & Area Parkir",
                    subtitle = "Kosakata 停车, 车位, 停车场",
                    grammarNote = "Latihan percakapan sehari-hari untuk 停车, 车位, 停车场.",
                    newWords = listOf(
                        Word("w82_13", "停车", "tíngchē", "Memarkir kendaraan", "Kosakata", "这里可以停车吗？", "Zhèlǐ kěyǐ tíngchē ma?", "Apakah di sini boleh parkir?"),
                        Word("w82_14", "车位", "chēwèi", "Tempat parkir", "Kosakata", "周末商场的车位很难找。", "Zhōumò shāngchǎng de chēwèi hěn nánzhǎo.", "Saat akhir pekan, tempat parkir di mal sangat sulit dicari."),
                        Word("w82_15", "停车场", "tíngchēchǎng", "Area parkir", "Kosakata", "周末商场的车位很难找。", "Zhōumò shāngchǎng de chēwèi hěn nánzhǎo.", "Saat akhir pekan, tempat parkir di mal sangat sulit dicari.")
                    ),
                    exercises = bab82Stage5Part1Exercises,
                    exercisesPart1 = bab82Stage5Part1Exercises,
                    exercisesPart2 = bab82Stage5Part2Exercises
                ),
                Lesson(
                    id = "u82_l6",
                    title = "Berhenti & Cepat",
                    subtitle = "Kosakata 停, 停止, 快速",
                    grammarNote = "Latihan percakapan sehari-hari untuk 停, 停止, 快速.",
                    newWords = listOf(
                        Word("w82_16", "停", "tíng", "Berhenti", "Kosakata", "雨终于停了。", "Yǔ zhōngyú tíng le.", "Hujannya akhirnya berhenti."),
                        Word("w82_17", "停止", "tíngzhǐ", "Berhenti / menghentikan", "Kosakata", "这座城市正在快速发展。", "Zhèzuò chéngshì zhèngzài kuàisù fāzhǎn.", "Kota ini sedang berkembang dengan cepat."),
                        Word("w82_18", "快速", "kuàisù", "Cepat / kilat", "Kosakata", "这座城市正在快速发展。", "Zhèzuò chéngshì zhèngzài kuàisù fāzhǎn.", "Kota ini sedang berkembang dengan cepat.")
                    ),
                    exercises = bab82Stage6Part1Exercises,
                    exercisesPart1 = bab82Stage6Part1Exercises,
                    exercisesPart2 = bab82Stage6Part2Exercises
                ),
                Lesson(
                    id = "u82_l7",
                    title = "Makan Cepat & Malam",
                    subtitle = "Kosakata 快餐, 晚安",
                    grammarNote = "Latihan percakapan sehari-hari untuk 快餐, 晚安.",
                    newWords = listOf(
                        Word("w82_19", "快餐", "kuàicān", "Makanan cepat saji", "Kosakata", "晚安，明天见！", "Wǎn’ān, míngtiān jiàn!", "Selamat malam, sampai jumpa besok!"),
                        Word("w82_20", "晚安", "wǎn’ān", "Selamat malam", "Kosakata", "少吃快餐对身体更好。", "Shǎochī kuàicān duì shēntǐ gèng hǎo.", "Mengurangi makan cepat saji lebih baik untuk tubuh.")
                    ),
                    exercises = bab82Stage7Part1Exercises,
                    exercisesPart1 = bab82Stage7Part1Exercises,
                    exercisesPart2 = bab82Stage7Part2Exercises
                )
            )
        ),

        // BAB 83: Pariwisata, Pemandangan & Akomodasi (旅游观光、风景名胜与住宿)
        UnitCourse(
            id = "unit_83",
            unitNumber = 83,
            title = "Pariwisata, Pemandangan & Akomodasi",
            subtitle = "Destinasi wisata, pemandu, penginapan, pemandangan indah, foto kenangan, dan pengalaman liburan",
            bannerTitle = "Pariwisata & Pemandangan",
            emoji = "🏞️",
            level = "Level 83 (HSK 4)",
            story = stories.getOrElse(82) { stories.first() },
            nodes = listOf(
                PathNode("u83_n1", "Liburan & Masa Cuti", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u83_l1"),
                PathNode("u83_n2", "Berwisata & Pemandu", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u83_l2"),
                PathNode("u83_n3", "Objek & Kawasan Wisata", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u83_l3"),
                PathNode("u83_n4", "Pemandangan & Panorama", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u83_l4"),
                PathNode("u83_n5", "Mengunjungi & Memotret", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u83_l5"),
                PathNode("u83_n6", "Penginapan & Ruang", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u83_l6"),
                PathNode("u83_n7", "Foto & Minuman Tradisional", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u83_l7"),
                PathNode("u83_n8", "Kuis Cerita Bab 83", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u83_l1"),
                PathNode("u83_n9", "Review & Checkpoint Bab 83", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u83_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u83_l1",
                    title = "Liburan & Masa Cuti",
                    subtitle = "Kosakata 假日, 寒假, 暑假",
                    grammarNote = "Latihan percakapan sehari-hari untuk 假日, 寒假, 暑假.",
                    newWords = listOf(
                        Word("w83_1", "假日", "jiàrì", "Hari libur", "Kosakata", "暑假快到了。", "Shǔjià kuài dào le.", "Liburan musim panas segera tiba."),
                        Word("w83_2", "寒假", "hánjià", "Liburan musim dingin", "Kosakata", "祝大家假日快乐！", "Zhù dàjiā jiàrì kuàilè!", "Selamat hari libur untuk semuanya!"),
                        Word("w83_3", "暑假", "shǔjià", "Liburan musim panas", "Kosakata", "祝大家假日快乐！", "Zhù dàjiā jiàrì kuàilè!", "Selamat hari libur untuk semuanya!")
                    ),
                    exercises = bab83Stage1Part1Exercises,
                    exercisesPart1 = bab83Stage1Part1Exercises,
                    exercisesPart2 = bab83Stage1Part2Exercises
                ),
                Lesson(
                    id = "u83_l2",
                    title = "Berwisata & Pemandu",
                    subtitle = "Kosakata 旅行, 度假, 导游",
                    grammarNote = "Latihan percakapan sehari-hari untuk 旅行, 度假, 导游.",
                    newWords = listOf(
                        Word("w83_4", "旅行", "lǚxíng", "Bepergian / berwisata", "Kosakata", "我很喜欢旅行。", "Wǒ hěn xǐhuan lǚxíng.", "Saya sangat suka berwisata."),
                        Word("w83_5", "度假", "dùjià", "Berlibur", "Kosakata", "我们打算去海边度假。", "Wǒmen dǎsuàn qù hǎibiān dùjià.", "Kami berencana pergi berlibur ke pantai."),
                        Word("w83_6", "导游", "dǎoyóu", "Pemandu wisata", "Kosakata", "我们打算去海边度假。", "Wǒmen dǎsuàn qù hǎibiān dùjià.", "Kami berencana pergi berlibur ke pantai.")
                    ),
                    exercises = bab83Stage2Part1Exercises,
                    exercisesPart1 = bab83Stage2Part1Exercises,
                    exercisesPart2 = bab83Stage2Part2Exercises
                ),
                Lesson(
                    id = "u83_l3",
                    title = "Objek & Kawasan Wisata",
                    subtitle = "Kosakata 景点, 景区, 著名",
                    grammarNote = "Latihan percakapan sehari-hari untuk 景点, 景区, 著名.",
                    newWords = listOf(
                        Word("w83_7", "景点", "jǐngdiǎn", "Objek wisata", "Kosakata", "长城非常著名。", "Chángchéng fēicháng zhùmíng.", "Tembok Besar sangat terkenal."),
                        Word("w83_8", "景区", "jǐngqū", "Kawasan wisata", "Kosakata", "假日的景区里人很多。", "Jiàrì de jǐngqū lǐ rén hěnduō.", "Di kawasan wisata saat hari libur orangnya sangat ramai."),
                        Word("w83_9", "著名", "zhùmíng", "Terkenal / tersohor", "Kosakata", "假日的景区里人很多。", "Jiàrì de jǐngqū lǐ rén hěnduō.", "Di kawasan wisata saat hari libur orangnya sangat ramai.")
                    ),
                    exercises = bab83Stage3Part1Exercises,
                    exercisesPart1 = bab83Stage3Part1Exercises,
                    exercisesPart2 = bab83Stage3Part2Exercises
                ),
                Lesson(
                    id = "u83_l4",
                    title = "Pemandangan & Panorama",
                    subtitle = "Kosakata 风景, 景色, 美景",
                    grammarNote = "Latihan percakapan sehari-hari untuk 风景, 景色, 美景.",
                    newWords = listOf(
                        Word("w83_10", "风景", "fēngjǐng", "Pemandangan", "Kosakata", "这里的风景真美！", "Zhèlǐ de fēngjǐng zhēn měi!", "Pemandangan di sini sungguh indah!"),
                        Word("w83_11", "景色", "jǐngsè", "Panorama / pemandangan", "Kosakata", "山顶上可以看到很多美景。", "Shāndǐng shàng kěyǐ kàndào hěnduō měijǐng.", "Di puncak gunung bisa melihat banyak pemandangan indah."),
                        Word("w83_12", "美景", "měijǐng", "Pemandangan indah", "Kosakata", "山顶上可以看到很多美景。", "Shāndǐng shàng kěyǐ kàndào hěnduō měijǐng.", "Di puncak gunung bisa melihat banyak pemandangan indah.")
                    ),
                    exercises = bab83Stage4Part1Exercises,
                    exercisesPart1 = bab83Stage4Part1Exercises,
                    exercisesPart2 = bab83Stage4Part2Exercises
                ),
                Lesson(
                    id = "u83_l5",
                    title = "Mengunjungi & Memotret",
                    subtitle = "Kosakata 参观, 观看, 拍",
                    grammarNote = "Latihan percakapan sehari-hari untuk 参观, 观看, 拍.",
                    newWords = listOf(
                        Word("w83_13", "参观", "cānguān", "Mengunjungi / tur", "Kosakata", "我们去参观博物馆。", "Wǒmen qù cānguān bówùguǎn.", "Kami pergi mengunjungi museum."),
                        Word("w83_14", "观看", "guānkàn", "Menonton / menyaksikan", "Kosakata", "大家一起观看了这场比赛。", "Dàjiā yìqǐ guānkàn le zhèchǎng bǐsài.", "Semua orang bersama-sama menyaksikan pertandingan ini."),
                        Word("w83_15", "拍", "pāi", "Memotret / menepuk", "Kosakata", "大家一起观看了这场比赛。", "Dàjiā yìqǐ guānkàn le zhèchǎng bǐsài.", "Semua orang bersama-sama menyaksikan pertandingan ini.")
                    ),
                    exercises = bab83Stage5Part1Exercises,
                    exercisesPart1 = bab83Stage5Part1Exercises,
                    exercisesPart2 = bab83Stage5Part2Exercises
                ),
                Lesson(
                    id = "u83_l6",
                    title = "Penginapan & Ruang",
                    subtitle = "Kosakata 旅馆, 大厅, 客厅",
                    grammarNote = "Latihan percakapan sehari-hari untuk 旅馆, 大厅, 客厅.",
                    newWords = listOf(
                        Word("w83_16", "旅馆", "lǚguǎn", "Penginapan / hotel", "Kosakata", "这家旅馆很干净。", "Zhèjiā lǚguǎn hěn gānjìng.", "Penginapan ini sangat bersih."),
                        Word("w83_17", "大厅", "dàtīng", "Lobi / aula", "Kosakata", "我们在旅馆大厅等你。", "Wǒmen zài lǚguǎn dàtīng děng nǐ.", "Kami menunggumu di lobi penginapan."),
                        Word("w83_18", "客厅", "kètīng", "Ruang tamu", "Kosakata", "我们在旅馆大厅等你。", "Wǒmen zài lǚguǎn dàtīng děng nǐ.", "Kami menunggumu di lobi penginapan.")
                    ),
                    exercises = bab83Stage6Part1Exercises,
                    exercisesPart1 = bab83Stage6Part1Exercises,
                    exercisesPart2 = bab83Stage6Part2Exercises
                ),
                Lesson(
                    id = "u83_l7",
                    title = "Foto & Minuman Tradisional",
                    subtitle = "Kosakata 图片, 白酒",
                    grammarNote = "Latihan percakapan sehari-hari untuk 图片, 白酒.",
                    newWords = listOf(
                        Word("w83_19", "图片", "túpiàn", "Gambar / foto", "Kosakata", "这张图片很好看。", "Zhèzhāng túpiàn hěn hǎokàn.", "Gambar ini sangat bagus."),
                        Word("w83_20", "白酒", "báijiǔ", "Arak putih tradisional", "Kosakata", "请把那些图片发给我。", "Qǐng bǎ nàxiē túpiàn fāgěi wǒ.", "Tolong kirimkan gambar-gambar itu kepada saya.")
                    ),
                    exercises = bab83Stage7Part1Exercises,
                    exercisesPart1 = bab83Stage7Part1Exercises,
                    exercisesPart2 = bab83Stage7Part2Exercises
                )
            )
        ),

        // BAB 84: Tata Ruang Kota, Bangunan & Lingkungan Hunian (城市建筑、街区布局与居住)
        UnitCourse(
            id = "unit_84",
            unitNumber = 84,
            title = "Tata Ruang Kota, Bangunan & Lingkungan Hunian",
            subtitle = "Arsitektur, apartemen, sewa rumah, fasilitas umum, tata kota, dan kenyamanan lingkungan tempat tinggal",
            bannerTitle = "Tata Kota & Hunian",
            emoji = "🏙️",
            level = "Level 84 (HSK 4)",
            story = stories.getOrElse(83) { stories.first() },
            nodes = listOf(
                PathNode("u84_n1", "Kota, Pusat & Pinggiran", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u84_l1"),
                PathNode("u84_n2", "Desa & Bagian Rumah", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u84_l2"),
                PathNode("u84_n3", "Jendela & Pintu Keluar", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u84_l3"),
                PathNode("u84_n4", "Pintu Masuk & Berkunjung", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u84_l4"),
                PathNode("u84_n5", "Sewa & Pemilik Rumah", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u84_l5"),
                PathNode("u84_n6", "Biaya Sewa & Kemudahan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u84_l6"),
                PathNode("u84_n7", "Jumlah Besar & Kelaziman", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u84_l7"),
                PathNode("u84_n8", "Kuis Cerita Bab 84", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u84_l1"),
                PathNode("u84_n9", "Review & Checkpoint Bab 84", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u84_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u84_l1",
                    title = "Kota, Pusat & Pinggiran",
                    subtitle = "Kosakata 城, 市区, 郊区",
                    grammarNote = "Latihan percakapan sehari-hari untuk 城, 市区, 郊区.",
                    newWords = listOf(
                        Word("w84_1", "城", "chéng", "Kota", "Kosakata", "我住在市区。", "Wǒ zhù zài shìqū.", "Saya tinggal di pusat kota."),
                        Word("w84_2", "市区", "shìqū", "Pusat kota", "Kosakata", "这座古城有很长的历史。", "Zhèzuò gǔchéng yǒu hěncháng de lìshǐ.", "Kota tua ini memiliki sejarah yang sangat panjang."),
                        Word("w84_3", "郊区", "jiāoqū", "Pinggiran kota", "Kosakata", "这座古城有很长的历史。", "Zhèzuò gǔchéng yǒu hěncháng de lìshǐ.", "Kota tua ini memiliki sejarah yang sangat panjang.")
                    ),
                    exercises = bab84Stage1Part1Exercises,
                    exercisesPart1 = bab84Stage1Part1Exercises,
                    exercisesPart2 = bab84Stage1Part2Exercises
                ),
                Lesson(
                    id = "u84_l2",
                    title = "Desa & Bagian Rumah",
                    subtitle = "Kosakata 村, 厨房, 院子",
                    grammarNote = "Latihan percakapan sehari-hari untuk 村, 厨房, 院子.",
                    newWords = listOf(
                        Word("w84_4", "村", "cūn", "Desa", "Kosakata", "妈妈在厨房做饭。", "Māma zài chúfáng zuòfàn.", "Ibu sedang memasak di dapur."),
                        Word("w84_5", "厨房", "chúfáng", "Dapur", "Kosakata", "奶奶住在一个美丽的村里。", "Nǎinai zhùzài yígè měilì de cūnlǐ.", "Nenek tinggal di sebuah desa yang indah."),
                        Word("w84_6", "院子", "yuànzi", "Halaman rumah", "Kosakata", "奶奶住在一个美丽的村里。", "Nǎinai zhùzài yígè měilì de cūnlǐ.", "Nenek tinggal di sebuah desa yang indah.")
                    ),
                    exercises = bab84Stage2Part1Exercises,
                    exercisesPart1 = bab84Stage2Part1Exercises,
                    exercisesPart2 = bab84Stage2Part2Exercises
                ),
                Lesson(
                    id = "u84_l3",
                    title = "Jendela & Pintu Keluar",
                    subtitle = "Kosakata 窗, 窗户, 出口",
                    grammarNote = "Latihan percakapan sehari-hari untuk 窗, 窗户, 出口.",
                    newWords = listOf(
                        Word("w84_7", "窗", "chuāng", "Jendela", "Kosakata", "请打开窗户吧。", "Qǐng dǎkāi chuānghu ba.", "Tolong buka jendelanya ya."),
                        Word("w84_8", "窗户", "chuānghu", "Jendela rumah", "Kosakata", "外边下雨了，快关窗吧。", "Wàibian xiàyǔle, kuài guān chuāng ba.", "Di luar hujan, cepat tutup jendela ya."),
                        Word("w84_9", "出口", "chūkǒu", "Pintu keluar", "Kosakata", "外边下雨了，快关窗吧。", "Wàibian xiàyǔle, kuài guān chuāng ba.", "Di luar hujan, cepat tutup jendela ya.")
                    ),
                    exercises = bab84Stage3Part1Exercises,
                    exercisesPart1 = bab84Stage3Part1Exercises,
                    exercisesPart2 = bab84Stage3Part2Exercises
                ),
                Lesson(
                    id = "u84_l4",
                    title = "Pintu Masuk & Berkunjung",
                    subtitle = "Kosakata 入, 入口, 上门",
                    grammarNote = "Latihan percakapan sehari-hari untuk 入, 入口, 上门.",
                    newWords = listOf(
                        Word("w84_10", "入", "rù", "Masuk", "Kosakata", "公园入口在那里。", "Gōngyuán rùkǒu zài nàlǐ.", "Pintu masuk taman ada di sana."),
                        Word("w84_11", "入口", "rùkǒu", "Pintu masuk", "Kosakata", "这家店可以上门修理电脑。", "Zhèjiā diàn kěyǐ shàngmén xiūlǐ diànnǎo.", "Toko ini bisa datang ke rumah untuk memperbaiki komputer."),
                        Word("w84_12", "上门", "shàngmén", "Datang ke rumah", "Kosakata", "这家店可以上门修理电脑。", "Zhèjiā diàn kěyǐ shàngmén xiūlǐ diànnǎo.", "Toko ini bisa datang ke rumah untuk memperbaiki komputer.")
                    ),
                    exercises = bab84Stage4Part1Exercises,
                    exercisesPart1 = bab84Stage4Part1Exercises,
                    exercisesPart2 = bab84Stage4Part2Exercises
                ),
                Lesson(
                    id = "u84_l5",
                    title = "Sewa & Pemilik Rumah",
                    subtitle = "Kosakata 租, 出租, 房东",
                    grammarNote = "Latihan percakapan sehari-hari untuk 租, 出租, 房东.",
                    newWords = listOf(
                        Word("w84_13", "租", "zū", "Menyewa", "Kosakata", "我租了一套房子。", "Wǒ zū le yítào fángzi.", "Saya menyewa sebuah rumah."),
                        Word("w84_14", "出租", "chūzū", "Menyewakan", "Kosakata", "他有一间房子要出租。", "Tā yǒu yìjiān fángzi yào chūzū.", "Dia punya sebuah kamar rumah yang akan disewakan."),
                        Word("w84_15", "房东", "fángdōng", "Pemilik rumah", "Kosakata", "他有一间房子要出租。", "Tā yǒu yìjiān fángzi yào chūzū.", "Dia punya sebuah kamar rumah yang akan disewakan.")
                    ),
                    exercises = bab84Stage5Part1Exercises,
                    exercisesPart1 = bab84Stage5Part1Exercises,
                    exercisesPart2 = bab84Stage5Part2Exercises
                ),
                Lesson(
                    id = "u84_l6",
                    title = "Biaya Sewa & Kemudahan",
                    subtitle = "Kosakata 房租, 便于, 随便",
                    grammarNote = "Latihan percakapan sehari-hari untuk 房租, 便于, 随便.",
                    newWords = listOf(
                        Word("w84_16", "房租", "fángzū", "Uang sewa rumah", "Kosakata", "这里的房租不贵。", "Zhèlǐ de fángzū bù guì.", "Uang sewa rumah di sini tidak mahal."),
                        Word("w84_17", "便于", "biànyú", "Memudahkan", "Kosakata", "这样写便于大家理解。", "Zhèyàng xiě biànyú dàjiā lǐjiě.", "Menulis seperti ini memudahkan semua orang memahami."),
                        Word("w84_18", "随便", "suíbiàn", "Santai / terserah", "Kosakata", "这样写便于大家理解。", "Zhèyàng xiě biànyú dàjiā lǐjiě.", "Menulis seperti ini memudahkan semua orang memahami.")
                    ),
                    exercises = bab84Stage6Part1Exercises,
                    exercisesPart1 = bab84Stage6Part1Exercises,
                    exercisesPart2 = bab84Stage6Part2Exercises
                ),
                Lesson(
                    id = "u84_l7",
                    title = "Jumlah Besar & Kelaziman",
                    subtitle = "Kosakata 大量, 普遍",
                    grammarNote = "Latihan percakapan sehari-hari untuk 大量, 普遍.",
                    newWords = listOf(
                        Word("w84_19", "大量", "dàliàng", "Jumlah besar", "Kosakata", "这种现象很普遍。", "Zhèzhǒng xiànxiàng hěn pǔbiàn.", "Fenomena seperti ini sangat umum."),
                        Word("w84_20", "普遍", "pǔbiàn", "Umum / meluas", "Kosakata", "现在用手机付款非常普遍。", "Xiànzài yòng shǒujī fùkuǎn fēicháng pǔbiàn.", "Sekarang membayar dengan ponsel sangat umum.")
                    ),
                    exercises = bab84Stage7Part1Exercises,
                    exercisesPart1 = bab84Stage7Part1Exercises,
                    exercisesPart2 = bab84Stage7Part2Exercises
                )
            )
        ),

        // BAB 85: Geografi, Wilayah & Arah Spasial (地理风貌、区域位置与空间)
        UnitCourse(
            id = "unit_85",
            unitNumber = 85,
            title = "Geografi, Wilayah & Arah Spasial",
            subtitle = "Wilayah geografis, batas negara, samudra, arah mata angin, jarak, dan posisi spasial",
            bannerTitle = "Geografi & Wilayah",
            emoji = "🗺️",
            level = "Level 85 (HSK 4)",
            story = stories.getOrElse(84) { stories.first() },
            nodes = listOf(
                PathNode("u85_n1", "Bagian Timur & Barat", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u85_l1"),
                PathNode("u85_n2", "Bagian Utara & Selatan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u85_l2"),
                PathNode("u85_n3", "Ibu Kota, Provinsi & Distrik", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u85_l3"),
                PathNode("u85_n4", "Lautan, Sungai & Hutan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u85_l4"),
                PathNode("u85_n5", "Pedesaan & Gambar Peta", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u85_l5"),
                PathNode("u85_n6", "Arah & Jarak", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u85_l6"),
                PathNode("u85_n7", "Aspek & Sumber", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u85_l7"),
                PathNode("u85_n8", "Tengah Semester & Paruh Baya", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u85_l8"),
                PathNode("u85_n9", "Kuis Cerita Bab 85", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u85_l1"),
                PathNode("u85_n10", "Review & Checkpoint Bab 85", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u85_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u85_l1",
                    title = "Bagian Timur & Barat",
                    subtitle = "Kosakata 东部, 西部",
                    grammarNote = "Latihan percakapan sehari-hari untuk 东部, 西部.",
                    newWords = listOf(
                        Word("w85_1", "东部", "dōngbù", "Bagian timur", "Kosakata", "我住在东部。", "Wǒ zhù zài dōngbù.", "Saya tinggal di bagian timur."),
                        Word("w85_2", "西部", "xībù", "Bagian barat", "Kosakata", "中国东部的城市非常热闹。", "Zhōngguó dōngbù de chéngshì fēicháng rènao.", "Kota-kota di bagian timur Tiongkok sangat ramai.")
                    ),
                    exercises = bab85Stage1Part1Exercises,
                    exercisesPart1 = bab85Stage1Part1Exercises,
                    exercisesPart2 = bab85Stage1Part2Exercises
                ),
                Lesson(
                    id = "u85_l2",
                    title = "Bagian Utara & Selatan",
                    subtitle = "Kosakata 北部, 南部",
                    grammarNote = "Latihan percakapan sehari-hari untuk 北部, 南部.",
                    newWords = listOf(
                        Word("w85_3", "北部", "běibù", "Bagian utara", "Kosakata", "北部冬天很冷。", "Běibù dōngtiān hěn lěng.", "Musim dingin di bagian utara sangat dingin."),
                        Word("w85_4", "南部", "nánbù", "Bagian selatan", "Kosakata", "我朋友家在城市的北部。", "Wǒ péngyoujiā zài chéngshì de běibù.", "Rumah teman saya ada di bagian utara kota.")
                    ),
                    exercises = bab85Stage2Part1Exercises,
                    exercisesPart1 = bab85Stage2Part1Exercises,
                    exercisesPart2 = bab85Stage2Part2Exercises
                ),
                Lesson(
                    id = "u85_l3",
                    title = "Ibu Kota, Provinsi & Distrik",
                    subtitle = "Kosakata 首都, 省, 区",
                    grammarNote = "Latihan percakapan sehari-hari untuk 首都, 省, 区.",
                    newWords = listOf(
                        Word("w85_5", "首都", "shǒudū", "Ibu kota", "Kosakata", "北京是中国的首都。", "Běijīng shì Zhōngguó de shǒudū.", "Beijing adalah ibu kota Tiongkok."),
                        Word("w85_6", "省", "shěng", "Provinsi", "Kosakata", "我住在这个城市的东区。", "Wǒ zhùzài zhège chéngshì de dōngqū.", "Saya tinggal di distrik timur kota ini."),
                        Word("w85_7", "区", "qū", "Distrik / wilayah", "Kosakata", "我住在这个城市的东区。", "Wǒ zhùzài zhège chéngshì de dōngqū.", "Saya tinggal di distrik timur kota ini.")
                    ),
                    exercises = bab85Stage3Part1Exercises,
                    exercisesPart1 = bab85Stage3Part1Exercises,
                    exercisesPart2 = bab85Stage3Part2Exercises
                ),
                Lesson(
                    id = "u85_l4",
                    title = "Lautan, Sungai & Hutan",
                    subtitle = "Kosakata 海洋, 江, 森林",
                    grammarNote = "Latihan percakapan sehari-hari untuk 海洋, 江, 森林.",
                    newWords = listOf(
                        Word("w85_8", "海洋", "hǎiyáng", "Samudra / lautan", "Kosakata", "海洋非常大。", "Hǎiyáng fēicháng dà.", "Samudra sangat luas."),
                        Word("w85_9", "江", "jiāng", "Sungai besar", "Kosakata", "这条江的水非常清澈。", "Zhètiáo jiāng de shuǐ fēicháng qīngchè.", "Air sungai besar ini sangat jernih."),
                        Word("w85_10", "森林", "sēnlín", "Hutan", "Kosakata", "这条江的水非常清澈。", "Zhètiáo jiāng de shuǐ fēicháng qīngchè.", "Air sungai besar ini sangat jernih.")
                    ),
                    exercises = bab85Stage4Part1Exercises,
                    exercisesPart1 = bab85Stage4Part1Exercises,
                    exercisesPart2 = bab85Stage4Part2Exercises
                ),
                Lesson(
                    id = "u85_l5",
                    title = "Pedesaan & Gambar Peta",
                    subtitle = "Kosakata 农村, 图",
                    grammarNote = "Latihan percakapan sehari-hari untuk 农村, 图.",
                    newWords = listOf(
                        Word("w85_11", "农村", "nóngcūn", "Pedesaan", "Kosakata", "农村非常安静。", "Nóngcūn fēicháng ānjìng.", "Pedesaan sangat tenang."),
                        Word("w85_12", "图", "tú", "Peta / gambar", "Kosakata", "爷爷奶奶一直住在农村。", "Yéye nǎinai yìzhí zhù zài nóngcūn.", "Kakek dan nenek selalu tinggal di pedesaan.")
                    ),
                    exercises = bab85Stage5Part1Exercises,
                    exercisesPart1 = bab85Stage5Part1Exercises,
                    exercisesPart2 = bab85Stage5Part2Exercises
                ),
                Lesson(
                    id = "u85_l6",
                    title = "Arah & Jarak",
                    subtitle = "Kosakata 前方, 对面, 距离",
                    grammarNote = "Latihan percakapan sehari-hari untuk 前方, 对面, 距离.",
                    newWords = listOf(
                        Word("w85_13", "前方", "qiánfāng", "Bagian depan", "Kosakata", "学校对面是公园。", "Xuéxiào duìmiàn shì gōngyuán.", "Di seberang sekolah adalah taman."),
                        Word("w85_14", "对面", "duìmiàn", "Seberang / hadapan", "Kosakata", "我家距离公司很近。", "Wǒ jiā jùlí gōngsī hěn jìn.", "Rumah saya berjarak sangat dekat dengan kantor."),
                        Word("w85_15", "距离", "jùlí", "Jarak", "Kosakata", "我家距离公司很近。", "Wǒ jiā jùlí gōngsī hěn jìn.", "Rumah saya berjarak sangat dekat dengan kantor.")
                    ),
                    exercises = bab85Stage6Part1Exercises,
                    exercisesPart1 = bab85Stage6Part1Exercises,
                    exercisesPart2 = bab85Stage6Part2Exercises
                ),
                Lesson(
                    id = "u85_l7",
                    title = "Aspek & Sumber",
                    subtitle = "Kosakata 方面, 从中, 到底",
                    grammarNote = "Latihan percakapan sehari-hari untuk 方面, 从中, 到底.",
                    newWords = listOf(
                        Word("w85_16", "方面", "fāngmiàn", "Aspek / sisi", "Kosakata", "你到底想去哪儿？", "Nǐ dàodǐ xiǎng qù nǎr?", "Kamu sebenarnya ingin pergi ke mana?"),
                        Word("w85_17", "从中", "cóngzhōng", "Dari antaranya", "Kosakata", "我从中学到了很多新东西。", "Wǒ cóngzhōng xuédàole hěnduō xīn dōngxi.", "Saya belajar banyak hal baru dari situ."),
                        Word("w85_18", "到底", "dàodǐ", "Sebenarnya / sampai akhir", "Kosakata", "我从中学到了很多新东西。", "Wǒ cóngzhōng xuédàole hěnduō xīn dōngxi.", "Saya belajar banyak hal baru dari situ.")
                    ),
                    exercises = bab85Stage7Part1Exercises,
                    exercisesPart1 = bab85Stage7Part1Exercises,
                    exercisesPart2 = bab85Stage7Part2Exercises
                ),
                Lesson(
                    id = "u85_l8",
                    title = "Tengah Semester & Paruh Baya",
                    subtitle = "Kosakata 期中, 中年",
                    grammarNote = "Latihan percakapan sehari-hari untuk 期中, 中年.",
                    newWords = listOf(
                        Word("w85_19", "期中", "qīzhōng", "Tengah semester", "Kosakata", "下周有期中考试。", "Xiàzhōu yǒu qīzhōng kǎoshì.", "Minggu depan ada ujian tengah semester."),
                        Word("w85_20", "中年", "zhōngnián", "Usia paruh baya", "Kosakata", "我正在认真准备期中考试。", "Wǒ zhèngzài rènzhēn zhǔnbèi qīzhōng kǎoshì.", "Saya sedang bersungguh-sungguh menyiapkan ujian tengah semester.")
                    ),
                    exercises = bab85Stage8Part1Exercises,
                    exercisesPart1 = bab85Stage8Part1Exercises,
                    exercisesPart2 = bab85Stage8Part2Exercises
                )
            )
        ),

        // BAB 86: Kesehatan Fisik, Gejala & Medis (身体健康、病症诊疗与医疗)
        UnitCourse(
            id = "unit_86",
            unitNumber = 86,
            title = "Kesehatan Fisik, Gejala & Medis",
            subtitle = "Pemeriksaan medis, gejala penyakit, pengobatan, pencegahan, nutrisi tubuh, dan pemulihan kesehatan",
            bannerTitle = "Kesehatan & Medis",
            emoji = "🩺",
            level = "Level 86 (HSK 4)",
            story = stories.getOrElse(85) { stories.first() },
            nodes = listOf(
                PathNode("u86_n1", "Bagian Tubuh & Keluhan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u86_l1"),
                PathNode("u86_n2", "Kulit, Tubuh & Seluruh Badan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u86_l2"),
                PathNode("u86_n3", "Batuk & Pernapasan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u86_l3"),
                PathNode("u86_n4", "Luka, Darah & Rasa Sakit", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u86_l4"),
                PathNode("u86_n5", "Jantung, Batin & Perasaan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u86_l5"),
                PathNode("u86_n6", "Pemeriksaan Medis, Suhu & Berat Badan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u86_l6"),
                PathNode("u86_n7", "Perawat & Suntikan", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u86_l7"),
                PathNode("u86_n8", "Kuis Cerita Bab 86", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u86_l1"),
                PathNode("u86_n9", "Review & Checkpoint Bab 86", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u86_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u86_l1",
                    title = "Bagian Tubuh & Keluhan",
                    subtitle = "Kosakata 鼻子, 肚子, 胳膊",
                    grammarNote = "Latihan percakapan sehari-hari untuk 鼻子, 肚子, 胳膊.",
                    newWords = listOf(
                        Word("w86_1", "鼻子", "bízi", "Hidung", "Kosakata", "我的肚子很饿。", "Wǒ de dùzi hěn è.", "Perut saya sangat lapar."),
                        Word("w86_2", "肚子", "dùzi", "Perut", "Kosakata", "我昨天运动，胳膊很酸。", "Wǒ zuótiān yùndòng, gēbo hěn suān.", "Saya berolahraga kemarin, lengan saya sangat pegal."),
                        Word("w86_3", "胳膊", "gēbo", "Lengan", "Kosakata", "我昨天运动，胳膊很酸。", "Wǒ zuótiān yùndòng, gēbo hěn suān.", "Saya berolahraga kemarin, lengan saya sangat pegal.")
                    ),
                    exercises = bab86Stage1Part1Exercises,
                    exercisesPart1 = bab86Stage1Part1Exercises,
                    exercisesPart2 = bab86Stage1Part2Exercises
                ),
                Lesson(
                    id = "u86_l2",
                    title = "Kulit, Tubuh & Seluruh Badan",
                    subtitle = "Kosakata 皮肤, 身, 全身",
                    grammarNote = "Latihan percakapan sehari-hari untuk 皮肤, 身, 全身.",
                    newWords = listOf(
                        Word("w86_4", "皮肤", "pífū", "Kulit", "Kosakata", "她的皮肤很好。", "Tā de pífū hěn hǎo.", "Kulitnya sangat bagus."),
                        Word("w86_5", "身", "shēn", "Tubuh / setelan", "Kosakata", "他穿了一身新衣服。", "Tā chuān le yìshēn xīn yīfu.", "Dia memakai satu setelan baju baru."),
                        Word("w86_6", "全身", "quánshēn", "Seluruh tubuh", "Kosakata", "他穿了一身新衣服。", "Tā chuān le yìshēn xīn yīfu.", "Dia memakai satu setelan baju baru.")
                    ),
                    exercises = bab86Stage2Part1Exercises,
                    exercisesPart1 = bab86Stage2Part1Exercises,
                    exercisesPart2 = bab86Stage2Part2Exercises
                ),
                Lesson(
                    id = "u86_l3",
                    title = "Batuk & Pernapasan",
                    subtitle = "Kosakata 咳, 咳嗽, 吸",
                    grammarNote = "Latihan percakapan sehari-hari untuk 咳, 咳嗽, 吸.",
                    newWords = listOf(
                        Word("w86_7", "咳", "ké", "Batuk", "Kosakata", "他一直在咳嗽。", "Tā yìzhí zài késou.", "Dia terus-menerus batuk."),
                        Word("w86_8", "咳嗽", "késou", "Batuk-batuk", "Kosakata", "哥哥感冒，咳得很厉害。", "Gēge gǎnmào, ké de hěn lìhai.", "Kakak masuk angin, batuknya sangat parah."),
                        Word("w86_9", "吸", "xī", "Menghirup", "Kosakata", "哥哥感冒，咳得很厉害。", "Gēge gǎnmào, ké de hěn lìhai.", "Kakak masuk angin, batuknya sangat parah.")
                    ),
                    exercises = bab86Stage3Part1Exercises,
                    exercisesPart1 = bab86Stage3Part1Exercises,
                    exercisesPart2 = bab86Stage3Part2Exercises
                ),
                Lesson(
                    id = "u86_l4",
                    title = "Luka, Darah & Rasa Sakit",
                    subtitle = "Kosakata 受伤, 血, 痛",
                    grammarNote = "Latihan percakapan sehari-hari untuk 受伤, 血, 痛.",
                    newWords = listOf(
                        Word("w86_10", "受伤", "shòushāng", "Terluka / cedera", "Kosakata", "他的脚受伤了。", "Tā de jiǎo shòushāng le.", "Kakinya terluka."),
                        Word("w86_11", "血", "xiě", "Darah", "Kosakata", "你的手流血了！", "Nǐ de shǒu liú xiě le!", "Tanganmu berdarah!"),
                        Word("w86_12", "痛", "tòng", "Sakit / perih", "Kosakata", "你的手流血了！", "Nǐ de shǒu liú xiě le!", "Tanganmu berdarah!")
                    ),
                    exercises = bab86Stage4Part1Exercises,
                    exercisesPart1 = bab86Stage4Part1Exercises,
                    exercisesPart2 = bab86Stage4Part2Exercises
                ),
                Lesson(
                    id = "u86_l5",
                    title = "Jantung, Batin & Perasaan",
                    subtitle = "Kosakata 心, 内心, 感",
                    grammarNote = "Latihan percakapan sehari-hari untuk 心, 内心, 感.",
                    newWords = listOf(
                        Word("w86_13", "心", "xīn", "Jantung / hati", "Kosakata", "她的心很善良。", "Tā de xīn hěn shànliáng.", "Hatinya sangat baik."),
                        Word("w86_14", "内心", "nèixīn", "Hati / batin", "Kosakata", "这个地方给我安全感。", "Zhège dìfang gěi wǒ ānquán gǎn.", "Tempat ini memberi saya rasa aman."),
                        Word("w86_15", "感", "gǎn", "Rasa / perasaan", "Kosakata", "这个地方给我安全感。", "Zhège dìfang gěi wǒ ānquán gǎn.", "Tempat ini memberi saya rasa aman.")
                    ),
                    exercises = bab86Stage5Part1Exercises,
                    exercisesPart1 = bab86Stage5Part1Exercises,
                    exercisesPart2 = bab86Stage5Part2Exercises
                ),
                Lesson(
                    id = "u86_l6",
                    title = "Pemeriksaan Medis, Suhu & Berat Badan",
                    subtitle = "Kosakata 体检, 体温, 体重",
                    grammarNote = "Latihan percakapan sehari-hari untuk 体检, 体温, 体重.",
                    newWords = listOf(
                        Word("w86_16", "体检", "tǐjiǎn", "Pemeriksaan medis", "Kosakata", "我明天去体检。", "Wǒ míngtiān qù tǐjiǎn.", "Besok saya pergi pemeriksaan medis."),
                        Word("w86_17", "体温", "tǐwēn", "Suhu tubuh", "Kosakata", "我最近体重轻了一点。", "Wǒ zuìjìn tǐzhòng qīng le yìdiǎn.", "Berat badan saya belakangan ini turun sedikit."),
                        Word("w86_18", "体重", "tǐzhòng", "Berat badan", "Kosakata", "我最近体重轻了一点。", "Wǒ zuìjìn tǐzhòng qīng le yìdiǎn.", "Berat badan saya belakangan ini turun sedikit.")
                    ),
                    exercises = bab86Stage6Part1Exercises,
                    exercisesPart1 = bab86Stage6Part1Exercises,
                    exercisesPart2 = bab86Stage6Part2Exercises
                ),
                Lesson(
                    id = "u86_l7",
                    title = "Perawat & Suntikan",
                    subtitle = "Kosakata 护士, 打针",
                    grammarNote = "Latihan percakapan sehari-hari untuk 护士, 打针.",
                    newWords = listOf(
                        Word("w86_19", "护士", "hùshi", "Perawat", "Kosakata", "那位护士很温柔。", "Nà wèi hùshi hěn wēnróu.", "Perawat itu sangat lembut."),
                        Word("w86_20", "打针", "dǎzhēn", "Disuntik / vaksin", "Kosakata", "医生说我今天要打针。", "Yīshēng shuō wǒ jīntiān yào dǎzhēn.", "Dokter bilang saya hari ini harus disuntik.")
                    ),
                    exercises = bab86Stage7Part1Exercises,
                    exercisesPart1 = bab86Stage7Part1Exercises,
                    exercisesPart2 = bab86Stage7Part2Exercises
                )
            )
        ),

        // BAB 87: Olahraga, Kebugaran & Semangat Kompetisi (体育健身、竞技赛事与活力)
        UnitCourse(
            id = "unit_87",
            unitNumber = 87,
            title = "Olahraga, Kebugaran & Semangat Kompetisi",
            subtitle = "Cabang olahraga, latihan kebugaran, pertandingan, skor, kemenangan, kekalahan, dan sportivitas",
            bannerTitle = "Olahraga & Kompetisi",
            emoji = "🏆",
            level = "Level 87 (HSK 4)",
            story = stories.getOrElse(86) { stories.first() },
            nodes = listOf(
                PathNode("u87_n1", "Kebugaran & Pusat Olahraga", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u87_l1"),
                PathNode("u87_n2", "Aktivitas, Hidup & Bola Voli", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u87_l2"),
                PathNode("u87_n3", "Tim, Anggota & Tim Bola", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u87_l3"),
                PathNode("u87_n4", "Penggemar Bola & Kejuaraan Besar", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u87_l4"),
                PathNode("u87_n5", "Menang, Meraih & Mengalahkan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u87_l5"),
                PathNode("u87_n6", "Kalah, Kecewa & Kekuatan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u87_l6"),
                PathNode("u87_n7", "Memecahkan Rekor & Tambahan", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u87_l7"),
                PathNode("u87_n8", "Kuis Cerita Bab 87", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u87_l1"),
                PathNode("u87_n9", "Review & Checkpoint Bab 87", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u87_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u87_l1",
                    title = "Kebugaran & Pusat Olahraga",
                    subtitle = "Kosakata 健身, 健身房, 汗",
                    grammarNote = "Latihan percakapan sehari-hari untuk 健身, 健身房, 汗.",
                    newWords = listOf(
                        Word("w87_1", "健身", "jiànshēn", "Olahraga kebugaran", "Kosakata", "哥哥每天都健身。", "Gēge měitiān dōu jiànshēn.", "Kakak setiap hari berolahraga kebugaran."),
                        Word("w87_2", "健身房", "jiànshēnfáng", "Pusat kebugaran / gym", "Kosakata", "我们家附近有个健身房。", "Wǒmen jiā fùjìn yǒu ge jiànshēnfáng.", "Di dekat rumah kami ada sebuah gym."),
                        Word("w87_3", "汗", "hàn", "Keringat", "Kosakata", "我们家附近有个健身房。", "Wǒmen jiā fùjìn yǒu ge jiànshēnfáng.", "Di dekat rumah kami ada sebuah gym.")
                    ),
                    exercises = bab87Stage1Part1Exercises,
                    exercisesPart1 = bab87Stage1Part1Exercises,
                    exercisesPart2 = bab87Stage1Part2Exercises
                ),
                Lesson(
                    id = "u87_l2",
                    title = "Aktivitas, Hidup & Bola Voli",
                    subtitle = "Kosakata 活动, 活, 排球",
                    grammarNote = "Latihan percakapan sehari-hari untuk 活动, 活, 排球.",
                    newWords = listOf(
                        Word("w87_4", "活动", "huódòng", "Aktivitas / bergerak", "Kosakata", "姐姐喜欢打排球。", "Jiějie xǐhuan dǎ páiqiú.", "Kakak perempuan suka bermain bola voli."),
                        Word("w87_5", "活", "huó", "Hidup / lincah", "Kosakata", "坐久了要起来活动。", "Zuò jiǔ le yào qǐlái huódòng.", "Sudah duduk lama harus bangun bergerak."),
                        Word("w87_6", "排球", "páiqiú", "Bola voli", "Kosakata", "坐久了要起来活动。", "Zuò jiǔ le yào qǐlái huódòng.", "Sudah duduk lama harus bangun bergerak.")
                    ),
                    exercises = bab87Stage2Part1Exercises,
                    exercisesPart1 = bab87Stage2Part1Exercises,
                    exercisesPart2 = bab87Stage2Part2Exercises
                ),
                Lesson(
                    id = "u87_l3",
                    title = "Tim, Anggota & Tim Bola",
                    subtitle = "Kosakata 队, 队员, 球队",
                    grammarNote = "Latihan percakapan sehari-hari untuk 队, 队员, 球队.",
                    newWords = listOf(
                        Word("w87_7", "队", "duì", "Tim / regu", "Kosakata", "我们队很团结。", "Wǒmen duì hěn tuánjié.", "Tim kami sangat kompak."),
                        Word("w87_8", "队员", "duìyuán", "Anggota tim", "Kosakata", "这支球队非常有名。", "Zhè zhī qiúduì fēicháng yǒumíng.", "Tim bola ini sangat terkenal."),
                        Word("w87_9", "球队", "qiúduì", "Tim bola", "Kosakata", "这支球队非常有名。", "Zhè zhī qiúduì fēicháng yǒumíng.", "Tim bola ini sangat terkenal.")
                    ),
                    exercises = bab87Stage3Part1Exercises,
                    exercisesPart1 = bab87Stage3Part1Exercises,
                    exercisesPart2 = bab87Stage3Part2Exercises
                ),
                Lesson(
                    id = "u87_l4",
                    title = "Penggemar Bola & Kejuaraan Besar",
                    subtitle = "Kosakata 球迷, 大赛, 参赛",
                    grammarNote = "Latihan percakapan sehari-hari untuk 球迷, 大赛, 参赛.",
                    newWords = listOf(
                        Word("w87_10", "球迷", "qiúmí", "Penggemar bola", "Kosakata", "爸爸是个球迷。", "Bàba shì ge qiúmí.", "Ayah adalah seorang penggemar bola."),
                        Word("w87_11", "大赛", "dàsài", "Kejuaraan besar", "Kosakata", "今年的国际大赛很精彩。", "Jīnnián de guójì dàsài hěn jīngcǎi.", "Kejuaraan besar internasional tahun ini sangat seru."),
                        Word("w87_12", "参赛", "cānsài", "Ikut bertanding", "Kosakata", "今年的国际大赛很精彩。", "Jīnnián de guójì dàsài hěn jīngcǎi.", "Kejuaraan besar internasional tahun ini sangat seru.")
                    ),
                    exercises = bab87Stage4Part1Exercises,
                    exercisesPart1 = bab87Stage4Part1Exercises,
                    exercisesPart2 = bab87Stage4Part2Exercises
                ),
                Lesson(
                    id = "u87_l5",
                    title = "Menang, Meraih & Mengalahkan",
                    subtitle = "Kosakata 赢, 赢得, 打败",
                    grammarNote = "Latihan percakapan sehari-hari untuk 赢, 赢得, 打败.",
                    newWords = listOf(
                        Word("w87_13", "赢", "yíng", "Menang", "Kosakata", "我们队赢了！", "Wǒmen duì yíng le!", "Tim kami menang!"),
                        Word("w87_14", "赢得", "yíngdé", "Memenangkan / meraih", "Kosakata", "她赢得了这次比赛。", "Tā yíngdé le zhè cì bǐsài.", "Dia memenangkan pertandingan kali ini."),
                        Word("w87_15", "打败", "dǎbài", "Mengalahkan", "Kosakata", "她赢得了这次比赛。", "Tā yíngdé le zhè cì bǐsài.", "Dia memenangkan pertandingan kali ini.")
                    ),
                    exercises = bab87Stage5Part1Exercises,
                    exercisesPart1 = bab87Stage5Part1Exercises,
                    exercisesPart2 = bab87Stage5Part2Exercises
                ),
                Lesson(
                    id = "u87_l6",
                    title = "Kalah, Kecewa & Kekuatan",
                    subtitle = "Kosakata 输, 失望, 强",
                    grammarNote = "Latihan percakapan sehari-hari untuk 输, 失望, 强.",
                    newWords = listOf(
                        Word("w87_16", "输", "shū", "Kalah", "Kosakata", "别失望，下次再来。", "Bié shīwàng, xiàcì zài lái.", "Jangan kecewa, lain kali coba lagi."),
                        Word("w87_17", "失望", "shīwàng", "Kecewa", "Kosakata", "虽然输了，我们很开心。", "Suīrán shū le, wǒmen hěn kāixīn.", "Meskipun kalah, kami tetap senang."),
                        Word("w87_18", "强", "qiáng", "Kuat / tangguh", "Kosakata", "虽然输了，我们很开心。", "Suīrán shū le, wǒmen hěn kāixīn.", "Meskipun kalah, kami tetap senang.")
                    ),
                    exercises = bab87Stage6Part1Exercises,
                    exercisesPart1 = bab87Stage6Part1Exercises,
                    exercisesPart2 = bab87Stage6Part2Exercises
                ),
                Lesson(
                    id = "u87_l7",
                    title = "Memecahkan Rekor & Tambahan",
                    subtitle = "Kosakata 破, 加上",
                    grammarNote = "Latihan percakapan sehari-hari untuk 破, 加上.",
                    newWords = listOf(
                        Word("w87_19", "破", "pò", "Memecahkan / rusak", "Kosakata", "我的球鞋破了。", "Wǒ de qiúxié pò le.", "Sepatu olahraga saya rusak."),
                        Word("w87_20", "加上", "jiāshàng", "Ditambah lagi", "Kosakata", "他今天破了世界纪录！", "Tā jīntiān pò le shìjiè jìlù!", "Dia hari ini memecahkan rekor dunia!")
                    ),
                    exercises = bab87Stage7Part1Exercises,
                    exercisesPart1 = bab87Stage7Part1Exercises,
                    exercisesPart2 = bab87Stage7Part2Exercises
                )
            )
        ),

        // BAB 88: Kuliner, Cita Rasa & Pola Makan (饮食烹饪、风味口感与营养)
        UnitCourse(
            id = "unit_88",
            unitNumber = 88,
            title = "Kuliner, Cita Rasa & Pola Makan",
            subtitle = "Bahan makanan, teknik memasak, cita rasa, gizi, restoran, dan etika bersantap",
            bannerTitle = "Kuliner & Cita Rasa",
            emoji = "🍜",
            level = "Level 88 (HSK 4)",
            story = stories.getOrElse(87) { stories.first() },
            nodes = listOf(
                PathNode("u88_n1", "Kuliner, Masakan Tionghoa & Jajanan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u88_l1"),
                PathNode("u88_n2", "Camilan, Sup & Tomat", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u88_l2"),
                PathNode("u88_n3", "Memanggang, Bahan Mentah & Anggur", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u88_l3"),
                PathNode("u88_n4", "Cita Rasa, Aroma & Harum", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u88_l4"),
                PathNode("u88_n5", "Pedas, Asam & Pahit", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u88_l5"),
                PathNode("u88_n6", "Asin, Segar & Garam", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u88_l6"),
                PathNode("u88_n7", "Minyak & Penuh", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u88_l7"),
                PathNode("u88_n8", "Kuis Cerita Bab 88", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u88_l1"),
                PathNode("u88_n9", "Review & Checkpoint Bab 88", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u88_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u88_l1",
                    title = "Kuliner, Masakan Tionghoa & Jajanan",
                    subtitle = "Kosakata 美食, 中餐, 小吃",
                    grammarNote = "Latihan percakapan sehari-hari untuk 美食, 中餐, 小吃.",
                    newWords = listOf(
                        Word("w88_1", "美食", "měishí", "Kuliner lezat", "Kosakata", "我很喜欢吃中餐。", "Wǒ hěn xǐhuan chī zhōngcān.", "Saya sangat suka makan masakan Tionghoa."),
                        Word("w88_2", "中餐", "zhōngcān", "Masakan Tionghoa", "Kosakata", "这座城市有很多美食。", "Zhè zuò chéngshì yǒu hěnduō měishí.", "Kota ini memiliki banyak kuliner lezat."),
                        Word("w88_3", "小吃", "xiǎochī", "Jajanan / camilan", "Kosakata", "这座城市有很多美食。", "Zhè zuò chéngshì yǒu hěnduō měishí.", "Kota ini memiliki banyak kuliner lezat.")
                    ),
                    exercises = bab88Stage1Part1Exercises,
                    exercisesPart1 = bab88Stage1Part1Exercises,
                    exercisesPart2 = bab88Stage1Part2Exercises
                ),
                Lesson(
                    id = "u88_l2",
                    title = "Camilan, Sup & Tomat",
                    subtitle = "Kosakata 零食, 汤, 西红柿",
                    grammarNote = "Latihan percakapan sehari-hari untuk 零食, 汤, 西红柿.",
                    newWords = listOf(
                        Word("w88_4", "零食", "língshí", "Camilan / snack", "Kosakata", "少吃一点零食。", "Shǎo chī yìdiǎn língshí.", "Kurangi makan camilan sedikit."),
                        Word("w88_5", "汤", "tāng", "Sup / kuah", "Kosakata", "妈妈做了西红柿鸡蛋汤。", "Māma zuò le xīhóngshì jīdàn tāng.", "Ibu membuat sup tomat dan telur."),
                        Word("w88_6", "西红柿", "xīhóngshì", "Tomat", "Kosakata", "妈妈做了西红柿鸡蛋汤。", "Māma zuò le xīhóngshì jīdàn tāng.", "Ibu membuat sup tomat dan telur.")
                    ),
                    exercises = bab88Stage2Part1Exercises,
                    exercisesPart1 = bab88Stage2Part1Exercises,
                    exercisesPart2 = bab88Stage2Part2Exercises
                ),
                Lesson(
                    id = "u88_l3",
                    title = "Memanggang, Bahan Mentah & Anggur",
                    subtitle = "Kosakata 烤, 生, 葡萄酒",
                    grammarNote = "Latihan percakapan sehari-hari untuk 烤, 生, 葡萄酒.",
                    newWords = listOf(
                        Word("w88_7", "烤", "kǎo", "Memanggang", "Kosakata", "我们一起吃烤肉。", "Wǒmen yìqǐ chī kǎo ròu.", "Kami makan daging panggang bersama."),
                        Word("w88_8", "生", "shēng", "Mentah / segar", "Kosakata", "爸爸喜欢喝红葡萄酒。", "Bàba xǐhuan hē hóng pútaojiǔ.", "Ayah suka minum anggur merah."),
                        Word("w88_9", "葡萄酒", "pútaojiǔ", "Minuman anggur", "Kosakata", "爸爸喜欢喝红葡萄酒。", "Bàba xǐhuan hē hóng pútaojiǔ.", "Ayah suka minum anggur merah.")
                    ),
                    exercises = bab88Stage3Part1Exercises,
                    exercisesPart1 = bab88Stage3Part1Exercises,
                    exercisesPart2 = bab88Stage3Part2Exercises
                ),
                Lesson(
                    id = "u88_l4",
                    title = "Cita Rasa, Aroma & Harum",
                    subtitle = "Kosakata 味, 味道, 香",
                    grammarNote = "Latihan percakapan sehari-hari untuk 味, 味道, 香.",
                    newWords = listOf(
                        Word("w88_10", "味", "wèi", "Cita rasa", "Kosakata", "这道菜味道很好。", "Zhèdào cài wèidào hěn hǎo.", "Masakan ini rasanya sangat enak."),
                        Word("w88_11", "味道", "wèidào", "Rasa / aroma", "Kosakata", "我最喜欢草莓味蛋糕。", "Wǒ zuì xǐhuan cǎoméi wèi dàngāo.", "Saya paling suka kue rasa stroberi."),
                        Word("w88_12", "香", "xiāng", "Harum / wangi", "Kosakata", "我最喜欢草莓味蛋糕。", "Wǒ zuì xǐhuan cǎoméi wèi dàngāo.", "Saya paling suka kue rasa stroberi.")
                    ),
                    exercises = bab88Stage4Part1Exercises,
                    exercisesPart1 = bab88Stage4Part1Exercises,
                    exercisesPart2 = bab88Stage4Part2Exercises
                ),
                Lesson(
                    id = "u88_l5",
                    title = "Pedas, Asam & Pahit",
                    subtitle = "Kosakata 辣, 酸, 苦",
                    grammarNote = "Latihan percakapan sehari-hari untuk 辣, 酸, 苦.",
                    newWords = listOf(
                        Word("w88_13", "辣", "là", "Pedas", "Kosakata", "这个菜太辣了。", "Zhège cài tài là le.", "Masakan ini terlalu pedas."),
                        Word("w88_14", "酸", "suān", "Asam", "Kosakata", "这个橘子又酸又甜。", "Zhège júzi yòu suān yòu tián.", "Jeruk ini asam sekaligus manis."),
                        Word("w88_15", "苦", "kǔ", "Pahit", "Kosakata", "这个橘子又酸又甜。", "Zhège júzi yòu suān yòu tián.", "Jeruk ini asam sekaligus manis.")
                    ),
                    exercises = bab88Stage5Part1Exercises,
                    exercisesPart1 = bab88Stage5Part1Exercises,
                    exercisesPart2 = bab88Stage5Part2Exercises
                ),
                Lesson(
                    id = "u88_l6",
                    title = "Asin, Segar & Garam",
                    subtitle = "Kosakata 咸, 鲜, 盐",
                    grammarNote = "Latihan percakapan sehari-hari untuk 咸, 鲜, 盐.",
                    newWords = listOf(
                        Word("w88_16", "咸", "xián", "Asin", "Kosakata", "这碗汤太咸了。", "Zhèwǎn tāng tài xián le.", "Sup ini terlalu asin."),
                        Word("w88_17", "鲜", "xiān", "Segar / gurih", "Kosakata", "请帮我拿一点盐。", "Qǐng bāng wǒ ná yìdiǎn yán.", "Tolong bantu saya ambil sedikit garam."),
                        Word("w88_18", "盐", "yán", "Garam", "Kosakata", "请帮我拿一点盐。", "Qǐng bāng wǒ ná yìdiǎn yán.", "Tolong bantu saya ambil sedikit garam.")
                    ),
                    exercises = bab88Stage6Part1Exercises,
                    exercisesPart1 = bab88Stage6Part1Exercises,
                    exercisesPart2 = bab88Stage6Part2Exercises
                ),
                Lesson(
                    id = "u88_l7",
                    title = "Minyak & Penuh",
                    subtitle = "Kosakata 油, 满",
                    grammarNote = "Latihan percakapan sehari-hari untuk 油, 满.",
                    newWords = listOf(
                        Word("w88_19", "油", "yóu", "Minyak", "Kosakata", "杯子里水满了。", "Bēizi lǐ shuǐ mǎn le.", "Air di dalam gelas sudah penuh."),
                        Word("w88_20", "满", "mǎn", "Penuh / terisi", "Kosakata", "今天餐厅坐满了人。", "Jīntiān cāntīng zuò mǎn le rén.", "Hari ini restoran penuh dengan orang.")
                    ),
                    exercises = bab88Stage7Part1Exercises,
                    exercisesPart1 = bab88Stage7Part1Exercises,
                    exercisesPart2 = bab88Stage7Part2Exercises
                )
            )
        ),

        // BAB 89: Rumah Tangga, Perabot & Kebersihan (居家生活、日用器具与整理)
        UnitCourse(
            id = "unit_89",
            unitNumber = 89,
            title = "Rumah Tangga, Perabot & Kebersihan",
            subtitle = "Perlengkapan rumah tangga, perabotan, pekerjaan rumah, kerapian, dan kenyamanan domestik",
            bannerTitle = "Rumah Tangga & Kebersihan",
            emoji = "🛋️",
            level = "Level 89 (HSK 4)",
            story = stories.getOrElse(88) { stories.first() },
            nodes = listOf(
                PathNode("u89_n1", "Keluarga, Kampung Halaman & Perabot", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u89_l1"),
                PathNode("u89_n2", "Cermin, Handuk & Pasta Gigi", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u89_l2"),
                PathNode("u89_n3", "Kotak, Kantong & Kunci", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u89_l3"),
                PathNode("u89_n4", "Berantakan, Merapikan & Menata", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u89_l4"),
                PathNode("u89_n5", "Mengelap, Sampah & Ember", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u89_l5"),
                PathNode("u89_n6", "Menyelenggarakan, Pingpong & Meneruskan Pesan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u89_l6"),
                PathNode("u89_n7", "Sedikit & Kunci Utama", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u89_l7"),
                PathNode("u89_n8", "Kuis Cerita Bab 89", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u89_l1"),
                PathNode("u89_n9", "Review & Checkpoint Bab 89", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u89_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u89_l1",
                    title = "Keluarga, Kampung Halaman & Perabot",
                    subtitle = "Kosakata 家庭, 老家, 家具",
                    grammarNote = "Latihan percakapan sehari-hari untuk 家庭, 老家, 家具.",
                    newWords = listOf(
                        Word("w89_1", "家庭", "jiātíng", "Keluarga", "Kosakata", "我的家庭很幸福。", "Wǒ de jiātíng hěn xìngfú.", "Keluarga saya sangat bahagia."),
                        Word("w89_2", "老家", "lǎojiā", "Kampung halaman", "Kosakata", "我们昨天买了新家具。", "Wǒmen zuótiān mǎi le xīn jiājù.", "Kami kemarin membeli perabot baru."),
                        Word("w89_3", "家具", "jiājù", "Perabot / mebel", "Kosakata", "我们昨天买了新家具。", "Wǒmen zuótiān mǎi le xīn jiājù.", "Kami kemarin membeli perabot baru.")
                    ),
                    exercises = bab89Stage1Part1Exercises,
                    exercisesPart1 = bab89Stage1Part1Exercises,
                    exercisesPart2 = bab89Stage1Part2Exercises
                ),
                Lesson(
                    id = "u89_l2",
                    title = "Cermin, Handuk & Pasta Gigi",
                    subtitle = "Kosakata 镜子, 毛巾, 牙膏",
                    grammarNote = "Latihan percakapan sehari-hari untuk 镜子, 毛巾, 牙膏.",
                    newWords = listOf(
                        Word("w89_4", "镜子", "jìngzi", "Cermin", "Kosakata", "墙上有一面镜子。", "Qiángshàng yǒu yí miàn jìngzi.", "Di dinding ada sebuah cermin."),
                        Word("w89_5", "毛巾", "máojīn", "Handuk", "Kosakata", "家里牙膏快用完了。", "Jiālǐ yágāo kuài yòng wán le.", "Pasta gigi di rumah hampir habis."),
                        Word("w89_6", "牙膏", "yágāo", "Pasta gigi", "Kosakata", "家里牙膏快用完了。", "Jiālǐ yágāo kuài yòng wán le.", "Pasta gigi di rumah hampir habis.")
                    ),
                    exercises = bab89Stage2Part1Exercises,
                    exercisesPart1 = bab89Stage2Part1Exercises,
                    exercisesPart2 = bab89Stage2Part2Exercises
                ),
                Lesson(
                    id = "u89_l3",
                    title = "Kotak, Kantong & Kunci",
                    subtitle = "Kosakata 盒子, 袋子, 钥匙",
                    grammarNote = "Latihan percakapan sehari-hari untuk 盒子, 袋子, 钥匙.",
                    newWords = listOf(
                        Word("w89_7", "盒子", "hézi", "Kotak", "Kosakata", "我忘带钥匙了！", "Wǒ wàng dài yàoshi le!", "Saya lupa membawa kunci!"),
                        Word("w89_8", "袋子", "dàizi", "Tas / kantong", "Kosakata", "请给我一个袋子。", "Qǐng gěi wǒ yí ge dàizi.", "Tolong beri saya sebuah kantong."),
                        Word("w89_9", "钥匙", "yàoshi", "Kunci", "Kosakata", "请给我一个袋子。", "Qǐng gěi wǒ yí ge dàizi.", "Tolong beri saya sebuah kantong.")
                    ),
                    exercises = bab89Stage3Part1Exercises,
                    exercisesPart1 = bab89Stage3Part1Exercises,
                    exercisesPart2 = bab89Stage3Part2Exercises
                ),
                Lesson(
                    id = "u89_l4",
                    title = "Berantakan, Merapikan & Menata",
                    subtitle = "Kosakata 乱, 收拾, 整理",
                    grammarNote = "Latihan percakapan sehari-hari untuk 乱, 收拾, 整理.",
                    newWords = listOf(
                        Word("w89_10", "乱", "luàn", "Berantakan", "Kosakata", "你房间太乱了。", "Nǐ fángjiān tài luàn le.", "Kamarmu terlalu berantakan."),
                        Word("w89_11", "收拾", "shōushi", "Merapikan / mengemas", "Kosakata", "请帮我整理这些书。", "Qǐng bāng wǒ zhěnglǐ zhèxiē shū.", "Tolong bantu saya menata buku-buku ini."),
                        Word("w89_12", "整理", "zhěnglǐ", "Menata / merapikan", "Kosakata", "请帮我整理这些书。", "Qǐng bāng wǒ zhěnglǐ zhèxiē shū.", "Tolong bantu saya menata buku-buku ini.")
                    ),
                    exercises = bab89Stage4Part1Exercises,
                    exercisesPart1 = bab89Stage4Part1Exercises,
                    exercisesPart2 = bab89Stage4Part2Exercises
                ),
                Lesson(
                    id = "u89_l5",
                    title = "Mengelap, Sampah & Ember",
                    subtitle = "Kosakata 擦, 垃圾, 桶",
                    grammarNote = "Latihan percakapan sehari-hari untuk 擦, 垃圾, 桶.",
                    newWords = listOf(
                        Word("w89_13", "擦", "cā", "Mengelap / menyeka", "Kosakata", "请把桌子擦干净。", "Qǐng bǎ zhuōzi cā gānjìng.", "Tolong lap mejanya sampai bersih."),
                        Word("w89_14", "垃圾", "lājī", "Sampah", "Kosakata", "请把垃圾放进桶里。", "Qǐng bǎ lājī fàng jìn tǒnglǐ.", "Tolong masukkan sampah ke dalam tong."),
                        Word("w89_15", "桶", "tǒng", "Ember / tong", "Kosakata", "请把垃圾放进桶里。", "Qǐng bǎ lājī fàng jìn tǒnglǐ.", "Tolong masukkan sampah ke dalam tong.")
                    ),
                    exercises = bab89Stage5Part1Exercises,
                    exercisesPart1 = bab89Stage5Part1Exercises,
                    exercisesPart2 = bab89Stage5Part2Exercises
                ),
                Lesson(
                    id = "u89_l6",
                    title = "Menyelenggarakan, Pingpong & Meneruskan Pesan",
                    subtitle = "Kosakata 举办, 乒乓球, 转发",
                    grammarNote = "Latihan percakapan sehari-hari untuk 举办, 乒乓球, 转发.",
                    newWords = listOf(
                        Word("w89_16", "举办", "jǔbàn", "Menyelenggarakan", "Kosakata", "哥哥很会打乒乓球。", "Gēge hěn huì dǎ pīngpāngqiú.", "Kakak sangat pandai bermain pingpong."),
                        Word("w89_17", "乒乓球", "pīngpāngqiú", "Tenis meja / pingpong", "Kosakata", "学校下周举办乒乓球比赛。", "Xuéxiào xiàzhōu jǔbàn pīngpāngqiú bǐsài.", "Sekolah minggu depan menyelenggarakan lomba pingpong."),
                        Word("w89_18", "转发", "zhuǎnfā", "Meneruskan pesan", "Kosakata", "学校下周举办乒乓球比赛。", "Xuéxiào xiàzhōu jǔbàn pīngpāngqiú bǐsài.", "Sekolah minggu depan menyelenggarakan lomba pingpong.")
                    ),
                    exercises = bab89Stage6Part1Exercises,
                    exercisesPart1 = bab89Stage6Part1Exercises,
                    exercisesPart2 = bab89Stage6Part2Exercises
                ),
                Lesson(
                    id = "u89_l7",
                    title = "Sedikit & Kunci Utama",
                    subtitle = "Kosakata 稍微, 关键",
                    grammarNote = "Latihan percakapan sehari-hari untuk 稍微, 关键.",
                    newWords = listOf(
                        Word("w89_19", "稍微", "shāowēi", "Sedikit / agak", "Kosakata", "请稍微等一会儿。", "Qǐng shāowēi děng yí huìr.", "Tolong tunggu sebentar saja."),
                        Word("w89_20", "关键", "guānjiàn", "Kunci / krusial", "Kosakata", "今天比昨天稍微凉快一点。", "Jīntiān bǐ zuótiān shāowēi liángkuai yìdiǎn.", "Hari ini sedikit lebih sejuk daripada kemarin.")
                    ),
                    exercises = bab89Stage7Part1Exercises,
                    exercisesPart1 = bab89Stage7Part1Exercises,
                    exercisesPart2 = bab89Stage7Part2Exercises
                )
            )
        ),

        // BAB 90: Mode, Penampilan & Kebiasaan Harian (衣着打扮、外貌形象与作息)
        UnitCourse(
            id = "unit_90",
            unitNumber = 90,
            title = "Mode, Penampilan & Kebiasaan Harian",
            subtitle = "Busana, gaya penampilan, perawatan diri, rutinitas harian, dan keseimbangan hidup",
            bannerTitle = "Mode & Rutinitas",
            emoji = "🧥",
            level = "Level 90 (HSK 4)",
            story = stories.getOrElse(89) { stories.first() },
            nodes = listOf(
                PathNode("u90_n1", "Pakaian & Kehangatan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u90_l1"),
                PathNode("u90_n2", "Aksesori: Topi & Kacamata", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u90_l2"),
                PathNode("u90_n3", "Cantik, Indah & Menawan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u90_l3"),
                PathNode("u90_n4", "Tampan, Penampilan & Potong Rambut", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u90_l4"),
                PathNode("u90_n5", "Cocok, Sesuai & Beradaptasi", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u90_l5"),
                PathNode("u90_n6", "Kebiasaan Harian, Restoran & Terang", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u90_l6"),
                PathNode("u90_n7", "Di Depan Mata & Kekurangan", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u90_l7"),
                PathNode("u90_n8", "Kuis Cerita Bab 90", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u90_l1"),
                PathNode("u90_n9", "Review & Checkpoint Bab 90", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u90_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u90_l1",
                    title = "Pakaian & Kehangatan",
                    subtitle = "Kosakata 毛衣, 外套, 袜子",
                    grammarNote = "Latihan percakapan sehari-hari untuk 毛衣, 外套, 袜子.",
                    newWords = listOf(
                        Word("w90_1", "毛衣", "máoyī", "Sweter wol", "Kosakata", "外面冷，穿外套吧。", "Wàimiàn lěng, chuān wàitào ba.", "Di luar dingin, pakailah jaket."),
                        Word("w90_2", "外套", "wàitào", "Jaket / mantel", "Kosakata", "我找不到另一只袜子。", "Wǒ zhǎobudào lìng yì zhī wàzi.", "Saya tidak bisa menemukan kaus kaki yang satunya."),
                        Word("w90_3", "袜子", "wàzi", "Kaus kaki", "Kosakata", "我找不到另一只袜子。", "Wǒ zhǎobudào lìng yì zhī wàzi.", "Saya tidak bisa menemukan kaus kaki yang satunya.")
                    ),
                    exercises = bab90Stage1Part1Exercises,
                    exercisesPart1 = bab90Stage1Part1Exercises,
                    exercisesPart2 = bab90Stage1Part2Exercises
                ),
                Lesson(
                    id = "u90_l2",
                    title = "Aksesori: Topi & Kacamata",
                    subtitle = "Kosakata 戴, 帽子, 眼镜",
                    grammarNote = "Latihan percakapan sehari-hari untuk 戴, 帽子, 眼镜.",
                    newWords = listOf(
                        Word("w90_4", "戴", "dài", "Memakai aksesori", "Kosakata", "他每天都戴眼镜。", "Tā měitiān dōu dài yǎnjìng.", "Dia setiap hari memakai kacamata."),
                        Word("w90_5", "帽子", "màozi", "Topi", "Kosakata", "太阳很大，戴上帽子吧。", "Tàiyáng hěndà, dài shàng màozi ba.", "Matahari sangat terik, pakailah topi."),
                        Word("w90_6", "眼镜", "yǎnjìng", "Kacamata", "Kosakata", "太阳很大，戴上帽子吧。", "Tàiyáng hěndà, dài shàng màozi ba.", "Matahari sangat terik, pakailah topi.")
                    ),
                    exercises = bab90Stage2Part1Exercises,
                    exercisesPart1 = bab90Stage2Part1Exercises,
                    exercisesPart2 = bab90Stage2Part2Exercises
                ),
                Lesson(
                    id = "u90_l3",
                    title = "Cantik, Indah & Menawan",
                    subtitle = "Kosakata 美, 美丽, 美好",
                    grammarNote = "Latihan percakapan sehari-hari untuk 美, 美丽, 美好.",
                    newWords = listOf(
                        Word("w90_7", "美", "měi", "Cantik / indah", "Kosakata", "这里的风景真美！", "Zhèlǐ de fēngjǐng zhēn měi!", "Pemandangan di sini sungguh indah!"),
                        Word("w90_8", "美丽", "měilì", "Cantik / jelita", "Kosakata", "祝你有美好的一天。", "Zhù nǐ yǒu měihǎo de yìtiān.", "Semoga harimu indah."),
                        Word("w90_9", "美好", "měihǎo", "Indah / luar biasa", "Kosakata", "祝你有美好的一天。", "Zhù nǐ yǒu měihǎo de yìtiān.", "Semoga harimu indah.")
                    ),
                    exercises = bab90Stage3Part1Exercises,
                    exercisesPart1 = bab90Stage3Part1Exercises,
                    exercisesPart2 = bab90Stage3Part2Exercises
                ),
                Lesson(
                    id = "u90_l4",
                    title = "Tampan, Penampilan & Potong Rambut",
                    subtitle = "Kosakata 帅, 样子, 理发",
                    grammarNote = "Latihan percakapan sehari-hari untuk 帅, 样子, 理发.",
                    newWords = listOf(
                        Word("w90_10", "帅", "shuài", "Tampan / gagah", "Kosakata", "你今天真帅！", "Nǐ jīntiān zhēn shuài!", "Kamu hari ini sungguh tampan!"),
                        Word("w90_11", "样子", "yàngzi", "Penampilan / rupa", "Kosakata", "我喜欢这件衣服的样子。", "Wǒ xǐhuan zhèjiàn yīfu de yàngzi.", "Saya suka model baju ini."),
                        Word("w90_12", "理发", "lǐfà", "Potong rambut", "Kosakata", "我喜欢这件衣服的样子。", "Wǒ xǐhuan zhèjiàn yīfu de yàngzi.", "Saya suka model baju ini.")
                    ),
                    exercises = bab90Stage4Part1Exercises,
                    exercisesPart1 = bab90Stage4Part1Exercises,
                    exercisesPart2 = bab90Stage4Part2Exercises
                ),
                Lesson(
                    id = "u90_l5",
                    title = "Cocok, Sesuai & Beradaptasi",
                    subtitle = "Kosakata 适合, 符合, 适应",
                    grammarNote = "Latihan percakapan sehari-hari untuk 适合, 符合, 适应.",
                    newWords = listOf(
                        Word("w90_13", "适合", "shìhé", "Cocok / sesuai", "Kosakata", "这种颜色很适合你。", "Zhèzhǒng yánsè hěn shìhé nǐ.", "Warna ini sangat cocok untukmu."),
                        Word("w90_14", "符合", "fúhé", "Sesuai / cocok", "Kosakata", "这个计划符合我们的要求。", "Zhège jìhuà fúhé wǒmen de yāoqiú.", "Rencana ini sesuai dengan persyaratan kami."),
                        Word("w90_15", "适应", "shìyìng", "Beradaptasi", "Kosakata", "这个计划符合我们的要求。", "Zhège jìhuà fúhé wǒmen de yāoqiú.", "Rencana ini sesuai dengan persyaratan kami.")
                    ),
                    exercises = bab90Stage5Part1Exercises,
                    exercisesPart1 = bab90Stage5Part1Exercises,
                    exercisesPart2 = bab90Stage5Part2Exercises
                ),
                Lesson(
                    id = "u90_l6",
                    title = "Kebiasaan Harian, Restoran & Terang",
                    subtitle = "Kosakata 日常, 餐厅, 亮",
                    grammarNote = "Latihan percakapan sehari-hari untuk 日常, 餐厅, 亮.",
                    newWords = listOf(
                        Word("w90_16", "日常", "rìcháng", "Sehari-hari", "Kosakata", "这家餐厅很有名。", "Zhè jiā cāntīng hěn yǒumíng.", "Restoran ini sangat terkenal."),
                        Word("w90_17", "餐厅", "cāntīng", "Restoran / ruang makan", "Kosakata", "我正在练习日常汉语对话。", "Wǒ zhèngzài liànxí rìcháng Hànyǔ duìhuà.", "Saya sedang berlatih percakapan Mandarin sehari-hari."),
                        Word("w90_18", "亮", "liàng", "Cerah / terang", "Kosakata", "我正在练习日常汉语对话。", "Wǒ zhèngzài liànxí rìcháng Hànyǔ duìhuà.", "Saya sedang berlatih percakapan Mandarin sehari-hari.")
                    ),
                    exercises = bab90Stage6Part1Exercises,
                    exercisesPart1 = bab90Stage6Part1Exercises,
                    exercisesPart2 = bab90Stage6Part2Exercises
                ),
                Lesson(
                    id = "u90_l7",
                    title = "Di Depan Mata & Kekurangan",
                    subtitle = "Kosakata 眼前, 缺少",
                    grammarNote = "Latihan percakapan sehari-hari untuk 眼前, 缺少.",
                    newWords = listOf(
                        Word("w90_19", "眼前", "yǎnqián", "Di depan mata", "Kosakata", "眼前的景色真美。", "Yǎnqián de jǐngsè zhēn měi.", "Pemandangan di depan mata sungguh indah."),
                        Word("w90_20", "缺少", "quēshǎo", "Kekurangan", "Kosakata", "先解决眼前的问题吧。", "Xiān jiějué yǎnqián de wèntí ba.", "Selesaikan dulu masalah di depan mata.")
                    ),
                    exercises = bab90Stage7Part1Exercises,
                    exercisesPart1 = bab90Stage7Part1Exercises,
                    exercisesPart2 = bab90Stage7Part2Exercises
                )
            )
        ),

        // BAB 91: Film, Musik & Seni Pertunjukan (影视音乐、舞台演出与娱乐)
        UnitCourse(
            id = "unit_91",
            unitNumber = 91,
            title = "Film, Musik & Seni Pertunjukan",
            subtitle = "Perfilman, musik, konser, teater, akting, hiburan, dan apresiasi karya pertunjukan",
            bannerTitle = "Film, Musik & Pentas",
            emoji = "🎭",
            level = "Level 91 (HSK 4)",
            story = stories.getOrElse(90) { stories.first() },
            nodes = listOf(
                PathNode("u91_n1", "Serial TV, Teater & Opera", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u91_l1"),
                PathNode("u91_n2", "Berakting, Menyanyi & Pementasan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u91_l2"),
                PathNode("u91_n3", "Piano, Alat Musik & Nyanyian", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u91_l3"),
                PathNode("u91_n4", "Gedung Teater, Tiket & Panggung", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u91_l4"),
                PathNode("u91_n5", "Berekreasi & Melihat Bintang", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u91_l5"),
                PathNode("u91_n6", "Penampilan, Ketekunan & Peran", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u91_l6"),
                PathNode("u91_n7", "Aturan & Peran Sebagai", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u91_l7"),
                PathNode("u91_n8", "Kuis Cerita Bab 91", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u91_l1"),
                PathNode("u91_n9", "Review & Checkpoint Bab 91", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u91_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u91_l1",
                    title = "Serial TV, Teater & Opera",
                    subtitle = "Kosakata 电视剧, 话剧, 京剧",
                    grammarNote = "Latihan percakapan sehari-hari untuk 电视剧, 话剧, 京剧.",
                    newWords = listOf(
                        Word("w91_1", "电视剧", "diànshìjù", "Serial TV / drama TV", "Kosakata", "妈妈喜欢看电视剧。", "Māma xǐhuan kàn diànshìjù.", "Ibu suka menonton serial TV."),
                        Word("w91_2", "话剧", "huàjù", "Drama panggung / teater", "Kosakata", "爷爷每天都看京剧。", "Yéye měitiān dōu kàn jīngjù.", "Kakek setiap hari menonton Opera Peking."),
                        Word("w91_3", "京剧", "jīngjù", "Opera Peking", "Kosakata", "爷爷每天都看京剧。", "Yéye měitiān dōu kàn jīngjù.", "Kakek setiap hari menonton Opera Peking.")
                    ),
                    exercises = bab91Stage1Part1Exercises,
                    exercisesPart1 = bab91Stage1Part1Exercises,
                    exercisesPart2 = bab91Stage1Part2Exercises
                ),
                Lesson(
                    id = "u91_l2",
                    title = "Berakting, Menyanyi & Pementasan",
                    subtitle = "Kosakata 演, 演出, 演唱",
                    grammarNote = "Latihan percakapan sehari-hari untuk 演, 演出, 演唱.",
                    newWords = listOf(
                        Word("w91_4", "演", "yǎn", "Berakting / memerankan", "Kosakata", "她演得很好。", "Tā yǎn de hěn hǎo.", "Dia berakting dengan sangat baik."),
                        Word("w91_5", "演出", "yǎnchū", "Pertunjukan / pementasan", "Kosakata", "哥哥在那里演唱新歌。", "Gēge zài nàli yǎnchàng xīn gē.", "Kakak laki-laki tampil menyanyi lagu baru di sana."),
                        Word("w91_6", "演唱", "yǎnchàng", "Tampil menyanyi", "Kosakata", "哥哥在那里演唱新歌。", "Gēge zài nàli yǎnchàng xīn gē.", "Kakak laki-laki tampil menyanyi lagu baru di sana.")
                    ),
                    exercises = bab91Stage2Part1Exercises,
                    exercisesPart1 = bab91Stage2Part1Exercises,
                    exercisesPart2 = bab91Stage2Part2Exercises
                ),
                Lesson(
                    id = "u91_l3",
                    title = "Piano, Alat Musik & Nyanyian",
                    subtitle = "Kosakata 钢琴, 琴, 歌声",
                    grammarNote = "Latihan percakapan sehari-hari untuk 钢琴, 琴, 歌声.",
                    newWords = listOf(
                        Word("w91_7", "钢琴", "gāngqín", "Piano", "Kosakata", "妹妹正在学钢琴。", "Mèimei zhèngzài xué gāngqín.", "Adik perempuan sedang belajar piano."),
                        Word("w91_8", "琴", "qín", "Alat musik (piano/kecapi)", "Kosakata", "房间里有一把琴。", "Fángjiān lǐ yǒu yì bǎ qín.", "Di dalam kamar ada sebuah alat musik petik."),
                        Word("w91_9", "歌声", "gēshēng", "Suara nyanyian", "Kosakata", "房间里有一把琴。", "Fángjiān lǐ yǒu yì bǎ qín.", "Di dalam kamar ada sebuah alat musik petik.")
                    ),
                    exercises = bab91Stage3Part1Exercises,
                    exercisesPart1 = bab91Stage3Part1Exercises,
                    exercisesPart2 = bab91Stage3Part2Exercises
                ),
                Lesson(
                    id = "u91_l4",
                    title = "Gedung Teater, Tiket & Panggung",
                    subtitle = "Kosakata 剧院, 售票员, 台",
                    grammarNote = "Latihan percakapan sehari-hari untuk 剧院, 售票员, 台.",
                    newWords = listOf(
                        Word("w91_10", "剧院", "jùyuàn", "Gedung teater", "Kosakata", "这个剧院很大。", "Zhè ge jùyuàn hěn dà.", "Gedung teater ini sangat besar."),
                        Word("w91_11", "售票员", "shòupiàoyuán", "Penjual tiket", "Kosakata", "爸爸买了一台电视。", "Bàba mǎi le yì tái diànshì.", "Ayah membeli satu unit televisi."),
                        Word("w91_12", "台", "tái", "Panggung / satuan perangkat", "Kosakata", "爸爸买了一台电视。", "Bàba mǎi le yì tái diànshì.", "Ayah membeli satu unit televisi.")
                    ),
                    exercises = bab91Stage4Part1Exercises,
                    exercisesPart1 = bab91Stage4Part1Exercises,
                    exercisesPart2 = bab91Stage4Part2Exercises
                ),
                Lesson(
                    id = "u91_l5",
                    title = "Berekreasi & Melihat Bintang",
                    subtitle = "Kosakata 游玩, 星星",
                    grammarNote = "Latihan percakapan sehari-hari untuk 游玩, 星星.",
                    newWords = listOf(
                        Word("w91_13", "游玩", "yóuwán", "Berekreasi / jalan-jalan", "Kosakata", "我们去公园游玩。", "Wǒmen qù gōngyuán yóuwán.", "Kami pergi berekreasi ke taman."),
                        Word("w91_14", "星星", "xīngxing", "Bintang", "Kosakata", "周末爸爸带我们去游玩。", "Zhōumò bàba dài wǒmen qù yóuwán.", "Akhir pekan ayah mengajak kami pergi jalan-jalan.")
                    ),
                    exercises = bab91Stage5Part1Exercises,
                    exercisesPart1 = bab91Stage5Part1Exercises,
                    exercisesPart2 = bab91Stage5Part2Exercises
                ),
                Lesson(
                    id = "u91_l6",
                    title = "Penampilan, Ketekunan & Peran",
                    subtitle = "Kosakata 表现, 不断, 起到",
                    grammarNote = "Latihan percakapan sehari-hari untuk 表现, 不断, 起到.",
                    newWords = listOf(
                        Word("w91_15", "表现", "biǎoxiàn", "Penampilan / menunjukkan", "Kosakata", "他今天表现很好。", "Tā jīntiān biǎoxiàn hěn hǎo.", "Penampilannya hari ini sangat baik."),
                        Word("w91_16", "不断", "búduàn", "Terus-menerus", "Kosakata", "音乐起到了重要作用。", "Yīnyuè qǐdào le zhòngyào zuòyòng.", "Musik memainkan peran yang penting."),
                        Word("w91_17", "起到", "qǐdào", "Berperan / memberikan efek", "Kosakata", "音乐起到了重要作用。", "Yīnyuè qǐdào le zhòngyào zuòyòng.", "Musik memainkan peran yang penting.")
                    ),
                    exercises = bab91Stage6Part1Exercises,
                    exercisesPart1 = bab91Stage6Part1Exercises,
                    exercisesPart2 = bab91Stage6Part2Exercises
                ),
                Lesson(
                    id = "u91_l7",
                    title = "Aturan & Peran Sebagai",
                    subtitle = "Kosakata 按照, 作为, 为",
                    grammarNote = "Latihan percakapan sehari-hari untuk 按照, 作为, 为.",
                    newWords = listOf(
                        Word("w91_18", "按照", "ànzhào", "Berdasarkan / sesuai", "Kosakata", "请按照时间来。", "Qǐng ànzhào shíjiān lái.", "Silakan datang sesuai waktu."),
                        Word("w91_19", "作为", "zuòwéi", "Sebagai", "Kosakata", "我们把北京选为起点。", "Wǒmen bǎ Běijīng xuǎn wéi qǐdiǎn.", "Kami memilih Beijing sebagai titik awal."),
                        Word("w91_20", "为", "wéi", "Menjadi / sebagai", "Kosakata", "我们把北京选为起点。", "Wǒmen bǎ Běijīng xuǎn wéi qǐdiǎn.", "Kami memilih Beijing sebagai titik awal.")
                    ),
                    exercises = bab91Stage7Part1Exercises,
                    exercisesPart1 = bab91Stage7Part1Exercises,
                    exercisesPart2 = bab91Stage7Part2Exercises
                )
            )
        ),

        // BAB 92: Seni Rupa, Sastra & Estetika (艺术创作、文学欣赏与审美)
        UnitCourse(
            id = "unit_92",
            unitNumber = 92,
            title = "Seni Rupa, Sastra & Estetika",
            subtitle = "Seni lukis, kaligrafi, patung, sastra, puisi, novel, pameran, dan nilai keindahan",
            bannerTitle = "Seni Rupa & Sastra",
            emoji = "🎨",
            level = "Level 92 (HSK 4)",
            story = stories.getOrElse(91) { stories.first() },
            nodes = listOf(
                PathNode("u92_n1", "Seni, Karya & Lukisan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u92_l1"),
                PathNode("u92_n2", "Novel, Pendapat & Otodidak", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u92_l2"),
                PathNode("u92_n3", "Memetik, Menarik & Mengangkat", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u92_l3"),
                PathNode("u92_n4", "Bekerja & Kerja Keras", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u92_l4"),
                PathNode("u92_n5", "Kelompok & Kewarganegaraan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u92_l5"),
                PathNode("u92_n6", "Semula & Ternyata", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u92_l6"),
                PathNode("u92_n7", "Semua & Bahan Makanan", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u92_l7"),
                PathNode("u92_n8", "Di Dalam & Di Antaranya", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u92_l8"),
                PathNode("u92_n9", "Kuis Cerita Bab 92", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u92_l1"),
                PathNode("u92_n10", "Review & Checkpoint Bab 92", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u92_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u92_l1",
                    title = "Seni, Karya & Lukisan",
                    subtitle = "Kosakata 艺术, 作品, 幅",
                    grammarNote = "Latihan percakapan sehari-hari untuk 艺术, 作品, 幅.",
                    newWords = listOf(
                        Word("w92_1", "艺术", "yìshù", "Seni", "Kosakata", "姐姐很喜欢艺术。", "Jiějie hěn xǐhuan yìshù.", "Kakak perempuan sangat menyukai seni."),
                        Word("w92_2", "作品", "zuòpǐn", "Karya seni / sastra", "Kosakata", "这是他的新作品。", "Zhè shì tā de xīn zuòpǐn.", "Ini adalah karya barunya."),
                        Word("w92_3", "幅", "fú", "Satuan lukisan / foto", "Kosakata", "这是他的新作品。", "Zhè shì tā de xīn zuòpǐn.", "Ini adalah karya barunya.")
                    ),
                    exercises = bab92Stage1Part1Exercises,
                    exercisesPart1 = bab92Stage1Part1Exercises,
                    exercisesPart2 = bab92Stage1Part2Exercises
                ),
                Lesson(
                    id = "u92_l2",
                    title = "Novel, Pendapat & Otodidak",
                    subtitle = "Kosakata 小说, 看法, 自学",
                    grammarNote = "Latihan percakapan sehari-hari untuk 小说, 看法, 自学.",
                    newWords = listOf(
                        Word("w92_4", "小说", "xiǎoshuō", "Novel / fiksi", "Kosakata", "我喜欢看小说。", "Wǒ xǐhuan kàn xiǎoshuō.", "Saya suka membaca novel."),
                        Word("w92_5", "看法", "kànfǎ", "Pandangan / pendapat", "Kosakata", "弟弟在家自学汉语。", "Dìdi zài jiā zìxué Hànyǔ.", "Adik laki-laki belajar bahasa Mandarin secara otodidak di rumah."),
                        Word("w92_6", "自学", "zìxué", "Belajar otodidak", "Kosakata", "弟弟在家自学汉语。", "Dìdi zài jiā zìxué Hànyǔ.", "Adik laki-laki belajar bahasa Mandarin secara otodidak di rumah.")
                    ),
                    exercises = bab92Stage2Part1Exercises,
                    exercisesPart1 = bab92Stage2Part1Exercises,
                    exercisesPart2 = bab92Stage2Part2Exercises
                ),
                Lesson(
                    id = "u92_l3",
                    title = "Memetik, Menarik & Mengangkat",
                    subtitle = "Kosakata 弹, 拉, 抬",
                    grammarNote = "Latihan percakapan sehari-hari untuk 弹, 拉, 抬.",
                    newWords = listOf(
                        Word("w92_7", "弹", "tán", "Memetik / bermain piano", "Kosakata", "她会弹钢琴。", "Tā huì tán gāngqín.", "Dia bisa bermain piano."),
                        Word("w92_8", "拉", "lā", "Menarik / menggesek", "Kosakata", "我们一起抬这张桌子。", "Wǒmen yìqǐ tái zhè zhāng zhuōzi.", "Mari kita bersama-sama mengangkat meja ini."),
                        Word("w92_9", "抬", "tái", "Mengangkat bersama", "Kosakata", "我们一起抬这张桌子。", "Wǒmen yìqǐ tái zhè zhāng zhuōzi.", "Mari kita bersama-sama mengangkat meja ini.")
                    ),
                    exercises = bab92Stage3Part1Exercises,
                    exercisesPart1 = bab92Stage3Part1Exercises,
                    exercisesPart2 = bab92Stage3Part2Exercises
                ),
                Lesson(
                    id = "u92_l4",
                    title = "Bekerja & Kerja Keras",
                    subtitle = "Kosakata 打工, 干活儿, 辛苦",
                    grammarNote = "Latihan percakapan sehari-hari untuk 打工, 干活儿, 辛苦.",
                    newWords = listOf(
                        Word("w92_10", "打工", "dǎgōng", "Bekerja paruh waktu", "Kosakata", "哥哥周末去打工。", "Gēge zhōumò qù dǎgōng.", "Kakak laki-laki pergi bekerja paruh waktu di akhir pekan."),
                        Word("w92_11", "干活儿", "gànhuór", "Bekerja / melakukan pekerjaan", "Kosakata", "大家正在认真地干活儿。", "Dàjiā zhèngzài rènzhēn de gànhuór.", "Semua orang sedang bekerja dengan sungguh-sungguh."),
                        Word("w92_12", "辛苦", "xīnkǔ", "Kerja keras / lelah", "Kosakata", "大家正在认真地干活儿。", "Dàjiā zhèngzài rènzhēn de gànhuór.", "Semua orang sedang bekerja dengan sungguh-sungguh.")
                    ),
                    exercises = bab92Stage4Part1Exercises,
                    exercisesPart1 = bab92Stage4Part1Exercises,
                    exercisesPart2 = bab92Stage4Part2Exercises
                ),
                Lesson(
                    id = "u92_l5",
                    title = "Kelompok & Kewarganegaraan",
                    subtitle = "Kosakata 小组, 国籍",
                    grammarNote = "Latihan percakapan sehari-hari untuk 小组, 国籍.",
                    newWords = listOf(
                        Word("w92_13", "小组", "xiǎozǔ", "Kelompok kecil / tim", "Kosakata", "我们有三个小组。", "Wǒmen yǒu sān ge xiǎozǔ.", "Kami memiliki tiga kelompok kecil."),
                        Word("w92_14", "国籍", "guójí", "Kewarganegaraan", "Kosakata", "我们小组有五个同学。", "Wǒmen xiǎozǔ yǒu wǔ ge tóngxué.", "Kelompok kami memiliki lima teman sekelas.")
                    ),
                    exercises = bab92Stage5Part1Exercises,
                    exercisesPart1 = bab92Stage5Part1Exercises,
                    exercisesPart2 = bab92Stage5Part2Exercises
                ),
                Lesson(
                    id = "u92_l6",
                    title = "Semula & Ternyata",
                    subtitle = "Kosakata 本来, 原来",
                    grammarNote = "Latihan percakapan sehari-hari untuk 本来, 原来.",
                    newWords = listOf(
                        Word("w92_15", "本来", "běnlái", "Semula / sebenarnya", "Kosakata", "我本来想去。", "Wǒ běnlái xiǎng qù.", "Saya semula ingin pergi."),
                        Word("w92_16", "原来", "yuánlái", "Ternyata / semula", "Kosakata", "今天本来要下雨。", "Jīntiān běnlái yào xià yǔ.", "Hari ini semula akan turun hujan.")
                    ),
                    exercises = bab92Stage6Part1Exercises,
                    exercisesPart1 = bab92Stage6Part1Exercises,
                    exercisesPart2 = bab92Stage6Part2Exercises
                ),
                Lesson(
                    id = "u92_l7",
                    title = "Semua & Bahan Makanan",
                    subtitle = "Kosakata 所有, 食品",
                    grammarNote = "Latihan percakapan sehari-hari untuk 所有, 食品.",
                    newWords = listOf(
                        Word("w92_17", "所有", "suǒyǒu", "Semua / seluruh", "Kosakata", "所有人都来了。", "Suǒyǒu rén dōu lái le.", "Semua orang sudah datang."),
                        Word("w92_18", "食品", "shípǐn", "Makanan / pangan", "Kosakata", "这里的食品很新鲜。", "Zhèlǐ de shípǐn hěn xīnxiān.", "Makanan di sini sangat segar.")
                    ),
                    exercises = bab92Stage7Part1Exercises,
                    exercisesPart1 = bab92Stage7Part1Exercises,
                    exercisesPart2 = bab92Stage7Part2Exercises
                ),
                Lesson(
                    id = "u92_l8",
                    title = "Di Dalam & Di Antaranya",
                    subtitle = "Kosakata 其中, 之中",
                    grammarNote = "Latihan percakapan sehari-hari untuk 其中, 之中.",
                    newWords = listOf(
                        Word("w92_19", "其中", "qízhōng", "Di antaranya / di dalam", "Kosakata", "其中一个是我。", "Qízhōng yí ge shì wǒ.", "Salah satu di antaranya adalah saya."),
                        Word("w92_20", "之中", "zhīzhōng", "Di tengah / di antara", "Kosakata", "这些书其中一本最好。", "Zhèxiē shū qízhōng yì běn zuìhǎo.", "Di antara buku-buku ini, satu yang terbaik.")
                    ),
                    exercises = bab92Stage8Part1Exercises,
                    exercisesPart1 = bab92Stage8Part1Exercises,
                    exercisesPart2 = bab92Stage8Part2Exercises
                )
            )
        ),

        // BAB 93: Tradisi, Adat Istiadat & Warisan Budaya (传统文化、风俗习惯与遗产)
        UnitCourse(
            id = "unit_93",
            unitNumber = 93,
            title = "Tradisi, Adat Istiadat & Warisan Budaya",
            subtitle = "Sejarah, perayaan tradisional, adat istiadat, warisan budaya, dan pertukaran lintas budaya",
            bannerTitle = "Tradisi & Warisan",
            emoji = "🏮",
            level = "Level 93 (HSK 4)",
            story = stories.getOrElse(92) { stories.first() },
            nodes = listOf(
                PathNode("u93_n1", "Hari Libur & Perayaan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u93_l1"),
                PathNode("u93_n2", "Acara, Jalan-Jalan & Akhir", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u93_l2"),
                PathNode("u93_n3", "Suku Bangsa & Pertukaran", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u93_l3"),
                PathNode("u93_n4", "Tinggal, Mewariskan & Mengalir", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u93_l4"),
                PathNode("u93_n5", "Pengalaman, Keyakinan & Awal", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u93_l5"),
                PathNode("u93_n6", "Dokter, Kendala & Menjauhi", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u93_l6"),
                PathNode("u93_n7", "Perbandingan & Menimbulkan", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u93_l7"),
                PathNode("u93_n8", "Kuis Cerita Bab 93", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u93_l1"),
                PathNode("u93_n9", "Review & Checkpoint Bab 93", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u93_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u93_l1",
                    title = "Hari Libur & Perayaan",
                    subtitle = "Kosakata 节假日, 庆祝, 祝",
                    grammarNote = "Latihan percakapan sehari-hari untuk 节假日, 庆祝, 祝.",
                    newWords = listOf(
                        Word("w93_1", "节假日", "jiéjiàrì", "Hari libur & perayaan", "Kosakata", "祝你生日快乐！", "Zhù nǐ shēngrì kuàilè!", "Selamat ulang tahun untukmu!"),
                        Word("w93_2", "庆祝", "qìngzhù", "Merayakan", "Kosakata", "节假日街上的人很多。", "Jiéjiàrì jiēshang de rén hěn duō.", "Pada hari libur orang di jalanan sangat banyak."),
                        Word("w93_3", "祝", "zhù", "Mendoakan / mengucapkan selamat", "Kosakata", "节假日街上的人很多。", "Jiéjiàrì jiēshang de rén hěn duō.", "Pada hari libur orang di jalanan sangat banyak.")
                    ),
                    exercises = bab93Stage1Part1Exercises,
                    exercisesPart1 = bab93Stage1Part1Exercises,
                    exercisesPart2 = bab93Stage1Part2Exercises
                ),
                Lesson(
                    id = "u93_l2",
                    title = "Acara, Jalan-Jalan & Akhir",
                    subtitle = "Kosakata 举行, 逛, 末",
                    grammarNote = "Latihan percakapan sehari-hari untuk 举行, 逛, 末.",
                    newWords = listOf(
                        Word("w93_4", "举行", "jǔxíng", "Menyelenggarakan", "Kosakata", "妈妈喜欢逛商店。", "Māma xǐhuan guàng shāngdiàn.", "Ibu suka jalan-jalan di toko."),
                        Word("w93_5", "逛", "guàng", "Berjalan-jalan / keliling", "Kosakata", "这个月末我们放假。", "Zhè ge yuè mò wǒmen fàngjià.", "Akhir bulan ini kami libur."),
                        Word("w93_6", "末", "mò", "Akhir / penghujung", "Kosakata", "这个月末我们放假。", "Zhè ge yuè mò wǒmen fàngjià.", "Akhir bulan ini kami libur.")
                    ),
                    exercises = bab93Stage2Part1Exercises,
                    exercisesPart1 = bab93Stage2Part1Exercises,
                    exercisesPart2 = bab93Stage2Part2Exercises
                ),
                Lesson(
                    id = "u93_l3",
                    title = "Suku Bangsa & Pertukaran",
                    subtitle = "Kosakata 民族, 少数, 交流",
                    grammarNote = "Latihan percakapan sehari-hari untuk 民族, 少数, 交流.",
                    newWords = listOf(
                        Word("w93_7", "民族", "mínzú", "Suku bangsa / etnis", "Kosakata", "我们经常一起交流。", "Wǒmen jīngcháng yìqǐ jiāoliú.", "Kami sering berkomunikasi bersama."),
                        Word("w93_8", "少数", "shǎoshù", "Minoritas / sebagian kecil", "Kosakata", "只有少数人知道这件事。", "Zhǐyǒu shǎoshù rén zhīdào zhè jiànshì.", "Hanya sebagian kecil orang yang tahu hal ini."),
                        Word("w93_9", "交流", "jiāoliú", "Berkomunikasi / pertukaran", "Kosakata", "只有少数人知道这件事。", "Zhǐyǒu shǎoshù rén zhīdào zhè jiànshì.", "Hanya sebagian kecil orang yang tahu hal ini.")
                    ),
                    exercises = bab93Stage3Part1Exercises,
                    exercisesPart1 = bab93Stage3Part1Exercises,
                    exercisesPart2 = bab93Stage3Part2Exercises
                ),
                Lesson(
                    id = "u93_l4",
                    title = "Tinggal, Mewariskan & Mengalir",
                    subtitle = "Kosakata 留, 留下, 流",
                    grammarNote = "Latihan percakapan sehari-hari untuk 留, 留下, 流.",
                    newWords = listOf(
                        Word("w93_10", "留", "liú", "Menyimpan / tinggal", "Kosakata", "河水一直往前流。", "Héshuǐ yìzhí wǎng qián liú.", "Air sungai terus mengalir ke depan."),
                        Word("w93_11", "留下", "liúxia", "Meninggalkan / mewariskan", "Kosakata", "请给我留杯茶。", "Qǐng gěi wǒ liú bēi chá.", "Tolong sisakan secangkir teh untuk saya."),
                        Word("w93_12", "流", "liú", "Mengalir", "Kosakata", "请给我留杯茶。", "Qǐng gěi wǒ liú bēi chá.", "Tolong sisakan secangkir teh untuk saya.")
                    ),
                    exercises = bab93Stage4Part1Exercises,
                    exercisesPart1 = bab93Stage4Part1Exercises,
                    exercisesPart2 = bab93Stage4Part2Exercises
                ),
                Lesson(
                    id = "u93_l5",
                    title = "Pengalaman, Keyakinan & Awal",
                    subtitle = "Kosakata 经历, 信心, 首先",
                    grammarNote = "Latihan percakapan sehari-hari untuk 经历, 信心, 首先.",
                    newWords = listOf(
                        Word("w93_13", "经历", "jīnglì", "Mengalami / pengalaman", "Kosakata", "我对自己有信心。", "Wǒ duì zìjǐ yǒu xìnxīn.", "Saya percaya diri pada diri sendiri."),
                        Word("w93_14", "信心", "xìnxīn", "Keyakinan / percaya diri", "Kosakata", "这是难忘的经历。", "Zhè shì nánwàng de jīnglì.", "Ini adalah pengalaman yang tak terlupakan."),
                        Word("w93_15", "首先", "shǒuxiān", "Pertama-tama", "Kosakata", "这是难忘的经历。", "Zhè shì nánwàng de jīnglì.", "Ini adalah pengalaman yang tak terlupakan.")
                    ),
                    exercises = bab93Stage5Part1Exercises,
                    exercisesPart1 = bab93Stage5Part1Exercises,
                    exercisesPart2 = bab93Stage5Part2Exercises
                ),
                Lesson(
                    id = "u93_l6",
                    title = "Dokter, Kendala & Menjauhi",
                    subtitle = "Kosakata 大夫, 不便, 远离",
                    grammarNote = "Latihan percakapan sehari-hari untuk 大夫, 不便, 远离.",
                    newWords = listOf(
                        Word("w93_16", "大夫", "dàifu", "Dokter / tabib", "Kosakata", "大夫说我没问题。", "Dàifu shuō wǒ méi wèntí.", "Dokter bilang saya tidak ada masalah."),
                        Word("w93_17", "不便", "búbiàn", "Tidak praktis / merepotkan", "Kosakata", "大家要远离危险的地方。", "Dàjiā yào yuǎnlí wēixiǎn de dìfang.", "Semua orang harus menjauhi tempat yang berbahaya."),
                        Word("w93_18", "远离", "yuǎnlí", "Menjauhi / jauh dari", "Kosakata", "大家要远离危险的地方。", "Dàjiā yào yuǎnlí wēixiǎn de dìfang.", "Semua orang harus menjauhi tempat yang berbahaya.")
                    ),
                    exercises = bab93Stage6Part1Exercises,
                    exercisesPart1 = bab93Stage6Part1Exercises,
                    exercisesPart2 = bab93Stage6Part2Exercises
                ),
                Lesson(
                    id = "u93_l7",
                    title = "Perbandingan & Menimbulkan",
                    subtitle = "Kosakata 不如, 引起",
                    grammarNote = "Latihan percakapan sehari-hari untuk 不如, 引起.",
                    newWords = listOf(
                        Word("w93_19", "不如", "bùrú", "Tidak sebaik / lebih baik", "Kosakata", "我跑得不如他。", "Wǒ pǎo de bùrú tā.", "Lari saya tidak secepat dia."),
                        Word("w93_20", "引起", "yǐnqǐ", "Menimbulkan / menarik", "Kosakata", "坐车不如走路快。", "Zuò chē bùrú zǒulù kuài.", "Naik mobil tidak secepat jalan kaki.")
                    ),
                    exercises = bab93Stage7Part1Exercises,
                    exercisesPart1 = bab93Stage7Part1Exercises,
                    exercisesPart2 = bab93Stage7Part2Exercises
                )
            )
        ),

        // BAB 94: Alam Semesta, Cuaca & Ekosistem (自然生态、气候变化与景物)
        UnitCourse(
            id = "unit_94",
            unitNumber = 94,
            title = "Alam Semesta, Cuaca & Ekosistem",
            subtitle = "Iklim, cuaca ekstrem, musim, bentang alam, fenomena langit, dan dinamika ekosistem bumi",
            bannerTitle = "Alam & Iklim",
            emoji = "🌦️",
            level = "Level 94 (HSK 4)",
            story = stories.getOrElse(93) { stories.first() },
            nodes = listOf(
                PathNode("u94_n1", "Suhu Udara & Celsius", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u94_l1"),
                PathNode("u94_n2", "Suhu Tinggi, Rendah & Menurun", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u94_l2"),
                PathNode("u94_n3", "Iklim, Dingin & Sejuk", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u94_l3"),
                PathNode("u94_n4", "Alam, Awan & Angin Bertiup", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u94_l4"),
                PathNode("u94_n5", "Tanah, Kering & Kosong", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u94_l5"),
                PathNode("u94_n6", "Api, Asap & Tersulut", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u94_l6"),
                PathNode("u94_n7", "Tiba-Tiba & Sebaliknya", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u94_l7"),
                PathNode("u94_n8", "Kuis Cerita Bab 94", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u94_l1"),
                PathNode("u94_n9", "Review & Checkpoint Bab 94", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u94_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u94_l1",
                    title = "Suhu Udara & Celsius",
                    subtitle = "Kosakata 温度, 气温, 摄氏度",
                    grammarNote = "Latihan percakapan sehari-hari untuk 温度, 气温, 摄氏度.",
                    newWords = listOf(
                        Word("w94_1", "温度", "wēndù", "Temperatur / suhu", "Kosakata", "今天气温很高。", "Jīntiān qìwēn hěn gāo.", "Suhu udara hari ini sangat tinggi."),
                        Word("w94_2", "气温", "qìwēn", "Suhu udara", "Kosakata", "今天气温是二十摄氏度。", "Jīntiān qìwēn shì èrshí shèshìdù.", "Suhu udara hari ini adalah dua puluh derajat Celsius."),
                        Word("w94_3", "摄氏度", "shèshìdù", "Derajat Celsius", "Kosakata", "今天气温是二十摄氏度。", "Jīntiān qìwēn shì èrshí shèshìdù.", "Suhu udara hari ini adalah dua puluh derajat Celsius.")
                    ),
                    exercises = bab94Stage1Part1Exercises,
                    exercisesPart1 = bab94Stage1Part1Exercises,
                    exercisesPart2 = bab94Stage1Part2Exercises
                ),
                Lesson(
                    id = "u94_l2",
                    title = "Suhu Tinggi, Rendah & Menurun",
                    subtitle = "Kosakata 高温, 低温, 降温",
                    grammarNote = "Latihan percakapan sehari-hari untuk 高温, 低温, 降温.",
                    newWords = listOf(
                        Word("w94_4", "高温", "gāowēn", "Suhu tinggi", "Kosakata", "明天要降温了。", "Míngtiān yào jiàngwēn le.", "Besok suhu akan turun."),
                        Word("w94_5", "低温", "dīwēn", "Suhu rendah", "Kosakata", "冬天低温要多穿衣服。", "Dōngtiān dīwēn yào duō chuān yīfu.", "Saat musim dingin bersuhu rendah harus memakai lebih banyak baju."),
                        Word("w94_6", "降温", "jiàngwēn", "Penurunan suhu / mendingin", "Kosakata", "冬天低温要多穿衣服。", "Dōngtiān dīwēn yào duō chuān yīfu.", "Saat musim dingin bersuhu rendah harus memakai lebih banyak baju.")
                    ),
                    exercises = bab94Stage2Part1Exercises,
                    exercisesPart1 = bab94Stage2Part1Exercises,
                    exercisesPart2 = bab94Stage2Part2Exercises
                ),
                Lesson(
                    id = "u94_l3",
                    title = "Iklim, Dingin & Sejuk",
                    subtitle = "Kosakata 气候, 寒冷, 凉",
                    grammarNote = "Latihan percakapan sehari-hari untuk 气候, 寒冷, 凉.",
                    newWords = listOf(
                        Word("w94_7", "气候", "qìhòu", "Iklim", "Kosakata", "这里的气候很好。", "Zhèlǐ de qìhòu hěn hǎo.", "Iklim di sini sangat bagus."),
                        Word("w94_8", "寒冷", "hánlěng", "Sangat dingin", "Kosakata", "北方的冬天非常寒冷。", "Běifāng de dōngtiān fēicháng hánlěng.", "Musim dingin di wilayah utara sangat dingin."),
                        Word("w94_9", "凉", "liáng", "Sejuk / dingin", "Kosakata", "北方的冬天非常寒冷。", "Běifāng de dōngtiān fēicháng hánlěng.", "Musim dingin di wilayah utara sangat dingin.")
                    ),
                    exercises = bab94Stage3Part1Exercises,
                    exercisesPart1 = bab94Stage3Part1Exercises,
                    exercisesPart2 = bab94Stage3Part2Exercises
                ),
                Lesson(
                    id = "u94_l4",
                    title = "Alam, Awan & Angin Bertiup",
                    subtitle = "Kosakata 大自然, 云, 吹",
                    grammarNote = "Latihan percakapan sehari-hari untuk 大自然, 云, 吹.",
                    newWords = listOf(
                        Word("w94_10", "大自然", "dàzìrán", "Alam semesta", "Kosakata", "天上有很多白云。", "Tiānshang yǒu hěnduō bái yún.", "Di langit ada banyak awan putih."),
                        Word("w94_11", "云", "yún", "Awan", "Kosakata", "风轻轻地吹过树叶。", "Fēng qīngqīng de chuī guò shùyè.", "Angin bertiup lembut melewati daun-daun."),
                        Word("w94_12", "吹", "chuī", "Bertiup / meniup", "Kosakata", "风轻轻地吹过树叶。", "Fēng qīngqīng de chuī guò shùyè.", "Angin bertiup lembut melewati daun-daun.")
                    ),
                    exercises = bab94Stage4Part1Exercises,
                    exercisesPart1 = bab94Stage4Part1Exercises,
                    exercisesPart2 = bab94Stage4Part2Exercises
                ),
                Lesson(
                    id = "u94_l5",
                    title = "Tanah, Kering & Kosong",
                    subtitle = "Kosakata 土, 干, 空",
                    grammarNote = "Latihan percakapan sehari-hari untuk 土, 干, 空.",
                    newWords = listOf(
                        Word("w94_13", "土", "tǔ", "Tanah", "Kosakata", "衣服已经干了。", "Yīfu yǐjīng gān le.", "Pakaiannya sudah kering."),
                        Word("w94_14", "干", "gān", "Kering", "Kosakata", "这里的土太干了。", "Zhèlǐ de tǔ tài gān le.", "Tanah di sini terlalu kering."),
                        Word("w94_15", "空", "kōng", "Kosong / langit", "Kosakata", "这里的土太干了。", "Zhèlǐ de tǔ tài gān le.", "Tanah di sini terlalu kering.")
                    ),
                    exercises = bab94Stage5Part1Exercises,
                    exercisesPart1 = bab94Stage5Part1Exercises,
                    exercisesPart2 = bab94Stage5Part2Exercises
                ),
                Lesson(
                    id = "u94_l6",
                    title = "Api, Asap & Tersulut",
                    subtitle = "Kosakata 火, 烟, 着",
                    grammarNote = "Latihan percakapan sehari-hari untuk 火, 烟, 着.",
                    newWords = listOf(
                        Word("w94_16", "火", "huǒ", "Api / kebakaran", "Kosakata", "小心别玩火！", "Xiǎoxīn bié wán huǒ!", "Hati-hati jangan bermain api!"),
                        Word("w94_17", "烟", "yān", "Asap / rokok", "Kosakata", "树叶很快着火了。", "Shùyè hěn kuài zháo huǒ le.", "Daun-daun itu cepat sekali tersulut api."),
                        Word("w94_18", "着", "zháo", "Tersulut / terkena", "Kosakata", "树叶很快着火了。", "Shùyè hěn kuài zháo huǒ le.", "Daun-daun itu cepat sekali tersulut api.")
                    ),
                    exercises = bab94Stage6Part1Exercises,
                    exercisesPart1 = bab94Stage6Part1Exercises,
                    exercisesPart2 = bab94Stage6Part2Exercises
                ),
                Lesson(
                    id = "u94_l7",
                    title = "Tiba-Tiba & Sebaliknya",
                    subtitle = "Kosakata 忽然, 倒",
                    grammarNote = "Latihan percakapan sehari-hari untuk 忽然, 倒.",
                    newWords = listOf(
                        Word("w94_19", "忽然", "hūrán", "Tiba-tiba", "Kosakata", "外面忽然下雨了。", "Wàimiàn hūrán xià yǔ le.", "Di luar tiba-tiba turun hujan."),
                        Word("w94_20", "倒", "dào", "Justru / sebaliknya", "Kosakata", "他忽然想起了那件事。", "Tā hūrán xiǎngqǐ le nà jiànshì.", "Dia tiba-tiba teringat akan hal itu.")
                    ),
                    exercises = bab94Stage7Part1Exercises,
                    exercisesPart1 = bab94Stage7Part1Exercises,
                    exercisesPart2 = bab94Stage7Part2Exercises
                )
            )
        ),

        // BAB 95: Lingkungan Hidup, Konservasi & Hewan (环保节能、生态保护与生物)
        UnitCourse(
            id = "unit_95",
            unitNumber = 95,
            title = "Lingkungan Hidup, Konservasi & Hewan",
            subtitle = "Perlindungan lingkungan, polusi, daur ulang, flora, fauna, dan keberlanjutan bumi",
            bannerTitle = "Lingkungan & Satwa",
            emoji = "🌿",
            level = "Level 95 (HSK 4)",
            story = stories.getOrElse(94) { stories.first() },
            nodes = listOf(
                PathNode("u95_n1", "Melindungi & Ramah Lingkungan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u95_l1"),
                PathNode("u95_n2", "Menanam Tumbuhan & Bunga", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u95_l2"),
                PathNode("u95_n3", "Hutan, Daun & Daun Teh", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u95_l3"),
                PathNode("u95_n4", "Harimau, Beruang & Makanan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u95_l4"),
                PathNode("u95_n5", "Kebersihan, Berbaring & Peringatan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u95_l5"),
                PathNode("u95_n6", "Kehidupan, Seumur Hidup & Usia", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u95_l6"),
                PathNode("u95_n7", "Perkiraan & Rasa Terharu", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u95_l7"),
                PathNode("u95_n8", "Kuis Cerita Bab 95", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u95_l1"),
                PathNode("u95_n9", "Review & Checkpoint Bab 95", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u95_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u95_l1",
                    title = "Melindungi & Ramah Lingkungan",
                    subtitle = "Kosakata 保护, 环保, 节约",
                    grammarNote = "Latihan percakapan sehari-hari untuk 保护, 环保, 节约.",
                    newWords = listOf(
                        Word("w95_1", "保护", "bǎohù", "Melindungi", "Kosakata", "我们要保护动物。", "Wǒmen yào bǎohù dòngwù.", "Kita harus melindungi hewan."),
                        Word("w95_2", "环保", "huánbǎo", "Ramah lingkungan", "Kosakata", "骑自行车出门很环保。", "Qí zìxíngchē chūmén hěn huánbǎo.", "Naik sepeda saat keluar sangat ramah lingkungan."),
                        Word("w95_3", "节约", "jiéyuē", "Menghemat", "Kosakata", "骑自行车出门很环保。", "Qí zìxíngchē chūmén hěn huánbǎo.", "Naik sepeda saat keluar sangat ramah lingkungan.")
                    ),
                    exercises = bab95Stage1Part1Exercises,
                    exercisesPart1 = bab95Stage1Part1Exercises,
                    exercisesPart2 = bab95Stage1Part2Exercises
                ),
                Lesson(
                    id = "u95_l2",
                    title = "Menanam Tumbuhan & Bunga",
                    subtitle = "Kosakata 植物, 种, 鲜花",
                    grammarNote = "Latihan percakapan sehari-hari untuk 植物, 种, 鲜花.",
                    newWords = listOf(
                        Word("w95_4", "植物", "zhíwù", "Tumbuhan / tanaman", "Kosakata", "奶奶喜欢种花。", "Nǎinai xǐhuan zhòng huā.", "Nenek suka menanam bunga."),
                        Word("w95_5", "种", "zhòng", "Menanam", "Kosakata", "公园里有很多绿色植物。", "Gōngyuán lǐ yǒu hěnduō lǜsè zhíwù.", "Di dalam taman ada banyak tumbuhan hijau."),
                        Word("w95_6", "鲜花", "xiānhuā", "Bunga segar", "Kosakata", "公园里有很多绿色植物。", "Gōngyuán lǐ yǒu hěnduō lǜsè zhíwù.", "Di dalam taman ada banyak tumbuhan hijau.")
                    ),
                    exercises = bab95Stage2Part1Exercises,
                    exercisesPart1 = bab95Stage2Part1Exercises,
                    exercisesPart2 = bab95Stage2Part2Exercises
                ),
                Lesson(
                    id = "u95_l3",
                    title = "Hutan, Daun & Daun Teh",
                    subtitle = "Kosakata 树林, 叶子, 茶叶",
                    grammarNote = "Latihan percakapan sehari-hari untuk 树林, 叶子, 茶叶.",
                    newWords = listOf(
                        Word("w95_7", "树林", "shùlín", "Hutan / rimba", "Kosakata", "秋天叶子变黄了。", "Qiūtiān yèzi biàn huáng le.", "Di musim gugur daun berubah menjadi kuning."),
                        Word("w95_8", "叶子", "yèzi", "Daun", "Kosakata", "小树林里空气很新鲜。", "Xiǎo shùlín lǐ kōngqì hěn xīnxiān.", "Di dalam hutan kecil udaranya sangat segar."),
                        Word("w95_9", "茶叶", "cháyè", "Daun teh", "Kosakata", "小树林里空气很新鲜。", "Xiǎo shùlín lǐ kōngqì hěn xīnxiān.", "Di dalam hutan kecil udaranya sangat segar.")
                    ),
                    exercises = bab95Stage3Part1Exercises,
                    exercisesPart1 = bab95Stage3Part1Exercises,
                    exercisesPart2 = bab95Stage3Part2Exercises
                ),
                Lesson(
                    id = "u95_l4",
                    title = "Harimau, Beruang & Makanan",
                    subtitle = "Kosakata 老虎, 熊, 食物",
                    grammarNote = "Latihan percakapan sehari-hari untuk 老虎, 熊, 食物.",
                    newWords = listOf(
                        Word("w95_10", "老虎", "lǎohǔ", "Harimau", "Kosakata", "动物园里有老虎。", "Dòngwùyuán lǐ yǒu lǎohǔ.", "Di kebun binatang ada harimau."),
                        Word("w95_11", "熊", "xióng", "Beruang", "Kosakata", "动物都需要足够的食物。", "Dòngwù dōu xūyào zúgòu de shíwù.", "Semua hewan membutuhkan makanan yang cukup."),
                        Word("w95_12", "食物", "shíwù", "Makanan", "Kosakata", "动物都需要足够的食物。", "Dòngwù dōu xūyào zúgòu de shíwù.", "Semua hewan membutuhkan makanan yang cukup.")
                    ),
                    exercises = bab95Stage4Part1Exercises,
                    exercisesPart1 = bab95Stage4Part1Exercises,
                    exercisesPart2 = bab95Stage4Part2Exercises
                ),
                Lesson(
                    id = "u95_l5",
                    title = "Kebersihan, Berbaring & Peringatan",
                    subtitle = "Kosakata 卫生, 躺, 千万",
                    grammarNote = "Latihan percakapan sehari-hari untuk 卫生, 躺, 千万.",
                    newWords = listOf(
                        Word("w95_13", "卫生", "wèishēng", "Kebersihan / sanitasi", "Kosakata", "我们要注意卫生。", "Wǒmen yào zhùyì wèishēng.", "Kita harus memperhatikan kebersihan."),
                        Word("w95_14", "躺", "tǎng", "Berbaring", "Kosakata", "千万别忘记带手机！", "Qiānwàn bié wàngjì dài shǒujī!", "Jangan sekali-kali lupa membawa ponsel!"),
                        Word("w95_15", "千万", "qiānwàn", "Jangan sekali-kali / pastikan", "Kosakata", "千万别忘记带手机！", "Qiānwàn bié wàngjì dài shǒujī!", "Jangan sekali-kali lupa membawa ponsel!")
                    ),
                    exercises = bab95Stage5Part1Exercises,
                    exercisesPart1 = bab95Stage5Part1Exercises,
                    exercisesPart2 = bab95Stage5Part2Exercises
                ),
                Lesson(
                    id = "u95_l6",
                    title = "Kehidupan, Seumur Hidup & Usia",
                    subtitle = "Kosakata 生, 一生, 年龄",
                    grammarNote = "Latihan percakapan sehari-hari untuk 生, 一生, 年龄.",
                    newWords = listOf(
                        Word("w95_16", "生", "shēng", "Melahirkan / tumbuh", "Kosakata", "他们两个年龄一样。", "Tāmen liǎngge niánlíng yíyàng.", "Usia mereka berdua sama."),
                        Word("w95_17", "一生", "yìshēng", "Seumur hidup", "Kosakata", "爷爷一生都很爱学习。", "Yéye yìshēng dōu hěn ài xuéxí.", "Kakek seumur hidup sangat suka belajar."),
                        Word("w95_18", "年龄", "niánlíng", "Usia / umur", "Kosakata", "爷爷一生都很爱学习。", "Yéye yìshēng dōu hěn ài xuéxí.", "Kakek seumur hidup sangat suka belajar.")
                    ),
                    exercises = bab95Stage6Part1Exercises,
                    exercisesPart1 = bab95Stage6Part1Exercises,
                    exercisesPart2 = bab95Stage6Part2Exercises
                ),
                Lesson(
                    id = "u95_l7",
                    title = "Perkiraan & Rasa Terharu",
                    subtitle = "Kosakata 大约, 感动",
                    grammarNote = "Latihan percakapan sehari-hari untuk 大约, 感动.",
                    newWords = listOf(
                        Word("w95_19", "大约", "dàyuē", "Kira-kira / sekitar", "Kosakata", "我们大约八点见。", "Wǒmen dàyuē bā diǎn jiàn.", "Kita bertemu kira-kira pukul delapan."),
                        Word("w95_20", "感动", "gǎndòng", "Terharu / menyentuh", "Kosakata", "走路大约需要十分钟。", "Zǒulù dàyuē xūyào shí fēnzhōng.", "Jalan kaki kira-kira membutuhkan sepuluh menit.")
                    ),
                    exercises = bab95Stage7Part1Exercises,
                    exercisesPart1 = bab95Stage7Part1Exercises,
                    exercisesPart2 = bab95Stage7Part2Exercises
                )
            )
        ),

        // BAB 96: Hukum, Aturan & Ketertiban Umum (法律法规、制度规范与秩序)
        UnitCourse(
            id = "unit_96",
            unitNumber = 96,
            title = "Hukum, Aturan & Ketertiban Umum",
            subtitle = "Undang-undang, hak dan kewajiban warga, keadilan, ketertiban, kontrak, dan kepatuhan aturan",
            bannerTitle = "Hukum & Ketertiban",
            emoji = "⚖️",
            level = "Level 96 (HSK 4)",
            story = stories.getOrElse(95) { stories.first() },
            nodes = listOf(
                PathNode("u96_n1", "Hukum & Peraturan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u96_l1"),
                PathNode("u96_n2", "Izin & Larangan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u96_l2"),
                PathNode("u96_n3", "Ketepatan & Keteraturan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u96_l3"),
                PathNode("u96_n4", "Waktu & Momen Tepat", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u96_l4"),
                PathNode("u96_n5", "Kerja & Rutinitas Pagi", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u96_l5"),
                PathNode("u96_n6", "Jumlah & Kebersamaan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u96_l6"),
                PathNode("u96_n7", "Benda Tajam & Risiko", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u96_l7"),
                PathNode("u96_n8", "Kuis Cerita Bab 96", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u96_l1"),
                PathNode("u96_n9", "Review & Checkpoint Bab 96", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u96_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u96_l1",
                    title = "Hukum & Peraturan",
                    subtitle = "Kosakata 法, 法律, 正式",
                    grammarNote = "Latihan percakapan sehari-hari untuk 法, 法律, 正式.",
                    newWords = listOf(
                        Word("w96_1", "法", "fǎ", "Hukum / undang-undang", "Kosakata", "他学法律。", "Tā xué fǎlǜ.", "Dia belajar ilmu hukum."),
                        Word("w96_2", "法律", "fǎlǜ", "Hukum / peraturan", "Kosakata", "我们都要懂法。", "Wǒmen dōu yào dǒng fǎ.", "Kita semua harus memahami hukum."),
                        Word("w96_3", "正式", "zhèngshì", "Resmi / formal", "Kosakata", "我们都要懂法。", "Wǒmen dōu yào dǒng fǎ.", "Kita semua harus memahami hukum.")
                    ),
                    exercises = bab96Stage1Part1Exercises,
                    exercisesPart1 = bab96Stage1Part1Exercises,
                    exercisesPart2 = bab96Stage1Part2Exercises
                ),
                Lesson(
                    id = "u96_l2",
                    title = "Izin & Larangan",
                    subtitle = "Kosakata 禁止, 允许, 交警",
                    grammarNote = "Latihan percakapan sehari-hari untuk 禁止, 允许, 交警.",
                    newWords = listOf(
                        Word("w96_4", "禁止", "jìnzhǐ", "Melarang", "Kosakata", "这里禁止停车。", "Zhèlǐ jìnzhǐ tíngchē.", "Di sini dilarang parkir."),
                        Word("w96_5", "允许", "yǔnxǔ", "Mengizinkan", "Kosakata", "妈妈不允许我晚归。", "Māma bù yǔnxǔ wǒ wǎnguī.", "Ibu tidak mengizinkanku pulang larut."),
                        Word("w96_6", "交警", "jiāojǐng", "Polisi lalu lintas", "Kosakata", "妈妈不允许我晚归。", "Māma bù yǔnxǔ wǒ wǎnguī.", "Ibu tidak mengizinkanku pulang larut.")
                    ),
                    exercises = bab96Stage2Part1Exercises,
                    exercisesPart1 = bab96Stage2Part1Exercises,
                    exercisesPart2 = bab96Stage2Part2Exercises
                ),
                Lesson(
                    id = "u96_l3",
                    title = "Ketepatan & Keteraturan",
                    subtitle = "Kosakata 正确, 正常, 顺序",
                    grammarNote = "Latihan percakapan sehari-hari untuk 正确, 正常, 顺序.",
                    newWords = listOf(
                        Word("w96_7", "正确", "zhèngquè", "Benar / tepat", "Kosakata", "你说得正确。", "Nǐ shuō de zhèngquè.", "Yang kamu katakan benar."),
                        Word("w96_8", "正常", "zhèngcháng", "Normal / teratur", "Kosakata", "请大家看顺序坐下。", "Qǐng dàjiā kàn shùnxù zuòxià.", "Silakan semuanya duduk sesuai urutan."),
                        Word("w96_9", "顺序", "shùnxù", "Urutan / antrean", "Kosakata", "请大家看顺序坐下。", "Qǐng dàjiā kàn shùnxù zuòxià.", "Silakan semuanya duduk sesuai urutan.")
                    ),
                    exercises = bab96Stage3Part1Exercises,
                    exercisesPart1 = bab96Stage3Part1Exercises,
                    exercisesPart2 = bab96Stage3Part2Exercises
                ),
                Lesson(
                    id = "u96_l4",
                    title = "Waktu & Momen Tepat",
                    subtitle = "Kosakata 正好, 世纪, 左右",
                    grammarNote = "Latihan percakapan sehari-hari untuk 正好, 世纪, 左右.",
                    newWords = listOf(
                        Word("w96_10", "正好", "zhènghǎo", "Kebetulan / tepat sekali", "Kosakata", "你来得正好！", "Nǐ lái de zhènghǎo!", "Kamu datang tepat sekali!"),
                        Word("w96_11", "世纪", "shìjì", "Abad", "Kosakata", "现在是二十一世纪了。", "Xiànzài shì èrshíyī shìjì le.", "Sekarang sudah abad ke-21."),
                        Word("w96_12", "左右", "zuǒyòu", "Sekitar / kiri-kanan", "Kosakata", "现在是二十一世纪了。", "Xiànzài shì èrshíyī shìjì le.", "Sekarang sudah abad ke-21.")
                    ),
                    exercises = bab96Stage4Part1Exercises,
                    exercisesPart1 = bab96Stage4Part1Exercises,
                    exercisesPart2 = bab96Stage4Part2Exercises
                ),
                Lesson(
                    id = "u96_l5",
                    title = "Kerja & Rutinitas Pagi",
                    subtitle = "Kosakata 办公, 早餐, 剩",
                    grammarNote = "Latihan percakapan sehari-hari untuk 办公, 早餐, 剩.",
                    newWords = listOf(
                        Word("w96_13", "办公", "bàngōng", "Bekerja di kantor", "Kosakata", "爸爸在家办公。", "Bàba zài jiā bàngōng.", "Ayah bekerja dari rumah."),
                        Word("w96_14", "早餐", "zǎocān", "Sarapan", "Kosakata", "桌子上只剩一个苹果。", "Zhuōzi shàng zhǐ shèng yígè píngguǒ.", "Di atas meja hanya tersisa satu buah apel."),
                        Word("w96_15", "剩", "shèng", "Tersisa", "Kosakata", "桌子上只剩一个苹果。", "Zhuōzi shàng zhǐ shèng yígè píngguǒ.", "Di atas meja hanya tersisa satu buah apel.")
                    ),
                    exercises = bab96Stage5Part1Exercises,
                    exercisesPart1 = bab96Stage5Part1Exercises,
                    exercisesPart2 = bab96Stage5Part2Exercises
                ),
                Lesson(
                    id = "u96_l6",
                    title = "Jumlah & Kebersamaan",
                    subtitle = "Kosakata 许多, 俩, 儿童",
                    grammarNote = "Latihan percakapan sehari-hari untuk 许多, 俩, 儿童.",
                    newWords = listOf(
                        Word("w96_16", "许多", "xǔduō", "Banyak sekali", "Kosakata", "这里有许多人。", "Zhèlǐ yǒu xǔduō rén.", "Di sini ada banyak sekali orang."),
                        Word("w96_17", "俩", "liǎ", "Berdua / keduanya", "Kosakata", "公园里有许多儿童。", "Gōngyuán lǐ yǒu xǔduō értóng.", "Di dalam taman ada banyak sekali anak-anak."),
                        Word("w96_18", "儿童", "értóng", "Anak-anak", "Kosakata", "公园里有许多儿童。", "Gōngyuán lǐ yǒu xǔduō értóng.", "Di dalam taman ada banyak sekali anak-anak.")
                    ),
                    exercises = bab96Stage6Part1Exercises,
                    exercisesPart1 = bab96Stage6Part1Exercises,
                    exercisesPart2 = bab96Stage6Part2Exercises
                ),
                Lesson(
                    id = "u96_l7",
                    title = "Benda Tajam & Risiko",
                    subtitle = "Kosakata 刀, 死",
                    grammarNote = "Latihan percakapan sehari-hari untuk 刀, 死.",
                    newWords = listOf(
                        Word("w96_19", "刀", "dāo", "Pisau / benda tajam", "Kosakata", "这把刀很快。", "Zhè bǎ dāo hěn kuài.", "Pisau ini sangat tajam."),
                        Word("w96_20", "死", "sǐ", "Mati / sangat (ekstrem)", "Kosakata", "用刀的时候要小心。", "Yòng dāo de shíhou yào xiǎoxīn.", "Saat menggunakan pisau harus berhati-hati.")
                    ),
                    exercises = bab96Stage7Part1Exercises,
                    exercisesPart1 = bab96Stage7Part1Exercises,
                    exercisesPart2 = bab96Stage7Part2Exercises
                )
            )
        ),

        // BAB 97: Isu Sosial, Kesejahteraan & Komunitas (社会民生、公益福利与社区)
        UnitCourse(
            id = "unit_97",
            unitNumber = 97,
            title = "Isu Sosial, Kesejahteraan & Komunitas",
            subtitle = "Kehidupan bermasyarakat, kepedulian sosial, sukarelawan, generasi, demografi, dan kesejahteraan publik",
            bannerTitle = "Sosial & Komunitas",
            emoji = "🤝",
            level = "Level 97 (HSK 4)",
            story = stories.getOrElse(96) { stories.first() },
            nodes = listOf(
                PathNode("u97_n1", "Masyarakat & Lingkungan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u97_l1"),
                PathNode("u97_n2", "Kelompok Usia Masyarakat", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u97_l2"),
                PathNode("u97_n3", "Gender & Identitas", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u97_l3"),
                PathNode("u97_n4", "Jumlah & Kebersamaan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u97_l4"),
                PathNode("u97_n5", "Kebiasaan & Waktu", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u97_l5"),
                PathNode("u97_n6", "Sikap & Interaksi Sosial", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u97_l6"),
                PathNode("u97_n7", "Kenyamanan & Cuaca", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u97_l7"),
                PathNode("u97_n8", "Kuis Cerita Bab 97", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u97_l1"),
                PathNode("u97_n9", "Review & Checkpoint Bab 97", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u97_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u97_l1",
                    title = "Masyarakat & Lingkungan",
                    subtitle = "Kosakata 社会, 公共, 周围",
                    grammarNote = "Latihan percakapan sehari-hari untuk 社会, 公共, 周围.",
                    newWords = listOf(
                        Word("w97_1", "社会", "shèhuì", "Masyarakat / sosial", "Kosakata", "我坐公共汽车。", "Wǒ zuò gōnggòng qìchē.", "Aku naik bus umum."),
                        Word("w97_2", "公共", "gōnggòng", "Umum / publik", "Kosakata", "现在社会变化真快。", "Xiànzài shèhuì biànhuà zhēn kuài.", "Perubahan masyarakat sekarang sungguh cepat."),
                        Word("w97_3", "周围", "zhōuwéi", "Sekitar / sekeliling", "Kosakata", "现在社会变化真快。", "Xiànzài shèhuì biànhuà zhēn kuài.", "Perubahan masyarakat sekarang sungguh cepat.")
                    ),
                    exercises = bab97Stage1Part1Exercises,
                    exercisesPart1 = bab97Stage1Part1Exercises,
                    exercisesPart2 = bab97Stage1Part2Exercises
                ),
                Lesson(
                    id = "u97_l2",
                    title = "Kelompok Usia Masyarakat",
                    subtitle = "Kosakata 少年, 青年, 老年",
                    grammarNote = "Latihan percakapan sehari-hari untuk 少年, 青年, 老年.",
                    newWords = listOf(
                        Word("w97_4", "少年", "shàonián", "Remaja", "Kosakata", "他是优秀青年。", "Tā shì yōuxiù qīngnián.", "Dia adalah pemuda yang unggul."),
                        Word("w97_5", "青年", "qīngnián", "Pemuda / kaum muda", "Kosakata", "少年时期要好好学习。", "Shàonián shíqī yào hǎohǎo xuéxí.", "Masa remaja harus belajar dengan sungguh-sungguh."),
                        Word("w97_6", "老年", "lǎonián", "Lansia / usia lanjut", "Kosakata", "少年时期要好好学习。", "Shàonián shíqī yào hǎohǎo xuéxí.", "Masa remaja harus belajar dengan sungguh-sungguh.")
                    ),
                    exercises = bab97Stage2Part1Exercises,
                    exercisesPart1 = bab97Stage2Part1Exercises,
                    exercisesPart2 = bab97Stage2Part2Exercises
                ),
                Lesson(
                    id = "u97_l3",
                    title = "Gender & Identitas",
                    subtitle = "Kosakata 性别, 男性, 女性",
                    grammarNote = "Latihan percakapan sehari-hari untuk 性别, 男性, 女性.",
                    newWords = listOf(
                        Word("w97_7", "性别", "xìngbié", "Jenis kelamin", "Kosakata", "请写你的性别。", "Qǐng xiě nǐde xìngbié.", "Silakan tulis jenis kelaminmu."),
                        Word("w97_8", "男性", "nánxìng", "Pria / laki-laki", "Kosakata", "这里男性和女性一样多。", "Zhèlǐ nánxìng hé nǚxìng yíyàng duō.", "Di sini jumlah pria dan wanita sama banyak."),
                        Word("w97_9", "女性", "nǚxìng", "Wanita / perempuan", "Kosakata", "这里男性和女性一样多。", "Zhèlǐ nánxìng hé nǚxìng yíyàng duō.", "Di sini jumlah pria dan wanita sama banyak.")
                    ),
                    exercises = bab97Stage3Part1Exercises,
                    exercisesPart1 = bab97Stage3Part1Exercises,
                    exercisesPart2 = bab97Stage3Part2Exercises
                ),
                Lesson(
                    id = "u97_l4",
                    title = "Jumlah & Kebersamaan",
                    subtitle = "Kosakata 人数, 共, 兄弟",
                    grammarNote = "Latihan percakapan sehari-hari untuk 人数, 共, 兄弟.",
                    newWords = listOf(
                        Word("w97_10", "人数", "rénshù", "Jumlah orang", "Kosakata", "我们班人数很多。", "Wǒmen bān rénshù hěnduō.", "Jumlah orang di kelas kami banyak."),
                        Word("w97_11", "共", "gòng", "Total / bersama", "Kosakata", "今天共来了二十个人。", "Jīntiān gòng lái le èrshí gèrén.", "Hari ini total ada dua puluh orang yang datang."),
                        Word("w97_12", "兄弟", "xiōngdì", "Saudara laki-laki", "Kosakata", "今天共来了二十个人。", "Jīntiān gòng lái le èrshí gèrén.", "Hari ini total ada dua puluh orang yang datang.")
                    ),
                    exercises = bab97Stage4Part1Exercises,
                    exercisesPart1 = bab97Stage4Part1Exercises,
                    exercisesPart2 = bab97Stage4Part2Exercises
                ),
                Lesson(
                    id = "u97_l5",
                    title = "Kebiasaan & Waktu",
                    subtitle = "Kosakata 平常, 老是, 年底",
                    grammarNote = "Latihan percakapan sehari-hari untuk 平常, 老是, 年底.",
                    newWords = listOf(
                        Word("w97_13", "平常", "píngcháng", "Biasa / biasanya", "Kosakata", "我平常很忙。", "Wǒ píngcháng hěn máng.", "Aku biasanya sangat sibuk."),
                        Word("w97_14", "老是", "lǎoshì", "Selalu / terus-menerus", "Kosakata", "年底我们公司会很忙。", "Niándǐ wǒmen gōngsī huì hěn máng.", "Akhir tahun perusahaan kami akan sangat sibuk."),
                        Word("w97_15", "年底", "niándǐ", "Akhir tahun", "Kosakata", "年底我们公司会很忙。", "Niándǐ wǒmen gōngsī huì hěn máng.", "Akhir tahun perusahaan kami akan sangat sibuk.")
                    ),
                    exercises = bab97Stage5Part1Exercises,
                    exercisesPart1 = bab97Stage5Part1Exercises,
                    exercisesPart2 = bab97Stage5Part2Exercises
                ),
                Lesson(
                    id = "u97_l6",
                    title = "Sikap & Interaksi Sosial",
                    subtitle = "Kosakata 抱歉, 幽默, 响",
                    grammarNote = "Latihan percakapan sehari-hari untuk 抱歉, 幽默, 响.",
                    newWords = listOf(
                        Word("w97_16", "抱歉", "bàoqiàn", "Mohon maaf", "Kosakata", "真抱歉，我晚了。", "Zhēn bàoqiàn, wǒ wǎn le.", "Sungguh maaf, aku terlambat."),
                        Word("w97_17", "幽默", "yōumò", "Humoris / jenaka", "Kosakata", "你的手机响了，快接吧。", "Nǐde shǒujī xiǎng le, kuài jiēba.", "Ponselmu berbunyi, cepat angkat."),
                        Word("w97_18", "响", "xiǎng", "Berbunyi / nyaring", "Kosakata", "你的手机响了，快接吧。", "Nǐde shǒujī xiǎng le, kuài jiēba.", "Ponselmu berbunyi, cepat angkat.")
                    ),
                    exercises = bab97Stage6Part1Exercises,
                    exercisesPart1 = bab97Stage6Part1Exercises,
                    exercisesPart2 = bab97Stage6Part2Exercises
                ),
                Lesson(
                    id = "u97_l7",
                    title = "Kenyamanan & Cuaca",
                    subtitle = "Kosakata 暖和, 脱",
                    grammarNote = "Latihan percakapan sehari-hari untuk 暖和, 脱.",
                    newWords = listOf(
                        Word("w97_19", "暖和", "nuǎnhuo", "Hangat", "Kosakata", "今天天气很暖和。", "Jīntiān tiānqì hěn nuǎnhuo.", "Cuaca hari ini sangat hangat."),
                        Word("w97_20", "脱", "tuō", "Melepas pakaian / sepatu", "Kosakata", "房间里很暖和，脱外套吧。", "Fángjiān lǐ hěn nuǎnhuo, tuō wàitàoba.", "Di dalam kamar sangat hangat, lepas jaketmu saja.")
                    ),
                    exercises = bab97Stage7Part1Exercises,
                    exercisesPart1 = bab97Stage7Part1Exercises,
                    exercisesPart2 = bab97Stage7Part2Exercises
                )
            )
        ),

        // BAB 98: Masalah, Risiko & Pemecahan Konflik (问题挑战、风险应对与解决)
        UnitCourse(
            id = "unit_98",
            unitNumber = 98,
            title = "Masalah, Risiko & Pemecahan Konflik",
            subtitle = "Identifikasi masalah, krisis, konflik, risiko, penanggulangan, kompromi, dan solusi konstruktif",
            bannerTitle = "Risiko & Solusi",
            emoji = "🛡️",
            level = "Level 98 (HSK 4)",
            story = stories.getOrElse(97) { stories.first() },
            nodes = listOf(
                PathNode("u98_n1", "Kesalahan & Salah Paham", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u98_l1"),
                PathNode("u98_n2", "Kesulitan & Masalah Rumit", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u98_l2"),
                PathNode("u98_n3", "Bahaya & Risiko Serius", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u98_l3"),
                PathNode("u98_n4", "Menghadapi & Menangani", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u98_l4"),
                PathNode("u98_n5", "Saling Membantu", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u98_l5"),
                PathNode("u98_n6", "Rutinitas Makan Harian", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u98_l6"),
                PathNode("u98_n7", "Rasa Lelah & Respons", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u98_l7"),
                PathNode("u98_n8", "Kuis Cerita Bab 98", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u98_l1"),
                PathNode("u98_n9", "Review & Checkpoint Bab 98", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u98_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u98_l1",
                    title = "Kesalahan & Salah Paham",
                    subtitle = "Kosakata 错误, 误会, 坏处",
                    grammarNote = "Latihan percakapan sehari-hari untuk 错误, 误会, 坏处.",
                    newWords = listOf(
                        Word("w98_1", "错误", "cuòwù", "Kesalahan / salah", "Kosakata", "这是我的错误。", "Zhè shì wǒde cuòwù.", "Ini adalah kesalahanku."),
                        Word("w98_2", "误会", "wùhuì", "Salah paham", "Kosakata", "晚睡对身体有很多坏处。", "Wǎnshuì duì shēntǐ yǒu hěnduō huàichù.", "Tidur larut punya banyak dampak buruk bagi tubuh."),
                        Word("w98_3", "坏处", "huàichù", "Kerugian / dampak buruk", "Kosakata", "晚睡对身体有很多坏处。", "Wǎnshuì duì shēntǐ yǒu hěnduō huàichù.", "Tidur larut punya banyak dampak buruk bagi tubuh.")
                    ),
                    exercises = bab98Stage1Part1Exercises,
                    exercisesPart1 = bab98Stage1Part1Exercises,
                    exercisesPart2 = bab98Stage1Part2Exercises
                ),
                Lesson(
                    id = "u98_l2",
                    title = "Kesulitan & Masalah Rumit",
                    subtitle = "Kosakata 困难, 复杂, 麻烦",
                    grammarNote = "Latihan percakapan sehari-hari untuk 困难, 复杂, 麻烦.",
                    newWords = listOf(
                        Word("w98_4", "困难", "kùnnan", "Kesulitan / sulit", "Kosakata", "这个问题很复杂。", "Zhège wèntí hěn fùzá.", "Masalah ini sangat rumit."),
                        Word("w98_5", "复杂", "fùzá", "Rumit / kompleks", "Kosakata", "有困难的时候找我。", "Yǒu kùnnan de shíhou zhǎo wǒ.", "Saat ada kesulitan, cari aku saja."),
                        Word("w98_6", "麻烦", "máfan", "Merepotkan / masalah", "Kosakata", "有困难的时候找我。", "Yǒu kùnnan de shíhou zhǎo wǒ.", "Saat ada kesulitan, cari aku saja.")
                    ),
                    exercises = bab98Stage2Part1Exercises,
                    exercisesPart1 = bab98Stage2Part1Exercises,
                    exercisesPart2 = bab98Stage2Part2Exercises
                ),
                Lesson(
                    id = "u98_l3",
                    title = "Bahaya & Risiko Serius",
                    subtitle = "Kosakata 危险, 严重, 可惜",
                    grammarNote = "Latihan percakapan sehari-hari untuk 危险, 严重, 可惜.",
                    newWords = listOf(
                        Word("w98_7", "危险", "wēixiǎn", "Bahaya / berbahaya", "Kosakata", "那里太危险了！", "Nàlǐ tài wēixiǎn le!", "Di sana terlalu berbahaya!"),
                        Word("w98_8", "严重", "yánzhòng", "Serius / parah", "Kosakata", "他的病很严重，需要休息。", "Tāde bìng hěn yánzhòng, xūyào xiūxi.", "Sakitnya cukup parah, perlu istirahat."),
                        Word("w98_9", "可惜", "kěxī", "Disayangkan", "Kosakata", "他的病很严重，需要休息。", "Tāde bìng hěn yánzhòng, xūyào xiūxi.", "Sakitnya cukup parah, perlu istirahat.")
                    ),
                    exercises = bab98Stage3Part1Exercises,
                    exercisesPart1 = bab98Stage3Part1Exercises,
                    exercisesPart2 = bab98Stage3Part2Exercises
                ),
                Lesson(
                    id = "u98_l4",
                    title = "Menghadapi & Menangani",
                    subtitle = "Kosakata 面对, 弄, 此次",
                    grammarNote = "Latihan percakapan sehari-hari untuk 面对, 弄, 此次.",
                    newWords = listOf(
                        Word("w98_10", "面对", "miànduì", "Menghadapi", "Kosakata", "我弄好了。", "Wǒ nòng hǎo le.", "Aku sudah membereskannya."),
                        Word("w98_11", "弄", "nòng", "Menangani / membuat", "Kosakata", "我们要勇敢面对困难。", "Wǒmen yào yǒnggǎn miànduì kùnnan.", "Kita harus berani menghadapi kesulitan."),
                        Word("w98_12", "此次", "cǐcì", "Kali ini", "Kosakata", "我们要勇敢面对困难。", "Wǒmen yào yǒnggǎn miànduì kùnnan.", "Kita harus berani menghadapi kesulitan.")
                    ),
                    exercises = bab98Stage4Part1Exercises,
                    exercisesPart1 = bab98Stage4Part1Exercises,
                    exercisesPart2 = bab98Stage4Part2Exercises
                ),
                Lesson(
                    id = "u98_l5",
                    title = "Saling Membantu",
                    subtitle = "Kosakata 互相, 相互, 将来",
                    grammarNote = "Latihan percakapan sehari-hari untuk 互相, 相互, 将来.",
                    newWords = listOf(
                        Word("w98_13", "互相", "hùxiāng", "Saling / satu sama lain", "Kosakata", "我们应该互相帮助。", "Wǒmen yīnggāi hùxiāng bāngzhù.", "Kita seharusnya saling membantu."),
                        Word("w98_14", "相互", "xiānghù", "Saling / timbal balik", "Kosakata", "好朋友之间要相互理解。", "Hǎo péngyou zhījiān yào xiānghù lǐjiě.", "Antara teman baik harus saling memahami."),
                        Word("w98_15", "将来", "jiānglái", "Masa depan", "Kosakata", "好朋友之间要相互理解。", "Hǎo péngyou zhījiān yào xiānghù lǐjiě.", "Antara teman baik harus saling memahami.")
                    ),
                    exercises = bab98Stage5Part1Exercises,
                    exercisesPart1 = bab98Stage5Part1Exercises,
                    exercisesPart2 = bab98Stage5Part2Exercises
                ),
                Lesson(
                    id = "u98_l6",
                    title = "Rutinitas Makan Harian",
                    subtitle = "Kosakata 早晨, 午餐, 晚餐",
                    grammarNote = "Latihan percakapan sehari-hari untuk 早晨, 午餐, 晚餐.",
                    newWords = listOf(
                        Word("w98_16", "早晨", "zǎochen", "Pagi hari", "Kosakata", "早晨空气很好。", "Zǎochen kōngqì hěn hǎo.", "Udara pagi hari sangat segar."),
                        Word("w98_17", "午餐", "wǔcān", "Makan siang", "Kosakata", "今天晚餐妈妈做了鱼。", "Jīntiān wǎncān māma zuò le yú.", "Untuk makan malam hari ini ibu memasak ikan."),
                        Word("w98_18", "晚餐", "wǎncān", "Makan malam", "Kosakata", "今天晚餐妈妈做了鱼。", "Jīntiān wǎncān māma zuò le yú.", "Untuk makan malam hari ini ibu memasak ikan.")
                    ),
                    exercises = bab98Stage6Part1Exercises,
                    exercisesPart1 = bab98Stage6Part1Exercises,
                    exercisesPart2 = bab98Stage6Part2Exercises
                ),
                Lesson(
                    id = "u98_l7",
                    title = "Rasa Lelah & Respons",
                    subtitle = "Kosakata 困, 嗯",
                    grammarNote = "Latihan percakapan sehari-hari untuk 困, 嗯.",
                    newWords = listOf(
                        Word("w98_19", "困", "kùn", "Mengantuk / terjebak", "Kosakata", "我现在很困。", "Wǒ xiànzài hěn kùn.", "Aku sekarang sangat mengantuk."),
                        Word("w98_20", "嗯", "ǹg", "Hmm / ya", "Kosakata", "昨晚睡晚了，今天真困。", "Zuówǎn shuì wǎn le, jīntiān zhēnkùn.", "Semalam tidur larut, hari ini sungguh mengantuk.")
                    ),
                    exercises = bab98Stage7Part1Exercises,
                    exercisesPart1 = bab98Stage7Part1Exercises,
                    exercisesPart2 = bab98Stage7Part2Exercises
                )
            )
        ),

        // BAB 99: Perubahan, Tren & Dinamika Zaman (时代变迁、趋势发展与改革)
        UnitCourse(
            id = "unit_99",
            unitNumber = 99,
            title = "Perubahan, Tren & Dinamika Zaman",
            subtitle = "Transformasi sosial, inovasi zaman, tren masa depan, reformasi, dan adaptasi perubahan",
            bannerTitle = "Tren & Transformasi",
            emoji = "🚀",
            level = "Level 99 (HSK 4)",
            story = stories.getOrElse(98) { stories.first() },
            nodes = listOf(
                PathNode("u99_n1", "Perubahan & Pergeseran", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u99_l1"),
                PathNode("u99_n2", "Kemunculan & Kelanjutan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u99_l2"),
                PathNode("u99_n3", "Momen & Rentang Waktu", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u99_l3"),
                PathNode("u99_n4", "Periode & Urutan Waktu", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u99_l4"),
                PathNode("u99_n5", "Kecukupan & Keterbatasan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u99_l5"),
                PathNode("u99_n6", "Skala & Penekanan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u99_l6"),
                PathNode("u99_n7", "Rujukan & Buah Segar", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u99_l7"),
                PathNode("u99_n8", "Kuis Cerita Bab 99", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u99_l1"),
                PathNode("u99_n9", "Review & Checkpoint Bab 99", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u99_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u99_l1",
                    title = "Perubahan & Pergeseran",
                    subtitle = "Kosakata 改, 改变, 转",
                    grammarNote = "Latihan percakapan sehari-hari untuk 改, 改变, 转.",
                    newWords = listOf(
                        Word("w99_1", "改", "gǎi", "Mengubah / merevisi", "Kosakata", "请改一下时间。", "Qǐng gǎi yíxià shíjiān.", "Tolong ubah waktunya sebentar."),
                        Word("w99_2", "改变", "gǎibiàn", "Berubah / mengubah", "Kosakata", "这个城市改变了很多。", "Zhège chéngshì gǎibiàn le hěnduō.", "Kota ini telah berubah sangat banyak."),
                        Word("w99_3", "转", "zhuǎn", "Berbelok / beralih", "Kosakata", "这个城市改变了很多。", "Zhège chéngshì gǎibiàn le hěnduō.", "Kota ini telah berubah sangat banyak.")
                    ),
                    exercises = bab99Stage1Part1Exercises,
                    exercisesPart1 = bab99Stage1Part1Exercises,
                    exercisesPart2 = bab99Stage1Part2Exercises
                ),
                Lesson(
                    id = "u99_l2",
                    title = "Kemunculan & Kelanjutan",
                    subtitle = "Kosakata 出现, 继续, 再次",
                    grammarNote = "Latihan percakapan sehari-hari untuk 出现, 继续, 再次.",
                    newWords = listOf(
                        Word("w99_4", "出现", "chūxiàn", "Muncul", "Kosakata", "前面出现了问题。", "Qiánmiàn chūxiàn le wèntí.", "Di depan muncul sebuah masalah."),
                        Word("w99_5", "继续", "jìxù", "Melanjutkan", "Kosakata", "谢谢大家再次来参加活动。", "Xièxie dàjiā zàicì lái cānjiā huódòng.", "Terima kasih semuanya telah datang lagi ke acara ini."),
                        Word("w99_6", "再次", "zàicì", "Sekali lagi", "Kosakata", "谢谢大家再次来参加活动。", "Xièxie dàjiā zàicì lái cānjiā huódòng.", "Terima kasih semuanya telah datang lagi ke acara ini.")
                    ),
                    exercises = bab99Stage2Part1Exercises,
                    exercisesPart1 = bab99Stage2Part1Exercises,
                    exercisesPart2 = bab99Stage2Part2Exercises
                ),
                Lesson(
                    id = "u99_l3",
                    title = "Momen & Rentang Waktu",
                    subtitle = "Kosakata 当, 当时, 之后",
                    grammarNote = "Latihan percakapan sehari-hari untuk 当, 当时, 之后.",
                    newWords = listOf(
                        Word("w99_7", "当", "dāng", "Saat / menjadi", "Kosakata", "他想当老师。", "Tā xiǎng dāng lǎoshī.", "Dia ingin menjadi guru."),
                        Word("w99_8", "当时", "dāngshí", "Pada saat itu", "Kosakata", "下课之后我去买水果。", "Xiàkè zhīhòu wǒ qù mǎi shuǐguǒ.", "Setelah pulang kelas aku pergi membeli buah."),
                        Word("w99_9", "之后", "zhīhòu", "Setelah itu", "Kosakata", "下课之后我去买水果。", "Xiàkè zhīhòu wǒ qù mǎi shuǐguǒ.", "Setelah pulang kelas aku pergi membeli buah.")
                    ),
                    exercises = bab99Stage3Part1Exercises,
                    exercisesPart1 = bab99Stage3Part1Exercises,
                    exercisesPart2 = bab99Stage3Part2Exercises
                ),
                Lesson(
                    id = "u99_l4",
                    title = "Periode & Urutan Waktu",
                    subtitle = "Kosakata 月份, 前后, 从来",
                    grammarNote = "Latihan percakapan sehari-hari untuk 月份, 前后, 从来.",
                    newWords = listOf(
                        Word("w99_10", "月份", "yuèfèn", "Bulan", "Kosakata", "他从来不迟到。", "Tā cónglái bù chídào.", "Dia sejak dulu tidak pernah terlambat."),
                        Word("w99_11", "前后", "qiánhòu", "Sebelum & sesudah / sekitar", "Kosakata", "你最喜欢哪个月份？", "Nǐ zuì xǐhuan nǎge yuèfèn?", "Bulan apa yang paling kamu suka?"),
                        Word("w99_12", "从来", "cónglái", "Sejak dulu / selalu", "Kosakata", "你最喜欢哪个月份？", "Nǐ zuì xǐhuan nǎge yuèfèn?", "Bulan apa yang paling kamu suka?")
                    ),
                    exercises = bab99Stage4Part1Exercises,
                    exercisesPart1 = bab99Stage4Part1Exercises,
                    exercisesPart2 = bab99Stage4Part2Exercises
                ),
                Lesson(
                    id = "u99_l5",
                    title = "Kecukupan & Keterbatasan",
                    subtitle = "Kosakata 不够, 来不及, 存",
                    grammarNote = "Latihan percakapan sehari-hari untuk 不够, 来不及, 存.",
                    newWords = listOf(
                        Word("w99_13", "不够", "búgòu", "Tidak cukup", "Kosakata", "时间不够了。", "Shíjiān búgòu le.", "Waktunya sudah tidak cukup."),
                        Word("w99_14", "来不及", "láibují", "Tidak sempat / terlambat", "Kosakata", "我每个月都存一点钱。", "Wǒ měigèyuè dōu cún yìdiǎn qián.", "Setiap bulan aku menabung sedikit uang."),
                        Word("w99_15", "存", "cún", "Menyimpan / menabung", "Kosakata", "我每个月都存一点钱。", "Wǒ měigèyuè dōu cún yìdiǎn qián.", "Setiap bulan aku menabung sedikit uang.")
                    ),
                    exercises = bab99Stage5Part1Exercises,
                    exercisesPart1 = bab99Stage5Part1Exercises,
                    exercisesPart2 = bab99Stage5Part2Exercises
                ),
                Lesson(
                    id = "u99_l6",
                    title = "Skala & Penekanan",
                    subtitle = "Kosakata 更加, 多么, 各个",
                    grammarNote = "Latihan percakapan sehari-hari untuk 更加, 多么, 各个.",
                    newWords = listOf(
                        Word("w99_16", "更加", "gèngjiā", "Semakin / lebih", "Kosakata", "今天天气多么好！", "Jīntiān tiānqì duōme hǎo!", "Betapa cerahnya cuaca hari ini!"),
                        Word("w99_17", "多么", "duōme", "Betapa / sungguh", "Kosakata", "这里有各个国家的学生。", "Zhèlǐ yǒu gègè guójiā de xuésheng.", "Di sini ada siswa dari berbagai negara."),
                        Word("w99_18", "各个", "gègè", "Setiap / berbagai", "Kosakata", "这里有各个国家的学生。", "Zhèlǐ yǒu gègè guójiā de xuésheng.", "Di sini ada siswa dari berbagai negara.")
                    ),
                    exercises = bab99Stage6Part1Exercises,
                    exercisesPart1 = bab99Stage6Part1Exercises,
                    exercisesPart2 = bab99Stage6Part2Exercises
                ),
                Lesson(
                    id = "u99_l7",
                    title = "Rujukan & Buah Segar",
                    subtitle = "Kosakata 此, 葡萄",
                    grammarNote = "Latihan percakapan sehari-hari untuk 此, 葡萄.",
                    newWords = listOf(
                        Word("w99_19", "此", "cǐ", "Ini", "Kosakata", "这葡萄很甜。", "Zhè pútao hěn tián.", "Anggur ini sangat manis."),
                        Word("w99_20", "葡萄", "pútao", "Anggur", "Kosakata", "妈妈买了很多甜葡萄。", "Māma mǎi le hěnduō tián pútao.", "Ibu membeli banyak anggur manis.")
                    ),
                    exercises = bab99Stage7Part1Exercises,
                    exercisesPart1 = bab99Stage7Part1Exercises,
                    exercisesPart2 = bab99Stage7Part2Exercises
                )
            )
        ),

        // BAB 100: Perbandingan, Penilaian & Standar Mutu (比较衡量、评价标准与优劣)
        UnitCourse(
            id = "unit_100",
            unitNumber = 100,
            title = "Perbandingan, Penilaian & Standar Mutu",
            subtitle = "Evaluasi objektif, kelebihan dan kekurangan, kriteria penilaian, kemiripan, serta perbedaan",
            bannerTitle = "Evaluasi & Mutu",
            emoji = "📊",
            level = "Level 100 (HSK 4)",
            story = stories.getOrElse(99) { stories.first() },
            nodes = listOf(
                PathNode("u100_n1", "Kesamaan & Perbandingan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u100_l1"),
                PathNode("u100_n2", "Ciri Khas & Perbedaan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u100_l2"),
                PathNode("u100_n3", "Keunggulan & Kualitas", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u100_l3"),
                PathNode("u100_n4", "Ketepatan & Bobot", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u100_l4"),
                PathNode("u100_n5", "Urutan & Daftar", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u100_l5"),
                PathNode("u100_n6", "Waktu & Kesungguhan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u100_l6"),
                PathNode("u100_n7", "Tindakan & Tanaman", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u100_l7"),
                PathNode("u100_n8", "Kuis Cerita Bab 100", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u100_l1"),
                PathNode("u100_n9", "Review & Checkpoint Bab 100", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u100_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u100_l1",
                    title = "Kesamaan & Perbandingan",
                    subtitle = "Kosakata 相比, 相同, 同样",
                    grammarNote = "Latihan percakapan sehari-hari untuk 相比, 相同, 同样.",
                    newWords = listOf(
                        Word("w100_1", "相比", "xiāngbǐ", "Dibandingkan dengan", "Kosakata", "我们的想法相同。", "Wǒmende xiǎngfǎ xiāngtóng.", "Pemikiran kita sama."),
                        Word("w100_2", "相同", "xiāngtóng", "Sama / identik", "Kosakata", "和去年相比，今年更热。", "Hé qùnián xiāngbǐ, jīnnián gèng rè.", "Dibandingkan tahun lalu, tahun ini lebih panas."),
                        Word("w100_3", "同样", "tóngyàng", "Sama / serupa", "Kosakata", "和去年相比，今年更热。", "Hé qùnián xiāngbǐ, jīnnián gèng rè.", "Dibandingkan tahun lalu, tahun ini lebih panas.")
                    ),
                    exercises = bab100Stage1Part1Exercises,
                    exercisesPart1 = bab100Stage1Part1Exercises,
                    exercisesPart2 = bab100Stage1Part2Exercises
                ),
                Lesson(
                    id = "u100_l2",
                    title = "Ciri Khas & Perbedaan",
                    subtitle = "Kosakata 区别, 特点, 普通",
                    grammarNote = "Latihan percakapan sehari-hari untuk 区别, 特点, 普通.",
                    newWords = listOf(
                        Word("w100_4", "区别", "qūbié", "Perbedaan / membedakan", "Kosakata", "这是普通朋友。", "Zhè shì pǔtōng péngyou.", "Ini hanya teman biasa."),
                        Word("w100_5", "特点", "tèdiǎn", "Ciri khas / karakteristik", "Kosakata", "这两个词有什么区别？", "Zhèliǎnggè cí yǒu shénme qūbié?", "Apa perbedaan antara kedua kata ini?"),
                        Word("w100_6", "普通", "pǔtōng", "Biasa / umum", "Kosakata", "这两个词有什么区别？", "Zhèliǎnggè cí yǒu shénme qūbié?", "Apa perbedaan antara kedua kata ini?")
                    ),
                    exercises = bab100Stage2Part1Exercises,
                    exercisesPart1 = bab100Stage2Part1Exercises,
                    exercisesPart2 = bab100Stage2Part2Exercises
                ),
                Lesson(
                    id = "u100_l3",
                    title = "Keunggulan & Kualitas",
                    subtitle = "Kosakata 优点, 优秀, 值",
                    grammarNote = "Latihan percakapan sehari-hari untuk 优点, 优秀, 值.",
                    newWords = listOf(
                        Word("w100_7", "优点", "yōudiǎn", "Kelebihan / keunggulan", "Kosakata", "她是优秀学生。", "Tā shì yōuxiù xuésheng.", "Dia adalah siswa yang unggul."),
                        Word("w100_8", "优秀", "yōuxiù", "Unggul / luar biasa", "Kosakata", "每个人都有自己的优点。", "Měigèrén dōu yǒu zìjǐde yōudiǎn.", "Setiap orang memiliki kelebihannya masing-masing."),
                        Word("w100_9", "值", "zhí", "Bernilai / sepadan", "Kosakata", "每个人都有自己的优点。", "Měigèrén dōu yǒu zìjǐde yōudiǎn.", "Setiap orang memiliki kelebihannya masing-masing.")
                    ),
                    exercises = bab100Stage3Part1Exercises,
                    exercisesPart1 = bab100Stage3Part1Exercises,
                    exercisesPart2 = bab100Stage3Part2Exercises
                ),
                Lesson(
                    id = "u100_l4",
                    title = "Ketepatan & Bobot",
                    subtitle = "Kosakata 准, 重, 缺",
                    grammarNote = "Latihan percakapan sehari-hari untuk 准, 重, 缺.",
                    newWords = listOf(
                        Word("w100_10", "准", "zhǔn", "Akurat / tepat", "Kosakata", "这个箱子很重。", "Zhège xiāngzi hěn zhòng.", "Koper ini sangat berat."),
                        Word("w100_11", "重", "zhòng", "Berat / bobot", "Kosakata", "这里缺水，大家要节约。", "Zhèlǐ quē shuǐ, dàjiā yào jiéyuē.", "Di sini kekurangan air, semua harus berhemat."),
                        Word("w100_12", "缺", "quē", "Kekurangan", "Kosakata", "这里缺水，大家要节约。", "Zhèlǐ quē shuǐ, dàjiā yào jiéyuē.", "Di sini kekurangan air, semua harus berhemat.")
                    ),
                    exercises = bab100Stage4Part1Exercises,
                    exercisesPart1 = bab100Stage4Part1Exercises,
                    exercisesPart2 = bab100Stage4Part2Exercises
                ),
                Lesson(
                    id = "u100_l5",
                    title = "Urutan & Daftar",
                    subtitle = "Kosakata 其次, 另, 等",
                    grammarNote = "Latihan percakapan sehari-hari untuk 其次, 另, 等.",
                    newWords = listOf(
                        Word("w100_13", "其次", "qícì", "Kedua / berikutnya", "Kosakata", "我买了苹果等水果。", "Wǒ mǎile píngguǒ děng shuǐguǒ.", "Aku membeli apel dan buah-buahan lain."),
                        Word("w100_14", "另", "lìng", "Yang lain / terpisah", "Kosakata", "第一要安全，其次要快。", "Dìyī yào ānquán, qícì yào kuài.", "Pertama harus aman, kedua harus cepat."),
                        Word("w100_15", "等", "děng", "Dan lain-lain / menunggu", "Kosakata", "第一要安全，其次要快。", "Dìyī yào ānquán, qícì yào kuài.", "Pertama harus aman, kedua harus cepat.")
                    ),
                    exercises = bab100Stage5Part1Exercises,
                    exercisesPart1 = bab100Stage5Part1Exercises,
                    exercisesPart2 = bab100Stage5Part2Exercises
                ),
                Lesson(
                    id = "u100_l6",
                    title = "Waktu & Kesungguhan",
                    subtitle = "Kosakata 之前, 等到, 好好",
                    grammarNote = "Latihan percakapan sehari-hari untuk 之前, 等到, 好好.",
                    newWords = listOf(
                        Word("w100_16", "之前", "zhīqián", "Sebelumnya", "Kosakata", "你要好好休息。", "Nǐ yào hǎohǎo xiūxi.", "Kamu harus beristirahat dengan baik."),
                        Word("w100_17", "等到", "děngdào", "Sampai saatnya", "Kosakata", "等到周末我们一起去公园。", "Děngdào zhōumò wǒmen yìqǐ qù gōngyuán.", "Sampai akhir pekan nanti kita pergi ke taman bersama."),
                        Word("w100_18", "好好", "hǎohǎo", "Dengan saksama / baik-baik", "Kosakata", "等到周末我们一起去公园。", "Děngdào zhōumò wǒmen yìqǐ qù gōngyuán.", "Sampai akhir pekan nanti kita pergi ke taman bersama.")
                    ),
                    exercises = bab100Stage6Part1Exercises,
                    exercisesPart1 = bab100Stage6Part1Exercises,
                    exercisesPart2 = bab100Stage6Part2Exercises
                ),
                Lesson(
                    id = "u100_l7",
                    title = "Tindakan & Tanaman",
                    subtitle = "Kosakata 将, 棵",
                    grammarNote = "Latihan percakapan sehari-hari untuk 将, 棵.",
                    newWords = listOf(
                        Word("w100_19", "将", "jiāng", "Akan / dengan", "Kosakata", "那里有一棵树。", "Nàlǐ yǒu yì kē shù.", "Di sana ada sebatang pohon."),
                        Word("w100_20", "棵", "kē", "Satuan pohon / tanaman", "Kosakata", "学校门口有三棵大树。", "Xuéxiào ménkǒu yǒu sān kē dàshù.", "Di depan gerbang sekolah ada tiga pohon besar.")
                    ),
                    exercises = bab100Stage7Part1Exercises,
                    exercisesPart1 = bab100Stage7Part1Exercises,
                    exercisesPart2 = bab100Stage7Part2Exercises
                )
            )
        ),

        // BAB 101: Waktu, Durasi, Urutan & Momentum (时间节点、过程顺序与节奏)
        UnitCourse(
            id = "unit_101",
            unitNumber = 101,
            title = "Waktu, Durasi, Urutan & Momentum",
            subtitle = "Penanda waktu presisi, durasi, urutan kronologis, frekuensi, ketepatan waktu, dan momentum aksi",
            bannerTitle = "Waktu & Momentum",
            emoji = "⏱️",
            level = "Level 101 (HSK 4)",
            story = stories.getOrElse(100) { stories.first() },
            nodes = listOf(
                PathNode("u101_n1", "Ketepatan Waktu", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u101_l1"),
                PathNode("u101_n2", "Keterlambatan & Kesempatan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u101_l2"),
                PathNode("u101_n3", "Durasi & Malam Hari", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u101_l3"),
                PathNode("u101_n4", "Keberlanjutan & Keabadian", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u101_l4"),
                PathNode("u101_n5", "Pengulangan & Bersamaan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u101_l5"),
                PathNode("u101_n6", "Alasan & Kejutan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u101_l6"),
                PathNode("u101_n7", "Asal & Penghubung Klasik", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u101_l7"),
                PathNode("u101_n8", "Kuis Cerita Bab 101", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u101_l1"),
                PathNode("u101_n9", "Review & Checkpoint Bab 101", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u101_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u101_l1",
                    title = "Ketepatan Waktu",
                    subtitle = "Kosakata 按时, 准时, 提前",
                    grammarNote = "Latihan percakapan sehari-hari untuk 按时, 准时, 提前.",
                    newWords = listOf(
                        Word("w101_1", "按时", "ànshí", "Tepat waktu / sesuai jadwal", "Kosakata", "请按时吃药。", "Qǐng ànshí chī yào.", "Tolong minum obat tepat waktu."),
                        Word("w101_2", "准时", "zhǔnshí", "Tepat waktu", "Kosakata", "我提前十分钟到学校。", "Wǒ tíqián shí fēnzhōng dào xuéxiào.", "Aku tiba di sekolah sepuluh menit lebih awal."),
                        Word("w101_3", "提前", "tíqián", "Lebih awal / memajukan", "Kosakata", "我提前十分钟到学校。", "Wǒ tíqián shí fēnzhōng dào xuéxiào.", "Aku tiba di sekolah sepuluh menit lebih awal.")
                    ),
                    exercises = bab101Stage1Part1Exercises,
                    exercisesPart1 = bab101Stage1Part1Exercises,
                    exercisesPart2 = bab101Stage1Part2Exercises
                ),
                Lesson(
                    id = "u101_l2",
                    title = "Keterlambatan & Kesempatan",
                    subtitle = "Kosakata 迟, 来得及, 空",
                    grammarNote = "Latihan percakapan sehari-hari untuk 迟, 来得及, 空.",
                    newWords = listOf(
                        Word("w101_4", "迟", "chí", "Terlambat / tertunda", "Kosakata", "现在去还来得及。", "Xiànzài qù hái láidejí.", "Pergi sekarang masih sempat."),
                        Word("w101_5", "来得及", "láidejí", "Masih sempat", "Kosakata", "对不起，我来迟了。", "Duìbuqǐ, wǒ lái chí le.", "Maaf, aku datang terlambat."),
                        Word("w101_6", "空", "kòng", "Waktu luang / kosong", "Kosakata", "对不起，我来迟了。", "Duìbuqǐ, wǒ lái chí le.", "Maaf, aku datang terlambat.")
                    ),
                    exercises = bab101Stage2Part1Exercises,
                    exercisesPart1 = bab101Stage2Part1Exercises,
                    exercisesPart2 = bab101Stage2Part2Exercises
                ),
                Lesson(
                    id = "u101_l3",
                    title = "Durasi & Malam Hari",
                    subtitle = "Kosakata 秒, 夜, 暂时",
                    grammarNote = "Latihan percakapan sehari-hari untuk 秒, 夜, 暂时.",
                    newWords = listOf(
                        Word("w101_7", "秒", "miǎo", "Detik", "Kosakata", "请等我三十秒。", "Qǐng děng wǒ sānshí miǎo.", "Tolong tunggu aku tiga puluh detik."),
                        Word("w101_8", "夜", "yè", "Malam", "Kosakata", "我暂时住在朋友家。", "Wǒ zànshí zhù zài péngyou jiā.", "Untuk sementara aku tinggal di rumah teman."),
                        Word("w101_9", "暂时", "zànshí", "Sementara", "Kosakata", "我暂时住在朋友家。", "Wǒ zànshí zhù zài péngyou jiā.", "Untuk sementara aku tinggal di rumah teman.")
                    ),
                    exercises = bab101Stage3Part1Exercises,
                    exercisesPart1 = bab101Stage3Part1Exercises,
                    exercisesPart2 = bab101Stage3Part2Exercises
                ),
                Lesson(
                    id = "u101_l4",
                    title = "Keberlanjutan & Keabadian",
                    subtitle = "Kosakata 仍, 仍然, 永远",
                    grammarNote = "Latihan percakapan sehari-hari untuk 仍, 仍然, 永远.",
                    newWords = listOf(
                        Word("w101_10", "仍", "réng", "Masih / tetap", "Kosakata", "我永远记得你。", "Wǒ yǒngyuǎn jìde nǐ.", "Aku akan mengingatmu selamanya."),
                        Word("w101_11", "仍然", "réngrán", "Masih tetap", "Kosakata", "十点了，他仍在工作。", "Shídiǎn le, tā réng zài gōngzuò.", "Sudah pukul sepuluh, dia masih bekerja."),
                        Word("w101_12", "永远", "yǒngyuǎn", "Selamanya", "Kosakata", "十点了，他仍在工作。", "Shídiǎn le, tā réng zài gōngzuò.", "Sudah pukul sepuluh, dia masih bekerja.")
                    ),
                    exercises = bab101Stage4Part1Exercises,
                    exercisesPart1 = bab101Stage4Part1Exercises,
                    exercisesPart2 = bab101Stage4Part2Exercises
                ),
                Lesson(
                    id = "u101_l5",
                    title = "Pengulangan & Bersamaan",
                    subtitle = "Kosakata 重, 同时, 已",
                    grammarNote = "Latihan percakapan sehari-hari untuk 重, 同时, 已.",
                    newWords = listOf(
                        Word("w101_13", "重", "chóng", "Mengulangi / sekali lagi", "Kosakata", "请你重写一遍。", "Qǐng nǐ chóng xiě yíbiàn.", "Tolong kamu tulis ulang sekali lagi."),
                        Word("w101_14", "同时", "tóngshí", "Pada saat bersamaan", "Kosakata", "他们俩同时说出了答案。", "Tāmen liǎ tóngshí shuōchū le dá'àn.", "Mereka berdua mengucapkan jawaban bersamaan."),
                        Word("w101_15", "已", "yǐ", "Sudah / telah", "Kosakata", "他们俩同时说出了答案。", "Tāmen liǎ tóngshí shuōchū le dá'àn.", "Mereka berdua mengucapkan jawaban bersamaan.")
                    ),
                    exercises = bab101Stage5Part1Exercises,
                    exercisesPart1 = bab101Stage5Part1Exercises,
                    exercisesPart2 = bab101Stage5Part2Exercises
                ),
                Lesson(
                    id = "u101_l6",
                    title = "Alasan & Kejutan",
                    subtitle = "Kosakata 既然, 竟然, 再说",
                    grammarNote = "Latihan percakapan sehari-hari untuk 既然, 竟然, 再说.",
                    newWords = listOf(
                        Word("w101_16", "既然", "jìrán", "Karena sudah / mengingat", "Kosakata", "他竟然忘了！", "Tā jìngrán wàng le!", "Dia ternyata lupa!"),
                        Word("w101_17", "竟然", "jìngrán", "Ternyata / tak terduga", "Kosakata", "既然下雨，我们就不去。", "Jìrán xiàyǔ, wǒmen jiù bú qù.", "Karena hujan, kita tidak usah pergi."),
                        Word("w101_18", "再说", "zàishuō", "Lagi pula / bahas nanti", "Kosakata", "既然下雨，我们就不去。", "Jìrán xiàyǔ, wǒmen jiù bú qù.", "Karena hujan, kita tidak usah pergi.")
                    ),
                    exercises = bab101Stage6Part1Exercises,
                    exercisesPart1 = bab101Stage6Part1Exercises,
                    exercisesPart2 = bab101Stage6Part2Exercises
                ),
                Lesson(
                    id = "u101_l7",
                    title = "Asal & Penghubung Klasik",
                    subtitle = "Kosakata 自, 之",
                    grammarNote = "Latihan percakapan sehari-hari untuk 自, 之.",
                    newWords = listOf(
                        Word("w101_19", "自", "zì", "Sejak / dari", "Kosakata", "他来自北京。", "Tā lái zì Běijīng.", "Dia berasal dari Beijing."),
                        Word("w101_20", "之", "zhī", "Dari / partikel penghubung", "Kosakata", "这是最好的书之一。", "Zhè shì zuìhǎo de shū zhīyī.", "Ini adalah salah satu buku terbaik.")
                    ),
                    exercises = bab101Stage7Part1Exercises,
                    exercisesPart1 = bab101Stage7Part1Exercises,
                    exercisesPart2 = bab101Stage7Part2Exercises
                )
            )
        ),

        // BAB 102: Kuantitas, Satuan Penggolong & Proporsi (数量计量、量词搭配与比例)
        UnitCourse(
            id = "unit_102",
            unitNumber = 102,
            title = "Kuantitas, Satuan Penggolong & Proporsi",
            subtitle = "Kata penggolong HSK 4, satuan ukur, pecahan, persentase, estimasi jumlah, dan skala kuantitatif",
            bannerTitle = "Kuantitas & Satuan",
            emoji = "📏",
            level = "Level 102 (HSK 4)",
            story = stories.getOrElse(101) { stories.first() },
            nodes = listOf(
                PathNode("u102_n1", "Satuan Berat & Jarak", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u102_l1"),
                PathNode("u102_n2", "Satuan Karya & Musik", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u102_l2"),
                PathNode("u102_n3", "Satuan Acara & Perjalanan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u102_l3"),
                PathNode("u102_n4", "Satuan Porsi & Irisan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u102_l4"),
                PathNode("u102_n5", "Barisan & Susunan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u102_l5"),
                PathNode("u102_n6", "Hitungan & Perkiraan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u102_l6"),
                PathNode("u102_n7", "Kelipatan & Kecukupan", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u102_l7"),
                PathNode("u102_n8", "Kuis Cerita Bab 102", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u102_l1"),
                PathNode("u102_n9", "Review & Checkpoint Bab 102", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u102_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u102_l1",
                    title = "Satuan Berat & Jarak",
                    subtitle = "Kosakata 克, 千克, 公里",
                    grammarNote = "Latihan percakapan sehari-hari untuk 克, 千克, 公里.",
                    newWords = listOf(
                        Word("w102_1", "克", "kè", "Gram", "Kosakata", "我跑了三公里。", "Wǒ pǎo le sān gōnglǐ.", "Aku berlari tiga kilometer."),
                        Word("w102_2", "千克", "qiānkè", "Kilogram", "Kosakata", "请买两百克绿茶。", "Qǐng mǎi liǎngbǎi kè lǜ chá.", "Tolong beli dua ratus gram teh hijau."),
                        Word("w102_3", "公里", "gōnglǐ", "Kilometer", "Kosakata", "请买两百克绿茶。", "Qǐng mǎi liǎngbǎi kè lǜ chá.", "Tolong beli dua ratus gram teh hijau.")
                    ),
                    exercises = bab102Stage1Part1Exercises,
                    exercisesPart1 = bab102Stage1Part1Exercises,
                    exercisesPart2 = bab102Stage1Part2Exercises
                ),
                Lesson(
                    id = "u102_l2",
                    title = "Satuan Karya & Musik",
                    subtitle = "Kosakata 部, 篇, 首",
                    grammarNote = "Latihan percakapan sehari-hari untuk 部, 篇, 首.",
                    newWords = listOf(
                        Word("w102_4", "部", "bù", "Satuan film / karya", "Kosakata", "这部电影很好看。", "Zhè bù diànyǐng hěn hǎokàn.", "Film ini sangat bagus ditonton."),
                        Word("w102_5", "篇", "piān", "Satuan artikel / tulisan", "Kosakata", "我写了一篇短文。", "Wǒ xiě le yì piān duǎnwén.", "Aku menulis sebuah karangan pendek."),
                        Word("w102_6", "首", "shǒu", "Satuan lagu / puisi", "Kosakata", "我写了一篇短文。", "Wǒ xiě le yì piān duǎnwén.", "Aku menulis sebuah karangan pendek.")
                    ),
                    exercises = bab102Stage2Part1Exercises,
                    exercisesPart1 = bab102Stage2Part1Exercises,
                    exercisesPart2 = bab102Stage2Part2Exercises
                ),
                Lesson(
                    id = "u102_l3",
                    title = "Satuan Acara & Perjalanan",
                    subtitle = "Kosakata 场, 趟, 顿",
                    grammarNote = "Latihan percakapan sehari-hari untuk 场, 趟, 顿.",
                    newWords = listOf(
                        Word("w102_7", "场", "chǎng", "Satuan acara / pertandingan", "Kosakata", "明天有一场比赛。", "Míngtiān yǒu yì chǎng bǐsài.", "Besok ada satu pertandingan."),
                        Word("w102_8", "趟", "tàng", "Satuan perjalanan", "Kosakata", "我们一起吃顿晚饭吧。", "Wǒmen yìqǐ chī dùn wǎnfàn ba.", "Ayo kita makan malam bersama."),
                        Word("w102_9", "顿", "dùn", "Satuan makan", "Kosakata", "我们一起吃顿晚饭吧。", "Wǒmen yìqǐ chī dùn wǎnfàn ba.", "Ayo kita makan malam bersama.")
                    ),
                    exercises = bab102Stage3Part1Exercises,
                    exercisesPart1 = bab102Stage3Part1Exercises,
                    exercisesPart2 = bab102Stage3Part2Exercises
                ),
                Lesson(
                    id = "u102_l4",
                    title = "Satuan Porsi & Irisan",
                    subtitle = "Kosakata 份, 片, 座",
                    grammarNote = "Latihan percakapan sehari-hari untuk 份, 片, 座.",
                    newWords = listOf(
                        Word("w102_10", "份", "fèn", "Satuan salinan / porsi", "Kosakata", "请来两份面条。", "Qǐng lái liǎng fèn miàntiáo.", "Tolong pesan dua porsi mi."),
                        Word("w102_11", "片", "piàn", "Irisan / hamparan", "Kosakata", "前面有一座高山。", "Qiánmiàn yǒu yí zuò gāo shān.", "Di depan ada sebuah gunung yang tinggi."),
                        Word("w102_12", "座", "zuò", "Satuan gedung / gunung / jembatan", "Kosakata", "前面有一座高山。", "Qiánmiàn yǒu yí zuò gāo shān.", "Di depan ada sebuah gunung yang tinggi.")
                    ),
                    exercises = bab102Stage4Part1Exercises,
                    exercisesPart1 = bab102Stage4Part1Exercises,
                    exercisesPart2 = bab102Stage4Part2Exercises
                ),
                Lesson(
                    id = "u102_l5",
                    title = "Barisan & Susunan",
                    subtitle = "Kosakata 排, 列, 整个",
                    grammarNote = "Latihan percakapan sehari-hari untuk 排, 列, 整个.",
                    newWords = listOf(
                        Word("w102_13", "排", "pái", "Baris / berbaris", "Kosakata", "我坐在第三排。", "Wǒ zuò zài dìsān pái.", "Aku duduk di baris ketiga."),
                        Word("w102_14", "列", "liè", "Satuan kereta / deretan", "Kosakata", "整个房间都非常干净。", "Zhěnggè fángjiān dōu fēicháng gānjìng.", "Seluruh ruangan sangat bersih."),
                        Word("w102_15", "整个", "zhěnggè", "Keseluruhan / seluruh", "Kosakata", "整个房间都非常干净。", "Zhěnggè fángjiān dōu fēicháng gānjìng.", "Seluruh ruangan sangat bersih.")
                    ),
                    exercises = bab102Stage5Part1Exercises,
                    exercisesPart1 = bab102Stage5Part1Exercises,
                    exercisesPart2 = bab102Stage5Part2Exercises
                ),
                Lesson(
                    id = "u102_l6",
                    title = "Hitungan & Perkiraan",
                    subtitle = "Kosakata 数, 算, 约",
                    grammarNote = "Latihan percakapan sehari-hari untuk 数, 算, 约.",
                    newWords = listOf(
                        Word("w102_16", "数", "shù", "Angka / beberapa", "Kosakata", "你算得真快！", "Nǐ suàn de zhēn kuài!", "Kamu menghitung sangat cepat!"),
                        Word("w102_17", "算", "suàn", "Menghitung / terhitung", "Kosakata", "这里约有五十个学生。", "Zhèlǐ yuē yǒu wǔshí gè xuésheng.", "Di sini ada sekitar lima puluh siswa."),
                        Word("w102_18", "约", "yuē", "Kira-kira / membuat janji", "Kosakata", "这里约有五十个学生。", "Zhèlǐ yuē yǒu wǔshí gè xuésheng.", "Di sini ada sekitar lima puluh siswa.")
                    ),
                    exercises = bab102Stage6Part1Exercises,
                    exercisesPart1 = bab102Stage6Part1Exercises,
                    exercisesPart2 = bab102Stage6Part2Exercises
                ),
                Lesson(
                    id = "u102_l7",
                    title = "Kelipatan & Kecukupan",
                    subtitle = "Kosakata 倍, 够",
                    grammarNote = "Latihan percakapan sehari-hari untuk 倍, 够.",
                    newWords = listOf(
                        Word("w102_19", "倍", "bèi", "Kali lipat", "Kosakata", "这些钱够吗？", "Zhèxiē qián gòu ma?", "Apakah uang ini cukup?"),
                        Word("w102_20", "够", "gòu", "Cukup", "Kosakata", "今天的菜很多，肯定够吃。", "Jīntiānde cài hěnduō, kěndìng gòu chī.", "Lauk hari ini banyak sekali, pasti cukup dimakan.")
                    ),
                    exercises = bab102Stage7Part1Exercises,
                    exercisesPart1 = bab102Stage7Part1Exercises,
                    exercisesPart2 = bab102Stage7Part2Exercises
                )
            )
        ),

        // BAB 103: Kausalitas, Syarat & Hubungan Logis (因果条件、转折递进与逻辑)
        UnitCourse(
            id = "unit_103",
            unitNumber = 103,
            title = "Kausalitas, Syarat & Hubungan Logis",
            subtitle = "Konjungsi kompleks, kalimat majemuk bertingkat, hubungan sebab-akibat, konsesif, dan syarat logis",
            bannerTitle = "Logika & Konjungsi",
            emoji = "🔗",
            level = "Level 103 (HSK 4)",
            story = stories.getOrElse(102) { stories.first() },
            nodes = listOf(
                PathNode("u103_n1", "Sebab & Akibat", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u103_l1"),
                PathNode("u103_n2", "Pertentangan & Kontras", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u103_l2"),
                PathNode("u103_n3", "Penambahan Informasi", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u103_l3"),
                PathNode("u103_n4", "Syarat & Konsekuensi", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u103_l4"),
                PathNode("u103_n5", "Konsesi & Pengandaian", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u103_l5"),
                PathNode("u103_n6", "Penekanan Ganda", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u103_l6"),
                PathNode("u103_n7", "Aturan & Pengelolaan", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u103_l7"),
                PathNode("u103_n8", "Kuis Cerita Bab 103", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u103_l1"),
                PathNode("u103_n9", "Review & Checkpoint Bab 103", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u103_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u103_l1",
                    title = "Sebab & Akibat",
                    subtitle = "Kosakata 由于, 于是, 由",
                    grammarNote = "Latihan percakapan sehari-hari untuk 由于, 于是, 由.",
                    newWords = listOf(
                        Word("w103_1", "由于", "yóuyú", "Karena / disebabkan oleh", "Kosakata", "这件事由我来做。", "Zhèjiànshì yóu wǒ lái zuò.", "Urusan ini biar aku yang kerjakan."),
                        Word("w103_2", "于是", "yúshì", "Maka / lalu", "Kosakata", "由于天气冷，他没跑步。", "Yóuyú tiānqì lěng, tā méi pǎobù.", "Karena cuaca dingin, dia tidak berlari."),
                        Word("w103_3", "由", "yóu", "Oleh / dari", "Kosakata", "由于天气冷，他没跑步。", "Yóuyú tiānqì lěng, tā méi pǎobù.", "Karena cuaca dingin, dia tidak berlari.")
                    ),
                    exercises = bab103Stage1Part1Exercises,
                    exercisesPart1 = bab103Stage1Part1Exercises,
                    exercisesPart2 = bab103Stage1Part2Exercises
                ),
                Lesson(
                    id = "u103_l2",
                    title = "Pertentangan & Kontras",
                    subtitle = "Kosakata 不过, 却, 然而",
                    grammarNote = "Latihan percakapan sehari-hari untuk 不过, 却, 然而.",
                    newWords = listOf(
                        Word("w103_4", "不过", "búguò", "Namun / hanya saja", "Kosakata", "东西好，不过有点贵。", "Dōngxi hǎo, búguò yǒudiǎn guì.", "Barangnya bagus, namun agak mahal."),
                        Word("w103_5", "却", "què", "Namun / padahal", "Kosakata", "我想去，然而没有时间。", "Wǒ xiǎng qù, rán'ér méiyǒu shíjiān.", "Aku ingin pergi, akan tetapi tidak punya waktu."),
                        Word("w103_6", "然而", "rán'ér", "Namun / akan tetapi", "Kosakata", "我想去，然而没有时间。", "Wǒ xiǎng qù, rán'ér méiyǒu shíjiān.", "Aku ingin pergi, akan tetapi tidak punya waktu.")
                    ),
                    exercises = bab103Stage2Part1Exercises,
                    exercisesPart1 = bab103Stage2Part1Exercises,
                    exercisesPart2 = bab103Stage2Part2Exercises
                ),
                Lesson(
                    id = "u103_l3",
                    title = "Penambahan Informasi",
                    subtitle = "Kosakata 并且, 此外, 另外",
                    grammarNote = "Latihan percakapan sehari-hari untuk 并且, 此外, 另外.",
                    newWords = listOf(
                        Word("w103_7", "并且", "bìngqiě", "Dan juga / serta", "Kosakata", "我买了另外一件。", "Wǒ mǎi le lìngwài yíjiàn.", "Aku membeli satu helai yang lain."),
                        Word("w103_8", "此外", "cǐwài", "Selain itu", "Kosakata", "我喜欢唱歌，此外还画画。", "Wǒ xǐhuan chànggē, cǐwài hái huàhuà.", "Aku suka menyanyi, selain itu juga melukis."),
                        Word("w103_9", "另外", "lìngwài", "Selain itu / yang lain", "Kosakata", "我喜欢唱歌，此外还画画。", "Wǒ xǐhuan chànggē, cǐwài hái huàhuà.", "Aku suka menyanyi, selain itu juga melukis.")
                    ),
                    exercises = bab103Stage3Part1Exercises,
                    exercisesPart1 = bab103Stage3Part1Exercises,
                    exercisesPart2 = bab103Stage3Part2Exercises
                ),
                Lesson(
                    id = "u103_l4",
                    title = "Syarat & Konsekuensi",
                    subtitle = "Kosakata 要是, 否则, 不管",
                    grammarNote = "Latihan percakapan sehari-hari untuk 要是, 否则, 不管.",
                    newWords = listOf(
                        Word("w103_10", "要是", "yàoshi", "Jika / seandainya", "Kosakata", "快走，否则会迟到。", "Kuài zǒu, fǒuzé huì chídào.", "Cepat jalan, jika tidak akan terlambat."),
                        Word("w103_11", "否则", "fǒuzé", "Jika tidak", "Kosakata", "不管多忙，都要吃饭。", "Bùguǎn duō máng, dōu yào chīfàn.", "Tak peduli sesibuk apa pun, tetap harus makan."),
                        Word("w103_12", "不管", "bùguǎn", "Bagaimanapun / tak peduli", "Kosakata", "不管多忙，都要吃饭。", "Bùguǎn duō máng, dōu yào chīfàn.", "Tak peduli sesibuk apa pun, tetap harus makan.")
                    ),
                    exercises = bab103Stage4Part1Exercises,
                    exercisesPart1 = bab103Stage4Part1Exercises,
                    exercisesPart2 = bab103Stage4Part2Exercises
                ),
                Lesson(
                    id = "u103_l5",
                    title = "Konsesi & Pengandaian",
                    subtitle = "Kosakata 即使, 尽管, 而",
                    grammarNote = "Latihan percakapan sehari-hari untuk 即使, 尽管, 而.",
                    newWords = listOf(
                        Word("w103_13", "即使", "jíshǐ", "Meskipun / sekalipun", "Kosakata", "有问题尽管问我。", "Yǒu wèntí jǐnguǎn wèn wǒ.", "Kalau ada pertanyaan jangan ragu tanya aku."),
                        Word("w103_14", "尽管", "jǐnguǎn", "Meskipun / jangan ragu", "Kosakata", "即使下雨，我们也要上班。", "Jíshǐ xiàyǔ, wǒmen yě yào shàngbān.", "Meskipun hujan, kami tetap harus bekerja."),
                        Word("w103_15", "而", "ér", "Sedangkan / namun", "Kosakata", "即使下雨，我们也要上班。", "Jíshǐ xiàyǔ, wǒmen yě yào shàngbān.", "Meskipun hujan, kami tetap harus bekerja.")
                    ),
                    exercises = bab103Stage5Part1Exercises,
                    exercisesPart1 = bab103Stage5Part1Exercises,
                    exercisesPart2 = bab103Stage5Part2Exercises
                ),
                Lesson(
                    id = "u103_l6",
                    title = "Penekanan Ganda",
                    subtitle = "Kosakata 不光, 既, 对于",
                    grammarNote = "Latihan percakapan sehari-hari untuk 不光, 既, 对于.",
                    newWords = listOf(
                        Word("w103_16", "不光", "bùguāng", "Tidak hanya", "Kosakata", "他不光说，还写。", "Tā bùguāng shuō, hái xiě.", "Dia tidak hanya bicara, juga menulis."),
                        Word("w103_17", "既", "jì", "Baik ... maupun ...", "Kosakata", "对于这件事，我有自己的看法。", "Duìyú zhèjiànshì, wǒ yǒu zìjǐde kànfǎ.", "Mengenai hal ini, aku punya pendapat sendiri."),
                        Word("w103_18", "对于", "duìyú", "Mengenai / terhadap", "Kosakata", "对于这件事，我有自己的看法。", "Duìyú zhèjiànshì, wǒ yǒu zìjǐde kànfǎ.", "Mengenai hal ini, aku punya pendapat sendiri.")
                    ),
                    exercises = bab103Stage6Part1Exercises,
                    exercisesPart1 = bab103Stage6Part1Exercises,
                    exercisesPart2 = bab103Stage6Part2Exercises
                ),
                Lesson(
                    id = "u103_l7",
                    title = "Aturan & Pengelolaan",
                    subtitle = "Kosakata 按, 管",
                    grammarNote = "Latihan percakapan sehari-hari untuk 按, 管.",
                    newWords = listOf(
                        Word("w103_19", "按", "àn", "Menurut / sesuai / menekan", "Kosakata", "请按一下门铃。", "Qǐng àn yíxià ménlíng.", "Tolong tekan bel pintu sebentar."),
                        Word("w103_20", "管", "guǎn", "Mengelola / mengurus", "Kosakata", "请大家按顺序排队上车。", "Qǐng dàjiā àn shùnxù páiduì shàngchē.", "Silakan semua antre sesuai urutan untuk naik.")
                    ),
                    exercises = bab103Stage7Part1Exercises,
                    exercisesPart1 = bab103Stage7Part1Exercises,
                    exercisesPart2 = bab103Stage7Part2Exercises
                )
            )
        ),

        // BAB 104: Modalitas, Derajat Penegasan & Nuansa Tutur (语气副词、程度表达与情态)
        UnitCourse(
            id = "unit_104",
            unitNumber = 104,
            title = "Modalitas, Derajat Penegasan & Nuansa Tutur",
            subtitle = "Adverbia modal, derajat kepastian, penegasan retoris, perkiraan, dan nuansa pragmatis penutur asli",
            bannerTitle = "Modalitas & Nuansa",
            emoji = "💬",
            level = "Level 104 (HSK 4)",
            story = stories.getOrElse(103) { stories.first() },
            nodes = listOf(
                PathNode("u104_n1", "Kepastian & Penegasan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u104_l1"),
                PathNode("u104_n2", "Kemungkinan & Dugaan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u104_l2"),
                PathNode("u104_n3", "Pembatasan Jumlah", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u104_l3"),
                PathNode("u104_n4", "Tingkat & Keseluruhan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u104_l4"),
                PathNode("u104_n5", "Fakta & Pertanyaan Tegas", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u104_l5"),
                PathNode("u104_n6", "Penekanan Khusus", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u104_l6"),
                PathNode("u104_n7", "Sedikit & Bagian Dasar", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u104_l7"),
                PathNode("u104_n8", "Kuis Cerita Bab 104", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u104_l1"),
                PathNode("u104_n9", "Review & Checkpoint Bab 104", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u104_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u104_l1",
                    title = "Kepastian & Penegasan",
                    subtitle = "Kosakata 肯定, 确实, 真正",
                    grammarNote = "Latihan percakapan sehari-hari untuk 肯定, 确实, 真正.",
                    newWords = listOf(
                        Word("w104_1", "肯定", "kěndìng", "Pasti / menegaskan", "Kosakata", "明天他肯定会来。", "Míngtiān tā kěndìng huì lái.", "Besok dia pasti akan datang."),
                        Word("w104_2", "确实", "quèshí", "Memang / sungguh", "Kosakata", "他是我真正的朋友。", "Tā shì wǒ zhēnzhèng de péngyou.", "Dia adalah teman sejatiku."),
                        Word("w104_3", "真正", "zhēnzhèng", "Sejati / sungguh-sungguh", "Kosakata", "他是我真正的朋友。", "Tā shì wǒ zhēnzhèng de péngyou.", "Dia adalah teman sejatiku.")
                    ),
                    exercises = bab104Stage1Part1Exercises,
                    exercisesPart1 = bab104Stage1Part1Exercises,
                    exercisesPart2 = bab104Stage1Part2Exercises
                ),
                Lesson(
                    id = "u104_l2",
                    title = "Kemungkinan & Dugaan",
                    subtitle = "Kosakata 也许, 恐怕, 差点儿",
                    grammarNote = "Latihan percakapan sehari-hari untuk 也许, 恐怕, 差点儿.",
                    newWords = listOf(
                        Word("w104_4", "也许", "yěxǔ", "Mungkin / barangkali", "Kosakata", "明天也许会下雨。", "Míngtiān yěxǔ huì xiàyǔ.", "Besok mungkin akan turun hujan."),
                        Word("w104_5", "恐怕", "kǒngpà", "Khawatirnya / barangkali", "Kosakata", "太晚了，恐怕买不到票了。", "Tàiwǎnle, kǒngpà mǎibúdào piào le.", "Sudah terlalu larut, khawatirnya tidak bisa beli tiket lagi."),
                        Word("w104_6", "差点儿", "chàdiǎnr", "Hampir saja", "Kosakata", "太晚了，恐怕买不到票了。", "Tàiwǎnle, kǒngpà mǎibúdào piào le.", "Sudah terlalu larut, khawatirnya tidak bisa beli tiket lagi.")
                    ),
                    exercises = bab104Stage2Part1Exercises,
                    exercisesPart1 = bab104Stage2Part1Exercises,
                    exercisesPart2 = bab104Stage2Part2Exercises
                ),
                Lesson(
                    id = "u104_l3",
                    title = "Pembatasan Jumlah",
                    subtitle = "Kosakata 仅, 仅仅, 光",
                    grammarNote = "Latihan percakapan sehari-hari untuk 仅, 仅仅, 光.",
                    newWords = listOf(
                        Word("w104_7", "仅", "jǐn", "Hanya / semata-mata", "Kosakata", "仅剩五分钟了。", "Jǐn shèng wǔ fēnzhōng le.", "Hanya tersisa lima menit lagi."),
                        Word("w104_8", "仅仅", "jǐnjǐn", "Semata-mata / hanya", "Kosakata", "我仅仅学了两个月。", "Wǒ jǐnjǐn xué le liǎng gèyuè.", "Aku baru belajar selama dua bulan saja."),
                        Word("w104_9", "光", "guāng", "Hanya / cahaya", "Kosakata", "我仅仅学了两个月。", "Wǒ jǐnjǐn xué le liǎng gèyuè.", "Aku baru belajar selama dua bulan saja.")
                    ),
                    exercises = bab104Stage3Part1Exercises,
                    exercisesPart1 = bab104Stage3Part1Exercises,
                    exercisesPart2 = bab104Stage3Part2Exercises
                ),
                Lesson(
                    id = "u104_l4",
                    title = "Tingkat & Keseluruhan",
                    subtitle = "Kosakata 十分, 完全, 全",
                    grammarNote = "Latihan percakapan sehari-hari untuk 十分, 完全, 全.",
                    newWords = listOf(
                        Word("w104_10", "十分", "shífēn", "Sangat / amat", "Kosakata", "我十分感谢你。", "Wǒ shífēn gǎnxiè nǐ.", "Aku sangat berterima kasih padamu."),
                        Word("w104_11", "完全", "wánquán", "Sepenuhnya / mutlak", "Kosakata", "全班同学都喜欢他。", "Quán bān tóngxué dōu xǐhuan tā.", "Seluruh teman sekelas menyukainya."),
                        Word("w104_12", "全", "quán", "Seluruhnya / lengkap", "Kosakata", "全班同学都喜欢他。", "Quán bān tóngxué dōu xǐhuan tā.", "Seluruh teman sekelas menyukainya.")
                    ),
                    exercises = bab104Stage4Part1Exercises,
                    exercisesPart1 = bab104Stage4Part1Exercises,
                    exercisesPart2 = bab104Stage4Part2Exercises
                ),
                Lesson(
                    id = "u104_l5",
                    title = "Fakta & Pertanyaan Tegas",
                    subtitle = "Kosakata 实际上, 究竟, 并",
                    grammarNote = "Latihan percakapan sehari-hari untuk 实际上, 究竟, 并.",
                    newWords = listOf(
                        Word("w104_13", "实际上", "shíjìshàng", "Sebenarnya / faktanya", "Kosakata", "他究竟去哪儿了？", "Tā jiūjìng qù nǎr le?", "Dia sebenarnya pergi ke mana?"),
                        Word("w104_14", "究竟", "jiūjìng", "Sebenarnya / tepatnya", "Kosakata", "看起来很难，实际上很简单。", "Kànqǐlái hěnnán, shíjìshàng hěn jiǎndān.", "Kelihatannya sulit, sebenarnya sangat sederhana."),
                        Word("w104_15", "并", "bìng", "Sesungguhnya / sama sekali (negatif)", "Kosakata", "看起来很难，实际上很简单。", "Kànqǐlái hěnnán, shíjìshàng hěn jiǎndān.", "Kelihatannya sulit, sebenarnya sangat sederhana.")
                    ),
                    exercises = bab104Stage5Part1Exercises,
                    exercisesPart1 = bab104Stage5Part1Exercises,
                    exercisesPart2 = bab104Stage5Part2Exercises
                ),
                Lesson(
                    id = "u104_l6",
                    title = "Penekanan Khusus",
                    subtitle = "Kosakata 尤其, 就是, 自然",
                    grammarNote = "Latihan percakapan sehari-hari untuk 尤其, 就是, 自然.",
                    newWords = listOf(
                        Word("w104_16", "尤其", "yóuqí", "Khususnya / terutama", "Kosakata", "这就是我要的。", "Zhè jiùshì wǒ yào de.", "Inilah persis yang aku inginkan."),
                        Word("w104_17", "就是", "jiùshì", "Justru / persis", "Kosakata", "我喜欢水果，尤其喜欢西瓜。", "Wǒ xǐhuan shuǐguǒ, yóuqí xǐhuan xīguā.", "Aku suka buah-buahan, terutama semangka."),
                        Word("w104_18", "自然", "zìrán", "Alami / tentu saja", "Kosakata", "我喜欢水果，尤其喜欢西瓜。", "Wǒ xǐhuan shuǐguǒ, yóuqí xǐhuan xīguā.", "Aku suka buah-buahan, terutama semangka.")
                    ),
                    exercises = bab104Stage6Part1Exercises,
                    exercisesPart1 = bab104Stage6Part1Exercises,
                    exercisesPart2 = bab104Stage6Part2Exercises
                ),
                Lesson(
                    id = "u104_l7",
                    title = "Sedikit & Bagian Dasar",
                    subtitle = "Kosakata 稍, 底",
                    grammarNote = "Latihan percakapan sehari-hari untuk 稍, 底.",
                    newWords = listOf(
                        Word("w104_19", "稍", "shāo", "Sedikit / sebentar", "Kosakata", "请稍等一下。", "Qǐng shāo děng yíxià.", "Mohon tunggu sebentar."),
                        Word("w104_20", "底", "dǐ", "Dasar / bagian bawah / akhir", "Kosakata", "我月底去上海出差。", "Wǒ yuè dǐ qù Shànghǎi chūchāi.", "Akhir bulan aku pergi dinas ke Shanghai.")
                    ),
                    exercises = bab104Stage7Part1Exercises,
                    exercisesPart1 = bab104Stage7Part1Exercises,
                    exercisesPart2 = bab104Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_105",
            unitNumber = 105,
            title = "Grand Sintesis HSK 4: Wacana Akademik & Evaluasi Akhir",
            subtitle = "Integrasi 1.000 kosakata New HSK 4 dalam wacana analitis, abstraksi konsep, dan evaluasi akhir",
            bannerTitle = "Grand Sintesis HSK 4",
            emoji = "🏆",
            level = "Level 105 (HSK 4)",
            story = stories.getOrElse(104) { stories.first() },
            nodes = listOf(
                PathNode("u105_n1", "Tujuan, Situasi & Peran", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u105_l1"),
                PathNode("u105_n2", "Keseluruhan & Totalitas", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u105_l2"),
                PathNode("u105_n3", "Keharusan & Pilihan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u105_l3"),
                PathNode("u105_n4", "Penekanan & Kausalitas", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u105_l4"),
                PathNode("u105_n5", "Ringkasan & Prinsip Dasar", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u105_l5"),
                PathNode("u105_n6", "Hubungan & Ketelitian", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u105_l6"),
                PathNode("u105_n7", "Suasana Malam & Seruan", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u105_l7"),
                PathNode("u105_n8", "Kuis Cerita Bab 105", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u105_l1"),
                PathNode("u105_n9", "Review & Checkpoint Bab 105", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u105_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u105_l1",
                    title = "Tujuan, Situasi & Peran",
                    subtitle = "Kosakata 目的, 情况, 作用",
                    grammarNote = "Latihan percakapan sehari-hari untuk 目的, 情况, 作用.",
                    newWords = listOf(
                        Word("w105_1", "目的", "mùdì", "Tujuan", "Kosakata", "你的目的是什么？", "Nǐde mùdì shì shénme?", "Apa tujuanmu?"),
                        Word("w105_2", "情况", "qíngkuàng", "Situasi / keadaan", "Kosakata", "运动对健康有很大作用。", "Yùndòng duì jiànkāng yǒu hěndà zuòyòng.", "Olahraga punya peran besar bagi kesehatan."),
                        Word("w105_3", "作用", "zuòyòng", "Peran / fungsi", "Kosakata", "运动对健康有很大作用。", "Yùndòng duì jiànkāng yǒu hěndà zuòyòng.", "Olahraga punya peran besar bagi kesehatan.")
                    ),
                    exercises = bab105Stage1Part1Exercises,
                    exercisesPart1 = bab105Stage1Part1Exercises,
                    exercisesPart2 = bab105Stage1Part2Exercises
                ),
                Lesson(
                    id = "u105_l2",
                    title = "Keseluruhan & Totalitas",
                    subtitle = "Kosakata 全部, 全都, 整",
                    grammarNote = "Latihan percakapan sehari-hari untuk 全部, 全都, 整.",
                    newWords = listOf(
                        Word("w105_4", "全部", "quánbù", "Seluruh / semua", "Kosakata", "作业我全部做完了。", "Zuòyè wǒ quánbù zuò wánle.", "PR sudah kukerjakan semuanya."),
                        Word("w105_5", "全都", "quándōu", "Semuanya", "Kosakata", "我等了整一小时。", "Wǒ děng le zhěng yì xiǎoshí.", "Aku menunggu satu jam penuh."),
                        Word("w105_6", "整", "zhěng", "Utuh / genap / seluruh", "Kosakata", "我等了整一小时。", "Wǒ děng le zhěng yì xiǎoshí.", "Aku menunggu satu jam penuh.")
                    ),
                    exercises = bab105Stage2Part1Exercises,
                    exercisesPart1 = bab105Stage2Part1Exercises,
                    exercisesPart2 = bab105Stage2Part2Exercises
                ),
                Lesson(
                    id = "u105_l3",
                    title = "Keharusan & Pilihan",
                    subtitle = "Kosakata 不必, 不得不, 是否",
                    grammarNote = "Latihan percakapan sehari-hari untuk 不必, 不得不, 是否.",
                    newWords = listOf(
                        Word("w105_7", "不必", "búbì", "Tidak perlu", "Kosakata", "你不必这么客气。", "Nǐ búbì zhème kèqi.", "Kamu tidak perlu sesungkan ini."),
                        Word("w105_8", "不得不", "bùdébù", "Terpaksa / mau tidak mau", "Kosakata", "我不知道他是否会来。", "Wǒ bùzhīdào tā shìfǒu huì lái.", "Aku tidak tahu apakah dia akan datang atau tidak."),
                        Word("w105_9", "是否", "shìfǒu", "Apakah atau tidak", "Kosakata", "我不知道他是否会来。", "Wǒ bùzhīdào tā shìfǒu huì lái.", "Aku tidak tahu apakah dia akan datang atau tidak.")
                    ),
                    exercises = bab105Stage3Part1Exercises,
                    exercisesPart1 = bab105Stage3Part1Exercises,
                    exercisesPart2 = bab105Stage3Part2Exercises
                ),
                Lesson(
                    id = "u105_l4",
                    title = "Penekanan & Kausalitas",
                    subtitle = "Kosakata 不仅, 甚至, 因此",
                    grammarNote = "Latihan percakapan sehari-hari untuk 不仅, 甚至, 因此.",
                    newWords = listOf(
                        Word("w105_10", "不仅", "bùjǐn", "Tidak hanya", "Kosakata", "他甚至忘了吃饭。", "Tā shènzhì wàng le chīfàn.", "Dia bahkan lupa makan."),
                        Word("w105_11", "甚至", "shènzhì", "Bahkan", "Kosakata", "她不仅聪明，而且很努力。", "Tā bùjǐn cōngming, érqiě hěn nǔlì.", "Dia tidak hanya pintar, tetapi juga sangat giat."),
                        Word("w105_12", "因此", "yīncǐ", "Oleh karena itu", "Kosakata", "她不仅聪明，而且很努力。", "Tā bùjǐn cōngming, érqiě hěn nǔlì.", "Dia tidak hanya pintar, tetapi juga sangat giat.")
                    ),
                    exercises = bab105Stage4Part1Exercises,
                    exercisesPart1 = bab105Stage4Part1Exercises,
                    exercisesPart2 = bab105Stage4Part2Exercises
                ),
                Lesson(
                    id = "u105_l5",
                    title = "Ringkasan & Prinsip Dasar",
                    subtitle = "Kosakata 总结, 基本, 使",
                    grammarNote = "Latihan percakapan sehari-hari untuk 总结, 基本, 使.",
                    newWords = listOf(
                        Word("w105_13", "总结", "zǒngjié", "Menyimpulkan / ringkasan", "Kosakata", "我写了工作总结。", "Wǒ xiě le gōngzuò zǒngjié.", "Aku sudah menulis ringkasan kerja."),
                        Word("w105_14", "基本", "jīběn", "Dasar / pada dasarnya", "Kosakata", "这个消息使大家非常高兴。", "Zhège xiāoxi shǐ dàjiā fēicháng gāoxìng.", "Kabar ini membuat semua orang sangat gembira."),
                        Word("w105_15", "使", "shǐ", "Membuat / menyebabkan", "Kosakata", "这个消息使大家非常高兴。", "Zhège xiāoxi shǐ dàjiā fēicháng gāoxìng.", "Kabar ini membuat semua orang sangat gembira.")
                    ),
                    exercises = bab105Stage5Part1Exercises,
                    exercisesPart1 = bab105Stage5Part1Exercises,
                    exercisesPart2 = bab105Stage5Part2Exercises
                ),
                Lesson(
                    id = "u105_l6",
                    title = "Hubungan & Ketelitian",
                    subtitle = "Kosakata 与, 细, 偶尔",
                    grammarNote = "Latihan percakapan sehari-hari untuk 与, 细, 偶尔.",
                    newWords = listOf(
                        Word("w105_16", "与", "yǔ", "Dengan / dan", "Kosakata", "我偶尔去游泳。", "Wǒ ǒu'ěr qù yóuyǒng.", "Aku sesekali pergi berenang."),
                        Word("w105_17", "细", "xì", "Halus / tipis / teliti", "Kosakata", "这件事与我没有关系。", "Zhè jiànshì yǔ wǒ méiyǒu guānxi.", "Urusan ini tidak ada hubungannya denganku."),
                        Word("w105_18", "偶尔", "ǒu'ěr", "Sesekali", "Kosakata", "这件事与我没有关系。", "Zhè jiànshì yǔ wǒ méiyǒu guānxi.", "Urusan ini tidak ada hubungannya denganku.")
                    ),
                    exercises = bab105Stage6Part1Exercises,
                    exercisesPart1 = bab105Stage6Part1Exercises,
                    exercisesPart2 = bab105Stage6Part2Exercises
                ),
                Lesson(
                    id = "u105_l7",
                    title = "Suasana Malam & Seruan",
                    subtitle = "Kosakata 夜晚, 啊",
                    grammarNote = "Latihan percakapan sehari-hari untuk 夜晚, 啊.",
                    newWords = listOf(
                        Word("w105_19", "夜晚", "yèwǎn", "Malam hari", "Kosakata", "夜晚的公园很安静。", "Yèwǎn de gōngyuán hěn ānjìng.", "Taman di malam hari sangat tenang."),
                        Word("w105_20", "啊", "ā", "Ah / partikel seru", "Kosakata", "夜晚的天空有很多星星。", "Yèwǎn de tiānkōng yǒu hěnduō xīngxing.", "Langit di malam hari penuh dengan bintang.")
                    ),
                    exercises = bab105Stage7Part1Exercises,
                    exercisesPart1 = bab105Stage7Part1Exercises,
                    exercisesPart2 = bab105Stage7Part2Exercises
                )
            )
        )
    )
}
