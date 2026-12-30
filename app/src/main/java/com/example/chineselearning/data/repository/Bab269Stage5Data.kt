package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 269 - Stage 5: Mengklik, Menyalakan & Masa Remaja
 * Kosakata: 点击 (diǎnjī), 点燃 (diǎnrán), 青春期 (qīngchūnqī)
 */

val bab269Stage5Part1Exercises = listOf(
    Exercise(
        id = "u269_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请点击屏幕右下角的按钮确认提交",
        targetPinyin = "Qǐng diǎnjī píngmù yòuxiàjiǎo de ànniǔ quèrèn tíjiāo",
        targetTranslation = "Silakan klik tombol di pojok kanan bawah layar untuk mengirim.",
        dialogueSpeakerText = "生日派对上大家点燃了蛋糕上的蜡烛",
        dialogueSpeakerPinyin = "Shēngrì pàiduìshàng dàjiā diǎnrán le dàngāo shàngde làzhú",
        dialogueBlankIsFirst = true,
        wordChips = listOf("确认:quèrèn", "提交:tíjiāo", "点击:diǎnjī", "屏幕:píngmù", "请:Qǐng", "的:de", "按钮:ànniǔ", "右下角:yòuxiàjiǎo"),
        correctAnswer = "请,点击,屏幕,右下角,的,按钮,确认,提交",
        audioToSpeak = "请点击屏幕右下角的按钮确认提交。"
    ),
    Exercise(
        id = "u269_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "生日派对上大家点燃了蛋糕上的蜡烛",
        targetPinyin = "Shēngrì pàiduìshàng dàjiā diǎnrán le dàngāo shàngde làzhú",
        targetTranslation = "Di pesta ulang tahun semua menyalakan lilin di atas kue.",
        dialogueSpeakerText = "请点击屏幕右下角的按钮确认提交",
        dialogueSpeakerPinyin = "Qǐng diǎnjī píngmù yòuxiàjiǎo de ànniǔ quèrèn tíjiāo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("蛋糕:dàngāo", "大家:dàjiā", "派对上:pàiduìshàng", "点燃:diǎnrán", "生日:Shēngrì", "了:le", "上的:shàngde", "蜡烛:làzhú"),
        correctAnswer = "生日,派对上,大家,点燃,了,蛋糕,上的,蜡烛",
        audioToSpeak = "生日派对上大家点燃了蛋糕上的蜡烛。"
    ),
    Exercise(
        id = "u269_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请点击屏幕右下角的按钮确认提交",
        targetPinyin = "Qǐng diǎnjī píngmù yòuxiàjiǎo de ànniǔ quèrèn tíjiāo",
        targetTranslation = "Silakan klik tombol di pojok kanan bawah layar untuk mengirim.",
        sentenceWithBlank = "____ 点击 屏幕 右下角 的 按钮 确认 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "提交:tíjiāo", "确认:quèrèn", "点击:diǎnjī"),
        correctAnswer = "请,提交",
        audioToSpeak = "请点击屏幕右下角的按钮确认提交。"
    ),
    Exercise(
        id = "u269_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "生日派对上大家点燃了蛋糕上的蜡烛",
        targetPinyin = "Shēngrì pàiduìshàng dàjiā diǎnrán le dàngāo shàngde làzhú",
        targetTranslation = "Di pesta ulang tahun semua menyalakan lilin di atas kue.",
        sentenceWithBlank = "____ 派对上 大家 点燃 了 蛋糕 上的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("生日:Shēngrì", "蜡烛:làzhú", "蛋糕:dàngāo", "大家:dàjiā"),
        correctAnswer = "生日,蜡烛",
        audioToSpeak = "生日派对上大家点燃了蛋糕上的蜡烛。"
    ),
    Exercise(
        id = "u269_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点击",
        targetPinyin = "diǎnjī",
        targetTranslation = "mengklik",
        correctAnswer = "mengklik",
        audioToSpeak = "点击",
        pictureOptions = listOf(
            PictureOption("u269_s5_p1_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u269_s5_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u269_s5_p1_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u269_s5_p1_p1_1", "mengklik", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u269_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点燃",
        targetPinyin = "diǎnrán",
        targetTranslation = "menyalakan api / membakar semangat",
        correctAnswer = "menyalakan api / membakar semangat",
        audioToSpeak = "点燃",
        pictureOptions = listOf(
            PictureOption("u269_s5_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u269_s5_p1_p2_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u269_s5_p1_p2_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u269_s5_p1_p2_1", "menyalakan api / membakar semangat", "", R.drawable.art_expr_cheer_yay, true)
        )
    ),
    Exercise(
        id = "u269_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当今",
        targetPinyin = "dāngjīn",
        targetTranslation = "masa kini / zaman sekarang",
        correctAnswer = "masa kini / zaman sekarang",
        audioToSpeak = "当今",
        pictureOptions = listOf(
            PictureOption("u269_s5_p1_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u269_s5_p1_q3_pc1_opt4", "masa kini / zaman sekarang", "", R.drawable.art_time_clock, true),
            PictureOption("u269_s5_p1_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u269_s5_p1_q3_pc1_opt1", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u269_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常年",
        targetPinyin = "chángnián",
        targetTranslation = "sepanjang tahun",
        correctAnswer = "sepanjang tahun",
        audioToSpeak = "常年",
        pictureOptions = listOf(
            PictureOption("u269_s5_p1_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u269_s5_p1_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u269_s5_p1_q3_pc2_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u269_s5_p1_q3_pc2_opt4", "sepanjang tahun", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u269_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u269_s5_p1_q3_1", "点击", "diǎnjī", "mengklik"),
            MatchPairItem("u269_s5_p1_q3_2", "点燃", "diǎnrán", "menyalakan api / membakar semangat"),
            MatchPairItem("u269_s5_p1_q3_3", "当今", "dāngjīn", "masa kini / zaman sekarang"),
            MatchPairItem("u269_s5_p1_q3_4", "常年", "chángnián", "sepanjang tahun")
        )
    ),
    Exercise(
        id = "u269_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengklik",
        sentenceWithBlank = "点击 (________)",
        targetHanzi = "点击",
        targetPinyin = "diǎnjī",
        correctAnswer = "dianji",
        keyboardKeys = listOf("d", "i", "a", "n", "j", "e", "o", "u", "b", "g", "h", "l"),
        audioToSpeak = "点击"
    ),
    Exercise(
        id = "u269_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyalakan api / membakar semangat",
        sentenceWithBlank = "点燃 (________)",
        targetHanzi = "点燃",
        targetPinyin = "diǎnrán",
        correctAnswer = "dianran",
        keyboardKeys = listOf("d", "i", "a", "n", "r", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "点燃"
    ),
    Exercise(
        id = "u269_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 点击 屏幕 右下角 的 按钮 确认 提交",
        targetPinyin = "Qǐng diǎnjī píngmù yòuxiàjiǎo de ànniǔ quèrèn tíjiāo",
        targetTranslation = "Silakan klik tombol di pojok kanan bawah layar untuk mengirim.",
        options = listOf(
            "Silakan klik tombol di pojok kanan bawah layar untuk mengirim.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan klik tombol di pojok kanan bawah layar untuk mengirim.",
        audioToSpeak = "请点击屏幕右下角的按钮确认提交。"
    ),
    Exercise(
        id = "u269_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "生日 派对上 大家 点燃 了 蛋糕 上的 蜡烛",
        targetPinyin = "Shēngrì pàiduìshàng dàjiā diǎnrán le dàngāo shàngde làzhú",
        targetTranslation = "Di pesta ulang tahun semua menyalakan lilin di atas kue.",
        options = listOf(
            "Di pesta ulang tahun semua menyalakan lilin di atas kue.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di pesta ulang tahun semua menyalakan lilin di atas kue.",
        audioToSpeak = "生日派对上大家点燃了蛋糕上的蜡烛。"
    ),
    Exercise(
        id = "u269_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 点击 屏幕 右下角 的 按钮 确认 提交",
        targetPinyin = "Qǐng diǎnjī píngmù yòuxiàjiǎo de ànniǔ quèrèn tíjiāo",
        targetTranslation = "Silakan klik tombol di pojok kanan bawah layar untuk mengirim.",
        sentenceWithBlank = "Arti dari 「点击」 adalah ________.",
        options = listOf("berlanjut", "masa kini", "mengklik", "sepanjang tahun"),
        correctAnswer = "mengklik",
        audioToSpeak = "请点击屏幕右下角的按钮确认提交。"
    ),
    Exercise(
        id = "u269_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan klik tombol di pojok kanan bawah layar untuk mengirim.",
        targetHanzi = "请 点击 屏幕 右下角 的 按钮 确认 提交",
        targetPinyin = "Qǐng diǎnjī píngmù yòuxiàjiǎo de ànniǔ quèrèn tíjiāo",
        wordChips = listOf("确认:quèrèn", "提交:tíjiāo", "点击:diǎnjī", "屏幕:píngmù", "请:Qǐng", "的:de", "按钮:ànniǔ", "右下角:yòuxiàjiǎo"),
        correctAnswer = "请,点击,屏幕,右下角,的,按钮,确认,提交",
        illustrationRes = 0,
        audioToSpeak = "请点击屏幕右下角的按钮确认提交。"
    ),
    Exercise(
        id = "u269_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di pesta ulang tahun semua menyalakan lilin di atas kue.",
        targetHanzi = "生日 派对上 大家 点燃 了 蛋糕 上的 蜡烛",
        targetPinyin = "Shēngrì pàiduìshàng dàjiā diǎnrán le dàngāo shàngde làzhú",
        wordChips = listOf("蛋糕:dàngāo", "大家:dàjiā", "派对上:pàiduìshàng", "点燃:diǎnrán", "生日:Shēngrì", "了:le", "上的:shàngde", "蜡烛:làzhú"),
        correctAnswer = "生日,派对上,大家,点燃,了,蛋糕,上的,蜡烛",
        audioToSpeak = "生日派对上大家点燃了蛋糕上的蜡烛。"
    )
)

val bab269Stage5Part2Exercises = listOf(
    Exercise(
        id = "u269_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点燃",
        targetPinyin = "diǎnrán",
        targetTranslation = "menyalakan api / membakar semangat",
        correctAnswer = "menyalakan api / membakar semangat",
        audioToSpeak = "点燃",
        pictureOptions = listOf(
            PictureOption("u269_s5_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u269_s5_p2_p1_1", "menyalakan api / membakar semangat", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u269_s5_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u269_s5_p2_p1_2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u269_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "青春期",
        targetPinyin = "qīngchūnqī",
        targetTranslation = "masa remaja / pubertas",
        correctAnswer = "masa remaja / pubertas",
        audioToSpeak = "青春期",
        pictureOptions = listOf(
            PictureOption("u269_s5_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u269_s5_p2_p2_4", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u269_s5_p2_p2_1", "masa remaja / pubertas", "", R.drawable.art_child_boy, true),
            PictureOption("u269_s5_p2_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false)
        )
    ),
    Exercise(
        id = "u269_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当今",
        targetPinyin = "dāngjīn",
        targetTranslation = "masa kini / zaman sekarang",
        correctAnswer = "masa kini / zaman sekarang",
        audioToSpeak = "当今",
        pictureOptions = listOf(
            PictureOption("u269_s5_p2_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u269_s5_p2_q3_pc1_opt1", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u269_s5_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u269_s5_p2_q3_pc1_opt2", "masa kini / zaman sekarang", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u269_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常年",
        targetPinyin = "chángnián",
        targetTranslation = "sepanjang tahun",
        correctAnswer = "sepanjang tahun",
        audioToSpeak = "常年",
        pictureOptions = listOf(
            PictureOption("u269_s5_p2_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u269_s5_p2_q3_pc2_opt1", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u269_s5_p2_q3_pc2_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u269_s5_p2_q3_pc2_opt3", "sepanjang tahun", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u269_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u269_s5_p2_q3_1", "点燃", "diǎnrán", "menyalakan api / membakar semangat"),
            MatchPairItem("u269_s5_p2_q3_2", "青春期", "qīngchūnqī", "masa remaja / pubertas"),
            MatchPairItem("u269_s5_p2_q3_3", "当今", "dāngjīn", "masa kini / zaman sekarang"),
            MatchPairItem("u269_s5_p2_q3_4", "常年", "chángnián", "sepanjang tahun")
        )
    ),
    Exercise(
        id = "u269_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyalakan api / membakar semangat",
        sentenceWithBlank = "点燃 (________)",
        targetHanzi = "点燃",
        targetPinyin = "diǎnrán",
        correctAnswer = "dianran",
        keyboardKeys = listOf("d", "i", "a", "n", "r", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "点燃"
    ),
    Exercise(
        id = "u269_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masa remaja / pubertas",
        sentenceWithBlank = "青春期 (________)",
        targetHanzi = "青春期",
        targetPinyin = "qīngchūnqī",
        correctAnswer = "qingchunqi",
        keyboardKeys = listOf("q", "i", "n", "g", "c", "h", "u", "a", "e", "o", "b", "d"),
        audioToSpeak = "青春期"
    ),
    Exercise(
        id = "u269_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "父母 要多 倾听 青春期 孩子 的 内心 想法",
        targetPinyin = "Fùmǔ yàoduō qīngtīng qīngchūnqī háizi de nèixīn xiǎngfǎ",
        targetTranslation = "Orang tua perlu banyak mendengarkan isi hati anak di masa remaja.",
        options = listOf(
            "Orang tua perlu banyak mendengarkan isi hati anak di masa remaja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Orang tua perlu banyak mendengarkan isi hati anak di masa remaja.",
        audioToSpeak = "父母要多倾听青春期孩子的内心想法。"
    ),
    Exercise(
        id = "u269_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "点击 这里 可以 免费 试听 第一课 音频",
        targetPinyin = "Diǎnjī zhèlǐ kěyǐ miǎnfèi shìtīng dìyīkè yīnpín",
        targetTranslation = "Klik di sini untuk mendengarkan contoh audio pelajaran pertama gratis.",
        options = listOf(
            "Klik di sini untuk mendengarkan contoh audio pelajaran pertama gratis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Klik di sini untuk mendengarkan contoh audio pelajaran pertama gratis.",
        audioToSpeak = "点击这里可以免费试听第一课音频。"
    ),
    Exercise(
        id = "u269_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "父母 要多 倾听 青春期 孩子 的 内心 想法",
        targetPinyin = "Fùmǔ yàoduō qīngtīng qīngchūnqī háizi de nèixīn xiǎngfǎ",
        targetTranslation = "Orang tua perlu banyak mendengarkan isi hati anak di masa remaja.",
        sentenceWithBlank = "Arti dari 「点燃」 adalah ________.",
        options = listOf("sepanjang tahun", "berlanjut", "menyalakan api", "masa kini"),
        correctAnswer = "menyalakan api",
        audioToSpeak = "父母要多倾听青春期孩子的内心想法。"
    ),
    Exercise(
        id = "u269_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Orang tua perlu banyak mendengarkan isi hati anak di masa remaja.",
        targetHanzi = "父母 要多 倾听 青春期 孩子 的 内心 想法",
        targetPinyin = "Fùmǔ yàoduō qīngtīng qīngchūnqī háizi de nèixīn xiǎngfǎ",
        wordChips = listOf("孩子:háizi", "父母:Fùmǔ", "的:de", "要多:yàoduō", "内心:nèixīn", "想法:xiǎngfǎ", "倾听:qīngtīng", "青春期:qīngchūnqī"),
        correctAnswer = "父母,要多,倾听,青春期,孩子,的,内心,想法",
        illustrationRes = 0,
        audioToSpeak = "父母要多倾听青春期孩子的内心想法。"
    ),
    Exercise(
        id = "u269_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Klik di sini untuk mendengarkan contoh audio pelajaran pertama gratis.",
        targetHanzi = "点击 这里 可以 免费 试听 第一课 音频",
        targetPinyin = "Diǎnjī zhèlǐ kěyǐ miǎnfèi shìtīng dìyīkè yīnpín",
        wordChips = listOf("第一课:dìyīkè", "点击:Diǎnjī", "音频:yīnpín", "可以:kěyǐ", "免费:miǎnfèi", "这里:zhèlǐ", "试听:shìtīng"),
        correctAnswer = "点击,这里,可以,免费,试听,第一课,音频",
        audioToSpeak = "点击这里可以免费试听第一课音频。"
    )
)
