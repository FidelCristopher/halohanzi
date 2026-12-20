package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab89Stage4Part1Exercises = listOf(
    Exercise(
        id = "u89_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乒乓球",
        targetPinyin = "pīngpāngqiú",
        targetTranslation = "tenis meja / pingpong",
        correctAnswer = "tenis meja / pingpong",
        audioToSpeak = "乒乓球",
        pictureOptions = listOf(
            PictureOption("u89_s4_p1_opt1_1", "tenis meja / pingpong", "", R.drawable.art_sport_soccer, true),
            PictureOption("u89_s4_p1_opt1_2", "naik ke atas", "", R.drawable.art_pos_up, false),
            PictureOption("u89_s4_p1_opt1_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u89_s4_p1_opt1_4", "buku mandarin", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u89_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah merapikan rumah, ayah mengajak saya bermain pingpong di aula komplek.",
        targetHanzi = "收拾 完 房间 后 ， 爸爸 带 我 去 打 乒乓球 。",
        targetPinyin = "Shōushi wán fángjiān hòu , bàba dài wǒ qù dǎ pīngpāngqiú .",
        wordChips = listOf("收拾:Shōushi", "完:wán", "房间:fángjiān", "后:hòu", "，:,", "爸爸:bàba", "带:dài", "我:wǒ", "去:qù", "打:dǎ", "乒乓球:pīngpāngqiú", "。:."),
        correctAnswer = "收拾,完,房间,后,，,爸爸,带,我,去,打,乒乓球,。",
        audioToSpeak = "收拾完房间后，爸爸带我去打乒乓球。"
    ),

    Exercise(
        id = "u89_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s4_p1_m3_1", "乒乓球", "pīngpāngqiú", "tenis meja / pingpong"),
            MatchPairItem("u89_s4_p1_m3_2", "稍微", "shāowēi", "sedikit / agak"),
            MatchPairItem("u89_s4_p1_m3_3", "活动室", "huódòngshì", "ruang aktivitas"),
            MatchPairItem("u89_s4_p1_m3_4", "调整", "tiáozhěng", "menyesuaikan")
        )
    ),

    Exercise(
        id = "u89_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenis meja / pingpong",
        sentenceWithBlank = "乒乓球 (________)",
        targetHanzi = "乒乓球",
        targetPinyin = "pīngpāngqiú",
        correctAnswer = "pingpangqiu",
        keyboardKeys = listOf("p", "i", "n", "g", "a", "q", "u", "e", "o", "b", "c", "h"),
        audioToSpeak = "乒乓球"
    ),

    Exercise(
        id = "u89_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kalau sofa digeser sedikit ke kiri, ruang tamu akan terlihat lebih lega.",
        targetHanzi = "把 沙发 往 左 稍微 挪 一点 ， 客厅 更 宽敞 。",
        targetPinyin = "Bǎ shāfā wǎng zuǒ shāowēi nuó yìdiǎn , kètīng gèng kuānchǎng .",
        wordChips = listOf("把:Bǎ", "沙发:shāfā", "往:wǎng", "左:zuǒ", "稍微:shāowēi", "挪:nuó", "一点:yìdiǎn", "，:,", "客厅:kètīng", "更:gèng", "宽敞:kuānchǎng", "。:."),
        correctAnswer = "把,沙发,往,左,稍微,挪,一点,，,客厅,更,宽敞,。",
        illustrationRes = 0,
        audioToSpeak = "把沙发往左稍微挪一点，客厅更宽敞。"
    ),

    Exercise(
        id = "u89_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 稍微 等 一下 ， 我 把 桌 上 的 文件 整理 好 。",
        targetPinyin = "Qǐng shāowēi děng yíxià , wǒ bǎ zhuō shàng de wénjiàn zhěnglǐ hǎo .",
        targetTranslation = "Tolong tunggu sebentar saja, saya rapikan berkas di atas meja dulu.",
        correctAnswer = "Qǐng shāowēi děng yíxià , wǒ bǎ zhuō shàng de wénjiàn zhěnglǐ hǎo .\n请 稍微 等 一下 ， 我 把 桌 上 的 文件 整理 好 。",
        options = listOf(
            "Qǐng shāowēi děng yíxià , wǒ bǎ zhuō shàng de wénjiàn zhěnglǐ hǎo .\n请 稍微 等 一下 ， 我 把 桌 上 的 文件 整理 好 。",
            "Tā měi gè zhōumò dōu qù línjū jiā xué zuò miànbāo .\n他 每 个 周末 都 去 邻居 家 学 做 面包 。",
            "Xuéxiào de túshūguǎn jīntiān wǎnshang bādiǎn zhǔnshí guānmén .\n学校 的 图书馆 今天 晚上 八点 准时 关门 。"
        ),
        audioToSpeak = "请稍微等一下，我把桌上的文件整理好。"
    ),

    Exercise(
        id = "u89_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "稍微",
        targetPinyin = "shāowēi",
        targetTranslation = "sedikit / agak",
        correctAnswer = "sedikit / agak",
        audioToSpeak = "稍微",
        pictureOptions = listOf(
            PictureOption("u89_s4_p1_opt7_1", "sedikit / agak", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u89_s4_p1_opt7_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u89_s4_p1_opt7_3", "tetangga", "", R.drawable.art_rel_neighbor, false),
            PictureOption("u89_s4_p1_opt7_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u89_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedikit / agak",
        sentenceWithBlank = "稍微 (________)",
        targetHanzi = "稍微",
        targetPinyin = "shāowēi",
        correctAnswer = "shaowei",
        keyboardKeys = listOf("s", "h", "a", "o", "w", "e", "i", "u", "n", "g", "b", "d"),
        audioToSpeak = "稍微"
    ),

    Exercise(
        id = "u89_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di ruang aktivitas komplek terdapat dua meja pingpong yang baru.",
        targetHanzi = "小区 活动室 里 摆 着 两 张 乒乓球 桌 。",
        targetPinyin = "Xiǎoqū huódòngshì lǐ bǎi zhe liǎng zhāng pīngpāngqiú zhuō .",
        wordChips = listOf("小区:Xiǎoqū", "活动室:huódòngshì", "里:lǐ", "摆:bǎi", "着:zhe", "两:liǎng", "张:zhāng", "乒乓球:pīngpāngqiú", "桌:zhuō", "。:."),
        correctAnswer = "小区,活动室,里,摆,着,两,张,乒乓球,桌,。",
        audioToSpeak = "小区活动室里摆着两张乒乓球桌。"
    ),

    Exercise(
        id = "u89_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s4_p1_m10_1", "乒乓球", "pīngpāngqiú", "bola pingpong"),
            MatchPairItem("u89_s4_p1_m10_2", "稍微", "shāowēi", "sedikit saja"),
            MatchPairItem("u89_s4_p1_m10_3", "挪", "nuó", "menggeser"),
            MatchPairItem("u89_s4_p1_m10_4", "张", "zhāng", "satuan meja")
        )
    )
)

val bab89Stage4Part2Exercises = listOf(
    Exercise(
        id = "u89_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收拾",
        targetPinyin = "shōushi",
        targetTranslation = "merapikan / mengemas",
        correctAnswer = "merapikan / mengemas",
        audioToSpeak = "收拾",
        pictureOptions = listOf(
            PictureOption("u89_s4_p2_opt1_1", "merapikan / mengemas", "", R.drawable.art_fam_room, true),
            PictureOption("u89_s4_p2_opt1_2", "pasangan", "", R.drawable.art_rel_couple, false),
            PictureOption("u89_s4_p2_opt1_3", "keluar", "", R.drawable.art_pos_out, false),
            PictureOption("u89_s4_p2_opt1_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u89_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum tidur, adik selalu merapikan sendiri tas sekolah dan mainannya.",
        targetHanzi = "睡前 弟弟 总是 自己 把 书包 和 玩具 收拾 好 。",
        targetPinyin = "Shuìqián dìdi zǒngshì zìjǐ bǎ shūbāo hé wánjù shōushi hǎo .",
        wordChips = listOf("睡前:Shuìqián", "弟弟:dìdi", "总是:zǒngshì", "自己:zìjǐ", "把:bǎ", "书包:shūbāo", "和:hé", "玩具:wánjù", "收拾:shōushi", "好:hǎo", "。:."),
        correctAnswer = "睡前,弟弟,总是,自己,把,书包,和,玩具,收拾,好,。",
        audioToSpeak = "睡前弟弟总是自己把书包和玩具收拾好。"
    ),

    Exercise(
        id = "u89_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s4_p2_m3_1", "收拾", "shōushi", "merapikan / mengemas"),
            MatchPairItem("u89_s4_p2_m3_2", "桶", "tǒng", "ember / tong"),
            MatchPairItem("u89_s4_p2_m3_3", "拖地", "tuōdì", "mengepel lantai"),
            MatchPairItem("u89_s4_p2_m3_4", "干净", "gānjìng", "bersih")
        )
    ),

    Exercise(
        id = "u89_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merapikan / mengemas",
        sentenceWithBlank = "收拾 (________)",
        targetHanzi = "收拾",
        targetPinyin = "shōushi",
        correctAnswer = "shoushi",
        keyboardKeys = listOf("s", "h", "o", "u", "i", "a", "e", "n", "g", "b", "c", "d"),
        audioToSpeak = "收拾"
    ),

    Exercise(
        id = "u89_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah mengisi penuh satu ember air bersih untuk mengepel lantai ruang tamu.",
        targetHanzi = "爸爸 接 了 一 桶 清水 准备 拖地 。",
        targetPinyin = "Bàba jiē le yì tǒng qīngshuǐ zhǔnbèi tuōdì .",
        wordChips = listOf("爸爸:Bàba", "接:jiē", "了:le", "一:yì", "桶:tǒng", "清水:qīngshuǐ", "准备:zhǔnbèi", "拖地:tuōdì", "。:."),
        correctAnswer = "爸爸,接,了,一,桶,清水,准备,拖地,。",
        illustrationRes = 0,
        audioToSpeak = "爸爸接了一桶清水准备拖地。"
    ),

    Exercise(
        id = "u89_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 一早 要 出差 ， 我 今晚 得 提前 收拾 行李 。",
        targetPinyin = "Míngtiān yìzǎo yào chūchāi , wǒ jīnwǎn děi tíqián shōushi xíngli .",
        targetTranslation = "Besok pagi harus dinas ke luar kota, malam ini saya harus mengemas koper lebih awal.",
        correctAnswer = "Míngtiān yìzǎo yào chūchāi , wǒ jīnwǎn děi tíqián shōushi xíngli .\n明天 一早 要 出差 ， 我 今晚 得 提前 收拾 行李 。",
        options = listOf(
            "Míngtiān yìzǎo yào chūchāi , wǒ jīnwǎn děi tíqián shōushi xíngli .\n明天 一早 要 出差 ， 我 今晚 得 提前 收拾 行李 。",
            "Jīntiān zǎoshang lǎoshī gěi wǒmen jiǎng le xīn yǔfǎ .\n今天 早上 老师 给 我们 讲 了 新 语法 。",
            "Zhè gè gōngyuán de qiūtiān fēngjǐng tèbié yōuměi mírén .\n这 个 公园 的 秋天 风景 特别 优美 迷人 。"
        ),
        audioToSpeak = "明天一早要出差，我今晚得提前收拾行李。"
    ),

    Exercise(
        id = "u89_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "桶",
        targetPinyin = "tǒng",
        targetTranslation = "ember / tong",
        correctAnswer = "ember / tong",
        audioToSpeak = "桶",
        pictureOptions = listOf(
            PictureOption("u89_s4_p2_opt7_1", "ember / tong", "", R.drawable.art_food_water, true),
            PictureOption("u89_s4_p2_opt7_2", "peduli", "", R.drawable.art_rel_care, false),
            PictureOption("u89_s4_p2_opt7_3", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u89_s4_p2_opt7_4", "wajah", "", R.drawable.art_body_face, false)
        )
    ),

    Exercise(
        id = "u89_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ember / tong",
        sentenceWithBlank = "桶 (________)",
        targetHanzi = "桶",
        targetPinyin = "tǒng",
        correctAnswer = "tong",
        keyboardKeys = listOf("t", "o", "n", "g", "a", "e", "i", "u", "b", "c", "d", "h"),
        audioToSpeak = "桶"
    ),

    Exercise(
        id = "u89_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sudut dapur diletakkan sebuah tempat sampah bertutup yang bersih.",
        targetHanzi = "厨房 角落 放 着 一 只 带 盖 的 垃圾 桶 。",
        targetPinyin = "Chúfáng jiǎoluò fàng zhe yì zhī dài gài de lājī tǒng .",
        wordChips = listOf("厨房:Chúfáng", "角落:jiǎoluò", "放:fàng", "着:zhe", "一:yì", "只:zhī", "带:dài", "盖:gài", "的:de", "垃圾:lājī", "桶:tǒng", "。:."),
        correctAnswer = "厨房,角落,放,着,一,只,带,盖,的,垃圾,桶,。",
        audioToSpeak = "厨房角落放着一只带盖的垃圾桶。"
    ),

    Exercise(
        id = "u89_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s4_p2_m10_1", "收拾", "shōushi", "beres-beres"),
            MatchPairItem("u89_s4_p2_m10_2", "桶", "tǒng", "ember air"),
            MatchPairItem("u89_s4_p2_m10_3", "清水", "qīngshuǐ", "air bersih"),
            MatchPairItem("u89_s4_p2_m10_4", "角落", "jiǎoluò", "sudut ruangan")
        )
    )
)
