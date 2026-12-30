package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 39 - Stage 2: Tamu, Bertamu & Mentraktir
 * Kosakata: 客人 (kèrén), 做客 (zuòkè), 请客 (qǐngkè)
 */

val bab39Stage2Part1Exercises = listOf(
    Exercise(
        id = "u39_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "家里今天来客人了",
        targetPinyin = "Jiālǐ jīntiān lái kèrén le",
        targetTranslation = "Hari ini ada tamu datang ke rumah.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("来:lái", "家里:Jiālǐ", "了:le", "今天:jīntiān", "客人:kèrén"),
        correctAnswer = "家里,今天,来,客人,了",
        audioToSpeak = "家里今天来客人了。"
    ),
    Exercise(
        id = "u39_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天晚餐我请客",
        targetPinyin = "Jīntiān wǎncān wǒ qǐngkè",
        targetTranslation = "Makan malam hari ini saya yang traktir.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:wǒ", "晚餐:wǎncān", "今天:Jīntiān", "请客:qǐngkè"),
        correctAnswer = "今天,晚餐,我,请客",
        audioToSpeak = "今天晚餐我请客。"
    ),
    Exercise(
        id = "u39_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "家里今天来客人了",
        targetPinyin = "Jiālǐ jīntiān lái kèrén le",
        targetTranslation = "Hari ini ada tamu datang ke rumah.",
        sentenceWithBlank = "____ 今天 来 客人 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("家里:Jiālǐ", "了:le", "来:lái", "今天:jīntiān"),
        correctAnswer = "家里,了",
        audioToSpeak = "家里今天来客人了。"
    ),
    Exercise(
        id = "u39_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天晚餐我请客",
        targetPinyin = "Jīntiān wǎncān wǒ qǐngkè",
        targetTranslation = "Makan malam hari ini saya yang traktir.",
        sentenceWithBlank = "____ 晚餐 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "请客:qǐngkè", "我:wǒ", "晚餐:wǎncān"),
        correctAnswer = "今天,请客",
        audioToSpeak = "今天晚餐我请客。"
    ),
    Exercise(
        id = "u39_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客人",
        targetPinyin = "kèrén",
        targetTranslation = "tamu",
        correctAnswer = "tamu",
        audioToSpeak = "客人",
        pictureOptions = listOf(
            PictureOption("u39_s2_p1_p1_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u39_s2_p1_p1_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u39_s2_p1_p1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u39_s2_p1_p1_1", "tamu", "", R.drawable.art_tour_hotel, true)
        )
    ),
    Exercise(
        id = "u39_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "做客",
        targetPinyin = "zuòkè",
        targetTranslation = "bertamu",
        correctAnswer = "bertamu",
        audioToSpeak = "做客",
        pictureOptions = listOf(
            PictureOption("u39_s2_p1_p2_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u39_s2_p1_p2_1", "bertamu", "", R.drawable.art_tour_hotel, true),
            PictureOption("u39_s2_p1_p2_4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u39_s2_p1_p2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u39_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宾馆",
        targetPinyin = "bīnguǎn",
        targetTranslation = "hotel / wisma",
        correctAnswer = "hotel / wisma",
        audioToSpeak = "宾馆",
        pictureOptions = listOf(
            PictureOption("u39_s2_p1_q3_pc1_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u39_s2_p1_q3_pc1_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u39_s2_p1_q3_pc1_opt3", "hotel / wisma", "", R.drawable.art_tour_hotel, true),
            PictureOption("u39_s2_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u39_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "护照",
        targetPinyin = "hùzhào",
        targetTranslation = "paspor",
        correctAnswer = "paspor",
        audioToSpeak = "护照",
        pictureOptions = listOf(
            PictureOption("u39_s2_p1_q3_pc2_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u39_s2_p1_q3_pc2_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u39_s2_p1_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u39_s2_p1_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, true)
        )
    ),
    Exercise(
        id = "u39_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s2_p1_q3_1", "客人", "kèrén", "tamu"),
            MatchPairItem("u39_s2_p1_q3_2", "做客", "zuòkè", "bertamu"),
            MatchPairItem("u39_s2_p1_q3_3", "宾馆", "bīnguǎn", "hotel / wisma"),
            MatchPairItem("u39_s2_p1_q3_4", "护照", "hùzhào", "paspor")
        )
    ),
    Exercise(
        id = "u39_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tamu",
        sentenceWithBlank = "客人 (________)",
        targetHanzi = "客人",
        targetPinyin = "kèrén",
        correctAnswer = "keren",
        keyboardKeys = listOf("k", "e", "r", "n", "a", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "客人"
    ),
    Exercise(
        id = "u39_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertamu",
        sentenceWithBlank = "做客 (________)",
        targetHanzi = "做客",
        targetPinyin = "zuòkè",
        correctAnswer = "zuoke",
        keyboardKeys = listOf("z", "u", "o", "k", "e", "a", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "做客"
    ),
    Exercise(
        id = "u39_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "家里 今天 来 客人 了",
        targetPinyin = "Jiālǐ jīntiān lái kèrén le",
        targetTranslation = "Hari ini ada tamu datang ke rumah.",
        options = listOf(
            "Hari ini ada tamu datang ke rumah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari ini ada tamu datang ke rumah.",
        audioToSpeak = "家里今天来客人了。"
    ),
    Exercise(
        id = "u39_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 晚餐 我 请客",
        targetPinyin = "Jīntiān wǎncān wǒ qǐngkè",
        targetTranslation = "Makan malam hari ini saya yang traktir.",
        options = listOf(
            "Makan malam hari ini saya yang traktir.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Makan malam hari ini saya yang traktir.",
        audioToSpeak = "今天晚餐我请客。"
    ),
    Exercise(
        id = "u39_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "家里 今天 来 客人 了",
        targetPinyin = "Jiālǐ jīntiān lái kèrén le",
        targetTranslation = "Hari ini ada tamu datang ke rumah.",
        sentenceWithBlank = "Hari ini ada ________ datang ke rumah.",
        options = listOf("paspor", "hotel", "tamu", "wisatawan"),
        correctAnswer = "tamu",
        audioToSpeak = "家里今天来客人了。"
    ),
    Exercise(
        id = "u39_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini ada tamu datang ke rumah.",
        targetHanzi = "家里 今天 来 客人 了",
        targetPinyin = "Jiālǐ jīntiān lái kèrén le",
        wordChips = listOf("来:lái", "家里:Jiālǐ", "了:le", "今天:jīntiān", "客人:kèrén"),
        correctAnswer = "家里,今天,来,客人,了",
        illustrationRes = 0,
        audioToSpeak = "家里今天来客人了。"
    ),
    Exercise(
        id = "u39_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Makan malam hari ini saya yang traktir.",
        targetHanzi = "今天 晚餐 我 请客",
        targetPinyin = "Jīntiān wǎncān wǒ qǐngkè",
        wordChips = listOf("我:wǒ", "晚餐:wǎncān", "今天:Jīntiān", "请客:qǐngkè"),
        correctAnswer = "今天,晚餐,我,请客",
        audioToSpeak = "今天晚餐我请客。"
    )
)

val bab39Stage2Part2Exercises = listOf(
    Exercise(
        id = "u39_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "做客",
        targetPinyin = "zuòkè",
        targetTranslation = "bertamu",
        correctAnswer = "bertamu",
        audioToSpeak = "做客",
        pictureOptions = listOf(
            PictureOption("u39_s2_p2_p1_1", "bertamu", "", R.drawable.art_tour_hotel, true),
            PictureOption("u39_s2_p2_p1_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u39_s2_p2_p1_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u39_s2_p2_p1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u39_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "请客",
        targetPinyin = "qǐngkè",
        targetTranslation = "mentraktir",
        correctAnswer = "mentraktir",
        audioToSpeak = "请客",
        pictureOptions = listOf(
            PictureOption("u39_s2_p2_p2_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u39_s2_p2_p2_1", "mentraktir", "", R.drawable.art_tour_hotel, true),
            PictureOption("u39_s2_p2_p2_4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u39_s2_p2_p2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u39_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宾馆",
        targetPinyin = "bīnguǎn",
        targetTranslation = "hotel / wisma",
        correctAnswer = "hotel / wisma",
        audioToSpeak = "宾馆",
        pictureOptions = listOf(
            PictureOption("u39_s2_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u39_s2_p2_q3_pc1_opt1", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u39_s2_p2_q3_pc1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u39_s2_p2_q3_pc1_opt2", "hotel / wisma", "", R.drawable.art_tour_hotel, true)
        )
    ),
    Exercise(
        id = "u39_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "护照",
        targetPinyin = "hùzhào",
        targetTranslation = "paspor",
        correctAnswer = "paspor",
        audioToSpeak = "护照",
        pictureOptions = listOf(
            PictureOption("u39_s2_p2_q3_pc2_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u39_s2_p2_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, true),
            PictureOption("u39_s2_p2_q3_pc2_opt4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u39_s2_p2_q3_pc2_opt3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u39_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s2_p2_q3_1", "做客", "zuòkè", "bertamu"),
            MatchPairItem("u39_s2_p2_q3_2", "请客", "qǐngkè", "mentraktir"),
            MatchPairItem("u39_s2_p2_q3_3", "宾馆", "bīnguǎn", "hotel / wisma"),
            MatchPairItem("u39_s2_p2_q3_4", "护照", "hùzhào", "paspor")
        )
    ),
    Exercise(
        id = "u39_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertamu",
        sentenceWithBlank = "做客 (________)",
        targetHanzi = "做客",
        targetPinyin = "zuòkè",
        correctAnswer = "zuoke",
        keyboardKeys = listOf("z", "u", "o", "k", "e", "a", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "做客"
    ),
    Exercise(
        id = "u39_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mentraktir",
        sentenceWithBlank = "请客 (________)",
        targetHanzi = "请客",
        targetPinyin = "qǐngkè",
        correctAnswer = "qingke",
        keyboardKeys = listOf("q", "i", "n", "g", "k", "e", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "请客"
    ),
    Exercise(
        id = "u39_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末欢迎 你带 家人来 我们新家 做客 吃饭",
        targetPinyin = "Zhōumòhuānyíng nǐdài jiārénlái wǒmenxīnjiā zuòkè chīfàn",
        targetTranslation = "Akhir pekan silakan ajak keluarga bertamu dan makan di rumah baru kami.",
        options = listOf(
            "Akhir pekan silakan ajak keluarga bertamu dan makan di rumah baru kami.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan silakan ajak keluarga bertamu dan makan di rumah baru kami.",
        audioToSpeak = "周末欢迎你带家人来我们新家做客吃饭。"
    ),
    Exercise(
        id = "u39_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "庆祝你 升职成功 今晚 大家 聚餐我 请客",
        targetPinyin = "Qìngzhùnǐ shēngzhíchénggōng jīnwǎn dàjiā jùcānwǒ qǐngkè",
        targetTranslation = "Merayakan promosi jabatanmu, makan malam bersama malam ini saya traktir.",
        options = listOf(
            "Merayakan promosi jabatanmu, makan malam bersama malam ini saya traktir.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Merayakan promosi jabatanmu, makan malam bersama malam ini saya traktir.",
        audioToSpeak = "庆祝你升职成功今晚大家聚餐我请客。"
    ),
    Exercise(
        id = "u39_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末欢迎 你带 家人来 我们新家 做客 吃饭",
        targetPinyin = "Zhōumòhuānyíng nǐdài jiārénlái wǒmenxīnjiā zuòkè chīfàn",
        targetTranslation = "Akhir pekan silakan ajak keluarga bertamu dan makan di rumah baru kami.",
        sentenceWithBlank = "Akhir pekan silakan ajak keluarga ________ dan makan di rumah baru kami.",
        options = listOf("paspor", "bertamu", "hotel", "wisatawan"),
        correctAnswer = "bertamu",
        audioToSpeak = "周末欢迎你带家人来我们新家做客吃饭。"
    ),
    Exercise(
        id = "u39_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan silakan ajak keluarga bertamu dan makan di rumah baru kami.",
        targetHanzi = "周末欢迎 你带 家人来 我们新家 做客 吃饭",
        targetPinyin = "Zhōumòhuānyíng nǐdài jiārénlái wǒmenxīnjiā zuòkè chīfàn",
        wordChips = listOf("周末欢迎:Zhōumòhuānyíng", "吃饭:chīfàn", "我们新家:wǒmenxīnjiā", "家人来:jiārénlái", "你带:nǐdài", "做客:zuòkè"),
        correctAnswer = "周末欢迎,你带,家人来,我们新家,做客,吃饭",
        illustrationRes = 0,
        audioToSpeak = "周末欢迎你带家人来我们新家做客吃饭。"
    ),
    Exercise(
        id = "u39_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Merayakan promosi jabatanmu, makan malam bersama malam ini saya traktir.",
        targetHanzi = "庆祝你 升职成功 今晚 大家 聚餐我 请客",
        targetPinyin = "Qìngzhùnǐ shēngzhíchénggōng jīnwǎn dàjiā jùcānwǒ qǐngkè",
        wordChips = listOf("请客:qǐngkè", "聚餐我:jùcānwǒ", "升职成功:shēngzhíchénggōng", "大家:dàjiā", "庆祝你:Qìngzhùnǐ", "今晚:jīnwǎn"),
        correctAnswer = "庆祝你,升职成功,今晚,大家,聚餐我,请客",
        audioToSpeak = "庆祝你升职成功今晚大家聚餐我请客。"
    )
)
