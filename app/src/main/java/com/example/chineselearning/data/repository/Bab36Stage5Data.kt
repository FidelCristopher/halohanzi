package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab36Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (办 -> mengurus urusan)
    Exercise(
        id = "u36_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办",
        targetPinyin = "bàn",
        targetTranslation = "mengurus",
        correctAnswer = "mengurus",
        audioToSpeak = "办",
        pictureOptions = listOf(
            PictureOption("u36_s5_p1_opt1", "mengurus", "", R.drawable.ic_work_office_building, true),
            PictureOption("u36_s5_p1_opt2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u36_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u36_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Siang ini saya ke bank mengurus kartu.)
    Exercise(
        id = "u36_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Siang hari ini saya ke bank mengurus kartu baru.",
        targetHanzi = "今天 下午 我 去 银行 办 卡 。",
        targetPinyin = "Jīntiān xiàwǔ wǒ qù yínháng bàn kǎ .",
        wordChips = listOf("今天:jīntiān", "下午:xiàwǔ", "我:wǒ", "去:qù", "银行:yínháng", "办:bàn", "卡:kǎ", "。:."),
        correctAnswer = "今天,下午,我,去,银行,办,卡,。",
        audioToSpeak = "今天下午我得去银行办一张新的银行卡。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Mengurus & Solusi)
    Exercise(
        id = "u36_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s5_p1_m1", "办", "bàn", "mengurus"),
            MatchPairItem("u36_s5_p1_m2", "办法", "bànfǎ", "cara / solusi"),
            MatchPairItem("u36_s5_p1_m3", "银行", "yínháng", "bank"),
            MatchPairItem("u36_s5_p1_m4", "商量", "shāngliang", "berdiskusi")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (mengurus -> bàn)
    Exercise(
        id = "u36_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengurus",
        sentenceWithBlank = "办 (________)",
        targetHanzi = "办",
        targetPinyin = "bàn",
        correctAnswer = "ban",
        keyboardKeys = listOf("b", "a", "n", "e", "i", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "办"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u36_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang duduk bersama merundingkan solusi yang baik.",
        targetHanzi = "大家 坐 在 一起 商量 好 办法 。",
        targetPinyin = "Dàjiā zuò zài yìqǐ shāngliang hǎo bànfǎ .",
        wordChips = listOf("大家:dàjiā", "坐:zuò", "在:zài", "一起:yìqǐ", "商量:shāngliang", "好:hǎo", "办法:bànfǎ", "。:."),
        correctAnswer = "大家,坐,在,一起,商量,好,办法,。",
        illustrationRes = 0,
        audioToSpeak = "大家坐在一起商量解决难题的好办法。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u36_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 难题 已经 找到 了 解决 办法 。",
        targetPinyin = "Zhè gè nántí yǐjīng zhǎodào le jiějué bànfǎ .",
        targetTranslation = "Soal sulit ini sudah ditemukan solusi penyelesaiannya.",
        correctAnswer = "Zhè gè nántí yǐjīng zhǎodào le jiějué bànfǎ .\n这 个 难题 已经 找到 了 解决 办法 。",
        options = listOf(
            "Zhè gè nántí yǐjīng zhǎodào le jiějué bànfǎ .\n这 个 难题 已经 找到 了 解决 办法 。",
            "Nà gè yíwèn yǐjīng zhǎodào le míngbai dá'àn .\n那 个 疑问 已经 找到 了 明白 答案 。",
            "Zhè dào shìtí yǐjīng zhǎodào le jiǎnbiàn dá'àn .\n这 道 试题 已经 找到 了 简便 答案 。"
        ),
        audioToSpeak = "这个难题已经找到了解决办法。"
    ),

    // 7. Soal 7: Pilihan Gambar (办法 -> solusi / cara)
    Exercise(
        id = "u36_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办法",
        targetPinyin = "bànfǎ",
        targetTranslation = "solusi / cara",
        correctAnswer = "solusi / cara",
        audioToSpeak = "办法",
        pictureOptions = listOf(
            PictureOption("u36_s5_p1_opt7_1", "solusi / cara", "", R.drawable.art_person_guru, true),
            PictureOption("u36_s5_p1_opt7_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u36_s5_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u36_s5_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (solusi -> bànfǎ)
    Exercise(
        id = "u36_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "solusi / cara",
        sentenceWithBlank = "办法 (________)",
        targetHanzi = "办法",
        targetPinyin = "bànfǎ",
        correctAnswer = "banfa",
        keyboardKeys = listOf("b", "a", "n", "f", "e", "i", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "办法"
    ),

    // 9. Soal 9: Susun Kalimat (Bagaimana cara mengurus paspor ini?)
    Exercise(
        id = "u36_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Paspor ini sebaiknya bagaimana cara mengurusnya ya?",
        targetHanzi = "这个 护照 应该 怎么 去 办 呢 ？",
        targetPinyin = "Zhège hùzhào yīnggāi zěnme qù bàn ne ?",
        wordChips = listOf("这个:zhège", "护照:hùzhào", "应该:yīnggāi", "怎么:zěnme", "去:qù", "办:bàn", "呢:ne", "？:?"),
        correctAnswer = "这个,护照,应该,怎么,去,办,呢,？",
        audioToSpeak = "这个护照应该怎么去办呢？"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Mengurus & Solusi)
    Exercise(
        id = "u36_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s5_p1_m10_1", "办", "bàn", "mengurus"),
            MatchPairItem("u36_s5_p1_m10_2", "办法", "bànfǎ", "solusi / cara"),
            MatchPairItem("u36_s5_p1_m3", "护照", "hùzhào", "paspor"),
            MatchPairItem("u36_s5_p1_m4", "难题", "nántí", "soal sulit")
        )
    )
)

val bab36Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (小心 -> hati-hati)
    Exercise(
        id = "u36_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小心",
        targetPinyin = "xiǎoxīn",
        targetTranslation = "hati-hati",
        correctAnswer = "hati-hati",
        audioToSpeak = "小心",
        pictureOptions = listOf(
            PictureOption("u36_s5_p2_opt1", "hati-hati", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s5_p2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u36_s5_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u36_s5_p2_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Dia tidak sengaja kehilangan dompet.)
    Exercise(
        id = "u36_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia tidak sengaja menghilangkan dompetnya di dalam bus.",
        targetHanzi = "他 不小心 在 车 上 把 钱包 丢 了 。",
        targetPinyin = "Tā bùxiǎoxīn zài chē shang bǎ qiánbāo diū le .",
        wordChips = listOf("他:tā", "不小心:bùxiǎoxīn", "在:zài", "车:chē", "上:shang", "把:bǎ", "钱包:qiánbāo", "丢:diū", "了:le", "。:."),
        correctAnswer = "他,不小心,在,车,上,把,钱包,丢,了,。",
        audioToSpeak = "他不小心在公交车上把自己的钱包弄丢了。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Hilang & Hati-hati)
    Exercise(
        id = "u36_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s5_p2_m1", "丢", "diū", "hilang / kehilangan"),
            MatchPairItem("u36_s5_p2_m2", "小心", "xiǎoxīn", "hati-hati"),
            MatchPairItem("u36_s5_p2_m3", "钱包", "qiánbāo", "dompet"),
            MatchPairItem("u36_s5_p2_m4", "湿滑", "shīhuá", "basah licin")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (hilang -> diū)
    Exercise(
        id = "u36_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hilang / kehilangan",
        sentenceWithBlank = "丢 (________)",
        targetHanzi = "丢",
        targetPinyin = "diū",
        correctAnswer = "diu",
        keyboardKeys = listOf("d", "i", "u", "a", "e", "o", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "丢"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u36_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat hujan lantai licin, berjalan harus hati-hati.",
        targetHanzi = "雨天 地板 很 滑 ， 走路 要 小心 。",
        targetPinyin = "Yǔtiān dìbǎn hěn huá , zǒulù yào xiǎoxīn .",
        wordChips = listOf("雨天:yǔtiān", "地板:dìbǎn", "很:hěn", "滑:huá", "，:,", "走路:zǒulù", "要:yào", "小心:xiǎoxīn", "。:."),
        correctAnswer = "雨天,地板,很,滑,，,走路,要,小心,。",
        illustrationRes = 0,
        audioToSpeak = "下雨天地板很湿滑，走路一定要多加小心。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u36_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小心 一点儿 ， 别 把 杯子 弄 坏 。",
        targetPinyin = "Xiǎoxīn yìdiǎnr , bié bǎ bēizi nòng huài .",
        targetTranslation = "Hati-hati sedikit, jangan sampai merusak cangkir.",
        correctAnswer = "Xiǎoxīn yìdiǎnr , bié bǎ bēizi nòng huài .\n小心 一点儿 ， 别 把 杯子 弄 坏 。",
        options = listOf(
            "Xiǎoxīn yìdiǎnr , bié bǎ bēizi nòng huài .\n小心 一点儿 ， 别 把 杯子 弄 坏 。",
            "Liúshén yìdiǎnr , bié bǎ pánzi nòng suì .\n留神 一点儿 ， 别 把 盘子 弄 碎 。",
            "Jǐnshèn yìdiǎnr , bié bǎ wǎnkuài nòng zāng .\n谨慎 一点儿 ， 别 把 碗筷 弄 脏 。"
        ),
        audioToSpeak = "小心一点儿，别把杯子弄坏。"
    ),

    // 7. Soal 7: Pilihan Gambar (丢 -> hilang / membuang)
    Exercise(
        id = "u36_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丢",
        targetPinyin = "diū",
        targetTranslation = "hilang / membuang",
        correctAnswer = "hilang / membuang",
        audioToSpeak = "丢",
        pictureOptions = listOf(
            PictureOption("u36_s5_p2_opt7_1", "hilang / membuang", "", R.drawable.ic_cloth_bag, true),
            PictureOption("u36_s5_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u36_s5_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u36_s5_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (hati-hati -> xiǎoxīn)
    Exercise(
        id = "u36_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hati-hati",
        sentenceWithBlank = "小心 (________)",
        targetHanzi = "小心",
        targetPinyin = "xiǎoxīn",
        correctAnswer = "xiaoxin",
        keyboardKeys = listOf("x", "i", "a", "o", "n", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "小心"
    ),

    // 9. Soal 9: Susun Kalimat (Kunci rumah saya hilang, tidak bisa buka pintu.)
    Exercise(
        id = "u36_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kunci rumah saya hilang, tidak bisa membuka pintu.",
        targetHanzi = "我家 的 钥匙 丢 了 ， 开 不 了 门 。",
        targetPinyin = "Wǒjiā de yàoshi diū le , kāi bù liǎo mén .",
        wordChips = listOf("我家:wǒjiā", "的:de", "钥匙:yàoshi", "丢:diū", "了:le", "，:,", "开:kāi", "不:bù", "了:liǎo", "门:mén", "。:."),
        correctAnswer = "我家,的,钥匙,丢,了,，,开,不,了,门,。",
        audioToSpeak = "我家的钥匙丢了，开不了门。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Gedung & Fasilitas)
    Exercise(
        id = "u36_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s5_p2_m10_1", "附近", "fùjìn", "dekat / sekitar"),
            MatchPairItem("u36_s5_p2_m10_2", "电梯", "diàntī", "lift"),
            MatchPairItem("u36_s5_p2_m3", "公园", "gōngyuán", "taman"),
            MatchPairItem("u36_s5_p2_m4", "小心", "xiǎoxīn", "hati-hati")
        )
    )
)
