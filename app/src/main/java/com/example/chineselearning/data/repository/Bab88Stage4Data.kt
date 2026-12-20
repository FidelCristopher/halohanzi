package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab88Stage4Part1Exercises = listOf(
    Exercise(
        id = "u88_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西红柿",
        targetPinyin = "xīhóngshì",
        targetTranslation = "tomat",
        correctAnswer = "tomat",
        audioToSpeak = "西红柿",
        pictureOptions = listOf(
            PictureOption("u88_s4_p1_opt1_1", "tomat", "", R.drawable.art_nature_flower, true),
            PictureOption("u88_s4_p1_opt1_2", "naik ke atas", "", R.drawable.art_pos_up, false),
            PictureOption("u88_s4_p1_opt1_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u88_s4_p1_opt1_4", "buku mandarin", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u88_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cuci bersih tomat lalu potong-potong dan tumis bersama telur di wajan.",
        targetHanzi = "把 西红柿 洗 干净 切块 ， 然后 放进 锅里 炒 。",
        targetPinyin = "Bǎ xīhóngshì xǐ gānjìng qiēkuài , ránhòu fàngjìn guōlǐ chǎo .",
        wordChips = listOf("把:Bǎ", "西红柿:xīhóngshì", "洗:xǐ", "干净:gānjìng", "切块:qiēkuài", "，:,", "然后:ránhòu", "放进:fàngjìn", "锅里:guōlǐ", "炒:chǎo", "。:."),
        correctAnswer = "把,西红柿,洗,干净,切块,，,然后,放进,锅里,炒,。",
        audioToSpeak = "把西红柿洗干净切块，然后放进锅里炒。"
    ),

    Exercise(
        id = "u88_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s4_p1_m3_1", "西红柿", "xīhóngshì", "tomat"),
            MatchPairItem("u88_s4_p1_m3_2", "鲜", "xiān", "segar / gurih"),
            MatchPairItem("u88_s4_p1_m3_3", "鸡蛋", "jīdàn", "telur ayam"),
            MatchPairItem("u88_s4_p1_m3_4", "海鲜", "hǎixiān", "makanan laut")
        )
    ),

    Exercise(
        id = "u88_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tomat",
        sentenceWithBlank = "西红柿 (________)",
        targetHanzi = "西红柿",
        targetPinyin = "xīhóngshì",
        correctAnswer = "xihongshi",
        keyboardKeys = listOf("x", "i", "h", "o", "n", "g", "s", "a", "e", "u", "b", "d"),
        audioToSpeak = "西红柿"
    ),

    Exercise(
        id = "u88_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sup ikan buatan ayah hari ini rasanya sungguh segar dan gurih.",
        targetHanzi = "爸爸 今天 炖 的 鱼 汤 味道 真 鲜 。",
        targetPinyin = "Bàba jīntiān dùn de yú tāng wèidào zhēn xiān .",
        wordChips = listOf("爸爸:Bàba", "今天:jīntiān", "炖:dùn", "的:de", "鱼:yú", "汤:tāng", "味道:wèidào", "真:zhēn", "鲜:xiān", "。:."),
        correctAnswer = "爸爸,今天,炖,的,鱼,汤,味道,真,鲜,。",
        illustrationRes = 0,
        audioToSpeak = "爸爸今天炖的鱼汤味道真鲜。"
    ),

    Exercise(
        id = "u88_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "西红柿 炒 鸡蛋 是 中国 最 经典 的 家常菜 之一 。",
        targetPinyin = "Xīhóngshì chǎo jīdàn shì Zhōngguó zuì jīngdiǎn de jiāchángcài zhīyī .",
        targetTranslation = "Tumis tomat telur adalah salah satu masakan rumahan paling klasik di Tiongkok.",
        correctAnswer = "Xīhóngshì chǎo jīdàn shì Zhōngguó zuì jīngdiǎn de jiāchángcài zhīyī .\n西红柿 炒 鸡蛋 是 中国 最 经典 的 家常菜 之一 。",
        options = listOf(
            "Xīhóngshì chǎo jīdàn shì Zhōngguó zuì jīngdiǎn de jiāchángcài zhīyī .\n西红柿 炒 鸡蛋 是 中国 最 经典 的 家常菜 之一 。",
            "Tā měi gè zhōumò dōu qù línjū jiā xué zuò miànbāo .\n他 每 个 周末 都 去 邻居 家 学 做 面包 。",
            "Xuéxiào de túshūguǎn jīntiān wǎnshang bādiǎn zhǔnshí guānmén .\n学校 的 图书馆 今天 晚上 八点 准时 关门 。"
        ),
        audioToSpeak = "西红柿炒鸡蛋是中国最经典的家常菜之一。"
    ),

    Exercise(
        id = "u88_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鲜",
        targetPinyin = "xiān",
        targetTranslation = "segar / gurih",
        correctAnswer = "segar / gurih",
        audioToSpeak = "鲜",
        pictureOptions = listOf(
            PictureOption("u88_s4_p1_opt7_1", "segar / gurih", "", R.drawable.art_med_healthy, true),
            PictureOption("u88_s4_p1_opt7_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u88_s4_p1_opt7_3", "tetangga", "", R.drawable.art_rel_neighbor, false),
            PictureOption("u88_s4_p1_opt7_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u88_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "segar / gurih",
        sentenceWithBlank = "鲜 (________)",
        targetHanzi = "鲜",
        targetPinyin = "xiān",
        correctAnswer = "xian",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "g", "b", "c", "d", "h"),
        audioToSpeak = "鲜"
    ),

    Exercise(
        id = "u88_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di pasar pagi hari ini saya membeli banyak udang dan sayur segar.",
        targetHanzi = "早市 上 买 的 鲜 虾 味道 非常 甜美 。",
        targetPinyin = "Zǎoshì shàng mǎi de xiān xiā wèidào fēicháng tiánměi .",
        wordChips = listOf("早市:Zǎoshì", "上:shàng", "买:mǎi", "的:de", "鲜:xiān", "虾:xiā", "味道:wèidào", "非常:fēicháng", "甜美:tiánměi", "。:."),
        correctAnswer = "早市,上,买,的,鲜,虾,味道,非常,甜美,。",
        audioToSpeak = "早市上买的鲜虾味道非常甜美。"
    ),

    Exercise(
        id = "u88_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s4_p1_m10_1", "西红柿", "xīhóngshì", "buah tomat"),
            MatchPairItem("u88_s4_p1_m10_2", "鲜", "xiān", "gurih segar"),
            MatchPairItem("u88_s4_p1_m10_3", "炖", "dùn", "merebus pelan"),
            MatchPairItem("u88_s4_p1_m10_4", "经典", "jīngdiǎn", "klasik")
        )
    )
)

