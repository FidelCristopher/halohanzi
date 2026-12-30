package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab216Stage2Part1Exercises = listOf(
    Exercise(
        id = "u216_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "夏天的草原上牛羊成群风景如画",
        targetPinyin = "Xiàtiān de cǎoyuán shàng niúyáng chéngqún fēngjǐng rú huà",
        targetTranslation = "Di padang rumput musim panas ternak bergerombol bagai lukisan.",
        dialogueSpeakerText = "初次去高原旅行要注意预防缺氧",
        dialogueSpeakerPinyin = "Chūcì qù gāoyuán lǚxíng yào zhùyì yùfáng quēyǎng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("风景:fēngjǐng", "牛羊:niúyáng", "画:huà", "上:shàng", "夏天:Xiàtiān", "如:rú", "的:de", "成群:chéngqún", "草原:cǎoyuán"),
        correctAnswer = "夏天,的,草原,上,牛羊,成群,风景,如,画",
        audioToSpeak = "夏天的草原上牛羊成群风景如画"
    ),
    Exercise(
        id = "u216_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "初次去高原旅行要注意预防缺氧",
        targetPinyin = "Chūcì qù gāoyuán lǚxíng yào zhùyì yùfáng quēyǎng",
        targetTranslation = "Pertama kali wisata ke dataran tinggi harus waspada kurang oksigen.",
        dialogueSpeakerText = "夏天的草原上牛羊成群风景如画",
        dialogueSpeakerPinyin = "Xiàtiān de cǎoyuán shàng niúyáng chéngqún fēngjǐng rú huà",
        dialogueBlankIsFirst = false,
        wordChips = listOf("缺氧:quēyǎng", "旅行:lǚxíng", "去:qù", "预防:yùfáng", "高原:gāoyuán", "要:yào", "初次:Chūcì", "注意:zhùyì"),
        correctAnswer = "初次,去,高原,旅行,要,注意,预防,缺氧",
        audioToSpeak = "初次去高原旅行要注意预防缺氧"
    ),
    Exercise(
        id = "u216_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "夏天的草原上牛羊成群风景如画",
        targetPinyin = "Xiàtiān de cǎoyuán shàng niúyáng chéngqún fēngjǐng rú huà",
        targetTranslation = "Di padang rumput musim panas ternak bergerombol bagai lukisan.",
        sentenceWithBlank = "____ 的 草原 上 牛羊 成群 风景 如 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("夏天:Xiàtiān", "画:huà", "风景:fēngjǐng", "牛羊:niúyáng"),
        correctAnswer = "夏天,画",
        audioToSpeak = "夏天的草原上牛羊成群风景如画"
    ),
    Exercise(
        id = "u216_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "初次去高原旅行要注意预防缺氧",
        targetPinyin = "Chūcì qù gāoyuán lǚxíng yào zhùyì yùfáng quēyǎng",
        targetTranslation = "Pertama kali wisata ke dataran tinggi harus waspada kurang oksigen.",
        sentenceWithBlank = "____ 去 高原 旅行 要 注意 预防 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("初次:Chūcì", "缺氧:quēyǎng", "旅行:lǚxíng", "去:qù"),
        correctAnswer = "初次,缺氧",
        audioToSpeak = "初次去高原旅行要注意预防缺氧"
    ),
    Exercise(
        id = "u216_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "草原",
        targetPinyin = "cǎoyuán",
        targetTranslation = "padang rumput",
        correctAnswer = "padang rumput",
        audioToSpeak = "草原",
        pictureOptions = listOf(
            PictureOption("u216_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u216_s2_p1_opt1_1", "padang rumput", "", R.drawable.art_nature_flower, true),
            PictureOption("u216_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u216_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u216_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高原",
        targetPinyin = "gāoyuán",
        targetTranslation = "dataran tinggi",
        correctAnswer = "dataran tinggi",
        audioToSpeak = "高原",
        pictureOptions = listOf(
            PictureOption("u216_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u216_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u216_s2_p1_opt2_1", "dataran tinggi", "", R.drawable.art_body_height, true),
            PictureOption("u216_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u216_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "山坡",
        targetPinyin = "shānpō",
        targetTranslation = "lereng gunung",
        correctAnswer = "lereng gunung",
        audioToSpeak = "山坡",
        pictureOptions = listOf(
            PictureOption("u216_s2_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u216_s2_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u216_s2_p1_q3_pc1_opt4", "lereng gunung", "", R.drawable.art_nature_flower, true),
            PictureOption("u216_s2_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u216_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u216_s2_p1_m3_1", "草原", "cǎoyuán", "padang rumput"),
            MatchPairItem("u216_s2_p1_m3_2", "高原", "gāoyuán", "dataran tinggi"),
            MatchPairItem("u216_s2_p1_m3_3", "山坡", "shānpō", "lereng gunung")
        )
    ),

    Exercise(
        id = "u216_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "padang rumput",
        sentenceWithBlank = "草原 (________)",
        targetHanzi = "草原",
        targetPinyin = "cǎoyuán",
        correctAnswer = "caoyuan",
        keyboardKeys = listOf("c", "a", "o", "y", "u", "n", "e", "i", "g", "h", "s", "t"),
        audioToSpeak = "草原"
    ),

    Exercise(
        id = "u216_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dataran tinggi",
        sentenceWithBlank = "高原 (________)",
        targetHanzi = "高原",
        targetPinyin = "gāoyuán",
        correctAnswer = "gaoyuan",
        keyboardKeys = listOf("g", "a", "o", "y", "u", "n", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "高原"
    ),

    Exercise(
        id = "u216_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 的 草原 上 牛羊 成群 风景 如 画",
        targetPinyin = "Xiàtiān de cǎoyuán shàng niúyáng chéngqún fēngjǐng rú huà",
        targetTranslation = "Di padang rumput musim panas ternak bergerombol bagai lukisan.",
        correctAnswer = "Di padang rumput musim panas ternak bergerombol bagai lukisan.",
        audioToSpeak = "夏天的草原上牛羊成群风景如画",
        options = listOf(
            "Di padang rumput musim panas ternak bergerombol bagai lukisan.",
            "Di lereng gunung musim semi bermekaran bunga persik merah muda.",
            "Saya selalu ingin berkuda di padang rumput luas.",
            "Setelah hujan musim semi matahari hangat menyinari bumi."
        )
    ),

    Exercise(
        id = "u216_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "初次 去 高原 旅行 要 注意 预防 缺氧",
        targetPinyin = "Chūcì qù gāoyuán lǚxíng yào zhùyì yùfáng quēyǎng",
        targetTranslation = "Pertama kali wisata ke dataran tinggi harus waspada kurang oksigen.",
        correctAnswer = "Pertama kali wisata ke dataran tinggi harus waspada kurang oksigen.",
        illustrationRes = 0,
        audioToSpeak = "初次去高原旅行要注意预防缺氧",
        options = listOf(
            "Pertama kali wisata ke dataran tinggi harus waspada kurang oksigen.",
            "Topografi daerah ini didominasi pegunungan dan perbukitan.",
            "Bebatuan di taman geologi nasional ini sangat unik.",
            "Sebelum membangun rel kereta wajib mensurvei kondisi geologi."
        )
    ),

    Exercise(
        id = "u216_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di padang rumput musim panas ternak bergerombol bagai lukisan.",
        targetHanzi = "夏天 的 草原 上 牛羊 成群 风景 如 画",
        targetPinyin = "Xiàtiān de cǎoyuán shàng niúyáng chéngqún fēngjǐng rú huà",
        wordChips = listOf("风景:fēngjǐng", "牛羊:niúyáng", "画:huà", "上:shàng", "夏天:Xiàtiān", "如:rú", "的:de", "成群:chéngqún", "草原:cǎoyuán"),
        correctAnswer = "夏天,的,草原,上,牛羊,成群,风景,如,画",
        illustrationRes = 0,
        audioToSpeak = "夏天的草原上牛羊成群风景如画"
    ),

    Exercise(
        id = "u216_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pertama kali wisata ke dataran tinggi harus waspada kurang oksigen.",
        targetHanzi = "初次 去 高原 旅行 要 注意 预防 缺氧",
        targetPinyin = "Chūcì qù gāoyuán lǚxíng yào zhùyì yùfáng quēyǎng",
        wordChips = listOf("缺氧:quēyǎng", "旅行:lǚxíng", "去:qù", "预防:yùfáng", "高原:gāoyuán", "要:yào", "初次:Chūcì", "注意:zhùyì"),
        correctAnswer = "初次,去,高原,旅行,要,注意,预防,缺氧",
        audioToSpeak = "初次去高原旅行要注意预防缺氧"
    )
)

val bab216Stage2Part2Exercises = listOf(
    Exercise(
        id = "u216_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高原",
        targetPinyin = "gāoyuán",
        targetTranslation = "dataran tinggi",
        correctAnswer = "dataran tinggi",
        audioToSpeak = "高原",
        pictureOptions = listOf(
            PictureOption("u216_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u216_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u216_s2_p2_opt1_1", "dataran tinggi", "", R.drawable.art_body_height, true),
            PictureOption("u216_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u216_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "山坡",
        targetPinyin = "shānpō",
        targetTranslation = "lereng gunung",
        correctAnswer = "lereng gunung",
        audioToSpeak = "山坡",
        pictureOptions = listOf(
            PictureOption("u216_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u216_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u216_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u216_s2_p2_opt2_1", "lereng gunung", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u216_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "草原",
        targetPinyin = "cǎoyuán",
        targetTranslation = "padang rumput",
        correctAnswer = "padang rumput",
        audioToSpeak = "草原",
        pictureOptions = listOf(
            PictureOption("u216_s2_p2_q3_pc1_opt1", "padang rumput", "", R.drawable.art_nature_flower, true),
            PictureOption("u216_s2_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u216_s2_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u216_s2_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u216_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u216_s2_p2_m3_1", "草原", "cǎoyuán", "padang rumput"),
            MatchPairItem("u216_s2_p2_m3_2", "高原", "gāoyuán", "dataran tinggi"),
            MatchPairItem("u216_s2_p2_m3_3", "山坡", "shānpō", "lereng gunung")
        )
    ),

    Exercise(
        id = "u216_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dataran tinggi",
        sentenceWithBlank = "高原 (________)",
        targetHanzi = "高原",
        targetPinyin = "gāoyuán",
        correctAnswer = "gaoyuan",
        keyboardKeys = listOf("g", "a", "o", "y", "u", "n", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "高原"
    ),

    Exercise(
        id = "u216_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lereng gunung",
        sentenceWithBlank = "山坡 (________)",
        targetHanzi = "山坡",
        targetPinyin = "shānpō",
        correctAnswer = "shanpo",
        keyboardKeys = listOf("s", "h", "a", "n", "p", "o", "e", "i", "u", "g", "t", "l"),
        audioToSpeak = "山坡"
    ),

    Exercise(
        id = "u216_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 的 山坡 上 开 满 了 粉色 的 桃花",
        targetPinyin = "Chūntiān de shānpō shàng kāi mǎn le fěnsè de táohuā",
        targetTranslation = "Di lereng gunung musim semi bermekaran bunga persik merah muda.",
        correctAnswer = "Di lereng gunung musim semi bermekaran bunga persik merah muda.",
        audioToSpeak = "春天的山坡上开满了粉色的桃花",
        options = listOf(
            "Di lereng gunung musim semi bermekaran bunga persik merah muda.",
            "Saya selalu ingin berkuda di padang rumput luas.",
            "Setelah hujan musim semi matahari hangat menyinari bumi.",
            "Topografi daerah ini didominasi pegunungan dan perbukitan."
        )
    ),

    Exercise(
        id = "u216_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 一直 想 去 辽阔 的 大 草原 骑马",
        targetPinyin = "Wǒ yìzhí xiǎng qù liáokuò de dà cǎoyuán qímǎ",
        targetTranslation = "Saya selalu ingin berkuda di padang rumput luas.",
        correctAnswer = "Saya selalu ingin berkuda di padang rumput luas.",
        illustrationRes = 0,
        audioToSpeak = "我一直想去辽阔的大草原骑马",
        options = listOf(
            "Saya selalu ingin berkuda di padang rumput luas.",
            "Bebatuan di taman geologi nasional ini sangat unik.",
            "Sebelum membangun rel kereta wajib mensurvei kondisi geologi.",
            "Museum alam memamerkan fosil dinosaurus yang berharga."
        )
    ),

    Exercise(
        id = "u216_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di lereng gunung musim semi bermekaran bunga persik merah muda.",
        targetHanzi = "春天 的 山坡 上 开 满 了 粉色 的 桃花",
        targetPinyin = "Chūntiān de shānpō shàng kāi mǎn le fěnsè de táohuā",
        wordChips = listOf("山坡:shānpō", "上:shàng", "桃花:táohuā", "满:mǎn", "的:de", "春天:Chūntiān", "开:kāi", "的:de", "了:le", "粉色:fěnsè"),
        correctAnswer = "春天,的,山坡,上,开,满,了,粉色,的,桃花",
        illustrationRes = 0,
        audioToSpeak = "春天的山坡上开满了粉色的桃花"
    ),

    Exercise(
        id = "u216_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya selalu ingin berkuda di padang rumput luas.",
        targetHanzi = "我 一直 想 去 辽阔 的 大 草原 骑马",
        targetPinyin = "Wǒ yìzhí xiǎng qù liáokuò de dà cǎoyuán qímǎ",
        wordChips = listOf("大:dà", "去:qù", "我:Wǒ", "辽阔:liáokuò", "的:de", "想:xiǎng", "骑马:qímǎ", "草原:cǎoyuán", "一直:yìzhí"),
        correctAnswer = "我,一直,想,去,辽阔,的,大,草原,骑马",
        audioToSpeak = "我一直想去辽阔的大草原骑马"
    )
)
