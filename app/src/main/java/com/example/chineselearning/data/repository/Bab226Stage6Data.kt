package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab226Stage6Part1Exercises = listOf(
    Exercise(
        id = "u226_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "找了半天钥匙总算在沙发缝里找到了",
        targetPinyin = "Zhǎo le bàntiān yàoshi zǒngsuàn zài shāfā fèng lǐ zhǎodào le",
        targetTranslation = "Mencari lama akhirnya kunci ketemu di sela sofa.",
        dialogueSpeakerText = "爷爷虽然上了岁数但身体依然很硬朗",
        dialogueSpeakerPinyin = "Yéye suīrán shàng le suìshu dàn shēntǐ yīrán hěn yìnglang",
        dialogueBlankIsFirst = true,
        wordChips = listOf("沙发:shāfā", "了:le", "总算:zǒngsuàn", "找到:zhǎodào", "钥匙:yàoshi", "里:lǐ", "缝:fèng", "了:le", "在:zài", "半天:bàntiān", "找:Zhǎo"),
        correctAnswer = "找,了,半天,钥匙,总算,在,沙发,缝,里,找到,了",
        audioToSpeak = "找了半天钥匙总算在沙发缝里找到了"
    ),
    Exercise(
        id = "u226_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爷爷虽然上了岁数但身体依然很硬朗",
        targetPinyin = "Yéye suīrán shàng le suìshu dàn shēntǐ yīrán hěn yìnglang",
        targetTranslation = "Kakek meski sudah lanjut usia tapi badannya tetap bugar.",
        dialogueSpeakerText = "找了半天钥匙总算在沙发缝里找到了",
        dialogueSpeakerPinyin = "Zhǎo le bàntiān yàoshi zǒngsuàn zài shāfā fèng lǐ zhǎodào le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("身体:shēntǐ", "虽然:suīrán", "硬朗:yìnglang", "很:hěn", "爷爷:Yéye", "了:le", "岁数:suìshu", "但:dàn", "依然:yīrán", "上:shàng"),
        correctAnswer = "爷爷,虽然,上,了,岁数,但,身体,依然,很,硬朗",
        audioToSpeak = "爷爷虽然上了岁数但身体依然很硬朗"
    ),
    Exercise(
        id = "u226_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "找了半天钥匙总算在沙发缝里找到了",
        targetPinyin = "Zhǎo le bàntiān yàoshi zǒngsuàn zài shāfā fèng lǐ zhǎodào le",
        targetTranslation = "Mencari lama akhirnya kunci ketemu di sela sofa.",
        sentenceWithBlank = "____ 了 半天 钥匙 总算 在 沙发 缝 里 找到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("找:Zhǎo", "了:le", "沙发:shāfā", "总算:zǒngsuàn"),
        correctAnswer = "找,了",
        audioToSpeak = "找了半天钥匙总算在沙发缝里找到了"
    ),
    Exercise(
        id = "u226_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爷爷虽然上了岁数但身体依然很硬朗",
        targetPinyin = "Yéye suīrán shàng le suìshu dàn shēntǐ yīrán hěn yìnglang",
        targetTranslation = "Kakek meski sudah lanjut usia tapi badannya tetap bugar.",
        sentenceWithBlank = "____ 虽然 上 了 岁数 但 身体 依然 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爷爷:Yéye", "硬朗:yìnglang", "身体:shēntǐ", "虽然:suīrán"),
        correctAnswer = "爷爷,硬朗",
        audioToSpeak = "爷爷虽然上了岁数但身体依然很硬朗"
    ),
    Exercise(
        id = "u226_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总算",
        targetPinyin = "zǒngsuàn",
        targetTranslation = "akhirnya (lega)",
        correctAnswer = "akhirnya (lega)",
        audioToSpeak = "总算",
        pictureOptions = listOf(
            PictureOption("u226_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u226_s6_p1_opt1_1", "akhirnya (lega)", "", R.drawable.art_target_goal, true),
            PictureOption("u226_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u226_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u226_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "岁数",
        targetPinyin = "suìshu",
        targetTranslation = "usia / umur",
        correctAnswer = "usia / umur",
        audioToSpeak = "岁数",
        pictureOptions = listOf(
            PictureOption("u226_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u226_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u226_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u226_s6_p1_opt2_1", "usia / umur", "", R.drawable.art_cal_week_cycle, true)
        )
    ),

    Exercise(
        id = "u226_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "呆",
        targetPinyin = "dāi",
        targetTranslation = "tinggal sebentar / melamun",
        correctAnswer = "tinggal sebentar / melamun",
        audioToSpeak = "呆",
        pictureOptions = listOf(
            PictureOption("u226_s6_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u226_s6_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u226_s6_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u226_s6_p1_q3_pc1_opt3", "tinggal sebentar / melamun", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u226_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u226_s6_p1_m3_1", "总算", "zǒngsuàn", "akhirnya (lega)"),
            MatchPairItem("u226_s6_p1_m3_2", "岁数", "suìshu", "usia / umur"),
            MatchPairItem("u226_s6_p1_m3_3", "呆", "dāi", "tinggal sebentar / melamun")
        )
    ),

    Exercise(
        id = "u226_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhirnya (lega)",
        sentenceWithBlank = "总算 (________)",
        targetHanzi = "总算",
        targetPinyin = "zǒngsuàn",
        correctAnswer = "zongsuan",
        keyboardKeys = listOf("z", "o", "n", "g", "s", "u", "a", "e", "i", "h", "t", "l"),
        audioToSpeak = "总算"
    ),

    Exercise(
        id = "u226_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "usia / umur",
        sentenceWithBlank = "岁数 (________)",
        targetHanzi = "岁数",
        targetPinyin = "suìshu",
        correctAnswer = "suishu",
        keyboardKeys = listOf("s", "u", "i", "h", "a", "e", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "岁数"
    ),

    Exercise(
        id = "u226_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "找 了 半天 钥匙 总算 在 沙发 缝 里 找到 了",
        targetPinyin = "Zhǎo le bàntiān yàoshi zǒngsuàn zài shāfā fèng lǐ zhǎodào le",
        targetTranslation = "Mencari lama akhirnya kunci ketemu di sela sofa.",
        correctAnswer = "Mencari lama akhirnya kunci ketemu di sela sofa.",
        audioToSpeak = "找了半天钥匙总算在沙发缝里找到了",
        options = listOf(
            "Mencari lama akhirnya kunci ketemu di sela sofa.",
            "Karena cuaca jadwal keberangkatan pesawat belum diumumkan.",
            "Saya belum pernah melihat pemandangan matahari terbit semegah ini.",
            "Dia tidak pernah menyerah pada mimpinya menjadi penulis."
        )
    ),

    Exercise(
        id = "u226_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爷爷 虽然 上 了 岁数 但 身体 依然 很 硬朗",
        targetPinyin = "Yéye suīrán shàng le suìshu dàn shēntǐ yīrán hěn yìnglang",
        targetTranslation = "Kakek meski sudah lanjut usia tapi badannya tetap bugar.",
        correctAnswer = "Kakek meski sudah lanjut usia tapi badannya tetap bugar.",
        illustrationRes = 0,
        audioToSpeak = "爷爷虽然上了岁数但身体依然很硬朗",
        options = listOf(
            "Kakek meski sudah lanjut usia tapi badannya tetap bugar.",
            "Mencari lama akhirnya kunci ketemu di sela sofa.",
            "Akhir pekan saya hanya ingin tinggal di rumah menonton film.",
            "Menunggu dua jam hujan akhirnya berhenti."
        )
    ),

    Exercise(
        id = "u226_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mencari lama akhirnya kunci ketemu di sela sofa.",
        targetHanzi = "找 了 半天 钥匙 总算 在 沙发 缝 里 找到 了",
        targetPinyin = "Zhǎo le bàntiān yàoshi zǒngsuàn zài shāfā fèng lǐ zhǎodào le",
        wordChips = listOf("沙发:shāfā", "了:le", "总算:zǒngsuàn", "找到:zhǎodào", "钥匙:yàoshi", "里:lǐ", "缝:fèng", "了:le", "在:zài", "半天:bàntiān", "找:Zhǎo"),
        correctAnswer = "找,了,半天,钥匙,总算,在,沙发,缝,里,找到,了",
        illustrationRes = 0,
        audioToSpeak = "找了半天钥匙总算在沙发缝里找到了"
    ),

    Exercise(
        id = "u226_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek meski sudah lanjut usia tapi badannya tetap bugar.",
        targetHanzi = "爷爷 虽然 上 了 岁数 但 身体 依然 很 硬朗",
        targetPinyin = "Yéye suīrán shàng le suìshu dàn shēntǐ yīrán hěn yìnglang",
        wordChips = listOf("身体:shēntǐ", "虽然:suīrán", "硬朗:yìnglang", "很:hěn", "爷爷:Yéye", "了:le", "岁数:suìshu", "但:dàn", "依然:yīrán", "上:shàng"),
        correctAnswer = "爷爷,虽然,上,了,岁数,但,身体,依然,很,硬朗",
        audioToSpeak = "爷爷虽然上了岁数但身体依然很硬朗"
    )
)

val bab226Stage6Part2Exercises = listOf(
    Exercise(
        id = "u226_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "岁数",
        targetPinyin = "suìshu",
        targetTranslation = "usia / umur",
        correctAnswer = "usia / umur",
        audioToSpeak = "岁数",
        pictureOptions = listOf(
            PictureOption("u226_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u226_s6_p2_opt1_1", "usia / umur", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u226_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u226_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u226_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "呆",
        targetPinyin = "dāi",
        targetTranslation = "tinggal sebentar / melamun",
        correctAnswer = "tinggal sebentar / melamun",
        audioToSpeak = "呆",
        pictureOptions = listOf(
            PictureOption("u226_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u226_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u226_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u226_s6_p2_opt2_1", "tinggal sebentar / melamun", "", R.drawable.art_time_clock, true)
        )
    ),

    Exercise(
        id = "u226_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总算",
        targetPinyin = "zǒngsuàn",
        targetTranslation = "akhirnya (lega)",
        correctAnswer = "akhirnya (lega)",
        audioToSpeak = "总算",
        pictureOptions = listOf(
            PictureOption("u226_s6_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u226_s6_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u226_s6_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u226_s6_p2_q3_pc1_opt3", "akhirnya (lega)", "", R.drawable.art_target_goal, true)
        )
    ),
    Exercise(
        id = "u226_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u226_s6_p2_m3_1", "总算", "zǒngsuàn", "akhirnya (lega)"),
            MatchPairItem("u226_s6_p2_m3_2", "岁数", "suìshu", "usia / umur"),
            MatchPairItem("u226_s6_p2_m3_3", "呆", "dāi", "tinggal sebentar / melamun")
        )
    ),

    Exercise(
        id = "u226_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "usia / umur",
        sentenceWithBlank = "岁数 (________)",
        targetHanzi = "岁数",
        targetPinyin = "suìshu",
        correctAnswer = "suishu",
        keyboardKeys = listOf("s", "u", "i", "h", "a", "e", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "岁数"
    ),

    Exercise(
        id = "u226_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tinggal sebentar / melamun",
        sentenceWithBlank = "呆 (________)",
        targetHanzi = "呆",
        targetPinyin = "dāi",
        correctAnswer = "dai",
        keyboardKeys = listOf("d", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "呆"
    ),

    Exercise(
        id = "u226_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我 只 想 呆 在 家里 看看 电影",
        targetPinyin = "Zhōumò wǒ zhǐ xiǎng dāi zài jiālǐ kànkan diànyǐng",
        targetTranslation = "Akhir pekan saya hanya ingin tinggal di rumah menonton film.",
        correctAnswer = "Akhir pekan saya hanya ingin tinggal di rumah menonton film.",
        audioToSpeak = "周末我只想呆在家里看看电影",
        options = listOf(
            "Akhir pekan saya hanya ingin tinggal di rumah menonton film.",
            "Saya belum pernah melihat pemandangan matahari terbit semegah ini.",
            "Dia tidak pernah menyerah pada mimpinya menjadi penulis.",
            "Produk termahal belum tentu paling cocok untukmu."
        )
    ),

    Exercise(
        id = "u226_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "等 了 两 小时 雨 总算 停 了",
        targetPinyin = "Děng le liǎng xiǎoshí yǔ zǒngsuàn tíng le",
        targetTranslation = "Menunggu dua jam hujan akhirnya berhenti.",
        correctAnswer = "Menunggu dua jam hujan akhirnya berhenti.",
        illustrationRes = 0,
        audioToSpeak = "等了两小时雨总算停了",
        options = listOf(
            "Menunggu dua jam hujan akhirnya berhenti.",
            "Kakek meski sudah lanjut usia tapi badannya tetap bugar.",
            "Akhir pekan saya hanya ingin tinggal di rumah menonton film.",
            "Musim hujan di selatan udaranya sangat lembap."
        )
    ),

    Exercise(
        id = "u226_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan saya hanya ingin tinggal di rumah menonton film.",
        targetHanzi = "周末 我 只 想 呆 在 家里 看看 电影",
        targetPinyin = "Zhōumò wǒ zhǐ xiǎng dāi zài jiālǐ kànkan diànyǐng",
        wordChips = listOf("想:xiǎng", "我:wǒ", "电影:diànyǐng", "看看:kànkan", "家里:jiālǐ", "在:zài", "只:zhǐ", "呆:dāi", "周末:Zhōumò"),
        correctAnswer = "周末,我,只,想,呆,在,家里,看看,电影",
        illustrationRes = 0,
        audioToSpeak = "周末我只想呆在家里看看电影"
    ),

    Exercise(
        id = "u226_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menunggu dua jam hujan akhirnya berhenti.",
        targetHanzi = "等 了 两 小时 雨 总算 停 了",
        targetPinyin = "Děng le liǎng xiǎoshí yǔ zǒngsuàn tíng le",
        wordChips = listOf("了:le", "停:tíng", "两:liǎng", "小时:xiǎoshí", "等:Děng", "总算:zǒngsuàn", "雨:yǔ", "了:le"),
        correctAnswer = "等,了,两,小时,雨,总算,停,了",
        audioToSpeak = "等了两小时雨总算停了"
    )
)
