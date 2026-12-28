package com.example.chineselearning.data.repository

import androidx.compose.ui.graphics.Color
import com.example.chineselearning.data.model.Lesson
import com.example.chineselearning.data.model.NodeIconType
import com.example.chineselearning.data.model.PathNode
import com.example.chineselearning.data.model.UnitCourse
import com.example.chineselearning.data.model.Word

val hsk2Units: List<UnitCourse> by lazy {
    val stories = LearningRepository.stories
    listOf(
        // BAB 17: Keluarga Besar, Kerabat & Kenangan Masa Kecil (家庭亲属、辈分称谓与童年时光)
        UnitCourse(
            id = "unit_17",
            unitNumber = 17,
            title = "Keluarga Besar & Kerabat",
            subtitle = "Kakek & Nenek, Suami & Istri, Anak Laki-laki & Perempuan, Anak Kecil & Masa Kecil",
            bannerTitle = "Keluarga Besar & Kerabat",
            emoji = "",
            level = "Level 17 (HSK 2)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u17_n1", "Kakek & Nenek", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u17_l1"),
                PathNode("u17_n2", "Suami & Istri", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u17_l2"),
                PathNode("u17_n3", "Anak Laki-laki & Perempuan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u17_l3"),
                PathNode("u17_n4", "Anak Kecil & Masa Kecil", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u17_l4"),
                PathNode("u17_n5", "Sejak Kecil & Ulang Tahun", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u17_l5"),
                PathNode("u17_n6", "Marga & Nama Lengkap", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u17_l6"),
                PathNode("u17_n7", "Nama & Diri Sendiri", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u17_l7"),
                PathNode("u17_n8", "Kuis Cerita Bab 17", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u17_l1"),
                PathNode("u17_n9", "Review & Checkpoint Bab 17", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u17_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u17_l1",
                    title = "Kakek & Nenek",
                    subtitle = "Kosakata 爷爷, 奶奶",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 爷爷, 奶奶.",
                    newWords = listOf(
                        Word("w17_1", "爷爷", "yéye", "kakek", "Kosakata HSK 2", "爷爷喜欢喝热茶。", "Yéye xǐhuan hē rèchá", "Kakek suka minum teh hangat.", hskLevel = 2),
                        Word("w17_2", "奶奶", "nǎinai", "nenek", "Kosakata HSK 2", "爷爷喜欢喝热茶。", "Yéye xǐhuan hē rèchá", "Kakek suka minum teh hangat.", hskLevel = 2)
                    ),
                    exercises = bab17Stage1Part1Exercises,
                    exercisesPart1 = bab17Stage1Part1Exercises,
                    exercisesPart2 = bab17Stage1Part2Exercises
                ),
                Lesson(
                    id = "u17_l2",
                    title = "Suami & Istri",
                    subtitle = "Kosakata 丈夫, 妻子",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 丈夫, 妻子.",
                    newWords = listOf(
                        Word("w17_3", "丈夫", "zhàngfu", "suami", "Kosakata HSK 2", "她丈夫是医生。", "Tā zhàngfu shì yīshēng", "Suaminya adalah dokter.", hskLevel = 2),
                        Word("w17_4", "妻子", "qīzi", "istri", "Kosakata HSK 2", "她丈夫是医生。", "Tā zhàngfu shì yīshēng", "Suaminya adalah dokter.", hskLevel = 2)
                    ),
                    exercises = bab17Stage2Part1Exercises,
                    exercisesPart1 = bab17Stage2Part1Exercises,
                    exercisesPart2 = bab17Stage2Part2Exercises
                ),
                Lesson(
                    id = "u17_l3",
                    title = "Anak Laki-laki & Perempuan",
                    subtitle = "Kosakata 男孩儿, 女孩儿",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 男孩儿, 女孩儿.",
                    newWords = listOf(
                        Word("w17_5", "男孩儿", "nánháiér", "anak laki-laki", "Kosakata HSK 2", "那个男孩儿很活泼。", "Nàge nánháiér hěn huópō", "Anak laki-laki itu sangat aktif.", hskLevel = 2),
                        Word("w17_6", "女孩儿", "nǚháiér", "anak perempuan", "Kosakata HSK 2", "那个男孩儿很活泼。", "Nàge nánháiér hěn huópō", "Anak laki-laki itu sangat aktif.", hskLevel = 2)
                    ),
                    exercises = bab17Stage3Part1Exercises,
                    exercisesPart1 = bab17Stage3Part1Exercises,
                    exercisesPart2 = bab17Stage3Part2Exercises
                ),
                Lesson(
                    id = "u17_l4",
                    title = "Anak Kecil & Masa Kecil",
                    subtitle = "Kosakata 小孩儿, 小时候",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 小孩儿, 小时候.",
                    newWords = listOf(
                        Word("w17_7", "小孩儿", "xiǎoháiér", "anak kecil", "Kosakata HSK 2", "小孩儿爱吃冰淇淋。", "Xiǎoháiér ài chī bīngqílín", "Anak kecil suka makan es krim.", hskLevel = 2),
                        Word("w17_8", "小时候", "xiǎoshíhou", "waktu kecil", "Kosakata HSK 2", "小孩儿爱吃冰淇淋。", "Xiǎoháiér ài chī bīngqílín", "Anak kecil suka makan es krim.", hskLevel = 2)
                    ),
                    exercises = bab17Stage4Part1Exercises,
                    exercisesPart1 = bab17Stage4Part1Exercises,
                    exercisesPart2 = bab17Stage4Part2Exercises
                ),
                Lesson(
                    id = "u17_l5",
                    title = "Sejak Kecil & Ulang Tahun",
                    subtitle = "Kosakata 从小, 生日",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 从小, 生日.",
                    newWords = listOf(
                        Word("w17_9", "从小", "cóngxiǎo", "sejak kecil", "Kosakata HSK 2", "她从小喜欢唱歌。", "Tā cóngxiǎo xǐhuan chànggē", "Sejak kecil dia suka menyanyi.", hskLevel = 2),
                        Word("w17_10", "生日", "shēngrì", "ulang tahun", "Kosakata HSK 2", "她从小喜欢唱歌。", "Tā cóngxiǎo xǐhuan chànggē", "Sejak kecil dia suka menyanyi.", hskLevel = 2)
                    ),
                    exercises = bab17Stage5Part1Exercises,
                    exercisesPart1 = bab17Stage5Part1Exercises,
                    exercisesPart2 = bab17Stage5Part2Exercises
                ),
                Lesson(
                    id = "u17_l6",
                    title = "Marga & Nama Lengkap",
                    subtitle = "Kosakata 姓, 姓名",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 姓, 姓名.",
                    newWords = listOf(
                        Word("w17_11", "姓", "xìng", "bermarga", "Kosakata HSK 2", "请问您贵姓。", "Qǐngwèn nín guì xìng", "Permisi, marga Anda apa?", hskLevel = 2),
                        Word("w17_12", "姓名", "xìngmíng", "nama lengkap", "Kosakata HSK 2", "请问您贵姓。", "Qǐngwèn nín guì xìng", "Permisi, marga Anda apa?", hskLevel = 2)
                    ),
                    exercises = bab17Stage6Part1Exercises,
                    exercisesPart1 = bab17Stage6Part1Exercises,
                    exercisesPart2 = bab17Stage6Part2Exercises
                ),
                Lesson(
                    id = "u17_l7",
                    title = "Nama & Diri Sendiri",
                    subtitle = "Kosakata 名, 自己",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 名, 自己.",
                    newWords = listOf(
                        Word("w17_13", "名", "míng", "nama / orang (satuan)", "Kosakata HSK 2", "我是一名学生。", "Wǒ shì yì míng xuéshēng", "Saya adalah seorang pelajar.", hskLevel = 2),
                        Word("w17_14", "自己", "zìjǐ", "diri sendiri", "Kosakata HSK 2", "我是一名学生。", "Wǒ shì yì míng xuéshēng", "Saya adalah seorang pelajar.", hskLevel = 2)
                    ),
                    exercises = bab17Stage7Part1Exercises,
                    exercisesPart1 = bab17Stage7Part1Exercises,
                    exercisesPart2 = bab17Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_18",
            unitNumber = 18,
            title = "Warna, Pakaian & Fisik",
            subtitle = "Warna & Merah, Putih & Hitam, Hijau & Celana, Satuan Panjang & Tas",
            bannerTitle = "Warna, Pakaian & Fisik",
            emoji = "",
            level = "Level 18 (HSK 2)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u18_n1", "Warna & Merah", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u18_l1"),
                PathNode("u18_n2", "Putih & Hitam", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u18_l2"),
                PathNode("u18_n3", "Hijau & Celana", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u18_l3"),
                PathNode("u18_n4", "Satuan Panjang & Tas", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u18_l4"),
                PathNode("u18_n5", "Jam Tangan & Postur", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u18_l5"),
                PathNode("u18_n6", "Tinggi & Panjang", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u18_l6"),
                PathNode("u18_n7", "Mata & Tangan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u18_l7"),
                PathNode("u18_n8", "Kuis Cerita Bab 18", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u18_l1"),
                PathNode("u18_n9", "Review & Checkpoint Bab 18", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u18_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u18_l1",
                    title = "Warna & Merah",
                    subtitle = "Kosakata 颜色, 红色",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 颜色, 红色.",
                    newWords = listOf(
                        Word("w18_1", "颜色", "yánsè", "warna", "Kosakata HSK 2", "你喜欢什么颜色。", "Nǐ xǐhuan shénme yánsè", "Kamu suka warna apa?", hskLevel = 2),
                        Word("w18_2", "红色", "hóngsè", "warna merah", "Kosakata HSK 2", "你喜欢什么颜色。", "Nǐ xǐhuan shénme yánsè", "Kamu suka warna apa?", hskLevel = 2)
                    ),
                    exercises = bab18Stage1Part1Exercises,
                    exercisesPart1 = bab18Stage1Part1Exercises,
                    exercisesPart2 = bab18Stage1Part2Exercises
                ),
                Lesson(
                    id = "u18_l2",
                    title = "Putih & Hitam",
                    subtitle = "Kosakata 白色, 黑色",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 白色, 黑色.",
                    newWords = listOf(
                        Word("w18_3", "白色", "báisè", "warna putih", "Kosakata HSK 2", "白色衬衫很干净。", "Báisè chènshān hěn gānjìng", "Kemeja putih sangat rapi.", hskLevel = 2),
                        Word("w18_4", "黑色", "hēisè", "warna hitam", "Kosakata HSK 2", "白色衬衫很干净。", "Báisè chènshān hěn gānjìng", "Kemeja putih sangat rapi.", hskLevel = 2)
                    ),
                    exercises = bab18Stage2Part1Exercises,
                    exercisesPart1 = bab18Stage2Part1Exercises,
                    exercisesPart2 = bab18Stage2Part2Exercises
                ),
                Lesson(
                    id = "u18_l3",
                    title = "Hijau & Celana",
                    subtitle = "Kosakata 绿色, 裤子",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 绿色, 裤子.",
                    newWords = listOf(
                        Word("w18_5", "绿色", "lǜsè", "warna hijau", "Kosakata HSK 2", "春天到处是绿色。", "Chūntiān dàochù shì lǜsè", "Musim semi di mana-mana berwarna hijau.", hskLevel = 2),
                        Word("w18_6", "裤子", "kùzi", "celana", "Kosakata HSK 2", "春天到处是绿色。", "Chūntiān dàochù shì lǜsè", "Musim semi di mana-mana berwarna hijau.", hskLevel = 2)
                    ),
                    exercises = bab18Stage3Part1Exercises,
                    exercisesPart1 = bab18Stage3Part1Exercises,
                    exercisesPart2 = bab18Stage3Part2Exercises
                ),
                Lesson(
                    id = "u18_l4",
                    title = "Satuan Panjang & Tas",
                    subtitle = "Kosakata 条, 包",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 条, 包.",
                    newWords = listOf(
                        Word("w18_7", "条", "tiáo", "helai / batang (benda panjang)", "Kosakata HSK 2", "这条街很热闹。", "Zhè tiáo jiē hěn rènao", "Jalan ini sangat ramai.", hskLevel = 2),
                        Word("w18_8", "包", "bāo", "tas", "Kosakata HSK 2", "这条街很热闹。", "Zhè tiáo jiē hěn rènao", "Jalan ini sangat ramai.", hskLevel = 2)
                    ),
                    exercises = bab18Stage4Part1Exercises,
                    exercisesPart1 = bab18Stage4Part1Exercises,
                    exercisesPart2 = bab18Stage4Part2Exercises
                ),
                Lesson(
                    id = "u18_l5",
                    title = "Jam Tangan & Postur",
                    subtitle = "Kosakata 手表, 个子",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 手表, 个子.",
                    newWords = listOf(
                        Word("w18_9", "手表", "shǒubiǎo", "jam tangan", "Kosakata HSK 2", "这块手表很精致。", "Zhè kuài shǒubiǎo hěn jīngzhì", "Jam tangan ini sangat elegan.", hskLevel = 2),
                        Word("w18_10", "个子", "gèzi", "tinggi badan / postur", "Kosakata HSK 2", "这块手表很精致。", "Zhè kuài shǒubiǎo hěn jīngzhì", "Jam tangan ini sangat elegan.", hskLevel = 2)
                    ),
                    exercises = bab18Stage5Part1Exercises,
                    exercisesPart1 = bab18Stage5Part1Exercises,
                    exercisesPart2 = bab18Stage5Part2Exercises
                ),
                Lesson(
                    id = "u18_l6",
                    title = "Tinggi & Panjang",
                    subtitle = "Kosakata 高, 长",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 高, 长.",
                    newWords = listOf(
                        Word("w18_11", "高", "gāo", "tinggi", "Kosakata HSK 2", "这座山非常高。", "Zhè zuò shān fēicháng gāo", "Gunung ini sangat tinggi.", hskLevel = 2),
                        Word("w18_12", "长", "cháng", "panjang", "Kosakata HSK 2", "这座山非常高。", "Zhè zuò shān fēicháng gāo", "Gunung ini sangat tinggi.", hskLevel = 2)
                    ),
                    exercises = bab18Stage6Part1Exercises,
                    exercisesPart1 = bab18Stage6Part1Exercises,
                    exercisesPart2 = bab18Stage6Part2Exercises
                ),
                Lesson(
                    id = "u18_l7",
                    title = "Mata & Tangan",
                    subtitle = "Kosakata 眼睛, 手",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 眼睛, 手.",
                    newWords = listOf(
                        Word("w18_13", "眼睛", "yǎnjing", "mata", "Kosakata HSK 2", "她眼睛又大又亮。", "Tā yǎnjing yòudà yòu liàng", "Matanya besar dan berbinar.", hskLevel = 2),
                        Word("w18_14", "手", "shǒu", "tangan", "Kosakata HSK 2", "她眼睛又大又亮。", "Tā yǎnjing yòudà yòu liàng", "Matanya besar dan berbinar.", hskLevel = 2)
                    ),
                    exercises = bab18Stage7Part1Exercises,
                    exercisesPart1 = bab18Stage7Part1Exercises,
                    exercisesPart2 = bab18Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_19",
            unitNumber = 19,
            title = "Kuliner, Minuman & Restoran",
            subtitle = "Rumah Makan & Memesan, Daging & Ikan, Teh Hitam & Teh Hijau, Teh Susu & Kopi",
            bannerTitle = "Kuliner, Minuman & Restoran",
            emoji = "",
            level = "Level 19 (HSK 2)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u19_n1", "Rumah Makan & Memesan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u19_l1"),
                PathNode("u19_n2", "Daging & Ikan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u19_l2"),
                PathNode("u19_n3", "Teh Hitam & Teh Hijau", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u19_l3"),
                PathNode("u19_n4", "Teh Susu & Kopi", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u19_l4"),
                PathNode("u19_n5", "Lumayan Bagus & Menarik", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u19_l5"),
                PathNode("u19_n6", "Membosankan & Rusak", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u19_l6"),
                PathNode("u19_n7", "Mencuci & Toilet", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u19_l7"),
                PathNode("u19_n8", "Kuis Cerita Bab 19", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u19_l1"),
                PathNode("u19_n9", "Review & Checkpoint Bab 19", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u19_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u19_l1",
                    title = "Rumah Makan & Memesan",
                    subtitle = "Kosakata 饭馆, 点",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 饭馆, 点.",
                    newWords = listOf(
                        Word("w19_1", "饭馆", "fànguǎn", "rumah makan / restoran", "Kosakata HSK 2", "这家饭馆很干净。", "Zhè jiā fànguǎn hěn gānjìng", "Rumah makan ini sangat bersih.", hskLevel = 2),
                        Word("w19_2", "点", "diǎn", "memesan (makanan)", "Kosakata HSK 2", "这家饭馆很干净。", "Zhè jiā fànguǎn hěn gānjìng", "Rumah makan ini sangat bersih.", hskLevel = 2)
                    ),
                    exercises = bab19Stage1Part1Exercises,
                    exercisesPart1 = bab19Stage1Part1Exercises,
                    exercisesPart2 = bab19Stage1Part2Exercises
                ),
                Lesson(
                    id = "u19_l2",
                    title = "Daging & Ikan",
                    subtitle = "Kosakata 肉, 鱼",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 肉, 鱼.",
                    newWords = listOf(
                        Word("w19_3", "肉", "ròu", "daging", "Kosakata HSK 2", "这道肉很香。", "Zhè dào ròu hěn xiāng", "Hidangan daging ini sangat harum.", hskLevel = 2),
                        Word("w19_4", "鱼", "yú", "ikan", "Kosakata HSK 2", "这道肉很香。", "Zhè dào ròu hěn xiāng", "Hidangan daging ini sangat harum.", hskLevel = 2)
                    ),
                    exercises = bab19Stage2Part1Exercises,
                    exercisesPart1 = bab19Stage2Part1Exercises,
                    exercisesPart2 = bab19Stage2Part2Exercises
                ),
                Lesson(
                    id = "u19_l3",
                    title = "Teh Hitam & Teh Hijau",
                    subtitle = "Kosakata 红茶, 绿茶",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 红茶, 绿茶.",
                    newWords = listOf(
                        Word("w19_5", "红茶", "hóngchá", "teh hitam", "Kosakata HSK 2", "冬天适合喝红茶。", "Dōngtiān shìhé hē hóngchá", "Musim dingin cocok minum teh hitam.", hskLevel = 2),
                        Word("w19_6", "绿茶", "lǜchá", "teh hijau", "Kosakata HSK 2", "冬天适合喝红茶。", "Dōngtiān shìhé hē hóngchá", "Musim dingin cocok minum teh hitam.", hskLevel = 2)
                    ),
                    exercises = bab19Stage3Part1Exercises,
                    exercisesPart1 = bab19Stage3Part1Exercises,
                    exercisesPart2 = bab19Stage3Part2Exercises
                ),
                Lesson(
                    id = "u19_l4",
                    title = "Teh Susu & Kopi",
                    subtitle = "Kosakata 奶茶, 咖啡",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 奶茶, 咖啡.",
                    newWords = listOf(
                        Word("w19_7", "奶茶", "nǎichá", "teh susu / boba", "Kosakata HSK 2", "请来一杯奶茶。", "Qǐng lái yì bēi nǎichá", "Tolong satu gelas teh susu.", hskLevel = 2),
                        Word("w19_8", "咖啡", "kāfēi", "kopi", "Kosakata HSK 2", "请来一杯奶茶。", "Qǐng lái yì bēi nǎichá", "Tolong satu gelas teh susu.", hskLevel = 2)
                    ),
                    exercises = bab19Stage4Part1Exercises,
                    exercisesPart1 = bab19Stage4Part1Exercises,
                    exercisesPart2 = bab19Stage4Part2Exercises
                ),
                Lesson(
                    id = "u19_l5",
                    title = "Lumayan Bagus & Menarik",
                    subtitle = "Kosakata 不错, 有意思",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 不错, 有意思.",
                    newWords = listOf(
                        Word("w19_9", "不错", "búcuò", "lumayan / bagus sekali", "Kosakata HSK 2", "这家店味道不错。", "Zhè jiā diàn wèidào búcuò", "Rasa di kedai ini lumayan enak.", hskLevel = 2),
                        Word("w19_10", "有意思", "yǒuyìsi", "menarik / seru", "Kosakata HSK 2", "这家店味道不错。", "Zhè jiā diàn wèidào búcuò", "Rasa di kedai ini lumayan enak.", hskLevel = 2)
                    ),
                    exercises = bab19Stage5Part1Exercises,
                    exercisesPart1 = bab19Stage5Part1Exercises,
                    exercisesPart2 = bab19Stage5Part2Exercises
                ),
                Lesson(
                    id = "u19_l6",
                    title = "Membosankan & Rusak",
                    subtitle = "Kosakata 没意思, 坏",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 没意思, 坏.",
                    newWords = listOf(
                        Word("w19_11", "没意思", "méiyìsi", "membosankan", "Kosakata HSK 2", "这部电影没意思。", "Zhè bù diànyǐng méiyìsi", "Film ini membosankan.", hskLevel = 2),
                        Word("w19_12", "坏", "huài", "rusak / basi / buruk", "Kosakata HSK 2", "这部电影没意思。", "Zhè bù diànyǐng méiyìsi", "Film ini membosankan.", hskLevel = 2)
                    ),
                    exercises = bab19Stage6Part1Exercises,
                    exercisesPart1 = bab19Stage6Part1Exercises,
                    exercisesPart2 = bab19Stage6Part2Exercises
                ),
                Lesson(
                    id = "u19_l7",
                    title = "Mencuci & Toilet",
                    subtitle = "Kosakata 洗, 洗手间",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 洗, 洗手间.",
                    newWords = listOf(
                        Word("w19_13", "洗", "xǐ", "mencuci", "Kosakata HSK 2", "苹果已经洗干净了。", "Píngguǒ yǐjīng xǐ gānjìng le", "Apelnya sudah dicuci bersih.", hskLevel = 2),
                        Word("w19_14", "洗手间", "xǐshǒujiān", "toilet / kamar kecil", "Kosakata HSK 2", "苹果已经洗干净了。", "Píngguǒ yǐjīng xǐ gānjìng le", "Apelnya sudah dicuci bersih.", hskLevel = 2)
                    ),
                    exercises = bab19Stage7Part1Exercises,
                    exercisesPart1 = bab19Stage7Part1Exercises,
                    exercisesPart2 = bab19Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_20",
            unitNumber = 20,
            title = "Tata Ruang & Posisi",
            subtitle = "Kiri & Sebelah Kiri, Kanan & Sebelah Kanan, Depan & Belakang, Di Samping & Sisi",
            bannerTitle = "Tata Ruang & Posisi",
            emoji = "",
            level = "Level 20 (HSK 2)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u20_n1", "Kiri & Sebelah Kiri", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u20_l1"),
                PathNode("u20_n2", "Kanan & Sebelah Kanan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u20_l2"),
                PathNode("u20_n3", "Depan & Belakang", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u20_l3"),
                PathNode("u20_n4", "Di Samping & Sisi", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u20_l4"),
                PathNode("u20_n5", "Di Dalam & Di Luar", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u20_l5"),
                PathNode("u20_n6", "Di Atas & Di Bawah", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u20_l6"),
                PathNode("u20_n7", "Gedung & Ruangan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u20_l7"),
                PathNode("u20_n8", "Kuis Cerita Bab 20", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u20_l1"),
                PathNode("u20_n9", "Review & Checkpoint Bab 20", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u20_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u20_l1",
                    title = "Kiri & Sebelah Kiri",
                    subtitle = "Kosakata 左, 左边",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 左, 左边.",
                    newWords = listOf(
                        Word("w20_1", "左", "zuǒ", "kiri", "Kosakata HSK 2", "前面路口往左拐。", "Qiánmiàn lùkǒu wǎng zuǒ guǎi", "Di persimpangan depan belok kiri.", hskLevel = 2),
                        Word("w20_2", "左边", "zuǒbian", "sebelah kiri", "Kosakata HSK 2", "前面路口往左拐。", "Qiánmiàn lùkǒu wǎng zuǒ guǎi", "Di persimpangan depan belok kiri.", hskLevel = 2)
                    ),
                    exercises = bab20Stage1Part1Exercises,
                    exercisesPart1 = bab20Stage1Part1Exercises,
                    exercisesPart2 = bab20Stage1Part2Exercises
                ),
                Lesson(
                    id = "u20_l2",
                    title = "Kanan & Sebelah Kanan",
                    subtitle = "Kosakata 右, 右边",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 右, 右边.",
                    newWords = listOf(
                        Word("w20_3", "右", "yòu", "kanan", "Kosakata HSK 2", "下个路口往右拐。", "Xiàgè lùkǒu wǎng yòu guǎi", "Persimpangan berikutnya belok kanan.", hskLevel = 2),
                        Word("w20_4", "右边", "yòubian", "sebelah kanan", "Kosakata HSK 2", "下个路口往右拐。", "Xiàgè lùkǒu wǎng yòu guǎi", "Persimpangan berikutnya belok kanan.", hskLevel = 2)
                    ),
                    exercises = bab20Stage2Part1Exercises,
                    exercisesPart1 = bab20Stage2Part1Exercises,
                    exercisesPart2 = bab20Stage2Part2Exercises
                ),
                Lesson(
                    id = "u20_l3",
                    title = "Depan & Belakang",
                    subtitle = "Kosakata 前面, 后面",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 前面, 后面.",
                    newWords = listOf(
                        Word("w20_5", "前面", "qiánmiàn", "di depan", "Kosakata HSK 2", "前面就是地铁站。", "Qiánmiàn jiùshì dìtiězhàn", "Di depan persis stasiun MRT.", hskLevel = 2),
                        Word("w20_6", "后面", "hòumiàn", "di belakang", "Kosakata HSK 2", "前面就是地铁站。", "Qiánmiàn jiùshì dìtiězhàn", "Di depan persis stasiun MRT.", hskLevel = 2)
                    ),
                    exercises = bab20Stage3Part1Exercises,
                    exercisesPart1 = bab20Stage3Part1Exercises,
                    exercisesPart2 = bab20Stage3Part2Exercises
                ),
                Lesson(
                    id = "u20_l4",
                    title = "Di Samping & Sisi",
                    subtitle = "Kosakata 旁边, 面",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 旁边, 面.",
                    newWords = listOf(
                        Word("w20_7", "旁边", "pángbiān", "di samping", "Kosakata HSK 2", "请坐在我旁边。", "Qǐng zuò zài wǒ pángbiān", "Silakan duduk di samping saya.", hskLevel = 2),
                        Word("w20_8", "面", "miàn", "sisi / permukaan", "Kosakata HSK 2", "请坐在我旁边。", "Qǐng zuò zài wǒ pángbiān", "Silakan duduk di samping saya.", hskLevel = 2)
                    ),
                    exercises = bab20Stage4Part1Exercises,
                    exercisesPart1 = bab20Stage4Part1Exercises,
                    exercisesPart2 = bab20Stage4Part2Exercises
                ),
                Lesson(
                    id = "u20_l5",
                    title = "Di Dalam & Di Luar",
                    subtitle = "Kosakata 里面, 外面",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 里面, 外面.",
                    newWords = listOf(
                        Word("w20_9", "里面", "lǐmiàn", "di dalam", "Kosakata HSK 2", "盒子里面是什么。", "Hézi lǐmiàn shì shénme", "Di dalam kotak ada apa?", hskLevel = 2),
                        Word("w20_10", "外面", "wàimiàn", "di luar", "Kosakata HSK 2", "盒子里面是什么。", "Hézi lǐmiàn shì shénme", "Di dalam kotak ada apa?", hskLevel = 2)
                    ),
                    exercises = bab20Stage5Part1Exercises,
                    exercisesPart1 = bab20Stage5Part1Exercises,
                    exercisesPart2 = bab20Stage5Part2Exercises
                ),
                Lesson(
                    id = "u20_l6",
                    title = "Di Atas & Di Bawah",
                    subtitle = "Kosakata 上面, 下面",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 上面, 下面.",
                    newWords = listOf(
                        Word("w20_11", "上面", "shàngmiàn", "di atas", "Kosakata HSK 2", "书架上面放着词典。", "Shūjià shàngmiàn fàngzhe cídiǎn", "Di atas rak buku ada kamus.", hskLevel = 2),
                        Word("w20_12", "下面", "xiàmiàn", "di bawah", "Kosakata HSK 2", "书架上面放着词典。", "Shūjià shàngmiàn fàngzhe cídiǎn", "Di atas rak buku ada kamus.", hskLevel = 2)
                    ),
                    exercises = bab20Stage6Part1Exercises,
                    exercisesPart1 = bab20Stage6Part1Exercises,
                    exercisesPart2 = bab20Stage6Part2Exercises
                ),
                Lesson(
                    id = "u20_l7",
                    title = "Gedung & Ruangan",
                    subtitle = "Kosakata 楼, 间",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 楼, 间.",
                    newWords = listOf(
                        Word("w20_13", "楼", "lóu", "gedung / lantai", "Kosakata HSK 2", "我们住在五楼。", "Wǒmen zhù zài wǔ lóu", "Kami tinggal di lantai lima.", hskLevel = 2),
                        Word("w20_14", "间", "jiān", "ruang / satuan kamar", "Kosakata HSK 2", "我们住在五楼。", "Wǒmen zhù zài wǔ lóu", "Kami tinggal di lantai lima.", hskLevel = 2)
                    ),
                    exercises = bab20Stage7Part1Exercises,
                    exercisesPart1 = bab20Stage7Part1Exercises,
                    exercisesPart2 = bab20Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_21",
            unitNumber = 21,
            title = "Pergerakan & Arah Gerak",
            subtitle = "Masuk & Masuk ke Sini, Masuk ke Sana & Keluar, Keluar ke Sini & ke Sana, Keluar Rumah & Naik ke Sini",
            bannerTitle = "Pergerakan & Arah Gerak",
            emoji = "",
            level = "Level 21 (HSK 2)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u21_n1", "Masuk & Masuk ke Sini", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u21_l1"),
                PathNode("u21_n2", "Masuk ke Sana & Keluar", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u21_l2"),
                PathNode("u21_n3", "Keluar ke Sini & ke Sana", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u21_l3"),
                PathNode("u21_n4", "Keluar Rumah & Naik ke Sini", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u21_l4"),
                PathNode("u21_n5", "Naik ke Sana & Turun ke Sini", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u21_l5"),
                PathNode("u21_n6", "Turun ke Sana & Datang ke Sini", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u21_l6"),
                PathNode("u21_n7", "Ke Sana, Kembali & Pulang", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u21_l7"),
                PathNode("u21_n8", "Kuis Cerita Bab 21", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u21_l1"),
                PathNode("u21_n9", "Review & Checkpoint Bab 21", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u21_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u21_l1",
                    title = "Masuk & Masuk ke Sini",
                    subtitle = "Kosakata 进, 进来",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 进, 进来.",
                    newWords = listOf(
                        Word("w21_1", "进", "jìn", "masuk", "Kosakata HSK 2", "请进别客气。", "Qǐng jìn bié kèqi", "Silakan masuk, jangan sungkan.", hskLevel = 2),
                        Word("w21_2", "进来", "jìnlái", "masuk ke sini", "Kosakata HSK 2", "请进别客气。", "Qǐng jìn bié kèqi", "Silakan masuk, jangan sungkan.", hskLevel = 2)
                    ),
                    exercises = bab21Stage1Part1Exercises,
                    exercisesPart1 = bab21Stage1Part1Exercises,
                    exercisesPart2 = bab21Stage1Part2Exercises
                ),
                Lesson(
                    id = "u21_l2",
                    title = "Masuk ke Sana & Keluar",
                    subtitle = "Kosakata 进去, 出",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 进去, 出.",
                    newWords = listOf(
                        Word("w21_3", "进去", "jìnqù", "masuk ke sana", "Kosakata HSK 2", "我们一起进去看看。", "Wǒmen yìqǐ jìnqù kànkan", "Yuk kita masuk ke sana melihat-lihat.", hskLevel = 2),
                        Word("w21_4", "出", "chū", "keluar", "Kosakata HSK 2", "我们一起进去看看。", "Wǒmen yìqǐ jìnqù kànkan", "Yuk kita masuk ke sana melihat-lihat.", hskLevel = 2)
                    ),
                    exercises = bab21Stage2Part1Exercises,
                    exercisesPart1 = bab21Stage2Part1Exercises,
                    exercisesPart2 = bab21Stage2Part2Exercises
                ),
                Lesson(
                    id = "u21_l3",
                    title = "Keluar ke Sini & ke Sana",
                    subtitle = "Kosakata 出来, 出去",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 出来, 出去.",
                    newWords = listOf(
                        Word("w21_5", "出来", "chūlái", "keluar ke sini", "Kosakata HSK 2", "雨停了太阳出来了。", "Yǔtíng le tàiyáng chūlái le", "Hujan berhenti, matahari sudah keluar.", hskLevel = 2),
                        Word("w21_6", "出去", "chūqù", "keluar ke sana", "Kosakata HSK 2", "雨停了太阳出来了。", "Yǔtíng le tàiyáng chūlái le", "Hujan berhenti, matahari sudah keluar.", hskLevel = 2)
                    ),
                    exercises = bab21Stage3Part1Exercises,
                    exercisesPart1 = bab21Stage3Part1Exercises,
                    exercisesPart2 = bab21Stage3Part2Exercises
                ),
                Lesson(
                    id = "u21_l4",
                    title = "Keluar Rumah & Naik ke Sini",
                    subtitle = "Kosakata 出门, 上来",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 出门, 上来.",
                    newWords = listOf(
                        Word("w21_7", "出门", "chūmén", "keluar rumah", "Kosakata HSK 2", "出门记得带钥匙。", "Chūmén jìde dài yàoshi", "Keluar rumah ingat bawa kunci.", hskLevel = 2),
                        Word("w21_8", "上来", "shànglái", "naik ke sini", "Kosakata HSK 2", "出门记得带钥匙。", "Chūmén jìde dài yàoshi", "Keluar rumah ingat bawa kunci.", hskLevel = 2)
                    ),
                    exercises = bab21Stage4Part1Exercises,
                    exercisesPart1 = bab21Stage4Part1Exercises,
                    exercisesPart2 = bab21Stage4Part2Exercises
                ),
                Lesson(
                    id = "u21_l5",
                    title = "Naik ke Sana & Turun ke Sini",
                    subtitle = "Kosakata 上去, 下来",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 上去, 下来.",
                    newWords = listOf(
                        Word("w21_9", "上去", "shàngqù", "naik ke sana", "Kosakata HSK 2", "我们坐电梯上去吧。", "Wǒmen zuò diàntī shàngqù ba", "Kita naik lift ke atas yuk.", hskLevel = 2),
                        Word("w21_10", "下来", "xiàlái", "turun ke sini", "Kosakata HSK 2", "我们坐电梯上去吧。", "Wǒmen zuò diàntī shàngqù ba", "Kita naik lift ke atas yuk.", hskLevel = 2)
                    ),
                    exercises = bab21Stage5Part1Exercises,
                    exercisesPart1 = bab21Stage5Part1Exercises,
                    exercisesPart2 = bab21Stage5Part2Exercises
                ),
                Lesson(
                    id = "u21_l6",
                    title = "Turun ke Sana & Datang ke Sini",
                    subtitle = "Kosakata 下去, 过来",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 下去, 过来.",
                    newWords = listOf(
                        Word("w21_11", "下去", "xiàqù", "turun ke sana", "Kosakata HSK 2", "我下去拿个快递。", "Wǒ xiàqù ná gè kuàidì", "Saya turun sebentar mengambil paket.", hskLevel = 2),
                        Word("w21_12", "过来", "guòlái", "kemari / menyeberang ke sini", "Kosakata HSK 2", "我下去拿个快递。", "Wǒ xiàqù ná gè kuàidì", "Saya turun sebentar mengambil paket.", hskLevel = 2)
                    ),
                    exercises = bab21Stage6Part1Exercises,
                    exercisesPart1 = bab21Stage6Part1Exercises,
                    exercisesPart2 = bab21Stage6Part2Exercises
                ),
                Lesson(
                    id = "u21_l7",
                    title = "Ke Sana, Kembali & Pulang",
                    subtitle = "Kosakata 过去, 回来, 回去",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 过去, 回来, 回去.",
                    newWords = listOf(
                        Word("w21_13", "过去", "guòqù", "ke sana / masa lalu", "Kosakata HSK 2", "我马上过去找你。", "Wǒ mǎshàng guòqù zhǎo nǐ", "Saya segera ke sana menemuimu.", hskLevel = 2),
                        Word("w21_14", "回来", "huílái", "kembali ke sini", "Kosakata HSK 2", "我马上过去找你。", "Wǒ mǎshàng guòqù zhǎo nǐ", "Saya segera ke sana menemuimu.", hskLevel = 2),
                        Word("w21_15", "回去", "huíqù", "pulang / kembali ke sana", "Kosakata HSK 2", "我马上过去找你。", "Wǒ mǎshàng guòqù zhǎo nǐ", "Saya segera ke sana menemuimu.", hskLevel = 2)
                    ),
                    exercises = bab21Stage7Part1Exercises,
                    exercisesPart1 = bab21Stage7Part1Exercises,
                    exercisesPart2 = bab21Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_22",
            unitNumber = 22,
            title = "Transportasi, Rute & Kecepatan",
            subtitle = "Bus Kota & MRT, Halte & Stasiun, Naik Taksi & Berjalan, Jalan Kaki & Jalan Raya",
            bannerTitle = "Transportasi, Rute & Kecepatan",
            emoji = "",
            level = "Level 22 (HSK 2)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u22_n1", "Bus Kota & MRT", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u22_l1"),
                PathNode("u22_n2", "Halte & Stasiun", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u22_l2"),
                PathNode("u22_n3", "Naik Taksi & Berjalan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u22_l3"),
                PathNode("u22_n4", "Jalan Kaki & Jalan Raya", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u22_l4"),
                PathNode("u22_n5", "Di Jalan & Berjarak", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u22_l5"),
                PathNode("u22_n6", "Jauh & Dekat", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u22_l6"),
                PathNode("u22_n7", "Cepat, Lambat & Menuju", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u22_l7"),
                PathNode("u22_n8", "Kuis Cerita Bab 22", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u22_l1"),
                PathNode("u22_n9", "Review & Checkpoint Bab 22", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u22_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u22_l1",
                    title = "Bus Kota & MRT",
                    subtitle = "Kosakata 公交车, 地铁",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 公交车, 地铁.",
                    newWords = listOf(
                        Word("w22_1", "公交车", "gōngjiāochē", "bus kota", "Kosakata HSK 2", "我坐公交车去学校。", "Wǒ zuò gōngjiāochē qù xuéxiào", "Saya naik bus kota pergi ke sekolah.", hskLevel = 2),
                        Word("w22_2", "地铁", "dìtiě", "kereta bawah tanah / MRT", "Kosakata HSK 2", "我坐公交车去学校。", "Wǒ zuò gōngjiāochē qù xuéxiào", "Saya naik bus kota pergi ke sekolah.", hskLevel = 2)
                    ),
                    exercises = bab22Stage1Part1Exercises,
                    exercisesPart1 = bab22Stage1Part1Exercises,
                    exercisesPart2 = bab22Stage1Part2Exercises
                ),
                Lesson(
                    id = "u22_l2",
                    title = "Halte & Stasiun",
                    subtitle = "Kosakata 车站, 站",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 车站, 站.",
                    newWords = listOf(
                        Word("w22_3", "车站", "chēzhàn", "halte / stasiun", "Kosakata HSK 2", "前面就是车站。", "Qiánmiàn jiù shì chēzhàn", "Di depan persis adalah halte.", hskLevel = 2),
                        Word("w22_4", "站", "zhàn", "stasiun / pemberhentian / berdiri", "Kosakata HSK 2", "前面就是车站。", "Qiánmiàn jiù shì chēzhàn", "Di depan persis adalah halte.", hskLevel = 2)
                    ),
                    exercises = bab22Stage2Part1Exercises,
                    exercisesPart1 = bab22Stage2Part1Exercises,
                    exercisesPart2 = bab22Stage2Part2Exercises
                ),
                Lesson(
                    id = "u22_l3",
                    title = "Naik Taksi & Berjalan",
                    subtitle = "Kosakata 打车, 走",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 打车, 走.",
                    newWords = listOf(
                        Word("w22_5", "打车", "dǎchē", "naik taksi / pesan ojek mobil", "Kosakata HSK 2", "行李多咱们打车吧。", "Xíngli duō zánmen dǎchē ba", "Barang bawaan banyak, kita naik taksi saja ya.", hskLevel = 2),
                        Word("w22_6", "走", "zǒu", "berjalan / pergi", "Kosakata HSK 2", "行李多咱们打车吧。", "Xíngli duō zánmen dǎchē ba", "Barang bawaan banyak, kita naik taksi saja ya.", hskLevel = 2)
                    ),
                    exercises = bab22Stage3Part1Exercises,
                    exercisesPart1 = bab22Stage3Part1Exercises,
                    exercisesPart2 = bab22Stage3Part2Exercises
                ),
                Lesson(
                    id = "u22_l4",
                    title = "Jalan Kaki & Jalan Raya",
                    subtitle = "Kosakata 走路, 路",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 走路, 路.",
                    newWords = listOf(
                        Word("w22_7", "走路", "zǒulù", "berjalan kaki", "Kosakata HSK 2", "我喜欢走路去上班。", "Wǒ xǐhuan zǒulù qù shàngbān", "Saya suka jalan kaki pergi kerja.", hskLevel = 2),
                        Word("w22_8", "路", "lù", "jalan", "Kosakata HSK 2", "我喜欢走路去上班。", "Wǒ xǐhuan zǒulù qù shàngbān", "Saya suka jalan kaki pergi kerja.", hskLevel = 2)
                    ),
                    exercises = bab22Stage4Part1Exercises,
                    exercisesPart1 = bab22Stage4Part1Exercises,
                    exercisesPart2 = bab22Stage4Part2Exercises
                ),
                Lesson(
                    id = "u22_l5",
                    title = "Di Jalan & Berjarak",
                    subtitle = "Kosakata 路上, 离",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 路上, 离.",
                    newWords = listOf(
                        Word("w22_9", "路上", "lùshang", "di jalan / dalam perjalanan", "Kosakata HSK 2", "路上请注意安全。", "Lùshang qǐng zhùyì ānquán", "Hati-hati di jalan ya.", hskLevel = 2),
                        Word("w22_10", "离", "lí", "berjarak dari", "Kosakata HSK 2", "路上请注意安全。", "Lùshang qǐng zhùyì ānquán", "Hati-hati di jalan ya.", hskLevel = 2)
                    ),
                    exercises = bab22Stage5Part1Exercises,
                    exercisesPart1 = bab22Stage5Part1Exercises,
                    exercisesPart2 = bab22Stage5Part2Exercises
                ),
                Lesson(
                    id = "u22_l6",
                    title = "Jauh & Dekat",
                    subtitle = "Kosakata 远, 近",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 远, 近.",
                    newWords = listOf(
                        Word("w22_11", "远", "yuǎn", "jauh", "Kosakata HSK 2", "机场离市中心有点儿远。", "Jīchǎng lí shìzhōngxīn yǒudiǎnr yuǎn", "Bandara agak jauh dari pusat kota.", hskLevel = 2),
                        Word("w22_12", "近", "jìn", "dekat", "Kosakata HSK 2", "机场离市中心有点儿远。", "Jīchǎng lí shìzhōngxīn yǒudiǎnr yuǎn", "Bandara agak jauh dari pusat kota.", hskLevel = 2)
                    ),
                    exercises = bab22Stage6Part1Exercises,
                    exercisesPart1 = bab22Stage6Part1Exercises,
                    exercisesPart2 = bab22Stage6Part2Exercises
                ),
                Lesson(
                    id = "u22_l7",
                    title = "Cepat, Lambat & Menuju",
                    subtitle = "Kosakata 快, 慢, 往",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 快, 慢, 往.",
                    newWords = listOf(
                        Word("w22_13", "快", "kuài", "cepat", "Kosakata HSK 2", "高铁跑得非常快。", "Gāotiě pǎode fēicháng kuài", "Kereta cepat melaju sangat kencang.", hskLevel = 2),
                        Word("w22_14", "慢", "màn", "lambat / pelan", "Kosakata HSK 2", "高铁跑得非常快。", "Gāotiě pǎode fēicháng kuài", "Kereta cepat melaju sangat kencang.", hskLevel = 2),
                        Word("w22_15", "往", "wǎng", "menuju / ke arah", "Kosakata HSK 2", "高铁跑得非常快。", "Gāotiě pǎode fēicháng kuài", "Kereta cepat melaju sangat kencang.", hskLevel = 2)
                    ),
                    exercises = bab22Stage7Part1Exercises,
                    exercisesPart1 = bab22Stage7Part1Exercises,
                    exercisesPart2 = bab22Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_23",
            unitNumber = 23,
            title = "Wisata, Bandara & Luar Negeri",
            subtitle = "Berwisata & Luar Negeri, Ke Luar Negeri & Bandara, Tiket Pesawat & Terbang, Tiket & Tiket Masuk",
            bannerTitle = "Wisata, Bandara & Luar Negeri",
            emoji = "",
            level = "Level 23 (HSK 2)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u23_n1", "Berwisata & Luar Negeri", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u23_l1"),
                PathNode("u23_n2", "Ke Luar Negeri & Bandara", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u23_l2"),
                PathNode("u23_n3", "Tiket Pesawat & Terbang", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u23_l3"),
                PathNode("u23_n4", "Tiket & Tiket Masuk", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u23_l4"),
                PathNode("u23_n5", "Hotel & Pernah / Merayakan", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u23_l5"),
                PathNode("u23_n6", "Merayakan Tahun Baru & Persiapan", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u23_l6"),
                PathNode("u23_n7", "Mengantar / Memberi & Mengambil", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u23_l7"),
                PathNode("u23_n8", "Kuis Cerita Bab 23", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u23_l1"),
                PathNode("u23_n9", "Review & Checkpoint Bab 23", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u23_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u23_l1",
                    title = "Berwisata & Luar Negeri",
                    subtitle = "Kosakata 旅游, 外国",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 旅游, 外国.",
                    newWords = listOf(
                        Word("w23_1", "旅游", "lǚyóu", "berwisata", "Kosakata HSK 2", "我非常喜欢旅游。", "Wǒ fēicháng xǐhuan lǚyóu", "Saya sangat suka berwisata.", hskLevel = 2),
                        Word("w23_2", "外国", "wàiguó", "luar negeri", "Kosakata HSK 2", "我非常喜欢旅游。", "Wǒ fēicháng xǐhuan lǚyóu", "Saya sangat suka berwisata.", hskLevel = 2)
                    ),
                    exercises = bab23Stage1Part1Exercises,
                    exercisesPart1 = bab23Stage1Part1Exercises,
                    exercisesPart2 = bab23Stage1Part2Exercises
                ),
                Lesson(
                    id = "u23_l2",
                    title = "Ke Luar Negeri & Bandara",
                    subtitle = "Kosakata 出国, 机场",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 出国, 机场.",
                    newWords = listOf(
                        Word("w23_3", "出国", "chūguó", "pergi ke luar negeri", "Kosakata HSK 2", "姐姐明年出国留学。", "Jiějie míngtiān chūguó liúxué", "Kakak tahun depan kuliah ke luar negeri.", hskLevel = 2),
                        Word("w23_4", "机场", "jīchǎng", "bandara", "Kosakata HSK 2", "姐姐明年出国留学。", "Jiějie míngtiān chūguó liúxué", "Kakak tahun depan kuliah ke luar negeri.", hskLevel = 2)
                    ),
                    exercises = bab23Stage2Part1Exercises,
                    exercisesPart1 = bab23Stage2Part1Exercises,
                    exercisesPart2 = bab23Stage2Part2Exercises
                ),
                Lesson(
                    id = "u23_l3",
                    title = "Tiket Pesawat & Terbang",
                    subtitle = "Kosakata 机票, 飞",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 机票, 飞.",
                    newWords = listOf(
                        Word("w23_5", "机票", "jīpiào", "tiket pesawat", "Kosakata HSK 2", "我买好往返机票了。", "Wǒ mǎihǎo wǎngfǎn jīpiào le", "Saya sudah membeli tiket pesawat pulang-pergi.", hskLevel = 2),
                        Word("w23_6", "飞", "fēi", "terbang", "Kosakata HSK 2", "我买好往返机票了。", "Wǒ mǎihǎo wǎngfǎn jīpiào le", "Saya sudah membeli tiket pesawat pulang-pergi.", hskLevel = 2)
                    ),
                    exercises = bab23Stage3Part1Exercises,
                    exercisesPart1 = bab23Stage3Part1Exercises,
                    exercisesPart2 = bab23Stage3Part2Exercises
                ),
                Lesson(
                    id = "u23_l4",
                    title = "Tiket & Tiket Masuk",
                    subtitle = "Kosakata 票, 门票",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 票, 门票.",
                    newWords = listOf(
                        Word("w23_7", "票", "piào", "tiket", "Kosakata HSK 2", "请提前准备好票。", "Qǐng tíqián zhǔnbèi hǎo piào", "Harap siapkan tiket terlebih dahulu.", hskLevel = 2),
                        Word("w23_8", "门票", "ménpiào", "tiket masuk", "Kosakata HSK 2", "请提前准备好票。", "Qǐng tíqián zhǔnbèi hǎo piào", "Harap siapkan tiket terlebih dahulu.", hskLevel = 2)
                    ),
                    exercises = bab23Stage4Part1Exercises,
                    exercisesPart1 = bab23Stage4Part1Exercises,
                    exercisesPart2 = bab23Stage4Part2Exercises
                ),
                Lesson(
                    id = "u23_l5",
                    title = "Hotel & Pernah / Merayakan",
                    subtitle = "Kosakata 酒店, 过",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 酒店, 过.",
                    newWords = listOf(
                        Word("w23_9", "酒店", "jiǔdiàn", "hotel", "Kosakata HSK 2", "这家酒店很干净。", "Zhè jiā jiǔdiàn hěn gānjìng", "Hotel ini sangat bersih.", hskLevel = 2),
                        Word("w23_10", "过", "guò", "pernah / merayakan / melewati", "Kosakata HSK 2", "这家酒店很干净。", "Zhè jiā jiǔdiàn hěn gānjìng", "Hotel ini sangat bersih.", hskLevel = 2)
                    ),
                    exercises = bab23Stage5Part1Exercises,
                    exercisesPart1 = bab23Stage5Part1Exercises,
                    exercisesPart2 = bab23Stage5Part2Exercises
                ),
                Lesson(
                    id = "u23_l6",
                    title = "Merayakan Tahun Baru & Persiapan",
                    subtitle = "Kosakata 过年, 准备",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 过年, 准备.",
                    newWords = listOf(
                        Word("w23_11", "过年", "guònián", "merayakan Tahun Baru Imlek", "Kosakata HSK 2", "过年全家一起团圆。", "Guònián quánjiā yìqǐ tuányuán", "Saat Imlek seluruh keluarga berkumpul bersama.", hskLevel = 2),
                        Word("w23_12", "准备", "zhǔnbèi", "mempersiapkan / bersiap", "Kosakata HSK 2", "过年全家一起团圆。", "Guònián quánjiā yìqǐ tuányuán", "Saat Imlek seluruh keluarga berkumpul bersama.", hskLevel = 2)
                    ),
                    exercises = bab23Stage6Part1Exercises,
                    exercisesPart1 = bab23Stage6Part1Exercises,
                    exercisesPart2 = bab23Stage6Part2Exercises
                ),
                Lesson(
                    id = "u23_l7",
                    title = "Mengantar / Memberi & Mengambil",
                    subtitle = "Kosakata 送, 拿",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 送, 拿.",
                    newWords = listOf(
                        Word("w23_13", "送", "sòng", "mengantar / memberi hadiah", "Kosakata HSK 2", "明天我去机场送你。", "Míngtiān wǒqù jīchǎng sòng nǐ", "Besok saya mengantarmu ke bandara.", hskLevel = 2),
                        Word("w23_14", "拿", "ná", "mengambil / memegang", "Kosakata HSK 2", "明天我去机场送你。", "Míngtiān wǒqù jīchǎng sòng nǐ", "Besok saya mengantarmu ke bandara.", hskLevel = 2)
                    ),
                    exercises = bab23Stage7Part1Exercises,
                    exercisesPart1 = bab23Stage7Part1Exercises,
                    exercisesPart2 = bab23Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_24",
            unitNumber = 24,
            title = "Kampus, Kelas & Ujian",
            subtitle = "SMA & Kelas, Ruang Kelas & Tahun Ajaran Baru, Buku Catatan, Pena & Tas Sekolah, Pintu & Depan Pintu",
            bannerTitle = "Kampus, Kelas & Ujian",
            emoji = "",
            level = "Level 24 (HSK 2)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u24_n1", "SMA & Kelas", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u24_l1"),
                PathNode("u24_n2", "Ruang Kelas & Tahun Ajaran Baru", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u24_l2"),
                PathNode("u24_n3", "Buku Catatan, Pena & Tas Sekolah", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u24_l3"),
                PathNode("u24_n4", "Pintu & Depan Pintu", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u24_l4"),
                PathNode("u24_n5", "Mengajar & Mengerti", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u24_l5"),
                PathNode("u24_n6", "Kosakata & Mulai", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u24_l6"),
                PathNode("u24_n7", "Menguji, Ujian, Soal & Salah", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u24_l7"),
                PathNode("u24_n8", "Soal & Salah", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u24_l8"),
                PathNode("u24_n9", "Kuis Cerita Bab 24", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u24_l1"),
                PathNode("u24_n10", "Review & Checkpoint Bab 24", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u24_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u24_l1",
                    title = "SMA & Kelas",
                    subtitle = "Kosakata 高中, 班",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 高中, 班.",
                    newWords = listOf(
                        Word("w24_1", "高中", "gāozhōng", "SMA", "Kosakata HSK 2", "妹妹今年上高中。", "Mèimei jīnnián shàng gāozhōng", "Adik perempuan tahun ini masuk SMA.", hskLevel = 2),
                        Word("w24_2", "班", "bān", "kelas / rombongan", "Kosakata HSK 2", "妹妹今年上高中。", "Mèimei jīnnián shàng gāozhōng", "Adik perempuan tahun ini masuk SMA.", hskLevel = 2)
                    ),
                    exercises = bab24Stage1Part1Exercises,
                    exercisesPart1 = bab24Stage1Part1Exercises,
                    exercisesPart2 = bab24Stage1Part2Exercises
                ),
                Lesson(
                    id = "u24_l2",
                    title = "Ruang Kelas & Tahun Ajaran Baru",
                    subtitle = "Kosakata 教室, 开学",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 教室, 开学.",
                    newWords = listOf(
                        Word("w24_3", "教室", "jiàoshì", "ruang kelas", "Kosakata HSK 2", "教室里非常明亮。", "Jiàoshì lǐ fēicháng míngliàng", "Di dalam ruang kelas sangat terang.", hskLevel = 2),
                        Word("w24_4", "开学", "kāixué", "masuk sekolah / awal semester", "Kosakata HSK 2", "教室里非常明亮。", "Jiàoshì lǐ fēicháng míngliàng", "Di dalam ruang kelas sangat terang.", hskLevel = 2)
                    ),
                    exercises = bab24Stage2Part1Exercises,
                    exercisesPart1 = bab24Stage2Part1Exercises,
                    exercisesPart2 = bab24Stage2Part2Exercises
                ),
                Lesson(
                    id = "u24_l3",
                    title = "Buku Catatan, Pena & Tas Sekolah",
                    subtitle = "Kosakata 本子, 笔, 书包",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 本子, 笔, 书包.",
                    newWords = listOf(
                        Word("w24_5", "本子", "běnzi", "buku tulis / buku catatan", "Kosakata HSK 2", "请拿出你的本子。", "Qǐng ná chū nǐde běnzi", "Silakan keluarkan buku catatanmu.", hskLevel = 2),
                        Word("w24_6", "笔", "bǐ", "pena / bolpoin", "Kosakata HSK 2", "请拿出你的本子。", "Qǐng ná chū nǐde běnzi", "Silakan keluarkan buku catatanmu.", hskLevel = 2),
                        Word("w24_7", "书包", "shūbāo", "tas sekolah", "Kosakata HSK 2", "请拿出你的本子。", "Qǐng ná chū nǐde běnzi", "Silakan keluarkan buku catatanmu.", hskLevel = 2)
                    ),
                    exercises = bab24Stage3Part1Exercises,
                    exercisesPart1 = bab24Stage3Part1Exercises,
                    exercisesPart2 = bab24Stage3Part2Exercises
                ),
                Lesson(
                    id = "u24_l4",
                    title = "Pintu & Depan Pintu",
                    subtitle = "Kosakata 门, 门口",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 门, 门口.",
                    newWords = listOf(
                        Word("w24_8", "门", "mén", "pintu", "Kosakata HSK 2", "请随手关一下门。", "Qǐng suíshǒu guān yíxià mén", "Tolong tutup pintu setelah lewat.", hskLevel = 2),
                        Word("w24_9", "门口", "ménkǒu", "depan pintu / gerbang", "Kosakata HSK 2", "请随手关一下门。", "Qǐng suíshǒu guān yíxià mén", "Tolong tutup pintu setelah lewat.", hskLevel = 2)
                    ),
                    exercises = bab24Stage4Part1Exercises,
                    exercisesPart1 = bab24Stage4Part1Exercises,
                    exercisesPart2 = bab24Stage4Part2Exercises
                ),
                Lesson(
                    id = "u24_l5",
                    title = "Mengajar & Mengerti",
                    subtitle = "Kosakata 教, 懂",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 教, 懂.",
                    newWords = listOf(
                        Word("w24_10", "教", "jiāo", "mengajar", "Kosakata HSK 2", "王老师教我们汉语。", "Wáng lǎoshī jiāo wǒmen Hànyǔ", "Guru Wang mengajar kami bahasa Mandarin.", hskLevel = 2),
                        Word("w24_11", "懂", "dǒng", "mengerti / paham", "Kosakata HSK 2", "王老师教我们汉语。", "Wáng lǎoshī jiāo wǒmen Hànyǔ", "Guru Wang mengajar kami bahasa Mandarin.", hskLevel = 2)
                    ),
                    exercises = bab24Stage5Part1Exercises,
                    exercisesPart1 = bab24Stage5Part1Exercises,
                    exercisesPart2 = bab24Stage5Part2Exercises
                ),
                Lesson(
                    id = "u24_l6",
                    title = "Kosakata & Mulai",
                    subtitle = "Kosakata 词, 开始",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 词, 开始.",
                    newWords = listOf(
                        Word("w24_12", "词", "cí", "kata / kosakata", "Kosakata HSK 2", "今天学了十个新词。", "Jīntiān xuéle shígè xīn cí", "Hari ini belajar sepuluh kata baru.", hskLevel = 2),
                        Word("w24_13", "开始", "kāishǐ", "mulai", "Kosakata HSK 2", "今天学了十个新词。", "Jīntiān xuéle shígè xīn cí", "Hari ini belajar sepuluh kata baru.", hskLevel = 2)
                    ),
                    exercises = bab24Stage6Part1Exercises,
                    exercisesPart1 = bab24Stage6Part1Exercises,
                    exercisesPart2 = bab24Stage6Part2Exercises
                ),
                Lesson(
                    id = "u24_l7",
                    title = "Menguji, Ujian, Soal & Salah",
                    subtitle = "Kosakata 考, 考试",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 考, 考试.",
                    newWords = listOf(
                        Word("w24_14", "考", "kǎo", "mengikuti ujian", "Kosakata HSK 2", "她这次考得很好。", "Tā zhècì kǎode hěn hǎo", "Kali ini nilai ujiannya sangat bagus.", hskLevel = 2),
                        Word("w24_15", "考试", "kǎoshì", "ujian", "Kosakata HSK 2", "她这次考得很好。", "Tā zhècì kǎode hěn hǎo", "Kali ini nilai ujiannya sangat bagus.", hskLevel = 2)
                    ),
                    exercises = bab24Stage7Part1Exercises,
                    exercisesPart1 = bab24Stage7Part1Exercises,
                    exercisesPart2 = bab24Stage7Part2Exercises
                ),
                Lesson(
                    id = "u24_l8",
                    title = "Soal & Salah",
                    subtitle = "Kosakata 题, 错",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 题, 错.",
                    newWords = listOf(
                        Word("w24_16", "题", "tí", "soal / pertanyaan", "Kosakata HSK 2", "这道题不太难。", "Zhè dào tí bútài nán", "Soal ini tidak terlalu sulit.", hskLevel = 2),
                        Word("w24_17", "错", "cuò", "salah", "Kosakata HSK 2", "这道题不太难。", "Zhè dào tí bútài nán", "Soal ini tidak terlalu sulit.", hskLevel = 2)
                    ),
                    exercises = bab24Stage8Part1Exercises,
                    exercisesPart1 = bab24Stage8Part1Exercises,
                    exercisesPart2 = bab24Stage8Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_25",
            unitNumber = 25,
            title = "Olahraga & Kebugaran",
            subtitle = "Olahraga & Berlari, Joging & Menendang, Sepak Bola & Basket, Bola & Bermain (Tangan)",
            bannerTitle = "Olahraga & Kebugaran",
            emoji = "",
            level = "Level 25 (HSK 2)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u25_n1", "Olahraga & Berlari", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u25_l1"),
                PathNode("u25_n2", "Joging & Menendang", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u25_l2"),
                PathNode("u25_n3", "Sepak Bola & Basket", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u25_l3"),
                PathNode("u25_n4", "Bola & Bermain (Tangan)", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u25_l4"),
                PathNode("u25_n5", "Berenang", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u25_l5"),
                PathNode("u25_n6", "Menari & Bangun / Mulai", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u25_l6"),
                PathNode("u25_n7", "Bergerak, Tubuh & Lelah", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u25_l7"),
                PathNode("u25_n8", "Kuis Cerita Bab 25", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u25_l1"),
                PathNode("u25_n9", "Review & Checkpoint Bab 25", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u25_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u25_l1",
                    title = "Olahraga & Berlari",
                    subtitle = "Kosakata 运动, 跑",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 运动, 跑.",
                    newWords = listOf(
                        Word("w25_1", "运动", "yùndòng", "olahraga", "Kosakata HSK 2", "你喜欢什么运动。", "Nǐ xǐhuan shénme yùndòng", "Kamu suka olahraga apa?", hskLevel = 2),
                        Word("w25_2", "跑", "pǎo", "berlari", "Kosakata HSK 2", "你喜欢什么运动。", "Nǐ xǐhuan shénme yùndòng", "Kamu suka olahraga apa?", hskLevel = 2)
                    ),
                    exercises = bab25Stage1Part1Exercises,
                    exercisesPart1 = bab25Stage1Part1Exercises,
                    exercisesPart2 = bab25Stage1Part2Exercises
                ),
                Lesson(
                    id = "u25_l2",
                    title = "Joging & Menendang",
                    subtitle = "Kosakata 跑步, 踢",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 跑步, 踢.",
                    newWords = listOf(
                        Word("w25_3", "跑步", "pǎobù", "lari pagi / joging", "Kosakata HSK 2", "早上我去公园跑步。", "Zǎoshang wǒ qù gōngyuán pǎobù", "Pagi hari saya pergi joging di taman.", hskLevel = 2),
                        Word("w25_4", "踢", "tī", "menendang", "Kosakata HSK 2", "早上我去公园跑步。", "Zǎoshang wǒ qù gōngyuán pǎobù", "Pagi hari saya pergi joging di taman.", hskLevel = 2)
                    ),
                    exercises = bab25Stage2Part1Exercises,
                    exercisesPart1 = bab25Stage2Part1Exercises,
                    exercisesPart2 = bab25Stage2Part2Exercises
                ),
                Lesson(
                    id = "u25_l3",
                    title = "Sepak Bola & Basket",
                    subtitle = "Kosakata 足球, 篮球",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 足球, 篮球.",
                    newWords = listOf(
                        Word("w25_5", "足球", "zúqiú", "sepak bola", "Kosakata HSK 2", "昨晚的足球赛真精彩。", "Zuówǎn de zúqiúsài zhēn jīngcǎi", "Pertandingan sepak bola semalam sungguh seru.", hskLevel = 2),
                        Word("w25_6", "篮球", "lánqiú", "bola basket", "Kosakata HSK 2", "昨晚的足球赛真精彩。", "Zuówǎn de zúqiúsài zhēn jīngcǎi", "Pertandingan sepak bola semalam sungguh seru.", hskLevel = 2)
                    ),
                    exercises = bab25Stage3Part1Exercises,
                    exercisesPart1 = bab25Stage3Part1Exercises,
                    exercisesPart2 = bab25Stage3Part2Exercises
                ),
                Lesson(
                    id = "u25_l4",
                    title = "Bola & Bermain (Tangan)",
                    subtitle = "Kosakata 球, 打",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 球, 打.",
                    newWords = listOf(
                        Word("w25_7", "球", "qiú", "bola", "Kosakata HSK 2", "请把球传给我。", "Qǐngbǎ qiú chuán gěi wǒ", "Tolong oper bolanya kepadaku.", hskLevel = 2),
                        Word("w25_8", "打", "dǎ", "bermain (olahraga tangan) / menelepon", "Kosakata HSK 2", "请把球传给我。", "Qǐngbǎ qiú chuán gěi wǒ", "Tolong oper bolanya kepadaku.", hskLevel = 2)
                    ),
                    exercises = bab25Stage4Part1Exercises,
                    exercisesPart1 = bab25Stage4Part1Exercises,
                    exercisesPart2 = bab25Stage4Part2Exercises
                ),
                Lesson(
                    id = "u25_l5",
                    title = "Berenang",
                    subtitle = "Kosakata 游, 游泳",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 游, 游泳.",
                    newWords = listOf(
                        Word("w25_9", "游", "yóu", "berenang (singkat)", "Kosakata HSK 2", "夏天游一会儿很凉快。", "Xiàtiān yóu yíhuìr hěn liángkuai", "Musim panas berenang sebentar sangat segar.", hskLevel = 2),
                        Word("w25_10", "游泳", "yóuyǒng", "berenang", "Kosakata HSK 2", "夏天游一会儿很凉快。", "Xiàtiān yóu yíhuìr hěn liángkuai", "Musim panas berenang sebentar sangat segar.", hskLevel = 2)
                    ),
                    exercises = bab25Stage5Part1Exercises,
                    exercisesPart1 = bab25Stage5Part1Exercises,
                    exercisesPart2 = bab25Stage5Part2Exercises
                ),
                Lesson(
                    id = "u25_l6",
                    title = "Menari & Bangun / Mulai",
                    subtitle = "Kosakata 跳舞, 起来",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 跳舞, 起来.",
                    newWords = listOf(
                        Word("w25_11", "跳舞", "tiàowǔ", "menari", "Kosakata HSK 2", "姐姐非常喜欢跳舞。", "Jiějie fēicháng xǐhuan tiàowǔ", "Kakak perempuan sangat suka menari.", hskLevel = 2),
                        Word("w25_12", "起来", "qǐlái", "bangun / mulai (arah)", "Kosakata HSK 2", "姐姐非常喜欢跳舞。", "Jiějie fēicháng xǐhuan tiàowǔ", "Kakak perempuan sangat suka menari.", hskLevel = 2)
                    ),
                    exercises = bab25Stage6Part1Exercises,
                    exercisesPart1 = bab25Stage6Part1Exercises,
                    exercisesPart2 = bab25Stage6Part2Exercises
                ),
                Lesson(
                    id = "u25_l7",
                    title = "Bergerak, Tubuh & Lelah",
                    subtitle = "Kosakata 动, 身体, 累",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 动, 身体, 累.",
                    newWords = listOf(
                        Word("w25_13", "动", "dòng", "bergerak", "Kosakata HSK 2", "坐久了起来动一动。", "Zuòjiǔ le qǐlái dòngyí dòng", "Sudah lama duduk, berdirilah bergerak sebentar.", hskLevel = 2),
                        Word("w25_14", "身体", "shēntǐ", "tubuh / kesehatan", "Kosakata HSK 2", "坐久了起来动一动。", "Zuòjiǔ le qǐlái dòngyí dòng", "Sudah lama duduk, berdirilah bergerak sebentar.", hskLevel = 2),
                        Word("w25_15", "累", "lèi", "lelah / capek", "Kosakata HSK 2", "坐久了起来动一动。", "Zuòjiǔ le qǐlái dòngyí dòng", "Sudah lama duduk, berdirilah bergerak sebentar.", hskLevel = 2)
                    ),
                    exercises = bab25Stage7Part1Exercises,
                    exercisesPart1 = bab25Stage7Part1Exercises,
                    exercisesPart2 = bab25Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_26",
            unitNumber = 26,
            title = "Gejala Sakit & Pemulihan",
            subtitle = "Kepala & Sakit / Nyeri, Nyaman & Obat, Apotek & Tempat Tidur, Membantu & Tolong",
            bannerTitle = "Gejala Sakit & Pemulihan",
            emoji = "",
            level = "Level 26 (HSK 2)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u26_n1", "Kepala & Sakit / Nyeri", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u26_l1"),
                PathNode("u26_n2", "Nyaman & Obat", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u26_l2"),
                PathNode("u26_n3", "Apotek & Tempat Tidur", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u26_l3"),
                PathNode("u26_n4", "Membantu & Tolong", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u26_l4"),
                PathNode("u26_n5", "Menunggu, Memberitahu & Berharap", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u26_l5"),
                PathNode("u26_n6", "Kuis Cerita Bab 26", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u26_l1"),
                PathNode("u26_n7", "Review & Checkpoint Bab 26", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u26_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u26_l1",
                    title = "Kepala & Sakit / Nyeri",
                    subtitle = "Kosakata 头, 疼",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 头, 疼.",
                    newWords = listOf(
                        Word("w26_1", "头", "tóu", "kepala", "Kosakata HSK 2", "我今天有点儿头疼。", "Wǒ jīntiān yǒudiǎnr tóu téng", "Hari ini kepala saya agak pusing.", hskLevel = 2),
                        Word("w26_2", "疼", "téng", "sakit / nyeri", "Kosakata HSK 2", "我今天有点儿头疼。", "Wǒ jīntiān yǒudiǎnr tóu téng", "Hari ini kepala saya agak pusing.", hskLevel = 2)
                    ),
                    exercises = bab26Stage1Part1Exercises,
                    exercisesPart1 = bab26Stage1Part1Exercises,
                    exercisesPart2 = bab26Stage1Part2Exercises
                ),
                Lesson(
                    id = "u26_l2",
                    title = "Nyaman & Obat",
                    subtitle = "Kosakata 舒服, 药",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 舒服, 药.",
                    newWords = listOf(
                        Word("w26_3", "舒服", "shūfu", "nyaman / enak badan", "Kosakata HSK 2", "喝杯热茶很舒服。", "Hē bēi rèchá hěn shūfu", "Minum secangkir teh hangat sangat nyaman.", hskLevel = 2),
                        Word("w26_4", "药", "yào", "obat", "Kosakata HSK 2", "喝杯热茶很舒服。", "Hē bēi rèchá hěn shūfu", "Minum secangkir teh hangat sangat nyaman.", hskLevel = 2)
                    ),
                    exercises = bab26Stage2Part1Exercises,
                    exercisesPart1 = bab26Stage2Part1Exercises,
                    exercisesPart2 = bab26Stage2Part2Exercises
                ),
                Lesson(
                    id = "u26_l3",
                    title = "Apotek & Tempat Tidur",
                    subtitle = "Kosakata 药店, 床",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 药店, 床.",
                    newWords = listOf(
                        Word("w26_5", "药店", "yàodiàn", "apotek", "Kosakata HSK 2", "前面路口有家药店。", "Qiánmiàn lùkǒu yǒu jiā yàodiàn", "Di persimpangan depan ada apotek.", hskLevel = 2),
                        Word("w26_6", "床", "chuáng", "tempat tidur / ranjang", "Kosakata HSK 2", "前面路口有家药店。", "Qiánmiàn lùkǒu yǒu jiā yàodiàn", "Di persimpangan depan ada apotek.", hskLevel = 2)
                    ),
                    exercises = bab26Stage3Part1Exercises,
                    exercisesPart1 = bab26Stage3Part1Exercises,
                    exercisesPart2 = bab26Stage3Part2Exercises
                ),
                Lesson(
                    id = "u26_l4",
                    title = "Membantu & Tolong",
                    subtitle = "Kosakata 帮, 帮忙",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 帮, 帮忙.",
                    newWords = listOf(
                        Word("w26_7", "帮", "bāng", "membantu", "Kosakata HSK 2", "我来帮你拿包。", "Wǒlái bāng nǐ ná bāo", "Sini saya bantu bawakan tasmu.", hskLevel = 2),
                        Word("w26_8", "帮忙", "bāngmáng", "membantu / memberi pertolongan", "Kosakata HSK 2", "我来帮你拿包。", "Wǒlái bāng nǐ ná bāo", "Sini saya bantu bawakan tasmu.", hskLevel = 2)
                    ),
                    exercises = bab26Stage4Part1Exercises,
                    exercisesPart1 = bab26Stage4Part1Exercises,
                    exercisesPart2 = bab26Stage4Part2Exercises
                ),
                Lesson(
                    id = "u26_l5",
                    title = "Menunggu, Memberitahu & Berharap",
                    subtitle = "Kosakata 等, 告诉, 希望",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 等, 告诉, 希望.",
                    newWords = listOf(
                        Word("w26_9", "等", "děng", "menunggu", "Kosakata HSK 2", "请稍微等我一下。", "Qǐng shāowēi děng wǒ yíxià", "Tolong tunggu saya sebentar.", hskLevel = 2),
                        Word("w26_10", "告诉", "gàosu", "memberitahu", "Kosakata HSK 2", "请稍微等我一下。", "Qǐng shāowēi děng wǒ yíxià", "Tolong tunggu saya sebentar.", hskLevel = 2),
                        Word("w26_11", "希望", "xīwàng", "berharap / harapan", "Kosakata HSK 2", "请稍微等我一下。", "Qǐng shāowēi děng wǒ yíxià", "Tolong tunggu saya sebentar.", hskLevel = 2)
                    ),
                    exercises = bab26Stage5Part1Exercises,
                    exercisesPart1 = bab26Stage5Part1Exercises,
                    exercisesPart2 = bab26Stage5Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_27",
            unitNumber = 27,
            title = "Hobi, Alam & Internet",
            subtitle = "Hobi & Melukis, Bunga & Burung, Internetan & Di Internet, Membuka & Tersenyum",
            bannerTitle = "Hobi, Alam & Internet",
            emoji = "",
            level = "Level 27 (HSK 2)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u27_n1", "Hobi & Melukis", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u27_l1"),
                PathNode("u27_n2", "Bunga & Burung", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u27_l2"),
                PathNode("u27_n3", "Internetan & Di Internet", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u27_l3"),
                PathNode("u27_n4", "Membuka & Tersenyum", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u27_l4"),
                PathNode("u27_n5", "Bahagia & Setiap", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u27_l5"),
                PathNode("u27_n6", "Urusan & Lupa", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u27_l6"),
                PathNode("u27_n7", "Kuis Cerita Bab 27", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u27_l1"),
                PathNode("u27_n8", "Review & Checkpoint Bab 27", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u27_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u27_l1",
                    title = "Hobi & Melukis",
                    subtitle = "Kosakata 爱好, 画",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 爱好, 画.",
                    newWords = listOf(
                        Word("w27_1", "爱好", "àihào", "hobi", "Kosakata HSK 2", "你的业余爱好是什么。", "Nǐde yèyú àihào shì shénme", "Apa hobimu di waktu luang?", hskLevel = 2),
                        Word("w27_2", "画", "huà", "melukis / lukisan", "Kosakata HSK 2", "你的业余爱好是什么。", "Nǐde yèyú àihào shì shénme", "Apa hobimu di waktu luang?", hskLevel = 2)
                    ),
                    exercises = bab27Stage1Part1Exercises,
                    exercisesPart1 = bab27Stage1Part1Exercises,
                    exercisesPart2 = bab27Stage1Part2Exercises
                ),
                Lesson(
                    id = "u27_l2",
                    title = "Bunga & Burung",
                    subtitle = "Kosakata 花, 鸟",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 花, 鸟.",
                    newWords = listOf(
                        Word("w27_3", "花", "huā", "bunga", "Kosakata HSK 2", "阳台上的花开了。", "Yángtái shàngde huā kāi le", "Bunga di balkon sudah mekar.", hskLevel = 2),
                        Word("w27_4", "鸟", "niǎo", "burung", "Kosakata HSK 2", "阳台上的花开了。", "Yángtái shàngde huā kāi le", "Bunga di balkon sudah mekar.", hskLevel = 2)
                    ),
                    exercises = bab27Stage2Part1Exercises,
                    exercisesPart1 = bab27Stage2Part1Exercises,
                    exercisesPart2 = bab27Stage2Part2Exercises
                ),
                Lesson(
                    id = "u27_l3",
                    title = "Internetan & Di Internet",
                    subtitle = "Kosakata 上网, 网上",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 上网, 网上.",
                    newWords = listOf(
                        Word("w27_5", "上网", "shàngwǎng", "berselancar internet", "Kosakata HSK 2", "我喜欢上网查资料。", "Wǒ xǐhuan shàngwǎng chá zīliào", "Saya suka mencari materi di internet.", hskLevel = 2),
                        Word("w27_6", "网上", "wǎngshang", "di internet / daring", "Kosakata HSK 2", "我喜欢上网查资料。", "Wǒ xǐhuan shàngwǎng chá zīliào", "Saya suka mencari materi di internet.", hskLevel = 2)
                    ),
                    exercises = bab27Stage3Part1Exercises,
                    exercisesPart1 = bab27Stage3Part1Exercises,
                    exercisesPart2 = bab27Stage3Part2Exercises
                ),
                Lesson(
                    id = "u27_l4",
                    title = "Membuka & Tersenyum",
                    subtitle = "Kosakata 打开, 笑",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 打开, 笑.",
                    newWords = listOf(
                        Word("w27_7", "打开", "dǎkāi", "membuka / menyalakan", "Kosakata HSK 2", "请打开窗户透透气。", "Qǐng dǎkāi chuānghu tòutòuqì", "Tolong buka jendela agar udara segar masuk.", hskLevel = 2),
                        Word("w27_8", "笑", "xiào", "tersenyum / tertawa", "Kosakata HSK 2", "请打开窗户透透气。", "Qǐng dǎkāi chuānghu tòutòuqì", "Tolong buka jendela agar udara segar masuk.", hskLevel = 2)
                    ),
                    exercises = bab27Stage4Part1Exercises,
                    exercisesPart1 = bab27Stage4Part1Exercises,
                    exercisesPart2 = bab27Stage4Part2Exercises
                ),
                Lesson(
                    id = "u27_l5",
                    title = "Bahagia & Setiap",
                    subtitle = "Kosakata 快乐, 每",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 快乐, 每.",
                    newWords = listOf(
                        Word("w27_9", "快乐", "kuàilè", "bahagia / gembira", "Kosakata HSK 2", "祝大家周末快乐。", "Zhù dàjiā zhōumò kuàilè", "Selamat berakhir pekan semuanya.", hskLevel = 2),
                        Word("w27_10", "每", "měi", "setiap", "Kosakata HSK 2", "祝大家周末快乐。", "Zhù dàjiā zhōumò kuàilè", "Selamat berakhir pekan semuanya.", hskLevel = 2)
                    ),
                    exercises = bab27Stage5Part1Exercises,
                    exercisesPart1 = bab27Stage5Part1Exercises,
                    exercisesPart2 = bab27Stage5Part2Exercises
                ),
                Lesson(
                    id = "u27_l6",
                    title = "Urusan & Lupa",
                    subtitle = "Kosakata 事情, 忘",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 事情, 忘.",
                    newWords = listOf(
                        Word("w27_11", "事情", "shìqing", "urusan / hal / perkara", "Kosakata HSK 2", "这件事情很重要。", "Zhè jiàn shìqing hěn zhòngyào", "Hal ini sangat penting.", hskLevel = 2),
                        Word("w27_12", "忘", "wàng", "lupa", "Kosakata HSK 2", "这件事情很重要。", "Zhè jiàn shìqing hěn zhòngyào", "Hal ini sangat penting.", hskLevel = 2)
                    ),
                    exercises = bab27Stage6Part1Exercises,
                    exercisesPart1 = bab27Stage6Part1Exercises,
                    exercisesPart2 = bab27Stage6Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_28",
            unitNumber = 28,
            title = "Perbandingan, Derajat & Waktu",
            subtitle = "Dibandingkan & Paling, Partikel Komplemen & Keterangan, Sebegitu & Seperti Itu, Sebegini & Seperti Ini",
            bannerTitle = "Perbandingan, Derajat & Waktu",
            emoji = "",
            level = "Level 28 (HSK 2)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u28_n1", "Dibandingkan & Paling", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u28_l1"),
                PathNode("u28_n2", "Partikel Komplemen & Keterangan", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u28_l2"),
                PathNode("u28_n3", "Sebegitu & Seperti Itu", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u28_l3"),
                PathNode("u28_n4", "Sebegini & Seperti Ini", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u28_l4"),
                PathNode("u28_n5", "Sering & Kadang-kadang", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u28_l5"),
                PathNode("u28_n6", "Sebentar & Sudah", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u28_l6"),
                PathNode("u28_n7", "Sebentar Lagi & Sedang", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u28_l7"),
                PathNode("u28_n8", "Kuis Cerita Bab 28", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u28_l1"),
                PathNode("u28_n9", "Review & Checkpoint Bab 28", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u28_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u28_l1",
                    title = "Dibandingkan & Paling",
                    subtitle = "Kosakata 比, 最",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 比, 最.",
                    newWords = listOf(
                        Word("w28_1", "比", "bǐ", "dibandingkan dengan", "Kosakata HSK 2", "今天比昨天凉快。", "Jīntiān bǐ zuótiān liángkuai", "Hari ini lebih sejuk daripada kemarin.", hskLevel = 2),
                        Word("w28_2", "最", "zuì", "paling", "Kosakata HSK 2", "今天比昨天凉快。", "Jīntiān bǐ zuótiān liángkuai", "Hari ini lebih sejuk daripada kemarin.", hskLevel = 2)
                    ),
                    exercises = bab28Stage1Part1Exercises,
                    exercisesPart1 = bab28Stage1Part1Exercises,
                    exercisesPart2 = bab28Stage1Part2Exercises
                ),
                Lesson(
                    id = "u28_l2",
                    title = "Partikel Komplemen & Keterangan",
                    subtitle = "Kosakata 得, 地",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 得, 地.",
                    newWords = listOf(
                        Word("w28_3", "得", "de", "partikel derajat/komplemen", "Kosakata HSK 2", "你中文说得真好。", "Nǐ Zhōngwén shuōde zhēn hǎo", "Bahasa Mandarinmu fasih sekali.", hskLevel = 2),
                        Word("w28_4", "地", "de", "partikel keterangan (-ly)", "Kosakata HSK 2", "你中文说得真好。", "Nǐ Zhōngwén shuōde zhēn hǎo", "Bahasa Mandarinmu fasih sekali.", hskLevel = 2)
                    ),
                    exercises = bab28Stage2Part1Exercises,
                    exercisesPart1 = bab28Stage2Part1Exercises,
                    exercisesPart2 = bab28Stage2Part2Exercises
                ),
                Lesson(
                    id = "u28_l3",
                    title = "Sebegitu & Seperti Itu",
                    subtitle = "Kosakata 那么, 那样",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 那么, 那样.",
                    newWords = listOf(
                        Word("w28_5", "那么", "nàme", "sebegitu / kalau begitu", "Kosakata HSK 2", "外面风那么大。", "Wàimiàn fēng nàme dà", "Angin di luar sebegitu kencang.", hskLevel = 2),
                        Word("w28_6", "那样", "nàyàng", "seperti itu", "Kosakata HSK 2", "外面风那么大。", "Wàimiàn fēng nàme dà", "Angin di luar sebegitu kencang.", hskLevel = 2)
                    ),
                    exercises = bab28Stage3Part1Exercises,
                    exercisesPart1 = bab28Stage3Part1Exercises,
                    exercisesPart2 = bab28Stage3Part2Exercises
                ),
                Lesson(
                    id = "u28_l4",
                    title = "Sebegini & Seperti Ini",
                    subtitle = "Kosakata 这么, 这样",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 这么, 这样.",
                    newWords = listOf(
                        Word("w28_7", "这么", "zhème", "sebegini / begitu", "Kosakata HSK 2", "今天天气这么好。", "Jīntiān tiānqì zhème hǎo", "Cuaca hari ini secerah ini.", hskLevel = 2),
                        Word("w28_8", "这样", "zhèyàng", "seperti ini", "Kosakata HSK 2", "今天天气这么好。", "Jīntiān tiānqì zhème hǎo", "Cuaca hari ini secerah ini.", hskLevel = 2)
                    ),
                    exercises = bab28Stage4Part1Exercises,
                    exercisesPart1 = bab28Stage4Part1Exercises,
                    exercisesPart2 = bab28Stage4Part2Exercises
                ),
                Lesson(
                    id = "u28_l5",
                    title = "Sering & Kadang-kadang",
                    subtitle = "Kosakata 经常, 有时",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 经常, 有时.",
                    newWords = listOf(
                        Word("w28_9", "经常", "jīngcháng", "sering", "Kosakata HSK 2", "周末我经常去爬山。", "Zhōumò wǒ jīngcháng qù páshān", "Akhir pekan saya sering pergi mendaki.", hskLevel = 2),
                        Word("w28_10", "有时", "yǒushí", "kadang-kadang", "Kosakata HSK 2", "周末我经常去爬山。", "Zhōumò wǒ jīngcháng qù páshān", "Akhir pekan saya sering pergi mendaki.", hskLevel = 2)
                    ),
                    exercises = bab28Stage5Part1Exercises,
                    exercisesPart1 = bab28Stage5Part1Exercises,
                    exercisesPart2 = bab28Stage5Part2Exercises
                ),
                Lesson(
                    id = "u28_l6",
                    title = "Sebentar & Sudah",
                    subtitle = "Kosakata 一会儿, 已经",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 一会儿, 已经.",
                    newWords = listOf(
                        Word("w28_11", "一会儿", "yíhuìér", "sebentar", "Kosakata HSK 2", "我休息一会儿就来。", "Wǒ xiūxi yíhuìér jiù lái", "Saya istirahat sebentar lalu datang.", hskLevel = 2),
                        Word("w28_12", "已经", "yǐjīng", "sudah", "Kosakata HSK 2", "我休息一会儿就来。", "Wǒ xiūxi yíhuìér jiù lái", "Saya istirahat sebentar lalu datang.", hskLevel = 2)
                    ),
                    exercises = bab28Stage6Part1Exercises,
                    exercisesPart1 = bab28Stage6Part1Exercises,
                    exercisesPart2 = bab28Stage6Part2Exercises
                ),
                Lesson(
                    id = "u28_l7",
                    title = "Sebentar Lagi & Sedang",
                    subtitle = "Kosakata 快要, 正",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 快要, 正.",
                    newWords = listOf(
                        Word("w28_13", "快要", "kuàiyào", "sebentar lagi / hampir", "Kosakata HSK 2", "春天快要到来了。", "Chūntiān kuàiyào dào lái le", "Musim semi sebentar lagi tiba.", hskLevel = 2),
                        Word("w28_14", "正", "zhèng", "sedang / tepat", "Kosakata HSK 2", "春天快要到来了。", "Chūntiān kuàiyào dào lái le", "Musim semi sebentar lagi tiba.", hskLevel = 2)
                    ),
                    exercises = bab28Stage7Part1Exercises,
                    exercisesPart1 = bab28Stage7Part1Exercises,
                    exercisesPart2 = bab28Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_29",
            unitNumber = 29,
            title = "Logika, Kalimat Majemuk & Etiket",
            subtitle = "Karena & Maka, Mengapa & Meskipun, Tetapi & Atau, Membuat / Membiarkan & Mungkin",
            bannerTitle = "Logika, Kalimat Majemuk & Etiket",
            emoji = "",
            level = "Level 29 (HSK 2)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u29_n1", "Karena & Maka", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u29_l1"),
                PathNode("u29_n2", "Mengapa & Meskipun", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u29_l2"),
                PathNode("u29_n3", "Tetapi & Atau", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u29_l3"),
                PathNode("u29_n4", "Membuat / Membiarkan & Mungkin", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u29_l4"),
                PathNode("u29_n5", "Ingat & Memperkenalkan", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u29_l5"),
                PathNode("u29_n6", "Arti & Permisi / Maaf", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u29_l6"),
                PathNode("u29_n7", "Jangan, Partikel & Bersama", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u29_l7"),
                PathNode("u29_n8", "Kuis Cerita Bab 29", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u29_l1"),
                PathNode("u29_n9", "Review & Checkpoint Bab 29", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u29_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u29_l1",
                    title = "Karena & Maka",
                    subtitle = "Kosakata 因为, 所以",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 因为, 所以.",
                    newWords = listOf(
                        Word("w29_1", "因为", "yīnwèi", "karena", "Kosakata HSK 2", "因为下雨所以没去。", "Yīnwèi xiàyǔ suǒyǐ méi qù", "Karena hujan jadi tidak jadi pergi.", hskLevel = 2),
                        Word("w29_2", "所以", "suǒyǐ", "maka / jadi", "Kosakata HSK 2", "因为下雨所以没去。", "Yīnwèi xiàyǔ suǒyǐ méi qù", "Karena hujan jadi tidak jadi pergi.", hskLevel = 2)
                    ),
                    exercises = bab29Stage1Part1Exercises,
                    exercisesPart1 = bab29Stage1Part1Exercises,
                    exercisesPart2 = bab29Stage1Part2Exercises
                ),
                Lesson(
                    id = "u29_l2",
                    title = "Mengapa & Meskipun",
                    subtitle = "Kosakata 为什么, 虽然",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 为什么, 虽然.",
                    newWords = listOf(
                        Word("w29_3", "为什么", "wèishénme", "mengapa / kenapa", "Kosakata HSK 2", "你为什么喜欢中文。", "Nǐ wèishénme xǐhuan Zhōngwén", "Mengapa kamu suka bahasa Mandarin?", hskLevel = 2),
                        Word("w29_4", "虽然", "suīrán", "meskipun / walaupun", "Kosakata HSK 2", "你为什么喜欢中文。", "Nǐ wèishénme xǐhuan Zhōngwén", "Mengapa kamu suka bahasa Mandarin?", hskLevel = 2)
                    ),
                    exercises = bab29Stage2Part1Exercises,
                    exercisesPart1 = bab29Stage2Part1Exercises,
                    exercisesPart2 = bab29Stage2Part2Exercises
                ),
                Lesson(
                    id = "u29_l3",
                    title = "Tetapi & Atau",
                    subtitle = "Kosakata 但是, 但, 还是",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 但是, 但, 还是.",
                    newWords = listOf(
                        Word("w29_5", "但是", "dànshì", "tetapi", "Kosakata HSK 2", "你喝茶还是咖啡。", "Nǐ hē chá háishi kāfēi", "Kamu minum teh atau kopi?", hskLevel = 2),
                        Word("w29_6", "但", "dàn", "tapi", "Kosakata HSK 2", "你喝茶还是咖啡。", "Nǐ hē chá háishi kāfēi", "Kamu minum teh atau kopi?", hskLevel = 2),
                        Word("w29_7", "还是", "háishi", "atau (tanya) / tetap", "Kosakata HSK 2", "你喝茶还是咖啡。", "Nǐ hē chá háishi kāfēi", "Kamu minum teh atau kopi?", hskLevel = 2)
                    ),
                    exercises = bab29Stage3Part1Exercises,
                    exercisesPart1 = bab29Stage3Part1Exercises,
                    exercisesPart2 = bab29Stage3Part2Exercises
                ),
                Lesson(
                    id = "u29_l4",
                    title = "Membuat / Membiarkan & Mungkin",
                    subtitle = "Kosakata 让, 可能",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 让, 可能.",
                    newWords = listOf(
                        Word("w29_8", "让", "ràng", "membuat / mempersilakan", "Kosakata HSK 2", "这首歌让人放松。", "Zhè shǒugē ràng rén fàngsōng", "Lagu ini membuat orang rileks.", hskLevel = 2),
                        Word("w29_9", "可能", "kěnéng", "mungkin", "Kosakata HSK 2", "这首歌让人放松。", "Zhè shǒugē ràng rén fàngsōng", "Lagu ini membuat orang rileks.", hskLevel = 2)
                    ),
                    exercises = bab29Stage4Part1Exercises,
                    exercisesPart1 = bab29Stage4Part1Exercises,
                    exercisesPart2 = bab29Stage4Part2Exercises
                ),
                Lesson(
                    id = "u29_l5",
                    title = "Ingat & Memperkenalkan",
                    subtitle = "Kosakata 记得, 介绍",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 记得, 介绍.",
                    newWords = listOf(
                        Word("w29_10", "记得", "jìde", "ingat", "Kosakata HSK 2", "出门记得带手机。", "Chūmén jìde dài shǒujī", "Keluar rumah ingat bawa ponsel.", hskLevel = 2),
                        Word("w29_11", "介绍", "jièshào", "memperkenalkan", "Kosakata HSK 2", "出门记得带手机。", "Chūmén jìde dài shǒujī", "Keluar rumah ingat bawa ponsel.", hskLevel = 2)
                    ),
                    exercises = bab29Stage5Part1Exercises,
                    exercisesPart1 = bab29Stage5Part1Exercises,
                    exercisesPart2 = bab29Stage5Part2Exercises
                ),
                Lesson(
                    id = "u29_l6",
                    title = "Arti & Permisi / Maaf",
                    subtitle = "Kosakata 意思, 不好意思",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 意思, 不好意思.",
                    newWords = listOf(
                        Word("w29_12", "意思", "yìsi", "arti / makna", "Kosakata HSK 2", "这个词是什么意思。", "Zhège cí shì shénme yìsi", "Kata ini artinya apa?", hskLevel = 2),
                        Word("w29_13", "不好意思", "bùhǎoyìsi", "maaf / permisi / sungkan", "Kosakata HSK 2", "这个词是什么意思。", "Zhège cí shì shénme yìsi", "Kata ini artinya apa?", hskLevel = 2)
                    ),
                    exercises = bab29Stage6Part1Exercises,
                    exercisesPart1 = bab29Stage6Part1Exercises,
                    exercisesPart2 = bab29Stage6Part2Exercises
                ),
                Lesson(
                    id = "u29_l7",
                    title = "Jangan, Partikel & Bersama",
                    subtitle = "Kosakata 别, 啊, 跟",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 别, 啊, 跟.",
                    newWords = listOf(
                        Word("w29_14", "别", "bié", "jangan", "Kosakata HSK 2", "别客气像在自己家。", "Bié kèqi xiàng zài zìjǐjiā", "Jangan sungkan, anggap seperti rumah sendiri.", hskLevel = 2),
                        Word("w29_15", "啊", "a", "partikel seruan / ramah", "Kosakata HSK 2", "别客气像在自己家。", "Bié kèqi xiàng zài zìjǐjiā", "Jangan sungkan, anggap seperti rumah sendiri.", hskLevel = 2),
                        Word("w29_16", "跟", "gēn", "dengan / mengikuti", "Kosakata HSK 2", "别客气像在自己家。", "Bié kèqi xiàng zài zìjǐjiā", "Jangan sungkan, anggap seperti rumah sendiri.", hskLevel = 2)
                    ),
                    exercises = bab29Stage7Part1Exercises,
                    exercisesPart1 = bab29Stage7Part1Exercises,
                    exercisesPart2 = bab29Stage7Part2Exercises
                )
            )
        ),
        UnitCourse(
            id = "unit_30",
            unitNumber = 30,
            title = "Grand Sintesis HSK 2",
            subtitle = "Sepuluh Ribu & Mal, Pekan, Cerah & Mendung, Kali & Orang (Sopan), Langsung & Dari",
            bannerTitle = "Grand Sintesis HSK 2",
            emoji = "",
            level = "Level 30 (HSK 2)",
            story = stories.first(),
            nodes = listOf(
                PathNode("u30_n1", "Sepuluh Ribu & Mal", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u30_l1"),
                PathNode("u30_n2", "Pekan, Cerah & Mendung", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u30_l2"),
                PathNode("u30_n3", "Kali & Orang (Sopan)", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u30_l3"),
                PathNode("u30_n4", "Langsung & Dari", Color(0xFF43A018), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u30_l4"),
                PathNode("u30_n5", "Saat & Keadaan Berlangsung", Color(0xFF43A018), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u30_l5"),
                PathNode("u30_n6", "Selesai & Bersama-sama", Color(0xFF43A018), NodeIconType.CAP, isCompleted = false, lessonId = "u30_l6"),
                PathNode("u30_n7", "Kuis Cerita Bab 30", Color(0xFF43A018), NodeIconType.BOOK, isCompleted = false, lessonId = "u30_l1"),
                PathNode("u30_n8", "Review & Checkpoint Bab 30", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u30_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u30_l1",
                    title = "Sepuluh Ribu & Mal",
                    subtitle = "Kosakata 万, 商场",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 万, 商场.",
                    newWords = listOf(
                        Word("w30_1", "万", "wàn", "sepuluh ribu", "Kosakata HSK 2", "这辆车十万块。", "Zhèliàng chē shí wàn kuài", "Mobil ini seratus ribu yuan.", hskLevel = 2),
                        Word("w30_2", "商场", "shāngchǎng", "mal / pusat perbelanjaan", "Kosakata HSK 2", "这辆车十万块。", "Zhèliàng chē shí wàn kuài", "Mobil ini seratus ribu yuan.", hskLevel = 2)
                    ),
                    exercises = bab30Stage1Part1Exercises,
                    exercisesPart1 = bab30Stage1Part1Exercises,
                    exercisesPart2 = bab30Stage1Part2Exercises
                ),
                Lesson(
                    id = "u30_l2",
                    title = "Pekan, Cerah & Mendung",
                    subtitle = "Kosakata 周, 晴, 阴",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 周, 晴, 阴.",
                    newWords = listOf(
                        Word("w30_3", "周", "zhōu", "pekan / minggu", "Kosakata HSK 2", "下周我有空。", "Xià zhōu wǒ yǒu kòng", "Pekan depan saya ada waktu luang.", hskLevel = 2),
                        Word("w30_4", "晴", "qíng", "cerah", "Kosakata HSK 2", "下周我有空。", "Xià zhōu wǒ yǒu kòng", "Pekan depan saya ada waktu luang.", hskLevel = 2),
                        Word("w30_5", "阴", "yīn", "mendung", "Kosakata HSK 2", "下周我有空。", "Xià zhōu wǒ yǒu kòng", "Pekan depan saya ada waktu luang.", hskLevel = 2)
                    ),
                    exercises = bab30Stage2Part1Exercises,
                    exercisesPart1 = bab30Stage2Part1Exercises,
                    exercisesPart2 = bab30Stage2Part2Exercises
                ),
                Lesson(
                    id = "u30_l3",
                    title = "Kali & Orang (Sopan)",
                    subtitle = "Kosakata 次, 位",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 次, 位.",
                    newWords = listOf(
                        Word("w30_6", "次", "cì", "kali (frekuensi)", "Kosakata HSK 2", "我去过上海两次。", "Wǒ qùguò Shànghǎi liǎng cì", "Saya pernah ke Shanghai dua kali.", hskLevel = 2),
                        Word("w30_7", "位", "wèi", "orang (kata satuan sopan)", "Kosakata HSK 2", "我去过上海两次。", "Wǒ qùguò Shànghǎi liǎng cì", "Saya pernah ke Shanghai dua kali.", hskLevel = 2)
                    ),
                    exercises = bab30Stage3Part1Exercises,
                    exercisesPart1 = bab30Stage3Part1Exercises,
                    exercisesPart2 = bab30Stage3Part2Exercises
                ),
                Lesson(
                    id = "u30_l4",
                    title = "Langsung & Dari",
                    subtitle = "Kosakata 就, 从",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 就, 从.",
                    newWords = listOf(
                        Word("w30_8", "就", "jiù", "langsung / segera / tepat", "Kosakata HSK 2", "我马上就过去。", "Wǒ mǎshàng jiù guòqù", "Saya segera langsung ke sana.", hskLevel = 2),
                        Word("w30_9", "从", "cóng", "dari", "Kosakata HSK 2", "我马上就过去。", "Wǒ mǎshàng jiù guòqù", "Saya segera langsung ke sana.", hskLevel = 2)
                    ),
                    exercises = bab30Stage4Part1Exercises,
                    exercisesPart1 = bab30Stage4Part1Exercises,
                    exercisesPart2 = bab30Stage4Part2Exercises
                ),
                Lesson(
                    id = "u30_l5",
                    title = "Saat & Keadaan Berlangsung",
                    subtitle = "Kosakata 时, 着",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 时, 着.",
                    newWords = listOf(
                        Word("w30_10", "时", "shí", "saat / ketika", "Kosakata HSK 2", "门开着呢请进。", "Ménkāi zhe ne qǐng jìn", "Pintunya terbuka, silakan masuk.", hskLevel = 2),
                        Word("w30_11", "着", "zhe", "sedang (keadaan berlangsung)", "Kosakata HSK 2", "门开着呢请进。", "Ménkāi zhe ne qǐng jìn", "Pintunya terbuka, silakan masuk.", hskLevel = 2)
                    ),
                    exercises = bab30Stage5Part1Exercises,
                    exercisesPart1 = bab30Stage5Part1Exercises,
                    exercisesPart2 = bab30Stage5Part2Exercises
                ),
                Lesson(
                    id = "u30_l6",
                    title = "Selesai & Bersama-sama",
                    subtitle = "Kosakata 完, 一起",
                    grammarNote = "Latihan percakapan sehari-hari untuk kosakata: 完, 一起.",
                    newWords = listOf(
                        Word("w30_12", "完", "wán", "selesai", "Kosakata HSK 2", "作业已经写完了。", "Zuòyè yǐjīng xiě wán le", "PR-nya sudah selesai ditulis.", hskLevel = 2),
                        Word("w30_13", "一起", "yìqǐ", "bersama-sama", "Kosakata HSK 2", "作业已经写完了。", "Zuòyè yǐjīng xiě wán le", "PR-nya sudah selesai ditulis.", hskLevel = 2)
                    ),
                    exercises = bab30Stage6Part1Exercises,
                    exercisesPart1 = bab30Stage6Part1Exercises,
                    exercisesPart2 = bab30Stage6Part2Exercises
                )
            )
        )
    )
}
