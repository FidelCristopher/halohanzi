package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 142 (New HSK 5) — Stage 3: 环节, 回收, 节省, 能干
val bab142Stage3Part1Exercises = listOf(
    Exercise(
        id = "u142_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "环节",
        targetPinyin = "huánjié",
        targetTranslation = "tahap / mata rantai",
        correctAnswer = "tahap / mata rantai",
        audioToSpeak = "环节",
        pictureOptions = listOf(
            PictureOption("u142_s3_p1_q1_o_1", "tahap / mata rantai", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u142_s3_p1_q1_o_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u142_s3_p1_q1_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u142_s3_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u142_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回收",
        targetPinyin = "huíshōu",
        targetTranslation = "mendaur ulang / mengumpulkan kembali",
        correctAnswer = "mendaur ulang / mengumpulkan kembali",
        audioToSpeak = "回收",
        pictureOptions = listOf(
            PictureOption("u142_s3_p1_q2_o_1", "mendaur ulang / mengumpulkan kembali", "", R.drawable.art_cloth_bag, true),
            PictureOption("u142_s3_p1_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u142_s3_p1_q2_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u142_s3_p1_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u142_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s3_p1_q3_1", "环节", "huánjié", "tahap / mata rantai"),
            MatchPairItem("u142_s3_p1_q3_2", "回收", "huíshōu", "mendaur ulang"),
            MatchPairItem("u142_s3_p1_q3_3", "垃圾", "lājī", "sampah"),
            MatchPairItem("u142_s3_p1_q3_4", "利用", "lìyòng", "memanfaatkan")
        )
    ),

    Exercise(
        id = "u142_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahap / mata rantai",
        sentenceWithBlank = "环节 (________)",
        targetHanzi = "环节",
        targetPinyin = "huánjié",
        correctAnswer = "huanjie",
        keyboardKeys = listOf("h", "u", "a", "n", "j", "i", "e", "o", "b", "d", "g", "l"),
        audioToSpeak = "环节"
    ),

    Exercise(
        id = "u142_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendaur ulang / mengumpulkan kembali",
        sentenceWithBlank = "回收 (________)",
        targetHanzi = "回收",
        targetPinyin = "huíshōu",
        correctAnswer = "huishou",
        keyboardKeys = listOf("h", "u", "i", "s", "o", "a", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "回收"
    ),

    Exercise(
        id = "u142_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "垃圾 分类 是 实现 资源 循环 利用 的 第一 个 关键 环节",
        targetPinyin = "Lājī fēnlèi shì shíxiàn zīyuán xúnhuán lìyòng de dìyī gè guānjiàn huánjié",
        targetTranslation = "Pemilahan sampah adalah tahap kunci pertama untuk mewujudkan pemanfaatan daur ulang sumber daya.",
        options = listOf(
            "Pemilahan sampah adalah tahap kunci pertama untuk mewujudkan pemanfaatan daur ulang sumber daya.",
            "Pemanasan ringan adalah langkah penting sebelum memulai latihan lari jarak jauh.",
            "Sarapan bergizi adalah kebiasaan baik untuk menjaga energi sepanjang pagi.",
            "Menyiram tanaman adalah kegiatan santai yang disukai nenek setiap sore hari."
        ),
        correctAnswer = "Pemilahan sampah adalah tahap kunci pertama untuk mewujudkan pemanfaatan daur ulang sumber daya.",
        audioToSpeak = "垃圾分类是实现资源循环利用的第一个关键环节。"
    ),

    Exercise(
        id = "u142_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 干净 的 塑料瓶 和 旧 报纸 放 进 可 回收 垃圾桶",
        targetPinyin = "Qǐng bǎ gānjìng de sùliàopíng hé jiù bàozhǐ fàng jìn kě huíshōu lājītǒng",
        targetTranslation = "Tolong masukkan botol plastik bersih dan koran bekas ke dalam tempat sampah daur ulang.",
        options = listOf(
            "Tolong masukkan botol plastik bersih dan koran bekas ke dalam tempat sampah daur ulang.",
            "Tolong letakkan buku yang sudah selesai dibaca di atas meja pengembalian perpustakaan.",
            "Tolong matikan kompor gas setelah air di dalam panci mendidih sempurna.",
            "Tolong siapkan tiket dan kartu identitas sebelum memasuki gerbang keberangkatan kereta."
        ),
        correctAnswer = "Tolong masukkan botol plastik bersih dan koran bekas ke dalam tempat sampah daur ulang.",
        audioToSpeak = "请把干净的塑料瓶和旧报纸放进可回收垃圾桶。"
    ),

    Exercise(
        id = "u142_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "小区 门口 新 设 了 一 个 旧 衣物 环保 回收 箱",
        targetPinyin = "Xiǎoqū ménkǒu xīn shè le yí gè jiù yīwù huánbǎo huíshōu xiāng",
        targetTranslation = "Di depan gerbang kompleks baru dipasang sebuah kotak daur ulang pakaian bekas ramah lingkungan.",
        sentenceWithBlank = "Di depan gerbang kompleks baru dipasang sebuah kotak ________ pakaian bekas ramah lingkungan.",
        options = listOf("daur ulang", "penghematan", "kebebasan", "hakikat"),
        correctAnswer = "daur ulang",
        audioToSpeak = "小区门口新设了一个旧衣物环保回收箱。"
    ),

    Exercise(
        id = "u142_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap tahap produksi harus memenuhi standar ramah lingkungan.",
        targetHanzi = "每 个 生产 环节 都 要 符合 环保 标准",
        targetPinyin = "Měi gè shēngchǎn huánjié dōu yào fúhé huánbǎo biāozhǔn",
        wordChips = listOf("每:Měi", "个:gè", "生产:shēngchǎn", "环节:huánjié", "都:dōu", "要:yào", "符合:fúhé", "环保:huánbǎo", "标准:biāozhǔn"),
        correctAnswer = "每,个,生产,环节,都,要,符合,环保,标准",
        illustrationRes = 0,
        audioToSpeak = "每个生产环节都要符合环保标准。"
    ),

    Exercise(
        id = "u142_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kertas bekas dapat didaur ulang menjadi kertas baru yang berguna.",
        targetHanzi = "废纸 经过 回收 可以 重新 造纸",
        targetPinyin = "Fèizhǐ jīngguò huíshōu kěyǐ chóngxīn zàozhǐ",
        wordChips = listOf("废纸:Fèizhǐ", "经过:jīngguò", "回收:huíshōu", "可以:kěyǐ", "重新:chóngxīn", "造纸:zàozhǐ"),
        correctAnswer = "废纸,经过,回收,可以,重新,造纸",
        audioToSpeak = "废纸经过回收可以重新造纸。"
    )
)

val bab142Stage3Part2Exercises = listOf(
    Exercise(
        id = "u142_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节省",
        targetPinyin = "jiéshěng",
        targetTranslation = "menghemat",
        correctAnswer = "menghemat",
        audioToSpeak = "节省",
        pictureOptions = listOf(
            PictureOption("u142_s3_p2_q1_o_1", "menghemat", "", R.drawable.art_yuan_currency, true),
            PictureOption("u142_s3_p2_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u142_s3_p2_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u142_s3_p2_q1_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u142_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "能干",
        targetPinyin = "nénggàn",
        targetTranslation = "cakap / terampil / cekatan",
        correctAnswer = "cakap / terampil / cekatan",
        audioToSpeak = "能干",
        pictureOptions = listOf(
            PictureOption("u142_s3_p2_q2_o_1", "cakap / terampil / cekatan", "", R.drawable.art_work_gentleman, true),
            PictureOption("u142_s3_p2_q2_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u142_s3_p2_q2_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u142_s3_p2_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u142_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s3_p2_q3_1", "节省", "jiéshěng", "menghemat"),
            MatchPairItem("u142_s3_p2_q3_2", "能干", "nénggàn", "cakap / cekatan"),
            MatchPairItem("u142_s3_p2_q3_3", "水电", "shuǐdiàn", "air dan listrik"),
            MatchPairItem("u142_s3_p2_q3_4", "时间", "shíjiān", "waktu")
        )
    ),

    Exercise(
        id = "u142_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghemat",
        sentenceWithBlank = "节省 (________)",
        targetHanzi = "节省",
        targetPinyin = "jiéshěng",
        correctAnswer = "jiesheng",
        keyboardKeys = listOf("j", "i", "e", "s", "h", "n", "g", "a", "o", "u", "b", "d"),
        audioToSpeak = "节省"
    ),

    Exercise(
        id = "u142_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cakap / terampil / cekatan",
        sentenceWithBlank = "能干 (________)",
        targetHanzi = "能干",
        targetPinyin = "nénggàn",
        correctAnswer = "nenggan",
        keyboardKeys = listOf("n", "e", "g", "a", "i", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "能干"
    ),

    Exercise(
        id = "u142_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "随手 关灯 和 拧紧 水龙头 能 为 家里 节省 不少 水电费",
        targetPinyin = "Suíshǒu guāndēng hé nǐngjǐn shuǐlóngtóu néng wèi jiālǐ jiéshěng bùshǎo shuǐdiànfèi",
        targetTranslation = "Mematikan lampu dan menutup keran air rapat-rapat dapat menghemat banyak biaya listrik dan air rumah.",
        options = listOf(
            "Mematikan lampu dan menutup keran air rapat-rapat dapat menghemat banyak biaya listrik dan air rumah.",
            "Membaca koran pagi dan minum teh hangat adalah rutinitas favorit kakek setiap hari.",
            "Menata buku catatan dengan rapi memudahkan siswa mengulang materi menjelang ujian.",
            "Berjalan kaki bersama teman sepulang sekolah membuat perjalanan terasa sangat menyenangkan."
        ),
        correctAnswer = "Mematikan lampu dan menutup keran air rapat-rapat dapat menghemat banyak biaya listrik dan air rumah.",
        audioToSpeak = "随手关灯和拧紧水龙头能为家里节省不少水电费。"
    ),

    Exercise(
        id = "u142_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 位 年轻 的 环保 队长 非常 能干 很快 就 组织 好 了 活动",
        targetPinyin = "Zhè wèi niánqīng de huánbǎo duìzhǎng fēicháng nénggàn hěnkuài jiù zǔzhī hǎo le huódòng",
        targetTranslation = "Ketua tim lingkungan hidup yang muda ini sangat cakap, dengan cepat ia mengorganisasi acara dengan baik.",
        options = listOf(
            "Ketua tim lingkungan hidup yang muda ini sangat cakap, dengan cepat ia mengorganisasi acara dengan baik.",
            "Taman bunga di tepi danau ini sangat luas, banyak wisatawan menyewa sepeda untuk berkeliling.",
            "Restoran baru di depan stasiun ini sangat bersih, pelayanannya ramah dan cepat sekali.",
            "Perpustakaan umum di pusat kota ini sangat nyaman, koleksi buku anaknya sangat lengkap."
        ),
        correctAnswer = "Ketua tim lingkungan hidup yang muda ini sangat cakap, dengan cepat ia mengorganisasi acara dengan baik.",
        audioToSpeak = "这位年轻的环保队长非常能干很快就组织好了活动。"
    ),

    Exercise(
        id = "u142_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "乘坐 地铁 上班 不仅 环保 还 能 节省 很多 路上 时间",
        targetPinyin = "Chéngzuò dìtiě shàngbān bùjǐn huánbǎo hái néng jiéshěng hěnduō lùshàng shíjiān",
        targetTranslation = "Naik kereta bawah tanah ke kantor tidak hanya ramah lingkungan, tetapi juga menghemat banyak waktu di jalan.",
        sentenceWithBlank = "Naik kereta bawah tanah ke kantor tidak hanya ramah lingkungan, tetapi juga ________ banyak waktu di jalan.",
        options = listOf("menghemat", "menabrak", "ragu-ragu", "kembali"),
        correctAnswer = "menghemat",
        audioToSpeak = "乘坐地铁上班不仅环保还能节省很多路上时间。"
    ),

    Exercise(
        id = "u142_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik perempuanku sangat cekatan, ia pandai memasak dan berkebun.",
        targetHanzi = "妹妹 非常 能干 又 会 做饭 又 会 种花",
        targetPinyin = "Mèimei fēicháng nénggàn yòu huì zuòfàn yòu huì zhònghuā",
        wordChips = listOf("妹妹:Mèimei", "非常:fēicháng", "能干:nénggàn", "又:yòu", "会:huì", "做饭:zuòfàn", "又:yòu", "会:huì", "种花:zhònghuā"),
        correctAnswer = "妹妹,非常,能干,又,会,做饭,又,会,种花",
        illustrationRes = 0,
        audioToSpeak = "妹妹非常能干又会做饭又会种花。"
    ),

    Exercise(
        id = "u142_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menggunakan kedua sisi kertas dapat menghemat banyak sumber daya hutan.",
        targetHanzi = "双面 打印 能 节省 大量 纸张",
        targetPinyin = "Shuāngmiàn dǎyìn néng jiéshěng dàliàng zhǐzhāng",
        wordChips = listOf("双面:Shuāngmiàn", "打印:dǎyìn", "能:néng", "节省:jiéshěng", "大量:dàliàng", "纸张:zhǐzhāng"),
        correctAnswer = "双面,打印,能,节省,大量,纸张",
        audioToSpeak = "双面打印能节省大量纸张。"
    )
)
