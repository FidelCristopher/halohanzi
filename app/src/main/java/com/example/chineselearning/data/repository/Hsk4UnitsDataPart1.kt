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
                PathNode("u56_n1", "Cinta, Kasih & Pelukan", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u56_l1"),
                PathNode("u56_n2", "Ayah, Terima Kasih & Gadis", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u56_l2"),
                PathNode("u56_n3", "Orang Tua & Kasih Ibu", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u56_l3"),
                PathNode("u56_n4", "Menemani, Kerabat & Cucu", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u56_l4"),
                PathNode("u56_n5", "Bahagia, Persahabatan & Maaf", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u56_l5"),
                PathNode("u56_n6", "Kuis Cerita Bab 56", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u56_l1"),
                PathNode("u56_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u56_l1"),
                PathNode("u56_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u56_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u56_l1",
                    title = "Fondasi Kosakata Inti Bab 56",
                    subtitle = "Kosakata 爱情, 爱心, 抱, dan 父女",
                    grammarNote = "Ekspresi relasi afektif & perhatian: 爱情 (àiqíng - cinta), 爱心 (àixīn - kasih sayang/empati), 抱 (bào - memeluk/menggendong), 父女 (fùnǚ - ayah dan anak perempuan).",
                    newWords = listOf(
                        Word("w56_1", "爱情", "àiqíng", "Cinta", "Relasi", "他们的爱情故事非常感人。", "Tāmende àiqíng gùshi fēicháng gǎnrén.", "Kisah cinta mereka sangat mengharukan."),
                        Word("w56_2", "爱心", "àixīn", "Kasih sayang", "Sikap", "她是一位充满爱心的医生。", "Tā shì yíwèi chōngmǎn àixīn de yīshēng.", "Dia adalah dokter yang penuh kasih sayang."),
                        Word("w56_3", "抱", "bào", "Memeluk", "Tindakan", "妈妈轻轻抱起了小孩子。", "Māma qīngqīng bào qǐ le xiǎo háizi.", "Ibu dengan lembut memeluk anak kecilnya."),
                        Word("w56_4", "父女", "fùnǚ", "Ayah dan putri", "Keluarga", "这对父女的感情非常深厚。", "Zhèduì fùnǚ de gǎnqíng fēicháng shēnhòu.", "Hubungan ayah dan anak perempuan itu sangat dalam.")
                    ),
                    exercises = bab56Stage1Part1Exercises,
                    exercisesPart1 = bab56Stage1Part1Exercises,
                    exercisesPart2 = bab56Stage1Part2Exercises
                ),
                Lesson(
                    id = "u56_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 56",
                    subtitle = "Kosakata 父亲, 父子, 感谢, dan 姑娘",
                    grammarNote = "Relasi ayah-anak & ungkapan syukur formal: 父亲 (fùqīn - ayah), 父子 (fùzǐ - ayah dan anak laki-laki), 感谢 (gǎnxiè - berterima kasih), 姑娘 (gūniang - gadis).",
                    newWords = listOf(
                        Word("w56_5", "父亲", "fùqīn", "Ayah", "Keluarga", "我的父亲是一位耐心的老师。", "Wǒ de fùqīn shì yíwèi nàixīn de lǎoshī.", "Ayahku adalah seorang guru yang sabar."),
                        Word("w56_6", "父子", "fùzǐ", "Ayah dan putra", "Keluarga", "这对父子的爱好非常相似。", "Zhèduì fùzǐ de àihào fēicháng xiāngsì.", "Hobi ayah dan anak laki-laki ini sangat mirip."),
                        Word("w56_7", "感谢", "gǎnxiè", "Berterima kasih", "Tindakan", "非常感谢您的真诚帮助。", "Fēicháng gǎnxiè nín de zhēnchéng bāngzhù.", "Terima kasih banyak atas bantuan tulus Anda."),
                        Word("w56_8", "姑娘", "gūniang", "Gadis", "Orang", "这位姑娘不但聪明而且善良。", "Zhèwèi gūniang búdàn cōngmíng érqiě shànliáng.", "Gadis ini tidak hanya cerdas tetapi juga baik hati.")
                    ),
                    exercises = bab56Stage2Part1Exercises,
                    exercisesPart1 = bab56Stage2Part1Exercises,
                    exercisesPart2 = bab56Stage2Part2Exercises
                ),
                Lesson(
                    id = "u56_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 56",
                    subtitle = "Kosakata 家长, 母女, 母亲, dan 母子",
                    grammarNote = "Peran orang tua & kasih ibu: 家长 (jiāzhǎng - orang tua/wali), 母女 (mǔnǚ - ibu dan anak perempuan), 母亲 (mǔqīn - ibu), 母子 (mǔzǐ - ibu dan anak laki-laki).",
                    newWords = listOf(
                        Word("w56_9", "家长", "jiāzhǎng", "Orang tua / wali", "Keluarga", "每位家长都希望孩子健康成长。", "Měiwèi jiāzhǎng dōu xīwàng háizi jiànkāng chéngzhǎng.", "Setiap orang tua berharap anak tumbuh sehat."),
                        Word("w56_10", "母女", "mǔnǚ", "Ibu dan putri", "Keluarga", "母女俩常常一起在厨房做饭。", "Mǔnǚ liǎ chángcháng yìqǐ zài chúfáng zuòfàn.", "Ibu dan putrinya sering memasak bersama di dapur."),
                        Word("w56_11", "母亲", "mǔqīn", "Ibu", "Keluarga", "母亲节我给母亲买了鲜花。", "Mǔqīnjié wǒ gěi mǔqīn mǎi le xiānhuā.", "Hari Ibu saya membelikan bunga untuk ibu."),
                        Word("w56_12", "母子", "mǔzǐ", "Ibu dan putra", "Keluarga", "母子俩互相照顾互相支持。", "Mǔzǐ liǎ hùxiāng zhàogù hùxiāng zhīchí.", "Ibu dan putranya saling merawat dan mendukung.")
                    ),
                    exercises = bab56Stage3Part1Exercises,
                    exercisesPart1 = bab56Stage3Part1Exercises,
                    exercisesPart2 = bab56Stage3Part2Exercises
                ),
                Lesson(
                    id = "u56_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 56",
                    subtitle = "Kosakata 陪, 亲戚, 孙女, dan 孙子",
                    grammarNote = "Kebersamaan & keluarga besar: 陪 (péi - menemani), 亲戚 (qīnqi - kerabat/saudara), 孙女 (sūnnǚ - cucu perempuan), 孙子 (sūnzi - cucu laki-laki).",
                    newWords = listOf(
                        Word("w56_13", "陪", "péi", "Menemani", "Tindakan", "周末我常在家陪奶奶聊天。", "Zhōumò wǒ cháng zài jiā péi nǎinai liáotiān.", "Akhir pekan saya sering menemani nenek mengobrol."),
                        Word("w56_14", "亲戚", "qīnqi", "Kerabat", "Keluarga", "春节时我们全家去看望亲戚。", "Chūnjié shí wǒmen quánjiā qù kànwàng qīnqi.", "Saat Imlek kami sekeluarga menjenguk kerabat."),
                        Word("w56_15", "孙女", "sūnnǚ", "Cucu perempuan", "Keluarga", "奶奶非常疼爱聪明的小孙女。", "Nǎinai fēicháng téngài cōngmíng de xiǎo sūnnǚ.", "Nenek sangat menyayangi cucu perempuannya."),
                        Word("w56_16", "孙子", "sūnzi", "Cucu laki-laki", "Keluarga", "爷爷每天晚上给孙子讲故事。", "Yéye měitiān wǎnshang gěi sūnzi jiǎng gùshi.", "Kakek setiap malam bercerita kepada cucunya.")
                    ),
                    exercises = bab56Stage4Part1Exercises,
                    exercisesPart1 = bab56Stage4Part1Exercises,
                    exercisesPart2 = bab56Stage4Part2Exercises
                ),
                Lesson(
                    id = "u56_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 56",
                    subtitle = "Kosakata 幸福, 友情, 友谊, dan 原谅",
                    grammarNote = "Kebahagiaan, persahabatan & kelapangan hati: 幸福 (xìngfú - bahagia/kebahagiaan), 友情 (yǒuqíng - persahabatan), 友谊 (yǒuyì - persahabatan erat), 原谅 (yuánliàng - memaafkan).",
                    newWords = listOf(
                        Word("w56_17", "幸福", "xìngfú", "Bahagia", "Perasaan", "祝愿你们全家永远健康幸福。", "Zhùyuàn nǐmen quánjiā yǒngyuǎn jiànkāng xìngfú.", "Semoga kalian sekeluarga sehat dan bahagia selamanya."),
                        Word("w56_18", "友情", "yǒuqíng", "Persahabatan", "Relasi", "真诚的友情是人生珍贵的财富。", "Zhēnchéng de yǒuqíng shì rénshēng zhēnguì de cáifù.", "Persahabatan sejati adalah harta berharga hidup."),
                        Word("w56_19", "友谊", "yǒuyì", "Persahabatan erat", "Relasi", "这次比赛增进了两校的友谊。", "Zhècì bǐsài zēngjìn le liǎngxiào de yǒuyì.", "Pertandingan ini mempererat persahabatan dua sekolah."),
                        Word("w56_20", "原谅", "yuánliàng", "Memaafkan", "Tindakan", "学会互相原谅能让友谊更长久。", "Xuéhuì hùxiāng yuánliàng néng ràng yǒuyì gèng chángjiǔ.", "Saling memaafkan membuat persahabatan lebih awet.")
                    ),
                    exercises = bab56Stage5Part1Exercises,
                    exercisesPart1 = bab56Stage5Part1Exercises,
                    exercisesPart2 = bab56Stage5Part2Exercises
                )
            )
        )
    )
}
