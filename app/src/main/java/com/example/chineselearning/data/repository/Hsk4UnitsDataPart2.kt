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
        )
    )
}
