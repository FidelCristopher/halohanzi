package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 55 - Stage 2: Sambil, Sama Persis & Total
 * Kosakata: 一边 (yìbiān), 一样 (yíyàng), 一共 (yígòng)
 */

val bab55Stage2Part1Exercises = listOf(
    Exercise(
        id = "u55_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家一边喝茶一边聊天",
        targetPinyin = "Dàjiā yìbiān hēchá yìbiān liáotiān",
        targetTranslation = "Semua orang minum teh sambil mengobrol.",
        dialogueSpeakerText = "这些水果一共多少钱",
        dialogueSpeakerPinyin = "Zhèxiē shuǐguǒ yígòng duōshao qián",
        dialogueBlankIsFirst = true,
        wordChips = listOf("聊天:liáotiān", "喝茶:hēchá", "一边:yìbiān", "一边:yìbiān", "大家:Dàjiā"),
        correctAnswer = "大家,一边,喝茶,一边,聊天",
        audioToSpeak = "大家一边喝茶一边聊天。"
    ),
    Exercise(
        id = "u55_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这些水果一共多少钱",
        targetPinyin = "Zhèxiē shuǐguǒ yígòng duōshao qián",
        targetTranslation = "Semua buah ini totalnya berapa rupiah?",
        dialogueSpeakerText = "大家一边喝茶一边聊天",
        dialogueSpeakerPinyin = "Dàjiā yìbiān hēchá yìbiān liáotiān",
        dialogueBlankIsFirst = false,
        wordChips = listOf("钱:qián", "这些:Zhèxiē", "水果:shuǐguǒ", "一共:yígòng", "多少:duōshao"),
        correctAnswer = "这些,水果,一共,多少,钱",
        audioToSpeak = "这些水果一共多少钱。"
    ),
    Exercise(
        id = "u55_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家一边喝茶一边聊天",
        targetPinyin = "Dàjiā yìbiān hēchá yìbiān liáotiān",
        targetTranslation = "Semua orang minum teh sambil mengobrol.",
        sentenceWithBlank = "____ 一边 喝茶 一边 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "聊天:liáotiān", "喝茶:hēchá", "一边:yìbiān"),
        correctAnswer = "大家,聊天",
        audioToSpeak = "大家一边喝茶一边聊天。"
    ),
    Exercise(
        id = "u55_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这些水果一共多少钱",
        targetPinyin = "Zhèxiē shuǐguǒ yígòng duōshao qián",
        targetTranslation = "Semua buah ini totalnya berapa rupiah?",
        sentenceWithBlank = "____ 水果 一共 多少 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这些:Zhèxiē", "钱:qián", "水果:shuǐguǒ", "一共:yígòng"),
        correctAnswer = "这些,钱",
        audioToSpeak = "这些水果一共多少钱。"
    ),
    Exercise(
        id = "u55_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一边",
        targetPinyin = "yìbiān",
        targetTranslation = "sambil",
        correctAnswer = "sambil",
        audioToSpeak = "一边",
        pictureOptions = listOf(
            PictureOption("u55_s2_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u55_s2_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u55_s2_p1_p1_1", "sambil", "", R.drawable.art_num_digits, true),
            PictureOption("u55_s2_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u55_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一样",
        targetPinyin = "yíyàng",
        targetTranslation = "sama persis",
        correctAnswer = "sama persis",
        audioToSpeak = "一样",
        pictureOptions = listOf(
            PictureOption("u55_s2_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u55_s2_p1_p2_1", "sama persis", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u55_s2_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u55_s2_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u55_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主要",
        targetPinyin = "zhǔyào",
        targetTranslation = "utama / pokok",
        correctAnswer = "utama / pokok",
        audioToSpeak = "主要",
        pictureOptions = listOf(
            PictureOption("u55_s2_p1_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u55_s2_p1_q3_pc1_opt3", "utama / pokok", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u55_s2_p1_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u55_s2_p1_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u55_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一般",
        targetPinyin = "yìbān",
        targetTranslation = "umumnya / biasanya",
        correctAnswer = "umumnya / biasanya",
        audioToSpeak = "一般",
        pictureOptions = listOf(
            PictureOption("u55_s2_p1_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u55_s2_p1_q3_pc2_opt4", "umumnya / biasanya", "", R.drawable.art_num_digits, true),
            PictureOption("u55_s2_p1_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u55_s2_p1_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u55_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s2_p1_q3_1", "一边", "yìbiān", "sambil"),
            MatchPairItem("u55_s2_p1_q3_2", "一样", "yíyàng", "sama persis"),
            MatchPairItem("u55_s2_p1_q3_3", "主要", "zhǔyào", "utama / pokok"),
            MatchPairItem("u55_s2_p1_q3_4", "一般", "yìbān", "umumnya / biasanya")
        )
    ),
    Exercise(
        id = "u55_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sambil",
        sentenceWithBlank = "一边 (________)",
        targetHanzi = "一边",
        targetPinyin = "yìbiān",
        correctAnswer = "yibian",
        keyboardKeys = listOf("y", "i", "b", "a", "n", "e", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "一边"
    ),
    Exercise(
        id = "u55_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sama persis",
        sentenceWithBlank = "一样 (________)",
        targetHanzi = "一样",
        targetPinyin = "yíyàng",
        correctAnswer = "yiyang",
        keyboardKeys = listOf("y", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "一样"
    ),
    Exercise(
        id = "u55_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 一边 喝茶 一边 聊天",
        targetPinyin = "Dàjiā yìbiān hēchá yìbiān liáotiān",
        targetTranslation = "Semua orang minum teh sambil mengobrol.",
        options = listOf(
            "Semua orang minum teh sambil mengobrol.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semua orang minum teh sambil mengobrol.",
        audioToSpeak = "大家一边喝茶一边聊天。"
    ),
    Exercise(
        id = "u55_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这些 水果 一共 多少 钱",
        targetPinyin = "Zhèxiē shuǐguǒ yígòng duōshao qián",
        targetTranslation = "Semua buah ini totalnya berapa rupiah?",
        options = listOf(
            "Semua buah ini totalnya berapa rupiah?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semua buah ini totalnya berapa rupiah?",
        audioToSpeak = "这些水果一共多少钱。"
    ),
    Exercise(
        id = "u55_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大家 一边 喝茶 一边 聊天",
        targetPinyin = "Dàjiā yìbiān hēchá yìbiān liáotiān",
        targetTranslation = "Semua orang minum teh sambil mengobrol.",
        sentenceWithBlank = "Semua orang minum teh ________ mengobrol.",
        options = listOf("umumnya", "sambil", "terus-menerus", "utama"),
        correctAnswer = "sambil",
        audioToSpeak = "大家一边喝茶一边聊天。"
    ),
    Exercise(
        id = "u55_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang minum teh sambil mengobrol.",
        targetHanzi = "大家 一边 喝茶 一边 聊天",
        targetPinyin = "Dàjiā yìbiān hēchá yìbiān liáotiān",
        wordChips = listOf("聊天:liáotiān", "喝茶:hēchá", "一边:yìbiān", "一边:yìbiān", "大家:Dàjiā"),
        correctAnswer = "大家,一边,喝茶,一边,聊天",
        illustrationRes = 0,
        audioToSpeak = "大家一边喝茶一边聊天。"
    ),
    Exercise(
        id = "u55_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Semua buah ini totalnya berapa rupiah?",
        targetHanzi = "这些 水果 一共 多少 钱",
        targetPinyin = "Zhèxiē shuǐguǒ yígòng duōshao qián",
        wordChips = listOf("钱:qián", "这些:Zhèxiē", "水果:shuǐguǒ", "一共:yígòng", "多少:duōshao"),
        correctAnswer = "这些,水果,一共,多少,钱",
        audioToSpeak = "这些水果一共多少钱。"
    )
)

val bab55Stage2Part2Exercises = listOf(
    Exercise(
        id = "u55_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一样",
        targetPinyin = "yíyàng",
        targetTranslation = "sama persis",
        correctAnswer = "sama persis",
        audioToSpeak = "一样",
        pictureOptions = listOf(
            PictureOption("u55_s2_p2_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u55_s2_p2_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u55_s2_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u55_s2_p2_p1_1", "sama persis", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u55_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一共",
        targetPinyin = "yígòng",
        targetTranslation = "total keseluruhan",
        correctAnswer = "total keseluruhan",
        audioToSpeak = "一共",
        pictureOptions = listOf(
            PictureOption("u55_s2_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u55_s2_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u55_s2_p2_p2_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u55_s2_p2_p2_1", "total keseluruhan", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u55_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主要",
        targetPinyin = "zhǔyào",
        targetTranslation = "utama / pokok",
        correctAnswer = "utama / pokok",
        audioToSpeak = "主要",
        pictureOptions = listOf(
            PictureOption("u55_s2_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u55_s2_p2_q3_pc1_opt4", "utama / pokok", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u55_s2_p2_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u55_s2_p2_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u55_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一般",
        targetPinyin = "yìbān",
        targetTranslation = "umumnya / biasanya",
        correctAnswer = "umumnya / biasanya",
        audioToSpeak = "一般",
        pictureOptions = listOf(
            PictureOption("u55_s2_p2_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u55_s2_p2_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u55_s2_p2_q3_pc2_opt4", "umumnya / biasanya", "", R.drawable.art_num_digits, true),
            PictureOption("u55_s2_p2_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u55_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s2_p2_q3_1", "一样", "yíyàng", "sama persis"),
            MatchPairItem("u55_s2_p2_q3_2", "一共", "yígòng", "total keseluruhan"),
            MatchPairItem("u55_s2_p2_q3_3", "主要", "zhǔyào", "utama / pokok"),
            MatchPairItem("u55_s2_p2_q3_4", "一般", "yìbān", "umumnya / biasanya")
        )
    ),
    Exercise(
        id = "u55_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sama persis",
        sentenceWithBlank = "一样 (________)",
        targetHanzi = "一样",
        targetPinyin = "yíyàng",
        correctAnswer = "yiyang",
        keyboardKeys = listOf("y", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "一样"
    ),
    Exercise(
        id = "u55_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "total keseluruhan",
        sentenceWithBlank = "一共 (________)",
        targetHanzi = "一共",
        targetPinyin = "yígòng",
        correctAnswer = "yigong",
        keyboardKeys = listOf("y", "i", "g", "o", "n", "a", "e", "u", "b", "d", "h", "j"),
        audioToSpeak = "一共"
    ),
    Exercise(
        id = "u55_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这两条 路线距离 差不多 花费的 时间几乎 一样",
        targetPinyin = "Zhèliǎngtiáo lùxiànjùlí chàbuduō huāfèide shíjiānjīhū yíyàng",
        targetTranslation = "Kedua rute ini jaraknya hampir sama, waktu tempuhnya nyaris sama persis.",
        options = listOf(
            "Kedua rute ini jaraknya hampir sama, waktu tempuhnya nyaris sama persis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kedua rute ini jaraknya hampir sama, waktu tempuhnya nyaris sama persis.",
        audioToSpeak = "这两条路线距离差不多花费的时间几乎一样。"
    ),
    Exercise(
        id = "u55_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们部门 一共有 十二位 同事大家 配合得 特别默契",
        targetPinyin = "Wǒmenbùmén yígòngyǒu shíèrwèi tóngshìdàjiā pèihéde tèbiémòqì",
        targetTranslation = "Divisi kami totalnya ada dua belas rekan kerja, semuanya bekerja sama sangat kompak.",
        options = listOf(
            "Divisi kami totalnya ada dua belas rekan kerja, semuanya bekerja sama sangat kompak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Divisi kami totalnya ada dua belas rekan kerja, semuanya bekerja sama sangat kompak.",
        audioToSpeak = "我们部门一共有十二位同事大家配合得特别默契。"
    ),
    Exercise(
        id = "u55_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这两条 路线距离 差不多 花费的 时间几乎 一样",
        targetPinyin = "Zhèliǎngtiáo lùxiànjùlí chàbuduō huāfèide shíjiānjīhū yíyàng",
        targetTranslation = "Kedua rute ini jaraknya hampir sama, waktu tempuhnya nyaris sama persis.",
        sentenceWithBlank = "Kedua rute ini jaraknya hampir sama, waktu tempuhnya nyaris ________.",
        options = listOf("utama", "terus-menerus", "umumnya", "sama persis"),
        correctAnswer = "sama persis",
        audioToSpeak = "这两条路线距离差不多花费的时间几乎一样。"
    ),
    Exercise(
        id = "u55_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kedua rute ini jaraknya hampir sama, waktu tempuhnya nyaris sama persis.",
        targetHanzi = "这两条 路线距离 差不多 花费的 时间几乎 一样",
        targetPinyin = "Zhèliǎngtiáo lùxiànjùlí chàbuduō huāfèide shíjiānjīhū yíyàng",
        wordChips = listOf("花费的:huāfèide", "差不多:chàbuduō", "一样:yíyàng", "时间几乎:shíjiānjīhū", "路线距离:lùxiànjùlí", "这两条:Zhèliǎngtiáo"),
        correctAnswer = "这两条,路线距离,差不多,花费的,时间几乎,一样",
        illustrationRes = 0,
        audioToSpeak = "这两条路线距离差不多花费的时间几乎一样。"
    ),
    Exercise(
        id = "u55_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Divisi kami totalnya ada dua belas rekan kerja, semuanya bekerja sama sangat kompak.",
        targetHanzi = "我们部门 一共有 十二位 同事大家 配合得 特别默契",
        targetPinyin = "Wǒmenbùmén yígòngyǒu shíèrwèi tóngshìdàjiā pèihéde tèbiémòqì",
        wordChips = listOf("我们部门:Wǒmenbùmén", "配合得:pèihéde", "特别默契:tèbiémòqì", "十二位:shíèrwèi", "同事大家:tóngshìdàjiā", "一共有:yígòngyǒu"),
        correctAnswer = "我们部门,一共有,十二位,同事大家,配合得,特别默契",
        audioToSpeak = "我们部门一共有十二位同事大家配合得特别默契。"
    )
)
