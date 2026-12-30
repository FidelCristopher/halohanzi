package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab122Stage3Part1Exercises = listOf(
    Exercise(
        id = "u122_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里物价不算高。",
        targetPinyin = "Zhèlǐ wùjià bú suàn gāo.",
        targetTranslation = "Harga barang di sini tidak terlalu tinggi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("算:suàn", "高。:gāo.", "不:bú", "这里:Zhèlǐ", "物价:wùjià"),
        correctAnswer = "这里,物价,不,算,高。",
        audioToSpeak = "这里物价不算高。"
    ),
    Exercise(
        id = "u122_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今年咖啡又涨价了。",
        targetPinyin = "Jīnnián kāfēi yòu zhǎngjià le.",
        targetTranslation = "Tahun ini kopi naik harga lagi.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("咖啡:kāfēi", "涨价:zhǎngjià", "今年:Jīnnián", "了。:le.", "又:yòu"),
        correctAnswer = "今年,咖啡,又,涨价,了。",
        audioToSpeak = "今年咖啡又涨价了。"
    ),
    Exercise(
        id = "u122_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里物价不算高。",
        targetPinyin = "Zhèlǐ wùjià bú suàn gāo.",
        targetTranslation = "Harga barang di sini tidak terlalu tinggi.",
        sentenceWithBlank = "____ 物价 不 算 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "高。:gāo.", "算:suàn", "不:bú"),
        correctAnswer = "这里,高。",
        audioToSpeak = "这里物价不算高。"
    ),
    Exercise(
        id = "u122_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今年咖啡又涨价了。",
        targetPinyin = "Jīnnián kāfēi yòu zhǎngjià le.",
        targetTranslation = "Tahun ini kopi naik harga lagi.",
        sentenceWithBlank = "____ 咖啡 又 涨价 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今年:Jīnnián", "了。:le.", "咖啡:kāfēi", "涨价:zhǎngjià"),
        correctAnswer = "今年,了。",
        audioToSpeak = "今年咖啡又涨价了。"
    ),
    Exercise(
        id = "u122_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "物价",
        targetPinyin = "wùjià",
        targetTranslation = "Harga barang",
        correctAnswer = "Harga barang",
        audioToSpeak = "物价",
        pictureOptions = listOf(
            PictureOption("u122_s3_p1_opt1_1", "Harga barang", "", R.drawable.art_yuan_currency, true),
            PictureOption("u122_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u122_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u122_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u122_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "售价",
        targetPinyin = "shòujià",
        targetTranslation = "Harga jual",
        correctAnswer = "Harga jual",
        audioToSpeak = "售价",
        pictureOptions = listOf(
            PictureOption("u122_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u122_s3_p1_opt2_1", "Harga jual", "", R.drawable.art_yuan_currency, true),
            PictureOption("u122_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u122_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u122_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "涨价",
        targetPinyin = "zhǎngjià",
        targetTranslation = "Naik harga",
        correctAnswer = "Naik harga",
        audioToSpeak = "涨价",
        pictureOptions = listOf(
            PictureOption("u122_s3_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u122_s3_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u122_s3_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u122_s3_p1_q3_pc1_opt1", "Naik harga", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u122_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s3_p1_m3_1", "物价", "wùjià", "Harga barang"),
            MatchPairItem("u122_s3_p1_m3_2", "售价", "shòujià", "Harga jual"),
            MatchPairItem("u122_s3_p1_m3_3", "涨价", "zhǎngjià", "Naik harga")
        )
    ),

    Exercise(
        id = "u122_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Harga barang",
        sentenceWithBlank = "物价 (________)",
        targetHanzi = "物价",
        targetPinyin = "wùjià",
        correctAnswer = "wujia",
        keyboardKeys = listOf("w", "u", "j", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "物价"
    ),

    Exercise(
        id = "u122_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Harga jual",
        sentenceWithBlank = "售价 (________)",
        targetHanzi = "售价",
        targetPinyin = "shòujià",
        correctAnswer = "shoujia",
        keyboardKeys = listOf("s", "h", "o", "u", "j", "i", "a", "e", "n", "g", "t", "l"),
        audioToSpeak = "售价"
    ),

    Exercise(
        id = "u122_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 物价 不 算 高。",
        targetPinyin = "Zhèlǐ wùjià bú suàn gāo.",
        targetTranslation = "Harga barang di sini tidak terlalu tinggi.",
        correctAnswer = "Harga barang di sini tidak terlalu tinggi.",
        audioToSpeak = "这里物价不算高。",
        options = listOf(
            "Harga barang di sini tidak terlalu tinggi.",
            "Barang dagangan di toko tersusun sangat rapi.",
            "Tahun ini kopi naik harga lagi.",
            "Harga jual baju ini adalah dua ratus yuan."
        )
    ),

    Exercise(
        id = "u122_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今年 咖啡 又 涨价 了。",
        targetPinyin = "Jīnnián kāfēi yòu zhǎngjià le.",
        targetTranslation = "Tahun ini kopi naik harga lagi.",
        correctAnswer = "Tahun ini kopi naik harga lagi.",
        illustrationRes = 0,
        audioToSpeak = "今年咖啡又涨价了。",
        options = listOf(
            "Tahun ini kopi naik harga lagi.",
            "Hari ini baju ada diskon.",
            "Dengan begini bisa menghemat banyak uang.",
            "Naik kereta bawah tanah ke kantor bisa menghemat waktu."
        )
    ),

    Exercise(
        id = "u122_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harga barang di sini tidak terlalu tinggi.",
        targetHanzi = "这里 物价 不 算 高。",
        targetPinyin = "Zhèlǐ wùjià bú suàn gāo.",
        wordChips = listOf("算:suàn", "高。:gāo.", "不:bú", "这里:Zhèlǐ", "物价:wùjià"),
        correctAnswer = "这里,物价,不,算,高。",
        illustrationRes = 0,
        audioToSpeak = "这里物价不算高。"
    ),

    Exercise(
        id = "u122_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahun ini kopi naik harga lagi.",
        targetHanzi = "今年 咖啡 又 涨价 了。",
        targetPinyin = "Jīnnián kāfēi yòu zhǎngjià le.",
        wordChips = listOf("咖啡:kāfēi", "涨价:zhǎngjià", "今年:Jīnnián", "了。:le.", "又:yòu"),
        correctAnswer = "今年,咖啡,又,涨价,了。",
        audioToSpeak = "今年咖啡又涨价了。"
    )
)

val bab122Stage3Part2Exercises = listOf(
    Exercise(
        id = "u122_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "售价",
        targetPinyin = "shòujià",
        targetTranslation = "Harga jual",
        correctAnswer = "Harga jual",
        audioToSpeak = "售价",
        pictureOptions = listOf(
            PictureOption("u122_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u122_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u122_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u122_s3_p2_opt1_1", "Harga jual", "", R.drawable.art_yuan_currency, true)
        )
    ),

    Exercise(
        id = "u122_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "涨价",
        targetPinyin = "zhǎngjià",
        targetTranslation = "Naik harga",
        correctAnswer = "Naik harga",
        audioToSpeak = "涨价",
        pictureOptions = listOf(
            PictureOption("u122_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u122_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u122_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u122_s3_p2_opt2_1", "Naik harga", "", R.drawable.art_yuan_currency, true)
        )
    ),

    Exercise(
        id = "u122_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "物价",
        targetPinyin = "wùjià",
        targetTranslation = "Harga barang",
        correctAnswer = "Harga barang",
        audioToSpeak = "物价",
        pictureOptions = listOf(
            PictureOption("u122_s3_p2_q3_pc1_opt1", "Harga barang", "", R.drawable.art_yuan_currency, true),
            PictureOption("u122_s3_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u122_s3_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u122_s3_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u122_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s3_p2_m3_1", "物价", "wùjià", "Harga barang"),
            MatchPairItem("u122_s3_p2_m3_2", "售价", "shòujià", "Harga jual"),
            MatchPairItem("u122_s3_p2_m3_3", "涨价", "zhǎngjià", "Naik harga")
        )
    ),

    Exercise(
        id = "u122_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Harga jual",
        sentenceWithBlank = "售价 (________)",
        targetHanzi = "售价",
        targetPinyin = "shòujià",
        correctAnswer = "shoujia",
        keyboardKeys = listOf("s", "h", "o", "u", "j", "i", "a", "e", "n", "g", "t", "l"),
        audioToSpeak = "售价"
    ),

    Exercise(
        id = "u122_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Naik harga",
        sentenceWithBlank = "涨价 (________)",
        targetHanzi = "涨价",
        targetPinyin = "zhǎngjià",
        correctAnswer = "zhangjia",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "j", "i", "e", "o", "u", "s", "t"),
        audioToSpeak = "涨价"
    ),

    Exercise(
        id = "u122_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件 衣服的 售价 是 两百 块。",
        targetPinyin = "Zhèjiàn yīfude shòujià shì liǎngbǎi kuài.",
        targetTranslation = "Harga jual baju ini adalah dua ratus yuan.",
        correctAnswer = "Harga jual baju ini adalah dua ratus yuan.",
        audioToSpeak = "这件衣服的售价是两百块。",
        options = listOf(
            "Harga jual baju ini adalah dua ratus yuan.",
            "Harga barang di sini tidak terlalu tinggi.",
            "Tahun ini kopi naik harga lagi.",
            "Kabarnya bulan depan sayuran mungkin akan naik harga."
        )
    ),

    Exercise(
        id = "u122_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "听说 下个月 蔬菜 可能 要 涨价。",
        targetPinyin = "Tīngshuō xiàgèyuè shūcài kěnéng yào zhǎngjià.",
        targetTranslation = "Kabarnya bulan depan sayuran mungkin akan naik harga.",
        correctAnswer = "Kabarnya bulan depan sayuran mungkin akan naik harga.",
        illustrationRes = 0,
        audioToSpeak = "听说下个月蔬菜可能要涨价。",
        options = listOf(
            "Kabarnya bulan depan sayuran mungkin akan naik harga.",
            "Dengan begini bisa menghemat banyak uang.",
            "Naik kereta bawah tanah ke kantor bisa menghemat waktu.",
            "Toko ini memberi diskon besar untuk pelanggan lama."
        )
    ),

    Exercise(
        id = "u122_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harga jual baju ini adalah dua ratus yuan.",
        targetHanzi = "这件 衣服的 售价 是 两百 块。",
        targetPinyin = "Zhèjiàn yīfude shòujià shì liǎngbǎi kuài.",
        wordChips = listOf("衣服的:yīfude", "售价:shòujià", "块。:kuài.", "两百:liǎngbǎi", "是:shì", "这件:Zhèjiàn"),
        correctAnswer = "这件,衣服的,售价,是,两百,块。",
        illustrationRes = 0,
        audioToSpeak = "这件衣服的售价是两百块。"
    ),

    Exercise(
        id = "u122_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kabarnya bulan depan sayuran mungkin akan naik harga.",
        targetHanzi = "听说 下个月 蔬菜 可能 要 涨价。",
        targetPinyin = "Tīngshuō xiàgèyuè shūcài kěnéng yào zhǎngjià.",
        wordChips = listOf("听说:Tīngshuō", "要:yào", "可能:kěnéng", "涨价。:zhǎngjià.", "蔬菜:shūcài", "下个月:xiàgèyuè"),
        correctAnswer = "听说,下个月,蔬菜,可能,要,涨价。",
        audioToSpeak = "听说下个月蔬菜可能要涨价。"
    )
)
