package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab220Stage1Part1Exercises = listOf(
    Exercise(
        id = "u220_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "宇航员在太空站里开展了多项实验",
        targetPinyin = "Yǔhángyuán zài tàikōng zhàn lǐ kāizhǎn le duōxiàng shíyàn",
        targetTranslation = "Astronaut menjalankan berbagai eksperimen di stasiun luar angkasa.",
        dialogueSpeakerText = "周末我们去天文馆用望远镜看星星",
        dialogueSpeakerPinyin = "Zhōumò wǒmen qù tiānwén guǎn yòng wàngyuǎnjìng kàn xīngxing",
        dialogueBlankIsFirst = true,
        wordChips = listOf("多项:duōxiàng", "开展:kāizhǎn", "宇航员:Yǔhángyuán", "实验:shíyàn", "太空:tàikōng", "在:zài", "站:zhàn", "里:lǐ", "了:le"),
        correctAnswer = "宇航员,在,太空,站,里,开展,了,多项,实验",
        audioToSpeak = "宇航员在太空站里开展了多项实验"
    ),
    Exercise(
        id = "u220_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末我们去天文馆用望远镜看星星",
        targetPinyin = "Zhōumò wǒmen qù tiānwén guǎn yòng wàngyuǎnjìng kàn xīngxing",
        targetTranslation = "Akhir pekan kami ke planetarium melihat bintang dengan teleskop.",
        dialogueSpeakerText = "宇航员在太空站里开展了多项实验",
        dialogueSpeakerPinyin = "Yǔhángyuán zài tàikōng zhàn lǐ kāizhǎn le duōxiàng shíyàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:wǒmen", "去:qù", "望远镜:wàngyuǎnjìng", "馆:guǎn", "用:yòng", "星星:xīngxing", "看:kàn", "周末:Zhōumò", "天文:tiānwén"),
        correctAnswer = "周末,我们,去,天文,馆,用,望远镜,看,星星",
        audioToSpeak = "周末我们去天文馆用望远镜看星星"
    ),
    Exercise(
        id = "u220_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "宇航员在太空站里开展了多项实验",
        targetPinyin = "Yǔhángyuán zài tàikōng zhàn lǐ kāizhǎn le duōxiàng shíyàn",
        targetTranslation = "Astronaut menjalankan berbagai eksperimen di stasiun luar angkasa.",
        sentenceWithBlank = "____ 在 太空 站 里 开展 了 多项 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("宇航员:Yǔhángyuán", "实验:shíyàn", "多项:duōxiàng", "开展:kāizhǎn"),
        correctAnswer = "宇航员,实验",
        audioToSpeak = "宇航员在太空站里开展了多项实验"
    ),
    Exercise(
        id = "u220_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末我们去天文馆用望远镜看星星",
        targetPinyin = "Zhōumò wǒmen qù tiānwén guǎn yòng wàngyuǎnjìng kàn xīngxing",
        targetTranslation = "Akhir pekan kami ke planetarium melihat bintang dengan teleskop.",
        sentenceWithBlank = "____ 我们 去 天文 馆 用 望远镜 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "星星:xīngxing", "我们:wǒmen", "去:qù"),
        correctAnswer = "周末,星星",
        audioToSpeak = "周末我们去天文馆用望远镜看星星"
    ),
    Exercise(
        id = "u220_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "太空",
        targetPinyin = "tàikōng",
        targetTranslation = "luar angkasa",
        correctAnswer = "luar angkasa",
        audioToSpeak = "太空",
        pictureOptions = listOf(
            PictureOption("u220_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u220_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u220_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u220_s1_p1_opt1_1", "luar angkasa", "", R.drawable.art_space_rocket, true)
        )
    ),

    Exercise(
        id = "u220_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天文",
        targetPinyin = "tiānwén",
        targetTranslation = "astronomi",
        correctAnswer = "astronomi",
        audioToSpeak = "天文",
        pictureOptions = listOf(
            PictureOption("u220_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u220_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u220_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u220_s1_p1_opt2_1", "astronomi", "", R.drawable.art_space_rocket, true)
        )
    ),

    Exercise(
        id = "u220_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "探索",
        targetPinyin = "tànsuǒ",
        targetTranslation = "mengeksplorasi / menjelajahi",
        correctAnswer = "mengeksplorasi / menjelajahi",
        audioToSpeak = "探索",
        pictureOptions = listOf(
            PictureOption("u220_s1_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u220_s1_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u220_s1_p1_q3_pc1_opt2", "mengeksplorasi / menjelajahi", "", R.drawable.art_search_magnifier, true),
            PictureOption("u220_s1_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u220_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u220_s1_p1_m3_1", "太空", "tàikōng", "luar angkasa"),
            MatchPairItem("u220_s1_p1_m3_2", "天文", "tiānwén", "astronomi"),
            MatchPairItem("u220_s1_p1_m3_3", "探索", "tànsuǒ", "mengeksplorasi / menjelajahi")
        )
    ),

    Exercise(
        id = "u220_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luar angkasa",
        sentenceWithBlank = "太空 (________)",
        targetHanzi = "太空",
        targetPinyin = "tàikōng",
        correctAnswer = "taikong",
        keyboardKeys = listOf("t", "a", "i", "k", "o", "n", "g", "e", "u", "h", "s", "l"),
        audioToSpeak = "太空"
    ),

    Exercise(
        id = "u220_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "astronomi",
        sentenceWithBlank = "天文 (________)",
        targetHanzi = "天文",
        targetPinyin = "tiānwén",
        correctAnswer = "tianwen",
        keyboardKeys = listOf("t", "i", "a", "n", "w", "e", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "天文"
    ),

    Exercise(
        id = "u220_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "宇航员 在 太空 站 里 开展 了 多项 实验",
        targetPinyin = "Yǔhángyuán zài tàikōng zhàn lǐ kāizhǎn le duōxiàng shíyàn",
        targetTranslation = "Astronaut menjalankan berbagai eksperimen di stasiun luar angkasa.",
        correctAnswer = "Astronaut menjalankan berbagai eksperimen di stasiun luar angkasa.",
        audioToSpeak = "宇航员在太空站里开展了多项实验",
        options = listOf(
            "Astronaut menjalankan berbagai eksperimen di stasiun luar angkasa.",
            "Satelit baru ini sudah sukses memasuki orbit yang direncanakan.",
            "Petugas pengelola sedang memeriksa pipa air kompleks.",
            "Demi keselamatan berjalanlah di trotoar yang luas."
        )
    ),

    Exercise(
        id = "u220_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 我们 去 天文 馆 用 望远镜 看 星星",
        targetPinyin = "Zhōumò wǒmen qù tiānwén guǎn yòng wàngyuǎnjìng kàn xīngxing",
        targetTranslation = "Akhir pekan kami ke planetarium melihat bintang dengan teleskop.",
        correctAnswer = "Akhir pekan kami ke planetarium melihat bintang dengan teleskop.",
        illustrationRes = 0,
        audioToSpeak = "周末我们去天文馆用望远镜看星星",
        options = listOf(
            "Akhir pekan kami ke planetarium melihat bintang dengan teleskop.",
            "Demi keselamatan berjalanlah di trotoar yang luas.",
            "Transportasi rel kota membuat perjalanan kerja jauh lebih mudah.",
            "Guru pandai membimbing murid menemukan jawaban sendiri."
        )
    ),

    Exercise(
        id = "u220_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Astronaut menjalankan berbagai eksperimen di stasiun luar angkasa.",
        targetHanzi = "宇航员 在 太空 站 里 开展 了 多项 实验",
        targetPinyin = "Yǔhángyuán zài tàikōng zhàn lǐ kāizhǎn le duōxiàng shíyàn",
        wordChips = listOf("多项:duōxiàng", "开展:kāizhǎn", "宇航员:Yǔhángyuán", "实验:shíyàn", "太空:tàikōng", "在:zài", "站:zhàn", "里:lǐ", "了:le"),
        correctAnswer = "宇航员,在,太空,站,里,开展,了,多项,实验",
        illustrationRes = 0,
        audioToSpeak = "宇航员在太空站里开展了多项实验"
    ),

    Exercise(
        id = "u220_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan kami ke planetarium melihat bintang dengan teleskop.",
        targetHanzi = "周末 我们 去 天文 馆 用 望远镜 看 星星",
        targetPinyin = "Zhōumò wǒmen qù tiānwén guǎn yòng wàngyuǎnjìng kàn xīngxing",
        wordChips = listOf("我们:wǒmen", "去:qù", "望远镜:wàngyuǎnjìng", "馆:guǎn", "用:yòng", "星星:xīngxing", "看:kàn", "周末:Zhōumò", "天文:tiānwén"),
        correctAnswer = "周末,我们,去,天文,馆,用,望远镜,看,星星",
        audioToSpeak = "周末我们去天文馆用望远镜看星星"
    )
)

