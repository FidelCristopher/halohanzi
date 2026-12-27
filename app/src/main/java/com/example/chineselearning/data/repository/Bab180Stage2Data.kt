package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab180Stage2Part1Exercises = listOf(
    Exercise(
        id = "u180_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朵",
        targetPinyin = "duǒ",
        targetTranslation = "kuntum / gumpal",
        correctAnswer = "kuntum / gumpal",
        audioToSpeak = "朵",
        pictureOptions = listOf(
            PictureOption("u180_s2_p1_opt1_1", "kuntum / gumpal", "", R.drawable.art_nature_flower, true),
            PictureOption("u180_s2_p1_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u180_s2_p1_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u180_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u180_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "副",
        targetPinyin = "fù",
        targetTranslation = "pasang / wakil",
        correctAnswer = "pasang / wakil",
        audioToSpeak = "副",
        pictureOptions = listOf(
            PictureOption("u180_s2_p1_opt2_1", "pasang / wakil", "", R.drawable.art_etq_gift, true),
            PictureOption("u180_s2_p1_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u180_s2_p1_opt2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u180_s2_p1_opt2_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u180_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s2_p1_m3_1", "朵", "duǒ", "kuntum / gumpal"),
            MatchPairItem("u180_s2_p1_m3_2", "副", "fù", "pasang / wakil"),
            MatchPairItem("u180_s2_p1_m3_3", "根", "gēn", "batang / helai / akar"),
            MatchPairItem("u180_s2_p1_m3_4", "行", "háng", "baris / bidang profesi")
        )
    ),

    Exercise(
        id = "u180_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuntum / gumpal",
        sentenceWithBlank = "朵 (________)",
        targetHanzi = "朵",
        targetPinyin = "duǒ",
        correctAnswer = "duo",
        keyboardKeys = listOf("d", "u", "o", "a", "e", "i", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "朵"
    ),

    Exercise(
        id = "u180_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasang / wakil",
        sentenceWithBlank = "副 (________)",
        targetHanzi = "副",
        targetPinyin = "fù",
        correctAnswer = "fu",
        keyboardKeys = listOf("f", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "副"
    ),

    Exercise(
        id = "u180_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "蓝天 上 飘 着 几 朵 雪白 的 云彩 。",
        targetPinyin = "Lántiān shàng piāo zhe jǐ duǒ xuěbái de yúncai .",
        targetTranslation = "Di langit biru melayang beberapa gumpal awan putih bersih.",
        correctAnswer = "Di langit biru melayang beberapa gumpal awan putih bersih.",
        audioToSpeak = "蓝天上飘着几朵雪白的云彩。",
        options = listOf(
            "Di langit biru melayang beberapa gumpal awan putih bersih.",
            "Ia baru saja membeli sepasang kacamata baru di optik.",
            "Tolong ambilkan dua batang pisang dari keranjang buah.",
            "Di tepi jalan tertanam dua baris pohon rindang."
        )
    ),

    Exercise(
        id = "u180_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 刚 配 了 一 副 新 眼镜 ， 看 东西 清楚 多 了 。",
        targetPinyin = "Wǒ gāng pèi le yí fù xīn yǎnjìng , kàn dōngxi qīngchu duō le .",
        targetTranslation = "Saya baru saja membuat sepasang kacamata baru, melihat benda jauh lebih jelas.",
        correctAnswer = "Saya baru saja membuat sepasang kacamata baru, melihat benda jauh lebih jelas.",
        illustrationRes = 0,
        audioToSpeak = "我刚配了一副新眼镜，看东西清楚多了。",
        options = listOf(
            "Saya baru saja membuat sepasang kacamata baru, melihat benda jauh lebih jelas.",
            "Di taman mekar sekuntum bunga mawar merah.",
            "Ada sehelai rambut di bahu jaketmu.",
            "Ia sudah bekerja di bidang perbankan selama sepuluh tahun."
        )
    ),

    Exercise(
        id = "u180_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia memberikan sekuntum bunga anyelir yang indah kepada ibu.",
        targetHanzi = "他 送 给 妈妈 一 朵 漂亮 的 康乃馨 。",
        targetPinyin = "Tā sòng gěi māma yì duǒ piàoliang de kāngnǎixīn .",
        wordChips = listOf("他:Tā", "送:sòng", "给:gěi", "妈妈:māma", "一:yì", "朵:duǒ", "漂亮:piàoliang", "的:de", "康乃馨:kāngnǎixīn", "。:."),
        correctAnswer = "他,送,给,妈妈,一,朵,漂亮,的,康乃馨,。",
        illustrationRes = 0,
        audioToSpeak = "他送给妈妈一朵漂亮的康乃馨。"
    ),

    Exercise(
        id = "u180_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim dingin naik sepeda keluar rumah sebaiknya pakai sepasang sarung tangan.",
        targetHanzi = "冬天 骑车 出门 最好 戴 上 一 副 手套 。",
        targetPinyin = "Dōngtiān qíchē chūmén zuìhǎo dài shàng yí fù shǒutào .",
        wordChips = listOf("冬天:Dōngtiān", "骑车:qíchē", "出门:chūmén", "最好:zuìhǎo", "戴:dài", "上:shàng", "一:yí", "副:fù", "手套:shǒutào", "。:."),
        correctAnswer = "冬天,骑车,出门,最好,戴,上,一,副,手套,。",
        audioToSpeak = "冬天骑车出门最好戴上一副手套。"
    ),

    Exercise(
        id = "u180_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di departemen kami baru datang seorang wakil manajer.",
        targetHanzi = "我们 部门 新 来 了 一 位 副 经理 。",
        targetPinyin = "Wǒmen bùmén xīn lái le yí wèi fù jīnglǐ .",
        wordChips = listOf("我们:Wǒmen", "部门:bùmén", "新:xīn", "来:lái", "了:le", "一:yí", "位:wèi", "副:fù", "经理:jīnglǐ", "。:."),
        correctAnswer = "我们,部门,新,来,了,一,位,副,经理,。",
        audioToSpeak = "我们部门新来了一位副经理。"
    )
)

val bab180Stage2Part2Exercises = listOf(
    Exercise(
        id = "u180_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "根",
        targetPinyin = "gēn",
        targetTranslation = "batang / helai / akar",
        correctAnswer = "batang / helai / akar",
        audioToSpeak = "根",
        pictureOptions = listOf(
            PictureOption("u180_s2_p2_opt1_1", "batang / helai / akar", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u180_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u180_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u180_s2_p2_opt1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u180_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行",
        targetPinyin = "háng",
        targetTranslation = "baris / bidang profesi",
        correctAnswer = "baris / bidang profesi",
        audioToSpeak = "行",
        pictureOptions = listOf(
            PictureOption("u180_s2_p2_opt2_1", "baris / bidang profesi", "", R.drawable.art_edu_classroom, true),
            PictureOption("u180_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u180_s2_p2_opt2_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u180_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u180_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s2_p2_m3_1", "朵", "duǒ", "kuntum / gumpal"),
            MatchPairItem("u180_s2_p2_m3_2", "副", "fù", "pasang / wakil"),
            MatchPairItem("u180_s2_p2_m3_3", "根", "gēn", "batang / helai / akar"),
            MatchPairItem("u180_s2_p2_m3_4", "行", "háng", "baris / bidang profesi")
        )
    ),

    Exercise(
        id = "u180_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "batang / helai / akar",
        sentenceWithBlank = "根 (________)",
        targetHanzi = "根",
        targetPinyin = "gēn",
        correctAnswer = "gen",
        keyboardKeys = listOf("g", "e", "n", "a", "i", "o", "u", "h", "s", "t", "l", "m"),
        audioToSpeak = "根"
    ),

    Exercise(
        id = "u180_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baris / bidang profesi",
        sentenceWithBlank = "行 (________)",
        targetHanzi = "行",
        targetPinyin = "háng",
        correctAnswer = "hang",
        keyboardKeys = listOf("h", "a", "n", "g", "e", "i", "o", "u", "s", "t", "l", "m"),
        audioToSpeak = "行"
    ),

    Exercise(
        id = "u180_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 棵 老树 的 树 根 扎 得 非常 深 。",
        targetPinyin = "Zhè kē lǎoshù de shù gēn zhā de fēicháng shēn .",
        targetTranslation = "Akar pohon tua ini tertanam sangat dalam.",
        correctAnswer = "Akar pohon tua ini tertanam sangat dalam.",
        audioToSpeak = "这棵老树的树根扎得非常深。",
        options = listOf(
            "Akar pohon tua ini tertanam sangat dalam.",
            "Tolong baca kalimat pada baris ketiga halaman ini.",
            "Sekuntum bunga teratai mekar di tengah kolam.",
            "Sepasang sarung tangan ini sangat hangat dipakai."
        )
    ),

    Exercise(
        id = "u180_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 大家 看 屏幕 上 第三 行 的 例子 。",
        targetPinyin = "Qǐng dàjiā kàn píngmù shàng dìsān háng de lìzi .",
        targetTranslation = "Silakan semuanya lihat contoh pada baris ketiga di layar.",
        correctAnswer = "Silakan semuanya lihat contoh pada baris ketiga di layar.",
        illustrationRes = 0,
        audioToSpeak = "请大家看屏幕上第三行的例子。",
        options = listOf(
            "Silakan semuanya lihat contoh pada baris ketiga di layar.",
            "Ia memakan dua batang sosis untuk sarapan.",
            "Awan putih bergumpal-gumpal menghiasi langit sore.",
            "Ia membeli sepasang sumpit kayu yang rapi."
        )
    ),

    Exercise(
        id = "u180_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sarapan makan satu buah pisang dan segelas susu.",
        targetHanzi = "我 早餐 吃 了 一 根 香蕉 和 一 杯 牛奶 。",
        targetPinyin = "Wǒ zǎocān chī le yì gēn xiāngjiāo hé yì bēi niúnǎi .",
        wordChips = listOf("我:Wǒ", "早餐:zǎocān", "吃:chī", "了:le", "一:yì", "根:gēn", "香蕉:xiāngjiāo", "和:hé", "一:yì", "杯:bēi", "牛奶:niúnǎi", "。:."),
        correctAnswer = "我,早餐,吃,了,一,根,香蕉,和,一,杯,牛奶,。",
        illustrationRes = 0,
        audioToSpeak = "我早餐吃了一根香蕉和一杯牛奶。"
    ),

    Exercise(
        id = "u180_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di kedua sisi jalan raya ditanam dua baris pohon yang rapi.",
        targetHanzi = "马路 两边 种 着 两 行 整齐 的 梧桐树 。",
        targetPinyin = "Mǎlù liǎngbiān zhòng zhe liǎng háng zhěngqí de wútóngshù .",
        wordChips = listOf("马路:Mǎlù", "两边:liǎngbiān", "种:zhòng", "着:zhe", "两:liǎng", "行:háng", "整齐:zhěngqí", "的:de", "梧桐树:wútóngshù", "。:."),
        correctAnswer = "马路,两边,种,着,两,行,整齐,的,梧桐树,。",
        audioToSpeak = "马路两边种着两行整齐的梧桐树。"
    ),

    Exercise(
        id = "u180_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pepatah mengatakan, di setiap bidang profesi pasti ada ahlinya.",
        targetHanzi = "俗话说 ， 行行 出 状元 。",
        targetPinyin = "Súhuàshuō , hángháng chū zhuàngyuan .",
        wordChips = listOf("俗话说:Súhuàshuō", "，:,", "行行:hángháng", "出:chū", "状元:zhuàngyuan", "。:."),
        correctAnswer = "俗话说,，,行行,出,状元,。",
        audioToSpeak = "俗话说，行行出状元。"
    )
)
