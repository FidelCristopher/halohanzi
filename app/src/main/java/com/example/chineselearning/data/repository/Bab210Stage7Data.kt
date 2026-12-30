package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab210Stage7Part1Exercises = listOf(
    Exercise(
        id = "u210_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "雨后走路小心别把泥溅到裤子上",
        targetPinyin = "Yǔ hòu zǒulù xiǎoxīn bié bǎ ní jiàn dào kùzi shàng",
        targetTranslation = "Berjalan setelah hujan hati-hati jangan sampai lumpur memercik ke celana.",
        dialogueSpeakerText = "泼水节上人们互相泼水送出祝福",
        dialogueSpeakerPinyin = "Pōshuǐjié shàng rénmen hùxiāng pō shuǐ sòngchū zhùfú",
        dialogueBlankIsFirst = true,
        wordChips = listOf("溅:jiàn", "裤子:kùzi", "上:shàng", "小心:xiǎoxīn", "雨:Yǔ", "走路:zǒulù", "后:hòu", "把:bǎ", "泥:ní", "到:dào", "别:bié"),
        correctAnswer = "雨,后,走路,小心,别,把,泥,溅,到,裤子,上",
        audioToSpeak = "雨后走路小心别把泥溅到裤子上"
    ),
    Exercise(
        id = "u210_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "泼水节上人们互相泼水送出祝福",
        targetPinyin = "Pōshuǐjié shàng rénmen hùxiāng pō shuǐ sòngchū zhùfú",
        targetTranslation = "Di Festival Siram Air orang saling menyiram air mengirim doa.",
        dialogueSpeakerText = "雨后走路小心别把泥溅到裤子上",
        dialogueSpeakerPinyin = "Yǔ hòu zǒulù xiǎoxīn bié bǎ ní jiàn dào kùzi shàng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("泼:pō", "水:shuǐ", "泼水节:Pōshuǐjié", "送出:sòngchū", "祝福:zhùfú", "互相:hùxiāng", "人们:rénmen", "上:shàng"),
        correctAnswer = "泼水节,上,人们,互相,泼,水,送出,祝福",
        audioToSpeak = "泼水节上人们互相泼水送出祝福"
    ),
    Exercise(
        id = "u210_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "雨后走路小心别把泥溅到裤子上",
        targetPinyin = "Yǔ hòu zǒulù xiǎoxīn bié bǎ ní jiàn dào kùzi shàng",
        targetTranslation = "Berjalan setelah hujan hati-hati jangan sampai lumpur memercik ke celana.",
        sentenceWithBlank = "____ 后 走路 小心 别 把 泥 溅 到 裤子 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("雨:Yǔ", "上:shàng", "溅:jiàn", "裤子:kùzi"),
        correctAnswer = "雨,上",
        audioToSpeak = "雨后走路小心别把泥溅到裤子上"
    ),
    Exercise(
        id = "u210_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "泼水节上人们互相泼水送出祝福",
        targetPinyin = "Pōshuǐjié shàng rénmen hùxiāng pō shuǐ sòngchū zhùfú",
        targetTranslation = "Di Festival Siram Air orang saling menyiram air mengirim doa.",
        sentenceWithBlank = "____ 上 人们 互相 泼 水 送出 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("泼水节:Pōshuǐjié", "祝福:zhùfú", "泼:pō", "水:shuǐ"),
        correctAnswer = "泼水节,祝福",
        audioToSpeak = "泼水节上人们互相泼水送出祝福"
    ),
    Exercise(
        id = "u210_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "泥",
        targetPinyin = "ní",
        targetTranslation = "lumpur / tanah liat",
        correctAnswer = "lumpur / tanah liat",
        audioToSpeak = "泥",
        pictureOptions = listOf(
            PictureOption("u210_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u210_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u210_s7_p1_opt1_1", "lumpur / tanah liat", "", R.drawable.art_nature_flower, true),
            PictureOption("u210_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u210_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "泼",
        targetPinyin = "pō",
        targetTranslation = "menyiram / memercikkan air",
        correctAnswer = "menyiram / memercikkan air",
        audioToSpeak = "泼",
        pictureOptions = listOf(
            PictureOption("u210_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u210_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u210_s7_p1_opt2_1", "menyiram / memercikkan air", "", R.drawable.art_weather_rain, true),
            PictureOption("u210_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u210_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u210_s7_p1_m3_1", "泥", "ní", "lumpur / tanah liat"),
            MatchPairItem("u210_s7_p1_m3_2", "泼", "pō", "menyiram / memercikkan air")
        )
    ),

    Exercise(
        id = "u210_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lumpur / tanah liat",
        sentenceWithBlank = "泥 (________)",
        targetHanzi = "泥",
        targetPinyin = "ní",
        correctAnswer = "ni",
        keyboardKeys = listOf("n", "i", "a", "e", "o", "u", "g", "h", "s", "t", "l", "m"),
        audioToSpeak = "泥"
    ),

    Exercise(
        id = "u210_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyiram / memercikkan air",
        sentenceWithBlank = "泼 (________)",
        targetHanzi = "泼",
        targetPinyin = "pō",
        correctAnswer = "po",
        keyboardKeys = listOf("p", "o", "a", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "泼"
    ),

    Exercise(
        id = "u210_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨 后 走路 小心 别 把 泥 溅 到 裤子 上",
        targetPinyin = "Yǔ hòu zǒulù xiǎoxīn bié bǎ ní jiàn dào kùzi shàng",
        targetTranslation = "Berjalan setelah hujan hati-hati jangan sampai lumpur memercik ke celana.",
        correctAnswer = "Berjalan setelah hujan hati-hati jangan sampai lumpur memercik ke celana.",
        audioToSpeak = "雨后走路小心别把泥溅到裤子上",
        options = listOf(
            "Berjalan setelah hujan hati-hati jangan sampai lumpur memercik ke celana.",
            "Sekolah setiap semester mengadakan latihan pemadam kebakaran.",
            "Saya sudah memesan restoran untuk besok pukul enam sore.",
            "Hasil pertandingan benar-benar di luar dugaan semua orang."
        )
    ),

    Exercise(
        id = "u210_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "泼水节 上 人们 互相 泼 水 送出 祝福",
        targetPinyin = "Pōshuǐjié shàng rénmen hùxiāng pō shuǐ sòngchū zhùfú",
        targetTranslation = "Di Festival Siram Air orang saling menyiram air mengirim doa.",
        correctAnswer = "Di Festival Siram Air orang saling menyiram air mengirim doa.",
        illustrationRes = 0,
        audioToSpeak = "泼水节上人们互相泼水送出祝福",
        options = listOf(
            "Di Festival Siram Air orang saling menyiram air mengirim doa.",
            "Dia dengan terkejut mendapati dirinya ternyata menang undian.",
            "Berjalan setelah hujan hati-hati jangan sampai lumpur memercik ke celana.",
            "Anak kecil membentuk kelinci kecil dari plastisin warna."
        )
    ),

    Exercise(
        id = "u210_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berjalan setelah hujan hati-hati jangan sampai lumpur memercik ke celana.",
        targetHanzi = "雨 后 走路 小心 别 把 泥 溅 到 裤子 上",
        targetPinyin = "Yǔ hòu zǒulù xiǎoxīn bié bǎ ní jiàn dào kùzi shàng",
        wordChips = listOf("溅:jiàn", "裤子:kùzi", "上:shàng", "小心:xiǎoxīn", "雨:Yǔ", "走路:zǒulù", "后:hòu", "把:bǎ", "泥:ní", "到:dào", "别:bié"),
        correctAnswer = "雨,后,走路,小心,别,把,泥,溅,到,裤子,上",
        illustrationRes = 0,
        audioToSpeak = "雨后走路小心别把泥溅到裤子上"
    ),

    Exercise(
        id = "u210_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di Festival Siram Air orang saling menyiram air mengirim doa.",
        targetHanzi = "泼水节 上 人们 互相 泼 水 送出 祝福",
        targetPinyin = "Pōshuǐjié shàng rénmen hùxiāng pō shuǐ sòngchū zhùfú",
        wordChips = listOf("泼:pō", "水:shuǐ", "泼水节:Pōshuǐjié", "送出:sòngchū", "祝福:zhùfú", "互相:hùxiāng", "人们:rénmen", "上:shàng"),
        correctAnswer = "泼水节,上,人们,互相,泼,水,送出,祝福",
        audioToSpeak = "泼水节上人们互相泼水送出祝福"
    )
)

val bab210Stage7Part2Exercises = listOf(
    Exercise(
        id = "u210_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "泼",
        targetPinyin = "pō",
        targetTranslation = "menyiram / memercikkan air",
        correctAnswer = "menyiram / memercikkan air",
        audioToSpeak = "泼",
        pictureOptions = listOf(
            PictureOption("u210_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u210_s7_p2_opt1_1", "menyiram / memercikkan air", "", R.drawable.art_weather_rain, true),
            PictureOption("u210_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u210_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u210_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "泥",
        targetPinyin = "ní",
        targetTranslation = "lumpur / tanah liat",
        correctAnswer = "lumpur / tanah liat",
        audioToSpeak = "泥",
        pictureOptions = listOf(
            PictureOption("u210_s7_p2_q2_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u210_s7_p2_q2_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u210_s7_p2_q2_pc1_opt1", "lumpur / tanah liat", "", R.drawable.art_nature_flower, true),
            PictureOption("u210_s7_p2_q2_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u210_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u210_s7_p2_m2_1", "泥", "ní", "lumpur / tanah liat"),
            MatchPairItem("u210_s7_p2_m2_2", "泼", "pō", "menyiram / memercikkan air")
        )
    ),

    Exercise(
        id = "u210_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyiram / memercikkan air",
        sentenceWithBlank = "泼 (________)",
        targetHanzi = "泼",
        targetPinyin = "pō",
        correctAnswer = "po",
        keyboardKeys = listOf("p", "o", "a", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "泼"
    ),

    Exercise(
        id = "u210_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小朋友 用 彩 泥 捏 出 了 一 只 小兔子",
        targetPinyin = "Xiǎopéngyou yòng cǎi ní niē chū le yì zhī xiǎotùzi",
        targetTranslation = "Anak kecil membentuk kelinci kecil dari plastisin warna.",
        correctAnswer = "Anak kecil membentuk kelinci kecil dari plastisin warna.",
        audioToSpeak = "小朋友用彩泥捏出了一只小兔子",
        options = listOf(
            "Anak kecil membentuk kelinci kecil dari plastisin warna.",
            "Saya sudah memesan restoran untuk besok pukul enam sore.",
            "Hasil pertandingan benar-benar di luar dugaan semua orang.",
            "Penjualan produk baru kali ini mencapai target yang diharapkan."
        )
    ),

    Exercise(
        id = "u210_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "别人 满怀 热情 时 千万 别 泼 冷水",
        targetPinyin = "Biérén mǎnhuái rèqíng shí qiānwàn bié pō lěngshuǐ",
        targetTranslation = "Saat orang lain penuh semangat janganlah mematahkan semangatnya.",
        correctAnswer = "Saat orang lain penuh semangat janganlah mematahkan semangatnya.",
        illustrationRes = 0,
        audioToSpeak = "别人满怀热情时千万别泼冷水",
        options = listOf(
            "Saat orang lain penuh semangat janganlah mematahkan semangatnya.",
            "Berjalan setelah hujan hati-hati jangan sampai lumpur memercik ke celana.",
            "Di Festival Siram Air orang saling menyiram air mengirim doa.",
            "Anak kecil membentuk kelinci kecil dari plastisin warna."
        )
    ),

    Exercise(
        id = "u210_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak kecil membentuk kelinci kecil dari plastisin warna.",
        targetHanzi = "小朋友 用 彩 泥 捏 出 了 一 只 小兔子",
        targetPinyin = "Xiǎopéngyou yòng cǎi ní niē chū le yì zhī xiǎotùzi",
        wordChips = listOf("出:chū", "小兔子:xiǎotùzi", "彩:cǎi", "泥:ní", "捏:niē", "用:yòng", "一:yì", "了:le", "只:zhī", "小朋友:Xiǎopéngyou"),
        correctAnswer = "小朋友,用,彩,泥,捏,出,了,一,只,小兔子",
        illustrationRes = 0,
        audioToSpeak = "小朋友用彩泥捏出了一只小兔子"
    ),

    Exercise(
        id = "u210_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat orang lain penuh semangat janganlah mematahkan semangatnya.",
        targetHanzi = "别人 满怀 热情 时 千万 别 泼 冷水",
        targetPinyin = "Biérén mǎnhuái rèqíng shí qiānwàn bié pō lěngshuǐ",
        wordChips = listOf("时:shí", "泼:pō", "热情:rèqíng", "冷水:lěngshuǐ", "满怀:mǎnhuái", "别人:Biérén", "别:bié", "千万:qiānwàn"),
        correctAnswer = "别人,满怀,热情,时,千万,别,泼,冷水",
        audioToSpeak = "别人满怀热情时千万别泼冷水"
    )
)
