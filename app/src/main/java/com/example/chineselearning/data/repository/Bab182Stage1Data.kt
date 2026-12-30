package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab182Stage1Part1Exercises = listOf(
    Exercise(
        id = "u182_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "喝茶或是咖啡？",
        targetPinyin = "Hē chá huòshì kāfēi?",
        targetTranslation = "Minum teh atau kopi?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("或是:huòshì", "咖啡？:kāfēi?", "喝:Hē", "茶:chá"),
        correctAnswer = "喝,茶,或是,咖啡？",
        audioToSpeak = "喝茶或是咖啡？"
    ),
    Exercise(
        id = "u182_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师及同学都来。",
        targetPinyin = "Lǎoshī jí tóngxué dōu lái.",
        targetTranslation = "Guru serta teman sekelas semuanya datang.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("都:dōu", "来。:lái.", "同学:tóngxué", "老师:Lǎoshī", "及:jí"),
        correctAnswer = "老师,及,同学,都,来。",
        audioToSpeak = "老师及同学都来。"
    ),
    Exercise(
        id = "u182_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "喝茶或是咖啡？",
        targetPinyin = "Hē chá huòshì kāfēi?",
        targetTranslation = "Minum teh atau kopi?",
        sentenceWithBlank = "____ 茶 或是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("喝:Hē", "咖啡？:kāfēi?", "或是:huòshì", "茶:chá"),
        correctAnswer = "喝,咖啡？",
        audioToSpeak = "喝茶或是咖啡？"
    ),
    Exercise(
        id = "u182_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师及同学都来。",
        targetPinyin = "Lǎoshī jí tóngxué dōu lái.",
        targetTranslation = "Guru serta teman sekelas semuanya datang.",
        sentenceWithBlank = "____ 及 同学 都 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "来。:lái.", "都:dōu", "同学:tóngxué"),
        correctAnswer = "老师,来。",
        audioToSpeak = "老师及同学都来。"
    ),
    Exercise(
        id = "u182_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "及",
        targetPinyin = "jí",
        targetTranslation = "dan, serta",
        correctAnswer = "dan, serta",
        audioToSpeak = "及",
        pictureOptions = listOf(
            PictureOption("u182_s1_p1_opt1_1", "dan, serta", "", R.drawable.art_eval_trophy, true),
            PictureOption("u182_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u182_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u182_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u182_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以及",
        targetPinyin = "yǐjí",
        targetTranslation = "serta, dan",
        correctAnswer = "serta, dan",
        audioToSpeak = "以及",
        pictureOptions = listOf(
            PictureOption("u182_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u182_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u182_s1_p1_opt2_1", "serta, dan", "", R.drawable.art_etq_bow, true),
            PictureOption("u182_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u182_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "或是",
        targetPinyin = "huòshì",
        targetTranslation = "atau",
        correctAnswer = "atau",
        audioToSpeak = "或是",
        pictureOptions = listOf(
            PictureOption("u182_s1_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u182_s1_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u182_s1_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u182_s1_p1_q3_pc1_opt3", "atau", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u182_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s1_p1_m3_1", "及", "jí", "dan, serta"),
            MatchPairItem("u182_s1_p1_m3_2", "以及", "yǐjí", "serta, dan"),
            MatchPairItem("u182_s1_p1_m3_3", "或是", "huòshì", "atau")
        )
    ),

    Exercise(
        id = "u182_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dan, serta",
        sentenceWithBlank = "及 (________)",
        targetHanzi = "及",
        targetPinyin = "jí",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "及"
    ),

    Exercise(
        id = "u182_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "serta, dan",
        sentenceWithBlank = "以及 (________)",
        targetHanzi = "以及",
        targetPinyin = "yǐjí",
        correctAnswer = "yiji",
        keyboardKeys = listOf("y", "i", "j", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "以及"
    ),

    Exercise(
        id = "u182_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "喝 茶 或是 咖啡？",
        targetPinyin = "Hē chá huòshì kāfēi?",
        targetTranslation = "Minum teh atau kopi?",
        correctAnswer = "Minum teh atau kopi?",
        audioToSpeak = "喝茶或是咖啡？",
        options = listOf(
            "Minum teh atau kopi?",
            "Kami adalah teman sekelas.",
            "Turun hujan sehingga jalan sangat licin.",
            "Banyak berlatih sehingga meningkatkan kemampuan bahasa Mandarin."
        )
    ),

    Exercise(
        id = "u182_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 及 同学 都 来。",
        targetPinyin = "Lǎoshī jí tóngxué dōu lái.",
        targetTranslation = "Guru serta teman sekelas semuanya datang.",
        correctAnswer = "Guru serta teman sekelas semuanya datang.",
        illustrationRes = 0,
        audioToSpeak = "老师及同学都来。",
        options = listOf(
            "Guru serta teman sekelas semuanya datang.",
            "Banyak berlatih sehingga meningkatkan kemampuan bahasa Mandarin.",
            "Ia sangat sibuk sehingga tidak pergi.",
            "Cepat jalan, kalau tidak nanti terlambat."
        )
    ),

    Exercise(
        id = "u182_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Minum teh atau kopi?",
        targetHanzi = "喝 茶 或是 咖啡？",
        targetPinyin = "Hē chá huòshì kāfēi?",
        wordChips = listOf("或是:huòshì", "咖啡？:kāfēi?", "喝:Hē", "茶:chá"),
        correctAnswer = "喝,茶,或是,咖啡？",
        illustrationRes = 0,
        audioToSpeak = "喝茶或是咖啡？"
    ),

    Exercise(
        id = "u182_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru serta teman sekelas semuanya datang.",
        targetHanzi = "老师 及 同学 都 来。",
        targetPinyin = "Lǎoshī jí tóngxué dōu lái.",
        wordChips = listOf("都:dōu", "来。:lái.", "同学:tóngxué", "老师:Lǎoshī", "及:jí"),
        correctAnswer = "老师,及,同学,都,来。",
        audioToSpeak = "老师及同学都来。"
    )
)

val bab182Stage1Part2Exercises = listOf(
    Exercise(
        id = "u182_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以及",
        targetPinyin = "yǐjí",
        targetTranslation = "serta, dan",
        correctAnswer = "serta, dan",
        audioToSpeak = "以及",
        pictureOptions = listOf(
            PictureOption("u182_s1_p2_opt1_1", "serta, dan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u182_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u182_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u182_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u182_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "或是",
        targetPinyin = "huòshì",
        targetTranslation = "atau",
        correctAnswer = "atau",
        audioToSpeak = "或是",
        pictureOptions = listOf(
            PictureOption("u182_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u182_s1_p2_opt2_1", "atau", "", R.drawable.art_gram_future, true),
            PictureOption("u182_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u182_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u182_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "及",
        targetPinyin = "jí",
        targetTranslation = "dan, serta",
        correctAnswer = "dan, serta",
        audioToSpeak = "及",
        pictureOptions = listOf(
            PictureOption("u182_s1_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u182_s1_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u182_s1_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u182_s1_p2_q3_pc1_opt2", "dan, serta", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u182_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s1_p2_m3_1", "及", "jí", "dan, serta"),
            MatchPairItem("u182_s1_p2_m3_2", "以及", "yǐjí", "serta, dan"),
            MatchPairItem("u182_s1_p2_m3_3", "或是", "huòshì", "atau")
        )
    ),

    Exercise(
        id = "u182_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "serta, dan",
        sentenceWithBlank = "以及 (________)",
        targetHanzi = "以及",
        targetPinyin = "yǐjí",
        correctAnswer = "yiji",
        keyboardKeys = listOf("y", "i", "j", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "以及"
    ),

    Exercise(
        id = "u182_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "atau",
        sentenceWithBlank = "或是 (________)",
        targetHanzi = "或是",
        targetPinyin = "huòshì",
        correctAnswer = "huoshi",
        keyboardKeys = listOf("h", "u", "o", "s", "i", "a", "e", "n", "g", "t", "l", "m"),
        audioToSpeak = "或是"
    ),

    Exercise(
        id = "u182_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 唱歌 以及 跳舞。",
        targetPinyin = "Wǒ xǐhuan chànggē yǐjí tiàowǔ.",
        targetTranslation = "Saya suka menyanyi serta menari.",
        correctAnswer = "Saya suka menyanyi serta menari.",
        audioToSpeak = "我喜欢唱歌以及跳舞。",
        options = listOf(
            "Saya suka menyanyi serta menari.",
            "Turun hujan sehingga jalan sangat licin.",
            "Banyak berlatih sehingga meningkatkan kemampuan bahasa Mandarin.",
            "Ia sangat sibuk sehingga tidak pergi."
        )
    ),

    Exercise(
        id = "u182_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 去 公园 或是 看电影？",
        targetPinyin = "Zhōumò qù gōngyuán huòshì kàndiànyǐng?",
        targetTranslation = "Akhir pekan pergi ke taman atau menonton film?",
        correctAnswer = "Akhir pekan pergi ke taman atau menonton film?",
        illustrationRes = 0,
        audioToSpeak = "周末去公园或是看电影？",
        options = listOf(
            "Akhir pekan pergi ke taman atau menonton film?",
            "Ia sangat sibuk sehingga tidak pergi.",
            "Cepat jalan, kalau tidak nanti terlambat.",
            "Bagaimana kalau kita pergi besok?"
        )
    ),

    Exercise(
        id = "u182_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka menyanyi serta menari.",
        targetHanzi = "我 喜欢 唱歌 以及 跳舞。",
        targetPinyin = "Wǒ xǐhuan chànggē yǐjí tiàowǔ.",
        wordChips = listOf("喜欢:xǐhuan", "唱歌:chànggē", "跳舞。:tiàowǔ.", "我:Wǒ", "以及:yǐjí"),
        correctAnswer = "我,喜欢,唱歌,以及,跳舞。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢唱歌以及跳舞。"
    ),

    Exercise(
        id = "u182_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan pergi ke taman atau menonton film?",
        targetHanzi = "周末 去 公园 或是 看电影？",
        targetPinyin = "Zhōumò qù gōngyuán huòshì kàndiànyǐng?",
        wordChips = listOf("公园:gōngyuán", "去:qù", "周末:Zhōumò", "看电影？:kàndiànyǐng?", "或是:huòshì"),
        correctAnswer = "周末,去,公园,或是,看电影？",
        audioToSpeak = "周末去公园或是看电影？"
    )
)
