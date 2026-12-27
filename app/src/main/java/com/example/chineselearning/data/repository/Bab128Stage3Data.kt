package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 128 (New HSK 5) — Stage 3: 反, 反而, 反应, 疾病
val bab128Stage3Part1Exercises = listOf(
    Exercise(
        id = "u128_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反",
        targetPinyin = "fǎn",
        targetTranslation = "sebaliknya / berlawanan",
        correctAnswer = "sebaliknya / berlawanan",
        audioToSpeak = "反",
        pictureOptions = listOf(
            PictureOption("u128_s3_p1_q1_o_1", "sebaliknya / berlawanan", "", R.drawable.art_pos_left, true),
            PictureOption("u128_s3_p1_q1_o_2", "ke atas", "", R.drawable.art_pos_up, false),
            PictureOption("u128_s3_p1_q1_o_3", "ke bawah", "", R.drawable.art_pos_down, false),
            PictureOption("u128_s3_p1_q1_o_4", "di dalam", "", R.drawable.art_pos_in, false)
        )
    ),

    Exercise(
        id = "u128_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反而",
        targetPinyin = "fǎn'ér",
        targetTranslation = "justru sebaliknya",
        correctAnswer = "justru sebaliknya",
        audioToSpeak = "反而",
        pictureOptions = listOf(
            PictureOption("u128_s3_p1_q2_o_1", "justru sebaliknya", "", R.drawable.art_log_question, true),
            PictureOption("u128_s3_p1_q2_o_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u128_s3_p1_q2_o_3", "piala", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u128_s3_p1_q2_o_4", "kamera", "", R.drawable.art_digi_camera, false)
        )
    ),

    Exercise(
        id = "u128_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s3_p1_q3_1", "反", "fǎn", "berlawanan / terbalik"),
            MatchPairItem("u128_s3_p1_q3_2", "反而", "fǎn'ér", "justru sebaliknya"),
            MatchPairItem("u128_s3_p1_q3_3", "相反", "xiāngfǎn", "berkebalikan"),
            MatchPairItem("u128_s3_p1_q3_4", "轻松", "qīngsōng", "ringan / rileks")
        )
    ),

    Exercise(
        id = "u128_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebaliknya / berlawanan",
        sentenceWithBlank = "反 (________)",
        targetHanzi = "反",
        targetPinyin = "fǎn",
        correctAnswer = "fan",
        keyboardKeys = listOf("f", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "反"
    ),

    Exercise(
        id = "u128_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "justru sebaliknya",
        sentenceWithBlank = "反而 (________)",
        targetHanzi = "反而",
        targetPinyin = "fǎn'ér",
        correctAnswer = "faner",
        keyboardKeys = listOf("f", "a", "n", "e", "r", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "反而"
    ),

    Exercise(
        id = "u128_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 的 运动 外套 穿 反 了 标签 露 在 外面 呢",
        targetPinyin = "Nǐ de yùndòng wàitào chuān fǎn le biāoqiān lù zài wàimiàn ne",
        targetTranslation = "Jaket olahragamu terpakai terbalik, labelnya terlihat di bagian luar.",
        options = listOf(
            "Jaket olahragamu terpakai terbalik, labelnya terlihat di bagian luar.",
            "Tali sepatumu agak longgar, ikat lagi dengan rapi sebelum mulai berlari.",
            "Botol minummu tertinggal di meja, ambil dulu sebelum naik bus wisata.",
            "Jam tanganmu agak lambat lima menit, sesuaikan lagi dengan jam ponsel."
        ),
        correctAnswer = "Jaket olahragamu terpakai terbalik, labelnya terlihat di bagian luar.",
        audioToSpeak = "你的运动外套穿反了标签露在外面呢。"
    ),

    Exercise(
        id = "u128_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "生病 期间 过度 焦虑 不仅 无益 反而 会 影响 康复",
        targetPinyin = "Shēngbìng qījiān guòdù jiāolǜ bùjǐn wúyì fǎn'ér huì yǐngxiǎng kāngfù",
        targetTranslation = "Cemas berlebihan saat sakit tidak hanya sia-sia, justru sebaliknya menghambat pemulihan.",
        options = listOf(
            "Cemas berlebihan saat sakit tidak hanya sia-sia, justru sebaliknya menghambat pemulihan.",
            "Istirahat teratur saat sakit membantu sistem imun tubuh bekerja lebih efektif.",
            "Minum air hangat saat flu membantu melegakan tenggorokan yang terasa kering.",
            "Makan bubur hangat saat pemulihan membuat pencernaan terasa jauh lebih nyaman."
        ),
        correctAnswer = "Cemas berlebihan saat sakit tidak hanya sia-sia, justru sebaliknya menghambat pemulihan.",
        audioToSpeak = "生病期间过度焦虑不仅无益反而会影响康复。"
    ),

    Exercise(
        id = "u128_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每天 坚持 慢跑 后 我 不仅 不 累 反而 更 有 精神 了",
        targetPinyin = "Měitiān jiānchí mànpǎo hòu wǒ bùjǐn bú lèi fǎn'ér gèng yǒu jīngshen le",
        targetTranslation = "Setelah rutin joging setiap hari, saya bukan hanya tidak lelah, justru makin bertenaga.",
        sentenceWithBlank = "Setelah rutin joging setiap hari, saya bukan hanya tidak lelah, ________ makin bertenaga.",
        options = listOf("justru", "malang", "hambar", "lemah"),
        correctAnswer = "justru",
        audioToSpeak = "每天坚持慢跑后我不仅不累反而更有精神了。"
    ),

    Exercise(
        id = "u128_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan cemas, setelah istirahat sejenak kepalaku justru terasa lebih ringan.",
        targetHanzi = "休息 之后 头 反而 轻松 多 了",
        targetPinyin = "Xiūxi zhīhòu tóu fǎn'ér qīngsōng duō le",
        wordChips = listOf("休息:Xiūxi", "之后:zhīhòu", "头:tóu", "反而:fǎn'ér", "轻松:qīngsōng", "多:duō", "了:le"),
        correctAnswer = "休息,之后,头,反而,轻松,多,了",
        illustrationRes = 0,
        audioToSpeak = "休息之后头反而轻松多了。"
    ),

    Exercise(
        id = "u128_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hasil pemeriksaan menunjukkan arah yang berlawanan dari dugaan semula.",
        targetHanzi = "结果 与 原来 想 的 正好 相 反",
        targetPinyin = "Jiéguǒ yǔ yuánlái xiǎng de zhènghǎo xiāng fǎn",
        wordChips = listOf("结果:Jiéguǒ", "与:yǔ", "原来:yuánlái", "想:xiǎng", "的:de", "正好:zhènghǎo", "相:xiāng", "反:fǎn"),
        correctAnswer = "结果,与,原来,想,的,正好,相,反",
        audioToSpeak = "结果与原来想的正好相反。"
    )
)

val bab128Stage3Part2Exercises = listOf(
    Exercise(
        id = "u128_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反应",
        targetPinyin = "fǎnyìng",
        targetTranslation = "reaksi / respons",
        correctAnswer = "reaksi / respons",
        audioToSpeak = "反应",
        pictureOptions = listOf(
            PictureOption("u128_s3_p2_q1_o_1", "reaksi / respons", "", R.drawable.art_body_face, true),
            PictureOption("u128_s3_p2_q1_o_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u128_s3_p2_q1_o_3", "tinggi badan", "", R.drawable.art_body_height, false),
            PictureOption("u128_s3_p2_q1_o_4", "hidung", "", R.drawable.art_body_nose, false)
        )
    ),

    Exercise(
        id = "u128_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疾病",
        targetPinyin = "jíbìng",
        targetTranslation = "penyakit",
        correctAnswer = "penyakit",
        audioToSpeak = "疾病",
        pictureOptions = listOf(
            PictureOption("u128_s3_p2_q2_o_1", "penyakit", "", R.drawable.art_person_dokter, true),
            PictureOption("u128_s3_p2_q2_o_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u128_s3_p2_q2_o_3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u128_s3_p2_q2_o_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    Exercise(
        id = "u128_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s3_p2_q3_1", "反应", "fǎnyìng", "reaksi / respons"),
            MatchPairItem("u128_s3_p2_q3_2", "疾病", "jíbìng", "penyakit"),
            MatchPairItem("u128_s3_p2_q3_3", "过敏", "guòmǐn", "alergi"),
            MatchPairItem("u128_s3_p2_q3_4", "预防", "yùfáng", "mencegah")
        )
    ),

    Exercise(
        id = "u128_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "reaksi / respons",
        sentenceWithBlank = "反应 (________)",
        targetHanzi = "反应",
        targetPinyin = "fǎnyìng",
        correctAnswer = "fanying",
        keyboardKeys = listOf("f", "a", "n", "y", "i", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "反应"
    ),

    Exercise(
        id = "u128_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penyakit",
        sentenceWithBlank = "疾病 (________)",
        targetHanzi = "疾病",
        targetPinyin = "jíbìng",
        correctAnswer = "jibing",
        keyboardKeys = listOf("j", "i", "b", "n", "g", "a", "e", "o", "u", "d", "h", "l"),
        audioToSpeak = "疾病"
    ),

    Exercise(
        id = "u128_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保持 规律 运动 能 让 大脑 思维 更 敏捷 反应 更 快",
        targetPinyin = "Bǎochí guīlǜ yùndòng néng ràng dànǎo sīwéi gèng mǐnjié fǎnyìng gèng kuài",
        targetTranslation = "Menjaga olahraga teratur membuat pikiran lebih tajam dan reaksi tubuh lebih cepat.",
        options = listOf(
            "Menjaga olahraga teratur membuat pikiran lebih tajam dan reaksi tubuh lebih cepat.",
            "Menyimpan bahan makanan di kulkas menjaga kesegaran sayur dan buah lebih lama.",
            "Menyiapkan pakaian kerja sejak malam menghemat banyak waktu di pagi hari.",
            "Membawa buku catatan saat kuliah memudahkan mengulang materi menjelang ujian."
        ),
        correctAnswer = "Menjaga olahraga teratur membuat pikiran lebih tajam dan reaksi tubuh lebih cepat.",
        audioToSpeak = "保持规律运动能让大脑思维更敏捷反应更快。"
    ),

    Exercise(
        id = "u128_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "定期 体检 可以 帮助 我们 尽早 发现 并 预防 疾病",
        targetPinyin = "Dìngqī tǐjiǎn kěyǐ bāngzhù wǒmen jìnzǎo fāxiàn bìng yùfáng jíbìng",
        targetTranslation = "Pemeriksaan kesehatan rutin membantu kita mendeteksi dini dan mencegah penyakit.",
        options = listOf(
            "Pemeriksaan kesehatan rutin membantu kita mendeteksi dini dan mencegah penyakit.",
            "Pelatihan keselamatan kerja membantu karyawan menghindari kecelakaan di pabrik.",
            "Peta digital modern membantu wisatawan menemukan rute paling cepat menuju stasiun.",
            "Kamus daring interaktif membantu pelajar memeriksa pelafalan kosakata baru."
        ),
        correctAnswer = "Pemeriksaan kesehatan rutin membantu kita mendeteksi dini dan mencegah penyakit.",
        audioToSpeak = "定期体检可以帮助我们尽早发现并预防疾病。"
    ),

    Exercise(
        id = "u128_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "良好 的 卫生 习惯 是 远离 传染 疾病 的 第一 道 防线",
        targetPinyin = "Liánghǎo de wèishēng xíguàn shì yuǎnlí chuánrǎn jíbìng de dìyī dào fángxiàn",
        targetTranslation = "Kebiasaan kebersihan yang baik adalah pertahanan pertama menjauhkan diri dari penyakit menular.",
        sentenceWithBlank = "Kebiasaan kebersihan yang baik adalah pertahanan pertama menjauhkan diri dari ________ menular.",
        options = listOf("penyakit", "kelompok", "kebakaran", "gangguan"),
        correctAnswer = "penyakit",
        audioToSpeak = "良好的卫生习惯是远离传染疾病的第一道防线。"
    ),

    Exercise(
        id = "u128_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika muncul reaksi alergi kulit, segera hentikan pemakaian produk tersebut.",
        targetHanzi = "皮肤 出现 过敏 反应 请 及时 就医",
        targetPinyin = "Pífū chūxiàn guòmǐn fǎnyìng qǐng jíshí jiùyī",
        wordChips = listOf("皮肤:Pífū", "出现:chūxiàn", "过敏:guòmǐn", "反应:fǎnyìng", "请:qǐng", "及时:jíshí", "就医:jiùyī"),
        correctAnswer = "皮肤,出现,过敏,反应,请,及时,就医",
        illustrationRes = 0,
        audioToSpeak = "皮肤出现过敏反应请及时就医。"
    ),

    Exercise(
        id = "u128_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pola makan sehat meningkatkan daya tahan tubuh melawan berbagai penyakit.",
        targetHanzi = "健康 生活 能 有效 预防 疾病",
        targetPinyin = "Jiànkāng shēnghuó néng yǒuxiào yùfáng jíbìng",
        wordChips = listOf("健康:Jiànkāng", "生活:shēnghuó", "能:néng", "有效:yǒuxiào", "预防:yùfáng", "疾病:jíbìng"),
        correctAnswer = "健康,生活,能,有效,预防,疾病",
        audioToSpeak = "健康生活能有效预防疾病。"
    )
)