val bab88Stage4Part2Exercises = listOf(
    Exercise(
        id = "u88_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "咸",
        targetPinyin = "xián",
        targetTranslation = "asin",
        correctAnswer = "asin",
        audioToSpeak = "咸",
        pictureOptions = listOf(
            PictureOption("u88_s4_p2_opt1_1", "asin", "", R.drawable.art_food_rice, true),
            PictureOption("u88_s4_p2_opt1_2", "pasangan", "", R.drawable.art_rel_couple, false),
            PictureOption("u88_s4_p2_opt1_3", "keluar", "", R.drawable.art_pos_out, false),
            PictureOption("u88_s4_p2_opt1_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u88_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sup ini sedikit terlalu asin, tambahkan sedikit air hangat agar pas.",
        targetHanzi = "这 碗 汤 有点 咸 ， 加 点 热水 就 刚好 。",
        targetPinyin = "Zhè wǎn tāng yǒudiǎn xián , jiā diǎn rèshuǐ jiù gānghǎo .",
        wordChips = listOf("这:Zhè", "碗:wǎn", "汤:tāng", "有点:yǒudiǎn", "咸:xián", "，:,", "加:jiā", "点:diǎn", "热水:rèshuǐ", "就:jiù", "刚好:gānghǎo", "。:."),
        correctAnswer = "这,碗,汤,有点,咸,，,加,点,热水,就,刚好,。",
        audioToSpeak = "这碗汤有点咸，加点热水就刚好。"
    ),

    Exercise(
        id = "u88_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s4_p2_m3_1", "咸", "xián", "asin"),
            MatchPairItem("u88_s4_p2_m3_2", "香", "xiāng", "harum / wangi"),
            MatchPairItem("u88_s4_p2_m3_3", "香味", "xiāngwèi", "aroma harum"),
            MatchPairItem("u88_s4_p2_m3_4", "刚好", "gānghǎo", "pas / tepat")
        )
    ),

    Exercise(
        id = "u88_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asin",
        sentenceWithBlank = "咸 (________)",
        targetHanzi = "咸",
        targetPinyin = "xián",
        correctAnswer = "xian",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "g", "b", "c", "d", "h"),
        audioToSpeak = "咸"
    ),

    Exercise(
        id = "u88_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nasi goreng yang baru matang di dapur ini aromanya harum sekali.",
        targetHanzi = "厨房 里 刚 炒 好 的 蛋炒饭 闻 起来 真 香 。",
        targetPinyin = "Chúfáng lǐ gāng chǎo hǎo de dànchǎofàn wén qǐlái zhēn xiāng .",
        wordChips = listOf("厨房:Chúfáng", "里:lǐ", "刚:gāng", "炒:chǎo", "好:hǎo", "的:de", "蛋炒饭:dànchǎofàn", "闻:wén", "起来:qǐlái", "真:zhēn", "香:xiāng", "。:."),
        correctAnswer = "厨房,里,刚,炒,好,的,蛋炒饭,闻,起来,真,香,。",
        illustrationRes = 0,
        audioToSpeak = "厨房里刚炒好的蛋炒饭闻起来真香。"
    ),

    Exercise(
        id = "u88_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医生 建议 平时 饮食 不要 太 咸 ， 要 保持 清淡 。",
        targetPinyin = "Yīshēng jiànyì píngshí yǐnshí búyào tài xián , yào bǎochí qīngdàn .",
        targetTranslation = "Dokter menyarankan pola makan sehari-hari jangan terlalu asin dan tetap ringan.",
        correctAnswer = "Yīshēng jiànyì píngshí yǐnshí búyào tài xián , yào bǎochí qīngdàn .\n医生 建议 平时 饮食 不要 太 咸 ， 要 保持 清淡 。",
        options = listOf(
            "Yīshēng jiànyì píngshí yǐnshí búyào tài xián , yào bǎochí qīngdàn .\n医生 建议 平时 饮食 不要 太 咸 ， 要 保持 清淡 。",
            "Jīntiān zǎoshang lǎoshī gěi wǒmen jiǎng le xīn yǔfǎ .\n今天 早上 老师 给 我们 讲 了 新 语法 。",
            "Zhè gè gōngyuán de qiūtiān fēngjǐng tèbié yōuměi mírén .\n这 个 公园 的 秋天 风景 特别 优美 迷人 。"
        ),
        audioToSpeak = "医生建议平时饮食不要太咸，要保持清淡。"
    ),

    Exercise(
        id = "u88_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "香",
        targetPinyin = "xiāng",
        targetTranslation = "harum / wangi",
        correctAnswer = "harum / wangi",
        audioToSpeak = "香",
        pictureOptions = listOf(
            PictureOption("u88_s4_p2_opt7_1", "harum / wangi", "", R.drawable.art_body_nose, true),
            PictureOption("u88_s4_p2_opt7_2", "peduli", "", R.drawable.art_rel_care, false),
            PictureOption("u88_s4_p2_opt7_3", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u88_s4_p2_opt7_4", "wajah", "", R.drawable.art_body_face, false)
        )
    ),

    Exercise(
        id = "u88_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harum / wangi",
        sentenceWithBlank = "香 (________)",
        targetHanzi = "香",
        targetPinyin = "xiāng",
        correctAnswer = "xiang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "b", "c", "d", "h"),
        audioToSpeak = "香"
    ),

    Exercise(
        id = "u88_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teh hijau yang baru diseduh ini aromanya harum menyegarkan.",
        targetHanzi = "刚 泡 好 的 绿茶 喝 起来 又 香 又 甜 。",
        targetPinyin = "Gāng pào hǎo de lǜchá hē qǐlái yòu xiāng yòu tián .",
        wordChips = listOf("刚:Gāng", "泡:pào", "好:hǎo", "的:de", "绿茶:lǜchá", "喝:hē", "起来:qǐlái", "又:yòu", "香:xiāng", "又:yòu", "甜:tián", "。:."),
        correctAnswer = "刚,泡,好,的,绿茶,喝,起来,又,香,又,甜,。",
        audioToSpeak = "刚泡好的绿茶喝起来又香又甜。"
    ),

    Exercise(
        id = "u88_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s4_p2_m10_1", "咸", "xián", "rasa asin"),
            MatchPairItem("u88_s4_p2_m10_2", "香", "xiāng", "harum nikmat"),
            MatchPairItem("u88_s4_p2_m10_3", "蛋炒饭", "dànchǎofàn", "nasi goreng telur"),
            MatchPairItem("u88_s4_p2_m10_4", "绿茶", "lǜchá", "teh hijau")
        )
    )
)
