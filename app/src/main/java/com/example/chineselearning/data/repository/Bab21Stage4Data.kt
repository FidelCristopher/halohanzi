package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 21 - Stage 4: Keluar Rumah & Naik ke Sini
 * Kosakata: 出门 (chūmén), 上来 (shànglái)
 */

val bab21Stage4Part1Exercises = listOf(
    Exercise(
        id = "u21_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "出门记得带钥匙",
        targetPinyin = "Chūmén jìde dài yàoshi",
        targetTranslation = "Keluar rumah ingat bawa kunci.",
        dialogueSpeakerText = "我在二楼你上来吧",
        dialogueSpeakerPinyin = "Wǒzài èrlóu nǐ shànglái ba",
        dialogueBlankIsFirst = true,
        wordChips = listOf("出门:Chūmén", "记得:jìde", "钥匙:yàoshi", "带:dài"),
        correctAnswer = "出门,记得,带,钥匙",
        audioToSpeak = "出门记得带钥匙。"
    ),
    Exercise(
        id = "u21_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我在二楼你上来吧",
        targetPinyin = "Wǒzài èrlóu nǐ shànglái ba",
        targetTranslation = "Saya di lantai dua, kamu naik ke sini ya.",
        dialogueSpeakerText = "出门记得带钥匙",
        dialogueSpeakerPinyin = "Chūmén jìde dài yàoshi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("二楼:èrlóu", "你:nǐ", "上来:shànglái", "吧:ba", "我在:Wǒzài"),
        correctAnswer = "我在,二楼,你,上来,吧",
        audioToSpeak = "我在二楼你上来吧。"
    ),
    Exercise(
        id = "u21_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "出门记得带钥匙",
        targetPinyin = "Chūmén jìde dài yàoshi",
        targetTranslation = "Keluar rumah ingat bawa kunci.",
        sentenceWithBlank = "____ 记得 带 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("出门:Chūmén", "钥匙:yàoshi", "记得:jìde", "带:dài"),
        correctAnswer = "出门,钥匙",
        audioToSpeak = "出门记得带钥匙。"
    ),
    Exercise(
        id = "u21_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我在二楼你上来吧",
        targetPinyin = "Wǒzài èrlóu nǐ shànglái ba",
        targetTranslation = "Saya di lantai dua, kamu naik ke sini ya.",
        sentenceWithBlank = "____ 二楼 你 上来 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我在:Wǒzài", "吧:ba", "二楼:èrlóu", "你:nǐ"),
        correctAnswer = "我在,吧",
        audioToSpeak = "我在二楼你上来吧。"
    ),
    Exercise(
        id = "u21_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出门",
        targetPinyin = "chūmén",
        targetTranslation = "keluar rumah",
        correctAnswer = "keluar rumah",
        audioToSpeak = "出门",
        pictureOptions = listOf(
            PictureOption("u21_s4_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u21_s4_p1_p1_1", "keluar rumah", "", R.drawable.art_fam_home, true),
            PictureOption("u21_s4_p1_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u21_s4_p1_p1_3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u21_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上来",
        targetPinyin = "shànglái",
        targetTranslation = "naik ke sini",
        correctAnswer = "naik ke sini",
        audioToSpeak = "上来",
        pictureOptions = listOf(
            PictureOption("u21_s4_p1_p2_1", "naik ke sini", "", R.drawable.art_pos_up, true),
            PictureOption("u21_s4_p1_p2_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u21_s4_p1_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u21_s4_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u21_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进",
        targetPinyin = "jìn",
        targetTranslation = "masuk",
        correctAnswer = "masuk",
        audioToSpeak = "进",
        pictureOptions = listOf(
            PictureOption("u21_s4_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u21_s4_p1_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u21_s4_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u21_s4_p1_q3_pc1_opt1", "masuk", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u21_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进来",
        targetPinyin = "jìnlái",
        targetTranslation = "masuk ke sini",
        correctAnswer = "masuk ke sini",
        audioToSpeak = "进来",
        pictureOptions = listOf(
            PictureOption("u21_s4_p1_q3_pc2_opt4", "masuk ke sini", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s4_p1_q3_pc2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u21_s4_p1_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u21_s4_p1_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u21_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u21_s4_p1_q3_1", "出门", "chūmén", "keluar rumah"),
            MatchPairItem("u21_s4_p1_q3_2", "上来", "shànglái", "naik ke sini"),
            MatchPairItem("u21_s4_p1_q3_3", "进", "jìn", "masuk"),
            MatchPairItem("u21_s4_p1_q3_4", "进来", "jìnlái", "masuk ke sini")
        )
    ),
    Exercise(
        id = "u21_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keluar rumah",
        sentenceWithBlank = "出门 (________)",
        targetHanzi = "出门",
        targetPinyin = "chūmén",
        correctAnswer = "chumen",
        keyboardKeys = listOf("c", "h", "u", "m", "e", "n", "a", "i", "o", "b", "d", "g"),
        audioToSpeak = "出门"
    ),
    Exercise(
        id = "u21_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik ke sini",
        sentenceWithBlank = "上来 (________)",
        targetHanzi = "上来",
        targetPinyin = "shànglái",
        correctAnswer = "shanglai",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "l", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "上来"
    ),
    Exercise(
        id = "u21_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 记得 带 钥匙",
        targetPinyin = "Chūmén jìde dài yàoshi",
        targetTranslation = "Keluar rumah ingat bawa kunci.",
        options = listOf(
            "Keluar rumah ingat bawa kunci.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Keluar rumah ingat bawa kunci.",
        audioToSpeak = "出门记得带钥匙。"
    ),
    Exercise(
        id = "u21_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我在 二楼 你 上来 吧",
        targetPinyin = "Wǒzài èrlóu nǐ shànglái ba",
        targetTranslation = "Saya di lantai dua, kamu naik ke sini ya.",
        options = listOf(
            "Saya di lantai dua, kamu naik ke sini ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya di lantai dua, kamu naik ke sini ya.",
        audioToSpeak = "我在二楼你上来吧。"
    ),
    Exercise(
        id = "u21_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "出门 记得 带 钥匙",
        targetPinyin = "Chūmén jìde dài yàoshi",
        targetTranslation = "Keluar rumah ingat bawa kunci.",
        sentenceWithBlank = "________ ingat bawa kunci.",
        options = listOf("masuk", "masuk ke sana", "masuk ke sini", "keluar rumah"),
        correctAnswer = "keluar rumah",
        audioToSpeak = "出门记得带钥匙。"
    ),
    Exercise(
        id = "u21_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keluar rumah ingat bawa kunci.",
        targetHanzi = "出门 记得 带 钥匙",
        targetPinyin = "Chūmén jìde dài yàoshi",
        wordChips = listOf("出门:Chūmén", "记得:jìde", "钥匙:yàoshi", "带:dài"),
        correctAnswer = "出门,记得,带,钥匙",
        illustrationRes = 0,
        audioToSpeak = "出门记得带钥匙。"
    ),
    Exercise(
        id = "u21_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya di lantai dua, kamu naik ke sini ya.",
        targetHanzi = "我在 二楼 你 上来 吧",
        targetPinyin = "Wǒzài èrlóu nǐ shànglái ba",
        wordChips = listOf("二楼:èrlóu", "你:nǐ", "上来:shànglái", "吧:ba", "我在:Wǒzài"),
        correctAnswer = "我在,二楼,你,上来,吧",
        audioToSpeak = "我在二楼你上来吧。"
    )
)

val bab21Stage4Part2Exercises = listOf(
    Exercise(
        id = "u21_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出门",
        targetPinyin = "chūmén",
        targetTranslation = "keluar rumah",
        correctAnswer = "keluar rumah",
        audioToSpeak = "出门",
        pictureOptions = listOf(
            PictureOption("u21_s4_p2_p1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u21_s4_p2_p1_1", "keluar rumah", "", R.drawable.art_fam_home, true),
            PictureOption("u21_s4_p2_p1_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u21_s4_p2_p1_2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u21_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上来",
        targetPinyin = "shànglái",
        targetTranslation = "naik ke sini",
        correctAnswer = "naik ke sini",
        audioToSpeak = "上来",
        pictureOptions = listOf(
            PictureOption("u21_s4_p2_p2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u21_s4_p2_p2_1", "naik ke sini", "", R.drawable.art_pos_up, true),
            PictureOption("u21_s4_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u21_s4_p2_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u21_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进",
        targetPinyin = "jìn",
        targetTranslation = "masuk",
        correctAnswer = "masuk",
        audioToSpeak = "进",
        pictureOptions = listOf(
            PictureOption("u21_s4_p2_q3_pc1_opt2", "masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s4_p2_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u21_s4_p2_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u21_s4_p2_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u21_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进来",
        targetPinyin = "jìnlái",
        targetTranslation = "masuk ke sini",
        correctAnswer = "masuk ke sini",
        audioToSpeak = "进来",
        pictureOptions = listOf(
            PictureOption("u21_s4_p2_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u21_s4_p2_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u21_s4_p2_q3_pc2_opt1", "masuk ke sini", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s4_p2_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u21_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u21_s4_p2_q3_1", "出门", "chūmén", "keluar rumah"),
            MatchPairItem("u21_s4_p2_q3_2", "上来", "shànglái", "naik ke sini"),
            MatchPairItem("u21_s4_p2_q3_3", "进", "jìn", "masuk"),
            MatchPairItem("u21_s4_p2_q3_4", "进来", "jìnlái", "masuk ke sini")
        )
    ),
    Exercise(
        id = "u21_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keluar rumah",
        sentenceWithBlank = "出门 (________)",
        targetHanzi = "出门",
        targetPinyin = "chūmén",
        correctAnswer = "chumen",
        keyboardKeys = listOf("c", "h", "u", "m", "e", "n", "a", "i", "o", "b", "d", "g"),
        audioToSpeak = "出门"
    ),
    Exercise(
        id = "u21_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik ke sini",
        sentenceWithBlank = "上来 (________)",
        targetHanzi = "上来",
        targetPinyin = "shànglái",
        correctAnswer = "shanglai",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "l", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "上来"
    ),
    Exercise(
        id = "u21_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 早上 我七 点半 准时 出门",
        targetPinyin = "Měitiān zǎoshang wǒqī diǎnbàn zhǔnshí chūmén",
        targetTranslation = "Setiap pagi saya keluar rumah tepat pukul setengah delapan.",
        options = listOf(
            "Setiap pagi saya keluar rumah tepat pukul setengah delapan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap pagi saya keluar rumah tepat pukul setengah delapan.",
        audioToSpeak = "每天早上我七点半准时出门。"
    ),
    Exercise(
        id = "u21_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "箱子 太重 了我 帮你 一起搬 上来",
        targetPinyin = "Xiāngzi tàizhòng lewǒ bāngnǐ yìqǐbān shànglái",
        targetTranslation = "Kopernya terlalu berat, saya bantu angkat naik ke sini.",
        options = listOf(
            "Kopernya terlalu berat, saya bantu angkat naik ke sini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kopernya terlalu berat, saya bantu angkat naik ke sini.",
        audioToSpeak = "箱子太重了我帮你一起搬上来。"
    ),
    Exercise(
        id = "u21_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每天 早上 我七 点半 准时 出门",
        targetPinyin = "Měitiān zǎoshang wǒqī diǎnbàn zhǔnshí chūmén",
        targetTranslation = "Setiap pagi saya keluar rumah tepat pukul setengah delapan.",
        sentenceWithBlank = "Setiap pagi saya ________ tepat pukul setengah delapan.",
        options = listOf("masuk", "keluar rumah", "masuk ke sini", "masuk ke sana"),
        correctAnswer = "keluar rumah",
        audioToSpeak = "每天早上我七点半准时出门。"
    ),
    Exercise(
        id = "u21_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap pagi saya keluar rumah tepat pukul setengah delapan.",
        targetHanzi = "每天 早上 我七 点半 准时 出门",
        targetPinyin = "Měitiān zǎoshang wǒqī diǎnbàn zhǔnshí chūmén",
        wordChips = listOf("每天:Měitiān", "出门:chūmén", "点半:diǎnbàn", "我七:wǒqī", "早上:zǎoshang", "准时:zhǔnshí"),
        correctAnswer = "每天,早上,我七,点半,准时,出门",
        illustrationRes = 0,
        audioToSpeak = "每天早上我七点半准时出门。"
    ),
    Exercise(
        id = "u21_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kopernya terlalu berat, saya bantu angkat naik ke sini.",
        targetHanzi = "箱子 太重 了我 帮你 一起搬 上来",
        targetPinyin = "Xiāngzi tàizhòng lewǒ bāngnǐ yìqǐbān shànglái",
        wordChips = listOf("太重:tàizhòng", "一起搬:yìqǐbān", "了我:lewǒ", "帮你:bāngnǐ", "上来:shànglái", "箱子:Xiāngzi"),
        correctAnswer = "箱子,太重,了我,帮你,一起搬,上来",
        audioToSpeak = "箱子太重了我帮你一起搬上来。"
    )
)
