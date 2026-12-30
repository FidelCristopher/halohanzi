package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab209Stage6Part1Exercises = listOf(
    Exercise(
        id = "u209_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别看他很低调其实是个象棋高手",
        targetPinyin = "Bié kàn tā hěn dīdiào qíshí shì ge xiàngqí gāoshǒu",
        targetTranslation = "Jangan lihat dia rendah hati, sebenarnya dia jagoan catur.",
        dialogueSpeakerText = "姐姐高中选的是理科数学成绩特别好",
        dialogueSpeakerPinyin = "Jiějie gāozhōng xuǎn de shì lǐkē shùxué chéngjì tèbié hǎo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("高手:gāoshǒu", "别:Bié", "个:ge", "很:hěn", "是:shì", "他:tā", "象棋:xiàngqí", "其实:qíshí", "看:kàn", "低调:dīdiào"),
        correctAnswer = "别,看,他,很,低调,其实,是,个,象棋,高手",
        audioToSpeak = "别看他很低调其实是个象棋高手"
    ),
    Exercise(
        id = "u209_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "姐姐高中选的是理科数学成绩特别好",
        targetPinyin = "Jiějie gāozhōng xuǎn de shì lǐkē shùxué chéngjì tèbié hǎo",
        targetTranslation = "Kakak saat SMA memilih jurusan IPA, nilai matematikanya sangat bagus.",
        dialogueSpeakerText = "别看他很低调其实是个象棋高手",
        dialogueSpeakerPinyin = "Bié kàn tā hěn dīdiào qíshí shì ge xiàngqí gāoshǒu",
        dialogueBlankIsFirst = false,
        wordChips = listOf("选:xuǎn", "好:hǎo", "的:de", "是:shì", "特别:tèbié", "成绩:chéngjì", "姐姐:Jiějie", "数学:shùxué", "理科:lǐkē", "高中:gāozhōng"),
        correctAnswer = "姐姐,高中,选,的,是,理科,数学,成绩,特别,好",
        audioToSpeak = "姐姐高中选的是理科数学成绩特别好"
    ),
    Exercise(
        id = "u209_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别看他很低调其实是个象棋高手",
        targetPinyin = "Bié kàn tā hěn dīdiào qíshí shì ge xiàngqí gāoshǒu",
        targetTranslation = "Jangan lihat dia rendah hati, sebenarnya dia jagoan catur.",
        sentenceWithBlank = "____ 看 他 很 低调 其实 是 个 象棋 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "高手:gāoshǒu", "个:ge", "很:hěn"),
        correctAnswer = "别,高手",
        audioToSpeak = "别看他很低调其实是个象棋高手"
    ),
    Exercise(
        id = "u209_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "姐姐高中选的是理科数学成绩特别好",
        targetPinyin = "Jiějie gāozhōng xuǎn de shì lǐkē shùxué chéngjì tèbié hǎo",
        targetTranslation = "Kakak saat SMA memilih jurusan IPA, nilai matematikanya sangat bagus.",
        sentenceWithBlank = "____ 高中 选 的 是 理科 数学 成绩 特别 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("姐姐:Jiějie", "好:hǎo", "选:xuǎn", "的:de"),
        correctAnswer = "姐姐,好",
        audioToSpeak = "姐姐高中选的是理科数学成绩特别好"
    ),
    Exercise(
        id = "u209_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高手",
        targetPinyin = "gāoshǒu",
        targetTranslation = "ahli / jagoan",
        correctAnswer = "ahli / jagoan",
        audioToSpeak = "高手",
        pictureOptions = listOf(
            PictureOption("u209_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u209_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u209_s6_p1_opt1_1", "ahli / jagoan", "", R.drawable.art_person_guru, true),
            PictureOption("u209_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u209_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理科",
        targetPinyin = "lǐkē",
        targetTranslation = "jurusan IPA / sains",
        correctAnswer = "jurusan IPA / sains",
        audioToSpeak = "理科",
        pictureOptions = listOf(
            PictureOption("u209_s6_p1_opt2_1", "jurusan IPA / sains", "", R.drawable.art_edu_study, true),
            PictureOption("u209_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u209_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u209_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u209_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总理",
        targetPinyin = "zǒnglǐ",
        targetTranslation = "perdana menteri",
        correctAnswer = "perdana menteri",
        audioToSpeak = "总理",
        pictureOptions = listOf(
            PictureOption("u209_s6_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u209_s6_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u209_s6_p1_q3_pc1_opt3", "perdana menteri", "", R.drawable.art_rel_uncle, true),
            PictureOption("u209_s6_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u209_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u209_s6_p1_m3_1", "高手", "gāoshǒu", "ahli / jagoan"),
            MatchPairItem("u209_s6_p1_m3_2", "理科", "lǐkē", "jurusan IPA / sains"),
            MatchPairItem("u209_s6_p1_m3_3", "总理", "zǒnglǐ", "perdana menteri")
        )
    ),

    Exercise(
        id = "u209_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ahli / jagoan",
        sentenceWithBlank = "高手 (________)",
        targetHanzi = "高手",
        targetPinyin = "gāoshǒu",
        correctAnswer = "gaoshou",
        keyboardKeys = listOf("g", "a", "o", "s", "h", "u", "e", "i", "n", "t", "l", "m"),
        audioToSpeak = "高手"
    ),

    Exercise(
        id = "u209_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jurusan IPA / sains",
        sentenceWithBlank = "理科 (________)",
        targetHanzi = "理科",
        targetPinyin = "lǐkē",
        correctAnswer = "like",
        keyboardKeys = listOf("l", "i", "k", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "理科"
    ),

    Exercise(
        id = "u209_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 看 他 很 低调 其实 是 个 象棋 高手",
        targetPinyin = "Bié kàn tā hěn dīdiào qíshí shì ge xiàngqí gāoshǒu",
        targetTranslation = "Jangan lihat dia rendah hati, sebenarnya dia jagoan catur.",
        correctAnswer = "Jangan lihat dia rendah hati, sebenarnya dia jagoan catur.",
        audioToSpeak = "别看他很低调其实是个象棋高手",
        options = listOf(
            "Jangan lihat dia rendah hati, sebenarnya dia jagoan catur.",
            "Berkat usaha semua orang masalah akhirnya berhasil diselesaikan.",
            "Dia berusaha mencairkan kecanggungan dengan cara humoris.",
            "Tolong segera berikan jawaban yang jelas kepada klien."
        )
    ),

    Exercise(
        id = "u209_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "姐姐 高中 选 的 是 理科 数学 成绩 特别 好",
        targetPinyin = "Jiějie gāozhōng xuǎn de shì lǐkē shùxué chéngjì tèbié hǎo",
        targetTranslation = "Kakak saat SMA memilih jurusan IPA, nilai matematikanya sangat bagus.",
        correctAnswer = "Kakak saat SMA memilih jurusan IPA, nilai matematikanya sangat bagus.",
        illustrationRes = 0,
        audioToSpeak = "姐姐高中选的是理科数学成绩特别好",
        options = listOf(
            "Kakak saat SMA memilih jurusan IPA, nilai matematikanya sangat bagus.",
            "Jangan lihat dia rendah hati, sebenarnya dia jagoan catur.",
            "Berita melaporkan pertemuan perdana menteri kedua negara.",
            "Di klub ini banyak jagoan bulu tangkis."
        )
    ),

    Exercise(
        id = "u209_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan lihat dia rendah hati, sebenarnya dia jagoan catur.",
        targetHanzi = "别 看 他 很 低调 其实 是 个 象棋 高手",
        targetPinyin = "Bié kàn tā hěn dīdiào qíshí shì ge xiàngqí gāoshǒu",
        wordChips = listOf("高手:gāoshǒu", "别:Bié", "个:ge", "很:hěn", "是:shì", "他:tā", "象棋:xiàngqí", "其实:qíshí", "看:kàn", "低调:dīdiào"),
        correctAnswer = "别,看,他,很,低调,其实,是,个,象棋,高手",
        illustrationRes = 0,
        audioToSpeak = "别看他很低调其实是个象棋高手"
    ),

    Exercise(
        id = "u209_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak saat SMA memilih jurusan IPA, nilai matematikanya sangat bagus.",
        targetHanzi = "姐姐 高中 选 的 是 理科 数学 成绩 特别 好",
        targetPinyin = "Jiějie gāozhōng xuǎn de shì lǐkē shùxué chéngjì tèbié hǎo",
        wordChips = listOf("选:xuǎn", "好:hǎo", "的:de", "是:shì", "特别:tèbié", "成绩:chéngjì", "姐姐:Jiějie", "数学:shùxué", "理科:lǐkē", "高中:gāozhōng"),
        correctAnswer = "姐姐,高中,选,的,是,理科,数学,成绩,特别,好",
        audioToSpeak = "姐姐高中选的是理科数学成绩特别好"
    )
)

val bab209Stage6Part2Exercises = listOf(
    Exercise(
        id = "u209_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理科",
        targetPinyin = "lǐkē",
        targetTranslation = "jurusan IPA / sains",
        correctAnswer = "jurusan IPA / sains",
        audioToSpeak = "理科",
        pictureOptions = listOf(
            PictureOption("u209_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u209_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u209_s6_p2_opt1_1", "jurusan IPA / sains", "", R.drawable.art_edu_study, true),
            PictureOption("u209_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u209_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总理",
        targetPinyin = "zǒnglǐ",
        targetTranslation = "perdana menteri",
        correctAnswer = "perdana menteri",
        audioToSpeak = "总理",
        pictureOptions = listOf(
            PictureOption("u209_s6_p2_opt2_1", "perdana menteri", "", R.drawable.art_rel_uncle, true),
            PictureOption("u209_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u209_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u209_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u209_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高手",
        targetPinyin = "gāoshǒu",
        targetTranslation = "ahli / jagoan",
        correctAnswer = "ahli / jagoan",
        audioToSpeak = "高手",
        pictureOptions = listOf(
            PictureOption("u209_s6_p2_q3_pc1_opt2", "ahli / jagoan", "", R.drawable.art_person_guru, true),
            PictureOption("u209_s6_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u209_s6_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u209_s6_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u209_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u209_s6_p2_m3_1", "高手", "gāoshǒu", "ahli / jagoan"),
            MatchPairItem("u209_s6_p2_m3_2", "理科", "lǐkē", "jurusan IPA / sains"),
            MatchPairItem("u209_s6_p2_m3_3", "总理", "zǒnglǐ", "perdana menteri")
        )
    ),

    Exercise(
        id = "u209_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jurusan IPA / sains",
        sentenceWithBlank = "理科 (________)",
        targetHanzi = "理科",
        targetPinyin = "lǐkē",
        correctAnswer = "like",
        keyboardKeys = listOf("l", "i", "k", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "理科"
    ),

    Exercise(
        id = "u209_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perdana menteri",
        sentenceWithBlank = "总理 (________)",
        targetHanzi = "总理",
        targetPinyin = "zǒnglǐ",
        correctAnswer = "zongli",
        keyboardKeys = listOf("z", "o", "n", "g", "l", "i", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "总理"
    ),

    Exercise(
        id = "u209_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新闻 报道 了 两 国 总理 会面 的 消息",
        targetPinyin = "Xīnwén bàodào le liǎng guó zǒnglǐ huìmiàn de xiāoxi",
        targetTranslation = "Berita melaporkan pertemuan perdana menteri kedua negara.",
        correctAnswer = "Berita melaporkan pertemuan perdana menteri kedua negara.",
        audioToSpeak = "新闻报道了两国总理会面的消息",
        options = listOf(
            "Berita melaporkan pertemuan perdana menteri kedua negara.",
            "Dia berusaha mencairkan kecanggungan dengan cara humoris.",
            "Tolong segera berikan jawaban yang jelas kepada klien.",
            "Usulan yang tidak masuk akal ini mendapat penolakan semua orang."
        )
    ),

    Exercise(
        id = "u209_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 家 俱乐部 里 藏着 不少 羽毛球 高手",
        targetPinyin = "Zhè jiā jùlèbù lǐ cángzhe bùshǎo yǔmáoqiú gāoshǒu",
        targetTranslation = "Di klub ini banyak jagoan bulu tangkis.",
        correctAnswer = "Di klub ini banyak jagoan bulu tangkis.",
        illustrationRes = 0,
        audioToSpeak = "这家俱乐部里藏着不少羽毛球高手",
        options = listOf(
            "Di klub ini banyak jagoan bulu tangkis.",
            "Kakak saat SMA memilih jurusan IPA, nilai matematikanya sangat bagus.",
            "Berita melaporkan pertemuan perdana menteri kedua negara.",
            "Semua orang bahu-membahu dengan cepat menyiapkan lokasi acara."
        )
    ),

    Exercise(
        id = "u209_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berita melaporkan pertemuan perdana menteri kedua negara.",
        targetHanzi = "新闻 报道 了 两 国 总理 会面 的 消息",
        targetPinyin = "Xīnwén bàodào le liǎng guó zǒnglǐ huìmiàn de xiāoxi",
        wordChips = listOf("新闻:Xīnwén", "消息:xiāoxi", "了:le", "两:liǎng", "的:de", "会面:huìmiàn", "总理:zǒnglǐ", "报道:bàodào", "国:guó"),
        correctAnswer = "新闻,报道,了,两,国,总理,会面,的,消息",
        illustrationRes = 0,
        audioToSpeak = "新闻报道了两国总理会面的消息"
    ),

    Exercise(
        id = "u209_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di klub ini banyak jagoan bulu tangkis.",
        targetHanzi = "这 家 俱乐部 里 藏着 不少 羽毛球 高手",
        targetPinyin = "Zhè jiā jùlèbù lǐ cángzhe bùshǎo yǔmáoqiú gāoshǒu",
        wordChips = listOf("不少:bùshǎo", "这:Zhè", "羽毛球:yǔmáoqiú", "里:lǐ", "家:jiā", "高手:gāoshǒu", "藏着:cángzhe", "俱乐部:jùlèbù"),
        correctAnswer = "这,家,俱乐部,里,藏着,不少,羽毛球,高手",
        audioToSpeak = "这家俱乐部里藏着不少羽毛球高手"
    )
)
