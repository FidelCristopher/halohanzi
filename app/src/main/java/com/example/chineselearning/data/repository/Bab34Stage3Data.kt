package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab34Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (筷子 -> sumpit)
    Exercise(
        id = "u34_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "筷子",
        targetPinyin = "kuàizi",
        targetTranslation = "sumpit",
        correctAnswer = "sumpit",
        audioToSpeak = "筷子",
        pictureOptions = listOf(
            PictureOption("u34_s3_p1_opt1", "sumpit", "", R.drawable.art_food_noodles, true),
            PictureOption("u34_s3_p1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u34_s3_p1_opt3", "piring", "", R.drawable.ic_food_baozi, false),
            PictureOption("u34_s3_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Mahasiswa asing belajar pakai sumpit.)
    Exercise(
        id = "u34_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak mahasiswa asing telah belajar menggunakan sumpit makan.",
        targetHanzi = "很多 留学生 都 学会 了 用 筷子 吃饭 。",
        targetPinyin = "Hěnduō liúxuéshēng dōu xuéhuì le yòng kuàizi chīfàn .",
        wordChips = listOf("很多:hěnduō", "留学生:liúxuéshēng", "都:dōu", "学会:xuéhuì", "了:le", "用:yòng", "筷子:kuàizi", "吃饭:chīfàn", "。:."),
        correctAnswer = "很多,留学生,都,学会,了,用,筷子,吃饭,。",
        audioToSpeak = "很多留学生都学会了用筷子吃饭。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sumpit & Mangkuk)
    Exercise(
        id = "u34_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s3_p1_m1", "筷子", "kuàizi", "sumpit"),
            MatchPairItem("u34_s3_p1_m2", "碗", "wǎn", "mangkuk"),
            MatchPairItem("u34_s3_p1_m3", "牛奶", "niúnǎi", "susu"),
            MatchPairItem("u34_s3_p1_m4", "早晨", "zǎochen", "pagi hari")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (sumpit -> kuàizi)
    Exercise(
        id = "u34_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sumpit",
        sentenceWithBlank = "筷子 (________)",
        targetHanzi = "筷子",
        targetPinyin = "kuàizi",
        correctAnswer = "kuaizi",
        keyboardKeys = listOf("k", "u", "a", "i", "z", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "筷子"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u34_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya setiap pagi selalu minum semangkuk susu panas.",
        targetHanzi = "我 每天 早晨 都 要 喝 一 碗 热 牛奶 。",
        targetPinyin = "Wǒ měitiān zǎochen dōu yào hē yì wǎn rè niúnǎi .",
        wordChips = listOf("我:wǒ", "每天:měitiān", "早晨:zǎochen", "都:dōu", "要:yào", "喝:hē", "一:yì", "碗:wǎn", "热:rè", "牛奶:niúnǎi", "。:."),
        correctAnswer = "我,每天,早晨,都,要,喝,一,碗,热,牛奶,。",
        illustrationRes = 0,
        audioToSpeak = "我每天早晨都要喝一碗热牛奶。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u34_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 给 我 一 双 筷子 和 一 个 小 碗 。",
        targetPinyin = "Qǐng gěi wǒ yì shuāng kuàizi hé yí gè xiǎo wǎn .",
        targetTranslation = "Tolong beri saya sepasang sumpit dan sebuah mangkuk kecil.",
        correctAnswer = "Qǐng gěi wǒ yì shuāng kuàizi hé yí gè xiǎo wǎn .\n请 给 我 一 双 筷子 和 一 个 小 碗 。",
        options = listOf(
            "Qǐng gěi wǒ yì shuāng kuàizi hé yí gè xiǎo wǎn .\n请 给 我 一 双 筷子 和 一 个 小 碗 。",
            "Qǐng gěi wǒ yì bǎ sháozi hé yí gè dà pán .\n请 给 我 一 把 勺子 和 一 个 大 盘 。",
            "Qǐng gěi tā yì shuāng kuàizi hé yì bǎ chāzi .\n请 给 他 一 双 筷子 和 一 把 叉子 。"
        ),
        audioToSpeak = "请给我一双筷子和一个小碗。"
    ),

    // 7. Soal 7: Pilihan Gambar (碗 -> mangkuk)
    Exercise(
        id = "u34_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "碗",
        targetPinyin = "wǎn",
        targetTranslation = "mangkuk",
        correctAnswer = "mangkuk",
        audioToSpeak = "碗",
        pictureOptions = listOf(
            PictureOption("u34_s3_p1_opt7_1", "mangkuk", "", R.drawable.art_food_rice, true),
            PictureOption("u34_s3_p1_opt7_2", "sumpit", "", R.drawable.art_food_noodles, false),
            PictureOption("u34_s3_p1_opt7_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u34_s3_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (mangkuk -> wǎn)
    Exercise(
        id = "u34_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mangkuk",
        sentenceWithBlank = "碗 (________)",
        targetHanzi = "碗",
        targetPinyin = "wǎn",
        correctAnswer = "wan",
        keyboardKeys = listOf("w", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "碗"
    ),

    // 9. Soal 9: Susun Kalimat (Dia makan dua mangkuk mie daging sapi.)
    Exercise(
        id = "u34_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia makan dua mangkuk mie daging sapi.",
        targetHanzi = "他 一口气 吃 了 两 碗 牛肉 面 。",
        targetPinyin = "Tā yìkǒuqì chī le liǎng wǎn niúròu miàn .",
        wordChips = listOf("他:tā", "一口气:yìkǒuqì", "吃:chī", "了:le", "两:liǎng", "碗:wǎn", "牛肉:niúròu", "面:miàn", "。:."),
        correctAnswer = "他,一口气,吃,了,两,碗,牛肉,面,。",
        audioToSpeak = "他一口气吃了两碗牛肉面。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Sumpit & Mangkuk)
    Exercise(
        id = "u34_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s3_p1_m10_1", "筷子", "kuàizi", "sumpit"),
            MatchPairItem("u34_s3_p1_m10_2", "碗", "wǎn", "mangkuk"),
            MatchPairItem("u34_s3_p1_m10_3", "留学生", "liúxuéshēng", "mahasiswa asing"),
            MatchPairItem("u34_s3_p1_m10_4", "牛肉面", "niúròumiàn", "mie daging sapi")
        )
    )
)

val bab34Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (勺子 -> sendok)
    Exercise(
        id = "u34_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "勺子",
        targetPinyin = "sháozi",
        targetTranslation = "sendok",
        correctAnswer = "sendok",
        audioToSpeak = "勺子",
        pictureOptions = listOf(
            PictureOption("u34_s3_p2_opt1", "sendok", "", R.drawable.art_food_cup, true),
            PictureOption("u34_s3_p2_opt2", "piring", "", R.drawable.ic_food_baozi, false),
            PictureOption("u34_s3_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u34_s3_p2_opt4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Minum sup bisa pakai sendok di meja.)
    Exercise(
        id = "u34_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketika minum sup bisa memakai sendok kecil di atas meja.",
        targetHanzi = "喝 汤 的 时候 可以 用 桌 上 的 小 勺子 。",
        targetPinyin = "Hē tāng de shíhou kěyǐ yòng zhuō shang de xiǎo sháozi .",
        wordChips = listOf("喝:hē", "汤:tāng", "的:de", "时候:shíhou", "可以:kěyǐ", "用:yòng", "桌:zhuō", "上:shang", "的:de", "小:xiǎo", "勺子:sháozi", "。:."),
        correctAnswer = "喝,汤,的,时候,可以,用,桌,上,的,小,勺子,。",
        audioToSpeak = "喝汤的时候可以用桌上的小勺子。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sendok & Piring)
    Exercise(
        id = "u34_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s3_p2_m1", "勺子", "sháozi", "sendok"),
            MatchPairItem("u34_s3_p2_m2", "盘子", "pánzi", "piring"),
            MatchPairItem("u34_s3_p2_m3", "喝汤", "hētāng", "minum sup"),
            MatchPairItem("u34_s3_p2_m4", "热菜", "rècài", "masakan hangat")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (sendok -> sháozi)
    Exercise(
        id = "u34_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sendok",
        sentenceWithBlank = "勺子 (________)",
        targetHanzi = "勺子",
        targetPinyin = "sháozi",
        correctAnswer = "shaozi",
        keyboardKeys = listOf("s", "h", "a", "o", "z", "i", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "勺子"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u34_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pelayan membawakan piring besar penuh masakan.",
        targetHanzi = "服务员 端 上来 一 个 装 满 菜 的 大 盘子 。",
        targetPinyin = "Fúwùyuán duān shànglái yí gè zhuāng mǎn cài de dà pánzi .",
        wordChips = listOf("服务员:fúwùyuán", "端:duān", "上来:shànglái", "一:yí", "个:gè", "装:zhuāng", "满:mǎn", "菜:cài", "的:de", "大:dà", "盘子:pánzi", "。:."),
        correctAnswer = "服务员,端,上来,一,个,装,满,菜,的,大,盘子,。",
        illustrationRes = 0,
        audioToSpeak = "服务员端上来一个装满菜的大盘子。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u34_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "盘子 里 放 着 三 个 红 苹果 。",
        targetPinyin = "Pánzi lǐ fàng zhe sān gè hóng píngguǒ .",
        targetTranslation = "Di dalam piring ada tiga buah apel merah.",
        correctAnswer = "Pánzi lǐ fàng zhe sān gè hóng píngguǒ .\n盘子 里 放 着 三 个 红 苹果 。",
        options = listOf(
            "Pánzi lǐ fàng zhe sān gè hóng píngguǒ .\n盘子 里 放 着 三 个 红 苹果 。",
            "Pánzi lǐ fàng zhe liǎng gè huáng xiāngjiāo .\n盘子 里 放 着 两 个 黄 香蕉 。",
            "Pánzi lǐ fàng zhe yí kuài tián dàngāo .\n盘子 里 放 着 一 块 甜 蛋糕 。"
        ),
        audioToSpeak = "盘子里放着三个红苹果。"
    ),

    // 7. Soal 7: Pilihan Gambar (盘子 -> piring)
    Exercise(
        id = "u34_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盘子",
        targetPinyin = "pánzi",
        targetTranslation = "piring",
        correctAnswer = "piring",
        audioToSpeak = "盘子",
        pictureOptions = listOf(
            PictureOption("u34_s3_p2_opt7_1", "piring", "", R.drawable.ic_food_baozi, true),
            PictureOption("u34_s3_p2_opt7_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u34_s3_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u34_s3_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (piring -> pánzi)
    Exercise(
        id = "u34_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "piring",
        sentenceWithBlank = "盘子 (________)",
        targetHanzi = "盘子",
        targetPinyin = "pánzi",
        correctAnswer = "panzi",
        keyboardKeys = listOf("p", "a", "n", "z", "i", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "盘子"
    ),

    // 9. Soal 9: Susun Kalimat (Anak kecil suka pakai sendok untuk makan.)
    Exercise(
        id = "u34_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak kecil suka menggunakan sendok untuk makan.",
        targetHanzi = "小 孩子 喜欢 用 小 勺子 吃饭 。",
        targetPinyin = "Xiǎo háizi xǐhuan yòng xiǎo sháozi chīfàn .",
        wordChips = listOf("小:xiǎo", "孩子:háizi", "喜欢:xǐhuan", "用:yòng", "小:xiǎo", "勺子:sháozi", "吃饭:chīfàn", "。:."),
        correctAnswer = "小,孩子,喜欢,用,小,勺子,吃饭,。",
        audioToSpeak = "小孩子喜欢用小勺子吃饭。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Sendok & Piring)
    Exercise(
        id = "u34_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s3_p2_m10_1", "勺子", "sháozi", "sendok"),
            MatchPairItem("u34_s3_p2_m10_2", "盘子", "pánzi", "piring"),
            MatchPairItem("u34_s3_p2_m3", "苹果", "píngguǒ", "apel"),
            MatchPairItem("u34_s3_p2_m4", "端上来", "duān shànglái", "membawakan masakan")
        )
    )
)