val bab220Stage1Part2Exercises = listOf(
    Exercise(
        id = "u220_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天文",
        targetPinyin = "tiānwén",
        targetTranslation = "astronomi",
        correctAnswer = "astronomi",
        audioToSpeak = "天文",
        pictureOptions = listOf(
            PictureOption("u220_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u220_s1_p2_opt1_1", "astronomi", "", R.drawable.art_space_rocket, true),
            PictureOption("u220_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u220_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u220_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "探索",
        targetPinyin = "tànsuǒ",
        targetTranslation = "mengeksplorasi / menjelajahi",
        correctAnswer = "mengeksplorasi / menjelajahi",
        audioToSpeak = "探索",
        pictureOptions = listOf(
            PictureOption("u220_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u220_s1_p2_opt2_1", "mengeksplorasi / menjelajahi", "", R.drawable.art_search_magnifier, true),
            PictureOption("u220_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u220_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u220_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "太空",
        targetPinyin = "tàikōng",
        targetTranslation = "luar angkasa",
        correctAnswer = "luar angkasa",
        audioToSpeak = "太空",
        pictureOptions = listOf(
            PictureOption("u220_s1_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u220_s1_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u220_s1_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u220_s1_p2_q3_pc1_opt3", "luar angkasa", "", R.drawable.art_space_rocket, true)
        )
    ),
    Exercise(
        id = "u220_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u220_s1_p2_m3_1", "太空", "tàikōng", "luar angkasa"),
            MatchPairItem("u220_s1_p2_m3_2", "天文", "tiānwén", "astronomi"),
            MatchPairItem("u220_s1_p2_m3_3", "探索", "tànsuǒ", "mengeksplorasi / menjelajahi")
        )
    ),

    Exercise(
        id = "u220_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "astronomi",
        sentenceWithBlank = "天文 (________)",
        targetHanzi = "天文",
        targetPinyin = "tiānwén",
        correctAnswer = "tianwen",
        keyboardKeys = listOf("t", "i", "a", "n", "w", "e", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "天文"
    ),

    Exercise(
        id = "u220_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengeksplorasi / menjelajahi",
        sentenceWithBlank = "探索 (________)",
        targetHanzi = "探索",
        targetPinyin = "tànsuǒ",
        correctAnswer = "tansuo",
        keyboardKeys = listOf("t", "a", "n", "s", "u", "o", "e", "i", "g", "h", "l", "m"),
        audioToSpeak = "探索"
    ),

    Exercise(
        id = "u220_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "人类 从未 停止 对 未知 世界 的 探索",
        targetPinyin = "Rénlèi cóngwèi tíngzhǐ duì wèizhī shìjiè de tànsuǒ",
        targetTranslation = "Manusia tak pernah berhenti menjelajahi dunia yang belum diketahui.",
        correctAnswer = "Manusia tak pernah berhenti menjelajahi dunia yang belum diketahui.",
        audioToSpeak = "人类从未停止对未知世界的探索",
        options = listOf(
            "Manusia tak pernah berhenti menjelajahi dunia yang belum diketahui.",
            "Petugas pengelola sedang memeriksa pipa air kompleks.",
            "Demi keselamatan berjalanlah di trotoar yang luas.",
            "Transportasi rel kota membuat perjalanan kerja jauh lebih mudah."
        )
    ),

    Exercise(
        id = "u220_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小时候 我 的 梦想 就是 飞 上 太空",
        targetPinyin = "Xiǎoshíhou wǒ de mèngxiǎng jiùshì fēi shàng tàikōng",
        targetTranslation = "Waktu kecil mimpiku adalah terbang ke luar angkasa.",
        correctAnswer = "Waktu kecil mimpiku adalah terbang ke luar angkasa.",
        illustrationRes = 0,
        audioToSpeak = "小时候我的梦想就是飞上太空",
        options = listOf(
            "Waktu kecil mimpiku adalah terbang ke luar angkasa.",
            "Transportasi rel kota membuat perjalanan kerja jauh lebih mudah.",
            "Guru pandai membimbing murid menemukan jawaban sendiri.",
            "Setelah tayang dokumenter ini memicu diskusi luas."
        )
    ),

    Exercise(
        id = "u220_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Manusia tak pernah berhenti menjelajahi dunia yang belum diketahui.",
        targetHanzi = "人类 从未 停止 对 未知 世界 的 探索",
        targetPinyin = "Rénlèi cóngwèi tíngzhǐ duì wèizhī shìjiè de tànsuǒ",
        wordChips = listOf("对:duì", "未知:wèizhī", "人类:Rénlèi", "停止:tíngzhǐ", "世界:shìjiè", "从未:cóngwèi", "的:de", "探索:tànsuǒ"),
        correctAnswer = "人类,从未,停止,对,未知,世界,的,探索",
        illustrationRes = 0,
        audioToSpeak = "人类从未停止对未知世界的探索"
    ),

    Exercise(
        id = "u220_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu kecil mimpiku adalah terbang ke luar angkasa.",
        targetHanzi = "小时候 我 的 梦想 就是 飞 上 太空",
        targetPinyin = "Xiǎoshíhou wǒ de mèngxiǎng jiùshì fēi shàng tàikōng",
        wordChips = listOf("我:wǒ", "上:shàng", "就是:jiùshì", "太空:tàikōng", "飞:fēi", "的:de", "小时候:Xiǎoshíhou", "梦想:mèngxiǎng"),
        correctAnswer = "小时候,我,的,梦想,就是,飞,上,太空",
        audioToSpeak = "小时候我的梦想就是飞上太空"
    )
)
