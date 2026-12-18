package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab84Stage4Part1Exercises = listOf(
    Exercise(
        id = "u84_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "普遍",
        targetPinyin = "pǔbiàn",
        targetTranslation = "umum / tersebar luas",
        correctAnswer = "umum / tersebar luas",
        audioToSpeak = "普遍",
        pictureOptions = listOf(
            PictureOption("u84_s4_p1_opt1_1", "umum / tersebar luas", "", R.drawable.art_two_friends, true),
            PictureOption("u84_s4_p1_opt1_2", "naik ke atas", "", R.drawable.art_pos_up, false),
            PictureOption("u84_s4_p1_opt1_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u84_s4_p1_opt1_4", "buku mandarin", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u84_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di kota besar, gedung apartemen bertingkat tinggi sudah sangat umum.",
        targetHanzi = "大 城市 里 ， 高层 公寓 已经 非常 普遍 。",
        targetPinyin = "Dà chéngshì lǐ , gāocéng gōngyù yǐjīng fēicháng pǔbiàn .",
        wordChips = listOf("大:Dà", "城市:chéngshì", "里:lǐ", "，:,", "高层:gāocéng", "公寓:gōngyù", "已经:yǐjīng", "非常:fēicháng", "普遍:pǔbiàn", "。:."),
        correctAnswer = "大,城市,里,，,高层,公寓,已经,非常,普遍,。",
        audioToSpeak = "大城市里，高层公寓已经非常普遍。"
    ),

    Exercise(
        id = "u84_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s4_p1_m3_1", "普遍", "pǔbiàn", "umum / meluas"),
            MatchPairItem("u84_s4_p1_m3_2", "入", "rù", "masuk"),
            MatchPairItem("u84_s4_p1_m3_3", "高层", "gāocéng", "bertingkat tinggi"),
            MatchPairItem("u84_s4_p1_m3_4", "设施", "shèshī", "fasilitas")
        )
    ),

    Exercise(
        id = "u84_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "umum / tersebar luas",
        sentenceWithBlank = "普遍 (________)",
        targetHanzi = "普遍",
        targetPinyin = "pǔbiàn",
        correctAnswer = "pubian",
        keyboardKeys = listOf("p", "u", "b", "i", "a", "n", "e", "o", "g", "c", "d", "h"),
        audioToSpeak = "普遍"
    ),

    Exercise(
        id = "u84_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tamu yang masuk ke dalam komplek wajib melapor di pos keamanan.",
        targetHanzi = "外来 访客 入 小区 时 需要 登记 信息 。",
        targetPinyin = "Wàilái fǎngkè rù xiǎoqū shí xūyào dēngjì xìnxī .",
        wordChips = listOf("外来:Wàilái", "访客:fǎngkè", "入:rù", "小区:xiǎoqū", "时:shí", "需要:xūyào", "登记:dēngjì", "信息:xìnxī", "。:."),
        correctAnswer = "外来,访客,入,小区,时,需要,登记,信息,。",
        illustrationRes = 0,
        audioToSpeak = "外来访客入小区时需要登记信息。"
    ),

    Exercise(
        id = "u84_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 社区 公共 健身 设施 已经 越来越 普遍 了 。",
        targetPinyin = "Xiànzài shèqū gōnggòng jiànshēn shèshī yǐjīng yuèláiyuè pǔbiàn le .",
        targetTranslation = "Sekarang fasilitas kebugaran umum di lingkungan warga semakin meluas.",
        correctAnswer = "Xiànzài shèqū gōnggòng jiànshēn shèshī yǐjīng yuèláiyuè pǔbiàn le .\n现在 社区 公共 健身 设施 已经 越来越 普遍 了 。",
        options = listOf(
            "Xiànzài shèqū gōnggòng jiànshēn shèshī yǐjīng yuèláiyuè pǔbiàn le .\n现在 社区 公共 健身 设施 已经 越来越 普遍 了 。",
            "Tā měi gè zhōumò dōu qù línjū jiā xué zuò miànbāo .\n他 每 个 周末 都 去 邻居 家 学 做 面包 。",
            "Xuéxiào de túshūguǎn jīntiān wǎnshang bādiǎn zhǔnshí guānmén .\n学校 的 图书馆 今天 晚上 八点 准时 关门 。"
        ),
        audioToSpeak = "现在社区公共健身设施已经越来越普遍了。"
    ),

    Exercise(
        id = "u84_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "入",
        targetPinyin = "rù",
        targetTranslation = "masuk",
        correctAnswer = "masuk",
        audioToSpeak = "入",
        pictureOptions = listOf(
            PictureOption("u84_s4_p1_opt7_1", "masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u84_s4_p1_opt7_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u84_s4_p1_opt7_3", "tetangga", "", R.drawable.art_rel_neighbor, false),
            PictureOption("u84_s4_p1_opt7_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u84_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masuk",
        sentenceWithBlank = "入 (________)",
        targetHanzi = "入",
        targetPinyin = "rù",
        correctAnswer = "ru",
        keyboardKeys = listOf("r", "u", "a", "e", "i", "o", "n", "g", "b", "c", "d", "h"),
        audioToSpeak = "入"
    ),

    Exercise(
        id = "u84_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keluarga baru di sebelah akan mulai masuk menempati rumah minggu depan.",
        targetHanzi = "隔壁 的 新 邻居 下周 搬 入 新居 。",
        targetPinyin = "Gébì de xīn línjū xiàzhōu bān rù xīnjū .",
        wordChips = listOf("隔壁:Gébì", "的:de", "新:xīn", "邻居:línjū", "下周:xiàzhōu", "搬:bān", "入:rù", "新居:xīnjū", "。:."),
        correctAnswer = "隔壁,的,新,邻居,下周,搬,入,新居,。",
        audioToSpeak = "隔壁的新邻居下周搬入新居。"
    ),

    Exercise(
        id = "u84_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s4_p1_m10_1", "普遍", "pǔbiàn", "lazim / umum"),
            MatchPairItem("u84_s4_p1_m10_2", "入", "rù", "memasuki"),
            MatchPairItem("u84_s4_p1_m10_3", "社区", "shèqū", "lingkungan warga"),
            MatchPairItem("u84_s4_p1_m10_4", "登记", "dēngjì", "mendaftar")
        )
    )
)

