package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab194Stage5Part1Exercises = listOf(
    Exercise(
        id = "u194_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥退伍前是一名优秀军人",
        targetPinyin = "Gēge tuìwǔ qián shì yì míng yōuxiù jūnrén",
        targetTranslation = "Kakak sebelum pensiun adalah seorang prajurit unggul.",
        dialogueSpeakerText = "地铁站里专门铺设了盲人通道",
        dialogueSpeakerPinyin = "Dìtiězhàn lǐ zhuānmén pūshè le mángrén tōngdào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("前:qián", "退伍:tuìwǔ", "名:míng", "是:shì", "优秀:yōuxiù", "一:yì", "哥哥:Gēge", "军人:jūnrén"),
        correctAnswer = "哥哥,退伍,前,是,一,名,优秀,军人",
        audioToSpeak = "哥哥退伍前是一名优秀军人"
    ),
    Exercise(
        id = "u194_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "地铁站里专门铺设了盲人通道",
        targetPinyin = "Dìtiězhàn lǐ zhuānmén pūshè le mángrén tōngdào",
        targetTranslation = "Di stasiun MRT khusus dipasang jalur tunanetra.",
        dialogueSpeakerText = "哥哥退伍前是一名优秀军人",
        dialogueSpeakerPinyin = "Gēge tuìwǔ qián shì yì míng yōuxiù jūnrén",
        dialogueBlankIsFirst = false,
        wordChips = listOf("专门:zhuānmén", "盲人:mángrén", "了:le", "里:lǐ", "地铁站:Dìtiězhàn", "铺设:pūshè", "通道:tōngdào"),
        correctAnswer = "地铁站,里,专门,铺设,了,盲人,通道",
        audioToSpeak = "地铁站里专门铺设了盲人通道"
    ),
    Exercise(
        id = "u194_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥退伍前是一名优秀军人",
        targetPinyin = "Gēge tuìwǔ qián shì yì míng yōuxiù jūnrén",
        targetTranslation = "Kakak sebelum pensiun adalah seorang prajurit unggul.",
        sentenceWithBlank = "____ 退伍 前 是 一 名 优秀 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "军人:jūnrén", "前:qián", "退伍:tuìwǔ"),
        correctAnswer = "哥哥,军人",
        audioToSpeak = "哥哥退伍前是一名优秀军人"
    ),
    Exercise(
        id = "u194_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "地铁站里专门铺设了盲人通道",
        targetPinyin = "Dìtiězhàn lǐ zhuānmén pūshè le mángrén tōngdào",
        targetTranslation = "Di stasiun MRT khusus dipasang jalur tunanetra.",
        sentenceWithBlank = "____ 里 专门 铺设 了 盲人 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("地铁站:Dìtiězhàn", "通道:tōngdào", "专门:zhuānmén", "盲人:mángrén"),
        correctAnswer = "地铁站,通道",
        audioToSpeak = "地铁站里专门铺设了盲人通道"
    ),
    Exercise(
        id = "u194_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "军人",
        targetPinyin = "jūnrén",
        targetTranslation = "tentara / prajurit",
        correctAnswer = "tentara / prajurit",
        audioToSpeak = "军人",
        pictureOptions = listOf(
            PictureOption("u194_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u194_s5_p1_opt1_1", "tentara / prajurit", "", R.drawable.art_person_single, true),
            PictureOption("u194_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u194_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u194_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盲人",
        targetPinyin = "mángrén",
        targetTranslation = "tunanetra",
        correctAnswer = "tunanetra",
        audioToSpeak = "盲人",
        pictureOptions = listOf(
            PictureOption("u194_s5_p1_opt2_1", "tunanetra", "", R.drawable.art_person_single, true),
            PictureOption("u194_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u194_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u194_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u194_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "游人",
        targetPinyin = "yóurén",
        targetTranslation = "wisatawan / pengunjung",
        correctAnswer = "wisatawan / pengunjung",
        audioToSpeak = "游人",
        pictureOptions = listOf(
            PictureOption("u194_s5_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u194_s5_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u194_s5_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u194_s5_p1_q3_pc1_opt3", "wisatawan / pengunjung", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u194_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u194_s5_p1_m3_1", "军人", "jūnrén", "tentara / prajurit"),
            MatchPairItem("u194_s5_p1_m3_2", "盲人", "mángrén", "tunanetra"),
            MatchPairItem("u194_s5_p1_m3_3", "游人", "yóurén", "wisatawan / pengunjung")
        )
    ),

    Exercise(
        id = "u194_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tentara / prajurit",
        sentenceWithBlank = "军人 (________)",
        targetHanzi = "军人",
        targetPinyin = "jūnrén",
        correctAnswer = "junren",
        keyboardKeys = listOf("j", "u", "n", "r", "e", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "军人"
    ),

    Exercise(
        id = "u194_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tunanetra",
        sentenceWithBlank = "盲人 (________)",
        targetHanzi = "盲人",
        targetPinyin = "mángrén",
        correctAnswer = "mangren",
        keyboardKeys = listOf("m", "a", "n", "g", "r", "e", "i", "o", "u", "h", "s", "t"),
        audioToSpeak = "盲人"
    ),

    Exercise(
        id = "u194_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 退伍 前 是 一 名 优秀 军人",
        targetPinyin = "Gēge tuìwǔ qián shì yì míng yōuxiù jūnrén",
        targetTranslation = "Kakak sebelum pensiun adalah seorang prajurit unggul.",
        correctAnswer = "Kakak sebelum pensiun adalah seorang prajurit unggul.",
        audioToSpeak = "哥哥退伍前是一名优秀军人",
        options = listOf(
            "Kakak sebelum pensiun adalah seorang prajurit unggul.",
            "Bepergian wisata ingat membawa kartu identitas.",
            "Menerima telepon asing harus waspada penipu.",
            "Antarteman tidak seharusnya saling menipu."
        )
    ),

    Exercise(
        id = "u194_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "地铁站 里 专门 铺设 了 盲人 通道",
        targetPinyin = "Dìtiězhàn lǐ zhuānmén pūshè le mángrén tōngdào",
        targetTranslation = "Di stasiun MRT khusus dipasang jalur tunanetra.",
        correctAnswer = "Di stasiun MRT khusus dipasang jalur tunanetra.",
        illustrationRes = 0,
        audioToSpeak = "地铁站里专门铺设了盲人通道",
        options = listOf(
            "Di stasiun MRT khusus dipasang jalur tunanetra.",
            "Akhir pekan wisatawan di tepi Danau Barat sangat banyak.",
            "Kami berinisiatif menuntun tunanetra menyeberang jalan.",
            "Dia melambaikan tangan di pinggir jalan menyetop taksi."
        )
    ),

    Exercise(
        id = "u194_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak sebelum pensiun adalah seorang prajurit unggul.",
        targetHanzi = "哥哥 退伍 前 是 一 名 优秀 军人",
        targetPinyin = "Gēge tuìwǔ qián shì yì míng yōuxiù jūnrén",
        wordChips = listOf("前:qián", "退伍:tuìwǔ", "名:míng", "是:shì", "优秀:yōuxiù", "一:yì", "哥哥:Gēge", "军人:jūnrén"),
        correctAnswer = "哥哥,退伍,前,是,一,名,优秀,军人",
        illustrationRes = 0,
        audioToSpeak = "哥哥退伍前是一名优秀军人"
    ),

    Exercise(
        id = "u194_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di stasiun MRT khusus dipasang jalur tunanetra.",
        targetHanzi = "地铁站 里 专门 铺设 了 盲人 通道",
        targetPinyin = "Dìtiězhàn lǐ zhuānmén pūshè le mángrén tōngdào",
        wordChips = listOf("专门:zhuānmén", "盲人:mángrén", "了:le", "里:lǐ", "地铁站:Dìtiězhàn", "铺设:pūshè", "通道:tōngdào"),
        correctAnswer = "地铁站,里,专门,铺设,了,盲人,通道",
        audioToSpeak = "地铁站里专门铺设了盲人通道"
    )
)

val bab194Stage5Part2Exercises = listOf(
    Exercise(
        id = "u194_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盲人",
        targetPinyin = "mángrén",
        targetTranslation = "tunanetra",
        correctAnswer = "tunanetra",
        audioToSpeak = "盲人",
        pictureOptions = listOf(
            PictureOption("u194_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u194_s5_p2_opt1_1", "tunanetra", "", R.drawable.art_person_single, true),
            PictureOption("u194_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u194_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u194_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "游人",
        targetPinyin = "yóurén",
        targetTranslation = "wisatawan / pengunjung",
        correctAnswer = "wisatawan / pengunjung",
        audioToSpeak = "游人",
        pictureOptions = listOf(
            PictureOption("u194_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u194_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u194_s5_p2_opt2_1", "wisatawan / pengunjung", "", R.drawable.art_tour_travel, true),
            PictureOption("u194_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u194_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "军人",
        targetPinyin = "jūnrén",
        targetTranslation = "tentara / prajurit",
        correctAnswer = "tentara / prajurit",
        audioToSpeak = "军人",
        pictureOptions = listOf(
            PictureOption("u194_s5_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u194_s5_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u194_s5_p2_q3_pc1_opt1", "tentara / prajurit", "", R.drawable.art_person_single, true),
            PictureOption("u194_s5_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u194_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u194_s5_p2_m3_1", "军人", "jūnrén", "tentara / prajurit"),
            MatchPairItem("u194_s5_p2_m3_2", "盲人", "mángrén", "tunanetra"),
            MatchPairItem("u194_s5_p2_m3_3", "游人", "yóurén", "wisatawan / pengunjung")
        )
    ),

    Exercise(
        id = "u194_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tunanetra",
        sentenceWithBlank = "盲人 (________)",
        targetHanzi = "盲人",
        targetPinyin = "mángrén",
        correctAnswer = "mangren",
        keyboardKeys = listOf("m", "a", "n", "g", "r", "e", "i", "o", "u", "h", "s", "t"),
        audioToSpeak = "盲人"
    ),

    Exercise(
        id = "u194_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wisatawan / pengunjung",
        sentenceWithBlank = "游人 (________)",
        targetHanzi = "游人",
        targetPinyin = "yóurén",
        correctAnswer = "youren",
        keyboardKeys = listOf("y", "o", "u", "r", "e", "n", "a", "i", "g", "h", "s", "t"),
        audioToSpeak = "游人"
    ),

    Exercise(
        id = "u194_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 西湖 边 的 游人 非常 多",
        targetPinyin = "Zhōumò Xīhú biān de yóurén fēicháng duō",
        targetTranslation = "Akhir pekan wisatawan di tepi Danau Barat sangat banyak.",
        correctAnswer = "Akhir pekan wisatawan di tepi Danau Barat sangat banyak.",
        audioToSpeak = "周末西湖边的游人非常多",
        options = listOf(
            "Akhir pekan wisatawan di tepi Danau Barat sangat banyak.",
            "Menerima telepon asing harus waspada penipu.",
            "Antarteman tidak seharusnya saling menipu.",
            "Sepuluh tahun berlalu pemandangan di sini tetap indah."
        )
    ),

    Exercise(
        id = "u194_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 主动 扶 着 盲人 过 马路",
        targetPinyin = "Wǒmen zhǔdòng fú zhe mángrén guò mǎlù",
        targetTranslation = "Kami berinisiatif menuntun tunanetra menyeberang jalan.",
        correctAnswer = "Kami berinisiatif menuntun tunanetra menyeberang jalan.",
        illustrationRes = 0,
        audioToSpeak = "我们主动扶着盲人过马路",
        options = listOf(
            "Kami berinisiatif menuntun tunanetra menyeberang jalan.",
            "Akhir pekan wisatawan di tepi Danau Barat sangat banyak.",
            "Dia melambaikan tangan di pinggir jalan menyetop taksi.",
            "Salah sendiri jangan menyalahkan orang lain."
        )
    ),

    Exercise(
        id = "u194_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan wisatawan di tepi Danau Barat sangat banyak.",
        targetHanzi = "周末 西湖 边 的 游人 非常 多",
        targetPinyin = "Zhōumò Xīhú biān de yóurén fēicháng duō",
        wordChips = listOf("的:de", "西湖:Xīhú", "非常:fēicháng", "周末:Zhōumò", "边:biān", "游人:yóurén", "多:duō"),
        correctAnswer = "周末,西湖,边,的,游人,非常,多",
        illustrationRes = 0,
        audioToSpeak = "周末西湖边的游人非常多"
    ),

    Exercise(
        id = "u194_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami berinisiatif menuntun tunanetra menyeberang jalan.",
        targetHanzi = "我们 主动 扶 着 盲人 过 马路",
        targetPinyin = "Wǒmen zhǔdòng fú zhe mángrén guò mǎlù",
        wordChips = listOf("扶:fú", "盲人:mángrén", "着:zhe", "我们:Wǒmen", "主动:zhǔdòng", "过:guò", "马路:mǎlù"),
        correctAnswer = "我们,主动,扶,着,盲人,过,马路",
        audioToSpeak = "我们主动扶着盲人过马路"
    )
)
