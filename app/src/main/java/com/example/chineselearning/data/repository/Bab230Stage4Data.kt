package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab230Stage4Part1Exercises = listOf(
    Exercise(
        id = "u230_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "杂交水稻技术为全球粮食安全做出了贡献",
        targetPinyin = "Zájiāo shuǐdào jìshù wèi quánqiú liángshi ānquán zuòchū le gòngxiàn",
        targetTranslation = "Teknologi padi hibrida berkontribusi bagi ketahanan pangan dunia.",
        dialogueSpeakerText = "微风吹过平静的水面泛起了层层波纹",
        dialogueSpeakerPinyin = "Wēifēng chuī guò píngjìng de shuǐmiàn fànqǐ le céngcéng bōwén",
        dialogueBlankIsFirst = true,
        wordChips = listOf("安全:ānquán", "为:wèi", "全球:quánqiú", "贡献:gòngxiàn", "技术:jìshù", "做出:zuòchū", "杂交:Zájiāo", "粮食:liángshi", "了:le", "水稻:shuǐdào"),
        correctAnswer = "杂交,水稻,技术,为,全球,粮食,安全,做出,了,贡献",
        audioToSpeak = "杂交水稻技术为全球粮食安全做出了贡献"
    ),
    Exercise(
        id = "u230_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "微风吹过平静的水面泛起了层层波纹",
        targetPinyin = "Wēifēng chuī guò píngjìng de shuǐmiàn fànqǐ le céngcéng bōwén",
        targetTranslation = "Angin sepoi bertiup, permukaan air tenang beriak-riak.",
        dialogueSpeakerText = "杂交水稻技术为全球粮食安全做出了贡献",
        dialogueSpeakerPinyin = "Zájiāo shuǐdào jìshù wèi quánqiú liángshi ānquán zuòchū le gòngxiàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("水面:shuǐmiàn", "过:guò", "吹:chuī", "微风:Wēifēng", "的:de", "层层:céngcéng", "泛起:fànqǐ", "了:le", "平静:píngjìng", "波纹:bōwén"),
        correctAnswer = "微风,吹,过,平静,的,水面,泛起,了,层层,波纹",
        audioToSpeak = "微风吹过平静的水面泛起了层层波纹"
    ),
    Exercise(
        id = "u230_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "杂交水稻技术为全球粮食安全做出了贡献",
        targetPinyin = "Zájiāo shuǐdào jìshù wèi quánqiú liángshi ānquán zuòchū le gòngxiàn",
        targetTranslation = "Teknologi padi hibrida berkontribusi bagi ketahanan pangan dunia.",
        sentenceWithBlank = "____ 水稻 技术 为 全球 粮食 安全 做出 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("杂交:Zájiāo", "贡献:gòngxiàn", "安全:ānquán", "为:wèi"),
        correctAnswer = "杂交,贡献",
        audioToSpeak = "杂交水稻技术为全球粮食安全做出了贡献"
    ),
    Exercise(
        id = "u230_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "微风吹过平静的水面泛起了层层波纹",
        targetPinyin = "Wēifēng chuī guò píngjìng de shuǐmiàn fànqǐ le céngcéng bōwén",
        targetTranslation = "Angin sepoi bertiup, permukaan air tenang beriak-riak.",
        sentenceWithBlank = "____ 吹 过 平静 的 水面 泛起 了 层层 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("微风:Wēifēng", "波纹:bōwén", "水面:shuǐmiàn", "过:guò"),
        correctAnswer = "微风,波纹",
        audioToSpeak = "微风吹过平静的水面泛起了层层波纹"
    ),
    Exercise(
        id = "u230_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "水稻",
        targetPinyin = "shuǐdào",
        targetTranslation = "tanaman padi",
        correctAnswer = "tanaman padi",
        audioToSpeak = "水稻",
        pictureOptions = listOf(
            PictureOption("u230_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u230_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u230_s4_p1_opt1_1", "tanaman padi", "", R.drawable.art_nature_flower, true),
            PictureOption("u230_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u230_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "水面",
        targetPinyin = "shuǐmiàn",
        targetTranslation = "permukaan air",
        correctAnswer = "permukaan air",
        audioToSpeak = "水面",
        pictureOptions = listOf(
            PictureOption("u230_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u230_s4_p1_opt2_1", "permukaan air", "", R.drawable.art_food_water, true),
            PictureOption("u230_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u230_s4_p1_opt2_3", "air", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u230_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "污水",
        targetPinyin = "wūshuǐ",
        targetTranslation = "air limbah",
        correctAnswer = "air limbah",
        audioToSpeak = "污水",
        pictureOptions = listOf(
            PictureOption("u230_s4_p1_q3_pc1_opt2", "air limbah", "", R.drawable.art_food_water, true),
            PictureOption("u230_s4_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u230_s4_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u230_s4_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u230_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u230_s4_p1_m3_1", "水稻", "shuǐdào", "tanaman padi"),
            MatchPairItem("u230_s4_p1_m3_2", "水面", "shuǐmiàn", "permukaan air"),
            MatchPairItem("u230_s4_p1_m3_3", "污水", "wūshuǐ", "air limbah")
        )
    ),

    Exercise(
        id = "u230_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tanaman padi",
        sentenceWithBlank = "水稻 (________)",
        targetHanzi = "水稻",
        targetPinyin = "shuǐdào",
        correctAnswer = "shuidao",
        keyboardKeys = listOf("s", "h", "u", "i", "d", "a", "o", "e", "n", "g", "t", "l"),
        audioToSpeak = "水稻"
    ),

    Exercise(
        id = "u230_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "permukaan air",
        sentenceWithBlank = "水面 (________)",
        targetHanzi = "水面",
        targetPinyin = "shuǐmiàn",
        correctAnswer = "shuimian",
        keyboardKeys = listOf("s", "h", "u", "i", "m", "a", "n", "e", "o", "g", "t", "l"),
        audioToSpeak = "水面"
    ),

    Exercise(
        id = "u230_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "杂交 水稻 技术 为 全球 粮食 安全 做出 了 贡献",
        targetPinyin = "Zájiāo shuǐdào jìshù wèi quánqiú liángshi ānquán zuòchū le gòngxiàn",
        targetTranslation = "Teknologi padi hibrida berkontribusi bagi ketahanan pangan dunia.",
        correctAnswer = "Teknologi padi hibrida berkontribusi bagi ketahanan pangan dunia.",
        audioToSpeak = "杂交水稻技术为全球粮食安全做出了贡献",
        options = listOf(
            "Teknologi padi hibrida berkontribusi bagi ketahanan pangan dunia.",
            "Di kedua sisi jalan komersial ini penuh toko kecil khas.",
            "Rasa hotpot Sichuan di restoran ini sangat autentik.",
            "Bahasa Mandarinnya sangat fasih autentik seperti penutur asli."
        )
    ),

    Exercise(
        id = "u230_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "微风 吹 过 平静 的 水面 泛起 了 层层 波纹",
        targetPinyin = "Wēifēng chuī guò píngjìng de shuǐmiàn fànqǐ le céngcéng bōwén",
        targetTranslation = "Angin sepoi bertiup, permukaan air tenang beriak-riak.",
        correctAnswer = "Angin sepoi bertiup, permukaan air tenang beriak-riak.",
        illustrationRes = 0,
        audioToSpeak = "微风吹过平静的水面泛起了层层波纹",
        options = listOf(
            "Angin sepoi bertiup, permukaan air tenang beriak-riak.",
            "Musim gugur padi yang bernas menyambut musim panen.",
            "Pekerjaan baru ini bukan hanya gajinya bagus tapi prospeknya juga luas.",
            "Dia suka parfum beraroma bunga yang lembut."
        )
    ),

    Exercise(
        id = "u230_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teknologi padi hibrida berkontribusi bagi ketahanan pangan dunia.",
        targetHanzi = "杂交 水稻 技术 为 全球 粮食 安全 做出 了 贡献",
        targetPinyin = "Zájiāo shuǐdào jìshù wèi quánqiú liángshi ānquán zuòchū le gòngxiàn",
        wordChips = listOf("安全:ānquán", "为:wèi", "全球:quánqiú", "贡献:gòngxiàn", "技术:jìshù", "做出:zuòchū", "杂交:Zájiāo", "粮食:liángshi", "了:le", "水稻:shuǐdào"),
        correctAnswer = "杂交,水稻,技术,为,全球,粮食,安全,做出,了,贡献",
        illustrationRes = 0,
        audioToSpeak = "杂交水稻技术为全球粮食安全做出了贡献"
    ),

    Exercise(
        id = "u230_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Angin sepoi bertiup, permukaan air tenang beriak-riak.",
        targetHanzi = "微风 吹 过 平静 的 水面 泛起 了 层层 波纹",
        targetPinyin = "Wēifēng chuī guò píngjìng de shuǐmiàn fànqǐ le céngcéng bōwén",
        wordChips = listOf("水面:shuǐmiàn", "过:guò", "吹:chuī", "微风:Wēifēng", "的:de", "层层:céngcéng", "泛起:fànqǐ", "了:le", "平静:píngjìng", "波纹:bōwén"),
        correctAnswer = "微风,吹,过,平静,的,水面,泛起,了,层层,波纹",
        audioToSpeak = "微风吹过平静的水面泛起了层层波纹"
    )
)

val bab230Stage4Part2Exercises = listOf(
    Exercise(
        id = "u230_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "水面",
        targetPinyin = "shuǐmiàn",
        targetTranslation = "permukaan air",
        correctAnswer = "permukaan air",
        audioToSpeak = "水面",
        pictureOptions = listOf(
            PictureOption("u230_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u230_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u230_s4_p2_opt1_1", "permukaan air", "", R.drawable.art_food_water, true),
            PictureOption("u230_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u230_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "污水",
        targetPinyin = "wūshuǐ",
        targetTranslation = "air limbah",
        correctAnswer = "air limbah",
        audioToSpeak = "污水",
        pictureOptions = listOf(
            PictureOption("u230_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u230_s4_p2_opt2_1", "air limbah", "", R.drawable.art_food_water, true),
            PictureOption("u230_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u230_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u230_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "水稻",
        targetPinyin = "shuǐdào",
        targetTranslation = "tanaman padi",
        correctAnswer = "tanaman padi",
        audioToSpeak = "水稻",
        pictureOptions = listOf(
            PictureOption("u230_s4_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u230_s4_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u230_s4_p2_q3_pc1_opt4", "tanaman padi", "", R.drawable.art_nature_flower, true),
            PictureOption("u230_s4_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u230_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u230_s4_p2_m3_1", "水稻", "shuǐdào", "tanaman padi"),
            MatchPairItem("u230_s4_p2_m3_2", "水面", "shuǐmiàn", "permukaan air"),
            MatchPairItem("u230_s4_p2_m3_3", "污水", "wūshuǐ", "air limbah")
        )
    ),

    Exercise(
        id = "u230_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "permukaan air",
        sentenceWithBlank = "水面 (________)",
        targetHanzi = "水面",
        targetPinyin = "shuǐmiàn",
        correctAnswer = "shuimian",
        keyboardKeys = listOf("s", "h", "u", "i", "m", "a", "n", "e", "o", "g", "t", "l"),
        audioToSpeak = "水面"
    ),

    Exercise(
        id = "u230_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "air limbah",
        sentenceWithBlank = "污水 (________)",
        targetHanzi = "污水",
        targetPinyin = "wūshuǐ",
        correctAnswer = "wushui",
        keyboardKeys = listOf("w", "u", "s", "h", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "污水"
    ),

    Exercise(
        id = "u230_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "城市 污水 必须 经过 净化 处理 才 能 排放",
        targetPinyin = "Chéngshì wūshuǐ bìxū jīngguò jìnghuà chǔlǐ cái néng páifàng",
        targetTranslation = "Air limbah kota wajib melalui proses pemurnian sebelum dibuang.",
        correctAnswer = "Air limbah kota wajib melalui proses pemurnian sebelum dibuang.",
        audioToSpeak = "城市污水必须经过净化处理才能排放",
        options = listOf(
            "Air limbah kota wajib melalui proses pemurnian sebelum dibuang.",
            "Rasa hotpot Sichuan di restoran ini sangat autentik.",
            "Bahasa Mandarinnya sangat fasih autentik seperti penutur asli.",
            "Teknologi padi hibrida berkontribusi bagi ketahanan pangan dunia."
        )
    ),

    Exercise(
        id = "u230_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "秋天 沉甸甸 的 水稻 迎来 了 丰收 季节",
        targetPinyin = "Qiūtiān chéndiàndiàn de shuǐdào yínglái le fēngshōu jìjié",
        targetTranslation = "Musim gugur padi yang bernas menyambut musim panen.",
        correctAnswer = "Musim gugur padi yang bernas menyambut musim panen.",
        illustrationRes = 0,
        audioToSpeak = "秋天沉甸甸的水稻迎来了丰收季节",
        options = listOf(
            "Musim gugur padi yang bernas menyambut musim panen.",
            "Pekerjaan baru ini bukan hanya gajinya bagus tapi prospeknya juga luas.",
            "Dia suka parfum beraroma bunga yang lembut.",
            "Anak kecil menempel kertas warna di buku gambar dengan lem."
        )
    ),

    Exercise(
        id = "u230_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Air limbah kota wajib melalui proses pemurnian sebelum dibuang.",
        targetHanzi = "城市 污水 必须 经过 净化 处理 才 能 排放",
        targetPinyin = "Chéngshì wūshuǐ bìxū jīngguò jìnghuà chǔlǐ cái néng páifàng",
        wordChips = listOf("排放:páifàng", "城市:Chéngshì", "必须:bìxū", "才:cái", "能:néng", "污水:wūshuǐ", "处理:chǔlǐ", "净化:jìnghuà", "经过:jīngguò"),
        correctAnswer = "城市,污水,必须,经过,净化,处理,才,能,排放",
        illustrationRes = 0,
        audioToSpeak = "城市污水必须经过净化处理才能排放"
    ),

    Exercise(
        id = "u230_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim gugur padi yang bernas menyambut musim panen.",
        targetHanzi = "秋天 沉甸甸 的 水稻 迎来 了 丰收 季节",
        targetPinyin = "Qiūtiān chéndiàndiàn de shuǐdào yínglái le fēngshōu jìjié",
        wordChips = listOf("了:le", "迎来:yínglái", "沉甸甸:chéndiàndiàn", "丰收:fēngshōu", "季节:jìjié", "秋天:Qiūtiān", "的:de", "水稻:shuǐdào"),
        correctAnswer = "秋天,沉甸甸,的,水稻,迎来,了,丰收,季节",
        audioToSpeak = "秋天沉甸甸的水稻迎来了丰收季节"
    )
)
