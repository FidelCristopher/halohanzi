package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 248 - Stage 7: Bayi & Satuan Kapal
 * Kosakata: 婴儿 (yīng'ér), 艘 (sōu)
 */

val bab248Stage7Part1Exercises = listOf(
    Exercise(
        id = "u248_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "摇篮里的小婴儿睡得真香甜",
        targetPinyin = "Yáolán lǐ de xiǎo yīng'ér shuìde zhēn xiāngtián",
        targetTranslation = "Bayi kecil di dalam buaian tidur dengan sangat nyenyak.",
        dialogueSpeakerText = "远处海面上驶来一艘白色邮轮",
        dialogueSpeakerPinyin = "Yuǎnchù hǎimiàn shàng shǐlái yì sōu báisè yóulún",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "香甜:xiāngtián", "真:zhēn", "婴儿:yīng'ér", "里:lǐ", "睡得:shuìde", "摇篮:Yáolán", "小:xiǎo"),
        correctAnswer = "摇篮,里,的,小,婴儿,睡得,真,香甜",
        audioToSpeak = "摇篮里的小婴儿睡得真香甜。"
    ),
    Exercise(
        id = "u248_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "远处海面上驶来一艘白色邮轮",
        targetPinyin = "Yuǎnchù hǎimiàn shàng shǐlái yì sōu báisè yóulún",
        targetTranslation = "Di permukaan laut yang jauh melaju sebuah kapal pesiar putih.",
        dialogueSpeakerText = "摇篮里的小婴儿睡得真香甜",
        dialogueSpeakerPinyin = "Yáolán lǐ de xiǎo yīng'ér shuìde zhēn xiāngtián",
        dialogueBlankIsFirst = false,
        wordChips = listOf("海面:hǎimiàn", "远处:Yuǎnchù", "邮轮:yóulún", "上:shàng", "驶来:shǐlái", "一:yì", "艘:sōu", "白色:báisè"),
        correctAnswer = "远处,海面,上,驶来,一,艘,白色,邮轮",
        audioToSpeak = "远处海面上驶来一艘白色邮轮。"
    ),
    Exercise(
        id = "u248_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "摇篮里的小婴儿睡得真香甜",
        targetPinyin = "Yáolán lǐ de xiǎo yīng'ér shuìde zhēn xiāngtián",
        targetTranslation = "Bayi kecil di dalam buaian tidur dengan sangat nyenyak.",
        sentenceWithBlank = "____ 里 的 小 婴儿 睡得 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("摇篮:Yáolán", "香甜:xiāngtián", "的:de", "真:zhēn"),
        correctAnswer = "摇篮,香甜",
        audioToSpeak = "摇篮里的小婴儿睡得真香甜。"
    ),
    Exercise(
        id = "u248_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "远处海面上驶来一艘白色邮轮",
        targetPinyin = "Yuǎnchù hǎimiàn shàng shǐlái yì sōu báisè yóulún",
        targetTranslation = "Di permukaan laut yang jauh melaju sebuah kapal pesiar putih.",
        sentenceWithBlank = "____ 海面 上 驶来 一 艘 白色 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("远处:Yuǎnchù", "邮轮:yóulún", "海面:hǎimiàn", "上:shàng"),
        correctAnswer = "远处,邮轮",
        audioToSpeak = "远处海面上驶来一艘白色邮轮。"
    ),
    Exercise(
        id = "u248_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "婴儿",
        targetPinyin = "yīng'ér",
        targetTranslation = "bayi",
        correctAnswer = "bayi",
        audioToSpeak = "婴儿",
        pictureOptions = listOf(
            PictureOption("u248_s7_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u248_s7_p1_p1_1", "bayi", "", R.drawable.art_child_boy, true),
            PictureOption("u248_s7_p1_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u248_s7_p1_p1_2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u248_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "艘",
        targetPinyin = "sōu",
        targetTranslation = "buah (satuan kapal)",
        correctAnswer = "buah (satuan kapal)",
        audioToSpeak = "艘",
        pictureOptions = listOf(
            PictureOption("u248_s7_p1_p2_1", "buah (satuan kapal)", "", R.drawable.art_food_tomato, true),
            PictureOption("u248_s7_p1_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u248_s7_p1_p2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u248_s7_p1_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u248_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "政策",
        targetPinyin = "zhèngcè",
        targetTranslation = "kebijakan",
        correctAnswer = "kebijakan",
        audioToSpeak = "政策",
        pictureOptions = listOf(
            PictureOption("u248_s7_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u248_s7_p1_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u248_s7_p1_q3_pc1_opt1", "kebijakan", "", R.drawable.art_law_court, true),
            PictureOption("u248_s7_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u248_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "官方",
        targetPinyin = "guānfāng",
        targetTranslation = "resmi (pemerintah/lembaga)",
        correctAnswer = "resmi (pemerintah/lembaga)",
        audioToSpeak = "官方",
        pictureOptions = listOf(
            PictureOption("u248_s7_p1_q3_pc2_opt1", "resmi (pemerintah/lembaga)", "", R.drawable.art_law_court, true),
            PictureOption("u248_s7_p1_q3_pc2_opt4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u248_s7_p1_q3_pc2_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u248_s7_p1_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u248_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u248_s7_p1_q3_1", "婴儿", "yīng'ér", "bayi"),
            MatchPairItem("u248_s7_p1_q3_2", "艘", "sōu", "buah (satuan kapal)"),
            MatchPairItem("u248_s7_p1_q3_3", "政策", "zhèngcè", "kebijakan"),
            MatchPairItem("u248_s7_p1_q3_4", "官方", "guānfāng", "resmi (pemerintah/lembaga)")
        )
    ),
    Exercise(
        id = "u248_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bayi",
        sentenceWithBlank = "婴儿 (________)",
        targetHanzi = "婴儿",
        targetPinyin = "yīng'ér",
        correctAnswer = "yinger",
        keyboardKeys = listOf("y", "i", "n", "g", "e", "r", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "婴儿"
    ),
    Exercise(
        id = "u248_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buah (satuan kapal)",
        sentenceWithBlank = "艘 (________)",
        targetHanzi = "艘",
        targetPinyin = "sōu",
        correctAnswer = "sou",
        keyboardKeys = listOf("s", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "艘"
    ),
    Exercise(
        id = "u248_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "摇篮 里 的 小 婴儿 睡得 真 香甜",
        targetPinyin = "Yáolán lǐ de xiǎo yīng'ér shuìde zhēn xiāngtián",
        targetTranslation = "Bayi kecil di dalam buaian tidur dengan sangat nyenyak.",
        options = listOf(
            "Bayi kecil di dalam buaian tidur dengan sangat nyenyak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bayi kecil di dalam buaian tidur dengan sangat nyenyak.",
        audioToSpeak = "摇篮里的小婴儿睡得真香甜。"
    ),
    Exercise(
        id = "u248_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "远处 海面 上 驶来 一 艘 白色 邮轮",
        targetPinyin = "Yuǎnchù hǎimiàn shàng shǐlái yì sōu báisè yóulún",
        targetTranslation = "Di permukaan laut yang jauh melaju sebuah kapal pesiar putih.",
        options = listOf(
            "Di permukaan laut yang jauh melaju sebuah kapal pesiar putih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di permukaan laut yang jauh melaju sebuah kapal pesiar putih.",
        audioToSpeak = "远处海面上驶来一艘白色邮轮。"
    ),
    Exercise(
        id = "u248_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "摇篮 里 的 小 婴儿 睡得 真 香甜",
        targetPinyin = "Yáolán lǐ de xiǎo yīng'ér shuìde zhēn xiāngtián",
        targetTranslation = "Bayi kecil di dalam buaian tidur dengan sangat nyenyak.",
        sentenceWithBlank = "________ kecil di dalam buaian tidur dengan sangat nyenyak.",
        options = listOf("mekanisme", "kebijakan", "resmi (pemerintah", "bayi"),
        correctAnswer = "bayi",
        audioToSpeak = "摇篮里的小婴儿睡得真香甜。"
    ),
    Exercise(
        id = "u248_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bayi kecil di dalam buaian tidur dengan sangat nyenyak.",
        targetHanzi = "摇篮 里 的 小 婴儿 睡得 真 香甜",
        targetPinyin = "Yáolán lǐ de xiǎo yīng'ér shuìde zhēn xiāngtián",
        wordChips = listOf("的:de", "香甜:xiāngtián", "真:zhēn", "婴儿:yīng'ér", "里:lǐ", "睡得:shuìde", "摇篮:Yáolán", "小:xiǎo"),
        correctAnswer = "摇篮,里,的,小,婴儿,睡得,真,香甜",
        illustrationRes = 0,
        audioToSpeak = "摇篮里的小婴儿睡得真香甜。"
    ),
    Exercise(
        id = "u248_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di permukaan laut yang jauh melaju sebuah kapal pesiar putih.",
        targetHanzi = "远处 海面 上 驶来 一 艘 白色 邮轮",
        targetPinyin = "Yuǎnchù hǎimiàn shàng shǐlái yì sōu báisè yóulún",
        wordChips = listOf("海面:hǎimiàn", "远处:Yuǎnchù", "邮轮:yóulún", "上:shàng", "驶来:shǐlái", "一:yì", "艘:sōu", "白色:báisè"),
        correctAnswer = "远处,海面,上,驶来,一,艘,白色,邮轮",
        audioToSpeak = "远处海面上驶来一艘白色邮轮。"
    )
)

val bab248Stage7Part2Exercises = listOf(
    Exercise(
        id = "u248_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "婴儿",
        targetPinyin = "yīng'ér",
        targetTranslation = "bayi",
        correctAnswer = "bayi",
        audioToSpeak = "婴儿",
        pictureOptions = listOf(
            PictureOption("u248_s7_p2_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u248_s7_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u248_s7_p2_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u248_s7_p2_p1_1", "bayi", "", R.drawable.art_child_boy, true)
        )
    ),
    Exercise(
        id = "u248_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "艘",
        targetPinyin = "sōu",
        targetTranslation = "buah (satuan kapal)",
        correctAnswer = "buah (satuan kapal)",
        audioToSpeak = "艘",
        pictureOptions = listOf(
            PictureOption("u248_s7_p2_p2_1", "buah (satuan kapal)", "", R.drawable.art_food_tomato, true),
            PictureOption("u248_s7_p2_p2_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u248_s7_p2_p2_4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u248_s7_p2_p2_2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u248_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "政策",
        targetPinyin = "zhèngcè",
        targetTranslation = "kebijakan",
        correctAnswer = "kebijakan",
        audioToSpeak = "政策",
        pictureOptions = listOf(
            PictureOption("u248_s7_p2_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u248_s7_p2_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u248_s7_p2_q3_pc1_opt1", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u248_s7_p2_q3_pc1_opt3", "kebijakan", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u248_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "官方",
        targetPinyin = "guānfāng",
        targetTranslation = "resmi (pemerintah/lembaga)",
        correctAnswer = "resmi (pemerintah/lembaga)",
        audioToSpeak = "官方",
        pictureOptions = listOf(
            PictureOption("u248_s7_p2_q3_pc2_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u248_s7_p2_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u248_s7_p2_q3_pc2_opt3", "resmi (pemerintah/lembaga)", "", R.drawable.art_law_court, true),
            PictureOption("u248_s7_p2_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u248_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u248_s7_p2_q3_1", "婴儿", "yīng'ér", "bayi"),
            MatchPairItem("u248_s7_p2_q3_2", "艘", "sōu", "buah (satuan kapal)"),
            MatchPairItem("u248_s7_p2_q3_3", "政策", "zhèngcè", "kebijakan"),
            MatchPairItem("u248_s7_p2_q3_4", "官方", "guānfāng", "resmi (pemerintah/lembaga)")
        )
    ),
    Exercise(
        id = "u248_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bayi",
        sentenceWithBlank = "婴儿 (________)",
        targetHanzi = "婴儿",
        targetPinyin = "yīng'ér",
        correctAnswer = "yinger",
        keyboardKeys = listOf("y", "i", "n", "g", "e", "r", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "婴儿"
    ),
    Exercise(
        id = "u248_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buah (satuan kapal)",
        sentenceWithBlank = "艘 (________)",
        targetHanzi = "艘",
        targetPinyin = "sōu",
        correctAnswer = "sou",
        keyboardKeys = listOf("s", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "艘"
    ),
    Exercise(
        id = "u248_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "商场 二楼 设有 干净 舒适的 婴儿 护理室",
        targetPinyin = "Shāngchǎng èrlóu shèyǒu gānjìng shūshìde yīng'ér hùlǐshì",
        targetTranslation = "Di lantai dua mal tersedia ruang perawatan bayi yang bersih dan nyaman.",
        options = listOf(
            "Di lantai dua mal tersedia ruang perawatan bayi yang bersih dan nyaman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di lantai dua mal tersedia ruang perawatan bayi yang bersih dan nyaman.",
        audioToSpeak = "商场二楼设有干净舒适的婴儿护理室。"
    ),
    Exercise(
        id = "u248_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "码头 上 停靠 着 好几 艘 远洋 货船",
        targetPinyin = "Mǎtóu shàng tíngkào zhe hǎojǐ sōu yuǎnyáng huòchuán",
        targetTranslation = "Di dermaga bersandar beberapa buah kapal barang samudra.",
        options = listOf(
            "Di dermaga bersandar beberapa buah kapal barang samudra.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dermaga bersandar beberapa buah kapal barang samudra.",
        audioToSpeak = "码头上停靠着好几艘远洋货船。"
    ),
    Exercise(
        id = "u248_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "商场 二楼 设有 干净 舒适的 婴儿 护理室",
        targetPinyin = "Shāngchǎng èrlóu shèyǒu gānjìng shūshìde yīng'ér hùlǐshì",
        targetTranslation = "Di lantai dua mal tersedia ruang perawatan bayi yang bersih dan nyaman.",
        sentenceWithBlank = "Di lantai dua mal tersedia ruang perawatan ________ yang bersih dan nyaman.",
        options = listOf("resmi (pemerintah", "kebijakan", "bayi", "mekanisme"),
        correctAnswer = "bayi",
        audioToSpeak = "商场二楼设有干净舒适的婴儿护理室。"
    ),
    Exercise(
        id = "u248_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di lantai dua mal tersedia ruang perawatan bayi yang bersih dan nyaman.",
        targetHanzi = "商场 二楼 设有 干净 舒适的 婴儿 护理室",
        targetPinyin = "Shāngchǎng èrlóu shèyǒu gānjìng shūshìde yīng'ér hùlǐshì",
        wordChips = listOf("商场:Shāngchǎng", "设有:shèyǒu", "二楼:èrlóu", "护理室:hùlǐshì", "舒适的:shūshìde", "婴儿:yīng'ér", "干净:gānjìng"),
        correctAnswer = "商场,二楼,设有,干净,舒适的,婴儿,护理室",
        illustrationRes = 0,
        audioToSpeak = "商场二楼设有干净舒适的婴儿护理室。"
    ),
    Exercise(
        id = "u248_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di dermaga bersandar beberapa buah kapal barang samudra.",
        targetHanzi = "码头 上 停靠 着 好几 艘 远洋 货船",
        targetPinyin = "Mǎtóu shàng tíngkào zhe hǎojǐ sōu yuǎnyáng huòchuán",
        wordChips = listOf("码头:Mǎtóu", "艘:sōu", "好几:hǎojǐ", "着:zhe", "上:shàng", "远洋:yuǎnyáng", "货船:huòchuán", "停靠:tíngkào"),
        correctAnswer = "码头,上,停靠,着,好几,艘,远洋,货船",
        audioToSpeak = "码头上停靠着好几艘远洋货船。"
    )
)
