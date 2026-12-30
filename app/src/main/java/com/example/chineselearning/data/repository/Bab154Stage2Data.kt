package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab154Stage2Part1Exercises = listOf(
    Exercise(
        id = "u154_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我在上初级班。",
        targetPinyin = "Wǒ zài shàng chūjí bān.",
        targetTranslation = "Saya sedang ikut kelas tingkat dasar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("初级:chūjí", "班。:bān.", "在:zài", "上:shàng", "我:Wǒ"),
        correctAnswer = "我,在,上,初级,班。",
        audioToSpeak = "我在上初级班。"
    ),
    Exercise(
        id = "u154_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他已经到高级了。",
        targetPinyin = "Tā yǐjīng dào gāojí le.",
        targetTranslation = "Dia sudah sampai tingkat lanjut.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "已经:yǐjīng", "高级:gāojí", "了。:le.", "到:dào"),
        correctAnswer = "他,已经,到,高级,了。",
        audioToSpeak = "他已经到高级了。"
    ),
    Exercise(
        id = "u154_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我在上初级班。",
        targetPinyin = "Wǒ zài shàng chūjí bān.",
        targetTranslation = "Saya sedang ikut kelas tingkat dasar.",
        sentenceWithBlank = "____ 在 上 初级 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "班。:bān.", "初级:chūjí", "在:zài"),
        correctAnswer = "我,班。",
        audioToSpeak = "我在上初级班。"
    ),
    Exercise(
        id = "u154_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他已经到高级了。",
        targetPinyin = "Tā yǐjīng dào gāojí le.",
        targetTranslation = "Dia sudah sampai tingkat lanjut.",
        sentenceWithBlank = "____ 已经 到 高级 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "了。:le.", "已经:yǐjīng", "高级:gāojí"),
        correctAnswer = "他,了。",
        audioToSpeak = "他已经到高级了。"
    ),
    Exercise(
        id = "u154_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初级",
        targetPinyin = "chūjí",
        targetTranslation = "Tingkat dasar",
        correctAnswer = "Tingkat dasar",
        audioToSpeak = "初级",
        pictureOptions = listOf(
            PictureOption("u154_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u154_s2_p1_opt1_1", "Tingkat dasar", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u154_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u154_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u154_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中级",
        targetPinyin = "zhōngjí",
        targetTranslation = "Tingkat menengah",
        correctAnswer = "Tingkat menengah",
        audioToSpeak = "中级",
        pictureOptions = listOf(
            PictureOption("u154_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u154_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u154_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u154_s2_p1_opt2_1", "Tingkat menengah", "", R.drawable.art_edu_exam_test, true)
        )
    ),

    Exercise(
        id = "u154_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高级",
        targetPinyin = "gāojí",
        targetTranslation = "Tingkat lanjut",
        correctAnswer = "Tingkat lanjut",
        audioToSpeak = "高级",
        pictureOptions = listOf(
            PictureOption("u154_s2_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u154_s2_p1_q3_pc1_opt3", "Tingkat lanjut", "", R.drawable.art_body_height, true),
            PictureOption("u154_s2_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u154_s2_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u154_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s2_p1_m3_1", "初级", "chūjí", "Tingkat dasar"),
            MatchPairItem("u154_s2_p1_m3_2", "中级", "zhōngjí", "Tingkat menengah"),
            MatchPairItem("u154_s2_p1_m3_3", "高级", "gāojí", "Tingkat lanjut")
        )
    ),

    Exercise(
        id = "u154_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tingkat dasar",
        sentenceWithBlank = "初级 (________)",
        targetHanzi = "初级",
        targetPinyin = "chūjí",
        correctAnswer = "chuji",
        keyboardKeys = listOf("c", "h", "u", "j", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "初级"
    ),

    Exercise(
        id = "u154_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tingkat menengah",
        sentenceWithBlank = "中级 (________)",
        targetHanzi = "中级",
        targetPinyin = "zhōngjí",
        correctAnswer = "zhongji",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "j", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "中级"
    ),

    Exercise(
        id = "u154_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 在 上 初级 班。",
        targetPinyin = "Wǒ zài shàng chūjí bān.",
        targetTranslation = "Saya sedang ikut kelas tingkat dasar.",
        correctAnswer = "Saya sedang ikut kelas tingkat dasar.",
        audioToSpeak = "我在上初级班。",
        options = listOf(
            "Saya sedang ikut kelas tingkat dasar.",
            "Buku ini cocok untuk pelajar tingkat menengah.",
            "Semester depan saya mau daftar kelas lanjutan.",
            "Dia sudah lulus tingkat lima."
        )
    ),

    Exercise(
        id = "u154_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 已经 到 高级 了。",
        targetPinyin = "Tā yǐjīng dào gāojí le.",
        targetTranslation = "Dia sudah sampai tingkat lanjut.",
        correctAnswer = "Dia sudah sampai tingkat lanjut.",
        illustrationRes = 0,
        audioToSpeak = "他已经到高级了。",
        options = listOf(
            "Dia sudah sampai tingkat lanjut.",
            "Restoran ini super enak.",
            "Aplikasi ponsel semalam otomatis naik tingkat.",
            "Saya super menantikan film ini."
        )
    ),

    Exercise(
        id = "u154_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sedang ikut kelas tingkat dasar.",
        targetHanzi = "我 在 上 初级 班。",
        targetPinyin = "Wǒ zài shàng chūjí bān.",
        wordChips = listOf("初级:chūjí", "班。:bān.", "在:zài", "上:shàng", "我:Wǒ"),
        correctAnswer = "我,在,上,初级,班。",
        illustrationRes = 0,
        audioToSpeak = "我在上初级班。"
    ),

    Exercise(
        id = "u154_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sudah sampai tingkat lanjut.",
        targetHanzi = "他 已经 到 高级 了。",
        targetPinyin = "Tā yǐjīng dào gāojí le.",
        wordChips = listOf("他:Tā", "已经:yǐjīng", "高级:gāojí", "了。:le.", "到:dào"),
        correctAnswer = "他,已经,到,高级,了。",
        audioToSpeak = "他已经到高级了。"
    )
)

val bab154Stage2Part2Exercises = listOf(
    Exercise(
        id = "u154_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中级",
        targetPinyin = "zhōngjí",
        targetTranslation = "Tingkat menengah",
        correctAnswer = "Tingkat menengah",
        audioToSpeak = "中级",
        pictureOptions = listOf(
            PictureOption("u154_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u154_s2_p2_opt1_1", "Tingkat menengah", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u154_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u154_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u154_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高级",
        targetPinyin = "gāojí",
        targetTranslation = "Tingkat lanjut",
        correctAnswer = "Tingkat lanjut",
        audioToSpeak = "高级",
        pictureOptions = listOf(
            PictureOption("u154_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u154_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u154_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u154_s2_p2_opt2_1", "Tingkat lanjut", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u154_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初级",
        targetPinyin = "chūjí",
        targetTranslation = "Tingkat dasar",
        correctAnswer = "Tingkat dasar",
        audioToSpeak = "初级",
        pictureOptions = listOf(
            PictureOption("u154_s2_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u154_s2_p2_q3_pc1_opt3", "Tingkat dasar", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u154_s2_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u154_s2_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u154_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s2_p2_m3_1", "初级", "chūjí", "Tingkat dasar"),
            MatchPairItem("u154_s2_p2_m3_2", "中级", "zhōngjí", "Tingkat menengah"),
            MatchPairItem("u154_s2_p2_m3_3", "高级", "gāojí", "Tingkat lanjut")
        )
    ),

    Exercise(
        id = "u154_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tingkat menengah",
        sentenceWithBlank = "中级 (________)",
        targetHanzi = "中级",
        targetPinyin = "zhōngjí",
        correctAnswer = "zhongji",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "j", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "中级"
    ),

    Exercise(
        id = "u154_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tingkat lanjut",
        sentenceWithBlank = "高级 (________)",
        targetHanzi = "高级",
        targetPinyin = "gāojí",
        correctAnswer = "gaoji",
        keyboardKeys = listOf("g", "a", "o", "j", "i", "e", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "高级"
    ),

    Exercise(
        id = "u154_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 书 适合 中级 学习者。",
        targetPinyin = "Zhè běn shū shìhé zhōngjí xuéxízhě.",
        targetTranslation = "Buku ini cocok untuk pelajar tingkat menengah.",
        correctAnswer = "Buku ini cocok untuk pelajar tingkat menengah.",
        audioToSpeak = "这本书适合中级学习者。",
        options = listOf(
            "Buku ini cocok untuk pelajar tingkat menengah.",
            "Semester depan saya mau daftar kelas lanjutan.",
            "Dia sudah lulus tingkat lima.",
            "Restoran ini super enak."
        )
    ),

    Exercise(
        id = "u154_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "下学期 我 要 报 高级 课。",
        targetPinyin = "Xiàxuéqī wǒ yào bào gāojí kè.",
        targetTranslation = "Semester depan saya mau daftar kelas lanjutan.",
        correctAnswer = "Semester depan saya mau daftar kelas lanjutan.",
        illustrationRes = 0,
        audioToSpeak = "下学期我要报高级课。",
        options = listOf(
            "Semester depan saya mau daftar kelas lanjutan.",
            "Aplikasi ponsel semalam otomatis naik tingkat.",
            "Saya super menantikan film ini.",
            "Penampilannya sangat luar biasa."
        )
    ),

    Exercise(
        id = "u154_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buku ini cocok untuk pelajar tingkat menengah.",
        targetHanzi = "这 本 书 适合 中级 学习者。",
        targetPinyin = "Zhè běn shū shìhé zhōngjí xuéxízhě.",
        wordChips = listOf("这:Zhè", "中级:zhōngjí", "书:shū", "适合:shìhé", "本:běn", "学习者。:xuéxízhě."),
        correctAnswer = "这,本,书,适合,中级,学习者。",
        illustrationRes = 0,
        audioToSpeak = "这本书适合中级学习者。"
    ),

    Exercise(
        id = "u154_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semester depan saya mau daftar kelas lanjutan.",
        targetHanzi = "下学期 我 要 报 高级 课。",
        targetPinyin = "Xiàxuéqī wǒ yào bào gāojí kè.",
        wordChips = listOf("课。:kè.", "高级:gāojí", "我:wǒ", "报:bào", "下学期:Xiàxuéqī", "要:yào"),
        correctAnswer = "下学期,我,要,报,高级,课。",
        audioToSpeak = "下学期我要报高级课。"
    )
)
