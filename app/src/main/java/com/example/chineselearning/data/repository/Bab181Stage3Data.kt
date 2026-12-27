package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab181Stage3Part1Exercises = listOf(
    Exercise(
        id = "u181_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "简直",
        targetPinyin = "jiǎnzhí",
        targetTranslation = "sungguh / benar-benar",
        correctAnswer = "sungguh / benar-benar",
        audioToSpeak = "简直",
        pictureOptions = listOf(
            PictureOption("u181_s3_p1_opt1_1", "sungguh / benar-benar", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u181_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u181_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u181_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u181_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绝对",
        targetPinyin = "juéduì",
        targetTranslation = "mutlak / sama sekali",
        correctAnswer = "mutlak / sama sekali",
        audioToSpeak = "绝对",
        pictureOptions = listOf(
            PictureOption("u181_s3_p1_opt2_1", "mutlak / sama sekali", "", R.drawable.art_eval_trophy, true),
            PictureOption("u181_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u181_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u181_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u181_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s3_p1_m3_1", "简直", "jiǎnzhí", "sungguh / benar-benar"),
            MatchPairItem("u181_s3_p1_m3_2", "绝对", "juéduì", "mutlak / sama sekali"),
            MatchPairItem("u181_s3_p1_m3_3", "可见", "kějiàn", "terlihat jelas bahwa"),
            MatchPairItem("u181_s3_p1_m3_4", "可靠", "kěkào", "dapat diandalkan")
        )
    ),

    Exercise(
        id = "u181_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sungguh / benar-benar",
        sentenceWithBlank = "简直 (________)",
        targetHanzi = "简直",
        targetPinyin = "jiǎnzhí",
        correctAnswer = "jianzhi",
        keyboardKeys = listOf("j", "i", "a", "n", "z", "h", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "简直"
    ),

    Exercise(
        id = "u181_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mutlak / sama sekali",
        sentenceWithBlank = "绝对 (________)",
        targetHanzi = "绝对",
        targetPinyin = "juéduì",
        correctAnswer = "juedui",
        keyboardKeys = listOf("j", "u", "e", "d", "i", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "绝对"
    ),

    Exercise(
        id = "u181_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 的 风景 美 得 简直 像 画 一样 。",
        targetPinyin = "Zhèlǐ de fēngjǐng měi de jiǎnzhí xiàng huà yíyàng .",
        targetTranslation = "Pemandangan di sini indahnya sungguh seperti lukisan.",
        correctAnswer = "Pemandangan di sini indahnya sungguh seperti lukisan.",
        audioToSpeak = "这里的风景美得简直像画一样。",
        options = listOf(
            "Pemandangan di sini indahnya sungguh seperti lukisan.",
            "Kualitas barang di toko resmi ini mutlak terjamin.",
            "Dari semangatnya, terlihat jelas ia sangat menyukai musik.",
            "Ia adalah rekan kerja yang sangat dapat diandalkan."
        )
    ),

    Exercise(
        id = "u181_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 放心 ， 这 个 秘密 我 绝对 不会 告诉 别人 。",
        targetPinyin = "Qǐng fàngxīn , zhè ge mìmì wǒ juéduì búhuì gàosu biérén .",
        targetTranslation = "Tenang saja, rahasia ini sama sekali tidak akan saya beri tahu orang lain.",
        correctAnswer = "Tenang saja, rahasia ini sama sekali tidak akan saya beri tahu orang lain.",
        illustrationRes = 0,
        audioToSpeak = "请放心，这个秘密我绝对不会告诉别人。",
        options = listOf(
            "Tenang saja, rahasia ini sama sekali tidak akan saya beri tahu orang lain.",
            "Makanan di warung ini benar-benar luar biasa enak.",
            "Terlihat jelas bahwa persiapan mereka sangat matang.",
            "Sumber berita ini sangat akurat dan dapat dipercaya."
        )
    ),

    Exercise(
        id = "u181_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini di luar panasnya benar-benar membuat orang tidak tahan.",
        targetHanzi = "今天 外面 热 得 简直 让 人 受不了 。",
        targetPinyin = "Jīntiān wàimiàn rè de jiǎnzhí ràng rén shòubuliǎo .",
        wordChips = listOf("今天:Jīntiān", "外面:wàimiàn", "热:rè", "得:de", "简直:jiǎnzhí", "让:ràng", "人:rén", "受不了:shòubuliǎo", "。:."),
        correctAnswer = "今天,外面,热,得,简直,让,人,受不了,。",
        illustrationRes = 0,
        audioToSpeak = "今天外面热得简直让人受不了。"
    ),

    Exercise(
        id = "u181_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dunia tidak ada kesempurnaan mutlak, lakukan yang terbaik saja.",
        targetHanzi = "世上 没有 绝对 的 完美 ， 尽力 就 好 。",
        targetPinyin = "Shìshàng méiyǒu juéduì de wánměi , jìnlì jiù hǎo .",
        wordChips = listOf("世上:Shìshàng", "没有:méiyǒu", "绝对:juéduì", "的:de", "完美:wánměi", "，:,", "尽力:jìnlì", "就:jiù", "好:hǎo", "。:."),
        correctAnswer = "世上,没有,绝对,的,完美,，,尽力,就,好,。",
        audioToSpeak = "世上没有绝对的完美，尽力就好。"
    ),

    Exercise(
        id = "u181_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kesempatan kali ini sama sekali tidak boleh dilewatkan.",
        targetHanzi = "这 次 机会 绝对 不能 错过 。",
        targetPinyin = "Zhè cì jīhuì juéduì bùnéng cuòguò .",
        wordChips = listOf("这:Zhè", "次:cì", "机会:jīhuì", "绝对:juéduì", "不能:bùnéng", "错过:cuòguò", "。:."),
        correctAnswer = "这,次,机会,绝对,不能,错过,。",
        audioToSpeak = "这次机会绝对不能错过。"
    )
)

val bab181Stage3Part2Exercises = listOf(
    Exercise(
        id = "u181_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可见",
        targetPinyin = "kějiàn",
        targetTranslation = "terlihat jelas bahwa",
        correctAnswer = "terlihat jelas bahwa",
        audioToSpeak = "可见",
        pictureOptions = listOf(
            PictureOption("u181_s3_p2_opt1_1", "terlihat jelas bahwa", "", R.drawable.art_pos_front, true),
            PictureOption("u181_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u181_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u181_s3_p2_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u181_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可靠",
        targetPinyin = "kěkào",
        targetTranslation = "dapat diandalkan",
        correctAnswer = "dapat diandalkan",
        audioToSpeak = "可靠",
        pictureOptions = listOf(
            PictureOption("u181_s3_p2_opt2_1", "dapat diandalkan", "", R.drawable.art_rel_care, true),
            PictureOption("u181_s3_p2_opt2_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u181_s3_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u181_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u181_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s3_p2_m3_1", "简直", "jiǎnzhí", "sungguh / benar-benar"),
            MatchPairItem("u181_s3_p2_m3_2", "绝对", "juéduì", "mutlak / sama sekali"),
            MatchPairItem("u181_s3_p2_m3_3", "可见", "kějiàn", "terlihat jelas bahwa"),
            MatchPairItem("u181_s3_p2_m3_4", "可靠", "kěkào", "dapat diandalkan")
        )
    ),

    Exercise(
        id = "u181_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terlihat jelas bahwa",
        sentenceWithBlank = "可见 (________)",
        targetHanzi = "可见",
        targetPinyin = "kějiàn",
        correctAnswer = "kejian",
        keyboardKeys = listOf("k", "e", "j", "i", "a", "n", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "可见"
    ),

    Exercise(
        id = "u181_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dapat diandalkan",
        sentenceWithBlank = "可靠 (________)",
        targetHanzi = "可靠",
        targetPinyin = "kěkào",
        correctAnswer = "kekao",
        keyboardKeys = listOf("k", "e", "a", "o", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "可靠"
    ),

    Exercise(
        id = "u181_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "店 门口 排 了 长队 ， 可见 这里 的 菜 很 好吃 。",
        targetPinyin = "Diàn ménkǒu pái le chángduì , kějiàn zhèlǐ de cài hěn hǎochī .",
        targetTranslation = "Di depan kedai antre panjang, terlihat jelas masakan di sini sangat enak.",
        correctAnswer = "Di depan kedai antre panjang, terlihat jelas masakan di sini sangat enak.",
        audioToSpeak = "店门口排了长队，可见这里的菜很好吃。",
        options = listOf(
            "Di depan kedai antre panjang, terlihat jelas masakan di sini sangat enak.",
            "Informasi dari situs resmi jauh lebih dapat diandalkan.",
            "Suara penyanyi itu sungguh merdu sekali.",
            "Saya mutlak setuju dengan usulan yang adil ini."
        )
    ),

    Exercise(
        id = "u181_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 做事 认真 负责 ， 是 个 非常 可靠 的 伙伴 。",
        targetPinyin = "Tā zuòshì rènzhēn fùzé , shì ge fēicháng kěkào de huǒbàn .",
        targetTranslation = "Ia bekerja serius dan bertanggung jawab, adalah rekan yang sangat dapat diandalkan.",
        correctAnswer = "Ia bekerja serius dan bertanggung jawab, adalah rekan yang sangat dapat diandalkan.",
        illustrationRes = 0,
        audioToSpeak = "他做事认真负责，是个非常可靠的伙伴。",
        options = listOf(
            "Ia bekerja serius dan bertanggung jawab, adalah rekan yang sangat dapat diandalkan.",
            "Terlihat jelas bahwa olahraga rutin membawa banyak manfaat.",
            "Hasil karyanya sungguh melampaui harapan semua orang.",
            "Keamanan penumpang adalah prioritas mutlak kami."
        )
    ),

    Exercise(
        id = "u181_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia berlatih dua jam setiap hari, terlihat jelas betapa ia mencintai piano.",
        targetHanzi = "他 每天 练习 两 小时 ， 可见 对 钢琴 多 热爱 。",
        targetPinyin = "Tā měitiān liànxí liǎng xiǎoshí , kějiàn duì gāngqín duō rè'ài .",
        wordChips = listOf("他:Tā", "每天:měitiān", "练习:liànxí", "两:liǎng", "小时:xiǎoshí", "，:,", "可见:kějiàn", "对:duì", "钢琴:gāngqín", "多:duō", "热爱:rè'ài", "。:."),
        correctAnswer = "他,每天,练习,两,小时,，,可见,对,钢琴,多,热爱,。",
        illustrationRes = 0,
        audioToSpeak = "他每天练习两小时，可见对钢琴多热爱。"
    ),

    Exercise(
        id = "u181_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita perlu mengumpulkan lebih banyak data yang nyata dan dapat dipercaya.",
        targetHanzi = "我们 需要 收集 更 多 真实 可靠 的 数据 。",
        targetPinyin = "Wǒmen xūyào shōují gèng duō zhēnshí kěkào de shùjù .",
        wordChips = listOf("我们:Wǒmen", "需要:xūyào", "收集:shōují", "更:gèng", "多:duō", "真实:zhēnshí", "可靠:kěkào", "的:de", "数据:shùjù", "。:."),
        correctAnswer = "我们,需要,收集,更,多,真实,可靠,的,数据,。",
        audioToSpeak = "我们需要收集更多真实可靠的数据。"
    ),

    Exercise(
        id = "u181_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kualitas ponsel ini sangat andal, dipakai tiga tahun belum rusak.",
        targetHanzi = "这 款 手机 的 质量 很 可靠 ， 用 了 三 年 没 坏 。",
        targetPinyin = "Zhè kuǎn shǒujī de zhìliàng hěn kěkào , yòng le sān nián méi huài .",
        wordChips = listOf("这:Zhè", "款:kuǎn", "手机:shǒujī", "的:de", "质量:zhìliàng", "很:hěn", "可靠:kěkào", "，:,", "用:yòng", "了:le", "三:sān", "年:nián", "没:méi", "坏:huài", "。:."),
        correctAnswer = "这,款,手机,的,质量,很,可靠,，,用,了,三,年,没,坏,。",
        audioToSpeak = "这款手机的质量很可靠，用了三年没坏。"
    )
)
