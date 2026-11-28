package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab45Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (出生 -> lahir)
    Exercise(
        id = "u45_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出生",
        targetPinyin = "chūshēng",
        targetTranslation = "lahir",
        correctAnswer = "lahir",
        audioToSpeak = "出生",
        pictureOptions = listOf(
            PictureOption("u45_s3_p1_opt1", "lahir", "", R.drawable.art_child_boy, true),
            PictureOption("u45_s3_p1_opt2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u45_s3_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Bayi kecil lahir di rumah sakit.)
    Exercise(
        id = "u45_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bayi mungil lahir di rumah sakit bersalin.",
        targetHanzi = "小 婴儿 在 妇幼 医院 出生 了 。",
        targetPinyin = "Xiǎo yīng'ér zài fùyòu yīyuàn chūshēng le .",
        wordChips = listOf("小:Xiǎo", "婴儿:yīng'ér", "在:zài", "妇幼:fùyòu", "医院:yīyuàn", "出生:chūshēng", "了:le", "。:."),
        correctAnswer = "小,婴儿,在,妇幼,医院,出生,了,。",
        audioToSpeak = "小婴儿今天清晨在妇幼保健医院健康平安出生。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lahir & Tua)
    Exercise(
        id = "u45_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s3_p1_m1", "出生", "chūshēng", "lahir / terlahir"),
            MatchPairItem("u45_s3_p1_m2", "老", "lǎo", "tua / lanjut usia"),
            MatchPairItem("u45_s3_p1_m3", "婴儿", "yīng'ér", "bayi"),
            MatchPairItem("u45_s3_p1_m4", "岁月", "suìyuè", "masa bertahun-tahun")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (lahir -> chūshēng)
    Exercise(
        id = "u45_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lahir",
        sentenceWithBlank = "出生 (________)",
        targetHanzi = "出生",
        targetPinyin = "chūshēng",
        correctAnswer = "chusheng",
        keyboardKeys = listOf("c", "h", "u", "s", "e", "n", "g", "a", "i", "o", "b", "d"),
        audioToSpeak = "出生"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u45_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang perlahan akan menjadi tua.",
        targetHanzi = "人 都 会 慢慢 变 老 的 。",
        targetPinyin = "Rén dōu huì mànmàn biàn lǎo de .",
        wordChips = listOf("人:Rén", "都:dōu", "会:huì", "慢慢:mànmàn", "变:biàn", "老:lǎo", "的:de", "。:."),
        correctAnswer = "人,都,会,慢慢,变,老,的,。",
        illustrationRes = 0,
        audioToSpeak = "人都会慢慢变老，因此年轻时要养成好生活习惯。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u45_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 年纪 老 了 ， 精神 却 很 好 。",
        targetPinyin = "Yéye niánjì lǎo le , jīngshén què hěn hǎo .",
        targetTranslation = "Kakek sudah lanjut usia, tetapi semangatnya sangat baik.",
        correctAnswer = "Yéye niánjì lǎo le , jīngshén què hěn hǎo .\n爷爷 年纪 老 了 ， 精神 却 很 好 。",
        options = listOf(
            "Yéye niánjì lǎo le , jīngshén què hěn hǎo .\n爷爷 年纪 老 了 ， 精神 却 很 好 。",
            "Nǎinai niánsuì dà le , ěrmù què hěn líng .\n奶奶 年岁 大 了 ， 耳目 却 很 灵 。",
            "Wàigōng suìyuè yōu le , bùlǚ què hěn wěn .\n外公 岁月 悠 了 ， 步履 却 很 稳 。"
        ),
        audioToSpeak = "爷爷年纪老了，精神却很好。"
    ),

    // 7. Soal 7: Pilihan Gambar (老 -> tua / lansia)
    Exercise(
        id = "u45_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老",
        targetPinyin = "lǎo",
        targetTranslation = "tua / lansia",
        correctAnswer = "tua / lansia",
        audioToSpeak = "老",
        pictureOptions = listOf(
            PictureOption("u45_s3_p1_opt7_1", "tua / lansia", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u45_s3_p1_opt7_2", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u45_s3_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (tua -> lǎo)
    Exercise(
        id = "u45_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tua / lanjut usia",
        sentenceWithBlank = "老 (________)",
        targetHanzi = "老",
        targetPinyin = "lǎo",
        correctAnswer = "lao",
        keyboardKeys = listOf("l", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "老"
    ),

    // 9. Soal 9: Susun Kalimat (Dia lahir dan besar di Beijing.)
    Exercise(
        id = "u45_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia lahir dan besar di Beijing.",
        targetHanzi = "他 是 在 北京 出生 长大 的 。",
        targetPinyin = "Tā shì zài Běijīng chūshēng zhǎngdà de .",
        wordChips = listOf("他:Tā", "是:shì", "在:zài", "北京:Běijīng", "出生:chūshēng", "长大:zhǎngdà", "的:de", "。:."),
        correctAnswer = "他,是,在,北京,出生,长大,的,。",
        audioToSpeak = "他是在北京出生长大的。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Lahir & Tua)
    Exercise(
        id = "u45_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s3_p1_m10_1", "出生", "chūshēng", "lahir"),
            MatchPairItem("u45_s3_p1_m10_2", "老", "lǎo", "tua"),
            MatchPairItem("u45_s3_p1_m3", "北京", "Běijīng", "Beijing"),
            MatchPairItem("u45_s3_p1_m4", "精神", "jīngshén", "semangat")
        )
    )
)

val bab45Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (年轻 -> muda)
    Exercise(
        id = "u45_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年轻",
        targetPinyin = "niánqīng",
        targetTranslation = "muda",
        correctAnswer = "muda",
        audioToSpeak = "年轻",
        pictureOptions = listOf(
            PictureOption("u45_s3_p2_opt1", "muda", "", R.drawable.art_child_girl, true),
            PictureOption("u45_s3_p2_opt2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u45_s3_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kaum muda harus berani kejar impian.)
    Exercise(
        id = "u45_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kaum muda harus berani mengejar impian.",
        targetHanzi = "年轻 人 要 勇于 追逐 梦想 。",
        targetPinyin = "Niánqīng rén yào yǒngyú zhuīzhú mèngxiǎng .",
        wordChips = listOf("年轻:Niánqīng", "人:rén", "要:yào", "勇于:yǒngyú", "追逐:zhuīzhú", "梦想:mèngxiǎng", "。:."),
        correctAnswer = "年轻,人,要,勇于,追逐,梦想,。",
        audioToSpeak = "年轻人精力充沛，应该勇于去追逐心中的梦想。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Muda & Khusus/Sangat)
    Exercise(
        id = "u45_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s3_p2_m1", "年轻", "niánqīng", "muda / belia"),
            MatchPairItem("u45_s3_p2_m2", "特别", "tèbié", "khusus / sangat"),
            MatchPairItem("u45_s3_p2_m3", "梦想", "mèngxiǎng", "impian"),
            MatchPairItem("u45_s3_p2_m4", "温水", "wēnshuǐ", "air hangat")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (muda -> niánqīng)
    Exercise(
        id = "u45_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "muda",
        sentenceWithBlank = "年轻 (________)",
        targetHanzi = "年轻",
        targetPinyin = "niánqīng",
        correctAnswer = "nianqing",
        keyboardKeys = listOf("n", "i", "a", "q", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "年轻"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u45_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat sakit harus khusus banyak minum air hangat.",
        targetHanzi = "生病 要 特别 注意 多 喝 温水 。",
        targetPinyin = "Shēngbìng yào tèbié zhùyì duō hē wēnshuǐ .",
        wordChips = listOf("生病:Shēngbìng", "要:yào", "特别:tèbié", "注意:zhùyì", "多:duō", "喝:hē", "温水:wēnshuǐ", "。:."),
        correctAnswer = "生病,要,特别,注意,多,喝,温水,。",
        illustrationRes = 0,
        audioToSpeak = "感冒生病的时候需要特别注意多补充温热开水。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u45_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位 医生 非常 年轻 ， 态度 也 好 。",
        targetPinyin = "Zhèwèi yīshēng fēicháng niánqīng , tàidu yě hǎo .",
        targetTranslation = "Dokter ini sangat muda, sikapnya pun sangat baik.",
        correctAnswer = "Zhèwèi yīshēng fēicháng niánqīng , tàidu yě hǎo .\n这位 医生 非常 年轻 ， 态度 也 好 。",
        options = listOf(
            "Zhèwèi yīshēng fēicháng niánqīng , tàidu yě hǎo .\n这位 医生 非常 年轻 ， 态度 也 好 。",
            "Nàwèi hùshi fēicháng wēnróu , zhàogù yě xì .\n那位 护士 非常 温柔 ， 照顾 也 细 。",
            "Zhège zhuānjiā fēicháng yánjǐn , zhěnduàn yě zhǔn .\n这个 专家 非常 严谨 ， 诊断 也 准 。"
        ),
        audioToSpeak = "这位医生非常年轻，态度也好。"
    ),

    // 7. Soal 7: Pilihan Gambar (特别 -> sangat istimewa)
    Exercise(
        id = "u45_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特别",
        targetPinyin = "tèbié",
        targetTranslation = "istimewa",
        correctAnswer = "istimewa",
        audioToSpeak = "特别",
        pictureOptions = listOf(
            PictureOption("u45_s3_p2_opt7_1", "istimewa", "", R.drawable.art_child_boy, true),
            PictureOption("u45_s3_p2_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u45_s3_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (khusus -> tèbié)
    Exercise(
        id = "u45_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "istimewa / sangat",
        sentenceWithBlank = "特别 (________)",
        targetHanzi = "特别",
        targetPinyin = "tèbié",
        correctAnswer = "tebie",
        keyboardKeys = listOf("t", "e", "b", "i", "a", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "特别"
    ),

    // 9. Soal 9: Susun Kalimat (Udara pagi hari ini terasa sangat segar.)
    Exercise(
        id = "u45_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Udara pagi hari ini terasa sangat segar.",
        targetHanzi = "今天 早上 的 空气 显得 特别 清新 。",
        targetPinyin = "Jīntiān zǎoshang de kōngqì xiǎnde tèbié qīngxīn .",
        wordChips = listOf("今天:Jīntiān", "早上:zǎoshang", "的:de", "空气:kōngqì", "显得:xiǎnde", "特别:tèbié", "清新:qīngxīn", "。:."),
        correctAnswer = "今天,早上,的,空气,显得,特别,清新,。",
        audioToSpeak = "今天早上的空气显得特别清新。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Muda & Khusus)
    Exercise(
        id = "u45_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s3_p2_m10_1", "年轻", "niánqīng", "muda"),
            MatchPairItem("u45_s3_p2_m10_2", "特别", "tèbié", "sangat / istimewa"),
            MatchPairItem("u45_s3_p2_m3", "空气", "kōngqì", "udara"),
            MatchPairItem("u45_s3_p2_m4", "清新", "qīngxīn", "segar jernih")
        )
    )
)
