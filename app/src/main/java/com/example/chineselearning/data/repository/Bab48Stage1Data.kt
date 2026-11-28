package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab48Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (动物 -> satwa / hewan)
    Exercise(
        id = "u48_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物",
        targetPinyin = "dòngwù",
        targetTranslation = "satwa",
        correctAnswer = "satwa",
        audioToSpeak = "动物",
        pictureOptions = listOf(
            PictureOption("u48_s1_p1_opt1", "satwa", "", R.drawable.ic_nature_bird_singing, true),
            PictureOption("u48_s1_p1_opt2", "bunga", "", R.drawable.ic_nature_flower_bloom, false),
            PictureOption("u48_s1_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u48_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Melindungi satwa liar adalah tanggung jawab bersama.)
    Exercise(
        id = "u48_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melindungi satwa liar adalah tanggung jawab kita semua.",
        targetHanzi = "保护 野生 动物 是 大家 的 责任 。",
        targetPinyin = "Bǎohù yěshēng dòngwù shì dàjiā de zérèn .",
        wordChips = listOf("保护:Bǎohù", "野生:yěshēng", "动物:dòngwù", "是:shì", "大家:dàjiā", "的:de", "责任:zérèn", "。:."),
        correctAnswer = "保护,野生,动物,是,大家,的,责任,。",
        audioToSpeak = "保护野生动物及其栖息环境是全人类共同的重大责任。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Satwa & Kebun Binatang)
    Exercise(
        id = "u48_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s1_p1_m1", "动物", "dòngwù", "satwa / hewan"),
            MatchPairItem("u48_s1_p1_m2", "动物园", "dòngwùyuán", "kebun binatang"),
            MatchPairItem("u48_s1_p1_m3", "保护", "bǎohù", "melindungi"),
            MatchPairItem("u48_s1_p1_m4", "野生", "yěshēng", "satwa liar")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (satwa -> dòngwù)
    Exercise(
        id = "u48_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satwa / hewan",
        sentenceWithBlank = "动物 (________)",
        targetHanzi = "动物",
        targetPinyin = "dòngwù",
        correctAnswer = "dongwu",
        keyboardKeys = listOf("d", "o", "n", "g", "w", "u", "a", "e", "i", "b", "h", "j"),
        audioToSpeak = "动物"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u48_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan ayah mengajak saya ke kebun binatang.",
        targetHanzi = "周末 爸爸 带 我 去 动物园 玩耍 。",
        targetPinyin = "Zhōumò bàba dài wǒ qù dòngwùyuán wánshuǎ .",
        wordChips = listOf("周末:Zhōumò", "爸爸:bàba", "带:dài", "我:wǒ", "去:qù", "动物园:dòngwùyuán", "玩耍:wánshuǎ", "。:."),
        correctAnswer = "周末,爸爸,带,我,去,动物园,玩耍,。",
        illustrationRes = 0,
        audioToSpeak = "周末爸爸带小明去北京动物园看孔雀和长颈鹿。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u48_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "动物园 里 有 许多 珍稀 的 动物 。",
        targetPinyin = "Dòngwùyuán lǐ yǒu xǔduō zhēnxī de dòngwù .",
        targetTranslation = "Di dalam kebun binatang ada banyak satwa langka.",
        correctAnswer = "Dòngwùyuán lǐ yǒu xǔduō zhēnxī de dòngwù .\n动物园 里 有 许多 珍稀 的 动物 。",
        options = listOf(
            "Dòngwùyuán lǐ yǒu xǔduō zhēnxī de dòngwù .\n动物园 里 有 许多 珍稀 的 动物 。",
            "Sēnlín lǐ yǒu gèzhǒng huópo de niǎolèi .\n森林 里 有 各种 活泼 的 鸟类 。",
            "Hǎiyáng zhōng yǒu fēngfù qímiào de shēngwù .\n海洋 中 有 丰富 奇妙 的 生物 。"
        ),
        audioToSpeak = "动物园里有许多珍稀的动物。"
    ),

    // 7. Soal 7: Pilihan Gambar (动物园 -> kebun binatang)
    Exercise(
        id = "u48_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物园",
        targetPinyin = "dòngwùyuán",
        targetTranslation = "kebun binatang",
        correctAnswer = "kebun binatang",
        audioToSpeak = "动物园",
        pictureOptions = listOf(
            PictureOption("u48_s1_p1_opt7_1", "kebun binatang", "", R.drawable.img_shifu_kungfu_panda, true),
            PictureOption("u48_s1_p1_opt7_2", "bunga", "", R.drawable.ic_nature_flower_bloom, false),
            PictureOption("u48_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u48_s1_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (kebun binatang -> dòngwùyuán)
    Exercise(
        id = "u48_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebun binatang",
        sentenceWithBlank = "动物园 (________)",
        targetHanzi = "动物园",
        targetPinyin = "dòngwùyuán",
        correctAnswer = "dongwuyuan",
        keyboardKeys = listOf("d", "o", "n", "g", "w", "u", "y", "a", "e", "i", "b", "h"),
        audioToSpeak = "动物园"
    ),

    // 9. Soal 9: Susun Kalimat (Anak-anak suka mengamati perilaku satwa.)
    Exercise(
        id = "u48_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak-anak suka mengamati aneka kebiasaan hidup satwa.",
        targetHanzi = "孩子们 喜欢 观察 各种 动物 生活 习性 。",
        targetPinyin = "Háizimen xǐhuan guānchá gèzhǒng dòngwù shēnghuó xíxìng .",
        wordChips = listOf("孩子们:Háizimen", "喜欢:xǐhuan", "观察:guānchá", "各种:gèzhǒng", "动物:dòngwù", "生活:shēnghuó", "习性:xíxìng", "。:."),
        correctAnswer = "孩子们,喜欢,观察,各种,动物,生活,习性,。",
        audioToSpeak = "孩子们喜欢观察各种动物生活习性。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Satwa & Kebun Binatang)
    Exercise(
        id = "u48_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s1_p1_m10_1", "动物", "dòngwù", "satwa"),
            MatchPairItem("u48_s1_p1_m10_2", "动物园", "dòngwùyuán", "kebun binatang"),
            MatchPairItem("u48_s1_p1_m3", "观察", "guānchá", "mengamati"),
            MatchPairItem("u48_s1_p1_m4", "珍稀", "zhēnxī", "langka berharga")
        )
    )
)

val bab48Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (大熊猫 -> panda raksasa)
    Exercise(
        id = "u48_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大熊猫",
        targetPinyin = "dàxióngmāo",
        targetTranslation = "panda raksasa",
        correctAnswer = "panda raksasa",
        audioToSpeak = "大熊猫",
        pictureOptions = listOf(
            PictureOption("u48_s1_p2_opt1", "panda raksasa", "", R.drawable.img_shifu_kungfu_panda, true),
            PictureOption("u48_s1_p2_opt2", "kucing", "", R.drawable.ic_pet_cat, false),
            PictureOption("u48_s1_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u48_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Panda raksasa adalah harta berharga dunia.)
    Exercise(
        id = "u48_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Panda raksasa adalah harta berharga yang disukai dunia.",
        targetHanzi = "大熊猫 是 世界 喜爱 的 珍贵 国宝 。",
        targetPinyin = "Dàxióngmāo shì shìjiè xǐ’ài de zhēnguì guóbǎo .",
        wordChips = listOf("大熊猫:Dàxióngmāo", "是:shì", "世界:shìjiè", "喜爱:xǐ’ài", "的:de", "珍贵:zhēnguì", "国宝:guóbǎo", "。:."),
        correctAnswer = "大熊猫,是,世界,喜爱,的,珍贵,国宝,。",
        audioToSpeak = "憨态可掬的大熊猫是深受全世界人民喜爱的中国国宝。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Panda & Memelihara)
    Exercise(
        id = "u48_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s1_p2_m1", "大熊猫", "dàxióngmāo", "panda raksasa"),
            MatchPairItem("u48_s1_p2_m2", "养", "yǎng", "memelihara"),
            MatchPairItem("u48_s1_p2_m3", "竹子", "zhúzi", "pohon bambu"),
            MatchPairItem("u48_s1_p2_m4", "宠物", "chǒngwù", "hewan peliharaan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (panda raksasa -> dàxióngmāo)
    Exercise(
        id = "u48_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "panda raksasa",
        sentenceWithBlank = "大熊猫 (________)",
        targetHanzi = "大熊猫",
        targetPinyin = "dàxióngmāo",
        correctAnswer = "daxiongmao",
        keyboardKeys = listOf("d", "a", "x", "i", "o", "n", "g", "m", "e", "u", "b", "h"),
        audioToSpeak = "大熊猫"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u48_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nenek di pekarangan memelihara seekor anak anjing.",
        targetHanzi = "奶奶 在 院子 里 养 了 小狗 。",
        targetPinyin = "Nǎinai zài yuànzi lǐ yǎng le xiǎogǒu .",
        wordChips = listOf("奶奶:Nǎinai", "在:zài", "院子:yuànzi", "里:lǐ", "养:yǎng", "了:le", "小狗:xiǎogǒu", "。:."),
        correctAnswer = "奶奶,在,院子,里,养,了,小狗,。",
        illustrationRes = 0,
        audioToSpeak = "奶奶在农家小院里养了几只温顺可爱的小动物。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u48_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大熊猫 喜欢 坐着 吃 新鲜 的 竹子 。",
        targetPinyin = "Dàxióngmāo xǐhuan zuòzhe chī xīnxiān de zhúzi .",
        targetTranslation = "Panda suka duduk makan bambu segar.",
        correctAnswer = "Dàxióngmāo xǐhuan zuòzhe chī xīnxiān de zhúzi .\n大熊猫 喜欢 坐着 吃 新鲜 的 竹子 。",
        options = listOf(
            "Dàxióngmāo xǐhuan zuòzhe chī xīnxiān de zhúzi .\n大熊猫 喜欢 坐着 吃 新鲜 的 竹子 。",
            "Xiǎosōngshǔ xǐhuan mǐnjié cǎizhāi tiánměi de guǒshí .\n小松鼠 喜欢 敏捷 采摘 甜美 的 果实 。",
            "Dàbái'é xǐhuan yōuxián yóuyì qīngchè de húshuǐ .\n大白鹅 喜欢 悠闲 游弋 清澈 的 湖水 。"
        ),
        audioToSpeak = "大熊猫喜欢坐着吃新鲜的竹子。"
    ),

    // 7. Soal 7: Pilihan Gambar (养 -> memelihara)
    Exercise(
        id = "u48_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "养",
        targetPinyin = "yǎng",
        targetTranslation = "memelihara",
        correctAnswer = "memelihara",
        audioToSpeak = "养",
        pictureOptions = listOf(
            PictureOption("u48_s1_p2_opt7_1", "memelihara", "", R.drawable.ic_pet_dog, true),
            PictureOption("u48_s1_p2_opt7_2", "burung", "", R.drawable.ic_nature_bird_singing, false),
            PictureOption("u48_s1_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u48_s1_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (memelihara -> yǎng)
    Exercise(
        id = "u48_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memelihara / rawat",
        sentenceWithBlank = "养 (________)",
        targetHanzi = "养",
        targetPinyin = "yǎng",
        correctAnswer = "yang",
        keyboardKeys = listOf("y", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "养"
    ),

    // 9. Soal 9: Susun Kalimat (Memelihara hewan butuh kasih sayang dan kesabaran.)
    Exercise(
        id = "u48_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memelihara satwa peliharaan perlu kasih sayang dan sabar.",
        targetHanzi = "养 宠物 需要 足够 的 爱心 与 耐心 。",
        targetPinyin = "Yǎng chǒngwù xūyào zúgòu de àixīn yǔ nàixīn .",
        wordChips = listOf("养:Yǎng", "宠物:chǒngwù", "需要:xūyào", "足够:zúgòu", "的:de", "爱心:àixīn", "与:yǔ", "耐心:nàixīn", "。:."),
        correctAnswer = "养,宠物,需要,足够,的,爱心,与,耐心,。",
        audioToSpeak = "养宠物需要足够的爱心与耐心。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Panda & Pelihara)
    Exercise(
        id = "u48_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s1_p2_m10_1", "大熊猫", "dàxióngmāo", "panda raksasa"),
            MatchPairItem("u48_s1_p2_m10_2", "养", "yǎng", "memelihara"),
            MatchPairItem("u48_s1_p2_m3", "新鲜", "xīnxiān", "segar bugar"),
            MatchPairItem("u48_s1_p2_m4", "耐心", "nàixīn", "kesabaran")
        )
    )
)
