package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab36Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (地方 -> tempat)
    Exercise(
        id = "u36_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地方",
        targetPinyin = "dìfang",
        targetTranslation = "tempat",
        correctAnswer = "tempat",
        audioToSpeak = "地方",
        pictureOptions = listOf(
            PictureOption("u36_s3_p1_opt1", "tempat", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s3_p1_opt2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u36_s3_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u36_s3_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Tiongkok adalah tempat yang indah.)
    Exercise(
        id = "u36_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tiongkok adalah sebuah tempat yang indah.",
        targetHanzi = "中国 是 一 个 美丽 的 地方 。",
        targetPinyin = "Zhōngguó shì yí gè měilì de dìfang .",
        wordChips = listOf("中国:Zhōngguó", "是:shì", "一:yí", "个:gè", "美丽:měilì", "的:de", "地方:dìfang", "。:."),
        correctAnswer = "中国,是,一,个,美丽,的,地方,。",
        audioToSpeak = "中国是一个历史悠久又美丽的地方。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tempat & Titik Lokasi)
    Exercise(
        id = "u36_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s3_p1_m1", "地方", "dìfang", "tempat / lokasi"),
            MatchPairItem("u36_s3_p1_m2", "地点", "dìdiǎn", "titik lokasi"),
            MatchPairItem("u36_s3_p1_m3", "中国", "Zhōngguó", "Tiongkok"),
            MatchPairItem("u36_s3_p1_m4", "开会", "kāihuì", "rapat")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (tempat -> dìfang)
    Exercise(
        id = "u36_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tempat",
        sentenceWithBlank = "地方 (________)",
        targetHanzi = "地方",
        targetPinyin = "dìfang",
        correctAnswer = "difang",
        keyboardKeys = listOf("d", "i", "f", "a", "n", "g", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "地方"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u36_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Titik lokasi rapat besok ada di ruang rapat.",
        targetHanzi = "明天 开会 的 地点 在 会议室 。",
        targetPinyin = "Míngtiān kāihuì de dìdiǎn zài huìyìshì .",
        wordChips = listOf("明天:míngtiān", "开会:kāihuì", "的:de", "地点:dìdiǎn", "在:zài", "会议室:huìyìshì", "。:."),
        correctAnswer = "明天,开会,的,地点,在,会议室,。",
        illustrationRes = 0,
        audioToSpeak = "明天上午开会的地点设在三楼会议室。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u36_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 地方 非常 安静 和 干净 。",
        targetPinyin = "Zhè gè dìfang fēicháng ānjìng hé gānjìng .",
        targetTranslation = "Tempat ini sangat tenang dan bersih.",
        correctAnswer = "Zhè gè dìfang fēicháng ānjìng hé gānjìng .\n这 个 地方 非常 安静 和 干净 。",
        options = listOf(
            "Zhè gè dìfang fēicháng ānjìng hé gānjìng .\n这 个 地方 非常 安静 和 干净 。",
            "Nà gè chéngshì fēicháng fánhuá hé xiàndài .\n那 个 城市 非常 繁华 和 现代 。",
            "Zhè jiā jiǔdiàn fēicháng háohuá hé shūshì .\n这 家 酒店 非常 豪华 和 舒适 。"
        ),
        audioToSpeak = "这个地方非常安静和干净。"
    ),

    // 7. Soal 7: Pilihan Gambar (地点 -> titik lokasi)
    Exercise(
        id = "u36_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地点",
        targetPinyin = "dìdiǎn",
        targetTranslation = "titik lokasi",
        correctAnswer = "titik lokasi",
        audioToSpeak = "地点",
        pictureOptions = listOf(
            PictureOption("u36_s3_p1_opt7_1", "titik lokasi", "", R.drawable.ic_work_office_building, true),
            PictureOption("u36_s3_p1_opt7_2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u36_s3_p1_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u36_s3_p1_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (lokasi -> dìdiǎn)
    Exercise(
        id = "u36_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "titik lokasi",
        sentenceWithBlank = "地点 (________)",
        targetHanzi = "地点",
        targetPinyin = "dìdiǎn",
        correctAnswer = "didian",
        keyboardKeys = listOf("d", "i", "a", "n", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "地点"
    ),

    // 9. Soal 9: Susun Kalimat (Titik berangkat di depan gerbang sekolah.)
    Exercise(
        id = "u36_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Titik lokasi berangkat ditetapkan di depan gerbang sekolah.",
        targetHanzi = "出发 的 地点 设 在 学校 门口 。",
        targetPinyin = "Chūfā de dìdiǎn shè zài xuéxiào ménkǒu .",
        wordChips = listOf("出发:chūfā", "的:de", "地点:dìdiǎn", "设:shè", "在:zài", "学校:xuéxiào", "门口:ménkǒu", "。:."),
        correctAnswer = "出发,的,地点,设,在,学校,门口,。",
        audioToSpeak = "出发的地点设在学校门口。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tempat & Lokasi)
    Exercise(
        id = "u36_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s3_p1_m10_1", "地方", "dìfang", "tempat"),
            MatchPairItem("u36_s3_p1_m10_2", "地点", "dìdiǎn", "titik lokasi"),
            MatchPairItem("u36_s3_p1_m3", "会议室", "huìyìshì", "ruang rapat"),
            MatchPairItem("u36_s3_p1_m4", "出发", "chūfā", "berangkat")
        )
    )
)

val bab36Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (花园 -> taman bunga)
    Exercise(
        id = "u36_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "花园",
        targetPinyin = "huāyuán",
        targetTranslation = "taman bunga",
        correctAnswer = "taman bunga",
        audioToSpeak = "花园",
        pictureOptions = listOf(
            PictureOption("u36_s3_p2_opt1", "taman bunga", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u36_s3_p2_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u36_s3_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u36_s3_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kakek menanam bunga di taman bawah.)
    Exercise(
        id = "u36_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek menanam bunga di taman bawah lantai.",
        targetHanzi = "爷爷 在 楼下 的 花园 种花 。",
        targetPinyin = "Yéye zài lóuxià de huāyuán zhònghuā .",
        wordChips = listOf("爷爷:yéye", "在:zài", "楼下:lóuxià", "的:de", "花园:huāyuán", "种花:zhònghuā", "。:."),
        correctAnswer = "爷爷,在,楼下,的,花园,种花,。",
        audioToSpeak = "爷爷在楼下的花园里种花。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kebun & Taman Bunga)
    Exercise(
        id = "u36_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s3_p2_m1", "园", "yuán", "taman / kebun"),
            MatchPairItem("u36_s3_p2_m2", "花园", "huāyuán", "taman bunga"),
            MatchPairItem("u36_s3_p2_m3", "果树", "guǒshù", "pohon buah"),
            MatchPairItem("u36_s3_p2_m4", "开花", "kāihuā", "berbunga")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (kebun -> yuán)
    Exercise(
        id = "u36_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "taman / kebun",
        sentenceWithBlank = "园 (________)",
        targetHanzi = "园",
        targetPinyin = "yuán",
        correctAnswer = "yuan",
        keyboardKeys = listOf("y", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "园"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u36_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi tiba, pohon di kebun buah berbunga.",
        targetHanzi = "春天 到 了 ， 果园 的 树 开花 了 。",
        targetPinyin = "Chūntiān dào le , guǒyuán de shù kāihuā le .",
        wordChips = listOf("春天:chūntiān", "到:dào", "了:le", "，:,", "果园:guǒyuán", "的:de", "树:shù", "开花:kāihuā", "了:le", "。:."),
        correctAnswer = "春天,到,了,，,果园,的,树,开花,了,。",
        illustrationRes = 0,
        audioToSpeak = "春天到了，果园的树开花了。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u36_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小区 花园 里 的 花 开 得 很 好看 。",
        targetPinyin = "Xiǎoqū huāyuán lǐ de huā kāi de hěn hǎokàn .",
        targetTranslation = "Bunga di taman kompleks mekar sangat indah.",
        correctAnswer = "Xiǎoqū huāyuán lǐ de huā kāi de hěn hǎokàn .\n小区 花园 里 的 花 开 得 很 好看 。",
        options = listOf(
            "Xiǎoqū huāyuán lǐ de huā kāi de hěn hǎokàn .\n小区 花园 里 的 花 开 得 很 好看 。",
            "Gōngyuán cǎodì shang de cǎo zhǎng de hěn màoshèng .\n公园 草地 上 的 草 长 得 很 茂盛 。",
            "Hébiān liǔshù shang de niǎo jiào de hěn dòngtīng .\n河边 柳树 上 的 鸟 叫 得 很 动听 。"
        ),
        audioToSpeak = "小区花园里的花开得很好看。"
    ),

    // 7. Soal 7: Pilihan Gambar (园 -> kebun / taman)
    Exercise(
        id = "u36_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "园",
        targetPinyin = "yuán",
        targetTranslation = "taman / kebun",
        correctAnswer = "taman / kebun",
        audioToSpeak = "园",
        pictureOptions = listOf(
            PictureOption("u36_s3_p2_opt7_1", "taman / kebun", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u36_s3_p2_opt7_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u36_s3_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u36_s3_p2_opt7_4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (taman bunga -> huāyuán)
    Exercise(
        id = "u36_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "taman bunga",
        sentenceWithBlank = "花园 (________)",
        targetHanzi = "花园",
        targetPinyin = "huāyuán",
        correctAnswer = "huayuan",
        keyboardKeys = listOf("h", "u", "a", "y", "n", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "花园"
    ),

    // 9. Soal 9: Susun Kalimat (Di taman bunga ada banyak kupu-kupu.)
    Exercise(
        id = "u36_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam taman bunga yang indah ada banyak kupu-kupu.",
        targetHanzi = "美丽 的 花园 里 有 很 多 蝴蝶 。",
        targetPinyin = "Měilì de huāyuán lǐ yǒu hěn duō húdié .",
        wordChips = listOf("美丽:měilì", "的:de", "花园:huāyuán", "里:lǐ", "有:yǒu", "很:hěn", "多:duō", "蝴蝶:húdié", "。:."),
        correctAnswer = "美丽,的,花园,里,有,很,多,蝴蝶,。",
        audioToSpeak = "美丽的花园里有许多蝴蝶。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kebun & Taman)
    Exercise(
        id = "u36_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s3_p2_m10_1", "园", "yuán", "taman / kebun"),
            MatchPairItem("u36_s3_p2_m10_2", "花园", "huāyuán", "taman bunga"),
            MatchPairItem("u36_s3_p2_m3", "春天", "chūntiān", "musim semi"),
            MatchPairItem("u36_s3_p2_m4", "楼下", "lóuxià", "lantai bawah")
        )
    )
)
