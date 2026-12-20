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
                PathNode("u84_n1", "Akses Kota & Sewa", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u84_l1"),
                PathNode("u84_n2", "Dapur, Jendela & Desa", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u84_l2"),
                PathNode("u84_n3", "Sewa Rumah & Pinggiran", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u84_l3"),
                PathNode("u84_n4", "Fasilitas & Akses Masuk", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u84_l4"),
                PathNode("u84_n5", "Pusat Kota & Halaman", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u84_l5"),
                PathNode("u84_n6", "Kuis Cerita Bab 84", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u84_l1"),
                PathNode("u84_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u84_l1"),
                PathNode("u84_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u84_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u84_l1",
                    title = "Fondasi Kosakata Inti Bab 84",
                    subtitle = "Kosakata 便于, 城, 出口, dan 出租",
                    grammarNote = "Lokasi strategis & penyewaan properti: 便于 (biànyú - memudahkan), 城 (chéng - kota), 出口 (chūkǒu - pintu keluar), 出租 (chūzū - menyewakan). Gunakan 离...很近/很远 dan satuan bangunan 栋/层/套.",
                    newWords = listOf(
                        Word("w84_1", "便于", "biànyú", "Memudahkan", "Kerja", "这个小区离地铁很近，便于上班。", "Zhège xiǎoqū lí dìtiě hěn jìn, biànyú shàngbān.", "Komplek ini dekat MRT sehingga memudahkan berangkat kerja."),
                        Word("w84_2", "城", "chéng", "Kota", "Benda", "楼前有一个大广场，供城里人休息。", "Lóu qián yǒu yígè dà guǎngchǎng, gōng chéng lǐ rén xiūxi.", "Di depan gedung ada alun-alun besar untuk warga kota bersantai."),
                        Word("w84_3", "出口", "chūkǒu", "Pintu keluar", "Benda", "从地铁出口出来，就能看到这栋大楼。", "Cóng dìtiě chūkǒu chūlái, jiùnéng kàndào zhè dòng dàlóu.", "Keluar dari pintu MRT langsung terlihat gedung ini."),
                        Word("w84_4", "出租", "chūzū", "Menyewakan", "Kerja", "小区门口贴着一套房子出租的信息。", "Xiǎoqū ménkǒu tiē zhe yí tào fángzi chūzū de xìnxī.", "Di depan komplek tertempel info apartemen disewakan.")
                    ),
                    exercises = bab84Stage1Part1Exercises,
                    exercisesPart1 = bab84Stage1Part1Exercises,
                    exercisesPart2 = bab84Stage1Part2Exercises
                ),
                Lesson(
                    id = "u84_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 84",
                    subtitle = "Kosakata 厨房, 窗, 窗户, dan 村",
                    grammarNote = "Ruang dalam rumah & suasana desa: 厨房 (chúfáng - dapur), 窗 (chuāng - jendela), 窗户 (chuānghu - jendela rumah), 村 (cūn - desa). Perhatikan kalimat eksistensial 存现句 (窗边放着一张书桌).",
                    newWords = listOf(
                        Word("w84_5", "厨房", "chúfáng", "Dapur", "Benda", "新家的厨房很宽敞，设备也很齐全。", "Xīnjiā de chúfáng hěn kuānchǎng, shèbèi yě hěn qíquán.", "Dapur rumah baru ini luas dan peralatannya lengkap."),
                        Word("w84_6", "窗", "chuāng", "Jendela", "Benda", "书房窗边放着一张木头书桌。", "Shūfáng chuāng biān fàng zhe yì zhāng mùtou shūzhuō.", "Di dekat jendela ruang belajar diletakkan meja kayu."),
                        Word("w84_7", "窗户", "chuānghu", "Jendela rumah", "Benda", "出门之前别忘了把窗户关好。", "Chūmén zhīqián bié wàng le bǎ chuānghu guān hǎo.", "Sebelum keluar jangan lupa menutup jendela rapat."),
                        Word("w84_8", "村", "cūn", "Desa", "Benda", "这个小村空气清新，环境十分安静。", "Zhège xiǎo cūn kōngqì qīngxīn, huánjìng shífēn ānjìng.", "Desa kecil ini udaranya segar dan lingkungannya tenang.")
                    ),
                    exercises = bab84Stage2Part1Exercises,
                    exercisesPart1 = bab84Stage2Part1Exercises,
                    exercisesPart2 = bab84Stage2Part2Exercises
                ),
                Lesson(
                    id = "u84_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 84",
                    subtitle = "Kosakata 大量, 房东, 房租, dan 郊区",
                    grammarNote = "Sewa-menyewa & hunian pinggiran: 大量 (dàliàng - jumlah besar), 房东 (fángdōng - pemilik rumah), 房租 (fángzū - uang sewa), 郊区 (jiāoqū - pinggiran kota).",
                    newWords = listOf(
                        Word("w84_9", "大量", "dàliàng", "Jumlah besar", "Sifat", "这座城市在路边种了大量树木。", "Zhèzuò chéngshì zài lùbiān zhòng le dàliàng shùmù.", "Kota ini menanam pepohonan dalam jumlah besar di tepi jalan."),
                        Word("w84_10", "房东", "fángdōng", "Pemilik rumah", "Benda", "我们的房东非常热情，经常帮助我们。", "Wǒmen de fángdōng fēicháng rèqíng, jīngcháng bāngzhù wǒmen.", "Pemilik rumah kami sangat ramah dan sering membantu."),
                        Word("w84_11", "房租", "fángzū", "Uang sewa rumah", "Benda", "每个月初我都按时交房租。", "Měigè yuèchū wǒ dōu ànshí jiāo fángzū.", "Setiap awal bulan saya membayar uang sewa tepat waktu."),
                        Word("w84_12", "郊区", "jiāoqū", "Pinggiran kota", "Benda", "郊区空气很好，房租也比市中心便宜。", "Jiāoqū kōngqì hěn hǎo, fángzū yě bǐ shìzhōngxīn piányi.", "Udara di pinggiran kota bagus dan sewanya lebih murah.")
                    ),
                    exercises = bab84Stage3Part1Exercises,
                    exercisesPart1 = bab84Stage3Part1Exercises,
                    exercisesPart2 = bab84Stage3Part2Exercises
                ),
                Lesson(
                    id = "u84_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 84",
                    subtitle = "Kosakata 普遍, 入, 入口, dan 上门",
                    grammarNote = "Fasilitas umum & layanan rumah: 普遍 (pǔbiàn - umum/meluas), 入 (rù - masuk), 入口 (rùkǒu - pintu masuk), 上门 (shàngmén - datang ke rumah).",
                    newWords = listOf(
                        Word("w84_13", "普遍", "pǔbiàn", "Umum / meluas", "Sifat", "大城市里，高层公寓已经非常普遍。", "Dà chéngshì lǐ, gāocéng gōngyù yǐjīng fēicháng pǔbiàn.", "Di kota besar, apartemen bertingkat sudah sangat umum."),
                        Word("w84_14", "入", "rù", "Masuk", "Kerja", "外来访客入小区时需要登记信息。", "Wàilái fǎngkè rù xiǎoqū shí xūyào dēngjì xìnxī.", "Tamu yang masuk komplek wajib mendaftar data diri."),
                        Word("w84_15", "入口", "rùkǒu", "Pintu masuk", "Benda", "公园入口处立着一块地图牌。", "Gōngyuán rùkǒu chù lì zhe yí kuài dìtú pái.", "Di pintu masuk taman berdiri papan peta."),
                        Word("w84_16", "上门", "shàngmén", "Datang ke rumah", "Kerja", "洗衣机坏了，师傅可以上门维修。", "Xǐyījī huài le, shīfu kěyǐ shàngmén wéixiū.", "Mesin cuci rusak, teknisi bisa datang ke rumah memperbaiki.")
                    ),
                    exercises = bab84Stage4Part1Exercises,
                    exercisesPart1 = bab84Stage4Part1Exercises,
                    exercisesPart2 = bab84Stage4Part2Exercises
                ),
                Lesson(
                    id = "u84_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 84",
                    subtitle = "Kosakata 市区, 随便, 院子, dan 租",
                    grammarNote = "Sintesis lingkungan hunian & tata kota: 市区 (shìqū - pusat kota), 随便 (suíbiàn - santai/sesuka hati), 院子 (yuànzi - halaman rumah), 租 (zū - menyewa).",
                    newWords = listOf(
                        Word("w84_17", "市区", "shìqū", "Pusat kota", "Benda", "市区里有很多高楼和现代商场。", "Shìqū lǐ yǒu hěnduō gāolóu hé xiàndài shāngchǎng.", "Di pusat kota banyak gedung tinggi dan mal modern."),
                        Word("w84_18", "随便", "suíbiàn", "Santai / terserah", "Sifat", "到我家来请随便坐，别客气。", "Dào wǒ jiā lái qǐng suíbiàn zuò, bié kèqi.", "Datang ke rumah saya silakan duduk santai, jangan sungkan."),
                        Word("w84_19", "院子", "yuànzi", "Halaman rumah", "Benda", "奶奶家的院子里种着很多花草。", "Nǎinai jiā de yuànzi lǐ zhòng zhe hěnduō huācǎo.", "Di halaman rumah nenek tertanam banyak bunga dan tanaman."),
                        Word("w84_20", "租", "zū", "Menyewa", "Kerja", "大学毕业后，我在公司附近租了一间房。", "Dàxué bìyè hòu, wǒ zài gōngsī fùjìn zū le yì jiān fáng.", "Setelah lulus kuliah, saya menyewa satu kamar dekat kantor.")
                    ),
                    exercises = bab84Stage5Part1Exercises,
                    exercisesPart1 = bab84Stage5Part1Exercises,
                    exercisesPart2 = bab84Stage5Part2Exercises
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
                PathNode("u85_n1", "Utara, Timur & Arah", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u85_l1"),
                PathNode("u85_n2", "Samudra & Sungai Besar", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u85_l2"),
                PathNode("u85_n3", "Jarak, Selatan & Desa", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u85_l3"),
                PathNode("u85_n4", "Distrik, Hutan & Provinsi", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u85_l4"),
                PathNode("u85_n5", "Ibu Kota, Peta & Barat", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u85_l5"),
                PathNode("u85_n6", "Kuis Cerita Bab 85", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u85_l1"),
                PathNode("u85_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u85_l1"),
                PathNode("u85_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u85_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u85_l1",
                    title = "Fondasi Kosakata Inti Bab 85",
                    subtitle = "Kosakata 北部, 从中, 到底, dan 东部",
                    grammarNote = "Letak geografis & arah mata angin: 北部 (běibù - bagian utara), 从中 (cóngzhōng - dari antaranya), 到底 (dàodǐ - sebenarnya/sampai akhir), 东部 (dōngbù - bagian timur). Gunakan 位于... untuk menyatakan lokasi.",
                    newWords = listOf(
                        Word("w85_1", "北部", "běibù", "Bagian utara", "Benda", "冬天这个国家的北部非常寒冷。", "Dōngtiān zhè gè guójiā de běibù fēicháng hánlěng.", "Musim dingin bagian utara negara ini sangat dingin."),
                        Word("w85_2", "从中", "cóngzhōng", "Dari antaranya", "Keterangan", "我们从中学到了很多地理知识。", "Wǒmen cóngzhōng xuédào le hěnduō dìlǐ zhīshi.", "Kami belajar banyak pengetahuan geografi darinya."),
                        Word("w85_3", "到底", "dàodǐ", "Sebenarnya / akhir", "Keterangan", "从这里到海边到底有多远？", "Cóng zhèlǐ dào hǎibiān dàodǐ yǒu duō yuǎn?", "Sebenarnya seberapa jauh dari sini ke pantai?"),
                        Word("w85_4", "东部", "dōngbù", "Bagian timur", "Benda", "东部沿海地区的经济非常发达。", "Dōngbù yánhǎi dìqū de jīngjì fēicháng fādá.", "Perekonomian wilayah pesisir timur sangat maju.")
                    ),
                    exercises = bab85Stage1Part1Exercises,
                    exercisesPart1 = bab85Stage1Part1Exercises,
                    exercisesPart2 = bab85Stage1Part2Exercises
                ),
                Lesson(
                    id = "u85_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 85",
                    subtitle = "Kosakata 对面, 方面, 海洋, dan 江",
                    grammarNote = "Posisi spasial & perairan: 对面 (duìmiàn - seberang), 方面 (fāngmiàn - aspek/bidang), 海洋 (hǎiyáng - samudra), 江 (jiāng - sungai besar).",
                    newWords = listOf(
                        Word("w85_5", "对面", "duìmiàn", "Seberang / hadapan", "Benda", "我们学校的对面有一座大图书馆。", "Wǒmen xuéxiào de duìmiàn yǒu yí zuò dà túshūguǎn.", "Di seberang sekolah kami ada perpustakaan besar."),
                        Word("w85_6", "方面", "fāngmiàn", "Aspek / sisi", "Benda", "两座城市在气候和交通方面各有特点。", "Liǎng zuò chéngshì zài qìhòu hé jiāotōng fāngmiàn gèyǒu tèdiǎn.", "Kedua kota punya ciri khas dalam iklim dan transportasi."),
                        Word("w85_7", "海洋", "hǎiyáng", "Samudra / lautan", "Benda", "海洋占了地球表面的大部分面积。", "Hǎiyáng zhàn le dìqiú biǎomiàn de dàbùfen miànjī.", "Samudra menutupi sebagian besar permukaan bumi."),
                        Word("w85_8", "江", "jiāng", "Sungai besar", "Benda", "长江是中国最长的一条大江。", "Chángjiāng shì Zhōngguó zuì cháng de yì tiáo dà jiāng.", "Sungai Yangtze adalah sungai terpanjang di Tiongkok.")
                    ),
                    exercises = bab85Stage2Part1Exercises,
                    exercisesPart1 = bab85Stage2Part1Exercises,
                    exercisesPart2 = bab85Stage2Part2Exercises
                ),
                Lesson(
                    id = "u85_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 85",
                    subtitle = "Kosakata 距离, 南部, 农村, dan 期中",
                    grammarNote = "Pola jarak & bentang wilayah: 距离 (jùlí - jarak), 南部 (nánbù - bagian selatan), 农村 (nóngcūn - pedesaan), 期中 (qīzhōng - tengah semester). Gunakan 从A到B大约有...公里.",
                    newWords = listOf(
                        Word("w85_9", "距离", "jùlí", "Jarak", "Benda", "从雅加达到万隆的距离大约一百五十公里。", "Cóng Yǎjiādá dào Wànlóng de jùlí dàyuē yìbǎiwǔshí gōnglǐ.", "Jarak Jakarta ke Bandung sekitar 150 kilometer."),
                        Word("w85_10", "南部", "nánbù", "Bagian selatan", "Benda", "南部地区气候温暖，四季如春。", "Nánbù dìqū qìhòu wēnnuǎn, sìjì rúchūn.", "Wilayah selatan iklimnya hangat sepanjang tahun."),
                        Word("w85_11", "农村", "nóngcūn", "Pedesaan", "Benda", "近几年，农村的变化非常大。", "Jìn jǐ nián, nóngcūn de biànhuà fēicháng dà.", "Beberapa tahun terakhir, perubahan pedesaan sangat besar."),
                        Word("w85_12", "期中", "qīzhōng", "Tengah semester", "Waktu", "下周就是我们的地理期中考试了。", "Xiàzhōu jiù shì wǒmen de dìlǐ qīzhōng kǎoshì le.", "Minggu depan ujian tengah semester geografi kami.")
                    ),
                    exercises = bab85Stage3Part1Exercises,
                    exercisesPart1 = bab85Stage3Part1Exercises,
                    exercisesPart2 = bab85Stage3Part2Exercises
                ),
                Lesson(
                    id = "u85_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 85",
                    subtitle = "Kosakata 前方, 区, 森林, dan 省",
                    grammarNote = "Pembagian administratif & ekosistem alam: 前方 (qiánfāng - depan), 区 (qū - distrik/wilayah), 森林 (sēnlín - hutan), 省 (shěng - provinsi). Padukan 属于... dan 靠近....",
                    newWords = listOf(
                        Word("w85_13", "前方", "qiánfāng", "Bagian depan", "Benda", "前方道路正在施工，请小心驾驶。", "Qiánfāng dàolù zhèngzài shīgōng, qǐng xiǎoxīn jiàshǐ.", "Jalan di depan sedang diperbaiki, harap hati-hati."),
                        Word("w85_14", "区", "qū", "Distrik / wilayah", "Benda", "这所大学属于城市的文化教育区。", "Zhè suǒ dàxué shǔyú chéngshì de wénhuà jiàoyù qū.", "Universitas ini termasuk distrik budaya dan pendidikan."),
                        Word("w85_15", "森林", "sēnlín", "Hutan", "Benda", "这片热带森林里生活着很多野生动物。", "Zhè piàn rèdài sēnlín lǐ shēnghuó zhe hěnduō yěshēng dòngwù.", "Di hutan tropis ini hidup banyak satwa liar."),
                        Word("w85_16", "省", "shěng", "Provinsi", "Benda", "云南省风景优美，民族文化非常丰富。", "Yúnnán shěng fēngjǐng yōuměi, mínzú wénhuà fēicháng fēngfù.", "Provinsi Yunnan indah dan kaya budaya etnis.")
                    ),
                    exercises = bab85Stage4Part1Exercises,
                    exercisesPart1 = bab85Stage4Part1Exercises,
                    exercisesPart2 = bab85Stage4Part2Exercises
                ),
                Lesson(
                    id = "u85_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 85",
                    subtitle = "Kosakata 首都, 图, 西部, dan 中年",
                    grammarNote = "Sintesis geografi & demografi: 首都 (shǒudū - ibu kota), 图 (tú - peta/gambar), 西部 (xībù - bagian barat), 中年 (zhōngnián - paruh baya).",
                    newWords = listOf(
                        Word("w85_17", "首都", "shǒudū", "Ibu kota", "Benda", "北京是中国的首都，历史非常悠久。", "Běijīng shì Zhōngguó de shǒudū, lìshǐ fēicháng yōujiǔ.", "Beijing adalah ibu kota Tiongkok yang bersejarah panjang."),
                        Word("w85_18", "图", "tú", "Peta / gambar", "Benda", "看这张地铁路线图，我们在下站下车。", "Kàn zhè zhāng dìtiě lùxiàn tú, wǒmen zài xià zhàn xiàchē.", "Lihat peta rute MRT ini, kita turun di stasiun depan."),
                        Word("w85_19", "西部", "xībù", "Bagian barat", "Benda", "西部地区有壮观的高山和沙漠风景。", "Xībù dìqū yǒu zhuàngguān de gāoshān hé shāmò fēngjǐng.", "Wilayah barat punya pegunungan tinggi dan gurun megah."),
                        Word("w85_20", "中年", "zhōngnián", "Usia paruh baya", "Benda", "很多中年人喜欢周末爬山保持健康。", "Hěnduō zhōngnián rén xǐhuan zhōumò páshān bǎochí jiànkāng.", "Banyak orang paruh baya suka mendaki gunung akhir pekan.")
                    ),
                    exercises = bab85Stage5Part1Exercises,
                    exercisesPart1 = bab85Stage5Part1Exercises,
                    exercisesPart2 = bab85Stage5Part2Exercises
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
                PathNode("u86_n1", "Gejala & Suntikan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u86_l1"),
                PathNode("u86_n2", "Perawat & Batuk", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u86_l2"),
                PathNode("u86_n3", "Kulit & Kebugaran Tubuh", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u86_l3"),
                PathNode("u86_n4", "Cek Medis & Suhu Tubuh", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u86_l4"),
                PathNode("u86_n5", "Nyeri, Darah & Jantung", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u86_l5"),
                PathNode("u86_n6", "Kuis Cerita Bab 86", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u86_l1"),
                PathNode("u86_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u86_l1"),
                PathNode("u86_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u86_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u86_l1",
                    title = "Fondasi Kosakata Inti Bab 86",
                    subtitle = "Kosakata 鼻子, 打针, 肚子, dan 感",
                    grammarNote = "Keluhan kesehatan & saran medis: 鼻子 (bízi - hidung), 打针 (dǎzhēn - disuntik), 肚子 (dùzi - perut), 感 (gǎn - rasa/sensasi). Gunakan 动词 + 得 + 很厉害 untuk intensitas gejala dan 千万别 untuk pantangan.",
                    newWords = listOf(
                        Word("w86_1", "鼻子", "bízi", "Hidung", "Benda", "今天我感冒了，鼻子非常不舒服。", "Jīntiān wǒ gǎnmào le, bízi fēicháng bù shūfu.", "Hari ini saya flu sehingga hidung sangat tidak nyaman."),
                        Word("w86_2", "打针", "dǎzhēn", "Disuntik / vaksin", "Kerja", "医生说不用打针，按时吃药多休息就行。", "Yīshēng shuō búyòng dǎzhēn, ànshí chīyào duō xiūxi jiù xíng.", "Dokter bilang tidak perlu suntik, cukup minum obat dan istirahat."),
                        Word("w86_3", "肚子", "dùzi", "Perut", "Benda", "我肚子疼得很厉害，最好去医院检查。", "Wǒ dùzi téng de hěn lìhai, zuìhǎo qù yīyuàn jiǎnchá.", "Perut saya sakit parah, sebaiknya periksa ke rumah sakit."),
                        Word("w86_4", "感", "gǎn", "Rasa / perasaan", "Akhiran", "坚持锻炼能带来轻松感并增强免疫力。", "Jiānchí duànliàn néng dàilái qīngsōng gǎn bìng zēngqiáng miǎnyìlì.", "Rutin olahraga memberi rasa segar dan meningkatkan imun.")
                    ),
                    exercises = bab86Stage1Part1Exercises,
                    exercisesPart1 = bab86Stage1Part1Exercises,
                    exercisesPart2 = bab86Stage1Part2Exercises
                ),
                Lesson(
                    id = "u86_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 86",
                    subtitle = "Kosakata 胳膊, 护士, 咳, dan 咳嗽",
                    grammarNote = "Perawatan klinis & gejala pernapasan: 胳膊 (gēbo - lengan), 护士 (hùshi - perawat), 咳 (ké - batuk), 咳嗽 (késou - batuk-batuk). Gunakan 尽量少 untuk anjuran membatasi pantangan.",
                    newWords = listOf(
                        Word("w86_5", "胳膊", "gēbo", "Lengan", "Benda", "他昨天运动时不小心碰伤了右胳膊。", "Tā zuótiān yùndòng shí bùxiǎoxīn pèngshāng le yòu gēbo.", "Kemarin saat olahraga ia tak sengaja melukai lengan kanannya."),
                        Word("w86_6", "护士", "hùshi", "Perawat", "Profesi", "这家医院的护士非常耐心地照顾病人。", "Zhèjiā yīyuàn de hùshi fēicháng nàixīn de zhàogu bìngrén.", "Perawat di rumah sakit ini sangat sabar merawat pasien."),
                        Word("w86_7", "咳", "ké", "Batuk", "Kerja", "昨晚他咳得很厉害，几乎没睡好。", "Zuówǎn tā ké de hěn lìhai, jīhū méi shuìhǎo.", "Semalam dia batuk sangat parah hingga hampir tak bisa tidur."),
                        Word("w86_8", "咳嗽", "késou", "Batuk-batuk", "Kerja", "咳嗽时要多喝温水，尽量少喝冰饮料。", "Késou shí yào duō hē wēnshuǐ, jǐnliàngshǎo hē bīng yǐnliào.", "Saat batuk banyak minum air hangat dan kurangi minuman dingin.")
                    ),
                    exercises = bab86Stage2Part1Exercises,
                    exercisesPart1 = bab86Stage2Part1Exercises,
                    exercisesPart2 = bab86Stage2Part2Exercises
                ),
                Lesson(
                    id = "u86_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 86",
                    subtitle = "Kosakata 内心, 皮肤, 全身, dan 身",
                    grammarNote = "Keseimbangan batin & kebugaran fisik: 内心 (nèixīn - hati/batin), 皮肤 (pífū - kulit), 全身 (quánshēn - seluruh tubuh), 身 (shēn - tubuh/setelan).",
                    newWords = listOf(
                        Word("w86_9", "内心", "nèixīn", "Hati / batin", "Benda", "保持内心平静对身体健康很重要。", "Bǎochí nèixīn píngjìng duì shēntǐ jiànkāng hěn zhòngyào.", "Menjaga ketenangan batin sangat penting bagi kesehatan."),
                        Word("w86_10", "皮肤", "pífū", "Kulit", "Benda", "多喝水和吃水果能让皮肤保持健康。", "Duō hē shuǐ hé chī shuǐguǒ néng ràng pífū bǎochí jiànkāng.", "Banyak minum air dan buah membuat kulit tetap sehat."),
                        Word("w86_11", "全身", "quánshēn", "Seluruh tubuh", "Benda", "发烧时感觉全身没有力气，很想休息。", "Fāshāo shí gǎnjué quánshēn méiyǒu lìqi, hěn xiǎng xiūxi.", "Saat demam seluruh tubuh terasa lemah dan ingin istirahat."),
                        Word("w86_12", "身", "shēn", "Tubuh / setelan", "Benda", "晨跑半小时后，我出了一身汗。", "Chénpǎo bàn xiǎoshí hòu, wǒ chūle yì shēn hàn.", "Setelah lari pagi setengah jam, seluruh tubuh berkeringat.")
                    ),
                    exercises = bab86Stage3Part1Exercises,
                    exercisesPart1 = bab86Stage3Part1Exercises,
                    exercisesPart2 = bab86Stage3Part2Exercises
                ),
                Lesson(
                    id = "u86_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 86",
                    subtitle = "Kosakata 受伤, 体检, 体温, dan 体重",
                    grammarNote = "Pencegahan cedera & pemeriksaan rutin: 受伤 (shòushāng - terluka), 体检 (tǐjiǎn - pemeriksaan medis), 体温 (tǐwēn - suhu tubuh), 体重 (tǐzhòng - berat badan).",
                    newWords = listOf(
                        Word("w86_13", "受伤", "shòushāng", "Terluka / cedera", "Kerja", "运动前做好热身，才不容易受伤。", "Yùndòng qián zuò hǎo rèshēn, cái bù róngyì shòushāng.", "Lakukan pemanasan sebelum olahraga agar tak mudah cedera."),
                        Word("w86_14", "体检", "tǐjiǎn", "Pemeriksaan medis", "Kerja", "我们公司每年都安排员工定期体检。", "Wǒmen gōngsī měinián dōu ānpái yuángōng dìngqī tǐjiǎn.", "Perusahaan kami rutin mengadakan cek kesehatan karyawan tiap tahun."),
                        Word("w86_15", "体温", "tǐwēn", "Suhu tubuh", "Benda", "护士刚帮我量了体温，一切正常。", "Hùshi gāng bāng wǒ liáng le tǐwēn, yíqiè zhèngcháng.", "Perawat baru mengukur suhu tubuh saya, semua normal."),
                        Word("w86_16", "体重", "tǐzhòng", "Berat badan", "Benda", "合理饮食和运动有助于保持健康体重。", "Hélǐ yǐnshí hé yùndòng yǒuzhùyú bǎochí jiànkāng tǐzhòng.", "Pola makan seimbang dan olahraga menjaga berat badan ideal.")
                    ),
                    exercises = bab86Stage4Part1Exercises,
                    exercisesPart1 = bab86Stage4Part1Exercises,
                    exercisesPart2 = bab86Stage4Part2Exercises
                ),
                Lesson(
                    id = "u86_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 86",
                    subtitle = "Kosakata 痛, 吸, 血, dan 心",
                    grammarNote = "Sintesis gejala nyeri & organ vital: 痛 (tòng - sakit/perih), 吸 (xī - menghirup), 血 (xiě - darah), 心 (xīn - jantung/hati).",
                    newWords = listOf(
                        Word("w86_17", "痛", "tòng", "Sakit / perih", "Sifat", "如果牙齿痛得厉害，请赶紧去看牙医。", "Rúguǒ yáchǐ tòng de lìhai, qǐng gǎnjǐn qù kàn yáyī.", "Jika gigi sakit parah, segera periksa ke dokter gigi."),
                        Word("w86_18", "吸", "xī", "Menghirup", "Kerja", "早晨在公园吸一口新鲜空气真舒服。", "Zǎochén zài gōngyuán xī yì kǒu xīnxiān kōngqì zhēn shūfu.", "Pagi di taman menghirup udara segar terasa sangat nyaman."),
                        Word("w86_19", "血", "xiě", "Darah", "Benda", "他的手指不小心划破，流了一点血。", "Tā de shǒuzhǐ bùxiǎoxīn huápò, liú le yìdiǎn xiě.", "Jarinya tak sengaja tergores dan mengeluarkan sedikit darah."),
                        Word("w86_20", "心", "xīn", "Jantung / hati", "Benda", "规律运动对保护心和血管很有益处。", "Guīlǜ yùndòng duì bǎohù xīn hé xuèguǎn hěn yǒu yìchù.", "Olahraga teratur sangat bermanfaat bagi jantung dan pembuluh darah.")
                    ),
                    exercises = bab86Stage5Part1Exercises,
                    exercisesPart1 = bab86Stage5Part1Exercises,
                    exercisesPart2 = bab86Stage5Part2Exercises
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
                PathNode("u87_n1", "Kompetisi & Tim Inti", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u87_l1"),
                PathNode("u87_n2", "Pemain, Keringat & Aksi", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u87_l2"),
                PathNode("u87_n3", "Kebugaran, Gym & Voli", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u87_l3"),
                PathNode("u87_n4", "Rekor, Kekuatan & Suporter", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u87_l4"),
                PathNode("u87_n5", "Sportivitas & Kemenangan", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u87_l5"),
                PathNode("u87_n6", "Kuis Cerita Bab 87", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u87_l1"),
                PathNode("u87_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u87_l1"),
                PathNode("u87_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u87_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u87_l1",
                    title = "Fondasi Kosakata Inti Bab 87",
                    subtitle = "Kosakata 参赛, 打败, 大赛, dan 队",
                    grammarNote = "Partisipasi & hasil pertandingan: 参赛 (cānsài - ikut bertanding), 打败 (dǎbài - mengalahkan), 大赛 (dàsài - kejuaraan besar), 队 (duì - tim/regu). Padukan ungkapan sportivitas 加油, 重在参与, 不放弃.",
                    newWords = listOf(
                        Word("w87_1", "参赛", "cānsài", "Ikut bertanding", "Kerja", "今年有数百名年轻选手报名参赛。", "Jīnnián yǒu shùbǎi míng niánqīng xuǎnshǒu bàomíng cānsài.", "Tahun ini ratusan atlet muda mendaftar ikut bertanding."),
                        Word("w87_2", "打败", "dǎbài", "Mengalahkan", "Kerja", "我们队成功打败对手，获得了冠军。", "Wǒmen duì chénggōng dǎbài duìshǒu, huòdé le guànjūn.", "Tim kami berhasil mengalahkan lawan dan meraih juara."),
                        Word("w87_3", "大赛", "dàsài", "Kejuaraan besar", "Benda", "这场国际体育大赛将于下月在体育场举行。", "Zhèchǎng guójì tǐyù dàsài jiāngyú xiàyuè zài tǐyùchǎng jǔxíng.", "Kejuaraan olahraga internasional ini digelar bulan depan."),
                        Word("w87_4", "队", "duì", "Tim / regu", "Benda", "我们国家队直到最后一秒也不放弃。", "Wǒmen guójiā duì zhídào zuìhòu yì miǎo yě bú fàngqì.", "Tim nasional kami tak pernah menyerah hingga detik terakhir.")
                    ),
                    exercises = bab87Stage1Part1Exercises,
                    exercisesPart1 = bab87Stage1Part1Exercises,
                    exercisesPart2 = bab87Stage1Part2Exercises
                ),
                Lesson(
                    id = "u87_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 87",
                    subtitle = "Kosakata 队员, 汗, 活, dan 活动",
                    grammarNote = "Kekompakan tim & aktivitas bugar: 队员 (duìyuán - anggota tim), 汗 (hàn - keringat), 活 (huó - hidup/lincah), 活动 (huódòng - aktivitas/bergerak). Gunakan 通过锻炼... untuk manfaat kebugaran.",
                    newWords = listOf(
                        Word("w87_5", "队员", "duìyuán", "Anggota tim", "Benda", "队员们互相鼓励，配合得越来越默契。", "Duìyuán men hùxiāng gǔlì, pèihé de yuèláiyuè mòqì.", "Para anggota tim saling menyemangati dan makin kompak."),
                        Word("w87_6", "汗", "hàn", "Keringat", "Benda", "虽然满头大汗，大家依然笑得很开心。", "Suīrán mǎntóu dà hàn, dàjiā yīrán xiào de hěn kāixīn.", "Meski berkeringat deras, semua tetap tersenyum bahagia."),
                        Word("w87_7", "活", "huó", "Hidup / lincah", "Kerja", "通过锻炼身体，我们活得更加健康快乐。", "Tōngguò duànliàn shēntǐ, wǒmen huó de gèngjiā jiànkāng kuàilè.", "Dengan berolahraga, kita hidup lebih sehat dan bahagia."),
                        Word("w87_8", "活动", "huódòng", "Aktivitas / bergerak", "Kerja", "坐久了要站起来活动一下筋骨。", "Zuò jiǔ le yào zhàn qǐlái huódòng yíxià jīngǔ.", "Duduk lama perlu berdiri menggerakkan badan.")
                    ),
                    exercises = bab87Stage2Part1Exercises,
                    exercisesPart1 = bab87Stage2Part1Exercises,
                    exercisesPart2 = bab87Stage2Part2Exercises
                ),
                Lesson(
                    id = "u87_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 87",
                    subtitle = "Kosakata 加上, 健身, 健身房, dan 排球",
                    grammarNote = "Latihan kebugaran & cabang bola: 加上 (jiāshàng - ditambah lagi), 健身 (jiànshēn - kebugaran/fitness), 健身房 (jiànshēnfáng - gym), 排球 (páiqiú - bola voli).",
                    newWords = listOf(
                        Word("w87_9", "加上", "jiāshàng", "Ditambah lagi", "Sambung", "坚持健身，加上充足睡眠，身体会更棒。", "Jiānchí jiànshēn, jiāshàng chōngzú shuìmián, shēntǐ huì gèng bàng.", "Rutin fitness ditambah tidur cukup membuat tubuh prima."),
                        Word("w87_10", "健身", "jiànshēn", "Olahraga kebugaran", "Kerja", "通过坚持健身，他的精力比以前更充沛。", "Tōngguò jiānchí jiànshēn, tā de jīnglì bǐ yǐqián gèng chōngpèi.", "Melalui latihan rutin, staminanya jauh lebih prima."),
                        Word("w87_11", "健身房", "jiànshēnfáng", "Pusat kebugaran / gym", "Benda", "我每周下班后去健身房锻炼三次。", "Wǒ měizhōu xiàbān hòu qù jiànshēnfáng duànliàn sān cì.", "Saya ke gym tiga kali seminggu sepulang kerja."),
                        Word("w87_12", "排球", "páiqiú", "Bola voli", "Benda", "姐姐是大学女子排球队的主力队员。", "Jiějie shì dàxué nǚzǐ páiqiú duì de zhǔlì duìyuán.", "Kakak adalah pemain inti tim bola voli universitas.")
                    ),
                    exercises = bab87Stage3Part1Exercises,
                    exercisesPart1 = bab87Stage3Part1Exercises,
                    exercisesPart2 = bab87Stage3Part2Exercises
                ),
                Lesson(
                    id = "u87_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 87",
                    subtitle = "Kosakata 破, 强, 球队, dan 球迷",
                    grammarNote = "Pemecahan rekor & dukungan suporter: 破 (pò - memecahkan/rusak), 强 (qiáng - kuat), 球队 (qiúduì - tim bola), 球迷 (qiúmí - penggemar bola).",
                    newWords = listOf(
                        Word("w87_13", "破", "pò", "Memecahkan / rusak", "Kerja", "那位选手成功破了学校百米纪录。", "Nà wèi xuǎnshǒu chénggōng pò le xuéxiào bǎimǐ jìlù.", "Atlet itu berhasil memecahkan rekor lari 100m sekolah."),
                        Word("w87_14", "强", "qiáng", "Kuat / tangguh", "Sifat", "这次对手实力很强，我们必须认真备战。", "Zhècì duìshǒu shílì hěn qiáng, wǒmen bìxū rènzhēn bèizhàn.", "Lawan kali ini sangat tangguh, kita harus serius bersiap."),
                        Word("w87_15", "球队", "qiúduì", "Tim bola", "Benda", "这支足球球队正在积极准备决赛。", "Zhè zhī zúqiú qiúduì zhèngzài jījí zhǔnbèi juésài.", "Tim sepak bola ini sedang giat menyiapkan final."),
                        Word("w87_16", "球迷", "qiúmí", "Penggemar bola", "Benda", "进球那一刻，全场球迷激动地欢呼起来。", "Jìnqiú nà yí kè, quánchǎng qiúmí jīdòng de huānhū qǐlái.", "Saat gol tercipta, seluruh suporter bersorak gembira.")
                    ),
                    exercises = bab87Stage4Part1Exercises,
                    exercisesPart1 = bab87Stage4Part1Exercises,
                    exercisesPart2 = bab87Stage4Part2Exercises
                ),
                Lesson(
                    id = "u87_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 87",
                    subtitle = "Kosakata 失望, 输, 赢, dan 赢得",
                    grammarNote = "Sintesis sportivitas menang & kalah: 失望 (shīwàng - kecewa), 输 (shū - kalah), 赢 (yíng - menang), 赢得 (yíngdé - memenangkan/meraih).",
                    newWords = listOf(
                        Word("w87_17", "失望", "shīwàng", "Kecewa", "Sifat", "虽然这次没夺冠，但别失望，继续加油。", "Suīrán zhècì méi duóguàn, dàn bié shīwàng, jìxù jiāyóu.", "Meski belum juara, jangan kecewa, terus semangat."),
                        Word("w87_18", "输", "shū", "Kalah", "Kerja", "输了一场比赛没关系，重要的是总结经验。", "Shū le yì chǎng bǐsài méiguānxi, zhòngyào de shì zǒngjié jīngyàn.", "Kalah satu laga tidak masalah, yang penting evaluasi."),
                        Word("w87_19", "赢", "yíng", "Menang", "Kerja", "我们排球队终于赢了这场激烈的比赛。", "Wǒmen páiqiú duì zhōngyú yíng le zhè chǎng jīliè de bǐsài.", "Tim voli kami akhirnya menang di pertandingan ketat ini."),
                        Word("w87_20", "赢得", "yíngdé", "Memenangkan / meraih", "Kerja", "他的体育精神赢得了全场观众的掌声。", "Tā de tǐyù jīngshén yíngdé le quánchǎng guānzhòng de zhǎngshēng.", "Sikap sportifnya meraih tepuk tangan seluruh penonton.")
                    ),
                    exercises = bab87Stage5Part1Exercises,
                    exercisesPart1 = bab87Stage5Part1Exercises,
                    exercisesPart2 = bab87Stage5Part2Exercises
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
                PathNode("u88_n1", "Panggang, Pedas & Camilan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u88_l1"),
                PathNode("u88_n2", "Kuliner Lezat & Segar", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u88_l2"),
                PathNode("u88_n3", "Sup, Asam & Cita Rasa", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u88_l3"),
                PathNode("u88_n4", "Tomat, Gurih & Harum", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u88_l4"),
                PathNode("u88_n5", "Jajanan, Bumbu & Tionghoa", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u88_l5"),
                PathNode("u88_n6", "Kuis Cerita Bab 88", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u88_l1"),
                PathNode("u88_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u88_l1"),
                PathNode("u88_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u88_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u88_l1",
                    title = "Fondasi Kosakata Inti Bab 88",
                    subtitle = "Kosakata 烤, 苦, 辣, dan 零食",
                    grammarNote = "Teknik memasak & deskripsi rasa: 烤 (kǎo - memanggang), 苦 (kǔ - pahit), 辣 (là - pedas), 零食 (língshí - camilan). Gunakan pola 又...又... (又香又脆 / 又香又辣) untuk mendeskripsikan cita rasa.",
                    newWords = listOf(
                        Word("w88_1", "烤", "kǎo", "Memanggang", "Kerja", "刚烤出来的面包又香又脆。", "Gāng kǎo chūlái de miànbāo yòu xiāng yòu cuì.", "Roti yang baru dipanggang ini harum dan renyah."),
                        Word("w88_2", "苦", "kǔ", "Pahit", "Sifat", "这杯黑咖啡有点苦，但是很香。", "Zhè bēi hēi kāfēi yǒudiǎn kǔ, dànshì hěn xiāng.", "Kopi hitam ini sedikit pahit namun harum."),
                        Word("w88_3", "辣", "là", "Pedas", "Sifat", "这道四川菜又香又辣，特别下饭。", "Zhè dào Sìchuān cài yòu xiāng yòu là, tèbié xiàfàn.", "Masakan Sichuan ini harum sekaligus pedas, sangat nikmat."),
                        Word("w88_4", "零食", "língshí", "Camilan / snack", "Benda", "为了营养均衡，饭前最好少吃零食。", "Wèile yíngyǎng jūnhéng, fànqián zuìhǎo shǎo chī língshí.", "Demi gizi seimbang, sebaiknya kurangi camilan sebelum makan.")
                    ),
                    exercises = bab88Stage1Part1Exercises,
                    exercisesPart1 = bab88Stage1Part1Exercises,
                    exercisesPart2 = bab88Stage1Part2Exercises
                ),
                Lesson(
                    id = "u88_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 88",
                    subtitle = "Kosakata 满, 美食, 葡萄酒, dan 生",
                    grammarNote = "Jamuan & kesegaran bahan: 满 (mǎn - penuh), 美食 (měishí - kuliner lezat), 葡萄酒 (pútaojiǔ - minuman anggur), 生 (shēng - mentah/segar). Gunakan kalimat 把 untuk instruksi resep.",
                    newWords = listOf(
                        Word("w88_5", "满", "mǎn", "Penuh / terisi", "Sifat", "餐桌上摆满了各种美味的家常菜。", "Cānzhuō shàng bǎi mǎn le gèzhǒng měiwèi de jiāchángcài.", "Di meja makan terhidang penuh berbagai masakan rumahan."),
                        Word("w88_6", "美食", "měishí", "Kuliner lezat", "Benda", "这条美食街汇聚了来自各地的特色菜。", "Zhètiáo měishí jiē huìjù le láizì gèdì de tèsè cài.", "Jalan kuliner ini menghimpun hidangan khas dari berbagai daerah."),
                        Word("w88_7", "葡萄酒", "pútaojiǔ", "Minuman anggur", "Benda", "庆祝晚宴上，爸爸打开了一瓶葡萄酒。", "Qìngzhù wǎnyàn shàng, bàba dǎkāi le yì píng pútaojiǔ.", "Saat jamuan perayaan, ayah membuka sebotol anggur."),
                        Word("w88_8", "生", "shēng", "Mentah / segar", "Sifat", "肉类必须煮熟再吃，不要吃生的。", "Ròulèi bìxū zhǔshú zài chī, búyào chī shēng de.", "Daging harus dimasak matang dulu, jangan dimakan mentah.")
                    ),
                    exercises = bab88Stage2Part1Exercises,
                    exercisesPart1 = bab88Stage2Part1Exercises,
                    exercisesPart2 = bab88Stage2Part2Exercises
                ),
                Lesson(
                    id = "u88_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 88",
                    subtitle = "Kosakata 酸, 汤, 味, dan 味道",
                    grammarNote = "Ragam rasa & satuan hidangan: 酸 (suān - asam), 汤 (tāng - sup/kuah), 味 (wèi - cita rasa), 味道 (wèidào - rasa/aroma). Perhatikan satuan 道, 盘, 碗, 杯.",
                    newWords = listOf(
                        Word("w88_9", "酸", "suān", "Asam", "Sifat", "这个橘子又甜又酸，非常爽口。", "Zhège júzi yòu tián yòu suān, fēicháng shuǎngkǒu.", "Jeruk ini manis sekaligus asam, sangat segar."),
                        Word("w88_10", "汤", "tāng", "Sup / kuah", "Benda", "冬天喝一碗热鸡汤特别暖和。", "Dōngtiān hē yì wǎn rè jī tāng tèbié nuǎnhuo.", "Musim dingin minum semangkuk sup ayam hangat sangat menghangatkan."),
                        Word("w88_11", "味", "wèi", "Cita rasa", "Benda", "妈妈做的菜充满了家的味。", "Māma zuò de cài chōngmǎn le jiā de wèi.", "Masakan ibu penuh dengan cita rasa kehangatan rumah."),
                        Word("w88_12", "味道", "wèidào", "Rasa / aroma", "Benda", "这家老饭馆的菜味道非常正宗。", "Zhèjiā lǎo fànguǎn de cài wèidào fēicháng zhèngzōng.", "Rasa masakan di restoran tua ini sangat autentik.")
                    ),
                    exercises = bab88Stage3Part1Exercises,
                    exercisesPart1 = bab88Stage3Part1Exercises,
                    exercisesPart2 = bab88Stage3Part2Exercises
                ),
                Lesson(
                    id = "u88_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 88",
                    subtitle = "Kosakata 西红柿, 鲜, 咸, dan 香",
                    grammarNote = "Bahan masakan & keseimbangan rasa: 西红柿 (xīhóngshì - tomat), 鲜 (xiān - segar/gurih), 咸 (xián - asin), 香 (xiāng - harum/wangi).",
                    newWords = listOf(
                        Word("w88_13", "西红柿", "xīhóngshì", "Tomat", "Benda", "把西红柿洗干净切块，然后放进锅里炒。", "Bǎ xīhóngshì xǐ gānjìng qiēkuài, ránhòu fàngjìn guōlǐ chǎo.", "Cuci bersih tomat lalu potong dan tumis di wajan."),
                        Word("w88_14", "鲜", "xiān", "Segar / gurih", "Sifat", "爸爸今天炖的鱼汤味道真鲜。", "Bàba jīntiān dùn de yú tāng wèidào zhēn xiān.", "Sup ikan buatan ayah hari ini rasanya sungguh gurih segar."),
                        Word("w88_15", "咸", "xián", "Asin", "Sifat", "这碗汤有点咸，加点热水就刚好。", "Zhè wǎn tāng yǒudiǎn xián, jiā diǎn rèshuǐ jiù gānghǎo.", "Sup ini agak asin, tambah sedikit air panas langsung pas."),
                        Word("w88_16", "香", "xiāng", "Harum / wangi", "Sifat", "厨房里刚炒好的蛋炒饭闻起来真香。", "Chúfáng lǐ gāng chǎo hǎo de dànchǎofàn wén qǐlái zhēn xiāng.", "Nasi goreng telur yang baru matang aromanya harum sekali.")
                    ),
                    exercises = bab88Stage4Part1Exercises,
                    exercisesPart1 = bab88Stage4Part1Exercises,
                    exercisesPart2 = bab88Stage4Part2Exercises
                ),
                Lesson(
                    id = "u88_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 88",
                    subtitle = "Kosakata 小吃, 盐, 油, dan 中餐",
                    grammarNote = "Sintesis kuliner sehat & etika makan: 小吃 (xiǎochī - jajanan/camilan), 盐 (yán - garam), 油 (yóu - minyak), 中餐 (zhōngcān - masakan Tionghoa). Gunakan 忌口 dan 清淡 saat memesan makanan.",
                    newWords = listOf(
                        Word("w88_17", "小吃", "xiǎochī", "Jajanan / camilan", "Benda", "夜市上有各种各样的传统特色小吃。", "Yèshì shàng yǒu gèzhǒnggèyàng de chuántǒng tèsè xiǎochī.", "Di pasar malam ada beragam jajanan tradisional khas."),
                        Word("w88_18", "盐", "yán", "Garam", "Benda", "做汤时放一点点盐就够了。", "Zuò tāng shí fàng yìdiǎndiǎn yán jiù gòu le.", "Saat memasak sup cukup beri sedikit garam saja."),
                        Word("w88_19", "油", "yóu", "Minyak", "Benda", "炒菜时少放油和盐对身体更健康。", "Chǎocài shí shǎo fàng yóu hé yán duì shēntǐ gèng jiànkāng.", "Menumis dengan sedikit minyak dan garam lebih menyehatkan."),
                        Word("w88_20", "中餐", "zhōngcān", "Masakan Tionghoa", "Benda", "中餐非常讲究菜肴的色香味。", "Zhōngcān fēicháng jiǎngjiu càiyáo de sè xiāng wèi.", "Masakan Tionghoa sangat mengutamakan warna, aroma, dan rasa.")
                    ),
                    exercises = bab88Stage5Part1Exercises,
                    exercisesPart1 = bab88Stage5Part1Exercises,
                    exercisesPart2 = bab88Stage5Part2Exercises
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
                PathNode("u89_n1", "Lap, Kantong & Kotak", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u89_l1"),
                PathNode("u89_n2", "Perabot, Cermin & Acara", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u89_l2"),
                PathNode("u89_n3", "Sampah, Rapi & Handuk", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u89_l3"),
                PathNode("u89_n4", "Pingpong, Beres & Ember", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u89_l4"),
                PathNode("u89_n5", "Kunci, Tata & Teruskan", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u89_l5"),
                PathNode("u89_n6", "Kuis Cerita Bab 89", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u89_l1"),
                PathNode("u89_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u89_l1"),
                PathNode("u89_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u89_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u89_l1",
                    title = "Fondasi Kosakata Inti Bab 89",
                    subtitle = "Kosakata 擦, 袋子, 关键, dan 盒子",
                    grammarNote = "Kalimat 把 & pelengkap hasil kebersihan: 擦 (cā - mengelap), 袋子 (dàizi - tas/kantong), 关键 (guānjiàn - kunci/krusial), 盒子 (hézi - kotak). Gunakan 擦干净, 擦亮, 放回原处.",
                    newWords = listOf(
                        Word("w89_1", "擦", "cā", "Mengelap / menyeka", "Kerja", "吃完晚饭后，请把餐桌擦干净。", "Chīwán wǎnfàn hòu, qǐng bǎ cānzhuō cā gānjìng.", "Setelah makan malam, tolong lap meja makan hingga bersih."),
                        Word("w89_2", "袋子", "dàizi", "Tas / kantong", "Benda", "去超市购物时，最好自带环保袋子。", "Qù chāoshì gòuwù shí, zuìhǎo zìdài huánbǎo dàizi.", "Saat belanja di supermarket sebaiknya bawa tas ramah lingkungan."),
                        Word("w89_3", "关键", "guānjiàn", "Kunci / krusial", "Sifat", "保持整齐的关键是把东西放回原处。", "Bǎochí zhěngqí de guānjiàn shì bǎ dōngxi fànghuí yuánchù.", "Kunci menjaga kerapian adalah mengembalikan barang ke tempat semula."),
                        Word("w89_4", "盒子", "hézi", "Kotak", "Benda", "我把小物品都收进了纸盒子里。", "Wǒ bǎ xiǎo wùpǐn dōu shōujìn le zhǐ hézi lǐ.", "Saya menyimpan semua barang kecil ke dalam kotak kertas.")
                    ),
                    exercises = bab89Stage1Part1Exercises,
                    exercisesPart1 = bab89Stage1Part1Exercises,
                    exercisesPart2 = bab89Stage1Part2Exercises
                ),
                Lesson(
                    id = "u89_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 89",
                    subtitle = "Kosakata 家具, 家庭, 镜子, dan 举办",
                    grammarNote = "Tata letak perabot & kehidupan rumah: 家具 (jiājù - mebel/perabot), 家庭 (jiātíng - keluarga), 镜子 (jìngzi - cermin), 举办 (jǔbàn - menyelenggarakan). Gunakan kalimat eksistensial 摆着 / 挂着.",
                    newWords = listOf(
                        Word("w89_5", "家具", "jiājù", "Perabot / mebel", "Benda", "新家客厅里摆着一套简约木质家具。", "Xīnjiā kètīng lǐ bǎi zhe yí tào jiǎnyuē mùzhì jiājù.", "Di ruang tamu rumah baru tertata satu set mebel kayu."),
                        Word("w89_6", "家庭", "jiātíng", "Keluarga", "Benda", "每个家庭成员都应该一起分担家务。", "Měigè jiātíng chéngyuán dōu yīnggāi yìqǐ fēndān jiāwù.", "Setiap anggota keluarga hendaknya berbagi pekerjaan rumah."),
                        Word("w89_7", "镜子", "jìngzi", "Cermin", "Benda", "洗手间墙上挂着一面圆镜子。", "Xǐshǒujiān qiáng shàng guà zhe yí miàn yuán jìngzi.", "Di dinding kamar mandi tergantung sebuah cermin bulat."),
                        Word("w89_8", "举办", "jǔbàn", "Menyelenggarakan", "Kerja", "这个周末我们打算在家举办家庭聚会。", "Zhège zhōumò wǒmen dǎsuàn zài jiā jǔbàn jiātíng jùhuì.", "Akhir pekan ini kami berencana mengadakan kumpul keluarga.")
                    ),
                    exercises = bab89Stage2Part1Exercises,
                    exercisesPart1 = bab89Stage2Part1Exercises,
                    exercisesPart2 = bab89Stage2Part2Exercises
                ),
                Lesson(
                    id = "u89_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 89",
                    subtitle = "Kosakata 垃圾, 老家, 乱, dan 毛巾",
                    grammarNote = "Kebersihan harian & kerapian: 垃圾 (lājī - sampah), 老家 (lǎojiā - kampung halaman), 乱 (luàn - berantakan), 毛巾 (máojīn - handuk). Perhatikan satuan 条 untuk handuk.",
                    newWords = listOf(
                        Word("w89_9", "垃圾", "lājī", "Sampah", "Benda", "请把垃圾分类后放进对应的桶里。", "Qǐng bǎ lājī fēnlèi hòu fàngjìn duìyìng de tǒng lǐ.", "Tolong pilah sampah lalu buang ke tong yang sesuai."),
                        Word("w89_10", "老家", "lǎojiā", "Kampung halaman", "Benda", "每年春节我们全家都回老家看望爷爷奶奶。", "Měinián chūnjié wǒmen quánjiā dōu huí lǎojiā kànwàng yéye nǎinai.", "Setiap Imlek kami pulang kampung menjenguk kakek nenek."),
                        Word("w89_11", "乱", "luàn", "Berantakan", "Sifat", "书桌上太乱了，赶紧收拾整齐吧。", "Shūzhuō shàng tài luàn le, gǎnjǐn shōushi zhěngqí ba.", "Meja belajar terlalu berantakan, ayo cepat rapikan."),
                        Word("w89_12", "毛巾", "máojīn", "Handuk", "Benda", "洗完脸后，把湿毛巾挂在阳台晾干。", "Xǐwán liǎn hòu, bǎ shī máojīn guà zài yángtái liànggān.", "Setelah cuci muka, gantung handuk basah di balkon.")
                    ),
                    exercises = bab89Stage3Part1Exercises,
                    exercisesPart1 = bab89Stage3Part1Exercises,
                    exercisesPart2 = bab89Stage3Part2Exercises
                ),
                Lesson(
                    id = "u89_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 89",
                    subtitle = "Kosakata 乒乓球, 稍微, 收拾, dan 桶",
                    grammarNote = "Aktivitas rumah & merapikan: 乒乓球 (pīngpāngqiú - pingpong), 稍微 (shāowēi - sedikit), 收拾 (shōushi - merapikan/mengemas), 桶 (tǒng - ember/tong).",
                    newWords = listOf(
                        Word("w89_13", "乒乓球", "pīngpāngqiú", "Tenis meja / pingpong", "Benda", "收拾完房间后，爸爸带我去打乒乓球。", "Shōushi wán fángjiān hòu, bàba dài wǒ qù dǎ pīngpāngqiú.", "Usai merapikan kamar, ayah mengajak saya main pingpong."),
                        Word("w89_14", "稍微", "shāowēi", "Sedikit / agak", "Keterangan", "把沙发往左稍微挪一点，客厅更宽敞。", "Bǎ shāfā wǎng zuǒ shāowēi nuó yìdiǎn, kètīng gèng kuānchǎng.", "Geser sofa sedikit ke kiri agar ruang tamu lebih lega."),
                        Word("w89_15", "收拾", "shōushi", "Merapikan / mengemas", "Kerja", "睡前弟弟总是自己把书包和玩具收拾好。", "Shuìqián dìdi zǒngshì zìjǐ bǎ shūbāo hé wánjù shōushi hǎo.", "Sebelum tidur adik selalu merapikan tas dan mainannya."),
                        Word("w89_16", "桶", "tǒng", "Ember / tong", "Benda", "爸爸接了一桶清水准备拖地。", "Bàba jiē le yì tǒng qīngshuǐ zhǔnbèi tuōdì.", "Ayah mengisi satu ember air bersih untuk mengepel.")
                    ),
                    exercises = bab89Stage4Part1Exercises,
                    exercisesPart1 = bab89Stage4Part1Exercises,
                    exercisesPart2 = bab89Stage4Part2Exercises
                ),
                Lesson(
                    id = "u89_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 89",
                    subtitle = "Kosakata 牙膏, 钥匙, 整理, dan 转发",
                    grammarNote = "Sintesis perlengkapan harian & manajemen rumah: 牙膏 (yágāo - pasta gigi), 钥匙 (yàoshi - kunci), 整理 (zhěnglǐ - menata/merapikan), 转发 (zhuǎnfā - meneruskan pesan).",
                    newWords = listOf(
                        Word("w89_17", "牙膏", "yágāo", "Pasta gigi", "Benda", "洗手间的牙膏快用完了，记得去买一支。", "Xǐshǒujiān de yágāo kuài yòngwán le, jìde qù mǎi yì zhī.", "Pasta gigi di kamar mandi hampir habis, ingat beli satu."),
                        Word("w89_18", "钥匙", "yàoshi", "Kunci", "Benda", "出门前检查一下家门钥匙带了没。", "Chūmén qián jiǎnchá yíxià jiā mén yàoshi dài le méi.", "Sebelum keluar periksa apakah kunci rumah sudah dibawa."),
                        Word("w89_19", "整理", "zhěnglǐ", "Menata / merapikan", "Kerja", "每到周末我都把书架和衣柜整理干净。", "Měidào zhōumò wǒ dōu bǎ shūjià hé yīguì zhěnglǐ gānjìng.", "Setiap akhir pekan saya merapikan rak buku dan lemari."),
                        Word("w89_20", "转发", "zhuǎnfā", "Meneruskan pesan", "Kerja", "我把这篇收纳技巧文章转发到家庭群。", "Wǒ bǎ zhè piān shōunà jìqiǎo wénzhāng zhuǎnfā dào jiātíng qún.", "Saya meneruskan artikel tips penyimpanan ini ke grup keluarga.")
                    ),
                    exercises = bab89Stage5Part1Exercises,
                    exercisesPart1 = bab89Stage5Part1Exercises,
                    exercisesPart2 = bab89Stage5Part2Exercises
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
                PathNode("u90_n1", "Busana, Aksesori & Rambut", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u90_l1"),
                PathNode("u90_n2", "Sweter, Topi & Estetika", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u90_l2"),
                PathNode("u90_n3", "Keindahan & Rutinitas", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u90_l3"),
                PathNode("u90_n4", "Kecocokan & Adaptasi", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u90_l4"),
                PathNode("u90_n5", "Jaket, Kacamata & Citra", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u90_l5"),
                PathNode("u90_n6", "Kuis Cerita Bab 90", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u90_l1"),
                PathNode("u90_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u90_l1"),
                PathNode("u90_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u90_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u90_l1",
                    title = "Fondasi Kosakata Inti Bab 90",
                    subtitle = "Kosakata 餐厅, 戴, 符合, dan 理发",
                    grammarNote = "Perbedaan 穿 (pakaian) vs 戴 (aksesori) & perawatan diri: 餐厅 (cāntīng - restoran), 戴 (dài - memakai aksesori), 符合 (fúhé - sesuai), 理发 (lǐfà - potong rambut). Gunakan 显得 + kata sifat untuk kesan penampilan.",
                    newWords = listOf(
                        Word("w90_1", "餐厅", "cāntīng", "Restoran / ruang makan", "Benda", "去正式餐厅用餐最好穿得整齐一些。", "Qù zhèngshì cāntīng yòngcān zuìhǎo chuān de zhěngqí yìxiē.", "Pergi makan di restoran resmi sebaiknya berpakaian rapi."),
                        Word("w90_2", "戴", "dài", "Memakai aksesori", "Kerja", "他喜欢戴手表和眼镜，显得很精神。", "Tā xǐhuan dài shǒubiǎo hé yǎnjìng, xiǎnde hěn jīngshén.", "Dia suka memakai jam tangan dan kacamata agar tampak segar."),
                        Word("w90_3", "符合", "fúhé", "Sesuai / cocok", "Kerja", "这种简约风格非常符合年轻人的审美。", "Zhèzhǒng jiǎnyuē fēnggé fēicháng fúhé niánqīngrén de shěnměi.", "Gaya sederhana ini sangat sesuai selera anak muda."),
                        Word("w90_4", "理发", "lǐfà", "Potong rambut", "Kerja", "我的头发长了，这个周末想去理发。", "Wǒ de tóufa cháng le, zhège zhōumò xiǎng qù lǐfà.", "Rambut saya sudah panjang, akhir pekan ini ingin potong rambut.")
                    ),
                    exercises = bab90Stage1Part1Exercises,
                    exercisesPart1 = bab90Stage1Part1Exercises,
                    exercisesPart2 = bab90Stage1Part2Exercises
                ),
                Lesson(
                    id = "u90_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 90",
                    subtitle = "Kosakata 亮, 毛衣, 帽子, dan 美",
                    grammarNote = "Padu padan warna & ukuran busana: 亮 (liàng - cerah/terang), 毛衣 (máoyī - sweter wol), 帽子 (màozi - topi), 美 (měi - cantik/indah). Gunakan 大小正好 dan 颜色很搭配.",
                    newWords = listOf(
                        Word("w90_5", "亮", "liàng", "Cerah / terang", "Sifat", "这件衣服颜色很亮，搭配白裤子很好看。", "Zhè jiàn yīfu yánsè hěn liàng, dāpèi bái kùzi hěn hǎokàn.", "Warna baju ini cerah sekali dan serasi dengan celana putih."),
                        Word("w90_6", "毛衣", "máoyī", "Sweter wol", "Benda", "妈妈织的这件毛衣大小正好，很暖和。", "Māma zhī de zhè jiàn máoyī dàxiǎo zhènghǎo, hěn nuǎnhuo.", "Sweter rajutan ibu ini ukurannya pas dan hangat."),
                        Word("w90_7", "帽子", "màozi", "Topi", "Benda", "这顶白帽子和你的蓝外套很搭配。", "Zhè dǐng bái màozi hé nǐ de lán wàitào hěn dāpèi.", "Topi putih ini sangat serasi dengan jaket birumu."),
                        Word("w90_8", "美", "měi", "Cantik / indah", "Sifat", "姐姐今天穿这条花裙子显得真美。", "Jiějie jīntiān chuān zhè tiáo huā qúnzi xiǎnde zhēn měi.", "Kakak mengenakan gaun bunga ini tampak sungguh cantik.")
                    ),
                    exercises = bab90Stage2Part1Exercises,
                    exercisesPart1 = bab90Stage2Part1Exercises,
                    exercisesPart2 = bab90Stage2Part2Exercises
                ),
                Lesson(
                    id = "u90_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 90",
                    subtitle = "Kosakata 美好, 美丽, 缺少, dan 日常",
                    grammarNote = "Rutinitas harian & keseimbangan hidup: 美好 (měihǎo - indah), 美丽 (měilì - cantik/jelita), 缺少 (quēshǎo - kekurangan), 日常 (rìcháng - sehari-hari). Terapkan pola 早睡早起, 规律作息, 劳逸结合.",
                    newWords = listOf(
                        Word("w90_9", "美好", "měihǎo", "Indah / luar biasa", "Sifat", "早睡早起的习惯让每天的生活都很美好。", "Zǎoshuìzǎoqǐ de xíguàn ràng měitiān de shēnghuó dōu hěn měihǎo.", "Kebiasaan tidur dan bangun pagi membuat setiap hari indah."),
                        Word("w90_10", "美丽", "měilì", "Cantik / jelita", "Sifat", "自信真诚的微笑让人显得格外美丽。", "Zìxìn zhēnchéng de wēixiào ràng rén xiǎnde géwài měilì.", "Senyum tulus percaya diri membuat orang tampak sangat cantik."),
                        Word("w90_11", "缺少", "quēshǎo", "Kekurangan", "Kerja", "长期缺少睡眠会影响健康和气色。", "Chángqī quēshǎo shuìmián huì yǐngxiǎng jiànkāng hé qìsè.", "Kurang tidur berkepanjangan memengaruhi kesehatan dan rona wajah."),
                        Word("w90_12", "日常", "rìcháng", "Sehari-hari", "Sifat", "日常生活中要保持规律作息和劳逸结合。", "Rìcháng shēnghuó zhōng yào bǎochí guīlǜ zuòxī hé láoyìjiéhé.", "Dalam keseharian harus menjaga jadwal teratur dan seimbang.")
                    ),
                    exercises = bab90Stage3Part1Exercises,
                    exercisesPart1 = bab90Stage3Part1Exercises,
                    exercisesPart2 = bab90Stage3Part2Exercises
                ),
                Lesson(
                    id = "u90_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 90",
                    subtitle = "Kosakata 适合, 适应, 帅, dan 袜子",
                    grammarNote = "Perbedaan 适合 (cocok) vs 适应 (beradaptasi): 适合 (shìhé - cocok), 适应 (shìyìng - beradaptasi), 帅 (shuài - tampan/gagah), 袜子 (wàzi - kaus kaki).",
                    newWords = listOf(
                        Word("w90_13", "适合", "shìhé", "Cocok / sesuai", "Kerja", "这双运动鞋轻便舒适，很适合走路。", "Zhè shuāng yùndòngxié qīngbiàn shūshì, hěn shìhé zǒulù.", "Sepatu kets ini ringan dan nyaman, sangat cocok untuk jalan."),
                        Word("w90_14", "适应", "shìyìng", "Beradaptasi", "Kerja", "他很快就适应了新城市的生活节奏。", "Tā hěn kuài jiù shìyìng le xīn chéngshì de shēnghuó jiézòu.", "Dia cepat beradaptasi dengan ritme hidup kota baru."),
                        Word("w90_15", "帅", "shuài", "Tampan / gagah", "Sifat", "哥哥穿这件蓝衬衫显得特别帅。", "Gēge chuān zhè jiàn lán chènshān xiǎnde tèbié shuài.", "Kakak memakai kemeja biru ini terlihat sangat tampan."),
                        Word("w90_16", "袜子", "wàzi", "Kaus kaki", "Benda", "运动时最好穿一双透气的棉袜子。", "Yùndòng shí zuìhǎo chuān yì shuāng tòuqì de mián wàzi.", "Saat olahraga sebaiknya pakai sepasang kaus kaki katun sejuk.")
                    ),
                    exercises = bab90Stage4Part1Exercises,
                    exercisesPart1 = bab90Stage4Part1Exercises,
                    exercisesPart2 = bab90Stage4Part2Exercises
                ),
                Lesson(
                    id = "u90_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 90",
                    subtitle = "Kosakata 外套, 眼镜, 眼前, dan 样子",
                    grammarNote = "Sintesis citra diri & gaya hidup: 外套 (wàitào - jaket/mantel), 眼镜 (yǎnjìng - kacamata), 眼前 (yǎnqián - di depan mata), 样子 (yàngzi - penampilan/model).",
                    newWords = listOf(
                        Word("w90_17", "外套", "wàitào", "Jaket / mantel", "Benda", "晚上有点凉，出门记得带一件薄外套。", "Wǎnshang yǒudiǎn liáng, chūmén jìde dài yí jiàn báo wàitào.", "Malam agak dingin, ingat bawa satu jaket tipis saat keluar."),
                        Word("w90_18", "眼镜", "yǎnjìng", "Kacamata", "Benda", "戴上这副眼镜后，他显得非常斯文。", "Dài shàng zhè fù yǎnjìng hòu, tā xiǎnde fēicháng sīwén.", "Setelah memakai kacamata ini, ia terlihat sangat santun."),
                        Word("w90_19", "眼前", "yǎnqián", "Di depan mata", "Benda", "我们应该珍惜眼前的幸福和机会。", "Wǒmen yīnggāi zhēnxī yǎnqián de xìngfú hé jīhuì.", "Kita harus menghargai kebahagiaan dan peluang di depan mata."),
                        Word("w90_20", "样子", "yàngzi", "Penampilan / rupa", "Benda", "看到她认真快乐的样子，大家都很开心。", "Kàndào tā rènzhēn kuàilè de yàngzi, dàjiā dōu hěn kāixīn.", "Melihat penampilannya yang ceria, semua orang merasa senang.")
                    ),
                    exercises = bab90Stage5Part1Exercises,
                    exercisesPart1 = bab90Stage5Part1Exercises,
                    exercisesPart2 = bab90Stage5Part2Exercises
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
                PathNode("u91_n1", "Naskah, Akting & Serial TV", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u91_l1"),
                PathNode("u91_n2", "Piano, Vokal & Teater", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u91_l2"),
                PathNode("u91_n3", "Gedung Teater & Alat Musik", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u91_l3"),
                PathNode("u91_n4", "Panggung, Bintang & Peran", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u91_l4"),
                PathNode("u91_n5", "Konser, Pentas & Rekreasi", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u91_l5"),
                PathNode("u91_n6", "Kuis Cerita Bab 91", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u91_l1"),
                PathNode("u91_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u91_l1"),
                PathNode("u91_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u91_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u91_l1",
                    title = "Fondasi Kosakata Inti Bab 91",
                    subtitle = "Kosakata 按照, 表现, 不断, dan 电视剧",
                    grammarNote = "Fondasi ulasan karya seni & layar kaca: 按照 (ànzhào - berdasarkan/sesuai), 表现 (biǎoxiàn - penampilan/akting), 不断 (búduàn - terus-menerus), 电视剧 (diànshìjù - serial TV/drama). Pola: 按照 + standar/rencana + kata kerja.",
                    newWords = listOf(
                        Word("w91_1", "按照", "ànzhào", "Berdasarkan / sesuai", "Preposisi", "演员们按照剧本的要求认真排练。", "Yǎnyuánmen ànzhào jùběn de yāoqiú rènzhēn páiliàn.", "Para aktor berlatih sungguh-sungguh sesuai tuntutan naskah."),
                        Word("w91_2", "表现", "biǎoxiàn", "Penampilan / ekspresi", "Kerja", "这位年轻演员在剧中的表现非常出色。", "Zhè wèi niánqīng yǎnyuán zài jùzhōng de biǎoxiàn fēicháng chūsè.", "Penampilan aktor muda ini dalam drama sangat luar biasa."),
                        Word("w91_3", "不断", "búduàn", "Terus-menerus", "Keterangan", "精彩的表演赢得了观众不断的掌声。", "Jīngcǎi de biǎoyǎn yíngdé le guānzhòng búduàn de zhǎngshēng.", "Penampilan memukau meraih tepuk tangan penonton terus-menerus."),
                        Word("w91_4", "电视剧", "diànshìjù", "Serial TV / drama", "Benda", "这部历史电视剧的剧情紧凑又感人。", "Zhè bù lìshǐ diànshìjù de jùqíng jǐncòu yòu gǎnrén.", "Alur cerita serial TV sejarah ini padat dan menyentuh.")
                    ),
                    exercises = bab91Stage1Part1Exercises,
                    exercisesPart1 = bab91Stage1Part1Exercises,
                    exercisesPart2 = bab91Stage1Part2Exercises
                ),
                Lesson(
                    id = "u91_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 91",
                    subtitle = "Kosakata 钢琴, 歌声, 话剧, dan 京剧",
                    grammarNote = "Musik & seni panggung klasik: 钢琴 (gāngqín - piano), 歌声 (gēshēng - suara nyanyian), 话剧 (huàjù - drama panggung), 京剧 (jīngjù - opera Peking). Gunakan 弹钢琴 (bermain piano) dan 看话剧/京剧.",
                    newWords = listOf(
                        Word("w91_5", "钢琴", "gāngqín", "Piano", "Benda", "妹妹每天坚持练习弹钢琴一个小时。", "Mèimei měitiān jiānchí liànxí tán gāngqín yí ge xiǎoshí.", "Adik perempuan tekun berlatih piano satu jam setiap hari."),
                        Word("w91_6", "歌声", "gēshēng", "Suara nyanyian", "Benda", "她清亮甜美的歌声打动了所有听众。", "Tā qīngliàng tiánměi de gēshēng dǎdòng le suǒyǒu tīngzhòng.", "Suara nyanyiannya yang merdu menyentuh seluruh pendengar."),
                        Word("w91_7", "话剧", "huàjù", "Drama panggung / teater", "Benda", "周末我们去市中心看了一场经典话剧。", "Zhōumò wǒmen qù shìzhōngxīn kàn le yì chǎng jīngdiǎn huàjù.", "Akhir pekan kami menonton drama panggung klasik di pusat kota."),
                        Word("w91_8", "京剧", "jīngjù", "Opera Peking", "Benda", "京剧是极具代表性的中国传统艺术。", "Jīngjù shì jíjù dàibiǎoxìng de Zhōngguó chuántǒng yìshù.", "Opera Peking adalah seni tradisional Tiongkok yang sangat khas.")
                    ),
                    exercises = bab91Stage2Part1Exercises,
                    exercisesPart1 = bab91Stage2Part1Exercises,
                    exercisesPart2 = bab91Stage2Part2Exercises
                ),
                Lesson(
                    id = "u91_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 91",
                    subtitle = "Kosakata 剧院, 起到, 琴, dan 售票员",
                    grammarNote = "Lokasi pentas & peran musik: 剧院 (jùyuàn - gedung teater), 起到 (qǐdào - memainkan peran/memberi efek), 琴 (qín - alat musik petik/tuts), 售票员 (shòupiàoyuán - penjual tiket). Pola: 起到...的作用.",
                    newWords = listOf(
                        Word("w91_9", "剧院", "jùyuàn", "Gedung teater", "Benda", "这座新剧院的灯光和音响效果都很好。", "Zhè zuò xīn jùyuàn de dēngguāng hé yīnxiǎng xiàoguǒ dōu hěn hǎo.", "Efek pencahayaan dan audio gedung teater baru ini sangat baik."),
                        Word("w91_10", "起到", "qǐdào", "Memainkan peran / berefek", "Kerja", "柔和的背景音乐起到了很好的放松作用。", "Róuhé de bèijǐng yīnyuè qǐdào le hěn hǎo de fàngsōng zuòyòng.", "Musik latar yang lembut memberi efek relaksasi yang baik."),
                        Word("w91_11", "琴", "qín", "Alat musik (piano/kecapi)", "Benda", "爷爷年轻时会拉胡琴，也会弹古琴。", "Yéye niánqīng shí huì lā húqín, yě huì tán gǔqín.", "Saat muda kakek bisa menggesek huqin dan memetik guqin."),
                        Word("w91_12", "售票员", "shòupiàoyuán", "Penjual tiket", "Benda", "售票员热情地帮我们选了视野好的座位。", "Shòupiàoyuán rèqíng de bāng wǒmen xuǎn le shìyě hǎo de zuòwèi.", "Penjual tiket dengan ramah memilihkan kursi bersudut pandang bagus.")
                    ),
                    exercises = bab91Stage3Part1Exercises,
                    exercisesPart1 = bab91Stage3Part1Exercises,
                    exercisesPart2 = bab91Stage3Part2Exercises
                ),
                Lesson(
                    id = "u91_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 91",
                    subtitle = "Kosakata 台, 为, 星星, dan 演",
                    grammarNote = "Panggung & seni peran: 台 (tái - panggung / kata satuan perangkat), 为 (wéi - menjadi/sebagai), 星星 (xīngxing - bintang), 演 (yǎn - berakting/memerankan). Pola: 在台上演出, 以...为主.",
                    newWords = listOf(
                        Word("w91_13", "台", "tái", "Panggung / unit perangkat", "Benda", "幕布拉开后，演员们自信地走上了台。", "Mùbù lākāi hòu, yǎnyuánmen zìxìn de zǒu shàng le tái.", "Setelah tirai dibuka, para aktor melangkah percaya diri ke panggung."),
                        Word("w91_14", "为", "wéi", "Menjadi / sebagai", "Kerja", "这场音乐会以古典交响乐曲目为主。", "Zhè chǎng yīnyuèhuì yǐ gǔdiǎn jiāoxiǎngyuè qǔmù wéizhǔ.", "Konser ini berfokus pada repertoar simfoni klasik."),
                        Word("w91_15", "星星", "xīngxing", "Bintang", "Benda", "露天演唱会的夜空中闪烁着明亮的星星。", "Lùtiān yǎnchànghuì de yèkōng zhōng shǎnshuò zhe míngliàng de xīngxing.", "Di langit malam konser terbuka berkelap-kelip bintang terang."),
                        Word("w91_16", "演", "yǎn", "Berakting / memerankan", "Kerja", "她把剧中的母亲角色演得十分生动感人。", "Tā bǎ jùzhōng de mǔqīn juésè yǎn de shífēn shēngdòng gǎnrén.", "Dia memerankan tokoh ibu dalam drama dengan sangat hidup.")
                    ),
                    exercises = bab91Stage4Part1Exercises,
                    exercisesPart1 = bab91Stage4Part1Exercises,
                    exercisesPart2 = bab91Stage4Part2Exercises
                ),
                Lesson(
                    id = "u91_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 91",
                    subtitle = "Kosakata 演唱, 演出, 游玩, dan 作为",
                    grammarNote = "Sintesis pertunjukan, konser & hiburan: 演唱 (yǎnchàng - tampil menyanyi), 演出 (yǎnchū - pertunjukan/pementasan), 游玩 (yóuwán - berekreasi), 作为 (zuòwéi - sebagai). Pola: 作为 + identitas/peran, ...",
                    newWords = listOf(
                        Word("w91_17", "演唱", "yǎnchàng", "Tampil menyanyi", "Kerja", "合唱团深情演唱了一首传统民歌。", "Héchàngtuán shēnqíng yǎnchàng le yì shǒu chuántǒng míngē.", "Paduan suara menyanyikan lagu daerah tradisional dengan penuh perasaan."),
                        Word("w91_18", "演出", "yǎnchū", "Pertunjukan / pementasan", "Benda", "今晚的杂技演出座无虚席，非常精彩。", "Jīnwǎn de zájì yǎnchū zuòwúxūxí, fēicháng jīngcǎi.", "Pertunjukan akrobat malam ini penuh sesak dan sangat memukau."),
                        Word("w91_19", "游玩", "yóuwán", "Berekreasi / jalan-jalan", "Kerja", "这个假日我们打算一起去游乐园游玩。", "Zhège jiàrì wǒmen dǎsuàn yìqǐ qù yóulèyuán yóuwán.", "Hari libur ini kami berencana berekreasi ke taman hiburan bersama."),
                        Word("w91_20", "作为", "zuòwéi", "Sebagai", "Preposisi", "作为艺术爱好者，她常去参观音乐展。", "Zuòwéi yìshù àihàozhě, tā cháng qù cānguān yīnyuèzhǎn.", "Sebagai pecinta seni, dia sering mengunjungi pameran musik.")
                    ),
                    exercises = bab91Stage5Part1Exercises,
                    exercisesPart1 = bab91Stage5Part1Exercises,
                    exercisesPart2 = bab91Stage5Part2Exercises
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
                PathNode("u92_n1", "Galeri, Lukisan & Karya", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u92_l1"),
                PathNode("u92_n2", "Estetika & Perspektif", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u92_l2"),
                PathNode("u92_n3", "Museum, Musik & Mural", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u92_l3"),
                PathNode("u92_n4", "Novel, Diskusi & Seni", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u92_l4"),
                PathNode("u92_n5", "Otodidak & Apresiasi Karya", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u92_l5"),
                PathNode("u92_n6", "Kuis Cerita Bab 92", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u92_l1"),
                PathNode("u92_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u92_l1"),
                PathNode("u92_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u92_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u92_l1",
                    title = "Fondasi Kosakata Inti Bab 92",
                    subtitle = "Kosakata 本来, 打工, 幅, dan 干活儿",
                    grammarNote = "Fondasi seni rupa & kata penggolong karya: 本来 (běnlái - semula/sebenarnya), 打工 (dǎgōng - kerja paruh waktu), 幅 (fú - satuan lukisan/kaligrafi), 干活儿 (gànhuór - bekerja). Gunakan 构图精巧 dan 值得细细品味 untuk apresiasi lukisan.",
                    newWords = listOf(
                        Word("w92_1", "本来", "běnlái", "Semula / sebenarnya", "Keterangan", "我本来打算今天去看画展，结果下雨了。", "Wǒ běnlái dǎsuàn jīntiān qù kàn huàzhǎn, jiéguǒ xiàyǔ le.", "Saya semula berencana melihat pameran lukisan hari ini, ternyata hujan."),
                        Word("w92_2", "打工", "dǎgōng", "Bekerja paruh waktu", "Kerja", "暑假期间他在一家画廊打工积累经验。", "Shǔjià qījiān tā zài yì jiā huàláng dǎgōng jīlěi jīngyàn.", "Selama liburan musim panas ia kerja paruh waktu di galeri seni."),
                        Word("w92_3", "幅", "fú", "Satuan lukisan / foto", "Satuan", "这幅山水画构图精巧，值得细细品味。", "Zhè fú shānshuǐhuà gòutú jīngqiǎo, zhídé xìxì pǐnwèi.", "Lukisan pemandangan ini komposisinya halus, layak dihayati."),
                        Word("w92_4", "干活儿", "gànhuór", "Bekerja / berkarya", "Kerja", "木雕师傅每天在工作室认真干活儿。", "Mùdiāo shīfu měitiān zài gōngzuòshì rènzhēn gànhuór.", "Pengrajin patung kayu bekerja tekun setiap hari di studionya.")
                    ),
                    exercises = bab92Stage1Part1Exercises,
                    exercisesPart1 = bab92Stage1Part1Exercises,
                    exercisesPart2 = bab92Stage1Part2Exercises
                ),
                Lesson(
                    id = "u92_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 92",
                    subtitle = "Kosakata 国籍, 看法, 拉, dan 其中",
                    grammarNote = "Apresiasi lintas budaya & sudut pandang: 国籍 (guójí - kewarganegaraan), 看法 (kànfǎ - pandangan/pendapat), 拉 (lā - menarik/menggesek biola), 其中 (qízhōng - di antaranya).",
                    newWords = listOf(
                        Word("w92_5", "国籍", "guójí", "Kewarganegaraan", "Benda", "艺术没有国界，不分国籍都能感受到美。", "Yìshù méiyǒu guójiè, bùfēn guójí dōu néng gǎnshòudào měi.", "Seni tanpa batas negara, lintas kewarganegaraan dapat merasakan keindahan."),
                        Word("w92_6", "看法", "kànfǎ", "Pandangan / pendapat", "Benda", "每个人对现代艺术风格都有不同的看法。", "Měigèrén duì xiàndài yìshù fēnggé dōu yǒu bùtóng de kànfǎ.", "Setiap orang punya pandangan berbeda atas gaya seni modern."),
                        Word("w92_7", "拉", "lā", "Menarik / menggesek", "Kerja", "妹妹在校园艺术节上精彩地拉小提琴。", "Mèimei zài xiàoyuán yìshùjié shàng jīngcǎi de lā xiǎotíqín.", "Adik menggesek biola dengan memukau di festival seni sekolah."),
                        Word("w92_8", "其中", "qízhōng", "Di antaranya / di dalam", "Benda", "展览展出五十件作品，其中十件是雕塑。", "Zhǎnlǎn zhǎnchū wǔshí jiàn zuòpǐn, qízhōng shí jiàn shì diāosù.", "Pameran menampilkan 50 karya, di antaranya 10 berupa patung.")
                    ),
                    exercises = bab92Stage2Part1Exercises,
                    exercisesPart1 = bab92Stage2Part1Exercises,
                    exercisesPart2 = bab92Stage2Part2Exercises
                ),
                Lesson(
                    id = "u92_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 92",
                    subtitle = "Kosakata 食品, 所有, 抬, dan 弹",
                    grammarNote = "Tata tertib galeri & aktivitas seni: 食品 (shípǐn - makanan/pangan), 所有 (suǒyǒu - semua/seluruh), 抬 (tái - mengangkat bersama), 弹 (tán - memetik gitar/guzheng/piano). Pola: 令人赞叹不已.",
                    newWords = listOf(
                        Word("w92_9", "食品", "shípǐn", "Makanan / pangan", "Benda", "美术馆内禁止携带任何食品和饮料。", "Měishùguǎn nèi jìnzhǐ xiédài rènhé shípǐn hé yǐnliào.", "Di dalam museum seni dilarang membawa makanan dan minuman."),
                        Word("w92_10", "所有", "suǒyǒu", "Semua / seluruh", "Sifat", "他写的所有诗歌都富有艺术魅力。", "Tā xiě de suǒyǒu shīgē dōu fùyǒu yìshù mèilì.", "Semua puisi yang ia tulis penuh dengan pesona seni."),
                        Word("w92_11", "抬", "tái", "Mengangkat bersama", "Kerja", "两位工作人员小心翼翼地抬起那幅大画框。", "Liǎngwèi gōngzuòrényuán xiǎoxīnyìyì de tái qǐ nà fú dà huàkuàng.", "Dua petugas mengangkat bingkai lukisan besar itu dengan hati-hati."),
                        Word("w92_12", "弹", "tán", "Memetik / main piano", "Kerja", "画廊角落里，一位乐手正在弹古筝。", "Huàláng jiǎoluò lǐ, yí wèi yuèshǒu zhèngzài tán gǔzhēng.", "Di sudut galeri, seorang musisi sedang memetik guzheng.")
                    ),
                    exercises = bab92Stage3Part1Exercises,
                    exercisesPart1 = bab92Stage3Part1Exercises,
                    exercisesPart2 = bab92Stage3Part2Exercises
                ),
                Lesson(
                    id = "u92_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 92",
                    subtitle = "Kosakata 小说, 小组, 辛苦, dan 艺术",
                    grammarNote = "Sastra & perbandingan gaya klasik-modern: 小说 (xiǎoshuō - novel), 小组 (xiǎozǔ - kelompok kecil/tim), 辛苦 (xīnkǔ - kerja keras/lelah), 艺术 (yìshù - seni). Pola: 既有传统韵味，又有现代气息.",
                    newWords = listOf(
                        Word("w92_13", "小说", "xiǎoshuō", "Novel / fiksi", "Benda", "这部经典小说描写生动，人物鲜明。", "Zhè bù jīngdiǎn xiǎoshuō miáoxiě shēngdòng, rénwù xiānmíng.", "Novel klasik ini penggambarannya hidup dan tokohnya kuat."),
                        Word("w92_14", "小组", "xiǎozǔ", "Kelompok kecil / tim", "Benda", "我们的读书小组每周聚会分享书评。", "Wǒmen de dúshū xiǎozǔ měizhōu jùhuì fēnxiǎng shūpíng.", "Kelompok baca kami berkumpul setiap minggu berbagi ulasan buku."),
                        Word("w92_15", "辛苦", "xīnkǔ", "Kerja keras / lelah", "Sifat", "艺术创作虽然辛苦，但收获满满成就感。", "Yìshù chuàngzuò suīrán xīnkǔ, dàn shōuhuò mǎnmǎn chéngjiùgǎn.", "Penciptaan karya seni melelahkan tetapi memberi kepuasan besar."),
                        Word("w92_16", "艺术", "yìshù", "Seni", "Benda", "经常参观艺术展览能培养我们的审美能力。", "Jīngcháng cānguān yìshù zhǎnlǎn néng péiyǎng wǒmen de shěnměi nénglì.", "Sering mengunjungi pameran seni menumbuhkan kepekaan estetika.")
                    ),
                    exercises = bab92Stage4Part1Exercises,
                    exercisesPart1 = bab92Stage4Part1Exercises,
                    exercisesPart2 = bab92Stage4Part2Exercises
                ),
                Lesson(
                    id = "u92_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 92",
                    subtitle = "Kosakata 原来, 之中, 自学, dan 作品",
                    grammarNote = "Sintesis belajar seni & apresiasi karya: 原来 (yuánlái - ternyata/semula), 之中 (zhīzhōng - di tengah/di antara), 自学 (zìxué - belajar otodidak), 作品 (zuòpǐn - karya seni/sastra).",
                    newWords = listOf(
                        Word("w92_17", "原来", "yuánlái", "Ternyata / semula", "Keterangan", "原来这首诗的作者是我们的校友。", "Yuánlái zhè shǒu shī de zuòzhě shì wǒmen de xiàoyǒu.", "Ternyata penulis puisi ini adalah alumni sekolah kami."),
                        Word("w92_18", "之中", "zhīzhōng", "Di tengah / di antara", "Benda", "在众多参展画作之中，这幅最动人。", "Zài zhòngduō cānzhǎn huàzuò zhīzhōng, zhè fú zuì dòngrén.", "Di antara banyak lukisan pameran, lukisan ini paling menyentuh."),
                        Word("w92_19", "自学", "zìxué", "Belajar otodidak", "Kerja", "他靠坚持在家自学了书法和水彩画。", "Tā kào jiānchí zàijiā zìxué le shūfǎ hé shuǐcǎihuà.", "Dengan tekun ia belajar kaligrafi dan cat air secara otodidak."),
                        Word("w92_20", "作品", "zuòpǐn", "Karya seni / sastra", "Benda", "优秀的文学作品总是值得反复细细品味。", "Yōuxiù de wénxué zuòpǐn zǒngshì zhídé fǎnfù xìxì pǐnwèi.", "Karya sastra unggul selalu layak dibaca ulang dan dihayati.")
                    ),
                    exercises = bab92Stage5Part1Exercises,
                    exercisesPart1 = bab92Stage5Part1Exercises,
                    exercisesPart2 = bab92Stage5Part2Exercises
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
                PathNode("u93_n1", "Kota Kuno & Adat Rakyat", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u93_l1"),
                PathNode("u93_n2", "Pertukaran & Festival", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u93_l2"),
                PathNode("u93_n3", "Warisan Leluhur & Etnis", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u93_l3"),
                PathNode("u93_n4", "Perayaan & Kerajinan Kuno", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u93_l4"),
                PathNode("u93_n5", "Pelestarian & Doa Baik", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u93_l5"),
                PathNode("u93_n6", "Kuis Cerita Bab 93", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u93_l1"),
                PathNode("u93_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u93_l1"),
                PathNode("u93_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u93_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u93_l1",
                    title = "Fondasi Kosakata Inti Bab 93",
                    subtitle = "Kosakata 不便, 不如, 大夫, dan 逛",
                    grammarNote = "Fondasi tradisi & perbandingan pengalaman: 不便 (búbiàn - tidak praktis), 不如 (bùrú - tidak sebaik / lebih baik), 大夫 (dàifu - dokter/tabib), 逛 (guàng - berkeliling). Pola: 与其..., 不如... dan 世代相传.",
                    newWords = listOf(
                        Word("w93_1", "不便", "búbiàn", "Tidak praktis / merepotkan", "Sifat", "古镇的石板路较窄，开车进出有些不便。", "Gǔzhèn de shíbǎnlù jiào zhǎi, kāichē jìnchū yǒuxiē búbiàn.", "Jalan batu kota kuno sempit sehingga agak tidak praktis dilalui mobil."),
                        Word("w93_2", "不如", "bùrú", "Tidak sebaik / lebih baik", "Kerja", "与其只看书，不如亲自去体验传统风俗。", "Yǔqí zhǐ kàn shū, bùrú qīnzì qù tǐyàn chuántǒng fēngsú.", "Daripada hanya membaca buku, lebih baik alami langsung adat tradisi."),
                        Word("w93_3", "大夫", "dàifu", "Dokter / tabib", "Benda", "那位老中医大夫掌握着世代相传的医术。", "Nàwèi lǎo zhōngyī dàifu zhǎngwò zhe shìdài xiāngchuán de yīshù.", "Tabib senior pengobatan tradisional itu mewarisi ilmu turun-temurun."),
                        Word("w93_4", "逛", "guàng", "Berjalan-jalan / keliling", "Kerja", "春节期间，全家人都喜欢去逛庙会。", "Chūnjié qījiān, quánjiā rén dōu xǐhuan qù guàng miàohuì.", "Saat Imlek, seluruh keluarga suka berkeliling pasar festival klenteng.")
                    ),
                    exercises = bab93Stage1Part1Exercises,
                    exercisesPart1 = bab93Stage1Part1Exercises,
                    exercisesPart2 = bab93Stage1Part2Exercises
                ),
                Lesson(
                    id = "u93_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 93",
                    subtitle = "Kosakata 交流, 节假日, 经历, dan 举行",
                    grammarNote = "Pertukaran lintas budaya & penyelenggaraan festival: 交流 (jiāoliú - pertukaran/komunikasi), 节假日 (jiéjiàrì - hari libur & perayaan), 经历 (jīnglì - mengalami/pengalaman), 举行 (jǔxíng - menyelenggarakan).",
                    newWords = listOf(
                        Word("w93_5", "交流", "jiāoliú", "Pertukaran / komunikasi", "Kerja", "文化交流活动增进了各国青年的友谊。", "Wénhuà jiāoliú huódòng zēngjìn le gèguó qīngnián de yǒuyì.", "Kegiatan pertukaran budaya mempererat persahabatan pemuda antarnegara."),
                        Word("w93_6", "节假日", "jiéjiàrì", "Hari libur & perayaan", "Benda", "每逢节假日，大街小巷都挂起红灯笼。", "Měiféng jiéjiàrì, dàjiē xiǎoxiàng dōu guàqǐ hóng dēnglong.", "Setiap hari libur perayaan, jalanan dihiasi lentera merah."),
                        Word("w93_7", "经历", "jīnglì", "Mengalami / pengalaman", "Kerja", "这座古城经历了百年沧桑却依然保存完好。", "Zhè zuò gǔchéng jīnglì le bǎinián cāngsāng què yīrán bǎocún wánhǎo.", "Kota kuno ini melewati perubahan ratusan tahun namun tetap terjaga."),
                        Word("w93_8", "举行", "jǔxíng", "Menyelenggarakan", "Kerja", "每年端午节河上都会举行热闹的龙舟赛。", "Měinián Duānwǔjié hé shàng dōu huì jǔxíng rènào de lóngzhōusài.", "Setiap Festival Perahu Naga digelar lomba dayung meriah di sungai.")
                    ),
                    exercises = bab93Stage2Part1Exercises,
                    exercisesPart1 = bab93Stage2Part1Exercises,
                    exercisesPart2 = bab93Stage2Part2Exercises
                ),
                Lesson(
                    id = "u93_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 93",
                    subtitle = "Kosakata 留, 流, 留下, dan 民族",
                    grammarNote = "Pelestarian sejarah & identitas etnis: 留 (liú - menyimpan/tinggal), 流 (liú - mengalir/beredar), 留下 (liúxia - meninggalkan/mewariskan), 民族 (mínzú - suku bangsa). Pola: 具有...特色 dan 体现了...精神.",
                    newWords = listOf(
                        Word("w93_9", "留", "liú", "Menyimpan / tinggal", "Kerja", "我们要把这些古建筑完整地留给后人。", "Wǒmen yào bǎ zhèxiē gǔ jiànzhù wánzhěng de liú gěi hòurén.", "Kita harus melestarikan bangunan kuno ini utuh bagi generasi mendatang."),
                        Word("w93_10", "流", "liú", "Mengalir / beredar", "Kerja", "这条长河静静流过古村已经上千年。", "Zhè tiáo chánghé jìngjìng liú guò gǔcūn yǐjīng shàngqiānnián.", "Sungai panjang ini mengalir tenang melewati desa kuno ribuan tahun."),
                        Word("w93_11", "留下", "liúxia", "Meninggalkan / mewariskan", "Kerja", "祖先为我们留下了极其宝贵的文化财富。", "Zǔxiān wèi wǒmen liúxia le jíqí bǎoguì de wénhuà cáifù.", "Leluhur mewariskan kekayaan budaya yang sangat berharga bagi kita."),
                        Word("w93_12", "民族", "mínzú", "Suku bangsa / etnis", "Benda", "每个民族都具有独特的服饰和舞蹈。", "Měi ge mínzú dōu jùyǒu dútè de fúshì hé wǔdǎo.", "Setiap suku bangsa memiliki pakaian adat dan tarian yang unik.")
                    ),
                    exercises = bab93Stage3Part1Exercises,
                    exercisesPart1 = bab93Stage3Part1Exercises,
                    exercisesPart2 = bab93Stage3Part2Exercises
                ),
                Lesson(
                    id = "u93_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 93",
                    subtitle = "Kosakata 末, 庆祝, 少数, dan 首先",
                    grammarNote = "Sejarah, perayaan & pelestarian kerajinan: 末 (mò - akhir/penghujung), 庆祝 (qìngzhù - merayakan), 少数 (shǎoshù - minoritas/sedikit), 首先 (shǒuxiān - pertama-tama). Pola: 有着悠久的历史.",
                    newWords = listOf(
                        Word("w93_13", "末", "mò", "Akhir / penghujung", "Benda", "这座古桥建于十九世纪末，历史悠久。", "Zhè zuò gǔqiáo jiàn yú shíjiǔ shìjì mò, lìshǐ yōujiǔ.", "Jembatan kuno ini dibangun akhir abad ke-19 dan bersejarah panjang."),
                        Word("w93_14", "庆祝", "qìngzhù", "Merayakan", "Kerja", "大家聚集在广场上一起庆祝传统佳节。", "Dàjiā jùjí zài guǎngchǎng shàng yìqǐ qìngzhù chuántǒng jiājié.", "Semua orang berkumpul di alun-alun merayakan hari raya tradisional."),
                        Word("w93_15", "少数", "shǎoshù", "Minoritas / sebagian kecil", "Benda", "这种少数民族刺绣具有鲜明的艺术特色。", "Zhè zhǒng shǎoshù mínzú cìxiù jùyǒu xiānmíng de yìshù tèsè.", "Sulaman etnis minoritas ini memiliki ciri khas seni yang mencolok."),
                        Word("w93_16", "首先", "shǒuxiān", "Pertama-tama", "Keterangan", "保护文化遗产，首先要了解它的历史背景。", "Bǎohù wénhuà yíchǎn, shǒuxiān yào liǎojiě tā de lìshǐ bèijǐng.", "Melindungi warisan budaya, pertama-tama pahami latar sejarahnya.")
                    ),
                    exercises = bab93Stage4Part1Exercises,
                    exercisesPart1 = bab93Stage4Part1Exercises,
                    exercisesPart2 = bab93Stage4Part2Exercises
                ),
                Lesson(
                    id = "u93_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 93",
                    subtitle = "Kosakata 信心, 引起, 远离, dan 祝",
                    grammarNote = "Sintesis pelestarian warisan & ucapan hari raya: 信心 (xìnxīn - keyakinan), 引起 (yǐnqǐ - menimbulkan/menarik), 远离 (yuǎnlí - menjauhi), 祝 (zhù - mendoakan/mengucapkan selamat).",
                    newWords = listOf(
                        Word("w93_17", "信心", "xìnxīn", "Keyakinan / percaya diri", "Benda", "我们对传承优秀传统文化充满信心。", "Wǒmen duì chuánchéng yōuxiù chuántǒng wénhuà chōngmǎn xìnxīn.", "Kita penuh keyakinan melestarikan budaya tradisional yang luhur."),
                        Word("w93_18", "引起", "yǐnqǐ", "Menimbulkan / menarik", "Kerja", "这处古迹的发现引起了广泛关注。", "Zhè chù gǔjì de fāxiàn yǐnqǐ le guǎngfàn guānzhù.", "Penemuan situs bersejarah ini menarik perhatian luas."),
                        Word("w93_19", "远离", "yuǎnlí", "Menjauhi / jauh dari", "Kerja", "这座远离喧嚣的古村保留着纯朴民风。", "Zhè zuò yuǎnlí xuānxiāo de gǔcūn bǎoliú zhe chúnpǔ mínfēng.", "Desa kuno yang jauh dari kebisingan ini menjaga tradisi yang murni."),
                        Word("w93_20", "祝", "zhù", "Mendoakan / selamat", "Kerja", "佳节来临，祝您全家幸福安康，吉祥如意。", "Jiājié láilín, zhù nín quánjiā xìngfú ānkāng, jíxiáng rúyì.", "Menyambut hari raya, semoga keluarga Anda sehat, bahagia, dan sejahtera.")
                    ),
                    exercises = bab93Stage5Part1Exercises,
                    exercisesPart1 = bab93Stage5Part1Exercises,
                    exercisesPart2 = bab93Stage5Part2Exercises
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
                PathNode("u94_n1", "Angin, Alam & Suhu Rendah", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u94_l1"),
                PathNode("u94_n2", "Cuaca Ekstrem & Musim", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u94_l2"),
                PathNode("u94_n3", "Hutan, Langit & Udara Sejuk", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u94_l3"),
                PathNode("u94_n4", "Iklim, Celsius & Tanah", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u94_l4"),
                PathNode("u94_n5", "Suhu, Kabut & Awan", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u94_l5"),
                PathNode("u94_n6", "Kuis Cerita Bab 94", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u94_l1"),
                PathNode("u94_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u94_l1"),
                PathNode("u94_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u94_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u94_l1",
                    title = "Fondasi Kosakata Inti Bab 94",
                    subtitle = "Kosakata 吹, 大自然, 倒, dan 低温",
                    grammarNote = "Fondasi fenomena alam & cuaca: 吹 (chuī - bertiup/meniup), 大自然 (dàzìrán - alam semesta), 倒 (dào - justru/sebaliknya), 低温 (dīwēn - suhu rendah). Kenali proses alam 结冰 (membeku) dan 融化 (mencair).",
                    newWords = listOf(
                        Word("w94_1", "吹", "chuī", "Bertiup / meniup", "Kerja", "傍晚凉爽的海风轻轻吹过沙滩。", "Bàngwǎn liángshuǎng de hǎifēng qīngqīng chuī guò shātān.", "Angin laut sejuk bertiup pelan melintasi pantai saat senja."),
                        Word("w94_2", "大自然", "dàzìrán", "Alam semesta", "Benda", "保护生态平衡就是守护美丽的大自然。", "Bǎohù shēngtài pínghéng jiùshì shǒuhù měilì de dàzìrán.", "Menjaga keseimbangan ekosistem berarti melindungi keindahan alam."),
                        Word("w94_3", "倒", "dào", "Justru / sebaliknya", "Keterangan", "今天虽然多云，天气倒显得十分凉爽。", "Jīntiān suīrán duōyún, tiānqì dào xiǎnde shífēn liángshuǎng.", "Meski hari ini berawan, udaranya justru terasa sangat sejuk."),
                        Word("w94_4", "低温", "dīwēn", "Suhu rendah", "Benda", "持续的低温让北方湖面结了厚冰。", "Chíxù de dīwēn ràng běifāng húmiàn jié le hòubīng.", "Suhu rendah berkepanjangan membuat permukaan danau utara membeku.")
                    ),
                    exercises = bab94Stage1Part1Exercises,
                    exercisesPart1 = bab94Stage1Part1Exercises,
                    exercisesPart2 = bab94Stage1Part2Exercises
                ),
                Lesson(
                    id = "u94_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 94",
                    subtitle = "Kosakata 干, 高温, 寒冷, dan 忽然",
                    grammarNote = "Cuaca ekstrem & perubahan mendadak: 干 (gān - kering), 高温 (gāowēn - suhu tinggi), 寒冷 (hánlěng - sangat dingin), 忽然 (hūrán - tiba-tiba). Pola: 刮起大风, 下起暴雨, 加速蒸发.",
                    newWords = listOf(
                        Word("w94_5", "干", "gān", "Kering", "Sifat", "因为很久没有下雨，田里的泥土非常干。", "Yīnwèi hěnjiǔ méiyǒu xiàyǔ, tiánlǐ de nítǔ fēicháng gān.", "Karena lama tidak hujan, tanah di ladang menjadi sangat kering."),
                        Word("w94_6", "高温", "gāowēn", "Suhu tinggi", "Benda", "连续高温导致河水加速蒸发并明显下降。", "Liánxù gāowēn dǎozhì héshuǐ jiāsù zhēngfā bìng míngxiǎn xiàjiàng.", "Suhu tinggi terus-menerus membuat air sungai cepat menguap."),
                        Word("w94_7", "寒冷", "hánlěng", "Sangat dingin", "Sifat", "寒冷的冬天来临时，候鸟飞往南方。", "Hánlěng de dōngtiān láilín shí, hòuniǎo fēi wǎng nánfāng.", "Saat musim dingin sangat dingin tiba, burung migran terbang ke selatan."),
                        Word("w94_8", "忽然", "hūrán", "Tiba-tiba", "Keterangan", "原本晴朗的天空忽然刮起大风下起暴雨。", "Yuánběn qínglǎng de tiānkōng hūrán guāqǐ dàfēng xiàqǐ bàoyǔ.", "Langit cerah tiba-tiba bertiup angin kencang dan turun hujan badai.")
                    ),
                    exercises = bab94Stage2Part1Exercises,
                    exercisesPart1 = bab94Stage2Part1Exercises,
                    exercisesPart2 = bab94Stage2Part2Exercises
                ),
                Lesson(
                    id = "u94_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 94",
                    subtitle = "Kosakata 火, 降温, 空, dan 凉",
                    grammarNote = "Transisi musim & ekosistem hutan: 火 (huǒ - api/kebakaran), 降温 (jiàngwēn - penurunan suhu), 空 (kōng - langit/kosong), 凉 (liáng - sejuk/dingin). Pola: 随着季节的变化, 渐渐转凉.",
                    newWords = listOf(
                        Word("w94_9", "火", "huǒ", "Api / kebakaran", "Benda", "干燥季节严禁在森林里用火防止火灾。", "Gānzào jìjié yánjìn zài sēnlín lǐ yòng huǒ fángzhǐ huǒzāi.", "Di musim kering dilarang menyalakan api di hutan mencegah kebakaran."),
                        Word("w94_10", "降温", "jiàngwēn", "Penurunan suhu", "Kerja", "受冷空气影响，明天全市将大幅降温。", "Shòu lěngkōngqì yǐngxiǎng, míngtiān quánshì jiāng dàfú jiàngwēn.", "Dipengaruhi udara dingin, besok seluruh kota turun suhu drastis."),
                        Word("w94_11", "空", "kōng", "Langit / kosong", "Sifat", "一群海鸥在蔚蓝的空中自由飞翔。", "Yì qún hǎiōu zài wèilán de kōngzhōng zìyóu fēixiáng.", "Sekawanan burung camar terbang bebas di angkasa biru."),
                        Word("w94_12", "凉", "liáng", "Sejuk / dingin", "Sifat", "随着季节的变化，早晚天气渐渐转凉。", "Suízhe jìjié de biànhuà, zǎowǎn tiānqì jiànjiàn zhuǎn liáng.", "Seiring pergantian musim, udara pagi dan malam perlahan sejuk.")
                    ),
                    exercises = bab94Stage3Part1Exercises,
                    exercisesPart1 = bab94Stage3Part1Exercises,
                    exercisesPart2 = bab94Stage3Part2Exercises
                ),
                Lesson(
                    id = "u94_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 94",
                    subtitle = "Kosakata 气候, 气温, 摄氏度, dan 土",
                    grammarNote = "Iklim global & pengukuran suhu: 气候 (qìhòu - iklim), 气温 (qìwēn - suhu udara), 摄氏度 (shèshìdù - derajat Celsius), 土 (tǔ - tanah). Pola: 气温渐渐转暖 dan 鲜花纷纷绽放.",
                    newWords = listOf(
                        Word("w94_13", "气候", "qìhòu", "Iklim", "Benda", "全球气候变化对地球生态产生了深远影响。", "Quánqiú qìhòu biànhuà duì dìqiú shēngtài chǎnshēng le shēnyuǎn yǐngxiǎng.", "Perubahan iklim global berdampak mendalam bagi ekosistem bumi."),
                        Word("w94_14", "气温", "qìwēn", "Suhu udara", "Benda", "进入春季后，气温渐渐转暖，鲜花纷纷绽放。", "Jìnrù chūnjì hòu, qìwēn jiànjiàn zhuǎnnuǎn, xiānhuā fēnfēn zhànfàng.", "Memasuki musim semi, suhu menghangat dan bunga bermekaran."),
                        Word("w94_15", "摄氏度", "shèshìdù", "Derajat Celsius", "Satuan", "水在零摄氏度以下就会结冰变成固体。", "Shuǐ zài líng shèshìdù yǐxià jiù huì jiébīng biànchéng gùtǐ.", "Air di bawah nol derajat Celsius akan membeku menjadi padat."),
                        Word("w94_16", "土", "tǔ", "Tanah", "Benda", "春雨滋润了土地，种子开始破土发芽。", "Chūnyǔ zīrùn le tǔdì, zhǒngzi kāishǐ pò tǔ fāyá.", "Hujan musim semi membasahi tanah, benih mulai menembus tanah bertunas.")
                    ),
                    exercises = bab94Stage4Part1Exercises,
                    exercisesPart1 = bab94Stage4Part1Exercises,
                    exercisesPart2 = bab94Stage4Part2Exercises
                ),
                Lesson(
                    id = "u94_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 94",
                    subtitle = "Kosakata 温度, 烟, 云, dan 着",
                    grammarNote = "Sintesis fenomena langit & keselamatan cuaca: 温度 (wēndù - temperatur/suhu), 烟 (yān - asap/kabut tipis), 云 (yún - awan), 着 (zháo - tersulut/terkena, seperti 着凉 dan 着火).",
                    newWords = listOf(
                        Word("w94_17", "温度", "wēndù", "Temperatur / suhu", "Benda", "海水温度持续升高威胁着珊瑚的生存。", "Hǎishuǐ wēndù chíxù shēnggāo wēixié zhe shānhú de shēngcún.", "Suhu air laut yang terus naik mengancam kelangsungan terumbu karang."),
                        Word("w94_18", "烟", "yān", "Asap / kabut tipis", "Benda", "远处的火山口正缓缓冒出白色的烟。", "Yuǎnchù de huǒshānkǒu zhèng huǎnhuǎn màochū báisè de yān.", "Kawah gunung berapi di kejauhan mengepulkan asap putih pelan."),
                        Word("w94_19", "云", "yún", "Awan", "Benda", "蓝天上的白云随着山风缓缓飘动。", "Lántiān shàng de bái yún suízhe shānfēng huǎnhuǎn piāodòng.", "Awan putih di langit biru bergerak perlahan mengikuti angin gunung."),
                        Word("w94_20", "着", "zháo", "Tersulut / terkena", "Kerja", "今晚气温骤降，在山里露营千万别着凉。", "Jīnwǎn qìwēn zhòujiàng, zài shānlǐ lùyíng qiānwàn bié zháo liáng.", "Malam ini suhu turun drastis, jangan sampai kedinginan saat berkemah.")
                    ),
                    exercises = bab94Stage5Part1Exercises,
                    exercisesPart1 = bab94Stage5Part1Exercises,
                    exercisesPart2 = bab94Stage5Part2Exercises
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
                PathNode("u95_n1", "Konservasi & Cagar Alam", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u95_l1"),
                PathNode("u95_n2", "Ramah Lingkungan & Satwa", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u95_l2"),
                PathNode("u95_n3", "Taman Nasional & Hutan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u95_l3"),
                PathNode("u95_n4", "Kebersihan, Flora & Fauna", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u95_l4"),
                PathNode("u95_n5", "Penghijauan & Bumi Lestari", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u95_l5"),
                PathNode("u95_n6", "Kuis Cerita Bab 95", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u95_l1"),
                PathNode("u95_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u95_l1"),
                PathNode("u95_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u95_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u95_l1",
                    title = "Fondasi Kosakata Inti Bab 95",
                    subtitle = "Kosakata 保护, 茶叶, 大约, dan 感动",
                    grammarNote = "Fondasi konservasi & kepedulian alam: 保护 (bǎohù - melindungi), 茶叶 (cháyè - daun teh), 大约 (dàyuē - kira-kira), 感动 (gǎndòng - terharu/menyentuh). Pola: 保护环境人人有责 dan 采取措施.",
                    newWords = listOf(
                        Word("w95_1", "保护", "bǎohù", "Melindungi", "Kerja", "保护环境和减少污染，人人有责。", "Bǎohù huánjìng hé jiǎnshǎo wūrǎn, rénrén yǒuzé.", "Melindungi lingkungan dan mengurangi polusi adalah tanggung jawab bersama."),
                        Word("w95_2", "茶叶", "cháyè", "Daun teh", "Benda", "高山生态茶园产的有机茶叶清香扑鼻。", "Gāoshān shēngtài cháyuán chǎn de yǒujī cháyè qīngxiāng pūbí.", "Daun teh organik dari kebun ekologi pegunungan beraroma segar."),
                        Word("w95_3", "大约", "dàyuē", "Kira-kira / sekitar", "Keterangan", "这片自然保护区大约栖息着两百只珍稀鸟类。", "Zhè piàn zìrán bǎohùqū dàyuē qīxī zhe liǎngbǎi zhī zhēnxī niǎolèi.", "Cagar alam ini dihuni sekitar dua ratus ekor burung langka."),
                        Word("w95_4", "感动", "gǎndòng", "Terharu / menyentuh", "Kerja", "志愿者救助海龟的故事让我们深受感动。", "Zhìyuànzhě jiùzhù hǎiguī de gùshi ràng wǒmen shēnshòu gǎndòng.", "Kisah sukarelawan menyelamatkan penyu laut sangat menyentuh hati.")
                    ),
                    exercises = bab95Stage1Part1Exercises,
                    exercisesPart1 = bab95Stage1Part1Exercises,
                    exercisesPart2 = bab95Stage1Part2Exercises
                ),
                Lesson(
                    id = "u95_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 95",
                    subtitle = "Kosakata 环保, 节约, 老虎, dan 年龄",
                    grammarNote = "Kampanye ramah lingkungan & hemat sumber daya: 环保 (huánbǎo - ramah lingkungan), 节约 (jiéyuē - menghemat), 老虎 (lǎohǔ - harimau), 年龄 (niánlíng - usia). Pola: 呼吁/提倡 dan 如果不...就会...",
                    newWords = listOf(
                        Word("w95_5", "环保", "huánbǎo", "Ramah lingkungan", "Sifat", "我们提倡购物时自带环保布袋减少塑料。", "Wǒmen tíchàng gòuwù shí zìdài huánbǎo bùdài jiǎnshǎo sùliào.", "Kami menganjurkan membawa tas kain ramah lingkungan saat belanja."),
                        Word("w95_6", "节约", "jiéyuē", "Menghemat", "Kerja", "如果不节约水电，地球资源就会越来越少。", "Rúguǒ bù jiéyuē shuǐdiàn, dìqiú zīyuán jiù huì yuèláiyuè shǎo.", "Jika tidak menghemat air dan listrik, sumber daya bumi menipis."),
                        Word("w95_7", "老虎", "lǎohǔ", "Harimau", "Benda", "野生老虎是珍稀保护动物，需要守护栖息地。", "Yěshēng lǎohǔ shì zhēnxī bǎohù dòngwù, xūyào shǒuhù qīxīdì.", "Harimau liar adalah satwa dilindungi yang habitatnya perlu dijaga."),
                        Word("w95_8", "年龄", "niánlíng", "Usia / umur", "Benda", "科学家通过年轮判断这棵古树的年龄。", "Kēxuéjiā tōngguò niánlún pànduàn zhè kē gǔshù de niánlíng.", "Ilmuwan memperkirakan usia pohon kuno lewat lingkaran tahunnya.")
                    ),
                    exercises = bab95Stage2Part1Exercises,
                    exercisesPart1 = bab95Stage2Part1Exercises,
                    exercisesPart2 = bab95Stage2Part2Exercises
                ),
                Lesson(
                    id = "u95_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 95",
                    subtitle = "Kosakata 千万, 生, 食物, dan 树林",
                    grammarNote = "Etika wisata alam & pelestarian hutan: 千万 (qiānwàn - pastikan/jangan sekali-kali), 生 (shēng - melahirkan/tumbuh), 食物 (shíwù - makanan), 树林 (shùlín - hutan). Gunakan kata penggolong 片, 群, 只.",
                    newWords = listOf(
                        Word("w95_9", "千万", "qiānwàn", "Jangan sekali-kali", "Keterangan", "去国家公园游玩时，千万不要乱扔垃圾。", "Qù guójiā gōngyuán yóuwán shí, qiānwàn búyào luànrēng lājī.", "Saat berkunjung ke taman nasional, jangan membuang sampah sembarangan."),
                        Word("w95_10", "生", "shēng", "Melahirkan / tumbuh", "Kerja", "保护基地的大熊猫妈妈刚刚生了双胞胎。", "Bǎohù jīdì de dàxióngmāo māma gānggāng shēng le shuāngbāotāi.", "Induk panda raksasa di pusat konservasi baru melahirkan kembar."),
                        Word("w95_11", "食物", "shíwù", "Makanan", "Benda", "新鲜的竹子是大熊猫最主要的食物。", "Xīnxiān de zhúzi shì dàxióngmāo zuì zhǔyào de shíwù.", "Bambu segar merupakan makanan utama panda raksasa."),
                        Word("w95_12", "树林", "shùlín", "Hutan / rimba", "Benda", "那片茂密的树林里住着一群小鸟。", "Nà piàn màomì de shùlín lǐ zhù zhe yì qún xiǎoniǎo.", "Di dalam hutan rimbun itu tinggal sekawanan burung kecil.")
                    ),
                    exercises = bab95Stage3Part1Exercises,
                    exercisesPart1 = bab95Stage3Part1Exercises,
                    exercisesPart2 = bab95Stage3Part2Exercises
                ),
                Lesson(
                    id = "u95_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 95",
                    subtitle = "Kosakata 躺, 卫生, 鲜花, dan 熊",
                    grammarNote = "Flora, fauna & kebersihan ruang publik: 躺 (tǎng - berbaring), 卫生 (wèishēng - kebersihan/sanitasi), 鲜花 (xiānhuā - bunga segar), 熊 (xióng - beruang). Gunakan kata penggolong 朵, 头, 只.",
                    newWords = listOf(
                        Word("w95_13", "躺", "tǎng", "Berbaring", "Kerja", "一只小熊猫悠闲地躺在草地上晒太阳。", "Yì zhī xiǎoxióngmāo yōuxián de tǎng zài cǎodì shàng shài tàiyáng.", "Seekor panda kecil berbaring santai di rumput berjemur."),
                        Word("w95_14", "卫生", "wèishēng", "Kebersihan / sanitasi", "Benda", "爱护公共卫生能让城市变得更加整洁美丽。", "Àihù gōnggòng wèishēng néng ràng chéngshì biànde gèngjiā zhěngjié měilì.", "Menjaga kebersihan umum membuat kota semakin bersih dan indah."),
                        Word("w95_15", "鲜花", "xiānhuā", "Bunga segar", "Benda", "春天的植物园里盛开着一朵朵鲜花。", "Chūntiān de zhíwùyuán lǐ shèngkāi zhe yì duǒduǒ xiānhuā.", "Di kebun raya musim semi bermekaran sekuntum demi sekuntum bunga."),
                        Word("w95_16", "熊", "xióng", "Beruang", "Benda", "海冰融化严重影响了北极熊的生存。", "Hǎibīng rónghuà yánzhòng yǐngxiǎng le běijí xióng de shēngcún.", "Mencairnya es laut berdampak serius bagi kelangsungan beruang kutub.")
                    ),
                    exercises = bab95Stage4Part1Exercises,
                    exercisesPart1 = bab95Stage4Part1Exercises,
                    exercisesPart2 = bab95Stage4Part2Exercises
                ),
                Lesson(
                    id = "u95_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 95",
                    subtitle = "Kosakata 叶子, 一生, 植物, dan 种",
                    grammarNote = "Sintesis penghijauan & keberlanjutan bumi: 叶子 (yèzi - daun), 一生 (yìshēng - seumur hidup), 植物 (zhíwù - tumbuhan), 种 (zhòng - menanam). Gunakan kata penggolong 棵 untuk pohon.",
                    newWords = listOf(
                        Word("w95_17", "叶子", "yèzi", "Daun", "Benda", "绿色的叶子能吸收二氧化碳并释放氧气。", "Lǜsè de yèzi néng xīshōu èryǎnghuàtàn bìng shìfàng yǎngqì.", "Daun hijau menyerap karbon dioksida dan melepaskan oksigen."),
                        Word("w95_18", "一生", "yìshēng", "Seumur hidup", "Benda", "这位植物学家把一生都奉献给了环保事业。", "Zhèwèi zhíwùxuéjiā bǎ yìshēng dōu fèngxiàn gěi le huánbǎo shìyè.", "Ahli botani ini mendedikasikan seluruh hidupnya bagi pelestarian alam."),
                        Word("w95_19", "植物", "zhíwù", "Tumbuhan / tanaman", "Benda", "绿色植物不仅美化环境，还能净化空气。", "Lǜsè zhíwù bùjǐn měihuà huánjìng, hái néng jìnghuà kōngqì.", "Tumbuhan hijau memperindah lingkungan sekaligus menjernihkan udara."),
                        Word("w95_20", "种", "zhòng", "Menanam", "Kerja", "植树节那天，同学们在山坡上种了许多树苗。", "Zhíshùjié nàtiān, tóngxuémen zài shānpō shàng zhòng le xǔduō shùmiáo.", "Pada Hari Menanam Pohon, para siswa menanam banyak bibit pohon.")
                    ),
                    exercises = bab95Stage5Part1Exercises,
                    exercisesPart1 = bab95Stage5Part1Exercises,
                    exercisesPart2 = bab95Stage5Part2Exercises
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
                PathNode("u96_n1", "Prosedur, Keamanan & Hukum", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u96_l1"),
                PathNode("u96_n2", "Hak Warga & Lalu Lintas", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u96_l2"),
                PathNode("u96_n3", "Batas Waktu & Tata Tertib", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u96_l3"),
                PathNode("u96_n4", "Izin, Disiplin & Standar", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u96_l4"),
                PathNode("u96_n5", "Regulasi Resmi & Keadilan", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u96_l5"),
                PathNode("u96_n6", "Kuis Cerita Bab 96", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u96_l1"),
                PathNode("u96_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u96_l1"),
                PathNode("u96_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u96_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u96_l1",
                    title = "Fondasi Kosakata Inti Bab 96",
                    subtitle = "Kosakata 办公, 刀, 儿童, dan 法",
                    grammarNote = "Fondasi regulasi & perlindungan hukum: 办公 (bàngōng - urusan resmi), 刀 (dāo - pisau), 儿童 (értóng - anak-anak), 法 (fǎ - hukum). Pola: 严禁..., 受到法律保护, 被依法追究责任.",
                    newWords = listOf(
                        Word("w96_1", "办公", "bàngōng", "Urusan resmi / bekerja", "Kerja", "政务中心工作人员严格依法规范办公。", "Zhèngwù zhōngxīn gōngzuòrényuán yángé yīfǎ guīfàn bàngōng.", "Petugas layanan publik bekerja tertib sesuai hukum."),
                        Word("w96_2", "刀", "dāo", "Pisau / benda tajam", "Benda", "安检规定严禁乘客携带水果刀上车。", "Ānjiǎn guīdìng yánjìn chéngkè xiédài shuǐguǒ dāo shàngchē.", "Aturan keamanan melarang keras penumpang membawa pisau naik kereta."),
                        Word("w96_3", "儿童", "értóng", "Anak-anak", "Benda", "儿童的合法权益受到国家法律保护。", "Értóng de héfǎ quányì shòudào guójiā fǎlǜ bǎohù.", "Hak sah anak-anak dilindungi penuh oleh hukum negara."),
                        Word("w96_4", "法", "fǎ", "Hukum / undang-undang", "Benda", "违法行为将被依法追究相应责任。", "Wéifǎ xíngwéi jiāng bèi yīfǎ zhuījiū xiāngyìng zérèn.", "Pelanggaran hukum akan ditindak sesuai tanggung jawab hukum.")
                    ),
                    exercises = bab96Stage1Part1Exercises,
                    exercisesPart1 = bab96Stage1Part1Exercises,
                    exercisesPart2 = bab96Stage1Part2Exercises
                ),
                Lesson(
                    id = "u96_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 96",
                    subtitle = "Kosakata 法律, 交警, 禁止, dan 俩",
                    grammarNote = "Kesetaraan hukum & ketertiban lalu lintas: 法律 (fǎlǜ - hukum), 交警 (jiāojǐng - polisi lalu lintas), 禁止 (jìnzhǐ - melarang), 俩 (liǎ - berdua). Bedakan 必须 (wajib mutlak) vs 应当 (sepatutnya).",
                    newWords = listOf(
                        Word("w96_5", "法律", "fǎlǜ", "Hukum / peraturan", "Benda", "在法律面前，每个人都享有平等的权利。", "Zài fǎlǜ miànqián, měigè rén dōu xiǎngyǒu píngděng de quánlì.", "Di hadapan hukum, setiap orang memiliki hak yang setara."),
                        Word("w96_6", "交警", "jiāojǐng", "Polisi lalu lintas", "Benda", "交警在路口指挥车辆，维护交通秩序。", "Jiāojǐng zài lùkǒu zhǐhuī chēliàng, wéihù jiāotōng zhìxù.", "Polisi lalu lintas mengatur kendaraan demi menjaga ketertiban."),
                        Word("w96_7", "禁止", "jìnzhǐ", "Melarang", "Kerja", "医院和图书馆等公共场所禁止吸烟。", "Yīyuàn hé túshūguǎn děng gōnggòng chǎngsuǒ jìnzhǐ xīyān.", "Tempat umum seperti rumah sakit dan perpustakaan melarang merokok."),
                        Word("w96_8", "俩", "liǎ", "Berdua / keduanya", "Bilangan", "他们俩依照规定公平解决了纠纷。", "Tāmen liǎ yīzhào guīdìng gōngpíng jiějué le jiūfēn.", "Mereka berdua menyelesaikan perselisihan secara adil sesuai aturan.")
                    ),
                    exercises = bab96Stage2Part1Exercises,
                    exercisesPart1 = bab96Stage2Part1Exercises,
                    exercisesPart2 = bab96Stage2Part2Exercises
                ),
                Lesson(
                    id = "u96_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 96",
                    subtitle = "Kosakata 剩, 世纪, 顺序, dan 死",
                    grammarNote = "Tata tertib pelayanan & supremasi hukum: 剩 (shèng - tersisa), 世纪 (shìjì - abad), 顺序 (shùnxù - urutan), 死 (sǐ - kaku/mati). Gunakan 按照先后顺序排队 untuk budaya antre tertib.",
                    newWords = listOf(
                        Word("w96_9", "剩", "shèng", "Tersisa", "Kerja", "申报截止时间只剩三天，请及时办理。", "Shēnbào jiézhǐ shíjiān zhǐ shèng sāntiān, qǐng jíshí bànlǐ.", "Batas waktu pelaporan tinggal tiga hari, harap segera diurus."),
                        Word("w96_10", "世纪", "shìjì", "Abad", "Benda", "二十一世纪以来，信息保护制度日益完善。", "Èrshíyī shìjì yǐlái, xìnxī bǎohù zhìdù rìyì wánshàn.", "Sejak abad ke-21, sistem perlindungan informasi kian sempurna."),
                        Word("w96_11", "顺序", "shùnxù", "Urutan / antrean", "Benda", "请大家按照先后顺序排队，不要插队。", "Qǐng dàjiā ànzhào xiānhòu shùnxù páiduì, búyào chāduì.", "Harap semua mengantre sesuai urutan dan tidak menyerobot."),
                        Word("w96_12", "死", "sǐ", "Kaku / mati", "Sifat", "规则必须遵守，但执行方法不能太死。", "Guīzé bìxū zūnshǒu, dàn zhíxíng fāngfǎ bùnéng tài sǐ.", "Aturan wajib dipatuhi, tetapi pelaksanaannya tidak boleh terlalu kaku.")
                    ),
                    exercises = bab96Stage3Part1Exercises,
                    exercisesPart1 = bab96Stage3Part1Exercises,
                    exercisesPart2 = bab96Stage3Part2Exercises
                ),
                Lesson(
                    id = "u96_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 96",
                    subtitle = "Kosakata 许多, 允许, 早餐, dan 正常",
                    grammarNote = "Izin, disiplin & standar ruang publik: 许多 (xǔduō - banyak sekali), 允许 (yǔnxǔ - mengizinkan), 早餐 (zǎocān - sarapan), 正常 (zhèngcháng - normal). Pola: 任何人都必须... / 不得...",
                    newWords = listOf(
                        Word("w96_13", "许多", "xǔduō", "Banyak sekali", "Bilangan", "许多市民参加了社区举办的普法讲座。", "Xǔduō shìmín cānjiā le shèqū jǔbàn de pǔfǎ jiǎngzuò.", "Banyak sekali warga mengikuti seminar penyuluhan hukum."),
                        Word("w96_14", "允许", "yǔnxǔ", "Mengizinkan", "Kerja", "未经书面允许，不得随意复制本文件。", "Wèijīng shūmiàn yǔnxǔ, bùdé suíyì fùzhì běn wénjiàn.", "Tanpa izin tertulis, dilarang menyalin dokumen ini sembarangan."),
                        Word("w96_15", "早餐", "zǎocān", "Sarapan", "Benda", "所有早餐店都必须符合食品安全标准。", "Suǒyǒu zǎocān diàn dōu bìxū fúhé shípǐn ānquán biāozhǔn.", "Semua kedai sarapan wajib memenuhi standar keamanan pangan."),
                        Word("w96_16", "正常", "zhèngcháng", "Normal / teratur", "Sifat", "任何人不得干扰公共机构的正常秩序。", "Rènhé rén bùdé gānrǎo gōnggòng jīgòu de zhèngcháng zhìxù.", "Siapa pun tidak boleh mengganggu ketertiban normal instansi publik.")
                    ),
                    exercises = bab96Stage4Part1Exercises,
                    exercisesPart1 = bab96Stage4Part1Exercises,
                    exercisesPart2 = bab96Stage4Part2Exercises
                ),
                Lesson(
                    id = "u96_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 96",
                    subtitle = "Kosakata 正好, 正确, 正式, dan 左右",
                    grammarNote = "Sintesis regulasi resmi & pembelaan hak: 正好 (zhènghǎo - kebetulan/tepat), 正确 (zhèngquè - benar), 正式 (zhèngshì - resmi/formal), 左右 (zuǒyòu - sekitar/kiri-kanan).",
                    newWords = listOf(
                        Word("w96_17", "正好", "zhènghǎo", "Kebetulan / tepat sekali", "Keterangan", "今天正好是宪法日，学校举办法治宣传展。", "Jīntiān zhènghǎo shì xiànfǎrì, xuéxiào jǔbàn fǎzhì xuānchuán zhǎn.", "Kebetulan hari ini Hari Konstitusi, sekolah menggelar pameran hukum."),
                        Word("w96_18", "正确", "zhèngquè", "Benar / tepat", "Sifat", "公民应当采取正确合法的途径维护权利。", "Gōngmín yīngdāng cǎiqǔ zhèngquè héfǎ de tújìng wéihù quánlì.", "Warga sepatutnya menempuh jalur benar dan sah untuk membela hak."),
                        Word("w96_19", "正式", "zhèngshì", "Resmi / formal", "Sifat", "新的交通安全法规将于下月正式实施。", "Xīn de jiāotōng ānquán fǎguī jiāng yú xiàyuè zhèngshì shíshī.", "Peraturan lalu lintas baru akan resmi diberlakukan bulan depan."),
                        Word("w96_20", "左右", "zuǒyòu", "Sekitar / kiri-kanan", "Benda", "过马路时必须注意观察左右来往车辆。", "Guò mǎlù shí bìxū zhùyì guānchá zuǒyòu láiwǎng chēliàng.", "Saat menyeberang jalan wajib memperhatikan kendaraan kiri dan kanan.")
                    ),
                    exercises = bab96Stage5Part1Exercises,
                    exercisesPart1 = bab96Stage5Part1Exercises,
                    exercisesPart2 = bab96Stage5Part2Exercises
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
                PathNode("u97_n1", "Komunitas, Publik & Lansia", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u97_l1"),
                PathNode("u97_n2", "Demografi & Kepedulian", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u97_l2"),
                PathNode("u97_n3", "Pemuda, Amal & Partisipasi", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u97_l3"),
                PathNode("u97_n4", "Remaja, Harmoni & Etika", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u97_l4"),
                PathNode("u97_n5", "Kesetaraan & Kebersamaan", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u97_l5"),
                PathNode("u97_n6", "Kuis Cerita Bab 97", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u97_l1"),
                PathNode("u97_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u97_l1"),
                PathNode("u97_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u97_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u97_l1",
                    title = "Fondasi Kosakata Inti Bab 97",
                    subtitle = "Kosakata 抱歉, 公共, 共, dan 老年",
                    grammarNote = "Fondasi layanan publik & kepedulian lansia: 抱歉 (bàoqiàn - mohon maaf), 公共 (gōnggòng - umum/publik), 共 (gòng - total/bersama), 老年 (lǎonián - lansia). Pola: 作为...的一员 dan 越来越多的人开始...",
                    newWords = listOf(
                        Word("w97_1", "抱歉", "bàoqiàn", "Mohon maaf", "Sifat", "非常抱歉，社区设施维修因暴雨推迟了。", "Fēicháng bàoqiàn, shèqū shèshī wéixiū yīn bàoyǔ tuīchí le.", "Mohon maaf perbaikan fasilitas komunitas tertunda karena hujan badai."),
                        Word("w97_2", "公共", "gōnggòng", "Umum / publik", "Sifat", "作为社区一员，大家要共同爱护公共设施。", "Zuòwéi shèqū yìyuán, dàjiā yào gòngtóng àihù gōnggòng shèshī.", "Sebagai anggota komunitas, semua wajib menjaga fasilitas umum."),
                        Word("w97_3", "共", "gòng", "Total / bersama", "Keterangan", "这次公益募捐共筹集了两千本爱心图书。", "Zhècì gōngyì mùjuān gòng chóují le liǎngqiān běn àixīn túshū.", "Penggalangan sosial ini total mengumpulkan dua ribu buku."),
                        Word("w97_4", "老年", "lǎonián", "Lansia / usia lanjut", "Benda", "社区老年活动中心为老人提供免费体检。", "Shèqū lǎonián huódòng zhōngxīn wèi lǎorén tígōng miǎnfèi tǐjiǎn.", "Pusat kegiatan lansia menyediakan cek kesehatan gratis.")
                    ),
                    exercises = bab97Stage1Part1Exercises,
                    exercisesPart1 = bab97Stage1Part1Exercises,
                    exercisesPart2 = bab97Stage1Part2Exercises
                ),
                Lesson(
                    id = "u97_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 97",
                    subtitle = "Kosakata 老是, 男性, 年底, dan 女性",
                    grammarNote = "Demografi & aksi solidaritas warga: 老是 (lǎoshì - selalu), 男性 (nánxìng - pria), 年底 (niándǐ - akhir tahun), 女性 (nǚxìng - wanita). Gunakan 伸出援手 (mengulurkan bantuan).",
                    newWords = listOf(
                        Word("w97_5", "老是", "lǎoshì", "Selalu / terus-menerus", "Keterangan", "那位热心邻居老是主动向困难家庭伸出援手。", "Nàwèi rèxīn línjū lǎoshì zhǔdòng xiàng kùnnan jiātíng shēnchū yuánshǒu.", "Tetangga baik itu selalu mengulurkan tangan membantu warga kesulitan."),
                        Word("w97_6", "男性", "nánxìng", "Pria / laki-laki", "Benda", "许多男性志愿者主动帮忙搬运救灾物资。", "Xǔduō nánxìng zhìyuànzhě zhǔdòng bāngmáng bānyùn jiùzāi wùzī.", "Banyak relawan pria sigap membantu mengangkut logistik bantuan."),
                        Word("w97_7", "年底", "niándǐ", "Akhir tahun", "Benda", "年底前，公益组织为困难群众送去温暖。", "Niándǐ qián, gōngyì zǔzhī wèi kùnnan qúnzhòng sòngqù wēnnuǎn.", "Menjelang akhir tahun yayasan sosial menyalurkan bantuan hangat."),
                        Word("w97_8", "女性", "nǚxìng", "Wanita / perempuan", "Benda", "如今越来越多的女性在社会各界发挥重要作用。", "Rújīn yuèláiyuèduō de nǚxìng zài shèhuì gèjiè fāhuī zhòngyào zuòyòng.", "Kini makin banyak perempuan berperan penting di berbagai bidang.")
                    ),
                    exercises = bab97Stage2Part1Exercises,
                    exercisesPart1 = bab97Stage2Part1Exercises,
                    exercisesPart2 = bab97Stage2Part2Exercises
                ),
                Lesson(
                    id = "u97_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 97",
                    subtitle = "Kosakata 暖和, 平常, 青年, dan 人数",
                    grammarNote = "Kepedulian keseharian & peran pemuda: 暖和 (nuǎnhuo - hangat), 平常 (píngcháng - biasa/biasanya), 青年 (qīngnián - pemuda), 人数 (rénshù - jumlah orang). Pola: 积极参与公益 dan 奉献爱心.",
                    newWords = listOf(
                        Word("w97_9", "暖和", "nuǎnhuo", "Hangat", "Sifat", "大家捐赠厚棉衣让山区孩子冬天更暖和。", "Dàjiā juānzèng hòu miányī ràng shānqū háizi dōngtiān gèng nuǎnhuo.", "Warga menyumbang mantel tebal agar anak pegunungan tetap hangat."),
                        Word("w97_10", "平常", "píngcháng", "Biasa / biasanya", "Sifat", "他平常也经常去探望社区里的独居老人。", "Tā píngcháng yě jīngcháng qù tànwàng shèqū lǐ de dújū lǎorén.", "Di hari biasa pun dia sering menjenguk lansia yang tinggal sendiri."),
                        Word("w97_11", "青年", "qīngnián", "Pemuda / kaum muda", "Benda", "青年志愿者积极参与社区公益献血活动。", "Qīngnián zhìyuànzhě jījí cānyù shèqū gōngyì xiànxuè huódòng.", "Relawan pemuda aktif ikut kegiatan bakti sosial donor darah."),
                        Word("w97_12", "人数", "rénshù", "Jumlah orang", "Benda", "今年报名参加慈善长跑的人数翻了一倍。", "Jīnnián bàomíng cānjiā císhàn chángpǎo de rénshù fānle yíbèi.", "Jumlah pendaftar lari amal tahun ini meningkat dua kali lipat.")
                    ),
                    exercises = bab97Stage3Part1Exercises,
                    exercisesPart1 = bab97Stage3Part1Exercises,
                    exercisesPart2 = bab97Stage3Part2Exercises
                ),
                Lesson(
                    id = "u97_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 97",
                    subtitle = "Kosakata 少年, 社会, 脱, dan 响",
                    grammarNote = "Dampak sosial & tata krama bertetangga: 少年 (shàonián - remaja), 社会 (shèhuì - masyarakat), 脱 (tuō - melepas), 响 (xiǎng - berbunyi/nyaring). Pola: 对社会产生了深远影响.",
                    newWords = listOf(
                        Word("w97_13", "少年", "shàonián", "Remaja", "Benda", "全社会都应该关心少年儿童的健康成长。", "Quán shèhuì dōu yīnggāi guānxīn shàonián értóng de jiànkāng chéngzhǎng.", "Seluruh masyarakat seharusnya peduli tumbuh kembang sehat remaja."),
                        Word("w97_14", "社会", "shèhuì", "Masyarakat / sosial", "Benda", "这项教育公益项目对社会产生了深远影响。", "Zhè xiàng jiàoyù gōngyì xiàngmù duì shèhuì chǎnshēng le shēnyuǎn yǐngxiǎng.", "Program pendidikan sosial ini berdampak mendalam bagi masyarakat."),
                        Word("w97_15", "脱", "tuō", "Melepas pakaian/sepatu", "Kerja", "进入社区亲子阅览室请先脱鞋保持干净。", "Jìnrù shèqū qīnzǐ yuèlǎnshì qǐng xiān tuō xié bǎochí gānjìng.", "Masuk ruang baca anak komunitas harap melepas sepatu demi kebersihan."),
                        Word("w97_16", "响", "xiǎng", "Berbunyi / nyaring", "Kerja", "演讲结束后，礼堂里响起了热烈的掌声。", "Yǎnjiǎng jiéshù hòu, lǐtáng lǐ xiǎng qǐ le rèliè de zhǎngshēng.", "Usai pidato, aula bergemuruh dengan tepuk tangan meriah.")
                    ),
                    exercises = bab97Stage4Part1Exercises,
                    exercisesPart1 = bab97Stage4Part1Exercises,
                    exercisesPart2 = bab97Stage4Part2Exercises
                ),
                Lesson(
                    id = "u97_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 97",
                    subtitle = "Kosakata 性别, 兄弟, 幽默, dan 周围",
                    grammarNote = "Sintesis kesetaraan & keakraban warga: 性别 (xìngbié - jenis kelamin), 兄弟 (xiōngdì - saudara laki-laki), 幽默 (yōumò - humoris), 周围 (zhōuwéi - sekitar).",
                    newWords = listOf(
                        Word("w97_17", "性别", "xìngbié", "Jenis kelamin", "Benda", "公平就业机会不应受到性别或年龄限制。", "Gōngpíng jiùyè jīhuì bù yīng shòudào xìngbié huò niánlíng xiànzhì.", "Kesempatan kerja yang adil tak boleh dibatasi gender maupun usia."),
                        Word("w97_18", "兄弟", "xiōngdì", "Saudara laki-laki", "Benda", "他们兄弟俩合力为乡村建了一座书屋。", "Tāmen xiōngdì liǎ hélì wèi xiāngcūn jiànle yí zuò shūwū.", "Kedua bersaudara itu bersama-sama membangun rumah baca desa."),
                        Word("w97_19", "幽默", "yōumò", "Humoris / jenaka", "Sifat", "社区主任说话十分幽默，会议气氛很融洽。", "Shèqū zhǔrèn shuōhuà shífēn yōumò, huìyì qìfēn hěn róngqià.", "Ketua komunitas berbicara humoris sehingga suasana rapat akrab."),
                        Word("w97_20", "周围", "zhōuwéi", "Sekitar / sekeliling", "Benda", "让我们从关心周围的人做起，传递温暖。", "Ràng wǒmen cóng guānxīn zhōuwéi de rén zuòqǐ, chuándì wēnnuǎn.", "Mari mulai dari peduli pada orang sekitar untuk menebar kehangatan.")
                    ),
                    exercises = bab97Stage5Part1Exercises,
                    exercisesPart1 = bab97Stage5Part1Exercises,
                    exercisesPart2 = bab97Stage5Part2Exercises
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
                PathNode("u98_n1", "Krisis, Koreksi & Kompromi", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u98_l1"),
                PathNode("u98_n2", "Risiko, Pelajaran & Darurat", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u98_l2"),
                PathNode("u98_n3", "Ketangguhan & Mediasi", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u98_l3"),
                PathNode("u98_n4", "Analisis & Kewaspadaan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u98_l4"),
                PathNode("u98_n5", "Kepercayaan & Pencegahan", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u98_l5"),
                PathNode("u98_n6", "Kuis Cerita Bab 98", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u98_l1"),
                PathNode("u98_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u98_l1"),
                PathNode("u98_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u98_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u98_l1",
                    title = "Fondasi Kosakata Inti Bab 98",
                    subtitle = "Kosakata 此次, 错误, 复杂, dan 互相",
                    grammarNote = "Fondasi identifikasi krisis & resolusi konflik: 此次 (cǐcì - kali ini), 错误 (cuòwù - kesalahan), 复杂 (fùzá - rumit), 互相 (hùxiāng - saling). Pola: 针对这一问题，应当采取有效措施 dan 即使遇到...也不要...",
                    newWords = listOf(
                        Word("w98_1", "此次", "cǐcì", "Kali ini", "Keterangan", "针对此次危机，我们应当采取有效措施。", "Zhēnduì cǐcì wēijī, wǒmen yīngdāng cǎiqǔ yǒuxiào cuòshī.", "Terhadap krisis kali ini, kita harus mengambil langkah efektif."),
                        Word("w98_2", "错误", "cuòwù", "Kesalahan / salah", "Benda", "及时发现错误并改正，才能避免更大损失。", "Jíshí fāxiàn cuòwù bìng gǎizhèng, cáinéng bìmiǎn gèngdà sǔnshī.", "Menyadari kesalahan tepat waktu mencegah kerugian lebih besar."),
                        Word("w98_3", "复杂", "fùzá", "Rumit / kompleks", "Sifat", "即使遇到复杂局面，也不要慌张，要冷静分析。", "Jíshǐ yùdào fùzá júmiàn, yě búyào huāngzhāng, yào lěngjìng fēnxī.", "Meski hadapi situasi rumit, jangan panik dan analisis dengan tenang."),
                        Word("w98_4", "互相", "hùxiāng", "Saling / satu sama lain", "Keterangan", "双方通过互相理解与妥协，终于化解了矛盾。", "Shuāngfāng tōngguò hùxiāng lǐjiě yǔ tuǒxié, zhōngyú huàjiě le máodùn.", "Kedua pihak saling memahami dan berkompromi hingga konflik mereda.")
                    ),
                    exercises = bab98Stage1Part1Exercises,
                    exercisesPart1 = bab98Stage1Part1Exercises,
                    exercisesPart2 = bab98Stage1Part2Exercises
                ),
                Lesson(
                    id = "u98_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 98",
                    subtitle = "Kosakata 坏处, 将来, 可惜, dan 困",
                    grammarNote = "Analisis risiko & mitigasi konsekuensi: 坏处 (huàichù - kerugian), 将来 (jiānglái - masa depan), 可惜 (kěxī - disayangkan), 困 (kùn - terjebak/mengantuk). Gunakan 要不然 / 否则 untuk konsekuensi.",
                    newWords = listOf(
                        Word("w98_5", "坏处", "huàichù", "Kerugian / dampak buruk", "Benda", "忽视安全风险只有坏处，没有任何好处。", "Hūshì ānquán fēngxiǎn zhǐyǒu huàichù, méiyǒu rènhé hǎochù.", "Mengabaikan risiko keamanan hanya membawa kerugian tanpa manfaat."),
                        Word("w98_6", "将来", "jiānglái", "Masa depan", "Benda", "要吸取教训，防止将来再犯同样错误。", "Yào xīqǔ jiàoxun, fángzhǐ jiānglái zài fàn tóngyàng cuòwù.", "Ambil pelajaran agar tidak mengulangi kesalahan serupa di masa depan."),
                        Word("w98_7", "可惜", "kěxī", "Disayangkan", "Sifat", "真可惜，那个好方案因为沟通不足暂停了。", "Zhēn kěxī, nà ge hǎo fāngàn yīnwèi gōutōng bùzú zàntíng le.", "Sangat disayangkan rencana bagus itu tertunda karena kurang komunikasi."),
                        Word("w98_8", "困", "kùn", "Terjebak / mengantuk", "Sifat", "开车觉得困时要停车休息，要不然很危险。", "Kāichē juéde kùn shí yào tíngchē xiūxi, yàobùrán hěn wēixiǎn.", "Saat menyetir mengantuk harus berhenti istirahat, kalau tidak berbahaya.")
                    ),
                    exercises = bab98Stage2Part1Exercises,
                    exercisesPart1 = bab98Stage2Part1Exercises,
                    exercisesPart2 = bab98Stage2Part2Exercises
                ),
                Lesson(
                    id = "u98_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 98",
                    subtitle = "Kosakata 困难, 麻烦, 面对, dan 嗯",
                    grammarNote = "Ketangguhan menghadapi kendala & mediasi: 困难 (kùnnan - kesulitan), 麻烦 (máfan - merepotkan/masalah), 面对 (miànduì - menghadapi), 嗯 (èn - hmm/ya). Verba krisis: 克服 (mengatasi), 处理 (menangani).",
                    newWords = listOf(
                        Word("w98_9", "困难", "kùnnan", "Kesulitan / sulit", "Benda", "只要大家齐心协力，再大的困难也能克服。", "Zhǐyào dàjiā qíxīnxiélì, zài dà de kùnnan yě néng kèfú.", "Selama semua bersatu, kesulitan sebesar apa pun dapat diatasi."),
                        Word("w98_10", "麻烦", "máfan", "Merepotkan / masalah", "Benda", "小问题不及时处理，以后会带来大麻烦。", "Xiǎo wèntí bù jíshí chǔlǐ, yǐhòu huì dàilái dà máfan.", "Masalah kecil yang tak segera ditangani kelak membawa kerepotan besar."),
                        Word("w98_11", "面对", "miànduì", "Menghadapi", "Kerja", "面对突发挑战，我们要积极寻找解决办法。", "Miànduì tūfā tiǎozhàn, wǒmen yào jījí xúnzhǎo jiějué bànfǎ.", "Menghadapi tantangan mendadak, kita aktif mencari solusi."),
                        Word("w98_12", "嗯", "èn", "Hmm / ya", "Seru", "嗯，你提出的调解方案确实非常合理。", "Èn, nǐ tíchū de tiáojiě fāngàn quèshí fēicháng hélǐ.", "Hmm, rencana mediasi yang kamu ajukan memang sangat masuk akal.")
                    ),
                    exercises = bab98Stage3Part1Exercises,
                    exercisesPart1 = bab98Stage3Part1Exercises,
                    exercisesPart2 = bab98Stage3Part2Exercises
                ),
                Lesson(
                    id = "u98_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 98",
                    subtitle = "Kosakata 弄, 晚餐, 危险, dan 午餐",
                    grammarNote = "Investigasi penyebab & kewaspadaan bahaya: 弄 (nòng - menangani/membuat), 晚餐 (wǎncān - makan malam), 危险 (wēixiǎn - berbahaya), 午餐 (wǔcān - makan siang). Gunakan 弄清楚 (pastikan jelas).",
                    newWords = listOf(
                        Word("w98_13", "弄", "nòng", "Menangani / membuat", "Kerja", "下结论前必须先把事情原因弄清楚。", "Xià jiélùn qián bìxū xiān bǎ shìqing yuányīn nòng qīngchu.", "Sebelum menyimpulkan wajib memastikan penyebabnya dengan jelas."),
                        Word("w98_14", "晚餐", "wǎncān", "Makan malam", "Benda", "吃晚餐时，我们俩彻底消除了之前的分歧。", "Chī wǎncān shí, wǒmen liǎ chèdǐ xiāochú le zhīqián de fēnqí.", "Saat makan malam, kami berdua meluruskan perbedaan pendapat."),
                        Word("w98_15", "危险", "wēixiǎn", "Bahaya / berbahaya", "Sifat", "遇到危险情况时，保持冷静比什么都重要。", "Yùdào wēixiǎn qíngkuàng shí, bǎochí lěngjìng bǐ shénme dōu zhòngyào.", "Saat menghadapi situasi berbahaya, tetap tenang adalah yang terpenting."),
                        Word("w98_16", "午餐", "wǔcān", "Makan siang", "Benda", "同事们利用午餐时间商量解决方案。", "Tóngshì men lìyòng wǔcān shíjiān shāngliang jiějué fāngàn.", "Rekan kerja memanfaatkan waktu makan siang mendiskusikan solusi.")
                    ),
                    exercises = bab98Stage4Part1Exercises,
                    exercisesPart1 = bab98Stage4Part1Exercises,
                    exercisesPart2 = bab98Stage4Part2Exercises
                ),
                Lesson(
                    id = "u98_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 98",
                    subtitle = "Kosakata 误会, 相互, 严重, dan 早晨",
                    grammarNote = "Sintesis penyelesaian salah paham & pencegahan insiden: 误会 (wùhuì - salah paham), 相互 (xiānghù - saling), 严重 (yánzhòng - serius/parah), 早晨 (zǎochen - pagi hari).",
                    newWords = listOf(
                        Word("w98_17", "误会", "wùhuì", "Salah paham", "Benda", "坦诚沟通是化解误会最有效的方式。", "Tǎnchéng gōutōng shì huàjiě wùhuì zuì yǒuxiào de fāngshì.", "Komunikasi terbuka adalah cara paling efektif meredakan salah paham."),
                        Word("w98_18", "相互", "xiānghù", "Saling / timbal balik", "Keterangan", "只有相互信任和尊重，合作才能长久稳定。", "Zhǐyǒu xiānghù xìnrèn hé zūnzhòng, hézuò cáinéng chángjiǔ wěndìng.", "Hanya dengan saling percaya dan menghormati kerja sama bisa langgeng."),
                        Word("w98_19", "严重", "yánzhòng", "Serius / parah", "Sifat", "忽视小漏洞可能会造成十分严重的后果。", "Hūshì xiǎo lòudòng kěnéng huì zàochéng shífēn yánzhòng de hòuguǒ.", "Mengabaikan celah kecil bisa menimbulkan konsekuensi serius."),
                        Word("w98_20", "早晨", "zǎochen", "Pagi hari", "Benda", "今天早晨技术员及时排查了设备隐患。", "Jīntiān zǎochen jìshùyuán jíshí páichá le shèbèi yǐnhuàn.", "Pagi ini teknisi segera memeriksa potensi gangguan peralatan.")
                    ),
                    exercises = bab98Stage5Part1Exercises,
                    exercisesPart1 = bab98Stage5Part1Exercises,
                    exercisesPart2 = bab98Stage5Part2Exercises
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
                PathNode("u99_n1", "Era Baru & Tren Global", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u99_l1"),
                PathNode("u99_n2", "Masa Lalu vs Masa Kini", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u99_l2"),
                PathNode("u99_n3", "Reformasi & Gaya Hidup", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u99_l3"),
                PathNode("u99_n4", "Inovasi & Logistik Modern", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u99_l4"),
                PathNode("u99_n5", "Terobosan & Transformasi", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u99_l5"),
                PathNode("u99_n6", "Kuis Cerita Bab 99", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u99_l1"),
                PathNode("u99_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u99_l1"),
                PathNode("u99_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u99_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u99_l1",
                    title = "Fondasi Kosakata Inti Bab 99",
                    subtitle = "Kosakata 不够, 出现, 此, dan 从来",
                    grammarNote = "Fondasi dinamika zaman & tren: 不够 (búgòu - tidak cukup), 出现 (chūxiàn - muncul), 此 (cǐ - ini), 从来 (cónglái - sejak dulu). Pola: 随着时代的变迁 dan 逐步代替.",
                    newWords = listOf(
                        Word("w99_1", "不够", "búgòu", "Tidak cukup", "Sifat", "在快速变化的时代，只靠旧经验远远不够。", "Zài kuàisù biànhuà de shídài, zhǐ kào jiù jīngyàn yuǎnyuǎn búgòu.", "Di era berubah cepat, hanya mengandalkan pengalaman lama tidak cukup."),
                        Word("w99_2", "出现", "chūxiàn", "Muncul", "Kerja", "随着时代的变迁，许多新职业不断出现。", "Suízhe shídài de biànqiān, xǔduō xīn zhíyè búduàn chūxiàn.", "Seiring perubahan zaman, banyak profesi baru terus bermunculan."),
                        Word("w99_3", "此", "cǐ", "Ini", "Ganti", "自此以后，移动支付逐步代替了传统现金。", "Zì cǐ yǐhòu, yídòng zhīfù zhúbù dàitì le chuántǒng xiànjīn.", "Sejak saat ini, pembayaran seluler bertahap menggantikan uang tunai."),
                        Word("w99_4", "从来", "cónglái", "Sejak dulu / selalu", "Keterangan", "科技创新的脚步从来没有停止过。", "Kējì chuàngxīn de jiǎobù cónglái méiyǒu tíngzhǐ guò.", "Langkah inovasi teknologi sejak dulu tak pernah berhenti.")
                    ),
                    exercises = bab99Stage1Part1Exercises,
                    exercisesPart1 = bab99Stage1Part1Exercises,
                    exercisesPart2 = bab99Stage1Part2Exercises
                ),
                Lesson(
                    id = "u99_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 99",
                    subtitle = "Kosakata 存, 当, 当时, dan 多么",
                    grammarNote = "Perbandingan dulu & sekarang: 存 (cún - menyimpan), 当 (dāng - saat/menjadi), 当时 (dāngshí - pada saat itu), 多么 (duōme - betapa). Pola: 过去...而如今...",
                    newWords = listOf(
                        Word("w99_5", "存", "cún", "Menyimpan / menabung", "Kerja", "如今人们习惯把重要资料直接存在云端。", "Rújīn rénmen xíguàn bǎ zhòngyào zīliào zhíjiē cún zài yúnduān.", "Kini orang terbiasa menyimpan data penting langsung di awan."),
                        Word("w99_6", "当", "dāng", "Saat / menjadi", "Preposisi", "当新技术普及时，机遇与挑战并存。", "Dāng xīn jìshù pǔjí shí, jīyù yǔ tiǎozhàn bìngcún.", "Saat teknologi baru meluas, peluang dan tantangan hadir bersamaan."),
                        Word("w99_7", "当时", "dāngshí", "Pada saat itu", "Benda", "二十年前当时这里还没有高速铁路。", "Èrshí nián qián dāngshí zhèlǐ hái méiyǒu gāosù tiělù.", "Dua puluh tahun lalu pada saat itu belum ada kereta cepat di sini."),
                        Word("w99_8", "多么", "duōme", "Betapa / sungguh", "Keterangan", "在数字时代，终身学习是多么重要啊！", "Zài shùzì shídài, zhōngshēn xuéxí shì duōme zhòngyào a!", "Di era digital, betapa pentingnya belajar sepanjang hayat!")
                    ),
                    exercises = bab99Stage2Part1Exercises,
                    exercisesPart1 = bab99Stage2Part1Exercises,
                    exercisesPart2 = bab99Stage2Part2Exercises
                ),
                Lesson(
                    id = "u99_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 99",
                    subtitle = "Kosakata 改, 改变, 各个, dan 更加",
                    grammarNote = "Transformasi industri & gaya hidup: 改 (gǎi - mengubah), 改变 (gǎibiàn - berubah/mengubah), 各个 (gègè - setiap/berbagai), 更加 (gèngjiā - semakin). Gunakan 日益 (semakin hari kian).",
                    newWords = listOf(
                        Word("w99_9", "改", "gǎi", "Mengubah / merevisi", "Kerja", "这座老厂房被改造成了时尚文创园。", "Zhè zuò lǎo chǎngfáng bèi gǎi zàochéng le shíshàng wénchuàngyuán.", "Pabrik tua ini diubah menjadi taman kreatif yang modern."),
                        Word("w99_10", "改变", "gǎibiàn", "Berubah / mengubah", "Kerja", "智能手机和网购深刻改变了人们的生活方式。", "Zhìnéng shǒujī hé wǎnggòu shēnkè gǎibiàn le rénmen de shēnghuó fāngshì.", "Ponsel pintar dan belanja daring mengubah gaya hidup masyarakat."),
                        Word("w99_11", "各个", "gègè", "Setiap / berbagai", "Ganti", "人工智能正在广泛应用于社会的各个行业。", "Réngōngzhìnéng zhèngzài guǎngfàn yìngyòngyú shèhuì de gègè hángyè.", "Kecerdasan buatan diterapkan luas di berbagai sektor industri."),
                        Word("w99_12", "更加", "gèngjiā", "Semakin / lebih", "Keterangan", "智慧交通让城市出行变得更加高效环保。", "Zhìhuì jiāotōng ràng chéngshì chūxíng biànde gèngjiā gāoxiào huánbǎo.", "Transportasi cerdas membuat perjalanan kota kian efisien dan hijau.")
                    ),
                    exercises = bab99Stage3Part1Exercises,
                    exercisesPart1 = bab99Stage3Part1Exercises,
                    exercisesPart2 = bab99Stage3Part2Exercises
                ),
                Lesson(
                    id = "u99_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 99",
                    subtitle = "Kosakata 继续, 来不及, 葡萄, dan 前后",
                    grammarNote = "Kecepatan adaptasi & modernisasi logistik: 继续 (jìxù - melanjutkan), 来不及 (láibují - terlambat/tidak sempat), 葡萄 (pútao - anggur), 前后 (qiánhòu - sebelum & sesudah / sekitar).",
                    newWords = listOf(
                        Word("w99_13", "继续", "jìxù", "Melanjutkan", "Kerja", "科技企业将继续加大研发投入推动创新。", "Kējì qǐyè jiāng jìxù jiādà yánfā tóurù tuīdòng chuàngxīn.", "Perusahaan teknologi akan melanjutkan investasi riset demi inovasi."),
                        Word("w99_14", "来不及", "láibují", "Tidak sempat / terlambat", "Kerja", "市场变化迅速，若不及时转型就来不及了。", "Shìchǎng biànhuà xùnsù, ruò bù jíshí zhuǎnxíng jiù láibují le.", "Pasar berubah cepat, bila tidak segera bertransformasi akan terlambat."),
                        Word("w99_15", "葡萄", "pútao", "Anggur", "Benda", "借助冷链物流，新鲜葡萄次日就能送达。", "Jièzhù lěngliàn wùliú, xīnxiān pútao cìrì jiù néng sòngdá.", "Berkat logistik rantai dingin, anggur segar tiba keesokan harinya."),
                        Word("w99_16", "前后", "qiánhòu", "Sebelum & sesudah", "Benda", "对比改造前后的照片，街区发生了巨大变化。", "Duìbǐ gǎizào qiánhòu de zhàopiàn, jiēqū fāshēng le jùdà biànhuà.", "Membandingkan foto sebelum dan sesudah, kawasan berubah drastis.")
                    ),
                    exercises = bab99Stage4Part1Exercises,
                    exercisesPart1 = bab99Stage4Part1Exercises,
                    exercisesPart2 = bab99Stage4Part2Exercises
                ),
                Lesson(
                    id = "u99_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 99",
                    subtitle = "Kosakata 月份, 再次, 之后, dan 转",
                    grammarNote = "Sintesis terobosan & pergeseran peran: 月份 (yuèfèn - bulan), 再次 (zàicì - sekali lagi), 之后 (zhīhòu - setelah itu), 转 (zhuǎn - beralih/bergeser). Pola: 从...转变为...",
                    newWords = listOf(
                        Word("w99_17", "月份", "yuèfèn", "Bulan", "Benda", "趋势报告分析了今年各个月份的消费增长。", "Qūshì bàogào fēnxī le jīnnián gègè yuèfèn de xiāofèi zēngzhǎng.", "Laporan tren menganalisis pertumbuhan konsumsi tiap bulan tahun ini."),
                        Word("w99_18", "再次", "zàicì", "Sekali lagi", "Keterangan", "科研团队在清洁能源领域再次实现重大突破。", "Kēyán tuánduì zài qīngjié néngyuán lǐngyù zàicì shíxiàn zhòngdà tūpò.", "Tim riset sekali lagi mencetak terobosan besar energi bersih."),
                        Word("w99_19", "之后", "zhīhòu", "Setelah itu", "Benda", "新网络建成之后，远程医疗服务迅速发展。", "Xīn wǎngluò jiànchéng zhīhòu, yuǎnchéng yīliáo fúwù xùnsù fāzhǎn.", "Setelah jaringan baru dibangun, layanan telemedis tumbuh pesat."),
                        Word("w99_20", "转", "zhuǎn", "Beralih / bergeser", "Kerja", "经济发展正从高速增长转变为高质量发展。", "Jīngjì fāzhǎn zhèng cóng gāosù zēngzhǎng zhuǎn biànwéi gāozhìliàng fāzhǎn.", "Ekonomi beralih dari pertumbuhan cepat menjadi berkualitas tinggi.")
                    ),
                    exercises = bab99Stage5Part1Exercises,
                    exercisesPart1 = bab99Stage5Part1Exercises,
                    exercisesPart2 = bab99Stage5Part2Exercises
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
                PathNode("u100_n1", "Kriteria & Evaluasi Mutu", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u100_l1"),
                PathNode("u100_n2", "Perbandingan & Prioritas", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u100_l2"),
                PathNode("u100_n3", "Ciri Khas & Perbedaan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u100_l3"),
                PathNode("u100_n4", "Keunggulan & Prestasi", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u100_l4"),
                PathNode("u100_n5", "Nilai, Bobot & Akurasi", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u100_l5"),
                PathNode("u100_n6", "Kuis Cerita Bab 100", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u100_l1"),
                PathNode("u100_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u100_l1"),
                PathNode("u100_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u100_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u100_l1",
                    title = "Fondasi Kosakata Inti Bab 100",
                    subtitle = "Kosakata 等, 等到, 好好, dan 将",
                    grammarNote = "Fondasi evaluasi objektif & standar mutu: 等 (děng - dan lain-lain/kelas), 等到 (děngdào - sampai saat), 好好 (hǎohǎo - dengan saksama), 将 (jiāng - akan). Gunakan 综合考虑 untuk evaluasi menyeluruh.",
                    newWords = listOf(
                        Word("w100_1", "等", "děng", "Dan lain-lain / peringkat", "Partikel", "评价产品要综合考虑质量、价格等因素。", "Píngjià chǎnpǐn yào zōnghé kǎolǜ zhìliàng, jiàgé děng yīnsù.", "Menilai produk mempertimbangkan mutu, harga, dan faktor lainnya."),
                        Word("w100_2", "等到", "děngdào", "Sampai saatnya", "Preposisi", "等到全部检测结果出来后，再做客观评价。", "Děngdào quánbù jiǎncè jiéguǒ chūlái hòu, zài zuò kèguān píngjià.", "Tunggu hingga semua hasil uji keluar, baru buat evaluasi objektif."),
                        Word("w100_3", "好好", "hǎohǎo", "Dengan saksama", "Keterangan", "购买重要设备前，要好好比较各项性能。", "Gòumǎi zhòngyào shèbèi qián, yào hǎohǎo bǐjiào gèxiàng xìngnéng.", "Sebelum membeli alat penting, bandingkan kinerjanya dengan saksama."),
                        Word("w100_4", "将", "jiāng", "Akan / dengan", "Keterangan", "评委将依据统一标准对作品进行评分。", "Píngwěi jiāng yījù tǒngyī biāozhǔn duì zuòpǐn jìnxíng píngfēn.", "Juri akan menilai karya berdasarkan standar yang seragam.")
                    ),
                    exercises = bab100Stage1Part1Exercises,
                    exercisesPart1 = bab100Stage1Part1Exercises,
                    exercisesPart2 = bab100Stage1Part2Exercises
                ),
                Lesson(
                    id = "u100_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 100",
                    subtitle = "Kosakata 棵, 另, 普通, dan 其次",
                    grammarNote = "Perbandingan komprehensif & urutan kriteria: 棵 (kē - satuan pohon), 另 (lìng - yang lain), 普通 (pǔtōng - biasa), 其次 (qícì - kedua/berikutnya). Pola: 与...相比 dan 比起...来.",
                    newWords = listOf(
                        Word("w100_5", "棵", "kē", "Satuan pohon / tanaman", "Satuan", "与那棵小树相比，这棵古树更加茂盛。", "Yǔ nà kē xiǎoshù xiāngbǐ, zhè kē gǔshù gèngjiā màoshèng.", "Dibanding pohon muda itu, pohon tua ini jauh lebih rimbun."),
                        Word("w100_6", "另", "lìng", "Yang lain / terpisah", "Ganti", "从另一个角度看，这个设计优势很明显。", "Cóng lìng yí ge jiǎodù kàn, zhège shèjì yōushì hěn míngxiǎn.", "Dari sudut pandang lain, keunggulan desain ini sangat nyata."),
                        Word("w100_7", "普通", "pǔtōng", "Biasa / umum", "Sifat", "比起普通材料来，这种新材料更轻更耐用。", "Bǐqǐ pǔtōng cáiliào lái, zhèzhǒng xīn cáiliào gèng qīng gèng nàiyòng.", "Dibanding bahan biasa, bahan baru ini lebih ringan dan awet."),
                        Word("w100_8", "其次", "qícì", "Kedua / berikutnya", "Ganti", "选产品首先看安全，其次才考虑价格外观。", "Xuǎn chǎnpǐn shǒuxiān kàn ānquán, qícì cái kǎolǜ jiàgé wàiguān.", "Memilih produk pertama lihat keamanan, kedua harga dan tampilan.")
                    ),
                    exercises = bab100Stage2Part1Exercises,
                    exercisesPart1 = bab100Stage2Part1Exercises,
                    exercisesPart2 = bab100Stage2Part2Exercises
                ),
                Lesson(
                    id = "u100_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 100",
                    subtitle = "Kosakata 区别, 缺, 特点, dan 同样",
                    grammarNote = "Membedakan ciri khas & kelemahan: 区别 (qūbié - perbedaan), 缺 (quē - kekurangan), 特点 (tèdiǎn - ciri khas), 同样 (tóngyàng - sama/serupa). Gunakan kata sifat presisi 突出 dan 明显.",
                    newWords = listOf(
                        Word("w100_9", "区别", "qūbié", "Perbedaan / membedakan", "Benda", "这两款手机外观相似，但续航区别很明显。", "Zhè liǎngkuǎn shǒujī wàiguān xiāngsì, dàn xùháng qūbié hěn míngxiǎn.", "Dua ponsel ini mirip tampilannya, tetapi beda jauh daya baterainya."),
                        Word("w100_10", "缺", "quē", "Kekurangan", "Kerja", "这个方案创意突出，就是缺关键数据支撑。", "Zhège fāngàn chuàngyì tūchū, jiùshì quē guānjiàn shùjù zhīchēng.", "Rencana ini idenya menonjol, hanya kurang data pendukung kunci."),
                        Word("w100_11", "特点", "tèdiǎn", "Ciri khas / karakteristik", "Benda", "这款机器最突出的特点是节能又易用。", "Zhèkuǎn jīqì zuì tūchū de tèdiǎn shì jiénéng yòu yìyòng.", "Ciri khas paling menonjol mesin ini adalah hemat daya dan mudah dipakai."),
                        Word("w100_12", "同样", "tóngyàng", "Sama / serupa", "Sifat", "评价餐厅时，味道重要，环境卫生同样重要。", "Píngjià cāntīng shí, wèidào zhòngyào, huánjìng wèishēng tóngyàng zhòngyào.", "Menilai restoran, rasa penting, kebersihan juga sama pentingnya.")
                    ),
                    exercises = bab100Stage3Part1Exercises,
                    exercisesPart1 = bab100Stage3Part1Exercises,
                    exercisesPart2 = bab100Stage3Part2Exercises
                ),
                Lesson(
                    id = "u100_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 100",
                    subtitle = "Kosakata 相比, 相同, 优点, dan 优秀",
                    grammarNote = "Evaluasi seimbang & penanda kontras: 相比 (xiāngbǐ - dibandingkan dengan), 相同 (xiāngtóng - identik/sama), 优点 (yōudiǎn - kelebihan), 优秀 (yōuxiù - unggul). Pola: 相比之下 dan 既有优点，也有不足.",
                    newWords = listOf(
                        Word("w100_13", "相比", "xiāngbǐ", "Dibandingkan dengan", "Kerja", "与旧版软件相比，新版运行速度提升显着。", "Yǔ jiùbǎn ruǎnjiàn xiāngbǐ, xīnbǎn yùnxíng sùdù tíshēng xiǎnzhù.", "Dibanding versi lama, kecepatan versi baru meningkat signifikan."),
                        Word("w100_14", "相同", "xiāngtóng", "Sama / identik", "Sifat", "虽然原料相同，但精细工艺决定了最终品质。", "Suīrán yuánliào xiāngtóng, dàn jīngxì gōngyì juédìng le zuìzhōng pǐnzhì.", "Meski bahan baku sama, teknik halus menentukan kualitas akhir."),
                        Word("w100_15", "优点", "yōudiǎn", "Kelebihan / keunggulan", "Benda", "任何系统都既有优点，也有不足，要客观看待。", "Rènhé xìtǒng dōu jìyǒu yōudiǎn, yě yǒu bùzú, yào kèguānkàndài.", "Setiap sistem punya kelebihan dan kekurangan, nilai secara objektif."),
                        Word("w100_16", "优秀", "yōuxiù", "Unggul / luar biasa", "Sifat", "优秀的产品不仅外观精美，而且体验极佳。", "Yōuxiù de chǎnpǐn bùjǐn wàiguān jīngměi, érqiě tǐyàn jíjiā.", "Produk unggul tidak hanya indah tampilannya, juga nyaman dipakai.")
                    ),
                    exercises = bab100Stage4Part1Exercises,
                    exercisesPart1 = bab100Stage4Part1Exercises,
                    exercisesPart2 = bab100Stage4Part2Exercises
                ),
                Lesson(
                    id = "u100_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 100",
                    subtitle = "Kosakata 之前, 值, 重, dan 准",
                    grammarNote = "Sintesis nilai guna, bobot & presisi: 之前 (zhīqián - sebelumnya), 值 (zhí - bernilai/sepadan), 重 (zhòng - berat/bobot), 准 (zhǔn - akurat/tepat).",
                    newWords = listOf(
                        Word("w100_17", "之前", "zhīqián", "Sebelumnya", "Benda", "产品上市之前，必须通过全部质量检测。", "Chǎnpǐn shàngshì zhīqián, bìxū tōngguò quánbù zhìliàng jiǎncè.", "Sebelum produk dipasarkan, wajib lolos seluruh pengujian mutu."),
                        Word("w100_18", "值", "zhí", "Bernilai / sepadan", "Sifat", "这款相机画质出色，花这个价钱非常值。", "Zhèkuǎn xiàngjī huàzhì chūsè, huā zhège jiàqian fēicháng zhí.", "Kamera ini kualitas gambarnya mantap, harganya sangat sepadan."),
                        Word("w100_19", "重", "zhòng", "Berat / bobot", "Sifat", "在综合评分表中，创新能力所占比重最重。", "Zài zōnghé píngfēn biǎo zhōng, chuàngxīn nénglì suǒ zhàn bǐzhòng zuì zhòng.", "Dalam tabel penilaian, inovasi memiliki bobot paling berat."),
                        Word("w100_20", "准", "zhǔn", "Akurat / tepat", "Sifat", "这台精密仪器测量出来的数据非常准。", "Zhè tái jīngmì yíqì cèliáng chūlái de shùjù fēicháng zhǔn.", "Data yang diukur instrumen presisi ini sangat akurat.")
                    ),
                    exercises = bab100Stage5Part1Exercises,
                    exercisesPart1 = bab100Stage5Part1Exercises,
                    exercisesPart2 = bab100Stage5Part2Exercises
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
                PathNode("u101_n1", "Jadwal, Tempo & Disiplin", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u101_l1"),
                PathNode("u101_n2", "Waktu Luang & Detik Berharga", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u101_l2"),
                PathNode("u101_n3", "Konsistensi & Simultan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u101_l3"),
                PathNode("u101_n4", "Malam, Durasi & Keabadian", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u101_l4"),
                PathNode("u101_n5", "Jeda, Batas & Ketepatan", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u101_l5"),
                PathNode("u101_n6", "Kuis Cerita Bab 101", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u101_l1"),
                PathNode("u101_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u101_l1"),
                PathNode("u101_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u101_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u101_l1",
                    title = "Fondasi Kosakata Inti Bab 101",
                    subtitle = "Kosakata 按时, 迟, 重, dan 既然",
                    grammarNote = "Fondasi ketepatan jadwal & urutan aksi: 按时 (ànshí - sesuai jadwal), 迟 (chí - terlambat), 重 (chóng - mengulangi), 既然 (jìrán - karena sudah). Gunakan 立刻 (segera) dan 趁早 (selagi dini).",
                    newWords = listOf(
                        Word("w101_1", "按时", "ànshí", "Tepat waktu / sesuai jadwal", "Keterangan", "团队严格把握节奏，按时完成了全部任务。", "Tuánduì yángé bǎwò jiézòu, ànshí wánchéng le quánbù rènwu.", "Tim menjaga ritme disiplin dan menyelesaikan tugas sesuai jadwal."),
                        Word("w101_2", "迟", "chí", "Terlambat / tertunda", "Sifat", "准备工作应该趁早进行，千万别太迟。", "Zhǔnbèi gōngzuò yīnggāi chènzǎo jìnxíng, qiānwàn bié tài chí.", "Persiapan sebaiknya dilakukan dini, jangan sampai terlambat."),
                        Word("w101_3", "重", "chóng", "Mengulangi / sekali lagi", "Keterangan", "因为顺序有误，我们需要重排时间表。", "Yīnwèi shùnxù yǒuwù, wǒmen xūyào chóng pái shíjiānbiǎo.", "Karena urutan keliru, kita perlu menyusun ulang jadwal."),
                        Word("w101_4", "既然", "jìrán", "Karena sudah / mengingat", "Sambung", "既然已经定好时间，我们就立刻开始讨论。", "Jìrán yǐjīng dìnghǎo shíjiān, wǒmen jiù lìkè kāishǐ tǎolùn.", "Mengingat waktu sudah ditetapkan, mari segera mulai diskusi.")
                    ),
                    exercises = bab101Stage1Part1Exercises,
                    exercisesPart1 = bab101Stage1Part1Exercises,
                    exercisesPart2 = bab101Stage1Part2Exercises
                ),
                Lesson(
                    id = "u101_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 101",
                    subtitle = "Kosakata 竟然, 空, 来得及, dan 秒",
                    grammarNote = "Waktu luang & momentum detik: 竟然 (jìngrán - ternyata tak terduga), 空 (kòng - waktu luang), 来得及 (láidejí - masih sempat), 秒 (miǎo - detik). Gunakan 抽空 (meluangkan waktu).",
                    newWords = listOf(
                        Word("w101_5", "竟然", "jìngrán", "Ternyata / tak terduga", "Keterangan", "那项复杂任务他们竟然三天就顺利完成了。", "Nà xiàng fùzá rènwu tāmen jìngrán sāntiān jiù shùnlì wánchéng le.", "Tugas rumit itu ternyata selesai lancar hanya dalam tiga hari."),
                        Word("w101_6", "空", "kòng", "Waktu luang / kosong", "Benda", "工作再忙，他每天也会抽空读书半小时。", "Gōngzuò zài máng, tā měitiān yě huì chōu kòng dúshū bàn xiǎoshí.", "Sesibuk apa pun, ia selalu meluangkan waktu membaca tiap hari."),
                        Word("w101_7", "来得及", "láidejí", "Masih sempat", "Kerja", "别着急，离发车还有半小时，肯定来得及。", "Bié zháojí, lí fāchē hái yǒu bàn xiǎoshí, kěndìng láidejí.", "Jangan cemas, masih setengah jam sebelum berangkat, pasti sempat."),
                        Word("w101_8", "秒", "miǎo", "Detik", "Satuan", "在紧急救援中，每一分每一秒都极其宝贵。", "Zài jǐnjí jiùyuán zhōng, měi yì fēn měi yì miǎo dōu jíqí bǎoguì.", "Dalam penyelamatan darurat, setiap menit dan detik amat berharga.")
                    ),
                    exercises = bab101Stage2Part1Exercises,
                    exercisesPart1 = bab101Stage2Part1Exercises,
                    exercisesPart2 = bab101Stage2Part2Exercises
                ),
                Lesson(
                    id = "u101_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 101",
                    subtitle = "Kosakata 仍, 仍然, 提前, dan 同时",
                    grammarNote = "Adverbia kontinuitas & aksi serentak: 仍 (réng - masih), 仍然 (réngrán - masih tetap), 提前 (tíqián - lebih awal), 同时 (tóngshí - pada saat bersamaan).",
                    newWords = listOf(
                        Word("w101_9", "仍", "réng", "Masih / tetap", "Keterangan", "虽然已是深夜，实验室的灯光仍亮着。", "Suīrán yǐ shì shēnyè, shíyànshì de dēngguāng réng liàngzhe.", "Meskipun sudah larut malam, lampu laboratorium masih menyala."),
                        Word("w101_10", "仍然", "réngrán", "Masih tetap", "Keterangan", "多年过去，他对学习的热情仍然不减。", "Duōnián guòqù, tā duì xuéxí de rèqíng réngrán bùjiǎn.", "Bertahun-tahun berlalu, semangat belajarnya tetap tidak surut."),
                        Word("w101_11", "提前", "tíqián", "Lebih awal / memajukan", "Kerja", "由于进展顺利，这项工程提前一周完工了。", "Yóuyú jìnzhǎn shùnlì, zhè xiàng gōngchéng tíqián yìzhōu wángōng le.", "Karena lancar, proyek ini rampung satu minggu lebih awal."),
                        Word("w101_12", "同时", "tóngshí", "Pada saat bersamaan", "Benda", "我们提高速度的同时，也要保证工作质量。", "Wǒmen tígāo sùdù de tóngshí, yě yào bǎozhèng gōngzuò zhìliàng.", "Meningkatkan kecepatan sekaligus wajib menjaga kualitas kerja.")
                    ),
                    exercises = bab101Stage3Part1Exercises,
                    exercisesPart1 = bab101Stage3Part1Exercises,
                    exercisesPart2 = bab101Stage3Part2Exercises
                ),
                Lesson(
                    id = "u101_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 101",
                    subtitle = "Kosakata 夜, 已, 永远, dan 再说",
                    grammarNote = "Durasi, batas waktu & penundaan: 夜 (yè - malam), 已 (yǐ - sudah/telah), 永远 (yǒngyuǎn - selamanya), 再说 (zàishuō - lagi pula/bahas nanti). Pola: 直到...才... dan 自从...以来.",
                    newWords = listOf(
                        Word("w101_13", "夜", "yè", "Malam", "Benda", "大雨下了一整夜，直到黎明才渐渐停歇。", "Dàyǔ xià le yì zhěng yè, zhídào límíng cái jiànjiàn tíngxiē.", "Hujan deras turun semalaman hingga fajar baru perlahan reda."),
                        Word("w101_14", "已", "yǐ", "Sudah / telah", "Keterangan", "展厅的各项筹备工作已全部准备就绪。", "Zhǎntīng de gèxiàng chóubèi gōngzuò yǐ quánbù zhǔnbèi jiùxù.", "Seluruh persiapan ruang pameran telah sepenuhnya siap."),
                        Word("w101_15", "永远", "yǒngyuǎn", "Selamanya", "Keterangan", "时间不断流逝，错过的青春永远不会重来。", "Shíjiān búduàn liúshì, cuòguò de qīngchūn yǒngyuǎn búhuì chónglái.", "Waktu terus berlalu, masa muda yang lewat takkan kembali."),
                        Word("w101_16", "再说", "zàishuō", "Lagi pula / bahas nanti", "Sambung", "今天先完成核心任务，其他细节明天再说。", "Jīntiān xiān wánchéng héxīn rènwu, qítā xìjié míngtiān zàishuō.", "Hari ini selesaikan tugas inti dulu, detail lain bahas besok.")
                    ),
                    exercises = bab101Stage4Part1Exercises,
                    exercisesPart1 = bab101Stage4Part1Exercises,
                    exercisesPart2 = bab101Stage4Part2Exercises
                ),
                Lesson(
                    id = "u101_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 101",
                    subtitle = "Kosakata 暂时, 之, 准时, dan 自",
                    grammarNote = "Sintesis jeda sementara & ketepatan waktu: 暂时 (zànshí - sementara), 之 (zhī - partikel klasik), 准时 (zhǔnshí - tepat waktu), 自 (zì - sejak/dari).",
                    newWords = listOf(
                        Word("w101_17", "暂时", "zànshí", "Sementara", "Sifat", "因为道路施工，公交线路暂时调整为绕行。", "Yīnwèi dàolù shīgōng, gōngjiāo xiànlù zànshí tiáozhěng wéi ràoxíng.", "Karena perbaikan jalan, rute bus sementara dialihkan."),
                        Word("w101_18", "之", "zhī", "Partikel penghubung", "Partikel", "守时是职场人最重要的习惯之一。", "Shǒushí shì zhíchǎng rén zuì zhòngyào de xíguàn zhī yī.", "Disiplin waktu adalah salah satu kebiasaan terpenting di dunia kerja."),
                        Word("w101_19", "准时", "zhǔnshí", "Tepat waktu", "Sifat", "这趟高铁每天都准时发车并准点到达。", "Zhè tàng gāotiě měitiān dōu zhǔnshí fāchē bìng zhǔndiǎn dàodá.", "Kereta cepat ini setiap hari berangkat dan tiba tepat waktu."),
                        Word("w101_20", "自", "zì", "Sejak / dari", "Preposisi", "自今年年初以来，公司实行了弹性考勤制度。", "Zì jīnnián niánchū yǐlái, gōngsī shíxíng le tánxìng kǎoqín zhìdù.", "Sejak awal tahun ini, perusahaan menerapkan jam kerja fleksibel.")
                    ),
                    exercises = bab101Stage5Part1Exercises,
                    exercisesPart1 = bab101Stage5Part1Exercises,
                    exercisesPart2 = bab101Stage5Part2Exercises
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
                PathNode("u102_n1", "Kelipatan & Satuan Acara", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u102_l1"),
                PathNode("u102_n2", "Salinan, Jarak & Berat", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u102_l2"),
                PathNode("u102_n3", "Barisan, Artikel & Bidang", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u102_l3"),
                PathNode("u102_n4", "Kilogram, Lagu & Hitungan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u102_l4"),
                PathNode("u102_n5", "Perjalanan, Estimasi & Skala", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u102_l5"),
                PathNode("u102_n6", "Kuis Cerita Bab 102", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u102_l1"),
                PathNode("u102_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u102_l1"),
                PathNode("u102_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u102_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u102_l1",
                    title = "Fondasi Kosakata Inti Bab 102",
                    subtitle = "Kosakata 倍, 部, 场, dan 顿",
                    grammarNote = "Fondasi kelipatan & kata penggolong HSK 4: 倍 (bèi - kali lipat), 部 (bù - satuan film/karya), 场 (chǎng - satuan pertandingan/acara/hujan), 顿 (dùn - satuan makan).",
                    newWords = listOf(
                        Word("w102_1", "倍", "bèi", "Kali lipat", "Satuan", "这台新机器的效率是旧款的三倍。", "Zhè tái xīn jīqì de xiàolǜ shì jiùkuǎn de sān bèi.", "Efisiensi mesin baru ini tiga kali lipat lebih tinggi dari model lama."),
                        Word("w102_2", "部", "bù", "Satuan film / karya", "Satuan", "这部科普纪录片在国际影展上荣获大奖。", "Zhè bù kēpǔ jìlùpiàn zài guójì yǐngzhǎn shàng rónghuò dàjiǎng.", "Film dokumenter sains ini meraih penghargaan besar di festival internasional."),
                        Word("w102_3", "场", "chǎng", "Satuan acara / laga", "Satuan", "本周末体育场将举行两场精彩的友谊赛。", "Běn zhōumò tǐyùchǎng jiāng jǔxíng liǎng chǎng jīngcǎi de yǒuyìsài.", "Akhir pekan ini stadion akan menggelar dua laga persahabatan seru."),
                        Word("w102_4", "顿", "dùn", "Satuan makan", "Satuan", "每天按时吃好三顿饭对肠胃非常有益。", "Měitiān ànshí chī hǎo sān dùn fàn duì chángwèi fēicháng yǒuyì.", "Makan tiga kali tepat waktu setiap hari sangat baik bagi pencernaan.")
                    ),
                    exercises = bab102Stage1Part1Exercises,
                    exercisesPart1 = bab102Stage1Part1Exercises,
                    exercisesPart2 = bab102Stage1Part2Exercises
                ),
                Lesson(
                    id = "u102_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 102",
                    subtitle = "Kosakata 份, 公里, 够, dan 克",
                    grammarNote = "Satuan dokumen, jarak, berat & kecukupan: 份 (fèn - satuan salinan/porsi), 公里 (gōnglǐ - kilometer), 够 (gòu - cukup), 克 (kè - gram). Pola: 足够... untuk kecukupan.",
                    newWords = listOf(
                        Word("w102_5", "份", "fèn", "Satuan salinan / porsi", "Satuan", "请打印二十份会议资料发给每位代表。", "Qǐng dǎyìn èrshí fèn huìyì zīliào fā gěi měiwèi dàibiǎo.", "Harap cetak dua puluh salinan materi rapat bagi setiap peserta."),
                        Word("w102_6", "公里", "gōnglǐ", "Kilometer", "Satuan", "从市中心到国际机场距离大约三十公里。", "Cóng shìzhōngxīn dào guójì jīchǎng jùlí dàyuē sānshí gōnglǐ.", "Jarak dari pusat kota ke bandara kira-kira tiga puluh kilometer."),
                        Word("w102_7", "够", "gòu", "Cukup", "Kerja", "我们带的饮用水和食物已经足够吃三天。", "Wǒmen dài de yǐnyòngshuǐ hé shíwù yǐjīng zúgòu chī sāntiān.", "Air minum dan makanan yang kita bawa sudah cukup untuk tiga hari."),
                        Word("w102_8", "克", "kè", "Gram", "Satuan", "做这款蛋糕需要两百克面粉和五十克糖。", "Zuò zhè kuǎn dàngāo xūyào liǎngbǎi kè miànfěn hé wǔshí kè táng.", "Membuat kue ini butuh dua ratus gram tepung dan lima puluh gram gula.")
                    ),
                    exercises = bab102Stage2Part1Exercises,
                    exercisesPart1 = bab102Stage2Part1Exercises,
                    exercisesPart2 = bab102Stage2Part2Exercises
                ),
                Lesson(
                    id = "u102_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 102",
                    subtitle = "Kosakata 列, 排, 篇, dan 片",
                    grammarNote = "Penggolong susunan, karya tulis & bidang datar: 列 (liè - rangkaian kereta/daftar), 排 (pái - baris sejajar), 篇 (piān - artikel/makalah), 片 (piàn - irisan/hamparan luas).",
                    newWords = listOf(
                        Word("w102_9", "列", "liè", "Satuan kereta / daftar", "Satuan", "一列货运列车缓缓驶入了港口车站。", "Yí liè huòyùn lièchē huǎnhuǎn shǐrù le gǎngkǒu chēzhàn.", "Satu rangkaian kereta barang melaju pelan memasuki stasiun pelabuhan."),
                        Word("w102_10", "排", "pái", "Baris / berbaris", "Satuan", "我们买的音乐会座位在第三排正中央。", "Wǒmen mǎi de yīnyuèhuì zuòwèi zài dìsān pái zhèngzhōngyāng.", "Kursi konser yang kami beli berada di baris ketiga tepat di tengah."),
                        Word("w102_11", "篇", "piān", "Satuan artikel / makalah", "Satuan", "这篇学术论文引用了几十项统计数据。", "Zhè piān xuéshù lùnwén yǐnyòng le jǐshí xiàng tǒngjì shùjù.", "Makalah ilmiah ini mengutip puluhan data statistik penelitian."),
                        Word("w102_12", "片", "piàn", "Irisan / hamparan", "Satuan", "翻过山岭后，眼前出现一片辽阔的草原。", "Fānguò shānlǐng hòu, yǎnqián chūxiàn yí piàn liáokuò de cǎoyuán.", "Melewati bukit, terhampar padang rumput luas di depan mata.")
                    ),
                    exercises = bab102Stage3Part1Exercises,
                    exercisesPart1 = bab102Stage3Part1Exercises,
                    exercisesPart2 = bab102Stage3Part2Exercises
                ),
                Lesson(
                    id = "u102_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 102",
                    subtitle = "Kosakata 千克, 首, 数, dan 算",
                    grammarNote = "Skala berat, karya musik & perhitungan persentase: 千克 (qiānkè - kilogram), 首 (shǒu - satuan lagu/puisi), 数 (shù - angka/beberapa), 算 (suàn - menghitung/terhitung). Pola: 百分之...",
                    newWords = listOf(
                        Word("w102_13", "千克", "qiānkè", "Kilogram", "Satuan", "每位乘客免费托运行李不超过二十千克。", "Měi wèi chéngkè miǎnfèi tuōyùn xíngli bù chāoguò èrshí qiānkè.", "Bagasi gratis setiap penumpang maksimal dua puluh kilogram."),
                        Word("w102_14", "首", "shǒu", "Satuan lagu / puisi", "Satuan", "歌手在晚会上连续演唱了三首经典歌曲。", "Gēshǒu zài wǎnhuì shàng liánxù yǎnchàng le sān shǒu jīngdiǎn gēqǔ.", "Penyanyi membawakan tiga lagu klasik berturut-turut di malam gala."),
                        Word("w102_15", "数", "shù", "Angka / beberapa", "Benda", "这项工程耗时数月，终于圆满完工了。", "Zhè xiàng gōngchéng hàoshí shù yuè, zhōngyú yuánmǎn wángōng le.", "Proyek ini memakan waktu beberapa bulan dan rampung sempurna."),
                        Word("w102_16", "算", "suàn", "Menghitung / terhitung", "Kerja", "请帮忙算一下交通和住宿的总费用。", "Qǐng bāngmáng suàn yíxià jiāotōng hé zhùsù de zǒng fèiyòng.", "Tolong bantu hitung total biaya transportasi dan penginapan.")
                    ),
                    exercises = bab102Stage4Part1Exercises,
                    exercisesPart1 = bab102Stage4Part1Exercises,
                    exercisesPart2 = bab102Stage4Part2Exercises
                ),
                Lesson(
                    id = "u102_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 102",
                    subtitle = "Kosakata 趟, 约, 整个, dan 座",
                    grammarNote = "Sintesis estimasi & satuan skala besar: 趟 (tàng - satuan perjalanan), 约 (yuē - kira-kira/sekitar), 整个 (zhěnggè - keseluruhan), 座 (zuò - satuan gedung/jembatan/gunung).",
                    newWords = listOf(
                        Word("w102_17", "趟", "tàng", "Satuan perjalanan", "Satuan", "上周他为了核对数据专程去了两趟分公司。", "Shàngzhōu tā wèile héduì shùjù zhuānchéng qù le liǎng tàng fēngōngsī.", "Pekan lalu ia melakukan dua kali perjalanan khusus ke kantor cabang."),
                        Word("w102_18", "约", "yuē", "Kira-kira / sekitar", "Keterangan", "这座城市公园占地面积约为五十公顷。", "Zhè zuò chéngshì gōngyuán zhàndì miànjī yuē wéi wǔshí gōngqǐng.", "Luas taman kota ini kira-kira lima puluh hektare."),
                        Word("w102_19", "整个", "zhěnggè", "Keseluruhan / seluruh", "Sifat", "整个团队花了整整一个月完成数据普查。", "Zhěnggè tuánduì huā le zhěngzhěng yígeyuè wánchéng shùjù pǔchá.", "Seluruh tim menghabiskan satu bulan penuh menyelesaikan sensus data."),
                        Word("w102_20", "座", "zuò", "Satuan gedung / jembatan", "Satuan", "这座新建跨海大桥全长约二十公里。", "Zhè zuò xīnjiàn kuàhǎi dàqiáo quáncháng yuē èrshí gōnglǐ.", "Jembatan lintas laut baru ini panjang totalnya sekitar dua puluh kilometer.")
                    ),
                    exercises = bab102Stage5Part1Exercises,
                    exercisesPart1 = bab102Stage5Part1Exercises,
                    exercisesPart2 = bab102Stage5Part2Exercises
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
                PathNode("u103_n1", "Aturan, Tambahan & Syarat", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u103_l1"),
                PathNode("u103_n2", "Bertingkat, Rujukan & Kontras", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u103_l2"),
                PathNode("u103_n3", "Konsekuensi & Konsesif", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u103_l3"),
                PathNode("u103_n4", "Nuansa Pertentangan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u103_l4"),
                PathNode("u103_n5", "Pengandaian & Sebab-Akibat", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u103_l5"),
                PathNode("u103_n6", "Kuis Cerita Bab 103", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u103_l1"),
                PathNode("u103_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u103_l1"),
                PathNode("u103_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u103_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u103_l1",
                    title = "Fondasi Kosakata Inti Bab 103",
                    subtitle = "Kosakata 按, 并且, 不过, dan 不管",
                    grammarNote = "Fondasi konjungsi logis & syarat universal: 按 (àn - menurut/sesuai), 并且 (bìngqiě - dan juga), 不过 (búguò - namun/hanya saja), 不管 (bùguǎn - bagaimanapun). Pola: 不管...都...",
                    newWords = listOf(
                        Word("w103_1", "按", "àn", "Menurut / sesuai", "Preposisi", "请按字母顺序整理档案，以免查找困难。", "Qǐng àn zìmǔ shùnxù zhěnglǐ dàngàn, yǐmiǎn cházhǎo kùnnan.", "Susun berkas sesuai urutan abjad agar tidak sulit dicari."),
                        Word("w103_2", "并且", "bìngqiě", "Dan juga / serta", "Sambung", "这个建议逻辑严密，并且执行成本很低。", "Zhège jiànyì luójí yánmì, bìngqiě zhíxíng chéngběn hěn dī.", "Usulan ini logis ketat dan juga berbiaya rendah."),
                        Word("w103_3", "不过", "búguò", "Namun / hanya saja", "Sambung", "这个想法很棒，不过我们还需核实细节。", "Zhège xiǎngfǎ hěn bàng, búguò wǒmen hái xū héshí xìjié.", "Ide ini bagus, hanya saja perlu memverifikasi rinciannya."),
                        Word("w103_4", "不管", "bùguǎn", "Bagaimanapun / tak peduli", "Sambung", "不管外部条件怎么变，我们都要坚持原则。", "Bùguǎn wàibù tiáojiàn zěnme biàn, wǒmen dōu yào jiānchí yuánzé.", "Bagaimanapun kondisi berubah, kita tetap pegang prinsip.")
                    ),
                    exercises = bab103Stage1Part1Exercises,
                    exercisesPart1 = bab103Stage1Part1Exercises,
                    exercisesPart2 = bab103Stage1Part2Exercises
                ),
                Lesson(
                    id = "u103_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 103",
                    subtitle = "Kosakata 不光, 此外, 对于, dan 而",
                    grammarNote = "Konjungsi bertingkat, rujukan & kontras: 不光 (bùguāng - tidak hanya), 此外 (cǐwài - selain itu), 对于 (duìyú - mengenai), 而 (ér - sedangkan/melainkan). Pola: 不光...而且...",
                    newWords = listOf(
                        Word("w103_5", "不光", "bùguāng", "Tidak hanya", "Sambung", "学语言不光要记单词，而且要多练习表达。", "Xué yǔyán bùguāng yào jì dāncí, érqiě yào duō liànxí biǎodá.", "Belajar bahasa tidak hanya hafal kata, juga latih ekspresi."),
                        Word("w103_6", "此外", "cǐwài", "Selain itu", "Sambung", "此外，报告还附带了近五年的趋势图表。", "Cǐwài, bàogào hái fùdài le jìn wǔnián de qūshì túbiǎo.", "Selain itu laporan melampirkan grafik tren lima tahun terakhir."),
                        Word("w103_7", "对于", "duìyú", "Mengenai / terhadap", "Preposisi", "对于这项改革提议，大家一致表示赞同。", "Duìyú zhè xiàng gǎigé tíyì, dàjiā yízhì biǎoshì zàntóng.", "Mengenai usulan reformasi ini semua sepakat mendukung."),
                        Word("w103_8", "而", "ér", "Sedangkan / namun", "Sambung", "哥哥偏爱科学研究，而妹妹更喜欢文学创作。", "Gēge piānài kēxué yánjiū, ér mèimei gèng xǐhuan wénxué chuàngzuò.", "Kakak gemar riset sains, sedangkan adik suka karya sastra.")
                    ),
                    exercises = bab103Stage2Part1Exercises,
                    exercisesPart1 = bab103Stage2Part1Exercises,
                    exercisesPart2 = bab103Stage2Part2Exercises
                ),
                Lesson(
                    id = "u103_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 103",
                    subtitle = "Kosakata 否则, 管, 即使, dan 既",
                    grammarNote = "Konsekuensi, konsesif & paralel: 否则 (fǒuzé - jika tidak), 管 (guǎn - mengelola/mengurus), 即使 (jíshǐ - sekalipun), 既 (jì - baik ... maupun ...). Pola: 即使...也... dan 既...又...",
                    newWords = listOf(
                        Word("w103_9", "否则", "fǒuzé", "Jika tidak", "Sambung", "我们必须现在就出发，否则会赶上晚高峰。", "Wǒmen bìxū xiànzài jiù chūfā, fǒuzé huì gǎnshàng wǎngāofēng.", "Kita harus berangkat sekarang, jika tidak kena macet sore."),
                        Word("w103_10", "管", "guǎn", "Mengelola / mengurus", "Kerja", "每个成员都要管好自己负责的模块。", "Měi ge chéngyuán dōu yào guǎn hǎo zìjǐ fùzé de mókuài.", "Setiap anggota wajib mengelola modul tanggung jawabnya."),
                        Word("w103_11", "即使", "jíshǐ", "Meskipun / sekalipun", "Sambung", "即使今天下大雨，志愿活动也照常举行。", "Jíshǐ jīntiān xià dàyǔ, zhìyuàn huódòng yě zhàocháng jǔxíng.", "Sekalipun hari ini hujan deras, aksi relawan tetap berjalan."),
                        Word("w103_12", "既", "jì", "Baik ... maupun ...", "Sambung", "这座建筑设计既美观大方，又非常实用。", "Zhèzuò jiànzhù shèjì jì měiguān dàfāng, yòu fēicháng shíyòng.", "Desain gedung ini baik indah elegan maupun sangat fungsional.")
                    ),
                    exercises = bab103Stage3Part1Exercises,
                    exercisesPart1 = bab103Stage3Part1Exercises,
                    exercisesPart2 = bab103Stage3Part2Exercises
                ),
                Lesson(
                    id = "u103_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 103",
                    subtitle = "Kosakata 尽管, 另外, 却, dan 然而",
                    grammarNote = "Nuansa pertentangan & tambahan formal: 尽管 (jǐnguǎn - walaupun/silakan), 另外 (lìngwài - selain itu), 却 (què - namun/padahal), 然而 (rán'ér - akan tetapi). Pola: 尽管...还是...",
                    newWords = listOf(
                        Word("w103_13", "尽管", "jǐnguǎn", "Meskipun / jangan ragu", "Sambung", "尽管筹备时间紧迫，大家还是圆满完成了任务。", "Jǐnguǎn chóubèi shíjiān jǐnpò, dàjiā háishì yuánmǎn wánchéng le rènwu.", "Meski waktu persiapan sempit, semua sukses menyelesaikan tugas."),
                        Word("w103_14", "另外", "lìngwài", "Selain itu / yang lain", "Sambung", "另外，请在论文结尾补充完整的参考资料。", "Lìngwài, qǐng zài lùnwén jiéwěi bǔchōng wánzhěng de cānkǎo zīliào.", "Selain itu, lengkapi daftar referensi di akhir makalah."),
                        Word("w103_15", "却", "què", "Namun / padahal", "Keterangan", "这道题看似简单，实际上却很考验逻辑。", "Zhè dào tí kànsì jiǎndān, shíjìshàng què hěn kǎoyàn luójí.", "Soal ini tampak mudah, padahal amat menguji logika."),
                        Word("w103_16", "然而", "rán'ér", "Namun / akan tetapi", "Sambung", "原计划看似完美，然而实施中遇到了新问题。", "Yuán jìhuà kànsì wánměi, rán'ér shíshī zhōng yùdào le xīn wèntí.", "Rencana awal tampak sempurna, namun muncul kendala baru saat jalan.")
                    ),
                    exercises = bab103Stage4Part1Exercises,
                    exercisesPart1 = bab103Stage4Part1Exercises,
                    exercisesPart2 = bab103Stage4Part2Exercises
                ),
                Lesson(
                    id = "u103_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 103",
                    subtitle = "Kosakata 要是, 由, 由于, dan 于是",
                    grammarNote = "Sintesis pengandaian & kausalitas formal: 要是 (yàoshi - jika/seandainya), 由 (yóu - oleh/dari), 由于 (yóuyú - karena), 于是 (yúshì - maka). Pola: 由于...因此...",
                    newWords = listOf(
                        Word("w103_17", "要是", "yàoshi", "Jika / seandainya", "Sambung", "要是明天天气晴朗，我们就在校园草坪讨论。", "Yàoshi míngtiān tiānqì qínglǎng, wǒmen jiù zài xiàoyuán cǎopíng tǎolùn.", "Jika besok cerah, kita berdiskusi di taman kampus."),
                        Word("w103_18", "由", "yóu", "Oleh / dari", "Preposisi", "今天上午的项目协调会由技术总监主持。", "Jīntiān shàngwǔ de xiàngmù xiétiáohuì yóu jìshù zǒngjiān zhǔchí.", "Rapat koordinasi pagi ini dipimpin oleh direktur teknis."),
                        Word("w103_19", "由于", "yóuyú", "Karena / disebabkan oleh", "Preposisi", "由于前期准备充分，因此活动举办得非常成功。", "Yóuyú qiánqī zhǔnbèi chōngfèn, yīncǐ huódòng jǔbàn de fēicháng chénggōng.", "Karena persiapan matang, acara berlangsung sangat sukses."),
                        Word("w103_20", "于是", "yúshì", "Maka / oleh karena itu", "Sambung", "他发现旧流程效率低，于是立刻设计了新方案。", "Tā fāxiàn jiù liúchéng xiàolǜ dī, yúshì lìkè shèjì le xīn fāngàn.", "Ia melihat alur lama lambat, maka segera merancang solusi baru.")
                    ),
                    exercises = bab103Stage5Part1Exercises,
                    exercisesPart1 = bab103Stage5Part1Exercises,
                    exercisesPart2 = bab103Stage5Part2Exercises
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
                PathNode("u104_n1", "Penegasan & Hampir Saja", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u104_l1"),
                PathNode("u104_n2", "Pembatasan & Penyelidikan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u104_l2"),
                PathNode("u104_n3", "Kepastian & Perkiraan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u104_l3"),
                PathNode("u104_n4", "Derajat & Fakta Sebenarnya", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u104_l4"),
                PathNode("u104_n5", "Pragmatika Penutur Asli", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u104_l5"),
                PathNode("u104_n6", "Kuis Cerita Bab 104", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u104_l1"),
                PathNode("u104_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u104_l1"),
                PathNode("u104_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u104_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u104_l1",
                    title = "Fondasi Kosakata Inti Bab 104",
                    subtitle = "Kosakata 并, 差点儿, 底, dan 光",
                    grammarNote = "Fondasi modalitas & penekanan tutur: 并 (bìng - sesungguhnya/dan juga), 差点儿 (chàdiǎnr - hampir saja), 底 (dǐ - dasar/akhir), 光 (guāng - hanya/cahaya). Pola: 其实...并没有...",
                    newWords = listOf(
                        Word("w104_1", "并", "bìng", "Sesungguhnya / dan juga", "Keterangan", "其实这道题并没有想象中那么难。", "Qíshí zhè dào tí bìng méiyǒu xiǎngxiàng zhōng nàme nán.", "Sebenarnya soal ini tidak sesulit yang dibayangkan."),
                        Word("w104_2", "差点儿", "chàdiǎnr", "Hampir saja", "Keterangan", "今早我差点儿错过高铁，幸亏提前出门了。", "Jīnzǎo wǒ chàdiǎnr cuòguò gāotiě, xìngkuī tíqián chūmén le.", "Pagi ini saya hampir ketinggalan kereta cepat, untung berangkat awal."),
                        Word("w104_3", "底", "dǐ", "Dasar / akhir", "Benda", "月底之前我们必须完成全部财务核算工作。", "Yuèdǐ zhīqián wǒmen bìxū wánchéng quánbù cáiwù hésuàn gōngzuò.", "Sebelum akhir bulan kita wajib tuntaskan seluruh audit keuangan."),
                        Word("w104_4", "光", "guāng", "Hanya / cahaya", "Keterangan", "光说不做是永远无法实现目标的。", "Guāng shuō bú zuò shì yǒngyuǎn wúfǎ shíxiàn mùbiāo de.", "Hanya bicara tanpa bertindak tidak akan pernah mencapai target.")
                    ),
                    exercises = bab104Stage1Part1Exercises,
                    exercisesPart1 = bab104Stage1Part1Exercises,
                    exercisesPart2 = bab104Stage1Part2Exercises
                ),
                Lesson(
                    id = "u104_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 104",
                    subtitle = "Kosakata 仅, 仅仅, 究竟, dan 就是",
                    grammarNote = "Pembatasan & penegasan retoris: 仅 (jǐn - hanya), 仅仅 (jǐnjǐn - semata-mata), 究竟 (jiūjìng - sebenarnya), 就是 (jiùshì - justru/bahkan jika). Pola: 就是...也...",
                    newWords = listOf(
                        Word("w104_5", "仅", "jǐn", "Hanya / semata-mata", "Keterangan", "本册子内容仅供参考，具体以公告为准。", "Běn cèzi nèiróng jǐn gōng cānkǎo, jùtǐ yǐ gōnggào wéizhǔn.", "Isi brosur ini hanya referensi, acuan resmi merujuk pengumuman."),
                        Word("w104_6", "仅仅", "jǐnjǐn", "Semata-mata / hanya", "Keterangan", "取得这点成绩仅仅是开始，不能骄傲。", "Qǔdé zhè diǎn chéngjì jǐnjǐn shì kāishǐ, bùnéng jiāoào.", "Meraih hasil ini hanyalah langkah awal, jangan cepat berpuas diri."),
                        Word("w104_7", "究竟", "jiūjìng", "Sebenarnya / tepatnya", "Keterangan", "这次实验究竟是什么原因失败的，我们要查明。", "Zhècì shíyàn jiūjìng shì shénme yuányīn shībài de, wǒmen yào chámíng.", "Sebenarnya apa penyebab eksperimen gagal, kita harus selidiki."),
                        Word("w104_8", "就是", "jiùshì", "Justru / bahkan jika", "Sambung", "就是遇到再大的阻力，我们也要坚持到底。", "Jiùshì yùdào zài dà de zǔlì, wǒmen yě yào jiānchí dàodǐ.", "Bahkan jika menghadapi hambatan besar, kita tetap bertahan tuntas.")
                    ),
                    exercises = bab104Stage2Part1Exercises,
                    exercisesPart1 = bab104Stage2Part1Exercises,
                    exercisesPart2 = bab104Stage2Part2Exercises
                ),
                Lesson(
                    id = "u104_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 104",
                    subtitle = "Kosakata 肯定, 恐怕, 全, dan 确实",
                    grammarNote = "Derajat kepastian & pengakuan: 肯定 (kěndìng - pasti/menegaskan), 恐怕 (kǒngpà - khawatirnya/mungkin), 全 (quán - seluruhnya), 确实 (quèshí - memang/sungguh).",
                    newWords = listOf(
                        Word("w104_9", "肯定", "kěndìng", "Pasti / menegaskan", "Keterangan", "准备得这么充分，你肯定能顺利通过考试。", "Zhǔnbèi de zhème chōngfèn, nǐ kěndìng néng shùnlì tōngguò kǎoshì.", "Dengan persiapan sematang ini, kamu pasti lulus ujian lancar."),
                        Word("w104_10", "恐怕", "kǒngpà", "Khawatirnya / barangkali", "Keterangan", "天边乌云密布，下午恐怕要下一场大雨。", "Tiānbiān wūyún mìbù, xiàwǔ kǒngpà yào xià yì chǎng dàyǔ.", "Awan gelap menyelimuti langit, khawatirnya sore hujan deras."),
                        Word("w104_11", "全", "quán", "Seluruhnya / lengkap", "Keterangan", "音乐会的成功全靠全体志愿者的默默付出。", "Yīnyuèhuì de chénggōng quán kào quántǐ zhìyuànzhě de mòmò fùchū.", "Kesuksesan konser sepenuhnya berkat pengabdian seluruh relawan."),
                        Word("w104_12", "确实", "quèshí", "Memang / sungguh", "Keterangan", "老师推荐的学习方法确实非常实用有效。", "Lǎoshī tuījiàn de xuéxí fāngfǎ quèshí fēicháng shíyòng yǒuxiào.", "Metode belajar rekomendasi guru memang sangat praktis dan efektif.")
                    ),
                    exercises = bab104Stage3Part1Exercises,
                    exercisesPart1 = bab104Stage3Part1Exercises,
                    exercisesPart2 = bab104Stage3Part2Exercises
                ),
                Lesson(
                    id = "u104_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 104",
                    subtitle = "Kosakata 稍, 十分, 实际上, dan 完全",
                    grammarNote = "Skala derajat & kontras realitas: 稍 (shāo - sedikit/sebentar), 十分 (shífēn - amat sangat), 实际上 (shíjìshàng - pada kenyataannya), 完全 (wánquán - sepenuhnya).",
                    newWords = listOf(
                        Word("w104_13", "稍", "shāo", "Sedikit / sebentar", "Keterangan", "请您稍等片刻，工作人员马上为您办理。", "Qǐng nín shāo děng piànkè, gōngzuòrényuán mǎshàng wèi nín bànlǐ.", "Mohon tunggu sebentar, petugas segera melayani Anda."),
                        Word("w104_14", "十分", "shífēn", "Sangat / amat", "Keterangan", "我们十分感谢各位老师一直以来的耐心指导。", "Wǒmen shífēn gǎnxiè gèwèi lǎoshī yìzhíyǐlái de nàixīn zhǐdǎo.", "Kami sangat berterima kasih atas bimbingan sabar para guru."),
                        Word("w104_15", "实际上", "shíjìshàng", "Sebenarnya / faktanya", "Keterangan", "这两个词看似相同，实际上用法各有侧重。", "Zhè liǎng ge cí kànsì xiāngtóng, shíjìshàng yòngfǎ gè yǒu cèzhòng.", "Dua kata ini tampak sama, faktanya pemakaiannya berbeda fokus."),
                        Word("w104_16", "完全", "wánquán", "Sepenuhnya / mutlak", "Keterangan", "我完全同意你刚才提出的客观分析和建议。", "Wǒ wánquán tóngyì nǐ gāngcái tíchū de kèguān fēnxī hé jiànyì.", "Saya sepenuhnya setuju dengan analisis objektif dan saranmu.")
                    ),
                    exercises = bab104Stage4Part1Exercises,
                    exercisesPart1 = bab104Stage4Part1Exercises,
                    exercisesPart2 = bab104Stage4Part2Exercises
                ),
                Lesson(
                    id = "u104_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 104",
                    subtitle = "Kosakata 也许, 尤其, 真正, dan 自然",
                    grammarNote = "Sintesis nuansa pragmatis penutur asli: 也许 (yěxǔ - barangkali), 尤其 (yóuqí - khususnya), 真正 (zhēnzhèng - sejati/sungguh), 自然 (zìrán - alami/tentu saja).",
                    newWords = listOf(
                        Word("w104_17", "也许", "yěxǔ", "Mungkin / barangkali", "Keterangan", "换个角度思考，也许会找到更简单的办法。", "Huàn ge jiǎodù sīkǎo, yěxǔ huì zhǎodào gèng jiǎndān de bànfǎ.", "Ubah sudut pandang berpikir, barangkali ketemu cara lebih mudah."),
                        Word("w104_18", "尤其", "yóuqí", "Khususnya / terutama", "Keterangan", "每个单元都很实用，尤其是语气表达部分。", "Měi ge dānyuán dōu hěn shíyòng, yóuqí shì yǔqì biǎodá bùfen.", "Setiap bab sangat praktis, khususnya bagian ekspresi nuansa."),
                        Word("w104_19", "真正", "zhēnzhèng", "Sejati / sungguh-sungguh", "Sifat", "只有在交流中运用，才算真正掌握了语言。", "Zhǐyǒu zài jiāoliú zhōng yùnyòng, cái suàn zhēnzhèng zhǎngwò le yǔyán.", "Hanya saat dipakai berkomunikasi barulah sungguh menguasai bahasa."),
                        Word("w104_20", "自然", "zìrán", "Alami / tentu saja", "Keterangan", "只要每天坚持练习，口语自然会越来越流利。", "Zhǐyào měitiān jiānchí liànxí, kǒuyǔ zìrán huì yuèláiyuè liúlì.", "Asal tekun berlatih tiap hari, lisan tentu kian fasih alami.")
                    ),
                    exercises = bab104Stage5Part1Exercises,
                    exercisesPart1 = bab104Stage5Part1Exercises,
                    exercisesPart2 = bab104Stage5Part2Exercises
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
                PathNode("u105_n1", "Nuansa & Keharusan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u105_l1"),
                PathNode("u105_n2", "Dasar, Tujuan & Situasi", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u105_l2"),
                PathNode("u105_n3", "Keseluruhan & Kausalitas", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u105_l3"),
                PathNode("u105_n4", "Ketelitian & Konjungsi", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u105_l4"),
                PathNode("u105_n5", "Evaluasi Akhir HSK 4", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u105_l5"),
                PathNode("u105_n6", "Kuis Cerita Bab 105", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u105_l1"),
                PathNode("u105_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u105_l1"),
                PathNode("u105_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u105_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u105_l1",
                    title = "Fondasi Wacana & Keharusan Bab 105",
                    subtitle = "Kosakata 啊, 不必, 不得不, dan 不仅",
                    grammarNote = "Struktur penekanan & gradasi wacana: 啊 (ā - partikel seru), 不必 (búbì - tidak perlu), 不得不 (bùdébù - terpaksa/mau tidak mau), 不仅 (bùjǐn - tidak hanya... melainkan juga...).",
                    newWords = listOf(
                        Word("w105_1", "啊", "ā", "Ah / partikel seru", "Seruan", "啊，这里的风景真是太美了！", "Ā, zhèlǐ de fēngjǐng zhēnshì tài měi le!", "Ah, pemandangan di sini sungguh sangat indah!"),
                        Word("w105_2", "不必", "búbì", "Tidak perlu", "Keterangan", "事情已经解决了，你不必再担心了。", "Shìqing yǐjīng jiějué le, nǐ búbì zài dānxīn le.", "Masalahnya sudah selesai, kamu tidak perlu khawatir lagi."),
                        Word("w105_3", "不得不", "bùdébù", "Terpaksa / mau tidak mau", "Keterangan", "因为天气突变，我们不得不改变行程。", "Yīnwèi tiānqì tūbiàn, wǒmen bùdébù gǎibiàn xíngchéng.", "Karena cuaca berubah mendadak, kami terpaksa mengubah jadwal."),
                        Word("w105_4", "不仅", "bùjǐn", "Tidak hanya", "Konjungsi", "学习中文不仅有趣，而且非常实用。", "Xuéxí Zhōngwén bùjǐn yǒuqù, érqiě fēicháng shíyòng.", "Belajar bahasa Mandarin tidak hanya menarik, tetapi juga sangat praktis.")
                    ),
                    exercises = bab105Stage1Part1Exercises,
                    exercisesPart1 = bab105Stage1Part1Exercises,
                    exercisesPart2 = bab105Stage1Part2Exercises
                ),
                Lesson(
                    id = "u105_l2",
                    title = "Analisis Dasar, Tujuan & Situasi",
                    subtitle = "Kosakata 基本, 目的, 偶尔, dan 情况",
                    grammarNote = "Kerangka analisis objektif: 基本 (jīběn - dasar/pada dasarnya), 目的 (mùdì - tujuan), 偶尔 (ǒu'ěr - sesekali), 情况 (qíngkuàng - situasi/keadaan). Pola: 从...方面来看.",
                    newWords = listOf(
                        Word("w105_5", "基本", "jīběn", "Dasar / pada dasarnya", "Sifat", "我们已经基本完成了这项研究任务。", "Wǒmen yǐjīng jīběn wánchéng le zhè xiàng yánjiū rènwu.", "Kami pada dasarnya sudah menyelesaikan tugas penelitian ini."),
                        Word("w105_6", "目的", "mùdì", "Tujuan", "Benda", "制定学习计划的目的是提高复习效率。", "Zhìdìng xuéxí jìhuà de mùdì shì tígāo fùxí xiàolǜ.", "Tujuan menyusun rencana belajar adalah meningkatkan efisiensi review."),
                        Word("w105_7", "偶尔", "ǒu'ěr", "Sesekali", "Keterangan", "虽然工作很忙，但我偶尔还是会去爬山。", "Suīrán gōngzuò hěn máng, dàn wǒ ǒu'ěr háishì huì qù páshān.", "Meski kerja sangat sibuk, saya sesekali tetap pergi mendaki gunung."),
                        Word("w105_8", "情况", "qíngkuàng", "Situasi / keadaan", "Benda", "请先了解实际情况，然后再做决定。", "Qǐng xiān liǎojiě shíjì qíngkuàng, ránhòu zài zuò juédìng.", "Tolong pahami situasi sebenarnya dulu, baru ambil keputusan.")
                    ),
                    exercises = bab105Stage2Part1Exercises,
                    exercisesPart1 = bab105Stage2Part1Exercises,
                    exercisesPart2 = bab105Stage2Part2Exercises
                ),
                Lesson(
                    id = "u105_l3",
                    title = "Cakupan Total, Penekanan & Kausalitas",
                    subtitle = "Kosakata 全部, 全都, 甚至, dan 使",
                    grammarNote = "Cakupan menyeluruh & kausalitas formal: 全部 (quánbù - seluruhnya), 全都 (quándōu - semuanya), 甚至 (shènzhì - bahkan), 使 (shǐ - membuat/menyebabkan).",
                    newWords = listOf(
                        Word("w105_9", "全部", "quánbù", "Seluruh / semua", "Benda", "我已经把全部复习资料整理好了。", "Wǒ yǐjīng bǎ quánbù fùxí zīliào zhěnglǐ hǎo le.", "Saya sudah merapikan seluruh materi ulasan."),
                        Word("w105_10", "全都", "quándōu", "Semuanya", "Keterangan", "大家全都顺利通过了这次水平测试。", "Dàjiā quándōu shùnlì tōngguò le zhè cì shuǐpíng cèshì.", "Semuanya lulus uji kemahiran kali ini dengan lancar."),
                        Word("w105_11", "甚至", "shènzhì", "Bahkan", "Konjungsi", "他非常热爱阅读，甚至在旅途中也带着书。", "Tā fēicháng rè'ài yuèdú, shènzhì zài lǚtú zhōng yě dàizhe shū.", "Dia sangat gemar membaca, bahkan saat bepergian pun membawa buku."),
                        Word("w105_12", "使", "shǐ", "Membuat / menyebabkan", "Kerja", "坚持不懈的努力使他取得了优异的成绩。", "Jiānchí bùxiè de nǔlì shǐ tā qǔdé le yōuyì de chéngjì.", "Usaha yang tak kenal lelah membuatnya meraih prestasi gemilang.")
                    ),
                    exercises = bab105Stage3Part1Exercises,
                    exercisesPart1 = bab105Stage3Part1Exercises,
                    exercisesPart2 = bab105Stage3Part2Exercises
                ),
                Lesson(
                    id = "u105_l4",
                    title = "Kepastian, Ketelitian & Konjungsi Formal",
                    subtitle = "Kosakata 是否, 细, 夜晚, dan 因此",
                    grammarNote = "Presisi argumen & kohesi sebab-akibat: 是否 (shìfǒu - apakah atau tidak), 细 (xì - halus/teliti/tipis), 夜晚 (yèwǎn - malam hari), 因此 (yīncǐ - oleh karena itu).",
                    newWords = listOf(
                        Word("w105_13", "是否", "shìfǒu", "Apakah atau tidak", "Keterangan", "我不确定他是否会参加明天的学术会议。", "Wǒ bù quèdìng tā shìfǒu huì cānjiā míngtiān de xuéshù huìyì.", "Saya tidak yakin apakah dia akan menghadiri konferensi akademik besok."),
                        Word("w105_14", "细", "xì", "Halus / teliti / tipis", "Sifat", "做研究工作一定要心细，不能忽略细节。", "Zuò yánjiū gōngzuò yídìng yào xīnxì, bù néng hūlüè xìjié.", "Mengerjakan riset harus sangat teliti dan tidak mengabaikan detail."),
                        Word("w105_15", "夜晚", "yèwǎn", "Malam hari", "Benda", "安静的夜晚最适合静下心来读书和思考。", "Ānjìng de yèwǎn zuì shìhé jìngxià xīn lái dúshū hé sīkǎo.", "Malam hari yang tenang paling cocok untuk membaca dan berpikir."),
                        Word("w105_16", "因此", "yīncǐ", "Oleh karena itu", "Konjungsi", "他准备得很充分，因此顺利通过了考试。", "Tā zhǔnbèi de hěn chōngfèn, yīncǐ shùnlì tōngguò le kǎoshì.", "Dia bersiap dengan matang, oleh karena itu lulus ujian dengan lancar.")
                    ),
                    exercises = bab105Stage4Part1Exercises,
                    exercisesPart1 = bab105Stage4Part1Exercises,
                    exercisesPart2 = bab105Stage4Part2Exercises
                ),
                Lesson(
                    id = "u105_l5",
                    title = "Grand Sintesis & Evaluasi Akhir HSK 4",
                    subtitle = "Kosakata 与, 整, 总结, dan 作用",
                    grammarNote = "Penutup wacana akademik (总而言之 / 综上所述 / 从整体来看): 与 (yǔ - dengan/dan), 整 (zhěng - utuh/seluruh), 总结 (zǒngjié - menyimpulkan/ringkasan), 作用 (zuòyòng - peran/fungsi). Siap melangkah ke HSK 5!",
                    newWords = listOf(
                        Word("w105_17", "与", "yǔ", "Dengan / dan", "Konjungsi", "科技与教育的结合带来了许多新的学习机会。", "Kējì yǔ jiàoyù de jiéhé dàilái le xǔduō xīn de xuéxí jīhuì.", "Perpaduan teknologi dan pendidikan membawa banyak peluang belajar baru."),
                        Word("w105_18", "整", "zhěng", "Utuh / genap / seluruh", "Sifat", "从整体来看，你已经完成了整个HSK4课程。", "Cóng zhěngtǐ lái kàn, nǐ yǐjīng wánchéng le zhěnggè HSK4 kèchéng.", "Dilihat secara keseluruhan, kamu telah menuntaskan seluruh kursus HSK 4."),
                        Word("w105_19", "总结", "zǒngjié", "Menyimpulkan / ringkasan", "Kerja", "每次学习之后认真总结经验，进步会更快。", "Měi cì xuéxí zhīhòu rènzhēn zǒngjié jīngyàn, jìnbù huì gèng kuài.", "Menyimpulkan pengalaman dengan tekun tiap usai belajar membuat kemajuan lebih cepat."),
                        Word("w105_20", "作用", "zuòyòng", "Peran / fungsi", "Benda", "大量阅读对语言能力的提升起着重要作用。", "Dàliàng yuèdú duì yǔyán nénglì de tíshēng qǐzhe zhòngyào zuòyòng.", "Banyak membaca memainkan peran penting bagi peningkatan kemampuan bahasa.")
                    ),
                    exercises = bab105Stage5Part1Exercises,
                    exercisesPart1 = bab105Stage5Part1Exercises,
                    exercisesPart2 = bab105Stage5Part2Exercises
                )
            )
        )
    )
}
