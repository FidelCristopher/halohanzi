package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab102Stage4Part1Exercises = listOf(
    Exercise(
        id = "u102_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "千克",
        targetPinyin = "qiānkè",
        targetTranslation = "kilogram",
        correctAnswer = "kilogram",
        audioToSpeak = "千克",
        pictureOptions = listOf(
            PictureOption("u102_s4_p1_opt1_1", "kilogram", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u102_s4_p1_opt1_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u102_s4_p1_opt1_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u102_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u102_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berat maksimal bagasi gratis maskapai ini adalah dua puluh kilogram per penumpang.",
        targetHanzi = "每 位 乘客 免费 托运 行李 不 超过 二十 千克 。",
        targetPinyin = "Měi wèi chéngkè miǎnfèi tuōyùn xíngli bù chāoguò èrshí qiānkè .",
        wordChips = listOf("每:Měi", "位:wèi", "乘客:chéngkè", "免费:miǎnfèi", "托运:tuōyùn", "行李:xíngli", "不:bù", "超过:chāoguò", "二十:èrshí", "千克:qiānkè", "。:."),
        correctAnswer = "每,位,乘客,免费,托运,行李,不,超过,二十,千克,。",
        audioToSpeak = "每位乘客免费托运行李不超过二十千克。"
    ),

    Exercise(
        id = "u102_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s4_p1_m3_1", "千克", "qiānkè", "kilogram (kg)"),
            MatchPairItem("u102_s4_p1_m3_2", "首", "shǒu", "satuan lagu / puisi"),
            MatchPairItem("u102_s4_p1_m3_3", "托运", "tuōyùn", "bagasi terdaftar"),
            MatchPairItem("u102_s4_p1_m3_4", "重量", "zhòngliàng", "bobot / berat")
        )
    ),

    Exercise(
        id = "u102_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kilogram",
        sentenceWithBlank = "千克 (________)",
        targetHanzi = "千克",
        targetPinyin = "qiānkè",
        correctAnswer = "qianke",
        keyboardKeys = listOf("q", "i", "a", "n", "k", "e", "o", "u", "g", "b", "d", "s"),
        audioToSpeak = "千克"
    ),

    Exercise(
        id = "u102_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penyanyi itu mempersembahkan tiga buah lagu klasik yang membuat seluruh penonton terpukau.",
        targetHanzi = "歌手 在 晚会 上 连续 演唱 了 三 首 经典 歌曲 。",
        targetPinyin = "Gēshǒu zài wǎnhuì shàng liánxù yǎnchàng le sān shǒu jīngdiǎn gēqǔ .",
        wordChips = listOf("歌手:Gēshǒu", "在:zài", "晚会:wǎnhuì", "上:shàng", "连续:liánxù", "演唱:yǎnchàng", "了:le", "三:sān", "首:shǒu", "经典:jīngdiǎn", "歌曲:gēqǔ", "。:."),
        correctAnswer = "歌手,在,晚会,上,连续,演唱,了,三,首,经典,歌曲,。",
        illustrationRes = 0,
        audioToSpeak = "歌手在晚会上连续演唱了三首经典歌曲。"
    ),

    Exercise(
        id = "u102_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 箱 新鲜 苹果 净重 恰好 是 十 千克 。",
        targetPinyin = "Zhè xiāng xīnxiān píngguǒ jìngzhòng qiàhǎo shì shí qiānkè .",
        targetTranslation = "Sekotak apel segar ini berat bersihnya tepat sepuluh kilogram.",
        correctAnswer = "Zhè xiāng xīnxiān píngguǒ jìngzhòng qiàhǎo shì shí qiānkè .\n这 箱 新鲜 苹果 净重 恰好 是 十 千克 。",
        options = listOf(
            "Zhè xiāng xīnxiān píngguǒ jìngzhòng qiàhǎo shì shí qiānkè .\n这 箱 新鲜 苹果 净重 恰好 是 十 千克 。",
            "Bàba měitiān qīdiǎn bàn qíchē qù gōngsī shàngbān .\n爸爸 每天 七点 半 骑车 去 公司 上班 。",
            "Jīntiān wǎnshang de yuèliang yòu yuán yòu míngliàng .\n今天 晚上 的 月亮 又 圆 又 明亮 。"
        ),
        audioToSpeak = "这箱新鲜苹果净重恰好是十千克。"
    ),

    Exercise(
        id = "u102_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "首",
        targetPinyin = "shǒu",
        targetTranslation = "satuan lagu / puisi",
        correctAnswer = "satuan lagu / puisi",
        audioToSpeak = "首",
        pictureOptions = listOf(
            PictureOption("u102_s4_p1_opt7_1", "satuan lagu / puisi", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u102_s4_p1_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u102_s4_p1_opt7_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u102_s4_p1_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u102_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satuan lagu / puisi",
        sentenceWithBlank = "首 (________)",
        targetHanzi = "首",
        targetPinyin = "shǒu",
        correctAnswer = "shou",
        keyboardKeys = listOf("s", "h", "o", "u", "a", "e", "i", "n", "g", "b", "d", "t"),
        audioToSpeak = "首"
    ),

    Exercise(
        id = "u102_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Murid-murid sudah hafal membaca sepuluh buah puisi klasik Dinasti Tang dengan lancar.",
        targetHanzi = "同学们 已经 会 背诵 十 首 著名 的 唐诗 了 。",
        targetPinyin = "Tóngxuémen yǐjīng huì bèisòng shí shǒu zhùmíng de Tángshī le .",
        wordChips = listOf("同学们:Tóngxuémen", "已经:yǐjīng", "会:huì", "背诵:bèisòng", "十:shí", "首:shǒu", "著名:zhùmíng", "的:de", "唐诗:Tángshī", "了:le", "。:."),
        correctAnswer = "同学们,已经,会,背诵,十,首,著名,的,唐诗,了,。",
        audioToSpeak = "同学们已经会背诵十首著名的唐诗了。"
    ),

    Exercise(
        id = "u102_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s4_p1_m10_1", "千克", "qiānkè", "seribu gram"),
            MatchPairItem("u102_s4_p1_m10_2", "首", "shǒu", "buah (lagu/puisi)"),
            MatchPairItem("u102_s4_p1_m10_3", "净重", "jìngzhòng", "berat bersih"),
            MatchPairItem("u102_s4_p1_m10_4", "背诵", "bèisòng", "menghafal")
        )
    )
)

