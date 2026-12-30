package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab195Stage7Part1Exercises = listOf(
    Exercise(
        id = "u195_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公交车上我给一位老太太让了座",
        targetPinyin = "Gōngjiāochē shàng wǒ gěi yí wèi lǎotàitai ràng le zuò",
        targetTranslation = "Di bus saya memberi tempat duduk pada seorang nenek.",
        dialogueSpeakerText = "他狠下心戒掉了抽烟",
        dialogueSpeakerPinyin = "Tā hěn xiàxīn jiè diào le chōuyān",
        dialogueBlankIsFirst = true,
        wordChips = listOf("让:ràng", "给:gěi", "我:wǒ", "了:le", "老太太:lǎotàitai", "位:wèi", "座:zuò", "一:yí", "公交车:Gōngjiāochē", "上:shàng"),
        correctAnswer = "公交车,上,我,给,一,位,老太太,让,了,座",
        audioToSpeak = "公交车上我给一位老太太让了座"
    ),
    Exercise(
        id = "u195_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他狠下心戒掉了抽烟",
        targetPinyin = "Tā hěn xiàxīn jiè diào le chōuyān",
        targetTranslation = "Dia bertekad tegas berhenti merokok.",
        dialogueSpeakerText = "公交车上我给一位老太太让了座",
        dialogueSpeakerPinyin = "Gōngjiāochē shàng wǒ gěi yí wèi lǎotàitai ràng le zuò",
        dialogueBlankIsFirst = false,
        wordChips = listOf("下心:xiàxīn", "掉:diào", "戒:jiè", "狠:hěn", "他:Tā", "了:le", "抽烟:chōuyān"),
        correctAnswer = "他,狠,下心,戒,掉,了,抽烟",
        audioToSpeak = "他狠下心戒掉了抽烟"
    ),
    Exercise(
        id = "u195_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公交车上我给一位老太太让了座",
        targetPinyin = "Gōngjiāochē shàng wǒ gěi yí wèi lǎotàitai ràng le zuò",
        targetTranslation = "Di bus saya memberi tempat duduk pada seorang nenek.",
        sentenceWithBlank = "____ 上 我 给 一 位 老太太 让 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公交车:Gōngjiāochē", "座:zuò", "让:ràng", "给:gěi"),
        correctAnswer = "公交车,座",
        audioToSpeak = "公交车上我给一位老太太让了座"
    ),
    Exercise(
        id = "u195_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他狠下心戒掉了抽烟",
        targetPinyin = "Tā hěn xiàxīn jiè diào le chōuyān",
        targetTranslation = "Dia bertekad tegas berhenti merokok.",
        sentenceWithBlank = "____ 狠 下心 戒 掉 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "抽烟:chōuyān", "下心:xiàxīn", "掉:diào"),
        correctAnswer = "他,抽烟",
        audioToSpeak = "他狠下心戒掉了抽烟"
    ),
    Exercise(
        id = "u195_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老太太",
        targetPinyin = "lǎotàitai",
        targetTranslation = "nenek / ibu tua",
        correctAnswer = "nenek / ibu tua",
        audioToSpeak = "老太太",
        pictureOptions = listOf(
            PictureOption("u195_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u195_s7_p1_opt1_1", "nenek / ibu tua", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u195_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u195_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u195_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "狠",
        targetPinyin = "hěn",
        targetTranslation = "tegas / tega / kejam",
        correctAnswer = "tegas / tega / kejam",
        audioToSpeak = "狠",
        pictureOptions = listOf(
            PictureOption("u195_s7_p1_opt2_1", "tegas / tega / kejam", "", R.drawable.art_time_clock, true),
            PictureOption("u195_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u195_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u195_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u195_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u195_s7_p1_m3_1", "老太太", "lǎotàitai", "nenek / ibu tua"),
            MatchPairItem("u195_s7_p1_m3_2", "狠", "hěn", "tegas / tega / kejam")
        )
    ),

    Exercise(
        id = "u195_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nenek / ibu tua",
        sentenceWithBlank = "老太太 (________)",
        targetHanzi = "老太太",
        targetPinyin = "lǎotàitai",
        correctAnswer = "laotaitai",
        keyboardKeys = listOf("l", "a", "o", "t", "i", "e", "u", "n", "g", "h", "s", "m"),
        audioToSpeak = "老太太"
    ),

    Exercise(
        id = "u195_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tegas / tega / kejam",
        sentenceWithBlank = "狠 (________)",
        targetHanzi = "狠",
        targetPinyin = "hěn",
        correctAnswer = "hen",
        keyboardKeys = listOf("h", "e", "n", "a", "i", "o", "u", "g", "s", "t", "l", "m"),
        audioToSpeak = "狠"
    ),

    Exercise(
        id = "u195_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公交车 上 我 给 一 位 老太太 让 了 座",
        targetPinyin = "Gōngjiāochē shàng wǒ gěi yí wèi lǎotàitai ràng le zuò",
        targetTranslation = "Di bus saya memberi tempat duduk pada seorang nenek.",
        correctAnswer = "Di bus saya memberi tempat duduk pada seorang nenek.",
        audioToSpeak = "公交车上我给一位老太太让了座",
        options = listOf(
            "Di bus saya memberi tempat duduk pada seorang nenek.",
            "Meski jaraknya jauh tapi hati kita bersama.",
            "Dengan susah payah akhirnya saya dapat tiket konser.",
            "Laporan ini menyangkut isi dari berbagai bidang."
        )
    ),

    Exercise(
        id = "u195_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 狠 下心 戒 掉 了 抽烟",
        targetPinyin = "Tā hěn xiàxīn jiè diào le chōuyān",
        targetTranslation = "Dia bertekad tegas berhenti merokok.",
        correctAnswer = "Dia bertekad tegas berhenti merokok.",
        illustrationRes = 0,
        audioToSpeak = "他狠下心戒掉了抽烟",
        options = listOf(
            "Dia bertekad tegas berhenti merokok.",
            "Kami berpamitan pada guru dengan hati penuh syukur.",
            "Di bus saya memberi tempat duduk pada seorang nenek.",
            "Senyuman nenek itu sangat ramah dan hangat."
        )
    ),

    Exercise(
        id = "u195_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di bus saya memberi tempat duduk pada seorang nenek.",
        targetHanzi = "公交车 上 我 给 一 位 老太太 让 了 座",
        targetPinyin = "Gōngjiāochē shàng wǒ gěi yí wèi lǎotàitai ràng le zuò",
        wordChips = listOf("让:ràng", "给:gěi", "我:wǒ", "了:le", "老太太:lǎotàitai", "位:wèi", "座:zuò", "一:yí", "公交车:Gōngjiāochē", "上:shàng"),
        correctAnswer = "公交车,上,我,给,一,位,老太太,让,了,座",
        illustrationRes = 0,
        audioToSpeak = "公交车上我给一位老太太让了座"
    ),

    Exercise(
        id = "u195_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia bertekad tegas berhenti merokok.",
        targetHanzi = "他 狠 下心 戒 掉 了 抽烟",
        targetPinyin = "Tā hěn xiàxīn jiè diào le chōuyān",
        wordChips = listOf("下心:xiàxīn", "掉:diào", "戒:jiè", "狠:hěn", "他:Tā", "了:le", "抽烟:chōuyān"),
        correctAnswer = "他,狠,下心,戒,掉,了,抽烟",
        audioToSpeak = "他狠下心戒掉了抽烟"
    )
)

val bab195Stage7Part2Exercises = listOf(
    Exercise(
        id = "u195_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "狠",
        targetPinyin = "hěn",
        targetTranslation = "tegas / tega / kejam",
        correctAnswer = "tegas / tega / kejam",
        audioToSpeak = "狠",
        pictureOptions = listOf(
            PictureOption("u195_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u195_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u195_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u195_s7_p2_opt1_1", "tegas / tega / kejam", "", R.drawable.art_time_clock, true)
        )
    ),

    Exercise(
        id = "u195_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老太太",
        targetPinyin = "lǎotàitai",
        targetTranslation = "nenek / ibu tua",
        correctAnswer = "nenek / ibu tua",
        audioToSpeak = "老太太",
        pictureOptions = listOf(
            PictureOption("u195_s7_p2_q2_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u195_s7_p2_q2_pc1_opt1", "nenek / ibu tua", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u195_s7_p2_q2_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u195_s7_p2_q2_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u195_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u195_s7_p2_m2_1", "老太太", "lǎotàitai", "nenek / ibu tua"),
            MatchPairItem("u195_s7_p2_m2_2", "狠", "hěn", "tegas / tega / kejam")
        )
    ),

    Exercise(
        id = "u195_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tegas / tega / kejam",
        sentenceWithBlank = "狠 (________)",
        targetHanzi = "狠",
        targetPinyin = "hěn",
        correctAnswer = "hen",
        keyboardKeys = listOf("h", "e", "n", "a", "i", "o", "u", "g", "s", "t", "l", "m"),
        audioToSpeak = "狠"
    ),

    Exercise(
        id = "u195_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 位 老太太 的 笑容 特别 慈祥",
        targetPinyin = "Nà wèi lǎotàitai de xiàoróng tèbié cíxiáng",
        targetTranslation = "Senyuman nenek itu sangat ramah dan hangat.",
        correctAnswer = "Senyuman nenek itu sangat ramah dan hangat.",
        audioToSpeak = "那位老太太的笑容特别慈祥",
        options = listOf(
            "Senyuman nenek itu sangat ramah dan hangat.",
            "Dengan susah payah akhirnya saya dapat tiket konser.",
            "Laporan ini menyangkut isi dari berbagai bidang.",
            "Untungnya gempa kali ini tidak menimbulkan korban jiwa."
        )
    ),

    Exercise(
        id = "u195_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "别 对 自己 太 狠 偶尔 也 要 放松",
        targetPinyin = "Bié duì zìjǐ tài hěn ǒu’ěr yě yào fàngsōng",
        targetTranslation = "Jangan terlalu keras pada diri sendiri, sesekali santailah.",
        correctAnswer = "Jangan terlalu keras pada diri sendiri, sesekali santailah.",
        illustrationRes = 0,
        audioToSpeak = "别对自己太狠偶尔也要放松",
        options = listOf(
            "Jangan terlalu keras pada diri sendiri, sesekali santailah.",
            "Di bus saya memberi tempat duduk pada seorang nenek.",
            "Dia bertekad tegas berhenti merokok.",
            "Senyuman nenek itu sangat ramah dan hangat."
        )
    ),

    Exercise(
        id = "u195_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Senyuman nenek itu sangat ramah dan hangat.",
        targetHanzi = "那 位 老太太 的 笑容 特别 慈祥",
        targetPinyin = "Nà wèi lǎotàitai de xiàoróng tèbié cíxiáng",
        wordChips = listOf("慈祥:cíxiáng", "笑容:xiàoróng", "那:Nà", "特别:tèbié", "老太太:lǎotàitai", "位:wèi", "的:de"),
        correctAnswer = "那,位,老太太,的,笑容,特别,慈祥",
        illustrationRes = 0,
        audioToSpeak = "那位老太太的笑容特别慈祥"
    ),

    Exercise(
        id = "u195_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan terlalu keras pada diri sendiri, sesekali santailah.",
        targetHanzi = "别 对 自己 太 狠 偶尔 也 要 放松",
        targetPinyin = "Bié duì zìjǐ tài hěn ǒu’ěr yě yào fàngsōng",
        wordChips = listOf("偶尔:ǒu’ěr", "狠:hěn", "要:yào", "太:tài", "自己:zìjǐ", "对:duì", "别:Bié", "也:yě", "放松:fàngsōng"),
        correctAnswer = "别,对,自己,太,狠,偶尔,也,要,放松",
        audioToSpeak = "别对自己太狠偶尔也要放松"
    )
)
