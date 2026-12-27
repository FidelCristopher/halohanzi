package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab184Stage4Part1Exercises = listOf(
    Exercise(
        id = "u184_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "评",
        targetPinyin = "píng",
        targetTranslation = "menilai / mengomentari",
        correctAnswer = "menilai / mengomentari",
        audioToSpeak = "评",
        pictureOptions = listOf(
            PictureOption("u184_s4_p1_opt1_1", "menilai / mengomentari", "", R.drawable.art_edu_notebook, true),
            PictureOption("u184_s4_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u184_s4_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u184_s4_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u184_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "评价",
        targetPinyin = "píngjià",
        targetTranslation = "penilaian / mengevaluasi",
        correctAnswer = "penilaian / mengevaluasi",
        audioToSpeak = "评价",
        pictureOptions = listOf(
            PictureOption("u184_s4_p1_opt2_1", "penilaian / mengevaluasi", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u184_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u184_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u184_s4_p1_opt2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u184_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s4_p1_m3_1", "评", "píng", "menilai / mengomentari"),
            MatchPairItem("u184_s4_p1_m3_2", "评价", "píngjià", "penilaian / mengevaluasi"),
            MatchPairItem("u184_s4_p1_m3_3", "欠", "qiàn", "berutang / kurang"),
            MatchPairItem("u184_s4_p1_m3_4", "缺乏", "quēfá", "kekurangan / minim")
        )
    ),

    Exercise(
        id = "u184_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menilai / mengomentari",
        sentenceWithBlank = "评 (________)",
        targetHanzi = "评",
        targetPinyin = "píng",
        correctAnswer = "ping",
        keyboardKeys = listOf("p", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "评"
    ),

    Exercise(
        id = "u184_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penilaian / mengevaluasi",
        sentenceWithBlank = "评价 (________)",
        targetHanzi = "评价",
        targetPinyin = "píngjià",
        correctAnswer = "pingjia",
        keyboardKeys = listOf("p", "i", "n", "g", "j", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "评价"
    ),

    Exercise(
        id = "u184_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 城市 连续 两 年 被 评 为 最 宜居 城市 。",
        targetPinyin = "Zhè zuò chéngshì liánxù liǎng nián bèi píng wéi zuì yíjū chéngshì .",
        targetTranslation = "Kota ini dua tahun berturut-turut dinilai sebagai kota paling layak huni.",
        correctAnswer = "Kota ini dua tahun berturut-turut dinilai sebagai kota paling layak huni.",
        audioToSpeak = "这座城市连续两年被评为最宜居城市。",
        options = listOf(
            "Kota ini dua tahun berturut-turut dinilai sebagai kota paling layak huni.",
            "Pelanggan memberikan penilaian objektif terhadap layanan kami.",
            "Saya masih berutang satu kali traktir makan siang padamu.",
            "Ia masih agak kurang pengalaman di bidang manajemen proyek."
        )
    ),

    Exercise(
        id = "u184_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 对 这 位 新 老师 的 教学 评价 很 高 。",
        targetPinyin = "Dàjiā duì zhè wèi xīn lǎoshī de jiàoxué píngjià hěn gāo .",
        targetTranslation = "Penilaian semua orang terhadap cara mengajar guru baru ini sangat tinggi.",
        correctAnswer = "Penilaian semua orang terhadap cara mengajar guru baru ini sangat tinggi.",
        illustrationRes = 0,
        audioToSpeak = "大家对这位新老师的教学评价很高。",
        options = listOf(
            "Penilaian semua orang terhadap cara mengajar guru baru ini sangat tinggi.",
            "Para juri sedang menilai karya terbaik tahun ini.",
            "Jangan sampai lupa membayar tagihan yang masih terutang.",
            "Kurang tidur membuat suasana hati mudah buruk."
        )
    ),

    Exercise(
        id = "u184_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia karena prestasinya menonjol dinilai sebagai pekerja teladan.",
        targetHanzi = "他 因为 表现 突出 被 评 为 先进 工作者 。",
        targetPinyin = "Tā yīnwèi biǎoxiàn tūchū bèi píng wéi xiānjìn gōngzuòzhě .",
        wordChips = listOf("他:Tā", "因为:yīnwèi", "表现:biǎoxiàn", "突出:tūchū", "被:bèi", "评:píng", "为:wéi", "先进:xiānjìn", "工作者:gōngzuòzhě", "。:."),
        correctAnswer = "他,因为,表现,突出,被,评,为,先进,工作者,。",
        illustrationRes = 0,
        audioToSpeak = "他因为表现突出被评为先进工作者。"
    ),

    Exercise(
        id = "u184_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita seharusnya mengevaluasi pekerjaan orang lain secara objektif dan adil.",
        targetHanzi = "我们 应该 客观 公正 地 评价 别人 的 工作 。",
        targetPinyin = "Wǒmen yīnggāi kèguān gōngzhèng de píngjià biérén de gōngzuò .",
        wordChips = listOf("我们:Wǒmen", "应该:yīnggāi", "客观:kèguān", "公正:gōngzhèng", "地:de", "评价:píngjià", "别人:biérén", "的:de", "工作:gōngzuò", "。:."),
        correctAnswer = "我们,应该,客观,公正,地,评价,别人,的,工作,。",
        audioToSpeak = "我们应该客观公正地评价别人的工作。"
    ),

    Exercise(
        id = "u184_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah menerima paket, ingat tulis ulasan penilaian untuk penjual.",
        targetHanzi = "收到 快递 后 ， 记得 给 卖家 写 一 个 评价 。",
        targetPinyin = "Shōudào kuàidì hòu , jìde gěi màijiā xiě yí ge píngjià .",
        wordChips = listOf("收到:Shōudào", "快递:kuàidì", "后:hòu", "，:,", "记得:jìde", "给:gěi", "卖家:màijiā", "写:xiě", "一:yí", "个:ge", "评价:píngjià", "。:."),
        correctAnswer = "收到,快递,后,，,记得,给,卖家,写,一,个,评价,。",
        audioToSpeak = "收到快递后，记得给卖家写一个评价。"
    )
)

val bab184Stage4Part2Exercises = listOf(
    Exercise(
        id = "u184_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "欠",
        targetPinyin = "qiàn",
        targetTranslation = "berutang / kurang",
        correctAnswer = "berutang / kurang",
        audioToSpeak = "欠",
        pictureOptions = listOf(
            PictureOption("u184_s4_p2_opt1_1", "berutang / kurang", "", R.drawable.art_mod_wrong, true),
            PictureOption("u184_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u184_s4_p2_opt1_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u184_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u184_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缺乏",
        targetPinyin = "quēfá",
        targetTranslation = "kekurangan / minim",
        correctAnswer = "kekurangan / minim",
        audioToSpeak = "缺乏",
        pictureOptions = listOf(
            PictureOption("u184_s4_p2_opt2_1", "kekurangan / minim", "", R.drawable.art_med_headache, true),
            PictureOption("u184_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u184_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u184_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u184_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s4_p2_m3_1", "评", "píng", "menilai / mengomentari"),
            MatchPairItem("u184_s4_p2_m3_2", "评价", "píngjià", "penilaian / mengevaluasi"),
            MatchPairItem("u184_s4_p2_m3_3", "欠", "qiàn", "berutang / kurang"),
            MatchPairItem("u184_s4_p2_m3_4", "缺乏", "quēfá", "kekurangan / minim")
        )
    ),

    Exercise(
        id = "u184_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berutang / kurang",
        sentenceWithBlank = "欠 (________)",
        targetHanzi = "欠",
        targetPinyin = "qiàn",
        correctAnswer = "qian",
        keyboardKeys = listOf("q", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "欠"
    ),

    Exercise(
        id = "u184_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kekurangan / minim",
        sentenceWithBlank = "缺乏 (________)",
        targetHanzi = "缺乏",
        targetPinyin = "quēfá",
        correctAnswer = "quefa",
        keyboardKeys = listOf("q", "u", "e", "f", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "缺乏"
    ),

    Exercise(
        id = "u184_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "上次 忘 带 钱包 ， 我 还 欠 你 五十 块 钱 呢 。",
        targetPinyin = "Shàngcì wàng dài qiánbāo , wǒ hái qiàn nǐ wǔshí kuài qián ne .",
        targetTranslation = "Waktu lalu lupa bawa dompet, saya masih utang lima puluh yuan padamu lho.",
        correctAnswer = "Waktu lalu lupa bawa dompet, saya masih utang lima puluh yuan padamu lho.",
        audioToSpeak = "上次忘带钱包，我还欠你五十块钱呢。",
        options = listOf(
            "Waktu lalu lupa bawa dompet, saya masih utang lima puluh yuan padamu lho.",
            "Pekerja kantoran sering kurang olahraga karena duduk terlalu lama.",
            "Karya foto ini terpilih sebagai juara oleh dewan juri.",
            "Bagaimana penilaianmu tentang restoran baru di sebelah?"
        )
    ),

    Exercise(
        id = "u184_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "长 时间 缺乏 运动 容易 导致 身体 疲劳 。",
        targetPinyin = "Cháng shíjiān quēfá yùndòng róngyì dǎozhì shēntǐ píláo .",
        targetTranslation = "Kekurangan olahraga dalam waktu lama mudah menyebabkan tubuh lelah.",
        correctAnswer = "Kekurangan olahraga dalam waktu lama mudah menyebabkan tubuh lelah.",
        illustrationRes = 0,
        audioToSpeak = "长时间缺乏运动容易导致身体疲劳。",
        options = listOf(
            "Kekurangan olahraga dalam waktu lama mudah menyebabkan tubuh lelah.",
            "Terima kasih banyak, saya merasa berutang budi padamu.",
            "Penilaian positif dari pelanggan membuat kami makin semangat.",
            "Buku ini dipilih sebagai bacaan rekomendasi bulan ini."
        )
    ),

    Exercise(
        id = "u184_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia bekerja rapi dan tegas, tidak pernah berutang budi pada orang lain.",
        targetHanzi = "他 做事 干净 利落 ， 从 不 欠 别人 人情 。",
        targetPinyin = "Tā zuòshì gānjìng lìluo , cóng bú qiàn biérén rénqíng .",
        wordChips = listOf("他:Tā", "做事:zuòshì", "干净:gānjìng", "利落:lìluo", "，:,", "从:cóng", "不:bú", "欠:qiàn", "别人:biérén", "人情:rénqíng", "。:."),
        correctAnswer = "他,做事,干净,利落,，,从,不,欠,别人,人情,。",
        illustrationRes = 0,
        audioToSpeak = "他做事干净利落，从不欠别人人情。"
    ),

    Exercise(
        id = "u184_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ide rencana ini sangat bagus, hanya kurang detail spesifik.",
        targetHanzi = "这 个 计划 想法 很好 ， 只是 缺乏 具体 细节 。",
        targetPinyin = "Zhè ge jìhuà xiǎngfǎ hěnhǎo , zhǐshì quēfá jùtǐ xìjié .",
        wordChips = listOf("这:Zhè", "个:ge", "计划:jìhuà", "想法:xiǎngfǎ", "很好:hěnhǎo", "，:,", "只是:zhǐshì", "缺乏:quēfá", "具体:jùtǐ", "细节:xìjié", "。:."),
        correctAnswer = "这,个,计划,想法,很好,，,只是,缺乏,具体,细节,。",
        audioToSpeak = "这个计划想法很好，只是缺乏具体细节。"
    ),

    Exercise(
        id = "u184_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan kurang percaya diri, kamu sudah melakukannya dengan sangat hebat!",
        targetHanzi = "不要 缺乏 自信 ， 你 已经 做 得 很 棒 了 ！",
        targetPinyin = "Búyào quēfá zìxìn , nǐ yǐjīng zuò de hěn bàng le !",
        wordChips = listOf("不要:Búyào", "缺乏:quēfá", "自信:zìxìn", "，:,", "你:nǐ", "已经:yǐjīng", "做:zuò", "得:de", "很:hěn", "棒:bàng", "了:le", "！:!"),
        correctAnswer = "不要,缺乏,自信,，,你,已经,做,得,很,棒,了,！",
        audioToSpeak = "不要缺乏自信，你已经做得很棒了！"
    )
)
