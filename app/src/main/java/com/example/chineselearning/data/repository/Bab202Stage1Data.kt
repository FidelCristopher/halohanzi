package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab202Stage1Part1Exercises = listOf(
    Exercise(
        id = "u202_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春运期间人口流动非常频繁",
        targetPinyin = "Chūnyùn qījiān rénkǒu liúdòng fēicháng pínfán",
        targetTranslation = "Selama arus mudik Imlek mobilitas penduduk sangat padat.",
        dialogueSpeakerText = "他叔叔二十年前移民到了加拿大",
        dialogueSpeakerPinyin = "Tā shūshu èrshí nián qián yímín dào le Jiānádà",
        dialogueBlankIsFirst = true,
        wordChips = listOf("流动:liúdòng", "非常:fēicháng", "春运:Chūnyùn", "人口:rénkǒu", "频繁:pínfán", "期间:qījiān"),
        correctAnswer = "春运,期间,人口,流动,非常,频繁",
        audioToSpeak = "春运期间人口流动非常频繁"
    ),
    Exercise(
        id = "u202_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他叔叔二十年前移民到了加拿大",
        targetPinyin = "Tā shūshu èrshí nián qián yímín dào le Jiānádà",
        targetTranslation = "Pamannya bermigrasi ke Kanada dua puluh tahun lalu.",
        dialogueSpeakerText = "春运期间人口流动非常频繁",
        dialogueSpeakerPinyin = "Chūnyùn qījiān rénkǒu liúdòng fēicháng pínfán",
        dialogueBlankIsFirst = false,
        wordChips = listOf("到:dào", "二十:èrshí", "了:le", "叔叔:shūshu", "前:qián", "加拿大:Jiānádà", "年:nián", "移民:yímín", "他:Tā"),
        correctAnswer = "他,叔叔,二十,年,前,移民,到,了,加拿大",
        audioToSpeak = "他叔叔二十年前移民到了加拿大"
    ),
    Exercise(
        id = "u202_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春运期间人口流动非常频繁",
        targetPinyin = "Chūnyùn qījiān rénkǒu liúdòng fēicháng pínfán",
        targetTranslation = "Selama arus mudik Imlek mobilitas penduduk sangat padat.",
        sentenceWithBlank = "____ 期间 人口 流动 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春运:Chūnyùn", "频繁:pínfán", "流动:liúdòng", "非常:fēicháng"),
        correctAnswer = "春运,频繁",
        audioToSpeak = "春运期间人口流动非常频繁"
    ),
    Exercise(
        id = "u202_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他叔叔二十年前移民到了加拿大",
        targetPinyin = "Tā shūshu èrshí nián qián yímín dào le Jiānádà",
        targetTranslation = "Pamannya bermigrasi ke Kanada dua puluh tahun lalu.",
        sentenceWithBlank = "____ 叔叔 二十 年 前 移民 到 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "加拿大:Jiānádà", "到:dào", "二十:èrshí"),
        correctAnswer = "他,加拿大",
        audioToSpeak = "他叔叔二十年前移民到了加拿大"
    ),
    Exercise(
        id = "u202_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流动",
        targetPinyin = "liúdòng",
        targetTranslation = "mengalir / berpindah-pindah",
        correctAnswer = "mengalir / berpindah-pindah",
        audioToSpeak = "流动",
        pictureOptions = listOf(
            PictureOption("u202_s1_p1_opt1_1", "mengalir / berpindah-pindah", "", R.drawable.art_trans_go, true),
            PictureOption("u202_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u202_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u202_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u202_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "移民",
        targetPinyin = "yímín",
        targetTranslation = "imigran / bermigrasi",
        correctAnswer = "imigran / bermigrasi",
        audioToSpeak = "移民",
        pictureOptions = listOf(
            PictureOption("u202_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u202_s1_p1_opt2_1", "imigran / bermigrasi", "", R.drawable.art_tour_passport, true),
            PictureOption("u202_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u202_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u202_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聚集",
        targetPinyin = "jùjí",
        targetTranslation = "berkumpul / memusat",
        correctAnswer = "berkumpul / memusat",
        audioToSpeak = "聚集",
        pictureOptions = listOf(
            PictureOption("u202_s1_p1_q3_pc1_opt4", "berkumpul / memusat", "", R.drawable.art_eval_trophy, true),
            PictureOption("u202_s1_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u202_s1_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u202_s1_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u202_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u202_s1_p1_m3_1", "流动", "liúdòng", "mengalir / berpindah-pindah"),
            MatchPairItem("u202_s1_p1_m3_2", "移民", "yímín", "imigran / bermigrasi"),
            MatchPairItem("u202_s1_p1_m3_3", "聚集", "jùjí", "berkumpul / memusat")
        )
    ),

    Exercise(
        id = "u202_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengalir / berpindah-pindah",
        sentenceWithBlank = "流动 (________)",
        targetHanzi = "流动",
        targetPinyin = "liúdòng",
        correctAnswer = "liudong",
        keyboardKeys = listOf("l", "i", "u", "d", "o", "n", "g", "a", "e", "h", "s", "t"),
        audioToSpeak = "流动"
    ),

    Exercise(
        id = "u202_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "imigran / bermigrasi",
        sentenceWithBlank = "移民 (________)",
        targetHanzi = "移民",
        targetPinyin = "yímín",
        correctAnswer = "yimin",
        keyboardKeys = listOf("y", "i", "m", "n", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "移民"
    ),

    Exercise(
        id = "u202_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春运 期间 人口 流动 非常 频繁",
        targetPinyin = "Chūnyùn qījiān rénkǒu liúdòng fēicháng pínfán",
        targetTranslation = "Selama arus mudik Imlek mobilitas penduduk sangat padat.",
        correctAnswer = "Selama arus mudik Imlek mobilitas penduduk sangat padat.",
        audioToSpeak = "春运期间人口流动非常频繁",
        options = listOf(
            "Selama arus mudik Imlek mobilitas penduduk sangat padat.",
            "Pepohonan di hutan ini tumbuh sangat rapat.",
            "Kepadatan penduduk kota besar biasanya sangat tinggi.",
            "Gedung pencakar langit di pusat kota sangat padat."
        )
    ),

    Exercise(
        id = "u202_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 叔叔 二十 年 前 移民 到 了 加拿大",
        targetPinyin = "Tā shūshu èrshí nián qián yímín dào le Jiānádà",
        targetTranslation = "Pamannya bermigrasi ke Kanada dua puluh tahun lalu.",
        correctAnswer = "Pamannya bermigrasi ke Kanada dua puluh tahun lalu.",
        illustrationRes = 0,
        audioToSpeak = "他叔叔二十年前移民到了加拿大",
        options = listOf(
            "Pamannya bermigrasi ke Kanada dua puluh tahun lalu.",
            "Gedung pencakar langit di pusat kota sangat padat.",
            "Jadwal rapat hari ini tersusun sangat padat.",
            "Peneliti mengumpulkan sampel tumbuhan di gunung."
        )
    ),

    Exercise(
        id = "u202_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selama arus mudik Imlek mobilitas penduduk sangat padat.",
        targetHanzi = "春运 期间 人口 流动 非常 频繁",
        targetPinyin = "Chūnyùn qījiān rénkǒu liúdòng fēicháng pínfán",
        wordChips = listOf("流动:liúdòng", "非常:fēicháng", "春运:Chūnyùn", "人口:rénkǒu", "频繁:pínfán", "期间:qījiān"),
        correctAnswer = "春运,期间,人口,流动,非常,频繁",
        illustrationRes = 0,
        audioToSpeak = "春运期间人口流动非常频繁"
    ),

    Exercise(
        id = "u202_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pamannya bermigrasi ke Kanada dua puluh tahun lalu.",
        targetHanzi = "他 叔叔 二十 年 前 移民 到 了 加拿大",
        targetPinyin = "Tā shūshu èrshí nián qián yímín dào le Jiānádà",
        wordChips = listOf("到:dào", "二十:èrshí", "了:le", "叔叔:shūshu", "前:qián", "加拿大:Jiānádà", "年:nián", "移民:yímín", "他:Tā"),
        correctAnswer = "他,叔叔,二十,年,前,移民,到,了,加拿大",
        audioToSpeak = "他叔叔二十年前移民到了加拿大"
    )
)

val bab202Stage1Part2Exercises = listOf(
    Exercise(
        id = "u202_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "移民",
        targetPinyin = "yímín",
        targetTranslation = "imigran / bermigrasi",
        correctAnswer = "imigran / bermigrasi",
        audioToSpeak = "移民",
        pictureOptions = listOf(
            PictureOption("u202_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u202_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u202_s1_p2_opt1_1", "imigran / bermigrasi", "", R.drawable.art_tour_passport, true),
            PictureOption("u202_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u202_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聚集",
        targetPinyin = "jùjí",
        targetTranslation = "berkumpul / memusat",
        correctAnswer = "berkumpul / memusat",
        audioToSpeak = "聚集",
        pictureOptions = listOf(
            PictureOption("u202_s1_p2_opt2_1", "berkumpul / memusat", "", R.drawable.art_eval_trophy, true),
            PictureOption("u202_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u202_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u202_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u202_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流动",
        targetPinyin = "liúdòng",
        targetTranslation = "mengalir / berpindah-pindah",
        correctAnswer = "mengalir / berpindah-pindah",
        audioToSpeak = "流动",
        pictureOptions = listOf(
            PictureOption("u202_s1_p2_q3_pc1_opt2", "mengalir / berpindah-pindah", "", R.drawable.art_trans_go, true),
            PictureOption("u202_s1_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u202_s1_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u202_s1_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u202_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u202_s1_p2_m3_1", "流动", "liúdòng", "mengalir / berpindah-pindah"),
            MatchPairItem("u202_s1_p2_m3_2", "移民", "yímín", "imigran / bermigrasi"),
            MatchPairItem("u202_s1_p2_m3_3", "聚集", "jùjí", "berkumpul / memusat")
        )
    ),

    Exercise(
        id = "u202_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "imigran / bermigrasi",
        sentenceWithBlank = "移民 (________)",
        targetHanzi = "移民",
        targetPinyin = "yímín",
        correctAnswer = "yimin",
        keyboardKeys = listOf("y", "i", "m", "n", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "移民"
    ),

    Exercise(
        id = "u202_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkumpul / memusat",
        sentenceWithBlank = "聚集 (________)",
        targetHanzi = "聚集",
        targetPinyin = "jùjí",
        correctAnswer = "juji",
        keyboardKeys = listOf("j", "u", "i", "a", "e", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "聚集"
    ),

    Exercise(
        id = "u202_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "广场 上 聚集 了 许多 看 演出 的 市民",
        targetPinyin = "Guǎngchǎng shàng jùjí le xǔduō kàn yǎnchū de shìmín",
        targetTranslation = "Di alun-alun berkumpul banyak warga yang menonton pertunjukan.",
        correctAnswer = "Di alun-alun berkumpul banyak warga yang menonton pertunjukan.",
        audioToSpeak = "广场上聚集了许多看演出的市民",
        options = listOf(
            "Di alun-alun berkumpul banyak warga yang menonton pertunjukan.",
            "Kepadatan penduduk kota besar biasanya sangat tinggi.",
            "Gedung pencakar langit di pusat kota sangat padat.",
            "Jadwal rapat hari ini tersusun sangat padat."
        )
    ),

    Exercise(
        id = "u202_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "开窗 通风 可以 让 室内 空气 流动",
        targetPinyin = "Kāichuāng tōngfēng kěyǐ ràng shìnèi kōngqì liúdòng",
        targetTranslation = "Membuka jendela membuat udara dalam ruangan mengalir.",
        correctAnswer = "Membuka jendela membuat udara dalam ruangan mengalir.",
        illustrationRes = 0,
        audioToSpeak = "开窗通风可以让室内空气流动",
        options = listOf(
            "Membuka jendela membuat udara dalam ruangan mengalir.",
            "Jadwal rapat hari ini tersusun sangat padat.",
            "Peneliti mengumpulkan sampel tumbuhan di gunung.",
            "Sebelum menulis tesis perlu mengumpulkan banyak referensi."
        )
    ),

    Exercise(
        id = "u202_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di alun-alun berkumpul banyak warga yang menonton pertunjukan.",
        targetHanzi = "广场 上 聚集 了 许多 看 演出 的 市民",
        targetPinyin = "Guǎngchǎng shàng jùjí le xǔduō kàn yǎnchū de shìmín",
        wordChips = listOf("上:shàng", "演出:yǎnchū", "许多:xǔduō", "市民:shìmín", "看:kàn", "的:de", "广场:Guǎngchǎng", "了:le", "聚集:jùjí"),
        correctAnswer = "广场,上,聚集,了,许多,看,演出,的,市民",
        illustrationRes = 0,
        audioToSpeak = "广场上聚集了许多看演出的市民"
    ),

    Exercise(
        id = "u202_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Membuka jendela membuat udara dalam ruangan mengalir.",
        targetHanzi = "开窗 通风 可以 让 室内 空气 流动",
        targetPinyin = "Kāichuāng tōngfēng kěyǐ ràng shìnèi kōngqì liúdòng",
        wordChips = listOf("流动:liúdòng", "让:ràng", "室内:shìnèi", "开窗:Kāichuāng", "可以:kěyǐ", "通风:tōngfēng", "空气:kōngqì"),
        correctAnswer = "开窗,通风,可以,让,室内,空气,流动",
        audioToSpeak = "开窗通风可以让室内空气流动"
    )
)
