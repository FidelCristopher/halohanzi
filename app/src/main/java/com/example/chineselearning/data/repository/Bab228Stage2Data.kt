package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab228Stage2Part1Exercises = listOf(
    Exercise(
        id = "u228_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "电梯出现了一点小故障工人正在维修",
        targetPinyin = "Diàntī chūxiàn le yìdiǎn xiǎo gùzhàng gōngrén zhèngzài wéixiū",
        targetTranslation = "Lift mengalami sedikit gangguan kecil, teknisi sedang memperbaiki.",
        dialogueSpeakerText = "新版本已经修复了之前的闪退问题",
        dialogueSpeakerPinyin = "Xīn bǎnběn yǐjīng xiūfù le zhīqián de shǎntuì wèntí",
        dialogueBlankIsFirst = true,
        wordChips = listOf("正在:zhèngzài", "一点:yìdiǎn", "电梯:Diàntī", "了:le", "小:xiǎo", "工人:gōngrén", "维修:wéixiū", "故障:gùzhàng", "出现:chūxiàn"),
        correctAnswer = "电梯,出现,了,一点,小,故障,工人,正在,维修",
        audioToSpeak = "电梯出现了一点小故障工人正在维修"
    ),
    Exercise(
        id = "u228_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "新版本已经修复了之前的闪退问题",
        targetPinyin = "Xīn bǎnběn yǐjīng xiūfù le zhīqián de shǎntuì wèntí",
        targetTranslation = "Versi baru sudah memperbaiki masalah aplikasi keluar sendiri.",
        dialogueSpeakerText = "电梯出现了一点小故障工人正在维修",
        dialogueSpeakerPinyin = "Diàntī chūxiàn le yìdiǎn xiǎo gùzhàng gōngrén zhèngzài wéixiū",
        dialogueBlankIsFirst = false,
        wordChips = listOf("修复:xiūfù", "已经:yǐjīng", "的:de", "问题:wèntí", "闪退:shǎntuì", "之前:zhīqián", "版本:bǎnběn", "新:Xīn", "了:le"),
        correctAnswer = "新,版本,已经,修复,了,之前,的,闪退,问题",
        audioToSpeak = "新版本已经修复了之前的闪退问题"
    ),
    Exercise(
        id = "u228_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "电梯出现了一点小故障工人正在维修",
        targetPinyin = "Diàntī chūxiàn le yìdiǎn xiǎo gùzhàng gōngrén zhèngzài wéixiū",
        targetTranslation = "Lift mengalami sedikit gangguan kecil, teknisi sedang memperbaiki.",
        sentenceWithBlank = "____ 出现 了 一点 小 故障 工人 正在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("电梯:Diàntī", "维修:wéixiū", "正在:zhèngzài", "一点:yìdiǎn"),
        correctAnswer = "电梯,维修",
        audioToSpeak = "电梯出现了一点小故障工人正在维修"
    ),
    Exercise(
        id = "u228_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "新版本已经修复了之前的闪退问题",
        targetPinyin = "Xīn bǎnběn yǐjīng xiūfù le zhīqián de shǎntuì wèntí",
        targetTranslation = "Versi baru sudah memperbaiki masalah aplikasi keluar sendiri.",
        sentenceWithBlank = "____ 版本 已经 修复 了 之前 的 闪退 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("新:Xīn", "问题:wèntí", "修复:xiūfù", "已经:yǐjīng"),
        correctAnswer = "新,问题",
        audioToSpeak = "新版本已经修复了之前的闪退问题"
    ),
    Exercise(
        id = "u228_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "故障",
        targetPinyin = "gùzhàng",
        targetTranslation = "gangguan teknis / kerusakan",
        correctAnswer = "gangguan teknis / kerusakan",
        audioToSpeak = "故障",
        pictureOptions = listOf(
            PictureOption("u228_s2_p1_opt1_1", "gangguan teknis / kerusakan", "", R.drawable.art_digi_internet, true),
            PictureOption("u228_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u228_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u228_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u228_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "修复",
        targetPinyin = "xiūfù",
        targetTranslation = "memperbaiki / memulihkan",
        correctAnswer = "memperbaiki / memulihkan",
        audioToSpeak = "修复",
        pictureOptions = listOf(
            PictureOption("u228_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u228_s2_p1_opt2_1", "memperbaiki / memulihkan", "", R.drawable.art_digi_internet, true),
            PictureOption("u228_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u228_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u228_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保修",
        targetPinyin = "bǎoxiū",
        targetTranslation = "garansi servis",
        correctAnswer = "garansi servis",
        audioToSpeak = "保修",
        pictureOptions = listOf(
            PictureOption("u228_s2_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u228_s2_p1_q3_pc1_opt1", "garansi servis", "", R.drawable.art_work_clipboard, true),
            PictureOption("u228_s2_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u228_s2_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u228_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u228_s2_p1_m3_1", "故障", "gùzhàng", "gangguan teknis / kerusakan"),
            MatchPairItem("u228_s2_p1_m3_2", "修复", "xiūfù", "memperbaiki / memulihkan"),
            MatchPairItem("u228_s2_p1_m3_3", "保修", "bǎoxiū", "garansi servis")
        )
    ),

    Exercise(
        id = "u228_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gangguan teknis / kerusakan",
        sentenceWithBlank = "故障 (________)",
        targetHanzi = "故障",
        targetPinyin = "gùzhàng",
        correctAnswer = "guzhang",
        keyboardKeys = listOf("g", "u", "z", "h", "a", "n", "e", "i", "o", "s", "t", "l"),
        audioToSpeak = "故障"
    ),

    Exercise(
        id = "u228_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperbaiki / memulihkan",
        sentenceWithBlank = "修复 (________)",
        targetHanzi = "修复",
        targetPinyin = "xiūfù",
        correctAnswer = "xiufu",
        keyboardKeys = listOf("x", "i", "u", "f", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "修复"
    ),

    Exercise(
        id = "u228_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "电梯 出现 了 一点 小 故障 工人 正在 维修",
        targetPinyin = "Diàntī chūxiàn le yìdiǎn xiǎo gùzhàng gōngrén zhèngzài wéixiū",
        targetTranslation = "Lift mengalami sedikit gangguan kecil, teknisi sedang memperbaiki.",
        correctAnswer = "Lift mengalami sedikit gangguan kecil, teknisi sedang memperbaiki.",
        audioToSpeak = "电梯出现了一点小故障工人正在维修",
        options = listOf(
            "Lift mengalami sedikit gangguan kecil, teknisi sedang memperbaiki.",
            "Laptop ini mendapat layanan garansi nasional selama dua tahun.",
            "Para ahli sedang memulihkan lukisan cat minyak kuno ini dengan teliti.",
            "Silakan pindai kode QR di layar untuk menyelesaikan presensi."
        )
    ),

    Exercise(
        id = "u228_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "新 版本 已经 修复 了 之前 的 闪退 问题",
        targetPinyin = "Xīn bǎnběn yǐjīng xiūfù le zhīqián de shǎntuì wèntí",
        targetTranslation = "Versi baru sudah memperbaiki masalah aplikasi keluar sendiri.",
        correctAnswer = "Versi baru sudah memperbaiki masalah aplikasi keluar sendiri.",
        illustrationRes = 0,
        audioToSpeak = "新版本已经修复了之前的闪退问题",
        options = listOf(
            "Versi baru sudah memperbaiki masalah aplikasi keluar sendiri.",
            "Jika halaman web tidak terbuka coba ganti peramban lain.",
            "Insinyur dengan cepat menyingkirkan gangguan koneksi jaringan.",
            "Kemungkinan hujan besok masih belum bisa sepenuhnya disingkirkan."
        )
    ),

    Exercise(
        id = "u228_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lift mengalami sedikit gangguan kecil, teknisi sedang memperbaiki.",
        targetHanzi = "电梯 出现 了 一点 小 故障 工人 正在 维修",
        targetPinyin = "Diàntī chūxiàn le yìdiǎn xiǎo gùzhàng gōngrén zhèngzài wéixiū",
        wordChips = listOf("正在:zhèngzài", "一点:yìdiǎn", "电梯:Diàntī", "了:le", "小:xiǎo", "工人:gōngrén", "维修:wéixiū", "故障:gùzhàng", "出现:chūxiàn"),
        correctAnswer = "电梯,出现,了,一点,小,故障,工人,正在,维修",
        illustrationRes = 0,
        audioToSpeak = "电梯出现了一点小故障工人正在维修"
    ),

    Exercise(
        id = "u228_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Versi baru sudah memperbaiki masalah aplikasi keluar sendiri.",
        targetHanzi = "新 版本 已经 修复 了 之前 的 闪退 问题",
        targetPinyin = "Xīn bǎnběn yǐjīng xiūfù le zhīqián de shǎntuì wèntí",
        wordChips = listOf("修复:xiūfù", "已经:yǐjīng", "的:de", "问题:wèntí", "闪退:shǎntuì", "之前:zhīqián", "版本:bǎnběn", "新:Xīn", "了:le"),
        correctAnswer = "新,版本,已经,修复,了,之前,的,闪退,问题",
        audioToSpeak = "新版本已经修复了之前的闪退问题"
    )
)

val bab228Stage2Part2Exercises = listOf(
    Exercise(
        id = "u228_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "修复",
        targetPinyin = "xiūfù",
        targetTranslation = "memperbaiki / memulihkan",
        correctAnswer = "memperbaiki / memulihkan",
        audioToSpeak = "修复",
        pictureOptions = listOf(
            PictureOption("u228_s2_p2_opt1_1", "memperbaiki / memulihkan", "", R.drawable.art_digi_internet, true),
            PictureOption("u228_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u228_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u228_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u228_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保修",
        targetPinyin = "bǎoxiū",
        targetTranslation = "garansi servis",
        correctAnswer = "garansi servis",
        audioToSpeak = "保修",
        pictureOptions = listOf(
            PictureOption("u228_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u228_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u228_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u228_s2_p2_opt2_1", "garansi servis", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u228_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "故障",
        targetPinyin = "gùzhàng",
        targetTranslation = "gangguan teknis / kerusakan",
        correctAnswer = "gangguan teknis / kerusakan",
        audioToSpeak = "故障",
        pictureOptions = listOf(
            PictureOption("u228_s2_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u228_s2_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u228_s2_p2_q3_pc1_opt3", "gangguan teknis / kerusakan", "", R.drawable.art_digi_internet, true),
            PictureOption("u228_s2_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u228_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u228_s2_p2_m3_1", "故障", "gùzhàng", "gangguan teknis / kerusakan"),
            MatchPairItem("u228_s2_p2_m3_2", "修复", "xiūfù", "memperbaiki / memulihkan"),
            MatchPairItem("u228_s2_p2_m3_3", "保修", "bǎoxiū", "garansi servis")
        )
    ),

    Exercise(
        id = "u228_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperbaiki / memulihkan",
        sentenceWithBlank = "修复 (________)",
        targetHanzi = "修复",
        targetPinyin = "xiūfù",
        correctAnswer = "xiufu",
        keyboardKeys = listOf("x", "i", "u", "f", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "修复"
    ),

    Exercise(
        id = "u228_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "garansi servis",
        sentenceWithBlank = "保修 (________)",
        targetHanzi = "保修",
        targetPinyin = "bǎoxiū",
        correctAnswer = "baoxiu",
        keyboardKeys = listOf("b", "a", "o", "x", "i", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "保修"
    ),

    Exercise(
        id = "u228_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 台 笔记本 电脑 享受 两 年 全国 保修 服务",
        targetPinyin = "Zhè tái bǐjìběn diànnǎo xiǎngshòu liǎng nián quánguó bǎoxiū fúwù",
        targetTranslation = "Laptop ini mendapat layanan garansi nasional selama dua tahun.",
        correctAnswer = "Laptop ini mendapat layanan garansi nasional selama dua tahun.",
        audioToSpeak = "这台笔记本电脑享受两年全国保修服务",
        options = listOf(
            "Laptop ini mendapat layanan garansi nasional selama dua tahun.",
            "Para ahli sedang memulihkan lukisan cat minyak kuno ini dengan teliti.",
            "Silakan pindai kode QR di layar untuk menyelesaikan presensi.",
            "Jika halaman web tidak terbuka coba ganti peramban lain."
        )
    ),

    Exercise(
        id = "u228_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "专家 们 正在 精心 修复 这 幅 古老 的 油画",
        targetPinyin = "Zhuānjiā men zhèngzài jīngxīn xiūfù zhè fú gǔlǎo de yóuhuà",
        targetTranslation = "Para ahli sedang memulihkan lukisan cat minyak kuno ini dengan teliti.",
        correctAnswer = "Para ahli sedang memulihkan lukisan cat minyak kuno ini dengan teliti.",
        illustrationRes = 0,
        audioToSpeak = "专家们正在精心修复这幅古老的油画",
        options = listOf(
            "Para ahli sedang memulihkan lukisan cat minyak kuno ini dengan teliti.",
            "Insinyur dengan cepat menyingkirkan gangguan koneksi jaringan.",
            "Kemungkinan hujan besok masih belum bisa sepenuhnya disingkirkan.",
            "Jalan khusus pejalan kaki ini melarang kendaraan bermotor masuk."
        )
    ),

    Exercise(
        id = "u228_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Laptop ini mendapat layanan garansi nasional selama dua tahun.",
        targetHanzi = "这 台 笔记本 电脑 享受 两 年 全国 保修 服务",
        targetPinyin = "Zhè tái bǐjìběn diànnǎo xiǎngshòu liǎng nián quánguó bǎoxiū fúwù",
        wordChips = listOf("笔记本:bǐjìběn", "全国:quánguó", "两:liǎng", "保修:bǎoxiū", "台:tái", "享受:xiǎngshòu", "年:nián", "电脑:diànnǎo", "服务:fúwù", "这:Zhè"),
        correctAnswer = "这,台,笔记本,电脑,享受,两,年,全国,保修,服务",
        illustrationRes = 0,
        audioToSpeak = "这台笔记本电脑享受两年全国保修服务"
    ),

    Exercise(
        id = "u228_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para ahli sedang memulihkan lukisan cat minyak kuno ini dengan teliti.",
        targetHanzi = "专家 们 正在 精心 修复 这 幅 古老 的 油画",
        targetPinyin = "Zhuānjiā men zhèngzài jīngxīn xiūfù zhè fú gǔlǎo de yóuhuà",
        wordChips = listOf("专家:Zhuānjiā", "精心:jīngxīn", "的:de", "油画:yóuhuà", "古老:gǔlǎo", "幅:fú", "这:zhè", "修复:xiūfù", "们:men", "正在:zhèngzài"),
        correctAnswer = "专家,们,正在,精心,修复,这,幅,古老,的,油画",
        audioToSpeak = "专家们正在精心修复这幅古老的油画"
    )
)
