package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab229Stage6Part1Exercises = listOf(
    Exercise(
        id = "u229_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "手机突然找不到让她感到有些不安",
        targetPinyin = "Shǒujī tūrán zhǎobúdào ràng tā gǎndào yǒuxiē bù’ān",
        targetTranslation = "Ponsel mendadak tak ketemu membuatnya merasa agak gelisah.",
        dialogueSpeakerText = "春天的校园里处处洋溢着青春气息",
        dialogueSpeakerPinyin = "Chūntiān de xiàoyuán lǐ chùchù yángyì zhe qīngchūn qìxī",
        dialogueBlankIsFirst = true,
        wordChips = listOf("突然:tūrán", "让:ràng", "她:tā", "有些:yǒuxiē", "手机:Shǒujī", "找不到:zhǎobúdào", "感到:gǎndào", "不安:bù’ān"),
        correctAnswer = "手机,突然,找不到,让,她,感到,有些,不安",
        audioToSpeak = "手机突然找不到让她感到有些不安"
    ),
    Exercise(
        id = "u229_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春天的校园里处处洋溢着青春气息",
        targetPinyin = "Chūntiān de xiàoyuán lǐ chùchù yángyì zhe qīngchūn qìxī",
        targetTranslation = "Di kampus musim semi di mana-mana terasa suasana muda.",
        dialogueSpeakerText = "手机突然找不到让她感到有些不安",
        dialogueSpeakerPinyin = "Shǒujī tūrán zhǎobúdào ràng tā gǎndào yǒuxiē bù’ān",
        dialogueBlankIsFirst = false,
        wordChips = listOf("青春:qīngchūn", "校园:xiàoyuán", "洋溢:yángyì", "里:lǐ", "着:zhe", "处处:chùchù", "气息:qìxī", "春天:Chūntiān", "的:de"),
        correctAnswer = "春天,的,校园,里,处处,洋溢,着,青春,气息",
        audioToSpeak = "春天的校园里处处洋溢着青春气息"
    ),
    Exercise(
        id = "u229_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "手机突然找不到让她感到有些不安",
        targetPinyin = "Shǒujī tūrán zhǎobúdào ràng tā gǎndào yǒuxiē bù’ān",
        targetTranslation = "Ponsel mendadak tak ketemu membuatnya merasa agak gelisah.",
        sentenceWithBlank = "____ 突然 找不到 让 她 感到 有些 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("手机:Shǒujī", "不安:bù’ān", "突然:tūrán", "让:ràng"),
        correctAnswer = "手机,不安",
        audioToSpeak = "手机突然找不到让她感到有些不安"
    ),
    Exercise(
        id = "u229_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春天的校园里处处洋溢着青春气息",
        targetPinyin = "Chūntiān de xiàoyuán lǐ chùchù yángyì zhe qīngchūn qìxī",
        targetTranslation = "Di kampus musim semi di mana-mana terasa suasana muda.",
        sentenceWithBlank = "____ 的 校园 里 处处 洋溢 着 青春 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春天:Chūntiān", "气息:qìxī", "青春:qīngchūn", "校园:xiàoyuán"),
        correctAnswer = "春天,气息",
        audioToSpeak = "春天的校园里处处洋溢着青春气息"
    ),
    Exercise(
        id = "u229_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不安",
        targetPinyin = "bù’ān",
        targetTranslation = "gelisah / tidak tenang",
        correctAnswer = "gelisah / tidak tenang",
        audioToSpeak = "不安",
        pictureOptions = listOf(
            PictureOption("u229_s6_p1_opt1_1", "gelisah / tidak tenang", "", R.drawable.art_emotion_worry, true),
            PictureOption("u229_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u229_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u229_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u229_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "处处",
        targetPinyin = "chùchù",
        targetTranslation = "di mana-mana / di segala hal",
        correctAnswer = "di mana-mana / di segala hal",
        audioToSpeak = "处处",
        pictureOptions = listOf(
            PictureOption("u229_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u229_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u229_s6_p1_opt2_1", "di mana-mana / di segala hal", "", R.drawable.art_rel_care, true),
            PictureOption("u229_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u229_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "偷偷",
        targetPinyin = "tōutōu",
        targetTranslation = "diam-diam",
        correctAnswer = "diam-diam",
        audioToSpeak = "偷偷",
        pictureOptions = listOf(
            PictureOption("u229_s6_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u229_s6_p1_q3_pc1_opt4", "diam-diam", "", R.drawable.art_expr_shh_quiet, true),
            PictureOption("u229_s6_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u229_s6_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u229_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u229_s6_p1_m3_1", "不安", "bù’ān", "gelisah / tidak tenang"),
            MatchPairItem("u229_s6_p1_m3_2", "处处", "chùchù", "di mana-mana / di segala hal"),
            MatchPairItem("u229_s6_p1_m3_3", "偷偷", "tōutōu", "diam-diam")
        )
    ),

    Exercise(
        id = "u229_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gelisah / tidak tenang",
        sentenceWithBlank = "不安 (________)",
        targetHanzi = "不安",
        targetPinyin = "bù’ān",
        correctAnswer = "buan",
        keyboardKeys = listOf("b", "u", "a", "n", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "不安"
    ),

    Exercise(
        id = "u229_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di mana-mana / di segala hal",
        sentenceWithBlank = "处处 (________)",
        targetHanzi = "处处",
        targetPinyin = "chùchù",
        correctAnswer = "chuchu",
        keyboardKeys = listOf("c", "h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "处处"
    ),

    Exercise(
        id = "u229_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手机 突然 找不到 让 她 感到 有些 不安",
        targetPinyin = "Shǒujī tūrán zhǎobúdào ràng tā gǎndào yǒuxiē bù’ān",
        targetTranslation = "Ponsel mendadak tak ketemu membuatnya merasa agak gelisah.",
        correctAnswer = "Ponsel mendadak tak ketemu membuatnya merasa agak gelisah.",
        audioToSpeak = "手机突然找不到让她感到有些不安",
        options = listOf(
            "Ponsel mendadak tak ketemu membuatnya merasa agak gelisah.",
            "Saat naik mobil harap kenakan sabuk pengaman sepanjang perjalanan.",
            "Pagi hari perahu nelayan pulang penuh muatan berlabuh di dermaga.",
            "Pemandu menjelaskan dengan ramah sepanjang tur membuat kami dapat banyak ilmu."
        )
    ),

    Exercise(
        id = "u229_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "春天 的 校园 里 处处 洋溢 着 青春 气息",
        targetPinyin = "Chūntiān de xiàoyuán lǐ chùchù yángyì zhe qīngchūn qìxī",
        targetTranslation = "Di kampus musim semi di mana-mana terasa suasana muda.",
        correctAnswer = "Di kampus musim semi di mana-mana terasa suasana muda.",
        illustrationRes = 0,
        audioToSpeak = "春天的校园里处处洋溢着青春气息",
        options = listOf(
            "Di kampus musim semi di mana-mana terasa suasana muda.",
            "Ponsel mendadak tak ketemu membuatnya merasa agak gelisah.",
            "Demi memberi kejutan ibu saya diam-diam menyiapkan kue ulang tahun.",
            "Dia selalu memikirkan orang lain di segala hal, sangat disukai semua."
        )
    ),

    Exercise(
        id = "u229_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ponsel mendadak tak ketemu membuatnya merasa agak gelisah.",
        targetHanzi = "手机 突然 找不到 让 她 感到 有些 不安",
        targetPinyin = "Shǒujī tūrán zhǎobúdào ràng tā gǎndào yǒuxiē bù’ān",
        wordChips = listOf("突然:tūrán", "让:ràng", "她:tā", "有些:yǒuxiē", "手机:Shǒujī", "找不到:zhǎobúdào", "感到:gǎndào", "不安:bù’ān"),
        correctAnswer = "手机,突然,找不到,让,她,感到,有些,不安",
        illustrationRes = 0,
        audioToSpeak = "手机突然找不到让她感到有些不安"
    ),

    Exercise(
        id = "u229_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di kampus musim semi di mana-mana terasa suasana muda.",
        targetHanzi = "春天 的 校园 里 处处 洋溢 着 青春 气息",
        targetPinyin = "Chūntiān de xiàoyuán lǐ chùchù yángyì zhe qīngchūn qìxī",
        wordChips = listOf("青春:qīngchūn", "校园:xiàoyuán", "洋溢:yángyì", "里:lǐ", "着:zhe", "处处:chùchù", "气息:qìxī", "春天:Chūntiān", "的:de"),
        correctAnswer = "春天,的,校园,里,处处,洋溢,着,青春,气息",
        audioToSpeak = "春天的校园里处处洋溢着青春气息"
    )
)

val bab229Stage6Part2Exercises = listOf(
    Exercise(
        id = "u229_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "处处",
        targetPinyin = "chùchù",
        targetTranslation = "di mana-mana / di segala hal",
        correctAnswer = "di mana-mana / di segala hal",
        audioToSpeak = "处处",
        pictureOptions = listOf(
            PictureOption("u229_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u229_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u229_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u229_s6_p2_opt1_1", "di mana-mana / di segala hal", "", R.drawable.art_rel_neighbor, true)
        )
    ),

    Exercise(
        id = "u229_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "偷偷",
        targetPinyin = "tōutōu",
        targetTranslation = "diam-diam",
        correctAnswer = "diam-diam",
        audioToSpeak = "偷偷",
        pictureOptions = listOf(
            PictureOption("u229_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u229_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u229_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u229_s6_p2_opt2_1", "diam-diam", "", R.drawable.art_expr_shh_quiet, true)
        )
    ),

    Exercise(
        id = "u229_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不安",
        targetPinyin = "bù’ān",
        targetTranslation = "gelisah / tidak tenang",
        correctAnswer = "gelisah / tidak tenang",
        audioToSpeak = "不安",
        pictureOptions = listOf(
            PictureOption("u229_s6_p2_q3_pc1_opt3", "gelisah / tidak tenang", "", R.drawable.art_emotion_worry, true),
            PictureOption("u229_s6_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u229_s6_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u229_s6_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u229_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u229_s6_p2_m3_1", "不安", "bù’ān", "gelisah / tidak tenang"),
            MatchPairItem("u229_s6_p2_m3_2", "处处", "chùchù", "di mana-mana / di segala hal"),
            MatchPairItem("u229_s6_p2_m3_3", "偷偷", "tōutōu", "diam-diam")
        )
    ),

    Exercise(
        id = "u229_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di mana-mana / di segala hal",
        sentenceWithBlank = "处处 (________)",
        targetHanzi = "处处",
        targetPinyin = "chùchù",
        correctAnswer = "chuchu",
        keyboardKeys = listOf("c", "h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "处处"
    ),

    Exercise(
        id = "u229_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "diam-diam",
        sentenceWithBlank = "偷偷 (________)",
        targetHanzi = "偷偷",
        targetPinyin = "tōutōu",
        correctAnswer = "toutou",
        keyboardKeys = listOf("t", "o", "u", "a", "e", "i", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "偷偷"
    ),

    Exercise(
        id = "u229_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 给 妈妈 惊喜 我 偷偷 准备 了 生日 蛋糕",
        targetPinyin = "Wèile gěi māma jīngxǐ wǒ tōutōu zhǔnbèi le shēngrì dàngāo",
        targetTranslation = "Demi memberi kejutan ibu saya diam-diam menyiapkan kue ulang tahun.",
        correctAnswer = "Demi memberi kejutan ibu saya diam-diam menyiapkan kue ulang tahun.",
        audioToSpeak = "为了给妈妈惊喜我偷偷准备了生日蛋糕",
        options = listOf(
            "Demi memberi kejutan ibu saya diam-diam menyiapkan kue ulang tahun.",
            "Pagi hari perahu nelayan pulang penuh muatan berlabuh di dermaga.",
            "Pemandu menjelaskan dengan ramah sepanjang tur membuat kami dapat banyak ilmu.",
            "Menyimpan uang deposito di bank bisa memperoleh bunga tertentu."
        )
    ),

    Exercise(
        id = "u229_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 处处 为 别人 着想 很 受 大家 喜爱",
        targetPinyin = "Tā chùchù wèi biérén zhuóxiǎng hěn shòu dàjiā xǐ’ài",
        targetTranslation = "Dia selalu memikirkan orang lain di segala hal, sangat disukai semua.",
        correctAnswer = "Dia selalu memikirkan orang lain di segala hal, sangat disukai semua.",
        illustrationRes = 0,
        audioToSpeak = "她处处为别人着想很受大家喜爱",
        options = listOf(
            "Dia selalu memikirkan orang lain di segala hal, sangat disukai semua.",
            "Di kampus musim semi di mana-mana terasa suasana muda.",
            "Demi memberi kejutan ibu saya diam-diam menyiapkan kue ulang tahun.",
            "Syal wol ini sangat lembut dan nyaman disentuh."
        )
    ),

    Exercise(
        id = "u229_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Demi memberi kejutan ibu saya diam-diam menyiapkan kue ulang tahun.",
        targetHanzi = "为了 给 妈妈 惊喜 我 偷偷 准备 了 生日 蛋糕",
        targetPinyin = "Wèile gěi māma jīngxǐ wǒ tōutōu zhǔnbèi le shēngrì dàngāo",
        wordChips = listOf("了:le", "惊喜:jīngxǐ", "为了:Wèile", "妈妈:māma", "偷偷:tōutōu", "蛋糕:dàngāo", "我:wǒ", "生日:shēngrì", "给:gěi", "准备:zhǔnbèi"),
        correctAnswer = "为了,给,妈妈,惊喜,我,偷偷,准备,了,生日,蛋糕",
        illustrationRes = 0,
        audioToSpeak = "为了给妈妈惊喜我偷偷准备了生日蛋糕"
    ),

    Exercise(
        id = "u229_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia selalu memikirkan orang lain di segala hal, sangat disukai semua.",
        targetHanzi = "她 处处 为 别人 着想 很 受 大家 喜爱",
        targetPinyin = "Tā chùchù wèi biérén zhuóxiǎng hěn shòu dàjiā xǐ’ài",
        wordChips = listOf("她:Tā", "很:hěn", "着想:zhuóxiǎng", "别人:biérén", "受:shòu", "喜爱:xǐ’ài", "大家:dàjiā", "为:wèi", "处处:chùchù"),
        correctAnswer = "她,处处,为,别人,着想,很,受,大家,喜爱",
        audioToSpeak = "她处处为别人着想很受大家喜爱"
    )
)
