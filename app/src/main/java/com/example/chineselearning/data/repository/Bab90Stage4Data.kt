package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab90Stage4Part1Exercises = listOf(
    Exercise(
        id = "u90_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "适合",
        targetPinyin = "shìhé",
        targetTranslation = "cocok / sesuai",
        correctAnswer = "cocok / sesuai",
        audioToSpeak = "适合",
        pictureOptions = listOf(
            PictureOption("u90_s4_p1_opt1_1", "cocok / sesuai", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u90_s4_p1_opt1_2", "naik ke atas", "", R.drawable.art_pos_up, false),
            PictureOption("u90_s4_p1_opt1_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u90_s4_p1_opt1_4", "buku mandarin", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u90_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sepatu kets ini ringan dan empuk, sangat cocok untuk berjalan kaki jauh.",
        targetHanzi = "这 双 运动鞋 轻便 舒适 ， 很 适合 走路 。",
        targetPinyin = "Zhè shuāng yùndòngxié qīngbiàn shūshì , hěn shìhé zǒulù .",
        wordChips = listOf("这:Zhè", "双:shuāng", "运动鞋:yùndòngxié", "轻便:qīngbiàn", "舒适:shūshì", "，:,", "很:hěn", "适合:shìhé", "走路:zǒulù", "。:."),
        correctAnswer = "这,双,运动鞋,轻便,舒适,，,很,适合,走路,。",
        audioToSpeak = "这双运动鞋轻便舒适，很适合走路。"
    ),

    Exercise(
        id = "u90_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s4_p1_m3_1", "适合", "shìhé", "cocok / sesuai"),
            MatchPairItem("u90_s4_p1_m3_2", "适应", "shìyìng", "beradaptasi"),
            MatchPairItem("u90_s4_p1_m3_3", "轻便", "qīngbiàn", "ringan & praktis"),
            MatchPairItem("u90_s4_p1_m3_4", "节奏", "jiézòu", "ritme / tempo")
        )
    ),

    Exercise(
        id = "u90_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cocok / sesuai",
        sentenceWithBlank = "适合 (________)",
        targetHanzi = "适合",
        targetPinyin = "shìhé",
        correctAnswer = "shihe",
        keyboardKeys = listOf("s", "h", "i", "e", "a", "o", "u", "n", "g", "b", "c", "d"),
        audioToSpeak = "适合"
    ),

    Exercise(
        id = "u90_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia dengan cepat beradaptasi dengan ritme kerja dan jadwal baru di kota ini.",
        targetHanzi = "他 很 快 就 适应 了 新 城市 的 生活 节奏 。",
        targetPinyin = "Tā hěn kuài jiù shìyìng le xīn chéngshì de shēnghuó jiézòu .",
        wordChips = listOf("他:Tā", "很:hěn", "快:kuài", "就:jiù", "适应:shìyìng", "了:le", "新:xīn", "城市:chéngshì", "的:de", "生活:shēnghuó", "节奏:jiézòu", "。:."),
        correctAnswer = "他,很,快,就,适应,了,新,城市,的,生活,节奏,。",
        illustrationRes = 0,
        audioToSpeak = "他很快就适应了新城市的生活节奏。"
    ),

    Exercise(
        id = "u90_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "选 衣服 最 重要 的 是 挑选 适合 自己 气质 的 款式 。",
        targetPinyin = "Xuǎn yīfu zuì zhòngyào de shì tiāoxuǎn shìhé zìjǐ qìzhì de kuǎnshì .",
        targetTranslation = "Hal terpenting saat memilih baju adalah memilih model yang cocok dengan karakter diri.",
        correctAnswer = "Xuǎn yīfu zuì zhòngyào de shì tiāoxuǎn shìhé zìjǐ qìzhì de kuǎnshì .\n选 衣服 最 重要 的 是 挑选 适合 自己 气质 的 款式 。",
        options = listOf(
            "Xuǎn yīfu zuì zhòngyào de shì tiāoxuǎn shìhé zìjǐ qìzhì de kuǎnshì .\n选 衣服 最 重要 的 是 挑选 适合 自己 气质 的 款式 。",
            "Tā měi gè zhōumò dōu qù línjū jiā xué zuò miànbāo .\n他 每 个 周末 都 去 邻居 家 学 做 面包 。",
            "Xuéxiào de túshūguǎn jīntiān wǎnshang bādiǎn zhǔnshí guānmén .\n学校 的 图书馆 今天 晚上 八点 准时 关门 。"
        ),
        audioToSpeak = "选衣服最重要的是挑选适合自己气质的款式。"
    ),

    Exercise(
        id = "u90_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "适应",
        targetPinyin = "shìyìng",
        targetTranslation = "beradaptasi",
        correctAnswer = "beradaptasi",
        audioToSpeak = "适应",
        pictureOptions = listOf(
            PictureOption("u90_s4_p1_opt7_1", "beradaptasi", "", R.drawable.art_med_healthy, true),
            PictureOption("u90_s4_p1_opt7_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u90_s4_p1_opt7_3", "tetangga", "", R.drawable.art_rel_neighbor, false),
            PictureOption("u90_s4_p1_opt7_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u90_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beradaptasi",
        sentenceWithBlank = "适应 (________)",
        targetHanzi = "适应",
        targetPinyin = "shìyìng",
        correctAnswer = "shiying",
        keyboardKeys = listOf("s", "h", "i", "y", "n", "g", "a", "e", "o", "u", "b", "d"),
        audioToSpeak = "适应"
    ),

    Exercise(
        id = "u90_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat musim berganti, tubuh membutuhkan beberapa hari untuk beradaptasi dengan suhu.",
        targetHanzi = "换季 时 ， 身体 需要 几天 时间 适应 气温 变化 。",
        targetPinyin = "Huànjì shí , shēntǐ xūyào jǐtiān shíjiān shìyìng qìwēn biànhuà .",
        wordChips = listOf("换季:Huànjì", "时:shí", "，:,", "身体:shēntǐ", "需要:xūyào", "几天:jǐtiān", "时间:shíjiān", "适应:shìyìng", "气温:qìwēn", "变化:biànhuà", "。:."),
        correctAnswer = "换季,时,，,身体,需要,几天,时间,适应,气温,变化,。",
        audioToSpeak = "换季时，身体需要几天时间适应气温变化。"
    ),

    Exercise(
        id = "u90_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s4_p1_m10_1", "适合", "shìhé", "pas / sesuai"),
            MatchPairItem("u90_s4_p1_m10_2", "适应", "shìyìng", "menyesuaikan diri"),
            MatchPairItem("u90_s4_p1_m10_3", "款式", "kuǎnshì", "model / potongan"),
            MatchPairItem("u90_s4_p1_m10_4", "气质", "qìzhì", "pembawaan / aura")
        )
    )
)

val bab90Stage4Part2Exercises = listOf(
    Exercise(
        id = "u90_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "帅",
        targetPinyin = "shuài",
        targetTranslation = "tampan / gagah",
        correctAnswer = "tampan / gagah",
        audioToSpeak = "帅",
        pictureOptions = listOf(
            PictureOption("u90_s4_p2_opt1_1", "tampan / gagah", "", R.drawable.art_work_gentleman, true),
            PictureOption("u90_s4_p2_opt1_2", "pasangan", "", R.drawable.art_rel_couple, false),
            PictureOption("u90_s4_p2_opt1_3", "keluar", "", R.drawable.art_pos_out, false),
            PictureOption("u90_s4_p2_opt1_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u90_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak laki-laki memakai kemeja biru ini terlihat sangat tampan dan rapi.",
        targetHanzi = "哥哥 穿 这 件 蓝 衬衫 显得 特别 帅 。",
        targetPinyin = "Gēge chuān zhè jiàn lán chènshān xiǎnde tèbié shuài .",
        wordChips = listOf("哥哥:Gēge", "穿:chuān", "这:zhè", "件:jiàn", "蓝:lán", "衬衫:chènshān", "显得:xiǎnde", "特别:tèbié", "帅:shuài", "。:."),
        correctAnswer = "哥哥,穿,这,件,蓝,衬衫,显得,特别,帅,。",
        audioToSpeak = "哥哥穿这件蓝衬衫显得特别帅。"
    ),

    Exercise(
        id = "u90_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s4_p2_m3_1", "帅", "shuài", "tampan / gagah"),
            MatchPairItem("u90_s4_p2_m3_2", "袜子", "wàzi", "kaus kaki"),
            MatchPairItem("u90_s4_p2_m3_3", "西装", "xīzhuāng", "jas formal"),
            MatchPairItem("u90_s4_p2_m3_4", "透气", "tòuqì", "sejuk / bersirkulasi")
        )
    ),

    Exercise(
        id = "u90_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tampan / gagah",
        sentenceWithBlank = "帅 (________)",
        targetHanzi = "帅",
        targetPinyin = "shuài",
        correctAnswer = "shuai",
        keyboardKeys = listOf("s", "h", "u", "a", "i", "e", "o", "n", "g", "b", "c", "d"),
        audioToSpeak = "帅"
    ),

    Exercise(
        id = "u90_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat berolahraga sebaiknya memakai sepasang kaus kaki katun yang menyerap keringat.",
        targetHanzi = "运动 时 最好 穿 一 双 透气 的 棉 袜子 。",
        targetPinyin = "Yùndòng shí zuìhǎo chuān yì shuāng tòuqì de mián wàzi .",
        wordChips = listOf("运动:Yùndòng", "时:shí", "最好:zuìhǎo", "穿:chuān", "一:yì", "双:shuāng", "透气:tòuqì", "的:de", "棉:mián", "袜子:wàzi", "。:."),
        correctAnswer = "运动,时,最好,穿,一,双,透气,的,棉,袜子,。",
        illustrationRes = 0,
        audioToSpeak = "运动时最好穿一双透气的棉袜子。"
    ),

    Exercise(
        id = "u90_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 换 上 新 西装 后 ， 整个 人 看起来 又 帅 又 干练 。",
        targetPinyin = "Tā huàn shàng xīn xīzhuāng hòu , zhěnggè rén kànqǐlái yòu shuài yòu gànliàn .",
        targetTranslation = "Setelah berganti jas baru, penampilannya terlihat gagah sekaligus profesional.",
        correctAnswer = "Tā huàn shàng xīn xīzhuāng hòu , zhěnggè rén kànqǐlái yòu shuài yòu gànliàn .\n他 换 上 新 西装 后 ， 整个 人 看起来 又 帅 又 干练 。",
        options = listOf(
            "Tā huàn shàng xīn xīzhuāng hòu , zhěnggè rén kànqǐlái yòu shuài yòu gànliàn .\n他 换 上 新 西装 后 ， 整个 人 看起来 又 帅 又 干练 。",
            "Jīntiān zǎoshang lǎoshī gěi wǒmen jiǎng le xīn yǔfǎ .\n今天 早上 老师 给 我们 讲 了 新 语法 。",
            "Zhè gè gōngyuán de qiūtiān fēngjǐng tèbié yōuměi mírén .\n这 个 公园 的 秋天 风景 特别 优美 迷人 。"
        ),
        audioToSpeak = "他换上新西装后，整个人看起来又帅又干练。"
    ),

    Exercise(
        id = "u90_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "袜子",
        targetPinyin = "wàzi",
        targetTranslation = "kaus kaki",
        correctAnswer = "kaus kaki",
        audioToSpeak = "袜子",
        pictureOptions = listOf(
            PictureOption("u90_s4_p2_opt7_1", "kaus kaki", "", R.drawable.art_cloth_shoes, true),
            PictureOption("u90_s4_p2_opt7_2", "peduli", "", R.drawable.art_rel_care, false),
            PictureOption("u90_s4_p2_opt7_3", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u90_s4_p2_opt7_4", "wajah", "", R.drawable.art_body_face, false)
        )
    ),

    Exercise(
        id = "u90_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kaus kaki",
        sentenceWithBlank = "袜子 (________)",
        targetHanzi = "袜子",
        targetPinyin = "wàzi",
        correctAnswer = "wazi",
        keyboardKeys = listOf("w", "a", "z", "i", "e", "o", "u", "n", "g", "b", "c", "h"),
        audioToSpeak = "袜子"
    ),

    Exercise(
        id = "u90_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu menata semua kaus kaki yang sudah dicuci rapi di dalam laci.",
        targetHanzi = "妈妈 把 洗 干净 的 袜子 整齐 地 收 在 抽屉 里 。",
        targetPinyin = "Māma bǎ xǐ gānjìng de wàzi zhěngqí de shōu zài chōuti lǐ .",
        wordChips = listOf("妈妈:Māma", "把:bǎ", "洗:xǐ", "干净:gānjìng", "的:de", "袜子:wàzi", "整齐:zhěngqí", "地:de", "收:shōu", "在:zài", "抽屉:chōuti", "里:lǐ", "。:."),
        correctAnswer = "妈妈,把,洗,干净,的,袜子,整齐,地,收,在,抽屉,里,。",
        audioToSpeak = "妈妈把洗干净的袜子整齐地收在抽屉里。"
    ),

    Exercise(
        id = "u90_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s4_p2_m10_1", "帅", "shuài", "keren / tampan"),
            MatchPairItem("u90_s4_p2_m10_2", "袜子", "wàzi", "kaus kaki"),
            MatchPairItem("u90_s4_p2_m10_3", "干练", "gànliàn", "cekatan / rapi"),
            MatchPairItem("u90_s4_p2_m10_4", "衬衫", "chènshān", "kemeja")
        )
    )
)
