package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab212Stage4Part1Exercises = listOf(
    Exercise(
        id = "u212_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "保持好奇心坚持终身学习非常重要",
        targetPinyin = "Bǎochí hàoqíxīn jiānchí zhōngshēn xuéxí fēicháng zhòngyào",
        targetTranslation = "Menjaga rasa ingin tahu dan belajar seumur hidup sangat penting.",
        dialogueSpeakerText = "跑完五公里我出了一身汗很痛快",
        dialogueSpeakerPinyin = "Pǎo wán wǔ gōnglǐ wǒ chūle yìshēn hàn hěn tòngkuài",
        dialogueBlankIsFirst = true,
        wordChips = listOf("坚持:jiānchí", "非常:fēicháng", "终身:zhōngshēn", "好奇心:hàoqíxīn", "保持:Bǎochí", "学习:xuéxí", "重要:zhòngyào"),
        correctAnswer = "保持,好奇心,坚持,终身,学习,非常,重要",
        audioToSpeak = "保持好奇心坚持终身学习非常重要"
    ),
    Exercise(
        id = "u212_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "跑完五公里我出了一身汗很痛快",
        targetPinyin = "Pǎo wán wǔ gōnglǐ wǒ chūle yìshēn hàn hěn tòngkuài",
        targetTranslation = "Selesai lari lima km saya berkeringat sekujur tubuh, lega sekali.",
        dialogueSpeakerText = "保持好奇心坚持终身学习非常重要",
        dialogueSpeakerPinyin = "Bǎochí hàoqíxīn jiānchí zhōngshēn xuéxí fēicháng zhòngyào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("跑:Pǎo", "痛快:tòngkuài", "我:wǒ", "公里:gōnglǐ", "很:hěn", "汗:hàn", "五:wǔ", "一身:yìshēn", "完:wán", "出了:chūle"),
        correctAnswer = "跑,完,五,公里,我,出了,一身,汗,很,痛快",
        audioToSpeak = "跑完五公里我出了一身汗很痛快"
    ),
    Exercise(
        id = "u212_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "保持好奇心坚持终身学习非常重要",
        targetPinyin = "Bǎochí hàoqíxīn jiānchí zhōngshēn xuéxí fēicháng zhòngyào",
        targetTranslation = "Menjaga rasa ingin tahu dan belajar seumur hidup sangat penting.",
        sentenceWithBlank = "____ 好奇心 坚持 终身 学习 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("保持:Bǎochí", "重要:zhòngyào", "坚持:jiānchí", "非常:fēicháng"),
        correctAnswer = "保持,重要",
        audioToSpeak = "保持好奇心坚持终身学习非常重要"
    ),
    Exercise(
        id = "u212_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "跑完五公里我出了一身汗很痛快",
        targetPinyin = "Pǎo wán wǔ gōnglǐ wǒ chūle yìshēn hàn hěn tòngkuài",
        targetTranslation = "Selesai lari lima km saya berkeringat sekujur tubuh, lega sekali.",
        sentenceWithBlank = "____ 完 五 公里 我 出了 一身 汗 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("跑:Pǎo", "痛快:tòngkuài", "我:wǒ", "公里:gōnglǐ"),
        correctAnswer = "跑,痛快",
        audioToSpeak = "跑完五公里我出了一身汗很痛快"
    ),
    Exercise(
        id = "u212_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "终身",
        targetPinyin = "zhōngshēn",
        targetTranslation = "seumur hidup",
        correctAnswer = "seumur hidup",
        audioToSpeak = "终身",
        pictureOptions = listOf(
            PictureOption("u212_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u212_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u212_s4_p1_opt1_1", "seumur hidup", "", R.drawable.art_calendar_clock, true),
            PictureOption("u212_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u212_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一身",
        targetPinyin = "yìshēn",
        targetTranslation = "sekujur tubuh / satu setel",
        correctAnswer = "sekujur tubuh / satu setel",
        audioToSpeak = "一身",
        pictureOptions = listOf(
            PictureOption("u212_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u212_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u212_s4_p1_opt2_1", "sekujur tubuh / satu setel", "", R.drawable.art_med_healthy, true),
            PictureOption("u212_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u212_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本身",
        targetPinyin = "běnshēn",
        targetTranslation = "itu sendiri",
        correctAnswer = "itu sendiri",
        audioToSpeak = "本身",
        pictureOptions = listOf(
            PictureOption("u212_s4_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u212_s4_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u212_s4_p1_q3_pc1_opt3", "itu sendiri", "", R.drawable.art_med_healthy, true),
            PictureOption("u212_s4_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u212_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u212_s4_p1_m3_1", "终身", "zhōngshēn", "seumur hidup"),
            MatchPairItem("u212_s4_p1_m3_2", "一身", "yìshēn", "sekujur tubuh / satu setel"),
            MatchPairItem("u212_s4_p1_m3_3", "本身", "běnshēn", "itu sendiri")
        )
    ),

    Exercise(
        id = "u212_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seumur hidup",
        sentenceWithBlank = "终身 (________)",
        targetHanzi = "终身",
        targetPinyin = "zhōngshēn",
        correctAnswer = "zhongshen",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "s", "e", "a", "i", "u", "t", "l"),
        audioToSpeak = "终身"
    ),

    Exercise(
        id = "u212_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sekujur tubuh / satu setel",
        sentenceWithBlank = "一身 (________)",
        targetHanzi = "一身",
        targetPinyin = "yìshēn",
        correctAnswer = "yishen",
        keyboardKeys = listOf("y", "i", "s", "h", "e", "n", "a", "o", "u", "g", "t", "l"),
        audioToSpeak = "一身"
    ),

    Exercise(
        id = "u212_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保持 好奇心 坚持 终身 学习 非常 重要",
        targetPinyin = "Bǎochí hàoqíxīn jiānchí zhōngshēn xuéxí fēicháng zhòngyào",
        targetTranslation = "Menjaga rasa ingin tahu dan belajar seumur hidup sangat penting.",
        correctAnswer = "Menjaga rasa ingin tahu dan belajar seumur hidup sangat penting.",
        audioToSpeak = "保持好奇心坚持终身学习非常重要",
        options = listOf(
            "Menjaga rasa ingin tahu dan belajar seumur hidup sangat penting.",
            "Di mata saya ayah adalah teladan terbaik.",
            "Harapan terbesar saya tahun ini adalah mengajak orang tua berwisata.",
            "Semoga harapan ulang tahunmu segera terwujud."
        )
    ),

    Exercise(
        id = "u212_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "跑 完 五 公里 我 出了 一身 汗 很 痛快",
        targetPinyin = "Pǎo wán wǔ gōnglǐ wǒ chūle yìshēn hàn hěn tòngkuài",
        targetTranslation = "Selesai lari lima km saya berkeringat sekujur tubuh, lega sekali.",
        correctAnswer = "Selesai lari lima km saya berkeringat sekujur tubuh, lega sekali.",
        illustrationRes = 0,
        audioToSpeak = "跑完五公里我出了一身汗很痛快",
        options = listOf(
            "Selesai lari lima km saya berkeringat sekujur tubuh, lega sekali.",
            "Nasihat guru bermanfaat bagiku seumur hidup.",
            "Kuitansi sangat penting, harap simpan dengan baik.",
            "Saat mengulas pelajaran fokus perkuat bagian yang masih lemah."
        )
    ),

    Exercise(
        id = "u212_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menjaga rasa ingin tahu dan belajar seumur hidup sangat penting.",
        targetHanzi = "保持 好奇心 坚持 终身 学习 非常 重要",
        targetPinyin = "Bǎochí hàoqíxīn jiānchí zhōngshēn xuéxí fēicháng zhòngyào",
        wordChips = listOf("坚持:jiānchí", "非常:fēicháng", "终身:zhōngshēn", "好奇心:hàoqíxīn", "保持:Bǎochí", "学习:xuéxí", "重要:zhòngyào"),
        correctAnswer = "保持,好奇心,坚持,终身,学习,非常,重要",
        illustrationRes = 0,
        audioToSpeak = "保持好奇心坚持终身学习非常重要"
    ),

    Exercise(
        id = "u212_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selesai lari lima km saya berkeringat sekujur tubuh, lega sekali.",
        targetHanzi = "跑 完 五 公里 我 出了 一身 汗 很 痛快",
        targetPinyin = "Pǎo wán wǔ gōnglǐ wǒ chūle yìshēn hàn hěn tòngkuài",
        wordChips = listOf("跑:Pǎo", "痛快:tòngkuài", "我:wǒ", "公里:gōnglǐ", "很:hěn", "汗:hàn", "五:wǔ", "一身:yìshēn", "完:wán", "出了:chūle"),
        correctAnswer = "跑,完,五,公里,我,出了,一身,汗,很,痛快",
        audioToSpeak = "跑完五公里我出了一身汗很痛快"
    )
)

val bab212Stage4Part2Exercises = listOf(
    Exercise(
        id = "u212_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一身",
        targetPinyin = "yìshēn",
        targetTranslation = "sekujur tubuh / satu setel",
        correctAnswer = "sekujur tubuh / satu setel",
        audioToSpeak = "一身",
        pictureOptions = listOf(
            PictureOption("u212_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u212_s4_p2_opt1_1", "sekujur tubuh / satu setel", "", R.drawable.art_med_healthy, true),
            PictureOption("u212_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u212_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u212_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本身",
        targetPinyin = "běnshēn",
        targetTranslation = "itu sendiri",
        correctAnswer = "itu sendiri",
        audioToSpeak = "本身",
        pictureOptions = listOf(
            PictureOption("u212_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u212_s4_p2_opt2_1", "itu sendiri", "", R.drawable.art_med_healthy, true),
            PictureOption("u212_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u212_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u212_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "终身",
        targetPinyin = "zhōngshēn",
        targetTranslation = "seumur hidup",
        correctAnswer = "seumur hidup",
        audioToSpeak = "终身",
        pictureOptions = listOf(
            PictureOption("u212_s4_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u212_s4_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u212_s4_p2_q3_pc1_opt4", "seumur hidup", "", R.drawable.art_calendar_clock, true),
            PictureOption("u212_s4_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u212_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u212_s4_p2_m3_1", "终身", "zhōngshēn", "seumur hidup"),
            MatchPairItem("u212_s4_p2_m3_2", "一身", "yìshēn", "sekujur tubuh / satu setel"),
            MatchPairItem("u212_s4_p2_m3_3", "本身", "běnshēn", "itu sendiri")
        )
    ),

    Exercise(
        id = "u212_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sekujur tubuh / satu setel",
        sentenceWithBlank = "一身 (________)",
        targetHanzi = "一身",
        targetPinyin = "yìshēn",
        correctAnswer = "yishen",
        keyboardKeys = listOf("y", "i", "s", "h", "e", "n", "a", "o", "u", "g", "t", "l"),
        audioToSpeak = "一身"
    ),

    Exercise(
        id = "u212_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "itu sendiri",
        sentenceWithBlank = "本身 (________)",
        targetHanzi = "本身",
        targetPinyin = "běnshēn",
        correctAnswer = "benshen",
        keyboardKeys = listOf("b", "e", "n", "s", "h", "a", "i", "o", "u", "g", "t", "l"),
        audioToSpeak = "本身"
    ),

    Exercise(
        id = "u212_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 想法 本身 很 好 只是 执行 起来 有点 难",
        targetPinyin = "Zhège xiǎngfǎ běnshēn hěn hǎo zhǐshì zhíxíng qǐlái yǒudiǎn nán",
        targetTranslation = "Ide ini sendiri bagus, hanya pelaksanaannya agak sulit.",
        correctAnswer = "Ide ini sendiri bagus, hanya pelaksanaannya agak sulit.",
        audioToSpeak = "这个想法本身很好只是执行起来有点难",
        options = listOf(
            "Ide ini sendiri bagus, hanya pelaksanaannya agak sulit.",
            "Harapan terbesar saya tahun ini adalah mengajak orang tua berwisata.",
            "Semoga harapan ulang tahunmu segera terwujud.",
            "Menjaga rasa ingin tahu dan belajar seumur hidup sangat penting."
        )
    ),

    Exercise(
        id = "u212_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 教 给 我 的 道理 让 我 受益 终身",
        targetPinyin = "Lǎoshī jiāo gěi wǒ de dàolǐ ràng wǒ shòuyì zhōngshēn",
        targetTranslation = "Nasihat guru bermanfaat bagiku seumur hidup.",
        correctAnswer = "Nasihat guru bermanfaat bagiku seumur hidup.",
        illustrationRes = 0,
        audioToSpeak = "老师教给我的道理让我受益终身",
        options = listOf(
            "Nasihat guru bermanfaat bagiku seumur hidup.",
            "Kuitansi sangat penting, harap simpan dengan baik.",
            "Saat mengulas pelajaran fokus perkuat bagian yang masih lemah.",
            "Setelah mabuk kendaraan dia merasa pusing dan agak mual."
        )
    ),

    Exercise(
        id = "u212_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ide ini sendiri bagus, hanya pelaksanaannya agak sulit.",
        targetHanzi = "这个 想法 本身 很 好 只是 执行 起来 有点 难",
        targetPinyin = "Zhège xiǎngfǎ běnshēn hěn hǎo zhǐshì zhíxíng qǐlái yǒudiǎn nán",
        wordChips = listOf("好:hǎo", "有点:yǒudiǎn", "这个:Zhège", "本身:běnshēn", "起来:qǐlái", "难:nán", "执行:zhíxíng", "想法:xiǎngfǎ", "只是:zhǐshì", "很:hěn"),
        correctAnswer = "这个,想法,本身,很,好,只是,执行,起来,有点,难",
        illustrationRes = 0,
        audioToSpeak = "这个想法本身很好只是执行起来有点难"
    ),

    Exercise(
        id = "u212_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Nasihat guru bermanfaat bagiku seumur hidup.",
        targetHanzi = "老师 教 给 我 的 道理 让 我 受益 终身",
        targetPinyin = "Lǎoshī jiāo gěi wǒ de dàolǐ ràng wǒ shòuyì zhōngshēn",
        wordChips = listOf("我:wǒ", "老师:Lǎoshī", "的:de", "我:wǒ", "给:gěi", "受益:shòuyì", "教:jiāo", "终身:zhōngshēn", "让:ràng", "道理:dàolǐ"),
        correctAnswer = "老师,教,给,我,的,道理,让,我,受益,终身",
        audioToSpeak = "老师教给我的道理让我受益终身"
    )
)
