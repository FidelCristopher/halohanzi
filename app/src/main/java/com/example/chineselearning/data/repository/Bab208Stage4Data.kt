package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab208Stage4Part1Exercises = listOf(
    Exercise(
        id = "u208_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "千万不要吃来历不明的蘑菇以免中毒",
        targetPinyin = "Qiānwàn búyào chī láilì bùmíng de mógu yǐmiǎn zhòngdú",
        targetTranslation = "Jangan makan jamur yang tidak jelas asalnya agar tidak keracunan.",
        dialogueSpeakerText = "社会应该给残疾人士更多关爱和便利",
        dialogueSpeakerPinyin = "Shèhuì yīnggāi gěi cánjí rénshì gèng duō guān’ài hé biànlì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("不明:bùmíng", "不要:búyào", "千万:Qiānwàn", "以免:yǐmiǎn", "蘑菇:mógu", "来历:láilì", "中毒:zhòngdú", "的:de", "吃:chī"),
        correctAnswer = "千万,不要,吃,来历,不明,的,蘑菇,以免,中毒",
        audioToSpeak = "千万不要吃来历不明的蘑菇以免中毒"
    ),
    Exercise(
        id = "u208_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "社会应该给残疾人士更多关爱和便利",
        targetPinyin = "Shèhuì yīnggāi gěi cánjí rénshì gèng duō guān’ài hé biànlì",
        targetTranslation = "Masyarakat harus memberi perhatian dan kemudahan lebih bagi penyandang disabilitas.",
        dialogueSpeakerText = "千万不要吃来历不明的蘑菇以免中毒",
        dialogueSpeakerPinyin = "Qiānwàn búyào chī láilì bùmíng de mógu yǐmiǎn zhòngdú",
        dialogueBlankIsFirst = false,
        wordChips = listOf("残疾:cánjí", "人士:rénshì", "多:duō", "更:gèng", "应该:yīnggāi", "关爱:guān’ài", "便利:biànlì", "和:hé", "社会:Shèhuì", "给:gěi"),
        correctAnswer = "社会,应该,给,残疾,人士,更,多,关爱,和,便利",
        audioToSpeak = "社会应该给残疾人士更多关爱和便利"
    ),
    Exercise(
        id = "u208_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "千万不要吃来历不明的蘑菇以免中毒",
        targetPinyin = "Qiānwàn búyào chī láilì bùmíng de mógu yǐmiǎn zhòngdú",
        targetTranslation = "Jangan makan jamur yang tidak jelas asalnya agar tidak keracunan.",
        sentenceWithBlank = "____ 不要 吃 来历 不明 的 蘑菇 以免 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("千万:Qiānwàn", "中毒:zhòngdú", "不明:bùmíng", "不要:búyào"),
        correctAnswer = "千万,中毒",
        audioToSpeak = "千万不要吃来历不明的蘑菇以免中毒"
    ),
    Exercise(
        id = "u208_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "社会应该给残疾人士更多关爱和便利",
        targetPinyin = "Shèhuì yīnggāi gěi cánjí rénshì gèng duō guān’ài hé biànlì",
        targetTranslation = "Masyarakat harus memberi perhatian dan kemudahan lebih bagi penyandang disabilitas.",
        sentenceWithBlank = "____ 应该 给 残疾 人士 更 多 关爱 和 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("社会:Shèhuì", "便利:biànlì", "残疾:cánjí", "人士:rénshì"),
        correctAnswer = "社会,便利",
        audioToSpeak = "社会应该给残疾人士更多关爱和便利"
    ),
    Exercise(
        id = "u208_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中毒",
        targetPinyin = "zhòngdú",
        targetTranslation = "keracunan",
        correctAnswer = "keracunan",
        audioToSpeak = "中毒",
        pictureOptions = listOf(
            PictureOption("u208_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u208_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u208_s4_p1_opt1_1", "keracunan", "", R.drawable.art_med_headache, true),
            PictureOption("u208_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u208_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "残疾",
        targetPinyin = "cánjí",
        targetTranslation = "disabilitas / cacat fisik",
        correctAnswer = "disabilitas / cacat fisik",
        audioToSpeak = "残疾",
        pictureOptions = listOf(
            PictureOption("u208_s4_p1_opt2_1", "disabilitas / cacat fisik", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u208_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u208_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u208_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u208_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缺陷",
        targetPinyin = "quēxiàn",
        targetTranslation = "cacat / kekurangan",
        correctAnswer = "cacat / kekurangan",
        audioToSpeak = "缺陷",
        pictureOptions = listOf(
            PictureOption("u208_s4_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u208_s4_p1_q3_pc1_opt4", "cacat / kekurangan", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u208_s4_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u208_s4_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u208_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u208_s4_p1_m3_1", "中毒", "zhòngdú", "keracunan"),
            MatchPairItem("u208_s4_p1_m3_2", "残疾", "cánjí", "disabilitas / cacat fisik"),
            MatchPairItem("u208_s4_p1_m3_3", "缺陷", "quēxiàn", "cacat / kekurangan")
        )
    ),

    Exercise(
        id = "u208_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keracunan",
        sentenceWithBlank = "中毒 (________)",
        targetHanzi = "中毒",
        targetPinyin = "zhòngdú",
        correctAnswer = "zhongdu",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "d", "u", "a", "e", "i", "s", "t"),
        audioToSpeak = "中毒"
    ),

    Exercise(
        id = "u208_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "disabilitas / cacat fisik",
        sentenceWithBlank = "残疾 (________)",
        targetHanzi = "残疾",
        targetPinyin = "cánjí",
        correctAnswer = "canji",
        keyboardKeys = listOf("c", "a", "n", "j", "i", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "残疾"
    ),

    Exercise(
        id = "u208_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "千万 不要 吃 来历 不明 的 蘑菇 以免 中毒",
        targetPinyin = "Qiānwàn búyào chī láilì bùmíng de mógu yǐmiǎn zhòngdú",
        targetTranslation = "Jangan makan jamur yang tidak jelas asalnya agar tidak keracunan.",
        correctAnswer = "Jangan makan jamur yang tidak jelas asalnya agar tidak keracunan.",
        audioToSpeak = "千万不要吃来历不明的蘑菇以免中毒",
        options = listOf(
            "Jangan makan jamur yang tidak jelas asalnya agar tidak keracunan.",
            "Minum obat antiradang tepat waktu peradangan cepat mereda.",
            "Lansia yang flunya berlarut harus waspada menjadi pneumonia.",
            "Saat gusi meradang kurangi makan makanan pedas."
        )
    ),

    Exercise(
        id = "u208_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "社会 应该 给 残疾 人士 更 多 关爱 和 便利",
        targetPinyin = "Shèhuì yīnggāi gěi cánjí rénshì gèng duō guān’ài hé biànlì",
        targetTranslation = "Masyarakat harus memberi perhatian dan kemudahan lebih bagi penyandang disabilitas.",
        correctAnswer = "Masyarakat harus memberi perhatian dan kemudahan lebih bagi penyandang disabilitas.",
        illustrationRes = 0,
        audioToSpeak = "社会应该给残疾人士更多关爱和便利",
        options = listOf(
            "Masyarakat harus memberi perhatian dan kemudahan lebih bagi penyandang disabilitas.",
            "Makanan kedaluwarsa dan basi mudah menyebabkan keracunan makanan.",
            "Kakak akhir pekan ke salon mewarnai rambut jadi cokelat.",
            "Menilai seseorang tidak boleh hanya melihat penampilan luar."
        )
    ),

    Exercise(
        id = "u208_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan makan jamur yang tidak jelas asalnya agar tidak keracunan.",
        targetHanzi = "千万 不要 吃 来历 不明 的 蘑菇 以免 中毒",
        targetPinyin = "Qiānwàn búyào chī láilì bùmíng de mógu yǐmiǎn zhòngdú",
        wordChips = listOf("不明:bùmíng", "不要:búyào", "千万:Qiānwàn", "以免:yǐmiǎn", "蘑菇:mógu", "来历:láilì", "中毒:zhòngdú", "的:de", "吃:chī"),
        correctAnswer = "千万,不要,吃,来历,不明,的,蘑菇,以免,中毒",
        illustrationRes = 0,
        audioToSpeak = "千万不要吃来历不明的蘑菇以免中毒"
    ),

    Exercise(
        id = "u208_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masyarakat harus memberi perhatian dan kemudahan lebih bagi penyandang disabilitas.",
        targetHanzi = "社会 应该 给 残疾 人士 更 多 关爱 和 便利",
        targetPinyin = "Shèhuì yīnggāi gěi cánjí rénshì gèng duō guān’ài hé biànlì",
        wordChips = listOf("残疾:cánjí", "人士:rénshì", "多:duō", "更:gèng", "应该:yīnggāi", "关爱:guān’ài", "便利:biànlì", "和:hé", "社会:Shèhuì", "给:gěi"),
        correctAnswer = "社会,应该,给,残疾,人士,更,多,关爱,和,便利",
        audioToSpeak = "社会应该给残疾人士更多关爱和便利"
    )
)

val bab208Stage4Part2Exercises = listOf(
    Exercise(
        id = "u208_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "残疾",
        targetPinyin = "cánjí",
        targetTranslation = "disabilitas / cacat fisik",
        correctAnswer = "disabilitas / cacat fisik",
        audioToSpeak = "残疾",
        pictureOptions = listOf(
            PictureOption("u208_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u208_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u208_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u208_s4_p2_opt1_1", "disabilitas / cacat fisik", "", R.drawable.art_med_bed_rest, true)
        )
    ),

    Exercise(
        id = "u208_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缺陷",
        targetPinyin = "quēxiàn",
        targetTranslation = "cacat / kekurangan",
        correctAnswer = "cacat / kekurangan",
        audioToSpeak = "缺陷",
        pictureOptions = listOf(
            PictureOption("u208_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u208_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u208_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u208_s4_p2_opt2_1", "cacat / kekurangan", "", R.drawable.art_digi_music_sing, true)
        )
    ),

    Exercise(
        id = "u208_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中毒",
        targetPinyin = "zhòngdú",
        targetTranslation = "keracunan",
        correctAnswer = "keracunan",
        audioToSpeak = "中毒",
        pictureOptions = listOf(
            PictureOption("u208_s4_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u208_s4_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u208_s4_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u208_s4_p2_q3_pc1_opt4", "keracunan", "", R.drawable.art_med_headache, true)
        )
    ),
    Exercise(
        id = "u208_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u208_s4_p2_m3_1", "中毒", "zhòngdú", "keracunan"),
            MatchPairItem("u208_s4_p2_m3_2", "残疾", "cánjí", "disabilitas / cacat fisik"),
            MatchPairItem("u208_s4_p2_m3_3", "缺陷", "quēxiàn", "cacat / kekurangan")
        )
    ),

    Exercise(
        id = "u208_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "disabilitas / cacat fisik",
        sentenceWithBlank = "残疾 (________)",
        targetHanzi = "残疾",
        targetPinyin = "cánjí",
        correctAnswer = "canji",
        keyboardKeys = listOf("c", "a", "n", "j", "i", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "残疾"
    ),

    Exercise(
        id = "u208_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cacat / kekurangan",
        sentenceWithBlank = "缺陷 (________)",
        targetHanzi = "缺陷",
        targetPinyin = "quēxiàn",
        correctAnswer = "quexian",
        keyboardKeys = listOf("q", "u", "e", "x", "i", "a", "n", "o", "g", "h", "s", "t"),
        audioToSpeak = "缺陷"
    ),

    Exercise(
        id = "u208_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "任何 制度 都 需要 在 实践 中 弥补 缺陷",
        targetPinyin = "Rènhé zhìdù dōu xūyào zài shíjiàn zhōng míbǔ quēxiàn",
        targetTranslation = "Sistem apa pun perlu memperbaiki kekurangannya dalam praktik.",
        correctAnswer = "Sistem apa pun perlu memperbaiki kekurangannya dalam praktik.",
        audioToSpeak = "任何制度都需要在实践中弥补缺陷",
        options = listOf(
            "Sistem apa pun perlu memperbaiki kekurangannya dalam praktik.",
            "Lansia yang flunya berlarut harus waspada menjadi pneumonia.",
            "Saat gusi meradang kurangi makan makanan pedas.",
            "Jangan makan jamur yang tidak jelas asalnya agar tidak keracunan."
        )
    ),

    Exercise(
        id = "u208_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "过期 变质 的 食物 容易 引起 食物 中毒",
        targetPinyin = "Guòqī biànzhì de shíwù róngyì yǐnqǐ shíwù zhòngdú",
        targetTranslation = "Makanan kedaluwarsa dan basi mudah menyebabkan keracunan makanan.",
        correctAnswer = "Makanan kedaluwarsa dan basi mudah menyebabkan keracunan makanan.",
        illustrationRes = 0,
        audioToSpeak = "过期变质的食物容易引起食物中毒",
        options = listOf(
            "Makanan kedaluwarsa dan basi mudah menyebabkan keracunan makanan.",
            "Kakak akhir pekan ke salon mewarnai rambut jadi cokelat.",
            "Menilai seseorang tidak boleh hanya melihat penampilan luar.",
            "Musim panas yang terik makan sepotong semangka dingin sungguh segar."
        )
    ),

    Exercise(
        id = "u208_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sistem apa pun perlu memperbaiki kekurangannya dalam praktik.",
        targetHanzi = "任何 制度 都 需要 在 实践 中 弥补 缺陷",
        targetPinyin = "Rènhé zhìdù dōu xūyào zài shíjiàn zhōng míbǔ quēxiàn",
        wordChips = listOf("弥补:míbǔ", "中:zhōng", "需要:xūyào", "在:zài", "任何:Rènhé", "都:dōu", "制度:zhìdù", "实践:shíjiàn", "缺陷:quēxiàn"),
        correctAnswer = "任何,制度,都,需要,在,实践,中,弥补,缺陷",
        illustrationRes = 0,
        audioToSpeak = "任何制度都需要在实践中弥补缺陷"
    ),

    Exercise(
        id = "u208_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Makanan kedaluwarsa dan basi mudah menyebabkan keracunan makanan.",
        targetHanzi = "过期 变质 的 食物 容易 引起 食物 中毒",
        targetPinyin = "Guòqī biànzhì de shíwù róngyì yǐnqǐ shíwù zhòngdú",
        wordChips = listOf("容易:róngyì", "的:de", "食物:shíwù", "引起:yǐnqǐ", "过期:Guòqī", "变质:biànzhì", "食物:shíwù", "中毒:zhòngdú"),
        correctAnswer = "过期,变质,的,食物,容易,引起,食物,中毒",
        audioToSpeak = "过期变质的食物容易引起食物中毒"
    )
)
