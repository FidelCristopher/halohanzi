package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab181Stage1Part1Exercises = listOf(
    Exercise(
        id = "u181_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必",
        targetPinyin = "bì",
        targetTranslation = "pasti / harus",
        correctAnswer = "pasti / harus",
        audioToSpeak = "必",
        pictureOptions = listOf(
            PictureOption("u181_s1_p1_opt1_1", "pasti / harus", "", R.drawable.art_eval_trophy, true),
            PictureOption("u181_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u181_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u181_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u181_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必然",
        targetPinyin = "bìrán",
        targetTranslation = "pasti / tak terelakkan",
        correctAnswer = "pasti / tak terelakkan",
        audioToSpeak = "必然",
        pictureOptions = listOf(
            PictureOption("u181_s1_p1_opt2_1", "pasti / tak terelakkan", "", R.drawable.art_gram_future, true),
            PictureOption("u181_s1_p1_opt2_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u181_s1_p1_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u181_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u181_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s1_p1_m3_1", "必", "bì", "pasti / harus"),
            MatchPairItem("u181_s1_p1_m3_2", "必然", "bìrán", "pasti / tak terelakkan"),
            MatchPairItem("u181_s1_p1_m3_3", "必需", "bìxū", "sangat dibutuhkan / esensial"),
            MatchPairItem("u181_s1_p1_m3_4", "的确", "díquè", "memang / sungguh")
        )
    ),

    Exercise(
        id = "u181_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasti / harus",
        sentenceWithBlank = "必 (________)",
        targetHanzi = "必",
        targetPinyin = "bì",
        correctAnswer = "bi",
        keyboardKeys = listOf("b", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "必"
    ),

    Exercise(
        id = "u181_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasti / tak terelakkan",
        sentenceWithBlank = "必然 (________)",
        targetHanzi = "必然",
        targetPinyin = "bìrán",
        correctAnswer = "biran",
        keyboardKeys = listOf("b", "i", "r", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "必然"
    ),

    Exercise(
        id = "u181_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要 付出 努力 ， 将来 必 有 收获 。",
        targetPinyin = "Zhǐyào fùchū nǔlì , jiānglái bì yǒu shōuhuò .",
        targetTranslation = "Asal mencurahkan usaha, kelak pasti akan ada hasilnya.",
        correctAnswer = "Asal mencurahkan usaha, kelak pasti akan ada hasilnya.",
        audioToSpeak = "只要付出努力，将来必有收获。",
        options = listOf(
            "Asal mencurahkan usaha, kelak pasti akan ada hasilnya.",
            "Perkembangan teknologi pasti membawa perubahan gaya hidup.",
            "Air dan udara bersih sangat dibutuhkan oleh setiap makhluk hidup.",
            "Film dokumenter ini memang sangat layak ditonton."
        )
    ),

    Exercise(
        id = "u181_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "长期 坚持 锻炼 ， 身体 必然 会 越来越 好 。",
        targetPinyin = "Chángqī jiānchí duànliàn , shēntǐ bìrán huì yuèláiyuè hǎo .",
        targetTranslation = "Rutin berolahraga jangka panjang, tubuh pasti akan semakin sehat.",
        correctAnswer = "Rutin berolahraga jangka panjang, tubuh pasti akan semakin sehat.",
        illustrationRes = 0,
        audioToSpeak = "长期坚持锻炼，身体必然会越来越好。",
        options = listOf(
            "Rutin berolahraga jangka panjang, tubuh pasti akan semakin sehat.",
            "Kamu tidak perlu terlalu cemas soal hal kecil itu.",
            "Kami sudah membeli semua kebutuhan pokok untuk berkemah.",
            "Cuaca hari ini memang jauh lebih hangat dari kemarin."
        )
    ),

    Exercise(
        id = "u181_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu tidak perlu sungkan, anggap saja di sini rumah sendiri.",
        targetHanzi = "你 不 必 客气 ， 把 这里 当 自己 家 就 好 。",
        targetPinyin = "Nǐ bú bì kèqi , bǎ zhèlǐ dāng zìjǐ jiā jiù hǎo .",
        wordChips = listOf("你:Nǐ", "不:bú", "必:bì", "客气:kèqi", "，:,", "把:bǎ", "这里:zhèlǐ", "当:dāng", "自己:zìjǐ", "家:jiā", "就:jiù", "好:hǎo", "。:."),
        correctAnswer = "你,不,必,客气,，,把,这里,当,自己,家,就,好,。",
        illustrationRes = 0,
        audioToSpeak = "你不必客气，把这里当自己家就好。"
    ),

    Exercise(
        id = "u181_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ada usaha pasti tak terelakkan ada balasannya.",
        targetHanzi = "有 付出 就 必然 会 有 回报 。",
        targetPinyin = "Yǒu fùchū jiù bìrán huì yǒu huíbào .",
        wordChips = listOf("有:Yǒu", "付出:fùchū", "就:jiù", "必然:bìrán", "会:huì", "有:yǒu", "回报:huíbào", "。:."),
        correctAnswer = "有,付出,就,必然,会,有,回报,。",
        audioToSpeak = "有付出就必然会有回报。"
    ),

    Exercise(
        id = "u181_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Beberapa tempat wisata ini adalah lokasi wajib kunjung di kota ini.",
        targetHanzi = "这 几 个 景点 是 来 这 座 城市 必 去 的 地方 。",
        targetPinyin = "Zhè jǐ ge jǐngdiǎn shì lái zhè zuò chéngshì bì qù de dìfang .",
        wordChips = listOf("这:Zhè", "几:jǐ", "个:ge", "景点:jǐngdiǎn", "是:shì", "来:lái", "这:zhè", "座:zuò", "城市:chéngshì", "必:bì", "去:qù", "的:de", "地方:dìfang", "。:."),
        correctAnswer = "这,几,个,景点,是,来,这,座,城市,必,去,的,地方,。",
        audioToSpeak = "这几个景点是来这座城市必去的地方。"
    )
)

val bab181Stage1Part2Exercises = listOf(
    Exercise(
        id = "u181_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必需",
        targetPinyin = "bìxū",
        targetTranslation = "sangat dibutuhkan / esensial",
        correctAnswer = "sangat dibutuhkan / esensial",
        audioToSpeak = "必需",
        pictureOptions = listOf(
            PictureOption("u181_s1_p2_opt1_1", "sangat dibutuhkan / esensial", "", R.drawable.art_food_water, true),
            PictureOption("u181_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u181_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u181_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u181_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "的确",
        targetPinyin = "díquè",
        targetTranslation = "memang / sungguh",
        correctAnswer = "memang / sungguh",
        audioToSpeak = "的确",
        pictureOptions = listOf(
            PictureOption("u181_s1_p2_opt2_1", "memang / sungguh", "", R.drawable.art_etq_bow, true),
            PictureOption("u181_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u181_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u181_s1_p2_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u181_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s1_p2_m3_1", "必", "bì", "pasti / harus"),
            MatchPairItem("u181_s1_p2_m3_2", "必然", "bìrán", "pasti / tak terelakkan"),
            MatchPairItem("u181_s1_p2_m3_3", "必需", "bìxū", "sangat dibutuhkan / esensial"),
            MatchPairItem("u181_s1_p2_m3_4", "的确", "díquè", "memang / sungguh")
        )
    ),

    Exercise(
        id = "u181_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat dibutuhkan / esensial",
        sentenceWithBlank = "必需 (________)",
        targetHanzi = "必需",
        targetPinyin = "bìxū",
        correctAnswer = "bixu",
        keyboardKeys = listOf("b", "i", "x", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "必需"
    ),

    Exercise(
        id = "u181_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memang / sungguh",
        sentenceWithBlank = "的确 (________)",
        targetHanzi = "的确",
        targetPinyin = "díquè",
        correctAnswer = "dique",
        keyboardKeys = listOf("d", "i", "q", "u", "e", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "的确"
    ),

    Exercise(
        id = "u181_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "阳光 、 空气 和 水 是 生命 必需 的 条件 。",
        targetPinyin = "Yángguāng , kōngqì hé shuǐ shì shēngmìng bìxū de tiáojiàn .",
        targetTranslation = "Sinar matahari, udara, dan air adalah syarat yang sangat dibutuhkan kehidupan.",
        correctAnswer = "Sinar matahari, udara, dan air adalah syarat yang sangat dibutuhkan kehidupan.",
        audioToSpeak = "阳光、空气和水是生命必需的条件。",
        options = listOf(
            "Sinar matahari, udara, dan air adalah syarat yang sangat dibutuhkan kehidupan.",
            "Restoran kecil ini memang masakannya enak dan murah.",
            "Jika terus berlatih, kemajuan pasti akan datang.",
            "Kamu tidak perlu repot-repot mengantar sampai bandara."
        )
    ),

    Exercise(
        id = "u181_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 说 得 对 ， 这 个 办法 的确 更 省 时间 。",
        targetPinyin = "Nǐ shuō de duì , zhè ge bànfǎ díquè gèng shěng shíjiān .",
        targetTranslation = "Kamu benar, cara ini memang lebih hemat waktu.",
        correctAnswer = "Kamu benar, cara ini memang lebih hemat waktu.",
        illustrationRes = 0,
        audioToSpeak = "你说得对，这个办法的确更省时间。",
        options = listOf(
            "Kamu benar, cara ini memang lebih hemat waktu.",
            "Obat-obatan dasar adalah barang esensial saat bepergian jauh.",
            "Keberhasilan tim adalah hasil pasti dari kerja sama erat.",
            "Tidak perlu khawatir, semua berkas sudah lengkap."
        )
    ),

    Exercise(
        id = "u181_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum keluar rumah cek dulu apakah dokumen yang dibutuhkan sudah dibawa semua.",
        targetHanzi = "出门 前 检查 一下 必需 的 证件 都 带 了 吗 。",
        targetPinyin = "Chūmén qián jiǎnchá yíxià bìxū de zhèngjiàn dōu dài le ma .",
        wordChips = listOf("出门:Chūmén", "前:qián", "检查:jiǎnchá", "一下:yíxià", "必需:bìxū", "的:de", "证件:zhèngjiàn", "都:dōu", "带:dài", "了:le", "吗:ma", "。:."),
        correctAnswer = "出门,前,检查,一下,必需,的,证件,都,带,了,吗,。",
        illustrationRes = 0,
        audioToSpeak = "出门前检查一下必需的证件都带了吗。"
    ),

    Exercise(
        id = "u181_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Artikel ini memang ditulis dengan sangat mendalam.",
        targetHanzi = "这 篇 文章 写 得 的确 非常 深刻 。",
        targetPinyin = "Zhè piān wénzhāng xiě de díquè fēicháng shēnkè .",
        wordChips = listOf("这:Zhè", "篇:piān", "文章:wénzhāng", "写:xiě", "得:de", "的确:díquè", "非常:fēicháng", "深刻:shēnkè", "。:."),
        correctAnswer = "这,篇,文章,写,得,的确,非常,深刻,。",
        audioToSpeak = "这篇文章写得的确非常深刻。"
    ),

    Exercise(
        id = "u181_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini di luar memang agak dingin, pakailah baju lebih tebal.",
        targetHanzi = "今天 外面 的确 有点 冷 ， 多 穿 点 吧 。",
        targetPinyin = "Jīntiān wàimiàn díquè yǒudiǎn lěng , duō chuān diǎn ba .",
        wordChips = listOf("今天:Jīntiān", "外面:wàimiàn", "的确:díquè", "有点:yǒudiǎn", "冷:lěng", "，:,", "多:duō", "穿:chuān", "点:diǎn", "吧:ba", "。:."),
        correctAnswer = "今天,外面,的确,有点,冷,，,多,穿,点,吧,。",
        audioToSpeak = "今天外面的确有点冷，多穿点吧。"
    )
)
