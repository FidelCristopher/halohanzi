package com.example.chineselearning.data.repository

import androidx.compose.ui.graphics.Color
import com.example.chineselearning.data.model.Lesson
import com.example.chineselearning.data.model.NodeIconType
import com.example.chineselearning.data.model.PathNode
import com.example.chineselearning.data.model.UnitCourse
import com.example.chineselearning.data.model.Word

val hsk3Units: List<UnitCourse> by lazy {
    val stories = LearningRepository.stories
    listOf(
        // BAB 31: Keluarga, Pasangan Hidup, Kerabat & Hubungan Sosial (家庭亲属、婚姻配偶与社会人际)
        UnitCourse(
            id = "unit_31",
            unitNumber = 31,
            title = "Keluarga & Relasi Sosial",
            subtitle = "Pasangan hidup, pernikahan, kerabat, tetangga, dan perhatian sesama",
            bannerTitle = "Keluarga & Relasi Sosial",
            emoji = "👨‍👩‍👧‍👦",
            level = "Level 31 (HSK 3)",
            story = stories.getOrElse(30) { stories.first() },
            nodes = listOf(
                PathNode("u31_n1", "Pasangan & Nikah", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u31_l1"),
                PathNode("u31_n2", "Kerabat & Sapaan", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u31_l2"),
                PathNode("u31_n3", "Panggilan Komunitas", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u31_l3"),
                PathNode("u31_n4", "Tetangga & Kebersamaan", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u31_l4"),
                PathNode("u31_n5", "Interaksi & Perhatian", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u31_l5"),
                PathNode("u31_n6", "Kuis Cerita Bab 31", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u31_l1"),
                PathNode("u31_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u31_l1"),
                PathNode("u31_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u31_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u31_l1",
                    title = "Pasangan Hidup & Pernikahan",
                    subtitle = "Kosakata 爱人, 夫妻, 结婚, dan 姐妹",
                    grammarNote = "Predikat pernikahan: '跟 / 和 + Seseorang + 结婚 (jiéhūn - menikah)'. Pasangan hidup: 爱人 (àiren). Pasutri: 夫妻 (fūqī). Saudari perempuan: 姐妹 (jiěmèi).",
                    newWords = listOf(
                        Word("w31_1", "爱人", "àiren", "Pasangan", "Keluarga", "他和爱人感情很好。", "Tā hé àiren gǎnqíng hěn hǎo.", "Dia dan pasangannya memiliki hubungan sangat baik."),
                        Word("w31_2", "夫妻", "fūqī", "Suami istri", "Keluarga", "他们是一对年轻的夫妻。", "Tāmen shì yí duì niánqīng de fūqī.", "Mereka adalah sepasang suami istri muda."),
                        Word("w31_3", "结婚", "jiéhūn", "Menikah", "Keluarga", "我哥哥下个月要结婚了。", "Wǒ gēge xià gè yuè yào jiéhūn le.", "Kakak laki-laki saya bulan depan akan menikah."),
                        Word("w31_4", "姐妹", "jiěmèi", "Saudari perempuan", "Keluarga", "她们俩就像亲姐妹一样。", "Tāmen liǎ jiù xiàng qīn jiěmèi yíyàng.", "Mereka berdua seperti saudara kandung perempuan.")
                    ),
                    exercises = bab31Stage1Part1Exercises,
                    exercisesPart1 = bab31Stage1Part1Exercises,
                    exercisesPart2 = bab31Stage1Part2Exercises
                ),
                Lesson(
                    id = "u31_l2",
                    title = "Kerabat & Sapaan Sopan",
                    subtitle = "Kosakata 阿姨, 叔叔, 大人, dan 老人",
                    grammarNote = "Sapaan kekerabatan dan penghormatan: 阿姨 (āyí - bibi), 叔叔 (shūshu - paman). Klasifikasi usia generasi: 大人 (dàren - orang dewasa) dan 老人 (lǎorén - lansia).",
                    newWords = listOf(
                        Word("w31_5", "阿姨", "āyí", "Bibi / tante", "Keluarga", "阿姨做饭很好吃。", "Āyí zuòfàn hěn hǎochī.", "Bibi memasak sangat enak."),
                        Word("w31_6", "叔叔", "shūshu", "Paman", "Keluarga", "叔叔从国外回来看我们。", "Shūshu cóng guówài huílái kàn wǒmen.", "Paman datang dari luar negeri menjenguk kami."),
                        Word("w31_7", "大人", "dàren", "Orang dewasa", "Sosial", "这个问题连大人都觉得难。", "Zhè gè wèntí lián dàren dōu juéde nán.", "Masalah ini bahkan orang dewasa pun merasa sulit."),
                        Word("w31_8", "老人", "lǎorén", "Orang tua / lansia", "Sosial", "我们要尊敬老人。", "Wǒmen yào zūnjìng lǎorén.", "Kita harus menghormati orang tua.")
                    ),
                    exercises = bab31Stage2Part1Exercises,
                    exercisesPart1 = bab31Stage2Part1Exercises,
                    exercisesPart2 = bab31Stage2Part2Exercises
                ),
                Lesson(
                    id = "u31_l3",
                    title = "Panggilan Komunitas & Gender",
                    subtitle = "Kosakata 男人, 女人, 男生, dan 女生",
                    grammarNote = "Membedakan gender dan generasi: 男人 (nánrén - pria dewasa) vs 女人 (nǚrén - wanita dewasa), 男生 (nánshēng - pelajar cowok) vs 女生 (nǚshēng - pelajar cewek).",
                    newWords = listOf(
                        Word("w31_9", "男人", "nánrén", "Pria dewasa", "Sosial", "那个高个子的男人是谁？", "Nàge gāo gèzi de nánrén shì shéi?", "Pria bertubuh tinggi itu siapa?"),
                        Word("w31_10", "女人", "nǚrén", "Wanita dewasa", "Sosial", "这家店卖女人的衣服。", "Zhè jiā diàn mài nǚrén de yīfu.", "Toko ini menjual pakaian wanita."),
                        Word("w31_11", "男生", "nánshēng", "Siswa laki-laki", "Sekolah", "班里的男生都喜欢踢足球。", "Bān lǐ de nánshēng dōu xǐhuan tī zúqiú.", "Murid-murid laki-laki di kelas suka bermain sepak bola."),
                        Word("w31_12", "女生", "nǚshēng", "Siswi perempuan", "Sekolah", "图书馆里有很多女生在看书。", "Túshūguǎn lǐ yǒu hěn duō nǚshēng zài kànshū.", "Di perpustakaan ada banyak murid perempuan membaca buku.")
                    ),
                    exercises = bab31Stage3Part1Exercises,
                    exercisesPart1 = bab31Stage3Part1Exercises,
                    exercisesPart2 = bab31Stage3Part2Exercises
                ),
                Lesson(
                    id = "u31_l4",
                    title = "Lingkungan Bertetangga & Kebersamaan",
                    subtitle = "Kosakata 邻居, 别人, 咱们, dan 身边",
                    grammarNote = "Pronomina inklusif: 咱们 (zánmen - kita, mencakup lawan bicara). Pronomina pembeda: 别人 (biérén - orang lain). Lokasi personal: 身边 (shēnbiān - di sisi diri). Tetangga: 邻居 (línjū).",
                    newWords = listOf(
                        Word("w31_13", "邻居", "línjū", "Tetangga", "Lingkungan", "我们的邻居非常热情友善。", "Wǒmen de línjū fēicháng rèqíng yǒushàn.", "Tetangga kami sangat hangat dan ramah."),
                        Word("w31_14", "别人", "biérén", "Orang lain", "Kata Ganti", "我们不能随便拿别人的东西。", "Wǒmen bù néng suíbiàn ná biérén de dōngxi.", "Kita tidak boleh sembarangan mengambil barang orang lain."),
                        Word("w31_15", "咱们", "zánmen", "Kita (inklusif)", "Kata Ganti", "咱们一起去吃午饭吧。", "Zánmen yìqǐ qù chī wǔfàn ba.", "Mari kita pergi makan siang bersama."),
                        Word("w31_16", "身边", "shēnbiān", "Di sisi / samping", "Arah", "好朋友一直在我的身边。", "Hǎo péngyou yìzhí zài wǒ de shēnbiān.", "Sahabat baik selalu berada di sisiku.")
                    ),
                    exercises = bab31Stage4Part1Exercises,
                    exercisesPart1 = bab31Stage4Part1Exercises,
                    exercisesPart2 = bab31Stage4Part2Exercises
                ),
                Lesson(
                    id = "u31_l5",
                    title = "Interaksi, Perhatian & Evaluasi Bab 31",
                    subtitle = "Kosakata 见面, 照顾, 关心, dan 关系",
                    grammarNote = "Sintesis relasi sosial: 见面 (jiànmiàn - berjumpa muka), 照顾 (zhàogù - merawat), 关心 (guānxīn - peduli), 关系 (guānxì - hubungan).",
                    newWords = listOf(
                        Word("w31_17", "见面", "jiànmiàn", "Bertemu / tatap muka", "Sosial", "我们好久没见面了。", "Wǒmen hǎojiǔ méi jiànmiàn le.", "Kita sudah lama tidak saling berjumpa."),
                        Word("w31_18", "照顾", "zhàogù", "Merawat / menjaga", "Tindakan", "母亲在家里照顾小宝宝。", "Mǔqīn zài jiālǐ zhàogù xiǎo bǎobao.", "Ibu di rumah merawat bayi kecil."),
                        Word("w31_19", "关心", "guānxīn", "Perhatian / peduli", "Emosi", "老师平时非常关心学生。", "Lǎoshī píngshí fēicháng guānxīn xuésheng.", "Guru sangat peduli pada muridnya."),
                        Word("w31_20", "关系", "guānxì", "Hubungan / relasi", "Sosial", "他和同事的关系很好。", "Tā hé tóngshì de guānxì hěn hǎo.", "Hubungan dia dengan rekan kerjanya sangat baik.")
                    ),
                    exercises = bab31Stage5Part1Exercises,
                    exercisesPart1 = bab31Stage5Part1Exercises,
                    exercisesPart2 = bab31Stage5Part2Exercises
                )
            )
        ),

        // BAB 32: Ciri Fisik, Penampilan Luar & Anggota Tubuh (身材容貌、五官特征与形体状态)
        UnitCourse(
            id = "unit_32",
            unitNumber = 32,
            title = "Ciri Fisik & Anggota Tubuh",
            subtitle = "Postur badan, ciri wajah, panca indra, suara, dan pertumbuhan fisik",
            bannerTitle = "Ciri Fisik & Anggota Tubuh",
            emoji = "👀",
            level = "Level 32 (HSK 3)",
            story = stories.getOrElse(31) { stories.first() },
            nodes = listOf(
                PathNode("u32_n1", "Postur & Proporsi", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u32_l1"),
                PathNode("u32_n2", "Wajah & Panca Indra", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u32_l2"),
                PathNode("u32_n3", "Gigi & Kaki Gerak", Color(0xFFFFC107), NodeIconType.CAP, isCompleted = false, lessonId = "u32_l3"),
                PathNode("u32_n4", "Suara & Kesan Visual", Color(0xFFFFC107), NodeIconType.DUMBBELL, isCompleted = false, lessonId = "u32_l4"),
                PathNode("u32_n5", "Pertumbuhan & Kemiripan", Color(0xFFFFC107), NodeIconType.SHUFFLE, isCompleted = false, lessonId = "u32_l5"),
                PathNode("u32_n6", "Kuis Cerita Bab 32", Color(0xFFFFC107), NodeIconType.BOOK, isCompleted = false, lessonId = "u32_l1"),
                PathNode("u32_n7", "Checkpoint Peti", Color(0xFFFFB300), NodeIconType.CHEST, isCompleted = false, lessonId = "u32_l1"),
                PathNode("u32_n8", "Rest area", Color(0xFF03A9F4), NodeIconType.REST_AREA, isCompleted = false, lessonId = "u32_l1")
            ),
            lessons = listOf(
                Lesson(
                    id = "u32_l1",
                    title = "Postur Tubuh & Proporsi Fisik",
                    subtitle = "Kosakata 矮, 胖, 瘦, dan 身高",
                    grammarNote = "Komparatif bentuk tubuh: 'A 比 B + 矮 / 胖 / 瘦'. Ukuran perawakan: 身高 (shēngāo - tinggi badan) -> 他身高一米八 (Tingginya 1,8m). Perubahan kondisi tubuh: 变胖 (bertambah gemuk), 变瘦 (bertambah kurus).",
                    newWords = listOf(
                        Word("w32_1", "矮", "ǎi", "Pendek / rendah", "Ciri Fisik", "哥哥比弟弟矮一点儿。", "Gēge bǐ dìdi ǎi yìdiǎnr.", "Kakak laki-laki lebih pendek sedikit daripada adik."),
                        Word("w32_2", "胖", "pàng", "Gemuk", "Ciri Fisik", "猫咪吃得太胖了。", "Māomī chī de tài pàng le.", "Kucing makan terlalu gemuk."),
                        Word("w32_3", "瘦", "shòu", "Kurus", "Ciri Fisik", "他生病之后瘦了不少。", "Tā shēngbìng zhīhòu shòu le bùshǎo.", "Dia setelah sakit menjadi kurus banyak."),
                        Word("w32_4", "身高", "shēngāo", "Tinggi badan", "Ciri Fisik", "他的身高有一米八二。", "Tā de shēngāo yǒu yì mǐ bā èr.", "Tinggi badannya ada satu meter delapan puluh dua.")
                    ),
                    exercises = bab32Stage1Part1Exercises,
                    exercisesPart1 = bab32Stage1Part1Exercises,
                    exercisesPart2 = bab32Stage1Part2Exercises
                ),
                Lesson(
                    id = "u32_l2",
                    title = "Wajah, Rambut & Panca Indra",
                    subtitle = "Kosakata 头发, 脸, 耳朵, dan 嘴",
                    grammarNote = "Modifikasi bagian wajah dan panca indra: Wajah/Bagian tubuh + Kata Sifat. Contoh: 留着黑头发 (memiliki rambut hitam), 脸圆圆的 (wajahnya bundar), 耳朵长长的 (telinganya panjang), 张开嘴 (buka mulut).",
                    newWords = listOf(
                        Word("w32_5", "头发", "tóufa", "Rambut", "Tubuh", "姐姐留着黑头发。", "Jiějie liú zhe hēi tóufa.", "Kakak perempuan memiliki rambut hitam."),
                        Word("w32_6", "脸", "liǎn", "Wajah / muka", "Tubuh", "洗脸感觉特别舒服。", "Xǐliǎn gǎnjué tèbié shūfu.", "Cuci muka terasa sangat nyaman."),
                        Word("w32_7", "耳朵", "ěrduo", "Telinga", "Tubuh", "兔子的耳朵长长的。", "Tùzi de ěrduo chángcháng de.", "Telinga kelinci panjang-panjang."),
                        Word("w32_8", "嘴", "zuǐ", "Mulut", "Tubuh", "医生让他张开嘴。", "Yīshēng ràng tā zhāngkāi zuǐ.", "Dokter menyuruhnya membuka mulut.")
                    ),
                    exercises = bab32Stage2Part1Exercises,
                    exercisesPart1 = bab32Stage2Part1Exercises,
                    exercisesPart2 = bab32Stage2Part2Exercises
                ),
                Lesson(
                    id = "u32_l3",
                    title = "Gigi, Kaki & Tungkai Gerak",
                    subtitle = "Kosakata 牙, 脚, 腿, dan 大小",
                    grammarNote = "Anggota tubuh bagian bawah dan kebersihan: 牙 (yá - gigi: 刷牙), 脚 (jiǎo - telapak kaki), 腿 (tuǐ - tungkai kaki: 腿很长). Ukuran proporsi benda: 大小 (dàxiǎo - ukuran besar-kecil) -> 大小正合适.",
                    newWords = listOf(
                        Word("w32_9", "牙", "yá", "Gigi", "Tubuh", "早晚刷牙牙齿健康。", "Zǎowǎn shuāyá yáchǐ jiànkāng.", "Pagi dan malam sikat gigi membuat gigi sehat."),
                        Word("w32_10", "脚", "jiǎo", "Kaki / telapak kaki", "Tubuh", "走了半天脚走酸了。", "Zǒu le bàntiān jiǎo zǒusuān le.", "Berjalan setengah hari kaki terasa pegal."),
                        Word("w32_11", "腿", "tuǐ", "Tungkai kaki", "Tubuh", "踢球碰伤了腿。", "Tīqiú pèngshāng le tuǐ.", "Main bola membentur tungkai kaki."),
                        Word("w32_12", "大小", "dàxiǎo", "Ukuran / besar-kecil", "Ukuran", "鞋子的大小正合适。", "Xiézi de dàxiǎo zhèng héshì.", "Ukuran sepatu pas sekali.")
                    ),
                    exercises = bab32Stage3Part1Exercises,
                    exercisesPart1 = bab32Stage3Part1Exercises,
                    exercisesPart2 = bab32Stage3Part2Exercises
                ),
                Lesson(
                    id = "u32_l4",
                    title = "Suara & Evaluasi Audio-Visual",
                    subtitle = "Kosakata 声音, 声, 难看, dan 难听",
                    grammarNote = "Akustik suara dan persepsi sensori: 声音 (shēngyīn - suara/bunyi), 声 (shēng - nada/suara: 大声). Penilaian estetika sensorik: 难看 (nánkàn - jelek tampak) vs 难听 (nántīng - sumbang didengar).",
                    newWords = listOf(
                        Word("w32_13", "声音", "shēngyīn", "Suara / bunyi", "Indra", "歌唱的声音很好听。", "Gēchàng de shēngyīn hěn hǎotīng.", "Suara nyanyian sangat merdu."),
                        Word("w32_14", "声", "shēng", "Suara / nada", "Indra", "老师大声提醒大家。", "Lǎoshī dàshēng tíxǐng dàjiā.", "Guru bersuara keras mengingatkan murid."),
                        Word("w32_15", "难看", "nánkàn", "Jelek dipandang", "Sifat", "这件衣服很难看。", "Zhè jiàn yīfu hěn nánkàn.", "Pakaian ini tampak jelek."),
                        Word("w32_16", "难听", "nántīng", "Sumbang / tidak enak didengar", "Sifat", "机器的声音真难听。", "Jīqì de shēngyīn zhēn nántīng.", "Suara mesin sungguh tidak enak didengar.")
                    ),
                    exercises = bab32Stage4Part1Exercises,
                    exercisesPart1 = bab32Stage4Part1Exercises,
                    exercisesPart2 = bab32Stage4Part2Exercises
                ),
                Lesson(
                    id = "u32_l5",
                    title = "Kebersihan, Pertumbuhan & Evaluasi Bab 32",
                    subtitle = "Kosakata 干净, 脏, 长, dan 像",
                    grammarNote = "Kondisi kebersihan: 干净 (gānjìng - bersih) vs 脏 (zāng - kotor). Verba pertumbuhan & kemiripan rupa: 长 (zhǎng - tumbuh/berkembang: 长高, 长大, 长得漂亮) dan 像 (xiàng - mirip/seperti: 像妈妈一样).",
                    newWords = listOf(
                        Word("w32_17", "干净", "gānjìng", "Bersih", "Sifat", "教室打扫得很干净。", "Jiàoshì dǎsǎo de hěn gānjìng.", "Ruang kelas dibersihkan sangat bersih."),
                        Word("w32_18", "脏", "zāng", "Kotor", "Sifat", "白衬衫脏了要洗。", "Bái chènshān zāng le yào xǐ.", "Kemeja putih kotor harus dicuci."),
                        Word("w32_19", "长", "zhǎng", "Tumbuh / tampak", "Sifat", "男孩长得很高。", "Nánhái zhǎng de hěn gāo.", "Anak laki-laki tumbuh sangat tinggi."),
                        Word("w32_20", "像", "xiàng", "Mirip / seperti", "Relasi", "妹妹长得很像妈妈。", "Mèimei zhǎng de hěn xiàng māma.", "Adik perempuan tumbuh sangat mirip ibu.")
                    ),
                    exercises = bab32Stage5Part1Exercises,
                    exercisesPart1 = bab32Stage5Part1Exercises,
                    exercisesPart2 = bab32Stage5Part2Exercises
                )
            )
        )
    )
}
