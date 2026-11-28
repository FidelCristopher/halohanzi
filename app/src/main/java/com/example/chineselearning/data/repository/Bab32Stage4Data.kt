package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab32Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (声音 -> suara / bunyi)
    Exercise(
        id = "u32_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "声音",
        targetPinyin = "shēngyīn",
        targetTranslation = "suara / bunyi",
        correctAnswer = "suara / bunyi",
        audioToSpeak = "声音",
        pictureOptions = listOf(
            PictureOption("u32_s4_p1_opt1", "suara / bunyi", "", R.drawable.art_child_girl, true),
            PictureOption("u32_s4_p1_opt2", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u32_s4_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u32_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Dari luar terdengar suara nyanyian merdu.)
    Exercise(
        id = "u32_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dari luar terdengar suara nyanyian yang sangat merdu.",
        targetHanzi = "外面 传来 了 非常 好听 的 唱歌 声音 。",
        targetPinyin = "Wàimiàn chuánlái le fēicháng hǎotīng de chànggē shēngyīn .",
        wordChips = listOf("外面:wàimiàn", "传来:chuánlái", "了:le", "非常:fēicháng", "好听:hǎotīng", "的:de", "唱歌:chànggē", "声音:shēngyīn", "。:.", "难听:nántīng"),
        correctAnswer = "外面,传来,了,非常,好听,的,唱歌,声音,。",
        audioToSpeak = "外面传来了非常好听的唱歌声音。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Suara & Bunyi)
    Exercise(
        id = "u32_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s4_p1_m1", "声音", "shēngyīn", "suara / bunyi"),
            MatchPairItem("u32_s4_p1_m2", "声", "shēng", "suara / nada"),
            MatchPairItem("u32_s4_p1_m3", "大声", "dàshēng", "suara keras"),
            MatchPairItem("u32_s4_p1_m4", "好听", "hǎotīng", "merdu didengar")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (suara -> shēngyīn)
    Exercise(
        id = "u32_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suara / bunyi",
        sentenceWithBlank = "声音 (________)",
        targetHanzi = "声音",
        targetPinyin = "shēngyīn",
        correctAnswer = "shengyin",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "y", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "声音"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u32_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru dengan suara keras mengingatkan agar menjaga keselamatan.",
        targetHanzi = "老师 大 声 提醒 大家 要 注意 安全 。",
        targetPinyin = "Lǎoshī dà shēng tíxǐng dàjiā yào zhùyì ānquán .",
        wordChips = listOf("老师:lǎoshī", "大:dà", "声:shēng", "提醒:tíxǐng", "大家:dàjiā", "要:yào", "注意:zhùyì", "安全:ānquán", "。:."),
        correctAnswer = "老师,大,声,提醒,大家,要,注意,安全,。",
        illustrationRes = 0,
        audioToSpeak = "老师大声提醒大家要注意安全。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u32_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 说话 的 声音 很 小 ， 我 没 听 清 。",
        targetPinyin = "Tā shuōhuà de shēngyīn hěn xiǎo , wǒ méi tīng qīng .",
        targetTranslation = "Suara bicaranya sangat kecil, saya tidak mendengar dengan jelas.",
        correctAnswer = "Tā shuōhuà de shēngyīn hěn xiǎo , wǒ méi tīng qīng .\n他 说话 的 声音 很 小 ， 我 没 听 清 。",
        options = listOf(
            "Tā shuōhuà de shēngyīn hěn xiǎo , wǒ méi tīng qīng .\n他 说话 的 声音 很 小 ， 我 没 听 清 。",
            "Tā shuōhuà de shēngyīn hěn dà , wǒ tīng de dǒng .\n他 说话 的 声音 很 大 ， 我 听 得 懂 。",
            "Tā chànggē de shēngyīn hěn měi , wǒ hěn xǐhuan tīng .\n他 唱歌 的 声音 很 美 ， 我 很 喜欢 听 。"
        ),
        audioToSpeak = "他说话的声音很小，我没听清。"
    ),

    // 7. Soal 7: Pilihan Gambar (声 -> suara / nada)
    Exercise(
        id = "u32_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "声",
        targetPinyin = "shēng",
        targetTranslation = "suara / nada",
        correctAnswer = "suara / nada",
        audioToSpeak = "声",
        pictureOptions = listOf(
            PictureOption("u32_s4_p1_opt7_1", "suara / nada", "", R.drawable.art_person_guru, true),
            PictureOption("u32_s4_p1_opt7_2", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u32_s4_p1_opt7_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u32_s4_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (suara/nada -> shēng)
    Exercise(
        id = "u32_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suara / nada",
        sentenceWithBlank = "声 (________)",
        targetHanzi = "声",
        targetPinyin = "shēng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "声"
    ),

    // 9. Soal 9: Susun Kalimat (Tolong berbicara dengan suara lebih keras sedikit.)
    Exercise(
        id = "u32_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong bicaramu bersuara lebih keras sedikit.",
        targetHanzi = "请 你 说话 的 声 大 一点儿 。",
        targetPinyin = "Qǐng nǐ shuōhuà de shēng dà yìdiǎnr .",
        wordChips = listOf("请:qǐng", "你:nǐ", "说话:shuōhuà", "的:de", "声:shēng", "大:dà", "一点儿:yìdiǎnr", "。:.", "小:xiǎo"),
        correctAnswer = "请,你,说话,的,声,大,一点儿,。",
        audioToSpeak = "请你说话的声大一点儿。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Suara & Nada)
    Exercise(
        id = "u32_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s4_p1_m10_1", "声音", "shēngyīn", "suara / bunyi"),
            MatchPairItem("u32_s4_p1_m10_2", "声", "shēng", "suara / nada"),
            MatchPairItem("u32_s4_p1_m10_3", "提醒", "tíxǐng", "mengingatkan"),
            MatchPairItem("u32_s4_p1_m10_4", "清楚", "qīngchu", "jelas")
        )
    )
)

val bab32Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (难看 -> jelek dipandang)
    Exercise(
        id = "u32_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难看",
        targetPinyin = "nánkàn",
        targetTranslation = "jelek dipandang",
        correctAnswer = "jelek dipandang",
        audioToSpeak = "难看",
        pictureOptions = listOf(
            PictureOption("u32_s4_p2_opt1", "jelek dipandang", "", R.drawable.art_child_boy, true),
            PictureOption("u32_s4_p2_opt2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u32_s4_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u32_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Warna baju ini tampak jelek sekali.)
    Exercise(
        id = "u32_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Paduan warna pakaian ini tampak sangat jelek.",
        targetHanzi = "这 件 衣服 的 颜色 搭配 得 很 难看 。",
        targetPinyin = "Zhè jiàn yīfu de yánsè dāpèi de hěn nánkàn .",
        wordChips = listOf("这:zhè", "件:jiàn", "衣服:yīfu", "的:de", "颜色:yánsè", "搭配:dāpèi", "得:de", "很:hěn", "难看:nánkàn", "。:.", "好看:hǎokàn"),
        correctAnswer = "这,件,衣服,的,颜色,搭配,得,很,难看,。",
        audioToSpeak = "这件衣服的颜色搭配得很难看。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Jelek & Sumbang)
    Exercise(
        id = "u32_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s4_p2_m1", "难看", "nánkàn", "jelek dipandang"),
            MatchPairItem("u32_s4_p2_m2", "难听", "nántīng", "sumbang didengar"),
            MatchPairItem("u32_s4_p2_m3", "衣服", "yīfu", "pakaian"),
            MatchPairItem("u32_s4_p2_m4", "噪音", "zàoyīn", "kebisingan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (jelek dipandang -> nánkàn)
    Exercise(
        id = "u32_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jelek dipandang",
        sentenceWithBlank = "难看 (________)",
        targetHanzi = "难看",
        targetPinyin = "nánkàn",
        correctAnswer = "nankan",
        keyboardKeys = listOf("n", "a", "k", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "难看"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u32_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bunyi yang dikeluarkan mesin sungguh tidak enak didengar.",
        targetHanzi = "机器 发出 的 声音 声音 真 难听 。",
        targetPinyin = "Jīqì fāchū de shēngyīn shēngyīn zhēn nántīng .",
        wordChips = listOf("机器:jīqì", "发出:fāchū", "的:de", "声音:shēngyīn", "声音:shēngyīn", "真:zhēn", "难听:nántīng", "。:.", "好听:hǎotīng"),
        correctAnswer = "机器,发出,的,声音,声音,真,难听,。",
        illustrationRes = 0,
        audioToSpeak = "机器发出的声音声音真难听。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u32_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 写 的 汉字 不 难看 ， 很 整齐 。",
        targetPinyin = "Tā xiě de Hànzì bù nánkàn , hěn zhěngqí .",
        targetTranslation = "Karakter Hanzi tulisannya tidak jelek, sangat rapi.",
        correctAnswer = "Tā xiě de Hànzì bù nánkàn , hěn zhěngqí .\n他 写 的 汉字 不 难看 ， 很 整齐 。",
        options = listOf(
            "Tā xiě de Hànzì bù nánkàn , hěn zhěngqí .\n他 写 的 汉字 不 难看 ， 很 整齐 。",
            "Tā huà de huàr bù nánkàn , hěn piàoliang .\n他 画 的 画儿 不 难看 ， 很 漂亮 。",
            "Tā zuò de càiyáo bù nánchī , hěn měiwèi .\n他 做 的 菜肴 不 难吃 ， 很 美味 。"
        ),
        audioToSpeak = "他写的汉字不难看，很整齐。"
    ),

    // 7. Soal 7: Pilihan Gambar (难听 -> sumbang didengar)
    Exercise(
        id = "u32_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难听",
        targetPinyin = "nántīng",
        targetTranslation = "sumbang didengar",
        correctAnswer = "sumbang didengar",
        audioToSpeak = "难听",
        pictureOptions = listOf(
            PictureOption("u32_s4_p2_opt7_1", "sumbang didengar", "", R.drawable.art_child_boy, true),
            PictureOption("u32_s4_p2_opt7_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u32_s4_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u32_s4_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (sumbang didengar -> nántīng)
    Exercise(
        id = "u32_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sumbang didengar",
        sentenceWithBlank = "难听 (________)",
        targetHanzi = "难听",
        targetPinyin = "nántīng",
        correctAnswer = "nanting",
        keyboardKeys = listOf("n", "a", "t", "i", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "难听"
    ),

    // 9. Soal 9: Susun Kalimat (Dia bernyanyi agak sumbang tetapi percaya diri.)
    Exercise(
        id = "u32_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia bernyanyi agak sumbang, tetapi dia sangat percaya diri.",
        targetHanzi = "他 唱歌 有点儿 难听 ， 但是 他 很 自信 。",
        targetPinyin = "Tā chànggē yǒudiǎnr nántīng , dànshì tā hěn zìxìn .",
        wordChips = listOf("他:tā", "唱歌:chànggē", "有点儿:yǒudiǎnr", "难听:nántīng", "，:,", "但是:dànshì", "他:tā", "很:hěn", "自信:zìxìn", "。:."),
        correctAnswer = "他,唱歌,有点儿,难听,，,但是,他,很,自信,。",
        audioToSpeak = "他唱歌有点儿难听，但是他很自信。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Jelek & Sumbang)
    Exercise(
        id = "u32_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s4_p2_m10_1", "难看", "nánkàn", "jelek dipandang"),
            MatchPairItem("u32_s4_p2_m10_2", "难听", "nántīng", "sumbang didengar"),
            MatchPairItem("u32_s4_p2_m10_3", "汉字", "Hànzì", "karakter Hanzi"),
            MatchPairItem("u32_s4_p2_m10_4", "整齐", "zhěngqí", "rapi teratur")
        )
    )
)
