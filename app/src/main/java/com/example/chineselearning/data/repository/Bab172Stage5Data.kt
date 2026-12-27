package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab172Stage5Part1Exercises = listOf(
    Exercise(
        id = "u172_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现代",
        targetPinyin = "xiàndài",
        targetTranslation = "modern / masa kini",
        correctAnswer = "modern / masa kini",
        audioToSpeak = "现代",
        pictureOptions = listOf(
            PictureOption("u172_s5_p1_opt1_1", "modern / masa kini", "", R.drawable.art_gram_future, true),
            PictureOption("u172_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u172_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u172_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u172_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现代化",
        targetPinyin = "xiàndàihuà",
        targetTranslation = "modernisasi",
        correctAnswer = "modernisasi",
        audioToSpeak = "现代化",
        pictureOptions = listOf(
            PictureOption("u172_s5_p1_opt2_1", "modernisasi", "", R.drawable.art_digi_internet, true),
            PictureOption("u172_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u172_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u172_s5_p1_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u172_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s5_p1_m3_1", "现代", "xiàndài", "modern / masa kini"),
            MatchPairItem("u172_s5_p1_m3_2", "现代化", "xiàndàihuà", "modernisasi"),
            MatchPairItem("u172_s5_p1_m3_3", "占线", "zhànxiàn", "saluran sibuk"),
            MatchPairItem("u172_s5_p1_m3_4", "转告", "zhuǎngào", "menyampaikan pesan")
        )
    ),

    Exercise(
        id = "u172_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "modern / masa kini",
        sentenceWithBlank = "现代 (________)",
        targetHanzi = "现代",
        targetPinyin = "xiàndài",
        correctAnswer = "xiandai",
        keyboardKeys = listOf("x", "i", "a", "n", "d", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "现代"
    ),

    Exercise(
        id = "u172_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "modernisasi",
        sentenceWithBlank = "现代化 (________)",
        targetHanzi = "现代化",
        targetPinyin = "xiàndàihuà",
        correctAnswer = "xiandaihua",
        keyboardKeys = listOf("x", "i", "a", "n", "d", "h", "u", "e", "o", "g", "s", "t"),
        audioToSpeak = "现代化"
    ),

    Exercise(
        id = "u172_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现代 社会 的 节奏 比 以前 快 得多 。",
        targetPinyin = "Xiàndài shèhuì de jiézòu bǐ yǐqián kuài deduō .",
        targetTranslation = "Ritme masyarakat modern jauh lebih cepat daripada dulu.",
        correctAnswer = "Ritme masyarakat modern jauh lebih cepat daripada dulu.",
        audioToSpeak = "现代社会的节奏比以前快得多。",
        options = listOf(
            "Ritme masyarakat modern jauh lebih cepat daripada dulu.",
            "Bandara ini memiliki fasilitas modernisasi yang sangat lengkap.",
            "Nomor layanan pelanggan itu sedang sibuk sejak tadi.",
            "Tolong sampaikan salam saya kepada orang tuamu."
        )
    ),

    Exercise(
        id = "u172_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这座 城市 建起 了 很多 现代化 的 医院 和 学校 。",
        targetPinyin = "Zhèzuò chéngshì jiànqǐ le hěnduō xiàndàihuà de yīyuàn hé xuéxiào .",
        targetTranslation = "Kota ini telah membangun banyak rumah sakit dan sekolah yang termodernisasi.",
        correctAnswer = "Kota ini telah membangun banyak rumah sakit dan sekolah yang termodernisasi.",
        illustrationRes = 0,
        audioToSpeak = "这座城市建起了很多现代化的医院和学校。",
        options = listOf(
            "Kota ini telah membangun banyak rumah sakit dan sekolah yang termodernisasi.",
            "Komunikasi modern membuat kita bisa bertemu lewat video.",
            "Saya menelepon berkali-kali tetapi selalu sibuk.",
            "Tolong sampaikan kepadanya bahwa rapat diundur."
        )
    ),

    Exercise(
        id = "u172_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Orang modern setiap hari tidak bisa lepas dari ponsel dan internet.",
        targetHanzi = "现代 人 每天 都 离 不 开 手机 和 网络 。",
        targetPinyin = "Xiàndài rén měitiān dōu lí bù kāi shǒujī hé wǎngluò .",
        wordChips = listOf("现代:Xiàndài", "人:rén", "每天:měitiān", "都:dōu", "离:lí", "不:bù", "开:kāi", "手机:shǒujī", "和:hé", "网络:wǎngluò", "。:."),
        correctAnswer = "现代,人,每天,都,离,不,开,手机,和,网络,。",
        illustrationRes = 0,
        audioToSpeak = "现代人每天都离不开手机和网络。"
    ),

    Exercise(
        id = "u172_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pabrik mendatangkan peralatan produksi otomatis yang modern.",
        targetHanzi = "工厂 引进 了 现代化 的 自动 生产 设备 。",
        targetPinyin = "Gōngchǎng yǐnjìn le xiàndàihuà de zìdòng shēngchǎn shèbèi .",
        wordChips = listOf("工厂:Gōngchǎng", "引进:yǐnjìn", "了:le", "现代化:xiàndàihuà", "的:de", "自动:zìdòng", "生产:shēngchǎn", "设备:shèbèi", "。:."),
        correctAnswer = "工厂,引进,了,现代化,的,自动,生产,设备,。",
        audioToSpeak = "工厂引进了现代化的自动生产设备。"
    ),

    Exercise(
        id = "u172_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sangat menyukai desain modern minimalis hotel ini.",
        targetHanzi = "我 很 喜欢 这 家 酒店 现代 简约 的 设计 。",
        targetPinyin = "Wǒ hěn xǐhuan zhè jiā jiǔdiàn xiàndài jiǎnyuē de shèjì .",
        wordChips = listOf("我:Wǒ", "很:hěn", "喜欢:xǐhuan", "这:zhè", "家:jiā", "酒店:jiǔdiàn", "现代:xiàndài", "简约:jiǎnyuē", "的:de", "设计:shèjì", "。:."),
        correctAnswer = "我,很,喜欢,这,家,酒店,现代,简约,的,设计,。",
        audioToSpeak = "我很喜欢这家酒店现代简约的设计。"
    )
)

val bab172Stage5Part2Exercises = listOf(
    Exercise(
        id = "u172_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "占线",
        targetPinyin = "zhànxiàn",
        targetTranslation = "saluran sibuk",
        correctAnswer = "saluran sibuk",
        audioToSpeak = "占线",
        pictureOptions = listOf(
            PictureOption("u172_s5_p2_opt1_1", "saluran sibuk", "", R.drawable.art_mod_wrong, true),
            PictureOption("u172_s5_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u172_s5_p2_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u172_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u172_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转告",
        targetPinyin = "zhuǎngào",
        targetTranslation = "menyampaikan pesan",
        correctAnswer = "menyampaikan pesan",
        audioToSpeak = "转告",
        pictureOptions = listOf(
            PictureOption("u172_s5_p2_opt2_1", "menyampaikan pesan", "", R.drawable.art_person_murid, true),
            PictureOption("u172_s5_p2_opt2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u172_s5_p2_opt2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u172_s5_p2_opt2_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    Exercise(
        id = "u172_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s5_p2_m3_1", "现代", "xiàndài", "modern / masa kini"),
            MatchPairItem("u172_s5_p2_m3_2", "现代化", "xiàndàihuà", "modernisasi"),
            MatchPairItem("u172_s5_p2_m3_3", "占线", "zhànxiàn", "saluran sibuk"),
            MatchPairItem("u172_s5_p2_m3_4", "转告", "zhuǎngào", "menyampaikan pesan")
        )
    ),

    Exercise(
        id = "u172_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saluran sibuk",
        sentenceWithBlank = "占线 (________)",
        targetHanzi = "占线",
        targetPinyin = "zhànxiàn",
        correctAnswer = "zhanxian",
        keyboardKeys = listOf("z", "h", "a", "n", "x", "i", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "占线"
    ),

    Exercise(
        id = "u172_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyampaikan pesan",
        sentenceWithBlank = "转告 (________)",
        targetHanzi = "转告",
        targetPinyin = "zhuǎngào",
        correctAnswer = "zhuangao",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "o", "e", "i", "s", "t", "l"),
        audioToSpeak = "转告"
    ),

    Exercise(
        id = "u172_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 刚才 给 客服 打 电话 ， 一直 占线 。",
        targetPinyin = "Wǒ gāngcái gěi kèfú dǎ diànhuà , yìzhí zhànxiàn .",
        targetTranslation = "Saya barusan menelepon layanan pelanggan, tetapi terus sibuk.",
        correctAnswer = "Saya barusan menelepon layanan pelanggan, tetapi terus sibuk.",
        audioToSpeak = "我刚才给客服打电话，一直占线。",
        options = listOf(
            "Saya barusan menelepon layanan pelanggan, tetapi terus sibuk.",
            "Tolong sampaikan padanya untuk segera menelepon balik.",
            "Kehidupan modern menawarkan banyak kemudahan.",
            "Perpustakaan ini sedang menjalani proses modernisasi."
        )
    ),

    Exercise(
        id = "u172_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 帮 我 转告 李 经理 ， 明天 会议 改 到 下午 。",
        targetPinyin = "Qǐng bāng wǒ zhuǎngào Lǐ jīnglǐ , míngtiān huìyì gǎi dào xiàwǔ .",
        targetTranslation = "Tolong bantu saya sampaikan ke Manajer Li, rapat besok dipindah ke sore.",
        correctAnswer = "Tolong bantu saya sampaikan ke Manajer Li, rapat besok dipindah ke sore.",
        illustrationRes = 0,
        audioToSpeak = "请帮我转告李经理，明天会议改到下午。",
        options = listOf(
            "Tolong bantu saya sampaikan ke Manajer Li, rapat besok dipindah ke sore.",
            "Saluran telepon kantor sedang sibuk, coba lagi nanti.",
            "Musik modern sangat digemari anak muda.",
            "Sistem transportasi kota ini sudah sangat termodernisasi."
        )
    ),

    Exercise(
        id = "u172_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teleponnya sedang sibuk, saya telepon lagi lima menit kemudian.",
        targetHanzi = "他 的 电话 占线 了 ， 我 过 五 分钟 再 打 。",
        targetPinyin = "Tā de diànhuà zhànxiàn le , wǒ guò wǔ fēnzhōng zài dǎ .",
        wordChips = listOf("他:Tā", "的:de", "电话:diànhuà", "占线:zhànxiàn", "了:le", "，:,", "我:wǒ", "过:guò", "五:wǔ", "分钟:fēnzhōng", "再:zài", "打:dǎ", "。:."),
        correctAnswer = "他,的,电话,占线,了,，,我,过,五,分钟,再,打,。",
        illustrationRes = 0,
        audioToSpeak = "他的电话占线了，我过五分钟再打。"
    ),

    Exercise(
        id = "u172_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya pasti akan menyampaikan pesanmu kepadanya.",
        targetHanzi = "我 一定 会 把 你 的 话 转告 给 他 。",
        targetPinyin = "Wǒ yídìng huì bǎ nǐ de huà zhuǎngào gěi tā .",
        wordChips = listOf("我:Wǒ", "一定:yídìng", "会:huì", "把:bǎ", "你:nǐ", "的:de", "话:huà", "转告:zhuǎngào", "给:gěi", "他:tā", "。:."),
        correctAnswer = "我,一定,会,把,你,的,话,转告,给,他,。",
        audioToSpeak = "我一定会把你的话转告给他。"
    ),

    Exercise(
        id = "u172_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kalau bertemu Xiao Wang, tolong sampaikan padanya agar ingat membawa kontrak.",
        targetHanzi = "如果 见到 小王 ， 请 转告 他 记得 带 合同 。",
        targetPinyin = "Rúguǒ jiàndào Xiǎowáng , qǐng zhuǎngào tā jìde dài hétong .",
        wordChips = listOf("如果:Rúguǒ", "见到:jiàndào", "小王:Xiǎowáng", "，:,", "请:qǐng", "转告:zhuǎngào", "他:tā", "记得:jìde", "带:dài", "合同:hétong", "。:."),
        correctAnswer = "如果,见到,小王,，,请,转告,他,记得,带,合同,。",
        audioToSpeak = "如果见到小王，请转告他记得带合同。"
    )
)
