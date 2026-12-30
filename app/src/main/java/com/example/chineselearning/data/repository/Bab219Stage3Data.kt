package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab219Stage3Part1Exercises = listOf(
    Exercise(
        id = "u219_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春天辛勤播种秋天才能收获果实",
        targetPinyin = "Chūntiān xīnqín bōzhǒng qiūtiān cáinéng shōuhuò guǒshí",
        targetTranslation = "Rajin menabur benih di musim semi agar memanen di musim gugur.",
        dialogueSpeakerText = "现在很多农村都用机械帮忙种地了",
        dialogueSpeakerPinyin = "Xiànzài hěnduō nóngcūn dōu yòng jīxiè bāngmáng zhòngdì le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("才能:cáinéng", "播种:bōzhǒng", "收获:shōuhuò", "春天:Chūntiān", "辛勤:xīnqín", "秋天:qiūtiān", "果实:guǒshí"),
        correctAnswer = "春天,辛勤,播种,秋天,才能,收获,果实",
        audioToSpeak = "春天辛勤播种秋天才能收获果实"
    ),
    Exercise(
        id = "u219_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现在很多农村都用机械帮忙种地了",
        targetPinyin = "Xiànzài hěnduō nóngcūn dōu yòng jīxiè bāngmáng zhòngdì le",
        targetTranslation = "Sekarang banyak desa sudah memakai mesin membantu bertani.",
        dialogueSpeakerText = "春天辛勤播种秋天才能收获果实",
        dialogueSpeakerPinyin = "Chūntiān xīnqín bōzhǒng qiūtiān cáinéng shōuhuò guǒshí",
        dialogueBlankIsFirst = false,
        wordChips = listOf("帮忙:bāngmáng", "用:yòng", "农村:nóngcūn", "种地:zhòngdì", "现在:Xiànzài", "机械:jīxiè", "都:dōu", "了:le", "很多:hěnduō"),
        correctAnswer = "现在,很多,农村,都,用,机械,帮忙,种地,了",
        audioToSpeak = "现在很多农村都用机械帮忙种地了"
    ),
    Exercise(
        id = "u219_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春天辛勤播种秋天才能收获果实",
        targetPinyin = "Chūntiān xīnqín bōzhǒng qiūtiān cáinéng shōuhuò guǒshí",
        targetTranslation = "Rajin menabur benih di musim semi agar memanen di musim gugur.",
        sentenceWithBlank = "____ 辛勤 播种 秋天 才能 收获 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春天:Chūntiān", "果实:guǒshí", "才能:cáinéng", "播种:bōzhǒng"),
        correctAnswer = "春天,果实",
        audioToSpeak = "春天辛勤播种秋天才能收获果实"
    ),
    Exercise(
        id = "u219_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现在很多农村都用机械帮忙种地了",
        targetPinyin = "Xiànzài hěnduō nóngcūn dōu yòng jīxiè bāngmáng zhòngdì le",
        targetTranslation = "Sekarang banyak desa sudah memakai mesin membantu bertani.",
        sentenceWithBlank = "____ 很多 农村 都 用 机械 帮忙 种地 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现在:Xiànzài", "了:le", "帮忙:bāngmáng", "用:yòng"),
        correctAnswer = "现在,了",
        audioToSpeak = "现在很多农村都用机械帮忙种地了"
    ),
    Exercise(
        id = "u219_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "播种",
        targetPinyin = "bōzhǒng",
        targetTranslation = "menabur benih",
        correctAnswer = "menabur benih",
        audioToSpeak = "播种",
        pictureOptions = listOf(
            PictureOption("u219_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u219_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u219_s3_p1_opt1_1", "menabur benih", "", R.drawable.art_nature_flower, true),
            PictureOption("u219_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u219_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "种地",
        targetPinyin = "zhòngdì",
        targetTranslation = "bertani / menggarap sawah",
        correctAnswer = "bertani / menggarap sawah",
        audioToSpeak = "种地",
        pictureOptions = listOf(
            PictureOption("u219_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u219_s3_p1_opt2_1", "bertani / menggarap sawah", "", R.drawable.art_nature_flower, true),
            PictureOption("u219_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u219_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u219_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "钓鱼",
        targetPinyin = "diàoyú",
        targetTranslation = "memancing ikan",
        correctAnswer = "memancing ikan",
        audioToSpeak = "钓鱼",
        pictureOptions = listOf(
            PictureOption("u219_s3_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u219_s3_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u219_s3_p1_q3_pc1_opt4", "memancing ikan", "", R.drawable.art_nature_bird, true),
            PictureOption("u219_s3_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u219_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u219_s3_p1_m3_1", "播种", "bōzhǒng", "menabur benih"),
            MatchPairItem("u219_s3_p1_m3_2", "种地", "zhòngdì", "bertani / menggarap sawah"),
            MatchPairItem("u219_s3_p1_m3_3", "钓鱼", "diàoyú", "memancing ikan")
        )
    ),

    Exercise(
        id = "u219_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menabur benih",
        sentenceWithBlank = "播种 (________)",
        targetHanzi = "播种",
        targetPinyin = "bōzhǒng",
        correctAnswer = "bozhong",
        keyboardKeys = listOf("b", "o", "z", "h", "n", "g", "a", "e", "i", "u", "s", "t"),
        audioToSpeak = "播种"
    ),

    Exercise(
        id = "u219_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertani / menggarap sawah",
        sentenceWithBlank = "种地 (________)",
        targetHanzi = "种地",
        targetPinyin = "zhòngdì",
        correctAnswer = "zhongdi",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "d", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "种地"
    ),

    Exercise(
        id = "u219_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 辛勤 播种 秋天 才能 收获 果实",
        targetPinyin = "Chūntiān xīnqín bōzhǒng qiūtiān cáinéng shōuhuò guǒshí",
        targetTranslation = "Rajin menabur benih di musim semi agar memanen di musim gugur.",
        correctAnswer = "Rajin menabur benih di musim semi agar memanen di musim gugur.",
        audioToSpeak = "春天辛勤播种秋天才能收获果实",
        options = listOf(
            "Rajin menabur benih di musim semi agar memanen di musim gugur.",
            "Sol sepatu lari ini sangat elastis.",
            "Sekarang banyak desa sudah memakai mesin membantu bertani.",
            "Akhir pekan ayah suka memancing tenang di tepi danau pinggiran kota."
        )
    ),

    Exercise(
        id = "u219_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现在 很多 农村 都 用 机械 帮忙 种地 了",
        targetPinyin = "Xiànzài hěnduō nóngcūn dōu yòng jīxiè bāngmáng zhòngdì le",
        targetTranslation = "Sekarang banyak desa sudah memakai mesin membantu bertani.",
        correctAnswer = "Sekarang banyak desa sudah memakai mesin membantu bertani.",
        illustrationRes = 0,
        audioToSpeak = "现在很多农村都用机械帮忙种地了",
        options = listOf(
            "Sekarang banyak desa sudah memakai mesin membantu bertani.",
            "Meski pekerjaan sibuk dia tetap rutin olahraga tiga kali seminggu.",
            "Beberapa tahun ini pertukaran budaya kedua negara sangat intens.",
            "Bertahun-tahun tak jumpa dia masih tetap menjaga semangat dulunya."
        )
    ),

    Exercise(
        id = "u219_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rajin menabur benih di musim semi agar memanen di musim gugur.",
        targetHanzi = "春天 辛勤 播种 秋天 才能 收获 果实",
        targetPinyin = "Chūntiān xīnqín bōzhǒng qiūtiān cáinéng shōuhuò guǒshí",
        wordChips = listOf("才能:cáinéng", "播种:bōzhǒng", "收获:shōuhuò", "春天:Chūntiān", "辛勤:xīnqín", "秋天:qiūtiān", "果实:guǒshí"),
        correctAnswer = "春天,辛勤,播种,秋天,才能,收获,果实",
        illustrationRes = 0,
        audioToSpeak = "春天辛勤播种秋天才能收获果实"
    ),

    Exercise(
        id = "u219_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekarang banyak desa sudah memakai mesin membantu bertani.",
        targetHanzi = "现在 很多 农村 都 用 机械 帮忙 种地 了",
        targetPinyin = "Xiànzài hěnduō nóngcūn dōu yòng jīxiè bāngmáng zhòngdì le",
        wordChips = listOf("帮忙:bāngmáng", "用:yòng", "农村:nóngcūn", "种地:zhòngdì", "现在:Xiànzài", "机械:jīxiè", "都:dōu", "了:le", "很多:hěnduō"),
        correctAnswer = "现在,很多,农村,都,用,机械,帮忙,种地,了",
        audioToSpeak = "现在很多农村都用机械帮忙种地了"
    )
)

val bab219Stage3Part2Exercises = listOf(
    Exercise(
        id = "u219_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "种地",
        targetPinyin = "zhòngdì",
        targetTranslation = "bertani / menggarap sawah",
        correctAnswer = "bertani / menggarap sawah",
        audioToSpeak = "种地",
        pictureOptions = listOf(
            PictureOption("u219_s3_p2_opt1_1", "bertani / menggarap sawah", "", R.drawable.art_nature_flower, true),
            PictureOption("u219_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u219_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u219_s3_p2_opt1_4", "bunga", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u219_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "钓鱼",
        targetPinyin = "diàoyú",
        targetTranslation = "memancing ikan",
        correctAnswer = "memancing ikan",
        audioToSpeak = "钓鱼",
        pictureOptions = listOf(
            PictureOption("u219_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u219_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u219_s3_p2_opt2_1", "memancing ikan", "", R.drawable.art_nature_bird, true),
            PictureOption("u219_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u219_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "播种",
        targetPinyin = "bōzhǒng",
        targetTranslation = "menabur benih",
        correctAnswer = "menabur benih",
        audioToSpeak = "播种",
        pictureOptions = listOf(
            PictureOption("u219_s3_p2_q3_pc1_opt2", "menabur benih", "", R.drawable.art_nature_flower, true),
            PictureOption("u219_s3_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u219_s3_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u219_s3_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u219_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u219_s3_p2_m3_1", "播种", "bōzhǒng", "menabur benih"),
            MatchPairItem("u219_s3_p2_m3_2", "种地", "zhòngdì", "bertani / menggarap sawah"),
            MatchPairItem("u219_s3_p2_m3_3", "钓鱼", "diàoyú", "memancing ikan")
        )
    ),

    Exercise(
        id = "u219_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertani / menggarap sawah",
        sentenceWithBlank = "种地 (________)",
        targetHanzi = "种地",
        targetPinyin = "zhòngdì",
        correctAnswer = "zhongdi",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "d", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "种地"
    ),

    Exercise(
        id = "u219_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memancing ikan",
        sentenceWithBlank = "钓鱼 (________)",
        targetHanzi = "钓鱼",
        targetPinyin = "diàoyú",
        correctAnswer = "diaoyu",
        keyboardKeys = listOf("d", "i", "a", "o", "y", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "钓鱼"
    ),

    Exercise(
        id = "u219_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 爸爸 喜欢 去 郊外 湖边 安静 地 钓鱼",
        targetPinyin = "Zhōumò bàba xǐhuan qù jiāowài húbiān ānjìng de diàoyú",
        targetTranslation = "Akhir pekan ayah suka memancing tenang di tepi danau pinggiran kota.",
        correctAnswer = "Akhir pekan ayah suka memancing tenang di tepi danau pinggiran kota.",
        audioToSpeak = "周末爸爸喜欢去郊外湖边安静地钓鱼",
        options = listOf(
            "Akhir pekan ayah suka memancing tenang di tepi danau pinggiran kota.",
            "Rajin menabur benih di musim semi agar memanen di musim gugur.",
            "Sekarang banyak desa sudah memakai mesin membantu bertani.",
            "Memancing selain merilekskan hati juga melatih kesabaran."
        )
    ),

    Exercise(
        id = "u219_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "钓鱼 既 能 放松 心情 又 能 锻炼 耐心",
        targetPinyin = "Diàoyú jì néng fàngsōng xīnqíng yòu néng duànliàn nàixīn",
        targetTranslation = "Memancing selain merilekskan hati juga melatih kesabaran.",
        correctAnswer = "Memancing selain merilekskan hati juga melatih kesabaran.",
        illustrationRes = 0,
        audioToSpeak = "钓鱼既能放松心情又能锻炼耐心",
        options = listOf(
            "Memancing selain merilekskan hati juga melatih kesabaran.",
            "Beberapa tahun ini pertukaran budaya kedua negara sangat intens.",
            "Bertahun-tahun tak jumpa dia masih tetap menjaga semangat dulunya.",
            "Di landasan bandara pesawat lepas landas dan mendarat sangat kerap."
        )
    ),

    Exercise(
        id = "u219_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan ayah suka memancing tenang di tepi danau pinggiran kota.",
        targetHanzi = "周末 爸爸 喜欢 去 郊外 湖边 安静 地 钓鱼",
        targetPinyin = "Zhōumò bàba xǐhuan qù jiāowài húbiān ānjìng de diàoyú",
        wordChips = listOf("去:qù", "郊外:jiāowài", "周末:Zhōumò", "安静:ānjìng", "喜欢:xǐhuan", "地:de", "钓鱼:diàoyú", "湖边:húbiān", "爸爸:bàba"),
        correctAnswer = "周末,爸爸,喜欢,去,郊外,湖边,安静,地,钓鱼",
        illustrationRes = 0,
        audioToSpeak = "周末爸爸喜欢去郊外湖边安静地钓鱼"
    ),

    Exercise(
        id = "u219_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memancing selain merilekskan hati juga melatih kesabaran.",
        targetHanzi = "钓鱼 既 能 放松 心情 又 能 锻炼 耐心",
        targetPinyin = "Diàoyú jì néng fàngsōng xīnqíng yòu néng duànliàn nàixīn",
        wordChips = listOf("能:néng", "耐心:nàixīn", "既:jì", "放松:fàngsōng", "心情:xīnqíng", "钓鱼:Diàoyú", "又:yòu", "锻炼:duànliàn", "能:néng"),
        correctAnswer = "钓鱼,既,能,放松,心情,又,能,锻炼,耐心",
        audioToSpeak = "钓鱼既能放松心情又能锻炼耐心"
    )
)
