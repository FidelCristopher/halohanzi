package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 269 - Stage 4: Topik Hangat, Titik Sulit & Kelemahan
 * Kosakata: 热点 (rèdiǎn), 难点 (nándiǎn), 弱点 (ruòdiǎn)
 */

val bab269Stage4Part1Exercises = listOf(
    Exercise(
        id = "u269_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "新能源汽车是今年车展的关注热点",
        targetPinyin = "Xīnnéngyuánqìchē shì jīnnián chēzhǎn de guānzhù rèdiǎn",
        targetTranslation = "Mobil energi baru menjadi topik hangat di pameran otomotif tahun ini.",
        dialogueSpeakerText = "老师重点讲解了这篇课文的语法难点",
        dialogueSpeakerPinyin = "Lǎoshī zhòngdiǎn jiǎngjiěle zhèpiān kèwén de yǔfǎ nándiǎn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("车展:chēzhǎn", "热点:rèdiǎn", "的:de", "新能源汽车:Xīnnéngyuánqìchē", "关注:guānzhù", "今年:jīnnián", "是:shì"),
        correctAnswer = "新能源汽车,是,今年,车展,的,关注,热点",
        audioToSpeak = "新能源汽车是今年车展的关注热点。"
    ),
    Exercise(
        id = "u269_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师重点讲解了这篇课文的语法难点",
        targetPinyin = "Lǎoshī zhòngdiǎn jiǎngjiěle zhèpiān kèwén de yǔfǎ nándiǎn",
        targetTranslation = "Guru menjelaskan secara khusus bagian tata bahasa yang sulit di teks ini.",
        dialogueSpeakerText = "新能源汽车是今年车展的关注热点",
        dialogueSpeakerPinyin = "Xīnnéngyuánqìchē shì jīnnián chēzhǎn de guānzhù rèdiǎn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("老师:Lǎoshī", "课文:kèwén", "难点:nándiǎn", "这篇:zhèpiān", "重点:zhòngdiǎn", "的:de", "语法:yǔfǎ", "讲解了:jiǎngjiěle"),
        correctAnswer = "老师,重点,讲解了,这篇,课文,的,语法,难点",
        audioToSpeak = "老师重点讲解了这篇课文的语法难点。"
    ),
    Exercise(
        id = "u269_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "新能源汽车是今年车展的关注热点",
        targetPinyin = "Xīnnéngyuánqìchē shì jīnnián chēzhǎn de guānzhù rèdiǎn",
        targetTranslation = "Mobil energi baru menjadi topik hangat di pameran otomotif tahun ini.",
        sentenceWithBlank = "____ 是 今年 车展 的 关注 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("新能源汽车:Xīnnéngyuánqìchē", "热点:rèdiǎn", "车展:chēzhǎn", "的:de"),
        correctAnswer = "新能源汽车,热点",
        audioToSpeak = "新能源汽车是今年车展的关注热点。"
    ),
    Exercise(
        id = "u269_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师重点讲解了这篇课文的语法难点",
        targetPinyin = "Lǎoshī zhòngdiǎn jiǎngjiěle zhèpiān kèwén de yǔfǎ nándiǎn",
        targetTranslation = "Guru menjelaskan secara khusus bagian tata bahasa yang sulit di teks ini.",
        sentenceWithBlank = "____ 重点 讲解了 这篇 课文 的 语法 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "难点:nándiǎn", "课文:kèwén", "这篇:zhèpiān"),
        correctAnswer = "老师,难点",
        audioToSpeak = "老师重点讲解了这篇课文的语法难点。"
    ),
    Exercise(
        id = "u269_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热点",
        targetPinyin = "rèdiǎn",
        targetTranslation = "topik hangat / hotspot",
        correctAnswer = "topik hangat / hotspot",
        audioToSpeak = "热点",
        pictureOptions = listOf(
            PictureOption("u269_s4_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u269_s4_p1_p1_1", "topik hangat / hotspot", "", R.drawable.art_rel_care, true),
            PictureOption("u269_s4_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u269_s4_p1_p1_2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u269_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难点",
        targetPinyin = "nándiǎn",
        targetTranslation = "bagian tersulit",
        correctAnswer = "bagian tersulit",
        audioToSpeak = "难点",
        pictureOptions = listOf(
            PictureOption("u269_s4_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u269_s4_p1_p2_1", "bagian tersulit", "", R.drawable.art_mod_wrong, true),
            PictureOption("u269_s4_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u269_s4_p1_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u269_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当今",
        targetPinyin = "dāngjīn",
        targetTranslation = "masa kini / zaman sekarang",
        correctAnswer = "masa kini / zaman sekarang",
        audioToSpeak = "当今",
        pictureOptions = listOf(
            PictureOption("u269_s4_p1_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u269_s4_p1_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u269_s4_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u269_s4_p1_q3_pc1_opt1", "masa kini / zaman sekarang", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u269_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常年",
        targetPinyin = "chángnián",
        targetTranslation = "sepanjang tahun",
        correctAnswer = "sepanjang tahun",
        audioToSpeak = "常年",
        pictureOptions = listOf(
            PictureOption("u269_s4_p1_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u269_s4_p1_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u269_s4_p1_q3_pc2_opt4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u269_s4_p1_q3_pc2_opt3", "sepanjang tahun", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u269_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u269_s4_p1_q3_1", "热点", "rèdiǎn", "topik hangat / hotspot"),
            MatchPairItem("u269_s4_p1_q3_2", "难点", "nándiǎn", "bagian tersulit"),
            MatchPairItem("u269_s4_p1_q3_3", "当今", "dāngjīn", "masa kini / zaman sekarang"),
            MatchPairItem("u269_s4_p1_q3_4", "常年", "chángnián", "sepanjang tahun")
        )
    ),
    Exercise(
        id = "u269_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "topik hangat / hotspot",
        sentenceWithBlank = "热点 (________)",
        targetHanzi = "热点",
        targetPinyin = "rèdiǎn",
        correctAnswer = "redian",
        keyboardKeys = listOf("r", "e", "d", "i", "a", "n", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "热点"
    ),
    Exercise(
        id = "u269_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagian tersulit",
        sentenceWithBlank = "难点 (________)",
        targetHanzi = "难点",
        targetPinyin = "nándiǎn",
        correctAnswer = "nandian",
        keyboardKeys = listOf("n", "a", "d", "i", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "难点"
    ),
    Exercise(
        id = "u269_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新能源汽车 是 今年 车展 的 关注 热点",
        targetPinyin = "Xīnnéngyuánqìchē shì jīnnián chēzhǎn de guānzhù rèdiǎn",
        targetTranslation = "Mobil energi baru menjadi topik hangat di pameran otomotif tahun ini.",
        options = listOf(
            "Mobil energi baru menjadi topik hangat di pameran otomotif tahun ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mobil energi baru menjadi topik hangat di pameran otomotif tahun ini.",
        audioToSpeak = "新能源汽车是今年车展的关注热点。"
    ),
    Exercise(
        id = "u269_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 重点 讲解了 这篇 课文 的 语法 难点",
        targetPinyin = "Lǎoshī zhòngdiǎn jiǎngjiěle zhèpiān kèwén de yǔfǎ nándiǎn",
        targetTranslation = "Guru menjelaskan secara khusus bagian tata bahasa yang sulit di teks ini.",
        options = listOf(
            "Guru menjelaskan secara khusus bagian tata bahasa yang sulit di teks ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Guru menjelaskan secara khusus bagian tata bahasa yang sulit di teks ini.",
        audioToSpeak = "老师重点讲解了这篇课文的语法难点。"
    ),
    Exercise(
        id = "u269_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "新能源汽车 是 今年 车展 的 关注 热点",
        targetPinyin = "Xīnnéngyuánqìchē shì jīnnián chēzhǎn de guānzhù rèdiǎn",
        targetTranslation = "Mobil energi baru menjadi topik hangat di pameran otomotif tahun ini.",
        sentenceWithBlank = "Mobil energi baru menjadi ________ di pameran otomotif tahun ini.",
        options = listOf("masa kini", "sepanjang tahun", "topik hangat", "berlanjut"),
        correctAnswer = "topik hangat",
        audioToSpeak = "新能源汽车是今年车展的关注热点。"
    ),
    Exercise(
        id = "u269_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mobil energi baru menjadi topik hangat di pameran otomotif tahun ini.",
        targetHanzi = "新能源汽车 是 今年 车展 的 关注 热点",
        targetPinyin = "Xīnnéngyuánqìchē shì jīnnián chēzhǎn de guānzhù rèdiǎn",
        wordChips = listOf("车展:chēzhǎn", "热点:rèdiǎn", "的:de", "新能源汽车:Xīnnéngyuánqìchē", "关注:guānzhù", "今年:jīnnián", "是:shì"),
        correctAnswer = "新能源汽车,是,今年,车展,的,关注,热点",
        illustrationRes = 0,
        audioToSpeak = "新能源汽车是今年车展的关注热点。"
    ),
    Exercise(
        id = "u269_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Guru menjelaskan secara khusus bagian tata bahasa yang sulit di teks ini.",
        targetHanzi = "老师 重点 讲解了 这篇 课文 的 语法 难点",
        targetPinyin = "Lǎoshī zhòngdiǎn jiǎngjiěle zhèpiān kèwén de yǔfǎ nándiǎn",
        wordChips = listOf("老师:Lǎoshī", "课文:kèwén", "难点:nándiǎn", "这篇:zhèpiān", "重点:zhòngdiǎn", "的:de", "语法:yǔfǎ", "讲解了:jiǎngjiěle"),
        correctAnswer = "老师,重点,讲解了,这篇,课文,的,语法,难点",
        audioToSpeak = "老师重点讲解了这篇课文的语法难点。"
    )
)

val bab269Stage4Part2Exercises = listOf(
    Exercise(
        id = "u269_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难点",
        targetPinyin = "nándiǎn",
        targetTranslation = "bagian tersulit",
        correctAnswer = "bagian tersulit",
        audioToSpeak = "难点",
        pictureOptions = listOf(
            PictureOption("u269_s4_p2_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u269_s4_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u269_s4_p2_p1_1", "bagian tersulit", "", R.drawable.art_mod_wrong, true),
            PictureOption("u269_s4_p2_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u269_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "弱点",
        targetPinyin = "ruòdiǎn",
        targetTranslation = "kelemahan",
        correctAnswer = "kelemahan",
        audioToSpeak = "弱点",
        pictureOptions = listOf(
            PictureOption("u269_s4_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u269_s4_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u269_s4_p2_p2_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u269_s4_p2_p2_1", "kelemahan", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u269_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当今",
        targetPinyin = "dāngjīn",
        targetTranslation = "masa kini / zaman sekarang",
        correctAnswer = "masa kini / zaman sekarang",
        audioToSpeak = "当今",
        pictureOptions = listOf(
            PictureOption("u269_s4_p2_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u269_s4_p2_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u269_s4_p2_q3_pc1_opt4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u269_s4_p2_q3_pc1_opt1", "masa kini / zaman sekarang", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u269_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常年",
        targetPinyin = "chángnián",
        targetTranslation = "sepanjang tahun",
        correctAnswer = "sepanjang tahun",
        audioToSpeak = "常年",
        pictureOptions = listOf(
            PictureOption("u269_s4_p2_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u269_s4_p2_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u269_s4_p2_q3_pc2_opt1", "sepanjang tahun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u269_s4_p2_q3_pc2_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u269_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u269_s4_p2_q3_1", "难点", "nándiǎn", "bagian tersulit"),
            MatchPairItem("u269_s4_p2_q3_2", "弱点", "ruòdiǎn", "kelemahan"),
            MatchPairItem("u269_s4_p2_q3_3", "当今", "dāngjīn", "masa kini / zaman sekarang"),
            MatchPairItem("u269_s4_p2_q3_4", "常年", "chángnián", "sepanjang tahun")
        )
    ),
    Exercise(
        id = "u269_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagian tersulit",
        sentenceWithBlank = "难点 (________)",
        targetHanzi = "难点",
        targetPinyin = "nándiǎn",
        correctAnswer = "nandian",
        keyboardKeys = listOf("n", "a", "d", "i", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "难点"
    ),
    Exercise(
        id = "u269_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelemahan",
        sentenceWithBlank = "弱点 (________)",
        targetHanzi = "弱点",
        targetPinyin = "ruòdiǎn",
        correctAnswer = "ruodian",
        keyboardKeys = listOf("r", "u", "o", "d", "i", "a", "n", "e", "b", "g", "h", "j"),
        audioToSpeak = "弱点"
    ),
    Exercise(
        id = "u269_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "了解 自己 的 弱点 才能 有针对性地 提升",
        targetPinyin = "Liǎojiě zìjǐ de ruòdiǎn cáinéng yǒuzhēnduìxìngde tíshēng",
        targetTranslation = "Mengenali kelemahan diri sendiri membuat kita bisa berkembang terarah.",
        options = listOf(
            "Mengenali kelemahan diri sendiri membuat kita bisa berkembang terarah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mengenali kelemahan diri sendiri membuat kita bisa berkembang terarah.",
        audioToSpeak = "了解自己的弱点才能有针对性地提升。"
    ),
    Exercise(
        id = "u269_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手机 开个 个人 热点 帮我 连一下 网 吧",
        targetPinyin = "Shǒujī kāigè gèrén rèdiǎn bāngwǒ liányíxià wǎng ba",
        targetTranslation = "Nyalakan hotspot ponselmu sebentar untuk bantu saya terhubung internet.",
        options = listOf(
            "Nyalakan hotspot ponselmu sebentar untuk bantu saya terhubung internet.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Nyalakan hotspot ponselmu sebentar untuk bantu saya terhubung internet.",
        audioToSpeak = "手机开个个人热点帮我连一下网吧。"
    ),
    Exercise(
        id = "u269_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "了解 自己 的 弱点 才能 有针对性地 提升",
        targetPinyin = "Liǎojiě zìjǐ de ruòdiǎn cáinéng yǒuzhēnduìxìngde tíshēng",
        targetTranslation = "Mengenali kelemahan diri sendiri membuat kita bisa berkembang terarah.",
        sentenceWithBlank = "Arti dari 「难点」 adalah ________.",
        options = listOf("masa kini", "berlanjut", "sepanjang tahun", "bagian tersulit"),
        correctAnswer = "bagian tersulit",
        audioToSpeak = "了解自己的弱点才能有针对性地提升。"
    ),
    Exercise(
        id = "u269_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengenali kelemahan diri sendiri membuat kita bisa berkembang terarah.",
        targetHanzi = "了解 自己 的 弱点 才能 有针对性地 提升",
        targetPinyin = "Liǎojiě zìjǐ de ruòdiǎn cáinéng yǒuzhēnduìxìngde tíshēng",
        wordChips = listOf("自己:zìjǐ", "有针对性地:yǒuzhēnduìxìngde", "才能:cáinéng", "弱点:ruòdiǎn", "提升:tíshēng", "的:de", "了解:Liǎojiě"),
        correctAnswer = "了解,自己,的,弱点,才能,有针对性地,提升",
        illustrationRes = 0,
        audioToSpeak = "了解自己的弱点才能有针对性地提升。"
    ),
    Exercise(
        id = "u269_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Nyalakan hotspot ponselmu sebentar untuk bantu saya terhubung internet.",
        targetHanzi = "手机 开个 个人 热点 帮我 连一下 网 吧",
        targetPinyin = "Shǒujī kāigè gèrén rèdiǎn bāngwǒ liányíxià wǎng ba",
        wordChips = listOf("网:wǎng", "连一下:liányíxià", "个人:gèrén", "帮我:bāngwǒ", "热点:rèdiǎn", "手机:Shǒujī", "吧:ba", "开个:kāigè"),
        correctAnswer = "手机,开个,个人,热点,帮我,连一下,网,吧",
        audioToSpeak = "手机开个个人热点帮我连一下网吧。"
    )
)
