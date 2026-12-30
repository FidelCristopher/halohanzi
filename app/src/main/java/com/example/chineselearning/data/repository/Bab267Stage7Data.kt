package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 267 - Stage 7: Membongkar & Mengalihkan Hak
 * Kosakata: 拆除 (chāichú), 转让 (zhuǎnràng)
 */

val bab267Stage7Part1Exercises = listOf(
    Exercise(
        id = "u267_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那座破旧的老仓库上个月已经拆除了",
        targetPinyin = "Nàzuò pòjiùde lǎocāngkù shànggèyuè yǐjīng chāichú le",
        targetTranslation = "Gudang tua yang rusak itu bulan lalu sudah dibongkar.",
        dialogueSpeakerText = "他因为搬去外地打算转让这家咖啡馆",
        dialogueSpeakerPinyin = "Tā yīnwèi bānqù wàidì dǎsuàn zhuǎnràng zhèjiā kāfēiguǎn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("老仓库:lǎocāngkù", "上个月:shànggèyuè", "那座:Nàzuò", "了:le", "已经:yǐjīng", "拆除:chāichú", "破旧的:pòjiùde"),
        correctAnswer = "那座,破旧的,老仓库,上个月,已经,拆除,了",
        audioToSpeak = "那座破旧的老仓库上个月已经拆除了。"
    ),
    Exercise(
        id = "u267_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他因为搬去外地打算转让这家咖啡馆",
        targetPinyin = "Tā yīnwèi bānqù wàidì dǎsuàn zhuǎnràng zhèjiā kāfēiguǎn",
        targetTranslation = "Karena pindah ke luar kota, dia berencana mengalihkan kedai kopi ini.",
        dialogueSpeakerText = "那座破旧的老仓库上个月已经拆除了",
        dialogueSpeakerPinyin = "Nàzuò pòjiùde lǎocāngkù shànggèyuè yǐjīng chāichú le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("因为:yīnwèi", "咖啡馆:kāfēiguǎn", "搬去:bānqù", "这家:zhèjiā", "他:Tā", "转让:zhuǎnràng", "外地:wàidì", "打算:dǎsuàn"),
        correctAnswer = "他,因为,搬去,外地,打算,转让,这家,咖啡馆",
        audioToSpeak = "他因为搬去外地打算转让这家咖啡馆。"
    ),
    Exercise(
        id = "u267_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那座破旧的老仓库上个月已经拆除了",
        targetPinyin = "Nàzuò pòjiùde lǎocāngkù shànggèyuè yǐjīng chāichú le",
        targetTranslation = "Gudang tua yang rusak itu bulan lalu sudah dibongkar.",
        sentenceWithBlank = "____ 破旧的 老仓库 上个月 已经 拆除 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那座:Nàzuò", "了:le", "老仓库:lǎocāngkù", "上个月:shànggèyuè"),
        correctAnswer = "那座,了",
        audioToSpeak = "那座破旧的老仓库上个月已经拆除了。"
    ),
    Exercise(
        id = "u267_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他因为搬去外地打算转让这家咖啡馆",
        targetPinyin = "Tā yīnwèi bānqù wàidì dǎsuàn zhuǎnràng zhèjiā kāfēiguǎn",
        targetTranslation = "Karena pindah ke luar kota, dia berencana mengalihkan kedai kopi ini.",
        sentenceWithBlank = "____ 因为 搬去 外地 打算 转让 这家 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "咖啡馆:kāfēiguǎn", "因为:yīnwèi", "搬去:bānqù"),
        correctAnswer = "他,咖啡馆",
        audioToSpeak = "他因为搬去外地打算转让这家咖啡馆。"
    ),
    Exercise(
        id = "u267_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拆除",
        targetPinyin = "chāichú",
        targetTranslation = "membongkar",
        correctAnswer = "membongkar",
        audioToSpeak = "拆除",
        pictureOptions = listOf(
            PictureOption("u267_s7_p1_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u267_s7_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u267_s7_p1_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u267_s7_p1_p1_1", "membongkar", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u267_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转让",
        targetPinyin = "zhuǎnràng",
        targetTranslation = "mengalihkan / oper kontrak",
        correctAnswer = "mengalihkan / oper kontrak",
        audioToSpeak = "转让",
        pictureOptions = listOf(
            PictureOption("u267_s7_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u267_s7_p1_p2_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u267_s7_p1_p2_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u267_s7_p1_p2_1", "mengalihkan / oper kontrak", "", R.drawable.art_rel_handshake, true)
        )
    ),
    Exercise(
        id = "u267_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "即便",
        targetPinyin = "jíbiàn",
        targetTranslation = "meskipun / sekalipun",
        correctAnswer = "meskipun / sekalipun",
        audioToSpeak = "即便",
        pictureOptions = listOf(
            PictureOption("u267_s7_p1_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u267_s7_p1_q3_pc1_opt4", "meskipun / sekalipun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u267_s7_p1_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u267_s7_p1_q3_pc1_opt3", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u267_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就算",
        targetPinyin = "jiùsuàn",
        targetTranslation = "kalaupun / meskipun",
        correctAnswer = "kalaupun / meskipun",
        audioToSpeak = "就算",
        pictureOptions = listOf(
            PictureOption("u267_s7_p1_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u267_s7_p1_q3_pc2_opt4", "kalaupun / meskipun", "", R.drawable.art_work_clipboard, true),
            PictureOption("u267_s7_p1_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u267_s7_p1_q3_pc2_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u267_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u267_s7_p1_q3_1", "拆除", "chāichú", "membongkar"),
            MatchPairItem("u267_s7_p1_q3_2", "转让", "zhuǎnràng", "mengalihkan / oper kontrak"),
            MatchPairItem("u267_s7_p1_q3_3", "即便", "jíbiàn", "meskipun / sekalipun"),
            MatchPairItem("u267_s7_p1_q3_4", "就算", "jiùsuàn", "kalaupun / meskipun")
        )
    ),
    Exercise(
        id = "u267_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membongkar",
        sentenceWithBlank = "拆除 (________)",
        targetHanzi = "拆除",
        targetPinyin = "chāichú",
        correctAnswer = "chaichu",
        keyboardKeys = listOf("c", "h", "a", "i", "u", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "拆除"
    ),
    Exercise(
        id = "u267_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengalihkan / oper kontrak",
        sentenceWithBlank = "转让 (________)",
        targetHanzi = "转让",
        targetPinyin = "zhuǎnràng",
        correctAnswer = "zhuanrang",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "r", "g", "e", "i", "o", "b", "d"),
        audioToSpeak = "转让"
    ),
    Exercise(
        id = "u267_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那座 破旧的 老仓库 上个月 已经 拆除 了",
        targetPinyin = "Nàzuò pòjiùde lǎocāngkù shànggèyuè yǐjīng chāichú le",
        targetTranslation = "Gudang tua yang rusak itu bulan lalu sudah dibongkar.",
        options = listOf(
            "Gudang tua yang rusak itu bulan lalu sudah dibongkar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Gudang tua yang rusak itu bulan lalu sudah dibongkar.",
        audioToSpeak = "那座破旧的老仓库上个月已经拆除了。"
    ),
    Exercise(
        id = "u267_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 因为 搬去 外地 打算 转让 这家 咖啡馆",
        targetPinyin = "Tā yīnwèi bānqù wàidì dǎsuàn zhuǎnràng zhèjiā kāfēiguǎn",
        targetTranslation = "Karena pindah ke luar kota, dia berencana mengalihkan kedai kopi ini.",
        options = listOf(
            "Karena pindah ke luar kota, dia berencana mengalihkan kedai kopi ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Karena pindah ke luar kota, dia berencana mengalihkan kedai kopi ini.",
        audioToSpeak = "他因为搬去外地打算转让这家咖啡馆。"
    ),
    Exercise(
        id = "u267_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "那座 破旧的 老仓库 上个月 已经 拆除 了",
        targetPinyin = "Nàzuò pòjiùde lǎocāngkù shànggèyuè yǐjīng chāichú le",
        targetTranslation = "Gudang tua yang rusak itu bulan lalu sudah dibongkar.",
        sentenceWithBlank = "Arti dari 「拆除」 adalah ________.",
        options = listOf("walaupun", "kalaupun", "meskipun", "membongkar"),
        correctAnswer = "membongkar",
        audioToSpeak = "那座破旧的老仓库上个月已经拆除了。"
    ),
    Exercise(
        id = "u267_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gudang tua yang rusak itu bulan lalu sudah dibongkar.",
        targetHanzi = "那座 破旧的 老仓库 上个月 已经 拆除 了",
        targetPinyin = "Nàzuò pòjiùde lǎocāngkù shànggèyuè yǐjīng chāichú le",
        wordChips = listOf("老仓库:lǎocāngkù", "上个月:shànggèyuè", "那座:Nàzuò", "了:le", "已经:yǐjīng", "拆除:chāichú", "破旧的:pòjiùde"),
        correctAnswer = "那座,破旧的,老仓库,上个月,已经,拆除,了",
        illustrationRes = 0,
        audioToSpeak = "那座破旧的老仓库上个月已经拆除了。"
    ),
    Exercise(
        id = "u267_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Karena pindah ke luar kota, dia berencana mengalihkan kedai kopi ini.",
        targetHanzi = "他 因为 搬去 外地 打算 转让 这家 咖啡馆",
        targetPinyin = "Tā yīnwèi bānqù wàidì dǎsuàn zhuǎnràng zhèjiā kāfēiguǎn",
        wordChips = listOf("因为:yīnwèi", "咖啡馆:kāfēiguǎn", "搬去:bānqù", "这家:zhèjiā", "他:Tā", "转让:zhuǎnràng", "外地:wàidì", "打算:dǎsuàn"),
        correctAnswer = "他,因为,搬去,外地,打算,转让,这家,咖啡馆",
        audioToSpeak = "他因为搬去外地打算转让这家咖啡馆。"
    )
)

val bab267Stage7Part2Exercises = listOf(
    Exercise(
        id = "u267_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拆除",
        targetPinyin = "chāichú",
        targetTranslation = "membongkar",
        correctAnswer = "membongkar",
        audioToSpeak = "拆除",
        pictureOptions = listOf(
            PictureOption("u267_s7_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u267_s7_p2_p1_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u267_s7_p2_p1_1", "membongkar", "", R.drawable.art_two_friends, true),
            PictureOption("u267_s7_p2_p1_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u267_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转让",
        targetPinyin = "zhuǎnràng",
        targetTranslation = "mengalihkan / oper kontrak",
        correctAnswer = "mengalihkan / oper kontrak",
        audioToSpeak = "转让",
        pictureOptions = listOf(
            PictureOption("u267_s7_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u267_s7_p2_p2_1", "mengalihkan / oper kontrak", "", R.drawable.art_rel_handshake, true),
            PictureOption("u267_s7_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u267_s7_p2_p2_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u267_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "即便",
        targetPinyin = "jíbiàn",
        targetTranslation = "meskipun / sekalipun",
        correctAnswer = "meskipun / sekalipun",
        audioToSpeak = "即便",
        pictureOptions = listOf(
            PictureOption("u267_s7_p2_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u267_s7_p2_q3_pc1_opt3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u267_s7_p2_q3_pc1_opt2", "meskipun / sekalipun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u267_s7_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u267_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就算",
        targetPinyin = "jiùsuàn",
        targetTranslation = "kalaupun / meskipun",
        correctAnswer = "kalaupun / meskipun",
        audioToSpeak = "就算",
        pictureOptions = listOf(
            PictureOption("u267_s7_p2_q3_pc2_opt2", "kalaupun / meskipun", "", R.drawable.art_work_clipboard, true),
            PictureOption("u267_s7_p2_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u267_s7_p2_q3_pc2_opt3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u267_s7_p2_q3_pc2_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u267_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u267_s7_p2_q3_1", "拆除", "chāichú", "membongkar"),
            MatchPairItem("u267_s7_p2_q3_2", "转让", "zhuǎnràng", "mengalihkan / oper kontrak"),
            MatchPairItem("u267_s7_p2_q3_3", "即便", "jíbiàn", "meskipun / sekalipun"),
            MatchPairItem("u267_s7_p2_q3_4", "就算", "jiùsuàn", "kalaupun / meskipun")
        )
    ),
    Exercise(
        id = "u267_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membongkar",
        sentenceWithBlank = "拆除 (________)",
        targetHanzi = "拆除",
        targetPinyin = "chāichú",
        correctAnswer = "chaichu",
        keyboardKeys = listOf("c", "h", "a", "i", "u", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "拆除"
    ),
    Exercise(
        id = "u267_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengalihkan / oper kontrak",
        sentenceWithBlank = "转让 (________)",
        targetHanzi = "转让",
        targetPinyin = "zhuǎnràng",
        correctAnswer = "zhuanrang",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "r", "g", "e", "i", "o", "b", "d"),
        audioToSpeak = "转让"
    ),
    Exercise(
        id = "u267_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我有 两张 音乐会 门票 临时 去不了 想 转让",
        targetPinyin = "Wǒyǒu liǎngzhāng yīnyuèhuì ménpiào línshí qùbùliǎo xiǎng zhuǎnràng",
        targetTranslation = "Saya punya dua tiket konser tapi berhalangan hadir, ingin saya oper.",
        options = listOf(
            "Saya punya dua tiket konser tapi berhalangan hadir, ingin saya oper.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya punya dua tiket konser tapi berhalangan hadir, ingin saya oper.",
        audioToSpeak = "我有两张音乐会门票临时去不了想转让。"
    ),
    Exercise(
        id = "u267_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "拆除外墙 脚手架 后 新 大楼 显得 格外 气派",
        targetPinyin = "Chāichúwàiqiáng jiǎoshǒujià hòu xīn dàlóu xiǎnde géwài qìpài",
        targetTranslation = "Setelah perancah dinding luar dibongkar, gedung baru tampak megah.",
        options = listOf(
            "Setelah perancah dinding luar dibongkar, gedung baru tampak megah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah perancah dinding luar dibongkar, gedung baru tampak megah.",
        audioToSpeak = "拆除外墙脚手架后新大楼显得格外气派。"
    ),
    Exercise(
        id = "u267_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我有 两张 音乐会 门票 临时 去不了 想 转让",
        targetPinyin = "Wǒyǒu liǎngzhāng yīnyuèhuì ménpiào línshí qùbùliǎo xiǎng zhuǎnràng",
        targetTranslation = "Saya punya dua tiket konser tapi berhalangan hadir, ingin saya oper.",
        sentenceWithBlank = "Arti dari 「拆除」 adalah ________.",
        options = listOf("kalaupun", "meskipun", "membongkar", "walaupun"),
        correctAnswer = "membongkar",
        audioToSpeak = "我有两张音乐会门票临时去不了想转让。"
    ),
    Exercise(
        id = "u267_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya punya dua tiket konser tapi berhalangan hadir, ingin saya oper.",
        targetHanzi = "我有 两张 音乐会 门票 临时 去不了 想 转让",
        targetPinyin = "Wǒyǒu liǎngzhāng yīnyuèhuì ménpiào línshí qùbùliǎo xiǎng zhuǎnràng",
        wordChips = listOf("我有:Wǒyǒu", "转让:zhuǎnràng", "想:xiǎng", "两张:liǎngzhāng", "去不了:qùbùliǎo", "门票:ménpiào", "临时:línshí", "音乐会:yīnyuèhuì"),
        correctAnswer = "我有,两张,音乐会,门票,临时,去不了,想,转让",
        illustrationRes = 0,
        audioToSpeak = "我有两张音乐会门票临时去不了想转让。"
    ),
    Exercise(
        id = "u267_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah perancah dinding luar dibongkar, gedung baru tampak megah.",
        targetHanzi = "拆除外墙 脚手架 后 新 大楼 显得 格外 气派",
        targetPinyin = "Chāichúwàiqiáng jiǎoshǒujià hòu xīn dàlóu xiǎnde géwài qìpài",
        wordChips = listOf("显得:xiǎnde", "格外:géwài", "新:xīn", "脚手架:jiǎoshǒujià", "拆除外墙:Chāichúwàiqiáng", "大楼:dàlóu", "后:hòu", "气派:qìpài"),
        correctAnswer = "拆除外墙,脚手架,后,新,大楼,显得,格外,气派",
        audioToSpeak = "拆除外墙脚手架后新大楼显得格外气派。"
    )
)
