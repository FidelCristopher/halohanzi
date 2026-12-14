package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab33Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (箱子 -> koper / kotak)
    Exercise(
        id = "u33_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "箱子",
        targetPinyin = "xiāngzi",
        targetTranslation = "koper / kotak",
        correctAnswer = "koper / kotak",
        audioToSpeak = "箱子",
        pictureOptions = listOf(
            PictureOption("u33_s5_p1_opt1", "koper / kotak", "", R.drawable.art_cloth_bag, true),
            PictureOption("u33_s5_p1_opt2", "baju", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u33_s5_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u33_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kotak ini berisi pakaian tebal.)
    Exercise(
        id = "u33_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam kotak ini berisi pakaian tebal musim dingin.",
        targetHanzi = "这个 箱子 里 装 的 全 是 厚 衣服 。",
        targetPinyin = "Zhège xiāngzi lǐ zhuāng de quán shì hòu yīfu .",
        wordChips = listOf("这个:zhège", "箱子:xiāngzi", "里:lǐ", "装:zhuāng", "的:de", "全:quán", "是:shì", "厚:hòu", "衣服:yīfu", "。:."),
        correctAnswer = "这个,箱子,里,装,的,全,是,厚,衣服,。",
        audioToSpeak = "这个箱子里装的全都是冬天的厚衣服。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Koper & Bagasi)
    Exercise(
        id = "u33_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s5_p1_m1", "箱子", "xiāngzi", "koper / kotak"),
            MatchPairItem("u33_s5_p1_m2", "行李", "xíngli", "bagasi / barang bawaan"),
            MatchPairItem("u33_s5_p1_m3", "衣服", "yīfu", "pakaian"),
            MatchPairItem("u33_s5_p1_m4", "飞机", "fēijī", "pesawat terbang")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (koper -> xiāngzi)
    Exercise(
        id = "u33_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "koper / kotak",
        sentenceWithBlank = "箱子 (________)",
        targetHanzi = "箱子",
        targetPinyin = "xiāngzi",
        correctAnswer = "xiangzi",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "z", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "箱子"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u33_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah turun pesawat kita di sana menunggu bagasi.",
        targetHanzi = "下 飞机 后 我们 在 那里 等 行李 。",
        targetPinyin = "Xià fēijī hòu wǒmen zài nàlǐ děng xíngli .",
        wordChips = listOf("下:xià", "飞机:fēijī", "后:hòu", "我们:wǒmen", "在:zài", "那里:nàlǐ", "等:děng", "行李:xíngli", "。:."),
        correctAnswer = "下,飞机,后,我们,在,那里,等,行李,。",
        illustrationRes = 0,
        audioToSpeak = "下飞机后我们在那里等行李。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u33_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的 行李 很 多 ， 需要 帮助 。",
        targetPinyin = "Tā de xíngli hěn duō , xūyào bāngzhù .",
        targetTranslation = "Bawaan bagasinya sangat banyak, butuh bantuan.",
        correctAnswer = "Tā de xíngli hěn duō , xūyào bāngzhù .\n他 的 行李 很 多 ， 需要 帮助 。",
        options = listOf(
            "Tā de xíngli hěn duō , xūyào bāngzhù .\n他 的 行李 很 多 ， 需要 帮助 。",
            "Tā de bāofu hěn zhòng , xūyào bāngmáng .\n他 的 包袱 很 重 ， 需要 帮忙 。",
            "Tā de qiánbāo hěn qīng , méiyǒu chāopiào .\n他 的 钱包 很 轻 ， 没有 钞票 。"
        ),
        audioToSpeak = "他的行李很多，需要帮助。"
    ),

    // 7. Soal 7: Pilihan Gambar (行李 -> bagasi)
    Exercise(
        id = "u33_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行李",
        targetPinyin = "xíngli",
        targetTranslation = "bagasi / barang bawaan",
        correctAnswer = "bagasi / barang bawaan",
        audioToSpeak = "行李",
        pictureOptions = listOf(
            PictureOption("u33_s5_p1_opt7_1", "bagasi / barang bawaan", "", R.drawable.art_cloth_bag, true),
            PictureOption("u33_s5_p1_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u33_s5_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u33_s5_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (bagasi -> xíngli)
    Exercise(
        id = "u33_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagasi / barang bawaan",
        sentenceWithBlank = "行李 (________)",
        targetHanzi = "行李",
        targetPinyin = "xíngli",
        correctAnswer = "xingli",
        keyboardKeys = listOf("x", "i", "n", "g", "l", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "行李"
    ),

    // 9. Soal 9: Susun Kalimat (Koper besar ini berat, bantu saya bawa.)
    Exercise(
        id = "u33_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Koper besar ini terlalu berat, bantu saya angkat sebentar.",
        targetHanzi = "这个 大 箱子 太 重 了 ， 帮 我 拿 一下 。",
        targetPinyin = "Zhège dà xiāngzi tài zhòng le , bāng wǒ ná yíxià .",
        wordChips = listOf("这个:zhège", "大:dà", "箱子:xiāngzi", "太:tài", "重:zhòng", "了:le", "，:,", "帮:bāng", "我:wǒ", "拿:ná", "一下:yíxià", "。:."),
        correctAnswer = "这个,大,箱子,太,重,了,，,帮,我,拿,一下,。",
        audioToSpeak = "这个大箱子太重了，帮我拿一下。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Koper & Bagasi)
    Exercise(
        id = "u33_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s5_p1_m10_1", "箱子", "xiāngzi", "koper / kotak"),
            MatchPairItem("u33_s5_p1_m10_2", "行李", "xíngli", "bagasi"),
            MatchPairItem("u33_s5_p1_m10_3", "帮助", "bāngzhù", "membantu"),
            MatchPairItem("u33_s5_p1_m10_4", "太重", "tài zhòng", "terlalu berat")
        )
    )
)

val bab33Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (牙刷 -> sikat gigi)
    Exercise(
        id = "u33_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牙刷",
        targetPinyin = "yáshuā",
        targetTranslation = "sikat gigi",
        correctAnswer = "sikat gigi",
        audioToSpeak = "牙刷",
        pictureOptions = listOf(
            PictureOption("u33_s5_p2_opt1", "sikat gigi", "", R.drawable.art_clean_bath, true),
            PictureOption("u33_s5_p2_opt2", "baju", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u33_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u33_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Tiap 3 bulan sebaiknya ganti sikat gigi baru.)
    Exercise(
        id = "u33_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap tiga bulan sebaiknya mengganti sikat gigi baru.",
        targetHanzi = "每 三 个 月 最好 换 一 把 新 牙刷 。",
        targetPinyin = "Měi sān gè yuè zuìhǎo huàn yì bǎ xīn yáshuā .",
        wordChips = listOf("每:měi", "三:sān", "个:gè", "月:yuè", "最好:zuìhǎo", "换:huàn", "一:yì", "把:bǎ", "新:xīn", "牙刷:yáshuā", "。:."),
        correctAnswer = "每,三,个,月,最好,换,一,把,新,牙刷,。",
        audioToSpeak = "每三个月最好更换一把新牙刷。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sikat Gigi & Mandi)
    Exercise(
        id = "u33_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s5_p2_m1", "牙刷", "yáshuā", "sikat gigi"),
            MatchPairItem("u33_s5_p2_m2", "洗澡", "xǐzǎo", "mandi"),
            MatchPairItem("u33_s5_p2_m3", "最好", "zuìhǎo", "sebaiknya"),
            MatchPairItem("u33_s5_p2_m4", "出汗", "chūhàn", "berkeringat")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (sikat gigi -> yáshuā)
    Exercise(
        id = "u33_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sikat gigi",
        sentenceWithBlank = "牙刷 (________)",
        targetHanzi = "牙刷",
        targetPinyin = "yáshuā",
        correctAnswer = "yashua",
        keyboardKeys = listOf("y", "a", "s", "h", "u", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "牙刷"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u33_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Main basket berkeringat banyak, saya ingin mandi dulu.",
        targetHanzi = "打 完 篮球 出 了 汗 ， 我 想 先 洗澡 。",
        targetPinyin = "Dǎ wán lánqiú chū le hàn , wǒ xiǎng xiān xǐzǎo .",
        wordChips = listOf("打:dǎ", "完:wán", "篮球:lánqiú", "出:chū", "了:le", "汗:hàn", "，:,", "我:wǒ", "想:xiǎng", "先:xiān", "洗澡:xǐzǎo", "。:."),
        correctAnswer = "打,完,篮球,出,了,汗,，,我,想,先,洗澡,。",
        illustrationRes = 0,
        audioToSpeak = "打完篮球出了一身汗，我想先洗个澡。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u33_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚上 洗澡 的 水 非常 的 暖和 。",
        targetPinyin = "Wǎnshang xǐzǎo de shuǐ fēicháng de nuǎnhuo .",
        targetTranslation = "Air mandi malam hari sangat hangat dan nyaman.",
        correctAnswer = "Wǎnshang xǐzǎo de shuǐ fēicháng de nuǎnhuo .\n晚上 洗澡 的 水 非常 的 暖和 。",
        options = listOf(
            "Wǎnshang xǐzǎo de shuǐ fēicháng de nuǎnhuo .\n晚上 洗澡 的 水 非常 的 暖和 。",
            "Zǎoshang xǐliǎn de shuǐ fēicháng de qīngliáng .\n早上 洗脸 的 水 非常 的 清凉 。",
            "Xiàwǔ yóuyǒng de shuǐ fēicháng de shūfu .\n下午 游泳 的 水 非常 的 舒服 。"
        ),
        audioToSpeak = "晚上洗澡的水非常暖和。"
    ),

    // 7. Soal 7: Pilihan Gambar (洗澡 -> mandi)
    Exercise(
        id = "u33_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洗澡",
        targetPinyin = "xǐzǎo",
        targetTranslation = "mandi",
        correctAnswer = "mandi",
        audioToSpeak = "洗澡",
        pictureOptions = listOf(
            PictureOption("u33_s5_p2_opt7_1", "mandi", "", R.drawable.art_clean_bath, true),
            PictureOption("u33_s5_p2_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u33_s5_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u33_s5_p2_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (mandi -> xǐzǎo)
    Exercise(
        id = "u33_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mandi",
        sentenceWithBlank = "洗澡 (________)",
        targetHanzi = "洗澡",
        targetPinyin = "xǐzǎo",
        correctAnswer = "xizao",
        keyboardKeys = listOf("x", "i", "z", "a", "o", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "洗澡"
    ),

    // 9. Soal 9: Susun Kalimat (Kamu pakai sikat gigi baru ini sikat gigi.)
    Exercise(
        id = "u33_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu gunakan sikat gigi baru ini untuk menyikat gigi.",
        targetHanzi = "你 用 这 把 新 牙刷 去 刷牙 吧 。",
        targetPinyin = "Nǐ yòng zhè bǎ xīn yáshuā qù shuāyá ba .",
        wordChips = listOf("你:nǐ", "用:yòng", "这:zhè", "把:bǎ", "新:xīn", "牙刷:yáshuā", "去:qù", "刷牙:shuāyá", "吧:ba", "。:."),
        correctAnswer = "你,用,这,把,新,牙刷,去,刷牙,吧,。",
        audioToSpeak = "你用这把新牙刷去刷牙吧。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Busana Bab 33)
    Exercise(
        id = "u33_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s5_p2_m10_1", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s5_p2_m10_2", "雨衣", "yǔyī", "jas hujan"),
            MatchPairItem("u33_s5_p2_m10_3", "箱子", "xiāngzi", "koper"),
            MatchPairItem("u33_s5_p2_m10_4", "洗澡", "xǐzǎo", "mandi")
        )
    )
)
