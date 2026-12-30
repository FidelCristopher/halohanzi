package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab220Stage5Part1Exercises = listOf(
    Exercise(
        id = "u220_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小区后面的空地改建成了篮球场",
        targetPinyin = "Xiǎoqū hòumiàn de kòngdì gǎijiàn chéng le lánqiúchǎng",
        targetTranslation = "Lahan kosong di belakang kompleks diubah jadi lapangan basket.",
        dialogueSpeakerText = "只要有空闲时间我就喜欢看几页书",
        dialogueSpeakerPinyin = "Zhǐyào yǒu kòngxián shíjiān wǒ jiù xǐhuan kàn jǐ yè shū",
        dialogueBlankIsFirst = true,
        wordChips = listOf("成:chéng", "篮球场:lánqiúchǎng", "的:de", "后面:hòumiàn", "改建:gǎijiàn", "了:le", "小区:Xiǎoqū", "空地:kòngdì"),
        correctAnswer = "小区,后面,的,空地,改建,成,了,篮球场",
        audioToSpeak = "小区后面的空地改建成了篮球场"
    ),
    Exercise(
        id = "u220_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "只要有空闲时间我就喜欢看几页书",
        targetPinyin = "Zhǐyào yǒu kòngxián shíjiān wǒ jiù xǐhuan kàn jǐ yè shū",
        targetTranslation = "Asal ada waktu luang saya suka membaca beberapa halaman buku.",
        dialogueSpeakerText = "小区后面的空地改建成了篮球场",
        dialogueSpeakerPinyin = "Xiǎoqū hòumiàn de kòngdì gǎijiàn chéng le lánqiúchǎng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("几:jǐ", "页:yè", "看:kàn", "时间:shíjiān", "喜欢:xǐhuan", "书:shū", "空闲:kòngxián", "有:yǒu", "就:jiù", "只要:Zhǐyào", "我:wǒ"),
        correctAnswer = "只要,有,空闲,时间,我,就,喜欢,看,几,页,书",
        audioToSpeak = "只要有空闲时间我就喜欢看几页书"
    ),
    Exercise(
        id = "u220_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小区后面的空地改建成了篮球场",
        targetPinyin = "Xiǎoqū hòumiàn de kòngdì gǎijiàn chéng le lánqiúchǎng",
        targetTranslation = "Lahan kosong di belakang kompleks diubah jadi lapangan basket.",
        sentenceWithBlank = "____ 后面 的 空地 改建 成 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小区:Xiǎoqū", "篮球场:lánqiúchǎng", "成:chéng", "的:de"),
        correctAnswer = "小区,篮球场",
        audioToSpeak = "小区后面的空地改建成了篮球场"
    ),
    Exercise(
        id = "u220_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "只要有空闲时间我就喜欢看几页书",
        targetPinyin = "Zhǐyào yǒu kòngxián shíjiān wǒ jiù xǐhuan kàn jǐ yè shū",
        targetTranslation = "Asal ada waktu luang saya suka membaca beberapa halaman buku.",
        sentenceWithBlank = "____ 有 空闲 时间 我 就 喜欢 看 几 页 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("只要:Zhǐyào", "书:shū", "几:jǐ", "页:yè"),
        correctAnswer = "只要,书",
        audioToSpeak = "只要有空闲时间我就喜欢看几页书"
    ),
    Exercise(
        id = "u220_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空地",
        targetPinyin = "kòngdì",
        targetTranslation = "tanah kosong / lahan lapang",
        correctAnswer = "tanah kosong / lahan lapang",
        audioToSpeak = "空地",
        pictureOptions = listOf(
            PictureOption("u220_s5_p1_opt1_1", "tanah kosong / lahan lapang", "", R.drawable.art_nature_flower, true),
            PictureOption("u220_s5_p1_opt1_4", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u220_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u220_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u220_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空闲",
        targetPinyin = "kòngxián",
        targetTranslation = "waktu luang / senggang",
        correctAnswer = "waktu luang / senggang",
        audioToSpeak = "空闲",
        pictureOptions = listOf(
            PictureOption("u220_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u220_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u220_s5_p1_opt2_1", "waktu luang / senggang", "", R.drawable.art_time_clock, true),
            PictureOption("u220_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u220_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当天",
        targetPinyin = "dàngtiān",
        targetTranslation = "pada hari itu juga",
        correctAnswer = "pada hari itu juga",
        audioToSpeak = "当天",
        pictureOptions = listOf(
            PictureOption("u220_s5_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u220_s5_p1_q3_pc1_opt4", "pada hari itu juga", "", R.drawable.art_cal_today, true),
            PictureOption("u220_s5_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u220_s5_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u220_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u220_s5_p1_m3_1", "空地", "kòngdì", "tanah kosong / lahan lapang"),
            MatchPairItem("u220_s5_p1_m3_2", "空闲", "kòngxián", "waktu luang / senggang"),
            MatchPairItem("u220_s5_p1_m3_3", "当天", "dàngtiān", "pada hari itu juga")
        )
    ),

    Exercise(
        id = "u220_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tanah kosong / lahan lapang",
        sentenceWithBlank = "空地 (________)",
        targetHanzi = "空地",
        targetPinyin = "kòngdì",
        correctAnswer = "kongdi",
        keyboardKeys = listOf("k", "o", "n", "g", "d", "i", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "空地"
    ),

    Exercise(
        id = "u220_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "waktu luang / senggang",
        sentenceWithBlank = "空闲 (________)",
        targetHanzi = "空闲",
        targetPinyin = "kòngxián",
        correctAnswer = "kongxian",
        keyboardKeys = listOf("k", "o", "n", "g", "x", "i", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "空闲"
    ),

    Exercise(
        id = "u220_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小区 后面 的 空地 改建 成 了 篮球场",
        targetPinyin = "Xiǎoqū hòumiàn de kòngdì gǎijiàn chéng le lánqiúchǎng",
        targetTranslation = "Lahan kosong di belakang kompleks diubah jadi lapangan basket.",
        correctAnswer = "Lahan kosong di belakang kompleks diubah jadi lapangan basket.",
        audioToSpeak = "小区后面的空地改建成了篮球场",
        options = listOf(
            "Lahan kosong di belakang kompleks diubah jadi lapangan basket.",
            "Di pintu masuk ada relawan mengarahkan penonton ke kursi.",
            "Pembukaannya yang jenaka memancing tawa seluruh hadirin.",
            "Detektif menemukan petunjuk kunci kasus dari lokasi."
        )
    ),

    Exercise(
        id = "u220_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "只要 有 空闲 时间 我 就 喜欢 看 几 页 书",
        targetPinyin = "Zhǐyào yǒu kòngxián shíjiān wǒ jiù xǐhuan kàn jǐ yè shū",
        targetTranslation = "Asal ada waktu luang saya suka membaca beberapa halaman buku.",
        correctAnswer = "Asal ada waktu luang saya suka membaca beberapa halaman buku.",
        illustrationRes = 0,
        audioToSpeak = "只要有空闲时间我就喜欢看几页书",
        options = listOf(
            "Asal ada waktu luang saya suka membaca beberapa halaman buku.",
            "Paket yang dipesan pagi hari tiba sore itu juga.",
            "Pada hari acara harap hadir setengah jam lebih awal untuk registrasi.",
            "Setiap individu memiliki keistimewaan uniknya sendiri."
        )
    ),

    Exercise(
        id = "u220_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lahan kosong di belakang kompleks diubah jadi lapangan basket.",
        targetHanzi = "小区 后面 的 空地 改建 成 了 篮球场",
        targetPinyin = "Xiǎoqū hòumiàn de kòngdì gǎijiàn chéng le lánqiúchǎng",
        wordChips = listOf("成:chéng", "篮球场:lánqiúchǎng", "的:de", "后面:hòumiàn", "改建:gǎijiàn", "了:le", "小区:Xiǎoqū", "空地:kòngdì"),
        correctAnswer = "小区,后面,的,空地,改建,成,了,篮球场",
        illustrationRes = 0,
        audioToSpeak = "小区后面的空地改建成了篮球场"
    ),

    Exercise(
        id = "u220_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Asal ada waktu luang saya suka membaca beberapa halaman buku.",
        targetHanzi = "只要 有 空闲 时间 我 就 喜欢 看 几 页 书",
        targetPinyin = "Zhǐyào yǒu kòngxián shíjiān wǒ jiù xǐhuan kàn jǐ yè shū",
        wordChips = listOf("几:jǐ", "页:yè", "看:kàn", "时间:shíjiān", "喜欢:xǐhuan", "书:shū", "空闲:kòngxián", "有:yǒu", "就:jiù", "只要:Zhǐyào", "我:wǒ"),
        correctAnswer = "只要,有,空闲,时间,我,就,喜欢,看,几,页,书",
        audioToSpeak = "只要有空闲时间我就喜欢看几页书"
    )
)

val bab220Stage5Part2Exercises = listOf(
    Exercise(
        id = "u220_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空闲",
        targetPinyin = "kòngxián",
        targetTranslation = "waktu luang / senggang",
        correctAnswer = "waktu luang / senggang",
        audioToSpeak = "空闲",
        pictureOptions = listOf(
            PictureOption("u220_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u220_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u220_s5_p2_opt1_1", "waktu luang / senggang", "", R.drawable.art_time_clock, true),
            PictureOption("u220_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u220_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当天",
        targetPinyin = "dàngtiān",
        targetTranslation = "pada hari itu juga",
        correctAnswer = "pada hari itu juga",
        audioToSpeak = "当天",
        pictureOptions = listOf(
            PictureOption("u220_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u220_s5_p2_opt2_1", "pada hari itu juga", "", R.drawable.art_cal_today, true),
            PictureOption("u220_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u220_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u220_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空地",
        targetPinyin = "kòngdì",
        targetTranslation = "tanah kosong / lahan lapang",
        correctAnswer = "tanah kosong / lahan lapang",
        audioToSpeak = "空地",
        pictureOptions = listOf(
            PictureOption("u220_s5_p2_q3_pc1_opt1", "tanah kosong / lahan lapang", "", R.drawable.art_nature_flower, true),
            PictureOption("u220_s5_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u220_s5_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u220_s5_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u220_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u220_s5_p2_m3_1", "空地", "kòngdì", "tanah kosong / lahan lapang"),
            MatchPairItem("u220_s5_p2_m3_2", "空闲", "kòngxián", "waktu luang / senggang"),
            MatchPairItem("u220_s5_p2_m3_3", "当天", "dàngtiān", "pada hari itu juga")
        )
    ),

    Exercise(
        id = "u220_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "waktu luang / senggang",
        sentenceWithBlank = "空闲 (________)",
        targetHanzi = "空闲",
        targetPinyin = "kòngxián",
        correctAnswer = "kongxian",
        keyboardKeys = listOf("k", "o", "n", "g", "x", "i", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "空闲"
    ),

    Exercise(
        id = "u220_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pada hari itu juga",
        sentenceWithBlank = "当天 (________)",
        targetHanzi = "当天",
        targetPinyin = "dàngtiān",
        correctAnswer = "dangtian",
        keyboardKeys = listOf("d", "a", "n", "g", "t", "i", "e", "o", "u", "h", "s", "l"),
        audioToSpeak = "当天"
    ),

    Exercise(
        id = "u220_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "上午 下单 的 快递 当天 下午 就 送 到 了",
        targetPinyin = "Shàngwǔ xiàdān de kuàidì dàngtiān xiàwǔ jiù sòng dào le",
        targetTranslation = "Paket yang dipesan pagi hari tiba sore itu juga.",
        correctAnswer = "Paket yang dipesan pagi hari tiba sore itu juga.",
        audioToSpeak = "上午下单的快递当天下午就送到了",
        options = listOf(
            "Paket yang dipesan pagi hari tiba sore itu juga.",
            "Pembukaannya yang jenaka memancing tawa seluruh hadirin.",
            "Detektif menemukan petunjuk kunci kasus dari lokasi.",
            "Sepulang kerja ayo kita bersama-sama jalan ke toko buku dekat sini."
        )
    ),

    Exercise(
        id = "u220_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "活动 当天 请 提前 半 小时 到场 签到",
        targetPinyin = "Huódòng dàngtiān qǐng tíqián bàn xiǎoshí dàochǎng qiāndào",
        targetTranslation = "Pada hari acara harap hadir setengah jam lebih awal untuk registrasi.",
        correctAnswer = "Pada hari acara harap hadir setengah jam lebih awal untuk registrasi.",
        illustrationRes = 0,
        audioToSpeak = "活动当天请提前半小时到场签到",
        options = listOf(
            "Pada hari acara harap hadir setengah jam lebih awal untuk registrasi.",
            "Paket yang dipesan pagi hari tiba sore itu juga.",
            "Setiap individu memiliki keistimewaan uniknya sendiri.",
            "Para prajurit muda berlatih keras di bawah terik matahari."
        )
    ),

    Exercise(
        id = "u220_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Paket yang dipesan pagi hari tiba sore itu juga.",
        targetHanzi = "上午 下单 的 快递 当天 下午 就 送 到 了",
        targetPinyin = "Shàngwǔ xiàdān de kuàidì dàngtiān xiàwǔ jiù sòng dào le",
        wordChips = listOf("就:jiù", "当天:dàngtiān", "上午:Shàngwǔ", "快递:kuàidì", "的:de", "下午:xiàwǔ", "下单:xiàdān", "送:sòng", "到:dào", "了:le"),
        correctAnswer = "上午,下单,的,快递,当天,下午,就,送,到,了",
        illustrationRes = 0,
        audioToSpeak = "上午下单的快递当天下午就送到了"
    ),

    Exercise(
        id = "u220_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pada hari acara harap hadir setengah jam lebih awal untuk registrasi.",
        targetHanzi = "活动 当天 请 提前 半 小时 到场 签到",
        targetPinyin = "Huódòng dàngtiān qǐng tíqián bàn xiǎoshí dàochǎng qiāndào",
        wordChips = listOf("当天:dàngtiān", "提前:tíqián", "半:bàn", "小时:xiǎoshí", "活动:Huódòng", "签到:qiāndào", "请:qǐng", "到场:dàochǎng"),
        correctAnswer = "活动,当天,请,提前,半,小时,到场,签到",
        audioToSpeak = "活动当天请提前半小时到场签到"
    )
)
