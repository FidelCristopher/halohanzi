package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab182Stage5Part1Exercises = listOf(
    Exercise(
        id = "u182_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要不",
        targetPinyin = "yàobù",
        targetTranslation = "bagaimana kalau / atau",
        correctAnswer = "bagaimana kalau / atau",
        audioToSpeak = "要不",
        pictureOptions = listOf(
            PictureOption("u182_s5_p1_opt1_1", "bagaimana kalau / atau", "", R.drawable.art_log_question, true),
            PictureOption("u182_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u182_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u182_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u182_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要不是",
        targetPinyin = "yàobúshì",
        targetTranslation = "kalau bukan karena",
        correctAnswer = "kalau bukan karena",
        audioToSpeak = "要不是",
        pictureOptions = listOf(
            PictureOption("u182_s5_p1_opt2_1", "kalau bukan karena", "", R.drawable.art_rel_care, true),
            PictureOption("u182_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u182_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u182_s5_p1_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u182_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s5_p1_m3_1", "要不", "yàobù", "bagaimana kalau / atau"),
            MatchPairItem("u182_s5_p1_m3_2", "要不是", "yàobúshì", "kalau bukan karena"),
            MatchPairItem("u182_s5_p1_m3_3", "以及", "yǐjí", "serta / dan juga"),
            MatchPairItem("u182_s5_p1_m3_4", "因而", "yīn'ér", "oleh karena itu / sehingga")
        )
    ),

    Exercise(
        id = "u182_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagaimana kalau / atau",
        sentenceWithBlank = "要不 (________)",
        targetHanzi = "要不",
        targetPinyin = "yàobù",
        correctAnswer = "yaobu",
        keyboardKeys = listOf("y", "a", "o", "b", "u", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "要不"
    ),

    Exercise(
        id = "u182_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kalau bukan karena",
        sentenceWithBlank = "要不是 (________)",
        targetHanzi = "要不是",
        targetPinyin = "yàobúshì",
        correctAnswer = "yaobushi",
        keyboardKeys = listOf("y", "a", "o", "b", "u", "s", "h", "i", "e", "n", "g", "t"),
        audioToSpeak = "要不是"
    ),

    Exercise(
        id = "u182_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 下雨 了 ， 要不 我们 改天 再 去 爬山 吧 。",
        targetPinyin = "Wàimiàn xiàyǔ le , yàobù wǒmen gǎitiān zài qù páshān ba .",
        targetTranslation = "Di luar turun hujan, bagaimana kalau kita lain hari saja mendaki gunungnya.",
        correctAnswer = "Di luar turun hujan, bagaimana kalau kita lain hari saja mendaki gunungnya.",
        audioToSpeak = "外面下雨了，要不我们改天再去爬山吧。",
        options = listOf(
            "Di luar turun hujan, bagaimana kalau kita lain hari saja mendaki gunungnya.",
            "Kalau bukan karena bantuanmu, saya pasti sudah terlambat.",
            "Pameran ini menampilkan lukisan, foto, serta karya patung.",
            "Ia selalu jujur, oleh karena itu dipercaya banyak orang."
        )
    ),

    Exercise(
        id = "u182_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "要不是 你 及时 提醒 ， 我 差点 忘 带 护照 了 。",
        targetPinyin = "Yàobúshì nǐ jíshí tíxǐng , wǒ chàdiǎn wàng dài hùzhào le .",
        targetTranslation = "Kalau bukan karena kamu mengingatkan tepat waktu, saya hampir lupa bawa paspor.",
        correctAnswer = "Kalau bukan karena kamu mengingatkan tepat waktu, saya hampir lupa bawa paspor.",
        illustrationRes = 0,
        audioToSpeak = "要不是你及时提醒，我差点忘带护照了。",
        options = listOf(
            "Kalau bukan karena kamu mengingatkan tepat waktu, saya hampir lupa bawa paspor.",
            "Bagaimana kalau malam ini kita makan di restoran baru itu?",
            "Harga tiket sudah termasuk makan siang serta minuman.",
            "Jalan ini sangat sempit sehingga sering macet."
        )
    ),

    Exercise(
        id = "u182_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu capek ya, bagaimana kalau istirahat sebentar dulu baru lanjut menulis?",
        targetHanzi = "你 累 了 吧 ， 要不 先 休息 一会儿 再 写 ？",
        targetPinyin = "Nǐ lèi le ba , yàobù xiān xiūxi yíhuìr zài xiě ?",
        wordChips = listOf("你:Nǐ", "累:lèi", "了:le", "吧:ba", "，:,", "要不:yàobù", "先:xiān", "休息:xiūxi", "一会儿:yíhuìr", "再:zài", "写:xiě", "？:?"),
        correctAnswer = "你,累,了,吧,，,要不,先,休息,一会儿,再,写,？",
        illustrationRes = 0,
        audioToSpeak = "你累了吧，要不先休息一会儿再写？"
    ),

    Exercise(
        id = "u182_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kalau bukan karena macet di jalan, kami sudah tiba di stasiun sejak tadi.",
        targetHanzi = "要不是 路上 堵车 ， 我们 早 就 到 车站 了 。",
        targetPinyin = "Yàobúshì lùshàng dǔchē , wǒmen zǎo jiù dào chēzhàn le .",
        wordChips = listOf("要不是:Yàobúshì", "路上:lùshàng", "堵车:dǔchē", "，:,", "我们:wǒmen", "早:zǎo", "就:jiù", "到:dào", "车站:chēzhàn", "了:le", "。:."),
        correctAnswer = "要不是,路上,堵车,，,我们,早,就,到,车站,了,。",
        audioToSpeak = "要不是路上堵车，我们早就到车站了。"
    ),

    Exercise(
        id = "u182_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bagaimana kalau kamu yang pilih film, saya yang beli popcorn.",
        targetHanzi = "要不 你 来 挑 电影 ， 我 负责 买 爆米花 。",
        targetPinyin = "Yàobù nǐ lái tiāo diànyǐng , wǒ fùzé mǎi bàomǐhuā .",
        wordChips = listOf("要不:Yàobù", "你:nǐ", "来:lái", "挑:tiāo", "电影:diànyǐng", "，:,", "我:wǒ", "负责:fùzé", "买:mǎi", "爆米花:bàomǐhuā", "。:."),
        correctAnswer = "要不,你,来,挑,电影,，,我,负责,买,爆米花,。",
        audioToSpeak = "要不你来挑电影，我负责买爆米花。"
    )
)

val bab182Stage5Part2Exercises = listOf(
    Exercise(
        id = "u182_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以及",
        targetPinyin = "yǐjí",
        targetTranslation = "serta / dan juga",
        correctAnswer = "serta / dan juga",
        audioToSpeak = "以及",
        pictureOptions = listOf(
            PictureOption("u182_s5_p2_opt1_1", "serta / dan juga", "", R.drawable.art_etq_gift, true),
            PictureOption("u182_s5_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u182_s5_p2_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u182_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u182_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因而",
        targetPinyin = "yīn'ér",
        targetTranslation = "oleh karena itu / sehingga",
        correctAnswer = "oleh karena itu / sehingga",
        audioToSpeak = "因而",
        pictureOptions = listOf(
            PictureOption("u182_s5_p2_opt2_1", "oleh karena itu / sehingga", "", R.drawable.art_pos_right, true),
            PictureOption("u182_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u182_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u182_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u182_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s5_p2_m3_1", "要不", "yàobù", "bagaimana kalau / atau"),
            MatchPairItem("u182_s5_p2_m3_2", "要不是", "yàobúshì", "kalau bukan karena"),
            MatchPairItem("u182_s5_p2_m3_3", "以及", "yǐjí", "serta / dan juga"),
            MatchPairItem("u182_s5_p2_m3_4", "因而", "yīn'ér", "oleh karena itu / sehingga")
        )
    ),

    Exercise(
        id = "u182_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "serta / dan juga",
        sentenceWithBlank = "以及 (________)",
        targetHanzi = "以及",
        targetPinyin = "yǐjí",
        correctAnswer = "yiji",
        keyboardKeys = listOf("y", "i", "j", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "以及"
    ),

    Exercise(
        id = "u182_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "oleh karena itu / sehingga",
        sentenceWithBlank = "因而 (________)",
        targetHanzi = "因而",
        targetPinyin = "yīn'ér",
        correctAnswer = "yiner",
        keyboardKeys = listOf("y", "i", "n", "e", "r", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "因而"
    ),

    Exercise(
        id = "u182_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 适合 散步 、 跑步 以及 周末 家庭 野餐 。",
        targetPinyin = "Zhèlǐ shìhé sànbù , pǎobù yǐjí zhōumò jiātíng yěcān .",
        targetTranslation = "Di sini cocok untuk jalan santai, lari, serta piknik keluarga akhir pekan.",
        correctAnswer = "Di sini cocok untuk jalan santai, lari, serta piknik keluarga akhir pekan.",
        audioToSpeak = "这里适合散步、跑步以及周末家庭野餐。",
        options = listOf(
            "Di sini cocok untuk jalan santai, lari, serta piknik keluarga akhir pekan.",
            "Produk ini awet dan murah, oleh karena itu sangat laris.",
            "Bagaimana kalau kita pesan teh hangat saja?",
            "Kalau bukan karena payungmu, saya pasti kehujanan."
        )
    ),

    Exercise(
        id = "u182_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 家 店 菜品 新鲜 又 实惠 ， 因而 回头客 特别 多 。",
        targetPinyin = "Zhè jiā diàn càipǐn xīnxiān yòu shíhuì , yīn'ér huítóukè tèbié duō .",
        targetTranslation = "Kedai ini makanannya segar dan terjangkau, oleh karena itu pelanggannya sangat banyak.",
        correctAnswer = "Kedai ini makanannya segar dan terjangkau, oleh karena itu pelanggannya sangat banyak.",
        illustrationRes = 0,
        audioToSpeak = "这家店菜品新鲜又实惠，因而回头客特别多。",
        options = listOf(
            "Kedai ini makanannya segar dan terjangkau, oleh karena itu pelanggannya sangat banyak.",
            "Acara ini dihadiri mahasiswa, dosen, serta alumni kampus.",
            "Bagaimana kalau kita mulai rapat lima menit lagi?",
            "Kalau bukan karena latihan keras, tim kami takkan menang."
        )
    ),

    Exercise(
        id = "u182_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan isi nama, nomor telepon, serta alamat email Anda.",
        targetHanzi = "请 填写 您 的 姓名 、 电话 以及 电子 邮箱 。",
        targetPinyin = "Qǐng tiánxiě nín de xìngmíng , diànhuà yǐjí diànzǐ yóuxiāng .",
        wordChips = listOf("请:Qǐng", "填写:tiánxiě", "您:nín", "的:de", "姓名:xìngmíng", "、:,", "电话:diànhuà", "以及:yǐjí", "电子:diànzǐ", "邮箱:yóuxiāng", "。:."),
        correctAnswer = "请,填写,您,的,姓名,、,电话,以及,电子,邮箱,。",
        illustrationRes = 0,
        audioToSpeak = "请填写您的姓名、电话以及电子邮箱。"
    ),

    Exercise(
        id = "u182_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia mempersiapkan diri dengan matang, sehingga tampil sangat tenang saat wawancara.",
        targetHanzi = "她 准备 充分 ， 因而 面试 表现 得 非常 从容 。",
        targetPinyin = "Tā zhǔnbèi chōngfèn , yīn'ér miànshì biǎoxiàn de fēicháng cóngróng .",
        wordChips = listOf("她:Tā", "准备:zhǔnbèi", "充分:chōngfèn", "，:,", "因而:yīn'ér", "面试:miànshì", "表现:biǎoxiàn", "得:de", "非常:fēicháng", "从容:cóngróng", "。:."),
        correctAnswer = "她,准备,充分,，,因而,面试,表现,得,非常,从容,。",
        audioToSpeak = "她准备充分，因而面试表现得非常从容。"
    ),

    Exercise(
        id = "u182_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Transportasi di sini praktis, oleh karena itu menarik banyak anak muda tinggal di sini.",
        targetHanzi = "这里 交通 便利 ， 因而 吸引 了 许多 年轻人 居住 。",
        targetPinyin = "Zhèlǐ jiāotōng biànlì , yīn'ér xīyǐn le xǔduō niánqīngrén jūzhù .",
        wordChips = listOf("这里:Zhèlǐ", "交通:jiāotōng", "便利:biànlì", "，:,", "因而:yīn'ér", "吸引:xīyǐn", "了:le", "许多:xǔduō", "年轻人:niánqīngrén", "居住:jūzhù", "。:."),
        correctAnswer = "这里,交通,便利,，,因而,吸引,了,许多,年轻人,居住,。",
        audioToSpeak = "这里交通便利，因而吸引了许多年轻人居住。"
    )
)
