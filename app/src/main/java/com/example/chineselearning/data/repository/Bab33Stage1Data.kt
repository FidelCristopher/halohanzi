package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab33Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (衬衫 -> kemeja)
    Exercise(
        id = "u33_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衬衫",
        targetPinyin = "chènshān",
        targetTranslation = "kemeja",
        correctAnswer = "kemeja",
        audioToSpeak = "衬衫",
        pictureOptions = listOf(
            PictureOption("u33_s1_p1_opt1", "kemeja", "", R.drawable.ic_shop_clothes, true),
            PictureOption("u33_s1_p1_opt2", "celana", "", R.drawable.ic_cloth_pants, false),
            PictureOption("u33_s1_p1_opt3", "tas", "", R.drawable.ic_cloth_bag, false),
            PictureOption("u33_s1_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Dia memakai kemeja putih.)
    Exercise(
        id = "u33_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia memakai sebuah kemeja putih baru.",
        targetHanzi = "他 穿 了 一 件 白 衬衫 。",
        targetPinyin = "Tā chuān le yí jiàn bái chènshān .",
        wordChips = listOf("他:tā", "穿:chuān", "了:le", "一:yí", "件:jiàn", "白:bái", "衬衫:chènshān", "。:.", "大衣:dàyī"),
        correctAnswer = "他,穿,了,一,件,白,衬衫,。",
        audioToSpeak = "他穿了一件白衬衫。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kemeja & Mantel)
    Exercise(
        id = "u33_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s1_p1_m1", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s1_p1_m2", "大衣", "dàyī", "mantel / overcoat"),
            MatchPairItem("u33_s1_p1_m3", "白色", "báisè", "warna putih"),
            MatchPairItem("u33_s1_p1_m4", "穿衣服", "chuān yīfu", "memakai pakaian")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (kemeja -> chènshān)
    Exercise(
        id = "u33_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemeja",
        sentenceWithBlank = "衬衫 (________)",
        targetHanzi = "衬衫",
        targetPinyin = "chènshān",
        correctAnswer = "chenshan",
        keyboardKeys = listOf("c", "h", "e", "n", "s", "a", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "衬衫"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u33_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim dingin keluar rumah jangan lupa pakai mantel tebal.",
        targetHanzi = "冬天 出门 别 忘 了 穿 厚 大衣 。",
        targetPinyin = "Dōngtiān chūmén bié wàng le chuān hòu dàyī .",
        wordChips = listOf("冬天:dōngtiān", "出门:chūmén", "别:bié", "忘:wàng", "了:le", "穿:chuān", "厚:hòu", "大衣:dàyī", "。:."),
        correctAnswer = "冬天,出门,别,忘,了,穿,厚,大衣,。",
        illustrationRes = 0,
        audioToSpeak = "冬天出门别忘了穿厚大衣。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u33_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 件 新 衬衫 穿 起来 很 舒服 。",
        targetPinyin = "Zhè jiàn xīn chènshān chuān qǐlái hěn shūfu .",
        targetTranslation = "Kemeja baru ini sangat nyaman dipakai.",
        correctAnswer = "Zhè jiàn xīn chènshān chuān qǐlái hěn shūfu .\n这 件 新 衬衫 穿 起来 很 舒服 。",
        options = listOf(
            "Zhè jiàn xīn chènshān chuān qǐlái hěn shūfu .\n这 件 新 衬衫 穿 起来 很 舒服 。",
            "Nà jiàn jiù chènshān chuān qǐlái bù shūfu .\n那 件 旧 衬衫 穿 起来 不 舒服 。",
            "Zhè tiáo xīn kùzi chuān qǐlái hěn héshēn .\n这 条 新 裤子 穿 起来 很 合身 。"
        ),
        audioToSpeak = "这件新衬衫穿起来很舒服。"
    ),

    // 7. Soal 7: Pilihan Gambar (大衣 -> mantel)
    Exercise(
        id = "u33_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大衣",
        targetPinyin = "dàyī",
        targetTranslation = "mantel / overcoat",
        correctAnswer = "mantel / overcoat",
        audioToSpeak = "大衣",
        pictureOptions = listOf(
            PictureOption("u33_s1_p1_opt7_1", "mantel / overcoat", "", R.drawable.ic_shop_piece_clothes, true),
            PictureOption("u33_s1_p1_opt7_2", "kemeja", "", R.drawable.ic_shop_clothes, false),
            PictureOption("u33_s1_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u33_s1_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (mantel -> dàyī)
    Exercise(
        id = "u33_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mantel / overcoat",
        sentenceWithBlank = "大衣 (________)",
        targetHanzi = "大衣",
        targetPinyin = "dàyī",
        correctAnswer = "dayi",
        keyboardKeys = listOf("d", "a", "y", "i", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "大衣"
    ),

    // 9. Soal 9: Susun Kalimat (Warna mantel hitam itu sangat bagus.)
    Exercise(
        id = "u33_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Warna mantel hitam itu sangat bagus.",
        targetHanzi = "那 件 黑色 大衣 的 颜色 很 好看 。",
        targetPinyin = "Nà jiàn hēisè dàyī de yánsè hěn hǎokàn .",
        wordChips = listOf("那:nà", "件:jiàn", "黑色:hēisè", "大衣:dàyī", "的:de", "颜色:yánsè", "很:hěn", "好看:hǎokàn", "。:.", "衣服:yīfu"),
        correctAnswer = "那,件,黑色,大衣,的,颜色,很,好看,。",
        audioToSpeak = "那件黑色大衣的颜色很好看。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kemeja & Mantel)
    Exercise(
        id = "u33_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s1_p1_m10_1", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s1_p1_m10_2", "大衣", "dàyī", "mantel"),
            MatchPairItem("u33_s1_p1_m10_3", "出门", "chūmén", "keluar rumah"),
            MatchPairItem("u33_s1_p1_m10_4", "好看", "hǎokàn", "bagus dilihat")
        )
    )
)

val bab33Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (上衣 -> baju atasan)
    Exercise(
        id = "u33_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上衣",
        targetPinyin = "shàngyī",
        targetTranslation = "baju atasan",
        correctAnswer = "baju atasan",
        audioToSpeak = "上衣",
        pictureOptions = listOf(
            PictureOption("u33_s1_p2_opt1", "baju atasan", "", R.drawable.ic_shop_clothes, true),
            PictureOption("u33_s1_p2_opt2", "celana", "", R.drawable.ic_cloth_pants, false),
            PictureOption("u33_s1_p2_opt3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u33_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Dia hari ini memakai baju atasan biru.)
    Exercise(
        id = "u33_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia hari ini memakai sepotong baju atasan biru.",
        targetHanzi = "他 今天 穿 了 一 件 蓝色 上衣 。",
        targetPinyin = "Tā jīntiān chuān le yí jiàn lánsè shàngyī .",
        wordChips = listOf("他:tā", "今天:jīntiān", "穿:chuān", "了:le", "一:yí", "件:jiàn", "蓝色:lánsè", "上衣:shàngyī", "。:.", "大衣:dàyī"),
        correctAnswer = "他,今天,穿,了,一,件,蓝色,上衣,。",
        audioToSpeak = "他今天穿了一件蓝色上衣。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Atasan & Pendek)
    Exercise(
        id = "u33_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s1_p2_m1", "上衣", "shàngyī", "baju atasan"),
            MatchPairItem("u33_s1_p2_m2", "短", "duǎn", "pendek (benda)"),
            MatchPairItem("u33_s1_p2_m3", "长", "cháng", "panjang"),
            MatchPairItem("u33_s1_p2_m4", "今天", "jīntiān", "hari ini")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (atasan -> shàngyī)
    Exercise(
        id = "u33_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baju atasan",
        sentenceWithBlank = "上衣 (________)",
        targetHanzi = "上衣",
        targetPinyin = "shàngyī",
        correctAnswer = "shangyi",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "y", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "上衣"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u33_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Celana ini pembuatannya tampak agak pendek.",
        targetHanzi = "这 条 裤子 做 得 有点儿 短 。",
        targetPinyin = "Zhè tiáo kùzi zuò de yǒudiǎnr duǎn .",
        wordChips = listOf("这:zhè", "条:tiáo", "裤子:kùzi", "做:zuò", "得:de", "有点儿:yǒudiǎnr", "短:duǎn", "。:.", "长:cháng"),
        correctAnswer = "这,条,裤子,做,得,有点儿,短,。",
        illustrationRes = 0,
        audioToSpeak = "这条裤子做工显得有点儿短。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u33_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 件 上衣 很 厚 ， 也 很 暖和 。",
        targetPinyin = "Zhè jiàn shàngyī hěn hòu , yě hěn nuǎnhuo .",
        targetTranslation = "Baju atasan ini sangat tebal dan hangat.",
        correctAnswer = "Zhè jiàn shàngyī hěn hòu , yě hěn nuǎnhuo .\n这 件 上衣 很 厚 ， 也 很 暖和 。",
        options = listOf(
            "Zhè jiàn shàngyī hěn hòu , yě hěn nuǎnhuo .\n这 件 上衣 很 厚 ， 也 很 暖和 。",
            "Nà jiàn dàyī hěn qīng , yě hěn bǎonuǎn .\n那 件 大衣 很 轻 ， 也 很 保暖 。",
            "Zhè tiáo kùzi hěn cháng , yě hěn kuānsōng .\n这 条 裤子 很 长 ， 也 很 宽松 。"
        ),
        audioToSpeak = "这件上衣很厚，也很暖和。"
    ),

    // 7. Soal 7: Pilihan Gambar (短 -> pendek benda)
    Exercise(
        id = "u33_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "短",
        targetPinyin = "duǎn",
        targetTranslation = "pendek (benda)",
        correctAnswer = "pendek (benda)",
        audioToSpeak = "短",
        pictureOptions = listOf(
            PictureOption("u33_s1_p2_opt7_1", "pendek (benda)", "", R.drawable.art_child_boy, true),
            PictureOption("u33_s1_p2_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u33_s1_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u33_s1_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (pendek -> duǎn)
    Exercise(
        id = "u33_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pendek (benda)",
        sentenceWithBlank = "短 (________)",
        targetHanzi = "短",
        targetPinyin = "duǎn",
        correctAnswer = "duan",
        keyboardKeys = listOf("d", "u", "a", "n", "e", "i", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "短"
    ),

    // 9. Soal 9: Susun Kalimat (Rambut kakak perempuan sangat panjang.)
    Exercise(
        id = "u33_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rambut kakak perempuan tidak pendek, melainkan sangat panjang.",
        targetHanzi = "姐姐 的 头发 不 短 ， 非常 长 。",
        targetPinyin = "Jiějie de tóufa bù duǎn , fēicháng cháng .",
        wordChips = listOf("姐姐:jiějie", "的:de", "头发:tóufa", "不:bù", "短:duǎn", "，:,", "非常:fēicháng", "长:cháng", "。:."),
        correctAnswer = "姐姐,的,头发,不,短,，,非常,长,。",
        audioToSpeak = "姐姐的头发不短，非常长。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Atasan & Pendek)
    Exercise(
        id = "u33_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s1_p2_m10_1", "上衣", "shàngyī", "baju atasan"),
            MatchPairItem("u33_s1_p2_m2", "短", "duǎn", "pendek"),
            MatchPairItem("u33_s1_p2_m3", "暖和", "nuǎnhuo", "hangat"),
            MatchPairItem("u33_s1_p2_m4", "头发", "tóufa", "rambut")
        )
    )
)