val bab102Stage4Part2Exercises = listOf(
    Exercise(
        id = "u102_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数",
        targetPinyin = "shù",
        targetTranslation = "jumlah / angka / beberapa",
        correctAnswer = "jumlah / angka / beberapa",
        audioToSpeak = "数",
        pictureOptions = listOf(
            PictureOption("u102_s4_p2_opt1_1", "jumlah / angka / beberapa", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u102_s4_p2_opt1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u102_s4_p2_opt1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u102_s4_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u102_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jumlah pengunjung pameran buku internasional tahun ini melampaui ratusan ribu orang.",
        targetHanzi = "今年 国际 书展 的 参观 人数 达到 数 十万 人 。",
        targetPinyin = "Jīnnián guójì shūzhǎn de cānguān rénshù dádào shù shíwàn rén .",
        wordChips = listOf("今年:Jīnnián", "国际:guójì", "书展:shūzhǎn", "的:de", "参观:cānguān", "人数:rénshù", "达到:dádào", "数:shù", "十万:shíwàn", "人:rén", "。:."),
        correctAnswer = "今年,国际,书展,的,参观,人数,达到,数,十万,人,。",
        audioToSpeak = "今年国际书展的参观人数达到数十万人。"
    ),

    Exercise(
        id = "u102_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s4_p2_m3_1", "数", "shù", "angka / beberapa"),
            MatchPairItem("u102_s4_p2_m3_2", "算", "suàn", "menghitung / terhitung"),
            MatchPairItem("u102_s4_p2_m3_3", "总数", "zǒngshù", "jumlah total"),
            MatchPairItem("u102_s4_p2_m3_4", "计算", "jìsuàn", "kalkulasi")
        )
    ),

    Exercise(
        id = "u102_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jumlah / angka / beberapa",
        sentenceWithBlank = "数 (________)",
        targetHanzi = "数",
        targetPinyin = "shù",
        correctAnswer = "shu",
        keyboardKeys = listOf("s", "h", "u", "a", "e", "i", "o", "n", "g", "b", "d", "t"),
        audioToSpeak = "数"
    ),

    Exercise(
        id = "u102_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong hitung bersama berapa total biaya perjalanan termasuk tiket kereta dan hotel.",
        targetHanzi = "请 帮忙 算 一下 交通 和 住宿 的 总 费用 。",
        targetPinyin = "Qǐng bāngmáng suàn yíxià jiāotōng hé zhùsù de zǒng fèiyòng .",
        wordChips = listOf("请:Qǐng", "帮忙:bāngmáng", "算:suàn", "一下:yíxià", "交通:jiāotōng", "和:hé", "住宿:zhùsù", "的:de", "总:zǒng", "费用:fèiyòng", "。:."),
        correctAnswer = "请,帮忙,算,一下,交通,和,住宿,的,总,费用,。",
        illustrationRes = 0,
        audioToSpeak = "请帮忙算一下交通和住宿的总费用。"
    ),

    Exercise(
        id = "u102_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 项 工程 耗时 数 月 ， 终于 圆满 完工 了 。",
        targetPinyin = "Zhè xiàng gōngchéng hàoshí shù yuè , zhōngyú yuánmǎn wángōng le .",
        targetTranslation = "Proyek ini memakan waktu beberapa bulan dan akhirnya rampung dengan sempurna.",
        correctAnswer = "Zhè xiàng gōngchéng hàoshí shù yuè , zhōngyú yuánmǎn wángōng le .\n这 项 工程 耗时 数 月 ， 终于 圆满 完工 了 。",
        options = listOf(
            "Zhè xiàng gōngchéng hàoshí shù yuè , zhōngyú yuánmǎn wángōng le .\n这 项 工程 耗时 数 月 ， 终于 圆满 完工 了 。",
            "Wǒmen dǎsuàn míngnián chūntiān qù nánfāng lǚyóu .\n我们 打算 明年 春天 去 南方 旅游 。",
            "Zhè jiā yīyuàn de yīshēng hé hùshi dōu hěn rèqíng .\n这 家 医院 的 医生 和 护士 都 很 热情 。"
        ),
        audioToSpeak = "这项工程耗时数月，终于圆满完工了。"
    ),

    Exercise(
        id = "u102_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "算",
        targetPinyin = "suàn",
        targetTranslation = "menghitung / terhitung",
        correctAnswer = "menghitung / terhitung",
        audioToSpeak = "算",
        pictureOptions = listOf(
            PictureOption("u102_s4_p2_opt7_1", "menghitung / terhitung", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u102_s4_p2_opt7_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u102_s4_p2_opt7_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u102_s4_p2_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u102_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghitung / terhitung",
        sentenceWithBlank = "算 (________)",
        targetHanzi = "算",
        targetPinyin = "suàn",
        correctAnswer = "suan",
        keyboardKeys = listOf("s", "u", "a", "n", "e", "i", "o", "g", "b", "d", "h", "t"),
        audioToSpeak = "算"
    ),

    Exercise(
        id = "u102_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dengan proporsi sembilan puluh persen kelulusan, hasil ujian kelas ini terhitung sangat baik.",
        targetHanzi = "及格率 达到 百分之九十 ， 成绩 已经 算 很 优秀 了 。",
        targetPinyin = "Jígélǜ dádào bǎifēnzhījiǔshí , chéngjì yǐjīng suàn hěn yōuxiù le .",
        wordChips = listOf("及格率:Jígélǜ", "达到:dádào", "百分之九十:bǎifēnzhījiǔshí", "，:,", "成绩:chéngjì", "已经:yǐjīng", "算:suàn", "很:hěn", "优秀:yōuxiù", "了:le", "。:."),
        correctAnswer = "及格率,达到,百分之九十,，,成绩,已经,算,很,优秀,了,。",
        audioToSpeak = "及格率达到百分之九十，成绩已经算很优秀了。"
    ),

    Exercise(
        id = "u102_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s4_p2_m10_1", "数月", "shùyuè", "beberapa bulan"),
            MatchPairItem("u102_s4_p2_m10_2", "算", "suàn", "dianggap / menghitung"),
            MatchPairItem("u102_s4_p2_m10_3", "费用", "fèiyòng", "biaya"),
            MatchPairItem("u102_s4_p2_m10_4", "及格率", "jígélǜ", "tingkat kelulusan")
        )
    )
)
