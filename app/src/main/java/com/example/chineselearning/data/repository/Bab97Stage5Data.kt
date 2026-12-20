package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab97Stage5Part1Exercises = listOf(
    Exercise(
        id = "u97_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "性别",
        targetPinyin = "xìngbié",
        targetTranslation = "jenis kelamin",
        correctAnswer = "jenis kelamin",
        audioToSpeak = "性别",
        pictureOptions = listOf(
            PictureOption("u97_s5_p1_opt1_1", "jenis kelamin", "", R.drawable.art_rel_couple, true),
            PictureOption("u97_s5_p1_opt1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u97_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u97_s5_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u97_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kesetaraan kesempatan kerja tidak boleh membedakan jenis kelamin maupun latar belakang.",
        targetHanzi = "公平 就业 机会 不 应 受到 性别 或 年龄 限制 。",
        targetPinyin = "Gōngpíng jiùyè jīhuì bù yīng shòudào xìngbié huò niánlíng xiànzhì .",
        wordChips = listOf("公平:Gōngpíng", "就业:jiùyè", "机会:jīhuì", "不:bù", "应:yīng", "受到:shòudào", "性别:xìngbié", "或:huò", "年龄:niánlíng", "限制:xiànzhì", "。:."),
        correctAnswer = "公平,就业,机会,不,应,受到,性别,或,年龄,限制,。",
        audioToSpeak = "公平就业机会不应受到性别或年龄限制。"
    ),

    Exercise(
        id = "u97_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s5_p1_m3_1", "性别", "xìngbié", "jenis kelamin"),
            MatchPairItem("u97_s5_p1_m3_2", "兄弟", "xiōngdì", "saudara laki-laki"),
            MatchPairItem("u97_s5_p1_m3_3", "就业", "jiùyè", "lapangan kerja"),
            MatchPairItem("u97_s5_p1_m3_4", "互助", "hùzhù", "saling membantu")
        )
    ),

    Exercise(
        id = "u97_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jenis kelamin",
        sentenceWithBlank = "性别 (________)",
        targetHanzi = "性别",
        targetPinyin = "xìngbié",
        correctAnswer = "xingbie",
        keyboardKeys = listOf("x", "i", "n", "g", "b", "e", "a", "o", "u", "d", "h", "s"),
        audioToSpeak = "性别"
    ),

    Exercise(
        id = "u97_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kedua bersaudara itu bersama-sama mendirikan perpustakaan gratis untuk anak-anak desa.",
        targetHanzi = "他们 兄弟 俩 合力 为 乡村 建了 一 座 书屋 。",
        targetPinyin = "Tāmen xiōngdì liǎ hélì wèi xiāngcūn jiànle yí zuò shūwū .",
        wordChips = listOf("他们:Tāmen", "兄弟:xiōngdì", "俩:liǎ", "合力:hélì", "为:wèi", "乡村:xiāngcūn", "建了:jiànle", "一:yí", "座:zuò", "书屋:shūwū", "。:."),
        correctAnswer = "他们,兄弟,俩,合力,为,乡村,建了,一,座,书屋,。",
        illustrationRes = 0,
        audioToSpeak = "他们兄弟俩合力为乡村建了一座书屋。"
    ),

    Exercise(
        id = "u97_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不论 性别 和 职业 ， 人人 都 可以 参与 公益 。",
        targetPinyin = "Búlùn xìngbié hé zhíyè , rénrén dōu kěyǐ cānyù gōngyì .",
        targetTranslation = "Tanpa memandang jenis kelamin dan profesi, setiap orang dapat ikut serta dalam aksi sosial.",
        correctAnswer = "Búlùn xìngbié hé zhíyè , rénrén dōu kěyǐ cānyù gōngyì .\n不论 性别 和 职业 ， 人人 都 可以 参与 公益 。",
        options = listOf(
            "Búlùn xìngbié hé zhíyè , rénrén dōu kěyǐ cānyù gōngyì .\n不论 性别 和 职业 ， 人人 都 可以 参与 公益 。",
            "Wǒ jīntiān zǎoshang chī le miànbāo hé jīdàn .\n我 今天 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài jiàoshì lǐ fùxí míngtiān de kǎoshì .\n他 正在 教室 里 复习 明天 的 考试 。"
        ),
        audioToSpeak = "不论性别和职业，人人都可以参与公益。"
    ),

    Exercise(
        id = "u97_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "兄弟",
        targetPinyin = "xiōngdì",
        targetTranslation = "saudara laki-laki",
        correctAnswer = "saudara laki-laki",
        audioToSpeak = "兄弟",
        pictureOptions = listOf(
            PictureOption("u97_s5_p1_opt7_1", "saudara laki-laki", "", R.drawable.art_two_friends, true),
            PictureOption("u97_s5_p1_opt7_2", "di depan", "", R.drawable.art_pos_front, false),
            PictureOption("u97_s5_p1_opt7_3", "di luar", "", R.drawable.art_pos_out, false),
            PictureOption("u97_s5_p1_opt7_4", "di atas", "", R.drawable.art_pos_up, false)
        )
    ),

    Exercise(
        id = "u97_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saudara laki-laki",
        sentenceWithBlank = "兄弟 (________)",
        targetHanzi = "兄弟",
        targetPinyin = "xiōngdì",
        correctAnswer = "xiongdi",
        keyboardKeys = listOf("x", "i", "o", "n", "g", "d", "a", "e", "u", "b", "h", "s"),
        audioToSpeak = "兄弟"
    ),

    Exercise(
        id = "u97_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para warga dari berbagai daerah saling membantu bagaikan saudara sekandung.",
        targetHanzi = "各地 居民 守望 相助 ， 彼此 情同 兄弟 姐妹 。",
        targetPinyin = "Gèdì jūmín shǒuwàng xiāngzhù , bǐcǐ qíngtóng xiōngdì jiěmèi .",
        wordChips = listOf("各地:Gèdì", "居民:jūmín", "守望:shǒuwàng", "相助:xiāngzhù", "，:,", "彼此:bǐcǐ", "情同:qíngtóng", "兄弟:xiōngdì", "姐妹:jiěmèi", "。:."),
        correctAnswer = "各地,居民,守望,相助,，,彼此,情同,兄弟,姐妹,。",
        audioToSpeak = "各地居民守望相助，彼此情同兄弟姐妹。"
    ),

    Exercise(
        id = "u97_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s5_p1_m10_1", "性别", "xìngbié", "gender"),
            MatchPairItem("u97_s5_p1_m10_2", "兄弟", "xiōngdì", "kakak beradik pria"),
            MatchPairItem("u97_s5_p1_m10_3", "书屋", "shūwū", "rumah baca"),
            MatchPairItem("u97_s5_p1_m10_4", "职业", "zhíyè", "profesi")
        )
    )
)