val bab84Stage4Part2Exercises = listOf(
    Exercise(
        id = "u84_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "入口",
        targetPinyin = "rùkǒu",
        targetTranslation = "pintu masuk",
        correctAnswer = "pintu masuk",
        audioToSpeak = "入口",
        pictureOptions = listOf(
            PictureOption("u84_s4_p2_opt1_1", "pintu masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u84_s4_p2_opt1_2", "pasangan", "", R.drawable.art_rel_couple, false),
            PictureOption("u84_s4_p2_opt1_3", "keluar", "", R.drawable.art_pos_out, false),
            PictureOption("u84_s4_p2_opt1_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u84_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di pintu masuk taman ada sebuah papan petunjuk peta yang jelas.",
        targetHanzi = "公园 入口 处 立 着 一 块 地图 牌 。",
        targetPinyin = "Gōngyuán rùkǒu chù lì zhe yí kuài dìtú pái .",
        wordChips = listOf("公园:Gōngyuán", "入口:rùkǒu", "处:chù", "立:lì", "着:zhe", "一:yí", "块:kuài", "地图:dìtú", "牌:pái", "。:."),
        correctAnswer = "公园,入口,处,立,着,一,块,地图,牌,。",
        audioToSpeak = "公园入口处立着一块地图牌。"
    ),

    Exercise(
        id = "u84_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s4_p2_m3_1", "入口", "rùkǒu", "pintu masuk"),
            MatchPairItem("u84_s4_p2_m3_2", "上门", "shàngmén", "datang ke rumah"),
            MatchPairItem("u84_s4_p2_m3_3", "维修", "wéixiū", "perbaikan / servis"),
            MatchPairItem("u84_s4_p2_m3_4", "送货", "sònghuò", "antar barang")
        )
    ),

    Exercise(
        id = "u84_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pintu masuk",
        sentenceWithBlank = "入口 (________)",
        targetHanzi = "入口",
        targetPinyin = "rùkǒu",
        correctAnswer = "rukou",
        keyboardKeys = listOf("r", "u", "k", "o", "a", "e", "i", "n", "g", "b", "c", "h"),
        audioToSpeak = "入口"
    ),

    Exercise(
        id = "u84_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika mesin cuci rusak, teknisi dapat datang langsung ke rumah untuk memperbaiki.",
        targetHanzi = "洗衣机 坏 了 ， 师傅 可以 上门 维修 。",
        targetPinyin = "Xǐyījī huài le , shīfu kěyǐ shàngmén wéixiū .",
        wordChips = listOf("洗衣机:Xǐyījī", "坏:huài", "了:le", "，:,", "师傅:shīfu", "可以:kěyǐ", "上门:shàngmén", "维修:wéixiū", "。:."),
        correctAnswer = "洗衣机,坏,了,，,师傅,可以,上门,维修,。",
        illustrationRes = 0,
        audioToSpeak = "洗衣机坏了，师傅可以上门维修。"
    ),

    Exercise(
        id = "u84_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 很多 超市 都 提供 免费 送货 上门 服务 。",
        targetPinyin = "Xiànzài hěnduō chāoshì dōu tígōng miǎnfèi sònghuò shàngmén fúwù .",
        targetTranslation = "Sekarang banyak supermarket menyediakan layanan antar barang gratis ke rumah.",
        correctAnswer = "Xiànzài hěnduō chāoshì dōu tígōng miǎnfèi sònghuò shàngmén fúwù .\n现在 很多 超市 都 提供 免费 送货 上门 服务 。",
        options = listOf(
            "Xiànzài hěnduō chāoshì dōu tígōng miǎnfèi sònghuò shàngmén fúwù .\n现在 很多 超市 都 提供 免费 送货 上门 服务 。",
            "Jīntiān zǎoshang lǎoshī gěi wǒmen jiǎng le xīn yǔfǎ .\n今天 早上 老师 给 我们 讲 了 新 语法 。",
            "Zhè gè gōngyuán de qiūtiān fēngjǐng tèbié yōuměi mírén .\n这 个 公园 的 秋天 风景 特别 优美 迷人 。"
        ),
        audioToSpeak = "现在很多超市都提供免费送货上门服务。"
    ),

    Exercise(
        id = "u84_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上门",
        targetPinyin = "shàngmén",
        targetTranslation = "datang ke rumah",
        correctAnswer = "datang ke rumah",
        audioToSpeak = "上门",
        pictureOptions = listOf(
            PictureOption("u84_s4_p2_opt7_1", "datang ke rumah", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u84_s4_p2_opt7_2", "peduli", "", R.drawable.art_rel_care, false),
            PictureOption("u84_s4_p2_opt7_3", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u84_s4_p2_opt7_4", "wajah", "", R.drawable.art_body_face, false)
        )
    ),

    Exercise(
        id = "u84_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "datang ke rumah",
        sentenceWithBlank = "上门 (________)",
        targetHanzi = "上门",
        targetPinyin = "shàngmén",
        correctAnswer = "shangmen",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "m", "e", "i", "o", "u", "b", "d"),
        audioToSpeak = "上门"
    ),

    Exercise(
        id = "u84_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong tunggu saya di pintu masuk sebelah selatan pusat perbelanjaan.",
        targetHanzi = "请 在 商场 南 入口 处 等 我 。",
        targetPinyin = "Qǐng zài shāngchǎng nán rùkǒu chù děng wǒ .",
        wordChips = listOf("请:Qǐng", "在:zài", "商场:shāngchǎng", "南:nán", "入口:rùkǒu", "处:chù", "等:děng", "我:wǒ", "。:."),
        correctAnswer = "请,在,商场,南,入口,处,等,我,。",
        audioToSpeak = "请在商场南入口处等我。"
    ),

    Exercise(
        id = "u84_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s4_p2_m10_1", "入口", "rùkǒu", "gerbang masuk"),
            MatchPairItem("u84_s4_p2_m10_2", "上门", "shàngmén", "layanan ke rumah"),
            MatchPairItem("u84_s4_p2_m10_3", "服务", "fúwù", "layanan"),
            MatchPairItem("u84_s4_p2_m10_4", "商场", "shāngchǎng", "pusat belanja")
        )
    )
)
