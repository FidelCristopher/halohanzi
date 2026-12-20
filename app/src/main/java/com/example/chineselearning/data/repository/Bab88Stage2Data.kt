package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab88Stage2Part1Exercises = listOf(
    Exercise(
        id = "u88_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "满",
        targetPinyin = "mǎn",
        targetTranslation = "penuh",
        correctAnswer = "penuh",
        audioToSpeak = "满",
        pictureOptions = listOf(
            PictureOption("u88_s2_p1_opt1_1", "penuh", "", R.drawable.art_food_cup, true),
            PictureOption("u88_s2_p1_opt1_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u88_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u88_s2_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u88_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di atas meja makan penuh terhidang berbagai masakan rumahan yang lezat.",
        targetHanzi = "餐桌 上 摆 满 了 各种 美味 的 家常菜 。",
        targetPinyin = "Cānzhuō shàng bǎi mǎn le gèzhǒng měiwèi de jiāchángcài .",
        wordChips = listOf("餐桌:Cānzhuō", "上:shàng", "摆:bǎi", "满:mǎn", "了:le", "各种:gèzhǒng", "美味:měiwèi", "的:de", "家常菜:jiāchángcài", "。:."),
        correctAnswer = "餐桌,上,摆,满,了,各种,美味,的,家常菜,。",
        audioToSpeak = "餐桌上摆满了各种美味的家常菜。"
    ),

    Exercise(
        id = "u88_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s2_p1_m3_1", "满", "mǎn", "penuh / terisi"),
            MatchPairItem("u88_s2_p1_m3_2", "美食", "měishí", "kuliner lezat"),
            MatchPairItem("u88_s2_p1_m3_3", "餐桌", "cānzhuō", "meja makan"),
            MatchPairItem("u88_s2_p1_m3_4", "盘", "pán", "piring (satuan)")
        )
    ),

    Exercise(
        id = "u88_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penuh",
        sentenceWithBlank = "满 (________)",
        targetHanzi = "满",
        targetPinyin = "mǎn",
        correctAnswer = "man",
        keyboardKeys = listOf("m", "a", "n", "e", "i", "o", "u", "g", "b", "c", "d", "h"),
        audioToSpeak = "满"
    ),

    Exercise(
        id = "u88_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalan kuliner malam ini penuh dengan berbagai hidangan khas dari seluruh penjuru.",
        targetHanzi = "这条 美食 街 汇聚 了 来自 各地 的 特色 菜 。",
        targetPinyin = "Zhètiáo měishí jiē huìjù le láizì gèdì de tèsè cài .",
        wordChips = listOf("这条:Zhètiáo", "美食:měishí", "街:jiē", "汇聚:huìjù", "了:le", "来自:láizì", "各地:gèdì", "的:de", "特色:tèsè", "菜:cài", "。:."),
        correctAnswer = "这条,美食,街,汇聚,了,来自,各地,的,特色,菜,。",
        illustrationRes = 0,
        audioToSpeak = "这条美食街汇聚了来自各地的特色菜。"
    ),

    Exercise(
        id = "u88_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每到 饭点 ， 这 家 餐厅 里面 总是 坐 满 了 客人 。",
        targetPinyin = "Měidào fàndiǎn , zhè jiā cāntīng lǐmiàn zǒngshì zuò mǎn le kèrén .",
        targetTranslation = "Setiap jam makan, di dalam restoran ini selalu duduk penuh para tamu.",
        correctAnswer = "Měidào fàndiǎn , zhè jiā cāntīng lǐmiàn zǒngshì zuò mǎn le kèrén .\n每到 饭点 ， 这 家 餐厅 里面 总是 坐 满 了 客人 。",
        options = listOf(
            "Měidào fàndiǎn , zhè jiā cāntīng lǐmiàn zǒngshì zuò mǎn le kèrén .\n每到 饭点 ， 这 家 餐厅 里面 总是 坐 满 了 客人 。",
            "Zhè běn lìshǐ shū jièshào le gǔdài de jiànzhù yìshù .\n这 本 历史 书 介绍 了 古代 的 建筑 艺术 。",
            "Wǒ zài túshūguǎn jiè le sān běn hànyǔ yuèdú kèběn .\n我 在 图书馆 借 了 三 本 汉语 阅读 课本 。"
        ),
        audioToSpeak = "每到饭点，这家餐厅里面总是坐满了客人。"
    ),

    Exercise(
        id = "u88_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美食",
        targetPinyin = "měishí",
        targetTranslation = "kuliner lezat",
        correctAnswer = "kuliner lezat",
        audioToSpeak = "美食",
        pictureOptions = listOf(
            PictureOption("u88_s2_p1_opt7_1", "kuliner lezat", "", R.drawable.art_action_eat, true),
            PictureOption("u88_s2_p1_opt7_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u88_s2_p1_opt7_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u88_s2_p1_opt7_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u88_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuliner lezat",
        sentenceWithBlank = "美食 (________)",
        targetHanzi = "美食",
        targetPinyin = "měishí",
        correctAnswer = "meishi",
        keyboardKeys = listOf("m", "e", "i", "s", "h", "a", "o", "u", "n", "g", "b", "d"),
        audioToSpeak = "美食"
    ),

    Exercise(
        id = "u88_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia gemar berkeliling berbagai kota untuk mencicipi kuliner lokal.",
        targetHanzi = "她 喜欢 去 不同 城市 品尝 当地 美食 。",
        targetPinyin = "Tā xǐhuan qù bùtóng chéngshì pǐncháng dāngdì měishí .",
        wordChips = listOf("她:Tā", "喜欢:xǐhuan", "去:qù", "不同:bùtóng", "城市:chéngshì", "品尝:pǐncháng", "当地:dāngdì", "美食:měishí", "。:."),
        correctAnswer = "她,喜欢,去,不同,城市,品尝,当地,美食,。",
        audioToSpeak = "她喜欢去不同城市品尝当地美食。"
    ),

    Exercise(
        id = "u88_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s2_p1_m10_1", "满", "mǎn", "penuh sesak"),
            MatchPairItem("u88_s2_p1_m10_2", "美食", "měishí", "hidangan lezat"),
            MatchPairItem("u88_s2_p1_m10_3", "家常菜", "jiāchángcài", "masakan rumahan"),
            MatchPairItem("u88_s2_p1_m10_4", "美味", "měiwèi", "lezat / nikmat")
        )
    )
)

