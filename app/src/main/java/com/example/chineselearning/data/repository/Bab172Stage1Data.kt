package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab172Stage1Part1Exercises = listOf(
    Exercise(
        id = "u172_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闭幕式",
        targetPinyin = "bìmùshì",
        targetTranslation = "upacara penutupan",
        correctAnswer = "upacara penutupan",
        audioToSpeak = "闭幕式",
        pictureOptions = listOf(
            PictureOption("u172_s1_p1_opt1_1", "upacara penutupan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u172_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u172_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u172_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u172_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "称",
        targetPinyin = "chēng",
        targetTranslation = "menyebut / menimbang",
        correctAnswer = "menyebut / menimbang",
        audioToSpeak = "称",
        pictureOptions = listOf(
            PictureOption("u172_s1_p1_opt2_1", "menyebut / menimbang", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u172_s1_p1_opt2_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u172_s1_p1_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u172_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u172_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s1_p1_m3_1", "闭幕式", "bìmùshì", "upacara penutupan"),
            MatchPairItem("u172_s1_p1_m3_2", "称", "chēng", "menyebut / menimbang"),
            MatchPairItem("u172_s1_p1_m3_3", "传递", "chuándì", "meneruskan / menyampaikan"),
            MatchPairItem("u172_s1_p1_m3_4", "代替", "dàitì", "menggantikan")
        )
    ),

    Exercise(
        id = "u172_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "upacara penutupan",
        sentenceWithBlank = "闭幕式 (________)",
        targetHanzi = "闭幕式",
        targetPinyin = "bìmùshì",
        correctAnswer = "bimushi",
        keyboardKeys = listOf("b", "i", "m", "u", "s", "h", "a", "e", "o", "n", "g", "t"),
        audioToSpeak = "闭幕式"
    ),

    Exercise(
        id = "u172_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyebut / menimbang",
        sentenceWithBlank = "称 (________)",
        targetHanzi = "称",
        targetPinyin = "chēng",
        correctAnswer = "cheng",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "a", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "称"
    ),

    Exercise(
        id = "u172_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明晚 八点 将 举行 电影节 的 闭幕式 。",
        targetPinyin = "Míngwǎn bādiǎn jiāng jǔxíng diànyǐngjié de bìmùshì .",
        targetTranslation = "Besok malam pukul delapan akan digelar upacara penutupan festival film.",
        correctAnswer = "Besok malam pukul delapan akan digelar upacara penutupan festival film.",
        audioToSpeak = "明晚八点将举行电影节的闭幕式。",
        options = listOf(
            "Besok malam pukul delapan akan digelar upacara penutupan festival film.",
            "Penduduk setempat menyebut jalan ini sebagai jalan kuliner.",
            "Surat itu menyampaikan rasa terima kasih yang tulus.",
            "Teknologi baru tidak sepenuhnya bisa menggantikan peran manusia."
        )
    ),

    Exercise(
        id = "u172_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 都 亲切 地 称 他 为 王 老师 。",
        targetPinyin = "Dàjiā dōu qīnqiè de chēng tā wéi Wáng lǎoshī .",
        targetTranslation = "Semua orang dengan akrab menyebutnya Guru Wang.",
        correctAnswer = "Semua orang dengan akrab menyebutnya Guru Wang.",
        illustrationRes = 0,
        audioToSpeak = "大家都亲切地称他为王老师。",
        options = listOf(
            "Semua orang dengan akrab menyebutnya Guru Wang.",
            "Upacara penutupan olahraga itu berlangsung sangat meriah.",
            "Tolong teruskan pesan ini ke rekan sekantor.",
            "Ia menggantikan saya menghadiri rapat sore ini."
        )
    ),

    Exercise(
        id = "u172_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami menonton upacara penutupan pekan olahraga bersama-sama.",
        targetHanzi = "我们 一起 观看 了 运动会 的 闭幕式 。",
        targetPinyin = "Wǒmen yìqǐ guānkàn le yùndònghuì de bìmùshì .",
        wordChips = listOf("我们:Wǒmen", "一起:yìqǐ", "观看:guānkàn", "了:le", "运动会:yùndònghuì", "的:de", "闭幕式:bìmùshì", "。:."),
        correctAnswer = "我们,一起,观看,了,运动会,的,闭幕式,。",
        illustrationRes = 0,
        audioToSpeak = "我们一起观看了运动会的闭幕式。"
    ),

    Exercise(
        id = "u172_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang-orang sering menyebut kota ini sebagai Kota Bunga.",
        targetHanzi = "人们 常 称 这 座 城市 为 花城 。",
        targetPinyin = "Rénmen cháng chēng zhè zuò chéngshì wéi Huāchéng .",
        wordChips = listOf("人们:Rénmen", "常:cháng", "称:chēng", "这:zhè", "座:zuò", "城市:chéngshì", "为:wéi", "花城:Huāchéng", "。:."),
        correctAnswer = "人们,常,称,这,座,城市,为,花城,。",
        audioToSpeak = "人们常称这座城市为花城。"
    ),

    Exercise(
        id = "u172_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pertunjukan seni pada upacara penutupan sangat memukau.",
        targetHanzi = "闭幕式 上 的 文艺 表演 非常 精彩 。",
        targetPinyin = "Bìmùshì shàng de wényì biǎoyǎn fēicháng jīngcǎi .",
        wordChips = listOf("闭幕式:Bìmùshì", "上:shàng", "的:de", "文艺:wényì", "表演:biǎoyǎn", "非常:fēicháng", "精彩:jīngcǎi", "。:."),
        correctAnswer = "闭幕式,上,的,文艺,表演,非常,精彩,。",
        audioToSpeak = "闭幕式上的文艺表演非常精彩。"
    )
)

val bab172Stage1Part2Exercises = listOf(
    Exercise(
        id = "u172_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传递",
        targetPinyin = "chuándì",
        targetTranslation = "meneruskan / menyampaikan",
        correctAnswer = "meneruskan / menyampaikan",
        audioToSpeak = "传递",
        pictureOptions = listOf(
            PictureOption("u172_s1_p2_opt1_1", "meneruskan / menyampaikan", "", R.drawable.art_etq_gift, true),
            PictureOption("u172_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u172_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u172_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u172_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "代替",
        targetPinyin = "dàitì",
        targetTranslation = "menggantikan",
        correctAnswer = "menggantikan",
        audioToSpeak = "代替",
        pictureOptions = listOf(
            PictureOption("u172_s1_p2_opt2_1", "menggantikan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u172_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u172_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u172_s1_p2_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u172_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s1_p2_m3_1", "闭幕式", "bìmùshì", "upacara penutupan"),
            MatchPairItem("u172_s1_p2_m3_2", "称", "chēng", "menyebut / menimbang"),
            MatchPairItem("u172_s1_p2_m3_3", "传递", "chuándì", "meneruskan / menyampaikan"),
            MatchPairItem("u172_s1_p2_m3_4", "代替", "dàitì", "menggantikan")
        )
    ),

    Exercise(
        id = "u172_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meneruskan / menyampaikan",
        sentenceWithBlank = "传递 (________)",
        targetHanzi = "传递",
        targetPinyin = "chuándì",
        correctAnswer = "chuandi",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "d", "i", "e", "o", "g", "s", "t"),
        audioToSpeak = "传递"
    ),

    Exercise(
        id = "u172_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggantikan",
        sentenceWithBlank = "代替 (________)",
        targetHanzi = "代替",
        targetPinyin = "dàitì",
        correctAnswer = "daiti",
        keyboardKeys = listOf("d", "a", "i", "t", "e", "o", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "代替"
    ),

    Exercise(
        id = "u172_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "微笑 能 向 陌生人 传递 善意 和 温暖 。",
        targetPinyin = "Wēixiào néng xiàng mòshēngrén chuándì shànyì hé wēnnuǎn .",
        targetTranslation = "Senyuman bisa menyampaikan kebaikan dan kehangatan kepada orang asing.",
        correctAnswer = "Senyuman bisa menyampaikan kebaikan dan kehangatan kepada orang asing.",
        audioToSpeak = "微笑能向陌生人传递善意和温暖。",
        options = listOf(
            "Senyuman bisa menyampaikan kebaikan dan kehangatan kepada orang asing.",
            "Boleh saya menggantikan dia untuk mengambil paket?",
            "Upacara penutupan akan disiarkan langsung di televisi.",
            "Banyak orang menyebutnya sebagai pakar komunikasi."
        )
    ),

    Exercise(
        id = "u172_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现在 很 多 人 用 手机 支付 代替 现金 。",
        targetPinyin = "Xiànzài hěn duō rén yòng shǒujī zhīfù dàitì xiànjīn .",
        targetTranslation = "Sekarang banyak orang memakai pembayaran ponsel menggantikan uang tunai.",
        correctAnswer = "Sekarang banyak orang memakai pembayaran ponsel menggantikan uang tunai.",
        illustrationRes = 0,
        audioToSpeak = "现在很多人用手机支付代替现金。",
        options = listOf(
            "Sekarang banyak orang memakai pembayaran ponsel menggantikan uang tunai.",
            "Berita penting harus segera diteruskan kepada tim.",
            "Mereka hadir dalam upacara penutupan pameran.",
            "Kota ini disebut sebagai pusat perdagangan modern."
        )
    ),

    Exercise(
        id = "u172_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Informasi bisa diteruskan dengan cepat ke seluruh dunia melalui internet.",
        targetHanzi = "信息 可以 通过 网络 迅速 传递 到 世界 各地 。",
        targetPinyin = "Xìnxī kěyǐ tōngguò wǎngluò xùnsù chuándì dào shìjiè gèdì .",
        wordChips = listOf("信息:Xìnxī", "可以:kěyǐ", "通过:tōngguò", "网络:wǎngluò", "迅速:xùnsù", "传递:chuándì", "到:dào", "世界:shìjiè", "各地:gèdì", "。:."),
        correctAnswer = "信息,可以,通过,网络,迅速,传递,到,世界,各地,。",
        illustrationRes = 0,
        audioToSpeak = "信息可以通过网络迅速传递到世界各地。"
    ),

    Exercise(
        id = "u172_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini saya ada urusan, tolong kamu gantikan saya pergi rapat ya.",
        targetHanzi = "今天 我 有事 ， 请 你 代替 我 去 开会 吧 。",
        targetPinyin = "Jīntiān wǒ yǒushì , qǐng nǐ dàitì wǒ qù kāihuì ba .",
        wordChips = listOf("今天:Jīntiān", "我:wǒ", "有事:yǒushì", "，:,", "请:qǐng", "你:nǐ", "代替:dàitì", "我:wǒ", "去:qù", "开会:kāihuì", "吧:ba", "。:."),
        correctAnswer = "今天,我,有事,，,请,你,代替,我,去,开会,吧,。",
        audioToSpeak = "今天我有事，请你代替我去开会吧。"
    ),

    Exercise(
        id = "u172_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mesin tidak bisa sepenuhnya menggantikan komunikasi antarmanusia.",
        targetHanzi = "机器 无法 完全 代替 人 与 人 之间 的 交流 。",
        targetPinyin = "Jīqì wúfǎ wánquán dàitì rén yǔ rén zhījiān de jiāoliú .",
        wordChips = listOf("机器:Jīqì", "无法:wúfǎ", "完全:wánquán", "代替:dàitì", "人:rén", "与:yǔ", "人:rén", "之间:zhījiān", "的:de", "交流:jiāoliú", "。:."),
        correctAnswer = "机器,无法,完全,代替,人,与,人,之间,的,交流,。",
        audioToSpeak = "机器无法完全代替人与人之间的交流。"
    )
)
