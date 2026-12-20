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
                PathNode("u58_n1", "Puas Diri, Risau & Santai", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u58_l1"),
                PathNode("u58_n2", "Perasaan, Sesal & Haru", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u58_l2"),
                PathNode("u58_n3", "Bangga, Gugup & Tenang", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u58_l3"),
                PathNode("u58_n4", "Sedih, Kehilangan & Kagum", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u58_l4"),
                PathNode("u58_n5", "Suasana Hati & Stres", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u58_l5"),
                PathNode("u58_n6", "Kuis Cerita Bab 58", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u58_l1"),
                PathNode("u58_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u58_l1"),
                PathNode("u58_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u58_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u58_l1",
                    title = "Fondasi Kosakata Inti Bab 58",
                    subtitle = "Kosakata 得意, 烦, 烦恼, dan 放松",
                    grammarNote = "Kontras ketegangan & relaksasi batin: 得意 (déyì - puas diri/bangga), 烦 (fán - kesal/jengkel), 烦恼 (fánnǎo - risau/khawatir), 放松 (fàngsōng - bersantai/rileks).",
                    newWords = listOf(
                        Word("w58_1", "得意", "déyì", "Puas diri / bangga", "Sifat", "取得一点成绩不要太得意。", "Qǔdé yìdiǎn chéngjì búyào tài déyì.", "Meraih sedikit prestasi jangan terlalu puas diri."),
                        Word("w58_2", "烦", "fán", "Kesal / jengkel", "Sifat", "最近事情太多，他心里有点烦。", "Zuìjìn shìqing tài duō, tā xīnlǐ yǒudiǎn fán.", "Belakangan urusan banyak, hatinya agak kesal."),
                        Word("w58_3", "烦恼", "fánnǎo", "Risau / khawatir", "Perasaan", "别为这些小事感到烦恼。", "Bié wèi zhèxiē xiǎoshì gǎndào fánnǎo.", "Jangan risau karena hal-hal kecil ini."),
                        Word("w58_4", "放松", "fàngsōng", "Bersantai / rileks", "Tindakan", "听轻音乐能帮助我们放松心情。", "Tīng qīngyīnyuè néng bāngzhù wǒmen fàngsōng xīnqíng.", "Mendengarkan musik lembut membantu kita rileks.")
                    ),
                    exercises = bab58Stage1Part1Exercises,
                    exercisesPart1 = bab58Stage1Part1Exercises,
                    exercisesPart2 = bab58Stage1Part2Exercises
                ),
                Lesson(
                    id = "u58_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 58",
                    subtitle = "Kosakata 感觉, 感情, 后悔, dan 激动",
                    grammarNote = "Perasaan & reaksi emosional: 感觉 (gǎnjué - merasakan/rasa), 感情 (gǎnqíng - ikatan perasaan/emosi), 后悔 (hòuhuǐ - menyesal), 激动 (jīdòng - terharu/bersemangat).",
                    newWords = listOf(
                        Word("w58_5", "感觉", "gǎnjué", "Perasaan / merasa", "Perasaan", "运动以后我感觉全身很轻松。", "Yùndòng yǐhòu wǒ gǎnjué quánshēn hěn qīngsōng.", "Usai olahraga saya merasa seluruh tubuh segar."),
                        Word("w58_6", "感情", "gǎnqíng", "Ikatan perasaan", "Relasi", "他们认识多年，感情非常深厚。", "Tāmen rènshi duōnián, gǎnqíng fēicháng shēnhòu.", "Mereka kenal lama, ikatan perasaannya dalam."),
                        Word("w58_7", "后悔", "hòuhuǐ", "Menyesal", "Tindakan", "错过了那个机会，他非常后悔。", "Cuòguòle nàge jīhuì, tā fēicháng hòuhuǐ.", "Melewatkan peluang itu, dia sangat menyesal."),
                        Word("w58_8", "激动", "jīdòng", "Terharu / semangat", "Sifat", "听到录取消息她激动得说不出话。", "Tīngdào lùqǔ xiāoxi tā jīdòng de shuōbuchūhuà.", "Mendengar kabar lulus dia sangat terharu.")
                    ),
                    exercises = bab58Stage2Part1Exercises,
                    exercisesPart1 = bab58Stage2Part1Exercises,
                    exercisesPart2 = bab58Stage2Part2Exercises
                ),
                Lesson(
                    id = "u58_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 58",
                    subtitle = "Kosakata 骄傲, 今后, 紧张, dan 冷静",
                    grammarNote = "Sikap mental & ketenangan: 骄傲 (jiāo’ào - bangga/sombong), 今后 (jīnhòu - mulai sekarang/kelak), 紧张 (jǐnzhāng - gugup/tegang), 冷静 (lěngjìng - tenang/berkepala dingin).",
                    newWords = listOf(
                        Word("w58_9", "骄傲", "jiāo’ào", "Bangga / sombong", "Sifat", "父母为你的成功感到骄傲。", "Fùmǔ wèi nǐ de chénggōng gǎndào jiāo’ào.", "Orang tua merasa bangga atas keberhasilanmu."),
                        Word("w58_10", "今后", "jīnhòu", "Mulai sekarang", "Waktu", "今后我会更加努力练习口语。", "Jīnhòu wǒ huì gèngjiā nǔlì liànxí kǒuyǔ.", "Mulai sekarang saya akan lebih giat berlatih."),
                        Word("w58_11", "紧张", "jǐnzhāng", "Gugup / tegang", "Sifat", "面试前别太紧张，深呼吸一下。", "Miànshì qián bié tài jǐnzhāng, shēnhūxī yíxià.", "Sebelum wawancara jangan gugup, tarik napas."),
                        Word("w58_12", "冷静", "lěngjìng", "Tenang / kepala dingin", "Sifat", "遇到紧急情况必须保持冷静。", "Yùdào jǐnjí qíngkuàng bìxū bǎochí lěngjìng.", "Menghadapi situasi darurat harus tetap tenang.")
                    ),
                    exercises = bab58Stage3Part1Exercises,
                    exercisesPart1 = bab58Stage3Part1Exercises,
                    exercisesPart2 = bab58Stage3Part2Exercises
                ),
                Lesson(
                    id = "u58_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 58",
                    subtitle = "Kosakata 伤心, 失去, 头痛, dan 羡慕",
                    grammarNote = "Duka, kehilangan & kekaguman: 伤心 (shāngxīn - sedih/patah hati), 失去 (shīqù - kehilangan), 头痛 (tóutòng - sakit kepala/pusing), 羡慕 (xiànmù - iri/mengagumi).",
                    newWords = listOf(
                        Word("w58_13", "伤心", "shāngxīn", "Sedih / patah hati", "Sifat", "听到坏消息她伤心地哭了。", "Tīngdào huài xiāoxi tā shāngxīn de kū le.", "Mendengar kabar buruk dia menangis pilu."),
                        Word("w58_14", "失去", "shīqù", "Kehilangan", "Tindakan", "即使失败了也不要失去信心。", "Jíshǐ shībài le yě búyào shīqù xìnxīn.", "Meski gagal jangan sampai kehilangan percaya diri."),
                        Word("w58_15", "头痛", "tóutòng", "Sakit kepala", "Kondisi", "昨晚没睡好，今天有点头痛。", "Zuówǎn méi shuìhǎo, jīntiān yǒudiǎn tóutòng.", "Semalam kurang tidur, hari ini agak sakit kepala."),
                        Word("w58_16", "羡慕", "xiànmù", "Mengagumi / iri", "Tindakan", "我很羡慕他流利的汉语水平。", "Wǒ hěn xiànmù tā liúlì de Hànyǔ shuǐpíng.", "Saya mengagumi kemampuan Mandarinnya yang fasih.")
                    ),
                    exercises = bab58Stage4Part1Exercises,
                    exercisesPart1 = bab58Stage4Part1Exercises,
                    exercisesPart2 = bab58Stage4Part2Exercises
                ),
                Lesson(
                    id = "u58_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 58",
                    subtitle = "Kosakata 心情, 兴奋, 压, dan 压力",
                    grammarNote = "Suasana hati & pengelolaan tekanan: 心情 (xīnqíng - suasana hati), 兴奋 (xīngfèn - bersemangat gembira), 压 (yā - menekan/menindih), 压力 (yālì - tekanan/stres).",
                    newWords = listOf(
                        Word("w58_17", "心情", "xīnqíng", "Suasana hati", "Perasaan", "今天阳光灿烂，我心情非常愉快。", "Jīntiān yángguāng cànlàn, wǒ xīnqíng fēicháng yúkuài.", "Hari ini cerah, suasana hati saya sangat gembira."),
                        Word("w58_18", "兴奋", "xīngfèn", "Bersemangat gembira", "Sifat", "明天要去郊游，孩子们非常兴奋。", "Míngtiān yào qù jiāoyóu, háizimen fēicháng xīngfèn.", "Besok bertamasya, anak-anak sangat bersemangat."),
                        Word("w58_19", "压", "yā", "Menekan / menindih", "Tindakan", "用书把纸压住，别吹跑了。", "Yòng shū bǎ zhǐ yā zhù, bié chuīpǎo le.", "Tindih kertas dengan buku agar tak tertiup."),
                        Word("w58_20", "压力", "yālì", "Tekanan / stres", "Kondisi", "我们要学会把压力变成动力。", "Wǒmen yào xuéhuì bǎ yālì biànchéng dònglì.", "Kita harus belajar mengubah tekanan menjadi motivasi.")
                    ),
                    exercises = bab58Stage5Part1Exercises,
                    exercisesPart1 = bab58Stage5Part1Exercises,
                    exercisesPart2 = bab58Stage5Part2Exercises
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
                PathNode("u59_n1", "Jujur, Tebal & Ceroboh", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u59_l1"),
                PathNode("u59_n2", "Berani, Positif & Malas", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u59_l2"),
                PathNode("u59_n3", "Sabar, Watak & Matang", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u59_l3"),
                PathNode("u59_n4", "Sikap, Teliti & Karakter", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u59_l4"),
                PathNode("u59_n5", "Ketat, Berani & Percaya Diri", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u59_l5"),
                PathNode("u59_n6", "Kuis Cerita Bab 59", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u59_l1"),
                PathNode("u59_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u59_l1"),
                PathNode("u59_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u59_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u59_l1",
                    title = "Fondasi Kosakata Inti Bab 59",
                    subtitle = "Kosakata 笨, 诚实, 粗, dan 粗心",
                    grammarNote = "Kontras sifat & integritas: 笨 (bèn - lamban/kurang cerdas), 诚实 (chéngshí - jujur), 粗 (cū - tebal/kasar), 粗心 (cūxīn - ceroboh).",
                    newWords = listOf(
                        Word("w59_1", "笨", "bèn", "Kurang cerdas / lamban", "Sifat", "他其实不笨，只是练习得少。", "Tā qíshí bù bèn, zhǐshì liànxí de shǎo.", "Dia sebenarnya tidak bodoh, hanya kurang berlatih."),
                        Word("w59_2", "诚实", "chéngshí", "Jujur", "Karakter", "诚实是最受大家尊重的品质。", "Chéngshí shì zuì shòu dàjiā zūnzhòng de pǐnzhì.", "Kejujuran adalah sifat yang paling dihormati."),
                        Word("w59_3", "粗", "cū", "Tebal / kasar", "Sifat", "学校门口那棵老树非常粗。", "Xuéxiào ménkǒu nàkē lǎo shù fēicháng cū.", "Pohon tua di depan sekolah sangat tebal."),
                        Word("w59_4", "粗心", "cūxīn", "Ceroboh", "Sifat", "做考试题时千万别粗心。", "Zuò kǎoshì tí shí qiānwàn bié cūxīn.", "Saat mengerjakan ujian jangan ceroboh.")
                    ),
                    exercises = bab59Stage1Part1Exercises,
                    exercisesPart1 = bab59Stage1Part1Exercises,
                    exercisesPart2 = bab59Stage1Part2Exercises
                ),
                Lesson(
                    id = "u59_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 59",
                    subtitle = "Kosakata 敢, 积极, 将要, dan 懒",
                    grammarNote = "Inisiatif vs kemalasan: 敢 (gǎn - berani), 积极 (jījí - positif/aktif), 将要 (jiāngyào - akan segera), 懒 (lǎn - malas).",
                    newWords = listOf(
                        Word("w59_5", "敢", "gǎn", "Berani", "Sikap", "学习外语要敢于大声开口说。", "Xuéxí wàiyǔ yào gǎn yú dàshēng kāikǒu shuō.", "Belajar bahasa asing harus berani berbicara."),
                        Word("w59_6", "积极", "jījí", "Positif / aktif", "Sikap", "她总是积极参加班级的活动。", "Tā zǒngshì jījí cānjiā bānjí de huódòng.", "Dia selalu aktif mengikuti kegiatan kelas."),
                        Word("w59_7", "将要", "jiāngyào", "Akan segera", "Keterangan", "新的学期下周就将要开始了。", "Xīnde xuéqī xiàzhōu jiù jiāngyào kāishǐ le.", "Semester baru akan segera mulai minggu depan."),
                        Word("w59_8", "懒", "lǎn", "Malas", "Sifat", "天气太冷，他今天懒得出门。", "Tiānqì tài lěng, tā jīntiān lǎn de chūmén.", "Cuaca dingin, hari ini dia malas keluar rumah.")
                    ),
                    exercises = bab59Stage2Part1Exercises,
                    exercisesPart1 = bab59Stage2Part1Exercises,
                    exercisesPart2 = bab59Stage2Part2Exercises
                ),
                Lesson(
                    id = "u59_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 59",
                    subtitle = "Kosakata 耐心, 脾气, 实在, dan 熟",
                    grammarNote = "Kesabaran, temperamen & kematangan: 耐心 (nàixīn - sabar), 脾气 (píqi - temperamen/watak), 实在 (shízài - sungguh/jujur), 熟 (shú - matang/masak).",
                    newWords = listOf(
                        Word("w59_9", "耐心", "nàixīn", "Sabar", "Karakter", "老师耐心地讲解了这道语法题。", "Lǎoshī nàixīn de jiǎngjiě le zhèdào yǔfǎ tí.", "Guru dengan sabar menjelaskan soal tata bahasa."),
                        Word("w59_10", "脾气", "píqi", "Temperamen / watak", "Karakter", "他的脾气很温和，很少生气。", "Tāde píqi hěn wēnhé, hěnshǎo shēngqì.", "Wataknya lembut, jarang sekali marah."),
                        Word("w59_11", "实在", "shízài", "Sungguh / jujur", "Keterangan", "今天的晚霞实在太美丽了。", "Jīntiān de wǎnxiá shízài tài měilì le.", "Senja hari ini sungguh terlalu indah."),
                        Word("w59_12", "熟", "shú", "Matang", "Sifat", "果园里的苹果都熟了。", "Guǒyuán lǐ de píngguǒ dōu shú le.", "Buah apel di kebun semuanya sudah matang.")
                    ),
                    exercises = bab59Stage3Part1Exercises,
                    exercisesPart1 = bab59Stage3Part1Exercises,
                    exercisesPart2 = bab59Stage3Part2Exercises
                ),
                Lesson(
                    id = "u59_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 59",
                    subtitle = "Kosakata 态度, 细心, 性, dan 性格",
                    grammarNote = "Sikap, ketelitian & kepribadian: 态度 (tàidù - sikap), 细心 (xìxīn - teliti/cermat), 性 (xìng - sufiks sifat/kualitas: 重要性), 性格 (xìnggé - kepribadian).",
                    newWords = listOf(
                        Word("w59_13", "态度", "tàidù", "Sikap", "Karakter", "她认真的学习态度值得学习。", "Tā rènzhēn de xuéxí tàidù zhídé xuéxí.", "Sikap belajarnya yang tekun patut diteladani."),
                        Word("w59_14", "细心", "xìxīn", "Teliti / cermat", "Sifat", "那位护士工作非常细心周到。", "Nàwèi hùshi gōngzuò fēicháng xìxīn zhōudào.", "Perawat itu bekerja sangat teliti dan saksama."),
                        Word("w59_15", "性", "xìng", "Sifat / kualitas (-itas)", "Akhiran", "大家意识到了安全的重要性。", "Dàjiā yìshi dào le ānquán de zhòngyàoxìng.", "Semua menyadari pentingnya keamanan."),
                        Word("w59_16", "性格", "xìnggé", "Kepribadian", "Karakter", "她的性格很开朗，容易相处。", "Tāde xìnggé hěn kāilǎng, róngyì xiāngchǔ.", "Kepribadiannya ceria dan mudah bergaul.")
                    ),
                    exercises = bab59Stage4Part1Exercises,
                    exercisesPart1 = bab59Stage4Part1Exercises,
                    exercisesPart2 = bab59Stage4Part2Exercises
                ),
                Lesson(
                    id = "u59_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 59",
                    subtitle = "Kosakata 严格, 勇敢, 仔细, dan 自信",
                    grammarNote = "Disiplin, keberanian & keyakinan diri: 严格 (yángé - ketat/disiplin), 勇敢 (yǒnggǎn - berani), 仔细 (zǐxì - saksama/teliti), 自信 (zìxìn - percaya diri).",
                    newWords = listOf(
                        Word("w59_17", "严格", "yángé", "Ketat / disiplin", "Sifat", "教练对运动员的要求非常严格。", "Jiàoliàn duì yùndòngyuán de yāoqiú fēicháng yángé.", "Pelatih menerapkan standar ketat bagi atlet."),
                        Word("w59_18", "勇敢", "yǒnggǎn", "Berani / gagah", "Sifat", "面对新的挑战我们要勇敢前进。", "Miànduì xīnde tiǎozhàn wǒmen yào yǒnggǎn qiánjìn.", "Menghadapi tantangan baru kita harus berani maju."),
                        Word("w59_19", "仔细", "zǐxì", "Saksama / teliti", "Sifat", "签合同前请仔细阅读每条内容。", "Qiān hétong qián qǐng zǐxì yuèdú měitiáo nèiróng.", "Sebelum tanda tangan kontrak baca dengan saksama."),
                        Word("w59_20", "自信", "zìxìn", "Percaya diri", "Karakter", "她自信地站在舞台上演讲。", "Tā zìxìn de zhàn zài wǔtái shang yǎnjiǎng.", "Dia berdiri di panggung berpidato dengan percaya diri.")
                    ),
                    exercises = bab59Stage5Part1Exercises,
                    exercisesPart1 = bab59Stage5Part1Exercises,
                    exercisesPart2 = bab59Stage5Part2Exercises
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
                PathNode("u60_n1", "Nyatakan, Puji & Jawab", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u60_l1"),
                PathNode("u60_n2", "Balasan, Saran & Terima", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u60_l2"),
                PathNode("u60_n3", "Jelaskan, Tolak & Kritik", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u60_l3"),
                PathNode("u60_n4", "Bincang, Diskusi & Sebut", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u60_l4"),
                PathNode("u60_n5", "Sebaliknya, Opini & Fokus", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u60_l5"),
                PathNode("u60_n6", "Kuis Cerita Bab 60", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u60_l1"),
                PathNode("u60_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u60_l1"),
                PathNode("u60_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u60_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u60_l1",
                    title = "Fondasi Kosakata Inti Bab 60",
                    subtitle = "Kosakata 表示, 表扬, 答应, dan 答",
                    grammarNote = "Verba tuturan & respons: 表示 (biǎoshì - menyatakan/mengungkapkan), 表扬 (biǎoyáng - memuji), 答应 (dāying - menyetujui/berjanji), 答 (dá - menjawab).",
                    newWords = listOf(
                        Word("w60_1", "表示", "biǎoshì", "Menyatakan", "Komunikasi", "她向大家表示真诚的感谢。", "Tā xiàng dàjiā biǎoshì zhēnchéng de gǎnxiè.", "Dia menyatakan terima kasih tulus kepada semua."),
                        Word("w60_2", "表扬", "biǎoyáng", "Memuji", "Komunikasi", "老师表扬了他这学期的进步。", "Lǎoshī biǎoyáng le tā zhè xuéqī de jìnbù.", "Guru memuji kemajuan pesatnya semester ini."),
                        Word("w60_3", "答应", "dāying", "Menyetujui / berjanji", "Komunikasi", "答应别人的事情必须做到。", "Dāying biérén de shìqing bìxū zuòdào.", "Hal yang sudah dijanjikan wajib ditepati."),
                        Word("w60_4", "答", "dá", "Menjawab", "Komunikasi", "她很快答对了老师的问题。", "Tā hěnkuài dá duì le lǎoshī de wèntí.", "Dia cepat menjawab benar pertanyaan guru.")
                    ),
                    exercises = bab60Stage1Part1Exercises,
                    exercisesPart1 = bab60Stage1Part1Exercises,
                    exercisesPart2 = bab60Stage1Part2Exercises
                ),
                Lesson(
                    id = "u60_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 60",
                    subtitle = "Kosakata 答案, 回复, 建议, dan 接受",
                    grammarNote = "Solusi, balasan & penerimaan saran: 答案 (dá’àn - jawaban/solusi), 回复 (huífù - membalas pesan), 建议 (jiànyì - saran/menyarankan), 接受 (jiēshòu - menerima).",
                    newWords = listOf(
                        Word("w60_5", "答案", "dá’àn", "Jawaban / solusi", "Akademik", "请检查这道题的答案是否正确。", "Qǐng jiǎnchá zhèdào tí de dá’àn shìfǒu zhèngquè.", "Periksa apakah jawaban soal ini sudah tepat."),
                        Word("w60_6", "回复", "huífù", "Membalas", "Komunikasi", "收到邮件后我及时回复了对方。", "Shōudào yóujiàn hòu wǒ jíshí huífù le duìfāng.", "Setelah menerima surel saya segera membalas."),
                        Word("w60_7", "建议", "jiànyì", "Saran / menyarankan", "Komunikasi", "我建议大家提前出发避免堵车。", "Wǒ jiànyì dàjiā tíqián chūfā bìmiǎn dǔchē.", "Saya menyarankan berangkat awal hindari macet."),
                        Word("w60_8", "接受", "jiēshòu", "Menerima", "Tindakan", "他虚心接受了同事的宝贵建议。", "Tā xūxīn jiēshòu le tóngshì de bǎoguì jiànyì.", "Dia rendah hati menerima saran berharga rekan.")
                    ),
                    exercises = bab60Stage2Part1Exercises,
                    exercisesPart1 = bab60Stage2Part1Exercises,
                    exercisesPart2 = bab60Stage2Part2Exercises
                ),
                Lesson(
                    id = "u60_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 60",
                    subtitle = "Kosakata 解释, 拒绝, 批评, dan 说明",
                    grammarNote = "Klarifikasi, penolakan & evaluasi: 解释 (jiěshì - menjelaskan), 拒绝 (jùjué - menolak), 批评 (pīpíng - mengkritik), 说明 (shuōmíng - menjelaskan/petunjuk).",
                    newWords = listOf(
                        Word("w60_9", "解释", "jiěshì", "Menjelaskan", "Komunikasi", "请听我解释今天迟到的原因。", "Qǐng tīng wǒ jiěshì jīntiān chídào de yuányīn.", "Dengarkan saya menjelaskan alasan terlambat."),
                        Word("w60_10", "拒绝", "jùjué", "Menolak", "Komunikasi", "她礼貌地拒绝了那个请求。", "Tā lǐmào de jùjué le nàge qǐngqiú.", "Dia dengan sopan menolak permintaan itu."),
                        Word("w60_11", "批评", "pīpíng", "Mengkritik", "Komunikasi", "善意的批评能帮助我们改正缺点。", "Shànyì de pīpíng néng bāngzhù wǒmen gǎizhèng quēdiǎn.", "Kritik membangun membantu perbaiki kekurangan."),
                        Word("w60_12", "说明", "shuōmíng", "Menjelaskan / petunjuk", "Komunikasi", "这个事实说明我们的方法有效。", "Zhège shìshí shuōmíng wǒmen de fāngfǎ yǒuxiào.", "Fakta ini membuktikan metode kita efektif.")
                    ),
                    exercises = bab60Stage3Part1Exercises,
                    exercisesPart1 = bab60Stage3Part1Exercises,
                    exercisesPart2 = bab60Stage3Part2Exercises
                ),
                Lesson(
                    id = "u60_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 60",
                    subtitle = "Kosakata 谈, 讨论, 提, dan 提到",
                    grammarNote = "Dialog & perujukan topik: 谈 (tán - berbincang), 讨论 (tǎolùn - berdiskusi), 提 (tí - mengajukan/menjinjing), 提到 (tídào - menyebutkan/merujuk).",
                    newWords = listOf(
                        Word("w60_13", "谈", "tán", "Berbincang", "Komunikasi", "下午我们喝茶谈了未来的计划。", "Xiàwǔ wǒmen hēchá tán le wèilái de jìhuà.", "Sore kami minum teh berbincang rencana depan."),
                        Word("w60_14", "讨论", "tǎolùn", "Berdiskusi", "Komunikasi", "大家正在会议室热烈讨论新方案。", "Dàjiā zhèngzài huìyìshì rèliè tǎolùn xīn fāng’àn.", "Semua sedang berdiskusi hangat di ruang rapat."),
                        Word("w60_15", "提", "tí", "Mengajukan / menjinjing", "Tindakan", "今天课堂上大家可以提问题。", "Jīntiān kètáng shang dàjiā kěyǐ tí wèntí.", "Di kelas hari ini semua boleh mengajukan tanya."),
                        Word("w60_16", "提到", "tídào", "Menyebutkan", "Komunikasi", "他在演讲中提到了留学经历。", "Tā zài yǎnjiǎng zhōng tídào le liúxué jīnglì.", "Dalam pidato dia menyebut pengalaman studi luar.")
                    ),
                    exercises = bab60Stage4Part1Exercises,
                    exercisesPart1 = bab60Stage4Part1Exercises,
                    exercisesPart2 = bab60Stage4Part2Exercises
                ),
                Lesson(
                    id = "u60_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 60",
                    subtitle = "Kosakata 相反, 笑话, 意见, dan 重点",
                    grammarNote = "Kontras argumen & penekanan utama: 相反 (xiāngfǎn - berlawanan/sebaliknya), 笑话 (xiàohua - lelucon), 意见 (yìjiàn - pendapat/masukan), 重点 (zhòngdiǎn - poin kunci).",
                    newWords = listOf(
                        Word("w60_17", "相反", "xiāngfǎn", "Sebaliknya / berlawanan", "Logika", "他们俩对这件事的看法完全相反。", "Tāmen liǎ duì zhèjiànshì de kànfǎ wánquán xiāngfǎn.", "Pandangan keduanya sepenuhnya berlawanan."),
                        Word("w60_18", "笑话", "xiàohua", "Lelucon / candaan", "Hiburan", "他很幽默，常讲笑话逗大家开心。", "Tā hěn yōumò, cháng jiǎng xiàohua dòu dàjiā kāixīn.", "Dia humoris, sering bercerita lelucon."),
                        Word("w60_19", "意见", "yìjiàn", "Pendapat / masukan", "Komunikasi", "我们欢迎大家提出宝贵意见。", "Wǒmen huānyíng dàjiā tíchū bǎoguì yìjiàn.", "Kami menyambut masukan berharga dari semua."),
                        Word("w60_20", "重点", "zhòngdiǎn", "Poin kunci / fokus", "Akademik", "考前复习要先掌握重点内容。", "Kǎoqián fùxí yào xiān zhǎngwò zhòngdiǎn nèiróng.", "Mengulas jelang ujian kuasai poin kunci dulu.")
                    ),
                    exercises = bab60Stage5Part1Exercises,
                    exercisesPart1 = bab60Stage5Part1Exercises,
                    exercisesPart2 = bab60Stage5Part2Exercises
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
                PathNode("u61_n1", "Daftar, Wisuda & Doktor", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u61_l1"),
                PathNode("u61_n2", "Beasiswa, Profesor & Ajar", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u61_l2"),
                PathNode("u61_n3", "Pendidikan, Kelas & Akhir", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u61_l3"),
                PathNode("u61_n4", "Masuk, KTP, Lamar & Guru", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u61_l4"),
                PathNode("u61_n5", "Fakultas, Dekan & Jurusan", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u61_l5"),
                PathNode("u61_n6", "Kuis Cerita Bab 61", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u61_l1"),
                PathNode("u61_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u61_l1"),
                PathNode("u61_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u61_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u61_l1",
                    title = "Fondasi Kosakata Inti Bab 61",
                    subtitle = "Kosakata 报名, 毕业, 毕业生, dan 博士",
                    grammarNote = "Tahap studi & gelar tinggi: 报名 (bàomíng - mendaftar), 毕业 (bìyè - lulus: 从...毕业), 毕业生 (bìyèshēng - wisudawan/lulusan), 博士 (bóshì - doktor S3/PhD).",
                    newWords = listOf(
                        Word("w61_1", "报名", "bàomíng", "Mendaftar", "Akademik", "我已经报名参加汉语考试。", "Wǒ yǐjīng bàomíng cānjiā Hànyǔ kǎoshì.", "Saya sudah mendaftar ujian bahasa Mandarin."),
                        Word("w61_2", "毕业", "bìyè", "Lulus kuliah", "Akademik", "明年夏天她将从北京大学毕业。", "Míngnián xiàtiān tā jiāng cóng Běijīng dàxué bìyè.", "Musim panas depan dia lulus dari Univ. Beijing."),
                        Word("w61_3", "毕业生", "bìyèshēng", "Lulusan / wisudawan", "Orang", "学校为今年的毕业生举办招聘会。", "Xuéxiào wèi jīnnián de bìyèshēng jǔbàn zhāopìnhuì.", "Kampus adakan bursa kerja bagi lulusan."),
                        Word("w61_4", "博士", "bóshì", "Doktor (S3)", "Gelar", "我哥哥正在攻读物理博士学位。", "Wǒ gēge zhèngzài gōngdú wùlǐ bóshì xuéwèi.", "Kakak saya sedang menempuh gelar doktor fisika.")
                    ),
                    exercises = bab61Stage1Part1Exercises,
                    exercisesPart1 = bab61Stage1Part1Exercises,
                    exercisesPart2 = bab61Stage1Part2Exercises
                ),
                Lesson(
                    id = "u61_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 61",
                    subtitle = "Kosakata 多数, 奖学金, 教授, dan 教学",
                    grammarNote = "Prestasi & pengajaran kampus: 多数 (duōshù - mayoritas), 奖学金 (jiǎngxuéjīn - beasiswa), 教授 (jiàoshòu - profesor), 教学 (jiàoxué - pengajaran).",
                    newWords = listOf(
                        Word("w61_5", "多数", "duōshù", "Mayoritas", "Kuantitas", "我们班多数同学喜欢文化课。", "Wǒmen bān duōshù tóngxué xǐhuan wénhuàkè.", "Mayoritas mahasiswa di kelas suka kelas budaya."),
                        Word("w61_6", "奖学金", "jiǎngxuéjīn", "Beasiswa", "Akademik", "因为成绩优秀她获得了奖学金。", "Yīnwèi chéngjì yōuxiù tā huòdé le jiǎngxuéjīn.", "Karena nilai unggul dia meraih beasiswa."),
                        Word("w61_7", "教授", "jiàoshòu", "Profesor", "Profesi", "李教授今天下午将做历史讲座。", "Lǐ jiàoshòu jīntiān xiàwǔ jiāng zuò lìshǐ jiǎngzuò.", "Profesor Li sore ini memberi kuliah umum sejarah."),
                        Word("w61_8", "教学", "jiàoxué", "Pengajaran", "Akademik", "这位老师的教学方法非常生动。", "Zhèwèi lǎoshī de jiàoxué fāngfǎ fēicháng shēngdòng.", "Metode pengajaran guru ini sangat hidup.")
                    ),
                    exercises = bab61Stage2Part1Exercises,
                    exercisesPart1 = bab61Stage2Part1Exercises,
                    exercisesPart2 = bab61Stage2Part2Exercises
                ),
                Lesson(
                    id = "u61_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 61",
                    subtitle = "Kosakata 教育, 课堂, 期, dan 期末",
                    grammarNote = "Sistem pendidikan & kalender akademik: 教育 (jiàoyù - pendidikan), 课堂 (kètáng - ruang kelas), 期 (qī - periode/edisi), 期末 (qīmò - akhir semester).",
                    newWords = listOf(
                        Word("w61_9", "教育", "jiàoyù", "Pendidikan", "Akademik", "良好的教育对孩子很重要。", "Liánghǎo de jiàoyù duì háizi hěn zhòngyào.", "Pendidikan yang baik penting bagi anak."),
                        Word("w61_10", "课堂", "kètáng", "Ruang kelas", "Tempat", "今天课堂上的讨论气氛很活跃。", "Jīntiān kètáng shang de tǎolùn qìfēn hěn huóyuè.", "Suasana diskusi di kelas hari ini sangat aktif."),
                        Word("w61_11", "期", "qī", "Periode / edisi", "Satuan", "这一期校园杂志的文章很精彩。", "Zhè yìqī xiàoyuán zázhì de wénzhāng hěn jīngcǎi.", "Artikel majalah kampus edisi ini sangat menarik."),
                        Word("w61_12", "期末", "qīmò", "Akhir semester", "Waktu", "期末考试快到了，大家忙着复习。", "Qīmò kǎoshì kuài dào le, dàjiā mángzhe fùxí.", "Ujian akhir semester dekat, semua sibuk belajar.")
                    ),
                    exercises = bab61Stage3Part1Exercises,
                    exercisesPart1 = bab61Stage3Part1Exercises,
                    exercisesPart2 = bab61Stage3Part2Exercises
                ),
                Lesson(
                    id = "u61_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 61",
                    subtitle = "Kosakata 入学, 身份证, 申请, dan 师生",
                    grammarNote = "Administrasi masuk & komunitas kampus: 入学 (rùxué - masuk kuliah/sekolah), 身份证 (shēnfènzhèng - kartu identitas), 申请 (shēnqǐng - mengajukan/melamar), 师生 (shīshēng - guru dan murid).",
                    newWords = listOf(
                        Word("w61_13", "入学", "rùxué", "Masuk sekolah / kuliah", "Akademik", "每年九月新生办理入学手续。", "Měinián jiǔyuè xīnshēng bànlǐ rùxué shǒuxù.", "Tiap September mahasiswa baru urus administrasi masuk."),
                        Word("w61_14", "身份证", "shēnfènzhèng", "Kartu identitas", "Dokumen", "办理入学时请带好身份证。", "Bànlǐ rùxué shí qǐng dàihǎo shēnfènzhèng.", "Saat mengurus masuk harap bawa kartu identitas."),
                        Word("w61_15", "申请", "shēnqǐng", "Mengajukan / melamar", "Tindakan", "她正在准备材料申请奖学金。", "Tā zhèngzài zhǔnbèi cáiliào shēnqǐng jiǎngxuéjīn.", "Dia sedang menyiapkan berkas melamar beasiswa."),
                        Word("w61_16", "师生", "shīshēng", "Guru dan murid", "Komunitas", "这所学校的师生关系非常融洽。", "Zhèsuǒ xuéxiào de shīshēng guānxi fēicháng róngqià.", "Hubungan guru dan murid sekolah ini sangat akrab.")
                    ),
                    exercises = bab61Stage4Part1Exercises,
                    exercisesPart1 = bab61Stage4Part1Exercises,
                    exercisesPart2 = bab61Stage4Part2Exercises
                ),
                Lesson(
                    id = "u61_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 61",
                    subtitle = "Kosakata 学院, 研究生, 院长, dan 专业",
                    grammarNote = "Struktur fakultas & spesialisasi studi: 学院 (xuéyuàn - fakultas/akademi), 研究生 (yánjiūshēng - mahasiswa pascasarjana), 院长 (yuànzhǎng - dekan), 专业 (zhuānyè - jurusan/profesional).",
                    newWords = listOf(
                        Word("w61_17", "学院", "xuéyuàn", "Fakultas / akademi", "Institusi", "她在著名的艺术学院学习绘画。", "Tā zài zhùmíng de yìshù xuéyuàn xuéxí huìhuà.", "Dia belajar melukis di fakultas seni ternama."),
                        Word("w61_18", "研究生", "yánjiūshēng", "Mahasiswa pascasarjana", "Akademik", "今年他顺利考上了研究生。", "Jīnnián tā shùnlì kǎoshàng le yánjiūshēng.", "Tahun ini dia lulus seleksi masuk pascasarjana."),
                        Word("w61_19", "院长", "yuànzhǎng", "Dekan", "Profesi", "院长在毕业典礼上发表讲话。", "Yuànzhǎng zài bìyè diǎnlǐ shang fābiǎo jiǎnghuà.", "Dekan menyampaikan pidato di upacara wisuda."),
                        Word("w61_20", "专业", "zhuānyè", "Jurusan / profesional", "Akademik", "她在大学学的专业是计算机。", "Tā zài dàxué xué de zhuānyè shì jìsuànjī.", "Jurusan kuliahnya adalah ilmu komputer.")
                    ),
                    exercises = bab61Stage5Part1Exercises,
                    exercisesPart1 = bab61Stage5Part1Exercises,
                    exercisesPart2 = bab61Stage5Part2Exercises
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
                PathNode("u62_n1", "Daftar Ujian, Hafal & Tulis", Color(0xFF00BFA5), NodeIconType.CAP, isCompleted = false, lessonId = "u62_l1"),
                PathNode("u62_n2", "Capai, Survei, Cara & Nilai", Color(0xFF00BFA5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u62_l2"),
                PathNode("u62_n3", "Gaokao, Lewat, Soal & Sekalian", Color(0xFF00BFA5), NodeIconType.CAP, isCompleted = false, lessonId = "u62_l3"),
                PathNode("u62_n4", "Lulus, Apapun, Riset & Pratinjau", Color(0xFF00BFA5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u62_l4"),
                PathNode("u62_n5", "Sertifikat, Bukti & Belajar Mandiri", Color(0xFF00BFA5), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u62_l5"),
                PathNode("u62_n6", "Kuis Cerita Bab 62", Color(0xFF00BFA5), NodeIconType.BOOK, isCompleted = false, lessonId = "u62_l1"),
                PathNode("u62_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u62_l1"),
                PathNode("u62_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u62_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u62_l1",
                    title = "Fondasi Kosakata Inti Bab 62",
                    subtitle = "Kosakata 报考, 背, 笔试, dan 不论",
                    grammarNote = "Persiapan ujian & konjungsi tak bersyarat: 报考 (bàokǎo - mendaftar ujian seleksi), 背 (bēi/bèi - menghafal/menggendong), 笔试 (bǐshì - ujian tertulis), 不论 (búlùn - tidak peduli / apapun).",
                    newWords = listOf(
                        Word("w62_1", "报考", "bàokǎo", "Mendaftar ujian", "Akademik", "她决定今年报考北京大学。", "Tā juédìng jīnnián bàokǎo Běijīng dàxué.", "Dia memutuskan mendaftar ujian Univ. Beijing tahun ini."),
                        Word("w62_2", "背", "bēi", "Menghafal / menggendong", "Belajar", "他每天早上都大声背生词。", "Tā měitiān zǎoshang dōu dàshēng bèi shēngcí.", "Setiap pagi dia menghafal kosakata baru dengan lantang."),
                        Word("w62_3", "笔试", "bǐshì", "Ujian tertulis", "Evaluasi", "笔试成绩下周就会公布。", "Bǐshì chéngjì xiàzhōu jiù huì gōngbù.", "Nilai ujian tertulis akan diumumkan minggu depan."),
                        Word("w62_4", "不论", "búlùn", "Tidak peduli / apapun", "Konjungsi", "不论遇到什么困难我们都要坚持。", "Búlùn yùdào shénme kùnnan wǒmen dōu yào jiānchí.", "Apapun kesulitan yang dihadapi, kita harus bertahan.")
                    ),
                    exercises = bab62Stage1Part1Exercises,
                    exercisesPart1 = bab62Stage1Part1Exercises,
                    exercisesPart2 = bab62Stage1Part2Exercises
                ),
                Lesson(
                    id = "u62_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 62",
                    subtitle = "Kosakata 达到, 调查, 方式, dan 分数",
                    grammarNote = "Target capaian & riset evaluasi: 达到 (dádào - mencapai standar), 调查 (diàochá - survei/investigasi), 方式 (fāngshì - cara/metode), 分数 (fēnshù - skor/nilai angka).",
                    newWords = listOf(
                        Word("w62_5", "达到", "dádào", "Mencapai", "Prestasi", "她的汉语水平已经达到了高级。", "Tā de Hànyǔ shuǐpíng yǐjīng dádào le gāojí.", "Tingkat bahasa Mandarinnya sudah mencapai level mahir."),
                        Word("w62_6", "调查", "diàochá", "Survei / penyelidikan", "Penelitian", "研究小组正在进行问卷调查。", "Yánjiū xiǎozǔ zhèngzài jìnxíng wènjuàn diàochá.", "Tim riset sedang melakukan survei kuesioner."),
                        Word("w62_7", "方式", "fāngshì", "Cara / metode", "Strategi", "找到适合自己的学习方式很重要。", "Zhǎodào shìhé zìjǐ de xuéxí fāngshì hěn zhòngyào.", "Menemukan metode belajar yang cocok sangat penting."),
                        Word("w62_8", "分数", "fēnshù", "Nilai / skor", "Evaluasi", "这次期末考试她的分数非常高。", "Zhècì qīmò kǎoshì tā de fēnshù fēicháng gāo.", "Skor ujian akhir semesternya kali ini sangat tinggi.")
                    ),
                    exercises = bab62Stage2Part1Exercises,
                    exercisesPart1 = bab62Stage2Part1Exercises,
                    exercisesPart2 = bab62Stage2Part2Exercises
                ),
                Lesson(
                    id = "u62_l3",
                    title = "Penguasaan Pola & Wacana Bab 62",
                    subtitle = "Kosakata 高考, 路过, 试题, dan 顺便",
                    grammarNote = "Ujian nasional & aktivitas keseharian: 高考 (gāokǎo - ujian masuk perguruan tinggi), 路过 (lùguò - melintas/lewat), 试题 (shìtí - soal ujian), 顺便 (shùnbiàn - sekalian/mumpung).",
                    newWords = listOf(
                        Word("w62_9", "高考", "gāokǎo", "Ujian masuk universitas", "Evaluasi", "高三学生正在积极准备高考。", "Gāosān xuésheng zhèngzài jījí zhǔnbèi gāokǎo.", "Siswa kelas 12 sedang giat mempersiapkan Gaokao."),
                        Word("w62_10", "路过", "lùguò", "Melintas / lewat", "Tindakan", "我回家的时候刚好路过图书馆。", "Wǒ huíjiā de shíhou gānghǎo lùguò túshūguǎn.", "Saat pulang saya kebetulan melintas di perpustakaan."),
                        Word("w62_11", "试题", "shìtí", "Soal ujian", "Evaluasi", "今年的数学试题难度比较大。", "Jīnnián de shùxué shìtí nándù bǐjiào dà.", "Tingkat kesulitan soal ujian matematika tahun ini cukup tinggi."),
                        Word("w62_12", "顺便", "shùnbiàn", "Sekalian / mumpung", "Adverbia", "你去书店时顺便帮我买词典。", "Nǐ qù shūdiàn shí shùnbiàn bāng wǒ mǎi cídiǎn.", "Saat ke toko buku sekalian bantu saya beli kamus.")
                    ),
                    exercises = bab62Stage3Part1Exercises,
                    exercisesPart1 = bab62Stage3Part1Exercises,
                    exercisesPart2 = bab62Stage3Part2Exercises
                ),
                Lesson(
                    id = "u62_l4",
                    title = "Integrasi Kalimat Kompleks Bab 62",
                    subtitle = "Kosakata 通过, 无论, 研究, dan 预习",
                    grammarNote = "Kelulusan & disiplin riset: 通过 (tōngguò - lulus/melalui), 无论 (wúlùn - bagaimanapun/apapun + 都), 研究 (yánjiū - meneliti/riset), 预习 (yùxí - mempelajari sebelum kelas).",
                    newWords = listOf(
                        Word("w62_13", "通过", "tōngguò", "Lulus / melalui", "Prestasi", "他凭着努力顺利通过了考试。", "Tā píngzhe nǔlì shùnlì tōngguò le kǎoshì.", "Berkat kerja keras dia berhasil lulus ujian."),
                        Word("w62_14", "无论", "wúlùn", "Apapun / bagaimanapun", "Konjungsi", "无论天气多冷他都坚持跑步。", "Wúlùn tiānqì duō lěng tā dōu jiānchí pǎobù.", "Sedingin apapun cuacanya dia tetap konsisten berlari."),
                        Word("w62_15", "研究", "yánjiū", "Meneliti / penelitian", "Penelitian", "教授带领我们研究古代历史。", "Jiàoshòu dàilǐng wǒmen yánjiū gǔdài lìshǐ.", "Profesor membimbing kami meneliti sejarah kuno."),
                        Word("w62_16", "预习", "yùxí", "Mempelajari lebih dulu", "Belajar", "上课前认真预习新课效果很好。", "Shàngkè qián rènzhēn yùxí xīnkè xiàoguǒ hěn hǎo.", "Mempelajari materi baru sebelum kelas hasilnya sangat baik.")
                    ),
                    exercises = bab62Stage4Part1Exercises,
                    exercisesPart1 = bab62Stage4Part1Exercises,
                    exercisesPart2 = bab62Stage4Part2Exercises
                ),
                Lesson(
                    id = "u62_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 62",
                    subtitle = "Kosakata 证, 证明, 自习, dan 做法",
                    grammarNote = "Bukti kompetensi & metode mandiri: 证 (zhèng - sertifikat/kartu bukti), 证明 (zhèngmíng - membuktikan/surat keterangan), 自习 (zìxí - belajar mandiri), 做法 (zuòfǎ - pendekatan/cara melakukan).",
                    newWords = listOf(
                        Word("w62_17", "证", "zhèng", "Kartu / sertifikat", "Dokumen", "进入图书馆需要出示学生证。", "Jìnrù túshūguǎn xūyào chūshì xuéshengzhèng.", "Masuk perpustakaan perlu menunjukkan kartu mahasiswa."),
                        Word("w62_18", "证明", "zhèngmíng", "Membuktikan / bukti", "Penelitian", "实验结果证明这个理论是正确的。", "Shíyàn jiéguǒ zhèngmíng zhège lǐlùn shì zhèngquè de.", "Hasil eksperimen membuktikan teori ini benar."),
                        Word("w62_19", "自习", "zìxí", "Belajar mandiri", "Belajar", "晚饭后许多同学去教室自习。", "Wǎnfàn hòu xǔduō tóngxué qù jiàoshì zìxí.", "Setelah makan malam banyak siswa belajar mandiri di kelas."),
                        Word("w62_20", "做法", "zuòfǎ", "Cara / pendekatan", "Strategi", "大家都很赞成她这种公平的做法。", "Dàjiā dōu hěn zànchéng tā zhèzhǒng gōngpíng de zuòfǎ.", "Semua sangat menyetujui pendekatannya yang adil ini.")
                    ),
                    exercises = bab62Stage5Part1Exercises,
                    exercisesPart1 = bab62Stage5Part1Exercises,
                    exercisesPart2 = bab62Stage5Part2Exercises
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
                PathNode("u63_n1", "Frasa, Terjemah & Surat", Color(0xFFAB47BC), NodeIconType.CAP, isCompleted = false, lessonId = "u63_l1"),
                PathNode("u63_n2", "Lisan, Satuan, Isi & Diari", Color(0xFFAB47BC), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u63_l2"),
                PathNode("u63_n3", "Tanggal, Hari, Isi & Web", Color(0xFFAB47BC), NodeIconType.CAP, isCompleted = false, lessonId = "u63_l3"),
                PathNode("u63_n4", "Artikel, Aksara & Baca", Color(0xFFAB47BC), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u63_l4"),
                PathNode("u63_n5", "Penulis, Esai & Pengarang", Color(0xFFAB47BC), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u63_l5"),
                PathNode("u63_n6", "Kuis Cerita Bab 63", Color(0xFFAB47BC), NodeIconType.BOOK, isCompleted = false, lessonId = "u63_l1"),
                PathNode("u63_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u63_l1"),
                PathNode("u63_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u63_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u63_l1",
                    title = "Fondasi Kosakata Inti Bab 63",
                    subtitle = "Kosakata 词语, 翻译, 父母, dan 回信",
                    grammarNote = "Literasi dasar & korespondensi: 词语 (cíyǔ - kata/frasa), 翻译 (fānyì - menerjemahkan: 翻译成...), 父母 (fùmǔ - orang tua), 回信 (huíxìn - membalas surat / surat balasan).",
                    newWords = listOf(
                        Word("w63_1", "词语", "cíyǔ", "Kata / frasa", "Bahasa", "老师在课堂上解释几个新词语。", "Lǎoshī zài kètáng shang jiěshì jǐge xīn cíyǔ.", "Guru menjelaskan beberapa kata baru di kelas."),
                        Word("w63_2", "翻译", "fānyì", "Menerjemahkan / terjemahan", "Bahasa", "她把这本小说翻译成了中文。", "Tā bǎ zhèběn xiǎoshuō fānyì chéng le Zhōngwén.", "Dia menerjemahkan novel ini ke bahasa Mandarin."),
                        Word("w63_3", "父母", "fùmǔ", "Orang tua", "Keluarga", "每个周末我都给父母打电话。", "Měige zhōumò wǒ dōu gěi fùmǔ dǎdiànhuà.", "Setiap akhir pekan saya menelepon orang tua."),
                        Word("w63_4", "回信", "huíxìn", "Membalas surat / balasan", "Komunikasi", "我非常期待收到父母的回信。", "Wǒ fēicháng qīdài shōudào fùmǔ de huíxìn.", "Saya sangat menantikan surat balasan dari orang tua.")
                    ),
                    exercises = bab63Stage1Part1Exercises,
                    exercisesPart1 = bab63Stage1Part1Exercises,
                    exercisesPart2 = bab63Stage1Part2Exercises
                ),
                Lesson(
                    id = "u63_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 63",
                    subtitle = "Kosakata 口语, 两, 内容, dan 日记",
                    grammarNote = "Keterampilan lisan & tulisan harian: 口语 (kǒuyǔ - bahasa lisan), 两 (liǎng - satuan 50 gram / tael), 内容 (nèiróng - isi/substansi), 日记 (rìjì - buku harian).",
                    newWords = listOf(
                        Word("w63_5", "口语", "kǒuyǔ", "Bahasa lisan", "Bahasa", "经常聊天能提高汉语口语。", "Jīngcháng liáotiān néng tígāo Hànyǔ kǒuyǔ.", "Sering mengobrol dapat meningkatkan bahasa lisan Mandarin."),
                        Word("w63_6", "两", "liǎng", "Satuan 50 gram (tael)", "Satuan", "爸爸买了三两清香的绿茶。", "Bàba mǎi le sān liǎng qīngxiāng de lǜchá.", "Ayah membeli tiga tael teh hijau wangi."),
                        Word("w63_7", "内容", "nèiróng", "Isi / substansi", "Literasi", "这本故事书的内容既有趣又实用。", "Zhèběn gùshishū de nèiróng jì yǒuqù yòu shíyòng.", "Isi buku cerita ini menarik sekaligus bermanfaat."),
                        Word("w63_8", "日记", "rìjì", "Buku harian", "Literasi", "每天睡前我坚持用中文写日记。", "Měitiān shuìqián wǒ jiānchí yòng Zhōngwén xiě rìjì.", "Setiap malam saya rutin menulis buku harian berbahasa Mandarin.")
                    ),
                    exercises = bab63Stage2Part1Exercises,
                    exercisesPart1 = bab63Stage2Part1Exercises,
                    exercisesPart2 = bab63Stage2Part2Exercises
                ),
                Lesson(
                    id = "u63_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 63",
                    subtitle = "Kosakata 日期, 日子, 填写, dan 网页",
                    grammarNote = "Penanggalan & literasi digital: 日期 (rìqī - tanggal), 日子 (rìzi - hari/kehidupan/masa), 填写 (tiánxiě - mengisi formulir), 网页 (wǎngyè - halaman web).",
                    newWords = listOf(
                        Word("w63_9", "日期", "rìqī", "Tanggal", "Waktu", "考试的日期已经定在下周六了。", "Kǎoshì de rìqī yǐjīng dìng zài xià zhōuliù le.", "Tanggal ujian sudah ditetapkan Sabtu depan."),
                        Word("w63_10", "日子", "rìzi", "Hari / kehidupan", "Waktu", "跟同学们一起学习的日子十分难忘。", "Gēn tóngxuémen yìqǐ xuéxí de rìzi shífēn nánwàng.", "Hari-hari belajar bersama teman sekelas sangat berkesan."),
                        Word("w63_11", "填写", "tiánxiě", "Mengisi formulir", "Administrasi", "请认真填写姓名和联系电话。", "Qǐng rènzhēn tiánxiě xìngmíng hé liánxì diànhuà.", "Harap isi nama lengkap dan nomor telepon dengan cermat."),
                        Word("w63_12", "网页", "wǎngyè", "Halaman web", "Digital", "她打开大学网页查找报名资料。", "Tā dǎkāi dàxué wǎngyè cházhǎo bàomíng zīliào.", "Dia membuka halaman web universitas mencari info pendaftaran.")
                    ),
                    exercises = bab63Stage3Part1Exercises,
                    exercisesPart1 = bab63Stage3Part1Exercises,
                    exercisesPart2 = bab63Stage3Part2Exercises
                ),
                Lesson(
                    id = "u63_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 63",
                    subtitle = "Kosakata 文章, 文字, 语法, dan 阅读",
                    grammarNote = "Struktur wacana & membaca: 文章 (wénzhāng - artikel/esai, satuan 篇), 文字 (wénzì - aksara/tulisan), 语法 (yǔfǎ - tata bahasa), 阅读 (yuèdú - membaca).",
                    newWords = listOf(
                        Word("w63_13", "文章", "wénzhāng", "Artikel / esai", "Literasi", "这篇文章结构清楚观点明确。", "Zhèpiān wénzhāng jiégòu qīngchu guāndiǎn míngquè.", "Artikel ini strukturnya jelas dan gagasannya tegas."),
                        Word("w63_14", "文字", "wénzì", "Aksara / tulisan", "Bahasa", "汉字是世界上最古老的文字之一。", "Hànzì shì shìjièshang zuì gǔlǎo de wénzì zhīyī.", "Aksara Tionghoa adalah salah satu tulisan tertua di dunia."),
                        Word("w63_15", "语法", "yǔfǎ", "Tata bahasa", "Bahasa", "学好语法有助于写出准确的句子。", "Xuéhǎo yǔfǎ yǒuzhùyú xiěchū zhǔnquè de jùzi.", "Menguasai tata bahasa membantu menulis kalimat tepat."),
                        Word("w63_16", "阅读", "yuèdú", "Membaca", "Literasi", "养成每天阅读的好习惯能开阔眼界。", "Yǎngchéng měitiān yuèdú de hǎo xíguàn néng kāikuò yǎnjiè.", "Membiasakan membaca setiap hari dapat memperluas wawasan.")
                    ),
                    exercises = bab63Stage4Part1Exercises,
                    exercisesPart1 = bab63Stage4Part1Exercises,
                    exercisesPart2 = bab63Stage4Part2Exercises
                ),
                Lesson(
                    id = "u63_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 63",
                    subtitle = "Kosakata 者, 作家, 作文, dan 作者",
                    grammarNote = "Akhiran pelaku & dunia kepenulisan: 者 (zhě - pelaku/orang yang: 读者/志愿者), 作家 (zuòjiā - sastrawan/penulis), 作文 (zuòwén - karangan/menulis esai), 作者 (zuòzhě - pengarang).",
                    newWords = listOf(
                        Word("w63_17", "者", "zhě", "Pelaku / orang yang", "Partikel", "许多读者都非常喜欢这本新书。", "Xǔduō dúzhě dōu fēicháng xǐhuan zhèběn xīnshū.", "Banyak pembaca sangat menyukai buku baru ini."),
                        Word("w63_18", "作家", "zuòjiā", "Sastrawan / penulis", "Profesi", "那位著名作家出版了一部新小说。", "Nàwèi zhùmíng zuòjiā chūbǎn le yíbù xīn xiǎoshuō.", "Sastrawan ternama itu menerbitkan novel baru."),
                        Word("w63_19", "作文", "zuòwén", "Karangan / esai", "Akademik", "她写的中文作文得到了老师表扬。", "Tā xiě de Zhōngwén zuòwén dédào le lǎoshī biǎoyáng.", "Karangan Mandarinnya mendapat pujian dari guru."),
                        Word("w63_20", "作者", "zuòzhě", "Pengarang / penulis", "Literasi", "这篇文章的作者表达了深刻的看法。", "Zhèpiān wénzhāng de zuòzhě biǎodá le shēnkè de kànfǎ.", "Pengarang artikel ini menyampaikan pandangan mendalam.")
                    ),
                    exercises = bab63Stage5Part1Exercises,
                    exercisesPart1 = bab63Stage5Part1Exercises,
                    exercisesPart2 = bab63Stage5Part2Exercises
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
                PathNode("u64_n1", "Sukses, Jadi, Kirim & Kungfu", Color(0xFF26A69A), NodeIconType.CAP, isCompleted = false, lessonId = "u64_l1"),
                PathNode("u64_n2", "Kampung, Ideal & Impian", Color(0xFF26A69A), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u64_l2"),
                PathNode("u64_n3", "Target, Mampu & Terampil", Color(0xFF26A69A), NodeIconType.CAP, isCompleted = false, lessonId = "u64_l3"),
                PathNode("u64_n4", "Cokelat, Gagal, Ahli & S2", Color(0xFF26A69A), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u64_l4"),
                PathNode("u64_n5", "Simak, Kebiasaan & Mimpi", Color(0xFF26A69A), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u64_l5"),
                PathNode("u64_n6", "Kuis Cerita Bab 64", Color(0xFF26A69A), NodeIconType.BOOK, isCompleted = false, lessonId = "u64_l1"),
                PathNode("u64_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u64_l1"),
                PathNode("u64_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u64_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u64_l1",
                    title = "Fondasi Kosakata Inti Bab 64",
                    subtitle = "Kosakata 成功, 成为, 发送, dan 功夫",
                    grammarNote = "Pencapaian & keterampilan: 成功 (chénggōng - berhasil/sukses), 成为 (chéngwéi - menjadi), 发送 (fāsòng - mengirim pesan/berkas), 功夫 (gōngfu - kungfu/keterampilan/usaha).",
                    newWords = listOf(
                        Word("w64_1", "成功", "chénggōng", "Berhasil / sukses", "Prestasi", "只有不断努力才能够取得成功。", "Zhǐyǒu búduàn nǔlì cái nénggòu qǔdé chénggōng.", "Hanya dengan terus berusaha baru bisa meraih kesuksesan."),
                        Word("w64_2", "成为", "chéngwéi", "Menjadi", "Transformasi", "毕业以后他成为了一名优秀医生。", "Bìyè yǐhòu tā chéngwéi le yìmíng yōuxiù yīshēng.", "Setelah lulus dia menjadi seorang dokter yang unggul."),
                        Word("w64_3", "发送", "fāsòng", "Mengirim", "Komunikasi", "我已经把报告文件发送给老师了。", "Wǒ yǐjīng bǎ bàogào wénjiàn fāsòng gěi lǎoshī le.", "Saya sudah mengirim berkas laporan kepada guru."),
                        Word("w64_4", "功夫", "gōngfu", "Kungfu / keterampilan", "Keahlian", "他非常喜爱中国功夫并且刻苦练习。", "Tā fēicháng xǐ'ài Zhōngguó gōngfu bìngqiě kèkǔ liànxí.", "Dia sangat menyukai kungfu Tiongkok dan giat berlatih.")
                    ),
                    exercises = bab64Stage1Part1Exercises,
                    exercisesPart1 = bab64Stage1Part1Exercises,
                    exercisesPart2 = bab64Stage1Part2Exercises
                ),
                Lesson(
                    id = "u64_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 64",
                    subtitle = "Kosakata 家乡, 理想, 梦, dan 梦想",
                    grammarNote = "Akar asal & visi masa depan: 家乡 (jiāxiāng - kampung halaman), 理想 (lǐxiǎng - cita-cita/ideal), 梦 (mèng - mimpi), 梦想 (mèngxiǎng - impian: 实现梦想).",
                    newWords = listOf(
                        Word("w64_5", "家乡", "jiāxiāng", "Kampung halaman", "Tempat", "我家乡春天的风景美丽极了。", "Wǒ jiāxiāng chūntiān de fēngjǐng měilì jíle.", "Pemandangan musim semi di kampung halaman sangat indah."),
                        Word("w64_6", "理想", "lǐxiǎng", "Cita-cita / ideal", "Visi", "每个年轻人都应该有自己的理想。", "Měige niánqīngrén dōu yīnggāi yǒu zìjǐ de lǐxiǎng.", "Setiap anak muda hendaknya memiliki cita-cita sendiri."),
                        Word("w64_7", "梦", "mèng", "Mimpi", "Pengalaman", "昨晚我做了一个非常美好的梦。", "Zuówǎn wǒ zuò le yíge fēicháng měihǎo de mèng.", "Semalam saya bermimpi sebuah mimpi yang indah."),
                        Word("w64_8", "梦想", "mèngxiǎng", "Impian / bermimpi", "Visi", "只要我们坚持下去就一定能实现梦想。", "Zhǐyào wǒmen jiānchí xiàqù jiù yídìng néng shíxiàn mèngxiǎng.", "Asalkan terus berjuang pasti bisa mewujudkan impian.")
                    ),
                    exercises = bab64Stage2Part1Exercises,
                    exercisesPart1 = bab64Stage2Part1Exercises,
                    exercisesPart2 = bab64Stage2Part2Exercises
                ),
                Lesson(
                    id = "u64_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 64",
                    subtitle = "Kosakata 目标, 能够, 能力, dan 巧",
                    grammarNote = "Target & kompetensi diri: 目标 (mùbiāo - target/sasaran), 能够 (nénggòu - mampu/dapat), 能力 (nénglì - kemampuan: 具备...能力), 巧 (qiǎo - kebetulan/terampil).",
                    newWords = listOf(
                        Word("w64_9", "目标", "mùbiāo", "Target / sasaran", "Rencana", "我们今年的目标是顺利通过四级考试。", "Wǒmen jīnnián de mùbiāo shì shùnlì tōngguò sìjí kǎoshì.", "Target kami tahun ini adalah lulus ujian HSK 4."),
                        Word("w64_10", "能够", "nénggòu", "Mampu / dapat", "Modalitas", "我相信你能够独立完成这项任务。", "Wǒ xiāngxìn nǐ nénggòu dúlì wánchéng zhèxiàng rènwu.", "Saya percaya kamu mampu menyelesaikan tugas ini secara mandiri."),
                        Word("w64_11", "能力", "nénglì", "Kemampuan / kapabilitas", "Keahlian", "她具备很强的解决问题的能力。", "Tā jùbèi hěnqiáng de jiějué wèntí de nénglì.", "Dia memiliki kemampuan pemecahan masalah yang sangat kuat."),
                        Word("w64_12", "巧", "qiǎo", "Terampil / kebetulan", "Sifat", "真巧我们俩竟然在火车站遇见了。", "Zhēn qiǎo wǒmen liǎ jìngrán zài huǒchēzhàn yùjiàn le.", "Sungguh kebetulan kita berdua bertemu di stasiun kereta.")
                    ),
                    exercises = bab64Stage3Part1Exercises,
                    exercisesPart1 = bab64Stage3Part1Exercises,
                    exercisesPart2 = bab64Stage3Part2Exercises
                ),
                Lesson(
                    id = "u64_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 64",
                    subtitle = "Kosakata 巧克力, 失败, 师傅, dan 硕士",
                    grammarNote = "Ketangguhan & jenjang keahlian: 巧克力 (qiǎokèlì - cokelat), 失败 (shībài - gagal/kegagalan), 师傅 (shīfu - master/sapaan hormat pekerja terampil), 硕士 (shuòshì - gelar magister S2).",
                    newWords = listOf(
                        Word("w64_13", "巧克力", "qiǎokèlì", "Cokelat", "Makanan", "好友送给我一盒手工巧克力。", "Hǎoyǒu sòng gěi wǒ yìhé shǒugōng qiǎokèlì.", "Sahabat menghadiahkan saya sekotak cokelat buatan tangan."),
                        Word("w64_14", "失败", "shībài", "Gagal / kegagalan", "Pengalaman", "不要害怕失败因为失败是成功之母。", "Búyào hàipà shībài yīnwèi shībài shì chénggōng zhīmǔ.", "Jangan takut gagal karena kegagalan adalah ibu kesuksesan."),
                        Word("w64_15", "师傅", "shīfu", "Master / guru ahli", "Sapaan", "他跟着一位老师傅学习传统手艺。", "Tā gēnzhe yíwèi lǎo shīfu xuéxí chuántǒng shǒuyì.", "Dia belajar kerajinan tradisional bersama seorang master senior."),
                        Word("w64_16", "硕士", "shuòshì", "Gelar magister (S2)", "Akademik", "姐姐今年顺利获得了教育硕士学位。", "Jiějie jīnnián shùnlì huòdé le jiàoyù shuòshì xuéwèi.", "Kakak perempuan meraih gelar magister pendidikan tahun ini.")
                    ),
                    exercises = bab64Stage4Part1Exercises,
                    exercisesPart1 = bab64Stage4Part1Exercises,
                    exercisesPart2 = bab64Stage4Part2Exercises
                ),
                Lesson(
                    id = "u64_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 64",
                    subtitle = "Kosakata 听力, 无法, 养成, dan 做梦",
                    grammarNote = "Pembentukan kebiasaan & keterampilan bahasa: 听力 (tīnglì - kemampuan menyimak), 无法 (wúfǎ - tidak mampu/tak dapat), 养成 (yǎngchéng - membentuk: 养成...习惯), 做梦 (zuòmèng - bermimpi).",
                    newWords = listOf(
                        Word("w64_17", "听力", "tīnglì", "Kemampuan menyimak", "Bahasa", "每天听中文录音可以快速提高听力。", "Měitiān tīng Zhōngwén lùyīn kěyǐ kuàisù tígāo tīnglì.", "Mendengarkan rekaman Mandarin tiap hari meningkatkan menyimak."),
                        Word("w64_18", "无法", "wúfǎ", "Tidak mampu / tak dapat", "Modalitas", "因为下大雨飞机无法按时起飞。", "Yīnwèi xià dàyǔ fēijī wúfǎ ànshí qǐfēi.", "Karena hujan deras pesawat tidak dapat lepas landas tepat waktu."),
                        Word("w64_19", "养成", "yǎngchéng", "Membentuk kebiasaan", "Pengembangan", "从小要养成早睡早起的好习惯。", "Cóngxiǎo yào yǎngchéng zǎoshuì zǎoqǐ de hǎo xíguàn.", "Sejak kecil harus membentuk kebiasaan tidur dan bangun pagi."),
                        Word("w64_20", "做梦", "zuòmèng", "Bermimpi", "Pengalaman", "昨天晚上我做梦自己在海边度假。", "Zuótiān wǎnshang wǒ zuòmèng zìjǐ zài hǎibiān dùjià.", "Malam tadi saya bermimpi sedang berlibur di tepi pantai.")
                    ),
                    exercises = bab64Stage5Part1Exercises,
                    exercisesPart1 = bab64Stage5Part1Exercises,
                    exercisesPart2 = bab64Stage5Part2Exercises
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
                PathNode("u65_n1", "Tebak, Rasa, Kira & Lucu", Color(0xFF5C6BC0), NodeIconType.CAP, isCompleted = false, lessonId = "u65_l1"),
                PathNode("u65_n2", "Ragu, Kenang, Pengalaman", Color(0xFF5C6BC0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u65_l2"),
                PathNode("u65_n3", "Paham, Berkesan & Nilai", Color(0xFF5C6BC0), NodeIconType.CAP, isCompleted = false, lessonId = "u65_l3"),
                PathNode("u65_n4", "Ingatkan, Gagasan & Ramah", Color(0xFF5C6BC0), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u65_l4"),
                PathNode("u65_n5", "Sebab, Ilmu, Terpaksa & Ide", Color(0xFF5C6BC0), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u65_l5"),
                PathNode("u65_n6", "Kuis Cerita Bab 65", Color(0xFF5C6BC0), NodeIconType.BOOK, isCompleted = false, lessonId = "u65_l1"),
                PathNode("u65_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u65_l1"),
                PathNode("u65_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u65_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u65_l1",
                    title = "Fondasi Kosakata Inti Bab 65",
                    subtitle = "Kosakata 猜, 感受, 估计, dan 好笑",
                    grammarNote = "Persepsi & dugaan logis: 猜 (cāi - menebak), 感受 (gǎnshòu - merasakan/perasaan), 估计 (gūjì - memperkirakan), 好笑 (hǎoxiào - lucu/menggelikan).",
                    newWords = listOf(
                        Word("w65_1", "猜", "cāi", "Menebak", "Kognisi", "你猜一猜我给你买了什么礼物。", "Nǐ cāi yicāi wǒ gěi nǐ mǎi le shénme lǐwù.", "Coba tebak hadiah apa yang kubelikan untukmu."),
                        Word("w65_2", "感受", "gǎnshòu", "Merasakan / perasaan", "Emosi", "在这座城市我感受到了大家的温暖。", "Zài zhèzuò chéngshì wǒ gǎnshòu dào le dàjiā de wēnnuǎn.", "Di kota ini saya merasakan kehangatan masyarakat setempat."),
                        Word("w65_3", "估计", "gūjì", "Memperkirakan", "Logika", "我估计火车再过十分钟就到站了。", "Wǒ gūjì huǒchē zài guò shífēnzhōng jiù dàozhàn le.", "Saya perkirakan kereta tiba dalam sepuluh menit lagi."),
                        Word("w65_4", "好笑", "hǎoxiào", "Lucu / menggelikan", "Ekspresi", "他讲的故事太好笑逗得大家大笑。", "Tā jiǎng de gùshi tài hǎoxiào dòude dàjiā dàxiào.", "Cerita yang dia kisahkan sangat lucu membuat semua tertawa.")
                    ),
                    exercises = bab65Stage1Part1Exercises,
                    exercisesPart1 = bab65Stage1Part1Exercises,
                    exercisesPart2 = bab65Stage1Part2Exercises
                ),
                Lesson(
                    id = "u65_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 65",
                    subtitle = "Kosakata 怀疑, 回忆, 经验, dan 考虑",
                    grammarNote = "Refleksi & pertimbangan: 怀疑 (huáiyí - meragukan/curiga), 回忆 (huíyì - kenangan/mengenang), 经验 (jīngyàn - pengalaman), 考虑 (kǎolǜ - mempertimbangkan).",
                    newWords = listOf(
                        Word("w65_5", "怀疑", "huáiyí", "Meragukan / curiga", "Kognisi", "我从来没有怀疑过他的诚实和能力。", "Wǒ cónglái méiyǒu huáiyí guo tā de chéngshí hé nénglì.", "Saya tidak pernah meragukan ketulusan dan kemampuannya."),
                        Word("w65_6", "回忆", "huíyì", "Kenangan / mengenang", "Memori", "这张老照片勾起了美好的童年回忆。", "Zhèzhāng lǎozhàopiàn gōuqǐ le měihǎo de tóngnián huíyì.", "Foto lama ini membangkitkan kenangan indah masa kecil."),
                        Word("w65_7", "经验", "jīngyàn", "Pengalaman", "Wawasan", "这位老医生拥有非常丰富的经验。", "Zhèwèi lǎo yīshēng yōngyǒu fēicháng fēngfù de jīngyàn.", "Dokter senior ini memiliki pengalaman yang sangat kaya."),
                        Word("w65_8", "考虑", "kǎolǜ", "Mempertimbangkan", "Logika", "这件重要的事情需要我们仔细考虑。", "Zhèjiàn zhòngyào de shìqing xūyào wǒmen zǐxì kǎolǜ.", "Masalah penting ini perlu kita pertimbangkan dengan saksama.")
                    ),
                    exercises = bab65Stage2Part1Exercises,
                    exercisesPart1 = bab65Stage2Part1Exercises,
                    exercisesPart2 = bab65Stage2Part2Exercises
                ),
                Lesson(
                    id = "u65_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 65",
                    subtitle = "Kosakata 理解, 难忘, 判断, dan 深",
                    grammarNote = "Pemahaman & penilaian mendalam: 理解 (lǐjiě - memahami), 难忘 (nánwàng - tak terlupakan), 判断 (pànduàn - menilai/menentukan), 深 (shēn - dalam/mendalam).",
                    newWords = listOf(
                        Word("w65_9", "理解", "lǐjiě", "Memahami", "Kognisi", "互相理解是保持深厚友谊的基础。", "Hùxiāng lǐjiě shì bǎochí shēnhòu yǒuyì de jīchǔ.", "Saling memahami adalah dasar penting persahabatan sejati."),
                        Word("w65_10", "难忘", "nánwàng", "Tak terlupakan", "Memori", "这次旅行给我们留下了难忘的印象。", "Zhècì lǚxíng gěi wǒmen liúxià le nánwàng de yìnxiàng.", "Perjalanan kali ini memberi kami kesan tak terlupakan."),
                        Word("w65_11", "判断", "pànduàn", "Menilai / menentukan", "Logika", "事实证明他当初的判断完全正确。", "Shìshí zhèngmíng tā dāngchū de pànduàn wánquán zhèngquè.", "Fakta membuktikan penilaian awalnya benar sekali."),
                        Word("w65_12", "深", "shēn", "Dalam / mendalam", "Sifat", "这部经典作品给读者留下很深的印象。", "Zhèbù jīngdiǎn zuòpǐn gěi dúzhě liúxià hěn shēn de yìnxiàng.", "Karya klasik ini meninggalkan kesan yang sangat mendalam.")
                    ),
                    exercises = bab65Stage3Part1Exercises,
                    exercisesPart1 = bab65Stage3Part1Exercises,
                    exercisesPart2 = bab65Stage3Part2Exercises
                ),
                Lesson(
                    id = "u65_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 65",
                    subtitle = "Kosakata 提醒, 想法, 醒, dan 友好",
                    grammarNote = "Interaksi & kesadaran: 提醒 (tíxǐng - mengingatkan), 想法 (xiǎngfǎ - gagasan/pemikiran), 醒 (xǐng - bangun/sadar), 友好 (yǒuhǎo - ramah/bersahabat).",
                    newWords = listOf(
                        Word("w65_13", "提醒", "tíxǐng", "Mengingatkan", "Komunikasi", "谢谢你及时提醒我带上身份证。", "Xièxie nǐ jíshí tíxǐng wǒ dàishàng shēnfènzhèng.", "Terima kasih sudah mengingatkan saya membawa KTP."),
                        Word("w65_14", "想法", "xiǎngfǎ", "Gagasan / pemikiran", "Kognisi", "你提出的这个新想法非常有创意。", "Nǐ tíchū de zhège xīn xiǎngfǎ fēicháng yǒu chuàngyì.", "Gagasan baru yang kamu ajukan sungguh kreatif."),
                        Word("w65_15", "醒", "xǐng", "Bangun / sadar", "Aktivitas", "今天早上六点整我就自然醒了。", "Jīntiān zǎoshang liùdiǎn zhěng wǒ jiù zìrán xǐng le.", "Pagi ini jam enam tepat saya sudah bangun sendiri."),
                        Word("w65_16", "友好", "yǒuhǎo", "Ramah / bersahabat", "Sikap", "隔壁的新邻居对人非常友好热情。", "Gébì de xīn línjū duì rén fēicháng yǒuhǎo rèqíng.", "Tetangga baru di sebelah sangat ramah dan hangat.")
                    ),
                    exercises = bab65Stage4Part1Exercises,
                    exercisesPart1 = bab65Stage4Part1Exercises,
                    exercisesPart2 = bab65Stage4Part2Exercises
                ),
                Lesson(
                    id = "u65_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 65",
                    subtitle = "Kosakata 原因, 知识, 只好, dan 主意",
                    grammarNote = "Sintesis kebijaksanaan: 原因 (yuányīn - sebab/alasan), 知识 (zhīshi - pengetahuan), 只好 (zhǐhǎo - terpaksa), 主意 (zhǔyi - ide/rencana).",
                    newWords = listOf(
                        Word("w65_17", "原因", "yuányīn", "Sebab / alasan", "Logika", "我们必须找出发生错误的主要原因。", "Wǒmen bìxū zhǎochū fāshēng cuòwù de zhǔyào yuányīn.", "Kita harus menemukan sebab utama terjadinya kesalahan."),
                        Word("w65_18", "知识", "zhīshi", "Pengetahuan", "Wawasan", "多读好书可以不断丰富我们的知识。", "Duō dú hǎoshū kěyǐ búduàn fēngfù wǒmen de zhīshi.", "Banyak membaca buku bermutu memperkaya pengetahuan kita."),
                        Word("w65_19", "只好", "zhǐhǎo", "Terpaksa", "Adverbia", "外面下大雨了我们只好待在家里。", "Wàimiàn xià dàyǔ le wǒmen zhǐhǎo dāi zài jiālǐ.", "Di luar hujan deras, kami terpaksa tinggal di rumah."),
                        Word("w65_20", "主意", "zhǔyi", "Ide / rencana", "Kognisi", "你想出的好主意得到了大家赞成。", "Nǐ xiǎngchū de hǎo zhǔyi dédào le dàjiā zànchéng.", "Ide bagus yang kamu usulkan disetujui semua teman.")
                    ),
                    exercises = bab65Stage5Part1Exercises,
                    exercisesPart1 = bab65Stage5Part1Exercises,
                    exercisesPart2 = bab65Stage5Part2Exercises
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
                PathNode("u66_n1", "Signifikan, Tinggal & Kejar", Color(0xFFFF7043), NodeIconType.CAP, isCompleted = false, lessonId = "u66_l1"),
                PathNode("u66_n2", "Gaji, Manfaat & Kompeten", Color(0xFFFF7043), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u66_l2"),
                PathNode("u66_n3", "Kirim, Wawancara & Praktis", Color(0xFFFF7043), NodeIconType.CAP, isCompleted = false, lessonId = "u66_l3"),
                PathNode("u66_n4", "Syarat, Lamar & Rekrutmen", Color(0xFFFF7043), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u66_l4"),
                PathNode("u66_n5", "Bayar, Profesi & Selamat", Color(0xFFFF7043), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u66_l5"),
                PathNode("u66_n6", "Kuis Cerita Bab 66", Color(0xFFFF7043), NodeIconType.BOOK, isCompleted = false, lessonId = "u66_l1"),
                PathNode("u66_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u66_l1"),
                PathNode("u66_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u66_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u66_l1",
                    title = "Fondasi Kosakata Inti Bab 66",
                    subtitle = "Kosakata 大大, 待, 低, dan 赶",
                    grammarNote = "Dinamika persiapan karier: 大大 (dàdà - secara signifikan), 待 (dāi - tinggal/berada), 低 (dī - rendah), 赶 (gǎn - bergegas/mengejar waktu).",
                    newWords = listOf(
                        Word("w66_1", "大大", "dàdà", "Secara signifikan", "Adverbia", "这种新方法大大提高了工作效率。", "Zhèzhǒng xīn fāngfǎ dàdà tígāo le gōngzuò xiàolǜ.", "Metode baru ini secara signifikan meningkatkan efisiensi kerja."),
                        Word("w66_2", "待", "dāi", "Tinggal / berada", "Aktivitas", "他在北京待了整整三年时间。", "Tā zài Běijīng dāi le zhěngzhěng sānnián shíjiān.", "Dia sudah tinggal di Beijing selama tiga tahun penuh."),
                        Word("w66_3", "低", "dī", "Rendah", "Sifat", "这里冬天的气温非常低。", "Zhèlǐ dōngtiān de qìwēn fēicháng dī.", "Suhu musim dingin di sini sangat rendah."),
                        Word("w66_4", "赶", "gǎn", "Bergegas / mengejar", "Aktivitas", "他一大早就去机场赶早班飞机。", "Tā yídàzǎo jiù qù jīchǎng gǎn zǎobān fēijī.", "Pagi-pagi sekali dia ke bandara mengejar pesawat pertama.")
                    ),
                    exercises = bab66Stage1Part1Exercises,
                    exercisesPart1 = bab66Stage1Part1Exercises,
                    exercisesPart2 = bab66Stage1Part2Exercises
                ),
                Lesson(
                    id = "u66_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 66",
                    subtitle = "Kosakata 工资, 喊, 好处, dan 合格",
                    grammarNote = "Kompensasi & standar kompetensi: 工资 (gōngzī - gaji/upah), 喊 (hǎn - berteriak/memanggil), 好处 (hǎochù - manfaat/keuntungan), 合格 (hégé - memenuhi syarat/kompeten).",
                    newWords = listOf(
                        Word("w66_5", "工资", "gōngzī", "Gaji / upah", "Karier", "这家公司每个月底都按时发工资。", "Zhèjiā gōngsī měige yuèdǐ dōu ànshí fā gōngzī.", "Perusahaan ini membayarkan gaji tepat waktu tiap akhir bulan."),
                        Word("w66_6", "喊", "hǎn", "Berteriak / memanggil", "Komunikasi", "门外有人正在大声喊你名字。", "Ménwài yǒurén zhèngzài dàshēng hǎn nǐ míngzi.", "Di luar pintu ada yang sedang memanggil namamu."),
                        Word("w66_7", "好处", "hǎochù", "Manfaat / keuntungan", "Evaluasi", "掌握外语对职业发展有很大好处。", "Zhǎngwò wàiyǔ duì zhíyè fāzhǎn yǒu hěndà hǎochù.", "Menguasai bahasa asing membawa banyak manfaat bagi karier."),
                        Word("w66_8", "合格", "hégé", "Memenuhi syarat", "Standar", "经过培训他成为了一名合格员工。", "Jīngguò péixùn tā chéngwéi le yìmíng hégé yuángōng.", "Setelah pelatihan dia menjadi karyawan yang kompeten.")
                    ),
                    exercises = bab66Stage2Part1Exercises,
                    exercisesPart1 = bab66Stage2Part1Exercises,
                    exercisesPart2 = bab66Stage2Part2Exercises
                ),
                Lesson(
                    id = "u66_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 66",
                    subtitle = "Kosakata 寄, 面试, 实际, dan 使用",
                    grammarNote = "Proses seleksi & operasional kerja: 寄 (jì - mengirim pos/berkas), 面试 (miànshì - wawancara), 实际 (shíjì - nyata/praktis), 使用 (shǐyòng - menggunakan).",
                    newWords = listOf(
                        Word("w66_9", "寄", "jì", "Mengirim (pos/paket)", "Komunikasi", "我去邮局给公司寄了一份简历。", "Wǒ qù yóujú gěi gōngsī jì le yífèn jiǎnlì.", "Saya ke kantor pos mengirim satu berkas CV ke perusahaan."),
                        Word("w66_10", "面试", "miànshì", "Wawancara", "Rekrutmen", "明天上午我要去科技公司参加面试。", "Míngtiān shàngwǔ wǒ yào qù kējì gōngsī cānjiā miànshì.", "Besok pagi saya mengikuti wawancara di perusahaan teknologi."),
                        Word("w66_11", "实际", "shíjì", "Nyata / praktis", "Evaluasi", "工作计划必须结合公司的实际情况。", "Gōngzuò jìhuà bìxū jiéhé gōngsī de shíjì qíngkuàng.", "Rencana kerja harus disesuaikan kondisi nyata perusahaan."),
                        Word("w66_12", "使用", "shǐyòng", "Menggunakan", "Operasional", "她非常熟练地使用各种办公软件。", "Tā fēicháng shúliàn de shǐyòng gèzhǒng bàngōng ruǎnjiàn.", "Dia sangat mahir menggunakan berbagai perangkat lunak kantor.")
                    ),
                    exercises = bab66Stage3Part1Exercises,
                    exercisesPart1 = bab66Stage3Part1Exercises,
                    exercisesPart2 = bab66Stage3Part2Exercises
                ),
                Lesson(
                    id = "u66_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 66",
                    subtitle = "Kosakata 条件, 应聘, 用于, dan 招聘",
                    grammarNote = "Rekrutmen & kualifikasi: 条件 (tiáojiàn - syarat/kondisi: 符合条件), 应聘 (yìngpìn - melamar pekerjaan), 用于 (yòngyú - digunakan untuk), 招聘 (zhāopìn - merekrut).",
                    newWords = listOf(
                        Word("w66_13", "条件", "tiáojiàn", "Syarat / kondisi", "Rekrutmen", "她的学历和经验完全符合招聘条件。", "Tā de xuélì hé jīngyàn wánquán fúhé zhāopìn tiáojiàn.", "Pendidikan dan pengalamannya memenuhi syarat rekrutmen."),
                        Word("w66_14", "应聘", "yìngpìn", "Melamar pekerjaan", "Rekrutmen", "许多毕业生来应聘这份翻译职位。", "Xǔduō bìyèshēng lái yìngpìn zhèfèn fānyì zhíwèi.", "Banyak lulusan datang melamar posisi penerjemah ini."),
                        Word("w66_15", "用于", "yòngyú", "Digunakan untuk", "Operasional", "这笔资金专门用于支持大学生研究。", "Zhèbǐ zījīn zhuānmén yòngyú zhīchí dàxuéshēng yánjiū.", "Dana ini khusus digunakan mendukung penelitian mahasiswa."),
                        Word("w66_16", "招聘", "zhāopìn", "Merekrut / lowongan", "Rekrutmen", "我们公司正在招聘几位软件工程师。", "Wǒmen gōngsī zhèngzài zhāopìn jǐwèi ruǎnjiàn gōngchéngshī.", "Perusahaan kami sedang merekrut beberapa insinyur perangkat lunak.")
                    ),
                    exercises = bab66Stage4Part1Exercises,
                    exercisesPart1 = bab66Stage4Part1Exercises,
                    exercisesPart2 = bab66Stage4Part2Exercises
                ),
                Lesson(
                    id = "u66_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 66",
                    subtitle = "Kosakata 着火, 支付, 职业, dan 祝贺",
                    grammarNote = "Keselamatan, transaksi & apresiasi karier: 着火 (zháohuǒ - terbakar), 支付 (zhīfù - membayar), 职业 (zhíyè - profesi), 祝贺 (zhùhè - mengucapkan selamat).",
                    newWords = listOf(
                        Word("w66_17", "着火", "zháohuǒ", "Terbakar / kebakaran", "Keselamatan", "工厂里要注意安全防止发生着火。", "Gōngchǎng li yào zhùyì ānquán fángzhǐ fāshēng zháohuǒ.", "Di pabrik harus jaga keselamatan agar tidak terjadi kebakaran."),
                        Word("w66_18", "支付", "zhīfù", "Membayar", "Keuangan", "现在顾客可以用手机方便地支付费用。", "Xiànzài gùkè kěyǐ yòng shǒujī fāngbiàn de zhīfù fèiyòng.", "Kini pelanggan dapat membayar biaya dengan praktis memakai ponsel."),
                        Word("w66_19", "职业", "zhíyè", "Profesi / pekerjaan", "Karier", "教师是一项非常受人尊敬的职业。", "Jiàoshī shì yíxiàng fēicháng shòurén zūnjìng de zhíyè.", "Guru adalah profesi mulia yang sangat dihormati."),
                        Word("w66_20", "祝贺", "zhùhè", "Mengucapkan selamat", "Apresiasi", "热烈祝贺你被那家理想的公司录取。", "Rèliè zhùhè nǐ bèi nàjiā lǐxiǎng de gōngsī lùqǔ.", "Selamat hangat kepadamu telah diterima di perusahaan impian.")
                    ),
                    exercises = bab66Stage5Part1Exercises,
                    exercisesPart1 = bab66Stage5Part1Exercises,
                    exercisesPart2 = bab66Stage5Part2Exercises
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
                PathNode("u67_n1", "Atur, Arloji, Tabel & Cetak", Color(0xFF42A5F5), NodeIconType.CAP, isCompleted = false, lessonId = "u67_l1"),
                PathNode("u67_n2", "Printer, Salin & Rencana", Color(0xFF42A5F5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u67_l2"),
                PathNode("u67_n3", "Lembur, Perkuat & Antre", Color(0xFF42A5F5), NodeIconType.CAP, isCompleted = false, lessonId = "u67_l3"),
                PathNode("u67_n4", "Tugas, Jadwal & Info", Color(0xFF42A5F5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u67_l4"),
                PathNode("u67_n5", "Berkas, Item & Dukungan", Color(0xFF42A5F5), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u67_l5"),
                PathNode("u67_n6", "Kuis Cerita Bab 67", Color(0xFF42A5F5), NodeIconType.BOOK, isCompleted = false, lessonId = "u67_l1"),
                PathNode("u67_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u67_l1"),
                PathNode("u67_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u67_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u67_l1",
                    title = "Fondasi Kosakata Inti Bab 67",
                    subtitle = "Kosakata 安排, 表, 表格, dan 打印",
                    grammarNote = "Administrasi dasar kantor: 安排 (ānpái - mengatur/menyusun), 表 (biǎo - arloji/formulir), 表格 (biǎogé - formulir/tabel), 打印 (dǎyìn - mencetak).",
                    newWords = listOf(
                        Word("w67_1", "安排", "ānpái", "Mengatur / menyusun", "Kantor", "经理已经安排好了本周的会议日程。", "Jīnglǐ yǐjīng ānpái hǎo le běnzhōu de huìyì rìchéng.", "Manajer sudah mengatur agenda rapat minggu ini."),
                        Word("w67_2", "表", "biǎo", "Arloji / formulir", "Benda", "他手腕上戴的这块表非常准确。", "Tā shǒuwàn shang dài de zhèkuài biǎo fēicháng zhǔnquè.", "Jam tangan yang dia kenakan sangat akurat."),
                        Word("w67_3", "表格", "biǎogé", "Formulir / tabel", "Dokumen", "请在下午之前提交这份员工表格。", "Qǐng zài xiàwǔ zhīqián tíjiāo zhèfèn yuángōng biǎogé.", "Harap serahkan formulir karyawan ini sebelum sore."),
                        Word("w67_4", "打印", "dǎyìn", "Mencetak", "Kantor", "麻烦你帮我打印十份会议材料。", "Máfan nǐ bāng wǒ dǎyìn shífèn huìyì cáiliào.", "Tolong bantu saya mencetak sepuluh salinan bahan rapat.")
                    ),
                    exercises = bab67Stage1Part1Exercises,
                    exercisesPart1 = bab67Stage1Part1Exercises,
                    exercisesPart2 = bab67Stage1Part2Exercises
                ),
                Lesson(
                    id = "u67_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 67",
                    subtitle = "Kosakata 打印机, 复印, 共同, dan 计划",
                    grammarNote = "Perangkat kerja & perencanaan tim: 打印机 (dǎyìnjī - printer), 复印 (fùyìn - memfotokopi), 共同 (gòngtóng - bersama), 计划 (jìhuà - rencana/merencanakan).",
                    newWords = listOf(
                        Word("w67_5", "打印机", "dǎyìnjī", "Mesin pencetak / printer", "Perangkat", "这台新打印机的速度很快字迹清晰。", "Zhètái xīn dǎyìnjī de sùdù hěnkuài zìjì qīngxī.", "Printer baru ini cepat dan hasil cetaknya jernih."),
                        Word("w67_6", "复印", "fùyìn", "Memfotokopi", "Kantor", "请帮我把这张身份证复印两份。", "Qǐng bāng wǒ bǎ zhèzhāng shēnfènzhèng fùyìn liǎngfèn.", "Tolong bantu saya fotokopi kartu identitas ini dua lembar."),
                        Word("w67_7", "共同", "gòngtóng", "Bersama / umum", "Kolaborasi", "项目成功是团队共同努力的结果。", "Xiàngmù chénggōng shì tuánduì gòngtóng nǔlì de jiéguǒ.", "Sukses proyek adalah hasil kerja keras bersama tim."),
                        Word("w67_8", "计划", "jìhuà", "Rencana / merencanakan", "Manajemen", "我们计划在周五之前完成项目方案。", "Wǒmen jìhuà zài zhōuwǔ zhīqián wánchéng xiàngmù fāng'àn.", "Kami berencana menuntaskan rancangan proyek sebelum Jumat.")
                    ),
                    exercises = bab67Stage2Part1Exercises,
                    exercisesPart1 = bab67Stage2Part1Exercises,
                    exercisesPart2 = bab67Stage2Part2Exercises
                ),
                Lesson(
                    id = "u67_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 67",
                    subtitle = "Kosakata 加班, 加强, 交, dan 排队",
                    grammarNote = "Ritme & tata tertib kerja: 加班 (jiābān - bekerja lembur), 加强 (jiāqiáng - memperkuat), 交 (jiāo - menyerahkan/berteman), 排队 (páiduì - mengantre).",
                    newWords = listOf(
                        Word("w67_9", "加班", "jiābān", "Bekerja lembur", "Kantor", "月底任务很多今晚我得在公司加班。", "Yuèdǐ rènwu hěn duō jīnwǎn wǒ děi zài gōngsī jiābān.", "Akhir bulan tugas banyak, malam ini saya harus lembur."),
                        Word("w67_10", "加强", "jiāqiáng", "Memperkuat", "Manajemen", "各部门需要加强沟通让合作更顺利。", "Gè bùmén xūyào jiāqiáng gōutōng ràng hézuò gèng shùnlì.", "Antardivisi perlu memperkuat komunikasi agar sinergi lancar."),
                        Word("w67_11", "交", "jiāo", "Menyerahkan / berteman", "Tindakan", "请把这周的工作报告交给经理。", "Qǐng bǎ zhèzhōu de gōngzuò bàogào jiāo gěi jīnglǐ.", "Harap serahkan laporan kerja pekan ini kepada manajer."),
                        Word("w67_12", "排队", "páiduì", "Mengantre / berbaris", "Etika", "中午大家在公司食堂整齐地排队。", "Zhōngwǔ dàjiā zài gōngsī shítáng zhěngqí de páiduì.", "Siang hari semua tertib mengantre di kantin kantor.")
                    ),
                    exercises = bab67Stage3Part1Exercises,
                    exercisesPart1 = bab67Stage3Part1Exercises,
                    exercisesPart2 = bab67Stage3Part2Exercises
                ),
                Lesson(
                    id = "u67_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 67",
                    subtitle = "Kosakata 任务, 时间表, 通知, dan 外出",
                    grammarNote = "Penugasan & mobilitas kerja: 任务 (rènwu - tugas/misi), 时间表 (shíjiānbiǎo - jadwal), 通知 (tōngzhī - memberitahu/pengumuman), 外出 (wàichū - pergi keluar/dinas).",
                    newWords = listOf(
                        Word("w67_13", "任务", "rènwu", "Tugas / misi", "Kantor", "我们按时完成了领导交给的任务。", "Wǒmen ànshí wánchéng le lǐngdǎo jiāogěi de rènwu.", "Kami menyelesaikan tugas dari pimpinan tepat waktu."),
                        Word("w67_14", "时间表", "shíjiānbiǎo", "Jadwal", "Manajemen", "请严格按照时间表推进重要项目。", "Qǐng yángé ànzhào shíjiānbiǎo tuījìn zhòngyào xiàngmù.", "Harap jalankan proyek secara disiplin sesuai jadwal."),
                        Word("w67_15", "通知", "tōngzhī", "Memberitahu / pengumuman", "Komunikasi", "秘书已经通知所有同事开会时间。", "Mìshū yǐjīng tōngzhī suǒyǒu tóngshì kāihuì shíjiān.", "Sekretaris sudah memberitahu seluruh rekan jadwal rapat."),
                        Word("w67_16", "外出", "wàichū", "Pergi keluar", "Mobilitas", "经理外出拜访客户下午才回公司。", "Jīnglǐ wàichū bàifǎng kèhù xiàwǔ cái huí gōngsī.", "Manajer sedang dinas luar menemui klien, kembali sore.")
                    ),
                    exercises = bab67Stage4Part1Exercises,
                    exercisesPart1 = bab67Stage4Part1Exercises,
                    exercisesPart2 = bab67Stage4Part2Exercises
                ),
                Lesson(
                    id = "u67_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 67",
                    subtitle = "Kosakata 文件, 项, 约会, dan 支持",
                    grammarNote = "Sinergi dokumen & dukungan tim: 文件 (wénjiàn - dokumen/berkas), 项 (xiàng - satuan proyek/item), 约会 (yuēhuì - janji temu), 支持 (zhīchí - mendukung).",
                    newWords = listOf(
                        Word("w67_17", "文件", "wénjiàn", "Dokumen / berkas", "Dokumen", "这份重要的公司文件必须妥善保存。", "Zhèfèn zhòngyào de gōngsī wénjiàn bìxū tuǒshàn bǎocún.", "Dokumen penting perusahaan ini harus disimpan aman."),
                        Word("w67_18", "项", "xiàng", "Satuan proyek / item", "Satuan", "我们团队成功研发了一项新技术。", "Wǒmen tuánduì chénggōng yánfā le yíxiàng xīn jìshù.", "Tim kami berhasil mengembangkan sebuah teknologi baru."),
                        Word("w67_19", "约会", "yuēhuì", "Janji temu / kencan", "Sosial", "今天晚上下班后我有一个重要约会。", "Jīntiān wǎnshang xiàbān hòu wǒ yǒu yíge zhòngyào yuēhuì.", "Malam ini setelah pulang kerja saya ada janji temu penting."),
                        Word("w67_20", "支持", "zhīchí", "Mendukung", "Kolaborasi", "非常感谢各位同事一直以来的支持。", "Fēicháng gǎnxiè gèwèi tóngshì yìzhí yǐlái de zhīchí.", "Terima kasih atas dukungan rekan-rekan selama ini.")
                    ),
                    exercises = bab67Stage5Part1Exercises,
                    exercisesPart1 = bab67Stage5Part1Exercises,
                    exercisesPart2 = bab67Stage5Part2Exercises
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
                PathNode("u68_n1", "Bagian, Divisi & Cari Data", Color(0xFF7E57C2), NodeIconType.CAP, isCompleted = false, lessonId = "u68_l1"),
                PathNode("u68_n2", "Instansi, Tetapkan & Kapten", Color(0xFF7E57C2), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u68_l2"),
                PathNode("u68_n3", "Bagi, Tanggung Jawab & Kelola", Color(0xFF7E57C2), NodeIconType.CAP, isCompleted = false, lessonId = "u68_l3"),
                PathNode("u68_n4", "Aturan, Siaran & Manual", Color(0xFF7E57C2), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u68_l4"),
                PathNode("u68_n5", "Amanah, Langsung & Tim", Color(0xFF7E57C2), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u68_l5"),
                PathNode("u68_n6", "Kuis Cerita Bab 68", Color(0xFF7E57C2), NodeIconType.BOOK, isCompleted = false, lessonId = "u68_l1"),
                PathNode("u68_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u68_l1"),
                PathNode("u68_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u68_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u68_l1",
                    title = "Fondasi Kosakata Inti Bab 68",
                    subtitle = "Kosakata 部分, 部门, 查看, dan 查找",
                    grammarNote = "Struktur & penelusuran data organisasi: 部分 (bùfen - bagian/porsi), 部门 (bùmén - departemen/divisi), 查看 (chákàn - memeriksa/melihat), 查找 (cházhǎo - mencari data).",
                    newWords = listOf(
                        Word("w68_1", "部分", "bùfen", "Bagian / porsi", "Organisasi", "这份项目报告包括三个主要部分。", "Zhèfèn xiàngmù bàogào bāokuò sānge zhǔyào bùfen.", "Laporan proyek ini mencakup tiga bagian utama."),
                        Word("w68_2", "部门", "bùmén", "Departemen / divisi", "Organisasi", "技术部门和市场部门保持密切合作。", "Jìshù bùmén hé shìchǎng bùmén bǎochí mìqiè hézuò.", "Departemen teknologi dan pemasaran bekerja sama erat."),
                        Word("w68_3", "查看", "chákàn", "Memeriksa / melihat", "Manajemen", "请打开邮箱查看公司的最新通知。", "Qǐng dǎkāi yóuxiāng chákàn gōngsī de zuìxīn tōngzhī.", "Silakan buka email untuk memeriksa pengumuman terbaru."),
                        Word("w68_4", "查找", "cházhǎo", "Mencari data", "Manajemen", "她正在电脑里查找去年的档案资料。", "Tā zhèngzài diànnǎo li cházhǎo qùnián de dàng'àn zīliào.", "Dia sedang mencari arsip tahun lalu di komputer.")
                    ),
                    exercises = bab68Stage1Part1Exercises,
                    exercisesPart1 = bab68Stage1Part1Exercises,
                    exercisesPart2 = bab68Stage1Part2Exercises
                ),
                Lesson(
                    id = "u68_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 68",
                    subtitle = "Kosakata 从此, 单位, 定, dan 队长",
                    grammarNote = "Kelembagaan & kepemimpinan tim: 从此 (cóngcǐ - sejak saat itu), 单位 (dānwèi - instansi/satuan), 定 (dìng - menetapkan/memesan), 队长 (duìzhǎng - ketua tim/kapten).",
                    newWords = listOf(
                        Word("w68_5", "从此", "cóngcǐ", "Sejak saat itu", "Adverbia", "从此两家公司建立了长期合作关系。", "Cóngcǐ liǎngjiā gōngsī jiànlì le chángqī hézuò guānxi.", "Sejak saat itu kedua perusahaan menjalin kemitraan jangka panjang."),
                        Word("w68_6", "单位", "dānwèi", "Instansi / satuan", "Organisasi", "请在表格上填写您的工作单位。", "Qǐng zài biǎogé shang tiánxiě nín de gōngzuò dānwèi.", "Harap tulis nama instansi kerja Anda pada formulir."),
                        Word("w68_7", "定", "dìng", "Menetapkan / memesan", "Manajemen", "开会的时间已经定在明天十点。", "Kāihuì de shíjiān yǐjīng dìng zài míngtiān shídiǎn.", "Waktu rapat sudah ditetapkan besok pukul sepuluh."),
                        Word("w68_8", "队长", "duìzhǎng", "Ketua tim / kapten", "Kepemimpinan", "队长带领全队成员圆满完成了任务。", "Duìzhǎng dàilǐng quánduì chéngyuán yuánmǎn wánchéng le rènwu.", "Ketua tim memimpin seluruh anggota menuntaskan tugas dengan gemilang.")
                    ),
                    exercises = bab68Stage2Part1Exercises,
                    exercisesPart1 = bab68Stage2Part1Exercises,
                    exercisesPart2 = bab68Stage2Part2Exercises
                ),
                Lesson(
                    id = "u68_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 68",
                    subtitle = "Kosakata 分为, 负责, 负责人, dan 管理",
                    grammarNote = "Delegasi wewenang & pengelolaan: 分为 (fēnwéi - dibagi menjadi), 负责 (fùzé - bertanggung jawab: 由...负责), 负责人 (fùzérén - penanggung jawab), 管理 (guǎnlǐ - mengelola).",
                    newWords = listOf(
                        Word("w68_9", "分为", "fēnwéi", "Dibagi menjadi", "Struktur", "这次培训课程分为基础和提高两个阶段。", "Zhècì péixùn kèchéng fēnwéi jīchǔ hé tígāo liǎngge jiēduàn.", "Pelatihan ini dibagi menjadi tahap dasar dan lanjutan."),
                        Word("w68_10", "负责", "fùzé", "Bertanggung jawab", "Kepemimpinan", "这项重要工作由王经理亲自负责。", "Zhèxiàng zhòngyào gōngzuò yóu Wáng jīnglǐ qīnzì fùzé.", "Pekerjaan penting ini ditanggungjawabi langsung oleh Manajer Wang."),
                        Word("w68_11", "负责人", "fùzérén", "Penanggung jawab", "Kepemimpinan", "如果有问题请直接联系项目负责人。", "Rúguǒ yǒu wèntí qǐng zhíjiē liánxì xiàngmù fùzérén.", "Jika ada masalah silakan hubungi langsung penanggung jawab proyek."),
                        Word("w68_12", "管理", "guǎnlǐ", "Mengelola / manajemen", "Manajemen", "他拥有十多年丰富的企业管理经验。", "Tā yōngyǒu shí duōnián fēngfù de qǐyè guǎnlǐ jīngyàn.", "Dia memiliki lebih dari sepuluh tahun pengalaman manajemen.")
                    ),
                    exercises = bab68Stage3Part1Exercises,
                    exercisesPart1 = bab68Stage3Part1Exercises,
                    exercisesPart2 = bab68Stage3Part2Exercises
                ),
                Lesson(
                    id = "u68_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 68",
                    subtitle = "Kosakata 规定, 任何, 收听, dan 说明书",
                    grammarNote = "Aturan & standar operasional: 规定 (guīdìng - peraturan/ketentuan), 任何 (rènhé - apapun), 收听 (shōutīng - mendengarkan siaran), 说明书 (shuōmíngshū - buku petunjuk/manual).",
                    newWords = listOf(
                        Word("w68_13", "规定", "guīdìng", "Peraturan / menetapkan", "Regulasi", "每位员工都必须严格遵守公司规定。", "Měiwèi yuángōng dōu bìxū yángé zūnshǒu gōngsī guīdìng.", "Setiap karyawan wajib mematuhi peraturan perusahaan."),
                        Word("w68_14", "任何", "rènhé", "Apapun / sebarang", "Kata Ganti", "无论遇到任何困难我们都不能放弃。", "Wúlùn yùdào rènhé kùnnan wǒmen dōu bùnéng fàngqì.", "Menghadapi kesulitan apapun kita tidak boleh menyerah."),
                        Word("w68_15", "收听", "shōutīng", "Mendengarkan siaran", "Media", "每天上班路上他都收听新闻广播。", "Měitiān shàngbān lùshang tā dōu shōutīng xīnwén guǎngbō.", "Tiap perjalanan ke kantor dia mendengarkan siaran berita."),
                        Word("w68_16", "说明书", "shuōmíngshū", "Buku petunjuk / manual", "Dokumen", "操作这台机器前请仔细阅读说明书。", "Cāozuò zhètái jīqì qián qǐng zǐxì yuèdú shuōmíngshū.", "Sebelum mengoperasikan mesin harap baca buku petunjuk.")
                    ),
                    exercises = bab68Stage4Part1Exercises,
                    exercisesPart1 = bab68Stage4Part1Exercises,
                    exercisesPart2 = bab68Stage4Part2Exercises
                ),
                Lesson(
                    id = "u68_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 68",
                    subtitle = "Kosakata 责任, 直接, 指, dan 组",
                    grammarNote = "Akuntabilitas & koordinasi tim: 责任 (zérèn - tanggung jawab: 承担责任), 直接 (zhíjiē - langsung/lugas), 指 (zhǐ - menunjuk/merujuk), 组 (zǔ - kelompok/tim).",
                    newWords = listOf(
                        Word("w68_17", "责任", "zérèn", "Tanggung jawab", "Kepemimpinan", "作为领导他敢于承担重要的责任。", "Zuòwéi lǐngdǎo tā gǎnyú chéngdān zhòngyào de zérèn.", "Sebagai pemimpin dia berani memikul tanggung jawab besar."),
                        Word("w68_18", "直接", "zhíjiē", "Langsung / lugas", "Komunikasi", "有问题我们最好直接面对面沟通。", "Yǒu wèntí wǒmen zuìhǎo zhíjiē miànduìmiàn gōutōng.", "Ada masalah sebaiknya kita langsung berkomunikasi tatap muka."),
                        Word("w68_19", "指", "zhǐ", "Menunjuk / merujuk", "Tindakan", "领导指着屏幕上的图表讲解目标。", "Lǐngdǎo zhǐzhe píngmù shang de túbiǎo jiǎngjiě mùbiāo.", "Pimpinan menunjuk grafik di layar menjelaskan target."),
                        Word("w68_20", "组", "zǔ", "Kelompok / tim", "Organisasi", "我们研究组在考核中表现出色。", "Wǒmen yánjiū zǔ zài kǎohé zhōng biǎoxiàn chūsè.", "Kelompok riset kami tampil cemerlang dalam evaluasi.")
                    ),
                    exercises = bab68Stage5Part1Exercises,
                    exercisesPart1 = bab68Stage5Part1Exercises,
                    exercisesPart2 = bab68Stage5Part2Exercises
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
                PathNode("u69_n1", "Proses, Standar & Langkah", Color(0xFFFFB300), NodeIconType.CAP, isCompleted = false, lessonId = "u69_l1"),
                PathNode("u69_n2", "Lewatkan, Segera & Proses", Color(0xFFFFB300), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u69_l2"),
                PathNode("u69_n3", "Penghargaan, Bonus & Hasil", Color(0xFFFFB300), NodeIconType.CAP, isCompleted = false, lessonId = "u69_l3"),
                PathNode("u69_n4", "Contoh, Fasih & Lancar", Color(0xFFFFB300), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u69_l4"),
                PathNode("u69_n5", "Usulkan, Efek & Efektif", Color(0xFFFFB300), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u69_l5"),
                PathNode("u69_n6", "Kuis Cerita Bab 69", Color(0xFFFFB300), NodeIconType.BOOK, isCompleted = false, lessonId = "u69_l1"),
                PathNode("u69_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u69_l1"),
                PathNode("u69_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u69_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u69_l1",
                    title = "Fondasi Kosakata Inti Bab 69",
                    subtitle = "Kosakata 办理, 办事, 标准, dan 步",
                    grammarNote = "Prosedur & standar mutu kerja: 办理 (bànlǐ - mengurus/memproses), 办事 (bànshì - mengurus pekerjaan), 标准 (biāozhǔn - standar/baku), 步 (bù - langkah/tahap).",
                    newWords = listOf(
                        Word("w69_1", "办理", "bànlǐ", "Mengurus / memproses", "Administrasi", "新员工今天去人事部办理入职手续。", "Xīn yuángōng jīntiān qù rénshìbù bànlǐ rùzhí shǒuxù.", "Pegawai baru hari ini mengurus administrasi masuk di HRD."),
                        Word("w69_2", "办事", "bànshì", "Mengurus pekerjaan", "Profesional", "这位同事办事非常细心又有效率。", "Zhèwèi tóngshì bànshì fēicháng xìxīn yòu yǒu xiàolǜ.", "Rekan ini mengurus pekerjaan dengan teliti dan efisien."),
                        Word("w69_3", "标准", "biāozhǔn", "Standar / baku", "Mutu", "我们的产品质量已经达到国际标准。", "Wǒmen de chǎnpǐn zhìliàng yǐjīng dádào guójì biāozhǔn.", "Kualitas produk kami telah mencapai standar internasional."),
                        Word("w69_4", "步", "bù", "Langkah / tahap", "Proses", "确定清晰的目标是迈向成功的第一步。", "Quèdìng qīngxī de mùbiāo shì màixiàng chénggōng de dì-yī bù.", "Menetapkan target jelas adalah langkah pertama menuju sukses.")
                    ),
                    exercises = bab69Stage1Part1Exercises,
                    exercisesPart1 = bab69Stage1Part1Exercises,
                    exercisesPart2 = bab69Stage1Part2Exercises
                ),
                Lesson(
                    id = "u69_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 69",
                    subtitle = "Kosakata 错过, 赶紧, 果汁, dan 过程",
                    grammarNote = "Ketepatan waktu & proses kerja: 错过 (cuòguò - melewatkan/ketinggalan), 赶紧 (gǎnjǐn - segera/cepat-cepat), 果汁 (guǒzhī - jus buah), 过程 (guòchéng - proses).",
                    newWords = listOf(
                        Word("w69_5", "错过", "cuòguò", "Melewatkan / ketinggalan", "Waktu", "这次难得的培训机会我们千万别错过。", "Zhècì nándé de péixùn jīhuì wǒmen qiānwàn bié cuòguò.", "Kesempatan pelatihan langka ini jangan sampai kita lewatkan."),
                        Word("w69_6", "赶紧", "gǎnjǐn", "Segera / cepat-cepat", "Adverbia", "会议马上开始我们赶紧进会议室吧。", "Huìyì mǎshàng kāishǐ wǒmen gǎnjǐn jìn huìyìshì ba.", "Rapat segera dimulai, mari cepat-cepat masuk ruang konferensi."),
                        Word("w69_7", "果汁", "guǒzhī", "Jus buah", "Minuman", "茶歇时公司准备了热茶和新鲜果汁。", "Cháxiē shí gōngsī zhǔnbèi le rèchá hé xīnxiān guǒzhī.", "Saat jeda rapat kantor menyediakan teh hangat dan jus segar."),
                        Word("w69_8", "过程", "guòchéng", "Proses", "Proyek", "在完成项目的过程中我们收获很多。", "Zài wánchéng xiàngmù de guòchéng zhōng wǒmen shōuhuò hěnduō.", "Dalam proses menyelesaikan proyek kita belajar banyak hal.")
                    ),
                    exercises = bab69Stage2Part1Exercises,
                    exercisesPart1 = bab69Stage2Part1Exercises,
                    exercisesPart2 = bab69Stage2Part2Exercises
                ),
                Lesson(
                    id = "u69_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 69",
                    subtitle = "Kosakata 获奖, 奖, 奖金, dan 结果",
                    grammarNote = "Apresiasi & evaluasi capaian: 获奖 (huòjiǎng - meraih penghargaan), 奖 (jiǎng - penghargaan/hadiah), 奖金 (jiǎngjīn - bonus/hadiah uang), 结果 (jiéguǒ - hasil/akibatnya).",
                    newWords = listOf(
                        Word("w69_9", "获奖", "huòjiǎng", "Meraih penghargaan", "Prestasi", "我们团队的创新设计作品成功获奖了。", "Wǒmen tuánduì de chuàngxīn shèjì zuòpǐn chénggōng huòjiǎng le.", "Karya desain inovatif tim kami berhasil meraih penghargaan."),
                        Word("w69_10", "奖", "jiǎng", "Penghargaan / hadiah", "Prestasi", "在公司年会上她获得了优秀员工奖。", "Zài gōngsī niánhuì shang tā huòdé le yōuxiù yuángōng jiǎng.", "Pada rapat tahunan dia meraih penghargaan karyawan terbaik."),
                        Word("w69_11", "奖金", "jiǎngjīn", "Bonus / hadiah uang", "Kompensasi", "因为今年业绩出色他拿到了丰厚奖金。", "Yīnwèi jīnnián yèjì chūsè tā nádào le fēnghòu jiǎngjīn.", "Karena kinerja tahun ini cemerlang dia menerima bonus besar."),
                        Word("w69_12", "结果", "jiéguǒ", "Hasil / akibatnya", "Evaluasi", "本季度绩效评估的结果让全队非常满意。", "Běnjìdù jìxiào pínggū de jiéguǒ ràng quánduì fēicháng mǎnyì.", "Hasil evaluasi kinerja kuartal ini membuat tim sangat puas.")
                    ),
                    exercises = bab69Stage3Part1Exercises,
                    exercisesPart1 = bab69Stage3Part1Exercises,
                    exercisesPart2 = bab69Stage3Part2Exercises
                ),
                Lesson(
                    id = "u69_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 69",
                    subtitle = "Kosakata 举, 流利, 普通话, dan 顺利",
                    grammarNote = "Kefasihan komunikasi & kelancaran kerja: 举 (jǔ - mengangkat/memberi contoh: 举例子), 流利 (liúlì - fasih/lancar), 普通话 (pǔtōnghuà - Mandarin standar), 顺利 (shùnlì - lancar/sukses).",
                    newWords = listOf(
                        Word("w69_13", "举", "jǔ", "Mengangkat / beri contoh", "Komunikasi", "您能举一个具体的例子说明一下吗？", "Nín néng jǔ yíge jùtǐ de lìzi shuōmíng yíxià ma?", "Bisakah Anda memberi sebuah contoh konkret agar lebih jelas?"),
                        Word("w69_14", "流利", "liúlì", "Fasih / lancar", "Bahasa", "她能说一口非常流利的汉语和英语。", "Tā néng shuō yìkǒu fēicháng liúlì de Hànyǔ hé Yīngyǔ.", "Dia mampu berbicara bahasa Mandarin dan Inggris dengan fasih."),
                        Word("w69_15", "普通话", "pǔtōnghuà", "Bahasa Mandarin standar", "Bahasa", "这位主持人的普通话发音非常标准。", "Zhèwèi zhǔchírén de pǔtōnghuà fāyīn fēicháng biāozhǔn.", "Pelafalan bahasa Mandarin standar pembawa acara ini sangat baku."),
                        Word("w69_16", "顺利", "shùnlì", "Lancar / sukses", "Evaluasi", "祝你今后工作顺利事业步步高升。", "Zhù nǐ jīnhòu gōngzuò shùnlì shìyè bùbùgāoshēng.", "Semoga pekerjaanmu ke depan lancar dan kariermu kian menanjak.")
                    ),
                    exercises = bab69Stage4Part1Exercises,
                    exercisesPart1 = bab69Stage4Part1Exercises,
                    exercisesPart2 = bab69Stage4Part2Exercises
                ),
                Lesson(
                    id = "u69_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 69",
                    subtitle = "Kosakata 抬头, 提出, 效果, dan 有效",
                    grammarNote = "Inisiatif & efektivitas operasional: 抬头 (táitóu - mengangkat kepala), 提出 (tíchū - mengajukan/mengusulkan), 效果 (xiàoguǒ - efek/hasil), 有效 (yǒuxiào - efektif/berlaku).",
                    newWords = listOf(
                        Word("w69_17", "抬头", "táitóu", "Mengangkat kepala", "Tindakan", "听见敲门声他抬头往门口看了一眼。", "Tīngjiàn qiāoménshēng tā táitóu wǎng ménkǒu kàn le yìyǎn.", "Mendengar ketukan pintu dia mengangkat kepala melihat ke pintu."),
                        Word("w69_18", "提出", "tíchū", "Mengajukan / mengusulkan", "Inisiatif", "今天会上她提出了许多宝贵的建议。", "Jīntiān huìshàng tā tíchū le xǔduō bǎoguì de jiànyì.", "Dalam rapat hari ini dia mengajukan banyak saran berharga."),
                        Word("w69_19", "效果", "xiàoguǒ", "Efek / hasil", "Evaluasi", "这种实践培训方法的效果非常明显。", "Zhèzhǒng shíjiàn péixùn fāngfǎ de xiàoguǒ fēicháng míngxiǎn.", "Efek metode pelatihan praktis ini sangat nyata."),
                        Word("w69_20", "有效", "yǒuxiào", "Efektif / berlaku", "Evaluasi", "我们必须采取有效措施降低成本。", "Wǒmen bìxū cǎiqǔ yǒuxiào cuòshī jiàngdī chéngběn.", "Kita harus mengambil langkah efektif untuk menekan biaya.")
                    ),
                    exercises = bab69Stage5Part1Exercises,
                    exercisesPart1 = bab69Stage5Part1Exercises,
                    exercisesPart2 = bab69Stage5Part2Exercises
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
                PathNode("u70_n1", "Koki, Bus, Menyentuh & Penyanyi", Color(0xFFEC407A), NodeIconType.CAP, isCompleted = false, lessonId = "u70_l1"),
                PathNode("u70_n2", "Pekerja, Pelanggan & Pers", Color(0xFFEC407A), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u70_l2"),
                PathNode("u70_n3", "Pelatih, Guru, Polisi & Kelas", Color(0xFFEC407A), NodeIconType.CAP, isCompleted = false, lessonId = "u70_l3"),
                PathNode("u70_n4", "Pengacara, Hidup, Staf & Kantin", Color(0xFFEC407A), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u70_l4"),
                PathNode("u70_n5", "Kedutaan, Aktor & Layak", Color(0xFFEC407A), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u70_l5"),
                PathNode("u70_n6", "Kuis Cerita Bab 70", Color(0xFFEC407A), NodeIconType.BOOK, isCompleted = false, lessonId = "u70_l1"),
                PathNode("u70_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u70_l1"),
                PathNode("u70_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u70_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u70_l1",
                    title = "Fondasi Kosakata Inti Bab 70",
                    subtitle = "Kosakata 厨师, 大巴, 感人, dan 歌手",
                    grammarNote = "Profesi kuliner, transportasi & seni: 厨师 (chúshī - koki), 大巴 (dàbā - bus besar), 感人 (gǎnrén - menyentuh hati), 歌手 (gēshǒu - penyanyi).",
                    newWords = listOf(
                        Word("w70_1", "厨师", "chúshī", "Koki / juru masak", "Profesi", "这家餐厅的厨师做的菜非常美味。", "Zhèjiā cāntīng de chúshī zuò de cài fēicháng měiwèi.", "Koki restoran ini memasak hidangan yang sangat lezat."),
                        Word("w70_2", "大巴", "dàbā", "Bus besar", "Transportasi", "我们一起坐公司大巴去培训基地。", "Wǒmen yìqǐ zuò gōngsī dàbā qù péixùn jīdì.", "Kami bersama naik bus besar kantor menuju lokasi pelatihan."),
                        Word("w70_3", "感人", "gǎnrén", "Menyentuh hati", "Emosi", "那位乡村老师的故事十分感人。", "Nàwèi xiāngcūn lǎoshī de gùshi shífēn gǎnrén.", "Kisah pengabdian guru desa itu sangat menyentuh hati."),
                        Word("w70_4", "歌手", "gēshǒu", "Penyanyi", "Profesi", "这位年轻歌手在舞台上演唱新歌。", "Zhèwèi niánqīng gēshǒu zài wǔtái shang yǎnchàng xīngē.", "Penyanyi muda ini membawakan lagu baru di atas panggung.")
                    ),
                    exercises = bab70Stage1Part1Exercises,
                    exercisesPart1 = bab70Stage1Part1Exercises,
                    exercisesPart2 = bab70Stage1Part2Exercises
                ),
                Lesson(
                    id = "u70_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 70",
                    subtitle = "Kosakata 工人, 顾客, 会员, dan 记者",
                    grammarNote = "Sektor industri, pelanggan & media: 工人 (gōngrén - pekerja), 顾客 (gùkè - pelanggan: 满足顾客需求), 会员 (huìyuán - anggota/member), 记者 (jìzhě - wartawan).",
                    newWords = listOf(
                        Word("w70_5", "工人", "gōngrén", "Pekerja / buruh", "Profesi", "建筑工人们正在辛勤建设这座新桥。", "Jiànzhù gōngrénmen zhèngzài xīnqín jiànshè zhèzuò xīnqiáo.", "Para pekerja konstruksi giat membangun jembatan baru."),
                        Word("w70_6", "顾客", "gùkè", "Pelanggan", "Layanan", "这家商店总是热情地为顾客服务。", "Zhèjiā shāngdiàn zǒngshì rèqíng de wèi gùkè fúwù.", "Toko ini selalu ramah melayani setiap pelanggan."),
                        Word("w70_7", "会员", "huìyuán", "Anggota / member", "Layanan", "成为这家书店的会员可以享受优惠。", "Chéngwéi zhèjiā shūdiàn de huìyuán kěyǐ xiǎngshòu yōuhuì.", "Menjadi anggota toko buku ini menikmati potongan harga."),
                        Word("w70_8", "记者", "jìzhě", "Wartawan / reporter", "Profesi", "一位电视台记者正在采访获奖选手。", "Yíwèi diànshìtái jìzhě zhèngzài cǎifǎng huòjiǎng xuǎnshǒu.", "Seorang wartawan TV sedang mewawancarai pemenang lomba.")
                    ),
                    exercises = bab70Stage2Part1Exercises,
                    exercisesPart1 = bab70Stage2Part1Exercises,
                    exercisesPart2 = bab70Stage2Part2Exercises
                ),
                Lesson(
                    id = "u70_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 70",
                    subtitle = "Kosakata 教练, 教师, 警察, dan 课程",
                    grammarNote = "Pendidikan, olahraga & layanan keamanan: 教练 (jiàoliàn - pelatih), 教师 (jiàoshī - guru/pendidik), 警察 (jǐngchá - polisi), 课程 (kèchéng - kurikulum/mata kuliah).",
                    newWords = listOf(
                        Word("w70_9", "教练", "jiàoliàn", "Pelatih", "Profesi", "足球教练每天下午指导队员训练。", "Zúqiú jiàoliàn měitiān xiàwǔ zhǐdǎo duìyuán xùnliàn.", "Pelatih sepak bola tiap sore membimbing pemain berlatih."),
                        Word("w70_10", "教师", "jiàoshī", "Guru / pendidik", "Profesi", "每年九月十日是中国的教师节。", "Měinián jiǔyuè shírì shì Zhōngguó de Jiàoshījié.", "Setiap 10 September adalah Hari Guru di Tiongkok."),
                        Word("w70_11", "警察", "jǐngchá", "Polisi", "Profesi", "交通警察在路口指挥车辆有序通行。", "Jiāotōng jǐngchá zài lùkǒu zhǐhuī chēliàng yǒuxù tōngxíng.", "Polisi lalu lintas mengatur kendaraan melintas tertib."),
                        Word("w70_12", "课程", "kèchéng", "Kurikulum / mata kuliah", "Pendidikan", "这学期大学开设了许多文化课程。", "Zhèxuéqī dàxué kāishè le xǔduō wénhuà kèchéng.", "Semester ini kampus membuka banyak mata kuliah budaya.")
                    ),
                    exercises = bab70Stage3Part1Exercises,
                    exercisesPart1 = bab70Stage3Part1Exercises,
                    exercisesPart2 = bab70Stage3Part2Exercises
                ),
                Lesson(
                    id = "u70_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 70",
                    subtitle = "Kosakata 律师, 人生, 人员, dan 食堂",
                    grammarNote = "Hukum, staf & fasilitas kerja: 律师 (lǜshī - pengacara), 人生 (rénshēng - kehidupan manusia), 人员 (rényuán - personel/staf), 食堂 (shítáng - kantin/ruang makan).",
                    newWords = listOf(
                        Word("w70_13", "律师", "lǜshī", "Pengacara", "Profesi", "签商业合同前最好先咨询专业律师。", "Qiān shāngyè hétong qián zuìhǎo xiān zīxún zhuānyè lǜshī.", "Sebelum menandatangani kontrak bisnis sebaiknya konsultasi pengacara."),
                        Word("w70_14", "人生", "rénshēng", "Kehidupan manusia", "Wawasan", "每次挑战都是人生旅途宝贵的财富。", "Měicì tiǎozhàn dōu shì rénshēng lǚtú bǎoguì de cáifù.", "Setiap tantangan adalah harta berharga dalam perjalanan hidup."),
                        Word("w70_15", "人员", "rényuán", "Personel / staf", "Profesi", "机场工作人员热情帮助旅客办理托运。", "Jīchǎng gōngzuò rényuán rèqíng bāngzhù lǚkè bànlǐ tuōyùn.", "Staf bandara ramah membantu penumpang mengurus bagasi."),
                        Word("w70_16", "食堂", "shítáng", "Kantin / ruang makan", "Fasilitas", "学校食堂的饭菜既卫生又便宜。", "Xuéxiào shítáng de fàncài jì wèishēng yòu piányi.", "Makanan kantin sekolah bersih sekaligus terjangkau.")
                    ),
                    exercises = bab70Stage4Part1Exercises,
                    exercisesPart1 = bab70Stage4Part1Exercises,
                    exercisesPart2 = bab70Stage4Part2Exercises
                ),
                Lesson(
                    id = "u70_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 70",
                    subtitle = "Kosakata 使馆, 演员, 用来, dan 值得",
                    grammarNote = "Diplomasi, panggung seni & nilai guna: 使馆 (shǐguǎn - kedutaan besar), 演员 (yǎnyuán - aktor/pemeran), 用来 (yònglái - digunakan untuk), 值得 (zhídé - layak/pantas).",
                    newWords = listOf(
                        Word("w70_17", "使馆", "shǐguǎn", "Kedutaan besar", "Institusi", "明天上午他要去使馆办理留学签证。", "Míngtiān shàngwǔ tā yào qù shǐguǎn bànlǐ liúxué qiānzhèng.", "Besok pagi dia ke kedutaan mengurus visa studi."),
                        Word("w70_18", "演员", "yǎnyuán", "Aktor / pemeran", "Profesi", "这部话剧的主角演员表演十分精彩。", "Zhèbù huàjù de zhǔjué yǎnyuán biǎoyǎn shífēn jīngcǎi.", "Aktor utama drama panggung ini tampil sangat memukau."),
                        Word("w70_19", "用来", "yònglái", "Digunakan untuk", "Fungsi", "这个笔记本用来记录每天学的生词。", "Zhège bǐjìběn yònglái jìlù měitiān xué de shēngcí.", "Buku catatan ini digunakan untuk mencatat kosakata harian."),
                        Word("w70_20", "值得", "zhídé", "Layak / pantas", "Evaluasi", "这些敬业员工的精神非常值得学习。", "Zhèxiē jìngyè yuángōng de jīngshén fēicháng zhídé xuéxí.", "Semangat dedikasi para pekerja ini sangat layak diteladani.")
                    ),
                    exercises = bab70Stage5Part1Exercises,
                    exercisesPart1 = bab70Stage5Part1Exercises,
                    exercisesPart2 = bab70Stage5Part2Exercises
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
                PathNode("u71_n1", "Diskon, Murah & Biaya", Color(0xFF26C6DA), NodeIconType.CAP, isCompleted = false, lessonId = "u71_l1"),
                PathNode("u71_n2", "Bayar, Segera & Beli", Color(0xFF26C6DA), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u71_l2"),
                PathNode("u71_n3", "Belanja, Barang & Kasir", Color(0xFF26C6DA), NodeIconType.CAP, isCompleted = false, lessonId = "u71_l3"),
                PathNode("u71_n4", "Kurir, Receh, Gratis & Produk", Color(0xFF26C6DA), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u71_l4"),
                PathNode("u71_n5", "Sedikit, Tarif, Tunai & Nilai", Color(0xFF26C6DA), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u71_l5"),
                PathNode("u71_n6", "Kuis Cerita Bab 71", Color(0xFF26C6DA), NodeIconType.BOOK, isCompleted = false, lessonId = "u71_l1"),
                PathNode("u71_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u71_l1"),
                PathNode("u71_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u71_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u71_l1",
                    title = "Fondasi Kosakata Inti Bab 71",
                    subtitle = "Kosakata 打折, 低价, 费, dan 费用",
                    grammarNote = "Promosi & pengeluaran konsumen: 打折 (dǎzhé - memberi diskon), 低价 (dījià - harga rendah), 费 (fèi - biaya/menghabiskan), 费用 (fèiyong - biaya/pengeluaran).",
                    newWords = listOf(
                        Word("w71_1", "打折", "dǎzhé", "Memberi diskon", "Belanja", "这个周末商场里很多衣服都在打折。", "Zhège zhōumò shāngchǎng li hěnduō yīfu dōu zài dǎzhé.", "Akhir pekan ini banyak pakaian di mal sedang diskon."),
                        Word("w71_2", "低价", "dījià", "Harga murah / rendah", "Harga", "超市搞活动以低价出售新鲜水果。", "Chāoshì gǎo huódòng yǐ dījià chūshòu xīnxiān shuǐguǒ.", "Supermarket mengadakan promo buah segar harga rendah."),
                        Word("w71_3", "费", "fèi", "Biaya / menghabiskan", "Keuangan", "修理这台旧电脑非常费时间和精力。", "Xiūlǐ zhètái jiù diànnǎo fēicháng fèi shíjiān hé jīnglì.", "Memperbaiki komputer lama sangat menghabiskan waktu dan tenaga."),
                        Word("w71_4", "费用", "fèiyong", "Biaya / pengeluaran", "Keuangan", "这次出差的交通和住宿费用公司报销。", "Zhècì chūchāi de jiāotōng hé zhùsù fèiyong gōngsī bàoxiāo.", "Biaya transportasi dan hotel dinas ditanggung perusahaan.")
                    ),
                    exercises = bab71Stage1Part1Exercises,
                    exercisesPart1 = bab71Stage1Part1Exercises,
                    exercisesPart2 = bab71Stage1Part2Exercises
                ),
                Lesson(
                    id = "u71_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 71",
                    subtitle = "Kosakata 付, 赶快, 高价, dan 购买",
                    grammarNote = "Pembayaran & pembelian: 付 (fù - membayar), 赶快 (gǎnkuài - cepat-cepat/segera), 高价 (gāojià - harga tinggi), 购买 (gòumǎi - membeli).",
                    newWords = listOf(
                        Word("w71_5", "付", "fù", "Membayar", "Transaksi", "我已经用手机付过晚饭的钱了。", "Wǒ yǐjīng yòng shǒujī fù guo wǎnfàn de qián le.", "Saya sudah membayar makan malam lewat ponsel."),
                        Word("w71_6", "赶快", "gǎnkuài", "Cepat-cepat / segera", "Adverbia", "商场快关门了我们赶快去付钱吧。", "Shāngchǎng kuài guānmén le wǒmen gǎnkuài qù fù qián ba.", "Mal segera tutup, mari cepat-cepat membayar ke kasir."),
                        Word("w71_7", "高价", "gāojià", "Harga tinggi", "Harga", "收藏家以高价买下了那幅珍贵古画。", "Shōucángjiā yǐ gāojià mǎixià le nàfú zhēnguì gǔhuà.", "Kolektor membeli lukisan kuno langka dengan harga tinggi."),
                        Word("w71_8", "购买", "gòumǎi", "Membeli", "Belanja", "越来越多的人习惯在网上购买物品。", "Yuèláiyuè duō de rén xíguàn zài wǎngshang gòumǎi wùpǐn.", "Semakin banyak orang terbiasa membeli barang secara daring.")
                    ),
                    exercises = bab71Stage2Part1Exercises,
                    exercisesPart1 = bab71Stage2Part1Exercises,
                    exercisesPart2 = bab71Stage2Part2Exercises
                ),
                Lesson(
                    id = "u71_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 71",
                    subtitle = "Kosakata 购物, 货, 价格, dan 结账",
                    grammarNote = "Aktivitas belanja & kasir: 购物 (gòuwù - berbelanja), 货 (huò - barang/komoditas), 价格 (jiàgé - harga), 结账 (jiézhàng - membayar tagihan/kasir).",
                    newWords = listOf(
                        Word("w71_9", "购物", "gòuwù", "Berbelanja", "Belanja", "那座新开业的购物中心环境舒适。", "Nàzuò xīn kāiyè de gòuwù zhōngxīn huánjìng shūshì.", "Pusat perbelanjaan baru itu suasananya sangat nyaman."),
                        Word("w71_10", "货", "huò", "Barang / komoditas", "Niaga", "你在网上订购的货今天中午发出。", "Nǐ zài wǎngshang dìnggòu de huò jīntiān zhōngwǔ fāchū.", "Barang yang kamu pesan online dikirim siang ini."),
                        Word("w71_11", "价格", "jiàgé", "Harga", "Harga", "这家店的商品价格合理质量有保证。", "Zhèjiā diàn de shāngpǐn jiàgé hélǐ zhìliàng yǒu bǎozhèng.", "Harga produk toko ini terjangkau dan mutunya terjamin."),
                        Word("w71_12", "结账", "jiézhàng", "Membayar tagihan / kasir", "Transaksi", "服务员我们吃完了请帮忙结账。", "Fúwùyuán wǒmen chī wán le qǐng bāngmáng jiézhàng.", "Pelayan, kami sudah selesai makan, tolong bantu bayar tagihan.")
                    ),
                    exercises = bab71Stage3Part1Exercises,
                    exercisesPart1 = bab71Stage3Part1Exercises,
                    exercisesPart2 = bab71Stage3Part2Exercises
                ),
                Lesson(
                    id = "u71_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 71",
                    subtitle = "Kosakata 快递, 零钱, 免费, dan 商品",
                    grammarNote = "Pengiriman & komoditas: 快递 (kuàidì - pengiriman ekspres), 零钱 (língqián - uang receh/kembalian), 免费 (miǎnfèi - gratis), 商品 (shāngpǐn - produk/barang dagangan).",
                    newWords = listOf(
                        Word("w71_13", "快递", "kuàidì", "Pengiriman ekspres", "Logistik", "昨天买的书今天早上就收到快递了。", "Zuótiān mǎi de shū jīntiān zǎoshang jiù shōudào kuàidì le.", "Buku yang dibeli kemarin sudah tiba lewat kurir pagi ini."),
                        Word("w71_14", "零钱", "língqián", "Uang receh / kembalian", "Keuangan", "收银员找给顾客十元零钱。", "Shōuyínyuán zhǎo gěi gùkè shí yuán língqián.", "Kasir mengembalikan uang receh sepuluh yuan kepada pelanggan."),
                        Word("w71_15", "免费", "miǎnfèi", "Gratis", "Layanan", "城市博物馆周末对公众免费开放。", "Chéngshì bówùguǎn zhōumò duì gōngzhòng miǎnfèi kāifàng.", "Museum kota akhir pekan dibuka gratis untuk umum."),
                        Word("w71_16", "商品", "shāngpǐn", "Produk / komoditas", "Niaga", "这家超市的商品种类齐全摆放整齐。", "Zhèjiā chāoshì de shāngpǐn zhǒnglèi qíquán bǎifàng zhěngqí.", "Produk supermarket ini lengkap dan tertata rapi.")
                    ),
                    exercises = bab71Stage4Part1Exercises,
                    exercisesPart1 = bab71Stage4Part1Exercises,
                    exercisesPart2 = bab71Stage4Part2Exercises
                ),
                Lesson(
                    id = "u71_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 71",
                    subtitle = "Kosakata 少量, 收费, 现金, dan 重视",
                    grammarNote = "Tarif, pembayaran tunai & mutu layanan: 少量 (shǎoliàng - jumlah sedikit), 收费 (shōufèi - memungut biaya), 现金 (xiànjīn - uang tunai), 重视 (zhòngshì - mementingkan/menghargai).",
                    newWords = listOf(
                        Word("w71_17", "少量", "shǎoliàng", "Jumlah sedikit", "Kuantitas", "这本纪念版图书店里只剩少量库存。", "Zhèběn jìniànbǎn túshū diànlǐ zhǐ shèng shǎoliàng kùcún.", "Buku edisi terbatas ini tinggal sedikit stok di toko."),
                        Word("w71_18", "收费", "shōufèi", "Memungut biaya", "Transaksi", "这个商场停车场的收费标准十分透明。", "Zhège shāngchǎng tíngchēchǎng de shōufèi biāozhǔn shífēn tòumíng.", "Standar tarif parkir mal ini sangat transparan."),
                        Word("w71_19", "现金", "xiànjīn", "Uang tunai", "Keuangan", "外出旅游时最好还是带上少量现金。", "Wàichū lǚyóu shí zuìhǎo háishì dàishàng shǎoliàng xiànjīn.", "Saat bepergian sebaiknya tetap membawa sedikit uang tunai."),
                        Word("w71_20", "重视", "zhòngshì", "Mementingkan / menghargai", "Sikap", "公司非常重视每位顾客的购物体验。", "Gōngsī fēicháng zhòngshì měiwèi gùkè de gòuwù tǐyàn.", "Perusahaan sangat mementingkan pengalaman belanja pelanggan.")
                    ),
                    exercises = bab71Stage5Part1Exercises,
                    exercisesPart1 = bab71Stage5Part1Exercises,
                    exercisesPart2 = bab71Stage5Part2Exercises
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
                PathNode("u72_n1", "Cabang, Transit & Akses", Color(0xFF66BB6A), NodeIconType.CAP, isCompleted = false, lessonId = "u72_l1"),
                PathNode("u72_n2", "Percepat, Harga & Proses", Color(0xFF66BB6A), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u72_l2"),
                PathNode("u72_n3", "Cemerlang, Contoh & Hemat", Color(0xFF66BB6A), NodeIconType.CAP, isCompleted = false, lessonId = "u72_l3"),
                PathNode("u72_n4", "Uang Saku, Raih & Scan QR", Color(0xFF66BB6A), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u72_l4"),
                PathNode("u72_n5", "Hidup, SPP, Menarik & Akurat", Color(0xFF66BB6A), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u72_l5"),
                PathNode("u72_n6", "Kuis Cerita Bab 72", Color(0xFF66BB6A), NodeIconType.BOOK, isCompleted = false, lessonId = "u72_l1"),
                PathNode("u72_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u72_l1"),
                PathNode("u72_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u72_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u72_l1",
                    title = "Fondasi Kosakata Inti Bab 72",
                    subtitle = "Kosakata 各地, 故意, 换乘, dan 获取",
                    grammarNote = "Jaringan layanan & akses informasi: 各地 (gèdì - berbagai tempat), 故意 (gùyì - sengaja), 换乘 (huànchéng - transit/pindah kendaraan), 获取 (huòqǔ - memperoleh).",
                    newWords = listOf(
                        Word("w72_1", "各地", "gèdì", "Berbagai tempat", "Geografi", "这家银行在全国各地都设有分行。", "Zhèjiā yínháng zài quánguó gèdì dōu shèyǒu fēnháng.", "Bank ini memiliki cabang di berbagai tempat seluruh negeri."),
                        Word("w72_2", "故意", "gùyì", "Sengaja", "Adverbia", "真对不起我绝对不是故意迟到的。", "Zhēn duìbuqǐ wǒ juéduì búshì gùyì chídào de.", "Maaf, saya sama sekali tidak sengaja terlambat."),
                        Word("w72_3", "换乘", "huànchéng", "Transit / pindah kendaraan", "Transportasi", "去银行分行请在前面车站换乘二号线。", "Qù yínháng fēnháng qǐng zài qiánmiàn chēzhàn huànchéng èrhàoxiàn.", "Ke cabang bank harap transit jalur dua di stasiun depan."),
                        Word("w72_4", "获取", "huòqǔ", "Memperoleh / mendapatkan", "Akses", "我们可以通过银行官网获取最新信息。", "Wǒmen kěyǐ tōngguò yínháng guānwǎng huòqǔ zuìxīn xìnxī.", "Kita dapat memperoleh info terbaru lewat situs resmi bank.")
                    ),
                    exercises = bab72Stage1Part1Exercises,
                    exercisesPart1 = bab72Stage1Part1Exercises,
                    exercisesPart2 = bab72Stage1Part2Exercises
                ),
                Lesson(
                    id = "u72_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 72",
                    subtitle = "Kosakata 加快, 价钱, 进入, dan 进行",
                    grammarNote = "Proses perbankan & transaksi: 加快 (jiākuài - mempercepat), 价钱 (jiàqián - harga), 进入 (jìnrù - memasuki), 进行 (jìnxíng - melaksanakan/berlangsung).",
                    newWords = listOf(
                        Word("w72_5", "加快", "jiākuài", "Mempercepat", "Efisiensi", "银行加快了企业贷款的审批速度。", "Yínháng jiākuài le qǐyè dàikuǎn de shěnpī sùdù.", "Bank mempercepat proses persetujuan pinjaman usaha."),
                        Word("w72_6", "价钱", "jiàqián", "Harga", "Keuangan", "这家店衣服的价钱很公道款式也好。", "Zhèjiā diàn yīfu de jiàqián hěn gōngdao kuǎnshì yě hǎo.", "Harga pakaian toko ini wajar dan modelnya bagus."),
                        Word("w72_7", "进入", "jìnrù", "Memasuki / masuk", "Prosedur", "进入银行大厅后请先在机器上取号。", "Jìnrù yínháng dàtīng hòu qǐng xiān zài jīqì shang qǔhào.", "Setelah masuk lobi bank harap ambil nomor antrean dulu."),
                        Word("w72_8", "进行", "jìnxíng", "Melaksanakan / berlangsung", "Proses", "年度预算讨论会议正在顺利进行中。", "Niándù yùsuàn tǎolùn huìyì zhèngzài shùnlì jìnxíng zhōng.", "Rapat pembahasan anggaran tahunan sedang berlangsung lancar.")
                    ),
                    exercises = bab72Stage2Part1Exercises,
                    exercisesPart1 = bab72Stage2Part1Exercises,
                    exercisesPart2 = bab72Stage2Part2Exercises
                ),
                Lesson(
                    id = "u72_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 72",
                    subtitle = "Kosakata 精彩, 举例, 浪费, dan 浪漫",
                    grammarNote = "Literasi finansial & kebiasaan hemat: 精彩 (jīngcǎi - memukau), 举例 (jǔlì - memberi contoh), 浪费 (làngfèi - memboroskan), 浪漫 (làngmàn - romantis).",
                    newWords = listOf(
                        Word("w72_9", "精彩", "jīngcǎi", "Memukau / cemerlang", "Evaluasi", "今天的理财讲座讲得非常精彩实用。", "Jīntiān de lǐcái jiǎngzuò jiǎngde fēicháng jīngcǎi shíyòng.", "Seminar pengelolaan keuangan hari ini sangat memukau."),
                        Word("w72_10", "举例", "jǔlì", "Memberi contoh", "Edukasi", "老师举例说明如何制定每月预算。", "Lǎoshī jǔlì shuōmíng rúhé zhìdìng měiyuè yùsuàn.", "Guru memberi contoh cara menyusun anggaran bulanan."),
                        Word("w72_11", "浪费", "làngfèi", "Memboroskan", "Anggaran", "我们要养成节约习惯不要浪费粮食。", "Wǒmen yào yǎngchéng jiéyuē xíguàn búyào làngfèi liángshi.", "Kita harus biasakan berhemat, jangan memboroskan makanan."),
                        Word("w72_12", "浪漫", "làngmàn", "Romantis", "Nuansa", "海边傍晚的夕阳风景显得十分浪漫。", "Hǎibiān bàngwǎn de xīyáng fēngjǐng xiǎnde shífēn làngmàn.", "Pemandangan senja di tepi laut tampak sangat romantis.")
                    ),
                    exercises = bab72Stage3Part1Exercises,
                    exercisesPart1 = bab72Stage3Part1Exercises,
                    exercisesPart2 = bab72Stage3Part2Exercises
                ),
                Lesson(
                    id = "u72_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 72",
                    subtitle = "Kosakata 零花钱, 取得, 散步, dan 扫码",
                    grammarNote = "Tabungan harian & transaksi digital: 零花钱 (línghuāqián - uang saku), 取得 (qǔdé - meraih), 散步 (sànbù - berjalan santai), 扫码 (sǎomǎ - memindai kode QR).",
                    newWords = listOf(
                        Word("w72_13", "零花钱", "línghuāqián", "Uang saku", "Keuangan", "弟弟每周都把部分零花钱存起来。", "Dìdi měizhōu dōu bǎ bùfen línghuāqián cún qǐlái.", "Adik tiap minggu menabung sebagian uang sakunya."),
                        Word("w72_14", "取得", "qǔdé", "Meraih / memperoleh", "Capaian", "经过一年努力她在专业上取得了进步。", "Jīngguò yìnián nǔlì tā zài zhuānyè shang qǔdé le jìnbù.", "Berkat usaha setahun dia meraih kemajuan besar."),
                        Word("w72_15", "散步", "sànbù", "Berjalan-jalan santai", "Gaya Hidup", "晚饭后爷爷奶奶常常去公园散步。", "Wǎnfàn hòu yéye nǎinai chángcháng qù gōngyuán sànbù.", "Usai makan malam kakek nenek sering berjalan santai di taman."),
                        Word("w72_16", "扫码", "sǎomǎ", "Memindai kode QR", "Digital", "在这家店顾客可以直接扫码付款。", "Zài zhèjiā diàn gùkè kěyǐ zhíjiē sǎomǎ fùkuǎn.", "Di toko ini pelanggan dapat langsung memindai QR untuk bayar.")
                    ),
                    exercises = bab72Stage4Part1Exercises,
                    exercisesPart1 = bab72Stage4Part1Exercises,
                    exercisesPart2 = bab72Stage4Part2Exercises
                ),
                Lesson(
                    id = "u72_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 72",
                    subtitle = "Kosakata 生命, 学费, 有趣, dan 准确",
                    grammarNote = "Prioritas dana & ketepatan pembukuan: 生命 (shēngmìng - kehidupan/nyawa), 学费 (xuéfèi - biaya pendidikan), 有趣 (yǒuqù - menarik), 准确 (zhǔnquè - akurat/tepat).",
                    newWords = listOf(
                        Word("w72_17", "生命", "shēngmìng", "Kehidupan / nyawa", "Nilai", "清洁的水源和空气对生命非常重要。", "Qīngjié de shuǐyuán hé kōngqì duì shēngmìng fēicháng zhòngyào.", "Air bersih dan udara segar sangat vital bagi kehidupan."),
                        Word("w72_18", "学费", "xuéfèi", "Biaya pendidikan / SPP", "Keuangan", "她通过网上银行交了这学期的学费。", "Tā tōngguò wǎngshang yínháng jiāo le zhèxuéqī de xuéfèi.", "Dia membayar biaya kuliah semester ini via bank daring."),
                        Word("w72_19", "有趣", "yǒuqù", "Menarik / menyenangkan", "Sifat", "这本经济科普书写得非常生动有趣。", "Zhèběn jīngjì kēpǔ shū xiěde fēicháng shēngdòng yǒuqù.", "Buku pengantar ekonomi ini ditulis dengan sangat menarik."),
                        Word("w72_20", "准确", "zhǔnquè", "Akurat / tepat", "Akuntansi", "这份财务报表里的数据必须准确无误。", "Zhèfèn cáiwù bàobiǎo li de shùjù bìxū zhǔnquè wúwù.", "Data dalam laporan keuangan ini harus akurat tanpa kesalahan.")
                    ),
                    exercises = bab72Stage5Part1Exercises,
                    exercisesPart1 = bab72Stage5Part1Exercises,
                    exercisesPart2 = bab72Stage5Part2Exercises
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
                PathNode("u73_n1", "Produk, Lapangan & Angguk", Color(0xFFFFA726), NodeIconType.CAP, isCompleted = false, lessonId = "u73_l1"),
                PathNode("u73_n2", "Beragam, Iklan & Raih", Color(0xFFFFA726), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u73_l2"),
                PathNode("u73_n3", "Saing, Bisnis & Pasar", Color(0xFFFFA726), NodeIconType.CAP, isCompleted = false, lessonId = "u73_l3"),
                PathNode("u73_n4", "Sediakan, Dorong & Tarik", Color(0xFFFFA726), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u73_l4"),
                PathNode("u73_n5", "Asia, Untung & Akhirnya", Color(0xFFFFA726), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u73_l5"),
                PathNode("u73_n6", "Kuis Cerita Bab 73", Color(0xFFFFA726), NodeIconType.BOOK, isCompleted = false, lessonId = "u73_l1"),
                PathNode("u73_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u73_l1"),
                PathNode("u73_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u73_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u73_l1",
                    title = "Fondasi Kosakata Inti Bab 73",
                    subtitle = "Kosakata 饼干, 操场, 低于, dan 点头",
                    grammarNote = "Produk konsumen & perbandingan harga: 饼干 (bǐnggān - biskuit), 操场 (cāochǎng - lapangan), 低于 (dīyú - lebih rendah dari), 点头 (diǎntóu - mengangguk).",
                    newWords = listOf(
                        Word("w73_1", "饼干", "bǐnggān", "Biskuit", "Produk", "这家公司生产的低糖饼干很受欢迎。", "Zhèjiā gōngsī shēngchǎn de dītáng bǐnggān hěn shòu huānyíng.", "Biskuit rendah gula buatan perusahaan ini sangat diminati."),
                        Word("w73_2", "操场", "cāochǎng", "Lapangan olahraga", "Tempat", "每天早晨许多学生在学校操场上跑步。", "Měitiān zǎochen xǔduō xuésheng zài xuéxiào cāochǎng shang pǎobù.", "Tiap pagi banyak siswa berlari di lapangan sekolah."),
                        Word("w73_3", "低于", "dīyú", "Lebih rendah dari", "Perbandingan", "这款商品的售价明显低于市场平均价。", "Zhèkuǎn shāngpǐn de shòujià míngxiǎn dīyú shìchǎng píngjūn jià.", "Harga produk ini jauh lebih rendah dari rata-rata pasar."),
                        Word("w73_4", "点头", "diǎntóu", "Mengangguk", "Komunikasi", "听完方案后经理微笑着点头表示同意。", "Tīngwán fāng'àn hòu jīnglǐ wēixiào zhe diǎntóu biǎoshì tóngyì.", "Usai mendengar rancangan, manajer tersenyum mengangguk setuju.")
                    ),
                    exercises = bab73Stage1Part1Exercises,
                    exercisesPart1 = bab73Stage1Part1Exercises,
                    exercisesPart2 = bab73Stage1Part2Exercises
                ),
                Lesson(
                    id = "u73_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 73",
                    subtitle = "Kosakata 多样, 放弃, 广告, dan 获得",
                    grammarNote = "Promosi & ketekunan merek: 多样 (duōyàng - beragam), 放弃 (fàngqì - menyerah), 广告 (guǎnggào - iklan), 获得 (huòdé - memperoleh/meraih).",
                    newWords = listOf(
                        Word("w73_5", "多样", "duōyàng", "Beragam / bervariasi", "Produk", "我们产品款式多样能满足市场需求。", "Wǒmen chǎnpǐn kuǎnshì duōyàng néng mǎnzú shìchǎng xūqiú.", "Model produk kami beragam memenuhi kebutuhan pasar."),
                        Word("w73_6", "放弃", "fàngqì", "Menyerah", "Sikap", "虽然竞争激烈但我们从未放弃创新。", "Suīrán jìngzhēng jīliè dàn wǒmen cóngwèi fàngqì chuàngxīn.", "Walau persaingan ketat kami tidak pernah menyerah berinovasi."),
                        Word("w73_7", "广告", "guǎnggào", "Iklan", "Pemasaran", "这则创意广告让品牌受到年轻人关注。", "Zhèzé chuàngyì guǎnggào ràng pǐnpái shòudào niánqīngrén guānzhù.", "Iklan kreatif ini membuat merek dilirik kaum muda."),
                        Word("w73_8", "获得", "huòdé", "Memperoleh / meraih", "Prestasi", "这款新产品获得了消费者的一致好评。", "Zhèkuǎn xīn chǎnpǐn huòdé le xiāofèizhě de yízhì hǎopíng.", "Produk baru ini meraih ulasan positif dari konsumen.")
                    ),
                    exercises = bab73Stage2Part1Exercises,
                    exercisesPart1 = bab73Stage2Part1Exercises,
                    exercisesPart2 = bab73Stage2Part2Exercises
                ),
                Lesson(
                    id = "u73_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 73",
                    subtitle = "Kosakata 竞争, 生意, 市场, dan 酸奶",
                    grammarNote = "Dinamika pasar & bisnis: 竞争 (jìngzhēng - bersaing), 生意 (shēngyi - bisnis/dagang), 市场 (shìchǎng - pasar), 酸奶 (suānnǎi - yogurt).",
                    newWords = listOf(
                        Word("w73_9", "竞争", "jìngzhēng", "Bersaing / kompetisi", "Bisnis", "良性竞争促使企业不断提升服务质量。", "Liángxìng jìngzhēng cùshǐ qǐyè búduàn tíshēng fúwù zhìliàng.", "Persaingan sehat mendorong perusahaan tingkatkan layanan."),
                        Word("w73_10", "生意", "shēngyi", "Bisnis / dagang", "Bisnis", "他经营的茶馆生意越做越红火。", "Tā jīngyíng de cháguǎn shēngyi yuè zuò yuè hónghuo.", "Bisnis kedai teh miliknya makin hari makin ramai."),
                        Word("w73_11", "市场", "shìchǎng", "Pasar", "Ekonomi", "随着经济发展消费市场需求不断扩大。", "Suízhe jīngjì fāzhǎn xiāofèi shìchǎng xūqiú búduàn kuòdà.", "Seiring pertumbuhan ekonomi permintaan pasar terus meluas."),
                        Word("w73_12", "酸奶", "suānnǎi", "Yogurt", "Produk", "这款天然果味酸奶在超市销量很高。", "Zhèkuǎn tiānrán guǒwèi suānnǎi zài chāoshì xiāoliàng hěn gāo.", "Yogurt rasa buah alami ini terjual laris di supermarket.")
                    ),
                    exercises = bab73Stage3Part1Exercises,
                    exercisesPart1 = bab73Stage3Part1Exercises,
                    exercisesPart2 = bab73Stage3Part2Exercises
                ),
                Lesson(
                    id = "u73_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 73",
                    subtitle = "Kosakata 提供, 推, 吸引, dan 小伙子",
                    grammarNote = "Layanan & daya tarik pelanggan: 提供 (tígōng - menyediakan), 推 (tuī - mendorong), 吸引 (xīyǐn - menarik minat), 小伙子 (xiǎohuǒzi - pemuda).",
                    newWords = listOf(
                        Word("w73_13", "提供", "tígōng", "Menyediakan / menawarkan", "Layanan", "我们公司为客户提供优质的售后服务。", "Wǒmen gōngsī wèi kèhù tígōng yōuzhì de shòuhòu fúwù.", "Perusahaan kami menyediakan layanan purnajual bermutu."),
                        Word("w73_14", "推", "tuī", "Mendorong", "Tindakan", "妈妈推着购物车在超市里挑选蔬菜。", "Māma tuīzhe gòuwùchē zài chāoshì li tiāoxuǎn shūcài.", "Ibu mendorong troli belanja sambil memilih sayuran."),
                        Word("w73_15", "吸引", "xīyǐn", "Menarik minat", "Pemasaran", "这家店独特的设计吸引了众多顾客。", "Zhèjiā diàn dútè de shèjì xīyǐn le zhòngduō gùkè.", "Desain unik gerai ini menarik banyak pengunjung."),
                        Word("w73_16", "小伙子", "xiǎohuǒzi", "Pemuda / anak muda", "Orang", "市场部新来的小伙子既勤快又能干。", "Shìchǎngbù xīnlái de xiǎohuǒzi jì qínkuài yòu nénggàn.", "Pemuda baru di divisi pemasaran ini rajin dan cakap.")
                    ),
                    exercises = bab73Stage4Part1Exercises,
                    exercisesPart1 = bab73Stage4Part1Exercises,
                    exercisesPart2 = bab73Stage4Part2Exercises
                ),
                Lesson(
                    id = "u73_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 73",
                    subtitle = "Kosakata 亚洲, 有着, 赚, dan 最终",
                    grammarNote = "Ekspansi regional & profitabilitas: 亚洲 (Yàzhōu - Asia), 有着 (yǒuzhe - memiliki), 赚 (zhuàn - menghasilkan untung), 最终 (zuìzhōng - akhirnya/final).",
                    newWords = listOf(
                        Word("w73_17", "亚洲", "Yàzhōu", "Asia", "Geografi", "我们公司的产品远销亚洲多个国家。", "Wǒmen gōngsī de chǎnpǐn yuǎnxiāo Yàzhōu duōge guójiā.", "Produk perusahaan kami dipasarkan ke berbagai negara Asia."),
                        Word("w73_18", "有着", "yǒuzhe", "Memiliki / mempunyai", "Karakteristik", "这个传统品牌有着超过百年的历史。", "Zhège chuántǒng pǐnpái yǒuzhe chāoguò bǎinián de lìshǐ.", "Merek tradisional ini memiliki sejarah lebih dari seratus tahun."),
                        Word("w73_19", "赚", "zhuàn", "Menghasilkan untung", "Bisnis", "他们的网店今年赚了不少利润。", "Tāmen de wǎngdiàn jīnnián zhuàn le bùshǎo lìrùn.", "Toko daring mereka tahun ini menghasilkan banyak laba."),
                        Word("w73_20", "最终", "zuìzhōng", "Akhirnya / final", "Hasil", "经过多次谈判两家公司最终签署协议。", "Jīngguò duōcì tánpàn liǎngjiā gōngsī zuìzhōng qiānshǔ xiéyì.", "Usai beberapa perundingan kedua pihak akhirnya meneken perjanjian.")
                    ),
                    exercises = bab73Stage5Part1Exercises,
                    exercisesPart1 = bab73Stage5Part1Exercises,
                    exercisesPart2 = bab73Stage5Part2Exercises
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
                PathNode("u74_n1", "Jamin, Ransel & Bahan", Color(0xFF8D6E63), NodeIconType.CAP, isCompleted = false, lessonId = "u74_l1"),
                PathNode("u74_n2", "Beragam, Angpao & Tebal", Color(0xFF8D6E63), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u74_l2"),
                PathNode("u74_n3", "Ukur, Tanda & Merek", Color(0xFF8D6E63), NodeIconType.CAP, isCompleted = false, lessonId = "u74_l3"),
                PathNode("u74_n4", "Sepatu, Soda & Ringan", Color(0xFF8D6E63), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u74_l4"),
                PathNode("u74_n5", "Cacat, Runding & Mutu", Color(0xFF8D6E63), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u74_l5"),
                PathNode("u74_n6", "Kuis Cerita Bab 74", Color(0xFF8D6E63), NodeIconType.BOOK, isCompleted = false, lessonId = "u74_l1"),
                PathNode("u74_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u74_l1"),
                PathNode("u74_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u74_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u74_l1",
                    title = "Fondasi Kosakata Inti Bab 74",
                    subtitle = "Kosakata 保证, 背包, 材料, dan 产生",
                    grammarNote = "Bahan baku & jaminan produksi: 保证 (bǎozhèng - menjamin/jaminan), 背包 (bēibāo - tas ransel), 材料 (cáiliào - bahan/materi: 由...材料制成), 产生 (chǎnshēng - menghasilkan).",
                    newWords = listOf(
                        Word("w74_1", "保证", "bǎozhèng", "Menjamin / jaminan", "Mutu", "工厂严格检查每件产品以保证质量。", "Gōngchǎng yángé jiǎnchá měijiàn chǎnpǐn yǐ bǎozhèng zhìliàng.", "Pabrik memeriksa ketat setiap produk demi menjamin mutu."),
                        Word("w74_2", "背包", "bēibāo", "Tas ransel", "Produk", "这款旅行背包不仅轻便而且非常结实。", "Zhèkuǎn lǚxíng bēibāo bùjǐn qīngbiàn érqiě fēicháng jiēshi.", "Tas ransel perjalanan ini ringan sekaligus sangat kokoh."),
                        Word("w74_3", "材料", "cáiliào", "Bahan / materi", "Produksi", "这套家具全部由环保材料制成。", "Zhètào jiājù quánbù yóu huánbǎo cáiliào zhìchéng.", "Perabot ini seluruhnya dibuat dari bahan ramah lingkungan."),
                        Word("w74_4", "产生", "chǎnshēng", "Menghasilkan / muncul", "Proses", "这次设计改进产生了积极的市场影响。", "Zhècì shèjì gǎijìn chǎnshēng le jījí de shìchǎng yǐngxiǎng.", "Peningkatan desain ini menghasilkan dampak pasar positif.")
                    ),
                    exercises = bab74Stage1Part1Exercises,
                    exercisesPart1 = bab74Stage1Part1Exercises,
                    exercisesPart2 = bab74Stage1Part2Exercises
                ),
                Lesson(
                    id = "u74_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 74",
                    subtitle = "Kosakata 各种, 红包, 厚, dan 假",
                    grammarNote = "Ragam spesifikasi & keaslian barang: 各种 (gèzhǒng - bermacam-macam), 红包 (hóngbāo - amplop merah), 厚 (hòu - tebal), 假 (jiǎ - palsu/tiruan).",
                    newWords = listOf(
                        Word("w74_5", "各种", "gèzhǒng", "Bermacam-macam", "Kuantitas", "展会上展出了各种环保科技新产品。", "Zhǎnhuìshang zhǎnchū le gèzhǒng huánbǎo kējì xīn chǎnpǐn.", "Pameran menampilkan bermacam produk teknologi hijau."),
                        Word("w74_6", "红包", "hóngbāo", "Amplop merah / angpao", "Budaya", "春节时长辈给孩子们发红包送祝福。", "Chūnjié shí zhǎngbèi gěi háizimen fā hóngbāo sòng zhùfú.", "Saat Imlek sesepuh memberi amplop merah dan doa restu."),
                        Word("w74_7", "厚", "hòu", "Tebal", "Fisik", "这件冬天大衣的面料非常厚又保暖。", "Zhèjiàn dōngtiān dàyī de miànliào fēicháng hòu yòu bǎonuǎn.", "Kain mantel musim dingin ini sangat tebal dan hangat."),
                        Word("w74_8", "假", "jiǎ", "Palsu / tiruan", "Mutu", "买名牌商品时要仔细辨别防止买假货。", "Mǎi míngpái shāngpǐn shí yào zǐxì biànbié fángzhǐ mǎi jiǎhuò.", "Membeli barang bermerek perlu teliti agar tak beli palsu.")
                    ),
                    exercises = bab74Stage2Part1Exercises,
                    exercisesPart1 = bab74Stage2Part1Exercises,
                    exercisesPart2 = bab74Stage2Part2Exercises
                ),
                Lesson(
                    id = "u74_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 74",
                    subtitle = "Kosakata 量, 难受, 牌, dan 牌子",
                    grammarNote = "Pengukuran & identitas merek: 量 (liáng - mengukur), 难受 (nánshòu - tidak nyaman), 牌 (pái - papan tanda/medali), 牌子 (páizi - merek/label).",
                    newWords = listOf(
                        Word("w74_9", "量", "liáng", "Mengukur", "Produksi", "买新柜子前请先量一下房间尺寸。", "Mǎi xīn guìzi qián qǐng xiān liáng yíxià fángjiān chǐcùn.", "Sebelum beli lemari baru harap ukur dimensi ruangan dulu."),
                        Word("w74_10", "难受", "nánshòu", "Tidak nyaman / sakit", "Sensasi", "这双鞋子太紧穿起来脚很难受。", "Zhèshuāng xiézi tài jǐn chuān qǐlái jiǎo hěn nánshòu.", "Sepatu ini terlalu sempit sehingga kaki terasa tidak nyaman."),
                        Word("w74_11", "牌", "pái", "Papan tanda / medali", "Benda", "公园入口处挂着清晰的路线指示牌。", "Gōngyuán rùkǒu chù guàzhe qīngxī de lùxiàn zhǐshìpái.", "Di pintu masuk taman terpasang papan petunjuk jalur jelas."),
                        Word("w74_12", "牌子", "páizi", "Merek / label", "Merek", "这个国产运动鞋牌子质量好口碑高。", "Zhège guóchǎn yùndòngxié páizi zhìliàng hǎo kǒubēi gāo.", "Merek sepatu olahraga lokal ini mutunya bagus dan tepercaya.")
                    ),
                    exercises = bab74Stage3Part1Exercises,
                    exercisesPart1 = bab74Stage3Part1Exercises,
                    exercisesPart2 = bab74Stage3Part2Exercises
                ),
                Lesson(
                    id = "u74_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 74",
                    subtitle = "Kosakata 皮鞋, 汽水, 轻, dan 轻松",
                    grammarNote = "Kenyamanan & bobot produk: 皮鞋 (píxié - sepatu kulit), 汽水 (qìshuǐ - minuman soda), 轻 (qīng - ringan), 轻松 (qīngsōng - santai/ringan).",
                    newWords = listOf(
                        Word("w74_13", "皮鞋", "píxié", "Sepatu kulit", "Produk", "这双黑色皮鞋做工精致穿着很舒服。", "Zhèshuāng hēisè píxié zuògōng jīngzhì chuānzhe hěn shūfu.", "Sepatu kulit hitam ini jahitannya rapi dan nyaman dipakai."),
                        Word("w74_14", "汽水", "qìshuǐ", "Minuman soda", "Minuman", "夏天喝一杯冰镇柠檬汽水十分清爽。", "Xiàtiān hē yìbēi bīngzhèn níngméng qìshuǐ shífēn qīngshuǎng.", "Musim panas minum segelas soda lemon dingin sangat segar."),
                        Word("w74_15", "轻", "qīng", "Ringan / lembut", "Fisik", "这款新款笔记本电脑非常轻方便携带。", "Zhèkuǎn xīnkuǎn bǐjìběn diànnǎo fēicháng qīng fāngbiàn xiédài.", "Laptop model baru ini sangat ringan dan mudah dibawa."),
                        Word("w74_16", "轻松", "qīngsōng", "Santai / ringan", "Perasaan", "考完所有期末考试后她感到非常轻松。", "Kǎowán suǒyǒu qīmò kǎoshì hòu tā gǎndào fēicháng qīngsōng.", "Usai seluruh ujian akhir dia merasa sangat lega dan santai.")
                    ),
                    exercises = bab74Stage4Part1Exercises,
                    exercisesPart1 = bab74Stage4Part1Exercises,
                    exercisesPart2 = bab74Stage4Part2Exercises
                ),
                Lesson(
                    id = "u74_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 74",
                    subtitle = "Kosakata 缺点, 商量, 塑料, dan 质量",
                    grammarNote = "Kontrol mutu & keberlanjutan: 缺点 (quēdiǎn - kekurangan/cacat), 商量 (shāngliang - berdiskusi), 塑料 (sùliào - plastik), 质量 (zhìliàng - kualitas/mutu).",
                    newWords = listOf(
                        Word("w74_17", "缺点", "quēdiǎn", "Kekurangan / cacat", "Evaluasi", "我们要及时发现产品的缺点并改进。", "Wǒmen yào jíshí fāxiàn chǎnpǐn de quēdiǎn bìng gǎijìn.", "Kita harus cepat menemukan kekurangan produk lalu perbaiki."),
                        Word("w74_18", "商量", "shāngliang", "Berdiskusi / berunding", "Kolaborasi", "设计团队正在一起商量质量提升方案。", "Shèjì tuánduì zhèngzài yìqǐ shāngliang zhìliàng tíshēng fāng'àn.", "Tim desain sedang berunding menyusun rencana peningkatan mutu."),
                        Word("w74_19", "塑料", "sùliào", "Plastik", "Material", "为了保护环境我们应该少用塑料袋。", "Wèile bǎohù huánjìng wǒmen yīnggāi shǎo yòng sùliàodài.", "Demi menjaga lingkungan kita harus kurangi kantong plastik."),
                        Word("w74_20", "质量", "zhìliàng", "Kualitas / mutu", "Mutu", "过硬的产品质量是品牌口碑的基础。", "Guòyìng de chǎnpǐn zhìliàng shì pǐnpái kǒubēi de jīchǔ.", "Kualitas produk unggul adalah dasar reputasi merek.")
                    ),
                    exercises = bab74Stage5Part1Exercises,
                    exercisesPart1 = bab74Stage5Part1Exercises,
                    exercisesPart2 = bab74Stage5Part2Exercises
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
                PathNode("u75_n1", "Sumber Daya & Internasional", Color(0xFF00897B), NodeIconType.CAP, isCompleted = false, lessonId = "u75_l1"),
                PathNode("u75_n2", "Gabung, Kurangi & Ringan", Color(0xFF00897B), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u75_l2"),
                PathNode("u75_n3", "Turun, Biaya & Ekonomi", Color(0xFF00897B), NodeIconType.CAP, isCompleted = false, lessonId = "u75_l3"),
                PathNode("u75_n4", "Global, Langka & Pendapatan", Color(0xFF00897B), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u75_l4"),
                PathNode("u75_n5", "Turun, Tambah & Tumbuh", Color(0xFF00897B), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u75_l5"),
                PathNode("u75_n6", "Kuis Cerita Bab 75", Color(0xFF00897B), NodeIconType.BOOK, isCompleted = false, lessonId = "u75_l1"),
                PathNode("u75_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u75_l1"),
                PathNode("u75_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u75_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u75_l1",
                    title = "Fondasi Kosakata Inti Bab 75",
                    subtitle = "Kosakata 掉, 丰富, 赶上, dan 国际",
                    grammarNote = "Sumber daya & dinamika global: 掉 (diào - jatuh/turun), 丰富 (fēngfù - kaya/berlimpah), 赶上 (gǎnshàng - mengejar/bertepatan), 国际 (guójì - internasional).",
                    newWords = listOf(
                        Word("w75_1", "掉", "diào", "Jatuh / turun", "Perubahan", "掉在地上的硬币被弟弟捡起来了。", "Diào zài dìshang de yìngbì bèi dìdi jiǎn qǐlái le.", "Koin yang jatuh ke lantai segera dipungut adik."),
                        Word("w75_2", "丰富", "fēngfù", "Kaya / berlimpah", "Sumber Daya", "这个地区拥有非常丰富的自然资源。", "Zhège dìqū yōngyǒu fēicháng fēngfù de zìrán zīyuán.", "Kawasan ini memiliki sumber daya alam yang berlimpah."),
                        Word("w75_3", "赶上", "gǎnshàng", "Mengejar / bertepatan", "Kemajuan", "我们要不断学习才能赶上时代发展。", "Wǒmen yào búduàn xuéxí cáinéng gǎnshàng shídài fāzhǎn.", "Kita harus terus belajar agar mengikuti perkembangan zaman."),
                        Word("w75_4", "国际", "guójì", "Internasional", "Global", "我们公司积极拓展国际经济贸易合作。", "Wǒmen gōngsī jījí tuòzhǎn guójì jīngjì màoyì hézuò.", "Perusahaan kami aktif memperluas perdagangan internasional.")
                    ),
                    exercises = bab75Stage1Part1Exercises,
                    exercisesPart1 = bab75Stage1Part1Exercises,
                    exercisesPart2 = bab75Stage1Part2Exercises
                ),
                Lesson(
                    id = "u75_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 75",
                    subtitle = "Kosakata 加入, 减, 减轻, dan 减少",
                    grammarNote = "Kolaborasi & efisiensi: 加入 (jiārù - bergabung), 减 (jiǎn - mengurangi/kurang), 减轻 (jiǎnqīng - meringankan beban), 减少 (jiǎnshǎo - mengurangi/berkurang).",
                    newWords = listOf(
                        Word("w75_5", "加入", "jiārù", "Bergabung / menambahkan", "Kerja Sama", "越来越多国家加入了绿色经济合作。", "Yuèláiyuè duō guójiā jiārù le lǜsè jīngjì hézuò.", "Semakin banyak negara bergabung dalam ekonomi hijau."),
                        Word("w75_6", "减", "jiǎn", "Mengurangi / kurang", "Hitungan", "今天促销消费满两百元直接减三十。", "Jīntiān cùxiāo xiāofèi mǎn liǎngbǎiyuán zhíjiē jiǎn sānshí.", "Promo hari ini belanja 200 yuan langsung dikurangi 30."),
                        Word("w75_7", "减轻", "jiǎnqīng", "Meringankan beban", "Kebijakan", "这项新政策有效减轻了企业的负担。", "Zhèxiàng xīn zhèngcè yǒuxiào jiǎnqīng le qǐyè de fùdān.", "Kebijakan baru ini efektif meringankan beban usaha."),
                        Word("w75_8", "减少", "jiǎnshǎo", "Mengurangi / berkurang", "Efisiensi", "优化生产流程有助于减少材料浪费。", "Yōuhuà shēngchǎn liúchéng yǒuzhùyú jiǎnshǎo cáiliào làngfèi.", "Optimalisasi proses produksi mengurangi pemborosan bahan.")
                    ),
                    exercises = bab75Stage2Part1Exercises,
                    exercisesPart1 = bab75Stage2Part1Exercises,
                    exercisesPart2 = bab75Stage2Part2Exercises
                ),
                Lesson(
                    id = "u75_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 75",
                    subtitle = "Kosakata 降, 降低, 经济, dan 零下",
                    grammarNote = "Penurunan biaya & ekonomi: 降 (jiàng - turun), 降低 (jiàngdī - menurunkan biaya/tingkat), 经济 (jīngjì - ekonomi/ekonomis), 零下 (língxià - di bawah nol).",
                    newWords = listOf(
                        Word("w75_9", "降", "jiàng", "Turun / menurunkan", "Perubahan", "随着技术成熟手机价格降了不少。", "Suízhe jìshù chéngshú shǒujī jiàgé jiàng le bùshǎo.", "Seiring matangnya teknologi harga ponsel turun banyak."),
                        Word("w75_10", "降低", "jiàngdī", "Menurunkan biaya", "Efisiensi", "采用智能设备成功降低了生产成本。", "Cǎiyòng zhìnéng shèbèi chénggōng jiàngdī le shēngchǎn chéngběn.", "Pemakaian alat pintar berhasil menurunkan biaya produksi."),
                        Word("w75_11", "经济", "jīngjì", "Ekonomi / ekonomis", "Ekonomi", "数字经济推动了新兴产业快速发展。", "Shùzì jīngjì tuīdòng le xīnxīng chǎnyè kuàisù fāzhǎn.", "Ekonomi digital mendorong pertumbuhan pesat industri baru."),
                        Word("w75_12", "零下", "língxià", "Di bawah nol", "Suhu", "北方冬天气温常常低到零下十度。", "Běifāng dōngtiān qìwēn chángcháng dī dào língxià shídù.", "Musim dingin di utara suhu sering turun hingga minus sepuluh.")
                    ),
                    exercises = bab75Stage3Part1Exercises,
                    exercisesPart1 = bab75Stage3Part1Exercises,
                    exercisesPart2 = bab75Stage3Part2Exercises
                ),
                Lesson(
                    id = "u75_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 75",
                    subtitle = "Kosakata 内, 全球, 少见, dan 收入",
                    grammarNote = "Skala global & kesejahteraan: 内 (nèi - dalam kurun/di dalam), 全球 (quánqiú - global), 少见 (shǎojiàn - langka), 收入 (shōurù - pendapatan).",
                    newWords = listOf(
                        Word("w75_13", "内", "nèi", "Di dalam / dalam kurun", "Waktu", "三个工作日内银行将办理好申请。", "Sānge gōngzuòrì nèi yínháng jiāng bànlǐ hǎo shēnqǐng.", "Dalam tiga hari kerja bank akan memproses pengajuan."),
                        Word("w75_14", "全球", "quánqiú", "Seluruh dunia / global", "Global", "这个创新品牌在全球拥有数百万用户。", "Zhège chuàngxīn pǐnpái zài quánqiú yōngyǒu shùbǎiwàn yònghù.", "Merek inovatif ini memiliki jutaan pengguna di seluruh dunia."),
                        Word("w75_15", "少见", "shǎojiàn", "Langka / jarang ditemui", "Sifat", "如此快速的经济增长速度十分少见。", "Rúcǐ kuàisù de jīngjì zēngzhǎng sùdù shífēn shǎojiàn.", "Laju pertumbuhan ekonomi secepat ini sangat jarang ditemui."),
                        Word("w75_16", "收入", "shōurù", "Pendapatan / pemasukan", "Ekonomi", "近几年居民的平均收入提高了不少。", "Jìn jǐnián jūmín de píngjūn shōurù tígāo le bùshǎo.", "Beberapa tahun terakhir pendapatan rata-rata warga meningkat.")
                    ),
                    exercises = bab75Stage4Part1Exercises,
                    exercisesPart1 = bab75Stage4Part1Exercises,
                    exercisesPart2 = bab75Stage4Part2Exercises
                ),
                Lesson(
                    id = "u75_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 75",
                    subtitle = "Kosakata 下降, 增加, 增长, dan 至少",
                    grammarNote = "Indikator arah pertumbuhan: 下降 (xiàjiàng - menurun), 增加 (zēngjiā - menambah/meningkat), 增长 (zēngzhǎng - bertumbuh), 至少 (zhìshǎo - setidaknya).",
                    newWords = listOf(
                        Word("w75_17", "下降", "xiàjiàng", "Menurun / turun", "Tren", "今年公司的运营成本下降了百分之十。", "Jīnnián gōngsī de yùnyíng chéngběn xiàjiàng le bǎifēnzhīshí.", "Tahun ini biaya operasional perusahaan turun sepuluh persen."),
                        Word("w75_18", "增加", "zēngjiā", "Menambah / meningkat", "Tren", "新园区建设为当地增加了就业机会。", "Xīn yuánqū jiànshè wèi dāngdì zēngjiā le jiùyè jīhuì.", "Kawasan industri baru menambah banyak lapangan kerja."),
                        Word("w75_19", "增长", "zēngzhǎng", "Bertumbuh / meningkat", "Tren", "今年出口额比去年增长了百分之二十。", "Jīnnián chūkǒu'é bǐ qùnián zēngzhǎng le bǎifēnzhī'èrshí.", "Volume ekspor tahun ini bertumbuh dua puluh persen."),
                        Word("w75_20", "至少", "zhìshǎo", "Setidaknya", "Adverbia", "每个月我们至少应该存下百分之二十。", "Měigèyuè wǒmen zhìshǎo yīnggāi cúnxià bǎifēnzhī'èrshí.", "Setiap bulan kita sebaiknya menabung setidaknya 20 persen.")
                    ),
                    exercises = bab75Stage5Part1Exercises,
                    exercisesPart1 = bab75Stage5Part1Exercises,
                    exercisesPart2 = bab75Stage5Part2Exercises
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
                PathNode("u76_n1", "Absen, SMS & Internet", Color(0xFF29B6F6), NodeIconType.CAP, isCompleted = false, lessonId = "u76_l1"),
                PathNode("u76_n2", "Sandi, Video & Digital", Color(0xFF29B6F6), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u76_l2"),
                PathNode("u76_n3", "Belanja Online & URL", Color(0xFF29B6F6), NodeIconType.CAP, isCompleted = false, lessonId = "u76_l3"),
                PathNode("u76_n4", "Daring, Luring & Berita", Color(0xFF29B6F6), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u76_l4"),
                PathNode("u76_n5", "Sinyal, Info & Materi", Color(0xFF29B6F6), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u76_l5"),
                PathNode("u76_n6", "Kuis Cerita Bab 76", Color(0xFF29B6F6), NodeIconType.BOOK, isCompleted = false, lessonId = "u76_l1"),
                PathNode("u76_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u76_l1"),
                PathNode("u76_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u76_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u76_l1",
                    title = "Fondasi Kosakata Inti Bab 76",
                    subtitle = "Kosakata 点名, 短信, 互联网, dan 接着",
                    grammarNote = "Komunikasi daring dasar: 点名 (diǎnmíng - memanggil absen), 短信 (duǎnxìn - pesan singkat), 互联网 (hùliánwǎng - internet), 接着 (jiēzhe - lalu/melanjutkan).",
                    newWords = listOf(
                        Word("w76_1", "点名", "diǎnmíng", "Memanggil absen", "Kelas", "线上课程开始前老师会先点名。", "Xiànshàng kèchéng kāishǐ qián lǎoshī huì xiān diǎnmíng.", "Sebelum kelas daring dimulai guru memanggil absen dulu."),
                        Word("w76_2", "短信", "duǎnxìn", "Pesan singkat / SMS", "Komunikasi", "我收到了一条快递到达的手机短信。", "Wǒ shōudào le yìtiáo kuàidì dàodá de shǒujī duǎnxìn.", "Saya menerima pesan singkat pemberitahuan paket tiba."),
                        Word("w76_3", "互联网", "hùliánwǎng", "Internet", "Teknologi", "互联网让世界各地的交流更加便捷。", "Hùliánwǎng ràng shìjiègèdì de jiāoliú gèngjiā biànjié.", "Internet membuat komunikasi dunia makin praktis."),
                        Word("w76_4", "接着", "jiēzhe", "Lalu / melanjutkan", "Urutan", "休息十分钟后我们接着讨论话题。", "Xiūxi shífēnzhōng hòu wǒmen jiēzhe tǎolùn huàtí.", "Usai istirahat sepuluh menit kita lanjut berdiskusi.")
                    ),
                    exercises = bab76Stage1Part1Exercises,
                    exercisesPart1 = bab76Stage1Part1Exercises,
                    exercisesPart2 = bab76Stage1Part2Exercises
                ),
                Lesson(
                    id = "u76_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 76",
                    subtitle = "Kosakata 连, 密码, 视频, dan 数字",
                    grammarNote = "Keamanan akun & media digital: 连 (lián - bahkan/menghubungkan), 密码 (mìmǎ - kata sandi), 视频 (shìpín - video), 数字 (shùzì - angka/digital).",
                    newWords = listOf(
                        Word("w76_5", "连", "lián", "Bahkan / menghubungkan", "Konektor", "这个软件很好用连爷爷都学会了。", "Zhège ruǎnjiàn hěn hǎoyòng lián yéye dōu xuéhuì le.", "Aplikasi ini mudah dipakai bahkan kakek pun cepat paham."),
                        Word("w76_6", "密码", "mìmǎ", "Kata sandi / password", "Keamanan", "为了账号安全千万不要告诉别人密码。", "Wèile zhànghào ānquán qiānwàn búyào gàosu biérén mìmǎ.", "Demi keamanan akun jangan beri tahu kata sandi ke orang lain."),
                        Word("w76_7", "视频", "shìpín", "Video / klip video", "Media", "这段汉语教学视频讲解得清楚有趣。", "Zhèduàn Hànyǔ jiàoxué shìpín jiǎngjiě de qīngchu yǒuqù.", "Video belajar Mandarin ini jelas sekaligus menarik."),
                        Word("w76_8", "数字", "shùzì", "Angka / digital", "Teknologi", "安全的密码最好由字母和数字组成。", "Ānquán de mìmǎ zuìhǎo yóu zìmǔ hé shùzì zǔchéng.", "Sandi yang aman sebaiknya gabungan huruf dan angka.")
                    ),
                    exercises = bab76Stage2Part1Exercises,
                    exercisesPart1 = bab76Stage2Part1Exercises,
                    exercisesPart2 = bab76Stage2Part2Exercises
                ),
                Lesson(
                    id = "u76_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 76",
                    subtitle = "Kosakata 随着, 网购, 网友, dan 网址",
                    grammarNote = "Ekosistem web & komunitas daring: 随着 (suízhe - seiring dengan), 网购 (wǎnggòu - belanja daring), 网友 (wǎngyǒu - warganet), 网址 (wǎngzhǐ - alamat web/URL).",
                    newWords = listOf(
                        Word("w76_9", "随着", "suízhe", "Seiring dengan", "Preposisi", "随着互联网普及网购越来越流行。", "Suízhe hùliánwǎng pǔjí wǎnggòu yuèláiyuè liúxíng.", "Seiring meluasnya internet belanja daring kian populer."),
                        Word("w76_10", "网购", "wǎnggòu", "Belanja daring", "Digital", "网购不仅省时省力而且选择丰富。", "Wǎnggòu bùjǐn shěngshí shěnglì érqiě xuǎnzé fēngfù.", "Belanja daring hemat waktu sekaligus kaya pilihan."),
                        Word("w76_11", "网友", "wǎngyǒu", "Warganet / netizen", "Komunitas", "许多网友在论坛上分享学习心得。", "Xǔduō wǎngyǒu zài lùntán shang fēnxiǎng xuéxí xīndé.", "Banyak warganet berbagi tips belajar di forum daring."),
                        Word("w76_12", "网址", "wǎngzhǐ", "Alamat situs web / URL", "Digital", "千万不要随便点击陌生的网址链接。", "Qiānwàn búyào suíbiàn diǎnjī mòshēng de wǎngzhǐ liànjiē.", "Jangan mengklik tautan alamat situs web tak dikenal.")
                    ),
                    exercises = bab76Stage3Part1Exercises,
                    exercisesPart1 = bab76Stage3Part1Exercises,
                    exercisesPart2 = bab76Stage3Part2Exercises
                ),
                Lesson(
                    id = "u76_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 76",
                    subtitle = "Kosakata 无, 线上, 线下, dan 消息",
                    grammarNote = "Integrasi daring-luring: 无 (wú - tanpa/tidak ada), 线上 (xiànshàng - daring/online), 线下 (xiànxià - luring/offline), 消息 (xiāoxi - berita/pesan).",
                    newWords = listOf(
                        Word("w76_13", "无", "wú", "Tanpa / tidak ada", "Negasi", "这款词典在无网络时也能查询。", "Zhèkuǎn cídiǎn zài wú wǎngluò shí yě néng cháxún.", "Kamus ini tetap bisa dipakai mencari kata tanpa internet."),
                        Word("w76_14", "线上", "xiànshàng", "Daring / online", "Digital", "通过线上课堂各地学生能一起学习。", "Tōngguò xiànshàng kètáng gèdì xuésheng néng yìqǐ xuéxí.", "Lewat kelas daring pelajar berbagai kota belajar bersama."),
                        Word("w76_15", "线下", "xiànxià", "Luring / offline", "Aktivitas", "这家书店结合了线上销售和线下体验。", "Zhèjiā shūdiàn jiéhé le xiànshàng xiāoshòu hé xiànxià tǐyàn.", "Toko buku ini memadukan penjualan daring dan luring."),
                        Word("w76_16", "消息", "xiāoxi", "Berita / pesan", "Komunikasi", "我有一个好消息想马上告诉大家。", "Wǒ yǒu yíge hǎo xiāoxi xiǎng mǎshàng gàosu dàjiā.", "Saya punya kabar gembira yang ingin segera kubagikan.")
                    ),
                    exercises = bab76Stage4Part1Exercises,
                    exercisesPart1 = bab76Stage4Part1Exercises,
                    exercisesPart2 = bab76Stage4Part2Exercises
                ),
                Lesson(
                    id = "u76_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 76",
                    subtitle = "Kosakata 信号, 信息, 专门, dan 资料",
                    grammarNote = "Konektivitas & literasi data: 信号 (xìnhào - sinyal), 信息 (xìnxī - informasi), 专门 (zhuānmén - secara khusus), 资料 (zīliào - data/bahan materi).",
                    newWords = listOf(
                        Word("w76_17", "信号", "xìnhào", "Sinyal", "Teknologi", "这片办公区的网络信号稳定流畅。", "Zhèpiàn bàngōngqū de wǎngluò xìnhào wěndìng liúchàng.", "Sinyal internet di kawasan kantor ini stabil dan lancar."),
                        Word("w76_18", "信息", "xìnxī", "Informasi / pesan", "Data", "上网时我们务必保护好个人隐私信息。", "Shàngwǎng shí wǒmen wùbì bǎohù hǎo gèrén yǐnsī xìnxī.", "Saat daring kita wajib melindungi informasi pribadi."),
                        Word("w76_19", "专门", "zhuānmén", "Secara khusus", "Adverbia", "这款应用是专门为学习汉语设计的。", "Zhèkuǎn yìngyòng shì zhuānmén wèi xuéxí Hànyǔ shèjì de.", "Aplikasi ini dirancang khusus untuk belajar Mandarin."),
                        Word("w76_20", "资料", "zīliào", "Data / bahan materi", "Data", "我已经把学习资料下载并保存好了。", "Wǒ yǐjīng bǎ xuéxí zīliào xiàzài bìng bǎocún hǎo le.", "Saya sudah mengunduh dan menyimpan materi belajar.")
                    ),
                    exercises = bab76Stage5Part1Exercises,
                    exercisesPart1 = bab76Stage5Part1Exercises,
                    exercisesPart2 = bab76Stage5Part2Exercises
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
                PathNode("u77_n1", "Melampaui, Naik & Ulang", Color(0xFF5E35B1), NodeIconType.CAP, isCompleted = false, lessonId = "u77_l1"),
                PathNode("u77_n2", "Ganggu, Alamat & Dorong", Color(0xFF5E35B1), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u77_l2"),
                PathNode("u77_n3", "Ceria, Canda & Contoh", Color(0xFF5E35B1), NodeIconType.CAP, isCompleted = false, lessonId = "u77_l3"),
                PathNode("u77_n4", "Mantou, Masa Kecil & Semua", Color(0xFF5E35B1), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u77_l4"),
                PathNode("u77_n5", "Jeda, Kartu ID & Pasang", Color(0xFF5E35B1), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u77_l5"),
                PathNode("u77_n6", "Kuis Cerita Bab 77", Color(0xFF5E35B1), NodeIconType.BOOK, isCompleted = false, lessonId = "u77_l1"),
                PathNode("u77_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u77_l1"),
                PathNode("u77_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u77_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u77_l1",
                    title = "Fondasi Kosakata Inti Bab 77",
                    subtitle = "Kosakata 厕所, 超过, 乘坐, dan 重新",
                    grammarNote = "Skala sistem & pemulihan teknis: 厕所 (cèsuǒ - toilet), 超过 (chāoguò - melampaui/melebihi), 乘坐 (chéngzuò - naik kendaraan), 重新 (chóngxīn - mengulang dari awal).",
                    newWords = listOf(
                        Word("w77_1", "厕所", "cèsuǒ", "Toilet / kamar kecil", "Fasilitas", "这座机场的智能厕所非常干净整洁。", "Zhèzuò jīchǎng de zhìnéng cèsuǒ fēicháng gānjìng zhěngjié.", "Kamar kecil pintar di bandara ini sangat bersih."),
                        Word("w77_2", "超过", "chāoguò", "Melampaui / melebihi", "Kuantitas", "这款智能软件的用户已经超过一百万。", "Zhèkuǎn zhìnéng ruǎnjiàn de yònghù yǐjīng chāoguò yìbǎiwàn.", "Pengguna aplikasi pintar ini sudah melampaui satu juta."),
                        Word("w77_3", "乘坐", "chéngzuò", "Naik kendaraan", "Transportasi", "现在乘坐高铁只要手机扫码就可以。", "Xiànzài chéngzuò gāotiě zhǐyào shǒujī sǎomǎ jiù kěyǐ.", "Naik kereta cepat kini cukup memindai kode di ponsel."),
                        Word("w77_4", "重新", "chóngxīn", "Ulang dari awal", "Teknis", "电脑突然死机了请重新启动系统。", "Diànnǎo tūrán sǐjī le qǐng chóngxīn qǐdòng xìtǒng.", "Komputer mendadak macet, silakan nyalakan ulang sistem.")
                    ),
                    exercises = bab77Stage1Part1Exercises,
                    exercisesPart1 = bab77Stage1Part1Exercises,
                    exercisesPart2 = bab77Stage1Part2Exercises
                ),
                Lesson(
                    id = "u77_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 77",
                    subtitle = "Kosakata 打扰, 地址, 动作, dan 鼓励",
                    grammarNote = "Etika digital & interaksi cerdas: 打扰 (dǎrǎo - mengganggu), 地址 (dìzhǐ - alamat), 动作 (dòngzuò - gerakan/aksi), 鼓励 (gǔlì - mendorong/menyemangati).",
                    newWords = listOf(
                        Word("w77_5", "打扰", "dǎrǎo", "Mengganggu", "Etika", "开会时请把手机静音免得打扰大家。", "Kāihuì shí qǐng bǎ shǒujī jìngyīn miǎnde dǎrǎo dàjiā.", "Saat rapat harap senyapkan ponsel agar tidak mengganggu."),
                        Word("w77_6", "地址", "dìzhǐ", "Alamat", "Data", "网购下单前请仔细核对收货地址。", "Wǎnggòu xiàdān qián qǐng zǐxì héduì shōuhuò dìzhǐ.", "Sebelum memesan online harap periksa alamat pengiriman."),
                        Word("w77_7", "动作", "dòngzuò", "Gerakan / aksi", "Teknologi", "这台智能机器人能准确模仿人类动作。", "Zhètái zhìnéng jīqìrén néng zhǔnquè mófǎng rénlèi dòngzuò.", "Robot pintar ini mampu meniru gerakan manusia akurat."),
                        Word("w77_8", "鼓励", "gǔlì", "Mendorong / menyemangati", "Sikap", "公司非常鼓励员工学习新的电脑技术。", "Gōngsī fēicháng gǔlì yuángōng xuéxí xīn de diànnǎo jìshù.", "Perusahaan mendorong karyawan belajar teknologi komputer baru.")
                    ),
                    exercises = bab77Stage2Part1Exercises,
                    exercisesPart1 = bab77Stage2Part1Exercises,
                    exercisesPart2 = bab77Stage2Part2Exercises
                ),
                Lesson(
                    id = "u77_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 77",
                    subtitle = "Kosakata 活泼, 开玩笑, 例如, dan 例子",
                    grammarNote = "Ilustrasi konsep & gaya komunikasi: 活泼 (huópō - lincah/ceria), 开玩笑 (kāi wánxiào - bercanda), 例如 (lìrú - misalnya), 例子 (lìzi - contoh/teladan).",
                    newWords = listOf(
                        Word("w77_9", "活泼", "huópō", "Lincah / ceria", "Desain", "这款儿童应用的界面风格活泼可爱。", "Zhèkuǎn értóng yìngyòng de jièmiàn fēnggé huópō kě'ài.", "Gaya antarmuka aplikasi anak ini ceria dan menggemaskan."),
                        Word("w77_10", "开玩笑", "kāi wánxiào", "Bercanda / bergurau", "Komunikasi", "别紧张他只是跟你开玩笑而已。", "Bié jǐnzhāng tā zhǐshì gēn nǐ kāi wánxiào éryǐ.", "Jangan tegang, dia hanya bercanda denganmu saja."),
                        Word("w77_11", "例如", "lìrú", "Misalnya / contohnya", "Penjelasan", "智能设备很多例如手机和智能手表。", "Zhìnéng shèbèi hěn duō lìrú shǒujī hé zhìnéng shǒubiǎo.", "Perangkat pintar banyak, misalnya ponsel dan jam pintar."),
                        Word("w77_12", "例子", "lìzi", "Contoh / teladan", "Edukasi", "老师用一个生动的例子解释数据原理。", "Lǎoshī yòng yíge shēngdòng de lìzi jiěshì shùjù yuánlǐ.", "Guru memakai contoh konkret menjelaskan prinsip data.")
                    ),
                    exercises = bab77Stage3Part1Exercises,
                    exercisesPart1 = bab77Stage3Part1Exercises,
                    exercisesPart2 = bab77Stage3Part2Exercises
                ),
                Lesson(
                    id = "u77_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 77",
                    subtitle = "Kosakata 馒头, 讨厌, 童年, dan 一切",
                    grammarNote = "Keseharian & pengalaman pengguna: 馒头 (mántou - roti kukus), 讨厌 (tǎoyàn - tidak suka/menyebalkan), 童年 (tóngnián - masa kecil), 一切 (yíqiè - semuanya).",
                    newWords = listOf(
                        Word("w77_13", "馒头", "mántou", "Roti kukus / mantou", "Makanan", "在北方许多人喜欢吃热乎的白馒头。", "Zài běifāng xǔduō rén xǐhuan chī rèhu de bái mántou.", "Di utara banyak orang suka makan mantou hangat."),
                        Word("w77_14", "讨厌", "tǎoyàn", "Tidak suka / menyebalkan", "Emosi", "上网时我最讨厌突然弹出的广告。", "Shàngwǎng shí wǒ zuì tǎoyàn tūrán tánchū de guǎnggào.", "Saat daring saya paling tidak suka iklan pop-up mendadak."),
                        Word("w77_15", "童年", "tóngnián", "Masa kecil", "Memori", "这个电子相册保存了美好童年回忆。", "Zhège diànzǐ xiàngcè bǎocún le měihǎo tóngnián huíyì.", "Album foto digital ini menyimpan kenangan masa kecil."),
                        Word("w77_16", "一切", "yíqiè", "Semuanya / segala sesuatu", "Kata Ganti", "系统修复以后电脑的一切恢复正常。", "Xìtǒng xiūfù yǐhòu diànnǎo de yíqiè huīfù zhèngcháng.", "Setelah sistem diperbaiki semuanya kembali normal.")
                    ),
                    exercises = bab77Stage4Part1Exercises,
                    exercisesPart1 = bab77Stage4Part1Exercises,
                    exercisesPart2 = bab77Stage4Part2Exercises
                ),
                Lesson(
                    id = "u77_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 77",
                    subtitle = "Kosakata 月饼, 暂停, 证件, dan 装",
                    grammarNote = "Kontrol media, identitas & instalasi: 月饼 (yuèbing - kue bulan), 暂停 (zàntíng - menjeda), 证件 (zhèngjiàn - kartu identitas), 装 (zhuāng - memasang/memuat).",
                    newWords = listOf(
                        Word("w77_17", "月饼", "yuèbing", "Kue bulan", "Budaya", "中秋节晚上全家人一起赏月吃月饼。", "Zhōngqiūjié wǎnshang quánjiārén yìqǐ shǎngyuè chī yuèbing.", "Malam Festival Pertengahan Musim Gugur keluarga makan kue bulan."),
                        Word("w77_18", "暂停", "zàntíng", "Menjeda / henti sementara", "Teknis", "请先暂停视频播放我记一下重点。", "Qǐng xiān zàntíng shìpín bōfàng wǒ jì yíxià zhòngdiǎn.", "Tolong jeda dulu pemutaran video, saya catat poin penting."),
                        Word("w77_19", "证件", "zhèngjiàn", "Kartu identitas / dokumen", "Administrasi", "坐飞机出行时请保管好证件和机票。", "Zuò fēijī chūxíng shí qǐng bǎoguǎn hǎo zhèngjiàn hé jīpiào.", "Saat naik pesawat harap simpan baik-baik kartu ID dan tiket."),
                        Word("w77_20", "装", "zhuāng", "Memasang / memuat", "Teknis", "这台新电脑上我装了办公软件。", "Zhètái xīn diànnǎo shang wǒ zhuāng le bàngōng ruǎnjiàn.", "Di komputer baru ini saya sudah memasang perangkat lunak kantor.")
                    ),
                    exercises = bab77Stage5Part1Exercises,
                    exercisesPart1 = bab77Stage5Part1Exercises,
                    exercisesPart2 = bab77Stage5Part2Exercises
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
                PathNode("u78_n1", "Sarjana, Siar & Bepergian", Color(0xFFE53935), NodeIconType.CAP, isCompleted = false, lessonId = "u78_l1"),
                PathNode("u78_n2", "Maaf, Pembaca & Terbit", Color(0xFFE53935), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u78_l2"),
                PathNode("u78_n3", "Penonton, Radio & Tren", Color(0xFFE53935), NodeIconType.CAP, isCompleted = false, lessonId = "u78_l3"),
                PathNode("u78_n4", "Tuan, Meriah & Pendengar", Color(0xFFE53935), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u78_l4"),
                PathNode("u78_n5", "Aroma, Majalah & Soroti", Color(0xFFE53935), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u78_l5"),
                PathNode("u78_n6", "Kuis Cerita Bab 78", Color(0xFFE53935), NodeIconType.BOOK, isCompleted = false, lessonId = "u78_l1"),
                PathNode("u78_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u78_l1"),
                PathNode("u78_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u78_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u78_l1",
                    title = "Fondasi Kosakata Inti Bab 78",
                    subtitle = "Kosakata 本科, 播放, 不满, dan 出行",
                    grammarNote = "Jurnalisme & penyiaran: 本科 (běnkē - sarjana S1), 播放 (bōfàng - menyiarkan/memutar), 不满 (bùmǎn - tidak puas), 出行 (chūxíng - bepergian).",
                    newWords = listOf(
                        Word("w78_1", "本科", "běnkē", "Program sarjana S1", "Akademik", "她大学本科学的专业是新闻传播。", "Tā dàxué běnkē xué de zhuānyè shì xīnwén chuánbō.", "Jurusan sarjana S1 yang dia ambil adalah jurnalistik."),
                        Word("w78_2", "播放", "bōfàng", "Menyiarkan / memutar", "Media", "电视台今晚八点准时播放纪录片。", "Diànshìtái jīnwǎn bādiǎn zhǔnshí bōfàng jìlùpiàn.", "TV malam ini pukul delapan menyiarkan dokumenter."),
                        Word("w78_3", "不满", "bùmǎn", "Tidak puas", "Opini", "部分观众对节目推迟播出表示不满。", "Bùfen guānzhòng duì jiémù tuīchí bōchū biǎoshì bùmǎn.", "Sebagian penonton tidak puas atas penundaan acara."),
                        Word("w78_4", "出行", "chūxíng", "Bepergian", "Mobilitas", "早间新闻提醒市民出行注意天气。", "Zǎojiān xīnwén tíxǐng shìmín chūxíng zhùyì tiānqì.", "Berita pagi mengingatkan warga cek cuaca saat bepergian.")
                    ),
                    exercises = bab78Stage1Part1Exercises,
                    exercisesPart1 = bab78Stage1Part1Exercises,
                    exercisesPart2 = bab78Stage1Part2Exercises
                ),
                Lesson(
                    id = "u78_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 78",
                    subtitle = "Kosakata 道, 道歉, 读者, dan 发出",
                    grammarNote = "Etika redaksi & publikasi: 道 (dào - jalan/satuan), 道歉 (dàoqiàn - meminta maaf), 读者 (dúzhě - pembaca), 发出 (fāchū - mengirim/mengeluarkan).",
                    newWords = listOf(
                        Word("w78_5", "道", "dào", "Jalan / satuan berkas", "Satuan", "雨停以后天空中出现了一道彩虹。", "Yǔtíng yǐhòu tiānkōng zhōng chūxiàn le yí dào cǎihóng.", "Setelah hujan reda muncul seberkas pelangi di langit."),
                        Word("w78_6", "道歉", "dàoqiàn", "Meminta maaf", "Etika", "报社就印刷失误向读者诚恳道歉。", "Bàoshè jiù yìnshuā shīwù xiàng dúzhě chéngkěn dàoqiàn.", "Redaksi koran meminta maaf tulus atas kesalahan cetak."),
                        Word("w78_7", "读者", "dúzhě", "Pembaca", "Media", "这份报纸的评论专栏很受读者欢迎。", "Zhèfèn bàozhǐ de pínglùn zhuānlán hěn shòu dúzhě huānyíng.", "Kolom opini koran ini sangat disukai para pembaca."),
                        Word("w78_8", "发出", "fāchū", "Mengirim / mengeluarkan", "Publikasi", "气象台向全市居民发出了暴雨预警。", "Qìxiàngtái xiàng quánshì jūmín fāchū le bàoyǔ yùjǐng.", "Badan meteorologi mengeluarkan peringatan hujan lebat.")
                    ),
                    exercises = bab78Stage2Part1Exercises,
                    exercisesPart1 = bab78Stage2Part1Exercises,
                    exercisesPart2 = bab78Stage2Part2Exercises
                ),
                Lesson(
                    id = "u78_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 78",
                    subtitle = "Kosakata 观众, 广播, 流行, dan 目的地",
                    grammarNote = "Penyiaran & tren populer: 观众 (guānzhòng - penonton), 广播 (guǎngbō - siaran radio), 流行 (liúxíng - populer/tren), 目的地 (mùdìdì - destinasi).",
                    newWords = listOf(
                        Word("w78_9", "观众", "guānzhòng", "Penonton / hadirin", "Media", "今晚的演出精彩极了观众纷纷鼓掌。", "Jīnwǎn de yǎnchū jīngcǎi jíle guānzhòng fēnfēn gǔzhǎng.", "Pertunjukan malam ini memukau, penonton bertepuk tangan."),
                        Word("w78_10", "广播", "guǎngbō", "Siaran radio", "Media", "每天早上开车时他都收听交通广播。", "Měitiān zǎoshang kāichē shí tā dōu shōutīng jiāotōng guǎngbō.", "Tiap pagi menyetir dia mendengarkan siaran lalu lintas."),
                        Word("w78_11", "流行", "liúxíng", "Populer / tren", "Budaya", "这首新歌最近在年轻人中非常流行。", "Zhèshǒu xīngē zuìjìn zài niánqīngrén zhōng fēicháng liúxíng.", "Lagu baru ini sedang sangat populer di kalangan muda."),
                        Word("w78_12", "目的地", "mùdìdì", "Destinasi / tujuan", "Wisata", "据旅游杂志报道这座古城是热门目的地。", "Jù lǚyóu zázhì bàodào zhèzuò gǔchéng shì rèmén mùdìdì.", "Menurut majalah wisata kota kuno ini destinasi favorit.")
                    ),
                    exercises = bab78Stage3Part1Exercises,
                    exercisesPart1 = bab78Stage3Part1Exercises,
                    exercisesPart2 = bab78Stage3Part2Exercises
                ),
                Lesson(
                    id = "u78_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 78",
                    subtitle = "Kosakata 难道, 男士, 热闹, dan 听众",
                    grammarNote = "Retorika & audiens siaran: 难道 (nándào - mungkinkah/masakan), 男士 (nánshì - pria/tuan), 热闹 (rènao - ramai/meriah), 听众 (tīngzhòng - pendengar).",
                    newWords = listOf(
                        Word("w78_13", "难道", "nándào", "Mungkinkah / masakan", "Retorika", "难道你还没看到今天的头条新闻吗？", "Nándào nǐ hái méi kàndào jīntiān de tóutiáo xīnwén ma?", "Mungkinkah kamu belum melihat berita utama hari ini?"),
                        Word("w78_14", "男士", "nánshì", "Pria / tuan", "Sapaan", "那位穿蓝色西装的男士是新闻主播。", "Nàwèi chuān lánsè xīzhuāng de nánshì shì xīnwén zhǔbō.", "Tuan berjas biru itu adalah pembawa acara berita."),
                        Word("w78_15", "热闹", "rènao", "Ramai / meriah", "Suasana", "今晚文化节的商业街显得格外热闹。", "Jīnwǎn wénhuàjié de shāngyèjiē xiǎnde géwài rènao.", "Malam ini jalan utama festival budaya sangat meriah."),
                        Word("w78_16", "听众", "tīngzhòng", "Pendengar", "Media", "电台主持人热情接听听众的电话。", "Diàntái zhǔchírén rèqíng jiētīng tīngzhòng de diànhuà.", "Penyiar radio ramah menyambut telepon para pendengar.")
                    ),
                    exercises = bab78Stage4Part1Exercises,
                    exercisesPart1 = bab78Stage4Part1Exercises,
                    exercisesPart2 = bab78Stage4Part2Exercises
                ),
                Lesson(
                    id = "u78_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 78",
                    subtitle = "Kosakata 闻, 杂志, 指出, dan 纸巾",
                    grammarNote = "Media cetak & analisis berita: 闻 (wén - mencium aroma), 杂志 (zázhì - majalah), 指出 (zhǐchū - menunjukkan/menyoroti), 纸巾 (zhǐjīn - tisu kertas).",
                    newWords = listOf(
                        Word("w78_17", "闻", "wén", "Mencium aroma", "Indra", "一进门我就闻到了香浓的咖啡味。", "Yī jìnmén wǒ jiù wén dào le xiāngnóng de kāfēiwèi.", "Begitu masuk pintu saya langsung mencium harum kopi."),
                        Word("w78_18", "杂志", "zázhì", "Majalah", "Media", "我每个月都订阅科技和财经杂志。", "Wǒ měigèyuè dōu dìngyuè kējì hé cáijīng zázhì.", "Tiap bulan saya berlangganan majalah sains dan ekonomi."),
                        Word("w78_19", "指出", "zhǐchū", "Menunjukkan / menyoroti", "Opini", "专家在采访中指出保护数据很重要。", "Zhuānjiā zài cǎifǎng zhōng zhǐchū bǎohù shùjù hěn zhòngyào.", "Pakar menyoroti pentingnya perlindungan data pribadi."),
                        Word("w78_20", "纸巾", "zhǐjīn", "Tisu / serbet kertas", "Benda", "餐桌上已经放好了一盒干净的纸巾。", "Cānzhuō shang yǐjīng fànghǎo le yìhé gānjìng de zhǐjīn.", "Di meja makan sudah tersedia sekotak tisu bersih.")
                    ),
                    exercises = bab78Stage5Part1Exercises,
                    exercisesPart1 = bab78Stage5Part1Exercises,
                    exercisesPart2 = bab78Stage5Part2Exercises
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
                PathNode("u79_n1", "Hebat, Terkejut & Bumi", Color(0xFF1E88E5), NodeIconType.CAP, isCompleted = false, lessonId = "u79_l1"),
                PathNode("u79_n2", "Fondasi & Teknologi", Color(0xFF1E88E5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u79_l2"),
                PathNode("u79_n3", "Iptek, Sains & Luar Biasa", Color(0xFF1E88E5), NodeIconType.CAP, isCompleted = false, lessonId = "u79_l3"),
                PathNode("u79_n4", "Jumlah, Luncur & Seru", Color(0xFF1E88E5), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u79_l4"),
                PathNode("u79_n5", "Rinci, Surya & Batas", Color(0xFF1E88E5), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u79_l5"),
                PathNode("u79_n6", "Kuis Cerita Bab 79", Color(0xFF1E88E5), NodeIconType.BOOK, isCompleted = false, lessonId = "u79_l1"),
                PathNode("u79_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u79_l1"),
                PathNode("u79_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u79_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u79_l1",
                    title = "Fondasi Kosakata Inti Bab 79",
                    subtitle = "Kosakata 棒, 吃惊, 地球, dan 反对",
                    grammarNote = "Eksplorasi & reaksi ilmiah: 棒 (bàng - hebat/luar biasa), 吃惊 (chījīng - terkejut), 地球 (dìqiú - bumi), 反对 (fǎnduì - menentang).",
                    newWords = listOf(
                        Word("w79_1", "棒", "bàng", "Hebat / luar biasa", "Evaluasi", "你们团队提出的实验创意真是太棒了。", "Nǐmen tuánduì tíchū de shíyàn chuàngyì zhēnshì tài bàng le.", "Gagasan eksperimen tim kalian luar biasa sekali."),
                        Word("w79_2", "吃惊", "chījīng", "Terkejut", "Emosi", "这个实验结果让大家十分吃惊。", "Zhège shíyàn jiéguǒ ràng dàjiā shífēn chījīng.", "Hasil eksperimen ini membuat semua peneliti terkejut."),
                        Word("w79_3", "地球", "dìqiú", "Bumi", "Sains", "保护地球生态环境是全人类的责任。", "Bǎohù dìqiú shēngtài huánjìng shì quánrénlèi de zérèn.", "Melindungi lingkungan bumi adalah tanggung jawab bersama."),
                        Word("w79_4", "反对", "fǎnduì", "Menentang", "Sikap", "科学家们坚决反对破坏自然生态。", "Kēxuéjiāmen jiānjué fǎnduì pòhuài zìrán shēngtài.", "Para ilmuwan menentang keras perusakan alam.")
                    ),
                    exercises = bab79Stage1Part1Exercises,
                    exercisesPart1 = bab79Stage1Part1Exercises,
                    exercisesPart2 = bab79Stage1Part2Exercises
                ),
                Lesson(
                    id = "u79_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 79",
                    subtitle = "Kosakata 挂, 基本上, 基础, dan 技术",
                    grammarNote = "Fondasi & teknologi terapan: 挂 (guà - menggantung), 基本上 (jīběnshàng - pada dasarnya), 基础 (jīchǔ - dasar/fondasi), 技术 (jìshù - teknologi).",
                    newWords = listOf(
                        Word("w79_5", "挂", "guà", "Menggantung", "Tindakan", "实验室的墙上挂着一幅星空图。", "Shíyànshì de qiáng shang guàzhe yìfú xīngkōngtú.", "Di dinding lab terpasang sebuah peta langit berbintang."),
                        Word("w79_6", "基本上", "jīběnshàng", "Pada dasarnya", "Adverbia", "新设备的第一阶段测试基本上完成了。", "Xīn shèbèi de dì-yī jiēduàn cèshì jīběnshàng wánchéng le.", "Uji coba tahap pertama perangkat baru pada dasarnya selesai."),
                        Word("w79_7", "基础", "jīchǔ", "Dasar / fondasi", "Ilmu", "数学和物理是科学研究的重要基础。", "Shùxué hé wùlǐ shì kēxué yánjiū de zhòngyào jīchǔ.", "Matematika dan fisika adalah fondasi penting riset sains."),
                        Word("w79_8", "技术", "jìshù", "Teknologi", "Iptek", "这项新技术不仅节能而且非常环保。", "Zhèxiàng xīn jìshù bùjǐn jiénéng érqiě fēicháng huánbǎo.", "Teknologi baru ini hemat energi sekaligus ramah lingkungan.")
                    ),
                    exercises = bab79Stage2Part1Exercises,
                    exercisesPart1 = bab79Stage2Part1Exercises,
                    exercisesPart2 = bab79Stage2Part2Exercises
                ),
                Lesson(
                    id = "u79_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 79",
                    subtitle = "Kosakata 考生, 科技, 科学, dan 厉害",
                    grammarNote = "Sains & metodologi: 考生 (kǎoshēng - peserta ujian), 科技 (kējì - sains & teknologi), 科学 (kēxué - sains/ilmiah), 厉害 (lìhai - hebat/dahsyat).",
                    newWords = listOf(
                        Word("w79_9", "考生", "kǎoshēng", "Peserta ujian", "Akademik", "所有考生按顺序安静地进入考场。", "Suǒyǒu kǎoshēng àn shùnxù ānjìng de jìnrù kǎochǎng.", "Semua peserta ujian memasuki ruang dengan tertib."),
                        Word("w79_10", "科技", "kējì", "Sains & teknologi", "Iptek", "现代科技创新推动了社会快速进步。", "Xiàndài kējì chuàngxīn tuīdòng le shèhuì kuàisù jìnbù.", "Inovasi iptek modern mendorong kemajuan masyarakat pesat."),
                        Word("w79_11", "科学", "kēxué", "Sains / ilmiah", "Iptek", "科学的学习方法能提高记忆效率。", "Kēxué de xuéxí fāngfǎ néng tígāo jìyì xiàolǜ.", "Metode belajar ilmiah meningkatkan efisiensi ingatan."),
                        Word("w79_12", "厉害", "lìhai", "Hebat / dahsyat", "Evaluasi", "这位年轻工程师真厉害一天写出程序。", "Zhèwèi niánqīng gōngchéngshī zhēn lìhai yìtiān xiěchū chéngxù.", "Insinyur muda ini hebat, sehari sudah menulis program.")
                    ),
                    exercises = bab79Stage3Part1Exercises,
                    exercisesPart1 = bab79Stage3Part1Exercises,
                    exercisesPart2 = bab79Stage3Part2Exercises
                ),
                Lesson(
                    id = "u79_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 79",
                    subtitle = "Kosakata 数量, 说法, 推出, dan 无聊",
                    grammarNote = "Data, argumen & peluncuran produk: 数量 (shùliàng - jumlah/kuantitas), 说法 (shuōfǎ - pernyataan), 推出 (tuīchū - meluncurkan), 无聊 (wúliáo - membosankan).",
                    newWords = listOf(
                        Word("w79_13", "数量", "shùliàng", "Jumlah / kuantitas", "Data", "今年申请的科技专利数量大幅增长。", "Jīnnián shēnqǐng de kējì zhuānlì shùliàng dàfú zēngzhǎng.", "Jumlah paten teknologi tahun ini meningkat pesat."),
                        Word("w79_14", "说法", "shuōfǎ", "Pernyataan / pendapat", "Opini", "那种说法没有科学依据不能随便相信。", "Nàzhǒng shuōfǎ méiyǒu kēxué yījù bùnéng suíbiàn xiāngxìn.", "Pernyataan itu tanpa dasar ilmiah, jangan asal percaya."),
                        Word("w79_15", "推出", "tuīchū", "Meluncurkan", "Inovasi", "公司正式推出了新一代节能汽车。", "Gōngsī zhèngshì tuīchū le xīn yídài jiénéng qìchē.", "Perusahaan meluncurkan mobil hemat energi generasi baru."),
                        Word("w79_16", "无聊", "wúliáo", "Membosankan", "Perasaan", "这些动手科学实验一点也不无聊。", "Zhèxiē dòngshǒu kēxué shíyàn yìdiǎn yěbù wúliáo.", "Eksperimen sains praktis ini sama sekali tidak membosankan.")
                    ),
                    exercises = bab79Stage4Part1Exercises,
                    exercisesPart1 = bab79Stage4Part1Exercises,
                    exercisesPart2 = bab79Stage4Part2Exercises
                ),
                Lesson(
                    id = "u79_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 79",
                    subtitle = "Kosakata 现有, 详细, 阳光, dan 以内",
                    grammarNote = "Dokumentasi riset & energi bersih: 现有 (xiànyǒu - yang ada saat ini), 详细 (xiángxì - rinci/detail), 阳光 (yángguāng - sinar matahari), 以内 (yǐnèi - dalam batas).",
                    newWords = listOf(
                        Word("w79_17", "现有", "xiànyǒu", "Yang ada saat ini", "Sumber Daya", "我们要充分利用现有的实验设备。", "Wǒmen yào chōngfèn lìyòng xiànyǒu de shíyàn shèbèi.", "Kita perlu manfaatkan optimal peralatan lab yang ada."),
                        Word("w79_18", "详细", "xiángxì", "Rinci / detail", "Sifat", "研究员详细记录了实验的每个步骤。", "Yánjiūyuán xiángxì jìlù le shíyàn de měige bùzhòu.", "Peneliti mencatat setiap langkah eksperimen dengan rinci."),
                        Word("w79_19", "阳光", "yángguāng", "Sinar matahari", "Energi", "太阳能板能把阳光转化为清洁电能。", "Tàiyángnéngbǎn néng bǎ yángguāng zhuǎnhuà wéi qīngjié diànnéng.", "Panel surya mengubah sinar matahari jadi listrik bersih."),
                        Word("w79_20", "以内", "yǐnèi", "Dalam batas / di dalam", "Batasan", "这个程序能在一分钟以内完成计算。", "Zhège chéngxù néng zài yìfēnzhōng yǐnèi wánchéng jìsuàn.", "Program ini menyelesaikan hitungan dalam satu menit.")
                    ),
                    exercises = bab79Stage5Part1Exercises,
                    exercisesPart1 = bab79Stage5Part1Exercises,
                    exercisesPart2 = bab79Stage5Part2Exercises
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
                PathNode("u80_n1", "Pabrik, Bawah & Di Atas", Color(0xFFFB8C00), NodeIconType.CAP, isCompleted = false, lessonId = "u80_l1"),
                PathNode("u80_n2", "Akumulasi, BBM & SPBU", Color(0xFFFB8C00), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u80_l2"),
                PathNode("u80_n3", "Udara, Tenaga & Dapatkah", Color(0xFFFB8C00), NodeIconType.CAP, isCompleted = false, lessonId = "u80_l3"),
                PathNode("u80_n4", "Gas, Jembatan & Polusi", Color(0xFFFB8C00), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u80_l4"),
                PathNode("u80_n5", "Bangun, Servis & Antarkota", Color(0xFFFB8C00), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u80_l5"),
                PathNode("u80_n6", "Kuis Cerita Bab 80", Color(0xFFFB8C00), NodeIconType.BOOK, isCompleted = false, lessonId = "u80_l1"),
                PathNode("u80_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u80_l1"),
                PathNode("u80_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u80_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u80_l1",
                    title = "Fondasi Kosakata Inti Bab 80",
                    subtitle = "Kosakata 厂, 底下, 高于, dan 工厂",
                    grammarNote = "Industri & standar efisiensi: 厂 (chǎng - pabrik/instalasi), 底下 (dǐxia - di bawah), 高于 (gāoyú - lebih tinggi dari), 工厂 (gōngchǎng - pabrik).",
                    newWords = listOf(
                        Word("w80_1", "厂", "chǎng", "Pabrik / instalasi", "Industri", "郊区这座发电厂提供清洁电力。", "Jiāoqū zhèzuò fādiànchǎng tígōng qīngjié diànlì.", "Pembangkit listrik di pinggir kota memasok listrik bersih."),
                        Word("w80_2", "底下", "dǐxia", "Di bawah", "Lokasi", "这座大桥底下是河道和绿道。", "Zhèzuò dàqiáo dǐxia shì hédào hé lǜdào.", "Di bawah jembatan besar ini terdapat sungai dan jalur hijau."),
                        Word("w80_3", "高于", "gāoyú", "Lebih tinggi dari", "Perbandingan", "这台新机器的效率远高于标准。", "Zhètái xīn jīqì de xiàolǜ yuǎn gāoyú biāozhǔn.", "Efisiensi mesin baru ini jauh melampaui standar."),
                        Word("w80_4", "工厂", "gōngchǎng", "Pabrik", "Industri", "这座现代工厂使用太阳能运行。", "Zhèzuò xiàndài gōngchǎng shǐyòng tàiyángnéng yùnxíng.", "Pabrik modern ini beroperasi memakai tenaga surya.")
                    ),
                    exercises = bab80Stage1Part1Exercises,
                    exercisesPart1 = bab80Stage1Part1Exercises,
                    exercisesPart2 = bab80Stage1Part2Exercises
                ),
                Lesson(
                    id = "u80_l2",
                    title = "Ekspansi Konteks & Kolokasi Bab 80",
                    subtitle = "Kosakata 功课, 积累, 加油, dan 加油站",
                    grammarNote = "Persiapan teknis & energi kendaraan: 功课 (gōngkè - tugas pelajaran), 积累 (jīlěi - mengakumulasi), 加油 (jiāyóu - isi BBM / semangat), 加油站 (jiāyóuzhàn - pom bensin).",
                    newWords = listOf(
                        Word("w80_5", "功课", "gōngkè", "Tugas pelajaran", "Belajar", "动工前工程师们做足了技术功课。", "Dònggōng qián gōngchéngshīmen zuòzú le jìshù gōngkè.", "Sebelum proyek dimulai teknisi menyiapkan riset matang."),
                        Word("w80_6", "积累", "jīlěi", "Mengakumulasi", "Pengembangan", "多年积累的工程经验十分宝贵。", "Duōnián jīlěi de gōngchéng jīngyàn shífēn bǎoguì.", "Pengalaman rekayasa bertahun-tahun sangat berharga."),
                        Word("w80_7", "加油", "jiāyóu", "Isi BBM / semangat", "Energi", "大家一起为团队加油按时完工。", "Dàjiā yìqǐ wèi tuánduì jiāyóu ànshí wángōng.", "Semua memberi semangat tim menuntaskan proyek tepat waktu."),
                        Word("w80_8", "加油站", "jiāyóuzhàn", "Pom bensin / SPBU", "Fasilitas", "高速路口附近有加油站和充电设施。", "Gāosù lùkǒu fùjìn yǒu jiāyóuzhàn hé chōngdiàn shèshī.", "Dekat gerbang tol ada SPBU dan stasiun pengisian listrik.")
                    ),
                    exercises = bab80Stage2Part1Exercises,
                    exercisesPart1 = bab80Stage2Part1Exercises,
                    exercisesPart2 = bab80Stage2Part2Exercises
                ),
                Lesson(
                    id = "u80_l3",
                    title = "Aplikasi Kalimat & Wacana Bab 80",
                    subtitle = "Kosakata 叫作, 空气, 力气, dan 能否",
                    grammarNote = "Definisi teknis & kelayakan proyek: 叫作 (jiàozuò - disebut/dinamakan), 空气 (kōngqì - udara), 力气 (lìqi - tenaga fisik), 能否 (néngfǒu - dapatkah/apakah bisa).",
                    newWords = listOf(
                        Word("w80_9", "叫作", "jiàozuò", "Disebut / dinamakan", "Definisi", "风能和太阳能叫作清洁能源。", "Fēngnéng hé tàiyángnéng jiàozuò qīngjié néngyuán.", "Energi angin dan surya disebut energi bersih."),
                        Word("w80_10", "空气", "kōngqì", "Udara / atmosfer", "Lingkungan", "城市绿化改善后空气越来越清新。", "Chéngshì lǜhuà gǎishàn hòu kōngqì yuèláiyuè qīngxīn.", "Setelah penghijauan kota udara kian segar."),
                        Word("w80_11", "力气", "lìqi", "Tenaga fisik", "Fisik", "自动起重机器为工人省下许多力气。", "Zìdòng qǐzhòng jīqì wèi gōngrén shěngxià xǔduō lìqi.", "Mesin angkat otomatis menghemat banyak tenaga pekerja."),
                        Word("w80_12", "能否", "néngfǒu", "Apakah bisa / dapatkah", "Tanya", "请问这座新大桥能否按期通车？", "Qǐngwèn zhèzuò xīn dàqiáo néngfǒu ànqī tōngchē?", "Dapatkah jembatan baru ini dibuka sesuai jadwal?")
                    ),
                    exercises = bab80Stage3Part1Exercises,
                    exercisesPart1 = bab80Stage3Part1Exercises,
                    exercisesPart2 = bab80Stage3Part2Exercises
                ),
                Lesson(
                    id = "u80_l4",
                    title = "Pendalaman Nuansa & Struktur Bab 80",
                    subtitle = "Kosakata 气, 桥, 受不了, dan 污染",
                    grammarNote = "Infrastruktur & perlindungan lingkungan: 气 (qì - udara/gas/napas), 桥 (qiáo - jembatan), 受不了 (shòubuliǎo - tak tahan), 污染 (wūrǎn - polusi/mencemari).",
                    newWords = listOf(
                        Word("w80_13", "气", "qì", "Udara / gas / napas", "Fisika", "自行车轮胎没气了去前面打气。", "Zìxíngchē lúntāi méi qì le qù qiánmiàn dǎqì.", "Ban sepeda kurang angin, mari pompa di depan."),
                        Word("w80_14", "桥", "qiáo", "Jembatan", "Infrastruktur", "这座现代大桥牢固连接河岸两边。", "Zhèzuò xiàndài dàqiáo láogù liánjiē hé'àn liǎngbiān.", "Jembatan modern ini menghubungkan kedua sisi sungai."),
                        Word("w80_15", "受不了", "shòubuliǎo", "Tak tahan", "Ekspresi", "外面噪音太大实在让人受不了。", "Wàimiàn zàoyīn tàidà shízài ràng rén shòubuliǎo.", "Kebisingan di luar terlalu keras hingga tak tertahankan."),
                        Word("w80_16", "污染", "wūrǎn", "Polusi / mencemari", "Lingkungan", "新工厂安装环保设备防止污染。", "Xīn gōngchǎng ānzhuāng huánbǎo shèbèi fángzhǐ wūrǎn.", "Pabrik baru memasang alat hijau mencegah polusi.")
                    ),
                    exercises = bab80Stage4Part1Exercises,
                    exercisesPart1 = bab80Stage4Part1Exercises,
                    exercisesPart2 = bab80Stage4Part2Exercises
                ),
                Lesson(
                    id = "u80_l5",
                    title = "Sintesis & Evaluasi Akhir Bab 80",
                    subtitle = "Kosakata 修, 修理, 愉快, dan 之间",
                    grammarNote = "Pembangunan, perawatan & sinergi: 修 (xiū - membangun/memperbaiki), 修理 (xiūlǐ - memperbaiki/servis), 愉快 (yúkuài - menyenangkan), 之间 (zhījiān - di antara).",
                    newWords = listOf(
                        Word("w80_17", "修", "xiū", "Membangun / memperbaiki", "Konstruksi", "政府为乡村修了宽阔的新公路。", "Zhèngfǔ wèi xiāngcūn xiū le kuānkuò de xīn gōnglù.", "Pemerintah membangun jalan raya baru bagi desa."),
                        Word("w80_18", "修理", "xiūlǐ", "Memperbaiki / servis", "Teknis", "那台故障机器已经被师傅修理好了。", "Nàtái gùzhàng jīqì yǐjīng bèi shīfu xiūlǐ hǎo le.", "Mesin rusak itu sudah diperbaiki tuntas oleh teknisi."),
                        Word("w80_19", "愉快", "yúkuài", "Gembira / menyenangkan", "Emosi", "两个团队之间的项目合作十分愉快。", "Liǎngge tuánduì zhījiān de xiàngmù hézuò shífēn yúkuài.", "Kerja sama proyek antara kedua tim sangat menyenangkan."),
                        Word("w80_20", "之间", "zhījiān", "Di antara", "Relasi", "高铁让两座城市之间的距离变近了。", "Gāotiě ràng liǎngzuò chéngshì zhījiān de jùlí biànjìn le.", "Kereta cepat mendekatkan jarak antara dua kota.")
                    ),
                    exercises = bab80Stage5Part1Exercises,
                    exercisesPart1 = bab80Stage5Part1Exercises,
                    exercisesPart2 = bab80Stage5Part2Exercises
                )
            )
        )
    )
}
