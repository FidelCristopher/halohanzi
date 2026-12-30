package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab227Stage5Part1Exercises = listOf(
    Exercise(
        id = "u227_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请问眼科和牙科在医院几楼",
        targetPinyin = "Qǐngwèn yǎnkē hé yá kē zài yīyuàn jǐ lóu",
        targetTranslation = "Permisi poli mata dan poli gigi di rumah sakit lantai berapa?",
        dialogueSpeakerText = "这家医院的口腔专科口碑非常好",
        dialogueSpeakerPinyin = "Zhè jiā yīyuàn de kǒuqiāng zhuānkē kǒubēi fēicháng hǎo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("几:jǐ", "在:zài", "医院:yīyuàn", "请问:Qǐngwèn", "眼科:yǎnkē", "牙:yá", "楼:lóu", "科:kē", "和:hé"),
        correctAnswer = "请问,眼科,和,牙,科,在,医院,几,楼",
        audioToSpeak = "请问眼科和牙科在医院几楼"
    ),
    Exercise(
        id = "u227_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家医院的口腔专科口碑非常好",
        targetPinyin = "Zhè jiā yīyuàn de kǒuqiāng zhuānkē kǒubēi fēicháng hǎo",
        targetTranslation = "Klinik spesialis gigi rumah sakit ini reputasinya sangat baik.",
        dialogueSpeakerText = "请问眼科和牙科在医院几楼",
        dialogueSpeakerPinyin = "Qǐngwèn yǎnkē hé yá kē zài yīyuàn jǐ lóu",
        dialogueBlankIsFirst = false,
        wordChips = listOf("家:jiā", "专科:zhuānkē", "医院:yīyuàn", "口腔:kǒuqiāng", "口碑:kǒubēi", "这:Zhè", "的:de", "好:hǎo", "非常:fēicháng"),
        correctAnswer = "这,家,医院,的,口腔,专科,口碑,非常,好",
        audioToSpeak = "这家医院的口腔专科口碑非常好"
    ),
    Exercise(
        id = "u227_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请问眼科和牙科在医院几楼",
        targetPinyin = "Qǐngwèn yǎnkē hé yá kē zài yīyuàn jǐ lóu",
        targetTranslation = "Permisi poli mata dan poli gigi di rumah sakit lantai berapa?",
        sentenceWithBlank = "____ 眼科 和 牙 科 在 医院 几 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请问:Qǐngwèn", "楼:lóu", "几:jǐ", "在:zài"),
        correctAnswer = "请问,楼",
        audioToSpeak = "请问眼科和牙科在医院几楼"
    ),
    Exercise(
        id = "u227_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家医院的口腔专科口碑非常好",
        targetPinyin = "Zhè jiā yīyuàn de kǒuqiāng zhuānkē kǒubēi fēicháng hǎo",
        targetTranslation = "Klinik spesialis gigi rumah sakit ini reputasinya sangat baik.",
        sentenceWithBlank = "____ 家 医院 的 口腔 专科 口碑 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "好:hǎo", "家:jiā", "专科:zhuānkē"),
        correctAnswer = "这,好",
        audioToSpeak = "这家医院的口腔专科口碑非常好"
    ),
    Exercise(
        id = "u227_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "科",
        targetPinyin = "kē",
        targetTranslation = "jurusan",
        correctAnswer = "jurusan",
        audioToSpeak = "科",
        pictureOptions = listOf(
            PictureOption("u227_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u227_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u227_s5_p1_opt1_1", "jurusan", "", R.drawable.art_edu_school, true),
            PictureOption("u227_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u227_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专科",
        targetPinyin = "zhuānkē",
        targetTranslation = "program diploma / spesialis",
        correctAnswer = "program diploma / spesialis",
        audioToSpeak = "专科",
        pictureOptions = listOf(
            PictureOption("u227_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u227_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u227_s5_p1_opt2_1", "program diploma / spesialis", "", R.drawable.art_edu_school, true),
            PictureOption("u227_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u227_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特",
        targetPinyin = "tè",
        targetTranslation = "khusus / sangat (lisan)",
        correctAnswer = "khusus / sangat (lisan)",
        audioToSpeak = "特",
        pictureOptions = listOf(
            PictureOption("u227_s5_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u227_s5_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u227_s5_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u227_s5_p1_q3_pc1_opt1", "khusus / sangat (lisan)", "", R.drawable.art_body_mouth, true)
        )
    ),
    Exercise(
        id = "u227_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u227_s5_p1_m3_1", "科", "kē", "jurusan"),
            MatchPairItem("u227_s5_p1_m3_2", "专科", "zhuānkē", "program diploma / spesialis"),
            MatchPairItem("u227_s5_p1_m3_3", "特", "tè", "khusus / sangat (lisan)")
        )
    ),

    Exercise(
        id = "u227_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jurusan",
        sentenceWithBlank = "科 (________)",
        targetHanzi = "科",
        targetPinyin = "kē",
        correctAnswer = "ke",
        keyboardKeys = listOf("k", "e", "a", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "科"
    ),

    Exercise(
        id = "u227_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "program diploma / spesialis",
        sentenceWithBlank = "专科 (________)",
        targetHanzi = "专科",
        targetPinyin = "zhuānkē",
        correctAnswer = "zhuanke",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "k", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "专科"
    ),

    Exercise(
        id = "u227_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 眼科 和 牙 科 在 医院 几 楼",
        targetPinyin = "Qǐngwèn yǎnkē hé yá kē zài yīyuàn jǐ lóu",
        targetTranslation = "Permisi poli mata dan poli gigi di rumah sakit lantai berapa?",
        correctAnswer = "Permisi poli mata dan poli gigi di rumah sakit lantai berapa?",
        audioToSpeak = "请问眼科和牙科在医院几楼",
        options = listOf(
            "Permisi poli mata dan poli gigi di rumah sakit lantai berapa?",
            "Sepeda yang baru dibeli dilap hingga mengilap seperti baru.",
            "Jam pintar kelas atas ini mendukung berbagai mode olahraga.",
            "Dari gedung bertingkat tinggi ini bisa memandang seluruh kota."
        )
    ),

    Exercise(
        id = "u227_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 家 医院 的 口腔 专科 口碑 非常 好",
        targetPinyin = "Zhè jiā yīyuàn de kǒuqiāng zhuānkē kǒubēi fēicháng hǎo",
        targetTranslation = "Klinik spesialis gigi rumah sakit ini reputasinya sangat baik.",
        correctAnswer = "Klinik spesialis gigi rumah sakit ini reputasinya sangat baik.",
        illustrationRes = 0,
        audioToSpeak = "这家医院的口腔专科口碑非常好",
        options = listOf(
            "Klinik spesialis gigi rumah sakit ini reputasinya sangat baik.",
            "Mie daging sapi kedai kecil ini rasanya sangat harum.",
            "Setelah lulus diploma dia langsung masuk perusahaan teknologi.",
            "Maaf jadwal kedua rapat ini bentrok, perlu disesuaikan."
        )
    ),

    Exercise(
        id = "u227_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi poli mata dan poli gigi di rumah sakit lantai berapa?",
        targetHanzi = "请问 眼科 和 牙 科 在 医院 几 楼",
        targetPinyin = "Qǐngwèn yǎnkē hé yá kē zài yīyuàn jǐ lóu",
        wordChips = listOf("几:jǐ", "在:zài", "医院:yīyuàn", "请问:Qǐngwèn", "眼科:yǎnkē", "牙:yá", "楼:lóu", "科:kē", "和:hé"),
        correctAnswer = "请问,眼科,和,牙,科,在,医院,几,楼",
        illustrationRes = 0,
        audioToSpeak = "请问眼科和牙科在医院几楼"
    ),

    Exercise(
        id = "u227_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Klinik spesialis gigi rumah sakit ini reputasinya sangat baik.",
        targetHanzi = "这 家 医院 的 口腔 专科 口碑 非常 好",
        targetPinyin = "Zhè jiā yīyuàn de kǒuqiāng zhuānkē kǒubēi fēicháng hǎo",
        wordChips = listOf("家:jiā", "专科:zhuānkē", "医院:yīyuàn", "口腔:kǒuqiāng", "口碑:kǒubēi", "这:Zhè", "的:de", "好:hǎo", "非常:fēicháng"),
        correctAnswer = "这,家,医院,的,口腔,专科,口碑,非常,好",
        audioToSpeak = "这家医院的口腔专科口碑非常好"
    )
)

val bab227Stage5Part2Exercises = listOf(
    Exercise(
        id = "u227_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专科",
        targetPinyin = "zhuānkē",
        targetTranslation = "program diploma / spesialis",
        correctAnswer = "program diploma / spesialis",
        audioToSpeak = "专科",
        pictureOptions = listOf(
            PictureOption("u227_s5_p2_opt1_1", "program diploma / spesialis", "", R.drawable.art_edu_school, true),
            PictureOption("u227_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u227_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u227_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u227_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特",
        targetPinyin = "tè",
        targetTranslation = "khusus / sangat (lisan)",
        correctAnswer = "khusus / sangat (lisan)",
        audioToSpeak = "特",
        pictureOptions = listOf(
            PictureOption("u227_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u227_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u227_s5_p2_opt2_1", "khusus / sangat (lisan)", "", R.drawable.art_body_mouth, true),
            PictureOption("u227_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u227_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "科",
        targetPinyin = "kē",
        targetTranslation = "jurusan",
        correctAnswer = "jurusan",
        audioToSpeak = "科",
        pictureOptions = listOf(
            PictureOption("u227_s5_p2_q3_pc1_opt3", "jurusan", "", R.drawable.art_edu_school, true),
            PictureOption("u227_s5_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u227_s5_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u227_s5_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u227_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u227_s5_p2_m3_1", "科", "kē", "jurusan"),
            MatchPairItem("u227_s5_p2_m3_2", "专科", "zhuānkē", "program diploma / spesialis"),
            MatchPairItem("u227_s5_p2_m3_3", "特", "tè", "khusus / sangat (lisan)")
        )
    ),

    Exercise(
        id = "u227_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "program diploma / spesialis",
        sentenceWithBlank = "专科 (________)",
        targetHanzi = "专科",
        targetPinyin = "zhuānkē",
        correctAnswer = "zhuanke",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "k", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "专科"
    ),

    Exercise(
        id = "u227_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "khusus / sangat (lisan)",
        sentenceWithBlank = "特 (________)",
        targetHanzi = "特",
        targetPinyin = "tè",
        correctAnswer = "te",
        keyboardKeys = listOf("t", "e", "a", "i", "o", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "特"
    ),

    Exercise(
        id = "u227_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 小店 的 牛肉面 味道 特 香",
        targetPinyin = "Zhèjiā xiǎodiàn de niúròumiàn wèidào tè xiāng",
        targetTranslation = "Mie daging sapi kedai kecil ini rasanya sangat harum.",
        correctAnswer = "Mie daging sapi kedai kecil ini rasanya sangat harum.",
        audioToSpeak = "这家小店的牛肉面味道特香",
        options = listOf(
            "Mie daging sapi kedai kecil ini rasanya sangat harum.",
            "Jam pintar kelas atas ini mendukung berbagai mode olahraga.",
            "Dari gedung bertingkat tinggi ini bisa memandang seluruh kota.",
            "Akhir pekan saya dan teman menonton film fiksi ilmiah besar."
        )
    ),

    Exercise(
        id = "u227_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 专科 毕业 后 直接 进入 了 一 家 科技 公司",
        targetPinyin = "Tā zhuānkē bìyè hòu zhíjiē jìnrù le yì jiā kējì gōngsī",
        targetTranslation = "Setelah lulus diploma dia langsung masuk perusahaan teknologi.",
        correctAnswer = "Setelah lulus diploma dia langsung masuk perusahaan teknologi.",
        illustrationRes = 0,
        audioToSpeak = "他专科毕业后直接进入了一家科技公司",
        options = listOf(
            "Setelah lulus diploma dia langsung masuk perusahaan teknologi.",
            "Mie daging sapi kedai kecil ini rasanya sangat harum.",
            "Maaf jadwal kedua rapat ini bentrok, perlu disesuaikan.",
            "Memperbarui firewall efektif menangkal serangan siber."
        )
    ),

    Exercise(
        id = "u227_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mie daging sapi kedai kecil ini rasanya sangat harum.",
        targetHanzi = "这家 小店 的 牛肉面 味道 特 香",
        targetPinyin = "Zhèjiā xiǎodiàn de niúròumiàn wèidào tè xiāng",
        wordChips = listOf("特:tè", "小店:xiǎodiàn", "这家:Zhèjiā", "的:de", "香:xiāng", "味道:wèidào", "牛肉面:niúròumiàn"),
        correctAnswer = "这家,小店,的,牛肉面,味道,特,香",
        illustrationRes = 0,
        audioToSpeak = "这家小店的牛肉面味道特香"
    ),

    Exercise(
        id = "u227_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah lulus diploma dia langsung masuk perusahaan teknologi.",
        targetHanzi = "他 专科 毕业 后 直接 进入 了 一 家 科技 公司",
        targetPinyin = "Tā zhuānkē bìyè hòu zhíjiē jìnrù le yì jiā kējì gōngsī",
        wordChips = listOf("公司:gōngsī", "直接:zhíjiē", "了:le", "他:Tā", "进入:jìnrù", "一:yì", "科技:kējì", "专科:zhuānkē", "后:hòu", "毕业:bìyè", "家:jiā"),
        correctAnswer = "他,专科,毕业,后,直接,进入,了,一,家,科技,公司",
        audioToSpeak = "他专科毕业后直接进入了一家科技公司"
    )
)
