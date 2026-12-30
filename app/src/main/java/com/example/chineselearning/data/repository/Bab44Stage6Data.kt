package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 44 - Stage 6: Pisang, Kambing & Ayam
 * Kosakata: 香蕉 (xiāngjiāo), 羊 (yáng), 鸡 (jī)
 */

val bab44Stage6Part1Exercises = listOf(
    Exercise(
        id = "u44_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每天吃根香蕉补充能量",
        targetPinyin = "Měitiān chīgēn xiāngjiāo bǔchōng néngliàng",
        targetTranslation = "Setiap hari makan sepotong pisang menambah energi.",
        dialogueSpeakerText = "草原上有成群的白羊",
        dialogueSpeakerPinyin = "Cǎoyuán shàngyǒu chéngqún debái yáng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("香蕉:xiāngjiāo", "补充:bǔchōng", "每天:Měitiān", "吃根:chīgēn", "能量:néngliàng"),
        correctAnswer = "每天,吃根,香蕉,补充,能量",
        audioToSpeak = "每天吃根香蕉补充能量。"
    ),
    Exercise(
        id = "u44_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "草原上有成群的白羊",
        targetPinyin = "Cǎoyuán shàngyǒu chéngqún debái yáng",
        targetTranslation = "Di padang rumput ada kawanan domba putih.",
        dialogueSpeakerText = "每天吃根香蕉补充能量",
        dialogueSpeakerPinyin = "Měitiān chīgēn xiāngjiāo bǔchōng néngliàng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的白:debái", "成群:chéngqún", "草原:Cǎoyuán", "上有:shàngyǒu", "羊:yáng"),
        correctAnswer = "草原,上有,成群,的白,羊",
        audioToSpeak = "草原上有成群的白羊。"
    ),
    Exercise(
        id = "u44_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每天吃根香蕉补充能量",
        targetPinyin = "Měitiān chīgēn xiāngjiāo bǔchōng néngliàng",
        targetTranslation = "Setiap hari makan sepotong pisang menambah energi.",
        sentenceWithBlank = "____ 吃根 香蕉 补充 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每天:Měitiān", "能量:néngliàng", "香蕉:xiāngjiāo", "补充:bǔchōng"),
        correctAnswer = "每天,能量",
        audioToSpeak = "每天吃根香蕉补充能量。"
    ),
    Exercise(
        id = "u44_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "草原上有成群的白羊",
        targetPinyin = "Cǎoyuán shàngyǒu chéngqún debái yáng",
        targetTranslation = "Di padang rumput ada kawanan domba putih.",
        sentenceWithBlank = "____ 上有 成群 的白 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("草原:Cǎoyuán", "羊:yáng", "的白:debái", "成群:chéngqún"),
        correctAnswer = "草原,羊",
        audioToSpeak = "草原上有成群的白羊。"
    ),
    Exercise(
        id = "u44_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "香蕉",
        targetPinyin = "xiāngjiāo",
        targetTranslation = "pisang",
        correctAnswer = "pisang",
        audioToSpeak = "香蕉",
        pictureOptions = listOf(
            PictureOption("u44_s6_p1_p1_1", "pisang", "", R.drawable.art_food_tomato, true),
            PictureOption("u44_s6_p1_p1_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u44_s6_p1_p1_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u44_s6_p1_p1_2", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u44_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "羊",
        targetPinyin = "yáng",
        targetTranslation = "kambing / domba",
        correctAnswer = "kambing / domba",
        audioToSpeak = "羊",
        pictureOptions = listOf(
            PictureOption("u44_s6_p1_p2_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u44_s6_p1_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u44_s6_p1_p2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u44_s6_p1_p2_1", "kambing / domba", "", R.drawable.art_nature_bird, true)
        )
    ),
    Exercise(
        id = "u44_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行",
        targetPinyin = "yínháng",
        targetTranslation = "bank",
        correctAnswer = "bank",
        audioToSpeak = "银行",
        pictureOptions = listOf(
            PictureOption("u44_s6_p1_q3_pc1_opt2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u44_s6_p1_q3_pc1_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u44_s6_p1_q3_pc1_opt3", "bank", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s6_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u44_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行卡",
        targetPinyin = "yínhángkǎ",
        targetTranslation = "kartu bank / debit",
        correctAnswer = "kartu bank / debit",
        audioToSpeak = "银行卡",
        pictureOptions = listOf(
            PictureOption("u44_s6_p1_q3_pc2_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u44_s6_p1_q3_pc2_opt3", "kartu bank / debit", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s6_p1_q3_pc2_opt1", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u44_s6_p1_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u44_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s6_p1_q3_1", "香蕉", "xiāngjiāo", "pisang"),
            MatchPairItem("u44_s6_p1_q3_2", "羊", "yáng", "kambing / domba"),
            MatchPairItem("u44_s6_p1_q3_3", "银行", "yínháng", "bank"),
            MatchPairItem("u44_s6_p1_q3_4", "银行卡", "yínhángkǎ", "kartu bank / debit")
        )
    ),
    Exercise(
        id = "u44_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pisang",
        sentenceWithBlank = "香蕉 (________)",
        targetHanzi = "香蕉",
        targetPinyin = "xiāngjiāo",
        correctAnswer = "xiangjiao",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "j", "o", "e", "u", "b", "d", "h"),
        audioToSpeak = "香蕉"
    ),
    Exercise(
        id = "u44_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kambing / domba",
        sentenceWithBlank = "羊 (________)",
        targetHanzi = "羊",
        targetPinyin = "yáng",
        correctAnswer = "yang",
        keyboardKeys = listOf("y", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "羊"
    ),
    Exercise(
        id = "u44_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 吃根 香蕉 补充 能量",
        targetPinyin = "Měitiān chīgēn xiāngjiāo bǔchōng néngliàng",
        targetTranslation = "Setiap hari makan sepotong pisang menambah energi.",
        options = listOf(
            "Setiap hari makan sepotong pisang menambah energi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap hari makan sepotong pisang menambah energi.",
        audioToSpeak = "每天吃根香蕉补充能量。"
    ),
    Exercise(
        id = "u44_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "草原 上有 成群 的白 羊",
        targetPinyin = "Cǎoyuán shàngyǒu chéngqún debái yáng",
        targetTranslation = "Di padang rumput ada kawanan domba putih.",
        options = listOf(
            "Di padang rumput ada kawanan domba putih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di padang rumput ada kawanan domba putih.",
        audioToSpeak = "草原上有成群的白羊。"
    ),
    Exercise(
        id = "u44_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每天 吃根 香蕉 补充 能量",
        targetPinyin = "Měitiān chīgēn xiāngjiāo bǔchōng néngliàng",
        targetTranslation = "Setiap hari makan sepotong pisang menambah energi.",
        sentenceWithBlank = "Setiap hari makan sepotong ________ menambah energi.",
        options = listOf("bank", "kartu kredit", "pisang", "kartu bank"),
        correctAnswer = "pisang",
        audioToSpeak = "每天吃根香蕉补充能量。"
    ),
    Exercise(
        id = "u44_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap hari makan sepotong pisang menambah energi.",
        targetHanzi = "每天 吃根 香蕉 补充 能量",
        targetPinyin = "Měitiān chīgēn xiāngjiāo bǔchōng néngliàng",
        wordChips = listOf("香蕉:xiāngjiāo", "补充:bǔchōng", "每天:Měitiān", "吃根:chīgēn", "能量:néngliàng"),
        correctAnswer = "每天,吃根,香蕉,补充,能量",
        illustrationRes = 0,
        audioToSpeak = "每天吃根香蕉补充能量。"
    ),
    Exercise(
        id = "u44_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di padang rumput ada kawanan domba putih.",
        targetHanzi = "草原 上有 成群 的白 羊",
        targetPinyin = "Cǎoyuán shàngyǒu chéngqún debái yáng",
        wordChips = listOf("的白:debái", "成群:chéngqún", "草原:Cǎoyuán", "上有:shàngyǒu", "羊:yáng"),
        correctAnswer = "草原,上有,成群,的白,羊",
        audioToSpeak = "草原上有成群的白羊。"
    )
)

val bab44Stage6Part2Exercises = listOf(
    Exercise(
        id = "u44_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "羊",
        targetPinyin = "yáng",
        targetTranslation = "kambing / domba",
        correctAnswer = "kambing / domba",
        audioToSpeak = "羊",
        pictureOptions = listOf(
            PictureOption("u44_s6_p2_p1_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u44_s6_p2_p1_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u44_s6_p2_p1_1", "kambing / domba", "", R.drawable.art_nature_bird, true),
            PictureOption("u44_s6_p2_p1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u44_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鸡",
        targetPinyin = "jī",
        targetTranslation = "ayam",
        correctAnswer = "ayam",
        audioToSpeak = "鸡",
        pictureOptions = listOf(
            PictureOption("u44_s6_p2_p2_1", "ayam", "", R.drawable.art_nature_bird, true),
            PictureOption("u44_s6_p2_p2_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u44_s6_p2_p2_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u44_s6_p2_p2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u44_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行",
        targetPinyin = "yínháng",
        targetTranslation = "bank",
        correctAnswer = "bank",
        audioToSpeak = "银行",
        pictureOptions = listOf(
            PictureOption("u44_s6_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u44_s6_p2_q3_pc1_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u44_s6_p2_q3_pc1_opt2", "bank", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s6_p2_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u44_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行卡",
        targetPinyin = "yínhángkǎ",
        targetTranslation = "kartu bank / debit",
        correctAnswer = "kartu bank / debit",
        audioToSpeak = "银行卡",
        pictureOptions = listOf(
            PictureOption("u44_s6_p2_q3_pc2_opt4", "kartu bank / debit", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s6_p2_q3_pc2_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u44_s6_p2_q3_pc2_opt1", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u44_s6_p2_q3_pc2_opt3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u44_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s6_p2_q3_1", "羊", "yáng", "kambing / domba"),
            MatchPairItem("u44_s6_p2_q3_2", "鸡", "jī", "ayam"),
            MatchPairItem("u44_s6_p2_q3_3", "银行", "yínháng", "bank"),
            MatchPairItem("u44_s6_p2_q3_4", "银行卡", "yínhángkǎ", "kartu bank / debit")
        )
    ),
    Exercise(
        id = "u44_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kambing / domba",
        sentenceWithBlank = "羊 (________)",
        targetHanzi = "羊",
        targetPinyin = "yáng",
        correctAnswer = "yang",
        keyboardKeys = listOf("y", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "羊"
    ),
    Exercise(
        id = "u44_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ayam",
        sentenceWithBlank = "鸡 (________)",
        targetHanzi = "鸡",
        targetPinyin = "jī",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "鸡"
    ),
    Exercise(
        id = "u44_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈炖了 一锅 热腾腾 的鸡汤 屋里满是 香味",
        targetPinyin = "Māmadùnle yìguō rètēngtēng dejītāng wūlǐmǎnshì xiāngwèi",
        targetTranslation = "Ibu merebus sepanci sup ayam hangat, seisi rumah penuh aroma sedap.",
        options = listOf(
            "Ibu merebus sepanci sup ayam hangat, seisi rumah penuh aroma sedap.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ibu merebus sepanci sup ayam hangat, seisi rumah penuh aroma sedap.",
        audioToSpeak = "妈妈炖了一锅热腾腾的鸡汤屋里满是香味。"
    ),
    Exercise(
        id = "u44_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "运动后吃 一根香蕉 再喝点 温水能 快速恢复 体力",
        targetPinyin = "Yùndònghòuchī yìgēnxiāngjiāo zàihēdiǎn wēnshuǐnéng kuàisùhuīfù tǐlì",
        targetTranslation = "Setelah olahraga makan pisang dan minum air hangat cepat memulihkan tenaga.",
        options = listOf(
            "Setelah olahraga makan pisang dan minum air hangat cepat memulihkan tenaga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah olahraga makan pisang dan minum air hangat cepat memulihkan tenaga.",
        audioToSpeak = "运动后吃一根香蕉再喝点温水能快速恢复体力。"
    ),
    Exercise(
        id = "u44_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妈妈炖了 一锅 热腾腾 的鸡汤 屋里满是 香味",
        targetPinyin = "Māmadùnle yìguō rètēngtēng dejītāng wūlǐmǎnshì xiāngwèi",
        targetTranslation = "Ibu merebus sepanci sup ayam hangat, seisi rumah penuh aroma sedap.",
        sentenceWithBlank = "Arti dari 「羊」 adalah ________.",
        options = listOf("kambing", "bank", "kartu kredit", "kartu bank"),
        correctAnswer = "kambing",
        audioToSpeak = "妈妈炖了一锅热腾腾的鸡汤屋里满是香味。"
    ),
    Exercise(
        id = "u44_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu merebus sepanci sup ayam hangat, seisi rumah penuh aroma sedap.",
        targetHanzi = "妈妈炖了 一锅 热腾腾 的鸡汤 屋里满是 香味",
        targetPinyin = "Māmadùnle yìguō rètēngtēng dejītāng wūlǐmǎnshì xiāngwèi",
        wordChips = listOf("热腾腾:rètēngtēng", "屋里满是:wūlǐmǎnshì", "的鸡汤:dejītāng", "妈妈炖了:Māmadùnle", "香味:xiāngwèi", "一锅:yìguō"),
        correctAnswer = "妈妈炖了,一锅,热腾腾,的鸡汤,屋里满是,香味",
        illustrationRes = 0,
        audioToSpeak = "妈妈炖了一锅热腾腾的鸡汤屋里满是香味。"
    ),
    Exercise(
        id = "u44_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah olahraga makan pisang dan minum air hangat cepat memulihkan tenaga.",
        targetHanzi = "运动后吃 一根香蕉 再喝点 温水能 快速恢复 体力",
        targetPinyin = "Yùndònghòuchī yìgēnxiāngjiāo zàihēdiǎn wēnshuǐnéng kuàisùhuīfù tǐlì",
        wordChips = listOf("运动后吃:Yùndònghòuchī", "体力:tǐlì", "快速恢复:kuàisùhuīfù", "再喝点:zàihēdiǎn", "一根香蕉:yìgēnxiāngjiāo", "温水能:wēnshuǐnéng"),
        correctAnswer = "运动后吃,一根香蕉,再喝点,温水能,快速恢复,体力",
        audioToSpeak = "运动后吃一根香蕉再喝点温水能快速恢复体力。"
    )
)
