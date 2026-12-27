package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab176Stage5Part1Exercises = listOf(
    Exercise(
        id = "u176_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "先进",
        targetPinyin = "xiānjìn",
        targetTranslation = "maju / canggih",
        correctAnswer = "maju / canggih",
        audioToSpeak = "先进",
        pictureOptions = listOf(
            PictureOption("u176_s5_p1_opt1_1", "maju / canggih", "", R.drawable.art_gram_future, true),
            PictureOption("u176_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u176_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u176_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u176_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乙",
        targetPinyin = "yǐ",
        targetTranslation = "pihak kedua / B",
        correctAnswer = "pihak kedua / B",
        audioToSpeak = "乙",
        pictureOptions = listOf(
            PictureOption("u176_s5_p1_opt2_1", "pihak kedua / B", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u176_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u176_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u176_s5_p1_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u176_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s5_p1_m3_1", "先进", "xiānjìn", "maju / canggih"),
            MatchPairItem("u176_s5_p1_m3_2", "乙", "yǐ", "pihak kedua / B"),
            MatchPairItem("u176_s5_p1_m3_3", "早期", "zǎoqī", "periode awal"),
            MatchPairItem("u176_s5_p1_m3_4", "早晚", "zǎowǎn", "cepat atau lambat / pagi-malam")
        )
    ),

    Exercise(
        id = "u176_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "maju / canggih",
        sentenceWithBlank = "先进 (________)",
        targetHanzi = "先进",
        targetPinyin = "xiānjìn",
        correctAnswer = "xianjin",
        keyboardKeys = listOf("x", "i", "a", "n", "j", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "先进"
    ),

    Exercise(
        id = "u176_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pihak kedua / B",
        sentenceWithBlank = "乙 (________)",
        targetHanzi = "乙",
        targetPinyin = "yǐ",
        correctAnswer = "yi",
        keyboardKeys = listOf("y", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "乙"
    ),

    Exercise(
        id = "u176_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 医院 引进 了 世界 最 先进 的 检查 设备 。",
        targetPinyin = "Zhè jiā yīyuàn yǐnjìn le shìjiè zuì xiānjìn de jiǎnchá shèbèi .",
        targetTranslation = "Rumah sakit ini mendatangkan alat pemeriksaan paling canggih di dunia.",
        correctAnswer = "Rumah sakit ini mendatangkan alat pemeriksaan paling canggih di dunia.",
        audioToSpeak = "这家医院引进了世界最先进的检查设备。",
        options = listOf(
            "Rumah sakit ini mendatangkan alat pemeriksaan paling canggih di dunia.",
            "Pihak A dan Pihak B telah menyetujui seluruh isi kontrak.",
            "Ini adalah karya periode awal sang pelukis.",
            "Asal terus berusaha, cepat atau lambat kamu pasti berhasil."
        )
    ),

    Exercise(
        id = "u176_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "合同 中 明确 写明 了 甲 方 和 乙 方 的 责任 。",
        targetPinyin = "Hétong zhōng míngquè xiěmíng le jiǎ fāng hé yǐ fāng de zérèn .",
        targetTranslation = "Di dalam kontrak tertulis jelas tanggung jawab Pihak A dan Pihak B.",
        correctAnswer = "Di dalam kontrak tertulis jelas tanggung jawab Pihak A dan Pihak B.",
        illustrationRes = 0,
        audioToSpeak = "合同中明确写明了甲方和乙方的责任。",
        options = listOf(
            "Di dalam kontrak tertulis jelas tanggung jawab Pihak A dan Pihak B.",
            "Teknologi kereta cepat ini sangat maju dan nyaman.",
            "Pada periode awal internet, kecepatan akses masih lambat.",
            "Pagi dan malam di daerah pegunungan suhunya sangat sejuk."
        )
    ),

    Exercise(
        id = "u176_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita seharusnya aktif mempelajari pengalaman maju orang lain.",
        targetHanzi = "我们 应该 积极 学习 别人 的 先进 经验 。",
        targetPinyin = "Wǒmen yīnggāi jījí xuéxí biérén de xiānjìn jīngyàn .",
        wordChips = listOf("我们:Wǒmen", "应该:yīnggāi", "积极:jījí", "学习:xuéxí", "别人:biérén", "的:de", "先进:xiānjìn", "经验:jīngyàn", "。:."),
        correctAnswer = "我们,应该,积极,学习,别人,的,先进,经验,。",
        illustrationRes = 0,
        audioToSpeak = "我们应该积极学习别人的先进经验。"
    ),

    Exercise(
        id = "u176_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mohon teman-teman dari kelompok B bersiap naik panggung berbicara.",
        targetHanzi = "请 乙 组 的 同学 准备 上台 发言 。",
        targetPinyin = "Qǐng yǐ zǔ de tóngxué zhǔnbèi shàngtái fāyán .",
        wordChips = listOf("请:Qǐng", "乙:yǐ", "组:zǔ", "的:de", "同学:tóngxué", "准备:zhǔnbèi", "上台:shàngtái", "发言:fāyán", "。:."),
        correctAnswer = "请,乙,组,的,同学,准备,上台,发言,。",
        audioToSpeak = "请乙组的同学准备上台发言。"
    ),

    Exercise(
        id = "u176_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sistem canggih ini sangat meningkatkan efisiensi kerja.",
        targetHanzi = "这 套 先进 的 系统 大大 提高 了 工作 效率 。",
        targetPinyin = "Zhè tào xiānjìn de xìtǒng dàdà tígāo le gōngzuò xiàolǜ .",
        wordChips = listOf("这:Zhè", "套:tào", "先进:xiānjìn", "的:de", "系统:xìtǒng", "大大:dàdà", "提高:tígāo", "了:le", "工作:gōngzuò", "效率:xiàolǜ", "。:."),
        correctAnswer = "这,套,先进,的,系统,大大,提高,了,工作,效率,。",
        audioToSpeak = "这套先进的系统大大提高了工作效率。"
    )
)

val bab176Stage5Part2Exercises = listOf(
    Exercise(
        id = "u176_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早期",
        targetPinyin = "zǎoqī",
        targetTranslation = "periode awal",
        correctAnswer = "periode awal",
        audioToSpeak = "早期",
        pictureOptions = listOf(
            PictureOption("u176_s5_p2_opt1_1", "periode awal", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u176_s5_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u176_s5_p2_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u176_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u176_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早晚",
        targetPinyin = "zǎowǎn",
        targetTranslation = "cepat atau lambat / pagi-malam",
        correctAnswer = "cepat atau lambat / pagi-malam",
        audioToSpeak = "早晚",
        pictureOptions = listOf(
            PictureOption("u176_s5_p2_opt2_1", "cepat atau lambat / pagi-malam", "", R.drawable.art_cal_today, true),
            PictureOption("u176_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u176_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u176_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u176_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s5_p2_m3_1", "先进", "xiānjìn", "maju / canggih"),
            MatchPairItem("u176_s5_p2_m3_2", "乙", "yǐ", "pihak kedua / B"),
            MatchPairItem("u176_s5_p2_m3_3", "早期", "zǎoqī", "periode awal"),
            MatchPairItem("u176_s5_p2_m3_4", "早晚", "zǎowǎn", "cepat atau lambat / pagi-malam")
        )
    ),

    Exercise(
        id = "u176_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "periode awal",
        sentenceWithBlank = "早期 (________)",
        targetHanzi = "早期",
        targetPinyin = "zǎoqī",
        correctAnswer = "zaoqi",
        keyboardKeys = listOf("z", "a", "o", "q", "i", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "早期"
    ),

    Exercise(
        id = "u176_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cepat atau lambat / pagi-malam",
        sentenceWithBlank = "早晚 (________)",
        targetHanzi = "早晚",
        targetPinyin = "zǎowǎn",
        correctAnswer = "zaowan",
        keyboardKeys = listOf("z", "a", "o", "w", "n", "e", "i", "u", "g", "h", "s", "t"),
        audioToSpeak = "早晚"
    ),

    Exercise(
        id = "u176_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "博物馆 展出 了 电影 早期 发展 阶段 的 放映机 。",
        targetPinyin = "Bówùguǎn zhǎnchū le diànyǐng zǎoqī fāzhǎn jiēduàn de fàngyìngjī .",
        targetTranslation = "Museum memamerkan proyektor dari periode awal perkembangan film.",
        correctAnswer = "Museum memamerkan proyektor dari periode awal perkembangan film.",
        audioToSpeak = "博物馆展出了电影早期发展阶段的放映机。",
        options = listOf(
            "Museum memamerkan proyektor dari periode awal perkembangan film.",
            "Kebenaran cepat atau lambat pasti akan terungkap.",
            "Pabrik ini menggunakan mesin produksi yang sangat maju.",
            "Pihak B bertanggung jawab menyediakan bahan baku."
        )
    ),

    Exercise(
        id = "u176_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "只要 坚持 练习 ， 你 早晚 会 说 一 口 流利 的 中文 。",
        targetPinyin = "Zhǐyào jiānchí liànxí , nǐ zǎowǎn huì shuō yì kǒu liúlì de Zhōngwén .",
        targetTranslation = "Asal konsisten berlatih, cepat atau lambat kamu pasti lancar berbahasa Mandarin.",
        correctAnswer = "Asal konsisten berlatih, cepat atau lambat kamu pasti lancar berbahasa Mandarin.",
        illustrationRes = 0,
        audioToSpeak = "只要坚持练习，你早晚会说一口流利的中文。",
        options = listOf(
            "Asal konsisten berlatih, cepat atau lambat kamu pasti lancar berbahasa Mandarin.",
            "Karya periode awalnya memiliki gaya yang sangat sederhana.",
            "Konsep desain gedung ini sangat maju dan ramah lingkungan.",
            "Tim B berhasil mencetak gol pada menit terakhir."
        )
    ),

    Exercise(
        id = "u176_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bangunan ini didirikan pada periode awal abad lalu.",
        targetHanzi = "这 栋 建筑 是 上 世纪 早期 修建 的 。",
        targetPinyin = "Zhè dòng jiànzhù shì shàng shìjì zǎoqī xiūjiàn de .",
        wordChips = listOf("这:Zhè", "栋:dòng", "建筑:jiànzhù", "是:shì", "上:shàng", "世纪:shìjì", "早期:zǎoqī", "修建:xiūjiàn", "的:de", "。:."),
        correctAnswer = "这,栋,建筑,是,上,世纪,早期,修建,的,。",
        illustrationRes = 0,
        audioToSpeak = "这栋建筑是上世纪早期修建的。"
    ),

    Exercise(
        id = "u176_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim gugur perbedaan suhu pagi dan malam besar, hati-hati jangan masuk angin.",
        targetHanzi = "秋天 早晚 温差 大 ， 注意 不要 着凉 。",
        targetPinyin = "Qiūtiān zǎowǎn wēnchā dà , zhùyì búyào zháoliáng .",
        wordChips = listOf("秋天:Qiūtiān", "早晚:zǎowǎn", "温差:wēnchā", "大:dà", "，:,", "注意:zhùyì", "不要:búyào", "着凉:zháoliáng", "。:."),
        correctAnswer = "秋天,早晚,温差,大,，,注意,不要,着凉,。",
        audioToSpeak = "秋天早晚温差大，注意不要着凉。"
    ),

    Exercise(
        id = "u176_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan khawatir, masalah ini cepat atau lambat pasti selesai.",
        targetHanzi = "别 担心 ， 这 件 事 早晚 会 解决 的 。",
        targetPinyin = "Bié dānxīn , zhè jiàn shì zǎowǎn huì jiějué de .",
        wordChips = listOf("别:Bié", "担心:dānxīn", "，:,", "这:zhè", "件:jiàn", "事:shì", "早晚:zǎowǎn", "会:huì", "解决:jiějué", "的:de", "。:."),
        correctAnswer = "别,担心,，,这,件,事,早晚,会,解决,的,。",
        audioToSpeak = "别担心，这件事早晚会解决的。"
    )
)
