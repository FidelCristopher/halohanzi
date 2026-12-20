package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab48Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (面前 -> di hadapan)
    Exercise(
        id = "u48_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面前",
        targetPinyin = "miànqián",
        targetTranslation = "di hadapan",
        correctAnswer = "di hadapan",
        audioToSpeak = "面前",
        pictureOptions = listOf(
            PictureOption("u48_s5_p1_opt1", "di hadapan", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u48_s5_p1_opt2", "burung", "", R.drawable.ic_nature_bird_singing, false),
            PictureOption("u48_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u48_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Di depan alam semesta kita patut rendah hati.)
    Exercise(
        id = "u48_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di hadapan alam semesta kita seharusnya bersikap rendah hati.",
        targetHanzi = "在 大自然 面前 我们 应当 保持 谦逊 。",
        targetPinyin = "Zài dàzìrán miànqián wǒmen yīngdāng bǎochí qiānxùn .",
        wordChips = listOf("在:Zài", "大自然:dàzìrán", "面前:miànqián", "我们:wǒmen", "应当:yīngdāng", "保持:bǎochí", "谦逊:qiānxùn", "。:."),
        correctAnswer = "在,大自然,面前,我们,应当,保持,谦逊,。",
        audioToSpeak = "在崇高的大自然面前，人类应当始终心存敬畏与谦逊。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Di Hadapan & Berasal Dari)
    Exercise(
        id = "u48_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s5_p1_m1", "面前", "miànqián", "di hadapan / depan"),
            MatchPairItem("u48_s5_p1_m2", "来自", "láizì", "berasal dari"),
            MatchPairItem("u48_s5_p1_m3", "自然", "zìrán", "alam semesta"),
            MatchPairItem("u48_s5_p1_m4", "志愿", "zhìyuàn", "sukarelawan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (di hadapan -> miànqián)
    Exercise(
        id = "u48_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di hadapan / depan mata",
        sentenceWithBlank = "面前 (________)",
        targetHanzi = "面前",
        targetPinyin = "miànqián",
        correctAnswer = "mianqian",
        keyboardKeys = listOf("m", "i", "a", "n", "q", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "面前"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u48_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Relawan pelindung satwa berasal dari aneka negara.",
        targetHanzi = "保护 动物 志愿者 来自 各 个 国家 。",
        targetPinyin = "Bǎohù dòngwù zhìyuànzhě láizì gè gè guójiā .",
        wordChips = listOf("保护:Bǎohù", "动物:dòngwù", "志愿者:zhìyuànzhě", "来自:láizì", "各:gè", "个:gè", "国家:guójiā", "。:."),
        correctAnswer = "保护,动物,志愿者,来自,各,个,国家,。",
        illustrationRes = 0,
        audioToSpeak = "这批热情的国际志愿者来自世界十多个不同的国家。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u48_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那只 小 猫 乖巧 地 坐在 我 面前 。",
        targetPinyin = "Nàzhī xiǎo māo guāiqiǎo de zuòzài wǒ miànqián .",
        targetTranslation = "Anak kucing penurut duduk manis di depan saya.",
        correctAnswer = "Nàzhī xiǎo māo guāiqiǎo de zuòzài wǒ miànqián .\n那只 小 猫 乖巧 地 坐在 我 面前 。",
        options = listOf(
            "Nàzhī xiǎo māo guāiqiǎo de zuòzài wǒ miànqián .\n那只 小 猫 乖巧 地 坐在 我 面前 。",
            "Zhèpǐ jùn mǎ wēiwǔ de zhànlì dí zhènqián .\n这匹 骏 马 威武 地 站立 敌 阵前 。",
            "Nàzhī bái hè yōuyǎ de luòzài xī liúbiān .\n那只 白 鹤 优雅 地 落在 溪 流边 。"
        ),
        audioToSpeak = "那只小猫乖巧地坐在我面前。"
    ),

    // 7. Soal 7: Pilihan Gambar (来自 -> berasal dari)
    Exercise(
        id = "u48_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "来自",
        targetPinyin = "láizì",
        targetTranslation = "berasal dari",
        correctAnswer = "berasal dari",
        audioToSpeak = "来自",
        pictureOptions = listOf(
            PictureOption("u48_s5_p1_opt7_1", "berasal dari", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u48_s5_p1_opt7_2", "kucing", "", R.drawable.ic_pet_cat, false),
            PictureOption("u48_s5_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u48_s5_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (berasal dari -> láizì)
    Exercise(
        id = "u48_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berasal dari",
        sentenceWithBlank = "来自 (________)",
        targetHanzi = "来自",
        targetPinyin = "láizì",
        correctAnswer = "laizi",
        keyboardKeys = listOf("l", "a", "i", "z", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "来自"
    ),

    // 9. Soal 9: Susun Kalimat (Tanaman langka ini berasal dari hutan tropis selatan.)
    Exercise(
        id = "u48_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jenis tanaman langka ini berasal dari hutan hujan selatan.",
        targetHanzi = "这 种 稀有 植物 来自 南方 雨林 。",
        targetPinyin = "Zhè zhǒng xīyǒu zhíwù láizì nánfāng yǔlín .",
        wordChips = listOf("这:Zhè", "种:zhǒng", "稀有:xīyǒu", "植物:zhíwù", "来自:láizì", "南方:nánfāng", "雨林:yǔlín", "。:."),
        correctAnswer = "这,种,稀有,植物,来自,南方,雨林,。",
        audioToSpeak = "这种稀有植物来自南方雨林。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Hadapan & Sumber Asal)
    Exercise(
        id = "u48_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s5_p1_m10_1", "面前", "miànqián", "di hadapan"),
            MatchPairItem("u48_s5_p1_m10_2", "来自", "láizì", "berasal dari"),
            MatchPairItem("u48_s5_p1_m3", "植物", "zhíwù", "tumbuhan flora"),
            MatchPairItem("u48_s5_p1_m4", "雨林", "yǔlín", "hutan hujan")
        )
    )
)

val bab48Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (常用 -> lazim digunakan)
    Exercise(
        id = "u48_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常用",
        targetPinyin = "chángyòng",
        targetTranslation = "lazim",
        correctAnswer = "lazim",
        audioToSpeak = "常用",
        pictureOptions = listOf(
            PictureOption("u48_s5_p2_opt1", "lazim", "", R.drawable.art_edu_notebook, true),
            PictureOption("u48_s2_p2_opt2", "matahari", "", R.drawable.art_sun_morning, false),
            PictureOption("u48_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u48_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Menguasai kosakata umum membantu komunikasi.)
    Exercise(
        id = "u48_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menguasai kosakata umum lazim membantu komunikasi sehari-hari.",
        targetHanzi = "掌握 常用 词汇 有助 于 日常 交流 。",
        targetPinyin = "Zhǎngwò chángyòng cíhuì yǒuzhù yú rìcháng jiāoliú .",
        wordChips = listOf("掌握:Zhǎngwò", "常用:chángyòng", "词汇:cíhuì", "有助:yǒuzhù", "于:yú", "日常:rìcháng", "交流:jiāoliú", "。:."),
        correctAnswer = "掌握,常用,词汇,有助,于,日常,交流,。",
        audioToSpeak = "掌握这五百个核心常用汉字能够满足基本生活阅读交流。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lazim & Kurang Dari)
    Exercise(
        id = "u48_s5_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s5_p2_m1", "常用", "chángyòng", "lazim digunakan"),
            MatchPairItem("u48_s5_p2_m2", "以下", "yǐxià", "di bawah batasan"),
            MatchPairItem("u48_s5_p2_m3_1", "词汇", "cíhuì", "kosakata bahasa"),
            MatchPairItem("u48_s5_p2_m4", "免费", "miǎnfèi", "bebas biaya")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (lazim digunakan -> chángyòng)
    Exercise(
        id = "u48_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lazim digunakan",
        sentenceWithBlank = "常用 (________)",
        targetHanzi = "常用",
        targetPinyin = "chángyòng",
        correctAnswer = "changyong",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "y", "o", "e", "i", "u", "b", "d"),
        audioToSpeak = "常用"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u48_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak di bawah satu meter gratis masuk kebun binatang.",
        targetHanzi = "一 米 以下 的 儿童 可以 免费 入园 。",
        targetPinyin = "Yì mǐ yǐxià de értóng kěyǐ miǎnfèi rùyuán .",
        wordChips = listOf("一:Yì", "米:mǐ", "以下:yǐxià", "的:de", "儿童:értóng", "可以:kěyǐ", "免费:miǎnfèi", "入园:rùyuán", "。:."),
        correctAnswer = "一,米,以下,的,儿童,可以,免费,入园,。",
        illustrationRes = 0,
        audioToSpeak = "身高一米二以下的小朋友在家长陪同下可免费入园。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u48_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "山区 的 夜间 气温 降 到 十 度 以下 。",
        targetPinyin = "Shānqū de yèjiān qìwēn jiàng dào shí dù yǐxià .",
        targetTranslation = "Suhu malam di pegunungan turun ke bawah sepuluh derajat.",
        correctAnswer = "Shānqū de yèjiān qìwēn jiàng dào shí dù yǐxià .\n山区 的 夜间 气温 降 到 十 度 以下 。",
        options = listOf(
            "Shānqū de yèjiān qìwēn jiàng dào shí dù yǐxià .\n山区 的 夜间 气温 降 到 十 度 以下 。",
            "Línqū de wǔhòu shīdù shēng dào bǎi fēn zhījiǔshí .\n林区 的 午后 湿度 升 到 百 分 之九十 。",
            "Hǎimiàn de fúxiǎo fēngsù dá dào bā jí zhīduō .\n海面 的 拂晓 风速 达 到 八 级 之多 。"
        ),
        audioToSpeak = "山区的夜间气温降到十度以下。"
    ),

    // 7. Soal 7: Pilihan Gambar (以下 -> batas bawah / kurang dari)
    Exercise(
        id = "u48_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以下",
        targetPinyin = "yǐxià",
        targetTranslation = "kurang dari",
        correctAnswer = "kurang dari",
        audioToSpeak = "以下",
        pictureOptions = listOf(
            PictureOption("u48_s5_p2_opt7_1", "kurang dari", "", R.drawable.art_body_height, true),
            PictureOption("u48_s5_p2_opt7_2", "panda", "", R.drawable.img_shifu_kungfu_panda, false),
            PictureOption("u48_s5_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u48_s5_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (kurang dari -> yǐxià)
    Exercise(
        id = "u48_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di bawah batas / kurang dari",
        sentenceWithBlank = "以下 (________)",
        targetHanzi = "以下",
        targetPinyin = "yǐxià",
        correctAnswer = "yixia",
        keyboardKeys = listOf("y", "i", "x", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "以下"
    ),

    // 9. Soal 9: Susun Kalimat (Buku ini mencatat lima ratus hanzi lazim dipakai.)
    Exercise(
        id = "u48_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku ini merangkum lima ratus huruf Hanzi yang umum dipakai.",
        targetHanzi = "这 本 书 收录 常用 汉字 五百 个 。",
        targetPinyin = "Zhè běn shū shōulù chángyòng hànzì wǔbǎi gè .",
        wordChips = listOf("这:Zhè", "本:běn", "书:shū", "收录:shōulù", "常用:chángyòng", "汉字:hànzì", "五百:wǔbǎi", "个:gè", "。:."),
        correctAnswer = "这,本,书,收录,常用,汉字,五百,个,。",
        audioToSpeak = "这本书收录常用汉字五百个。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Fauna Flora Bab 48)
    Exercise(
        id = "u48_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s5_p2_m10_1", "动物", "dòngwù", "satwa hewan"),
            MatchPairItem("u48_s5_p2_m10_2", "大熊猫", "dàxióngmāo", "panda raksasa"),
            MatchPairItem("u48_s5_p2_m3", "常用", "chángyòng", "lazim dipakai"),
            MatchPairItem("u48_s5_p2_m4", "以下", "yǐxià", "di bawah batas")
        )
    )
)
