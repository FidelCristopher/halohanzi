package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 265 - Stage 6: Jelas-Jelas, Bisbol & Yuanxiao
 * Kosakata: 明明 (míngmíng), 棒球 (bàngqiú), 元宵 (yuánxiāo)
 */

val bab265Stage6Part1Exercises = listOf(
    Exercise(
        id = "u265_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "钥匙明明放在桌上怎么突然找不到了",
        targetPinyin = "Yàoshi míngmíng fàngzài zhuōshàng zěnme tūrán zhǎobúdàole",
        targetTranslation = "Kunci jelas-jelas ditaruh di meja, kok tiba-tiba tidak ketemu?",
        dialogueSpeakerText = "弟弟戴着一顶帅气的蓝色棒球帽",
        dialogueSpeakerPinyin = "Dìdi dàizhe yìdǐng shuàiqìde lánsè bàngqiúmào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("放在:fàngzài", "突然:tūrán", "怎么:zěnme", "找不到了:zhǎobúdàole", "明明:míngmíng", "钥匙:Yàoshi", "桌上:zhuōshàng"),
        correctAnswer = "钥匙,明明,放在,桌上,怎么,突然,找不到了",
        audioToSpeak = "钥匙明明放在桌上怎么突然找不到了。"
    ),
    Exercise(
        id = "u265_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "弟弟戴着一顶帅气的蓝色棒球帽",
        targetPinyin = "Dìdi dàizhe yìdǐng shuàiqìde lánsè bàngqiúmào",
        targetTranslation = "Adik memakai sebuah topi bisbol biru yang keren.",
        dialogueSpeakerText = "钥匙明明放在桌上怎么突然找不到了",
        dialogueSpeakerPinyin = "Yàoshi míngmíng fàngzài zhuōshàng zěnme tūrán zhǎobúdàole",
        dialogueBlankIsFirst = false,
        wordChips = listOf("蓝色:lánsè", "棒球帽:bàngqiúmào", "弟弟:Dìdi", "一顶:yìdǐng", "帅气的:shuàiqìde", "戴着:dàizhe"),
        correctAnswer = "弟弟,戴着,一顶,帅气的,蓝色,棒球帽",
        audioToSpeak = "弟弟戴着一顶帅气的蓝色棒球帽。"
    ),
    Exercise(
        id = "u265_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "钥匙明明放在桌上怎么突然找不到了",
        targetPinyin = "Yàoshi míngmíng fàngzài zhuōshàng zěnme tūrán zhǎobúdàole",
        targetTranslation = "Kunci jelas-jelas ditaruh di meja, kok tiba-tiba tidak ketemu?",
        sentenceWithBlank = "____ 明明 放在 桌上 怎么 突然 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("钥匙:Yàoshi", "找不到了:zhǎobúdàole", "放在:fàngzài", "突然:tūrán"),
        correctAnswer = "钥匙,找不到了",
        audioToSpeak = "钥匙明明放在桌上怎么突然找不到了。"
    ),
    Exercise(
        id = "u265_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "弟弟戴着一顶帅气的蓝色棒球帽",
        targetPinyin = "Dìdi dàizhe yìdǐng shuàiqìde lánsè bàngqiúmào",
        targetTranslation = "Adik memakai sebuah topi bisbol biru yang keren.",
        sentenceWithBlank = "____ 戴着 一顶 帅气的 蓝色 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("弟弟:Dìdi", "棒球帽:bàngqiúmào", "蓝色:lánsè", "一顶:yìdǐng"),
        correctAnswer = "弟弟,棒球帽",
        audioToSpeak = "弟弟戴着一顶帅气的蓝色棒球帽。"
    ),
    Exercise(
        id = "u265_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明明",
        targetPinyin = "míngmíng",
        targetTranslation = "jelas-jelas / padahal",
        correctAnswer = "jelas-jelas / padahal",
        audioToSpeak = "明明",
        pictureOptions = listOf(
            PictureOption("u265_s6_p1_p1_1", "jelas-jelas / padahal", "", R.drawable.art_work_clipboard, true),
            PictureOption("u265_s6_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u265_s6_p1_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u265_s6_p1_p1_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u265_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "棒球",
        targetPinyin = "bàngqiú",
        targetTranslation = "bisbol",
        correctAnswer = "bisbol",
        audioToSpeak = "棒球",
        pictureOptions = listOf(
            PictureOption("u265_s6_p1_p2_1", "bisbol", "", R.drawable.art_sport_soccer, true),
            PictureOption("u265_s6_p1_p2_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u265_s6_p1_p2_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u265_s6_p1_p2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u265_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传承",
        targetPinyin = "chuánchéng",
        targetTranslation = "melestarikan & meneruskan",
        correctAnswer = "melestarikan & meneruskan",
        audioToSpeak = "传承",
        pictureOptions = listOf(
            PictureOption("u265_s6_p1_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u265_s6_p1_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u265_s6_p1_q3_pc1_opt1", "melestarikan & meneruskan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u265_s6_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u265_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "继承",
        targetPinyin = "jìchéng",
        targetTranslation = "mewarisi",
        correctAnswer = "mewarisi",
        audioToSpeak = "继承",
        pictureOptions = listOf(
            PictureOption("u265_s6_p1_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u265_s6_p1_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u265_s6_p1_q3_pc2_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u265_s6_p1_q3_pc2_opt2", "mewarisi", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u265_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u265_s6_p1_q3_1", "明明", "míngmíng", "jelas-jelas / padahal"),
            MatchPairItem("u265_s6_p1_q3_2", "棒球", "bàngqiú", "bisbol"),
            MatchPairItem("u265_s6_p1_q3_3", "传承", "chuánchéng", "melestarikan & meneruskan"),
            MatchPairItem("u265_s6_p1_q3_4", "继承", "jìchéng", "mewarisi")
        )
    ),
    Exercise(
        id = "u265_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jelas-jelas / padahal",
        sentenceWithBlank = "明明 (________)",
        targetHanzi = "明明",
        targetPinyin = "míngmíng",
        correctAnswer = "mingming",
        keyboardKeys = listOf("m", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "明明"
    ),
    Exercise(
        id = "u265_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bisbol",
        sentenceWithBlank = "棒球 (________)",
        targetHanzi = "棒球",
        targetPinyin = "bàngqiú",
        correctAnswer = "bangqiu",
        keyboardKeys = listOf("b", "a", "n", "g", "q", "i", "u", "e", "o", "d", "h", "j"),
        audioToSpeak = "棒球"
    ),
    Exercise(
        id = "u265_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "钥匙 明明 放在 桌上 怎么 突然 找不到了",
        targetPinyin = "Yàoshi míngmíng fàngzài zhuōshàng zěnme tūrán zhǎobúdàole",
        targetTranslation = "Kunci jelas-jelas ditaruh di meja, kok tiba-tiba tidak ketemu?",
        options = listOf(
            "Kunci jelas-jelas ditaruh di meja, kok tiba-tiba tidak ketemu?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kunci jelas-jelas ditaruh di meja, kok tiba-tiba tidak ketemu?",
        audioToSpeak = "钥匙明明放在桌上怎么突然找不到了。"
    ),
    Exercise(
        id = "u265_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟 戴着 一顶 帅气的 蓝色 棒球帽",
        targetPinyin = "Dìdi dàizhe yìdǐng shuàiqìde lánsè bàngqiúmào",
        targetTranslation = "Adik memakai sebuah topi bisbol biru yang keren.",
        options = listOf(
            "Adik memakai sebuah topi bisbol biru yang keren.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik memakai sebuah topi bisbol biru yang keren.",
        audioToSpeak = "弟弟戴着一顶帅气的蓝色棒球帽。"
    ),
    Exercise(
        id = "u265_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "钥匙 明明 放在 桌上 怎么 突然 找不到了",
        targetPinyin = "Yàoshi míngmíng fàngzài zhuōshàng zěnme tūrán zhǎobúdàole",
        targetTranslation = "Kunci jelas-jelas ditaruh di meja, kok tiba-tiba tidak ketemu?",
        sentenceWithBlank = "Kunci ________ ditaruh di meja, kok tiba-tiba tidak ketemu?",
        options = listOf("mewarisi", "belajar dari pengalaman lain", "melestarikan & meneruskan", "jelas-jelas"),
        correctAnswer = "jelas-jelas",
        audioToSpeak = "钥匙明明放在桌上怎么突然找不到了。"
    ),
    Exercise(
        id = "u265_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kunci jelas-jelas ditaruh di meja, kok tiba-tiba tidak ketemu?",
        targetHanzi = "钥匙 明明 放在 桌上 怎么 突然 找不到了",
        targetPinyin = "Yàoshi míngmíng fàngzài zhuōshàng zěnme tūrán zhǎobúdàole",
        wordChips = listOf("放在:fàngzài", "突然:tūrán", "怎么:zěnme", "找不到了:zhǎobúdàole", "明明:míngmíng", "钥匙:Yàoshi", "桌上:zhuōshàng"),
        correctAnswer = "钥匙,明明,放在,桌上,怎么,突然,找不到了",
        illustrationRes = 0,
        audioToSpeak = "钥匙明明放在桌上怎么突然找不到了。"
    ),
    Exercise(
        id = "u265_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Adik memakai sebuah topi bisbol biru yang keren.",
        targetHanzi = "弟弟 戴着 一顶 帅气的 蓝色 棒球帽",
        targetPinyin = "Dìdi dàizhe yìdǐng shuàiqìde lánsè bàngqiúmào",
        wordChips = listOf("蓝色:lánsè", "棒球帽:bàngqiúmào", "弟弟:Dìdi", "一顶:yìdǐng", "帅气的:shuàiqìde", "戴着:dàizhe"),
        correctAnswer = "弟弟,戴着,一顶,帅气的,蓝色,棒球帽",
        audioToSpeak = "弟弟戴着一顶帅气的蓝色棒球帽。"
    )
)

val bab265Stage6Part2Exercises = listOf(
    Exercise(
        id = "u265_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "棒球",
        targetPinyin = "bàngqiú",
        targetTranslation = "bisbol",
        correctAnswer = "bisbol",
        audioToSpeak = "棒球",
        pictureOptions = listOf(
            PictureOption("u265_s6_p2_p1_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u265_s6_p2_p1_1", "bisbol", "", R.drawable.art_sport_soccer, true),
            PictureOption("u265_s6_p2_p1_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u265_s6_p2_p1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u265_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "元宵",
        targetPinyin = "yuánxiāo",
        targetTranslation = "onde manis / Cap Go Meh",
        correctAnswer = "onde manis / Cap Go Meh",
        audioToSpeak = "元宵",
        pictureOptions = listOf(
            PictureOption("u265_s6_p2_p2_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u265_s6_p2_p2_4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u265_s6_p2_p2_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u265_s6_p2_p2_1", "onde manis / Cap Go Meh", "", R.drawable.art_food_cake, true)
        )
    ),
    Exercise(
        id = "u265_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传承",
        targetPinyin = "chuánchéng",
        targetTranslation = "melestarikan & meneruskan",
        correctAnswer = "melestarikan & meneruskan",
        audioToSpeak = "传承",
        pictureOptions = listOf(
            PictureOption("u265_s6_p2_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u265_s6_p2_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u265_s6_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u265_s6_p2_q3_pc1_opt4", "melestarikan & meneruskan", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u265_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "继承",
        targetPinyin = "jìchéng",
        targetTranslation = "mewarisi",
        correctAnswer = "mewarisi",
        audioToSpeak = "继承",
        pictureOptions = listOf(
            PictureOption("u265_s6_p2_q3_pc2_opt3", "mewarisi", "", R.drawable.art_edu_study, true),
            PictureOption("u265_s6_p2_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u265_s6_p2_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u265_s6_p2_q3_pc2_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u265_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u265_s6_p2_q3_1", "棒球", "bàngqiú", "bisbol"),
            MatchPairItem("u265_s6_p2_q3_2", "元宵", "yuánxiāo", "onde manis / Cap Go Meh"),
            MatchPairItem("u265_s6_p2_q3_3", "传承", "chuánchéng", "melestarikan & meneruskan"),
            MatchPairItem("u265_s6_p2_q3_4", "继承", "jìchéng", "mewarisi")
        )
    ),
    Exercise(
        id = "u265_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bisbol",
        sentenceWithBlank = "棒球 (________)",
        targetHanzi = "棒球",
        targetPinyin = "bàngqiú",
        correctAnswer = "bangqiu",
        keyboardKeys = listOf("b", "a", "n", "g", "q", "i", "u", "e", "o", "d", "h", "j"),
        audioToSpeak = "棒球"
    ),
    Exercise(
        id = "u265_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "onde manis / Cap Go Meh",
        sentenceWithBlank = "元宵 (________)",
        targetHanzi = "元宵",
        targetPinyin = "yuánxiāo",
        correctAnswer = "yuanxiao",
        keyboardKeys = listOf("y", "u", "a", "n", "x", "i", "o", "e", "b", "d", "g", "h"),
        audioToSpeak = "元宵"
    ),
    Exercise(
        id = "u265_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "元宵节 晚上 全家人 一起 煮 黑芝麻 元宵 吃",
        targetPinyin = "Yuánxiāojié wǎnshang quánjiārén yìqǐ zhǔ hēizhīma yuánxiāo chī",
        targetTranslation = "Malam Cap Go Meh sekeluarga merebus onde wijen hitam bersama.",
        options = listOf(
            "Malam Cap Go Meh sekeluarga merebus onde wijen hitam bersama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Malam Cap Go Meh sekeluarga merebus onde wijen hitam bersama.",
        audioToSpeak = "元宵节晚上全家人一起煮黑芝麻元宵吃。"
    ),
    Exercise(
        id = "u265_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 公园 草坪 上有 年轻人 在 打 棒球",
        targetPinyin = "Zhōumò gōngyuán cǎopíng shàngyǒu niánqīngrén zài dǎ bàngqiú",
        targetTranslation = "Akhir pekan di lapangan rumput taman ada anak muda bermain bisbol.",
        options = listOf(
            "Akhir pekan di lapangan rumput taman ada anak muda bermain bisbol.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan di lapangan rumput taman ada anak muda bermain bisbol.",
        audioToSpeak = "周末公园草坪上有年轻人在打棒球。"
    ),
    Exercise(
        id = "u265_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "元宵节 晚上 全家人 一起 煮 黑芝麻 元宵 吃",
        targetPinyin = "Yuánxiāojié wǎnshang quánjiārén yìqǐ zhǔ hēizhīma yuánxiāo chī",
        targetTranslation = "Malam Cap Go Meh sekeluarga merebus onde wijen hitam bersama.",
        sentenceWithBlank = "Arti dari 「棒球」 adalah ________.",
        options = listOf("mewarisi", "melestarikan & meneruskan", "belajar dari pengalaman lain", "bisbol"),
        correctAnswer = "bisbol",
        audioToSpeak = "元宵节晚上全家人一起煮黑芝麻元宵吃。"
    ),
    Exercise(
        id = "u265_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Malam Cap Go Meh sekeluarga merebus onde wijen hitam bersama.",
        targetHanzi = "元宵节 晚上 全家人 一起 煮 黑芝麻 元宵 吃",
        targetPinyin = "Yuánxiāojié wǎnshang quánjiārén yìqǐ zhǔ hēizhīma yuánxiāo chī",
        wordChips = listOf("黑芝麻:hēizhīma", "一起:yìqǐ", "吃:chī", "元宵节:Yuánxiāojié", "元宵:yuánxiāo", "全家人:quánjiārén", "晚上:wǎnshang", "煮:zhǔ"),
        correctAnswer = "元宵节,晚上,全家人,一起,煮,黑芝麻,元宵,吃",
        illustrationRes = 0,
        audioToSpeak = "元宵节晚上全家人一起煮黑芝麻元宵吃。"
    ),
    Exercise(
        id = "u265_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan di lapangan rumput taman ada anak muda bermain bisbol.",
        targetHanzi = "周末 公园 草坪 上有 年轻人 在 打 棒球",
        targetPinyin = "Zhōumò gōngyuán cǎopíng shàngyǒu niánqīngrén zài dǎ bàngqiú",
        wordChips = listOf("棒球:bàngqiú", "上有:shàngyǒu", "周末:Zhōumò", "年轻人:niánqīngrén", "在:zài", "打:dǎ", "草坪:cǎopíng", "公园:gōngyuán"),
        correctAnswer = "周末,公园,草坪,上有,年轻人,在,打,棒球",
        audioToSpeak = "周末公园草坪上有年轻人在打棒球。"
    )
)