val bab88Stage2Part2Exercises = listOf(
    Exercise(
        id = "u88_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "葡萄酒",
        targetPinyin = "pútaojiǔ",
        targetTranslation = "minuman anggur",
        correctAnswer = "minuman anggur",
        audioToSpeak = "葡萄酒",
        pictureOptions = listOf(
            PictureOption("u88_s2_p2_opt1_1", "minuman anggur", "", R.drawable.art_food_cup, true),
            PictureOption("u88_s2_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u88_s2_p2_opt1_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u88_s2_p2_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u88_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pada jamuan makan malam perayaan, ayah membuka sebotol anggur merah.",
        targetHanzi = "庆祝 晚宴 上 ， 爸爸 打开 了 一 瓶 葡萄酒 。",
        targetPinyin = "Qìngzhù wǎnyàn shàng , bàba dǎkāi le yì píng pútaojiǔ .",
        wordChips = listOf("庆祝:Qìngzhù", "晚宴:wǎnyàn", "上:shàng", "，:,", "爸爸:bàba", "打开:dǎkāi", "了:le", "一:yì", "瓶:píng", "葡萄酒:pútaojiǔ", "。:."),
        correctAnswer = "庆祝,晚宴,上,，,爸爸,打开,了,一,瓶,葡萄酒,。",
        audioToSpeak = "庆祝晚宴上，爸爸打开了一瓶葡萄酒。"
    ),

    Exercise(
        id = "u88_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s2_p2_m3_1", "葡萄酒", "pútaojiǔ", "minuman anggur"),
            MatchPairItem("u88_s2_p2_m3_2", "生", "shēng", "mentah / segar"),
            MatchPairItem("u88_s2_p2_m3_3", "蔬菜", "shūcài", "sayuran"),
            MatchPairItem("u88_s2_p2_m3_4", "锅", "guō", "wajan / panci")
        )
    ),

    Exercise(
        id = "u88_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "minuman anggur",
        sentenceWithBlank = "葡萄酒 (________)",
        targetHanzi = "葡萄酒",
        targetPinyin = "pútaojiǔ",
        correctAnswer = "putaojiu",
        keyboardKeys = listOf("p", "u", "t", "a", "o", "j", "i", "e", "n", "g", "b", "d"),
        audioToSpeak = "葡萄酒"
    ),

    Exercise(
        id = "u88_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Daging dan makanan laut harus dimasak matang, jangan dimakan mentah.",
        targetHanzi = "肉类 必须 煮熟 再 吃 ， 不要 吃 生 的 。",
        targetPinyin = "Ròulèi bìxū zhǔshú zài chī , búyào chī shēng de .",
        wordChips = listOf("肉类:Ròulèi", "必须:bìxū", "煮熟:zhǔshú", "再:zài", "吃:chī", "，:,", "不要:búyào", "吃:chī", "生:shēng", "的:de", "。:."),
        correctAnswer = "肉类,必须,煮熟,再,吃,，,不要,吃,生,的,。",
        illustrationRes = 0,
        audioToSpeak = "肉类必须煮熟再吃，不要吃生的。"
    ),

    Exercise(
        id = "u88_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "把 新鲜 蔬菜 洗 干净 后 ， 可以 直接 生 吃 。",
        targetPinyin = "Bǎ xīnxiān shūcài xǐ gānjìng hòu , kěyǐ zhíjiē shēng chī .",
        targetTranslation = "Setelah mencuci bersih sayuran segar, bisa langsung dimakan mentah sebagai salad.",
        correctAnswer = "Bǎ xīnxiān shūcài xǐ gānjìng hòu , kěyǐ zhíjiē shēng chī .\n把 新鲜 蔬菜 洗 干净 后 ， 可以 直接 生 吃 。",
        options = listOf(
            "Bǎ xīnxiān shūcài xǐ gānjìng hòu , kěyǐ zhíjiē shēng chī .\n把 新鲜 蔬菜 洗 干净 后 ， 可以 直接 生 吃 。",
            "Zhè běn xiǎoshuō de gùshi qíngjié fēicháng gǎnrén dòngtīng .\n这 本 小说 的 故事 情节 非常 感人 动听 。",
            "Míngtiān xiàwǔ wǒmen qù shāngchǎng mǎi xīn yīfu hé xiézi .\n明天 下午 我们 去 商场 买 新 衣服 和 鞋子 。"
        ),
        audioToSpeak = "把新鲜蔬菜洗干净后，可以直接生吃。"
    ),

    Exercise(
        id = "u88_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生",
        targetPinyin = "shēng",
        targetTranslation = "mentah / segar",
        correctAnswer = "mentah / segar",
        audioToSpeak = "生",
        pictureOptions = listOf(
            PictureOption("u88_s2_p2_opt7_1", "mentah / segar", "", R.drawable.art_nature_flower, true),
            PictureOption("u88_s2_p2_opt7_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u88_s2_p2_opt7_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u88_s2_p2_opt7_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u88_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mentah",
        sentenceWithBlank = "生 (________)",
        targetHanzi = "生",
        targetPinyin = "shēng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "b", "c", "d"),
        audioToSpeak = "生"
    ),

    Exercise(
        id = "u88_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anggur buatan kebun ini rasanya lembut dan aromanya harum.",
        targetHanzi = "这家 酒庄 的 葡萄酒 口感 非常 柔和 。",
        targetPinyin = "Zhèjiā jiǔzhuāng de pútaojiǔ kǒugǎn fēicháng róuhé .",
        wordChips = listOf("这家:Zhèjiā", "酒庄:jiǔzhuāng", "的:de", "葡萄酒:pútaojiǔ", "口感:kǒugǎn", "非常:fēicháng", "柔和:róuhé", "。:."),
        correctAnswer = "这家,酒庄,的,葡萄酒,口感,非常,柔和,。",
        audioToSpeak = "这家酒庄的葡萄酒口感非常柔和。"
    ),

    Exercise(
        id = "u88_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s2_p2_m10_1", "葡萄酒", "pútaojiǔ", "anggur / wine"),
            MatchPairItem("u88_s2_p2_m10_2", "生", "shēng", "belum dimasak"),
            MatchPairItem("u88_s2_p2_m10_3", "煮熟", "zhǔshú", "dimasak matang"),
            MatchPairItem("u88_s2_p2_m10_4", "口感", "kǒugǎn", "tekstur rasa")
        )
    )
)
