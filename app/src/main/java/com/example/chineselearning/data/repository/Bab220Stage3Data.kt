package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab220Stage3Part1Exercises = listOf(
    Exercise(
        id = "u220_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师善于引导学生自己发现答案",
        targetPinyin = "Lǎoshī shànyú yǐndǎo xuésheng zìjǐ fāxiàn dá’àn",
        targetTranslation = "Guru pandai membimbing murid menemukan jawaban sendiri.",
        dialogueSpeakerText = "这部纪录片播出后引发了广泛讨论",
        dialogueSpeakerPinyin = "Zhèbù jìlùpiàn bōchū hòu yǐnfā le guǎngfàn tǎolùn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("学生:xuésheng", "发现:fāxiàn", "答案:dá’àn", "自己:zìjǐ", "善于:shànyú", "引导:yǐndǎo", "老师:Lǎoshī"),
        correctAnswer = "老师,善于,引导,学生,自己,发现,答案",
        audioToSpeak = "老师善于引导学生自己发现答案"
    ),
    Exercise(
        id = "u220_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这部纪录片播出后引发了广泛讨论",
        targetPinyin = "Zhèbù jìlùpiàn bōchū hòu yǐnfā le guǎngfàn tǎolùn",
        targetTranslation = "Setelah tayang dokumenter ini memicu diskusi luas.",
        dialogueSpeakerText = "老师善于引导学生自己发现答案",
        dialogueSpeakerPinyin = "Lǎoshī shànyú yǐndǎo xuésheng zìjǐ fāxiàn dá’àn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这部:Zhèbù", "讨论:tǎolùn", "了:le", "播出:bōchū", "后:hòu", "纪录片:jìlùpiàn", "广泛:guǎngfàn", "引发:yǐnfā"),
        correctAnswer = "这部,纪录片,播出,后,引发,了,广泛,讨论",
        audioToSpeak = "这部纪录片播出后引发了广泛讨论"
    ),
    Exercise(
        id = "u220_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师善于引导学生自己发现答案",
        targetPinyin = "Lǎoshī shànyú yǐndǎo xuésheng zìjǐ fāxiàn dá’àn",
        targetTranslation = "Guru pandai membimbing murid menemukan jawaban sendiri.",
        sentenceWithBlank = "____ 善于 引导 学生 自己 发现 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "答案:dá’àn", "学生:xuésheng", "发现:fāxiàn"),
        correctAnswer = "老师,答案",
        audioToSpeak = "老师善于引导学生自己发现答案"
    ),
    Exercise(
        id = "u220_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这部纪录片播出后引发了广泛讨论",
        targetPinyin = "Zhèbù jìlùpiàn bōchū hòu yǐnfā le guǎngfàn tǎolùn",
        targetTranslation = "Setelah tayang dokumenter ini memicu diskusi luas.",
        sentenceWithBlank = "____ 纪录片 播出 后 引发 了 广泛 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这部:Zhèbù", "讨论:tǎolùn", "了:le", "播出:bōchū"),
        correctAnswer = "这部,讨论",
        audioToSpeak = "这部纪录片播出后引发了广泛讨论"
    ),
    Exercise(
        id = "u220_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "引导",
        targetPinyin = "yǐndǎo",
        targetTranslation = "membimbing / mengarahkan",
        correctAnswer = "membimbing / mengarahkan",
        audioToSpeak = "引导",
        pictureOptions = listOf(
            PictureOption("u220_s3_p1_opt1_1", "membimbing / mengarahkan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u220_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u220_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u220_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u220_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "引发",
        targetPinyin = "yǐnfā",
        targetTranslation = "memicu / menimbulkan",
        correctAnswer = "memicu / menimbulkan",
        audioToSpeak = "引发",
        pictureOptions = listOf(
            PictureOption("u220_s3_p1_opt2_1", "memicu / menimbulkan", "", R.drawable.art_body_hair, true),
            PictureOption("u220_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u220_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u220_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u220_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "引入",
        targetPinyin = "yǐnrù",
        targetTranslation = "memperkenalkan",
        correctAnswer = "memperkenalkan",
        audioToSpeak = "引入",
        pictureOptions = listOf(
            PictureOption("u220_s3_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u220_s3_p1_q3_pc1_opt1", "memperkenalkan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u220_s3_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u220_s3_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u220_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u220_s3_p1_m3_1", "引导", "yǐndǎo", "membimbing / mengarahkan"),
            MatchPairItem("u220_s3_p1_m3_2", "引发", "yǐnfā", "memicu / menimbulkan"),
            MatchPairItem("u220_s3_p1_m3_3", "引入", "yǐnrù", "memperkenalkan")
        )
    ),

    Exercise(
        id = "u220_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membimbing / mengarahkan",
        sentenceWithBlank = "引导 (________)",
        targetHanzi = "引导",
        targetPinyin = "yǐndǎo",
        correctAnswer = "yindao",
        keyboardKeys = listOf("y", "i", "n", "d", "a", "o", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "引导"
    ),

    Exercise(
        id = "u220_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memicu / menimbulkan",
        sentenceWithBlank = "引发 (________)",
        targetHanzi = "引发",
        targetPinyin = "yǐnfā",
        correctAnswer = "yinfa",
        keyboardKeys = listOf("y", "i", "n", "f", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "引发"
    ),

    Exercise(
        id = "u220_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 善于 引导 学生 自己 发现 答案",
        targetPinyin = "Lǎoshī shànyú yǐndǎo xuésheng zìjǐ fāxiàn dá’àn",
        targetTranslation = "Guru pandai membimbing murid menemukan jawaban sendiri.",
        correctAnswer = "Guru pandai membimbing murid menemukan jawaban sendiri.",
        audioToSpeak = "老师善于引导学生自己发现答案",
        options = listOf(
            "Guru pandai membimbing murid menemukan jawaban sendiri.",
            "Transportasi rel kota membuat perjalanan kerja jauh lebih mudah.",
            "Setelah tayang dokumenter ini memicu diskusi luas.",
            "Sekolah tahun ini mendatangkan banyak alat laboratorium canggih."
        )
    ),

    Exercise(
        id = "u220_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这部 纪录片 播出 后 引发 了 广泛 讨论",
        targetPinyin = "Zhèbù jìlùpiàn bōchū hòu yǐnfā le guǎngfàn tǎolùn",
        targetTranslation = "Setelah tayang dokumenter ini memicu diskusi luas.",
        correctAnswer = "Setelah tayang dokumenter ini memicu diskusi luas.",
        illustrationRes = 0,
        audioToSpeak = "这部纪录片播出后引发了广泛讨论",
        options = listOf(
            "Setelah tayang dokumenter ini memicu diskusi luas.",
            "Pembukaannya yang jenaka memancing tawa seluruh hadirin.",
            "Detektif menemukan petunjuk kunci kasus dari lokasi.",
            "Sepulang kerja ayo kita bersama-sama jalan ke toko buku dekat sini."
        )
    ),

    Exercise(
        id = "u220_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru pandai membimbing murid menemukan jawaban sendiri.",
        targetHanzi = "老师 善于 引导 学生 自己 发现 答案",
        targetPinyin = "Lǎoshī shànyú yǐndǎo xuésheng zìjǐ fāxiàn dá’àn",
        wordChips = listOf("学生:xuésheng", "发现:fāxiàn", "答案:dá’àn", "自己:zìjǐ", "善于:shànyú", "引导:yǐndǎo", "老师:Lǎoshī"),
        correctAnswer = "老师,善于,引导,学生,自己,发现,答案",
        illustrationRes = 0,
        audioToSpeak = "老师善于引导学生自己发现答案"
    ),

    Exercise(
        id = "u220_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah tayang dokumenter ini memicu diskusi luas.",
        targetHanzi = "这部 纪录片 播出 后 引发 了 广泛 讨论",
        targetPinyin = "Zhèbù jìlùpiàn bōchū hòu yǐnfā le guǎngfàn tǎolùn",
        wordChips = listOf("这部:Zhèbù", "讨论:tǎolùn", "了:le", "播出:bōchū", "后:hòu", "纪录片:jìlùpiàn", "广泛:guǎngfàn", "引发:yǐnfā"),
        correctAnswer = "这部,纪录片,播出,后,引发,了,广泛,讨论",
        audioToSpeak = "这部纪录片播出后引发了广泛讨论"
    )
)

val bab220Stage3Part2Exercises = listOf(
    Exercise(
        id = "u220_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "引发",
        targetPinyin = "yǐnfā",
        targetTranslation = "memicu / menimbulkan",
        correctAnswer = "memicu / menimbulkan",
        audioToSpeak = "引发",
        pictureOptions = listOf(
            PictureOption("u220_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u220_s3_p2_opt1_1", "memicu / menimbulkan", "", R.drawable.art_body_hair, true),
            PictureOption("u220_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u220_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u220_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "引入",
        targetPinyin = "yǐnrù",
        targetTranslation = "memperkenalkan",
        correctAnswer = "memperkenalkan",
        audioToSpeak = "引入",
        pictureOptions = listOf(
            PictureOption("u220_s3_p2_opt2_1", "memperkenalkan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u220_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u220_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u220_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u220_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "引导",
        targetPinyin = "yǐndǎo",
        targetTranslation = "membimbing / mengarahkan",
        correctAnswer = "membimbing / mengarahkan",
        audioToSpeak = "引导",
        pictureOptions = listOf(
            PictureOption("u220_s3_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u220_s3_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u220_s3_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u220_s3_p2_q3_pc1_opt2", "membimbing / mengarahkan", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u220_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u220_s3_p2_m3_1", "引导", "yǐndǎo", "membimbing / mengarahkan"),
            MatchPairItem("u220_s3_p2_m3_2", "引发", "yǐnfā", "memicu / menimbulkan"),
            MatchPairItem("u220_s3_p2_m3_3", "引入", "yǐnrù", "memperkenalkan")
        )
    ),

    Exercise(
        id = "u220_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memicu / menimbulkan",
        sentenceWithBlank = "引发 (________)",
        targetHanzi = "引发",
        targetPinyin = "yǐnfā",
        correctAnswer = "yinfa",
        keyboardKeys = listOf("y", "i", "n", "f", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "引发"
    ),

    Exercise(
        id = "u220_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperkenalkan",
        sentenceWithBlank = "引入 (________)",
        targetHanzi = "引入",
        targetPinyin = "yǐnrù",
        correctAnswer = "yinru",
        keyboardKeys = listOf("y", "i", "n", "r", "u", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "引入"
    ),

    Exercise(
        id = "u220_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 今年 引入 了 许多 先进 的 实验 设备",
        targetPinyin = "Xuéxiào jīnnián yǐnrù le xǔduō xiānjìn de shíyàn shèbèi",
        targetTranslation = "Sekolah tahun ini mendatangkan banyak alat laboratorium canggih.",
        correctAnswer = "Sekolah tahun ini mendatangkan banyak alat laboratorium canggih.",
        audioToSpeak = "学校今年引入了许多先进的实验设备",
        options = listOf(
            "Sekolah tahun ini mendatangkan banyak alat laboratorium canggih.",
            "Guru pandai membimbing murid menemukan jawaban sendiri.",
            "Setelah tayang dokumenter ini memicu diskusi luas.",
            "Di pintu masuk ada relawan mengarahkan penonton ke kursi."
        )
    ),

    Exercise(
        id = "u220_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "入口 处 有 志愿者 引导 观众 入座",
        targetPinyin = "Rùkǒu chù yǒu zhìyuànzhě yǐndǎo guānzhòng rùzuò",
        targetTranslation = "Di pintu masuk ada relawan mengarahkan penonton ke kursi.",
        correctAnswer = "Di pintu masuk ada relawan mengarahkan penonton ke kursi.",
        illustrationRes = 0,
        audioToSpeak = "入口处有志愿者引导观众入座",
        options = listOf(
            "Di pintu masuk ada relawan mengarahkan penonton ke kursi.",
            "Detektif menemukan petunjuk kunci kasus dari lokasi.",
            "Sepulang kerja ayo kita bersama-sama jalan ke toko buku dekat sini.",
            "Petunjuk ini sangat membantu memecahkan teka-teki."
        )
    ),

    Exercise(
        id = "u220_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah tahun ini mendatangkan banyak alat laboratorium canggih.",
        targetHanzi = "学校 今年 引入 了 许多 先进 的 实验 设备",
        targetPinyin = "Xuéxiào jīnnián yǐnrù le xǔduō xiānjìn de shíyàn shèbèi",
        wordChips = listOf("学校:Xuéxiào", "先进:xiānjìn", "今年:jīnnián", "许多:xǔduō", "了:le", "的:de", "设备:shèbèi", "引入:yǐnrù", "实验:shíyàn"),
        correctAnswer = "学校,今年,引入,了,许多,先进,的,实验,设备",
        illustrationRes = 0,
        audioToSpeak = "学校今年引入了许多先进的实验设备"
    ),

    Exercise(
        id = "u220_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di pintu masuk ada relawan mengarahkan penonton ke kursi.",
        targetHanzi = "入口 处 有 志愿者 引导 观众 入座",
        targetPinyin = "Rùkǒu chù yǒu zhìyuànzhě yǐndǎo guānzhòng rùzuò",
        wordChips = listOf("入口:Rùkǒu", "观众:guānzhòng", "处:chù", "志愿者:zhìyuànzhě", "入座:rùzuò", "引导:yǐndǎo", "有:yǒu"),
        correctAnswer = "入口,处,有,志愿者,引导,观众,入座",
        audioToSpeak = "入口处有志愿者引导观众入座"
    )
)
