package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab53Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (只要 -> asalkan)
    Exercise(
        id = "u53_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只要",
        targetPinyin = "zhǐyào",
        targetTranslation = "asalkan",
        correctAnswer = "asalkan",
        audioToSpeak = "只要",
        pictureOptions = listOf(
            PictureOption("u53_s2_p1_opt1", "asalkan", "", R.drawable.ic_edu_study, true),
            PictureOption("u53_s2_p1_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u53_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u53_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Asalkan punya impian bisa maju pantang mundur.)
    Exercise(
        id = "u53_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Asalkan memeluk impian, pasti bisa maju pantang mundur.",
        targetHanzi = "只要 怀抱 理想 ， 就 能 勇往直前 。",
        targetPinyin = "Zhǐyào huáibào lǐxiǎng , jiù néng yǒngwǎngzhíqián .",
        wordChips = listOf("只要:Zhǐyào", "怀抱:huáibào", "理想:lǐxiǎng", "，:,", "就:jiù", "能:néng", "勇往直前:yǒngwǎngzhíqián", "。:."),
        correctAnswer = "只要,怀抱,理想,，,就,能,勇往直前,。",
        audioToSpeak = "只要心中有坚定的理想追求，再陡峭的高山也阻挡不住前进步伐。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Asalkan & Terpaksa Cuma)
    Exercise(
        id = "u53_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s2_p1_m1", "只要", "zhǐyào", "asalkan"),
            MatchPairItem("u53_s2_p1_m2", "只能", "zhǐnéng", "hanya bisa"),
            MatchPairItem("u53_s2_p1_m3", "理想", "lǐxiǎng", "impian cita-cita"),
            MatchPairItem("u53_s2_p1_m4", "返回", "fǎnhuí", "berbalik kembali")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (asalkan -> zhǐyào)
    Exercise(
        id = "u53_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asalkan (syarat cukup)",
        sentenceWithBlank = "只要 (________)",
        targetHanzi = "只要",
        targetPinyin = "zhǐyào",
        correctAnswer = "zhiyao",
        keyboardKeys = listOf("z", "h", "i", "y", "a", "o", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "只要"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u53_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebab longsor bus wisata hanya bisa putar balik.",
        targetHanzi = "由于 山路 塌方 ， 大巴 只能 原路 返回 。",
        targetPinyin = "Yóuyú shānlù tāfāng , dàbā zhǐnéng yuánlù fǎnhuí .",
        wordChips = listOf("由于:Yóuyú", "山路:shānlù", "塌方:tāfāng", "，:,", "大巴:dàbā", "只能:zhǐnéng", "原路:yuánlù", "返回:fǎnhuí", "。:."),
        correctAnswer = "由于,山路,塌方,，,大巴,只能,原路,返回,。",
        illustrationRes = 0,
        audioToSpeak = "因为山路上暴风雨塌方，旅游大巴只能暂时原路掉头返回。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u53_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要 你 认真 复习 ， 就 一定 能 考过 。",
        targetPinyin = "Zhǐyào nǐ rènzhēn fùxí , jiù yídìng néng kǎoguò .",
        targetTranslation = "Asalkan tekun mengulang, pasti bisa lulus ujian.",
        correctAnswer = "Zhǐyào nǐ rènzhēn fùxí , jiù yídìng néng kǎoguò .\n只要 你 认真 复习 ， 就 一定 能 考过 。",
        options = listOf(
            "Zhǐyào nǐ rènzhēn fùxí , jiù yídìng néng kǎoguò .\n只要 你 认真 复习 ， 就 一定 能 考过 。",
            "Zhǐyào zán kèkǔ zuānyán , biàn bìdìng huì tōngxiǎo .\n只要 咱 刻苦 钻研 ， 便 必定 会 通晓 。",
            "Zhǐyào ěr zhāshi cāoliàn , jiù juérán néng dábiāo .\n只要 尔 扎实 操练 ， 就 决然 能 达标 。"
        ),
        audioToSpeak = "只要你认真复习，就一定能考过。"
    ),

    // 7. Soal 7: Pilihan Gambar (只能 -> hanya bisa terpaksa)
    Exercise(
        id = "u53_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只能",
        targetPinyin = "zhǐnéng",
        targetTranslation = "hanya bisa",
        correctAnswer = "hanya bisa",
        audioToSpeak = "只能",
        pictureOptions = listOf(
            PictureOption("u53_s2_p1_opt7_1", "hanya bisa", "", R.drawable.ic_tour_flight_ticket, true),
            PictureOption("u53_s2_p1_opt7_2", "piala", "", R.drawable.ic_trophy_celebration, false),
            PictureOption("u53_s2_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u53_s2_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (hanya bisa -> zhǐnéng)
    Exercise(
        id = "u53_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hanya bisa / terpaksa cuma",
        sentenceWithBlank = "只能 (________)",
        targetHanzi = "只能",
        targetPinyin = "zhǐnéng",
        correctAnswer = "zhineng",
        keyboardKeys = listOf("z", "h", "i", "n", "e", "g", "a", "o", "u", "b", "d", "j"),
        audioToSpeak = "只能"
    ),

    // 9. Soal 9: Susun Kalimat (Hujan lebat anak-anak hanya bisa tinggal di rumah.)
    Exercise(
        id = "u53_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di luar hujan lebat, anak hanya bisa tinggal di rumah.",
        targetHanzi = "外面 雨 太 大 ， 孩子 只能 呆在家 。",
        targetPinyin = "Wàimiàn yǔ tài dà , háizi zhǐnéng dāizàijiā .",
        wordChips = listOf("外面:Wàimiàn", "雨:yǔ", "太:tài", "大:dà", "，:,", "孩子:háizi", "只能:zhǐnéng", "呆在家:dāizàijiā", "。:."),
        correctAnswer = "外面,雨,太,大,，,孩子,只能,呆在家,。",
        audioToSpeak = "外面雨太大，孩子只能呆在家。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Asalkan & Hanya Bisa)
    Exercise(
        id = "u53_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s2_p1_m10_1", "只要", "zhǐyào", "asalkan"),
            MatchPairItem("u53_s2_p1_m10_2", "只能", "zhǐnéng", "terpaksa cuma"),
            MatchPairItem("u53_s2_p1_m3", "复习", "fùxí", "mengulang kaji"),
            MatchPairItem("u53_s2_p1_m4", "大巴", "dàbā", "bus besar")
        )
    )
)

val bab53Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (只是 -> hanya saja)
    Exercise(
        id = "u53_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只是",
        targetPinyin = "zhǐshì",
        targetTranslation = "hanya saja",
        correctAnswer = "hanya saja",
        audioToSpeak = "只是",
        pictureOptions = listOf(
            PictureOption("u53_s2_p2_opt1", "hanya saja", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u53_s2_p2_opt2", "jam", "", R.drawable.ic_clock_analog, false),
            PictureOption("u53_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u53_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Masakan enak hanya saja agak sedikit asin.)
    Exercise(
        id = "u53_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masakan terasa sedap, hanya saja agak sedikit condong asin.",
        targetHanzi = "菜肴 味道 鲜美 ， 只是 稍微 偏 咸 。",
        targetPinyin = "Càiyáo wèidào xiānměi , zhǐshì shāowēi piān xián .",
        wordChips = listOf("菜肴:Càiyáo", "味道:wèidào", "鲜美:xiānměi", "，:,", "只是:zhǐshì", "稍微:shāowēi", "偏:piān", "咸:xián", "。:."),
        correctAnswer = "菜肴,味道,鲜美,，,只是,稍微,偏,咸,。",
        audioToSpeak = "这道菜肴虽然色香味俱全，只是口感显得稍微有一点偏咸。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Hanya Saja & Cuma)
    Exercise(
        id = "u53_s2_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s2_p2_m1", "只是", "zhǐshì", "hanya saja"),
            MatchPairItem("u53_s2_p2_m2", "只", "zhǐ", "cuma / hanya"),
            MatchPairItem("u53_s2_p2_m3_1", "鲜美", "xiānměi", "sedap gurih"),
            MatchPairItem("u53_s2_p2_m4", "钱包", "qiánbāo", "dompet uang")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (hanya saja -> zhǐshì)
    Exercise(
        id = "u53_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hanya saja / cuma",
        sentenceWithBlank = "只是 (________)",
        targetHanzi = "只是",
        targetPinyin = "zhǐshì",
        correctAnswer = "zhishi",
        keyboardKeys = listOf("z", "h", "i", "s", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "只是"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u53_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tamu pembicara hanya menjawab tiga buah pertanyaan.",
        targetHanzi = "主讲 嘉宾 只 回答 了 三 个 问题 。",
        targetPinyin = "Zhǔjiǎng jiābīn zhǐ huídá le sān gè wèntí .",
        wordChips = listOf("主讲:Zhǔjiǎng", "嘉宾:jiābīn", "只:zhǐ", "回答:huídá", "了:le", "三:sān", "个:gè", "问题:wèntí", "。:."),
        correctAnswer = "主讲,嘉宾,只,回答,了,三,个,问题,。",
        illustrationRes = 0,
        audioToSpeak = "今天上午的研讨会上，主讲嘉宾只挑选了三个关键问题做解答。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u53_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 不是 不去 ， 只是 身体 感觉 不 舒服 。",
        targetPinyin = "Tā búshì búqù , zhǐshì shēntǐ gǎnjué bù shūfu .",
        targetTranslation = "Bukan dia tak mau pergi, hanya badan kurang enak.",
        correctAnswer = "Tā búshì búqù , zhǐshì shēntǐ gǎnjué bù shūfu .\n他 不是 不去 ， 只是 身体 感觉 不 舒服 。",
        options = listOf(
            "Tā búshì búqù , zhǐshì shēntǐ gǎnjué bù shūfu .\n他 不是 不去 ， 只是 身体 感觉 不 舒服 。",
            "Tā bìngfēi búyuàn , chúncuì xīnjìng juéde shèn fánmèn .\n她 并非 不愿 ， 纯粹 心境 觉得 甚 烦闷 。",
            "Zán duànfēi bùkěn , wúnài zhītǐ juézhe lüè píkùn .\n咱 断非 不肯 ， 无奈 肢体 觉着 略 疲困 。"
        ),
        audioToSpeak = "他不是不去，只是身体感觉不舒服。"
    ),

    // 7. Soal 7: Pilihan Gambar (只 -> cuma / hanya)
    Exercise(
        id = "u53_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只",
        targetPinyin = "zhǐ",
        targetTranslation = "cuma",
        correctAnswer = "cuma",
        audioToSpeak = "只",
        pictureOptions = listOf(
            PictureOption("u53_s2_p2_opt7_1", "cuma", "", R.drawable.art_edu_notebook, true),
            PictureOption("u53_s2_p2_opt7_2", "bunga", "", R.drawable.ic_nature_flower_bloom, false),
            PictureOption("u53_s2_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u53_s2_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (cuma -> zhǐ)
    Exercise(
        id = "u53_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hanya / cuma",
        sentenceWithBlank = "只 (________)",
        targetHanzi = "只",
        targetPinyin = "zhǐ",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "只"
    ),

    // 9. Soal 9: Susun Kalimat (Di dompet hanya tersisa sepuluh yuan.)
    Exercise(
        id = "u53_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam dompetnya hanya tersisa sepuluh yuan uang.",
        targetHanzi = "他 的 钱包 里 只 剩下 十 元 钱 。",
        targetPinyin = "Tā de qiánbāo lǐ zhǐ shèngxià shí yuán qián .",
        wordChips = listOf("他:Tā", "的:de", "钱包:qiánbāo", "里:lǐ", "只:zhǐ", "剩下:shèngxià", "十:shí", "元:yuán", "钱:qián", "。:."),
        correctAnswer = "他,的,钱包,里,只,剩下,十,元,钱,。",
        audioToSpeak = "他的钱包里只剩下十元钱。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Hanya Saja & Cuma)
    Exercise(
        id = "u53_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s2_p2_m10_1", "只是", "zhǐshì", "hanya saja"),
            MatchPairItem("u53_s2_p2_m10_2", "只", "zhǐ", "cuma"),
            MatchPairItem("u53_s2_p2_m3", "舒服", "shūfu", "nyaman enak"),
            MatchPairItem("u53_s2_p2_m4", "剩下", "shèngxià", "tersisa")
        )
    )
)
