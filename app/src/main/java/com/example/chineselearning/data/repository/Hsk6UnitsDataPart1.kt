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
    hsk6UnitsPart1A() + hsk6UnitsPart1B()
}

private fun hsk6UnitsPart1A(): List<UnitCourse> {
    val stories = LearningRepository.stories
    return listOf(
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
        ),
        // BAB 191: Motivasi, Ambisi, Impian & Pencarian Makna
        UnitCourse(
            id = "unit_191",
            unitNumber = 191,
            title = "Motivasi, Ambisi, Impian & Pencarian Makna",
            subtitle = "Cita-cita luhur, ambisi, gairah berkarya, harapan, dan panggilan hidup tingkat HSK 6",
            bannerTitle = "Motivasi & Impian",
            emoji = "🚀",
            level = "Level 191 (HSK 6)",
            story = stories.getOrElse(190) { stories.first() },
            nodes = listOf(
                PathNode("u191_n1", "Motivasi, Dorongan & Semangat", Color(0xFF2563EB), NodeIconType.CAP, isCompleted = false, lessonId = "u191_l1"),
                PathNode("u191_n2", "Kerinduan, Harapan & Cita-cita", Color(0xFF2563EB), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u191_l2"),
                PathNode("u191_n3", "Hasrat, Mendesak & Mencari Kerja", Color(0xFF2563EB), NodeIconType.CAP, isCompleted = false, lessonId = "u191_l3"),
                PathNode("u191_n4", "Asosiasi Pikiran, Sisi Negatif & Justru", Color(0xFF2563EB), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u191_l4"),
                PathNode("u191_n5", "Daya Hidup, Alam Liar & Bunga Anggrek", Color(0xFF2563EB), NodeIconType.CAP, isCompleted = false, lessonId = "u191_l5"),
                PathNode("u191_n6", "Meminta Tolong, Sengatan Panas & Usut", Color(0xFF2563EB), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u191_l6"),
                PathNode("u191_n7", "Tokoh Masyarakat & Nyonya", Color(0xFF2563EB), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u191_l7"),
                PathNode("u191_n8", "Kuis Cerita Bab 191", Color(0xFF2563EB), NodeIconType.BOOK, isCompleted = false, lessonId = "u191_l1"),
                PathNode("u191_n9", "Review & Checkpoint Bab 191", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u191_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u191_l1",
                    title = "Motivasi, Dorongan & Semangat",
                    subtitle = "Kosakata 动机, 动力, 激励",
                    grammarNote = "Latihan percakapan sehari-hari untuk 动机, 动力, 激励.",
                    newWords = listOf(
                        Word("w191_1", "动机", "dòngjī", "motivasi / motif", "Kosakata", "他学中文的动机很简单", "Tā xué Zhōngwén de dòngjī hěn jiǎndān", "Motivasinya belajar bahasa Mandarin sangat sederhana."),
                        Word("w191_2", "动力", "dònglì", "tenaga pendorong / semangat", "Kosakata", "老师的话一直激励着我", "Lǎoshī de huà yìzhí jīlì zhe wǒ", "Kata-kata guru selalu menyemangatiku."),
                        Word("w191_3", "激励", "jīlì", "memotivasi / menyemangati", "Kosakata", "老师的话一直激励着我", "Lǎoshī de huà yìzhí jīlì zhe wǒ", "Kata-kata guru selalu menyemangatiku.")
                    ),
                    exercises = bab191Stage1Part1Exercises,
                    exercisesPart1 = bab191Stage1Part1Exercises,
                    exercisesPart2 = bab191Stage1Part2Exercises
                ),
                Lesson(
                    id = "u191_l2",
                    title = "Kerinduan, Harapan & Cita-cita",
                    subtitle = "Kosakata 渴望, 盼望, 向往",
                    grammarNote = "Latihan percakapan sehari-hari untuk 渴望, 盼望, 向往.",
                    newWords = listOf(
                        Word("w191_4", "渴望", "kěwàng", "sangat mendambakan", "Kosakata", "孩子们渴望早点见到爸爸", "Háizi men kěwàng zǎodiǎn jiàndào bàba", "Anak-anak sangat mendambakan segera bertemu ayah."),
                        Word("w191_5", "盼望", "pànwàng", "menanti-nantikan", "Kosakata", "我一直向往安静的海边生活", "Wǒ yìzhí xiàngwǎng ānjìng de hǎibiān shēnghuó", "Saya selalu mengidamkan kehidupan tepi pantai yang tenang."),
                        Word("w191_6", "向往", "xiàngwǎng", "merindukan / mengidamkan", "Kosakata", "我一直向往安静的海边生活", "Wǒ yìzhí xiàngwǎng ānjìng de hǎibiān shēnghuó", "Saya selalu mengidamkan kehidupan tepi pantai yang tenang.")
                    ),
                    exercises = bab191Stage2Part1Exercises,
                    exercisesPart1 = bab191Stage2Part1Exercises,
                    exercisesPart2 = bab191Stage2Part2Exercises
                ),
                Lesson(
                    id = "u191_l3",
                    title = "Hasrat, Mendesak & Mencari Kerja",
                    subtitle = "Kosakata 欲望, 急切, 求职",
                    grammarNote = "Latihan percakapan sehari-hari untuk 欲望, 急切, 求职.",
                    newWords = listOf(
                        Word("w191_7", "欲望", "yùwàng", "hasrat / keinginan kuat", "Kosakata", "要学会控制自己的消费欲望", "Yào xuéhuì kòngzhì zìjǐ de xiāofèi yùwàng", "Harus belajar mengendalikan hasrat belanja sendiri."),
                        Word("w191_8", "急切", "jíqiè", "sangat mendesak / tak sabar", "Kosakata", "毕业季是大学生求职的高峰期", "Bìyè jì shì dàxuéshēng qiúzhí de gāofēngqī", "Musim kelulusan adalah puncak mahasiswa melamar kerja."),
                        Word("w191_9", "求职", "qiúzhí", "melamar pekerjaan", "Kosakata", "毕业季是大学生求职的高峰期", "Bìyè jì shì dàxuéshēng qiúzhí de gāofēngqī", "Musim kelulusan adalah puncak mahasiswa melamar kerja.")
                    ),
                    exercises = bab191Stage3Part1Exercises,
                    exercisesPart1 = bab191Stage3Part1Exercises,
                    exercisesPart2 = bab191Stage3Part2Exercises
                ),
                Lesson(
                    id = "u191_l4",
                    title = "Asosiasi Pikiran, Sisi Negatif & Justru",
                    subtitle = "Kosakata 联想, 负面, 倒是",
                    grammarNote = "Latihan percakapan sehari-hari untuk 联想, 负面, 倒是.",
                    newWords = listOf(
                        Word("w191_10", "联想", "liánxiǎng", "mengasosiasikan / teringat", "Kosakata", "看到红叶我就联想到了秋天", "Kàndào hóngyè wǒ jiù liánxiǎng dào le qiūtiān", "Melihat daun merah saya langsung teringat musim gugur."),
                        Word("w191_11", "负面", "fùmiàn", "negatif / sisi buruk", "Kosakata", "这件衣服样式倒是挺好看的", "Zhè jiàn yīfu yàngshì dàoshì tǐng hǎokàn de", "Model baju ini sebenarnya cukup bagus."),
                        Word("w191_12", "倒是", "dàoshì", "justru / sebenarnya", "Kosakata", "这件衣服样式倒是挺好看的", "Zhè jiàn yīfu yàngshì dàoshì tǐng hǎokàn de", "Model baju ini sebenarnya cukup bagus.")
                    ),
                    exercises = bab191Stage4Part1Exercises,
                    exercisesPart1 = bab191Stage4Part1Exercises,
                    exercisesPart2 = bab191Stage4Part2Exercises
                ),
                Lesson(
                    id = "u191_l5",
                    title = "Daya Hidup, Alam Liar & Bunga Anggrek",
                    subtitle = "Kosakata 生命力, 野生, 兰花",
                    grammarNote = "Latihan percakapan sehari-hari untuk 生命力, 野生, 兰花.",
                    newWords = listOf(
                        Word("w191_13", "生命力", "shēngmìnglì", "daya hidup / vitalitas", "Kosakata", "沙漠里的植物生命力非常强", "Shāmò lǐ de zhíwù shēngmìnglì fēicháng qiáng", "Tumbuhan di gurun memiliki daya hidup yang sangat kuat."),
                        Word("w191_14", "野生", "yěshēng", "liar (tumbuhan/hewan)", "Kosakata", "阳台上那盆兰花开得真香", "Yángtái shàng nà pén lánhuā kāi de zhēn xiāng", "Anggrek di balkon itu mekar sangat harum."),
                        Word("w191_15", "兰花", "lánhuā", "bunga anggrek", "Kosakata", "阳台上那盆兰花开得真香", "Yángtái shàng nà pén lánhuā kāi de zhēn xiāng", "Anggrek di balkon itu mekar sangat harum.")
                    ),
                    exercises = bab191Stage5Part1Exercises,
                    exercisesPart1 = bab191Stage5Part1Exercises,
                    exercisesPart2 = bab191Stage5Part2Exercises
                ),
                Lesson(
                    id = "u191_l6",
                    title = "Meminta Tolong, Sengatan Panas & Usut",
                    subtitle = "Kosakata 求救, 中暑, 追究",
                    grammarNote = "Latihan percakapan sehari-hari untuk 求救, 中暑, 追究.",
                    newWords = listOf(
                        Word("w191_16", "求救", "qiújiù", "meminta pertolongan", "Kosakata", "迷路时要及时向警方求救", "Mílù shí yào jíshí xiàng jǐngfāng qiújiù", "Saat tersesat harus segera meminta tolong kepada polisi."),
                        Word("w191_17", "中暑", "zhòngshǔ", "sengatan panas (heatstroke)", "Kosakata", "这次事故的责任必须追究到底", "Zhè cì shìgù de zérèn bìxū zhuījiū dàodǐ", "Tanggung jawab kecelakaan ini harus diusut tuntas."),
                        Word("w191_18", "追究", "zhuījiū", "mengusut / menuntut tanggung jawab", "Kosakata", "这次事故的责任必须追究到底", "Zhè cì shìgù de zérèn bìxū zhuījiū dàodǐ", "Tanggung jawab kecelakaan ini harus diusut tuntas.")
                    ),
                    exercises = bab191Stage6Part1Exercises,
                    exercisesPart1 = bab191Stage6Part1Exercises,
                    exercisesPart2 = bab191Stage6Part2Exercises
                ),
                Lesson(
                    id = "u191_l7",
                    title = "Tokoh Masyarakat & Nyonya",
                    subtitle = "Kosakata 人士, 夫人",
                    grammarNote = "Latihan percakapan sehari-hari untuk 人士, 夫人.",
                    newWords = listOf(
                        Word("w191_19", "人士", "rénshì", "tokoh / kalangan", "Kosakata", "许多业内人士参加了这次论坛", "Xǔduō yènèi rénshì cānjiā le zhè cì lùntán", "Banyak tokoh industri menghadiri forum kali ini."),
                        Word("w191_20", "夫人", "fūrén", "nyonya / istri (hormat)", "Kosakata", "环保人士呼吁减少使用塑料袋", "Huánbǎo rénshì hūyù jiǎnshǎo shǐyòng sùliàodài", "Aktivis lingkungan menyerukan pengurangan kantong plastik.")
                    ),
                    exercises = bab191Stage7Part1Exercises,
                    exercisesPart1 = bab191Stage7Part1Exercises,
                    exercisesPart2 = bab191Stage7Part2Exercises
                )
            )
        ),
        // BAB 192: Bakat, Kecerdasan, Keahlian & Potensi Diri
        UnitCourse(
            id = "unit_192",
            unitNumber = 192,
            title = "Bakat, Kecerdasan, Keahlian & Potensi Diri",
            subtitle = "Kecerdasan, bakat alami, keterampilan tinggi, dan pengembangan potensi tingkat HSK 6",
            bannerTitle = "Bakat & Potensi",
            emoji = "🎨",
            level = "Level 192 (HSK 6)",
            story = stories.getOrElse(191) { stories.first() },
            nodes = listOf(
                PathNode("u192_n1", "Bakat, Kemampuan & Jenius", Color(0xFFD97706), NodeIconType.CAP, isCompleted = false, lessonId = "u192_l1"),
                PathNode("u192_n2", "Teknik, Keahlian & Cerdik", Color(0xFFD97706), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u192_l2"),
                PathNode("u192_n3", "Potensi, Waktu/Upaya & Seniman", Color(0xFFD97706), NodeIconType.CAP, isCompleted = false, lessonId = "u192_l3"),
                PathNode("u192_n4", "Alami, Buatan Manusia & Dunia", Color(0xFFD97706), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u192_l4"),
                PathNode("u192_n5", "Cukup, Banyak & Mengapa", Color(0xFFD97706), NodeIconType.CAP, isCompleted = false, lessonId = "u192_l5"),
                PathNode("u192_n6", "Serba Salah, Berjangka Waktu & Panti Jompo", Color(0xFFD97706), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u192_l6"),
                PathNode("u192_n7", "Busuk/Rusak & Menangkap", Color(0xFFD97706), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u192_l7"),
                PathNode("u192_n8", "Kuis Cerita Bab 192", Color(0xFFD97706), NodeIconType.BOOK, isCompleted = false, lessonId = "u192_l1"),
                PathNode("u192_n9", "Review & Checkpoint Bab 192", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u192_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u192_l1",
                    title = "Bakat, Kemampuan & Jenius",
                    subtitle = "Kosakata 才华, 才能, 天才",
                    grammarNote = "Latihan percakapan sehari-hari untuk 才华, 才能, 天才.",
                    newWords = listOf(
                        Word("w192_1", "才华", "cáihuá", "bakat seni / talenta", "Kosakata", "这位年轻音乐家非常有才华", "Zhè wèi niánqīng yīnyuèjiā fēicháng yǒu cáihuá", "Musisi muda ini sangat berbakat."),
                        Word("w192_2", "才能", "cáinéng", "kemampuan / kecakapan", "Kosakata", "成功不仅靠天才更靠努力", "Chénggōng bùjǐn kào tiāncái gèng kào nǔlì", "Kesuksesan bukan hanya soal jenius tapi lebih pada usaha."),
                        Word("w192_3", "天才", "tiāncái", "jenius / berbakat luar biasa", "Kosakata", "成功不仅靠天才更靠努力", "Chénggōng bùjǐn kào tiāncái gèng kào nǔlì", "Kesuksesan bukan hanya soal jenius tapi lebih pada usaha.")
                    ),
                    exercises = bab192Stage1Part1Exercises,
                    exercisesPart1 = bab192Stage1Part1Exercises,
                    exercisesPart2 = bab192Stage1Part2Exercises
                ),
                Lesson(
                    id = "u192_l2",
                    title = "Teknik, Keahlian & Cerdik",
                    subtitle = "Kosakata 技巧, 技艺, 巧妙",
                    grammarNote = "Latihan percakapan sehari-hari untuk 技巧, 技艺, 巧妙.",
                    newWords = listOf(
                        Word("w192_4", "技巧", "jìqiǎo", "teknik / trik", "Kosakata", "掌握沟通技巧对工作很有帮助", "Zhǎngwò gōutōng jìqiǎo duì gōngzuò hěn yǒu bāngzhù", "Menguasai teknik komunikasi sangat membantu pekerjaan."),
                        Word("w192_5", "技艺", "jìyì", "keahlian / keterampilan seni", "Kosakata", "这个设计构思非常巧妙", "Zhège shèjì gòusī fēicháng qiǎomiào", "Konsep desain ini sangat cerdik."),
                        Word("w192_6", "巧妙", "qiǎomiào", "cerdik / pintar sekali", "Kosakata", "这个设计构思非常巧妙", "Zhège shèjì gòusī fēicháng qiǎomiào", "Konsep desain ini sangat cerdik.")
                    ),
                    exercises = bab192Stage2Part1Exercises,
                    exercisesPart1 = bab192Stage2Part1Exercises,
                    exercisesPart2 = bab192Stage2Part2Exercises
                ),
                Lesson(
                    id = "u192_l3",
                    title = "Potensi, Waktu/Upaya & Seniman",
                    subtitle = "Kosakata 潜力, 工夫, 艺人",
                    grammarNote = "Latihan percakapan sehari-hari untuk 潜力, 工夫, 艺人.",
                    newWords = listOf(
                        Word("w192_7", "潜力", "qiánlì", "potensi", "Kosakata", "每个孩子都有无限的潜力", "Měige háizi dōu yǒu wúxiàn de qiánlì", "Setiap anak memiliki potensi tak terbatas."),
                        Word("w192_8", "工夫", "gōngfu", "waktu / usaha tekun", "Kosakata", "街头艺人的吉他弹得真好听", "Jiētóu yìrén de jítā tán de zhēn hǎotīng", "Petikan gitar seniman jalanan itu sangat merdu."),
                        Word("w192_9", "艺人", "yìrén", "seniman / artis", "Kosakata", "街头艺人的吉他弹得真好听", "Jiētóu yìrén de jítā tán de zhēn hǎotīng", "Petikan gitar seniman jalanan itu sangat merdu.")
                    ),
                    exercises = bab192Stage3Part1Exercises,
                    exercisesPart1 = bab192Stage3Part1Exercises,
                    exercisesPart2 = bab192Stage3Part2Exercises
                ),
                Lesson(
                    id = "u192_l4",
                    title = "Alami, Buatan Manusia & Dunia",
                    subtitle = "Kosakata 天然, 人为, 天下",
                    grammarNote = "Latihan percakapan sehari-hari untuk 天然, 人为, 天下.",
                    newWords = listOf(
                        Word("w192_10", "天然", "tiānrán", "alami / natural", "Kosakata", "这种护肤品使用的是天然原料", "Zhè zhǒng hùfūpǐn shǐyòng de shì tiānrán yuánliào", "Produk perawatan kulit ini memakai bahan alami."),
                        Word("w192_11", "人为", "rénwéi", "buatan manusia / disengaja", "Kosakata", "天下没有免费的午餐", "Tiānxià méiyǒu miǎnfèi de wǔcān", "Di dunia ini tidak ada makan siang gratis."),
                        Word("w192_12", "天下", "tiānxià", "seluruh dunia / kolong langit", "Kosakata", "天下没有免费的午餐", "Tiānxià méiyǒu miǎnfèi de wǔcān", "Di dunia ini tidak ada makan siang gratis.")
                    ),
                    exercises = bab192Stage4Part1Exercises,
                    exercisesPart1 = bab192Stage4Part1Exercises,
                    exercisesPart2 = bab192Stage4Part2Exercises
                ),
                Lesson(
                    id = "u192_l5",
                    title = "Cukup, Banyak & Mengapa",
                    subtitle = "Kosakata 较为, 诸多, 为何",
                    grammarNote = "Latihan percakapan sehari-hari untuk 较为, 诸多, 为何.",
                    newWords = listOf(
                        Word("w192_13", "较为", "jiàowéi", "relatif / cukup", "Kosakata", "今年的气候条件较为温和", "Jīnnián de qìhòu tiáojiàn jiàowéi wēnhé", "Kondisi iklim tahun ini relatif sejuk."),
                        Word("w192_14", "诸多", "zhūduō", "berbagai / banyak", "Kosakata", "你为何突然改变了主意", "Nǐ wèihé tūrán gǎibiàn le zhǔyi", "Mengapa kamu tiba-tiba mengubah keputusan?"),
                        Word("w192_15", "为何", "wèihé", "mengapa (formal)", "Kosakata", "你为何突然改变了主意", "Nǐ wèihé tūrán gǎibiàn le zhǔyi", "Mengapa kamu tiba-tiba mengubah keputusan?")
                    ),
                    exercises = bab192Stage5Part1Exercises,
                    exercisesPart1 = bab192Stage5Part1Exercises,
                    exercisesPart2 = bab192Stage5Part2Exercises
                ),
                Lesson(
                    id = "u192_l6",
                    title = "Serba Salah, Berjangka Waktu & Panti Jompo",
                    subtitle = "Kosakata 为难, 为期, 养老院",
                    grammarNote = "Latihan percakapan sehari-hari untuk 为难, 为期, 养老院.",
                    newWords = listOf(
                        Word("w192_16", "为难", "wéinán", "serba salah / mempersulit", "Kosakata", "别为难他了他也做不了主", "Bié wéinán tā le tā yě zuò bù liǎo zhǔ", "Jangan mempersulit dia, dia juga tidak bisa memutuskan."),
                        Word("w192_17", "为期", "wéiqī", "berlangsung selama", "Kosakata", "周末志愿者们去养老院看望老人", "Zhōumò zhìyuànzhě men qù yǎnglǎoyuàn kànwàng lǎorén", "Akhir pekan para relawan pergi ke panti jompo menjenguk lansia."),
                        Word("w192_18", "养老院", "yǎnglǎoyuàn", "panti jompo", "Kosakata", "周末志愿者们去养老院看望老人", "Zhōumò zhìyuànzhě men qù yǎnglǎoyuàn kànwàng lǎorén", "Akhir pekan para relawan pergi ke panti jompo menjenguk lansia.")
                    ),
                    exercises = bab192Stage6Part1Exercises,
                    exercisesPart1 = bab192Stage6Part1Exercises,
                    exercisesPart2 = bab192Stage6Part2Exercises
                ),
                Lesson(
                    id = "u192_l7",
                    title = "Busuk/Rusak & Menangkap",
                    subtitle = "Kosakata 烂, 捉",
                    grammarNote = "Latihan percakapan sehari-hari untuk 烂, 捉.",
                    newWords = listOf(
                        Word("w192_19", "烂", "làn", "busuk / empuk sekali / rusak", "Kosakata", "冰箱里的苹果放太久烂了", "Bīngxiāng lǐ de píngguǒ fàng tài jiǔ làn le", "Apel di kulkas disimpan terlalu lama jadi busuk."),
                        Word("w192_20", "捉", "zhuō", "menangkap", "Kosakata", "这锅牛肉炖得非常烂", "Zhè guō niúròu dùn de fēicháng làn", "Daging sapi sepanci ini direbus sangat empuk.")
                    ),
                    exercises = bab192Stage7Part1Exercises,
                    exercisesPart1 = bab192Stage7Part1Exercises,
                    exercisesPart2 = bab192Stage7Part2Exercises
                )
            )
        ),
        // BAB 193: Kebiasaan, Disiplin, Pengendalian Diri & Kedewasaan
        UnitCourse(
            id = "unit_193",
            unitNumber = 193,
            title = "Kebiasaan, Disiplin, Pengendalian Diri & Kedewasaan",
            subtitle = "Disiplin diri, kesabaran, pengendalian emosi, dan kematangan berpikir tingkat HSK 6",
            bannerTitle = "Disiplin & Dewasa",
            emoji = "🧭",
            level = "Level 193 (HSK 6)",
            story = stories.getOrElse(192) { stories.first() },
            nodes = listOf(
                PathNode("u193_n1", "Disiplin Diri, Aturan & Bangga", Color(0xFF059669), NodeIconType.CAP, isCompleted = false, lessonId = "u193_l1"),
                PathNode("u193_n2", "Diri Sendiri, Mandiri & Lepas dari Kebiasaan", Color(0xFF059669), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u193_l2"),
                PathNode("u193_n3", "Pagi Cerah, Makanan Ringan & Pikiran Jernih", Color(0xFF059669), NodeIconType.CAP, isCompleted = false, lessonId = "u193_l3"),
                PathNode("u193_n4", "Berat, Berharga & Titik Fokus", Color(0xFF059669), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u193_l4"),
                PathNode("u193_n5", "Proporsi, Adat & Menduga", Color(0xFF059669), NodeIconType.CAP, isCompleted = false, lessonId = "u193_l5"),
                PathNode("u193_n6", "Menghindar, Bersedia & Berhasil", Color(0xFF059669), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u193_l6"),
                PathNode("u193_n7", "Serigala & Kesehatan Jiwa", Color(0xFF059669), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u193_l7"),
                PathNode("u193_n8", "Kuis Cerita Bab 193", Color(0xFF059669), NodeIconType.BOOK, isCompleted = false, lessonId = "u193_l1"),
                PathNode("u193_n9", "Review & Checkpoint Bab 193", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u193_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u193_l1",
                    title = "Disiplin Diri, Aturan & Bangga",
                    subtitle = "Kosakata 自律, 纪律, 自豪",
                    grammarNote = "Latihan percakapan sehari-hari untuk 自律, 纪律, 自豪.",
                    newWords = listOf(
                        Word("w193_1", "自律", "zìlǜ", "disiplin diri", "Kosakata", "高度自律让她每天都很高效", "Gāodù zìlǜ ràng tā měitiān dōu hěn gāoxiào", "Disiplin diri yang tinggi membuatnya efisien setiap hari."),
                        Word("w193_2", "纪律", "jìlǜ", "disiplin / tata tertib", "Kosakata", "父母为她的成绩感到自豪", "Fùmǔ wèi tā de chéngjì gǎndào zìháo", "Orang tua merasa bangga atas prestasinya."),
                        Word("w193_3", "自豪", "zìháo", "bangga", "Kosakata", "父母为她的成绩感到自豪", "Fùmǔ wèi tā de chéngjì gǎndào zìháo", "Orang tua merasa bangga atas prestasinya.")
                    ),
                    exercises = bab193Stage1Part1Exercises,
                    exercisesPart1 = bab193Stage1Part1Exercises,
                    exercisesPart2 = bab193Stage1Part2Exercises
                ),
                Lesson(
                    id = "u193_l2",
                    title = "Diri Sendiri, Mandiri & Lepas dari Kebiasaan",
                    subtitle = "Kosakata 自我, 自助, 摆脱",
                    grammarNote = "Latihan percakapan sehari-hari untuk 自我, 自助, 摆脱.",
                    newWords = listOf(
                        Word("w193_4", "自我", "zìwǒ", "diri sendiri / ego", "Kosakata", "面试时要做简短的自我介绍", "Miànshì shí yào zuò jiǎnduǎn de zìwǒ jièshào", "Saat wawancara harus melakukan perkenalan diri singkat."),
                        Word("w193_5", "自助", "zìzhù", "swalayan / mandiri", "Kosakata", "他决心摆脱熬夜的坏习惯", "Tā juéxīn bǎituō áoyè de huài xíguàn", "Dia bertekad melepaskan diri dari kebiasaan buruk begadang."),
                        Word("w193_6", "摆脱", "bǎituō", "melepaskan diri dari", "Kosakata", "他决心摆脱熬夜的坏习惯", "Tā juéxīn bǎituō áoyè de huài xíguàn", "Dia bertekad melepaskan diri dari kebiasaan buruk begadang.")
                    ),
                    exercises = bab193Stage2Part1Exercises,
                    exercisesPart1 = bab193Stage2Part1Exercises,
                    exercisesPart2 = bab193Stage2Part2Exercises
                ),
                Lesson(
                    id = "u193_l3",
                    title = "Pagi Cerah, Makanan Ringan & Pikiran Jernih",
                    subtitle = "Kosakata 清晨, 清淡, 清醒",
                    grammarNote = "Latihan percakapan sehari-hari untuk 清晨, 清淡, 清醒.",
                    newWords = listOf(
                        Word("w193_7", "清晨", "qīngchén", "pagi buta / dini hari", "Kosakata", "清晨的公园空气特别新鲜", "Qīngchén de gōngyuán kōngqì tèbié xīnxiān", "Udara taman di pagi hari sangat segar."),
                        Word("w193_8", "清淡", "qīngdàn", "ringan / tidak berminyak", "Kosakata", "喝一杯咖啡让我头脑清醒多了", "Hē yì bēi kāfēi ràng wǒ tóunǎo qīngxǐng duō le", "Minum secangkir kopi membuat pikiranku jauh lebih jernih."),
                        Word("w193_9", "清醒", "qīngxǐng", "sadar / jernih pikiran", "Kosakata", "喝一杯咖啡让我头脑清醒多了", "Hē yì bēi kāfēi ràng wǒ tóunǎo qīngxǐng duō le", "Minum secangkir kopi membuat pikiranku jauh lebih jernih.")
                    ),
                    exercises = bab193Stage3Part1Exercises,
                    exercisesPart1 = bab193Stage3Part1Exercises,
                    exercisesPart2 = bab193Stage3Part2Exercises
                ),
                Lesson(
                    id = "u193_l4",
                    title = "Berat, Berharga & Titik Fokus",
                    subtitle = "Kosakata 沉重, 贵重, 重心",
                    grammarNote = "Latihan percakapan sehari-hari untuk 沉重, 贵重, 重心.",
                    newWords = listOf(
                        Word("w193_10", "沉重", "chénzhòng", "berat (beban/hati)", "Kosakata", "听到这个消息大家心情都很沉重", "Tīngdào zhège xiāoxi dàjiā xīnqíng dōu hěn chénzhòng", "Mendengar kabar ini hati semua orang terasa berat."),
                        Word("w193_11", "贵重", "guìzhòng", "berharga / bernilai tinggi", "Kosakata", "今年公司的工作重心是产品研发", "Jīnnián gōngsī de gōngzuò zhòngxīn shì chǎnpǐn yánfā", "Fokus kerja perusahaan tahun ini adalah riset produk."),
                        Word("w193_12", "重心", "zhòngxīn", "pusat gravitasi / fokus utama", "Kosakata", "今年公司的工作重心是产品研发", "Jīnnián gōngsī de gōngzuò zhòngxīn shì chǎnpǐn yánfā", "Fokus kerja perusahaan tahun ini adalah riset produk.")
                    ),
                    exercises = bab193Stage4Part1Exercises,
                    exercisesPart1 = bab193Stage4Part1Exercises,
                    exercisesPart2 = bab193Stage4Part2Exercises
                ),
                Lesson(
                    id = "u193_l5",
                    title = "Proporsi, Adat & Menduga",
                    subtitle = "Kosakata 比重, 习俗, 猜测",
                    grammarNote = "Latihan percakapan sehari-hari untuk 比重, 习俗, 猜测.",
                    newWords = listOf(
                        Word("w193_13", "比重", "bǐzhòng", "proporsi / porsi", "Kosakata", "网购在消费中占的比重越来越大", "Wǎnggòu zài xiāofèi zhōng zhàn de bǐzhòng yuèláiyuè dà", "Porsi belanja daring dalam konsumsi semakin besar."),
                        Word("w193_14", "习俗", "xísú", "adat istiadat / tradisi", "Kosakata", "没有证据之前不要随便猜测", "Méiyǒu zhèngjù zhīqián búyào suíbiàn cāicè", "Sebelum ada bukti jangan sembarangan menduga."),
                        Word("w193_15", "猜测", "cāicè", "menduga / menebak", "Kosakata", "没有证据之前不要随便猜测", "Méiyǒu zhèngjù zhīqián búyào suíbiàn cāicè", "Sebelum ada bukti jangan sembarangan menduga.")
                    ),
                    exercises = bab193Stage5Part1Exercises,
                    exercisesPart1 = bab193Stage5Part1Exercises,
                    exercisesPart2 = bab193Stage5Part2Exercises
                ),
                Lesson(
                    id = "u193_l6",
                    title = "Menghindar, Bersedia & Berhasil",
                    subtitle = "Kosakata 避, 肯, 成",
                    grammarNote = "Latihan percakapan sehari-hari untuk 避, 肯, 成.",
                    newWords = listOf(
                        Word("w193_16", "避", "bì", "menghindar / berteduh", "Kosakata", "下雨了我们先去屋檐下避避雨", "Xiàyǔ le wǒmen xiān qù wūyán xià bì bìyǔ", "Hujan turun, ayo kita berteduh di bawah atap dulu."),
                        Word("w193_17", "肯", "kěn", "bersedia / mau", "Kosakata", "这件事终于办成了", "Zhè jiàn shì zhōngyú bàn chéng le", "Urusan ini akhirnya berhasil diselesaikan."),
                        Word("w193_18", "成", "chéng", "menjadi / berhasil / sepuluh persen", "Kosakata", "这件事终于办成了", "Zhè jiàn shì zhōngyú bàn chéng le", "Urusan ini akhirnya berhasil diselesaikan.")
                    ),
                    exercises = bab193Stage6Part1Exercises,
                    exercisesPart1 = bab193Stage6Part1Exercises,
                    exercisesPart2 = bab193Stage6Part2Exercises
                ),
                Lesson(
                    id = "u193_l7",
                    title = "Serigala & Kesehatan Jiwa",
                    subtitle = "Kosakata 狼, 自杀",
                    grammarNote = "Latihan percakapan sehari-hari untuk 狼, 自杀.",
                    newWords = listOf(
                        Word("w193_19", "狼", "láng", "serigala", "Kosakata", "纪录片里介绍了草原上的狼", "Jìlùpiàn lǐ jièshào le cǎoyuán shàng de láng", "Dokumenter itu memperkenalkan serigala di padang rumput."),
                        Word("w193_20", "自杀", "zìshā", "bunuh diri", "Kosakata", "狼通常是集体合作捕猎的", "Láng tōngcháng shì jítǐ hézuò bǔliè de", "Serigala biasanya bekerja sama berkelompok saat berburu.")
                    ),
                    exercises = bab193Stage7Part1Exercises,
                    exercisesPart1 = bab193Stage7Part1Exercises,
                    exercisesPart2 = bab193Stage7Part2Exercises
                )
            )
        ),
        // BAB 194: Relasi Interpersonal, Kepercayaan & Kesetiaan
        UnitCourse(
            id = "unit_194",
            unitNumber = 194,
            title = "Relasi Interpersonal, Kepercayaan & Kesetiaan",
            subtitle = "Ikatan batin, kesetiaan, saling percaya, dan kekompakan antarmanusia tingkat HSK 6",
            bannerTitle = "Kepercayaan & Relasi",
            emoji = "🤝",
            level = "Level 194 (HSK 6)",
            story = stories.getOrElse(193) { stories.first() },
            nodes = listOf(
                PathNode("u194_n1", "Integritas, Kepercayaan & Bergantung", Color(0xFF0284C7), NodeIconType.CAP, isCompleted = false, lessonId = "u194_l1"),
                PathNode("u194_n2", "Rekan, Dekat & Dalam Diam", Color(0xFF0284C7), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u194_l2"),
                PathNode("u194_n3", "Menitipkan, Membawa & Menetapkan", Color(0xFF0284C7), NodeIconType.CAP, isCompleted = false, lessonId = "u194_l3"),
                PathNode("u194_n4", "Penipu, Menipu & Tetap Sama", Color(0xFF0284C7), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u194_l4"),
                PathNode("u194_n5", "Tentara, Tunanetra & Wisatawan", Color(0xFF0284C7), NodeIconType.CAP, isCompleted = false, lessonId = "u194_l5"),
                PathNode("u194_n6", "Menghadang, Menyalahkan & Menangkap", Color(0xFF0284C7), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u194_l6"),
                PathNode("u194_n7", "Selotip & Tikus", Color(0xFF0284C7), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u194_l7"),
                PathNode("u194_n8", "Kuis Cerita Bab 194", Color(0xFF0284C7), NodeIconType.BOOK, isCompleted = false, lessonId = "u194_l1"),
                PathNode("u194_n9", "Review & Checkpoint Bab 194", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u194_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u194_l1",
                    title = "Integritas, Kepercayaan & Bergantung",
                    subtitle = "Kosakata 诚信, 信赖, 依赖",
                    grammarNote = "Latihan percakapan sehari-hari untuk 诚信, 信赖, 依赖.",
                    newWords = listOf(
                        Word("w194_1", "诚信", "chéngxìn", "kejujuran / integritas", "Kosakata", "做生意最重要的就是讲诚信", "Zuò shēngyi zuì zhòngyào de jiùshì jiǎng chéngxìn", "Berbisnis yang paling penting adalah menjaga integritas."),
                        Word("w194_2", "信赖", "xìnlài", "mempercayai penuh", "Kosakata", "不要过度依赖手机导航", "Búyào guòdù yīlài shǒujī dǎoháng", "Jangan terlalu bergantung pada navigasi ponsel."),
                        Word("w194_3", "依赖", "yīlài", "bergantung pada", "Kosakata", "不要过度依赖手机导航", "Búyào guòdù yīlài shǒujī dǎoháng", "Jangan terlalu bergantung pada navigasi ponsel.")
                    ),
                    exercises = bab194Stage1Part1Exercises,
                    exercisesPart1 = bab194Stage1Part1Exercises,
                    exercisesPart2 = bab194Stage1Part2Exercises
                ),
                Lesson(
                    id = "u194_l2",
                    title = "Rekan, Dekat & Dalam Diam",
                    subtitle = "Kosakata 同伴, 贴近, 默默",
                    grammarNote = "Latihan percakapan sehari-hari untuk 同伴, 贴近, 默默.",
                    newWords = listOf(
                        Word("w194_4", "同伴", "tóngbàn", "rekan / teman seperjalanan", "Kosakata", "登山时要时刻照顾好同伴", "Dēngshān shí yào shíkè zhàogu hǎo tóngbàn", "Saat mendaki gunung harus selalu menjaga rekan."),
                        Word("w194_5", "贴近", "tiējìn", "mendekati / akrab dengan", "Kosakata", "母亲总是在背后默默支持着我", "Mǔqīn zǒngshì zài bèihòu mòmò zhīchí zhe wǒ", "Ibu selalu mendukung saya diam-diam di belakang."),
                        Word("w194_6", "默默", "mòmò", "diam-diam / tanpa pamrih", "Kosakata", "母亲总是在背后默默支持着我", "Mǔqīn zǒngshì zài bèihòu mòmò zhīchí zhe wǒ", "Ibu selalu mendukung saya diam-diam di belakang.")
                    ),
                    exercises = bab194Stage2Part1Exercises,
                    exercisesPart1 = bab194Stage2Part1Exercises,
                    exercisesPart2 = bab194Stage2Part2Exercises
                ),
                Lesson(
                    id = "u194_l3",
                    title = "Menitipkan, Membawa & Menetapkan",
                    subtitle = "Kosakata 委托, 携带, 确立",
                    grammarNote = "Latihan percakapan sehari-hari untuk 委托, 携带, 确立.",
                    newWords = listOf(
                        Word("w194_7", "委托", "wěituō", "mempercayakan / menitipkan", "Kosakata", "我委托朋友帮我照看几天猫", "Wǒ wěituō péngyou bāng wǒ zhàokàn jǐtiān māo", "Saya menitipkan kucing pada teman beberapa hari."),
                        Word("w194_8", "携带", "xiédài", "membawa serta", "Kosakata", "他们已经确立了长期合作关系", "Tāmen yǐjīng quèlì le chángqī hézuò guānxi", "Mereka sudah menetapkan hubungan kerja sama jangka panjang."),
                        Word("w194_9", "确立", "quèlì", "menetapkan / mengukuhkan", "Kosakata", "他们已经确立了长期合作关系", "Tāmen yǐjīng quèlì le chángqī hézuò guānxi", "Mereka sudah menetapkan hubungan kerja sama jangka panjang.")
                    ),
                    exercises = bab194Stage3Part1Exercises,
                    exercisesPart1 = bab194Stage3Part1Exercises,
                    exercisesPart2 = bab194Stage3Part2Exercises
                ),
                Lesson(
                    id = "u194_l4",
                    title = "Penipu, Menipu & Tetap Sama",
                    subtitle = "Kosakata 骗子, 欺骗, 依旧",
                    grammarNote = "Latihan percakapan sehari-hari untuk 骗子, 欺骗, 依旧.",
                    newWords = listOf(
                        Word("w194_10", "骗子", "piànzi", "penipu", "Kosakata", "接到陌生电话要小心骗子", "Jiēdào mòshēng diànhuà yào xiǎoxīn piànzi", "Menerima telepon asing harus waspada penipu."),
                        Word("w194_11", "欺骗", "qīpiàn", "menipu / membohongi", "Kosakata", "十年过去了这里的风景依旧美丽", "Shí nián guòqù le zhèlǐ de fēngjǐng yījiù měilì", "Sepuluh tahun berlalu pemandangan di sini tetap indah."),
                        Word("w194_12", "依旧", "yījiù", "tetap seperti dulu", "Kosakata", "十年过去了这里的风景依旧美丽", "Shí nián guòqù le zhèlǐ de fēngjǐng yījiù měilì", "Sepuluh tahun berlalu pemandangan di sini tetap indah.")
                    ),
                    exercises = bab194Stage4Part1Exercises,
                    exercisesPart1 = bab194Stage4Part1Exercises,
                    exercisesPart2 = bab194Stage4Part2Exercises
                ),
                Lesson(
                    id = "u194_l5",
                    title = "Tentara, Tunanetra & Wisatawan",
                    subtitle = "Kosakata 军人, 盲人, 游人",
                    grammarNote = "Latihan percakapan sehari-hari untuk 军人, 盲人, 游人.",
                    newWords = listOf(
                        Word("w194_13", "军人", "jūnrén", "tentara / prajurit", "Kosakata", "哥哥退伍前是一名优秀军人", "Gēge tuìwǔ qián shì yì míng yōuxiù jūnrén", "Kakak sebelum pensiun adalah seorang prajurit unggul."),
                        Word("w194_14", "盲人", "mángrén", "tunanetra", "Kosakata", "周末西湖边的游人非常多", "Zhōumò Xīhú biān de yóurén fēicháng duō", "Akhir pekan wisatawan di tepi Danau Barat sangat banyak."),
                        Word("w194_15", "游人", "yóurén", "wisatawan / pengunjung", "Kosakata", "周末西湖边的游人非常多", "Zhōumò Xīhú biān de yóurén fēicháng duō", "Akhir pekan wisatawan di tepi Danau Barat sangat banyak.")
                    ),
                    exercises = bab194Stage5Part1Exercises,
                    exercisesPart1 = bab194Stage5Part1Exercises,
                    exercisesPart2 = bab194Stage5Part2Exercises
                ),
                Lesson(
                    id = "u194_l6",
                    title = "Menghadang, Menyalahkan & Menangkap",
                    subtitle = "Kosakata 拦, 赖, 捕",
                    grammarNote = "Latihan percakapan sehari-hari untuk 拦, 赖, 捕.",
                    newWords = listOf(
                        Word("w194_16", "拦", "lán", "menghadang / menghentikan", "Kosakata", "他在路边伸手拦了一辆出租车", "Tā zài lùbiān shēnshǒu lán le yí liàng chūzūchē", "Dia melambaikan tangan di pinggir jalan menyetop taksi."),
                        Word("w194_17", "赖", "lài", "menyalahkan / bermalasan", "Kosakata", "渔民清晨出海捕鱼", "Yúmín qīngchén chūhǎi bǔ yú", "Nelayan pagi-pagi melaut menangkap ikan."),
                        Word("w194_18", "捕", "bǔ", "menangkap (ikan/buruan)", "Kosakata", "渔民清晨出海捕鱼", "Yúmín qīngchén chūhǎi bǔ yú", "Nelayan pagi-pagi melaut menangkap ikan.")
                    ),
                    exercises = bab194Stage6Part1Exercises,
                    exercisesPart1 = bab194Stage6Part1Exercises,
                    exercisesPart2 = bab194Stage6Part2Exercises
                ),
                Lesson(
                    id = "u194_l7",
                    title = "Selotip & Tikus",
                    subtitle = "Kosakata 胶带, 老鼠",
                    grammarNote = "Latihan percakapan sehari-hari untuk 胶带, 老鼠.",
                    newWords = listOf(
                        Word("w194_19", "胶带", "jiāodài", "selotip / lakban", "Kosakata", "请帮我用胶带把纸箱封好", "Qǐng bāng wǒ yòng jiāodài bǎ zhǐxiāng fēng hǎo", "Tolong bantu saya merekatkan kardus dengan lakban."),
                        Word("w194_20", "老鼠", "lǎoshǔ", "tikus", "Kosakata", "书破了可以用透明胶带粘一下", "Shū pò le kěyǐ yòng tòumíng jiāodài zhān yíxià", "Buku yang sobek bisa direkatkan dengan selotip bening.")
                    ),
                    exercises = bab194Stage7Part1Exercises,
                    exercisesPart1 = bab194Stage7Part1Exercises,
                    exercisesPart2 = bab194Stage7Part2Exercises
                )
            )
        ),
        // BAB 195: Konflik Batin, Rekonsiliasi & Ketenangan Jiwa
        UnitCourse(
            id = "unit_195",
            unitNumber = 195,
            title = "Konflik Batin, Rekonsiliasi & Ketenangan Jiwa",
            subtitle = "Toleransi, pemaafan, ketenangan batin, dan berdamai dengan keadaan tingkat HSK 6",
            bannerTitle = "Ketenangan Jiwa",
            emoji = "🕊️",
            level = "Level 195 (HSK 6)",
            story = stories.getOrElse(194) { stories.first() },
            nodes = listOf(
                PathNode("u195_n1", "Mendengarkan, Menyetujui & Melepaskan Beban", Color(0xFF0D9488), NodeIconType.CAP, isCompleted = false, lessonId = "u195_l1"),
                PathNode("u195_n2", "Dengan Hati, Cermat & Khusus", Color(0xFF0D9488), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u195_l2"),
                PathNode("u195_n3", "Mengurai, Menjawab & Memulihkan", Color(0xFF0D9488), NodeIconType.CAP, isCompleted = false, lessonId = "u195_l3"),
                PathNode("u195_n4", "Bersama, Jauh & Sangat Cepat", Color(0xFF0D9488), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u195_l4"),
                PathNode("u195_n5", "Bersusah Payah, Melibatkan & Korban", Color(0xFF0D9488), NodeIconType.CAP, isCompleted = false, lessonId = "u195_l5"),
                PathNode("u195_n6", "Dekapan, Hamil & Menopang dengan Dua Tangan", Color(0xFF0D9488), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u195_l6"),
                PathNode("u195_n7", "Nenek & Tegas / Keras", Color(0xFF0D9488), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u195_l7"),
                PathNode("u195_n8", "Kuis Cerita Bab 195", Color(0xFF0D9488), NodeIconType.BOOK, isCompleted = false, lessonId = "u195_l1"),
                PathNode("u195_n9", "Review & Checkpoint Bab 195", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u195_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u195_l1",
                    title = "Mendengarkan, Menyetujui & Melepaskan Beban",
                    subtitle = "Kosakata 倾听, 认同, 释放",
                    grammarNote = "Latihan percakapan sehari-hari untuk 倾听, 认同, 释放.",
                    newWords = listOf(
                        Word("w195_1", "倾听", "qīngtīng", "mendengarkan dengan saksama", "Kosakata", "学会倾听是沟通的第一步", "Xuéhuì qīngtīng shì gōutōng de dìyī bù", "Belajar mendengarkan adalah langkah pertama komunikasi."),
                        Word("w195_2", "认同", "rèntóng", "setuju / mengakui", "Kosakata", "跑步可以帮我释放工作压力", "Pǎobù kěyǐ bāng wǒ shìfàng gōngzuò yālì", "Berlari bisa membantuku melepaskan tekanan kerja."),
                        Word("w195_3", "释放", "shìfàng", "melepaskan (tekanan/energi)", "Kosakata", "跑步可以帮我释放工作压力", "Pǎobù kěyǐ bāng wǒ shìfàng gōngzuò yālì", "Berlari bisa membantuku melepaskan tekanan kerja.")
                    ),
                    exercises = bab195Stage1Part1Exercises,
                    exercisesPart1 = bab195Stage1Part1Exercises,
                    exercisesPart2 = bab195Stage1Part2Exercises
                ),
                Lesson(
                    id = "u195_l2",
                    title = "Dengan Hati, Cermat & Khusus",
                    subtitle = "Kosakata 用心, 精心, 特意",
                    grammarNote = "Latihan percakapan sehari-hari untuk 用心, 精心, 特意.",
                    newWords = listOf(
                        Word("w195_4", "用心", "yòngxīn", "dengan sepenuh hati", "Kosakata", "只要用心做事就会有收获", "Zhǐyào yòngxīn zuò shì jiù huì yǒu shōuhuò", "Asal bekerja sepenuh hati pasti akan ada hasil."),
                        Word("w195_5", "精心", "jīngxīn", "dengan cermat / penuh perhatian", "Kosakata", "他特意绕路给我买了奶茶", "Tā tèyì ràolù gěi wǒ mǎi le nǎichá", "Dia khusus memutar jalan untuk membelikanku milk tea."),
                        Word("w195_6", "特意", "tèyì", "khusus / sengaja", "Kosakata", "他特意绕路给我买了奶茶", "Tā tèyì ràolù gěi wǒ mǎi le nǎichá", "Dia khusus memutar jalan untuk membelikanku milk tea.")
                    ),
                    exercises = bab195Stage2Part1Exercises,
                    exercisesPart1 = bab195Stage2Part1Exercises,
                    exercisesPart2 = bab195Stage2Part2Exercises
                ),
                Lesson(
                    id = "u195_l3",
                    title = "Mengurai, Menjawab & Memulihkan",
                    subtitle = "Kosakata 解, 解答, 还原",
                    grammarNote = "Latihan percakapan sehari-hari untuk 解, 解答, 还原.",
                    newWords = listOf(
                        Word("w195_7", "解", "jiě", "mengurai / memecahkan", "Kosakata", "这道数学题我终于解出来了", "Zhè dào shùxué tí wǒ zhōngyú jiě chūlái le", "Soal matematika ini akhirnya berhasil kupecahkan."),
                        Word("w195_8", "解答", "jiědá", "menjawab / menjelaskan", "Kosakata", "请把魔方还原成原来的样子", "Qǐng bǎ mófāng huányuán chéng yuánlái de yàngzi", "Tolong kembalikan rubik ke bentuk semula."),
                        Word("w195_9", "还原", "huányuán", "mengembalikan ke semula", "Kosakata", "请把魔方还原成原来的样子", "Qǐng bǎ mófāng huányuán chéng yuánlái de yàngzi", "Tolong kembalikan rubik ke bentuk semula.")
                    ),
                    exercises = bab195Stage3Part1Exercises,
                    exercisesPart1 = bab195Stage3Part1Exercises,
                    exercisesPart2 = bab195Stage3Part2Exercises
                ),
                Lesson(
                    id = "u195_l4",
                    title = "Bersama, Jauh & Sangat Cepat",
                    subtitle = "Kosakata 一同, 遥远, 飞速",
                    grammarNote = "Latihan percakapan sehari-hari untuk 一同, 遥远, 飞速.",
                    newWords = listOf(
                        Word("w195_10", "一同", "yìtóng", "bersama-sama", "Kosakata", "明天我们一同去机场接他吧", "Míngtiān wǒmen yìtóng qù jīchǎng jiē tā ba", "Besok ayo kita bersama-sama menjemputnya di bandara."),
                        Word("w195_11", "遥远", "yáoyuǎn", "jauh sekali", "Kosakata", "近年来科技发展非常飞速", "Jìn nián lái kējì fāzhǎn fēicháng fēisù", "Beberapa tahun terakhir teknologi berkembang sangat pesat."),
                        Word("w195_12", "飞速", "fēisù", "melaju sangat cepat", "Kosakata", "近年来科技发展非常飞速", "Jìn nián lái kējì fāzhǎn fēicháng fēisù", "Beberapa tahun terakhir teknologi berkembang sangat pesat.")
                    ),
                    exercises = bab195Stage4Part1Exercises,
                    exercisesPart1 = bab195Stage4Part1Exercises,
                    exercisesPart2 = bab195Stage4Part2Exercises
                ),
                Lesson(
                    id = "u195_l5",
                    title = "Bersusah Payah, Melibatkan & Korban",
                    subtitle = "Kosakata 好容易, 涉及, 伤亡",
                    grammarNote = "Latihan percakapan sehari-hari untuk 好容易, 涉及, 伤亡.",
                    newWords = listOf(
                        Word("w195_13", "好容易", "hǎoróngyì", "dengan susah payah akhirnya", "Kosakata", "我好容易才抢到演唱会门票", "Wǒ hǎoróngyì cái qiǎng dào yǎnchànghuì ménpiào", "Dengan susah payah akhirnya saya dapat tiket konser."),
                        Word("w195_14", "涉及", "shèjí", "menyangkut / melibatkan", "Kosakata", "幸好这次地震没有造成人员伤亡", "Xìnghǎo zhè cì dìzhèn méiyǒu zàochéng rényuán shāngwáng", "Untungnya gempa kali ini tidak menimbulkan korban jiwa."),
                        Word("w195_15", "伤亡", "shāngwáng", "korban luka dan jiwa", "Kosakata", "幸好这次地震没有造成人员伤亡", "Xìnghǎo zhè cì dìzhèn méiyǒu zàochéng rényuán shāngwáng", "Untungnya gempa kali ini tidak menimbulkan korban jiwa.")
                    ),
                    exercises = bab195Stage5Part1Exercises,
                    exercisesPart1 = bab195Stage5Part1Exercises,
                    exercisesPart2 = bab195Stage5Part2Exercises
                ),
                Lesson(
                    id = "u195_l6",
                    title = "Dekapan, Hamil & Menopang dengan Dua Tangan",
                    subtitle = "Kosakata 怀, 怀孕, 捧",
                    grammarNote = "Latihan percakapan sehari-hari untuk 怀, 怀孕, 捧.",
                    newWords = listOf(
                        Word("w195_16", "怀", "huái", "pelukan / mengandung / menyimpan rasa", "Kosakata", "小猫舒服地睡在我怀里", "Xiǎomāo shūfu de shuì zài wǒ huái lǐ", "Anak kucing tidur nyaman di pelukanku."),
                        Word("w195_17", "怀孕", "huáiyùn", "hamil", "Kosakata", "她手里捧着一束鲜花", "Tā shǒu lǐ pěng zhe yí shù xiānhuā", "Di tangannya dia memegang seikat bunga segar."),
                        Word("w195_18", "捧", "pěng", "memegang dengan kedua tangan", "Kosakata", "她手里捧着一束鲜花", "Tā shǒu lǐ pěng zhe yí shù xiānhuā", "Di tangannya dia memegang seikat bunga segar.")
                    ),
                    exercises = bab195Stage6Part1Exercises,
                    exercisesPart1 = bab195Stage6Part1Exercises,
                    exercisesPart2 = bab195Stage6Part2Exercises
                ),
                Lesson(
                    id = "u195_l7",
                    title = "Nenek & Tegas / Keras",
                    subtitle = "Kosakata 老太太, 狠",
                    grammarNote = "Latihan percakapan sehari-hari untuk 老太太, 狠.",
                    newWords = listOf(
                        Word("w195_19", "老太太", "lǎotàitai", "nenek / ibu tua", "Kosakata", "公交车上我给一位老太太让了座", "Gōngjiāochē shàng wǒ gěi yí wèi lǎotàitai ràng le zuò", "Di bus saya memberi tempat duduk pada seorang nenek."),
                        Word("w195_20", "狠", "hěn", "tegas / tega / kejam", "Kosakata", "那位老太太的笑容特别慈祥", "Nà wèi lǎotàitai de xiàoróng tèbié cíxiáng", "Senyuman nenek itu sangat ramah dan hangat.")
                    ),
                    exercises = bab195Stage7Part1Exercises,
                    exercisesPart1 = bab195Stage7Part1Exercises,
                    exercisesPart2 = bab195Stage7Part2Exercises
                )
            )
        ),
        // BAB 196: Struktur Keluarga, Generasi & Pengasuhan Anak
        UnitCourse(
            id = "unit_196",
            unitNumber = 196,
            title = "Struktur Keluarga, Generasi & Pengasuhan Anak",
            subtitle = "Hubungan antargenerasi, mendidik anak, pernikahan, dan keharmonisan rumah tangga tingkat HSK 6",
            bannerTitle = "Keluarga & Generasi",
            emoji = "🏡",
            level = "Level 196 (HSK 6)",
            story = stories.getOrElse(195) { stories.first() },
            nodes = listOf(
                PathNode("u196_n1", "Pernikahan, Tunangan & Lamaran", Color(0xFFEA580C), NodeIconType.CAP, isCompleted = false, lessonId = "u196_l1"),
                PathNode("u196_n2", "Tetua, Leluhur & Keturunan", Color(0xFFEA580C), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u196_l2"),
                PathNode("u196_n3", "Keluarga, Kampung Halaman & Seumur Hidup", Color(0xFFEA580C), NodeIconType.CAP, isCompleted = false, lessonId = "u196_l3"),
                PathNode("u196_n4", "Mendidik, Anak-anak & Keponakan", Color(0xFFEA580C), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u196_l4"),
                PathNode("u196_n5", "Leher, Tenggorokan & Janggut", Color(0xFFEA580C), NodeIconType.CAP, isCompleted = false, lessonId = "u196_l5"),
                PathNode("u196_n6", "Menyelenggarakan, Harga/Pengorbanan & Pangeran", Color(0xFFEA580C), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u196_l6"),
                PathNode("u196_n7", "Roda & Bidak Catur", Color(0xFFEA580C), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u196_l7"),
                PathNode("u196_n8", "Kuis Cerita Bab 196", Color(0xFFEA580C), NodeIconType.BOOK, isCompleted = false, lessonId = "u196_l1"),
                PathNode("u196_n9", "Review & Checkpoint Bab 196", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u196_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u196_l1",
                    title = "Pernikahan, Tunangan & Lamaran",
                    subtitle = "Kosakata 婚姻, 订婚, 求婚",
                    grammarNote = "Latihan percakapan sehari-hari untuk 婚姻, 订婚, 求婚.",
                    newWords = listOf(
                        Word("w196_1", "婚姻", "hūnyīn", "pernikahan", "Kosakata", "幸福的婚姻需要双方共同经营", "Xìngfú de hūnyīn xūyào shuāngfāng gòngtóng jīngyíng", "Pernikahan yang bahagia butuh dijalani bersama oleh kedua pihak."),
                        Word("w196_2", "订婚", "dìnghūn", "bertunangan", "Kosakata", "他在海边浪漫地向她求婚了", "Tā zài hǎibiān làngmàn de xiàng tā qiúhūn le", "Dia melamarnya secara romantis di tepi pantai."),
                        Word("w196_3", "求婚", "qiúhūn", "melamar", "Kosakata", "他在海边浪漫地向她求婚了", "Tā zài hǎibiān làngmàn de xiàng tā qiúhūn le", "Dia melamarnya secara romantis di tepi pantai.")
                    ),
                    exercises = bab196Stage1Part1Exercises,
                    exercisesPart1 = bab196Stage1Part1Exercises,
                    exercisesPart2 = bab196Stage1Part2Exercises
                ),
                Lesson(
                    id = "u196_l2",
                    title = "Tetua, Leluhur & Keturunan",
                    subtitle = "Kosakata 长辈, 祖先, 后代",
                    grammarNote = "Latihan percakapan sehari-hari untuk 长辈, 祖先, 后代.",
                    newWords = listOf(
                        Word("w196_4", "长辈", "zhǎngbèi", "orang yang lebih tua / tetua", "Kosakata", "春节时晚辈要给长辈拜年", "Chūnjié shí wǎnbèi yào gěi zhǎngbèi bàinián", "Saat Imlek yang muda memberi salam tahun baru pada yang lebih tua."),
                        Word("w196_5", "祖先", "zǔxiān", "leluhur / nenek moyang", "Kosakata", "保护环境是为了造福后代", "Bǎohù huánjìng shì wèile zàofú hòudài", "Melindungi lingkungan adalah demi kesejahteraan generasi penerus."),
                        Word("w196_6", "后代", "hòudài", "keturunan / generasi penerus", "Kosakata", "保护环境是为了造福后代", "Bǎohù huánjìng shì wèile zàofú hòudài", "Melindungi lingkungan adalah demi kesejahteraan generasi penerus.")
                    ),
                    exercises = bab196Stage2Part1Exercises,
                    exercisesPart1 = bab196Stage2Part1Exercises,
                    exercisesPart2 = bab196Stage2Part2Exercises
                ),
                Lesson(
                    id = "u196_l3",
                    title = "Keluarga, Kampung Halaman & Seumur Hidup",
                    subtitle = "Kosakata 家属, 家园, 一辈子",
                    grammarNote = "Latihan percakapan sehari-hari untuk 家属, 家园, 一辈子.",
                    newWords = listOf(
                        Word("w196_7", "家属", "jiāshǔ", "anggota keluarga", "Kosakata", "医院门口有许多等待的病人家属", "Yīyuàn ménkǒu yǒu xǔduō děngdài de bìngrén jiāshǔ", "Di depan rumah sakit ada banyak keluarga pasien yang menunggu."),
                        Word("w196_8", "家园", "jiāyuán", "kampung halaman / rumah bersama", "Kosakata", "爷爷奶奶恩爱地走过了一辈子", "Yéye nǎinai ēn’ài de zǒuguò le yíbèizi", "Kakek dan nenek menjalani seumur hidup dengan penuh kasih."),
                        Word("w196_9", "一辈子", "yíbèizi", "seumur hidup", "Kosakata", "爷爷奶奶恩爱地走过了一辈子", "Yéye nǎinai ēn’ài de zǒuguò le yíbèizi", "Kakek dan nenek menjalani seumur hidup dengan penuh kasih.")
                    ),
                    exercises = bab196Stage3Part1Exercises,
                    exercisesPart1 = bab196Stage3Part1Exercises,
                    exercisesPart2 = bab196Stage3Part2Exercises
                ),
                Lesson(
                    id = "u196_l4",
                    title = "Mendidik, Anak-anak & Keponakan",
                    subtitle = "Kosakata 培育, 少儿, 侄子",
                    grammarNote = "Latihan percakapan sehari-hari untuk 培育, 少儿, 侄子.",
                    newWords = listOf(
                        Word("w196_10", "培育", "péiyù", "membina / menumbuhkan", "Kosakata", "学校致力于培育优秀的人才", "Xuéxiào zhìlì yú péiyù yōuxiù de réncái", "Sekolah berkomitmen membina talenta unggul."),
                        Word("w196_11", "少儿", "shào’ér", "anak-anak dan remaja", "Kosakata", "我的小侄子今年上小学一年级", "Wǒ de xiǎo zhízi jīnnián shàng xiǎoxué yìniánjí", "Keponakan laki-laki saya tahun ini masuk kelas satu SD."),
                        Word("w196_12", "侄子", "zhízi", "keponakan laki-laki", "Kosakata", "我的小侄子今年上小学一年级", "Wǒ de xiǎo zhízi jīnnián shàng xiǎoxué yìniánjí", "Keponakan laki-laki saya tahun ini masuk kelas satu SD.")
                    ),
                    exercises = bab196Stage4Part1Exercises,
                    exercisesPart1 = bab196Stage4Part1Exercises,
                    exercisesPart2 = bab196Stage4Part2Exercises
                ),
                Lesson(
                    id = "u196_l5",
                    title = "Leher, Tenggorokan & Janggut",
                    subtitle = "Kosakata 脖子, 嗓子, 胡子",
                    grammarNote = "Latihan percakapan sehari-hari untuk 脖子, 嗓子, 胡子.",
                    newWords = listOf(
                        Word("w196_13", "脖子", "bózi", "leher", "Kosakata", "低头看手机太久脖子很酸", "Dītóu kàn shǒujī tài jiǔ bózi hěn suān", "Menunduk melihat ponsel terlalu lama membuat leher pegal."),
                        Word("w196_14", "嗓子", "sǎngzi", "tenggorokan / suara", "Kosakata", "爸爸每天早上都会刮胡子", "Bàba měitiān zǎoshang dōu huì guā húzi", "Ayah setiap pagi selalu mencukur jenggot."),
                        Word("w196_15", "胡子", "húzi", "jenggot / kumis", "Kosakata", "爸爸每天早上都会刮胡子", "Bàba měitiān zǎoshang dōu huì guā húzi", "Ayah setiap pagi selalu mencukur jenggot.")
                    ),
                    exercises = bab196Stage5Part1Exercises,
                    exercisesPart1 = bab196Stage5Part1Exercises,
                    exercisesPart2 = bab196Stage5Part2Exercises
                ),
                Lesson(
                    id = "u196_l6",
                    title = "Menyelenggarakan, Harga/Pengorbanan & Pangeran",
                    subtitle = "Kosakata 承办, 代价, 王子",
                    grammarNote = "Latihan percakapan sehari-hari untuk 承办, 代价, 王子.",
                    newWords = listOf(
                        Word("w196_16", "承办", "chéngbàn", "menyelenggarakan / menjadi tuan rumah", "Kosakata", "这座城市成功承办了国际运动会", "Zhè zuò chéngshì chénggōng chéngbàn le guójì yùndònghuì", "Kota ini sukses menyelenggarakan pesta olahraga internasional."),
                        Word("w196_17", "代价", "dàijià", "harga yang harus dibayar / pengorbanan", "Kosakata", "童话故事里的王子勇敢又善良", "Tónghuà gùshi lǐ de wángzǐ yǒnggǎn yòu shànliáng", "Pangeran dalam dongeng itu berani dan baik hati."),
                        Word("w196_18", "王子", "wángzǐ", "pangeran", "Kosakata", "童话故事里的王子勇敢又善良", "Tónghuà gùshi lǐ de wángzǐ yǒnggǎn yòu shànliáng", "Pangeran dalam dongeng itu berani dan baik hati.")
                    ),
                    exercises = bab196Stage6Part1Exercises,
                    exercisesPart1 = bab196Stage6Part1Exercises,
                    exercisesPart2 = bab196Stage6Part2Exercises
                ),
                Lesson(
                    id = "u196_l7",
                    title = "Roda & Bidak Catur",
                    subtitle = "Kosakata 轮子, 棋子",
                    grammarNote = "Latihan percakapan sehari-hari untuk 轮子, 棋子.",
                    newWords = listOf(
                        Word("w196_19", "轮子", "lúnzi", "roda", "Kosakata", "行李箱的轮子坏了得去修一下", "Xínglixiāng de lúnzi huài le děi qù xiū yíxià", "Roda koper rusak, harus segera diperbaiki."),
                        Word("w196_20", "棋子", "qízǐ", "bidak catur", "Kosakata", "这辆自行车的轮子转得很顺畅", "Zhè liàng zìxíngchē de lúnzi zhuàn de hěn shùnchàng", "Roda sepeda ini berputar sangat mulus.")
                    ),
                    exercises = bab196Stage7Part1Exercises,
                    exercisesPart1 = bab196Stage7Part1Exercises,
                    exercisesPart2 = bab196Stage7Part2Exercises
                )
            )
        ),
        // BAB 197: Kehidupan Sehari-hari, Sandang, Pangan & Papan
        UnitCourse(
            id = "unit_197",
            unitNumber = 197,
            title = "Kehidupan Sehari-hari, Sandang, Pangan & Papan",
            subtitle = "Kebutuhan pokok, rumah tangga, barang harian, dan kehidupan sehari-hari tingkat HSK 6",
            bannerTitle = "Sandang Pangan Papan",
            emoji = "🏠",
            level = "Level 197 (HSK 6)",
            story = stories.getOrElse(196) { stories.first() },
            nodes = listOf(
                PathNode("u197_n1", "Kebutuhan Pokok, Rumah Tangga & Hunian", Color(0xFFD97706), NodeIconType.CAP, isCompleted = false, lessonId = "u197_l1"),
                PathNode("u197_n2", "Masakan Rumahan, Bersantap & Air Minum", Color(0xFFD97706), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u197_l2"),
                PathNode("u197_n3", "Keluarga/KK, Sumur & Menjemur", Color(0xFFD97706), NodeIconType.CAP, isCompleted = false, lessonId = "u197_l3"),
                PathNode("u197_n4", "Baru-baru Ini, Siang Malam & Kian Hari", Color(0xFFD97706), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u197_l4"),
                PathNode("u197_n5", "Giat Belajar, Diterima Kerja & Khusus", Color(0xFFD97706), NodeIconType.CAP, isCompleted = false, lessonId = "u197_l5"),
                PathNode("u197_n6", "Kompensasi, Layak & Kategori", Color(0xFFD97706), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u197_l6"),
                PathNode("u197_n7", "Milimeter & Oseania", Color(0xFFD97706), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u197_l7"),
                PathNode("u197_n8", "Kuis Cerita Bab 197", Color(0xFFD97706), NodeIconType.BOOK, isCompleted = false, lessonId = "u197_l1"),
                PathNode("u197_n9", "Review & Checkpoint Bab 197", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u197_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u197_l1",
                    title = "Kebutuhan Pokok, Rumah Tangga & Hunian",
                    subtitle = "Kosakata 衣食住行, 家居, 住宅",
                    grammarNote = "Latihan percakapan sehari-hari untuk 衣食住行, 家居, 住宅.",
                    newWords = listOf(
                        Word("w197_1", "衣食住行", "yīshízhùxíng", "sandang pangan papan transportasi", "Kosakata", "老百姓最关心的就是衣食住行", "Lǎobǎixìng zuì guānxīn de jiùshì yīshízhùxíng", "Yang paling diperhatikan warga adalah kebutuhan pokok sehari-hari."),
                        Word("w197_2", "家居", "jiājū", "perabot / kehidupan rumah", "Kosakata", "这片住宅小区绿化做得真好", "Zhè piàn zhùzhái xiǎoqū lǜhuà zuò de zhēn hǎo", "Penghijauan kompleks hunian ini sangat bagus."),
                        Word("w197_3", "住宅", "zhùzhái", "rumah tinggal / hunian", "Kosakata", "这片住宅小区绿化做得真好", "Zhè piàn zhùzhái xiǎoqū lǜhuà zuò de zhēn hǎo", "Penghijauan kompleks hunian ini sangat bagus.")
                    ),
                    exercises = bab197Stage1Part1Exercises,
                    exercisesPart1 = bab197Stage1Part1Exercises,
                    exercisesPart2 = bab197Stage1Part2Exercises
                ),
                Lesson(
                    id = "u197_l2",
                    title = "Masakan Rumahan, Bersantap & Air Minum",
                    subtitle = "Kosakata 家常, 用餐, 饮用水",
                    grammarNote = "Latihan percakapan sehari-hari untuk 家常, 用餐, 饮用水.",
                    newWords = listOf(
                        Word("w197_4", "家常", "jiācháng", "rumahan / sehari-hari", "Kosakata", "我最爱吃妈妈做的家常菜", "Wǒ zuì ài chī māma zuò de jiācháng cài", "Saya paling suka makan masakan rumahan buatan ibu."),
                        Word("w197_5", "用餐", "yòngcān", "bersantap / makan", "Kosakata", "公园里设有免费的饮用水机器", "Gōngyuán lǐ shèyǒu miǎnfèi de yǐnyòngshuǐ jīqì", "Di taman tersedia mesin air minum gratis."),
                        Word("w197_6", "饮用水", "yǐnyòngshuǐ", "air minum", "Kosakata", "公园里设有免费的饮用水机器", "Gōngyuán lǐ shèyǒu miǎnfèi de yǐnyòngshuǐ jīqì", "Di taman tersedia mesin air minum gratis.")
                    ),
                    exercises = bab197Stage2Part1Exercises,
                    exercisesPart1 = bab197Stage2Part1Exercises,
                    exercisesPart2 = bab197Stage2Part2Exercises
                ),
                Lesson(
                    id = "u197_l3",
                    title = "Keluarga/KK, Sumur & Menjemur",
                    subtitle = "Kosakata 户, 井, 晾",
                    grammarNote = "Latihan percakapan sehari-hari untuk 户, 井, 晾.",
                    newWords = listOf(
                        Word("w197_7", "户", "hù", "kepala keluarga / rumah tangga", "Kosakata", "这个村子一共有两百多户人家", "Zhège cūnzi yígòng yǒu liǎngbǎi duō hù rénjia", "Desa ini seluruhnya memiliki lebih dari dua ratus keluarga."),
                        Word("w197_8", "井", "jǐng", "sumur", "Kosakata", "太阳出来了快把衣服拿出去晾", "Tàiyáng chūlái le kuài bǎ yīfu ná chūqù liàng", "Matahari sudah keluar, cepat jemur pakaian di luar."),
                        Word("w197_9", "晾", "liàng", "menjemur / menganginkan", "Kosakata", "太阳出来了快把衣服拿出去晾", "Tàiyáng chūlái le kuài bǎ yīfu ná chūqù liàng", "Matahari sudah keluar, cepat jemur pakaian di luar.")
                    ),
                    exercises = bab197Stage3Part1Exercises,
                    exercisesPart1 = bab197Stage3Part1Exercises,
                    exercisesPart2 = bab197Stage3Part2Exercises
                ),
                Lesson(
                    id = "u197_l4",
                    title = "Baru-baru Ini, Siang Malam & Kian Hari",
                    subtitle = "Kosakata 日前, 日夜, 日益",
                    grammarNote = "Latihan percakapan sehari-hari untuk 日前, 日夜, 日益.",
                    newWords = listOf(
                        Word("w197_10", "日前", "rìqián", "beberapa hari lalu", "Kosakata", "日前这项新政策已经正式实施", "Rìqián zhè xiàng xīn zhèngcè yǐjīng zhèngshì shīshī", "Beberapa hari lalu kebijakan baru ini resmi berlaku."),
                        Word("w197_11", "日夜", "rìyè", "siang dan malam", "Kosakata", "随着科技进步生活变得日益便利", "Suízhe kējì jìnbù shēnghuó biànde rìyì biànlì", "Seiring kemajuan teknologi hidup kian hari makin praktis."),
                        Word("w197_12", "日益", "rìyì", "hari demi hari semakin", "Kosakata", "随着科技进步生活变得日益便利", "Suízhe kējì jìnbù shēnghuó biànde rìyì biànlì", "Seiring kemajuan teknologi hidup kian hari makin praktis.")
                    ),
                    exercises = bab197Stage4Part1Exercises,
                    exercisesPart1 = bab197Stage4Part1Exercises,
                    exercisesPart2 = bab197Stage4Part2Exercises
                ),
                Lesson(
                    id = "u197_l5",
                    title = "Giat Belajar, Diterima Kerja & Khusus",
                    subtitle = "Kosakata 用功, 录用, 专用",
                    grammarNote = "Latihan percakapan sehari-hari untuk 用功, 录用, 专用.",
                    newWords = listOf(
                        Word("w197_13", "用功", "yònggōng", "giat / tekun belajar", "Kosakata", "弟弟这学期学习非常用功", "Dìdi zhè xuéqī xuéxí fēicháng yònggōng", "Adik semester ini belajar sangat giat."),
                        Word("w197_14", "录用", "lùyòng", "menerima (pegawai)", "Kosakata", "这条车道是公交车专用的", "Zhètiáo chēdào shì gōngjiāochē zhuānyòng de", "Jalur ini khusus untuk bus umum."),
                        Word("w197_15", "专用", "zhuānyòng", "khusus untuk", "Kosakata", "这条车道是公交车专用的", "Zhètiáo chēdào shì gōngjiāochē zhuānyòng de", "Jalur ini khusus untuk bus umum.")
                    ),
                    exercises = bab197Stage5Part1Exercises,
                    exercisesPart1 = bab197Stage5Part1Exercises,
                    exercisesPart2 = bab197Stage5Part2Exercises
                ),
                Lesson(
                    id = "u197_l6",
                    title = "Kompensasi, Layak & Kategori",
                    subtitle = "Kosakata 补偿, 可行, 类别",
                    grammarNote = "Latihan percakapan sehari-hari untuk 补偿, 可行, 类别.",
                    newWords = listOf(
                        Word("w197_16", "补偿", "bǔcháng", "ganti rugi / kompensasi", "Kosakata", "航班延误后航空公司给了乘客补偿", "Hángbān yánwù hòu hángkōnggōngsī gěi le chéngkè bǔcháng", "Setelah penerbangan tertunda maskapai memberi kompensasi penumpang."),
                        Word("w197_17", "可行", "kěxíng", "layak / dapat dilaksanakan", "Kosakata", "请按垃圾类别正确投放", "Qǐng àn lājī lèibié zhèngquè tóufàng", "Tolong buang sampah sesuai kategorinya dengan benar."),
                        Word("w197_18", "类别", "lèibié", "kategori / golongan", "Kosakata", "请按垃圾类别正确投放", "Qǐng àn lājī lèibié zhèngquè tóufàng", "Tolong buang sampah sesuai kategorinya dengan benar.")
                    ),
                    exercises = bab197Stage6Part1Exercises,
                    exercisesPart1 = bab197Stage6Part1Exercises,
                    exercisesPart2 = bab197Stage6Part2Exercises
                ),
                Lesson(
                    id = "u197_l7",
                    title = "Milimeter & Oseania",
                    subtitle = "Kosakata 毫米, 大洋洲",
                    grammarNote = "Latihan percakapan sehari-hari untuk 毫米, 大洋洲.",
                    newWords = listOf(
                        Word("w197_19", "毫米", "háomǐ", "milimeter", "Kosakata", "这块手表的厚度只有八毫米", "Zhè kuài shǒubiǎo de hòudù zhǐyǒu bā háomǐ", "Ketebalan jam tangan ini hanya delapan milimeter."),
                        Word("w197_20", "大洋洲", "Dàyángzhōu", "Oseania", "Kosakata", "今天的降雨量达到了三十毫米", "Jīntiān de jiàngyǔliàng dádào le sānshí háomǐ", "Curah hujan hari ini mencapai tiga puluh milimeter.")
                    ),
                    exercises = bab197Stage7Part1Exercises,
                    exercisesPart1 = bab197Stage7Part1Exercises,
                    exercisesPart2 = bab197Stage7Part2Exercises
                )
            )
        ),
        // BAB 198: Keramaian Kota, Komunitas & Kehidupan Bertetangga
        UnitCourse(
            id = "unit_198",
            unitNumber = 198,
            title = "Keramaian Kota, Komunitas & Kehidupan Bertetangga",
            subtitle = "Kehidupan warga, keramaian kota, komunitas lokal, dan dinamika lingkungan tingkat HSK 6",
            bannerTitle = "Kota & Komunitas",
            emoji = "🏙️",
            level = "Level 198 (HSK 6)",
            story = stories.getOrElse(197) { stories.first() },
            nodes = listOf(
                PathNode("u198_n1", "Metropolis, Kota Kecil & Ribuan Keluarga", Color(0xFF0284C7), NodeIconType.CAP, isCompleted = false, lessonId = "u198_l1"),
                PathNode("u198_n2", "Jalanan, Padat & Kota Pekan", Color(0xFF0284C7), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u198_l2"),
                PathNode("u198_n3", "Pabrik, Merekrut & Les Tambahan", Color(0xFF0284C7), NodeIconType.CAP, isCompleted = false, lessonId = "u198_l3"),
                PathNode("u198_n4", "Dini Hari, Menakjubkan & Kering", Color(0xFF0284C7), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u198_l4"),
                PathNode("u198_n5", "Ketinggian, Permukaan Laut & Puncak Gunung", Color(0xFF0284C7), NodeIconType.CAP, isCompleted = false, lessonId = "u198_l5"),
                PathNode("u198_n6", "Menghalangi, Mengubur & Mencetak", Color(0xFF0284C7), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u198_l6"),
                PathNode("u198_n7", "Orang Lain & Korek Api", Color(0xFF0284C7), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u198_l7"),
                PathNode("u198_n8", "Kuis Cerita Bab 198", Color(0xFF0284C7), NodeIconType.BOOK, isCompleted = false, lessonId = "u198_l1"),
                PathNode("u198_n9", "Review & Checkpoint Bab 198", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u198_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u198_l1",
                    title = "Metropolis, Kota Kecil & Ribuan Keluarga",
                    subtitle = "Kosakata 都市, 城镇, 千家万户",
                    grammarNote = "Latihan percakapan sehari-hari untuk 都市, 城镇, 千家万户.",
                    newWords = listOf(
                        Word("w198_1", "都市", "dūshì", "kota metropolitan", "Kosakata", "大都市的生活节奏通常比较快", "Dà dūshì de shēnghuó jiézòu tōngcháng bǐjiào kuài", "Ritme hidup kota metropolitan biasanya cukup cepat."),
                        Word("w198_2", "城镇", "chéngzhèn", "kota dan pekan", "Kosakata", "互联网已经走进了千家万户", "Hùliánwǎng yǐjīng zǒujìn le qiānjiāwànhù", "Internet sudah masuk ke ribuan rumah tangga."),
                        Word("w198_3", "千家万户", "qiānjiāwànhù", "ribuan rumah tangga / seluruh warga", "Kosakata", "互联网已经走进了千家万户", "Hùliánwǎng yǐjīng zǒujìn le qiānjiāwànhù", "Internet sudah masuk ke ribuan rumah tangga.")
                    ),
                    exercises = bab198Stage1Part1Exercises,
                    exercisesPart1 = bab198Stage1Part1Exercises,
                    exercisesPart2 = bab198Stage1Part2Exercises
                ),
                Lesson(
                    id = "u198_l2",
                    title = "Jalanan, Padat & Kota Pekan",
                    subtitle = "Kosakata 街头, 拥挤, 镇",
                    grammarNote = "Latihan percakapan sehari-hari untuk 街头, 拥挤, 镇.",
                    newWords = listOf(
                        Word("w198_4", "街头", "jiētóu", "jalanan / sudut jalan", "Kosakata", "秋天的街头落满了金黄的树叶", "Qiūtiān de jiētóu luòmǎn le jīnhuáng de shùyè", "Jalanan musim gugur dipenuhi daun gugur keemasan."),
                        Word("w198_5", "拥挤", "yōngjǐ", "padat / berdesakan", "Kosakata", "这个江南古镇风景如画", "Zhège Jiāngnán gǔ zhèn fēngjǐng rú huà", "Kota tua Jiangnan ini pemandangannya bagai lukisan."),
                        Word("w198_6", "镇", "zhèn", "kota kecil / pekan", "Kosakata", "这个江南古镇风景如画", "Zhège Jiāngnán gǔ zhèn fēngjǐng rú huà", "Kota tua Jiangnan ini pemandangannya bagai lukisan.")
                    ),
                    exercises = bab198Stage2Part1Exercises,
                    exercisesPart1 = bab198Stage2Part1Exercises,
                    exercisesPart2 = bab198Stage2Part2Exercises
                ),
                Lesson(
                    id = "u198_l3",
                    title = "Pabrik, Merekrut & Les Tambahan",
                    subtitle = "Kosakata 厂家, 用人, 补课",
                    grammarNote = "Latihan percakapan sehari-hari untuk 厂家, 用人, 补课.",
                    newWords = listOf(
                        Word("w198_7", "厂家", "chǎngjiā", "pabrik / produsen", "Kosakata", "这批货物是直接从厂家发货的", "Zhè pī huòwù shì zhíjiē cóng chǎngjiā fāhuò de", "Barang ini dikirim langsung dari pabrik."),
                        Word("w198_8", "用人", "yòngrén", "mempekerjakan / kebutuhan SDM", "Kosakata", "因为生病请假他周末需要补课", "Yīnwèi shēngbìng qǐngjià tā zhōumò xūyào bǔkè", "Karena izin sakit dia perlu kelas pengganti di akhir pekan."),
                        Word("w198_9", "补课", "bǔkè", "les tambahan / kelas pengganti", "Kosakata", "因为生病请假他周末需要补课", "Yīnwèi shēngbìng qǐngjià tā zhōumò xūyào bǔkè", "Karena izin sakit dia perlu kelas pengganti di akhir pekan.")
                    ),
                    exercises = bab198Stage3Part1Exercises,
                    exercisesPart1 = bab198Stage3Part1Exercises,
                    exercisesPart2 = bab198Stage3Part2Exercises
                ),
                Lesson(
                    id = "u198_l4",
                    title = "Dini Hari, Menakjubkan & Kering",
                    subtitle = "Kosakata 凌晨, 惊人, 干燥",
                    grammarNote = "Latihan percakapan sehari-hari untuk 凌晨, 惊人, 干燥.",
                    newWords = listOf(
                        Word("w198_10", "凌晨", "língchén", "dini hari", "Kosakata", "他们凌晨四点就出发去看日出", "Tāmen língchén sì diǎn jiù chūfā qù kàn rìchū", "Mereka berangkat pukul empat dini hari untuk melihat matahari terbit."),
                        Word("w198_11", "惊人", "jīngrén", "menakjubkan / mencengangkan", "Kosakata", "北方的冬天气候比较干燥", "Běifāng de dōngtiān qìhòu bǐjiào gānzào", "Iklim musim dingin di utara cukup kering."),
                        Word("w198_12", "干燥", "gānzào", "kering (udara/kulit)", "Kosakata", "北方的冬天气候比较干燥", "Běifāng de dōngtiān qìhòu bǐjiào gānzào", "Iklim musim dingin di utara cukup kering.")
                    ),
                    exercises = bab198Stage4Part1Exercises,
                    exercisesPart1 = bab198Stage4Part1Exercises,
                    exercisesPart2 = bab198Stage4Part2Exercises
                ),
                Lesson(
                    id = "u198_l5",
                    title = "Ketinggian, Permukaan Laut & Puncak Gunung",
                    subtitle = "Kosakata 海拔, 海面, 山顶",
                    grammarNote = "Latihan percakapan sehari-hari untuk 海拔, 海面, 山顶.",
                    newWords = listOf(
                        Word("w198_13", "海拔", "hǎibá", "ketinggian di atas permukaan laut", "Kosakata", "这座雪山的海拔超过五千米", "Zhè zuò xuěshān de hǎibá chāoguò wǔqiān mǐ", "Ketinggian gunung salju ini melebihi lima ribu meter."),
                        Word("w198_14", "海面", "hǎimiàn", "permukaan laut", "Kosakata", "我们爬了两小时终于到达山顶", "Wǒmen pá le liǎng xiǎoshí zhōngyú dàodá shāndǐng", "Kami mendaki dua jam akhirnya sampai di puncak gunung."),
                        Word("w198_15", "山顶", "shāndǐng", "puncak gunung", "Kosakata", "我们爬了两小时终于到达山顶", "Wǒmen pá le liǎng xiǎoshí zhōngyú dàodá shāndǐng", "Kami mendaki dua jam akhirnya sampai di puncak gunung.")
                    ),
                    exercises = bab198Stage5Part1Exercises,
                    exercisesPart1 = bab198Stage5Part1Exercises,
                    exercisesPart2 = bab198Stage5Part2Exercises
                ),
                Lesson(
                    id = "u198_l6",
                    title = "Menghalangi, Mengubur & Mencetak",
                    subtitle = "Kosakata 阻挡, 埋, 印",
                    grammarNote = "Latihan percakapan sehari-hari untuk 阻挡, 埋, 印.",
                    newWords = listOf(
                        Word("w198_16", "阻挡", "zǔdǎng", "menghalangi / membendung", "Kosakata", "大雨也无法阻挡大家前进的脚步", "Dàyǔ yě wúfǎ zǔdǎng dàjiā qiánjìn de jiǎobù", "Hujan deras pun tidak bisa menghalangi langkah maju semua orang."),
                        Word("w198_17", "埋", "mái", "mengubur / membenamkan", "Kosakata", "这本画册印得非常清晰", "Zhè běn huàcè yìn de fēicháng qīngxī", "Buku album gambar ini dicetak sangat jelas."),
                        Word("w198_18", "印", "yìn", "mencetak / cap / bekas", "Kosakata", "这本画册印得非常清晰", "Zhè běn huàcè yìn de fēicháng qīngxī", "Buku album gambar ini dicetak sangat jelas.")
                    ),
                    exercises = bab198Stage6Part1Exercises,
                    exercisesPart1 = bab198Stage6Part1Exercises,
                    exercisesPart2 = bab198Stage6Part2Exercises
                ),
                Lesson(
                    id = "u198_l7",
                    title = "Orang Lain & Korek Api",
                    subtitle = "Kosakata 人家, 火柴",
                    grammarNote = "Latihan percakapan sehari-hari untuk 人家, 火柴.",
                    newWords = listOf(
                        Word("w198_19", "人家", "rénjia", "orang lain / keluarga", "Kosakata", "别人帮了你记得要谢谢人家", "Biérén bāng le nǐ jìde yào xièxie rénjia", "Orang lain sudah membantumu ingatlah berterima kasih padanya."),
                        Word("w198_20", "火柴", "huǒchái", "korek api", "Kosakata", "不要随便拿人家的东西", "Búyào suíbiàn ná rénjia de dōngxi", "Jangan sembarangan mengambil barang orang lain.")
                    ),
                    exercises = bab198Stage7Part1Exercises,
                    exercisesPart1 = bab198Stage7Part1Exercises,
                    exercisesPart2 = bab198Stage7Part2Exercises
                )
            )
        ),
        // BAB 199: Etiket Resmi, Diplomasi Sosial & Jamuan Kehormatan
        UnitCourse(
            id = "unit_199",
            unitNumber = 199,
            title = "Etiket Resmi, Diplomasi Sosial & Jamuan Kehormatan",
            subtitle = "Tata krama formal, penyambutan tamu, jamuan, dan sopan santun tingkat HSK 6",
            bannerTitle = "Etiket & Jamuan",
            emoji = "🥂",
            level = "Level 199 (HSK 6)",
            story = stories.getOrElse(198) { stories.first() },
            nodes = listOf(
                PathNode("u199_n1", "Jamuan, Menyambut & Bergaul", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u199_l1"),
                PathNode("u199_n2", "Aturan, Resmi & Rutin", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u199_l2"),
                PathNode("u199_n3", "Perencanaan, Pembagian & Tingkatan", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u199_l3"),
                PathNode("u199_n4", "Memandang, Melampaui & Konsultan", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u199_l4"),
                PathNode("u199_n5", "Ukuran, Inci & Poin Persentase", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u199_l5"),
                PathNode("u199_n6", "Bus Penumpang, Kapal Laut & Menunggu", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u199_l6"),
                PathNode("u199_n7", "Mendeskripsikan & Lembaga / Klub", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u199_l7"),
                PathNode("u199_n8", "Kuis Cerita Bab 199", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u199_l1"),
                PathNode("u199_n9", "Review & Checkpoint Bab 199", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u199_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u199_l1",
                    title = "Jamuan, Menyambut & Bergaul",
                    subtitle = "Kosakata 宴会, 招待, 打交道",
                    grammarNote = "Latihan percakapan sehari-hari untuk 宴会, 招待, 打交道.",
                    newWords = listOf(
                        Word("w199_1", "宴会", "yànhuì", "jamuan makan / pesta resmi", "Kosakata", "今晚的欢迎宴会气氛非常融洽", "Jīnwǎn de huānyíng yànhuì qìfēn fēicháng róngqià", "Suasana jamuan penyambutan malam ini sangat akrab."),
                        Word("w199_2", "招待", "zhāodài", "menjamu / melayani tamu", "Kosakata", "做销售每天都要和不同的人打交道", "Zuò xiāoshòu měitiān dōu yào hé bùtóng de rén dǎjiāodao", "Bekerja di penjualan setiap hari harus berurusan dengan berbagai orang."),
                        Word("w199_3", "打交道", "dǎjiāodao", "bergaul / berurusan dengan", "Kosakata", "做销售每天都要和不同的人打交道", "Zuò xiāoshòu měitiān dōu yào hé bùtóng de rén dǎjiāodao", "Bekerja di penjualan setiap hari harus berurusan dengan berbagai orang.")
                    ),
                    exercises = bab199Stage1Part1Exercises,
                    exercisesPart1 = bab199Stage1Part1Exercises,
                    exercisesPart2 = bab199Stage1Part2Exercises
                ),
                Lesson(
                    id = "u199_l2",
                    title = "Aturan, Resmi & Rutin",
                    subtitle = "Kosakata 规矩, 正规, 常规",
                    grammarNote = "Latihan percakapan sehari-hari untuk 规矩, 正规, 常规.",
                    newWords = listOf(
                        Word("w199_4", "规矩", "guīju", "aturan / tata krama", "Kosakata", "每个行业都有自己的规矩", "Měi gè hángyè dōu yǒu zìjǐ de guīju", "Setiap industri memiliki aturannya sendiri."),
                        Word("w199_5", "正规", "zhèngguī", "resmi / standar", "Kosakata", "这只是一次常规的身体检查", "Zhè zhǐ shì yí cì chángguī de shēntǐ jiǎnchá", "Ini hanyalah pemeriksaan kesehatan rutin."),
                        Word("w199_6", "常规", "chángguī", "rutin / konvensional", "Kosakata", "这只是一次常规的身体检查", "Zhè zhǐ shì yí cì chángguī de shēntǐ jiǎnchá", "Ini hanyalah pemeriksaan kesehatan rutin.")
                    ),
                    exercises = bab199Stage2Part1Exercises,
                    exercisesPart1 = bab199Stage2Part1Exercises,
                    exercisesPart2 = bab199Stage2Part2Exercises
                ),
                Lesson(
                    id = "u199_l3",
                    title = "Perencanaan, Pembagian & Tingkatan",
                    subtitle = "Kosakata 规划, 划分, 分级",
                    grammarNote = "Latihan percakapan sehari-hari untuk 规划, 划分, 分级.",
                    newWords = listOf(
                        Word("w199_7", "规划", "guīhuà", "perencanaan / merancang", "Kosakata", "大学期间要做好职业规划", "Dàxué qījiān yào zuòhǎo zhíyè guīhuà", "Selama kuliah harus membuat perencanaan karier yang baik."),
                        Word("w199_8", "划分", "huàfēn", "membagi / mengelompokkan", "Kosakata", "这套英文读物是按难度分级的", "Zhè tào Yīngwén dúwù shì àn nándù fēnjí de", "Seri bacaan bahasa Inggris ini dibagi tingkatannya sesuai kesulitan."),
                        Word("w199_9", "分级", "fēnjí", "membagi tingkatan / klasifikasi", "Kosakata", "这套英文读物是按难度分级的", "Zhè tào Yīngwén dúwù shì àn nándù fēnjí de", "Seri bacaan bahasa Inggris ini dibagi tingkatannya sesuai kesulitan.")
                    ),
                    exercises = bab199Stage3Part1Exercises,
                    exercisesPart1 = bab199Stage3Part1Exercises,
                    exercisesPart2 = bab199Stage3Part2Exercises
                ),
                Lesson(
                    id = "u199_l4",
                    title = "Memandang, Melampaui & Konsultan",
                    subtitle = "Kosakata 看待, 超越, 顾问",
                    grammarNote = "Latihan percakapan sehari-hari untuk 看待, 超越, 顾问.",
                    newWords = listOf(
                        Word("w199_10", "看待", "kàndài", "memandang / menyikapi", "Kosakata", "我们应该理性地看待失败", "Wǒmen yīnggāi lǐxìng de kàndài shībài", "Kita harus menyikapi kegagalan secara rasional."),
                        Word("w199_11", "超越", "chāoyuè", "melampaui / mengungguli", "Kosakata", "公司聘请了一位专业法律顾问", "Gōngsī pìnqǐng le yí wèi zhuānyè fǎlǜ gùwèn", "Perusahaan merekrut seorang konsultan hukum profesional."),
                        Word("w199_12", "顾问", "gùwèn", "konsultan / penasihat", "Kosakata", "公司聘请了一位专业法律顾问", "Gōngsī pìnqǐng le yí wèi zhuānyè fǎlǜ gùwèn", "Perusahaan merekrut seorang konsultan hukum profesional.")
                    ),
                    exercises = bab199Stage4Part1Exercises,
                    exercisesPart1 = bab199Stage4Part1Exercises,
                    exercisesPart2 = bab199Stage4Part2Exercises
                ),
                Lesson(
                    id = "u199_l5",
                    title = "Ukuran, Inci & Poin Persentase",
                    subtitle = "Kosakata 尺寸, 寸, 百分点",
                    grammarNote = "Latihan percakapan sehari-hari untuk 尺寸, 寸, 百分点.",
                    newWords = listOf(
                        Word("w199_13", "尺寸", "chǐcùn", "ukuran / dimensi", "Kosakata", "买家具前要先量好房间尺寸", "Mǎi jiājù qián yào xiān liáng hǎo fángjiān chǐcùn", "Sebelum membeli perabot harus ukur dimensi ruangan dulu."),
                        Word("w199_14", "寸", "cùn", "cun (satuan panjang ~3,3 cm)", "Kosakata", "今年销量比去年增长了两个百分点", "Jīnnián xiāoliàng bǐ qùnián zēngzhǎng le liǎng gè bǎifēndiǎn", "Penjualan tahun ini naik dua poin persentase dibanding tahun lalu."),
                        Word("w199_15", "百分点", "bǎifēndiǎn", "poin persentase", "Kosakata", "今年销量比去年增长了两个百分点", "Jīnnián xiāoliàng bǐ qùnián zēngzhǎng le liǎng gè bǎifēndiǎn", "Penjualan tahun ini naik dua poin persentase dibanding tahun lalu.")
                    ),
                    exercises = bab199Stage5Part1Exercises,
                    exercisesPart1 = bab199Stage5Part1Exercises,
                    exercisesPart2 = bab199Stage5Part2Exercises
                ),
                Lesson(
                    id = "u199_l6",
                    title = "Bus Penumpang, Kapal Laut & Menunggu",
                    subtitle = "Kosakata 客车, 轮船, 待",
                    grammarNote = "Latihan percakapan sehari-hari untuk 客车, 轮船, 待.",
                    newWords = listOf(
                        Word("w199_16", "客车", "kèchē", "bus penumpang", "Kosakata", "长途客车每半小时发一班", "Chángtú kèchē měi bàn xiǎoshí fā yì bān", "Bus antar kota berangkat setiap setengah jam."),
                        Word("w199_17", "轮船", "lúnchuán", "kapal laut", "Kosakata", "你在这儿待一会儿我马上回来", "Nǐ zài zhèr dài yíhuìr wǒ mǎshàng huílái", "Kamu tunggu di sini sebentar, saya segera kembali."),
                        Word("w199_18", "待", "dài", "tinggal sebentar / memperlakukan", "Kosakata", "你在这儿待一会儿我马上回来", "Nǐ zài zhèr dài yíhuìr wǒ mǎshàng huílái", "Kamu tunggu di sini sebentar, saya segera kembali.")
                    ),
                    exercises = bab199Stage6Part1Exercises,
                    exercisesPart1 = bab199Stage6Part1Exercises,
                    exercisesPart2 = bab199Stage6Part2Exercises
                ),
                Lesson(
                    id = "u199_l7",
                    title = "Mendeskripsikan & Lembaga / Klub",
                    subtitle = "Kosakata 描写, 社",
                    grammarNote = "Latihan percakapan sehari-hari untuk 描写, 社.",
                    newWords = listOf(
                        Word("w199_19", "描写", "miáoxiě", "menggambarkan / mendeskripsikan", "Kosakata", "这篇散文细腻地描写了故乡的秋天", "Zhè piān sǎnwén xìnì de miáoxiě le gùxiāng de qiūtiān", "Esai ini menggambarkan musim gugur kampung halaman dengan halus."),
                        Word("w199_20", "社", "shè", "lembaga / perkumpulan / klub", "Kosakata", "作者对人物心理的描写非常精彩", "Zuòzhě duì rénwù xīnlǐ de miáoxiě fēicháng jīngcǎi", "Penggambaran psikologi tokoh oleh penulis sangat memukau.")
                    ),
                    exercises = bab199Stage7Part1Exercises,
                    exercisesPart1 = bab199Stage7Part1Exercises,
                    exercisesPart2 = bab199Stage7Part2Exercises
                )
            )
        ),
        // BAB 200: Fenomena Sosial, Kesenjangan & Perubahan Gaya Hidup
        UnitCourse(
            id = "unit_200",
            unitNumber = 200,
            title = "Fenomena Sosial, Kesenjangan & Perubahan Gaya Hidup",
            subtitle = "Arus tren sosial, kesenjangan, gaya hidup urban, dan dinamika zaman tingkat HSK 6",
            bannerTitle = "Tren & Gaya Hidup",
            emoji = "🌊",
            level = "Level 200 (HSK 6)",
            story = stories.getOrElse(199) { stories.first() },
            nodes = listOf(
                PathNode("u200_n1", "Tren, Modis & Arus Utama", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u200_l1"),
                PathNode("u200_n2", "Masa Kini, Ketinggalan Zaman & Masih Ada", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u200_l2"),
                PathNode("u200_n3", "Perbedaan, Menampilkan & Abstrak", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u200_l3"),
                PathNode("u200_n4", "Aktif, Waktu Nyata & Kecepatan per Jam", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u200_l4"),
                PathNode("u200_n5", "Sesekali, Sesaat & Kantor Surat Kabar", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u200_l5"),
                PathNode("u200_n6", "Nakal, Pelit & Pemanas Ruangan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u200_l6"),
                PathNode("u200_n7", "Kursi Roda & Korban Luka", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u200_l7"),
                PathNode("u200_n8", "Kuis Cerita Bab 200", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u200_l1"),
                PathNode("u200_n9", "Review & Checkpoint Bab 200", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u200_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u200_l1",
                    title = "Tren, Modis & Arus Utama",
                    subtitle = "Kosakata 潮流, 时尚, 主流",
                    grammarNote = "Latihan percakapan sehari-hari untuk 潮流, 时尚, 主流.",
                    newWords = listOf(
                        Word("w200_1", "潮流", "cháoliú", "tren / arus zaman", "Kosakata", "绿色消费已经成为新的生活潮流", "Lǜsè xiāofèi yǐjīng chéngwéi xīn de shēnghuó cháoliú", "Konsumsi ramah lingkungan sudah menjadi tren hidup baru."),
                        Word("w200_2", "时尚", "shíshàng", "modis / bergaya", "Kosakata", "移动支付已是当下的主流方式", "Yídòng zhīfù yǐ shì dāngxià de zhǔliú fāngshì", "Pembayaran seluler sudah menjadi cara arus utama saat ini."),
                        Word("w200_3", "主流", "zhǔliú", "arus utama / mainstream", "Kosakata", "移动支付已是当下的主流方式", "Yídòng zhīfù yǐ shì dāngxià de zhǔliú fāngshì", "Pembayaran seluler sudah menjadi cara arus utama saat ini.")
                    ),
                    exercises = bab200Stage1Part1Exercises,
                    exercisesPart1 = bab200Stage1Part1Exercises,
                    exercisesPart2 = bab200Stage1Part2Exercises
                ),
                Lesson(
                    id = "u200_l2",
                    title = "Masa Kini, Ketinggalan Zaman & Masih Ada",
                    subtitle = "Kosakata 当代, 过时, 现存",
                    grammarNote = "Latihan percakapan sehari-hari untuk 当代, 过时, 现存.",
                    newWords = listOf(
                        Word("w200_4", "当代", "dāngdài", "masa kini / kontemporer", "Kosakata", "当代年轻人更注重生活品质", "Dāngdài niánqīngrén gèng zhùzhòng shēnghuó pǐnzhì", "Anak muda masa kini lebih memperhatikan kualitas hidup."),
                        Word("w200_5", "过时", "guòshí", "ketinggalan zaman / usang", "Kosakata", "这座寺庙是当地现存最古老的建筑", "Zhè zuò sìmiào shì dāngdì xiàncún zuì gǔlǎo de jiànzhù", "Kuil ini adalah bangunan tertua yang masih ada di daerah ini."),
                        Word("w200_6", "现存", "xiàncún", "yang masih ada saat ini", "Kosakata", "这座寺庙是当地现存最古老的建筑", "Zhè zuò sìmiào shì dāngdì xiàncún zuì gǔlǎo de jiànzhù", "Kuil ini adalah bangunan tertua yang masih ada di daerah ini.")
                    ),
                    exercises = bab200Stage2Part1Exercises,
                    exercisesPart1 = bab200Stage2Part1Exercises,
                    exercisesPart2 = bab200Stage2Part2Exercises
                ),
                Lesson(
                    id = "u200_l3",
                    title = "Perbedaan, Menampilkan & Abstrak",
                    subtitle = "Kosakata 差异, 呈现, 抽象",
                    grammarNote = "Latihan percakapan sehari-hari untuk 差异, 呈现, 抽象.",
                    newWords = listOf(
                        Word("w200_7", "差异", "chāyì", "perbedaan / disparitas", "Kosakata", "南北方的饮食习惯存在很大差异", "Nánběi fāng de yǐnshí xíguàn cúnzài hěn dà chāyì", "Kebiasaan makan utara dan selatan memiliki perbedaan besar."),
                        Word("w200_8", "呈现", "chéngxiàn", "menampilkan / memperlihatkan", "Kosakata", "这个哲学概念听起来比较抽象", "Zhège zhéxué gàiniàn tīng qǐlái bǐjiào chōuxiàng", "Konsep filsafat ini terdengar cukup abstrak."),
                        Word("w200_9", "抽象", "chōuxiàng", "abstrak", "Kosakata", "这个哲学概念听起来比较抽象", "Zhège zhéxué gàiniàn tīng qǐlái bǐjiào chōuxiàng", "Konsep filsafat ini terdengar cukup abstrak.")
                    ),
                    exercises = bab200Stage3Part1Exercises,
                    exercisesPart1 = bab200Stage3Part1Exercises,
                    exercisesPart2 = bab200Stage3Part2Exercises
                ),
                Lesson(
                    id = "u200_l4",
                    title = "Aktif, Waktu Nyata & Kecepatan per Jam",
                    subtitle = "Kosakata 活跃, 实时, 时速",
                    grammarNote = "Latihan percakapan sehari-hari untuk 活跃, 实时, 时速.",
                    newWords = listOf(
                        Word("w200_10", "活跃", "huóyuè", "aktif / hidup / semarak", "Kosakata", "她性格开朗总是很会活跃气氛", "Tā xìnggé kāilǎng zǒngshì hěn huì huóyuè qìfēn", "Sifatnya ceria dan selalu pandai menghidupkan suasana."),
                        Word("w200_11", "实时", "shíshí", "waktu nyata (real-time)", "Kosakata", "高铁的最高时速可以超过三百公里", "Gāotiě de zuìgāo shísù kěyǐ chāoguò sānbǎi gōnglǐ", "Kecepatan maksimum kereta cepat bisa melampaui 300 km per jam."),
                        Word("w200_12", "时速", "shísù", "kecepatan per jam", "Kosakata", "高铁的最高时速可以超过三百公里", "Gāotiě de zuìgāo shísù kěyǐ chāoguò sānbǎi gōnglǐ", "Kecepatan maksimum kereta cepat bisa melampaui 300 km per jam.")
                    ),
                    exercises = bab200Stage4Part1Exercises,
                    exercisesPart1 = bab200Stage4Part1Exercises,
                    exercisesPart2 = bab200Stage4Part2Exercises
                ),
                Lesson(
                    id = "u200_l5",
                    title = "Sesekali, Sesaat & Kantor Surat Kabar",
                    subtitle = "Kosakata 不时, 一时, 报社",
                    grammarNote = "Latihan percakapan sehari-hari untuk 不时, 一时, 报社.",
                    newWords = listOf(
                        Word("w200_13", "不时", "bùshí", "sesekali / dari waktu ke waktu", "Kosakata", "他边看书边不时点头表示赞同", "Tā biān kàn shū biān bùshí diǎntóu biǎoshì zàntóng", "Dia membaca buku sambil sesekali mengangguk tanda setuju."),
                        Word("w200_14", "一时", "yìshí", "sesaat / sementara waktu", "Kosakata", "姐姐毕业后去了一家报社当记者", "Jiějie bìyè hòu qù le yì jiā bàoshè dāng jìzhě", "Kakak setelah lulus bekerja di kantor surat kabar sebagai jurnalis."),
                        Word("w200_15", "报社", "bàoshè", "kantor surat kabar", "Kosakata", "姐姐毕业后去了一家报社当记者", "Jiějie bìyè hòu qù le yì jiā bàoshè dāng jìzhě", "Kakak setelah lulus bekerja di kantor surat kabar sebagai jurnalis.")
                    ),
                    exercises = bab200Stage5Part1Exercises,
                    exercisesPart1 = bab200Stage5Part1Exercises,
                    exercisesPart2 = bab200Stage5Part2Exercises
                ),
                Lesson(
                    id = "u200_l6",
                    title = "Nakal, Pelit & Pemanas Ruangan",
                    subtitle = "Kosakata 淘气, 小气, 暖气",
                    grammarNote = "Latihan percakapan sehari-hari untuk 淘气, 小气, 暖气.",
                    newWords = listOf(
                        Word("w200_16", "淘气", "táoqì", "nakal / usil (anak-anak)", "Kosakata", "这只小猫特别淘气总爱抓窗帘", "Zhè zhī xiǎomāo tèbié táoqì zǒng ài zhuā chuānglián", "Anak kucing ini sangat nakal selalu suka mencakar gorden."),
                        Word("w200_17", "小气", "xiǎoqi", "pelit / kikir", "Kosakata", "冬天屋里开了暖气非常暖和", "Dōngtiān wūlǐ kāi le nuǎnqì fēicháng nuǎnhuo", "Musim dingin di dalam rumah dinyalakan pemanas sangat hangat."),
                        Word("w200_18", "暖气", "nuǎnqì", "pemanas ruangan", "Kosakata", "冬天屋里开了暖气非常暖和", "Dōngtiān wūlǐ kāi le nuǎnqì fēicháng nuǎnhuo", "Musim dingin di dalam rumah dinyalakan pemanas sangat hangat.")
                    ),
                    exercises = bab200Stage6Part1Exercises,
                    exercisesPart1 = bab200Stage6Part1Exercises,
                    exercisesPart2 = bab200Stage6Part2Exercises
                ),
                Lesson(
                    id = "u200_l7",
                    title = "Kursi Roda & Korban Luka",
                    subtitle = "Kosakata 轮椅, 伤员",
                    grammarNote = "Latihan percakapan sehari-hari untuk 轮椅, 伤员.",
                    newWords = listOf(
                        Word("w200_19", "轮椅", "lúnyǐ", "kursi roda", "Kosakata", "公园入口处修了方便轮椅通行的坡道", "Gōngyuán rùkǒu chù xiū le fāngbiàn lúnyǐ tōngxíng de pōdào", "Di pintu masuk taman dibangun jalur landai untuk kursi roda."),
                        Word("w200_20", "伤员", "shāngyuán", "korban luka", "Kosakata", "他每天推着爷爷坐轮椅去晒太阳", "Tā měitiān tuī zhe yéye zuò lúnyǐ qù shàitàiyáng", "Dia setiap hari mendorong kakek di kursi roda untuk berjemur.")
                    ),
                    exercises = bab200Stage7Part1Exercises,
                    exercisesPart1 = bab200Stage7Part1Exercises,
                    exercisesPart2 = bab200Stage7Part2Exercises
                )
            )
        ),
        // BAB 201: Kesejahteraan Publik, Filantropi & Kepedulian Sosial
        UnitCourse(
            id = "unit_201",
            unitNumber = 201,
            title = "Kesejahteraan Publik, Filantropi & Kepedulian Sosial",
            subtitle = "Amal, donasi, relawan, jaminan sosial, dan solidaritas kemanusiaan tingkat HSK 6",
            bannerTitle = "Filantropi & Sosial",
            emoji = "❤️",
            level = "Level 201 (HSK 6)",
            story = stories.getOrElse(200) { stories.first() },
            nodes = listOf(
                PathNode("u201_n1", "Amal, Donasi & Kesejahteraan", Color(0xFFE11D48), NodeIconType.CAP, isCompleted = false, lessonId = "u201_l1"),
                PathNode("u201_n2", "Tunjangan, Subsidi & Kemiskinan", Color(0xFFE11D48), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u201_l2"),
                PathNode("u201_n3", "Saling Menolong, Pertolongan & Darurat", Color(0xFFE11D48), NodeIconType.CAP, isCompleted = false, lessonId = "u201_l3"),
                PathNode("u201_n4", "Membantu, Memanfaatkan & Penunjang", Color(0xFFE11D48), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u201_l4"),
                PathNode("u201_n5", "Asisten, Pembantu & Doa Restu", Color(0xFFE11D48), NodeIconType.CAP, isCompleted = false, lessonId = "u201_l5"),
                PathNode("u201_n6", "Harapan Baik, Terbuka & Tersebut di Atas", Color(0xFFE11D48), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u201_l6"),
                PathNode("u201_n7", "Ceroboh & Melempar", Color(0xFFE11D48), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u201_l7"),
                PathNode("u201_n8", "Kuis Cerita Bab 201", Color(0xFFE11D48), NodeIconType.BOOK, isCompleted = false, lessonId = "u201_l1"),
                PathNode("u201_n9", "Review & Checkpoint Bab 201", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u201_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u201_l1",
                    title = "Amal, Donasi & Kesejahteraan",
                    subtitle = "Kosakata 公益, 捐款, 捐赠",
                    grammarNote = "Latihan percakapan sehari-hari untuk 公益, 捐款, 捐赠.",
                    newWords = listOf(
                        Word("w201_1", "公益", "gōngyì", "kegiatan sosial / amal publik", "Kosakata", "她周末经常参加社区公益活动", "Tā zhōumò jīngcháng cānjiā shèqū gōngyì huódòng", "Dia akhir pekan sering ikut kegiatan sosial komunitas."),
                        Word("w201_2", "捐款", "juānkuǎn", "menyumbang uang / donasi", "Kosakata", "我们把闲置的图书捐赠给了乡村学校", "Wǒmen bǎ xiánzhì de túshū juānzèng gěi le xiāngcūn xuéxiào", "Kami mendonasikan buku tak terpakai ke sekolah desa."),
                        Word("w201_3", "捐赠", "juānzèng", "mendonasikan / menghibahkan", "Kosakata", "我们把闲置的图书捐赠给了乡村学校", "Wǒmen bǎ xiánzhì de túshū juānzèng gěi le xiāngcūn xuéxiào", "Kami mendonasikan buku tak terpakai ke sekolah desa.")
                    ),
                    exercises = bab201Stage1Part1Exercises,
                    exercisesPart1 = bab201Stage1Part1Exercises,
                    exercisesPart2 = bab201Stage1Part2Exercises
                ),
                Lesson(
                    id = "u201_l2",
                    title = "Tunjangan, Subsidi & Kemiskinan",
                    subtitle = "Kosakata 福利, 补贴, 贫困",
                    grammarNote = "Latihan percakapan sehari-hari untuk 福利, 补贴, 贫困.",
                    newWords = listOf(
                        Word("w201_4", "福利", "fúlì", "kesejahteraan / tunjangan", "Kosakata", "这家公司的员工福利待遇很好", "Zhè jiā gōngsī de yuángōng fúlì dàiyù hěn hǎo", "Tunjangan kesejahteraan karyawan perusahaan ini sangat baik."),
                        Word("w201_5", "补贴", "bǔtiē", "subsidi / tunjangan tambahan", "Kosakata", "教育帮扶帮助许多贫困家庭改善了生活", "Jiàoyù bāngfú bāngzhù xǔduō pínkùn jiātíng gǎishàn le shēnghuó", "Bantuan pendidikan menolong banyak keluarga miskin memperbaiki hidup."),
                        Word("w201_6", "贫困", "pínkùn", "miskin / kurang mampu", "Kosakata", "教育帮扶帮助许多贫困家庭改善了生活", "Jiàoyù bāngfú bāngzhù xǔduō pínkùn jiātíng gǎishàn le shēnghuó", "Bantuan pendidikan menolong banyak keluarga miskin memperbaiki hidup.")
                    ),
                    exercises = bab201Stage2Part1Exercises,
                    exercisesPart1 = bab201Stage2Part1Exercises,
                    exercisesPart2 = bab201Stage2Part2Exercises
                ),
                Lesson(
                    id = "u201_l3",
                    title = "Saling Menolong, Pertolongan & Darurat",
                    subtitle = "Kosakata 互助, 救助, 急救",
                    grammarNote = "Latihan percakapan sehari-hari untuk 互助, 救助, 急救.",
                    newWords = listOf(
                        Word("w201_7", "互助", "hùzhù", "saling membantu / gotong royong", "Kosakata", "邻里之间团结互助让社区更温暖", "Línlǐ zhījiān tuánjié hùzhù ràng shèqū gèng wēnnuǎn", "Gotong royong antartetangga membuat komunitas lebih hangat."),
                        Word("w201_8", "救助", "jiùzhù", "menolong / menyelamatkan", "Kosakata", "学习基本的急救知识非常有用", "Xuéxí jīběn de jíjiù zhīshi fēicháng yǒuyòng", "Mempelajari pengetahuan P3K dasar sangat berguna."),
                        Word("w201_9", "急救", "jíjiù", "pertolongan pertama (P3K)", "Kosakata", "学习基本的急救知识非常有用", "Xuéxí jīběn de jíjiù zhīshi fēicháng yǒuyòng", "Mempelajari pengetahuan P3K dasar sangat berguna.")
                    ),
                    exercises = bab201Stage3Part1Exercises,
                    exercisesPart1 = bab201Stage3Part1Exercises,
                    exercisesPart2 = bab201Stage3Part2Exercises
                ),
                Lesson(
                    id = "u201_l4",
                    title = "Membantu, Memanfaatkan & Penunjang",
                    subtitle = "Kosakata 协助, 借助, 辅助",
                    grammarNote = "Latihan percakapan sehari-hari untuk 协助, 借助, 辅助.",
                    newWords = listOf(
                        Word("w201_10", "协助", "xiézhù", "membantu / mendukung", "Kosakata", "谢谢你协助我完成了这次活动", "Xièxie nǐ xiézhù wǒ wánchéng le zhè cì huódòng", "Terima kasih telah membantuku menyelesaikan acara ini."),
                        Word("w201_11", "借助", "jièzhù", "memanfaatkan / dengan bantuan", "Kosakata", "语音识别是很好的辅助学习工具", "Yǔyīn shíbié shì hěn hǎo de fǔzhù xuéxí gōngjù", "Pengenalan suara adalah alat bantu belajar yang bagus."),
                        Word("w201_12", "辅助", "fǔzhù", "penunjang / membantu", "Kosakata", "语音识别是很好的辅助学习工具", "Yǔyīn shíbié shì hěn hǎo de fǔzhù xuéxí gōngjù", "Pengenalan suara adalah alat bantu belajar yang bagus.")
                    ),
                    exercises = bab201Stage4Part1Exercises,
                    exercisesPart1 = bab201Stage4Part1Exercises,
                    exercisesPart2 = bab201Stage4Part2Exercises
                ),
                Lesson(
                    id = "u201_l5",
                    title = "Asisten, Pembantu & Doa Restu",
                    subtitle = "Kosakata 助理, 助手, 祝福",
                    grammarNote = "Latihan percakapan sehari-hari untuk 助理, 助手, 祝福.",
                    newWords = listOf(
                        Word("w201_13", "助理", "zhùlǐ", "asisten (jabatan)", "Kosakata", "她现在担任总经理的行政助理", "Tā xiànzài dānrèn zǒngjīnglǐ de xíngzhèng zhùlǐ", "Dia sekarang menjabat asisten administrasi direktur utama."),
                        Word("w201_14", "助手", "zhùshǒu", "asisten / tangan kanan", "Kosakata", "我真诚地祝福你们永远幸福", "Wǒ zhēnchéng de zhùfú nǐmen yǒngyuǎn xìngfú", "Saya tulus mendoakan kalian selalu bahagia."),
                        Word("w201_15", "祝福", "zhùfú", "mendoakan / ucapan selamat", "Kosakata", "我真诚地祝福你们永远幸福", "Wǒ zhēnchéng de zhùfú nǐmen yǒngyuǎn xìngfú", "Saya tulus mendoakan kalian selalu bahagia.")
                    ),
                    exercises = bab201Stage5Part1Exercises,
                    exercisesPart1 = bab201Stage5Part1Exercises,
                    exercisesPart2 = bab201Stage5Part2Exercises
                ),
                Lesson(
                    id = "u201_l6",
                    title = "Harapan Baik, Terbuka & Tersebut di Atas",
                    subtitle = "Kosakata 祝愿, 公开, 上述",
                    grammarNote = "Latihan percakapan sehari-hari untuk 祝愿, 公开, 上述.",
                    newWords = listOf(
                        Word("w201_16", "祝愿", "zhùyuàn", "mendoakan / berharap", "Kosakata", "祝愿大家新的一年身体健康", "Zhùyuàn dàjiā xīn de yì nián shēntǐ jiànkāng", "Semoga semua orang sehat di tahun yang baru."),
                        Word("w201_17", "公开", "gōngkāi", "terbuka / publik", "Kosakata", "以上就是上述问题的解决方案", "Yǐshàng jiùshì shàngshù wèntí de jiějué fāng’àn", "Demikianlah solusi untuk masalah tersebut di atas."),
                        Word("w201_18", "上述", "shàngshù", "tersebut di atas", "Kosakata", "以上就是上述问题的解决方案", "Yǐshàng jiùshì shàngshù wèntí de jiějué fāng’àn", "Demikianlah solusi untuk masalah tersebut di atas.")
                    ),
                    exercises = bab201Stage6Part1Exercises,
                    exercisesPart1 = bab201Stage6Part1Exercises,
                    exercisesPart2 = bab201Stage6Part2Exercises
                ),
                Lesson(
                    id = "u201_l7",
                    title = "Ceroboh & Melempar",
                    subtitle = "Kosakata 马虎, 抛",
                    grammarNote = "Latihan percakapan sehari-hari untuk 马虎, 抛.",
                    newWords = listOf(
                        Word("w201_19", "马虎", "mǎhu", "ceroboh / asal-asalan", "Kosakata", "做账的时候千万不能马虎", "Zuò zhàng de shíhou qiānwàn bùnéng mǎhu", "Saat membuat pembukuan jangan sampai ceroboh."),
                        Word("w201_20", "抛", "pāo", "melempar / meninggalkan", "Kosakata", "弟弟因为太马虎写错了一道简单题", "Dìdi yīnwèi tài mǎhu xiě cuò le yí dào jiǎndān tí", "Adik karena terlalu ceroboh salah menjawab soal mudah.")
                    ),
                    exercises = bab201Stage7Part1Exercises,
                    exercisesPart1 = bab201Stage7Part1Exercises,
                    exercisesPart2 = bab201Stage7Part2Exercises
                )
            )
        ),
        // BAB 202: Kependudukan, Urbanisasi & Mobilitas Masyarakat
        UnitCourse(
            id = "unit_202",
            unitNumber = 202,
            title = "Kependudukan, Urbanisasi & Mobilitas Masyarakat",
            subtitle = "Populasi, migrasi, urbanisasi, kepadatan penduduk, dan demografi tingkat HSK 6",
            bannerTitle = "Urbanisasi & Populasi",
            emoji = "🚆",
            level = "Level 202 (HSK 6)",
            story = stories.getOrElse(201) { stories.first() },
            nodes = listOf(
                PathNode("u202_n1", "Mobilitas, Migrasi & Berkumpul", Color(0xFF2563EB), NodeIconType.CAP, isCompleted = false, lessonId = "u202_l1"),
                PathNode("u202_n2", "Rapat, Kepadatan & Padat Sekali", Color(0xFF2563EB), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u202_l2"),
                PathNode("u202_n3", "Mengumpulkan, Menata & Membedakan", Color(0xFF2563EB), NodeIconType.CAP, isCompleted = false, lessonId = "u202_l3"),
                PathNode("u202_n4", "Menata Ruangan, Kain & Kokoh", Color(0xFF2563EB), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u202_l4"),
                PathNode("u202_n5", "Loket, Cicilan & Ganti Rugi", Color(0xFF2563EB), NodeIconType.CAP, isCompleted = false, lessonId = "u202_l5"),
                PathNode("u202_n6", "Lezat, Rongga Mulut & Luka", Color(0xFF2563EB), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u202_l6"),
                PathNode("u202_n7", "Semut & Sekaligus", Color(0xFF2563EB), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u202_l7"),
                PathNode("u202_n8", "Kuis Cerita Bab 202", Color(0xFF2563EB), NodeIconType.BOOK, isCompleted = false, lessonId = "u202_l1"),
                PathNode("u202_n9", "Review & Checkpoint Bab 202", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u202_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u202_l1",
                    title = "Mobilitas, Migrasi & Berkumpul",
                    subtitle = "Kosakata 流动, 移民, 聚集",
                    grammarNote = "Latihan percakapan sehari-hari untuk 流动, 移民, 聚集.",
                    newWords = listOf(
                        Word("w202_1", "流动", "liúdòng", "mengalir / berpindah-pindah", "Kosakata", "春运期间人口流动非常频繁", "Chūnyùn qījiān rénkǒu liúdòng fēicháng pínfán", "Selama arus mudik Imlek mobilitas penduduk sangat padat."),
                        Word("w202_2", "移民", "yímín", "imigran / bermigrasi", "Kosakata", "广场上聚集了许多看演出的市民", "Guǎngchǎng shàng jùjí le xǔduō kàn yǎnchū de shìmín", "Di alun-alun berkumpul banyak warga yang menonton pertunjukan."),
                        Word("w202_3", "聚集", "jùjí", "berkumpul / memusat", "Kosakata", "广场上聚集了许多看演出的市民", "Guǎngchǎng shàng jùjí le xǔduō kàn yǎnchū de shìmín", "Di alun-alun berkumpul banyak warga yang menonton pertunjukan.")
                    ),
                    exercises = bab202Stage1Part1Exercises,
                    exercisesPart1 = bab202Stage1Part1Exercises,
                    exercisesPart2 = bab202Stage1Part2Exercises
                ),
                Lesson(
                    id = "u202_l2",
                    title = "Rapat, Kepadatan & Padat Sekali",
                    subtitle = "Kosakata 密, 密度, 密集",
                    grammarNote = "Latihan percakapan sehari-hari untuk 密, 密度, 密集.",
                    newWords = listOf(
                        Word("w202_4", "密", "mì", "rapat / lebat / rahasia", "Kosakata", "这片森林的树木长得非常密", "Zhè piàn sēnlín de shùmù zhǎng de fēicháng mì", "Pepohonan di hutan ini tumbuh sangat rapat."),
                        Word("w202_5", "密度", "mìdù", "kepadatan / densitas", "Kosakata", "市中心的高楼大厦十分密集", "Shìzhōngxīn de gāolóu dàshà shífēn mìjí", "Gedung pencakar langit di pusat kota sangat padat."),
                        Word("w202_6", "密集", "mìjí", "sangat padat / berdekatan", "Kosakata", "市中心的高楼大厦十分密集", "Shìzhōngxīn de gāolóu dàshà shífēn mìjí", "Gedung pencakar langit di pusat kota sangat padat.")
                    ),
                    exercises = bab202Stage2Part1Exercises,
                    exercisesPart1 = bab202Stage2Part1Exercises,
                    exercisesPart2 = bab202Stage2Part2Exercises
                ),
                Lesson(
                    id = "u202_l3",
                    title = "Mengumpulkan, Menata & Membedakan",
                    subtitle = "Kosakata 采集, 搜集, 区分",
                    grammarNote = "Latihan percakapan sehari-hari untuk 采集, 搜集, 区分.",
                    newWords = listOf(
                        Word("w202_7", "采集", "cǎijí", "mengumpulkan (sampel/data)", "Kosakata", "科研人员在山里采集了植物样本", "Kēyán rényuán zài shānlǐ cǎijí le zhíwù yàngběn", "Peneliti mengumpulkan sampel tumbuhan di gunung."),
                        Word("w202_8", "搜集", "sōují", "mengumpulkan / mencari informasi", "Kosakata", "这两个词的用法很容易区分", "Zhè liǎng gè cí de yòngfǎ hěn róngyì qūfēn", "Penggunaan kedua kata ini sangat mudah dibedakan."),
                        Word("w202_9", "区分", "qūfēn", "membedakan", "Kosakata", "这两个词的用法很容易区分", "Zhè liǎng gè cí de yòngfǎ hěn róngyì qūfēn", "Penggunaan kedua kata ini sangat mudah dibedakan.")
                    ),
                    exercises = bab202Stage3Part1Exercises,
                    exercisesPart1 = bab202Stage3Part1Exercises,
                    exercisesPart2 = bab202Stage3Part2Exercises
                ),
                Lesson(
                    id = "u202_l4",
                    title = "Menata Ruangan, Kain & Kokoh",
                    subtitle = "Kosakata 布置, 布, 坚固",
                    grammarNote = "Latihan percakapan sehari-hari untuk 布置, 布, 坚固.",
                    newWords = listOf(
                        Word("w202_10", "布置", "bùzhì", "menata / mendekorasi / memberi tugas", "Kosakata", "我们把教室布置得非常温馨", "Wǒmen bǎ jiàoshì bùzhì de fēicháng wēnxīn", "Kami mendekorasi ruang kelas dengan sangat hangat."),
                        Word("w202_11", "布", "bù", "kain", "Kosakata", "这座石桥虽然古老但依然非常坚固", "Zhè zuò shíqiáo suīrán gǔlǎo dàn yīrán fēicháng jiāngù", "Jembatan batu ini meski tua tetapi masih sangat kokoh."),
                        Word("w202_12", "坚固", "jiāngù", "kokoh / kuat", "Kosakata", "这座石桥虽然古老但依然非常坚固", "Zhè zuò shíqiáo suīrán gǔlǎo dàn yīrán fēicháng jiāngù", "Jembatan batu ini meski tua tetapi masih sangat kokoh.")
                    ),
                    exercises = bab202Stage4Part1Exercises,
                    exercisesPart1 = bab202Stage4Part1Exercises,
                    exercisesPart2 = bab202Stage4Part2Exercises
                ),
                Lesson(
                    id = "u202_l5",
                    title = "Loket, Cicilan & Ganti Rugi",
                    subtitle = "Kosakata 窗口, 分期, 赔偿",
                    grammarNote = "Latihan percakapan sehari-hari untuk 窗口, 分期, 赔偿.",
                    newWords = listOf(
                        Word("w202_13", "窗口", "chuāngkǒu", "loket / jendela", "Kosakata", "请到三号窗口办理退票手续", "Qǐng dào sān hào chuāngkǒu bànlǐ tuìpiào shǒuxù", "Silakan ke loket nomor tiga untuk mengurus pengembalian tiket."),
                        Word("w202_14", "分期", "fēnqī", "cicilan / bertahap", "Kosakata", "快递弄丢了包裹同意按原价赔偿", "Kuàidì nòngdiū le bāoguǒ tóngyì àn yuánjià péicháng", "Kurir menghilangkan paket dan setuju ganti rugi sesuai harga asli."),
                        Word("w202_15", "赔偿", "péicháng", "mengganti rugi", "Kosakata", "快递弄丢了包裹同意按原价赔偿", "Kuàidì nòngdiū le bāoguǒ tóngyì àn yuánjià péicháng", "Kurir menghilangkan paket dan setuju ganti rugi sesuai harga asli.")
                    ),
                    exercises = bab202Stage5Part1Exercises,
                    exercisesPart1 = bab202Stage5Part1Exercises,
                    exercisesPart2 = bab202Stage5Part2Exercises
                ),
                Lesson(
                    id = "u202_l6",
                    title = "Lezat, Rongga Mulut & Luka",
                    subtitle = "Kosakata 可口, 口腔, 伤口",
                    grammarNote = "Latihan percakapan sehari-hari untuk 可口, 口腔, 伤口.",
                    newWords = listOf(
                        Word("w202_16", "可口", "kěkǒu", "lezat / nikmat", "Kosakata", "这顿午餐虽然简单但非常可口", "Zhè dùn wǔcān suīrán jiǎndān dàn fēicháng kěkǒu", "Makan siang ini meski sederhana tetapi sangat lezat."),
                        Word("w202_17", "口腔", "kǒuqiāng", "rongga mulut", "Kosakata", "医生小心地给他清理了伤口", "Yīshēng xiǎoxīn de gěi tā qīnglǐ le shāngkǒu", "Dokter dengan hati-hati membersihkan lukanya."),
                        Word("w202_18", "伤口", "shāngkǒu", "luka", "Kosakata", "医生小心地给他清理了伤口", "Yīshēng xiǎoxīn de gěi tā qīnglǐ le shāngkǒu", "Dokter dengan hati-hati membersihkan lukanya.")
                    ),
                    exercises = bab202Stage6Part1Exercises,
                    exercisesPart1 = bab202Stage6Part1Exercises,
                    exercisesPart2 = bab202Stage6Part2Exercises
                ),
                Lesson(
                    id = "u202_l7",
                    title = "Semut & Sekaligus",
                    subtitle = "Kosakata 蚂蚁, 一口气",
                    grammarNote = "Latihan percakapan sehari-hari untuk 蚂蚁, 一口气.",
                    newWords = listOf(
                        Word("w202_19", "蚂蚁", "mǎyǐ", "semut", "Kosakata", "一群蚂蚁正在搬运一块面包屑", "Yì qún mǎyǐ zhèngzài bānyùn yí kuài miànbāo xiè", "Sekelompok semut sedang mengangkut remah roti."),
                        Word("w202_20", "一口气", "yìkǒuqì", "dalam sekali tarikan napas / sekaligus", "Kosakata", "这本小说太精彩了我一口气看完了", "Zhè běn xiǎoshuō tài jīngcǎi le wǒ yìkǒuqì kàn wán le", "Novel ini terlalu seru, saya membacanya habis sekaligus.")
                    ),
                    exercises = bab202Stage7Part1Exercises,
                    exercisesPart1 = bab202Stage7Part1Exercises,
                    exercisesPart2 = bab202Stage7Part2Exercises
                )
            )
        ),
        // BAB 203: Keamanan Publik, Ketertiban & Pencegahan Risiko
        UnitCourse(
            id = "unit_203",
            unitNumber = 203,
            title = "Keamanan Publik, Ketertiban & Pencegahan Risiko",
            subtitle = "Keamanan lingkungan, patroli, pencegahan bahaya, dan ketertiban umum tingkat HSK 6",
            bannerTitle = "Keamanan & Tertib",
            emoji = "🛡️",
            level = "Level 203 (HSK 6)",
            story = stories.getOrElse(202) { stories.first() },
            nodes = listOf(
                PathNode("u203_n1", "Ketertiban, Teratur & Menjaga", Color(0xFF1D4ED8), NodeIconType.CAP, isCompleted = false, lessonId = "u203_l1"),
                PathNode("u203_n2", "Kepolisian, Peringatan & Pencegahan", Color(0xFF1D4ED8), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u203_l2"),
                PathNode("u203_n3", "Kacau, Berbahaya & Tersembunyi", Color(0xFF1D4ED8), NodeIconType.CAP, isCompleted = false, lessonId = "u203_l3"),
                PathNode("u203_n4", "Teladan, Diakui Umum & Mendampingi", Color(0xFF1D4ED8), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u203_l4"),
                PathNode("u203_n5", "Selalu, Agar & Pasien", Color(0xFF1D4ED8), NodeIconType.CAP, isCompleted = false, lessonId = "u203_l5"),
                PathNode("u203_n6", "Pesanan, Mikrofon & Tegak Lurus", Color(0xFF1D4ED8), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u203_l6"),
                PathNode("u203_n7", "Batu Bara & Menyelinap / Mengebor", Color(0xFF1D4ED8), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u203_l7"),
                PathNode("u203_n8", "Kuis Cerita Bab 203", Color(0xFF1D4ED8), NodeIconType.BOOK, isCompleted = false, lessonId = "u203_l1"),
                PathNode("u203_n9", "Review & Checkpoint Bab 203", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u203_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u203_l1",
                    title = "Ketertiban, Teratur & Menjaga",
                    subtitle = "Kosakata 秩序, 有序, 维护",
                    grammarNote = "Latihan percakapan sehari-hari untuk 秩序, 有序, 维护.",
                    newWords = listOf(
                        Word("w203_1", "秩序", "zhìxù", "ketertiban / tatanan", "Kosakata", "请大家自觉遵守公共场所秩序", "Qǐng dàjiā zìjué zūnshǒu gōnggòng chǎngsuǒ zhìxù", "Mohon semua sadar mematuhi ketertiban tempat umum."),
                        Word("w203_2", "有序", "yǒuxù", "teratur / tertib", "Kosakata", "每个人都有责任维护社区安全", "Měige rén dōu yǒu zérèn wéihù shèqū ānquán", "Setiap orang bertanggung jawab menjaga keamanan lingkungan."),
                        Word("w203_3", "维护", "wéihù", "menjaga / memelihara", "Kosakata", "每个人都有责任维护社区安全", "Měige rén dōu yǒu zérèn wéihù shèqū ānquán", "Setiap orang bertanggung jawab menjaga keamanan lingkungan.")
                    ),
                    exercises = bab203Stage1Part1Exercises,
                    exercisesPart1 = bab203Stage1Part1Exercises,
                    exercisesPart2 = bab203Stage1Part2Exercises
                ),
                Lesson(
                    id = "u203_l2",
                    title = "Kepolisian, Peringatan & Pencegahan",
                    subtitle = "Kosakata 公安, 警告, 防治",
                    grammarNote = "Latihan percakapan sehari-hari untuk 公安, 警告, 防治.",
                    newWords = listOf(
                        Word("w203_4", "公安", "gōng’ān", "keamanan publik / kepolisian", "Kosakata", "遇到紧急情况可以联系公安机关", "Yùdào jǐnjí qíngkuàng kěyǐ liánxì gōng’ān jīguān", "Menghadapi keadaan darurat bisa menghubungi pihak kepolisian."),
                        Word("w203_5", "警告", "jǐnggào", "memperingatkan / peringatan", "Kosakata", "空气污染防治需要全社会共同努力", "Kōngqì wūrǎn fángzhì xūyào quánshèhuì gòngtóng nǔlì", "Pencegahan polusi udara butuh upaya bersama seluruh masyarakat."),
                        Word("w203_6", "防治", "fángzhì", "mencegah dan mengatasi", "Kosakata", "空气污染防治需要全社会共同努力", "Kōngqì wūrǎn fángzhì xūyào quánshèhuì gòngtóng nǔlì", "Pencegahan polusi udara butuh upaya bersama seluruh masyarakat.")
                    ),
                    exercises = bab203Stage2Part1Exercises,
                    exercisesPart1 = bab203Stage2Part1Exercises,
                    exercisesPart2 = bab203Stage2Part2Exercises
                ),
                Lesson(
                    id = "u203_l3",
                    title = "Kacau, Berbahaya & Tersembunyi",
                    subtitle = "Kosakata 混乱, 险, 隐藏",
                    grammarNote = "Latihan percakapan sehari-hari untuk 混乱, 险, 隐藏.",
                    newWords = listOf(
                        Word("w203_7", "混乱", "hùnluàn", "kacau / semrawut", "Kosakata", "刚才停电让现场出现了短暂混乱", "Gāngcái tíngdiàn ràng xiànchǎng chūxiàn le duǎnzàn hùnluàn", "Mati lampu barusan membuat lokasi sempat kacau sebentar."),
                        Word("w203_8", "险", "xiǎn", "berbahaya / nyaris", "Kosakata", "老街的巷子里隐藏着许多美食小店", "Lǎojiē de xiàngzi lǐ yǐncáng zhe xǔduō měishí xiǎodiàn", "Di gang jalan tua tersembunyi banyak kedai kuliner enak."),
                        Word("w203_9", "隐藏", "yǐncáng", "tersembunyi / menyembunyikan", "Kosakata", "老街的巷子里隐藏着许多美食小店", "Lǎojiē de xiàngzi lǐ yǐncáng zhe xǔduō měishí xiǎodiàn", "Di gang jalan tua tersembunyi banyak kedai kuliner enak.")
                    ),
                    exercises = bab203Stage3Part1Exercises,
                    exercisesPart1 = bab203Stage3Part1Exercises,
                    exercisesPart2 = bab203Stage3Part2Exercises
                ),
                Lesson(
                    id = "u203_l4",
                    title = "Teladan, Diakui Umum & Mendampingi",
                    subtitle = "Kosakata 示范, 公认, 陪同",
                    grammarNote = "Latihan percakapan sehari-hari untuk 示范, 公认, 陪同.",
                    newWords = listOf(
                        Word("w203_10", "示范", "shìfàn", "mencontohkan / demonstrasi", "Kosakata", "教练先为大家示范了标准动作", "Jiàoliàn xiān wèi dàjiā shìfàn le biāozhǔn dòngzuò", "Pelatih lebih dulu mencontohkan gerakan standar untuk semua."),
                        Word("w203_11", "公认", "gōngrèn", "diakui secara umum", "Kosakata", "今天我陪同奶奶去医院复查", "Jīntiān wǒ péitóng nǎinai qù yīyuàn fùchá", "Hari ini saya mendampingi nenek periksa ulang ke rumah sakit."),
                        Word("w203_12", "陪同", "péitóng", "mendampingi / menemani", "Kosakata", "今天我陪同奶奶去医院复查", "Jīntiān wǒ péitóng nǎinai qù yīyuàn fùchá", "Hari ini saya mendampingi nenek periksa ulang ke rumah sakit.")
                    ),
                    exercises = bab203Stage4Part1Exercises,
                    exercisesPart1 = bab203Stage4Part1Exercises,
                    exercisesPart2 = bab203Stage4Part2Exercises
                ),
                Lesson(
                    id = "u203_l5",
                    title = "Selalu, Agar & Pasien",
                    subtitle = "Kosakata 一向, 以便, 患者",
                    grammarNote = "Latihan percakapan sehari-hari untuk 一向, 以便, 患者.",
                    newWords = listOf(
                        Word("w203_13", "一向", "yíxiàng", "selalu / sejak dulu", "Kosakata", "他做事一向认真负责从不拖延", "Tā zuòshì yíxiàng rènzhēn fùzé cóng bù tuōyán", "Dia selalu serius dan bertanggung jawab, tidak pernah menunda."),
                        Word("w203_14", "以便", "yǐbiàn", "agar / supaya", "Kosakata", "医生耐心询问了患者的症状", "Yīshēng nàixīn xúnwèn le huànzhě de zhèngzhuàng", "Dokter dengan sabar menanyakan gejala pasien."),
                        Word("w203_15", "患者", "huànzhě", "pasien / penderita", "Kosakata", "医生耐心询问了患者的症状", "Yīshēng nàixīn xúnwèn le huànzhě de zhèngzhuàng", "Dokter dengan sabar menanyakan gejala pasien.")
                    ),
                    exercises = bab203Stage5Part1Exercises,
                    exercisesPart1 = bab203Stage5Part1Exercises,
                    exercisesPart2 = bab203Stage5Part2Exercises
                ),
                Lesson(
                    id = "u203_l6",
                    title = "Pesanan, Mikrofon & Tegak Lurus",
                    subtitle = "Kosakata 订单, 麦克风, 垂直",
                    grammarNote = "Latihan percakapan sehari-hari untuk 订单, 麦克风, 垂直.",
                    newWords = listOf(
                        Word("w203_16", "订单", "dìngdān", "pesanan (order)", "Kosakata", "你的外卖订单已经送达门口了", "Nǐ de wàimài dìngdān yǐjīng sòngdá ménkǒu le", "Pesanan makanan antar Anda sudah tiba di depan pintu."),
                        Word("w203_17", "麦克风", "màikèfēng", "mikrofon", "Kosakata", "这两条直线互相垂直", "Zhè liǎng tiáo zhíxiàn hùxiāng chuízhí", "Kedua garis lurus ini saling tegak lurus."),
                        Word("w203_18", "垂直", "chuízhí", "tegak lurus / vertikal", "Kosakata", "这两条直线互相垂直", "Zhè liǎng tiáo zhíxiàn hùxiāng chuízhí", "Kedua garis lurus ini saling tegak lurus.")
                    ),
                    exercises = bab203Stage6Part1Exercises,
                    exercisesPart1 = bab203Stage6Part1Exercises,
                    exercisesPart2 = bab203Stage6Part2Exercises
                ),
                Lesson(
                    id = "u203_l7",
                    title = "Batu Bara & Menyelinap / Mengebor",
                    subtitle = "Kosakata 煤, 钻",
                    grammarNote = "Latihan percakapan sehari-hari untuk 煤, 钻.",
                    newWords = listOf(
                        Word("w203_19", "煤", "méi", "batu bara", "Kosakata", "现在许多地方用天然气代替了烧煤", "Xiànzài xǔduō dìfang yòng tiānránqì dàitì le shāo méi", "Sekarang banyak daerah memakai gas alam menggantikan batu bara."),
                        Word("w203_20", "钻", "zuān", "menyelinap masuk / mengebor / mendalami", "Kosakata", "减少烧煤有助于改善空气质量", "Jiǎnshǎo shāo méi yǒuzhùyú gǎishàn kōngqì zhìliàng", "Mengurangi pembakaran batu bara membantu memperbaiki kualitas udara.")
                    ),
                    exercises = bab203Stage7Part1Exercises,
                    exercisesPart1 = bab203Stage7Part1Exercises,
                    exercisesPart2 = bab203Stage7Part2Exercises
                )
            )
        ),
        // BAB 204: Tradisi Rakyat, Upacara, Adat & Simbol Budaya
        UnitCourse(
            id = "unit_204",
            unitNumber = 204,
            title = "Tradisi Rakyat, Upacara, Adat & Simbol Budaya",
            subtitle = "Festival rakyat, ritual adat, simbol keberuntungan, dan kearifan lokal tingkat HSK 6",
            bannerTitle = "Tradisi & Upacara",
            emoji = "🏮",
            level = "Level 204 (HSK 6)",
            story = stories.getOrElse(203) { stories.first() },
            nodes = listOf(
                PathNode("u204_n1", "Adat Rakyat, Tradisional & Lagu Daerah", Color(0xFFB45309), NodeIconType.CAP, isCompleted = false, lessonId = "u204_l1"),
                PathNode("u204_n2", "Upacara, Seremoni & Keberuntungan", Color(0xFFB45309), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u204_l2"),
                PathNode("u204_n3", "Simbol, Gelar & Slogan", Color(0xFFB45309), NodeIconType.CAP, isCompleted = false, lessonId = "u204_l3"),
                PathNode("u204_n4", "Ritme, Alur Cerita & Suku Kata", Color(0xFFB45309), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u204_l4"),
                PathNode("u204_n5", "Model, Tipe & Dokumen", Color(0xFFB45309), NodeIconType.CAP, isCompleted = false, lessonId = "u204_l5"),
                PathNode("u204_n6", "Jerih Payah, Mengalami & Alis", Color(0xFFB45309), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u204_l6"),
                PathNode("u204_n7", "Duri & Menyemprot", Color(0xFFB45309), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u204_l7"),
                PathNode("u204_n8", "Kuis Cerita Bab 204", Color(0xFFB45309), NodeIconType.BOOK, isCompleted = false, lessonId = "u204_l1"),
                PathNode("u204_n9", "Review & Checkpoint Bab 204", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u204_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u204_l1",
                    title = "Adat Rakyat, Tradisional & Lagu Daerah",
                    subtitle = "Kosakata 民俗, 民间, 民歌",
                    grammarNote = "Latihan percakapan sehari-hari untuk 民俗, 民间, 民歌.",
                    newWords = listOf(
                        Word("w204_1", "民俗", "mínsú", "adat istiadat rakyat", "Kosakata", "这座博物馆展示了丰富的地方民俗", "Zhè zuò bówùguǎn zhǎnshì le fēngfù de dìfāng mínsú", "Museum ini memamerkan adat rakyat daerah yang kaya."),
                        Word("w204_2", "民间", "mínjiān", "di kalangan rakyat / tradisional", "Kosakata", "她唱的这首民歌旋律非常优美", "Tā chàng de zhè shǒu míngē xuánlǜ fēicháng yōuměi", "Melodi lagu daerah yang dinyanyikannya sangat merdu."),
                        Word("w204_3", "民歌", "míngē", "lagu daerah / lagu rakyat", "Kosakata", "她唱的这首民歌旋律非常优美", "Tā chàng de zhè shǒu míngē xuánlǜ fēicháng yōuměi", "Melodi lagu daerah yang dinyanyikannya sangat merdu.")
                    ),
                    exercises = bab204Stage1Part1Exercises,
                    exercisesPart1 = bab204Stage1Part1Exercises,
                    exercisesPart2 = bab204Stage1Part2Exercises
                ),
                Lesson(
                    id = "u204_l2",
                    title = "Upacara, Seremoni & Keberuntungan",
                    subtitle = "Kosakata 仪式, 典礼, 吉祥",
                    grammarNote = "Latihan percakapan sehari-hari untuk 仪式, 典礼, 吉祥.",
                    newWords = listOf(
                        Word("w204_4", "仪式", "yíshì", "upacara / ritual", "Kosakata", "开幕仪式将在明天上午九点举行", "Kāimù yíshì jiāng zài míngtiān shàngwǔ jiǔ diǎn jǔxíng", "Upacara pembukaan akan diadakan besok pukul sembilan pagi."),
                        Word("w204_5", "典礼", "diǎnlǐ", "upacara resmi / seremoni", "Kosakata", "红色在中国文化里象征着吉祥喜庆", "Hóngsè zài Zhōngguó wénhuà lǐ xiàngzhēng zhe jíxiáng xǐqìng", "Warna merah dalam budaya Tionghoa melambangkan keberuntungan."),
                        Word("w204_6", "吉祥", "jíxiáng", "membawa keberuntungan / baik", "Kosakata", "红色在中国文化里象征着吉祥喜庆", "Hóngsè zài Zhōngguó wénhuà lǐ xiàngzhēng zhe jíxiáng xǐqìng", "Warna merah dalam budaya Tionghoa melambangkan keberuntungan.")
                    ),
                    exercises = bab204Stage2Part1Exercises,
                    exercisesPart1 = bab204Stage2Part1Exercises,
                    exercisesPart2 = bab204Stage2Part2Exercises
                ),
                Lesson(
                    id = "u204_l3",
                    title = "Simbol, Gelar & Slogan",
                    subtitle = "Kosakata 符号, 称号, 口号",
                    grammarNote = "Latihan percakapan sehari-hari untuk 符号, 称号, 口号.",
                    newWords = listOf(
                        Word("w204_7", "符号", "fúhào", "simbol / tanda", "Kosakata", "写作文要正确使用标点符号", "Xiě zuòwén yào zhèngquè shǐyòng biāodiǎn fúhào", "Menulis karangan harus menggunakan tanda baca dengan benar."),
                        Word("w204_8", "称号", "chēnghào", "gelar / julukan", "Kosakata", "运动会上大家喊着响亮的口号", "Yùndònghuì shàng dàjiā hǎn zhe xiǎngliàng de kǒuhào", "Di pekan olahraga semua orang meneriakkan slogan lantang."),
                        Word("w204_9", "口号", "kǒuhào", "slogan / yel-yel", "Kosakata", "运动会上大家喊着响亮的口号", "Yùndònghuì shàng dàjiā hǎn zhe xiǎngliàng de kǒuhào", "Di pekan olahraga semua orang meneriakkan slogan lantang.")
                    ),
                    exercises = bab204Stage3Part1Exercises,
                    exercisesPart1 = bab204Stage3Part1Exercises,
                    exercisesPart2 = bab204Stage3Part2Exercises
                ),
                Lesson(
                    id = "u204_l4",
                    title = "Ritme, Alur Cerita & Suku Kata",
                    subtitle = "Kosakata 节奏, 情节, 音节",
                    grammarNote = "Latihan percakapan sehari-hari untuk 节奏, 情节, 音节.",
                    newWords = listOf(
                        Word("w204_10", "节奏", "jiézòu", "ritme / irama", "Kosakata", "这首歌的节奏非常轻快", "Zhè shǒu gē de jiézòu fēicháng qīngkuài", "Irama lagu ini sangat ceria dan ringan."),
                        Word("w204_11", "情节", "qíngjié", "alur cerita / plot", "Kosakata", "汉语里每个汉字通常是一个音节", "Hànyǔ lǐ měi gè Hànzì tōngcháng shì yí gè yīnjié", "Dalam Mandarin setiap aksara Han biasanya satu suku kata."),
                        Word("w204_12", "音节", "yīnjié", "suku kata", "Kosakata", "汉语里每个汉字通常是一个音节", "Hànyǔ lǐ měi gè Hànzì tōngcháng shì yí gè yīnjié", "Dalam Mandarin setiap aksara Han biasanya satu suku kata.")
                    ),
                    exercises = bab204Stage4Part1Exercises,
                    exercisesPart1 = bab204Stage4Part1Exercises,
                    exercisesPart2 = bab204Stage4Part2Exercises
                ),
                Lesson(
                    id = "u204_l5",
                    title = "Model, Tipe & Dokumen",
                    subtitle = "Kosakata 款式, 型号, 文档",
                    grammarNote = "Latihan percakapan sehari-hari untuk 款式, 型号, 文档.",
                    newWords = listOf(
                        Word("w204_13", "款式", "kuǎnshì", "model / desain", "Kosakata", "这双运动鞋的款式很新颖", "Zhè shuāng yùndòngxié de kuǎnshì hěn xīnyǐng", "Model sepatu olahraga ini sangat baru dan segar."),
                        Word("w204_14", "型号", "xínghào", "tipe / nomor model", "Kosakata", "编辑完文档后记得点击保存", "Biānjí wán wéndàng hòu jìde diǎnjī bǎocún", "Setelah mengedit dokumen ingat klik simpan."),
                        Word("w204_15", "文档", "wéndàng", "dokumen / berkas digital", "Kosakata", "编辑完文档后记得点击保存", "Biānjí wán wéndàng hòu jìde diǎnjī bǎocún", "Setelah mengedit dokumen ingat klik simpan.")
                    ),
                    exercises = bab204Stage5Part1Exercises,
                    exercisesPart1 = bab204Stage5Part1Exercises,
                    exercisesPart2 = bab204Stage5Part2Exercises
                ),
                Lesson(
                    id = "u204_l6",
                    title = "Jerih Payah, Mengalami & Alis",
                    subtitle = "Kosakata 艰辛, 遭遇, 眉毛",
                    grammarNote = "Latihan percakapan sehari-hari untuk 艰辛, 遭遇, 眉毛.",
                    newWords = listOf(
                        Word("w204_16", "艰辛", "jiānxīn", "jerih payah / penuh kesukaran", "Kosakata", "创业初期的过程充满了艰辛", "Chuangyè chūqī de guòchéng chōngmǎn le jiānxīn", "Proses awal merintis usaha penuh dengan jerih payah."),
                        Word("w204_17", "遭遇", "zāoyù", "mengalami (hal buruk) / nasib", "Kosakata", "宝宝的眉毛弯弯的非常可爱", "Bǎobao de méimao wānwān de fēicháng kě’ài", "Alis bayi itu melengkung sangat menggemaskan."),
                        Word("w204_18", "眉毛", "méimao", "alis mata", "Kosakata", "宝宝的眉毛弯弯的非常可爱", "Bǎobao de méimao wānwān de fēicháng kě’ài", "Alis bayi itu melengkung sangat menggemaskan.")
                    ),
                    exercises = bab204Stage6Part1Exercises,
                    exercisesPart1 = bab204Stage6Part1Exercises,
                    exercisesPart2 = bab204Stage6Part2Exercises
                ),
                Lesson(
                    id = "u204_l7",
                    title = "Duri & Menyemprot",
                    subtitle = "Kosakata 刺, 喷",
                    grammarNote = "Latihan percakapan sehari-hari untuk 刺, 喷.",
                    newWords = listOf(
                        Word("w204_19", "刺", "cì", "duri / menusuk", "Kosakata", "吃鱼的时候小心别被鱼刺卡到", "Chī yú de shíhou xiǎoxīn bié bèi yú cì kǎdào", "Saat makan ikan hati-hati jangan sampai tersedak duri ikan."),
                        Word("w204_20", "喷", "pēn", "menyemprot / memancur", "Kosakata", "出门前她轻轻喷了一点香水", "Chūmén qián tā qīngqīng pēn le yìdiǎn xiāngshuǐ", "Sebelum keluar dia menyemprotkan sedikit parfum.")
                    ),
                    exercises = bab204Stage7Part1Exercises,
                    exercisesPart1 = bab204Stage7Part1Exercises,
                    exercisesPart2 = bab204Stage7Part2Exercises
                )
            )
        ),
        // BAB 205: Reputasi, Kehormatan, Pengaruh & Status Sosial
        UnitCourse(
            id = "unit_205",
            unitNumber = 205,
            title = "Reputasi, Kehormatan, Pengaruh & Status Sosial",
            subtitle = "Nama baik, prestasi sosial, kehormatan, pengaruh, dan keteladanan tingkat HSK 6",
            bannerTitle = "Reputasi & Prestasi",
            emoji = "🏆",
            level = "Level 205 (HSK 6)",
            story = stories.getOrElse(204) { stories.first() },
            nodes = listOf(
                PathNode("u205_n1", "Kehormatan, Nama Baik & Terkenal", Color(0xFF9333EA), NodeIconType.CAP, isCompleted = false, lessonId = "u205_l1"),
                PathNode("u205_n2", "Mengagumi, Menyetujui & Harapan", Color(0xFF9333EA), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u205_l2"),
                PathNode("u205_n3", "Peringkat, Penamaan & Posisi Kerja", Color(0xFF9333EA), NodeIconType.CAP, isCompleted = false, lessonId = "u205_l3"),
                PathNode("u205_n4", "Gengsi, Kekuasaan & Lisan", Color(0xFF9333EA), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u205_l4"),
                PathNode("u205_n5", "Lokasi, Bagian & Benturan", Color(0xFF9333EA), NodeIconType.CAP, isCompleted = false, lessonId = "u205_l5"),
                PathNode("u205_n6", "Selera Makan, Kulit & Kebisingan", Color(0xFF9333EA), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u205_l6"),
                PathNode("u205_n7", "Komedi Dialog Xiangsheng & Lebah Madu", Color(0xFF9333EA), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u205_l7"),
                PathNode("u205_n8", "Kuis Cerita Bab 205", Color(0xFF9333EA), NodeIconType.BOOK, isCompleted = false, lessonId = "u205_l1"),
                PathNode("u205_n9", "Review & Checkpoint Bab 205", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u205_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u205_l1",
                    title = "Kehormatan, Nama Baik & Terkenal",
                    subtitle = "Kosakata 荣誉, 名气, 闻名",
                    grammarNote = "Latihan percakapan sehari-hari untuk 荣誉, 名气, 闻名.",
                    newWords = listOf(
                        Word("w205_1", "荣誉", "róngyù", "kehormatan / penghargaan", "Kosakata", "这份荣誉属于团队里的每一位成员", "Zhè fèn róngyù shǔyú tuánduì lǐ de měi yí wèi chéngyuán", "Kehormatan ini milik setiap anggota di dalam tim."),
                        Word("w205_2", "名气", "míngqi", "reputasi / ketenaran", "Kosakata", "桂林以美丽的山水风景闻名天下", "Guìlín yǐ měilì de shānshuǐ fēngjǐng wénmíng tiānxià", "Guilin tersohor di seluruh dunia karena pemandangan gunung dan sungainya."),
                        Word("w205_3", "闻名", "wénmíng", "terkenal / tersohor", "Kosakata", "桂林以美丽的山水风景闻名天下", "Guìlín yǐ měilì de shānshuǐ fēngjǐng wénmíng tiānxià", "Guilin tersohor di seluruh dunia karena pemandangan gunung dan sungainya.")
                    ),
                    exercises = bab205Stage1Part1Exercises,
                    exercisesPart1 = bab205Stage1Part1Exercises,
                    exercisesPart2 = bab205Stage1Part2Exercises
                ),
                Lesson(
                    id = "u205_l2",
                    title = "Mengagumi, Menyetujui & Harapan",
                    subtitle = "Kosakata 赞赏, 赞同, 期望",
                    grammarNote = "Latihan percakapan sehari-hari untuk 赞赏, 赞同, 期望.",
                    newWords = listOf(
                        Word("w205_4", "赞赏", "zànshǎng", "mengapresiasi / memuji", "Kosakata", "评委们对她的创意表示高度赞赏", "Píngwěi men duì tā de chuàngyì biǎoshì gāodù zànshǎng", "Para juri menyampaikan apresiasi tinggi pada kreativitasnya."),
                        Word("w205_5", "赞同", "zàntóng", "menyetujui / sependapat", "Kosakata", "我一定努力不辜负父母的期望", "Wǒ yídìng nǔlì bù gūfù fùmǔ de qīwàng", "Saya pasti berusaha agar tidak mengecewakan harapan orang tua."),
                        Word("w205_6", "期望", "qīwàng", "harapan / ekspektasi", "Kosakata", "我一定努力不辜负父母的期望", "Wǒ yídìng nǔlì bù gūfù fùmǔ de qīwàng", "Saya pasti berusaha agar tidak mengecewakan harapan orang tua.")
                    ),
                    exercises = bab205Stage2Part1Exercises,
                    exercisesPart1 = bab205Stage2Part1Exercises,
                    exercisesPart2 = bab205Stage2Part2Exercises
                ),
                Lesson(
                    id = "u205_l3",
                    title = "Peringkat, Penamaan & Posisi Kerja",
                    subtitle = "Kosakata 排名, 命名, 岗位",
                    grammarNote = "Latihan percakapan sehari-hari untuk 排名, 命名, 岗位.",
                    newWords = listOf(
                        Word("w205_7", "排名", "páimíng", "peringkat / ranking", "Kosakata", "这次比赛我们队的排名上升了三位", "Zhè cì bǐsài wǒmen duì de páimíng shàngshēng le sān wèi", "Di lomba kali ini peringkat tim kita naik tiga posisi."),
                        Word("w205_8", "命名", "mìngmíng", "menamai / memberi nama", "Kosakata", "不管在什么岗位都要尽职尽责", "Bùguǎn zài shénme gǎngwèi dōu yào jìnzhíjìnzé", "Di posisi kerja apa pun harus menjalankan tugas dengan penuh tanggung jawab."),
                        Word("w205_9", "岗位", "gǎngwèi", "posisi kerja / pos tugas", "Kosakata", "不管在什么岗位都要尽职尽责", "Bùguǎn zài shénme gǎngwèi dōu yào jìnzhíjìnzé", "Di posisi kerja apa pun harus menjalankan tugas dengan penuh tanggung jawab.")
                    ),
                    exercises = bab205Stage3Part1Exercises,
                    exercisesPart1 = bab205Stage3Part1Exercises,
                    exercisesPart2 = bab205Stage3Part2Exercises
                ),
                Lesson(
                    id = "u205_l4",
                    title = "Gengsi, Kekuasaan & Lisan",
                    subtitle = "Kosakata 面子, 权力, 口头",
                    grammarNote = "Latihan percakapan sehari-hari untuk 面子, 权力, 口头.",
                    newWords = listOf(
                        Word("w205_10", "面子", "miànzi", "muka / gengsi / kehormatan", "Kosakata", "不懂就问千万别因为爱面子不开口", "Bùdǒng jiù wèn qiānwàn bié yīnwèi ài miànzi bù kāikǒu", "Kalau tidak tahu tanyalah, jangan diam karena gengsi."),
                        Word("w205_11", "权力", "quánlì", "kekuasaan / wewenang", "Kosakata", "重要的约定不能只停留在口头上", "Zhòngyào de yuēdìng bùnéng zhǐ tíngliúzài kǒutóu shàng", "Kesepakatan penting tidak boleh hanya sebatas lisan."),
                        Word("w205_12", "口头", "kǒutóu", "lisan / secara verbal", "Kosakata", "重要的约定不能只停留在口头上", "Zhòngyào de yuēdìng bùnéng zhǐ tíngliúzài kǒutóu shàng", "Kesepakatan penting tidak boleh hanya sebatas lisan.")
                    ),
                    exercises = bab205Stage4Part1Exercises,
                    exercisesPart1 = bab205Stage4Part1Exercises,
                    exercisesPart2 = bab205Stage4Part2Exercises
                ),
                Lesson(
                    id = "u205_l5",
                    title = "Lokasi, Bagian & Benturan",
                    subtitle = "Kosakata 场地, 部位, 碰撞",
                    grammarNote = "Latihan percakapan sehari-hari untuk 场地, 部位, 碰撞.",
                    newWords = listOf(
                        Word("w205_13", "场地", "chǎngdì", "lokasi / lapangan / tempat acara", "Kosakata", "我们已经预订好了羽毛球比赛场地", "Wǒmen yǐjīng yùdìng hǎo le yǔmáoqiú bǐsài chǎngdì", "Kami sudah memesan lapangan untuk pertandingan bulu tangkis."),
                        Word("w205_14", "部位", "bùwèi", "bagian (tubuh/benda)", "Kosakata", "不同观点的碰撞往往能产生好创意", "Bùtóng guāndiǎn de pèngzhuàng wǎngwǎng néng chǎnshēng hǎo chuàngyì", "Pertemuan sudut pandang berbeda sering melahirkan ide bagus."),
                        Word("w205_15", "碰撞", "pèngzhuàng", "benturan / tabrakan / pertukaran ide", "Kosakata", "不同观点的碰撞往往能产生好创意", "Bùtóng guāndiǎn de pèngzhuàng wǎngwǎng néng chǎnshēng hǎo chuàngyì", "Pertemuan sudut pandang berbeda sering melahirkan ide bagus.")
                    ),
                    exercises = bab205Stage5Part1Exercises,
                    exercisesPart1 = bab205Stage5Part1Exercises,
                    exercisesPart2 = bab205Stage5Part2Exercises
                ),
                Lesson(
                    id = "u205_l6",
                    title = "Selera Makan, Kulit & Kebisingan",
                    subtitle = "Kosakata 胃口, 皮, 噪声",
                    grammarNote = "Latihan percakapan sehari-hari untuk 胃口, 皮, 噪声.",
                    newWords = listOf(
                        Word("w205_16", "胃口", "wèikǒu", "selera makan", "Kosakata", "今天运动完之后我胃口特别好", "Jīntiān yùndòng wán zhīhòu wǒ wèikǒu tèbié hǎo", "Hari ini selesai olahraga selera makanku sangat bagus."),
                        Word("w205_17", "皮", "pí", "kulit (buah/hewan)", "Kosakata", "装上隔音窗户后屋里几乎没有噪声", "Zhuāng shàng géyīn chuānghu hòu wūlǐ jīhū méiyǒu zàoshēng", "Setelah pasang jendela kedap suara hampir tidak ada kebisingan."),
                        Word("w205_18", "噪声", "zàoshēng", "kebisingan / polusi suara", "Kosakata", "装上隔音窗户后屋里几乎没有噪声", "Zhuāng shàng géyīn chuānghu hòu wūlǐ jīhū méiyǒu zàoshēng", "Setelah pasang jendela kedap suara hampir tidak ada kebisingan.")
                    ),
                    exercises = bab205Stage6Part1Exercises,
                    exercisesPart1 = bab205Stage6Part1Exercises,
                    exercisesPart2 = bab205Stage6Part2Exercises
                ),
                Lesson(
                    id = "u205_l7",
                    title = "Komedi Dialog Xiangsheng & Lebah Madu",
                    subtitle = "Kosakata 相声, 蜜蜂",
                    grammarNote = "Latihan percakapan sehari-hari untuk 相声, 蜜蜂.",
                    newWords = listOf(
                        Word("w205_19", "相声", "xiàngsheng", "xiangsheng (komedi dialog tradisional)", "Kosakata", "爷爷晚上最喜欢听传统相声", "Yéye wǎnshang zuì xǐhuan tīng chuántǒng xiàngsheng", "Kakek malam hari paling suka mendengar komedi dialog tradisional."),
                        Word("w205_20", "蜜蜂", "mìfēng", "lebah madu", "Kosakata", "这段相声幽默风趣逗得全场大笑", "Zhè duàn xiàngsheng yōumò fēngqù dòu de quánchǎng dàxiào", "Fragmen xiangsheng ini jenaka membuat seluruh hadirin tertawa.")
                    ),
                    exercises = bab205Stage7Part1Exercises,
                    exercisesPart1 = bab205Stage7Part1Exercises,
                    exercisesPart2 = bab205Stage7Part2Exercises
                )
            )
        ),
        // BAB 206: Organ Tubuh, Fisiologi & Sistem Biologis
        UnitCourse(
            id = "unit_206",
            unitNumber = 206,
            title = "Organ Tubuh, Fisiologi & Sistem Biologis",
            subtitle = "Organ dalam, saraf, sel, gen, umur panjang, dan mekanisme biologis tingkat HSK 6",
            bannerTitle = "Fisiologi & Biologi",
            emoji = "🧬",
            level = "Level 206 (HSK 6)",
            story = stories.getOrElse(205) { stories.first() },
            nodes = listOf(
                PathNode("u206_n1", "Sel, Gen & Sistem Saraf", Color(0xFF059669), NodeIconType.CAP, isCompleted = false, lessonId = "u206_l1"),
                PathNode("u206_n2", "Tulang, Naluri & Usia Hidup", Color(0xFF059669), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u206_l2"),
                PathNode("u206_n3", "Organik, Kacang Tanah & Kapas", Color(0xFF059669), NodeIconType.CAP, isCompleted = false, lessonId = "u206_l3"),
                PathNode("u206_n4", "Sakelar, Pemanas Air & Porselen", Color(0xFF059669), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u206_l4"),
                PathNode("u206_n5", "Hakim, Perintah & Berdagang", Color(0xFF059669), NodeIconType.CAP, isCompleted = false, lessonId = "u206_l5"),
                PathNode("u206_n6", "Tolong, Kapal-kapal & Pertengahan Bulan", Color(0xFF059669), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u206_l6"),
                PathNode("u206_n7", "Karena & Bab / Stempel", Color(0xFF059669), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u206_l7"),
                PathNode("u206_n8", "Kuis Cerita Bab 206", Color(0xFF059669), NodeIconType.BOOK, isCompleted = false, lessonId = "u206_l1"),
                PathNode("u206_n9", "Review & Checkpoint Bab 206", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u206_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u206_l1",
                    title = "Sel, Gen & Sistem Saraf",
                    subtitle = "Kosakata 细胞, 基因, 神经",
                    grammarNote = "Latihan percakapan sehari-hari untuk 细胞, 基因, 神经.",
                    newWords = listOf(
                        Word("w206_1", "细胞", "xìbāo", "sel (biologi)", "Kosakata", "人体是由无数细小的细胞组成的", "Réntǐ shì yóu wúshù xìxiǎo de xìbāo zǔchéng de", "Tubuh manusia tersusun dari sel-sel kecil yang tak terhitung."),
                        Word("w206_2", "基因", "jīyīn", "gen", "Kosakata", "晚上放松一下可以缓解紧张的神经", "Wǎnshang fàngsōng yíxià kěyǐ huǎnjiě jǐnzhāng de shénjīng", "Bersantai di malam hari bisa meredakan saraf yang tegang."),
                        Word("w206_3", "神经", "shénjīng", "saraf", "Kosakata", "晚上放松一下可以缓解紧张的神经", "Wǎnshang fàngsōng yíxià kěyǐ huǎnjiě jǐnzhāng de shénjīng", "Bersantai di malam hari bisa meredakan saraf yang tegang.")
                    ),
                    exercises = bab206Stage1Part1Exercises,
                    exercisesPart1 = bab206Stage1Part1Exercises,
                    exercisesPart2 = bab206Stage1Part2Exercises
                ),
                Lesson(
                    id = "u206_l2",
                    title = "Tulang, Naluri & Usia Hidup",
                    subtitle = "Kosakata 骨头, 本能, 寿命",
                    grammarNote = "Latihan percakapan sehari-hari untuk 骨头, 本能, 寿命.",
                    newWords = listOf(
                        Word("w206_4", "骨头", "gǔtou", "tulang", "Kosakata", "多喝牛奶晒太阳可以让骨头更结实", "Duō hē niúnǎi shàitàiyáng kěyǐ ràng gǔtou gèng jiēshi", "Banyak minum susu dan berjemur membuat tulang lebih kuat."),
                        Word("w206_5", "本能", "běnnéng", "naluri / insting", "Kosakata", "现代医学的进步延长了人类的寿命", "Xiàndài yīxué de jìnbù yáncháng le rénlèi de shòumìng", "Kemajuan kedokteran modern memperpanjang usia hidup manusia."),
                        Word("w206_6", "寿命", "shòumìng", "usia hidup / masa pakai", "Kosakata", "现代医学的进步延长了人类的寿命", "Xiàndài yīxué de jìnbù yáncháng le rénlèi de shòumìng", "Kemajuan kedokteran modern memperpanjang usia hidup manusia.")
                    ),
                    exercises = bab206Stage2Part1Exercises,
                    exercisesPart1 = bab206Stage2Part1Exercises,
                    exercisesPart2 = bab206Stage2Part2Exercises
                ),
                Lesson(
                    id = "u206_l3",
                    title = "Organik, Kacang Tanah & Kapas",
                    subtitle = "Kosakata 有机, 花生, 棉",
                    grammarNote = "Latihan percakapan sehari-hari untuk 有机, 花生, 棉.",
                    newWords = listOf(
                        Word("w206_7", "有机", "yǒujī", "organik", "Kosakata", "妈妈喜欢去超市买新鲜的有机蔬菜", "Māma xǐhuan qù chāoshì mǎi xīnxiān de yǒujī shūcài", "Ibu suka membeli sayuran organik segar di supermarket."),
                        Word("w206_8", "花生", "huāshēng", "kacang tanah", "Kosakata", "这件纯棉衬衫穿起来非常柔软", "Zhè jiàn chún mián chènshān chuān qǐlái fēicháng róuruǎn", "Kemeja katun murni ini sangat lembut dipakai."),
                        Word("w206_9", "棉", "mián", "kapas / katun", "Kosakata", "这件纯棉衬衫穿起来非常柔软", "Zhè jiàn chún mián chènshān chuān qǐlái fēicháng róuruǎn", "Kemeja katun murni ini sangat lembut dipakai.")
                    ),
                    exercises = bab206Stage3Part1Exercises,
                    exercisesPart1 = bab206Stage3Part1Exercises,
                    exercisesPart2 = bab206Stage3Part2Exercises
                ),
                Lesson(
                    id = "u206_l4",
                    title = "Sakelar, Pemanas Air & Porselen",
                    subtitle = "Kosakata 开关, 热水器, 瓷器",
                    grammarNote = "Latihan percakapan sehari-hari untuk 开关, 热水器, 瓷器.",
                    newWords = listOf(
                        Word("w206_10", "开关", "kāiguān", "sakelar / tombol on-off", "Kosakata", "离开房间前请随手关掉电灯开关", "Líkāi fángjiān qián qǐng suíshǒu guāndiào diàndēng kāiguān", "Sebelum meninggalkan kamar tolong matikan sakelar lampu."),
                        Word("w206_11", "热水器", "rèshuǐqì", "pemanas air (water heater)", "Kosakata", "景德镇的青花瓷器享誉世界", "Jǐngdézhèn de qīnghuā cíqì xiǎngyù shìjiè", "Porselen biru putih Jingdezhen terkenal di seluruh dunia."),
                        Word("w206_12", "瓷器", "cíqì", "porselen / keramik", "Kosakata", "景德镇的青花瓷器享誉世界", "Jǐngdézhèn de qīnghuā cíqì xiǎngyù shìjiè", "Porselen biru putih Jingdezhen terkenal di seluruh dunia.")
                    ),
                    exercises = bab206Stage4Part1Exercises,
                    exercisesPart1 = bab206Stage4Part1Exercises,
                    exercisesPart2 = bab206Stage4Part2Exercises
                ),
                Lesson(
                    id = "u206_l5",
                    title = "Hakim, Perintah & Berdagang",
                    subtitle = "Kosakata 法官, 命令, 经商",
                    grammarNote = "Latihan percakapan sehari-hari untuk 法官, 命令, 经商.",
                    newWords = listOf(
                        Word("w206_13", "法官", "fǎguān", "hakim", "Kosakata", "法官公正地审理了这起案件", "Fǎguān gōngzhèng de shěnlǐ le zhè qǐ ànjiàn", "Hakim mengadili kasus ini dengan adil."),
                        Word("w206_14", "命令", "mìnglìng", "perintah / memerintahkan", "Kosakata", "他父亲多年来一直在南方经商", "Tā fùqīn duōnián lái yìzhí zài nánfāng jīngshāng", "Ayahnya selama bertahun-tahun berbisnis di wilayah selatan."),
                        Word("w206_15", "经商", "jīngshāng", "berdagang / berbisnis", "Kosakata", "他父亲多年来一直在南方经商", "Tā fùqīn duōnián lái yìzhí zài nánfāng jīngshāng", "Ayahnya selama bertahun-tahun berbisnis di wilayah selatan.")
                    ),
                    exercises = bab206Stage5Part1Exercises,
                    exercisesPart1 = bab206Stage5Part1Exercises,
                    exercisesPart2 = bab206Stage5Part2Exercises
                ),
                Lesson(
                    id = "u206_l6",
                    title = "Tolong, Kapal-kapal & Pertengahan Bulan",
                    subtitle = "Kosakata 救命, 船只, 中旬",
                    grammarNote = "Latihan percakapan sehari-hari untuk 救命, 船只, 中旬.",
                    newWords = listOf(
                        Word("w206_16", "救命", "jiùmìng", "tolong! / menyelamatkan nyawa", "Kosakata", "有人掉进河里大喊救命路人立刻帮忙", "Yǒurén diàojìn hélǐ dàhǎn jiùmìng lùrén lìkè bāngmáng", "Seseorang jatuh ke sungai berteriak tolong, pejalan kaki segera menolong."),
                        Word("w206_17", "船只", "chuánzhī", "kapal-kapal", "Kosakata", "预计下个月中旬天气就会转暖", "Yùjì xià ge yuè zhōngxún tiānqì jiù huì zhuǎnnuǎn", "Diperkirakan pertengahan bulan depan cuaca akan menghangat."),
                        Word("w206_18", "中旬", "zhōngxún", "pertengahan bulan (tgl 11–20)", "Kosakata", "预计下个月中旬天气就会转暖", "Yùjì xià ge yuè zhōngxún tiānqì jiù huì zhuǎnnuǎn", "Diperkirakan pertengahan bulan depan cuaca akan menghangat.")
                    ),
                    exercises = bab206Stage6Part1Exercises,
                    exercisesPart1 = bab206Stage6Part1Exercises,
                    exercisesPart2 = bab206Stage6Part2Exercises
                ),
                Lesson(
                    id = "u206_l7",
                    title = "Karena & Bab / Stempel",
                    subtitle = "Kosakata 因, 章",
                    grammarNote = "Latihan percakapan sehari-hari untuk 因, 章.",
                    newWords = listOf(
                        Word("w206_19", "因", "yīn", "karena / sebab", "Kosakata", "因天气原因今日航班略有延误", "Yīn tiānqì yuányīn jīnrì hángbān lüèyǒu yánwù", "Karena faktor cuaca penerbangan hari ini sedikit tertunda."),
                        Word("w206_20", "章", "zhāng", "bab (buku) / stempel", "Kosakata", "这份证明文件需要盖上公司的章", "Zhèfèn zhèngmíng wénjiàn xūyào gài shàng gōngsī de zhāng", "Surat keterangan ini perlu dibubuhi stempel perusahaan.")
                    ),
                    exercises = bab206Stage7Part1Exercises,
                    exercisesPart1 = bab206Stage7Part1Exercises,
                    exercisesPart2 = bab206Stage7Part2Exercises
                )
            )
        ),
        // BAB 207: Gerak Halus, Refleks, Ekspresi & Bahasa Tubuh
        UnitCourse(
            id = "unit_207",
            unitNumber = 207,
            title = "Gerak Halus, Refleks, Ekspresi & Bahasa Tubuh",
            subtitle = "Gerakan tangan, postur, menggulung, meludah, dan bahasa tubuh tingkat HSK 6",
            bannerTitle = "Gerak & Gestur",
            emoji = "🙌",
            level = "Level 207 (HSK 6)",
            story = stories.getOrElse(206) { stories.first() },
            nodes = listOf(
                PathNode("u207_n1", "Gestur, Ucapan & Disebut Sebagai", Color(0xFF0D9488), NodeIconType.CAP, isCompleted = false, lessonId = "u207_l1"),
                PathNode("u207_n2", "Menggulung, Menyampirkan & Berlutut", Color(0xFF0D9488), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u207_l2"),
                PathNode("u207_n3", "Tersebar, Bubar & Memancarkan", Color(0xFF0D9488), NodeIconType.CAP, isCompleted = false, lessonId = "u207_l3"),
                PathNode("u207_n4", "Menyebar, Meludah & Muntah", Color(0xFF0D9488), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u207_l4"),
                PathNode("u207_n5", "Pukulan, Besar-besaran & Justru Tepat", Color(0xFF0D9488), NodeIconType.CAP, isCompleted = false, lessonId = "u207_l5"),
                PathNode("u207_n6", "Gas, Volume & Sangat Kecil", Color(0xFF0D9488), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u207_l6"),
                PathNode("u207_n7", "Induk / Ibu & Piring / Melingkar", Color(0xFF0D9488), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u207_l7"),
                PathNode("u207_n8", "Kuis Cerita Bab 207", Color(0xFF0D9488), NodeIconType.BOOK, isCompleted = false, lessonId = "u207_l1"),
                PathNode("u207_n9", "Review & Checkpoint Bab 207", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u207_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u207_l1",
                    title = "Gestur, Ucapan & Disebut Sebagai",
                    subtitle = "Kosakata 手势, 言语, 称作",
                    grammarNote = "Latihan percakapan sehari-hari untuk 手势, 言语, 称作.",
                    newWords = listOf(
                        Word("w207_1", "手势", "shǒushì", "gestur / isyarat tangan", "Kosakata", "交警用规范的手势指挥着交通", "Jiāojǐng yòng guīfàn de shǒushì zhǐhuī zhe jiāotōng", "Polisi lalu lintas mengatur jalan dengan isyarat tangan standar."),
                        Word("w207_2", "言语", "yányǔ", "perkataan / ucapan", "Kosakata", "这里的风景美得被称作人间天堂", "Zhèlǐ de fēngjǐng měi de bèi chēngzuò rénjiān tiāntáng", "Pemandangan di sini begitu indah hingga disebut surga dunia."),
                        Word("w207_3", "称作", "chēngzuò", "disebut sebagai / dinamakan", "Kosakata", "这里的风景美得被称作人间天堂", "Zhèlǐ de fēngjǐng měi de bèi chēngzuò rénjiān tiāntáng", "Pemandangan di sini begitu indah hingga disebut surga dunia.")
                    ),
                    exercises = bab207Stage1Part1Exercises,
                    exercisesPart1 = bab207Stage1Part1Exercises,
                    exercisesPart2 = bab207Stage1Part2Exercises
                ),
                Lesson(
                    id = "u207_l2",
                    title = "Menggulung, Menyampirkan & Berlutut",
                    subtitle = "Kosakata 卷, 披, 跪",
                    grammarNote = "Latihan percakapan sehari-hari untuk 卷, 披, 跪.",
                    newWords = listOf(
                        Word("w207_4", "卷", "juǎn", "menggulung", "Kosakata", "他卷起袖子开始帮妈妈洗菜", "Tā juǎn qǐ xiùzi kāishǐ bāng māma xǐcài", "Dia menggulung lengan baju mulai membantu ibu mencuci sayur."),
                        Word("w207_5", "披", "pī", "menyampirkan di bahu", "Kosakata", "他单膝跪地向心爱的女孩求婚", "Tā dānxī guì dì xiàng xīn’ài de nǚhái qiúhūn", "Dia berlutut satu lutut melamar gadis tercintanya."),
                        Word("w207_6", "跪", "guì", "berlutut", "Kosakata", "他单膝跪地向心爱的女孩求婚", "Tā dānxī guì dì xiàng xīn’ài de nǚhái qiúhūn", "Dia berlutut satu lutut melamar gadis tercintanya.")
                    ),
                    exercises = bab207Stage2Part1Exercises,
                    exercisesPart1 = bab207Stage2Part1Exercises,
                    exercisesPart2 = bab207Stage2Part2Exercises
                ),
                Lesson(
                    id = "u207_l3",
                    title = "Tersebar, Bubar & Memancarkan",
                    subtitle = "Kosakata 散, 散, 散发",
                    grammarNote = "Latihan percakapan sehari-hari untuk 散, 散, 散发.",
                    newWords = listOf(
                        Word("w207_7", "散", "sǎn", "terurai / lepas / tidak terikat", "Kosakata", "你的鞋带散了快蹲下来系好", "Nǐ de xiédài sǎn le kuài dūnxiàlái jì hǎo", "Tali sepatumu lepas, cepat jongkok dan ikat."),
                        Word("w207_8", "散", "sàn", "bubar / menyebar", "Kosakata", "刚出炉的面包散发着诱人的香味", "Gāng chūlú de miànbāo sànfā zhe yòurén de xiāngwèi", "Roti yang baru keluar oven memancarkan aroma menggoda."),
                        Word("w207_9", "散发", "sànfā", "memancarkan / menyebarkan (aroma)", "Kosakata", "刚出炉的面包散发着诱人的香味", "Gāng chūlú de miànbāo sànfā zhe yòurén de xiāngwèi", "Roti yang baru keluar oven memancarkan aroma menggoda.")
                    ),
                    exercises = bab207Stage3Part1Exercises,
                    exercisesPart1 = bab207Stage3Part1Exercises,
                    exercisesPart2 = bab207Stage3Part2Exercises
                ),
                Lesson(
                    id = "u207_l4",
                    title = "Menyebar, Meludah & Muntah",
                    subtitle = "Kosakata 分散, 吐, 吐",
                    grammarNote = "Latihan percakapan sehari-hari untuk 分散, 吐, 吐.",
                    newWords = listOf(
                        Word("w207_10", "分散", "fēnsàn", "tersebar / mengalihkan", "Kosakata", "学习时别看手机以免分散注意力", "Xuéxí shí bié kàn shǒujī yǐmiǎn fēnsàn zhùyìlì", "Saat belajar jangan lihat ponsel agar fokus tidak terpecah."),
                        Word("w207_11", "吐", "tǔ", "meludahkan / mengeluarkan", "Kosakata", "他坐船晕船了难受得想吐", "Tā zuò chuán yūnchuán le nánshòu de xiǎng tù", "Dia mabuk laut di kapal, tidak nyaman sampai ingin muntah."),
                        Word("w207_12", "吐", "tù", "muntah", "Kosakata", "他坐船晕船了难受得想吐", "Tā zuò chuán yūnchuán le nánshòu de xiǎng tù", "Dia mabuk laut di kapal, tidak nyaman sampai ingin muntah.")
                    ),
                    exercises = bab207Stage4Part1Exercises,
                    exercisesPart1 = bab207Stage4Part1Exercises,
                    exercisesPart2 = bab207Stage4Part2Exercises
                ),
                Lesson(
                    id = "u207_l5",
                    title = "Pukulan, Besar-besaran & Justru Tepat",
                    subtitle = "Kosakata 打击, 大幅, 恰恰",
                    grammarNote = "Latihan percakapan sehari-hari untuk 打击, 大幅, 恰恰.",
                    newWords = listOf(
                        Word("w207_13", "打击", "dǎjī", "pukulan (mental) / menindak", "Kosakata", "这次失败对他的打击不小", "Zhè cì shībài duì tā de dǎjī bù xiǎo", "Kegagalan kali ini pukulan yang tidak kecil baginya."),
                        Word("w207_14", "大幅", "dàfú", "secara besar-besaran / drastis", "Kosakata", "事实恰恰与大家猜测的相反", "Shìshí qiàqià yǔ dàjiā cāicè de xiāngfǎn", "Kenyataannya justru berlawanan dengan dugaan semua orang."),
                        Word("w207_15", "恰恰", "qiàqià", "justru / kebetulan tepat", "Kosakata", "事实恰恰与大家猜测的相反", "Shìshí qiàqià yǔ dàjiā cāicè de xiāngfǎn", "Kenyataannya justru berlawanan dengan dugaan semua orang.")
                    ),
                    exercises = bab207Stage5Part1Exercises,
                    exercisesPart1 = bab207Stage5Part1Exercises,
                    exercisesPart2 = bab207Stage5Part2Exercises
                ),
                Lesson(
                    id = "u207_l6",
                    title = "Gas, Volume & Sangat Kecil",
                    subtitle = "Kosakata 气体, 体积, 微小",
                    grammarNote = "Latihan percakapan sehari-hari untuk 气体, 体积, 微小.",
                    newWords = listOf(
                        Word("w207_16", "气体", "qìtǐ", "gas (zat)", "Kosakata", "水烧开以后会变成气体蒸发", "Shuǐ shāokāi yǐhòu huì biànchéng qìtǐ zhēngfā", "Air setelah mendidih akan berubah menjadi gas dan menguap."),
                        Word("w207_17", "体积", "tǐjī", "volume / isi ruang", "Kosakata", "用显微镜可以观察到微小的生物", "Yòng xiǎnwēijìng kěyǐ guānchá dào wēixiǎo de shēngwù", "Dengan mikroskop bisa mengamati makhluk yang sangat kecil."),
                        Word("w207_18", "微小", "wēixiǎo", "sangat kecil / mikro", "Kosakata", "用显微镜可以观察到微小的生物", "Yòng xiǎnwēijìng kěyǐ guānchá dào wēixiǎo de shēngwù", "Dengan mikroskop bisa mengamati makhluk yang sangat kecil.")
                    ),
                    exercises = bab207Stage6Part1Exercises,
                    exercisesPart1 = bab207Stage6Part1Exercises,
                    exercisesPart2 = bab207Stage6Part2Exercises
                ),
                Lesson(
                    id = "u207_l7",
                    title = "Induk / Ibu & Piring / Melingkar",
                    subtitle = "Kosakata 母, 盘",
                    grammarNote = "Latihan percakapan sehari-hari untuk 母, 盘.",
                    newWords = listOf(
                        Word("w207_19", "母", "mǔ", "ibu / betina / induk", "Kosakata", "这只母猫刚生了三只小猫", "Zhè zhī mǔ māo gāng shēng le sān zhī xiǎomāo", "Kucing betina ini baru melahirkan tiga anak kucing."),
                        Word("w207_20", "盘", "pán", "piring / nampan / menggulung", "Kosakata", "她把长发盘起来显得特别精神", "Tā bǎ chángfà pán qǐlái xiǎnde tèbié jīngshen", "Dia menggelung rambut panjangnya sehingga tampak sangat segar.")
                    ),
                    exercises = bab207Stage7Part1Exercises,
                    exercisesPart1 = bab207Stage7Part1Exercises,
                    exercisesPart2 = bab207Stage7Part2Exercises
                )
            )
        )
    )
}

private fun hsk6UnitsPart1B(): List<UnitCourse> {
    val stories = LearningRepository.stories
    return listOf(
        // BAB 208: Patologi, Gangguan Kesehatan & Kondisi Klinis
        UnitCourse(
            id = "unit_208",
            unitNumber = 208,
            title = "Patologi, Gangguan Kesehatan & Kondisi Klinis",
            subtitle = "Infeksi, peradangan, virus, bakteri, gejala klinis, dan gangguan tubuh tingkat HSK 6",
            bannerTitle = "Patologi & Gejala",
            emoji = "🩺",
            level = "Level 208 (HSK 6)",
            story = stories.getOrElse(207) { stories.first() },
            nodes = listOf(
                PathNode("u208_n1", "Virus, Bakteri & Infeksi", Color(0xFFDC2626), NodeIconType.CAP, isCompleted = false, lessonId = "u208_l1"),
                PathNode("u208_n2", "Menular, Penyakit Menular & Gejala", Color(0xFFDC2626), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u208_l2"),
                PathNode("u208_n3", "Meradang, Radang & Pneumonia", Color(0xFFDC2626), NodeIconType.CAP, isCompleted = false, lessonId = "u208_l3"),
                PathNode("u208_n4", "Keracunan, Disabilitas & Kekurangan", Color(0xFFDC2626), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u208_l4"),
                PathNode("u208_n5", "Mewarnai, Penampilan Luar & Panas Terik", Color(0xFFDC2626), NodeIconType.CAP, isCompleted = false, lessonId = "u208_l5"),
                PathNode("u208_n6", "Mahal, Grafik & Absen / Check-in", Color(0xFFDC2626), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u208_l6"),
                PathNode("u208_n7", "Susu Bubuk & Melayang", Color(0xFFDC2626), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u208_l7"),
                PathNode("u208_n8", "Kuis Cerita Bab 208", Color(0xFFDC2626), NodeIconType.BOOK, isCompleted = false, lessonId = "u208_l1"),
                PathNode("u208_n9", "Review & Checkpoint Bab 208", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u208_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u208_l1",
                    title = "Virus, Bakteri & Infeksi",
                    subtitle = "Kosakata 病毒, 细菌, 感染",
                    grammarNote = "Latihan percakapan sehari-hari untuk 病毒, 细菌, 感染.",
                    newWords = listOf(
                        Word("w208_1", "病毒", "bìngdú", "virus", "Kosakata", "勤洗手可以有效减少病毒传播", "Qín xǐshǒu kěyǐ yǒuxiào jiǎnshǎo bìngdú chuánbō", "Rajin mencuci tangan efektif mengurangi penyebaran virus."),
                        Word("w208_2", "细菌", "xìjūn", "bakteri", "Kosakata", "伤口要及时消毒避免细菌感染", "Shāngkǒu yào jíshí xiāodú bìmiǎn xìjūn gǎnrǎn", "Luka harus segera didisinfeksi untuk mencegah infeksi bakteri."),
                        Word("w208_3", "感染", "gǎnrǎn", "terinfeksi / menulari", "Kosakata", "伤口要及时消毒避免细菌感染", "Shāngkǒu yào jíshí xiāodú bìmiǎn xìjūn gǎnrǎn", "Luka harus segera didisinfeksi untuk mencegah infeksi bakteri.")
                    ),
                    exercises = bab208Stage1Part1Exercises,
                    exercisesPart1 = bab208Stage1Part1Exercises,
                    exercisesPart2 = bab208Stage1Part2Exercises
                ),
                Lesson(
                    id = "u208_l2",
                    title = "Menular, Penyakit Menular & Gejala",
                    subtitle = "Kosakata 传染, 传染病, 症状",
                    grammarNote = "Latihan percakapan sehari-hari untuk 传染, 传染病, 症状.",
                    newWords = listOf(
                        Word("w208_4", "传染", "chuánrǎn", "menular / menularkan", "Kosakata", "感冒期间戴口罩可以避免传染给别人", "Gǎnmào qījiān dài kǒuzhào kěyǐ bìmiǎn chuánrǎn gěi biérén", "Memakai masker saat flu bisa mencegah menulari orang lain."),
                        Word("w208_5", "传染病", "chuánrǎnbìng", "penyakit menular", "Kosakata", "如果出现发烧咳嗽等症状请及时就医", "Rúguǒ chūxiàn fāshāo késou děng zhèngzhuàng qǐng jíshí jiùyī", "Jika muncul gejala demam dan batuk harap segera ke dokter."),
                        Word("w208_6", "症状", "zhèngzhuàng", "gejala penyakit", "Kosakata", "如果出现发烧咳嗽等症状请及时就医", "Rúguǒ chūxiàn fāshāo késou děng zhèngzhuàng qǐng jíshí jiùyī", "Jika muncul gejala demam dan batuk harap segera ke dokter.")
                    ),
                    exercises = bab208Stage2Part1Exercises,
                    exercisesPart1 = bab208Stage2Part1Exercises,
                    exercisesPart2 = bab208Stage2Part2Exercises
                ),
                Lesson(
                    id = "u208_l3",
                    title = "Meradang, Radang & Pneumonia",
                    subtitle = "Kosakata 发炎, 炎症, 肺炎",
                    grammarNote = "Latihan percakapan sehari-hari untuk 发炎, 炎症, 肺炎.",
                    newWords = listOf(
                        Word("w208_7", "发炎", "fāyán", "meradang", "Kosakata", "我嗓子发炎了说话有点疼", "Wǒ sǎngzi fāyán le shuōhuà yǒudiǎn téng", "Tenggorokan saya meradang sehingga agak sakit saat bicara."),
                        Word("w208_8", "炎症", "yánzhèng", "peradangan", "Kosakata", "老人感冒拖久了要小心发展成肺炎", "Lǎorén gǎnmào tuō jiǔ le yào xiǎoxīn fāzhǎn chéng fèiyán", "Lansia yang flunya berlarut harus waspada menjadi pneumonia."),
                        Word("w208_9", "肺炎", "fèiyán", "pneumonia / radang paru-paru", "Kosakata", "老人感冒拖久了要小心发展成肺炎", "Lǎorén gǎnmào tuō jiǔ le yào xiǎoxīn fāzhǎn chéng fèiyán", "Lansia yang flunya berlarut harus waspada menjadi pneumonia.")
                    ),
                    exercises = bab208Stage3Part1Exercises,
                    exercisesPart1 = bab208Stage3Part1Exercises,
                    exercisesPart2 = bab208Stage3Part2Exercises
                ),
                Lesson(
                    id = "u208_l4",
                    title = "Keracunan, Disabilitas & Kekurangan",
                    subtitle = "Kosakata 中毒, 残疾, 缺陷",
                    grammarNote = "Latihan percakapan sehari-hari untuk 中毒, 残疾, 缺陷.",
                    newWords = listOf(
                        Word("w208_10", "中毒", "zhòngdú", "keracunan", "Kosakata", "千万不要吃来历不明的蘑菇以免中毒", "Qiānwàn búyào chī láilì bùmíng de mógu yǐmiǎn zhòngdú", "Jangan makan jamur yang tidak jelas asalnya agar tidak keracunan."),
                        Word("w208_11", "残疾", "cánjí", "disabilitas / cacat fisik", "Kosakata", "任何制度都需要在实践中弥补缺陷", "Rènhé zhìdù dōu xūyào zài shíjiàn zhōng míbǔ quēxiàn", "Sistem apa pun perlu memperbaiki kekurangannya dalam praktik."),
                        Word("w208_12", "缺陷", "quēxiàn", "cacat / kekurangan", "Kosakata", "任何制度都需要在实践中弥补缺陷", "Rènhé zhìdù dōu xūyào zài shíjiàn zhōng míbǔ quēxiàn", "Sistem apa pun perlu memperbaiki kekurangannya dalam praktik.")
                    ),
                    exercises = bab208Stage4Part1Exercises,
                    exercisesPart1 = bab208Stage4Part1Exercises,
                    exercisesPart2 = bab208Stage4Part2Exercises
                ),
                Lesson(
                    id = "u208_l5",
                    title = "Mewarnai, Penampilan Luar & Panas Terik",
                    subtitle = "Kosakata 染, 外表, 炎热",
                    grammarNote = "Latihan percakapan sehari-hari untuk 染, 外表, 炎热.",
                    newWords = listOf(
                        Word("w208_13", "染", "rǎn", "mewarnai / terpapar", "Kosakata", "姐姐周末去理发店染了棕色头发", "Jiějie zhōumò qù lǐfàdiàn rǎn le zōngsè tóufa", "Kakak akhir pekan ke salon mewarnai rambut jadi cokelat."),
                        Word("w208_14", "外表", "wàibiǎo", "penampilan luar", "Kosakata", "炎热的夏天来一块冰西瓜真舒服", "Yánrè de xiàtiān lái yí kuài bīng xīguā zhēn shūfu", "Musim panas yang terik makan sepotong semangka dingin sungguh segar."),
                        Word("w208_15", "炎热", "yánrè", "panas terik", "Kosakata", "炎热的夏天来一块冰西瓜真舒服", "Yánrè de xiàtiān lái yí kuài bīng xīguā zhēn shūfu", "Musim panas yang terik makan sepotong semangka dingin sungguh segar.")
                    ),
                    exercises = bab208Stage5Part1Exercises,
                    exercisesPart1 = bab208Stage5Part1Exercises,
                    exercisesPart2 = bab208Stage5Part2Exercises
                ),
                Lesson(
                    id = "u208_l6",
                    title = "Mahal, Grafik & Absen / Check-in",
                    subtitle = "Kosakata 昂贵, 图表, 打卡",
                    grammarNote = "Latihan percakapan sehari-hari untuk 昂贵, 图表, 打卡.",
                    newWords = listOf(
                        Word("w208_16", "昂贵", "ángguì", "mahal sekali", "Kosakata", "虽然这款相机价格昂贵但画质极佳", "Suīrán zhè kuǎn xiàngjī jiàgé ángguì dàn huàzhì jíjiā", "Meski kamera ini harganya mahal tapi kualitas gambarnya luar biasa."),
                        Word("w208_17", "图表", "túbiǎo", "grafik / diagram", "Kosakata", "每天早上到公司第一件事就是打卡", "Měitiān zǎoshang dào gōngsī dìyī jiànshì jiùshì dǎkǎ", "Setiap pagi tiba di kantor hal pertama adalah absen."),
                        Word("w208_18", "打卡", "dǎkǎ", "absen / check-in tempat hits", "Kosakata", "每天早上到公司第一件事就是打卡", "Měitiān zǎoshang dào gōngsī dìyī jiànshì jiùshì dǎkǎ", "Setiap pagi tiba di kantor hal pertama adalah absen.")
                    ),
                    exercises = bab208Stage6Part1Exercises,
                    exercisesPart1 = bab208Stage6Part1Exercises,
                    exercisesPart2 = bab208Stage6Part2Exercises
                ),
                Lesson(
                    id = "u208_l7",
                    title = "Susu Bubuk & Melayang",
                    subtitle = "Kosakata 奶粉, 飘",
                    grammarNote = "Latihan percakapan sehari-hari untuk 奶粉, 飘.",
                    newWords = listOf(
                        Word("w208_19", "奶粉", "nǎifěn", "susu bubuk", "Kosakata", "爸爸用温水给宝宝冲了一瓶奶粉", "Bàba yòng wēnshuǐ gěi bǎobao chōng le yì píng nǎifěn", "Ayah menyeduh sebotol susu bubuk dengan air hangat untuk bayi."),
                        Word("w208_20", "飘", "piāo", "melayang / berkibar", "Kosakata", "厨房里飘出了阵阵炖鸡汤的香味", "Chúfáng lǐ piāo chū le zhènzhèn dùn jītāng de xiāngwèi", "Dari dapur tercium aroma harum sup ayam yang sedang direbus.")
                    ),
                    exercises = bab208Stage7Part1Exercises,
                    exercisesPart1 = bab208Stage7Part1Exercises,
                    exercisesPart2 = bab208Stage7Part2Exercises
                )
            )
        ),
        // BAB 209: Diagnosis, Terapi, Pembedahan & Farmasi
        UnitCourse(
            id = "unit_209",
            unitNumber = 209,
            title = "Diagnosis, Terapi, Pembedahan & Farmasi",
            subtitle = "Pengobatan, farmasi, pemulihan klinis, dan perawatan kesehatan tingkat HSK 6",
            bannerTitle = "Terapi & Farmasi",
            emoji = "💊",
            level = "Level 209 (HSK 6)",
            story = stories.getOrElse(208) { stories.first() },
            nodes = listOf(
                PathNode("u209_n1", "Farmasi, Pemulihan & Prinsip Kerja", Color(0xFF0284C7), NodeIconType.CAP, isCompleted = false, lessonId = "u209_l1"),
                PathNode("u209_n2", "Lengan, Kepala & Teknik / Cara", Color(0xFF0284C7), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u209_l2"),
                PathNode("u209_n3", "Membersihkan, Merogoh & Melambaikan Tangan", Color(0xFF0284C7), NodeIconType.CAP, isCompleted = false, lessonId = "u209_l3"),
                PathNode("u209_n4", "Menjawab, Berhasil & Mencoba", Color(0xFF0284C7), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u209_l4"),
                PathNode("u209_n5", "Mengalami, Sia-sia & Tampak", Color(0xFF0284C7), NodeIconType.CAP, isCompleted = false, lessonId = "u209_l5"),
                PathNode("u209_n6", "Jagoan, Jurusan IPA & Perdana Menteri", Color(0xFF0284C7), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u209_l6"),
                PathNode("u209_n7", "Teman-teman Semua & Mengapung", Color(0xFF0284C7), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u209_l7"),
                PathNode("u209_n8", "Kuis Cerita Bab 209", Color(0xFF0284C7), NodeIconType.BOOK, isCompleted = false, lessonId = "u209_l1"),
                PathNode("u209_n9", "Review & Checkpoint Bab 209", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u209_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u209_l1",
                    title = "Farmasi, Pemulihan & Prinsip Kerja",
                    subtitle = "Kosakata 医药, 康复, 原理",
                    grammarNote = "Latihan percakapan sehari-hari untuk 医药, 康复, 原理.",
                    newWords = listOf(
                        Word("w209_1", "医药", "yīyào", "medis dan farmasi", "Kosakata", "近年来生物医药行业发展迅速", "Jìn nián lái shēngwù yīyào hángyè fāzhǎn xùnsù", "Beberapa tahun ini industri biofarmasi berkembang pesat."),
                        Word("w209_2", "康复", "kāngfù", "pulih / sembuh total", "Kosakata", "老师用简单的实验讲解了这个物理原理", "Lǎoshī yòng jiǎndān de shíyàn jiǎngjiě le zhège wùlǐ yuánlǐ", "Guru menjelaskan prinsip fisika ini lewat percobaan sederhana."),
                        Word("w209_3", "原理", "yuánlǐ", "prinsip / cara kerja", "Kosakata", "老师用简单的实验讲解了这个物理原理", "Lǎoshī yòng jiǎndān de shíyàn jiǎngjiě le zhège wùlǐ yuánlǐ", "Guru menjelaskan prinsip fisika ini lewat percobaan sederhana.")
                    ),
                    exercises = bab209Stage1Part1Exercises,
                    exercisesPart1 = bab209Stage1Part1Exercises,
                    exercisesPart2 = bab209Stage1Part2Exercises
                ),
                Lesson(
                    id = "u209_l2",
                    title = "Lengan, Kepala & Teknik / Cara",
                    subtitle = "Kosakata 手臂, 脑袋, 手法",
                    grammarNote = "Latihan percakapan sehari-hari untuk 手臂, 脑袋, 手法.",
                    newWords = listOf(
                        Word("w209_4", "手臂", "shǒubì", "lengan", "Kosakata", "昨天打完网球今天手臂有点酸痛", "Zuótiān dǎ wán wǎngqiú jīntiān shǒubì yǒudiǎn suāntòng", "Kemarin selesai main tenis hari ini lengan agak pegal."),
                        Word("w209_5", "脑袋", "nǎodai", "kepala", "Kosakata", "这位按摩师的手法非常专业", "Zhè wèi ànmóshī de shǒufǎ fēicháng zhuānyè", "Teknik terapis pijat ini sangat profesional."),
                        Word("w209_6", "手法", "shǒufǎ", "teknik / gaya penyajian", "Kosakata", "这位按摩师的手法非常专业", "Zhè wèi ànmóshī de shǒufǎ fēicháng zhuānyè", "Teknik terapis pijat ini sangat profesional.")
                    ),
                    exercises = bab209Stage2Part1Exercises,
                    exercisesPart1 = bab209Stage2Part1Exercises,
                    exercisesPart2 = bab209Stage2Part2Exercises
                ),
                Lesson(
                    id = "u209_l3",
                    title = "Membersihkan, Merogoh & Melambaikan Tangan",
                    subtitle = "Kosakata 清理, 掏, 招手",
                    grammarNote = "Latihan percakapan sehari-hari untuk 清理, 掏, 招手.",
                    newWords = listOf(
                        Word("w209_7", "清理", "qīnglǐ", "membersihkan / membereskan", "Kosakata", "手机内存满了需要清理一下缓存", "Shǒujī nèicún mǎn le xūyào qīnglǐ yíxià huǎncún", "Memori ponsel penuh, perlu membersihkan cache dulu."),
                        Word("w209_8", "掏", "tāo", "merogoh / mengeluarkan dari saku", "Kosakata", "看到朋友走过来我立刻笑着招手", "Kàndào péngyou zǒu guòlái wǒ lìkè xiàozhe zhāoshǒu", "Melihat teman berjalan mendekat saya langsung melambaikan tangan sambil tersenyum."),
                        Word("w209_9", "招手", "zhāoshǒu", "melambaikan tangan", "Kosakata", "看到朋友走过来我立刻笑着招手", "Kàndào péngyou zǒu guòlái wǒ lìkè xiàozhe zhāoshǒu", "Melihat teman berjalan mendekat saya langsung melambaikan tangan sambil tersenyum.")
                    ),
                    exercises = bab209Stage3Part1Exercises,
                    exercisesPart1 = bab209Stage3Part1Exercises,
                    exercisesPart2 = bab209Stage3Part2Exercises
                ),
                Lesson(
                    id = "u209_l4",
                    title = "Menjawab, Berhasil & Mencoba",
                    subtitle = "Kosakata 答复, 得以, 试图",
                    grammarNote = "Latihan percakapan sehari-hari untuk 答复, 得以, 试图.",
                    newWords = listOf(
                        Word("w209_10", "答复", "dáfù", "jawaban / balasan resmi", "Kosakata", "收到申请后我们会在三天内给您答复", "Shōudào shēnqǐng hòu wǒmen huì zài sān tiān nèi gěi nín dáfù", "Setelah menerima lamaran kami akan memberi balasan dalam tiga hari."),
                        Word("w209_11", "得以", "déyǐ", "dapat / berhasil terlaksana", "Kosakata", "他试图用幽默的方式化解尴尬", "Tā shìtú yòng yōumò de fāngshì huàjiě gāngà", "Dia berusaha mencairkan kecanggungan dengan cara humoris."),
                        Word("w209_12", "试图", "shìtú", "berusaha / mencoba", "Kosakata", "他试图用幽默的方式化解尴尬", "Tā shìtú yòng yōumò de fāngshì huàjiě gāngà", "Dia berusaha mencairkan kecanggungan dengan cara humoris.")
                    ),
                    exercises = bab209Stage4Part1Exercises,
                    exercisesPart1 = bab209Stage4Part1Exercises,
                    exercisesPart2 = bab209Stage4Part2Exercises
                ),
                Lesson(
                    id = "u209_l5",
                    title = "Mengalami, Sia-sia & Tampak",
                    subtitle = "Kosakata 遭到, 白白, 显",
                    grammarNote = "Latihan percakapan sehari-hari untuk 遭到, 白白, 显.",
                    newWords = listOf(
                        Word("w209_13", "遭到", "zāodào", "mengalami / mendapat (hal buruk)", "Kosakata", "这个不合理的提议遭到了大家的反对", "Zhège bù hélǐ de tíyì zāodào le dàjiā de fǎnduì", "Usulan yang tidak masuk akal ini mendapat penolakan semua orang."),
                        Word("w209_14", "白白", "báibái", "sia-sia / percuma", "Kosakata", "你穿这件浅蓝色衬衫非常显年轻", "Nǐ chuān zhè jiàn qiǎnlánsè chènshān fēicháng xiǎn niánqīng", "Kamu memakai kemeja biru muda ini terlihat sangat awet muda."),
                        Word("w209_15", "显", "xiǎn", "tampak / terlihat", "Kosakata", "你穿这件浅蓝色衬衫非常显年轻", "Nǐ chuān zhè jiàn qiǎnlánsè chènshān fēicháng xiǎn niánqīng", "Kamu memakai kemeja biru muda ini terlihat sangat awet muda.")
                    ),
                    exercises = bab209Stage5Part1Exercises,
                    exercisesPart1 = bab209Stage5Part1Exercises,
                    exercisesPart2 = bab209Stage5Part2Exercises
                ),
                Lesson(
                    id = "u209_l6",
                    title = "Jagoan, Jurusan IPA & Perdana Menteri",
                    subtitle = "Kosakata 高手, 理科, 总理",
                    grammarNote = "Latihan percakapan sehari-hari untuk 高手, 理科, 总理.",
                    newWords = listOf(
                        Word("w209_16", "高手", "gāoshǒu", "ahli / jagoan", "Kosakata", "别看他很低调其实是个象棋高手", "Bié kàn tā hěn dīdiào qíshí shì ge xiàngqí gāoshǒu", "Jangan lihat dia rendah hati, sebenarnya dia jagoan catur."),
                        Word("w209_17", "理科", "lǐkē", "jurusan IPA / sains", "Kosakata", "新闻报道了两国总理会面的消息", "Xīnwén bàodào le liǎng guó zǒnglǐ huìmiàn de xiāoxi", "Berita melaporkan pertemuan perdana menteri kedua negara."),
                        Word("w209_18", "总理", "zǒnglǐ", "perdana menteri", "Kosakata", "新闻报道了两国总理会面的消息", "Xīnwén bàodào le liǎng guó zǒnglǐ huìmiàn de xiāoxi", "Berita melaporkan pertemuan perdana menteri kedua negara.")
                    ),
                    exercises = bab209Stage6Part1Exercises,
                    exercisesPart1 = bab209Stage6Part1Exercises,
                    exercisesPart2 = bab209Stage6Part2Exercises
                ),
                Lesson(
                    id = "u209_l7",
                    title = "Teman-teman Semua & Mengapung",
                    subtitle = "Kosakata 大伙儿, 漂",
                    grammarNote = "Latihan percakapan sehari-hari untuk 大伙儿, 漂.",
                    newWords = listOf(
                        Word("w209_19", "大伙儿", "dàhuǒr", "semua orang / teman-teman", "Kosakata", "大伙儿齐心协力很快就把场地搭好了", "Dàhuǒr qíxīnxiélì hěn kuài jiù bǎ chǎngdì dāhǎo le", "Semua orang bahu-membahu dengan cepat menyiapkan lokasi acara."),
                        Word("w209_20", "漂", "piāo", "mengapung / hanyut di air", "Kosakata", "忙了一天大伙儿都辛苦了", "Máng le yì tiān dàhuǒr dōu xīnkǔ le", "Sibuk seharian, teman-teman semua sudah bekerja keras.")
                    ),
                    exercises = bab209Stage7Part1Exercises,
                    exercisesPart1 = bab209Stage7Part1Exercises,
                    exercisesPart2 = bab209Stage7Part2Exercises
                )
            )
        ),
        // BAB 210: Pencegahan Penyakit, Imunitas & Kesehatan Masyarakat
        UnitCourse(
            id = "unit_210",
            unitNumber = 210,
            title = "Pencegahan Penyakit, Imunitas & Kesehatan Masyarakat",
            subtitle = "Sterilisasi, kekebalan tubuh, kesehatan, pemadam, dan pencegahan tingkat HSK 6",
            bannerTitle = "Imunitas & Higienitas",
            emoji = "🧼",
            level = "Level 210 (HSK 6)",
            story = stories.getOrElse(209) { stories.first() },
            nodes = listOf(
                PathNode("u210_n1", "Imunitas, Daya Tahan & Perawatan Kesehatan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u210_l1"),
                PathNode("u210_n2", "Disinfeksi, Racun & Timbul Penyakit", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u210_l2"),
                PathNode("u210_n3", "Menghilangkan, Mengonsumsi & Memusnahkan", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u210_l3"),
                PathNode("u210_n4", "Pemadam, Bebas Biaya & Tak Terhindarkan", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u210_l4"),
                PathNode("u210_n5", "Memesan, Memperkirakan & Ekspektasi", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u210_l5"),
                PathNode("u210_n6", "Sedih, Terkejut & Sebelah / Tetangga", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u210_l6"),
                PathNode("u210_n7", "Lumpur & Menyiram", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u210_l7"),
                PathNode("u210_n8", "Kuis Cerita Bab 210", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u210_l1"),
                PathNode("u210_n9", "Review & Checkpoint Bab 210", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u210_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u210_l1",
                    title = "Imunitas, Daya Tahan & Perawatan Kesehatan",
                    subtitle = "Kosakata 免疫, 抵抗, 保健",
                    grammarNote = "Latihan percakapan sehari-hari untuk 免疫, 抵抗, 保健.",
                    newWords = listOf(
                        Word("w210_1", "免疫", "miǎnyì", "imun / kekebalan tubuh", "Kosakata", "规律作息和均衡饮食能提高免疫力", "Guīlǜ zuòxī hé jūnhéng yǐnshí néng tígāo miǎnyì lì", "Jadwal teratur dan makan seimbang bisa meningkatkan imunitas."),
                        Word("w210_2", "抵抗", "dǐkàng", "melawan / daya tahan", "Kosakata", "奶奶每天早上都会做一套养生保健操", "Nǎinai měitiān zǎoshang dōu huì zuò yí tào yǎngshēng bǎojiàn cāo", "Nenek setiap pagi selalu melakukan senam kesehatan."),
                        Word("w210_3", "保健", "bǎojiàn", "perawatan kesehatan", "Kosakata", "奶奶每天早上都会做一套养生保健操", "Nǎinai měitiān zǎoshang dōu huì zuò yí tào yǎngshēng bǎojiàn cāo", "Nenek setiap pagi selalu melakukan senam kesehatan.")
                    ),
                    exercises = bab210Stage1Part1Exercises,
                    exercisesPart1 = bab210Stage1Part1Exercises,
                    exercisesPart2 = bab210Stage1Part2Exercises
                ),
                Lesson(
                    id = "u210_l2",
                    title = "Disinfeksi, Racun & Timbul Penyakit",
                    subtitle = "Kosakata 消毒, 毒, 发病",
                    grammarNote = "Latihan percakapan sehari-hari untuk 消毒, 毒, 发病.",
                    newWords = listOf(
                        Word("w210_4", "消毒", "xiāodú", "mensterilkan / disinfeksi", "Kosakata", "医院的医疗器械每次使用前都要消毒", "Yīyuàn de yīliáo qìxiè měi cì shǐyòng qián dōu yào xiāodú", "Alat medis rumah sakit harus disterilkan sebelum setiap pemakaian."),
                        Word("w210_5", "毒", "dú", "racun / beracun", "Kosakata", "换季时节是过敏性鼻炎的高发病期", "Huànjì shíjié shì guòmǐnxìng bíyán de gāo fābìng qī", "Pergantian musim adalah masa tinggi kambuhnya rinitis alergi."),
                        Word("w210_6", "发病", "fābìng", "jatuh sakit / kambuh", "Kosakata", "换季时节是过敏性鼻炎的高发病期", "Huànjì shíjié shì guòmǐnxìng bíyán de gāo fābìng qī", "Pergantian musim adalah masa tinggi kambuhnya rinitis alergi.")
                    ),
                    exercises = bab210Stage2Part1Exercises,
                    exercisesPart1 = bab210Stage2Part1Exercises,
                    exercisesPart2 = bab210Stage2Part2Exercises
                ),
                Lesson(
                    id = "u210_l3",
                    title = "Menghilangkan, Mengonsumsi & Memusnahkan",
                    subtitle = "Kosakata 消除, 消耗, 消灭",
                    grammarNote = "Latihan percakapan sehari-hari untuk 消除, 消耗, 消灭.",
                    newWords = listOf(
                        Word("w210_7", "消除", "xiāochú", "menghilangkan / melenyapkan", "Kosakata", "坦诚沟通可以消除彼此的误会", "Tǎnchéng gōutōng kěyǐ xiāochú bǐcǐ de wùhuì", "Komunikasi terbuka bisa menghilangkan kesalahpahaman."),
                        Word("w210_8", "消耗", "xiāohào", "menghabiskan / membakar (kalori)", "Kosakata", "夏天要注意清理积水消灭蚊虫", "Xiàtiān yào zhùyì qīnglǐ jīshuǐ xiāomiè wénchóng", "Musim panas harus bersihkan genangan air untuk membasmi nyamuk."),
                        Word("w210_9", "消灭", "xiāomiè", "membasmi / memusnahkan", "Kosakata", "夏天要注意清理积水消灭蚊虫", "Xiàtiān yào zhùyì qīnglǐ jīshuǐ xiāomiè wénchóng", "Musim panas harus bersihkan genangan air untuk membasmi nyamuk.")
                    ),
                    exercises = bab210Stage3Part1Exercises,
                    exercisesPart1 = bab210Stage3Part1Exercises,
                    exercisesPart2 = bab210Stage3Part2Exercises
                ),
                Lesson(
                    id = "u210_l4",
                    title = "Pemadam, Bebas Biaya & Tak Terhindarkan",
                    subtitle = "Kosakata 消防, 免, 难免",
                    grammarNote = "Latihan percakapan sehari-hari untuk 消防, 免, 难免.",
                    newWords = listOf(
                        Word("w210_10", "消防", "xiāofáng", "pemadam kebakaran", "Kosakata", "楼道里的消防通道严禁堆放杂物", "Lóudào lǐ de xiāofáng tōngdào yánjìn duīfàng záwù", "Jalur pemadam kebakaran di lorong dilarang ditaruh barang."),
                        Word("w210_11", "免", "miǎn", "bebas / menghindari", "Kosakata", "第一次做演讲难免会有点紧张", "Dìyīcì zuò yǎnjiǎng nánmiǎn huì yǒudiǎn jǐnzhāng", "Pertama kali berpidato wajar saja sedikit gugup."),
                        Word("w210_12", "难免", "nánmiǎn", "tak terhindarkan / wajar saja", "Kosakata", "第一次做演讲难免会有点紧张", "Dìyīcì zuò yǎnjiǎng nánmiǎn huì yǒudiǎn jǐnzhāng", "Pertama kali berpidato wajar saja sedikit gugup.")
                    ),
                    exercises = bab210Stage4Part1Exercises,
                    exercisesPart1 = bab210Stage4Part1Exercises,
                    exercisesPart2 = bab210Stage4Part2Exercises
                ),
                Lesson(
                    id = "u210_l5",
                    title = "Memesan, Memperkirakan & Ekspektasi",
                    subtitle = "Kosakata 预定, 预料, 预期",
                    grammarNote = "Latihan percakapan sehari-hari untuk 预定, 预料, 预期.",
                    newWords = listOf(
                        Word("w210_13", "预定", "yùdìng", "memesan / menjadwalkan", "Kosakata", "我已经预定了明天晚上六点的餐厅", "Wǒ yǐjīng yùdìng le míngtiān wǎnshang liù diǎn de cāntīng", "Saya sudah memesan restoran untuk besok pukul enam sore."),
                        Word("w210_14", "预料", "yùliào", "memperkirakan / menduga", "Kosakata", "这次新产品的销量达到了预期目标", "Zhè cì xīn chǎnpǐn de xiāoliàng dádào le yùqī mùbiāo", "Penjualan produk baru kali ini mencapai target yang diharapkan."),
                        Word("w210_15", "预期", "yùqī", "ekspektasi / target yang diharapkan", "Kosakata", "这次新产品的销量达到了预期目标", "Zhè cì xīn chǎnpǐn de xiāoliàng dádào le yùqī mùbiāo", "Penjualan produk baru kali ini mencapai target yang diharapkan.")
                    ),
                    exercises = bab210Stage5Part1Exercises,
                    exercisesPart1 = bab210Stage5Part1Exercises,
                    exercisesPart2 = bab210Stage5Part2Exercises
                ),
                Lesson(
                    id = "u210_l6",
                    title = "Sedih, Terkejut & Sebelah / Tetangga",
                    subtitle = "Kosakata 悲伤, 惊讶, 隔壁",
                    grammarNote = "Latihan percakapan sehari-hari untuk 悲伤, 惊讶, 隔壁.",
                    newWords = listOf(
                        Word("w210_16", "悲伤", "bēishāng", "sedih / berduka", "Kosakata", "这部电影的结局让许多观众感到悲伤", "Zhè bù diànyǐng de jiéjú ràng xǔduō guānzhòng gǎndào bēishāng", "Akhir film ini membuat banyak penonton merasa sedih."),
                        Word("w210_17", "惊讶", "jīngyà", "terkejut / heran", "Kosakata", "隔壁新搬来的邻居非常友好", "Gébì xīn bānlái de línjū fēicháng yǒuhǎo", "Tetangga sebelah yang baru pindah sangat ramah."),
                        Word("w210_18", "隔壁", "gébì", "sebelah (kamar/rumah)", "Kosakata", "隔壁新搬来的邻居非常友好", "Gébì xīn bānlái de línjū fēicháng yǒuhǎo", "Tetangga sebelah yang baru pindah sangat ramah.")
                    ),
                    exercises = bab210Stage6Part1Exercises,
                    exercisesPart1 = bab210Stage6Part1Exercises,
                    exercisesPart2 = bab210Stage6Part2Exercises
                ),
                Lesson(
                    id = "u210_l7",
                    title = "Lumpur & Menyiram",
                    subtitle = "Kosakata 泥, 泼",
                    grammarNote = "Latihan percakapan sehari-hari untuk 泥, 泼.",
                    newWords = listOf(
                        Word("w210_19", "泥", "ní", "lumpur / tanah liat", "Kosakata", "雨后走路小心别把泥溅到裤子上", "Yǔ hòu zǒulù xiǎoxīn bié bǎ ní jiàn dào kùzi shàng", "Berjalan setelah hujan hati-hati jangan sampai lumpur memercik ke celana."),
                        Word("w210_20", "泼", "pō", "menyiram / memercikkan air", "Kosakata", "小朋友用彩泥捏出了一只小兔子", "Xiǎopéngyou yòng cǎi ní niē chū le yì zhī xiǎotùzi", "Anak kecil membentuk kelinci kecil dari plastisin warna.")
                    ),
                    exercises = bab210Stage7Part1Exercises,
                    exercisesPart1 = bab210Stage7Part1Exercises,
                    exercisesPart2 = bab210Stage7Part2Exercises
                )
            )
        ),
        // BAB 211: Gizi, Kuliner Sehat, Rasa & Pengolahan Pangan
        UnitCourse(
            id = "unit_211",
            unitNumber = 211,
            title = "Gizi, Kuliner Sehat, Rasa & Pengolahan Pangan",
            subtitle = "Bahan pangan, cita rasa, selera makan, nutrisi, dan keamanan pangan tingkat HSK 6",
            bannerTitle = "Gizi & Kuliner",
            emoji = "🥗",
            level = "Level 211 (HSK 6)",
            story = stories.getOrElse(210) { stories.first() },
            nodes = listOf(
                PathNode("u211_n1", "Mencicipi, Selera & Indra Perasa", Color(0xFF16A34A), NodeIconType.CAP, isCompleted = false, lessonId = "u211_l1"),
                PathNode("u211_n2", "Kecap Asin, Aroma & Ventilasi", Color(0xFF16A34A), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u211_l2"),
                PathNode("u211_n3", "Kental/Kuat, Cerah & Tegas", Color(0xFF16A34A), NodeIconType.CAP, isCompleted = false, lessonId = "u211_l3"),
                PathNode("u211_n4", "Menarik, Monoton & Tema", Color(0xFF16A34A), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u211_l4"),
                PathNode("u211_n5", "Mengatur, Sehat/Lengkap & Pensiun", Color(0xFF16A34A), NodeIconType.CAP, isCompleted = false, lessonId = "u211_l5"),
                PathNode("u211_n6", "Operasional, Hadiah & Jatuh", Color(0xFF16A34A), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u211_l6"),
                PathNode("u211_n7", "Prajurit & Menerjang / Menghambur", Color(0xFF16A34A), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u211_l7"),
                PathNode("u211_n8", "Kuis Cerita Bab 211", Color(0xFF16A34A), NodeIconType.BOOK, isCompleted = false, lessonId = "u211_l1"),
                PathNode("u211_n9", "Review & Checkpoint Bab 211", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u211_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u211_l1",
                    title = "Mencicipi, Selera & Indra Perasa",
                    subtitle = "Kosakata 品尝, 食欲, 味觉",
                    grammarNote = "Latihan percakapan sehari-hari untuk 品尝, 食欲, 味觉.",
                    newWords = listOf(
                        Word("w211_1", "品尝", "pǐncháng", "mencicipi / menikmati rasa", "Kosakata", "来到这座城市一定要品尝当地小吃", "Lái dào zhè zuò chéngshì yídìng yào pǐncháng dāngdì xiǎochī", "Datang ke kota ini wajib mencicipi jajanan lokal."),
                        Word("w211_2", "食欲", "shíyù", "nafsu makan", "Kosakata", "重感冒时味觉往往会暂时变弱", "Zhòng gǎnmào shí wèijué wǎngwǎng huì zànshí biàn ruò", "Saat flu berat indra perasa sering melemah sementara."),
                        Word("w211_3", "味觉", "wèijué", "indra perasa", "Kosakata", "重感冒时味觉往往会暂时变弱", "Zhòng gǎnmào shí wèijué wǎngwǎng huì zànshí biàn ruò", "Saat flu berat indra perasa sering melemah sementara.")
                    ),
                    exercises = bab211Stage1Part1Exercises,
                    exercisesPart1 = bab211Stage1Part1Exercises,
                    exercisesPart2 = bab211Stage1Part2Exercises
                ),
                Lesson(
                    id = "u211_l2",
                    title = "Kecap Asin, Aroma & Ventilasi",
                    subtitle = "Kosakata 酱油, 气味, 通风",
                    grammarNote = "Latihan percakapan sehari-hari untuk 酱油, 气味, 通风.",
                    newWords = listOf(
                        Word("w211_4", "酱油", "jiàngyóu", "kecap asin", "Kosakata", "炒青菜时加一点酱油味道更香", "Chǎoqīngcài shí jiā yìdiǎn jiàngyóu wèidào gèng xiāng", "Saat menumis sayur tambah sedikit kecap asin rasanya lebih harum."),
                        Word("w211_5", "气味", "qìwèi", "aroma / bau", "Kosakata", "每天早上打开窗户给房间通风换气", "Měitiān zǎoshang dǎkāi chuānghu gěi fángjiān tōngfēng huànqì", "Setiap pagi buka jendela untuk sirkulasi udara kamar."),
                        Word("w211_6", "通风", "tōngfēng", "ventilasi / sirkulasi udara", "Kosakata", "每天早上打开窗户给房间通风换气", "Měitiān zǎoshang dǎkāi chuānghu gěi fángjiān tōngfēng huànqì", "Setiap pagi buka jendela untuk sirkulasi udara kamar.")
                    ),
                    exercises = bab211Stage2Part1Exercises,
                    exercisesPart1 = bab211Stage2Part1Exercises,
                    exercisesPart2 = bab211Stage2Part2Exercises
                ),
                Lesson(
                    id = "u211_l3",
                    title = "Kental/Kuat, Cerah & Tegas",
                    subtitle = "Kosakata 浓厚, 鲜艳, 鲜明",
                    grammarNote = "Latihan percakapan sehari-hari untuk 浓厚, 鲜艳, 鲜明.",
                    newWords = listOf(
                        Word("w211_7", "浓厚", "nónghòu", "kental / sangat kuat (minat/suasana)", "Kosakata", "弟弟对天文学抱有非常浓厚的兴趣", "Dìdi duì tiānwénxué bàoyǒu fēicháng nónghòu de xìngqù", "Adik memiliki minat sangat kuat terhadap astronomi."),
                        Word("w211_8", "鲜艳", "xiānyàn", "cerah / mencolok warnanya", "Kosakata", "这两张照片形成了鲜明的对比", "Zhè liǎng zhāng zhàopiàn xíngchéng le xiānmíng de duìbǐ", "Kedua foto ini membentuk kontras yang sangat jelas."),
                        Word("w211_9", "鲜明", "xiānmíng", "jelas / kontras / tegas", "Kosakata", "这两张照片形成了鲜明的对比", "Zhè liǎng zhāng zhàopiàn xíngchéng le xiānmíng de duìbǐ", "Kedua foto ini membentuk kontras yang sangat jelas.")
                    ),
                    exercises = bab211Stage3Part1Exercises,
                    exercisesPart1 = bab211Stage3Part1Exercises,
                    exercisesPart2 = bab211Stage3Part2Exercises
                ),
                Lesson(
                    id = "u211_l4",
                    title = "Menarik, Monoton & Tema",
                    subtitle = "Kosakata 趣味, 单调, 题材",
                    grammarNote = "Latihan percakapan sehari-hari untuk 趣味, 单调, 题材.",
                    newWords = listOf(
                        Word("w211_10", "趣味", "qùwèi", "keseruan / daya tarik", "Kosakata", "这场趣味运动会让大家笑声不断", "Zhè chǎng qùwèi yùndònghuì ràng dàjiā xiàoshēng búduàn", "Pekan olahraga seru ini membuat semua tertawa terus."),
                        Word("w211_11", "单调", "dāndiào", "monoton / membosankan", "Kosakata", "这部电影的题材非常新颖贴近现实", "Zhèbù diànyǐng de tícái fēicháng xīnyǐng tiējìn xiànshí", "Tema film ini sangat segar dan dekat dengan kenyataan."),
                        Word("w211_12", "题材", "tícái", "tema / topik karya", "Kosakata", "这部电影的题材非常新颖贴近现实", "Zhèbù diànyǐng de tícái fēicháng xīnyǐng tiējìn xiànshí", "Tema film ini sangat segar dan dekat dengan kenyataan.")
                    ),
                    exercises = bab211Stage4Part1Exercises,
                    exercisesPart1 = bab211Stage4Part1Exercises,
                    exercisesPart2 = bab211Stage4Part2Exercises
                ),
                Lesson(
                    id = "u211_l5",
                    title = "Mengatur, Sehat/Lengkap & Pensiun",
                    subtitle = "Kosakata 调节, 健全, 养老",
                    grammarNote = "Latihan percakapan sehari-hari untuk 调节, 健全, 养老.",
                    newWords = listOf(
                        Word("w211_13", "调节", "tiáojié", "mengatur / menyeimbangkan", "Kosakata", "听音乐是很好的情绪调节方式", "Tīng yīnyuè shì hěn hǎo de qíngxù tiáojié fāngshì", "Mendengarkan musik adalah cara bagus mengatur emosi."),
                        Word("w211_14", "健全", "jiànquán", "sehat utuh / lengkap (sistem)", "Kosakata", "父母退休后打算去气候温暖的地方养老", "Fùmǔ tuìxiū hòu dǎsuàn qù qìhòu wēnnuǎn de dìfang yǎnglǎo", "Setelah pensiun orang tua berencana menikmati hari tua di tempat hangat."),
                        Word("w211_15", "养老", "yǎnglǎo", "hari tua / pensiun", "Kosakata", "父母退休后打算去气候温暖的地方养老", "Fùmǔ tuìxiū hòu dǎsuàn qù qìhòu wēnnuǎn de dìfang yǎnglǎo", "Setelah pensiun orang tua berencana menikmati hari tua di tempat hangat.")
                    ),
                    exercises = bab211Stage5Part1Exercises,
                    exercisesPart1 = bab211Stage5Part1Exercises,
                    exercisesPart2 = bab211Stage5Part2Exercises
                ),
                Lesson(
                    id = "u211_l6",
                    title = "Operasional, Hadiah & Jatuh",
                    subtitle = "Kosakata 运营, 奖品, 跌",
                    grammarNote = "Latihan percakapan sehari-hari untuk 运营, 奖品, 跌.",
                    newWords = listOf(
                        Word("w211_16", "运营", "yùnyíng", "mengoperasikan / operasional", "Kosakata", "新地铁线路明天正式投入运营", "Xīn dìtiě xiànlù míngtiān zhèngshì tóurù yùnyíng", "Jalur MRT baru besok resmi mulai beroperasi."),
                        Word("w211_17", "奖品", "jiǎngpǐn", "hadiah lomba", "Kosakata", "路滑小心走路千万别跌倒了", "Lùhuá xiǎoxīn zǒulù qiānwàn bié diē dǎo le", "Jalan licin, jalan hati-hati jangan sampai terjatuh."),
                        Word("w211_18", "跌", "diē", "jatuh / turun drastis", "Kosakata", "路滑小心走路千万别跌倒了", "Lùhuá xiǎoxīn zǒulù qiānwàn bié diē dǎo le", "Jalan licin, jalan hati-hati jangan sampai terjatuh.")
                    ),
                    exercises = bab211Stage6Part1Exercises,
                    exercisesPart1 = bab211Stage6Part1Exercises,
                    exercisesPart2 = bab211Stage6Part2Exercises
                ),
                Lesson(
                    id = "u211_l7",
                    title = "Prajurit & Menerjang / Menghambur",
                    subtitle = "Kosakata 兵, 扑",
                    grammarNote = "Latihan percakapan sehari-hari untuk 兵, 扑.",
                    newWords = listOf(
                        Word("w211_19", "兵", "bīng", "prajurit / tentara", "Kosakata", "爷爷年轻时曾在部队当过兵", "Yéye niánqīng shí céng zài bùduì dāng guo bīng", "Kakek waktu muda pernah menjadi prajurit di tentara."),
                        Word("w211_20", "扑", "pū", "menghambur / menerjang", "Kosakata", "打开门一股暖气扑面而来", "Dǎkāi mén yì gǔ nuǎnqì pū miàn ér lái", "Membuka pintu, hawa hangat langsung menerpa wajah.")
                    ),
                    exercises = bab211Stage7Part1Exercises,
                    exercisesPart1 = bab211Stage7Part1Exercises,
                    exercisesPart2 = bab211Stage7Part2Exercises
                )
            )
        ),
        // BAB 212: Kebugaran, Terapi Pijat, Relaksasi & Pemulihan
        UnitCourse(
            id = "unit_212",
            unitNumber = 212,
            title = "Kebugaran, Terapi Pijat, Relaksasi & Pemulihan",
            subtitle = "Pijat, kebugaran, vitamin, jantung, dan keseimbangan raga-jiwa tingkat HSK 6",
            bannerTitle = "Kebugaran & Pijat",
            emoji = "💆",
            level = "Level 212 (HSK 6)",
            story = stories.getOrElse(211) { stories.first() },
            nodes = listOf(
                PathNode("u212_n1", "Pijat, Raga-Jiwa & Vitalitas", Color(0xFF0D9488), NodeIconType.CAP, isCompleted = false, lessonId = "u212_l1"),
                PathNode("u212_n2", "Jantung, Vitamin & Menghangatkan Diri", Color(0xFF0D9488), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u212_l2"),
                PathNode("u212_n3", "Lubuk Hati, Di Mata & Harapan Hati", Color(0xFF0D9488), NodeIconType.CAP, isCompleted = false, lessonId = "u212_l3"),
                PathNode("u212_n4", "Seumur Hidup, Sekujur Tubuh & Itu Sendiri", Color(0xFF0D9488), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u212_l4"),
                PathNode("u212_n5", "Menjaga Barang, Lemah & Mual", Color(0xFF0D9488), NodeIconType.CAP, isCompleted = false, lessonId = "u212_l5"),
                PathNode("u212_n6", "Idola, Nada Suara & Memadamkan Api", Color(0xFF0D9488), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u212_l6"),
                PathNode("u212_n7", "Sepeda Motor & Kekerasan", Color(0xFF0D9488), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u212_l7"),
                PathNode("u212_n8", "Kuis Cerita Bab 212", Color(0xFF0D9488), NodeIconType.BOOK, isCompleted = false, lessonId = "u212_l1"),
                PathNode("u212_n9", "Review & Checkpoint Bab 212", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u212_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u212_l1",
                    title = "Pijat, Raga-Jiwa & Vitalitas",
                    subtitle = "Kosakata 按摩, 身心, 活力",
                    grammarNote = "Latihan percakapan sehari-hari untuk 按摩, 身心, 活力.",
                    newWords = listOf(
                        Word("w212_1", "按摩", "ànmó", "pijat / memijat", "Kosakata", "工作累了去做个肩颈按摩真舒服", "Gōngzuò lèi le qù zuò ge jiānjǐng ànmó zhēn shūfu", "Lelah bekerja pergi pijat bahu dan leher sungguh nyaman."),
                        Word("w212_2", "身心", "shēnxīn", "jasmani dan rohani / raga-jiwa", "Kosakata", "每天坚持晨跑让他充满了青春活力", "Měitiān jiānchí chénpǎo ràng tā chōngmǎn le qīngchūn huólì", "Rutin lari pagi setiap hari membuatnya penuh vitalitas."),
                        Word("w212_3", "活力", "huólì", "energi / vitalitas", "Kosakata", "每天坚持晨跑让他充满了青春活力", "Měitiān jiānchí chénpǎo ràng tā chōngmǎn le qīngchūn huólì", "Rutin lari pagi setiap hari membuatnya penuh vitalitas.")
                    ),
                    exercises = bab212Stage1Part1Exercises,
                    exercisesPart1 = bab212Stage1Part1Exercises,
                    exercisesPart2 = bab212Stage1Part2Exercises
                ),
                Lesson(
                    id = "u212_l2",
                    title = "Jantung, Vitamin & Menghangatkan Diri",
                    subtitle = "Kosakata 心脏, 维生素, 保暖",
                    grammarNote = "Latihan percakapan sehari-hari untuk 心脏, 维生素, 保暖.",
                    newWords = listOf(
                        Word("w212_4", "心脏", "xīnzàng", "jantung", "Kosakata", "适量的有氧运动对心脏非常有益", "Shìliàng de yǒuyǎng yùndòng duì xīnzàng fēicháng yǒuyì", "Olahraga aerobik secukupnya sangat baik untuk jantung."),
                        Word("w212_5", "维生素", "wéishēngsù", "vitamin", "Kosakata", "降温了出门一定要注意防寒保暖", "Jiàngwēn le chūmén yídìng yào zhùyì fánghán bǎonuǎn", "Suhu turun, keluar rumah harus jaga kehangatan tubuh."),
                        Word("w212_6", "保暖", "bǎonuǎn", "menjaga kehangatan tubuh", "Kosakata", "降温了出门一定要注意防寒保暖", "Jiàngwēn le chūmén yídìng yào zhùyì fánghán bǎonuǎn", "Suhu turun, keluar rumah harus jaga kehangatan tubuh.")
                    ),
                    exercises = bab212Stage2Part1Exercises,
                    exercisesPart1 = bab212Stage2Part1Exercises,
                    exercisesPart2 = bab212Stage2Part2Exercises
                ),
                Lesson(
                    id = "u212_l3",
                    title = "Lubuk Hati, Di Mata & Harapan Hati",
                    subtitle = "Kosakata 心底, 心目, 心愿",
                    grammarNote = "Latihan percakapan sehari-hari untuk 心底, 心目, 心愿.",
                    newWords = listOf(
                        Word("w212_7", "心底", "xīndǐ", "lubuk hati", "Kosakata", "我从心底里感谢你一直以来的陪伴", "Wǒ cóng xīndǐ lǐ gǎnxiè nǐ yìzhí yǐlái de péibàn", "Saya berterima kasih dari lubuk hati atas kebersamaanmu selama ini."),
                        Word("w212_8", "心目", "xīnmù", "dalam pandangan / di hati", "Kosakata", "今年我最大的心愿是带父母去旅行", "Jīnnián wǒ zuìdà de xīnyuàn shì dài fùmǔ qù lǚxíng", "Harapan terbesar saya tahun ini adalah mengajak orang tua berwisata."),
                        Word("w212_9", "心愿", "xīnyuàn", "harapan / keinginan hati", "Kosakata", "今年我最大的心愿是带父母去旅行", "Jīnnián wǒ zuìdà de xīnyuàn shì dài fùmǔ qù lǚxíng", "Harapan terbesar saya tahun ini adalah mengajak orang tua berwisata.")
                    ),
                    exercises = bab212Stage3Part1Exercises,
                    exercisesPart1 = bab212Stage3Part1Exercises,
                    exercisesPart2 = bab212Stage3Part2Exercises
                ),
                Lesson(
                    id = "u212_l4",
                    title = "Seumur Hidup, Sekujur Tubuh & Itu Sendiri",
                    subtitle = "Kosakata 终身, 一身, 本身",
                    grammarNote = "Latihan percakapan sehari-hari untuk 终身, 一身, 本身.",
                    newWords = listOf(
                        Word("w212_10", "终身", "zhōngshēn", "seumur hidup", "Kosakata", "保持好奇心坚持终身学习非常重要", "Bǎochí hàoqíxīn jiānchí zhōngshēn xuéxí fēicháng zhòngyào", "Menjaga rasa ingin tahu dan belajar seumur hidup sangat penting."),
                        Word("w212_11", "一身", "yìshēn", "sekujur tubuh / satu setel", "Kosakata", "这个想法本身很好只是执行起来有点难", "Zhège xiǎngfǎ běnshēn hěn hǎo zhǐshì zhíxíng qǐlái yǒudiǎn nán", "Ide ini sendiri bagus, hanya pelaksanaannya agak sulit."),
                        Word("w212_12", "本身", "běnshēn", "itu sendiri", "Kosakata", "这个想法本身很好只是执行起来有点难", "Zhège xiǎngfǎ běnshēn hěn hǎo zhǐshì zhíxíng qǐlái yǒudiǎn nán", "Ide ini sendiri bagus, hanya pelaksanaannya agak sulit.")
                    ),
                    exercises = bab212Stage4Part1Exercises,
                    exercisesPart1 = bab212Stage4Part1Exercises,
                    exercisesPart2 = bab212Stage4Part2Exercises
                ),
                Lesson(
                    id = "u212_l5",
                    title = "Menjaga Barang, Lemah & Mual",
                    subtitle = "Kosakata 保管, 薄弱, 恶心",
                    grammarNote = "Latihan percakapan sehari-hari untuk 保管, 薄弱, 恶心.",
                    newWords = listOf(
                        Word("w212_13", "保管", "bǎoguǎn", "menyimpan / menjaga baik-baik", "Kosakata", "发票很重要请一定妥善保管", "Fāpiào hěn zhòngyào qǐng yídìng tuǒshàn bǎoguǎn", "Kuitansi sangat penting, harap simpan dengan baik."),
                        Word("w212_14", "薄弱", "bóruò", "lemah / rentan", "Kosakata", "他晕车之后觉得头晕有点恶心", "Tā yūnchē zhīhòu juéde tóuyūn yǒudiǎn ěxin", "Setelah mabuk kendaraan dia merasa pusing dan agak mual."),
                        Word("w212_15", "恶心", "ěxin", "mual / menjijikkan", "Kosakata", "他晕车之后觉得头晕有点恶心", "Tā yūnchē zhīhòu juéde tóuyūn yǒudiǎn ěxin", "Setelah mabuk kendaraan dia merasa pusing dan agak mual.")
                    ),
                    exercises = bab212Stage5Part1Exercises,
                    exercisesPart1 = bab212Stage5Part1Exercises,
                    exercisesPart2 = bab212Stage5Part2Exercises
                ),
                Lesson(
                    id = "u212_l6",
                    title = "Idola, Nada Suara & Memadamkan Api",
                    subtitle = "Kosakata 偶像, 声调, 扑灭",
                    grammarNote = "Latihan percakapan sehari-hari untuk 偶像, 声调, 扑灭.",
                    newWords = listOf(
                        Word("w212_16", "偶像", "ǒuxiàng", "idola", "Kosakata", "那位奥运冠军是许多青少年的偶像", "Nà wèi Àoyùn guànjūn shì xǔduō qīngshàonián de ǒuxiàng", "Juara Olimpiade itu adalah idola banyak remaja."),
                        Word("w212_17", "声调", "shēngdiào", "nada (bahasa Mandarin)", "Kosakata", "消防员迅速赶到现场扑灭了大火", "Xiāofángyuán xùnsù gǎndào xiànchǎng pūmiè le dàhuǒ", "Pemadam kebakaran cepat tiba di lokasi dan memadamkan api besar."),
                        Word("w212_18", "扑灭", "pūmiè", "memadamkan (api)", "Kosakata", "消防员迅速赶到现场扑灭了大火", "Xiāofángyuán xùnsù gǎndào xiànchǎng pūmiè le dàhuǒ", "Pemadam kebakaran cepat tiba di lokasi dan memadamkan api besar.")
                    ),
                    exercises = bab212Stage6Part1Exercises,
                    exercisesPart1 = bab212Stage6Part1Exercises,
                    exercisesPart2 = bab212Stage6Part2Exercises
                ),
                Lesson(
                    id = "u212_l7",
                    title = "Sepeda Motor & Kekerasan",
                    subtitle = "Kosakata 摩托车, 暴力",
                    grammarNote = "Latihan percakapan sehari-hari untuk 摩托车, 暴力.",
                    newWords = listOf(
                        Word("w212_19", "摩托车", "mótuōchē", "sepeda motor", "Kosakata", "骑摩托车出行必须规范佩戴头盔", "Qí mótuōchē chūxíng bìxū guīfàn pèidài tóukuī", "Naik sepeda motor wajib memakai helm sesuai aturan."),
                        Word("w212_20", "暴力", "bàolì", "kekerasan", "Kosakata", "哥哥周末喜欢骑摩托车去郊外兜风", "Gēge zhōumò xǐhuan qí mótuōchē qù jiāowài dōufēng", "Kakak akhir pekan suka naik motor jalan-jalan ke pinggiran kota.")
                    ),
                    exercises = bab212Stage7Part1Exercises,
                    exercisesPart1 = bab212Stage7Part1Exercises,
                    exercisesPart2 = bab212Stage7Part2Exercises
                )
            )
        ),
        // BAB 213: Olahraga Prestasi, Strategi Tim & Sportivitas
        UnitCourse(
            id = "unit_213",
            unitNumber = 213,
            title = "Olahraga Prestasi, Strategi Tim & Sportivitas",
            subtitle = "Turnamen, medali, taktik bertanding, stadion, dan semangat juara tingkat HSK 6",
            bannerTitle = "Olahraga & Medali",
            emoji = "🏅",
            level = "Level 213 (HSK 6)",
            story = stories.getOrElse(212) { stories.first() },
            nodes = listOf(
                PathNode("u213_n1", "Medali Emas, Perak & Perunggu", Color(0xFFD97706), NodeIconType.CAP, isCompleted = false, lessonId = "u213_l1"),
                PathNode("u213_n2", "Medali, Juara Tiga & Senam", Color(0xFFD97706), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u213_l2"),
                PathNode("u213_n3", "Turnamen, Kompetisi & Stadion", Color(0xFFD97706), NodeIconType.CAP, isCompleted = false, lessonId = "u213_l3"),
                PathNode("u213_n4", "Strategi, Tampil & Suasana / Acara", Color(0xFFD97706), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u213_l4"),
                PathNode("u213_n5", "Undian, Menang Undian & Memuji", Color(0xFFD97706), NodeIconType.CAP, isCompleted = false, lessonId = "u213_l5"),
                PathNode("u213_n6", "Rekaman Video, Merekam & Bertenaga", Color(0xFFD97706), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u213_l6"),
                PathNode("u213_n7", "Pelangi & Tanjakan / Lereng", Color(0xFFD97706), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u213_l7"),
                PathNode("u213_n8", "Kuis Cerita Bab 213", Color(0xFFD97706), NodeIconType.BOOK, isCompleted = false, lessonId = "u213_l1"),
                PathNode("u213_n9", "Review & Checkpoint Bab 213", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u213_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u213_l1",
                    title = "Medali Emas, Perak & Perunggu",
                    subtitle = "Kosakata 金牌, 银牌, 铜牌",
                    grammarNote = "Latihan percakapan sehari-hari untuk 金牌, 银牌, 铜牌.",
                    newWords = listOf(
                        Word("w213_1", "金牌", "jīnpái", "medali emas", "Kosakata", "她在游泳决赛中夺得了金牌", "Tā zài yóuyǒng juésài zhōng duódé le jīnpái", "Dia meraih medali emas di final renang."),
                        Word("w213_2", "银牌", "yínpái", "medali perak", "Kosakata", "我们队在接力赛中赢得了一枚铜牌", "Wǒmen duì zài jiēlìsài zhōng yíngdé le yì méi tóngpái", "Tim kami memenangkan sebutir medali perunggu di lomba estafet."),
                        Word("w213_3", "铜牌", "tóngpái", "medali perunggu", "Kosakata", "我们队在接力赛中赢得了一枚铜牌", "Wǒmen duì zài jiēlìsài zhōng yíngdé le yì méi tóngpái", "Tim kami memenangkan sebutir medali perunggu di lomba estafet.")
                    ),
                    exercises = bab213Stage1Part1Exercises,
                    exercisesPart1 = bab213Stage1Part1Exercises,
                    exercisesPart2 = bab213Stage1Part2Exercises
                ),
                Lesson(
                    id = "u213_l2",
                    title = "Medali, Juara Tiga & Senam",
                    subtitle = "Kosakata 奖牌, 季军, 体操",
                    grammarNote = "Latihan percakapan sehari-hari untuk 奖牌, 季军, 体操.",
                    newWords = listOf(
                        Word("w213_4", "奖牌", "jiǎngpái", "medali", "Kosakata", "领奖台上运动员自豪地举起奖牌", "Lǐngjiǎngtái shàng yùndòngyuán zìháo de jǔ qǐ jiǎngpái", "Di podium atlet dengan bangga mengangkat medali."),
                        Word("w213_5", "季军", "jìjūn", "juara ketiga", "Kosakata", "妹妹从五岁开始就练习艺术体操", "Mèimei cóng wǔ suì kāishǐ jiù liànxí yìshù tǐcāo", "Adik perempuan mulai berlatih senam ritmik sejak usia lima tahun."),
                        Word("w213_6", "体操", "tǐcāo", "senam (olahraga)", "Kosakata", "妹妹从五岁开始就练习艺术体操", "Mèimei cóng wǔ suì kāishǐ jiù liànxí yìshù tǐcāo", "Adik perempuan mulai berlatih senam ritmik sejak usia lima tahun.")
                    ),
                    exercises = bab213Stage2Part1Exercises,
                    exercisesPart1 = bab213Stage2Part1Exercises,
                    exercisesPart2 = bab213Stage2Part2Exercises
                ),
                Lesson(
                    id = "u213_l3",
                    title = "Turnamen, Kompetisi & Stadion",
                    subtitle = "Kosakata 赛事, 竞赛, 场馆",
                    grammarNote = "Latihan percakapan sehari-hari untuk 赛事, 竞赛, 场馆.",
                    newWords = listOf(
                        Word("w213_7", "赛事", "sàishì", "turnamen / ajang pertandingan", "Kosakata", "今年夏天有许多精彩的国际体育赛事", "Jīnnián xiàtiān yǒu xǔduō jīngcǎi de guójì tǐyù sàishì", "Musim panas ini ada banyak turnamen olahraga internasional seru."),
                        Word("w213_8", "竞赛", "jìngsài", "kompetisi / lomba", "Kosakata", "这座现代化体育场馆能容纳三万观众", "Zhè zuò xiàndàihuà tǐyù chǎngguǎn néng róngnà sānwàn guānzhòng", "Stadion modern ini mampu menampung tiga puluh ribu penonton."),
                        Word("w213_9", "场馆", "chǎngguǎn", "stadion / gedung olahraga", "Kosakata", "这座现代化体育场馆能容纳三万观众", "Zhè zuò xiàndàihuà tǐyù chǎngguǎn néng róngnà sānwàn guānzhòng", "Stadion modern ini mampu menampung tiga puluh ribu penonton.")
                    ),
                    exercises = bab213Stage3Part1Exercises,
                    exercisesPart1 = bab213Stage3Part1Exercises,
                    exercisesPart2 = bab213Stage3Part2Exercises
                ),
                Lesson(
                    id = "u213_l4",
                    title = "Strategi, Tampil & Suasana / Acara",
                    subtitle = "Kosakata 策略, 出场, 场合",
                    grammarNote = "Latihan percakapan sehari-hari untuk 策略, 出场, 场合.",
                    newWords = listOf(
                        Word("w213_10", "策略", "cèlüè", "strategi / taktik", "Kosakata", "教练在中场休息时调整了比赛策略", "Jiàoliàn zài zhōngchǎng xiūxi shí tiáozhěng le bǐsài cèlüè", "Pelatih menyesuaikan strategi pertandingan saat jeda babak."),
                        Word("w213_11", "出场", "chūchǎng", "tampil / masuk arena", "Kosakata", "参加正式场合最好穿比较得体的服装", "Cānjiā zhèngshì chǎnghé zuìhǎo chuān bǐjiào détǐ de fúzhuāng", "Menghadiri acara resmi sebaiknya memakai busana yang rapi."),
                        Word("w213_12", "场合", "chǎnghé", "kesempatan / acara / situasi", "Kosakata", "参加正式场合最好穿比较得体的服装", "Cānjiā zhèngshì chǎnghé zuìhǎo chuān bǐjiào détǐ de fúzhuāng", "Menghadiri acara resmi sebaiknya memakai busana yang rapi.")
                    ),
                    exercises = bab213Stage4Part1Exercises,
                    exercisesPart1 = bab213Stage4Part1Exercises,
                    exercisesPart2 = bab213Stage4Part2Exercises
                ),
                Lesson(
                    id = "u213_l5",
                    title = "Undian, Menang Undian & Memuji",
                    subtitle = "Kosakata 抽奖, 中奖, 夸奖",
                    grammarNote = "Latihan percakapan sehari-hari untuk 抽奖, 中奖, 夸奖.",
                    newWords = listOf(
                        Word("w213_13", "抽奖", "chōujiǎng", "undian berhadiah", "Kosakata", "公司年会上最激动人心的就是抽奖环节", "Gōngsī niánhuì shàng zuì jīdòngrénxīn de jiùshì chōujiǎng huánjié", "Di acara tahunan kantor sesi paling seru adalah undian berhadiah."),
                        Word("w213_14", "中奖", "zhòngjiǎng", "menang undian", "Kosakata", "受到老师的夸奖小明开心得笑起来", "Shòudào lǎoshī de kuājiǎng Xiǎomíng kāixīn de xiào qǐlái", "Mendapat pujian guru Xiao Ming tersenyum gembira."),
                        Word("w213_15", "夸奖", "kuājiǎng", "memuji", "Kosakata", "受到老师的夸奖小明开心得笑起来", "Shòudào lǎoshī de kuājiǎng Xiǎomíng kāixīn de xiào qǐlái", "Mendapat pujian guru Xiao Ming tersenyum gembira.")
                    ),
                    exercises = bab213Stage5Part1Exercises,
                    exercisesPart1 = bab213Stage5Part1Exercises,
                    exercisesPart2 = bab213Stage5Part2Exercises
                ),
                Lesson(
                    id = "u213_l6",
                    title = "Rekaman Video, Merekam & Bertenaga",
                    subtitle = "Kosakata 录像, 录制, 有劲",
                    grammarNote = "Latihan percakapan sehari-hari untuk 录像, 录制, 有劲.",
                    newWords = listOf(
                        Word("w213_16", "录像", "lùxiàng", "rekaman video", "Kosakata", "比赛结束后队员们一起回看比赛录像", "Bǐsài jiéshù hòu duìyuán men yìqǐ huíkàn bǐsài lùxiàng", "Setelah pertandingan para pemain bersama menonton ulang rekaman video."),
                        Word("w213_17", "录制", "lùzhì", "merekam (audio/video)", "Kosakata", "吃饱饭之后浑身有劲干活都快多了", "Chī bǎo fàn zhīhòu húnshēn yǒujìn gànhuó dōu kuài duō le", "Setelah makan kenyang seluruh badan bertenaga, bekerja pun jauh lebih cepat."),
                        Word("w213_18", "有劲", "yǒujìn", "bertenaga / seru / bersemangat", "Kosakata", "吃饱饭之后浑身有劲干活都快多了", "Chī bǎo fàn zhīhòu húnshēn yǒujìn gànhuó dōu kuài duō le", "Setelah makan kenyang seluruh badan bertenaga, bekerja pun jauh lebih cepat.")
                    ),
                    exercises = bab213Stage6Part1Exercises,
                    exercisesPart1 = bab213Stage6Part1Exercises,
                    exercisesPart2 = bab213Stage6Part2Exercises
                ),
                Lesson(
                    id = "u213_l7",
                    title = "Pelangi & Tanjakan / Lereng",
                    subtitle = "Kosakata 彩虹, 坡",
                    grammarNote = "Latihan percakapan sehari-hari untuk 彩虹, 坡.",
                    newWords = listOf(
                        Word("w213_19", "彩虹", "cǎihóng", "pelangi", "Kosakata", "大雨过后天边出现了一道美丽的彩虹", "Dàyǔ guòhòu tiānbiān chūxiàn le yí dào měilì de cǎihóng", "Setelah hujan deras muncul pelangi indah di cakrawala."),
                        Word("w213_20", "坡", "pō", "lereng / tanjakan", "Kosakata", "不经历风雨怎么见彩虹", "Bù jīnglì fēngyǔ zěnme jiàn cǎihóng", "Tanpa melewati hujan badai bagaimana bisa melihat pelangi.")
                    ),
                    exercises = bab213Stage7Part1Exercises,
                    exercisesPart1 = bab213Stage7Part1Exercises,
                    exercisesPart2 = bab213Stage7Part2Exercises
                )
            )
        ),
        // BAB 214: Estetika Diri, Busana, Perhiasan & Kerapian
        UnitCourse(
            id = "unit_214",
            unitNumber = 214,
            title = "Estetika Diri, Busana, Perhiasan & Kerapian",
            subtitle = "Perhiasan, kosmetik, busana elegan, dan kerapian diri tingkat HSK 6",
            bannerTitle = "Estetika & Busana",
            emoji = "💎",
            level = "Level 214 (HSK 6)",
            story = stories.getOrElse(213) { stories.first() },
            nodes = listOf(
                PathNode("u214_n1", "Berdandan, Indah & Halus / Elegan", Color(0xFFDB2777), NodeIconType.CAP, isCompleted = false, lessonId = "u214_l1"),
                PathNode("u214_n2", "Mutiara, Perhiasan & Jaket Bulu Angsa", Color(0xFFDB2777), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u214_l2"),
                PathNode("u214_n3", "Senyuman, Tepat & Kecenderungan", Color(0xFFDB2777), NodeIconType.CAP, isCompleted = false, lessonId = "u214_l3"),
                PathNode("u214_n4", "Tunduk, Mematuhi & Mengonsumsi Obat", Color(0xFFDB2777), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u214_l4"),
                PathNode("u214_n5", "Utama, Wajib & Merevisi", Color(0xFFDB2777), NodeIconType.CAP, isCompleted = false, lessonId = "u214_l5"),
                PathNode("u214_n6", "Melarikan Diri, Kabur & Stopkontak", Color(0xFFDB2777), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u214_l6"),
                PathNode("u214_n7", "Amerika Utara & Amerika Selatan", Color(0xFFDB2777), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u214_l7"),
                PathNode("u214_n8", "Kuis Cerita Bab 214", Color(0xFFDB2777), NodeIconType.BOOK, isCompleted = false, lessonId = "u214_l1"),
                PathNode("u214_n9", "Review & Checkpoint Bab 214", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u214_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u214_l1",
                    title = "Berdandan, Indah & Halus / Elegan",
                    subtitle = "Kosakata 化妆, 精美, 精致",
                    grammarNote = "Latihan percakapan sehari-hari untuk 化妆, 精美, 精致.",
                    newWords = listOf(
                        Word("w214_1", "化妆", "huàzhuāng", "berdandan / merias wajah", "Kosakata", "姐姐出门参加婚礼前化了淡妆化妆", "Jiějie chūmén cānjiā hūnlǐ qián huàle dànzhuāng huàzhuāng", "Kakak merias wajah tipis sebelum berangkat ke pesta pernikahan."),
                        Word("w214_2", "精美", "jīngměi", "indah sekali / elok", "Kosakata", "这家甜品店的小蛋糕做得特别精致", "Zhèjiā tiánpǐndiàn de xiǎo dàngāo zuò de tèbié jīngzhì", "Kue kecil di toko dessert ini dibuat sangat halus dan cantik."),
                        Word("w214_3", "精致", "jīngzhì", "halus / detail rapi / elegan", "Kosakata", "这家甜品店的小蛋糕做得特别精致", "Zhèjiā tiánpǐndiàn de xiǎo dàngāo zuò de tèbié jīngzhì", "Kue kecil di toko dessert ini dibuat sangat halus dan cantik.")
                    ),
                    exercises = bab214Stage1Part1Exercises,
                    exercisesPart1 = bab214Stage1Part1Exercises,
                    exercisesPart2 = bab214Stage1Part2Exercises
                ),
                Lesson(
                    id = "u214_l2",
                    title = "Mutiara, Perhiasan & Jaket Bulu Angsa",
                    subtitle = "Kosakata 珍珠, 珠宝, 羽绒服",
                    grammarNote = "Latihan percakapan sehari-hari untuk 珍珠, 珠宝, 羽绒服.",
                    newWords = listOf(
                        Word("w214_4", "珍珠", "zhēnzhū", "mutiara", "Kosakata", "妈妈戴上这条珍珠项链显得很优雅", "Māma dài shàng zhè tiáo zhēnzhū xiàngliàn xiǎnde hěn yōuyǎ", "Ibu memakai kalung mutiara ini tampak sangat anggun."),
                        Word("w214_5", "珠宝", "zhūbǎo", "perhiasan / permata", "Kosakata", "下雪了穿上厚羽绒服才不会冷", "Xiàxuě le chuān shàng hòu yǔróngfú cái búhuì lěng", "Salju turun, pakai jaket bulu angsa tebal baru tidak kedinginan."),
                        Word("w214_6", "羽绒服", "yǔróngfú", "jaket bulu angsa (musim dingin)", "Kosakata", "下雪了穿上厚羽绒服才不会冷", "Xiàxuě le chuān shàng hòu yǔróngfú cái búhuì lěng", "Salju turun, pakai jaket bulu angsa tebal baru tidak kedinginan.")
                    ),
                    exercises = bab214Stage2Part1Exercises,
                    exercisesPart1 = bab214Stage2Part1Exercises,
                    exercisesPart2 = bab214Stage2Part2Exercises
                ),
                Lesson(
                    id = "u214_l3",
                    title = "Senyuman, Tepat & Kecenderungan",
                    subtitle = "Kosakata 笑容, 恰当, 倾向",
                    grammarNote = "Latihan percakapan sehari-hari untuk 笑容, 恰当, 倾向.",
                    newWords = listOf(
                        Word("w214_7", "笑容", "xiàoróng", "senyuman", "Kosakata", "她脸上总是挂着温暖的笑容", "Tā liǎnshàng zǒngshì guàzhe wēnnuǎn de xiàoróng", "Di wajahnya selalu tersungging senyuman hangat."),
                        Word("w214_8", "恰当", "qiàdàng", "tepat / pas / sesuai", "Kosakata", "相比坐飞机我更倾向于坐高铁", "Xiāngbǐ zuò fēijī wǒ gèng qīngxiàng yú zuò gāotiě", "Dibanding naik pesawat saya lebih cenderung naik kereta cepat."),
                        Word("w214_9", "倾向", "qīngxiàng", "cenderung / kecenderungan", "Kosakata", "相比坐飞机我更倾向于坐高铁", "Xiāngbǐ zuò fēijī wǒ gèng qīngxiàng yú zuò gāotiě", "Dibanding naik pesawat saya lebih cenderung naik kereta cepat.")
                    ),
                    exercises = bab214Stage3Part1Exercises,
                    exercisesPart1 = bab214Stage3Part1Exercises,
                    exercisesPart2 = bab214Stage3Part2Exercises
                ),
                Lesson(
                    id = "u214_l4",
                    title = "Tunduk, Mematuhi & Mengonsumsi Obat",
                    subtitle = "Kosakata 服, 服从, 服用",
                    grammarNote = "Latihan percakapan sehari-hari untuk 服, 服从, 服用.",
                    newWords = listOf(
                        Word("w214_10", "服", "fú", "kagum / tunduk / minum obat", "Kosakata", "他下棋技术高超我真服了他", "Tā xiàqí jìshù gāochāo wǒ zhēn fú le tā", "Keahlian caturnya luar biasa, saya sungguh salut padanya."),
                        Word("w214_11", "服从", "fúcóng", "mematuhi / menaati", "Kosakata", "这种感冒药请在饭后用温水服用", "Zhèzhǒng gǎnmàoyào qǐng zài fàn hòu yòng wēnshuǐ fúyòng", "Obat flu ini harap diminum dengan air hangat setelah makan."),
                        Word("w214_12", "服用", "fúyòng", "meminum / mengonsumsi (obat)", "Kosakata", "这种感冒药请在饭后用温水服用", "Zhèzhǒng gǎnmàoyào qǐng zài fàn hòu yòng wēnshuǐ fúyòng", "Obat flu ini harap diminum dengan air hangat setelah makan.")
                    ),
                    exercises = bab214Stage4Part1Exercises,
                    exercisesPart1 = bab214Stage4Part1Exercises,
                    exercisesPart2 = bab214Stage4Part2Exercises
                ),
                Lesson(
                    id = "u214_l5",
                    title = "Utama, Wajib & Merevisi",
                    subtitle = "Kosakata 首要, 必修, 修订",
                    grammarNote = "Latihan percakapan sehari-hari untuk 首要, 必修, 修订.",
                    newWords = listOf(
                        Word("w214_13", "首要", "shǒuyào", "utama / paling penting", "Kosakata", "外出旅行安全是首要考虑的因素", "Wàichū lǚxíng ānquán shì shǒuyào kǎolǜ de yīnsù", "Bepergian wisata, keselamatan adalah faktor utama."),
                        Word("w214_14", "必修", "bìxiū", "wajib (mata kuliah)", "Kosakata", "编辑团队正在修订这本词典的新版", "Biānjí tuánduì zhèngzài xiūdìng zhè běn cídiǎn de xīnbǎn", "Tim editor sedang merevisi edisi baru kamus ini."),
                        Word("w214_15", "修订", "xiūdìng", "merevisi / menyempurnakan", "Kosakata", "编辑团队正在修订这本词典的新版", "Biānjí tuánduì zhèngzài xiūdìng zhè běn cídiǎn de xīnbǎn", "Tim editor sedang merevisi edisi baru kamus ini.")
                    ),
                    exercises = bab214Stage5Part1Exercises,
                    exercisesPart1 = bab214Stage5Part1Exercises,
                    exercisesPart2 = bab214Stage5Part2Exercises
                ),
                Lesson(
                    id = "u214_l6",
                    title = "Melarikan Diri, Kabur & Stopkontak",
                    subtitle = "Kosakata 逃, 逃跑, 插座",
                    grammarNote = "Latihan percakapan sehari-hari untuk 逃, 逃跑, 插座.",
                    newWords = listOf(
                        Word("w214_16", "逃", "táo", "melarikan diri / menghindari", "Kosakata", "遇到困难不能逃要勇敢面对", "Yùdào kùnnan bùnéng táo yào yǒnggǎn miànduì", "Menghadapi kesulitan tidak boleh lari, harus berani hadapi."),
                        Word("w214_17", "逃跑", "táopǎo", "kabur / melarikan diri", "Kosakata", "床头旁边有一个可以充电的插座", "Chuángtóu pángbiān yǒu yí gè kěyǐ chōngdiàn de chāzuò", "Di samping kepala tempat tidur ada stopkontak untuk mengisi daya."),
                        Word("w214_18", "插座", "chāzuò", "stopkontak / colokan listrik", "Kosakata", "床头旁边有一个可以充电的插座", "Chuángtóu pángbiān yǒu yí gè kěyǐ chōngdiàn de chāzuò", "Di samping kepala tempat tidur ada stopkontak untuk mengisi daya.")
                    ),
                    exercises = bab214Stage6Part1Exercises,
                    exercisesPart1 = bab214Stage6Part1Exercises,
                    exercisesPart2 = bab214Stage6Part2Exercises
                ),
                Lesson(
                    id = "u214_l7",
                    title = "Amerika Utara & Amerika Selatan",
                    subtitle = "Kosakata 北美洲, 南美洲",
                    grammarNote = "Latihan percakapan sehari-hari untuk 北美洲, 南美洲.",
                    newWords = listOf(
                        Word("w214_19", "北美洲", "Běiměizhōu", "Amerika Utara", "Kosakata", "加拿大和美国都位于北美洲", "Jiānádà hé Měiguó dōu wèiyú Běiměizhōu", "Kanada dan Amerika Serikat keduanya terletak di Amerika Utara."),
                        Word("w214_20", "南美洲", "Nánměizhōu", "Amerika Selatan", "Kosakata", "他计划明年去北美洲参观国家公园", "Tā jìhuà míngnián qù Běiměizhōu cānguān guójiā gōngyuán", "Dia berencana tahun depan ke Amerika Utara mengunjungi taman nasional.")
                    ),
                    exercises = bab214Stage7Part1Exercises,
                    exercisesPart1 = bab214Stage7Part1Exercises,
                    exercisesPart2 = bab214Stage7Part2Exercises
                )
            )
        ),
        // BAB 215: Ketahanan Fisik, Kelelahan & Adaptasi Tubuh
        UnitCourse(
            id = "unit_215",
            unitNumber = 215,
            title = "Ketahanan Fisik, Kelelahan & Adaptasi Tubuh",
            subtitle = "Stamina, kelelahan, daya tahan, kenyamanan tubuh, dan adaptasi fisik tingkat HSK 6",
            bannerTitle = "Stamina & Adaptasi",
            emoji = "💪",
            level = "Level 215 (HSK 6)",
            story = stories.getOrElse(214) { stories.first() },
            nodes = listOf(
                PathNode("u215_n1", "Lelah, Tidak Nyaman & Menahan", Color(0xFF2563EB), NodeIconType.CAP, isCompleted = false, lessonId = "u215_l1"),
                PathNode("u215_n2", "Rajin, Tenaga Kerja & Kokoh / Kuat", Color(0xFF2563EB), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u215_l2"),
                PathNode("u215_n3", "Cocok, Sesuai & Bersatu", Color(0xFF2563EB), NodeIconType.CAP, isCompleted = false, lessonId = "u215_l3"),
                PathNode("u215_n4", "Lahir, Mengadaptasi & Akhir Cerita", Color(0xFF2563EB), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u215_l4"),
                PathNode("u215_n5", "Tidak Sabar, Menderita & Menggoda", Color(0xFF2563EB), NodeIconType.CAP, isCompleted = false, lessonId = "u215_l5"),
                PathNode("u215_n6", "Berbuah, Benda & Usus", Color(0xFF2563EB), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u215_l6"),
                PathNode("u215_n7", "Menikahi (Istri) & Senapan", Color(0xFF2563EB), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u215_l7"),
                PathNode("u215_n8", "Kuis Cerita Bab 215", Color(0xFF2563EB), NodeIconType.BOOK, isCompleted = false, lessonId = "u215_l1"),
                PathNode("u215_n9", "Review & Checkpoint Bab 215", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u215_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u215_l1",
                    title = "Lelah, Tidak Nyaman & Menahan",
                    subtitle = "Kosakata 疲劳, 不适, 忍受",
                    grammarNote = "Latihan percakapan sehari-hari untuk 疲劳, 不适, 忍受.",
                    newWords = listOf(
                        Word("w215_1", "疲劳", "píláo", "lelah / keletihan", "Kosakata", "长途开车切忌疲劳驾驶一定要休息", "Chángtú kāichē qièjì píláo jiàshǐ yídìng yào xiūxi", "Menyetir jarak jauh pantang mengemudi lelah, wajib istirahat."),
                        Word("w215_2", "不适", "búshì", "tidak nyaman (badan)", "Kosakata", "夏夜屋里太闷热真是让人难以忍受", "Xiàyè wūlǐ tài mēnrè zhēnshì ràngrén nányǐ rěnshòu", "Malam musim panas di dalam ruangan terlalu pengap sungguh sulit ditahan."),
                        Word("w215_3", "忍受", "rěnshòu", "menahan / menanggung", "Kosakata", "夏夜屋里太闷热真是让人难以忍受", "Xiàyè wūlǐ tài mēnrè zhēnshì ràngrén nányǐ rěnshòu", "Malam musim panas di dalam ruangan terlalu pengap sungguh sulit ditahan.")
                    ),
                    exercises = bab215Stage1Part1Exercises,
                    exercisesPart1 = bab215Stage1Part1Exercises,
                    exercisesPart2 = bab215Stage1Part2Exercises
                ),
                Lesson(
                    id = "u215_l2",
                    title = "Rajin, Tenaga Kerja & Kokoh / Kuat",
                    subtitle = "Kosakata 勤劳, 劳动力, 结实",
                    grammarNote = "Latihan percakapan sehari-hari untuk 勤劳, 劳动力, 结实.",
                    newWords = listOf(
                        Word("w215_4", "勤劳", "qínláo", "rajin / pekerja keras", "Kosakata", "爷爷奶奶一辈子都非常勤劳节俭", "Yéye nǎinai yíbèizi dōu fēicháng qínláo jiéjiǎn", "Kakek nenek seumur hidup sangat rajin dan hemat."),
                        Word("w215_5", "劳动力", "láodònglì", "tenaga kerja", "Kosakata", "这把实木椅子做工非常结实耐用", "Zhè bǎ shímù yǐzi zuògōng fēicháng jiēshi nàiyòng", "Kursi kayu solid ini buatannya sangat kokoh dan awet."),
                        Word("w215_6", "结实", "jiēshi", "kuat / kekar / kokoh", "Kosakata", "这把实木椅子做工非常结实耐用", "Zhè bǎ shímù yǐzi zuògōng fēicháng jiēshi nàiyòng", "Kursi kayu solid ini buatannya sangat kokoh dan awet.")
                    ),
                    exercises = bab215Stage2Part1Exercises,
                    exercisesPart1 = bab215Stage2Part1Exercises,
                    exercisesPart2 = bab215Stage2Part2Exercises
                ),
                Lesson(
                    id = "u215_l3",
                    title = "Cocok, Sesuai & Bersatu",
                    subtitle = "Kosakata 适宜, 相应, 团结",
                    grammarNote = "Latihan percakapan sehari-hari untuk 适宜, 相应, 团结.",
                    newWords = listOf(
                        Word("w215_7", "适宜", "shìyí", "cocok / sesuai", "Kosakata", "昆明四季如春气候非常适宜居住", "Kūnmíng sìjì rú chūn qìhòu fēicháng shìyí jūzhù", "Kunming empat musim seperti semi, iklimnya sangat cocok dihuni."),
                        Word("w215_8", "相应", "xiāngyìng", "yang sesuai / terkait", "Kosakata", "只要大家团结一心没有克服不了的困难", "Zhǐyào dàjiā tuánjié yìxīn méiyǒu kèfú bùliǎo de kùnnan", "Asal semua bersatu padu tidak ada kesulitan yang tak bisa diatasi."),
                        Word("w215_9", "团结", "tuánjié", "bersatu / kompak", "Kosakata", "只要大家团结一心没有克服不了的困难", "Zhǐyào dàjiā tuánjié yìxīn méiyǒu kèfú bùliǎo de kùnnan", "Asal semua bersatu padu tidak ada kesulitan yang tak bisa diatasi.")
                    ),
                    exercises = bab215Stage3Part1Exercises,
                    exercisesPart1 = bab215Stage3Part1Exercises,
                    exercisesPart2 = bab215Stage3Part2Exercises
                ),
                Lesson(
                    id = "u215_l4",
                    title = "Lahir, Mengadaptasi & Akhir Cerita",
                    subtitle = "Kosakata 诞生, 改编, 结尾",
                    grammarNote = "Latihan percakapan sehari-hari untuk 诞生, 改编, 结尾.",
                    newWords = listOf(
                        Word("w215_10", "诞生", "dànshēng", "lahir / tercipta", "Kosakata", "许多伟大的发明都诞生于日常生活需求", "Xǔduō wěidà de fāmíng dōu dànshēng yú rìcháng shēnghuó xūqiú", "Banyak penemuan hebat lahir dari kebutuhan sehari-hari."),
                        Word("w215_11", "改编", "gǎibiān", "mengadaptasi (karya)", "Kosakata", "这篇文章的结尾写得非常有力", "Zhè piān wénzhāng de jiéwěi xiě de fēicháng yǒulì", "Penutup artikel ini ditulis sangat kuat."),
                        Word("w215_12", "结尾", "jiéwěi", "akhir / penutup cerita", "Kosakata", "这篇文章的结尾写得非常有力", "Zhè piān wénzhāng de jiéwěi xiě de fēicháng yǒulì", "Penutup artikel ini ditulis sangat kuat.")
                    ),
                    exercises = bab215Stage4Part1Exercises,
                    exercisesPart1 = bab215Stage4Part1Exercises,
                    exercisesPart2 = bab215Stage4Part2Exercises
                ),
                Lesson(
                    id = "u215_l5",
                    title = "Tidak Sabar, Menderita & Menggoda",
                    subtitle = "Kosakata 不耐烦, 遭受, 逗",
                    grammarNote = "Latihan percakapan sehari-hari untuk 不耐烦, 遭受, 逗.",
                    newWords = listOf(
                        Word("w215_13", "不耐烦", "búnàifán", "tidak sabaran / jengkel", "Kosakata", "排队等了半小时有几个人开始不耐烦了", "Páiduì děng le bàn xiǎoshí yǒu jǐ gè rén kāishǐ búnàifán le", "Mengantre setengah jam beberapa orang mulai tidak sabar."),
                        Word("w215_14", "遭受", "zāoshòu", "mengalami / menderita (kerugian)", "Kosakata", "爷爷拿着玩具逗得小孙子哈哈大笑", "Yéye názhe wánjù dòu de xiǎo sūnzi hāhā dàxiào", "Kakek memegang mainan menghibur cucu kecil hingga tertawa terbahak."),
                        Word("w215_15", "逗", "dòu", "menggoda / menghibur", "Kosakata", "爷爷拿着玩具逗得小孙子哈哈大笑", "Yéye názhe wánjù dòu de xiǎo sūnzi hāhā dàxiào", "Kakek memegang mainan menghibur cucu kecil hingga tertawa terbahak.")
                    ),
                    exercises = bab215Stage5Part1Exercises,
                    exercisesPart1 = bab215Stage5Part1Exercises,
                    exercisesPart2 = bab215Stage5Part2Exercises
                ),
                Lesson(
                    id = "u215_l6",
                    title = "Berbuah, Benda & Usus",
                    subtitle = "Kosakata 结, 物体, 肠",
                    grammarNote = "Latihan percakapan sehari-hari untuk 结, 物体, 肠.",
                    newWords = listOf(
                        Word("w215_16", "结", "jiē", "berbuah / menghasilkan", "Kosakata", "院子里那棵苹果树今年结了很多果子", "Yuànzi lǐ nà kē píngguǒshù jīnnián jiē le hěnduō guǒzi", "Pohon apel di halaman tahun ini berbuah sangat banyak."),
                        Word("w215_17", "物体", "wùtǐ", "benda / objek fisik", "Kosakata", "多吃膳食纤维对保护肠胃很有好处", "Duō chī shànshí xiānwéi duì bǎohù cháng wèi hěn yǒu hǎochù", "Banyak makan serat pangan sangat baik untuk menjaga usus dan lambung."),
                        Word("w215_18", "肠", "cháng", "usus / sosis", "Kosakata", "多吃膳食纤维对保护肠胃很有好处", "Duō chī shànshí xiānwéi duì bǎohù cháng wèi hěn yǒu hǎochù", "Banyak makan serat pangan sangat baik untuk menjaga usus dan lambung.")
                    ),
                    exercises = bab215Stage6Part1Exercises,
                    exercisesPart1 = bab215Stage6Part1Exercises,
                    exercisesPart2 = bab215Stage6Part2Exercises
                ),
                Lesson(
                    id = "u215_l7",
                    title = "Menikahi (Istri) & Senapan",
                    subtitle = "Kosakata 娶, 枪",
                    grammarNote = "Latihan percakapan sehari-hari untuk 娶, 枪.",
                    newWords = listOf(
                        Word("w215_19", "娶", "qǔ", "menikahi (memperistri)", "Kosakata", "表哥明年国庆节要娶他相恋五年的女友", "Biǎogē míngnián Guóqìngjié yào qǔ tā xiāngliàn wǔ nián de nǚyǒu", "Sepupu tahun depan di Hari Nasional akan menikahi kekasihnya."),
                        Word("w215_20", "枪", "qiāng", "senapan / pistol", "Kosakata", "他觉得能娶到这么善良的妻子真幸福", "Tā juéde néng qǔ dào zhème shànliáng de qīzi zhēn xìngfú", "Dia merasa sangat bahagia bisa menikahi istri yang begitu baik.")
                    ),
                    exercises = bab215Stage7Part1Exercises,
                    exercisesPart1 = bab215Stage7Part1Exercises,
                    exercisesPart2 = bab215Stage7Part2Exercises
                )
            )
        ),
        // BAB 216: Pesisir, Sungai, Pegunungan & Geologi Bumi
        UnitCourse(
            id = "unit_216",
            unitNumber = 216,
            title = "Pesisir, Sungai, Pegunungan & Geologi Bumi",
            subtitle = "Tepi pantai, padang rumput, dataran tinggi, fosil, dan geologi bumi tingkat HSK 6",
            bannerTitle = "Geologi & Pesisir",
            emoji = "🏔️",
            level = "Level 216 (HSK 6)",
            story = stories.getOrElse(215) { stories.first() },
            nodes = listOf(
                PathNode("u216_n1", "Pantai, Pesisir & Kedua Tepi", Color(0xFF0284C7), NodeIconType.CAP, isCompleted = false, lessonId = "u216_l1"),
                PathNode("u216_n2", "Padang Rumput, Dataran Tinggi & Lereng", Color(0xFF0284C7), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u216_l2"),
                PathNode("u216_n3", "Bumi, Topografi & Geologi", Color(0xFF0284C7), NodeIconType.CAP, isCompleted = false, lessonId = "u216_l3"),
                PathNode("u216_n4", "Fosil, Bentuk & Aura / Karisma", Color(0xFF0284C7), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u216_l4"),
                PathNode("u216_n5", "Semula, Dahulu & Tergesa-gesa", Color(0xFF0284C7), NodeIconType.CAP, isCompleted = false, lessonId = "u216_l5"),
                PathNode("u216_n6", "Diskusi Hangat, Mempertanyakan & Kedua Tepi", Color(0xFF0284C7), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u216_l6"),
                PathNode("u216_n7", "Dinding & Menyeberangi", Color(0xFF0284C7), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u216_l7"),
                PathNode("u216_n8", "Kuis Cerita Bab 216", Color(0xFF0284C7), NodeIconType.BOOK, isCompleted = false, lessonId = "u216_l1"),
                PathNode("u216_n9", "Review & Checkpoint Bab 216", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u216_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u216_l1",
                    title = "Pantai, Pesisir & Kedua Tepi",
                    subtitle = "Kosakata 岸, 海岸, 沿海",
                    grammarNote = "Latihan percakapan sehari-hari untuk 岸, 海岸, 沿海.",
                    newWords = listOf(
                        Word("w216_1", "岸", "àn", "tepi (sungai/laut)", "Kosakata", "傍晚我们沿着河岸慢慢散步", "Bàngwǎn wǒmen yánzhe hé àn mànmàn sànbù", "Sore hari kami berjalan santai menyusuri tepi sungai."),
                        Word("w216_2", "海岸", "hǎi’àn", "garis pantai", "Kosakata", "沿海城市的海鲜总是特别新鲜", "Yánhǎi chéngshì de hǎixiān zǒngshì tèbié xīnxiān", "Makanan laut kota pesisir selalu sangat segar."),
                        Word("w216_3", "沿海", "yánhǎi", "pesisir / sepanjang pantai", "Kosakata", "沿海城市的海鲜总是特别新鲜", "Yánhǎi chéngshì de hǎixiān zǒngshì tèbié xīnxiān", "Makanan laut kota pesisir selalu sangat segar.")
                    ),
                    exercises = bab216Stage1Part1Exercises,
                    exercisesPart1 = bab216Stage1Part1Exercises,
                    exercisesPart2 = bab216Stage1Part2Exercises
                ),
                Lesson(
                    id = "u216_l2",
                    title = "Padang Rumput, Dataran Tinggi & Lereng",
                    subtitle = "Kosakata 草原, 高原, 山坡",
                    grammarNote = "Latihan percakapan sehari-hari untuk 草原, 高原, 山坡.",
                    newWords = listOf(
                        Word("w216_4", "草原", "cǎoyuán", "padang rumput", "Kosakata", "夏天的草原上牛羊成群风景如画", "Xiàtiān de cǎoyuán shàng niúyáng chéngqún fēngjǐng rú huà", "Di padang rumput musim panas ternak bergerombol bagai lukisan."),
                        Word("w216_5", "高原", "gāoyuán", "dataran tinggi", "Kosakata", "春天的山坡上开满了粉色的桃花", "Chūntiān de shānpō shàng kāi mǎn le fěnsè de táohuā", "Di lereng gunung musim semi bermekaran bunga persik merah muda."),
                        Word("w216_6", "山坡", "shānpō", "lereng gunung", "Kosakata", "春天的山坡上开满了粉色的桃花", "Chūntiān de shānpō shàng kāi mǎn le fěnsè de táohuā", "Di lereng gunung musim semi bermekaran bunga persik merah muda.")
                    ),
                    exercises = bab216Stage2Part1Exercises,
                    exercisesPart1 = bab216Stage2Part1Exercises,
                    exercisesPart2 = bab216Stage2Part2Exercises
                ),
                Lesson(
                    id = "u216_l3",
                    title = "Bumi, Topografi & Geologi",
                    subtitle = "Kosakata 大地, 地形, 地质",
                    grammarNote = "Latihan percakapan sehari-hari untuk 大地, 地形, 地质.",
                    newWords = listOf(
                        Word("w216_7", "大地", "dàdì", "bumi / daratan luas", "Kosakata", "春雨过后温暖的阳光照耀着大地", "Chūnyǔ guòhòu wēnnuǎn de yángguāng zhàoyào zhe dàdì", "Setelah hujan musim semi matahari hangat menyinari bumi."),
                        Word("w216_8", "地形", "dìxíng", "topografi / kontur tanah", "Kosakata", "这座国家地质公园的岩石非常奇特", "Zhè zuò guójiā dìzhì gōngyuán de yánshí fēicháng qítè", "Bebatuan di taman geologi nasional ini sangat unik."),
                        Word("w216_9", "地质", "dìzhì", "geologi", "Kosakata", "这座国家地质公园的岩石非常奇特", "Zhè zuò guójiā dìzhì gōngyuán de yánshí fēicháng qítè", "Bebatuan di taman geologi nasional ini sangat unik.")
                    ),
                    exercises = bab216Stage3Part1Exercises,
                    exercisesPart1 = bab216Stage3Part1Exercises,
                    exercisesPart2 = bab216Stage3Part2Exercises
                ),
                Lesson(
                    id = "u216_l4",
                    title = "Fosil, Bentuk & Aura / Karisma",
                    subtitle = "Kosakata 化石, 形态, 气质",
                    grammarNote = "Latihan percakapan sehari-hari untuk 化石, 形态, 气质.",
                    newWords = listOf(
                        Word("w216_10", "化石", "huàshí", "fosil", "Kosakata", "自然博物馆里展出了珍贵的恐龙化石", "Zìrán bówùguǎn lǐ zhǎnchū le zhēnguì de kǒnglóng huàshí", "Museum alam memamerkan fosil dinosaurus yang berharga."),
                        Word("w216_11", "形态", "xíngtài", "bentuk / wujud", "Kosakata", "坚持读书让她拥有了优雅的气质", "Jiānchí dúshū ràng tā yōngyǒu le yōuyǎ de qìzhì", "Rutin membaca membuatnya memiliki pembawaan yang anggun."),
                        Word("w216_12", "气质", "qìzhì", "aura / pembawaan elegan", "Kosakata", "坚持读书让她拥有了优雅的气质", "Jiānchí dúshū ràng tā yōngyǒu le yōuyǎ de qìzhì", "Rutin membaca membuatnya memiliki pembawaan yang anggun.")
                    ),
                    exercises = bab216Stage4Part1Exercises,
                    exercisesPart1 = bab216Stage4Part1Exercises,
                    exercisesPart2 = bab216Stage4Part2Exercises
                ),
                Lesson(
                    id = "u216_l5",
                    title = "Semula, Dahulu & Tergesa-gesa",
                    subtitle = "Kosakata 原本, 原先, 匆匆",
                    grammarNote = "Latihan percakapan sehari-hari untuk 原本, 原先, 匆匆.",
                    newWords = listOf(
                        Word("w216_13", "原本", "yuánběn", "semula / awalnya", "Kosakata", "我们原本打算周六去爬山结果下雨了", "Wǒmen yuánběn dǎsuàn zhōuliù qù páshān jiéguǒ xiàyǔ le", "Kami semula berencana mendaki hari Sabtu ternyata hujan."),
                        Word("w216_14", "原先", "yuánxiān", "sebelumnya / dulu", "Kosakata", "他匆匆吃完早饭就赶去坐地铁了", "Tā cōngcōng chīwán zǎofàn jiù gǎnqù zuò dìtiě le", "Dia buru-buru menghabiskan sarapan lalu bergegas naik MRT."),
                        Word("w216_15", "匆匆", "cōngcōng", "tergesa-gesa / buru-buru", "Kosakata", "他匆匆吃完早饭就赶去坐地铁了", "Tā cōngcōng chīwán zǎofàn jiù gǎnqù zuò dìtiě le", "Dia buru-buru menghabiskan sarapan lalu bergegas naik MRT.")
                    ),
                    exercises = bab216Stage5Part1Exercises,
                    exercisesPart1 = bab216Stage5Part1Exercises,
                    exercisesPart2 = bab216Stage5Part2Exercises
                ),
                Lesson(
                    id = "u216_l6",
                    title = "Diskusi Hangat, Mempertanyakan & Kedua Tepi",
                    subtitle = "Kosakata 热议, 质疑, 两岸",
                    grammarNote = "Latihan percakapan sehari-hari untuk 热议, 质疑, 两岸.",
                    newWords = listOf(
                        Word("w216_16", "热议", "rèyì", "diperbincangkan hangat", "Kosakata", "这个环保新举措引起了网友们的热议", "Zhège huánbǎo xīn jǔcuò yǐnqǐ le wǎngyǒu men de rèyì", "Inisiatif ramah lingkungan baru ini memicu diskusi hangat warganet."),
                        Word("w216_17", "质疑", "zhìyí", "mempertanyakan / meragukan", "Kosakata", "夜晚灯光亮起珠江两岸景色迷人", "Yèwǎn dēngguāng liàngqǐ Zhūjiāng liǎng’àn jǐngsè mírén", "Malam hari lampu menyala, kedua tepi Sungai Mutiara mempesona."),
                        Word("w216_18", "两岸", "liǎng’àn", "kedua tepi sungai / selat", "Kosakata", "夜晚灯光亮起珠江两岸景色迷人", "Yèwǎn dēngguāng liàngqǐ Zhūjiāng liǎng’àn jǐngsè mírén", "Malam hari lampu menyala, kedua tepi Sungai Mutiara mempesona.")
                    ),
                    exercises = bab216Stage6Part1Exercises,
                    exercisesPart1 = bab216Stage6Part1Exercises,
                    exercisesPart2 = bab216Stage6Part2Exercises
                ),
                Lesson(
                    id = "u216_l7",
                    title = "Dinding & Menyeberangi",
                    subtitle = "Kosakata 墙壁, 渡",
                    grammarNote = "Latihan percakapan sehari-hari untuk 墙壁, 渡.",
                    newWords = listOf(
                        Word("w216_19", "墙壁", "qiángbì", "dinding / tembok", "Kosakata", "客厅白色的墙壁上挂着一幅风景画", "Kètīng báisè de qiángbì shàng guàzhe yì fú fēngjǐnghuà", "Di dinding putih ruang tamu tergantung sebuah lukisan pemandangan."),
                        Word("w216_20", "渡", "dù", "menyeberangi (sungai) / melewati", "Kosakata", "大家互相帮助一定能渡过难关", "Dàjiā hùxiāng bāngzhù yídìng néng dù guò nánguān", "Saling membantu pasti kita bisa melewati masa sulit.")
                    ),
                    exercises = bab216Stage7Part1Exercises,
                    exercisesPart1 = bab216Stage7Part1Exercises,
                    exercisesPart2 = bab216Stage7Part2Exercises
                )
            )
        ),
        // BAB 217: Atmosfer, Iklim Global, Badai & Fenomena Alam
        UnitCourse(
            id = "unit_217",
            unitNumber = 217,
            title = "Atmosfer, Iklim Global, Badai & Fenomena Alam",
            subtitle = "Guntur, petir, hujan lokal, kekeringan, oksigen, dan fenomena alam tingkat HSK 6",
            bannerTitle = "Iklim & Atmosfer",
            emoji = "⛈️",
            level = "Level 217 (HSK 6)",
            story = stories.getOrElse(216) { stories.first() },
            nodes = listOf(
                PathNode("u217_n1", "Guntur, Petir & Hujan Lokal", Color(0xFF4F46E5), NodeIconType.CAP, isCompleted = false, lessonId = "u217_l1"),
                PathNode("u217_n2", "Guntur, Badai & Kekeringan", Color(0xFF4F46E5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u217_l2"),
                PathNode("u217_n3", "Bencana Kekeringan, Oksigen & Gas Alam", Color(0xFF4F46E5), NodeIconType.CAP, isCompleted = false, lessonId = "u217_l3"),
                PathNode("u217_n4", "Suasana, Atmosfer & Terpapar", Color(0xFF4F46E5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u217_l4"),
                PathNode("u217_n5", "Menampakkan, Embun & Merendam / Menyeduh", Color(0xFF4F46E5), NodeIconType.CAP, isCompleted = false, lessonId = "u217_l5"),
                PathNode("u217_n6", "Penanak Nasi, Catur Tiongkok & Bibi", Color(0xFF4F46E5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u217_l6"),
                PathNode("u217_n7", "Mencuri & Membunuh / Mengurangi", Color(0xFF4F46E5), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u217_l7"),
                PathNode("u217_n8", "Kuis Cerita Bab 217", Color(0xFF4F46E5), NodeIconType.BOOK, isCompleted = false, lessonId = "u217_l1"),
                PathNode("u217_n9", "Review & Checkpoint Bab 217", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u217_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u217_l1",
                    title = "Guntur, Petir & Hujan Lokal",
                    subtitle = "Kosakata 打雷, 闪电, 阵雨",
                    grammarNote = "Latihan percakapan sehari-hari untuk 打雷, 闪电, 阵雨.",
                    newWords = listOf(
                        Word("w217_1", "打雷", "dǎléi", "berguntur / petir menggelegar", "Kosakata", "外面开始打雷了快把窗户关好", "Wàimiàn kāishǐ dǎléi le kuài bǎ chuānghu guān hǎo", "Di luar mulai berguntur, cepat tutup jendela rapat-rapat."),
                        Word("w217_2", "闪电", "shǎndiàn", "kilat / petir", "Kosakata", "天气预报说今天下午局部有阵雨", "Tiānqì yùbào shuō jīntiān xiàwǔ júbù yǒu zhènyǔ", "Prakiraan cuaca bilang sore ini sebagian wilayah hujan singkat."),
                        Word("w217_3", "阵雨", "zhènyǔ", "hujan lokal / hujan singkat", "Kosakata", "天气预报说今天下午局部有阵雨", "Tiānqì yùbào shuō jīntiān xiàwǔ júbù yǒu zhènyǔ", "Prakiraan cuaca bilang sore ini sebagian wilayah hujan singkat.")
                    ),
                    exercises = bab217Stage1Part1Exercises,
                    exercisesPart1 = bab217Stage1Part1Exercises,
                    exercisesPart2 = bab217Stage1Part2Exercises
                ),
                Lesson(
                    id = "u217_l2",
                    title = "Guntur, Badai & Kekeringan",
                    subtitle = "Kosakata 雷, 风雨, 干旱",
                    grammarNote = "Latihan percakapan sehari-hari untuk 雷, 风雨, 干旱.",
                    newWords = listOf(
                        Word("w217_4", "雷", "léi", "guntur / petir", "Kosakata", "刚才那声响雷吓了小猫一跳", "Gāngcái nà shēng xiǎng léi xià le xiǎomāo yí tiào", "Suara guntur keras barusan mengejutkan anak kucing."),
                        Word("w217_5", "风雨", "fēngyǔ", "angin dan hujan / cobaan", "Kosakata", "这片地区气候干旱年降水量很少", "Zhè piàn dìqū qìhòu gānhàn nián jiàngshuǐliàng hěnshǎo", "Wilayah ini iklimnya kering, curah hujan tahunan sangat sedikit."),
                        Word("w217_6", "干旱", "gānhàn", "kering / kemarau", "Kosakata", "这片地区气候干旱年降水量很少", "Zhè piàn dìqū qìhòu gānhàn nián jiàngshuǐliàng hěnshǎo", "Wilayah ini iklimnya kering, curah hujan tahunan sangat sedikit.")
                    ),
                    exercises = bab217Stage2Part1Exercises,
                    exercisesPart1 = bab217Stage2Part1Exercises,
                    exercisesPart2 = bab217Stage2Part2Exercises
                ),
                Lesson(
                    id = "u217_l3",
                    title = "Bencana Kekeringan, Oksigen & Gas Alam",
                    subtitle = "Kosakata 旱灾, 氧气, 天然气",
                    grammarNote = "Latihan percakapan sehari-hari untuk 旱灾, 氧气, 天然气.",
                    newWords = listOf(
                        Word("w217_7", "旱灾", "hànzāi", "bencana kekeringan", "Kosakata", "修建水库可以有效缓解旱灾影响", "Xiūjiàn shuǐkù kěyǐ yǒuxiào huǎnjiě hànzāi yǐngxiǎng", "Membangun waduk efektif meredakan dampak bencana kekeringan."),
                        Word("w217_8", "氧气", "yǎngqì", "oksigen", "Kosakata", "现在厨房做饭大多使用清洁的天然气", "Xiànzài chúfáng zuòfàn dàduō shǐyòng qīngjié de tiānránqì", "Sekarang memasak di dapur umumnya memakai gas alam yang bersih."),
                        Word("w217_9", "天然气", "tiānránqì", "gas alam", "Kosakata", "现在厨房做饭大多使用清洁的天然气", "Xiànzài chúfáng zuòfàn dàduō shǐyòng qīngjié de tiānránqì", "Sekarang memasak di dapur umumnya memakai gas alam yang bersih.")
                    ),
                    exercises = bab217Stage3Part1Exercises,
                    exercisesPart1 = bab217Stage3Part1Exercises,
                    exercisesPart2 = bab217Stage3Part2Exercises
                ),
                Lesson(
                    id = "u217_l4",
                    title = "Suasana, Atmosfer & Terpapar",
                    subtitle = "Kosakata 氛围, 气氛, 暴露",
                    grammarNote = "Latihan percakapan sehari-hari untuk 氛围, 气氛, 暴露.",
                    newWords = listOf(
                        Word("w217_10", "氛围", "fēnwéi", "suasana / atmosfer", "Kosakata", "这家咖啡馆的阅读氛围非常安静舒适", "Zhèjiā kāfēiguǎn de yuèdú fēnwéi fēicháng ānjìng shūshì", "Suasana membaca di kafe ini sangat tenang dan nyaman."),
                        Word("w217_11", "气氛", "qìfēn", "suasana (acara/ruangan)", "Kosakata", "这次测试及时暴露了软件的几处漏洞", "Zhècì cèshì jíshí bàolù le ruǎnjiàn de jǐ chù lòudòng", "Pengujian ini tepat waktu mengungkap beberapa celah perangkat lunak."),
                        Word("w217_12", "暴露", "bàolù", "terpapar / terbongkar", "Kosakata", "这次测试及时暴露了软件的几处漏洞", "Zhècì cèshì jíshí bàolù le ruǎnjiàn de jǐ chù lòudòng", "Pengujian ini tepat waktu mengungkap beberapa celah perangkat lunak.")
                    ),
                    exercises = bab217Stage4Part1Exercises,
                    exercisesPart1 = bab217Stage4Part1Exercises,
                    exercisesPart2 = bab217Stage4Part2Exercises
                ),
                Lesson(
                    id = "u217_l5",
                    title = "Menampakkan, Embun & Merendam / Menyeduh",
                    subtitle = "Kosakata 露, 露, 泡",
                    grammarNote = "Latihan percakapan sehari-hari untuk 露, 露, 泡.",
                    newWords = listOf(
                        Word("w217_13", "露", "lòu", "terlihat / menampakkan", "Kosakata", "听说放假他脸上露出了开心的笑容", "Tīngshuō fàngjià tā liǎnshàng lòu chū le kāixīn de xiàoróng", "Mendengar libur wajahnya menampakkan senyum gembira."),
                        Word("w217_14", "露", "lù", "embun / menampakkan (formal)", "Kosakata", "请坐一下我去给您泡一壶绿茶", "Qǐng zuò yíxià wǒ qù gěi nín pào yì hú lǜchá", "Silakan duduk sebentar saya seduhkan seteko teh hijau."),
                        Word("w217_15", "泡", "pào", "menyeduh / merendam", "Kosakata", "请坐一下我去给您泡一壶绿茶", "Qǐng zuò yíxià wǒ qù gěi nín pào yì hú lǜchá", "Silakan duduk sebentar saya seduhkan seteko teh hijau.")
                    ),
                    exercises = bab217Stage5Part1Exercises,
                    exercisesPart1 = bab217Stage5Part1Exercises,
                    exercisesPart2 = bab217Stage5Part2Exercises
                ),
                Lesson(
                    id = "u217_l6",
                    title = "Penanak Nasi, Catur Tiongkok & Bibi",
                    subtitle = "Kosakata 电饭锅, 象棋, 姑姑",
                    grammarNote = "Latihan percakapan sehari-hari untuk 电饭锅, 象棋, 姑姑.",
                    newWords = listOf(
                        Word("w217_16", "电饭锅", "diànfànguō", "penanak nasi listrik (rice cooker)", "Kosakata", "米已经淘好放进电饭锅里开始煮了", "Mǐ yǐjīng táohǎo fàngjìn diànfànguō lǐ kāishǐ zhǔ le", "Beras sudah dicuci dan dimasukkan ke rice cooker untuk dimasak."),
                        Word("w217_17", "象棋", "xiàngqí", "catur Tiongkok (Xiangqi)", "Kosakata", "周末姑姑来我们家做客带了很多水果", "Zhōumò gūgu lái wǒmen jiā zuòkè dài le hěnduō shuǐguǒ", "Akhir pekan bibi berkunjung ke rumah kami membawa banyak buah."),
                        Word("w217_18", "姑姑", "gūgu", "bibi (saudari ayah)", "Kosakata", "周末姑姑来我们家做客带了很多水果", "Zhōumò gūgu lái wǒmen jiā zuòkè dài le hěnduō shuǐguǒ", "Akhir pekan bibi berkunjung ke rumah kami membawa banyak buah.")
                    ),
                    exercises = bab217Stage6Part1Exercises,
                    exercisesPart1 = bab217Stage6Part1Exercises,
                    exercisesPart2 = bab217Stage6Part2Exercises
                ),
                Lesson(
                    id = "u217_l7",
                    title = "Mencuri & Membunuh / Mengurangi",
                    subtitle = "Kosakata 偷, 杀",
                    grammarNote = "Latihan percakapan sehari-hari untuk 偷, 杀.",
                    newWords = listOf(
                        Word("w217_19", "偷", "tōu", "mencuri / diam-diam", "Kosakata", "出门锁好自行车防止被小偷偷走", "Chūmén suǒ hǎo zìxíngchē fángzhǐ bèi xiǎotōu tōu zǒu", "Keluar rumah kunci sepeda baik-baik cegah dicuri pencuri."),
                        Word("w217_20", "杀", "shā", "membunuh / menawar harga tajam", "Kosakata", "大家都努力时千万不能偷懒", "Dàjiā dōu nǔlì shí qiānwàn bùnéng tōu lǎn", "Saat semua berusaha jangan sampai bermalas-malasan.")
                    ),
                    exercises = bab217Stage7Part1Exercises,
                    exercisesPart1 = bab217Stage7Part1Exercises,
                    exercisesPart2 = bab217Stage7Part2Exercises
                )
            )
        ),
        // BAB 218: Botani, Pertanian Modern, Panen & Kehutanan
        UnitCourse(
            id = "unit_218",
            unitNumber = 218,
            title = "Botani, Pertanian Modern, Panen & Kehutanan",
            subtitle = "Tanah subur, panen raya, produk tani, kehutanan, dan botani tingkat HSK 6",
            bannerTitle = "Pertanian & Botani",
            emoji = "🌾",
            level = "Level 218 (HSK 6)",
            story = stories.getOrElse(217) { stories.first() },
            nodes = listOf(
                PathNode("u218_n1", "Lahan Tani, Tanah & Panen Raya", Color(0xFF15803D), NodeIconType.CAP, isCompleted = false, lessonId = "u218_l1"),
                PathNode("u218_n2", "Subur, Gemuk & Obesitas", Color(0xFF15803D), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u218_l2"),
                PathNode("u218_n3", "Hasil Tani, Kayu & Bunga Plum", Color(0xFF15803D), NodeIconType.CAP, isCompleted = false, lessonId = "u218_l3"),
                PathNode("u218_n4", "Koleksi, Membeli Borongan & Keuntungan", Color(0xFF15803D), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u218_l4"),
                PathNode("u218_n5", "Segala Makhluk, Batang Tanaman & Merekrut", Color(0xFF15803D), NodeIconType.CAP, isCompleted = false, lessonId = "u218_l5"),
                PathNode("u218_n6", "Tanggung Jawab, Mengakui Salah & Tergesa-gesa", Color(0xFF15803D), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u218_l6"),
                PathNode("u218_n7", "Berjongkok & Melodi / Lagu", Color(0xFF15803D), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u218_l7"),
                PathNode("u218_n8", "Kuis Cerita Bab 218", Color(0xFF15803D), NodeIconType.BOOK, isCompleted = false, lessonId = "u218_l1"),
                PathNode("u218_n9", "Review & Checkpoint Bab 218", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u218_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u218_l1",
                    title = "Lahan Tani, Tanah & Panen Raya",
                    subtitle = "Kosakata 农田, 土壤, 丰收",
                    grammarNote = "Latihan percakapan sehari-hari untuk 农田, 土壤, 丰收.",
                    newWords = listOf(
                        Word("w218_1", "农田", "nóngtián", "lahan pertanian / sawah", "Kosakata", "秋天到了金黄色的农田一望无际", "Qiūtiān dàole jīnhuángsè de nóngtián yíwàngwújì", "Musim gugur tiba, sawah keemasan terbentang tak berujung."),
                        Word("w218_2", "土壤", "tǔrǎng", "tanah (pertanian)", "Kosakata", "今年风调雨顺农民们迎来了大丰收", "Jīnnián fēngtiáoyǔshùn nóngmín men yínglái le dà fēngshōu", "Tahun ini cuaca mendukung, para petani menyambut panen raya."),
                        Word("w218_3", "丰收", "fēngshōu", "panen raya / melimpah", "Kosakata", "今年风调雨顺农民们迎来了大丰收", "Jīnnián fēngtiáoyǔshùn nóngmín men yínglái le dà fēngshōu", "Tahun ini cuaca mendukung, para petani menyambut panen raya.")
                    ),
                    exercises = bab218Stage1Part1Exercises,
                    exercisesPart1 = bab218Stage1Part1Exercises,
                    exercisesPart2 = bab218Stage1Part2Exercises
                ),
                Lesson(
                    id = "u218_l2",
                    title = "Subur, Gemuk & Obesitas",
                    subtitle = "Kosakata 肥沃, 肥, 肥胖",
                    grammarNote = "Latihan percakapan sehari-hari untuk 肥沃, 肥, 肥胖.",
                    newWords = listOf(
                        Word("w218_4", "肥沃", "féiwò", "subur (tanah)", "Kosakata", "这片河谷土地非常肥沃适合种水稻", "Zhè piàn hégǔ tǔdì fēicháng féiwò shìhé zhòng shuǐdào", "Tanah lembah sungai ini sangat subur, cocok menanam padi."),
                        Word("w218_5", "肥", "féi", "subur / berlemak / longgar", "Kosakata", "少吃高糖食物可以有效预防肥胖", "Shǎo chī gāotáng shíwù kěyǐ yǒuxiào yùfáng féipàng", "Kurangi makanan tinggi gula efektif mencegah obesitas."),
                        Word("w218_6", "肥胖", "féipàng", "obesitas / kegemukan", "Kosakata", "少吃高糖食物可以有效预防肥胖", "Shǎo chī gāotáng shíwù kěyǐ yǒuxiào yùfáng féipàng", "Kurangi makanan tinggi gula efektif mencegah obesitas.")
                    ),
                    exercises = bab218Stage2Part1Exercises,
                    exercisesPart1 = bab218Stage2Part1Exercises,
                    exercisesPart2 = bab218Stage2Part2Exercises
                ),
                Lesson(
                    id = "u218_l3",
                    title = "Hasil Tani, Kayu & Bunga Plum",
                    subtitle = "Kosakata 农产品, 木材, 梅花",
                    grammarNote = "Latihan percakapan sehari-hari untuk 农产品, 木材, 梅花.",
                    newWords = listOf(
                        Word("w218_7", "农产品", "nóngchǎnpǐn", "produk pertanian", "Kosakata", "电商平台帮助当地农产品销往全国", "Diànshāng píngtái bāngzhù dāngdì nóngchǎnpǐn xiāowǎng quánguó", "Platform e-commerce membantu produk tani lokal dijual ke seluruh negeri."),
                        Word("w218_8", "木材", "mùcái", "kayu (bahan bangunan)", "Kosakata", "寒冷的冬天里梅花依然傲然绽放", "Hánlěng de dōngtiān lǐ méihuā yīrán àorán zhànfàng", "Di musim dingin yang membeku bunga plum tetap mekar gagah."),
                        Word("w218_9", "梅花", "méihuā", "bunga plum (Meihua)", "Kosakata", "寒冷的冬天里梅花依然傲然绽放", "Hánlěng de dōngtiān lǐ méihuā yīrán àorán zhànfàng", "Di musim dingin yang membeku bunga plum tetap mekar gagah.")
                    ),
                    exercises = bab218Stage3Part1Exercises,
                    exercisesPart1 = bab218Stage3Part1Exercises,
                    exercisesPart2 = bab218Stage3Part2Exercises
                ),
                Lesson(
                    id = "u218_l4",
                    title = "Koleksi, Membeli Borongan & Keuntungan",
                    subtitle = "Kosakata 收藏, 收购, 收益",
                    grammarNote = "Latihan percakapan sehari-hari untuk 收藏, 收购, 收益.",
                    newWords = listOf(
                        Word("w218_10", "收藏", "shōucáng", "mengoleksi / menyimpan (bookmark)", "Kosakata", "我把这篇实用的菜谱收藏到手机里了", "Wǒ bǎ zhè piān shíyòng de càipǔ shōucáng dào shǒujī lǐ le", "Saya menyimpan resep praktis ini di ponsel."),
                        Word("w218_11", "收购", "shōugòu", "membeli hasil panen / mengakuisisi", "Kosakata", "今年果园的经济收益比去年增长了两成", "Jīnnián guǒyuán de jīngjì shōuyì bǐ qùnián zēngzhǎng le liǎngchéng", "Keuntungan kebun buah tahun ini naik dua puluh persen dari tahun lalu."),
                        Word("w218_12", "收益", "shōuyì", "keuntungan / imbal hasil", "Kosakata", "今年果园的经济收益比去年增长了两成", "Jīnnián guǒyuán de jīngjì shōuyì bǐ qùnián zēngzhǎng le liǎngchéng", "Keuntungan kebun buah tahun ini naik dua puluh persen dari tahun lalu.")
                    ),
                    exercises = bab218Stage4Part1Exercises,
                    exercisesPart1 = bab218Stage4Part1Exercises,
                    exercisesPart2 = bab218Stage4Part2Exercises
                ),
                Lesson(
                    id = "u218_l5",
                    title = "Segala Makhluk, Batang Tanaman & Merekrut",
                    subtitle = "Kosakata 万物, 株, 招收",
                    grammarNote = "Latihan percakapan sehari-hari untuk 万物, 株, 招收.",
                    newWords = listOf(
                        Word("w218_13", "万物", "wànwù", "segala makhluk / alam semesta", "Kosakata", "春天来了万物复苏到处一片翠绿", "Chūntiān láile wànwù fùsū dàochù yípiàn cuìlǜ", "Musim semi tiba, segala makhluk bangkit, di mana-mana hijau segar."),
                        Word("w218_14", "株", "zhū", "batang (kata bantu bilangan tanaman)", "Kosakata", "这所艺术学院每年招收五百名新生", "Zhè suǒ yìshù xuéyuàn měinián zhāoshōu wǔbǎi míng xīnshēng", "Akademi seni ini setiap tahun menerima lima ratus mahasiswa baru."),
                        Word("w218_15", "招收", "zhāoshōu", "menerima / merekrut (murid/peserta)", "Kosakata", "这所艺术学院每年招收五百名新生", "Zhè suǒ yìshù xuéyuàn měinián zhāoshōu wǔbǎi míng xīnshēng", "Akademi seni ini setiap tahun menerima lima ratus mahasiswa baru.")
                    ),
                    exercises = bab218Stage5Part1Exercises,
                    exercisesPart1 = bab218Stage5Part1Exercises,
                    exercisesPart2 = bab218Stage5Part2Exercises
                ),
                Lesson(
                    id = "u218_l6",
                    title = "Tanggung Jawab, Mengakui Salah & Tergesa-gesa",
                    subtitle = "Kosakata 职责, 认错, 匆忙",
                    grammarNote = "Latihan percakapan sehari-hari untuk 职责, 认错, 匆忙.",
                    newWords = listOf(
                        Word("w218_16", "职责", "zhízé", "tugas dan tanggung jawab", "Kosakata", "教书育人是老师最神圣的职责", "Jiāoshū yùrén shì lǎoshī zuì shénshèng de zhízé", "Mengajar dan mendidik adalah tugas paling mulia seorang guru."),
                        Word("w218_17", "认错", "rèncuò", "mengakui kesalahan", "Kosakata", "早上时间太匆忙我忘带伞了", "Zǎoshang shíjiān tài cōngmáng wǒ wàng dài sǎn le", "Pagi hari waktu terlalu mepet, saya lupa membawa payung."),
                        Word("w218_18", "匆忙", "cōngmáng", "terburu-buru / tergesa-gesa", "Kosakata", "早上时间太匆忙我忘带伞了", "Zǎoshang shíjiān tài cōngmáng wǒ wàng dài sǎn le", "Pagi hari waktu terlalu mepet, saya lupa membawa payung.")
                    ),
                    exercises = bab218Stage6Part1Exercises,
                    exercisesPart1 = bab218Stage6Part1Exercises,
                    exercisesPart2 = bab218Stage6Part2Exercises
                ),
                Lesson(
                    id = "u218_l7",
                    title = "Berjongkok & Melodi / Lagu",
                    subtitle = "Kosakata 蹲, 曲",
                    grammarNote = "Latihan percakapan sehari-hari untuk 蹲, 曲.",
                    newWords = listOf(
                        Word("w218_19", "蹲", "dūn", "berjongkok", "Kosakata", "他蹲下来温柔地摸了摸小狗的头", "Tā dūn xiàlái wēnróu de mō le mō xiǎogǒu de tóu", "Dia berjongkok dan mengelus kepala anak anjing dengan lembut."),
                        Word("w218_20", "曲", "qǔ", "lagu / melodi", "Kosakata", "蹲太久突然站起来容易头晕", "Dūn tài jiǔ tūrán zhàn qǐlái róngyì tóuyūn", "Berjongkok terlalu lama lalu mendadak berdiri mudah pusing.")
                    ),
                    exercises = bab218Stage7Part1Exercises,
                    exercisesPart1 = bab218Stage7Part1Exercises,
                    exercisesPart2 = bab218Stage7Part2Exercises
                )
            )
        ),
        // BAB 219: Zoologi, Habitat Satwa & Keanekaragaman Hayati
        UnitCourse(
            id = "unit_219",
            unitNumber = 219,
            title = "Zoologi, Habitat Satwa & Keanekaragaman Hayati",
            subtitle = "Perkembangbiakan, hiu, sifat khas, seleksi alam, dan kehidupan alam tingkat HSK 6",
            bannerTitle = "Zoologi & Satwa",
            emoji = "🦈",
            level = "Level 219 (HSK 6)",
            story = stories.getOrElse(218) { stories.first() },
            nodes = listOf(
                PathNode("u219_n1", "Berkembang Biak, Hiu & Sifat Khas", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u219_l1"),
                PathNode("u219_n2", "Tersingkir, Elastis & Dinamis", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u219_l2"),
                PathNode("u219_n3", "Menabur Benih, Bertani & Memancing", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u219_l3"),
                PathNode("u219_n4", "Sibuk, Sering & Masih Tetap", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u219_l4"),
                PathNode("u219_n5", "Teladan, Pasif & Impulsif", Color(0xFF0F766E), NodeIconType.CAP, isCompleted = false, lessonId = "u219_l5"),
                PathNode("u219_n6", "Penerimaan Siswa, Bimbingan Belajar & Paket Menu", Color(0xFF0F766E), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u219_l6"),
                PathNode("u219_n7", "Menginjak & Cuka", Color(0xFF0F766E), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u219_l7"),
                PathNode("u219_n8", "Kuis Cerita Bab 219", Color(0xFF0F766E), NodeIconType.BOOK, isCompleted = false, lessonId = "u219_l1"),
                PathNode("u219_n9", "Review & Checkpoint Bab 219", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u219_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u219_l1",
                    title = "Berkembang Biak, Hiu & Sifat Khas",
                    subtitle = "Kosakata 繁殖, 鲨鱼, 特性",
                    grammarNote = "Latihan percakapan sehari-hari untuk 繁殖, 鲨鱼, 特性.",
                    newWords = listOf(
                        Word("w219_1", "繁殖", "fánzhí", "berkembang biak", "Kosakata", "春天是许多鸟类筑巢繁殖的季节", "Chūntiān shì xǔduō niǎolèi zhùcháo fánzhí de jìjié", "Musim semi adalah musim banyak burung bersarang dan berkembang biak."),
                        Word("w219_2", "鲨鱼", "shāyú", "ikan hiu", "Kosakata", "这种新材料具有轻便耐高温的特性", "Zhèzhǒng xīn cáiliào jùyǒu qīngbiàn nàigāowēn de tèxìng", "Bahan baru ini memiliki sifat ringan dan tahan suhu tinggi."),
                        Word("w219_3", "特性", "tèxìng", "karakteristik / sifat khas", "Kosakata", "这种新材料具有轻便耐高温的特性", "Zhèzhǒng xīn cáiliào jùyǒu qīngbiàn nàigāowēn de tèxìng", "Bahan baru ini memiliki sifat ringan dan tahan suhu tinggi.")
                    ),
                    exercises = bab219Stage1Part1Exercises,
                    exercisesPart1 = bab219Stage1Part1Exercises,
                    exercisesPart2 = bab219Stage1Part2Exercises
                ),
                Lesson(
                    id = "u219_l2",
                    title = "Tersingkir, Elastis & Dinamis",
                    subtitle = "Kosakata 淘汰, 弹性, 动态",
                    grammarNote = "Latihan percakapan sehari-hari untuk 淘汰, 弹性, 动态.",
                    newWords = listOf(
                        Word("w219_4", "淘汰", "táotài", "tersingkir / tereliminasi", "Kosakata", "老旧的设备已经逐步被新技术淘汰", "Lǎojiù de shèbèi yǐjīng zhúbù bèi xīn jìshù táotài", "Peralatan usang bertahap tersingkir oleh teknologi baru."),
                        Word("w219_5", "弹性", "tánxìng", "elastis / fleksibel", "Kosakata", "我经常在朋友圈看朋友们的生活动态", "Wǒ jīngcháng zài péngyouquān kàn péngyou men de shēnghuó dòngtài", "Saya sering melihat kabar terbaru teman di media sosial."),
                        Word("w219_6", "动态", "dòngtài", "dinamis / perkembangan terbaru", "Kosakata", "我经常在朋友圈看朋友们的生活动态", "Wǒ jīngcháng zài péngyouquān kàn péngyou men de shēnghuó dòngtài", "Saya sering melihat kabar terbaru teman di media sosial.")
                    ),
                    exercises = bab219Stage2Part1Exercises,
                    exercisesPart1 = bab219Stage2Part1Exercises,
                    exercisesPart2 = bab219Stage2Part2Exercises
                ),
                Lesson(
                    id = "u219_l3",
                    title = "Menabur Benih, Bertani & Memancing",
                    subtitle = "Kosakata 播种, 种地, 钓鱼",
                    grammarNote = "Latihan percakapan sehari-hari untuk 播种, 种地, 钓鱼.",
                    newWords = listOf(
                        Word("w219_7", "播种", "bōzhǒng", "menabur benih", "Kosakata", "春天辛勤播种秋天才能收获果实", "Chūntiān xīnqín bōzhǒng qiūtiān cáinéng shōuhuò guǒshí", "Rajin menabur benih di musim semi agar memanen di musim gugur."),
                        Word("w219_8", "种地", "zhòngdì", "bertani / menggarap sawah", "Kosakata", "周末爸爸喜欢去郊外湖边安静地钓鱼", "Zhōumò bàba xǐhuan qù jiāowài húbiān ānjìng de diàoyú", "Akhir pekan ayah suka memancing tenang di tepi danau pinggiran kota."),
                        Word("w219_9", "钓鱼", "diàoyú", "memancing ikan", "Kosakata", "周末爸爸喜欢去郊外湖边安静地钓鱼", "Zhōumò bàba xǐhuan qù jiāowài húbiān ānjìng de diàoyú", "Akhir pekan ayah suka memancing tenang di tepi danau pinggiran kota.")
                    ),
                    exercises = bab219Stage3Part1Exercises,
                    exercisesPart1 = bab219Stage3Part1Exercises,
                    exercisesPart2 = bab219Stage3Part2Exercises
                ),
                Lesson(
                    id = "u219_l4",
                    title = "Sibuk, Sering & Masih Tetap",
                    subtitle = "Kosakata 繁忙, 频繁, 仍旧",
                    grammarNote = "Latihan percakapan sehari-hari untuk 繁忙, 频繁, 仍旧.",
                    newWords = listOf(
                        Word("w219_10", "繁忙", "fánmáng", "sangat sibuk", "Kosakata", "虽然工作繁忙但他每周坚持锻炼三次", "Suīrán gōngzuò fánmáng dàn tā měizhōu jiānchí duànliàn sān cì", "Meski pekerjaan sibuk dia tetap rutin olahraga tiga kali seminggu."),
                        Word("w219_11", "频繁", "pínfán", "sering / kerap sekali", "Kosakata", "多年没见他仍旧保持着当年的热情", "Duōnián méi jiàn tā réngjiù bǎochí zhe dāngnián de rèqíng", "Bertahun-tahun tak jumpa dia masih tetap menjaga semangat dulunya."),
                        Word("w219_12", "仍旧", "réngjiù", "masih tetap seperti dulu", "Kosakata", "多年没见他仍旧保持着当年的热情", "Duōnián méi jiàn tā réngjiù bǎochí zhe dāngnián de rèqíng", "Bertahun-tahun tak jumpa dia masih tetap menjaga semangat dulunya.")
                    ),
                    exercises = bab219Stage4Part1Exercises,
                    exercisesPart1 = bab219Stage4Part1Exercises,
                    exercisesPart2 = bab219Stage4Part2Exercises
                ),
                Lesson(
                    id = "u219_l5",
                    title = "Teladan, Pasif & Impulsif",
                    subtitle = "Kosakata 榜样, 被动, 冲动",
                    grammarNote = "Latihan percakapan sehari-hari untuk 榜样, 被动, 冲动.",
                    newWords = listOf(
                        Word("w219_13", "榜样", "bǎngyàng", "teladan / panutan", "Kosakata", "姐姐勤奋好学是我心目中的好榜样", "Jiějie qínfèn hàoxué shì wǒ xīnmù zhōng de hǎo bǎngyàng", "Kakak rajin belajar, dia panutan baik di mata saya."),
                        Word("w219_14", "被动", "bèidòng", "pasif", "Kosakata", "买东西时要理性千万别冲动消费", "Mǎi dōngxi shí yào lǐxìng qiānwàn bié chōngdòng xiāofèi", "Saat berbelanja harus rasional, jangan belanja impulsif."),
                        Word("w219_15", "冲动", "chōngdòng", "impulsif / terbawa emosi", "Kosakata", "买东西时要理性千万别冲动消费", "Mǎi dōngxi shí yào lǐxìng qiānwàn bié chōngdòng xiāofèi", "Saat berbelanja harus rasional, jangan belanja impulsif.")
                    ),
                    exercises = bab219Stage5Part1Exercises,
                    exercisesPart1 = bab219Stage5Part1Exercises,
                    exercisesPart2 = bab219Stage5Part2Exercises
                ),
                Lesson(
                    id = "u219_l6",
                    title = "Penerimaan Siswa, Bimbingan Belajar & Paket Menu",
                    subtitle = "Kosakata 招生, 补习, 套餐",
                    grammarNote = "Latihan percakapan sehari-hari untuk 招生, 补习, 套餐.",
                    newWords = listOf(
                        Word("w219_16", "招生", "zhāoshēng", "penerimaan siswa/mahasiswa baru", "Kosakata", "这所大学的秋季招生简章已经公布了", "Zhè suǒ dàxué de qiūjì zhāoshēng jiǎnzhāng yǐjīng gōngbù le", "Panduan penerimaan mahasiswa musim gugur kampus ini sudah diumumkan."),
                        Word("w219_17", "补习", "bǔxí", "les / bimbingan belajar", "Kosakata", "这家餐厅的双人午餐套餐性价比很高", "Zhèjiā cāntīng de shuāngrén wǔcān tàocān xìngjiàbǐ hěn gāo", "Paket makan siang berdua restoran ini sangat hemat."),
                        Word("w219_18", "套餐", "tàocān", "paket menu / paket layanan", "Kosakata", "这家餐厅的双人午餐套餐性价比很高", "Zhèjiā cāntīng de shuāngrén wǔcān tàocān xìngjiàbǐ hěn gāo", "Paket makan siang berdua restoran ini sangat hemat.")
                    ),
                    exercises = bab219Stage6Part1Exercises,
                    exercisesPart1 = bab219Stage6Part1Exercises,
                    exercisesPart2 = bab219Stage6Part2Exercises
                ),
                Lesson(
                    id = "u219_l7",
                    title = "Menginjak & Cuka",
                    subtitle = "Kosakata 踩, 醋",
                    grammarNote = "Latihan percakapan sehari-hari untuk 踩, 醋.",
                    newWords = listOf(
                        Word("w219_19", "踩", "cǎi", "menginjak", "Kosakata", "公园草坪请爱护千万不要随便踩", "Gōngyuán cǎopíng qǐng àihù qiānwàn búyào suíbiàn cǎi", "Harap jaga rumput taman, jangan diinjak sembarangan."),
                        Word("w219_20", "醋", "cù", "cuka", "Kosakata", "下雨路滑骑车时别急着踩刹车", "Xiàyǔ lùhuá qíchē shí bié jízhe cǎi shāchē", "Hujan jalan licin, saat bersepeda jangan mendadak injak rem.")
                    ),
                    exercises = bab219Stage7Part1Exercises,
                    exercisesPart1 = bab219Stage7Part1Exercises,
                    exercisesPart2 = bab219Stage7Part2Exercises
                )
            )
        ),
        // BAB 220: Eksplorasi Antariksa, Astronomi & Tata Surya
        UnitCourse(
            id = "unit_220",
            unitNumber = 220,
            title = "Eksplorasi Antariksa, Astronomi & Tata Surya",
            subtitle = "Luar angkasa, astronomi, orbit, eksplorasi, dan jalur modern tingkat HSK 6",
            bannerTitle = "Antariksa & Orbit",
            emoji = "🚀",
            level = "Level 220 (HSK 6)",
            story = stories.getOrElse(219) { stories.first() },
            nodes = listOf(
                PathNode("u220_n1", "Luar Angkasa, Astronomi & Eksplorasi", Color(0xFF3730A3), NodeIconType.CAP, isCompleted = false, lessonId = "u220_l1"),
                PathNode("u220_n2", "Orbit, Pipa & Trotoar", Color(0xFF3730A3), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u220_l2"),
                PathNode("u220_n3", "Membimbing, Memicu & Memperkenalkan", Color(0xFF3730A3), NodeIconType.CAP, isCompleted = false, lessonId = "u220_l3"),
                PathNode("u220_n4", "Menarik, Petunjuk & Bersama", Color(0xFF3730A3), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u220_l4"),
                PathNode("u220_n5", "Tanah Kosong, Waktu Luang & Hari Itu Juga", Color(0xFF3730A3), NodeIconType.CAP, isCompleted = false, lessonId = "u220_l5"),
                PathNode("u220_n6", "Individu, Prajurit & Keren", Color(0xFF3730A3), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u220_l6"),
                PathNode("u220_n7", "Renyah & Cerdik / Mengagumkan", Color(0xFF3730A3), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u220_l7"),
                PathNode("u220_n8", "Kuis Cerita Bab 220", Color(0xFF3730A3), NodeIconType.BOOK, isCompleted = false, lessonId = "u220_l1"),
                PathNode("u220_n9", "Review & Checkpoint Bab 220", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u220_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u220_l1",
                    title = "Luar Angkasa, Astronomi & Eksplorasi",
                    subtitle = "Kosakata 太空, 天文, 探索",
                    grammarNote = "Latihan percakapan sehari-hari untuk 太空, 天文, 探索.",
                    newWords = listOf(
                        Word("w220_1", "太空", "tàikōng", "luar angkasa", "Kosakata", "宇航员在太空站里开展了多项实验", "Yǔhángyuán zài tàikōng zhàn lǐ kāizhǎn le duōxiàng shíyàn", "Astronaut menjalankan berbagai eksperimen di stasiun luar angkasa."),
                        Word("w220_2", "天文", "tiānwén", "astronomi", "Kosakata", "人类从未停止对未知世界的探索", "Rénlèi cóngwèi tíngzhǐ duì wèizhī shìjiè de tànsuǒ", "Manusia tak pernah berhenti menjelajahi dunia yang belum diketahui."),
                        Word("w220_3", "探索", "tànsuǒ", "mengeksplorasi / menjelajahi", "Kosakata", "人类从未停止对未知世界的探索", "Rénlèi cóngwèi tíngzhǐ duì wèizhī shìjiè de tànsuǒ", "Manusia tak pernah berhenti menjelajahi dunia yang belum diketahui.")
                    ),
                    exercises = bab220Stage1Part1Exercises,
                    exercisesPart1 = bab220Stage1Part1Exercises,
                    exercisesPart2 = bab220Stage1Part2Exercises
                ),
                Lesson(
                    id = "u220_l2",
                    title = "Orbit, Pipa & Trotoar",
                    subtitle = "Kosakata 轨道, 管道, 人行道",
                    grammarNote = "Latihan percakapan sehari-hari untuk 轨道, 管道, 人行道.",
                    newWords = listOf(
                        Word("w220_4", "轨道", "guǐdào", "orbit / rel kereta", "Kosakata", "这颗新卫星已经顺利进入预定轨道", "Zhè kē xīn wèixīng yǐjīng shùnlì jìnrù yùdìng guǐdào", "Satelit baru ini sudah sukses memasuki orbit yang direncanakan."),
                        Word("w220_5", "管道", "guǎndào", "pipa / saluran", "Kosakata", "为了安全走路请走宽敞的人行道", "Wèile ānquán zǒulù qǐng zǒu kuānchang de rénxíngdào", "Demi keselamatan berjalanlah di trotoar yang luas."),
                        Word("w220_6", "人行道", "rénxíngdào", "trotoar / jalur pejalan kaki", "Kosakata", "为了安全走路请走宽敞的人行道", "Wèile ānquán zǒulù qǐng zǒu kuānchang de rénxíngdào", "Demi keselamatan berjalanlah di trotoar yang luas.")
                    ),
                    exercises = bab220Stage2Part1Exercises,
                    exercisesPart1 = bab220Stage2Part1Exercises,
                    exercisesPart2 = bab220Stage2Part2Exercises
                ),
                Lesson(
                    id = "u220_l3",
                    title = "Membimbing, Memicu & Memperkenalkan",
                    subtitle = "Kosakata 引导, 引发, 引入",
                    grammarNote = "Latihan percakapan sehari-hari untuk 引导, 引发, 引入.",
                    newWords = listOf(
                        Word("w220_7", "引导", "yǐndǎo", "membimbing / mengarahkan", "Kosakata", "老师善于引导学生自己发现答案", "Lǎoshī shànyú yǐndǎo xuésheng zìjǐ fāxiàn dá’àn", "Guru pandai membimbing murid menemukan jawaban sendiri."),
                        Word("w220_8", "引发", "yǐnfā", "memicu / menimbulkan", "Kosakata", "学校今年引入了许多先进的实验设备", "Xuéxiào jīnnián yǐnrù le xǔduō xiānjìn de shíyàn shèbèi", "Sekolah tahun ini mendatangkan banyak alat laboratorium canggih."),
                        Word("w220_9", "引入", "yǐnrù", "memperkenalkan / membawa masuk", "Kosakata", "学校今年引入了许多先进的实验设备", "Xuéxiào jīnnián yǐnrù le xǔduō xiānjìn de shíyàn shèbèi", "Sekolah tahun ini mendatangkan banyak alat laboratorium canggih.")
                    ),
                    exercises = bab220Stage3Part1Exercises,
                    exercisesPart1 = bab220Stage3Part1Exercises,
                    exercisesPart2 = bab220Stage3Part2Exercises
                ),
                Lesson(
                    id = "u220_l4",
                    title = "Menarik, Petunjuk & Bersama",
                    subtitle = "Kosakata 引, 线索, 一道",
                    grammarNote = "Latihan percakapan sehari-hari untuk 引, 线索, 一道.",
                    newWords = listOf(
                        Word("w220_10", "引", "yǐn", "menarik / mengutip / mengalirkan", "Kosakata", "他幽默的开场白引得全场笑声不断", "Tā yōumò de kāichǎngbái yǐn de quánchǎng xiàoshēng búduàn", "Pembukaannya yang jenaka memancing tawa seluruh hadirin."),
                        Word("w220_11", "线索", "xiànsuǒ", "petunjuk / jejak", "Kosakata", "下班后我们一道去附近的书店逛逛", "Xiàbān hòu wǒmen yídào qù fùjìn de shūdiàn guàngguang", "Sepulang kerja ayo kita bersama-sama jalan ke toko buku dekat sini."),
                        Word("w220_12", "一道", "yídào", "bersama-sama", "Kosakata", "下班后我们一道去附近的书店逛逛", "Xiàbān hòu wǒmen yídào qù fùjìn de shūdiàn guàngguang", "Sepulang kerja ayo kita bersama-sama jalan ke toko buku dekat sini.")
                    ),
                    exercises = bab220Stage4Part1Exercises,
                    exercisesPart1 = bab220Stage4Part1Exercises,
                    exercisesPart2 = bab220Stage4Part2Exercises
                ),
                Lesson(
                    id = "u220_l5",
                    title = "Tanah Kosong, Waktu Luang & Hari Itu Juga",
                    subtitle = "Kosakata 空地, 空闲, 当天",
                    grammarNote = "Latihan percakapan sehari-hari untuk 空地, 空闲, 当天.",
                    newWords = listOf(
                        Word("w220_13", "空地", "kòngdì", "tanah kosong / lahan lapang", "Kosakata", "小区后面的空地改建成了篮球场", "Xiǎoqū hòumiàn de kòngdì gǎijiàn chéng le lánqiúchǎng", "Lahan kosong di belakang kompleks diubah jadi lapangan basket."),
                        Word("w220_14", "空闲", "kòngxián", "waktu luang / senggang", "Kosakata", "上午下单的快递当天下午就送到了", "Shàngwǔ xiàdān de kuàidì dàngtiān xiàwǔ jiù sòng dào le", "Paket yang dipesan pagi hari tiba sore itu juga."),
                        Word("w220_15", "当天", "dàngtiān", "pada hari itu juga", "Kosakata", "上午下单的快递当天下午就送到了", "Shàngwǔ xiàdān de kuàidì dàngtiān xiàwǔ jiù sòng dào le", "Paket yang dipesan pagi hari tiba sore itu juga.")
                    ),
                    exercises = bab220Stage5Part1Exercises,
                    exercisesPart1 = bab220Stage5Part1Exercises,
                    exercisesPart2 = bab220Stage5Part2Exercises
                ),
                Lesson(
                    id = "u220_l6",
                    title = "Individu, Prajurit & Keren",
                    subtitle = "Kosakata 个体, 士兵, 酷",
                    grammarNote = "Latihan percakapan sehari-hari untuk 个体, 士兵, 酷.",
                    newWords = listOf(
                        Word("w220_16", "个体", "gètǐ", "individu / perorangan", "Kosakata", "每个个体都有自己独特的闪光点", "Měige gètǐ dōu yǒu zìjǐ dútè de shǎnguāngdiǎn", "Setiap individu memiliki keistimewaan uniknya sendiri."),
                        Word("w220_17", "士兵", "shìbīng", "prajurit / serdadu", "Kosakata", "哥哥新买的这辆电动滑板车真酷", "Gēge xīn mǎi de zhè liàng diàndòng huábǎnchē zhēn kù", "Skuter listrik baru milik kakak sungguh keren."),
                        Word("w220_18", "酷", "kù", "keren / sangat (panas/dingin)", "Kosakata", "哥哥新买的这辆电动滑板车真酷", "Gēge xīn mǎi de zhè liàng diàndòng huábǎnchē zhēn kù", "Skuter listrik baru milik kakak sungguh keren.")
                    ),
                    exercises = bab220Stage6Part1Exercises,
                    exercisesPart1 = bab220Stage6Part1Exercises,
                    exercisesPart2 = bab220Stage6Part2Exercises
                ),
                Lesson(
                    id = "u220_l7",
                    title = "Renyah & Cerdik / Mengagumkan",
                    subtitle = "Kosakata 脆, 妙",
                    grammarNote = "Latihan percakapan sehari-hari untuk 脆, 妙.",
                    newWords = listOf(
                        Word("w220_19", "脆", "cuì", "renyah / garing / nyaring", "Kosakata", "刚摘下来的新鲜黄瓜咬起来又甜又脆", "Gāng zhāi xiàlái de xīnxiān huángguā yǎo qǐlái yòu tián yòu cuì", "Timun segar yang baru dipetik rasanya manis dan renyah."),
                        Word("w220_20", "妙", "miào", "cerdik / luar biasa bagus", "Kosakata", "这盘炸薯条外表金黄口感很脆", "Zhè pán zhá shǔtiáo wàibiǎo jīnhuáng kǒugǎn hěn cuì", "Kentang goreng ini warnanya keemasan dan teksturnya sangat renyah.")
                    ),
                    exercises = bab220Stage7Part1Exercises,
                    exercisesPart1 = bab220Stage7Part1Exercises,
                    exercisesPart2 = bab220Stage7Part2Exercises
                )
            )
        ),
        // BAB 221: Konservasi Lingkungan, Polusi & Ekologi Berkelanjutan
        UnitCourse(
            id = "unit_221",
            unitNumber = 221,
            title = "Konservasi Lingkungan, Polusi & Ekologi Berkelanjutan",
            subtitle = "Rendah karbon, daur ulang, penghijauan, emisi, dan ekologi berkelanjutan tingkat HSK 6",
            bannerTitle = "Ekologi & Hijau",
            emoji = "♻️",
            level = "Level 221 (HSK 6)",
            story = stories.getOrElse(220) { stories.first() },
            nodes = listOf(
                PathNode("u221_n1", "Ekologi, Rendah Karbon & Penghijauan", Color(0xFF16A34A), NodeIconType.CAP, isCompleted = false, lessonId = "u221_l1"),
                PathNode("u221_n2", "Emisi, Daur Ulang & Energi Terbarukan", Color(0xFF16A34A), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u221_l2"),
                PathNode("u221_n3", "Tahan Lama, Memegang & Menata", Color(0xFF16A34A), NodeIconType.CAP, isCompleted = false, lessonId = "u221_l3"),
                PathNode("u221_n4", "Memperbesar, Melepaskan & Membebaskan", Color(0xFF16A34A), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u221_l4"),
                PathNode("u221_n5", "Mengakui, Mengizinkan & Berulang Kali", Color(0xFF16A34A), NodeIconType.CAP, isCompleted = false, lessonId = "u221_l5"),
                PathNode("u221_n6", "Berkali-kali, Menunda & Kasihan", Color(0xFF16A34A), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u221_l6"),
                PathNode("u221_n7", "Cincin / Lingkaran & Anting-anting", Color(0xFF16A34A), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u221_l7"),
                PathNode("u221_n8", "Kuis Cerita Bab 221", Color(0xFF16A34A), NodeIconType.BOOK, isCompleted = false, lessonId = "u221_l1"),
                PathNode("u221_n9", "Review & Checkpoint Bab 221", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u221_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u221_l1",
                    title = "Ekologi, Rendah Karbon & Penghijauan",
                    subtitle = "Kosakata 生态, 低碳, 绿化",
                    grammarNote = "Latihan percakapan sehari-hari untuk 生态, 低碳, 绿化.",
                    newWords = listOf(
                        Word("w221_1", "生态", "shēngtài", "ekologi / ekosistem", "Kosakata", "保护湿地生态让更多候鸟回来了", "Bǎohù shīdì shēngtài ràng gèng duō hòuniǎo huílái le", "Melindungi ekosistem lahan basah membuat lebih banyak burung migran kembali."),
                        Word("w221_2", "低碳", "dītàn", "rendah karbon", "Kosakata", "小区的绿化面积很大空气特别清新", "Xiǎoqū de lǜhuà miànjī hěn dà kōngqì tèbié qīngxīn", "Area penghijauan kompleks sangat luas, udaranya sangat segar."),
                        Word("w221_3", "绿化", "lǜhuà", "penghijauan", "Kosakata", "小区的绿化面积很大空气特别清新", "Xiǎoqū de lǜhuà miànjī hěn dà kōngqì tèbié qīngxīn", "Area penghijauan kompleks sangat luas, udaranya sangat segar.")
                    ),
                    exercises = bab221Stage1Part1Exercises,
                    exercisesPart1 = bab221Stage1Part1Exercises,
                    exercisesPart2 = bab221Stage1Part2Exercises
                ),
                Lesson(
                    id = "u221_l2",
                    title = "Emisi, Daur Ulang & Energi Terbarukan",
                    subtitle = "Kosakata 排放, 循环, 再生",
                    grammarNote = "Latihan percakapan sehari-hari untuk 排放, 循环, 再生.",
                    newWords = listOf(
                        Word("w221_4", "排放", "páifàng", "emisi / pembuangan", "Kosakata", "工厂必须严格控制废气的排放标准", "Gōngchǎng bìxū yángé kòngzhì fèiqì de páifàng biāozhǔn", "Pabrik wajib mengontrol ketat standar emisi gas buang."),
                        Word("w221_5", "循环", "xúnhuán", "siklus / daur ulang", "Kosakata", "风能和太阳能都属于可再生资源", "Fēngnéng hé tàiyángnéng dōu shǔyú kě zàishēng zīyuán", "Energi angin dan surya keduanya termasuk sumber daya terbarukan."),
                        Word("w221_6", "再生", "zàishēng", "terbarukan / daur ulang", "Kosakata", "风能和太阳能都属于可再生资源", "Fēngnéng hé tàiyángnéng dōu shǔyú kě zàishēng zīyuán", "Energi angin dan surya keduanya termasuk sumber daya terbarukan.")
                    ),
                    exercises = bab221Stage2Part1Exercises,
                    exercisesPart1 = bab221Stage2Part1Exercises,
                    exercisesPart2 = bab221Stage2Part2Exercises
                ),
                Lesson(
                    id = "u221_l3",
                    title = "Tahan Lama, Memegang & Menata",
                    subtitle = "Kosakata 持久, 持有, 摆放",
                    grammarNote = "Latihan percakapan sehari-hari untuk 持久, 持有, 摆放.",
                    newWords = listOf(
                        Word("w221_7", "持久", "chíjiǔ", "tahan lama / berkelanjutan", "Kosakata", "学习语言需要持久的耐心和坚持", "Xuéxí yǔyán xūyào chíjiǔ de nàixīn hé jiānchí", "Belajar bahasa membutuhkan kesabaran dan ketekunan jangka panjang."),
                        Word("w221_8", "持有", "chíyǒu", "memegang / memiliki (dokumen/tiket)", "Kosakata", "书架上的书摆放得整整齐齐", "Shūjià shàng de shū bǎifàng de zhěngzhěngqíqí", "Buku-buku di rak tertata sangat rapi."),
                        Word("w221_9", "摆放", "bǎifàng", "menata / meletakkan rapi", "Kosakata", "书架上的书摆放得整整齐齐", "Shūjià shàng de shū bǎifàng de zhěngzhěngqíqí", "Buku-buku di rak tertata sangat rapi.")
                    ),
                    exercises = bab221Stage3Part1Exercises,
                    exercisesPart1 = bab221Stage3Part1Exercises,
                    exercisesPart2 = bab221Stage3Part2Exercises
                ),
                Lesson(
                    id = "u221_l4",
                    title = "Memperbesar, Melepaskan & Membebaskan",
                    subtitle = "Kosakata 放大, 放飞, 解放",
                    grammarNote = "Latihan percakapan sehari-hari untuk 放大, 放飞, 解放.",
                    newWords = listOf(
                        Word("w221_10", "放大", "fàngdà", "memperbesar (gambar/masalah)", "Kosakata", "图片上的字太小了请放大一点看", "Túpiàn shàng de zì tài xiǎo le qǐng fàngdà yìdiǎn kàn", "Tulisan di gambar terlalu kecil, tolong perbesar sedikit."),
                        Word("w221_11", "放飞", "fàngfēi", "menerbangkan / melepaskan ke langit", "Kosakata", "洗碗机彻底解放了妈妈的双手", "Xǐwǎnjī chèdǐ jiěfàng le māma de shuāngshǒu", "Mesin pencuci piring benar-benar membebaskan kedua tangan ibu."),
                        Word("w221_12", "解放", "jiěfàng", "membebaskan", "Kosakata", "洗碗机彻底解放了妈妈的双手", "Xǐwǎnjī chèdǐ jiěfàng le māma de shuāngshǒu", "Mesin pencuci piring benar-benar membebaskan kedua tangan ibu.")
                    ),
                    exercises = bab221Stage4Part1Exercises,
                    exercisesPart1 = bab221Stage4Part1Exercises,
                    exercisesPart2 = bab221Stage4Part2Exercises
                ),
                Lesson(
                    id = "u221_l5",
                    title = "Mengakui, Mengizinkan & Berulang Kali",
                    subtitle = "Kosakata 认可, 许可, 一再",
                    grammarNote = "Latihan percakapan sehari-hari untuk 认可, 许可, 一再.",
                    newWords = listOf(
                        Word("w221_13", "认可", "rènkě", "mengakui / menyetujui", "Kosakata", "她的设计方案得到了客户的高度认可", "Tā de shèjì fāng’àn dédào le kèhù de gāodù rènkě", "Rancangan desainnya mendapat pengakuan tinggi dari klien."),
                        Word("w221_14", "许可", "xǔkě", "izin / mengizinkan", "Kosakata", "妈妈一再叮嘱我出门一定要注意安全", "Māma yízài dīngzhǔ wǒ chūmén yídìng yào zhùyì ānquán", "Ibu berulang kali berpesan agar saya selalu berhati-hati di jalan."),
                        Word("w221_15", "一再", "yízài", "berulang kali", "Kosakata", "妈妈一再叮嘱我出门一定要注意安全", "Māma yízài dīngzhǔ wǒ chūmén yídìng yào zhùyì ānquán", "Ibu berulang kali berpesan agar saya selalu berhati-hati di jalan.")
                    ),
                    exercises = bab221Stage5Part1Exercises,
                    exercisesPart1 = bab221Stage5Part1Exercises,
                    exercisesPart2 = bab221Stage5Part2Exercises
                ),
                Lesson(
                    id = "u221_l6",
                    title = "Berkali-kali, Menunda & Kasihan",
                    subtitle = "Kosakata 再三, 耽误, 可怜",
                    grammarNote = "Latihan percakapan sehari-hari untuk 再三, 耽误, 可怜.",
                    newWords = listOf(
                        Word("w221_16", "再三", "zàisān", "berkali-kali / berulang-ulang", "Kosakata", "经过再三考虑他决定接受这份新工作", "Jīngguò zàisān kǎolǜ tā juédìng jiēshòu zhè fèn xīn gōngzuò", "Setelah mempertimbangkan berkali-kali dia memutuskan menerima kerja baru ini."),
                        Word("w221_17", "耽误", "dānwu", "menghambat / menunda", "Kosakata", "雨中那只淋湿的小狗看起来真可怜", "Yǔzhōng nà zhī línshī de xiǎogǒu kàn qǐlái zhēn kělián", "Anak anjing yang basah kehujanan itu tampak sungguh kasihan."),
                        Word("w221_18", "可怜", "kělián", "kasihan / menyedihkan", "Kosakata", "雨中那只淋湿的小狗看起来真可怜", "Yǔzhōng nà zhī línshī de xiǎogǒu kàn qǐlái zhēn kělián", "Anak anjing yang basah kehujanan itu tampak sungguh kasihan.")
                    ),
                    exercises = bab221Stage6Part1Exercises,
                    exercisesPart1 = bab221Stage6Part1Exercises,
                    exercisesPart2 = bab221Stage6Part2Exercises
                ),
                Lesson(
                    id = "u221_l7",
                    title = "Cincin / Lingkaran & Anting-anting",
                    subtitle = "Kosakata 环, 耳环",
                    grammarNote = "Latihan percakapan sehari-hari untuk 环, 耳环.",
                    newWords = listOf(
                        Word("w221_19", "环", "huán", "lingkaran / cincin / jalan lingkar", "Kosakata", "周末我们计划骑车环湖游览一圈", "Zhōumò wǒmen jìhuà qíchē huán hú yóulǎn yì quān", "Akhir pekan kami berencana bersepeda mengelilingi danau satu putaran."),
                        Word("w221_20", "耳环", "ěrhuán", "anting-anting", "Kosakata", "她精心挑选了一对银色耳环送给妈妈", "Tā jīngxīn tiāoxuǎn le yí duì yínsè ěrhuán sònggěi māma", "Dia memilih sepasang anting perak dengan cermat untuk ibu.")
                    ),
                    exercises = bab221Stage7Part1Exercises,
                    exercisesPart1 = bab221Stage7Part1Exercises,
                    exercisesPart2 = bab221Stage7Part2Exercises
                )
            )
        ),
        // BAB 222: Sumber Daya Alam, Mineral, Energi & Kelistrikan
        UnitCourse(
            id = "unit_222",
            unitNumber = 222,
            title = "Sumber Daya Alam, Mineral, Energi & Kelistrikan",
            subtitle = "Energi baru, tenaga surya, angin, listrik, bahan bakar, dan hemat energi tingkat HSK 6",
            bannerTitle = "Energi & Listrik",
            emoji = "⚡",
            level = "Level 222 (HSK 6)",
            story = stories.getOrElse(221) { stories.first() },
            nodes = listOf(
                PathNode("u222_n1", "Energi, Energi Baru & Tenaga Surya", Color(0xFFEAB308), NodeIconType.CAP, isCompleted = false, lessonId = "u222_l1"),
                PathNode("u222_n2", "Listrik, Sumber Daya & Pembangkit Listrik", Color(0xFFEAB308), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u222_l2"),
                PathNode("u222_n3", "Hemat Energi, Tenaga Angin & Energi", Color(0xFFEAB308), NodeIconType.CAP, isCompleted = false, lessonId = "u222_l3"),
                PathNode("u222_n4", "Minyak Bumi, Bahan Bakar & Cadangan", Color(0xFFEAB308), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u222_l4"),
                PathNode("u222_n5", "Pengadaan, Menerima Saran & Tabungan", Color(0xFFEAB308), NodeIconType.CAP, isCompleted = false, lessonId = "u222_l5"),
                PathNode("u222_n6", "Berasal Dari, Intensitas & Pengaruh", Color(0xFFEAB308), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u222_l6"),
                PathNode("u222_n7", "Ganti Kendaraan / Mundur & Keripik Kentang", Color(0xFFEAB308), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u222_l7"),
                PathNode("u222_n8", "Kuis Cerita Bab 222", Color(0xFFEAB308), NodeIconType.BOOK, isCompleted = false, lessonId = "u222_l1"),
                PathNode("u222_n9", "Review & Checkpoint Bab 222", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u222_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u222_l1",
                    title = "Energi, Energi Baru & Tenaga Surya",
                    subtitle = "Kosakata 能源, 新能源, 太阳能",
                    grammarNote = "Latihan percakapan sehari-hari untuk 能源, 新能源, 太阳能.",
                    newWords = listOf(
                        Word("w222_1", "能源", "néngyuán", "sumber energi", "Kosakata", "开发清洁能源是全球共同的趋势", "Kāifā qīngjié néngyuán shì quánqiú gòngtóng de qūshì", "Mengembangkan energi bersih adalah tren bersama dunia."),
                        Word("w222_2", "新能源", "xīnnéngyuán", "energi baru / terbarukan", "Kosakata", "屋顶安装了太阳能发电板非常省电", "Wūdǐng ānzhuāng le tàiyángnéng fādiànbǎn fēicháng shěngdiàn", "Atap rumah dipasang panel surya sehingga sangat hemat listrik."),
                        Word("w222_3", "太阳能", "tàiyángnéng", "tenaga surya", "Kosakata", "屋顶安装了太阳能发电板非常省电", "Wūdǐng ānzhuāng le tàiyángnéng fādiànbǎn fēicháng shěngdiàn", "Atap rumah dipasang panel surya sehingga sangat hemat listrik.")
                    ),
                    exercises = bab222Stage1Part1Exercises,
                    exercisesPart1 = bab222Stage1Part1Exercises,
                    exercisesPart2 = bab222Stage1Part2Exercises
                ),
                Lesson(
                    id = "u222_l2",
                    title = "Listrik, Sumber Daya & Pembangkit Listrik",
                    subtitle = "Kosakata 电力, 电源, 发电",
                    grammarNote = "Latihan percakapan sehari-hari untuk 电力, 电源, 发电.",
                    newWords = listOf(
                        Word("w222_4", "电力", "diànlì", "tenaga listrik", "Kosakata", "夏天用电高峰期要保障城市电力供应", "Xiàtiān yòngdiàn gāofēngqī yào bǎozhàng chéngshì diànlì gōngyìng", "Puncak pemakaian listrik musim panas harus jamin pasokan listrik kota."),
                        Word("w222_5", "电源", "diànyuán", "sumber daya listrik / power", "Kosakata", "山坡上的大风车正在利用风力发电", "Shānpō shàng de dà fēngchē zhèngzài lìyòng fēnglì fādiàn", "Kincir angin besar di lereng bukit sedang membangkitkan listrik."),
                        Word("w222_6", "发电", "fādiàn", "membangkitkan listrik", "Kosakata", "山坡上的大风车正在利用风力发电", "Shānpō shàng de dà fēngchē zhèngzài lìyòng fēnglì fādiàn", "Kincir angin besar di lereng bukit sedang membangkitkan listrik.")
                    ),
                    exercises = bab222Stage2Part1Exercises,
                    exercisesPart1 = bab222Stage2Part1Exercises,
                    exercisesPart2 = bab222Stage2Part2Exercises
                ),
                Lesson(
                    id = "u222_l3",
                    title = "Hemat Energi, Tenaga Angin & Energi",
                    subtitle = "Kosakata 节能, 风力, 能量",
                    grammarNote = "Latihan percakapan sehari-hari untuk 节能, 风力, 能量.",
                    newWords = listOf(
                        Word("w222_7", "节能", "jiénéng", "hemat energi", "Kosakata", "买家电时我优先选择一级节能产品", "Mǎi jiādiàn shí wǒ yōuxiān xuǎnzé yījí jiénéng chǎnpǐn", "Saat beli elektronik saya utamakan produk hemat energi kelas satu."),
                        Word("w222_8", "风力", "fēnglì", "tenaga angin / kekuatan angin", "Kosakata", "吃一顿营养早餐能为一天补充能量", "Chī yí dùn yíngyǎng zǎocān néng wèi yì tiān bǔchōng néngliàng", "Makan sarapan bergizi bisa mengisi energi untuk seharian."),
                        Word("w222_9", "能量", "néngliàng", "energi / tenaga", "Kosakata", "吃一顿营养早餐能为一天补充能量", "Chī yí dùn yíngyǎng zǎocān néng wèi yì tiān bǔchōng néngliàng", "Makan sarapan bergizi bisa mengisi energi untuk seharian.")
                    ),
                    exercises = bab222Stage3Part1Exercises,
                    exercisesPart1 = bab222Stage3Part1Exercises,
                    exercisesPart2 = bab222Stage3Part2Exercises
                ),
                Lesson(
                    id = "u222_l4",
                    title = "Minyak Bumi, Bahan Bakar & Cadangan",
                    subtitle = "Kosakata 石油, 燃料, 备用",
                    grammarNote = "Latihan percakapan sehari-hari untuk 石油, 燃料, 备用.",
                    newWords = listOf(
                        Word("w222_10", "石油", "shíyóu", "minyak bumi", "Kosakata", "石油是现代工业非常重要的基础原料", "Shíyóu shì xiàndài gōngyè fēicháng zhòngyào de jīchǔ yuánliào", "Minyak bumi adalah bahan baku dasar sangat penting bagi industri modern."),
                        Word("w222_11", "燃料", "ránliào", "bahan bakar", "Kosakata", "我在背包里放了一块备用充电宝", "Wǒ zài bēibāo lǐ fàng le yí kuài bèiyòng chōngdiànbǎo", "Saya menaruh satu powerbank cadangan di dalam ransel."),
                        Word("w222_12", "备用", "bèiyòng", "cadangan / untuk jaga-jaga", "Kosakata", "我在背包里放了一块备用充电宝", "Wǒ zài bēibāo lǐ fàng le yí kuài bèiyòng chōngdiànbǎo", "Saya menaruh satu powerbank cadangan di dalam ransel.")
                    ),
                    exercises = bab222Stage4Part1Exercises,
                    exercisesPart1 = bab222Stage4Part1Exercises,
                    exercisesPart2 = bab222Stage4Part2Exercises
                ),
                Lesson(
                    id = "u222_l5",
                    title = "Pengadaan, Menerima Saran & Tabungan",
                    subtitle = "Kosakata 采购, 采纳, 储蓄",
                    grammarNote = "Latihan percakapan sehari-hari untuk 采购, 采纳, 储蓄.",
                    newWords = listOf(
                        Word("w222_13", "采购", "cǎigòu", "pengadaan / belanja borongan", "Kosakata", "春节前超市正在大量采购年货", "Chūnjié qián chāoshì zhèngzài dàliàng cǎigòu niánhuò", "Menjelang Imlek supermarket melakukan pengadaan barang besar-besaran."),
                        Word("w222_14", "采纳", "cǎinà", "menerima / mengadopsi (saran)", "Kosakata", "养成每月定期储蓄的习惯很重要", "Yǎngchéng měi yuè dìngqī chǔxù de xíguàn hěn zhòngyào", "Membentuk kebiasaan menabung rutin setiap bulan sangat penting."),
                        Word("w222_15", "储蓄", "chǔxù", "tabungan / menabung", "Kosakata", "养成每月定期储蓄的习惯很重要", "Yǎngchéng měi yuè dìngqī chǔxù de xíguàn hěn zhòngyào", "Membentuk kebiasaan menabung rutin setiap bulan sangat penting.")
                    ),
                    exercises = bab222Stage5Part1Exercises,
                    exercisesPart1 = bab222Stage5Part1Exercises,
                    exercisesPart2 = bab222Stage5Part2Exercises
                ),
                Lesson(
                    id = "u222_l6",
                    title = "Berasal Dari, Intensitas & Pengaruh",
                    subtitle = "Kosakata 源于, 力度, 势力",
                    grammarNote = "Latihan percakapan sehari-hari untuk 源于, 力度, 势力.",
                    newWords = listOf(
                        Word("w222_16", "源于", "yuányú", "berasal dari / bersumber dari", "Kosakata", "许多优秀的艺术灵感都源于日常生活", "Xǔduō yōuxiù de yìshù línggǎn dōu yuányú rìcháng shēnghuó", "Banyak inspirasi seni hebat bersumber dari kehidupan sehari-hari."),
                        Word("w222_17", "力度", "lìdù", "kekuatan / intensitas", "Kosakata", "历史书里介绍了古代各方势力的演变", "Lìshǐ shū lǐ jièshào le gǔdài gè fāng shìlì de yǎnbiàn", "Buku sejarah menjelaskan perkembangan berbagai kekuatan zaman kuno."),
                        Word("w222_18", "势力", "shìlì", "kekuatan pengaruh / kubu", "Kosakata", "历史书里介绍了古代各方势力的演变", "Lìshǐ shū lǐ jièshào le gǔdài gè fāng shìlì de yǎnbiàn", "Buku sejarah menjelaskan perkembangan berbagai kekuatan zaman kuno.")
                    ),
                    exercises = bab222Stage6Part1Exercises,
                    exercisesPart1 = bab222Stage6Part1Exercises,
                    exercisesPart2 = bab222Stage6Part2Exercises
                ),
                Lesson(
                    id = "u222_l7",
                    title = "Ganti Kendaraan / Mundur & Keripik Kentang",
                    subtitle = "Kosakata 倒车, 薯片",
                    grammarNote = "Latihan percakapan sehari-hari untuk 倒车, 薯片.",
                    newWords = listOf(
                        Word("w222_19", "倒车", "dǎochē", "ganti kendaraan / transit", "Kosakata", "去博物馆坐地铁很方便不用倒车", "Qù bówùguǎn zuò dìtiě hěn fāngbiàn búyòng dǎochē", "Ke museum naik MRT sangat praktis tidak perlu transit."),
                        Word("w222_20", "薯片", "shǔpiàn", "keripik kentang", "Kosakata", "我们得在下一站下车倒车换乘三号线", "Wǒmen děi zài xiàyízhàn xiàchē dǎochē huànchéng sān hào xiàn", "Kita harus turun di stasiun berikutnya untuk transit jalur tiga.")
                    ),
                    exercises = bab222Stage7Part1Exercises,
                    exercisesPart1 = bab222Stage7Part1Exercises,
                    exercisesPart2 = bab222Stage7Part2Exercises
                )
            )
        ),
        // BAB 223: Fisika Materi, Kimia, Suhu & Reaksi Alam
        UnitCourse(
            id = "unit_223",
            unitNumber = 223,
            title = "Fisika Materi, Kimia, Suhu & Reaksi Alam",
            subtitle = "Logam, unsur, mencair, suhu ruang, konversi energi, dan reaksi alam tingkat HSK 6",
            bannerTitle = "Fisika & Materi",
            emoji = "⚗️",
            level = "Level 223 (HSK 6)",
            story = stories.getOrElse(222) { stories.first() },
            nodes = listOf(
                PathNode("u223_n1", "Unsur, Logam & Emas", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u223_l1"),
                PathNode("u223_n2", "Mencair, Suhu Ruang & Basi / Berubah Mutu", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u223_l2"),
                PathNode("u223_n3", "Konversi, Performa & Tumbuh Kembang", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u223_l3"),
                PathNode("u223_n4", "Memicu Semangat, Menginspirasi & Rasional", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u223_l4"),
                PathNode("u223_n5", "Otak / Akal, Kualitas Diri & Sederhana", Color(0xFF7C3AED), NodeIconType.CAP, isCompleted = false, lessonId = "u223_l5"),
                PathNode("u223_n6", "Kerabat, Shio / Termasuk & Lengan Baju", Color(0xFF7C3AED), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u223_l6"),
                PathNode("u223_n7", "Singa & Bakcang (Zongzi)", Color(0xFF7C3AED), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u223_l7"),
                PathNode("u223_n8", "Kuis Cerita Bab 223", Color(0xFF7C3AED), NodeIconType.BOOK, isCompleted = false, lessonId = "u223_l1"),
                PathNode("u223_n9", "Review & Checkpoint Bab 223", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u223_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u223_l1",
                    title = "Unsur, Logam & Emas",
                    subtitle = "Kosakata 元素, 金属, 金子",
                    grammarNote = "Latihan percakapan sehari-hari untuk 元素, 金属, 金子.",
                    newWords = listOf(
                        Word("w223_1", "元素", "yuánsù", "unsur / elemen", "Kosakata", "这套服装巧妙融合了许多传统文化元素", "Zhètào fúzhuāng qiǎomiào rónghé le xǔduō chuántǒng wénhuà yuánsù", "Busana ini memadukan banyak unsur budaya tradisional dengan cerdik."),
                        Word("w223_2", "金属", "jīnshǔ", "logam", "Kosakata", "俗话说是金子总会发光的", "Súhuà shuō shì jīnzi zǒnghuì fāguāng de", "Pepatah bilang emas pasti akan selalu bersinar."),
                        Word("w223_3", "金子", "jīnzi", "emas", "Kosakata", "俗话说是金子总会发光的", "Súhuà shuō shì jīnzi zǒnghuì fāguāng de", "Pepatah bilang emas pasti akan selalu bersinar.")
                    ),
                    exercises = bab223Stage1Part1Exercises,
                    exercisesPart1 = bab223Stage1Part1Exercises,
                    exercisesPart2 = bab223Stage1Part2Exercises
                ),
                Lesson(
                    id = "u223_l2",
                    title = "Mencair, Suhu Ruang & Basi / Berubah Mutu",
                    subtitle = "Kosakata 融化, 常温, 变质",
                    grammarNote = "Latihan percakapan sehari-hari untuk 融化, 常温, 变质.",
                    newWords = listOf(
                        Word("w223_4", "融化", "rónghuà", "mencair / meleleh", "Kosakata", "天气转暖山上的积雪开始慢慢融化", "Tiānqì zhuǎnnuǎn shānshàng de jīxuě kāishǐ mànmàn rónghuà", "Cuaca menghangat, salju di gunung mulai perlahan mencair."),
                        Word("w223_5", "常温", "chángwēn", "suhu ruang", "Kosakata", "夏天剩菜要及时放进冰箱防止变质", "Xiàtiān shèngcài yào jíshí fàngjìn bīngxiāng fángzhǐ biànzhì", "Musim panas sisa makanan harus segera masuk kulkas agar tidak basi."),
                        Word("w223_6", "变质", "biànzhì", "basi / rusak mutunya", "Kosakata", "夏天剩菜要及时放进冰箱防止变质", "Xiàtiān shèngcài yào jíshí fàngjìn bīngxiāng fángzhǐ biànzhì", "Musim panas sisa makanan harus segera masuk kulkas agar tidak basi.")
                    ),
                    exercises = bab223Stage2Part1Exercises,
                    exercisesPart1 = bab223Stage2Part1Exercises,
                    exercisesPart2 = bab223Stage2Part2Exercises
                ),
                Lesson(
                    id = "u223_l3",
                    title = "Konversi, Performa & Tumbuh Kembang",
                    subtitle = "Kosakata 转换, 性能, 发育",
                    grammarNote = "Latihan percakapan sehari-hari untuk 转换, 性能, 发育.",
                    newWords = listOf(
                        Word("w223_7", "转换", "zhuǎnhuàn", "mengonversi / mengganti", "Kosakata", "出国旅行记得带上万能电源转换插头", "Chūguó lǚxíng jìde dài shàng wànnéng diànyuán zhuǎnhuàn chātóu", "Bepergian ke luar negeri ingat bawa adaptor colokan universal."),
                        Word("w223_8", "性能", "xìngnéng", "performa / kinerja (mesin/alat)", "Kosakata", "充足的营养对青少年身体发育很关键", "Chōngzú de yíngyǎng duì qīngshàonián shēntǐ fāyù hěn guānjiàn", "Gizi cukup sangat krusial bagi tumbuh kembang fisik remaja."),
                        Word("w223_9", "发育", "fāyù", "tumbuh kembang", "Kosakata", "充足的营养对青少年身体发育很关键", "Chōngzú de yíngyǎng duì qīngshàonián shēntǐ fāyù hěn guānjiàn", "Gizi cukup sangat krusial bagi tumbuh kembang fisik remaja.")
                    ),
                    exercises = bab223Stage3Part1Exercises,
                    exercisesPart1 = bab223Stage3Part1Exercises,
                    exercisesPart2 = bab223Stage3Part2Exercises
                ),
                Lesson(
                    id = "u223_l4",
                    title = "Memicu Semangat, Menginspirasi & Rasional",
                    subtitle = "Kosakata 激发, 启发, 理性",
                    grammarNote = "Latihan percakapan sehari-hari untuk 激发, 启发, 理性.",
                    newWords = listOf(
                        Word("w223_10", "激发", "jīfā", "membangkitkan / memicu", "Kosakata", "有趣的实验激发了孩子们对科学的热爱", "Yǒuqùde shíyàn jīfā le háizi men duì kēxué de rè’ài", "Eksperimen seru membangkitkan kecintaan anak-anak pada sains."),
                        Word("w223_11", "启发", "qǐfā", "menginspirasi / mencerahkan", "Kosakata", "面对促销活动我们应该保持理性消费", "Miànduì cùxiāo huódòng wǒmen yīnggāi bǎochí lǐxìng xiāofèi", "Menghadapi promo diskon kita harus tetap berbelanja rasional."),
                        Word("w223_12", "理性", "lǐxìng", "rasional / logis", "Kosakata", "面对促销活动我们应该保持理性消费", "Miànduì cùxiāo huódòng wǒmen yīnggāi bǎochí lǐxìng xiāofèi", "Menghadapi promo diskon kita harus tetap berbelanja rasional.")
                    ),
                    exercises = bab223Stage4Part1Exercises,
                    exercisesPart1 = bab223Stage4Part1Exercises,
                    exercisesPart2 = bab223Stage4Part2Exercises
                ),
                Lesson(
                    id = "u223_l5",
                    title = "Otak / Akal, Kualitas Diri & Sederhana",
                    subtitle = "Kosakata 脑子, 素质, 朴素",
                    grammarNote = "Latihan percakapan sehari-hari untuk 脑子, 素质, 朴素.",
                    newWords = listOf(
                        Word("w223_13", "脑子", "nǎozi", "otak / pikiran", "Kosakata", "多做思考题可以让脑子保持灵活", "Duō zuò sīkǎotí kěyǐ ràng nǎozi bǎochí línghuó", "Sering mengerjakan soal logika membuat otak tetap gesit."),
                        Word("w223_14", "素质", "sùzhì", "kualitas diri / karakter", "Kosakata", "老教授生活非常朴素从不追求奢华", "Lǎo jiàoshòu shēnghuó fēicháng pǔsù cóng bù zhuīqiú shēhuá", "Profesor senior itu hidup sangat sederhana tidak mengejar kemewahan."),
                        Word("w223_15", "朴素", "pǔsù", "sederhana / bersahaja", "Kosakata", "老教授生活非常朴素从不追求奢华", "Lǎo jiàoshòu shēnghuó fēicháng pǔsù cóng bù zhuīqiú shēhuá", "Profesor senior itu hidup sangat sederhana tidak mengejar kemewahan.")
                    ),
                    exercises = bab223Stage5Part1Exercises,
                    exercisesPart1 = bab223Stage5Part1Exercises,
                    exercisesPart2 = bab223Stage5Part2Exercises
                ),
                Lesson(
                    id = "u223_l6",
                    title = "Kerabat, Shio / Termasuk & Lengan Baju",
                    subtitle = "Kosakata 亲属, 属, 袖子",
                    grammarNote = "Latihan percakapan sehari-hari untuk 亲属, 属, 袖子.",
                    newWords = listOf(
                        Word("w223_16", "亲属", "qīnshǔ", "kerabat / sanak saudara", "Kosakata", "填写紧急联系人时可以写直系亲属", "Tiánxiě jǐnjí liánxìrén shí kěyǐ xiě zhíxì qīnshǔ", "Saat mengisi kontak darurat bisa tulis kerabat dekat."),
                        Word("w223_17", "属", "shǔ", "bershio / termasuk golongan", "Kosakata", "洗手前记得把衬衫袖子挽起来", "Xǐshǒu qián jìde bǎ chènshān xiùzi wǎn qǐlái", "Sebelum cuci tangan ingat gulung lengan kemeja."),
                        Word("w223_18", "袖子", "xiùzi", "lengan baju", "Kosakata", "洗手前记得把衬衫袖子挽起来", "Xǐshǒu qián jìde bǎ chènshān xiùzi wǎn qǐlái", "Sebelum cuci tangan ingat gulung lengan kemeja.")
                    ),
                    exercises = bab223Stage6Part1Exercises,
                    exercisesPart1 = bab223Stage6Part1Exercises,
                    exercisesPart2 = bab223Stage6Part2Exercises
                ),
                Lesson(
                    id = "u223_l7",
                    title = "Singa & Bakcang (Zongzi)",
                    subtitle = "Kosakata 狮子, 粽子",
                    grammarNote = "Latihan percakapan sehari-hari untuk 狮子, 粽子.",
                    newWords = listOf(
                        Word("w223_19", "狮子", "shīzi", "singa", "Kosakata", "动物园里的雄狮子看起来非常威风", "Dòngwùyuán lǐ de xióng shīzi kànqǐlái fēicháng wēifēng", "Singa jantan di kebun binatang tampak sangat gagah."),
                        Word("w223_20", "粽子", "zòngzi", "bakcang (Zongzi)", "Kosakata", "春节庙会上的舞狮子表演特别热闹", "Chūnjié miàohuì shàng de wǔ shīzi biǎoyǎn tèbié rènao", "Pertunjukan barongsai di bazar Imlek sangat meriah.")
                    ),
                    exercises = bab223Stage7Part1Exercises,
                    exercisesPart1 = bab223Stage7Part1Exercises,
                    exercisesPart2 = bab223Stage7Part2Exercises
                )
            )
        ),
        // BAB 224: Bencana, Krisis Alam, Evakuasi & Pemulihan
        UnitCourse(
            id = "unit_224",
            unitNumber = 224,
            title = "Bencana, Krisis Alam, Evakuasi & Pemulihan",
            subtitle = "Banjir, kebakaran, tim penyelamat, daerah bencana, dan rekonstruksi tingkat HSK 6",
            bannerTitle = "Bencana & Evakuasi",
            emoji = "🚒",
            level = "Level 224 (HSK 6)",
            story = stories.getOrElse(223) { stories.first() },
            nodes = listOf(
                PathNode("u224_n1", "Bencana, Bencana Alam & Daerah Bencana", Color(0xFFDC2626), NodeIconType.CAP, isCompleted = false, lessonId = "u224_l1"),
                PathNode("u224_n2", "Banjir, Kebakaran & Terendam", Color(0xFFDC2626), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u224_l2"),
                PathNode("u224_n3", "Penyelamatan, Tanggap Bencana & Terdampak", Color(0xFFDC2626), NodeIconType.CAP, isCompleted = false, lessonId = "u224_l3"),
                PathNode("u224_n4", "Membangun Kembali, Bencana & Membahayakan", Color(0xFFDC2626), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u224_l4"),
                PathNode("u224_n5", "Setelahnya, Tahap Akhir & Ke Depan", Color(0xFFDC2626), NodeIconType.CAP, isCompleted = false, lessonId = "u224_l5"),
                PathNode("u224_n6", "Mundur, Yang Kedua & Sesuai / Korespondensi", Color(0xFFDC2626), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u224_l6"),
                PathNode("u224_n7", "Rapuh & Perjalanan Waktu", Color(0xFFDC2626), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u224_l7"),
                PathNode("u224_n8", "Kuis Cerita Bab 224", Color(0xFFDC2626), NodeIconType.BOOK, isCompleted = false, lessonId = "u224_l1"),
                PathNode("u224_n9", "Review & Checkpoint Bab 224", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u224_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u224_l1",
                    title = "Bencana, Bencana Alam & Daerah Bencana",
                    subtitle = "Kosakata 灾害, 灾难, 灾区",
                    grammarNote = "Latihan percakapan sehari-hari untuk 灾害, 灾难, 灾区.",
                    newWords = listOf(
                        Word("w224_1", "灾害", "zāihài", "bencana alam", "Kosakata", "提前做好预警能减少自然灾害的损失", "Tíqián zuòhǎo yùjǐng néng jiǎnshǎo zìrán zāihài de sǔnshī", "Peringatan dini yang baik bisa mengurangi kerugian bencana alam."),
                        Word("w224_2", "灾难", "zāinàn", "malapetaka / bencana besar", "Kosakata", "大批救灾物资已经连夜运往灾区", "Dàpī jiùzāi wùzī yǐjīng liányè yùnwǎng zāiqū", "Bantuan logistik dalam jumlah besar sudah dikirim semalaman ke daerah bencana."),
                        Word("w224_3", "灾区", "zāiqū", "daerah bencana", "Kosakata", "大批救灾物资已经连夜运往灾区", "Dàpī jiùzāi wùzī yǐjīng liányè yùnwǎng zāiqū", "Bantuan logistik dalam jumlah besar sudah dikirim semalaman ke daerah bencana.")
                    ),
                    exercises = bab224Stage1Part1Exercises,
                    exercisesPart1 = bab224Stage1Part1Exercises,
                    exercisesPart2 = bab224Stage1Part2Exercises
                ),
                Lesson(
                    id = "u224_l2",
                    title = "Banjir, Kebakaran & Terendam",
                    subtitle = "Kosakata 洪水, 火灾, 淹",
                    grammarNote = "Latihan percakapan sehari-hari untuk 洪水, 火灾, 淹.",
                    newWords = listOf(
                        Word("w224_4", "洪水", "hóngshuǐ", "banjir bandang", "Kosakata", "连日暴雨导致河水上涨引发了洪水", "Liánrì bàoyǔ dǎozhì héshuǐ shàngzhǎng yǐnfā le hóngshuǐ", "Hujan deras berhari-hari membuat air sungai naik dan memicu banjir."),
                        Word("w224_5", "火灾", "huǒzāi", "kebakaran", "Kosakata", "昨晚雨太大低洼路段都被积水淹了", "Zuówǎn yǔ tài dà dīwā lùduàn dōu bèi jīshuǐ yān le", "Tadi malam hujan terlalu deras, jalan rendah terendam genangan air."),
                        Word("w224_6", "淹", "yān", "merendam / kebanjiran", "Kosakata", "昨晚雨太大低洼路段都被积水淹了", "Zuówǎn yǔ tài dà dīwā lùduàn dōu bèi jīshuǐ yān le", "Tadi malam hujan terlalu deras, jalan rendah terendam genangan air.")
                    ),
                    exercises = bab224Stage2Part1Exercises,
                    exercisesPart1 = bab224Stage2Part1Exercises,
                    exercisesPart2 = bab224Stage2Part2Exercises
                ),
                Lesson(
                    id = "u224_l3",
                    title = "Penyelamatan, Tanggap Bencana & Terdampak",
                    subtitle = "Kosakata 救援, 救灾, 受灾",
                    grammarNote = "Latihan percakapan sehari-hari untuk 救援, 救灾, 受灾.",
                    newWords = listOf(
                        Word("w224_7", "救援", "jiùyuán", "penyelamatan / tim SAR", "Kosakata", "专业救援队第一时间赶到了事故现场", "Zhuānyè jiùyuán duì dìyī shíjiān gǎndào le shìgù xiànchǎng", "Tim penyelamat profesional tiba di lokasi kejadian pada kesempatan pertama."),
                        Word("w224_8", "救灾", "jiùzāi", "penanggulangan bencana", "Kosakata", "政府妥善安置了所有受灾群众", "Zhèngfǔ tuǒshàn ānzhì le suǒyǒu shòuzāi qúnzhòng", "Pemerintah menampung semua warga terdampak bencana dengan baik."),
                        Word("w224_9", "受灾", "shòuzāi", "terdampak bencana", "Kosakata", "政府妥善安置了所有受灾群众", "Zhèngfǔ tuǒshàn ānzhì le suǒyǒu shòuzāi qúnzhòng", "Pemerintah menampung semua warga terdampak bencana dengan baik.")
                    ),
                    exercises = bab224Stage3Part1Exercises,
                    exercisesPart1 = bab224Stage3Part1Exercises,
                    exercisesPart2 = bab224Stage3Part2Exercises
                ),
                Lesson(
                    id = "u224_l4",
                    title = "Membangun Kembali, Bencana & Membahayakan",
                    subtitle = "Kosakata 重建, 灾, 害",
                    grammarNote = "Latihan percakapan sehari-hari untuk 重建, 灾, 害.",
                    newWords = listOf(
                        Word("w224_10", "重建", "chóngjiàn", "membangun kembali / rekonstruksi", "Kosakata", "在大家的帮助下家园很快开始了重建", "Zài dàjiā de bāngzhù xià jiāyuán hěnkuài kāishǐ le chóngjiàn", "Dengan bantuan semua orang pembangunan kembali kampung segera dimulai."),
                        Word("w224_11", "灾", "zāi", "bencana / musibah", "Kosakata", "熬夜太晚害我今天上午一直打瞌睡", "Áoyè tài wǎn hài wǒ jīntiān shàngwǔ yìzhí dǎkēshuì", "Begadang terlalu malam membuatku mengantuk terus pagi ini."),
                        Word("w224_12", "害", "hài", "merugikan / mencelakai / membuat", "Kosakata", "熬夜太晚害我今天上午一直打瞌睡", "Áoyè tài wǎn hài wǒ jīntiān shàngwǔ yìzhí dǎkēshuì", "Begadang terlalu malam membuatku mengantuk terus pagi ini.")
                    ),
                    exercises = bab224Stage4Part1Exercises,
                    exercisesPart1 = bab224Stage4Part1Exercises,
                    exercisesPart2 = bab224Stage4Part2Exercises
                ),
                Lesson(
                    id = "u224_l5",
                    title = "Setelahnya, Tahap Akhir & Ke Depan",
                    subtitle = "Kosakata 过后, 后期, 往后",
                    grammarNote = "Latihan percakapan sehari-hari untuk 过后, 后期, 往后.",
                    newWords = listOf(
                        Word("w224_13", "过后", "guòhòu", "setelah (kejadian)", "Kosakata", "暴雨过后空气格外清新凉爽", "Bàoyǔ guòhòu kōngqì géwài qīngxīn liángshuǎng", "Setelah hujan badai udara luar biasa segar dan sejuk."),
                        Word("w224_14", "后期", "hòuqī", "tahap akhir / pascaproduksi", "Kosakata", "往后我们一定要更注意身体健康", "Wǎnghòu wǒmen yídìng yào gèng zhùyì shēntǐ jiànkāng", "Ke depannya kita harus lebih memperhatikan kesehatan tubuh."),
                        Word("w224_15", "往后", "wǎnghòu", "ke depannya / mundur", "Kosakata", "往后我们一定要更注意身体健康", "Wǎnghòu wǒmen yídìng yào gèng zhùyì shēntǐ jiànkāng", "Ke depannya kita harus lebih memperhatikan kesehatan tubuh.")
                    ),
                    exercises = bab224Stage5Part1Exercises,
                    exercisesPart1 = bab224Stage5Part1Exercises,
                    exercisesPart2 = bab224Stage5Part2Exercises
                ),
                Lesson(
                    id = "u224_l6",
                    title = "Mundur, Yang Kedua & Sesuai / Korespondensi",
                    subtitle = "Kosakata 后退, 后者, 对应",
                    grammarNote = "Latihan percakapan sehari-hari untuk 后退, 后者, 对应.",
                    newWords = listOf(
                        Word("w224_16", "后退", "hòutuì", "mundur", "Kosakata", "面对困难绝不能后退要迎难而上", "Miànduì kùnnan jué bùnéng hòutuì yào yíngnán’érshàng", "Menghadapi kesulitan tak boleh mundur, harus berani maju."),
                        Word("w224_17", "后者", "hòuzhě", "yang terakhir disebut / yang kedua", "Kosakata", "请把每个单词和对应的解释连起来", "Qǐng bǎ měi gè dāncí hé duìyìng de jiěshì lián qǐlái", "Tolong hubungkan setiap kosakata dengan arti yang sesuai."),
                        Word("w224_18", "对应", "duìyìng", "sesuai dengan / berkorespondensi", "Kosakata", "请把每个单词和对应的解释连起来", "Qǐng bǎ měi gè dāncí hé duìyìng de jiěshì lián qǐlái", "Tolong hubungkan setiap kosakata dengan arti yang sesuai.")
                    ),
                    exercises = bab224Stage6Part1Exercises,
                    exercisesPart1 = bab224Stage6Part1Exercises,
                    exercisesPart2 = bab224Stage6Part2Exercises
                ),
                Lesson(
                    id = "u224_l7",
                    title = "Rapuh & Perjalanan Waktu",
                    subtitle = "Kosakata 脆弱, 岁月",
                    grammarNote = "Latihan percakapan sehari-hari untuk 脆弱, 岁月.",
                    newWords = listOf(
                        Word("w224_19", "脆弱", "cuìruò", "rapuh / rentan", "Kosakata", "高原的生态环境非常脆弱需要细心保护", "Gāoyuán de shēngtài huánjìng fēicháng cuìruò xūyào xìxīn bǎohù", "Lingkungan ekologi dataran tinggi sangat rapuh perlu dijaga teliti."),
                        Word("w224_20", "岁月", "suìyuè", "tahun-tahun / perjalanan waktu", "Kosakata", "人在生病的时候内心往往比较脆弱", "Rén zài shēngbìng de shíhou nèixīn wǎngwǎng bǐjiào cuìruò", "Saat sedang sakit hati seseorang sering kali lebih rapuh.")
                    ),
                    exercises = bab224Stage7Part1Exercises,
                    exercisesPart1 = bab224Stage7Part1Exercises,
                    exercisesPart2 = bab224Stage7Part2Exercises
                )
            )
        ),
        // BAB 225: Lanskap, Pemandangan Mempesona & Harmoni Alam
        UnitCourse(
            id = "unit_225",
            unitNumber = 225,
            title = "Lanskap, Pemandangan Mempesona & Harmoni Alam",
            subtitle = "Panorama indah, wisata alam, taman klasik, cahaya bulan, dan ketenteraman tingkat HSK 6",
            bannerTitle = "Lanskap & Panorama",
            emoji = "🌅",
            level = "Level 225 (HSK 6)",
            story = stories.getOrElse(224) { stories.first() },
            nodes = listOf(
                PathNode("u225_n1", "Panorama, Lanskap & Pemandangan", Color(0xFF0D9488), NodeIconType.CAP, isCompleted = false, lessonId = "u225_l1"),
                PathNode("u225_n2", "Mempesona, Wisata & Tempat Bersejarah", Color(0xFF0D9488), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u225_l2"),
                PathNode("u225_n3", "Taman Klasik, Desa & Pagoda / Menara", Color(0xFF0D9488), NodeIconType.CAP, isCompleted = false, lessonId = "u225_l3"),
                PathNode("u225_n4", "Cahaya Bulan, Bercahaya & Waktu Berlalu", Color(0xFF0D9488), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u225_l4"),
                PathNode("u225_n5", "Selera / Visi, Adegan & Teliti", Color(0xFF0D9488), NodeIconType.CAP, isCompleted = false, lessonId = "u225_l5"),
                PathNode("u225_n6", "Mengganggu, Menghalangi & Menaburkan", Color(0xFF0D9488), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u225_l6"),
                PathNode("u225_n7", "Sawah / Ladang & Atletik", Color(0xFF0D9488), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u225_l7"),
                PathNode("u225_n8", "Kuis Cerita Bab 225", Color(0xFF0D9488), NodeIconType.BOOK, isCompleted = false, lessonId = "u225_l1"),
                PathNode("u225_n9", "Review & Checkpoint Bab 225", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u225_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u225_l1",
                    title = "Panorama, Lanskap & Pemandangan",
                    subtitle = "Kosakata 风光, 景观, 景象",
                    grammarNote = "Latihan percakapan sehari-hari untuk 风光, 景观, 景象.",
                    newWords = listOf(
                        Word("w225_1", "风光", "fēngguāng", "pemandangan alam / panorama", "Kosakata", "秋天的香山满山红叶风光无限", "Qiūtiān de Xiāngshān mǎnshān hóngyè fēngguāng wúxiàn", "Bukit Xiangshan di musim gugur penuh daun merah, panoramanya tiada tara."),
                        Word("w225_2", "景观", "jǐngguān", "lanskap / pemandangan khas", "Kosakata", "清晨的菜市场一片热闹繁忙的景象", "Qīngchén de càishìchǎng yípiàn rènao fánmáng de jǐngxiàng", "Pasar pagi tampak ramai dan penuh kesibukan."),
                        Word("w225_3", "景象", "jǐngxiàng", "pemandangan / suasana tampak", "Kosakata", "清晨的菜市场一片热闹繁忙的景象", "Qīngchén de càishìchǎng yípiàn rènao fánmáng de jǐngxiàng", "Pasar pagi tampak ramai dan penuh kesibukan.")
                    ),
                    exercises = bab225Stage1Part1Exercises,
                    exercisesPart1 = bab225Stage1Part1Exercises,
                    exercisesPart2 = bab225Stage1Part2Exercises
                ),
                Lesson(
                    id = "u225_l2",
                    title = "Mempesona, Wisata & Tempat Bersejarah",
                    subtitle = "Kosakata 迷人, 观光, 名胜",
                    grammarNote = "Latihan percakapan sehari-hari untuk 迷人, 观光, 名胜.",
                    newWords = listOf(
                        Word("w225_4", "迷人", "mírén", "mempesona / menawan", "Kosakata", "傍晚海边的日落景色真是太迷人了", "Bàngwǎn hǎibiān de rìluò jǐngsè zhēnshì tài mírén le", "Pemandangan matahari terbenam di pantai sore hari sungguh mempesona."),
                        Word("w225_5", "观光", "guānguāng", "berwisata / melihat pemandangan", "Kosakata", "北京有许多历史悠久的名胜古迹", "Běijīng yǒu xǔduō lìshǐ yōujiǔ de míngshèng gǔjì", "Beijing memiliki banyak tempat wisata bersejarah."),
                        Word("w225_6", "名胜", "míngshèng", "tempat wisata terkenal", "Kosakata", "北京有许多历史悠久的名胜古迹", "Běijīng yǒu xǔduō lìshǐ yōujiǔ de míngshèng gǔjì", "Beijing memiliki banyak tempat wisata bersejarah.")
                    ),
                    exercises = bab225Stage2Part1Exercises,
                    exercisesPart1 = bab225Stage2Part1Exercises,
                    exercisesPart2 = bab225Stage2Part2Exercises
                ),
                Lesson(
                    id = "u225_l3",
                    title = "Taman Klasik, Desa & Pagoda / Menara",
                    subtitle = "Kosakata 园林, 村庄, 塔",
                    grammarNote = "Latihan percakapan sehari-hari untuk 园林, 村庄, 塔.",
                    newWords = listOf(
                        Word("w225_7", "园林", "yuánlín", "taman klasik", "Kosakata", "苏州的古典园林设计得精巧雅致", "Sūzhōu de gǔdiǎn yuánlín shèjì de jīngqiǎo yǎzhì", "Taman klasik Suzhou dirancang sangat halus dan elegan."),
                        Word("w225_8", "村庄", "cūnzhuāng", "desa / perkampungan", "Kosakata", "站在电视塔顶层可以俯瞰全城夜景", "Zhàn zài diànshì tǎ dǐngcéng kěyǐ fǔkàn quánchéng yèjǐng", "Berdiri di puncak menara TV bisa memandang gemerlap malam seluruh kota."),
                        Word("w225_9", "塔", "tǎ", "pagoda / menara", "Kosakata", "站在电视塔顶层可以俯瞰全城夜景", "Zhàn zài diànshì tǎ dǐngcéng kěyǐ fǔkàn quánchéng yèjǐng", "Berdiri di puncak menara TV bisa memandang gemerlap malam seluruh kota.")
                    ),
                    exercises = bab225Stage3Part1Exercises,
                    exercisesPart1 = bab225Stage3Part1Exercises,
                    exercisesPart2 = bab225Stage3Part2Exercises
                ),
                Lesson(
                    id = "u225_l4",
                    title = "Cahaya Bulan, Bercahaya & Waktu Berlalu",
                    subtitle = "Kosakata 月光, 发光, 时光",
                    grammarNote = "Latihan percakapan sehari-hari untuk 月光, 发光, 时光.",
                    newWords = listOf(
                        Word("w225_10", "月光", "yuèguāng", "cahaya bulan", "Kosakata", "柔和的月光洒在安静的湖面上", "Róuhé de yuèguāng sǎ zài ānjìng de húmiàn shàng", "Cahaya bulan yang lembut menyinari permukaan danau yang tenang."),
                        Word("w225_11", "发光", "fāguāng", "bersinar / bercahaya", "Kosakata", "和老朋友喝茶聊天的时光总是过得很快", "Hé lǎopéngyou hēchá liáotiān de shíguāng zǒngshì guò de hěn kuài", "Waktu minum teh dan mengobrol dengan teman lama selalu berlalu cepat."),
                        Word("w225_12", "时光", "shíguāng", "waktu / masa", "Kosakata", "和老朋友喝茶聊天的时光总是过得很快", "Hé lǎopéngyou hēchá liáotiān de shíguāng zǒngshì guò de hěn kuài", "Waktu minum teh dan mengobrol dengan teman lama selalu berlalu cepat.")
                    ),
                    exercises = bab225Stage4Part1Exercises,
                    exercisesPart1 = bab225Stage4Part1Exercises,
                    exercisesPart2 = bab225Stage4Part2Exercises
                ),
                Lesson(
                    id = "u225_l5",
                    title = "Selera / Visi, Adegan & Teliti",
                    subtitle = "Kosakata 眼光, 场景, 细致",
                    grammarNote = "Latihan percakapan sehari-hari untuk 眼光, 场景, 细致.",
                    newWords = listOf(
                        Word("w225_13", "眼光", "yǎnguāng", "selera / visi / pandangan", "Kosakata", "你挑礼物的眼光真好大家都很喜欢", "Nǐ tiāo lǐwù de yǎnguāng zhēn hǎo dàjiā dōu hěn xǐhuan", "Seleramu memilih hadiah sangat bagus, semua orang menyukainya."),
                        Word("w225_14", "场景", "chǎngjǐng", "adegan / latar suasana", "Kosakata", "她做财务工作非常细致从来没出过错", "Tā zuò cáiwù gōngzuò fēicháng xìzhì cónglái méi chūguò cuò", "Dia bekerja di keuangan sangat teliti, tidak pernah membuat kesalahan."),
                        Word("w225_15", "细致", "xìzhì", "teliti / halus / detail", "Kosakata", "她做财务工作非常细致从来没出过错", "Tā zuò cáiwù gōngzuò fēicháng xìzhì cónglái méi chūguò cuò", "Dia bekerja di keuangan sangat teliti, tidak pernah membuat kesalahan.")
                    ),
                    exercises = bab225Stage5Part1Exercises,
                    exercisesPart1 = bab225Stage5Part1Exercises,
                    exercisesPart2 = bab225Stage5Part2Exercises
                ),
                Lesson(
                    id = "u225_l6",
                    title = "Mengganggu, Menghalangi & Menaburkan",
                    subtitle = "Kosakata 干扰, 妨碍, 撒",
                    grammarNote = "Latihan percakapan sehari-hari untuk 干扰, 妨碍, 撒.",
                    newWords = listOf(
                        Word("w225_16", "干扰", "gānrǎo", "mengganggu / interferensi", "Kosakata", "学习时把手机调成静音减少外界干扰", "Xuéxí shí bǎ shǒujī tiáo chéng jìngyīn jiǎnshǎo wàijiè gānrǎo", "Saat belajar setel ponsel ke senyap untuk mengurangi gangguan luar."),
                        Word("w225_17", "妨碍", "fáng’ài", "menghalangi / mengganggu", "Kosakata", "面条出锅后撒一把葱花香味扑鼻", "Miàntiáo chūguō hòu sǎ yì bǎ cōnghuā xiāngwèi pūbí", "Setelah mie matang taburkan segenggam daun bawang, aromanya harum sekali."),
                        Word("w225_18", "撒", "sǎ", "menaburkan / menyebarkan", "Kosakata", "面条出锅后撒一把葱花香味扑鼻", "Miàntiáo chūguō hòu sǎ yì bǎ cōnghuā xiāngwèi pūbí", "Setelah mie matang taburkan segenggam daun bawang, aromanya harum sekali.")
                    ),
                    exercises = bab225Stage6Part1Exercises,
                    exercisesPart1 = bab225Stage6Part1Exercises,
                    exercisesPart2 = bab225Stage6Part2Exercises
                ),
                Lesson(
                    id = "u225_l7",
                    title = "Sawah / Ladang & Atletik",
                    subtitle = "Kosakata 田, 田径",
                    grammarNote = "Latihan percakapan sehari-hari untuk 田, 田径.",
                    newWords = listOf(
                        Word("w225_19", "田", "tián", "sawah / ladang", "Kosakata", "春天农民伯伯忙着在稻田里插秧", "Chūntiān nóngmín bóbo mángzhe zài dào tián lǐ chāyāng", "Musim semi pak tani sibuk menanam bibit padi di sawah."),
                        Word("w225_20", "田径", "tiánjìng", "atletik (lari/lompat/lempar)", "Kosakata", "这次运动会的田径项目竞争非常激烈", "Zhè cì yùndònghuì de tiánjìng xiàngmù jìngzhēng fēicháng jīliè", "Cabang atletik pekan olahraga kali ini persaingannya sangat ketat.")
                    ),
                    exercises = bab225Stage7Part1Exercises,
                    exercisesPart1 = bab225Stage7Part1Exercises,
                    exercisesPart2 = bab225Stage7Part2Exercises
                )
            )
        ),
        // BAB 226: Kecerdasan Buatan, Algoritma & Transformasi Digital
        UnitCourse(
            id = "unit_226",
            unitNumber = 226,
            title = "Kecerdasan Buatan, Algoritma & Transformasi Digital",
            subtitle = "AI, digitalisasi, simulasi, kecerdasan, dan era transformasi digital tingkat HSK 6",
            bannerTitle = "AI & Era Digital",
            emoji = "🤖",
            level = "Level 226 (HSK 6)",
            story = stories.getOrElse(225) { stories.first() },
            nodes = listOf(
                PathNode("u226_n1", "AI, Digitalisasi & Simulasi", Color(0xFF4F46E5), NodeIconType.CAP, isCompleted = false, lessonId = "u226_l1"),
                PathNode("u226_n2", "Kecerdasan, Jumlah & Frekuensi", Color(0xFF4F46E5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u226_l2"),
                PathNode("u226_n3", "Tiba, Belakangan & Hilir Mudik", Color(0xFF4F46E5), NodeIconType.CAP, isCompleted = false, lessonId = "u226_l3"),
                PathNode("u226_n4", "Hubungan Timbal Balik, Belum & Belum Pernah", Color(0xFF4F46E5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u226_l4"),
                PathNode("u226_n5", "Belum Tentu, Sudahlah & Terhitung", Color(0xFF4F46E5), NodeIconType.CAP, isCompleted = false, lessonId = "u226_l5"),
                PathNode("u226_n6", "Akhirnya, Usia & Tertegun / Tinggal", Color(0xFF4F46E5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u226_l6"),
                PathNode("u226_n7", "Lembap & Ronde (Tangyuan)", Color(0xFF4F46E5), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u226_l7"),
                PathNode("u226_n8", "Kuis Cerita Bab 226", Color(0xFF4F46E5), NodeIconType.BOOK, isCompleted = false, lessonId = "u226_l1"),
                PathNode("u226_n9", "Review & Checkpoint Bab 226", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u226_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u226_l1",
                    title = "AI, Digitalisasi & Simulasi",
                    subtitle = "Kosakata 人工智能, 数字化, 模拟",
                    grammarNote = "Latihan percakapan sehari-hari untuk 人工智能, 数字化, 模拟.",
                    newWords = listOf(
                        Word("w226_1", "人工智能", "réngōngzhìnéng", "kecerdasan buatan (AI)", "Kosakata", "人工智能正在深刻改变我们的工作方式", "Réngōngzhìnéng zhèngzài shēnkè gǎibiàn wǒmen de gōngzuò fāngshì", "Kecerdasan buatan sedang mengubah cara kerja kita secara mendalam."),
                        Word("w226_2", "数字化", "shùzìhuà", "digitalisasi", "Kosakata", "正式考试前我们先做两套模拟题", "Zhèngshì kǎoshì qián wǒmen xiān zuò liǎng tào mónǐ tí", "Sebelum ujian resmi kita kerjakan dulu dua set soal simulasi."),
                        Word("w226_3", "模拟", "mónǐ", "simulasi / meniru", "Kosakata", "正式考试前我们先做两套模拟题", "Zhèngshì kǎoshì qián wǒmen xiān zuò liǎng tào mónǐ tí", "Sebelum ujian resmi kita kerjakan dulu dua set soal simulasi.")
                    ),
                    exercises = bab226Stage1Part1Exercises,
                    exercisesPart1 = bab226Stage1Part1Exercises,
                    exercisesPart2 = bab226Stage1Part2Exercises
                ),
                Lesson(
                    id = "u226_l2",
                    title = "Kecerdasan, Jumlah & Frekuensi",
                    subtitle = "Kosakata 智力, 数目, 次数",
                    grammarNote = "Latihan percakapan sehari-hari untuk 智力, 数目, 次数.",
                    newWords = listOf(
                        Word("w226_4", "智力", "zhìlì", "kecerdasan / intelektualitas", "Kosakata", "下围棋是一项非常锻炼智力的运动", "Xià wéiqí shì yí xiàng fēicháng duànliàn zhìlì de yùndòng", "Bermain Go adalah kegiatan yang sangat melatih kecerdasan."),
                        Word("w226_5", "数目", "shùmù", "jumlah / angka", "Kosakata", "最近半年我去图书馆的次数明显增加了", "Zuì jìn bànnián wǒ qù túshūguǎn de cìshù míngxiǎn zēngjiā le", "Setengah tahun terakhir frekuensi saya ke perpustakaan meningkat jelas."),
                        Word("w226_6", "次数", "cìshù", "jumlah kali / frekuensi", "Kosakata", "最近半年我去图书馆的次数明显增加了", "Zuì jìn bànnián wǒ qù túshūguǎn de cìshù míngxiǎn zēngjiā le", "Setengah tahun terakhir frekuensi saya ke perpustakaan meningkat jelas.")
                    ),
                    exercises = bab226Stage2Part1Exercises,
                    exercisesPart1 = bab226Stage2Part1Exercises,
                    exercisesPart2 = bab226Stage2Part2Exercises
                ),
                Lesson(
                    id = "u226_l3",
                    title = "Tiba, Belakangan & Hilir Mudik",
                    subtitle = "Kosakata 来临, 近来, 来往",
                    grammarNote = "Latihan percakapan sehari-hari untuk 来临, 近来, 来往.",
                    newWords = listOf(
                        Word("w226_7", "来临", "láilín", "tiba / datang (era/musim)", "Kosakata", "随着春天的来临公园里百花盛开", "Suízhe chūntiān de láilín gōngyuán lǐ bǎihuā shèngkāi", "Seiring tibanya musim semi bunga-bunga mekar di taman."),
                        Word("w226_8", "近来", "jìnlái", "belakangan ini", "Kosakata", "过马路时一定要注意来往车辆", "Guò mǎlù shí yídìng yào zhùyì láiwǎng chēliàng", "Saat menyeberang jalan wajib perhatikan kendaraan lalu-lalang."),
                        Word("w226_9", "来往", "láiwǎng", "hilir mudik / berhubungan", "Kosakata", "过马路时一定要注意来往车辆", "Guò mǎlù shí yídìng yào zhùyì láiwǎng chēliàng", "Saat menyeberang jalan wajib perhatikan kendaraan lalu-lalang.")
                    ),
                    exercises = bab226Stage3Part1Exercises,
                    exercisesPart1 = bab226Stage3Part1Exercises,
                    exercisesPart2 = bab226Stage3Part2Exercises
                ),
                Lesson(
                    id = "u226_l4",
                    title = "Hubungan Timbal Balik, Belum & Belum Pernah",
                    subtitle = "Kosakata 往来, 未, 从未",
                    grammarNote = "Latihan percakapan sehari-hari untuk 往来, 未, 从未.",
                    newWords = listOf(
                        Word("w226_10", "往来", "wǎnglái", "hubungan timbal balik / kontak", "Kosakata", "两家公司的业务往来一直非常顺利", "Liǎng jiā gōngsī de yèwù wǎnglái yìzhí fēicháng shùnlì", "Hubungan bisnis kedua perusahaan selalu berjalan sangat lancar."),
                        Word("w226_11", "未", "wèi", "belum / tidak (formal)", "Kosakata", "我从未见过如此壮观的日出景色", "Wǒ cóngwèi jiànguo rúcǐ zhuàngguān de rìchū jǐngsè", "Saya belum pernah melihat pemandangan matahari terbit semegah ini."),
                        Word("w226_12", "从未", "cóngwèi", "belum pernah sama sekali", "Kosakata", "我从未见过如此壮观的日出景色", "Wǒ cóngwèi jiànguo rúcǐ zhuàngguān de rìchū jǐngsè", "Saya belum pernah melihat pemandangan matahari terbit semegah ini.")
                    ),
                    exercises = bab226Stage4Part1Exercises,
                    exercisesPart1 = bab226Stage4Part1Exercises,
                    exercisesPart2 = bab226Stage4Part2Exercises
                ),
                Lesson(
                    id = "u226_l5",
                    title = "Belum Tentu, Sudahlah & Terhitung",
                    subtitle = "Kosakata 未必, 算了, 算是",
                    grammarNote = "Latihan percakapan sehari-hari untuk 未必, 算了, 算是.",
                    newWords = listOf(
                        Word("w226_13", "未必", "wèibì", "belum tentu", "Kosakata", "价格最贵的产品未必最适合你", "Jiàgé zuì guì de chǎnpǐn wèibì zuì shìhé nǐ", "Produk termahal belum tentu paling cocok untukmu."),
                        Word("w226_14", "算了", "suànle", "sudahlah / lupakan saja", "Kosakata", "忙了一周这个项目总算算是告一段落了", "Máng le yì zhōu zhège xiàngmù zǒngsuàn suànshì gàoyíduànluò le", "Sibuk seminggu proyek ini akhirnya bisa dibilang selesai satu tahap."),
                        Word("w226_15", "算是", "suànshì", "terhitung / bisa dibilang", "Kosakata", "忙了一周这个项目总算算是告一段落了", "Máng le yì zhōu zhège xiàngmù zǒngsuàn suànshì gàoyíduànluò le", "Sibuk seminggu proyek ini akhirnya bisa dibilang selesai satu tahap.")
                    ),
                    exercises = bab226Stage5Part1Exercises,
                    exercisesPart1 = bab226Stage5Part1Exercises,
                    exercisesPart2 = bab226Stage5Part2Exercises
                ),
                Lesson(
                    id = "u226_l6",
                    title = "Akhirnya, Usia & Tertegun / Tinggal",
                    subtitle = "Kosakata 总算, 岁数, 呆",
                    grammarNote = "Latihan percakapan sehari-hari untuk 总算, 岁数, 呆.",
                    newWords = listOf(
                        Word("w226_16", "总算", "zǒngsuàn", "akhirnya (lega)", "Kosakata", "找了半天钥匙总算在沙发缝里找到了", "Zhǎo le bàntiān yàoshi zǒngsuàn zài shāfā fèng lǐ zhǎodào le", "Mencari lama akhirnya kunci ketemu di sela sofa."),
                        Word("w226_17", "岁数", "suìshu", "usia / umur", "Kosakata", "周末我只想呆在家里看看电影", "Zhōumò wǒ zhǐ xiǎng dāi zài jiālǐ kànkan diànyǐng", "Akhir pekan saya hanya ingin tinggal di rumah menonton film."),
                        Word("w226_18", "呆", "dāi", "tinggal sebentar / melamun", "Kosakata", "周末我只想呆在家里看看电影", "Zhōumò wǒ zhǐ xiǎng dāi zài jiālǐ kànkan diànyǐng", "Akhir pekan saya hanya ingin tinggal di rumah menonton film.")
                    ),
                    exercises = bab226Stage6Part1Exercises,
                    exercisesPart1 = bab226Stage6Part1Exercises,
                    exercisesPart2 = bab226Stage6Part2Exercises
                ),
                Lesson(
                    id = "u226_l7",
                    title = "Lembap & Ronde (Tangyuan)",
                    subtitle = "Kosakata 潮湿, 汤圆",
                    grammarNote = "Latihan percakapan sehari-hari untuk 潮湿, 汤圆.",
                    newWords = listOf(
                        Word("w226_19", "潮湿", "cháoshī", "lembap", "Kosakata", "南方梅雨季节空气非常潮湿", "Nánfāng méiyǔ jìjié kōngqì fēicháng cháoshī", "Musim hujan di selatan udaranya sangat lembap."),
                        Word("w226_20", "汤圆", "tāngyuán", "ronde / bola ketan (Tangyuan)", "Kosakata", "开一下除湿机房间就不会那么潮湿了", "Kāi yíxià chúshījī fángjiān jiù búhuì nàme cháoshī le", "Nyalakan dehumidifier agar kamar tidak terlalu lembap.")
                    ),
                    exercises = bab226Stage7Part1Exercises,
                    exercisesPart1 = bab226Stage7Part1Exercises,
                    exercisesPart2 = bab226Stage7Part2Exercises
                )
            )
        ),
        // BAB 227: Teknologi Tinggi, Riset Ilmiah & Terobosan Baru
        UnitCourse(
            id = "unit_227",
            unitNumber = 227,
            title = "Teknologi Tinggi, Riset Ilmiah & Terobosan Baru",
            subtitle = "Teknologi mutakhir, paten, terobosan, fokus riset, dan inovasi tingkat HSK 6",
            bannerTitle = "Teknologi & Paten",
            emoji = "🔬",
            level = "Level 227 (HSK 6)",
            story = stories.getOrElse(226) { stories.first() },
            nodes = listOf(
                PathNode("u227_n1", "Teknologi Tinggi, Terobosan & Paten", Color(0xFF2563EB), NodeIconType.CAP, isCompleted = false, lessonId = "u227_l1"),
                PathNode("u227_n2", "Fokus, Topik Riset & Topik Khusus", Color(0xFF2563EB), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u227_l2"),
                PathNode("u227_n3", "Model Terbaru, Segar & Baru Sama Sekali", Color(0xFF2563EB), NodeIconType.CAP, isCompleted = false, lessonId = "u227_l3"),
                PathNode("u227_n4", "Kelas Atas, Tingkat Tinggi & Fiksi Ilmiah", Color(0xFF2563EB), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u227_l4"),
                PathNode("u227_n5", "Cabang Ilmu, Diploma & Khusus", Color(0xFF2563EB), NodeIconType.CAP, isCompleted = false, lessonId = "u227_l5"),
                PathNode("u227_n6", "Konflik, Serangan & Semula / Awalnya", Color(0xFF2563EB), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u227_l6"),
                PathNode("u227_n7", "Ucapan Tahun Baru Imlek & Menteri", Color(0xFF2563EB), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u227_l7"),
                PathNode("u227_n8", "Kuis Cerita Bab 227", Color(0xFF2563EB), NodeIconType.BOOK, isCompleted = false, lessonId = "u227_l1"),
                PathNode("u227_n9", "Review & Checkpoint Bab 227", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u227_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u227_l1",
                    title = "Teknologi Tinggi, Terobosan & Paten",
                    subtitle = "Kosakata 高新技术, 突破, 专利",
                    grammarNote = "Latihan percakapan sehari-hari untuk 高新技术, 突破, 专利.",
                    newWords = listOf(
                        Word("w227_1", "高新技术", "gāoxīnjìshù", "teknologi tinggi / mutakhir", "Kosakata", "这个园区聚集了众多高新技术企业", "Zhège yuánqū jùjí le zhòngduō gāoxīnjìshù qǐyè", "Kawasan ini menghimpun banyak perusahaan teknologi tinggi."),
                        Word("w227_2", "突破", "tūpò", "terobosan / menembus", "Kosakata", "这项实用的新发明已经申请了国家专利", "Zhèxiàng shíyòng de xīn fāmíng yǐjīng shēnqǐng le guójiā zhuānlì", "Penemuan baru yang praktis ini sudah mengajukan hak paten nasional."),
                        Word("w227_3", "专利", "zhuānlì", "hak paten", "Kosakata", "这项实用的新发明已经申请了国家专利", "Zhèxiàng shíyòng de xīn fāmíng yǐjīng shēnqǐng le guójiā zhuānlì", "Penemuan baru yang praktis ini sudah mengajukan hak paten nasional.")
                    ),
                    exercises = bab227Stage1Part1Exercises,
                    exercisesPart1 = bab227Stage1Part1Exercises,
                    exercisesPart2 = bab227Stage1Part2Exercises
                ),
                Lesson(
                    id = "u227_l2",
                    title = "Fokus, Topik Riset & Topik Khusus",
                    subtitle = "Kosakata 专注, 课题, 专题",
                    grammarNote = "Latihan percakapan sehari-hari untuk 专注, 课题, 专题.",
                    newWords = listOf(
                        Word("w227_4", "专注", "zhuānzhù", "fokus penuh / berkonsentrasi", "Kosakata", "做事情时保持专注效率会高很多", "Zuò shìqing shí bǎochí zhuānzhù xiàolǜ huì gāo hěnduō", "Menjaga fokus saat bekerja membuat efisiensi jauh lebih tinggi."),
                        Word("w227_5", "课题", "kètí", "topik penelitian / proyek studi", "Kosakata", "电视台今晚会播出一期航天专题节目", "Diànshìtái jīnwǎn huì bōchū yì qī hángtiān zhuāntí jiémù", "Stasiun TV malam ini menayangkan program khusus antariksa."),
                        Word("w227_6", "专题", "zhuāntí", "topik khusus / tema spesifik", "Kosakata", "电视台今晚会播出一期航天专题节目", "Diànshìtái jīnwǎn huì bōchū yì qī hángtiān zhuāntí jiémù", "Stasiun TV malam ini menayangkan program khusus antariksa.")
                    ),
                    exercises = bab227Stage2Part1Exercises,
                    exercisesPart1 = bab227Stage2Part1Exercises,
                    exercisesPart2 = bab227Stage2Part2Exercises
                ),
                Lesson(
                    id = "u227_l3",
                    title = "Model Terbaru, Segar & Baru Sama Sekali",
                    subtitle = "Kosakata 新款, 新颖, 崭新",
                    grammarNote = "Latihan percakapan sehari-hari untuk 新款, 新颖, 崭新.",
                    newWords = listOf(
                        Word("w227_7", "新款", "xīnkuǎn", "model terbaru", "Kosakata", "这家品牌刚上市的新款耳机音质很棒", "Zhèjiā pǐnpái gāng shàngshì de xīnkuǎn ěrjī yīnzhì hěn bàng", "Earphone model terbaru merek ini kualitas suaranya sangat mantap."),
                        Word("w227_8", "新颖", "xīnyǐng", "segar / orisinal / inovatif", "Kosakata", "新学期开始了大家迎来了崭新的起点", "Xīn xuéqī kāishǐ le dàjiā yínglái le zhǎnxīn de qǐdiǎn", "Semester baru dimulai, semua menyambut titik awal yang baru."),
                        Word("w227_9", "崭新", "zhǎnxīn", "baru gres / serba baru", "Kosakata", "新学期开始了大家迎来了崭新的起点", "Xīn xuéqī kāishǐ le dàjiā yínglái le zhǎnxīn de qǐdiǎn", "Semester baru dimulai, semua menyambut titik awal yang baru.")
                    ),
                    exercises = bab227Stage3Part1Exercises,
                    exercisesPart1 = bab227Stage3Part1Exercises,
                    exercisesPart2 = bab227Stage3Part2Exercises
                ),
                Lesson(
                    id = "u227_l4",
                    title = "Kelas Atas, Tingkat Tinggi & Fiksi Ilmiah",
                    subtitle = "Kosakata 高端, 高层, 科幻",
                    grammarNote = "Latihan percakapan sehari-hari untuk 高端, 高层, 科幻.",
                    newWords = listOf(
                        Word("w227_10", "高端", "gāoduān", "kelas atas / high-end", "Kosakata", "这款高端智能手表支持多种运动模式", "Zhèkuǎn gāoduān zhìnéng shǒubiǎo zhīchí duōzhǒng yùndòng móshì", "Jam pintar kelas atas ini mendukung berbagai mode olahraga."),
                        Word("w227_11", "高层", "gāocéng", "tingkat tinggi / gedung tinggi", "Kosakata", "周末我和朋友一起去看了一部科幻大片", "Zhōumò wǒ hé péngyou yìqǐ qù kàn le yí bù kēhuàn dàpiàn", "Akhir pekan saya dan teman menonton film fiksi ilmiah besar."),
                        Word("w227_12", "科幻", "kēhuàn", "fiksi ilmiah (sci-fi)", "Kosakata", "周末我和朋友一起去看了一部科幻大片", "Zhōumò wǒ hé péngyou yìqǐ qù kàn le yí bù kēhuàn dàpiàn", "Akhir pekan saya dan teman menonton film fiksi ilmiah besar.")
                    ),
                    exercises = bab227Stage4Part1Exercises,
                    exercisesPart1 = bab227Stage4Part1Exercises,
                    exercisesPart2 = bab227Stage4Part2Exercises
                ),
                Lesson(
                    id = "u227_l5",
                    title = "Cabang Ilmu, Diploma & Khusus",
                    subtitle = "Kosakata 科, 专科, 特",
                    grammarNote = "Latihan percakapan sehari-hari untuk 科, 专科, 特.",
                    newWords = listOf(
                        Word("w227_13", "科", "kē", "jurusan / bidang ilmu / poli rumah sakit", "Kosakata", "请问眼科和牙科在医院几楼", "Qǐngwèn yǎnkē hé yá kē zài yīyuàn jǐ lóu", "Permisi poli mata dan poli gigi di rumah sakit lantai berapa?"),
                        Word("w227_14", "专科", "zhuānkē", "program diploma / spesialis", "Kosakata", "这家小店的牛肉面味道特香", "Zhèjiā xiǎodiàn de niúròumiàn wèidào tè xiāng", "Mie daging sapi kedai kecil ini rasanya sangat harum."),
                        Word("w227_15", "特", "tè", "khusus / sangat (lisan)", "Kosakata", "这家小店的牛肉面味道特香", "Zhèjiā xiǎodiàn de niúròumiàn wèidào tè xiāng", "Mie daging sapi kedai kecil ini rasanya sangat harum.")
                    ),
                    exercises = bab227Stage5Part1Exercises,
                    exercisesPart1 = bab227Stage5Part1Exercises,
                    exercisesPart2 = bab227Stage5Part2Exercises
                ),
                Lesson(
                    id = "u227_l6",
                    title = "Konflik, Serangan & Semula / Awalnya",
                    subtitle = "Kosakata 冲突, 攻击, 当初",
                    grammarNote = "Latihan percakapan sehari-hari untuk 冲突, 攻击, 当初.",
                    newWords = listOf(
                        Word("w227_16", "冲突", "chōngtū", "konflik / bentrok jadwal", "Kosakata", "抱歉这两个会议时间冲突了需要调整", "Bàoqiàn zhè liǎng gè huìyì shíjiān chōngtū le xūyào tiáozhěng", "Maaf jadwal kedua rapat ini bentrok, perlu disesuaikan."),
                        Word("w227_17", "攻击", "gōngjī", "menyerang / serangan siber", "Kosakata", "幸好当初听了你的建议选了这个专业", "Xìnghǎo dāngchū tīng le nǐ de jiànyì xuǎn le zhège zhuānyè", "Untung dulu mendengar saranmu memilih jurusan ini."),
                        Word("w227_18", "当初", "dāngchū", "pada awalnya / dulu", "Kosakata", "幸好当初听了你的建议选了这个专业", "Xìnghǎo dāngchū tīng le nǐ de jiànyì xuǎn le zhège zhuānyè", "Untung dulu mendengar saranmu memilih jurusan ini.")
                    ),
                    exercises = bab227Stage6Part1Exercises,
                    exercisesPart1 = bab227Stage6Part1Exercises,
                    exercisesPart2 = bab227Stage6Part2Exercises
                ),
                Lesson(
                    id = "u227_l7",
                    title = "Ucapan Tahun Baru Imlek & Menteri",
                    subtitle = "Kosakata 拜年, 大臣",
                    grammarNote = "Latihan percakapan sehari-hari untuk 拜年, 大臣.",
                    newWords = listOf(
                        Word("w227_19", "拜年", "bàinián", "mengucapkan selamat Tahun Baru Imlek", "Kosakata", "大年初一我们全家去给爷爷奶奶拜年", "Dàniánchūyī wǒmen quánjiā qù gěi yéye nǎinai bàinián", "Hari pertama Imlek sekeluarga pergi bersilaturahmi ke kakek nenek."),
                        Word("w227_20", "大臣", "dàchén", "menteri (era kerajaan)", "Kosakata", "现在大家习惯在微信里发语音拜年", "Xiànzài dàjiā xíguàn zài Wēixìn lǐ fā yǔyīn bàinián", "Sekarang semua biasa mengirim pesan suara ucapan Imlek di WeChat.")
                    ),
                    exercises = bab227Stage7Part1Exercises,
                    exercisesPart1 = bab227Stage7Part1Exercises,
                    exercisesPart2 = bab227Stage7Part2Exercises
                )
            )
        ),
        // BAB 228: Perangkat Keras, Mesin, Gangguan & Pemeliharaan
        UnitCourse(
            id = "unit_228",
            unitNumber = 228,
            title = "Perangkat Keras, Mesin, Gangguan & Pemeliharaan",
            subtitle = "Mesin, instrumen, gangguan teknis, garansi, dan pemeliharaan tingkat HSK 6",
            bannerTitle = "Mesin & Perawatan",
            emoji = "⚙️",
            level = "Level 228 (HSK 6)",
            story = stories.getOrElse(227) { stories.first() },
            nodes = listOf(
                PathNode("u228_n1", "Mesin, Instrumen & Perlengkapan", Color(0xFF475569), NodeIconType.CAP, isCompleted = false, lessonId = "u228_l1"),
                PathNode("u228_n2", "Gangguan, Memperbaiki & Garansi", Color(0xFF475569), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u228_l2"),
                PathNode("u228_n3", "Memindai, Peramban & Menyingkirkan", Color(0xFF475569), NodeIconType.CAP, isCompleted = false, lessonId = "u228_l3"),
                PathNode("u228_n4", "Kendaraan Bermotor, Bagasi & Keras/Kuat", Color(0xFF475569), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u228_l4"),
                PathNode("u228_n5", "Kerja Paruh Waktu, Gladi Resik & Berusaha Keras", Color(0xFF475569), NodeIconType.CAP, isCompleted = false, lessonId = "u228_l5"),
                PathNode("u228_n6", "Membaca Nyaring, Akrab & Tembaga", Color(0xFF475569), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u228_l6"),
                PathNode("u228_n7", "Pulau & Mengapung", Color(0xFF475569), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u228_l7"),
                PathNode("u228_n8", "Kuis Cerita Bab 228", Color(0xFF475569), NodeIconType.BOOK, isCompleted = false, lessonId = "u228_l1"),
                PathNode("u228_n9", "Review & Checkpoint Bab 228", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u228_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u228_l1",
                    title = "Mesin, Instrumen & Perlengkapan",
                    subtitle = "Kosakata 机械, 仪器, 装备",
                    grammarNote = "Latihan percakapan sehari-hari untuk 机械, 仪器, 装备.",
                    newWords = listOf(
                        Word("w228_1", "机械", "jīxiè", "mesin / mekanis", "Kosakata", "现代化工厂里机械手臂正在精准装配", "Xiàndàihuà gōngchǎng lǐ jīxiè shǒubì zhèngzài jīngzhǔn zhuāngpèi", "Di pabrik modern lengan mekanis sedang merakit dengan presisi."),
                        Word("w228_2", "仪器", "yíqì", "instrumen / alat ukur", "Kosakata", "去徒步登山前要准备好专业的户外装备", "Qù túbù dēngshān qián yào zhǔnbèi hǎo zhuānyè de hùwài zhuāngbèi", "Sebelum mendaki gunung harus siapkan perlengkapan outdoor profesional."),
                        Word("w228_3", "装备", "zhuāngbèi", "perlengkapan / peralatan", "Kosakata", "去徒步登山前要准备好专业的户外装备", "Qù túbù dēngshān qián yào zhǔnbèi hǎo zhuānyè de hùwài zhuāngbèi", "Sebelum mendaki gunung harus siapkan perlengkapan outdoor profesional.")
                    ),
                    exercises = bab228Stage1Part1Exercises,
                    exercisesPart1 = bab228Stage1Part1Exercises,
                    exercisesPart2 = bab228Stage1Part2Exercises
                ),
                Lesson(
                    id = "u228_l2",
                    title = "Gangguan, Memperbaiki & Garansi",
                    subtitle = "Kosakata 故障, 修复, 保修",
                    grammarNote = "Latihan percakapan sehari-hari untuk 故障, 修复, 保修.",
                    newWords = listOf(
                        Word("w228_4", "故障", "gùzhàng", "gangguan teknis / kerusakan", "Kosakata", "电梯出现了一点小故障工人正在维修", "Diàntī chūxiàn le yìdiǎn xiǎo gùzhàng gōngrén zhèngzài wéixiū", "Lift mengalami sedikit gangguan kecil, teknisi sedang memperbaiki."),
                        Word("w228_5", "修复", "xiūfù", "memperbaiki / memulihkan", "Kosakata", "这台笔记本电脑享受两年全国保修服务", "Zhè tái bǐjìběn diànnǎo xiǎngshòu liǎng nián quánguó bǎoxiū fúwù", "Laptop ini mendapat layanan garansi nasional selama dua tahun."),
                        Word("w228_6", "保修", "bǎoxiū", "garansi servis", "Kosakata", "这台笔记本电脑享受两年全国保修服务", "Zhè tái bǐjìběn diànnǎo xiǎngshòu liǎng nián quánguó bǎoxiū fúwù", "Laptop ini mendapat layanan garansi nasional selama dua tahun.")
                    ),
                    exercises = bab228Stage2Part1Exercises,
                    exercisesPart1 = bab228Stage2Part1Exercises,
                    exercisesPart2 = bab228Stage2Part2Exercises
                ),
                Lesson(
                    id = "u228_l3",
                    title = "Memindai, Peramban & Menyingkirkan",
                    subtitle = "Kosakata 扫描, 浏览器, 排除",
                    grammarNote = "Latihan percakapan sehari-hari untuk 扫描, 浏览器, 排除.",
                    newWords = listOf(
                        Word("w228_7", "扫描", "sǎomiáo", "memindai (scan)", "Kosakata", "请扫描屏幕上的二维码完成签到", "Qǐng sǎomiáo píngmù shàng de èrwéimǎ wánchéng qiāndào", "Silakan pindai kode QR di layar untuk menyelesaikan presensi."),
                        Word("w228_8", "浏览器", "liúlǎnqì", "peramban web (browser)", "Kosakata", "工程师很快就排除了网络连接故障", "Gōngchéngshī hěn kuài jiù páichú le wǎngluò liánjiē gùzhàng", "Insinyur dengan cepat menyingkirkan gangguan koneksi jaringan."),
                        Word("w228_9", "排除", "páichú", "menyingkirkan / mengeliminasi", "Kosakata", "工程师很快就排除了网络连接故障", "Gōngchéngshī hěn kuài jiù páichú le wǎngluò liánjiē gùzhàng", "Insinyur dengan cepat menyingkirkan gangguan koneksi jaringan.")
                    ),
                    exercises = bab228Stage3Part1Exercises,
                    exercisesPart1 = bab228Stage3Part1Exercises,
                    exercisesPart2 = bab228Stage3Part2Exercises
                ),
                Lesson(
                    id = "u228_l4",
                    title = "Kendaraan Bermotor, Bagasi & Keras/Kuat",
                    subtitle = "Kosakata 机动车, 托运, 坚硬",
                    grammarNote = "Latihan percakapan sehari-hari untuk 机动车, 托运, 坚硬.",
                    newWords = listOf(
                        Word("w228_10", "机动车", "jīdòngchē", "kendaraan bermotor", "Kosakata", "这条步行街禁止任何机动车驶入", "Zhètiáo bùxíngjiē jìnzhǐ rènhé jīdòngchē shǐrù", "Jalan khusus pejalan kaki ini melarang kendaraan bermotor masuk."),
                        Word("w228_11", "托运", "tuōyùn", "memasukkan bagasi / mengirim kargo", "Kosakata", "核桃的外壳非常坚硬需要用夹子夹开", "Hétao de wàiké fēicháng jiānyìng xūyào yòng jiāzi jiākāi", "Kulit kenari sangat keras perlu dibuka dengan penjepit."),
                        Word("w228_12", "坚硬", "jiānyìng", "keras / padat kuat", "Kosakata", "核桃的外壳非常坚硬需要用夹子夹开", "Hétao de wàiké fēicháng jiānyìng xūyào yòng jiāzi jiākāi", "Kulit kenari sangat keras perlu dibuka dengan penjepit.")
                    ),
                    exercises = bab228Stage4Part1Exercises,
                    exercisesPart1 = bab228Stage4Part1Exercises,
                    exercisesPart2 = bab228Stage4Part2Exercises
                ),
                Lesson(
                    id = "u228_l5",
                    title = "Kerja Paruh Waktu, Gladi Resik & Berusaha Keras",
                    subtitle = "Kosakata 兼职, 排练, 下功夫",
                    grammarNote = "Latihan percakapan sehari-hari untuk 兼职, 排练, 下功夫.",
                    newWords = listOf(
                        Word("w228_13", "兼职", "jiānzhí", "kerja paruh waktu", "Kosakata", "暑假期间她在咖啡店做兼职锻炼自己", "Shǔjià qījiān tā zài kāfēidiàn zuò jiānzhí duànliàn zìjǐ", "Selama liburan musim panas dia kerja paruh waktu di kafe melatih diri."),
                        Word("w228_14", "排练", "páiliàn", "latihan pementasan / gladi resik", "Kosakata", "想要练好书法必须每天坚持下功夫", "Xiǎngyào liànhǎo shūfǎ bìxū měitiān jiānchí xiàgōngfu", "Ingin mahir kaligrafi wajib tekun berlatih setiap hari."),
                        Word("w228_15", "下功夫", "xiàgōngfu", "berusaha tekun / meluangkan upaya", "Kosakata", "想要练好书法必须每天坚持下功夫", "Xiǎngyào liànhǎo shūfǎ bìxū měitiān jiānchí xiàgōngfu", "Ingin mahir kaligrafi wajib tekun berlatih setiap hari.")
                    ),
                    exercises = bab228Stage5Part1Exercises,
                    exercisesPart1 = bab228Stage5Part1Exercises,
                    exercisesPart2 = bab228Stage5Part2Exercises
                ),
                Lesson(
                    id = "u228_l6",
                    title = "Membaca Nyaring, Akrab & Tembaga",
                    subtitle = "Kosakata 朗读, 亲密, 铜",
                    grammarNote = "Latihan percakapan sehari-hari untuk 朗读, 亲密, 铜.",
                    newWords = listOf(
                        Word("w228_16", "朗读", "lǎngdú", "membaca nyaring", "Kosakata", "每天早晨朗读十分钟课文对语感很有帮助", "Měitiān zǎochén lǎngdú shífēnzhōng kèwén duì yǔgǎn hěn yǒu bāngzhù", "Membaca nyaring teks sepuluh menit tiap pagi sangat membantu rasa bahasa."),
                        Word("w228_17", "亲密", "qīnmì", "akrab / erat", "Kosakata", "博物馆里展出了许多精美的古代青铜器", "Bówùguǎn lǐ zhǎnchū le xǔduō jīngměi de gǔdài qīng tóng qì", "Museum memamerkan banyak artefak perunggu kuno yang indah."),
                        Word("w228_18", "铜", "tóng", "tembaga", "Kosakata", "博物馆里展出了许多精美的古代青铜器", "Bówùguǎn lǐ zhǎnchū le xǔduō jīngměi de gǔdài qīng tóng qì", "Museum memamerkan banyak artefak perunggu kuno yang indah.")
                    ),
                    exercises = bab228Stage6Part1Exercises,
                    exercisesPart1 = bab228Stage6Part1Exercises,
                    exercisesPart2 = bab228Stage6Part2Exercises
                ),
                Lesson(
                    id = "u228_l7",
                    title = "Pulau & Mengapung",
                    subtitle = "Kosakata 岛, 浮",
                    grammarNote = "Latihan percakapan sehari-hari untuk 岛, 浮.",
                    newWords = listOf(
                        Word("w228_19", "岛", "dǎo", "pulau", "Kosakata", "夏天我们一家人去了一座美丽的海岛度假", "Xiàtiān wǒmen yìjiārén qù le yí zuò měilì de hǎi dǎo dùjià", "Musim panas sekeluarga kami berlibur ke sebuah pulau indah."),
                        Word("w228_20", "浮", "fú", "mengapung / muncul di permukaan", "Kosakata", "这座小岛上的空气格外清新宜人", "Zhè zuò xiǎo dǎo shàng de kōngqì géwài qīngxīn yírén", "Udara di pulau kecil ini luar biasa segar dan sejuk.")
                    ),
                    exercises = bab228Stage7Part1Exercises,
                    exercisesPart1 = bab228Stage7Part1Exercises,
                    exercisesPart2 = bab228Stage7Part2Exercises
                )
            )
        ),
        // BAB 229: Jaringan Informasi, Data, Keamanan Siber & Cloud
        UnitCourse(
            id = "unit_229",
            unitNumber = 229,
            title = "Jaringan Informasi, Data, Keamanan Siber & Cloud",
            subtitle = "Jaringan, jarak jauh, lampiran, penyuntingan, dan dunia digital tingkat HSK 6",
            bannerTitle = "Jaringan & Data",
            emoji = "🌐",
            level = "Level 229 (HSK 6)",
            story = stories.getOrElse(228) { stories.first() },
            nodes = listOf(
                PathNode("u229_n1", "Terhubung Internet, Jarak Jauh & Jaringan", Color(0xFF0284C7), NodeIconType.CAP, isCompleted = false, lessonId = "u229_l1"),
                PathNode("u229_n2", "Menyunting, Menulis & Mengarang / Mengepang", Color(0xFF0284C7), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u229_l2"),
                PathNode("u229_n3", "Lampiran, Takarir & Mendominasi", Color(0xFF0284C7), NodeIconType.CAP, isCompleted = false, lessonId = "u229_l3"),
                PathNode("u229_n4", "Jarak Tempuh, Sepanjang Jalan & Dermaga", Color(0xFF0284C7), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u229_l4"),
                PathNode("u229_n5", "Bunga Bank, Mengurus / Memedulikan & Rem", Color(0xFF0284C7), NodeIconType.CAP, isCompleted = false, lessonId = "u229_l5"),
                PathNode("u229_n6", "Gelisah, Di Mana-mana & Diam-diam", Color(0xFF0284C7), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u229_l6"),
                PathNode("u229_n7", "Lembut & Lampion", Color(0xFF0284C7), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u229_l7"),
                PathNode("u229_n8", "Kuis Cerita Bab 229", Color(0xFF0284C7), NodeIconType.BOOK, isCompleted = false, lessonId = "u229_l1"),
                PathNode("u229_n9", "Review & Checkpoint Bab 229", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u229_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u229_l1",
                    title = "Terhubung Internet, Jarak Jauh & Jaringan",
                    subtitle = "Kosakata 联网, 远程, 网",
                    grammarNote = "Latihan percakapan sehari-hari untuk 联网, 远程, 网.",
                    newWords = listOf(
                        Word("w229_1", "联网", "liánwǎng", "terhubung internet / online", "Kosakata", "这台新打印机可以直接联网无线打印", "Zhè tái xīn dǎyìnjī kěyǐ zhíjiē liánwǎng wúxiàn dǎyìn", "Printer baru ini bisa langsung terhubung internet cetak nirkabel."),
                        Word("w229_2", "远程", "yuǎnchéng", "jarak jauh (remote)", "Kosakata", "家里的无线网信号很稳看视频不卡", "Jiālǐ de wúxiàn wǎng xìnhào hěn wěn kàn shìpín bù kǎ", "Sinyal Wi-Fi rumah sangat stabil, nonton video tidak tersendat."),
                        Word("w229_3", "网", "wǎng", "jaring / jaringan internet", "Kosakata", "家里的无线网信号很稳看视频不卡", "Jiālǐ de wúxiàn wǎng xìnhào hěn wěn kàn shìpín bù kǎ", "Sinyal Wi-Fi rumah sangat stabil, nonton video tidak tersendat.")
                    ),
                    exercises = bab229Stage1Part1Exercises,
                    exercisesPart1 = bab229Stage1Part1Exercises,
                    exercisesPart2 = bab229Stage1Part2Exercises
                ),
                Lesson(
                    id = "u229_l2",
                    title = "Menyunting, Menulis & Mengarang / Mengepang",
                    subtitle = "Kosakata 编辑, 编写, 编",
                    grammarNote = "Latihan percakapan sehari-hari untuk 编辑, 编写, 编.",
                    newWords = listOf(
                        Word("w229_4", "编辑", "biānjí", "mengedit / editor", "Kosakata", "发送邮件前请再编辑检查一遍文字", "Fāsòng yóujiàn qián qǐng zài biānjí jiǎnchá yí biàn wénzì", "Sebelum kirim email tolong edit dan cek teks sekali lagi."),
                        Word("w229_5", "编写", "biānxiě", "menyusun / menulis (kode/buku)", "Kosakata", "妈妈早上给妹妹编了两条漂亮的辫子", "Māma zǎoshang gěi mèimei biān le liǎng tiáo piàoliang de biànzi", "Ibu pagi ini mengepang dua kepangan cantik untuk adik."),
                        Word("w229_6", "编", "biān", "menyusun / mengepang / mengarang", "Kosakata", "妈妈早上给妹妹编了两条漂亮的辫子", "Māma zǎoshang gěi mèimei biān le liǎng tiáo piàoliang de biànzi", "Ibu pagi ini mengepang dua kepangan cantik untuk adik.")
                    ),
                    exercises = bab229Stage2Part1Exercises,
                    exercisesPart1 = bab229Stage2Part1Exercises,
                    exercisesPart2 = bab229Stage2Part2Exercises
                ),
                Lesson(
                    id = "u229_l3",
                    title = "Lampiran, Takarir & Mendominasi",
                    subtitle = "Kosakata 附件, 字幕, 占据",
                    grammarNote = "Latihan percakapan sehari-hari untuk 附件, 字幕, 占据.",
                    newWords = listOf(
                        Word("w229_7", "附件", "fùjiàn", "lampiran (email) / aksesori", "Kosakata", "会议资料已经放在邮件的附件里了", "Huìyì zīliào yǐjīng fàngzài yóujiàn de fùjiàn lǐ le", "Materi rapat sudah dilampirkan di dalam lampiran email."),
                        Word("w229_8", "字幕", "zìmù", "subtitle / takarir", "Kosakata", "手机里的高清视频占据了很大空间", "Shǒujī lǐ de gāoqīng shìpín zhànjù le hěn dà kōngjiān", "Video HD di ponsel memakan ruang penyimpanan yang besar."),
                        Word("w229_9", "占据", "zhànjù", "menempati / mendominasi", "Kosakata", "手机里的高清视频占据了很大空间", "Shǒujī lǐ de gāoqīng shìpín zhànjù le hěn dà kōngjiān", "Video HD di ponsel memakan ruang penyimpanan yang besar.")
                    ),
                    exercises = bab229Stage3Part1Exercises,
                    exercisesPart1 = bab229Stage3Part1Exercises,
                    exercisesPart2 = bab229Stage3Part2Exercises
                ),
                Lesson(
                    id = "u229_l4",
                    title = "Jarak Tempuh, Sepanjang Jalan & Dermaga",
                    subtitle = "Kosakata 路程, 全程, 码头",
                    grammarNote = "Latihan percakapan sehari-hari untuk 路程, 全程, 码头.",
                    newWords = listOf(
                        Word("w229_10", "路程", "lùchéng", "jarak tempuh / perjalanan", "Kosakata", "从家到机场大约有四十分钟的路程", "Cóng jiā dào jīchǎng dàyuē yǒu sìshí fēnzhōng de lùchéng", "Dari rumah ke bandara jarak tempuhnya sekitar empat puluh menit."),
                        Word("w229_11", "全程", "quánchéng", "sepanjang perjalanan / penuh", "Kosakata", "清晨渔船满载而归陆续停靠在码头", "Qīngchén yúchuán mǎnzài ér guī lùxù tíngkào zài mǎtóu", "Pagi hari perahu nelayan pulang penuh muatan berlabuh di dermaga."),
                        Word("w229_12", "码头", "mǎtóu", "dermaga / pelabuhan", "Kosakata", "清晨渔船满载而归陆续停靠在码头", "Qīngchén yúchuán mǎnzài ér guī lùxù tíngkào zài mǎtóu", "Pagi hari perahu nelayan pulang penuh muatan berlabuh di dermaga.")
                    ),
                    exercises = bab229Stage4Part1Exercises,
                    exercisesPart1 = bab229Stage4Part1Exercises,
                    exercisesPart2 = bab229Stage4Part2Exercises
                ),
                Lesson(
                    id = "u229_l5",
                    title = "Bunga Bank, Mengurus / Memedulikan & Rem",
                    subtitle = "Kosakata 利息, 理, 刹车",
                    grammarNote = "Latihan percakapan sehari-hari untuk 利息, 理, 刹车.",
                    newWords = listOf(
                        Word("w229_13", "利息", "lìxī", "bunga (bank)", "Kosakata", "把钱存进银行定期可以获得一定利息", "Bǎ qián cún jìn yínháng dìngqī kěyǐ huòdé yídìng lìxī", "Menyimpan uang deposito di bank bisa memperoleh bunga tertentu."),
                        Word("w229_14", "理", "lǐ", "mengurus / memedulikan / logika", "Kosakata", "前面亮红灯了司机慢慢踩下刹车", "Qiánmiàn liàng hóngdēng le sījī mànmàn cǎi xià shāchē", "Di depan lampu merah menyala, sopir perlahan menginjak rem."),
                        Word("w229_15", "刹车", "shāchē", "rem / mengerem", "Kosakata", "前面亮红灯了司机慢慢踩下刹车", "Qiánmiàn liàng hóngdēng le sījī mànmàn cǎi xià shāchē", "Di depan lampu merah menyala, sopir perlahan menginjak rem.")
                    ),
                    exercises = bab229Stage5Part1Exercises,
                    exercisesPart1 = bab229Stage5Part1Exercises,
                    exercisesPart2 = bab229Stage5Part2Exercises
                ),
                Lesson(
                    id = "u229_l6",
                    title = "Gelisah, Di Mana-mana & Diam-diam",
                    subtitle = "Kosakata 不安, 处处, 偷偷",
                    grammarNote = "Latihan percakapan sehari-hari untuk 不安, 处处, 偷偷.",
                    newWords = listOf(
                        Word("w229_16", "不安", "bù’ān", "gelisah / tidak tenang", "Kosakata", "手机突然找不到让她感到有些不安", "Shǒujī tūrán zhǎobúdào ràng tā gǎndào yǒuxiē bù’ān", "Ponsel mendadak tak ketemu membuatnya merasa agak gelisah."),
                        Word("w229_17", "处处", "chùchù", "di mana-mana / di segala hal", "Kosakata", "为了给妈妈惊喜我偷偷准备了生日蛋糕", "Wèile gěi māma jīngxǐ wǒ tōutōu zhǔnbèi le shēngrì dàngāo", "Demi memberi kejutan ibu saya diam-diam menyiapkan kue ulang tahun."),
                        Word("w229_18", "偷偷", "tōutōu", "diam-diam / sembunyi-sembunyi", "Kosakata", "为了给妈妈惊喜我偷偷准备了生日蛋糕", "Wèile gěi māma jīngxǐ wǒ tōutōu zhǔnbèi le shēngrì dàngāo", "Demi memberi kejutan ibu saya diam-diam menyiapkan kue ulang tahun.")
                    ),
                    exercises = bab229Stage6Part1Exercises,
                    exercisesPart1 = bab229Stage6Part1Exercises,
                    exercisesPart2 = bab229Stage6Part2Exercises
                ),
                Lesson(
                    id = "u229_l7",
                    title = "Lembut & Lampion",
                    subtitle = "Kosakata 柔软, 灯笼",
                    grammarNote = "Latihan percakapan sehari-hari untuk 柔软, 灯笼.",
                    newWords = listOf(
                        Word("w229_19", "柔软", "róuruǎn", "lembut / empuk", "Kosakata", "这条羊毛围巾摸起来非常柔软舒服", "Zhètiáo yángmáo wéijīn mō qǐlái fēicháng róuruǎn shūfu", "Syal wol ini sangat lembut dan nyaman disentuh."),
                        Word("w229_20", "灯笼", "dēnglong", "lampion", "Kosakata", "踩在柔软的沙滩上听海浪声真惬意", "Cǎi zài róuruǎn de shātān shàng tīng hǎilàng shēng zhēn qièyì", "Berjalan di pasir pantai lembut mendengar ombak sungguh nikmat.")
                    ),
                    exercises = bab229Stage7Part1Exercises,
                    exercisesPart1 = bab229Stage7Part1Exercises,
                    exercisesPart2 = bab229Stage7Part2Exercises
                )
            )
        ),
        // BAB 230: Arsitektur, Konstruksi, Jembatan & Rekayasa Sipil
        UnitCourse(
            id = "unit_230",
            unitNumber = 230,
            title = "Arsitektur, Konstruksi, Jembatan & Rekayasa Sipil",
            subtitle = "Bangunan, jembatan, semen, lokasi konstruksi, dan rekayasa sipil tingkat HSK 6",
            bannerTitle = "Arsitektur & Sipil",
            emoji = "🏗️",
            level = "Level 230 (HSK 6)",
            story = stories.getOrElse(229) { stories.first() },
            nodes = listOf(
                PathNode("u230_n1", "Bangunan, Jembatan & Struktur", Color(0xFFB45309), NodeIconType.CAP, isCompleted = false, lessonId = "u230_l1"),
                PathNode("u230_n2", "Lokasi Proyek, Semen & Mendirikan / Menumpang", Color(0xFFB45309), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u230_l2"),
                PathNode("u230_n3", "Markas/Basis, Toko & Autentik", Color(0xFFB45309), NodeIconType.CAP, isCompleted = false, lessonId = "u230_l3"),
                PathNode("u230_n4", "Padi, Permukaan Air & Air Limbah", Color(0xFFB45309), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u230_l4"),
                PathNode("u230_n5", "Gaji, Parfum & Lem Cair", Color(0xFFB45309), NodeIconType.CAP, isCompleted = false, lessonId = "u230_l5"),
                PathNode("u230_n6", "Minuman, Loncat Indah & Citra / Gambar", Color(0xFFB45309), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u230_l6"),
                PathNode("u230_n7", "Di Mana-mana & Khusus / Sengaja", Color(0xFFB45309), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u230_l7"),
                PathNode("u230_n8", "Kuis Cerita Bab 230", Color(0xFFB45309), NodeIconType.BOOK, isCompleted = false, lessonId = "u230_l1"),
                PathNode("u230_n9", "Review & Checkpoint Bab 230", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u230_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u230_l1",
                    title = "Bangunan, Jembatan & Struktur",
                    subtitle = "Kosakata 建筑物, 桥梁, 构造",
                    grammarNote = "Latihan percakapan sehari-hari untuk 建筑物, 桥梁, 构造.",
                    newWords = listOf(
                        Word("w230_1", "建筑物", "jiànzhùwù", "bangunan / gedung", "Kosakata", "这座古城保留了许多百年历史的建筑物", "Zhèzuò gǔchéng bǎoliú le xǔduō bǎinián lìshǐ de jiànzhùwù", "Kota tua ini melestarikan banyak bangunan bersejarah ratusan tahun."),
                        Word("w230_2", "桥梁", "qiáoliáng", "jembatan", "Kosakata", "工程师向我们介绍了这座大桥的内部构造", "Gōngchéngshī xiàng wǒmen jièshào le zhè zuò dàqiáo de nèibù gòuzào", "Insinyur menjelaskan struktur bagian dalam jembatan ini kepada kami."),
                        Word("w230_3", "构造", "gòuzào", "struktur / konstruksi", "Kosakata", "工程师向我们介绍了这座大桥的内部构造", "Gōngchéngshī xiàng wǒmen jièshào le zhè zuò dàqiáo de nèibù gòuzào", "Insinyur menjelaskan struktur bagian dalam jembatan ini kepada kami.")
                    ),
                    exercises = bab230Stage1Part1Exercises,
                    exercisesPart1 = bab230Stage1Part1Exercises,
                    exercisesPart2 = bab230Stage1Part2Exercises
                ),
                Lesson(
                    id = "u230_l2",
                    title = "Lokasi Proyek, Semen & Mendirikan / Menumpang",
                    subtitle = "Kosakata 工地, 水泥, 搭",
                    grammarNote = "Latihan percakapan sehari-hari untuk 工地, 水泥, 搭.",
                    newWords = listOf(
                        Word("w230_4", "工地", "gōngdì", "lokasi proyek / konstruksi", "Kosakata", "进入施工工地必须戴好安全帽", "Jìnrù shīgōng gōngdì bìxū dài hǎo ānquánmào", "Masuk lokasi proyek konstruksi wajib mengenakan helm pengaman."),
                        Word("w230_5", "水泥", "shuǐní", "semen", "Kosakata", "露营时我们齐心协力很快搭好了帐篷", "Lùyíng shí wǒmen qíxīnxiélì hěnkuài dā hǎo le zhàngpeng", "Saat berkemah kami bekerja sama cepat mendirikan tenda."),
                        Word("w230_6", "搭", "dā", "mendirikan (tenda) / menumpang / memadukan", "Kosakata", "露营时我们齐心协力很快搭好了帐篷", "Lùyíng shí wǒmen qíxīnxiélì hěnkuài dā hǎo le zhàngpeng", "Saat berkemah kami bekerja sama cepat mendirikan tenda.")
                    ),
                    exercises = bab230Stage2Part1Exercises,
                    exercisesPart1 = bab230Stage2Part1Exercises,
                    exercisesPart2 = bab230Stage2Part2Exercises
                ),
                Lesson(
                    id = "u230_l3",
                    title = "Markas/Basis, Toko & Autentik",
                    subtitle = "Kosakata 基地, 店铺, 地道",
                    grammarNote = "Latihan percakapan sehari-hari untuk 基地, 店铺, 地道.",
                    newWords = listOf(
                        Word("w230_7", "基地", "jīdì", "pangkalan / pusat basis", "Kosakata", "周末我们去参观了成都大熊猫繁育基地", "Zhōumò wǒmen qù cānguān le Chéngdū dàxióngmāo fányù jīdì", "Akhir pekan kami mengunjungi pusat penangkaran panda Chengdu."),
                        Word("w230_8", "店铺", "diànpù", "toko / gerai", "Kosakata", "这家馆子的四川火锅味道非常地道", "Zhèjiā guǎnzi de Sìchuān huǒguō wèidào fēicháng dìdao", "Rasa hotpot Sichuan di restoran ini sangat autentik."),
                        Word("w230_9", "地道", "dìdao", "autentik / asli khas", "Kosakata", "这家馆子的四川火锅味道非常地道", "Zhèjiā guǎnzi de Sìchuān huǒguō wèidào fēicháng dìdao", "Rasa hotpot Sichuan di restoran ini sangat autentik.")
                    ),
                    exercises = bab230Stage3Part1Exercises,
                    exercisesPart1 = bab230Stage3Part1Exercises,
                    exercisesPart2 = bab230Stage3Part2Exercises
                ),
                Lesson(
                    id = "u230_l4",
                    title = "Padi, Permukaan Air & Air Limbah",
                    subtitle = "Kosakata 水稻, 水面, 污水",
                    grammarNote = "Latihan percakapan sehari-hari untuk 水稻, 水面, 污水.",
                    newWords = listOf(
                        Word("w230_10", "水稻", "shuǐdào", "tanaman padi", "Kosakata", "杂交水稻技术为全球粮食安全做出了贡献", "Zájiāo shuǐdào jìshù wèi quánqiú liángshi ānquán zuòchū le gòngxiàn", "Teknologi padi hibrida berkontribusi bagi ketahanan pangan dunia."),
                        Word("w230_11", "水面", "shuǐmiàn", "permukaan air", "Kosakata", "城市污水必须经过净化处理才能排放", "Chéngshì wūshuǐ bìxū jīngguò jìnghuà chǔlǐ cái néng páifàng", "Air limbah kota wajib melalui proses pemurnian sebelum dibuang."),
                        Word("w230_12", "污水", "wūshuǐ", "air limbah", "Kosakata", "城市污水必须经过净化处理才能排放", "Chéngshì wūshuǐ bìxū jīngguò jìnghuà chǔlǐ cái néng páifàng", "Air limbah kota wajib melalui proses pemurnian sebelum dibuang.")
                    ),
                    exercises = bab230Stage4Part1Exercises,
                    exercisesPart1 = bab230Stage4Part1Exercises,
                    exercisesPart2 = bab230Stage4Part2Exercises
                ),
                Lesson(
                    id = "u230_l5",
                    title = "Gaji, Parfum & Lem Cair",
                    subtitle = "Kosakata 薪水, 香水, 胶水",
                    grammarNote = "Latihan percakapan sehari-hari untuk 薪水, 香水, 胶水.",
                    newWords = listOf(
                        Word("w230_13", "薪水", "xīnshui", "gaji / upah", "Kosakata", "这份新工作不仅薪水丰厚发展空间也大", "Zhèfèn xīn gōngzuò bùjǐn xīnshui fēnghòu fāzhǎn kōngjiān yě dà", "Pekerjaan baru ini bukan hanya gajinya bagus tapi prospeknya juga luas."),
                        Word("w230_14", "香水", "xiāngshuǐ", "parfum", "Kosakata", "小朋友用胶水把彩纸粘在了画本上", "Xiǎopéngyou yòng jiāoshuǐ bǎ cǎizhǐ zhān zài le huàběn shàng", "Anak kecil menempel kertas warna di buku gambar dengan lem."),
                        Word("w230_15", "胶水", "jiāoshuǐ", "lem cair", "Kosakata", "小朋友用胶水把彩纸粘在了画本上", "Xiǎopéngyou yòng jiāoshuǐ bǎ cǎizhǐ zhān zài le huàběn shàng", "Anak kecil menempel kertas warna di buku gambar dengan lem.")
                    ),
                    exercises = bab230Stage5Part1Exercises,
                    exercisesPart1 = bab230Stage5Part1Exercises,
                    exercisesPart2 = bab230Stage5Part2Exercises
                ),
                Lesson(
                    id = "u230_l6",
                    title = "Minuman, Loncat Indah & Citra / Gambar",
                    subtitle = "Kosakata 酒水, 跳水, 图像",
                    grammarNote = "Latihan percakapan sehari-hari untuk 酒水, 跳水, 图像.",
                    newWords = listOf(
                        Word("w230_16", "酒水", "jiǔshuǐ", "minuman (di restoran)", "Kosakata", "请问各位需要点什么茶水或酒水", "Qǐngwèn gèwèi xūyào diǎn shénme cháshuǐ huò jiǔshuǐ", "Permisi Bapak Ibu ingin memesan teh atau minuman apa?"),
                        Word("w230_17", "跳水", "tiàoshuǐ", "loncat indah (olahraga)", "Kosakata", "这款相机拍摄的图像色彩还原非常真实", "Zhèkuǎn xiàngjī pāishè de túxiàng sècǎi huányuán fēicháng zhēnshí", "Warna gambar yang diambil kamera ini sangat nyata."),
                        Word("w230_18", "图像", "túxiàng", "citra / gambar digital", "Kosakata", "这款相机拍摄的图像色彩还原非常真实", "Zhèkuǎn xiàngjī pāishè de túxiàng sècǎi huányuán fēicháng zhēnshí", "Warna gambar yang diambil kamera ini sangat nyata.")
                    ),
                    exercises = bab230Stage6Part1Exercises,
                    exercisesPart1 = bab230Stage6Part1Exercises,
                    exercisesPart2 = bab230Stage6Part2Exercises
                ),
                Lesson(
                    id = "u230_l7",
                    title = "Di Mana-mana & Khusus / Sengaja",
                    subtitle = "Kosakata 遍地, 特地",
                    grammarNote = "Latihan percakapan sehari-hari untuk 遍地, 特地.",
                    newWords = listOf(
                        Word("w230_19", "遍地", "biàndì", "di mana-mana / penuh di tanah", "Kosakata", "秋天公园的小路上遍地都是金黄落叶", "Qiūtiān gōngyuán de xiǎolù shàng biàndì dōu shì jīnhuáng luòyè", "Musim gugur jalan setapak taman dipenuhi daun gugur keemasan."),
                        Word("w230_20", "特地", "tèdì", "khusus / sengaja demi", "Kosakata", "谢谢你特地跑一趟把文件送过来", "Xièxie nǐ tèdì pǎo yí tàng bǎ wénjiàn sòng guòlái", "Terima kasih sudah khusus datang mengantarkan dokumen ini.")
                    ),
                    exercises = bab230Stage7Part1Exercises,
                    exercisesPart1 = bab230Stage7Part1Exercises,
                    exercisesPart2 = bab230Stage7Part2Exercises
                )
            )
        )
    )
}
