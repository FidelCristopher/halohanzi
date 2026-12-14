package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab35Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (冰箱 -> kulkas)
    Exercise(
        id = "u35_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冰箱",
        targetPinyin = "bīngxiāng",
        targetTranslation = "kulkas",
        correctAnswer = "kulkas",
        audioToSpeak = "冰箱",
        pictureOptions = listOf(
            PictureOption("u35_s3_p1_opt1", "kulkas", "", R.drawable.art_weather_cold, true),
            PictureOption("u35_s3_p1_opt2", "toilet", "", R.drawable.ic_loc_toilet, false),
            PictureOption("u35_s3_p1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u35_s3_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Makanan sisa harus ditaruh di kulkas.)
    Exercise(
        id = "u35_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Makanan yang belum habis harus dimasukkan ke dalam kulkas.",
        targetHanzi = "吃 不 完 的 饭菜 要 放 进 冰箱 。",
        targetPinyin = "Chī bù wán de fàncài yào fàng jìn bīngxiāng .",
        wordChips = listOf("吃:chī", "不:bù", "完:wán", "的:de", "饭菜:fàncài", "要:yào", "放:fàng", "进:jìn", "冰箱:bīngxiāng", "。:."),
        correctAnswer = "吃,不,完,的,饭菜,要,放,进,冰箱,。",
        audioToSpeak = "吃不完的新鲜饭菜要放进冰箱保鲜。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kulkas & Mesin Cuci)
    Exercise(
        id = "u35_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s3_p1_m1", "冰箱", "bīngxiāng", "kulkas"),
            MatchPairItem("u35_s3_p1_m2", "洗衣机", "xǐyījī", "mesin cuci"),
            MatchPairItem("u35_s3_p1_m3", "饭菜", "fàncài", "masakan"),
            MatchPairItem("u35_s3_p1_m4", "衣服", "yīfu", "pakaian")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (kulkas -> bīngxiāng)
    Exercise(
        id = "u35_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kulkas",
        sentenceWithBlank = "冰箱 (________)",
        targetHanzi = "冰箱",
        targetPinyin = "bīngxiāng",
        correctAnswer = "bingxiang",
        keyboardKeys = listOf("b", "i", "n", "g", "x", "a", "e", "o", "u", "d", "h", "j"),
        audioToSpeak = "冰箱"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u35_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masukkan baju kotor yang diganti ke mesin cuci.",
        targetHanzi = "把 换 下来 的 脏 衣服 放 进 洗衣机 。",
        targetPinyin = "Bǎ huàn xiàlái de zāng yīfu fàng jìn xǐyījī .",
        wordChips = listOf("把:bǎ", "换:huàn", "下来:xiàlái", "的:de", "脏:zāng", "衣服:yīfu", "放:fàng", "进:jìn", "洗衣机:xǐyījī", "。:."),
        correctAnswer = "把,换,下来,的,脏,衣服,放,进,洗衣机,。",
        illustrationRes = 0,
        audioToSpeak = "把换下来的脏衣服放进洗衣机。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u35_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 家 的 洗衣机 用 起来 很 省电 。",
        targetPinyin = "Wǒmen jiā de xǐyījī yòng qǐlái hěn shěngdiàn .",
        targetTranslation = "Mesin cuci di rumah kami sangat hemat listrik.",
        correctAnswer = "Wǒmen jiā de xǐyījī yòng qǐlái hěn shěngdiàn .\n我们 家 的 洗衣机 用 起来 很 省电 。",
        options = listOf(
            "Wǒmen jiā de xǐyījī yòng qǐlái hěn shěngdiàn .\n我们 家 的 洗衣机 用 起来 很 省电 。",
            "Wǒmen jiā de diànbīngxiāng yòng qǐlái hěn fāngbiàn .\n我们 家 的 电冰箱 用 起来 很 方便 。",
            "Tāmen jiā de diànshìjī kàn qǐlái hěn qīngchu .\n他们 家 的 电视机 看 起来 很 清楚 。"
        ),
        audioToSpeak = "我们家的洗衣机用起来很省电。"
    ),

    // 7. Soal 7: Pilihan Gambar (洗衣机 -> mesin cuci)
    Exercise(
        id = "u35_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洗衣机",
        targetPinyin = "xǐyījī",
        targetTranslation = "mesin cuci",
        correctAnswer = "mesin cuci",
        audioToSpeak = "洗衣机",
        pictureOptions = listOf(
            PictureOption("u35_s3_p1_opt7_1", "mesin cuci", "", R.drawable.ic_shop_clothes, true),
            PictureOption("u35_s3_p1_opt7_2", "kulkas", "", R.drawable.art_weather_cold, false),
            PictureOption("u35_s3_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u35_s3_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (mesin cuci -> xǐyījī)
    Exercise(
        id = "u35_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mesin cuci",
        sentenceWithBlank = "洗衣机 (________)",
        targetHanzi = "洗衣机",
        targetPinyin = "xǐyījī",
        correctAnswer = "xiyiji",
        keyboardKeys = listOf("x", "i", "y", "j", "a", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "洗衣机"
    ),

    // 9. Soal 9: Susun Kalimat (Di kulkas ada buah dan minuman segar.)
    Exercise(
        id = "u35_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam kulkas ada banyak buah-buahan dan minuman segar.",
        targetHanzi = "冰箱 里 有 很多 新鲜 的 水果 饮料 。",
        targetPinyin = "Bīngxiāng lǐ yǒu hěnduō xīnxiān de shuǐguǒ yǐnliào .",
        wordChips = listOf("冰箱:bīngxiāng", "里:lǐ", "有:yǒu", "很多:hěnduō", "新鲜:xīnxiān", "的:de", "水果:shuǐguǒ", "饮料:yǐnliào", "。:."),
        correctAnswer = "冰箱,里,有,很多,新鲜,的,水果,饮料,。",
        audioToSpeak = "冰箱里有很多新鲜的水果饮料。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kulkas & Mesin Cuci)
    Exercise(
        id = "u35_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s3_p1_m10_1", "冰箱", "bīngxiāng", "kulkas"),
            MatchPairItem("u35_s3_p1_m10_2", "洗衣机", "xǐyījī", "mesin cuci"),
            MatchPairItem("u35_s3_p1_m3", "脏衣服", "zāng yīfu", "baju kotor"),
            MatchPairItem("u35_s3_p1_m4", "水果", "shuǐguǒ", "buah-buahan")
        )
    )
)

val bab35Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (打扫 -> membersihkan)
    Exercise(
        id = "u35_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打扫",
        targetPinyin = "dǎsǎo",
        targetTranslation = "membersihkan",
        correctAnswer = "membersihkan",
        audioToSpeak = "打扫",
        pictureOptions = listOf(
            PictureOption("u35_s3_p2_opt1", "membersihkan", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s3_p2_opt2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u35_s3_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u35_s3_p2_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Akhir pekan sekeluarga membersihkan kamar.)
    Exercise(
        id = "u35_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan sekeluarga bersama-sama membersihkan kamar.",
        targetHanzi = "周末 全 家人 一起 动手 打扫 房间 。",
        targetPinyin = "Zhōumò quán jiārén yìqǐ dòngshǒu dǎsǎo fángjiān .",
        wordChips = listOf("周末:zhōumò", "全:quán", "家人:jiārén", "一起:yìqǐ", "动手:dòngshǒu", "打扫:dǎsǎo", "房间:fángjiān", "。:."),
        correctAnswer = "周末,全,家人,一起,动手,打扫,房间,。",
        audioToSpeak = "周末全家人一起动手彻底打扫房间。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Membersihkan & Menyapu)
    Exercise(
        id = "u35_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s3_p2_m1", "打扫", "dǎsǎo", "membersihkan"),
            MatchPairItem("u35_s3_p2_m2", "扫", "sǎo", "menyapu"),
            MatchPairItem("u35_s3_p2_m3", "地上", "dìshang", "di lantai"),
            MatchPairItem("u35_s3_p2_m4", "干净", "gānjìng", "bersih")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (membersihkan -> dǎsǎo)
    Exercise(
        id = "u35_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membersihkan",
        sentenceWithBlank = "打扫 (________)",
        targetHanzi = "打扫",
        targetPinyin = "dǎsǎo",
        correctAnswer = "dasao",
        keyboardKeys = listOf("d", "a", "s", "o", "e", "i", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "打扫"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u35_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong sapu debu di lantai sampai bersih.",
        targetHanzi = "请 你 把 地上 的 灰尘 扫 干净 。",
        targetPinyin = "Qǐng nǐ bǎ dìshang de huīchén sǎo gānjìng .",
        wordChips = listOf("请:qǐng", "你:nǐ", "把:bǎ", "地上:dìshang", "的:de", "灰尘:huīchén", "扫:sǎo", "干净:gānjìng", "。:."),
        correctAnswer = "请,你,把,地上,的,灰尘,扫,干净,。",
        illustrationRes = 0,
        audioToSpeak = "请你把地上的灰尘扫干净。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u35_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 的 教室 打扫 得 干干净净 。",
        targetPinyin = "Wǒmen de jiàoshì dǎsǎo de gāngānjìngjìng .",
        targetTranslation = "Kelas kami dibersihkan dengan sangat rapi dan bersih.",
        correctAnswer = "Wǒmen de jiàoshì dǎsǎo de gāngānjìngjìng .\n我们 的 教室 打扫 得 干干净净 。",
        options = listOf(
            "Wǒmen de jiàoshì dǎsǎo de gāngānjìngjìng .\n我们 的 教室 打扫 得 干干净净 。",
            "Tāmen de sùshè shōushi de zhěngzhěngqíqí .\n他们 的 宿舍 收拾 得 整整齐齐 。",
            "Dàjiā de yīfu xǐ de gāngānjìngjìng .\n大家 的 衣服 洗 得 干干净净 。"
        ),
        audioToSpeak = "我们的教室打扫得干干净净。"
    ),

    // 7. Soal 7: Pilihan Gambar (扫 -> menyapu)
    Exercise(
        id = "u35_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扫",
        targetPinyin = "sǎo",
        targetTranslation = "menyapu",
        correctAnswer = "menyapu",
        audioToSpeak = "扫",
        pictureOptions = listOf(
            PictureOption("u35_s3_p2_opt7_1", "menyapu", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s3_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u35_s3_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u35_s3_p2_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (menyapu -> sǎo)
    Exercise(
        id = "u35_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyapu",
        sentenceWithBlank = "扫 (________)",
        targetHanzi = "扫",
        targetPinyin = "sǎo",
        correctAnswer = "sao",
        keyboardKeys = listOf("s", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "扫"
    ),

    // 9. Soal 9: Susun Kalimat (Tiap hari pulang sekolah kami menyapu lantai.)
    Exercise(
        id = "u35_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap hari setelah pulang sekolah kami bertugas menyapu lantai.",
        targetHanzi = "每天 放学 后 我们 负责 扫 地 。",
        targetPinyin = "Měitiān fàngxué hòu wǒmen fùzé sǎo dì .",
        wordChips = listOf("每天:měitiān", "放学:fàngxué", "后:hòu", "我们:wǒmen", "负责:fùzé", "扫:sǎo", "地:dì", "。:."),
        correctAnswer = "每天,放学,后,我们,负责,扫,地,。",
        audioToSpeak = "每天放学后我们负责扫地。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Membersihkan & Menyapu)
    Exercise(
        id = "u35_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s3_p2_m10_1", "打扫", "dǎsǎo", "membersihkan"),
            MatchPairItem("u35_s3_p2_m10_2", "扫", "sǎo", "menyapu"),
            MatchPairItem("u35_s3_p2_m3", "放学", "fàngxué", "pulang sekolah"),
            MatchPairItem("u35_s3_p2_m4", "负责", "fùzé", "bertanggung jawab")
        )
    )
)
