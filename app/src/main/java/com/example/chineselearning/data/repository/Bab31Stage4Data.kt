package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab31Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (邻居 -> tetangga)
    Exercise(
        id = "u31_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邻居",
        targetPinyin = "línjū",
        targetTranslation = "tetangga",
        correctAnswer = "tetangga",
        audioToSpeak = "邻居",
        pictureOptions = listOf(
            PictureOption("u31_s4_p1_opt1", "tetangga", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u31_s4_p1_opt2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u31_s4_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u31_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Tetangga baru kami sangat ramah.)
    Exercise(
        id = "u31_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tetangga baru kami sangat ramah.",
        targetHanzi = "新 搬来 的 邻居 非常 热情 友善。",
        targetPinyin = "Xīn bānlái de línjū fēicháng rèqíng yǒushàn.",
        wordChips = listOf("新:xīn", "搬来:bānlái", "的:de", "邻居:línjū", "非常:fēicháng", "热情:rèqíng", "友善。:yǒushàn.", "别人:biérén"),
        correctAnswer = "新,搬来,的,邻居,非常,热情,友善。",
        audioToSpeak = "新搬来的邻居非常热情友善。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tetangga & Orang Lain)
    Exercise(
        id = "u31_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s4_p1_m1", "邻居", "línjū", "tetangga"),
            MatchPairItem("u31_s4_p1_m2", "别人", "biérén", "orang lain"),
            MatchPairItem("u31_s4_p1_m3", "热情", "rèqíng", "ramah / hangat"),
            MatchPairItem("u31_s4_p1_m4", "友善", "yǒushàn", "baik hati")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (tetangga -> línjū)
    Exercise(
        id = "u31_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tetangga",
        sentenceWithBlank = "邻居 (________)",
        targetHanzi = "邻居",
        targetPinyin = "línjū",
        correctAnswer = "linju",
        keyboardKeys = listOf("l", "i", "n", "j", "u", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "邻居"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u31_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita tidak boleh sembarangan mengambil barang orang lain.",
        targetHanzi = "我们 不 能 随便 拿 别人 的 东西。",
        targetPinyin = "Wǒmen bù néng suíbiàn ná biérén de dōngxi.",
        wordChips = listOf("我们:wǒmen", "不:bù", "能:néng", "随便:suíbiàn", "拿:ná", "别人:biérén", "的:de", "东西。:dōngxi.", "邻居:línjū"),
        correctAnswer = "我们,不,能,随便,拿,别人,的,东西。",
        illustrationRes = 0,
        audioToSpeak = "我们不能随便拿别人的东西。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u31_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 学会 尊重 别人 的 想法。",
        targetPinyin = "Wǒmen yào xuéhuì zūnzhòng biérén de xiǎngfǎ.",
        targetTranslation = "Kita harus belajar menghormati pendapat orang lain.",
        correctAnswer = "Wǒmen yào xuéhuì zūnzhòng biérén de xiǎngfǎ.\n我们 要 学会 尊重 别人 的 想法。",
        options = listOf(
            "Wǒmen yào xuéhuì zūnzhòng biérén de xiǎngfǎ.\n我们 要 学会 尊重 别人 的 想法。",
            "Wǒmen yào xuéhuì zhàogù shēnbiān de péngyou.\n我们 要 学会 照顾 身边 的 朋友。",
            "Tāmen chángcháng bāngzhù línjū jiějué nántí .\n他们 常常 帮助 邻居 解决 难题 。"
        ),
        audioToSpeak = "我们要学会尊重别人的想法。"
    ),

    // 7. Soal 7: Pilihan Gambar (别人 -> orang lain)
    Exercise(
        id = "u31_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "别人",
        targetPinyin = "biérén",
        targetTranslation = "orang lain",
        correctAnswer = "orang lain",
        audioToSpeak = "别人",
        pictureOptions = listOf(
            PictureOption("u31_s4_p1_opt7_1", "orang lain", "", R.drawable.art_person_single, true),
            PictureOption("u31_s4_p1_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u31_s4_p1_opt7_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u31_s4_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (orang lain -> biérén)
    Exercise(
        id = "u31_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang lain",
        sentenceWithBlank = "别人 (________)",
        targetHanzi = "别人",
        targetPinyin = "biérén",
        correctAnswer = "bieren",
        keyboardKeys = listOf("b", "i", "e", "r", "n", "a", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "别人"
    ),

    // 9. Soal 9: Susun Kalimat (Tetangga sering membantu kami merawat bunga.)
    Exercise(
        id = "u31_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tetangga sering membantu kami merawat bunga.",
        targetHanzi = "邻居 常常 帮 我们 照顾 花草。",
        targetPinyin = "Línjū chángcháng bāng wǒmen zhàogù huācǎo.",
        wordChips = listOf("邻居:línjū", "常常:chángcháng", "帮:bāng", "我们:wǒmen", "照顾:zhàogù", "花草。:huācǎo.", "别人:biérén"),
        correctAnswer = "邻居,常常,帮,我们,照顾,花草。",
        audioToSpeak = "邻居常常帮我们照顾花草。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tetangga & Orang Lain)
    Exercise(
        id = "u31_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s4_p1_m10_1", "邻居", "línjū", "tetangga"),
            MatchPairItem("u31_s4_p1_m10_2", "别人", "biérén", "orang lain"),
            MatchPairItem("u31_s4_p1_m10_3", "随便", "suíbiàn", "sembarangan"),
            MatchPairItem("u31_s4_p1_m10_4", "东西", "dōngxi", "barang / benda")
        )
    )
)

val bab31Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (咱们 -> kita inklusif)
    Exercise(
        id = "u31_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "咱们",
        targetPinyin = "zánmen",
        targetTranslation = "kita (inklusif)",
        correctAnswer = "kita (inklusif)",
        audioToSpeak = "咱们",
        pictureOptions = listOf(
            PictureOption("u31_s4_p2_opt1", "kita (inklusif)", "", R.drawable.art_two_friends, true),
            PictureOption("u31_s4_p2_opt2", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u31_s4_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u31_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Mari kita pergi makan siang bersama.)
    Exercise(
        id = "u31_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mari kita pergi makan siang bersama.",
        targetHanzi = "咱们 一起 去 吃 午饭 吧。",
        targetPinyin = "Zánmen yìqǐ qù chī wǔfàn ba.",
        wordChips = listOf("咱们:zánmen", "一起:yìqǐ", "去:qù", "吃:chī", "午饭:wǔfàn", "吧。:ba.", "他们:tāmen"),
        correctAnswer = "咱们,一起,去,吃,午饭,吧。",
        audioToSpeak = "咱们一起去吃午饭吧。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kita & Di Samping)
    Exercise(
        id = "u31_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s4_p2_m1", "咱们", "zánmen", "kita (inklusif)"),
            MatchPairItem("u31_s4_p2_m2", "身边", "shēnbiān", "di sisi / samping"),
            MatchPairItem("u31_s4_p2_m3", "一起", "yìqǐ", "bersama-sama"),
            MatchPairItem("u31_s4_p2_m4", "午饭", "wǔfàn", "makan siang")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (kita inklusif -> zánmen)
    Exercise(
        id = "u31_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kita (inklusif)",
        sentenceWithBlank = "咱们 (________)",
        targetHanzi = "咱们",
        targetPinyin = "zánmen",
        correctAnswer = "zanmen",
        keyboardKeys = listOf("z", "a", "n", "m", "e", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "咱们"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u31_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sahabat baik selalu berada di sisiku.",
        targetHanzi = "好 朋友 一直 陪伴 在 我 身边。",
        targetPinyin = "Hǎo péngyou yìzhí péibàn zài wǒ shēnbiān.",
        wordChips = listOf("好:hǎo", "朋友:péngyou", "一直:yìzhí", "陪伴:péibàn", "在:zài", "我:wǒ", "身边。:shēnbiān.", "咱们:zánmen"),
        correctAnswer = "好,朋友,一直,陪伴,在,我,身边。",
        illustrationRes = 0,
        audioToSpeak = "好朋友一直陪伴在我身边。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u31_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "时间 不 早 了 ， 咱们 出发 吧 ！",
        targetPinyin = "Shíjiān bù zǎo le , zánmen chūfā ba !",
        targetTranslation = "Waktu sudah tidak pagi lagi, ayo kita berangkat!",
        correctAnswer = "Shíjiān bù zǎo le , zánmen chūfā ba !\n时间 不 早 了 ， 咱们 出发 吧 ！",
        options = listOf(
            "Shíjiān bù zǎo le , zánmen chūfā ba !\n时间 不 早 了 ， 咱们 出发 吧 ！",
            "Shíjiān bù wǎn le , zánmen chūfā ba !\n时间 不 晚 了 ， 咱们 出发 吧 ！",
            "Tāmen yìqǐ qù , zánmen huíjiā ba !\n他们 一起 去 ， 咱们 回家 吧 ！"
        ),
        audioToSpeak = "时间不早了，咱们出发吧！"
    ),

    // 7. Soal 7: Pilihan Gambar (身边 -> di sisi diri)
    Exercise(
        id = "u31_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身边",
        targetPinyin = "shēnbiān",
        targetTranslation = "di sisi / samping",
        correctAnswer = "di sisi / samping",
        audioToSpeak = "身边",
        pictureOptions = listOf(
            PictureOption("u31_s4_p2_opt7_1", "di sisi / samping", "", R.drawable.art_two_friends, true),
            PictureOption("u31_s4_p2_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u31_s4_p2_opt7_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u31_s4_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (di sisi -> shēnbiān)
    Exercise(
        id = "u31_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di sisi / samping",
        sentenceWithBlank = "身边 (________)",
        targetHanzi = "身边",
        targetPinyin = "shēnbiān",
        correctAnswer = "shenbian",
        keyboardKeys = listOf("s", "h", "e", "n", "b", "i", "a", "o", "u", "d", "g", "j"),
        audioToSpeak = "身边"
    ),

    // 9. Soal 9: Susun Kalimat (Kebahagiaan sering kali ada di samping kita.)
    Exercise(
        id = "u31_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kebahagiaan sering kali ada di samping kita.",
        targetHanzi = "幸福 常常 就 在 我们 的 身边。",
        targetPinyin = "Xìngfú chángcháng jiù zài wǒmen de shēnbiān.",
        wordChips = listOf("幸福:xìngfú", "常常:chángcháng", "就:jiù", "在:zài", "我们:wǒmen", "的:de", "身边。:shēnbiān.", "别人:biérén"),
        correctAnswer = "幸福,常常,就,在,我们,的,身边。",
        audioToSpeak = "幸福常常就在我们的身边。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kita & Di Samping)
    Exercise(
        id = "u31_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s4_p2_m10_1", "咱们", "zánmen", "kita (inklusif)"),
            MatchPairItem("u31_s4_p2_m10_2", "身边", "shēnbiān", "di sisi / samping"),
            MatchPairItem("u31_s4_p2_m10_3", "幸福", "xìngfú", "kebahagiaan"),
            MatchPairItem("u31_s4_p2_m10_4", "陪伴", "péibàn", "menemani")
        )
    )
)
