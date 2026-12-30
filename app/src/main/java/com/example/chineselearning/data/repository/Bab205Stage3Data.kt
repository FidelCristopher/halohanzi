package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab205Stage3Part1Exercises = listOf(
    Exercise(
        id = "u205_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这次比赛我们队的排名上升了三位",
        targetPinyin = "Zhè cì bǐsài wǒmen duì de páimíng shàngshēng le sān wèi",
        targetTranslation = "Di lomba kali ini peringkat tim kita naik tiga posisi.",
        dialogueSpeakerText = "这条街道是以一位科学家的名字命名的",
        dialogueSpeakerPinyin = "Zhè tiáo jiēdào shì yǐ yí wèi kēxuéjiā de míngzi mìngmíng de",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这:Zhè", "比赛:bǐsài", "位:wèi", "排名:páimíng", "我们:wǒmen", "队:duì", "三:sān", "上升:shàngshēng", "了:le", "的:de", "次:cì"),
        correctAnswer = "这,次,比赛,我们,队,的,排名,上升,了,三,位",
        audioToSpeak = "这次比赛我们队的排名上升了三位"
    ),
    Exercise(
        id = "u205_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条街道是以一位科学家的名字命名的",
        targetPinyin = "Zhè tiáo jiēdào shì yǐ yí wèi kēxuéjiā de míngzi mìngmíng de",
        targetTranslation = "Jalan ini dinamai menurut nama seorang ilmuwan.",
        dialogueSpeakerText = "这次比赛我们队的排名上升了三位",
        dialogueSpeakerPinyin = "Zhè cì bǐsài wǒmen duì de páimíng shàngshēng le sān wèi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("命名:mìngmíng", "以:yǐ", "名字:míngzi", "是:shì", "条:tiáo", "这:Zhè", "街道:jiēdào", "的:de", "一:yí", "位:wèi", "科学家:kēxuéjiā", "的:de"),
        correctAnswer = "这,条,街道,是,以,一,位,科学家,的,名字,命名,的",
        audioToSpeak = "这条街道是以一位科学家的名字命名的"
    ),
    Exercise(
        id = "u205_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这次比赛我们队的排名上升了三位",
        targetPinyin = "Zhè cì bǐsài wǒmen duì de páimíng shàngshēng le sān wèi",
        targetTranslation = "Di lomba kali ini peringkat tim kita naik tiga posisi.",
        sentenceWithBlank = "____ 次 比赛 我们 队 的 排名 上升 了 三 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "位:wèi", "比赛:bǐsài", "排名:páimíng"),
        correctAnswer = "这,位",
        audioToSpeak = "这次比赛我们队的排名上升了三位"
    ),
    Exercise(
        id = "u205_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条街道是以一位科学家的名字命名的",
        targetPinyin = "Zhè tiáo jiēdào shì yǐ yí wèi kēxuéjiā de míngzi mìngmíng de",
        targetTranslation = "Jalan ini dinamai menurut nama seorang ilmuwan.",
        sentenceWithBlank = "____ 条 街道 是 以 一 位 科学家 的 名字 命名 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "的:de", "命名:mìngmíng", "以:yǐ"),
        correctAnswer = "这,的",
        audioToSpeak = "这条街道是以一位科学家的名字命名的"
    ),
    Exercise(
        id = "u205_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "排名",
        targetPinyin = "páimíng",
        targetTranslation = "peringkat / ranking",
        correctAnswer = "peringkat / ranking",
        audioToSpeak = "排名",
        pictureOptions = listOf(
            PictureOption("u205_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u205_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u205_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u205_s3_p1_opt1_1", "peringkat / ranking", "", R.drawable.art_edu_exam_test, true)
        )
    ),

    Exercise(
        id = "u205_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "命名",
        targetPinyin = "mìngmíng",
        targetTranslation = "menamai / memberi nama",
        correctAnswer = "menamai / memberi nama",
        audioToSpeak = "命名",
        pictureOptions = listOf(
            PictureOption("u205_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u205_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u205_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u205_s3_p1_opt2_1", "menamai / memberi nama", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u205_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "岗位",
        targetPinyin = "gǎngwèi",
        targetTranslation = "posisi kerja / pos tugas",
        correctAnswer = "posisi kerja / pos tugas",
        audioToSpeak = "岗位",
        pictureOptions = listOf(
            PictureOption("u205_s3_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u205_s3_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u205_s3_p1_q3_pc1_opt3", "posisi kerja / pos tugas", "", R.drawable.art_work_office, true),
            PictureOption("u205_s3_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u205_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u205_s3_p1_m3_1", "排名", "páimíng", "peringkat / ranking"),
            MatchPairItem("u205_s3_p1_m3_2", "命名", "mìngmíng", "menamai / memberi nama"),
            MatchPairItem("u205_s3_p1_m3_3", "岗位", "gǎngwèi", "posisi kerja / pos tugas")
        )
    ),

    Exercise(
        id = "u205_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peringkat / ranking",
        sentenceWithBlank = "排名 (________)",
        targetHanzi = "排名",
        targetPinyin = "páimíng",
        correctAnswer = "paiming",
        keyboardKeys = listOf("p", "a", "i", "m", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "排名"
    ),

    Exercise(
        id = "u205_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menamai / memberi nama",
        sentenceWithBlank = "命名 (________)",
        targetHanzi = "命名",
        targetPinyin = "mìngmíng",
        correctAnswer = "mingming",
        keyboardKeys = listOf("m", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "命名"
    ),

    Exercise(
        id = "u205_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 次 比赛 我们 队 的 排名 上升 了 三 位",
        targetPinyin = "Zhè cì bǐsài wǒmen duì de páimíng shàngshēng le sān wèi",
        targetTranslation = "Di lomba kali ini peringkat tim kita naik tiga posisi.",
        correctAnswer = "Di lomba kali ini peringkat tim kita naik tiga posisi.",
        audioToSpeak = "这次比赛我们队的排名上升了三位",
        options = listOf(
            "Di lomba kali ini peringkat tim kita naik tiga posisi.",
            "Guru sangat mengapresiasi kemampuannya berpikir mandiri.",
            "Jalan ini dinamai menurut nama seorang ilmuwan.",
            "Di posisi kerja apa pun harus menjalankan tugas dengan penuh tanggung jawab."
        )
    ),

    Exercise(
        id = "u205_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 条 街道 是 以 一 位 科学家 的 名字 命名 的",
        targetPinyin = "Zhè tiáo jiēdào shì yǐ yí wèi kēxuéjiā de míngzi mìngmíng de",
        targetTranslation = "Jalan ini dinamai menurut nama seorang ilmuwan.",
        correctAnswer = "Jalan ini dinamai menurut nama seorang ilmuwan.",
        illustrationRes = 0,
        audioToSpeak = "这条街道是以一位科学家的名字命名的",
        options = listOf(
            "Jalan ini dinamai menurut nama seorang ilmuwan.",
            "Kalau tidak tahu tanyalah, jangan diam karena gengsi.",
            "Semakin besar kekuasaan semakin berat pula tanggung jawabnya.",
            "Kesepakatan penting tidak boleh hanya sebatas lisan."
        )
    ),

    Exercise(
        id = "u205_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di lomba kali ini peringkat tim kita naik tiga posisi.",
        targetHanzi = "这 次 比赛 我们 队 的 排名 上升 了 三 位",
        targetPinyin = "Zhè cì bǐsài wǒmen duì de páimíng shàngshēng le sān wèi",
        wordChips = listOf("这:Zhè", "比赛:bǐsài", "位:wèi", "排名:páimíng", "我们:wǒmen", "队:duì", "三:sān", "上升:shàngshēng", "了:le", "的:de", "次:cì"),
        correctAnswer = "这,次,比赛,我们,队,的,排名,上升,了,三,位",
        illustrationRes = 0,
        audioToSpeak = "这次比赛我们队的排名上升了三位"
    ),

    Exercise(
        id = "u205_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalan ini dinamai menurut nama seorang ilmuwan.",
        targetHanzi = "这 条 街道 是 以 一 位 科学家 的 名字 命名 的",
        targetPinyin = "Zhè tiáo jiēdào shì yǐ yí wèi kēxuéjiā de míngzi mìngmíng de",
        wordChips = listOf("命名:mìngmíng", "以:yǐ", "名字:míngzi", "是:shì", "条:tiáo", "这:Zhè", "街道:jiēdào", "的:de", "一:yí", "位:wèi", "科学家:kēxuéjiā", "的:de"),
        correctAnswer = "这,条,街道,是,以,一,位,科学家,的,名字,命名,的",
        audioToSpeak = "这条街道是以一位科学家的名字命名的"
    )
)

val bab205Stage3Part2Exercises = listOf(
    Exercise(
        id = "u205_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "命名",
        targetPinyin = "mìngmíng",
        targetTranslation = "menamai / memberi nama",
        correctAnswer = "menamai / memberi nama",
        audioToSpeak = "命名",
        pictureOptions = listOf(
            PictureOption("u205_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u205_s3_p2_opt1_1", "menamai / memberi nama", "", R.drawable.art_work_clipboard, true),
            PictureOption("u205_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u205_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u205_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "岗位",
        targetPinyin = "gǎngwèi",
        targetTranslation = "posisi kerja / pos tugas",
        correctAnswer = "posisi kerja / pos tugas",
        audioToSpeak = "岗位",
        pictureOptions = listOf(
            PictureOption("u205_s3_p2_opt2_1", "posisi kerja / pos tugas", "", R.drawable.art_work_office, true),
            PictureOption("u205_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u205_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u205_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u205_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "排名",
        targetPinyin = "páimíng",
        targetTranslation = "peringkat / ranking",
        correctAnswer = "peringkat / ranking",
        audioToSpeak = "排名",
        pictureOptions = listOf(
            PictureOption("u205_s3_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u205_s3_p2_q3_pc1_opt3", "peringkat / ranking", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u205_s3_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u205_s3_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u205_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u205_s3_p2_m3_1", "排名", "páimíng", "peringkat / ranking"),
            MatchPairItem("u205_s3_p2_m3_2", "命名", "mìngmíng", "menamai / memberi nama"),
            MatchPairItem("u205_s3_p2_m3_3", "岗位", "gǎngwèi", "posisi kerja / pos tugas")
        )
    ),

    Exercise(
        id = "u205_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menamai / memberi nama",
        sentenceWithBlank = "命名 (________)",
        targetHanzi = "命名",
        targetPinyin = "mìngmíng",
        correctAnswer = "mingming",
        keyboardKeys = listOf("m", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "命名"
    ),

    Exercise(
        id = "u205_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "posisi kerja / pos tugas",
        sentenceWithBlank = "岗位 (________)",
        targetHanzi = "岗位",
        targetPinyin = "gǎngwèi",
        correctAnswer = "gangwei",
        keyboardKeys = listOf("g", "a", "n", "w", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "岗位"
    ),

    Exercise(
        id = "u205_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不管 在 什么 岗位 都 要 尽职尽责",
        targetPinyin = "Bùguǎn zài shénme gǎngwèi dōu yào jìnzhíjìnzé",
        targetTranslation = "Di posisi kerja apa pun harus menjalankan tugas dengan penuh tanggung jawab.",
        correctAnswer = "Di posisi kerja apa pun harus menjalankan tugas dengan penuh tanggung jawab.",
        audioToSpeak = "不管在什么岗位都要尽职尽责",
        options = listOf(
            "Di posisi kerja apa pun harus menjalankan tugas dengan penuh tanggung jawab.",
            "Di lomba kali ini peringkat tim kita naik tiga posisi.",
            "Jalan ini dinamai menurut nama seorang ilmuwan.",
            "Tahun ini perusahaan membuka banyak posisi untuk lulusan baru."
        )
    ),

    Exercise(
        id = "u205_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今年 公司 开放 了 许多 适合 毕业生 的 岗位",
        targetPinyin = "Jīnnián gōngsī kāifàng le xǔduō shìhé bìyèshēng de gǎngwèi",
        targetTranslation = "Tahun ini perusahaan membuka banyak posisi untuk lulusan baru.",
        correctAnswer = "Tahun ini perusahaan membuka banyak posisi untuk lulusan baru.",
        illustrationRes = 0,
        audioToSpeak = "今年公司开放了许多适合毕业生的岗位",
        options = listOf(
            "Tahun ini perusahaan membuka banyak posisi untuk lulusan baru.",
            "Semakin besar kekuasaan semakin berat pula tanggung jawabnya.",
            "Kesepakatan penting tidak boleh hanya sebatas lisan.",
            "Terima kasih sudah berkenan hadir di acara kumpul hari ini."
        )
    ),

    Exercise(
        id = "u205_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di posisi kerja apa pun harus menjalankan tugas dengan penuh tanggung jawab.",
        targetHanzi = "不管 在 什么 岗位 都 要 尽职尽责",
        targetPinyin = "Bùguǎn zài shénme gǎngwèi dōu yào jìnzhíjìnzé",
        wordChips = listOf("都:dōu", "在:zài", "尽职尽责:jìnzhíjìnzé", "要:yào", "什么:shénme", "岗位:gǎngwèi", "不管:Bùguǎn"),
        correctAnswer = "不管,在,什么,岗位,都,要,尽职尽责",
        illustrationRes = 0,
        audioToSpeak = "不管在什么岗位都要尽职尽责"
    ),

    Exercise(
        id = "u205_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahun ini perusahaan membuka banyak posisi untuk lulusan baru.",
        targetHanzi = "今年 公司 开放 了 许多 适合 毕业生 的 岗位",
        targetPinyin = "Jīnnián gōngsī kāifàng le xǔduō shìhé bìyèshēng de gǎngwèi",
        wordChips = listOf("开放:kāifàng", "了:le", "今年:Jīnnián", "公司:gōngsī", "岗位:gǎngwèi", "毕业生:bìyèshēng", "的:de", "适合:shìhé", "许多:xǔduō"),
        correctAnswer = "今年,公司,开放,了,许多,适合,毕业生,的,岗位",
        audioToSpeak = "今年公司开放了许多适合毕业生的岗位"
    )
)
