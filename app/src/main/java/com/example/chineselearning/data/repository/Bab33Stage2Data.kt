package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab33Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (裙子 -> rok)
    Exercise(
        id = "u33_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "裙子",
        targetPinyin = "qúnzi",
        targetTranslation = "rok",
        correctAnswer = "rok",
        audioToSpeak = "裙子",
        pictureOptions = listOf(
            PictureOption("u33_s2_p1_opt1", "rok", "", R.drawable.art_cloth_skirt, true),
            PictureOption("u33_s2_p1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u33_s2_p1_opt3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u33_s2_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Adik memakai rok merah.)
    Exercise(
        id = "u33_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik perempuan kecil memakai sebuah rok merah.",
        targetHanzi = "小 妹妹 穿 了 一 条 红 裙子 。",
        targetPinyin = "Xiǎo mèimei chuān le yì tiáo hóng qúnzi .",
        wordChips = listOf("小:xiǎo", "妹妹:mèimei", "穿:chuān", "了:le", "一:yì", "条:tiáo", "红:hóng", "裙子:qúnzi", "。:.", "短裤:duǎnkù"),
        correctAnswer = "小,妹妹,穿,了,一,条,红,裙子,。",
        audioToSpeak = "小妹妹穿了一条红裙子。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Rok & Celana Pendek)
    Exercise(
        id = "u33_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s2_p1_m1", "裙子", "qúnzi", "rok"),
            MatchPairItem("u33_s2_p1_m2", "短裤", "duǎnkù", "celana pendek"),
            MatchPairItem("u33_s2_p1_m3", "夏天", "xiàtiān", "musim panas"),
            MatchPairItem("u33_s2_p1_m4", "凉快", "liángkuai", "sejuk / adem")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (rok -> qúnzi)
    Exercise(
        id = "u33_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rok",
        sentenceWithBlank = "裙子 (________)",
        targetHanzi = "裙子",
        targetPinyin = "qúnzi",
        correctAnswer = "qunzi",
        keyboardKeys = listOf("q", "u", "n", "z", "i", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "裙子"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u33_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim panas terik semua orang suka memakai celana pendek.",
        targetHanzi = "炎热 的 夏天 大家 都 喜欢 穿 短裤 。",
        targetPinyin = "Yánrè de xiàtiān dàjiā dōu xǐhuan chuān duǎnkù .",
        wordChips = listOf("炎热:yánrè", "的:de", "夏天:xiàtiān", "大家:dàjiā", "都:dōu", "喜欢:xǐhuan", "穿:chuān", "短裤:duǎnkù", "。:."),
        correctAnswer = "炎热,的,夏天,大家,都,喜欢,穿,短裤,。",
        illustrationRes = 0,
        audioToSpeak = "炎热的夏天大家都喜欢穿短裤。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u33_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 条 黄 裙子 很 适合 你 。",
        targetPinyin = "Zhè tiáo huáng qúnzi hěn shìhé nǐ .",
        targetTranslation = "Rok kuning ini sangat cocok untukmu.",
        correctAnswer = "Zhè tiáo huáng qúnzi hěn shìhé nǐ .\n这 条 黄 裙子 很 适合 你 。",
        options = listOf(
            "Zhè tiáo huáng qúnzi hěn shìhé nǐ .\n这 条 黄 裙子 很 适合 你 。",
            "Nà jiàn bái chènshān hěn shìhé tā .\n那 件 白 衬衫 很 适合 他 。",
            "Zhè shuāng hēi píxié hěn shìhé wǒ .\n这 双 黑 皮鞋 很 适合 我 。"
        ),
        audioToSpeak = "这条黄裙子很适合你。"
    ),

    // 7. Soal 7: Pilihan Gambar (短裤 -> celana pendek)
    Exercise(
        id = "u33_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "短裤",
        targetPinyin = "duǎnkù",
        targetTranslation = "celana pendek",
        correctAnswer = "celana pendek",
        audioToSpeak = "短裤",
        pictureOptions = listOf(
            PictureOption("u33_s2_p1_opt7_1", "celana pendek", "", R.drawable.art_cloth_pants, true),
            PictureOption("u33_s2_p1_opt7_2", "baju", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u33_s2_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u33_s2_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (celana pendek -> duǎnkù)
    Exercise(
        id = "u33_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "celana pendek",
        sentenceWithBlank = "短裤 (________)",
        targetHanzi = "短裤",
        targetPinyin = "duǎnkù",
        correctAnswer = "duanku",
        keyboardKeys = listOf("d", "u", "a", "n", "k", "e", "i", "o", "b", "g", "h", "j"),
        audioToSpeak = "短裤"
    ),

    // 9. Soal 9: Susun Kalimat (Di luar panas, ganti pakai celana pendek.)
    Exercise(
        id = "u33_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di luar sangat panas, berganti memakai celana pendek saja.",
        targetHanzi = "外面 很 热 ， 换 上 短裤 吧 。",
        targetPinyin = "Wàimiàn hěn rè , huàn shang duǎnkù ba .",
        wordChips = listOf("外面:wàimiàn", "很:hěn", "热:rè", "，:,", "换:huàn", "上:shang", "短裤:duǎnkù", "吧:ba", "。:."),
        correctAnswer = "外面,很,热,，,换,上,短裤,吧,。",
        audioToSpeak = "外面很热，换上短裤吧。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Rok & Celana Pendek)
    Exercise(
        id = "u33_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s2_p1_m10_1", "裙子", "qúnzi", "rok"),
            MatchPairItem("u33_s2_p1_m10_2", "短裤", "duǎnkù", "celana pendek"),
            MatchPairItem("u33_s2_p1_m10_3", "换上", "huàn shang", "berganti memakai"),
            MatchPairItem("u33_s2_p1_m10_4", "合适", "héshì", "pas / serasi")
        )
    )
)

val bab33Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (合适 -> pas / serasi)
    Exercise(
        id = "u33_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合适",
        targetPinyin = "héshì",
        targetTranslation = "pas / cocok",
        correctAnswer = "pas / cocok",
        audioToSpeak = "合适",
        pictureOptions = listOf(
            PictureOption("u33_s2_p2_opt1", "pas / cocok", "", R.drawable.art_rel_couple, true),
            PictureOption("u33_s2_p2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u33_s2_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u33_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Pakaian ini di badanmu sangat cocok.)
    Exercise(
        id = "u33_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pakaian ini dipakai di badanmu sangat cocok.",
        targetHanzi = "这 件 衣服 穿 在 你 身上 很 合适 。",
        targetPinyin = "Zhè jiàn yīfu chuān zài nǐ shēnshang hěn héshì .",
        wordChips = listOf("这:zhè", "件:jiàn", "衣服:yīfu", "穿:chuān", "在:zài", "你:nǐ", "身上:shēnshang", "很:hěn", "合适:héshì", "。:."),
        correctAnswer = "这,件,衣服,穿,在,你,身上,很,合适,。",
        audioToSpeak = "这件衣服穿在你身上非常合适。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Cocok & Mencoba)
    Exercise(
        id = "u33_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s2_p2_m1", "合适", "héshì", "pas / cocok"),
            MatchPairItem("u33_s2_p2_m2", "试", "shì", "mencoba"),
            MatchPairItem("u33_s2_p2_m3", "试穿", "shìchuān", "mencoba pakaian"),
            MatchPairItem("u33_s2_p2_m4", "身上", "shēnshang", "di badan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (cocok -> héshì)
    Exercise(
        id = "u33_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pas / cocok",
        sentenceWithBlank = "合适 (________)",
        targetHanzi = "合适",
        targetPinyin = "héshì",
        correctAnswer = "heshi",
        keyboardKeys = listOf("h", "e", "s", "i", "a", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "合适"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u33_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bolehkah saya mencoba memakai sepasang sepatu itu sebentar?",
        targetHanzi = "请问 我 能 试穿 一下 那 双 鞋 吗 ？",
        targetPinyin = "Qǐngwèn wǒ néng shìchuān yíxià nà shuāng xié ma ?",
        wordChips = listOf("请问:qǐngwèn", "我:wǒ", "能:néng", "试穿:shìchuān", "一下:yíxià", "那:nà", "双:shuāng", "鞋:xié", "吗？:ma?"),
        correctAnswer = "请问,我,能,试穿,一下,那,双,鞋,吗？",
        illustrationRes = 0,
        audioToSpeak = "请问我能试穿一下那双鞋吗？"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u33_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 份 工作 非常 适合 年轻人 。",
        targetPinyin = "Zhè fèn gōngzuò fēicháng shìhé niánqīngrén .",
        targetTranslation = "Pekerjaan ini sangat cocok untuk kalangan muda.",
        correctAnswer = "Zhè fèn gōngzuò fēicháng shìhé niánqīngrén .\n这 份 工作 非常 适合 年轻人 。",
        options = listOf(
            "Zhè fèn gōngzuò fēicháng shìhé niánqīngrén .\n这 份 工作 非常 适合 年轻人 。",
            "Nà fèn gōngzuò fēicháng shìhé lǎoniánrén .\n那 份 工作 非常 适合 老年人 。",
            "Zhè suǒ xuéxiào fēicháng shìhé xiǎopéngyou .\n这 所 学校 非常 适合 小朋友 。"
        ),
        audioToSpeak = "这份工作非常适合年轻人。"
    ),

    // 7. Soal 7: Pilihan Gambar (试 -> mencoba)
    Exercise(
        id = "u33_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "试",
        targetPinyin = "shì",
        targetTranslation = "mencoba",
        correctAnswer = "mencoba",
        audioToSpeak = "试",
        pictureOptions = listOf(
            PictureOption("u33_s2_p2_opt7_1", "mencoba", "", R.drawable.art_cloth_coat, true),
            PictureOption("u33_s2_p2_opt7_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u33_s2_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u33_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (mencoba -> shì)
    Exercise(
        id = "u33_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencoba",
        sentenceWithBlank = "试 (________)",
        targetHanzi = "试",
        targetPinyin = "shì",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "试"
    ),

    // 9. Soal 9: Susun Kalimat (Kamu coba sebentar lihat pas atau tidak.)
    Exercise(
        id = "u33_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu coba sebentar saja, lihat pas atau tidak.",
        targetHanzi = "你 试 一下 ， 看 合适 不 合适 。",
        targetPinyin = "Nǐ shì yíxià , kàn héshì bù héshì .",
        wordChips = listOf("你:nǐ", "试:shì", "一下:yíxià", "，:,", "看:kàn", "合适:héshì", "不:bù", "合适:héshì", "。:."),
        correctAnswer = "你,试,一下,，,看,合适,不,合适,。",
        audioToSpeak = "你试一下，看合适不合适。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Cocok & Mencoba)
    Exercise(
        id = "u33_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s2_p2_m10_1", "合适", "héshì", "pas / cocok"),
            MatchPairItem("u33_s2_p2_m10_2", "试", "shì", "mencoba"),
            MatchPairItem("u33_s2_p2_m10_3", "一下", "yíxià", "sebentar"),
            MatchPairItem("u33_s2_p2_m10_4", "工作", "gōngzuò", "pekerjaan")
        )
    )
)
