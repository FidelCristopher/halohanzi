package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 269 - Stage 4: Topik Hangat, Titik Sulit & Kelemahan
 * Kosakata: 热点 (rèdiǎn), 难点 (nándiǎn), 弱点 (ruòdiǎn)
 */

val bab269Stage4Part1Exercises = listOf(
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
            PictureOption("u269_s4_p1_p1_1", "topik hangat / hotspot", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u269_s4_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u269_s4_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u269_s4_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u269_s4_p1_p2_1", "bagian tersulit", "", R.drawable.art_work_clipboard, true),
            PictureOption("u269_s4_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u269_s4_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u269_s4_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Mobil energi baru menjadi topik hangat di pameran otomotif tahun ini. (arti 热点 = ________)",
        options = listOf("topik hangat", "masa kini", "sepanjang tahun", "berlanjut"),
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
        wordChips = listOf("新能源汽车:Xīnnéngyuánqìchē", "是:shì", "今年:jīnnián", "车展:chēzhǎn", "的:de", "关注:guānzhù", "热点:rèdiǎn"),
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
        wordChips = listOf("老师:Lǎoshī", "重点:zhòngdiǎn", "讲解了:jiǎngjiěle", "这篇:zhèpiān", "课文:kèwén", "的:de", "语法:yǔfǎ", "难点:nándiǎn"),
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
            PictureOption("u269_s4_p2_p1_1", "bagian tersulit", "", R.drawable.art_edu_study, true),
            PictureOption("u269_s4_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u269_s4_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u269_s4_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u269_s4_p2_p2_1", "kelemahan", "", R.drawable.art_tour_travel, true),
            PictureOption("u269_s4_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u269_s4_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u269_s4_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Mengenali kelemahan diri sendiri membuat kita bisa berkembang terarah. (arti 难点 = ________)",
        options = listOf("bagian tersulit", "masa kini", "sepanjang tahun", "berlanjut"),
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
        wordChips = listOf("了解:Liǎojiě", "自己:zìjǐ", "的:de", "弱点:ruòdiǎn", "才能:cáinéng", "有针对性地:yǒuzhēnduìxìngde", "提升:tíshēng"),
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
        wordChips = listOf("手机:Shǒujī", "开个:kāigè", "个人:gèrén", "热点:rèdiǎn", "帮我:bāngwǒ", "连一下:liányíxià", "网:wǎng", "吧:ba"),
        correctAnswer = "手机,开个,个人,热点,帮我,连一下,网,吧",
        audioToSpeak = "手机开个个人热点帮我连一下网吧。"
    )
)
