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
                PathNode("u57_n1", "Sapaan, Rekan & Bersulang", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u57_l1"),
                PathNode("u57_n2", "Hadirin, Malu & Kumpul", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u57_l2"),
                PathNode("u57_n3", "Reuni, Sopan & Kontak", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u57_l3"),
                PathNode("u57_n4", "Saat Ini, Ketuk & Akrab", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u57_l4"),
                PathNode("u57_n5", "Undangan, Kesan & Hormat", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u57_l5"),
                PathNode("u57_n6", "Kuis Cerita Bab 57", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u57_l1"),
                PathNode("u57_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u57_l1"),
                PathNode("u57_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u57_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u57_l1",
                    title = "Fondasi Kosakata Inti Bab 57",
                    subtitle = "Kosakata 打招呼, 对方, 干杯, dan 各",
                    grammarNote = "Ungkapan sapaan & interaksi sosial: 打招呼 (dǎ zhāohu - menyapa), 对方 (duìfāng - pihak lain/rekan), 干杯 (gānbēi - bersulang), 各 (gè - masing-masing/setiap).",
                    newWords = listOf(
                        Word("w57_1", "打招呼", "dǎ zhāohu", "Menyapa", "Interaksi", "路上遇到邻居应该主动打招呼。", "Lùshang yùdào línjū yīnggāi zhǔdòng dǎzhāohu.", "Bertemu tetangga di jalan sebaiknya menyapa dengan ramah."),
                        Word("w57_2", "对方", "duìfāng", "Pihak lain / rekan", "Relasi", "交流时要认真听对方的意见。", "Jiāoliú shí yào rènzhēn tīng duìfāng de yìjiàn.", "Saat berbicara perlu mendengarkan pendapat pihak lawan."),
                        Word("w57_3", "干杯", "gānbēi", "Bersulang", "Etika", "让我们为我们的友谊干杯！", "Ràng wǒmen wèi wǒmen de yǒuyì gānbēi!", "Mari kita bersulang demi persahabatan kita!"),
                        Word("w57_4", "各", "gè", "Masing-masing", "Ganti", "各地的美食各有特色。", "Gèdì de měishí gè yǒu tèsè.", "Kuliner tiap daerah masing-masing punya ciri khas.")
                    ),
                    exercises = bab57Stage1Part1Exercises,
                    exercisesPart1 = bab57Stage1Part1Exercises,
                    exercisesPart2 = bab57Stage1Part2Exercises
                ),
                Lesson(
                    id = "u57_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 57",
                    subtitle = "Kosakata 各位, 害羞, 聚, dan 聚餐",
                    grammarNote = "Sapaan forum & kebersamaan makan: 各位 (gèwèi - hadirin sekalian), 害羞 (hàixiū - malu/pemalu), 聚 (jù - berkumpul), 聚餐 (jùcān - makan malam bersama).",
                    newWords = listOf(
                        Word("w57_5", "各位", "gèwèi", "Hadirin sekalian", "Sapaan", "欢迎各位参加今晚的晚会。", "Huānyíng gèwèi cānjiā jīnwǎn de wǎnhuì.", "Selamat datang hadirin sekalian di acara malam ini."),
                        Word("w57_6", "害羞", "hàixiū", "Pemalu / malu", "Sifat", "妹妹第一次上台有点害羞。", "Mèimei dìyīcì shàngtái yǒudiǎn hàixiū.", "Adik perempuan agak pemalu saat pertama naik panggung."),
                        Word("w57_7", "聚", "jù", "Berkumpul", "Tindakan", "节假日全家聚在一起很温暖。", "Jiéjiàrì quánjiā jù zài yìqǐ hěn wēnnuǎn.", "Hari libur sekeluarga berkumpul bersama terasa hangat."),
                        Word("w57_8", "聚餐", "jùcān", "Makan bersama", "Acara", "星期五晚上团队一起去聚餐。", "Xīngqīwǔ wǎnshang tuánduì yìqǐ qù jùcān.", "Jumat malam tim pergi makan bersama.")
                    ),
                    exercises = bab57Stage2Part1Exercises,
                    exercisesPart1 = bab57Stage2Part1Exercises,
                    exercisesPart2 = bab57Stage2Part2Exercises
                ),
                Lesson(
                    id = "u57_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 57",
                    subtitle = "Kosakata 聚会, 客气, 礼貌, dan 联系",
                    grammarNote = "Tata krama & komunikasi berkelanjutan: 聚会 (jùhuì - acara kumpul/reuni), 客气 (kèqi - sungkan/sopan), 礼貌 (lǐmào - kesopanan), 联系 (liánxì - menghubungi/kontak).",
                    newWords = listOf(
                        Word("w57_9", "聚会", "jùhuì", "Acara kumpul / reuni", "Acara", "这个周末我们举办同学聚会。", "Zhège zhōumò wǒmen jǔbàn tóngxué jùhuì.", "Akhir pekan ini kami mengadakan reuni kelas."),
                        Word("w57_10", "客气", "kèqi", "Sungkan / sopan", "Sifat", "我们都是好朋友，不用客气。", "Wǒmen dōu shì hǎo péngyou, búyòng kèqi.", "Kita semua teman baik, tidak usah sungkan."),
                        Word("w57_11", "礼貌", "lǐmào", "Kesopanan", "Etika", "这个孩子对长辈说话很有礼貌。", "Zhège háizi duì zhǎngbèi shuōhuà hěn yǒu lǐmào.", "Anak ini berbicara sangat sopan kepada yang lebih tua."),
                        Word("w57_12", "联系", "liánxì", "Menghubungi", "Komunikasi", "毕业后我们要经常保持联系。", "Bìyè hòu wǒmen yào jīngcháng bǎochí liánxì.", "Setelah lulus kita harus sering menjaga kontak.")
                    ),
                    exercises = bab57Stage3Part1Exercises,
                    exercisesPart1 = bab57Stage3Part1Exercises,
                    exercisesPart2 = bab57Stage3Part2Exercises
                ),
                Lesson(
                    id = "u57_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 57",
                    subtitle = "Kosakata 目前, 敲, 扔, dan 熟悉",
                    grammarNote = "Etika ruang & keakraban lingkungan: 目前 (mùqián - saat ini), 敲 (qiāo - mengetuk pintu), 扔 (rēng - melempar/membuang), 熟悉 (shúxi - mengenal baik/akrab).",
                    newWords = listOf(
                        Word("w57_13", "目前", "mùqián", "Saat ini", "Waktu", "目前这个项目进展得非常顺利。", "Mùqián zhège xiàngmù jìnzhǎn de fēicháng shùnlì.", "Saat ini proyek ini berjalan sangat lancar."),
                        Word("w57_14", "敲", "qiāo", "Mengetuk", "Tindakan", "进办公室前最好先敲门。", "Jìn bàngōngshì qián zuìhǎo xiān qiāo mén.", "Sebelum masuk kantor sebaiknya mengetuk pintu dulu."),
                        Word("w57_15", "扔", "rēng", "Melempar / membuang", "Tindakan", "不要在公共场所乱扔垃圾。", "Búyào zài gōnggòng chǎngsuǒ luàn rēng lājī.", "Jangan membuang sampah sembarangan di tempat umum."),
                        Word("w57_16", "熟悉", "shúxi", "Mengenal baik", "Sifat", "她对学校周围的环境很熟悉。", "Tā duì xuéxiào zhōuwéi de huánjìng hěn shúxi.", "Dia sangat mengenal lingkungan sekitar sekolah.")
                    ),
                    exercises = bab57Stage4Part1Exercises,
                    exercisesPart1 = bab57Stage4Part1Exercises,
                    exercisesPart2 = bab57Stage4Part2Exercises
                ),
                Lesson(
                    id = "u57_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 57",
                    subtitle = "Kosakata 往往, 邀请, 印象, dan 尊重",
                    grammarNote = "Kesan & penghormatan sosial: 往往 (wǎngwǎng - sering kali), 邀请 (yāoqǐng - mengundang), 印象 (yìnxiàng - kesan: 留下深刻印象), 尊重 (zūnzhòng - menghormati).",
                    newWords = listOf(
                        Word("w57_17", "往往", "wǎngwǎng", "Sering kali", "Keterangan", "有礼貌的人往往容易获得信任。", "Yǒu lǐmào de rén wǎngwǎng róngyì huòdé xìnrèn.", "Orang sopan sering kali mudah mendapat kepercayaan."),
                        Word("w57_18", "邀请", "yāoqǐng", "Mengundang", "Tindakan", "她热情地邀请我们周末去做客。", "Tā rèqíng de yāoqǐng wǒmen zhōumò qù zuòkè.", "Dia dengan ramah mengundang kami bertamu."),
                        Word("w57_19", "印象", "yìnxiàng", "Kesan", "Pikiran", "这座城市给我们留下深刻印象。", "Zhèzuò chéngshì gěi wǒmen liúxià shēnkè yìnxiàng.", "Kota ini meninggalkan kesan mendalam bagi kami."),
                        Word("w57_20", "尊重", "zūnzhòng", "Menghormati", "Sikap", "我们应该尊重每个人的文化习惯。", "Wǒmen yīnggāi zūnzhòng měigèrén de wénhuà xíguàn.", "Kita seharusnya menghormati budaya setiap orang.")
                    ),
                    exercises = bab57Stage5Part1Exercises,
                    exercisesPart1 = bab57Stage5Part1Exercises,
                    exercisesPart2 = bab57Stage5Part2Exercises
                )
            )
        )
    )
}
