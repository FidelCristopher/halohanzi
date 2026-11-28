package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab44Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (银行 -> bank)
    Exercise(
        id = "u44_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行",
        targetPinyin = "yínháng",
        targetTranslation = "bank",
        correctAnswer = "bank",
        audioToSpeak = "银行",
        pictureOptions = listOf(
            PictureOption("u44_s1_p1_opt1", "bank", "", R.drawable.ic_shop_mall_plaza, true),
            PictureOption("u44_s1_p1_opt2", "dompet", "", R.drawable.ic_money_pouch, false),
            PictureOption("u44_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u44_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Saya ingin pergi ke bank tukar receh.)
    Exercise(
        id = "u44_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya ingin pergi ke bank menukar uang receh.",
        targetHanzi = "我 想 去 银行 换 零钱 。",
        targetPinyin = "Wǒ xiǎng qù yínháng huàn língqián .",
        wordChips = listOf("我:wǒ", "想:xiǎng", "去:qù", "银行:yínháng", "换:huàn", "零钱:língqián", "。:."),
        correctAnswer = "我,想,去,银行,换,零钱,。",
        audioToSpeak = "我想去街角那家银行换一些零钱。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Bank & Kartu Bank)
    Exercise(
        id = "u44_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s1_p1_m1", "银行", "yínháng", "bank"),
            MatchPairItem("u44_s1_p1_m2", "银行卡", "yínhángkǎ", "kartu bank / debit"),
            MatchPairItem("u44_s1_p1_m3", "零钱", "língqián", "uang receh"),
            MatchPairItem("u44_s1_p1_m4", "现金", "xiànjīn", "uang tunai")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (bank -> yínháng)
    Exercise(
        id = "u44_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bank",
        sentenceWithBlank = "银行 (________)",
        targetHanzi = "银行",
        targetPinyin = "yínháng",
        correctAnswer = "yinhang",
        keyboardKeys = listOf("y", "i", "n", "h", "a", "g", "e", "o", "u", "b", "d", "j"),
        audioToSpeak = "银行"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u44_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Belanja dengan kartu bank sangat praktis dan cepat.",
        targetHanzi = "出门 刷 银行卡 购物 非常 快捷 。",
        targetPinyin = "Chūmén shuā yínhángkǎ gòuwù fēicháng kuàijié .",
        wordChips = listOf("出门:chūmén", "刷:shuā", "银行卡:yínhángkǎ", "购物:gòuwù", "非常:fēicháng", "快捷:kuàijié", "。:."),
        correctAnswer = "出门,刷,银行卡,购物,非常,快捷,。",
        illustrationRes = 0,
        audioToSpeak = "出门刷银行卡购物非常快捷。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u44_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "马路 对面 有 一 家 银行 。",
        targetPinyin = "Mǎlù duìmiàn yǒu yì jiā yínháng .",
        targetTranslation = "Di seberang jalan ada sebuah bank.",
        correctAnswer = "Mǎlù duìmiàn yǒu yì jiā yínháng .\n马路 对面 有 一 家 银行 。",
        options = listOf(
            "Mǎlù duìmiàn yǒu yì jiā yínháng .\n马路 对面 有 一 家 银行 。",
            "Yīyuàn pángbiān yǒu yì jiā yàodiàn .\n医院 旁边 有 一 家 药店 。",
            "Chēzhàn fùjìn yǒu yì jiā bīnguǎn .\n车站 附近 有 一 家 宾馆 。"
        ),
        audioToSpeak = "马路对面有一家银行。"
    ),

    // 7. Soal 7: Pilihan Gambar (银行卡 -> kartu debit / bank)
    Exercise(
        id = "u44_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行卡",
        targetPinyin = "yínhángkǎ",
        targetTranslation = "kartu bank",
        correctAnswer = "kartu bank",
        audioToSpeak = "银行卡",
        pictureOptions = listOf(
            PictureOption("u44_s1_p1_opt7_1", "kartu bank", "", R.drawable.ic_money_pouch, true),
            PictureOption("u44_s1_p1_opt7_2", "supermarket", "", R.drawable.ic_shop_supermarket, false),
            PictureOption("u44_s1_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u44_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (kartu bank -> yínhángkǎ)
    Exercise(
        id = "u44_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kartu bank / debit",
        sentenceWithBlank = "银行卡 (________)",
        targetHanzi = "银行卡",
        targetPinyin = "yínhángkǎ",
        correctAnswer = "yinhangka",
        keyboardKeys = listOf("y", "i", "n", "h", "a", "g", "k", "e", "o", "u", "b", "d"),
        audioToSpeak = "银行卡"
    ),

    // 9. Soal 9: Susun Kalimat (Saya lupa kata sandi kartu bank.)
    Exercise(
        id = "u44_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya lupa kata sandi kartu bank saya.",
        targetHanzi = "我 忘 了 银行卡 的 密码 。",
        targetPinyin = "Wǒ wàng le yínhángkǎ de mìmǎ .",
        wordChips = listOf("我:wǒ", "忘:wàng", "了:le", "银行卡:yínhángkǎ", "的:de", "密码:mìmǎ", "。:."),
        correctAnswer = "我,忘,了,银行卡,的,密码,。",
        audioToSpeak = "我忘了银行卡的密码。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Bank & Kartu)
    Exercise(
        id = "u44_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s1_p1_m10_1", "银行", "yínháng", "bank"),
            MatchPairItem("u44_s1_p1_m10_2", "银行卡", "yínhángkǎ", "kartu bank"),
            MatchPairItem("u44_s1_p1_m3", "密码", "mìmǎ", "kata sandi"),
            MatchPairItem("u44_s1_p1_m4", "快捷", "kuàijié", "cepat tanggap")
        )
    )
)

val bab44Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (信用卡 -> kartu kredit)
    Exercise(
        id = "u44_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信用卡",
        targetPinyin = "xìnyòngkǎ",
        targetTranslation = "kartu kredit",
        correctAnswer = "kartu kredit",
        audioToSpeak = "信用卡",
        pictureOptions = listOf(
            PictureOption("u44_s1_p2_opt1", "kartu kredit", "", R.drawable.ic_money_pouch, true),
            PictureOption("u44_s1_p2_opt2", "belanja", "", R.drawable.ic_shop_buy, false),
            PictureOption("u44_s1_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u44_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Mall mendukung bayar pakai kartu kredit.)
    Exercise(
        id = "u44_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mall besar mendukung penggunaan kartu kredit untuk bayar.",
        targetHanzi = "大 商场 支持 使用 信用卡 结账 。",
        targetPinyin = "Dà shāngchǎng zhīchí shǐyòng xìnyòngkǎ jiézhàng .",
        wordChips = listOf("大:Dà", "商场:shāngchǎng", "支持:zhīchí", "使用:shǐyòng", "信用卡:xìnyòngkǎ", "结账:jiézhàng", "。:."),
        correctAnswer = "大,商场,支持,使用,信用卡,结账,。",
        audioToSpeak = "很多大型商场都支持使用信用卡结账。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kartu Kredit & Kartu Akses)
    Exercise(
        id = "u44_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s1_p2_m1", "信用卡", "xìnyòngkǎ", "kartu kredit"),
            MatchPairItem("u44_s1_p2_m2", "卡", "kǎ", "kartu"),
            MatchPairItem("u44_s1_p2_m3", "结账", "jiézhàng", "bayar tagihan"),
            MatchPairItem("u44_s1_p2_m4", "门禁", "ménjìn", "akses pintu")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (kartu kredit -> xìnyòngkǎ)
    Exercise(
        id = "u44_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kartu kredit",
        sentenceWithBlank = "信用卡 (________)",
        targetHanzi = "信用卡",
        targetPinyin = "xìnyòngkǎ",
        correctAnswer = "xinyongka",
        keyboardKeys = listOf("x", "i", "n", "y", "o", "g", "k", "a", "e", "u", "b", "d"),
        audioToSpeak = "信用卡"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u44_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keluar masuk pintu gerbang tolong tap kartu akses.",
        targetHanzi = "进出 大门 请 刷 门禁 卡 。",
        targetPinyin = "Jìnchū dàmén qǐng shuā ménjìn kǎ .",
        wordChips = listOf("进出:Jìnchū", "大门:dàmén", "请:qǐng", "刷:shuā", "门禁:ménjìn", "卡:kǎ", "。:."),
        correctAnswer = "进出,大门,请,刷,门禁,卡,。",
        illustrationRes = 0,
        audioToSpeak = "进出大门请刷门禁卡确认身份。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u44_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 我 能 刷 信用卡 吗 ？",
        targetPinyin = "Qǐngwèn wǒ néng shuā xìnyòngkǎ ma ?",
        targetTranslation = "Bolehkah saya menggesek kartu kredit?",
        correctAnswer = "Qǐngwèn wǒ néng shuā xìnyòngkǎ ma ?\n请问 我 能 刷 信用卡 吗 ？",
        options = listOf(
            "Qǐngwèn wǒ néng shuā xìnyòngkǎ ma ?\n请问 我 能 刷 信用卡 吗 ？",
            "Qǐngwèn wǒ néng fù zhǐ chāopiào ma ?\n请问 我 能 付 纸 钞票 吗 ？",
            "Qǐngwèn wǒ néng sǎo shǒujī mǎ ma ?\n请问 我 能 扫 手机 码 吗 ？"
        ),
        audioToSpeak = "请问我能刷信用卡吗？"
    ),

    // 7. Soal 7: Pilihan Gambar (卡 -> kartu)
    Exercise(
        id = "u44_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卡",
        targetPinyin = "kǎ",
        targetTranslation = "kartu",
        correctAnswer = "kartu",
        audioToSpeak = "卡",
        pictureOptions = listOf(
            PictureOption("u44_s1_p2_opt7_1", "kartu", "", R.drawable.ic_money_pouch, true),
            PictureOption("u44_s1_p2_opt7_2", "toko", "", R.drawable.ic_shop_store, false),
            PictureOption("u44_s1_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u44_s1_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (kartu -> kǎ)
    Exercise(
        id = "u44_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kartu",
        sentenceWithBlank = "卡 (________)",
        targetHanzi = "卡",
        targetPinyin = "kǎ",
        correctAnswer = "ka",
        keyboardKeys = listOf("k", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "卡"
    ),

    // 9. Soal 9: Susun Kalimat (Kartu pelajar saya ketinggalan di kelas.)
    Exercise(
        id = "u44_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kartu pelajar saya tertinggal di dalam kelas.",
        targetHanzi = "我 的 学生 卡 忘在 教室 了 。",
        targetPinyin = "Wǒ de xuésheng kǎ wàngzài jiàoshì le .",
        wordChips = listOf("我:wǒ", "的:de", "学生:xuésheng", "卡:kǎ", "忘在:wàngzài", "教室:jiàoshì", "了:le", "。:."),
        correctAnswer = "我,的,学生,卡,忘在,教室,了,。",
        audioToSpeak = "我的学生卡忘在教室了。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kredit & Kartu)
    Exercise(
        id = "u44_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s1_p2_m10_1", "信用卡", "xìnyòngkǎ", "kartu kredit"),
            MatchPairItem("u44_s1_p2_m10_2", "卡", "kǎ", "kartu"),
            MatchPairItem("u44_s1_p2_m3", "学生卡", "xuéshengkǎ", "kartu pelajar"),
            MatchPairItem("u44_s1_p2_m4", "商场", "shāngchǎng", "mall / plaza")
        )
    )
)
