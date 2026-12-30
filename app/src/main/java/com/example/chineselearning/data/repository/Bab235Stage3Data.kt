package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 235 - Stage 3: Dampak, Sains Populer & Peringkat
 * Kosakata: 冲击 (chōngjī), 科普 (kēpǔ), 等级 (děngjí)
 */

val bab235Stage3Part1Exercises = listOf(
    Exercise(
        id = "u235_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "网购给传统商店带来了很大冲击",
        targetPinyin = "Wǎnggòu gěi chuántǒng shāngdiàn dàilái le hěndà chōngjī",
        targetTranslation = "Belanja daring membawa dampak besar bagi toko tradisional.",
        dialogueSpeakerText = "我很喜欢看有趣的科普短视频",
        dialogueSpeakerPinyin = "Wǒ hěn xǐhuan kàn yǒuqù de kēpǔ duǎnshìpín",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "网购:Wǎnggòu", "冲击:chōngjī", "商店:shāngdiàn", "很大:hěndà", "带来:dàilái", "给:gěi", "传统:chuántǒng"),
        correctAnswer = "网购,给,传统,商店,带来,了,很大,冲击",
        audioToSpeak = "网购给传统商店带来了很大冲击。"
    ),
    Exercise(
        id = "u235_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我很喜欢看有趣的科普短视频",
        targetPinyin = "Wǒ hěn xǐhuan kàn yǒuqù de kēpǔ duǎnshìpín",
        targetTranslation = "Saya sangat suka menonton video pendek edukasi sains yang menarik.",
        dialogueSpeakerText = "网购给传统商店带来了很大冲击",
        dialogueSpeakerPinyin = "Wǎnggòu gěi chuántǒng shāngdiàn dàilái le hěndà chōngjī",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有趣:yǒuqù", "科普:kēpǔ", "短视频:duǎnshìpín", "喜欢:xǐhuan", "的:de", "看:kàn", "我:Wǒ", "很:hěn"),
        correctAnswer = "我,很,喜欢,看,有趣,的,科普,短视频",
        audioToSpeak = "我很喜欢看有趣的科普短视频。"
    ),
    Exercise(
        id = "u235_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "网购给传统商店带来了很大冲击",
        targetPinyin = "Wǎnggòu gěi chuántǒng shāngdiàn dàilái le hěndà chōngjī",
        targetTranslation = "Belanja daring membawa dampak besar bagi toko tradisional.",
        sentenceWithBlank = "____ 给 传统 商店 带来 了 很大 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("网购:Wǎnggòu", "冲击:chōngjī", "了:le", "商店:shāngdiàn"),
        correctAnswer = "网购,冲击",
        audioToSpeak = "网购给传统商店带来了很大冲击。"
    ),
    Exercise(
        id = "u235_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我很喜欢看有趣的科普短视频",
        targetPinyin = "Wǒ hěn xǐhuan kàn yǒuqù de kēpǔ duǎnshìpín",
        targetTranslation = "Saya sangat suka menonton video pendek edukasi sains yang menarik.",
        sentenceWithBlank = "____ 很 喜欢 看 有趣 的 科普 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "短视频:duǎnshìpín", "有趣:yǒuqù", "科普:kēpǔ"),
        correctAnswer = "我,短视频",
        audioToSpeak = "我很喜欢看有趣的科普短视频。"
    ),
    Exercise(
        id = "u235_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冲击",
        targetPinyin = "chōngjī",
        targetTranslation = "dampak / guncangan",
        correctAnswer = "dampak / guncangan",
        audioToSpeak = "冲击",
        pictureOptions = listOf(
            PictureOption("u235_s3_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u235_s3_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u235_s3_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u235_s3_p1_p1_1", "dampak / guncangan", "", R.drawable.art_pos_front, true)
        )
    ),
    Exercise(
        id = "u235_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "科普",
        targetPinyin = "kēpǔ",
        targetTranslation = "edukasi sains populer",
        correctAnswer = "edukasi sains populer",
        audioToSpeak = "科普",
        pictureOptions = listOf(
            PictureOption("u235_s3_p1_p2_1", "edukasi sains populer", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u235_s3_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u235_s3_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u235_s3_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u235_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "步骤",
        targetPinyin = "bùzhòu",
        targetTranslation = "langkah / tahapan",
        correctAnswer = "langkah / tahapan",
        audioToSpeak = "步骤",
        pictureOptions = listOf(
            PictureOption("u235_s3_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u235_s3_p1_q3_pc1_opt4", "langkah / tahapan", "", R.drawable.art_sport_running, true),
            PictureOption("u235_s3_p1_q3_pc1_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u235_s3_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u235_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初步",
        targetPinyin = "chūbù",
        targetTranslation = "awal / pendahuluan",
        correctAnswer = "awal / pendahuluan",
        audioToSpeak = "初步",
        pictureOptions = listOf(
            PictureOption("u235_s3_p1_q3_pc2_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u235_s3_p1_q3_pc2_opt3", "awal / pendahuluan", "", R.drawable.art_sport_running, true),
            PictureOption("u235_s3_p1_q3_pc2_opt1", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u235_s3_p1_q3_pc2_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u235_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u235_s3_p1_q3_1", "冲击", "chōngjī", "dampak / guncangan"),
            MatchPairItem("u235_s3_p1_q3_2", "科普", "kēpǔ", "edukasi sains populer"),
            MatchPairItem("u235_s3_p1_q3_3", "步骤", "bùzhòu", "langkah / tahapan"),
            MatchPairItem("u235_s3_p1_q3_4", "初步", "chūbù", "awal / pendahuluan")
        )
    ),
    Exercise(
        id = "u235_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dampak / guncangan",
        sentenceWithBlank = "冲击 (________)",
        targetHanzi = "冲击",
        targetPinyin = "chōngjī",
        correctAnswer = "chongji",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "j", "i", "a", "e", "u", "b", "d"),
        audioToSpeak = "冲击"
    ),
    Exercise(
        id = "u235_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "edukasi sains populer",
        sentenceWithBlank = "科普 (________)",
        targetHanzi = "科普",
        targetPinyin = "kēpǔ",
        correctAnswer = "kepu",
        keyboardKeys = listOf("k", "e", "p", "u", "a", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "科普"
    ),
    Exercise(
        id = "u235_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "网购 给 传统 商店 带来 了 很大 冲击",
        targetPinyin = "Wǎnggòu gěi chuántǒng shāngdiàn dàilái le hěndà chōngjī",
        targetTranslation = "Belanja daring membawa dampak besar bagi toko tradisional.",
        options = listOf(
            "Belanja daring membawa dampak besar bagi toko tradisional.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Belanja daring membawa dampak besar bagi toko tradisional.",
        audioToSpeak = "网购给传统商店带来了很大冲击。"
    ),
    Exercise(
        id = "u235_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 很 喜欢 看 有趣 的 科普 短视频",
        targetPinyin = "Wǒ hěn xǐhuan kàn yǒuqù de kēpǔ duǎnshìpín",
        targetTranslation = "Saya sangat suka menonton video pendek edukasi sains yang menarik.",
        options = listOf(
            "Saya sangat suka menonton video pendek edukasi sains yang menarik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sangat suka menonton video pendek edukasi sains yang menarik.",
        audioToSpeak = "我很喜欢看有趣的科普短视频。"
    ),
    Exercise(
        id = "u235_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "网购 给 传统 商店 带来 了 很大 冲击",
        targetPinyin = "Wǎnggòu gěi chuántǒng shāngdiàn dàilái le hěndà chōngjī",
        targetTranslation = "Belanja daring membawa dampak besar bagi toko tradisional.",
        sentenceWithBlank = "Belanja daring membawa ________ besar bagi toko tradisional.",
        options = listOf("dampak", "progres", "awal", "langkah"),
        correctAnswer = "dampak",
        audioToSpeak = "网购给传统商店带来了很大冲击。"
    ),
    Exercise(
        id = "u235_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Belanja daring membawa dampak besar bagi toko tradisional.",
        targetHanzi = "网购 给 传统 商店 带来 了 很大 冲击",
        targetPinyin = "Wǎnggòu gěi chuántǒng shāngdiàn dàilái le hěndà chōngjī",
        wordChips = listOf("了:le", "网购:Wǎnggòu", "冲击:chōngjī", "商店:shāngdiàn", "很大:hěndà", "带来:dàilái", "给:gěi", "传统:chuántǒng"),
        correctAnswer = "网购,给,传统,商店,带来,了,很大,冲击",
        illustrationRes = 0,
        audioToSpeak = "网购给传统商店带来了很大冲击。"
    ),
    Exercise(
        id = "u235_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya sangat suka menonton video pendek edukasi sains yang menarik.",
        targetHanzi = "我 很 喜欢 看 有趣 的 科普 短视频",
        targetPinyin = "Wǒ hěn xǐhuan kàn yǒuqù de kēpǔ duǎnshìpín",
        wordChips = listOf("有趣:yǒuqù", "科普:kēpǔ", "短视频:duǎnshìpín", "喜欢:xǐhuan", "的:de", "看:kàn", "我:Wǒ", "很:hěn"),
        correctAnswer = "我,很,喜欢,看,有趣,的,科普,短视频",
        audioToSpeak = "我很喜欢看有趣的科普短视频。"
    )
)

val bab235Stage3Part2Exercises = listOf(
    Exercise(
        id = "u235_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "科普",
        targetPinyin = "kēpǔ",
        targetTranslation = "edukasi sains populer",
        correctAnswer = "edukasi sains populer",
        audioToSpeak = "科普",
        pictureOptions = listOf(
            PictureOption("u235_s3_p2_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u235_s3_p2_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u235_s3_p2_p1_1", "edukasi sains populer", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u235_s3_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u235_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "等级",
        targetPinyin = "děngjí",
        targetTranslation = "tingkatan / peringkat",
        correctAnswer = "tingkatan / peringkat",
        audioToSpeak = "等级",
        pictureOptions = listOf(
            PictureOption("u235_s3_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u235_s3_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u235_s3_p2_p2_1", "tingkatan / peringkat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u235_s3_p2_p2_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u235_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "步骤",
        targetPinyin = "bùzhòu",
        targetTranslation = "langkah / tahapan",
        correctAnswer = "langkah / tahapan",
        audioToSpeak = "步骤",
        pictureOptions = listOf(
            PictureOption("u235_s3_p2_q3_pc1_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u235_s3_p2_q3_pc1_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u235_s3_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u235_s3_p2_q3_pc1_opt1", "langkah / tahapan", "", R.drawable.art_sport_running, true)
        )
    ),
    Exercise(
        id = "u235_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初步",
        targetPinyin = "chūbù",
        targetTranslation = "awal / pendahuluan",
        correctAnswer = "awal / pendahuluan",
        audioToSpeak = "初步",
        pictureOptions = listOf(
            PictureOption("u235_s3_p2_q3_pc2_opt2", "awal / pendahuluan", "", R.drawable.art_sport_running, true),
            PictureOption("u235_s3_p2_q3_pc2_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u235_s3_p2_q3_pc2_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u235_s3_p2_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u235_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u235_s3_p2_q3_1", "科普", "kēpǔ", "edukasi sains populer"),
            MatchPairItem("u235_s3_p2_q3_2", "等级", "děngjí", "tingkatan / peringkat"),
            MatchPairItem("u235_s3_p2_q3_3", "步骤", "bùzhòu", "langkah / tahapan"),
            MatchPairItem("u235_s3_p2_q3_4", "初步", "chūbù", "awal / pendahuluan")
        )
    ),
    Exercise(
        id = "u235_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "edukasi sains populer",
        sentenceWithBlank = "科普 (________)",
        targetHanzi = "科普",
        targetPinyin = "kēpǔ",
        correctAnswer = "kepu",
        keyboardKeys = listOf("k", "e", "p", "u", "a", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "科普"
    ),
    Exercise(
        id = "u235_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkatan / peringkat",
        sentenceWithBlank = "等级 (________)",
        targetHanzi = "等级",
        targetPinyin = "děngjí",
        correctAnswer = "dengji",
        keyboardKeys = listOf("d", "e", "n", "g", "j", "i", "a", "o", "u", "b", "h", "l"),
        audioToSpeak = "等级"
    ),
    Exercise(
        id = "u235_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 茶叶 按 质量 分为 三个 等级",
        targetPinyin = "Zhège cháyè àn zhìliàng fēnwéi sāngè děngjí",
        targetTranslation = "Teh ini dibagi menjadi tiga tingkatan berdasarkan kualitasnya.",
        options = listOf(
            "Teh ini dibagi menjadi tiga tingkatan berdasarkan kualitasnya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Teh ini dibagi menjadi tiga tingkatan berdasarkan kualitasnya.",
        audioToSpeak = "这个茶叶按质量分为三个等级。"
    ),
    Exercise(
        id = "u235_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "博物馆 周末 会 举办 免费 科普 讲座",
        targetPinyin = "Bówùguǎn zhōumò huì jǔbàn miǎnfèi kēpǔ jiǎngzuò",
        targetTranslation = "Museum akan mengadakan seminar sains populer gratis akhir pekan ini.",
        options = listOf(
            "Museum akan mengadakan seminar sains populer gratis akhir pekan ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Museum akan mengadakan seminar sains populer gratis akhir pekan ini.",
        audioToSpeak = "博物馆周末会举办免费科普讲座。"
    ),
    Exercise(
        id = "u235_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个 茶叶 按 质量 分为 三个 等级",
        targetPinyin = "Zhège cháyè àn zhìliàng fēnwéi sāngè děngjí",
        targetTranslation = "Teh ini dibagi menjadi tiga tingkatan berdasarkan kualitasnya.",
        sentenceWithBlank = "Arti dari 「科普」 adalah ________.",
        options = listOf("progres", "awal", "langkah", "edukasi sains populer"),
        correctAnswer = "edukasi sains populer",
        audioToSpeak = "这个茶叶按质量分为三个等级。"
    ),
    Exercise(
        id = "u235_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teh ini dibagi menjadi tiga tingkatan berdasarkan kualitasnya.",
        targetHanzi = "这个 茶叶 按 质量 分为 三个 等级",
        targetPinyin = "Zhège cháyè àn zhìliàng fēnwéi sāngè děngjí",
        wordChips = listOf("分为:fēnwéi", "这个:Zhège", "质量:zhìliàng", "等级:děngjí", "茶叶:cháyè", "三个:sāngè", "按:àn"),
        correctAnswer = "这个,茶叶,按,质量,分为,三个,等级",
        illustrationRes = 0,
        audioToSpeak = "这个茶叶按质量分为三个等级。"
    ),
    Exercise(
        id = "u235_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Museum akan mengadakan seminar sains populer gratis akhir pekan ini.",
        targetHanzi = "博物馆 周末 会 举办 免费 科普 讲座",
        targetPinyin = "Bówùguǎn zhōumò huì jǔbàn miǎnfèi kēpǔ jiǎngzuò",
        wordChips = listOf("讲座:jiǎngzuò", "免费:miǎnfèi", "周末:zhōumò", "举办:jǔbàn", "博物馆:Bówùguǎn", "会:huì", "科普:kēpǔ"),
        correctAnswer = "博物馆,周末,会,举办,免费,科普,讲座",
        audioToSpeak = "博物馆周末会举办免费科普讲座。"
    )
)
