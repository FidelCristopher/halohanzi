package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab210Stage6Part1Exercises = listOf(
    Exercise(
        id = "u210_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这部电影的结局让许多观众感到悲伤",
        targetPinyin = "Zhè bù diànyǐng de jiéjú ràng xǔduō guānzhòng gǎndào bēishāng",
        targetTranslation = "Akhir film ini membuat banyak penonton merasa sedih.",
        dialogueSpeakerText = "听到他辞职去创业我感到非常惊讶",
        dialogueSpeakerPinyin = "Tīngdào tā cízhí qù chuàngyè wǒ gǎndào fēicháng jīngyà",
        dialogueBlankIsFirst = true,
        wordChips = listOf("许多:xǔduō", "结局:jiéjú", "感到:gǎndào", "这:Zhè", "悲伤:bēishāng", "观众:guānzhòng", "让:ràng", "的:de", "部:bù", "电影:diànyǐng"),
        correctAnswer = "这,部,电影,的,结局,让,许多,观众,感到,悲伤",
        audioToSpeak = "这部电影的结局让许多观众感到悲伤"
    ),
    Exercise(
        id = "u210_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "听到他辞职去创业我感到非常惊讶",
        targetPinyin = "Tīngdào tā cízhí qù chuàngyè wǒ gǎndào fēicháng jīngyà",
        targetTranslation = "Mendengar dia resign untuk merintis usaha saya sangat terkejut.",
        dialogueSpeakerText = "这部电影的结局让许多观众感到悲伤",
        dialogueSpeakerPinyin = "Zhè bù diànyǐng de jiéjú ràng xǔduō guānzhòng gǎndào bēishāng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("去:qù", "非常:fēicháng", "辞职:cízhí", "感到:gǎndào", "他:tā", "惊讶:jīngyà", "我:wǒ", "创业:chuàngyè", "听到:Tīngdào"),
        correctAnswer = "听到,他,辞职,去,创业,我,感到,非常,惊讶",
        audioToSpeak = "听到他辞职去创业我感到非常惊讶"
    ),
    Exercise(
        id = "u210_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这部电影的结局让许多观众感到悲伤",
        targetPinyin = "Zhè bù diànyǐng de jiéjú ràng xǔduō guānzhòng gǎndào bēishāng",
        targetTranslation = "Akhir film ini membuat banyak penonton merasa sedih.",
        sentenceWithBlank = "____ 部 电影 的 结局 让 许多 观众 感到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "悲伤:bēishāng", "许多:xǔduō", "结局:jiéjú"),
        correctAnswer = "这,悲伤",
        audioToSpeak = "这部电影的结局让许多观众感到悲伤"
    ),
    Exercise(
        id = "u210_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "听到他辞职去创业我感到非常惊讶",
        targetPinyin = "Tīngdào tā cízhí qù chuàngyè wǒ gǎndào fēicháng jīngyà",
        targetTranslation = "Mendengar dia resign untuk merintis usaha saya sangat terkejut.",
        sentenceWithBlank = "____ 他 辞职 去 创业 我 感到 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("听到:Tīngdào", "惊讶:jīngyà", "去:qù", "非常:fēicháng"),
        correctAnswer = "听到,惊讶",
        audioToSpeak = "听到他辞职去创业我感到非常惊讶"
    ),
    Exercise(
        id = "u210_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "悲伤",
        targetPinyin = "bēishāng",
        targetTranslation = "sedih / berduka",
        correctAnswer = "sedih / berduka",
        audioToSpeak = "悲伤",
        pictureOptions = listOf(
            PictureOption("u210_s6_p1_opt1_1", "sedih / berduka", "", R.drawable.art_mod_wrong, true),
            PictureOption("u210_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u210_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u210_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u210_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "惊讶",
        targetPinyin = "jīngyà",
        targetTranslation = "terkejut / heran",
        correctAnswer = "terkejut / heran",
        audioToSpeak = "惊讶",
        pictureOptions = listOf(
            PictureOption("u210_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u210_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u210_s6_p1_opt2_1", "terkejut / heran", "", R.drawable.art_emotion_surprise, true),
            PictureOption("u210_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u210_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "隔壁",
        targetPinyin = "gébì",
        targetTranslation = "sebelah (kamar/rumah)",
        correctAnswer = "sebelah (kamar/rumah)",
        audioToSpeak = "隔壁",
        pictureOptions = listOf(
            PictureOption("u210_s6_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u210_s6_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u210_s6_p1_q3_pc1_opt3", "sebelah (kamar/rumah)", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u210_s6_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u210_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u210_s6_p1_m3_1", "悲伤", "bēishāng", "sedih / berduka"),
            MatchPairItem("u210_s6_p1_m3_2", "惊讶", "jīngyà", "terkejut / heran"),
            MatchPairItem("u210_s6_p1_m3_3", "隔壁", "gébì", "sebelah (kamar/rumah)")
        )
    ),

    Exercise(
        id = "u210_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedih / berduka",
        sentenceWithBlank = "悲伤 (________)",
        targetHanzi = "悲伤",
        targetPinyin = "bēishāng",
        correctAnswer = "beishang",
        keyboardKeys = listOf("b", "e", "i", "s", "h", "a", "n", "g", "o", "u", "t", "l"),
        audioToSpeak = "悲伤"
    ),

    Exercise(
        id = "u210_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terkejut / heran",
        sentenceWithBlank = "惊讶 (________)",
        targetHanzi = "惊讶",
        targetPinyin = "jīngyà",
        correctAnswer = "jingya",
        keyboardKeys = listOf("j", "i", "n", "g", "y", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "惊讶"
    ),

    Exercise(
        id = "u210_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 部 电影 的 结局 让 许多 观众 感到 悲伤",
        targetPinyin = "Zhè bù diànyǐng de jiéjú ràng xǔduō guānzhòng gǎndào bēishāng",
        targetTranslation = "Akhir film ini membuat banyak penonton merasa sedih.",
        correctAnswer = "Akhir film ini membuat banyak penonton merasa sedih.",
        audioToSpeak = "这部电影的结局让许多观众感到悲伤",
        options = listOf(
            "Akhir film ini membuat banyak penonton merasa sedih.",
            "Belanja mencapai seratus yuan bebas ongkos kirim.",
            "Pertama kali berpidato wajar saja sedikit gugup.",
            "Sekolah setiap semester mengadakan latihan pemadam kebakaran."
        )
    ),

    Exercise(
        id = "u210_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "听到 他 辞职 去 创业 我 感到 非常 惊讶",
        targetPinyin = "Tīngdào tā cízhí qù chuàngyè wǒ gǎndào fēicháng jīngyà",
        targetTranslation = "Mendengar dia resign untuk merintis usaha saya sangat terkejut.",
        correctAnswer = "Mendengar dia resign untuk merintis usaha saya sangat terkejut.",
        illustrationRes = 0,
        audioToSpeak = "听到他辞职去创业我感到非常惊讶",
        options = listOf(
            "Mendengar dia resign untuk merintis usaha saya sangat terkejut.",
            "Akhir film ini membuat banyak penonton merasa sedih.",
            "Tetangga sebelah yang baru pindah sangat ramah.",
            "Dia dengan terkejut mendapati dirinya ternyata menang undian."
        )
    ),

    Exercise(
        id = "u210_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir film ini membuat banyak penonton merasa sedih.",
        targetHanzi = "这 部 电影 的 结局 让 许多 观众 感到 悲伤",
        targetPinyin = "Zhè bù diànyǐng de jiéjú ràng xǔduō guānzhòng gǎndào bēishāng",
        wordChips = listOf("许多:xǔduō", "结局:jiéjú", "感到:gǎndào", "这:Zhè", "悲伤:bēishāng", "观众:guānzhòng", "让:ràng", "的:de", "部:bù", "电影:diànyǐng"),
        correctAnswer = "这,部,电影,的,结局,让,许多,观众,感到,悲伤",
        illustrationRes = 0,
        audioToSpeak = "这部电影的结局让许多观众感到悲伤"
    ),

    Exercise(
        id = "u210_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendengar dia resign untuk merintis usaha saya sangat terkejut.",
        targetHanzi = "听到 他 辞职 去 创业 我 感到 非常 惊讶",
        targetPinyin = "Tīngdào tā cízhí qù chuàngyè wǒ gǎndào fēicháng jīngyà",
        wordChips = listOf("去:qù", "非常:fēicháng", "辞职:cízhí", "感到:gǎndào", "他:tā", "惊讶:jīngyà", "我:wǒ", "创业:chuàngyè", "听到:Tīngdào"),
        correctAnswer = "听到,他,辞职,去,创业,我,感到,非常,惊讶",
        audioToSpeak = "听到他辞职去创业我感到非常惊讶"
    )
)

val bab210Stage6Part2Exercises = listOf(
    Exercise(
        id = "u210_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "惊讶",
        targetPinyin = "jīngyà",
        targetTranslation = "terkejut / heran",
        correctAnswer = "terkejut / heran",
        audioToSpeak = "惊讶",
        pictureOptions = listOf(
            PictureOption("u210_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u210_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u210_s6_p2_opt1_1", "terkejut / heran", "", R.drawable.art_emotion_surprise, true),
            PictureOption("u210_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u210_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "隔壁",
        targetPinyin = "gébì",
        targetTranslation = "sebelah (kamar/rumah)",
        correctAnswer = "sebelah (kamar/rumah)",
        audioToSpeak = "隔壁",
        pictureOptions = listOf(
            PictureOption("u210_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u210_s6_p2_opt2_1", "sebelah (kamar/rumah)", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u210_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u210_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u210_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "悲伤",
        targetPinyin = "bēishāng",
        targetTranslation = "sedih / berduka",
        correctAnswer = "sedih / berduka",
        audioToSpeak = "悲伤",
        pictureOptions = listOf(
            PictureOption("u210_s6_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u210_s6_p2_q3_pc1_opt4", "sedih / berduka", "", R.drawable.art_mod_wrong, true),
            PictureOption("u210_s6_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u210_s6_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u210_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u210_s6_p2_m3_1", "悲伤", "bēishāng", "sedih / berduka"),
            MatchPairItem("u210_s6_p2_m3_2", "惊讶", "jīngyà", "terkejut / heran"),
            MatchPairItem("u210_s6_p2_m3_3", "隔壁", "gébì", "sebelah (kamar/rumah)")
        )
    ),

    Exercise(
        id = "u210_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terkejut / heran",
        sentenceWithBlank = "惊讶 (________)",
        targetHanzi = "惊讶",
        targetPinyin = "jīngyà",
        correctAnswer = "jingya",
        keyboardKeys = listOf("j", "i", "n", "g", "y", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "惊讶"
    ),

    Exercise(
        id = "u210_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebelah (kamar/rumah)",
        sentenceWithBlank = "隔壁 (________)",
        targetHanzi = "隔壁",
        targetPinyin = "gébì",
        correctAnswer = "gebi",
        keyboardKeys = listOf("g", "e", "b", "i", "a", "o", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "隔壁"
    ),

    Exercise(
        id = "u210_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "隔壁 新 搬来 的 邻居 非常 友好",
        targetPinyin = "Gébì xīn bānlái de línjū fēicháng yǒuhǎo",
        targetTranslation = "Tetangga sebelah yang baru pindah sangat ramah.",
        correctAnswer = "Tetangga sebelah yang baru pindah sangat ramah.",
        audioToSpeak = "隔壁新搬来的邻居非常友好",
        options = listOf(
            "Tetangga sebelah yang baru pindah sangat ramah.",
            "Pertama kali berpidato wajar saja sedikit gugup.",
            "Sekolah setiap semester mengadakan latihan pemadam kebakaran.",
            "Saya sudah memesan restoran untuk besok pukul enam sore."
        )
    ),

    Exercise(
        id = "u210_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 惊讶 地 发现 自己 居然 中奖 了",
        targetPinyin = "Tā jīngyà de fāxiàn zìjǐ jūrán zhòngjiǎng le",
        targetTranslation = "Dia dengan terkejut mendapati dirinya ternyata menang undian.",
        correctAnswer = "Dia dengan terkejut mendapati dirinya ternyata menang undian.",
        illustrationRes = 0,
        audioToSpeak = "他惊讶地发现自己居然中奖了",
        options = listOf(
            "Dia dengan terkejut mendapati dirinya ternyata menang undian.",
            "Mendengar dia resign untuk merintis usaha saya sangat terkejut.",
            "Tetangga sebelah yang baru pindah sangat ramah.",
            "Berjalan setelah hujan hati-hati jangan sampai lumpur memercik ke celana."
        )
    ),

    Exercise(
        id = "u210_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tetangga sebelah yang baru pindah sangat ramah.",
        targetHanzi = "隔壁 新 搬来 的 邻居 非常 友好",
        targetPinyin = "Gébì xīn bānlái de línjū fēicháng yǒuhǎo",
        wordChips = listOf("邻居:línjū", "友好:yǒuhǎo", "隔壁:Gébì", "新:xīn", "的:de", "非常:fēicháng", "搬来:bānlái"),
        correctAnswer = "隔壁,新,搬来,的,邻居,非常,友好",
        illustrationRes = 0,
        audioToSpeak = "隔壁新搬来的邻居非常友好"
    ),

    Exercise(
        id = "u210_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia dengan terkejut mendapati dirinya ternyata menang undian.",
        targetHanzi = "他 惊讶 地 发现 自己 居然 中奖 了",
        targetPinyin = "Tā jīngyà de fāxiàn zìjǐ jūrán zhòngjiǎng le",
        wordChips = listOf("自己:zìjǐ", "发现:fāxiàn", "地:de", "了:le", "他:Tā", "惊讶:jīngyà", "居然:jūrán", "中奖:zhòngjiǎng"),
        correctAnswer = "他,惊讶,地,发现,自己,居然,中奖,了",
        audioToSpeak = "他惊讶地发现自己居然中奖了"
    )
)
