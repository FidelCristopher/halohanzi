package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 129 (New HSK 5) — Stage 2: 湿, 手段, 手术, 手套
val bab129Stage2Part1Exercises = listOf(
    Exercise(
        id = "u129_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "湿",
        targetPinyin = "shī",
        targetTranslation = "lembap / basah",
        correctAnswer = "lembap / basah",
        audioToSpeak = "湿",
        pictureOptions = listOf(
            PictureOption("u129_s2_p1_q1_o_1", "lembap / basah", "", R.drawable.art_weather_rain, true),
            PictureOption("u129_s2_p1_q1_o_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u129_s2_p1_q1_o_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u129_s2_p1_q1_o_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u129_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手段",
        targetPinyin = "shǒuduàn",
        targetTranslation = "cara / metode",
        correctAnswer = "cara / metode",
        audioToSpeak = "手段",
        pictureOptions = listOf(
            PictureOption("u129_s2_p1_q2_o_1", "cara / metode", "", R.drawable.art_work_clipboard, true),
            PictureOption("u129_s2_p1_q2_o_2", "kamar tidur", "", R.drawable.art_fam_room, false),
            PictureOption("u129_s2_p1_q2_o_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u129_s2_p1_q2_o_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u129_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s2_p1_q3_1", "湿", "shī", "lembap / basah"),
            MatchPairItem("u129_s2_p1_q3_2", "手段", "shǒuduàn", "cara / metode"),
            MatchPairItem("u129_s2_p1_q3_3", "潮湿", "cháoshī", "lembap"),
            MatchPairItem("u129_s2_p1_q3_4", "治疗", "zhìliáo", "pengobatan")
        )
    ),

    Exercise(
        id = "u129_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lembap / basah",
        sentenceWithBlank = "湿 (________)",
        targetHanzi = "湿",
        targetPinyin = "shī",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "湿"
    ),

    Exercise(
        id = "u129_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cara / metode",
        sentenceWithBlank = "手段 (________)",
        targetHanzi = "手段",
        targetPinyin = "shǒuduàn",
        correctAnswer = "shouduan",
        keyboardKeys = listOf("s", "h", "o", "u", "d", "a", "n", "e", "i", "b", "g", "j"),
        audioToSpeak = "手段"
    ),

    Exercise(
        id = "u129_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚 洗完 头发 要 及时 吹干 湿 头发 睡觉 容易 着凉",
        targetPinyin = "Gāng xǐwán tóufa yào jíshí chuīgān shī tóufa shuìjiào róngyì zháoliáng",
        targetTranslation = "Usai keramas segera keringkan rambut, tidur dengan rambut basah mudah masuk angin.",
        options = listOf(
            "Usai keramas segera keringkan rambut, tidur dengan rambut basah mudah masuk angin.",
            "Usai makan malam istirahatlah sebentar sebelum mulai berolahraga ringan.",
            "Usai pulang kerja cuci tangan dan wajah terlebih dahulu agar tubuh segar.",
            "Usai berolahraga minumlah air putih secukupnya untuk mengganti cairan tubuh."
        ),
        correctAnswer = "Usai keramas segera keringkan rambut, tidur dengan rambut basah mudah masuk angin.",
        audioToSpeak = "刚洗完头发要及时吹干湿头发睡觉容易着凉。"
    ),

    Exercise(
        id = "u129_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现代 影像 检查 已 成为 临床 诊断 的 重要 手段",
        targetPinyin = "Xiàndài yǐngxiàng jiǎnchá yǐ chéngwéi línchuáng zhěnduàn de zhòngyào shǒuduàn",
        targetTranslation = "Pemeriksaan pencitraan modern telah menjadi metode penting dalam diagnosis klinis.",
        options = listOf(
            "Pemeriksaan pencitraan modern telah menjadi metode penting dalam diagnosis klinis.",
            "Pembelajaran daring interaktif telah menjadi pilihan populer pelajar masa kini.",
            "Transportasi kereta listrik telah menjadi tulang punggung perjalanan antar kota.",
            "Penerangan tenaga surya telah menjadi solusi hemat energi di taman kota."
        ),
        correctAnswer = "Pemeriksaan pencitraan modern telah menjadi metode penting dalam diagnosis klinis.",
        audioToSpeak = "现代影像检查已成为临床诊断的重要手段。"
    ),

    Exercise(
        id = "u129_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "梅雨 季节 空气 很 湿 药品 要 注意 密封 保存",
        targetPinyin = "Méiyǔ jìjié kōngqì hěn shī yàopǐn yào zhùyì mìfēng bǎocún",
        targetTranslation = "Pada musim hujan udara sangat lembap, obat-obatan harus disimpan tertutup rapat.",
        sentenceWithBlank = "Pada musim hujan udara sangat ________, obat-obatan harus disimpan tertutup rapat.",
        options = listOf("lembap", "patah", "bekas", "kering"),
        correctAnswer = "lembap",
        audioToSpeak = "梅雨季节空气很湿药品要注意密封保存。"
    ),

    Exercise(
        id = "u129_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Baju saya basah kehujanan, saya ganti baju kering dulu ya.",
        targetHanzi = "我 的 衣服 被 雨 淋 湿 了",
        targetPinyin = "Wǒ de yīfu bèi yǔ lín shī le",
        wordChips = listOf("我:Wǒ", "的:de", "衣服:yīfu", "被:bèi", "雨:yǔ", "淋:lín", "湿:shī", "了:le"),
        correctAnswer = "我,的,衣服,被,雨,淋,湿,了",
        illustrationRes = 0,
        audioToSpeak = "我的衣服被雨淋湿了。"
    ),

    Exercise(
        id = "u129_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Olahraga teratur adalah cara efektif menjaga kesehatan jantung.",
        targetHanzi = "运动 是 保持 健康 的 好 手段",
        targetPinyin = "Yùndòng shì bǎochí jiànkāng de hǎo shǒuduàn",
        wordChips = listOf("运动:Yùndòng", "是:shì", "保持:bǎochí", "健康:jiànkāng", "的:de", "好:hǎo", "手段:shǒuduàn"),
        correctAnswer = "运动,是,保持,健康,的,好,手段",
        audioToSpeak = "运动是保持健康的好手段。"
    )
)

val bab129Stage2Part2Exercises = listOf(
    Exercise(
        id = "u129_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手术",
        targetPinyin = "shǒushù",
        targetTranslation = "operasi medis",
        correctAnswer = "operasi medis",
        audioToSpeak = "手术",
        pictureOptions = listOf(
            PictureOption("u129_s2_p2_q1_o_1", "operasi medis", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u129_s2_p2_q1_o_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u129_s2_p2_q1_o_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u129_s2_p2_q1_o_4", "kebugaran", "", R.drawable.art_sport_fitness, false)
        )
    ),

    Exercise(
        id = "u129_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手套",
        targetPinyin = "shǒutào",
        targetTranslation = "sarung tangan",
        correctAnswer = "sarung tangan",
        audioToSpeak = "手套",
        pictureOptions = listOf(
            PictureOption("u129_s2_p2_q2_o_1", "sarung tangan", "", R.drawable.art_cloth_coat, true),
            PictureOption("u129_s2_p2_q2_o_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u129_s2_p2_q2_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u129_s2_p2_q2_o_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u129_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s2_p2_q3_1", "手术", "shǒushù", "operasi medis"),
            MatchPairItem("u129_s2_p2_q3_2", "手套", "shǒutào", "sarung tangan"),
            MatchPairItem("u129_s2_p2_q3_3", "成功", "chénggōng", "berhasil"),
            MatchPairItem("u129_s2_p2_q3_4", "无菌", "wújūn", "steril")
        )
    ),

    Exercise(
        id = "u129_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "operasi medis",
        sentenceWithBlank = "手术 (________)",
        targetHanzi = "手术",
        targetPinyin = "shǒushù",
        correctAnswer = "shoushu",
        keyboardKeys = listOf("s", "h", "o", "u", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "手术"
    ),

    Exercise(
        id = "u129_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sarung tangan",
        sentenceWithBlank = "手套 (________)",
        targetHanzi = "手套",
        targetPinyin = "shǒutào",
        correctAnswer = "shoutao",
        keyboardKeys = listOf("s", "h", "o", "u", "t", "a", "e", "i", "b", "d", "g", "j"),
        audioToSpeak = "手套"
    ),

    Exercise(
        id = "u129_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手术 非常 成功 医生 说 休养 两 周 就 能 康复",
        targetPinyin = "Shǒushù fēicháng chénggōng yīshēng shuō xiūyǎng liǎng zhōu jiù néng kāngfù",
        targetTranslation = "Operasinya sangat berhasil, dokter berkata istirahat dua minggu sudah bisa pulih.",
        options = listOf(
            "Operasinya sangat berhasil, dokter berkata istirahat dua minggu sudah bisa pulih.",
            "Pameran seninya sangat ramai, panitia memperpanjang waktu kunjungan tiga hari.",
            "Pelatihan kerjanya sangat bermanfaat, seluruh peserta mendapat sertifikat resmi.",
            "Perjalanan keretanya sangat nyaman, penumpang tiba di tujuan tepat waktu."
        ),
        correctAnswer = "Operasinya sangat berhasil, dokter berkata istirahat dua minggu sudah bisa pulih.",
        audioToSpeak = "手术非常成功医生说休养两周就能康复。"
    ),

    Exercise(
        id = "u129_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医生 在 做 检查 前 会 先 戴 上 干净 的 医用 手套",
        targetPinyin = "Yīshēng zài zuò jiǎnchá qián huì xiān dài shang gānjìng de yīyòng shǒutào",
        targetTranslation = "Sebelum memeriksa pasien, dokter mengenakan sarung tangan medis yang bersih terlebih dahulu.",
        options = listOf(
            "Sebelum memeriksa pasien, dokter mengenakan sarung tangan medis yang bersih terlebih dahulu.",
            "Sebelum memasak hidangan, koki mencuci bersih seluruh sayuran dan peralatan dapur.",
            "Sebelum berangkat mendaki, pendaki mengecek perlengkapan obat dan senter cadangan.",
            "Sebelum memulai rapat, sekretaris membagikan salinan agenda kepada seluruh peserta."
        ),
        correctAnswer = "Sebelum memeriksa pasien, dokter mengenakan sarung tangan medis yang bersih terlebih dahulu.",
        audioToSpeak = "医生在做检查前会先戴上干净的医用手套。"
    ),

    Exercise(
        id = "u129_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "冬天 室外 特别 冷 出门 骑车 记得 戴 上 保暖 手套",
        targetPinyin = "Dōngtiān shìwài tèbié lěng chūmén qíchē jìde dài shang bǎonuǎn shǒutào",
        targetTranslation = "Saat musim dingin di luar sangat dingin, ingat pakai sarung tangan hangat saat bersepeda.",
        sentenceWithBlank = "Saat musim dingin di luar sangat dingin, ingat pakai ________ hangat saat bersepeda.",
        options = listOf("sarung tangan", "prosedur", "poliklinik", "diagnosis"),
        correctAnswer = "sarung tangan",
        audioToSpeak = "冬天室外特别冷出门骑车记得戴上保暖手套。"
    ),

    Exercise(
        id = "u129_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah menjalani operasi mata, penglihatan kakek kembali jernih.",
        targetHanzi = "手术 后 爷爷 的 视力 恢复 了",
        targetPinyin = "Shǒushù hòu yéye de shìlì huīfù le",
        wordChips = listOf("手术:Shǒushù", "后:hòu", "爷爷:yéye", "的:de", "视力:shìlì", "恢复:huīfù", "了:le"),
        correctAnswer = "手术,后,爷爷,的,视力,恢复,了",
        illustrationRes = 0,
        audioToSpeak = "手术后爷爷的视力恢复了。"
    ),

    Exercise(
        id = "u129_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat mencuci piring di musim dingin, ibu memakai sarung tangan karet.",
        targetHanzi = "妈妈 戴 着 手套 清洗 碗盘",
        targetPinyin = "Māma dài zhe shǒutào qīngxǐ wǎnpán",
        wordChips = listOf("妈妈:Māma", "戴:dài", "着:zhe", "手套:shǒutào", "清洗:qīngxǐ", "碗盘:wǎnpán"),
        correctAnswer = "妈妈,戴,着,手套,清洗,碗盘",
        audioToSpeak = "妈妈戴着手套清洗碗盘。"
    )
)
