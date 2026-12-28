package com.example.chineselearning.data.repository

import androidx.compose.ui.graphics.Color
import com.example.chineselearning.data.model.Lesson
import com.example.chineselearning.data.model.NodeIconType
import com.example.chineselearning.data.model.PathNode
import com.example.chineselearning.data.model.UnitCourse
import com.example.chineselearning.data.model.Word

/**
 * HaloHanzi New HSK 6 Units — Part 1 (Bab 186 - Bab 230).
 */
val hsk6UnitsPart1: List<UnitCourse> by lazy {
    val stories = LearningRepository.stories
    listOf(
        // BAB 186: Dinamika Batin, Perasaan Halus & Gejolak Emosi
        UnitCourse(
            id = "unit_186",
            unitNumber = 186,
            title = "Dinamika Batin, Perasaan Halus & Gejolak Emosi",
            subtitle = "Nuansa emosi mendalam, haru, kagum, gairah, dan kepekaan rasa tingkat HSK 6",
            bannerTitle = "Dinamika Batin",
            emoji = "💫",
            level = "Level 186 (HSK 6)",
            story = stories.getOrElse(185) { stories.first() },
            nodes = listOf(
                PathNode("u186_n1", "Rasa Syukur & Kesan Baik", Color(0xFF4F46E5), NodeIconType.CAP, isCompleted = false, lessonId = "u186_l1"),
                PathNode("u186_n2", "Gairah, Inti & Kedalaman Makna", Color(0xFF4F46E5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u186_l2"),
                PathNode("u186_n3", "Kekaguman, Sikap & Situasi", Color(0xFF4F46E5), NodeIconType.CAP, isCompleted = false, lessonId = "u186_l3"),
                PathNode("u186_n4", "Kelembutan, Rasa Iba & Dukungan", Color(0xFF4F46E5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u186_l4"),
                PathNode("u186_n5", "Kegembiraan, Komedi & Kabar Bahagia", Color(0xFF4F46E5), NodeIconType.CAP, isCompleted = false, lessonId = "u186_l5"),
                PathNode("u186_n6", "Tekstur Rasa, Anime & Kartu", Color(0xFF4F46E5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u186_l6"),
                PathNode("u186_n7", "Sapaan Santai & Pakaian Harian", Color(0xFF4F46E5), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u186_l7"),
                PathNode("u186_n8", "Kuis Cerita Bab 186", Color(0xFF4F46E5), NodeIconType.BOOK, isCompleted = false, lessonId = "u186_l1"),
                PathNode("u186_n9", "Review & Checkpoint Bab 186", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u186_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u186_l1",
                    title = "Rasa Syukur & Kesan Baik",
                    subtitle = "Kosakata 感激, 感想, 好感",
                    grammarNote = "Latihan percakapan sehari-hari untuk 感激, 感想, 好感.",
                    newWords = listOf(
                        Word("w186_1", "感激", "gǎnjī", "berterima kasih / terharu", "Kosakata", "我非常感激你的帮忙", "Wǒ fēicháng gǎnjī nǐ de bāngmáng", "Saya sangat berterima kasih atas bantuanmu."),
                        Word("w186_2", "感想", "gǎnxiǎng", "kesan / pemikiran", "Kosakata", "大家对这位新同事都有好感", "Dàjiā duì zhè wèi xīn tóngshì dōu yǒu hǎogǎn", "Semua orang punya kesan baik pada rekan baru ini."),
                        Word("w186_3", "好感", "hǎogǎn", "kesan baik / simpati", "Kosakata", "大家对这位新同事都有好感", "Dàjiā duì zhè wèi xīn tóngshì dōu yǒu hǎogǎn", "Semua orang punya kesan baik pada rekan baru ini.")
                    ),
                    exercises = bab186Stage1Part1Exercises,
                    exercisesPart1 = bab186Stage1Part1Exercises,
                    exercisesPart2 = bab186Stage1Part2Exercises
                ),
                Lesson(
                    id = "u186_l2",
                    title = "Gairah, Inti & Kedalaman Makna",
                    subtitle = "Kosakata 激情, 核心, 内涵",
                    grammarNote = "Latihan percakapan sehari-hari untuk 激情, 核心, 内涵.",
                    newWords = listOf(
                        Word("w186_4", "激情", "jīqíng", "gairah / semangat membara", "Kosakata", "他对这份工作充满了激情", "Tā duì zhè fèn gōngzuò chōngmǎn le jīqíng", "Dia penuh gairah terhadap pekerjaan ini."),
                        Word("w186_5", "核心", "héxīn", "inti / pusat", "Kosakata", "这本书的文化内涵非常丰富", "Zhè běn shū de wénhuà nèihán fēicháng fēngfù", "Makna budaya buku ini sangat kaya."),
                        Word("w186_6", "内涵", "nèihán", "makna mendalam / substansi", "Kosakata", "这本书的文化内涵非常丰富", "Zhè běn shū de wénhuà nèihán fēicháng fēngfù", "Makna budaya buku ini sangat kaya.")
                    ),
                    exercises = bab186Stage2Part1Exercises,
                    exercisesPart1 = bab186Stage2Part1Exercises,
                    exercisesPart2 = bab186Stage2Part2Exercises
                ),
                Lesson(
                    id = "u186_l3",
                    title = "Kekaguman, Sikap & Situasi",
                    subtitle = "Kosakata 佩服, 举动, 情形",
                    grammarNote = "Latihan percakapan sehari-hari untuk 佩服, 举动, 情形.",
                    newWords = listOf(
                        Word("w186_7", "佩服", "pèifú", "mengagumi / kagum", "Kosakata", "我真佩服她的耐心和勇气", "Wǒ zhēn pèifú tā de nàixīn hé yǒngqì", "Saya sungguh mengagumi kesabaran dan keberaniannya."),
                        Word("w186_8", "举动", "jǔdòng", "tindakan / gerak-gerik", "Kosakata", "当时的情形比想象中复杂", "Dāngshí de qíngxing bǐ xiǎngxiàng zhōng fùzá", "Situasi saat itu lebih rumit dari bayangan."),
                        Word("w186_9", "情形", "qíngxing", "keadaan / situasi", "Kosakata", "当时的情形比想象中复杂", "Dāngshí de qíngxing bǐ xiǎngxiàng zhōng fùzá", "Situasi saat itu lebih rumit dari bayangan.")
                    ),
                    exercises = bab186Stage3Part1Exercises,
                    exercisesPart1 = bab186Stage3Part1Exercises,
                    exercisesPart2 = bab186Stage3Part2Exercises
                ),
                Lesson(
                    id = "u186_l4",
                    title = "Kelembutan, Rasa Iba & Dukungan",
                    subtitle = "Kosakata 温柔, 心疼, 支撑",
                    grammarNote = "Latihan percakapan sehari-hari untuk 温柔, 心疼, 支撑.",
                    newWords = listOf(
                        Word("w186_10", "温柔", "wēnróu", "lembut / penyayang", "Kosakata", "妈妈说话的声音总是很温柔", "Māma shuōhuà de shēngyīn zǒngshì hěn wēnróu", "Suara ibu saat berbicara selalu sangat lembut."),
                        Word("w186_11", "心疼", "xīnténg", "merasa iba / sayang sekali", "Kosakata", "是家人的鼓励支撑着我", "Shì jiārén de gǔlì zhīchēng zhe wǒ", "Dorongan keluargalah yang menopang saya."),
                        Word("w186_12", "支撑", "zhīchēng", "menopang / bertahan", "Kosakata", "是家人的鼓励支撑着我", "Shì jiārén de gǔlì zhīchēng zhe wǒ", "Dorongan keluargalah yang menopang saya.")
                    ),
                    exercises = bab186Stage4Part1Exercises,
                    exercisesPart1 = bab186Stage4Part1Exercises,
                    exercisesPart2 = bab186Stage4Part2Exercises
                ),
                Lesson(
                    id = "u186_l5",
                    title = "Kegembiraan, Komedi & Kabar Bahagia",
                    subtitle = "Kosakata 痛快, 喜剧, 喜事",
                    grammarNote = "Latihan percakapan sehari-hari untuk 痛快, 喜剧, 喜事.",
                    newWords = listOf(
                        Word("w186_13", "痛快", "tòngkuài", "puas / lega sekali", "Kosakata", "今天和老朋友聊得真痛快", "Jīntiān hé lǎopéngyou liáo de zhēn tòngkuài", "Hari ini mengobrol dengan teman lama sungguh puas."),
                        Word("w186_14", "喜剧", "xǐjù", "komedi", "Kosakata", "听说你们家最近有喜事", "Tīngshuō nǐmen jiā zuìjìn yǒu xǐshì", "Kudengar keluarga kalian baru-baru ini ada kabar bahagia."),
                        Word("w186_15", "喜事", "xǐshì", "kabar bahagia / acara sukacita", "Kosakata", "听说你们家最近有喜事", "Tīngshuō nǐmen jiā zuìjìn yǒu xǐshì", "Kudengar keluarga kalian baru-baru ini ada kabar bahagia.")
                    ),
                    exercises = bab186Stage5Part1Exercises,
                    exercisesPart1 = bab186Stage5Part1Exercises,
                    exercisesPart2 = bab186Stage5Part2Exercises
                ),
                Lesson(
                    id = "u186_l6",
                    title = "Tekstur Rasa, Anime & Kartu",
                    subtitle = "Kosakata 口感, 动漫, 卡片",
                    grammarNote = "Latihan percakapan sehari-hari untuk 口感, 动漫, 卡片.",
                    newWords = listOf(
                        Word("w186_16", "口感", "kǒugǎn", "tekstur rasa di mulut", "Kosakata", "这家店的蛋糕口感很细腻", "Zhè jiā diàn de dàngāo kǒugǎn hěn xìnì", "Tekstur kue toko ini sangat lembut."),
                        Word("w186_17", "动漫", "dòngmàn", "anime / komik animasi", "Kosakata", "我在卡片上写了祝福的话", "Wǒ zài kǎpiàn shàng xiě le zhùfú de huà", "Saya menulis kata-kata ucapan selamat di kartu."),
                        Word("w186_18", "卡片", "kǎpiàn", "kartu", "Kosakata", "我在卡片上写了祝福的话", "Wǒ zài kǎpiàn shàng xiě le zhùfú de huà", "Saya menulis kata-kata ucapan selamat di kartu.")
                    ),
                    exercises = bab186Stage6Part1Exercises,
                    exercisesPart1 = bab186Stage6Part1Exercises,
                    exercisesPart2 = bab186Stage6Part2Exercises
                ),
                Lesson(
                    id = "u186_l7",
                    title = "Sapaan Santai & Pakaian Harian",
                    subtitle = "Kosakata 嘿, 背心",
                    grammarNote = "Latihan percakapan sehari-hari untuk 嘿, 背心.",
                    newWords = listOf(
                        Word("w186_19", "嘿", "hēi", "hei (seruan sapaan)", "Kosakata", "嘿你今天怎么来得这么早", "Hēi nǐ jīntiān zěnme lái de zhème zǎo", "Hei kenapa hari ini kamu datang sepagi ini?"),
                        Word("w186_20", "背心", "bèixīn", "rompi / kaus tanpa lengan", "Kosakata", "嘿别忘了带你的卡片", "Hēi bié wàng le dài nǐ de kǎpiàn", "Hei jangan lupa membawa kartumu.")
                    ),
                    exercises = bab186Stage7Part1Exercises,
                    exercisesPart1 = bab186Stage7Part1Exercises,
                    exercisesPart2 = bab186Stage7Part2Exercises
                )
            )
        ),
        // BAB 187: Keberanian, Keteguhan Tekad & Daya Juang
        UnitCourse(
            id = "unit_187",
            unitNumber = 187,
            title = "Keberanian, Keteguhan Tekad & Daya Juang",
            subtitle = "Kegigihan, keberanian menghadapi rintangan, tekad baja, dan ketabahan tingkat HSK 6",
            bannerTitle = "Keteguhan Tekad",
            emoji = "🔥",
            level = "Level 187 (HSK 6)",
            story = stories.getOrElse(186) { stories.first() },
            nodes = listOf(
                PathNode("u187_n1", "Tekad Teguh & Berani Melangkah", Color(0xFFDC2626), NodeIconType.CAP, isCompleted = false, lessonId = "u187_l1"),
                PathNode("u187_n2", "Kegigihan, Kekuatan & Esensi", Color(0xFFDC2626), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u187_l2"),
                PathNode("u187_n3", "Memaksa, Terpaksa & Rasa Terzalimi", Color(0xFFDC2626), NodeIconType.CAP, isCompleted = false, lessonId = "u187_l3"),
                PathNode("u187_n4", "Peduli, Hambatan & Tanpa Peduli Risiko", Color(0xFFDC2626), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u187_l4"),
                PathNode("u187_n5", "Larangan & Ketentuan Tegas", Color(0xFFDC2626), NodeIconType.CAP, isCompleted = false, lessonId = "u187_l5"),
                PathNode("u187_n6", "Belum Pernah, Tanpa Henti & Tidak Jadi", Color(0xFFDC2626), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u187_l6"),
                PathNode("u187_n7", "Sama Sekali Tidak & Sangat", Color(0xFFDC2626), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u187_l7"),
                PathNode("u187_n8", "Kuis Cerita Bab 187", Color(0xFFDC2626), NodeIconType.BOOK, isCompleted = false, lessonId = "u187_l1"),
                PathNode("u187_n9", "Review & Checkpoint Bab 187", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u187_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u187_l1",
                    title = "Tekad Teguh & Berani Melangkah",
                    subtitle = "Kosakata 坚定, 坚决, 勇于",
                    grammarNote = "Latihan percakapan sehari-hari untuk 坚定, 坚决, 勇于.",
                    newWords = listOf(
                        Word("w187_1", "坚定", "jiāndìng", "teguh / mantap", "Kosakata", "她坚定地选择了自己的梦想", "Tā jiāndìng de xuǎnzé le zìjǐ de mèngxiǎng", "Dia dengan teguh memilih mimpinya sendiri."),
                        Word("w187_2", "坚决", "jiānjué", "tegas / bulat tekad", "Kosakata", "要勇于承认自己的错误", "Yào yǒngyú chéngrèn zìjǐ de cuòwù", "Harus berani mengakui kesalahan sendiri."),
                        Word("w187_3", "勇于", "yǒngyú", "berani untuk", "Kosakata", "要勇于承认自己的错误", "Yào yǒngyú chéngrèn zìjǐ de cuòwù", "Harus berani mengakui kesalahan sendiri.")
                    ),
                    exercises = bab187Stage1Part1Exercises,
                    exercisesPart1 = bab187Stage1Part1Exercises,
                    exercisesPart2 = bab187Stage1Part2Exercises
                ),
                Lesson(
                    id = "u187_l2",
                    title = "Kegigihan, Kekuatan & Esensi",
                    subtitle = "Kosakata 顽强, 强壮, 实质",
                    grammarNote = "Latihan percakapan sehari-hari untuk 顽强, 强壮, 实质.",
                    newWords = listOf(
                        Word("w187_4", "顽强", "wánqiáng", "gigih / pantang menyerah", "Kosakata", "运动员展现了顽强的拼搏精神", "Yùndòngyuán zhǎnxiàn le wánqiáng de pīnbó jīngshén", "Atlet itu menunjukkan semangat juang yang gigih."),
                        Word("w187_5", "强壮", "qiángzhuàng", "kuat / kekar", "Kosakata", "我们要看清问题的实质", "Wǒmen yào kànqīng wèntí de shízhì", "Kita harus melihat hakikat masalah dengan jelas."),
                        Word("w187_6", "实质", "shízhì", "hakikat / substansi", "Kosakata", "我们要看清问题的实质", "Wǒmen yào kànqīng wèntí de shízhì", "Kita harus melihat hakikat masalah dengan jelas.")
                    ),
                    exercises = bab187Stage2Part1Exercises,
                    exercisesPart1 = bab187Stage2Part1Exercises,
                    exercisesPart2 = bab187Stage2Part2Exercises
                ),
                Lesson(
                    id = "u187_l3",
                    title = "Memaksa, Terpaksa & Rasa Terzalimi",
                    subtitle = "Kosakata 强迫, 勉强, 委屈",
                    grammarNote = "Latihan percakapan sehari-hari untuk 强迫, 勉强, 委屈.",
                    newWords = listOf(
                        Word("w187_7", "强迫", "qiǎngpò", "memaksa", "Kosakata", "别强迫孩子学不喜欢的课", "Bié qiǎngpò háizi xué bù xǐhuan de kè", "Jangan paksa anak belajar pelajaran yang tidak disukai."),
                        Word("w187_8", "勉强", "miǎnqiǎng", "terpaksa / pas-pasan", "Kosakata", "受了委屈可以跟我说说", "Shòu le wěiqu kěyǐ gēn wǒ shuōshuo", "Kalau merasa terzalimi kamu boleh cerita padaku."),
                        Word("w187_9", "委屈", "wěiqu", "merasa terzalimi / tidak adil", "Kosakata", "受了委屈可以跟我说说", "Shòu le wěiqu kěyǐ gēn wǒ shuōshuo", "Kalau merasa terzalimi kamu boleh cerita padaku.")
                    ),
                    exercises = bab187Stage3Part1Exercises,
                    exercisesPart1 = bab187Stage3Part1Exercises,
                    exercisesPart2 = bab187Stage3Part2Exercises
                ),
                Lesson(
                    id = "u187_l4",
                    title = "Peduli, Hambatan & Tanpa Peduli Risiko",
                    subtitle = "Kosakata 在意, 阻碍, 不顾",
                    grammarNote = "Latihan percakapan sehari-hari untuk 在意, 阻碍, 不顾.",
                    newWords = listOf(
                        Word("w187_10", "在意", "zàiyì", "peduli / memikirkan", "Kosakata", "不用太在意别人的看法", "Búyòng tài zàiyì biérén de kànfǎ", "Tidak perlu terlalu memikirkan pandangan orang lain."),
                        Word("w187_11", "阻碍", "zǔ’ài", "menghambat / rintangan", "Kosakata", "消防员不顾危险冲进了火场", "Xiāofángyuán búgù wēixiǎn chōng jìn le huǒchǎng", "Pemadam kebakaran menerjang bahaya masuk ke lokasi api."),
                        Word("w187_12", "不顾", "búgù", "tidak memedulikan / menerjang", "Kosakata", "消防员不顾危险冲进了火场", "Xiāofángyuán búgù wēixiǎn chōng jìn le huǒchǎng", "Pemadam kebakaran menerjang bahaya masuk ke lokasi api.")
                    ),
                    exercises = bab187Stage4Part1Exercises,
                    exercisesPart1 = bab187Stage4Part1Exercises,
                    exercisesPart2 = bab187Stage4Part2Exercises
                ),
                Lesson(
                    id = "u187_l5",
                    title = "Larangan & Ketentuan Tegas",
                    subtitle = "Kosakata 不得, 不许, 不宜",
                    grammarNote = "Latihan percakapan sehari-hari untuk 不得, 不许, 不宜.",
                    newWords = listOf(
                        Word("w187_13", "不得", "bùdé", "tidak boleh / dilarang", "Kosakata", "图书馆内不得大声喧哗", "Túshūguǎn nèi bùdé dàshēng xuānhuá", "Di dalam perpustakaan dilarang berbicara keras."),
                        Word("w187_14", "不许", "bùxǔ", "tidak diizinkan / dilarang", "Kosakata", "饭后不宜马上剧烈运动", "Fàn hòu bùyí mǎshàng jùliè yùndòng", "Setelah makan sebaiknya tidak langsung berolahraga berat."),
                        Word("w187_15", "不宜", "bùyí", "tidak cocok / sebaiknya tidak", "Kosakata", "饭后不宜马上剧烈运动", "Fàn hòu bùyí mǎshàng jùliè yùndòng", "Setelah makan sebaiknya tidak langsung berolahraga berat.")
                    ),
                    exercises = bab187Stage5Part1Exercises,
                    exercisesPart1 = bab187Stage5Part1Exercises,
                    exercisesPart2 = bab187Stage5Part2Exercises
                ),
                Lesson(
                    id = "u187_l6",
                    title = "Belum Pernah, Tanpa Henti & Tidak Jadi",
                    subtitle = "Kosakata 不曾, 不已, 不成",
                    grammarNote = "Latihan percakapan sehari-hari untuk 不曾, 不已, 不成.",
                    newWords = listOf(
                        Word("w187_16", "不曾", "bùcéng", "belum pernah", "Kosakata", "我从来不曾忘记过那次约定", "Wǒ cónglái bùcéng wàngjì guo nà cì yuēdìng", "Saya tidak pernah melupakan janji waktu itu."),
                        Word("w187_17", "不已", "bùyǐ", "tiada henti / amat sangat", "Kosakata", "这件事看来是办不成了", "Zhè jiàn shì kànlái shì bàn bùchéng le", "Urusan ini tampaknya tidak akan berhasil dilakukan."),
                        Word("w187_18", "不成", "bùchéng", "tidak berhasil / masa sih", "Kosakata", "这件事看来是办不成了", "Zhè jiàn shì kànlái shì bàn bùchéng le", "Urusan ini tampaknya tidak akan berhasil dilakukan.")
                    ),
                    exercises = bab187Stage6Part1Exercises,
                    exercisesPart1 = bab187Stage6Part1Exercises,
                    exercisesPart2 = bab187Stage6Part2Exercises
                ),
                Lesson(
                    id = "u187_l7",
                    title = "Sama Sekali Tidak & Sangat",
                    subtitle = "Kosakata 毫不, 好不",
                    grammarNote = "Latihan percakapan sehari-hari untuk 毫不, 好不.",
                    newWords = listOf(
                        Word("w187_19", "毫不", "háobù", "sama sekali tidak", "Kosakata", "她毫不犹豫地答应了请求", "Tā háobù yóuyù de dāying le qǐngqiú", "Dia menyetujui permintaan itu tanpa ragu sedikit pun."),
                        Word("w187_20", "好不", "hǎobù", "sangat / alangkah", "Kosakata", "面对挑战他毫不退缩", "Miànduì tiǎozhàn tā háobù tuìsuō", "Menghadapi tantangan dia sama sekali tidak mundur.")
                    ),
                    exercises = bab187Stage7Part1Exercises,
                    exercisesPart1 = bab187Stage7Part1Exercises,
                    exercisesPart2 = bab187Stage7Part2Exercises
                )
            )
        ),
        // BAB 188: Keraguan, Kecemasan, Trauma & Beban Mental
        UnitCourse(
            id = "unit_188",
            unitNumber = 188,
            title = "Keraguan, Kecemasan, Trauma & Beban Mental",
            subtitle = "Kebingungan, kecemasan berat, ketakutan, putus asa, dan cara meredakan stres tingkat HSK 6",
            bannerTitle = "Beban Mental",
            emoji = "🌧️",
            level = "Level 188 (HSK 6)",
            story = stories.getOrElse(187) { stories.first() },
            nodes = listOf(
                PathNode("u188_n1", "Cemas, Khawatir & Galau", Color(0xFF0369A1), NodeIconType.CAP, isCompleted = false, lessonId = "u188_l1"),
                PathNode("u188_n2", "Kesepian & Sendiri", Color(0xFF0369A1), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u188_l2"),
                PathNode("u188_n3", "Patah Semangat, Putus Asa & Takut", Color(0xFF0369A1), NodeIconType.CAP, isCompleted = false, lessonId = "u188_l3"),
                PathNode("u188_n4", "Terganggu, Ragu & Membosankan", Color(0xFF0369A1), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u188_l4"),
                PathNode("u188_n5", "Kehilangan, Fokus & Mengurangi Stres", Color(0xFF0369A1), NodeIconType.CAP, isCompleted = false, lessonId = "u188_l5"),
                PathNode("u188_n6", "Tekanan Darah, Memampatkan & Memandang", Color(0xFF0369A1), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u188_l6"),
                PathNode("u188_n7", "Pakaian Dalam & Menusuk / Mengikat", Color(0xFF0369A1), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u188_l7"),
                PathNode("u188_n8", "Kuis Cerita Bab 188", Color(0xFF0369A1), NodeIconType.BOOK, isCompleted = false, lessonId = "u188_l1"),
                PathNode("u188_n9", "Review & Checkpoint Bab 188", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u188_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u188_l1",
                    title = "Cemas, Khawatir & Galau",
                    subtitle = "Kosakata 担忧, 焦虑, 发愁",
                    grammarNote = "Latihan percakapan sehari-hari untuk 担忧, 焦虑, 发愁.",
                    newWords = listOf(
                        Word("w188_1", "担忧", "dānyōu", "khawatir / cemas", "Kosakata", "父母总是担忧孩子的安全", "Fùmǔ zǒngshì dānyōu háizi de ānquán", "Orang tua selalu mengkhawatirkan keselamatan anak."),
                        Word("w188_2", "焦虑", "jiāolǜ", "gelisah / cemas berat", "Kosakata", "他正为找工作的事发愁", "Tā zhèng wèi zhǎo gōngzuò de shì fāchóu", "Dia sedang pusing memikirkan urusan mencari kerja."),
                        Word("w188_3", "发愁", "fāchóu", "pusing memikirkan / resah", "Kosakata", "他正为找工作的事发愁", "Tā zhèng wèi zhǎo gōngzuò de shì fāchóu", "Dia sedang pusing memikirkan urusan mencari kerja.")
                    ),
                    exercises = bab188Stage1Part1Exercises,
                    exercisesPart1 = bab188Stage1Part1Exercises,
                    exercisesPart2 = bab188Stage1Part2Exercises
                ),
                Lesson(
                    id = "u188_l2",
                    title = "Kesepian & Sendiri",
                    subtitle = "Kosakata 孤独, 寂寞, 愁",
                    grammarNote = "Latihan percakapan sehari-hari untuk 孤独, 寂寞, 愁.",
                    newWords = listOf(
                        Word("w188_4", "孤独", "gūdú", "kesepian / sendiri", "Kosakata", "独居的老人常常感到孤独", "Dújū de lǎorén chángcháng gǎndào gūdú", "Lansia yang tinggal sendiri sering merasa kesepian."),
                        Word("w188_5", "寂寞", "jìmò", "sepi / sunyi", "Kosakata", "别愁了办法总比困难多", "Bié chóu le bànfǎ zǒng bǐ kùnnan duō", "Jangan risau, jalan keluar selalu lebih banyak dari masalah."),
                        Word("w188_6", "愁", "chóu", "sedih / risau", "Kosakata", "别愁了办法总比困难多", "Bié chóu le bànfǎ zǒng bǐ kùnnan duō", "Jangan risau, jalan keluar selalu lebih banyak dari masalah.")
                    ),
                    exercises = bab188Stage2Part1Exercises,
                    exercisesPart1 = bab188Stage2Part1Exercises,
                    exercisesPart2 = bab188Stage2Part2Exercises
                ),
                Lesson(
                    id = "u188_l3",
                    title = "Patah Semangat, Putus Asa & Takut",
                    subtitle = "Kosakata 灰心, 绝望, 恐惧",
                    grammarNote = "Latihan percakapan sehari-hari untuk 灰心, 绝望, 恐惧.",
                    newWords = listOf(
                        Word("w188_7", "灰心", "huīxīn", "patah semangat / berkecil hati", "Kosakata", "失败一次千万别灰心", "Shībài yí cì qiānwàn bié huīxīn", "Gagal sekali jangan sampai patah semangat."),
                        Word("w188_8", "绝望", "juéwàng", "putus asa", "Kosakata", "她努力克服对黑暗的恐惧", "Tā nǔlì kèfú duì hēi’àn de kǒngjù", "Dia berusaha mengatasi ketakutannya pada gelap."),
                        Word("w188_9", "恐惧", "kǒngjù", "ketakutan / rasa takut", "Kosakata", "她努力克服对黑暗的恐惧", "Tā nǔlì kèfú duì hēi’àn de kǒngjù", "Dia berusaha mengatasi ketakutannya pada gelap.")
                    ),
                    exercises = bab188Stage3Part1Exercises,
                    exercisesPart1 = bab188Stage3Part1Exercises,
                    exercisesPart2 = bab188Stage3Part2Exercises
                ),
                Lesson(
                    id = "u188_l4",
                    title = "Terganggu, Ragu & Membosankan",
                    subtitle = "Kosakata 困扰, 疑惑, 枯燥",
                    grammarNote = "Latihan percakapan sehari-hari untuk 困扰, 疑惑, 枯燥.",
                    newWords = listOf(
                        Word("w188_10", "困扰", "kùnrǎo", "mengganggu / membebani", "Kosakata", "失眠问题已经困扰他很久了", "Shīmián wèntí yǐjīng kùnrǎo tā hěn jiǔ le", "Masalah insomnia sudah lama mengganggunya."),
                        Word("w188_11", "疑惑", "yíhuò", "ragu / bingung", "Kosakata", "这份重复的工作有点枯燥", "Zhè fèn chóngfù de gōngzuò yǒudiǎn kūzào", "Pekerjaan berulang ini agak membosankan."),
                        Word("w188_12", "枯燥", "kūzào", "membosankan / kering", "Kosakata", "这份重复的工作有点枯燥", "Zhè fèn chóngfù de gōngzuò yǒudiǎn kūzào", "Pekerjaan berulang ini agak membosankan.")
                    ),
                    exercises = bab188Stage4Part1Exercises,
                    exercisesPart1 = bab188Stage4Part1Exercises,
                    exercisesPart2 = bab188Stage4Part2Exercises
                ),
                Lesson(
                    id = "u188_l5",
                    title = "Kehilangan, Fokus & Mengurangi Stres",
                    subtitle = "Kosakata 丧失, 焦点, 减压",
                    grammarNote = "Latihan percakapan sehari-hari untuk 丧失, 焦点, 减压.",
                    newWords = listOf(
                        Word("w188_13", "丧失", "sàngshī", "kehilangan", "Kosakata", "不能因为挫折就丧失信心", "Bùnéng yīnwèi cuòzhé jiù sàngshī xìnxīn", "Jangan kehilangan percaya diri hanya karena rintangan."),
                        Word("w188_14", "焦点", "jiāodiǎn", "fokus / pusat perhatian", "Kosakata", "听轻音乐是很好的减压方式", "Tīng qīngyīnyuè shì hěn hǎo de jiǎnyā fāngshì", "Mendengarkan musik ringan adalah cara bagus mengurangi stres."),
                        Word("w188_15", "减压", "jiǎnyā", "mengurangi stres", "Kosakata", "听轻音乐是很好的减压方式", "Tīng qīngyīnyuè shì hěn hǎo de jiǎnyā fāngshì", "Mendengarkan musik ringan adalah cara bagus mengurangi stres.")
                    ),
                    exercises = bab188Stage5Part1Exercises,
                    exercisesPart1 = bab188Stage5Part1Exercises,
                    exercisesPart2 = bab188Stage5Part2Exercises
                ),
                Lesson(
                    id = "u188_l6",
                    title = "Tekanan Darah, Memampatkan & Memandang",
                    subtitle = "Kosakata 血压, 压缩, 望",
                    grammarNote = "Latihan percakapan sehari-hari untuk 血压, 压缩, 望.",
                    newWords = listOf(
                        Word("w188_16", "血压", "xuèyā", "tekanan darah", "Kosakata", "爷爷每天早上都会量血压", "Yéye měitiān zǎoshang dōu huì liáng xuèyā", "Kakek setiap pagi selalu mengukur tekanan darah."),
                        Word("w188_17", "压缩", "yāsuō", "memampatkan / memangkas", "Kosakata", "她站在窗边望着远方", "Tā zhàn zài chuāng biān wàng zhe yuǎnfāng", "Dia berdiri di tepi jendela memandang kejauhan."),
                        Word("w188_18", "望", "wàng", "memandang jauh / berharap", "Kosakata", "她站在窗边望着远方", "Tā zhàn zài chuāng biān wàng zhe yuǎnfāng", "Dia berdiri di tepi jendela memandang kejauhan.")
                    ),
                    exercises = bab188Stage6Part1Exercises,
                    exercisesPart1 = bab188Stage6Part1Exercises,
                    exercisesPart2 = bab188Stage6Part2Exercises
                ),
                Lesson(
                    id = "u188_l7",
                    title = "Pakaian Dalam & Menusuk / Mengikat",
                    subtitle = "Kosakata 内衣, 扎",
                    grammarNote = "Latihan percakapan sehari-hari untuk 内衣, 扎.",
                    newWords = listOf(
                        Word("w188_19", "内衣", "nèiyī", "pakaian dalam", "Kosakata", "纯棉的内衣穿起来更透气", "Chúnmián de nèiyī chuān qǐlái gèng tòuqì", "Pakaian dalam katun murni lebih sejuk dipakai."),
                        Word("w188_20", "扎", "zhā", "menusuk / mengikat (rambut)", "Kosakata", "姐姐喜欢把长发扎起来", "Jiějie xǐhuan bǎ chángfà zhā qǐlái", "Kakak perempuan suka mengikat rambut panjangnya.")
                    ),
                    exercises = bab188Stage7Part1Exercises,
                    exercisesPart1 = bab188Stage7Part1Exercises,
                    exercisesPart2 = bab188Stage7Part2Exercises
                )
            )
        ),
        // BAB 189: Kesombongan, Ego, Prasangka & Sikap Kritis
        UnitCourse(
            id = "unit_189",
            unitNumber = 189,
            title = "Kesombongan, Ego, Prasangka & Sikap Kritis",
            subtitle = "Refleksi diri, kerendahan hati, privasi, estetika, dan sikap kritis tingkat HSK 6",
            bannerTitle = "Refleksi & Sikap",
            emoji = "🪞",
            level = "Level 189 (HSK 6)",
            story = stories.getOrElse(188) { stories.first() },
            nodes = listOf(
                PathNode("u189_n1", "Refleksi, Rendah Hati & Memuji", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u189_l1"),
                PathNode("u189_n2", "Privasi, Sukarela & Hanya Memikirkan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u189_l2"),
                PathNode("u189_n3", "Estetika, Narasi & Tampak Seperti", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u189_l3"),
                PathNode("u189_n4", "Langka, Pertemuan & Menguasai", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u189_l4"),
                PathNode("u189_n5", "Mendesak, Menunda & Longgar", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u189_l5"),
                PathNode("u189_n6", "Penglihatan, Rabun Jauh & Organ Hati", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u189_l6"),
                PathNode("u189_n7", "Cabai & Air Keran", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u189_l7"),
                PathNode("u189_n8", "Kuis Cerita Bab 189", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u189_l1"),
                PathNode("u189_n9", "Review & Checkpoint Bab 189", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u189_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u189_l1",
                    title = "Refleksi, Rendah Hati & Memuji",
                    subtitle = "Kosakata 反思, 谦虚, 夸",
                    grammarNote = "Latihan percakapan sehari-hari untuk 反思, 谦虚, 夸.",
                    newWords = listOf(
                        Word("w189_1", "反思", "fǎnsī", "merefleksikan diri", "Kosakata", "遇到问题要先反思自己", "Yùdào wèntí yào xiān fǎnsī zìjǐ", "Menghadapi masalah harus refleksi diri dulu."),
                        Word("w189_2", "谦虚", "qiānxū", "rendah hati", "Kosakata", "老师夸她的作文写得很生动", "Lǎoshī kuā tā de zuòwén xiě de hěn shēngdòng", "Guru memuji karangannya ditulis dengan sangat hidup."),
                        Word("w189_3", "夸", "kuā", "memuji", "Kosakata", "老师夸她的作文写得很生动", "Lǎoshī kuā tā de zuòwén xiě de hěn shēngdòng", "Guru memuji karangannya ditulis dengan sangat hidup.")
                    ),
                    exercises = bab189Stage1Part1Exercises,
                    exercisesPart1 = bab189Stage1Part1Exercises,
                    exercisesPart2 = bab189Stage1Part2Exercises
                ),
                Lesson(
                    id = "u189_l2",
                    title = "Privasi, Sukarela & Hanya Memikirkan",
                    subtitle = "Kosakata 隐私, 自愿, 只顾",
                    grammarNote = "Latihan percakapan sehari-hari untuk 隐私, 自愿, 只顾.",
                    newWords = listOf(
                        Word("w189_4", "隐私", "yǐnsī", "privasi", "Kosakata", "我们应该尊重别人的隐私", "Wǒmen yīnggāi zūnzhòng biérén de yǐnsī", "Kita harus menghormati privasi orang lain."),
                        Word("w189_5", "自愿", "zìyuàn", "sukarela", "Kosakata", "不能只顾自己不顾别人", "Bùnéng zhǐgù zìjǐ bú gù biérén", "Tidak boleh hanya memikirkan diri sendiri tanpa peduli orang lain."),
                        Word("w189_6", "只顾", "zhǐgù", "hanya memedulikan / asyik sendiri", "Kosakata", "不能只顾自己不顾别人", "Bùnéng zhǐgù zìjǐ bú gù biérén", "Tidak boleh hanya memikirkan diri sendiri tanpa peduli orang lain.")
                    ),
                    exercises = bab189Stage2Part1Exercises,
                    exercisesPart1 = bab189Stage2Part1Exercises,
                    exercisesPart2 = bab189Stage2Part2Exercises
                ),
                Lesson(
                    id = "u189_l3",
                    title = "Estetika, Narasi & Tampak Seperti",
                    subtitle = "Kosakata 审美, 叙述, 看似",
                    grammarNote = "Latihan percakapan sehari-hari untuk 审美, 叙述, 看似.",
                    newWords = listOf(
                        Word("w189_7", "审美", "shěnměi", "estetika / selera keindahan", "Kosakata", "每个人的审美标准都不一样", "Měige rén de shěnměi biāozhǔn dōu bù yíyàng", "Standar estetika setiap orang berbeda-beda."),
                        Word("w189_8", "叙述", "xùshù", "menceritakan / memaparkan", "Kosakata", "这道题看似简单其实很难", "Zhè dào tí kànsì jiǎndān qíshí hěn nán", "Soal ini tampaknya mudah padahal sangat sulit."),
                        Word("w189_9", "看似", "kànsì", "tampaknya / kelihatannya", "Kosakata", "这道题看似简单其实很难", "Zhè dào tí kànsì jiǎndān qíshí hěn nán", "Soal ini tampaknya mudah padahal sangat sulit.")
                    ),
                    exercises = bab189Stage3Part1Exercises,
                    exercisesPart1 = bab189Stage3Part1Exercises,
                    exercisesPart2 = bab189Stage3Part2Exercises
                ),
                Lesson(
                    id = "u189_l4",
                    title = "Langka, Pertemuan & Menguasai",
                    subtitle = "Kosakata 罕见, 会见, 占有",
                    grammarNote = "Latihan percakapan sehari-hari untuk 罕见, 会见, 占有.",
                    newWords = listOf(
                        Word("w189_10", "罕见", "hǎnjiàn", "langka / jarang terjadi", "Kosakata", "今年冬天的这场大雪非常罕见", "Jīnnián dōngtiān de zhè chǎng dàxuě fēicháng hǎnjiàn", "Salju lebat musim dingin tahun ini sangat langka."),
                        Word("w189_11", "会见", "huìjiàn", "bertemu resmi / menemui", "Kosakata", "这家公司占有很大的市场份额", "Zhè jiā gōngsī zhànyǒu hěn dà de shìchǎng fèn’é", "Perusahaan ini menguasai pangsa pasar yang sangat besar."),
                        Word("w189_12", "占有", "zhànyǒu", "memiliki / menguasai", "Kosakata", "这家公司占有很大的市场份额", "Zhè jiā gōngsī zhànyǒu hěn dà de shìchǎng fèn’é", "Perusahaan ini menguasai pangsa pasar yang sangat besar.")
                    ),
                    exercises = bab189Stage4Part1Exercises,
                    exercisesPart1 = bab189Stage4Part1Exercises,
                    exercisesPart2 = bab189Stage4Part2Exercises
                ),
                Lesson(
                    id = "u189_l5",
                    title = "Mendesak, Menunda & Longgar",
                    subtitle = "Kosakata 逼, 拖, 松",
                    grammarNote = "Latihan percakapan sehari-hari untuk 逼, 拖, 松.",
                    newWords = listOf(
                        Word("w189_13", "逼", "bī", "mendesak / memaksa", "Kosakata", "别把自己逼得太紧了", "Bié bǎ zìjǐ bī de tài jǐn le", "Jangan menekan dirimu sendiri terlalu keras."),
                        Word("w189_14", "拖", "tuō", "menunda / menyeret", "Kosakata", "鞋带松了快系好吧", "Xiédài sōng le kuài jì hǎo ba", "Tali sepatu longgar, cepat ikat dengan baik."),
                        Word("w189_15", "松", "sōng", "longgar / santai", "Kosakata", "鞋带松了快系好吧", "Xiédài sōng le kuài jì hǎo ba", "Tali sepatu longgar, cepat ikat dengan baik.")
                    ),
                    exercises = bab189Stage5Part1Exercises,
                    exercisesPart1 = bab189Stage5Part1Exercises,
                    exercisesPart2 = bab189Stage5Part2Exercises
                ),
                Lesson(
                    id = "u189_l6",
                    title = "Penglihatan, Rabun Jauh & Organ Hati",
                    subtitle = "Kosakata 视力, 近视, 肝",
                    grammarNote = "Latihan percakapan sehari-hari untuk 视力, 近视, 肝.",
                    newWords = listOf(
                        Word("w189_16", "视力", "shìlì", "daya penglihatan", "Kosakata", "少看手机可以保护视力", "Shǎo kàn shǒujī kěyǐ bǎohù shìlì", "Kurangi melihat ponsel bisa melindungi penglihatan."),
                        Word("w189_17", "近视", "jìnshì", "rabun jauh / minus", "Kosakata", "经常熬夜对肝非常不好", "Jīngcháng áoyè duì gān fēicháng bù hǎo", "Sering begadang sangat tidak baik untuk organ hati."),
                        Word("w189_18", "肝", "gān", "hati (organ tubuh)", "Kosakata", "经常熬夜对肝非常不好", "Jīngcháng áoyè duì gān fēicháng bù hǎo", "Sering begadang sangat tidak baik untuk organ hati.")
                    ),
                    exercises = bab189Stage6Part1Exercises,
                    exercisesPart1 = bab189Stage6Part1Exercises,
                    exercisesPart2 = bab189Stage6Part2Exercises
                ),
                Lesson(
                    id = "u189_l7",
                    title = "Cabai & Air Keran",
                    subtitle = "Kosakata 辣椒, 自来水",
                    grammarNote = "Latihan percakapan sehari-hari untuk 辣椒, 自来水.",
                    newWords = listOf(
                        Word("w189_19", "辣椒", "làjiāo", "cabai", "Kosakata", "这道菜放了太多辣椒", "Zhè dào cài fàng le tài duō làjiāo", "Masakan ini diberi terlalu banyak cabai."),
                        Word("w189_20", "自来水", "zìláishuǐ", "air keran / air ledeng", "Kosakata", "我吃不了太辣的辣椒", "Wǒ chī bù liǎo tài là de làjiāo", "Saya tidak tahan makan cabai yang terlalu pedas.")
                    ),
                    exercises = bab189Stage7Part1Exercises,
                    exercisesPart1 = bab189Stage7Part1Exercises,
                    exercisesPart2 = bab189Stage7Part2Exercises
                )
            )
        ),
        // BAB 190: Kebajikan, Ketulusan, Pengorbanan & Nurani
        UnitCourse(
            id = "unit_190",
            unitNumber = 190,
            title = "Kebajikan, Ketulusan, Pengorbanan & Nurani",
            subtitle = "Ketulusan, kemurahan hati, pengorbanan, hati nurani, dan kebajikan tingkat HSK 6",
            bannerTitle = "Kebajikan & Nurani",
            emoji = "🌟",
            level = "Level 190 (HSK 6)",
            story = stories.getOrElse(189) { stories.first() },
            nodes = listOf(
                PathNode("u190_n1", "Moral, Pengabdian & Mulia", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u190_l1"),
                PathNode("u190_n2", "Murni, Polos & Tulus", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u190_l2"),
                PathNode("u190_n3", "Dermawan, Mengagumi & Piawai", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u190_l3"),
                PathNode("u190_n4", "Kesayangan, Terpikat & Segera Tiba", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u190_l4"),
                PathNode("u190_n5", "Tak Ragu, Sama Sekali Tidak & Masa Bodoh", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u190_l5"),
                PathNode("u190_n6", "Menutup, Bengkak & Tepat Sasaran", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u190_l6"),
                PathNode("u190_n7", "Faks & Kolom / Pagar", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u190_l7"),
                PathNode("u190_n8", "Kuis Cerita Bab 190", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u190_l1"),
                PathNode("u190_n9", "Review & Checkpoint Bab 190", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u190_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u190_l1",
                    title = "Moral, Pengabdian & Mulia",
                    subtitle = "Kosakata 道德, 奉献, 高尚",
                    grammarNote = "Latihan percakapan sehari-hari untuk 道德, 奉献, 高尚.",
                    newWords = listOf(
                        Word("w190_1", "道德", "dàodé", "moral / etika", "Kosakata", "诚实守信是基本的社会道德", "Chéngshí shǒuxìn shì jīběn de shèhuì dàodé", "Jujur dan menepati janji adalah moral sosial dasar."),
                        Word("w190_2", "奉献", "fèngxiàn", "mengabdi / berkorban tulus", "Kosakata", "他的品德非常高尚", "Tā de pǐndé fēicháng gāoshàng", "Budi pekertinya sangat mulia."),
                        Word("w190_3", "高尚", "gāoshàng", "mulia / luhur", "Kosakata", "他的品德非常高尚", "Tā de pǐndé fēicháng gāoshàng", "Budi pekertinya sangat mulia.")
                    ),
                    exercises = bab190Stage1Part1Exercises,
                    exercisesPart1 = bab190Stage1Part1Exercises,
                    exercisesPart2 = bab190Stage1Part2Exercises
                ),
                Lesson(
                    id = "u190_l2",
                    title = "Murni, Polos & Tulus",
                    subtitle = "Kosakata 纯, 单纯, 天真",
                    grammarNote = "Latihan percakapan sehari-hari untuk 纯, 单纯, 天真.",
                    newWords = listOf(
                        Word("w190_4", "纯", "chún", "murni / asli", "Kosakata", "这瓶蜂蜜味道很纯", "Zhè píng fēngmì wèidào hěn chún", "Rasa madu botol ini sangat murni."),
                        Word("w190_5", "单纯", "dānchún", "polos / sederhana", "Kosakata", "孩子们的笑容多么天真", "Háizi men de xiàoróng duōme tiānzhēn", "Senyuman anak-anak betapa polosnya."),
                        Word("w190_6", "天真", "tiānzhēn", "polos / lugu", "Kosakata", "孩子们的笑容多么天真", "Háizi men de xiàoróng duōme tiānzhēn", "Senyuman anak-anak betapa polosnya.")
                    ),
                    exercises = bab190Stage2Part1Exercises,
                    exercisesPart1 = bab190Stage2Part1Exercises,
                    exercisesPart2 = bab190Stage2Part2Exercises
                ),
                Lesson(
                    id = "u190_l3",
                    title = "Dermawan, Mengagumi & Piawai",
                    subtitle = "Kosakata 大方, 崇拜, 高超",
                    grammarNote = "Latihan percakapan sehari-hari untuk 大方, 崇拜, 高超.",
                    newWords = listOf(
                        Word("w190_7", "大方", "dàfang", "dermawan / luwes", "Kosakata", "他对朋友一向非常大方", "Tā duì péngyou yíxiàng fēicháng dàfang", "Dia terhadap teman selalu sangat dermawan."),
                        Word("w190_8", "崇拜", "chóngbài", "mengidolakan / memuja", "Kosakata", "这位医生的医术十分高超", "Zhè wèi yīshēng de yīshù shífēn gāochāo", "Keahlian medis dokter ini sangat piawai."),
                        Word("w190_9", "高超", "gāochāo", "piawai / sangat mahir", "Kosakata", "这位医生的医术十分高超", "Zhè wèi yīshēng de yīshù shífēn gāochāo", "Keahlian medis dokter ini sangat piawai.")
                    ),
                    exercises = bab190Stage3Part1Exercises,
                    exercisesPart1 = bab190Stage3Part1Exercises,
                    exercisesPart2 = bab190Stage3Part2Exercises
                ),
                Lesson(
                    id = "u190_l4",
                    title = "Kesayangan, Terpikat & Segera Tiba",
                    subtitle = "Kosakata 心爱, 看中, 眼看",
                    grammarNote = "Latihan percakapan sehari-hari untuk 心爱, 看中, 眼看.",
                    newWords = listOf(
                        Word("w190_10", "心爱", "xīn’ài", "kesayangan / tercinta", "Kosakata", "她小心擦拭着心爱的吉他", "Tā xiǎoxīn cāshì zhe xīn’ài de jítā", "Dia dengan hati-hati mengelap gitar kesayangannya."),
                        Word("w190_11", "看中", "kànzhòng", "terpikat / memilih karena suka", "Kosakata", "眼看就要下雨了快回家吧", "Yǎnkàn jiù yào xiàyǔ le kuài huíjiā ba", "Sebentar lagi mau hujan, ayo cepat pulang."),
                        Word("w190_12", "眼看", "yǎnkàn", "sebentar lagi / di depan mata", "Kosakata", "眼看就要下雨了快回家吧", "Yǎnkàn jiù yào xiàyǔ le kuài huíjiā ba", "Sebentar lagi mau hujan, ayo cepat pulang.")
                    ),
                    exercises = bab190Stage4Part1Exercises,
                    exercisesPart1 = bab190Stage4Part1Exercises,
                    exercisesPart2 = bab190Stage4Part2Exercises
                ),
                Lesson(
                    id = "u190_l5",
                    title = "Tak Ragu, Sama Sekali Tidak & Masa Bodoh",
                    subtitle = "Kosakata 无疑, 毫无, 无所谓",
                    grammarNote = "Latihan percakapan sehari-hari untuk 无疑, 毫无, 无所谓.",
                    newWords = listOf(
                        Word("w190_13", "无疑", "wúyí", "tidak diragukan lagi", "Kosakata", "这无疑是一个正确的决定", "Zhè wúyí shì yí gè zhèngquè de juédìng", "Ini tidak diragukan lagi adalah keputusan yang tepat."),
                        Word("w190_14", "毫无", "háowú", "sama sekali tidak ada", "Kosakata", "吃面条还是米饭我都无所谓", "Chī miàntiáo háishi mǐfàn wǒ dōu wúsuǒwèi", "Makan mie atau nasi buatku tidak masalah."),
                        Word("w190_15", "无所谓", "wúsuǒwèi", "tidak masalah / masa bodoh", "Kosakata", "吃面条还是米饭我都无所谓", "Chī miàntiáo háishi mǐfàn wǒ dōu wúsuǒwèi", "Makan mie atau nasi buatku tidak masalah.")
                    ),
                    exercises = bab190Stage5Part1Exercises,
                    exercisesPart1 = bab190Stage5Part1Exercises,
                    exercisesPart2 = bab190Stage5Part2Exercises
                ),
                Lesson(
                    id = "u190_l6",
                    title = "Menutup, Bengkak & Tepat Sasaran",
                    subtitle = "Kosakata 闭, 肿, 中",
                    grammarNote = "Latihan percakapan sehari-hari untuk 闭, 肿, 中.",
                    newWords = listOf(
                        Word("w190_16", "闭", "bì", "menutup (mata/mulut)", "Kosakata", "累了就闭上眼睛休息一会儿", "Lèi le jiù bì shàng yǎnjing xiūxi yíhuìr", "Kalau lelah tutuplah mata dan istirahat sebentar."),
                        Word("w190_17", "肿", "zhǒng", "bengkak", "Kosakata", "没想到我竟然中了奖", "Méixiǎngdào wǒ jìngrán zhòng le jiǎng", "Tidak disangka saya ternyata menang hadiah."),
                        Word("w190_18", "中", "zhòng", "tepat sasaran / menang undian", "Kosakata", "没想到我竟然中了奖", "Méixiǎngdào wǒ jìngrán zhòng le jiǎng", "Tidak disangka saya ternyata menang hadiah.")
                    ),
                    exercises = bab190Stage6Part1Exercises,
                    exercisesPart1 = bab190Stage6Part1Exercises,
                    exercisesPart2 = bab190Stage6Part2Exercises
                ),
                Lesson(
                    id = "u190_l7",
                    title = "Faks & Kolom / Pagar",
                    subtitle = "Kosakata 传真, 栏",
                    grammarNote = "Latihan percakapan sehari-hari untuk 传真, 栏.",
                    newWords = listOf(
                        Word("w190_19", "传真", "chuánzhēn", "faks / faksimile", "Kosakata", "请把这份合同发传真给客户", "Qǐng bǎ zhè fèn hétong fā chuánzhēn gěi kèhù", "Tolong kirimkan kontrak ini lewat faks ke klien."),
                        Word("w190_20", "栏", "lán", "kolom / pagar pembatas", "Kosakata", "办公室的传真机已经修好了", "Bàngōngshì de chuánzhēn jī yǐjīng xiūhǎo le", "Mesin faks kantor sudah diperbaiki.")
                    ),
                    exercises = bab190Stage7Part1Exercises,
                    exercisesPart1 = bab190Stage7Part1Exercises,
                    exercisesPart2 = bab190Stage7Part2Exercises
                )
            )
        )
    )
}
