package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab205Stage4Part1Exercises = listOf(
    Exercise(
        id = "u205_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "不懂就问千万别因为爱面子不开口",
        targetPinyin = "Bùdǒng jiù wèn qiānwàn bié yīnwèi ài miànzi bù kāikǒu",
        targetTranslation = "Kalau tidak tahu tanyalah, jangan diam karena gengsi.",
        dialogueSpeakerText = "权力越大承担的责任也就越重",
        dialogueSpeakerPinyin = "Quánlì yuè dà chéngdān de zérèn yě jiù yuè zhòng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("不:bù", "开口:kāikǒu", "不懂:Bùdǒng", "因为:yīnwèi", "爱:ài", "千万:qiānwàn", "面子:miànzi", "别:bié", "就:jiù", "问:wèn"),
        correctAnswer = "不懂,就,问,千万,别,因为,爱,面子,不,开口",
        audioToSpeak = "不懂就问千万别因为爱面子不开口"
    ),
    Exercise(
        id = "u205_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "权力越大承担的责任也就越重",
        targetPinyin = "Quánlì yuè dà chéngdān de zérèn yě jiù yuè zhòng",
        targetTranslation = "Semakin besar kekuasaan semakin berat pula tanggung jawabnya.",
        dialogueSpeakerText = "不懂就问千万别因为爱面子不开口",
        dialogueSpeakerPinyin = "Bùdǒng jiù wèn qiānwàn bié yīnwèi ài miànzi bù kāikǒu",
        dialogueBlankIsFirst = false,
        wordChips = listOf("大:dà", "权力:Quánlì", "责任:zérèn", "重:zhòng", "越:yuè", "的:de", "就:jiù", "越:yuè", "也:yě", "承担:chéngdān"),
        correctAnswer = "权力,越,大,承担,的,责任,也,就,越,重",
        audioToSpeak = "权力越大承担的责任也就越重"
    ),
    Exercise(
        id = "u205_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "不懂就问千万别因为爱面子不开口",
        targetPinyin = "Bùdǒng jiù wèn qiānwàn bié yīnwèi ài miànzi bù kāikǒu",
        targetTranslation = "Kalau tidak tahu tanyalah, jangan diam karena gengsi.",
        sentenceWithBlank = "____ 就 问 千万 别 因为 爱 面子 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("不懂:Bùdǒng", "开口:kāikǒu", "不:bù", "因为:yīnwèi"),
        correctAnswer = "不懂,开口",
        audioToSpeak = "不懂就问千万别因为爱面子不开口"
    ),
    Exercise(
        id = "u205_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "权力越大承担的责任也就越重",
        targetPinyin = "Quánlì yuè dà chéngdān de zérèn yě jiù yuè zhòng",
        targetTranslation = "Semakin besar kekuasaan semakin berat pula tanggung jawabnya.",
        sentenceWithBlank = "____ 越 大 承担 的 责任 也 就 越 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("权力:Quánlì", "重:zhòng", "大:dà", "责任:zérèn"),
        correctAnswer = "权力,重",
        audioToSpeak = "权力越大承担的责任也就越重"
    ),
    Exercise(
        id = "u205_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面子",
        targetPinyin = "miànzi",
        targetTranslation = "muka / gengsi / kehormatan",
        correctAnswer = "muka / gengsi / kehormatan",
        audioToSpeak = "面子",
        pictureOptions = listOf(
            PictureOption("u205_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u205_s4_p1_opt1_1", "muka / gengsi / kehormatan", "", R.drawable.art_body_face, true),
            PictureOption("u205_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u205_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u205_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "权力",
        targetPinyin = "quánlì",
        targetTranslation = "kekuasaan / wewenang",
        correctAnswer = "kekuasaan / wewenang",
        audioToSpeak = "权力",
        pictureOptions = listOf(
            PictureOption("u205_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u205_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u205_s4_p1_opt2_1", "kekuasaan / wewenang", "", R.drawable.art_sport_running, true),
            PictureOption("u205_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u205_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "口头",
        targetPinyin = "kǒutóu",
        targetTranslation = "lisan / secara verbal",
        correctAnswer = "lisan / secara verbal",
        audioToSpeak = "口头",
        pictureOptions = listOf(
            PictureOption("u205_s4_p1_q3_pc1_opt2", "lisan / secara verbal", "", R.drawable.art_body_mouth, true),
            PictureOption("u205_s4_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u205_s4_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u205_s4_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u205_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u205_s4_p1_m3_1", "面子", "miànzi", "muka / gengsi / kehormatan"),
            MatchPairItem("u205_s4_p1_m3_2", "权力", "quánlì", "kekuasaan / wewenang"),
            MatchPairItem("u205_s4_p1_m3_3", "口头", "kǒutóu", "lisan / secara verbal")
        )
    ),

    Exercise(
        id = "u205_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "muka / gengsi / kehormatan",
        sentenceWithBlank = "面子 (________)",
        targetHanzi = "面子",
        targetPinyin = "miànzi",
        correctAnswer = "mianzi",
        keyboardKeys = listOf("m", "i", "a", "n", "z", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "面子"
    ),

    Exercise(
        id = "u205_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kekuasaan / wewenang",
        sentenceWithBlank = "权力 (________)",
        targetHanzi = "权力",
        targetPinyin = "quánlì",
        correctAnswer = "quanli",
        keyboardKeys = listOf("q", "u", "a", "n", "l", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "权力"
    ),

    Exercise(
        id = "u205_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不懂 就 问 千万 别 因为 爱 面子 不 开口",
        targetPinyin = "Bùdǒng jiù wèn qiānwàn bié yīnwèi ài miànzi bù kāikǒu",
        targetTranslation = "Kalau tidak tahu tanyalah, jangan diam karena gengsi.",
        correctAnswer = "Kalau tidak tahu tanyalah, jangan diam karena gengsi.",
        audioToSpeak = "不懂就问千万别因为爱面子不开口",
        options = listOf(
            "Kalau tidak tahu tanyalah, jangan diam karena gengsi.",
            "Jalan ini dinamai menurut nama seorang ilmuwan.",
            "Di posisi kerja apa pun harus menjalankan tugas dengan penuh tanggung jawab.",
            "Tahun ini perusahaan membuka banyak posisi untuk lulusan baru."
        )
    ),

    Exercise(
        id = "u205_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "权力 越 大 承担 的 责任 也 就 越 重",
        targetPinyin = "Quánlì yuè dà chéngdān de zérèn yě jiù yuè zhòng",
        targetTranslation = "Semakin besar kekuasaan semakin berat pula tanggung jawabnya.",
        correctAnswer = "Semakin besar kekuasaan semakin berat pula tanggung jawabnya.",
        illustrationRes = 0,
        audioToSpeak = "权力越大承担的责任也就越重",
        options = listOf(
            "Semakin besar kekuasaan semakin berat pula tanggung jawabnya.",
            "Terima kasih sudah berkenan hadir di acara kumpul hari ini.",
            "Kami sudah memesan lapangan untuk pertandingan bulu tangkis.",
            "Tolong beri tahu dokter bagian mana tepatnya yang sakit."
        )
    ),

    Exercise(
        id = "u205_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kalau tidak tahu tanyalah, jangan diam karena gengsi.",
        targetHanzi = "不懂 就 问 千万 别 因为 爱 面子 不 开口",
        targetPinyin = "Bùdǒng jiù wèn qiānwàn bié yīnwèi ài miànzi bù kāikǒu",
        wordChips = listOf("不:bù", "开口:kāikǒu", "不懂:Bùdǒng", "因为:yīnwèi", "爱:ài", "千万:qiānwàn", "面子:miànzi", "别:bié", "就:jiù", "问:wèn"),
        correctAnswer = "不懂,就,问,千万,别,因为,爱,面子,不,开口",
        illustrationRes = 0,
        audioToSpeak = "不懂就问千万别因为爱面子不开口"
    ),

    Exercise(
        id = "u205_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semakin besar kekuasaan semakin berat pula tanggung jawabnya.",
        targetHanzi = "权力 越 大 承担 的 责任 也 就 越 重",
        targetPinyin = "Quánlì yuè dà chéngdān de zérèn yě jiù yuè zhòng",
        wordChips = listOf("大:dà", "权力:Quánlì", "责任:zérèn", "重:zhòng", "越:yuè", "的:de", "就:jiù", "越:yuè", "也:yě", "承担:chéngdān"),
        correctAnswer = "权力,越,大,承担,的,责任,也,就,越,重",
        audioToSpeak = "权力越大承担的责任也就越重"
    )
)

val bab205Stage4Part2Exercises = listOf(
    Exercise(
        id = "u205_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "权力",
        targetPinyin = "quánlì",
        targetTranslation = "kekuasaan / wewenang",
        correctAnswer = "kekuasaan / wewenang",
        audioToSpeak = "权力",
        pictureOptions = listOf(
            PictureOption("u205_s4_p2_opt1_1", "kekuasaan / wewenang", "", R.drawable.art_sport_running, true),
            PictureOption("u205_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u205_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u205_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u205_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "口头",
        targetPinyin = "kǒutóu",
        targetTranslation = "lisan / secara verbal",
        correctAnswer = "lisan / secara verbal",
        audioToSpeak = "口头",
        pictureOptions = listOf(
            PictureOption("u205_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u205_s4_p2_opt2_1", "lisan / secara verbal", "", R.drawable.art_body_mouth, true),
            PictureOption("u205_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u205_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u205_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面子",
        targetPinyin = "miànzi",
        targetTranslation = "muka / gengsi / kehormatan",
        correctAnswer = "muka / gengsi / kehormatan",
        audioToSpeak = "面子",
        pictureOptions = listOf(
            PictureOption("u205_s4_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u205_s4_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u205_s4_p2_q3_pc1_opt1", "muka / gengsi / kehormatan", "", R.drawable.art_body_face, true),
            PictureOption("u205_s4_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u205_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u205_s4_p2_m3_1", "面子", "miànzi", "muka / gengsi / kehormatan"),
            MatchPairItem("u205_s4_p2_m3_2", "权力", "quánlì", "kekuasaan / wewenang"),
            MatchPairItem("u205_s4_p2_m3_3", "口头", "kǒutóu", "lisan / secara verbal")
        )
    ),

    Exercise(
        id = "u205_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kekuasaan / wewenang",
        sentenceWithBlank = "权力 (________)",
        targetHanzi = "权力",
        targetPinyin = "quánlì",
        correctAnswer = "quanli",
        keyboardKeys = listOf("q", "u", "a", "n", "l", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "权力"
    ),

    Exercise(
        id = "u205_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lisan / secara verbal",
        sentenceWithBlank = "口头 (________)",
        targetHanzi = "口头",
        targetPinyin = "kǒutóu",
        correctAnswer = "koutou",
        keyboardKeys = listOf("k", "o", "u", "t", "a", "e", "i", "n", "g", "h", "s", "l"),
        audioToSpeak = "口头"
    ),

    Exercise(
        id = "u205_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "重要 的 约定 不能 只 停留在 口头 上",
        targetPinyin = "Zhòngyào de yuēdìng bùnéng zhǐ tíngliúzài kǒutóu shàng",
        targetTranslation = "Kesepakatan penting tidak boleh hanya sebatas lisan.",
        correctAnswer = "Kesepakatan penting tidak boleh hanya sebatas lisan.",
        audioToSpeak = "重要的约定不能只停留在口头上",
        options = listOf(
            "Kesepakatan penting tidak boleh hanya sebatas lisan.",
            "Di posisi kerja apa pun harus menjalankan tugas dengan penuh tanggung jawab.",
            "Tahun ini perusahaan membuka banyak posisi untuk lulusan baru.",
            "Kalau tidak tahu tanyalah, jangan diam karena gengsi."
        )
    ),

    Exercise(
        id = "u205_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "谢谢 你 今天 这么 给 面子 来 参加 聚会",
        targetPinyin = "Xièxie nǐ jīntiān zhème gěi miànzi lái cānjiā jùhuì",
        targetTranslation = "Terima kasih sudah berkenan hadir di acara kumpul hari ini.",
        correctAnswer = "Terima kasih sudah berkenan hadir di acara kumpul hari ini.",
        illustrationRes = 0,
        audioToSpeak = "谢谢你今天这么给面子来参加聚会",
        options = listOf(
            "Terima kasih sudah berkenan hadir di acara kumpul hari ini.",
            "Kami sudah memesan lapangan untuk pertandingan bulu tangkis.",
            "Tolong beri tahu dokter bagian mana tepatnya yang sakit.",
            "Pertemuan sudut pandang berbeda sering melahirkan ide bagus."
        )
    ),

    Exercise(
        id = "u205_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kesepakatan penting tidak boleh hanya sebatas lisan.",
        targetHanzi = "重要 的 约定 不能 只 停留在 口头 上",
        targetPinyin = "Zhòngyào de yuēdìng bùnéng zhǐ tíngliúzài kǒutóu shàng",
        wordChips = listOf("口头:kǒutóu", "上:shàng", "只:zhǐ", "约定:yuēdìng", "重要:Zhòngyào", "的:de", "不能:bùnéng", "停留在:tíngliúzài"),
        correctAnswer = "重要,的,约定,不能,只,停留在,口头,上",
        illustrationRes = 0,
        audioToSpeak = "重要的约定不能只停留在口头上"
    ),

    Exercise(
        id = "u205_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terima kasih sudah berkenan hadir di acara kumpul hari ini.",
        targetHanzi = "谢谢 你 今天 这么 给 面子 来 参加 聚会",
        targetPinyin = "Xièxie nǐ jīntiān zhème gěi miànzi lái cānjiā jùhuì",
        wordChips = listOf("今天:jīntiān", "聚会:jùhuì", "给:gěi", "参加:cānjiā", "来:lái", "这么:zhème", "面子:miànzi", "你:nǐ", "谢谢:Xièxie"),
        correctAnswer = "谢谢,你,今天,这么,给,面子,来,参加,聚会",
        audioToSpeak = "谢谢你今天这么给面子来参加聚会"
    )
)
