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
                PathNode("u81_n1", "Anjian & Perjalanan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u81_l1"),
                PathNode("u81_n2", "Boarding & Penerbangan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u81_l2"),
                PathNode("u81_n3", "Ketepatan & Mendarat", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u81_l3"),
                PathNode("u81_n4", "Visa, Bagasi & Batal", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u81_l4"),
                PathNode("u81_n5", "Check-in, Transit & Kursi", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u81_l5"),
                PathNode("u81_n6", "Kuis Cerita Bab 81", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u81_l1"),
                PathNode("u81_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u81_l1"),
                PathNode("u81_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u81_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u81_l1",
                    title = "Fondasi Kosakata Inti Bab 81",
                    subtitle = "Kosakata 安检, 乘, 乘客, dan 出差",
                    grammarNote = "Ungkapan prosedur bandara & perjalanan dinas: 安检 (ānjiǎn - pemeriksaan keamanan), 乘 (chéng - naik kendaraan), 乘客 (chéngkè - penumpang), 出差 (chūchāi - perjalanan bisnis). Gunakan 提前 + durasi + V untuk ketepatan waktu.",
                    newWords = listOf(
                        Word("w81_1", "安检", "ānjiǎn", "Pemeriksaan keamanan", "Kerja", "请准备好护照通过安检。", "Qǐng zhǔnbèi hǎo hùzhào tōngguò ānjiǎn.", "Silakan siapkan paspor untuk melewati pemeriksaan keamanan."),
                        Word("w81_2", "乘", "chéng", "Naik / mengendarai", "Kerja", "我们打算乘早班飞机去北京。", "Wǒmen dǎsuàn chéng zǎobān fēijī qù Běijīng.", "Kami berencana naik pesawat pagi ke Beijing."),
                        Word("w81_3", "乘客", "chéngkè", "Penumpang", "Benda", "各位乘客请系好安全带。", "Gèwèi chéngkè qǐng jì hǎo ānquándài.", "Seluruh penumpang harap mengencangkan sabuk pengaman."),
                        Word("w81_4", "出差", "chūchāi", "Perjalanan bisnis", "Kerja", "下周经理要去广州出差。", "Xiàzhōu jīnglǐ yào qù Guǎngzhōu chūchāi.", "Minggu depan manajer akan dinas ke Guangzhou.")
                    ),
                    exercises = bab81Stage1Part1Exercises,
                    exercisesPart1 = bab81Stage1Part1Exercises,
                    exercisesPart2 = bab81Stage1Part2Exercises
                ),
                Lesson(
                    id = "u81_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 81",
                    subtitle = "Kosakata 到来, 登机, 订, dan 航班",
                    grammarNote = "Prosedur boarding & jadwal terbang: 到来 (dàolái - tiba/kedatangan), 登机 (dēngjī - naik pesawat), 订 (dìng - memesan), 航班 (hángbān - penerbangan). Pola penyebab penundaan: 由于天气原因，航班延误了.",
                    newWords = listOf(
                        Word("w81_5", "到来", "dàolái", "Tiba / kedatangan", "Kerja", "我们热烈欢迎客人的到来。", "Wǒmen rèliè huānyíng kèrén de dàolái.", "Kami menyambut hangat kedatangan para tamu."),
                        Word("w81_6", "登机", "dēngjī", "Naik pesawat", "Kerja", "请提前四十分钟办理登机手续。", "Qǐng tíqián sìshí fēnzhōng bànlǐ dēngjī shǒuxù.", "Harap urus check-in pesawat 40 menit lebih awal."),
                        Word("w81_7", "订", "dìng", "Memesan", "Kerja", "我在网上订好了机票和酒店。", "Wǒ zài wǎngshàng dìng hǎo le jīpiào hé jiǔdiàn.", "Saya sudah memesan tiket pesawat dan hotel di internet."),
                        Word("w81_8", "航班", "hángbān", "Penerbangan", "Benda", "由于天气原因，今天的航班延误了。", "Yóuyú tiānqì yuányīn, jīntiān de hángbān yánwù le.", "Karena cuaca, penerbangan hari ini tertunda.")
                    ),
                    exercises = bab81Stage2Part1Exercises,
                    exercisesPart1 = bab81Stage2Part1Exercises,
                    exercisesPart2 = bab81Stage2Part2Exercises
                ),
                Lesson(
                    id = "u81_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 81",
                    subtitle = "Kosakata 及时, 降价, 降落, dan 旅客",
                    grammarNote = "Ketepatan waktu, promo tiket & pendaratan: 及时 (jíshí - tepat waktu/segera), 降价 (jiàngjià - turun harga), 降落 (jiàngluò - mendarat), 旅客 (lǚkè - pelancong). Gunakan 趁着 untuk memanfaatkan momentum perjalanan.",
                    newWords = listOf(
                        Word("w81_9", "及时", "jíshí", "Tepat waktu / segera", "Keterangan", "航班变动时，公司会及时通知乘客。", "Hángbān biàndòng shí, gōngsī huì jíshí tōngzhī chéngkè.", "Saat jadwal berubah, maskapai segera memberi tahu penumpang."),
                        Word("w81_10", "降价", "jiàngjià", "Turun harga / diskon", "Kerja", "趁着机票降价，我们赶紧提前订吧。", "Chènzhe jīpiào jiàngjià, wǒmen gǎnjǐn tíqián dìng ba.", "Mumpung tiket turun harga, ayo pesan lebih awal."),
                        Word("w81_11", "降落", "jiàngluò", "Mendarat", "Kerja", "飞机刚刚在机场安全降落了。", "Fēijī gānggāng zài jīchǎng ānquán jiàngluò le.", "Pesawat baru saja mendarat selamat di bandara."),
                        Word("w81_12", "旅客", "lǚkè", "Pelancong / penumpang", "Benda", "候机大厅里有很多来自各国的旅客。", "Hòujī dàtīng lǐ yǒu hěnduō láizì gèguó de lǚkè.", "Di ruang tunggu bandara ada banyak pelancong mancanegara.")
                    ),
                    exercises = bab81Stage3Part1Exercises,
                    exercisesPart1 = bab81Stage3Part1Exercises,
                    exercisesPart2 = bab81Stage3Part2Exercises
                ),
                Lesson(
                    id = "u81_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 81",
                    subtitle = "Kosakata 落, 签证, 取, dan 取消",
                    grammarNote = "Dokumen perjalanan & penanganan kendala: 落 (luò - jatuh/tertinggal), 签证 (qiānzhèng - visa), 取 (qǔ - mengambil), 取消 (qǔxiāo - membatalkan). Padukan 顺便 untuk rencana tambahan yang efisien.",
                    newWords = listOf(
                        Word("w81_13", "落", "luò", "Jatuh / tertinggal", "Kerja", "别把护照落在飞机上了。", "Bié bǎ hùzhào luò zài fēijī shàng le.", "Jangan sampai paspor tertinggal di pesawat."),
                        Word("w81_14", "签证", "qiānzhèng", "Visa", "Benda", "出国旅游需要提前办理签证。", "Chūguó lǚyóu xūyào tíqián bànlǐ qiānzhèng.", "Berwisata ke luar negeri harus mengurus visa lebih awal."),
                        Word("w81_15", "取", "qǔ", "Mengambil", "Kerja", "下飞机后，我们先去取行李。", "Xià fēijī hòu, wǒmen xiān qù qǔ xíngli.", "Setelah turun pesawat, kita ambil bagasi dulu."),
                        Word("w81_16", "取消", "qǔxiāo", "Membatalkan", "Kerja", "由于暴雨天气，今晚的航班被取消了。", "Yóuyú bàoyǔ tiānqì, jīnwǎn de hángbān bèi qǔxiāo le.", "Karena hujan badai, penerbangan malam ini dibatalkan.")
                    ),
                    exercises = bab81Stage4Part1Exercises,
                    exercisesPart1 = bab81Stage4Part1Exercises,
                    exercisesPart2 = bab81Stage4Part2Exercises
                ),
                Lesson(
                    id = "u81_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 81",
                    subtitle = "Kosakata 入住, 推迟, 转机, dan 座位",
                    grammarNote = "Sintesis perjalanan jarak jauh & akomodasi: 入住 (rùzhù - check-in hotel), 推迟 (tuīchí - menunda), 转机 (zhuǎnjī - transit pesawat), 座位 (zuòwèi - kursi).",
                    newWords = listOf(
                        Word("w81_17", "入住", "rùzhù", "Check-in hotel", "Kerja", "我们下午两点到酒店办理入住。", "Wǒmen xiàwǔ liǎngdiǎn dào jiǔdiàn bànlǐ rùzhù.", "Kami tiba di hotel pukul 2 siang untuk check-in."),
                        Word("w81_18", "推迟", "tuīchí", "Menunda", "Kerja", "由于天气不好，起飞时间推迟了一小时。", "Yóuyú tiānqì bù hǎo, qǐfēi shíjiān tuīchí le yì xiǎoshí.", "Karena cuaca buruk, waktu terbang ditunda satu jam."),
                        Word("w81_19", "转机", "zhuǎnjī", "Transit pesawat", "Kerja", "这次去欧洲我们要在新加坡转机。", "Zhècì qù Ōuzhōu wǒmen yào zài Xīnjiāpō zhuǎnjī.", "Ke Eropa kali ini kami harus transit di Singapura."),
                        Word("w81_20", "座位", "zuòwèi", "Kursi / tempat duduk", "Benda", "请问我可以选一个靠窗的座位吗？", "Qǐngwèn wǒ kěyǐ xuǎn yígè kàochuāng de zuòwèi ma?", "Permisi, bolehkah saya memilih kursi dekat jendela?")
                    ),
                    exercises = bab81Stage5Part1Exercises,
                    exercisesPart1 = bab81Stage5Part1Exercises,
                    exercisesPart2 = bab81Stage5Part2Exercises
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
                PathNode("u82_n1", "Kecepatan & Jalan Raya", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u82_l1"),
                PathNode("u82_n2", "Kereta, Macet & Tol", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u82_l2"),
                PathNode("u82_n3", "Lalu Lintas & Cepat Saji", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u82_l3"),
                PathNode("u82_n4", "Persimpangan & Parkir", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u82_l4"),
                PathNode("u82_n5", "Area Parkir & Kelancaran", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u82_l5"),
                PathNode("u82_n6", "Kuis Cerita Bab 82", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u82_l1"),
                PathNode("u82_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u82_l1"),
                PathNode("u82_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u82_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u82_l1",
                    title = "Fondasi Kosakata Inti Bab 82",
                    subtitle = "Kosakata 车速, 车位, 道路, dan 电动车",
                    grammarNote = "Kepatuhan berkendara & arah jalan: 车速 (chēsù - kecepatan kendaraan), 车位 (chēwèi - slot parkir), 道路 (dàolù - jalan raya), 电动车 (diàndòngchē - kendaraan listrik). Gunakan 禁止... untuk larangan lalu lintas.",
                    newWords = listOf(
                        Word("w82_1", "车速", "chēsù", "Kecepatan kendaraan", "Benda", "下雨天路滑，请控制好车速。", "Xiàyǔ tiān lù huá, qǐng kòngzhì hǎo chēsù.", "Saat hujan jalan licin, harap kendalikan kecepatan."),
                        Word("w82_2", "车位", "chēwèi", "Tempat parkir", "Benda", "周末商场门口很难找到空车位。", "Zhōumò shāngchǎng ménkǒu hěn nán zhǎodào kōng chēwèi.", "Akhir pekan sulit mencari tempat parkir di depan mal."),
                        Word("w82_3", "道路", "dàolù", "Jalan / jalur", "Benda", "这座城市的道路非常宽阔干净。", "Zhè zuò chéngshì de dàolù fēicháng kuānkuò gānjìng.", "Jalan di kota ini sangat lebar dan bersih."),
                        Word("w82_4", "电动车", "diàndòngchē", "Kendaraan listrik", "Benda", "骑电动车上班比开车更环保。", "Qí diàndòngchē shàngbān bǐ kāichē gèng huánbǎo.", "Naik kendaraan listrik ke kantor lebih ramah lingkungan.")
                    ),
                    exercises = bab82Stage1Part1Exercises,
                    exercisesPart1 = bab82Stage1Part1Exercises,
                    exercisesPart2 = bab82Stage1Part2Exercises
                ),
                Lesson(
                    id = "u82_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 82",
                    subtitle = "Kosakata 动车, 堵车, 高速, dan 公路",
                    grammarNote = "Perbandingan moda & kondisi jalan: 动车 (dòngchē - kereta cepat), 堵车 (dǔchē - macet), 高速 (gāosù - kecepatan tinggi), 公路 (gōnglù - jalan raya). Gunakan 差点儿 untuk kejadian nyaris di jalan.",
                    newWords = listOf(
                        Word("w82_5", "动车", "dòngchē", "Kereta cepat", "Benda", "坐动车比开车更方便更快捷。", "Zuò dòngchē bǐ kāichē gèng fāngbiàn gèng kuàijié.", "Naik kereta cepat lebih praktis dan cepat daripada menyetir."),
                        Word("w82_6", "堵车", "dǔchē", "Macet lalu lintas", "Kerja", "今天早上路上堵车，我差点儿迟到了。", "Jīntiān zǎoshang lùshang dǔchē, wǒ chàdiǎnr chídào le.", "Pagi ini macet, saya nyaris terlambat."),
                        Word("w82_7", "高速", "gāosù", "Kecepatan tinggi", "Sifat", "高速公路让城市之间的交通更方便。", "Gāosù gōnglù ràng chéngshì zhījiān de jiāotōng gèng fāngbiàn.", "Jalan tol membuat transportasi antarkota lebih mudah."),
                        Word("w82_8", "公路", "gōnglù", "Jalan raya", "Benda", "沿着海边的那条公路风景非常美。", "Yánzhe hǎibiān de nà tiáo gōnglù fēngjǐng fēicháng měi.", "Jalan raya di sepanjang pantai itu pemandangannya indah.")
                    ),
                    exercises = bab82Stage2Part1Exercises,
                    exercisesPart1 = bab82Stage2Part1Exercises,
                    exercisesPart2 = bab82Stage2Part2Exercises
                ),
                Lesson(
                    id = "u82_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 82",
                    subtitle = "Kosakata 交通, 街道, 快餐, dan 快速",
                    grammarNote = "Transportasi kota & ritme modern: 交通 (jiāotōng - lalu lintas), 街道 (jiēdào - jalan kota), 快餐 (kuàicān - makanan cepat saji), 快速 (kuàisù - cepat/kilat).",
                    newWords = listOf(
                        Word("w82_9", "交通", "jiāotōng", "Lalu lintas", "Benda", "每个人都必须遵守交通规则。", "Měigè rén dōu bìxū zūnshǒu jiāotōng guīzé.", "Setiap orang wajib mematuhi aturan lalu lintas."),
                        Word("w82_10", "街道", "jiēdào", "Jalan kota", "Benda", "那条老街道两边有很多特色小店。", "Nà tiáo lǎo jiēdào liǎngbiān yǒu hěnduō tèsè xiǎodiàn.", "Di kedua sisi jalan tua itu banyak toko khas."),
                        Word("w82_11", "快餐", "kuàicān", "Makanan cepat saji", "Benda", "快餐虽然方便，但是不宜经常吃。", "Kuàicān suīrán fāngbiàn, dànshì bùyí jīngcháng chī.", "Walau cepat saji praktis, sebaiknya jangan sering dimakan."),
                        Word("w82_12", "快速", "kuàisù", "Cepat / kilat", "Sifat", "现代交通网络正在快速发展。", "Xiàndài jiāotōng wǎngluò zhèngzài kuàisù fāzhǎn.", "Jaringan transportasi modern berkembang sangat pesat.")
                    ),
                    exercises = bab82Stage3Part1Exercises,
                    exercisesPart1 = bab82Stage3Part1Exercises,
                    exercisesPart2 = bab82Stage3Part2Exercises
                ),
                Lesson(
                    id = "u82_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 82",
                    subtitle = "Kosakata 十字路口, 速度, 停, dan 停车",
                    grammarNote = "Navigasi persimpangan & berhenti: 十字路口 (shízìlùkǒu - persimpangan jalan), 速度 (sùdù - kecepatan), 停 (tíng - berhenti), 停车 (tíngchē - parkir mobil).",
                    newWords = listOf(
                        Word("w82_13", "十字路口", "shízìlùkǒu", "Persimpangan jalan", "Benda", "在前面的十字路口左转就到医院。", "Zài qiánmiàn de shízìlùkǒu zuǒzhuǎn jiù dào yīyuàn.", "Belok kiri di perempatan depan langsung sampai rumah sakit."),
                        Word("w82_14", "速度", "sùdù", "Kecepatan", "Benda", "动车的运行速度非常快而且平稳。", "Dòngchē de yùnxíng sùdù fēicháng kuài érqiě píngwěn.", "Kecepatan kereta cepat sangat tinggi dan mulus."),
                        Word("w82_15", "停", "tíng", "Berhenti", "Kerja", "红灯亮时，所有车辆都必须停下来。", "Hóngdēng liàng shí, suǒyǒu chēliàng dōu bìxū tíng xiàlái.", "Saat lampu merah menyala, semua kendaraan wajib berhenti."),
                        Word("w82_16", "停车", "tíngchē", "Memarkir mobil", "Kerja", "这里路边禁止停车，请往前开。", "Zhèlǐ lùbiān jìnzhǐ tíngchē, qǐng wǎngqián kāi.", "Di pinggir jalan sini dilarang parkir, silakan maju.")
                    ),
                    exercises = bab82Stage4Part1Exercises,
                    exercisesPart1 = bab82Stage4Part1Exercises,
                    exercisesPart2 = bab82Stage4Part2Exercises
                ),
                Lesson(
                    id = "u82_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 82",
                    subtitle = "Kosakata 停车场, 停止, 通, dan 晚安",
                    grammarNote = "Sintesis parkir, kelancaran & salam malam: 停车场 (tíngchēchǎng - area parkir), 停止 (tíngzhǐ - menghentikan), 通 (tōng - tembus/lancar), 晚安 (wǎn’ān - selamat malam).",
                    newWords = listOf(
                        Word("w82_17", "停车场", "tíngchēchǎng", "Area parkir", "Benda", "超市右边有一个很大的停车场。", "Chāoshì yòubiān yǒu yígè hěn dà de tíngchēchǎng.", "Di sebelah kanan supermarket ada area parkir besar."),
                        Word("w82_18", "停止", "tíngzhǐ", "Berhenti / hentikan", "Kerja", "由于道路施工，这条线路暂时停止运行。", "Yóuyú dàolù shīgōng, zhè tiáo xiànlù zànshí tíngzhǐ yùnxíng.", "Karena perbaikan jalan, jalur ini sementara dihentikan."),
                        Word("w82_19", "通", "tōng", "Tembus / lancar", "Kerja", "这条新路直接通往国际机场。", "Zhè tiáo xīn lù zhíjiē tōng wǎng guójì jīchǎng.", "Jalan baru ini langsung tembus ke bandara internasional."),
                        Word("w82_20", "晚安", "wǎn’ān", "Selamat malam", "Kerja", "我已经安全到家了，晚安，早点休息。", "Wǒ yǐjīng ānquán dào jiā le, wǎn’ān, zǎodiǎn xiūxi.", "Saya sudah sampai rumah dengan selamat, selamat malam.")
                    ),
                    exercises = bab82Stage5Part1Exercises,
                    exercisesPart1 = bab82Stage5Part1Exercises,
                    exercisesPart2 = bab82Stage5Part2Exercises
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
                PathNode("u83_n1", "Tur, Lobi & Pemandu", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u83_l1"),
                PathNode("u83_n2", "Liburan & Pertunjukan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u83_l2"),
                PathNode("u83_n3", "Objek & Kawasan Wisata", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u83_l3"),
                PathNode("u83_n4", "Penginapan & Panorama", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u83_l4"),
                PathNode("u83_n5", "Foto Kenangan & Situs", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u83_l5"),
                PathNode("u83_n6", "Kuis Cerita Bab 83", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u83_l1"),
                PathNode("u83_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u83_l1"),
                PathNode("u83_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u83_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u83_l1",
                    title = "Fondasi Kosakata Inti Bab 83",
                    subtitle = "Kosakata 白酒, 参观, 大厅, dan 导游",
                    grammarNote = "Rekomendasi wisata & pemanduan: 白酒 (báijiǔ - arak putih tradisional), 参观 (cānguān - mengunjungi/tur), 大厅 (dàtīng - lobi/aula), 导游 (dǎoyóu - pemandu wisata). Gunakan 值得 + V untuk merekomendasikan destinasi.",
                    newWords = listOf(
                        Word("w83_1", "白酒", "báijiǔ", "Arak putih tradisional", "Benda", "晚宴上，爷爷品尝了一点当地白酒。", "Wǎnyàn shàng, yéye pǐncháng le yìdiǎn dāngdì báijiǔ.", "Saat jamuan malam, kakek mencicipi sedikit arak putih lokal."),
                        Word("w83_2", "参观", "cānguān", "Mengunjungi / tur", "Kerja", "这座历史博物馆非常值得一去参观。", "Zhèzuò lìshǐ bówùguǎn fēicháng zhídé yí qù cānguān.", "Museum sejarah ini sangat layak dikunjungi."),
                        Word("w83_3", "大厅", "dàtīng", "Lobi / aula", "Benda", "我们早上八点在酒店大厅集合。", "Wǒmen zǎoshang bādiǎn zài jiǔdiàn dàtīng jíhé.", "Kami berkumpul di lobi hotel pukul delapan pagi."),
                        Word("w83_4", "导游", "dǎoyóu", "Pemandu wisata", "Profesi", "导游热情地给我们讲解古城历史。", "Dǎoyóu rèqíng de gěi wǒmen jiǎngjiě gǔchéng lìshǐ.", "Pemandu wisata ramah menjelaskan sejarah kota kuno.")
                    ),
                    exercises = bab83Stage1Part1Exercises,
                    exercisesPart1 = bab83Stage1Part1Exercises,
                    exercisesPart2 = bab83Stage1Part2Exercises
                ),
                Lesson(
                    id = "u83_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 83",
                    subtitle = "Kosakata 度假, 风景, 观看, dan 寒假",
                    grammarNote = "Liburan & deskripsi lanskap: 度假 (dùjià - berlibur), 风景 (fēngjǐng - pemandangan), 观看 (guānkàn - menonton/menyaksikan), 寒假 (hánjià - liburan musim dingin). Padukan kata sifat 壮观, 迷人, 清澈.",
                    newWords = listOf(
                        Word("w83_5", "度假", "dùjià", "Berlibur", "Kerja", "今年夏天我们全家想去海边度假。", "Jīnnián xiàtiān wǒmen quánjiā xiǎng qù hǎibiān dùjià.", "Musim panas ini kami sekeluarga ingin berlibur ke pantai."),
                        Word("w83_6", "风景", "fēngjǐng", "Pemandangan", "Benda", "巴厘岛的自然风景非常迷人。", "Bālídǎo de zìrán fēngjǐng fēicháng mírén.", "Pemandangan alam Pulau Bali sangat mempesona."),
                        Word("w83_7", "观看", "guānkàn", "Menonton / menyaksikan", "Kerja", "晚上我们去剧院观看了传统演出。", "Wǎnshang wǒmen qù jùyuàn guānkàn le chuántǒng yǎnchū.", "Malam hari kami menonton pertunjukan tradisional di teater."),
                        Word("w83_8", "寒假", "hánjià", "Liburan musim dingin", "Waktu", "这个寒假我打算去哈尔滨滑雪。", "Zhège hánjià wǒ dǎsuàn qù Hā’ěrbīn huáxuě.", "Liburan musim dingin ini saya berencana ski ke Harbin.")
                    ),
                    exercises = bab83Stage2Part1Exercises,
                    exercisesPart1 = bab83Stage2Part1Exercises,
                    exercisesPart2 = bab83Stage2Part2Exercises
                ),
                Lesson(
                    id = "u83_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 83",
                    subtitle = "Kosakata 假日, 景点, 景区, dan 景色",
                    grammarNote = "Destinasi & etika wisata: 假日 (jiàrì - hari libur), 景点 (jǐngdiǎn - objek wisata), 景区 (jǐngqū - kawasan wisata), 景色 (jǐngsè - panorama).",
                    newWords = listOf(
                        Word("w83_9", "假日", "jiàrì", "Hari libur", "Waktu", "假日期间，各地旅游的人特别多。", "Jiàrì qījiān, gèdì lǚyóu de rén tèbié duō.", "Selama hari libur, wisatawan di berbagai tempat sangat ramai."),
                        Word("w83_10", "景点", "jǐngdiǎn", "Objek wisata", "Benda", "这个独特的景点每年吸引很多游客。", "Zhège dútè de jǐngdiǎn měinián xīyǐn hěnduō yóukè.", "Objek wisata unik ini menarik banyak wisatawan tiap tahun."),
                        Word("w83_11", "景区", "jǐngqū", "Kawasan wisata", "Benda", "这个景区里面提供免费观光车服务。", "Zhège jǐngqū lǐmiàn tígōng miǎnfèi guānguāngchē fúwù.", "Di dalam kawasan wisata ini tersedia bus wisata gratis."),
                        Word("w83_12", "景色", "jǐngsè", "Panorama / pemandangan", "Benda", "西湖的春天和秋天景色都非常迷人。", "Xīhú de chūntiān hé qiūtiān jǐngsè dōu fēicháng mírén.", "Panorama Danau Barat di musim semi dan gugur sangat indah.")
                    ),
                    exercises = bab83Stage3Part1Exercises,
                    exercisesPart1 = bab83Stage3Part1Exercises,
                    exercisesPart2 = bab83Stage3Part2Exercises
                ),
                Lesson(
                    id = "u83_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 83",
                    subtitle = "Kosakata 客厅, 旅馆, 旅行, dan 美景",
                    grammarNote = "Akomodasi & pengalaman perjalanan: 客厅 (kètīng - ruang tamu), 旅馆 (lǚguǎn - penginapan/hotel), 旅行 (lǚxíng - bepergian), 美景 (měijǐng - pemandangan indah).",
                    newWords = listOf(
                        Word("w83_13", "客厅", "kètīng", "Ruang tamu", "Benda", "这家民宿的客厅里有舒适的沙发。", "Zhèjiā mínsù de kètīng lǐ yǒu shūshì de shāfā.", "Di ruang tamu homestay ini ada sofa yang nyaman."),
                        Word("w83_14", "旅馆", "lǚguǎn", "Penginapan / hotel", "Benda", "车站附近这家小旅馆非常干净实惠。", "Chēzhàn fùjìn zhèjiā xiǎo lǚguǎn fēicháng gānjìng shíhuì.", "Penginapan kecil dekat stasiun ini bersih dan terjangkau."),
                        Word("w83_15", "旅行", "lǚxíng", "Bepergian / berwisata", "Kerja", "和好朋友一起旅行可以开阔眼界。", "Hé hǎopéngyou yìqǐ lǚxíng kěyǐ kāikuò yǎnjiè.", "Berwisata bersama sahabat dapat memperluas wawasan."),
                        Word("w83_16", "美景", "měijǐng", "Pemandangan indah", "Benda", "一路上的美景让我们忘记了疲劳。", "Yílù shàng de měijǐng ràng wǒmen wàngjì le píláo.", "Pemandangan indah di jalan membuat kami lupa lelah.")
                    ),
                    exercises = bab83Stage4Part1Exercises,
                    exercisesPart1 = bab83Stage4Part1Exercises,
                    exercisesPart2 = bab83Stage4Part2Exercises
                ),
                Lesson(
                    id = "u83_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 83",
                    subtitle = "Kosakata 拍, 暑假, 图片, dan 著名",
                    grammarNote = "Sintesis dokumentasi liburan & situs terkenal: 拍 (pāi - memotret), 暑假 (shǔjià - liburan musim panas), 图片 (túpiàn - gambar/foto), 著名 (zhùmíng - terkenal). Gunakan 过 untuk pengalaman masa lalu.",
                    newWords = listOf(
                        Word("w83_17", "拍", "pāi", "Memotret / menepuk", "Kerja", "旅游时我们拍了很多漂亮的照片。", "Lǚyóu shí wǒmen pāi le hěnduō piàoliang de zhàopiàn.", "Saat berwisata kami memotret banyak foto indah."),
                        Word("w83_18", "暑假", "shǔjià", "Liburan musim panas", "Waktu", "今年暑假我想参加国际夏令营。", "Jīnnián shǔjià wǒ xiǎng cānjiā guójì xiàlìngyíng.", "Liburan musim panas ini saya ingin ikut summer camp internasional."),
                        Word("w83_19", "图片", "túpiàn", "Gambar / foto", "Benda", "这本旅游指南上的图片很清晰。", "Zhè běn lǚyóu zhǐnán shàng de túpiàn hěn qīngxī.", "Gambar-gambar pada buku panduan wisata ini sangat jernih."),
                        Word("w83_20", "著名", "zhùmíng", "Terkenal / tersohor", "Sifat", "长城是世界著名的历史古迹。", "Chángchéng shì shìjiè zhùmíng de lìshǐ gǔjì.", "Tembok Besar adalah situs bersejarah terkenal di dunia.")
                    ),
                    exercises = bab83Stage5Part1Exercises,
                    exercisesPart1 = bab83Stage5Part1Exercises,
                    exercisesPart2 = bab83Stage5Part2Exercises
                )
            )
        )
    )
}
