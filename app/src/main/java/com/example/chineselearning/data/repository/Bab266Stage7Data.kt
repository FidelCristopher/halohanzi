package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 266 - Stage 7: Permen & Menggoreng/Meledak
 * Kosakata: 糖果 (tángguǒ), 炸 (zhà)
 */

val bab266Stage7Part1Exercises = listOf(
    Exercise(
        id = "u266_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "过年时家里桌上摆满了坚果和糖果",
        targetPinyin = "Guònián shí jiālǐ zhuōshàng bǎimǎnle jiānguǒ hé tángguǒ",
        targetTranslation = "Saat tahun baru, meja rumah penuh kacang-kacangan dan permen.",
        dialogueSpeakerText = "周末妈妈在厨房炸了香脆的鸡排",
        dialogueSpeakerPinyin = "Zhōumò māma zài chúfáng zhà le xiāngcuìde jīpái",
        dialogueBlankIsFirst = true,
        wordChips = listOf("家里:jiālǐ", "过年:Guònián", "摆满了:bǎimǎnle", "坚果:jiānguǒ", "时:shí", "和:hé", "桌上:zhuōshàng", "糖果:tángguǒ"),
        correctAnswer = "过年,时,家里,桌上,摆满了,坚果,和,糖果",
        audioToSpeak = "过年时家里桌上摆满了坚果和糖果。"
    ),
    Exercise(
        id = "u266_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末妈妈在厨房炸了香脆的鸡排",
        targetPinyin = "Zhōumò māma zài chúfáng zhà le xiāngcuìde jīpái",
        targetTranslation = "Akhir pekan Ibu menggoreng ayam renyah di dapur.",
        dialogueSpeakerText = "过年时家里桌上摆满了坚果和糖果",
        dialogueSpeakerPinyin = "Guònián shí jiālǐ zhuōshàng bǎimǎnle jiānguǒ hé tángguǒ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "周末:Zhōumò", "在:zài", "鸡排:jīpái", "炸:zhà", "妈妈:māma", "厨房:chúfáng", "香脆的:xiāngcuìde"),
        correctAnswer = "周末,妈妈,在,厨房,炸,了,香脆的,鸡排",
        audioToSpeak = "周末妈妈在厨房炸了香脆的鸡排。"
    ),
    Exercise(
        id = "u266_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "过年时家里桌上摆满了坚果和糖果",
        targetPinyin = "Guònián shí jiālǐ zhuōshàng bǎimǎnle jiānguǒ hé tángguǒ",
        targetTranslation = "Saat tahun baru, meja rumah penuh kacang-kacangan dan permen.",
        sentenceWithBlank = "____ 时 家里 桌上 摆满了 坚果 和 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("过年:Guònián", "糖果:tángguǒ", "家里:jiālǐ", "摆满了:bǎimǎnle"),
        correctAnswer = "过年,糖果",
        audioToSpeak = "过年时家里桌上摆满了坚果和糖果。"
    ),
    Exercise(
        id = "u266_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末妈妈在厨房炸了香脆的鸡排",
        targetPinyin = "Zhōumò māma zài chúfáng zhà le xiāngcuìde jīpái",
        targetTranslation = "Akhir pekan Ibu menggoreng ayam renyah di dapur.",
        sentenceWithBlank = "____ 妈妈 在 厨房 炸 了 香脆的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "鸡排:jīpái", "了:le", "在:zài"),
        correctAnswer = "周末,鸡排",
        audioToSpeak = "周末妈妈在厨房炸了香脆的鸡排。"
    ),
    Exercise(
        id = "u266_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "糖果",
        targetPinyin = "tángguǒ",
        targetTranslation = "permen",
        correctAnswer = "permen",
        audioToSpeak = "糖果",
        pictureOptions = listOf(
            PictureOption("u266_s7_p1_p1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u266_s7_p1_p1_4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u266_s7_p1_p1_1", "permen", "", R.drawable.art_food_cake, true),
            PictureOption("u266_s7_p1_p1_3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u266_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "炸",
        targetPinyin = "zhà",
        targetTranslation = "menggoreng / meledak",
        correctAnswer = "menggoreng / meledak",
        audioToSpeak = "炸",
        pictureOptions = listOf(
            PictureOption("u266_s7_p1_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u266_s7_p1_p2_1", "menggoreng / meledak", "", R.drawable.art_work_clipboard, true),
            PictureOption("u266_s7_p1_p2_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u266_s7_p1_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u266_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前提",
        targetPinyin = "qiántí",
        targetTranslation = "syarat utama / premis",
        correctAnswer = "syarat utama / premis",
        audioToSpeak = "前提",
        pictureOptions = listOf(
            PictureOption("u266_s7_p1_q3_pc1_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u266_s7_p1_q3_pc1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u266_s7_p1_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u266_s7_p1_q3_pc1_opt1", "syarat utama / premis", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u266_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假设",
        targetPinyin = "jiǎshè",
        targetTranslation = "andaikan / hipotesis",
        correctAnswer = "andaikan / hipotesis",
        audioToSpeak = "假设",
        pictureOptions = listOf(
            PictureOption("u266_s7_p1_q3_pc2_opt2", "andaikan / hipotesis", "", R.drawable.art_two_friends, true),
            PictureOption("u266_s7_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u266_s7_p1_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u266_s7_p1_q3_pc2_opt4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u266_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u266_s7_p1_q3_1", "糖果", "tángguǒ", "permen"),
            MatchPairItem("u266_s7_p1_q3_2", "炸", "zhà", "menggoreng / meledak"),
            MatchPairItem("u266_s7_p1_q3_3", "前提", "qiántí", "syarat utama / premis"),
            MatchPairItem("u266_s7_p1_q3_4", "假设", "jiǎshè", "andaikan / hipotesis")
        )
    ),
    Exercise(
        id = "u266_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "permen",
        sentenceWithBlank = "糖果 (________)",
        targetHanzi = "糖果",
        targetPinyin = "tángguǒ",
        correctAnswer = "tangguo",
        keyboardKeys = listOf("t", "a", "n", "g", "u", "o", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "糖果"
    ),
    Exercise(
        id = "u266_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggoreng / meledak",
        sentenceWithBlank = "炸 (________)",
        targetHanzi = "炸",
        targetPinyin = "zhà",
        correctAnswer = "zha",
        keyboardKeys = listOf("z", "h", "a", "e", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "炸"
    ),
    Exercise(
        id = "u266_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "过年 时 家里 桌上 摆满了 坚果 和 糖果",
        targetPinyin = "Guònián shí jiālǐ zhuōshàng bǎimǎnle jiānguǒ hé tángguǒ",
        targetTranslation = "Saat tahun baru, meja rumah penuh kacang-kacangan dan permen.",
        options = listOf(
            "Saat tahun baru, meja rumah penuh kacang-kacangan dan permen.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat tahun baru, meja rumah penuh kacang-kacangan dan permen.",
        audioToSpeak = "过年时家里桌上摆满了坚果和糖果。"
    ),
    Exercise(
        id = "u266_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 妈妈 在 厨房 炸 了 香脆的 鸡排",
        targetPinyin = "Zhōumò māma zài chúfáng zhà le xiāngcuìde jīpái",
        targetTranslation = "Akhir pekan Ibu menggoreng ayam renyah di dapur.",
        options = listOf(
            "Akhir pekan Ibu menggoreng ayam renyah di dapur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan Ibu menggoreng ayam renyah di dapur.",
        audioToSpeak = "周末妈妈在厨房炸了香脆的鸡排。"
    ),
    Exercise(
        id = "u266_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "过年 时 家里 桌上 摆满了 坚果 和 糖果",
        targetPinyin = "Guònián shí jiālǐ zhuōshàng bǎimǎnle jiānguǒ hé tángguǒ",
        targetTranslation = "Saat tahun baru, meja rumah penuh kacang-kacangan dan permen.",
        sentenceWithBlank = "Saat tahun baru, meja rumah penuh kacang-kacangan dan ________.",
        options = listOf("makna", "syarat utama", "permen", "andaikan"),
        correctAnswer = "permen",
        audioToSpeak = "过年时家里桌上摆满了坚果和糖果。"
    ),
    Exercise(
        id = "u266_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat tahun baru, meja rumah penuh kacang-kacangan dan permen.",
        targetHanzi = "过年 时 家里 桌上 摆满了 坚果 和 糖果",
        targetPinyin = "Guònián shí jiālǐ zhuōshàng bǎimǎnle jiānguǒ hé tángguǒ",
        wordChips = listOf("家里:jiālǐ", "过年:Guònián", "摆满了:bǎimǎnle", "坚果:jiānguǒ", "时:shí", "和:hé", "桌上:zhuōshàng", "糖果:tángguǒ"),
        correctAnswer = "过年,时,家里,桌上,摆满了,坚果,和,糖果",
        illustrationRes = 0,
        audioToSpeak = "过年时家里桌上摆满了坚果和糖果。"
    ),
    Exercise(
        id = "u266_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan Ibu menggoreng ayam renyah di dapur.",
        targetHanzi = "周末 妈妈 在 厨房 炸 了 香脆的 鸡排",
        targetPinyin = "Zhōumò māma zài chúfáng zhà le xiāngcuìde jīpái",
        wordChips = listOf("了:le", "周末:Zhōumò", "在:zài", "鸡排:jīpái", "炸:zhà", "妈妈:māma", "厨房:chúfáng", "香脆的:xiāngcuìde"),
        correctAnswer = "周末,妈妈,在,厨房,炸,了,香脆的,鸡排",
        audioToSpeak = "周末妈妈在厨房炸了香脆的鸡排。"
    )
)

val bab266Stage7Part2Exercises = listOf(
    Exercise(
        id = "u266_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "糖果",
        targetPinyin = "tángguǒ",
        targetTranslation = "permen",
        correctAnswer = "permen",
        audioToSpeak = "糖果",
        pictureOptions = listOf(
            PictureOption("u266_s7_p2_p1_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u266_s7_p2_p1_1", "permen", "", R.drawable.art_food_cake, true),
            PictureOption("u266_s7_p2_p1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u266_s7_p2_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u266_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "炸",
        targetPinyin = "zhà",
        targetTranslation = "menggoreng / meledak",
        correctAnswer = "menggoreng / meledak",
        audioToSpeak = "炸",
        pictureOptions = listOf(
            PictureOption("u266_s7_p2_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u266_s7_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u266_s7_p2_p2_1", "menggoreng / meledak", "", R.drawable.art_tour_travel, true),
            PictureOption("u266_s7_p2_p2_3", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u266_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前提",
        targetPinyin = "qiántí",
        targetTranslation = "syarat utama / premis",
        correctAnswer = "syarat utama / premis",
        audioToSpeak = "前提",
        pictureOptions = listOf(
            PictureOption("u266_s7_p2_q3_pc1_opt4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u266_s7_p2_q3_pc1_opt1", "syarat utama / premis", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u266_s7_p2_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u266_s7_p2_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u266_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假设",
        targetPinyin = "jiǎshè",
        targetTranslation = "andaikan / hipotesis",
        correctAnswer = "andaikan / hipotesis",
        audioToSpeak = "假设",
        pictureOptions = listOf(
            PictureOption("u266_s7_p2_q3_pc2_opt1", "andaikan / hipotesis", "", R.drawable.art_two_friends, true),
            PictureOption("u266_s7_p2_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u266_s7_p2_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u266_s7_p2_q3_pc2_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u266_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u266_s7_p2_q3_1", "糖果", "tángguǒ", "permen"),
            MatchPairItem("u266_s7_p2_q3_2", "炸", "zhà", "menggoreng / meledak"),
            MatchPairItem("u266_s7_p2_q3_3", "前提", "qiántí", "syarat utama / premis"),
            MatchPairItem("u266_s7_p2_q3_4", "假设", "jiǎshè", "andaikan / hipotesis")
        )
    ),
    Exercise(
        id = "u266_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "permen",
        sentenceWithBlank = "糖果 (________)",
        targetHanzi = "糖果",
        targetPinyin = "tángguǒ",
        correctAnswer = "tangguo",
        keyboardKeys = listOf("t", "a", "n", "g", "u", "o", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "糖果"
    ),
    Exercise(
        id = "u266_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggoreng / meledak",
        sentenceWithBlank = "炸 (________)",
        targetHanzi = "炸",
        targetPinyin = "zhà",
        correctAnswer = "zha",
        keyboardKeys = listOf("z", "h", "a", "e", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "炸"
    ),
    Exercise(
        id = "u266_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小朋友 少吃 糖果 晚上 睡前 记得 刷牙",
        targetPinyin = "Xiǎopéngyou shǎochī tángguǒ wǎnshang shuìqián jìde shuāyá",
        targetTranslation = "Anak-anak kurangi makan permen dan ingat sikat gigi sebelum tidur.",
        options = listOf(
            "Anak-anak kurangi makan permen dan ingat sikat gigi sebelum tidur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak-anak kurangi makan permen dan ingat sikat gigi sebelum tidur.",
        audioToSpeak = "小朋友少吃糖果晚上睡前记得刷牙。"
    ),
    Exercise(
        id = "u266_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "油炸 食品 虽然 香 但 平时 不宜 多吃",
        targetPinyin = "Yóuzhà shípǐn suīrán xiāng dàn píngshí bùyí duōchī",
        targetTranslation = "Makanan gorengan meski harum tapi sebaiknya tidak terlalu banyak dimakan.",
        options = listOf(
            "Makanan gorengan meski harum tapi sebaiknya tidak terlalu banyak dimakan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Makanan gorengan meski harum tapi sebaiknya tidak terlalu banyak dimakan.",
        audioToSpeak = "油炸食品虽然香但平时不宜多吃。"
    ),
    Exercise(
        id = "u266_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "小朋友 少吃 糖果 晚上 睡前 记得 刷牙",
        targetPinyin = "Xiǎopéngyou shǎochī tángguǒ wǎnshang shuìqián jìde shuāyá",
        targetTranslation = "Anak-anak kurangi makan permen dan ingat sikat gigi sebelum tidur.",
        sentenceWithBlank = "Anak-anak kurangi makan ________ dan ingat sikat gigi sebelum tidur.",
        options = listOf("syarat utama", "andaikan", "permen", "makna"),
        correctAnswer = "permen",
        audioToSpeak = "小朋友少吃糖果晚上睡前记得刷牙。"
    ),
    Exercise(
        id = "u266_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak-anak kurangi makan permen dan ingat sikat gigi sebelum tidur.",
        targetHanzi = "小朋友 少吃 糖果 晚上 睡前 记得 刷牙",
        targetPinyin = "Xiǎopéngyou shǎochī tángguǒ wǎnshang shuìqián jìde shuāyá",
        wordChips = listOf("睡前:shuìqián", "糖果:tángguǒ", "晚上:wǎnshang", "小朋友:Xiǎopéngyou", "刷牙:shuāyá", "记得:jìde", "少吃:shǎochī"),
        correctAnswer = "小朋友,少吃,糖果,晚上,睡前,记得,刷牙",
        illustrationRes = 0,
        audioToSpeak = "小朋友少吃糖果晚上睡前记得刷牙。"
    ),
    Exercise(
        id = "u266_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Makanan gorengan meski harum tapi sebaiknya tidak terlalu banyak dimakan.",
        targetHanzi = "油炸 食品 虽然 香 但 平时 不宜 多吃",
        targetPinyin = "Yóuzhà shípǐn suīrán xiāng dàn píngshí bùyí duōchī",
        wordChips = listOf("不宜:bùyí", "虽然:suīrán", "多吃:duōchī", "但:dàn", "平时:píngshí", "油炸:Yóuzhà", "香:xiāng", "食品:shípǐn"),
        correctAnswer = "油炸,食品,虽然,香,但,平时,不宜,多吃",
        audioToSpeak = "油炸食品虽然香但平时不宜多吃。"
    )
)
