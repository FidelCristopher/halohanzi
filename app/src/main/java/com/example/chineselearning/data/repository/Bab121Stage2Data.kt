package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 121 (New HSK 5) — Stage 2: 独立, 发起, 个别, 个人
val bab121Stage2Part1Exercises = listOf(
    Exercise(
        id = "u121_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "独立",
        targetPinyin = "dúlì",
        targetTranslation = "mandiri",
        correctAnswer = "mandiri",
        audioToSpeak = "独立",
        pictureOptions = listOf(
            PictureOption("u121_s2_p1_q1_o_1", "mandiri", "", R.drawable.art_work_gentleman, true),
            PictureOption("u121_s2_p1_q1_o_2", "anak kecil", "", R.drawable.art_child_boy, false),
            PictureOption("u121_s2_p1_q1_o_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u121_s2_p1_q1_o_4", "nenek", "", R.drawable.art_fam_grandmother, false)
        )
    ),

    Exercise(
        id = "u121_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发起",
        targetPinyin = "fāqǐ",
        targetTranslation = "memprakarsai / meluncurkan",
        correctAnswer = "memprakarsai / meluncurkan",
        audioToSpeak = "发起",
        pictureOptions = listOf(
            PictureOption("u121_s2_p1_q2_o_1", "memprakarsai / meluncurkan", "", R.drawable.art_gram_future, true),
            PictureOption("u121_s2_p1_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u121_s2_p1_q2_o_3", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u121_s2_p1_q2_o_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u121_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s2_p1_q3_1", "独立", "dúlì", "mandiri"),
            MatchPairItem("u121_s2_p1_q3_2", "发起", "fāqǐ", "memprakarsai"),
            MatchPairItem("u121_s2_p1_q3_3", "思考", "sīkǎo", "berpikir"),
            MatchPairItem("u121_s2_p1_q3_4", "活动", "huódòng", "kegiatan")
        )
    ),

    Exercise(
        id = "u121_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mandiri",
        sentenceWithBlank = "独立 (________)",
        targetHanzi = "独立",
        targetPinyin = "dúlì",
        correctAnswer = "duli",
        keyboardKeys = listOf("d", "u", "l", "i", "a", "e", "o", "b", "g", "h", "j", "m"),
        audioToSpeak = "独立"
    ),

    Exercise(
        id = "u121_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memprakarsai / meluncurkan",
        sentenceWithBlank = "发起 (________)",
        targetHanzi = "发起",
        targetPinyin = "fāqǐ",
        correctAnswer = "faqi",
        keyboardKeys = listOf("f", "a", "q", "i", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "发起"
    ),

    Exercise(
        id = "u121_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出国 留学 锻炼 了 她 独立 生活 和 思考 的 能力",
        targetPinyin = "Chūguó liúxué duànliàn le tā dúlì shēnghuó hé sīkǎo de nénglì",
        targetTranslation = "Belajar di luar negeri melatih kemampuannya untuk hidup dan berpikir secara mandiri.",
        options = listOf(
            "Belajar di luar negeri melatih kemampuannya untuk hidup dan berpikir secara mandiri.",
            "Bekerja di perusahaan besar memberinya banyak kenalan dari berbagai bidang.",
            "Tinggal di desa pegunungan membuatnya makin mencintai ketenangan alam.",
            "Mengikuti klub olahraga rutin membuat staminanya meningkat sangat pesat."
        ),
        correctAnswer = "Belajar di luar negeri melatih kemampuannya untuk hidup dan berpikir secara mandiri.",
        audioToSpeak = "出国留学锻炼了她独立生活和思考的能力。"
    ),

    Exercise(
        id = "u121_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "社区 青年 志愿者 发起 了 一 项 环保 公益 活动",
        targetPinyin = "Shèqū qīngnián zhìyuànzhě fāqǐ le yí xiàng huánbǎo gōngyì huódòng",
        targetTranslation = "Relawan muda komunitas memprakarsai sebuah kegiatan sosial peduli lingkungan.",
        options = listOf(
            "Relawan muda komunitas memprakarsai sebuah kegiatan sosial peduli lingkungan.",
            "Pengurus perpustakaan kota mengumumkan perpanjangan jam buka akhir pekan.",
            "Kepala sekolah mengapresiasi prestasi gemilang tim debat tingkat provinsi.",
            "Pengelola taman nasional memasang papan informasi jalur pendakian aman."
        ),
        correctAnswer = "Relawan muda komunitas memprakarsai sebuah kegiatan sosial peduli lingkungan.",
        audioToSpeak = "社区青年志愿者发起了一项环保公益活动。"
    ),

    Exercise(
        id = "u121_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "孩子 上 大学 后 逐渐 学会 了 独立 安排 起居",
        targetPinyin = "Háizi shàng dàxué hòu zhújiàn xuéhuì le dúlì ānpái qǐjū",
        targetTranslation = "Setelah masuk universitas, anak perlahan belajar mengatur keseharian secara mandiri.",
        sentenceWithBlank = "Setelah masuk universitas, anak perlahan belajar mengatur keseharian secara ________.",
        options = listOf("mandiri", "buatan", "tertentu", "luar biasa"),
        correctAnswer = "mandiri",
        audioToSpeak = "孩子上大学后逐渐学会了独立安排起居。"
    ),

    Exercise(
        id = "u121_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah kami meluncurkan gerakan membaca buku setiap pagi.",
        targetHanzi = "学校 发起 了 晨读 倡议 活动",
        targetPinyin = "Xuéxiào fāqǐ le chéndú chàngyì huódòng",
        wordChips = listOf("学校:Xuéxiào", "发起:fāqǐ", "了:le", "晨读:chéndú", "倡议:chàngyì", "活动:huódòng"),
        correctAnswer = "学校,发起,了,晨读,倡议,活动",
        illustrationRes = 0,
        audioToSpeak = "学校发起了晨读倡议活动。"
    ),

    Exercise(
        id = "u121_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia mampu menyelesaikan seluruh tugas penelitian ini secara mandiri.",
        targetHanzi = "她 独立 完成 了 这项 任务",
        targetPinyin = "Tā dúlì wánchéng le zhèxiàng rènwu",
        wordChips = listOf("她:Tā", "独立:dúlì", "完成:wánchéng", "了:le", "这项:zhèxiàng", "任务:rènwu"),
        correctAnswer = "她,独立,完成,了,这项,任务",
        audioToSpeak = "她独立完成了这项任务。"
    )
)

val bab121Stage2Part2Exercises = listOf(
    Exercise(
        id = "u121_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "个别",
        targetPinyin = "gèbié",
        targetTranslation = "segelintir / individual",
        correctAnswer = "segelintir / individual",
        audioToSpeak = "个别",
        pictureOptions = listOf(
            PictureOption("u121_s2_p2_q1_o_1", "segelintir / individual", "", R.drawable.art_edu_classroom, true),
            PictureOption("u121_s2_p2_q1_o_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u121_s2_p2_q1_o_3", "belanja", "", R.drawable.art_shop_mall, false),
            PictureOption("u121_s2_p2_q1_o_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),

    Exercise(
        id = "u121_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "个人",
        targetPinyin = "gèrén",
        targetTranslation = "pribadi / individu",
        correctAnswer = "pribadi / individu",
        audioToSpeak = "个人",
        pictureOptions = listOf(
            PictureOption("u121_s2_p2_q2_o_1", "pribadi / individu", "", R.drawable.art_tour_passport, true),
            PictureOption("u121_s2_p2_q2_o_2", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u121_s2_p2_q2_o_3", "koper", "", R.drawable.art_tour_travel, false),
            PictureOption("u121_s2_p2_q2_o_4", "uang yuan", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u121_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s2_p2_q3_1", "个别", "gèbié", "segelintir / khusus"),
            MatchPairItem("u121_s2_p2_q3_2", "个人", "gèrén", "pribadi / individu"),
            MatchPairItem("u121_s2_p2_q3_3", "卫生", "wèishēng", "kebersihan"),
            MatchPairItem("u121_s2_p2_q3_4", "辅导", "fǔdǎo", "bimbingan")
        )
    ),

    Exercise(
        id = "u121_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "segelintir / individual",
        sentenceWithBlank = "个别 (________)",
        targetHanzi = "个别",
        targetPinyin = "gèbié",
        correctAnswer = "gebie",
        keyboardKeys = listOf("g", "e", "b", "i", "a", "o", "u", "d", "h", "j", "l", "m"),
        audioToSpeak = "个别"
    ),

    Exercise(
        id = "u121_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pribadi / individu",
        sentenceWithBlank = "个人 (________)",
        targetHanzi = "个人",
        targetPinyin = "gèrén",
        correctAnswer = "geren",
        keyboardKeys = listOf("g", "e", "r", "n", "a", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "个人"
    ),

    Exercise(
        id = "u121_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "除了 个别 生词 之外 这 篇 文章 我 都 看懂 了",
        targetPinyin = "Chúle gèbié shēngcí zhīwài zhè piān wénzhāng wǒ dōu kàndǒng le",
        targetTranslation = "Selain segelintir kosakata baru, seluruh artikel ini sudah saya pahami.",
        options = listOf(
            "Selain segelintir kosakata baru, seluruh artikel ini sudah saya pahami.",
            "Selain makanan penutup manis, seluruh menu makan malam sudah disajikan.",
            "Selain cuaca yang sedikit mendung, seluruh perjalanan wisata berjalan lancar.",
            "Selain ruang tamu yang masih dicat, seluruh kamar rumah sudah siap dihuni."
        ),
        correctAnswer = "Selain segelintir kosakata baru, seluruh artikel ini sudah saya pahami.",
        audioToSpeak = "除了个别生词之外这篇文章我都看懂了。"
    ),

    Exercise(
        id = "u121_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "养成 良好 的 个人 卫生 习惯 能 有效 预防 感冒",
        targetPinyin = "Yǎngchéng liánghǎo de gèrén wèishēng xíguàn néng yǒuxiào yùfáng gǎnmào",
        targetTranslation = "Membiasakan kebersihan pribadi yang baik dapat secara efektif mencegah flu.",
        options = listOf(
            "Membiasakan kebersihan pribadi yang baik dapat secara efektif mencegah flu.",
            "Menyusun daftar belanja sebelum ke pasar dapat menghemat pengeluaran bulanan.",
            "Membawa botol minum sendiri dapat mengurangi penggunaan plastik sekali pakai.",
            "Menyalakan lampu meja yang cukup terang dapat melindungi kesehatan mata."
        ),
        correctAnswer = "Membiasakan kebersihan pribadi yang baik dapat secara efektif mencegah flu.",
        audioToSpeak = "养成良好的个人卫生习惯能有效预防感冒。"
    ),

    Exercise(
        id = "u121_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 妥善 保管 好 您 的 个人 隐私 信息",
        targetPinyin = "Qǐng tuǒshàn bǎoguǎn hǎo nín de gèrén yǐnsī xìnxī",
        targetTranslation = "Harap jaga dengan baik informasi privasi pribadi Anda.",
        sentenceWithBlank = "Harap jaga dengan baik informasi privasi ________ Anda.",
        options = listOf("pribadi", "kerumunan", "pejalan kaki", "musuh"),
        correctAnswer = "pribadi",
        audioToSpeak = "请妥善保管好您的个人隐私信息。"
    ),

    Exercise(
        id = "u121_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru memberikan bimbingan individual kepada siswa yang membutuhkan.",
        targetHanzi = "老师 给 学生 进行 个别 辅导",
        targetPinyin = "Lǎoshī gěi xuésheng jìnxíng gèbié fǔdǎo",
        wordChips = listOf("老师:Lǎoshī", "给:gěi", "学生:xuésheng", "进行:jìnxíng", "个别:gèbié", "辅导:fǔdǎo"),
        correctAnswer = "老师,给,学生,进行,个别,辅导",
        illustrationRes = 0,
        audioToSpeak = "老师给学生进行个别辅导。"
    ),

    Exercise(
        id = "u121_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjaga kebersihan pribadi sangat penting dalam kehidupan sehari-hari.",
        targetHanzi = "注意 个人 卫生 非常 重要",
        targetPinyin = "Zhùyì gèrén wèishēng fēicháng zhòngyào",
        wordChips = listOf("注意:Zhùyì", "个人:gèrén", "卫生:wèishēng", "非常:fēicháng", "重要:zhòngyào"),
        correctAnswer = "注意,个人,卫生,非常,重要",
        audioToSpeak = "注意个人卫生非常重要。"
    )
)
