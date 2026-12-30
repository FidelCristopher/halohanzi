package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab198Stage2Part1Exercises = listOf(
    Exercise(
        id = "u198_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "秋天的街头落满了金黄的树叶",
        targetPinyin = "Qiūtiān de jiētóu luòmǎn le jīnhuáng de shùyè",
        targetTranslation = "Jalanan musim gugur dipenuhi daun gugur keemasan.",
        dialogueSpeakerText = "早高峰时地铁车厢非常拥挤",
        dialogueSpeakerPinyin = "Zǎogāofēng shí dìtiě chēxiāng fēicháng yōngjǐ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("金黄:jīnhuáng", "街头:jiētóu", "的:de", "的:de", "秋天:Qiūtiān", "了:le", "树叶:shùyè", "落满:luòmǎn"),
        correctAnswer = "秋天,的,街头,落满,了,金黄,的,树叶",
        audioToSpeak = "秋天的街头落满了金黄的树叶"
    ),
    Exercise(
        id = "u198_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早高峰时地铁车厢非常拥挤",
        targetPinyin = "Zǎogāofēng shí dìtiě chēxiāng fēicháng yōngjǐ",
        targetTranslation = "Saat jam sibuk pagi gerbong MRT sangat padat.",
        dialogueSpeakerText = "秋天的街头落满了金黄的树叶",
        dialogueSpeakerPinyin = "Qiūtiān de jiētóu luòmǎn le jīnhuáng de shùyè",
        dialogueBlankIsFirst = false,
        wordChips = listOf("拥挤:yōngjǐ", "早高峰:Zǎogāofēng", "时:shí", "车厢:chēxiāng", "地铁:dìtiě", "非常:fēicháng"),
        correctAnswer = "早高峰,时,地铁,车厢,非常,拥挤",
        audioToSpeak = "早高峰时地铁车厢非常拥挤"
    ),
    Exercise(
        id = "u198_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "秋天的街头落满了金黄的树叶",
        targetPinyin = "Qiūtiān de jiētóu luòmǎn le jīnhuáng de shùyè",
        targetTranslation = "Jalanan musim gugur dipenuhi daun gugur keemasan.",
        sentenceWithBlank = "____ 的 街头 落满 了 金黄 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("秋天:Qiūtiān", "树叶:shùyè", "金黄:jīnhuáng", "街头:jiētóu"),
        correctAnswer = "秋天,树叶",
        audioToSpeak = "秋天的街头落满了金黄的树叶"
    ),
    Exercise(
        id = "u198_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早高峰时地铁车厢非常拥挤",
        targetPinyin = "Zǎogāofēng shí dìtiě chēxiāng fēicháng yōngjǐ",
        targetTranslation = "Saat jam sibuk pagi gerbong MRT sangat padat.",
        sentenceWithBlank = "____ 时 地铁 车厢 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早高峰:Zǎogāofēng", "拥挤:yōngjǐ", "时:shí", "车厢:chēxiāng"),
        correctAnswer = "早高峰,拥挤",
        audioToSpeak = "早高峰时地铁车厢非常拥挤"
    ),
    Exercise(
        id = "u198_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "街头",
        targetPinyin = "jiētóu",
        targetTranslation = "jalanan / sudut jalan",
        correctAnswer = "jalanan / sudut jalan",
        audioToSpeak = "街头",
        pictureOptions = listOf(
            PictureOption("u198_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u198_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u198_s2_p1_opt1_1", "jalanan / sudut jalan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u198_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u198_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拥挤",
        targetPinyin = "yōngjǐ",
        targetTranslation = "padat / berdesakan",
        correctAnswer = "padat / berdesakan",
        audioToSpeak = "拥挤",
        pictureOptions = listOf(
            PictureOption("u198_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u198_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u198_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u198_s2_p1_opt2_1", "padat / berdesakan", "", R.drawable.art_trans_train_station, true)
        )
    ),

    Exercise(
        id = "u198_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "镇",
        targetPinyin = "zhèn",
        targetTranslation = "kota kecil / pekan",
        correctAnswer = "kota kecil / pekan",
        audioToSpeak = "镇",
        pictureOptions = listOf(
            PictureOption("u198_s2_p1_q3_pc1_opt1", "kota kecil / pekan", "", R.drawable.art_fam_home, true),
            PictureOption("u198_s2_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u198_s2_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u198_s2_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u198_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u198_s2_p1_m3_1", "街头", "jiētóu", "jalanan / sudut jalan"),
            MatchPairItem("u198_s2_p1_m3_2", "拥挤", "yōngjǐ", "padat / berdesakan"),
            MatchPairItem("u198_s2_p1_m3_3", "镇", "zhèn", "kota kecil / pekan")
        )
    ),

    Exercise(
        id = "u198_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jalanan / sudut jalan",
        sentenceWithBlank = "街头 (________)",
        targetHanzi = "街头",
        targetPinyin = "jiētóu",
        correctAnswer = "jietou",
        keyboardKeys = listOf("j", "i", "e", "t", "o", "u", "a", "n", "g", "h", "s", "l"),
        audioToSpeak = "街头"
    ),

    Exercise(
        id = "u198_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "padat / berdesakan",
        sentenceWithBlank = "拥挤 (________)",
        targetHanzi = "拥挤",
        targetPinyin = "yōngjǐ",
        correctAnswer = "yongji",
        keyboardKeys = listOf("y", "o", "n", "g", "j", "i", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "拥挤"
    ),

    Exercise(
        id = "u198_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "秋天 的 街头 落满 了 金黄 的 树叶",
        targetPinyin = "Qiūtiān de jiētóu luòmǎn le jīnhuáng de shùyè",
        targetTranslation = "Jalanan musim gugur dipenuhi daun gugur keemasan.",
        correctAnswer = "Jalanan musim gugur dipenuhi daun gugur keemasan.",
        audioToSpeak = "秋天的街头落满了金黄的树叶",
        options = listOf(
            "Jalanan musim gugur dipenuhi daun gugur keemasan.",
            "Kota tua Jiangnan ini pemandangannya bagai lukisan.",
            "Hari libur pintu masuk tempat wisata sering sangat padat.",
            "Barang ini dikirim langsung dari pabrik."
        )
    ),

    Exercise(
        id = "u198_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "早高峰 时 地铁 车厢 非常 拥挤",
        targetPinyin = "Zǎogāofēng shí dìtiě chēxiāng fēicháng yōngjǐ",
        targetTranslation = "Saat jam sibuk pagi gerbong MRT sangat padat.",
        correctAnswer = "Saat jam sibuk pagi gerbong MRT sangat padat.",
        illustrationRes = 0,
        audioToSpeak = "早高峰时地铁车厢非常拥挤",
        options = listOf(
            "Saat jam sibuk pagi gerbong MRT sangat padat.",
            "Perusahaan sangat menghargai kemampuan praktik pelamar.",
            "Karena izin sakit dia perlu kelas pengganti di akhir pekan.",
            "Masalah kualitas produk bisa hubungi layanan purna jual pabrik."
        )
    ),

    Exercise(
        id = "u198_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalanan musim gugur dipenuhi daun gugur keemasan.",
        targetHanzi = "秋天 的 街头 落满 了 金黄 的 树叶",
        targetPinyin = "Qiūtiān de jiētóu luòmǎn le jīnhuáng de shùyè",
        wordChips = listOf("金黄:jīnhuáng", "街头:jiētóu", "的:de", "的:de", "秋天:Qiūtiān", "了:le", "树叶:shùyè", "落满:luòmǎn"),
        correctAnswer = "秋天,的,街头,落满,了,金黄,的,树叶",
        illustrationRes = 0,
        audioToSpeak = "秋天的街头落满了金黄的树叶"
    ),

    Exercise(
        id = "u198_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat jam sibuk pagi gerbong MRT sangat padat.",
        targetHanzi = "早高峰 时 地铁 车厢 非常 拥挤",
        targetPinyin = "Zǎogāofēng shí dìtiě chēxiāng fēicháng yōngjǐ",
        wordChips = listOf("拥挤:yōngjǐ", "早高峰:Zǎogāofēng", "时:shí", "车厢:chēxiāng", "地铁:dìtiě", "非常:fēicháng"),
        correctAnswer = "早高峰,时,地铁,车厢,非常,拥挤",
        audioToSpeak = "早高峰时地铁车厢非常拥挤"
    )
)

val bab198Stage2Part2Exercises = listOf(
    Exercise(
        id = "u198_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拥挤",
        targetPinyin = "yōngjǐ",
        targetTranslation = "padat / berdesakan",
        correctAnswer = "padat / berdesakan",
        audioToSpeak = "拥挤",
        pictureOptions = listOf(
            PictureOption("u198_s2_p2_opt1_1", "padat / berdesakan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u198_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u198_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u198_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u198_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "镇",
        targetPinyin = "zhèn",
        targetTranslation = "kota kecil / pekan",
        correctAnswer = "kota kecil / pekan",
        audioToSpeak = "镇",
        pictureOptions = listOf(
            PictureOption("u198_s2_p2_opt2_1", "kota kecil / pekan", "", R.drawable.art_fam_home, true),
            PictureOption("u198_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u198_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u198_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u198_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "街头",
        targetPinyin = "jiētóu",
        targetTranslation = "jalanan / sudut jalan",
        correctAnswer = "jalanan / sudut jalan",
        audioToSpeak = "街头",
        pictureOptions = listOf(
            PictureOption("u198_s2_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u198_s2_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u198_s2_p2_q3_pc1_opt3", "jalanan / sudut jalan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u198_s2_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u198_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u198_s2_p2_m3_1", "街头", "jiētóu", "jalanan / sudut jalan"),
            MatchPairItem("u198_s2_p2_m3_2", "拥挤", "yōngjǐ", "padat / berdesakan"),
            MatchPairItem("u198_s2_p2_m3_3", "镇", "zhèn", "kota kecil / pekan")
        )
    ),

    Exercise(
        id = "u198_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "padat / berdesakan",
        sentenceWithBlank = "拥挤 (________)",
        targetHanzi = "拥挤",
        targetPinyin = "yōngjǐ",
        correctAnswer = "yongji",
        keyboardKeys = listOf("y", "o", "n", "g", "j", "i", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "拥挤"
    ),

    Exercise(
        id = "u198_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kota kecil / pekan",
        sentenceWithBlank = "镇 (________)",
        targetHanzi = "镇",
        targetPinyin = "zhèn",
        correctAnswer = "zhen",
        keyboardKeys = listOf("z", "h", "e", "n", "a", "i", "o", "u", "g", "s", "t", "l"),
        audioToSpeak = "镇"
    ),

    Exercise(
        id = "u198_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 江南 古 镇 风景 如 画",
        targetPinyin = "Zhège Jiāngnán gǔ zhèn fēngjǐng rú huà",
        targetTranslation = "Kota tua Jiangnan ini pemandangannya bagai lukisan.",
        correctAnswer = "Kota tua Jiangnan ini pemandangannya bagai lukisan.",
        audioToSpeak = "这个江南古镇风景如画",
        options = listOf(
            "Kota tua Jiangnan ini pemandangannya bagai lukisan.",
            "Hari libur pintu masuk tempat wisata sering sangat padat.",
            "Barang ini dikirim langsung dari pabrik.",
            "Perusahaan sangat menghargai kemampuan praktik pelamar."
        )
    ),

    Exercise(
        id = "u198_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "节假日 景区 门口 往往 很 拥挤",
        targetPinyin = "Jiéjiàrì jǐngqū ménkǒu wǎngwǎng hěn yōngjǐ",
        targetTranslation = "Hari libur pintu masuk tempat wisata sering sangat padat.",
        correctAnswer = "Hari libur pintu masuk tempat wisata sering sangat padat.",
        illustrationRes = 0,
        audioToSpeak = "节假日景区门口往往很拥挤",
        options = listOf(
            "Hari libur pintu masuk tempat wisata sering sangat padat.",
            "Karena izin sakit dia perlu kelas pengganti di akhir pekan.",
            "Masalah kualitas produk bisa hubungi layanan purna jual pabrik.",
            "Mereka berangkat pukul empat dini hari untuk melihat matahari terbit."
        )
    ),

    Exercise(
        id = "u198_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kota tua Jiangnan ini pemandangannya bagai lukisan.",
        targetHanzi = "这个 江南 古 镇 风景 如 画",
        targetPinyin = "Zhège Jiāngnán gǔ zhèn fēngjǐng rú huà",
        wordChips = listOf("古:gǔ", "风景:fēngjǐng", "江南:Jiāngnán", "画:huà", "镇:zhèn", "如:rú", "这个:Zhège"),
        correctAnswer = "这个,江南,古,镇,风景,如,画",
        illustrationRes = 0,
        audioToSpeak = "这个江南古镇风景如画"
    ),

    Exercise(
        id = "u198_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari libur pintu masuk tempat wisata sering sangat padat.",
        targetHanzi = "节假日 景区 门口 往往 很 拥挤",
        targetPinyin = "Jiéjiàrì jǐngqū ménkǒu wǎngwǎng hěn yōngjǐ",
        wordChips = listOf("景区:jǐngqū", "拥挤:yōngjǐ", "节假日:Jiéjiàrì", "很:hěn", "往往:wǎngwǎng", "门口:ménkǒu"),
        correctAnswer = "节假日,景区,门口,往往,很,拥挤",
        audioToSpeak = "节假日景区门口往往很拥挤"
    )
)
