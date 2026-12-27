package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab173Stage2Part1Exercises = listOf(
    Exercise(
        id = "u173_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美术",
        targetPinyin = "měishù",
        targetTranslation = "seni rupa",
        correctAnswer = "seni rupa",
        audioToSpeak = "美术",
        pictureOptions = listOf(
            PictureOption("u173_s2_p1_opt1_1", "seni rupa", "", R.drawable.art_hobby_painting, true),
            PictureOption("u173_s2_p1_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u173_s2_p1_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u173_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u173_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "魅力",
        targetPinyin = "mèilì",
        targetTranslation = "pesona / daya tarik",
        correctAnswer = "pesona / daya tarik",
        audioToSpeak = "魅力",
        pictureOptions = listOf(
            PictureOption("u173_s2_p1_opt2_1", "pesona / daya tarik", "", R.drawable.art_eval_trophy, true),
            PictureOption("u173_s2_p1_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u173_s2_p1_opt2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u173_s2_p1_opt2_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u173_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s2_p1_m3_1", "美术", "měishù", "seni rupa"),
            MatchPairItem("u173_s2_p1_m3_2", "魅力", "mèilì", "pesona / daya tarik"),
            MatchPairItem("u173_s2_p1_m3_3", "诗", "shī", "puisi"),
            MatchPairItem("u173_s2_p1_m3_4", "缩小", "suōxiǎo", "memperkecil")
        )
    ),

    Exercise(
        id = "u173_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seni rupa",
        sentenceWithBlank = "美术 (________)",
        targetHanzi = "美术",
        targetPinyin = "měishù",
        correctAnswer = "meishu",
        keyboardKeys = listOf("m", "e", "i", "s", "h", "u", "a", "o", "n", "g", "t", "l"),
        audioToSpeak = "美术"
    ),

    Exercise(
        id = "u173_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pesona / daya tarik",
        sentenceWithBlank = "魅力 (________)",
        targetHanzi = "魅力",
        targetPinyin = "mèilì",
        correctAnswer = "meili",
        keyboardKeys = listOf("m", "e", "i", "l", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "魅力"
    ),

    Exercise(
        id = "u173_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "女儿 从小 就 对 美术 表现 出 浓厚 的 兴趣 。",
        targetPinyin = "Nǚ'ér cóngxiǎo jiù duì měishù biǎoxiàn chū nónghòu de xìngqù .",
        targetTranslation = "Putri saya sejak kecil menunjukkan minat yang besar pada seni rupa.",
        correctAnswer = "Putri saya sejak kecil menunjukkan minat yang besar pada seni rupa.",
        audioToSpeak = "女儿从小就对美术表现出浓厚的兴趣。",
        options = listOf(
            "Putri saya sejak kecil menunjukkan minat yang besar pada seni rupa.",
            "Kota tua ini memiliki pesona budaya yang unik.",
            "Guru meminta kami menghafal satu puisi klasik.",
            "Tolong perkecil sedikit ukuran gambar ini."
        )
    ),

    Exercise(
        id = "u173_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "音乐 的 魅力 在于 它 能 跨越 语言 的 障碍 。",
        targetPinyin = "Yīnyuè de mèilì zàiyú tā néng kuàyuè yǔyán de zhàng'ài .",
        targetTranslation = "Pesona musik terletak pada kemampuannya melampaui batas bahasa.",
        correctAnswer = "Pesona musik terletak pada kemampuannya melampaui batas bahasa.",
        illustrationRes = 0,
        audioToSpeak = "音乐的魅力在于它能跨越语言的障碍。",
        options = listOf(
            "Pesona musik terletak pada kemampuannya melampaui batas bahasa.",
            "Museum seni rupa buka setiap hari kecuali Senin.",
            "Puisi pendek ini menggambarkan keindahan musim gugur.",
            "Jarak perbedaan kedua tim semakin mengecil."
        )
    ),

    Exercise(
        id = "u173_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan ini ayo kita pergi ke galeri seni rupa di pusat kota menonton pameran.",
        targetHanzi = "周末 我们 去 市 中心 的 美术馆 看 展览 吧 。",
        targetPinyin = "Zhōumò wǒmen qù shì zhōngxīn de měishùguǎn kàn zhǎnlǎn ba .",
        wordChips = listOf("周末:Zhōumò", "我们:wǒmen", "去:qù", "市:shì", "中心:zhōngxīn", "的:de", "美术馆:měishùguǎn", "看:kàn", "展览:zhǎnlǎn", "吧:ba", "。:."),
        correctAnswer = "周末,我们,去,市,中心,的,美术馆,看,展览,吧,。",
        illustrationRes = 0,
        audioToSpeak = "周末我们去市中心的美术馆看展览吧。"
    ),

    Exercise(
        id = "u173_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aktor ini sangat mempesona di atas panggung.",
        targetHanzi = "这 位 演员 在 舞台 上 非常 有 魅力 。",
        targetPinyin = "Zhè wèi yǎnyuán zài wǔtái shàng fēicháng yǒu mèilì .",
        wordChips = listOf("这:Zhè", "位:wèi", "演员:yǎnyuán", "在:zài", "舞台:wǔtái", "上:shàng", "非常:fēicháng", "有:yǒu", "魅力:mèilì", "。:."),
        correctAnswer = "这,位,演员,在,舞台,上,非常,有,魅力,。",
        audioToSpeak = "这位演员在舞台上非常有魅力。"
    ),

    Exercise(
        id = "u173_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu sekolah pelajaran yang paling ia sukai adalah kelas seni rupa.",
        targetHanzi = "他 上学 时 最 喜欢 的 课 就是 美术 课 。",
        targetPinyin = "Tā shàngxué shí zuì xǐhuan de kè jiùshì měishù kè .",
        wordChips = listOf("他:Tā", "上学:shàngxué", "时:shí", "最:zuì", "喜欢:xǐhuan", "的:de", "课:kè", "就是:jiùshì", "美术:měishù", "课:kè", "。:."),
        correctAnswer = "他,上学,时,最,喜欢,的,课,就是,美术,课,。",
        audioToSpeak = "他上学时最喜欢的课就是美术课。"
    )
)

val bab173Stage2Part2Exercises = listOf(
    Exercise(
        id = "u173_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗",
        targetPinyin = "shī",
        targetTranslation = "puisi",
        correctAnswer = "puisi",
        audioToSpeak = "诗",
        pictureOptions = listOf(
            PictureOption("u173_s2_p2_opt1_1", "puisi", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u173_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u173_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u173_s2_p2_opt1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u173_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缩小",
        targetPinyin = "suōxiǎo",
        targetTranslation = "memperkecil",
        correctAnswer = "memperkecil",
        audioToSpeak = "缩小",
        pictureOptions = listOf(
            PictureOption("u173_s2_p2_opt2_1", "memperkecil", "", R.drawable.art_pos_in, true),
            PictureOption("u173_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u173_s2_p2_opt2_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u173_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u173_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s2_p2_m3_1", "美术", "měishù", "seni rupa"),
            MatchPairItem("u173_s2_p2_m3_2", "魅力", "mèilì", "pesona / daya tarik"),
            MatchPairItem("u173_s2_p2_m3_3", "诗", "shī", "puisi"),
            MatchPairItem("u173_s2_p2_m3_4", "缩小", "suōxiǎo", "memperkecil")
        )
    ),

    Exercise(
        id = "u173_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "puisi",
        sentenceWithBlank = "诗 (________)",
        targetHanzi = "诗",
        targetPinyin = "shī",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "诗"
    ),

    Exercise(
        id = "u173_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperkecil",
        sentenceWithBlank = "缩小 (________)",
        targetHanzi = "缩小",
        targetPinyin = "suōxiǎo",
        correctAnswer = "suoxiao",
        keyboardKeys = listOf("s", "u", "o", "x", "i", "a", "e", "n", "g", "h", "t", "l"),
        audioToSpeak = "缩小"
    ),

    Exercise(
        id = "u173_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 首 诗 语言 简单 ， 却 充满 了 深情 。",
        targetPinyin = "Zhè shǒu shī yǔyán jiǎndān , què chōngmǎn le shēnqíng .",
        targetTranslation = "Puisi ini bahasanya sederhana, tetapi penuh perasaan mendalam.",
        correctAnswer = "Puisi ini bahasanya sederhana, tetapi penuh perasaan mendalam.",
        audioToSpeak = "这首诗语言简单，却充满了深情。",
        options = listOf(
            "Puisi ini bahasanya sederhana, tetapi penuh perasaan mendalam.",
            "Silakan perkecil tampilan peta agar terlihat lebih luas.",
            "Ia mengambil jurusan seni rupa di universitas.",
            "Pesona sastra klasik tetap hidup sampai sekarang."
        )
    ),

    Exercise(
        id = "u173_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 把 这 张 照片 缩小 一点 再 打印 。",
        targetPinyin = "Qǐng bǎ zhè zhāng zhàopiàn suōxiǎo yìdiǎn zài dǎyìn .",
        targetTranslation = "Tolong perkecil sedikit foto ini baru dicetak.",
        correctAnswer = "Tolong perkecil sedikit foto ini baru dicetak.",
        illustrationRes = 0,
        audioToSpeak = "请把这张照片缩小一点再打印。",
        options = listOf(
            "Tolong perkecil sedikit foto ini baru dicetak.",
            "Ia suka menulis puisi di buku catatannya saat hujan.",
            "Pameran seni rupa mahasiswa tahun ini sangat kreatif.",
            "Seni tari tradisional memiliki daya tarik tersendiri."
        )
    ),

    Exercise(
        id = "u173_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat suka membaca puisi karya penyair Dinasti Tang.",
        targetHanzi = "我 很 喜欢 读 唐代 诗人 写 的 诗 。",
        targetPinyin = "Wǒ hěn xǐhuan dú Tángdài shīrén xiě de shī .",
        wordChips = listOf("我:Wǒ", "很:hěn", "喜欢:xǐhuan", "读:dú", "唐代:Tángdài", "诗人:shīrén", "写:xiě", "的:de", "诗:shī", "。:."),
        correctAnswer = "我,很,喜欢,读,唐代,诗人,写,的,诗,。",
        illustrationRes = 0,
        audioToSpeak = "我很喜欢读唐代诗人写的诗。"
    ),

    Exercise(
        id = "u173_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kebijakan ini membantu memperkecil kesenjangan antara kota dan desa.",
        targetHanzi = "这 项 政策 有助于 缩小 城乡 之间 的 差距 。",
        targetPinyin = "Zhè xiàng zhèngcè yǒuzhùyú suōxiǎo chéngxiāng zhījiān de chājù .",
        wordChips = listOf("这:Zhè", "项:xiàng", "政策:zhèngcè", "有助于:yǒuzhùyú", "缩小:suōxiǎo", "城乡:chéngxiāng", "之间:zhījiān", "的:de", "差距:chājù", "。:."),
        correctAnswer = "这,项,政策,有助于,缩小,城乡,之间,的,差距,。",
        audioToSpeak = "这项政策有助于缩小城乡之间的差距。"
    ),

    Exercise(
        id = "u173_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita perlu memperkecil cakupan pencarian agar bisa menemukannya.",
        targetHanzi = "我们 需要 缩小 搜索 范围 才 能 找到 它 。",
        targetPinyin = "Wǒmen xūyào suōxiǎo sōusuǒ fànwéi cái néng zhǎodào tā .",
        wordChips = listOf("我们:Wǒmen", "需要:xūyào", "缩小:suōxiǎo", "搜索:sōusuǒ", "范围:fànwéi", "才:cái", "能:néng", "找到:zhǎodào", "它:tā", "。:."),
        correctAnswer = "我们,需要,缩小,搜索,范围,才,能,找到,它,。",
        audioToSpeak = "我们需要缩小搜索范围才能找到它。"
    )
)
