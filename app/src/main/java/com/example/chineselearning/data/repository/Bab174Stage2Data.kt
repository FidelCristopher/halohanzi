package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab174Stage2Part1Exercises = listOf(
    Exercise(
        id = "u174_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高大",
        targetPinyin = "gāodà",
        targetTranslation = "tinggi besar",
        correctAnswer = "tinggi besar",
        audioToSpeak = "高大",
        pictureOptions = listOf(
            PictureOption("u174_s2_p1_opt1_1", "tinggi besar", "", R.drawable.art_body_height, true),
            PictureOption("u174_s2_p1_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u174_s2_p1_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u174_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u174_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "隔",
        targetPinyin = "gé",
        targetTranslation = "terpisah / berselang",
        correctAnswer = "terpisah / berselang",
        audioToSpeak = "隔",
        pictureOptions = listOf(
            PictureOption("u174_s2_p1_opt2_1", "terpisah / berselang", "", R.drawable.art_pos_front, true),
            PictureOption("u174_s2_p1_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u174_s2_p1_opt2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u174_s2_p1_opt2_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u174_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s2_p1_m3_1", "高大", "gāodà", "tinggi besar"),
            MatchPairItem("u174_s2_p1_m3_2", "隔", "gé", "terpisah / berselang"),
            MatchPairItem("u174_s2_p1_m3_3", "古", "gǔ", "kuno / purba"),
            MatchPairItem("u174_s2_p1_m3_4", "古代", "gǔdài", "zaman kuno")
        )
    ),

    Exercise(
        id = "u174_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tinggi besar",
        sentenceWithBlank = "高大 (________)",
        targetHanzi = "高大",
        targetPinyin = "gāodà",
        correctAnswer = "gaoda",
        keyboardKeys = listOf("g", "a", "o", "d", "e", "i", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "高大"
    ),

    Exercise(
        id = "u174_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terpisah / berselang",
        sentenceWithBlank = "隔 (________)",
        targetHanzi = "隔",
        targetPinyin = "gé",
        correctAnswer = "ge",
        keyboardKeys = listOf("g", "e", "a", "i", "o", "u", "n", "h", "s", "t", "l", "m"),
        audioToSpeak = "隔"
    ),

    Exercise(
        id = "u174_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "宫殿 门口 站 着 两 棵 非常 高大 的 松树 。",
        targetPinyin = "Gōngdiàn ménkǒu zhàn zhe liǎng kē fēicháng gāodà de sōngshù .",
        targetTranslation = "Di depan pintu istana berdiri dua pohon pinus yang sangat tinggi besar.",
        correctAnswer = "Di depan pintu istana berdiri dua pohon pinus yang sangat tinggi besar.",
        audioToSpeak = "宫殿门口站着两棵非常高大的松树。",
        options = listOf(
            "Di depan pintu istana berdiri dua pohon pinus yang sangat tinggi besar.",
            "Rumah kami dan taman hanya terpisah satu jalan.",
            "Kota kuno ini menarik ribuan turis setiap hari.",
            "Pada zaman kuno orang mengirim surat memakai kuda."
        )
    ),

    Exercise(
        id = "u174_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 两 家 只 隔 了 一 条 小 巷子 。",
        targetPinyin = "Wǒmen liǎng jiā zhǐ gé le yì tiáo xiǎo xiàngzi .",
        targetTranslation = "Rumah kami berdua hanya terpisah oleh satu gang kecil.",
        correctAnswer = "Rumah kami berdua hanya terpisah oleh satu gang kecil.",
        illustrationRes = 0,
        audioToSpeak = "我们两家只隔了一条小巷子。",
        options = listOf(
            "Rumah kami berdua hanya terpisah oleh satu gang kecil.",
            "Tembok kota itu sangat tinggi besar dan kokoh.",
            "Ia suka mengoleksi buku-buku sejarah kuno.",
            "Arsitektur zaman kuno Tiongkok sangat mengagumkan."
        )
    ),

    Exercise(
        id = "u174_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Atlet basket itu bertubuh sangat tinggi besar.",
        targetHanzi = "那 位 篮球 运动员 身材 非常 高大 。",
        targetPinyin = "Nà wèi lánqiú yùndòngyuán shēncái fēicháng gāodà .",
        wordChips = listOf("那:Nà", "位:wèi", "篮球:lánqiú", "运动员:yùndòngyuán", "身材:shēncái", "非常:fēicháng", "高大:gāodà", "。:."),
        correctAnswer = "那,位,篮球,运动员,身材,非常,高大,。",
        illustrationRes = 0,
        audioToSpeak = "那位篮球运动员身材非常高大。"
    ),

    Exercise(
        id = "u174_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka setiap dua minggu sekali pasti makan bersama.",
        targetHanzi = "他们 每 隔 两 周 就 会 聚餐 一次 。",
        targetPinyin = "Tāmen měi gé liǎng zhōu jiù huì jùcān yícì .",
        wordChips = listOf("他们:Tāmen", "每:měi", "隔:gé", "两:liǎng", "周:zhōu", "就:jiù", "会:huì", "聚餐:jùcān", "一次:yícì", "。:."),
        correctAnswer = "他们,每,隔,两,周,就,会,聚餐,一次,。",
        audioToSpeak = "他们每隔两周就会聚餐一次。"
    ),

    Exercise(
        id = "u174_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun terpisah sangat jauh, kami tetap sering berkomunikasi.",
        targetHanzi = "虽然 隔 着 很 远 ， 我们 还是 经常 联系 。",
        targetPinyin = "Suīrán gé zhe hěn yuǎn , wǒmen háishì jīngcháng liánxì .",
        wordChips = listOf("虽然:Suīrán", "隔:gé", "着:zhe", "很:hěn", "远:yuǎn", "，:,", "我们:wǒmen", "还是:háishì", "经常:jīngcháng", "联系:liánxì", "。:."),
        correctAnswer = "虽然,隔,着,很,远,，,我们,还是,经常,联系,。",
        audioToSpeak = "虽然隔着很远，我们还是经常联系。"
    )
)

val bab174Stage2Part2Exercises = listOf(
    Exercise(
        id = "u174_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古",
        targetPinyin = "gǔ",
        targetTranslation = "kuno / purba",
        correctAnswer = "kuno / purba",
        audioToSpeak = "古",
        pictureOptions = listOf(
            PictureOption("u174_s2_p2_opt1_1", "kuno / purba", "", R.drawable.art_fam_home, true),
            PictureOption("u174_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u174_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u174_s2_p2_opt1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u174_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古代",
        targetPinyin = "gǔdài",
        targetTranslation = "zaman kuno",
        correctAnswer = "zaman kuno",
        audioToSpeak = "古代",
        pictureOptions = listOf(
            PictureOption("u174_s2_p2_opt2_1", "zaman kuno", "", R.drawable.art_edu_study, true),
            PictureOption("u174_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u174_s2_p2_opt2_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u174_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u174_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s2_p2_m3_1", "高大", "gāodà", "tinggi besar"),
            MatchPairItem("u174_s2_p2_m3_2", "隔", "gé", "terpisah / berselang"),
            MatchPairItem("u174_s2_p2_m3_3", "古", "gǔ", "kuno / purba"),
            MatchPairItem("u174_s2_p2_m3_4", "古代", "gǔdài", "zaman kuno")
        )
    ),

    Exercise(
        id = "u174_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuno / purba",
        sentenceWithBlank = "古 (________)",
        targetHanzi = "古",
        targetPinyin = "gǔ",
        correctAnswer = "gu",
        keyboardKeys = listOf("g", "u", "a", "e", "i", "o", "n", "h", "s", "t", "l", "m"),
        audioToSpeak = "古"
    ),

    Exercise(
        id = "u174_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "zaman kuno",
        sentenceWithBlank = "古代 (________)",
        targetHanzi = "古代",
        targetPinyin = "gǔdài",
        correctAnswer = "gudai",
        keyboardKeys = listOf("g", "u", "d", "a", "i", "e", "o", "n", "h", "s", "t", "l"),
        audioToSpeak = "古代"
    ),

    Exercise(
        id = "u174_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我们 去 游览 了 郊区 的 一 座 古 镇 。",
        targetPinyin = "Zhōumò wǒmen qù yóulǎn le jiāoqū de yí zuò gǔ zhèn .",
        targetTranslation = "Akhir pekan kami pergi berwisata ke sebuah kota kuno di pinggiran kota.",
        correctAnswer = "Akhir pekan kami pergi berwisata ke sebuah kota kuno di pinggiran kota.",
        audioToSpeak = "周末我们去游览了郊区的一座古镇。",
        options = listOf(
            "Akhir pekan kami pergi berwisata ke sebuah kota kuno di pinggiran kota.",
            "Orang zaman kuno menggunakan kuas bulu untuk menulis.",
            "Pohon beringin di alun-alun itu sangat tinggi besar.",
            "Kamar kami hanya dipisahkan oleh satu dinding tipis."
        )
    ),

    Exercise(
        id = "u174_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "中国 古代 的 四 大 发明 影响 了 全 世界 。",
        targetPinyin = "Zhōngguó gǔdài de sì dà fāmíng yǐngxiǎng le quán shìjiè .",
        targetTranslation = "Empat penemuan besar zaman kuno Tiongkok memengaruhi seluruh dunia.",
        correctAnswer = "Empat penemuan besar zaman kuno Tiongkok memengaruhi seluruh dunia.",
        illustrationRes = 0,
        audioToSpeak = "中国古代的四大发明影响了全世界。",
        options = listOf(
            "Empat penemuan besar zaman kuno Tiongkok memengaruhi seluruh dunia.",
            "Jalan kuno ini dipenuhi toko kerajinan tradisional.",
            "Ia tampak tinggi besar di antara teman-temannya.",
            "Kami bertemu lagi setelah terpisah sepuluh tahun."
        )
    ),

    Exercise(
        id = "u174_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kota ini mempertahankan banyak bangunan kuno terkenal.",
        targetHanzi = "这 座 城市 保留 了 很多 著名 的 古 建筑 。",
        targetPinyin = "Zhè zuò chéngshì bǎoliú le hěnduō zhùmíng de gǔ jiànzhù .",
        wordChips = listOf("这:Zhè", "座:zuò", "城市:chéngshì", "保留:bǎoliú", "了:le", "很多:hěnduō", "著名:zhùmíng", "的:de", "古:gǔ", "建筑:jiànzhù", "。:."),
        correctAnswer = "这,座,城市,保留,了,很多,著名,的,古,建筑,。",
        illustrationRes = 0,
        audioToSpeak = "这座城市保留了很多著名的古建筑。"
    ),

    Exercise(
        id = "u174_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalur Sutra zaman kuno mendorong pertukaran budaya Timur dan Barat.",
        targetHanzi = "古代 丝绸之路 促进 了 东西方 的 文化 交流 。",
        targetPinyin = "Gǔdài Sīchóuzhīlù cùjìn le dōngxīfāng de wénhuà jiāoliú .",
        wordChips = listOf("古代:Gǔdài", "丝绸之路:Sīchóuzhīlù", "促进:cùjìn", "了:le", "东西方:dōngxīfāng", "的:de", "文化:wénhuà", "交流:jiāoliú", "。:."),
        correctAnswer = "古代,丝绸之路,促进,了,东西方,的,文化,交流,。",
        audioToSpeak = "古代丝绸之路促进了东西方的文化交流。"
    ),

    Exercise(
        id = "u174_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sangat suka menonton film dokumenter tentang sejarah zaman kuno.",
        targetHanzi = "我 特别 喜欢 看 关于 古代 历史 的 纪录片 。",
        targetPinyin = "Wǒ tèbié xǐhuan kàn guānyú gǔdài lìshǐ de jìlùpiàn .",
        wordChips = listOf("我:Wǒ", "特别:tèbié", "喜欢:xǐhuan", "看:kàn", "关于:guānyú", "古代:gǔdài", "历史:lìshǐ", "的:de", "纪录片:jìlùpiàn", "。:."),
        correctAnswer = "我,特别,喜欢,看,关于,古代,历史,的,纪录片,。",
        audioToSpeak = "我特别喜欢看关于古代历史的纪录片。"
    )
)
