package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 125 (New HSK 5) — Stage 1: 安全带, 包裹, 包含, 包括
val bab125Stage1Part1Exercises = listOf(
    Exercise(
        id = "u125_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安全带",
        targetPinyin = "ānquándài",
        targetTranslation = "sabuk pengaman",
        correctAnswer = "sabuk pengaman",
        audioToSpeak = "安全带",
        pictureOptions = listOf(
            PictureOption("u125_s1_p1_q1_o_1", "sabuk pengaman", "", R.drawable.art_trans_car, true),
            PictureOption("u125_s1_p1_q1_o_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u125_s1_p1_q1_o_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u125_s1_p1_q1_o_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),

    Exercise(
        id = "u125_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "包裹",
        targetPinyin = "bāoguǒ",
        targetTranslation = "paket / parsel",
        correctAnswer = "paket / parsel",
        audioToSpeak = "包裹",
        pictureOptions = listOf(
            PictureOption("u125_s1_p1_q2_o_1", "paket / parsel", "", R.drawable.art_etq_gift, true),
            PictureOption("u125_s1_p1_q2_o_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u125_s1_p1_q2_o_3", "koper", "", R.drawable.art_tour_travel, false),
            PictureOption("u125_s1_p1_q2_o_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u125_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s1_p1_q3_1", "安全带", "ānquándài", "sabuk pengaman"),
            MatchPairItem("u125_s1_p1_q3_2", "包裹", "bāoguǒ", "paket / parsel"),
            MatchPairItem("u125_s1_p1_q3_3", "系好", "jìhǎo", "memasang erat"),
            MatchPairItem("u125_s1_p1_q3_4", "签收", "qiānshōu", "menandatangani terima")
        )
    ),

    Exercise(
        id = "u125_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sabuk pengaman",
        sentenceWithBlank = "安全带 (________)",
        targetHanzi = "安全带",
        targetPinyin = "ānquándài",
        correctAnswer = "anquandai",
        keyboardKeys = listOf("a", "n", "q", "u", "d", "i", "e", "o", "b", "g", "h", "j"),
        audioToSpeak = "安全带"
    ),

    Exercise(
        id = "u125_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "paket / parsel",
        sentenceWithBlank = "包裹 (________)",
        targetHanzi = "包裹",
        targetPinyin = "bāoguǒ",
        correctAnswer = "baoguo",
        keyboardKeys = listOf("b", "a", "o", "g", "u", "e", "i", "d", "h", "j", "l", "m"),
        audioToSpeak = "包裹"
    ),

    Exercise(
        id = "u125_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "无论 坐 前排 还是 后排 上车 后 都 请 系好 安全带",
        targetPinyin = "Wúlùn zuò qiánpái háishi hòupái shàngchē hòu dōu qǐng jìhǎo ānquándài",
        targetTranslation = "Baik duduk di kursi depan maupun belakang, setelah naik mobil harap pasang sabuk pengaman.",
        options = listOf(
            "Baik duduk di kursi depan maupun belakang, setelah naik mobil harap pasang sabuk pengaman.",
            "Baik saat hujan maupun cerah, sebelum berangkat kerja harap cek jadwal kereta.",
            "Baik di rumah maupun di kantor, setiap selesai bekerja harap rapikan meja.",
            "Baik pagi maupun malam, sebelum menyantap makanan harap cuci tangan bersih."
        ),
        correctAnswer = "Baik duduk di kursi depan maupun belakang, setelah naik mobil harap pasang sabuk pengaman.",
        audioToSpeak = "无论坐前排还是后排上车后都请系好安全带。"
    ),

    Exercise(
        id = "u125_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快递员 刚才 把 我 在 网上 买 的 包裹 送到 了 门口",
        targetPinyin = "Kuàidìyuán gāngcái bǎ wǒ zài wǎngshàng mǎi de bāoguǒ sòngdào le ménkǒu",
        targetTranslation = "Kurir baru saja mengantarkan paket yang saya beli secara daring ke depan pintu.",
        options = listOf(
            "Kurir baru saja mengantarkan paket yang saya beli secara daring ke depan pintu.",
            "Teknisi baru saja memperbaiki pipa air yang bocor di kamar mandi lantai dua.",
            "Tetangga baru saja membawakan sekeranjang jeruk manis hasil panen kebun.",
            "Guru baru saja membagikan jadwal ujian semester kepada seluruh siswa di kelas."
        ),
        correctAnswer = "Kurir baru saja mengantarkan paket yang saya beli secara daring ke depan pintu.",
        audioToSpeak = "快递员刚才把我在网上买的包裹送到了门口。"
    ),

    Exercise(
        id = "u125_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "飞机 起飞 和 降落 前 乘客 必须 系紧 安全带",
        targetPinyin = "Fēijī qǐfēi hé jiàngluò qián chéngkè bìxū jìjǐn ānquándài",
        targetTranslation = "Sebelum pesawat lepas landas dan mendarat, penumpang wajib mengencangkan sabuk pengaman.",
        sentenceWithBlank = "Sebelum pesawat lepas landas dan mendarat, penumpang wajib mengencangkan ________.",
        options = listOf("sabuk pengaman", "kode QR", "perkakas", "gembok"),
        correctAnswer = "sabuk pengaman",
        audioToSpeak = "飞机起飞和降落前乘客必须系紧安全带。"
    ),

    Exercise(
        id = "u125_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu mengirim sebuah paket berisi makanan khas kampung halaman.",
        targetHanzi = "妈妈 寄 来 了 一 个 大 包裹",
        targetPinyin = "Māma jì lái le yí gè dà bāoguǒ",
        wordChips = listOf("妈妈:Māma", "寄:jì", "来:lái", "了:le", "一:yí", "个:gè", "大:dà", "包裹:bāoguǒ"),
        correctAnswer = "妈妈,寄,来,了,一,个,大,包裹",
        illustrationRes = 0,
        audioToSpeak = "妈妈寄来了一个大包裹。"
    ),

    Exercise(
        id = "u125_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memakai sabuk pengaman dengan benar melindungi keselamatan kita di jalan.",
        targetHanzi = "系好 安全带 能 保护 出行 安全",
        targetPinyin = "Jìhǎo ānquándài néng bǎohù chūxíng ānquán",
        wordChips = listOf("系好:Jìhǎo", "安全带:ānquándài", "能:néng", "保护:bǎohù", "出行:chūxíng", "安全:ānquán"),
        correctAnswer = "系好,安全带,能,保护,出行,安全",
        audioToSpeak = "系好安全带能保护出行安全。"
    )
)

val bab125Stage1Part2Exercises = listOf(
    Exercise(
        id = "u125_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "包含",
        targetPinyin = "bāohán",
        targetTranslation = "mengandung / memuat",
        correctAnswer = "mengandung / memuat",
        audioToSpeak = "包含",
        pictureOptions = listOf(
            PictureOption("u125_s1_p2_q1_o_1", "mengandung / memuat", "", R.drawable.art_work_clipboard, true),
            PictureOption("u125_s1_p2_q1_o_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u125_s1_p2_q1_o_3", "kalender", "", R.drawable.art_cal_today, false),
            PictureOption("u125_s1_p2_q1_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u125_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "包括",
        targetPinyin = "bāokuò",
        targetTranslation = "mencakup / termasuk",
        correctAnswer = "mencakup / termasuk",
        audioToSpeak = "包括",
        pictureOptions = listOf(
            PictureOption("u125_s1_p2_q2_o_1", "mencakup / termasuk", "", R.drawable.art_edu_notebook, true),
            PictureOption("u125_s1_p2_q2_o_2", "pena", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u125_s1_p2_q2_o_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u125_s1_p2_q2_o_4", "ujian", "", R.drawable.art_edu_exam_test, false)
        )
    ),

    Exercise(
        id = "u125_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s1_p2_q3_1", "包含", "bāohán", "mengandung / memuat"),
            MatchPairItem("u125_s1_p2_q3_2", "包括", "bāokuò", "mencakup / termasuk"),
            MatchPairItem("u125_s1_p2_q3_3", "服务", "fúwù", "layanan"),
            MatchPairItem("u125_s1_p2_q3_4", "费用", "fèiyòng", "biaya")
        )
    ),

    Exercise(
        id = "u125_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengandung / memuat",
        sentenceWithBlank = "包含 (________)",
        targetHanzi = "包含",
        targetPinyin = "bāohán",
        correctAnswer = "baohan",
        keyboardKeys = listOf("b", "a", "o", "h", "n", "e", "i", "u", "d", "g", "j", "l"),
        audioToSpeak = "包含"
    ),

    Exercise(
        id = "u125_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencakup / termasuk",
        sentenceWithBlank = "包括 (________)",
        targetHanzi = "包括",
        targetPinyin = "bāokuò",
        correctAnswer = "baokuo",
        keyboardKeys = listOf("b", "a", "o", "k", "u", "e", "i", "d", "g", "h", "j", "l"),
        audioToSpeak = "包括"
    ),

    Exercise(
        id = "u125_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 份 维修 报价单 已经 包含 了 零件费 和 人工费",
        targetPinyin = "Zhè fèn wéixiū bàojiàdān yǐjīng bāohán le língjiànfèi hé réngōngfèi",
        targetTranslation = "Rincian biaya perbaikan ini sudah memuat biaya suku cadang dan tenaga kerja.",
        options = listOf(
            "Rincian biaya perbaikan ini sudah memuat biaya suku cadang dan tenaga kerja.",
            "Panduan wisata ini sudah mencantumkan peta stasiun dan daftar hotel terdekat.",
            "Laporan tahunan ini sudah merangkum pencapaian seluruh divisi perusahaan.",
            "Jadwal kuliah ini sudah disesuaikan dengan waktu praktikum laboratorium."
        ),
        correctAnswer = "Rincian biaya perbaikan ini sudah memuat biaya suku cadang dan tenaga kerja.",
        audioToSpeak = "这份维修报价单已经包含了零件费和人工费。"
    ),

    Exercise(
        id = "u125_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "社区 便民 服务 包括 家电 维修 快递 代收 和 保洁",
        targetPinyin = "Shèqū biànmín fúwù bāokuò jiādiàn wéixiū kuàidì dàishōu hé bǎojié",
        targetTranslation = "Layanan warga komunitas mencakup perbaikan elektronik, titip paket, dan kebersihan.",
        options = listOf(
            "Layanan warga komunitas mencakup perbaikan elektronik, titip paket, dan kebersihan.",
            "Menu sarapan hotel menyajikan roti panggang, buah segar, susu kedelai, dan teh.",
            "Program pelatihan kerja melatih komunikasi bisnis, negosiasi, dan manajemen waktu.",
            "Fasilitas olahraga taman menyediakan lapangan basket, lintasan lari, dan alat kebugaran."
        ),
        correctAnswer = "Layanan warga komunitas mencakup perbaikan elektronik, titip paket, dan kebersihan.",
        audioToSpeak = "社区便民服务包括家电维修快递代收和保洁。"
    ),

    Exercise(
        id = "u125_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 本 生活 指南 涵盖 范围 很 广 包括 居家 安全 常识",
        targetPinyin = "Zhè běn shēnghuó zhǐnán hángài fànwéi hěn guǎng bāokuò jūjiā ānquán chángshí",
        targetTranslation = "Buku panduan hidup ini cakupannya luas, termasuk pengetahuan dasar keamanan rumah.",
        sentenceWithBlank = "Buku panduan hidup ini cakupannya luas, ________ pengetahuan dasar keamanan rumah.",
        options = listOf("termasuk", "bocor", "miskin", "tidak terkait"),
        correctAnswer = "termasuk",
        audioToSpeak = "这本生活指南涵盖范围很广包括居家安全常识。"
    ),

    Exercise(
        id = "u125_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kata-kata sederhana ini mengandung rasa terima kasih yang tulus.",
        targetHanzi = "这 句 话 包含 着 深厚 情谊",
        targetPinyin = "Zhè jù huà bāohán zhe shēnhòu qíngyì",
        wordChips = listOf("这:Zhè", "句:jù", "话:huà", "包含:bāohán", "着:zhe", "深厚:shēnhòu", "情谊:qíngyì"),
        correctAnswer = "这,句,话,包含,着,深厚,情谊",
        illustrationRes = 0,
        audioToSpeak = "这句话包含着深厚情谊。"
    ),

    Exercise(
        id = "u125_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Biaya paket layanan ini sudah mencakup pemasangan dan perawatan.",
        targetHanzi = "服务 范围 包括 安装 与 维修",
        targetPinyin = "Fúwù fànwéi bāokuò ānzhuāng yǔ wéixiū",
        wordChips = listOf("服务:Fúwù", "范围:fànwéi", "包括:bāokuò", "安装:ānzhuāng", "与:yǔ", "维修:wéixiū"),
        correctAnswer = "服务,范围,包括,安装,与,维修",
        audioToSpeak = "服务范围包括安装与维修。"
    )
)
