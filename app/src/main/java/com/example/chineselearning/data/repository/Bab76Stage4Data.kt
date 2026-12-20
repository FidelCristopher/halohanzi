package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 76: Internet, Aplikasi & Komunikasi Digital - STAGE 4
// =========================================================================

val bab76Stage4Part1Exercises = listOf(
    Exercise(
        id = "u76_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无",
        targetPinyin = "wú",
        targetTranslation = "tanpa / tidak ada",
        correctAnswer = "tanpa / tidak ada",
        audioToSpeak = "无",
        pictureOptions = listOf(
            PictureOption("u76_s4_p1_opt1_1", "tanpa / tidak ada", "", R.drawable.art_log_question, true),
            PictureOption("u76_s4_p1_opt1_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u76_s4_p1_opt1_3", "pernikahan", "", R.drawable.art_rel_wedding, false),
            PictureOption("u76_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u76_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aplikasi kamus ini tetap dapat dipakai mencari kata tanpa jaringan internet.",
        targetHanzi = "这款 词典 应用 在 无 网络 时 也 能 查询",
        targetPinyin = "Zhèkuǎn cídiǎn yìngyòng zài wú wǎngluò shí yě néng cháxún",
        wordChips = listOf("这款:Zhèkuǎn", "词典:cídiǎn", "应用:yìngyòng", "在:zài", "无:wú", "网络:wǎngluò", "时:shí", "也:yě", "能:néng", "查询:cháxún"),
        correctAnswer = "这款,词典,应用,在,无,网络,时,也,能,查询",
        audioToSpeak = "这款词典应用在无网络时也能查询。"
    ),

    Exercise(
        id = "u76_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s4_p1_m3_1", "无", "wú", "tanpa / tidak ada"),
            MatchPairItem("u76_s4_p1_m3_2", "线上", "xiànshàng", "daring / online"),
            MatchPairItem("u76_s4_p1_m3_3", "网络", "wǎngluò", "jaringan internet"),
            MatchPairItem("u76_s4_p1_m3_4", "办公", "bàngōng", "bekerja / perkantoran")
        )
    ),

    Exercise(
        id = "u76_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tanpa / tidak ada",
        sentenceWithBlank = "无 (________)",
        targetHanzi = "无",
        targetPinyin = "wú",
        correctAnswer = "wu",
        keyboardKeys = listOf("w", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "无"
    ),

    Exercise(
        id = "u76_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat ini banyak perusahaan memadukan rapat daring dan pertemuan langsung.",
        targetHanzi = "现在 很多 公司 开展 线上 视频 会议 办公",
        targetPinyin = "Xiànzài hěnduō gōngsī kāizhǎn xiànshàng shìpín huìyì bàngōng",
        wordChips = listOf("现在:Xiànzài", "很多:hěnduō", "公司:gōngsī", "开展:kāizhǎn", "线上:xiànshàng", "视频:shìpín", "会议:huìyì", "办公:bàngōng"),
        correctAnswer = "现在,很多,公司,开展,线上,视频,会议,办公",
        illustrationRes = 0,
        audioToSpeak = "现在很多公司开展线上视频会议办公。"
    ),

    Exercise(
        id = "u76_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "通过 线上 课堂 ， 各地 学生 能 一起 学习 。",
        targetPinyin = "Tōngguò xiànshàng kètáng , gèdì xuésheng néng yìqǐ xuéxí .",
        targetTranslation = "Melalui kursus daring pelajar dari berbagai kota dapat belajar bersama.",
        correctAnswer = "Tōngguò xiànshàng kètáng , gèdì xuésheng néng yìqǐ xuéxí .\n通过 线上 课堂 ， 各地 学生 能 一起 学习 。",
        options = listOf(
            "Tōngguò xiànshàng kètáng , gèdì xuésheng néng yìqǐ xuéxí .\n通过 线上 课堂 ， 各地 学生 能 一起 学习 。",
            "Yánzhe húbiān xiǎolù , xǔduō jūmín zài sànbù liáotiān .\n沿着 湖边 小路 ， 许多 居民 在 散步 聊天 。",
            "Jìnrù qiūtiān jìjié , gōngyuán shùyè biànchéng jīnhuáng yánsè .\n进入 秋天 季节 ， 公园 树叶 变成 金黄 颜色 。"
        ),
        audioToSpeak = "通过线上课堂，各地学生能一起学习。"
    ),

    Exercise(
        id = "u76_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "线上",
        targetPinyin = "xiànshàng",
        targetTranslation = "daring / online",
        correctAnswer = "daring / online",
        audioToSpeak = "线上",
        pictureOptions = listOf(
            PictureOption("u76_s4_p1_opt7_1", "daring / online", "", R.drawable.art_edu_study, true),
            PictureOption("u76_s4_p1_opt7_2", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u76_s4_p1_opt7_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u76_s4_p1_opt7_4", "kalender", "", R.drawable.art_calendar_clock, false)
        )
    ),

    Exercise(
        id = "u76_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daring / online",
        sentenceWithBlank = "线上 (________)",
        targetHanzi = "线上",
        targetPinyin = "xiànshàng",
        correctAnswer = "xianshang",
        keyboardKeys = listOf("x", "i", "a", "n", "s", "h", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "线上"
    ),

    Exercise(
        id = "u76_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap pastikan data rekening sudah benar tanpa ada kesalahan sedikit pun.",
        targetHanzi = "请 核对 账户 信息 确保 准确 无 误",
        targetPinyin = "Qǐng héduì zhànghù xìnxī quèbǎo zhǔnquè wú wù",
        wordChips = listOf("请:Qǐng", "核对:héduì", "账户:zhànghù", "信息:xìnxī", "确保:quèbǎo", "准确:zhǔnquè", "无:wú", "误:wù"),
        correctAnswer = "请,核对,账户,信息,确保,准确,无,误",
        audioToSpeak = "请核对账户信息，确保准确无误。"
    ),

    Exercise(
        id = "u76_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s4_p1_m10_1", "无", "wú", "tanpa / tidak ada"),
            MatchPairItem("u76_s4_p1_m10_2", "线上", "xiànshàng", "daring / online"),
            MatchPairItem("u76_s4_p1_m10_3", "查询", "cháxún", "mencari / memeriksa"),
            MatchPairItem("u76_s4_p1_m10_4", "确保", "quèbǎo", "memastikan")
        )
    )
)

val bab76Stage4Part2Exercises = listOf(
    Exercise(
        id = "u76_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "线下",
        targetPinyin = "xiànxià",
        targetTranslation = "luring / offline",
        correctAnswer = "luring / offline",
        audioToSpeak = "线下",
        pictureOptions = listOf(
            PictureOption("u76_s4_p2_opt1_1", "luring / offline", "", R.drawable.art_edu_school, true),
            PictureOption("u76_s4_p2_opt1_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u76_s4_p2_opt1_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u76_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u76_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Toko buku ini memadukan penjualan daring dan pengalaman membaca luring.",
        targetHanzi = "这家 书店 结合 了 线上 销售 和 线下 体验",
        targetPinyin = "Zhèjiā shūdiàn jiéhé le xiànshàng xiāoshòu hé xiànxià tǐyàn",
        wordChips = listOf("这家:Zhèjiā", "书店:shūdiàn", "结合:jiéhé", "了:le", "线上:xiànshàng", "销售:xiāoshòu", "和:hé", "线下:xiànxià", "体验:tǐyàn"),
        correctAnswer = "这家,书店,结合,了,线上,销售,和,线下,体验",
        audioToSpeak = "这家书店结合了线上销售和线下体验。"
    ),

    Exercise(
        id = "u76_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s4_p2_m3_1", "线下", "xiànxià", "luring / offline"),
            MatchPairItem("u76_s4_p2_m3_2", "消息", "xiāoxi", "berita / pesan"),
            MatchPairItem("u76_s4_p2_m3_3", "体验", "tǐyàn", "pengalaman langsung"),
            MatchPairItem("u76_s4_p2_m3_4", "好消息", "hǎoxiāoxi", "kabar gembira")
        )
    ),

    Exercise(
        id = "u76_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luring / offline",
        sentenceWithBlank = "线下 (________)",
        targetHanzi = "线下",
        targetPinyin = "xiànxià",
        correctAnswer = "xianxia",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "线下"
    ),

    Exercise(
        id = "u76_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya ingin segera berbagi sebuah kabar gembira kepada kalian semua.",
        targetHanzi = "我 有 一个 好 消息 想 马上 告诉 大家",
        targetPinyin = "Wǒ yǒu yíge hǎo xiāoxi xiǎng mǎshàng gàosu dàjiā",
        wordChips = listOf("我:Wǒ", "有:yǒu", "一个:yíge", "好:hǎo", "消息:xiāoxi", "想:xiǎng", "马上:mǎshàng", "告诉:gàosu", "大家:dàjiā"),
        correctAnswer = "我,有,一个,好,消息,想,马上,告诉,大家",
        illustrationRes = 0,
        audioToSpeak = "我有一个好消息想马上告诉大家。"
    ),

    Exercise(
        id = "u76_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 周末 汉语 社团 将 举办 线下 交流会 。",
        targetPinyin = "Zhège zhōumò Hànyǔ shètuán jiāng jǔbàn xiànxià jiāoliúhuì .",
        targetTranslation = "Akhir pekan ini komunitas bahasa mengadakan pertemuan tatap muka luring.",
        correctAnswer = "Zhège zhōumò Hànyǔ shètuán jiāng jǔbàn xiànxià jiāoliúhuì .\n这个 周末 汉语 社团 将 举办 线下 交流会 。",
        options = listOf(
            "Zhège zhōumò Hànyǔ shètuán jiāng jǔbàn xiànxià jiāoliúhuì .\n这个 周末 汉语 社团 将 举办 线下 交流会 。",
            "Míngtiān shàngwǔ shèqū yīyuàn jiāng ānpái miǎnfèi tǐjiǎn .\n明天 上午 社区 医院 将 安排 免费 体检 。",
            "Xiàge xīngqī tǐyù zhōngxīn jiāng jǔxíng lánqiú juésài .\n下个 星期 体育 中心 将 举行 篮球 决赛 。"
        ),
        audioToSpeak = "这个周末汉语社团将举办线下交流会。"
    ),

    Exercise(
        id = "u76_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消息",
        targetPinyin = "xiāoxi",
        targetTranslation = "berita / pesan",
        correctAnswer = "berita / pesan",
        audioToSpeak = "消息",
        pictureOptions = listOf(
            PictureOption("u76_s4_p2_opt7_1", "berita / pesan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u76_s4_p2_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u76_s4_p2_opt7_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u76_s4_p2_opt7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u76_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berita / pesan",
        sentenceWithBlank = "消息 (________)",
        targetHanzi = "消息",
        targetPinyin = "xiāoxi",
        correctAnswer = "xiaoxi",
        keyboardKeys = listOf("x", "i", "a", "o", "e", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "消息"
    ),

    Exercise(
        id = "u76_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Begitu menerima pesan darimu saya langsung membalasnya segera.",
        targetHanzi = "一 看到 你 发来 的 消息 我 就 立刻 回复",
        targetPinyin = "Yī kàndào nǐ fālái de xiāoxi wǒ jiù lìkè huífù",
        wordChips = listOf("一:Yī", "看到:kàndào", "你:nǐ", "发来:fālái", "的:de", "消息:xiāoxi", "我:wǒ", "就:jiù", "立刻:lìkè", "回复:huífù"),
        correctAnswer = "一,看到,你,发来,的,消息,我,就,立刻,回复",
        audioToSpeak = "一看到你发来的消息，我就立刻回复。"
    ),

    Exercise(
        id = "u76_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s4_p2_m10_1", "无", "wú", "tanpa / tidak ada"),
            MatchPairItem("u76_s4_p2_m10_2", "线上", "xiànshàng", "daring / online"),
            MatchPairItem("u76_s4_p2_m10_3", "线下", "xiànxià", "luring / offline"),
            MatchPairItem("u76_s4_p2_m10_4", "消息", "xiāoxi", "berita / pesan")
        )
    )
)
