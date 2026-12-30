package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab215Stage4Part1Exercises = listOf(
    Exercise(
        id = "u215_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "许多伟大的发明都诞生于日常生活需求",
        targetPinyin = "Xǔduō wěidà de fāmíng dōu dànshēng yú rìcháng shēnghuó xūqiú",
        targetTranslation = "Banyak penemuan hebat lahir dari kebutuhan sehari-hari.",
        dialogueSpeakerText = "这部热门电影是根据同名小说改编的",
        dialogueSpeakerPinyin = "Zhèbù rèmén diànyǐng shì gēnjù tóngmíng xiǎoshuō gǎibiān de",
        dialogueBlankIsFirst = true,
        wordChips = listOf("诞生:dànshēng", "都:dōu", "伟大:wěidà", "许多:Xǔduō", "需求:xūqiú", "于:yú", "的:de", "发明:fāmíng", "生活:shēnghuó", "日常:rìcháng"),
        correctAnswer = "许多,伟大,的,发明,都,诞生,于,日常,生活,需求",
        audioToSpeak = "许多伟大的发明都诞生于日常生活需求"
    ),
    Exercise(
        id = "u215_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这部热门电影是根据同名小说改编的",
        targetPinyin = "Zhèbù rèmén diànyǐng shì gēnjù tóngmíng xiǎoshuō gǎibiān de",
        targetTranslation = "Film populer ini diadaptasi dari novel berjudul sama.",
        dialogueSpeakerText = "许多伟大的发明都诞生于日常生活需求",
        dialogueSpeakerPinyin = "Xǔduō wěidà de fāmíng dōu dànshēng yú rìcháng shēnghuó xūqiú",
        dialogueBlankIsFirst = false,
        wordChips = listOf("电影:diànyǐng", "改编:gǎibiān", "小说:xiǎoshuō", "是:shì", "热门:rèmén", "的:de", "这部:Zhèbù", "根据:gēnjù", "同名:tóngmíng"),
        correctAnswer = "这部,热门,电影,是,根据,同名,小说,改编,的",
        audioToSpeak = "这部热门电影是根据同名小说改编的"
    ),
    Exercise(
        id = "u215_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "许多伟大的发明都诞生于日常生活需求",
        targetPinyin = "Xǔduō wěidà de fāmíng dōu dànshēng yú rìcháng shēnghuó xūqiú",
        targetTranslation = "Banyak penemuan hebat lahir dari kebutuhan sehari-hari.",
        sentenceWithBlank = "____ 伟大 的 发明 都 诞生 于 日常 生活 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("许多:Xǔduō", "需求:xūqiú", "诞生:dànshēng", "都:dōu"),
        correctAnswer = "许多,需求",
        audioToSpeak = "许多伟大的发明都诞生于日常生活需求"
    ),
    Exercise(
        id = "u215_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这部热门电影是根据同名小说改编的",
        targetPinyin = "Zhèbù rèmén diànyǐng shì gēnjù tóngmíng xiǎoshuō gǎibiān de",
        targetTranslation = "Film populer ini diadaptasi dari novel berjudul sama.",
        sentenceWithBlank = "____ 热门 电影 是 根据 同名 小说 改编 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这部:Zhèbù", "的:de", "电影:diànyǐng", "改编:gǎibiān"),
        correctAnswer = "这部,的",
        audioToSpeak = "这部热门电影是根据同名小说改编的"
    ),
    Exercise(
        id = "u215_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诞生",
        targetPinyin = "dànshēng",
        targetTranslation = "lahir / tercipta",
        correctAnswer = "lahir / tercipta",
        audioToSpeak = "诞生",
        pictureOptions = listOf(
            PictureOption("u215_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u215_s4_p1_opt1_1", "lahir / tercipta", "", R.drawable.art_person_murid, true),
            PictureOption("u215_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u215_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u215_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改编",
        targetPinyin = "gǎibiān",
        targetTranslation = "mengadaptasi (karya)",
        correctAnswer = "mengadaptasi (karya)",
        audioToSpeak = "改编",
        pictureOptions = listOf(
            PictureOption("u215_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u215_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u215_s4_p1_opt2_1", "mengadaptasi (karya)", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u215_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u215_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结尾",
        targetPinyin = "jiéwěi",
        targetTranslation = "akhir / penutup cerita",
        correctAnswer = "akhir / penutup cerita",
        audioToSpeak = "结尾",
        pictureOptions = listOf(
            PictureOption("u215_s4_p1_q3_pc1_opt2", "akhir / penutup cerita", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u215_s4_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u215_s4_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u215_s4_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u215_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u215_s4_p1_m3_1", "诞生", "dànshēng", "lahir / tercipta"),
            MatchPairItem("u215_s4_p1_m3_2", "改编", "gǎibiān", "mengadaptasi (karya)"),
            MatchPairItem("u215_s4_p1_m3_3", "结尾", "jiéwěi", "akhir / penutup cerita")
        )
    ),

    Exercise(
        id = "u215_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lahir / tercipta",
        sentenceWithBlank = "诞生 (________)",
        targetHanzi = "诞生",
        targetPinyin = "dànshēng",
        correctAnswer = "dansheng",
        keyboardKeys = listOf("d", "a", "n", "s", "h", "e", "g", "i", "o", "u", "t", "l"),
        audioToSpeak = "诞生"
    ),

    Exercise(
        id = "u215_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengadaptasi (karya)",
        sentenceWithBlank = "改编 (________)",
        targetHanzi = "改编",
        targetPinyin = "gǎibiān",
        correctAnswer = "gaibian",
        keyboardKeys = listOf("g", "a", "i", "b", "n", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "改编"
    ),

    Exercise(
        id = "u215_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "许多 伟大 的 发明 都 诞生 于 日常 生活 需求",
        targetPinyin = "Xǔduō wěidà de fāmíng dōu dànshēng yú rìcháng shēnghuó xūqiú",
        targetTranslation = "Banyak penemuan hebat lahir dari kebutuhan sehari-hari.",
        correctAnswer = "Banyak penemuan hebat lahir dari kebutuhan sehari-hari.",
        audioToSpeak = "许多伟大的发明都诞生于日常生活需求",
        options = listOf(
            "Banyak penemuan hebat lahir dari kebutuhan sehari-hari.",
            "Menghadapi masalah ini kami mengambil langkah yang sesuai.",
            "Asal semua bersatu padu tidak ada kesulitan yang tak bisa diatasi.",
            "Cuaca hari ini sejuk, sangat cocok untuk mendaki santai di luar."
        )
    ),

    Exercise(
        id = "u215_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这部 热门 电影 是 根据 同名 小说 改编 的",
        targetPinyin = "Zhèbù rèmén diànyǐng shì gēnjù tóngmíng xiǎoshuō gǎibiān de",
        targetTranslation = "Film populer ini diadaptasi dari novel berjudul sama.",
        correctAnswer = "Film populer ini diadaptasi dari novel berjudul sama.",
        illustrationRes = 0,
        audioToSpeak = "这部热门电影是根据同名小说改编的",
        options = listOf(
            "Film populer ini diadaptasi dari novel berjudul sama.",
            "Kelahiran kehidupan baru membawa sukacita tak terhingga bagi keluarga.",
            "Mengantre setengah jam beberapa orang mulai tidak sabar.",
            "Topan membuat wilayah pesisir mengalami kerugian ekonomi berat."
        )
    ),

    Exercise(
        id = "u215_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak penemuan hebat lahir dari kebutuhan sehari-hari.",
        targetHanzi = "许多 伟大 的 发明 都 诞生 于 日常 生活 需求",
        targetPinyin = "Xǔduō wěidà de fāmíng dōu dànshēng yú rìcháng shēnghuó xūqiú",
        wordChips = listOf("诞生:dànshēng", "都:dōu", "伟大:wěidà", "许多:Xǔduō", "需求:xūqiú", "于:yú", "的:de", "发明:fāmíng", "生活:shēnghuó", "日常:rìcháng"),
        correctAnswer = "许多,伟大,的,发明,都,诞生,于,日常,生活,需求",
        illustrationRes = 0,
        audioToSpeak = "许多伟大的发明都诞生于日常生活需求"
    ),

    Exercise(
        id = "u215_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Film populer ini diadaptasi dari novel berjudul sama.",
        targetHanzi = "这部 热门 电影 是 根据 同名 小说 改编 的",
        targetPinyin = "Zhèbù rèmén diànyǐng shì gēnjù tóngmíng xiǎoshuō gǎibiān de",
        wordChips = listOf("电影:diànyǐng", "改编:gǎibiān", "小说:xiǎoshuō", "是:shì", "热门:rèmén", "的:de", "这部:Zhèbù", "根据:gēnjù", "同名:tóngmíng"),
        correctAnswer = "这部,热门,电影,是,根据,同名,小说,改编,的",
        audioToSpeak = "这部热门电影是根据同名小说改编的"
    )
)

val bab215Stage4Part2Exercises = listOf(
    Exercise(
        id = "u215_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改编",
        targetPinyin = "gǎibiān",
        targetTranslation = "mengadaptasi (karya)",
        correctAnswer = "mengadaptasi (karya)",
        audioToSpeak = "改编",
        pictureOptions = listOf(
            PictureOption("u215_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u215_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u215_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u215_s4_p2_opt1_1", "mengadaptasi (karya)", "", R.drawable.art_edu_book_chinese, true)
        )
    ),

    Exercise(
        id = "u215_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结尾",
        targetPinyin = "jiéwěi",
        targetTranslation = "akhir / penutup cerita",
        correctAnswer = "akhir / penutup cerita",
        audioToSpeak = "结尾",
        pictureOptions = listOf(
            PictureOption("u215_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u215_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u215_s4_p2_opt2_1", "akhir / penutup cerita", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u215_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u215_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诞生",
        targetPinyin = "dànshēng",
        targetTranslation = "lahir / tercipta",
        correctAnswer = "lahir / tercipta",
        audioToSpeak = "诞生",
        pictureOptions = listOf(
            PictureOption("u215_s4_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u215_s4_p2_q3_pc1_opt3", "lahir / tercipta", "", R.drawable.art_person_murid, true),
            PictureOption("u215_s4_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u215_s4_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u215_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u215_s4_p2_m3_1", "诞生", "dànshēng", "lahir / tercipta"),
            MatchPairItem("u215_s4_p2_m3_2", "改编", "gǎibiān", "mengadaptasi (karya)"),
            MatchPairItem("u215_s4_p2_m3_3", "结尾", "jiéwěi", "akhir / penutup cerita")
        )
    ),

    Exercise(
        id = "u215_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengadaptasi (karya)",
        sentenceWithBlank = "改编 (________)",
        targetHanzi = "改编",
        targetPinyin = "gǎibiān",
        correctAnswer = "gaibian",
        keyboardKeys = listOf("g", "a", "i", "b", "n", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "改编"
    ),

    Exercise(
        id = "u215_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhir / penutup cerita",
        sentenceWithBlank = "结尾 (________)",
        targetHanzi = "结尾",
        targetPinyin = "jiéwěi",
        correctAnswer = "jiewei",
        keyboardKeys = listOf("j", "i", "e", "w", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "结尾"
    ),

    Exercise(
        id = "u215_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 篇 文章 的 结尾 写 得 非常 有力",
        targetPinyin = "Zhè piān wénzhāng de jiéwěi xiě de fēicháng yǒulì",
        targetTranslation = "Penutup artikel ini ditulis sangat kuat.",
        correctAnswer = "Penutup artikel ini ditulis sangat kuat.",
        audioToSpeak = "这篇文章的结尾写得非常有力",
        options = listOf(
            "Penutup artikel ini ditulis sangat kuat.",
            "Asal semua bersatu padu tidak ada kesulitan yang tak bisa diatasi.",
            "Cuaca hari ini sejuk, sangat cocok untuk mendaki santai di luar.",
            "Banyak penemuan hebat lahir dari kebutuhan sehari-hari."
        )
    ),

    Exercise(
        id = "u215_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "新 生命 的 诞生 给 全家 带来 了 无穷 喜悦",
        targetPinyin = "Xīn shēngmìng de dànshēng gěi quánjiā dàilái le wúqióng xǐyuè",
        targetTranslation = "Kelahiran kehidupan baru membawa sukacita tak terhingga bagi keluarga.",
        correctAnswer = "Kelahiran kehidupan baru membawa sukacita tak terhingga bagi keluarga.",
        illustrationRes = 0,
        audioToSpeak = "新生命的诞生给全家带来了无穷喜悦",
        options = listOf(
            "Kelahiran kehidupan baru membawa sukacita tak terhingga bagi keluarga.",
            "Mengantre setengah jam beberapa orang mulai tidak sabar.",
            "Topan membuat wilayah pesisir mengalami kerugian ekonomi berat.",
            "Kakek memegang mainan menghibur cucu kecil hingga tertawa terbahak."
        )
    ),

    Exercise(
        id = "u215_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penutup artikel ini ditulis sangat kuat.",
        targetHanzi = "这 篇 文章 的 结尾 写 得 非常 有力",
        targetPinyin = "Zhè piān wénzhāng de jiéwěi xiě de fēicháng yǒulì",
        wordChips = listOf("非常:fēicháng", "的:de", "写:xiě", "文章:wénzhāng", "有力:yǒulì", "结尾:jiéwěi", "得:de", "篇:piān", "这:Zhè"),
        correctAnswer = "这,篇,文章,的,结尾,写,得,非常,有力",
        illustrationRes = 0,
        audioToSpeak = "这篇文章的结尾写得非常有力"
    ),

    Exercise(
        id = "u215_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kelahiran kehidupan baru membawa sukacita tak terhingga bagi keluarga.",
        targetHanzi = "新 生命 的 诞生 给 全家 带来 了 无穷 喜悦",
        targetPinyin = "Xīn shēngmìng de dànshēng gěi quánjiā dàilái le wúqióng xǐyuè",
        wordChips = listOf("了:le", "喜悦:xǐyuè", "带来:dàilái", "诞生:dànshēng", "的:de", "新:Xīn", "全家:quánjiā", "生命:shēngmìng", "给:gěi", "无穷:wúqióng"),
        correctAnswer = "新,生命,的,诞生,给,全家,带来,了,无穷,喜悦",
        audioToSpeak = "新生命的诞生给全家带来了无穷喜悦"
    )
)
