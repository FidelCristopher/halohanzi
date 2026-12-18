package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab35Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (房子 -> rumah)
    Exercise(
        id = "u35_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房子",
        targetPinyin = "fángzi",
        targetTranslation = "rumah",
        correctAnswer = "rumah",
        audioToSpeak = "房子",
        pictureOptions = listOf(
            PictureOption("u35_s1_p1_opt1", "rumah", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s1_p1_opt2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u35_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u35_s1_p1_opt4", "sofa", "", R.drawable.art_fam_chair, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Mereka menyewa rumah di dekat sekolah.)
    Exercise(
        id = "u35_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka menyewa rumah di dekat sekolah.",
        targetHanzi = "他们 在 学校 附近 租 了 房子 。",
        targetPinyin = "Tāmen zài xuéxiào fùjìn zū le fángzi .",
        wordChips = listOf("他们:tāmen", "在:zài", "学校:xuéxiào", "附近:fùjìn", "租:zū", "了:le", "房子:fángzi", "。:."),
        correctAnswer = "他们,在,学校,附近,租,了,房子,。",
        audioToSpeak = "他们在学校附近租了房子。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Rumah & Kamar)
    Exercise(
        id = "u35_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s1_p1_m1", "房子", "fángzi", "rumah"),
            MatchPairItem("u35_s1_p1_m2", "屋子", "wūzi", "ruangan / kamar"),
            MatchPairItem("u35_s1_p1_m3", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u35_s1_p1_m4", "附近", "fùjìn", "dekat / sekitar")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (rumah -> fángzi)
    Exercise(
        id = "u35_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rumah",
        sentenceWithBlank = "房子 (________)",
        targetHanzi = "房子",
        targetPinyin = "fángzi",
        correctAnswer = "fangzi",
        keyboardKeys = listOf("f", "a", "n", "g", "z", "i", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "房子"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u35_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamar ini sangat hangat dan sangat bersih.",
        targetHanzi = "这 间 屋子 很 温暖 ， 很 干净 。",
        targetPinyin = "Zhè jiān wūzi hěn wēnnuǎn , hěn gānjìng .",
        wordChips = listOf("这:zhè", "间:jiān", "屋子:wūzi", "很:hěn", "温暖:wēnnuǎn", "，:,", "很:hěn", "干净:gānjìng", "。:."),
        correctAnswer = "这,间,屋子,很,温暖,，,很,干净,。",
        illustrationRes = 0,
        audioToSpeak = "这间屋子的采光非常好，很温暖。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u35_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 间 屋子 打扫 得 非常 干净 。",
        targetPinyin = "Zhè jiān wūzi dǎsǎo de fēicháng gānjìng .",
        targetTranslation = "Kamar ini dibersihkan dengan sangat rapi dan bersih.",
        correctAnswer = "Zhè jiān wūzi dǎsǎo de fēicháng gānjìng .\n这 间 屋子 打扫 得 非常 干净 。",
        options = listOf(
            "Zhè jiān wūzi dǎsǎo de fēicháng gānjìng .\n这 间 屋子 打扫 得 非常 干净 。",
            "Nà jiān jiàoshì shōushi de fēicháng zhěngqí .\n那 间 教室 收拾 得 非常 整齐 。",
            "Zhè tào fángzi zhuāngxiū de fēicháng piàoliang .\n这 套 房子 装修 得 非常 漂亮 。"
        ),
        audioToSpeak = "这间屋子打扫得非常干净。"
    ),

    // 7. Soal 7: Pilihan Gambar (屋子 -> kamar / ruangan)
    Exercise(
        id = "u35_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "屋子",
        targetPinyin = "wūzi",
        targetTranslation = "kamar / ruangan",
        correctAnswer = "kamar / ruangan",
        audioToSpeak = "屋子",
        pictureOptions = listOf(
            PictureOption("u35_s1_p1_opt7_1", "kamar / ruangan", "", R.drawable.art_fam_room, true),
            PictureOption("u35_s1_p1_opt7_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u35_s1_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u35_s1_p1_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (kamar -> wūzi)
    Exercise(
        id = "u35_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamar / ruangan",
        sentenceWithBlank = "屋子 (________)",
        targetHanzi = "屋子",
        targetPinyin = "wūzi",
        correctAnswer = "wuzi",
        keyboardKeys = listOf("w", "u", "z", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "屋子"
    ),

    // 9. Soal 9: Susun Kalimat (Rumah baru mereka besar dan terang.)
    Exercise(
        id = "u35_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rumah baru mereka sangat luas dan terang.",
        targetHanzi = "他们 的 新 房子 又 大 又 明亮 。",
        targetPinyin = "Tāmen de xīn fángzi yòu dà yòu míngliàng .",
        wordChips = listOf("他们:tāmen", "的:de", "新:xīn", "房子:fángzi", "又:yòu", "大:dà", "又:yòu", "明亮:míngliàng", "。:."),
        correctAnswer = "他们,的,新,房子,又,大,又,明亮,。",
        audioToSpeak = "他们的新房子又大又明亮。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Rumah & Kamar)
    Exercise(
        id = "u35_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s1_p1_m10_1", "房子", "fángzi", "rumah"),
            MatchPairItem("u35_s1_p1_m10_2", "屋子", "wūzi", "kamar / ruangan"),
            MatchPairItem("u35_s1_p1_m3", "温暖", "wēnnuǎn", "hangat"),
            MatchPairItem("u35_s1_p1_m4", "明亮", "míngliàng", "terang")
        )
    )
)

val bab35Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (卫生间 -> kamar mandi)
    Exercise(
        id = "u35_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卫生间",
        targetPinyin = "wèishēngjiān",
        targetTranslation = "kamar mandi",
        correctAnswer = "kamar mandi",
        audioToSpeak = "卫生间",
        pictureOptions = listOf(
            PictureOption("u35_s1_p2_opt1", "kamar mandi", "", R.drawable.ic_loc_toilet, true),
            PictureOption("u35_s1_p2_opt2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u35_s1_p2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u35_s1_p2_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Di kamar mandi disiapkan handuk bersih.)
    Exercise(
        id = "u35_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam kamar mandi telah disiapkan handuk yang bersih.",
        targetHanzi = "卫生间 里 准备 好 了 干净 毛巾 。",
        targetPinyin = "Wèishēngjiān lǐ zhǔnbèi hǎo le gānjìng máojīn .",
        wordChips = listOf("卫生间:wèishēngjiān", "里:lǐ", "准备:zhǔnbèi", "好:hǎo", "了:le", "干净:gānjìng", "毛巾:máojīn", "。:."),
        correctAnswer = "卫生间,里,准备,好,了,干净,毛巾,。",
        audioToSpeak = "卫生间里准备好了干净的毛巾。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Toilet & Kamar Ruangan)
    Exercise(
        id = "u35_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s1_p2_m1", "卫生间", "wèishēngjiān", "toilet / kamar mandi"),
            MatchPairItem("u35_s1_p2_m2", "室", "shì", "ruangan / kamar"),
            MatchPairItem("u35_s1_p2_m3", "毛巾", "máojīn", "handuk"),
            MatchPairItem("u35_s1_p2_m4", "准备", "zhǔnbèi", "menyiapkan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (toilet -> wèishēngjiān)
    Exercise(
        id = "u35_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "toilet / kamar mandi",
        sentenceWithBlank = "卫生间 (________)",
        targetHanzi = "卫生间",
        targetPinyin = "wèishēngjiān",
        correctAnswer = "weishengjian",
        keyboardKeys = listOf("w", "e", "i", "s", "h", "n", "g", "j", "a", "o", "u", "b"),
        audioToSpeak = "卫生间"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u35_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apartemen ini memiliki dua kamar tidur.",
        targetHanzi = "这 套 房子 包含 两 个 卧 室 。",
        targetPinyin = "Zhè tào fángzi bāohán liǎng gè wò shì .",
        wordChips = listOf("这:zhè", "套:tào", "房子:fángzi", "包含:bāohán", "两:liǎng", "个:gè", "卧:wò", "室:shì", "。:."),
        correctAnswer = "这,套,房子,包含,两,个,卧,室,。",
        illustrationRes = 0,
        audioToSpeak = "这套房子包含两个卧室。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u35_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 卫生间 在 大楼 的 几 层 ？",
        targetPinyin = "Qǐngwèn wèishēngjiān zài dàlóu de jǐ céng ?",
        targetTranslation = "Permisi, toilet ada di lantai berapa gedung ini?",
        correctAnswer = "Qǐngwèn wèishēngjiān zài dàlóu de jǐ céng ?\n请问 卫生间 在 大楼 的 几 层 ？",
        options = listOf(
            "Qǐngwèn wèishēngjiān zài dàlóu de jǐ céng ?\n请问 卫生间 在 大楼 的 几 层 ？",
            "Qǐngwèn xǐshǒujiān zài chāoshì de nǎ biān ?\n请问 洗手间 在 超市 的 哪 边 ？",
            "Qǐngwèn huìyìshì zài túshūguǎn de jǐ lóu ?\n请问 会议室 在 图书馆 的 几 楼 ？"
        ),
        audioToSpeak = "请问卫生间在大楼的几层？"
    ),

    // 7. Soal 7: Pilihan Gambar (室 -> kamar / ruangan)
    Exercise(
        id = "u35_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "室",
        targetPinyin = "shì",
        targetTranslation = "kamar / ruangan",
        correctAnswer = "kamar / ruangan",
        audioToSpeak = "室",
        pictureOptions = listOf(
            PictureOption("u35_s1_p2_opt7_1", "kamar / ruangan", "", R.drawable.art_fam_room, true),
            PictureOption("u35_s1_p2_opt7_2", "toilet", "", R.drawable.ic_loc_toilet, false),
            PictureOption("u35_s1_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u35_s1_p2_opt7_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (kamar -> shì)
    Exercise(
        id = "u35_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamar / ruangan",
        sentenceWithBlank = "室 (________)",
        targetHanzi = "室",
        targetPinyin = "shì",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "室"
    ),

    // 9. Soal 9: Susun Kalimat (Rapat di ruang rapat lantai tiga.)
    Exercise(
        id = "u35_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rapat diadakan di ruang rapat lantai tiga.",
        targetHanzi = "会议 设 在 三 楼 的 会议 室 。",
        targetPinyin = "Huìyì shè zài sān lóu de huìyì shì .",
        wordChips = listOf("会议:huìyì", "设:shè", "在:zài", "三:sān", "楼:lóu", "的:de", "会议:huìyì", "室:shì", "。:."),
        correctAnswer = "会议,设,在,三,楼,的,会议,室,。",
        audioToSpeak = "会议设在三楼的会议室。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Toilet & Ruang)
    Exercise(
        id = "u35_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s1_p2_m10_1", "卫生间", "wèishēngjiān", "toilet"),
            MatchPairItem("u35_s1_p2_m10_2", "室", "shì", "ruangan"),
            MatchPairItem("u35_s1_p2_m3", "会议室", "huìyìshì", "ruang rapat"),
            MatchPairItem("u35_s1_p2_m4", "毛巾", "máojīn", "handuk")
        )
    )
)