val bab97Stage5Part2Exercises = listOf(
    Exercise(
        id = "u97_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "幽默",
        targetPinyin = "yōumò",
        targetTranslation = "humoris / jenaka",
        correctAnswer = "humoris / jenaka",
        audioToSpeak = "幽默",
        pictureOptions = listOf(
            PictureOption("u97_s5_p2_opt1_1", "humoris / jenaka", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u97_s5_p2_opt1_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u97_s5_p2_opt1_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u97_s5_p2_opt1_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u97_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketua RT kami berbicara sangat humoris sehingga rapat warga selalu terasa akrab.",
        targetHanzi = "社区 主任 说话 十分 幽默 ， 会议 气氛 很 融洽 。",
        targetPinyin = "Shèqū zhǔrèn shuōhuà shífēn yōumò , huìyì qìfēn hěn róngqià .",
        wordChips = listOf("社区:Shèqū", "主任:zhǔrèn", "说话:shuōhuà", "十分:shífēn", "幽默:yōumò", "，:,", "会议:huìyì", "气氛:qìfēn", "很:hěn", "融洽:róngqià", "。:."),
        correctAnswer = "社区,主任,说话,十分,幽默,，,会议,气氛,很,融洽,。",
        audioToSpeak = "社区主任说话十分幽默，会议气氛很融洽。"
    ),

    Exercise(
        id = "u97_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s5_p2_m3_1", "幽默", "yōumò", "humoris / jenaka"),
            MatchPairItem("u97_s5_p2_m3_2", "周围", "zhōuwéi", "sekitar / sekeliling"),
            MatchPairItem("u97_s5_p2_m3_3", "气氛", "qìfēn", "suasana"),
            MatchPairItem("u97_s5_p2_m3_4", "便利", "biànlì", "praktis / nyaman")
        )
    ),

    Exercise(
        id = "u97_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "humoris / jenaka",
        sentenceWithBlank = "幽默 (________)",
        targetHanzi = "幽默",
        targetPinyin = "yōumò",
        correctAnswer = "youmo",
        keyboardKeys = listOf("y", "o", "u", "m", "a", "e", "i", "n", "g", "b", "d", "s"),
        audioToSpeak = "幽默"
    ),

    Exercise(
        id = "u97_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Taman kecil di sekitar perumahan baru saja direnovasi sehingga warga makin nyaman.",
        targetHanzi = "小区 周围 的 公园 改造 后 ， 居民 生活 更 便利 。",
        targetPinyin = "Xiǎoqū zhōuwéi de gōngyuán gǎizào hòu , jūmín shēnghuó gèng biànlì .",
        wordChips = listOf("小区:Xiǎoqū", "周围:zhōuwéi", "的:de", "公园:gōngyuán", "改造:gǎizào", "后:hòu", "，:,", "居民:jūmín", "生活:shēnghuó", "更:gèng", "便利:biànlì", "。:."),
        correctAnswer = "小区,周围,的,公园,改造,后,，,居民,生活,更,便利,。",
        illustrationRes = 0,
        audioToSpeak = "小区周围的公园改造后，居民生活更便利。"
    ),

    Exercise(
        id = "u97_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "幽默 友善 的 沟通 方式 能 轻松 化解 邻里 误会 。",
        targetPinyin = "Yōumò yǒushàn de gōutōng fāngshì néng qīngsōng huàjiě línlǐ wùhuì .",
        targetTranslation = "Gaya komunikasi yang humoris dan ramah dapat mencairkan salah paham antartetangga.",
        correctAnswer = "Yōumò yǒushàn de gōutōng fāngshì néng qīngsōng huàjiě línlǐ wùhuì .\n幽默 友善 的 沟通 方式 能 轻松 化解 邻里 误会 。",
        options = listOf(
            "Yōumò yǒushàn de gōutōng fāngshì néng qīngsōng huàjiě línlǐ wùhuì .\n幽默 友善 的 沟通 方式 能 轻松 化解 邻里 误会 。",
            "Jīntiān xiàwǔ fēng hěn dà , búyào qù hǎibiān wán .\n今天 下午 风 很 大 ， 不要 去 海边 玩 。",
            "Wǒmen měi nián chūnjié dōu huí lǎojiā kàn yéye .\n我们 每 年 春节 都 回 老家 看 爷爷 。"
        ),
        audioToSpeak = "幽默友善的沟通方式能轻松化解邻里误会。"
    ),

    Exercise(
        id = "u97_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "周围",
        targetPinyin = "zhōuwéi",
        targetTranslation = "sekitar / sekeliling",
        correctAnswer = "sekitar / sekeliling",
        audioToSpeak = "周围",
        pictureOptions = listOf(
            PictureOption("u97_s5_p2_opt7_1", "sekitar / sekeliling", "", R.drawable.art_fam_home, true),
            PictureOption("u97_s5_p2_opt7_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u97_s5_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u97_s5_p2_opt7_4", "berwisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u97_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sekitar / sekeliling",
        sentenceWithBlank = "周围 (________)",
        targetHanzi = "周围",
        targetPinyin = "zhōuwéi",
        correctAnswer = "zhouwei",
        keyboardKeys = listOf("z", "h", "o", "u", "w", "e", "i", "a", "n", "g", "b", "d"),
        audioToSpeak = "周围"
    ),

    Exercise(
        id = "u97_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mari kita mulai dari peduli pada orang-orang di sekitar kita untuk menebarkan kebaikan.",
        targetHanzi = "让 我们 从 关心 周围 的 人 做起 ， 传递 温暖 。",
        targetPinyin = "Ràng wǒmen cóng guānxīn zhōuwéi de rén zuòqǐ , chuándì wēnnuǎn .",
        wordChips = listOf("让:Ràng", "我们:wǒmen", "从:cóng", "关心:guānxīn", "周围:zhōuwéi", "的:de", "人:rén", "做起:zuòqǐ", "，:,", "传递:chuándì", "温暖:wēnnuǎn", "。:."),
        correctAnswer = "让,我们,从,关心,周围,的,人,做起,，,传递,温暖,。",
        audioToSpeak = "让我们从关心周围的人做起，传递温暖。"
    ),

    Exercise(
        id = "u97_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s5_p2_m10_1", "幽默", "yōumò", "lucu / ramah"),
            MatchPairItem("u97_s5_p2_m10_2", "周围", "zhōuwéi", "lingkungan sekitar"),
            MatchPairItem("u97_s5_p2_m10_3", "沟通", "gōutōng", "komunikasi"),
            MatchPairItem("u97_s5_p2_m10_4", "传递", "chuándì", "menebarkan / meneruskan")
        )
    )
)
